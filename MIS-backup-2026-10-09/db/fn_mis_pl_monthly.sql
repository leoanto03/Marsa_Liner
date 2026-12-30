CREATE OR REPLACE FUNCTION public.fn_mis_pl_monthly(p_company_code text, p_date_from text, p_date_to text)
 RETURNS refcursor
 LANGUAGE plpgsql
AS $function$
DECLARE
    ref          refcursor := 'pl_monthly';
    v_select_cols text := '';
    v_as_cols     text := '';
    v_cat_values  text := '';
    rec           record;
BEGIN
    -- ═══════════════════════════════════════════════════════════════
    -- STEP 1 : Long-format P&L → temp table
    -- ═══════════════════════════════════════════════════════════════
    DROP TABLE IF EXISTS _tmp_pl_long;
    CREATE TEMP TABLE _tmp_pl_long ON COMMIT DROP AS
    WITH
    month_series AS (
        SELECT
            m::DATE                                    AS month_start,
            (m + INTERVAL '1 month - 1 day')::DATE     AS month_end,
            TO_CHAR(m, 'Mon-YY')                       AS month_label,
            EXTRACT(MONTH FROM m)::INT                  AS month_num,
            ROW_NUMBER() OVER (ORDER BY m)::INT         AS month_seq
        FROM generate_series(
            DATE_TRUNC('month', TO_DATE(p_date_from, 'DD/MM/YYYY')),
            DATE_TRUNC('month', TO_DATE(p_date_to,   'DD/MM/YYYY')),
            INTERVAL '1 month'
        ) AS m
    ),
    vessel_list(vessel, vessel_order) AS (
        VALUES
            ('Marsa Neptune',      1),
            ('Marsa Victory',      2),
            ('Marsa Zenith',       3),
            ('Marsa Ivy',          4),
            ('Marsa Virgo',        5),
            ('Outsourced Vessels', 6)
    ),
    gl_vessel AS (
        SELECT
            gl.sub_group_code, gl.account_head,
            COALESCE(gl.debit,0) AS debit, COALESCE(gl.credit,0) AS credit,
            DATE_TRUNC('month', gl.ledger_dt)::DATE AS txn_month,
            CASE WHEN UPPER(vm.vessel_name) IN
                 ('MARSALINER NEPTUNE','MARSALINER VICTORY','MARSALINER ZENITH','MARSALINER IVY','MARSALINER VIRGO')
                 THEN vm.vessel_name ELSE 'Outsourced Vessels' END AS vessel,
            CASE WHEN SUBSTR(gl.sub_group_code,1,1)::INT = 4      THEN 'Revenue'
                 WHEN SUBSTR(gl.sub_group_code,1,1)::INT IN (5,9) THEN 'Cost' END AS category
        FROM general_ledger gl
        LEFT JOIN vessel_master vm ON UPPER(vm.vessel_code) = UPPER(gl.vessel_code)
        WHERE gl.company_code = p_company_code
          AND SUBSTR(gl.sub_group_code,1,1)::INT IN (4,5,9)
          AND null_or_empty(gl.vessel_code) = FALSE
          AND gl.ledger_dt BETWEEN TO_DATE(p_date_from,'DD/MM/YYYY')
                               AND TO_DATE(p_date_to,  'DD/MM/YYYY')
    ),
    gl_company AS (
        SELECT
            gl.sub_group_code, gl.account_head,
            COALESCE(gl.debit,0) AS debit, COALESCE(gl.credit,0) AS credit,
            DATE_TRUNC('month', gl.ledger_dt)::DATE AS txn_month,
            'COMPANY' AS vessel,
            CASE WHEN gl.account_head = '60170001' THEN 'BankCharges'
                 WHEN gl.account_head = '70000002' THEN 'ExchangeGain'
                 WHEN gl.account_head = '80000001' THEN 'ExchangeLoss'
                 WHEN fn_mis_admin_group(gl.account_head, gl.sub_group_code) IS NOT NULL THEN 'Admin'
            END AS category
        FROM general_ledger gl
        WHERE gl.company_code = p_company_code
          AND (gl.account_head IN ('60170001','70000002','80000001')
               OR fn_mis_admin_group(gl.account_head, gl.sub_group_code) IS NOT NULL)
          AND gl.ledger_dt BETWEEN TO_DATE(p_date_from,'DD/MM/YYYY')
                               AND TO_DATE(p_date_to,  'DD/MM/YYYY')
    ),
    gl_raw AS (
        SELECT sub_group_code,account_head,debit,credit,txn_month,vessel,category
        FROM gl_vessel WHERE category IS NOT NULL
        UNION ALL
        SELECT sub_group_code,account_head,debit,credit,txn_month,vessel,category
        FROM gl_company WHERE category IS NOT NULL
    ),
    gl_signed AS (
        SELECT vessel, category, account_head, sub_group_code, txn_month,
            SUM(CASE WHEN category IN ('Revenue','ExchangeGain') THEN credit-debit
                     ELSE debit-credit END) AS usd,
            SUM(CASE WHEN category IN ('Revenue','ExchangeGain')
                     THEN ROUND(credit*3.6725,2)-ROUND(debit*3.6725,2)
                     ELSE ROUND(debit*3.6725,2)-ROUND(credit*3.6725,2) END) AS aed
        FROM gl_raw
        GROUP BY vessel, category, account_head, sub_group_code, txn_month
    ),
    revenue_monthly AS (
        SELECT vl.vessel, vl.vessel_order, ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM vessel_list vl CROSS JOIN month_series ms
        LEFT JOIN gl_signed gs ON UPPER(gs.vessel)=UPPER(vl.vessel)
              AND gs.category='Revenue' AND gs.txn_month=ms.month_start
        GROUP BY vl.vessel, vl.vessel_order, ms.month_label, ms.month_num, ms.month_seq
    ),
    cost_monthly AS (
        SELECT vl.vessel, vl.vessel_order, ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM vessel_list vl CROSS JOIN month_series ms
        LEFT JOIN gl_signed gs ON UPPER(gs.vessel)=UPPER(vl.vessel)
              AND gs.category='Cost' AND gs.txn_month=ms.month_start
        GROUP BY vl.vessel, vl.vessel_order, ms.month_label, ms.month_num, ms.month_seq
    ),
    other_exp_monthly AS (
        SELECT ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM month_series ms
        LEFT JOIN gl_signed gs ON gs.category='Cost'
              AND gs.vessel='Outsourced Vessels' AND gs.txn_month=ms.month_start
        GROUP BY ms.month_label, ms.month_num, ms.month_seq
    ),
    oi_monthly AS (
        SELECT ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM month_series ms
        LEFT JOIN gl_signed gs ON gs.category='ExchangeGain' AND gs.txn_month=ms.month_start
        GROUP BY ms.month_label, ms.month_num, ms.month_seq
    ),
    admin_monthly AS (
        SELECT fn_mis_admin_group(gs.account_head, gs.sub_group_code) AS group_name,
               fn_mis_admin_order(fn_mis_admin_group(gs.account_head, gs.sub_group_code)) AS grp_order,
               ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM month_series ms
        LEFT JOIN gl_signed gs ON gs.category='Admin' AND gs.txn_month=ms.month_start
        GROUP BY group_name, grp_order, ms.month_label, ms.month_num, ms.month_seq
    ),
    bc_monthly AS (
        SELECT ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM month_series ms
        LEFT JOIN gl_signed gs ON gs.category='BankCharges' AND gs.txn_month=ms.month_start
        GROUP BY ms.month_label, ms.month_num, ms.month_seq
    ),
    el_monthly AS (
        SELECT ms.month_label, ms.month_num, ms.month_seq,
               COALESCE(SUM(gs.usd),0) AS usd, COALESCE(SUM(gs.aed),0) AS aed
        FROM month_series ms
        LEFT JOIN gl_signed gs ON gs.category='ExchangeLoss' AND gs.txn_month=ms.month_start
        GROUP BY ms.month_label, ms.month_num, ms.month_seq
    ),
    rev_totals AS (
        SELECT month_label,month_num,month_seq, SUM(usd) AS usd, SUM(aed) AS aed
        FROM revenue_monthly GROUP BY month_label,month_num,month_seq
    ),
    cost_totals AS (
        SELECT month_label,month_num,month_seq, SUM(usd) AS usd, SUM(aed) AS aed
        FROM cost_monthly GROUP BY month_label,month_num,month_seq
    ),
    admin_totals AS (
        SELECT month_label,month_num,month_seq, SUM(usd) AS usd, SUM(aed) AS aed
        FROM admin_monthly GROUP BY month_label,month_num,month_seq
    ),
    gross_profit_m AS (
        SELECT r.month_label, r.month_num, r.month_seq,
               r.usd-c.usd AS usd, r.aed-c.aed AS aed
        FROM rev_totals r JOIN cost_totals c USING (month_label,month_num,month_seq)
    ),
    net_before_fin_m AS (
        SELECT g.month_label, g.month_num, g.month_seq,
               g.usd+COALESCE(oi.usd,0)-COALESCE(a.usd,0) AS usd,
               g.aed+COALESCE(oi.aed,0)-COALESCE(a.aed,0) AS aed
        FROM gross_profit_m g
        LEFT JOIN oi_monthly   oi USING (month_label,month_num,month_seq)
        LEFT JOIN admin_totals  a USING (month_label,month_num,month_seq)
    ),
    total_finance_m AS (
        SELECT b.month_label, b.month_num, b.month_seq,
               b.usd+COALESCE(e.usd,0) AS usd, b.aed+COALESCE(e.aed,0) AS aed
        FROM bc_monthly b
        LEFT JOIN el_monthly e USING (month_label,month_num,month_seq)
    ),
    profit_before_dep_m AS (
        SELECT n.month_label, n.month_num, n.month_seq,
               n.usd-COALESCE(f.usd,0) AS usd, n.aed-COALESCE(f.aed,0) AS aed
        FROM net_before_fin_m n
        LEFT JOIN total_finance_m f USING (month_label,month_num,month_seq)
    ),
    final_long AS (
        /* REVENUE HEADER */
        SELECT 1 AS main_order,0 AS sub_order,'Revenue - Voyage' AS particulars,
               '1' AS notes, month_num, 0::NUMERIC AS usd
        FROM month_series
        UNION ALL
        SELECT 1,vessel_order,vessel,'',month_num,NULLIF(usd,0) FROM revenue_monthly
        UNION ALL
        SELECT 1,99,'Total Revenue','',month_num,usd FROM rev_totals
        /* COST */
        UNION ALL
        SELECT 2,0,'Less :Cost of Revenue','2',month_num,0 FROM month_series
        UNION ALL
        SELECT 2,vessel_order,vessel,'',month_num,NULLIF(usd,0) FROM cost_monthly
        UNION ALL
        SELECT 2,98,'Other direct expenses','',month_num,NULLIF(usd,0) FROM other_exp_monthly
        UNION ALL
        SELECT 2,99,'Total :Cost of Revenue','',month_num,usd FROM cost_totals
        /* FREIGHT FORWARDING */
        UNION ALL
        SELECT 3,0,'Freight Forwarding Income','',month_num,0 FROM month_series
        /* OTHER INCOME */
        UNION ALL
        SELECT 4,0,'Add: Other Income','3',month_num,0 FROM month_series
        UNION ALL
        SELECT 4,1,'Exchange Gain / Other Income','',month_num,NULLIF(usd,0) FROM oi_monthly
        UNION ALL
        SELECT 4,99,'Total Other Income','',month_num,usd FROM oi_monthly
        /* GROSS PROFIT */
        UNION ALL
        SELECT 5,0,'Gross Profit / (Loss) - USD','',month_num,usd FROM gross_profit_m
        UNION ALL
        SELECT 5,1,'Gross Profit / (Loss) - %','',gp.month_num,
               CASE WHEN rt.usd<>0 THEN ROUND(gp.usd/rt.usd*100,2) END
        FROM gross_profit_m gp JOIN rev_totals rt USING (month_label,month_num,month_seq)
        /* ADMIN */
        UNION ALL
        SELECT 6,0,'Less: Administrative and General expenses','4',month_num,0 FROM month_series
        UNION ALL
        SELECT 6,grp_order,group_name,'',month_num,NULLIF(usd,0) FROM admin_monthly
        UNION ALL
        SELECT 6,9999,'Total Administrative and general expenses','',month_num,usd FROM admin_totals
        /* NET PROFIT BEFORE FINANCE & DEPR */
        UNION ALL
        SELECT 7,0,'Net Profit/(Loss) before Finance Cost & Depr','',month_num,usd
        FROM net_before_fin_m
        /* FINANCE CHARGES */
        UNION ALL
        SELECT 8,0,'Finance Charges','5',month_num,0 FROM month_series
        UNION ALL
        SELECT 8,1,'Bank/Service charges','',month_num,NULLIF(usd,0) FROM bc_monthly
        UNION ALL
        SELECT 8,2,'Exchange Loss','',month_num,NULLIF(usd,0) FROM el_monthly
        UNION ALL
        SELECT 8,99,'Total - Finance Charges','',month_num,usd FROM total_finance_m
        /* PROFIT BEFORE DEPRECIATION */
        UNION ALL
        SELECT 9,0,'Profit before Depreciation','',month_num,usd FROM profit_before_dep_m
        /* DEPRECIATION */
        UNION ALL
        SELECT 10,0,'Depreciation Charges','6',month_num,0 FROM month_series
        UNION ALL
        SELECT 10,1,'Depreciation Expenses','',month_num,0 FROM month_series
        UNION ALL
        SELECT 10,2,'Amortisation Expense','7',month_num,0 FROM month_series
        UNION ALL
        SELECT 10,99,'Total - Depreciation & Amortisation','',month_num,0 FROM month_series
        /* NET PROFIT */
        UNION ALL
        SELECT 11,0,'Net Profit/(Loss)','',month_num,usd FROM profit_before_dep_m
        UNION ALL
        SELECT 11,1,'Net Profit/(Loss) %','',p.month_num,
               CASE WHEN rt.usd<>0 THEN ROUND(p.usd/rt.usd*100,2) END
        FROM profit_before_dep_m p JOIN rev_totals rt USING (month_label,month_num,month_seq)
    )
    SELECT main_order, sub_order, particulars, notes, month_num, usd
    FROM final_long;

    -- ═══════════════════════════════════════════════════════════════
    -- STEP 2 : Add Cumulative rows (month_num = 13)
    -- ═══════════════════════════════════════════════════════════════
    INSERT INTO _tmp_pl_long(main_order, sub_order, particulars, notes, month_num, usd)
    SELECT main_order, sub_order, particulars, MAX(notes), 13, SUM(usd)
    FROM _tmp_pl_long
    GROUP BY main_order, sub_order, particulars;

    -- ═══════════════════════════════════════════════════════════════
    -- STEP 3 : Pre-aggregate (one row per group per month)
    -- ═══════════════════════════════════════════════════════════════
    DROP TABLE IF EXISTS _tmp_pl_agg;
    CREATE TEMP TABLE _tmp_pl_agg ON COMMIT DROP AS
    SELECT
        LPAD(main_order::TEXT,4,'0') || '_' || LPAD(sub_order::TEXT,6,'0')
            || '_' || particulars               AS row_id,
        main_order, sub_order, particulars,
        MAX(notes)                              AS notes,
        month_num,
        COALESCE(SUM(usd),0)                    AS usd
    FROM _tmp_pl_long
    GROUP BY main_order, sub_order, particulars, month_num
    ORDER BY 1, month_num;

    -- ═══════════════════════════════════════════════════════════════
    -- STEP 4 : Build dynamic column definitions for crosstab
    -- ═══════════════════════════════════════════════════════════════
    FOR rec IN
        SELECT
            EXTRACT(MONTH FROM m)::INT AS mnum,
            TO_CHAR((m + INTERVAL '1 month - 1 day')::DATE, 'DD-Mon-YY') AS col_name
        FROM generate_series(
            DATE_TRUNC('month', TO_DATE(p_date_from, 'DD/MM/YYYY')),
            DATE_TRUNC('month', TO_DATE(p_date_to,   'DD/MM/YYYY')),
            INTERVAL '1 month'
        ) AS m
        ORDER BY m
    LOOP
        v_select_cols := v_select_cols || format(', %I', rec.col_name);
        v_as_cols     := v_as_cols     || format(', %I NUMERIC', rec.col_name);
        v_cat_values  := v_cat_values  || rec.mnum || ',';
    END LOOP;

    -- Cumulative column
    v_select_cols := v_select_cols || ', "Cumulative"';
    v_as_cols     := v_as_cols     || ', "Cumulative" NUMERIC';
    v_cat_values  := v_cat_values  || '13';

    -- ═══════════════════════════════════════════════════════════════
    -- STEP 5 : Open cursor with crosstab pivot
    -- ═══════════════════════════════════════════════════════════════
    OPEN ref FOR EXECUTE format(
        'SELECT main_order, sub_order, particulars, notes%s '
        'FROM crosstab('
        '  $src$ SELECT row_id, main_order, sub_order, particulars, notes, '
        '                month_num, usd '
        '         FROM _tmp_pl_agg '
        '         ORDER BY 1, month_num $src$, '
        '  $cat$ SELECT unnest(ARRAY[%s]) $cat$ '
        ') AS ct(row_id TEXT, main_order INT, sub_order INT, '
        '        particulars TEXT, notes TEXT%s) '
        'ORDER BY main_order, sub_order',
        v_select_cols,
        v_cat_values,
        v_as_cols
    );

    RETURN ref;
END;
$function$

