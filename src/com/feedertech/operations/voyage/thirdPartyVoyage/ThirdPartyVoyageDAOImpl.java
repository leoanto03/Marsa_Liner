package com.feedertech.operations.voyage.thirdPartyVoyage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageQueryUtil;
import com.feedertech.operations.voyage.planVoyage.PriorityAllocation;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageQueryUtil;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;

@Repository
@Transactional
public class ThirdPartyVoyageDAOImpl implements ThirdPartyVoyageDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	//private final static Logger LOGGER = LoggerFactory.getLogger(ThirdPartyVoyageDAOImpl.class);

	@Override
	public List<ThirdPartyVoyageBean> getVoyageList(ThirdPartyVoyageBean thirdPartyVoyageBean, String userId) throws Exception {
		List<ThirdPartyVoyageBean> voyageList = new ArrayList<>();
		String sql = "";
		try {
			sql = ThirdPartyVoyageQueryUtil.GET_VOYAGE_LIST;
			if (thirdPartyVoyageBean.getVesselCode() != null && !thirdPartyVoyageBean.getVesselCode().isEmpty()) {
				sql += "  and v.vessel_id ='" + thirdPartyVoyageBean.getVesselCode() + "' order by v.voyage_id";
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
			for (Map<String, Object> row : rows) {
				if (row.get("voyageId") != null) {
					ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
					ThirdPartyVoyageBean.setText(row.get("voyageId").toString());
					ThirdPartyVoyageBean.setId(row.get("voyageId").toString());
					voyageList.add(ThirdPartyVoyageBean);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public List<ThirdPartyVoyageBean> getThirdPartyVoyageList(ThirdPartyVoyageBean thirdPartyVoyageBean, String formCode, String userId)
			throws Exception {
		List<ThirdPartyVoyageBean> thirdPartyVoyageList = new ArrayList<>();
		String query = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
			query = ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_LIST;
			if (thirdPartyVoyageBean.getVesselCode() != null && !thirdPartyVoyageBean.getVesselCode().isEmpty()) {
				query += " and v.vessel_id='" + thirdPartyVoyageBean.getVesselCode() + "'";
			}
			if (thirdPartyVoyageBean.getVoyageId() != null && !thirdPartyVoyageBean.getVoyageId().isEmpty()) {
				query += " and v.voyage_id='" + thirdPartyVoyageBean.getVoyageId() + "'";
			}
			if (thirdPartyVoyageBean.getActivityCode() != null && !thirdPartyVoyageBean.getActivityCode().isEmpty()) {
				query += " and v.activity_code='" + thirdPartyVoyageBean.getActivityCode() + "'";
			}
			query+=" order by v.created_date desc";
			thirdPartyVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class), formCode,
					userId);
			}
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				query = ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_LIST_SINGAPORE;
				if (thirdPartyVoyageBean.getVesselCode() != null && !thirdPartyVoyageBean.getVesselCode().isEmpty()) {
					query += " and v.vessel_id='" + thirdPartyVoyageBean.getVesselCode() + "'";
				}
				if (thirdPartyVoyageBean.getVoyageId() != null && !thirdPartyVoyageBean.getVoyageId().isEmpty()) {
					query += " and v.voyage_id='" + thirdPartyVoyageBean.getVoyageId() + "'";
				}
				if (thirdPartyVoyageBean.getActivityCode() != null && !thirdPartyVoyageBean.getActivityCode().isEmpty()) {
					query += " and v.activity_code='" + thirdPartyVoyageBean.getActivityCode() + "'";
				}
				query+=" order by v.created_date desc";
				thirdPartyVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class), formCode,
						userId);
			}
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				query = ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_LIST_MY;
				if (thirdPartyVoyageBean.getVesselCode() != null && !thirdPartyVoyageBean.getVesselCode().isEmpty()) {
					query += " and v.vessel_id='" + thirdPartyVoyageBean.getVesselCode() + "'";
				}
				if (thirdPartyVoyageBean.getVoyageId() != null && !thirdPartyVoyageBean.getVoyageId().isEmpty()) {
					query += " and v.voyage_id='" + thirdPartyVoyageBean.getVoyageId() + "'";
				}
				if (thirdPartyVoyageBean.getActivityCode() != null && !thirdPartyVoyageBean.getActivityCode().isEmpty()) {
					query += " and v.activity_code='" + thirdPartyVoyageBean.getActivityCode() + "'";
				}
				query+=" order by v.created_date desc";
				System.out.println("Third party voyage : " + query);
				thirdPartyVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class), formCode,
						userId);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return thirdPartyVoyageList;
	}

	@Override
	public List<ThirdPartyVoyageBean> getVesselList(String formCode, String userId) throws Exception {
		List<ThirdPartyVoyageBean> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VESSEL_LIST, new Object[] { formCode, userId , formCode, userId });
			for (Map<String, Object> row : rows) {
				ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
				if (row.get("vessel_code") != null && row.get("vessel_name") != null) {
					ThirdPartyVoyageBean.setId(row.get("vessel_code").toString());
					ThirdPartyVoyageBean.setText(row.get("vessel_name").toString());
				}
				if (row.get("vessel_speed") != null)
					ThirdPartyVoyageBean.setSpeed(row.get("vessel_speed").toString());
				voyageList.add(ThirdPartyVoyageBean);
			}
			}
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				if (userDetails.getUserId().equalsIgnoreCase("E685")) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE_JEASON, new Object[] { formCode, userId , formCode, userId });
					for (Map<String, Object> row : rows) {
						ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
						if (row.get("vessel_code") != null && row.get("vessel_name") != null) {
							ThirdPartyVoyageBean.setId(row.get("vessel_code").toString());
							ThirdPartyVoyageBean.setText(row.get("vessel_name").toString());
						}
						if (row.get("vessel_speed") != null)
							ThirdPartyVoyageBean.setSpeed(row.get("vessel_speed").toString());
						voyageList.add(ThirdPartyVoyageBean);
					}
				} else {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VESSEL_LIST_SINGAPORE, new Object[] { formCode, userId , formCode, userId });
					for (Map<String, Object> row : rows) {
						ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
						if (row.get("vessel_code") != null && row.get("vessel_name") != null) {
							ThirdPartyVoyageBean.setId(row.get("vessel_code").toString());
							ThirdPartyVoyageBean.setText(row.get("vessel_name").toString());
						}
						if (row.get("vessel_speed") != null)
							ThirdPartyVoyageBean.setSpeed(row.get("vessel_speed").toString());
						voyageList.add(ThirdPartyVoyageBean);
					}
				}
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VESSEL_LIST_MY, new Object[] { formCode, userId , formCode, userId });
				for (Map<String, Object> row : rows) {
					ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
					if (row.get("vessel_code") != null && row.get("vessel_name") != null) {
						ThirdPartyVoyageBean.setId(row.get("vessel_code").toString());
						ThirdPartyVoyageBean.setText(row.get("vessel_name").toString());
					}
					if (row.get("vessel_speed") != null)
						ThirdPartyVoyageBean.setSpeed(row.get("vessel_speed").toString());
					voyageList.add(ThirdPartyVoyageBean);
				}
			}
		

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return voyageList;
	}

	@Override
	public List<ThirdPartyVoyageBean> getActivityTypes() throws Exception {
		List<ThirdPartyVoyageBean> activityTypes = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_ACTIVITY_TYPES);
			for (Map<String, Object> row : rows) {
				ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
				if (row.get("activity_code") != null)
					ThirdPartyVoyageBean.setId(row.get("activity_code").toString());
				if (row.get("activity_name") != null)
					ThirdPartyVoyageBean.setText(row.get("activity_name").toString());
				activityTypes.add(ThirdPartyVoyageBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return activityTypes;
	}

	@Override
	public List<ThirdPartyVoyageBean> getServiceList(ThirdPartyVoyageBean ThirdPartyVoyageBean, String companyCode) throws Exception {
		List<ThirdPartyVoyageBean> serviceList = new ArrayList<>();
		try {
			if (ThirdPartyVoyageBean.getVesselCode() != null) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_SERVICE_LIST,
						ThirdPartyVoyageBean.getVesselCode());
				for (Map<String, Object> row : rows) {
					ThirdPartyVoyageBean objThirdPartyVoyageBean = new ThirdPartyVoyageBean();
					if (row.get("sector_code") != null)
						objThirdPartyVoyageBean.setId(row.get("sector_code").toString());
					if (row.get("sector_name") != null)
						objThirdPartyVoyageBean.setText(row.get("sector_code").toString());
					System.out.println("sector :" + row.get("sector_code").toString());
					serviceList.add(objThirdPartyVoyageBean);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public List<ThirdPartyVoyagePortBean> getPortList(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception {
		List<ThirdPartyVoyagePortBean> portList = new ArrayList<>();
		
		String sectorId = "";int seq=1;
		if (ThirdPartyVoyageBean.getSectorId() != null) {
			sectorId = ThirdPartyVoyageBean.getSectorId();
		}
		try {
//			if(sectorId.equalsIgnoreCase("ADHOC-SIN")){
			if(sectorId.matches("ADHOC-SIN|ADHOC AGI|ADHOCFME|ADHOCCISC")){	
				List<Map<String, Object>> portRows=jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.SELECT_PORT_MASTER);
				for(Map<String, Object> row:portRows){
					ThirdPartyVoyagePortBean voyagePortBean = new ThirdPartyVoyagePortBean();
					voyagePortBean.setFromPort(row.get("fromPort").toString());
					if(seq>1){
						voyagePortBean.setToPort(row.get("fromPort").toString());
					}
					voyagePortBean.setPortSequence(seq);
					seq++;
					portList.add(voyagePortBean);
				}
			}else{
				List<Map<String, Object>> portRow = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_PORT_LIST, sectorId);
				for (Map<String, Object> row : portRow) {
					ThirdPartyVoyagePortBean voyaggePortBean = new ThirdPartyVoyagePortBean();
					if (row.get("PORT_ID") != null)
						voyaggePortBean.setFromPort(row.get("PORT_ID").toString());
					if (row.get("to_port") != null)
						voyaggePortBean.setToPort(row.get("to_port").toString());
					if (row.get("distance") != null) {
						voyaggePortBean.setDistance(row.get("distance").toString());
					} else {
						voyaggePortBean.setDistance("0");
					}
					if (row.get("SL_NO") != null)
						voyaggePortBean.setPortSequence(Integer.parseInt(row.get("SL_NO").toString()));
					
					voyaggePortBean.setBerthingHour(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("berth_hour"))));
					voyaggePortBean.setBerthingMin(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("berth_min"))));
					voyaggePortBean.setPortStayHour(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("port_stay_hour"))));
					voyaggePortBean.setPortStayMin(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("port_stay_min"))));
					voyaggePortBean.setSpeed(Math.round((int)CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("speed")))));
					if (!voyaggePortBean.getDistance().isEmpty() && voyaggePortBean.getDistance() != null)
						voyaggePortBean.setDistance(Math.round(Float.parseFloat(voyaggePortBean.getDistance())) + "");
					
					portList.add(voyaggePortBean);
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public String getDistance(String fromPort, String toPort) throws Exception {
		String distance = "0";
		try {
			
			distance = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_DISTANCE, new Object[] { fromPort, toPort,fromPort, toPort }, String.class);


		} catch (Exception e) {
			e.printStackTrace();
		}
		return distance;
	}

	private String prevVoyage(String vessel, String sector) {

		String prevoyage = "";
		try {
			if (vessel.indexOf("-") != -1) {
				vessel = vessel.replace("-", "");
			}
			prevoyage = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_PRE_VOYAGE, new Object[] { vessel, sector }, String.class);
			System.out.println("GET_PRE_VOYAGE :"+ThirdPartyVoyageQueryUtil.GET_PRE_VOYAGE  );
			System.out.println("vessel :"+ vessel  );
			System.out.println("sector :"+ sector  );
		} catch (Exception e) {

		}
		return prevoyage;

	}

	@SuppressWarnings("deprecation")
	@Override
	public List<ThirdPartyVoyagePortBean> getVoyageDtlList(ThirdPartyVoyageBean thirdPartyVoyageBean, List<ThirdPartyVoyagePortBean> portList)
			throws Exception {
		List<ThirdPartyVoyagePortBean> voyageDtlList = new ArrayList<>();
		int rowIndex = 1;
		int speed = 14;
		try {
			/*
			 * speed = jdbcTemplate.queryForInt(ThirdPartyVoyageQueryUtil.
			 * GET_SPEED_FOR_VESSEL, thirdPartyVoyageBean.getVesselCode());
			 */
			for (ThirdPartyVoyagePortBean thirdPartyVoyagePortBean : portList) {
				thirdPartyVoyagePortBean.setVesselCode(thirdPartyVoyageBean.getVesselCode().concat("-"));
				thirdPartyVoyagePortBean.setBerthingHour(CommonExcelUtils.checkEmptyString(thirdPartyVoyagePortBean.getBerthingHour()).equals("") ? "2" : thirdPartyVoyagePortBean.getBerthingHour());
				thirdPartyVoyagePortBean.setBerthingMin(CommonExcelUtils.checkEmptyString(thirdPartyVoyagePortBean.getBerthingMin()).equals("") ? "0" : thirdPartyVoyagePortBean.getBerthingMin());
				thirdPartyVoyagePortBean.setPortStayHour(CommonExcelUtils.checkEmptyString(thirdPartyVoyagePortBean.getPortStayHour()).equals("") ? "2" : thirdPartyVoyagePortBean.getPortStayHour());
				thirdPartyVoyagePortBean.setPortStayMin(CommonExcelUtils.checkEmptyString(thirdPartyVoyagePortBean.getPortStayMin()).equals("") ? "0" : thirdPartyVoyagePortBean.getPortStayMin());
				thirdPartyVoyagePortBean.setPortStayContHour("2");
				thirdPartyVoyagePortBean.setSpeed(thirdPartyVoyagePortBean.getSpeed() == 0  ? speed :thirdPartyVoyagePortBean.getSpeed());
				if (!thirdPartyVoyagePortBean.getDistance().isEmpty() && thirdPartyVoyagePortBean.getDistance() != null)
					thirdPartyVoyagePortBean.setDistance(Math.round(Float.parseFloat(thirdPartyVoyagePortBean.getDistance())) + "");
				if (speed != 0) {
					thirdPartyVoyagePortBean.setSteamingHour("=QUOTIENT(M" + rowIndex + ",N" + rowIndex + ")");
					thirdPartyVoyagePortBean.setSteamingMin("=MOD(M" + rowIndex + ",N" + rowIndex + ")");
				} else {
					thirdPartyVoyagePortBean.setSteamingHour("=QUOTIENT(0,1)");
					thirdPartyVoyagePortBean.setSteamingMin("=MOD(0,1)");
				}

				thirdPartyVoyagePortBean.setSteamingContHour("2");
				voyageDtlList.add(thirdPartyVoyagePortBean);
				rowIndex++;

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageDtlList;
	}

	@SuppressWarnings("deprecation")
	@Override
	@Transactional
	public synchronized String saveThirdPartyVoyage(ThirdPartyVoyageResultBean ThirdPartyVoyageResultBean) {
		String result = "false";
		int thirdPartyVoyageCount = 0;
		int portSequence = 1;
		String companyCode="C0001";
		ThirdPartyVoyageBean thirdPartyHeader = new ThirdPartyVoyageBean();
		List<ThirdPartyVoyagePortBean> voyageDtlList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String restrictPol = "";
		Boolean insertCheck = true;
		Boolean prevouyCheck = true;
		Boolean prevoyageFieldCheck = true;
		try {
			
			String mktgFlag ="";
			
			thirdPartyHeader = ThirdPartyVoyageResultBean.getThirtyPartyVoyageHeader();

			if(thirdPartyHeader.getCompanyCode().equalsIgnoreCase("C0001")){
				//companyCode=userDetails.getCompanyCode();
				mktgFlag = "DXB-MKTG";
			} else if(thirdPartyHeader.getCompanyCode().equalsIgnoreCase("C0028")){
				//companyCode =thirdPartyHeader.getCompanyCode();
				mktgFlag = "SIN-MKTG";
			} else if(thirdPartyHeader.getCompanyCode().equalsIgnoreCase("C0029")){
				//companyCode =thirdPartyHeader.getCompanyCode();
				mktgFlag = "PKG-MKTG";
			}
			voyageDtlList = ThirdPartyVoyageResultBean.getVoyageDtlList();
			for (ThirdPartyVoyagePortBean ThirdPartyVoyagePortBean : voyageDtlList) {
				if(ThirdPartyVoyagePortBean.getToPort()!=null && ThirdPartyVoyagePortBean.getNextVoyage().equalsIgnoreCase("N")){
					if(restrictPol.contains(ThirdPartyVoyagePortBean.getFromPort())   ){
						insertCheck = false;
						break;
					}else{
						restrictPol = restrictPol+"-"+	ThirdPartyVoyagePortBean.getFromPort();				
					}
				}
			}
			if(insertCheck==false){
				if( !(thirdPartyHeader.getSectorId().equals("UAE-UMQ") && thirdPartyHeader.getMloShortName().equals("TEHEMA")) 
						&& (thirdPartyHeader.getSectorId().matches("JKS|CCG SERVICE|UAE-UMQ|KDS|PGS|IQX|NDX") || thirdPartyHeader.getActivityCode().equals("A0002")  ) 
						&& !thirdPartyHeader.getActivityCode().equals("A0003") 
						&& !(thirdPartyHeader.getSectorId().equals("IWCS")) ){
					insertCheck = true;
				}
				else{
					
				}
			}else{
				
			}
			
			if (thirdPartyHeader.getVoyageNo() != null && !thirdPartyHeader.getVoyageNo().isEmpty() && thirdPartyHeader.getIsFirstVoyage().equalsIgnoreCase("N")) {
				prevouyCheck = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.check_Nxt_Voy_Avl,new Object[] { thirdPartyHeader.getVoyageNo() }, Boolean.class);
			}else {
				if(thirdPartyHeader.getIsFirstVoyage().equalsIgnoreCase("Y")) {
					prevoyageFieldCheck = true;
				}else {
				prevoyageFieldCheck = false;
				prevouyCheck = false;
				}
			}
			
			
			System.out.println("TP validation add repeat port check "+insertCheck);
			if(prevoyageFieldCheck) {
			if(prevouyCheck) {
			if (insertCheck) {
				if (voyageDtlList.size() > 0) {
					if (thirdPartyHeader.getVesselCode() != null && thirdPartyHeader.getVoyageId() != null && thirdPartyHeader.getSectorId() != null
							&& (!CommonExcelUtils.isEmpty( thirdPartyHeader.getActivityCode() ) ) ) {
						if (thirdPartyHeader.getVesselCode().indexOf("-") == -1) {
							thirdPartyHeader.setVesselCode(thirdPartyHeader.getVesselCode().concat("-"));
						}
						String voyageId = thirdPartyHeader.getVesselCode().trim().concat(thirdPartyHeader.getVoyageId().trim());
						thirdPartyVoyageCount = jdbcTemplate.queryForInt(ThirdPartyVoyageQueryUtil.CHECK_THIRD_PARTY_VOYAGE, voyageId, thirdPartyHeader.getSectorId());
						
						String PreVoyage="";
						
						if(thirdPartyHeader.getVoyageNo()!=null && !thirdPartyHeader.getVoyageNo().equalsIgnoreCase("")){
							PreVoyage=thirdPartyHeader.getVoyageNo();
							
						}else{
							PreVoyage=prevVoyage(thirdPartyHeader.getVesselCode(), thirdPartyHeader.getSectorId());
						}
						System.out.println("PreVoyage :"+PreVoyage);

						if (thirdPartyVoyageCount == 0) {
							String vesselCode = thirdPartyHeader.getVesselCode().trim().substring(0, thirdPartyHeader.getVesselCode().length() - 1);
							String vesselCode1 = thirdPartyHeader.getVesselCode1();
							String companySI = jdbcTemplate.queryForObject("select sec_company_code from sector_master where sector_code  =?", new Object[] { CommonExcelUtils.checkEmptyString(thirdPartyHeader.getSectorId()) }, String.class);
							if("CSC".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(thirdPartyHeader.getSectorId())) || companySI.equals("C0028")) {
								companyCode="C0028";
							}else {
								companyCode="C0001" ;
							}
							
							Object[] headerParams = new Object[] { voyageId, vesselCode, thirdPartyHeader.getSectorId(), thirdPartyHeader.getSchStartDate(),
									thirdPartyHeader.getSchEndDate(), thirdPartyHeader.getActivityCode(), "T", userDetails.getUserId(), companyCode,
									PreVoyage, thirdPartyHeader.getMloShortName(),
									thirdPartyHeader.getPortCost(), thirdPartyHeader.getHireCost(), thirdPartyHeader.getAgencyCost(), thirdPartyHeader.getMiscCost(),
									thirdPartyHeader.getOtherExpenses(), thirdPartyHeader.getProformaInsurance(), thirdPartyHeader.getFoBunkerCost(),
									thirdPartyHeader.getGobunkerCost(), thirdPartyHeader.getReasonId(), thirdPartyHeader.getCharterLiability(), thirdPartyHeader.getAwrp(),
									thirdPartyHeader.getAddComm(), thirdPartyHeader.getEwri(), mktgFlag,thirdPartyHeader.getIsFirstVoyage(),vesselCode1,thirdPartyHeader.getVlsfobunkerCost(),
									thirdPartyHeader.getLsmgobunkerCost(),CommonUtil.convertNullToZero(thirdPartyHeader.getProformaDays()),CommonUtil.convertNullToZero(thirdPartyHeader.getProformaHours()),
									CommonUtil.convertNullToZero(thirdPartyHeader.getProformaMins()), thirdPartyHeader.getEbAllocation(), thirdPartyHeader.getWbAllocation(), thirdPartyHeader.getNbAllocation(), 
									thirdPartyHeader.getSbAllocation(), thirdPartyHeader.getEbAllocationWeight(), thirdPartyHeader.getWbAllocationWeight(), thirdPartyHeader.getNbAllocationWeight(), 
									thirdPartyHeader.getSbAllocationWeight(), thirdPartyHeader.getPicfinalizingPQ(),thirdPartyHeader.getIsLastVoyage() };
							int[] headerTypes = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
									Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.VARCHAR,Types.VARCHAR};
							jdbcTemplate.update(ThirdPartyVoyageQueryUtil.INSERT_VOYAGE_HEADER, headerParams, headerTypes);
							ThirdPartyVoyageBean header = thirdPartyHeader;
							header.setVoyageId(voyageId);
							UserLog userLog = userlogDao.userLogForInsert(header, voyageId, userDetails.getUserId());
							auditLogDao.auditLogForInsert(header, userLog, null);

							for (ThirdPartyVoyagePortBean ThirdPartyVoyagePortBean : voyageDtlList) {
								if (ThirdPartyVoyagePortBean.getVoyageId() != null && ThirdPartyVoyagePortBean.getFromPort() != null) {
									int[] dtlTypes = new int[] { Types.VARCHAR, Types.INTEGER,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER,
											Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR };
									Object[] dtlParams = new Object[] { voyageId, portSequence, ThirdPartyVoyagePortBean.getPol(), ThirdPartyVoyagePortBean.getFromPort(), ThirdPartyVoyagePortBean.getEta(),
											ThirdPartyVoyagePortBean.getRotationId(), ThirdPartyVoyagePortBean.getPortStayHour(), ThirdPartyVoyagePortBean.getPortStayMin(),
											ThirdPartyVoyagePortBean.getPortStayContHour(), ThirdPartyVoyagePortBean.getSpeed(), ThirdPartyVoyagePortBean.getSteamingHour(),
											ThirdPartyVoyagePortBean.getSteamingMin(), ThirdPartyVoyagePortBean.getSteamingContHour(), ThirdPartyVoyagePortBean.getToPort(),
											ThirdPartyVoyagePortBean.getBerthingHour(), ThirdPartyVoyagePortBean.getBerthingMin(), ThirdPartyVoyagePortBean.getNextVoyage(),ThirdPartyVoyagePortBean.getLeg_dec(), ThirdPartyVoyagePortBean.getRemarks() };
									jdbcTemplate.update(ThirdPartyVoyageQueryUtil.INSERT_VOYAGE_PORT_DTL, dtlParams, dtlTypes);
									ThirdPartyVoyagePortBean dtlBean = ThirdPartyVoyagePortBean;
									dtlBean.setVoyageId(voyageId);
									userLog = userlogDao.userLogForInsert(dtlBean, voyageId, userDetails.getUserId());
									auditLogDao.auditLogForInsert(dtlBean, userLog, null);
									portSequence++;
								}
							}
							result = "true";
							// Vessel -Type Of Operation
							String vesselTypeFlag = "";
							try {
								vesselTypeFlag = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_VESSEL_FLAG, new Object[] { vesselCode }, String.class);
							} catch (EmptyResultDataAccessException e) {
								vesselTypeFlag = "";
							}
							if (!CommonExcelUtils.isEmpty(vesselTypeFlag)) {
								jdbcTemplate.update(PlanVoyageQueryUtil.UPDATE_VESSEL_FLAG, new Object[] { vesselTypeFlag, voyageId });
							}

						} else {
							result = "Exist";
						}
					}else{
						result ="false";
					}

				}
			}else{
				result = "RepeatPort";
			}
			}else{
				result = "PreviousVoyage";
			}
			}else{
				result = "PreviousVoyagefield";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<ThirdPartyVoyageBean> getEditVoyageHeader(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception {
		List<ThirdPartyVoyageBean> editVoyageHeader = new ArrayList<>();
		SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		SimpleDateFormat cFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		try {
			editVoyageHeader = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.EDIT_VOYAGE_HEADER_DTL,
					new Object[] { ThirdPartyVoyageBean.getVoyageId() }, new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class));

			long bookingCount = jdbcTemplate.queryForLong(ThirdPartyVoyageQueryUtil.GET_BOOKING_REQUEST_COUNT, ThirdPartyVoyageBean.getVoyageId());
			for (ThirdPartyVoyageBean bean : editVoyageHeader) {
				if (bean.getSchStartDate() != null) {
					Date schDate = sformat.parse(bean.getSchStartDate());
					bean.setSchStartDate(cFormat.format(schDate));
				}
				if (bean.getSchEndDate() != null) {
					Date schDate = sformat.parse(bean.getSchEndDate());
					bean.setSchEndDate(cFormat.format(schDate));
				}
				bean.setVoyageId(ThirdPartyVoyageBean.getVoyageId());
				// bean.setSectorId(ThirdPartyVoyageBean.getSectorId());
				bean.setBookingCount((int) bookingCount);
				if (ThirdPartyVoyageBean.getFocusFlag() != null && !ThirdPartyVoyageBean.getFocusFlag().isEmpty() && ThirdPartyVoyageBean.getFocusFlag().equals("V")) {
					if (bean.getModifiedBy() != null && !bean.getModifiedBy().equalsIgnoreCase("-") && !bean.getModifiedBy().isEmpty()
						&& bean.getModifiedDate() != null && !bean.getModifiedDate().equalsIgnoreCase("-") && !bean.getModifiedDate().isEmpty()) {
					} else {
						String modifiedBy = "",modifiedDate = "";
						try {
							int countModifiedBy = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_COUNT_VOYAGE_BK_UPDATE_BY,new Object[]{ ThirdPartyVoyageBean.getVoyageId() },Integer.class);	
							int countModifiedDate = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_COUNT_VOYAGE_BK_UPDATE_DT,new Object[]{ ThirdPartyVoyageBean.getVoyageId() },Integer.class);
							if (countModifiedBy > 0 || countModifiedDate > 0) {
								modifiedBy = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_VOYAGE_BK_UPDATE_BY,new Object[]{ ThirdPartyVoyageBean.getVoyageId() },String.class);	
								modifiedDate = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_VOYAGE_BK_UPDATE_DT,new Object[]{ ThirdPartyVoyageBean.getVoyageId() },String.class);
							} else {
								modifiedBy = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_VOYAGE_USER_LOG_UPDATE_BY,new Object[]{ ThirdPartyVoyageBean.getVoyageId() },String.class);	
								modifiedDate = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_VOYAGE_USER_LOG_UPDATE_DT,new Object[]{ ThirdPartyVoyageBean.getVoyageId() },String.class);
							}
						} catch (Exception e) {						
						}
						if (modifiedBy != null && !modifiedBy.isEmpty()) {
							bean.setModifiedBy(modifiedBy);
						}
						if (modifiedDate != null && !modifiedDate.isEmpty()) {
							bean.setModifiedDate(modifiedDate);
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return editVoyageHeader;
	}

	@Override
	public List<ThirdPartyVoyagePortBean> getEditVoyageDtlList(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception {
		int rowIndex = 1;
		List<ThirdPartyVoyagePortBean> editVoyageDtlList = new ArrayList<>();
		List<ThirdPartyVoyagePortBean> tempEditVoyageDtlList = new ArrayList<>();
		try {		
			
			if(ThirdPartyVoyageBean.getFlag() != null){
				if(ThirdPartyVoyageBean.getFlag().equalsIgnoreCase("COPY") || ThirdPartyVoyageBean.getFlag().equalsIgnoreCase("null") || ThirdPartyVoyageBean.getFlag().isEmpty() ){
					tempEditVoyageDtlList = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_DTL_FOR_COPY, new Object[] { ThirdPartyVoyageBean
							.getVoyageId() }, new BeanPropertyRowMapper<>(ThirdPartyVoyagePortBean.class));
				}}
				else{
					tempEditVoyageDtlList = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_DTL, new Object[] { ThirdPartyVoyageBean
							.getVoyageId() }, new BeanPropertyRowMapper<>(ThirdPartyVoyagePortBean.class));
				}
			for (ThirdPartyVoyagePortBean thirdPartyVoyageDtlBean : tempEditVoyageDtlList) {
				thirdPartyVoyageDtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D" + rowIndex + ",'MINUTES',F" + rowIndex + "),'HOURS',E"
						+ rowIndex + "))");
				thirdPartyVoyageDtlBean.setEtd("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(G" + rowIndex + ",'MINUTES',I" + rowIndex
						+ "),'HOURS',H" + rowIndex + "),'HOURS',J" + rowIndex + "))");
				thirdPartyVoyageDtlBean.setOldVoyageId(thirdPartyVoyageDtlBean.getVoyageId());
				if (thirdPartyVoyageDtlBean.getVoyageId().indexOf("-") != -1) {
					// String vesselVoyage[] =
					// thirdPartyVoyageDtlBean.getVoyageId().split("-");
					thirdPartyVoyageDtlBean.setVesselCode(thirdPartyVoyageDtlBean.getVesselCode().concat("-"));
					thirdPartyVoyageDtlBean.setVoyageId(thirdPartyVoyageDtlBean.getVoyageId().replaceFirst(thirdPartyVoyageDtlBean.getVesselCode(),
							""));
				}
				// thirdPartyVoyageDtlBean.setPortStayContHour("2");
				// thirdPartyVoyageDtlBean.setSteamingContHour("2");
				thirdPartyVoyageDtlBean.setSteamingHour("=QUOTIENT(M" + rowIndex + ",N" + rowIndex + ")");
				thirdPartyVoyageDtlBean.setSteamingMin("=MOD(M" + rowIndex + ",N" + rowIndex + ")");
				if (thirdPartyVoyageDtlBean.getSpeed() != 0) {
					thirdPartyVoyageDtlBean.setSteamingHour("=QUOTIENT(M" + rowIndex + ",N" + rowIndex + ")");
					thirdPartyVoyageDtlBean.setSteamingMin("=MOD(M" + rowIndex + ",N" + rowIndex + ")");
				} else {
					thirdPartyVoyageDtlBean.setSteamingHour("=QUOTIENT(0,1)");
					thirdPartyVoyageDtlBean.setSteamingMin("=MOD(0,1)");
				}
				if (thirdPartyVoyageDtlBean.getDistance() == null)
					thirdPartyVoyageDtlBean.setDistance("0");
				editVoyageDtlList.add(thirdPartyVoyageDtlBean);
				rowIndex++;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return editVoyageDtlList;
	}

	@SuppressWarnings("deprecation")
	@Override
	@Transactional
	public ThirdPartyVoyageResultBean updateThirdPartyVoyage(ThirdPartyVoyageResultBean ThirdPartyVoyageResultBean) {
		ThirdPartyVoyageResultBean resultBean=new ThirdPartyVoyageResultBean();
		int portSeq = 1;
		int thirdPartyVoyageCount = 0;
		ThirdPartyVoyageBean thirdPartyHeader = new ThirdPartyVoyageBean();
		List<ThirdPartyVoyagePortBean> voyageDtlList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ListMultimap<String, Integer> oldPortMap=ArrayListMultimap.create();
		ListMultimap<String,Integer> newPortMap=ArrayListMultimap.create();
		String oldPorts="";String newPorts="";
		String restrictPol = "";
		Boolean updateCheck = true;
		String mktgFlag ="";
		try {
			thirdPartyHeader = ThirdPartyVoyageResultBean.getThirtyPartyVoyageHeader();
			voyageDtlList = ThirdPartyVoyageResultBean.getVoyageDtlList();
			/*for (ThirdPartyVoyagePortBean ThirdPartyVoyagePortBean : voyageDtlList) {
				if(ThirdPartyVoyagePortBean.getToPort()!=null && ThirdPartyVoyagePortBean.getNextVoyage().equalsIgnoreCase("N")){
					if(restrictPol.contains(ThirdPartyVoyagePortBean.getFromPort())   ){
						updateCheck = false;
						break;
					}else{
						restrictPol = restrictPol+"-"+	ThirdPartyVoyagePortBean.getFromPort();				
					}
				}
			}*/
			
			if(updateCheck==false){
				if( !(thirdPartyHeader.getSectorId().equals("UAE-UMQ") && thirdPartyHeader.getMloShortName().equals("TEHEMA")) 
						&& (thirdPartyHeader.getSectorId().matches("JKS|CCG SERVICE|UAE-UMQ|KDS|PGS|IQX|NDX|GALEX|CIX") || thirdPartyHeader.getActivityCode().equals("A0002")  ) 
						&& !thirdPartyHeader.getActivityCode().equals("A0003") 
						&& !(thirdPartyHeader.getSectorId().equals("IWCS")) ){
					updateCheck = true;
				}
				else{
					
				}
			}else{
				
			}
			System.out.println("TP update Validation check -"+ updateCheck);
			if(updateCheck){
			ThirdPartyVoyageBean partyVoyageBean = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.EDIT_VOYAGE_HEADER_DTL,
					new Object[] { thirdPartyHeader.getOldVoyageId() }, new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class));

			
			if (thirdPartyHeader.getVesselCode().indexOf("-") == -1) {
				thirdPartyHeader.setVesselCode(thirdPartyHeader.getVesselCode().concat("-"));
			}
			List<ThirdPartyVoyagePortBean> detail = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_DTL,
					new Object[] { thirdPartyHeader.getOldVoyageId() }, new BeanPropertyRowMapper<>(
							ThirdPartyVoyagePortBean.class));
			
			
			// ADDED BY SUGAND UPDATE ISSUE PREVIOUSLY NOT HANDLED
			
			if(thirdPartyHeader.getCompanyCode()!=null && thirdPartyHeader.getCompanyCode().equalsIgnoreCase("C0001")){
				//companyCode=userDetails.getCompanyCode();
				mktgFlag = "DXB-MKTG";
			} else if(thirdPartyHeader.getCompanyCode()!=null && thirdPartyHeader.getCompanyCode().equalsIgnoreCase("C0028")){
				//companyCode =thirdPartyHeader.getCompanyCode();
				mktgFlag = "SIN-MKTG";
			} else if(thirdPartyHeader.getCompanyCode()!=null && thirdPartyHeader.getCompanyCode().equalsIgnoreCase("C0029")){
				//companyCode =thirdPartyHeader.getCompanyCode();
				mktgFlag = "PKG-MKTG";
			}
			
			//
			
			
			String voyageId = thirdPartyHeader.getVesselCode().trim().concat(thirdPartyHeader.getVoyageId());
			Object[] hdrParams = new Object[] { thirdPartyHeader.getSchStartDate(), thirdPartyHeader.getSchEndDate(),
					thirdPartyHeader.getMloShortName(), thirdPartyHeader.getPortCost(), thirdPartyHeader.getHireCost(),
					thirdPartyHeader.getAgencyCost(), thirdPartyHeader.getMiscCost(), thirdPartyHeader.getOtherExpenses(),
					thirdPartyHeader.getProformaInsurance(), thirdPartyHeader.getFoBunkerCost(), thirdPartyHeader.getGobunkerCost(),
					thirdPartyHeader.getReasonId() ,thirdPartyHeader.getCharterLiability(),thirdPartyHeader.getAwrp(),thirdPartyHeader.getAddComm(),
					thirdPartyHeader.getEwri(), voyageId,thirdPartyHeader.getVoyageNo(),thirdPartyHeader.getIsFirstVoyage(),thirdPartyHeader.getVlsfobunkerCost(),
					thirdPartyHeader.getLsmgobunkerCost(),CommonUtil.convertNullToZero(thirdPartyHeader.getProformaDays()),CommonUtil.convertNullToZero(thirdPartyHeader.getProformaHours()),
					CommonUtil.convertNullToZero(thirdPartyHeader.getProformaMins()),mktgFlag, userDetail.getUserId(), Double.valueOf(thirdPartyHeader.getEbAllocation()), 
					Double.valueOf(thirdPartyHeader.getEbAllocationWeight()),  Double.valueOf(thirdPartyHeader.getWbAllocation()), Double.valueOf(thirdPartyHeader.getWbAllocationWeight()), 
					Double.valueOf(thirdPartyHeader.getNbAllocation()),  Double.valueOf(thirdPartyHeader.getNbAllocationWeight()),  Double.valueOf(thirdPartyHeader.getSbAllocation()), 
					Double.valueOf(thirdPartyHeader.getSbAllocationWeight()), thirdPartyHeader.getPicfinalizingPQ(),thirdPartyHeader.getIsLastVoyage(), thirdPartyHeader.getOldVoyageId() };
			
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.UPDATE_VOYAGE_HEADER, hdrParams);
			
			//Voyage Detail Updation blocked for closed voyages
			boolean voyageClosedCheck = checkVoyageClosed(voyageId);
			
			ThirdPartyVoyagePortBean PortBean =checkVoyageBooking(voyageDtlList,voyageId,detail);
			
			if (!voyageClosedCheck) { 
//				if (PortBean.getMessage().isEmpty()) {
			boolean isPortTobeUpdated = false;
			int portSeqCheck =1;
			for (ThirdPartyVoyagePortBean voyagePortBean : voyageDtlList) {
				int count=0;
				count=jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.IS_VOYAGE_PORT_AVAILABLE,new Object[]{ voyageId, portSeqCheck, voyagePortBean.getFromPort(), voyagePortBean.getEta(),
						voyagePortBean.getRotationId(),checkIntegerValue(voyagePortBean.getBerthingHour()),checkIntegerValue(voyagePortBean.getBerthingMin()), checkIntegerValue(voyagePortBean.getPortStayHour()), checkIntegerValue(voyagePortBean.getPortStayMin()),
						checkIntegerValue(voyagePortBean.getPortStayContHour()), voyagePortBean.getSpeed(), checkIntegerValue(voyagePortBean.getSteamingHour()),
						checkIntegerValue(voyagePortBean.getSteamingMin()), checkIntegerValue(voyagePortBean.getSteamingContHour()), voyagePortBean.getToPort(),
						voyagePortBean.getNextVoyage(),voyagePortBean.getLeg_dec(), voyagePortBean.getRemarks() },Integer.class);
				
//				System.out.println( planVoyageHeader.getVoyageId()+"-"+portSeqCheck+"-"+ voyagePortBean.getFromPort()+"-"+ voyagePortBean.getEta()+"-"+
//						voyagePortBean.getRotationId()+"-"+checkIntegerValue(voyagePortBean.getBerthingHour())+"-"+checkIntegerValue(voyagePortBean.getBerthingMin())+"-"+ checkIntegerValue(voyagePortBean.getPortStayHour())+"-"+ checkIntegerValue(voyagePortBean.getPortStayMin())+"-"+
//						checkIntegerValue(voyagePortBean.getPortStayContHour())+"-"+ voyagePortBean.getSpeed()+"-"+ checkIntegerValue(voyagePortBean.getSteamingHour())+"-"+
//						checkIntegerValue(voyagePortBean.getSteamingMin())+"-"+ checkIntegerValue(voyagePortBean.getSteamingContHour())+"-"+ voyagePortBean.getToPort()+"-"+
//						voyagePortBean.getNextVoyage()+"-"+voyagePortBean.getOutValue()+"-"+voyagePortBean.getZoneValue()+"-"+voyagePortBean.getLeg());
				if(count==0){
					isPortTobeUpdated = true;
					break;
				}
				portSeqCheck++;
			}
//			isPortTobeUpdated=true;
			if(isPortTobeUpdated || detail.size()!=voyageDtlList.size()){
			for (ThirdPartyVoyagePortBean partyVoyagePortBean : detail) {
				if(voyageDtlList.size() == detail.size()){
					partyVoyagePortBean.setDeleteStatus("Deleted by system for update");
				}else{
					partyVoyagePortBean.setDeleteStatus("Deleted by user");
				}
				oldPortMap.put(partyVoyagePortBean.getFromPort(),partyVoyagePortBean.getPortSequence());
				oldPorts+=partyVoyagePortBean.getFromPort() +"->";
				UserLog userLog = userlogDao.userLogForDelete(partyVoyagePortBean, thirdPartyHeader.getOldVoyageId(), userDetail.getUserId());
				auditLogDao.auditLogForDelete(partyVoyagePortBean, userLog, thirdPartyHeader.getOldVoyageId());
			}
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.DELETE_VOYAGE_PORT_DTL, thirdPartyHeader.getOldVoyageId());


			partyVoyageBean.setVoyageId(thirdPartyHeader.getOldVoyageId());
			

			for (ThirdPartyVoyagePortBean ThirdPartyVoyagePortBean : voyageDtlList) {
				if (ThirdPartyVoyagePortBean.getVoyageId() != null && ThirdPartyVoyagePortBean.getFromPort() != null) {
					int[] dtlTypes = new int[] { Types.VARCHAR, Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.INTEGER,
							Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR };
					Object[] dtlParams = new Object[] { voyageId, portSeq,  ThirdPartyVoyagePortBean.getPol(),ThirdPartyVoyagePortBean.getFromPort(), ThirdPartyVoyagePortBean.getEta(),
							ThirdPartyVoyagePortBean.getRotationId(), ThirdPartyVoyagePortBean.getPortStayHour(),
							ThirdPartyVoyagePortBean.getPortStayMin(), ThirdPartyVoyagePortBean.getPortStayContHour(),
							ThirdPartyVoyagePortBean.getSpeed(), ThirdPartyVoyagePortBean.getSteamingHour(),
							ThirdPartyVoyagePortBean.getSteamingMin(), ThirdPartyVoyagePortBean.getSteamingContHour(),
							ThirdPartyVoyagePortBean.getToPort(), ThirdPartyVoyagePortBean.getBerthingHour(),
							ThirdPartyVoyagePortBean.getBerthingMin(), ThirdPartyVoyagePortBean.getNextVoyage(),ThirdPartyVoyagePortBean.getLeg_dec(), ThirdPartyVoyagePortBean.getRemarks() };
					jdbcTemplate.update(ThirdPartyVoyageQueryUtil.INSERT_VOYAGE_PORT_DTL, dtlParams, dtlTypes);
					UserLog userLog = userlogDao.userLogForInsert(ThirdPartyVoyagePortBean, voyageId, userDetail.getUserId());
					auditLogDao.auditLogForInsert(ThirdPartyVoyagePortBean, userLog, voyageId);
				}
				newPortMap.put(ThirdPartyVoyagePortBean.getFromPort(), portSeq);
				newPorts+=ThirdPartyVoyagePortBean.getFromPort() +"->";
				portSeq++;
			}
			System.out.println(oldPortMap);
			System.out.println(newPortMap);
			if(oldPorts.length() >0 && newPorts.length() >0){
				oldPorts=oldPorts.substring(0,oldPorts.length()-2);
				newPorts=newPorts.substring(0,newPorts.length()-2);
				int bookingCount=jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE, new Object[]{voyageId},Integer.class);
				if(bookingCount > 0){
					boolean isUpdateable=updatePortRotation(newPortMap,oldPortMap,voyageId);
					if(!isUpdateable)
						resultBean.setMessage("Old Ports : "+oldPorts+"<br>New Ports : "+newPorts+
								"<br>Please use Shift Booking to change the ports that will reflect in Booking,Transhipment,Loading,Slot Message,Vessel Arrival and Vessel Departure.");
				}
			}
			}
			
//			} else {
//				resultBean.setMessage(PortBean.getMessage()+" - Port Rotation changes will not be updated in the voyage");	
//				resultBean.setSuccess(false);
//			}
		} else {
			resultBean.setMessage("This voyage is closed! Port Rotation changes will not be updated in the voyage");						
		} 			
			if (PortBean.getMessage().isEmpty()) {
			ThirdPartyVoyageBean newHeader = ThirdPartyVoyageResultBean.getThirtyPartyVoyageHeader();
			newHeader.setVoyageId(voyageId);
			UserLog userLog = userlogDao.userLogForUpdate(partyVoyageBean, newHeader, thirdPartyHeader.getOldVoyageId(), userDetail.getUserId());
			auditLogDao.auditLogForUpdate(partyVoyageBean, newHeader, userLog, thirdPartyHeader.getOldVoyageId());
			resultBean.setSuccess(true);
			}
		}else{
			resultBean.setSuccess(false);
			resultBean.setMessage("Repeated ports are not allowed in Third party!");
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	private ThirdPartyVoyagePortBean checkVoyageBooking(List<ThirdPartyVoyagePortBean> voyageDtlList, String voyageId,
			List<ThirdPartyVoyagePortBean> detail) {
		ThirdPartyVoyagePortBean resultBean = new ThirdPartyVoyagePortBean();
		String POL = "";
		String POLSEQ = "";
		String oldports = "";
		List<String> oldPorts = new ArrayList<>();
		List<String> newPorts = new ArrayList<>();
		try {
			for (ThirdPartyVoyagePortBean partyVoyagePortBean : detail) {
				oldPorts.add(partyVoyagePortBean.getPortSequence() + "-" + partyVoyagePortBean.getFromPort());
			}

			for (ThirdPartyVoyagePortBean partyVoyagePortBean : voyageDtlList) {
				newPorts.add(partyVoyagePortBean.getPortSequence() + "-" + partyVoyagePortBean.getFromPort());
			}

			List<String> unmatched = new ArrayList<>();
			List<String> matched = new ArrayList<>();

			for (String item : oldPorts) {
				if (newPorts.contains(item)) {
					matched.add(item);
				} else {
					unmatched.add(item);

					if (!unmatched.isEmpty()) {
						String[] parts = unmatched.get(0).split("-");
						if (parts.length == 2) {
							POLSEQ = parts[0];
							POL = parts[1];
						}

						int bookingCount = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE_WITH_PORT,new Object[] { voyageId, POL, POLSEQ,POL, POLSEQ }, Integer.class);
						if (bookingCount > 0) {
							if(!oldports.isEmpty()) {
								oldports += " and "+POLSEQ + "-" + POL;
								unmatched.remove(0);
							}else {
								oldports += POLSEQ + "-" + POL;
								unmatched.remove(0);
							}
							
						} else {
							resultBean.setMessage("");
						}
					}
				}
			}

			if (!oldports.isEmpty()) {
				resultBean.setMessage("Bookings available for the Port => " + oldports);
			}else {
				resultBean.setMessage("");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}


	@SuppressWarnings("rawtypes")
	public boolean updatePortRotation(ListMultimap<String, Integer> newPortMap,ListMultimap<String, Integer> oldPortMap,String voyageId){
		
		boolean isUpdateable=true;
		try{
		 Set oldPortSet = oldPortMap.keySet();
		    Iterator oldPortIterator = oldPortSet.iterator();
		    while( oldPortIterator.hasNext( ) ) {
		        String key = (String) oldPortIterator.next( );
		        if(!newPortMap.containsKey(key) || oldPortMap.get(key).size() > newPortMap.get(key).size()){
		        	isUpdateable=false;
		        }
		    }
		    if(isUpdateable){
		    	 Set oldPortkeySet = oldPortMap.keySet();
				    Iterator oldPorts = oldPortkeySet.iterator();
		    while( oldPorts.hasNext() ) {
		        String port = (String) oldPorts.next();
		        List<Integer> oldPortSeqList=oldPortMap.get(port);
		        List<Integer> newPortSeqList=newPortMap.get(port);
		        for(int i=0;i<oldPortSeqList.size();i++){/*
					String updateVoyageSeq = "{call UPDATE_PORT_SEQUENCE(?,?,?,?)}";
					CallableStatement cs = connection.prepareCall(updateVoyageSeq);
					cs.setInt(1, Integer.parseInt(voyageId));
					cs.setInt(2, Integer.parseInt(port));
					cs.setInt(3, oldPortSeqList.get(i));
					cs.setInt(4, newPortSeqList.get(i));
					cs.executeUpdate();
					cs.close();
		        */
		        	jdbcTemplate.queryForList(PlanVoyageQueryUtil.CALL_UPDATE_PORT_SEQ_FUNCTION, new Object[]{voyageId,port,Integer.parseInt(oldPortSeqList.get(i).toString()),
		        			Integer.parseInt(newPortSeqList.get(i).toString())});		
		        }
		    }
		    }
		    
		}catch(Exception e){
			e.printStackTrace();
		}
		  return isUpdateable;
	}


	@Override
	public boolean deleteThirdPartyVoyage(String voyageId) {
		boolean result = false;
		try {
			int bookingCount=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE,new Object[]{voyageId},Integer.class);
			if(bookingCount==0){
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ThirdPartyVoyageBean thirdPartyVoyageBean = new ThirdPartyVoyageBean();
			thirdPartyVoyageBean.setVoyageId(voyageId);
			List<ThirdPartyVoyageBean> header = getEditVoyageHeader(thirdPartyVoyageBean);
			List<ThirdPartyVoyagePortBean> detail = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.GET_THIRD_PARTY_VOYAGE_DTL,
					new Object[] { voyageId }, new BeanPropertyRowMapper<>(ThirdPartyVoyagePortBean.class));
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.UPDATE_PREV_VOYAGE, voyageId,voyageId);
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.DELETE_booking_req_header,voyageId,voyageId);			
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.DELETE_transhipment_req_header,voyageId,voyageId);
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.DELETE_VOYAGE_PORT_DTL, voyageId);
			jdbcTemplate.update(ThirdPartyVoyageQueryUtil.DELETE_THIRD_PARTY_VOYAGE, voyageId);

			UserLog userLog = null;
			for (ThirdPartyVoyageBean thirdPartyVoyage : header) {
				userLog = userlogDao.userLogForDelete(thirdPartyVoyage, voyageId, userDetail.getUserId());
				auditLogDao.auditLogForDelete(header, userLog, voyageId);
			}
			for (ThirdPartyVoyagePortBean partyVoyagePortBean : detail) {
				partyVoyagePortBean.setDeleteStatus("Whole voyage deleted by user");
				userlogDao.userLogForDelete(partyVoyagePortBean, voyageId, userDetail.getUserId());
				auditLogDao.auditLogForDelete(partyVoyagePortBean, userLog, voyageId);
			}
			result = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public List<ThirdPartyVoyageBean> getMloList() throws Exception {
		List<ThirdPartyVoyageBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.SELECT_MLO_SHORT_NAME, new BeanPropertyRowMapper<>(
					ThirdPartyVoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mloList;
	}
	@Override
	public List<ThirdPartyVoyageBean> getMloList(String voyageID) throws Exception {
		List<ThirdPartyVoyageBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(ThirdPartyVoyageQueryUtil.SELECT_MLO_SHORT_NAME_union,new Object[]{voyageID}, new BeanPropertyRowMapper<>(
					ThirdPartyVoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mloList;
	}

	public void updateVoyageSequence(String voyage) {
		Connection connection = null;
		try {
			connection = jdbcTemplate.getDataSource().getConnection();
			String updateVoyageSeq = "{call UPDATE_VOYAGE_SEQUENCE(?)}";
			CallableStatement cs = connection.prepareCall(updateVoyageSeq);
			cs.setString(1, voyage);
			cs.executeUpdate();
			cs.close();

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

	@Override
	public boolean checkServiceExist(ThirdPartyVoyageBean partyVoyageBean, String companyCode) {
		boolean result=false;int count=0;
		try{
			 count=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_SERVICE_EXIST,new Object[]{companyCode,partyVoyageBean.getSectorId()},Integer.class);
			 if(count > 0)
				 result=true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public String getLocationOfService(String serviceId) {
		String location="";
		try{
			location=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_LOCATION_OF_SERVICE,new Object[]{serviceId},String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return location;
	}

	@Override
	public ThirdPartyVoyageResultBean checkPurchaseQuotValid(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean) {
		ThirdPartyVoyageResultBean resultBean=thirdPartyVoyageResultBean;
		ThirdPartyVoyageBean thirdPartyHeader =thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader();
		List<Integer> removedIndex=new ArrayList<>();
		int avalCount=0;StringBuffer sb=new StringBuffer();int index=0;String lastFromPort="";StringBuffer mailMsg=new StringBuffer();
		boolean isSave=true;
		try{
			List<ThirdPartyVoyagePortBean> voyageDtlList=new ArrayList<>(thirdPartyVoyageResultBean.getVoyageDtlList());
			for(ThirdPartyVoyagePortBean portBean:thirdPartyVoyageResultBean.getVoyageDtlList()){
				if(!CommonUtil.returnEmptyForNull(portBean.getFromPort()).isEmpty() && 
						!CommonUtil.returnEmptyForNull(portBean.getToPort()).isEmpty()){
					
				int count=jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.CHECK_PURCHASE_QUOT,
						new Object[]{portBean.getFromPort(),portBean.getToPort(),thirdPartyHeader.getMloShortName(),portBean.getEtd()},Integer.class);
				int samePortCount=jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.CHECK_SAME_PORTS_ISO,new Object[]{portBean.getFromPort(),portBean.getToPort()},Integer.class);
				if(count ==0 && samePortCount == 0){
					//voyageDtlList.remove(portBean);
					//removedIndex.add(index);
					isSave=false;
					sb.append("Purchase quotations are not available for "+portBean.getFromPort() +" and "+portBean.getToPort() +" port pairs  <br>");
					mailMsg.append("Purchase quotations are not available for the below port <br>");
					mailMsg.append("From port - "+portBean.getFromPort()+" and ");
					mailMsg.append("To port - "+portBean.getToPort()+"<br>");
					mailMsg.append("Service - "+thirdPartyHeader.getSectorId()+"<br>");
					mailMsg.append("ETD - "+portBean.getEtd()+"<br>");
					mailMsg.append("Vessel Operator - "+thirdPartyHeader.getMloShortName()+"<br>");
				}else{
					avalCount++;
				}
				}/*else{
					if(avalCount > 0 && !voyageDtlList.get(avalCount-1).getToPort().equals(portBean.getFromPort())){
						voyageDtlList.remove(portBean);
						removedIndex.add(index);
					}
					
				}*/
				index++;
			}
			if(avalCount >0){
				//resultBean.setSuccess(true);
				resultBean.setMessage(sb.toString());
			}else{
				//mailMsg=new StringBuffer();
				//mailMsg.append("Purchase quotations are not available for all the port pairs.");
				resultBean.setMessage("Purchase quotations are not available for all the port pairs.");
			}
			resultBean.setSuccess(isSave);
			//resultBean.setVoyageDtlList(voyageDtlList);
			//resultBean.setRemovedIndex(removedIndex);
			//resultBean.setPurchaseQuotMailMsg(mailMsg.toString());
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public boolean checkValidationDate(String voyageId) {
		// TODO Auto-generated method stub
		boolean result=false;
		try{
			int count=jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.CHECK_VOYAGE_CREATION_DATE,new Object[]{voyageId},Integer.class);
			if(count >0){
				result=true;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public String getCompanyOfService(ThirdPartyVoyageBean thirtyPartyVoyageHeader) {
		String companyCode="";
		try{
			companyCode=jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.SELECT_COMPANY_OF_SERVICE,new Object[]{thirtyPartyVoyageHeader.getSectorId()},String.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return companyCode;
	}
	@Override
	public boolean saveVoyagePriority(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean,String userId) {
		boolean result=false;
		String allocType="";
		try{
			ThirdPartyVoyageBean planVoyageHeader =thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader();
			allocType=thirdPartyVoyageResultBean.getAllocationType();
			List<PriorityAllocation> priorityList=thirdPartyVoyageResultBean.getPriorityTab();
				jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_VOYAGE_SERVICE_ALLOCATION,planVoyageHeader.getVesselCode()+"-"+planVoyageHeader.getVoyageId(),allocType);
			for(PriorityAllocation objPriority : priorityList){
				int [] types=new int[]{Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,
						Types.INTEGER,Types.INTEGER,Types.INTEGER,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};
				Object [] params =new Object[]{planVoyageHeader.getVesselCode()+"-"+planVoyageHeader.getVoyageId(),objPriority.getCustomerCode(),
						objPriority.getPol(),objPriority.getTotalTeus(),objPriority.getWeight(),
						objPriority.getPercentage(),userId,allocType,thirdPartyVoyageResultBean.getVesFromDate(),thirdPartyVoyageResultBean.getVesToDate()};
				jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_SERVICE_ALLOCATION,params,types);
			}

			result=true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean) {
		List<PriorityAllocation> priorityList=new ArrayList<>();
		try{
			priorityList = jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_PRIORITY_ALLOCATION_LIST,new Object[]{voyageBean.getSectorId(),voyageBean.getVesselCode()},new BeanPropertyRowMapper<>(PriorityAllocation.class));
		}catch(Exception e){

		}
		return priorityList;
	}

	@Override
	public List<PriorityAllocation> getVesselAllocationList(VoyageBean voyageBean) {
		List<PriorityAllocation> vesselAllocationList =new ArrayList<>();
		try{
			vesselAllocationList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_VESSEL_ALLOCATION_LIST,
					new Object[]{voyageBean.getSectorId(),voyageBean.getVesselCode()},new BeanPropertyRowMapper<>(PriorityAllocation.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return vesselAllocationList;
	}

	@Override
	public List<PriorityAllocation> editVesselAllocation(String voyageId) {
		List<PriorityAllocation> vesselAllocList=new ArrayList<>();
		try{
			vesselAllocList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_VOYAGE_SERVICE_ALLOCATION_BY_ID,new Object[]{voyageId,"V"},new BeanPropertyRowMapper<>(PriorityAllocation.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return vesselAllocList;
	}

	@Override
	public List<PriorityAllocation> editVoyagePriority(String voyageId) {
		List<PriorityAllocation> priorityList=new ArrayList<>();
		try{
			priorityList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_VOYAGE_SERVICE_ALLOCATION_BY_ID,new Object[]{voyageId,"C"},new BeanPropertyRowMapper<>(PriorityAllocation.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return priorityList;
	}
	@Override
	public List<ThirdPartyVoyageBean> getVesselListWithOutOwnParty(String formCode, String userId) throws Exception {
		List<ThirdPartyVoyageBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VESSEL_LIST_WOOWN, new Object[] { formCode, userId  });
			for (Map<String, Object> row : rows) {
				ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
				if (row.get("vessel_code") != null && row.get("vessel_name") != null) {
					ThirdPartyVoyageBean.setId(row.get("vessel_code").toString());
					ThirdPartyVoyageBean.setText(row.get("vessel_name").toString());
				}
				if (row.get("vessel_speed") != null)
					ThirdPartyVoyageBean.setSpeed(row.get("vessel_speed").toString());
				voyageList.add(ThirdPartyVoyageBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return voyageList;
	}
	@Override
	public List<ThirdPartyVoyageBean> getVesselListWithOutOwnParty1(String formCode, String userId) throws Exception {
		List<ThirdPartyVoyageBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VESSEL_LIST_WOOWN1, new Object[] { formCode, userId  });
			for (Map<String, Object> row : rows) {
				ThirdPartyVoyageBean ThirdPartyVoyageBean = new ThirdPartyVoyageBean();
				if (row.get("vessel_code") != null && row.get("vessel_name") != null) {
					ThirdPartyVoyageBean.setId(row.get("vessel_code").toString());
					ThirdPartyVoyageBean.setText(row.get("vessel_name").toString());
				}
				if (row.get("vessel_speed") != null)
					ThirdPartyVoyageBean.setSpeed(row.get("vessel_speed").toString());
				voyageList.add(ThirdPartyVoyageBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return voyageList;
	}
	
	
	
	private int checkIntegerValue(String value) {

		int t = 0;
		try {
			if (value.trim() != null && !value.trim().equalsIgnoreCase("null")) {
				t=Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	@Override
	public boolean getVoyPortRotCheck(String voyage) {

		boolean check = false;
		try {
			check = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_CHECK_YOYAGE_DTL, new Object[] { voyage, voyage,voyage,voyage,voyage }, Boolean.class);
		} catch (Exception e) {
			e.printStackTrace();
			check = false;
		}

		return check;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean checkVoyageClosed(String voyageId) throws Exception {
		int closedVoyageCount = 0;
		boolean value = false;
		try {
			if (!voyageId.isEmpty()) {
				closedVoyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_CLOSED_VOYAGE, voyageId);
				if (closedVoyageCount > 0) {
					value = true;
				} else {
					value = false;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;

	}

	@Override
	public boolean checkglvoyage(String voyageId) {
		boolean result = false;
		try {
			int voyglCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_VOYAGE_GL_COUNT, new Object[] {voyageId}, Integer.class);
			if (voyglCount == 0) {
				result = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@Override
	public void exportExcel(ThirdPartyVoyageBean bean, String filePath) throws Exception {
		// TODO Auto-generated method stub
		try {
			HSSFWorkbook workbook = new HSSFWorkbook();

			HSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillForegroundColor(HSSFColor.WHITE.index);
			mainHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			mainHeaderStyle.setWrapText(true);

			Font mainHeaderFont = workbook.createFont();
			mainHeaderFont.setFontHeight((short) 350);
			mainHeaderFont.setFontName("Arial");
			mainHeaderFont.setColor(HSSFColor.GREEN.index);
			mainHeaderFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			mainHeaderFont.setFontHeightInPoints((short) 17);
			mainHeaderStyle.setFont(mainHeaderFont);

			HSSFCellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			headerStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			headerStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			headerStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			headerStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			headerStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			headerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			headerStyle.setLocked(true);
			headerStyle.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
			headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			Font headerFont = workbook.createFont();
			headerFont.setFontHeight((short) 300);
			headerFont.setFontName("Arial");
			headerFont.setColor(HSSFColor.BLACK.index);
			headerFont.setBoldweight((short) 25);
			headerFont.setFontHeightInPoints((short) 10);
			headerStyle.setFont(headerFont);

			HSSFCellStyle prevVoyageStyle = workbook.createCellStyle();
			prevVoyageStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			prevVoyageStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			prevVoyageStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			prevVoyageStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			prevVoyageStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			prevVoyageStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			prevVoyageStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
			prevVoyageStyle.setBorderBottom((short)5);
			prevVoyageStyle.setBorderTop((short)5);
			prevVoyageStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
			prevVoyageStyle.setLocked(true);
			Font rowFont = workbook.createFont();
			rowFont.setFontHeight((short) 350);
			rowFont.setFontName("Arial");
			rowFont.setColor(HSSFColor.BLUE.index);
			rowFont.setFontHeightInPoints((short) 10);
			prevVoyageStyle.setFont(rowFont);
			
			HSSFCellStyle nextVoyageStyle = workbook.createCellStyle();
			nextVoyageStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			nextVoyageStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			nextVoyageStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			nextVoyageStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			nextVoyageStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			nextVoyageStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			nextVoyageStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
			nextVoyageStyle.setBorderBottom((short)5);
			nextVoyageStyle.setBorderTop((short)5);
			nextVoyageStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
			nextVoyageStyle.setLocked(true);
			Font rowFont1 = workbook.createFont();
			rowFont1.setFontHeight((short) 350);
			rowFont1.setFontName("Arial");
			rowFont1.setColor(HSSFColor.BLACK.index);
			rowFont1.setFontHeightInPoints((short) 10);
			prevVoyageStyle.setFont(rowFont);
			
			HSSFCellStyle footerStyle = workbook.createCellStyle();
			footerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			footerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			footerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			footerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			footerStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			footerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			footerStyle.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
			footerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			footerStyle.setLocked(true);
			Font footerFont = workbook.createFont();
			footerFont.setFontHeight((short) 350);
			footerFont.setFontName("Arial");
			footerFont.setColor(HSSFColor.RED.index);
			footerFont.setFontHeightInPoints((short) 12);
			footerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			footerStyle.setFont(footerFont);

			HSSFSheet excelSheet = workbook.createSheet("Third Party Schedules");

			setExcelMainHeader(excelSheet, mainHeaderStyle, bean);
			
			setExcelHeader(excelSheet, headerStyle);

			setExcelRows(excelSheet, prevVoyageStyle, nextVoyageStyle, footerStyle, bean.getOldVoyageId());
						
			for (int i = 0; i < 20; i++) {
				if (i != 6  || i !=0 ) {
				excelSheet.autoSizeColumn(i);
				}
			}
			excelSheet.setColumnWidth(0, 20*200);
			//excelSheet.setColumnWidth(6, 20*750);
			writeExcel(workbook, filePath);

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Error while writing excel");
			throw e;
		}
	}

	private void setExcelRows(HSSFSheet excelSheet, HSSFCellStyle prevVoyageStyle, HSSFCellStyle nextVoyageStyle, HSSFCellStyle footerStyle, String voyageId) throws Exception {
		
		try {
		List<String> prevVoyageList = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_PREV_VOYAGES, String.class, voyageId);
		List<String> nextVoyageList = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_NEXT_VOYAGES, String.class, voyageId);
		
		List<String> allVoyages = new ArrayList<>();
		allVoyages.addAll(prevVoyageList);
		allVoyages.add(voyageId);
		allVoyages.addAll(nextVoyageList);
		
		int currVoyage = allVoyages.indexOf(voyageId);
		
		System.out.println("Prev voy list : ");
		prevVoyageList.forEach(i -> System.out.print(i + ", "));
		System.out.println("\nNext voy list : ");
		nextVoyageList.forEach(i -> System.out.print(i + ", "));
		
		int rowCount = 4;
		int prevRowCount = 4;
		boolean flag = false;
		String prevVoyage = "";
		String lastVoyage = "";
		SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");		
		int kcsStartRowCount = 4;
		int kcsEndRowCount = 0;
		
		
		for (String voyage : allVoyages) {
			if (voyage != null) {
				List<Map<String, Object>> rows = null;
				if ("KCS".equalsIgnoreCase(jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_Sector, new Object[] { voyage }, String.class))) {
					
					if(!prevVoyage.isEmpty() && !prevVoyage.equalsIgnoreCase(voyage)) {
						
						excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount-1, 0, 0));
						prevRowCount = rowCount;
						
						
					}
					
					rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VOYAGE_DTL_KCS, new Object[] { voyage });
					prevVoyage = voyage;
				} else {
					rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VOYAGE_DTL, new Object[] { voyage });
				}
				
				rowCount = addRows(rows, rowCount, excelSheet, prevVoyageStyle, nextVoyageStyle, allVoyages, voyage, currVoyage,prevRowCount,flag,prevVoyage,kcsStartRowCount,kcsEndRowCount);
				
			}
			lastVoyage = voyage;

		}
		
		if ("KCS".equalsIgnoreCase(jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_Sector,
				new Object[] { lastVoyage }, String.class))) {
			
				excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));

			}
		
		
		// LAST VOYAGE ROW 
		if(nextVoyageList.size() == 2) {
			boolean isLastVoyageAvail = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.HAS_NEXT_VOYAGE, new Object[] {nextVoyageList.get(1)}, Boolean.class);
			if(isLastVoyageAvail) {
				String voyage = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_NEXT_VOYAGE, new Object[] {nextVoyageList.get(1)}, String.class);
				allVoyages.add(voyage);
				List<Map<String, Object>> rows = null;
				
				if ("KCS".equalsIgnoreCase(jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_Sector, new Object[] { voyage }, String.class))) {
					rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VOYAGE_DTL_KCS, new Object[] {voyage});
				}else {
					rows = jdbcTemplate.queryForList(ThirdPartyVoyageQueryUtil.GET_VOYAGE_DTL, new Object[] {voyage});	
				}
				
				rowCount = addRows(rows.subList(0, 1), rowCount, excelSheet, prevVoyageStyle, nextVoyageStyle, allVoyages, voyage, currVoyage,prevRowCount,flag,prevVoyage,kcsStartRowCount,kcsEndRowCount);
			}
		}
		

		if ("KCS".equalsIgnoreCase(jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_Sector,
				new Object[] { lastVoyage }, String.class))) {
			
				excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));

			}
		
		setExcelFooter(excelSheet, footerStyle, rowCount);
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("Exception while writing data");
			throw e;
		}
	}
	
	private int addRows(List<Map<String, Object>> rows, int rowCount, HSSFSheet excelSheet, HSSFCellStyle prevVoyageStyle, HSSFCellStyle nextVoyageStyle, List<String> allVoyages,
			String voyage, int currVoyageIndex, int prevRowCount, boolean flag, String prevVoyage, int kcsStartRowCount, int kcsEndRowCount) throws Exception {

		SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		boolean styleeta = true;
		boolean styleetb = true;
		boolean styleets = true;

		try {

			for (Map<String, Object> voyageDtl : rows) {

				System.out.println("From Port : " + voyageDtl.get("voyageid") + " | " + "ETA : " + voyageDtl.get("eta") + " | " + "Rot no : " + voyageDtl.get("rotationid"));
				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Date eta = existFormat.parse((String) voyageDtl.get("eta"));
				Calendar cal = Calendar.getInstance();
				cal.setTime(eta);
				cal.add(Calendar.HOUR_OF_DAY, ((Long) voyageDtl.get("berthinghour")).intValue());
				cal.add(Calendar.MINUTE, ((Long) voyageDtl.get("berthingmin")).intValue());

				Date etb = cal.getTime();
				cal.setTime(etb);
				cal.add(Calendar.HOUR_OF_DAY, ((Integer) voyageDtl.get("portstayhour")));
				cal.add(Calendar.MINUTE, ((Integer) voyageDtl.get("portstaymin")));
				cal.add(Calendar.HOUR_OF_DAY, (Integer) voyageDtl.get("portstayconthour"));

				Date ets = cal.getTime();

				// ----------------------------

				// Get the current date and time
				LocalDateTime currentDateTime = LocalDateTime.now();
				// Define a formatter
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
				// Format the current date and time
				String formattedDateTime = currentDateTime.format(formatter);
				Date currentDate = existFormat.parse(formattedDateTime);
				Date etacheck = existFormat.parse(voyageDtl.get("eta").toString());

				// Define the input format
				SimpleDateFormat inputFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
				// Define the output format
				SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

				Date dateetb = inputFormat.parse(etb.toString());
				String formattedetb = outputFormat.format(dateetb);
				Date etbformated = existFormat.parse(formattedetb);

				Date dateets = inputFormat.parse(ets.toString());
				String formattedets = outputFormat.format(dateets);
				Date etsformated = existFormat.parse(formattedets);

				HSSFCellStyle style = null;
				HSSFCellStyle style1 = null;

				if (currentDate.compareTo(etacheck) >= 0) {
					style = prevVoyageStyle;
				} else {
					style1 = nextVoyageStyle;
					styleeta = false;
				}

				// -----------------------------

				Cell cell1 = row1.createCell((short) 0);
				if (styleeta) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
					styleetb = false;
					styleets = false;
				}
				cell1.setCellValue((String) voyageDtl.get("voyageid"));

				cell1 = row1.createCell((short) 1);
				if (styleetb) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
					styleeta = false;
					styleets = false;
				}
				cell1.setCellValue((String) voyageDtl.get("fromPort"));

				cell1 = row1.createCell((short) 2);
				if (styleeta) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
					styleetb = false;
					styleets = false;
				}
				cell1.setCellValue(sformat.format(eta));

				// ----------------------------

				// ETB check

				if (currentDate.compareTo(etbformated) >= 0) {
					style = prevVoyageStyle;
				} else {
					style1 = nextVoyageStyle;
					styleetb = false;
				}

				// ----------------------------

				cell1 = row1.createCell((short) 3);
				if (styleetb) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
					styleeta = false;
					styleets = false;
				}
				cell1.setCellValue(sformat.format(etb));

				// -------------------------------

				// ETS check

				if (currentDate.compareTo(etsformated) >= 0) {
					style = prevVoyageStyle;
				} else {
					style1 = nextVoyageStyle;
					styleets = false;
				}

				// -------------------------------

				cell1 = row1.createCell((short) 4);
				if (styleets) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
					styleeta = false;
					styleetb = false;
				}
				cell1.setCellValue(sformat.format(ets));

				cell1 = row1.createCell((short) 5);
				if (styleeta && styleetb && styleets) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
				}
				cell1.setCellValue((String) voyageDtl.get("rotationid"));

				cell1 = row1.createCell((short) 6);
				if (styleeta && styleetb && styleets) {
					cell1.setCellStyle(style);
				} else {
					cell1.setCellStyle(style1);
				}
				cell1.setCellValue((String) voyageDtl.get("remarks"));
				
				
				if("KCS".equalsIgnoreCase(jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.GET_Sector, new Object[] { voyage }, String.class))) {
					
					
					
				} else {

				if (!(prevVoyage.equals(voyage)) && prevRowCount != rowCount) {
					System.out.println("Port : " + (String) voyageDtl.get("fromPort") + " -> " + "prevRowCount : " + prevRowCount + " rowcount : " + rowCount + " -> prev voy : "
							+ prevVoyage + " curr voy : " + voyage);
					excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));
					prevRowCount = rowCount;
				} else {
					System.out.println("prevRowCount" + prevRowCount + " rowcount" + rowCount);
					excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount, 0, 0));
					prevRowCount = rowCount;
				}

			}

			rowCount++;
			flag = !flag;
			prevVoyage = voyage;
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}
	
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, ThirdPartyVoyageBean bean) throws Exception {
		Row row = excelSheet.createRow((short) 0);
		String vesselName = jdbcTemplate.queryForObject(ThirdPartyVoyageQueryUtil.SELECT_VESSEL_NAME_BY_VESSEL_CODE, String.class, bean.getVesselCode());
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(vesselName+" -VESSEL SCHEDULE- (" + bean.getSectorId() + ")");
		cell.setCellStyle(my_style);
	}
	

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("VOYAGE");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("PORT");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ACTUAL ETA/ARRIVED");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETB/BERTHED");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETS/SAILED");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ROT NO");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("REMARKS");
			//excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 1));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelFooter(HSSFSheet excelSheet, HSSFCellStyle my_style, int lastRowNo) {

		Row row = excelSheet.createRow((short) lastRowNo);

		excelSheet.addMergedRegion(new CellRangeAddress(lastRowNo, // first row
				// (0-based)
				lastRowNo + 1, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("*** VSL SCHEDULES ARE SUBJECT TO CHANGE WITHOUT PRIOR NOTICE ***");
		cell.setCellStyle(my_style);
	}
	
	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/thirdpartyvoyage.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	
	@Override
	public List<ThirdPartyVoyageBean> getDeletePortLsit(ThirdPartyVoyageResultBean resultBean) {
		List<ThirdPartyVoyageBean> priorityList=new ArrayList<>();
		ThirdPartyVoyageBean thirdPartyHeader = new ThirdPartyVoyageBean();
		try{
			thirdPartyHeader = resultBean.getThirtyPartyVoyageHeader();
			String voyageId = thirdPartyHeader.getVesselCode().trim().concat("-"+thirdPartyHeader.getVoyageId());

		//	priorityList=jdbcTemplate.query(ThirdPartyVoyageQueryUtil.getPortList,new Object[]{voyageId,voyageId,voyageId,voyageId,voyageId},new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class));
			priorityList=jdbcTemplate.query(ThirdPartyVoyageQueryUtil.check_sequence_mismatch,new Object[]{ voyageId },new BeanPropertyRowMapper<>(ThirdPartyVoyageBean.class));

		}catch(Exception e){
			e.printStackTrace();
		}
		return priorityList;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean checkPortAvailInSectorMaster(String sectorCode, String portCode) throws Exception {
		int checkPortCount = 0;
		boolean value = false;
		try {
				checkPortCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_PORT_AVA_SECTOR_MASTER, sectorCode, portCode);
				if (checkPortCount > 0) {
					value = true;
				} else {
					value = false;
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;

	}
	
}
