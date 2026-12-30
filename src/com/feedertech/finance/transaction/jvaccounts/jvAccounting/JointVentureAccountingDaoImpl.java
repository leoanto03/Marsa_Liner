package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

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
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDaoImpl;
import com.feedertech.master.user.UserDetail;

@Repository
public class JointVentureAccountingDaoImpl implements JointVentureAccountingDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(GeneralInvoiceDaoImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<JointVentureAccountingBean> getJVAccountsList(int limit, int offset) {
		List<JointVentureAccountingBean> lJVAccountList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lJVAccountList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_JV_ACCOUNT_LIST, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lJVAccountList;
	}

	@Override
	public List<JointVentureAccountingBean> getVoyageList(String sVesselCode) {
		List<JointVentureAccountingBean> lVoyageList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVoyageList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_VOAYGE_LIST, new Object[] { sVesselCode }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return lVoyageList;
	}

	@Override
	public List<JointVentureAccountingBean> getVesselList() {
		List<JointVentureAccountingBean> lVesselList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return lVesselList;
	}

	@Override
	public List<JointVentureAccountingBean> getPartnerList(String sVesselCode) {
		List<JointVentureAccountingBean> lPartnerList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPartnerList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_PARTNER_LIST, new Object[] { sVesselCode }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPartner list", e);
		}
		return lPartnerList;
	}

	@Override
	public List<JointVentureAccountingBean> getJVAgreementList(String sVesselCode, String sPartnerCode) {
		List<JointVentureAccountingBean> lJvAgreementList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lJvAgreementList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_JVAGREEMENT_LIST, new Object[] { sVesselCode, sPartnerCode }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPartner list", e);
		}
		return lJvAgreementList;
	}

	@Override
	public List<JointVentureAccountingBean> getCurrencyList() {
		List<JointVentureAccountingBean> lCurrencyList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCurrencyList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPartner list", e);
		}
		return lCurrencyList;
	}

	@Override
	public List<JointVentureAccountingBean> getVesselOperatorList() {
		List<JointVentureAccountingBean> lVesselOperatorList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselOperatorList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_VESSEL_OPERATOR_LIST, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPartner list", e);
		}
		return lVesselOperatorList;
	}

	@Override
	public List<JointVentureAccountingBean> getJVAgreementDetail(String sAgreementNo) {
		List<JointVentureAccountingBean> lJvAgreementDetailList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lJvAgreementDetailList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_JV_AGREEMENT_DETAIL, new Object[] { sAgreementNo }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJV Agreement Detail list", e);
		}
		return lJvAgreementDetailList;
	}

	@Override
	public List<JointVentureAccountingBean> getPortList(String svoyageCode) {
		List<JointVentureAccountingBean> lPortList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_PORT_LIST, new Object[] { svoyageCode }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJV Agreement Detail list", e);
		}
		return lPortList;
	}

	@Override
	public List<JointVentureAccountingBean> getSlotList() {

		List<JointVentureAccountingBean> lSlotList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lSlotList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_SLOT_LIST, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Slot list", e);
		}
		return lSlotList;
	}

	@Override
	public List<JointVentureAccountingBean> getPoolQuoteList(JointVentureAccountingBean objJointVentureAccountingBean) {

		List<JointVentureAccountingBean> lPooledQuoteList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPooledQuoteList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_POOLED_QUOTE_LIST, new Object[] { objJointVentureAccountingBean.getSectorCode(), objJointVentureAccountingBean.getPol(), objJointVentureAccountingBean.getPod(), objJointVentureAccountingBean.getSlotCode(), objJointVentureAccountingBean.getCommencementDate(), objJointVentureAccountingBean.getCompletionDate() }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Pooled Quote list", e);
		}
		return lPooledQuoteList;

	}

	@Override
	public List<JointVentureAccountingBean> getSectorList(String sVoyageCode) {
		List<JointVentureAccountingBean> lSectorList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lSectorList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_SECTOR_CODE, new Object[] { sVoyageCode }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSectorList list", e);
		}
		return lSectorList;
	}

	public String getSectorCode(String sVoyageCode) {
		String SectorCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAccountingQueryUtil.GET_SECTOR_CODE, new Object[] { sVoyageCode });
			for (Map row : rows) {
				SectorCode = (String) row.get("SectorCode");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSectorList list", e);
		}
		return SectorCode;
	}

	@Override
	public List<JointVentureAccountingBean> getPoolingMatrixRate(JointVentureAccountingBean objJointVentureAccountingBean) {

		List<JointVentureAccountingBean> lPooledRateList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPooledRateList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_POOLED_RATE_LIST, new Object[] { objJointVentureAccountingBean.getPoolQuoteCode(), objJointVentureAccountingBean.getVoyageCode(), objJointVentureAccountingBean.getPol(), objJointVentureAccountingBean.getPod(), objJointVentureAccountingBean.getSlotCode() }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Pooled Quote list", e);
		}
		return lPooledRateList;
	}

	@Override
	public boolean saveJVAccounting(JointVentureAccountingBean objJointVentureAccountingBean) {

		boolean isSuccess = false;
		String sJVAccountNo = getJVAccountNo();
		objJointVentureAccountingBean.setjVAccountCode(sJVAccountNo);

		isSuccess = saveJVAccountsHeader(objJointVentureAccountingBean);
		isSuccess = saveJVAccountDetail(objJointVentureAccountingBean);
		isSuccess = saveJVAccountOperatingCost(objJointVentureAccountingBean);

		return isSuccess;
	}

	public String getJVAccountNo() {

		String sJVAccountingNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAccountingQueryUtil.GET_JVACCOUNTING_NO_HDR);
			for (Map row : rows) {
				sJVAccountingNo = (String) row.get("JV_NO");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}

		return sJVAccountingNo;

	}

	public String getJVDtlAccountNo() {

		String sJVAccountingDtlNo = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JointVentureAccountingQueryUtil.GET_JVACCOUNTING_NO_DTL);
			for (Map row : rows) {
				sJVAccountingDtlNo = (String) row.get("JV_ACC_DTL_NO");
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}

		return sJVAccountingDtlNo;

	}

	public boolean saveJVAccountsHeader(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JointVentureAccountingQueryUtil.SAVE_JV_ACCOUNTING_HDR, new Object[] { objJointVentureAccountingBean.getjVAccountCode(), objJointVentureAccountingBean.getVesselCode(), objJointVentureAccountingBean.getPartnerCode(), objJointVentureAccountingBean.getVoyageCode(), objJointVentureAccountingBean.getJvAccountDate(), objJointVentureAccountingBean.getCommencementDate(), objJointVentureAccountingBean.getCompletionDate(), objJointVentureAccountingBean.getAgreementNo(), objJointVentureAccountingBean.getSharingPercentage(), objJointVentureAccountingBean.getJvType(), objJointVentureAccountingBean.getRevenueTotal(),
					objJointVentureAccountingBean.getOperatingCostTotal(), objJointVentureAccountingBean.getFinalAmount(),userDetails.getUserId(), objJointVentureAccountingBean.getCurrencyCode(), "C003", objJointVentureAccountingBean.getPartnerName(), objJointVentureAccountingBean.getVesselOperatorCode()

			
			});
			UserLog userLog = userlogDao.userLogForInsert(objJointVentureAccountingBean,objJointVentureAccountingBean.getjVAccountCode(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objJointVentureAccountingBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;

	}

	private boolean saveJVAccountDetail(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<JointVentureAccountingDetailBean> alDetailList = objJointVentureAccountingBean.getDetail();
			for (JointVentureAccountingDetailBean objJointVentureAccountingDetailBean : alDetailList) {
				String sJVDtlNo = getJVDtlAccountNo();
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				jdbcTemplate.update(JointVentureAccountingQueryUtil.SAVE_JV_ACCOUNTING_DTL, new Object[] { sJVDtlNo, objJointVentureAccountingBean.getjVAccountCode(), objJointVentureAccountingDetailBean.getPol(), objJointVentureAccountingDetailBean.getPod(), objJointVentureAccountingDetailBean.getSlotCode(), objJointVentureAccountingDetailBean.getPoolQuoteCode(), objJointVentureAccountingDetailBean.getD20(), objJointVentureAccountingDetailBean.getD40(), objJointVentureAccountingDetailBean.getM20(), objJointVentureAccountingDetailBean.getM40(), objJointVentureAccountingDetailBean.getUnit20(), objJointVentureAccountingDetailBean.getUnit40(),
						objJointVentureAccountingDetailBean.getTotal(), objJointVentureAccountingDetailBean.getAmount() });
				UserLog userLog = userlogDao.userLogForInsert(objJointVentureAccountingDetailBean,sJVDtlNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objJointVentureAccountingDetailBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

	private boolean saveJVAccountOperatingCost(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JointVentureOperatingCostBean objJointVentureOperatingCostBean = objJointVentureAccountingBean.getOperatingCostDetail();

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JointVentureAccountingQueryUtil.SAVE_JV_OPERATING_COST,
					new Object[] { objJointVentureAccountingBean.getjVAccountCode(), objJointVentureOperatingCostBean.getPortCost(), objJointVentureOperatingCostBean.getAgencyCost(), objJointVentureOperatingCostBean.getCharterHireCostAmount(), objJointVentureOperatingCostBean.getSundryExpenses(), objJointVentureOperatingCostBean.getOtherCost(), objJointVentureOperatingCostBean.getBunkerFuelOilQty(), objJointVentureOperatingCostBean.getBunkerFuelOilAmt(), objJointVentureOperatingCostBean.getBunkerFuelOilRate(), objJointVentureOperatingCostBean.getBunkerGasOilQty(), objJointVentureOperatingCostBean.getBunkerGasOilRate(),
							objJointVentureOperatingCostBean.getBunkerGasOilAmount(), objJointVentureOperatingCostBean.getCharterHireCostTime(), objJointVentureOperatingCostBean.getCharterHireCostRate(), objJointVentureOperatingCostBean.getCharterHireCostAmount(), objJointVentureOperatingCostBean.getOffHireCostTime(), objJointVentureOperatingCostBean.getOffHireCostRate(), objJointVentureOperatingCostBean.getOffHireCostAmount(), objJointVentureOperatingCostBean.getBunkerFOConsumptionQty(), objJointVentureOperatingCostBean.getBunkerFOConsumptionRate(), objJointVentureOperatingCostBean.getBunkerFOConsumptionAmount(),
							objJointVentureOperatingCostBean.getBunkerGOConsumptionQty(), objJointVentureOperatingCostBean.getBunkerGOConsumptionRate(), objJointVentureOperatingCostBean.getBunkerGOConsumptionAmount(), });
			UserLog userLog = userlogDao.userLogForInsert(objJointVentureOperatingCostBean,objJointVentureAccountingBean.getjVAccountCode(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objJointVentureOperatingCostBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

	@Override
	public JointVentureAccountingBean getJvAccountDetail(String sJvAccountNo) {
		JointVentureAccountingBean objJointVentureAccountingBean = new JointVentureAccountingBean();
		objJointVentureAccountingBean = getJvAccountHeaderDtl(sJvAccountNo, objJointVentureAccountingBean);
		objJointVentureAccountingBean = getJvAccountDetailList(sJvAccountNo, objJointVentureAccountingBean);
		objJointVentureAccountingBean = getJvAccountOperatingCostDtl(sJvAccountNo, objJointVentureAccountingBean);
		return objJointVentureAccountingBean;
	}

	public JointVentureAccountingBean getJvAccountHeaderDtl(String sJvAccountNo, JointVentureAccountingBean objJointVentureAccountingBean) {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objJointVentureAccountingBean = jdbcTemplate.queryForObject(JointVentureAccountingQueryUtil.GET_JV_ACCT_HDR_DTL, new Object[] { sJvAccountNo }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objJointVentureAccountingBean;

	}

	public JointVentureAccountingBean getJvAccountDetailList(String sJvAccountNo, JointVentureAccountingBean objJointVentureAccountingBean) {
		List<JointVentureAccountingDetailBean> alJvDetailList = new ArrayList<JointVentureAccountingDetailBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			alJvDetailList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_JV_ACCT_DTL_LIST, new Object[] { sJvAccountNo }, new BeanPropertyRowMapper<JointVentureAccountingDetailBean>(JointVentureAccountingDetailBean.class));
			objJointVentureAccountingBean.setDetail(alJvDetailList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objJointVentureAccountingBean;
	}

	public JointVentureAccountingBean getJvAccountOperatingCostDtl(String sJvAccountNo, JointVentureAccountingBean objJointVentureAccountingBean) {
		try {
			JointVentureOperatingCostBean objJointVentureOperatingCostBean = new JointVentureOperatingCostBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objJointVentureOperatingCostBean = jdbcTemplate.queryForObject(JointVentureAccountingQueryUtil.GET_JV_OPERATING_COST, new Object[] { sJvAccountNo }, new BeanPropertyRowMapper<JointVentureOperatingCostBean>(JointVentureOperatingCostBean.class));
			objJointVentureAccountingBean.setOperatingCostDetail(objJointVentureOperatingCostBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objJointVentureAccountingBean;
	}

	@Override
	public boolean deleteJVAccounting(String sJvAccountNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isDeleted = false;
		try {
			JointVentureAccountingBean jointVentureAccountingBean = getJvAccountDetailforEdit(sJvAccountNo);
			List<JointVentureAccountingDetailBean> oldDetail = jointVentureAccountingBean.getDetail();
			JointVentureOperatingCostBean oldOperatingCost = jointVentureAccountingBean.getOperatingCostDetail();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int i = jdbcTemplate.update(JointVentureAccountingQueryUtil.DELETE_OPERATING_COST, new Object[] { sJvAccountNo });
			i = jdbcTemplate.update(JointVentureAccountingQueryUtil.DELETE_JV_ACCT_DTL, new Object[] { sJvAccountNo });
			i = jdbcTemplate.update(JointVentureAccountingQueryUtil.DELETE_JV_ACCT_HDR, new Object[] { sJvAccountNo });
			if (i != 0){
				isDeleted = true;
				UserLog userLog = userlogDao.userLogForDelete(jointVentureAccountingBean, sJvAccountNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(jointVentureAccountingBean, userLog, null);
				for(JointVentureAccountingDetailBean bean : oldDetail ){
					UserLog userLog1 = userlogDao.userLogForDelete(bean, sJvAccountNo, userDetails.getUserId());
					auditLogDao.auditLogForDelete(bean, userLog1, null);
				}
				UserLog userLog2 = userlogDao.userLogForDelete(oldOperatingCost, sJvAccountNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldOperatingCost, userLog2, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteJVAccounting list", e);
		}
		return isDeleted;
	}

	@Override
	public JointVentureAccountingBean getJvAccountDetailforEdit(String sJvAccountNo) {
		JointVentureAccountingBean objJointVentureAccountingBean = new JointVentureAccountingBean();
		objJointVentureAccountingBean = getJvAccountHeaderDtlForEdit(sJvAccountNo, objJointVentureAccountingBean);
		objJointVentureAccountingBean.setSectorCode(getSectorCode(objJointVentureAccountingBean.getVoyageCode()));
		objJointVentureAccountingBean = getJvAccountDetailListForEdit(sJvAccountNo, objJointVentureAccountingBean);
		objJointVentureAccountingBean = getJvAccountOperatingCostDtlForEdit(sJvAccountNo, objJointVentureAccountingBean);
		return objJointVentureAccountingBean;
	}

	public JointVentureAccountingBean getJvAccountHeaderDtlForEdit(String sJvAccountNo, JointVentureAccountingBean objJointVentureAccountingBean) {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objJointVentureAccountingBean = jdbcTemplate.queryForObject(JointVentureAccountingQueryUtil.GET_JV_ACCT_HDR_DTL_EDIT, new Object[] { sJvAccountNo }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objJointVentureAccountingBean;

	}

	public JointVentureAccountingBean getJvAccountDetailListForEdit(String sJvAccountNo, JointVentureAccountingBean objJointVentureAccountingBean) {
		List<JointVentureAccountingDetailBean> alJvTempDetailList = new ArrayList<JointVentureAccountingDetailBean>();
		List<JointVentureAccountingDetailBean> alJvDetailList = new ArrayList<JointVentureAccountingDetailBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			alJvTempDetailList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_JV_ACCT_DTL_LIST_EDIT, new Object[] { sJvAccountNo }, new BeanPropertyRowMapper<JointVentureAccountingDetailBean>(JointVentureAccountingDetailBean.class));

			for (JointVentureAccountingDetailBean objVentureAccountingDetailBean : alJvTempDetailList) {
				List<JointVentureAccountingBean> alPoolQuoteList = getPoolQuoteList(objJointVentureAccountingBean, objVentureAccountingDetailBean);
				objVentureAccountingDetailBean.setPoolQuoteList(alPoolQuoteList);
				alJvDetailList.add(objVentureAccountingDetailBean);
			}
			objJointVentureAccountingBean.setDetail(alJvDetailList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objJointVentureAccountingBean;
	}

	public List<JointVentureAccountingBean> getPoolQuoteList(JointVentureAccountingBean objJointVentureAccountingBean, JointVentureAccountingDetailBean objVentureAccountingDetailBean) {

		List<JointVentureAccountingBean> lPooledQuoteList = new ArrayList<JointVentureAccountingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPooledQuoteList = jdbcTemplate.query(JointVentureAccountingQueryUtil.GET_POOLED_QUOTE_LIST, new Object[] { objJointVentureAccountingBean.getSectorCode(), objVentureAccountingDetailBean.getPol(), objVentureAccountingDetailBean.getPod(), objVentureAccountingDetailBean.getSlotCode(), CommonUtil.convertSqlDateFormate(objJointVentureAccountingBean.getCommencementDate()), CommonUtil.convertSqlDateFormate(objJointVentureAccountingBean.getCompletionDate()) }, new BeanPropertyRowMapper<JointVentureAccountingBean>(JointVentureAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Pooled Quote list", e);
		}
		return lPooledQuoteList;

	}

	public JointVentureAccountingBean getJvAccountOperatingCostDtlForEdit(String sJvAccountNo, JointVentureAccountingBean objJointVentureAccountingBean) {
		try {
			JointVentureOperatingCostBean objJointVentureOperatingCostBean = new JointVentureOperatingCostBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objJointVentureOperatingCostBean = jdbcTemplate.queryForObject(JointVentureAccountingQueryUtil.GET_JV_OPERATING_COST, new Object[] { sJvAccountNo }, new BeanPropertyRowMapper<JointVentureOperatingCostBean>(JointVentureOperatingCostBean.class));
			objJointVentureAccountingBean.setOperatingCostDetail(objJointVentureOperatingCostBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		}
		return objJointVentureAccountingBean;
	}

	@Override
	public boolean updateJVAccounting(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;

		isSuccess = updateJVAccountsHeader(objJointVentureAccountingBean);
		isSuccess = updateJVAccountDetail(objJointVentureAccountingBean);
		isSuccess = updateJVAccountOperatingCost(objJointVentureAccountingBean);

		return isSuccess;
	}

	private boolean updateJVAccountsHeader(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JointVentureAccountingBean jointVentureAccountingBean = getJvAccountDetailforEdit(objJointVentureAccountingBean.getjVAccountCode());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JointVentureAccountingQueryUtil.UPDATE_JV_ACCOUNTING_HDR, new Object[] { objJointVentureAccountingBean.getVesselCode(), objJointVentureAccountingBean.getPartnerCode(), objJointVentureAccountingBean.getVoyageCode(), objJointVentureAccountingBean.getJvAccountDate(), objJointVentureAccountingBean.getCommencementDate(), objJointVentureAccountingBean.getCompletionDate(), objJointVentureAccountingBean.getAgreementNo(), objJointVentureAccountingBean.getSharingPercentage(), objJointVentureAccountingBean.getJvType(), objJointVentureAccountingBean.getRevenueTotal(), objJointVentureAccountingBean.getOperatingCostTotal(),
					objJointVentureAccountingBean.getFinalAmount(), userDetails.getUserId(), objJointVentureAccountingBean.getCurrencyCode(), "C003", objJointVentureAccountingBean.getPartnerName(), objJointVentureAccountingBean.getVesselOperatorCode(), objJointVentureAccountingBean.getjVAccountCode()

			});
			UserLog userLog = userlogDao.userLogForUpdate(jointVentureAccountingBean, objJointVentureAccountingBean, objJointVentureAccountingBean.getjVAccountCode(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(jointVentureAccountingBean, objJointVentureAccountingBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

	private void deleteJVDetailList(String sJVAccountNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		JointVentureAccountingBean jointVentureAccountingBean = getJvAccountDetailforEdit(sJVAccountNo);
		List<JointVentureAccountingDetailBean> oldDetail = jointVentureAccountingBean.getDetail();
		jdbcTemplate.update(JointVentureAccountingQueryUtil.DELETE_JV_ACCT_DTL, new Object[] { sJVAccountNo });
		for(JointVentureAccountingDetailBean bean : oldDetail ){
			UserLog userLog1 = userlogDao.userLogForDelete(bean, sJVAccountNo, userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog1, null);
		}
	}

	private boolean updateJVAccountDetail(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			List<JointVentureAccountingDetailBean> alDetailList = objJointVentureAccountingBean.getDetail();
			deleteJVDetailList(objJointVentureAccountingBean.getjVAccountCode());
			for (JointVentureAccountingDetailBean objJointVentureAccountingDetailBean : alDetailList) {
				String sJVDtlNo = getJVDtlAccountNo();
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				jdbcTemplate.update(JointVentureAccountingQueryUtil.SAVE_JV_ACCOUNTING_DTL, new Object[] { sJVDtlNo, objJointVentureAccountingBean.getjVAccountCode(), objJointVentureAccountingDetailBean.getPol(), objJointVentureAccountingDetailBean.getPod(), objJointVentureAccountingDetailBean.getSlotCode(), objJointVentureAccountingDetailBean.getPoolQuoteCode(), objJointVentureAccountingDetailBean.getD20(), objJointVentureAccountingDetailBean.getD40(), objJointVentureAccountingDetailBean.getM20(), objJointVentureAccountingDetailBean.getM40(), objJointVentureAccountingDetailBean.getUnit20(), objJointVentureAccountingDetailBean.getUnit40(),
						objJointVentureAccountingDetailBean.getTotal(), objJointVentureAccountingDetailBean.getAmount() });
				UserLog userLog = userlogDao.userLogForInsert(objJointVentureAccountingDetailBean,sJVDtlNo, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objJointVentureAccountingDetailBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

	private void deleteJVOperatingCost(String sJVAccountNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		JointVentureAccountingBean jointVentureAccountingBean = getJvAccountDetailforEdit(sJVAccountNo);
		JointVentureOperatingCostBean oldOperatingCost = jointVentureAccountingBean.getOperatingCostDetail();
		jdbcTemplate.update(JointVentureAccountingQueryUtil.DELETE_OPERATING_COST, new Object[] { sJVAccountNo });
		UserLog userLog2 = userlogDao.userLogForDelete(oldOperatingCost, sJVAccountNo, userDetails.getUserId());
		auditLogDao.auditLogForDelete(oldOperatingCost, userLog2, null);
	}

	private boolean updateJVAccountOperatingCost(JointVentureAccountingBean objJointVentureAccountingBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JointVentureOperatingCostBean objJointVentureOperatingCostBean = objJointVentureAccountingBean.getOperatingCostDetail();
			deleteJVOperatingCost(objJointVentureAccountingBean.getjVAccountCode());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JointVentureAccountingQueryUtil.SAVE_JV_OPERATING_COST,
					new Object[] { objJointVentureAccountingBean.getjVAccountCode(), objJointVentureOperatingCostBean.getPortCost(), objJointVentureOperatingCostBean.getAgencyCost(), objJointVentureOperatingCostBean.getCharterHireCostAmount(), objJointVentureOperatingCostBean.getSundryExpenses(), objJointVentureOperatingCostBean.getOtherCost(), objJointVentureOperatingCostBean.getBunkerFuelOilQty(), objJointVentureOperatingCostBean.getBunkerFuelOilAmt(), objJointVentureOperatingCostBean.getBunkerFuelOilRate(), objJointVentureOperatingCostBean.getBunkerGasOilQty(), objJointVentureOperatingCostBean.getBunkerGasOilRate(),
							objJointVentureOperatingCostBean.getBunkerGasOilAmount(), objJointVentureOperatingCostBean.getCharterHireCostTime(), objJointVentureOperatingCostBean.getCharterHireCostRate(), objJointVentureOperatingCostBean.getCharterHireCostAmount(), objJointVentureOperatingCostBean.getOffHireCostTime(), objJointVentureOperatingCostBean.getOffHireCostRate(), objJointVentureOperatingCostBean.getOffHireCostAmount(), objJointVentureOperatingCostBean.getBunkerFOConsumptionQty(), objJointVentureOperatingCostBean.getBunkerFOConsumptionRate(), objJointVentureOperatingCostBean.getBunkerFOConsumptionAmount(),
							objJointVentureOperatingCostBean.getBunkerGOConsumptionQty(), objJointVentureOperatingCostBean.getBunkerGOConsumptionRate(), objJointVentureOperatingCostBean.getBunkerGOConsumptionAmount(), });
			UserLog userLog = userlogDao.userLogForInsert(objJointVentureOperatingCostBean,objJointVentureAccountingBean.getjVAccountCode(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objJointVentureOperatingCostBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}
}
