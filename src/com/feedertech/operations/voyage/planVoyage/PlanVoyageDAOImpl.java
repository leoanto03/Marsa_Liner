package com.feedertech.operations.voyage.planVoyage;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageQueryUtil;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;

@Repository
@Transactional
public class PlanVoyageDAOImpl implements PlanVoyageDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	//private final static Logger LOGGER = LoggerFactory.getLogger(PlanVoyageController.class);

//	@Override
//	public void sendMessage(VoyageBean voyageBean, int opType) throws Exception {
//		try {
//
//			String message = "";
//			if (opType == 0) {
//				message += "Your voyage has been planned with following details.";
//				message += "\nVoyage ID: " + voyageBean.getVoyageId();
//				message += "\nVessel ID :" + voyageBean.getVesselCode();
//			} else if (opType == 1) {
//				message += "Your voyage has been updated.";
//				message += "\nVoyage ID: " + voyageBean.getVoyageId();
//				message += "\nVessel ID :" + voyageBean.getVesselCode();
//			} else if (opType == 2) {
//				message += "Your voyage with Voyage ID " + voyageBean.getVoyageId() + " has been cancelled.";
//			}
//			message += "\nFeedertech";
//			String lMobNum[] = { "971505593115", "971505519220", "971505514158" };
//			jdbcTemplate.update(PlanVoyageQueryUtil.VOYAGE_SEND_MESSAGE, new Object[] { new SimpleDateFormat("dd-MM-yyyy").format(new Date()),
//					Joiner.on(",").join(lMobNum), message, 0 });
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	@Override
	public List<VoyageBean> getVoyageList(VoyageBean voyage) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<VoyageBean> voyageList = new ArrayList<>();
		try {
			String sql = "";
			
			if(userDetails.getUserId().equals("E685") || userDetails.getUserId().equals("E751") || userDetails.getUserId().equals("E829")) {
				sql = PlanVoyageQueryUtil.GET_VOYAGE_LIST_SECTOR;
			}else {
		 	    sql = PlanVoyageQueryUtil.GET_VOYAGE_LIST;
			}
			
			if (voyage.getVesselCode() != null && !voyage.getVesselCode().isEmpty()) {
				sql += "  and v.vessel_id ='" + voyage.getVesselCode() + "' order by v.voyage_id";
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
			for (Map<String, Object> row : rows) {
				if (row.get("voyageId") != null) {
					VoyageBean voyageBean = new VoyageBean();
					voyageBean.setText(row.get("voyageId").toString());
					voyageBean.setId(row.get("voyageId").toString());
					voyageList.add(voyageBean);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}
	


	@Override
	public List<VoyageBean> getPlanVoyageList(VoyageBean voyageBean, String userId) throws Exception {
		List<VoyageBean> planVoyageList = new ArrayList<>();
		String query = "";
		String formCode = voyageBean.getFormCode();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){

			query = PlanVoyageQueryUtil.GET_PLAN_VOYAGE_LIST;
			if (voyageBean.getVesselCode() != null && !voyageBean.getVesselCode().isEmpty()) {
				query += " and  t1.vesselCode='" + voyageBean.getVesselCode() + "'";
			}
			if (voyageBean.getVoyageId() != null && !voyageBean.getVoyageId().isEmpty()) {
				query += " and  t1.voyageId='" + voyageBean.getVoyageId() + "'";
			}
			if (voyageBean.getActivityCode() != null && !voyageBean.getActivityCode().isEmpty()) {
				query += " and  t1.activity_code='" + voyageBean.getActivityCode() + "'";
			}
			query += "  order by t1.created_date desc";
			planVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VoyageBean.class), formCode, userId);
			}
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
//				shakthi added - Other than Dubai Users
				
				if(userDetails.getUserId().equals("E685") || userDetails.getUserId().equals("E751") || userDetails.getUserId().equals("E829")) {
					query = PlanVoyageQueryUtil.GET_PLAN_VOYAGE_LIST_SINGAPORE_SECTOR;
				}else {
					query = PlanVoyageQueryUtil.GET_PLAN_VOYAGE_LIST_SINGAPORE;
				}
				if (voyageBean.getVesselCode() != null && !voyageBean.getVesselCode().isEmpty()) {
					query += " and  t1.vesselCode='" + voyageBean.getVesselCode() + "'";
				}
				if (voyageBean.getVoyageId() != null && !voyageBean.getVoyageId().isEmpty()) {
					query += " and  t1.voyageId='" + voyageBean.getVoyageId() + "'";
				}
				if (voyageBean.getActivityCode() != null && !voyageBean.getActivityCode().isEmpty()) {
					query += " and  t1.activity_code='" + voyageBean.getActivityCode() + "'";
				}
				query += "  order by t1.created_date desc";
				planVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VoyageBean.class), formCode, userId);
			}
			
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				shakthi added - Other than Dubai Users
				
				query = PlanVoyageQueryUtil.GET_PLAN_VOYAGE_LIST_MY;
				if (voyageBean.getVesselCode() != null && !voyageBean.getVesselCode().isEmpty()) {
					query += " and  t1.vesselCode='" + voyageBean.getVesselCode() + "'";
				}
				if (voyageBean.getVoyageId() != null && !voyageBean.getVoyageId().isEmpty()) {
					query += " and  t1.voyageId='" + voyageBean.getVoyageId() + "'";
				}
				if (voyageBean.getActivityCode() != null && !voyageBean.getActivityCode().isEmpty()) {
					query += " and  t1.activity_code='" + voyageBean.getActivityCode() + "'";
				}
				query += "  order by t1.created_date desc";
				planVoyageList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VoyageBean.class), formCode, userId);
			}
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageList;
	}

	@Override
	public List<VoyageBean> getVesselList(String formCode, String userId) throws Exception {
		List<VoyageBean> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST, new Object[] { formCode, userId,formCode, userId,formCode, userId });
				for (Map<String, Object> row : rows) {
					VoyageBean voyageBean = new VoyageBean();
					if (row.get("vessel_code") != null)
						voyageBean.setId(row.get("vessel_code").toString());
					if (row.get("vessel_name") != null)
						voyageBean.setText(row.get("vessel_name").toString());
					if (row.get("vessel_speed") != null)
						voyageBean.setSpeed(row.get("vessel_speed").toString());
					if (row.get("flag") != null)
						voyageBean.setVesselType(row.get("flag").toString());
					voyageList.add(voyageBean);
				}
			}
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
//				shakthi added - Other than Dubai Users
				
				if(userDetails.getUserId().equals("E685") || userDetails.getUserId().equals("E751") || userDetails.getUserId().equals("E829")) {
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST_OTHER_THAN_SECTOR, new Object[] { formCode, userId,formCode, userId,formCode, userId });
				
					for (Map<String, Object> row : rows) {
						VoyageBean voyageBean = new VoyageBean();
						if (row.get("vessel_code") != null)
							voyageBean.setId(row.get("vessel_code").toString());
						if (row.get("vessel_name") != null)
							voyageBean.setText(row.get("vessel_name").toString());
						if (row.get("vessel_speed") != null)
							voyageBean.setSpeed(row.get("vessel_speed").toString());
						if (row.get("flag") != null)
							voyageBean.setVesselType(row.get("flag").toString());
						voyageList.add(voyageBean);
					}
				
				} else {
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST_OTHER_THAN_DUBAI, new Object[] { formCode, userId,formCode, userId,formCode, userId });
					
					for (Map<String, Object> row : rows) {
						VoyageBean voyageBean = new VoyageBean();
						if (row.get("vessel_code") != null)
							voyageBean.setId(row.get("vessel_code").toString());
						if (row.get("vessel_name") != null)
							voyageBean.setText(row.get("vessel_name").toString());
						if (row.get("vessel_speed") != null)
							voyageBean.setSpeed(row.get("vessel_speed").toString());
						if (row.get("flag") != null)
							voyageBean.setVesselType(row.get("flag").toString());
						voyageList.add(voyageBean);
					}
				
				}
				
				
			}
			else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				shakthi added - malaysia Users
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST_MALAYSIA, new Object[] { formCode, userId,formCode, userId,formCode, userId });
				for (Map<String, Object> row : rows) {
					VoyageBean voyageBean = new VoyageBean();
					if (row.get("vessel_code") != null)
						voyageBean.setId(row.get("vessel_code").toString());
					if (row.get("vessel_name") != null)
						voyageBean.setText(row.get("vessel_name").toString());
					if (row.get("vessel_speed") != null)
						voyageBean.setSpeed(row.get("vessel_speed").toString());
					if (row.get("flag") != null)
						voyageBean.setVesselType(row.get("flag").toString());
					voyageList.add(voyageBean);
				}
				
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return voyageList;
	}
	@Override
	public List<VoyageBean> getCompanyList(String formCode, String userId) throws Exception {
		List<VoyageBean> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST, new Object[] { formCode, userId,formCode, userId,formCode, userId });
				for (Map<String, Object> row : rows) {
					VoyageBean voyageBean = new VoyageBean();
					if (row.get("vessel_code") != null)
						voyageBean.setId(row.get("vessel_code").toString());
					if (row.get("vessel_name") != null)
						voyageBean.setText(row.get("vessel_name").toString());
					if (row.get("vessel_speed") != null)
						voyageBean.setSpeed(row.get("vessel_speed").toString());
					if (row.get("flag") != null)
						voyageBean.setVesselType(row.get("flag").toString());
					voyageList.add(voyageBean);
				}
			}
			else{
//				shakthi added - Other than Dubai Users
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST_OTHER_THAN_DUBAI, new Object[] { formCode, userId,formCode, userId,formCode, userId });
				for (Map<String, Object> row : rows) {
					VoyageBean voyageBean = new VoyageBean();
					if (row.get("vessel_code") != null)
						voyageBean.setId(row.get("vessel_code").toString());
					if (row.get("vessel_name") != null)
						voyageBean.setText(row.get("vessel_name").toString());
					if (row.get("vessel_speed") != null)
						voyageBean.setSpeed(row.get("vessel_speed").toString());
					if (row.get("flag") != null)
						voyageBean.setVesselType(row.get("flag").toString());
					voyageList.add(voyageBean);
				}
				
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return voyageList;
	}

	@Override
	public List<VoyageBean> getActivityTypes() throws Exception {
		List<VoyageBean> activityTypes = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_ACTIVITY_TYPES);
			for (Map<String, Object> row : rows) {
				VoyageBean voyageBean = new VoyageBean();
				if (row.get("activity_code") != null)
					voyageBean.setId(row.get("activity_code").toString());
				if (row.get("activity_name") != null)
					voyageBean.setText(row.get("activity_name").toString());
				activityTypes.add(voyageBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return activityTypes;
	}

	@Override
	public List<VoyageBean> getServiceList(VoyageBean voyageBean, String companyCode) throws Exception {
		List<VoyageBean> serviceList = new ArrayList<>();
		try {
			if (voyageBean.getVesselCode() != null) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_SERVICE_LIST, voyageBean.getVesselCode());
				for (Map<String, Object> row : rows) {
					VoyageBean objVoyageBean = new VoyageBean();
					if (row.get("sector_code") != null)
						objVoyageBean.setId(row.get("sector_code").toString());
					if (row.get("sector_name") != null)
						objVoyageBean.setText(row.get("sector_code").toString());
					serviceList.add(objVoyageBean);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public List<VoyagePortBean> getPortList(VoyageBean voyageBean) throws Exception {
		List<VoyagePortBean> portList = new ArrayList<>();
		String sectorId = "";
		if (voyageBean.getSectorId() != null) {
			sectorId = voyageBean.getSectorId();
		}
		try {
			List<Map<String, Object>> portRow = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_PORT_LIST, sectorId);
			for (Map<String, Object> row : portRow) {
				VoyagePortBean voyaggePortBean = new VoyagePortBean();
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
				portList.add(voyaggePortBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portList;
	}

	@Override
	public String getDistance(String fromPort, String toPort,String sector) throws Exception {
		String distance = "0";
		try {
//			Map dist = jdbcTemplate.queryForMap(PlanVoyageQueryUtil.GET_DISTANCE, fromPort, toPort,sector);
			Map dist = jdbcTemplate.queryForMap(PlanVoyageQueryUtil.GET_DISTANCE, fromPort, toPort,sector,fromPort, toPort);
			if (dist.get("distance") != null)
				distance = dist.get("distance").toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return distance;
	}

	@SuppressWarnings("deprecation")
	@Override
	public List<VoyagePortBean> getVoyageDtlList(VoyageBean voyageBean) throws Exception {
		List<VoyagePortBean> tempVoyageDtlList = new ArrayList<>();
		List<VoyagePortBean> voyageDtlList = new ArrayList<>();
		int planVoyageCount = 0;
		int rowIndex = 1;
		String voyageId = "";

		try {
			System.out.println("***********8"+voyageBean.getVesselCode()+voyageBean.getSectorId());
			tempVoyageDtlList = jdbcTemplate.query(PlanVoyageQueryUtil.GET_SCHEDULE_VOYAGE_DTL,
					new Object[] { voyageBean.getVesselCode(), voyageBean.getSectorId(), voyageBean.getSectorId(), voyageBean.getVesselCode(), voyageBean.getSectorId(),  voyageBean.getVesselCode(), voyageBean.getSectorId(), voyageBean.getVesselCode(), voyageBean.getSectorId() }, new BeanPropertyRowMapper<>(
							VoyagePortBean.class));
			if (tempVoyageDtlList.size() > 0) {
				for (VoyagePortBean voyagePortBean : tempVoyageDtlList) {
					if (voyagePortBean.getVoyageId() != null) {
						planVoyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_PLAN_VOYAGE, voyagePortBean.getVoyageId(),
								voyageBean.getSectorId());
					}
					if (planVoyageCount < 1) {
						if (voyageId.isEmpty() || voyageId.equals(voyagePortBean.getVoyageId())) {
							voyagePortBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(C" + rowIndex + ",'MINUTES',E" + rowIndex + "),'HOURS',D" + rowIndex + "))");
							voyagePortBean.setEtd("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(F" + rowIndex + ",'MINUTES',H" + rowIndex
									+ "),'HOURS',G" + rowIndex + "),'HOURS',I" + rowIndex + "))");
							voyagePortBean.setPortStayContHour("0");
							voyagePortBean.setSteamingHour("=STEAMHOUR(L" + rowIndex + ",M" + rowIndex + ")");
							voyagePortBean.setSteamingContHour("0");
							voyagePortBean.setSteamingMin("=STEAMMIN(L" + rowIndex + ",M" + rowIndex + ")");
							rowIndex++;
							voyageDtlList.add(voyagePortBean);
							voyageId = voyagePortBean.getVoyageId();
						} else if (!voyageId.equals(voyagePortBean.getVoyageId())) {
							break;
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageDtlList;
	}

	@Override
	public Boolean checkPrevVoyageDate(PlanVoyageResultBean planVoyageResultBean){
		Boolean valid =true;
		VoyageBean planVoyageHeader = planVoyageResultBean.getPlanVoyageHeader();
		try{
			valid = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.check_prev_finalETA, new Object[] { planVoyageHeader.getSchStartDate(),planVoyageHeader.getVesselCode(), planVoyageHeader.getSectorId() }, Boolean.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return valid;
	}
	
	@Override
	public Boolean checkPrevVoyageDateUpdate(PlanVoyageResultBean planVoyageResultBean){
		Boolean valid =true;
		VoyageBean planVoyageHeader = planVoyageResultBean.getPlanVoyageHeader();
		try{
			valid = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.check_prev_finalETA_upd, new Object[] { planVoyageHeader.getSchStartDate(),planVoyageHeader.getVoyageId() }, Boolean.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return valid;
	}
	
	@Override
	@Transactional
	public synchronized PlanVoyageResultBean savePlanVoyage(PlanVoyageResultBean planVoyageResultBean) {
		boolean result = false;
		PlanVoyageResultBean resultBean = new PlanVoyageResultBean();
		VoyageBean planVoyageHeader = new VoyageBean();
		int portSequence = 1;
		String voyageId = "";String userId="";String companyCode="";
		List<VoyagePortBean> voyageDtlList = new ArrayList<>();
		UserDetail userDetails =new UserDetail();
		try{
		 userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		}catch(ClassCastException ce){}
		userId=(CommonUtil.returnEmptyForNull(planVoyageResultBean.getCostalUserId()).isEmpty())?userDetails.getUserId() : planVoyageResultBean.getCostalUserId();
		companyCode=(CommonUtil.returnEmptyForNull(planVoyageResultBean.getCostalCompanyCode()).isEmpty())?userDetails.getCompanyCode() : planVoyageResultBean.getCostalCompanyCode();
		try {
			planVoyageHeader = planVoyageResultBean.getPlanVoyageHeader();
			voyageDtlList = planVoyageResultBean.getVoyageDtlList();
			
			String mktgFlag ="",voyCompanyCode="";
			/*if(planVoyageHeader.getCompanyCode().equals("C0001")){
				mktgFlag = "DXB-MKTG";
			}else if(planVoyageHeader.getCompanyCode().equals("C0028")){
				mktgFlag = "SIN-MKTG";
			}*/
			
			if (voyageDtlList.size() > 0) {
				if (planVoyageHeader.getVesselCode() != null && planVoyageHeader.getVoyageId() != null && planVoyageHeader.getSectorId() != null
						&& (!CommonExcelUtils.isEmpty( planVoyageHeader.getActivityCode() ) )  ) {
					
					String companySI = jdbcTemplate.queryForObject("select sec_company_code from sector_master where sector_code  =?", new Object[] { CommonExcelUtils.checkEmptyString(planVoyageHeader.getSectorId()) }, String.class);
					if("CSC".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(planVoyageHeader.getSectorId())) || companySI.equals("C0028")) {
						companyCode="C0028";
					}else {
						companyCode="C0001" ;
					}
		               int count = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.Checkvessel, new Object[] { planVoyageHeader.getMloShortName() });
					Object[] headerParams = new Object[] { planVoyageHeader.getVoyageId(), planVoyageHeader.getVesselCode(),
							planVoyageHeader.getSectorId(), planVoyageHeader.getSchStartDate(), planVoyageHeader.getSchEndDate(),
							planVoyageHeader.getActivityCode(), planVoyageResultBean.getVesselType(), userId, companyCode,
//							prevVoyage(planVoyageHeader), 
							planVoyageHeader.getVoyageNo(), planVoyageHeader.getMloShortName(),
							planVoyageHeader.getPortCost(), planVoyageHeader.getHireCost(), planVoyageHeader.getAgencyCost(),
							planVoyageHeader.getMiscCost(), planVoyageHeader.getOtherExpenses(), planVoyageHeader.getProformaInsurance(),
							planVoyageHeader.getFoBunkerCost(), planVoyageHeader.getGobunkerCost(), planVoyageHeader.getReasonId(),
							CommonUtil.convertNullToZero(planVoyageHeader.getProformaDays()),CommonUtil.convertNullToZero(planVoyageHeader.getProformaHours()),
							CommonUtil.convertNullToZero(planVoyageHeader.getProformaMins()),planVoyageHeader.getCharterLiability(),planVoyageHeader.getAwrp(),
							planVoyageHeader.getAddComm(),planVoyageHeader.getEwri(),planVoyageHeader.getNextsectorId(),planVoyageHeader.getVlsfobunkerCost(),planVoyageHeader.getThcCost(),planVoyageHeader.getIpaSteve(),planVoyageHeader.getLsmgobunkerCost(),
							planVoyageHeader.isPreVoyageRequired(), planVoyageHeader.getEbAllocation(), planVoyageHeader.getEbAllocationWeight(), planVoyageHeader.getWbAllocation(), planVoyageHeader.getWbAllocationWeight(), planVoyageHeader.getNbAllocation(), planVoyageHeader.getNbAllocationWeight(), planVoyageHeader.getSbAllocation(), planVoyageHeader.getSbAllocationWeight()};

					int[] headerTypes = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR , Types.VARCHAR,
							Types.VARCHAR,Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR, 
							Types.BOOLEAN, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE };
					jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_HEADER, headerParams, headerTypes);
					// FOR LOG
					UserLog userLog = userlogDao.userLogForInsert(planVoyageHeader, planVoyageHeader.getVoyageId() + "", userId);
					auditLogDao.auditLogForInsert(planVoyageHeader, userLog, null);
					for (VoyagePortBean voyagePortBean : voyageDtlList) {
						if (voyagePortBean.getVoyageId() != null && !voyagePortBean.getVoyageId().isEmpty())
							voyageId = planVoyageHeader.getVoyageId();
						if (voyageId != null && !voyageId.isEmpty() && voyagePortBean.getFromPort() != null
								&& !voyagePortBean.getFromPort().isEmpty()) {
							int[] dtlTypes = new int[] { Types.VARCHAR, Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.INTEGER,Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR,
									Types.CHAR ,Types.INTEGER,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR};
							Object[] dtlParams = new Object[] { voyageId, portSequence,  voyagePortBean.getPol(),voyagePortBean.getFromPort(), voyagePortBean.getEta(),
									voyagePortBean.getRotationId(),voyagePortBean.getBerthingHour(),voyagePortBean.getBerthingMin(), 
									voyagePortBean.getPortStayHour(), voyagePortBean.getPortStayMin(),
									voyagePortBean.getPortStayContHour(), voyagePortBean.getSpeed(), voyagePortBean.getSteamingHour(),
									voyagePortBean.getSteamingMin(), voyagePortBean.getSteamingContHour(), voyagePortBean.getToPort(),
									voyagePortBean.getNextVoyage(),voyagePortBean.getOutValue(),voyagePortBean.getZoneValue(),voyagePortBean.getLeg(),voyagePortBean.getVoyage_remarks() };
							jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_PORT_DTL, dtlParams, dtlTypes);
							portSequence++;
							// FOR LOG
							UserLog userLogs = userlogDao.userLogForInsert(voyagePortBean, voyageId + "", userId);
							auditLogDao.auditLogForInsert(voyagePortBean, userLogs, null);
						}
					}
//					sendMessage(planVoyageHeader, 0);
					result = true;
					
					//Vessel -Type Of Operation
					String vesselTypeFlag=new String();
					try{
					vesselTypeFlag=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_VESSEL_FLAG, new Object[] { planVoyageHeader.getVesselCode() }, String.class);
					}
					catch (EmptyResultDataAccessException e) {
						vesselTypeFlag="";
					}
					if(!CommonExcelUtils.isEmpty(vesselTypeFlag)){
						jdbcTemplate.update(PlanVoyageQueryUtil.UPDATE_VESSEL_FLAG, new Object[] { vesselTypeFlag,planVoyageHeader.getVoyageId() });
					}
				}else{
					result = false;
				}

			}
			
		} catch (Exception e) {
			if(e != null && e.getMessage() != null && e.getMessage().contains("duplicate key ")){
				result = false;
				resultBean.setMessage("Voyage "+planVoyageHeader.getVoyageId()+" already exists.");
			}
			e.printStackTrace();
		}
		resultBean.setSuccess(result);
		
		return resultBean;
	}

	private String prevVoyage(VoyageBean planVoyageHeader) {

		String prevoyage = "";
		try {
			prevoyage = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_PRE_VOYAGE, new Object[] { planVoyageHeader.getVesselCode(),planVoyageHeader.getSchStartDate() }, String.class);

		} catch (Exception e) {
		}
		return prevoyage;

	}

	@Override
	public List<VoyageBean> getEditVoyageHeader(VoyageBean voyageBean) throws Exception {
		List<VoyageBean> editVoyageHeader = new ArrayList<>();
		SimpleDateFormat sformat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		SimpleDateFormat cFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		try {
			System.out.println("**************");
			System.out.println(voyageBean.getVoyageId());
			editVoyageHeader = jdbcTemplate.query(PlanVoyageQueryUtil.EDIT_VOYAGE_HEADER_DTL, new Object[] { voyageBean.getVoyageId() },
					new BeanPropertyRowMapper<>(VoyageBean.class));
			for (VoyageBean bean : editVoyageHeader) {
				if (bean.getSchStartDate() != null) {
					Date schDate = sformat.parse(bean.getSchStartDate());
					bean.setSchStartDate(cFormat.format(schDate));
				}
				if (bean.getSchEndDate() != null) {
					Date schDate = sformat.parse(bean.getSchEndDate());
					bean.setSchEndDate(cFormat.format(schDate));
				}
				bean.setVoyageId(voyageBean.getVoyageId());
				// bean.setSectorId(voyageBean.getSectorId());
				if (voyageBean.getFocusFlag() != null && !voyageBean.getFocusFlag().isEmpty() && voyageBean.getFocusFlag().equals("V")) {
					if (bean.getModifiedBy() != null && !bean.getModifiedBy().equalsIgnoreCase("-") && !bean.getModifiedBy().isEmpty()
						&& bean.getModifiedDate() != null && !bean.getModifiedDate().equalsIgnoreCase("-") && !bean.getModifiedDate().isEmpty()) {
					} else {
						String modifiedBy = "",modifiedDate = "";
						try {
							int countModifiedBy = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_COUNT_VOYAGE_BK_UPDATE_BY,new Object[]{ voyageBean.getVoyageId() },Integer.class);	
							int countModifiedDate = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_COUNT_VOYAGE_BK_UPDATE_DT,new Object[]{ voyageBean.getVoyageId() },Integer.class);
							if (countModifiedBy > 0 || countModifiedDate > 0) {
								modifiedBy = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_VOYAGE_BK_UPDATE_BY,new Object[]{ voyageBean.getVoyageId() },String.class);	
								modifiedDate = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_VOYAGE_BK_UPDATE_DT,new Object[]{ voyageBean.getVoyageId() },String.class);
							} else {
								modifiedBy = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_VOYAGE_USER_LOG_UPDATE_BY,new Object[]{ voyageBean.getVoyageId() },String.class);	
								modifiedDate = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_VOYAGE_USER_LOG_UPDATE_DT,new Object[]{ voyageBean.getVoyageId() },String.class);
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
	public List<VoyagePortBean> getEditVoyageDtlList(VoyageBean voyageBean) throws Exception {
		int rowIndex = 1;
		List<VoyagePortBean> editVoyageDtlList = new ArrayList<>();
		List<VoyagePortBean> tempEditVoyageDtlList = new ArrayList<>();
		try {
			tempEditVoyageDtlList = jdbcTemplate.query(PlanVoyageQueryUtil.GET_PLAN_VOYAGE_DTL, new Object[] { voyageBean.getVoyageId() },
					new BeanPropertyRowMapper<>(VoyagePortBean.class));
			for (VoyagePortBean planVoyageDtlBean : tempEditVoyageDtlList) {
				
						planVoyageDtlBean.setEtb("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(C" + rowIndex + ",'MINUTES',E" + rowIndex + "),'HOURS',D" + rowIndex + "))");
				planVoyageDtlBean.setEtd("=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(F" + rowIndex + ",'MINUTES',H" + rowIndex
						+ "),'HOURS',G" + rowIndex + "),'HOURS',I" + rowIndex + "))");
				planVoyageDtlBean.setPortStayContHour("0");
				planVoyageDtlBean.setSteamingContHour("0");
				if (planVoyageDtlBean.getSpeed() != 0) {
					planVoyageDtlBean.setSteamingHour("=QUOTIENT(L" + rowIndex + ",M" + rowIndex + ")");
					planVoyageDtlBean.setSteamingMin("=MOD(L" + rowIndex + ",M" + rowIndex + ")");
				} else {
					planVoyageDtlBean.setSteamingHour("=QUOTIENT(0,1)");
					planVoyageDtlBean.setSteamingMin("=MOD(0,1)");
				}
				if (planVoyageDtlBean.getDistance() == null)
					planVoyageDtlBean.setDistance("0");
				editVoyageDtlList.add(planVoyageDtlBean);
				rowIndex++;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return editVoyageDtlList;
	}

	@Override
	@Transactional
	public PlanVoyageResultBean updatePlanVoyage(PlanVoyageResultBean planVoyageResultBean) {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		int portSeq = 1;
		String voyageId = "";
		VoyageBean planVoyageHeader = new VoyageBean();
		List<VoyageBean> oldVoyageHeader = new ArrayList<>();
		List<VoyagePortBean> voyageDtlList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ListMultimap<String, Integer> oldPortMap=ArrayListMultimap.create();
		ListMultimap<String,Integer> newPortMap=ArrayListMultimap.create();
		String oldPorts="";String newPorts="";
		try {
			planVoyageHeader = planVoyageResultBean.getPlanVoyageHeader();
			voyageDtlList = planVoyageResultBean.getVoyageDtlList();
			oldVoyageHeader = jdbcTemplate.query(PlanVoyageQueryUtil.EDIT_VOYAGE_HEADER_DTL, new Object[] { planVoyageHeader.getVoyageId() },
					new BeanPropertyRowMapper<>(VoyageBean.class));
			Object[] hdrParams = new Object[] { planVoyageHeader.getSchStartDate(), planVoyageHeader.getSchEndDate(),
					planVoyageHeader.getMloShortName(), planVoyageHeader.getPortCost(), planVoyageHeader.getHireCost(),
					planVoyageHeader.getAgencyCost(), planVoyageHeader.getMiscCost(), planVoyageHeader.getOtherExpenses(),
					planVoyageHeader.getProformaInsurance(), planVoyageHeader.getFoBunkerCost(), planVoyageHeader.getGobunkerCost(),
					planVoyageHeader.getReasonId(),CommonUtil.convertNullToZero(planVoyageHeader.getProformaDays()),
					CommonUtil.convertNullToZero(planVoyageHeader.getProformaHours()),CommonUtil.convertNullToZero(planVoyageHeader.getProformaMins()),
					 planVoyageHeader.getCharterLiability(),planVoyageHeader.getAwrp(),planVoyageHeader.getAddComm(),planVoyageHeader.getEwri(),
					 planVoyageHeader.getNextsectorId(), planVoyageHeader.getVlsfobunkerCost(),planVoyageHeader.getThcCost(),planVoyageHeader.getIpaSteve(), 
					 planVoyageHeader.getLsmgobunkerCost(), userDetail.getUserId(),planVoyageHeader.getVoyageNo(), planVoyageHeader.isPreVoyageRequired(), Double.valueOf(planVoyageHeader.getEbAllocation()), Double.valueOf(planVoyageHeader.getEbAllocationWeight()), Double.valueOf(planVoyageHeader.getWbAllocation()), Double.valueOf(planVoyageHeader.getWbAllocationWeight()), Double.valueOf(planVoyageHeader.getNbAllocation()), Double.valueOf(planVoyageHeader.getNbAllocationWeight()), Double.valueOf(planVoyageHeader.getSbAllocation()), Double.valueOf(planVoyageHeader.getSbAllocationWeight()), planVoyageHeader.getVoyageId() };
			// FOR LOG
			UserLog userLog = userlogDao.userLogForUpdate(oldVoyageHeader, planVoyageHeader, planVoyageHeader.getVoyageId(), userDetail.getUserId());
			auditLogDao.auditLogForUpdate(oldVoyageHeader, planVoyageHeader, userLog, planVoyageHeader.getVoyageId());
			jdbcTemplate.update(PlanVoyageQueryUtil.UPDATE_VOYAGE_HEADER, hdrParams);

			//Voyage Detail Updation blocked for closed voyages
			boolean voyageClosedCheck = checkVoyageClosed(planVoyageHeader.getVoyageId());
			 if (!voyageClosedCheck) {
			
			// FOR LOG
			List<VoyagePortBean> voyageDtl = jdbcTemplate.query(PlanVoyageQueryUtil.GET_PLAN_VOYAGE_DTL,
					new Object[] { planVoyageHeader.getVoyageId() }, new BeanPropertyRowMapper<>(VoyagePortBean.class));
			boolean isPortTobeUpdated = false;
			int portSeqCheck =1;
			for (VoyagePortBean voyagePortBean : voyageDtlList) {
				int count=0;
				count=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.IS_VOYAGE_PORT_AVAILABLE,new Object[]{ planVoyageHeader.getVoyageId(), portSeqCheck, voyagePortBean.getFromPort(), voyagePortBean.getEta(),
						voyagePortBean.getRotationId(),checkIntegerValue(voyagePortBean.getBerthingHour()),checkIntegerValue(voyagePortBean.getBerthingMin()), checkIntegerValue(voyagePortBean.getPortStayHour()), checkIntegerValue(voyagePortBean.getPortStayMin()),
						checkIntegerValue(voyagePortBean.getPortStayContHour()), voyagePortBean.getSpeed(), checkIntegerValue(voyagePortBean.getSteamingHour()),
						checkIntegerValue(voyagePortBean.getSteamingMin()), checkIntegerValue(voyagePortBean.getSteamingContHour()), voyagePortBean.getToPort(),
						voyagePortBean.getNextVoyage(),voyagePortBean.getOutValue(),voyagePortBean.getZoneValue(),voyagePortBean.getLeg(),voyagePortBean.getVoyage_remarks()},Integer.class);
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
			if(isPortTobeUpdated || voyageDtl.size()!=voyageDtlList.size()){
				for (VoyagePortBean portBean : voyageDtl) {
					if(voyageDtlList.size() == voyageDtl.size()){
						portBean.setDeleteStatus("Deleted by system for update Plan");
					}else{
						portBean.setDeleteStatus("Deleted by user");
					}
					oldPortMap.put(portBean.getFromPort(),portBean.getPortSequence());
					oldPorts+=portBean.getFromPort() +"->";
					userlogDao.userLogForDelete(portBean, planVoyageHeader.getVoyageId(), userDetail.getUserId());
					auditLogDao.auditLogForDelete(portBean, userLog, planVoyageHeader.getVoyageId());
				}
				jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_VOYAGE_PORT_DTL, planVoyageHeader.getVoyageId());
				for (VoyagePortBean voyagePortBean : voyageDtlList) {
				//	if (voyagePortBean.getVoyageId() != null && !voyagePortBean.getVoyageId().isEmpty())
						voyageId = planVoyageHeader.getVoyageId();
					if (voyageId != null && !voyageId.isEmpty() && voyagePortBean.getFromPort() != null && !voyagePortBean.getFromPort().isEmpty()) {
						int[] dtlTypes = new int[] { Types.VARCHAR, Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.INTEGER,Types.INTEGER, Types.INTEGER,
								Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.CHAR,
								Types.INTEGER,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR};
						Object[] dtlParams = new Object[] { planVoyageHeader.getVoyageId(), portSeq, voyagePortBean.getPol(), voyagePortBean.getFromPort(), voyagePortBean.getEta(),
								voyagePortBean.getRotationId(),voyagePortBean.getBerthingHour(),voyagePortBean.getBerthingMin(), voyagePortBean.getPortStayHour(), voyagePortBean.getPortStayMin(),
								voyagePortBean.getPortStayContHour(), voyagePortBean.getSpeed(), voyagePortBean.getSteamingHour(),
								voyagePortBean.getSteamingMin(), voyagePortBean.getSteamingContHour(), voyagePortBean.getToPort(),
								voyagePortBean.getNextVoyage(),voyagePortBean.getOutValue(),voyagePortBean.getZoneValue(),voyagePortBean.getLeg(),voyagePortBean.getVoyage_remarks() };
						jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_PORT_DTL, dtlParams, dtlTypes);
						// FOR LOG
						UserLog userLogs = userlogDao.userLogForInsert(voyagePortBean, voyageId + "", userDetail.getUserId());
						auditLogDao.auditLogForInsert(voyagePortBean, userLogs, null);
					}
					newPortMap.put(voyagePortBean.getFromPort(), portSeq);
					newPorts+=voyagePortBean.getFromPort() +"->";
					portSeq++;

				}
				System.out.println(oldPortMap);
				System.out.println(newPortMap);
				if(oldPorts.length() >0 && newPorts.length() >0){
					oldPorts=oldPorts.substring(0,oldPorts.length()-2);
					newPorts=newPorts.substring(0,newPorts.length()-2);
					int bookingCount=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE,new Object[]{voyageId},Integer.class);
					if(bookingCount >0){
						boolean isUpdateable=updatePortRotation(newPortMap,oldPortMap,voyageId);
						if(!isUpdateable)
							result.setMessage("Old Ports : "+oldPorts+"<br>New Ports : "+newPorts+
									"<br>Please use Shift Booking to change the ports that will reflect in Booking,Transhipment,Loading,Slot Message,Vessel Arrival and Vessel Departure.");
					}
				}
			} 

			 } else {
				result.setMessage("This voyage is closed! Port Rotation changes will not be updated in the voyage");							
			} 
			
//			sendMessage(planVoyageHeader, 1);
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	
	

	@Override
	public PlanVoyageResultBean updatePlanVoyagecoastal(PlanVoyageResultBean planVoyageResultBean) {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		int portSeq = 1;
		String voyageId = "";
		VoyageBean planVoyageHeader = new VoyageBean();
		List<VoyageBean> oldVoyageHeader = new ArrayList<>();
		List<VoyagePortBean> voyageDtlList = new ArrayList<>();
//		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ListMultimap<String, Integer> oldPortMap=ArrayListMultimap.create();
		ListMultimap<String,Integer> newPortMap=ArrayListMultimap.create();
		String oldPorts="";String newPorts="";
		try {
			planVoyageHeader = planVoyageResultBean.getPlanVoyageHeader();
			voyageDtlList = planVoyageResultBean.getVoyageDtlList();
			oldVoyageHeader = jdbcTemplate.query(PlanVoyageQueryUtil.EDIT_VOYAGE_HEADER_DTL, new Object[] { planVoyageHeader.getVoyageId() },
					new BeanPropertyRowMapper<>(VoyageBean.class));

			Object[] hdrParams = new Object[] { planVoyageHeader.getSchStartDate(), planVoyageHeader.getSchEndDate(),
					planVoyageHeader.getMloShortName(), planVoyageHeader.getPortCost(), planVoyageHeader.getHireCost(),
					planVoyageHeader.getAgencyCost(), planVoyageHeader.getMiscCost(), planVoyageHeader.getOtherExpenses(),
					planVoyageHeader.getProformaInsurance(), planVoyageHeader.getFoBunkerCost(), planVoyageHeader.getGobunkerCost(),
					planVoyageHeader.getReasonId(),CommonUtil.convertNullToZero(planVoyageHeader.getProformaDays()),
					CommonUtil.convertNullToZero(planVoyageHeader.getProformaHours()),CommonUtil.convertNullToZero(planVoyageHeader.getProformaMins()),
					 planVoyageHeader.getCharterLiability(),planVoyageHeader.getAwrp(),planVoyageHeader.getAddComm(),planVoyageHeader.getEwri(),
					 planVoyageHeader.getNextsectorId(),planVoyageHeader.getVlsfobunkerCost(),planVoyageHeader.getThcCost(),planVoyageHeader.getIpaSteve(),
					 planVoyageHeader.getLsmgobunkerCost(),"E390",planVoyageHeader.getVoyageNo(), planVoyageHeader.isPreVoyageRequired(), Double.valueOf(0), 
					 Double.valueOf(0), Double.valueOf(0), Double.valueOf(0), Double.valueOf(0), Double.valueOf(0), Double.valueOf(0), Double.valueOf(0), planVoyageHeader.getVoyageId() };
			// FOR LOG
//			UserLog userLog = userlogDao.userLogForUpdate(oldVoyageHeader, planVoyageHeader, planVoyageHeader.getVoyageId(), planVoyageResultBean.getCostalUserId());
//			auditLogDao.auditLogForUpdate(oldVoyageHeader, planVoyageHeader, userLog, planVoyageHeader.getVoyageId());
			jdbcTemplate.update(PlanVoyageQueryUtil.UPDATE_VOYAGE_HEADER, hdrParams);
			// FOR LOG
			List<VoyagePortBean> voyageDtl = jdbcTemplate.query(PlanVoyageQueryUtil.GET_PLAN_VOYAGE_DTL,
					new Object[] { planVoyageHeader.getVoyageId() }, new BeanPropertyRowMapper<>(VoyagePortBean.class));
			for (VoyagePortBean portBean : voyageDtl) {
				if(voyageDtlList.size() == voyageDtl.size()){
					portBean.setDeleteStatus("Deleted by system for update Plan");
				}else{
					portBean.setDeleteStatus("Deleted by user");
				}
				oldPortMap.put(portBean.getFromPort(),portBean.getPortSequence());
				oldPorts+=portBean.getFromPort() +"->";
//				userlogDao.userLogForDelete(portBean, planVoyageHeader.getVoyageId(),  planVoyageResultBean.getCostalUserId());
//				auditLogDao.auditLogForDelete(portBean, userLog, planVoyageHeader.getVoyageId());
			}
			jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_VOYAGE_PORT_DTL, planVoyageHeader.getVoyageId());
			for (VoyagePortBean voyagePortBean : voyageDtlList) {
			//	if (voyagePortBean.getVoyageId() != null && !voyagePortBean.getVoyageId().isEmpty())
					voyageId = planVoyageHeader.getVoyageId();
				if (voyageId != null && !voyageId.isEmpty() && voyagePortBean.getFromPort() != null && !voyagePortBean.getFromPort().isEmpty()) {
					int[] dtlTypes = new int[] { Types.VARCHAR, Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.INTEGER,Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.CHAR,
							Types.INTEGER,Types.DOUBLE,Types.VARCHAR};
					Object[] dtlParams = new Object[] { planVoyageHeader.getVoyageId(), portSeq, voyagePortBean.getPol(), voyagePortBean.getFromPort(), voyagePortBean.getEta(),
							voyagePortBean.getRotationId(),voyagePortBean.getBerthingHour(),voyagePortBean.getBerthingMin(), voyagePortBean.getPortStayHour(), voyagePortBean.getPortStayMin(),
							voyagePortBean.getPortStayContHour(), voyagePortBean.getSpeed(), voyagePortBean.getSteamingHour(),
							voyagePortBean.getSteamingMin(), voyagePortBean.getSteamingContHour(), voyagePortBean.getToPort(),
							voyagePortBean.getNextVoyage(),voyagePortBean.getOutValue(),voyagePortBean.getZoneValue(),voyagePortBean.getLeg() };
					jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_PORT_DTL, dtlParams, dtlTypes);
					// FOR LOG
//					UserLog userLogs = userlogDao.userLogForInsert(voyagePortBean, voyageId + "",  planVoyageResultBean.getCostalUserId());
//					auditLogDao.auditLogForInsert(voyagePortBean, userLogs, null);
				}
				newPortMap.put(voyagePortBean.getFromPort(), portSeq);
				newPorts+=voyagePortBean.getFromPort() +"->";
				portSeq++;

			}
			System.out.println(oldPortMap);
			System.out.println(newPortMap);
			if(oldPorts.length() >0 && newPorts.length() >0){
				oldPorts=oldPorts.substring(0,oldPorts.length()-2);
				newPorts=newPorts.substring(0,newPorts.length()-2);
				int bookingCount=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE,new Object[]{voyageId},Integer.class);
				if(bookingCount >0){
					boolean isUpdateable=updatePortRotation(newPortMap,oldPortMap,voyageId);
					if(!isUpdateable)
						result.setMessage("Old Ports : "+oldPorts+"<br>New Ports : "+newPorts+
								"<br>Please use Shift Booking to change the ports that will reflect in Booking,Transhipment,Loading,Slot Message,Vessel Arrival and Vessel Departure.");
				}
			}
//			sendMessage(planVoyageHeader, 1);
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	

	@Override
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
		        if(!oldPortSeqList.equals(newPortSeqList)){
		        	for(int i=0;i<oldPortSeqList.size();i++){/*
						String updateVoyageSeq = "{call UPDATE_PORT_SEQUENCE(?,?,?,?)}";
						CallableStatement cs = connection.prepareCall(updateVoyageSeq);
						cs.setString(1, voyageId);
						cs.setString(2, port);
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
		    }

		}catch(Exception e){
			e.printStackTrace();
		}
		  return isUpdateable;
	}

	@Override
	public PlanVoyageResultBean deletePlanVoyage(String voyageId) {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		planVoyageResultBean.setSuccess(false);
		try {
			int count=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_BOOKING_COUNT_FOR_VOYAGE,new Object[]{voyageId},Integer.class);
			if(count==0){
				count=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_BUNKER_COUNT_FOR_VOYAGE,new Object[]{voyageId},Integer.class);
				if(count!=0){
					planVoyageResultBean.setMessage("Bunker Request available for this voyage! "+voyageId);
				}
			}else{
				planVoyageResultBean.setMessage("Bookings available for this voyage! "+voyageId);
			}
			if(count==0){
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			VoyageBean voyage = new VoyageBean();
			voyage.setVoyageId(voyageId);
			List<VoyageBean> VoyageBean = getEditVoyageHeader(voyage);
			List<VoyagePortBean> voyageDtl = jdbcTemplate.query(PlanVoyageQueryUtil.GET_PLAN_VOYAGE_DTL, new Object[] { voyageId },
					new BeanPropertyRowMapper<>(VoyagePortBean.class));
			jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_VOYAGE_PORT_DTL, voyageId);
			jdbcTemplate.update(PlanVoyageQueryUtil.UPDATE_PREV_VOYAGE, voyageId,voyageId);
			jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_transhipment_req_header,voyageId, voyageId);

			jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_PLAN_VOYAGE, voyageId);
			jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_BOOKING_REQ_HEADER, voyageId, voyageId);
			UserLog userLog = null;
			for (VoyageBean bean : VoyageBean) {
				userLog = userlogDao.userLogForDelete(bean, voyageId, userDetail.getUserId());
				auditLogDao.auditLogForDelete(bean, userLog, voyageId);
			}
			for (VoyagePortBean portBean : voyageDtl) {
				portBean.setDeleteStatus("Whole voyage deleted by user");
				userlogDao.userLogForDelete(portBean, voyageId, userDetail.getUserId());
				auditLogDao.auditLogForDelete(portBean, userLog, voyageId);
			}
//			VoyageBean voyageBean = new VoyageBean();
//			voyageBean.setVoyageId(voyageId);
//			sendMessage(voyageBean, 2);
			planVoyageResultBean.setSuccess(true);
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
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

	@SuppressWarnings("deprecation")
	@Override
	public PlanVoyageResultBean checkClosedVoyage(VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		int voyageCount = 0;
		String maxVoyageId = "";
		int closedVoyageCount = 0;
		try {
			if (!voyageBean.getVesselCode().isEmpty()) {
				if (voyageBean.getVesselCode().indexOf("-") != -1) {
					voyageBean.setVesselCode(voyageBean.getVesselCode().replace("-", ""));
				}
				voyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.GET_VOYAGE_COUNT, voyageBean.getVesselCode());
				if (voyageCount > 0) {
					Map<String, Object> map = jdbcTemplate.queryForMap(PlanVoyageQueryUtil.GET_MAX_VOYAGE_ID, voyageBean.getVesselCode(),
							voyageBean.getVesselCode());
					if (map.get("voyage_id") != null) {
						maxVoyageId = map.get("voyage_id").toString();
						closedVoyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_CLOSED_VOYAGE, maxVoyageId);
					}
					if (closedVoyageCount > 0) {
						planVoyageResultBean.setSuccess(true);
					} else {
						planVoyageResultBean.setMessage(maxVoyageId);
					}

				} else {
					planVoyageResultBean.setSuccess(true);
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;

	}

	@Override
	public List<VoyageBean> getTerminalList() throws Exception {
		List<VoyageBean> terminalList = new ArrayList<>();
		try {
			terminalList = jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_TERMINAL_FOR_PORT, new BeanPropertyRowMapper<>(VoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return terminalList;
	}

	@Override
	public List<VoyageBean> getMloList() throws Exception {
		List<VoyageBean> mloShortNameList = new ArrayList<>();
		try {
			mloShortNameList = jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_MLO_SHORT_NAME, new BeanPropertyRowMapper<>(VoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mloShortNameList;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean checkCharterHireDate(String schhStartDate, String schEndDate, String vesselCode) {
		boolean isValidDate = false;
		int startCount = 0,endCount=0;
		String vesselType="";
		String charterHireCode ="";
		String fromDate="",toDate="";
		int count =0;
		try {
			vesselType=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_VESSEL_TYPE,new Object[]{vesselCode},String.class);
			if(vesselType.equalsIgnoreCase("S") || vesselType.equalsIgnoreCase("O") || vesselType.equalsIgnoreCase("C") ||
					vesselType.equalsIgnoreCase("R") || vesselType.equalsIgnoreCase("J") || vesselType.equalsIgnoreCase("V")){
				
			
				charterHireCode = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_CHARTER_CODE, new Object[] { vesselCode }, String.class);

				if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(charterHireCode))) {
					
					List<Map<String, Object>> checkCharterDtlDates = jdbcTemplate.queryForList(PlanVoyageQueryUtil.checkCharterDtlDates, charterHireCode);
					
					for (Map<String, Object> row : checkCharterDtlDates) {
						count = Integer.parseInt(String.valueOf(row.get("cnt")));
					}

					if(count > 0){
					List<Map<String, Object>> charterHireDates = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_CHARTERhIRE_DATES, charterHireCode);
					for (Map<String, Object> row : charterHireDates) {
						fromDate = row.get("fromDate").toString();
						toDate = row.get("toDate").toString();
					}

					if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(fromDate)) && !"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(toDate))) {

						if ((convertStringToDate(schhStartDate).after(convertStringToDate(fromDate)) ||
								 convertStringToDate(schhStartDate).equals(convertStringToDate(fromDate))) 
								&& (convertStringToDate(toDate).after(convertStringToDate(schEndDate)) ||
							 convertStringToDate(toDate).equals(convertStringToDate(schEndDate)))) {
							isValidDate = true;
						}

					}else {
						isValidDate = false;
					}
					}else if(count==0){
						
						 startCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_CHARTER_HIRE_DATE, vesselCode,vesselType, schhStartDate);
					 	endCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_CHARTER_HIRE_DATE, vesselCode,vesselType, schEndDate);
						if (startCount > 0 && endCount >0){
							isValidDate = true;
						} else {
							isValidDate = false;
						}
					}
				} else {
					isValidDate = false;
				}

		 	
			}else{
				isValidDate = true;
			}
			
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValidDate;
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean checkInsuranceDate(String schhStartDate, String schEndDate, String vesselCode) {
		boolean isValidDate = false;
		int count = 0;
		String vesselType="";
		try {
			vesselType=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.SELECT_VESSEL_TYPE,new Object[]{vesselCode},String.class);
			if(vesselType.equalsIgnoreCase("O") || vesselType.equalsIgnoreCase("S") || vesselType.equalsIgnoreCase("R") ||
					vesselType.equalsIgnoreCase("U") || vesselType.equalsIgnoreCase("V") || vesselType.equalsIgnoreCase("C")){
				count = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_INSURANCE_DATE_NEW, vesselCode, vesselCode, schhStartDate, schEndDate);
				if (count > 0) {
					isValidDate = true;
				}
			} else {
				isValidDate = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValidDate;
	}
	
	public Date convertStringToDate(String dateString) {
		Date formatteddate = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		try {
			System.out.println(dateString);
			formatteddate = formatter.parse(dateString);
			System.out.println(formatteddate);
		} catch (Exception ex) {
			System.out.println(ex);
		}
		return formatteddate;
	}


	@SuppressWarnings("deprecation")
	@Override
	public boolean checkInsurancePIDate(String schhStartDate, String schEndDate, String vesselCode) {
		boolean isValidDate = false;
		int count = 0;
		try {
			count = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_INSURANCE_CL_DATE, vesselCode, schhStartDate, schEndDate);
			if (count > 0)
				isValidDate = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isValidDate;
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
	public List<SelectivityBean> getCustomerList() {
		List<SelectivityBean> customerList=new ArrayList<>();
		try{
			customerList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_CUSTOMER_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return customerList;
		}

	@Override
	public List<SelectivityBean> getPolList() {
		List<SelectivityBean> polList =new ArrayList<>();
		try{
			polList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_POL_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return polList;
	}

	@Override
	public boolean saveVoyagePriority(PlanVoyageResultBean planVoyageResultBean,String userId) {
		boolean result=false;
		String allocType="";
		try{
			VoyageBean planVoyageHeader =planVoyageResultBean.getPlanVoyageHeader();
			allocType=planVoyageResultBean.getAllocationType();
			List<PriorityAllocation> priorityList=planVoyageResultBean.getPriorityTab();
				jdbcTemplate.update(PlanVoyageQueryUtil.DELETE_VOYAGE_SERVICE_ALLOCATION,planVoyageHeader.getVoyageId(),allocType);
			for(PriorityAllocation objPriority : priorityList){
				int [] types=new int[]{Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,
						Types.INTEGER,Types.INTEGER,Types.INTEGER,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.NUMERIC,Types.NUMERIC,Types.NUMERIC,Types.NUMERIC,Types.NUMERIC,Types.NUMERIC,Types.NUMERIC,Types.NUMERIC};
				Object [] params =new Object[]{planVoyageHeader.getVoyageId(),objPriority.getCustomerCode(),
						objPriority.getPol(),objPriority.getTotalTeus(),objPriority.getWeight(),
						objPriority.getPercentage(),userId,allocType,planVoyageResultBean.getVesFromDate(),planVoyageResultBean.getVesToDate(),planVoyageResultBean.getEbAllocation(),planVoyageResultBean.getWbAllocation(),planVoyageResultBean.getNbAllocation(),planVoyageResultBean.getSbAllocation(),planVoyageResultBean.getEbAllocationWeight(),planVoyageResultBean.getWbAllocationWeight(),planVoyageResultBean.getNbAllocationWeight(),planVoyageResultBean.getSbAllocationWeight()};
				jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_SERVICE_ALLOCATION,params,types);
			}

			result=true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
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
	public List<SelectivityBean> getJvPartnerList() {
		List<SelectivityBean> jvPartnerList=new ArrayList<>();
		try{
			jvPartnerList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_JV_PARTNER_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return jvPartnerList;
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
	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean) {
		List<PriorityAllocation> priorityList=new ArrayList<>();
		try{
			priorityList = jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_PRIORITY_ALLOCATION_LIST,new Object[]{voyageBean.getSectorId(),voyageBean.getVesselCode()},new BeanPropertyRowMapper<>(PriorityAllocation.class));
		}catch(Exception e){

		}
		return priorityList;
	}

	@Override
	public boolean checkServiceExist(VoyageBean voyageBean, String companyCode) {
		boolean result=false;int count=0;
		try{
			 count=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_SERVICE_EXIST,new Object[]{companyCode,voyageBean.getSectorId()},Integer.class);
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
	public List<SelectivityBean> getVesselListForAccounts(String formCode, VoyageBean voyageBean,String userId) {
		// TODO Auto-generated method stub
		List<SelectivityBean> vesselList=new ArrayList<>();
		try{
		vesselList=jdbcTemplate.query(PlanVoyageQueryUtil.GET_ALL_VESSEL,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return vesselList;
	}

	@Override
	public List<SelectivityBean> getActivityTypesForAccounts(VoyageBean voyageBean,String userId) {
		List<SelectivityBean> activityTypes = new ArrayList<>();
		try {
			activityTypes=jdbcTemplate.query(PlanVoyageQueryUtil.GET_ALL_ACTIVITY_TYPES,new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return activityTypes;
	}

	@Override
	public synchronized boolean saveVoyageCreationHeader(PlanVoyageResultBean planVoyageResultBean) {
		boolean result = false;
		VoyageBean planVoyageHeader = new VoyageBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			planVoyageHeader = planVoyageResultBean.getPlanVoyageHeader();
				if (planVoyageHeader.getVesselCode() != null && planVoyageHeader.getVoyageId() != null && planVoyageHeader.getSectorId() != null
						&& planVoyageHeader.getActivityCode() != null) {
					Object[] headerParams = new Object[] { planVoyageHeader.getVoyageId(), planVoyageHeader.getVesselCode(),
							planVoyageHeader.getSectorId(), planVoyageHeader.getSchStartDate(), planVoyageHeader.getSchEndDate(),
							planVoyageHeader.getActivityCode(), planVoyageHeader.getVesselType(), userDetails.getUserId(), userDetails.getCompanyCode(),
							prevVoyage(planVoyageHeader ), planVoyageHeader.getMloShortName(),
							planVoyageHeader.getPortCost(), planVoyageHeader.getHireCost(), planVoyageHeader.getAgencyCost(),
							planVoyageHeader.getMiscCost(), planVoyageHeader.getOtherExpenses(), planVoyageHeader.getProformaInsurance(),
							planVoyageHeader.getFoBunkerCost(), planVoyageHeader.getGobunkerCost(), planVoyageHeader.getReasonId(),planVoyageHeader.getProformaDays(),
							CommonUtil.convertNullToZero(planVoyageHeader.getProformaHours()),CommonUtil.convertNullToZero(planVoyageHeader.getProformaMins()),
							planVoyageHeader.getCharterLiability(),planVoyageHeader.getAwrp(),planVoyageHeader.getAddComm(),planVoyageHeader.getEwri(),planVoyageHeader.getVlsfobunkerCost(),planVoyageHeader.getThcCost(),planVoyageHeader.getLsmgobunkerCost()
					};
					int[] headerTypes = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER,
							Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
							Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};
					jdbcTemplate.update(PlanVoyageQueryUtil.INSERT_VOYAGE_HEADER, headerParams, headerTypes);
					
					// FOR LOG
					UserLog userLog = userlogDao.userLogForInsert(planVoyageHeader, planVoyageHeader.getVoyageId() + "", userDetails.getUserId());
					auditLogDao.auditLogForInsert(planVoyageHeader, userLog, null);
					result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@SuppressWarnings({ "unused", "deprecation" })
	@Override
	public boolean checkVoyageExist(VoyageBean planVoyageHeader) {
		boolean result=false;
		try{
			int voyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_VOYAGE, planVoyageHeader.getVoyageId());
			if(voyageCount>0){
				result=true;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean checkVesselExist(VoyageBean planVoyageHeader) {
		boolean result=false;String vesselCode="";
		try{
		if(planVoyageHeader.getVoyageId().indexOf("-") !=-1){
			String voyageId[]=planVoyageHeader.getVoyageId().split("-");
			vesselCode=voyageId[0];
		}
		if(!vesselCode.isEmpty()){
			int voyageCount = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.CHECK_VESSEL_CODE, vesselCode);
			if(voyageCount>0){
				result=true;
			}
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<SelectivityBean> getAllServiceList() {
		List<SelectivityBean> serviceList=new ArrayList<>();
		try{
			serviceList=jdbcTemplate.query(PlanVoyageQueryUtil.SELECT_ALL_SERVICE,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public PlanVoyageResultBean checkVesselVoyage(VoyageBean voyageBean) {
		PlanVoyageResultBean planVoyageResultBean=new PlanVoyageResultBean();
		try{
			int vesselCount=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_VESSEL_CODE,new Object[]{voyageBean.getVesselCode()},Integer.class);
			int voyageCount=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_VOYAGE,new Object[]{voyageBean.getVoyageId()},Integer.class);
			int vesselActive=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_VESSEL_ACTIVE,new Object[]{voyageBean.getVesselCode()},Integer.class);
			int vesselServiceCount=jdbcTemplate.queryForObject(PlanVoyageQueryUtil.CHECK_VESSEL_SERVICE_CODE,new Object[]{voyageBean.getSectorId(),voyageBean.getVesselCode()},Integer.class);
			if(vesselCount ==0){
				planVoyageResultBean.setMessage("Vessel Not exist in feedertech");
			}else if(voyageCount>0){
				planVoyageResultBean.setMessage("Voyage already created in feedertech");
			}else if(vesselActive ==0){
				planVoyageResultBean.setMessage("Vessel is not in active mode in feedertech");
			}else if(vesselServiceCount ==0){
				planVoyageResultBean.setMessage("Vessel and service are not mapped in feedertech");
			}else{
				planVoyageResultBean.setSuccess(true);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}

	@Override
	public List<VoyageBean> getVesselListWithOutThirdParty(String formCode,String userId) throws Exception {
		List<VoyageBean> voyageList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PlanVoyageQueryUtil.GET_VESSEL_LIST_WOT, new Object[] { formCode, userId,formCode, userId });
			for (Map<String, Object> row : rows) {
				VoyageBean voyageBean = new VoyageBean();
				if (row.get("vessel_code") != null)
					voyageBean.setId(row.get("vessel_code").toString());
				if (row.get("vessel_name") != null)
					voyageBean.setText(row.get("vessel_name").toString());
				if (row.get("vessel_speed") != null)
					voyageBean.setSpeed(row.get("vessel_speed").toString());
				if (row.get("flag") != null)
					voyageBean.setVesselType(row.get("flag").toString());
				voyageList.add(voyageBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return voyageList;
	}



	@Override
	public List<SelectivityBean> getsectorList() throws CustomException {
		
		List<SelectivityBean> sectorList = new ArrayList<>();
		
		try{
			
			
			sectorList = jdbcTemplate.query(PlanVoyageQueryUtil.sector_id,new BeanPropertyRowMapper<>(SelectivityBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return sectorList;
	}
	
	
	@Override
	public List<PreVoyageEstimationBean> getPreVoyageEstiDetails(String vesselCode,String voyageNo) throws CustomException {
		
		List<PreVoyageEstimationBean> sectorList1 = new ArrayList<>();
		
		try{
			
			
			sectorList1 = jdbcTemplate.query(PlanVoyageQueryUtil.getPreVoyageEstimation, new Object[] { voyageNo },new BeanPropertyRowMapper<>(PreVoyageEstimationBean.class));
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
 		return sectorList1;
	}



	@Override
	public VoyageBean checkprojectDeclaration(String vesselCode, String sectorId) throws Exception {
		
		VoyageBean bean = new VoyageBean();
		
		try{
			
		int i = jdbcTemplate.queryForInt(PlanVoyageQueryUtil.Check_project_declaration_count ,vesselCode,sectorId);
			
		if(i == 0){
			bean.setProjectDecCount(i);
			bean.setMessage("The proforma values are not filled in project declaration for this vessel/service combination. kindly do the needful immediately");
		}
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
		
		return bean;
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
			check = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_CHECK_YOYAGE_DTL, new Object[] { voyage, voyage,voyage,voyage,voyage }, Boolean.class);
		} catch (Exception e) {
			e.printStackTrace();
			check = false;
		}

		return check;
	}



	@Override
	public PlanVoyageResultBean checkglvoyage(String voyageId) {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		planVoyageResultBean.setSuccess(false);
		try {
			int voyglCount = jdbcTemplate.queryForObject(ScheduleVoyageQueryUtil.GET_VOYAGE_GL_COUNT, new Object[] { voyageId }, Integer.class);
			if (voyglCount == 0) {
				planVoyageResultBean.setSuccess(true);

			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		return planVoyageResultBean;
	}
	
	@Override
	public PlanVoyageResultBean getPreviousVoyage(VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		String prevoyage = "";
		try {
			if (!voyageBean.getVesselCode().equalsIgnoreCase("") && !voyageBean.getSchStartDate().equalsIgnoreCase("")) {
				prevoyage = jdbcTemplate.queryForObject(PlanVoyageQueryUtil.GET_PRE_VOYAGE, new Object[] { voyageBean.getVesselCode(), voyageBean.getSchStartDate() },
						String.class);
				planVoyageResultBean.setPreVoyage(prevoyage);
				planVoyageResultBean.setSuccess(true);
			} else {
				planVoyageResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;

	}



	@Override
	public List<VoyageBean> getDeletePortLsit(PlanVoyageResultBean planVoyageResultBean) {
		List<VoyageBean> priorityList=new ArrayList<>();
		VoyageBean thirdPartyHeader = new VoyageBean();
		try{
			thirdPartyHeader = planVoyageResultBean.getPlanVoyageHeader();
//			String voyageId = thirdPartyHeader.getVesselCode().trim().concat("-"+thirdPartyHeader.getVoyageId());
			String voyageId = thirdPartyHeader.getVoyageId();

			//priorityList=jdbcTemplate.query(PlanVoyageQueryUtil.getPortList,new Object[]{voyageId,voyageId,voyageId,voyageId,voyageId},new BeanPropertyRowMapper<>(VoyageBean.class));
			priorityList=jdbcTemplate.query(PlanVoyageQueryUtil.check_sequence_mismatch,new Object[]{ voyageId },new BeanPropertyRowMapper<>(VoyageBean.class));

		}catch(Exception e){
			e.printStackTrace();
		}
		return priorityList;
	}
	
}
