package com.feedertech.salesmktg.btlreports;

public class BtlReportsQueryUtil {

	public static final String GET_PLAN_PORT_LIST = " SELECT  v.sector_id as serviceId,vm.vessel_name as vesselName,vm.vessel_code as vesselId, vp.voyage_id as voyageNo, vp.port_sequence, vp.eta, vp.from_port_id AS pol, vsm.total_capacity as bsa, vsm.total_weight as tonnage,  \r\n"
			+ "			    SUM(COALESCE(ls.total_weight,0)) AS pol_tonnage, ls.pod AS destination,  \r\n"
			+ "			    SUM(COALESCE(ls.no_of_teus,0)) AS teus,  \r\n"
			+ "			    SUM(COALESCE(ls.total_weight,0)) AS tons  \r\n" + "			FROM voyage_port vp  \r\n"
			+ "				inner JOIN voyage v ON v.voyage_id = vp.voyage_id   \r\n"
			+ "				inner JOIN vessel_master vm ON vm.vessel_code = v.vessel_id \r\n"
			+ "				LEFT JOIN loading_summary ls ON vp.voyage_id = ls.voyage_id AND vp.from_port_id = ls.pol \r\n"
			+ "				inner JOIN vessel_service_master vsm  on vsm.vessel_code = v.vessel_id and vsm.sector_code = v.sector_id\r\n"
			+ "				   \r\n"
			+ "				WHERE v.vessel_id in (:vesselList) AND v.sector_id = :sectorId\r\n" + "				  \r\n"
			+ "				GROUP BY  \r\n"
			+ "				    v.sector_id,vm.vessel_name,vp.voyage_id, vp.port_sequence, vp.from_port_id, ls.pod, vsm.total_capacity, vsm.total_weight,vm.vessel_code   \r\n"
			+ "				ORDER BY  \r\n"
			+ "				    v.sector_id,vm.vessel_name,vp.voyage_id, vp.port_sequence, vp.from_port_id, vsm.total_capacity, vsm.total_weight, ls.pod,vm.vessel_code ";

	public static final String check_btl_exist = "SELECT COUNT(*) FROM btl_report WHERE serviceid = ? and vesselname=?";

	public static final String editBTL = "SELECT voyageno as voyageId,* FROM btl_report WHERE vesselname = ? and serviceid = ? ORDER BY \r\n"
			+ "    voyageno ASC,  \r\n" + "    row_order ASC";

	
	
	public static final String editPTR = "WITH booking AS (  \r\n" + 
			"    SELECT  \r\n" + 
			"        brh.voyage_no,  \r\n" + 
			"        TRIM(pol_pm.port_iso_code) AS pol,  \r\n" + 
			"        TRIM(pod_pm.port_iso_code) AS pod,  \r\n" + 
			"        TRIM(fpod_pm.port_iso_code) AS fpod,  \r\n" + 
			"        SUM(COALESCE(brd.d20,0)) AS booking_20ft,  \r\n" + 
			"        SUM(COALESCE(brd.d40,0)) AS booking_40ft,  \r\n" + 
			"        SUM(COALESCE(brd.r20,0)) AS booking_20rf,  \r\n" + 
			"        SUM(COALESCE(brd.r40,0)) AS booking_40rf,  \r\n" + 
			"        SUM(COALESCE(brd.weight,0)) AS booking_tonnage  \r\n" + 
			"    FROM booking_request_header brh  \r\n" + 
			"    JOIN booking_request_detail brd ON brd.book_req_id = brh.book_req_id  \r\n" + 
			"    LEFT JOIN port_master pol_pm ON TRIM(pol_pm.port_code) = TRIM(brd.pol)  \r\n" + 
			"    LEFT JOIN port_master pod_pm ON TRIM(pod_pm.port_code) = TRIM(brd.pod)  \r\n" + 
			"    LEFT JOIN port_master fpod_pm ON TRIM(fpod_pm.port_code) = TRIM(brd.fpod)  \r\n" + 
			"    GROUP BY brh.voyage_no, TRIM(pol_pm.port_iso_code), TRIM(pod_pm.port_iso_code), TRIM(fpod_pm.port_iso_code)  \r\n" + 
			"),  \r\n" + 
			"loading AS (  \r\n" + 
			"    SELECT  \r\n" + 
			"        ls.voyage_id,  \r\n" + 
			"        TRIM(pol_pm.port_iso_code) AS pol,  \r\n" + 
			"        TRIM(pod_pm.port_iso_code) AS pod,  \r\n" + 
			"        TRIM(fpod_pm.port_iso_code) AS fpod,  \r\n" + 
			"        SUM(COALESCE(ls.d20,0)) AS loading_20ft,  \r\n" + 
			"        SUM(COALESCE(ls.d40,0)) AS loading_40ft,  \r\n" + 
			"        SUM(COALESCE(ls.r20,0)) AS loading_20rf,  \r\n" + 
			"        SUM(COALESCE(ls.r40,0)) AS loading_40rf,  \r\n" + 
			"        \r\n" + 
			"        SUM(COALESCE(ls.total_weight,0)) AS loading_tonnage  \r\n" + 
			"    FROM loading_summary ls  \r\n" + 
			"    LEFT JOIN port_master pol_pm ON TRIM(pol_pm.port_code) = TRIM(ls.pol)  \r\n" + 
			"    LEFT JOIN port_master pod_pm ON TRIM(pod_pm.port_code) = TRIM(ls.pod)  \r\n" + 
			"    LEFT JOIN port_master fpod_pm ON TRIM(fpod_pm.port_code) = TRIM(ls.fpod)  \r\n" + 
			"    GROUP BY ls.voyage_id, TRIM(pol_pm.port_iso_code), TRIM(pod_pm.port_iso_code), TRIM(fpod_pm.port_iso_code)  \r\n" + 
			") ,\r\n" + 
			"voyage_ports AS (\r\n" + 
			"    SELECT\r\n" + 
			"        vp.voyage_id,\r\n" + 
			"        TRIM(pm.port_iso_code) AS pol,\r\n" + 
			"        MIN(vp.port_sequence) AS port_sequence\r\n" + 
			"    FROM voyage_port vp\r\n" + 
			"    LEFT JOIN port_master pm\r\n" + 
			"        ON TRIM(pm.port_code) = TRIM(vp.from_port_id)\r\n" + 
			"    GROUP BY\r\n" + 
			"        vp.voyage_id,\r\n" + 
			"        TRIM(pm.port_iso_code)\r\n" + 
			")\r\n" + 
			"SELECT  \r\n" + 
			"    pt.voyageno AS voyageId,  \r\n" + 
			"    pt.*,  \r\n" + 
			"    COALESCE(b.booking_20ft,0) AS booking_20ft,  \r\n" + 
			"    COALESCE(b.booking_40ft,0) AS booking_40ft,  \r\n" + 
			"    COALESCE(b.booking_20rf,0) AS booking_20rf,  \r\n" + 
			"    COALESCE(b.booking_40rf,0) AS booking_40rf,  \r\n" + 
			"    COALESCE(b.booking_tonnage,0) AS booking_tonnage,  \r\n" + 
			"    COALESCE(l.loading_20ft,0) AS loading_20ft,  \r\n" + 
			"    COALESCE(l.loading_40ft,0) AS loading_40ft,  \r\n" + 
			"    COALESCE(l.loading_20rf,0) AS loading_20rf,  \r\n" + 
			"    COALESCE(l.loading_40rf,0) AS loading_40rf,  \r\n" + 
			"    COALESCE(l.loading_tonnage,0) AS loading_tonnage  \r\n" + 
			"FROM performance_tracker pt  \r\n" + 
			"LEFT JOIN booking b  \r\n" + 
			"    ON pt.voyageno = b.voyage_no  \r\n" + 
			"    AND TRIM(pt.pol) = b.pol  \r\n" + 
			"    AND TRIM(pt.destination) = b.pod  \r\n" + 
			"    AND COALESCE(TRIM(pt.fpod),'') = COALESCE(b.fpod,'')  \r\n" + 
			"LEFT JOIN loading l  \r\n" + 
			"    ON pt.voyageno = l.voyage_id  \r\n" + 
			"    AND TRIM(pt.pol) = l.pol  \r\n" + 
			"    AND TRIM(pt.destination) = l.pod  \r\n" + 
			"    AND COALESCE(TRIM(pt.fpod),'') = COALESCE(l.fpod,'')  \r\n" + 
			"    LEFT JOIN voyage_ports vp\r\n" + 
			"    ON pt.voyageno = vp.voyage_id\r\n" + 
			"   AND TRIM(pt.pol) = vp.pol\r\n" + 
			"WHERE pt.vesselcode = ? \r\n" + 
			"  AND pt.serviceid = ?  \r\n" + 
			"  AND pt.voyageno = ?  \r\n" + 
			"ORDER BY pt.voyageno ASC,vp.port_sequence, pt.row_order asc";

	public static final String searchBTL = "SELECT voyageno as voyageId,* FROM btl_report WHERE vesselname = ? and serviceid = ? and pol = ? ORDER BY \r\n"
			+ "    voyageno ASC,  \r\n" + "    row_order ASC";

	public static final String searchBTLWithoutPort = "SELECT voyageno as voyageId,* FROM btl_report WHERE vesselname = ? and serviceid = ?  ORDER BY \r\n"
			+ "    voyageno ASC,  \r\n" + "    row_order ASC";

	public static final String viewBTL = "SELECT voyageno as voyageId, * FROM btl_report WHERE vesselname = ? and serviceid = ? ORDER BY \r\n"
			+ "    voyageno ASC,  \r\n" + "    row_order ASC";

	// =========================================================
	// NOON REPORT (F3858) - list filter, vessel filter and the
	// vessel-wise period export.
	// =========================================================

	public static final String NOON_LIST_FILTERED = "select\r\n" + "	hdr.noon_report_entry_id as noonReportEntryId,\r\n"
			+ "	ve.vessel_name as vessel,\r\n" + "	hdr.latitude as latitude,\r\n"
			+ "	TO_CHAR(hdr.report_date, 'DD/MM/YYYY') as date,\r\n"
			+ "	TO_CHAR(hdr.report_date, 'YYYY-MM-DD') as dateObj,\r\n"
			+ "	TO_CHAR(hdr.eta, 'DD/MM/YYYY HH24:MI') as etaDate,\r\n"
			+ "	TO_CHAR(hdr.eta, 'YYYY-MM-DD HH24:MI') as etaDateObj,\r\n" + "	hdr.avg_speed as avgSpeed\r\n"
			+ "from\r\n" + "	noon_report_hdr hdr\r\n" + "left join vessel_master ve on\r\n"
			+ "	ve.vessel_code = hdr.vessel_code\r\n"
			+ "where\r\n"
			+ "	(COALESCE(CAST(:fromDate AS text), '') = '' or hdr.report_date >= TO_DATE(:fromDate, 'DD/MM/YYYY'))\r\n"
			+ "	and (COALESCE(CAST(:toDate AS text), '') = '' or hdr.report_date <= TO_DATE(:toDate, 'DD/MM/YYYY'))\r\n"
			+ "	and (COALESCE(CAST(:vesselCode AS text), '') = '' or hdr.vessel_code = :vesselCode)\r\n"
			+ "order by hdr.report_date desc nulls last, hdr.noon_report_entry_id desc";

	/** Only the vessels that have actually filed a noon report - keeps the filter dropdown short. */
	public static final String NOON_VESSEL_LIST = "select distinct\r\n" + "	hdr.vessel_code as vesselCode,\r\n"
			+ "	ve.vessel_name as vessel\r\n" + "from\r\n" + "	noon_report_hdr hdr\r\n"
			+ "left join vessel_master ve on\r\n" + "	ve.vessel_code = hdr.vessel_code\r\n"
			+ "order by ve.vessel_name";

	/** Vessel and date of a single report, so the row-level download can reuse the range export. */
	public static final String NOON_EXPORT_DAY_KEY = "select\r\n" + "	hdr.vessel_code as vesselCode,\r\n"
			+ "	TO_CHAR(hdr.report_date, 'DD/MM/YYYY') as date\r\n" + "from\r\n" + "	noon_report_hdr hdr\r\n"
			+ "where\r\n" + "	hdr.noon_report_entry_id = :entryId";

	/** Export - one row per noon report, oldest first, one sheet per day in the ships' own form. */
	public static final String NOON_EXPORT_HDR = "select\r\n"
			+ "	hdr.noon_report_entry_id as noonReportEntryId,\r\n" + "	ve.vessel_name as vessel,\r\n"
			+ "	hdr.vessel_code as vesselCode,\r\n" + "	TO_CHAR(hdr.report_date, 'DD/MM/YYYY') as date,\r\n"
			+ "	TO_CHAR(hdr.report_date, 'YYYY-MM-DD') as dateObj,\r\n" + "	hdr.location as location,\r\n"
			+ "	hdr.voyage_no as voyNo,\r\n" + "	hdr.voyagefrom as voyageFrom,\r\n"
			+ "	hdr.destination as destination,\r\n"
			+ "	TO_CHAR(hdr.eta, 'DD/MM/YYYY HH24:MI') as etaDate,\r\n" + "	hdr.latitude as latitude,\r\n"
			+ "	hdr.langitude as langitude,\r\n" + "	hdr.sea_state_dir as seaStateDir,\r\n"
			+ "	hdr.sea_state_dir_high as seaStateDirHigh,\r\n" + "	hdr.wind as wind,\r\n"
			+ "	hdr.current as current,\r\n" + "	hdr.steaming_time as steamingTime,\r\n"
			+ "	hdr.steaming_time_total as steamingTimeTotal,\r\n" + "	hdr.avg_engine_rpm as avgEngineRpm,\r\n"
			+ "	hdr.engine_rpm as engineRpm,\r\n" + "	hdr.weather as weather,\r\n"
			+ "	hdr.wind_force as windForce,\r\n" + "	hdr.true_course as trueCourse,\r\n"
			+ "	hdr.bosp as bosp,\r\n" + "	hdr.harbour as harbour,\r\n" + "	hdr.main_engine as mainEngine,\r\n"
			+ "	hdr.distance_run as distanceRun,\r\n" + "	hdr.total_observed as totalObserved,\r\n"
			+ "	hdr.eng_distance as engDistance,\r\n" + "	hdr.total_engine as totalEngine,\r\n"
			+ "	hdr.total_distance_to_go as totalDistanceToGo,\r\n" + "	hdr.avg_speed as avgSpeed,\r\n"
			+ "	hdr.total_avg_speed as totalAvgSpeed,\r\n" + "	hdr.slip as slip,\r\n"
			+ "	hdr.avg_slip as avgSlip,\r\n" + "	hdr.nav_days as navDays,\r\n"
			+ "	hdr.nav_hrsone as navHrsone,\r\n" + "	hdr.manoeuvring as manoeuvring,\r\n"
			+ "	hdr.anchor as anchor,\r\n" + "	hdr.me_exhaust as meExhaust,\r\n"
			+ "	hdr.jacket_cooling as jacketCooling,\r\n" + "	hdr.eng_room_temp as engRoomTemp,\r\n"
			+ "	hdr.sea_water_temp as seaWaterTemp,\r\n" + "	hdr.intercooler as intercooler,\r\n"
			+ "	hdr.scavenge_air_press as scavengeAirPress,\r\n" + "	hdr.scavenge_air_temp as scavengeAirTemp,\r\n"
			+ "	hdr.turbo_charger as turboCharger,\r\n" + "	hdr.me_fuel_oil as meFuelOil,\r\n"
			+ "	hdr.total_manoeuvring_hours as totalManoeuvringHours,\r\n"
			+ "	hdr.total_anchor_hours as totalAnchorHours,\r\n" + "	hdr.total_reefers as totalReefers\r\n"
			+ "from\r\n" + "	noon_report_hdr hdr\r\n" + "left join vessel_master ve on\r\n"
			+ "	ve.vessel_code = hdr.vessel_code\r\n" + "where\r\n"
			+ "	hdr.report_date between TO_DATE(:fromDate, 'DD/MM/YYYY') and TO_DATE(:toDate, 'DD/MM/YYYY')\r\n"
			+ "	and (COALESCE(CAST(:vesselCode AS text), '') = '' or hdr.vessel_code = :vesselCode)\r\n"
			+ "order by ve.vessel_name, hdr.report_date";

	public static final String NOON_EXPORT_RUNNING_HRS = "select\r\n" + "	hdr.vessel_code as vesselCode,\r\n"
			+ "	ve.vessel_name as vessel,\r\n" + "	TO_CHAR(hdr.report_date, 'YYYY-MM-DD') as sortDate,\r\n"
			+ "	tbl.running_hrs_tbl_heading as heading,\r\n" + "	tbl.display_order as displayOrder,\r\n"
			+ "	tbl.main_engine_rh as col1,\r\n" + "	tbl.main_engine_kw as col2,\r\n"
			+ "	tbl.ae_one_rh as col3,\r\n" + "	tbl.ae_one_kw as col4,\r\n" + "	tbl.ae_two_rh as col5,\r\n"
			+ "	tbl.ae_two_kw as col6,\r\n" + "	tbl.ae_three_rh as col7,\r\n" + "	tbl.ae_three_kw as col8,\r\n"
			+ "	tbl.ae_four_rh as col9,\r\n" + "	tbl.ae_four_kw as col10,\r\n" + "	tbl.shaft_gen_rh as col11,\r\n"
			+ "	tbl.shaft_gen_kw as col12,\r\n" + "	tbl.boiler_rh as col13\r\n" + "from\r\n"
			+ "	noon_report_entry_running_hrs_tbl tbl\r\n" + "inner join noon_report_hdr hdr on\r\n"
			+ "	hdr.noon_report_entry_id = tbl.noon_report_entry_id\r\n" + "left join vessel_master ve on\r\n"
			+ "	ve.vessel_code = hdr.vessel_code\r\n" + "where\r\n"
			+ "	hdr.report_date between TO_DATE(:fromDate, 'DD/MM/YYYY') and TO_DATE(:toDate, 'DD/MM/YYYY')\r\n"
			+ "	and (COALESCE(CAST(:vesselCode AS text), '') = '' or hdr.vessel_code = :vesselCode)\r\n"
			+ "order by ve.vessel_name, hdr.report_date, tbl.display_order";

	public static final String NOON_EXPORT_PURIFIER = "select\r\n" + "	hdr.vessel_code as vesselCode,\r\n"
			+ "	ve.vessel_name as vessel,\r\n" + "	TO_CHAR(hdr.report_date, 'YYYY-MM-DD') as sortDate,\r\n"
			+ "	tbl.purifier_tbl_heading as heading,\r\n" + "	tbl.display_order as displayOrder,\r\n"
			+ "	tbl.air_com_one as col1,\r\n" + "	tbl.air_com_two as col2,\r\n" + "	tbl.air_com_three as col3,\r\n"
			+ "	tbl.air_com_four as col4,\r\n" + "	tbl.hfo_pur_one as col5,\r\n" + "	tbl.hfo_pur_two as col6,\r\n"
			+ "	tbl.hfo_pur_three as col7,\r\n" + "	tbl.hfo_pur_four as col8,\r\n" + "	tbl.me_lo_one as col9,\r\n"
			+ "	tbl.me_lo_two as col10,\r\n" + "	tbl.ae_lo_one as col11,\r\n" + "	tbl.ae_lo_two as col12,\r\n"
			+ "	tbl.do_pur as col13\r\n" + "from\r\n" + "	noon_report_entry_purifier_tbl tbl\r\n"
			+ "inner join noon_report_hdr hdr on\r\n" + "	hdr.noon_report_entry_id = tbl.noon_report_entry_id\r\n"
			+ "left join vessel_master ve on\r\n" + "	ve.vessel_code = hdr.vessel_code\r\n" + "where\r\n"
			+ "	hdr.report_date between TO_DATE(:fromDate, 'DD/MM/YYYY') and TO_DATE(:toDate, 'DD/MM/YYYY')\r\n"
			+ "	and (COALESCE(CAST(:vesselCode AS text), '') = '' or hdr.vessel_code = :vesselCode)\r\n"
			+ "order by ve.vessel_name, hdr.report_date, tbl.display_order";

	public static final String NOON_EXPORT_CONSUMPTION = "select\r\n" + "	hdr.vessel_code as vesselCode,\r\n"
			+ "	ve.vessel_name as vessel,\r\n" + "	TO_CHAR(hdr.report_date, 'YYYY-MM-DD') as sortDate,\r\n"
			+ "	tbl.consumption_tbl_heading as heading,\r\n" + "	tbl.display_order as displayOrder,\r\n"
			+ "	tbl.last_rob as col1,\r\n" + "	tbl.consump as col2,\r\n" + "	tbl.produced_rec as col3,\r\n"
			+ "	tbl.current_rob as col4,\r\n" + "	tbl.me as col5,\r\n" + "	tbl.ae_one as col6,\r\n"
			+ "	tbl.ae_two as col7,\r\n" + "	tbl.ae_three as col8,\r\n" + "	tbl.ae_four as col9,\r\n"
			+ "	tbl.boiler as col10\r\n" + "from\r\n" + "	noon_report_entry_consumption_tbl tbl\r\n"
			+ "inner join noon_report_hdr hdr on\r\n" + "	hdr.noon_report_entry_id = tbl.noon_report_entry_id\r\n"
			+ "left join vessel_master ve on\r\n" + "	ve.vessel_code = hdr.vessel_code\r\n" + "where\r\n"
			+ "	hdr.report_date between TO_DATE(:fromDate, 'DD/MM/YYYY') and TO_DATE(:toDate, 'DD/MM/YYYY')\r\n"
			+ "	and (COALESCE(CAST(:vesselCode AS text), '') = '' or hdr.vessel_code = :vesselCode)\r\n"
			+ "order by ve.vessel_name, hdr.report_date, tbl.display_order";

	public static final String UPDATE_BTL_REPORT = " UPDATE btl_report " + " SET serviceId = ?, " + " vesselName = ?, "
			+ " voyage = ?, " + " vesselcode = ?, " + " voyageNo = ?, " + " eta = ?, " + " pol = ?, " + " bsa = ?, "
			+ " tonnage = CAST(? AS numeric), " + " destination = ?, " + " teus = CAST(? AS integer), "
			+ " tons = CAST(? AS numeric), " + " createdby = ?, " +

			"projection_20ft = CAST(? AS integer), " + "projection_40ft = CAST(? AS integer), "
			+ "projection_40rf = CAST(? AS integer), " + "projection_teus = CAST(? AS integer), "
			+ "projectionTonnage = CAST(? AS numeric), " +

			"booking_20ft = CAST(? AS integer), " + "booking_40ft = CAST(? AS integer), "
			+ "booking_40rf = CAST(? AS integer), " + "booking_teus = CAST(? AS integer), "
			+ "bookingTonnage = CAST(? AS numeric), " +

			"loading_20ft = CAST(? AS integer), " + "loading_40ft = CAST(? AS integer), "
			+ "loading_40rf = CAST(? AS integer), " + "loading_Teus = CAST(? AS integer), "
			+ "loadingTonnage = CAST(? AS numeric), " +

			"bsaProjectionVariance = CAST(? AS integer), " + "bsaBookingVariance = CAST(? AS integer), "
			+ "bsaLoadingVariance = CAST(? AS integer), " +

			"btlTeu = CAST(? AS integer), " + "btlTonnage = CAST(? AS numeric), " +

			"btl_proj_teu = CAST(? AS integer), " + "btl_proj_ton = CAST(? AS integer), " +

			"principleRemarks = ?, " + "frontLineRemarks = ?, " + "projection_20rf = CAST(? AS integer), "
			+ "booking_20rf = CAST(? AS integer), " + "loading_20rf = CAST(? AS integer), "
			+ "  btf_teus= CAST(? AS numeric), btf_tons= CAST(? AS numeric), " + "cell_notes = CAST(? AS jsonb), "
			+ "row_order = CAST(? AS integer), " + "modifiedDate = NOW() " + " WHERE btl_id = ? ";

	public static final String UPDATE_PTR_REPORT = " UPDATE performance_tracker " + " SET serviceId = ?, "
			+ " vesselName = ?, " + " voyage = ?, " + " vesselcode = ?, " + " voyageNo = ?, " + " eta = ?, "
			+ " pol = ?, " + " bsa = ?, " + " tonnage = CAST(? AS numeric), " + " destination = ?, "
			+ " teus = CAST(? AS integer), " + " tons = CAST(? AS numeric), " + " createdby = ?, " +

			"projection_20ft = CAST(? AS integer), " + "projection_40ft = CAST(? AS integer), "
			+ "projection_40rf = CAST(? AS integer), " + "projection_teus = CAST(? AS integer), "
			+ "projectionTonnage = CAST(? AS numeric), " +

			"booking_20ft = CAST(? AS integer), " + "booking_40ft = CAST(? AS integer), "
			+ "booking_40rf = CAST(? AS integer), " + "booking_teus = CAST(? AS integer), "
			+ "bookingTonnage = CAST(? AS numeric), " +

			"loading_20ft = CAST(? AS integer), " + "loading_40ft = CAST(? AS integer), "
			+ "loading_40rf = CAST(? AS integer), " + "loading_Teus = CAST(? AS integer), "
			+ "loadingTonnage = CAST(? AS numeric), " +

			"bsaProjectionVariance = CAST(? AS integer), " + "bsaBookingVariance = CAST(? AS integer), "
			+ "bsaLoadingVariance = CAST(? AS integer), " +

			"btlTeu = CAST(? AS integer), " + "btlTonnage = CAST(? AS numeric), " +

			"btl_proj_teu = CAST(? AS integer), " + "btl_proj_ton = CAST(? AS integer), " +

			"principleRemarks = ?, " + "sales_remarks = ?,btlVsFore = CAST(? AS integer), "
			+ "projection_20rf = CAST(? AS integer), " + "booking_20rf = CAST(? AS integer), "
			+ "loading_20rf = CAST(? AS integer), " + "  btf_teus= CAST(? AS numeric), btf_tons= CAST(? AS numeric), "
			+ "modifiedDate = NOW() " + " WHERE tracker_id = ? ";

//	public static final String INSERT_BTL_REPORT=" INSERT INTO btl_report  \r\n" + 
//			"	   (serviceId,vesselName,voyageNo, eta, pol, bsa, tonnage, destination, teus, tons,createdBy,CreatedDate)  \r\n" + 
//			"		  VALUES (?,?,?, ?, ?, ?, CAST(? AS numeric), ?, CAST(? AS integer), CAST(? AS numeric),?,NOW()) ";
//	

	public static final String Btl_log_Report = " SELECT brl.employee_id as modifiedBy, \r\n"
			+ "			    em.emp_name,\r\n"
			+ "                to_char(brl.log_date, 'DD-MON-YYYY HH24:MI') as modifiedDate, \r\n"
			+ "                brl.action_type as action, \r\n"
			+ "                brl.log_description as logDescription      \r\n"
			+ "                FROM btl_report_log brl\r\n"
			+ "                join employee_master em  on em.emp_id=brl.employee_id\r\n"
			+ "                WHERE vessel_id = ? AND service_id = ?\r\n"
			+ "                ORDER BY log_date DESC LIMIT 5; ";

	public static final String sqlInsertLog = "INSERT INTO public.btl_report_log "
			+ "(employee_id, log_date, vessel_id, service_id, action_type, log_description, userip, last_updated_date) "
			+ "VALUES (?, CURRENT_TIMESTAMP, ?, ?, ?, ?,?, CURRENT_TIMESTAMP)";

	public static final String INSERT_BTL_REPORT = " INSERT INTO btl_report\r\n"
			+ "(serviceId, vesselName,voyage,vesselcode, voyageNo, eta, pol, bsa, tonnage, destination, teus, tons, createdBy, createdDate,\r\n"
			+ "btf_teus, btf_tons,  "
			+ "projection_20ft, projection_40ft, projection_40rf, projection_teus, projectionTonnage,\r\n"
			+ "booking_20ft, booking_40ft, booking_40rf, booking_teus, bookingTonnage,\r\n"
			+ "loading_20ft, loading_40ft, loading_40rf, loading_Teus, loadingTonnage,\r\n"
			+ "bsaProjectionVariance, bsaBookingVariance, bsaLoadingVariance,\r\n"
			+ "btlTeu, btlTonnage,Btl_proj_teu,Btl_proj_ton,\r\n"
			+ "principleRemarks, frontLineRemarks,projection_20rf, booking_20rf, loading_20rf, cell_notes,instruction,headerBsa, row_order, port_sequence)\r\n"
			+ "VALUES (?, ?,?, ?, ?, ?, ?, ?, CAST(? AS numeric), ?, CAST(? AS integer), CAST(? AS numeric), ?, NOW(),\r\n"
			+ "CAST(? AS numeric), CAST(? AS numeric), "
			+ "CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS numeric),\r\n"
			+ "CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS numeric),\r\n"
			+ "CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS numeric),\r\n"
			+ "CAST(? AS integer), CAST(? AS integer), CAST(? AS integer),\r\n"
			+ "CAST(? AS integer), CAST(? AS numeric),\r\n" + "CAST(? AS integer), CAST(? AS integer),\r\n"
			+ "?, ?,CAST(? AS integer), CAST(? AS integer), CAST(? AS integer), CAST(? AS jsonb),?,?, CAST(? AS integer),  CAST(? AS integer)); ";

	// EXACT INSERT FOR YOUR NEW TABLE
	public static final String INSERT_PTR_REPORT = "INSERT INTO public.performance_tracker ("
			+ "serviceid, vesselcode, voyageno, eta, pol, destination,fpod,tonnage, btlteu, btltonnage, "
			+ "projection_20ft, projection_40ft, projection_20rf, projection_40rf, projection_teus, projectiontonnage, "
			+ "booking_20ft, booking_40ft, booking_20rf, booking_40rf, booking_teus, bookingtonnage, "
			+ "loading_20ft, loading_40ft, loading_20rf, loading_40rf, loading_teus, loadingtonnage, "
			+ "bsabookingvariance, bsaloadingvariance, ff_teus_pct, ff_tons_pct, "
			+ "sales_remarks,btlVsFore, instruction, createdby, createddate" + ") VALUES (" +

			"?, ?, ?, ?, ?, ?, ?, " + // 6

			"CAST(? AS NUMERIC), CAST(? AS NUMERIC), CAST(? AS NUMERIC), " + // 3 → 9

			"?, ?, ?, ?, CAST(? AS NUMERIC), CAST(? AS NUMERIC), " + // 6 → 15

			"?, ?, ?, ?, CAST(? AS NUMERIC), CAST(? AS NUMERIC), " + // 6 → 21

			"?, ?, ?, ?, CAST(? AS NUMERIC), CAST(? AS NUMERIC), " + // 6 → 27

			"CAST(? AS NUMERIC), CAST(? AS NUMERIC), CAST(? AS NUMERIC), CAST(? AS NUMERIC), " + // 4 → 31

			"?,CAST(? AS NUMERIC), ?, ?, NOW()" + // 3 → 34 + NOW()
			")";

	// EXACT UPDATE FOR YOUR NEW TABLE

	public static final String CHECK_PTR_DUPLICATE = "SELECT COUNT(*) FROM public.performance_tracker "
			+ "WHERE serviceid = ? " + "AND vesselcode = ? " + "AND voyageno = ? "
			+ "AND COALESCE(pol, '') = COALESCE(?, '') " + "AND COALESCE(destination, '') = COALESCE(?, '') "
					+ " AND COALESCE(fpod,'') = COALESCE(?, '')  ";

	public static final String UPDATE_INSTRUCTION_ONLY = "UPDATE btl_report SET instruction = ?,headerBsa=? WHERE vesselname = ? AND serviceid = ?";

	public static final String GET_PRE_CURRENT_VOYAGES = "with curVoyages as (select voyageId from ( "
			+ "select   VS.voyage_id voyageId,min(ETA) eta from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON "
			+ "VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID where vessel_schedule_id="
			+ "(select vessel_schedule_id from vessel_schedule where VESSEL_CODE =? and SERVICE_CODE =? ) AND "
			+ "ETA::DATE < NOW()::DATE AND voyage_id <> ('TOKO-0082A') AND voyage_id not in(select DISTINCT VS.voyage_id from VSL_VOYAGE_SCHEDULE VS "
			+ "INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE) " + "group by VS.voyage_id ) t1 "
			+ "order by ETA desc,cast(regexp_replace(substring(voyageId,position('-' in voyageId)+1), '[^\\d]', '', 'g') as int) desc "
			+ "limit 8), "
			+ "preVoyages as (select DISTINCT VS.voyage_id voyageId from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL  "
			+ "ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =?  and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE and voyage_id not in('TOKO-0082A')) "
			+ "select string_agg(''''||voyageId||'''',',') from ("
			+ "select voyageId from curVoyages union select voyageId from preVoyages ) t1  ";

	public static final String GET_VOYAGE_DTL_PORT(String prevCrntVoyages) {
		return "select "
				+ "	vessel_name as vesselCode,   voyage_no as voyageId,   PORT_ID as startPort,  PORT_ID as pol, "
				+ "	NEXT_PORT as endPort, NEXT_PORT as destination,  to_char(bosp_dt,'dd/mm/yyyy hh24:mi') ets, "
				+ "	port_sequence as portSequence,   round(speed::numeric,2) as speed, " + "	remarks as remark, "
				+ "	(select distance from distance_master where from_port = PORT_ID and to_port=NEXT_PORT) as distance "
				+ "	from " + "	VESSEL_DEPARTURE_HDR  where voyage_no in( "
				+ "	 with actual as (select count(*) voyageLength,voyage_no voyage_id,'A' as flag "
				+ "	from VESSEL_DEPARTURE_HDR where " + "	 VOYAGE_no in (" + prevCrntVoyages + ") "
				+ "	group by voyage_no) , " + "	plan as( "
				+ "	select count(*) as voyageLength,voyage_id,'P' as flag from voyage_port "
				+ "	where VOYAGE_ID in (" + prevCrntVoyages + ") and " + "	to_port_id is not null "
				+ " and is_next_voyage='N' " + "	group by voyage_id) "
				+ "select actual.VOYAGE_ID from  actual inner join plan "
				// + " on actual.voyage_id = plan.voyage_id) order by
				// cast(regexp_replace(substring( voyage_no,position('-' in voyage_no)+1),
				// '[^\\d]', '', 'g') as int) desc,vessel_sailed desc ";
				+ "	on  actual.voyage_id = plan.voyage_id) order by vessel_sailed desc   ";
	}

	public static final String GET_ACTUAL_VOYAGE_DTL = " with VPP as ( \r\n"
			+ "			select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark,vsd.sendmail  from voyage_pol_pod_seq vp \r\n"
			+ "			inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id \r\n"
			+ "			inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id and  vp.pol=vsd.port_code and vp.pod=vsd.end_port \r\n"
			+ "			and vs.voyage_id =?) \r\n"
			+ "			select vp.from_port_id as startPort, vp.from_port_id as pol, vp.rotation_no rotationNo, vp.berth_hour berthingHour, vp.berth_min berthingMin,  \r\n"
			+ "			vp.stay_hrs as portHour, vp.stay_min as portMin, vp.stay_hrs_con as portStayContHour,  \r\n" +
			/*
			 * "  vsm.total_capacity AS bsa,  \r\n" +
			 * "		    vsm.total_weight AS tonnage,"+
			 */
			"			vp.steaming_hour as steamingHour, \r\n"
			+ "			vp.steaming_min as steamingMin, vp.steaming_cont_hour as steamingContHour,  \r\n"
			+ "			vp.to_port_id as endPort, vp.to_port_id as destination, round(vp.speed::numeric,2) as speed, to_char(va.Vessel_Arrived_Harbour,'dd/mm/yyyy hh24:mi') eta, to_char(va.berthed,'dd/mm/yyyy hh24:mi') etb, \r\n"
			+ "			va.port_sequence as portSequence, (select remark from VPP where VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1) remark,\r\n"
			+ "			(select sendmail  from VPP   where  VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id \r\n"
			+ "			limit 1) as sendmail from voyage v,voyage_port vp,  vessel_service_master vsm ,  \r\n"
			+ "			VESSEL_ARRIVAL_HDR va  where v.voyage_id = vp.voyage_id and v.voyage_id = va.voyage_id and v.sector_id = vsm.sector_code and  vsm.vessel_code = v.vessel_id and  \r\n"
			+ "			vp.from_port_id = va.to_port and vp.PORT_SEQUENCE = cast(va.PORT_SEQUENCE as bigint) and v.voyage_id =? and sector_id = ? and va.port_sequence = ?\r\n"
			+ "";

	public static String getPlanLastVoyageDtl(String prevAndCrntVoyages, String lastVoyage) {
		String GET_PLAN_VOYAGE_DTL = "with VPP as ( "
				+ "select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark,vsd.sendmail from voyage_pol_pod_seq vp "
				+ "inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id "
				+ "inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id "
				+ "and  vp.pol=vsd.port_code and vp.pod=vsd.end_port and  vp.voyage_id in (" + prevAndCrntVoyages
				+ ") AND vp.voyage_id not in (select distinct d.voyage_no from vessel_departure_hdr d where d.voyage_no in ("
				+ prevAndCrntVoyages + ") and d.voyage_no <> '" + lastVoyage + "')) "
				+ "select   v.vessel_id  || '-' VesselCode, vp.voyage_id,   port_sequence as portSequence,  "
				+ "from_port_id as startPort, from_port_id as pol,   to_char(eta,'dd/mm/yyyy hh24:mi') as eta, "
				+ "coalesce(berth_hour,0) berthingHour,coalesce(berth_min,0) berthingMin, "
				+ "stay_hrs as portHour,   stay_min as portMin,   stay_hrs_con as portStayContHour, "
				+ "coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), "
				+ "'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, "
				+ "to_port_id as endPort, from_port_id as destination,   vp.steaming_cont_hour as steamingContHour, "
				+ "vp.steaming_hour as steamingHour, " + "vp.steaming_min as steamingMin, " + "(with t as( "
				+ "select distinct distance,SECTOR_ID  from SECTOR_PORT sp where port_id=vp.from_port_id and to_port=vp.to_port_id and leg_dec=vp.leg_dec and  SECTOR_ID=(select sector_id from voyage   where voyage_id =vp.voyage_id) limit 1 ) "
				+ "select  case when ((select distance from t) is null or (select count(*)from t) =0) then (select coalesce(distance,0)  from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) else (select distance from t) end as distance) as distance, "
				+ "speed as speed, "
				+ "rotation_no as rotationNo,is_next_voyage as nextVoyage,out_value outValue,zone_value zoneValue,CASE \r\n"
				+ "    WHEN leg_dec IS NULL OR leg_dec = '0' THEN '' \r\n" + "    ELSE leg_dec \r\n" + "END AS leg, "
				/*
				 * +" vsm.total_capacity AS bsa,  \r\n" + "  vsm.total_weight AS tonnage,  "
				 */
				+ "(select  remark from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1 ) as remark, "
				+ "			(select sendmail from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id limit 1) as sendmail \r\n"
				+ "from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ " inner join vessel_service_master vsm on v.sector_id = vsm.sector_code and  vsm.vessel_code = v.vessel_id "
				+ "where vp.voyage_id in (" + prevAndCrntVoyages + ") " + "and ((vp.voyage_id = '" + lastVoyage
				+ "' and port_sequence not in (select port_sequence::integer from vessel_departure_hdr where voyage_no = '"
				+ lastVoyage + "')))" + "and vp.is_next_voyage = 'N'  "
				+ "order by eta::timestamp ,cast(regexp_replace(substring(vp.voyage_id,position('-' in vp.voyage_id)+1), '[^\\d]', '', 'g') as int), port_sequence";
		return GET_PLAN_VOYAGE_DTL;
	}

	public static String getPlanVoyageDtl(String prevAndCrntVoyages, String lastVoyage, String sectorId) {
		String GET_PLAN_VOYAGE_DTL = "with VPP as ( "
				+ "select distinct vs.voyage_id, vp.pol, pod, vsd.vsl_voy_sch_dtl_rmks remark,vsd.sendmail from voyage_pol_pod_seq vp "
				+ "inner join VSL_VOYAGE_SCHEDULE vs  on vp.voyage_id = vs.voyage_id "
				+ "inner join VSL_VOYAGE_SCHEDULE_DTL vsd  on vs.vsl_voyage_schedule_id = vsd.vsl_voyage_schedule_id "
				+ "and  vp.pol=vsd.port_code and vp.pod=vsd.end_port and  vp.voyage_id in (" + prevAndCrntVoyages
				+ ") AND vp.voyage_id not in (select distinct d.voyage_no from vessel_departure_hdr d where d.voyage_no in ("
				+ prevAndCrntVoyages + ") and d.voyage_no <> '" + lastVoyage + "')) "
				+ "select   v.vessel_id  || '-' VesselCode, vp.voyage_id,   port_sequence as portSequence,  "
				+ "from_port_id as startPort, from_port_id as pol,   to_char(eta,'dd/mm/yyyy hh24:mi') as eta, "
				+ "coalesce(berth_hour,0) berthingHour,coalesce(berth_min,0) berthingMin, "
				+ "stay_hrs as portHour,   stay_min as portMin,   stay_hrs_con as portStayContHour, "
				+ "coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), "
				+ "'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets, "
				+ "to_port_id as endPort,   to_port_id as destination, vp.steaming_cont_hour as steamingContHour, "
				+ "vp.steaming_hour as steamingHour, " + "vp.steaming_min as steamingMin, " + "(with t as( "
				+ "select distinct distance,SECTOR_ID  from SECTOR_PORT sp where port_id=vp.from_port_id and to_port=vp.to_port_id and leg_dec=vp.leg_dec and SECTOR_ID=(select sector_id from voyage   where voyage_id =vp.voyage_id)  limit 1 ) "
				+ "select  case when ((select distance from t) is null or (select count(*)from t) =0) then (select coalesce(distance,0)  from distance_master where from_port=vp.from_port_id and to_port=vp.to_port_id) else (select distance from t) end as distance) as distance, "
				+ "speed as speed, "
				+ "rotation_no as rotationNo,is_next_voyage as nextVoyage,out_value outValue,zone_value zoneValue,CASE \r\n"
				+ "    WHEN leg_dec IS NULL OR leg_dec = '0' THEN '' \r\n" + "    ELSE leg_dec \r\n" + "END AS leg, "
				/*
				 * +" vsm.total_capacity AS bsa,  \r\n" + "  vsm.total_weight AS tonnage,  "
				 */
				+ "(select  remark from VPP where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod=vp.to_port_id limit 1 ) as remark, "
				+ "			(select sendmail  from VPP   where VPP.voyage_id = vp.voyage_id and VPP.pol = vp.from_port_id and VPP.pod = vp.to_port_id limit 1) as sendmail\r\n"
				+ "from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ " inner join vessel_service_master vsm on v.sector_id = vsm.sector_code and  vsm.vessel_code = v.vessel_id "
				+ "where vp.voyage_id in (" + prevAndCrntVoyages + ") " + "and (( vp.voyage_id <> '" + lastVoyage
				+ "' and vp.voyage_id not in (select d.voyage_no from vessel_departure_hdr d where d.voyage_no in ("
				+ prevAndCrntVoyages + ")))) " + "and vp.is_next_voyage = 'N'  and sector_id = '" + sectorId
				+ "' and vp.voyage_id <> 'XPEUP-522N' "
				+ "order by eta::timestamp,cast(regexp_replace(substring(vp.voyage_id,position('-' in vp.voyage_id)+1), '[^\\d]', '', 'g') as int), port_sequence";
		return GET_PLAN_VOYAGE_DTL;
	}

	public static final String GET_SCHEDULE_DTL = "select * from (select "
			+ "vs.vessel_schedule_id as vesselScheduleId, " + "vvs.vsl_voyage_schedule_id as vesselVoyageScheduleId, "
			+ "vvsd.VSL_VOYAGE_SCHEDULE_DTL_ID as vesselVoyageScheduleDtlId, " + "vs.VESSEL_CODE as vesselCode,"
			+ "vvs.APPROVED_BY as approvedBy," + "vvs.PUBLISHED_BY as publishedBy," + "vvs.VOYAGE_ID as voyageId,"
			+ "vvsd.PORT_CODE as startPort," + "vvsd.PORT_CODE as pol," + "vvsd.ETA as eta,"
			+ "vvsd.BERTH_HOUR as berthingHour," + "vvsd.BERTH_MIN as berthingMin," + "vvsd.PORT_STAY_HOUR as portHour,"
			+ "vvsd.PORT_STAY_MIN as portMin," + "vvsd.END_PORT as endPort," + "vvsd.END_PORT as destination,"
			+ "vvsd.port_sequence as portSequence," + "vvsd.DISTANCE as distance,"
			+ "round(vvsd.SPEED::numeric,2) as speed," + "vvsd.STEAMING_HOUR as steamingHour,"
			+ "vvsd.STEAMING_MIN as steamingMin," + "vvsd.ROTATION_NO as rotationNo,vvsd.sendmail as sendmail ,"
			+ "vvsd.VSL_VOY_SCH_DTL_RMKS as remark, " + "is_hide as hidePortFlag," + "out_value outValue,"
			+ "zone_value zoneValue,"
			/*
			 * +" vsm.total_capacity AS bsa,  \r\n" +
			 * "		    vsm.total_weight AS tonnage, "
			 */
			+ "CASE \r\n" + "        WHEN leg_dec = '0' THEN ''   \r\n" + "        ELSE leg_dec \r\n"
			+ "    END AS leg   " + "from " + "vessel_schedule vs, " + "VSL_VOYAGE_SCHEDULE vvs, "
			+ "VSL_VOYAGE_SCHEDULE_DTL vvsd, " + "  vessel_service_master vsm  " + "where "
			+ "vs.vessel_schedule_id = vvs.vessel_schedule_id and "
			+ "vvs.VSL_VOYAGE_SCHEDULE_ID = vvsd.VSL_VOYAGE_SCHEDULE_ID "
			+ "  and vs.service_code = vsm.sector_code and  vsm.vessel_code = vs.vessel_code " + "and vvs.VOYAGE_ID in("
			+ "with curVoyages as (select voyageId from (select   "
			+ "VS.voyage_id voyageId,min(ETA) eta from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE < NOW()::DATE AND "
			+ "voyage_id not in(select DISTINCT VS.voyage_id from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE) group by VS.voyage_id ) t1 order by eta desc limit 2), "
			+ "preVoyages as (select DISTINCT VS.voyage_id voyageId from VSL_VOYAGE_SCHEDULE VS INNER JOIN VSL_VOYAGE_SCHEDULE_DTL VSDTL "
			+ "ON VS.VSL_VOYAGE_SCHEDULE_ID=VSDTL.VSL_VOYAGE_SCHEDULE_ID "
			+ "where vessel_schedule_id=(select vessel_schedule_id from vessel_schedule where "
			+ "VESSEL_CODE =? and SERVICE_CODE =? ) AND ETA::DATE >= NOW()::DATE) "
			+ "select voyageId from curVoyages union select voyageId from preVoyages) ";


	public static final String GET_VOYAGE_LIST = "WITH vp_data AS ( " + "    SELECT DISTINCT voyage_id "
			+ "    FROM voyage_port " + "    WHERE split_part(voyage_id, '-', 1) = ? " + "), " + "vsl_data AS ( "
			+ "    SELECT DISTINCT vsl.voyage_id " + "    FROM vsl_voyage_schedule vsl "
			+ "    WHERE vsl.vessel_schedule_id IN ( " + "        SELECT vessel_schedule_id "
			+ "        FROM vessel_schedule " + "        WHERE vessel_code = ? " + "    ) "
			+ "    AND vsl.approved_by IS NOT NULL " + ") " + "SELECT l.voyage FROM ( SELECT voyage_id AS voyage FROM vp_data " + "UNION "
			+ "SELECT vsl.voyage_id " + "FROM vsl_data vsl " + "WHERE NOT EXISTS ( " + "    SELECT 1 "
			+ "    FROM vp_data vp " + "    WHERE vp.voyage_id = vsl.voyage_id " + ") ) l "
			// only the selected service; a voyage known only to the vessel schedule has no service and stays listed
			+ "WHERE NOT EXISTS ( SELECT 1 FROM voyage v WHERE v.voyage_id = l.voyage AND v.sector_id <> ? )";

	public static final String GET_EXISTING_BTL_VOYAGES = "SELECT DISTINCT (vesselcode || voyageno) FROM btl_report "
			+ "WHERE vesselname = ? AND serviceid = ?";


	public static final String getPerfomancetraker = " WITH raw_schedule AS (\r\n" + 
			"\r\n" + 
			"    SELECT\r\n" + 
			"        vp.voyage_id,\r\n" + 
			"        TRIM(pm.port_iso_code) AS port_code,\r\n" + 
			"        vp.eta,\r\n" + 
			"        1 AS priority\r\n" + 
			"\r\n" + 
			"    FROM voyage_port vp\r\n" + 
			"\r\n" + 
			"    LEFT JOIN port_master pm\r\n" + 
			"        ON TRIM(pm.port_code) = TRIM(vp.from_port_id)\r\n" + 
			"\r\n" + 
			"    WHERE vp.voyage_id IN (%1$s)\r\n" + 
			"\r\n" + 
			"    UNION ALL\r\n" + 
			"\r\n" + 
			"    SELECT\r\n" + 
			"        vvs.voyage_id,\r\n" + 
			"        TRIM(pm.port_iso_code) AS port_code,\r\n" + 
			"        dtl.eta,\r\n" + 
			"        2 AS priority\r\n" + 
			"\r\n" + 
			"    FROM vsl_voyage_schedule vvs\r\n" + 
			"\r\n" + 
			"    JOIN vsl_voyage_schedule_dtl dtl\r\n" + 
			"        ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id\r\n" + 
			"\r\n" + 
			"    LEFT JOIN port_master pm\r\n" + 
			"        ON TRIM(pm.port_code) = TRIM(dtl.port_code)\r\n" + 
			"\r\n" + 
			"    WHERE vvs.voyage_id IN (%1$s)\r\n" + 
			"), voyage_schedule AS (     SELECT voyage_id, port_code, eta     FROM (         SELECT voyage_id, port_code, eta,            "
			+ "    ROW_NUMBER() OVER (PARTITION BY voyage_id, port_code ORDER BY priority, eta) rn    "
			+ "     FROM raw_schedule     ) t     WHERE rn = 1 ), sp_clean AS (     SELECT         vsl_voy AS voyageNo,         TRIM(pol) AS pol,         TRIM(pod) AS pod,         TRIM(fpod) AS fpod,         SUM(f20) AS f20,      "
			+ "   SUM(f40) AS f40,         SUM(f20rf) AS f20rf,         SUM(f40rf) AS f40rf,         SUM(NULLIF(TRIM(tons),'')::numeric) AS tons     FROM salesforecast_report     WHERE vsl_voy IN (%1$s)     GROUP BY  "
			+ "       vsl_voy,         TRIM(pol),         TRIM(pod),TRIM(fpod),         TRIM(fpod) ), \r\n"
			+ "\r\n" + "booking AS (\r\n" + "    SELECT\r\n" + "        brh.voyage_no,\r\n" + "\r\n"
			+ "        TRIM(pol_pm.port_iso_code) AS pol,\r\n" + "        TRIM(pod_pm.port_iso_code) AS pod,\r\n"
			+ "        TRIM(fpod_pm.port_iso_code) AS fpod,\r\n" + "\r\n"
			+ "        SUM(COALESCE(brd.d20,0)) AS booking_20ft,\r\n"
			+ "        SUM(COALESCE(brd.d40,0)) AS booking_40ft,\r\n"
			+ "        SUM(COALESCE(brd.r20,0)) AS booking_20rf,\r\n"
			+ "        SUM(COALESCE(brd.r40,0)) AS booking_40rf,\r\n"
			+ "        SUM(COALESCE(brd.weight,0)) AS weight\r\n" + "\r\n" + "    FROM booking_request_header brh\r\n"
			+ "\r\n" + "    JOIN booking_request_detail brd\r\n" + "        ON brd.book_req_id = brh.book_req_id\r\n"
			+ "\r\n" + "    LEFT JOIN port_master pol_pm\r\n" + "        ON TRIM(pol_pm.port_code) = TRIM(brd.pol)\r\n"
			+ "\r\n" + "    LEFT JOIN port_master pod_pm\r\n" + "        ON TRIM(pod_pm.port_code) = TRIM(brd.pod)\r\n"
			+ "\r\n" + "    LEFT JOIN port_master fpod_pm\r\n"
			+ "        ON TRIM(fpod_pm.port_code) = TRIM(brd.fpod)\r\n" + "\r\n"
			+ "    WHERE brh.voyage_no IN (%1$s)\r\n" + "\r\n" + "    GROUP BY\r\n" + "        brh.voyage_no,\r\n"
			+ "        TRIM(pol_pm.port_iso_code),\r\n" + "        TRIM(pod_pm.port_iso_code),\r\n"
			+ "        TRIM(fpod_pm.port_iso_code)\r\n" + "),\r\n" + "\r\n" + "loading AS (\r\n" + "    SELECT\r\n"
			+ "        ls.voyage_id,\r\n" + "\r\n" + "        TRIM(pol_pm.port_iso_code) AS pol,\r\n"
			+ "        TRIM(pod_pm.port_iso_code) AS pod,\r\n" + "        TRIM(fpod_pm.port_iso_code) AS fpod,\r\n"
			+ "\r\n" + "        SUM(COALESCE(ls.d20,0)) AS loading_20ft,\r\n"
			+ "        SUM(COALESCE(ls.d40,0)) AS loading_40ft,\r\n"
			+ "        SUM(COALESCE(ls.r20,0)) AS loading_20rf,\r\n"
			+ "        SUM(COALESCE(ls.r40,0)) AS loading_40rf,\r\n"
			+ "        SUM(COALESCE(ls.total_weight,0)) AS total_weight\r\n" + "\r\n"
			+ "    FROM loading_summary ls\r\n" + "\r\n" + "    LEFT JOIN port_master pol_pm\r\n"
			+ "        ON TRIM(pol_pm.port_code) = TRIM(ls.pol)\r\n" + "\r\n" + "    LEFT JOIN port_master pod_pm\r\n"
			+ "        ON TRIM(pod_pm.port_code) = TRIM(ls.pod)\r\n" + "\r\n" + "    LEFT JOIN port_master fpod_pm\r\n"
			+ "        ON TRIM(fpod_pm.port_code) = TRIM(ls.fpod)\r\n" + "\r\n" + "    WHERE ls.voyage_id IN (%1$s)\r\n"
			+ "\r\n" + "    GROUP BY\r\n" + "        ls.voyage_id,\r\n" + "        TRIM(pol_pm.port_iso_code),\r\n"
			+ "        TRIM(pod_pm.port_iso_code),\r\n" + "        TRIM(fpod_pm.port_iso_code)\r\n" + "),\r\n" + "\r\n"
			+ "all_combinations AS (     SELECT voyageNo AS v_id, pol, pod, fpod FROM sp_clean     UNION     SELECT voyage_no AS v_id, pol, pod, fpod FROM booking     UNION     SELECT voyage_id AS v_id, pol, pod, "
			+ "fpod FROM loading ) SELECT     comb.v_id AS voyageNo,     vs.eta,     comb.pol,     comb.pod AS destination,  "
			+ "   comb.fpod AS fpod,     COALESCE(sp.f20, 0) AS projection_20ft,     COALESCE(sp.f40, 0) AS projection_40ft,   "
			+ "  COALESCE(sp.f20rf, 0) AS projection_20rf,     COALESCE(sp.f40rf, 0) AS projection_40rf,     COALESCE(sp.tons, 0) AS projectionTonnage,   "
			+ "  COALESCE(b.booking_20ft, 0) AS booking_20ft,     COALESCE(b.booking_40ft, 0) AS booking_40ft,     COALESCE(b.booking_20rf, 0) AS booking_20rf,     COALESCE(b.booking_40rf, 0) AS booking_40rf,   "
			+ "  COALESCE(b.weight, 0) AS bookingTonnage,     COALESCE(l.loading_20ft, 0) AS loading_20ft,     COALESCE(l.loading_40ft, 0) AS loading_40ft,     COALESCE(l.loading_20rf, 0) AS loading_20rf,     COALESCE(l.loading_40rf, 0) AS loading_40rf,     "
			+ "COALESCE(l.total_weight, 0) AS loadingTonnage FROM all_combinations comb LEFT JOIN voyage_schedule vs        ON comb.v_id = vs.voyage_id       AND comb.pol = vs.port_code LEFT JOIN sp_clean sp    "
			+ "    ON comb.v_id = sp.voyageNo       AND comb.pol = sp.pol       AND comb.pod = sp.pod   "
			+ "    AND COALESCE(comb.fpod,'') = COALESCE(sp.fpod,'') LEFT JOIN booking b        ON comb.v_id = b.voyage_no    "
			+ "   AND comb.pol = b.pol       AND comb.pod = b.pod       AND COALESCE(comb.fpod,'') = COALESCE(b.fpod,'')"
			+ " LEFT JOIN loading l        ON comb.v_id = l.voyage_id       AND comb.pol = l.pol       AND comb.pod = l.pod     "
			+ "  AND COALESCE(comb.fpod,'') = COALESCE(l.fpod,'') ORDER BY comb.v_id, comb.pol, comb.pod, comb.fpod ";

	public static final String GET_SAVED_BTL_REPORT_DATA = "SELECT "
			+ " btl_id, serviceid, vesselname, voyageno as voyageId, "
			+ " voyageno as voyageNo, eta, pol, bsa, tonnage, "
			+ " destination, teus, tons, projection_20ft, projection_40ft, projection_40rf, "
			+ " projection_teus, projectiontonnage as projectionTonnage, booking_20ft, "
			+ " booking_40ft, booking_40rf, booking_teus, bookingtonnage as bookingTonnage, "
			+ " loading_20ft, loading_40ft, loading_40rf, loading_teus, loadingtonnage as loadingTonnage, "
			+ " bsaprojectionvariance as bsaProjectionVariance, bsabookingvariance as bsaBookingVariance, "
			+ " bsaloadingvariance as bsaLoadingVariance, btlteu as btlTeu, btltonnage as btlTonnage, "
			+ " principleremarks as principleRemarks, frontlineremarks as frontLineRemarks, "
			+ " vesselcode, cell_notes, instruction, headerBsa, btl_proj_teu, btl_proj_ton " + " FROM btl_report "
			+ " WHERE vesselname = ? AND serviceid = ? " + " AND (vesselcode || voyageno) IN (%s) " + // Dynamic
																										// placeholder
																										// for IN clause
			" ORDER BY eta ASC";

//	public static final String getForecastDtlList = "  WITH vp_data AS (\r\n" + 
//			  "    SELECT \r\n" + 
//			  "        vp.voyage_id AS vslVoy, vp.port_sequence || ' - ' || vp.from_port_id AS pol, "
//			  // + "vp.to_port_id as pod, "
//			  + "vp.eta,vp.port_sequence\r\n" + 
//			  "    FROM voyage_port vp\r\n" + 
//			  "   WHERE vp.from_port_id IN (:polList)  and vp.is_next_voyage='N' AND vp.eta >= CURRENT_DATE \r\n" + 
//			  "),\r\n" + 
//			  "\r\n" + 
//			  "vvs_data AS (\r\n" + 
//			  "    SELECT \r\n" + 
//			  "        vvs.voyage_id AS vslVoy,dtl.port_sequence || ' - ' || dtl.port_code AS pol, "
//			  // + "dtl.end_port as pod, "
//			  + "dtl.eta,dtl.port_sequence\r\n" + 
//			  "    FROM vsl_voyage_schedule vvs\r\n" + 
//			  "    JOIN vsl_voyage_schedule_dtl dtl ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id\r\n" + 
//			  "    WHERE dtl.port_code IN (:polList) AND dtl.eta >= CURRENT_DATE \r\n" + 
//			  ")\r\n" + 
//			  "SELECT * FROM vp_data\r\n" + 
//			  "UNION ALL\r\n" + 
//			  "SELECT vvs.* FROM vvs_data vvs\r\n" + 
//			  "WHERE NOT EXISTS ( SELECT 1 FROM vp_data vp \r\n" + 
//			  "    WHERE vp.vslVoy = vvs.vslVoy\r\n" + 
//			  "); ";

	public static final String getForecastDtlList = "WITH vp_data AS (  \r\n" + "			      SELECT   \r\n"
			+ "			          vp.voyage_id AS vslVoy, vp.port_sequence || ' - ' || vp.from_port_id AS pol, \r\n"
			+ "			    vp.to_port_id as pod, \r\n"
			+ "			   vp.eta,vp.port_sequence  ,vs.vessel_code AS id,\r\n" + "    vs.vessel_name AS text\r\n"
			+ "			      FROM voyage_port vp  \r\n" + "			      LEFT JOIN vessel_master vs \r\n"
			+ "    ON vs.vessel_code = split_part(vp.voyage_id, '-', 1)\r\n"
			+ "			     WHERE vp.from_port_id IN (:polList)  and vp.is_next_voyage='N' AND vp.eta >= CURRENT_DATE   \r\n"
			+ "			  ),  \r\n" + "			    \r\n" + "			  vvs_data AS (  \r\n"
			+ "			      SELECT   \r\n"
			+ "			          vvs.voyage_id AS vslVoy,dtl.port_sequence || ' - ' || dtl.port_code AS pol, \r\n"
			+ "			    dtl.end_port as pod, \r\n"
			+ "			   dtl.eta,dtl.port_sequence ,vs.vessel_code AS id,\r\n" + "    vs.vessel_name AS text \r\n"
			+ "			      FROM vsl_voyage_schedule vvs  \r\n"
			+ "			      JOIN vsl_voyage_schedule_dtl dtl ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id  \r\n"
			+ "			      LEFT JOIN vessel_master vs \r\n"
			+ "    ON vs.vessel_code = split_part(vvs.voyage_id, '-', 1)\r\n"
			+ "			      WHERE dtl.port_code IN (:polList) AND dtl.eta >= CURRENT_DATE   \r\n"
			+ "			  )  \r\n" + "			  SELECT * FROM vp_data  \r\n" + "			  UNION ALL  \r\n"
			+ "			  SELECT vvs.* FROM vvs_data vvs  \r\n"
			+ "			  WHERE NOT EXISTS ( SELECT 1 FROM vp_data vp   \r\n"
			+ "			      WHERE vp.vslVoy = vvs.vslVoy)";

//	public static final String getsearchdata = "WITH vp_data AS (  \r\n" + 
//			"			      SELECT   \r\n" + 
//			"			          vp.voyage_id AS vslVoy, vp.port_sequence || ' - ' || vp.from_port_id AS pol, \r\n" + 
//			"			    vp.to_port_id as pod, \r\n" + 
//			"			   vp.eta,vp.port_sequence  ,vs.vessel_code AS id,\r\n" + 
//			"    vs.vessel_name AS text\r\n" + 
//			"			      FROM voyage_port vp  \r\n" + 
//			"			      LEFT JOIN vessel_master vs \r\n" + 
//			"    ON vs.vessel_code = split_part(vp.voyage_id, '-', 1)\r\n" + 
//			"			     WHERE vp.from_port_id IN (:polList) and vp.voyage_id in (:voyageList) and vp.is_next_voyage='N' AND vp.eta >= CURRENT_DATE   \r\n" + 
//			"			  ),  \r\n" + 
//			"			    \r\n" + 
//			"			  vvs_data AS (  \r\n" + 
//			"			      SELECT   \r\n" + 
//			"			          vvs.voyage_id AS vslVoy,dtl.port_sequence || ' - ' || dtl.port_code AS pol, \r\n" + 
//			"			    dtl.end_port as pod, \r\n" + 
//			"			   dtl.eta,dtl.port_sequence ,vs.vessel_code AS id,\r\n" + 
//			"    vs.vessel_name AS text \r\n" + 
//			"			      FROM vsl_voyage_schedule vvs  \r\n" + 
//			"			      JOIN vsl_voyage_schedule_dtl dtl ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id  \r\n" + 
//			"			      LEFT JOIN vessel_master vs \r\n" + 
//			"    ON vs.vessel_code = split_part(vvs.voyage_id, '-', 1)\r\n" + 
//			"			      WHERE dtl.port_code IN (:polList) and vvs.voyage_id in (:voyageList) AND dtl.eta >= CURRENT_DATE   \r\n" + 
//			"			  )  \r\n" + 
//			"			  SELECT * FROM vp_data  \r\n" + 
//			"			  UNION ALL  \r\n" + 
//			"			  SELECT vvs.* FROM vvs_data vvs  \r\n" + 
//			"			  WHERE NOT EXISTS ( SELECT 1 FROM vp_data vp   \r\n" + 
//			"			      WHERE vp.vslVoy = vvs.vslVoy)";

	public static final String getsearchdata = "WITH vp_data AS (    \r\n" + "			      SELECT     \r\n"
			+ "			          vp.voyage_id AS vslVoy, pm.port_iso_code AS pol,   \r\n"
			+ "			   vp.eta,vp.port_sequence  ,vs.vessel_code AS id,  \r\n" + "    vs.vessel_name AS text  \r\n"
			+ "			      FROM voyage_port vp    \r\n"
			+ "			      LEFT JOIN vessel_master vs   ON vs.vessel_code = split_part(vp.voyage_id, '-', 1)  \r\n"
			+ "			      left join port_master pm on pm.port_code = vp.from_port_id\r\n"
			+ "			      left join port_master pm1 on pm1.port_code = vp.to_port_id\r\n"
			+ "			     WHERE vp.from_port_id IN (:polList) and vp.voyage_id in (:voyageList) and vp.is_next_voyage='N' AND vp.eta >= CURRENT_DATE     \r\n"
			+ "			  ),    \r\n" + "			      \r\n" + "			  vvs_data AS (    \r\n"
			+ "			      SELECT     \r\n"
			+ "			          vvs.voyage_id AS vslVoy, pm.port_iso_code AS pol,   \r\n"
			+ "			   dtl.eta,dtl.port_sequence ,vs.vessel_code AS id,  \r\n" + "    vs.vessel_name AS text   \r\n"
			+ "			      FROM vsl_voyage_schedule vvs    \r\n"
			+ "			      JOIN vsl_voyage_schedule_dtl dtl ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id    \r\n"
			+ "			      LEFT JOIN vessel_master vs   ON vs.vessel_code = split_part(vvs.voyage_id, '-', 1)  \r\n"
			+ "			      left join port_master pm on pm.port_code = dtl.port_code\r\n"
			+ "			      left join port_master pm1 on pm1.port_code = dtl.end_port\r\n"
			+ "			      WHERE dtl.port_code IN (:polList) and vvs.voyage_id in (:voyageList) AND dtl.eta >= CURRENT_DATE     \r\n"
			+ "			  )    \r\n" + "			  SELECT * FROM vp_data    \r\n" + "			  UNION ALL    \r\n"
			+ "			  SELECT vvs.* FROM vvs_data vvs    \r\n"
			+ "			  WHERE NOT EXISTS ( SELECT 1 FROM vp_data vp     \r\n"
			+ "			      WHERE vp.vslVoy = vvs.vslVoy)";

	public static final String GET_CUSTOMER_SHORTNAME_LIST = "Select mlo_short_name || ' - ' || mlo_Name as text,mlo_short_name as id from mlo_master order by mlo_short_name";

//	public static final String getcountrybasedport = "select PORT_CODE as id, PORT_CODE as text from port_master where country_id = ? ";

	public static final String getcountrybasedport = "select distinct port_iso_code as id, port_iso_code as text from port_master where country_id = ? ";

//	public static final String getPodsByVoyage = " WITH vp_voyages AS (\r\n" + "    SELECT DISTINCT voyage_id\r\n"
//			+ "    FROM voyage_port\r\n" + "    WHERE voyage_id IN (:voyageList)\r\n" + "),\r\n" + "\r\n"
//			+ "final_data AS (\r\n" + "    SELECT vp.voyage_id, vp.port_sequence, vp.from_port_id AS port\r\n"
//			+ "    FROM voyage_port vp\r\n" + "    WHERE vp.voyage_id IN (SELECT voyage_id FROM vp_voyages)\r\n"
//			+ "    UNION ALL\r\n" + "    SELECT  vvs.voyage_id, dtl.port_sequence, dtl.port_code AS port\r\n"
//			+ "    FROM vsl_voyage_schedule vvs\r\n" + "    JOIN vsl_voyage_schedule_dtl dtl \r\n"
//			+ "        ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id\r\n"
//			+ "    WHERE vvs.voyage_id IN (:voyageList)\r\n"
//			+ "    AND vvs.voyage_id NOT IN (SELECT voyage_id FROM vp_voyages)\r\n" + ")\r\n" + "SELECT \r\n"
//			+ "    voyage_id, port_sequence || ' - ' || port AS pod\r\n" + "FROM final_data\r\n"
//			+ "ORDER BY voyage_id, port_sequence; ";

	public static final String getPodsByVoyage = "WITH vp_voyages AS (    SELECT DISTINCT voyage_id\r\n"
			+ "    FROM voyage_port    WHERE voyage_id IN (:voyageList)),\r\n"
			+ "final_data AS (    SELECT vp.voyage_id, vp.port_sequence, pm.port_iso_code AS port\r\n"
			+ "    FROM voyage_port vp   \r\n" + "    left join port_master pm on pm.port_code = vp.from_port_id \r\n"
			+ "    WHERE vp.voyage_id IN (SELECT voyage_id FROM vp_voyages)\r\n" + "    UNION ALL  \r\n"
			+ "    SELECT  vvs.voyage_id, dtl.port_sequence, pm.port_iso_code AS port\r\n"
			+ "    FROM vsl_voyage_schedule vvs    JOIN vsl_voyage_schedule_dtl dtl ON vvs.vsl_voyage_schedule_id = dtl.vsl_voyage_schedule_id\r\n"
			+ "    left join port_master pm on pm.port_code = dtl.port_code \r\n"
			+ "    WHERE vvs.voyage_id IN (:voyageList)\r\n"
			+ "    AND vvs.voyage_id NOT IN (SELECT voyage_id FROM vp_voyages))SELECT distinct\r\n"
			+ "    voyage_id,  port  AS pod FROM final_data\r\n" + "ORDER BY voyage_id, pod";

	public static final String INSERT_FORECAST_REPORT = "INSERT INTO salesforecast_report "
			+ "(vsl_voy, pol, pod, customer_name, customer_code, f20, f40, f20rf, f40rf, eta, country_code,tons,vessel, created_by, created_date,cargoType,remarks,fpod) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?,?, ?,now(),?,?,?)";

	public static final String UPDATE_FORECAST_REPORT = "UPDATE salesforecast_report SET "
			+ "vsl_voy = ?, pol = ?, pod = ?, customer_name = ?, customer_code = ?, "
			+ "f20 = ?, f40 = ?, f20rf = ?, f40rf = ?, eta = ?, country_code = ?,tons= ?, "
			+ "modified_by = ?, modified_date = now(),cargoType = ?, remarks = ? ,fpod = ? " + "WHERE forecast_id = ?";

	public static final String DELETE_FORECAST_REPORT = "DELETE FROM salesforecast_report WHERE forecast_id = ?";

	public static final String GET_VESSEL = "  \r\n"
			+ " select distinct v.vessel_code, v.vessel_name,v.vessel_speed \r\n"
			+ "from vessel_master v  left join vessel_service_master vsm on vsm.vessel_code = v.vessel_code\r\n"
			+ "left join sector_master sm on vsm.sector_code = sm.sector_code\r\n"
			+ "left join VIEW_USER_RIGHTS_FOR_LIST ur on sm.sec_company_code = ur.company_code and ur.user_id =?\r\n"
			+ " where  v.VESSEL_ACTIVE = 'Y' and vsm.sector_code=? \r\n" + "order by vessel_name; ";

	public static final String GET_VESSEL_LIST_SINGAPORE_USERS = " select vessel_Code as vesselCode ,vessel_Name as vesselName from  vessel_master vm where vessel_code in (select vessel_code from  vessel_service_master where sector_code in ('COSMOS','CSC','FAD','FAM','FMS','GALEX','SGS','SMX','FAS')) order by vessel_name asc ";

	public static final String GET_VESSEL_LIST_SINGAPORE = " select distinct v.vessel_code as vessel_code , v.vessel_name as vessel_name, v.vessel_speed  as vessel_speed  from vessel_master v, vessel_service_master vsm, sector_master sm,voyage voy, VIEW_USER_RIGHTS_FOR_LIST ur inner join employee_master emp on emp.emp_id = ur.user_id where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))"
			+ " and  voy.vessel_id=v.vessel_code  and ur.user_id = ? and v.FLAG!='T' and v.VESSEL_ACTIVE='Y' order by vessel_name";

	public static final String EDIT_NOON = "SELECT " + "hdr.noon_report_entry_id AS noonReportEntryId, "
			+ "hdr.vessel_code AS vessel, hdr.voyageFrom as voyageFrom," + "hdr.destination AS destination, "
			+ "ve.vessel_name AS vesselView, " + "hdr.latitude AS latitude, "
			+ "to_char(hdr.report_date, 'dd/mm/yyyy') AS date, " + "TO_CHAR(hdr.eta, 'dd/mm/yyyy hh24:mi') AS etaDate, "
			+ "hdr.avg_speed AS avgSpeed, " + "hdr.voyage_no AS voyNo, " + "hdr.location AS location, "
			+ "hdr.langitude AS langitude, " + "hdr.steaming_time AS steamingTime, "
			+ "hdr.steaming_time_total AS steamingTimeTotal, " + "hdr.avg_engine_rpm AS avgEngineRpm, "
			+ "hdr.engine_rpm AS engineRpm, " + "hdr.distance_run AS distanceRun, "
			+ "hdr.total_distance_to_go AS totalDistanceToGo, " + "hdr.total_observed AS totalObserved, "
			+ "hdr.eng_distance AS engDistance, " + "hdr.total_engine AS totalEngine, " + "hdr.slip AS slip, "
			+ "hdr.total_avg_speed as totalAvgSpeed," + "hdr.avg_slip AS avgSlip, " + "hdr.weather AS weather, "
			+ "hdr.wind AS wind, " + "hdr.wind_force AS windForce, " + "hdr.true_course AS trueCourse, "
			+ "hdr.bosp AS bosp, " + "hdr.harbour AS harbour, " + "hdr.main_engine AS mainEngine, "
			+ "hdr.sea_state_dir AS seaStateDir, " + "hdr.sea_state_dir_high AS seaStateDirHigh, "
			+ "hdr.current AS current, " + "hdr.nav_days AS navDays, " + "hdr.nav_hrsone AS navHrsone, "
			+ "hdr.manoeuvring AS manoeuvring, " + "hdr.anchor AS anchor, " + "hdr.me_exhaust AS meExhaust, "
			+ "hdr.jacket_cooling AS jacketCooling, " + "hdr.eng_room_temp AS engRoomTemp, "
			+ "hdr.sea_water_temp AS seaWaterTemp, " + "hdr.intercooler AS intercooler, "
			+ "hdr.scavenge_air_press AS scavengeAirPress, " + "hdr.scavenge_air_temp AS scavengeAirTemp, "
			+ "hdr.turbo_charger AS turboCharger, " + "hdr.me_fuel_oil AS meFuelOil, "
			+ "hdr.total_manoeuvring_hours AS totalManoeuvringHours, " + "hdr.total_anchor_hours AS totalAnchorHours, "
			+ "hdr.total_reefers AS totalReefers " + "FROM noon_report_hdr hdr "
			+ "LEFT JOIN vessel_master ve ON ve.vessel_code = hdr.vessel_code " + "WHERE hdr.noon_report_entry_id = ?";

	public static final String edit_running_hrs = "SELECT \r\n" + "    running_hrs_tbl_id AS runningHrsTblId,\r\n"
			+ "    noon_report_entry_id AS tblId,\r\n" + "    running_hrs_tbl_heading AS type,\r\n"
			+ "    main_engine_rh AS col1,\r\n" + "    main_engine_kw AS col2,\r\n" + "    ae_one_rh AS col3,\r\n"
			+ "    ae_one_kw AS col4,\r\n" + "    ae_two_rh AS col5,\r\n" + "    ae_two_kw AS col6,\r\n"
			+ "    ae_three_rh AS col7,\r\n" + "    ae_three_kw AS col8,\r\n" + "    ae_four_rh AS col9,\r\n"
			+ "    ae_four_kw AS col10,\r\n" + "    shaft_gen_rh AS col11,\r\n" + "    shaft_gen_kw AS col12,\r\n"
			+ "    boiler_rh AS col13\r\n" + "FROM noon_report_entry_running_hrs_tbl\r\n"
			+ "WHERE noon_report_entry_id = ? ORDER BY display_order asc;";

	public static final String edit_purifier = "SELECT \r\n" + "    purifier_tbl_id AS purifierTblId,\r\n"
			+ "    noon_report_entry_id AS tblId,\r\n" + "    purifier_tbl_heading AS type,\r\n"
			+ "    air_com_one AS col1,\r\n" + "    air_com_two AS col2,\r\n" + "    air_com_three AS col3,\r\n"
			+ "    air_com_four AS col4,\r\n" + "    hfo_pur_one AS col5,\r\n" + "    hfo_pur_two AS col6,\r\n"
			+ "    hfo_pur_three AS col7,\r\n" + "    hfo_pur_four AS col8,\r\n" + "    me_lo_one AS col9,\r\n"
			+ "    me_lo_two AS col10,\r\n" + "    ae_lo_one AS col11,\r\n" + "    ae_lo_two AS col12,\r\n"
			+ "    do_pur AS col13\r\n" + "FROM noon_report_entry_purifier_tbl\r\n"
			+ "WHERE noon_report_entry_id = ? ORDER BY display_order asc;";

	public static final String edit_consumption = "SELECT\r\n" + "    consumption_tbl_id AS consumptionTblId,\r\n"
			+ "    noon_report_entry_id AS tblId,\r\n" + "    consumption_tbl_heading AS type,\r\n"
			+ "    last_rob AS col1,\r\n" + "    consump AS col2,\r\n" + "    produced_rec AS col3,\r\n"
			+ "    current_rob AS col4,\r\n" + "    me AS col5,\r\n" + "    ae_one AS col6,\r\n"
			+ "    ae_two AS col7,\r\n" + "    ae_three AS col8,\r\n" + "    ae_four AS col9,\r\n"
			+ "    boiler AS col10\r\n" + "FROM noon_report_entry_consumption_tbl\r\n"
			+ "WHERE noon_report_entry_id = ? ORDER BY display_order asc;";

	public static final String FIND_PTR_ID = "SELECT tracker_id FROM performance_tracker " + "WHERE serviceid = ? "
			+ "AND vesselcode = ? " + "AND voyageno = ? " + "AND COALESCE(pol,'') = COALESCE(?, '') "
			+ "AND COALESCE(destination,'') = COALESCE(?, '')  AND COALESCE(fpod,'') = COALESCE(?, '') " + "LIMIT 1";

	public static final String AUTO_UPDATE_PTR = "UPDATE performance_tracker SET " +

			"projection_20ft = CAST(? AS INTEGER), " + "projection_40ft = CAST(? AS INTEGER), "
			+ "projection_20rf = CAST(? AS INTEGER), " + "projection_40rf = CAST(? AS INTEGER), "
			+ "projectiontonnage = CAST(? AS NUMERIC), " +

			"booking_20ft = CAST(? AS INTEGER), " + "booking_40ft = CAST(? AS INTEGER), "
			+ "booking_20rf = CAST(? AS INTEGER), " + "booking_40rf = CAST(? AS INTEGER), "
			+ "bookingtonnage = CAST(? AS NUMERIC), " +

			"loading_20ft = CAST(? AS INTEGER), " + "loading_40ft = CAST(? AS INTEGER), "
			+ "loading_20rf = CAST(? AS INTEGER), " + "loading_40rf = CAST(? AS INTEGER), "
			+ "loadingtonnage = CAST(? AS NUMERIC),fpod = ? ," +

			"modifieddate = NOW() , eta = COALESCE(CAST(? AS timestamp), eta)   " +

			"WHERE tracker_id = ?";

	// =========================================================
	// DELETE PERFORMANCE TRACKER QUERY
	// =========================================================

	public static final String DELETE_PTR_BY_KEYS = "DELETE FROM performance_tracker " + "WHERE voyageno = ? "
			+ "AND COALESCE(pol,'') = COALESCE(?, '') " + "AND COALESCE(destination,'') = COALESCE(?, '') and coalesce(fpod,'')  = coalesce(?,'') ";

//	public static final String GET_BOOKING_ID_BY_ROUTE = "SELECT distinct h.book_req_id " + "FROM booking_request_header h "
//			+ "INNER JOIN booking_request_detail d ON h.book_req_id = d.book_req_id " + "WHERE h.vessel_id = ? "
//			+ "AND h.voyage_no = ? " + "AND get_port_iso(d.pol) = ? " + "AND get_port_iso(d.pod) = ?";
	
	public static final String GET_BOOKING_ID_BY_ROUTE =
		    "SELECT DISTINCT h.book_req_id, d.pol, d.pod " +
		    "FROM booking_request_header h " +
		    "JOIN booking_request_detail d ON h.book_req_id = d.book_req_id " +
		    "JOIN port_master pm ON d.pod = pm.port_code " +
		    "WHERE h.vessel_id = ? " +
		    "AND h.voyage_no = ? " +
		    "AND get_port_iso(d.pol) = ? " +
		    "AND pm.port_iso_code = ?";

	public final static String GET_SPECIFIC_BOOKING_DETAILS_BY_LEG() {
		return "select bd.BOOK_REQ_ID, to_char(bd.book_req_dt,'dd/MM/yyyy') AS bkdate, "
				+ "bh.vessel_id, vm.VESSEL_NAME, bh.voyage_no, bh.sector_id, COALESCE(bh.TOTALMOVES, 0) as totalMoves, "
				+ "bd.MLO, MM.MLO_SHORT_NAME, bd.POL, bd.polseq, bd.POD, bd.podseq, "
				+ "bd.POD, bd.FPOD, bd.slot, get_company(bd.slot) as slotName, bd.SUBSLOT, get_company(bd.SUBSLOT) as subslotName, "
				+ "COALESCE(bd.m20,0) as m20, COALESCE(bd.m40,0) as m40, COALESCE(bd.m45,0) as m45, COALESCE(bd.d20,0) as d20, "
				+ "COALESCE(bd.d40,0) as d40, COALESCE(bd.d45,0) as d45, COALESCE(bd.r20,0) as r20, COALESCE(bd.r40,0) as r40, "
				+ "COALESCE(bd.oog20,0) as oog20, COALESCE(bd.oog40,0) as oog40, COALESCE(bd.ri20,0) as ri20, COALESCE(bd.ri40,0) as ri40, "
				+ "COALESCE(bd.mh40,0) as mh40, COALESCE(bd.dh40,0) as dh40, COALESCE(bd.rh40,0) as rh40, COALESCE(bd.di20,0) as di20, "
				+ "COALESCE(bd.di40,0) as di40, COALESCE(bd.di45,0) as di45, COALESCE(bd.mi20,0) as mi20, COALESCE(bd.mi40,0) as mi40, "
				+ "COALESCE(bd.odo20,0) as odo20, COALESCE(bd.odo40,0) as odo40, "
				+ "COALESCE(bd.oogi20,0) as oogi20, COALESCE(bd.oogi40,0) as oogi40, "
				+ "billing_terms as billingTerms, bd.quotation_no as quotationNo, "
				+ "COALESCE(bd.flexi_20,0) as flexi_20, COALESCE(bd.flexi_40,0) as flexi_40, "
				+ "COALESCE(bd.IM51_20,0) as IM51_20, COALESCE(bd.IM51_40,0) as IM51_40, "
				+ "bd.wo_no as wo_no, COALESCE(bd.total_tues,0) as total_tues, "
				+ "COALESCE(bd.weight,0) as weight, COALESCE(bd.oog_slot_loss,0) as oog_slot_loss, bd.flag, "
				+ "bd.remarks, is_transhipment_exists(bd.book_dtl_id) as approved_by, bd.special, "
				+ "bd.stack, bd.imcharge, bd.invoice_to, get_payer_shortname(bd.invoice_to) as invoiceToShort, bd.book_dtl_id as bookingDetailId, bd.shipment, "
				+ "bd.FLAG as transhipmentFlag, EX_VOYAGE, case when bd.created_date::date=now()::date or bd.modified_date::date =now()::date then 1 else 0 end quoteCheck, "
				+ "bd.mode_of_booking from BOOKING_REQUEST_DETAIL bd "
				+ "INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID "
				+ "INNER JOIN VESSEL_MASTER vm on vm.VESSEL_CODE = bh.VESSEL_ID "
				+ "LEFT OUTER JOIN MLO_MASTER MM ON bd.MLO = MM.MLO_CODE "
				+ "LEFT OUTER JOIN MLO_MASTER sl on bd.slot = sl.mlo_CODE "
				+ "LEFT OUTER JOIN STACK_TBL st on bd.STACK = st.CODE "
				+ "WHERE bh.book_req_id = ? AND bd.pol = ? AND bd.pod = ? ";
	}
	
	
	public static final String GET_PORT_CODE_BY_ISO =
		    "SELECT port_code " +
		    "FROM port_master " +
		    "WHERE port_iso_code = ?";
	
	public static final String GET_PTR_BY_ID =
		    "SELECT * FROM performance_tracker WHERE tracker_id = ?";
	
	public static final String getPerformanceTrackerByKeys =  "SELECT * " +
            "FROM performance_tracker " +
            "WHERE voyageno = ? " +
            "AND COALESCE(pol,'') = COALESCE(?, '') " +
            "AND COALESCE(destination,'') = COALESCE(?, '') " +
            " and coalesce(fpod,'') = coalesce(?, '')  "+
            "LIMIT 1";

	// =========================================================
	// TRADE SERVICE BSA / ACTUAL BTL
	// shared between Performance Tracker and Agent Forecast
	// =========================================================

	// BSA and BTL belong to a (voyage, POL) group but are physically repeated on
	// every POD row of that group, and historically only the group-leader row was
	// given a value while its siblings stayed at '0'. MAX over the non-empty
	// values therefore returns the group value whichever POD row happens to hold it.
	public static final String GET_PTR_BSA_BTL_BY_VOYAGE = "SELECT voyageno, TRIM(pol) AS pol, \r\n"
			+ "       MAX(CASE WHEN COALESCE(TRIM(bsa),'') NOT IN ('','0') THEN TRIM(bsa) END) AS bsa, \r\n"
			+ "       MAX(NULLIF(COALESCE(tonnage,0),0))    AS tonnage, \r\n"
			+ "       MAX(NULLIF(COALESCE(btlteu,0),0))     AS btlteu, \r\n"
			+ "       MAX(NULLIF(COALESCE(btltonnage,0),0)) AS btltonnage \r\n"
			+ "FROM performance_tracker \r\n"
			+ "WHERE voyageno IN (:voyageList) \r\n"
			+ "GROUP BY voyageno, TRIM(pol)";

	// BSA fallback = Pre-Voyage Estimation "TOTAL LOADING" per POL, i.e. the sum of
	// that POL row's matrix cells. Verified against the screen: NSICT 285 + 190 =
	// 475 TEUs and 3990 + 2660 = 6650 TONs.
	//
	// The estimation is matched to the voyage one-to-one on
	// vessel_code = the vessel prefix of voyage_no. Records that fail that test are
	// skipped rather than guessed at -- voyage_estimation_hdr.voyage_no is free text
	// and currently holds values like 'tba', 'TBA' and '2605', and vessel_code
	// sometimes holds a vessel NAME ('MARZA ZENITH') instead of a code.
	//
	// Where one voyage has several estimations, the version marked Final on Voyage
	// Forecast Vs Actual wins (MOTKT23092026932); with no Final the original
	// (version 0) is read - the copies "(1)", "(2)" share its voyage_no. Only among
	// records of the same version does a populated matrix win over an empty one
	// before falling back to the most recent -- MARZ-2605 has both an older
	// populated record and a newer empty one, and blindly taking the latest would
	// show a blank BSA while real numbers sat one row away.
	// The jsonb_typeof guards keep one malformed estimation from breaking every
	// Agent Forecast load: the matrix is app-written so every cell is currently a
	// JSON number or null, but a non-numeric string would otherwise abort the cast.
	public static final String GET_PREVOYAGE_BSA_BY_POL = "WITH latest AS ( \r\n"
			+ "    SELECT DISTINCT ON (h.voyage_no) h.voyage_no, h.worksheet_matrix \r\n"
			+ "    FROM voyage_estimation_hdr h \r\n"
			+ "    WHERE h.voyage_no IN (:voyageList) \r\n"
			+ "      AND h.worksheet_matrix IS NOT NULL \r\n"
			+ "      AND h.vessel_code = split_part(h.voyage_no, '-', 1) \r\n"
			+ "    ORDER BY h.voyage_no, \r\n"
			+ "             h.is_final DESC, h.version_no ASC, \r\n"
			+ "             COALESCE((SELECT SUM(CASE WHEN jsonb_typeof(c.value->'teus') = 'number' \r\n"
			+ "                                       THEN (c.value->>'teus')::numeric ELSE 0 END) \r\n"
			+ "                       FROM jsonb_array_elements(h.worksheet_matrix) r \r\n"
			+ "                       CROSS JOIN LATERAL jsonb_each(r->'cells') c),0) DESC, \r\n"
			+ "             h.created_date DESC NULLS LAST, h.voyage_est_id DESC \r\n"
			+ ") \r\n"
			// Pre-Voyage Estimation is keyed by TERMINAL (NSICT, SARGT, DJDCT, IMICT...)
			// while salesforecast_report and performance_tracker are keyed by PORT ISO
			// (INNSA, SAJED, DJJIB, INMUN...). get_port_iso() bridges the two and returns
			// NULL for a code that is already a port ISO, hence the COALESCE. The mapping
			// is many-to-one -- SARGT and SASCT both resolve to SAJED -- so the grouping
			// happens on the mapped code and those terminals are summed together.
			+ "SELECT l.voyage_no, \r\n"
			+ "       COALESCE(get_port_iso(r->>'polCode'), r->>'polCode') AS pol, \r\n"
			+ "       SUM(CASE WHEN jsonb_typeof(c.value->'teus') = 'number' \r\n"
			+ "                THEN (c.value->>'teus')::numeric ELSE 0 END) AS bsa_teu, \r\n"
			+ "       SUM(CASE WHEN jsonb_typeof(c.value->'ton') = 'number' \r\n"
			+ "                THEN (c.value->>'ton')::numeric  ELSE 0 END) AS bsa_ton \r\n"
			+ "FROM latest l \r\n"
			+ "CROSS JOIN LATERAL jsonb_array_elements(l.worksheet_matrix) r \r\n"
			+ "CROSS JOIN LATERAL jsonb_each(r->'cells') c \r\n"
			+ "GROUP BY l.voyage_no, COALESCE(get_port_iso(r->>'polCode'), r->>'polCode') \r\n"
			+ "HAVING SUM(CASE WHEN jsonb_typeof(c.value->'teus') = 'number' \r\n"
			+ "                THEN (c.value->>'teus')::numeric ELSE 0 END) > 0";

	// Agent Forecast edits BTL at (voyage, POL) group level, so the value is written
	// to every POD row of that group. Without this the group would go back to the
	// '0 | 316' split described above.
	public static final String UPDATE_PTR_BTL_BY_VOYAGE_POL = "UPDATE performance_tracker SET \r\n"
			+ "    btlteu = CAST(? AS INTEGER), \r\n" + "    btltonnage = CAST(? AS NUMERIC), \r\n"
			+ "    modifieddate = NOW() \r\n" + "WHERE voyageno = ? AND TRIM(pol) = ?";

	// Guard for the forecast-row delete: a tracker row carrying BSA or BTL holds data
	// that the Agent Forecast screen never owned, so it is emptied rather than dropped.
	public static final String COUNT_PTR_WITH_BSA_OR_BTL = "SELECT COUNT(*) FROM performance_tracker \r\n"
			+ "WHERE voyageno = ? \r\n" + "AND COALESCE(pol,'') = COALESCE(?, '') \r\n"
			+ "AND COALESCE(destination,'') = COALESCE(?, '') and coalesce(fpod, '') = coalesce(?,'') \r\n"
			+ "AND (COALESCE(TRIM(bsa),'') NOT IN ('','0') \r\n"
			+ "  OR COALESCE(btlteu,0) <> 0 OR COALESCE(btltonnage,0) <> 0)";

	// Forecast rows still behind a tracker key (voyage, POL, POD, FPOD). POL / POD are compared the way
	// the tracker key is built: the part after '-' when the stored code carries a prefix.
	public static final String COUNT_FORECAST_BY_TRACKER_KEYS = "SELECT COUNT(*) FROM salesforecast_report \r\n"
			+ "WHERE TRIM(vsl_voy) = ? \r\n"
			+ "AND TRIM(CASE WHEN position('-' in pol) > 0 THEN split_part(pol, '-', 2) ELSE pol END) = ? \r\n"
			+ "AND TRIM(CASE WHEN position('-' in pod) > 0 THEN split_part(pod, '-', 2) ELSE pod END) = ? \r\n"
			+ "AND COALESCE(TRIM(fpod), '') = ?";

	public static final String FIND_PTR_IDS_BY_KEYS = "SELECT tracker_id FROM performance_tracker \r\n"
			+ "WHERE voyageno = ? \r\n" + "AND COALESCE(pol,'') = COALESCE(?, '') \r\n"
			+ "AND COALESCE(destination,'') = COALESCE(?, '') and coalesce(fpod, '') = coalesce(?,'') \r\n"
			+ "ORDER BY tracker_id";

	// 1 when the (already cleared) tracker row can be dropped without losing anything: it has no remarks or
	// cell notes of its own, and another row of the same (voyage, POL) group carries the same BSA, tonnage
	// and BTL -- the group values the Performance Tracker and Agent Forecast screens read for that POL.
	public static final String COUNT_PTR_REMOVABLE_ZERO_ROW = "SELECT COUNT(*) FROM performance_tracker r \r\n"
			+ "WHERE r.tracker_id = ? \r\n"
			+ "AND COALESCE(r.projection_20ft,0) = 0 AND COALESCE(r.projection_40ft,0) = 0 \r\n"
			+ "AND COALESCE(r.projection_20rf,0) = 0 AND COALESCE(r.projection_40rf,0) = 0 \r\n"
			+ "AND COALESCE(TRIM(r.sales_remarks),'') = '' \r\n"
			+ "AND COALESCE(TRIM(r.principleremarks),'') = '' \r\n"
			+ "AND COALESCE(TRIM(r.frontlineremarks),'') = '' \r\n"
			+ "AND (r.cell_notes IS NULL OR r.cell_notes::text IN ('{}', '[]', 'null')) \r\n"
			+ "AND EXISTS (SELECT 1 FROM performance_tracker s \r\n"
			+ "    WHERE s.tracker_id <> r.tracker_id \r\n"
			+ "    AND s.voyageno = r.voyageno AND TRIM(s.pol) = TRIM(r.pol) \r\n"
			+ "    AND (CASE WHEN COALESCE(TRIM(s.bsa),'') IN ('','0') THEN '' ELSE TRIM(s.bsa) END) \r\n"
			+ "      = (CASE WHEN COALESCE(TRIM(r.bsa),'') IN ('','0') THEN '' ELSE TRIM(r.bsa) END) \r\n"
			+ "    AND COALESCE(s.tonnage,0) = COALESCE(r.tonnage,0) \r\n"
			+ "    AND COALESCE(s.btlteu,0) = COALESCE(r.btlteu,0) \r\n"
			+ "    AND COALESCE(s.btltonnage,0) = COALESCE(r.btltonnage,0))";

	public static final String DELETE_PTR_BY_ID = "DELETE FROM performance_tracker WHERE tracker_id = ?";

	public static final String CLEAR_PTR_PROJECTION_BY_KEYS = "UPDATE performance_tracker SET \r\n"
			+ "    projection_20ft = 0, projection_40ft = 0, projection_20rf = 0, projection_40rf = 0, \r\n"
			+ "    projection_teus = 0, projectiontonnage = 0, modifieddate = NOW() \r\n" + "WHERE voyageno = ? \r\n"
			+ "AND COALESCE(pol,'') = COALESCE(?, '') \r\n"
			+ "AND COALESCE(destination,'') = COALESCE(?, '')"
			+ "AND coalesce(fpod, '') = coalesce(?,'')";

	// One ETA per voyage + POL: the first call in the rotation (vessel voyage schedule when the rotation has none),
	// otherwise the latest ETA already stored, so a port taken out of the rotation never loses its ETA.
	public static final String SYNC_PTR_ETA_BY_VOYAGE = "WITH raw AS ( \r\n"
			+ "  SELECT TRIM(pm.port_iso_code) AS pol, v.eta::timestamp AS eta, 1 AS priority \r\n"
			+ "  FROM voyage_port v JOIN port_master pm ON TRIM(pm.port_code) = TRIM(v.from_port_id) \r\n"
			+ "  WHERE v.voyage_id = ? \r\n" + "  UNION ALL \r\n"
			+ "  SELECT TRIM(pm.port_iso_code), d.eta::timestamp, 2 \r\n" + "  FROM vsl_voyage_schedule h \r\n"
			+ "  JOIN vsl_voyage_schedule_dtl d ON d.vsl_voyage_schedule_id = h.vsl_voyage_schedule_id \r\n"
			+ "  JOIN port_master pm ON TRIM(pm.port_code) = TRIM(d.port_code) \r\n" + "  WHERE h.voyage_id = ? \r\n"
			+ "), sched AS ( \r\n"
			+ "  SELECT DISTINCT ON (pol) pol, eta FROM raw WHERE eta IS NOT NULL ORDER BY pol, priority, eta \r\n"
			+ "), stored AS ( \r\n" + "  SELECT DISTINCT ON (TRIM(pol)) TRIM(pol) AS pol, eta FROM performance_tracker \r\n"
			+ "  WHERE voyageno = ? AND eta IS NOT NULL \r\n"
			+ "  ORDER BY TRIM(pol), modifieddate DESC NULLS LAST, tracker_id DESC \r\n" + "), target AS ( \r\n"
			+ "  SELECT COALESCE(s.pol, t.pol) AS pol, COALESCE(s.eta, t.eta) AS eta \r\n"
			+ "  FROM sched s FULL JOIN stored t ON t.pol = s.pol \r\n" + ") \r\n"
			+ "UPDATE performance_tracker p SET eta = g.eta FROM target g \r\n"
			+ "WHERE p.voyageno = ? AND TRIM(p.pol) = g.pol AND p.eta IS DISTINCT FROM g.eta";

	// Agent Forecast rows take the ETA of their Performance Tracker POL.
	public static final String SYNC_FORECAST_ETA_BY_VOYAGE = "UPDATE salesforecast_report f SET eta = t.eta \r\n"
			+ "FROM (SELECT TRIM(pol) AS pol, MIN(eta) AS eta FROM performance_tracker WHERE voyageno = ? \r\n"
			+ "      GROUP BY TRIM(pol) HAVING COUNT(DISTINCT COALESCE(eta::text, 'blank')) = 1) t \r\n"
			+ "WHERE f.vsl_voy = ? AND TRIM(f.pol) = t.pol AND t.eta IS NOT NULL AND f.eta IS DISTINCT FROM t.eta \r\n"
			+ "AND NOT COALESCE(f.isdelete, false)";

}
