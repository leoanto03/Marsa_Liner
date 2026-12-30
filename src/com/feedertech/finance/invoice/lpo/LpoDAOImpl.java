package com.feedertech.finance.invoice.lpo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherMsgUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class LpoDAOImpl implements LpoDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(LpoDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;

	@Override
	public List<LpoListBean> getSupplierList() throws CustomException {
		try {
			List<LpoListBean> supplierList = jdbcTemplate.query(LpoQueryUtil.sGetSupplierList, new BeanPropertyRowMapper<>(
					LpoListBean.class));
			return supplierList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
			throw new CustomException("Error in Get Supplie List");
		}

	}

	@Override
	public List<LpoListBean> getSupplierCur(String supplierCode) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<LpoListBean> supplierCurList = new ArrayList<>();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetSupplierCurrRate, new Object[] { supplierCode });

			for (Map row : rows) {
				LpoListBean objLpoListBean = new LpoListBean();
				objLpoListBean.setCurrency((String) row.get("currency"));
				objLpoListBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				supplierCurList.add(objLpoListBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return supplierCurList;
	}

	@Override
	public List<LpoListBean> getPurchaseCur(String purchaseNo) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<LpoListBean> purchaseCurList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetPurchaseCurrRate, new Object[] { purchaseNo });
			for (Map row : rows) {
				LpoListBean objLpoListBean = new LpoListBean();
				objLpoListBean.setCurrency((String) row.get("currency"));
				objLpoListBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				purchaseCurList.add(objLpoListBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return purchaseCurList;
	}

	@Override
	public List<LpoDetailBean> getAccountList() throws CustomException {
		// TODO Auto-generated method stub
		try {

			List<LpoDetailBean> accountList = jdbcTemplate.query(LpoQueryUtil.subGroupBuisness, new BeanPropertyRowMapper<>(
					LpoDetailBean.class));
			return accountList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
	}

	@Override
	public LpoResultBean addLpo(LpoListBean objLpoListBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		LpoResultBean objResultBean = new LpoResultBean();
		try {
			String sLpoCode = generateLpoNo(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			objLpoListBean.setLpoNo(sLpoCode);
			String sRefNo = getLpoRefernceNo(objLpoListBean.getCompany(), objLpoListBean.getLpoNo());
			System.out.println("sRefNo=" + sRefNo);
			objLpoListBean.setRefNo(sRefNo);
			int iTemp = jdbcTemplate.update(LpoQueryUtil.sAddLpo, new Object[] { sLpoCode, objLpoListBean.getLpoDate(), objLpoListBean.getSupplier(),
					objLpoListBean.getCurrency(), objLpoListBean.getExchangeRate(), objLpoListBean.getDescription(), objLpoListBean.getTcAmount(),
					objLpoListBean.getBcAmount(), objLpoListBean.getCompany(), objLpoListBean.getUserId(),
					AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, objLpoListBean.getRefNo() });

			saveLpoCreditHeaderProcedureCall(objLpoListBean);
			if (iTemp > 0) {
				UserLog userLog = userlogDao.userLogForInsert(objLpoListBean, sLpoCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objLpoListBean, userLog, null);
				saveLpoDetail(objLpoListBean, objLpoListBean.getRefNo());
			}

			objResultBean.setLpoNo(objLpoListBean.getLpoNo());
			objResultBean.setSuccess(true);
		} catch(DuplicateKeyException e){
			e.printStackTrace();
			if(!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && 
					e.getMessage().contains("lpo_uq")){
				objResultBean.setMessage("Duplicate values occured.");
			}
		}

		return objResultBean;

	}
	
	public String getLpoRefernceNo(String sCompanyCode, String sInvoiceNo) {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(DanaosToSimaMigrationQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(DanaosToSimaMigrationQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}

	private boolean saveLpoCreditHeaderProcedureCall(LpoListBean objLpoListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objLpoListBean.getLpoNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objLpoListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objLpoListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objLpoListBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objLpoListBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objLpoListBean.getLpoDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objLpoListBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objLpoListBean.getSupplier());
			objGeneralLedgerProcedureBean.setRefNo(objLpoListBean.getRefNo());
			isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);
			
		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
		
	}

	public boolean saveLpoDetail(LpoListBean objLpoListBean, String refNo) {
		
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


		// code added for inter-company transaction
		try {
			
			String sLpoCode= "";
			List<LpoDetailBean> alDetailList = objLpoListBean.getLpoDetail();
			for (LpoDetailBean objLpoDetailBean : alDetailList) {

				objLpoDetailBean.setSubGrpCode(objLpoDetailBean.getAccountHeadCode().substring(0, 4));
				if (objLpoDetailBean.getShortDetail() == null || objLpoDetailBean.getShortDetail().equalsIgnoreCase("")) {
					objLpoDetailBean.setShortDetail("TEST");
				}

				jdbcTemplate.update(
						LpoQueryUtil.SAVE_LPO_DTL,
						new Object[] { objLpoListBean.getLpoNo(), objLpoDetailBean.getAccountHeadCode(), objLpoDetailBean.getShortDetail(),
								objLpoDetailBean.getCurrency(), objLpoDetailBean.getExchangeRate(), objLpoDetailBean.getBcAmount(),
								objLpoDetailBean.getTcAmount(), objLpoDetailBean.getDepartmentCode(), objLpoDetailBean.getVesselCode(),
								objLpoDetailBean.getVoyageCode(), objLpoDetailBean.getSectorCode(), objLpoDetailBean.getSubGrpCode(),
								objLpoDetailBean.getSiNo(), objLpoDetailBean.getSubAccountCode(), objLpoDetailBean.getEmployeeCode(),
								objLpoDetailBean.getPortCode(), objLpoDetailBean.getAgentCode(), objLpoDetailBean.getCountryCode(),
								objLpoDetailBean.getCustomerCode(), objLpoDetailBean.getSupplierCode(), objLpoDetailBean.getDesignationCode(),
								objLpoDetailBean.getCompanyCode(), objLpoDetailBean.getCostCenter(), objLpoDetailBean.getQuantityGO(),
								objLpoDetailBean.getQuantityFO(), objLpoDetailBean.getPortSequence(), refNo,objLpoDetailBean.getAssetCode() });
				UserLog userLog = userlogDao.userLogForInsert(objLpoDetailBean, objLpoListBean.getLpoNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objLpoDetailBean, userLog, null);
			
			}
			jdbcTemplate.queryForList(LpoQueryUtil.LPO_INTER_CMPNY,new Object[] {objLpoListBean.getLpoNo()});

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	public String generateJournalVoucherNumber(String sLocnName) throws CustomException {
		String journalVochNumber = null;
		String query;
		String append = null;
		int len;

		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			sCurrentYear = sCurrentYear.substring(2);
			append = "J" + "DUBAI" + sCurrentYear;
			query = "select '" + append + "' ";
			len = append.length() + 1;
			String generateVoucherNo1_latest = " || nvl(lpad(to_char(max(to_number(substr(JOURNAL_NO," + len + ")))+1), "
					+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO," + len + ")))+1)),"
					+ "1,2,2,2,length(to_char(max(to_number(substr(JOURNAL_NO," + len + ")))+1))),"
					+ "'0'),'01') As JvNum from journalvoucher_hdr where JOURNAL_NO like ";

			query = query + generateVoucherNo1_latest + "'" + append + "%' AND JOURNAL_DATE > TO_DATE('01/01/2008','DD/MM/YYYY')";

			Map JVNum = jdbcTemplate.queryForMap(query);

			journalVochNumber = (String) JVNum.get("JvNum");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
		}

		return journalVochNumber;
	}

	@Override
	public List<LpoListBean> getLpoAccountListDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<LpoListBean> acctDrpDwn = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetSubGridAcctDtlDrpDwn);
			for (Map row : rows) {
				LpoListBean bean = new LpoListBean();
				bean.setId((String) row.get("accountHeadCode"));
				bean.setText((String) row.get("accountHeadCode")+"-"+(String) row.get("accountHeadName"));
				bean.setAccountHeadCode((String) row.get("accountHeadCode"));
				bean.setAccountHeadName((String) row.get("accountHeadName"));
				bean.setCurrency((String) row.get("currency"));
				if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
					bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
				}
				acctDrpDwn.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}

	public String generateLpoNo(String fullYear) throws CustomException {
		String lpoNo = "";
		String sIndex = "LPO" + fullYear.substring(2);
		lpoNo = jdbcTemplate.queryForObject(LpoQueryUtil.sGenerateLpoNo, new Object[] { sIndex,sIndex,sIndex+"%" }, String.class);
		return lpoNo;
	}

	public String generateLpoCode(String userId) {
		String PINId = null;
		String ID = "";
		String append = "";
		String query = "";
		String location = "";
		String lpoCode = "";
		int len;
		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		Date date = new Date();
		String strDate = dateFormat.format(date);
		String fullYear = strDate.substring(0, 4);

		List<Map<String, Object>> companyLocRows = jdbcTemplate.queryForList(LpoQueryUtil.getCompanyLocation, new Object[] { userId });
		for (Map row : companyLocRows) {
			location = (String) row.get("location");
		}
		String locationName = location.substring(0, 2);
		if (!"DU".equals(locationName)) {
			append = "LPOSH" + locationName + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
			len = append.length() + 1;
			query = "select '" + append + "' ";
			String generateInvoiceNo1_latest = "|| nvl(lpad(to_char(max(to_number(" + "substr(LPO_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(LPO_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max("
					+ "to_number(substr(LPO_NO," + len + ")))+1))),'0'),'00001') as lpo_no from " + "lpo_hdr where LPO_NO like ";

			query = query + generateInvoiceNo1_latest + "'" + append + "%'";

		} else {
			append = "LPOSH" + Math.abs(Integer.parseInt(fullYear.substring(2, 4)));
			len = append.length() + 1;
			query = "select '" + append + "' ";
			String generateInvoiceNo_latest = "|| nvl(lpad(to_char(max(to_number(substr(" + "LPO_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(LPO_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char"
					+ "(max(to_number(substr(LPO_NO," + len + ")))+1))),'0'),'00001') as lpo_no " + " from LPO_hdr	where LPO_NO like ";

			query = query + generateInvoiceNo_latest + "'" + append + "%'";
		}
		List<Map<String, Object>> lpoRows = jdbcTemplate.queryForList(query);
		for (Map row1 : lpoRows) {
			lpoCode = (String) row1.get("lpo_no");
		}
		return lpoCode;

	}

	@Override
	public List<LpoListBean> getPurchaseInvHdrList(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		List<LpoListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		try {
			System.out.println(formCode);
			rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetLpoHdrList, new Object[] { formCode, userId });
			for (Map row : rows) {
				LpoListBean objLpoBean = new LpoListBean();
				objLpoBean.setLpoNo((String) row.get("lpoNo"));
				objLpoBean.setLpoDate((String) row.get("lpoDate"));
				// objLpoBean.setPurchaseOrderNo((String)
				// row.get("purchaseNo"));
				objLpoBean.setSupplier((String) row.get("supplier"));
				objLpoBean.setUrIsDelete((String) row.get("urIsDelete"));
				objLpoBean.setUrIsEdit((String) row.get("urIsEdit"));
				objLpoBean.setUrIsPrint((String) row.get("urIsPrint"));
				objLpoBean.setUrIsView((String) row.get("urIsView"));
				objLpoBean.setSupplier((String) row.get("supplierName"));
				objLpoBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objLpoBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				// objLpoBean.setPartyInvoiceNo((String)
				// row.get("partyInvoiceNo"));
				// objLpoBean.setPartyInvoiceDate((String)
				// row.get("partyInvoiceDate"));
				objLpoBean.setCompany((String) row.get("company"));
				objLpoBean.setCurrency((String) row.get("currency"));
				objLpoBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objLpoBean.setDescription((String) row.get("description"));
				// objLpoBean.setDueDate((String) row.get("dueDate"));
				purInvLstListBean.add(objLpoBean);
			}

			try {
				LpoListBean beanLog = new LpoListBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return purInvLstListBean;
	}

	
	@Override
	public List<LpoListBean> getPurchaseInvsearchListBean(String formCode, String userId,String sLpoNo) throws CustomException {
		// TODO Auto-generated method stub
		List<LpoListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		try {
			System.out.println(formCode);
			rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetLpoHdrSearchList, new Object[] { formCode, userId,checkData(sLpoNo).toUpperCase()});
			for (Map row : rows) {
				LpoListBean objLpoBean = new LpoListBean();
				objLpoBean.setLpoNo((String) row.get("lpoNo"));
				objLpoBean.setLpoDate((String) row.get("lpoDate"));
				// objLpoBean.setPurchaseOrderNo((String)
				// row.get("purchaseNo"));
				objLpoBean.setSupplier((String) row.get("supplier"));
				objLpoBean.setUrIsDelete((String) row.get("urIsDelete"));
				objLpoBean.setUrIsEdit((String) row.get("urIsEdit"));
				objLpoBean.setUrIsPrint((String) row.get("urIsPrint"));
				objLpoBean.setUrIsView((String) row.get("urIsView"));
				objLpoBean.setSupplier((String) row.get("supplierName"));
				objLpoBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objLpoBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				// objLpoBean.setPartyInvoiceNo((String)
				// row.get("partyInvoiceNo"));
				// objLpoBean.setPartyInvoiceDate((String)
				// row.get("partyInvoiceDate"));
				objLpoBean.setCompany((String) row.get("company"));
				objLpoBean.setCurrency((String) row.get("currency"));
				objLpoBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objLpoBean.setDescription((String) row.get("description"));
				// objLpoBean.setDueDate((String) row.get("dueDate"));
				purInvLstListBean.add(objLpoBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return purInvLstListBean;
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	public ArrayList<LpoDetailBean> getPurchaseInvDtlList(String purchaseInvoiceNo) throws CustomException {
		ArrayList<LpoDetailBean> dtlDataList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetLpoDtlList, new Object[] { purchaseInvoiceNo });
			for (Map row : rows) {
				LpoDetailBean objLpoDetailBean = new LpoDetailBean();
				objLpoDetailBean.setAccountHeadCode((String) row.get("ACCT_NAME"));
				objLpoDetailBean.setShortDetail((String) row.get("ACCT_DETAILS"));
				objLpoDetailBean.setCurrency((String) row.get("currency"));
				objLpoDetailBean.setExchangeRate((double) row.get("exchange_Rate"));
				objLpoDetailBean.setBcAmount((double) row.get("AMOUNT_USD"));
				objLpoDetailBean.setTcAmount((double) row.get("AMOUNT_LOCAL"));
				objLpoDetailBean.setVesselCode((String) row.get("vessel"));
				objLpoDetailBean.setVoyageCode((String) row.get("voyage"));
				objLpoDetailBean.setSectorCode((String) row.get("sector"));
				objLpoDetailBean.setSiNo((Integer) row.get("sl_no"));
				objLpoDetailBean.setSubAccountCode((String) row.get("sub_account_code"));
				dtlDataList.add(objLpoDetailBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	@Override
	public boolean deleteLpo(String invoiceNo) throws CustomException {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

		
			int val = jdbcTemplate.update(LpoQueryUtil.deleteLpoDtl, invoiceNo);
			LpoListBean oldLpoListBean = getLpoHeaderDetail(invoiceNo);
			List<LpoDetailBean> lPINDetList =  getLpoDetailList(invoiceNo);

			if (val > 0) {
				jdbcTemplate.update(LpoQueryUtil.deleteLpoHdr, invoiceNo);
				jdbcTemplate.update(LpoQueryUtil.deleteLedger, invoiceNo);
						
				UserLog	userLog = userlogDao.userLogForDelete(oldLpoListBean,oldLpoListBean.getLpoNo(), userDetails.getUserId());
			    auditLogDao.auditLogForDelete(oldLpoListBean, userLog, null);
			/* UserLog userLog = userlogDao.userLogForDelete(lPINDetList,oldLpoListBean.getLpoNo() , userDetails.getUserId());
			    auditLogDao.auditLogForDelete(lPINDetList, userLog, null);	*/
			
			}
			isDeleted = true;
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete LPO", e);
			throw new CustomException("Error in Delete LPO");
		}

		return isDeleted;
	}

	/**
	 * get Company List ***************
	 * 
	 */
	@Override
	public List<LpoListBean> getCompanyList() throws CustomException {
		try {

			List<LpoListBean> companyList = jdbcTemplate.query(LpoQueryUtil.sCompanyDropDown, new BeanPropertyRowMapper<>(
					LpoListBean.class));
			return companyList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
			throw new CustomException("Error in Get company List");
		}

	}

	/**
	 * get Sub Group Acct List ***************
	 * 
	 */
	@Override
	public List<LpoListBean> getSubGroupListDrpDwn() throws CustomException {
		List<LpoListBean> lSubGroupList = null;
		LpoListBean bean = null;
		try {

			lSubGroupList = jdbcTemplate.query(LpoQueryUtil.sGetSubGroupAccountList, new BeanPropertyRowMapper<>(LpoListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Sub Group Acct List", e);
		}
		return lSubGroupList;
	}

	@Override
	public List<LpoListBean> getSubGrpAccountList(String subGrp) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<LpoListBean> acctDrpDwn = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LpoQueryUtil.sGetSubGrpAcctDtlDrpDwn, new Object[] { subGrp });
			for (Map row : rows) {
				LpoListBean bean = new LpoListBean();
				bean.setId((String) row.get("accountHeadCode"));
				bean.setText((String) row.get("accountHeadName"));
				bean.setAccountHeadCode((String) row.get("accountHeadCode"));
				bean.setAccountHeadName((String) row.get("accountHeadName"));
				bean.setCurrency((String) row.get("currency"));
				if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
					bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
				}
				acctDrpDwn.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}

	@Override
	public List<LpoListBean> getSubAccountList() throws CustomException {
		List<LpoListBean> lSubAccountList = new ArrayList<>();
		try {

			lSubAccountList = jdbcTemplate.query(LpoQueryUtil.sGetSubAcctList, new BeanPropertyRowMapper<>(LpoListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
			throw new CustomException("Error in Get lSubAccountList List");
		}
		return lSubAccountList;
	}

	@Override
	public LpoListBean getLpoDetail(String sLpoNo) {
		LpoListBean objLpoListBean = new LpoListBean();
		try {
			objLpoListBean = getLpoHeaderDetail(sLpoNo);
			List<LpoDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getLpoDetailList(sLpoNo);
			objLpoListBean.setLpoDetail(lDetailList);

		} catch (CustomException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objLpoListBean;
	}

	private LpoListBean getLpoHeaderDetail(String sLpoNo) {
		LpoListBean objLpoListBean = new LpoListBean();
		try {

			objLpoListBean = jdbcTemplate.queryForObject(LpoQueryUtil.GET_LPO_HDR, new Object[] { sLpoNo }, new BeanPropertyRowMapper<>(
					LpoListBean.class));
			objLpoListBean.setSubAccountCodeList(getSubAccountList());
			objLpoListBean.setpOList(getPurchaseNoEdit());
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getJvAccountDetail list", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objLpoListBean;
	}

	public List<LpoDetailBean> getLpoDetailList(String purchaseInvoiceNo) throws CustomException {
		List<LpoDetailBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(LpoQueryUtil.GET_LPO_DTL, new Object[] { purchaseInvoiceNo }, new BeanPropertyRowMapper<>(
					LpoDetailBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	public List<LpoListBean> getPurchaseNoEdit() throws CustomException {
		try {

			List<LpoListBean> purchaseNoList = jdbcTemplate.query(LpoQueryUtil.sGetPurchaseNoEdit, new BeanPropertyRowMapper<>(
					LpoListBean.class));
			return purchaseNoList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
			throw new CustomException("Error in Get Purchase No List");
		}

	}

	@Override
	public boolean updateLpo(LpoListBean objLpoBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String lpoNo="";
			       LpoListBean oldLpoListBean = getLpoHeaderDetail(objLpoBean.getLpoNo());
			        List<LpoDetailBean> lPINDetList =  getLpoDetailList(lpoNo);
		            int iTemp = jdbcTemplate.update(
					LpoQueryUtil.sUpdateLpo,
					new Object[] { objLpoBean.getLpoDate(), objLpoBean.getSupplier(), objLpoBean.getCurrency(), objLpoBean.getExchangeRate(),
							objLpoBean.getDescription(), objLpoBean.getBcAmount(), objLpoBean.getTcAmount(), userDetails.getUserId(),
							objLpoBean.getCompany(), objLpoBean.getLpoNo()
							

					});
		            /*UserLog userLog = userlogDao.userLogForUpdate(oldLpoListBean, objLpoBean, objLpoBean.getLpoNo(), userDetails.getUserId());
					auditLogDao.auditLogForUpdate(oldLpoListBean, objLpoBean, userLog, null);*/
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LpoQueryUtil.getRefNo, new Object[] { objLpoBean.getLpoNo() });
			for (Map row : rows) {
				objLpoBean.setRefNo(String.valueOf(row.get("ref_no")));
			}
			if (iTemp > 0) {
				jdbcTemplate.update(LpoQueryUtil.deleteLpoDtl, objLpoBean.getLpoNo());
				deleteLpoHeaderProcedureCall(objLpoBean);
				saveLpoCreditHeaderProcedureCall(objLpoBean);
				saveLpoDetail(objLpoBean, objLpoBean.getRefNo());
			 UserLog userLog = userlogDao.userLogForUpdate(oldLpoListBean, objLpoBean, objLpoBean.getLpoNo(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldLpoListBean, objLpoBean, userLog, null);
				
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Add Account Head Master", e);
		}

		return true;
	}

	private boolean deleteLpoHeaderProcedureCall(LpoListBean objLpoListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {

			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objLpoListBean.getLpoNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objLpoListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objLpoListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objLpoListBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objLpoListBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objLpoListBean.getLpoDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objLpoListBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objLpoListBean.getSupplier());
				
			isSuccess = GeneralLedgerProcedureUtil.deleteCreditEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);
		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	@Override
	public List<LpoDetailBean> getCurrencyList() {
		List<LpoDetailBean> currencyList = new ArrayList<>();
		try {

			currencyList = jdbcTemplate.query(LpoQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<>(LpoDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return currencyList;
	}

	@Override
	public LPOListPrintBean getLPOForView(String lpoNo) {
		LPOListPrintBean objLpoListBean = null;
		List<LpoDetailBean> lPINDetList = new ArrayList<>();
		try {
			objLpoListBean = new LPOListPrintBean();

			objLpoListBean = jdbcTemplate.queryForObject(LpoQueryUtil.GET_LPO_HDR_FOR_PRINT, new Object[] { lpoNo },
					new BeanPropertyRowMapper<>(LPOListPrintBean.class));

			lPINDetList = jdbcTemplate.query(LpoQueryUtil.GET_LPO_DTL_FOR_PRINT, new Object[] { objLpoListBean.getLpoNo() },
					new BeanPropertyRowMapper<>(LpoDetailBean.class));

			objLpoListBean.setLpoDetail(lPINDetList);
			objLpoListBean.setLpoNo(lpoNo);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objLpoListBean;
	}

	@Override
	public List<SelectivityBean> getReverseLpoNoList() {
		List<SelectivityBean> reverseLpoList = new ArrayList<>();
		try {

			reverseLpoList = jdbcTemplate.query(LpoQueryUtil.REVERSED_LPO_NO, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return reverseLpoList;
	}

	@Override
	public LpoResultBean reverseLpo(LpoListBean lpoListBean) throws ParseException, CustomException {
		boolean isSuccess = false;
		LpoResultBean lpoResultBean = new LpoResultBean();
		String sMessage = "";
		boolean checkDate = false;
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String lpoStatus = "";
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(LpoQueryUtil.GET_LPO_STATUS, new Object[] { lpoListBean.getLpoNo() });
			for (Map<String, Object> row : RowData) {
				lpoStatus = (String) row.get("Reverselpo");
			}
			
			String approvate = lpoListBean.getLpoDate();
			String invdate = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			String[] apprdt = approvate.split("/");
			
			checkDate = objCashBankReceiptDAO.getloggedcompany(approvate);

			if (checkDate) {
				sMessage = "Account Closed for Year " + apprdt[2];
			}

			String apdt = apprdt[2];
			int invdt = Integer.parseInt(invdate);
			int aprrdt = Integer.parseInt(apdt);

			if (invdt < aprrdt) {
				sMessage = "System will not allow to post future year of entry" + '\n' + approvate + ". Please select current year's date to reverse.";

			}

			if (("N".equalsIgnoreCase(lpoStatus) || lpoStatus == null) && sMessage.equalsIgnoreCase("")) {
				DateFormat formatter;
				formatter = new SimpleDateFormat("dd/MM/yyyy");
				
				String reversedated = lpoListBean.getLpoDate();
				
				Date date = formatter.parse(lpoListBean.getLpoDate());
				SimpleDateFormat df = new SimpleDateFormat("yyyy");
				String receiptDateyear = df.format(date);
				//String reverseDate = receiptDateyear.substring(2);
				String sCurrentdate = sdf.format(new Date());
				
				LpoListBean objLpoListBean = jdbcTemplate.queryForObject(LpoQueryUtil.GET_LPO_HDR_REVERSE, new Object[] { lpoListBean.getLpoNo() },
						new BeanPropertyRowMapper<>(LpoListBean.class));
				List<LpoDetailBean> dtlDataList = jdbcTemplate.query(LpoQueryUtil.GET_LPO_DTL, new Object[] { lpoListBean.getLpoNo() },
						new BeanPropertyRowMapper<>(LpoDetailBean.class));
				objLpoListBean.setLpoDetail(dtlDataList);
				objLpoListBean.setTcAmount(-objLpoListBean.getTcAmount());
				objLpoListBean.setBcAmount(-objLpoListBean.getBcAmount());
				String sLpoCode = generateLpoNo(receiptDateyear);
				objLpoListBean.setLpoNo(sLpoCode);
				String sRefNo = getLpoRefernceNo(objLpoListBean.getCompany(), objLpoListBean.getLpoNo());
				System.out.println("sRefNo=" + sRefNo);
				objLpoListBean.setRefNo(sRefNo);
				objLpoListBean.setLpoDate(reversedated);
				int iTemp = jdbcTemplate.update(LpoQueryUtil.sAddLpo, new Object[] { sLpoCode,reversedated, objLpoListBean.getSupplier(),
						objLpoListBean.getCurrency(), objLpoListBean.getExchangeRate(), objLpoListBean.getDescription(), objLpoListBean.getTcAmount(),
						objLpoListBean.getBcAmount(), objLpoListBean.getCompany(), objLpoListBean.getUserId(),
						AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_AH, AccountsConstants.OUTSTANDING_ORDERS_EXPENSES_SG, objLpoListBean.getRefNo() });

				saveLpoCreditHeaderProcedureCall(objLpoListBean);
				if (iTemp > 0) {
					saveReverserLpoDetail(objLpoListBean, objLpoListBean.getRefNo());
				}
				jdbcTemplate.update(LpoQueryUtil.UPDATE_REVERSE_LPO, new Object[] { objLpoListBean.getLpoNo(), lpoListBean.getLpoNo() });
				lpoResultBean.setSuccess(true);
			} else {
				lpoResultBean.setSuccess(false);
				lpoResultBean.setMessage(sMessage);
			}
						
		} catch(DuplicateKeyException e){
			e.printStackTrace();
			if(!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && 
					e.getMessage().contains("lpo_uq")){
				lpoResultBean.setMessage("Duplicate values occured.");
			}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Records!", e);
		}

		return lpoResultBean;

	}

	public boolean saveReverserLpoDetail(LpoListBean objLpoListBean, String refNo) {

		// code added for inter-company transaction
		try {
			List<LpoDetailBean> alDetailList = objLpoListBean.getLpoDetail();
			for (LpoDetailBean objLpoDetailBean : alDetailList) {

				objLpoDetailBean.setSubGrpCode(objLpoDetailBean.getAccountHeadCode().substring(0, 4));
				if (objLpoDetailBean.getShortDetail() == null || objLpoDetailBean.getShortDetail().equalsIgnoreCase("")) {
					objLpoDetailBean.setShortDetail("TEST");
				}
				objLpoDetailBean.setTcAmount(-objLpoDetailBean.getTcAmount());
				objLpoDetailBean.setBcAmount(-objLpoDetailBean.getBcAmount());
				jdbcTemplate.update(
						LpoQueryUtil.SAVE_LPO_DTL,
						new Object[] { objLpoListBean.getLpoNo(), objLpoDetailBean.getAccountHeadCode(), objLpoDetailBean.getShortDetail(),
								objLpoDetailBean.getCurrency(), objLpoDetailBean.getExchangeRate(), objLpoDetailBean.getBcAmount(),
								objLpoDetailBean.getTcAmount(), objLpoDetailBean.getDepartmentCode(), objLpoDetailBean.getVesselCode(),
								objLpoDetailBean.getVoyageCode(), objLpoDetailBean.getSectorCode(), objLpoDetailBean.getSubGrpCode(),
								objLpoDetailBean.getSiNo(), objLpoDetailBean.getSubAccountCode(), objLpoDetailBean.getEmployeeCode(),
								objLpoDetailBean.getPortCode(), objLpoDetailBean.getAgentCode(), objLpoDetailBean.getCountryCode(),
								objLpoDetailBean.getCustomerCode(), objLpoDetailBean.getSupplierCode(), objLpoDetailBean.getDesignationCode(),
								objLpoDetailBean.getCompanyCode(), objLpoDetailBean.getCostCenter(), objLpoDetailBean.getQuantityGO(),
								objLpoDetailBean.getQuantityFO(), objLpoDetailBean.getPortSequence(), refNo,objLpoDetailBean.getAssetCode() });
			
				UserLog userLog = userlogDao.userLogForInsert(objLpoDetailBean, objLpoListBean.getLpoNo(), objLpoListBean.getUserId());
				auditLogDao.auditLogForInsert(objLpoDetailBean, userLog, null);
			
			
			
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

}
