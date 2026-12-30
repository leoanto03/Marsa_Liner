-- ============================================================================
-- MIS Report — 02 of 03   ***  ALTERED PRE-EXISTING OBJECTS  ***
-- ============================================================================
-- Date   : 2026-10-09
-- Target : marsa_02_10
--
-- THIS IS THE ONLY FILE IN THIS CHANGE THAT TOUCHES EXISTING DATABASE OBJECTS.
-- Everything else added for the MIS change is new (files 01 and 03).
--
-- Objects replaced (2):
--
--   fn_mis_vessel_voyage_report_4th_sheet_new(text, text, text)   -- MIS sheet 4
--   fn_mis_vessel_voyage_report_5th_sheet(text, text, text)       -- MIS sheet 5
--
-- Used ONLY by MisReportQueryUtil.SHEET4 / SHEET5. Verified at the time of the
-- change that no other Java, JS, JSP, view or function calls either one.
--
-- Prerequisite: run 01 first (both functions select from
-- vw_mis_voyage_sailing_month).
--
-- ---------------------------------------------------------------------------
-- WHY THESE ARE DROP + CREATE RATHER THAN CREATE OR REPLACE
-- ---------------------------------------------------------------------------
-- Both return two extra columns (sailing_month, sailing_month_label).
-- PostgreSQL will not change a function's output columns in place, so the
-- function has to be dropped and recreated.
--
-- ---------------------------------------------------------------------------
-- CHANGE 1 — cost-of-revenue account group (a defect fix)
-- ---------------------------------------------------------------------------
-- Both functions filtered
--     substring(sub_group_code,1,1) IN (4,7)
-- and labelled group 7 as 'COST OF REVENUE'.
--
-- Per sub_group_acct_master, group 7 is OTHER REVENUE (group_head_code 'OR').
-- Cost of revenue is group 5 ('CS' Cost of Sales), and fn_mis_pl_single — the
-- sheet 1 source of truth — classifies 4 => Revenue and 5,9 => Cost.
--
-- Worse, every group-7 row has an empty vessel_code, so the existing
-- null_or_empty(vessel_code) = false filter excluded them outright. Net effect
-- before this change:
--     * sheet 4 produced NO cost-of-revenue section at all
--     * sheet 5's "voyage profitability" was revenue minus zero, so its grand
--       total equalled sheet 1's Total Revenue rather than profit
--
-- Now aligned with fn_mis_pl_single: 4 => REVENUE, 5 and 9 => COST OF REVENUE.
-- Do not reintroduce 7 here.
--
-- ---------------------------------------------------------------------------
-- CHANGE 2 — sailing-month grouping, and the date window
-- ---------------------------------------------------------------------------
-- Rows are now grouped by the voyage's sailing month (file 01), and
-- p_from_date / p_to_date now select voyages BY SAILING MONTH, bringing in all
-- of each voyage's general_ledger regardless of ledger_dt. They previously
-- windowed ledger_dt directly.
--
-- Sheets 1, 2, 3 and 6 still window on ledger_dt and are NOT touched.
--
-- CONSEQUENCE, accepted by the owner: sheets 4/5 no longer reconcile to sheet
-- 1's Total Revenue / Total :Cost of Revenue for the same date range. Revenue
-- invoiced in July against a May-sailing voyage lands in the May bucket here
-- but the July column on sheets 2/3. These are "Notes to Financial Statements"
-- pages, so expect this to be questioned.
--
-- ---------------------------------------------------------------------------
-- FIGURES THAT MOVE
-- ---------------------------------------------------------------------------
-- Every figure on sheets 4 and 5 changes. For C0001, 01/05/2026-31/07/2026 the
-- sheet 5 grand total went from 16,315,680.00 USD (which was revenue, not
-- profit) to 11,003,021.54 USD.
--
-- ---------------------------------------------------------------------------
-- ROLLBACK
-- ---------------------------------------------------------------------------
-- The pre-change definitions are preserved IN THE DATABASE as
--     fn_mis_vessel_voyage_report_4th_sheet_new_2026_10_09
--     fn_mis_vessel_voyage_report_5th_sheet_2026_10_09
-- and on disk under MIS-backup-2026-10-09/db/. To roll back, restore from
-- either and revert MisReportQueryUtil.SHEET4 / SHEET5 to their pre-change
-- column lists (they must stop selecting sailing_month and
-- sailing_month_label), plus the sheet 4/5 builders in MisReportServiceImpl.
-- ============================================================================

-- ----------------------------------------------------------------------------
-- Sheet 4 — Notes to FS PG-4 : vessel/voyage revenue and cost of revenue
-- ----------------------------------------------------------------------------
DROP FUNCTION IF EXISTS public.fn_mis_vessel_voyage_report_4th_sheet_new(text, text, text);

CREATE FUNCTION public.fn_mis_vessel_voyage_report_4th_sheet_new(
        p_company_code text,
        p_from_date    text,
        p_to_date      text)
 RETURNS TABLE(main_order          integer,
               vessel_order        integer,
               sub_order           integer,
               rev_type            text,
               vessel_name         text,
               particulars         text,
               usd                 numeric,
               aed                 numeric,
               sailing_month       date,
               sailing_month_label text)
 LANGUAGE plpgsql
AS $function$
BEGIN

RETURN QUERY

WITH voy AS (
    SELECT sm.voyage_id, sm.sailing_month
    FROM   vw_mis_voyage_sailing_month sm
    WHERE  sm.sailing_month BETWEEN DATE_TRUNC('month', TO_DATE(p_from_date,'dd/mm/yyyy'))::DATE
                               AND DATE_TRUNC('month', TO_DATE(p_to_date  ,'dd/mm/yyyy'))::DATE
),

base_raw AS (
    SELECT
        -- groups 5 and 9 are both "cost of revenue" for MIS purposes, matching
        -- fn_mis_pl_single; collapse them here so `base` can group on it.
        CASE WHEN substring(gl.sub_group_code,1,1)::int = 4 THEN 4 ELSE 5 END AS grp,

        gl.vessel_code,
        gl.voyage_code,
        voy.sailing_month,

        SUM(COALESCE(gl.credit,0) - COALESCE(gl.debit,0)) AS usd_val

    FROM general_ledger gl
    JOIN voy ON voy.voyage_id = gl.voyage_code
    WHERE null_or_empty(gl.vessel_code) = false
      AND substring(gl.sub_group_code,1,1)::int IN (4,5,9)
      AND gl.company_code = p_company_code
    GROUP BY
        CASE WHEN substring(gl.sub_group_code,1,1)::int = 4 THEN 4 ELSE 5 END,
        gl.sub_group_code,
        gl.vessel_code,
        gl.voyage_code,
        voy.sailing_month
),

base AS (
    SELECT
        br.grp,

        CASE WHEN br.grp = 4 THEN 'REVENUE' ELSE 'COST OF REVENUE' END AS rev_type,

        CASE
            WHEN br.vessel_code = 'MRNEP' THEN 'Marsa Neptune'
            WHEN br.vessel_code = 'MAVY'  THEN 'Marsa Victory'
            WHEN br.vessel_code = 'MARZ'  THEN 'Marsa Zenith'
            WHEN br.vessel_code = 'MARI'  THEN 'Marsa Ivy'
            WHEN br.vessel_code = 'MRVI'  THEN 'Marsa Virgo'
            ELSE 'Outsourced Vessels'
        END AS vessel_name_calc,

        br.voyage_code,
        br.sailing_month,
        SUM(br.usd_val) AS usd_val,

        CASE
            WHEN br.vessel_code = 'MRNEP' THEN 1
            WHEN br.vessel_code = 'MAVY'  THEN 2
            WHEN br.vessel_code = 'MARZ'  THEN 3
            WHEN br.vessel_code = 'MARI'  THEN 4
            WHEN br.vessel_code = 'MRVI'  THEN 5
            ELSE 6
        END AS vessel_order

    FROM base_raw br
    GROUP BY
        br.grp,
        br.vessel_code,
        br.voyage_code,
        br.sailing_month,
        vessel_name_calc
),

final_data AS (
    SELECT
        CASE WHEN b.grp = 4 THEN 1 ELSE 2 END AS main_order,
        b.vessel_order,

        ROW_NUMBER() OVER (
            PARTITION BY b.sailing_month, b.grp, b.vessel_name_calc
            ORDER BY b.voyage_code
        )::INT AS sub_order,

        b.rev_type,
        b.vessel_name_calc AS vessel_name,
        '   V.' || b.voyage_code AS particulars,

        b.usd_val AS usd,
        ROUND(b.usd_val * 3.6725, 2) AS aed,

        b.sailing_month,
        UPPER(TO_CHAR(b.sailing_month, 'Month')) AS sailing_month_label

    FROM base b
)

SELECT fd.main_order, fd.vessel_order, fd.sub_order, fd.rev_type,
       fd.vessel_name, fd.particulars, fd.usd, fd.aed,
       fd.sailing_month, TRIM(fd.sailing_month_label)
FROM final_data fd
ORDER BY fd.sailing_month, fd.main_order, fd.vessel_order, fd.sub_order;

END;
$function$;


-- ----------------------------------------------------------------------------
-- Sheet 5 — Notes to FS PG-5 : vessel/voyage profitability (revenue - cost)
-- ----------------------------------------------------------------------------
DROP FUNCTION IF EXISTS public.fn_mis_vessel_voyage_report_5th_sheet(text, text, text);

CREATE FUNCTION public.fn_mis_vessel_voyage_report_5th_sheet(
        p_company_code text,
        p_from_date    text,
        p_to_date      text)
 RETURNS TABLE(main_order          integer,
               vessel_order        integer,
               sub_order           integer,
               vessel_name         text,
               particulars         text,
               usd                 numeric,
               aed                 numeric,
               sailing_month       date,
               sailing_month_label text)
 LANGUAGE plpgsql
AS $function$
BEGIN

RETURN QUERY

WITH voy AS (
    SELECT sm.voyage_id, sm.sailing_month
    FROM   vw_mis_voyage_sailing_month sm
    WHERE  sm.sailing_month BETWEEN DATE_TRUNC('month', TO_DATE(p_from_date,'dd/mm/yyyy'))::DATE
                               AND DATE_TRUNC('month', TO_DATE(p_to_date  ,'dd/mm/yyyy'))::DATE
),

base_raw AS (
    SELECT
        substring(gl.sub_group_code,1,1)::int AS grp,
        gl.vessel_code,
        gl.voyage_code,
        voy.sailing_month,
        SUM(COALESCE(gl.credit,0) - COALESCE(gl.debit,0)) AS usd_val
    FROM general_ledger gl
    JOIN voy ON voy.voyage_id = gl.voyage_code
    WHERE null_or_empty(gl.vessel_code) = false
      AND substring(gl.sub_group_code,1,1)::int IN (4,5,9)
      AND gl.company_code = p_company_code
    GROUP BY gl.sub_group_code, gl.vessel_code, gl.voyage_code, voy.sailing_month
),

base AS (
    SELECT
        CASE
            WHEN br.vessel_code = 'MRNEP' THEN 'Marsa Neptune'
            WHEN br.vessel_code = 'MAVY'  THEN 'Marsa Victory'
            WHEN br.vessel_code = 'MARZ'  THEN 'Marsa Zenith'
            WHEN br.vessel_code = 'MARI'  THEN 'Marsa Ivy'
            WHEN br.vessel_code = 'MRVI'  THEN 'Marsa Virgo'
            ELSE 'Outsourced Vessels'
        END AS vessel_name_calc,

        br.voyage_code,
        br.sailing_month,

        CASE
            WHEN br.vessel_code = 'MRNEP' THEN 1
            WHEN br.vessel_code = 'MAVY'  THEN 2
            WHEN br.vessel_code = 'MARZ'  THEN 3
            WHEN br.vessel_code = 'MARI'  THEN 4
            WHEN br.vessel_code = 'MRVI'  THEN 5
            ELSE 6
        END AS vessel_order,

        -- group 4 = revenue (credit positive); groups 5 and 9 = cost (debit, so
        -- credit-debit is already negative). Profit = revenue + cost_signed.
        SUM(CASE WHEN br.grp = 4 THEN br.usd_val ELSE 0 END) AS revenue_val,
        SUM(CASE WHEN br.grp IN (5,9) THEN br.usd_val ELSE 0 END) AS cost_val_signed

    FROM base_raw br
    GROUP BY br.vessel_code, br.voyage_code, br.sailing_month
),

final_data AS (
    SELECT
        3 AS main_order,
        b.vessel_order,

        ROW_NUMBER() OVER (
            PARTITION BY b.sailing_month, b.vessel_name_calc
            ORDER BY b.voyage_code
        )::INT AS sub_order,

        b.vessel_name_calc AS vessel_name,
        '   V.' || b.voyage_code AS particulars,

        (b.revenue_val + b.cost_val_signed) AS profit_usd,
        ROUND((b.revenue_val + b.cost_val_signed) * 3.6725, 2) AS profit_aed,

        b.sailing_month

    FROM base b
),

total_row AS (
    SELECT
        3 AS main_order,
        999 AS vessel_order,
        999 AS sub_order,
        'Total Voyage profitability' AS vessel_name,
        NULL::text AS particulars,
        SUM(fd.profit_usd) AS profit_usd,
        ROUND(SUM(fd.profit_usd) * 3.6725, 2) AS profit_aed,
        NULL::date AS sailing_month
    FROM final_data fd
)

SELECT t.main_order, t.vessel_order, t.sub_order, t.vessel_name, t.particulars,
       t.usd, t.aed, t.sailing_month,
       TRIM(COALESCE(UPPER(TO_CHAR(t.sailing_month,'Month')), '')) AS sailing_month_label
FROM (
    SELECT fd.main_order, fd.vessel_order, fd.sub_order, fd.vessel_name,
           fd.particulars, fd.profit_usd AS usd, fd.profit_aed AS aed, fd.sailing_month
    FROM final_data fd
    UNION ALL
    SELECT tr.main_order, tr.vessel_order, tr.sub_order, tr.vessel_name,
           tr.particulars, tr.profit_usd AS usd, tr.profit_aed AS aed, tr.sailing_month
    FROM total_row tr
) t
-- NULLS LAST keeps the grand total (sailing_month IS NULL) at the bottom
ORDER BY t.sailing_month NULLS LAST, t.main_order, t.vessel_order, t.sub_order;

END;
$function$;
