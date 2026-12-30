package com.feedertech.finance.transaction.remittancePaid;

import java.io.File;
import java.io.IOException;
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
import java.util.Random;

import javax.sql.DataSource;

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
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentBean;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentDetailBean;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationQueryUtil;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.google.common.io.Files;

@Repository
public class RemittancePaidDAOImpl implements RemittancePaidDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RemittancePaidDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;
	
	@Override
	public RemittancePaidResultBean getBankDrpDwn() throws CustomException {
		RemittancePaidResultBean resultBean = new RemittancePaidResultBean();
		List<SelectivityBean> bankList = new ArrayList<>();
		try {
			bankList = jdbcTemplate.query(RemittancePaidQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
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
	public List<RemittancePaidListBean> getVoucherno(String pocode) { 
		List<RemittancePaidListBean> lBean = new ArrayList<>();
		try {
			
			String where =" where voucher_no ilike '%"+pocode+"%' and null_or_empty(voucher_no)=false  and (reverse_br is null or reverse_br!='Y')";
			String con =" order by voucher_no";
			String query = (RemittancePaidQueryUtil.GET_Voucher+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				RemittancePaidListBean bean = new RemittancePaidListBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				//bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	
	@Override
	public List<RemittancePaidListBean> getVouchernono(String pocode) { 
		List<RemittancePaidListBean> lBean = new ArrayList<>();
		try {
			
			String where =" where voucher_no ilike '%"+pocode+"%' and null_or_empty(voucher_no)=false ";
			String con =" order by voucher_no";
			String query = (RemittancePaidQueryUtil.GET_Voucher+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				RemittancePaidListBean bean = new RemittancePaidListBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				//bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	

	@Override
	public RemittancePaidResultBean getCashDrpDwn() throws CustomException {
		RemittancePaidResultBean resultBean = new RemittancePaidResultBean();
		List<SelectivityBean> cashList = new ArrayList<>();
		try {
			cashList = jdbcTemplate.query(RemittancePaidQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setObjCashBankReceiptListBean(cashList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Currency List", e);
			throw new CustomException("Error in Get Currency List");
		}
		return resultBean;
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedPayerList() {
		List<PayerSupplierMappingBean> lPayerList = new ArrayList<>();
		try {
			lPayerList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_MAPPED_PAYER_LIST,new BeanPropertyRowMapper<>(PayerSupplierMappingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Payer List", e);
		}
		return lPayerList;
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode) {
		List<PayerSupplierMappingBean> lSupplierList = new ArrayList<>();
		try {
			lSupplierList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_MAPPED_SUPPLIER_LIST,new Object[]{sPayerCode},new BeanPropertyRowMapper<>(PayerSupplierMappingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
		}
		return lSupplierList;
	}
	
	@Override
	public RemittancePaidResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException {
		RemittancePaidResultBean resultBean = new RemittancePaidResultBean();
		List<RemittancePaidListBean> lCurrExgList = new ArrayList<>();
		try {
			lCurrExgList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CURR_EXG_FROM_ACCOUNT_CODE, new Object[] {accountNo},
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			resultBean.setObjCashBankReceiptListListBean(lCurrExgList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Currency List", e);
		}
		return resultBean;
	}

	

	@Override
	public synchronized RemittancePaidResultBean addAgencyReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException {
		boolean success = false;
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
		try {
			System.out.println("voucherDate::::::::"+objCashBankReceiptListBean.getCbReceiptDate());
			String voucherNo = getAgencyVoucherNo_new(objCashBankReceiptListBean.getCbReceiptDate());
			System.out.println("voucherNo::::::::"+voucherNo);
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			int count = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.CHECK_DUPLICATION_CHECK,new Object[]{
					objCashBankReceiptListBean.getCbReceiptDate(),objCashBankReceiptListBean.getChequeNO(),objCashBankReceiptListBean.getExchangeRate(),objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getNarration(),objCashBankReceiptListBean.getCompanyCode()}, Integer.class);
			if(count==0){
		
		 
//			jdbcTemplate.update(RemittanceRcptQueryUtil.SAVE_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
//					objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
//					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
//					objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
//					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
//					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
//					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
//					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());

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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
					new Object[] { sVNstartingNo, sVNLocn, sVNYear });
			for (Map row : rows) {
				voucherNo = (String) row.get("VOUCHER_NO");
			}				
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}
	public String getAgencyVoucherNo_new(String receiptDate) throws CustomException, ParseException {
		String append = null,sVNYear="",sVNLocn="",sVNstartingNo="";
		String query = null, generateVoucherNo_latest = null;
		int len;
		String voucherNo = "";
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(receiptDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		System.out.println("main jjkjk" + receiptDateyear );
		receiptDate = receiptDateyear.substring(2);
		System.out.println("main jjkjk1111" + receiptDate );
//	/	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		try {
		//	sCurrentYear = sCurrentYear.substring(2);
			sVNYear = "AR" + receiptDate + "%";
			sVNLocn = "AR";
			sVNstartingNo = "AR" + receiptDate + "00001";
			int sVNYearLength = sVNLocn.length() + 1;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AR_AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI,
					new Object[] { sVNstartingNo, sVNLocn, sVNYear });
			for (Map row : rows) {
				voucherNo = (String) row.get("VOUCHER_NO");
			}				
		} catch (DataAccessException e) {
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
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}
//lsie	
	@Override
	public RemittancePaidResultBean addCashBankReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException {
		boolean success = false;
		String sMessage="";
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
		try {
			
			List<RemittancePaidDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				RemittancePaidDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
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
			
			String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
			locationName = locationName.substring(0, 2);
			String voucherNo = getVoucherNo(objCashBankReceiptListBean.getPaymentMode(), locationName ,objCashBankReceiptListBean.getCbReceiptDate());
			System.out.println("voucherNo::::::::"+voucherNo);
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			System.out.println("refNo::::::::"+refNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
//			if(objCashBankReceiptListBean.getDraftMode() != null){
//			if(objCashBankReceiptListBean.getDraftMode().equalsIgnoreCase("D")){
//	        		 jdbcTemplate.update(RemittanceRcptQueryUtil.DELETE_CASHBANK_RCPT_DTL_TEMP, new Object[] { objCashBankReceiptListBean.getDraftNo() });
//	        		 jdbcTemplate.update(RemittanceRcptQueryUtil.DELETE_CASHBANK_RCPT_HDR_TEMP, new Object[] { objCashBankReceiptListBean.getDraftNo() });
//	        		 jdbcTemplate.update(RemittanceRcptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL_TEMP, new Object[] { objCashBankReceiptListBean.getDraftNo() });
//			}
//			}
			try{
				
				if(objCashBankReceiptListBean.getAccountName().equalsIgnoreCase("VGFS0002")){
					objCashBankReceiptListBean.setAccountName("20010001");
					objCashBankReceiptListBean.setSubAccountCode("VGFS0002");
				}
				
			int iRcpt = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
					objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
					objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.getLocalAmount());

			if(iRcpt>0){
				success = saveCashBankReceiptDebitHeaderProcedureCall(objCashBankReceiptListBean);	
				success = saveCashBankReceiptDetail(objCashBankReceiptListBean,userId,objCashBankReceiptListBean.getCbReceiptDate());
				objResultBean.setsReceiptCode(objCashBankReceiptListBean.getVoucherNo());
				
				UserLog userLog = userlogDao.userLogForInsert(objCashBankReceiptListBean, voucherNo, userId);
				auditLogDao.auditLogForInsert(objCashBankReceiptListBean, userLog, null);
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
		} catch (Exception e) {
			e.printStackTrace();
			addCashBankReceiptHdrDraft( objCashBankReceiptListBean,  userId,  companyCode);
		}
		return objResultBean;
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
				refno = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_REF_NO_BANK_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else if (sPaymentMode.equals("C")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				//refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_CASH_FEEDER, String.class);
				refno = sVoucherNo;
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_REF_NO_CASH_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		} else if (sPaymentMode.equals("A")) {
			if ("C0001".equalsIgnoreCase(sCompanyCode)) {
				//refno = jdbcTemplate.queryForObject(CashBankReceiptQueryUtil.GET_REF_NO_AGENT_FEEDER, String.class);
				refno = sVoucherNo;
			} else if (lOwnersCompany.contains(sCompanyCode)) {
				refno = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_REF_NO_AGENT_OWNERS, String.class);
			} else {
				refno = sVoucherNo;
			}
		}

		return refno;
	}

	private boolean saveCashBankReceiptInvoiceDetail(RemittancePaidDetailBean objCashBankReceiptDetailBean, String sReceiptCode) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			List<RPInvoiceAllocationBean> lcbInvoiceDtl = objCashBankReceiptDetailBean.getCbInvoiceDtl();
			if(lcbInvoiceDtl != null){
				for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : lcbInvoiceDtl) {
					
					String amt=objCBInvoiceAllocationBean.getInvoiceNo();
					String finalstring="";
				    String[] amtarr = amt.split("/");
					finalstring = (amtarr[0]);
					objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
					jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST,
							new Object[] { sReceiptCode, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
									objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
									objCashBankReceiptDetailBean.getSubAccountCode(),"",userDetails.getUserId()});
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Receipt Invoice Detail Records!", e);
		}

		return isSuccess;
	}

	
	private boolean saveCashBankReceiptInvoiceDetailDraft(RemittancePaidDetailBean objCashBankReceiptDetailBean, String sReceiptCode) {
		boolean isSuccess = false;
		try {

			List<RPInvoiceAllocationBean> lcbInvoiceDtl = objCashBankReceiptDetailBean.getCbInvoiceDtl();
			if(lcbInvoiceDtl != null){
				for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : lcbInvoiceDtl) {
					
					String amt=objCBInvoiceAllocationBean.getInvoiceNo();
					String finalstring="";
				
						String[] amtarr = amt.split("/");
						finalstring = (amtarr[0]);
						objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
					jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST_DRAFT,
							new Object[] { sReceiptCode, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
									objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
									objCashBankReceiptDetailBean.getSubAccountCode(),""});
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Receipt Invoice Detail Records!", e);
		}

		return isSuccess;
	}
	private boolean saveCashBankReceiptDebitHeaderProcedureCall(RemittancePaidListBean objCashBankReceiptListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			
			if(objCashBankReceiptListBean.getBankAcc().equalsIgnoreCase("VGFS0002")){
				objCashBankReceiptListBean.setAccountName("20010001");
				objCashBankReceiptListBean.setSubAccountCode("VGFS0002");
			}
			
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
			objGeneralLedgerProcedureBean.setLocalAmount(objCashBankReceiptListBean.getLocalAmount());

		/**
		 * select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?)
		 */
			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_DN, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0,objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),0.0,objGeneralLedgerProcedureBean.getLocalAmount()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (DataAccessException e) {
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
	private boolean saveCashBankReceiptDetail(RemittancePaidListBean objCashBankReceiptListBean, String userId , String recDate) {
		boolean flagCBRcptDet = false;
		// code added for inter-company transaction
		int iCounter = 0;
		int slNo  = 0;
		String sCompanyCode = "";
		boolean isInterCompanyTransaction = false;
		List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
		try {

			List<RemittancePaidDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				RemittancePaidDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				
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
			 
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCBRListDetailBean.getCompanyCode() });
					for (Map row : rowsdata) {
						creditaccount=String.valueOf(row.get("account_head"));
						creditnarration=String.valueOf(row.get("intra_name"));
					}
					
					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCashBankReceiptListBean.getCompanyCode() });
					for (Map row : rowsdata1) {
						debitaccount=String.valueOf(row.get("account_head"));
						debitnarration=String.valueOf(row.get("intra_name"));
					}
					
					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objCBRListDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objCBRListDetailBean.getExgRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION  +" - "+creditnarration);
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
					objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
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
//				saveCashBankReceiptInvoiceDetail(objCBRListDetailBean, objCashBankReceiptListBean.getVoucherNo());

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
											journalRefNo });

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
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode() });

						iJvDtlCount++;
					}

					// updating cashbank hdr table- for relating jv.no

					jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { journalNumber, objCashBankReceiptListBean.getVoucherNo() });
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_remittance_paid(?)", 
					new Object[] { objCashBankReceiptListBean.getVoucherNo() });
			
		} catch (Exception e) {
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

	private boolean insertCashBankReceiptDetail(RemittancePaidListBean objCashBankReceiptListBean, RemittancePaidDetailBean objCBRcptDetailBean, String userId) {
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
			
			int iRcptDtl = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_DTL,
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

// if (!locCode.equalsIgnoreCase("DU")) {
//					
//					if ("SI".equals(locCode.toUpperCase())) {
//						String receipt = receiptDateyear.substring(2);
//						sVNYear =  "GSIBR" + receipt + "%";
//						sVNLocn = "GSIBR";
//						sVNstartingNo =  "GSIBR" + receipt + "00001";
//						System.out.println(sVNYear);
//						System.out.println(sVNLocn);
//						System.out.println(sVNstartingNo);
//						
//					} else if ("MA".equals(locCode.toUpperCase())){
//						String receipt = receiptDateyear.substring(2);
//						sVNYear =  "GMABR" + receipt + "%";
//						sVNLocn = "GMABR";
//						sVNstartingNo =  "GMABR" + receipt + "00001";
//						System.out.println(sVNYear);
//						System.out.println(sVNLocn);
//						System.out.println(sVNstartingNo);	
//					}
//					
//					//SIBP16
//					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittanceRcptQueryUtil.AUTOGEN_FOR_SING_MALAYSIA,
//							new Object[] {sVNstartingNo, sVNLocn, sVNYear });
//					for (Map row : rows) {
//						voucherNo = (String) row.get("VOUCHER_NO");
//					}
//				 }
				
//else {
	
	if(locCode.equalsIgnoreCase("DU")){
		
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
		
	}else if(locCode.equalsIgnoreCase("SI")){
		
		String receipt = receiptDateyear.substring(2);
		sVNYear =  "SABP" + receipt + "%";
		sVNLocn = "SABP";
		sVNstartingNo =  "SABP" + receipt + "00001";
		System.out.println(sVNYear);
		System.out.println(sVNLocn);
		System.out.println(sVNstartingNo);
	
	List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SINGAPORE,
			new Object[] {sVNstartingNo, sVNLocn, sVNYear });
	for (Map row : rows) {
		voucherNo = (String) row.get("VOUCHER_NO");
	}
	
	}
else if(locCode.equalsIgnoreCase("CH")){
		
		String receipt = receiptDateyear.substring(2);
		sVNYear =  "CABP" + receipt + "%";
		sVNLocn = "CABP";
		sVNstartingNo =  "CABP" + receipt + "00001";
		System.out.println(sVNYear);
		System.out.println(sVNLocn);
		System.out.println(sVNstartingNo);
	
	List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SINGAPORE,
			new Object[] {sVNstartingNo, sVNLocn, sVNYear });
	for (Map row : rows) {
		voucherNo = (String) row.get("VOUCHER_NO");
	}
	
	}
						
//				}
				
				
			}
			else if (pmtType.equals("C")) {
				
/*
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
									
									List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittanceRcptQueryUtil.AUTOGEN_FOR_SING_MALAYSIA,
											new Object[] {sVNstartingNo, sVNLocn, sVNYear });
									for (Map row : rows) {
										voucherNo = (String) row.get("VOUCHER_NO");
									}
								 }*/

//			 else {
				
				if(locCode.equalsIgnoreCase("DU")){
					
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
				
				}else if(locCode.equalsIgnoreCase("SI")){
					
					String receipt = receiptDateyear.substring(2);
					sVNYear =  "SACP" + receipt + "%";
					sVNLocn = "SACP";
					sVNstartingNo =  "SACP" + receipt + "00001";
					System.out.println(sVNYear);
					System.out.println(sVNLocn);
					System.out.println(sVNstartingNo);
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SINGAPORE,
						new Object[] {sVNstartingNo, sVNLocn, sVNYear });
				for (Map row : rows) {
					voucherNo = (String) row.get("VOUCHER_NO");
				}
				
				}
else if(locCode.equalsIgnoreCase("CH")){
					
					String receipt = receiptDateyear.substring(2);
					sVNYear =  "CACP" + receipt + "%";
					sVNLocn = "CACP";
					sVNstartingNo =  "CACP" + receipt + "00001";
					System.out.println(sVNYear);
					System.out.println(sVNLocn);
					System.out.println(sVNstartingNo);
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_SINGAPORE,
						new Object[] {sVNstartingNo, sVNLocn, sVNYear });
				for (Map row : rows) {
					voucherNo = (String) row.get("VOUCHER_NO");
				}
				
				}

					
//				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Payment Voucher Number", e);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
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
			//LOGGER.error("Error in Generate Voucher No", e);
			throw new CustomException("Error in Get Currency List");
		}
		return voucherNo;
	}

	public String getlocationName(String compCode) throws CustomException {
		String locnName = "";
		try {
			List<Map<String, Object>> locationRows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.sGetLocation, new Object[] { compCode });
			for (Map row : locationRows) {
				locnName = (String) row.get("location");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Currency List", e);
			throw new CustomException("Error in Get Currency List");
		}
		return locnName;
	}

	@Override
	public List<RemittancePaidListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId) {
		List<RemittancePaidListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_HDR_LIST, new Object[] {userId},
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3630","remittance_paid_hdr","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	@Override
	public List<RemittancePaidListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId) {
		List<RemittancePaidListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_ALL_LIST, new Object[] {userId},
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	
	@Override
	public List<RemittancePaidListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String voucherNo) {
		List<RemittancePaidListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_SEARCH_LIST, new Object[] {userId,voucherNo},
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}


	@Override                            
	public List<RemittancePaidListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId) {
		List<RemittancePaidListBean> lCBRcptHdrList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_HDR_LIST_DRAFT, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}
	@Override
	public List<RemittancePaidListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId) {
		List<RemittancePaidListBean> lCBRcptHdrList = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
//				--- MALAYSIA - TO VIEW ALL RECORDS FROM VENDOR AGENT MAPPING RECORDS VGLO0006- 23/04/2019 - GOPI SIR
				lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY_MALAYSIA, new Object[] { formCode,userId},
						new BeanPropertyRowMapper<>(RemittancePaidListBean.class));
	
			}
			else if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028")) {
			lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST_ONLY, new Object[] { formCode, userId,userId ,userId},
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));
			}else {
				lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CASHBANK_RCPT_AGENCY_LIST, new Object[] { formCode, userId },
						new BeanPropertyRowMapper<>(RemittancePaidListBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lCBRcptHdrList;
	}

	@Override
	public boolean deleteCashBankReceiptData(String voucherNo) {
		boolean isDeleted = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_HDR_TEMP, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));
			deleteCBReceiptHeaderProcedureCall(objCashBankReceiptListBean);
			/*int i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_DTL, new Object[] { voucherNo });
			i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL, new Object[] { voucherNo });
			i = jdbcTemplate.update(CashBankReceiptQueryUtil.DELETE_CASHBANK_RCPT_HDR, new Object[] { voucherNo });*/
			
			
			
			int i = jdbcTemplate.update(RemittancePaidQueryUtil.DELETE_CASHBANK_RCPT_DTL_TEMP, new Object[] { voucherNo });
//			i = jdbcTemplate.update(RemittancePaidQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL_TEMP, new Object[] { voucherNo });
			i = jdbcTemplate.update(RemittancePaidQueryUtil.DELETE_CASHBANK_RCPT_HDR_TEMP, new Object[] { voucherNo });
			if (i != 0)
				isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in delete Cash Bank Receipt list", e);
		}
		return isDeleted;
	}

	@Override
	public RemittancePaidListBean getReceiptVoucherDetailforEdit(String draftNo) {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_HDR, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			List<SelectivityBean> lCashBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankReceiptListBean.getPaymentMode()))
				lCashBankAcctList = jdbcTemplate.query(RemittancePaidQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lCashBankAcctList = jdbcTemplate.query(RemittancePaidQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			objCashBankReceiptListBean.setlCashBankAccountList(lCashBankAcctList);

			List<RemittancePaidDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getReceiptVoucherDetailList(draftNo);
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objCashBankReceiptListBean;
	}


	public List<RemittancePaidDetailBean> getReceiptVoucherDetailList(String sVoucherNo) throws CustomException {
		List<RemittancePaidDetailBean> dtlDataList = new ArrayList<>();
		List<RPInvoiceAllocationBean> pendingList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_DTL, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidDetailBean.class));
			int i = 0;
			for(RemittancePaidDetailBean obj : dtlDataList){
				i++;
				pendingList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { sVoucherNo },
						new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
				obj.setCbInvoiceDtl(pendingList);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Detail list", e);
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}
	
	

	@Override
	public RemittancePaidListBean getReceiptHdrforEdit(String draftNo) {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_HDR_TEMP, new Object[] { draftNo },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			List<SelectivityBean> lCashBankAcctList = new ArrayList<>();
			if ("B".equalsIgnoreCase(objCashBankReceiptListBean.getPaymentMode()))
				lCashBankAcctList = jdbcTemplate.query(RemittancePaidQueryUtil.bankAccountDub, new Object[] { AccountsConstants.BANK_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lCashBankAcctList = jdbcTemplate.query(RemittancePaidQueryUtil.cashAccountDub, new Object[] { AccountsConstants.CASH_SG },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			objCashBankReceiptListBean.setlCashBankAccountList(lCashBankAcctList);
			objCashBankReceiptListBean.setFiles(fetchFileName(draftNo));
			List<RemittancePaidDetailBean> lDetailList = new ArrayList<>();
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
	
	public List<RemittancePaidDetailBean> getReceiptDraftDetailList(String sVoucherNo) throws CustomException {
		List<RemittancePaidDetailBean> dtlDataList = new ArrayList<>();
		List<RPInvoiceAllocationBean> pendingList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dtlDataList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_DTL_TEMP_NEW, new Object[] { sVoucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidDetailBean.class));
			int i = 0;
//			for(RemittancePaidDetailBean obj : dtlDataList){
//				i++;
//				pendingList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL_TEMP_NEW, new Object[] { sVoucherNo,obj.getSubAccountCode(),obj.getCurrency(),obj.getAcctName() },
//						new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
//				obj.setCbInvoiceDtl(pendingList);
//			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Detail list", e);
			throw new CustomException("Error in Get Detail list");
		}
		return dtlDataList;
	}
	
	
	@Override
	public boolean updateCashBankReceiptData(RemittancePaidListBean objCashBankReceiptListBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		try {

			jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_CBRECEIPT_HDR_TEMP,
					new Object[] { objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
							objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
							objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(),
							objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
							objCashBankReceiptListBean.getNarration(), objCashBankReceiptListBean.getCompanyCode(),
							objCashBankReceiptListBean.getReceivedFrom(), userDetails.getUserId(), objCashBankReceiptListBean.getDraftNo()

			});
			int iCBRDtl = jdbcTemplate.update(RemittancePaidQueryUtil.DELETE_CASHBANK_RCPT_DTL_TEMP,
					new Object[] { objCashBankReceiptListBean.getDraftNo() });
			jdbcTemplate.update(RemittancePaidQueryUtil.DELETE_PENDING,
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

	private boolean deleteCBReceiptHeaderProcedureCall(RemittancePaidListBean objCashBankReceiptListBean) {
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
	public RemittancePaidResultBean getCompanyListWithUser(String userId, String companyCode) {
		List<RemittancePaidListBean> lCBRcptHdrList = new ArrayList<>();
		RemittancePaidResultBean resultBean = new RemittancePaidResultBean();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lCBRcptHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_COMPANY_LIST_WITH_USER, new Object[] { userId },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));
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

			lIACustomerList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CUSTOMER_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIACustomerList;
	}

	@Override
	public List<SelectivityBean> getIAReceiptList(String sCustomerCode) {
		List<SelectivityBean> lIAReceiptList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			if (sCustomerCode.isEmpty() || sCustomerCode == null)
				lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST,
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			else
				lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER, new Object[] { sCustomerCode },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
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
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY_AGENT,new Object[] { scompanyCode ,userDetails.getUserId()},
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_AGENT, new Object[] { sCustomerCode ,scompanyCode,userDetails.getUserId() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}else{
				if (sCustomerCode.isEmpty() || sCustomerCode == null)
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY,new Object[] { scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY, new Object[] { sCustomerCode ,scompanyCode },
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
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY_AGENT,new Object[] { scompanyCode ,userDetails.getUserId()},
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_AGENT, new Object[] { sCustomerCode ,scompanyCode,userDetails.getUserId() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}else{
				if (sCustomerCode.isEmpty() || sCustomerCode == null)
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_COMPANY,new Object[] { scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				else
					lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ADVANCE_RECEIPT_LIST_WITH_CUSTOMER_AND_COMPANY_PROFORMA, new Object[] { sCustomerCode ,scompanyCode },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIAReceiptList;
	}
	
	
	@Override
	public RPInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode,String sCustomerCode,String sCompanyCode) {
		double dAdvanceAmount = 0.0,dAdvanceAmountTC=0.0;
		String sCurrencyCode="",accountCode = "";
		RPInvoiceAllocationBean objCBInvoiceAllocationBean = new RPInvoiceAllocationBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_TEMP_ADV_AMOUNT_PROFORMA, new Object[] { sReceiptCode,sCustomerCode,sCompanyCode });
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
	public RPInvoiceAllocationBean getAdvanceAmount(String sReceiptCode,String sCustomerCode,String sCompanyCode) {
		double dAdvanceAmount = 0.0,dAdvanceAmountTC=0.0;
		String sCurrencyCode="",accountCode = "";
		RPInvoiceAllocationBean objCBInvoiceAllocationBean = new RPInvoiceAllocationBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_TEMP_ADV_AMOUNT, new Object[] { sReceiptCode,sCustomerCode,sCompanyCode });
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
	public List<RPInvoiceAllocationBean> getPendingInvoices(String sCustomerCode) {
		List<RPInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String sCompanyCode = userDetails.getCompanyCode();

			jdbcTemplate = new JdbcTemplate(dataSource);
			if (!sCustomerCode.isEmpty() || sCustomerCode != null){
				if(sCompanyCode.equalsIgnoreCase("C0001")){
					lPendingInvoiceList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
				}
				else{
					lPendingInvoiceList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA_OTHER_THAN_DUBAI,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}

	@Override
	public List<RPInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String sCompanyCode) {
		List<RPInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		String query="";
		try {

		        	if(!sCustomerCode.isEmpty() || sCustomerCode != null)
					lPendingInvoiceList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_PENDING_INVOICE_LIST_CONTRA,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}
	

	@Override
	public List<RPInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String sCompanyCode) {
		List<RPInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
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
					new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
			
			System.out.println("QUERY select * from vw_pending_proforma_inv_receipts_agent('"+ sCompanyCode +"','"+ sCustomerCode +"') where (pol in ("+portList+") or pod in ("+portList+"))");
		}else{
					lPendingInvoiceList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_PENDING_PROFORMA_INVOICE_LIST,
							new Object[] { sCompanyCode,sCustomerCode},
							new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
		}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lPendingInvoiceList;
	}

	@Override
	public boolean allocateInvoice(RemittancePaidResultBean objCashBankReceiptResultBean) {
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
			boolean noJv = true;
			String sCurrencynew="";
			double dExchangeRatenew=0.0;
			String sRefNonew="";
			String narration ="";
			double tcAmountnew=0.0;
			double bcAmountnew=0.0;
			String jvno =""; 
			String companyCodeHdr = jdbcTemplate.queryForObject("SELECT distinct company FROM CASHBANK_RECEIPT_DTL where voucher_no=? and acct_head in ('20040001','20020002','20020006')"
					, new Object[] { objCashBankReceiptResultBean.getsReceiptCode() }, String.class);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			System.out.println("Alloted User===> "+createdBy);
			
			    String queryforjvref="";

		
			// create JV 
		
						String journalNumber = generateJournalVoucherNumber(companyCodeHdr);
			              System.out.println("System Generated JV - Allocation Sysout ==>"+journalNumber);

						String sRefNoNew = getRefernceNoEx(companyCodeHdr, journalNumber);

						 DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
						 Date dateobj = new Date();
						 String journalDate = df.format(dateobj);
						 
						  iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
									new Object[] { journalNumber,journalDate, "System Generated JV for Advance Allocation-"+objCashBankReceiptResultBean.getsReceiptCode(), userDetails.getUserId(),
											companyCodeHdr, sRefNoNew });
						
						 System.out.println("Allocated Amount==> "+objCashBankReceiptResultBean.getAllocationAmount());
						 System.out.println("Balance Amount==> "+objCashBankReceiptResultBean.getBalanceAmount());
				            queryforjvref="select jvref from CB_RECEIPT_INVOICE_DTL where RECEIPT_VOUCHER_NO ='"+objCashBankReceiptResultBean.getsReceiptCode()+"'";

	jvno=journalNumber;


						 
			for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST_ADV_ALLOCATION,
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
				
				 System.out.println("Allocated Invoice--> "+ sInvoiceNo+"  Allocated Receipts ---> "+ objCashBankReceiptResultBean.getsReceiptCode());
	            String sCurrency="";
			    double dExchangeRate=0.0;
			  String sRefNo="";
			
			 
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_SUB_ACCOUNT_CURRENCY_EXRATE, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),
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
					String allotedinv = jdbcTemplate.queryForObject("select invoice from cb_receipt_invoice_dtl where receipt_voucher_no =?",
							new Object[] { objCashBankReceiptResultBean.getsReceiptCode() }, String.class);

					if (!allotedinv.isEmpty() || !allotedinv.equalsIgnoreCase("")) {
						jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), "", 0, ExchangeLossTC,
								ExchangeLossBC, payer, objCashBankReceiptResultBean.getAccountCode(), userDetails.getUserId() });
					}
				}
		
			
			// Debit Entry for Trade Debtors
						int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.TRADE_DEBTORS_AH,
								sCurrency, dExchangeRate, 0.0, objCBInvoiceAllocationBean.getPaidTCAmount(), "Allocation of Invoices / "+objCBInvoiceAllocationBean.getInvoiceNo(), 
								AccountsConstants.TRADE_DEBTORS_SG, 0,  objCBInvoiceAllocationBean.getPaidBCAmount(), slno,
								payer, companyCodeHdr, sRefNoNew });
						slno++;
						if(ExchangeLossBC < 0.0){
						// Credit Entry for TRADE CREDITORS
						iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.Exchange_GAIN_AH, sCurrency,
								dExchangeRate, ExchangeLossTC, 0.0,"Exchange Gain", AccountsConstants.Exchange_GAIN_SG, ExchangeLossBC, 0.0, slno,
								null, companyCodeHdr, sRefNoNew });
						}
						else if(ExchangeLossBC > 0.0){
							// Debit Entry for TRADE CREDITORS
							iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber, AccountsConstants.Exchange_LOSS_AH, sCurrency,
									dExchangeRate,-ExchangeLossTC, 0.0, "Exchange Loss", AccountsConstants.Exchange_LOSS_SG, -ExchangeLossBC, 0.0, slno,
									null, companyCodeHdr, sRefNoNew });
							}
						slno++;
						
			//if(objCashBankReceiptResultBean.getAccountCode() == "20020006"){
				count = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_CONTRA_ENTRY_CBR_,new Object[] {receipt},Integer.class);
				if(count == 0)
					jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_CONTRA_ENTRY_CBR_ID_ADDED,
						new Object[] { contraNo,payer,receipt,userDetails.getUserId() });
//			}	
				
				
			isSuccess = true;
		
			} 
			//Newly added ///
			 String subgroup="";
			  String accountcode="";
				
		List<Map<String, Object>> RowData17 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_SUB_ACCOUNT_CURRENCY_EXRATE_NEW, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),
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
	slno++;

	int iTemp = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_AUTO_JV_ADVANCE_RECONCILATION, new Object[] { journalNumber,accountcode, sCurrencynew,
			dExchangeRatenew, objCashBankReceiptResultBean.getAllocationTCAmt(), 0.0, narration, subgroup,  objCashBankReceiptResultBean.getAllocationAmount(), 0.0,slno,
			objCashBankReceiptResultBean.getCustomerCode(), companyCodeHdr, sRefNonew });
	
		
		}catch (DataAccessException | CustomException e) {
				isSuccess = false;
				//LOGGER.error("Error in Reconcile List", e);
			}

			return isSuccess;
		}
	
	@Override
	public boolean allocateProformaInvoice(RemittancePaidResultBean objCashBankReceiptResultBean) {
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
		

						 
			for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST_PROFOMA_ALLOCATION,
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
			
			 
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_SUB_ACCOUNT_CURRENCY_EXRATE, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(),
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
						jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST_PROFOMA_ALLOCATION_LIST, new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), "", 0, ExchangeLossTC,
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
						sJVYearWithLike = "MSIJV" + sCurrentYear + "%";
						sJVYear = "MSIJV" + sCurrentYear;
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
	public String createIntraJv(RemittancePaidResultBean objCashBankReceiptResultBean,String sCurrency,double dExchangeRate){
		String journalNumber="";
		String journalRefNo ="";
		try{
			
			// get jvno and voucher_dt
			
			RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();

			objCashBankReceiptListBean = getReceiptVoucherDetailforEdit(objCashBankReceiptResultBean.getsReceiptCode());
			String sJvNO = objCashBankReceiptListBean.getJvNo();

			if (sJvNO != null && sJvNO != "") {
			journalNumber=sJvNO;
			// get journal ref no.
			List<Map<String, Object>> RowData1 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_JOURNAL_REF_NO, new Object[] {sJvNO});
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
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_ACCOUNT_INTRA, 
					new Object[] {objCashBankReceiptResultBean.getInvcompanyCode() });
			for (Map row : rowsdata) {
				debitaccount=String.valueOf(row.get("account_head"));
				debitnarration=String.valueOf(row.get("intra_name"));
			}
			
			List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_ACCOUNT_INTRA, new Object[] {objCashBankReceiptResultBean.getCompanyCode()});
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
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode() });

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
	public String reverseReceipt(RemittancePaidListBean voucherBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_RECEIPT_STATUS, new Object[] { voucherBean.getVoucherNo() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("REVERSEBR");
			}

			if ("N".equalsIgnoreCase(sReceiptStatus)) {
				reverseReceiptRecord(voucherBean);
				sMessage = "Receipt reversed sucessfully";
			} else {
				sMessage = "Receipt is already reversed !..";
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reverse receipt List", e);
		}
		return sMessage;
	}

	private void reverseReceiptRecord(RemittancePaidListBean voucherBean) {
		try {
			String recptNo ="";
			jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_CBRECEIPT_HDR_STATUS, new Object[] { voucherBean.getVoucherNo() });
			RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();

			objCashBankReceiptListBean = getReceiptVoucherDetailforEdit(voucherBean.getVoucherNo());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			if(voucherBean.getVoucherNo().startsWith("AR")){
				RemittancePaidResultBean objCashBankReceiptResultBean = ReverseAgentReceiptHdr(objCashBankReceiptListBean, userId,
						objCashBankReceiptListBean.getCompanyCode(),voucherBean);
				String sJvNO = objCashBankReceiptListBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO,voucherBean);
					jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}
				jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_ACTUALNO_CASHBANK_HDR,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), voucherBean.getVoucherNo() });
				recptNo = objCashBankReceiptResultBean.getsReceiptCode();
			}else{
				RemittancePaidResultBean objCashBankReceiptResultBean = ReverseCashBankReceiptHdr(objCashBankReceiptListBean, userId,
						objCashBankReceiptListBean.getCompanyCode(),voucherBean);
				String sJvNO = objCashBankReceiptListBean.getJvNo();
				String newJVNo = "";
				if (sJvNO != null && sJvNO != "") {
					newJVNo = ReverseJV(sJvNO, voucherBean);
					jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
							new Object[] { newJVNo, objCashBankReceiptResultBean.getsReceiptCode() });
				}
				jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_ACTUALNO_CASHBANK_HDR,
						new Object[] { objCashBankReceiptResultBean.getsReceiptCode(), voucherBean.getVoucherNo() });
				recptNo = objCashBankReceiptResultBean.getsReceiptCode();
			}
			
			jdbcTemplate.update(RemittancePaidQueryUtil.DELETE_CASHBANK_RCPT_INV_DTL, new Object[] { voucherBean.getVoucherNo() });
			FileCopyThread( voucherBean.getVoucherNo() ,recptNo);
		} catch (DataAccessException | CustomException e) {
			//LOGGER.error("Error in Get Currency List", e);
		}
	}

	private String ReverseJV(String sJvNO, RemittancePaidListBean voucherBean) {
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
					"REVERSE FOR " + sJvNO, userId, objJournalVoucher.getCompany(), sJournalRefNo });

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
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), sJournalRefNo,objJournalVoucherBean.getAssetCode() });

				iJvDtlCount++;
			}
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return journalNumber;
	}

	public RemittancePaidResultBean ReverseCashBankReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode, RemittancePaidListBean voucherBean)
			throws CustomException {
		boolean success = false;
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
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
//			jdbcTemplate.update(RemittanceRcptQueryUtil.SAVE_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
//					voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
//					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
//					objCashBankReceiptListBean.getNarration()+"_Reversal", userId, objCashBankReceiptListBean.getChequeNO(),
//					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
//					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
//					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
//					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());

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

	public RemittancePaidResultBean ReverseAgentReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode, RemittancePaidListBean voucherBean)
			throws CustomException {
		boolean success = false;
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
		try {
			String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
			locationName = locationName.substring(0, 2);
			String voucherNo = getAgencyVoucherNo_new(voucherBean.getCbReceiptDate());
			String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), voucherNo);
			objCashBankReceiptListBean.setVoucherNo(voucherNo);
			objCashBankReceiptListBean.setRefNo(refNo);
			objCashBankReceiptListBean.setTcAmountHdr(-objCashBankReceiptListBean.getTcAmountHdr());
			objCashBankReceiptListBean.setBcAmountHdr(-objCashBankReceiptListBean.getBcAmountHdr());
			//Date date = new Date();
			//String sysdate= new SimpleDateFormat("dd-MM-yyyy").format(date);
			objCashBankReceiptListBean.setCbReceiptDate(voucherBean.getCbReceiptDate());
//			jdbcTemplate.update(RemittanceRcptQueryUtil.SAVE_CASHBANK_RECEIPT_HDR, objCashBankReceiptListBean.getVoucherNo(),objCashBankReceiptListBean.getVoucherNew(),
//					voucherBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
//					objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
//					objCashBankReceiptListBean.getNarration()+"_Reversal", userId, objCashBankReceiptListBean.getChequeNO(),
//					objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
//					objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
//					objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
//					objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo());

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
	
	
	private boolean saveCashBankReceiptReverseDebitHeaderProcedureCall(RemittancePaidListBean objCashBankReceiptListBean, RemittancePaidListBean voucherBean) {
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

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(),0,"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {			
				
		}

		return isSuccess;
	}
	
	private boolean saveCashBankReverseReceiptDetail(RemittancePaidListBean objCashBankReceiptListBean) {
		boolean flagCBRcptDet = false;
		try {

			List<RemittancePaidDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				RemittancePaidDetailBean objCBRcptDetailBean = lcbRcptBankDetailList.get(i);

//				jdbcTemplate
//						.update(RemittanceRcptQueryUtil.SAVE_CASHBANK_RECEIPT_DTL,
//								new Object[] { objCashBankReceiptListBean.getVoucherNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean
//										.getShortDetail(), objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(),
//						objCBRcptDetailBean.getCurrency(), objCBRcptDetailBean.getExgRate(), -objCBRcptDetailBean.getTcamount(),
//						-objCBRcptDetailBean.getBcamount(), objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(),
//						objCBRcptDetailBean.getVoyageCode(), objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(),
//						objCBRcptDetailBean.getSiNo(), objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(),
//						objCBRcptDetailBean.getPortCode(), objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(),
//						objCBRcptDetailBean.getCustomerCode(), objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(),
//						objCBRcptDetailBean.getCompanyCode(), objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(),
//						objCBRcptDetailBean.getQuantityFO(), objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCashBankReceiptListBean.getJvNo()});

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}

	@Override
	public RemittancePaidListBean getAgencyReceiptVoucherDetailforView(String voucherNo) {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_AGENT_RECEIPT_VIEW_HDR, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<RemittancePaidDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				RemittancePaidDetailBean objCashBankReceiptDetailBean = new RemittancePaidDetailBean();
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

			List<RPInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (RemittancePaidDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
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
	public RemittancePaidListBean getReceiptVoucherforView(String voucherNo) throws DataAccessException {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0,dTotalLocalAmount=0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_HDR,
					new Object[] { voucherNo }, new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<RemittancePaidDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
//			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {
//
//				RemittancePaidDetailBean objCashBankReceiptDetailBean = new RemittancePaidDetailBean();
//				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
//				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
//				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
//				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
//				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
//				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
//				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
//				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
//				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
//				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
//				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
//				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
//				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
//				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
//				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
//				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
//				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
//				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
//				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
//				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
//				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
//				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
//				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
//				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
//				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
//				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());
//
//				lDetailList.add(objCashBankReceiptDetailBean);
//			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<RPInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (RemittancePaidDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
				dTotalLocalAmount = dTotalLocalAmount + objCashBankReceiptDetailBean.getLocalAmount();

			}

//			lInvoiceDtlList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
//					new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(dTotalBcAmount);
			objCashBankReceiptListBean.setTotalTcAmount(dTotalTcAmount);
			objCashBankReceiptListBean.setTotalLocalAmount(dTotalLocalAmount);

			objCashBankReceiptListBean.setFiles(fetchFileName(voucherNo));;
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}

	@Override
	public RemittancePaidListBean getReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2,String voucherNo3) {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		String sJvno = "";
		String datesin = "";
		String companysin="";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_HDR,
					new Object[] { voucherNo }, new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			objCashBankReceiptListBean.getCbReceiptDate();
			companysin = objCashBankReceiptListBean.getCompanyCode();
			List<RemittancePaidDetailBean> lDetailList = new ArrayList<>();
			
				lDetailList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT, new Object[] { voucherNo ,voucherNo1, voucherNo2,voucherNo3  },
						new BeanPropertyRowMapper<>(RemittancePaidDetailBean.class));
			
//			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
////			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
//					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
//			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {
//
//				RemittancePaidDetailBean objCashBankReceiptDetailBean = new RemittancePaidDetailBean();
//				objCashBankReceiptDetailBean.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
//				objCashBankReceiptDetailBean.setAcctName(objJournalVoucherBean.getAccountName());
//				objCashBankReceiptDetailBean.setCurrency(objJournalVoucherBean.getCurrency());
//				objCashBankReceiptDetailBean.setExgRate(objJournalVoucherBean.getExchangeRate());
//				objCashBankReceiptDetailBean.setTcamount(objJournalVoucherBean.getTcDebitAmount() - objJournalVoucherBean.getTcCreditAmount());
//				objCashBankReceiptDetailBean.setShortDetail(objJournalVoucherBean.getNarration());
//				objCashBankReceiptDetailBean.setDepartmentCode(objJournalVoucherBean.getDepartmentCode());
//				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getVoyageCode());
//				objCashBankReceiptDetailBean.setVesselCode(objJournalVoucherBean.getVesselCode());
//				objCashBankReceiptDetailBean.setSectorCode(objJournalVoucherBean.getSectorCode());
//				objCashBankReceiptDetailBean.setSubgroupcode(objJournalVoucherBean.getSubGroupAccount());
//				objCashBankReceiptDetailBean.setBcamount(objJournalVoucherBean.getBcDebitAmount() - objJournalVoucherBean.getBcCreditAmount());
//				objCashBankReceiptDetailBean.setSubAccountCode(objJournalVoucherBean.getSubAccountCode());
//				objCashBankReceiptDetailBean.setEmployeeCode(objJournalVoucherBean.getEmployeeCode());
//				objCashBankReceiptDetailBean.setPortCode(objJournalVoucherBean.getPortCode());
//				objCashBankReceiptDetailBean.setAgentCode(objJournalVoucherBean.getAgentCode());
//				objCashBankReceiptDetailBean.setCountryCode(objJournalVoucherBean.getCountryCode());
//				objCashBankReceiptDetailBean.setCustomerCode(objJournalVoucherBean.getCustomerCode());
//				objCashBankReceiptDetailBean.setSupplierCode(objJournalVoucherBean.getSupplierCode());
//				objCashBankReceiptDetailBean.setDesignationCode(objJournalVoucherBean.getDesignationCode());
//				objCashBankReceiptDetailBean.setCompanyCode(objJournalVoucherBean.getCompanyCode());
//				objCashBankReceiptDetailBean.setCostCenter(objJournalVoucherBean.getCostCenter());
//				objCashBankReceiptDetailBean.setQuantityGO(objJournalVoucherBean.getQuantityGO());
//				objCashBankReceiptDetailBean.setQuantityFO(objJournalVoucherBean.getQuantityFO());
//				objCashBankReceiptDetailBean.setPortSequence(objJournalVoucherBean.getPortSequence());
//				objCashBankReceiptDetailBean.setCompanyName(objJournalVoucherBean.getCompanyName());
//
//				lDetailList.add(objCashBankReceiptDetailBean);
//			}
			objCashBankReceiptListBean.setCshBankDetail(lDetailList);

			List<RPInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (RemittancePaidDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

//			lInvoiceDtlList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
//					new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
//			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(Math.round(dTotalBcAmount * 100.0) / 100.0);
			objCashBankReceiptListBean.setTotalTcAmount(Math.round(dTotalTcAmount * 100.0) / 100.0);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}

	@Override
	public RemittancePaidListBean getAgencyReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3) {
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		String sJvno = "";
		double dTotalBcAmount = 0.0, dTotalTcAmount = 0.0;
		try {
			objCashBankReceiptListBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_AGENT_RECEIPT_VIEW_HDR, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RemittancePaidListBean.class));

			sJvno = objCashBankReceiptListBean.getJvNo();
			List<RemittancePaidDetailBean> lDetailList = new ArrayList<>();
			lDetailList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_DTL_PRINT, new Object[] { voucherNo,voucherNo1,voucherNo2,voucherNo3 },
					new BeanPropertyRowMapper<>(RemittancePaidDetailBean.class));

			List<JournalVoucherBean> lTempJvDtlList = new ArrayList<>();
			lTempJvDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { sJvno },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			for (JournalVoucherBean objJournalVoucherBean : lTempJvDtlList) {

				RemittancePaidDetailBean objCashBankReceiptDetailBean = new RemittancePaidDetailBean();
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

			List<RPInvoiceAllocationBean> lInvoiceDtlList = new ArrayList<>();

			for (RemittancePaidDetailBean objCashBankReceiptDetailBean : lDetailList) {
				dTotalTcAmount = dTotalTcAmount + objCashBankReceiptDetailBean.getTcamount();
				dTotalBcAmount = dTotalBcAmount + objCashBankReceiptDetailBean.getBcamount();
			}

			lInvoiceDtlList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_RECEIPT_VOUCHER_VIEW_INVOICE_DTL, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(RPInvoiceAllocationBean.class));
			objCashBankReceiptListBean.setCbInvoiceDtl(lInvoiceDtlList);

			objCashBankReceiptListBean.setTotalBcAmount(dTotalBcAmount);
			objCashBankReceiptListBean.setTotalTcAmount(dTotalTcAmount);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Receipt Header Detail ", e);
		}
		return objCashBankReceiptListBean;
	}

	@Override
	public List<ContraEntryBean> getContraEntryList() {
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lContraList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CONTRA_LIST,
					new BeanPropertyRowMapper<>(ContraEntryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lContraList;
	}

	@Override
	public List<SetOffBean> getsetOffList() {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lSetOffList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_SET_OFF_LIST,
					new BeanPropertyRowMapper<>(SetOffBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lSetOffList;
	}
	@Override
	public boolean setOff(RemittancePaidResultBean objCashBankReceiptResultBean) {
		boolean success = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String contraNo = getContraNo();
			System.out.println("contraNo::"+contraNo);
			jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_CONTRA_ENTRY_ID_ADDED_NEW, new Object[] { contraNo, objCashBankReceiptResultBean.getPayerCode(),objCashBankReceiptResultBean.getPayerDisputedRevenue(),"",userDetails.getUserId()});
			for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : objCashBankReceiptResultBean.getlPendingInvoice()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { contraNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId() });

			}
			
			
			
			//shakthi added - As per Sedu advise-Exg Gain/Loss added//
			
			
			int icountergain=0;
			int icounterloss=0;
			int icounter=0;
if(objCashBankReceiptResultBean.getPayerDisputedRevenue() !=0){
				
//		if(objCashBankReceiptResultBean.getPayerDisputedRevenue()>0){
			
			  if(objCashBankReceiptResultBean.getAccountCode().equalsIgnoreCase("70000002")){
			       // GAIN	-- +ve - Gain -> Cr , Td -> Dr
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {"70000002",contraNo,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,"7000",
								"USD",1.0,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),icountergain,userDetails.getCompanyCode(),null,contraNo});
				
				
				icountergain++;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_DEBTORS_AH,contraNo,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.TRADE_DEBTORS_SG,
								"USD",1.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,icountergain,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo});
			
			
		      }else if (objCashBankReceiptResultBean.getAccountCode().equalsIgnoreCase("80000001")){
                       //LOSS	-- Negative - Loss -> Dr , Td -> Cr
			
				icounterloss=0;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_DEBTORS_AH,contraNo,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,AccountsConstants.TRADE_DEBTORS_SG,
								"USD",1.0,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),icounterloss,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo});
				icounterloss++;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {"80000001",contraNo,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,0.0,"8000",
								"USD",1.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,icounterloss,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo});
			
		       }else{
		    	   
		    	   // DISPUTED REVENUE
		    	   
		    	   jdbcTemplate.update(
							RemittancePaidQueryUtil.INSERT_GL,
							new Object[] {AccountsConstants.TRADE_DEBTORS_AH,contraNo,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,AccountsConstants.TRADE_DEBTORS_SG,
									"USD",1.0,0.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),icounter,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo});
					
					
					icounter++;
					jdbcTemplate.update(
							RemittancePaidQueryUtil.INSERT_GL,
							new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,contraNo,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
									"USD",1.0,objCashBankReceiptResultBean.getPayerDisputedRevenue(),0.0,icounter,userDetails.getCompanyCode(),objCashBankReceiptResultBean.getPayerCode(),contraNo});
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


			jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_SETOFF_ENTRY_ID_ADDED, new Object[] { setoffNo,objSetOffBean.getSetOffDate(), objSetOffBean.getPayerCode(),objSetOffBean.getSupplierCode(),objSetOffBean.getPayerDisputedRevenue(),objSetOffBean.getSupplierDisputedRevenue(),objSetOffBean.getAccountCode(),userDetails.getUserId()});

			// allocation done for payer invoices
			
			for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerInvoiceList()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST,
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
			jdbcTemplate.update(
					RemittancePaidQueryUtil.INSERT_GL,
					new Object[] {AccountsConstants.TRADE_DEBTORS_AH,setoffNo,0.0,dPayerTotalAmount,0.0,AccountsConstants.TRADE_DEBTORS_SG,
							"USD",1.0,0.0,dPayerTotalAmount,icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode(),setoffNo});
			
			//debiting the supplier
			if(dSupplierTotalAmount != 0){
				icounter++;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_CREDITORS_AH,setoffNo,dSupplierTotalAmount,0.0,0.0,AccountsConstants.TRADE_CREDITORS_SG,
								"USD",1.0,dSupplierTotalAmount,0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo});
			}
			
			if(objSetOffBean.getPayerDisputedRevenue() != 0){
				icounter++;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,objSetOffBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,objSetOffBean.getPayerDisputedRevenue(),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode(),setoffNo});
			}
			
			if(objSetOffBean.getSupplierDisputedRevenue() != 0){
				icounter++;
				/*jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,0.0,objSetOffBean.getSupplierDisputedRevenue(),0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,0.0,objSetOffBean.getSupplierDisputedRevenue(),icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode()});*/
				
				if(objSetOffBean.getSupplierDisputedRevenue() < 0){
					jdbcTemplate.update(
							RemittancePaidQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getAccountCode(),setoffNo,0.0,-(objSetOffBean.getSupplierDisputedRevenue()),0.0,objSetOffBean.getAccountCode(),
									"USD",1.0,0.0,-(objSetOffBean.getSupplierDisputedRevenue()),icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo});
				}else{
					jdbcTemplate.update(
							RemittancePaidQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getAccountCode(),setoffNo,(objSetOffBean.getSupplierDisputedRevenue()),0.0,0.0,objSetOffBean.getAccountCode(),
									"USD",1.0,(objSetOffBean.getSupplierDisputedRevenue()),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo});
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_SETOFF_NO,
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_SETOFF_NO,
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_CONTRA_NO,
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
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_CUSTOMER_CODE, new Object[] { customerEmptyCell });
		for (Map row : rows) {
			customerCode = (String) row.get("acct_head_code");
		}
		return customerCode;
	}

	@Override
	public List<ContraEntryBean> getContraView(String contraNo) {
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {

			String receipt = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_CONTRA_ENTRY_CBR,new Object[] {contraNo},String.class);
//			if(receipt != null ?? receipt != "")			
				lContraList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CONTRA_DTL_VIEW,new Object[] {contraNo},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
//			else
//				lContraList = jdbcTemplate.query(CashBankReceiptQueryUtil.GET_CONTRA_DTL_VIEW,new Object[] {contraNo},
//						new BeanPropertyRowMapper<>(ContraEntryBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lContraList;
	}

	@Override
	public RemittancePaidResultBean getSetOffView(String setOff) {
		RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
		List<SetOffBean> lSetOffList = new ArrayList<>();
		List<ContraEntryBean> lContraList = new ArrayList<>();

		try {

			objCashBankReceiptResultBean =  jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_SETOFF_HDR,
					new Object[] { setOff }, new BeanPropertyRowMapper<>(RemittancePaidResultBean.class));
			
			lContraList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CONTRA_DTL_VIEW,new Object[] {setOff},
					new BeanPropertyRowMapper<>(ContraEntryBean.class));
			
			lSetOffList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_SETOFF_DTL_VIEW,new Object[] {setOff},
					new BeanPropertyRowMapper<>(SetOffBean.class));
			
			objCashBankReceiptResultBean.setlContraList(lContraList);
			objCashBankReceiptResultBean.setlSetOffList(lSetOffList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return objCashBankReceiptResultBean;
	}

	@Override
	public List<SelectivityBean> getAgentHdrList() {
		List<SelectivityBean> lAgentHdrList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (userDetails.isAgent() || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				lAgentHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_SUPPLIER_FOR_AGENT, new Object[] { userDetails.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else {
				lAgentHdrList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_SUPPLIER_LIST,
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
	public RemittancePaidResultBean addCashBankReceiptHdrDraft(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException {
		boolean success = false;
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
		try {
			if(objCashBankReceiptListBean.getDraftNo() != null && objCashBankReceiptListBean.getDraftNo() != ""){
				success = updateCashBankReceiptData(objCashBankReceiptListBean);
				objResultBean.setSuccess(success);
			}else{
				String locationName = getlocationName(objCashBankReceiptListBean.getCompanyCode());
				locationName = locationName.substring(0, 2);
				//String draftNo = getVoucherNoDraft(objCashBankReceiptListBean.getPaymentMode(), locationName);
				String draftNo = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.DRAFT_VOUCHER, String.class);
				System.out.println("voucherNo::::::::"+draftNo);
				String refNo = getRefernceNo(objCashBankReceiptListBean.getPaymentMode(), objCashBankReceiptListBean.getCompanyCode(), draftNo);
				System.out.println("refNo::::::::"+refNo);
				objCashBankReceiptListBean.setDraftNo(draftNo);
				objCashBankReceiptListBean.setRefNo(refNo);
				int iRcpt = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_CASHBANK_PAID_HDR_TEMP, objCashBankReceiptListBean.getDraftNo(),
						objCashBankReceiptListBean.getCbReceiptDate(), objCashBankReceiptListBean.getPaymentMode(),
						objCashBankReceiptListBean.getAccountName(), objCashBankReceiptListBean.getExchangeRate(),
						objCashBankReceiptListBean.getNarration(), userId, objCashBankReceiptListBean.getChequeNO(),
						objCashBankReceiptListBean.getTcAmountHdr(), objCashBankReceiptListBean.getBcAmountHdr(),
						objCashBankReceiptListBean.getReceivedFrom(), objCashBankReceiptListBean.getChequeDate(),
						objCashBankReceiptListBean.getCompanyCode(), objCashBankReceiptListBean.getSubAccountCode(),
						objCashBankReceiptListBean.getIsAgent(), objCashBankReceiptListBean.getCurrency(), objCashBankReceiptListBean.getRefNo(),"D");
	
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
		} catch (DataAccessException e) {
			//LOGGER.error("Unable to Save!", e);

		}
		return objResultBean;
	}

	private boolean saveCashBankReceiptDetaildraft(RemittancePaidListBean objCashBankReceiptListBean, String userId) {
		boolean flagCBRcptDet = false;
		// code added for inter-company transaction
		int iCounter = 0;
		try {

			List<RemittancePaidDetailBean> lcbRcptBankDetailList = objCashBankReceiptListBean.getCshBankDetail();
			for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
				RemittancePaidDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
				// code added for inter-company transaction
				iCounter++;
				
				flagCBRcptDet = insertCashBankReceiptDetailDraft(objCashBankReceiptListBean, objCBRListDetailBean,userId);
//				saveCashBankReceiptInvoiceDetailDraft(objCBRListDetailBean, objCashBankReceiptListBean.getDraftNo());

			}
	
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
		}

		return flagCBRcptDet;
	}
	
	private boolean insertCashBankReceiptDetailDraft(RemittancePaidListBean objCashBankReceiptListBean, RemittancePaidDetailBean objCBRcptDetailBean, String userId) {
		boolean isFlag = false;
		
		try {
			int iRcptDtl = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_CASHBANK_PAID_DTL_TEMP,
					new Object[] { objCashBankReceiptListBean.getDraftNo(), objCBRcptDetailBean.getAcctName(), objCBRcptDetailBean.getShortDetail(),
							objCashBankReceiptListBean.getChequeNO(), objCashBankReceiptListBean.getChequeDate(), objCBRcptDetailBean.getCurrency(),
							objCBRcptDetailBean.getExgRate(), objCBRcptDetailBean.getTcamount(), objCBRcptDetailBean.getBcamount(),
							objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(), objCBRcptDetailBean.getVoyageCode(),
							objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getSubgroupcode(), objCBRcptDetailBean.getSiNo(),
							objCBRcptDetailBean.getSubAccountCode(), objCBRcptDetailBean.getEmployeeCode(), objCBRcptDetailBean.getPortCode(),
							objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(), objCBRcptDetailBean.getCustomerCode(),
							objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(), objCBRcptDetailBean.getCompanyCode(),
							objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(), objCBRcptDetailBean.getQuantityFO(),
							objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo() });

			
			if(iRcptDtl>0){
				isFlag = true;		
				for(RPInvoiceAllocationBean objCBInvoiceAllocationBean : objCBRcptDetailBean.getCbInvoiceDtl()){
					jdbcTemplate.update(RemittancePaidQueryUtil.INSERT_PENDING_LIST,new Object[] { objCashBankReceiptListBean.getDraftNo(), 	objCBRcptDetailBean.getSiNo(),objCBInvoiceAllocationBean.getInvoiceNo(),
					 });
							
							/*objCashBankReceiptListBean.getDraftNo(),objCBRcptDetailBean.getSiNo(),obj.getInvoiceNo());*/
				}
				UserLog userLog = userlogDao.userLogForInsert(objCBRcptDetailBean, objCashBankReceiptListBean.getDraftNo(), userId);
				auditLogDao.auditLogForInsert(objCBRcptDetailBean, userLog, null);
			}
			
		} catch (DataAccessException e) {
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
					System.out.println("query" + RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP,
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
					System.out.println("query" + RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP);
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP,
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
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_TEMP,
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
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.AUTOGEN_FOR_PG_CASHBANK_VOUCHER_NO_DUBAI_TEMP,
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
				Integer rowCount = jdbcTemplate.queryForInt(RemittancePaidQueryUtil.CLOSING_DATE, companyCode, closingDate);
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
	public boolean checkOwnerUser() {
		// TODO Auto-generated method stub
		boolean checkOwner = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if(userDetails.getCompanyCode().equals("C0002"))
			checkOwner = true;
		return checkOwner;
	}
	
	@Override
	public List<RemittancePaidListBean> getVoucherCode(String jvcode) {

		List<RemittancePaidListBean> lQuotationBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query =RemittancePaidQueryUtil.GET_VOUCHERNO ;
			query =query + "  where voucher_no like '%"
					+ checkData(jvcode).toUpperCase() + "%' limit 50";
			
			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				RemittancePaidListBean bean = new RemittancePaidListBean();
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
public RemittancePaidResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean) {
	boolean success = false;
	RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			double dPayerTotalAmount=0.0;
			double dSupplierTotalAmount=0.0;
			String setoffNo = getSetOffNoNew(objSetOffBean.getSetOffDate());
			//String setoffNo = getSetOffNo();


			jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_SETOFF_ENTRY_ID_ADDED, new Object[] { setoffNo,objSetOffBean.getSetOffDate(), objSetOffBean.getPayerCode(),objSetOffBean.getSupplierCode(),objSetOffBean.getPayerDisputedRevenue(),objSetOffBean.getSupplierDisputedRevenue(),objSetOffBean.getAccountCode(),userDetails.getUserId()});

			// allocation done for payer invoices
			
			for (RPInvoiceAllocationBean objCBInvoiceAllocationBean : objSetOffBean.getPayerInvoiceList()) {
				String amt=objCBInvoiceAllocationBean.getInvoiceNo();
				String finalstring="";
			    String[] amtarr = amt.split("/");
				finalstring = (amtarr[0]);
				objCBInvoiceAllocationBean.setInvoiceNo(finalstring);
				jdbcTemplate.update(RemittancePaidQueryUtil.ALLOCATE_INVOICE_LIST,
						new Object[] { setoffNo, objCBInvoiceAllocationBean.getInvoiceNo(), objCBInvoiceAllocationBean.getInvoiceAmount(),
								objCBInvoiceAllocationBean.getPaidTCAmount(), objCBInvoiceAllocationBean.getPaidBCAmount(),
								objCBInvoiceAllocationBean.getCustomerCode(),"",userDetails.getUserId()});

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
			jdbcTemplate.update(
					RemittancePaidQueryUtil.INSERT_GL,
					new Object[] {AccountsConstants.TRADE_DEBTORS_AH,setoffNo,0.0,dPayerTotalAmount,0.0,AccountsConstants.TRADE_DEBTORS_SG,
							"USD",1.0,0.0,dPayerTotalAmount,icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode(),setoffNo});
			
			//debiting the supplier
			if(dSupplierTotalAmount != 0){
				icounter++;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.TRADE_CREDITORS_AH,setoffNo,dSupplierTotalAmount,0.0,0.0,AccountsConstants.TRADE_CREDITORS_SG,
								"USD",1.0,dSupplierTotalAmount,0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo});
			}
			
			if(objSetOffBean.getPayerDisputedRevenue() != 0){
				icounter++;
				jdbcTemplate.update(
						RemittancePaidQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,objSetOffBean.getPayerDisputedRevenue(),0.0,0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,objSetOffBean.getPayerDisputedRevenue(),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode(),setoffNo});
			}
			
			if(objSetOffBean.getSupplierDisputedRevenue() != 0){
				icounter++;
				/*jdbcTemplate.update(
						CashBankReceiptQueryUtil.INSERT_GL,
						new Object[] {AccountsConstants.DISPUTED_REVENUE_AH,setoffNo,0.0,objSetOffBean.getSupplierDisputedRevenue(),0.0,AccountsConstants.DISPUTED_REVENUE_SG,
								"USD",1.0,0.0,objSetOffBean.getSupplierDisputedRevenue(),icounter,userDetails.getCompanyCode(),objSetOffBean.getPayerCode()});*/
				
				if(objSetOffBean.getSupplierDisputedRevenue() < 0){
					jdbcTemplate.update(
							RemittancePaidQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getAccountCode(),setoffNo,0.0,-(objSetOffBean.getSupplierDisputedRevenue()),0.0,objSetOffBean.getAccountCode(),
									"USD",1.0,0.0,-(objSetOffBean.getSupplierDisputedRevenue()),icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo});
				}else{
					jdbcTemplate.update(
							RemittancePaidQueryUtil.INSERT_GL,
							new Object[] {objSetOffBean.getAccountCode(),setoffNo,(objSetOffBean.getSupplierDisputedRevenue()),0.0,0.0,objSetOffBean.getAccountCode(),
									"USD",1.0,(objSetOffBean.getSupplierDisputedRevenue()),0.0,icounter,userDetails.getCompanyCode(),objSetOffBean.getSupplierCode(),setoffNo});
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
	          lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.bankAccount_Dropdown, new Object[] { scompanyCode},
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
		          lIAReceiptList = jdbcTemplate.query(RemittancePaidQueryUtil.cashAccount_Dropdown, new Object[] { scompanyCode},
							new BeanPropertyRowMapper<>(SelectivityBean.class));
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Reconcile List", e);
		}
		return lIAReceiptList;
}


public List<SetOffBean> getsupplierinvoiceSetoffexcel(SetOffBean trialBalanceBean) {
	RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
	List<SetOffBean> lpayerinvoice = new ArrayList<>();
	List<SetOffBean> lsupplierinvoice = new ArrayList<>();

	try {

	
		
		lsupplierinvoice = jdbcTemplate.query(RemittancePaidQueryUtil.GET_ACCT_PAYABLE_SETTLED_REPORT_DATA,new Object[] {trialBalanceBean.getSetOffNo()},
				new BeanPropertyRowMapper<>(SetOffBean.class));


	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lsupplierinvoice;
}


public List<SetOffBean> getpayerinvoiceSetoffexcel(SetOffBean trialBalanceBean) {
	RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
	List<SetOffBean> lpayerinvoice = new ArrayList<>();

	try {

		objCashBankReceiptResultBean =  jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_SETOFF_HDR,
				new Object[] { trialBalanceBean.getSetOffNo() }, new BeanPropertyRowMapper<>(RemittancePaidResultBean.class));
		
		lpayerinvoice = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CONTRA_DTL_VIEW_REC_PAYABLE_EXPORT,new Object[] {trialBalanceBean.getSetOffNo()},
				new BeanPropertyRowMapper<>(SetOffBean.class));
		
		


	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lpayerinvoice;
}



public List<SetOffBean> getpayerinvoiceCONTRAexcel(SetOffBean trialBalanceBean) {
	RemittancePaidResultBean objCashBankReceiptResultBean = new RemittancePaidResultBean();
	List<SetOffBean> lpayerinvoice = new ArrayList<>();

	try {
		lpayerinvoice = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CONTRA_DTL_INVOICE_LIST,new Object[] {trialBalanceBean.getSetOffNo()},
				new BeanPropertyRowMapper<>(SetOffBean.class));
		
		


	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lpayerinvoice;
}

@Override
public List<SetOffBean> getsetOffListExportExcel( RemittancePaidResultBean objWholeData,String fileNme) {
	
	
	
	List<SetOffBean> finalsetofflist = new ArrayList<>();

	try {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		jdbcTemplate = new JdbcTemplate(dataSource);

		lSetOffList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_SET_OFF_LIST_NEW,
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
public List<SetOffBean> getContraListExportExcel( RemittancePaidResultBean objWholeData,String fileNme) {
	
	
	
	List<SetOffBean> finalcontraList = new ArrayList<>();

	try {
		List<SetOffBean> lSetOffList = new ArrayList<>();

		jdbcTemplate = new JdbcTemplate(dataSource);

		lSetOffList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_CONTRA_LIST_NEW,
				new BeanPropertyRowMapper<>(SetOffBean.class),new Object[] {objWholeData.getFrmDate(),objWholeData.getToDate()});
		
		
		for (SetOffBean refsetoff : lSetOffList) {
			System.out.println("CONTRA LIST: "+lSetOffList.size());
			System.out.println("ContRA NO"+refsetoff.getSetOffNo());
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
public RemittancePaidResultBean checkReverseExistOrNot(String voucherNo) {
	RemittancePaidResultBean objBankPaymentResultBean =new RemittancePaidResultBean();
	 String reverse_bb="",actual_voucher_no="";
	try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(RemittancePaidQueryUtil.checkReverseExistOrNot, new Object[] {voucherNo});
		for (Map row : rows) {
			reverse_bb = (String) row.get("reverse_bb");
			actual_voucher_no = (String) row.get("actual_voucher_no");
		}
		 
	 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(reverse_bb))) {
		 objBankPaymentResultBean.setSuccess(true);
	 }else {
		 objBankPaymentResultBean.setSuccess(false);
		 objBankPaymentResultBean.setMessage("Reversal Already Generated for - "+voucherNo+" - "+actual_voucher_no);
	 }
		
} catch (Exception e) {
	//LOGGER.error("Error in checkReverseExistOrNot", e);
	objBankPaymentResultBean.setSuccess(false);
}
	return objBankPaymentResultBean;
}

@Override
public String reversePayment(RemittancePaidListBean voucherBean) {
	String sReceiptStatus = "";
	String sMessage = "";
	boolean checkDate = false;
	try {
		List<Map<String, Object>> RowData = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_PAYMENT_STATUS, new Object[] { voucherBean.getVoucherNo() });
		for (Map<String, Object> row : RowData) {
			sReceiptStatus = (String) row.get("ReverseBB");
		}
		
		
		String approvate=voucherBean.getCashbankPmtDate();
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
		 
		 checkDate = objCashBankReceiptDAO.getloggedcompany(approvate);

			if (checkDate) {
				sMessage = "Account Closed for Year " + apprdt[2];
			}
			
			
		 if(sMessage.equalsIgnoreCase("")){
		if ("N".equalsIgnoreCase(sReceiptStatus) || sReceiptStatus.isEmpty() || sReceiptStatus == null) {
			reversePaymentRecord(voucherBean);
			sMessage = "Payment reversed sucessfully";
		} else {
			sMessage = "Payment is already reversed !..";
		}
		 }
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reverse Payment List", e);
		sMessage = e.getMessage();
	}
	return sMessage;
}

private void reversePaymentRecord(RemittancePaidListBean voucherBean) {
	try {
		jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_CBPAYMENT_HDR_STATUS, new Object[] { voucherBean.getVoucherNo() });

		CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
		objCashBankPaymentBean = getPaymentVoucherDetailforEdit(voucherBean.getVoucherNo());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		CashBankPaymentBean objCashBankPaymentBeanNew = ReverseCashBankPaymentHdr(objCashBankPaymentBean, userId,objCashBankPaymentBean.getCompanyCode(),voucherBean);

		// checking for jv
		String sJvNO = objCashBankPaymentBean.getJvNo();
		String newJVNo = "";
		if (sJvNO != null && sJvNO != "") {
			newJVNo = ReverseJV(sJvNO,voucherBean);
			jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_JVNO_REM_HDR,
					new Object[] { newJVNo, objCashBankPaymentBeanNew.getCbVoucherNo() });
		}

		jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_ACTUALNO_REM_HDR,
				new Object[] { objCashBankPaymentBeanNew.getCbVoucherNo(), voucherBean.getVoucherNo() });
		FileCopyThread( voucherBean.getVoucherNo() ,objCashBankPaymentBeanNew.getCbVoucherNo());
 
	} catch (Exception e) {
		e.printStackTrace();
	}

}

public CashBankPaymentBean getPaymentVoucherDetailforEdit(String sVoucherNo) {
	CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
	try {
		objCashBankPaymentBean = getPaymentVoucherHeaderDetail(sVoucherNo);
		List<CashBankPaymentDetailBean> lDetailList = new ArrayList<>();
		lDetailList = getPaymentVoucherDetailList(sVoucherNo);
		objCashBankPaymentBean.setCbptables(lDetailList);

	} catch (CustomException e) {
		//LOGGER.error("Error in Get lSubAccountList List", e);
	}

	return objCashBankPaymentBean;
}

private CashBankPaymentBean getPaymentVoucherHeaderDetail(String sVoucherNo) {
	CashBankPaymentBean objCashBankPaymentBean = new CashBankPaymentBean();
	try {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		objCashBankPaymentBean = jdbcTemplate.queryForObject(RemittancePaidQueryUtil.GET_PAYMENT_VOUCHER_HDR, new Object[] { sVoucherNo },
				new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();
		if ("B".equalsIgnoreCase(objCashBankPaymentBean.getPmtType()))
			lBankAcctList = getBankAcctList("bank");
		else
			lBankAcctList = getBankAcctList("cash");

		objCashBankPaymentBean.setlBankList(lBankAcctList);

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Payment Header Detail ", e);
	}
	return objCashBankPaymentBean;
}

public List<CashBankPaymentDetailBean> getPaymentVoucherDetailList(String sVoucherNo) throws CustomException {
	List<CashBankPaymentDetailBean> dtlDataList = new ArrayList<>();
	try {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		dtlDataList = jdbcTemplate.query(RemittancePaidQueryUtil.GET_PAYMENT_VOUCHER_DTL, new Object[] { sVoucherNo },
				new BeanPropertyRowMapper<>(CashBankPaymentDetailBean.class));
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Detail list", e);
		throw new CustomException("Error in Get Detail list");
	}
	return dtlDataList;
}

public List<CashBankPaymentBean> getBankAcctList(String sPaymentType) {
	List<CashBankPaymentBean> lBankAcctList = new ArrayList<>();

	try {
		jdbcTemplate = new JdbcTemplate(dataSource);
		if (sPaymentType.equalsIgnoreCase("bank")) {
			lBankAcctList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_BANK_ACCOUNT_HEAD_LIST, new Object[] { AccountsConstants.BANK_SG },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));

		} else if (sPaymentType.equalsIgnoreCase("cash")) {
			lBankAcctList = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_CASH_ACCOUNT_HEAD_LIST, new Object[] { AccountsConstants.CASH_SG },
					new BeanPropertyRowMapper<>(CashBankPaymentBean.class));
		}

	} catch (DataAccessException e) {
		//LOGGER.error("Error in Reconcile List", e);
	}
	return lBankAcctList;
}

public CashBankPaymentBean ReverseCashBankPaymentHdr(CashBankPaymentBean objCashBankPaymentBean, String userId, String companyCode, RemittancePaidListBean voucherBean)   {
	boolean isSuccess = false;
	String sCompanyCode = "", sLocnName = "", pmtType = "", chequeDate = "";
	try {
		jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] { objCashBankPaymentBean.getCompanyName() });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		 
		String voucherNo = getVoucherNo(objCashBankPaymentBean.getPmtType(), sLocnName.substring(0, 2) ,voucherBean.getCashbankPmtDate());
 		objCashBankPaymentBean.setCbVoucherNo(voucherNo);
		String refNo = getRefernceNo(objCashBankPaymentBean.getPmtType(), objCashBankPaymentBean.getCompanyName(), voucherNo);
		objCashBankPaymentBean.setRefNo(refNo);

		//Date date = new Date();
		//String voucherDate= new SimpleDateFormat("dd-MM-yyyy").format(date);
		String voucherDate = voucherBean.getCashbankPmtDate();
		objCashBankPaymentBean.setCashbankPmtDate(voucherDate);
		if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("bank") || objCashBankPaymentBean.getPmtType().equalsIgnoreCase("b")) {
			pmtType = "B";
			chequeDate = objCashBankPaymentBean.getChequeDate();
		} else if (objCashBankPaymentBean.getPmtType().equalsIgnoreCase("cash") || objCashBankPaymentBean.getPmtType().equalsIgnoreCase("c")) {
			pmtType = "C";
			chequeDate = null;
		}

		String companycode = objCashBankPaymentBean.getCompanyName();
		objCashBankPaymentBean.setCompanyName(companycode);

		String acctName = objCashBankPaymentBean.getAccountName();
		String currCode = objCashBankPaymentBean.getCurrencyCode();
		double exchangeRate = objCashBankPaymentBean.getExchangeRate();
		String chequeNo = objCashBankPaymentBean.getChequeNo();

		double bcAmtHdr = -objCashBankPaymentBean.getBcAmountHdr();
		double tcAmtHdr = -objCashBankPaymentBean.getTcAmountHdr();
		objCashBankPaymentBean.setBcAmountHdr(bcAmtHdr);
		objCashBankPaymentBean.setTcAmountHdr(tcAmtHdr);

		String narration = "test";
		if (objCashBankPaymentBean.getNarration() != null && !"".equalsIgnoreCase(objCashBankPaymentBean.getNarration()))
			narration = objCashBankPaymentBean.getNarration()+"Reversal";
		else
			narration = "test";

		String paidTo = objCashBankPaymentBean.getPaidTo();
 
		int iRcpt = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_HDR, objCashBankPaymentBean.getCbVoucherNo(),objCashBankPaymentBean.getCbVoucherNo(),
				objCashBankPaymentBean.getCashbankPmtDate(), objCashBankPaymentBean.getPmtType(),
				objCashBankPaymentBean.getAccountName(), objCashBankPaymentBean.getExchangeRate(),
				narration, userId, objCashBankPaymentBean.getChequeNo(),
				objCashBankPaymentBean.getTcAmountHdr(), objCashBankPaymentBean.getBcAmountHdr(),
				objCashBankPaymentBean.getPaidTo(), objCashBankPaymentBean.getChequeDate(),
				objCashBankPaymentBean.getCompanyName(), objCashBankPaymentBean.getSubAccountCode(),
				objCashBankPaymentBean.getIsagency(), objCashBankPaymentBean.getCurrencyCode(), objCashBankPaymentBean.getRefNo(), -objCashBankPaymentBean.getLocalAmount());

		boolean success = saveCashBankReceiptDebitHeaderReverseProcedureCall(objCashBankPaymentBean);	
		success = saveCashBankReceiptReverseDetail(objCashBankPaymentBean,userId,objCashBankPaymentBean.getCashbankPmtDate());
		
		objCashBankPaymentBean.setCbVoucherNo(voucherNo);


		
		CashBankPaymentBean objBankPaymentBeanUsrLg = new CashBankPaymentBean();
		objBankPaymentBeanUsrLg.setCashbankPmtDate(voucherDate);
		objBankPaymentBeanUsrLg.setPmtType(pmtType);
		objBankPaymentBeanUsrLg.setAccountName(acctName);
		objBankPaymentBeanUsrLg.setCurrencyCode(currCode);
		objBankPaymentBeanUsrLg.setExchangeRate(exchangeRate);
		objBankPaymentBeanUsrLg.setChequeNo(chequeNo);
		objBankPaymentBeanUsrLg.setChequeDate(chequeDate);
		objBankPaymentBeanUsrLg.setBcAmountHdr(bcAmtHdr);
		objBankPaymentBeanUsrLg.setTcAmountHdr(tcAmtHdr);
		objBankPaymentBeanUsrLg.setNarration(narration);
		objBankPaymentBeanUsrLg.setPaidTo(paidTo);
		objBankPaymentBeanUsrLg.setCompanyCode(companycode);
		objBankPaymentBeanUsrLg.setRefNo(refNo);			
		objBankPaymentBeanUsrLg.setAction(" REVERSAL ");
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForInsert(objBankPaymentBeanUsrLg, voucherNo, userDetails.getUserId());
		auditLogDao.auditLogForInsert(objBankPaymentBeanUsrLg, userLog, null);
		
	} catch (DataAccessException e) {
		//LOGGER.error("Error in save the Cash Bank Payment Records!", e);
	} catch (CustomException e) {
		e.printStackTrace();
	}

	return objCashBankPaymentBean;
}


	// TODO Auto-generated method stub
 


private void saveCashBankReversePmtDetail(CashBankPaymentBean objCashBankReceiptListBean, CashBankPaymentDetailBean objCBRcptDetailBean, String voucherNo) {
	boolean isFlag = false;
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	Random rand = new Random();
	try { 
		int iRcptDtl = jdbcTemplate.update(RemittancePaidQueryUtil.SAVE_REMITTANCE_PAID_DTL,
				new Object[] { objCashBankReceiptListBean.getCbVoucherNo(), objCBRcptDetailBean.getCbpdtlAccountHead(), objCBRcptDetailBean.getCbpdtlPmtOrderNo(),
						objCashBankReceiptListBean.getChequeNo(), objCashBankReceiptListBean.getChequeDate(), objCBRcptDetailBean.getCbpdtlCurrencyCode(),
						objCBRcptDetailBean.getCbpdtlExgRate(), -objCBRcptDetailBean.getCbpDtlTcAmount(), -objCBRcptDetailBean.getCbpDtlBcAmount(),
						objCBRcptDetailBean.getDepartmentCode(), objCBRcptDetailBean.getVesselCode(), objCBRcptDetailBean.getVoyageCode(),
						objCBRcptDetailBean.getSectorCode(), objCBRcptDetailBean.getCbpdtlSubgroupCode(), objCBRcptDetailBean.getSiNo(),
						objCBRcptDetailBean.getCbdtlsubAccountCode(), objCBRcptDetailBean.getEmployeeCode(), objCBRcptDetailBean.getPortCode(),
						objCBRcptDetailBean.getAgentCode(), objCBRcptDetailBean.getCountryCode(), objCBRcptDetailBean.getCustomerCode(),
						objCBRcptDetailBean.getSupplierCode(), objCBRcptDetailBean.getDesignationCode(), objCBRcptDetailBean.getCompanyCode(),
						objCBRcptDetailBean.getCostCenter(), objCBRcptDetailBean.getQuantityGO(), objCBRcptDetailBean.getQuantityFO(),
						objCBRcptDetailBean.getPortSequence(), objCashBankReceiptListBean.getRefNo(),objCBRcptDetailBean.getJvType(),-objCBRcptDetailBean.getLocalAmount()});
		
		if(iRcptDtl>0){
			isFlag = true;
		 
			UserLog userLog = userlogDao.userLogForInsert(objCBRcptDetailBean, objCashBankReceiptListBean.getCbVoucherNo(), userId);
			auditLogDao.auditLogForInsert(objCBRcptDetailBean, userLog, null);
		}
		
	} catch (Exception e) {
		e.printStackTrace();
		//LOGGER.error("Error in save the CashBank Receipt Detail Records!", e);
	} 
}


private boolean saveCashBankReceiptDebitHeaderReverseProcedureCall(CashBankPaymentBean objCashBankPaymentBean) {
	boolean isSuccess = false;
	Connection conn = null;
	try {
		GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
		objGeneralLedgerProcedureBean.setAccountHeadCode(objCashBankPaymentBean.getAccountName());
		objGeneralLedgerProcedureBean.setSubGroupCode(objCashBankPaymentBean.getAccountName().substring(0, 4));
		objGeneralLedgerProcedureBean.setTransactionNo(objCashBankPaymentBean.getCbVoucherNo());
		objGeneralLedgerProcedureBean.setCurrencyCode(objCashBankPaymentBean.getCurrencyCode());
		objGeneralLedgerProcedureBean.setExchangeRate(objCashBankPaymentBean.getExchangeRate());
		objGeneralLedgerProcedureBean.setBcAmount(objCashBankPaymentBean.getBcAmountHdr());
		objGeneralLedgerProcedureBean.setTcAmount(objCashBankPaymentBean.getTcAmountHdr());
		objGeneralLedgerProcedureBean.setLedgerDate(objCashBankPaymentBean.getCashbankPmtDate());
		objGeneralLedgerProcedureBean.setCompanyCode(objCashBankPaymentBean.getCompanyName());
		objGeneralLedgerProcedureBean.setSubAccountCode("");
		objGeneralLedgerProcedureBean.setNarration(objCashBankPaymentBean.getNarration());
		objGeneralLedgerProcedureBean.setRefNo(objCashBankPaymentBean.getRefNo());

	/**
	 * select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?)
	 */
		jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_DN, new Object[]{
				objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
				objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
				objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
				0,objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
				CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
				objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
				objGeneralLedgerProcedureBean.getNarration(),null,null,objGeneralLedgerProcedureBean.getRefNo(),0.0,-objCashBankPaymentBean.getLocalAmount()});
		
		//isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

	} catch (DataAccessException e) {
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

private boolean saveCashBankReceiptReverseDetail(CashBankPaymentBean objCashBankPaymentBean, String userId , String recDate) {
	boolean flagCBRcptDet = false;
	// code added for inter-company transaction
	int iCounter = 0;
	int slNo  = 0;
	String sCompanyCode = "";
	boolean isInterCompanyTransaction = false;
	List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
	try {

		List<CashBankPaymentDetailBean> lcbRcptBankDetailList = objCashBankPaymentBean.getCbptables();
		for (int i = 0; i < lcbRcptBankDetailList.size(); i++) {
			CashBankPaymentDetailBean objCBRListDetailBean = lcbRcptBankDetailList.get(i);
			
			System.out.println(objCashBankPaymentBean.getCompanyName()+"---"+objCBRListDetailBean.getCompanyCode());
			
			System.out.println(objCashBankPaymentBean.getCompanyName().equals(objCBRListDetailBean.getCompanyCode()));
			// code added for inter-company transaction
			if (!(objCashBankPaymentBean.getCompanyName().equals(objCBRListDetailBean.getCompanyCode()))) {
				JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
				isInterCompanyTransaction = true;
				
				String creditaccount="";
				String debitaccount="";
				String debitnarration="";
				String creditnarration="";
		 
				List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCBRListDetailBean.getCompanyCode() });
				for (Map row : rowsdata) {
					creditaccount=String.valueOf(row.get("account_head"));
					creditnarration=String.valueOf(row.get("intra_name"));
				}
				
				List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(RemittancePaidQueryUtil.GET_ACCOUNT_INTRA, new Object[] { objCashBankPaymentBean.getCompanyCode() });
				for (Map row : rowsdata1) {
					debitaccount=String.valueOf(row.get("account_head"));
					debitnarration=String.valueOf(row.get("intra_name"));
				}
				
				// credit entry
				objJournalVoucherCreditBean.setAccountCode(creditaccount);
				objJournalVoucherCreditBean.setCurrency(objCBRListDetailBean.getCbpdtlCurrencyCode());
				objJournalVoucherCreditBean.setExchangeRate(objCBRListDetailBean.getCbpdtlExgRate());
				objJournalVoucherCreditBean.setTcDebitAmount(0.0);
				objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION  +" - "+creditnarration);
				objJournalVoucherCreditBean.setTcCreditAmount(-objCBRListDetailBean.getCbpDtlTcAmount());
				objJournalVoucherCreditBean.setDepartmentCode(objCBRListDetailBean.getDepartmentCode());
				objJournalVoucherCreditBean.setVoyageCode(objCBRListDetailBean.getDesignationCode());
				objJournalVoucherCreditBean.setVesselCode(objCBRListDetailBean.getVesselCode());
				objJournalVoucherCreditBean.setSectorCode(objCBRListDetailBean.getSectorCode());
				objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
				objJournalVoucherCreditBean.setBcDebitAmount(0.0);
				objJournalVoucherCreditBean.setBcCreditAmount(-objCBRListDetailBean.getCbpDtlBcAmount());
				//objJournalVoucherCreditBean.setSubAccountCode(objCBRListDetailBean.getSubAccountCode());
				objJournalVoucherCreditBean.setEmployeeCode(objCBRListDetailBean.getEmployeeCode());
				objJournalVoucherCreditBean.setPortCode(objCBRListDetailBean.getPortCode());
				objJournalVoucherCreditBean.setAgentCode(objCBRListDetailBean.getAgentCode());
				objJournalVoucherCreditBean.setCountryCode(objCBRListDetailBean.getCountryCode());
				objJournalVoucherCreditBean.setCustomerCode(objCBRListDetailBean.getCustomerCode());
				objJournalVoucherCreditBean.setSupplierCode(objCBRListDetailBean.getSupplierCode());
				objJournalVoucherCreditBean.setDesignationCode(objCBRListDetailBean.getDesignationCode());
				objJournalVoucherCreditBean.setCompanyCode(objCashBankPaymentBean.getCompanyName());
				objJournalVoucherCreditBean.setCostCenter(objCBRListDetailBean.getCostCenter());
				objJournalVoucherCreditBean.setQuantityGO(objCBRListDetailBean.getQuantityGO());
				objJournalVoucherCreditBean.setQuantityFO(objCBRListDetailBean.getQuantityFO());
				objJournalVoucherCreditBean.setPortSequence(objCBRListDetailBean.getPortSequence());
				objJournalVoucherCreditBean.setJvType(objCBRListDetailBean.getJvType());
				lJournalVoucherList.add(objJournalVoucherCreditBean);

				// debit entry
				JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

				objJournalVoucherDebitBean.setAccountCode(debitaccount);
				objJournalVoucherDebitBean.setCurrency(objCBRListDetailBean.getCbpdtlCurrencyCode());
				objJournalVoucherDebitBean.setExchangeRate(objCBRListDetailBean.getCbpdtlExgRate());
				objJournalVoucherDebitBean.setTcDebitAmount(-objCBRListDetailBean.getCbpDtlTcAmount());
				objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION +" - "+debitnarration);
				objJournalVoucherDebitBean.setTcCreditAmount(0.0);
				objJournalVoucherDebitBean.setDepartmentCode(objCBRListDetailBean.getDepartmentCode());
				objJournalVoucherDebitBean.setVoyageCode(objCBRListDetailBean.getDesignationCode());
				objJournalVoucherDebitBean.setVesselCode(objCBRListDetailBean.getVesselCode());
				objJournalVoucherDebitBean.setSectorCode(objCBRListDetailBean.getSectorCode());
				objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
				objJournalVoucherDebitBean.setBcDebitAmount(-objCBRListDetailBean.getCbpDtlBcAmount());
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

		 
			iCounter++;
			objCBRListDetailBean.setSiNo(iCounter);
			boolean flag = false;
 			 saveCashBankReversePmtDetail(objCashBankPaymentBean,objCBRListDetailBean, userId);
			
		}
		// Auto generated jv for inter-company transaction
		isInterCompanyTransaction = false;
		if (isInterCompanyTransaction) {
			try {
				DateFormat formatter;
				formatter = new SimpleDateFormat("dd/MM/yyyy");
				Date date = formatter.parse(objCashBankPaymentBean.getCashbankPmtDate());
				SimpleDateFormat df = new SimpleDateFormat("yyyy");
				String crYear = df.format(date);
				String crDate = crYear.substring(2);
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String journalNumber = generateJournalVoucherNumber_New(objCashBankPaymentBean.getCompanyCode(),recDate);
				String journalRefNo = getJournalRefernceNoOnSave(objCashBankPaymentBean.getCompanyCode(), journalNumber,crDate);
				jdbcTemplate
						.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
								new Object[] { journalNumber, objCashBankPaymentBean.getCashbankPmtDate(),
										AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId, objCashBankPaymentBean.getCompanyCode(),
										journalRefNo });

				int iJvDtlCount = 1;
				
				
				for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
					jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
									objJournalVoucherBean.getExchangeRate(), -objJournalVoucherBean.getTcDebitAmount(),
									-objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
									objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
									objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
									objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
									objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
									objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
									objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
									objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
									objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
									objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
									objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo,objJournalVoucherBean.getAssetCode() });

					iJvDtlCount++;
				}

				// updating cashbank hdr table- for relating jv.no

				jdbcTemplate.update(RemittancePaidQueryUtil.UPDATE_JVNO_CASHBANK_HDR,
						new Object[] { journalNumber, objCashBankPaymentBean.getCbVoucherNo() });
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_receipt(?)", 
				new Object[] { objCashBankPaymentBean.getCbVoucherNo() });
		
	} catch (DataAccessException e) {
		//LOGGER.error("Error in save the JV Agreement Detail Records!", e);
	}

	return flagCBRcptDet;
}

private void FileCopyThread(String draftNo, String sPurCreInvoice) {
	System.out.println("Thread");

	List<PurchaseCreditNoteBean> fileList = new ArrayList<>();
	try {
		fileList = jdbcTemplate.query(PurchaseCreditNoteQueryUtil.getFileList, new Object[] { draftNo }, new BeanPropertyRowMapper<>(PurchaseCreditNoteBean.class));

		for (PurchaseCreditNoteBean objFileList : fileList) {

			String originalPath = ConfigurationProps.quotationFilesPath + "/" + draftNo;
			String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sPurCreInvoice;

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
				jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sPurCreInvoice, objFileList.getFilename(), DestinationPath });
			}
		}
	} catch (Exception e) {
		e.printStackTrace();
	}

}


public int checkFileExists(String originalPath,String  argv) throws IOException {
	int flag = 0;
	try {
		// Create an object of the File class
		// Replace the file path with path of the directory
		File directory = new File( originalPath);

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

}