package com.feedertech.finance.transaction.cashbankreceipt;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentBean;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationQueryUtil;
import com.feedertech.finance.transaction.remittanceRcpt.RemittanceRcptQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.finance.transaction.HeaderTcAmount;
import com.google.common.io.Files;

@Repository
public class CashBankReceiptDAOImpl implements CashBankReceiptDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(CashBankReceiptDAOImpl.class);
	
	private static double localExRate = 0.0;
	
	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Override
	public CashBankReceiptResultBean getBankDrpDwn() throws CustomException {
		CashBankReceiptResultBean resultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> bankList = new ArrayList<>();
		try {
			bankList = jdbcTemplate.query(CashBankReceiptQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setObjCashBankReceiptListBean(bankList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Bank Account List", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	

	@Override
	public CashBankReceiptResultBean getCashDrpDwn() throws CustomException {
		CashBankReceiptResultBean resultBean = new CashBankReceiptResultBean();
		List<SelectivityBean> cashList = new ArrayList<>();
		try {
			cashList = jdbcTemplate.query(CashBankReceiptQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setObjCashBankReceiptListBean(cashList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Currency List", e);
			throw new CustomException("Error in Get Currency List");
		}
		return resultBean;
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedPayerList() {
		List<PayerSupplierMappingBean> lPayerList = new ArrayList<>();
		try {
			lPayerList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_MAPPED_PAYER_LIST,new BeanPropertyRowMapper<>(PayerSupplierMappingBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Payer List", e);
		}
		return lPayerList;
	}
	
	@Override
	public List<PayerSupplierMappingBean> getMappedPayerListFilter(String payerCode) {
		List<PayerSupplierMappingBean> lPayerList = new ArrayList<>();
		try {
			lPayerList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_MAPPED_PAYER_FILTER_LIST,new Object[]{payerCode},new BeanPropertyRowMapper<>(PayerSupplierMappingBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Payer List", e);
		}
		return lPayerList;
	}
	

	@Override
	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode) {
		List<PayerSupplierMappingBean> lSupplierList = new ArrayList<>();
		try {
			lSupplierList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_MAPPED_SUPPLIER_LIST,new Object[]{sPayerCode},new BeanPropertyRowMapper<>(PayerSupplierMappingBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Supplier List", e);
		}
		return lSupplierList;
	}
	
	@Override
	public CashBankReceiptResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException {
		CashBankReceiptResultBean resultBean = new CashBankReceiptResultBean();
		List<CashBankReceiptListBean> lCurrExgList = new ArrayList<>();
		try {
			lCurrExgList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CURR_EXG_FROM_ACCOUNT_CODE, new Object[] {accountNo},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			resultBean.setObjCashBankReceiptListListBean(lCurrExgList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Currency List", e);
		}
		return resultBean;
	}

	

	@Override
	public synchronized CashBankReceiptResultBean addAgencyReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException 
	{
		alignHeaderTc(objCashBankReceiptListBean);
		boolean success = false;
		String sMessage="";
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		localExRate = commonUtilityService.getLocalCurrencyExRate(objCashBankReceiptListBean.getCbReceiptDate());

		try {
			
			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				// code added for inter-company transaction
				if (!(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()))) {
					
					String creditaccount = "";
					String debitaccount = "";
					String debitnarration = "";
					String creditnarration = "";
					String creditcomp="";
					String debitcomp="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCBRListDetailBean.getCompanyCode() });
					
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
							objResultBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCashBankReceiptListBean.getCompanyCode() });
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							objResultBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
							//objResultBean.setMessage(sMessage);
						}
					}
					
				}
			}
			
			if(sMessage.equalsIgnoreCase("")){
			
			
			System.out.println("voucherDate::::::::"+objCashBankReceiptListBean.getCbReceiptDate());
			String voucherNo = getAgencyVoucherNo_new(objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getCompanyCode());
			System.out.println("voucherNo::::::::"+voucherNo);
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			int count = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.CHECK_DUPLICATION_CHECK,new Object[]{
					objCashBankReceiptListBean.getCbReceiptDate(),objCashBankReceiptListBean.getChequeNO(),objCashBankReceiptListBean.getExchangeRate(),objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getNarration(),objCashBankReceiptListBean.getCompanyCode()}, Integer.class);
			if(count==0){
		
	//	 if(objCashBankReceiptListBean.getCompanyCode().contains("C0028")){
	/*		jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_AGENCY_CASHBANK_RECEIPT_HDR_SIAR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),true);
		 }else{*/
				jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_AGENCY_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
						objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
						objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
						objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
						objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
						objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
						objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
						objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.getLocalAmount());
		// }
		 
		/* if(objCashBankReceiptListBean.getCompanyCode().contains("C0028")){
			 objCashBankReceiptListBean.setTradeflag(true);
		 }*/

			success = saveCashBankReceiptDebitHeaderProcedureCall(objCashBankReceiptListBean);
			success = saveCashBankReceiptDetail(objCashBankReceiptListBean,userId , objCashBankReceiptListBean.getCbReceiptDate());
			objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
			
			}else{
				objResultBean.setSuccess(false);
				objResultBean.setMessage("Receipt is already there for this data");
			}
			if (success)
				objResultBean.setSuccess(true);
			else{
				objResultBean.setSuccess(false);
			}
			
			}
			objResultBean.setMessage(sMessage);
		} catch (CustomException e) {			
			e.printStackTrace();

			
		}
		return objResultBean;
	}
	
	
	@Override
	public synchronized CashBankReceiptResultBean addoverdueHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException {
		alignHeaderTc(objCashBankReceiptListBean);
		boolean success = false;
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		try {
			System.out.println("voucherDate::::::::"+objCashBankReceiptListBean.getCbReceiptDate());
			String voucherNo = getOverdueVoucherNo_new(objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getCompanyCode());
			System.out.println("voucherNo::::::::"+voucherNo);
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			int count = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.CHECK_DUPLICATION_CHECK,new Object[]{
					objCashBankReceiptListBean.getCbReceiptDate(),objCashBankReceiptListBean.getChequeNO(),objCashBankReceiptListBean.getExchangeRate(),objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getNarration(),objCashBankReceiptListBean.getCompanyCode()}, Integer.class);
			if(count==0){
		
		 
			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_OVER_DUE_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());

			success = saveCashBankReceiptDebitHeaderProcedureCall(objCashBankReceiptListBean);
			success = saveoverdueDetail(objCashBankReceiptListBean,userId , objCashBankReceiptListBean.getCbReceiptDate());
			objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
			
			}else{
				objResultBean.setSuccess(false);
				objResultBean.setMessage("OverDue Freight  is already there for this data");
			}
			if (success)
				objResultBean.setSuccess(true);
			else{
				objResultBean.setSuccess(false);
			}
			
			
		} catch (CustomException e) {			
			e.printStackTrace();

			
		}
		return objResultBean;
	}

	public String getAgencyVoucherNo() throws CustomException {
		String append = null,sVNYear="",sVNLocn="",sVNstartingNo="";
		String query = null, generateVoucherNo_latest = null;
		int len;
		String voucherNo = "";

    	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		try {
		//	sCurrentYear = sCurrentYear.substring(2);
			sVNYear = "AR" + sCurrentYear + "%";
			sVNLocn = "AR";
			sVNstartingNo = "AR" + sCurrentYear + "00001";
			int sVNYearLength = sVNLocn.length() + 1;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
					new Object[] { sVNstartingNo, sVNLocn, sVNYear });
			for (Map row : rows) {
				voucherNo = (String) row.get("VOUCHER_NO");
			}				
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}
	
	private String getLocation(String sCompanyId) {
		String sLocation = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GET_LOCATION, new Object[] { sCompanyId });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	public String getAgencyVoucherNo_new(String receiptDate, String sCompanyCode) throws CustomException, ParseException {
		String append = null,sVNYear="",sVNLocn="",sVNstartingNo="";
		String query = null, generateVoucherNo_latest = null;
		int len;
		String voucherNo = "";
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(receiptDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		receiptDate = receiptDateyear.substring(2);
		 String sLocation = getLocation(sCompanyCode);
		 String sLocationCode = sLocation.substring(0, 2);
		 
//	/	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		try { 
		//	sCurrentYear = sCurrentYear.substring(2);
			if(!"DU".equalsIgnoreCase(sLocationCode)) {
					sVNYear =  "SIAR" + receiptDate + "%";
					sVNLocn = "SIAR";
					sVNstartingNo =  "SIAR" + receiptDate + "00001";
					System.out.println(sVNYear);
					System.out.println(sVNLocn);
					System.out.println(sVNstartingNo);
			  
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SING,
						new Object[] {sVNstartingNo, sVNLocn, sVNYear });
				for (Map row : rows) {
					voucherNo = (String) row.get("VOUCHER_NO");
				}
			}
			else if("CH".equalsIgnoreCase(sLocationCode)){
				sVNYear =  "CIAR" + receiptDate + "%";
				sVNLocn = "CIAR";
				sVNstartingNo =  "CIAR" + receiptDate + "00001";
				System.out.println(sVNYear);
				System.out.println(sVNLocn);
				System.out.println(sVNstartingNo);
		  
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SING,
					new Object[] {sVNstartingNo, sVNLocn, sVNYear });
			for (Map row : rows) {
				voucherNo = (String) row.get("VOUCHER_NO");
			}
			}
			
			else {
			sVNYear = "AR" + receiptDate + "%";
			sVNLocn = "AR";
			sVNstartingNo = "AR" + receiptDate + "00001";
			int sVNYearLength = sVNLocn.length() + 1;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
					new Object[] { sVNstartingNo, sVNLocn, sVNYear });
			for (Map row : rows) {
				voucherNo = (String) row.get("VOUCHER_NO");
			}				
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}
	
	
	
	public String getOverdueVoucherNo_new(String receiptDate, String sCompanyCode) throws CustomException, ParseException {
		String append = null,sVNYear="",sVNLocn="",sVNstartingNo="";
		String query = null, generateVoucherNo_latest = null;
		int len;
		String voucherNo = "";
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(receiptDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		receiptDate = receiptDateyear.substring(2);
		 String sLocation = getLocation(sCompanyCode);
		 String sLocationCode = sLocation.substring(0, 2);
		 
//	/	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		try {
		//	sCurrentYear = sCurrentYear.substring(2);
			if(!"DU".equalsIgnoreCase(sLocationCode)) {
					sVNYear =  "SADN" + receiptDate + "%";
					sVNLocn = "SADN";
					sVNstartingNo =  "SADN" + receiptDate + "00001";
					System.out.println(sVNYear);
					System.out.println(sVNLocn);
					System.out.println(sVNstartingNo);
			  
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AR_AUTOGEN_FOR_OVER_DUE_CASHBANK_VOUCHER_NO_SING,
						new Object[] {sVNstartingNo, sVNLocn, sVNYear });
				for (Map row : rows) {
					voucherNo = (String) row.get("VOUCHER_NO");
				}
			}else {
			sVNYear = "ADN" + receiptDate + "%";
			sVNLocn = "ADN";
			sVNstartingNo = "ADN" + receiptDate + "00001";
			int sVNYearLength = sVNLocn.length() + 1;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_OD_CASHBANK_VOUCHER_NO_DUBAI,
					new Object[] { sVNstartingNo, sVNLocn, sVNYear });
			for (Map row : rows) {
				voucherNo = (String) row.get("VOUCHER_NO");
			}				
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}
	public String getAgencyVoucherNo_Old() throws CustomException {
		String append = null;
		String query = null, generateVoucherNo_latest = null;
		int len;
		String voucherNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		try {
			append = "AR" + Math.abs(Integer.parseInt(sCurrentYear.substring(2, 4)));
			len = append.length() + 1;
			query = "select '" + append + "' ";
			generateVoucherNo_latest = "|| nvl(lpad(to_char(max(to_number(substr(" + "VOUCHER_NO," + len
					+ ")))+1), decode(length(to_char(max(to_number(" + "substr(VOUCHER_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char"
					+ "(max(to_number(substr(VOUCHER_NO," + len + ")))+1))),'0'),'00001') " + "from CASHBANK_RECEIPT_HDR	where VOUCHER_NO like ";

			query = query + generateVoucherNo_latest + "'" + append + "%' AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
			voucherNo = jdbcTemplate.queryForObject(query, String.class).toString();

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}
//lsie	
	@Override
	public CashBankReceiptResultBean addCashBankReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException {
		alignHeaderTc(objCashBankReceiptListBean);
		boolean success = false;
		String sMessage="";
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		localExRate = commonUtilityService.getLocalCurrencyExRate(objCashBankReceiptListBean.getCbReceiptDate());

		try {
			
			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				// code added for inter-company transaction
				if (!(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()))) {
					String creditaccount = "";
					String debitaccount = "";
					String debitnarration = "";
					String creditnarration = "";
					String creditcomp="";
					String debitcomp="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCBRListDetailBean.getCompanyCode() });
					
					
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
							objResultBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCashBankReceiptListBean.getCompanyCode() });
					
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
						}
					}
					
				}
			}
			
			
			
			
			
			
			if(sMessage.equalsIgnoreCase("")){	
			
			
			int j = 0;
			String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
			locationName = locationName.substring(0, 2);
			String voucherNo = getVoucherNo(objCashBankReceiptListBean.getPaymentMode(), locationName ,objCashBankReceiptListBean.getCbReceiptDate());
			System.out.println("voucherNo::::::::"+voucherNo);
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			System.out.println("refNo::::::::"+refNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			String draftno = objCashBankReceiptListBean.getDraftNo();
			if(objCashBankReceiptListBean.getDraftMode() != null){
			if(objCashBankReceiptListBean.getDraftMode().equalsIgnoreCase("D")){
	        		 jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_DTL_TEMP, new Object[] { objCashBankReceiptListBean.getDraftNo() });
	        		 jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_HDR_TEMP, new Object[] { objCashBankReceiptListBean.getDraftNo() });
	        		 jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL_TEMP, new Object[] { objCashBankReceiptListBean.getDraftNo() });
			}
			}
			try{
			int iRcpt = jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.isTradeflag(),objCashBankReceiptListBean.getLocalAmount(),objCashBankReceiptListBean.getBankMode());

			if(iRcpt>0){
				success = saveCashBankReceiptDebitHeaderProcedureCall(objCashBankReceiptListBean);				
				success = saveCashBankReceiptDetail(objCashBankReceiptListBean,userId,objCashBankReceiptListBean.getCbReceiptDate());				
				objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
				
				// ADDED BY SUNDAR FOR DARFT FILE INSERTIONS
				
				j = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.getDraftFileCount, new Object[] { draftno }, Integer.class);
				
				if(j> 0) {
					
						FileCopyThread(draftno, objCashBankReceiptListBean.getVoucherNo());

						jdbcTemplate.update(CashBankReceiptQueryUtil.deleteQuotationFiles, draftno);
					
				}
				
				// END
				
				UserLog userLog = userlogDao.userLogForInsert(objCashBankReceiptListBean, voucherNo, userId);
				auditLogDao.auditLogForInsert(objCashBankReceiptListBean, userLog, null);
				
				if(StringUtils.isNotBlank(objCashBankReceiptListBean.getDocNo())) {
				    jdbcTemplate.update("update vat_hdr set payment_voucher =? where doc_no =? and status = 'ACTIVE'", voucherNo,objCashBankReceiptListBean.getDocNo());
				}
				
			//	success = sendMailAttachmentHeader(objCashBankReceiptListBean.getVoucherNo());
			}
			}catch(DuplicateKeyException de){
				if(!CommonUtil.returnEmptyForNull(de.getMessage()).isEmpty() && 
						de.getMessage().contains("cbr_vno_ukey")){
					objResultBean.setMessage("Duplicate values occured.");
				}
			}
			if (success)
				objResultBean.setSuccess(true);
			else{
				objResultBean.setSuccess(false);
			}
			}
			objResultBean.setMessage(sMessage);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Unable to Save!", e);
			addCashBankReceiptHdrDraft( objCashBankReceiptListBean,  userId,  companyCode);
		}
		return objResultBean;
	}
	
	
	@Override
	public CashBankReceiptResultBean insertFiles(String voucherNo, String originalFilename, String filepath) {
		CashBankReceiptResultBean cashbankbean = new CashBankReceiptResultBean();
		try {
			jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { voucherNo, originalFilename,filepath});
			sendMail(voucherNo, null);
		} catch (Exception se) {
			se.printStackTrace();
			sendMail(voucherNo, se);
			throw se;
		}
		return cashbankbean;
	}

	@SuppressWarnings("deprecation")
	public boolean sendMail(String voucherNo, Exception se) {
		boolean success = false;
		CashBankReceiptListBean bean = new CashBankReceiptListBean();
		String fileName = "";
		int fileCount = 0;
		String formCode = "F3684";
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		try {
			final Email email = new Email();
			StringBuffer sb = new StringBuffer();
			String companyname = "";

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = getReceiptVoucherforView(voucherNo);

			String Username = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.emp, new Object[] { userId }, String.class);

			String CreatedDate = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.crtDate, new Object[] { voucherNo }, String.class);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GETCOMPANYUSERLIST, new Object[] { formCode, userId });

			for (Map row : rows) {
				companyname = String.valueOf(row.get("text"));
			}

//			for (QuotationFileBean files : bean.getFiles()) {
//
//				if (fileName == "") {
//					fileName = files.getFilename();
//				} else {
//					fileName += "," + files.getFilename();
//				}
//			}

			if (bean.getPaymentMode().equals("B")) {
				bean.setPaymentMode("Bank");
			} else if (bean.getPaymentMode().equals("C")) {
				bean.setPaymentMode("Cash");
			}
			
			fileCount =jdbcTemplate.queryForInt(CashBankReceiptQueryUtil.getFileCount, new Object[] { voucherNo });
			
			if(fileCount>=1) {
				fileName =jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.getFileName, new Object[] { voucherNo }, String.class);
			}else {
				fileName="";
			}
			
			
			
			sb.append("<br><br><html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>" + "THE CASH BANK RECEIPT UPLOAD DETAILS </b></FONT></td></tr></TABLE><br> ");
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: #acd457;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER NO</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FILE NAME</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FILE COUNT</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>UPLOAD DATE</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>USER DETAIL</b></font></TD>" + "</TR>");

			sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoucherNo()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + fileName
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + fileCount
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CreatedDate
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + Username + "</font></TD></TR><br>");
			sb.append("</table></body></html>");

			sb.append("<br><br><html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>" + "THE CASH BANK RECEIPT HEADER</b></FONT></td></tr></TABLE><br> ");

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: #acd457;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TYPE OF PAYMENT</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BANK A/C</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CURRENCY</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EX RATE</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMT</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>RECEIVED FROM</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CHQ NO</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CHQ DATE</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMT(USD)</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED BY</b></font></TD>" + "</TR>");

			sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoucherNo()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + companyname
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPaymentMode()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getAccountName()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getAcctCurrency()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getExchangeRate()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTcAmountHdr()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getReceivedFrom()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getChequeNO()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getChequeDate()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getBcAmountHdr()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getNarration()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CreatedDate
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + Username + "</font></TD></TR><br>");
			sb.append("</table></body></html>");

			sb.append("<br><br><br><br><html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>" + "THE CASH BANK RECEIPT DETAIL</b></FONT></td></tr></TABLE><br> ");

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: #acd457;'>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT NAME</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SHORT DETAIL</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CURRENCY</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EXCHANGE RATE</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TC AMOUNT</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BC AMOUNT (USD)</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TOTAL TC AMOUNT</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TOTAL BC AMOUNT(USD)</b></font></TD>" + "</TR>");

			for (int i = 0; i < bean.getCshBankDetail().size(); i++) {
				sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + companyname
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ (jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.accname, new Object[] { bean.getCshBankDetail().get(i).getAcctHeadCode() }, String.class))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getSubAccountName()				+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getVoyageCode()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getVesselCode()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getSectorCode()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getShortDetail()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getCurrency()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getExgRate()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getTcamount()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCshBankDetail().get(i).getBcamount()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTotalTcAmount()
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTotalBcAmount() + "</font></TD></TR><br>");
			}

			sb.append("</table></body></html>");

			if (fileCount == 0) {
				sb.append("<div>Note</div>");
				sb.append("<div style=\"width:100%;color:red;font-size:30px;text-align: center;\">" + se + "</div></body></html>");
			}

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			sb.append("<div>MARSALINER Support.</div>");

			email.setFromEmailAddress("appsupport@marsaocean.com");
            String[] toMail = { "marsafeeders@gmail.com" };
			email.setToEmailAddress(toMail);

			email.setBodyText(sb.toString());
			// email.setBodyHtml(body.toString());
			if (bean.getVoucherNo() != null && !bean.getVoucherNo().isEmpty()) {
				email.setSubject(bean.getVoucherNo() + "-CASH BANK RECEIPT (MARSALINER)-" + dateTimeFormat.format(new Date()));
			} else {
				email.setSubject(bean.getVoucherNo() + "-CASH BANK RECEIPT (MARSALINER)-" + dateTimeFormat.format(new Date()));
			}
			String filepath = ConfigurationProps.quotationFilesPath + "/" + voucherNo;
			List<String> files = new ArrayList<>();
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						files.add(filepath + "/" + fileEntry.getName());
						System.out.println("File Path : " + filepath + "/" + fileEntry.getName());
					}
				}
			}

			try {
				MailUtility.sendMailMultipleAttachments(email, files);
				success = true;
			} catch (Exception e) {
				e.printStackTrace();
				success = false;
			}
		} catch (Exception e) {
			e.printStackTrace(pw);
		}
		return success;
	}



	public String getRefernceNo(String sPaymentMode, String sCompanyCode, String sVoucherNo) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if (sPaymentMode.equals("B")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				refno = sVoucherNo;
				//refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_BANK_FEEDER, String.class);
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_BANK_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else if (sPaymentMode.equals("C")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				//refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_CASH_FEEDER, String.class);
				refno = sVoucherNo;
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_CASH_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else if (sPaymentMode.equals("A")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				//refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_AGENT_FEEDER, String.class);
				refno = sVoucherNo;
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_AGENT_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		}

		return refno;
	}

	private boolean saveCashBankReceiptInvoiceDetail(CashBankReceiptDetailBean objCashBankReceiptDetailBean, String sReceiptCode) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			List<CBInvoiceAllocationBean> lcbInvoiceDtl = objCashBankReceiptDetailBean.getCbInvoiceDtl();
		if(objCashBankReceiptDetailBean.getIsTradeDebtors()){// fix the invoice fetched for freight received account while save receipt (Mail sub-APS CONTAINER LINE DMCC - Wrong allocation of invoices)
              System.out.println("---");
			if(lcbInvoiceDtl != null){
				for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : lcbInvoiceDtl) {
					
					String amt=objCBInvoiceAllocationBean.getInvoiceNo();
//					String finalstring="";
//				    String[] amtarr = amt.split("/");
//					finalstring = (amtarr[0]);
//					objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
					jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST,
							new Object[] { sReceiptCode, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
									objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
									objCashBankReceiptDetailBean.getSubAccountCode(),"10080001",userDetails.getUserId(),localExRate * objCBInvoiceAllocationBean.getPaidBCAmount()});
				}
			}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Receipt Invoice Detail Records!", e);
		}

		return isSuccess;
	}

	
	private boolean saveCashBankReceiptInvoiceDetailDraft(CashBankReceiptDetailBean objCashBankReceiptDetailBean, String sReceiptCode) {
		boolean isSuccess = false;
		try {

			List<CBInvoiceAllocationBean> lcbInvoiceDtl = objCashBankReceiptDetailBean.getCbInvoiceDtl();
			if(lcbInvoiceDtl != null){
				for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : lcbInvoiceDtl) {
					
					String amt=objCBInvoiceAllocationBean.getInvoiceNo();
					String finalstring="";
				
						String[] amtarr = amt.split("/");
						finalstring = (amtarr[0]);
						objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
					jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST_DRAFT,
							new Object[] { sReceiptCode, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
									objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
									objCashBankReceiptDetailBean.getSubAccountCode(),"",localExRate * objCBInvoiceAllocationBean.getPaidBCAmount()  });
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Receipt Invoice Detail Records!", e);
		}

		return isSuccess;
	}

	/** Puts the header TC back into the bank account's currency before it is saved or posted. */
	private void alignHeaderTc(CashBankReceiptListBean bean) {
		if (bean.getCshBankDetail() == null) {
			return;
		}
		List<String> lineCurrencies = new ArrayList<>();
		double lineTcTotal = 0;
		for (CashBankReceiptDetailBean line : bean.getCshBankDetail()) {
			lineCurrencies.add(line.getCurrency());
			lineTcTotal += line.getTcamount();
		}
		List<String> account = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_CURRENCY, String.class,
				bean.getAccountName());
		if (account.isEmpty()) {
			return;
		}
		String currency = account.get(0);
		Double tc = HeaderTcAmount.correction(currency, bean.getCurrency(), bean.getTcAmountHdr(), bean.getBcAmountHdr(),
				lineCurrencies, lineTcTotal);
		if (tc != null) {
			LOGGER.warn("Receipt header TC corrected on account {}: sent {} {}, saved {} {}", bean.getAccountName(),
					bean.getCurrency(), bean.getTcAmountHdr(), currency, tc);
			bean.setTcAmountHdr(tc);
			bean.setCurrency(currency);
			bean.setExchangeRate(HeaderTcAmount.pegRate(currency));
			bean.setLocalAmount(HeaderTcAmount.localAmount(currency, tc, bean.getBcAmountHdr()));
		}
	}

	private boolean saveCashBankReceiptDebitHeaderProcedureCall(CashBankReceiptListBean objCashBankReceiptListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankReceiptListBean.getAccountName());
			objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankReceiptListBean.getAccountName().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(objCashBankReceiptListBean.getVoucherNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankReceiptListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objCashBankReceiptListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCashBankReceiptListBean.getBcAmountHdr());
			objGeneralLedgerProcedureBean.setTcAmount(objCashBankReceiptListBean.getTcAmountHdr());
			objGeneralLedgerProcedureBean.setLedgerDate(objCashBankReceiptListBean.getCbReceiptDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCashBankReceiptListBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCashBankReceiptListBean.getSubAccountCode());
			objGeneralLedgerProcedureBean.setNarration(objCashBankReceiptListBean.getNarration());
			objGeneralLedgerProcedureBean.setRefNo(objCashBankReceiptListBean.getRefNo());
			
			objGeneralLedgerProcedureBean.setTradeflag(objCashBankReceiptListBean.isTradeflag());
			objGeneralLedgerProcedureBean.setLocalAmount(objCashBankReceiptListBean.getLocalAmount());
		/**
		 * select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?)
		 */
			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_CR, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(),0,"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.isTradeflag(),objGeneralLedgerProcedureBean.getLocalAmount()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (DataAccessException e) {
			e.printStackTrace();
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
	private boolean saveCashBankReceiptDetail(CashBankReceiptListBean objCashBankReceiptListBean, String userId , String recDate) {
		boolean flagCBRcptDet = false;
		// code added for inter-company transaction
		int iCounter = 0;
		int slNo  = 0;
		String sCompanyCode = "";
		boolean isInterCompanyTransaction = false;
		String subaccountname="";
		List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
		try {

			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				
				System.out.println(objCashBankReceiptListBean.getCompanyCode()+"---"+objCBRListDetailBean.getCompanyCode());
				
				System.out.println(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()));
				// code added for inter-company transaction
				if (!(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
			 
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCBRListDetailBean.getCompanyCode() });
					for (Map row : rowsdata) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCashBankReceiptListBean.getCompanyCode() });
					for (Map row : rowsdata1) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					if(!objCBRListDetailBean.getSubAccountCode().equalsIgnoreCase("")){
					subaccountname=jdbcTemplate.queryForObject(RemittanceRcptQueryUtil.GET_SUBACCOUNTNAME, new Object[] { objCBRListDetailBean.getSubAccountCode(),objCBRListDetailBean.getSubAccountCode(),objCBRListDetailBean.getSubAccountCode() },String.class);
					}
					
					
					
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCBRListDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCBRListDetailBean.getExgRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION  +" - "+creditnarration+" - "+ objCashBankReceiptListBean.getVoucherNo()+"-"+objCBRListDetailBean.getSubAccountCode()+"-"+subaccountname);
					//objJournalVoucherCreditBean.setNarration(objCBRListDetailBean.getShortDetail());
					objJournalVoucherCreditBean.setTcCreditAmount(objCBRListDetailBean.getTcamount());
					objJournalVoucherCreditBean.setDepartmentCode(objCBRListDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setVesselCode(objCBRListDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCBRListDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCBRListDetailBean.getBcamount());
					//objJournalVoucherCreditBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCBRListDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCBRListDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCBRListDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCBRListDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCBRListDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCBRListDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objCashBankReceiptListBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCBRListDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCBRListDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCBRListDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCBRListDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setJvType(objCBRListDetailBean.getJvType());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCBRListDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objCBRListDetailBean.getExgRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCBRListDetailBean.getTcamount());
					objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration+" - "+ objCashBankReceiptListBean.getVoucherNo()+"-"+objCBRListDetailBean.getSubAccountCode()+"-"+subaccountname);
					//objJournalVoucherDebitBean.setNarration(objCBRListDetailBean.getShortDetail());
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objCBRListDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setVesselCode(objCBRListDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCBRListDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCBRListDetailBean.getBcamount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCBRListDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCBRListDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCBRListDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCBRListDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCBRListDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCBRListDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCBRListDetailBean.getCompanyCode());
					objJournalVoucherDebitBean.setCostCenter(objCBRListDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCBRListDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCBRListDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCBRListDetailBean.getPortSequence());
					objJournalVoucherDebitBean.setJvType(objCBRListDetailBean.getJvType());

					lJournalVoucherList.add(objJournalVoucherDebitBean);
				}

				/*
				 * if (iCounter == 0) { sCompanyCode =
				 * objCBRListDetailBean.getCompanyCode();
				 * 
				 * } else { if (sCompanyCode ==
				 * objCBRListDetailBean.getCompanyCode()) { sCompanyCode =
				 * objCBRListDetailBean.getCompanyCode(); } else {
				 * isInterCompanyTransaction = true; } }
				 */
				iCounter++;
//				flagCBRcptDet = insertCashBankReceiptDetail(objCashBankReceiptListBean, objCBRListDetailBean,userId);
//				saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());

				
				objCBRListDetailBean.setSiNo(iCounter);
				boolean flag = false;
				flagCBRcptDet = insertCashBankReceiptDetail(objCashBankReceiptListBean, objCBRListDetailBean, userId);
				saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());

				/*if (iCounter == 1) {
					flag = true;
				} else {
					flag = false;
				}
				if (flag == true) {
					saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());
				}*/
				
				
			}
			// Auto generated jv for inter-company transaction
			isInterCompanyTransaction = false;
			if (isInterCompanyTransaction) {
				try {
					DateFormat formatter;
					formatter = new SimpleDateFormat("dd/MM/yyyy");
					Date date = formatter.parse(objCashBankReceiptListBean.getCbReceiptDate());
					SimpleDateFormat df = new SimpleDateFormat("yyyy");
					String crYear = df.format(date);
					String crDate = crYear.substring(2);
					
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String journalNumber = generateJournalVoucherNumber_New(objCashBankReceiptListBean.getCompanyCode(),recDate);
					String journalRefNo = getJournalRefernceNoOnSave(objCashBankReceiptListBean.getCompanyCode(), journalNumber,crDate);
					jdbcTemplate
							.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
									new Object[] { journalNumber, objCashBankReceiptListBean.getCbReceiptDate(),
											AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCashBankReceiptListBean.getCompanyCode(),
											journalRefNo,null});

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
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(), objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit() });

						iJvDtlCount++;
					}

					// updating cashbank hdr table- for relating jv.no

					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { journalNumber, objCashBankReceiptListBean.getVoucherNo() });
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_receipt(?)", 
					new Object[] { objCashBankReceiptListBean.getVoucherNo() });
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}
	
	
	
	
	
	private boolean saveoverdueDetail(CashBankReceiptListBean objCashBankReceiptListBean, String userId , String recDate) {
		boolean flagCBRcptDet = false;
		// code added for inter-company transaction
		int iCounter = 0;
		int slNo  = 0;
		String sCompanyCode = "";
		boolean isInterCompanyTransaction = false;
		List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
		try {

			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				
				System.out.println(objCashBankReceiptListBean.getCompanyCode()+"---"+objCBRListDetailBean.getCompanyCode());
				
				System.out.println(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()));
				// code added for inter-company transaction
				if (!(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					
					String creditaccount="";
					String debitaccount="";
					String debitnarration="";
					String creditnarration="";
			 
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCBRListDetailBean.getCompanyCode() });
					for (Map row : rowsdata) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCashBankReceiptListBean.getCompanyCode() });
					for (Map row : rowsdata1) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCBRListDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCBRListDetailBean.getExgRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					//objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION  +" - "+creditnarration);
					objJournalVoucherCreditBean.setNarration(objCBRListDetailBean.getShortDetail());
					objJournalVoucherCreditBean.setTcCreditAmount(objCBRListDetailBean.getTcamount());
					objJournalVoucherCreditBean.setDepartmentCode(objCBRListDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setVesselCode(objCBRListDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objCBRListDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objCBRListDetailBean.getBcamount());
					//objJournalVoucherCreditBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objCBRListDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objCBRListDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objCBRListDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objCBRListDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objCBRListDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objCBRListDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objCashBankReceiptListBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objCBRListDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objCBRListDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objCBRListDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objCBRListDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setJvType(objCBRListDetailBean.getJvType());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objCBRListDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objCBRListDetailBean.getExgRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objCBRListDetailBean.getTcamount());
					//objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
					objJournalVoucherDebitBean.setNarration(objCBRListDetailBean.getShortDetail());
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objCBRListDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setVesselCode(objCBRListDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objCBRListDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objCBRListDetailBean.getBcamount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					//objJournalVoucherDebitBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objCBRListDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objCBRListDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objCBRListDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objCBRListDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objCBRListDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objCBRListDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objCBRListDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objCBRListDetailBean.getCompanyCode());
					objJournalVoucherDebitBean.setCostCenter(objCBRListDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objCBRListDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objCBRListDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objCBRListDetailBean.getPortSequence());
					objJournalVoucherDebitBean.setJvType(objCBRListDetailBean.getJvType());

					lJournalVoucherList.add(objJournalVoucherDebitBean);
				}

				/*
				 * if (iCounter == 0) { sCompanyCode =
				 * objCBRListDetailBean.getCompanyCode();
				 * 
				 * } else { if (sCompanyCode ==
				 * objCBRListDetailBean.getCompanyCode()) { sCompanyCode =
				 * objCBRListDetailBean.getCompanyCode(); } else {
				 * isInterCompanyTransaction = true; } }
				 */
				iCounter++;
//				flagCBRcptDet = insertCashBankReceiptDetail(objCashBankReceiptListBean, objCBRListDetailBean,userId);
//				saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());

				
				objCBRListDetailBean.setSiNo(iCounter);
				boolean flag = false;
				flagCBRcptDet = insertoverdueinvoiceDetail(objCashBankReceiptListBean, objCBRListDetailBean, userId);
				saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());

				/*if (iCounter == 1) {
					flag = true;
				} else {
					flag = false;
				}
				if (flag == true) {
					saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());
				}*/
				
				
			}
			// Auto generated jv for inter-company transaction
			//isInterCompanyTransaction = false;
			if (isInterCompanyTransaction) {
				try {
					DateFormat formatter;
					formatter = new SimpleDateFormat("dd/MM/yyyy");
					Date date = formatter.parse(objCashBankReceiptListBean.getCbReceiptDate());
					SimpleDateFormat df = new SimpleDateFormat("yyyy");
					String crYear = df.format(date);
					String crDate = crYear.substring(2);
					
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String journalNumber = generateJournalVoucherNumber_New(objCashBankReceiptListBean.getCompanyCode(),recDate);
					String journalRefNo = getJournalRefernceNoOnSave(objCashBankReceiptListBean.getCompanyCode(), journalNumber,crDate);
					jdbcTemplate
							.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
									new Object[] { journalNumber, objCashBankReceiptListBean.getCbReceiptDate(),
											AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCashBankReceiptListBean.getCompanyCode(),
											journalRefNo,null});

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
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit() });

						iJvDtlCount++;
					}

					// updating cashbank hdr table- for relating jv.no

					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_OVERDUE_HDR,
							new Object[] { journalNumber, objCashBankReceiptListBean.getVoucherNo() });
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_receipt(?)", 
					new Object[] { objCashBankReceiptListBean.getVoucherNo() });
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}

	public String getJournalRefernceNoOnSave(String sCompanyCode, String journalNumber,String year) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = "FJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV,new Object[]{refno,refno+"%"}, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV,new Object[]{refno,refno+"%"}, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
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

	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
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
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + sCurrentYear;				
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
						new Object[] { sJVstartingNo, sJVYear, sJVYearWithLike });*/
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),6,?)|| lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),6)) as int)+1 as text),4,'0') END AS JOURNAL_NO FROM journalvoucher_hdr where JOURNAL_NO like ? ",
						new Object[] { sJVstartingNo, sJVYear, sJVYearWithLike });
				
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return journalNo;
	}
	
	
	public String generateJournalVoucherNumber1(String sCompanyCode,String allocateDate) throws CustomException {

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
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	        String[] arrOfStr = allocateDate.split("/", 3); 

			String sCurrentYear = arrOfStr[2];
			sCurrentYear = sCurrentYear.substring(2);


			if (!sLocnName.equalsIgnoreCase("DU")) {
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + sCurrentYear;				
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
						new Object[] { sJVstartingNo, sJVYear, sJVYearWithLike });*/
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),6,?)|| lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),6)) as int)+1 as text),4,'0') END AS JOURNAL_NO FROM journalvoucher_hdr where JOURNAL_NO like ? ",
						new Object[] { sJVstartingNo, sJVYear, sJVYearWithLike });
				
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return journalNo;
	}


	public String generateJournalVoucherNumber_New(String sCompanyCode , String receiptDate) throws CustomException {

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
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			//sCurrentYear = sCurrentYear.substring(2);
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
		    String receipt = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + receipt + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + receipt;				
				sJVstartingNo = sLocnName+"MJV" + receipt+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + receipt + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + receipt;				
				sJVstartingNo = "MJV" + receipt+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException | ParseException e) {
			e.printStackTrace();
		}
		return journalNo;
	}

	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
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
	
	private boolean insertCashBankReceiptDetail(CashBankReceiptListBean objCashBankReceiptListBean, CashBankReceiptDetailBean objCBRcptDetailBean, String userId) {
		boolean isFlag = false;
		
		Random rand = new Random();
		try {
		
			if(objCBRcptDetailBean.getPortCode()!=null){
				if(objCBRcptDetailBean.getPortCode().contains("-")){
					String[] polseq=objCBRcptDetailBean.getPortCode().split("-");
					objCBRcptDetailBean.setPortSequence(polseq[0]);
					objCBRcptDetailBean.setPortCode(polseq[1]);
					}
				}
			
			int iRcptDtl = jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT_DTL,
					new Object[] { objCashBankReceiptListBean.getVoucherNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean.getShortDetail(),
							objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(), objCBRcptDetailBean.getCurrency(),
							objCBRcptDetailBean.getExgRate(), objCBRcptDetailBean.getTcamount(), objCBRcptDetailBean.getBcamount(),
							objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(), objCBRcptDetailBean.getVoyageCode(),
							objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(), objCBRcptDetailBean.getSiNo(),
							objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(), objCBRcptDetailBean.getPortCode(),
							objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(), objCBRcptDetailBean.getCustomerCode(),
							objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(), objCBRcptDetailBean.getCompanyCode(),
							objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(), objCBRcptDetailBean.getQuantityFO(),
							objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCBRcptDetailBean.getJvType(),objCBRcptDetailBean.getLocalAmount()});

			
			if(objCBRcptDetailBean.getCompanyCode().contains("C0028")&&objCashBankReceiptListBean.getVoucherNo().contains("AR")){
				 objCashBankReceiptListBean.setTradeflag(true);
			 }
			
			if(iRcptDtl>0){
				isFlag = true;
				/*if(objCBRcptDetailBean.getCbInvoiceDtl() != null){
					for(CBInvoiceAllocationBean obj : objCBRcptDetailBean.getCbInvoiceDtl()){
						jdbcTemplate.update(CashBankReceiptQueryUtil.INSERT_PENDING_LIST,objCashBankReceiptListBean.getVoucherNo(),objCBRcptDetailBean.getSiNo(),obj.getInvoiceNo());
					}
				}*/
				UserLog userLog = userlogDao.userLogForInsert(objCBRcptDetailBean, objCashBankReceiptListBean.getVoucherNo(), userId);
				auditLogDao.auditLogForInsert(objCBRcptDetailBean, userLog, null);
			}
			
		
			
			if(objCashBankReceiptListBean.getCompanyCode().contains("C0028")&&objCashBankReceiptListBean.getVoucherNo().contains("AR")&&!objCashBankReceiptListBean.isTradeflag()){
				 objCashBankReceiptListBean.setTradeflag(true);
			 }
			
			if(objCashBankReceiptListBean.isTradeflag()){
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_TRADE_FLAG_AR_TRANSACTION, new Object[] { objCashBankReceiptListBean.getVoucherNo().trim() });
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_TRADE_FLAG_AR_LEDGER, new Object[] { objCashBankReceiptListBean.getVoucherNo().trim() });
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the CashBank Receipt Detail Records!", e);
		}
		return isFlag;
	}

	
	
	private boolean insertoverdueinvoiceDetail(CashBankReceiptListBean objCashBankReceiptListBean, CashBankReceiptDetailBean objCBRcptDetailBean, String userId) {
		boolean isFlag = false;
		
		Random rand = new Random();
		try {
		
			
			int iRcptDtl = jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_OVER_DUE_DTL,
					new Object[] { objCashBankReceiptListBean.getVoucherNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean.getShortDetail(),
							objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(), objCBRcptDetailBean.getCurrency(),
							objCBRcptDetailBean.getExgRate(), objCBRcptDetailBean.getTcamount(), objCBRcptDetailBean.getBcamount(),
							objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(), objCBRcptDetailBean.getVoyageCode(),
							objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(), objCBRcptDetailBean.getSiNo(),
							objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(), objCBRcptDetailBean.getPortCode(),
							objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(), objCBRcptDetailBean.getCustomerCode(),
							objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(), objCBRcptDetailBean.getCompanyCode(),
							objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(), objCBRcptDetailBean.getQuantityFO(),
							objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCBRcptDetailBean.getJvType()});

			
			
			
			if(iRcptDtl>0){
				isFlag = true;
				/*if(objCBRcptDetailBean.getCbInvoiceDtl() != null){
					for(CBInvoiceAllocationBean obj : objCBRcptDetailBean.getCbInvoiceDtl()){
						jdbcTemplate.update(CashBankReceiptQueryUtil.INSERT_PENDING_LIST,objCashBankReceiptListBean.getVoucherNo(),objCBRcptDetailBean.getSiNo(),obj.getInvoiceNo());
					}
				}*/
				UserLog userLog = userlogDao.userLogForInsert(objCBRcptDetailBean, objCashBankReceiptListBean.getVoucherNo(), userId);
				auditLogDao.auditLogForInsert(objCBRcptDetailBean, userLog, null);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the CashBank Receipt Detail Records!", e);
		}
		return isFlag;
	}


	/**
	 * generate Voucher No based on company Location........
	 * 
	 * @param sLocnName
	 * @param pmtType
	 * @return
	 */
	
/*	@Override
	public String getVoucherNo1(String pmtType, String locCode , String receiptDate) {
 
		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String appendstring = null,sINstartingNo="";

if (pmtType.equals("B")) {

 if (!locCode.equalsIgnoreCase("DU")) {
					
					if ("SI".equals(locCode.toUpperCase())) {
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "GSIBR" + receipt + "%";
						sVNLocn = "GSIBR";
						sVNstartingNo =  "GSIBR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);
						
					} else if ("MA".equals(locCode.toUpperCase())){
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "GMABR" + receipt + "%";
						sVNLocn = "GMABR";
						sVNstartingNo =  "GMABR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);	
					}
					
					//SIBP16
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_SING_MALAYSIA,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				 }
				
else {
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "GBR" + receipt + "%";
						sVNLocn = "GBR";
						sVNstartingNo =  "GBR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				
				
			}
			else if (pmtType.equals("C")) {
				

				 if (!locCode.equalsIgnoreCase("DU")) {
									
									if ("SI".equals(locCode.toUpperCase())) {
										String receipt = receiptDateyear.substring(2);
										sVNYear =  "GSICR" + receipt + "%";
										sVNLocn = "GSICR";
										sVNstartingNo =  "GSICR" + receipt + "00001";
										System.out.println(sVNYear);
										System.out.println(sVNLocn);
										System.out.println(sVNstartingNo);
										
									} else if ("MA".equals(locCode.toUpperCase())){
										String receipt = receiptDateyear.substring(2);
										sVNYear =  "GMACR" + receipt + "%";
										sVNLocn = "GMACR";
										sVNstartingNo =  "GMACR" + receipt + "00001";
										System.out.println(sVNYear);
										System.out.println(sVNLocn);
										System.out.println(sVNstartingNo);	
									}
									
									List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_SING_MALAYSIA,
											new Object[] {sVNstartingNo, sVNLocn, sVNYear });
									for (Map row : rows) {
										voucherNo = (String) row.get("VOUCHER_NO");
									}
								 }

			 else {

					receiptDate = receiptDateyear.substring(2);
					sVNYear = "GCR" + receiptDate + "%";
					sVNLocn = "GCR";
					sVNstartingNo = "GCR" + receiptDate + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return voucherNo;
	}*/
	private String getVoucherNo(String pmtType, String locCode , String receiptDate) {

		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String appendstring = null,sINstartingNo="";

if (pmtType.equals("B")) {

 if (!locCode.equalsIgnoreCase("DU")) {
					
					if ("SI".equals(locCode.toUpperCase())) {
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "MSIBR" + receipt + "%";
						sVNLocn = "MSIBR";
						sVNstartingNo =  "MSIBR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);
						
					} else if ("MA".equals(locCode.toUpperCase())){
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "MMABR" + receipt + "%";
						sVNLocn = "MMABR";
						sVNstartingNo =  "MMABR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);	
					}
					else if ("CH".equals(locCode.toUpperCase())){
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "MCHBR" + receipt + "%";
						sVNLocn = "MCHBR";
						sVNstartingNo =  "MCHBR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);	
					}
					
					//SIBP16
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_SING_MALAYSIA,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				 }
				
else {
						String receipt = receiptDateyear.substring(2);
						sVNYear =  "MBR" + receipt + "%";
						sVNLocn = "MBR";
						sVNstartingNo =  "MBR" + receipt + "00001";
						System.out.println(sVNYear);
						System.out.println(sVNLocn);
						System.out.println(sVNstartingNo);
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
				
				
			}
			else if (pmtType.equals("C")) {
				

				 if (!locCode.equalsIgnoreCase("DU")) {
									
									if ("SI".equals(locCode.toUpperCase())) {
										String receipt = receiptDateyear.substring(2);
										sVNYear =  "MSICR" + receipt + "%";
										sVNLocn = "MSICR";
										sVNstartingNo =  "MSICR" + receipt + "00001";
										System.out.println(sVNYear);
										System.out.println(sVNLocn);
										System.out.println(sVNstartingNo);
										
									} else if ("MA".equals(locCode.toUpperCase())){
										String receipt = receiptDateyear.substring(2);
										sVNYear =  "MMACR" + receipt + "%";
										sVNLocn = "MMACR";
										sVNstartingNo =  "MMACR" + receipt + "00001";
										System.out.println(sVNYear);
										System.out.println(sVNLocn);
										System.out.println(sVNstartingNo);	
									}
									
									else if ("CH".equals(locCode.toUpperCase())){
										String receipt = receiptDateyear.substring(2);
										sVNYear =  "MCHCR" + receipt + "%";
										sVNLocn = "MCHCR";
										sVNstartingNo =  "MCHCR" + receipt + "00001";
										System.out.println(sVNYear);
										System.out.println(sVNLocn);
										System.out.println(sVNstartingNo);	
									}
									
									List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_SING_MALAYSIA,
											new Object[] {sVNstartingNo, sVNLocn, sVNYear });
									for (Map row : rows) {
										voucherNo = (String) row.get("VOUCHER_NO");
									}
								 }

			 else {

					receiptDate = receiptDateyear.substring(2);
					sVNYear = "MCR" + receiptDate + "%";
					sVNLocn = "MCR";
					sVNstartingNo = "MCR" + receiptDate + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return voucherNo;
	}
	
	public String getVoucherNo_OLD(String pmtType, String locCode) throws CustomException {
		String append = null;
		String query = null, generateVoucherNo_latest = null;
		int len;
		String voucherNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		try {

			if (!"DU".equals(locCode)) {
				if (pmtType.equals("B")) {
					append = locCode + "BR" + Math.abs(Integer.parseInt(sCurrentYear.substring(2, 4)));
					len = append.length() + 1;
					query = "select '" + append + "' ";
				} else {
					append = locCode + "CR" + Math.abs(Integer.parseInt(sCurrentYear.substring(2, 4)));
					len = append.length() + 1;
					query = "select '" + append + "' ";
				}
				generateVoucherNo_latest = " || nvl(lpad(to_char(max(to_number(substr(VOUCHER_NO," + len + ")))+1), "
						+ "decode(length(to_char(max(to_number(substr(VOUCHER_NO," + len + ")))+1)),"
						+ "1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number(substr(VOUCHER_NO," + len + ")))+1"
						+ "))),'0'),'0001')from CASHBANK_RECEIPT_HDR where VOUCHER_NO like";

				query = query + generateVoucherNo_latest + "'" + append + "%' AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

			} else {

				if (pmtType.equals("B")) {
					append = "BR" + Math.abs(Integer.parseInt(sCurrentYear.substring(2, 4)));
					len = append.length() + 1;
					query = "select '" + append + "' ";
				} else {
					append = "CR" + Math.abs(Integer.parseInt(sCurrentYear.substring(2, 4)));
					len = append.length() + 1;
					query = "select '" + append + "' ";
				}
				generateVoucherNo_latest = "|| nvl(lpad(to_char(max(to_number(substr(" + "VOUCHER_NO," + len
						+ ")))+1), decode(length(to_char(max(to_number(" + "substr(VOUCHER_NO," + len + ")))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char"
						+ "(max(to_number(substr(VOUCHER_NO," + len + ")))+1))),'0'),'00001') "
						+ "from CASHBANK_RECEIPT_HDR	where VOUCHER_NO like ";

				query = query + generateVoucherNo_latest + "'" + append + "%' AND VOUCHER_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";
			}
			voucherNo = jdbcTemplate.queryForObject(query, String.class).toString();

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}

	public String getlocationName(String compCode) throws CustomException {
		String locnName = "";
		try {
			List<Map<String, Object>> locationRows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.sGetLocation, new Object[] { compCode });
			for (Map row : locationRows) {
				locnName = (String) row.get("location");
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Currency List", e);
			throw new CustomException("Error in Get Currency List");
		}
		return locnName;
	}

	/* Java-side Cash/Bank scope filter for the receipt lists (they come from DB functions).
	 * paymentType 'C'/'B' keeps only rows with that RECEIPT_TYPE (bean.paymentMode); empty = combined. */
	private List<CashBankReceiptListBean> filterReceiptType(List<CashBankReceiptListBean> list, String paymentType) {
		if (list == null || paymentType == null || paymentType.trim().isEmpty()) return list;
		if (!"C".equalsIgnoreCase(paymentType) && !"B".equalsIgnoreCase(paymentType)) return list;
		List<CashBankReceiptListBean> filtered = new ArrayList<>();
		for (CashBankReceiptListBean b : list) {
			if (paymentType.equalsIgnoreCase(b.getPaymentMode())) filtered.add(b);
		}
		return filtered;
	}

	/* Populate reversedBy (the reversal voucher that reversed each row) from a single small
	 * lookup of reversed vouchers - avoids depending on the list DB-functions' column names. */
	private void populateReversedBy(List<CashBankReceiptListBean> list) {
		if (list == null || list.isEmpty()) return;
		try {
			java.util.Map<String,String> revMap = new java.util.HashMap<>();
			List<java.util.Map<String,Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_REVERSED_BY_MAP);
			for (java.util.Map<String,Object> row : rows) {
				if (row.get("voucher_no") != null && row.get("actual_voucher_no") != null)
					revMap.put(String.valueOf(row.get("voucher_no")), String.valueOf(row.get("actual_voucher_no")));
			}
			for (CashBankReceiptListBean b : list) {
				if (b.getVoucherNo() != null && revMap.containsKey(b.getVoucherNo()))
					b.setReversedBy(revMap.get(b.getVoucherNo()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId, String paymentType) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_HDR_LIST, new Object[] {userId},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			lCBRcptHdrList = filterReceiptType(lCBRcptHdrList, paymentType);
			populateReversedBy(lCBRcptHdrList);

			try {
				CashBankReceiptListBean beanLog = new CashBankReceiptListBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId, String paymentType) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_ALL_LIST, new Object[] {userId},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			lCBRcptHdrList = filterReceiptType(lCBRcptHdrList, paymentType);
			populateReversedBy(lCBRcptHdrList);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String receiptCode, String paymentType) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_SEARCH_LIST, new Object[] {userId,receiptCode},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			lCBRcptHdrList = filterReceiptType(lCBRcptHdrList, paymentType);
			populateReversedBy(lCBRcptHdrList);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}


	@Override                            
	public List<CashBankReceiptListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId, String paymentType) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_HDR_LIST_DRAFT, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			lCBRcptHdrList = filterReceiptType(lCBRcptHdrList, paymentType);
			populateReversedBy(lCBRcptHdrList);

			for(CashBankReceiptListBean objCashBankReceiptListBean : lCBRcptHdrList) {
				if(objCashBankReceiptListBean.getFilecount() > 0) {
				List<CashBankReceiptListBean> fileList = jdbcTemplate.query(CashBankReceiptQueryUtil.getFileList, new Object[] {objCashBankReceiptListBean.getDraftNo()},
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
				objCashBankReceiptListBean.setFileList(fileList);
				}
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				--- MALAYSIA - TO VIEW ALL RECORDS FROM VENDOR AGENT MAPPING RECORDS VGLO0006- 23/04/2019 - GOPI SIR
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA_CURRENT_YEAR, new Object[] { formCode,userId},
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
	
			}
			else if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028")) {
			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_CURRENT_YEAR, new Object[] { formCode, userId,userId ,userId},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}else {
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_CURRENT_YEAR, new Object[] { formCode, userId },
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}
			
			try {
				CashBankReceiptListDetailBean beanLog = new CashBankReceiptListDetailBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0373","Cashbank_Receipt_Hdr","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getoverdueListList(int limit, int offset, String formCode, String userId) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				--- MALAYSIA - TO VIEW ALL RECORDS FROM VENDOR AGENT MAPPING RECORDS VGLO0006- 23/04/2019 - GOPI SIR
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_OVER_DUE_LIST_ONLY_MALAYSIA_CURRENT_YEAR, new Object[] { formCode,userId},
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
	
			}
			else if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028")) {
			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_OVER_DUE_ONLY_CURRENT_YEAR, new Object[] { formCode, userId,userId ,userId},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}else {
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_OVERDUE_LIST_CURRENT_YEAR, new Object[] { formCode, userId },
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptSearchAgencyList(int limit, int offset, String formCode, String userId,String invoiceNo) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				--- MALAYSIA - TO VIEW ALL RECORDS FROM VENDOR AGENT MAPPING RECORDS VGLO0006- 23/04/2019 - GOPI SIR
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA_SEARCH, new Object[] { formCode,userId,invoiceNo},
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
	
			}
			else if (userDetails.isAgent() || ((userDetails.getCompanyCode().equalsIgnoreCase("C0028")) && (!userDetails.getUserId().equalsIgnoreCase("E1144") && !userDetails.getUserId().equalsIgnoreCase("E699") && !userDetails.getUserId().equalsIgnoreCase("E1414") && !userDetails.getUserId().equalsIgnoreCase("E865") && !userDetails.getUserId().equalsIgnoreCase("E1441"))) ) {
			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_SEARCH, new Object[] { formCode, userId,userId ,userId,invoiceNo},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}else {
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_SERACH, new Object[] { formCode, userId,invoiceNo },
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	
	
	@Override
	public List<CashBankReceiptListBean> getSearchODFList(int limit, int offset, String formCode, String userId,String invoiceNo) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				--- MALAYSIA - TO VIEW ALL RECORDS FROM VENDOR AGENT MAPPING RECORDS VGLO0006- 23/04/2019 - GOPI SIR
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ODF_LIST_ONLY_MALAYSIA_SEARCH, new Object[] { formCode,userId,invoiceNo},
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
	
			}
			else if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028")) {
			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ODF_LIST_ONLY_SEARCH, new Object[] { formCode, userId,userId ,userId,invoiceNo},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}else {
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ODF_LIST_SERACH, new Object[] { formCode, userId,invoiceNo },
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptViewallAgencyList(int limit, int offset, String formCode, String userId) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				--- MALAYSIA - TO VIEW ALL RECORDS FROM VENDOR AGENT MAPPING RECORDS VGLO0006- 23/04/2019 - GOPI SIR
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA, new Object[] { formCode,userId},
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
	
			}
			else if (userDetails.isAgent() || ((userDetails.getCompanyCode().equalsIgnoreCase("C0028")) && (!userDetails.getUserId().equalsIgnoreCase("E1144") && !userDetails.getUserId().equalsIgnoreCase("E699") && !userDetails.getUserId().equalsIgnoreCase("E1414") && !userDetails.getUserId().equalsIgnoreCase("E865") && !userDetails.getUserId().equalsIgnoreCase("E1441") )) ) {
			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY, new Object[] { formCode, userId,userId ,userId},
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}else {
				lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST, new Object[] { formCode, userId },
						new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}

	@Override
	public boolean deleteCashBankReceiptData(String voucherNo) {
		boolean isDeleted = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_HDR_TEMP, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			deleteCBReceiptHeaderProcedureCall(objCashBankReceiptListBean);
			/*int i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_DTL, new Object[] { voucherNo });
			i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL, new Object[] { voucherNo });
			i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_HDR, new Object[] { voucherNo });*/
			
			
			
			int i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_DTL_TEMP, new Object[] { voucherNo });
			i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL_TEMP, new Object[] { voucherNo });
			i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_HDR_TEMP, new Object[] { voucherNo });
			if (i != 0)
				isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete Cash Bank Receipt list", e);
		}
		return isDeleted;
	}

	@Override
	public CashBankReceiptListBean getReceiptVoucherDetailforEdit(String draftNo) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_HDR, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			List<SelectivityBean> lCashBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankReceiptListBean.getPaymentMode()))
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			objCashBankReceiptListBean.setlCashBankAccountList(lCashBankAcctList);

			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getReceiptVoucherDetailList(draftNo);
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);
		} catch (Exception e) {
			e.printStackTrace();
	} 
		return objCashBankReceiptListBean;
	}
	
	
	@Override
	public CashBankReceiptListBean getODFDetailforEdit(String draftNo){ 
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_ODF_VOUCHER_HDR, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			List<SelectivityBean> lCashBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankReceiptListBean.getPaymentMode()))
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			objCashBankReceiptListBean.setlCashBankAccountList(lCashBankAcctList);

			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getODFDetailList(draftNo);
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objCashBankReceiptListBean;
	}


	public List<CashBankReceiptDetailBean> getReceiptVoucherDetailList(String sVoucherNo) throws CustomException {
		List<CashBankReceiptDetailBean> dtlDataList = new ArrayList<>();
		List<CBInvoiceAllocationBean> pendingList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_DTL, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
			int i = 0;
			for(CashBankReceiptDetailBean obj : dtlDataList){
				i++;
				pendingList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { sVoucherNo },
						new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
				obj.setCbInvoiceDtl(pendingList);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}
	
	public List<CashBankReceiptDetailBean> getODFDetailList(String sVoucherNo) throws CustomException {
		List<CashBankReceiptDetailBean> dtlDataList = new ArrayList<>();
		List<CBInvoiceAllocationBean> pendingList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ODF_VOUCHER_DTL, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
			int i = 0;
			for(CashBankReceiptDetailBean obj : dtlDataList){
				i++;
				pendingList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ODF_VIEW_INVOICE_DTL, new Object[] { sVoucherNo },
						new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
				obj.setCbInvoiceDtl(pendingList);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Detail list", e);
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}

	@Override
	public CashBankReceiptListBean getReceiptHdrforEdit(String draftNo) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_HDR_TEMP, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			List<SelectivityBean> lCashBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankReceiptListBean.getPaymentMode()))
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			objCashBankReceiptListBean.setlCashBankAccountList(lCashBankAcctList);
			objCashBankReceiptListBean.setFiles(fetchFileName(draftNo));
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getReceiptDraftDetailList(draftNo);
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objCashBankReceiptListBean;
	}


//	public List<CashBankReceiptDetailBean> getReceiptDraftDetailList(String sVoucherNo) throws CustomException {
//		List<CashBankReceiptDetailBean> dtlDataList = new ArrayList<>();
//		List<CBInvoiceAllocationBean> pendingList = new ArrayList<>();
//		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			dtlDataList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_DTL_TEMP, new Object[] { sVoucherNo },
//					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
//			int i = 0;
//			for(CashBankReceiptDetailBean obj : dtlDataList){
//				i++;
//				pendingList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL_TEMP, new Object[] { sVoucherNo },
//						new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
//				obj.setCbInvoiceDtl(pendingList);
//			}
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in Get Detail list", e);
//			throw new CustomException("Error in Get Detail list");
//		}
//		return dtlDataList;
//	}
	
	public List<CashBankReceiptDetailBean> getReceiptDraftDetailList(String sVoucherNo) throws CustomException {
		List<CashBankReceiptDetailBean> dtlDataList = new ArrayList<>();
		List<CBInvoiceAllocationBean> pendingList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_DTL_TEMP_NEW, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
			int i = 0;
			for(CashBankReceiptDetailBean obj : dtlDataList){
				i++;
				pendingList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL_TEMP_NEW, new Object[] { sVoucherNo,obj.getSubAccountCode(),obj.getCurrency(),obj.getAcctName() },
						new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
				obj.setCbInvoiceDtl(pendingList);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Detail list", e);
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}
	
	
	@Override
	public boolean updateCashBankReceiptData(CashBankReceiptListBean objCashBankReceiptListBean) {
		alignHeaderTc(objCashBankReceiptListBean);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		try {

			jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_CBRECEIPT_HDR_TEMP,
					new Object[] { objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
							objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
							objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(),
							objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
							objCashBankReceiptListBean.getNarration(), objCashBankReceiptListBean.getCompanyCode(),
							objCashBankReceiptListBean.getReceivedFrom(), userDetails.getUserId(),objCashBankReceiptListBean.getLocalAmount(),objCashBankReceiptListBean.getBankMode(), objCashBankReceiptListBean.getDraftNo()

			});
			int iCBRDtl = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_DTL_TEMP,
					new Object[] { objCashBankReceiptListBean.getDraftNo() });
			jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_PENDING,
					new Object[] { objCashBankReceiptListBean.getDraftNo() });

			if (iCBRDtl > 0) {
				//success = deleteCBReceiptHeaderProcedureCall(objCashBankReceiptListBean);
				//success = saveCashBankReceiptDebitHeaderProcedureCall(objCashBankReceiptListBean);
				success = saveCashBankReceiptDetaildraft(objCashBankReceiptListBean,userDetails.getUserId());
			}

			success = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Unable to Save!", e);
		}
		return success;
	}

	private boolean deleteCBReceiptHeaderProcedureCall(CashBankReceiptListBean objCashBankReceiptListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankReceiptListBean.getAccountName());
			objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankReceiptListBean.getAccountName().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(objCashBankReceiptListBean.getVoucherNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankReceiptListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objCashBankReceiptListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCashBankReceiptListBean.getBcAmountHdr());
			objGeneralLedgerProcedureBean.setTcAmount(objCashBankReceiptListBean.getTcAmountHdr());
			objGeneralLedgerProcedureBean.setLedgerDate(objCashBankReceiptListBean.getCbReceiptDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCashBankReceiptListBean.getCompanyCode());

			isSuccess = GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);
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
	public CashBankReceiptResultBean getCompanyListWithUser(String userId, String companyCode) {
		List<CashBankReceiptListBean> lCBRcptHdrList = new ArrayList<>();
		CashBankReceiptResultBean resultBean = new CashBankReceiptResultBean();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_COMPANY_LIST_WITH_USER, new Object[] { userId },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			resultBean.setlCashbankReceiptListBean(lCBRcptHdrList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return resultBean;
	}

	@Override
	public List<SelectivityBean> getIACustomerList() {
		List<SelectivityBean> lIACustomerList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lIACustomerList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CUSTOMER_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIACustomerList;
	}

	@Override
	public List<SelectivityBean> getIAReceiptList(String sCustomerCode,String scompanyCode) {
		List<SelectivityBean> lIAReceiptList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if (sCustomerCode.isEmpty() || sCustomerCode == null)
				lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY,new Object[] { scompanyCode },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY, new Object[] { sCustomerCode ,scompanyCode },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lIAReceiptList;
	}

	@Override
	public List<SelectivityBean> getIAReceiptListWithCompany(String sCustomerCode, String scompanyCode) {
		List<SelectivityBean> lIAReceiptList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(userDetails.isAgent()){
				if (sCustomerCode.isEmpty() || sCustomerCode == null)
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY_AGENT,new Object[] { scompanyCode ,userDetails.getUserId()},
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_AGENT, new Object[] { sCustomerCode ,scompanyCode,userDetails.getUserId() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}else{
				if (sCustomerCode.isEmpty() || sCustomerCode == null)
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY,new Object[] { scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY, new Object[] { sCustomerCode ,scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIAReceiptList;
	}
	

	@Override
	public List<SelectivityBean> getPIAReceiptListWithCompany(String sCustomerCode, String scompanyCode) {
		List<SelectivityBean> lIAReceiptList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(userDetails.isAgent()){
				if (sCustomerCode.isEmpty() || sCustomerCode == null)
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY_AGENT,new Object[] { scompanyCode ,userDetails.getUserId()},
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_AGENT, new Object[] { sCustomerCode ,scompanyCode,userDetails.getUserId() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}else{
				if (sCustomerCode.isEmpty() || sCustomerCode == null)
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY,new Object[] { scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_PROFORMA, new Object[] { sCustomerCode ,scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIAReceiptList;
	}
	
	
	@Override
	public CBInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode,String sCustomerCode,String sCompanyCode) {
		double dAdvanceAmount = 0.0,dAdvanceAmountTC=0.0;
		String sCurrencyCode="",accountCode = "";
		CBInvoiceAllocationBean objCBInvoiceAllocationBean = new CBInvoiceAllocationBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_TEMP_ADV_AMOUNT_PROFORMA, new Object[] { sReceiptCode,sCustomerCode,sCompanyCode });
			for (Map<String, Object> row : rows) {
				BigDecimal bd = (BigDecimal) row.get("AMOUNT");
				dAdvanceAmount = bd.doubleValue();
				BigDecimal bd1 = (BigDecimal) row.get("TC_AMOUNT");
				dAdvanceAmountTC = bd1.doubleValue();
				sCurrencyCode =  (String)row.get("CURRENCY");
				accountCode = (String)row.get("accountCode");
			}

			objCBInvoiceAllocationBean.setBalanceAmount(dAdvanceAmount);
			objCBInvoiceAllocationBean.setBalanceAmountTC(dAdvanceAmountTC);
			objCBInvoiceAllocationBean.setCurrencyCode(sCurrencyCode);
			objCBInvoiceAllocationBean.setAccountCode(accountCode);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Advance Amount", e);
		}
		return objCBInvoiceAllocationBean;
	}
	
	@Override
	public CBInvoiceAllocationBean getAdvanceAmount(String sReceiptCode,String sCustomerCode,String sCompanyCode) {
		double dAdvanceAmount = 0.0,dAdvanceAmountTC=0.0;
		String sCurrencyCode="",accountCode = "";
		CBInvoiceAllocationBean objCBInvoiceAllocationBean = new CBInvoiceAllocationBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_TEMP_ADV_AMOUNT, new Object[] { sReceiptCode,sCustomerCode,sCompanyCode });
			for (Map<String, Object> row : rows) {
				BigDecimal bd = (BigDecimal) row.get("AMOUNT");
				dAdvanceAmount = bd.doubleValue();
				BigDecimal bd1 = (BigDecimal) row.get("TC_AMOUNT");
				dAdvanceAmountTC = bd1.doubleValue();
				sCurrencyCode =  (String)row.get("CURRENCY");
				accountCode = (String)row.get("accountCode");
			}

			objCBInvoiceAllocationBean.setBalanceAmount(dAdvanceAmount);
			objCBInvoiceAllocationBean.setBalanceAmountTC(dAdvanceAmountTC);
			objCBInvoiceAllocationBean.setCurrencyCode(sCurrencyCode);
			objCBInvoiceAllocationBean.setAccountCode(accountCode);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Advance Amount", e);
		}
		return objCBInvoiceAllocationBean;
	}

	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoices(String sCustomerCode,String sCompanyCode) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		try {
			/*UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String sCompanyCode = userDetails.getCompanyCode();*/
             String sVoucherDt="";
			jdbcTemplate = new JdbcTemplate(dataSource);
			if (!sCustomerCode.isEmpty() || sCustomerCode != null){
				//if(sCompanyCode.equalsIgnoreCase("C0001")){
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA,
							new Object[] { sCompanyCode,sCustomerCode,sVoucherDt},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			//	}
			/*	else{
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA_OTHER_THAN_DUBAI,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
				}*/
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPendingInvoiceList;
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoices1(String sCustomerCode) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String sCompanyCode = userDetails.getCompanyCode();
             String sVoucherDt="";
			jdbcTemplate = new JdbcTemplate(dataSource);
			if (!sCustomerCode.isEmpty() || sCustomerCode != null){
				if(sCompanyCode.equalsIgnoreCase("C0001")){
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA,
							new Object[] { sCompanyCode,sCustomerCode,sVoucherDt},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
				}
				else{
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA_OTHER_THAN_DUBAI,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPendingInvoiceList;
	}

	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String sCompanyCode,String voucherdt) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		String query="";
		try {

		        	if(!sCustomerCode.isEmpty() || sCustomerCode != null)
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA,
							new Object[] { sCompanyCode,sCustomerCode,voucherdt},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompany_Setoff(String sCustomerCode, String sCompanyCode,String voucherdt) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		String query="";
		try {

		        	if(!sCustomerCode.isEmpty() || sCustomerCode != null)
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_FOR_SETOFF,
							new Object[] { sCompanyCode,sCustomerCode,voucherdt,sCompanyCode,sCustomerCode,voucherdt},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompanyDis(String sCustomerCode, String sCompanyCode,String voucherdt) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		String query="";
		try {

		        	if(!sCustomerCode.isEmpty() || sCustomerCode != null)
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA_DIS,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompanyFre(String sCustomerCode, String sCompanyCode,String voucherdt) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		String query="";
		try {

		        	if(!sCustomerCode.isEmpty() || sCustomerCode != null)
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA_FRE,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}
	

	@Override
	public List<CBInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String sCompanyCode) {
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		String query="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

		if(userDetails.isAgent()){
			String[] userPort = userDetails.getUserPortList();
			String portList = "";
			String portList1 = "";
			for (int i = 0; i < userPort.length; i++) {
				portList += "'" + userPort[i] + "',";
			}
			if (portList != "") {
				portList += "''";
			}
			System.out.println("Port List==>" + portList);

			
			
			for (int i = 0; i < userPort.length; i++) {
				portList1 += "'" + userPort[i] + ",";
			}
			if (portList1 != "") {
				portList1 += "";
			}
			System.out.println("Port List1==>" + portList1);
			String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);
            String queryPendingList =" select * from vw_pending_proforma_inv_receipts_agent('"+ sCompanyCode +"','"+ sCustomerCode +"') where (pol in ("+portList+") or pod in ("+portList+"))";
			System.out.println("Port Company==>" + portCompany);
			lPendingInvoiceList = jdbcTemplate.query(queryPendingList,
					new Object[] {},
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			
			System.out.println("QUERY select * from vw_pending_proforma_inv_receipts_agent('"+ sCompanyCode +"','"+ sCustomerCode +"') where (pol in ("+portList+") or pod in ("+portList+"))");
		}else{
					lPendingInvoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_PENDING_PROFORMA_INVOICE_LIST,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
		}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}

	@Override
	@Transactional
	public CashBankReceiptResultBean allocateInvoice(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		boolean isSuccess = false;
		String contraNo = getContraNo();
		String payer = "";
		String receipt = "";
		Integer count = 0;
		int iJvHdr=0;
		String allocateDate = objCashBankReceiptResultBean.getAllocateDate();
		String invcompanycode=objCashBankReceiptResultBean.getInvcompanyCode();

		
		try {
			
			int slno=1;
			System.out.println("Allocated Receipt"+objCashBankReceiptResultBean.getsReceiptCode());
			String sInvoiceNo="";
			boolean noJv = true;
			String sCurrencynew="";
			double dExchangeRatenew=0.0;
			String sRefNonew="";
			String narration ="";
			double tcAmountnew=0.0;
			double bcAmountnew=0.0;
			double ExchangeLossBC1=0.0;
			double ExchangeLossTC1=0.0;
			String sCurrency1="";
			double dExchangeRate1=0.0;
			 String sRefNo1="";
			 double paidtcamount=0.0;
			 double paidbcamount=0.0;
			String jvno =""; 
			String sCurrency="";
		    double dExchangeRate=0.0;
		  String sRefNo="";
		  String jvnarration="";
			
			String companyCodeHdr = jdbcTemplate.queryForObject("SELECT distinct company FROM CASHBANK_RECEIPT_DTL where voucher_no=? and acct_head in ('20040001','20020002','20020006')"
					, new Object[] { objCashBankReceiptResultBean.getsReceiptCode() }, String.class);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			System.out.println("Alloted User===> "+createdBy);
			
			    String queryforjvref="";
			    List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();

		
			// create JV 
		
						String journalNumber = generateJournalVoucherNumber1(companyCodeHdr,allocateDate);
					//	String journalNumber = generateJournalVoucherNumber(companyCodeHdr);

			              System.out.println("System Generated JV - Allocation Sysout ==>"+journalNumber);

						String sRefNoNew = getRefernceNoEx(companyCodeHdr, journalNumber);

						 DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
						 Date dateobj = new Date();
						 String journalDate = df.format(dateobj);
						 
						  iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
									new Object[] { journalNumber,allocateDate, "System Generated JV for Advance Allocation-"+objCashBankReceiptResultBean.getsReceiptCode(), userDetails.getUserId(),
											companyCodeHdr});
						
						 System.out.println("Allocated Amount==> "+objCashBankReceiptResultBean.getAllocationAmount());
						 System.out.println("Balance Amount==> "+objCashBankReceiptResultBean.getBalanceAmount());
				            queryforjvref="select jvref from CB_RECEIPT_INVOICE_DTL where RECEIPT_VOUCHER_NO ='"+objCashBankReceiptResultBean.getsReceiptCode()+"'";

	jvno=journalNumber;


						 
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST_ADV_ALLOCATION1,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),objCashBankReceiptResultBean.getAccountCode(),createdBy,allocateDate,jvno });
				
				receipt = objCashBankReceiptResultBean.getsReceiptCode();
				payer = objCBInvoiceAllocationBean.getCustomerCode();

//				tcAmt += objCBInvoiceAllocationBean.getPaidTCAmount();
				UserLog userLog = userlogDao.userLogForInsert(objCBInvoiceAllocationBean, objCashBankReceiptResultBean.getsReceiptCode(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCBInvoiceAllocationBean, userLog, null);	

				if(sInvoiceNo.isEmpty())
				  sInvoiceNo = objCBInvoiceAllocationBean.getInvoiceNo();
				else
				  sInvoiceNo = sInvoiceNo+"," +	objCBInvoiceAllocationBean.getInvoiceNo();
				
				 System.out.println("Allocated Invoice--> "+ sInvoiceNo+"  Allocated Receipts ---> "+ objCashBankReceiptResultBean.getsReceiptCode());
	            
			
			 
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_SUB_ACCOUNT_CURRENCY_EXRATE, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),
					objCashBankReceiptResultBean.getCustomerCode(),objCashBankReceiptResultBean.getCompanyCode() });
			for (Map<String, Object> row : RowData1) {
				sCurrency = (String) row.get("currency");
				dExchangeRate=((BigDecimal) row.get("exgRate")).doubleValue();
				sRefNo =(String) row.get("refNo");
				sCurrency1=sCurrency;
				dExchangeRate1=dExchangeRate;
				sRefNo1=sRefNo;
			
			}
			
            double dAllocatedAmountBC=objCashBankReceiptResultBean.getAllocationAmount()-objCashBankReceiptResultBean.getExchangeLoss();
			double dAllocatedAmountTC=dAllocatedAmountBC*dExchangeRate;
			
			double ExchangeLossBC=objCashBankReceiptResultBean.getExchangeLoss();
			double ExchangeLossTC=objCashBankReceiptResultBean.getExchangeLoss()*dExchangeRate;
			ExchangeLossBC1=ExchangeLossBC;
			// rounded once to the columns' 3 decimals, so the exchange and advance lines cannot differ by 0.001
			ExchangeLossTC1=Math.round(ExchangeLossTC * 1000) / 1000.0;

			// Debit Entry for Trade Debtors
				if ((companyCodeHdr.equals(invcompanycode))) {
						int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.TRADE_DEBTORS_AH,
								sCurrency, dExchangeRate, 0.0, objCBInvoiceAllocationBean.getPaidTCAmount(), "Allocation of Invoices / "+objCBInvoiceAllocationBean.getInvoiceNo(), 
								AccountsConstants.TRADE_DEBTORS_SG, 0,  objCBInvoiceAllocationBean.getPaidBCAmount(), slno,
								payer, companyCodeHdr, sRefNoNew });
						slno++;
				}else{
					int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.TRADE_DEBTORS_AH,
							sCurrency, dExchangeRate, 0.0, objCBInvoiceAllocationBean.getPaidTCAmount(), "Allocation of Invoices / "+objCBInvoiceAllocationBean.getInvoiceNo(), 
							AccountsConstants.TRADE_DEBTORS_SG, 0,  objCBInvoiceAllocationBean.getPaidBCAmount(), slno,
							payer, invcompanycode, sRefNoNew });
					slno++;
				}
						paidtcamount=objCBInvoiceAllocationBean.getPaidTCAmount();
						paidbcamount=objCBInvoiceAllocationBean.getPaidBCAmount();
						jvnarration="Allocation of Invoices / "+objCBInvoiceAllocationBean.getInvoiceNo();
			//if(objCashBankReceiptResultBean.getAccountCode() == "20020006"){
				count = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_CONTRA_ENTRY_CBR_,new Object[] {receipt},Integer.class);
				if(count == 0)
					jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CONTRA_ENTRY_CBR_ID_ADDED,
						new Object[] { contraNo,payer,receipt,userDetails.getUserId(),invcompanycode });
//			}	
				
				//String companyCode = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_CONTRA_COMPANY, new Object[] { contraNo }, String.class);
				//jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_COMPANY_CONTRA, new Object[] { companyCode, contraNo });
				
			isSuccess = true;
			objCashBankReceiptResultBean.setSuccess(isSuccess);

			}

			// Exchange gain/loss belongs to the allocation, not to each invoice: one row per allocation
			if (ExchangeLossBC1 != 0.0) {
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST2, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), "", 0, ExchangeLossTC1,
						ExchangeLossBC1, payer, objCashBankReceiptResultBean.getAccountCode(), userDetails.getUserId(), allocateDate });

				// The two allocation screens total TC differently, so take it from the invoices to keep the JV balanced
				double invoiceTC = 0.0;
				for (CBInvoiceAllocationBean invoice : objCashBankReceiptResultBean.getlPendingInvoice()) {
					invoiceTC += invoice.getPaidTCAmount();
				}
				objCashBankReceiptResultBean.setAllocationTCAmt(invoiceTC + ExchangeLossTC1);
			}

			if(ExchangeLossBC1 < 0.0){
				// Credit Entry for TRADE CREDITORS
			int	iTemp1 = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.Exchange_GAIN_AH, sCurrency1,
						dExchangeRate1, -ExchangeLossTC1, 0.0,"Exchange Gain", AccountsConstants.Exchange_GAIN_SG, -ExchangeLossBC1, 0.0, slno,
						null, companyCodeHdr, sRefNoNew });
			slno++;
				}
				else if(ExchangeLossBC1 > 0.0){
					// Debit Entry for TRADE CREDITORS
					int iTemp2 = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.Exchange_LOSS_AH, sCurrency1,
							dExchangeRate1,-ExchangeLossTC1, 0.0, "Exchange Loss", AccountsConstants.Exchange_LOSS_SG, -ExchangeLossBC1, 0.0, slno,
							null, companyCodeHdr, sRefNoNew });
					slno++;
					}
				
				
			//Newly added ///
			 String subgroup="";
			  String accountcode="";
				
		List<Map<String, Object>> RowData17 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_SUB_ACCOUNT_CURRENCY_EXRATE_NEW, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),
			objCashBankReceiptResultBean.getCustomerCode(),objCashBankReceiptResultBean.getCompanyCode() });
	for (Map<String, Object> row : RowData17) {
		sCurrencynew = (String) row.get("currency");
		dExchangeRatenew=((BigDecimal) row.get("exgRate")).doubleValue();
		sRefNonew =(String) row.get("refNo");
		narration =(String) row.get("narration");
		tcAmountnew =((BigDecimal) row.get("tcAmount")).doubleValue();

		bcAmountnew =((BigDecimal) row.get("bcAmount")).doubleValue();
		subgroup = (String) row.get("subgroupcode");
		accountcode = (String) row.get("accountCode");

		
	
		

	}
	
	if(!accountcode.equals(AccountsConstants.TRADE_DEBTORS_AH)){
		int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber,accountcode, sCurrencynew,
				dExchangeRatenew, objCashBankReceiptResultBean.getAllocationTCAmt(), 0.0, narration, subgroup,  objCashBankReceiptResultBean.getAllocationAmount(), 0.0,slno,
				objCashBankReceiptResultBean.getCustomerCode(), companyCodeHdr, sRefNonew });
	}
	slno++;
	
	if (!(companyCodeHdr.equals(invcompanycode))) {
		JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
	
		
		String creditaccount="";
		String debitaccount="";
		String debitnarration="";
		String creditnarration="";
 
		List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { companyCodeHdr });
		for (Map row : rowsdata) {
			creditaccount=String.valueOf(row.get("account_head"));
			creditnarration=String.valueOf(row.get("intra_name"));
		}
		
		List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { invcompanycode });
		for (Map row : rowsdata1) {
			debitaccount=String.valueOf(row.get("account_head"));
			debitnarration=String.valueOf(row.get("intra_name"));
		}
		
		// credit entry
		objJournalVoucherCreditBean.setAccountCode(debitaccount);
		objJournalVoucherCreditBean.setCurrency(sCurrencynew);
		objJournalVoucherCreditBean.setExchangeRate(dExchangeRatenew);
		objJournalVoucherCreditBean.setTcDebitAmount(0.0);
		objJournalVoucherCreditBean.setNarration(narration);
		objJournalVoucherCreditBean.setTcCreditAmount(objCashBankReceiptResultBean.getAllocationTCAmt());
		
		objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
		objJournalVoucherCreditBean.setBcDebitAmount(0.0);
		objJournalVoucherCreditBean.setBcCreditAmount( objCashBankReceiptResultBean.getAllocationAmount());
		objJournalVoucherCreditBean.setCompanyCode(companyCodeHdr);
		lJournalVoucherList.add(objJournalVoucherCreditBean);

		// debit entry
		JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

		objJournalVoucherDebitBean.setAccountCode(creditaccount);
		objJournalVoucherDebitBean.setCurrency(sCurrency);
		objJournalVoucherDebitBean.setExchangeRate(dExchangeRate);
		objJournalVoucherDebitBean.setTcDebitAmount(paidtcamount);
		objJournalVoucherDebitBean.setNarration(jvnarration);
		objJournalVoucherDebitBean.setTcCreditAmount(0.0);
		
		objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
		objJournalVoucherDebitBean.setBcDebitAmount(paidbcamount);
		objJournalVoucherDebitBean.setBcCreditAmount(0.0);
		objJournalVoucherDebitBean.setCompanyCode(invcompanycode);
		lJournalVoucherList.add(objJournalVoucherDebitBean);
	}
	


	
	
	for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
		jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_ALLOCATION,
				new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
						objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(),
						objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
						objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
						objJournalVoucherBean.getBcCreditAmount(), slno, objJournalVoucherBean.getCompanyCode(),
					});

		slno++;
	}
	
		
		}catch (DataAccessException | CustomException e) {
				objCashBankReceiptResultBean.setSuccess(false);
				//isSuccess = false;
				String exce = e.getMessage().toString();
				String[] arrOfStr = exce.split("=", 2);
				String[] arrOfStr1 = arrOfStr[1].split("=", 2);
				objCashBankReceiptResultBean.setMessage(arrOfStr1[1]);
			
				e.printStackTrace();
				//LOGGER.error("Error in Reconcile List", e);
			}

			return objCashBankReceiptResultBean;
		}
	
	
	
	
	@Override
	public boolean allocateProformaInvoice(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		boolean isSuccess = false;
		String contraNo = getContraNo();
		String payer = "";
		String receipt = "";
		Integer count = 0;
		int iJvHdr=0;
		

		
		try {
			
			int slno=1;
			System.out.println("Allocated Receipt"+objCashBankReceiptResultBean.getsReceiptCode());
			String sInvoiceNo="";
		
			String jvno =""; 
			String companyCodeHdr = jdbcTemplate.queryForObject("SELECT distinct company FROM CASHBANK_RECEIPT_DTL where voucher_no=? and acct_head in ('20040001','20020002','20020006')"
					, new Object[] { objCashBankReceiptResultBean.getsReceiptCode() }, String.class);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			System.out.println("PROFORMA ::_--Alloted User===> "+createdBy);
			
		
			// create JV 
		

						 
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST_PROFOMA_ALLOCATION,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),objCashBankReceiptResultBean.getAccountCode(),createdBy,jvno });
				
				receipt = objCashBankReceiptResultBean.getsReceiptCode();
				payer = objCBInvoiceAllocationBean.getCustomerCode();

//				tcAmt += objCBInvoiceAllocationBean.getPaidTCAmount();
				UserLog userLog = userlogDao.userLogForInsert(objCBInvoiceAllocationBean, objCashBankReceiptResultBean.getsReceiptCode(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCBInvoiceAllocationBean, userLog, null);	

				if(sInvoiceNo.isEmpty())
				  sInvoiceNo = objCBInvoiceAllocationBean.getInvoiceNo();
				else
				  sInvoiceNo = sInvoiceNo+"," +	objCBInvoiceAllocationBean.getInvoiceNo();
				
				 System.out.println("Allocated PROFORMA Invoice--> "+ sInvoiceNo+"  Allocated PROFORMA Receipts ---> "+ objCashBankReceiptResultBean.getsReceiptCode());
	            String sCurrency="";
			    double dExchangeRate=0.0;
			  String sRefNo="";
			
			 
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_SUB_ACCOUNT_CURRENCY_EXRATE, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),
					objCashBankReceiptResultBean.getCustomerCode(),objCashBankReceiptResultBean.getCompanyCode() });
			for (Map<String, Object> row : RowData1) {
				sCurrency = (String) row.get("currency");
				dExchangeRate=((BigDecimal) row.get("exgRate")).doubleValue();
				sRefNo =(String) row.get("refNo");
			
			}
			
            double dAllocatedAmountBC=objCashBankReceiptResultBean.getAllocationAmount()-objCashBankReceiptResultBean.getExchangeLoss();
			double dAllocatedAmountTC=dAllocatedAmountBC*dExchangeRate;
			
			double ExchangeLossBC=objCashBankReceiptResultBean.getExchangeLoss();
			double ExchangeLossTC=objCashBankReceiptResultBean.getExchangeLoss()*dExchangeRate;
					
				if (objCashBankReceiptResultBean.getExchangeLoss() != 0.0) {
					String allotedinv = jdbcTemplate.queryForObject("select invoice from CB_RECEIPT_INVOICE_DTL_PROFORMA where receipt_voucher_no =?",
							new Object[] { objCashBankReceiptResultBean.getsReceiptCode() }, String.class);

					if (!allotedinv.isEmpty() || !allotedinv.equalsIgnoreCase("")) {
						jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST_PROFOMA_ALLOCATION_LIST, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), "", 0, ExchangeLossTC,
								ExchangeLossBC, payer, objCashBankReceiptResultBean.getAccountCode(), userDetails.getUserId() });
					}
				}
		
				
			isSuccess = true;
		
			} 
		
		}catch (DataAccessException e) {
				isSuccess = false;
				//LOGGER.error("Error in Reconcile List", e);
			}

			return isSuccess;
		}	
	
	@Override
	public boolean checkPriorLoadSailingDate(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		boolean isSuccess = true;
		try {
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				boolean updatecount = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_PRIORLOADING_INVALLOCATE_CHECK, new Object[] { objCBInvoiceAllocationBean.getInvoiceNo() }, Boolean.class);
				if (updatecount == false) {
					isSuccess = updatecount;
					break;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
		}
		return isSuccess;
	}	
	
	public String getRefernceNoEx(String sCompanyCode, String journalNumber) {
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

			private boolean saveJournalVoucherDetail(String sJournalNo, String sSubAccountCode, double dAdvanceAmount, String sJournalDate, String sCompanyCode, String sCurrency,
					double dExchangeRate, String sJournalRefNo) {
				boolean flag = false;
				try {
					double TCAdvanceAmount = dAdvanceAmount * dExchangeRate;
					// Credit Entry for ADVANCE TO SUPPLIER
					int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { sJournalNo, AccountsConstants.ADVANCE_TO_SUPPLIER_AH,
							sCurrency, dExchangeRate, 0.0, TCAdvanceAmount, AccountsConstants.ADVANCE_TO_SUPPLIER_NARRATION, AccountsConstants.LOAN_AND_ADVANCES_SG, 0, dAdvanceAmount, 1,
							sSubAccountCode, sCompanyCode, sJournalRefNo });

					// Debit Entry for TRADE CREDITORS
					iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { sJournalNo, AccountsConstants.TRADE_CREDITORS_AH, sCurrency,
							dExchangeRate, TCAdvanceAmount, 0.0, AccountsConstants.ADVANCE_TO_SUPPLIER_NARRATION, AccountsConstants.TRADE_CREDITORS_SG, dAdvanceAmount, 0.0, 2,
							sSubAccountCode, sCompanyCode, sJournalRefNo });

				} catch (DataAccessException e) {
					//LOGGER.error("Error in save the Journal Voucher Detail Records!", e);
				}
				return flag;
			}
			
			
			public String generateJournalNumber(String sCompanyCode) {

				String sLocnName="";
				List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
						new Object[] {sCompanyCode});
				for (Map row : locnNameRows) {
					sLocnName = (String) row.get("LOCATION");
				}
				sLocnName = sLocnName.substring(0, 2);
				
				String journalNo = "";
				String sJVYearWithLike = "", sJVYear = "";
				try {
					String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
					sCurrentYear = sCurrentYear.substring(2);

					if (!sLocnName.equalsIgnoreCase("DU")) {
						sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
						sJVYear = sLocnName+"MJV" + sCurrentYear;
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN,
								new Object[] { sJVYear,sJVYear, sJVYearWithLike });
						for (Map row : rows) {
							journalNo = (String) row.get("JOURNAL_NO");
						}
					} else {
						sJVYearWithLike = "GSIJV" + sCurrentYear + "%";
						sJVYear = "GSIJV" + sCurrentYear;
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO,
								new Object[] { sJVYear,sJVYear, sJVYearWithLike });
						for (Map row : rows) {
							journalNo = (String) row.get("JOURNAL_NO");
						}
					}

				} catch (DataAccessException e) {
				}
				return journalNo;
			}

	// create intra JV for advance amount
	public String createIntraJv(CashBankReceiptResultBean objCashBankReceiptResultBean,String sCurrency,double dExchangeRate){
		String journalNumber="";
		String journalRefNo ="";
		try{
			
			// get jvno and voucher_dt
			
			CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();

			objCashBankReceiptListBean = getReceiptVoucherDetailforEdit(objCashBankReceiptResultBean.getsReceiptCode());
			String sJvNO = objCashBankReceiptListBean.getJvNo();

			if (sJvNO != null && sJvNO != "") {
			journalNumber=sJvNO;
			// get journal ref no.
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_JOURNAL_REF_NO, new Object[] {sJvNO});
			for (Map<String, Object> row : RowData1) {
				journalRefNo = (String) row.get("ref_no");
			
			}
			}else{
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				journalNumber = generateJournalVoucherNumber(objCashBankReceiptResultBean.getCompanyCode());
				journalRefNo = getJournalRefernceNo(objCashBankReceiptResultBean.getCompanyCode(), journalNumber);
				jdbcTemplate
						.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
								new Object[] { journalNumber,objCashBankReceiptListBean.getCbReceiptDate(),
										AccountsConstants.SYSTEM_BALANCE_TRANSACION, userDetails.getUserId(), objCashBankReceiptResultBean.getInvcompanyCode(),
										journalRefNo });
				
			}
			
			// code ends
			
			String creditaccount="";
			String debitaccount="";
			String debitnarration="";
			String creditnarration="";
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, 
					new Object[] {objCashBankReceiptResultBean.getInvcompanyCode() });
			for (Map row : rowsdata) {
				debitaccount=String.valueOf(row.get("account_head"));
				debitnarration=String.valueOf(row.get("intra_name"));
			}
			
			List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] {objCashBankReceiptResultBean.getCompanyCode()});
			for (Map row : rowsdata1) {
				creditaccount=String.valueOf(row.get("account_head"));
				creditnarration=String.valueOf(row.get("intra_name"));
			}
			List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
			JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();
			
			objJournalVoucherDebitBean.setAccountCode(creditaccount);
			objJournalVoucherDebitBean.setCurrency(sCurrency);
			objJournalVoucherDebitBean.setExchangeRate(dExchangeRate);
			objJournalVoucherDebitBean.setTcDebitAmount(truncateDecimal(objCashBankReceiptResultBean.getAllocationAmount()*dExchangeRate, 2).doubleValue());
			objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+creditnarration);
			objJournalVoucherDebitBean.setTcCreditAmount(0.0);
			objJournalVoucherDebitBean.setDepartmentCode("");
			objJournalVoucherDebitBean.setVoyageCode("");
			objJournalVoucherDebitBean.setVesselCode("");
			objJournalVoucherDebitBean.setSectorCode("");
			objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
			objJournalVoucherDebitBean.setBcDebitAmount(objCashBankReceiptResultBean.getAllocationAmount());
			objJournalVoucherDebitBean.setBcCreditAmount(0.0);
			//objJournalVoucherDebitBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
			objJournalVoucherDebitBean.setEmployeeCode("");
			objJournalVoucherDebitBean.setPortCode("");
			objJournalVoucherDebitBean.setAgentCode("");
			objJournalVoucherDebitBean.setCountryCode("");
			objJournalVoucherDebitBean.setCustomerCode("");
			objJournalVoucherDebitBean.setSupplierCode("");
			objJournalVoucherDebitBean.setDesignationCode("");
			objJournalVoucherDebitBean.setCompanyCode(objCashBankReceiptResultBean.getInvcompanyCode());
			objJournalVoucherDebitBean.setCostCenter("");
			objJournalVoucherDebitBean.setQuantityGO("");
			objJournalVoucherDebitBean.setQuantityFO("");
			objJournalVoucherDebitBean.setPortSequence("");
			lJournalVoucherList.add(objJournalVoucherDebitBean);

			// debit entry
			JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();

			objJournalVoucherCreditBean.setAccountCode(debitaccount);
			objJournalVoucherCreditBean.setCurrency(sCurrency);
			objJournalVoucherCreditBean.setExchangeRate(dExchangeRate);
			objJournalVoucherCreditBean.setTcDebitAmount(0.0);
			objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
			objJournalVoucherCreditBean.setTcCreditAmount(truncateDecimal(objCashBankReceiptResultBean.getAllocationAmount()*dExchangeRate, 2).doubleValue());
			objJournalVoucherCreditBean.setDepartmentCode("");
			objJournalVoucherCreditBean.setVoyageCode("");
			objJournalVoucherCreditBean.setVesselCode("");
			objJournalVoucherCreditBean.setSectorCode("");
			objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
			objJournalVoucherCreditBean.setBcDebitAmount(0.0);
			objJournalVoucherCreditBean.setBcCreditAmount(objCashBankReceiptResultBean.getAllocationAmount());
			//objJournalVoucherCreditBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
			objJournalVoucherCreditBean.setEmployeeCode("");
			objJournalVoucherCreditBean.setPortCode("");
			objJournalVoucherCreditBean.setAgentCode("");
			objJournalVoucherCreditBean.setCountryCode("");
			objJournalVoucherCreditBean.setCustomerCode("");
			objJournalVoucherCreditBean.setSupplierCode("");
			objJournalVoucherCreditBean.setDesignationCode("");
			objJournalVoucherCreditBean.setCompanyCode(objCashBankReceiptResultBean.getCompanyCode());
			objJournalVoucherCreditBean.setCostCenter("");
			objJournalVoucherCreditBean.setQuantityGO("");
			objJournalVoucherCreditBean.setQuantityFO("");
			objJournalVoucherCreditBean.setPortSequence("");
			lJournalVoucherList.add(objJournalVoucherCreditBean);
			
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
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode(), objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit() });

				iJvDtlCount++;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return journalNumber;
	}
	

	
	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}
	
	
	
	@Override
	public String reverseReceipt(CashBankReceiptListBean voucherBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		boolean checkDate = false;
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_RECEIPT_STATUS, new Object[] { voucherBean.getVoucherNo() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("REVERSEBR");
			}

			
			String approvate=voucherBean.getCbReceiptDate();
			 //String [] invdate=invoicedate.split("/");
			 String invdate=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 String [] apprdt=approvate.split("/");
			// String indat=invdate[2];
			 String indat=invdate;
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "System will not allow to post future year of entry"+'\n'+approvate+". Please select current year's date to reverse.";
				 
			 }
			
			 checkDate = getloggedcompany(approvate);

				if (checkDate) {
					sMessage = "Account Closed for Year " + apprdt[2];
				}
			
			 if(sMessage.equalsIgnoreCase("")){
			if ("N".equalsIgnoreCase(sReceiptStatus)) {
				reverseReceiptRecord(voucherBean);
				
				sMessage = "Receipt reversed sucessfully";
			} else {
				sMessage = "Receipt is already reversed !..";
			}
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sMessage;
	}
	
	@Override
	public String reversevoucher(CashBankReceiptListBean voucherBean) {
		String sMessage = "";
		try {
		sMessage= jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.getreversevoucher,new Object[] {voucherBean.getNarration()},String.class);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return sMessage;
	}
	
	@Override
	public String reverseODF(CashBankReceiptListBean voucherBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_RECEIPT_STATUS1, new Object[] { voucherBean.getVoucherNo() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("REVERSEBR");
			}
			
			/*String invoicedate=jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.get_overdue_date,new Object[] {voucherBean.getVoucherNo()},String.class);
			 String approvate=voucherBean.getCbReceiptDate();
			 String [] invdate=invoicedate.split("/");
			 String [] apprdt=approvate.split("/");
			 String indat=invdate[2];
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "Overdue date is"+'\n'+invoicedate+". Please select" +'\n'+invdt+ " year date to reverse.";
				 
			 }*/
			 
			 String approvate=voucherBean.getCbReceiptDate();
			 //String [] invdate=invoicedate.split("/");
			 String invdate=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 String [] apprdt=approvate.split("/");
			// String indat=invdate[2];
			 String indat=invdate;
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "System will not allow to post future year of entry"+'\n'+approvate+". Please select current year's date to reverse.";
				 
			 }
			 
			 if(sMessage.equalsIgnoreCase("")){
			if ("N".equalsIgnoreCase(sReceiptStatus)) {
				reverseODFRecord(voucherBean);
				sMessage = "Receipt reversed sucessfully";
			} else {
				sMessage = "Receipt is already reversed !..";
			}
			 }
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reverse receipt List", e);
		}
		return sMessage;
	}

	private void reverseReceiptRecord(CashBankReceiptListBean voucherBean) {
		try {
			String recptNo ="";
			CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
			
			List<CashBankReceiptListBean> beanList = new ArrayList<>();

			objCashBankReceiptListBean = getReceiptVoucherDetailforEdit(voucherBean.getVoucherNo());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			if(voucherBean.getVoucherNo().contains("AR")){
				CashBankReceiptResultBean objCashBankReceiptResultBean = ReverseAgentReceiptHdr(objCashBankReceiptListBean, userId,
						objCashBankReceiptListBean.getCompanyCode(),voucherBean);
				String sJvNO = objCashBankReceiptListBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO,voucherBean);
					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_ACTUALNO_CASHBANK_HDR,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), voucherBean.getVoucherNo() });
				
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_CBRECEIPT_HDR_STATUS, new Object[] { voucherBean.getVoucherNo() });
				recptNo = objCashBankReceiptResultBean.getsReceiptCode();

			}else{
				CashBankReceiptResultBean objCashBankReceiptResultBean = ReverseCashBankReceiptHdr(objCashBankReceiptListBean, userId,
						objCashBankReceiptListBean.getCompanyCode(),voucherBean);
				String sJvNO = objCashBankReceiptListBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO, voucherBean);
					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_ACTUALNO_CASHBANK_HDR,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),voucherBean.getVoucherNo() });

				
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_CBRECEIPT_HDR_STATUS, new Object[] { voucherBean.getVoucherNo() });
				recptNo = objCashBankReceiptResultBean.getsReceiptCode();

			}
			
			
			beanList=jdbcTemplate.query(CashBankReceiptQueryUtil.JV_CASHBANK_RCPT_INV_DTL, new Object[] { voucherBean.getVoucherNo() },new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			objCashBankReceiptListBean.setCbinvallocjvBean(beanList);
			
			
			for(CashBankReceiptListBean bean:objCashBankReceiptListBean.getCbinvallocjvBean()){
				String CBrevserJV = ReverseJV(bean.getJvref(), voucherBean);
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] {CBrevserJV, bean.getJvref()});
			}
			
			jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL, new Object[] { voucherBean.getVoucherNo() });
			
			int proformaCount = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.countcheckproforma,new Object[]{ voucherBean.getVoucherNo() },Integer.class);
			if(proformaCount > 0){
				jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_PROFORMA, new Object[] { voucherBean.getVoucherNo() });
			}
			FileCopyThread(voucherBean.getVoucherNo(), recptNo);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void reverseODFRecord(CashBankReceiptListBean voucherBean) {
		try {
			jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_CBRECEIPT_HDR_STATUS, new Object[] { voucherBean.getVoucherNo() });
			CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();

			objCashBankReceiptListBean = getODFDetailforEdit(voucherBean.getVoucherNo());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			if(voucherBean.getVoucherNo().contains("ADN")){
				CashBankReceiptResultBean objCashBankReceiptResultBean = ReverseODFHdr(objCashBankReceiptListBean, userId,
						objCashBankReceiptListBean.getCompanyCode(),voucherBean);
				String sJvNO = objCashBankReceiptListBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO,voucherBean);
					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_OVERDUE_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_ACTUALNO_OVERDUE_HDR,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), voucherBean.getVoucherNo() });
			}else{
				CashBankReceiptResultBean objCashBankReceiptResultBean = ReverseODFHdr(objCashBankReceiptListBean, userId,
						objCashBankReceiptListBean.getCompanyCode(),voucherBean);
				String sJvNO = objCashBankReceiptListBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO, voucherBean);
					jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_JVNO_OVERDUE_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}
				jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_ACTUALNO_OVERDUE_HDR,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), voucherBean.getVoucherNo() });
			}
			
			jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL, new Object[] { voucherBean.getVoucherNo() });
		} catch (DataAccessException | CustomException e) {
			//LOGGER.error("Error in Get Currency List", e);
		}
	}

	private String ReverseJV(String sJvNO, CashBankReceiptListBean voucherBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { sJvNO },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			List<JournalVoucherBean> lDtlList = new ArrayList<>();

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { sJvNO },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			//journalNumber = generateJournalVoucherNumber(lDtlList.get(0).getCompanyCode());
			journalNumber = generateJournalVoucherNumber_New(lDtlList.get(0).getCompanyCode(),voucherBean.getCbReceiptDate());
			//String sJournalRefNo = getJournalRefernceNo(lDtlList.get(0).getCompanyCode(), journalNumber);
			String locationName = getlocationName(lDtlList.get(0).getCompanyCode());
			locationName = locationName.substring(0, 2);
			String sJournalRefNo = getVoucherNo(lDtlList.get(0).getCompanyCode(), locationName, voucherBean.getCbReceiptDate());

			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, voucherBean.getCbReceiptDate(),
					"REVERSE FOR " + sJvNO, userId, objJournalVoucher.getCompany(), sJournalRefNo,null });

			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), -objJournalVoucherBean.getTcDebitAmount(),
								-objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
								objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
								objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
								-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(),
								objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
								objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), sJournalRefNo,objJournalVoucherBean.getAssetCode(),null, -objJournalVoucherBean.getLocalDebitAmount(), -objJournalVoucherBean.getLocalCreditAmount()});

				iJvDtlCount++;
			}
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return journalNumber;
	}

	public CashBankReceiptResultBean ReverseCashBankReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode, CashBankReceiptListBean voucherBean)
			throws CustomException {
		boolean success = false;
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		try {
			String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
			locationName = locationName.substring(0, 2);
			String voucherNo = getVoucherNo(objCashBankReceiptListBean.getPaymentMode(), locationName ,voucherBean.getCbReceiptDate());
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			objCashBankReceiptListBean.setTcAmountHdr(-objCashBankReceiptListBean.getTcAmountHdr());
			objCashBankReceiptListBean.setBcAmountHdr(-objCashBankReceiptListBean.getBcAmountHdr());
			//Date date = new Date();
			//String sysdate= new SimpleDateFormat("dd-MM-yyyy").format(date);
			objCashBankReceiptListBean.setCbReceiptDate(voucherBean.getCbReceiptDate());
			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					"Reversal_For_"+voucherBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.isTradeflag(),-objCashBankReceiptListBean.getLocalAmount(),objCashBankReceiptListBean.getBankMode());

			success = saveCashBankReceiptReverseDebitHeaderProcedureCall(objCashBankReceiptListBean,voucherBean);

			success = saveCashBankReverseReceiptDetail(objCashBankReceiptListBean);
			objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
			if (success)
				objResultBean.setSuccess(true);
			else
				objResultBean.setSuccess(false);
		} catch (DataAccessException e) {
			//LOGGER.error("Unable to Save!", e);
		}
		return objResultBean;
	}

	public CashBankReceiptResultBean ReverseAgentReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode, CashBankReceiptListBean voucherBean)
			throws CustomException {
		boolean success = false;
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		try {
			String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
			locationName = locationName.substring(0, 2);
			String voucherNo = getAgencyVoucherNo_new(voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getCompanyCode());
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			objCashBankReceiptListBean.setTcAmountHdr(-objCashBankReceiptListBean.getTcAmountHdr());
			objCashBankReceiptListBean.setBcAmountHdr(-objCashBankReceiptListBean.getBcAmountHdr());
			//Date date = new Date();
			//String sysdate= new SimpleDateFormat("dd-MM-yyyy").format(date);
			objCashBankReceiptListBean.setCbReceiptDate(voucherBean.getCbReceiptDate());
			 if(objCashBankReceiptListBean.getVoucherNo().contains("SIAR")){
				 jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_AGENCY_CASHBANK_RECEIPT_HDR_SIAR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
							voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
							objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
							objCashBankReceiptListBean.getNarration()+"_Reversal", userId, objCashBankReceiptListBean.getChequeNO(),
							objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
							objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
							objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
							objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),true);
			 }else{
			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_AGENCY_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration()+"_Reversal", userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());
			 }
			 
			 if(objCashBankReceiptListBean.getVoucherNo().contains("SIAR")){
				 objCashBankReceiptListBean.setTradeflag(true);
			 }

			success = saveCashBankReceiptReverseDebitHeaderProcedureCall(objCashBankReceiptListBean, voucherBean);

			success = saveCashBankReverseReceiptDetail(objCashBankReceiptListBean);
			objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
			if (success)
				objResultBean.setSuccess(true);
			else
				objResultBean.setSuccess(false);
		} catch (DataAccessException | ParseException e) {
			//LOGGER.error("Unable to Save!", e);
		}
		return objResultBean;
	}
	
	
	
	public CashBankReceiptResultBean ReverseODFHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode, CashBankReceiptListBean voucherBean)
			throws CustomException {
		boolean success = false;
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		try {
			String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
			locationName = locationName.substring(0, 2);
			String voucherNo = getOverdueVoucherNo_new(voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getCompanyCode());
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			objCashBankReceiptListBean.setTcAmountHdr(-objCashBankReceiptListBean.getTcAmountHdr());
			objCashBankReceiptListBean.setBcAmountHdr(-objCashBankReceiptListBean.getBcAmountHdr());
			//Date date = new Date();
			//String sysdate= new SimpleDateFormat("dd-MM-yyyy").format(date);
			objCashBankReceiptListBean.setCbReceiptDate(voucherBean.getCbReceiptDate());
			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_OVER_DUE_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration()+"_Reversal", userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());

			success = saveCashBankReceiptReverseDebitHeaderProcedureCall(objCashBankReceiptListBean, voucherBean);

			success = saveodfDetail(objCashBankReceiptListBean);
			objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
			if (success)
				objResultBean.setSuccess(true);
			else
				objResultBean.setSuccess(false);
		} catch (DataAccessException | ParseException e) {
			//LOGGER.error("Unable to Save!", e);
		}
		return objResultBean;
	}
	
	
	private boolean saveCashBankReceiptReverseDebitHeaderProcedureCall(CashBankReceiptListBean objCashBankReceiptListBean, CashBankReceiptListBean voucherBean) {
		boolean isSuccess = false;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankReceiptListBean.getAccountName());
			objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankReceiptListBean.getAccountName().substring(0, 4));
			objGeneralLedgerProcedureBean.setTransactionNo(objCashBankReceiptListBean.getVoucherNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankReceiptListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objCashBankReceiptListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objCashBankReceiptListBean.getBcAmountHdr());
			objGeneralLedgerProcedureBean.setTcAmount(objCashBankReceiptListBean.getTcAmountHdr());
			objGeneralLedgerProcedureBean.setLedgerDate(voucherBean.getCbReceiptDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCashBankReceiptListBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCashBankReceiptListBean.getSubAccountCode());
			objGeneralLedgerProcedureBean.setNarration(objCashBankReceiptListBean.getNarration());
			objGeneralLedgerProcedureBean.setRefNo(objCashBankReceiptListBean.getRefNo());

			// The _CR function, as used on save, also writes local_amt_debit_aed. The bean still
			// holds the original voucher's AED amount, so it is negated like the TC and BC amounts.
			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_CR, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(),0,"INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),
					objCashBankReceiptListBean.isTradeflag(),-objCashBankReceiptListBean.getLocalAmount()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {			
				
		}

		return isSuccess;
	}
	
	private boolean saveCashBankReverseReceiptDetail(CashBankReceiptListBean objCashBankReceiptListBean) {
		boolean flagCBRcptDet = false;
		try {

			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRcptDetailBean = lcbRcptBankDetailList.get(i);

				jdbcTemplate
						.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT_DTL,
								new Object[] { objCashBankReceiptListBean.getVoucherNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean
										.getShortDetail(), objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(),
						objCBRcptDetailBean.getCurrency(), objCBRcptDetailBean.getExgRate(), -objCBRcptDetailBean.getTcamount(),
						-objCBRcptDetailBean.getBcamount(), objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(),
						objCBRcptDetailBean.getVoyageCode(), objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(),
						objCBRcptDetailBean.getSiNo(), objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(),
						objCBRcptDetailBean.getPortCode(), objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(),
						objCBRcptDetailBean.getCustomerCode(), objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(),
						objCBRcptDetailBean.getCompanyCode(), objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(),
						objCBRcptDetailBean.getQuantityFO(), objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.getJvNo(),-objCBRcptDetailBean.getLocalAmount()});

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}
	
	
	private boolean saveodfDetail(CashBankReceiptListBean objCashBankReceiptListBean) {
		boolean flagCBRcptDet = false;
		try {

			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRcptDetailBean = lcbRcptBankDetailList.get(i);

				jdbcTemplate
						.update(CashBankReceiptQueryUtil.SAVE_OVER_DUE_DTL,
								new Object[] { objCashBankReceiptListBean.getVoucherNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean
										.getShortDetail(), objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(),
						objCBRcptDetailBean.getCurrency(), objCBRcptDetailBean.getExgRate(), -objCBRcptDetailBean.getTcamount(),
						-objCBRcptDetailBean.getBcamount(), objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(),
						objCBRcptDetailBean.getVoyageCode(), objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(),
						objCBRcptDetailBean.getSiNo(), objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(),
						objCBRcptDetailBean.getPortCode(), objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(),
						objCBRcptDetailBean.getCustomerCode(), objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(),
						objCBRcptDetailBean.getCompanyCode(), objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(),
						objCBRcptDetailBean.getQuantityFO(), objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.getJvNo()});

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}

	@Override
	public CashBankReceiptListBean getAgencyReceiptVoucherDetailforView(String voucherNo) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_AGENT_RECEIPT_VIEW_HDR, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankReceiptDetailBean objCashBankReceiptDetailBean = new CashBankReceiptDetailBean();
				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());

				lDetailList.add(objCashBankReceiptDetailBean);
			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<CBInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (CashBankReceiptDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(dTotalBcAmount);
			objCashBankReceiptListBean.setTotalTcAmount(dTotalTcAmount);
			objCashBankReceiptListBean.setFiles(fetchFileName(voucherNo));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objCashBankReceiptListBean;
	}
	
	
	
	@Override
	public CashBankReceiptListBean getOverdueDetailforView(String voucherNo) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_OVER_DUE_VIEW_HDR, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_OVER_DUE_VIEW_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankReceiptDetailBean objCashBankReceiptDetailBean = new CashBankReceiptDetailBean();
				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());

				lDetailList.add(objCashBankReceiptDetailBean);
			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<CBInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (CashBankReceiptDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(dTotalBcAmount);
			objCashBankReceiptListBean.setTotalTcAmount(dTotalTcAmount);
			objCashBankReceiptListBean.setFiles(fetchFileName(voucherNo));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}

	@Override
	public CashBankReceiptListBean getReceiptVoucherforView(String voucherNo) throws DataAccessException {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0,TotalLocalAmount=0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_HDR,
					new Object[] { voucherNo }, new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankReceiptDetailBean objCashBankReceiptDetailBean = new CashBankReceiptDetailBean();
				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());
				lDetailList.add(objCashBankReceiptDetailBean);
			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<CBInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (CashBankReceiptDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
				TotalLocalAmount = TotalLocalAmount + objCashBankReceiptDetailBean.getLocalAmount();

			}

			lInvoiceDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);
			
			
			for (CBInvoiceAllocationBean obj : lInvoiceDtlList) {

			    String invNo = obj.getInvoiceNo(); 

			    List<PurchaseInvoiceListBean> inv_filesList = jdbcTemplate.query(
			        PurchaseInvoiceQueryUtil.getFileList,
			        new Object[] { invNo },
			        new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class)
			    );

			    obj.setInvoiceFilesList(inv_filesList);
			}

			objCashBankReceiptListBean.setTotalBcAmount(dTotalBcAmount);
			objCashBankReceiptListBean.setTotalTcAmount(dTotalTcAmount);
			objCashBankReceiptListBean.setTotallocalAmount(TotalLocalAmount);
			objCashBankReceiptListBean.setFiles(fetchFileName(voucherNo));;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}

	@Override
	public CashBankReceiptListBean getReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2,String voucherNo3) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		String sJvno = "";
		String datesin = "";
		String companysin="";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_HDR,
					new Object[] { voucherNo }, new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			objCashBankReceiptListBean.getCbReceiptDate();
			companysin = objCashBankReceiptListBean.getCompanyCode();
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			
			lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT1, new Object[] { voucherNo},new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
			/*	lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT, new Object[] { voucherNo ,voucherNo1, voucherNo2,voucherNo3  },
						new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
						*/
			
			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankReceiptDetailBean objCashBankReceiptDetailBean = new CashBankReceiptDetailBean();
				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());

				lDetailList.add(objCashBankReceiptDetailBean);
			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<CBInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (CashBankReceiptDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(Math.round(dTotalBcAmount * 100.0) / 100.0);
			objCashBankReceiptListBean.setTotalTcAmount(Math.round(dTotalTcAmount * 100.0) / 100.0);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}

	@Override
	public CashBankReceiptListBean getAgencyReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_AGENT_RECEIPT_VIEW_HDR, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT, new Object[] { voucherNo,voucherNo1,voucherNo2,voucherNo3 },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankReceiptDetailBean objCashBankReceiptDetailBean = new CashBankReceiptDetailBean();
				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());

				lDetailList.add(objCashBankReceiptDetailBean);
			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<CBInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (CashBankReceiptDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(dTotalBcAmount);
			objCashBankReceiptListBean.setTotalTcAmount(dTotalTcAmount);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}
	
	
	
	
	@Override
	public CashBankReceiptListBean getOverdueforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_OVER_DUE_VIEW_HDR, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_OVER_DUE_PRINT_DTL, new Object[] { voucherNo,voucherNo1,voucherNo2,voucherNo3 },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				CashBankReceiptDetailBean objCashBankReceiptDetailBean = new CashBankReceiptDetailBean();
				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());

				lDetailList.add(objCashBankReceiptDetailBean);
			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<CBInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (CashBankReceiptDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CBInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(roundTwoDecimals(dTotalBcAmount));
			objCashBankReceiptListBean.setTotalTcAmount(roundTwoDecimals(dTotalTcAmount));
			objCashBankReceiptListBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(dTotalTcAmount, "Amount"));
			objCashBankReceiptListBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(dTotalBcAmount, "Amount(" + objCashBankReceiptListBean.getCompanyCurrency() + ")"));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}
	
	private double roundTwoDecimals(double b) {
		DecimalFormat twoDForm = new DecimalFormat("#.##");
		return Double.valueOf(twoDForm.format(b));// TODO Auto-generated method
													// stub

	}

	@Override
	public List<ContraEntryBean> getContraEntryList() {
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_LIST,
					new BeanPropertyRowMapper<>(ContraEntryBean.class));

			try {
				ContraEntryBean beanLog = new ContraEntryBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0379","contra_entry","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lContraList;
	}
	
	
	@Override
	public List<ContraEntryBean> getContraEntrySearchList(String contraNo) {
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_SEARCH_LIST,new Object[]{contraNo},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lContraList;
	}
	
	
	@Override
	public List<ContraEntryBean> getContraEntryViewList() {
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_ALL_LIST,new Object[]{},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lContraList;
	}
	
	
	@Override
	public List<ContraEntryBean> getCnCode(String cncode) { 
		List<ContraEntryBean> lBean = new ArrayList<>();
		try {
			
			String where =" where contra_no ilike '%"+cncode+"%' and null_or_empty(contra_no)=false";
			String con =" order by contra_no";
			String query = (CashBankReceiptQueryUtil.GET_CONTRA+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				ContraEntryBean bean = new ContraEntryBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			//	bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	
	@Override
	public List<ContraEntryBean> getSetCode(String cncode) { 
		List<ContraEntryBean> lBean = new ArrayList<>();
		try {
			
			String where =" where SETOFF_NO ilike '%"+cncode+"%' and null_or_empty(SETOFF_NO)=false";
			String con =" order by SETOFF_NO";
			String query = (CashBankReceiptQueryUtil.GET_SET+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				ContraEntryBean bean = new ContraEntryBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			//	bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}

	@Override
	public List<SetOffBean> getsetOffList() {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lSetOffList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SET_OFF_LIST,
					new BeanPropertyRowMapper<>(SetOffBean.class));

			try {
				SetOffBean beanLog = new SetOffBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0398","setoff","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lSetOffList;
	}
	
	@Override
	public List<SetOffBean> getsetOffAllList() {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lSetOffList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SET_OFF_ALL_LIST,
					new BeanPropertyRowMapper<>(SetOffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lSetOffList;
	}
	
	
	@Override
	public List<SetOffBean> getsetOffSearchList(String setcode) {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lSetOffList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SET_OFF_SEARCH_LIST,new Object[]{setcode},
					new BeanPropertyRowMapper<>(SetOffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lSetOffList;
	}
	@Override
	public boolean setOff(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		boolean success = false;
		try {
			String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			localExRate = commonUtilityService.getLocalCurrencyExRate(currentDate);

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String contraNo = getContraNo();
			System.out.println("contraNo::"+contraNo);
			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CONTRA_ENTRY_ID_ADDED_NEW, new Object[] { contraNo, objCashBankReceiptResultBean.getPayerCode(),objCashBankReceiptResultBean.getPayerDisputedRevenue(),"",userDetails.getUserId(),objCashBankReceiptResultBean.getInvcompanyCode()});
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { contraNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId(),objCBInvoiceAllocationBean.getLocalAmount() });

			}
			
			String companyCode = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_CONTRA_COMPANY, new Object[] { contraNo }, String.class);
			jdbcTemplate.update(CashBankReceiptQueryUtil.UPDATE_COMPANY_CONTRA, new Object[] { companyCode, contraNo });
			
			//shakthi added - As per Sedu advise-Exg Gain/Loss added//
			
			
			int icountergain=0;
			int icounterloss=0;
			int icounter=0;
if(objCashBankReceiptResultBean.getPayerDisputedRevenue() !=0){
				
//		if(objCashBankReceiptResultBean.getPayerDisputedRevenue()>0){
			
			  if(objCashBankReceiptResultBean.getAccountCode().equalsIgnoreCase("70000002")){
			       // GAIN	-- +ve - Gain -> Cr , Td -> Dr
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {"70000002",contraNo,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,"7000",
								"USD",1.0,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),icountergain,userDetails.getCompanyCode(),null,contraNo,0.0,localExRate * objCashBankReceiptResultBean.getPayerDisputedRevenue()});
				
				
				icountergain++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_DEBTORS_AH,contraNo,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.TRADE_DEBTORS_SG,
								"USD",1.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,icountergain,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(), contraNo,localExRate * objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0});
			
			
		      }else if (objCashBankReceiptResultBean.getAccountCode().equalsIgnoreCase("80000001")){
                       //LOSS	-- Negative - Loss -> Dr , Td -> Cr
			
				icounterloss=0;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_DEBTORS_AH,contraNo,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,AccountsConstants.TRADE_DEBTORS_SG,
								"USD",1.0,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),icounterloss,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo,0.0,localExRate * objCashBankReceiptResultBean.getPayerDisputedRevenue()});
				icounterloss++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {"80000001",contraNo,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,0.0,"8000",
								"USD",1.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,icounterloss,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo,localExRate * objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0});
			
		       }else{
		    	   
		    	   // DISPUTED REVENUE
		    	   
		    	   jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {AccountsConstants.TRADE_DEBTORS_AH,contraNo,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,AccountsConstants.TRADE_DEBTORS_SG,
									"USD",1.0,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),icounter,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo,0.0,localExRate * objCashBankReceiptResultBean.getPayerDisputedRevenue()});
					
					
					icounter++;
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,contraNo,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
									"USD",1.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,icounter,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo,localExRate * objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0});
				}
//		}
			  
	}
	
			
			
			
			
			
			
			
			
			
			
		
			success = true;
		} catch (Exception e) {
			success = false;
			e.printStackTrace();
		}
		return success;
	}


	@Override
	@Transactional
	public boolean setOffSupplierPayerInvoices(SetOffBean objSetOffBean) {
		boolean success = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			double dPayerTotalAmount=0.0;
			double dSupplierTotalAmount=0.0;
			String setoffNo = getSetOffNoNew(objSetOffBean.getSetOffDate());
			//String setoffNo = getSetOffNo();


			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_SETOFF_ENTRY_ID_ADDED, new Object[] { setoffNo,objSetOffBean.getSetOffDate(), objSetOffBean.getPayerCode(),objSetOffBean.getSupplierCode(),objSetOffBean.getPayerDisputedRevenue(),objSetOffBean.getSupplierDisputedRevenue(),objSetOffBean.getAccountCode(),userDetails.getUserId()});

			// allocation done for payer invoices
			
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerInvoiceList()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { setoffNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId() });

				dPayerTotalAmount = dPayerTotalAmount + objCBInvoiceAllocationBean.getPaidBCAmount();
			}
			
			// create dummy payment order with set off no.
			

			try {
				for (PaymentInformationBean objPaymentInformationBean : objSetOffBean.getSupplierInvoiceList()) {
					//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(
							PaymentInformationQueryUtil.SAVE_PAYMENT_ORDER,
							new Object[] { setoffNo, objPaymentInformationBean.getInvoiceNo(), objPaymentInformationBean.getPartyInvoiceDate(),
									objPaymentInformationBean.getPayAmount(), userDetails.getUserId(), objPaymentInformationBean.getPayTCAmount(),
									objPaymentInformationBean.getCompanyCode(), objPaymentInformationBean.getCurrency(),
									objPaymentInformationBean.getExchangeRate() });
					dSupplierTotalAmount = dSupplierTotalAmount +objPaymentInformationBean.getPayAmount();
				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in get Order List", e);
			}
			
			// save entry to general ledger 
			
			//crediting the payer
			int icounter=0;
			
			//Supplier based currency and exrate to generate the Setoff entry in GL start//
			String vendorCurrency="", payerCurrency="";
		    double vendorExrate=0.0, payerExrate=0.0;
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.get_setoff_vendor_currency, new Object[] { objSetOffBean.getSupplierCode() });
			for (Map<String, Object> row1 : RowData1) {
				vendorCurrency = (String) row1.get("vendor_curr_code");
				vendorExrate=((BigDecimal) row1.get("vendor_exg_rate")).doubleValue();
			}
			
			List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.get_setoff_payer_currency, new Object[] { objSetOffBean.getPayerCode() });
			for (Map<String, Object> row2 : RowData2) {
				payerCurrency = (String) row2.get("payer_curr_code");
				payerExrate=((BigDecimal) row2.get("payer_exg_rate")).doubleValue();
			}
			
			//Supplier based currency and exrate to generate the Setoff entry in GL end//
			
			jdbcTemplate.update(
					CashBankReceiptQueryUtil.INSERT_GL,
					new Object[] {AccountsConstants.TRADE_DEBTORS_AH,setoffNo,0.0,dPayerTotalAmount,0.0,AccountsConstants.TRADE_DEBTORS_SG,
							payerCurrency,payerExrate,0.0,round( (dPayerTotalAmount * payerExrate),3),icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode(),dPayerTotalAmount, setoffNo});
			
			//debiting the supplier
			if(dSupplierTotalAmount != 0){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_CREDITORS_AH,setoffNo,dSupplierTotalAmount,0.0,0.0,AccountsConstants.TRADE_CREDITORS_SG,
								vendorCurrency,vendorExrate,round( (dSupplierTotalAmount * vendorExrate),3),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(), setoffNo});
			}
			
			if(objSetOffBean.getPayerDisputedRevenue() != 0){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,objSetOffBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								payerCurrency,payerExrate,round( (objSetOffBean.getPayerDisputedRevenue() * payerExrate),3),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode(), setoffNo});
			}
			
			if(objSetOffBean.getSupplierDisputedRevenue() != 0){
				icounter++;
				/*jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,0.0,objSetOffBean.getSupplierDisputedRevenue(),0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,0.0,objSetOffBean.getSupplierDisputedRevenue(),icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode()});*/
				
				if(objSetOffBean.getSupplierDisputedRevenue() < 0){
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getAccountCode(),setoffNo,0.0,-(objSetOffBean.getSupplierDisputedRevenue()),0.0,objSetOffBean.getAccountCode(),
									vendorCurrency,vendorExrate,0.0,-(round((objSetOffBean.getSupplierDisputedRevenue() * vendorExrate),3) ),icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(), setoffNo});
				}else{
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getAccountCode(),setoffNo,(objSetOffBean.getSupplierDisputedRevenue()),0.0,0.0,objSetOffBean.getAccountCode(),
									vendorCurrency,vendorExrate,round((objSetOffBean.getSupplierDisputedRevenue() * vendorExrate),3),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(), setoffNo});
				}
				
				
				
			}
			
			// save details to cb_payment invoice details
		
			int i = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV_DTL_CURRENTDT, new Object[] { setoffNo, setoffNo,setoffNo });
			if (i > 0)
				success = true;
			else
				success = false;
			
			success = true;
			
			
			
		} catch (Exception e) {
			success = false;
			//LOGGER.error("Error in Create Setoff payer Supplier Invoices", e);
		}
		return success;
	}
	
	private String getSetOffNo() {
		String setOff = "";
		/*try {
			setOff = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_SETOFF_NO, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}*/
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			String app =  "SET" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_SETOFF_NO,
					new Object[] {app, app });
			for (Map row : rows) {
				setOff = (String) row.get("setoff_no");
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}


		return setOff;
	}
	
	private String getSetOffNoNew(String date) {
		System.out.println("DATE:::" + date);
		String setOff = "";
		
		date.split("/");
		String[] dates= date.split("/");
		
		 
	
		try {
			String sCurrentYear ="";
		//	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		//	sCurrentYear = sCurrentYear.substring(2);
			if(dates!=null && dates.length==3){
				sCurrentYear=dates[2];
				sCurrentYear = sCurrentYear.substring(2);
			}
			String app =  "SET" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_SETOFF_NO,
					new Object[] {app, app });
			for (Map row : rows) {
				setOff = (String) row.get("setoff_no");
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}


		return setOff;
	}
	
	
	private String getContraNo() {
		String contraNo = "";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			String app =  "CON" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_CONTRA_NO,
					new Object[] {app, app });
			for (Map row : rows) {
				contraNo = (String) row.get("contra_no");
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	/*	try {
			contraNo = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_CONTRA_NO, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}*/

		return contraNo;
	}

	@Override
	public String getCustomerCode(String customerEmptyCell) {
		String customerCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_CUSTOMER_CODE, new Object[] { customerEmptyCell });
		for (Map row : rows) {
			customerCode = (String) row.get("acct_head_code");
		}
		return customerCode;
	}

	@Override
	public List<ContraEntryBean> getContraView(String contraNo) { 
		
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {

			String receipt = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_CONTRA_ENTRY_CBR,new Object[] {contraNo},String.class);
			/*if(receipt != null && receipt != "")			
				lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW1,new Object[] {receipt},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
			else
				lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW,new Object[] {contraNo},
						new BeanPropertyRowMapper<>(ContraEntryBean.class));*/
			
			if(contraNo != null && contraNo != "")			
				lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW,new Object[] {contraNo},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
			
			if(lContraList.isEmpty()) {
			
				lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW1,new Object[] {receipt},
						new BeanPropertyRowMapper<>(ContraEntryBean.class));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lContraList;
	}

	@Override
	public CashBankReceiptResultBean getSetOffView(String setOff) {
		CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
		List<SetOffBean> lSetOffList = new ArrayList<>();
		List<ContraEntryBean> lContraList = new ArrayList<>();
		List<ContraEntryBean> lContraList1 = new ArrayList<>();
		List<ContraEntryBean> lContraList2 = new ArrayList<>();
		List<SetOffBean> invoicelist = new ArrayList<>();

		try {

			objCashBankReceiptResultBean =  jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_SETOFF_HDR,
					new Object[] { setOff }, new BeanPropertyRowMapper<>(CashBankReceiptResultBean.class));
			
			lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW,new Object[] {setOff},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
			
			lContraList1 = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_FILTER_VIEW,new Object[] {setOff},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
			
			lContraList2 = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_FILTER_VIEW1,new Object[] {setOff,setOff,setOff},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
			
			lSetOffList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SETOFF_DTL_VIEW,new Object[] {setOff},
					new BeanPropertyRowMapper<>(SetOffBean.class));
			
			int paytopaydisp=jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.countcheck,new Object[]{setOff},Integer.class);
			if(paytopaydisp>0){
				objCashBankReceiptResultBean.setPaytopaydis(true);
			}
			
			int paytopayfrep=jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.countcheckfre,new Object[]{setOff},Integer.class);
			if(paytopayfrep>0){
				objCashBankReceiptResultBean.setPaytopayfre(true);
			}
			
			objCashBankReceiptResultBean.setlContraList(lContraList);
			objCashBankReceiptResultBean.setlContraList1(lContraList1);
			objCashBankReceiptResultBean.setlContraList2(lContraList2);
			objCashBankReceiptResultBean.setlSetOffList(lSetOffList);
			
			invoicelist = jdbcTemplate.query(CashBankPaymentQueryUtil.fileuploadinvoicelistsetoff, new Object[] { setOff },
					new BeanPropertyRowMapper<>(SetOffBean.class));
			
			objCashBankReceiptResultBean.setFileuploadlist(invoicelist);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCashBankReceiptResultBean;
	}

	@Override
	public List<SelectivityBean> getAgentHdrList() {
		List<SelectivityBean> lAgentHdrList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				lAgentHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SUPPLIER_FOR_AGENT, new Object[] { userDetails.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else {
				lAgentHdrList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SUPPLIER_LIST,
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}

			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in supplier list", e);
		}
		return lAgentHdrList;
	}
	/*draft*/
	/*Draft mode*/                   

/*	public CashBankReceiptResultBean addCashBankReceiptHdrDraft(CashBankReceiptListBean objCashBankReceiptListBean,
			String userId, String companyCode) {
		boolean success = false;
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		try {
			String voucherNo = getAgencyVoucherNo();
			System.out.println("voucherNo::::::::"+voucherNo);
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);

		jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT__HDR_TEMP, objCashBankReceiptListBean.getVoucherNo(),
					objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());

		//	success = saveCashBankReceiptDebitHeaderProcedureCall(objCashBankReceiptListBean);
			success = saveCashBankReceiptDetaildraft(objCashBankReceiptListBean,userId);
			objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
			if (success)
				objResultBean.setSuccess(true);
			else
				objResultBean.setSuccess(false);
			
			
		} catch (CustomException e) {			
			e.printStackTrace();
		
			
		}
		return objResultBean;
	}
	*/
	@Override
	public CashBankReceiptResultBean addCashBankReceiptHdrDraft(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException {
		alignHeaderTc(objCashBankReceiptListBean);
		boolean success = false;
		String sMessage="";
		int cbrFileCountChk=0;
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		localExRate = commonUtilityService.getLocalCurrencyExRate(objCashBankReceiptListBean.getCbReceiptDate());
		try {
			String draftNo = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.DRAFT_VOUCHER, String.class);
			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				// code added for inter-company transaction
				if (!(objCashBankReceiptListBean.getCompanyCode().equals(objCBRListDetailBean.getCompanyCode()))) {
					String creditaccount = "";
					String debitaccount = "";
					String debitnarration = "";
					String creditnarration = "";
					String creditcomp="";
					String debitcomp="";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCBRListDetailBean.getCompanyCode() });
					
					
					for (Map row : rowsdata) {
						debitcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}
						else{
							objResultBean.setSuccess(false);
							sMessage="InterCompany account code is not mapped for "+debitcomp;
						}
						
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objCashBankReceiptListBean.getCompanyCode() });
					
					for (Map row : rowsdata1) {
						creditcomp=String.valueOf(row.get("short_name"));
						if(row.get("account_head")!=null&&!row.get("account_head").equals("")){
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}else{
							sMessage="InterCompany account code is not mapped for "+ creditcomp;
						}
					}
					
				}
			}
			
		cbrFileCountChk = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.FILE_UPLOAD_CHECK, new Object[] {draftNo}, Integer.class);
			
			if(cbrFileCountChk >0) {
				sMessage="Supporting File is Mandatory for this draft voucher-"+draftNo;
			}
			
			
			if(sMessage.equalsIgnoreCase("")){
			
			if(objCashBankReceiptListBean.getDraftNo() != null && objCashBankReceiptListBean.getDraftNo() != ""){
				success = updateCashBankReceiptData(objCashBankReceiptListBean);
				objResultBean.setSuccess(success);
				objResultBean.setsReceiptCode(objCashBankReceiptListBean.getDraftNo());
			}else{
				String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
				locationName = locationName.substring(0, 2);
				//String draftNo = getVoucherNoDraft(objCashBankReceiptListBean.getPaymentMode(), locationName);
				System.out.println("voucherNo::::::::"+draftNo);
				String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), draftNo);
				System.out.println("refNo::::::::"+refNo);
				objCashBankReceiptListBean.setDraftNo(draftNo);
				objCashBankReceiptListBean.setRefNo(refNo);
				int iRcpt = jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT__HDR_TEMP, objCashBankReceiptListBean.getDraftNo(),
						objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
						objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
						objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
						objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
						objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
						objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
						objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),"D",objCashBankReceiptListBean.isTradeflag(),objCashBankReceiptListBean.getLocalAmount(),objCashBankReceiptListBean.getBankMode());
	
				if(iRcpt>0){
			        success = saveCashBankReceiptDetaildraft(objCashBankReceiptListBean,userId);
					objResultBean.setsReceiptCode(draftNo);
					
					UserLog userLog = userlogDao.userLogForInsert(objCashBankReceiptListBean, draftNo, userId);
					auditLogDao.auditLogForInsert(objCashBankReceiptListBean, userLog, null);
				}
			}	
			if (success)
				objResultBean.setSuccess(true);
			else{
				objResultBean.setSuccess(false);
			}
			}
			objResultBean.setMessage(sMessage);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Unable to Save!", e);

		}
		return objResultBean;
	}

	private boolean saveCashBankReceiptDetaildraft(CashBankReceiptListBean objCashBankReceiptListBean, String userId) {
		boolean flagCBRcptDet = false;
		// code added for inter-company transaction
		int iCounter = 0;
		try {

			List<CashBankReceiptDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				CashBankReceiptDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				// code added for inter-company transaction
				iCounter++;
				
				flagCBRcptDet = insertCashBankReceiptDetailDraft(objCashBankReceiptListBean, objCBRListDetailBean,userId);
				saveCashBankReceiptInvoiceDetailDraft(objCBRListDetailBean, objCashBankReceiptListBean.getDraftNo());

			}
	
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}
	
	private boolean insertCashBankReceiptDetailDraft(CashBankReceiptListBean objCashBankReceiptListBean, CashBankReceiptDetailBean objCBRcptDetailBean, String userId) {
		boolean isFlag = false;
		
		try {
			int iRcptDtl = jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_CASHBANK_RECEIPT_DTL_TEMP,
					new Object[] { objCashBankReceiptListBean.getDraftNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean.getShortDetail(),
							objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(), objCBRcptDetailBean.getCurrency(),
							objCBRcptDetailBean.getExgRate(), objCBRcptDetailBean.getTcamount(), objCBRcptDetailBean.getBcamount(),
							objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(), objCBRcptDetailBean.getVoyageCode(),
							objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(), objCBRcptDetailBean.getSiNo(),
							objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(), objCBRcptDetailBean.getPortCode(),
							objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(), objCBRcptDetailBean.getCustomerCode(),
							objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(), objCBRcptDetailBean.getCompanyCode(),
							objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(), objCBRcptDetailBean.getQuantityFO(),
							objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCBRcptDetailBean.getLocalAmount() });

			
			if(iRcptDtl>0){
				isFlag = true;		
				for(CBInvoiceAllocationBean objCBInvoiceAllocationBean : objCBRcptDetailBean.getCbInvoiceDtl()){
					jdbcTemplate.update(CashBankReceiptQueryUtil.INSERT_PENDING_LIST,new Object[] { objCashBankReceiptListBean.getDraftNo(), 	objCBRcptDetailBean.getSiNo(),objCBInvoiceAllocationBean.getInvoiceNo(),
					 });
							
							/*objCashBankReceiptListBean.getDraftNo(),objCBRcptDetailBean.getSiNo(),obj.getInvoiceNo());*/
				}
				UserLog userLog = userlogDao.userLogForInsert(objCBRcptDetailBean, objCashBankReceiptListBean.getDraftNo(), userId);
				auditLogDao.auditLogForInsert(objCBRcptDetailBean, userLog, null);
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the CashBank Receipt Detail Records!", e);
		}
		return isFlag;
	}
	

//get voucher no
	private String getVoucherNoDraft(String pmtType, String locCode) {

		String voucherNo = "";
		String sVNYear = "", sVNLocn = "", sVNstartingNo="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			if (pmtType.equals("B")) {

				if (!locCode.equalsIgnoreCase("DU")) {
					sCurrentYear = sCurrentYear.substring(2);
					sVNYear = locCode + "DBR" + sCurrentYear + "%";
					sVNLocn = locCode + "DBR";
					sVNstartingNo = locCode + "DBR" + sCurrentYear + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					//SIBP16
					System.out.println("query" + CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP,
							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else {
					sCurrentYear = sCurrentYear.substring(2);
					sVNYear = "DBR" + sCurrentYear + "%";
					sVNLocn = "DBR";
					sVNstartingNo = "DBR" + sCurrentYear + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					System.out.println("query" + CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				}
			} else if (pmtType.equals("C")) {

				if (!locCode.equalsIgnoreCase("DU")) {
					sCurrentYear = sCurrentYear.substring(2);
					sVNYear = locCode + "DCR" + sCurrentYear + "%";
					sVNLocn = locCode + "DCR";
					sVNstartingNo = locCode + "DCR" + sCurrentYear + "00001";
					
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP,
							new Object[] { sVNstartingNo, sVNLocn, sVNYear });
					for (Map row : rows) {
						voucherNo = (String) row.get("VOUCHER_NO");
					}
				} else {

					sCurrentYear = sCurrentYear.substring(2);
					sVNYear = "DCR" + sCurrentYear + "%";
					sVNLocn = "DCR";
					sVNstartingNo = "DCR" + sCurrentYear + "00001";
					int sVNYearLength = sVNLocn.length() + 1;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP,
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
//get vouvher draft

	@Override
	public boolean getloggedcompany(String closingDate) {
		// TODO Auto-generated method stub
		boolean checkDate = false;
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			if(companyCode.equals("C0003") || companyCode.equals("C0017")){
				checkDate = false;
			}else{
				Integer rowCount = jdbcTemplate.queryForInt(CashBankReceiptQueryUtil.CLOSING_DATE, companyCode, closingDate);
				if(rowCount != 0)
					checkDate = true;
				else
					checkDate = false;
			}
		}catch (DataAccessException e) {
			//LOGGER.error("", e);
		}
		return checkDate;
	}
	
	@Override
	public boolean getloggedcompany2(String closingDate,String voyage) {
		// TODO Auto-generated method stub
		boolean checkDate = false;
		try{
			Estimates estimates=new Estimates();
			
			estimates = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_VESSEL_OPTR, new BeanPropertyRowMapper<>(Estimates.class),voyage);
			
			String companyCode = estimates.getCompanyCode();
			if(companyCode.equals("C0003") || companyCode.equals("C0017")){
				checkDate = false;
			}else{
				Integer rowCount = jdbcTemplate.queryForInt(CashBankReceiptQueryUtil.CLOSING_DATE, companyCode, closingDate);
				if(rowCount != 0)
					checkDate = true;
				else
					checkDate = false;
			}
		}catch (DataAccessException e) {
			//LOGGER.error("", e);
		}
		return checkDate;
	}
	
	@Override
	public boolean getloggedcompany1(String closingDate,String company) {
		// TODO Auto-generated method stub
		boolean checkDate = false;
		try{
			//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String query="set datestyle to DMY";
			jdbcTemplate.execute(query);
			//String companyCode = userDetails.getCompanyCode();
			if(company !="") {
			if(company.equals("C0003") || company.equals("C0017")){
				checkDate = false;
			}else{
				Integer rowCount = jdbcTemplate.queryForInt(CashBankReceiptQueryUtil.CLOSING_DATE1,closingDate,company);
				if(rowCount != 0)
					checkDate = true;
				else
					checkDate = false;
			}
			}
		}catch (DataAccessException e) {
			LOGGER.error("", e);
		}
		return checkDate;
	}

	@Override
	public boolean checkOwnerUser() {
		// TODO Auto-generated method stub
		boolean checkOwner = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if(userDetails.getCompanyCode().equals("C0002"))
			checkOwner = true;
		return checkOwner;
	}
	
	
	
	@Override
	public List<CashBankReceiptListBean> getAgencyno(String pocode) { 
		List<CashBankReceiptListBean> lBean = new ArrayList<>();
		try {
			
			String where =" where VOUCHER_NO ilike '%"+pocode+"%' and (reverse_br is null or reverse_br!='Y')" ;
			String con =" order by VOUCHER_NO";
			String query = (CashBankReceiptQueryUtil.GET_Agencynumber+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankReceiptListBean bean = new CashBankReceiptListBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			//	bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	
	
	@Override
	public List<CashBankReceiptListBean> getODFNo(String pocode) { 
		List<CashBankReceiptListBean> lBean = new ArrayList<>();
		try {
			
			String where =" where VOUCHER_NO ilike '%"+pocode+"%' and (reverse_br is null or reverse_br!='Y')" ;
			String con =" order by VOUCHER_NO";
			String query = (CashBankReceiptQueryUtil.GET_odfnumber+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankReceiptListBean bean = new CashBankReceiptListBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			//	bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getAgency(String pocode) { 
		List<CashBankReceiptListBean> lBean = new ArrayList<>();
		try {
			
			String where =" where VOUCHER_NO ilike '%"+pocode+"%' and null_or_empty(VOUCHER_NO)=false  ";
			String con =" order by VOUCHER_NO";
			String query = (CashBankReceiptQueryUtil.GET_Agencynumber+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankReceiptListBean bean = new CashBankReceiptListBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			//	bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getODF(String pocode) { 
		List<CashBankReceiptListBean> lBean = new ArrayList<>();
		try {
			
			String where =" where VOUCHER_NO ilike '%"+pocode+"%' and null_or_empty(VOUCHER_NO)=false  ";
			String con =" order by VOUCHER_NO";
			String query = (CashBankReceiptQueryUtil.GET_odfnumber+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankReceiptListBean bean = new CashBankReceiptListBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
			//	bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	@Override
	public List<CashBankReceiptListBean> getVoucherCode(String jvcode, String paymentType) {

		List<CashBankReceiptListBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String typeClause = ("C".equalsIgnoreCase(paymentType) || "B".equalsIgnoreCase(paymentType)) ? " and receipt_type = '" + paymentType.toUpperCase() + "' " : "";
			String query =CashBankReceiptQueryUtil.GET_VOUCHERNO ;
			query =query + "  where voucher_no ilike '%"
					+ checkData(jvcode).toUpperCase() + "%' and (reverse_br is null or reverse_br!='Y') " + typeClause + " limit 50";
			
			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankReceiptListBean bean = new CashBankReceiptListBean();
				bean.setId((String) row.get("voucherNo"));
				bean.setText((String) row.get("voucherNo"));
				bean.setVoucherNo((String) row.get("voucherNo"));
			//	bean.setJournalNo((String) row.get("jvNumber"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoucherNo", e);
		}
		return lQuotationBean;
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getVoucherCodeno(String jvcode, String paymentType) {

		List<CashBankReceiptListBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String typeClause = ("C".equalsIgnoreCase(paymentType) || "B".equalsIgnoreCase(paymentType)) ? " and receipt_type = '" + paymentType.toUpperCase() + "' " : "";
			String query =CashBankReceiptQueryUtil.GET_VOUCHERNO ;
			query =query + "  where voucher_no ilike '%"
					+ checkData(jvcode).toUpperCase() + "%' " + typeClause + "  limit 50";
			
			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				CashBankReceiptListBean bean = new CashBankReceiptListBean();
				bean.setId((String) row.get("voucherNo"));
				bean.setText((String) row.get("voucherNo"));
				bean.setVoucherNo((String) row.get("voucherNo"));
			//	bean.setJournalNo((String) row.get("jvNumber"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoucherNo", e);
		}
		return lQuotationBean;
	}
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value =="null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
/*
	@Override
	public CashBankReceiptListBean getReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2) {
		// TODO Auto-generated method stub
		return null;
	}*/
/*
	@Override
	public CashBankReceiptListBean getReceiptVoucherforPrint(String voucherNo) {
		// TODO Auto-generated method stub
		return null;
	}*/
	
	
	
	private List<QuotationFileBean> fetchFileName(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();
	 
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+invoiceno;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	QuotationFileBean bean=new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
//						bean.setFilepath(filepath);
						bean.setFilepath("/MARSALINER/"+filepath);

						bean.setInvoice(invoiceno);;
						quotCharges.add(bean);
			           
			        }
			    }
		}
			 
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	


@Override
public CashBankReceiptResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean) {
	boolean success = false;
	CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		try {
			localExRate = commonUtilityService.getLocalCurrencyExRate(objSetOffBean.getSetOffDate());

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			double dPayerTotalAmount=0.0;
			double dSupplierTotalAmount=0.0;
			double dPayerfilTotalAmount=0.0;
			double dPayerfilfreTotalAmount=0.0;
			String setoffNo = getSetOffNoNew(objSetOffBean.getSetOffDate());
			//String setoffNo = getSetOffNo();

			//Supplier based currency and exrate to generate the Setoff entry in GL start//
			String vendorCurrency="", payerCurrency="";
		    double vendorExrate=0.0, payerExrate=0.0;
		    
		    List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.get_setoff_vendor_currency, new Object[] { objSetOffBean.getSupplierCode() });
			for (Map<String, Object> row1 : RowData1) {
				vendorCurrency = (String) row1.get("vendor_curr_code");
				if(row1.get("vendor_exg_rate")==null && objSetOffBean.getSupplierCode().equalsIgnoreCase("VSUN0001")){
					vendorExrate=1;
				}
				else if( (row1.get("vendor_exg_rate") ==null && vendorCurrency.equalsIgnoreCase("USD")) ){
					vendorExrate=1;
				}				
				else if(row1.get("vendor_exg_rate")!=null){
					vendorExrate=((BigDecimal) row1.get("vendor_exg_rate")).doubleValue();
				}else{
				objResultBean.setsErrorMessage("Supplier Ex rate is Empty to save set off. Unable to save ");
				vendorExrate=((BigDecimal) row1.get("vendor_exg_rate")).doubleValue();
				}
			}
			
		
			
			List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.get_setoff_payer_currency, new Object[] { objSetOffBean.getPayerCode() });
			for (Map<String, Object> row2 : RowData2) {
				payerCurrency = (String) row2.get("payer_curr_code");
				if( (row2.get("payer_exg_rate") ==null && payerCurrency.equalsIgnoreCase("USD")) ){
					payerExrate=1;
				}	
				else if(row2.get("payer_exg_rate")==null && !payerCurrency.equalsIgnoreCase("USD")){
					objResultBean.setsErrorMessage("Payer Ex rate is Empty to save set off. Unable to save");
					payerExrate=((BigDecimal) row2.get("payer_exg_rate")).doubleValue();
				}else{
				payerExrate=((BigDecimal) row2.get("payer_exg_rate")).doubleValue();
				}
			}
			;
		 /*   String payer="";
		    		if(objSetOffBean.getPayerCodefilfre().isEmpty()){
		    			payer=objSetOffBean.getPayerCodefil().isEmpty()?objSetOffBean.getPayerCodefildis():objSetOffBean.getPayerCodefil();
		    		}else{
		    			payer=objSetOffBean.getPayerCodefilfre();
		    		}*/
			
			jdbcTemplate.update(CashBankReceiptQueryUtil.SAVE_SETOFF_ENTRY_ID_ADDED, new Object[] { setoffNo,objSetOffBean.getSetOffDate(), objSetOffBean.getPayerCode(),objSetOffBean.getSupplierCode(),objSetOffBean.getPayerDisputedRevenue(),objSetOffBean.getSupplierDisputedRevenue(),objSetOffBean.getAccountCode(),userDetails.getUserId(),objSetOffBean.getPayerCodefilfre().isEmpty() 
		            ? (objSetOffBean.getPayerCodefil().isEmpty() 
		                    ? objSetOffBean.getPayerCodefildis() 
		                    : objSetOffBean.getPayerCodefil()) 
		                 : objSetOffBean.getPayerCodefilfre()});

			// allocation done for payer invoices
			
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerInvoiceList()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { setoffNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId(),objCBInvoiceAllocationBean.getLocalAmount()});

				dPayerTotalAmount = dPayerTotalAmount + objCBInvoiceAllocationBean.getPaidBCAmount();
			}
			
			if(!objSetOffBean.isPaytopaydisputedflag() && !objSetOffBean.isPaytopayfrereceivedflag()){
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerfilInvoiceList()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { setoffNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId(),objCBInvoiceAllocationBean.getLocalAmount()});

				dPayerfilTotalAmount = dPayerfilTotalAmount + objCBInvoiceAllocationBean.getPaidBCAmount();
			}
		}else{
			for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerfildisInvoiceList()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST_DISPUTED,
						new Object[] { setoffNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId(),objCBInvoiceAllocationBean.getLocalAmount()});

				dPayerfilTotalAmount = dPayerfilTotalAmount + objCBInvoiceAllocationBean.getPaidBCAmount();
			}
		}
			
			if(objSetOffBean.isPaytopayfrereceivedflag()){
				
				for (CBInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerfilfreInvoiceList()) {
					String amt=objCBInvoiceAllocationBean.getInvoiceNo();
					String finalstring="";
				    String[] amtarr = amt.split("/");
					finalstring = (amtarr[0]);
					objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
					jdbcTemplate.update(CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST,
							new Object[] { setoffNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
									objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
									objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId(),objCBInvoiceAllocationBean.getLocalAmount()});

					dPayerfilfreTotalAmount = dPayerfilfreTotalAmount + objCBInvoiceAllocationBean.getPaidBCAmount();
				}
				
			}
			
			// create dummy payment order with set off no.
			

			try {
				for (PaymentInformationBean objPaymentInformationBean : objSetOffBean.getSupplierInvoiceList()) {
					//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(
							PaymentInformationQueryUtil.SAVE_PAYMENT_ORDER,
							new Object[] { setoffNo, objPaymentInformationBean.getInvoiceNo(), objPaymentInformationBean.getPartyInvoiceDate(),
									objPaymentInformationBean.getBcAmount(), userDetails.getUserId(), objPaymentInformationBean.getTcAmount(),
									objPaymentInformationBean.getCompanyCode(), objPaymentInformationBean.getCurrency(),
									objPaymentInformationBean.getExchangeRate(),localExRate *  objPaymentInformationBean.getBcAmount()});
					dSupplierTotalAmount = dSupplierTotalAmount +objPaymentInformationBean.getBcAmount();
				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in get Order List", e);
			}
			
			// save entry to general ledger 
			
			//crediting the payer
			int icounter=0;
			
			
			jdbcTemplate.update(
					CashBankReceiptQueryUtil.INSERT_GL,
					new Object[] {objSetOffBean.getSetOffDate(),AccountsConstants.TRADE_DEBTORS_AH,setoffNo,0.0,dPayerTotalAmount,0.0,AccountsConstants.TRADE_DEBTORS_SG,
							payerCurrency,payerExrate,0.0,round( (dPayerTotalAmount * payerExrate),3),icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getPayerCode(),setoffNo,0.0,localExRate * dPayerTotalAmount  });
			
			if(dPayerfilTotalAmount != 0 && !objSetOffBean.isPaytopaydisputedflag()){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {objSetOffBean.getSetOffDate(),AccountsConstants.TRADE_DEBTORS_AH,setoffNo,dPayerfilTotalAmount,0.0,0.0,AccountsConstants.TRADE_DEBTORS_SG,
								payerCurrency,payerExrate,round(dPayerfilTotalAmount,3),0.0,icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getPayerCodefil(),setoffNo,localExRate * dPayerfilTotalAmount,0.0});
			}
			
			if(dPayerfilTotalAmount != 0 && objSetOffBean.isPaytopaydisputedflag()){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {objSetOffBean.getSetOffDate(),AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,dPayerTotalAmount,0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								payerCurrency,payerExrate,round( (dPayerTotalAmount * payerExrate),3),0.0,icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getPayerCodefildis(),setoffNo,localExRate * dPayerTotalAmount,0.0});
			}
				
			if(dPayerfilfreTotalAmount != 0 && objSetOffBean.isPaytopayfrereceivedflag()){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {objSetOffBean.getSetOffDate(),AccountsConstants.FREIGHT_REVENUE_AH,setoffNo,dPayerTotalAmount,0.0,0.0,AccountsConstants.FREIGHT_REVENUE_SG,
								payerCurrency,payerExrate,round( (dPayerTotalAmount * payerExrate),3),0.0,icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getPayerCodefilfre(),setoffNo,localExRate * dPayerTotalAmount,0.0});
			}
			
			//debiting the supplier
			if(dSupplierTotalAmount != 0){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {objSetOffBean.getSetOffDate(),AccountsConstants.TRADE_CREDITORS_AH,setoffNo,dSupplierTotalAmount,0.0,0.0,AccountsConstants.TRADE_CREDITORS_SG,
								vendorCurrency,vendorExrate,round( (dSupplierTotalAmount * vendorExrate),3),0.0,icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo,localExRate * dSupplierTotalAmount,0.0});
			}
			
	/*		if(objSetOffBean.getPayerDisputedRevenue() != 0){
				icounter++;
				jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {objSetOffBean.getSetOffDate(),AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,objSetOffBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								payerCurrency,payerExrate,round( (objSetOffBean.getPayerDisputedRevenue() * payerExrate),3),0.0,icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getPayerCode(),setoffNo});
			}*/
			
			
			
			if(objSetOffBean.getPayerDisputedRevenue() != 0){
				icounter++;
				/*jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,0.0,objSetOffBean.getSupplierDisputedRevenue(),0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,0.0,objSetOffBean.getSupplierDisputedRevenue(),icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode()});*/
				
				if(objSetOffBean.getPayerDisputedRevenue() < 0){
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getSetOffDate(),objSetOffBean.getAccountCode(),setoffNo,0.0,-(objSetOffBean.getPayerDisputedRevenue()),0.0,objSetOffBean.getAccountCode(),
									"USD",1,0.0,-(round((objSetOffBean.getPayerDisputedRevenue() * vendorExrate),3) ),icounter,objSetOffBean.getCompanyCode(),"",setoffNo,-(localExRate * objSetOffBean.getPayerDisputedRevenue()),0.0});
				}else{
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getSetOffDate(),objSetOffBean.getAccountCode(),setoffNo,(objSetOffBean.getPayerDisputedRevenue()),0.0,0.0,objSetOffBean.getAccountCode(),
									"USD",1,round((objSetOffBean.getPayerDisputedRevenue() * 1),3),0.0,icounter,objSetOffBean.getCompanyCode(),"",setoffNo,(localExRate * objSetOffBean.getPayerDisputedRevenue()),0.0});
				}
				
				
				
			}
			
			if(objSetOffBean.getSupplierDisputedRevenue() != 0){
				icounter++;
				/*jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,0.0,objSetOffBean.getSupplierDisputedRevenue(),0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,0.0,objSetOffBean.getSupplierDisputedRevenue(),icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode()});*/
				
				if(objSetOffBean.getSupplierDisputedRevenue() < 0){
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getSetOffDate(),objSetOffBean.getAccountCode(),setoffNo,0.0,-(objSetOffBean.getSupplierDisputedRevenue()),0.0,objSetOffBean.getAccountCode(),
									vendorCurrency,vendorExrate,0.0,-(round((objSetOffBean.getSupplierDisputedRevenue() * vendorExrate),3) ),icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo,0.0,-(localExRate * objSetOffBean.getSupplierDisputedRevenue())});
				}else{
					jdbcTemplate.update(
							CashBankReceiptQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getSetOffDate(),objSetOffBean.getAccountCode(),setoffNo,(objSetOffBean.getSupplierDisputedRevenue()),0.0,0.0,objSetOffBean.getAccountCode(),
									vendorCurrency,vendorExrate,round((objSetOffBean.getSupplierDisputedRevenue() * vendorExrate),3),0.0,icounter,objSetOffBean.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo,(localExRate * objSetOffBean.getSupplierDisputedRevenue()),0.0});
				}
				
				
				
			}
			
			// save details to cb_payment invoice details
		
			int i = jdbcTemplate.update(CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV_DTL_CURRENTDT, new Object[] { setoffNo, setoffNo,setoffNo });
			if (i > 0)
				success = true;
			else
				success = false;
			
			success = true;
			if(success){
			objResultBean.setSuccess(success);
			objResultBean.setsReceiptCode(setoffNo);

			
			}
		} catch (Exception e) {
			e.printStackTrace();
			success = false;
			//LOGGER.error("Error in Create Setoff payer Supplier Invoices", e);
		}
		return objResultBean;
	}

@Override
public List<SelectivityBean> getBankDrpDwnwithcomp(String scompanyCode) {
	// TODO Auto-generated method stub
	List<SelectivityBean> lIAReceiptList = new ArrayList<>();
	try {
		jdbcTemplate = new JdbcTemplate(dataSource);
	          lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.bankAccount_Dropdown, new Object[] { scompanyCode},
						new BeanPropertyRowMapper<>(SelectivityBean.class));
		
		
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lIAReceiptList;
}

@Override
public List<SelectivityBean> getCashDrpDwnwithcomp(String scompanyCode) {
	// TODO Auto-generated method stub
		List<SelectivityBean> lIAReceiptList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
		          lIAReceiptList = jdbcTemplate.query(CashBankReceiptQueryUtil.cashAccount_Dropdown, new Object[] { scompanyCode},
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIAReceiptList;
}


public List<SetOffBean> getsupplierinvoiceSetoffexcel(SetOffBean trialBalanceBean) {
	CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
	List<SetOffBean> lpayerinvoice = new ArrayList<>();
	List<SetOffBean> lsupplierinvoice = new ArrayList<>();

	try {

	
		
		lsupplierinvoice = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_ACCT_PAYABLE_SETTLED_REPORT_DATA,new Object[] {trialBalanceBean.getSetOffNo()},
				new BeanPropertyRowMapper<>(SetOffBean.class));


	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lsupplierinvoice;
}


public List<SetOffBean> getpayerinvoiceSetoffexcel(SetOffBean trialBalanceBean) {
	CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
	List<SetOffBean> lpayerinvoice = new ArrayList<>();

	try {

		objCashBankReceiptResultBean =  jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_SETOFF_HDR,
				new Object[] { trialBalanceBean.getSetOffNo() }, new BeanPropertyRowMapper<>(CashBankReceiptResultBean.class));
		
		lpayerinvoice = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW_REC_PAYABLE_EXPORT,new Object[] {trialBalanceBean.getSetOffNo()},
				new BeanPropertyRowMapper<>(SetOffBean.class));
		
		


	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lpayerinvoice;
}



public List<SetOffBean> getpayerinvoiceCONTRAexcel(SetOffBean trialBalanceBean) {
	CashBankReceiptResultBean objCashBankReceiptResultBean = new CashBankReceiptResultBean();
	List<SetOffBean> lpayerinvoice = new ArrayList<>();

	try {
		lpayerinvoice = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_INVOICE_LIST,new Object[] {trialBalanceBean.getSetOffNo()},
				new BeanPropertyRowMapper<>(SetOffBean.class));
		
		


	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lpayerinvoice;
}

@Override
public List<SetOffBean> getsetOffListExportExcel( CashBankReceiptResultBean objWholeData,String fileNme) {
	
	
	
	List<SetOffBean> finalsetofflist = new ArrayList<>();

	try {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		jdbcTemplate = new JdbcTemplate(dataSource);

		lSetOffList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SET_OFF_LIST_NEW,
				new BeanPropertyRowMapper<>(SetOffBean.class),new Object[] {objWholeData.getFrmDate(),objWholeData.getToDate()});
		
		
		for (SetOffBean refsetoff : lSetOffList) {
			System.out.println("SETOFF LIST: "+lSetOffList.size());
			System.out.println("setoffNo"+refsetoff.getSetOffNo());
			List<SetOffBean> listofsupplier = new ArrayList<>();
			List<SetOffBean> listofpayer = new ArrayList<>();

			listofsupplier=getsupplierinvoiceSetoffexcel(refsetoff);
			listofpayer=getpayerinvoiceSetoffexcel(refsetoff);
			refsetoff.setLpayerpendingExcel(listofsupplier);
			
			refsetoff.setLsupplierpendingExcel(listofpayer);
			finalsetofflist.add(refsetoff);

           }

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return finalsetofflist;
	
}




@Override
public List<SetOffBean> getContraListExportExcel( CashBankReceiptResultBean objWholeData,String fileNme) {
	
	
	
	List<SetOffBean> finalcontraList = new ArrayList<>();

	try {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		jdbcTemplate = new JdbcTemplate(dataSource);

		lSetOffList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_LIST_NEW,
				new BeanPropertyRowMapper<>(SetOffBean.class),new Object[] {objWholeData.getFrmDate(),objWholeData.getToDate()});
		
		
		for (SetOffBean refsetoff : lSetOffList) {
			//System.out.println("CONTRA LIST: "+lSetOffList.size());
			//System.out.println("ContRA NO"+refsetoff.getSetOffNo());
			List<SetOffBean> listofsupplier = new ArrayList<>();
			List<SetOffBean> listofpayer = new ArrayList<>();

			listofpayer=getpayerinvoiceCONTRAexcel(refsetoff);
			refsetoff.setLpayerpendingExcel(listofpayer);
			
			finalcontraList.add(refsetoff);

           }

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return finalcontraList;
	
}


@Override
public CBInvoiceAllocationBean getVoucherDate(String sReceiptCode) {
	double dAdvanceAmount = 0.0,dAdvanceAmountTC=0.0;
	String sCurrencyCode="",accountCode = "",voucherDate="";
	CBInvoiceAllocationBean objCBInvoiceAllocationBean = new CBInvoiceAllocationBean();
	try {
		voucherDate = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.Get_Voucher_Date,new Object[]{sReceiptCode}, String.class);
		
		objCBInvoiceAllocationBean.setVoucherDate(voucherDate);
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Advance Amount", e);
	}
	return objCBInvoiceAllocationBean;
}

	// ADDED BY SUNDAR START

	private void FileCopyThread(String draftno, String voucherNo) {
		System.out.println("Thread");

		List<CashBankReceiptListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(CashBankReceiptQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			for (CashBankReceiptListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + voucherNo;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());
					// check if file exists.

					// copy file.
					Files.copy(original, destination);
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { voucherNo, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			// Create an object of the File class
			// Replace the file path with path of the directory
			File directory = new File(originalPath);

			// store all names with same name
			// with/without extension
			String[] flist = directory.list();

			if (flist == null) {
				System.out.println("Empty directory.");
			} else {

				// Linear search in the array
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}

			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	// ADDED BY SUNDAR START
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}
	
	@Override
	public CashBankReceiptListBean getSetOffforPrint(String setOffNo) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		List<CashBankReceiptDetailBean> lDtlList = new ArrayList<>();
		
		double totalTcDebitAmt = 0, totalBcDebitAmt = 0, totalTcCreditAmt = 0, totalBcCreditAmt = 0, dTcTotalAmount = 0, dBcTotalAmount = 0;
		try {
			
			objCashBankReceiptListBean =  jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_SETOFF_HDR_FOR_PRINT,
					new Object[] { setOffNo }, new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));
			
			lDtlList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_SETOFF_DETAILS_FOR_PRINT, new Object[] { setOffNo }, new BeanPropertyRowMapper<>(
					CashBankReceiptDetailBean.class));

			for (CashBankReceiptDetailBean objBean : lDtlList) {
				totalTcDebitAmt = totalTcDebitAmt + objBean.getTcDebitAmount();
				totalBcDebitAmt = totalBcDebitAmt + objBean.getBcDebitAmount();
				totalTcCreditAmt = totalTcCreditAmt + objBean.getTcCreditAmount();
				totalBcCreditAmt = totalBcCreditAmt + objBean.getBcCreditAmount();
				dTcTotalAmount = dTcTotalAmount + objBean.getTcAmountForSetOff();
				dBcTotalAmount = dBcTotalAmount + objBean.getBcAmountForSetOff();
			}

			objCashBankReceiptListBean.setTables(lDtlList);
			objCashBankReceiptListBean.setTotalTcDebitAmt(Math.round(totalTcDebitAmt * 100.0) / 100.0);
			objCashBankReceiptListBean.setTotalBcDebitAmt(Math.round(totalBcDebitAmt * 100.0) / 100.0);
			objCashBankReceiptListBean.setTotalTcCreditAmt(Math.round(totalTcCreditAmt * 100.0) / 100.0);
			objCashBankReceiptListBean.setTotalBcCreditAmt(Math.round(totalBcCreditAmt * 100.0) / 100.0);
			objCashBankReceiptListBean.setBcAmount(objCashBankReceiptListBean.getTotalBcDebitAmt() - objCashBankReceiptListBean.getTotalBcCreditAmt());
			objCashBankReceiptListBean.setTcAmount(objCashBankReceiptListBean.getTotalTcDebitAmt() - objCashBankReceiptListBean.getTotalTcCreditAmt());

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return objCashBankReceiptListBean;
	}
	
	@Override
	public CashBankReceiptListBean getVatReceipt(String voucherNo) {
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankReceiptListBean = jdbcTemplate.queryForObject("SELECT * FROM VW_Vat_receipt_hdr(?)", new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			List<SelectivityBean> lCashBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankReceiptListBean.getPaymentMode()))
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lCashBankAcctList = jdbcTemplate.query(CashBankReceiptQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			objCashBankReceiptListBean.setlCashBankAccountList(lCashBankAcctList);

			List<CashBankReceiptDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query("SELECT * FROM VW_Vat_receipt_dtl(?)", new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(CashBankReceiptDetailBean.class));
//			lDetailList = getReceiptDraftDetailList(voucherNo);
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCashBankReceiptListBean;
	}

	/* Cash/Bank Receipt export split: retain only headers whose CASHBANK_RECEIPT_HDR.RECEIPT_TYPE matches
	 * the requesting module. paymentType '' / null (combined) or anything other than C/B => no filter.
	 * RECEIPT_TYPE is looked up from the hdr table by VOUCHER_NO so we do not depend on the export
	 * DB-function's internal column set. Mirrors the list-side filterReceiptType pattern. */
	private List<CashBankReceiptListBean> filterExportByReceiptType(List<CashBankReceiptListBean> list, String paymentType) {
		if (list == null || list.isEmpty() || paymentType == null || paymentType.trim().isEmpty()) return list;
		if (!"C".equalsIgnoreCase(paymentType) && !"B".equalsIgnoreCase(paymentType)) return list;
		try {
			java.util.Set<String> allowed = new java.util.HashSet<>();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(
					"select VOUCHER_NO from CASHBANK_RECEIPT_HDR where upper(Receipt_TYPE) = upper(?)",
					new Object[]{paymentType});
			for (Map<String, Object> row : rows) {
				if (row.get("voucher_no") != null) allowed.add(String.valueOf(row.get("voucher_no")));
			}
			List<CashBankReceiptListBean> filtered = new ArrayList<>();
			for (CashBankReceiptListBean hdr : list) {
				if (hdr.getVoucherNo() != null && allowed.contains(hdr.getVoucherNo())) filtered.add(hdr);
			}
			return filtered;
		} catch (Exception e) {
			e.printStackTrace();
			return list;
		}
	}

	@Override
	public List<CashBankReceiptListBean> CBRExcelReport(CashBankReceiptListBean objCashBankReceiptListBean) {
		List<CashBankReceiptListBean> cashBankReceiptListBean = new ArrayList<>();
		try {
			
			String fromDate = objCashBankReceiptListBean.getFromDate();
			String toDate   = objCashBankReceiptListBean.getToDate();
			
			cashBankReceiptListBean = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CBR_HDR_WITH_SUBACCOUNT_BY_DATE,new Object[]{fromDate, toDate},new BeanPropertyRowMapper<>(CashBankReceiptListBean.class));

			// Cash/Bank Receipt split: keep only rows whose CASHBANK_RECEIPT_HDR.RECEIPT_TYPE matches the
			// requesting module ('C' Cash / 'B' Bank). Empty paymentType = combined module = no filter (unchanged).
			cashBankReceiptListBean = filterExportByReceiptType(cashBankReceiptListBean, objCashBankReceiptListBean.getPaymentType());

			 for (CashBankReceiptListBean hdr : cashBankReceiptListBean) {
		            List<CashBankReceiptListBean> invoiceList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CB_RECEIPT_INVOICE_DTL_FOR_LIST,
		                    new Object[]{hdr.getVoucherNo()},
		                    (rs, rowNum) -> {
		                        CashBankReceiptListBean inv = new CashBankReceiptListBean();
		                        inv.setInvoiceno(rs.getString("invoiceno"));
		                        inv.setLocalAmount(rs.getDouble("receivedamount"));
		                        inv.setUsdAmount(rs.getDouble("receivedamountusd"));
		                        inv.setCbReceiptDate(rs.getString("invoicedate"));
		                        return inv;
		                    });
		            hdr.setFileList(invoiceList);
		        }
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cashBankReceiptListBean;
	}	
	
	
}

