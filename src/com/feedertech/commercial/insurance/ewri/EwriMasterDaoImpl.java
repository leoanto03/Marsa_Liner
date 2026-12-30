package com.feedertech.commercial.insurance.ewri;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.EWApproval.EWApproval;
import com.feedertech.commercial.insurance.BrokerBean;
import com.feedertech.commercial.insurance.ClubBean;
import com.feedertech.commercial.insurance.InsuranceMasterReportBean;
import com.feedertech.commercial.insurance.InsuranceTypeCLBean;
import com.feedertech.commercial.insurance.InsuranceTypeHMBean;
import com.feedertech.commercial.insurance.InsurerBean;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class EwriMasterDaoImpl implements EwriMasterDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EwriMasterDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

//	@Override
//	public List<EWApproval> getInsuranceMaster(String vesselCode) {
//		List<EWApproval> lInsuranceMasterBean = new ArrayList<EWApproval>();
//		try {
//			lInsuranceMasterBean = jdbcTemplate.query(EwriMasterQueryUtil.GET_INSURANCE_MASTER, new BeanPropertyRowMapper<EWApproval>(EWApproval.class));
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error", e);
//		}
//		return lInsuranceMasterBean;
//	}

	@Override
	public List<EWApproval> getInsuranceMasterList() {
		List<EWApproval> lInsuranceMasterBean = new ArrayList<>();
		try{
			lInsuranceMasterBean = jdbcTemplate.query(EwriMasterQueryUtil.GET_VESSEL_WITH_INSURANCE_LIST,new BeanPropertyRowMapper<>(EWApproval.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return lInsuranceMasterBean;
	}

	@Override
	public boolean deleteInsuranceMaster(Long insuranceMasterId) {
		jdbcTemplate.update(EwriMasterQueryUtil.DELETE_INSURANCE_MASTER, new Object[] { insuranceMasterId });
		return true;
	}

	@Override
	public InsuranceTypeHMBean getInsuranceTypeHM(Long insuranceMasterId) {
		InsuranceTypeHMBean insuranceTypeBean = new InsuranceTypeHMBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(EwriMasterQueryUtil.GET_INSURANCE_TYPE_HM,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				insuranceTypeBean.setInsuranceTypeId(Long.parseLong( row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeBean.setInsuranceMasterId(Long.parseLong( row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeBean.setBrokerCode( row.get("BROKER_CODE").toString());
				insuranceTypeBean.setInsurerCode( row.get("INSURER_CODE").toString());
				insuranceTypeBean.setFromDate((String) row.get("FROM_DATE"));
				insuranceTypeBean.setToDate((String) row.get("TO_DATE"));
				insuranceTypeBean.setValue( Double.parseDouble(row.get("VALUE").toString()));
				insuranceTypeBean.setIncreasedValue(Double.parseDouble(row.get("INCREASED_VALUE").toString()));
				insuranceTypeBean.setRateValue(Double.parseDouble(row.get("RATE_VALUE").toString()));
				insuranceTypeBean.setRateIncreasedValue(Double.parseDouble(row.get("RATE_INCREASED_VALUE").toString()));
				insuranceTypeBean.setRateWarRisk(Double.parseDouble(row.get("RATE_WAR_RISK").toString()));
				insuranceTypeBean.setPremiumValue(Double.parseDouble(row.get("PREMIUM_VALUE").toString()));
				insuranceTypeBean.setPremiumIncreasedValue(Double.parseDouble(row.get("PREMIUM_INCREASED_VALUE").toString()));
				insuranceTypeBean.setPremiumWarRisk(Double.parseDouble(row.get("PREMIUM_WAR_RISK").toString()));
				insuranceTypeBean.setDeductibles(Double.parseDouble(row.get("DEDUCTIBLES").toString()));
				insuranceTypeBean.setMDAD(Double.parseDouble(row.get("MDAD").toString()));
				insuranceTypeBean.setTotal(Double.parseDouble(row.get("TOTAL").toString()));
				 insuranceTypeBean.setVesselSolddate((String) row.get("vessel_sold_date"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceTypeBean;
	}

	@Override
	public Long saveInsuranceMaster(EwriMasterBean objInsuranceMasterBean) {
		//BigDecimal insuranceMasterId = new BigDecimal('0');
		Integer insuranceId = 0;
		Long id = NumberUtils.LONG_ZERO;
		Long insuranceMasterId = NumberUtils.LONG_ZERO;
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(EwriMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
					objInsuranceMasterBean.getVesselCode(), objInsuranceMasterBean.getVesselCode(), objInsuranceMasterBean.getForYear() });
			for (Map<String, Object> row : lRows) {
				insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
			}
			id=insuranceMasterId;
			if (insuranceMasterId == NumberUtils.LONG_ZERO) {
				final String vesselCode = objInsuranceMasterBean.getVesselCode();
				final String ownerType = objInsuranceMasterBean.getOwnerType();
				final String forYear = objInsuranceMasterBean.getForYear();
				KeyHolder keyHolder = new GeneratedKeyHolder();
				insuranceId = jdbcTemplate.queryForInt(EwriMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,vesselCode,forYear});
				id = Long.parseLong(String.valueOf(insuranceId));
				/*jdbcTemplate.update(new PreparedStatementCreator() {
					@Override
					public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
						PreparedStatement ps = connection.prepareStatement(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,
								new String[] { "INSURANCE_MASTER_ID" });
						ps.setString(1, vesselCode);
						ps.setString(2, ownerType);
						ps.setString(3, forYear);
						return ps;
					}
				}, keyHolder);*/
				//insuranceMasterId = ((BigDecimal) keyHolder.getKey()).longValueExact();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return id;
	}

	@Override
	public boolean saveInsuranceTypeHM(EwriMasterBean ewBean, Long insuranceMasterId)throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		InsuranceTypeHMBean insuranceTypeHMBean = ewBean.getInsuranceTypeHMBean();
		try {
			int voyCount = jdbcTemplate.queryForObject(EwriMasterQueryUtil.VOY_COUNT, new Object[] { insuranceMasterId, ewBean.getEwVoyage() }, Integer.class);
			if(voyCount==0){
				Integer rAffected = jdbcTemplate.queryForInt(
						EwriMasterQueryUtil.SAVE_INSURANCE_TYPE_EW,
						new Object[] { insuranceMasterId, Integer.parseInt(insuranceTypeHMBean.getBrokerCode()), Integer.parseInt(insuranceTypeHMBean.getInsurerCode()),
								insuranceTypeHMBean.getFromDate(), insuranceTypeHMBean.getToDate(),
								insuranceTypeHMBean.getValue(), insuranceTypeHMBean.getIncreasedValue(), insuranceTypeHMBean.getRateValue(),
								insuranceTypeHMBean.getRateIncreasedValue(), insuranceTypeHMBean.getRateWarRisk(), insuranceTypeHMBean.getPremiumValue(),
								insuranceTypeHMBean.getPremiumIncreasedValue(), insuranceTypeHMBean.getPremiumWarRisk(),
								insuranceTypeHMBean.getDeductibles(), insuranceTypeHMBean.getMDAD(), insuranceTypeHMBean.getTotal() ,insuranceTypeHMBean.getVesselSolddate(),ewBean.getEwInType(),ewBean.getEwVoyage(),insuranceTypeHMBean.getCalcType(),insuranceTypeHMBean.getNcb(),insuranceTypeHMBean.getLohValue() });
				if (rAffected > 0) {
					isSaved = true;
					UserLog userLog = userlogDao.userLogForInsert(insuranceTypeHMBean, rAffected.toString(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(insuranceTypeHMBean, userLog, null);
				}
			}else{
				System.out.println("insurance - Voyage already exists");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypeHM(EwriMasterBean ewBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		InsuranceTypeHMBean insuranceTypeHMBean = ewBean.getInsuranceTypeHMBean();
		try {
			InsuranceTypeHMBean oldHM = getInsuranceTypeHM(insuranceTypeHMBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(
					EwriMasterQueryUtil.UPDATE_INSURANCE_TYPE_EW,
					new Object[] { Integer.parseInt(insuranceTypeHMBean.getBrokerCode()), Integer.parseInt(insuranceTypeHMBean.getInsurerCode()),
							insuranceTypeHMBean.getFromDate(), insuranceTypeHMBean.getToDate(),
							insuranceTypeHMBean.getValue(), insuranceTypeHMBean.getIncreasedValue(), insuranceTypeHMBean.getRateValue(),
							insuranceTypeHMBean.getRateIncreasedValue(), insuranceTypeHMBean.getRateWarRisk(), insuranceTypeHMBean.getPremiumValue(),
							insuranceTypeHMBean.getPremiumIncreasedValue(), insuranceTypeHMBean.getPremiumWarRisk(),
							insuranceTypeHMBean.getDeductibles(), insuranceTypeHMBean.getMDAD(), insuranceTypeHMBean.getTotal(),insuranceTypeHMBean.getVesselSolddate(),ewBean.getEwInType(),
							insuranceTypeHMBean.getCalcType(),insuranceTypeHMBean.getNcb(),insuranceTypeHMBean.getLohValue(),
							insuranceTypeHMBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldHM, insuranceTypeHMBean, insuranceTypeHMBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHM, insuranceTypeHMBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public boolean checkOverlap(EwriMasterBean ewBean, Long insuranceMasterId) {
		boolean isSaved = false;
		try {
			int voyCount = jdbcTemplate.queryForObject(EwriMasterQueryUtil.OVERLAP_COUNT, new Object[] { insuranceMasterId, ewBean.getInsuranceTypeHMBean().getFromDate(), ewBean.getInsuranceTypeHMBean().getToDate() }, Integer.class);
			if(voyCount==0){
				isSaved = true;		
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}
	
	@Override
	public List<SpcaReportBean> getVesselList() {
		List<SpcaReportBean> vesselLsit = new ArrayList<SpcaReportBean>();
		try {
			vesselLsit = jdbcTemplate.query(EwriMasterQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<SpcaReportBean>(SpcaReportBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<SelectivityBean> getVesselListMinimal() {
		List<SelectivityBean> vesselLsit = new ArrayList<SelectivityBean>();
		try {
			vesselLsit = jdbcTemplate.query(EwriMasterQueryUtil.GET_VESSEL_MINIMAL, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<BrokerBean> getBrokerList() {
		List<BrokerBean> lBrokerBean = new ArrayList<BrokerBean>();
		try {
			lBrokerBean = jdbcTemplate.query(EwriMasterQueryUtil.GET_BROKER_LIST, new BeanPropertyRowMapper<BrokerBean>(BrokerBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lBrokerBean;
	}

	@Override
	public List<InsurerBean> getInsurerList() {
		List<InsurerBean> lInsurerBean = new ArrayList<InsurerBean>();
		try {
			lInsurerBean = jdbcTemplate.query(EwriMasterQueryUtil.GET_INSURER_LIST, new BeanPropertyRowMapper<InsurerBean>(InsurerBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lInsurerBean;
	}

	@Override
	public List<ClubBean> getClubList() {
		List<ClubBean> lClubBean = new ArrayList<ClubBean>();
		try {
			lClubBean = jdbcTemplate.query(EwriMasterQueryUtil.GET_CLUB_LIST, new BeanPropertyRowMapper<ClubBean>(ClubBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lClubBean;
	}

	@Override
	public List<SelectivityBean> getFinancialYearList() {
		List<SelectivityBean> lClubBean = new ArrayList<SelectivityBean>();
		try {
			lClubBean = jdbcTemplate.query(EwriMasterQueryUtil.GET_FINANCIAL_YEAR_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lClubBean;
	}

	@Override
	public EwriMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean) {
		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
		List<InsuranceTypeCLBean> clTypeList = new ArrayList<InsuranceTypeCLBean>();
		String fromDateStr = " and from_date>=";
		String toDateStr = " and to_date<=";
		String vesselCode = "";
		try {
			List<SpcaReportBean> allVesselList = getVesselList();
			if (reportBean.getOwnerType().equalsIgnoreCase("C")) {
				reportBean.setOwnerType("T");
			}
			for (SpcaReportBean spcaReportBean : allVesselList) {
				if (reportBean.getOwnerType() == null || reportBean.getOwnerType().isEmpty()) {
					if (spcaReportBean.getId() != null && !spcaReportBean.getId().isEmpty())
						vesselCode += "'" + spcaReportBean.getId() + "',";
				} else if (spcaReportBean.getVesselFlag().equalsIgnoreCase(reportBean.getOwnerType())) {
					if (spcaReportBean.getId() != null && !spcaReportBean.getId().isEmpty())
						vesselCode += "'" + spcaReportBean.getId() + "',";
				}

			}
			if (vesselCode != null && !vesselCode.isEmpty())
				vesselCode = vesselCode.substring(0, vesselCode.length() - 1);

			if (reportBean.getOwnerType().equalsIgnoreCase("S") || reportBean.getOwnerType().isEmpty()) {
				/* H&M Insurance */
				if (reportBean.getInsuranceType().equals("1") || reportBean.getInsuranceType().isEmpty()) {
					String HMQuery = EwriMasterQueryUtil.SELECT_INSURANCE_TYPE_HM_FOR_REPORT;

					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						HMQuery += "'" + reportBean.getVesselCode() + "')";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							HMQuery += "and hm.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
							
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							HMQuery += "and hm.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setHmTypeList(jdbcTemplate.query(HMQuery, new BeanPropertyRowMapper<InsuranceTypeHMBean>(
								InsuranceTypeHMBean.class)));
					} else {
						HMQuery += vesselCode + ")";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							HMQuery += "and hm.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							HMQuery += "and hm.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setHmTypeList(jdbcTemplate.query(HMQuery, new BeanPropertyRowMapper<InsuranceTypeHMBean>(
								InsuranceTypeHMBean.class)));
					}

				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return insuranceMasterResultBean;
	}

	@Override
	public List<SelectivityBean> getClaimVesselList() {
		List<SelectivityBean> lClaimVessel = new ArrayList<SelectivityBean>();
		try {
			lClaimVessel = jdbcTemplate.query(EwriMasterQueryUtil.GET_CLAIM_VESSEL_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return lClaimVessel;
	}
	
	@Override
	public boolean addInsurerOrBroker(String code,String type) {
		boolean isSuccess = false;
		int count,id = 0;
		try {
			if(type.equals("I")){
				count = jdbcTemplate.queryForObject(EwriMasterQueryUtil.INSURER_COUNT, new Object[] { code }, Integer.class);
				if(count == 0)
					id = jdbcTemplate.update(EwriMasterQueryUtil.INSERT_INSURER, new Object[] { code });
			}else{
				count = jdbcTemplate.queryForObject(EwriMasterQueryUtil.BROKER_COUNT, new Object[] { code }, Integer.class);
				if(count == 0)
					id = jdbcTemplate.update(EwriMasterQueryUtil.INSERT_BROKER, new Object[] { code });
			}
			if (id > 0)
				isSuccess = true;
			else
				isSuccess = false;
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Add Charter Name", e);
		}
		return isSuccess;
	}

	@Override
	public String getBrokerName(String broker) {
		String brokerName ="";
		try{
			String Query =" select broker_code||'-'||broker_name as broker  from insurance_broker_master  where upper(broker_name) like '%' || '"+broker.toUpperCase()+"' || '%' ";
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(Query);
			for (Map<String, Object> row : lRows) {
				brokerName = row.get("broker").toString() ;
			}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in getBrokerName", e);
		}
		return brokerName;
	}
	
	@Override
	public String getInsurerName(String insurer) {
		String brokerName ="";
		try{ 
			String Query =" select INSURER_CODE||'-'||INSURER_NAME as INSURER  from INSURANCE_INSURER_MASTER  where upper(INSURER_NAME) like '%' || '"+insurer.toUpperCase()+"' || '%' ";
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(Query);
			for (Map<String, Object> row : lRows) {
				brokerName = row.get("INSURER").toString() ;
			}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in getInsurerName", e);
		}
		return brokerName;
	}
	
	@Override
	public String getClubrName(String club) {
		String brokerName ="";
		try{ 
			String Query =" select club_code||'-'||club_name as club from insurance_club_master    where upper(club_name) like '%' || '"+club.toUpperCase()+"' || '%' ";
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(Query);
			for (Map<String, Object> row : lRows) {
				brokerName = row.get("club").toString() ;
			}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in club", e);
		}
		return brokerName;
	}

	@Override
	public String getVesselName(String vesselname) {
		String vesselName ="";
		try{ 
			String Query =" select vessel_code  from vessel_master  where upper(vessel_name) like '%' || '"+vesselname+"' || '%' ";
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(Query);
			for (Map<String, Object> row : lRows) {
				vesselName = row.get("vessel_code").toString() ;
			}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselName", e);
		}
		return vesselName;
	}
	
	@Override
	public HashMap<String, String> gevesselList() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EwriMasterQueryUtil.GET_Vesselist);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("vessel_NAME")), String.valueOf(row.get("vessel_CODE")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}
	
	@Override
	public HashMap<String, String> getBrokerMap() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EwriMasterQueryUtil.GET_Broker);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("broker_name")), String.valueOf(row.get("broker_code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}
	
	@Override
	public HashMap<String, String> getInsurerMap() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EwriMasterQueryUtil.GET_Insurer);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("insurer_name")), String.valueOf(row.get("insurer_code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}
	
	@Override
	public HashMap<String, String> getClubMap() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EwriMasterQueryUtil.GET_Club);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("club_name")), String.valueOf(row.get("club_code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public EwriMasterResultBean getFromToDate(String voyageCode){
		EwriMasterResultBean rsBean = new EwriMasterResultBean();
		rsBean.setSuccess(false);
		EwriMasterBean tmp = new EwriMasterBean();
		try{
			InsuranceTypeHMBean bean = new InsuranceTypeHMBean();
			bean= jdbcTemplate.queryForObject(EwriMasterQueryUtil.getFromToDate,new Object[] { voyageCode } ,	new BeanPropertyRowMapper<>(InsuranceTypeHMBean.class));
			tmp.setInsuranceTypeHMBean(bean);
			rsBean.setEwriMasterBean(tmp);
			rsBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public EwriMasterResultBean edit(String ewTypeId){
		EwriMasterResultBean rsBean = new EwriMasterResultBean();
		rsBean.setSuccess(false);
		EwriMasterBean tmp = new EwriMasterBean();
		try{
			InsuranceTypeHMBean bean = new InsuranceTypeHMBean();
			bean= jdbcTemplate.queryForObject(EwriMasterQueryUtil.getEditValues,new Object[] { ewTypeId } ,	new BeanPropertyRowMapper<>(InsuranceTypeHMBean.class));
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EwriMasterQueryUtil.get_hdr_details,bean.getInsuranceTypeId() );
			for (Map<String, Object> row : rows) {
				tmp.setEwVoyage(row.get("ewVoyage").toString());
				tmp.setEwInType(row.get("ewintype").toString());
				tmp.setVesselCode(row.get("vessel").toString());
				tmp.setForYear(row.get("for_year").toString());
			}
			
			tmp.setInsuranceTypeHMBean(bean);
			tmp.setEwVoyage(bean.getEwVoyage());
			rsBean.setEwriMasterBean(tmp);
			rsBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}
	
}

