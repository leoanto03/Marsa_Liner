package com.feedertech.operations.voyage.preVoyageEstimation;

public class VoyageEstimationQueryUtil {
	
	/*
	 * Every join is a LEFT JOIN on purpose: the estimate's voyage number is free text and
	 * sometimes carries no vessel prefix, so an estimate must still be listed even when it
	 * matches no voyage. Same reason the vessel and service come back empty rather than
	 * dropping the row.
	 */
	/*
	 * P&L - Forecast is worked out here with the screen's own formula, so the list never
	 * disagrees with the estimate: matrix revenue (diagonal excluded) less
	 * port charge + bunker + EWRI + misc + others + R/V days x charter hire.
	 * Voyage date / status follow the voyage itself: commencement (else the schedule
	 * start) and Completed once Voyage Costing has a completion date.
	 *
	 * Summary on the list (04-Dec-2026): every cost line, revenue and TEU, forecast and
	 * actual. The actuals are worked out live with the screen's own rules, so they never
	 * wait for a save - costs from the ledger grouped as in GET_ACTUAL_COSTING (0 until
	 * posted), revenue / TEU / tons as GET_ACTUAL_LOADING (approved loadings, BL-wise
	 * invoices less approved credit notes), R/V days from Voyage Details once the voyage is
	 * completed, else the figure saved with the forecast. The ledger and the loadings are
	 * summed once per voyage for the whole list (the ledger has no voyage index).
	 * P&L - Actuals is NULL while nothing is posted or loaded for the voyage.
	 */
	public static final String GET_LIST = "WITH fv AS ( " +
		    "  SELECT DISTINCT CASE WHEN voyage_no ~ '-' THEN voyage_no ELSE vessel_code || '-' || voyage_no END AS voyage_id " +
		    "  FROM voyage_estimation_hdr " +
		    "), led AS ( " +
		    "  SELECT voyage_code, " +
		    "         " + LEDGER_SUM("account_head LIKE '5008%' AND account_head NOT IN (" + VoyageEstimationQueryUtil.MISC_ACCOUNT_HEADS + ")") +
		    "       + " + LEDGER_SUM("account_head LIKE '5001%'") +
		    "       + " + LEDGER_SUM("account_head LIKE '5012%'") + " AS port, " +
		    "         " + LEDGER_SUM("account_head LIKE '5002%'") + " AS bunker, " +
		    /* 50020001 FUEL OIL / 50020002 GAS OIL CONSUMPTION - the sheet's F.O / D.O columns */
		    "         " + LEDGER_SUM("account_head = '50020001'") + " AS bunker_fo, " +
		    "         " + LEDGER_SUM("account_head LIKE '5002%' AND account_head <> '50020001'") + " AS bunker_do, " +
		    "         " + LEDGER_SUM("account_head LIKE '5000%'") + " AS hire, " +
		    "         " + LEDGER_SUM("account_head = '" + VoyageEstimationQueryUtil.EWRI_ACCOUNT_HEAD + "'") + " AS ewri, " +
		    "         " + LEDGER_SUM("account_head IN (" + VoyageEstimationQueryUtil.MISC_ACCOUNT_HEADS + ")") + " AS misc, " +
		    "         " + LEDGER_SUM("SUBSTRING(account_head,1,4) NOT IN ('5000','5001','5002','5008','5012') " +
		    "                         AND account_head <> '" + VoyageEstimationQueryUtil.EWRI_ACCOUNT_HEAD + "' " +
		    "                         AND account_head NOT IN (" + VoyageEstimationQueryUtil.MISC_ACCOUNT_HEADS + ")") + " AS other, " +
		    "         COUNT(1) AS found " +
		    "  FROM   general_ledger " +
		    "  WHERE  SUBSTRING(account_head,1,1) IN ('5','6','8','9') " +
		    "  AND    voyage_code IN (SELECT voyage_id FROM fv) " +
		    "  GROUP  BY voyage_code " +
		    "), inv AS ( " +
		    "  SELECT b.voyage, bl.loading_no, SUM(ih.total) AS usd, SUM(COALESCE(cn.usd, 0)) AS cn_usd " +
		    "  FROM   singleinvoice_bl_dtl b " +
		    "         JOIN singleinvoice_hdr ih ON ih.invoice_no = b.invoice_no " +
		    "         JOIN bill_of_lading_hdr bl ON bl.bl_no = b.bl_no " +
		    "         LEFT JOIN (SELECT creditnote_invoice_no, SUM(bc_amount) AS usd " +
		    "                    FROM   creditnote_hdr " +
		    "                    WHERE  approved_by IS NOT NULL " +
		    "                    GROUP  BY creditnote_invoice_no) cn ON cn.creditnote_invoice_no = ih.invoice_no " +
		    "  WHERE  b.voyage IN (SELECT voyage_id FROM fv) " +
		    "  GROUP  BY b.voyage, bl.loading_no " +
		    "), ld AS ( " +
		    "  SELECT l.voyage_id, SUM(COALESCE(l.no_of_teus, 0)) AS teus, SUM(COALESCE(l.total_weight, 0)) AS tons, " +
		    "         SUM(COALESCE(inv.usd, 0) - COALESCE(inv.cn_usd, 0)) AS revenue, COUNT(1) AS found " +
		    "  FROM   loading_summary l " +
		    "         LEFT JOIN inv ON inv.loading_no = l.loading_id AND inv.voyage = l.voyage_id " +
		    "  WHERE  l.voyage_id IN (SELECT voyage_id FROM fv) " +
		    "  AND    l.bl_generated <> 'C' " +
		    "  AND    l.approved_by IS NOT NULL " +
		    "  AND    l.approved_dt IS NOT NULL " +
		    "  GROUP  BY l.voyage_id " +
		    /* the rotation actually called, in report order (the screen's Actuals POC) */
		    "), arr AS ( " +
		    "  SELECT a.voyage_id, " +
		    "         STRING_AGG(a.to_port, ' - ' ORDER BY CASE WHEN TRIM(a.port_sequence) ~ '^[0-9]+$' " +
		    "                                                   THEN TRIM(a.port_sequence)::INTEGER ELSE 9999 END, a.to_port) AS ports " +
		    "  FROM   vessel_arrival_hdr a " +
		    "  WHERE  a.voyage_id IN (SELECT voyage_id FROM fv) " +
		    "  GROUP  BY a.voyage_id " +
		    ") " +
		    "SELECT " +
		    "h.voyage_est_id as voyageEstId, " +
		    "h.vessel_code as vesselCode, " +
		    "vm.vessel_name as vesselName, " +
		    "h.voyage_no as voyageNo, " +
		    "h.poc, " +
		    "v.sector_id as serviceCode, " +
		    "sm.sector_name as serviceName, " +
		    "COALESCE(h.service_type, 'OWN') as serviceType, " +
		    "to_char(COALESCE(vd.commencedate, v.sch_start_date), 'DD/MM/YYYY') as voyageDate, " +
		    "to_char(COALESCE(vd.commencedate, v.sch_start_date), 'YYYY-MM') as voyageMonth, " +
		    /* free-text voyages ('tba', 'MARZ-2603a') match no voyage - no status rather than a false Ongoing */
		    "CASE WHEN v.voyage_id IS NULL THEN NULL " +
		    "     WHEN vd.completiondate IS NOT NULL THEN 'Completed' ELSE 'Ongoing' END as voyageStatus, " +
		    "ROUND(COALESCE(rev.revenue, 0) " +
		    "    - (COALESCE(pd.port_charge, 0) " +
		    "       + (COALESCE(h.vlso_sea,0) * COALESCE(pd.sea_days,0) + COALESCE(h.vlso_port,0) * COALESCE(pd.port_days,0)) * COALESCE(h.vlso_price,0) " +
		    "       + COALESCE(h.mgo_port,0) * COALESCE(pd.port_days,0) * COALESCE(h.mgo_price,0) " +
		    "       + COALESCE(h.other_charge,0) + COALESCE(h.ewri,0) + COALESCE(h.misc,0) " +
		    "       + COALESCE(h.rv_days,0) * COALESCE(h.charter_hire,0)), 2) as fcPl, " +
		    /* forecast summary lines - the same pieces fcPl adds up */
		    "ROUND(COALESCE(pd.port_charge, 0), 2) as fcPortCharge, " +
		    "ROUND((COALESCE(h.vlso_sea,0) * COALESCE(pd.sea_days,0) + COALESCE(h.vlso_port,0) * COALESCE(pd.port_days,0)) * COALESCE(h.vlso_price,0) " +
		    "    + COALESCE(h.mgo_port,0) * COALESCE(pd.port_days,0) * COALESCE(h.mgo_price,0), 2) as fcBunker, " +
		    "COALESCE(h.ewri,0) as ewri, COALESCE(h.misc,0) as misc, COALESCE(h.other_charge,0) as otherCharge, " +
		    "ROUND(COALESCE(h.rv_days,0) * COALESCE(h.charter_hire,0), 2) as fcHire, " +
		    "ROUND(COALESCE(rev.revenue, 0), 2) as fcRevenue, " +
		    "COALESCE(rev.teus, 0) as fcTeu, COALESCE(rev.tons, 0) as fcTon, " +
		    "COALESCE(h.rv_days,0) as rvdays, COALESCE(h.eff_teu,0) as eff_teu, " +
		    /* actual summary lines, live */
		    "COALESCE(ROUND(EXTRACT(EPOCH FROM (vd.completiondate - vd.commencedate))/86400.0, 2), h.act_rv_days, 0) as actRvdays, " +
		    "ROUND(COALESCE(led.port, 0), 2) as actPortChargeTotal, " +
		    "ROUND(COALESCE(led.bunker, 0), 2) as actBunkerCost, " +
		    "ROUND(COALESCE(led.ewri, 0), 2) as actEwri, " +
		    "ROUND(COALESCE(led.misc, 0), 2) as actMisc, " +
		    "ROUND(COALESCE(led.other, 0), 2) as actOtherCharge, " +
		    "ROUND(COALESCE(led.hire, 0), 2) as actTtlHire, " +
		    "ROUND(COALESCE(ld.revenue, 0), 2) as actRevenue, " +
		    "COALESCE(ld.teus, 0) as actTeu, COALESCE(ld.tons, 0) as actTon, " +
		    "COALESCE(led.found, 0) as ledgerRows, COALESCE(ld.found, 0) as blCount, " +
		    /* the business's "COMPLETED VOY" sheet layout (07-Dec-2026) */
		    "ROUND((COALESCE(h.vlso_sea,0) * COALESCE(pd.sea_days,0) + COALESCE(h.vlso_port,0) * COALESCE(pd.port_days,0)) * COALESCE(h.vlso_price,0), 2) as fcBunkerFo, " +
		    "ROUND(COALESCE(h.mgo_port,0) * COALESCE(pd.port_days,0) * COALESCE(h.mgo_price,0), 2) as fcBunkerDo, " +
		    "ROUND(COALESCE(led.bunker_fo, 0), 2) as actBunkerFo, " +
		    "ROUND(COALESCE(led.bunker_do, 0), 2) as actBunkerDo, " +
		    "NULLIF(CONCAT_WS(' - ', arr.ports, ec.to_port), '') as actPoc, " +
		    "to_char(vd.commencedate, 'DD-MM-YYYY HH24:MI') as voyStartDate, " +
		    "to_char(vd.completiondate, 'DD-MM-YYYY HH24:MI') as completionDate, " +
		    "UPPER(to_char(vd.completiondate, 'FMMonth YYYY')) as completedMonth, " +
		    "h.mgmt_review_status as mgmtReviewStatus, h.mgmt_remarks as mgmtRemarks, " +
		    "h.mgmt_reviewed_by as mgmtReviewedBy, to_char(h.mgmt_reviewed_date, 'DD/MM/YYYY HH24:MI') as mgmtReviewedDate, " +
		    "CASE WHEN COALESCE(led.found, 0) + COALESCE(ld.found, 0) = 0 THEN NULL " +
		    "     ELSE ROUND(COALESCE(ld.revenue, 0) - COALESCE(led.port, 0) - COALESCE(led.bunker, 0) - COALESCE(led.ewri, 0) " +
		    "              - COALESCE(led.misc, 0) - COALESCE(led.other, 0) - COALESCE(led.hire, 0), 2) END as actPl, " +
		    "h.version_no as versionNo, " +
		    "h.is_final as finalVersion, " +
		    "h.created_by as createdBy, " +
		    "to_char(h.created_date, 'DD/MM/YYYY') as createdDate " +
		    "FROM voyage_estimation_hdr h " +
		    "LEFT JOIN vessel_master vm ON vm.vessel_code = h.vessel_code " +
		    "LEFT JOIN voyage v ON v.voyage_id = CASE WHEN h.voyage_no ~ '-' " +
		    "                                         THEN h.voyage_no " +
		    "                                         ELSE h.vessel_code || '-' || h.voyage_no END " +
		    "LEFT JOIN sector_master sm ON sm.sector_code = v.sector_id " +
		    "LEFT JOIN LATERAL (SELECT d.commencedate, d.completiondate FROM voyage_details d " +
		    "                   WHERE d.voyage = v.voyage_id LIMIT 1) vd ON TRUE " +
		    "LEFT JOIN LATERAL (SELECT SUM(port_charge) AS port_charge, SUM(seadays) AS sea_days, SUM(portdays) AS port_days " +
		    "                   FROM voyage_estimation_dtl WHERE hdr_id = h.voyage_est_id) pd ON TRUE " +
		    "LEFT JOIN LATERAL (SELECT SUM(CASE WHEN jsonb_typeof(c.value->'revenue') = 'number' " +
		    "                                   THEN (c.value->>'revenue')::numeric ELSE 0 END) AS revenue, " +
		    "                          SUM(CASE WHEN jsonb_typeof(c.value->'teus') = 'number' " +
		    "                                   THEN (c.value->>'teus')::numeric ELSE 0 END) AS teus, " +
		    "                          SUM(CASE WHEN jsonb_typeof(c.value->'ton') = 'number' " +
		    "                                   THEN (c.value->>'ton')::numeric ELSE 0 END) AS tons " +
		    "                   FROM jsonb_array_elements(CASE WHEN jsonb_typeof(h.worksheet_matrix) = 'array' " +
		    "                                                  THEN h.worksheet_matrix ELSE '[]'::jsonb END) r " +
		    "                   CROSS JOIN LATERAL jsonb_each(COALESCE(r->'cells', '{}'::jsonb)) c " +
		    "                   WHERE c.key <> COALESCE(r->>'polCode', '')) rev ON TRUE " +
		    "LEFT JOIN led ON led.voyage_code = v.voyage_id " +
		    "LEFT JOIN ld ON ld.voyage_id = v.voyage_id " +
		    "LEFT JOIN arr ON arr.voyage_id = v.voyage_id " +
		    /* closing call = the next voyage's first arrival, once this one has sailed from its
		       last call - the same rule as GET_ACTUAL_PORT_TIMES */
		    "LEFT JOIN LATERAL (SELECT n.to_port " +
		    "                   FROM   vessel_arrival_hdr n " +
		    "                   WHERE  n.voyage_id = (SELECT v2.voyage_id FROM voyage v2 " +
		    "                                         WHERE  v2.vessel_id = v.vessel_id AND v2.sch_start_date > v.sch_start_date " +
		    "                                         ORDER  BY v2.sch_start_date, v2.voyage_id LIMIT 1) " +
		    "                   AND    COALESCE(n.vessel_arrived_harbour, n.berthed) >= " +
		    "                          (SELECT MAX(COALESCE(x.bosp_dt, x.vessel_sailed)) FROM vessel_departure_hdr x " +
		    "                           WHERE x.voyage_no = v.voyage_id) " +
		    "                   ORDER  BY CASE WHEN TRIM(n.port_sequence) ~ '^[0-9]+$' " +
		    "                                  THEN TRIM(n.port_sequence)::INTEGER ELSE 9999 END " +
		    "                   LIMIT  1) ec ON arr.ports IS NOT NULL " +
		    "ORDER BY h.created_date DESC";

	/* Service, status and date of the voyage behind an estimate - the header of the screen. */
	public static final String GET_VOYAGE_INFO =
	        "SELECT v.sector_id AS serviceCode, sm.sector_name AS serviceName, "
	      + "       to_char(COALESCE(vd.commencedate, v.sch_start_date), 'DD/MM/YYYY') AS voyageDate, "
	      + "       CASE WHEN vd.completiondate IS NOT NULL THEN 'Completed' ELSE 'Ongoing' END AS voyageStatus "
	      + "FROM   voyage v "
	      + "       LEFT JOIN sector_master sm ON sm.sector_code = v.sector_id "
	      + "       LEFT JOIN LATERAL (SELECT d.commencedate, d.completiondate FROM voyage_details d "
	      + "                          WHERE d.voyage = v.voyage_id LIMIT 1) vd ON TRUE "
	      + "WHERE  v.voyage_id = :voyageId";

	public static final String GET_AUTO_GENERATE_NUMBER = 
	        "SELECT 'VE' || lpad(nextval('voyage_est_seq')::text, 4, '0')";

	    public static final String INSERT_HDR = "INSERT INTO voyage_estimation_hdr " +
	        "(voyage_est_id, vessel_code, voyage_no, poc, rv_days, charter_hire, " +
	        "eff_teu, eff_teu_weight, vlso_sea, vlso_port, vlso_price, mgo_sea, " +
	        "mgo_port, mgo_price, gp1, gp2, gp3, other_charge, round_off_cost, " +
	        "act_rv_days, act_vlso_sea, act_vlso_port, act_vlso_price, act_mgo_sea, " +
	        "act_mgo_port, act_mgo_price, act_other_charge, act_round_off_cost, " +
	        "worksheet_matrix, gp4, gp5, service_type, sales_remarks, trade_remarks, ops_remarks, act_pl, " +
	        "ewri, act_ewri, misc, act_misc, " +
	        "created_by , created_date) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
	        "?, ?, ?, ?, ?, ?, ?, ?, ?, ?::jsonb, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,now() )";

	    public static final String INSERT_DTL = "INSERT INTO voyage_estimation_dtl " +
	        "(hdr_id, port_name, distance, eca, weather, speed, port_charge, arrival, departure,seadays,portdays, " +
	        "act_distance, act_eca, act_weather, act_speed, act_port_charge, act_arrival, act_departure, act_seadays, act_portdays, remarks) " +
	        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?,?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	    public static final String INSERT_SECTOR = "INSERT INTO voyage_estimation_sector_legs " +
	        "(hdr_id, direction, pol_index, pod_index) VALUES (?, ?, ?, ?)";
	
	    
	    public static final String SELECT_HDR_BY_ID = "SELECT " +
	            "voyage_est_id as voyageEstId, vessel_code as vesselCode, voyage_no as voyageNo, poc, " +
	            "rv_days as rvdays, charter_hire as charter_hire, eff_teu as eff_teu, eff_teu_weight as eff_teu_weight, " +
	            "vlso_sea as vlsoSea, vlso_port as vlsoPort, vlso_price as vlsoPrice, " +
	            "mgo_sea as mgoSea, mgo_port as mgoPort, mgo_price as mgoPrice, " +
	            "gp1, gp2, gp3, other_charge as otherCharge, round_off_cost as roundOffCost, " +
	            /* estimates saved before the actual columns existed hold NULL, and the bean
	               fields are primitive doubles - coalesce so the row mapper can set them */
	            "coalesce(act_rv_days,0) as actRvdays, coalesce(act_vlso_sea,0) as actVlsoSea, " +
	            "coalesce(act_vlso_port,0) as actVlsoPort, coalesce(act_vlso_price,0) as actVlsoPrice, " +
	            "coalesce(act_mgo_sea,0) as actMgoSea, coalesce(act_mgo_port,0) as actMgoPort, " +
	            "coalesce(act_mgo_price,0) as actMgoPrice, coalesce(act_other_charge,0) as actOtherCharge, " +
	            "coalesce(act_round_off_cost,0) as actRoundOffCost, " +
	            "coalesce(ewri,0) as ewri, coalesce(act_ewri,0) as actEwri, " +
	            "coalesce(misc,0) as misc, coalesce(act_misc,0) as actMisc, " +
	            /* the ladder's top two levels arrived later - default them like the screen does */
	            "coalesce(gp4,750000) as gp4, coalesce(gp5,1000000) as gp5, " +
	            "coalesce(service_type,'OWN') as serviceType, " +
	            "sales_remarks as salesRemarks, trade_remarks as tradeRemarks, ops_remarks as opsRemarks, " +
	            "version_no as versionNo, is_final as finalVersion, finalized_by as finalizedBy, " +
	            "to_char(finalized_date, 'DD/MM/YYYY HH24:MI') as finalizedDate, " +
	            "worksheet_matrix as matrixJson FROM voyage_estimation_hdr WHERE voyage_est_id = ?";

	    /*
	     * Versions (MOTKT23092026932). A copy keeps the vessel / voyage of its source and takes
	     * the next version_no for that voyage - the screen shows it as "MRVI-2603 (n)". Every
	     * figure, port and leg is copied; the copy starts as a draft (never Final).
	     */
	    public static final String NEXT_VERSION_NO =
	        "SELECT COALESCE(MAX(h.version_no), 0) + 1 FROM voyage_estimation_hdr h " +
	        "WHERE (h.vessel_code, h.voyage_no) = (SELECT s.vessel_code, s.voyage_no FROM voyage_estimation_hdr s " +
	        "                                      WHERE s.voyage_est_id = ?)";

	    public static final String DUPLICATE_HDR = "INSERT INTO voyage_estimation_hdr " +
	        "(voyage_est_id, version_no, is_final, vessel_code, voyage_no, poc, rv_days, charter_hire, eff_teu, eff_teu_weight, " +
	        "vlso_sea, vlso_port, vlso_price, mgo_sea, mgo_port, mgo_price, gp1, gp2, gp3, gp4, gp5, " +
	        "other_charge, round_off_cost, worksheet_matrix, " +
	        "act_rv_days, act_vlso_sea, act_vlso_port, act_vlso_price, act_mgo_sea, act_mgo_port, act_mgo_price, " +
	        "act_other_charge, act_round_off_cost, service_type, sales_remarks, trade_remarks, ops_remarks, act_pl, " +
	        "ewri, act_ewri, misc, act_misc, " +
	        "created_by, created_date) " +
	        "SELECT ?, ?, false, vessel_code, voyage_no, poc, rv_days, charter_hire, eff_teu, eff_teu_weight, " +
	        "vlso_sea, vlso_port, vlso_price, mgo_sea, mgo_port, mgo_price, gp1, gp2, gp3, gp4, gp5, " +
	        "other_charge, round_off_cost, worksheet_matrix, " +
	        "act_rv_days, act_vlso_sea, act_vlso_port, act_vlso_price, act_mgo_sea, act_mgo_port, act_mgo_price, " +
	        "act_other_charge, act_round_off_cost, service_type, sales_remarks, trade_remarks, ops_remarks, act_pl, " +
	        "ewri, act_ewri, misc, act_misc, " +
	        "?, now() " +
	        "FROM voyage_estimation_hdr WHERE voyage_est_id = ?";

	    /* ports and legs in their saved order - the screen reads them back by id */
	    public static final String DUPLICATE_DTL = "INSERT INTO voyage_estimation_dtl " +
	        "(hdr_id, port_name, distance, eca, weather, speed, port_charge, arrival, departure, seadays, portdays, " +
	        "act_distance, act_eca, act_weather, act_speed, act_seadays, act_portdays, act_port_charge, act_arrival, act_departure, remarks) " +
	        "SELECT ?, port_name, distance, eca, weather, speed, port_charge, arrival, departure, seadays, portdays, " +
	        "act_distance, act_eca, act_weather, act_speed, act_seadays, act_portdays, act_port_charge, act_arrival, act_departure, remarks " +
	        "FROM voyage_estimation_dtl WHERE hdr_id = ? ORDER BY voy_est_dtl_id";

	    public static final String DUPLICATE_SECTOR = "INSERT INTO voyage_estimation_sector_legs " +
	        "(hdr_id, direction, pol_index, pod_index) " +
	        "SELECT ?, direction, pol_index, pod_index " +
	        "FROM voyage_estimation_sector_legs WHERE hdr_id = ? ORDER BY sector_leg_id";

	    /* One Final per voyage: clear the voyage's current Final, then mark the chosen version. */
	    public static final String CLEAR_FINAL = "UPDATE voyage_estimation_hdr " +
	        "SET is_final = false, finalized_by = NULL, finalized_date = NULL " +
	        "WHERE is_final " +
	        "AND (vessel_code, voyage_no) = (SELECT s.vessel_code, s.voyage_no FROM voyage_estimation_hdr s " +
	        "                                WHERE s.voyage_est_id = ?)";

	    /* Management Review Status / Remarks, typed on the list page (07-Dec-2026) */
	    public static final String SAVE_MGMT_REVIEW = "UPDATE voyage_estimation_hdr " +
	        "SET mgmt_review_status = ?, mgmt_remarks = ?, mgmt_reviewed_by = ?, mgmt_reviewed_date = now() " +
	        "WHERE voyage_est_id = ?";

	    public static final String SET_FINAL = "UPDATE voyage_estimation_hdr " +
	        "SET is_final = true, finalized_by = ?, finalized_date = now() " +
	        "WHERE voyage_est_id = ?";

	        /* Columns listed out rather than SELECT *, so the actual columns can be coalesced -
	           they are NULL on every row saved before they existed and the bean holds primitives. */
	        public static final String SELECT_DTL_BY_HDR =
	                "SELECT port_name, "
	              + "       coalesce(distance,0) as distance, coalesce(eca,0) as eca, "
	              + "       coalesce(weather,0) as weather, coalesce(speed,0) as speed, "
	              + "       coalesce(seadays,0) as seadays, coalesce(portdays,0) as portdays, "
	              + "       coalesce(port_charge,0) as port_charge, arrival, departure, "
	              + "       coalesce(act_distance,0) as act_distance, coalesce(act_eca,0) as act_eca, "
	              + "       coalesce(act_weather,0) as act_weather, coalesce(act_speed,0) as act_speed, "
	              + "       coalesce(act_seadays,0) as act_seadays, coalesce(act_portdays,0) as act_portdays, "
	              + "       coalesce(act_port_charge,0) as act_port_charge, act_arrival, act_departure, remarks "
	              + "FROM   voyage_estimation_dtl WHERE hdr_id = ? ORDER BY voy_est_dtl_id";
	        
	        public static final String SELECT_SECTOR_BY_HDR = "SELECT * FROM voyage_estimation_sector_legs WHERE hdr_id = ?";

	        public static final String UPDATE_HDR = "UPDATE voyage_estimation_hdr SET " +
	        	    "vessel_code=?, voyage_no=?, poc=?, rv_days=?, charter_hire=?, eff_teu=?, eff_teu_weight=?, " +
	        	    "vlso_sea=?, vlso_port=?, vlso_price=?, mgo_sea=?, mgo_port=?, mgo_price=?, " +
	        	    "gp1=?, gp2=?, gp3=?, other_charge=?, round_off_cost=?, " +
	        	    "act_rv_days=?, act_vlso_sea=?, act_vlso_port=?, act_vlso_price=?, act_mgo_sea=?, " +
	        	    "act_mgo_port=?, act_mgo_price=?, act_other_charge=?, act_round_off_cost=?, " +
	        	    "worksheet_matrix=?::jsonb, " +
	        	    "gp4=?, gp5=?, service_type=?, sales_remarks=?, trade_remarks=?, ops_remarks=?, act_pl=?, " +
	        	    "ewri=?, act_ewri=?, misc=?, act_misc=?, " +
	        	    "modified_by=?, modified_date=now() WHERE voyage_est_id = ?";

	        	public static final String DELETE_DTL_BY_HDR = "DELETE FROM voyage_estimation_dtl WHERE hdr_id = ?";
	        	public static final String DELETE_SECTOR_BY_HDR = "DELETE FROM voyage_estimation_sector_legs WHERE hdr_id = ?";

	        	/*
	        	 * Actual loading + revenue for the sailed voyage, one row per POL/POD pair.
	        	 * TEUS / TON come from loading_summary, revenue from the BL-wise single invoice
	        	 * net of the approved credit notes raised against those invoices - invoices less
	        	 * credit notes is the voyage income the ledger and Voyage Profitability show
	        	 * (MARZ-2604: 2,747,855 - 37,900 = 2,709,955). creditNote carries the deduction
	        	 * so the screen can show gross, credit notes and net.
	        	 * Raw and ISO port codes are both returned - the service matches the raw code to a
	        	 * matrix column first and falls back to the ISO code, so two terminals of the same
	        	 * port (SARGT / SASCT -> SAJED) can never be counted twice.
	        	 */
	        	public static final String GET_ACTUAL_LOADING =
	        	        "SELECT t.pol_raw AS polRaw, t.pod_raw AS podRaw, t.pol_iso AS polIso, t.pod_iso AS podIso, "
	        	      + "       SUM(t.teus) AS teus, SUM(t.tons) AS tons, SUM(t.revenue) AS revenue, "
	        	      + "       SUM(t.credit_note) AS creditNote, "
	        	      + "       COUNT(1) AS blCount, SUM(t.uninvoiced) AS uninvoicedCount "
	        	      + "FROM   (SELECT l.pol AS pol_raw, "
	        	      + "               l.pod AS pod_raw, "
	        	      + "               COALESCE(pmpol.port_iso_code, l.pol) AS pol_iso, "
	        	      + "               COALESCE(pmpod.port_iso_code, l.pod) AS pod_iso, "
	        	      + "               COALESCE(l.no_of_teus, 0) AS teus, "
	        	      + "               COALESCE(l.total_weight, 0) AS tons, "
	        	      + "               COALESCE(inv.usd, 0) - COALESCE(inv.cn_usd, 0) AS revenue, "
	        	      + "               COALESCE(inv.cn_usd, 0) AS credit_note, "
	        	      + "               CASE WHEN inv.usd IS NULL THEN 1 ELSE 0 END AS uninvoiced "
	        	      + "        FROM   loading_summary l "
	        	      + "               LEFT JOIN port_master pmpol ON pmpol.port_code = l.pol "
	        	      + "               LEFT JOIN port_master pmpod ON pmpod.port_code = l.pod "
	        	      + "               LEFT JOIN (SELECT bl.loading_no, SUM(h.total) AS usd, SUM(COALESCE(cn.usd, 0)) AS cn_usd "
	        	      + "                          FROM   singleinvoice_bl_dtl b "
	        	      + "                                 JOIN singleinvoice_hdr h ON h.invoice_no = b.invoice_no "
	        	      + "                                 JOIN bill_of_lading_hdr bl ON bl.bl_no = b.bl_no "
	        	      /* bc_amount is the USD value whatever the note's own currency */
	        	      + "                                 LEFT JOIN (SELECT creditnote_invoice_no, SUM(bc_amount) AS usd "
	        	      + "                                            FROM   creditnote_hdr "
	        	      + "                                            WHERE  approved_by IS NOT NULL "
	        	      + "                                            GROUP  BY creditnote_invoice_no) cn "
	        	      + "                                        ON cn.creditnote_invoice_no = h.invoice_no "
	        	      + "                          WHERE  b.voyage = :voyageId "
	        	      + "                          GROUP  BY bl.loading_no) inv ON inv.loading_no = l.loading_id "
	        	      + "        WHERE  l.voyage_id = :voyageId "
	        	      + "        AND    l.bl_generated <> 'C' "
	        	      + "        AND    l.approved_by IS NOT NULL "
	        	      + "        AND    l.approved_dt IS NOT NULL) t "
	        	      + "GROUP  BY t.pol_raw, t.pod_raw, t.pol_iso, t.pod_iso "
	        	      + "ORDER  BY t.pol_raw, t.pod_raw";

	        	/*
	        	 * Actual arrival / departure per port call, in rotation order.
	        	 *
	        	 * Arrival is EOSP - when the vessel reached the harbour - and departure is BOSP,
	        	 * when she began the sea passage. Berthed / sailed would hide any wait at
	        	 * anchorage, which lands in the sea day of the following leg and makes the
	        	 * actual days incomparable with the proforma.
	        	 */
	        	/*
	        	 * The closing call of the rotation (MRVI-2602 ... - IMICT) is reported under the
	        	 * vessel's NEXT voyage, as that voyage's first arrival - it never appears under this
	        	 * one. It is added as the last row, flagged endCall, with no departure (sailing
	        	 * from it belongs to the next voyage). voyage.next_voyage is not maintained, so the
	        	 * next voyage is the same vessel's next schedule start, and the arrival only counts
	        	 * once this voyage has sailed from its last call.
	        	 */
	        	public static final String GET_ACTUAL_PORT_TIMES =
	        	        "SELECT t.portSequence, t.portCode, t.portIso, t.arrival, t.departure, t.endCall, t.opsRemarks "
	        	      + "FROM ( "
	        	      + "  SELECT TRIM(a.port_sequence) AS portSequence, "
	        	      + "         a.to_port AS portCode, "
	        	      + "         COALESCE(pm.port_iso_code, a.to_port) AS portIso, "
	        	      + "         TO_CHAR(COALESCE(a.vessel_arrived_harbour, a.berthed), 'DD/MM/YYYY HH24:MI') AS arrival, "
	        	      + "         TO_CHAR(COALESCE(d.bosp_dt, d.vessel_sailed), 'DD/MM/YYYY HH24:MI') AS departure, "
	        	      + "         0 AS endCall, "
	        	      + "         CASE WHEN TRIM(a.port_sequence) ~ '^[0-9]+$' "
	        	      + "              THEN TRIM(a.port_sequence)::INTEGER ELSE 9999 END AS sortOrder, "
	        	      + "         a.to_port AS sortPort, "
	        	      /* the call's remark from the OPS Remarks screen (F3639), same voyage and port
	        	         sequence - the forecast fills its empty Ops Remarks box with it (12-Nov-2026) */
	        	      + "         CAST(o.remarks AS TEXT) AS opsRemarks "
	        	      + "  FROM   vessel_arrival_hdr a "
	        	      + "         LEFT JOIN port_master pm ON pm.port_code = a.to_port "
	        	      + "         LEFT JOIN vessel_departure_hdr d ON d.voyage_no = a.voyage_id "
	        	      + "                                        AND TRIM(d.port_sequence) = TRIM(a.port_sequence) "
	        	      + "         LEFT JOIN ops_remarks o ON o.voyage = a.voyage_id "
	        	      + "                                AND o.portsequence::TEXT = TRIM(a.port_sequence) "
	        	      + "  WHERE  a.voyage_id = :voyageId "
	        	      + "  UNION ALL "
	        	      + "  SELECT * FROM ( "
	        	      + "    SELECT 'END', n.to_port, COALESCE(pmn.port_iso_code, n.to_port), "
	        	      + "           TO_CHAR(COALESCE(n.vessel_arrived_harbour, n.berthed), 'DD/MM/YYYY HH24:MI'), "
	        	      + "           CAST(NULL AS TEXT), 1, 100000, n.to_port, CAST(NULL AS TEXT) "
	        	      + "    FROM   vessel_arrival_hdr n "
	        	      + "           LEFT JOIN port_master pmn ON pmn.port_code = n.to_port "
	        	      + "    WHERE  n.voyage_id = (SELECT v2.voyage_id "
	        	      + "                          FROM   voyage v1 "
	        	      + "                                 JOIN voyage v2 ON v2.vessel_id = v1.vessel_id "
	        	      + "                                               AND v2.sch_start_date > v1.sch_start_date "
	        	      + "                          WHERE  v1.voyage_id = :voyageId "
	        	      + "                          ORDER  BY v2.sch_start_date, v2.voyage_id LIMIT 1) "
	        	      + "    AND    COALESCE(n.vessel_arrived_harbour, n.berthed) >= "
	        	      + "           (SELECT MAX(COALESCE(x.bosp_dt, x.vessel_sailed)) FROM vessel_departure_hdr x "
	        	      + "            WHERE x.voyage_no = :voyageId) "
	        	      + "    ORDER  BY CASE WHEN TRIM(n.port_sequence) ~ '^[0-9]+$' "
	        	      + "                   THEN TRIM(n.port_sequence)::INTEGER ELSE 9999 END "
	        	      + "    LIMIT 1) e "
	        	      + ") t "
	        	      + "ORDER  BY t.sortOrder, t.sortPort";

	        	/*
	        	 * EWRI = extra war risk insurance, an expense. 50110004 WAR RISK EXPENSES is the
	        	 * cost head; 40000004 EWRI SURCHARGES is the surcharge billed out to customers and
	        	 * must never be used here.
	        	 */
	        	public static final String EWRI_ACCOUNT_HEAD = "50110004";

	        	/*
	        	 * The Summary's Misc line (12-Nov-2026, business: misc actuals from the ledger
	        	 * alone): MISC. PORT EXPENSES, MISCELLENOUS EXPENSES - OPERATIONS RELATED,
	        	 * UPGRADING AND MISCELLENEOUS EXPENSES, MISCELLANEOUS EXPENSES. The first two are
	        	 * 5008 heads, so they are taken out of the port charge to be counted once.
	        	 * The office / agency-department misc heads (6016...) are not voyage costs.
	        	 */
	        	public static final String MISC_ACCOUNT_HEADS = "'50080002','50080004','50090010','50110003'";

	        	/* 50120004 CONTAINER COMMISSION - the Voyage Costing page has no line for it. */
	        	public static final String CONTAINER_COMMISSION_HEAD = "50120004";

	        	/*
	        	 * Actual cost, bunker and R/V days of the sailed voyage.
	        	 *
	        	 * voyage_details is the single source for the money and the bunker burnt - it
	        	 * covers every voyage that voyage_costing_summary does and five more, so there is
	        	 * no fallback. The only exception is R/V days: while a voyage is still running it
	        	 * has no completion date, so the port reports fill in the days sailed so far.
	        	 *
	        	 * costingRows is 0 when the voyage has not been closed yet - the screen then
	        	 * leaves those fields open for manual entry instead of showing a false zero.
	        	 */
	        	public static final String GET_ACTUAL_COSTING =
	        	        "WITH vd AS ( "
	        	      + "  SELECT ROUND(EXTRACT(EPOCH FROM (completiondate - commencedate))/86400.0, 2) AS rv_days, "
	        	      + NUM("charter_hire_cost") + " AS charter_hire, "
	        	      + NUM("charterhire_per_day") + " AS hire_per_day, "
	        	      + NUM("net_port_cost") + " AS port_cost, "
	        	      + NUM("total_voyage_cost") + " AS total_cost, "
	        	      + NUM("fovls_bunker_consumption_cost") + " + " + NUM("gols_bunker_consumption_cost") + " AS bunker_cost, "
	        	      + "         COALESCE(fovls_consumption,0) AS vlsfo_qty, COALESCE(fovls_actual_rate,0) AS vlsfo_rate, "
	        	      + "         COALESCE(lsmgo_consumption,0) AS mgo_qty, COALESCE(gols_actual_rate,0) AS mgo_rate, "
	        	      + "         COALESCE(ewri,0) AS ewri, "
	        	      + "         COALESCE(misc_cost,0) + COALESCE(other_cost,0) AS misc_other, "
	        	      + "         1 AS found "
	        	      + "  FROM   voyage_details WHERE voyage = :voyageId LIMIT 1 "
	        	      + "), gl AS ( "
	        	      + "  SELECT COALESCE(SUM(COALESCE(debit,0) - COALESCE(credit,0)),0) AS ewri, COUNT(1) AS found "
	        	      + "  FROM   general_ledger "
	        	      + "  WHERE  voyage_code = :voyageId AND account_head = '" + EWRI_ACCOUNT_HEAD + "' "
	        	      /* Actual port charge = the Costing page's Port Cost + Agency Cost, plus container
	        	         commission from the ledger (business decision, 26-Oct-2026). */
	        	      + "), cs AS ( "
	        	      + "  SELECT SUM(CASE WHEN cost_type = 'Port Cost' THEN actual ELSE 0 END) AS port_cost, "
	        	      + "         SUM(CASE WHEN cost_type = 'Agency Cost' THEN actual ELSE 0 END) AS agency_cost, "
	        	      + "         COUNT(1) AS found "
	        	      + "  FROM   voyage_costing_summary "
	        	      + "  WHERE  voyage = :voyageId AND cost_type IN ('Port Cost', 'Agency Cost') "
	        	      + "), cm AS ( "
	        	      + "  SELECT COALESCE(SUM(COALESCE(debit,0) - COALESCE(credit,0)),0) AS commission, COUNT(1) AS found "
	        	      + "  FROM   general_ledger "
	        	      + "  WHERE  voyage_code = :voyageId AND account_head = '" + CONTAINER_COMMISSION_HEAD + "' "
	        	      /* Actual costs as posted in the ledger (27-Oct-2026: business wants actuals only once
	        	         the ledger is touched - nothing posted shows 0). Same grouping of expense heads as
	        	         the Voyage Profitability Report, so Total cost equals its expense:
	        	         5008 port expenses, 5001 agency, 5012 commission, 5002 fuel, 5000 charter hire,
	        	         50110004 war risk is EWRI (own line since 02-Nov-2026), the four misc heads
	        	         are Misc (12-Nov-2026), every other expense head (5011 survey, 5009 ...) is Others. */
	        	      + "), led AS ( "
	        	      + "  SELECT " + LEDGER_SUM("account_head LIKE '5008%' AND account_head NOT IN (" + MISC_ACCOUNT_HEADS + ")") + " AS port_exp, "
	        	      + "         " + LEDGER_SUM("account_head LIKE '5001%'") + " AS agency, "
	        	      + "         " + LEDGER_SUM("account_head LIKE '5012%'") + " AS commission, "
	        	      + "         " + LEDGER_SUM("account_head LIKE '5002%'") + " AS bunker, "
	        	      + "         " + LEDGER_SUM("account_head LIKE '5000%'") + " AS hire, "
	        	      + "         " + LEDGER_SUM("account_head = '" + EWRI_ACCOUNT_HEAD + "'") + " AS ewri, "
	        	      + "         " + LEDGER_SUM("account_head IN (" + MISC_ACCOUNT_HEADS + ")") + " AS misc, "
	        	      + "         " + LEDGER_SUM("SUBSTRING(account_head,1,4) NOT IN ('5000','5001','5002','5008','5012') "
	        	      + "                         AND account_head <> '" + EWRI_ACCOUNT_HEAD + "' "
	        	      + "                         AND account_head NOT IN (" + MISC_ACCOUNT_HEADS + ")") + " AS other, "
	        	      + "         COUNT(1) AS found "
	        	      + "  FROM   general_ledger "
	        	      + "  WHERE  voyage_code = :voyageId AND SUBSTRING(account_head,1,1) IN ('5','6','8','9') "
	        	      + "), rp AS ( "
	        	      + "  SELECT ROUND(EXTRACT(EPOCH FROM ( "
	        	      + "           (SELECT MAX(COALESCE(bosp_dt, vessel_sailed)) FROM vessel_departure_hdr WHERE voyage_no = :voyageId) "
	        	      + "         - (SELECT MIN(COALESCE(vessel_arrived_harbour, berthed)) FROM vessel_arrival_hdr WHERE voyage_id = :voyageId)))/86400.0, 2) AS rv_days "
	        	      + ") "
	        	      + "SELECT COALESCE(NULLIF(vd.rv_days,0), NULLIF(rp.rv_days,0), 0) AS rvDays, "
	        	      + "       COALESCE(vd.charter_hire,0) AS charterHire, "
	        	      + "       COALESCE(vd.hire_per_day,0) AS charterHirePerDay, "
	        	      + "       (CASE WHEN cs.found > 0 THEN COALESCE(cs.port_cost,0) ELSE COALESCE(vd.port_cost,0) END) AS portCost, "
	        	      + "       COALESCE(cs.agency_cost,0) AS agencyCost, "
	        	      + "       cm.commission AS containerCommission, "
	        	      + "       (CASE WHEN cs.found > 0 THEN 1 ELSE 0 END) AS portCostRows, "
	        	      + "       led.port_exp AS ledgerPortExpense, led.agency AS ledgerAgency, led.commission AS ledgerCommission, "
	        	      + "       led.bunker AS ledgerBunker, led.hire AS ledgerHire, led.ewri AS ledgerEwri, led.misc AS ledgerMisc, led.other AS ledgerOther, led.found AS ledgerRows, "
	        	      + "       COALESCE(vd.bunker_cost,0) AS bunkerCost, "
	        	      + "       COALESCE(vd.total_cost,0) AS totalOperatingCost, "
	        	      /* EWRI is booked as a cost - take the posted figure when the ledger has one,
	        	         otherwise the voyage's own EWRI. Misc and other always ride with it. */
	        	      + "       (CASE WHEN gl.found > 0 THEN gl.ewri ELSE COALESCE(vd.ewri,0) END) "
	        	      + "       + COALESCE(vd.misc_other,0) AS otherCharge, "
	        	      + "       (CASE WHEN gl.found > 0 THEN 1 ELSE 0 END) AS ewriFromLedger, "
	        	      + "       COALESCE(vd.vlsfo_qty,0) AS vlsfoQty, "
	        	      + "       COALESCE(vd.vlsfo_rate,0) AS vlsfoRate, "
	        	      + "       COALESCE(vd.mgo_qty,0) AS mgoQty, "
	        	      + "       COALESCE(vd.mgo_rate,0) AS mgoRate, "
	        	      + "       COALESCE(vd.found,0) AS costingRows, "
	        	      + "       (CASE WHEN COALESCE(vd.vlsfo_qty,0) > 0 OR COALESCE(vd.mgo_qty,0) > 0 THEN 1 ELSE 0 END) AS bunkerRows "
	        	      + "FROM   rp CROSS JOIN gl CROSS JOIN cs CROSS JOIN cm CROSS JOIN led LEFT JOIN vd ON TRUE";

	        	/* debit - credit of the voyage's ledger lines matching the condition, 0 when none */
	        	private static String LEDGER_SUM(String condition) {
	        	    return "COALESCE(SUM(CASE WHEN " + condition + " THEN COALESCE(debit,0) - COALESCE(credit,0) ELSE 0 END),0)";
	        	}

	        	/* voyage_details keeps several money columns as text - only cast what really is a number. */
	        	private static String NUM(String column) {
	        	    return "CASE WHEN TRIM(COALESCE(" + column + ",'')) ~ '^-?[0-9]+(\\.[0-9]+)?$' "
	        	         + "THEN TRIM(" + column + ")::NUMERIC ELSE 0 END";
	        	}

	        	/* ISO code for each port code used in the estimate rotation. */
	        	public static final String GET_PORT_ISO_MAP =
	        	        "SELECT port_code AS portCode, COALESCE(port_iso_code, port_code) AS portIso "
	        	      + "FROM   port_master "
	        	      + "WHERE  port_code IN (:portCodes)";
}
