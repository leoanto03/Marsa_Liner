CREATE OR REPLACE FUNCTION public.fn_mis_pl_single(p_company_code text, p_date_from text, p_date_to text)
 RETURNS TABLE(main_order integer, sub_order integer, particulars text, notes text, aed numeric, usd numeric)
 LANGUAGE sql
AS $function$

    WITH

    vessel_list(vessel, vessel_order) AS (
        VALUES
            ('Marsa Neptune',      1),
            ('Marsa Victory',      2),
            ('Marsa Zenith',       3),
            ('Marsa Ivy',          4),
            ('Marsa Virgo',        5),
            ('Outsourced Vessels', 6)
    ),

    -- Revenue & Cost  (vessel mandatory)
    gl_vessel AS (
        SELECT
            gl.sub_group_code,
            gl.account_head,
            COALESCE(gl.debit,  0) AS debit,
            COALESCE(gl.credit, 0) AS credit,
            CASE
                WHEN UPPER(vm.vessel_name) IN (
                    'MARSALINER NEPTUNE','MARSALINER VICTORY','MARSALINER ZENITH',
                    'MARSALINER IVY','MARSALINER VIRGO')
                THEN vm.vessel_name
                ELSE 'Outsourced Vessels'
            END AS vessel,
            CASE
                WHEN SUBSTR(gl.sub_group_code,1,1)::INT = 4      THEN 'Revenue'
                WHEN SUBSTR(gl.sub_group_code,1,1)::INT IN (5,9) THEN 'Cost'
            END AS category
        FROM general_ledger gl
        LEFT JOIN vessel_master vm ON UPPER(vm.vessel_code) = UPPER(gl.vessel_code)
        WHERE gl.company_code = p_company_code
          AND SUBSTR(gl.sub_group_code,1,1)::INT IN (4,5,9)
          AND null_or_empty(gl.vessel_code) = FALSE
          AND gl.ledger_dt BETWEEN TO_DATE(p_date_from, 'dd/mm/yyyy')
                               AND TO_DATE(p_date_to,   'dd/mm/yyyy')
    ),

    -- Admin / ExchangeGain / ExchangeLoss / BankCharges  (no vessel filter)
    gl_company AS (
        SELECT
            gl.sub_group_code,
            gl.account_head,
            COALESCE(gl.debit,  0) AS debit,
            COALESCE(gl.credit, 0) AS credit,
            'COMPANY' AS vessel,
            CASE
                WHEN gl.account_head = '60170001'                                         THEN 'BankCharges'
                WHEN gl.account_head = '70000002'                                         THEN 'ExchangeGain'
                WHEN gl.account_head = '80000001'                                         THEN 'ExchangeLoss'
                WHEN fn_mis_admin_group(gl.account_head, gl.sub_group_code) IS NOT NULL   THEN 'Admin'
            END AS category
        FROM general_ledger gl
        WHERE gl.company_code = p_company_code
          AND (
                gl.account_head IN ('60170001','70000002','80000001')
             OR fn_mis_admin_group(gl.account_head, gl.sub_group_code) IS NOT NULL
              )
          AND gl.ledger_dt BETWEEN TO_DATE(p_date_from, 'dd/mm/yyyy')
                               AND TO_DATE(p_date_to,   'dd/mm/yyyy')
    ),

    gl_raw AS (
        SELECT sub_group_code, account_head, debit, credit, vessel, category
        FROM gl_vessel WHERE category IS NOT NULL
        UNION ALL
        SELECT sub_group_code, account_head, debit, credit, vessel, category
        FROM gl_company WHERE category IS NOT NULL
    ),

    gl_signed AS (
        SELECT
            vessel, category, account_head, sub_group_code,
            SUM(CASE
                WHEN category IN ('Revenue','ExchangeGain') THEN credit - debit
                ELSE                                             debit  - credit
            END) AS usd,
            SUM(CASE
                WHEN category IN ('Revenue','ExchangeGain')
                    THEN ROUND(credit*3.6725,2) - ROUND(debit*3.6725,2)
                ELSE
                    ROUND(debit*3.6725,2) - ROUND(credit*3.6725,2)
            END) AS aed
        FROM gl_raw
        GROUP BY vessel, category, account_head, sub_group_code
    ),

    revenue_data AS (
        SELECT v.vessel, v.vessel_order,
               COALESCE(SUM(g.aed),0) AS aed,
               COALESCE(SUM(g.usd),0) AS usd
        FROM vessel_list v
        LEFT JOIN gl_signed g ON UPPER(g.vessel)=UPPER(v.vessel) AND g.category='Revenue'
        GROUP BY v.vessel, v.vessel_order
    ),

    cost_data AS (
        SELECT v.vessel, v.vessel_order,
               COALESCE(SUM(g.aed),0) AS aed,
               COALESCE(SUM(g.usd),0) AS usd
        FROM vessel_list v
        LEFT JOIN gl_signed g ON UPPER(g.vessel)=UPPER(v.vessel) AND g.category='Cost'
        GROUP BY v.vessel, v.vessel_order
    ),

    other_expenses AS (
        SELECT COALESCE(SUM(aed),0) AS aed, COALESCE(SUM(usd),0) AS usd
        FROM gl_signed WHERE category='Cost' AND vessel='Outsourced Vessels'
    ),

    other_income AS (
        SELECT COALESCE(SUM(aed),0) AS aed, COALESCE(SUM(usd),0) AS usd
        FROM gl_signed WHERE category='ExchangeGain'
    ),

    admin_data AS (
        SELECT
            fn_mis_admin_group(account_head, sub_group_code)                          AS group_name,
            fn_mis_admin_order(fn_mis_admin_group(account_head, sub_group_code))      AS grp_order,
            COALESCE(SUM(aed),0) AS aed,
            COALESCE(SUM(usd),0) AS usd
        FROM gl_signed
        WHERE category='Admin'
        GROUP BY group_name, grp_order
    ),

    bank_charges AS (
        SELECT COALESCE(SUM(aed),0) AS aed, COALESCE(SUM(usd),0) AS usd
        FROM gl_signed WHERE category='BankCharges'
    ),

    exchange_loss AS (
        SELECT COALESCE(SUM(aed),0) AS aed, COALESCE(SUM(usd),0) AS usd
        FROM gl_signed WHERE category='ExchangeLoss'
    ),

    total_revenue AS (SELECT SUM(aed) AS aed, SUM(usd) AS usd FROM revenue_data),
    total_cost    AS (SELECT SUM(aed) AS aed, SUM(usd) AS usd FROM cost_data),
    total_admin   AS (SELECT SUM(aed) AS aed, SUM(usd) AS usd FROM admin_data),

    gross_profit AS (
        SELECT
            (SELECT aed FROM total_revenue) - (SELECT aed FROM total_cost) AS aed,
            (SELECT usd FROM total_revenue) - (SELECT usd FROM total_cost) AS usd
    ),

    net_before_fin AS (
        SELECT
            (SELECT aed FROM gross_profit) + (SELECT aed FROM other_income) - (SELECT aed FROM total_admin) AS aed,
            (SELECT usd FROM gross_profit) + (SELECT usd FROM other_income) - (SELECT usd FROM total_admin) AS usd
    ),

    total_finance AS (
        SELECT
            (SELECT aed FROM bank_charges) + (SELECT aed FROM exchange_loss) AS aed,
            (SELECT usd FROM bank_charges) + (SELECT usd FROM exchange_loss) AS usd
    ),

    profit_before_dep AS (
        SELECT
            (SELECT aed FROM net_before_fin) - (SELECT aed FROM total_finance) AS aed,
            (SELECT usd FROM net_before_fin) - (SELECT usd FROM total_finance) AS usd
    ),

    final_data AS (

        SELECT 1 AS main_order, 0 AS sub_order, 'Revenue - Voyage' AS particulars, '1' AS notes, NULL::NUMERIC AS aed, NULL::NUMERIC AS usd
        UNION ALL
        SELECT 1, vessel_order, vessel, '', NULLIF(aed,0), NULLIF(usd,0) FROM revenue_data
        UNION ALL
        SELECT 1, 99, 'Total Revenue', '', tr.aed, tr.usd FROM total_revenue tr

        UNION ALL SELECT 2, 0, 'Less :Cost of Revenue', '2', NULL, NULL
        UNION ALL
        SELECT 2, vessel_order, vessel, '', NULLIF(aed,0), NULLIF(usd,0) FROM cost_data
        UNION ALL
        SELECT 2, 98, 'Other direct expenses', '',
               NULLIF((SELECT aed FROM other_expenses),0),
               NULLIF((SELECT usd FROM other_expenses),0)
        UNION ALL
        SELECT 2, 99, 'Total :Cost of Revenue', '', aed, usd FROM total_cost

        UNION ALL SELECT 3, 0, 'Freight Forwarding Income', '', NULL, NULL

        UNION ALL SELECT 4, 0, 'Add: Other Income', '3', NULL, NULL
        UNION ALL
        SELECT 4, 1, 'Exchange Gain / Other Income', '',
               NULLIF((SELECT aed FROM other_income),0),
               NULLIF((SELECT usd FROM other_income),0)
        UNION ALL
        SELECT 4, 99, 'Total Other Income', '',
               (SELECT aed FROM other_income), (SELECT usd FROM other_income)

        UNION ALL
        SELECT 5, 0, 'Gross Profit / (Loss)', '', gp.aed, gp.usd FROM gross_profit gp
        UNION ALL
        SELECT 5, 1, 'Gross Profit / (Loss) - %', '',
               CASE WHEN (SELECT aed FROM total_revenue) <> 0
                    THEN ROUND((SELECT aed FROM gross_profit) / (SELECT aed FROM total_revenue) * 100, 2)
                    ELSE NULL END,
               CASE WHEN (SELECT usd FROM total_revenue) <> 0
                    THEN ROUND((SELECT usd FROM gross_profit) / (SELECT usd FROM total_revenue) * 100, 2)
                    ELSE NULL END

        UNION ALL SELECT 6, 0, 'Less: Administrative and General expenses', '4', NULL, NULL
        UNION ALL
        SELECT 6, grp_order, group_name, '', NULLIF(aed,0), NULLIF(usd,0) FROM admin_data
        UNION ALL
        SELECT 6, 9999, 'Total Administrative and general expenses', '', ta.aed, ta.usd FROM total_admin ta

        UNION ALL
        SELECT 7, 0, 'Net Profit/(Loss) before Finance Cost & Depr', '', aed, usd FROM net_before_fin

        UNION ALL SELECT 8, 0, 'Finance Charges', '5', NULL, NULL
        UNION ALL
        SELECT 8, 1, 'Bank/Service charges', '',
               NULLIF((SELECT aed FROM bank_charges),0),
               NULLIF((SELECT usd FROM bank_charges),0)
        UNION ALL
        SELECT 8, 2, 'Exchange Loss', '',
               NULLIF((SELECT aed FROM exchange_loss),0),
               NULLIF((SELECT usd FROM exchange_loss),0)
        UNION ALL
        SELECT 8, 99, 'Total - Finance Charges', '', aed, usd FROM total_finance

        UNION ALL
        SELECT 9, 0, 'Profit before Depreciation', '', aed, usd FROM profit_before_dep

        UNION ALL SELECT 10, 0,  'Depreciation Charges',               '6', NULL, NULL
        UNION ALL SELECT 10, 1,  'Depreciation Expenses',              '',   NULL, NULL
        UNION ALL SELECT 10, 2,  'Amortisation Expense',               '7', NULL, NULL
        UNION ALL SELECT 10, 99, 'Total - Depreciation & Amortisation','',   NULL, NULL

        UNION ALL
        SELECT 11, 0, 'Net Profit/(Loss)', '', aed, usd FROM profit_before_dep
        UNION ALL
        SELECT 11, 1, 'Net Profit/(Loss) %', '',
               CASE WHEN (SELECT aed FROM total_revenue) <> 0
                    THEN ROUND((SELECT aed FROM profit_before_dep) / (SELECT aed FROM total_revenue) * 100, 2)
                    ELSE NULL END,
               CASE WHEN (SELECT usd FROM total_revenue) <> 0
                    THEN ROUND((SELECT usd FROM profit_before_dep) / (SELECT usd FROM total_revenue) * 100, 2)
                    ELSE NULL END
    )

    SELECT
        fd.main_order,
        fd.sub_order,
        fd.particulars,
        fd.notes,
        fd.aed,
        fd.usd
    FROM final_data fd
    ORDER BY fd.main_order, fd.sub_order;

$function$

