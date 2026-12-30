package com.feedertech.commercial.captainmessage;

public class CaptainMessageBean {
	private String vesselName;
	private String vesselCode;
	private String fromDate;
	private String toDate;
	private String msgType = null;
	private String msgId = null;
	private String voyage = null;
	private String schDateTime;
	private String fromMailId;
	private String toMailId;
	private String msgContent;

	private String eta_port = null;
	private String eta_datetime = null;
	private String max_draft_fwd = null;
	private String max_draft_aft = null;

	//
	private String port = null;
	private String completed_cargo_ops_datetime = null;
	private String fuel_consumed_port_stay = null;
	private String bunker_supplied_hfo = null;
	private String bunker_supplied_mgo = null;
	private String pob_datetime = null;
	private String pob_rob_fo = null;
	private String pobrob_go = null;
	private String unberth_datetime = null;
	private String unberth_rob_fo = null;
	private String unberth_rob_go = null;
	private String bosp_time = null;
	private String bosp_rob = null;
	private String next_port = null;
	private String eta = null;
	private String rfrs_dischrged = null;
	private String rfrs_loaded = null;
	private String ttl_rfrs = null;
	private String undec_cargo_onboard = null;
	private String no_of_tugs_used_unberthing = null;
	private String no_of_tugs_used_workinghrs = null;
	private String stevedore_damage_reportno = null;
	private String no_of_hatch_cover_moves = null;
	private String economical_speed = null;
	private String distance_to_go = null;
	private String departure_draft = null;
	private String dwt_onsailing = null;
	private String ballast_on_board = null;
	private String cargo_weight_onboard = null;
	private String cargo_weight_loaded = null;
	private String as_per_teu = null;
	private String gm = null;
	private String tm = null;
	private String bm = null;
	private String rfrs_arrival = null;
	//
	//
	private String arrived_port = null;
	private String eosp_datetime = null;
	private String distance_covered = null;
	private String steamingtime_in_hrs = null;
	private String fo_rob_in_mt = null;
	private String fo_consumption_in_mt = null;
	private String do_rob_in_mt = null;
	private String do_consumtion_in_mt = null;
	private String fw_rob_in_mt = null;
	private String fw_consumption_in_mt = null;
	private String piolot_boarding_datetime = null;
	private String rob_piolt_boarding_fo = null;
	private String rob_piolt_boarding_do = null;
	private String arriavl_berthdatetime = null;
	private String rob_fwe_berth_fo = null;
	private String rob_fwe_berth_do = null;
	private String arraival_dart_fwd = null;
	private String arraival_dart_aft = null;
	private String average_speed = null;
	private String rpm_slip = null;
	private String slip = null;
	private String wind_direction = null;
	private String wind_force = null;
	private String sea_condition = null;
	//
	// for BUNK
	private String bunker_rewuired_port = null;
	private String bunker_required_date = null;
	private String bunker_type = null;
	private String bunker_quantity_in_mt = null;
	private String ifo_presnt_rob = null;
	private String go_present_rob = null;
	private String last_supply_made_port = null;
	private String last_supply_made_date = null;
	private String rob_fo_after_supply = null;
	private String rob_go_after_supply = null;
	//
	// for NOON
	private String report_date = null;
	private String lattitude = null;
	private String longitutde = null;
	private String hrs_sea_past_last_noon = null;
	private String distance_remaining = null;
	private String etaa_datetime = null;
	private String eta_nextport = null;
	private String cpp_pitch = null;
	private String no_of_aux_engine_first = null;
	private String no_of_aux_engine_hrs_first = null;
	private String no_of_aux_engine_second = null;
	private String no_of_aux_engine_hrs_second = null;
	private String rpm = null;
	private String power_ecr = null;
	private String fuelindex_ecr = null;
	private String scavenge_press_temp = null;
	//
	// for INPRT
	private String moves_completed = null;
	private String moves_balance = null;
	private String gantry_cranes_deployed = null;
	private String etd = null;
	private String rob_in_port = null;
	private String no_of_aux_running = null;
	//
	//
	// for ATSCA
	private String last_port = null;
	private String course = null;
	private String speed = null;
	//
	// for ATSCA
	private String anchorage_port = null;
	private String anch_rob = null;
	private String etb_from_next_port = null;

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgId() {
		return msgId;
	}

	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getSchDateTime() {
		return schDateTime;
	}

	public void setSchDateTime(String schDateTime) {
		this.schDateTime = schDateTime;
	}

	public String getFromMailId() {
		return fromMailId;
	}

	public void setFromMailId(String fromMailId) {
		this.fromMailId = fromMailId;
	}

	public String getToMailId() {
		return toMailId;
	}

	public void setToMailId(String toMailId) {
		this.toMailId = toMailId;
	}

	public String getMsgContent() {
		return msgContent;
	}

	public void setMsgContent(String msgContent) {
		this.msgContent = msgContent;
	}

	public String getEta_port() {
		return eta_port;
	}

	public void setEta_port(String eta_port) {
		this.eta_port = eta_port;
	}

	public String getEta_datetime() {
		return eta_datetime;
	}

	public void setEta_datetime(String eta_datetime) {
		this.eta_datetime = eta_datetime;
	}

	public String getMax_draft_fwd() {
		return max_draft_fwd;
	}

	public void setMax_draft_fwd(String max_draft_fwd) {
		this.max_draft_fwd = max_draft_fwd;
	}

	public String getMax_draft_aft() {
		return max_draft_aft;
	}

	public void setMax_draft_aft(String max_draft_aft) {
		this.max_draft_aft = max_draft_aft;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getCompleted_cargo_ops_datetime() {
		return completed_cargo_ops_datetime;
	}

	public void setCompleted_cargo_ops_datetime(String completed_cargo_ops_datetime) {
		this.completed_cargo_ops_datetime = completed_cargo_ops_datetime;
	}

	public String getFuel_consumed_port_stay() {
		return fuel_consumed_port_stay;
	}

	public void setFuel_consumed_port_stay(String fuel_consumed_port_stay) {
		this.fuel_consumed_port_stay = fuel_consumed_port_stay;
	}

	public String getBunker_supplied_hfo() {
		return bunker_supplied_hfo;
	}

	public void setBunker_supplied_hfo(String bunker_supplied_hfo) {
		this.bunker_supplied_hfo = bunker_supplied_hfo;
	}

	public String getBunker_supplied_mgo() {
		return bunker_supplied_mgo;
	}

	public void setBunker_supplied_mgo(String bunker_supplied_mgo) {
		this.bunker_supplied_mgo = bunker_supplied_mgo;
	}

	public String getPob_datetime() {
		return pob_datetime;
	}

	public void setPob_datetime(String pob_datetime) {
		this.pob_datetime = pob_datetime;
	}

	public String getPob_rob_fo() {
		return pob_rob_fo;
	}

	public void setPob_rob_fo(String pob_rob_fo) {
		this.pob_rob_fo = pob_rob_fo;
	}

	public String getPobrob_go() {
		return pobrob_go;
	}

	public void setPobrob_go(String pobrob_go) {
		this.pobrob_go = pobrob_go;
	}

	public String getUnberth_datetime() {
		return unberth_datetime;
	}

	public void setUnberth_datetime(String unberth_datetime) {
		this.unberth_datetime = unberth_datetime;
	}

	public String getUnberth_rob_fo() {
		return unberth_rob_fo;
	}

	public void setUnberth_rob_fo(String unberth_rob_fo) {
		this.unberth_rob_fo = unberth_rob_fo;
	}

	public String getUnberth_rob_go() {
		return unberth_rob_go;
	}

	public void setUnberth_rob_go(String unberth_rob_go) {
		this.unberth_rob_go = unberth_rob_go;
	}

	public String getBosp_time() {
		return bosp_time;
	}

	public void setBosp_time(String bosp_time) {
		this.bosp_time = bosp_time;
	}

	public String getBosp_rob() {
		return bosp_rob;
	}

	public void setBosp_rob(String bosp_rob) {
		this.bosp_rob = bosp_rob;
	}

	public String getNext_port() {
		return next_port;
	}

	public void setNext_port(String next_port) {
		this.next_port = next_port;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getRfrs_dischrged() {
		return rfrs_dischrged;
	}

	public void setRfrs_dischrged(String rfrs_dischrged) {
		this.rfrs_dischrged = rfrs_dischrged;
	}

	public String getRfrs_loaded() {
		return rfrs_loaded;
	}

	public void setRfrs_loaded(String rfrs_loaded) {
		this.rfrs_loaded = rfrs_loaded;
	}

	public String getTtl_rfrs() {
		return ttl_rfrs;
	}

	public void setTtl_rfrs(String ttl_rfrs) {
		this.ttl_rfrs = ttl_rfrs;
	}

	public String getUndec_cargo_onboard() {
		return undec_cargo_onboard;
	}

	public void setUndec_cargo_onboard(String undec_cargo_onboard) {
		this.undec_cargo_onboard = undec_cargo_onboard;
	}

	public String getNo_of_tugs_used_unberthing() {
		return no_of_tugs_used_unberthing;
	}

	public void setNo_of_tugs_used_unberthing(String no_of_tugs_used_unberthing) {
		this.no_of_tugs_used_unberthing = no_of_tugs_used_unberthing;
	}

	public String getNo_of_tugs_used_workinghrs() {
		return no_of_tugs_used_workinghrs;
	}

	public void setNo_of_tugs_used_workinghrs(String no_of_tugs_used_workinghrs) {
		this.no_of_tugs_used_workinghrs = no_of_tugs_used_workinghrs;
	}

	public String getStevedore_damage_reportno() {
		return stevedore_damage_reportno;
	}

	public void setStevedore_damage_reportno(String stevedore_damage_reportno) {
		this.stevedore_damage_reportno = stevedore_damage_reportno;
	}

	public String getNo_of_hatch_cover_moves() {
		return no_of_hatch_cover_moves;
	}

	public void setNo_of_hatch_cover_moves(String no_of_hatch_cover_moves) {
		this.no_of_hatch_cover_moves = no_of_hatch_cover_moves;
	}

	public String getEconomical_speed() {
		return economical_speed;
	}

	public void setEconomical_speed(String economical_speed) {
		this.economical_speed = economical_speed;
	}

	public String getDistance_to_go() {
		return distance_to_go;
	}

	public void setDistance_to_go(String distance_to_go) {
		this.distance_to_go = distance_to_go;
	}

	public String getDeparture_draft() {
		return departure_draft;
	}

	public void setDeparture_draft(String departure_draft) {
		this.departure_draft = departure_draft;
	}

	public String getDwt_onsailing() {
		return dwt_onsailing;
	}

	public void setDwt_onsailing(String dwt_onsailing) {
		this.dwt_onsailing = dwt_onsailing;
	}

	public String getBallast_on_board() {
		return ballast_on_board;
	}

	public void setBallast_on_board(String ballast_on_board) {
		this.ballast_on_board = ballast_on_board;
	}

	public String getCargo_weight_onboard() {
		return cargo_weight_onboard;
	}

	public void setCargo_weight_onboard(String cargo_weight_onboard) {
		this.cargo_weight_onboard = cargo_weight_onboard;
	}

	public String getCargo_weight_loaded() {
		return cargo_weight_loaded;
	}

	public void setCargo_weight_loaded(String cargo_weight_loaded) {
		this.cargo_weight_loaded = cargo_weight_loaded;
	}

	public String getAs_per_teu() {
		return as_per_teu;
	}

	public void setAs_per_teu(String as_per_teu) {
		this.as_per_teu = as_per_teu;
	}

	public String getGm() {
		return gm;
	}

	public void setGm(String gm) {
		this.gm = gm;
	}

	public String getTm() {
		return tm;
	}

	public void setTm(String tm) {
		this.tm = tm;
	}

	public String getBm() {
		return bm;
	}

	public void setBm(String bm) {
		this.bm = bm;
	}

	public String getRfrs_arrival() {
		return rfrs_arrival;
	}

	public void setRfrs_arrival(String rfrs_arrival) {
		this.rfrs_arrival = rfrs_arrival;
	}

	public String getArrived_port() {
		return arrived_port;
	}

	public void setArrived_port(String arrived_port) {
		this.arrived_port = arrived_port;
	}

	public String getEosp_datetime() {
		return eosp_datetime;
	}

	public void setEosp_datetime(String eosp_datetime) {
		this.eosp_datetime = eosp_datetime;
	}

	public String getDistance_covered() {
		return distance_covered;
	}

	public void setDistance_covered(String distance_covered) {
		this.distance_covered = distance_covered;
	}

	public String getSteamingtime_in_hrs() {
		return steamingtime_in_hrs;
	}

	public void setSteamingtime_in_hrs(String steamingtime_in_hrs) {
		this.steamingtime_in_hrs = steamingtime_in_hrs;
	}

	public String getFo_rob_in_mt() {
		return fo_rob_in_mt;
	}

	public void setFo_rob_in_mt(String fo_rob_in_mt) {
		this.fo_rob_in_mt = fo_rob_in_mt;
	}

	public String getFo_consumption_in_mt() {
		return fo_consumption_in_mt;
	}

	public void setFo_consumption_in_mt(String fo_consumption_in_mt) {
		this.fo_consumption_in_mt = fo_consumption_in_mt;
	}

	public String getDo_rob_in_mt() {
		return do_rob_in_mt;
	}

	public void setDo_rob_in_mt(String do_rob_in_mt) {
		this.do_rob_in_mt = do_rob_in_mt;
	}

	public String getDo_consumtion_in_mt() {
		return do_consumtion_in_mt;
	}

	public void setDo_consumtion_in_mt(String do_consumtion_in_mt) {
		this.do_consumtion_in_mt = do_consumtion_in_mt;
	}

	public String getFw_rob_in_mt() {
		return fw_rob_in_mt;
	}

	public void setFw_rob_in_mt(String fw_rob_in_mt) {
		this.fw_rob_in_mt = fw_rob_in_mt;
	}

	public String getFw_consumption_in_mt() {
		return fw_consumption_in_mt;
	}

	public void setFw_consumption_in_mt(String fw_consumption_in_mt) {
		this.fw_consumption_in_mt = fw_consumption_in_mt;
	}

	public String getPiolot_boarding_datetime() {
		return piolot_boarding_datetime;
	}

	public void setPiolot_boarding_datetime(String piolot_boarding_datetime) {
		this.piolot_boarding_datetime = piolot_boarding_datetime;
	}

	public String getRob_piolt_boarding_fo() {
		return rob_piolt_boarding_fo;
	}

	public void setRob_piolt_boarding_fo(String rob_piolt_boarding_fo) {
		this.rob_piolt_boarding_fo = rob_piolt_boarding_fo;
	}

	public String getRob_piolt_boarding_do() {
		return rob_piolt_boarding_do;
	}

	public void setRob_piolt_boarding_do(String rob_piolt_boarding_do) {
		this.rob_piolt_boarding_do = rob_piolt_boarding_do;
	}

	public String getArriavl_berthdatetime() {
		return arriavl_berthdatetime;
	}

	public void setArriavl_berthdatetime(String arriavl_berthdatetime) {
		this.arriavl_berthdatetime = arriavl_berthdatetime;
	}

	public String getRob_fwe_berth_fo() {
		return rob_fwe_berth_fo;
	}

	public void setRob_fwe_berth_fo(String rob_fwe_berth_fo) {
		this.rob_fwe_berth_fo = rob_fwe_berth_fo;
	}

	public String getRob_fwe_berth_do() {
		return rob_fwe_berth_do;
	}

	public void setRob_fwe_berth_do(String rob_fwe_berth_do) {
		this.rob_fwe_berth_do = rob_fwe_berth_do;
	}

	public String getArraival_dart_fwd() {
		return arraival_dart_fwd;
	}

	public void setArraival_dart_fwd(String arraival_dart_fwd) {
		this.arraival_dart_fwd = arraival_dart_fwd;
	}

	public String getArraival_dart_aft() {
		return arraival_dart_aft;
	}

	public void setArraival_dart_aft(String arraival_dart_aft) {
		this.arraival_dart_aft = arraival_dart_aft;
	}

	public String getAverage_speed() {
		return average_speed;
	}

	public void setAverage_speed(String average_speed) {
		this.average_speed = average_speed;
	}

	public String getRpm_slip() {
		return rpm_slip;
	}

	public void setRpm_slip(String rpm_slip) {
		this.rpm_slip = rpm_slip;
	}

	public String getSlip() {
		return slip;
	}

	public void setSlip(String slip) {
		this.slip = slip;
	}

	public String getWind_direction() {
		return wind_direction;
	}

	public void setWind_direction(String wind_direction) {
		this.wind_direction = wind_direction;
	}

	public String getWind_force() {
		return wind_force;
	}

	public void setWind_force(String wind_force) {
		this.wind_force = wind_force;
	}

	public String getSea_condition() {
		return sea_condition;
	}

	public void setSea_condition(String sea_condition) {
		this.sea_condition = sea_condition;
	}

	public String getBunker_rewuired_port() {
		return bunker_rewuired_port;
	}

	public void setBunker_rewuired_port(String bunker_rewuired_port) {
		this.bunker_rewuired_port = bunker_rewuired_port;
	}

	public String getBunker_required_date() {
		return bunker_required_date;
	}

	public void setBunker_required_date(String bunker_required_date) {
		this.bunker_required_date = bunker_required_date;
	}

	public String getBunker_type() {
		return bunker_type;
	}

	public void setBunker_type(String bunker_type) {
		this.bunker_type = bunker_type;
	}

	public String getBunker_quantity_in_mt() {
		return bunker_quantity_in_mt;
	}

	public void setBunker_quantity_in_mt(String bunker_quantity_in_mt) {
		this.bunker_quantity_in_mt = bunker_quantity_in_mt;
	}

	public String getIfo_presnt_rob() {
		return ifo_presnt_rob;
	}

	public void setIfo_presnt_rob(String ifo_presnt_rob) {
		this.ifo_presnt_rob = ifo_presnt_rob;
	}

	public String getGo_present_rob() {
		return go_present_rob;
	}

	public void setGo_present_rob(String go_present_rob) {
		this.go_present_rob = go_present_rob;
	}

	public String getLast_supply_made_port() {
		return last_supply_made_port;
	}

	public void setLast_supply_made_port(String last_supply_made_port) {
		this.last_supply_made_port = last_supply_made_port;
	}

	public String getLast_supply_made_date() {
		return last_supply_made_date;
	}

	public void setLast_supply_made_date(String last_supply_made_date) {
		this.last_supply_made_date = last_supply_made_date;
	}

	public String getRob_fo_after_supply() {
		return rob_fo_after_supply;
	}

	public void setRob_fo_after_supply(String rob_fo_after_supply) {
		this.rob_fo_after_supply = rob_fo_after_supply;
	}

	public String getRob_go_after_supply() {
		return rob_go_after_supply;
	}

	public void setRob_go_after_supply(String rob_go_after_supply) {
		this.rob_go_after_supply = rob_go_after_supply;
	}

	public String getReport_date() {
		return report_date;
	}

	public void setReport_date(String report_date) {
		this.report_date = report_date;
	}

	public String getLattitude() {
		return lattitude;
	}

	public void setLattitude(String lattitude) {
		this.lattitude = lattitude;
	}

	public String getLongitutde() {
		return longitutde;
	}

	public void setLongitutde(String longitutde) {
		this.longitutde = longitutde;
	}

	public String getHrs_sea_past_last_noon() {
		return hrs_sea_past_last_noon;
	}

	public void setHrs_sea_past_last_noon(String hrs_sea_past_last_noon) {
		this.hrs_sea_past_last_noon = hrs_sea_past_last_noon;
	}

	public String getDistance_remaining() {
		return distance_remaining;
	}

	public void setDistance_remaining(String distance_remaining) {
		this.distance_remaining = distance_remaining;
	}

	public String getEtaa_datetime() {
		return etaa_datetime;
	}

	public void setEtaa_datetime(String etaa_datetime) {
		this.etaa_datetime = etaa_datetime;
	}

	public String getEta_nextport() {
		return eta_nextport;
	}

	public void setEta_nextport(String eta_nextport) {
		this.eta_nextport = eta_nextport;
	}

	public String getCpp_pitch() {
		return cpp_pitch;
	}

	public void setCpp_pitch(String cpp_pitch) {
		this.cpp_pitch = cpp_pitch;
	}

	public String getNo_of_aux_engine_first() {
		return no_of_aux_engine_first;
	}

	public void setNo_of_aux_engine_first(String no_of_aux_engine_first) {
		this.no_of_aux_engine_first = no_of_aux_engine_first;
	}

	public String getNo_of_aux_engine_hrs_first() {
		return no_of_aux_engine_hrs_first;
	}

	public void setNo_of_aux_engine_hrs_first(String no_of_aux_engine_hrs_first) {
		this.no_of_aux_engine_hrs_first = no_of_aux_engine_hrs_first;
	}

	public String getNo_of_aux_engine_second() {
		return no_of_aux_engine_second;
	}

	public void setNo_of_aux_engine_second(String no_of_aux_engine_second) {
		this.no_of_aux_engine_second = no_of_aux_engine_second;
	}

	public String getNo_of_aux_engine_hrs_second() {
		return no_of_aux_engine_hrs_second;
	}

	public void setNo_of_aux_engine_hrs_second(String no_of_aux_engine_hrs_second) {
		this.no_of_aux_engine_hrs_second = no_of_aux_engine_hrs_second;
	}

	public String getRpm() {
		return rpm;
	}

	public void setRpm(String rpm) {
		this.rpm = rpm;
	}

	public String getPower_ecr() {
		return power_ecr;
	}

	public void setPower_ecr(String power_ecr) {
		this.power_ecr = power_ecr;
	}

	public String getFuelindex_ecr() {
		return fuelindex_ecr;
	}

	public void setFuelindex_ecr(String fuelindex_ecr) {
		this.fuelindex_ecr = fuelindex_ecr;
	}

	public String getScavenge_press_temp() {
		return scavenge_press_temp;
	}

	public void setScavenge_press_temp(String scavenge_press_temp) {
		this.scavenge_press_temp = scavenge_press_temp;
	}

	public String getMoves_completed() {
		return moves_completed;
	}

	public void setMoves_completed(String moves_completed) {
		this.moves_completed = moves_completed;
	}

	public String getMoves_balance() {
		return moves_balance;
	}

	public void setMoves_balance(String moves_balance) {
		this.moves_balance = moves_balance;
	}

	public String getGantry_cranes_deployed() {
		return gantry_cranes_deployed;
	}

	public void setGantry_cranes_deployed(String gantry_cranes_deployed) {
		this.gantry_cranes_deployed = gantry_cranes_deployed;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getRob_in_port() {
		return rob_in_port;
	}

	public void setRob_in_port(String rob_in_port) {
		this.rob_in_port = rob_in_port;
	}

	public String getNo_of_aux_running() {
		return no_of_aux_running;
	}

	public void setNo_of_aux_running(String no_of_aux_running) {
		this.no_of_aux_running = no_of_aux_running;
	}

	public String getLast_port() {
		return last_port;
	}

	public void setLast_port(String last_port) {
		this.last_port = last_port;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getAnchorage_port() {
		return anchorage_port;
	}

	public void setAnchorage_port(String anchorage_port) {
		this.anchorage_port = anchorage_port;
	}

	public String getAnch_rob() {
		return anch_rob;
	}

	public void setAnch_rob(String anch_rob) {
		this.anch_rob = anch_rob;
	}

	public String getEtb_from_next_port() {
		return etb_from_next_port;
	}

	public void setEtb_from_next_port(String etb_from_next_port) {
		this.etb_from_next_port = etb_from_next_port;
	}

}
