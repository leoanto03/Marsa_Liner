package com.feedertech.commercial.captainmessage;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;

@Repository
public class CaptainMessageDAOImpl implements CaptainMessageDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CaptainMessageDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<CaptainMessageBean> getCaptainMessageList(CaptainMessageBean captainMessageBean) throws CustomException {
		List<CaptainMessageBean> captainMessageBeanList = new ArrayList<CaptainMessageBean>();

		try {
			System.out.println(captainMessageBean.getMsgType());
			System.out.println(captainMessageBean.getVesselName());
			System.out.println(captainMessageBean.getVesselCode());
			System.out.println(captainMessageBean.getFromDate());
			System.out.println(captainMessageBean.getToDate());

			StringBuffer strBuffer = new StringBuffer("");
			String append = "";
			String loadingid = "";
			String vesselSearchCon = "%";
			String msgSearchCon = "%";
			String whereCondition = "";
			String vesselName = captainMessageBean.getVesselCode();
			String fromDate = captainMessageBean.getFromDate();
			String toDate = captainMessageBean.getToDate();

			if (vesselName == null || vesselName.isEmpty()) {
				vesselSearchCon = "%";
			} else {
				vesselSearchCon = "%" + vesselName + "%";
			}
			/*
			 * if(commercial.getMsgType().equalsIgnoreCase("All")) {
			 * msgSearchCon="%"; } else {
			 * msgSearchCon=commercial.getMsgType()+"%"; }
			 */
			if (fromDate != null && !fromDate.isEmpty() && toDate != null && !toDate.isEmpty()) {
				whereCondition = " and to_date(SCH_DATETIME,'dd-mm-yy') between to_date('" + fromDate + "','dd-mm-yy') and to_date('" + toDate + "','dd-mm-yy')";
			} else if (fromDate != null && !fromDate.isEmpty()) {
				whereCondition = " and to_date(SCH_DATETIME,'dd-mm-yy')=to_date('" + fromDate + "','dd-mm-yy')";
			} else if (toDate != null && !toDate.isEmpty()) {
				whereCondition = " and to_date(SCH_DATETIME,'dd-mm-yy')=to_date('" + toDate + "','dd-mm-yy')";
			} else {
				whereCondition = "";
			}

			if (captainMessageBean.getMsgType().equalsIgnoreCase("All")) {
				msgSearchCon = "%";
				String query = "SELECT ID as msgId,to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') as schDateTime ,FROM_MAILID as fromMailId,TO_MAILID as toMailId,MSG_CONTENT as msgContent FROM CM_MAIL_SUBJECT where msg_content like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));

			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("ETA")) {
				msgSearchCon = "%";
				String query = "select ID as msgId,to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') as schDateTime,FROM_MAILID as fromMailId,TO_MAILID as toMailId,VESSEL as vesselName,VOYAGE as voyage,ETA_PORT as eta_port,ETA_DATETIME as eta_datetime,MAX_DRAFT_FWD as max_draft_fwd,MAX_DRAFT_AFT as max_draft_aft,MSG_CONTENT as msgContent from CM_ETA_MESSAGE where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));

			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("DEP")) {
				msgSearchCon = "%";
				String query = "select ID as msgId, to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime, FROM_MAILID fromMailId, TO_MAILID toMailId,VESSEL vesselName, VOYAGE, PORT , COMPLETED_CARGO_OPS_DATETIME ,FUEL_CONSUMED_PORT_STAY, BUNKER_SUPPLIED_HFO," + " BUNKER_SUPPLIED_MGO , POB_DATETIME pod_datetime, POB_ROB_FO,POB_ROB_GO ,UNBERTH_DATETIME,UNBERTHED_ROB_FO,UNBERTHED_ROB_GO, BOSP_TIME ,BOSP_ROB , NEXT_PORT , ETA ," + " DISTANCE_TO_GO, DEPARTURE_DRAFT,DWT_ON_SAILING,BALLAST_ON_BOARD ,CARGO_WEIGHT_ONBOARD , CARGO_WEIGHT_LOADED ,AVE_PER_TEU,GM,BM,TM, RFRS_ARRVL ,"
						+ " RFRS_DISCHARED,RFRS_LOADED,TTL_RFRS,UNDEC_CARGO_ONBOARD_CALCULATED,NO_OF_TUGS_USED_UNBERTHING,NO_OF_TUGS_USED_WORKINGHRS,STEVEDORE_DAMAGE_REPORTNO ," + " NO_OF_HATCH_COVER_MOVES,ECONOMICAL_SPEED, MSG_CONTENT from CM_DEPARTURE_REPORT where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));

			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("EOSP")) {
				msgSearchCon = "%";
				String query = "select  ID msgId,to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime, FROM_MAILID fromMailId,TO_MAILID toMailId,VESSEL vesselName,VOYAGE,ARRIVED_PORT,EOSP_DATETIME,DISTANCE_COVERED,STEAMING_TIME_IN_HRS, " + " FO_ROB_IN_MT,FO_CONSUMPTION_IN_MT,DO_ROB_IN_MT,DO_CONSUMPTION_IN_MT,FW_ROB_IN_MT,FW_CONSUMPTION_IN_MT, PILOT_BOARDING_DATETIME,ROB_PILOT_BOARDING_FO, " + " ROB_PILOT_BOARDING_DO,ARRIVAL_BERTH_DATE_TIME, ROB_FWE_BERTH_FO,ROB_FWE_BERTH_DO,ARIVAL_DARFT_FWD arraival_dart_fwd,ARIVAL_DARFT_AFT arraival_dart_aft,AVERAGE_SPEED,RPM_SLIP,SLIP , "
						+ " WIND_DIRECTION,WIND_FORCE, SEA_CONDITION,MSG_CONTENT from  CM_EOSP where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));

			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("BUNK")) {
				msgSearchCon = "%";
				String query = " select  ID msgId,to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime,FROM_MAILID fromMailId,TO_MAILID toMailId,VESSEL vesselName,VOYAGE ,BUNKER_REQUIRED_PORT bunker_rewuired_port," + "BUNKER_REQUIRED_DATE bunker_required_date,BUNKER_TYPE bunker_type,BUNKER_QUANTITY_IN_MT bunker_quantity_in_mt, " + " IFO_PRESENT_ROB ifo_presnt_rob,GO_PRESENT_ROB go_present_rob,LAST_SUPPLY_MADE_PORT last_supply_made_date,LAST_SUPPLY_MADE_DATE last_supply_made_date,ROB_FO_AFTER_SUPPLY rob_fo_after_supply,ROB_GO_AFTER_SUPPLY tob_go_after_supply,MSG_CONTENT from CM_BUNKER_REQUISITION " + " where VESSEL like '"
						+ vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));
			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("NOON")) {
				msgSearchCon = "%";
				String query = " select ID msgId ,to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime,FROM_MAILID fromMailId,TO_MAILID toMailId,VESSEL vesselName,VOYAGE ,REPORT_DATE report_date," + "LATITUDE,LONGITUDE ,HRS_SEA_PASS_LAST_NOON Hrs_sea_past_last_noon,AVERAGE_SPEED average_speed, " + " DISTANCE_COVERED distance_covered,DISTANCE_REMAINING distance_remaining,FO_ROB_IN_MT fo_rob_in_mt,FO_CONSUMPTION_IN_MT fo_consumption_in_mt,WIND_DIRECTION wind_direction,SEA_CONDTION sea_condition,ETA_DATETIME eta_datetime,ETA_NEXT_PORT eta_nextport, "
						+ " FW_ROB_IN_MT fw_rob_in_mt,FW_CONSUMPTION_IN_MT fw_consumption_in_mt,DO_ROB_IN_MT do_rob_in_mt, DO_CONSUMPTION_IN_MT do_consumtion_in_mt,SCAVENGE_PRESS_TEMP scavenge_press_temp,FUEL_INDEX_ECR Fuelindex_ecr,POWER_ECR Power_ecr, " + " CPP_PITCH cpp_pitch,SLIP,NO_OF_AUX_ENGINE_FIRST no_of_aux_engine_first,NO_OF_AUX_ENGINE_HRS_FIRST no_of_aux_engine_hrs_first ,NO_OF_AUX_ENGINE_SECOND no_of_aux_engine_second,NO_OF_AUX_ENGINE_HRS_SECOND no_of_aux_engine_hrs_second,RPM Rpm,MSG_CONTENT " + "  from CM_NOON_REPORT where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition
						+ " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));
			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("INPRT")) {
				msgSearchCon = "%";
				String query = " select  ID msgId, to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime,  FROM_MAILID fromMailId, TO_MAILID toMailId, VESSEL vesselName, VOYAGE, PORT, MOVES_COMPLETED moves_completed, MOVES_BALANCE, " + "GANTRY_CRANES_DEPLOYED, ROB_IN_PORT, NO_OF_AUX_RUNNING,ETD , MSG_CONTENT from CM_IN_PORT_MESSAGE where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));
			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("ATSCA")) {
				msgSearchCon = "%";
				String query = " select ID msgId,to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime,FROM_MAILID fromMailId,TO_MAILID toMailId,VESSEL vesselName,VOYAGE,LAST_PORT,NEXT_PORT last_port,LATITUDE,LONGITUDE," + "COURSE,SPEED ,DISTANCE_COVERED distance_covered,DISTANCE_REMAINING distance_remaining," + "ETA_NEXT_PORT eta_nextport,MSG_CONTENT msgContent from CM_ATSEA where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));
				System.out.println("Query=" + query);

			} else if (captainMessageBean.getMsgType().equalsIgnoreCase("ANCH")) {
				msgSearchCon = "%";
				String query = "select  ID msgId, to_char(SCH_DATETIME,'dd/mm/yyyy HH24:MI:SS') schDateTime,FROM_MAILID fromMailId,TO_MAILID toMailId,VESSEL vesselName,VOYAGE,ANCHORAGE_PORT anchorage_port,LATITUDE,LONGITUDE," + "ANCH_ROB anch_rob,NO_OF_AUX_RUNNING no_of_aux_running,ETB_FROM_PORT etb_from_next_port,MSG_CONTENT from CM_ANCHORAGE where VESSEL like '" + vesselSearchCon + "' and msg_content like '" + msgSearchCon + "' " + whereCondition + " order by SCH_DATETIME desc";
				System.out.println("Query=" + query);
				captainMessageBeanList = jdbcTemplate.query(query, new BeanPropertyRowMapper<CaptainMessageBean>(CaptainMessageBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in disbursement account list page", e);
			throw new CustomException("Error in TdsTaxDAOImpl in list");
		}
		return captainMessageBeanList;
	}

}