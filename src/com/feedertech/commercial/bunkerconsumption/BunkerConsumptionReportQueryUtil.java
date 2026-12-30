package com.feedertech.commercial.bunkerconsumption;

/**
 * SQL string constants for the Bunker Consumption Report screen.
 * Format SQL via SQL Developer's "Java string literal 2" before
 * placing here, per the project's ReadMe convention.
 */
public class BunkerConsumptionReportQueryUtil {

    // -------------------------------------------------------------
    // Main query - delegates to the new SQL function
    //   bunker_consumption_calc_range(vessel, company, fromDate, toDate)
    // and CONSOLIDATES the per-leg rows into:
    //     * one BUNKER SUPPLY row per leg where supply_fo > 0 OR supply_do > 0
    //     * one BUNKER CONSUMPTION row per voyage (sum of leg consumption,
    //       closing ROB = last leg's balance, expense_voucher carried over)
    // The drill-down screen re-uses bunker_consumption_calc(voyage) directly
    // to show the underlying per-port arrival/departure events.
    // -------------------------------------------------------------
    public static final String GET_BUNKER_CONSUMPTION_REPORT =
        " WITH raw AS ( "
      + "      SELECT * FROM bunker_consumption_calc_range(:vesselCode, :companyCode, "
      + "                                                  :fromDate, :toDate) "
      + " ), "
      + " supplies AS ( "
      + "      SELECT r.voyage_id, "
      + "             r.vessel_name, "
      + "             r.port, "
      + "             r.arrival_departure_dt, "
      + "             false::boolean              AS flag_bunker_consumption, "
      + "             r.supply_fo, "
      + "             r.supply_do, "
      + "             COALESCE(po_info.rate_fo, r.rate_fo) AS rate_fo, "
      + "             COALESCE(po_info.rate_go, r.rate_do) AS rate_do, "
      + "             0::numeric                  AS consumption_fo, "
      + "             0::numeric                  AS consumption_do, "
      + "             r.balance_fo, "
      + "             r.balance_do, "
      + "             r.expense_voucher, "
      + "             po_info.pinv               AS pinv, "
      + "             1                           AS sort_kind "
      + "      FROM   raw r "
      + "      LEFT   JOIN LATERAL ( "
      + "             /* Match the supply event to its purchase order. Prefer "
      + "                exact (voyage_id + supplied_port) match; fall back "
      + "                to voyage_id alone when port codes diverge between "
      + "                Operations (bunker_consumption_calc port name) and "
      + "                Finance (po_bunker_supplied.supplied_port) - this is "
      + "                a known data inconsistency (e.g. MRVI-2601 supply at "
      + "                SARGT but PO recorded as SAJED). Order by exact "
      + "                port match first, then latest supplied_dt; LIMIT 1. "
      + "                con_rate column is null in source data; effective "
      + "                rate = amount_usd / quantity_delivered. "
      + "                Bunker type groups per bunker_type master: "
      + "                FO = BT001 / BT009 / BT012; GO = BT002 / BT010. */ "
      + "             SELECT po.purchase_inv_no AS pinv, "
      + "                    MAX(CASE WHEN d.bunker_type_id IN ('BT001','BT009','BT012') "
      + "                             THEN ROUND(d.amount_usd "
      + "                                        / NULLIF(d.quantity_delivered, 0), 2) "
      + "                        END) AS rate_fo, "
      + "                    MAX(CASE WHEN d.bunker_type_id IN ('BT002','BT010') "
      + "                             THEN ROUND(d.amount_usd "
      + "                                        / NULLIF(d.quantity_delivered, 0), 2) "
      + "                        END) AS rate_go "
      + "             FROM   po_bunker_supplied po "
      + "             LEFT   JOIN po_bunker_supplied_dtl d "
      + "                    ON d.purchase_order_no = po.purchase_order_no "
      + "             WHERE  po.voyage_id = r.voyage_id "
      + "             GROUP  BY po.purchase_order_no, po.purchase_inv_no, "
      + "                      po.supplied_port, po.supplied_dt "
      + "             ORDER  BY (CASE WHEN po.supplied_port = r.port THEN 0 ELSE 1 END), "
      + "                      po.supplied_dt DESC "
      + "             LIMIT  1 "
      + "      ) po_info ON true "
      + "      WHERE  COALESCE(r.supply_fo, 0) > 0 OR COALESCE(r.supply_do, 0) > 0 "
      + " ), "
      + " voyage_totals AS ( "
      + "      SELECT r.voyage_id, "
      + "             MAX(r.vessel_name)          AS vessel_name, "
      + "             (SELECT r2.port FROM raw r2 "
      + "                WHERE  r2.voyage_id = r.voyage_id "
      + "                ORDER  BY to_timestamp(r2.arrival_departure_dt, "
      + "                                       'DD-MM-YYYY HH24:MI') DESC "
      + "                LIMIT  1)                AS port, "
      + "             (SELECT r2.arrival_departure_dt FROM raw r2 "
      + "                WHERE  r2.voyage_id = r.voyage_id "
      + "                ORDER  BY to_timestamp(r2.arrival_departure_dt, "
      + "                                       'DD-MM-YYYY HH24:MI') DESC "
      + "                LIMIT  1)                AS arrival_departure_dt, "
      + "             true::boolean               AS flag_bunker_consumption, "
      + "             0::numeric                  AS supply_fo, "
      + "             0::numeric                  AS supply_do, "
      + "             MAX(r.rate_fo)              AS rate_fo, "
      + "             MAX(r.rate_do)              AS rate_do, "
      + "             SUM(r.consumption_fo)       AS consumption_fo, "
      + "             SUM(r.consumption_do)       AS consumption_do, "
      + "             (SELECT r2.balance_fo FROM raw r2 "
      + "                WHERE  r2.voyage_id = r.voyage_id "
      + "                ORDER  BY to_timestamp(r2.arrival_departure_dt, "
      + "                                       'DD-MM-YYYY HH24:MI') DESC "
      + "                LIMIT  1)                AS balance_fo, "
      + "             (SELECT r2.balance_do FROM raw r2 "
      + "                WHERE  r2.voyage_id = r.voyage_id "
      + "                ORDER  BY to_timestamp(r2.arrival_departure_dt, "
      + "                                       'DD-MM-YYYY HH24:MI') DESC "
      + "                LIMIT  1)                AS balance_do, "
      + "             MAX(r.expense_voucher)      AS expense_voucher, "
      + "             NULL::varchar               AS pinv, "
      + "             2                           AS sort_kind "
      + "      FROM   raw r "
      + "      GROUP  BY r.voyage_id "
      + " ) "
      + " SELECT voyage_id, "
      + "        vessel_name, "
      + "        port, "
      + "        arrival_departure_dt, "
      + "        flag_bunker_consumption, "
      + "        supply_fo, "
      + "        supply_do, "
      + "        rate_fo, "
      + "        rate_do, "
      + "        consumption_fo, "
      + "        consumption_do, "
      + "        balance_fo, "
      + "        balance_do, "
      + "        expense_voucher, "
      + "        pinv "
      + " FROM   (SELECT * FROM supplies "
      + "         UNION ALL "
      + "         SELECT * FROM voyage_totals) u "
      + " ORDER  BY voyage_id, "
      + "           sort_kind, "
      + "           to_timestamp(arrival_departure_dt, 'DD-MM-YYYY HH24:MI') ";

    // -------------------------------------------------------------
    // Opening balance - latest closing ROB just BEFORE :fromDate for the
    // same vessel/company. Empty result means there was no prior voyage
    // activity in the system; the screen renders 0 / blank in that case.
    // -------------------------------------------------------------
    public static final String GET_OPENING_BALANCE =
        " WITH raw AS ( "
      + "      SELECT * FROM bunker_consumption_calc_range(:vesselCode, :companyCode, "
      + "                                                  (:fromDate::date - INTERVAL '365 day')::date, "
      + "                                                  (:fromDate::date - INTERVAL '1 day')::date) "
      + " ) "
      + " SELECT arrival_departure_dt AS opening_dt, "
      + "        balance_fo           AS opening_fo, "
      + "        balance_do           AS opening_do "
      + " FROM   raw "
      + " ORDER  BY to_timestamp(arrival_departure_dt, 'DD-MM-YYYY HH24:MI') DESC "
      + " LIMIT  1 ";

    // -------------------------------------------------------------
    // Voyage detail (drill-down). Header + leg rows. Re-uses the
    // existing per-voyage function so consumption / ROB stay
    // consistent with the consolidated list.
    // -------------------------------------------------------------
    public static final String GET_VOYAGE_DETAIL_HEADER =
        " SELECT v.voyage_id, "
      + "        vm.vessel_name, "
      + "        (CASE WHEN v.vsl_operation_flag IN ('C','J') THEN 'Chartered' "
      + "              WHEN v.vsl_operation_flag IN ('T','U') THEN 'Third Party' "
      + "              ELSE 'Owned' END) AS vessel_type, "
      + "        cm.company_name, "
      + "        sm.sector_name, "
      + "        v.sch_start_date, "
      + "        (SELECT port FROM bunker_consumption_calc(v.voyage_id) "
      + "          WHERE  next_voyage_flag = false "
      + "          ORDER  BY port_sequence "
      + "          LIMIT  1) AS first_port "
      + " FROM   voyage v "
      + " JOIN   vessel_master  vm ON vm.vessel_code  = v.vessel_id "
      + " LEFT   JOIN company_master cm ON cm.company_code = v.company_wise "
      + " LEFT   JOIN sector_master  sm ON sm.sector_code = v.sector_id "
      + " WHERE  v.voyage_id = :voyageId ";

    public static final String GET_VOYAGE_DETAIL_LEGS =
        " SELECT port, "
      + "        arrival_departure_dt, "
      + "        port_sequence, "
      + "        vslfo_bunker_re_ar_dep AS supply_fo, "
      + "        lsmgo_bunker_re_ar_dep AS supply_do, "
      + "        vslfo_bunker_ar_dep    AS rob_fo, "
      + "        lsmgo_bunker_ar_dep    AS rob_do, "
      + "        sno, "
      + "        flag_bunker_consumption "
      + " FROM   bunker_consumption_calc(:voyageId) "
      + " WHERE  next_voyage_flag = false "
      + " ORDER  BY to_timestamp(arrival_departure_dt, 'DD-MM-YYYY HH24:MI'), sno ";

    // -------------------------------------------------------------
    // Dropdown queries - simple {id, text} pairs for <selectivity>.
    // Matches the conventions used elsewhere in the codebase: no
    // active-flag filter (those master tables don't expose one
    // consistently), and the vessel text uses the code-name format
    // ("MAVY - MARSALINER VICTORY") that the rest of the app uses.
    // -------------------------------------------------------------
    public static final String GET_COMPANY_LIST =
        " SELECT company_code AS id, company_name AS text "
      + " FROM   company_master "
      + " ORDER  BY company_name ";

    public static final String GET_VESSEL_LIST =
        " SELECT DISTINCT vessel_code AS id, "
      + "        vessel_code || ' - ' || vessel_name AS text "
      + " FROM   vessel_master "
      + " ORDER  BY vessel_code ";
}
