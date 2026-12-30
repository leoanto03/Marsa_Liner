package com.feedertech.commercial.insurance;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.insurance.lohapproval.LohApproval;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class InsuranceMasterDaoImpl implements InsuranceMasterDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InsuranceMasterDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<InsuranceMasterBean> getInsuranceMaster(String vesselCode) {
		List<InsuranceMasterBean> lInsuranceMasterBean = new ArrayList<>();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER, new Object[] { vesselCode });
			for (Map<String, Object> row : lRows) {
				InsuranceMasterBean insuranceMasterBean = new InsuranceMasterBean();
				insuranceMasterBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
				insuranceMasterBean.setOwnerType((String) row.get("OWNER_TYPE"));
				insuranceMasterBean.setVesselCode((String) row.get("VESSEL_CODE"));
				insuranceMasterBean.setForYear((String) row.get("FOR_YEAR"));
				lInsuranceMasterBean.add(insuranceMasterBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lInsuranceMasterBean;
	}

	@Override
	public InsuranceMasterOtBean getInsuranceMasterOt(Long insuranceMasterId) {
		InsuranceMasterOtBean insuranceMasterOtBean = new InsuranceMasterOtBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_OT,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				insuranceMasterOtBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
				insuranceMasterOtBean.setName((String) row.get("NAME"));
				insuranceMasterOtBean.setBrokerCode( row.get("BROKER_CODE").toString());
				insuranceMasterOtBean.setInsurerCode( row.get("INSURER_CODE").toString());
				insuranceMasterOtBean.setFromDate((String) row.get("FROM_DATE"));
				insuranceMasterOtBean.setToDate((String) row.get("TO_DATE"));
				insuranceMasterOtBean.setPremium(Double.parseDouble( row.get("PREMIUM").toString()));
				insuranceMasterOtBean.setRemarksWithCalc((String) row.get("REMARKS_WITH_CALC"));
				insuranceMasterOtBean.setBrokerName((String) row.get("BROKER_NAME"));
				insuranceMasterOtBean.setInsurerName((String) row.get("INSURER_NAME"));
				String allocationTypeCode = (String) row.get("ALLOCATION_TYPE_CODE");
				if (allocationTypeCode.equalsIgnoreCase("TU")) {
					insuranceMasterOtBean.setAllocationTypeName(CommonUtil.getThirdPartyAllocationTypeList().get(0).getAllocationTypeName());
				} else if (allocationTypeCode.equalsIgnoreCase("VY")) {
					insuranceMasterOtBean.setAllocationTypeName(CommonUtil.getThirdPartyAllocationTypeList().get(1).getAllocationTypeName());
				} else if (allocationTypeCode.equalsIgnoreCase("MN")) {
					insuranceMasterOtBean.setAllocationTypeName(CommonUtil.getThirdPartyAllocationTypeList().get(2).getAllocationTypeName());
				}
				insuranceMasterOtBean.setAllocationTypeCode(allocationTypeCode);
				insuranceMasterOtBean.setNoOfAllocation( Double.parseDouble(row.get("NO_OF_ALLOCATION").toString()));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceMasterOtBean;
	}

	@Override
	public List<InsuranceMasterBean> getInsuranceMasterList() {
		List<InsuranceMasterBean> lInsuranceMasterBean = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_VESSEL_WITH_INSURANCE_LIST);
		for (Map<String, Object> row : rows) {
			InsuranceMasterBean insuranceMasterBean = new InsuranceMasterBean();
			//insuranceMasterBean.setInsuranceMasterId(Long.parseLong(row.get("insuranceMasterId").toString()));
			insuranceMasterBean.setVesselCode((String) row.get("VESSEL_CODE"));
			insuranceMasterBean.setOwnerType((String) row.get("OWNER_TYPE"));
			insuranceMasterBean.setVesselName((String) row.get("vessel"));
			if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.THIRDPARTY_VSL_CODE)) {
				insuranceMasterBean.setOwnerName(CommonUtil.THIRDPARTY_VSL_NAME);
			} else if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.OWNED_VSL_CODE)) {
				insuranceMasterBean.setOwnerName(CommonUtil.OWNED_VSL_NAME);
			} else if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.CHARTERED_OUT)) {
				insuranceMasterBean.setOwnerName(CommonUtil.CHARTERED_OUT_NAME);
			} else if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.CHARTERED_GFS)) {
				insuranceMasterBean.setOwnerName(CommonUtil.CHARTERED_GFS_NAME);
			} else if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.CHARTERED_JV)) {
				insuranceMasterBean.setOwnerName(CommonUtil.CHARTERED_JV_NAME);
			} else if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.OWNERS_TRADING)) {
				insuranceMasterBean.setOwnerName(CommonUtil.OWNERS_TRADING_NAME);
			} else if (insuranceMasterBean.getOwnerType().equalsIgnoreCase(CommonUtil.OWNERS_THIRDPARTY)) {
				insuranceMasterBean.setOwnerName(CommonUtil.OWNERS_THIRDPARTY_NAME);
			}
			lInsuranceMasterBean.add(insuranceMasterBean);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0137","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lInsuranceMasterBean;
	}

	@Override
	public List<InsuranceMasterOtBean> getInsuranceMasterOtList() {
		List<InsuranceMasterOtBean> lInsuranceMasterBean = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_OT_LIST);
		for (Map<String, Object> row : rows) {
			InsuranceMasterOtBean insuranceMasterOtBean = new InsuranceMasterOtBean();
			insuranceMasterOtBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
			insuranceMasterOtBean.setName((String) row.get("NAME"));
			insuranceMasterOtBean.setFromDate((String) row.get("FROM_DATE"));
			insuranceMasterOtBean.setToDate((String) row.get("TO_DATE"));
			lInsuranceMasterBean.add(insuranceMasterOtBean);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0301","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lInsuranceMasterBean;
	}

	@Override
	public Long saveInsuranceMasterOt(InsuranceMasterOtBean objInsuranceMasterOtBean) {
		Long insuranceMasterId = NumberUtils.LONG_ZERO;
		Integer masterId;
		try {

			/*final String brokerCode = objInsuranceMasterOtBean.getBrokerCode();
			final String insurerCode = objInsuranceMasterOtBean.getInsurerCode();
			final java.sql.Date fromDate = java.sql.Date.valueOf(objInsuranceMasterOtBean.getFromDate());
			final java.sql.Date toDate = java.sql.Date.valueOf(objInsuranceMasterOtBean.getToDate());
			final Double premium = objInsuranceMasterOtBean.getPremium();
			final String name = objInsuranceMasterOtBean.getName();
			final String remarksWithCalc = objInsuranceMasterOtBean.getRemarksWithCalc();
			final String allocationTypeCode = objInsuranceMasterOtBean.getAllocationTypeCode();
			final BigDecimal noOfAllocation = objInsuranceMasterOtBean.getNoOfAllocation();*/
			masterId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER_OT,new Object[] { Integer.parseInt(objInsuranceMasterOtBean.getBrokerCode()),Integer.parseInt(objInsuranceMasterOtBean.getInsurerCode()),objInsuranceMasterOtBean.getFromDate(),objInsuranceMasterOtBean.getToDate(),objInsuranceMasterOtBean.getPremium(),objInsuranceMasterOtBean.getName(),objInsuranceMasterOtBean.getRemarksWithCalc(),objInsuranceMasterOtBean.getAllocationTypeCode(),objInsuranceMasterOtBean.getNoOfAllocation()});
			insuranceMasterId = Long.parseLong(masterId.toString());
			/*KeyHolder keyHolder = new GeneratedKeyHolder();
			jdbcTemplate.update(new PreparedStatementCreator() {
				@Override
				public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
					PreparedStatement ps = connection.prepareStatement(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER_OT,
							new String[] { "INSURANCE_MASTER_ID" });
					ps.setString(1, brokerCode);
					ps.setString(2, insurerCode);
					ps.setDate(3, fromDate);
					ps.setDate(4, toDate);
					ps.setDouble(5, premium);
					ps.setString(6, name);
					ps.setString(7, remarksWithCalc);
					ps.setString(8, allocationTypeCode);
					ps.setBigDecimal(9, noOfAllocation);
					return ps;
				}
			}, keyHolder);
			insuranceMasterId = ((BigDecimal) keyHolder.getKey()).longValueExact();*/
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceMasterId;
	}

	@Override
	public int updateInsuranceMasterOt(InsuranceMasterOtBean insuranceMasterOtBean) {
		int rowsAffected = 0;
		try {
			rowsAffected = jdbcTemplate.update(
					InsuranceMasterQueryUtil.UPDATE_INSURANCE_MASTER_OT,
					new Object[] { Integer.parseInt(insuranceMasterOtBean.getBrokerCode()), Integer.parseInt(insuranceMasterOtBean.getInsurerCode()),
							insuranceMasterOtBean.getFromDate(), insuranceMasterOtBean.getToDate(),
							insuranceMasterOtBean.getPremium(), insuranceMasterOtBean.getName(), insuranceMasterOtBean.getRemarksWithCalc(),
							insuranceMasterOtBean.getAllocationTypeCode(), insuranceMasterOtBean.getNoOfAllocation(),
							insuranceMasterOtBean.getInsuranceMasterId() });
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return rowsAffected;
	}

	@Override
	public boolean deleteInsuranceTypes(Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		InsuranceTypeHMBean oldHM = getInsuranceTypeHM(insuranceMasterId);
		InsuranceTypeCLBean oldCL = getInsuranceTypeCL(insuranceMasterId);
		InsuranceTypePIBean oldPI = getInsuranceTypePI(insuranceMasterId);
		List<InsuranceTypeAWRBean> oldAWR = getInsuranceTypeAWR(insuranceMasterId);
		List<InsuranceTypeKNRLOHBean> oldKNR = getInsuranceTypeKNRLOH(insuranceMasterId);
		UserLog userLog = userlogDao.userLogForDelete(oldHM, insuranceMasterId.toString(), userDetails.getUserId());
		auditLogDao.auditLogForDelete(oldHM, userLog, null);
		UserLog userLog1 = userlogDao.userLogForDelete(oldCL, insuranceMasterId.toString(), userDetails.getUserId());
		auditLogDao.auditLogForDelete(oldCL, userLog1, null);
		UserLog userLog2 = userlogDao.userLogForDelete(oldPI, insuranceMasterId.toString(), userDetails.getUserId());
		auditLogDao.auditLogForDelete(oldPI, userLog2, null);
		for(InsuranceTypeAWRBean bean : oldAWR){
			UserLog userLog3 = userlogDao.userLogForDelete(bean, insuranceMasterId.toString(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog3, null);
		}
		for(InsuranceTypeKNRLOHBean bean : oldKNR){
			UserLog userLog4 = userlogDao.userLogForDelete(bean, insuranceMasterId.toString(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog4, null);
		}
		jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_HM, new Object[] { insuranceMasterId });
		jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_CL, new Object[] { insuranceMasterId });
		jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_KNRLOH, new Object[] { insuranceMasterId });
		jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_PI, new Object[] { insuranceMasterId });
		jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_AWR, new Object[] { insuranceMasterId });
		
		return true;
		
	}

	@Override
	public boolean deleteInsuranceMaster(Long insuranceMasterId) {
		jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_MASTER, new Object[] { insuranceMasterId });
		return true;
	}

	@Override
	public boolean deleteInsuranceMasterOt(Long insuranceMasterId) {
		boolean isUpdated = false;
		try {
			int rAffected = jdbcTemplate.update(InsuranceMasterQueryUtil.DELETE_INSURANCE_MASTER_OT, new Object[] { insuranceMasterId });
			if (rAffected > 0) {
				isUpdated = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isUpdated;
	}

	@Override
	public InsuranceTypeHMBean getInsuranceTypeHM(Long insuranceMasterId) {
		InsuranceTypeHMBean insuranceTypeBean = new InsuranceTypeHMBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_HM,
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
	public InsuranceTypeCLBean getInsuranceTypeCL(Long insuranceMasterId) {
		InsuranceTypeCLBean insuranceTypeCLBean = new InsuranceTypeCLBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_CL,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				insuranceTypeCLBean.setInsuranceTypeId(Long.parseLong( row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeCLBean.setInsuranceMasterId(Long.parseLong( row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeCLBean.setBrokerCode(row.get("BROKER_CODE").toString());
				insuranceTypeCLBean.setClubCode((String) row.get("CLUB_CODE"));
				insuranceTypeCLBean.setFromDate((String) row.get("FROM_DATE"));
				insuranceTypeCLBean.setToDate((String) row.get("TO_DATE"));
				insuranceTypeCLBean.setReturnDate((String) row.get("RETURN_DATE"));
				insuranceTypeCLBean.setGrt(Double.parseDouble(row.get("GRT").toString()));
				insuranceTypeCLBean.setNoOfDays(Integer.parseInt(row.get("NO_OF_DAYS").toString()));
				insuranceTypeCLBean.setNoOfCreditDays(Integer.parseInt(row.get("no_of_credit_days").toString()));
				insuranceTypeCLBean.setMinNoOfDays(Integer.parseInt(row.get("MIN_NO_OF_DAYS").toString()));
				insuranceTypeCLBean.setPremiumPNI(Double.parseDouble(row.get("PREMIUM_PNI").toString()));
				insuranceTypeCLBean.setRatePNI(Double.parseDouble(row.get("RATE_PNI").toString()));
				insuranceTypeCLBean.setPremiumDTHHNM(Double.parseDouble(row.get("PREMIUM_DTHHNM").toString()));
				insuranceTypeCLBean.setRateDTHHNM(Double.parseDouble(row.get("RATE_DTHHNM").toString()));
				insuranceTypeCLBean.setValueFDND(Double.parseDouble(row.get("VALUE_FDND").toString()));
				insuranceTypeCLBean.setPremiumFDND(Double.parseDouble(row.get("PREMIUM_FDND").toString()));
				insuranceTypeCLBean.setValueBunker(Double.parseDouble(row.get("VALUE_BUNKER").toString()));
				insuranceTypeCLBean.setRateBunker(Double.parseDouble(row.get("RATE_BUNKER").toString()));
				insuranceTypeCLBean.setPremiumBunker(Double.parseDouble(row.get("PREMIUM_BUNKER").toString()));
				insuranceTypeCLBean.setTotalPremium(Double.parseDouble(row.get("TOTAL_PREMIUM").toString()));
				insuranceTypeCLBean.setPerDayPremium(Double.parseDouble(row.get("PER_DAY_PREMIUM").toString()));
				insuranceTypeCLBean.setPremiumCreditPNI(Double.parseDouble(row.get("premium_credit_pni").toString()));
				insuranceTypeCLBean.setPremiumCreditFDND(Double.parseDouble(row.get("premium_credit_dthhnm").toString()));
				insuranceTypeCLBean.setPremiumCreditDTHHNM(Double.parseDouble(row.get("premium_credit_fdnd").toString()));
				insuranceTypeCLBean.setPremiumCreditBunker(Double.parseDouble(row.get("premium_credit_bunker").toString()));
				insuranceTypeCLBean.setTotalCreditPremium(Double.parseDouble(row.get("total_credit_premium").toString()));
				insuranceTypeCLBean.setPerDayCreditPremium(Double.parseDouble(row.get("per_day_credit_premium").toString()));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
		}
		return insuranceTypeCLBean;
	}

	@Override
	public InsuranceTypePIBean getInsuranceTypePI(Long insuranceMasterId) {
		InsuranceTypePIBean insuranceTypePIBean = new InsuranceTypePIBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_PI,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				insuranceTypePIBean.setInsuranceTypeId(Long.parseLong( row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypePIBean.setInsuranceMasterId(Long.parseLong( row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypePIBean.setBrokerCode( row.get("BROKER_CODE").toString());
				insuranceTypePIBean.setClubCode((String) row.get("CLUB_CODE"));
				insuranceTypePIBean.setFromDate((String) row.get("FROM_DATE"));
				insuranceTypePIBean.setToDate((String) row.get("TO_DATE")); 
				insuranceTypePIBean.setNoOfDays(Integer.parseInt(row.get("NO_OF_DAYS").toString()));
				insuranceTypePIBean.setMinNoOfDays(Integer.parseInt(row.get("MIN_NO_OF_DAYS").toString()));
				insuranceTypePIBean.setGrt(Double.parseDouble(row.get("GRT").toString()));
				insuranceTypePIBean.setRate(Double.parseDouble(row.get("RATE").toString()));
				insuranceTypePIBean.setXsLoss(Double.parseDouble(row.get("XS_LOSS").toString()));
				insuranceTypePIBean.setAdjustment(Double.parseDouble(row.get("ADJUSTMENT").toString()));
				insuranceTypePIBean.setPniPremium(Double.parseDouble(row.get("PNI_PREMIUM").toString()));
				insuranceTypePIBean.setFdndPremium(Double.parseDouble(row.get("FDND_PREMIUM").toString()));
				insuranceTypePIBean.setTotalFdndPniPremium(Double.parseDouble(row.get("TOTAL_FDND_PNI_PREMIUM").toString()));
				insuranceTypePIBean.setCollisionClaims(Double.parseDouble(row.get("COLLISION_CLAIMS").toString()));
				insuranceTypePIBean.setFixednfloatingObjects(Double.parseDouble(row.get("FIXEDNFLOATING_OBJECTS").toString()));
				insuranceTypePIBean.setCargoClaims(Double.parseDouble(row.get("CARGO_CLAIMS").toString()));
				insuranceTypePIBean.setCrewClaims(Double.parseDouble(row.get("CREW_CLAIMS").toString()));
				insuranceTypePIBean.setAllOtherClaims(Double.parseDouble(row.get("ALL_OTHER_CLAIMS").toString()));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceTypePIBean;
	}

	@Override
	public List<InsuranceTypeAWRBean> getInsuranceTypeAWR(Long insuranceMasterId) {
		List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean = new ArrayList<>();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_AWR,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				InsuranceTypeAWRBean insuranceTypeAWRBean = new InsuranceTypeAWRBean();
				insuranceTypeAWRBean.setInsuranceTypeId(Long.parseLong( row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeAWRBean.setInsuranceMasterId(Long.parseLong( row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeAWRBean.setBrokerCode( row.get("BROKER_CODE").toString());
				insuranceTypeAWRBean.setInsurerCode( row.get("INSURER_CODE").toString());
				insuranceTypeAWRBean.setFromDate((String) row.get("FROM_DATE"));
				insuranceTypeAWRBean.setToDate((String) row.get("TO_DATE"));
				insuranceTypeAWRBean.setAllocationTypeCode((String) row.get("ALLOCATION_TYPE_CODE"));
				insuranceTypeAWRBean.setCount(Integer.parseInt(row.get("COUNT").toString()));
				insuranceTypeAWRBean.setPortRotation((String) row.get("PORT_ROTATION"));
				insuranceTypeAWRBean.setPremium(Double.parseDouble(row.get("PREMIUM").toString()));
				insuranceTypeAWRBean.setRemarksWithCalc((String) row.get("REMARKS_WITH_CALC"));
				insuranceTypeAWRBean.setPort((String) row.get("PORT"));
				lInsuranceTypeAWRBean.add(insuranceTypeAWRBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lInsuranceTypeAWRBean;
	}

	@Override
	public List<InsuranceTypeKNRLOHBean> getInsuranceTypeKNRLOH(Long insuranceMasterId) {
		List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean = new ArrayList<>();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_KNRLOH,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				InsuranceTypeKNRLOHBean insuranceTypeKNRLOHBean = new InsuranceTypeKNRLOHBean();
				insuranceTypeKNRLOHBean.setInsuranceTypeId(Long.parseLong( row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeKNRLOHBean.setInsuranceMasterId(Long.parseLong( row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeKNRLOHBean.setBrokerCode( row.get("BROKER_CODE").toString());
				insuranceTypeKNRLOHBean.setInsurerCode(row.get("INSURER_CODE").toString());
				insuranceTypeKNRLOHBean.setFromDate((String) row.get("FROM_DATE"));
				insuranceTypeKNRLOHBean.setToDate((String) row.get("TO_DATE"));
				insuranceTypeKNRLOHBean.setAllocationTypeCode((String) row.get("ALLOCATION_TYPE_CODE"));
				insuranceTypeKNRLOHBean.setCount(Integer.parseInt(row.get("COUNT").toString()));
				insuranceTypeKNRLOHBean.setPortRotation((String) row.get("PORT_ROTATION"));
				insuranceTypeKNRLOHBean.setPort((String) row.get("PORT"));
				insuranceTypeKNRLOHBean.setKnrPremium(Double.parseDouble(row.get("KNR_PREMIUM").toString()));
				insuranceTypeKNRLOHBean.setLohPremium(Double.parseDouble(row.get("LOH_PREMIUM").toString()));
				insuranceTypeKNRLOHBean.setTotalPremium(Double.parseDouble(row.get("TOTAL_PREMIUM").toString()));
				insuranceTypeKNRLOHBean.setRemarksWithCalc((String) row.get("REMARKS_WITH_CALC"));
				lInsuranceTypeKNRLOHBean.add(insuranceTypeKNRLOHBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lInsuranceTypeKNRLOHBean;
	}

	@Override
	public Long saveInsuranceMaster(InsuranceMasterBean objInsuranceMasterBean) {
		//BigDecimal insuranceMasterId = new BigDecimal('0');
		Integer insuranceId = 0;
		Long id = NumberUtils.LONG_ZERO;
		Long insuranceMasterId = NumberUtils.LONG_ZERO;
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
					objInsuranceMasterBean.getVesselCode(), objInsuranceMasterBean.getOwnerType(), objInsuranceMasterBean.getForYear() });
			for (Map<String, Object> row : lRows) {
				insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
			}
			id=insuranceMasterId;
			if (insuranceMasterId == NumberUtils.LONG_ZERO) {
				final String vesselCode = objInsuranceMasterBean.getVesselCode();
				final String ownerType = objInsuranceMasterBean.getOwnerType();
				final String forYear = objInsuranceMasterBean.getForYear();
				KeyHolder keyHolder = new GeneratedKeyHolder();
				insuranceId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,ownerType,forYear});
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
	public boolean saveInsuranceTypeHM(InsuranceTypeHMBean insuranceTypeHMBean, Long insuranceMasterId)throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		try {
			
			Integer rAffected = jdbcTemplate.queryForInt(
					InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_HM,
					new Object[] { insuranceMasterId, Integer.parseInt(insuranceTypeHMBean.getBrokerCode()), Integer.parseInt(insuranceTypeHMBean.getInsurerCode()),
							insuranceTypeHMBean.getFromDate(), insuranceTypeHMBean.getToDate(),
							insuranceTypeHMBean.getValue(), insuranceTypeHMBean.getIncreasedValue(), insuranceTypeHMBean.getRateValue(),
							insuranceTypeHMBean.getRateIncreasedValue(), insuranceTypeHMBean.getRateWarRisk(), insuranceTypeHMBean.getPremiumValue(),
							insuranceTypeHMBean.getPremiumIncreasedValue(), insuranceTypeHMBean.getPremiumWarRisk(),
							insuranceTypeHMBean.getDeductibles(), insuranceTypeHMBean.getMDAD(), insuranceTypeHMBean.getTotal() ,insuranceTypeHMBean.getVesselSolddate()});
			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForInsert(insuranceTypeHMBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(insuranceTypeHMBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypeHM(InsuranceTypeHMBean insuranceTypeHMBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypeHMBean oldHM = getInsuranceTypeHM(insuranceTypeHMBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(
					InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_HM,
					new Object[] { Integer.parseInt(insuranceTypeHMBean.getBrokerCode()), Integer.parseInt(insuranceTypeHMBean.getInsurerCode()),
							insuranceTypeHMBean.getFromDate(), insuranceTypeHMBean.getToDate(),
							insuranceTypeHMBean.getValue(), insuranceTypeHMBean.getIncreasedValue(), insuranceTypeHMBean.getRateValue(),
							insuranceTypeHMBean.getRateIncreasedValue(), insuranceTypeHMBean.getRateWarRisk(), insuranceTypeHMBean.getPremiumValue(),
							insuranceTypeHMBean.getPremiumIncreasedValue(), insuranceTypeHMBean.getPremiumWarRisk(),
							insuranceTypeHMBean.getDeductibles(), insuranceTypeHMBean.getMDAD(), insuranceTypeHMBean.getTotal(),insuranceTypeHMBean.getVesselSolddate(),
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
	public boolean saveInsuranceTypeKNRLOH(final List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean, final Long insuranceMasterId) {
		
		boolean isSaved = false;
		try {

			int[] rAffected = jdbcTemplate.batchUpdate(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_KNRLOH, new BatchPreparedStatementSetter() {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					Integer maxId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.GET_MAX_KNR);
					InsuranceTypeKNRLOHBean insuranceTypeKNRLOHBean = lInsuranceTypeKNRLOHBean.get(i);
					ps.setLong(1, insuranceMasterId);
					ps.setInt(2, Integer.parseInt(insuranceTypeKNRLOHBean.getBrokerCode()));
					ps.setInt(3, Integer.parseInt(insuranceTypeKNRLOHBean.getInsurerCode()));
					ps.setString(4, insuranceTypeKNRLOHBean.getFromDate());
					ps.setString(5, insuranceTypeKNRLOHBean.getToDate());
					ps.setString(6, insuranceTypeKNRLOHBean.getAllocationTypeCode());
					ps.setDouble(7, insuranceTypeKNRLOHBean.getCount());
					ps.setString(8, insuranceTypeKNRLOHBean.getPortRotation());
					ps.setDouble(9, insuranceTypeKNRLOHBean.getKnrPremium());
					ps.setDouble(10, insuranceTypeKNRLOHBean.getLohPremium());
					ps.setDouble(11, insuranceTypeKNRLOHBean.getTotalPremium());
					ps.setString(12, insuranceTypeKNRLOHBean.getRemarksWithCalc());
					ps.setString(13, insuranceTypeKNRLOHBean.getPort());
					//ps.setLong(13, Long.parseLong(maxId.toString()));
					UserLog userLog = userlogDao.userLogForInsert(insuranceTypeKNRLOHBean, maxId.toString(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(insuranceTypeKNRLOHBean, userLog, null);
				}

				@Override
				public int getBatchSize() {
					return lInsuranceTypeKNRLOHBean.size();
				}

			});

			if (rAffected.length > 0) {
				isSaved = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypeKNRLOH(final List<InsuranceTypeKNRLOHBean> lInsuranceTypeKNRLOHBean) {
		
		boolean isSuccess = false;
		try {
			int[] rAffected = jdbcTemplate.batchUpdate(InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_KNRLOH, new BatchPreparedStatementSetter() {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					InsuranceTypeKNRLOHBean insuranceTypeKNRLOHBean = lInsuranceTypeKNRLOHBean.get(i);
					ps.setInt(1, Integer.parseInt(insuranceTypeKNRLOHBean.getBrokerCode()));
					ps.setInt(2, Integer.parseInt(insuranceTypeKNRLOHBean.getInsurerCode()));
					ps.setString(3, insuranceTypeKNRLOHBean.getFromDate());
					ps.setString(4, insuranceTypeKNRLOHBean.getToDate());
					ps.setString(5, insuranceTypeKNRLOHBean.getAllocationTypeCode());
					ps.setDouble(6, insuranceTypeKNRLOHBean.getCount());
					ps.setString(7, insuranceTypeKNRLOHBean.getPortRotation());
					ps.setDouble(8, insuranceTypeKNRLOHBean.getKnrPremium());
					ps.setDouble(9, insuranceTypeKNRLOHBean.getLohPremium());
					ps.setDouble(10, insuranceTypeKNRLOHBean.getTotalPremium());
					ps.setString(11, insuranceTypeKNRLOHBean.getRemarksWithCalc());
					ps.setString(12, insuranceTypeKNRLOHBean.getPort());
					ps.setLong(13, insuranceTypeKNRLOHBean.getInsuranceTypeId());
					List<InsuranceTypeKNRLOHBean> oldBean = getInsuranceTypeKNRLOH(insuranceTypeKNRLOHBean.getInsuranceMasterId());
					for(InsuranceTypeKNRLOHBean bean : oldBean){
						UserLog userLog = userlogDao.userLogForUpdate(bean, insuranceTypeKNRLOHBean, insuranceTypeKNRLOHBean.getInsuranceTypeId().toString(), userDetails.getUserId());
						auditLogDao.auditLogForUpdate(bean, insuranceTypeKNRLOHBean, userLog, null);
					}
				}

				@Override
				public int getBatchSize() {
					return lInsuranceTypeKNRLOHBean.size();
				}

			});

			if (rAffected.length > 0) {
				isSuccess = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public boolean saveInsuranceTypeAWR(final List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean, final Long insuranceMasterId) {
		
		boolean isSaved = false;
		
		try {

			int[] rAffected = jdbcTemplate.batchUpdate(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_AWR, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					Integer maxId = 0;
					maxId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.GET_MAX_AWAR);
					InsuranceTypeAWRBean insuranceTypeAWRBean = lInsuranceTypeAWRBean.get(i);
					ps.setLong(1, insuranceTypeAWRBean.getInsuranceMasterId());
					ps.setInt(2, Integer.parseInt(insuranceTypeAWRBean.getBrokerCode()));
					ps.setInt(3, Integer.parseInt(insuranceTypeAWRBean.getInsurerCode()));
					ps.setString(4, insuranceTypeAWRBean.getFromDate());
					ps.setString(5, insuranceTypeAWRBean.getToDate());
					ps.setString(6, insuranceTypeAWRBean.getAllocationTypeCode());
					ps.setDouble(7, insuranceTypeAWRBean.getCount());
					ps.setString(8, insuranceTypeAWRBean.getPortRotation());
					ps.setDouble(9, insuranceTypeAWRBean.getPremium());
					ps.setString(10, insuranceTypeAWRBean.getRemarksWithCalc());
					ps.setString(11, insuranceTypeAWRBean.getPort());
					//ps.setLong(11, Long.parseLong(maxId.toString()));
						UserLog userLog = userlogDao.userLogForInsert(insuranceTypeAWRBean, maxId.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(insuranceTypeAWRBean, userLog, null);
				}

				@Override
				public int getBatchSize() {
					return lInsuranceTypeAWRBean.size();
				}

			});

			if (rAffected.length > 0) {
				isSaved = true;
				
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypeAWR(final List<InsuranceTypeAWRBean> lInsuranceTypeAWRBean) {
		
		boolean isSaved = false;
		try {
			
			int[] rAffected = jdbcTemplate.batchUpdate(InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_AWR, new BatchPreparedStatementSetter() {
				@Override
				
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					InsuranceTypeAWRBean insuranceTypeAWRBean = lInsuranceTypeAWRBean.get(i);
					ps.setInt(1, Integer.parseInt(insuranceTypeAWRBean.getBrokerCode()));
					ps.setInt(2, Integer.parseInt(insuranceTypeAWRBean.getInsurerCode()));
					ps.setString(3, insuranceTypeAWRBean.getFromDate());
					ps.setString(4, insuranceTypeAWRBean.getToDate());
					ps.setString(5, insuranceTypeAWRBean.getAllocationTypeCode());
					ps.setDouble(6, insuranceTypeAWRBean.getCount());
					ps.setString(7, insuranceTypeAWRBean.getPortRotation());
					ps.setDouble(8, insuranceTypeAWRBean.getPremium());
					ps.setString(9, insuranceTypeAWRBean.getRemarksWithCalc());
					ps.setString(10, insuranceTypeAWRBean.getPort());
					ps.setLong(11, insuranceTypeAWRBean.getInsuranceTypeId());
					
					List<InsuranceTypeAWRBean> oldBean = getInsuranceTypeAWR(insuranceTypeAWRBean.getInsuranceMasterId());
					for(InsuranceTypeAWRBean bean : oldBean){
						UserLog userLog = userlogDao.userLogForUpdate(bean, insuranceTypeAWRBean, insuranceTypeAWRBean.getInsuranceTypeId().toString(), userDetails.getUserId());
						auditLogDao.auditLogForUpdate(bean, insuranceTypeAWRBean, userLog, null);
					}
				}

				@Override
				public int getBatchSize() {
					return lInsuranceTypeAWRBean.size();
				}

			});

			if (rAffected.length > 0) {
				isSaved = true;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean saveInsuranceTypePI(InsuranceTypePIBean insuranceTypePIBean, final Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		try {

			Integer rAffected = jdbcTemplate.queryForInt(
					InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_PI,
					new Object[] { insuranceMasterId, Integer.parseInt(insuranceTypePIBean.getBrokerCode()), insuranceTypePIBean.getClubCode(),
							insuranceTypePIBean.getFromDate(), insuranceTypePIBean.getToDate(), insuranceTypePIBean.getNoOfDays(), insuranceTypePIBean.getMinNoOfDays(),
							insuranceTypePIBean.getGrt(), insuranceTypePIBean.getRate(), insuranceTypePIBean.getXsLoss(),
							insuranceTypePIBean.getAdjustment(), insuranceTypePIBean.getPniPremium(), insuranceTypePIBean.getFdndPremium(),
							insuranceTypePIBean.getTotalFdndPniPremium(), insuranceTypePIBean.getCollisionClaims(),
							insuranceTypePIBean.getFixednfloatingObjects(), insuranceTypePIBean.getCargoClaims(),
							insuranceTypePIBean.getCrewClaims(), insuranceTypePIBean.getAllOtherClaims() });

			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForInsert(insuranceTypePIBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(insuranceTypePIBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypePI(InsuranceTypePIBean insuranceTypePIBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypePIBean oldPI = getInsuranceTypePI(insuranceTypePIBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(
					InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_PI,
					new Object[] { Integer.parseInt(insuranceTypePIBean.getBrokerCode()), insuranceTypePIBean.getClubCode(),
							insuranceTypePIBean.getFromDate(), insuranceTypePIBean.getToDate(), insuranceTypePIBean.getNoOfDays(), insuranceTypePIBean.getMinNoOfDays(),
							insuranceTypePIBean.getGrt(), insuranceTypePIBean.getRate(), insuranceTypePIBean.getXsLoss(),
							insuranceTypePIBean.getAdjustment(), insuranceTypePIBean.getPniPremium(), insuranceTypePIBean.getFdndPremium(),
							insuranceTypePIBean.getTotalFdndPniPremium(), insuranceTypePIBean.getCollisionClaims(),
							insuranceTypePIBean.getFixednfloatingObjects(), insuranceTypePIBean.getCargoClaims(),
							insuranceTypePIBean.getCrewClaims(), insuranceTypePIBean.getAllOtherClaims(), insuranceTypePIBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldPI, insuranceTypePIBean, insuranceTypePIBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldPI, insuranceTypePIBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public boolean saveInsuranceTypeCL(InsuranceTypeCLBean insuranceTypeCLBean, Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		try {

			Integer rAffected = jdbcTemplate.queryForInt(
					InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CL,
					new Object[] { insuranceMasterId, Integer.parseInt(insuranceTypeCLBean.getBrokerCode()), insuranceTypeCLBean.getClubCode(),
							insuranceTypeCLBean.getFromDate(), insuranceTypeCLBean.getToDate(), insuranceTypeCLBean.getReturnDate(),
							insuranceTypeCLBean.getGrt(), insuranceTypeCLBean.getNoOfDays(), insuranceTypeCLBean.getNoOfCreditDays(), insuranceTypeCLBean.getMinNoOfDays(),
							insuranceTypeCLBean.getPremiumPNI(), insuranceTypeCLBean.getRateDTHHNM(), insuranceTypeCLBean.getRatePNI(),
							insuranceTypeCLBean.getPremiumDTHHNM(), insuranceTypeCLBean.getValueFDND(), insuranceTypeCLBean.getPremiumFDND(),
							insuranceTypeCLBean.getValueBunker(), insuranceTypeCLBean.getRateBunker(), insuranceTypeCLBean.getPremiumBunker(),
							insuranceTypeCLBean.getPremiumCreditPNI(), insuranceTypeCLBean.getPremiumCreditFDND(), insuranceTypeCLBean.getPremiumCreditDTHHNM(), insuranceTypeCLBean.getPremiumCreditBunker(),
							insuranceTypeCLBean.getTotalPremium(), insuranceTypeCLBean.getTotalCreditPremium(), insuranceTypeCLBean.getPerDayPremium(), insuranceTypeCLBean.getPerDayCreditPremium() });

			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForInsert(insuranceTypeCLBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(insuranceTypeCLBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypeCL(InsuranceTypeCLBean insuranceTypeCLBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypeCLBean oldBean = getInsuranceTypeCL(insuranceTypeCLBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate
					.update(InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_CL,
							new Object[] { Integer.parseInt(insuranceTypeCLBean.getBrokerCode()), insuranceTypeCLBean.getClubCode(),
									insuranceTypeCLBean.getFromDate(), insuranceTypeCLBean.getToDate(), insuranceTypeCLBean.getReturnDate(),
									insuranceTypeCLBean.getGrt(), insuranceTypeCLBean.getNoOfDays(), insuranceTypeCLBean.getNoOfCreditDays(), insuranceTypeCLBean.getMinNoOfDays(),
									insuranceTypeCLBean.getPremiumPNI(), insuranceTypeCLBean.getRateDTHHNM(), insuranceTypeCLBean.getRatePNI(),
									insuranceTypeCLBean.getPremiumDTHHNM(), insuranceTypeCLBean.getValueFDND(), insuranceTypeCLBean.getPremiumFDND(),
									insuranceTypeCLBean.getValueBunker(), insuranceTypeCLBean.getRateBunker(),
									insuranceTypeCLBean.getPremiumCreditPNI(), insuranceTypeCLBean.getPremiumCreditDTHHNM(), insuranceTypeCLBean.getPremiumCreditFDND(), insuranceTypeCLBean.getPremiumCreditBunker(),
									insuranceTypeCLBean.getPremiumBunker(), insuranceTypeCLBean.getTotalPremium(), insuranceTypeCLBean.getTotalCreditPremium(),
									insuranceTypeCLBean.getPerDayPremium(), insuranceTypeCLBean.getPerDayCreditPremium(), insuranceTypeCLBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, insuranceTypeCLBean, insuranceTypeCLBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, insuranceTypeCLBean, userLog, null);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public List<SpcaReportBean> getVesselList() {
		List<SpcaReportBean> vesselLsit = new ArrayList<>();
		try {
			vesselLsit = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(SpcaReportBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<SelectivityBean> getVesselListMinimal() {
		List<SelectivityBean> vesselLsit = new ArrayList<>();
		try {
			vesselLsit = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_VESSEL_MINIMAL, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in vessel", e);
		}
		return vesselLsit;
	}

	@Override
	public List<BrokerBean> getBrokerList() {
		List<BrokerBean> lBrokerBean = new ArrayList<>();
		try {
			lBrokerBean = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_BROKER_LIST, new BeanPropertyRowMapper<>(BrokerBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3490","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lBrokerBean;
	}

	@Override
	public List<InsurerBean> getInsurerList() {
		List<InsurerBean> lInsurerBean = new ArrayList<>();
		try {
			lInsurerBean = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_INSURER_LIST, new BeanPropertyRowMapper<>(InsurerBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lInsurerBean;
	}

	@Override
	public List<ClubBean> getClubList() {
		List<ClubBean> lClubBean = new ArrayList<>();
		try {
			lClubBean = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_CLUB_LIST, new BeanPropertyRowMapper<>(ClubBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lClubBean;
	}

	@Override
	public List<SelectivityBean> getFinancialYearList() {
		List<SelectivityBean> lClubBean = new ArrayList<>();
		try {
			lClubBean = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_FINANCIAL_YEAR_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return lClubBean;
	}

	@Override
	public InsuranceMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean) {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		List<InsuranceTypeCLBean> clTypeList = new ArrayList<>();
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
					String HMQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_HM_FOR_REPORT;

					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						HMQuery += "'" + reportBean.getVesselCode() + "')";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							HMQuery += "and hm.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
							
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							HMQuery += "and hm.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setHmTypeList(jdbcTemplate.query(HMQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeHMBean.class)));
					} else {
						HMQuery += vesselCode + ")";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							HMQuery += "and hm.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							HMQuery += "and hm.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setHmTypeList(jdbcTemplate.query(HMQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeHMBean.class)));
					}

				}
				/* P&I Insurance */
				if (reportBean.getInsuranceType().equals("2") || reportBean.getInsuranceType().isEmpty()) {
					String PIQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_PI_FOR_REPORT;

					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						PIQuery += "'" + reportBean.getVesselCode() + "')";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							PIQuery +="and pi.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							PIQuery += "and to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}

						insuranceMasterResultBean.setPiTypeList(jdbcTemplate.query(PIQuery, new BeanPropertyRowMapper<>(
								InsuranceTypePIBean.class)));
					} else {
						PIQuery += vesselCode + ")";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							PIQuery += "and pi.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							PIQuery += "and pi.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}

						insuranceMasterResultBean.setPiTypeList(jdbcTemplate.query(PIQuery, new BeanPropertyRowMapper<>(
								InsuranceTypePIBean.class)));
					}
				}
				/* AWR Insurance */
				if (reportBean.getInsuranceType().equals("3") || reportBean.getInsuranceType().isEmpty()) {
					String AWRQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_AWR_FOR_REPORT;

					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						AWRQuery += "'" + reportBean.getVesselCode() + "' )";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							AWRQuery += "and awr.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							AWRQuery += "and awr.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setAwrTypeList(jdbcTemplate.query(AWRQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeAWRBean.class)));
					} else {
						AWRQuery += vesselCode + " )";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							AWRQuery += "and awr.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							AWRQuery += "and awr.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setAwrTypeList(jdbcTemplate.query(AWRQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeAWRBean.class)));
					}
				}
				/* K&R/LOH Insurance */
				if (reportBean.getInsuranceType().equals("4") || reportBean.getInsuranceType().isEmpty()) {
					String KNRQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_KNR_LOH_FOR_REPORT;

					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						KNRQuery += "'" + reportBean.getVesselCode() + "')";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							KNRQuery += "and knr.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							KNRQuery += "and knr.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setKnrlohTypeList(jdbcTemplate.query(KNRQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeKNRLOHBean.class)));
					} else {
						KNRQuery += vesselCode + " )";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							KNRQuery += "and knr.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							KNRQuery += "and knr.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setKnrlohTypeList(jdbcTemplate.query(KNRQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeKNRLOHBean.class)));
					}

				}
				/* LOH Insurance */
				if (reportBean.getInsuranceType().equals("5") || reportBean.getInsuranceType().isEmpty()) {
					String lohQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_LOH_FOR_REPORT;
					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						lohQuery += "'" + reportBean.getVesselCode() + "' )";
						insuranceMasterResultBean.setInsuranceTypeLOHBean(jdbcTemplate.query(lohQuery,
								new BeanPropertyRowMapper<>(InsuranceTypeLOHBean.class)));
					} else {
						lohQuery += vesselCode + " )";
						insuranceMasterResultBean.setInsuranceTypeLOHBean(jdbcTemplate.query(lohQuery,
								new BeanPropertyRowMapper<>(InsuranceTypeLOHBean.class)));
					}

				}
				/* ClassOt Insurance */
				if (reportBean.getInsuranceType().equals("6") || reportBean.getInsuranceType().isEmpty()) {
					String OTQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_CLASS_OT_FOR_REPORT;
					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						OTQuery += "'" + reportBean.getVesselCode() + "' )";
						insuranceMasterResultBean.setInsuranceTypeClassOTBean(jdbcTemplate.query(OTQuery,
								new BeanPropertyRowMapper<>(InsuranceTypeClassOTBean.class)));
					} else {
						OTQuery += vesselCode + " )";
						insuranceMasterResultBean.setInsuranceTypeClassOTBean(jdbcTemplate.query(OTQuery,
								new BeanPropertyRowMapper<>(InsuranceTypeClassOTBean.class)));
					}

				}
				/* ClassT Insurance */
				if (reportBean.getInsuranceType().equals("7") || reportBean.getInsuranceType().isEmpty()) {
					String TQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_CLASS_T_FOR_REPORT;
					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						TQuery += "'" + reportBean.getVesselCode() + "')";
						insuranceMasterResultBean.setInsuranceTypeClassTBean(jdbcTemplate.query(TQuery,
								new BeanPropertyRowMapper<>(InsuranceTypeClassTBean.class)));
					} else {
						TQuery += vesselCode + ")";
						insuranceMasterResultBean.setInsuranceTypeClassTBean(jdbcTemplate.query(TQuery,
								new BeanPropertyRowMapper<>(InsuranceTypeClassTBean.class)));
					}

				}

			}
			if (reportBean.getOwnerType().equalsIgnoreCase("T") || reportBean.getOwnerType().isEmpty()) {
				/* CL Insurance */
				if (reportBean.getInsuranceType().equals("1") || reportBean.getInsuranceType().isEmpty()) {
					String CLQuery = InsuranceMasterQueryUtil.SELECT_INSURANCE_TYPE_CL_FOR_REPORT;

					if (reportBean.getVesselCode() != null && !reportBean.getVesselCode().isEmpty()) {
						CLQuery += "'" + reportBean.getVesselCode() + "' )";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							CLQuery += "and cl.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							CLQuery += "and cl.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setClTypeList(jdbcTemplate.query(CLQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeCLBean.class)));
					} else {
						CLQuery += vesselCode + ")";
						if (reportBean.getFromDate() != null && !reportBean.getFromDate().isEmpty()) {
							CLQuery += "and cl.from_date>="+("to_date('" + reportBean.getFromDate() + "','DD/MM/YYYY')");
						}
						if (reportBean.getToDate() != null && !reportBean.getToDate().isEmpty()) {
							CLQuery += "and cl.to_date<="+("to_date('" + reportBean.getToDate() + "','DD/MM/YYYY')");
						}
						insuranceMasterResultBean.setClTypeList(jdbcTemplate.query(CLQuery, new BeanPropertyRowMapper<>(
								InsuranceTypeCLBean.class)));
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0302","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return insuranceMasterResultBean;
	}

	@Override
	public boolean saveInsuranceTypeLOH(InsuranceTypeLOHBean insuranceTypeLOHBean, Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = false;
		try {

			Integer rAffected = jdbcTemplate.queryForInt(
					InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_LOH,
					new Object[] { insuranceMasterId, insuranceTypeLOHBean.getDailyAmount(), insuranceTypeLOHBean.getNoOfDays(),
							insuranceTypeLOHBean.getRate(), insuranceTypeLOHBean.getSum(), insuranceTypeLOHBean.getPremium() });
			if (rAffected > 0) {
				isSaved = true;
				UserLog userLog = userlogDao.userLogForInsert(insuranceTypeLOHBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(insuranceTypeLOHBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSaved;
	}

	@Override
	public boolean updateInsuranceTypeLOH(InsuranceTypeLOHBean insuranceTypeLOHBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypeLOHBean oldBean = getInsuranceTypeLOH(insuranceTypeLOHBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_LOH,
					new Object[] { insuranceTypeLOHBean.getDailyAmount(), insuranceTypeLOHBean.getNoOfDays(), insuranceTypeLOHBean.getRate(),
							insuranceTypeLOHBean.getSum(), insuranceTypeLOHBean.getPremium(), insuranceTypeLOHBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, insuranceTypeLOHBean, insuranceTypeLOHBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, insuranceTypeLOHBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public InsuranceTypeLOHBean getInsuranceTypeLOH(Long insuranceMasterId) {
		InsuranceTypeLOHBean insuranceTypeLOHBean = new InsuranceTypeLOHBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_LOH,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				insuranceTypeLOHBean.setInsuranceTypeId(Long.parseLong(row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeLOHBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeLOHBean.setDailyAmount(Double.parseDouble(row.get("amount").toString()));
				insuranceTypeLOHBean.setNoOfDays(Integer.parseInt(row.get("NO_OF_DAYS").toString()));
				insuranceTypeLOHBean.setRate(Double.parseDouble(row.get("rate").toString()));
				insuranceTypeLOHBean.setSum(Double.parseDouble(row.get("sum").toString()));
				insuranceTypeLOHBean.setPremium(Double.parseDouble(row.get("premium").toString()));

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceTypeLOHBean;
	}

	@Override
	public boolean saveInsuranceTypeClassOT(InsuranceTypeClassOTBean classOTBean, Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {

			Integer rAffected = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_OT,
					new Object[] { insuranceMasterId, classOTBean.getDailyAmount(), classOTBean.getRate(), classOTBean.getPremium() });
			if (rAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(classOTBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(classOTBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public boolean saveInsuranceTypeClassTWO(InsuranceTypeClassTWOBean classTwoBean, Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {

			Integer rAffected = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_TWO,
					new Object[] { insuranceMasterId, classTwoBean.getDailyAmount(), classTwoBean.getRate(), classTwoBean.getPremium() });
			if (rAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(classTwoBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(classTwoBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@Override
	public boolean saveInsuranceTypeClassT(InsuranceTypeClassTBean classTBean, Long insuranceMasterId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			Integer rAffected = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_T,
					new Object[] { insuranceMasterId, classTBean.getDailyAmount(), classTBean.getRate(), classTBean.getPremium() });
			if (rAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForInsert(classTBean, rAffected.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(classTBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public boolean updateInsuranceTypeClassOT(InsuranceTypeClassOTBean insuranceTypeClassOTBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypeClassOTBean oldBean = getInsuranceTypeClassOT(insuranceTypeClassOTBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(
					InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_CLASS_OT,
					new Object[] { insuranceTypeClassOTBean.getDailyAmount(), insuranceTypeClassOTBean.getRate(),
							insuranceTypeClassOTBean.getPremium(), insuranceTypeClassOTBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, insuranceTypeClassOTBean, insuranceTypeClassOTBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, insuranceTypeClassOTBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	@Override
	public boolean updateInsuranceTypeClassTWO(InsuranceTypeClassTWOBean insuranceTypeClassTWoBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypeClassTWOBean oldBean = getInsuranceTypeClassTWO(insuranceTypeClassTWoBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(
					InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_CLASS_TWO,
					new Object[] { insuranceTypeClassTWoBean.getDailyAmount(), insuranceTypeClassTWoBean.getRate(),
							insuranceTypeClassTWoBean.getPremium(), insuranceTypeClassTWoBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, insuranceTypeClassTWoBean, insuranceTypeClassTWoBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, insuranceTypeClassTWoBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public boolean updateInsuranceTypeClassT(InsuranceTypeClassTBean insuranceTypeClassTBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			InsuranceTypeClassTBean oldBean = getInsuranceTypeClassT(insuranceTypeClassTBean.getInsuranceMasterId());
			int rowsAffected = jdbcTemplate.update(InsuranceMasterQueryUtil.UPDATE_INSURANCE_TYPE_CLASS_T,
					new Object[] { insuranceTypeClassTBean.getDailyAmount(), insuranceTypeClassTBean.getRate(), insuranceTypeClassTBean.getPremium(),
							insuranceTypeClassTBean.getInsuranceTypeId() });
			if (rowsAffected > 0) {
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldBean, insuranceTypeClassTBean, insuranceTypeClassTBean.getInsuranceTypeId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldBean, insuranceTypeClassTBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}

	@Override
	public InsuranceTypeClassOTBean getInsuranceTypeClassOT(Long insuranceMasterId) {
		InsuranceTypeClassOTBean insuranceTypeClassOTBean = new InsuranceTypeClassOTBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_CLASS_OT,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) { 
				insuranceTypeClassOTBean.setInsuranceTypeId(Long.parseLong(row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeClassOTBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeClassOTBean.setDailyAmount(new BigDecimal(Double.toString(Double.parseDouble(row.get("amount").toString()))));
				insuranceTypeClassOTBean.setRate(new BigDecimal(Double.toString(Double.parseDouble(row.get("rate").toString()))));
				insuranceTypeClassOTBean.setPremium(new BigDecimal(Double.toString(Double.parseDouble(row.get("premium").toString()))));

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceTypeClassOTBean;
	}
	
	@Override
	public InsuranceTypeClassTWOBean getInsuranceTypeClassTWO(Long insuranceMasterId) {
		InsuranceTypeClassTWOBean insuranceTypeClassTWOBean = new InsuranceTypeClassTWOBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_CLASS_TWO,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) { 
				insuranceTypeClassTWOBean.setInsuranceTypeId(Long.parseLong(row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeClassTWOBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeClassTWOBean.setDailyAmount(Double.parseDouble(row.get("amount").toString()));
				insuranceTypeClassTWOBean.setRate(Double.parseDouble(row.get("rate").toString()));
				insuranceTypeClassTWOBean.setPremium(Double.parseDouble(row.get("premium").toString()));

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceTypeClassTWOBean;
	}

	@Override
	public InsuranceTypeClassTBean getInsuranceTypeClassT(Long insuranceMasterId) {
		InsuranceTypeClassTBean insuranceTypeClassTBean = new InsuranceTypeClassTBean();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_TYPE_CLASS_T,
					new Object[] { insuranceMasterId });
			for (Map<String, Object> row : lRows) {
				insuranceTypeClassTBean.setInsuranceTypeId(Long.parseLong(row.get("INSURANCE_TYPE_ID").toString()));
				insuranceTypeClassTBean.setInsuranceMasterId(Long.parseLong(row.get("INSURANCE_MASTER_ID").toString()));
				insuranceTypeClassTBean.setDailyAmount(Double.parseDouble(row.get("COST").toString()));
				insuranceTypeClassTBean.setRate(Double.parseDouble(row.get("rate").toString()));
				insuranceTypeClassTBean.setPremium(Double.parseDouble(row.get("premium").toString()));

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return insuranceTypeClassTBean;
	}

	@Override
	public List<SelectivityBean> getClaimVesselList() {
		List<SelectivityBean> lClaimVessel = new ArrayList<>();
		try {
			lClaimVessel = jdbcTemplate.query(InsuranceMasterQueryUtil.GET_CLAIM_VESSEL_LIST, new BeanPropertyRowMapper<>(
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
				count = jdbcTemplate.queryForObject(InsuranceMasterQueryUtil.INSURER_COUNT, new Object[] { code }, Integer.class);
				if(count == 0)
					id = jdbcTemplate.update(InsuranceMasterQueryUtil.INSERT_INSURER, new Object[] { code });
			}else{
				count = jdbcTemplate.queryForObject(InsuranceMasterQueryUtil.BROKER_COUNT, new Object[] { code }, Integer.class);
				if(count == 0)
					id = jdbcTemplate.update(InsuranceMasterQueryUtil.INSERT_BROKER, new Object[] { code });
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
		HashMap<String, String> map = new HashMap<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_Vesselist);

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
		HashMap<String, String> map = new HashMap<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_Broker);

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
		HashMap<String, String> map = new HashMap<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_Insurer);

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
		HashMap<String, String> map = new HashMap<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_Club);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("club_name")), String.valueOf(row.get("club_code")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public String insertUploadData(List<InsuranceTypeHMBean> objlist) {
		String alrtMsg ="";
		Integer value=0;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			for(InsuranceTypeHMBean dtlbean:objlist){
				
				Integer insuranceId = 0;
				Long id = NumberUtils.LONG_ZERO;
				Long insuranceMasterId = NumberUtils.LONG_ZERO;
				try {
					String year= String.valueOf( dtlbean.getYear()).split("\\.")[0];
					List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
							dtlbean.getVesselCode(), dtlbean.getVesselType(), year });
					for (Map<String, Object> row : lRows) {
						insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
					}
					if (insuranceMasterId == NumberUtils.LONG_ZERO) {
						final String vesselCode = dtlbean.getVesselCode();
						final String ownerType = dtlbean.getVesselType();
						final String forYear = String.valueOf(dtlbean.getYear());
						KeyHolder keyHolder = new GeneratedKeyHolder();
						insuranceId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,ownerType,year });
						insuranceMasterId = Long.parseLong(String.valueOf(insuranceId));
				
				}
					
					  value = jdbcTemplate.queryForInt(
							InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_HM,
							new Object[] { insuranceMasterId, Integer.parseInt(dtlbean.getBrokerCode()), Integer.parseInt(dtlbean.getInsurerCode()),
									dtlbean.getFromDate(), dtlbean.getToDate(),
									dtlbean.getValue(), dtlbean.getIncreasedValue(), dtlbean.getRateValue1(),
									dtlbean.getRateIncreasedValue1(), dtlbean.getRateWarRisk1(), dtlbean.getPremiumValue1(),
									dtlbean.getPremiumIncreasedValue1(), dtlbean.getPremiumWarRisk1(),
									dtlbean.getDeductibles(), dtlbean.getMDAD(), dtlbean.getTotal1() ,dtlbean.getVesselSolddate()});
					if (value > 0) {
						
						 UserLog userLog = userlogDao.userLogForInsert(dtlbean, value.toString(), userDetails.getUserId());
					 	auditLogDao.auditLogForInsert(dtlbean, userLog, null);
			}
					
					if (value != 0) {
						alrtMsg = objlist.size() + " Rows uploaded successfully!";
					} else {
						alrtMsg = "File Upload Failed!";
					}
			
			
		}catch (DataAccessException e) {
			//LOGGER.error("Error in insertUploadData", e);
		}
		
	}
			return alrtMsg;	
	}

	@Override
	public String insertClassUploadData(List<InsuranceTypeClassOTBean> objlist) {
 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String alert ="";
			String alrtMsg ="";
			Integer value=0;
			
			for(InsuranceTypeClassOTBean dtlbean:objlist){
				
				Integer insuranceId = 0;
				Long id = NumberUtils.LONG_ZERO;
				Long insuranceMasterId = NumberUtils.LONG_ZERO;
				try {
					String year= String.valueOf( dtlbean.getYear()).split("\\.")[0];
					final String vesselCode = dtlbean.getVesselCode();
					final String ownerType = dtlbean.getVesselType();
					final String forYear = String.valueOf( dtlbean.getYear()).split("\\.")[0];
					
					List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
							dtlbean.getVesselCode(), dtlbean.getVesselType(), year });
					for (Map<String, Object> row : lRows) {
						insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
					}
					Integer rAffected = 0;
					if (insuranceMasterId == NumberUtils.LONG_ZERO) {
						
						insuranceId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,ownerType,forYear });
						id = Long.parseLong(String.valueOf(insuranceId));
						
						rAffected = 0;
						if(dtlbean.getClassType().equalsIgnoreCase("Class I")){
							value = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_OT,
									new Object[] { id, dtlbean.getDailyAmount(), dtlbean.getRate(), dtlbean.getPremium() });
						}else if(dtlbean.getClassType().equalsIgnoreCase("Class II")){
							value = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_TWO,
									new Object[] { id, dtlbean.getDailyAmount(), dtlbean.getRate(), dtlbean.getPremium() });
						}else if(dtlbean.getClassType().equalsIgnoreCase("Class III")){
							value = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_T,
									new Object[] { id, dtlbean.getDailyAmount(), dtlbean.getRate(), dtlbean.getPremium() });
						}
						
					}else{
						rAffected = 0;
						if(dtlbean.getClassType().equalsIgnoreCase("Class I")){
							value = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_OT,
									new Object[] { insuranceMasterId, dtlbean.getDailyAmount(), dtlbean.getRate(), dtlbean.getPremium() });
						}else if(dtlbean.getClassType().equalsIgnoreCase("Class II")){
							value = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_TWO,
									new Object[] { insuranceMasterId, dtlbean.getDailyAmount(), dtlbean.getRate(), dtlbean.getPremium() });
						}else if(dtlbean.getClassType().equalsIgnoreCase("Class III")){
							value = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CLASS_T,
									new Object[] { insuranceMasterId, dtlbean.getDailyAmount(), dtlbean.getRate(), dtlbean.getPremium() });
						}
					}
					
					if (value > 0) {
						UserLog userLog = userlogDao.userLogForInsert(dtlbean, value.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(dtlbean, userLog, null);
						 
					} 
					
					if (value != 0) {
						alrtMsg = objlist.size() + " Rows uploaded successfully!";
					} else {
						alrtMsg = "File Upload Failed!";
					}	
			
			
		}catch (DataAccessException e) {
			//LOGGER.error("Error in insertUploadData", e);
		}
		
	}	
			return alrtMsg;
	}
	
	
	
	
	@Override
	public String insertPIUploadData(List<InsuranceTypePIBean> objlist) {
 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String alert ="";
			String alrtMsg ="";
			Integer value=0;
			
			for(InsuranceTypePIBean insuranceTypePIBean:objlist){
				
				Integer insuranceId = 0;
				Long id = NumberUtils.LONG_ZERO;
				Long insuranceMasterId = NumberUtils.LONG_ZERO;
				try {
					String year= String.valueOf( insuranceTypePIBean.getYear()).split("\\.")[0];
					final String vesselCode = insuranceTypePIBean.getVesselCode();
					final String ownerType = insuranceTypePIBean.getVesselType();
					final String forYear = String.valueOf( insuranceTypePIBean.getYear()).split("\\.")[0];
					String clubCode = "";
					Double grt = 0.0;
							/*List<Map<String, Object>> clubRows = jdbcTemplate.queryForList("SELECT CLUB_CODE as clubCode FROM INSURANCE_CLUB_MASTER where club_name like ?", new Object[] {
									insuranceTypePIBean.getClubName() });
							for (Map<String, Object> row : clubRows) {
								clubCode = ((String) row.get("clubCode"));
							}
							
							insuranceTypePIBean.setClubCode(clubCode);*/
							
							
							List<Map<String, Object>> GRTRows = jdbcTemplate.queryForList("select gt_nt as grt from vessel_master where VESSEL_ACTIVE = 'Y' and vessel_code is not null and vessel_name is not null and commercial_vessel_type  in ('V','S','O','C','J','R') and vessel_code like ?", new Object[] {
									insuranceTypePIBean.getVesselCode() });
							for (Map<String, Object> row : GRTRows) {
								grt = Double.parseDouble(String.valueOf(row.get("grt")));
							}
							
							insuranceTypePIBean.setGrt(grt);
							
							
							
							insuranceTypePIBean.setPniPremium(0.0);
							if (insuranceTypePIBean.getGrt()!= null && !(insuranceTypePIBean.getGrt().isNaN() || insuranceTypePIBean.getGrt() ==0) && !(insuranceTypePIBean.getRate().isNaN() || insuranceTypePIBean.getRate() == 0)) {
								insuranceTypePIBean.setPniPremium(insuranceTypePIBean.getGrt()*insuranceTypePIBean.getRate());
							}

							if (insuranceTypePIBean.getXsLoss()!=null && !(insuranceTypePIBean.getXsLoss().isNaN() || insuranceTypePIBean.getXsLoss() ==0)) {
								insuranceTypePIBean.setPniPremium(insuranceTypePIBean.getPniPremium()+insuranceTypePIBean.getXsLoss());
							}

							if (insuranceTypePIBean.getAdjustment()!=null && !(insuranceTypePIBean.getAdjustment().isNaN() || insuranceTypePIBean.getAdjustment() ==0)) {
								insuranceTypePIBean.setPniPremium(insuranceTypePIBean.getPniPremium()+insuranceTypePIBean.getAdjustment());
							}
							
							insuranceTypePIBean.setTotalFdndPniPremium(insuranceTypePIBean.getPniPremium()+insuranceTypePIBean.getFdndPremium());
							
							if(insuranceTypePIBean.getBrokerCode().isEmpty()){
								return "Broker Code Not Available!";
							}
							if(insuranceTypePIBean.getClubCode().isEmpty()){
								return "Club Code Not Available!";
							}
							
							
					
					List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
							insuranceTypePIBean.getVesselCode(), insuranceTypePIBean.getVesselType(), year });
					for (Map<String, Object> row : lRows) {
						insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
					}
					Integer rAffected = 0;
					if (insuranceMasterId == NumberUtils.LONG_ZERO) {
						
						insuranceId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,ownerType,forYear });
						id = Long.parseLong(String.valueOf(insuranceId));
						
						value = jdbcTemplate.queryForInt(
								InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_PI,
								new Object[] { id, Integer.parseInt(insuranceTypePIBean.getBrokerCode()), insuranceTypePIBean.getClubCode(),
										insuranceTypePIBean.getFromDate(), insuranceTypePIBean.getToDate(),
										insuranceTypePIBean.getGrt(), insuranceTypePIBean.getRate(), insuranceTypePIBean.getXsLoss(),
										insuranceTypePIBean.getAdjustment(), insuranceTypePIBean.getPniPremium(), insuranceTypePIBean.getFdndPremium(),
										insuranceTypePIBean.getTotalFdndPniPremium(), insuranceTypePIBean.getCollisionClaims(),
										insuranceTypePIBean.getFixednfloatingObjects(), insuranceTypePIBean.getCargoClaims(),
										insuranceTypePIBean.getCrewClaims(), insuranceTypePIBean.getAllOtherClaims() });
						
					}else{
						value = jdbcTemplate.queryForInt(
								InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_PI,
								new Object[] { insuranceMasterId, Integer.parseInt(insuranceTypePIBean.getBrokerCode()), insuranceTypePIBean.getClubCode(),
										insuranceTypePIBean.getFromDate(), insuranceTypePIBean.getToDate(),
										insuranceTypePIBean.getGrt(), insuranceTypePIBean.getRate(), insuranceTypePIBean.getXsLoss(),
										insuranceTypePIBean.getAdjustment(), insuranceTypePIBean.getPniPremium(), insuranceTypePIBean.getFdndPremium(),
										insuranceTypePIBean.getTotalFdndPniPremium(), insuranceTypePIBean.getCollisionClaims(),
										insuranceTypePIBean.getFixednfloatingObjects(), insuranceTypePIBean.getCargoClaims(),
										insuranceTypePIBean.getCrewClaims(), insuranceTypePIBean.getAllOtherClaims() });
					}
					
					if (value > 0) {
						UserLog userLog = userlogDao.userLogForInsert(insuranceTypePIBean, value.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(insuranceTypePIBean, userLog, null);
					}

					if (value != 0) {
						alrtMsg = objlist.size() + " Rows uploaded successfully!";
					} else {
						alrtMsg = "File Upload Failed!";
					}
			
			
		}catch (DataAccessException e) {
			//LOGGER.error("Error in insertUploadData", e);
		}
		
	}	
			return alrtMsg;
	}
	
	
	@Override
	public String insertUploadDataCL(List<InsuranceTypeCLBean> objlist) {
		String alrtMsg ="";
		Integer value=0;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			for(InsuranceTypeCLBean insuranceTypeCLBean:objlist){
				
				Integer insuranceId = 0;
				Long id = NumberUtils.LONG_ZERO;
				Long insuranceMasterId = NumberUtils.LONG_ZERO;
				try {
					String year= String.valueOf( insuranceTypeCLBean.getYear()).split("\\.")[0];
					List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
							insuranceTypeCLBean.getVesselCode(), insuranceTypeCLBean.getVesselType(), year });
					for (Map<String, Object> row : lRows) {
						insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
					}
					if (insuranceMasterId == NumberUtils.LONG_ZERO) {
						final String vesselCode = insuranceTypeCLBean.getVesselCode();
						final String ownerType = insuranceTypeCLBean.getVesselType();
						final String forYear = String.valueOf(insuranceTypeCLBean.getYear());
						KeyHolder keyHolder = new GeneratedKeyHolder();
						insuranceId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,ownerType,year });
						insuranceMasterId = Long.parseLong(String.valueOf(insuranceId));
				
				}
					
					
					value = jdbcTemplate.queryForInt(
							InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_CL,
							new Object[] { insuranceMasterId, Integer.parseInt(insuranceTypeCLBean.getBrokerCode()), insuranceTypeCLBean.getClubCode(),
									insuranceTypeCLBean.getFromDate(), insuranceTypeCLBean.getToDate(), insuranceTypeCLBean.getReturnDate(),
									insuranceTypeCLBean.getGrt(), insuranceTypeCLBean.getNoOfDays(), insuranceTypeCLBean.getNoOfCreditDays(), insuranceTypeCLBean.getMinNoOfDays(),
									insuranceTypeCLBean.getPremiumPNI(), insuranceTypeCLBean.getRateDTHHNM(), insuranceTypeCLBean.getRatePNI(),
									insuranceTypeCLBean.getPremiumDTHHNM(), insuranceTypeCLBean.getValueFDND(), insuranceTypeCLBean.getPremiumFDND(),
									insuranceTypeCLBean.getValueBunker(), insuranceTypeCLBean.getRateBunker(), insuranceTypeCLBean.getPremiumBunker(),
									insuranceTypeCLBean.getPremiumCreditPNI(), insuranceTypeCLBean.getPremiumCreditFDND(), insuranceTypeCLBean.getPremiumCreditDTHHNM(), insuranceTypeCLBean.getPremiumCreditBunker(),
									insuranceTypeCLBean.getTotalPremium(), insuranceTypeCLBean.getTotalCreditPremium(), insuranceTypeCLBean.getPerDayPremium(), insuranceTypeCLBean.getPerDayCreditPremium() });

					if (value > 0) {
						 UserLog userLog = userlogDao.userLogForInsert(insuranceTypeCLBean, value.toString(), userDetails.getUserId());
					 	auditLogDao.auditLogForInsert(insuranceTypeCLBean, userLog, null);
			}
					
					if (value != 0) {
						alrtMsg = objlist.size() + " Rows uploaded successfully!";
					} else {
						alrtMsg = "File Upload Failed!";
					}
			
			
		}catch (DataAccessException e) {
			//LOGGER.error("Error in insertUploadDataCL", e);
			e.printStackTrace();
			alrtMsg = "File Upload Failed!";;
		}
		
	}	
			return alrtMsg;
	}
	
	
	@Override
		public String insertLohUploadData(List<LohApproval> list) {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String alert ="";
			String alrtMsg ="";
			Integer value=0;
			
			for(LohApproval dtlbean:list){
				
				Integer insuranceId = 0;
				Long id = NumberUtils.LONG_ZERO;
				Long insuranceMasterId = NumberUtils.LONG_ZERO;
				try {
					String year= String.valueOf( dtlbean.getYear()).split("\\.")[0];
					final String vesselCode = dtlbean.getVesselCode();
					final String ownerType = dtlbean.getVesselType();
					final String forYear = String.valueOf( dtlbean.getYear()).split("\\.")[0];
					
					List<Map<String, Object>> lRows = jdbcTemplate.queryForList(InsuranceMasterQueryUtil.GET_INSURANCE_MASTER_ID, new Object[] {
							dtlbean.getVesselCode(), dtlbean.getVesselType(), year });
					for (Map<String, Object> row : lRows) {
						insuranceMasterId = Long.parseLong ((row.get("INSURANCE_MASTER_ID").toString()));
					}
					Integer rAffected = 0;
					if (insuranceMasterId == NumberUtils.LONG_ZERO) {
						
						insuranceId = jdbcTemplate.queryForInt(InsuranceMasterQueryUtil.SAVE_INSURANCE_MASTER,new Object[] {vesselCode,ownerType,forYear });
						id = Long.parseLong(String.valueOf(insuranceId));
						
						rAffected = 0;
						  rAffected = jdbcTemplate.queryForInt(
								InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_LOH,
								new Object[] { insuranceMasterId, dtlbean.getDailyHire(), dtlbean.getDays(),
										dtlbean.getRatee(), dtlbean.getSumm(), dtlbean.getPremiumAmt() });
						
					}else{
						rAffected = 0;
						rAffected = jdbcTemplate.queryForInt(
								InsuranceMasterQueryUtil.SAVE_INSURANCE_TYPE_LOH,
								new Object[] { insuranceMasterId, dtlbean.getDailyHire(), dtlbean.getDays(),
										dtlbean.getRatee(), dtlbean.getSumm(), dtlbean.getPremiumAmt() });
					}
					
					if (rAffected > 0) {
						UserLog userLog = userlogDao.userLogForInsert(dtlbean, value.toString(), userDetails.getUserId());
						auditLogDao.auditLogForInsert(dtlbean, userLog, null);
						 
					} 
					
					if (rAffected != 0) {
						alrtMsg = list.size() + " Rows uploaded successfully!";
					} else {
						alrtMsg = "File Upload Failed!";
					}	
			
			
		}catch (DataAccessException e) {
			//LOGGER.error("Error in insertUploadData", e);
		}
		
	}	
			return alrtMsg;
	}

 


}

