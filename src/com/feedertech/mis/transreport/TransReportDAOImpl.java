package com.feedertech.mis.transreport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class TransReportDAOImpl implements TransReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransReportDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Override
	public List<TransReportBean> getReport(TransReportBean bean) {
		List<TransReportBean> list = new ArrayList<TransReportBean>();
		try {
			String pot = bean.getPot();
			String originport = bean.getOrginport();
			String customer = bean.getMlo();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String service = bean.getService();
			String wherecondition = "";

			if (!convertNullString(pot).isEmpty()) {
				wherecondition = wherecondition + " and loadport='" + pot + "'";
			}
			if (!convertNullString(originport).isEmpty()) {
				wherecondition = wherecondition + " and originport='" + originport + "'";
			}

			if (!convertNullString(customer).isEmpty()) {
				wherecondition = wherecondition + " and TRANS_DISCHARGE_LOAD.MLO ='" + customer + "'";
			}

			if (!convertNullString(service).isEmpty()) {
				wherecondition = wherecondition + " and sector_id='" + service + "'";
			}

			if (!convertNullString(fromdate).isEmpty()) {
				wherecondition = wherecondition + " and  SAILING_DT >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}
			if (!convertNullString(todate).isEmpty()) {
				wherecondition = wherecondition + " and  SAILING_DT <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			System.out.println(TransReportQueryUtil.GET_REPORT_DATA + " " + wherecondition + " order by voyage_no,originport,loadport ");
			list = jdbcTemplate.query(TransReportQueryUtil.GET_REPORT_DATA + " " + wherecondition + " GROUP BY sailing_dt,rotation_no,payer_id,sub_slot,STACK_USAGE,load_vessel,trans_discharge_load.created_dt,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,trans_discharge_load.POT1,trans_discharge_load.POT2,trans_discharge_load.POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER, CURR_ROTATION, CURR_VOYAGE,VOYPORT.ETA,PORT_CODE_DIS) a ",
					new BeanPropertyRowMapper<TransReportBean>(TransReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<Map<String, Object>> generateExcel(TransReportBean bean) {
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try {
			String pot = bean.getPot();
			String originport = bean.getOrginport();
			String customer = bean.getMlo();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String service = bean.getService();
			String disRotation = bean.getDisRotation();
			String loadRotation = bean.getLoadRotation();
			String disVessel = bean.getDisVessel();
			String disVoyage = bean.getDisVoyage();
			String loadVessel = bean.getLoadVessel();
			String loadVoyage = bean.getLoadVoyage();
			String wherecondition = "";

			if (!convertNullString(pot).isEmpty()) {
				wherecondition = wherecondition + " and loadport='" + pot + "'";
			}
			if (!convertNullString(originport).isEmpty()) {
				wherecondition = wherecondition + " and ORIGIN_PORT='" + originport + "'";
			}

			if (!convertNullString(customer).isEmpty()) {
				wherecondition = wherecondition + " and trans_discharge_load.mlo ='" + customer + "'";
			}

			if (!convertNullString(service).isEmpty()) {
				wherecondition = wherecondition + " and sector_id='" + service + "'";
			}

			if (!convertNullString(fromdate).isEmpty()) {
				wherecondition = wherecondition + " and  (to_date(to_char(SAILING_DT,'dd-mm-yyyy'),'dd-mm-yyyy')  >= " + "to_date('" + fromdate + "','dd-mm-yyyy') or to_date(to_char( to_date(exp_arrive_date,'dd-mon-yyyy'),'dd-mm-yyyy'),'dd-mm-yyyy')   >= " + "to_date('" + fromdate + "','dd-mm-yyyy') ) ";
			}
			if (!convertNullString(todate).isEmpty()) {
				wherecondition = wherecondition + " and  (to_date(to_char(SAILING_DT,'dd-mm-yyyy'),'dd-mm-yyyy')  <= " + "to_date('" + todate + "','dd-mm-yyyy') or to_date(to_char( to_date(exp_arrive_date,'dd-mon-yyyy'),'dd-mm-yyyy'),'dd-mm-yyyy')   <= " + "to_date('" + todate + "','dd-mm-yyyy') )";
			}
			if (!convertNullString(disRotation).isEmpty()) {
				wherecondition = wherecondition + " and rotation_number='" + disRotation + "'";
			}
			 
			if (!convertNullString(loadRotation).isEmpty()) {
				wherecondition = wherecondition + " and (rotation_no='" + loadRotation + "' or load_rotation= '" + loadRotation + "')";
			}
			if (!convertNullString(disVoyage).isEmpty()) {
				wherecondition = wherecondition + " and AGENT_VOYAGE_NUMBER='" + disVoyage + "'";
			}
			 
			if (!convertNullString(loadVoyage).isEmpty()) {
				wherecondition = wherecondition + " and  CURR_VOYAGE='" + loadVoyage + "'";
			}
			
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransReportQueryUtil.GET_TRANS_REPORT_DATA + " " + wherecondition + " GROUP BY sailing_dt,rotation_no,payer_id,sub_slot,STACK_USAGE,load_vessel,trans_discharge_load.created_dt,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,trans_discharge_load.POT1,trans_discharge_load.POT2,trans_discharge_load.POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER, CURR_ROTATION, CURR_VOYAGE,VOYPORT.ETA,PORT_CODE_DIS) a ");
			list = jdbcTemplate
					.queryForList(TransReportQueryUtil.GET_TRANS_REPORT_DATA + " " + wherecondition + " GROUP BY sailing_dt,rotation_no,payer_id,sub_slot,STACK_USAGE,load_vessel,trans_discharge_load.created_dt,load_rotation,ROTATION_NUMBER,EXP_ARRIVE_DATE,SHIPMENT_TERM, TRANS_DISCHARGE_LOAD.MLO,ORIGIN_PORT,LOAD_PORT,trans_discharge_load.POT1,trans_discharge_load.POT2,trans_discharge_load.POT3,DISTINATION_PORT,LINE_CODE,VESSEL_NAME,AGENT_VOYAGE_NUMBER, CURR_ROTATION, CURR_VOYAGE,VOYPORT.ETA,PORT_CODE_DIS) a ");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}
	@Override
	public List<Map<String, Object>> pendingAssignCOntainer(TransReportBean bean) {
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try { 
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			 
			String wherecondition = "";
 
			if (!convertNullString(fromdate).isEmpty()) {
				wherecondition = wherecondition + " and  to_date(to_char(invoice_dt,'dd-mm-yyyy'),'dd-mm-yyyy')  >= " + "to_date('" + fromdate + "','dd-mm-yyyy')  ";
			}
			if (!convertNullString(todate).isEmpty()) {
				wherecondition = wherecondition + " and  to_date(to_char(invoice_dt,'dd-mm-yyyy'),'dd-mm-yyyy')  <= " + "to_date('" + todate + "','dd-mm-yyyy') ";
			}
		 
			
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransReportQueryUtil.PENDING_CONTAINER_TO_ASSIGN);
			list = jdbcTemplate
					.queryForList(TransReportQueryUtil.PENDING_CONTAINER_TO_ASSIGN +wherecondition +"order by invoice_no");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}
	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			return "";
		}
		return value;
	}

	@Override
	public List<Map<String, Object>> pendingAssign(TransReportBean bean) {

		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try {
			String pot = bean.getPot();
			String originport = bean.getOrginport();
			String customer = bean.getMlo();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String service = bean.getService();
			String disRotation = bean.getDisRotation();
			String loadRotation = bean.getLoadRotation();
			String disVessel = bean.getDisVessel();
			String disVoyage = bean.getDisVoyage();
			String loadVessel = bean.getLoadVessel();
			String loadVoyage = bean.getLoadVoyage();
			String wherecondition = "";

		  
			if (!convertNullString(fromdate).isEmpty()) {
				wherecondition = wherecondition + " and  to_date(to_char(invoice_dt,'dd-mm-yyyy'),'dd-mm-yyyy')  >= " + "to_date('" + fromdate + "','dd-mm-yyyy')  ";
			}
			if (!convertNullString(todate).isEmpty()) {
				wherecondition = wherecondition + " and  to_date(to_char(invoice_dt,'dd-mm-yyyy'),'dd-mm-yyyy')  <= " + "to_date('" + todate + "','dd-mm-yyyy') ";
			}
			 
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransReportQueryUtil.PENDING_ASSIGN);
			list = jdbcTemplate
					.queryForList(TransReportQueryUtil.PENDING_ASSIGN +wherecondition);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	
	}
	
	@Override
	public List<Map<String, Object>> pendingAssignAll(TransReportBean bean) {

		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try {
			String pot = bean.getPot();
			String originport = bean.getOrginport();
			String customer = bean.getMlo();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String service = bean.getService();
			String disRotation = bean.getDisRotation();
			String loadRotation = bean.getLoadRotation();
			String disVessel = bean.getDisVessel();
			String disVoyage = bean.getDisVoyage();
			String loadVessel = bean.getLoadVessel();
			String loadVoyage = bean.getLoadVoyage();
			String wherecondition = "";

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			list = jdbcTemplate
					.queryForList(TransReportQueryUtil.PENDING_ASSIGN_ALL,new Object[]{companyCode,companyCode,fromdate,fromdate,todate});

		} catch (Exception e) { 
			e.printStackTrace();

		}

		return list;
	
	}
}