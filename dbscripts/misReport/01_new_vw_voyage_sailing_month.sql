-- ============================================================================
-- MIS Report — 01 of 03   ***  NEW OBJECT  ***
-- Date   : 2026-10-09
-- Target : marsa_02_10
--
-- Creates ONE new view. Nothing pre-existing is touched by this file.
--
--   vw_mis_voyage_sailing_month   (new)
--
-- Run order: this file FIRST. Both 02 and 03 reference this view.
--
-- WHY
-- ---
-- Client requirements 4 and 7 need a voyage to belong to the month it sailed.
-- Nothing in MIS had ever read loading_summary.sailing_dt — every figure was
-- bucketed by general_ledger.ledger_dt (the accounting month), and sheet 3's
-- voyage counts by voyage.sch_end_date (the completion month).
--
-- Sailing month is taken at CYCLE level, as MIN(sailing_dt) per voyage_id, not
-- per port call. general_ledger cannot support port-call money: revenue rows
-- carry no port_seq at all and 20% carry no port_code, and cost has
-- voyage-level rows at port_seq = 0 (charter hire, bunker, EWRI) belonging to
-- no single port. Splitting money per port call would orphan a fifth of
-- revenue plus all voyage-level cost.
--
-- Fallback: a voyage with no loadings yet takes voyage.sch_start_date, whose
-- month matches the first sailing_dt month on every voyage that does have
-- loadings.
-- ============================================================================

-- ----------------------------------------------------------------------------
-- Shared helper: the sailing month of every voyage (the "cycle" month).
-- ----------------------------------------------------------------------------
CREATE OR REPLACE VIEW public.vw_mis_voyage_sailing_month AS
SELECT v.voyage_id,
       v.vessel_id,
       v.sector_id,
       COALESCE(
           DATE_TRUNC('month', MIN(l.sailing_dt))::DATE,
           DATE_TRUNC('month', v.sch_start_date)::DATE
       )                                           AS sailing_month,
       MIN(l.sailing_dt)::DATE                     AS first_sailing_dt,
       MAX(l.sailing_dt)::DATE                     AS last_sailing_dt,
       COUNT(DISTINCT l.pol)                       AS port_calls
FROM   voyage v
LEFT   JOIN loading_summary l ON l.voyage_id = v.voyage_id
GROUP  BY v.voyage_id, v.vessel_id, v.sector_id, v.sch_start_date;

COMMENT ON VIEW public.vw_mis_voyage_sailing_month IS
'MIS: sailing month of a voyage (cycle) = month of MIN(loading_summary.sailing_dt), '
'falling back to voyage.sch_start_date when the voyage has no loadings yet. '
'Added 2026-10-09 for MIS Report requirements 4, 7, 10 and 12.';

