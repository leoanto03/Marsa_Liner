package com.feedertech.finance.transaction.paymentorder;

import java.sql.Connection;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.finance.transaction.remittancePaid.RemittancePaidQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class PaymentOrderDAOImp implements PaymentOrderDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PaymentOrderDAOImp.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	private static double localExRate = 0.0;
	
	@Override
	public List<PaymentOrderBean> getOrderList(int limit, int offset) throws CustomException {
		List<PaymentOrderBean> alPaymentOrderList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sCompanyId = getCompanyId(userId);
		try {

			//String accessType = getEmployeeStatus(userId);
			
			if("C0001".equals(sCompanyId) || "C0002".equals(sCompanyId)){
				alPaymentOrderList = jdbcTemplate.query(PaymentOrderQueryUtil.GET_PAYMENT_ORDER_LIST_POR,
						new BeanPropertyRowMapper<>(PaymentOrderBean.class));
			}else if("C0028".equals(sCompanyId)){
				alPaymentOrderList = jdbcTemplate.query(PaymentOrderQueryUtil.GET_PAYMENT_ORDER_LIST_POR_SI,
						new BeanPropertyRowMapper<>(PaymentOrderBean.class));
			}else if("C0029".equals(sCompanyId)){
				alPaymentOrderList = jdbcTemplate.query(PaymentOrderQueryUtil.GET_PAYMENT_ORDER_LIST_POR_MA,
						new BeanPropertyRowMapper<>(PaymentOrderBean.class));
			}
			
			try {
				PaymentOrderBean beanLog = new PaymentOrderBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0204","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in get Order List", e);
		}
		return alPaymentOrderList;
	}

	@SuppressWarnings("unused")
	private String getEmployeeStatus(String userid) throws CustomException {
		String status = "N";
		String empId = userid;
		String result = "";
		List<PaymentOrderBean> debitNoteList = new ArrayList<>();
		PaymentOrderBean bean = null;
		try {
			status = "N";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String id = "select ACCESS_STATUS from employee_master where emp_id= '" + empId + "' and ACCESS_STATUS ='" + status + "' ";
			result = "N";
			if (result == "N") {
				result = "N";
			} else {
				result = "Y";
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return result;
	}

	@Override
	public PaymentOrderBean getAccountHead() {
		PaymentOrderBean objPaymentOrderSummary = new PaymentOrderBean();
		List<PaymentOrderBean> acctHeadList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			acctHeadList = jdbcTemplate.query(PaymentOrderQueryUtil.getAcctHeadList,
					new Object[] { AccountsConstants.BANK_SG, AccountsConstants.CASH_SG },
					new BeanPropertyRowMapper<>(PaymentOrderBean.class));
			objPaymentOrderSummary.setAcctHeadList(acctHeadList);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objPaymentOrderSummary;
	}

	@Override
	public PaymentOrderBean getCurrencyRateList(String acctHeadCode) {
		PaymentOrderBean objPaymentOrderSummary = new PaymentOrderBean();
		List<PaymentOrderBean> currRateList = new ArrayList<>();
		try {
			String sCurrencyCode = "";
			double dexchangeRate = 0.0;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			PaymentOrderBean objPaymentOrderBean = new PaymentOrderBean();
			List<Map<String, Object>> currencydata = jdbcTemplate.queryForList(PaymentOrderQueryUtil.GET_ACCOUNT_CURRENCY,
					new Object[] { acctHeadCode });
			for (Map<String, Object> row : currencydata) {
				sCurrencyCode = (String) row.get("currency");
			}

			dexchangeRate = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET__DEFAULT_EXCHANGE_RATE, Double.class, sCurrencyCode);
			objPaymentOrderBean.setCurrency(sCurrencyCode);
			objPaymentOrderBean.setExchangeRate(dexchangeRate);
			currRateList.add(objPaymentOrderBean);
			objPaymentOrderSummary.setCurrRateList(currRateList);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return objPaymentOrderSummary;
	}
//require
	@Override
	public PaymentOrderResultBean generatePaymentVoucher(List<PaymentOrderBean> alPaymentOrderList) {

		boolean isSucess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sCompanyId = getCompanyId(userId);
		double headeranddetail=0;
		String sMessage="";
		PaymentOrderResultBean bean=new PaymentOrderResultBean();
		try {
		System.out.println();
			for (PaymentOrderBean objPaymentOrderBean : alPaymentOrderList) {
				
				String bankSubGroupCode = getBankSubGroup(objPaymentOrderBean.getAccountHeadCode());
				String bankcompany = getBankCompany(objPaymentOrderBean.getAccountHeadCode());
				
				if(!"".equalsIgnoreCase(bankcompany) && bankcompany != null){
					objPaymentOrderBean.setHdrbankcompanyCode(bankcompany);
				}
				else{
					objPaymentOrderBean.setHdrbankcompanyCode("C0001");
				}
					
				System.out.println("Payment Order HDR -BANK Company Code ++" + objPaymentOrderBean.getHdrbankcompanyCode());
				System.out.println("Payment Order DETAIL Company Code ++" + objPaymentOrderBean.getCompanyCode());
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				//String sCurrentdate = sdf.format(new Date().toString());

				String pmtType = "";
				String pmtType1="";
				if (bankSubGroupCode.equals(AccountsConstants.BANK_SG)) {
					pmtType = "B";
					pmtType1=pmtType;
				} 
				else {
					pmtType = "C";
					pmtType1=pmtType;
				}
				String sLocnName = getLocation(objPaymentOrderBean.getHdrbankcompanyCode());
				
				SimpleDateFormat skf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = skf.format(new Date());
				
				int agentCnt = 0;
				
				if(objPaymentOrderBean.getSupplierCode() != null)
				  agentCnt = jdbcTemplate.queryForObject(PaymentOrderQueryUtil.CHK_VENDOR_AGENT, new Object[]{objPaymentOrderBean.getSupplierCode()}, Integer.class);
					
				
				if(agentCnt == 0){
					if(!objPaymentOrderBean.getAccountHeadCode().equalsIgnoreCase("60170001") && !objPaymentOrderBean.getAccountHeadCode().equalsIgnoreCase("80000001") && !objPaymentOrderBean.getAccountHeadCode().equalsIgnoreCase("70000002")){
						
						String sPaymentVoucherNo = generateCashbankPaymentCode(sLocnName, pmtType,sCurrentdate);
					System.out.println("cbVoucherNo++++++++++++++++"  +sPaymentVoucherNo);
					String refNo = sPaymentVoucherNo;
					if(alPaymentOrderList.size()>1){
						headeranddetail=round(objPaymentOrderBean.getPaymentOrderBCAmount()+alPaymentOrderList.get(1).getPaymentOrderBCAmount(),2);
					}else{
						headeranddetail=objPaymentOrderBean.getPaymentOrderBCAmount();
					}
					System.out.println("Voucher No Based on hdr BANK company ++" + sPaymentVoucherNo);
					if(objPaymentOrderBean.getPaidAmountBC()==headeranddetail){
					isSucess = savePaymentVoucherHeader(objPaymentOrderBean, sPaymentVoucherNo, sCompanyId, userId, refNo,pmtType);
					isSucess = savePaymentVoucherDetail(objPaymentOrderBean, sPaymentVoucherNo, sCompanyId, userId, refNo,alPaymentOrderList);
					}else{
						sMessage="Header and Detail amount should be same. Please enter same amount to save.";
					}
					
					}
				}else{
					if(!objPaymentOrderBean.getAccountHeadCode().equalsIgnoreCase("60170001") && !objPaymentOrderBean.getAccountHeadCode().equalsIgnoreCase("80000001") && !objPaymentOrderBean.getAccountHeadCode().equalsIgnoreCase("70000002")){

					String sPaymentVoucherNo = getVoucherNo(sLocnName, pmtType,sCurrentdate);
					System.out.println("gent cbVoucherNo++++++++++++++++"  +sPaymentVoucherNo);
					String refNo = sPaymentVoucherNo;

					System.out.println("Voucher No Based on hdr BANK company ++" + sPaymentVoucherNo);
					if(alPaymentOrderList.size()>1){
						headeranddetail=round(objPaymentOrderBean.getPaymentOrderBCAmount()+alPaymentOrderList.get(1).getPaymentOrderBCAmount(),2);
					}else{
						headeranddetail=objPaymentOrderBean.getPaymentOrderBCAmount();
					}
					if(objPaymentOrderBean.getPaidAmountBC()==headeranddetail){
					isSucess = saveAgentPaymentVoucherHeader(objPaymentOrderBean, sPaymentVoucherNo, sCompanyId, userId, refNo,pmtType);
					isSucess = saveAgentPaymentVoucherDetail(objPaymentOrderBean, sPaymentVoucherNo, sCompanyId, userId, refNo,alPaymentOrderList);
					}else{
						sMessage="Header and Detail amount should be same. Please enter same amount to save.";
					}
					}
				}
				
			}
			bean.setMessage(sMessage);
			bean.setSuccess(isSucess);
		} catch (Exception e) {
			e.printStackTrace();
		}
//retun voucher no
		return bean;
	}
	
	private String generateCashbankPaymentCode(String sLocnName, String pmtType, String receiptDate) throws ParseException {

		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd-MM-yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			sLocnName = sLocnName.substring(0, 2);
			if (pmtType.equalsIgnoreCase("bank") || pmtType.equalsIgnoreCase("b")) {

				if (sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MSIBP" + receipt + "%";
					sVNLocn = "MSIBP";
					sVNstartingNo =  "MSIBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					//SIBP16
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_SINGAPORE,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else if(sLocnName.equalsIgnoreCase("DU")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MBP" + receipt + "%";
					sVNLocn = "MBP";
					sVNstartingNo = "MBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "HOBP" + receipt + "%";
					sVNLocn = "HOBP";
					sVNstartingNo = "HOBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_MALAYSIA,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				else {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "MBP" + receipt + "%";
					sVNLocn = "MBP";
					sVNstartingNo = "MBP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			} else if (pmtType.equalsIgnoreCase("cash") || pmtType.equalsIgnoreCase("c")) {

				if (sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear =  "MSICP" + receipt + "%";
					sVNLocn =  "MSICP";
					sVNstartingNo =  "MSICP" + receipt + "00001";
					
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_SINGAPORE,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else if(sLocnName.equalsIgnoreCase("SI")) {
					String receipt = receiptDateyear.substring(2);
					sVNYear = "HOCP" + receipt + "%";
					sVNLocn = "HOCP";
					sVNstartingNo = "HOCP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_MALAYSIA,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}else if(sLocnName.equalsIgnoreCase("DU")) {

					String receipt = receiptDateyear.substring(2);
					sVNYear = "MCP" + receipt + "%";
					sVNLocn = "MCP";
					sVNstartingNo = "MCP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}else {

					String receipt = receiptDateyear.substring(2);
					sVNYear = "MCP" + receipt + "%";
					sVNLocn = "MCP";
					sVNstartingNo = "MCP" + receipt + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		}
		return voucherNo;
	}


	public String getRefernceNo(String sPaymentMode, String sCompanyCode, String sVoucherNo) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if (sPaymentMode.equals("B") || sPaymentMode.equalsIgnoreCase("Bank")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_BANK_FEEDER, String.class);
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_BANK_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else if (sPaymentMode.equals("C") || sPaymentMode.equalsIgnoreCase("Cash")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_CASH_FEEDER, String.class);
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankPaymentQueryUtil.GET_REF_NO_CASH_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else {
			refno = sVoucherNo;
		}

		return refno;
	}

	private String generateVoucherNo(String sLocnName, String pmtType, String companyId) {

		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (pmtType.equalsIgnoreCase("bank") || pmtType.equalsIgnoreCase("b")) {

				if (!sLocnName.equalsIgnoreCase("DU")) {
					sCurrentYear = sCurrentYear.substring(2);
					sVNYear =  "MBP" + sCurrentYear + "%";
					sVNLocn =  "MBP";
					sVNstartingNo =  "MBP" + sCurrentYear + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					//SIBP16
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else {
					sCurrentYear = sCurrentYear.substring(2);
					sVNYear = "MBP" + sCurrentYear + "%";
					sVNLocn = "MBP";
					sVNstartingNo = "MBP" + sCurrentYear + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			} else if (pmtType.equalsIgnoreCase("cash") || pmtType.equalsIgnoreCase("c")) {

				if (!sLocnName.equalsIgnoreCase("DU")) {
					sCurrentYear = sCurrentYear.substring(2);
					sVNYear =  "MCP" + sCurrentYear + "%";
					sVNLocn = "MCP";
					sVNstartingNo =  "MCP" + sCurrentYear + "00001";
					
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else {

					sCurrentYear = sCurrentYear.substring(2);
					sVNYear = "MCP" + sCurrentYear + "%";
					sVNLocn = "MCP";
					sVNstartingNo = "MCP" + sCurrentYear + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		}
		return voucherNo;
	}

	private String getLocation(String sCompanyId) {
		String sLocation = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentOrderQueryUtil.GET_LOCATION, new Object[] { sCompanyId });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	private String getCompanyId(String userId) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sCompanyId = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentOrderQueryUtil.GET_COMPANY_ID, new Object[] { userId });
		for (Map row : rows) {
			sCompanyId = (String) row.get("COMPANY_CODE");
		}
		return sCompanyId;
	}

	private String getBankSubGroup(String accountHeadCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sBankSubGroupCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentOrderQueryUtil.BANK_SG, new Object[] { accountHeadCode });
		for (Map row : rows) {
			sBankSubGroupCode = (String) row.get("SUBGROUP_ACCT_CODE");
		}
		return sBankSubGroupCode;
	}
	
	private String getBankCompany(String accountHeadCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sbankcompany = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentOrderQueryUtil.BANK_COMPANY, new Object[] { accountHeadCode });
		for (Map row : rows) {
			sbankcompany = (String) row.get("comp_code");
		}
		return sbankcompany;
	}
	
	

	private boolean savePaymentVoucherHeader(PaymentOrderBean objPaymentOrderBean, String sPaymentVoucherNo, String sCompanyId, String sUserId,
			String refNo,String pmtType) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String sCurrentdate = sdf.format(new Date());
		localExRate = commonUtilityService.getLocalCurrencyExRate(sCurrentdate);

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(PaymentOrderQueryUtil.INSERT_CASH_BANK_PAYMENT_HDR,
					new Object[] { sPaymentVoucherNo, sCurrentdate, objPaymentOrderBean.getHdrbankcompanyCode(),
							pmtType, objPaymentOrderBean.getAccountHeadCode(), objPaymentOrderBean.getExchangeRate(), 
							objPaymentOrderBean.getPaymentOrderNo(), sUserId, objPaymentOrderBean.getChequeNo(),
							objPaymentOrderBean.getPaidAmountTC(), objPaymentOrderBean.getPaidAmountBC(), objPaymentOrderBean.getChequeDate(),
							objPaymentOrderBean.getSupplierName(), refNo,localExRate * objPaymentOrderBean.getPaidAmountBC()

			});
			objPaymentOrderBean.setPaymentOrderDate(sCurrentdate);
			saveCashBankPmtCreditHeaderProcedureCall(objPaymentOrderBean, sPaymentVoucherNo, objPaymentOrderBean.getHdrbankcompanyCode(), sUserId, refNo);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();
		}
		return true;
	}

		
	private boolean saveAgentPaymentVoucherHeader(PaymentOrderBean objPaymentOrderBean, String sPaymentVoucherNo, String sCompanyId, String sUserId,
			String refNo,String pmtType) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String sCurrentdate = sdf.format(new Date());
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_HDR, sPaymentVoucherNo,sPaymentVoucherNo,
			sCurrentdate, pmtType,
			objPaymentOrderBean.getAccountHeadCode(), objPaymentOrderBean.getExchangeRate(),
			objPaymentOrderBean.getPaymentOrderNo(), sUserId,  objPaymentOrderBean.getChequeNo(),
			objPaymentOrderBean.getPaidAmountTC(), objPaymentOrderBean.getPaidAmountBC(),
			objPaymentOrderBean.getSupplierName(), objPaymentOrderBean.getChequeDate(),
			objPaymentOrderBean.getHdrbankcompanyCode(), objPaymentOrderBean.getSupplierCode(),
			"Y", objPaymentOrderBean.getCurrency(), refNo);
			
			objPaymentOrderBean.setPaymentOrderDate(sCurrentdate);
			saveCashBankPmtCreditHeaderProcedureCall(objPaymentOrderBean, sPaymentVoucherNo, objPaymentOrderBean.getHdrbankcompanyCode(), sUserId, refNo);
	} catch (DataAccessException e) {
		//LOGGER.error("Error in ", e);
	}
		return true;
	}
	
	
	private boolean saveCashBankPmtCreditHeaderProcedureCall(PaymentOrderBean objPaymentOrderBean, String sPaymentVoucherNo, String sCompanyId,
			String sUserId, String refNo) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			//conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objPaymentOrderBean.getAccountHeadCode());
			objGeneralLedgerProcedureBean.setSubGroupCode(objPaymentOrderBean.getAccountHeadCode().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(sPaymentVoucherNo);
			objGeneralLedgerProcedureBean.setNarration(objPaymentOrderBean.getPaymentOrderNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objPaymentOrderBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objPaymentOrderBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objPaymentOrderBean.getPaidAmountBC());
			objGeneralLedgerProcedureBean.setTcAmount(objPaymentOrderBean.getPaidAmountTC());
			//objGeneralLedgerProcedureBean.setTcAmount(round(objPaymentOrderBean.getPaidAmountBC() * objPaymentOrderBean.getExchangeRate(),2));
			objGeneralLedgerProcedureBean.setLedgerDate(objPaymentOrderBean.getPaymentOrderDate());
			objGeneralLedgerProcedureBean.setCompanyCode(sCompanyId);
			objGeneralLedgerProcedureBean.setRefNo(refNo);
			objGeneralLedgerProcedureBean.setLocalAmount(localExRate * objPaymentOrderBean.getPaidAmountBC());

//			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
//					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
//					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
//					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),0,
//					objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
//					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),"dd-MM-yyyy"),0,
//					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
//					objGeneralLedgerProcedureBean.getNarration(),null,null,null});
			
			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0, objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),"dd-MM-yyyy"),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.isTradeflag(),0.0,objGeneralLedgerProcedureBean.getLocalAmount()});
			
			
			//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (Exception  e)

		{
			e.printStackTrace();
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally

		{
			if (conn != null)
				try {
					conn.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
		}

		return isSuccess;

	}
	
	
	

	private boolean savePaymentVoucherDetail(PaymentOrderBean objPaymentOrderBean, String sPaymentVoucherNo, String sCompanyId, String sUserId,
			String refNo,List<PaymentOrderBean> alPaymentOrderList) {
		boolean isFlag = false;
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(PaymentOrderQueryUtil.INSERT_CASH_BANK_PAYMENT_DTL,
					new Object[] { sPaymentVoucherNo, AccountsConstants.TRADE_CREDITORS_AH, objPaymentOrderBean.getChequeNo(),
							objPaymentOrderBean.getChequeDate(), objPaymentOrderBean.getPaymentOrderNo(), objPaymentOrderBean.getPocurrency(),
							objPaymentOrderBean.getPoexchangeRate(), objPaymentOrderBean.getPaymentOrderTCAmount(), objPaymentOrderBean.getPaymentOrderBCAmount(),
							/*AccountsConstants.TRADE_CREDITORS_SG, 1, objPaymentOrderBean.getSupplierCode(), objPaymentOrderBean.getPoCompanyCode(),*/
							AccountsConstants.TRADE_CREDITORS_SG, 1, objPaymentOrderBean.getSupplierCode(), objPaymentOrderBean.getCompanyCode(),
							refNo,localExRate *  objPaymentOrderBean.getPaymentOrderBCAmount()});
			if(alPaymentOrderList.size()>1){
			if((!alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("")) && (alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("60170001") || alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("80000001") || alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("70000002")) ){
			jdbcTemplate.update(PaymentOrderQueryUtil.INSERT_CASH_BANK_PAYMENT_DTL, 
					new Object[] { sPaymentVoucherNo,alPaymentOrderList.get(1).getAccountHeadCode(), alPaymentOrderList.get(1).getChequeNo(),
							alPaymentOrderList.get(1).getChequeDate(), alPaymentOrderList.get(1).getPaymentOrderNo(), alPaymentOrderList.get(1).getPocurrency(),
							alPaymentOrderList.get(1).getPoexchangeRate(),alPaymentOrderList.get(1).getPaymentOrderTCAmount(), alPaymentOrderList.get(1).getPaymentOrderBCAmount(),
							/*AccountsConstants.TRADE_CREDITORS_SG, 1, objPaymentOrderBean.getSupplierCode(), objPaymentOrderBean.getPoCompanyCode(),*/
							alPaymentOrderList.get(1).getAccountHeadCode().substring(0, 4),2,"",alPaymentOrderList.get(1).getCompanyCode(),
							refNo,localExRate * alPaymentOrderList.get(1).getPaymentOrderBCAmount() });
		}
			}
			isFlag = savePaymentInvoiceDetail(sPaymentVoucherNo, objPaymentOrderBean.getPaymentOrderNo(),objPaymentOrderBean.getPaymentOrderDate());

			// intracompany transaction

			if (!(objPaymentOrderBean.getCompanyCode().equals(objPaymentOrderBean.getHdrbankcompanyCode()))) {/*
				List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
				JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
				String creditaccount="";
				String debitaccount="";
				String debitnarration="";
				String creditnarration="";
				List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
						new Object[] { objPaymentOrderBean.getCompanyCode() });
				for (Map row : rowsdata) {
					debitaccount=String.valueOf(row.get("account_head"));
					debitnarration=String.valueOf(row.get("intra_name"));
				}
				
				List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
						new Object[] { objPaymentOrderBean.getHdrbankcompanyCode() });
				for (Map row : rowsdata1) {
					creditaccount=String.valueOf(row.get("account_head"));
					creditnarration=String.valueOf(row.get("intra_name"));
				}
				
				// credit entry
				objJournalVoucherCreditBean.setAccountCode(creditaccount);
				objJournalVoucherCreditBean.setCurrency(objPaymentOrderBean.getPocurrency());
				objJournalVoucherCreditBean.setExchangeRate(objPaymentOrderBean.getPoexchangeRate());
				objJournalVoucherCreditBean.setTcDebitAmount(0.0);
				//objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - "+creditnarration);
				objJournalVoucherCreditBean.setNarration(objPaymentOrderBean.getPaymentOrderNo());
				objJournalVoucherCreditBean.setTcCreditAmount(round(objPaymentOrderBean.getPaidAmountBC() * objPaymentOrderBean.getPoexchangeRate(),2));
				objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
				objJournalVoucherCreditBean.setBcDebitAmount(0.0);
				objJournalVoucherCreditBean.setBcCreditAmount(objPaymentOrderBean.getPaidAmountBC());
				objJournalVoucherCreditBean.setCompanyCode(objPaymentOrderBean.getCompanyCode());
				lJournalVoucherList.add(objJournalVoucherCreditBean);

				// debit entry
				JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

				objJournalVoucherDebitBean.setAccountCode(debitaccount);
				objJournalVoucherDebitBean.setCurrency(objPaymentOrderBean.getPocurrency());
				objJournalVoucherDebitBean.setExchangeRate(objPaymentOrderBean.getPoexchangeRate());
				objJournalVoucherDebitBean.setTcDebitAmount(round(objPaymentOrderBean.getPaidAmountBC() * objPaymentOrderBean.getPoexchangeRate(),2));
				objJournalVoucherDebitBean.setTcCreditAmount(0.0);
				//objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - "+debitnarration);
				objJournalVoucherDebitBean.setNarration(objPaymentOrderBean.getPaymentOrderNo());
				objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
				objJournalVoucherDebitBean.setBcDebitAmount(objPaymentOrderBean.getPaidAmountBC());
				objJournalVoucherDebitBean.setBcCreditAmount(0.0);
				objJournalVoucherDebitBean.setCompanyCode(objPaymentOrderBean.getHdrbankcompanyCode());
				lJournalVoucherList.add(objJournalVoucherDebitBean);

				try {

					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();
					String locationName = "";
					String journalNumber = generateJournalVoucherNumber(objPaymentOrderBean.getHdrbankcompanyCode());
					String journalRefNo = getJournalRefernceNo(objPaymentOrderBean.getPaymentOrderNo(), journalNumber);
					jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_CUR_DATE, new Object[] { journalNumber,
							AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objPaymentOrderBean.getHdrbankcompanyCode(), journalRefNo });

					int iJvDtlCount = 1;
					for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
						jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
										objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
										objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
										objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
										objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
										objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
										objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
										objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
										objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
										objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
										objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(),null });

						iJvDtlCount++;
					}

					// updating cashbank hdr table- for relating jv.no

					jdbcTemplate.update(CashBankPaymentQueryUtil.UPDATE_JVNO_CASHBANK_HDR, new Object[] { journalNumber, sPaymentVoucherNo });
				} catch (Exception e) {
					e.printStackTrace();
				}
			*/}
			

			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_payment(?)", 
					new Object[] {sPaymentVoucherNo});
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
		}
		return isFlag;
	}

	
	private boolean saveAgentPaymentVoucherDetail(PaymentOrderBean objPaymentOrderBean, String sPaymentVoucherNo, String sCompanyId, String sUserId,
			String refNo,List<PaymentOrderBean> alPaymentOrderList) {
		boolean flagCBRcptDet = false;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			int iRcptDtl = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_DTL_PO,
					new Object[] { sPaymentVoucherNo, AccountsConstants.TRADE_CREDITORS_AH, objPaymentOrderBean.getPaymentOrderNo(),
					 objPaymentOrderBean.getChequeNo(), objPaymentOrderBean.getChequeDate(),  objPaymentOrderBean.getPocurrency(),
						objPaymentOrderBean.getPoexchangeRate(), objPaymentOrderBean.getPaymentOrderTCAmount(), objPaymentOrderBean.getPaymentOrderBCAmount(),
						AccountsConstants.TRADE_CREDITORS_SG, 1, objPaymentOrderBean.getSupplierCode(), objPaymentOrderBean.getCompanyCode()});
			if(alPaymentOrderList.size()>1){
				if((!alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("")) && (alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("60170001") || alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("80000001") || alPaymentOrderList.get(1).getAccountHeadCode().equalsIgnoreCase("70000002")) ){
				jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_DTL_PO, 
						new Object[] { sPaymentVoucherNo,alPaymentOrderList.get(1).getAccountHeadCode(),alPaymentOrderList.get(1).getPaymentOrderNo(),alPaymentOrderList.get(1).getChequeNo(),
								alPaymentOrderList.get(1).getChequeDate(), alPaymentOrderList.get(1).getPocurrency(),
								alPaymentOrderList.get(1).getPoexchangeRate(),alPaymentOrderList.get(1).getPaymentOrderTCAmount(), alPaymentOrderList.get(1).getPaymentOrderBCAmount(),
								/*AccountsConstants.TRADE_CREDITORS_SG, 1, objPaymentOrderBean.getSupplierCode(), objPaymentOrderBean.getPoCompanyCode(),*/
								alPaymentOrderList.get(1).getAccountHeadCode().substring(0, 4),2,"",alPaymentOrderList.get(1).getCompanyCode(),
								});
			}
			}

			flagCBRcptDet = savePaymentInvoiceDetail(sPaymentVoucherNo, objPaymentOrderBean.getPaymentOrderNo(),objPaymentOrderBean.getPaymentOrderDate());

			// intracompany transaction

			if (!(objPaymentOrderBean.getCompanyCode().equals(objPaymentOrderBean.getHdrbankcompanyCode()))) {
				List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
				JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
				String creditaccount="";
				String debitaccount="";
				String debitnarration="";
				String creditnarration="";
				List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
						new Object[] { objPaymentOrderBean.getCompanyCode()});
				for (Map row : rowsdata) {
					debitaccount=String.valueOf(row.get("account_head"));
					debitnarration=String.valueOf(row.get("intra_name"));
				}
				
				List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
						new Object[] { objPaymentOrderBean.getHdrbankcompanyCode() });
				for (Map row : rowsdata1) {
					creditaccount=String.valueOf(row.get("account_head"));
					creditnarration=String.valueOf(row.get("intra_name"));
				}
				
				// credit entry
				objJournalVoucherCreditBean.setAccountCode(creditaccount);
				objJournalVoucherCreditBean.setCurrency(objPaymentOrderBean.getPocurrency());
				objJournalVoucherCreditBean.setExchangeRate(objPaymentOrderBean.getPoexchangeRate());
				objJournalVoucherCreditBean.setTcDebitAmount(0.0);
				objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - "+creditnarration);
				objJournalVoucherCreditBean.setTcCreditAmount(round(objPaymentOrderBean.getPaidAmountBC() * objPaymentOrderBean.getPoexchangeRate(),2));
				objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
				objJournalVoucherCreditBean.setBcDebitAmount(0.0);
				objJournalVoucherCreditBean.setBcCreditAmount(objPaymentOrderBean.getPaidAmountBC());
				objJournalVoucherCreditBean.setCompanyCode(objPaymentOrderBean.getCompanyCode());
				lJournalVoucherList.add(objJournalVoucherCreditBean);

				// debit entry
				JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

				objJournalVoucherDebitBean.setAccountCode(debitaccount);
				objJournalVoucherDebitBean.setCurrency(objPaymentOrderBean.getPocurrency());
				objJournalVoucherDebitBean.setExchangeRate(objPaymentOrderBean.getPoexchangeRate());
				objJournalVoucherDebitBean.setTcDebitAmount(round(objPaymentOrderBean.getPaidAmountBC() * objPaymentOrderBean.getPoexchangeRate(),2));
				objJournalVoucherDebitBean.setTcCreditAmount(0.0);
				objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - "+debitnarration);
				objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
				objJournalVoucherDebitBean.setBcDebitAmount(objPaymentOrderBean.getPaidAmountBC());
				objJournalVoucherDebitBean.setBcCreditAmount(0.0);
				objJournalVoucherDebitBean.setCompanyCode(objPaymentOrderBean.getHdrbankcompanyCode());
				lJournalVoucherList.add(objJournalVoucherDebitBean);

				try {

					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();
					String locationName = "";
					String journalNumber = generateJournalVoucherNumber(objPaymentOrderBean.getHdrbankcompanyCode());
					String journalRefNo = getJournalRefernceNo(objPaymentOrderBean.getPaymentOrderNo(), journalNumber);
					jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_CUR_DATE, new Object[] { journalNumber,
							AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objPaymentOrderBean.getHdrbankcompanyCode(), journalRefNo });

					int iJvDtlCount = 1;
					for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
						jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
										objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
										objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
										objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
										objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
										objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
										objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
										objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
										objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
										objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
										objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(),null });

						iJvDtlCount++;
					}
			
					jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { journalNumber, sPaymentVoucherNo });
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flagCBRcptDet;
	}
	public String getJournalRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}

	public String generateJournalVoucherNumber(String sCompanyCode) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	private boolean savePaymentInvoiceDetail(String sVoucherNo, String cbpdtlPmtOrderNo,String sPaymentOrderDate) {
		int i = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV_DTL, new Object[] { sVoucherNo, cbpdtlPmtOrderNo,sPaymentOrderDate,cbpdtlPmtOrderNo });
		if (i > 0)
			return true;
		else
			return false;
	}


	private String getVoucherNo(String locCode, String pmtType, String receiptDate) {

		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd-MM-yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String appendstring = null,sINstartingNo="";
			
			if (pmtType.equals("B")) {

						String receipt = receiptDateyear.substring(2);
						sVNYear =  "ABP" + receipt + "%";
						sVNLocn = "ABP";
						sVNstartingNo =  "ABP" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				
				
			}
			else if (pmtType.equals("C")) {
				
					receiptDate = receiptDateyear.substring(2);
					sVNYear = "ACP" + receiptDate + "%";
					sVNLocn = "ACP";
					sVNstartingNo = "ACP" + receiptDate + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return voucherNo;
	}
	
}
