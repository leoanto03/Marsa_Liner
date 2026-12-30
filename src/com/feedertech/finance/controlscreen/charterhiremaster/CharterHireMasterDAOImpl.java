package com.feedertech.finance.controlscreen.charterhiremaster;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselapproval.VACharterHireDTLBean;
import com.feedertech.operations.vesselapproval.VACharterHireHDRBean;
import com.feedertech.operations.vesselapproval.VAInsuranceBean;
import com.feedertech.operations.vesselapproval.VesselApprovalQueryUtil;

/**
 * 
 * @author paragon
 *
 */
@Repository
public class CharterHireMasterDAOImpl implements CharterHireMasterDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CharterHireMasterDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List getVesselList() {
		List alResultVesselList = new ArrayList();
		CharterHireMasterBean objbean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetVesselList);

			for (Map<String, Object> row : rows) {
				objbean = new CharterHireMasterBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				objbean.setOwner(String.valueOf(row.get("owner")));
				objbean.setFlag(String.valueOf(row.get("flag")));
				alResultVesselList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselList", e);
		}

		return alResultVesselList;
	}

	@Override
	public List getCharterList() {

		List alResultCharterList = new ArrayList();
		CharterHireMasterBean objbean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetCharterList);

			for (Map<String, Object> row : rows) {
				objbean = new CharterHireMasterBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultCharterList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCharterList", e);
		}
		return alResultCharterList;
	}

	@Override
	public List getCurrencyList() {

		List alResultCurrencyList = new ArrayList();
		CharterHireMasterBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetCurrencyList);

			for (Map<String, Object> row : rows) {
				objbean = new CharterHireMasterBean();
				objbean.setId(row.get("id").toString());
				objbean.setText(row.get("text").toString());
				alResultCurrencyList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCurrencyList", e);
		}
		return alResultCurrencyList;
	}

	@Override
	public double getExchangeRateValue(String CurrencyCode) {

		double exchangeRate = 0.0;
		try {
			List row = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetExchangeRate, new Object[] { CurrencyCode }, Double.class);
			if (row.size() != 0) {
				exchangeRate = Double.parseDouble(row.get(0).toString());
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getExchangeRateValue", e);
		}

		return exchangeRate;
	}

	@Override
	public String getOwnername(String VesselName) {
		String ownerName = "";
		try {
			List row = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetOwnerName, new Object[] { VesselName }, String.class);
			if (row.size() != 0) {
				ownerName = row.get(0).toString();
			}

		} catch (Exception e) {
			//LOGGER.error("Error in getOwnername", e);
		}

		return ownerName;
	}

	@Override
	public boolean insertCharterHireMaster(VACharterHireHDRBean charterHireHDRBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		String charterHireCode = StringUtils.EMPTY;

		try {
			charterHireCode = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.GET_AUTO_GENERATE_NUMBER, String.class);
			String datevalue = "";

			
			System.out.println("off date" + charterHireHDRBean.getOffHireDate());
			System.out.println("on date" + charterHireHDRBean.getOffHireDate());
			System.out.println("charter from date" + charterHireHDRBean.getCharterFromDate());
			System.out.println("charter to date" + charterHireHDRBean.getCharterToDate());
			
		 
			jdbcTemplate.update(
					CharterHireMasterQueryUtil.INSERT_CHARTER_HIRE_HDR ,
					new Object[] { charterHireHDRBean.getAddComm(), charterHireHDRBean.getBunkerRemarks(), charterHireHDRBean.getVesselApprovalId(),
							charterHireHDRBean.getChartererCode(), charterHireCode, charterHireHDRBean.getCharterPeriodMinType(),
							charterHireHDRBean.getCharterPeriodMinCount(), charterHireHDRBean.getCharterPeriodMaxType(),
							charterHireHDRBean.getCharterPeriodMaxCount(), charterHireHDRBean.getCurrencyCode(),
							charterHireHDRBean.getExchangeRate(), charterHireHDRBean.getGeneralRemarks(), charterHireHDRBean.getOffHireHfoQty(),
							charterHireHDRBean.getOffHireMgoQty(), charterHireHDRBean.getOffHireHfoPrice(), charterHireHDRBean.getOffHireMgoPrice(),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOnHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT), charterHireHDRBean.getOnHireHfoQty(), charterHireHDRBean.getOnHireMgoQty(),
							charterHireHDRBean.getOnHireHfoPrice(), charterHireHDRBean.getOnHireMgoPrice(), charterHireHDRBean.getOwner(),
							charterHireHDRBean.getOwnerBankDetails(), charterHireHDRBean.getVesselCode(), charterHireHDRBean.getCharterLiability(),
							charterHireHDRBean.getCommunication(), charterHireHDRBean.getLashin(), charterHireHDRBean.getRepOrVictual(),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOffHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),charterHireHDRBean.getFlag()});

			/*UserLog userLog = userlogDao.userLogForInsert(charterHireHDRBean, charterHireCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(charterHireHDRBean, userLog, null);*/
			if (StringUtils.isNotEmpty(charterHireCode)) {
				if (charterHireHDRBean.getlChaterHireDTLBean().size() > 0) {
					List<VACharterHireDTLBean> lcharterBean = charterHireHDRBean.getlChaterHireDTLBean();
					isSuccess = insertCharterHireDTLBean(lcharterBean, charterHireCode);
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;

	}
	
	
	public boolean insertCharterHireDTLBean( final List<VACharterHireDTLBean> lCharterHireDTLBean,
			final String charterHireCode) throws Exception {

		boolean isSuccess = false;

		try {
			jdbcTemplate.batchUpdate(CharterHireMasterQueryUtil.INSERT_CHARTER_HIRE_DTL, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VACharterHireDTLBean objCharterHireDTLBean = lCharterHireDTLBean.get(i);
					ps.setString(1, charterHireCode);
					ps.setTimestamp(2, CommonUtil.stringToSqlDateTimestamp(objCharterHireDTLBean.getFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT));
					ps.setTimestamp(3,  CommonUtil.stringToSqlDateTimestamp(objCharterHireDTLBean.getToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT));
					ps.setDouble(4, objCharterHireDTLBean.getCharterHireAmount());
					ps.setDouble(5, objCharterHireDTLBean.getJvCharterHireAmount());
					ps.setDouble(6, objCharterHireDTLBean.getOwnersExpenses());
					ps.setDouble(7, objCharterHireDTLBean.getCevll());
					ps.setDouble(8, objCharterHireDTLBean.getCommunication());
					ps.setDouble(9, objCharterHireDTLBean.getEntertainment());
					ps.setDouble(10, objCharterHireDTLBean.getLashing());
					ps.setDouble(11, objCharterHireDTLBean.getVictualing());
					ps.setDouble(12, objCharterHireDTLBean.getOthers());
					ps.setDouble(13, objCharterHireDTLBean.getAddComm());
				}

				@Override
				public int getBatchSize() {
					return lCharterHireDTLBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	/*public boolean insertCharterHireDTLBean(JdbcTemplate jdbcTemplate, final List<VACharterHireDTLBean> lCharterHireDTLBean,
			final String charterHireCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate1 = new JdbcTemplate(dataSource);
			for(VACharterHireDTLBean bean : lCharterHireDTLBean){
				//Integer srNo = jdbcTemplate1.queryForInt(VesselApprovalQueryUtil.NEXT_SR_NO,new Object[] {});
				//jdbcTemplate.update(VesselApprovalQueryUtil.INSERT_CHARTER_HIRE_DTL, charterHireCode,bean.getFromDate(),bean.getToDate(),bean.getCharterHireAmount(),bean.getJvCharterHireAmount(),bean.getOwnersExpenses(),srNo,bean.getCevll()); 
				//UserLog userLog = userlogDao.userLogForInsert(bean, charterHireCode, userDetails.getUserId());
				//auditLogDao.auditLogForInsert(bean, userLog, null);
			}
			jdbcTemplate.batchUpdate(VesselApprovalQueryUtil.INSERT_CHARTER_HIRE_DTL, new BatchPreparedStatementSetter() {
				@Override
				
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VACharterHireDTLBean objCharterHireDTLBean = lCharterHireDTLBean.get(i);
					
					ps.setString(1, charterHireCode);
					ps.setString(2, objCharterHireDTLBean.getFromDate());
					ps.setString(3, objCharterHireDTLBean.getToDate());
					ps.setDouble(4, objCharterHireDTLBean.getCharterHireAmount());
					ps.setDouble(5, objCharterHireDTLBean.getJvCharterHireAmount());
					ps.setDouble(6, objCharterHireDTLBean.getOwnersExpenses());
					ps.setDouble(7, srNo);
					ps.setDouble(8, objCharterHireDTLBean.getCevll());
				}

				@Override
				public int getBatchSize() {
					return lCharterHireDTLBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}*/

	@Override
	public boolean updateCharterHireMaster(VACharterHireHDRBean charterHireHDRBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int deleteValue = 0;
		try {
			VACharterHireHDRBean bean = getCharterHireEditList(charterHireHDRBean.getCharterHireCode());
			List<VACharterHireDTLBean> oldDetail = bean.getlChaterHireDTLBean();
			String datevalue = "";
			if (charterHireHDRBean.getCharterFromDate() != null && !charterHireHDRBean.getCharterFromDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,CHARTER_FROM_DATE  = TO_DATE('" + charterHireHDRBean.getCharterFromDate() + "','dd/mm/yyyy hh24:mi') ";
			}
			if (charterHireHDRBean.getCharterToDate() != null && !charterHireHDRBean.getCharterToDate().trim().isEmpty()) {
				datevalue = datevalue + " , CHARTER_TO_DATE    = TO_DATE('" + charterHireHDRBean.getCharterToDate() + "','dd/mm/yyyy hh24:mi')";
			}
			if (charterHireHDRBean.getOffHireDate() != null && !charterHireHDRBean.getOffHireDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,OFF_HIRE_DATE   = TO_DATE('" + charterHireHDRBean.getOffHireDate() + "','dd/mm/yyyy hh24:mi')  ";
			}
			datevalue = datevalue + "  WHERE CHARTER_HIRE_CODE = ?";

			/*int rAffected = jdbcTemplate.update(
					VesselApprovalQueryUtil.UPDATE_CHARTER_HIRE_HDR + datevalue,
					new Object[] { charterHireHDRBean.getAddComm(), charterHireHDRBean.getBunkerRemarks(), charterHireHDRBean.getChartererCode(),
							charterHireHDRBean.getCharterPeriodMinType(), charterHireHDRBean.getCharterPeriodMinCount(),
							charterHireHDRBean.getCharterPeriodMaxType(), charterHireHDRBean.getCharterPeriodMaxCount(),
							charterHireHDRBean.getCurrencyCode(), charterHireHDRBean.getExchangeRate(), charterHireHDRBean.getGeneralRemarks(),
							charterHireHDRBean.getOffHireHfoQty(), charterHireHDRBean.getOffHireMgoQty(), charterHireHDRBean.getOffHireHfoPrice(),
							charterHireHDRBean.getOffHireMgoPrice(), charterHireHDRBean.getOnHireDate(), charterHireHDRBean.getOnHireHfoQty(),
							charterHireHDRBean.getOnHireMgoQty(), charterHireHDRBean.getOnHireHfoPrice(), charterHireHDRBean.getOnHireMgoPrice(),
							charterHireHDRBean.getOwner(), charterHireHDRBean.getOwnerBankDetails(), charterHireHDRBean.getCharterLiability(),
							charterHireHDRBean.getCommunication(), charterHireHDRBean.getLashin(), charterHireHDRBean.getRepOrVictual(),
							charterHireHDRBean.getTabNo(),
							charterHireHDRBean.getCharterFromDate(),
							charterHireHDRBean.getCharterToDate(),
							charterHireHDRBean.getOffHireDate(),
							charterHireHDRBean.getLaycanDate(),
							 TAB_NO=?,CHARTER_FROM_DATE = ?,CHARTER_TO_DATE = ?,OFF_HIRE_DATE=?,laycan_date=?
							charterHireHDRBean.getCharterHireCode() });*/
			
			int rAffected = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_CHARTER_HIRE_HDR,
			new Object[] { charterHireHDRBean.getAddComm(), charterHireHDRBean.getBunkerRemarks(), charterHireHDRBean.getChartererCode(),
					charterHireHDRBean.getCharterPeriodMinType(), charterHireHDRBean.getCharterPeriodMinCount(),
					charterHireHDRBean.getCharterPeriodMaxType(), charterHireHDRBean.getCharterPeriodMaxCount(),
					charterHireHDRBean.getCurrencyCode(), charterHireHDRBean.getExchangeRate(), charterHireHDRBean.getGeneralRemarks(),
					charterHireHDRBean.getOffHireHfoQty(), charterHireHDRBean.getOffHireMgoQty(), charterHireHDRBean.getOffHireHfoPrice(),
					charterHireHDRBean.getOffHireMgoPrice(), CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOnHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT), charterHireHDRBean.getOnHireHfoQty(),
					charterHireHDRBean.getOnHireMgoQty(), charterHireHDRBean.getOnHireHfoPrice(), charterHireHDRBean.getOnHireMgoPrice(),
					charterHireHDRBean.getOwner(), charterHireHDRBean.getOwnerBankDetails(), charterHireHDRBean.getCharterLiability(),
					charterHireHDRBean.getCommunication(), charterHireHDRBean.getLashin(), charterHireHDRBean.getRepOrVictual(), charterHireHDRBean.getTabNo(),
					CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
					  CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
					   CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOffHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
					   CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getLaycanDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),null,
					charterHireHDRBean.getCharterHireCode() });

			if (rAffected > 0) {
				UserLog userLog = userlogDao.userLogForUpdate(bean, charterHireHDRBean, charterHireHDRBean.getCharterHireCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(bean, charterHireHDRBean, userLog, null);
				issucces = true;
				if (charterHireHDRBean.getlChaterHireDTLBean().size() > 0) {

					deleteValue = jdbcTemplate.update(CharterHireMasterQueryUtil.sDeleteCharterHireDetails,
							new Object[] { charterHireHDRBean.getCharterHireCode() });

					List<VACharterHireDTLBean> lcharterBean = charterHireHDRBean.getlChaterHireDTLBean();
					issucces = insertCharterHireDTLBean(  lcharterBean, charterHireHDRBean.getCharterHireCode());

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public boolean deleteCharterHireMaster(String charterCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		int value = 0;
		try {
			VACharterHireHDRBean bean = getCharterHireEditList(charterCode);
			List<VACharterHireDTLBean> oldDetail = bean.getlChaterHireDTLBean();
			value = jdbcTemplate.update(CharterHireMasterQueryUtil.sDeleteCharterHireDetails, charterCode);
			value = jdbcTemplate.update(CharterHireMasterQueryUtil.sDeleteCharterHireHDr, charterCode);
			UserLog userLog = userlogDao.userLogForDelete(bean, charterCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog, null);
			for(VACharterHireDTLBean oldDetailBean : oldDetail){
				UserLog userLog1 = userlogDao.userLogForDelete(oldDetailBean, charterCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldDetailBean, userLog1, null);
			}
			if (value != 0) {
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<VACharterHireHDRBean> getCharterHireMasterList() {
		List<VACharterHireHDRBean> charterHirelIst = null;
		try {
			charterHirelIst = jdbcTemplate.query(CharterHireMasterQueryUtil.sGetCharterHireMasterList,
					new BeanPropertyRowMapper<VACharterHireHDRBean>(VACharterHireHDRBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return charterHirelIst;
	}

	@Override
	public VACharterHireHDRBean getCharterHireEditList(String CharterHireCoe) {
		List<VACharterHireDTLBean> charterHireDTLBeanList = new ArrayList<VACharterHireDTLBean>();
		VACharterHireHDRBean charterHireHDRBean = new VACharterHireHDRBean();
		try {

			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetCharterHireHeder,
					new Object[] { CharterHireCoe });
			for (Map<String, Object> row : lRows) {
				charterHireHDRBean.setAddComm((String) row.get("ADD_COMM"));
				charterHireHDRBean.setBunkerRemarks((String) row.get("BUNKER_REMARKS"));
				charterHireHDRBean.setChartererCode((String) row.get("CHARTERER_CODE"));
				charterHireHDRBean.setCharterHireCode((String) row.get("CHARTER_HIRE_CODE"));
				charterHireHDRBean.setCharterPeriodMaxCount(Integer.valueOf(row.get("CHARTER_PERIOD_MAX_COUNT").toString()));
				charterHireHDRBean.setCharterPeriodMaxType((String) row.get("CHARTER_PERIOD_MAX_TYPE"));
				charterHireHDRBean.setCharterPeriodMinCount(Integer.valueOf(row.get("CHARTER_PERIOD_MIN_COUNT").toString()));
				charterHireHDRBean.setCharterPeriodMinType((String) row.get("CHARTER_PERIOD_MIN_TYPE"));
				charterHireHDRBean.setCurrencyCode((String) row.get("CURRENCY_CODE"));
				charterHireHDRBean.setExchangeRate(Double.valueOf(row.get("EXCHANGE_RATE").toString()));
				charterHireHDRBean.setGeneralRemarks((String) row.get("GENERAL_REMARKS"));
				charterHireHDRBean.setOffHireDate((String) row.get("OFF_HIRE_DATE"));
				charterHireHDRBean.setOffHireHfoPrice(Double.valueOf(row.get("OFF_HIRE_HFO_PRICE").toString()));
				charterHireHDRBean.setOffHireHfoQty(Double.valueOf(row.get("OFF_HIRE_HFO_QTY").toString()));
				charterHireHDRBean.setOffHireMgoPrice(Double.valueOf(row.get("OFF_HIRE_HFO_PRICE").toString()));
				charterHireHDRBean.setOffHireMgoQty(Double.valueOf(row.get("OFF_HIRE_MGO_QTY").toString()));
				charterHireHDRBean.setOnHireDate((String) row.get("ON_HIRE_DATE"));
				charterHireHDRBean.setOnHireHfoPrice(Double.valueOf(row.get("ON_HIRE_HFO_PRICE").toString()));
				charterHireHDRBean.setOnHireHfoQty(Double.valueOf(row.get("ON_HIRE_HFO_QTY").toString()));
				charterHireHDRBean.setOnHireMgoPrice(Double.valueOf(row.get("ON_HIRE_MGO_PRICE").toString()));
				charterHireHDRBean.setOnHireMgoQty(Double.valueOf(row.get("ON_HIRE_MGO_QTY").toString()));
				charterHireHDRBean.setOwner((String) row.get("OWNR"));
				charterHireHDRBean.setOwnerBankDetails((String) row.get("OWNR_BANK_DETAILS"));
				charterHireHDRBean.setVesselMainCode((String) row.get("VESSEL_CODE"));
				charterHireHDRBean.setVesselCode((String) row.get("VESSEL_CODE"));
				charterHireHDRBean.setVesselName((String) row.get("Vessel_Name"));

			}

			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			List<Map<String, Object>> dtlRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_HIRE_DTL1,
					new Object[] { CharterHireCoe });
			for (Map<String, Object> row : dtlRows) {
				VACharterHireDTLBean charterHireDTLBean = new VACharterHireDTLBean();
				charterHireDTLBean.setCharterHireCode((String) row.get("CHARTER_HIRE_CODE"));
				charterHireDTLBean.setCharterHireAmount(Double.valueOf(row.get("CHARTER_HIRE_AMOUNT").toString()));
				charterHireDTLBean.setFromDate((String) row.get("FROM_DATE"));
				charterHireDTLBean.setJvCharterHireAmount(Double.valueOf(row.get("JV_CHARTER_HIRE_AMOUNT").toString()));
				charterHireDTLBean.setCevll(Double.valueOf(row.get("cevll").toString()));
				charterHireDTLBean.setToDate((String) row.get("TO_DATE"));
				charterHireDTLBean.setCommunication(Double.valueOf(row.get("communication").toString()));
				charterHireDTLBean.setEntertainment(Double.valueOf(row.get("entertainment").toString()));
				charterHireDTLBean.setLashing(Double.valueOf(row.get("lashing").toString()));
				charterHireDTLBean.setVictualing(Double.valueOf(row.get("victualing").toString()));
				charterHireDTLBean.setOthers(Double.valueOf(row.get("others").toString()));
				if(row.get("addComm") !=null){
					charterHireDTLBean.setAddComm(Double.valueOf(row.get("addComm").toString()));
				}
				else{
					charterHireDTLBean.setAddComm(Double.valueOf(0));
				}
				charterHireDTLBean.setStatus(row.get("eStatus").toString());
				charterHireDTLBeanList.add(charterHireDTLBean);
			}

			charterHireHDRBean.setlChaterHireDTLBean(charterHireDTLBeanList);
		} catch (Exception ae) {
			ae.printStackTrace();

		}
		return charterHireHDRBean;
	}
	
	
	@Override
	public boolean insertVAInsuranceBean(final List<VAInsuranceBean> lVAInsuranceBean) {

		boolean isSuccess = false;

		try {
			jdbcTemplate.batchUpdate(CharterHireMasterQueryUtil.INSERT_VAINSURANCEBEAN, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VAInsuranceBean objVAInsuranceBean = lVAInsuranceBean.get(i);
					ps.setString(1, objVAInsuranceBean.getCharterHireCode());
					ps.setString(2, objVAInsuranceBean.getInsuranceType());
					/*ps.setTimestamp (3,  CommonUtil.stringToSqlDateTimestamp(objVAInsuranceBean.getPeriodFrom(),CommonUtil.DISPLAY_DATE_TIME_FORMAT));
					ps.setTimestamp(4,  CommonUtil.stringToSqlDateTimestamp(objVAInsuranceBean.getPeriodTo(),CommonUtil.DISPLAY_DATE_TIME_FORMAT) );*/
					 ps.setString(3,  objVAInsuranceBean.getPeriodFrom());
					ps.setString(4,  objVAInsuranceBean.getPeriodTo()); 
					ps.setDouble(5, objVAInsuranceBean.getAmount());
					ps.setString(6, objVAInsuranceBean.getInvoiceNo());
					ps.setString(7, objVAInsuranceBean.getAllocationTypeCode());
					ps.setString(8, objVAInsuranceBean.getRemarks());
				}

				@Override
				public int getBatchSize() {
					return lVAInsuranceBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public boolean updateVAInsuranceBean(final List<VAInsuranceBean> lVAInsuranceBean) {

		boolean isSuccess = false;
		 

		try {
			jdbcTemplate.batchUpdate(CharterHireMasterQueryUtil.UPDATE_VAINSURANCEBEAN, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VAInsuranceBean objVAInsuranceBean = lVAInsuranceBean.get(i);
					ps.setString(1, objVAInsuranceBean.getInsuranceType());
					ps.setString (2, objVAInsuranceBean.getPeriodFrom());
					ps.setString(3, objVAInsuranceBean.getPeriodTo() );
					ps.setDouble(4, objVAInsuranceBean.getAmount());
					ps.setString(5, objVAInsuranceBean.getInvoiceNo());
					ps.setString(6, objVAInsuranceBean.getAllocationTypeCode());
					ps.setString(7, objVAInsuranceBean.getRemarks());
					ps.setLong(8, objVAInsuranceBean.getInsuranceId());
				}

				@Override
				public int getBatchSize() {
					return lVAInsuranceBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public boolean deleteVAInsuranceBean(Set<Long> insIdSet) {
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map<String, Object> namedParameters = new HashMap<>();
			namedParameters.put("insIdSet", insIdSet);
			int isAffected = namedParameterJdbcTemplate.update(CharterHireMasterQueryUtil.DELETE_VAINSURANCEBEAN, namedParameters);
			if (isAffected > 0) {
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
	
	
	@Override
	public List<VAInsuranceBean> getVAInsuranceBeanList(String  CharterHireCode) {
		List<VAInsuranceBean> lVAInsuranceBeanList = new ArrayList<VAInsuranceBean>();

		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.GET_VAINSURANCEBEAN_LIST,
					new Object[] { CharterHireCode  });
			for (Map<String, Object> row : lRows) {
				VAInsuranceBean objVAInsuranceBean = new VAInsuranceBean();
				objVAInsuranceBean.setInsuranceId((Long) row.get("INSURANCE_ID"));
				objVAInsuranceBean.setCharterHireCode((String) row.get("charterhire_code"));
				objVAInsuranceBean.setInsuranceType((String) row.get("TYPE"));
				objVAInsuranceBean.setPeriodFrom((String) row.get("PERIOD_FROM"));
				objVAInsuranceBean.setPeriodTo((String) row.get("PERIOD_TO"));
				objVAInsuranceBean.setAmount(Double.valueOf(row.get("AMOUNT").toString()));
				objVAInsuranceBean.setInvoiceNo((String) row.get("INVOICE_NO"));
				objVAInsuranceBean.setAllocationTypeCode((String) row.get("ALLOCATION_TYPE_CODE"));
				objVAInsuranceBean.setRemarks((String) row.get("REMARKS"));
				objVAInsuranceBean.setStatus("U");
				lVAInsuranceBeanList.add(objVAInsuranceBean);
			}
		} catch (DataAccessException ae) {
			//LOGGER.error("Error in get VA Insurance Master List", ae);

		}
		return lVAInsuranceBeanList;
	}


	@Override
	public List<VACharterHireHDRBean> generateDynamicExcel(VACharterHireHDRBean bean) {
		List<VACharterHireHDRBean> list1 = new ArrayList<>();
		String vessel = bean.getVesselCode();
		
		try{
			String query = CharterHireMasterQueryUtil.GET_EXCEL_EXPOT_DETAILS;
			
			if(bean.getOffHireDate() != null && !bean.getOffHireDate().isEmpty()) {
				query = query + " and dtl.from_date::date>=to_date('"+bean.getOffHireDate()+"','dd/mm/yyyy') and dtl.from_date::date<=to_date('"+bean.getOnHireDate()+"','dd/mm/yyyy')";
			}
			if(bean.getOnHireDate() != null && !bean.getOnHireDate().isEmpty()) {
				query = query + " and dtl.to_date::date>=to_date('"+bean.getOffHireDate()+"','dd/mm/yyyy') and dtl.to_date::date<=to_date('"+bean.getOnHireDate()+"','dd/mm/yyyy')";
			}

			query = query + " order by hdr.vessel_code  ";
			
			System.out.println("query:"+query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			list1 = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(VACharterHireHDRBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list1;
	}
	
}
