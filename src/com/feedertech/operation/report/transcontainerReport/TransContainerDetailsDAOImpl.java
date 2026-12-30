package com.feedertech.operation.report.transcontainerReport;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class TransContainerDetailsDAOImpl implements TransContainerDetailsDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransContainerDetailsDAOImpl.class);
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<CommonUtilityBean> getVessel() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerDetailsQueryUtil.GET_VESSEL);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("vessel_code"));
				bean.setText((String) row.get("vessel_code") + "-" + (String) row.get("vessel_name"));

				lCommonUtilityBean.add(bean);

			}

			CommonUtilityBean bean = new CommonUtilityBean();
			bean.setId("ITT");
			bean.setText("ITT");

			lCommonUtilityBean.add(bean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerDetailsQueryUtil.GET_VOYAGE, new Object[] { vessel });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));

				lCommonUtilityBean.add(bean);

			}
			if (vessel.equals("ITT")) {

				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId("ITT");
				bean.setText("ITT");
				lCommonUtilityBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();			
		boolean agentId = userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (checkNullValue(voyage).equals("ITT")) {
				
				String query=TransContainerDetailsQueryUtil.GET_PORT_MAS +"  order by port_code";
				if(agentId){
					query=TransContainerDetailsQueryUtil.GET_PORT_MAS+" where port_code in ("+portstr+") order by port_code";
				} 
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});

				for (Map row : rows) {
					CommonUtilityBean bean = new CommonUtilityBean();
					bean.setId((String) row.get("port_code"));
					bean.setText((String) row.get("port_code"));

					lCommonUtilityBean.add(bean);

				}
			} else {
				String query=TransContainerDetailsQueryUtil.GET_PORT +"   order by port_sequence";
				if(agentId){
					query=TransContainerDetailsQueryUtil.GET_PORT+" and port_master.port_code in ("+portstr+") order by port_code";
				} 
			 
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { voyage });

				for (Map row : rows) {
					CommonUtilityBean bean = new CommonUtilityBean();
					bean.setId((String) row.get("portdetails"));
					bean.setText((String) row.get("portdetails"));

					lCommonUtilityBean.add(bean);

				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<TransContainerDetailsBean> getData(TransContainerDetailsBean bean) {
		List<TransContainerDetailsBean> list = new ArrayList<TransContainerDetailsBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();			
			boolean agentId = userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 
			 
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND BOOKING_REQUEST_HEADER.VOYAGE_NO like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND BOOKING_REQUEST_HEADER.VOYAGE_NO ='" + voyage + "'";
			}
			if (!checkNullValue(fromdate).equals("")) {
				wherecond = wherecond + " AND to_date(to_char(vdh.vessel_sailed, 'dd/mm/yyyy'), 'dd/mm/yyyy hh24:mi') >= to_date('" + fromdate
						+ "','dd/mm/yyyy')";
			}

			if (!checkNullValue(todate).equals("")) {
				wherecond = wherecond + " AND to_date(to_char(vdh.vessel_sailed, 'dd/mm/yyyy'), 'dd/mm/yyyy hh24:mi') <= to_date('" + todate
						+ "','dd/mm/yyyy')";
			}
			if (!checkNullValue(port).equals("")) {
				if (port.indexOf('-') == -1) {

					wherecond = wherecond + " AND BOOKING_REQUEST_DETAIL.POD ='" + port + "'";
				} else {
					String[] val = port.split("-");
					wherecond = wherecond + " AND BOOKING_REQUEST_DETAIL.POD ='" + val[1] + "'";
				}

			}else if(agentId){
				wherecond = wherecond + " AND BOOKING_REQUEST_DETAIL.POD in ("+portstr+")";
			}

			if (wherecond.isEmpty()) {
				wherecond = " limit 100";
			}

			System.out.println(TransContainerDetailsQueryUtil.GET_LOADING_DATA + wherecond);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerDetailsQueryUtil.GET_LOADING_DATA + wherecond , new Object[] {});

			for (Map row : rows) {

				List<Map<String, Object>> srows = jdbcTemplate.queryForList(TransContainerDetailsQueryUtil.GET_CONTAINER_DATA,
						new Object[] { row.get("assignvoyage"), row.get("polIso"), row.get("podIso"), row.get("fpodIso"), row.get("mlo"),
								String.valueOf(row.get("POLSEQ")).trim() });

				/*System.out.println(TransContainerDetailsQueryUtil.GET_CONTAINER_DATA + "," + row.get("assignvoyage") + "," + row.get("polIso") + ","
						+ row.get("podIso") + "," + row.get("mlo") + "," + String.valueOf(row.get("POLSEQ")).trim());*/

				for (Map<String, Object> sdrow : srows) {
					TransContainerDetailsBean sbean = new TransContainerDetailsBean();
					sbean.setRotation(checkNullValue(String.valueOf(row.get("Rotation"))));
					sbean.setContainerNo(checkNullValue(String.valueOf(sdrow.get("CONTAINER_NO"))));
					sbean.setPod(checkNullValue(String.valueOf(row.get("podIso"))));
					sbean.setPol(checkNullValue(String.valueOf(row.get("polIso"))));
					sbean.setDischargeDT(checkNullValue(String.valueOf(row.get("vessel_sailed"))));
					sbean.setCustomer(checkNullValue(String.valueOf(row.get("mlo_short_name"))));
					sbean.setExvoyage(checkNullValue(String.valueOf(row.get("exvoyage"))));
					sbean.setNoofday(checkNullInteger(String.valueOf(row.get("delay_date"))));
					sbean.setActualVoyage(checkNullValue(String.valueOf(row.get("assignvoyage"))));
					sbean.setSailingdate(checkNullValue(String.valueOf(row.get("SAILING_DT"))));
					list.add(sbean);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	private String checkNullInteger(String value) {

		String t = "0";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public List<TransContainerDetailsBean> getTransTrace(TransContainerDetailsBean bean) {
		List<TransContainerDetailsBean> list = new ArrayList<TransContainerDetailsBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();			
		boolean agentId = userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 
		try {
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String port = bean.getPort();
			String wherecond = "";
			if (!checkNullValue(vessel).equals("")) {
				wherecond = wherecond + " AND BOOKING_REQUEST_HEADER.VOYAGE_NO like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {
				wherecond = wherecond + " AND BOOKING_REQUEST_HEADER.VOYAGE_NO ='" + voyage + "'";
			}
			if (!checkNullValue(fromdate).equals("")) {
				wherecond = wherecond + " AND to_date(to_char(vdh.vessel_sailed, 'dd/mm/yyyy'), 'dd/mm/yyyy hh24:mi') >= to_date('" + fromdate
						+ "','dd/mm/yyyy')";
			}

			if (!checkNullValue(todate).equals("")) {
				wherecond = wherecond + " AND to_date(to_char(vdh.vessel_sailed, 'dd/mm/yyyy'), 'dd/mm/yyyy hh24:mi') <= to_date('" + todate
						+ "','dd/mm/yyyy')";
			}
			if (!checkNullValue(port).equals("")) {
				if (port.indexOf('-') == -1) {

					wherecond = wherecond + " AND BOOKING_REQUEST_DETAIL.POD ='" + port + "'";
				} else {
					String[] val = port.split("-");
					wherecond = wherecond + " AND BOOKING_REQUEST_DETAIL.POD ='" + val[1] + "'";
				}
			}else if(agentId){
				wherecond = wherecond + " AND BOOKING_REQUEST_DETAIL.POD in ("+portstr+")";
			}

			if (wherecond.isEmpty()) {
				wherecond = "  limit 100";
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerDetailsQueryUtil.GET_TRACE_LOADING_DATA + wherecond,
					new Object[] {});

			for (Map row : rows) {

				List<Map<String, Object>> srows = jdbcTemplate.queryForList(TransContainerDetailsQueryUtil.GET_CONTAINER_DATA,
						new Object[] { row.get("assignvoyage"), row.get("polIso"), row.get("podIso"), row.get("fpodIso"), row.get("mlo"),
								String.valueOf(row.get("POLSEQ")).trim() });
				for (Map<String, Object> sdrow : srows) {
					TransContainerDetailsBean sbean = new TransContainerDetailsBean();
					sbean.setRotation(checkNullValue(String.valueOf(row.get("Rotation"))));
					sbean.setContainerNo(checkNullValue(String.valueOf(sdrow.get("CONTAINER_NO"))));
					sbean.setPod(checkNullValue(String.valueOf(row.get("podIso"))));
					sbean.setPol(checkNullValue(String.valueOf(row.get("polIso"))));
					sbean.setDischargeDT(checkNullValue(String.valueOf(row.get("vessel_sailed"))));
					sbean.setCustomer(checkNullValue(String.valueOf(row.get("mlo_short_name"))));
					sbean.setExvoyage(checkNullValue(String.valueOf(row.get("exvoyage"))));
					sbean.setNoofday(checkNullInteger(String.valueOf(row.get("delay_date"))));
					sbean.setActualVoyage(checkNullValue(String.valueOf(row.get("assignvoyage"))));
					sbean.setSailingdate(checkNullValue(String.valueOf(row.get("SAILING_DT"))));
					list.add(sbean);
				}
			}
			
			try {
				auditLogDao.auditLogForInsertList("", "F0074", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public List<TransVolumeReportBean> getTransVolumeReport(TransContainerDetailsBean bean){
		List<TransVolumeReportBean> lTransVolumeReportBean = new ArrayList<TransVolumeReportBean>();
		try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		String vessel = bean.getVessel();
		String voyage = bean.getVoyage();
		String fromdate = bean.getFromdate();
		String todate = bean.getTodate();
		String port = bean.getPort();
		String customer = bean.getCustomer();
		String exvessel = bean.getExvessel();
		String exvoyage = bean.getExvoyage();
		String portIso = bean.getPortIso();
		String wherecond = "";
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(isagent){
			 wherecond= wherecond+ " and VW_TS_VOLUMN_REPORT.pol in ("+portstr+")";
		 }  
		 
		 
		if (!checkNullValue(customer).isEmpty()) {
				wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.CUSTOMER = '" + customer + "'";
		}
		if (!checkNullValue(vessel).isEmpty()) {
			wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.VESSEL = '" + vessel + "'";
		}
		if (!checkNullValue(voyage).isEmpty()) {
			wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.VOYAGE ='" + voyage + "'";
		}		
		if (!checkNullValue(exvessel).isEmpty()) {
			wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.exvoyage like '" + exvessel + "%'";
		}
		if (!checkNullValue(exvoyage).isEmpty()) {
			wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.exvoyage ='" + exvoyage + "'";
		}		
		
		
		if (!checkNullValue(fromdate).isEmpty()) {
			wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.SAILING_DT >= to_date('" + fromdate
					+ "','dd/mm/yyyy')";
		}

		if (!checkNullValue(todate).isEmpty()) {
			wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.SAILING_DT <= to_date('" + todate
					+ "','dd/mm/yyyy')";
		}
		if (!checkNullValue(port).isEmpty()) {
			if (port.indexOf('-') == -1) {

				wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.POl ='" + port + "'";
			} else {
				String[] val = port.split("-");
				wherecond = wherecond + " AND VW_TS_VOLUMN_REPORT.POl ='" + val[1] + "'";
			}

		}
		
		if (!checkNullValue(portIso).isEmpty()) {
			if (portIso.indexOf('-') == -1) {

				wherecond = wherecond + " AND get_port_iso(VW_TS_VOLUMN_REPORT.POl) ='" + portIso + "'";
			} else {
				String[] val = portIso.split("-");
				wherecond = wherecond + " AND get_port_iso(VW_TS_VOLUMN_REPORT.POl) ='" + val[1] + "'";
			}

		}
		wherecond = wherecond + " order by vessel,voyage,sailing_dt";
		
		lTransVolumeReportBean = jdbcTemplate.query(TransContainerDetailsQueryUtil.GET_TRANS_VOLUMN_REPORT +wherecond,
				new BeanPropertyRowMapper<TransVolumeReportBean>(TransVolumeReportBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return lTransVolumeReportBean;
	}
 
}
