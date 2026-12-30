-- ============================================================================
-- MIS Report — 03 of 03   ***  NEW OBJECTS  ***
-- Date   : 2026-10-09
-- Target : marsa_02_10
--
-- Client requirements 10, 11, 12, 14, 15, 16.
-- Both objects are NEW. Nothing existing is altered by this script.
--
-- STATUS RULES — all three reuse logic that already exists in the application;
-- none of them is invented here.
--
-- TDR      : TDR == loading_summary. A port call is approved when
--            approved_by IS NOT NULL. Same test as
--            DashBoardQueryUtil.Booking_created_tdr_not_approved and
--            fn_rvc_report_temp. Rolled up to the voyage: Completed only when
--            EVERY loading is approved; any one pending => Pending. A voyage
--            with no loadings at all is Pending (nothing has sailed//loaded yet).
--
-- INVOICE  : "every approved loading has an invoice", via
--              loading_summary.loading_id
--                -> bill_of_lading_hdr.loading_no
--                -> singleinvoice_bl_dtl.bl_no
--                -> singleinvoice_hdr
--            A BL listed in revenue_completion_close with
--            revenve_close = 'Not to be Invoiced' counts as satisfied — those
--            are deliberately never invoiced (remarks: "Billed in One Off Group
--            Invoice"), and without this the status could never complete.
--            generalinvoice_hdr is intentionally NOT consulted: all of its rows
--            are blrelated = 'N' and keyed by voyage+POL rather than BL, so it
--            is a separate non-BL invoice family.
--            NOTE: invoice_approval and loading_details both look like they
--            should carry this, but both tables are empty — do not use them.
--
-- COST     : ported verbatim from EstimatesQueryUtil.ESTIMATE_POSTING_JOIN and
--            the label logic in EstimatesList.jsp (lines 130-141), i.e. the
--            Cost Validation list's own rule:
--                status = 'P'                     -> Pending
--                est_lines > 0, est_posted >= est_lines -> Completed
--                est_lines > 0, est_posted <  est_lines -> Pending (Partially Approved)
--                est_lines = 0, status = 'A'       -> Completed
--            estimates.status is deliberately NOT trusted on its own: the
--            comment in EstimatesQueryUtil records that it goes stale as ports
--            are posted later, which is why the list switched to the counts.
-- ============================================================================


-- ----------------------------------------------------------------------------
-- Month dropdown: the sailing months that actually have voyages for a company.
-- ----------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION public.fn_mis_sailing_months(p_company_code text)
 RETURNS TABLE(sailing_month       date,
               sailing_month_label text,
               month_text          text,
               voyages             integer)
 LANGUAGE sql
AS $function$
    SELECT sm.sailing_month,
           TRIM(UPPER(TO_CHAR(sm.sailing_month,'Month')))
               || ' ' || TO_CHAR(sm.sailing_month,'YYYY')   AS sailing_month_label,
           TO_CHAR(sm.sailing_month,'MM/YYYY')              AS month_text,
           COUNT(*)::int                                    AS voyages
    FROM   vw_mis_voyage_sailing_month sm
    JOIN   voyage v         ON v.voyage_id  = sm.voyage_id
    LEFT   JOIN sector_master s ON s.sector_code = sm.sector_id
    WHERE  sm.sailing_month IS NOT NULL
      AND  COALESCE(s.sec_company_code, v.company_wise) = p_company_code
    GROUP  BY sm.sailing_month
    ORDER  BY sm.sailing_month DESC;
$function$;

COMMENT ON FUNCTION public.fn_mis_sailing_months(text) IS
'MIS Report month filter. Sailing months (from vw_mis_voyage_sailing_month) that '
'have at least one voyage for the company. Added 2026-10-09.';


-- ----------------------------------------------------------------------------
-- The Vessel/Voyage list itself.
-- ----------------------------------------------------------------------------
DROP FUNCTION IF EXISTS public.fn_mis_vessel_voyage_status(text, text, text);

CREATE FUNCTION public.fn_mis_vessel_voyage_status(
        p_company_code text,
        p_from_date    text,
        p_to_date      text)
 RETURNS TABLE(vessel_code         text,
               vessel_name         text,
               voyage_code         text,
               sector_name         text,
               sailing_month       date,
               sailing_month_label text,
               first_sailing_dt    date,
               port_calls          integer,
               tdr_total           integer,
               tdr_approved        integer,
               tdr_pending         integer,
               ports_pending       integer,
               tdr_status          text,
               bl_total            integer,
               bl_invoiced         integer,
               bl_pending          integer,
               invoice_status      text,
               est_lines           integer,
               est_posted          integer,
               cost_status         text,
               cost_remark         text,
               vsl_operation_flag  text,
               all_completed       boolean)
 LANGUAGE plpgsql
AS $function$
BEGIN

RETURN QUERY

WITH voy AS (
    SELECT sm.voyage_id, sm.vessel_id, sm.sector_id,
           sm.sailing_month, sm.first_sailing_dt, sm.port_calls
    FROM   vw_mis_voyage_sailing_month sm
    WHERE  sm.sailing_month BETWEEN DATE_TRUNC('month', TO_DATE(p_from_date,'dd/mm/yyyy'))::DATE
                               AND DATE_TRUNC('month', TO_DATE(p_to_date  ,'dd/mm/yyyy'))::DATE
),

-- TDR: one row per voyage
tdr AS (
    SELECT l.voyage_id,
           COUNT(*)::int                                                      AS tdr_total,
           COUNT(*) FILTER (WHERE l.approved_by IS NOT NULL)::int             AS tdr_approved,
           COUNT(*) FILTER (WHERE l.approved_by IS NULL)::int                 AS tdr_pending,
           COUNT(DISTINCT l.pol) FILTER (WHERE l.approved_by IS NULL)::int    AS ports_pending
    FROM   loading_summary l
    JOIN   voy ON voy.voyage_id = l.voyage_id
    GROUP  BY l.voyage_id
),

-- Invoice: BLs raised off approved loadings, and how many are settled
bl AS (
    SELECT l.voyage_id,
           COUNT(DISTINCT b.bl_no)::int AS bl_total,
           COUNT(DISTINCT b.bl_no) FILTER (
               WHERE si.bl_no IS NOT NULL OR rc.bl_no IS NOT NULL
           )::int                       AS bl_invoiced
    FROM   loading_summary l
    JOIN   voy ON voy.voyage_id = l.voyage_id
    JOIN   bill_of_lading_hdr b ON b.loading_no = l.loading_id
    LEFT   JOIN (SELECT DISTINCT bl_no FROM singleinvoice_bl_dtl) si
           ON si.bl_no = b.bl_no
    LEFT   JOIN (SELECT DISTINCT bl_no FROM revenue_completion_close
                 WHERE revenve_close = 'Not to be Invoiced') rc
           ON rc.bl_no = b.bl_no
    WHERE  l.approved_by IS NOT NULL
    GROUP  BY l.voyage_id
),

-- Cost: ESTIMATE_POSTING_JOIN from EstimatesQueryUtil, ported as-is
est AS (
    SELECT x.estimatecode,
           COUNT(*)::int                             AS est_lines,
           COUNT(*) FILTER (WHERE x.posted)::int     AS est_posted
    FROM (
        SELECT d.estimatecode,
               (d.is_approved = 'Y'
                OR (d.costtype = 'Port Wise Charter Hire Cost'
                    AND COALESCE(ch.posted, false))) AS posted
        FROM   estimates_dtl d
        LEFT   JOIN (SELECT estimatecode,
                            bool_or(ROUND(COALESCE(approved_amount,0)::numeric,2) > 0
                                    AND journal_no IS NOT NULL) AS posted
                     FROM   estimates_dtl
                     WHERE  costtype = 'Charter Hire Cost'
                     GROUP  BY estimatecode) ch
               ON ch.estimatecode = d.estimatecode
        WHERE  d.port_sequence > 0
          AND  d.charges > 0
          AND  d.costtype IN ('Port Wise Bunker LSMGO',
                              'Port Wise Bunker VLSFO',
                              'Port Wise Charter Hire Cost')
        UNION ALL
        SELECT d.estimatecode, d.journal_no IS NOT NULL
        FROM   estimates_dtl d
        WHERE  d.charges > 0
          AND  d.costtype IN ('Charterers Liability Cover','AWRP','EWRI','KR',
                              'LOH','ARMED GUARDS','CREW BONUS')
    ) x
    GROUP BY x.estimatecode
),

rolled AS (
    SELECT
        voy.vessel_id::text                                   AS vessel_code,
        COALESCE(vm.vessel_name, voy.vessel_id)::text          AS vessel_name,
        voy.voyage_id::text                                    AS voyage_code,
        COALESCE(s.sector_name, voy.sector_id)::text           AS sector_name,
        voy.sailing_month,
        TRIM(UPPER(TO_CHAR(voy.sailing_month,'Month')))
            || ' ' || TO_CHAR(voy.sailing_month,'YYYY')        AS sailing_month_label,
        voy.first_sailing_dt,
        COALESCE(voy.port_calls,0)::int                        AS port_calls,

        COALESCE(tdr.tdr_total,0)::int                         AS tdr_total,
        COALESCE(tdr.tdr_approved,0)::int                      AS tdr_approved,
        COALESCE(tdr.tdr_pending,0)::int                       AS tdr_pending,
        COALESCE(tdr.ports_pending,0)::int                     AS ports_pending,

        CASE WHEN COALESCE(tdr.tdr_total,0) = 0        THEN 'Pending'
             WHEN COALESCE(tdr.tdr_pending,0) = 0      THEN 'Completed'
             ELSE 'Pending' END                                AS tdr_status,

        COALESCE(bl.bl_total,0)::int                           AS bl_total,
        COALESCE(bl.bl_invoiced,0)::int                        AS bl_invoiced,
        (COALESCE(bl.bl_total,0) - COALESCE(bl.bl_invoiced,0))::int AS bl_pending,

        CASE WHEN COALESCE(bl.bl_total,0) = 0                              THEN 'Pending'
             WHEN COALESCE(bl.bl_total,0) = COALESCE(bl.bl_invoiced,0)      THEN 'Completed'
             ELSE 'Pending' END                                AS invoice_status,

        COALESCE(est.est_lines,0)::int                         AS est_lines,
        COALESCE(est.est_posted,0)::int                        AS est_posted,

        CASE WHEN e.voyage_code IS NULL                        THEN 'Pending'
             WHEN e.status = 'P'                               THEN 'Pending'
             WHEN COALESCE(est.est_lines,0) > 0
                  AND COALESCE(est.est_posted,0) >= est.est_lines THEN 'Completed'
             WHEN COALESCE(est.est_lines,0) > 0                THEN 'Pending'
             WHEN e.status = 'A'                               THEN 'Completed'
             ELSE 'Pending' END                                AS cost_status,

        -- 0/0 is ambiguous on its own: a third-party voyage has no estimate at
        -- all (Cost Validation excludes vsl_operation_flag 'T'), which is not
        -- the same as an estimate whose countable lines are simply unposted.
        CASE WHEN e.voyage_code IS NULL AND v.vsl_operation_flag = 'T'
                                              THEN 'Third party - no Cost Validation estimate'
             WHEN e.voyage_code IS NULL       THEN 'No estimate raised'
             WHEN e.status = 'P'              THEN 'Pending approval'
             WHEN COALESCE(est.est_lines,0) > 0
                  THEN COALESCE(est.est_posted,0) || '/' || est.est_lines || ' lines posted'
             WHEN e.status = 'A'              THEN 'Approved, no port-wise lines'
             WHEN e.status = 'PA'             THEN 'Partially approved, no port-wise lines'
             ELSE 'Not approved' END                           AS cost_remark,

        COALESCE(v.vsl_operation_flag, '')::text               AS vsl_operation_flag

    FROM   voy
    LEFT   JOIN vessel_master vm ON vm.vessel_code  = voy.vessel_id
    LEFT   JOIN sector_master s  ON s.sector_code   = voy.sector_id
    LEFT   JOIN voyage v         ON v.voyage_id     = voy.voyage_id
    LEFT   JOIN tdr              ON tdr.voyage_id   = voy.voyage_id
    LEFT   JOIN bl               ON bl.voyage_id    = voy.voyage_id
    LEFT   JOIN estimates e      ON e.voyage_code   = voy.voyage_id
    LEFT   JOIN est              ON est.estimatecode = e.estimate_code
    WHERE  COALESCE(s.sec_company_code, v.company_wise) = p_company_code
)
SELECT r.vessel_code, r.vessel_name, r.voyage_code, r.sector_name,
       r.sailing_month, r.sailing_month_label, r.first_sailing_dt, r.port_calls,
       r.tdr_total, r.tdr_approved, r.tdr_pending, r.ports_pending, r.tdr_status,
       r.bl_total, r.bl_invoiced, r.bl_pending, r.invoice_status,
       r.est_lines, r.est_posted, r.cost_status, r.cost_remark, r.vsl_operation_flag,
       (r.tdr_status = 'Completed'
        AND r.invoice_status = 'Completed'
        AND r.cost_status = 'Completed')                       AS all_completed
FROM   rolled r
ORDER  BY r.sailing_month, r.vessel_name, r.voyage_code;

END;
$function$;

COMMENT ON FUNCTION public.fn_mis_vessel_voyage_status(text, text, text) IS
'MIS Report Vessel/Voyage list with Port Calls TDR / Invoice / Cost status, '
'bucketed by sailing month. TDR = loading_summary.approved_by; Invoice = every '
'approved loading has an invoice via bill_of_lading_hdr -> singleinvoice_bl_dtl '
'(revenue_completion_close ''Not to be Invoiced'' counts as satisfied); Cost = '
'EstimatesQueryUtil.ESTIMATE_POSTING_JOIN est_posted >= est_lines. '
'Added 2026-10-09.';
