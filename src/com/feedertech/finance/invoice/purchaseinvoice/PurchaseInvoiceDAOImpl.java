package com.feedertech.finance.invoice.purchaseinvoice;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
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

import javax.sql.DataSource;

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
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceDAO;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationService;


@Repository
public class PurchaseInvoiceDAOImpl implements PurchaseInvoiceDAO{

	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseInvoiceController.class);

	private static final Object[] SelectedIds = null;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	DataSource dataSource;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	QuotationService objQuotationService;
	
	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;

	@Autowired
	private WeeklyPerformanceDAO weeklyPerformanceDao;

	@Override
	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		try {
			List<PurchaseInvoiceListBean> supplierList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sGetSupplierList, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			return supplierList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier List", e);
			throw new CustomException("Error in Get Supplie List");
		}

	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseNo() throws CustomException {
		try {
			List<PurchaseInvoiceListBean> purchaseNoList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sGetPurchaseNo, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			return purchaseNoList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
			throw new CustomException("Error in Get Purchase No List");
		}

	}

	@Override
	public String checkPartyInv(String partyInvNo) {
		String sInvoiceNo = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPartyInvNo, new Object[] { partyInvNo });

			if (rows.size() > 0) {
				for (Map row : rows) {
					sInvoiceNo = (String) row.get("invoice_no");
				}
			} else {
				sInvoiceNo = "";
			}
			return sInvoiceNo;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
		}
		return sInvoiceNo;
	}

	@Override
	public List<PurchaseInvoiceListBean> getSupplierCur(String supplierCode) throws CustomException {
		ArrayList<PurchaseInvoiceListBean> supplierCurList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSupplierCurrRate, new Object[] { supplierCode });

			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceListBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceListBean.setExchangeRate(((BigDecimal) row.get("currDefault")).doubleValue());
				objPurchaseInvoiceListBean.setFromCurrency(((BigDecimal) row.get("fromCurr")).doubleValue());
				objPurchaseInvoiceListBean.setToCurrency(((BigDecimal) row.get("toCur")).doubleValue());
				objPurchaseInvoiceListBean.setIsAgent(((String) row.get("isAgent")));

				supplierCurList.add(objPurchaseInvoiceListBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return supplierCurList;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseCur(String purchaseNo) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> purchaseCurList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseCurrRate, new Object[] { purchaseNo });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceListBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceListBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				purchaseCurList.add(objPurchaseInvoiceListBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Supplier Currency List");
		}
		return purchaseCurList;
	}

	@Override
	public List<PurchaseInvoiceDetailBean> getAccountList() throws CustomException {
		// TODO Auto-generated method stub
		try {

			List<PurchaseInvoiceDetailBean> accountList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.subGroupBuisness,
					new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));
			return accountList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
	}

	@Override
	public PurchaseInvoiceResultBean addPurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceListBean) throws CustomException, ParseException {
		boolean isSuccess = false;
		String sMessage="";
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location = getLocationForCompany(objPurchaseInvoiceListBean.getCompany());
		String sInvoice = getInvoiceNo(objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), location);
		System.out.println("sInvoice" + sInvoice);
		String sRefNo = getRefernceNo(objPurchaseInvoiceListBean.getCompany(), sInvoice);
		String draftNo = getRefernceNo(objPurchaseInvoiceListBean.getCompany(), sInvoice);
		objPurchaseInvoiceListBean.setPuchaseInvoiceNo(sInvoice);
		objPurchaseInvoiceListBean.setRefNo(sRefNo);
		int documentCount = 0;
		String draftno = objPurchaseInvoiceListBean.getPurchaseDraftNo();
		int i = 0;
		int j = 0;
		String claim_id = "";
		
		List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
		for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
			if (!(objPurchaseInvoiceListBean.getCompany().equals(objPurchaseInvoiceDetailBean.getCompanyCode()))) {
				String creditaccount = "";
				String creditcomp="";
				String debitaccount = "";
				String debitcomp="";
				String debitnarration = "";
				String creditnarration = "";
				List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
						new Object[] { objPurchaseInvoiceDetailBean.getCompanyCode() });
				
				for (Map row : rowsdata) {
					debitcomp=String.valueOf(row.get("short_name"));
					if(row.get("account_head")!=null &&!row.get("account_head").equals("")){
						debitaccount = String.valueOf(row.get("account_head"));
						debitnarration = String.valueOf(row.get("intra_name"));
					}
					else{
						objResultBean.setSuccess(false);
						sMessage="InterCompany account code is not mapped for "+debitcomp;
					}
					
				}
				
				List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
						new Object[] { objPurchaseInvoiceListBean.getCompany() });
				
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
		if (objPurchaseInvoiceListBean.getDraftMode() != null) {
			if (objPurchaseInvoiceListBean.getDraftMode().equalsIgnoreCase("D")) {
				
				 i = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdfromDPICount,new Object[] { objPurchaseInvoiceListBean.getPurchaseDraftNo().trim() }, Integer.class);
				 
				 if(i>0){
					claim_id = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdfromDPI,new Object[] { objPurchaseInvoiceListBean.getPurchaseDraftNo().trim() }, String.class);
				 }
				
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurInvDueDateDtl, objPurchaseInvoiceListBean.getPurchaseDraftNo());
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurchaseInvoiceDtl, objPurchaseInvoiceListBean.getPurchaseDraftNo());
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurchaseInvoiceHdr, objPurchaseInvoiceListBean.getPurchaseDraftNo());
			}
		}
		try {
			int iTemp = 0;
			
		
		
			if(objPurchaseInvoiceListBean.getPurchaseDraftNo()!=null && !objPurchaseInvoiceListBean.getPurchaseDraftNo().equalsIgnoreCase("")) {
				if (objPurchaseInvoiceListBean.getPurchaseOrderNo() != null && !objPurchaseInvoiceListBean.getPurchaseOrderNo().isEmpty()) {
				} else {
					objPurchaseInvoiceListBean.setPurchaseOrderNo(objPurchaseInvoiceListBean.getPurchaseDraftNo());
				}
				if(i>0) {
					
					 iTemp = jdbcTemplate.update(
							PurchaseInvoiceQueryUtil.sAddPurchaseInvoiceClaim,
							new Object[] { sInvoice, objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), objPurchaseInvoiceListBean.getPurchaseOrderNo(),
									objPurchaseInvoiceListBean.getSupplier(), objPurchaseInvoiceListBean.getDueDate(), objPurchaseInvoiceListBean.getCurrency(),
									objPurchaseInvoiceListBean.getExchangeRate(), userId, objPurchaseInvoiceListBean.getPartyInvoiceNo(), objPurchaseInvoiceListBean.getPartyInvoiceDate(),
									objPurchaseInvoiceListBean.getBcAmount(), objPurchaseInvoiceListBean.getTcAmount(), objPurchaseInvoiceListBean.getCompany(),
									objPurchaseInvoiceListBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo,claim_id, objPurchaseInvoiceListBean.isMsaFlag(),objPurchaseInvoiceListBean.getLocalAmount() });
				}else {
					 iTemp = jdbcTemplate.update(
							PurchaseInvoiceQueryUtil.sAddPurchaseInvoice,
							new Object[] { sInvoice, objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), objPurchaseInvoiceListBean.getPurchaseOrderNo(),
									objPurchaseInvoiceListBean.getSupplier(), objPurchaseInvoiceListBean.getDueDate(), objPurchaseInvoiceListBean.getCurrency(),
									objPurchaseInvoiceListBean.getExchangeRate(), userId, objPurchaseInvoiceListBean.getPartyInvoiceNo(), objPurchaseInvoiceListBean.getPartyInvoiceDate(),
									objPurchaseInvoiceListBean.getBcAmount(), objPurchaseInvoiceListBean.getTcAmount(), objPurchaseInvoiceListBean.getCompany(),
									objPurchaseInvoiceListBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo, objPurchaseInvoiceListBean.isMsaFlag(),objPurchaseInvoiceListBean.isTradeflag(),objPurchaseInvoiceListBean.getLocalAmount() });
				}
				
			}else {
				
				//OLD ONE
				 iTemp = jdbcTemplate.update(
						PurchaseInvoiceQueryUtil.sAddPurchaseInvoice,
						new Object[] { sInvoice, objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), objPurchaseInvoiceListBean.getPurchaseOrderNo(),
								objPurchaseInvoiceListBean.getSupplier(), objPurchaseInvoiceListBean.getDueDate(), objPurchaseInvoiceListBean.getCurrency(),
								objPurchaseInvoiceListBean.getExchangeRate(), userId, objPurchaseInvoiceListBean.getPartyInvoiceNo(), objPurchaseInvoiceListBean.getPartyInvoiceDate(),
								objPurchaseInvoiceListBean.getBcAmount(), objPurchaseInvoiceListBean.getTcAmount(), objPurchaseInvoiceListBean.getCompany(),
								objPurchaseInvoiceListBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo, objPurchaseInvoiceListBean.isMsaFlag(),objPurchaseInvoiceListBean.isTradeflag(),objPurchaseInvoiceListBean.getLocalAmount() });
			}
			

			
			

			if (iTemp > 0) {
				isSuccess = savePurchaseInvoiceCreditHeaderProcedureCall(objPurchaseInvoiceListBean);
				isSuccess = savePurchaseInvoiceDueDateDetail(objPurchaseInvoiceListBean);
				isSuccess = savePurchaseInvoiceDetail(objPurchaseInvoiceListBean, userId, objPurchaseInvoiceListBean.getPuchaseInvoiceDate());
				
				// Added by Sundar for MSA Claim File Insertions 

				j = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getDraftFileCount, new Object[] { draftno }, Integer.class);

				if (j > 0 && (claim_id != null && !claim_id.equalsIgnoreCase(""))) {

					List<Map<String, Object>> row = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.getFileListForDraft,
							new Object[] { draftno });

					for (Map docRow : row) {

						jdbcTemplate.update(PurchaseInvoiceQueryUtil.INSERT_QUOTATION_FILES, new Object[] { sInvoice, docRow.get("file_name"), docRow.get("file_path") });

					}

					jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteQuotationFiles, draftno);

				}else if(j > 0) {
					
					// ADDED BY SUNDAR FOR DRAFT FILE INSERTIONS
					
					FileCopyThread(draftno,sInvoice);
					
					jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteQuotationFiles, draftno);
					
					// END
					
				}
				
				// COMMENTED FOR MULTIPLE DOCS

//					if (claim_id != null && !claim_id.equalsIgnoreCase("")) {
//
//						List<Map<String, Object>> row = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.getFileListForMSAClaim, new Object[] { claim_id });
//
//						for (Map docRow : row) {
//
//							jdbcTemplate.update(PurchaseInvoiceQueryUtil.INSERT_QUOTATION_FILES, new Object[] { sInvoice, docRow.get("file_name"), docRow.get("file_path") });
//
//						}
//
//					}
					
					
			}
			
			objResultBean.setPurchaseInvoiceNo(objPurchaseInvoiceListBean.getPuchaseInvoiceNo());

			if ((objPurchaseInvoiceListBean.getPurchaseDraftNo() == null || objPurchaseInvoiceListBean.getPurchaseDraftNo().equalsIgnoreCase("null") || objPurchaseInvoiceListBean
					.getPurchaseDraftNo() == "")) {
				objPurchaseInvoiceListBean.setPurchaseDraftNo("");
			}

			if ((objPurchaseInvoiceListBean.getPurchaseDraftNo().contains("DCHPI"))) {
				int iPIN = 0;

				iPIN = jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_CH_DRAFT,
						new Object[] { objResultBean.getPurchaseInvoiceNo(), objPurchaseInvoiceListBean.getPurchaseDraftNo() });

			}

			objResultBean.setSuccess(true);
			
			
		} 
		
		
		
		
		
			
		 catch (Exception e) {
				objResultBean.setSuccess(false);
				e.printStackTrace();
				e.getMessage();
				if (!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty() && e.getMessage().contains("uq_pi")) {
					objResultBean.setMessage("Duplicate values occured.");
				}
			}
		}
		objResultBean.setMessage(sMessage);
		return objResultBean;
	}

	public String getDraftInvoiceNo(String Location) throws CustomException, ParseException {
		String invoiceNo = "";
		String sLocnName = Location.substring(0, 2);
		String  sPINLocnLike = "",sPINLocn="",sPINstartingNo="";
		try {
		if (!sLocnName.equalsIgnoreCase("DU")) {
				sPINstartingNo = sLocnName+"DPI00001";
				sPINLocn = sLocnName+"DPI";
				sPINLocnLike = sLocnName+"DPI%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_OTHERS,	new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike }, String.class);
		} else {
			sPINstartingNo = "DPI00001";
			sPINLocn = "DPI";
			sPINLocnLike = "DPI%";
			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_new, new Object[] {  sPINstartingNo,sPINLocn,sPINLocnLike },
					String.class);
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return invoiceNo;
	}
	

	@Override
	public PurchaseInvoiceResultBean addPurchaseInvoiceDraft(PurchaseInvoiceListBean objPurchaseInvoiceListBean) throws CustomException {
		boolean isSuccess = false;
		String sMessage="";
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		try {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (objPurchaseInvoiceListBean.getPurchaseDraftNo() != null && !objPurchaseInvoiceListBean.getPurchaseDraftNo().startsWith("DCHPI")) {
			isSuccess = updatePurchaseInvoice(objPurchaseInvoiceListBean);
			objResultBean.setSuccess(isSuccess);
			objResultBean.setPurchaseInvoiceNoForDraft(objPurchaseInvoiceListBean.getPurchaseDraftNo());
		} else {
			String userId = userDetails.getUserId();
		//	String purchaseDraftNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER, String.class);
			String location = getLocationForCompany(objPurchaseInvoiceListBean.getCompany());
			String purchaseDraftNo = getDraftInvoiceNo(location);
			System.out.println("sInvoice" + purchaseDraftNo);
			String sRefNo = getRefernceNo(objPurchaseInvoiceListBean.getCompany(), purchaseDraftNo);
			objPurchaseInvoiceListBean.setPurchaseDraftNo(purchaseDraftNo);
			objPurchaseInvoiceListBean.setRefNo(sRefNo);
			
			try {
				
				List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
				for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
					if (!(objPurchaseInvoiceListBean.getCompany().equals(objPurchaseInvoiceDetailBean.getCompanyCode()))) {
						String creditaccount = "";
						String creditcomp="";
						String debitaccount = "";
						String debitcomp="";
						String debitnarration = "";
						String creditnarration = "";
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { objPurchaseInvoiceDetailBean.getCompanyCode() });
						
						for (Map row : rowsdata) {
							debitcomp=String.valueOf(row.get("short_name"));
							if(row.get("account_head")!=null &&!row.get("account_head").equals("")){
								debitaccount = String.valueOf(row.get("account_head"));
								debitnarration = String.valueOf(row.get("intra_name"));
							}
							else{
								objResultBean.setSuccess(false);
								sMessage="InterCompany account code is not mapped for "+debitcomp;
							}
							
						}
						
						List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { objPurchaseInvoiceListBean.getCompany() });
						
						for (Map row : rowsdata1) {
							creditcomp=String.valueOf(row.get("short_name"));
							if(row.get("account_head")!=null &&!row.get("account_head").equals("")){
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
				
				int iTemp = jdbcTemplate.update(
						PurchaseInvoiceQueryUtil.sAddPurchaseInvoice_draft,
						new Object[] { purchaseDraftNo, objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), objPurchaseInvoiceListBean.getPurchaseOrderNo(),
								objPurchaseInvoiceListBean.getSupplier(), objPurchaseInvoiceListBean.getDueDate(), objPurchaseInvoiceListBean.getCurrency(),
								objPurchaseInvoiceListBean.getExchangeRate(), userId, objPurchaseInvoiceListBean.getPartyInvoiceNo(),
								objPurchaseInvoiceListBean.getPartyInvoiceDate(), objPurchaseInvoiceListBean.getBcAmount(), objPurchaseInvoiceListBean.getTcAmount(),
								objPurchaseInvoiceListBean.getCompany(), objPurchaseInvoiceListBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
								AccountsConstants.TRADE_CREDITORS_SG, sRefNo, "D", objPurchaseInvoiceListBean.isMsaFlag(),objPurchaseInvoiceListBean.isTradeflag(),objPurchaseInvoiceListBean.getLocalAmount() });

				isSuccess = true;

				if (iTemp > 0) {
					isSuccess = savePurchaseInvoiceDueDateDetailDraft(objPurchaseInvoiceListBean);
					isSuccess = savePurchaseInvoiceDetailDraft(objPurchaseInvoiceListBean, userId);

				}
				objResultBean.setPurchaseInvoiceNo(objPurchaseInvoiceListBean.getPuchaseInvoiceNo());
				objResultBean.setPurchaseInvoiceNoForDraft(purchaseDraftNo);
				objResultBean.setSuccess(isSuccess);
				}
				
				objResultBean.setMessage(sMessage);
			} catch (DataAccessException de) {
				de.printStackTrace();
				objResultBean.setSuccess(false);
				objResultBean.setMessage("Duplicate values occured.");
			}
			
 
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	@Override
	public boolean addDanosPurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceListBean) throws CustomException {
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objPurchaseInvoiceListBean.getCompany());
			String sInvoice = objPurchaseInvoiceListBean.getPuchaseInvoiceNo();
			String sRefNo = getRefernceNo(objPurchaseInvoiceListBean.getCompany(), sInvoice);
			objPurchaseInvoiceListBean.setPuchaseInvoiceNo(sInvoice);
			objPurchaseInvoiceListBean.setRefNo(sRefNo);
			int iTemp = jdbcTemplate.update(
					PurchaseInvoiceQueryUtil.sAddDanaosPurchaseInvoice,
					new Object[] { sInvoice, objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), objPurchaseInvoiceListBean.getPurchaseOrderNo(),
							objPurchaseInvoiceListBean.getSupplier(), objPurchaseInvoiceListBean.getDueDate(), objPurchaseInvoiceListBean.getCurrency(),
							objPurchaseInvoiceListBean.getExchangeRate(), userId, objPurchaseInvoiceListBean.getPartyInvoiceNo(), objPurchaseInvoiceListBean.getPartyInvoiceDate(),
							objPurchaseInvoiceListBean.getBcAmount(), objPurchaseInvoiceListBean.getTcAmount(), objPurchaseInvoiceListBean.getCompany(),
							objPurchaseInvoiceListBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, "YES",
							objPurchaseInvoiceListBean.getDanaosInvoiceNo(), sRefNo });

			savePurchaseInvoiceCreditHeaderProcedureCall(objPurchaseInvoiceListBean);
			if (iTemp > 0) {
				savePurchaseInvoiceDetail(objPurchaseInvoiceListBean, userId, objPurchaseInvoiceListBean.getPuchaseInvoiceDate());

			}
		} catch (Exception e) {
			System.out.println(e);
			// //LOGGER.error("Error in Add Account Head Master", e);
			throw new CustomException("Error in Add Danaos PIN");
		}

		return true;

	}

	private boolean savePurchaseInvoiceCreditHeaderProcedureCall(PurchaseInvoiceListBean objPurchaseInvoiceListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objPurchaseInvoiceListBean.getPuchaseInvoiceNo());

			objGeneralLedgerProcedureBean.setCurrencyCode(objPurchaseInvoiceListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objPurchaseInvoiceListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objPurchaseInvoiceListBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objPurchaseInvoiceListBean.getTcAmount());

			objGeneralLedgerProcedureBean.setLedgerDate(objPurchaseInvoiceListBean.getPuchaseInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objPurchaseInvoiceListBean.getSupplier());
			objGeneralLedgerProcedureBean.setNarration(objPurchaseInvoiceListBean.getDescription());
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(objPurchaseInvoiceListBean.getPartyInvoiceDate());
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(objPurchaseInvoiceListBean.getPartyInvoiceNo());
			objGeneralLedgerProcedureBean.setRefNo(objPurchaseInvoiceListBean.getRefNo());
			objGeneralLedgerProcedureBean.setTradeflag(objPurchaseInvoiceListBean.isTradeflag());
			objGeneralLedgerProcedureBean.setLocalAmount(objPurchaseInvoiceListBean.getLocalAmount());

			System.out.println("LEDGERdATE::::::::::::::::" + objGeneralLedgerProcedureBean.getLedgerDate());
			System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::"
					+ CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1));
			String dbName = jdbcTemplate.queryForObject("SELECT current_database()", String.class);
			System.out.println("Connected Database: " + dbName);

			
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());
			
			jdbcTemplate.queryForList(
					PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW,
					new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(), 0.0,
							objGeneralLedgerProcedureBean.getTcAmount(), 0.0, objGeneralLedgerProcedureBean.getBcAmount(), "INSERT",
							objGeneralLedgerProcedureBean.getLedgerDate(), 0,
							objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(),
							objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
							objGeneralLedgerProcedureBean.getPartyInvoiceDate(),
							objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.isTradeflag(),0.0,objGeneralLedgerProcedureBean.getLocalAmount()});

			isSuccess = true;
			// isSuccess =
			// GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean,
			// conn);

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
			isSuccess = false;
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

	private boolean savePurchaseInvoiceDueDateDetail(PurchaseInvoiceListBean objPurchaseInvoiceListBean) {
		boolean isSuccess = false;
		List<PurchaseInvDueDateBean> lPINDueDateList = new ArrayList<>();
		if (objPurchaseInvoiceListBean.getPurInvDueDateDtls() != null && objPurchaseInvoiceListBean.getPurInvDueDateDtls().size() > 0) {
			lPINDueDateList = objPurchaseInvoiceListBean.getPurInvDueDateDtls();
		}

		try {
			for (PurchaseInvDueDateBean objPINDueDateBean : lPINDueDateList) {
				if (objPINDueDateBean.getMultiDueDate() != null) {
					String slNo = String.valueOf(objPINDueDateBean.getSlNo());
					objPINDueDateBean.setInvoiceNoWithDue(objPurchaseInvoiceListBean.getPuchaseInvoiceNo() + "_" + slNo);

					int i = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PUR_INV_DUE_DATE_DTL, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo(),
							objPINDueDateBean.getMultiDueDate(), objPINDueDateBean.getDueTcamount(), objPINDueDateBean.getDueBcamount(), objPINDueDateBean.getSlNo(),
							objPINDueDateBean.getInvoiceNoWithDue() });
					if (i > 0)
						isSuccess = true;
				}

			}

		} catch (DataAccessException ae) {
			isSuccess = false;
			//LOGGER.error("Error In Insert PIN Due Date", ae);
		}
		return isSuccess;
	}

	private boolean savePurchaseInvoiceDueDateDetailDraft(PurchaseInvoiceListBean objPurchaseInvoiceListBean) {
		boolean isSuccess = false;
		List<PurchaseInvDueDateBean> lPINDueDateList = new ArrayList<>();
		if (objPurchaseInvoiceListBean.getPurInvDueDateDtls() != null && objPurchaseInvoiceListBean.getPurInvDueDateDtls().size() > 0) {
			lPINDueDateList = objPurchaseInvoiceListBean.getPurInvDueDateDtls();
		}

		try {
			for (PurchaseInvDueDateBean objPINDueDateBean : lPINDueDateList) {
				if (objPINDueDateBean.getMultiDueDate() != null) {
					String slNo = String.valueOf(objPINDueDateBean.getSlNo());
					objPINDueDateBean.setInvoiceNoWithDue(objPurchaseInvoiceListBean.getPurchaseDraftNo() + "_" + slNo);

					int i = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PUR_INV_DUE_DATE_DTL_TEMP, new Object[] { objPurchaseInvoiceListBean.getPurchaseDraftNo(),
							objPINDueDateBean.getMultiDueDate(), objPINDueDateBean.getDueTcamount(), objPINDueDateBean.getDueBcamount(), objPINDueDateBean.getSlNo(),
							objPINDueDateBean.getInvoiceNoWithDue() });
					if (i > 0)
						isSuccess = true;
				}

			}

		} catch (DataAccessException ae) {
			isSuccess = false;
			//LOGGER.error("Error In Insert PIN Due Date", ae);
			System.out.println("Error In Insert PIN Due Date");
		}
		return isSuccess;
	}

	public boolean savePurchaseInvoiceDetail(PurchaseInvoiceListBean objPurchaseInvoiceListBean, String userId, String recDtae) {

		// code added for inter-company transaction
		int iCounter = 0;
		int siNo = 1;
		String sCompanyCode = "";
		boolean isSuccess = false;
		boolean isInterCompanyTransaction = false;
		List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
		try {
			List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {

				// code added for inter-company transaction
				if (!(objPurchaseInvoiceListBean.getCompany().equals(objPurchaseInvoiceDetailBean.getCompanyCode()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					String creditaccount = "";
					String debitaccount = "";
					String debitnarration = "";
					String creditnarration = "";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseInvoiceDetailBean.getCompanyCode() });
					for (Map row : rowsdata) {
						debitaccount = String.valueOf(row.get("account_head"));
						debitnarration = String.valueOf(row.get("intra_name"));
					}

					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseInvoiceListBean.getCompany() });
					for (Map row : rowsdata1) {
						creditaccount = String.valueOf(row.get("account_head"));
						creditnarration = String.valueOf(row.get("intra_name"));
					}

					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objPurchaseInvoiceDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objPurchaseInvoiceDetailBean.getExchangeRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					//objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
					objJournalVoucherCreditBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
					objJournalVoucherCreditBean.setTcCreditAmount(objPurchaseInvoiceDetailBean.getTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objPurchaseInvoiceDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objPurchaseInvoiceDetailBean.getVoyageCode());
					objJournalVoucherCreditBean.setVesselCode(objPurchaseInvoiceDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objPurchaseInvoiceDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objPurchaseInvoiceDetailBean.getBcAmount());
					// objJournalVoucherCreditBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objPurchaseInvoiceDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objPurchaseInvoiceDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objPurchaseInvoiceDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objPurchaseInvoiceDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objPurchaseInvoiceDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objPurchaseInvoiceDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objPurchaseInvoiceDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objPurchaseInvoiceDetailBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objPurchaseInvoiceDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objPurchaseInvoiceDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objPurchaseInvoiceDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objPurchaseInvoiceDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objPurchaseInvoiceDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objPurchaseInvoiceDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objPurchaseInvoiceDetailBean.getExchangeRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objPurchaseInvoiceDetailBean.getTcAmount());
					//objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + debitnarration);
					objJournalVoucherDebitBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objPurchaseInvoiceDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objPurchaseInvoiceDetailBean.getVoyageCode());
					objJournalVoucherDebitBean.setVesselCode(objPurchaseInvoiceDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objPurchaseInvoiceDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objPurchaseInvoiceDetailBean.getBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					// objJournalVoucherDebitBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objPurchaseInvoiceDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objPurchaseInvoiceDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objPurchaseInvoiceDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objPurchaseInvoiceDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objPurchaseInvoiceDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objPurchaseInvoiceDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objPurchaseInvoiceDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
					objJournalVoucherDebitBean.setCostCenter(objPurchaseInvoiceDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objPurchaseInvoiceDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objPurchaseInvoiceDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objPurchaseInvoiceDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objPurchaseInvoiceDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherDebitBean);

					// VAT credit entry

					if (objPurchaseInvoiceDetailBean.isVatCheck()) {
						if (objPurchaseInvoiceDetailBean.getVatTaxAcctCode() != null && !objPurchaseInvoiceDetailBean.getVatTaxAcctCode().equalsIgnoreCase(""))
						// VAT credit entry
						{
							JournalVoucherBean objJournalVoucherCreditVatBean = new JournalVoucherBean();
							objJournalVoucherCreditVatBean.setAccountCode(objPurchaseInvoiceDetailBean.getVatTaxAcctCode());
							objJournalVoucherCreditVatBean.setCurrency("AED");
							objJournalVoucherCreditVatBean.setExchangeRate(objPurchaseInvoiceDetailBean.getVatTaxExcRate());
							objJournalVoucherCreditVatBean.setTcDebitAmount(0.0);
							//objJournalVoucherCreditVatBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
							objJournalVoucherCreditVatBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
							objJournalVoucherCreditVatBean.setTcCreditAmount(objPurchaseInvoiceDetailBean.getVatTaxAmount());
							objJournalVoucherCreditVatBean.setDepartmentCode(null);
							objJournalVoucherCreditVatBean.setVoyageCode(null);
							objJournalVoucherCreditVatBean.setVesselCode(null);
							objJournalVoucherCreditVatBean.setSectorCode(null);
							objJournalVoucherCreditVatBean.setSubGroupAccount(objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4));
							objJournalVoucherCreditVatBean.setBcDebitAmount(0.0);
							objJournalVoucherCreditVatBean.setBcCreditAmount(objPurchaseInvoiceDetailBean.getVatTaxBcAmount());
							// objJournalVoucherCreditVatBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
							objJournalVoucherCreditVatBean.setEmployeeCode(null);
							objJournalVoucherCreditVatBean.setPortCode(null);
							objJournalVoucherCreditVatBean.setAgentCode(null);
							objJournalVoucherCreditVatBean.setCountryCode(null);
							objJournalVoucherCreditVatBean.setCustomerCode(null);
							objJournalVoucherCreditVatBean.setSupplierCode(null);
							objJournalVoucherCreditVatBean.setDesignationCode(null);
							objJournalVoucherCreditVatBean.setCompanyCode(objPurchaseInvoiceDetailBean.getCompanyCode());
							objJournalVoucherCreditVatBean.setCostCenter(null);
							objJournalVoucherCreditVatBean.setQuantityGO(null);
							objJournalVoucherCreditVatBean.setQuantityFO(null);
							objJournalVoucherCreditVatBean.setPortSequence(null);
							objJournalVoucherCreditVatBean.setAssetCode(null);
							lJournalVoucherList.add(objJournalVoucherCreditVatBean);

							// VAT debit entry
							JournalVoucherBean objJournalVoucherDebitVatBean = new JournalVoucherBean();
							objJournalVoucherDebitVatBean.setAccountCode(objPurchaseInvoiceDetailBean.getVatTaxAcctCode());
							objJournalVoucherDebitVatBean.setCurrency("AED");
							objJournalVoucherDebitVatBean.setExchangeRate(objPurchaseInvoiceDetailBean.getVatTaxExcRate());
							objJournalVoucherDebitVatBean.setTcDebitAmount(objPurchaseInvoiceDetailBean.getVatTaxAmount());
							//objJournalVoucherDebitVatBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
							objJournalVoucherDebitVatBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
							objJournalVoucherDebitVatBean.setTcCreditAmount(0.0);
							objJournalVoucherDebitVatBean.setDepartmentCode(null);
							objJournalVoucherDebitVatBean.setVoyageCode(null);
							objJournalVoucherDebitVatBean.setVesselCode(null);
							objJournalVoucherDebitVatBean.setSectorCode(null);
							objJournalVoucherDebitVatBean.setSubGroupAccount(objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4));
							objJournalVoucherDebitVatBean.setBcDebitAmount(objPurchaseInvoiceDetailBean.getVatTaxBcAmount());
							objJournalVoucherDebitVatBean.setBcCreditAmount(0.0);
							// objJournalVoucherDebitVatBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
							objJournalVoucherDebitVatBean.setEmployeeCode(null);
							objJournalVoucherDebitVatBean.setPortCode(null);
							objJournalVoucherDebitVatBean.setAgentCode(null);
							objJournalVoucherDebitVatBean.setCountryCode(null);
							objJournalVoucherDebitVatBean.setCustomerCode(null);
							objJournalVoucherDebitVatBean.setSupplierCode(null);
							objJournalVoucherDebitVatBean.setDesignationCode(null);
							objJournalVoucherDebitVatBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
							objJournalVoucherDebitVatBean.setCostCenter(null);
							objJournalVoucherDebitVatBean.setQuantityGO(null);
							objJournalVoucherDebitVatBean.setQuantityFO(null);
							objJournalVoucherDebitVatBean.setPortSequence(null);
							objJournalVoucherDebitVatBean.setAssetCode(null);
							lJournalVoucherList.add(objJournalVoucherDebitVatBean);

						}
					}

				}

				objPurchaseInvoiceDetailBean.setSubGrpCode(objPurchaseInvoiceDetailBean.getAccountHeadCode().substring(0, 4));
				if (objPurchaseInvoiceDetailBean.getShortDetail() == null || objPurchaseInvoiceDetailBean.getShortDetail().equalsIgnoreCase("")) {
					objPurchaseInvoiceDetailBean.setShortDetail("TEST");
				}
				
				if(userId.equalsIgnoreCase("E956") && objPurchaseInvoiceListBean.getCompany().equalsIgnoreCase("C0028")){
					objPurchaseInvoiceListBean.setTradeflag(true);
				}
				
				if(objPurchaseInvoiceDetailBean.getPortCode()!=null){
				if(objPurchaseInvoiceDetailBean.getPortCode().contains("-")){
					String[] polseq=objPurchaseInvoiceDetailBean.getPortCode().split("-");
					objPurchaseInvoiceDetailBean.setPortSequence(polseq[0]);
					objPurchaseInvoiceDetailBean.setPortCode(polseq[1]);
					}
				}

				int iPinDtl = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL_VAT, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo(),
						objPurchaseInvoiceDetailBean.getAccountHeadCode(), objPurchaseInvoiceDetailBean.getShortDetail(), objPurchaseInvoiceDetailBean.getCurrency(),
						objPurchaseInvoiceDetailBean.getExchangeRate(), objPurchaseInvoiceDetailBean.getBcAmount(), objPurchaseInvoiceDetailBean.getTcAmount(),
						objPurchaseInvoiceDetailBean.getDepartmentCode(), objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(),
						objPurchaseInvoiceDetailBean.getSectorCode(), objPurchaseInvoiceDetailBean.getSubGrpCode(), siNo, objPurchaseInvoiceDetailBean.getSubAccountCode(),
						objPurchaseInvoiceDetailBean.getEmployeeCode(), objPurchaseInvoiceDetailBean.getPortCode(), objPurchaseInvoiceDetailBean.getAgentCode(),
						objPurchaseInvoiceDetailBean.getCountryCode(), objPurchaseInvoiceDetailBean.getCustomerCode(), objPurchaseInvoiceDetailBean.getSupplierCode(),
						objPurchaseInvoiceDetailBean.getDesignationCode(), objPurchaseInvoiceDetailBean.getCompanyCode(), objPurchaseInvoiceDetailBean.getCostCenter(),
						objPurchaseInvoiceDetailBean.getQuantityGO(), objPurchaseInvoiceDetailBean.getQuantityFO(), objPurchaseInvoiceDetailBean.getPortSequence(),
						objPurchaseInvoiceListBean.getRefNo(), objPurchaseInvoiceDetailBean.getAssetCode(), objPurchaseInvoiceDetailBean.getFromDate(),
						objPurchaseInvoiceDetailBean.getToDate(), objPurchaseInvoiceDetailBean.getVatTaxPercent(), objPurchaseInvoiceDetailBean.getVatTaxExcRate(),
						objPurchaseInvoiceDetailBean.getVatTaxAmount(), objPurchaseInvoiceDetailBean.getVatTaxBcAmount(),objPurchaseInvoiceDetailBean.getJvType(),objPurchaseInvoiceDetailBean.getLocalAmt() });
				siNo++;
				if (objPurchaseInvoiceDetailBean.isVatCheck()) {
					jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo(),
							objPurchaseInvoiceDetailBean.getVatTaxAcctCode(), objPurchaseInvoiceDetailBean.getShortDetail(), "AED",
							objPurchaseInvoiceDetailBean.getVatTaxExcRate(), objPurchaseInvoiceDetailBean.getVatTaxBcAmount(), objPurchaseInvoiceDetailBean.getVatTaxAmount(),
							null, objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(), null, objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4), siNo, objPurchaseInvoiceDetailBean.getSubAccountCode(), null,
							null, null, null, null, null, null, objPurchaseInvoiceDetailBean.getCompanyCode(), null, null, null, null, objPurchaseInvoiceListBean.getRefNo(), null,
							null, null ,objPurchaseInvoiceDetailBean.getJvType(), objPurchaseInvoiceDetailBean.getVatTaxAmount()});
					siNo++;
				}
				
				if(userId.equalsIgnoreCase("E956") && objPurchaseInvoiceDetailBean.getCompanyCode().equalsIgnoreCase("C0028")){
					objPurchaseInvoiceListBean.setTradeflag(true);
				}

				if (iPinDtl > 0) {
					isSuccess = true;

					UserLog userLog = userlogDao.userLogForInsert(objPurchaseInvoiceDetailBean, objPurchaseInvoiceListBean.getPuchaseInvoiceNo(), userId);
					auditLogDao.auditLogForInsert(objPurchaseInvoiceDetailBean, userLog, null);
				}

				iCounter++;

			}

			// Auto generated jv for inter-company transaction
			if (isInterCompanyTransaction) {
				try {
					String journalNumber = generateJournalVoucherNumber_New(objPurchaseInvoiceListBean.getCompany(), recDtae);
					String journalRefNo = getJournalRefernceNo(objPurchaseInvoiceListBean.getCompany(), journalNumber);
					int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_JV_MODULE,
							new Object[] { journalNumber, objPurchaseInvoiceListBean.getPuchaseInvoiceDate(), AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId,
									objPurchaseInvoiceListBean.getCompany(), journalRefNo,objPurchaseInvoiceListBean.isTradeflag(),null});

					int iJvDtlCount = 1;
					for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
						jdbcTemplate.update(
								JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
										objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
										objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(),
										objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
										objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
										objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo, objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit() });

						iJvDtlCount++;
					}
					
					
					if(objPurchaseInvoiceListBean.isTradeflag()){
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo() });
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo() });
					}

					// updating Purchase Invoice hdr table- for relating jv.no

					jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_JVNO_PURCHASE_INV_HDR, new Object[] { journalNumber, objPurchaseInvoiceListBean.getPuchaseInvoiceNo() });
				} catch (Exception e) {
					isSuccess = false;
					e.printStackTrace();
				}
			}
			
			

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
		}
		return true;
	}

	public boolean savePurchaseInvoiceDetailDraft(PurchaseInvoiceListBean objPurchaseInvoiceListBean, String userId) {

		// code added for inter-company transaction
		int iCounter = 0;
		String acctHead = "";
		int siNo=1;
		boolean isSuccess = false;
		try {
			List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
			try {
				for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
					if (!objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("")) {
						objPurchaseInvoiceDetailBean.setSubGrpCode(objPurchaseInvoiceDetailBean.getAccountHeadCode().substring(0, 4));
						acctHead = objPurchaseInvoiceDetailBean.getSubGrpCode();
					}
					if (objPurchaseInvoiceDetailBean.getShortDetail() == null || objPurchaseInvoiceDetailBean.getShortDetail().equalsIgnoreCase("")) {
						objPurchaseInvoiceDetailBean.setShortDetail("TEST");
					}
					System.out.println(objPurchaseInvoiceListBean.getPurchaseDraftNo());
					
				  if(objPurchaseInvoiceDetailBean.getPortCode()!=null){
					if(objPurchaseInvoiceDetailBean.getPortCode().contains("-")){
						String[] polseq=objPurchaseInvoiceDetailBean.getPortCode().split("-");
						objPurchaseInvoiceDetailBean.setPortSequence(polseq[0]);
						objPurchaseInvoiceDetailBean.setPortCode(polseq[1]);
						}
				  }

					int iPinDtl = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL_TEMP, new Object[] { objPurchaseInvoiceListBean.getPurchaseDraftNo(),
							objPurchaseInvoiceDetailBean.getAccountHeadCode(), objPurchaseInvoiceDetailBean.getShortDetail(), objPurchaseInvoiceDetailBean.getCurrency(),
							objPurchaseInvoiceDetailBean.getExchangeRate(), objPurchaseInvoiceDetailBean.getBcAmount(), objPurchaseInvoiceDetailBean.getTcAmount(),
							objPurchaseInvoiceDetailBean.getDepartmentCode(), objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(),
							objPurchaseInvoiceDetailBean.getSectorCode(), acctHead, siNo, objPurchaseInvoiceDetailBean.getSubAccountCode(),
							objPurchaseInvoiceDetailBean.getEmployeeCode(), objPurchaseInvoiceDetailBean.getPortCode(), objPurchaseInvoiceDetailBean.getAgentCode(),
							objPurchaseInvoiceDetailBean.getCountryCode(), objPurchaseInvoiceDetailBean.getCustomerCode(), objPurchaseInvoiceDetailBean.getSupplierCode(),
							objPurchaseInvoiceDetailBean.getDesignationCode(), objPurchaseInvoiceDetailBean.getCompanyCode(), objPurchaseInvoiceDetailBean.getCostCenter(),
							objPurchaseInvoiceDetailBean.getQuantityGO(), objPurchaseInvoiceDetailBean.getQuantityFO(), objPurchaseInvoiceDetailBean.getPortSequence(),
							objPurchaseInvoiceListBean.getRefNo(), objPurchaseInvoiceDetailBean.getAssetCode(), objPurchaseInvoiceDetailBean.getFromDate(),
							objPurchaseInvoiceDetailBean.getToDate(),objPurchaseInvoiceDetailBean.getVatTaxPercent(),objPurchaseInvoiceDetailBean.getVatTaxExcRate(),
							objPurchaseInvoiceDetailBean.getVatTaxAmount(),objPurchaseInvoiceDetailBean.getVatTaxBcAmount(),objPurchaseInvoiceDetailBean.getJvType(),objPurchaseInvoiceDetailBean.getLocalAmt()});

				
					siNo++;
					if (objPurchaseInvoiceDetailBean.isVatCheck() && !"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objPurchaseInvoiceDetailBean.getVatTaxAcctCode()))) {
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL_TEMP, new Object[] { objPurchaseInvoiceListBean.getPurchaseDraftNo(),
								objPurchaseInvoiceDetailBean.getVatTaxAcctCode(), objPurchaseInvoiceDetailBean.getShortDetail(), "AED",
								objPurchaseInvoiceDetailBean.getVatTaxExcRate(), objPurchaseInvoiceDetailBean.getVatTaxBcAmount(), objPurchaseInvoiceDetailBean.getVatTaxAmount(),
								null, null, null, null, objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4), siNo, objPurchaseInvoiceDetailBean.getSubAccountCode(), null,
								null, null, null, null, null, null, objPurchaseInvoiceDetailBean.getCompanyCode(), null, null, null, null, objPurchaseInvoiceListBean.getRefNo(), null,
								null, null,null,null,null,null,objPurchaseInvoiceDetailBean.getJvType(), objPurchaseInvoiceDetailBean.getVatTaxAmount()});
						siNo++;
					}
					if (iPinDtl > 0) {
						isSuccess = true;

						UserLog userLog = userlogDao.userLogForInsert(objPurchaseInvoiceDetailBean, objPurchaseInvoiceListBean.getPurchaseDraftNo(), userId);
						auditLogDao.auditLogForInsert(objPurchaseInvoiceDetailBean, userLog, null);
					}

					iCounter++;

				}
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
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

	public String generatePaymentOrderNo(String sIndexCode, int ilengthOfCode) {
		String sPaymentNo = "";
		String sStartNo = sIndexCode + "0001";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PaymentInformationQueryUtil.GENERATE_PAYMENT_NO, new Object[] { sStartNo, ilengthOfCode - 1, sIndexCode,
				ilengthOfCode, sIndexCode + "%" });
		for (Map row : rows) {
			sPaymentNo = (String) row.get("PONUMBER");
		}
		return sPaymentNo;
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

	@Override
	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	public String generateJournalVoucherNumber(String sCompanyCode) throws CustomException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn = "", sJVYear = "", sJVstartingNo = "";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName + "MJV";
				sJVYear = sLocnName + "MJV" + sCurrentYear;
				sJVstartingNo = sLocnName + "MJV" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	public String generateJournalVoucherNumber_New(String sCompanyCode, String recDate) throws CustomException, ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn = "", sJVYear = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(recDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String receiptDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJV" + receiptDate + "%";
				sJVLocn = sLocnName + "MJV";
				sJVYear = sLocnName + "MJV" + receiptDate;
				sJVstartingNo = sLocnName + "MJV" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + receiptDate + "%";
				sJVYear = "MJV" + receiptDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + receiptDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW, new Object[] { sJVstartingNo, sJVLocn,
						sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn);
				for (Map row : rows) {
					PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
					bean.setId((String) row.get("accountHeadCode"));
					bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
					bean.setAccountHeadCode((String) row.get("accountHeadCode"));
					bean.setAccountHeadName((String) row.get("accountHeadName"));
					bean.setCurrency((String) row.get("currency"));
					if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
						bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
					}
					bean.setAcctType((String) row.get("acct_head_for"));
					
					acctDrpDwn.add(bean);
				}
			} else {
				List<Map<String, Object>> rows= null;
				if("E739".equalsIgnoreCase(userDetails.getUserId()) || "E849".equalsIgnoreCase(userDetails.getUserId()) || "E1150".equalsIgnoreCase(userDetails.getUserId())) {
					rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra);
				}else {
						rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI);
				}
				for (Map row : rows) {
					PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
					bean.setId((String) row.get("accountHeadCode"));
					bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
					bean.setAccountHeadCode((String) row.get("accountHeadCode"));
					bean.setAccountHeadName((String) row.get("accountHeadName"));
					bean.setCurrency((String) row.get("currency"));
					if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
						bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
					}
					bean.setAcctType((String) row.get("acct_head_for"));
					acctDrpDwn.add(bean);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}
	
	public PurchaseInvoiceListBean getVoyagecheck(String voyageCode,String accountcode){
		boolean voyagecheck=false;
		PurchaseInvoiceListBean bean=new PurchaseInvoiceListBean(); 
		try{ 
			int count1=jdbcTemplate.queryForObject("select count(acct_head_for) from account_head_master where acct_head_code='"+accountcode+"' and acct_head_for='P' and acct_head_code like '50%'", Integer.class);

			if(count1>0){
			int count=jdbcTemplate.queryForObject("select count(*) from Pending_wpr where voyage='"+voyageCode+"' and null_or_empty(locked_by)=false and null_or_empty(unlocked_by)=true ", Integer.class);
			if(count>0){
				voyagecheck=true;
				String date=jdbcTemplate.queryForObject("select to_char(approved_dt,'DD/MM/YYYY') as approvedt from Pending_wpr where voyage='"+voyageCode+"' and null_or_empty(locked_by)=false and null_or_empty(unlocked_by)=true", String.class);
				bean.setSuccess(voyagecheck);
				bean.setDate(date);
			}else{
				voyagecheck=false;
				bean.setSuccess(voyagecheck);
			}
			}else{
				voyagecheck=false;
				bean.setSuccess(voyagecheck);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnNew(String sCompanyCode) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn);
				for (Map row : rows) {
					PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
					bean.setId((String) row.get("accountHeadCode"));
					bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
					bean.setAccountHeadCode((String) row.get("accountHeadCode"));
					bean.setAccountHeadName((String) row.get("accountHeadName"));
					bean.setCurrency((String) row.get("currency"));
					if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
						bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
					}
					bean.setAcctType((String) row.get("acct_head_for"));
					
					acctDrpDwn.add(bean);
				}
			} else {
				List<Map<String, Object>> rows= null;
				if("E739".equalsIgnoreCase(userDetails.getUserId()) || "E849".equalsIgnoreCase(userDetails.getUserId()) || "E1150".equalsIgnoreCase(userDetails.getUserId())) {
					if (sCompanyCode.equalsIgnoreCase("C0029")) {
						rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra_New);
					} else {
						rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra);
					}
				}else {
						rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI);
				}
				for (Map row : rows) {
					PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
					bean.setId((String) row.get("accountHeadCode"));
					bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
					bean.setAccountHeadCode((String) row.get("accountHeadCode"));
					bean.setAccountHeadName((String) row.get("accountHeadName"));
					bean.setCurrency((String) row.get("currency"));
					if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
						bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
					}
					bean.setAcctType((String) row.get("acct_head_for"));
					acctDrpDwn.add(bean);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountList() throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_bp);
			for (Map row : rows) {
				PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
				bean.setId((String) row.get("accountHeadCode"));
				bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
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
	public String getInvoiceNo_New(String receiptDateyear, String Location) throws CustomException, ParseException {
		String invoiceNo = "";

		System.out.println("Inside new method");
		/*
		 * DateFormat formatter; formatter = new SimpleDateFormat("dd/MM/yyyy");
		 * Date date = formatter.parse(fullYear); SimpleDateFormat df = new
		 * SimpleDateFormat("yyyy"); String receiptDateyear = df.format(date);
		 */

		String sLocnName = Location.substring(0, 2);
		String sPINstartingNo = "", sPINLocn = "", sPINLocnLike = "";
		if (!sLocnName.equalsIgnoreCase("DU")) {
			// SIPIN16, SIPIN16%
			String sIndex = sLocnName + "PIN" + receiptDateyear.substring(2);
			String sIndexWithPer = sLocnName + "PIN" + receiptDateyear.substring(2) + "%";
			int sindexLength = sIndex.length() + 1;
			sPINstartingNo = sLocnName + "PIN" + receiptDateyear.substring(2);
			sPINLocn = sLocnName + "PIN";
			sPINLocnLike = sLocnName + "PIN" + receiptDateyear.substring(2) + "%";
			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO, new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
		} else {
			String sIndex = "PIN" + receiptDateyear.substring(2);
			String sIndexWithPer = "PIN" + receiptDateyear.substring(2) + "%";
			int sindexLength = sIndex.length() + 1;
			sPINstartingNo = "PIN" + receiptDateyear.substring(2);
			sPINLocn = "PIN";
			sPINLocnLike = "PIN" + receiptDateyear.substring(2) + "%";

			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_DUBAI, new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike },
					String.class);
		}

		return invoiceNo;
	}

	@Override
	public String getInvoiceNo(String fullYear, String Location) throws CustomException, ParseException {
		String invoiceNo = "";

		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(fullYear);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);

		String sLocnName = Location.substring(0, 2);
		String sPINstartingNo = "", sPINLocn = "", sPINLocnLike = "";
		if (!sLocnName.equalsIgnoreCase("DU")) {
			// SIPIN16, SIPIN16%

			if (sLocnName.equalsIgnoreCase("SI")) {
				sPINstartingNo = "MSIPIN" + receiptDateyear.substring(2);
				sPINLocn = "MSIPIN";
				sPINLocnLike = "MSIPIN" + receiptDateyear.substring(2) + "%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_SIN_MALAYSIA,
						new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
			} else if (sLocnName.equalsIgnoreCase("SI")) {
				sPINstartingNo = "HOPIN" + receiptDateyear.substring(2);
				sPINLocn = "HOPIN";
				sPINLocnLike = "HOPIN" + receiptDateyear.substring(2) + "%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_SIN_MALAYSIA,
						new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
			}
			else if (sLocnName.equalsIgnoreCase("CH")) {
				sPINstartingNo = "MCHPIN" + receiptDateyear.substring(2);
				sPINLocn = "MCHPIN";
				sPINLocnLike = "MCHPIN" + receiptDateyear.substring(2) + "%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_SIN_MALAYSIA,
						new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
			}

		} else {
			String sIndex = "MPIN" + receiptDateyear.substring(2);
			String sIndexWithPer = "MPIN" + receiptDateyear.substring(2) + "%";
			int sindexLength = sIndex.length() + 1;
			sPINstartingNo = "MPIN" + receiptDateyear.substring(2);
			sPINLocn = "MPIN";
			sPINLocnLike = "MPIN" + receiptDateyear.substring(2) + "%";

			invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_DUBAI, new Object[] { sPINstartingNo, sPINLocn, sPINLocnLike },
					String.class);
		}

		return invoiceNo;
	}

	@Override
	public String getRefernceNo(String sCompanyCode, String sInvoiceNo) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO_FEEDER, String.class);
		}
		// else if (lOwnersCompany.contains(sCompanyCode)) {
		// refno =
		// jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO_OWNERS,
		// String.class);
		// }
		else {
			refno = sInvoiceNo;
		}

		return refno;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrList(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String str = "";
		List<Map<String, Object>> rows = null;
		try {
			String maxPINdubai = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_MAX_PIN_DU, new Object[] {}, String.class);
			String maxPINsin = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_MAX_PIN_SINGAPORE, new Object[] {}, String.class);

			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_2017, new Object[] { userId, formCode });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				if (row.get("puchaseInvoiceNo").equals(maxPINdubai) || row.get("puchaseInvoiceNo").equals(maxPINsin)) {
					objPurchaseInvoiceBean.setDelete(true);
				} else {
					objPurchaseInvoiceBean.setDelete(false);
				}
				objPurchaseInvoiceBean.setPuchaseInvoiceNo((String) row.get("puchaseInvoiceNo"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setReversedFor((String) row.get("reversedFor"));
				objPurchaseInvoiceBean.setCreatedBy((String) row.get("createdBy"));
				objPurchaseInvoiceBean.setVerified((boolean) row.get("isVerified"));
				objPurchaseInvoiceBean.setFileexist((Boolean) row.get("fileexist"));
				objPurchaseInvoiceBean.setClaimid((String) row.get("claimid"));
				objPurchaseInvoiceBean.setApprovedby((String) row.get("approvedby"));
				objPurchaseInvoiceBean.setAgentCorrectionId((String) row.get("agentCorrectionId"));
				objPurchaseInvoiceBean.setPayment_order_no((String) row.get("payment_order_no"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}
			try {
				PurchaseInvoiceListBean beanLog = new PurchaseInvoiceListBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			e.printStackTrace();
			throw new CustomException("Error in Get Account Head Master");
		}
		return purInvLstListBean;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrListAll(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String str = "";
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrListAll, new Object[] { userId, formCode });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPuchaseInvoiceNo((String) row.get("puchaseInvoiceNo"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setReversedFor((String) row.get("reversedFor"));
				objPurchaseInvoiceBean.setCreatedBy((String) row.get("createdBy"));
				objPurchaseInvoiceBean.setVerified((boolean) row.get("isVerified"));
				objPurchaseInvoiceBean.setFileexist((Boolean) row.get("fileexist"));
				objPurchaseInvoiceBean.setClaimid((String) row.get("claimid"));
				objPurchaseInvoiceBean.setAgentCorrectionId((String) row.get("agentCorrectionId"));
				objPurchaseInvoiceBean.setApprovedby((String) row.get("approvedby"));
				objPurchaseInvoiceBean.setPayment_order_no((String) row.get("payment_order_no"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
            e.printStackTrace();
			throw new CustomException("Error in Get Account Head Master");
		}
		return purInvLstListBean;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftList(String formCode, String userId) {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft, new Object[] { formCode, userId });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setPuchaseInvoiceNo((String) row.get("puchaseInvoiceNo"));
				objPurchaseInvoiceBean.setVoyageName((String) row.get("voyageName"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setCreatedBy((String) row.get("createdBy"));
				objPurchaseInvoiceBean.setCreatedName((String) row.get("createdName"));
				objPurchaseInvoiceBean.setCreatedDt((String) row.get("createdDt"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				objPurchaseInvoiceBean.setFilecount(Integer.parseInt(row.get("filecount").toString()));
				objPurchaseInvoiceBean.setClaimid((String) row.get("claimid"));
				objPurchaseInvoiceBean.setAgentCorrectionId((String) row.get("agentCorrectionId"));
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}
			
			for(PurchaseInvoiceListBean objPurchaseInvoiceListBean : purInvLstListBean) {
				if(objPurchaseInvoiceListBean.getFilecount() > 0) {
				List<PurchaseInvoiceListBean> fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileListPurchaseInvoiceList, new Object[] {objPurchaseInvoiceListBean.getPurchaseDraftNo()},
						new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
				objPurchaseInvoiceListBean.setFileList(fileList);
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);

		}
		return purInvLstListBean;
	}

	public ArrayList<PurchaseInvoiceDetailBean> getPurchaseInvDtlList(String purchaseInvoiceNo) throws CustomException {
		ArrayList<PurchaseInvoiceDetailBean> dtlDataList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceDtlList, new Object[] { purchaseInvoiceNo });
			for (Map row : rows) {
				PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
				objPurchaseInvoiceDetailBean.setAccountHeadCode((String) row.get("acct_name"));
				objPurchaseInvoiceDetailBean.setShortDetail((String) row.get("sht_details"));
				objPurchaseInvoiceDetailBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceDetailBean.setExchangeRate((double) row.get("exchange_Rate"));
				objPurchaseInvoiceDetailBean.setBcAmount((double) row.get("bc_amount"));
				objPurchaseInvoiceDetailBean.setTcAmount((double) row.get("tc_amount"));
				objPurchaseInvoiceDetailBean.setVesselCode((String) row.get("vessel"));
				objPurchaseInvoiceDetailBean.setVoyageCode((String) row.get("voyage"));
				objPurchaseInvoiceDetailBean.setSectorCode((String) row.get("sector"));
				objPurchaseInvoiceDetailBean.setSiNo((Integer) row.get("sl_no"));
				objPurchaseInvoiceDetailBean.setSubAccountCode((String) row.get("sub_account_code"));
				dtlDataList.add(objPurchaseInvoiceDetailBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	@Override
	public boolean deletePurchaseInvoice(String invoiceNo) throws CustomException {
		// TODO Auto-generated method stub
		boolean isDeleted = false;

		try {

//			int iTemp = jdbcTemplate.update(
//							PurchaseInvoiceQueryUtil.PENDING_SECOND_LEVEL_CLAIM,
//							new Object[] {invoiceNo});
			

			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurchaseInvoiceDtl, invoiceNo);
			if (val > 0) {
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurchaseInvoiceHdr, invoiceNo);
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.delete_Files1, invoiceNo);
				deleteSavedFile(invoiceNo);
			}
			isDeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isDeleted;
	}
	
	//Delete folder
	public void deleteSavedFile(String invoiceNo) {
		String claim_id = "";
		String filepath = "";
		try {
			
claim_id = objQuotationService.claimIdCheck(invoiceNo);
			
			if (claim_id != null && !claim_id.isEmpty()) {
				
				filepath = ConfigurationProps.exportFilesPath + "/" + claim_id;
				
			}else {
				
				filepath = ConfigurationProps.quotationFilesPath+"/"+invoiceNo;
				
			}
			
			//String filepath = ConfigurationProps.supportFilesPath  + invoiceNo;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {
					} else {
						fileEntry.delete();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * get Company List ***************
	 * 
	 */
	@Override
	public List<PurchaseInvoiceListBean> getCompanyList() throws CustomException {
		try {

			List<PurchaseInvoiceListBean> companyList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sCompanyDropDown, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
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
	public List<PurchaseInvoiceListBean> getSubGroupListDrpDwn() throws CustomException {
		List<PurchaseInvoiceListBean> lSubGroupList = null;
		PurchaseInvoiceListBean bean = null;
		try {

			lSubGroupList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sGetSubGroupAccountList, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Sub Group Acct List", e);
		}
		return lSubGroupList;
	}

	@Override
	public List<PurchaseInvoiceListBean> getSubGrpAccountList(String subGrp) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGrpAcctDtlDrpDwn, new Object[] { subGrp });
			for (Map row : rows) {
				PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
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
	public List<PurchaseInvoiceListBean> getSubAccountList() throws CustomException {
		List<PurchaseInvoiceListBean> lSubAccountList = new ArrayList<>();
		try {

			lSubAccountList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sGetSubAcctList, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
			throw new CustomException("Error in Get lSubAccountList List");
		}
		return lSubAccountList;
	}

	// editttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttt
	@Override
	public PurchaseInvoiceListBean getPurchaseInvoiceDetail(String sPurchaseInvoiceNo) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {
			objPurchaseInvoiceListBean = getPurchaseInvoiceHeaderDetail(sPurchaseInvoiceNo);
			List<PurchaseInvoiceDetailBean> lDetailList = new ArrayList<>();
			lDetailList = getPurchaseInvoiceDetailList(sPurchaseInvoiceNo);
			objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetailList);

		} catch (CustomException e) {
			//LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objPurchaseInvoiceListBean;
	}

	@Override
	public PurchaseInvoiceListBean getPurchaseInvoiceDetailDraft(String sPurchaseInvoiceNo) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {
			if (sPurchaseInvoiceNo.startsWith("DCHPI")) {
				objPurchaseInvoiceListBean = getPurchaseInvoiceHeaderDetailDraftCHA(sPurchaseInvoiceNo);

				List<PurchaseInvoiceDetailBean> lDetailList = new ArrayList<>();
				lDetailList = getPurchaseInvoiceDetailListDraftCHA(sPurchaseInvoiceNo);
				objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetailList);
			} else if (sPurchaseInvoiceNo.startsWith("IPI")) {
				objPurchaseInvoiceListBean = getPINDraftInsuranceApproval(sPurchaseInvoiceNo);

				List<PurchaseInvoiceDetailBean> lDetailList = new ArrayList<>();
				lDetailList = getPINDRaftDTLS_APPROVAL(sPurchaseInvoiceNo);
				objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetailList);
			} else {
				objPurchaseInvoiceListBean = getPurchaseInvoiceHeaderDetailDraft(sPurchaseInvoiceNo);
				List<PurchaseInvoiceDetailBean> lDetailList = new ArrayList<>();
				lDetailList = getPurchaseInvoiceDetailListDraft(sPurchaseInvoiceNo);
				objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetailList);
			}

		} catch (CustomException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objPurchaseInvoiceListBean;
	}

	private PurchaseInvoiceListBean getPurchaseInvoiceHeaderDetailDraft(String sPurchaseInvoiceNo) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {

			objPurchaseInvoiceListBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_HDR_TEMP, new Object[] { sPurchaseInvoiceNo },
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceListBean.setSubAccountCodeList(getSubAccountList());
			objPurchaseInvoiceListBean.setpOList(getPurchaseNoEdit());
			
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { sPurchaseInvoiceNo },new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceListBean.setFileList(fileList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get PUR INV HDR list", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objPurchaseInvoiceListBean;
	}

	public List<PurchaseInvoiceDetailBean> getPurchaseInvoiceDetailListDraft(String purchaseInvoiceNo) throws CustomException {
		List<PurchaseInvoiceDetailBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL_TEMP, new Object[] { purchaseInvoiceNo }, new BeanPropertyRowMapper<>(
					PurchaseInvoiceDetailBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	private PurchaseInvoiceListBean getPurchaseInvoiceHeaderDetail(String sPurchaseInvoiceNo) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {

			objPurchaseInvoiceListBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_HDR, new Object[] { sPurchaseInvoiceNo },
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceListBean.setSubAccountCodeList(getSubAccountList());
			objPurchaseInvoiceListBean.setpOList(getPurchaseNoEdit());
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objPurchaseInvoiceListBean;
	}

	public List<PurchaseInvoiceDetailBean> getPurchaseInvoiceDetailList(String purchaseInvoiceNo) throws CustomException {
		List<PurchaseInvoiceDetailBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL, new Object[] { purchaseInvoiceNo }, new BeanPropertyRowMapper<>(
					PurchaseInvoiceDetailBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	public List<PurchaseInvoiceListBean> getPurchaseNoEdit() throws CustomException {
		try {

			List<PurchaseInvoiceListBean> purchaseNoList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sGetPurchaseNoEdit, new BeanPropertyRowMapper<>(
					PurchaseInvoiceListBean.class));
			return purchaseNoList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
			throw new CustomException("Error in Get Purchase No List");
		}

	}

	@Override
	public boolean updatePurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("purchase Draft Number ++" + objPurchaseInvoiceBean.getPurchaseDraftNo());
			int iTemp = jdbcTemplate.update(
					PurchaseInvoiceQueryUtil.sUpdatePurchaseInvoice,
					new Object[] { objPurchaseInvoiceBean.getPuchaseInvoiceDate(), objPurchaseInvoiceBean.getPurchaseOrderNo(), objPurchaseInvoiceBean.getSupplier(),
							objPurchaseInvoiceBean.getDueDate(), objPurchaseInvoiceBean.getCurrency(), objPurchaseInvoiceBean.getExchangeRate(),
							objPurchaseInvoiceBean.getDescription(), objPurchaseInvoiceBean.getBcAmount(), objPurchaseInvoiceBean.getTcAmount(),
							objPurchaseInvoiceBean.getPartyInvoiceNo(), objPurchaseInvoiceBean.getPartyInvoiceDate(), userDetails.getUserId(), objPurchaseInvoiceBean.getCompany(),
							objPurchaseInvoiceBean.isMsaFlag(),objPurchaseInvoiceBean.getLocalAmount(),objPurchaseInvoiceBean.getPurchaseDraftNo()

					});
			if (iTemp > 0) {
				
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurchaseInvoiceDtl, objPurchaseInvoiceBean.getPurchaseDraftNo());
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.deletePurInvDueDateDtl, objPurchaseInvoiceBean.getPurchaseDraftNo());

				// deletePurchaseInvoiceHeaderProcedureCall(objPurchaseInvoiceBean);
				// savePurchaseInvoiceCreditHeaderProcedureCall(objPurchaseInvoiceBean);
				savePurchaseInvoiceDetailDraft(objPurchaseInvoiceBean, userDetails.getUserId());
				savePurchaseInvoiceDueDateDetailDraft(objPurchaseInvoiceBean);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Add Account Head Master", e);
		}

		return true;
	}

	private boolean deletePurchaseInvoiceHeaderProcedureCall(PurchaseInvoiceListBean objPurchaseInvoiceListBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {

			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objPurchaseInvoiceListBean.getPuchaseInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objPurchaseInvoiceListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objPurchaseInvoiceListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objPurchaseInvoiceListBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objPurchaseInvoiceListBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(objPurchaseInvoiceListBean.getPuchaseInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objPurchaseInvoiceListBean.getSupplier());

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
	public List<PurchaseInvoiceDetailBean> getCurrencyList() {
		List<PurchaseInvoiceDetailBean> currencyList = new ArrayList<>();
		try {

			currencyList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return currencyList;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public PrintPurchaseInvoiceBean getPurchaseInvoiceForView(String purInvoiceNo) {
		PrintPurchaseInvoiceBean objPurchaseInvoiceBean = null;
		List<PurchaseInvoiceDetailBean> lPINDetList = new ArrayList<>();
		List<PurchaseInvoiceDetailBean> lJvList = new ArrayList<>();
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			objPurchaseInvoiceBean = new PrintPurchaseInvoiceBean();

			objPurchaseInvoiceBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_HDR_VIEW, new Object[] { purInvoiceNo },
					new BeanPropertyRowMapper<>(PrintPurchaseInvoiceBean.class));

			if (checkData(objPurchaseInvoiceBean.getDueDate()).isEmpty() || checkData(objPurchaseInvoiceBean.getDueDate()).equals("01/01/0001")) {
				objPurchaseInvoiceBean.setDueDate("");
			}
 
			System.out.println(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL_VIEW);
			lPINDetList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL_VIEW, new Object[] { objPurchaseInvoiceBean.getPuchaseInvoiceNo() },
					new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));

			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : lPINDetList) {
				dTcAmountDtl = dTcAmountDtl + objPurchaseInvoiceDetailBean.getTcAmount();
				dBcAmountDtl = dBcAmountDtl + objPurchaseInvoiceDetailBean.getBcAmount();

			}
			objPurchaseInvoiceBean.setTcAmount(CommonUtil.roundOffValue(dTcAmountDtl, 2).doubleValue());
			objPurchaseInvoiceBean.setBcAmount(CommonUtil.roundOffValue(dBcAmountDtl, 2).doubleValue());
			
			if (objPurchaseInvoiceBean.getJvNo() != null) {
				// add jv rows for print
				if (!objPurchaseInvoiceBean.getJvNo().isEmpty()) {
					lJvList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_JV_INTRA_DTL_VIEW, new Object[] { objPurchaseInvoiceBean.getJvNo() }, new BeanPropertyRowMapper<>(
							PurchaseInvoiceDetailBean.class));

					lPINDetList.addAll(lJvList);
				}

			}
			
			// ADDED BY SUGAND TO GET THE DOCUMENTS IN PIN VIEW
			
			
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getPOFileListForInvoice, new Object[] { objPurchaseInvoiceBean.getPurchaseOrderNo() },new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceBean.setFileList(fileList);
			
			// END

			objPurchaseInvoiceBean.setPurchaseInvoiceDetail(lPINDetList);

			objPurchaseInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalTCamount(), "(TC Amount)"));
			objPurchaseInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalBCamount(), "(BC Amount)"));
			objPurchaseInvoiceBean.setFiles(fetchFileName(objPurchaseInvoiceBean.getPuchaseInvoiceNo()));

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objPurchaseInvoiceBean;
	}
	@Override
	public PrintPurchaseInvoiceBean getPurchaseInvoiceForPendingView(String purchaseInvoiceNo) {
		PrintPurchaseInvoiceBean objPurchaseInvoiceBean = null;
		List<PurchaseInvoiceDetailBean> lPINDetList1 = new ArrayList<>();
//		List<PurchaseInvoiceDetailBean> lJvList = new ArrayList<>();
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			objPurchaseInvoiceBean = new PrintPurchaseInvoiceBean();

			objPurchaseInvoiceBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_HDR_PENDING_VIEW, new Object[] { purchaseInvoiceNo },
					new BeanPropertyRowMapper<>(PrintPurchaseInvoiceBean.class));

			if (checkData(objPurchaseInvoiceBean.getDueDate()).isEmpty() || checkData(objPurchaseInvoiceBean.getDueDate()).equals("01/01/0001")) {
				objPurchaseInvoiceBean.setDueDate("");
			}

			lPINDetList1 = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL_PENDINGLIST_VIEW, new Object[] { purchaseInvoiceNo },
					new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));
			
			
			// ADDED BY SUGAND TO GET THE DOCUMENTS IN PIN VIEW
			
			
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getPOFileListForInvoice, new Object[] { objPurchaseInvoiceBean.getPurchaseOrderNo() },new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceBean.setFileList(fileList);
	
	// END

			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : lPINDetList1) {
				dTcAmountDtl = dTcAmountDtl + objPurchaseInvoiceDetailBean.getTcAmount();
				dBcAmountDtl = dBcAmountDtl + objPurchaseInvoiceDetailBean.getBcAmount();

			}
			objPurchaseInvoiceBean.setTcAmount(CommonUtil.roundOffValue(dTcAmountDtl, 2).doubleValue());
			objPurchaseInvoiceBean.setBcAmount(CommonUtil.roundOffValue(dBcAmountDtl, 2).doubleValue());
			// objPurchaseInvoiceBean.setTotalTCamount(truncateDecimal(dTcAmountDtl,
			// 2).doubleValue());
			// objPurchaseInvoiceBean.setTotalBCamount(truncateDecimal(dBcAmountDtl,
			// 2).doubleValue());

		/*	if (objPurchaseInvoiceBean.getJvNo() != null) {
				// add jv rows for print
				if (!objPurchaseInvoiceBean.getJvNo().isEmpty()) {
					lJvList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_JV_INTRA_DTL_PENDING_VIEW, new Object[] { objPurchaseInvoiceBean.getJvNo() }, new BeanPropertyRowMapper<>(
							PurchaseInvoiceDetailBean.class));

					lPINDetList1.addAll(lJvList);
				}*/

//			}

			objPurchaseInvoiceBean.setPurchaseInvoiceDetail(lPINDetList1);

			objPurchaseInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalTCamount(), "(TC Amount)"));
			objPurchaseInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalBCamount(), "(BC Amount)"));
			objPurchaseInvoiceBean.setFiles(fetchFileNameL2(objPurchaseInvoiceBean.getPuchaseInvoiceNo()));
			objPurchaseInvoiceBean.setUserId(userId);

		} catch (DataAccessException e) {
			e.printStackTrace();
			objPurchaseInvoiceBean.setUserId(userId);
		}
		
		
		
		return objPurchaseInvoiceBean;
	}

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}

	@Override
	public String getCompanyCode(String companyShortName) {
		String sCompanyCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_COMPANY_CODE, new Object[] { companyShortName });
		for (Map row : rows) {
			sCompanyCode = (String) row.get("COMPANY_CODE");
		}
		return sCompanyCode;
	}

	@Override
	public String getSupplierAccountCode(String supplierName) {
		String sSupplierAccountHeadCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_SUPPLIER_CODE, new Object[] { supplierName });
		for (Map row : rows) {
			sSupplierAccountHeadCode = (String) row.get("ACCT_HEAD_CODE");
		}
		return sSupplierAccountHeadCode;
	}

	@Override
	public String getAccountHeadCode(String accountName) {
		String sAccountHeadCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_ACCOUNT_CODE, new Object[] { accountName });
		for (Map row : rows) {
			sAccountHeadCode = (String) row.get("ACCT_HEAD_CODE");
		}
		return sAccountHeadCode;
	}

	@Override
	public PurchaseInvoiceResultBean getBulkPurchaseInvoiceForView(String fromPurInvoiceNo, String toPurInvoiceNo) {
		PurchaseInvoiceResultBean objResBean = new PurchaseInvoiceResultBean();
		PrintPurchaseInvoiceBean objPurchaseInvoiceBean = null;
		List<PrintPurchaseInvoiceBean> lBulkPIList = new ArrayList<>();
		List<PurchaseInvoiceDetailBean> lPINDetList = new ArrayList<>();
		List<PurchaseInvoiceDetailBean> lJvList = new ArrayList<>();
		try {
			List<Map<String, Object>> bulkPIRows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_NO_FOR_BULK_PI, new Object[] { fromPurInvoiceNo,
					toPurInvoiceNo });

			for (Map row : bulkPIRows) {
				String purInvoiceNo = (String) row.get("INVOICE_NO");

				objPurchaseInvoiceBean = new PrintPurchaseInvoiceBean();

				objPurchaseInvoiceBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_HDR_VIEW, new Object[] { purInvoiceNo },
						new BeanPropertyRowMapper<>(PrintPurchaseInvoiceBean.class));

				lPINDetList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL_VIEW, new Object[] { objPurchaseInvoiceBean.getPuchaseInvoiceNo() },
						new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));

				double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
				for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : lPINDetList) {
					dTcAmountDtl = dTcAmountDtl + objPurchaseInvoiceDetailBean.getTcAmount();
					dBcAmountDtl = dBcAmountDtl + objPurchaseInvoiceDetailBean.getBcAmount();

				}
				objPurchaseInvoiceBean.setTcAmount(dTcAmountDtl);
				objPurchaseInvoiceBean.setBcAmount(dBcAmountDtl);

				if (objPurchaseInvoiceBean.getJvNo() != null) {
					// add jv rows for print
					if (!objPurchaseInvoiceBean.getJvNo().isEmpty()) {
						lJvList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_JV_INTRA_DTL_VIEW, new Object[] { objPurchaseInvoiceBean.getJvNo() },
								new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));

						lPINDetList.addAll(lJvList);
					}

				}

				objPurchaseInvoiceBean.setPurchaseInvoiceDetail(lPINDetList);

				objPurchaseInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalTCamount(), "(TC Amount)"));
				objPurchaseInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalBCamount(), "(BC Amount)"));

				lBulkPIList.add(objPurchaseInvoiceBean);
			}
			objResBean.setlBulkPIBean(lBulkPIList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objResBean;
	}

	@Override
	public String getVesselCode(String vesselName) {
		String vesselCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_VESSEL_CODE, new Object[] { vesselName });
		for (Map row : rows) {
			vesselCode = (String) row.get("VESSEL_CODE");
		}
		return vesselCode;
	}

	@Override
	public String getSectorCode(String serviceName) {
		String sectorCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_SECTOR_CODE, new Object[] { serviceName });
		for (Map row : rows) {
			sectorCode = (String) row.get("Sector_Code");
		}
		return sectorCode;
	}

	@Override
	public String reversePIN(PurchaseInvoiceListBean invoiceBean) {
		System.out.println("purInvoiceNo::::::" + invoiceBean.getPuchaseInvoiceNo());
		String pinStatus = "";
		String sMessage = "";
		boolean checkDate = false;
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_PIN_STATUS, new Object[] { invoiceBean.getPuchaseInvoiceNo() });
			for (Map<String, Object> row : RowData) {
				pinStatus = (String) row.get("reversePIN");
			}
			// String
			// invoicedate=jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.get_pin_date,new
			// Object[] {invoiceBean.getPuchaseInvoiceNo()},String.class);
			String approvate = invoiceBean.getPuchaseInvoiceDate();
			// String [] invdate=invoicedate.split("/");

			String invdate = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			String[] apprdt = approvate.split("/");
			// String indat=invdate[2];
			String indat = invdate;

			checkDate = objCashBankReceiptDAO.getloggedcompany(approvate);

			if (checkDate) {
				sMessage = "Account Closed for Year " + apprdt[2];
			}

			String apdt = apprdt[2];
			int invdt = Integer.parseInt(indat);
			int aprrdt = Integer.parseInt(apdt);

			if (invdt < aprrdt) {
				sMessage = "System will not allow to post future year of entry" + '\n' + approvate + ". Please select current year's date to reverse.";

			}
			if (sMessage.equalsIgnoreCase("")) {
				if ("N".equalsIgnoreCase(pinStatus) || pinStatus.isEmpty() || pinStatus == null) {
					reversePINRecord(invoiceBean);
					sMessage = "Invoice reversed successfully";
				} else {
					sMessage = "Invoice is already reversed !..";
				}
			}
		} catch (DataAccessException e) {
			// LOGGER.error("Error in Reverse Invoice List", e);
		}
		return sMessage;
	}

	private void reversePINRecord(PurchaseInvoiceListBean invoiceBean) {
		try {
			jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_PIN_HDR_STATUS, new Object[] { invoiceBean.getPuchaseInvoiceNo() });

			PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
			objPurchaseInvoiceBean = getPurchaseInvoiceDetail(invoiceBean.getPuchaseInvoiceNo());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			PurchaseInvoiceListBean objPurchaseInvoiceBeanNew = ReversePurchaseInvoiceHdr(objPurchaseInvoiceBean, userId, objPurchaseInvoiceBean.getCompany(), invoiceBean);

			// checking for jv
			String sJvNO = objPurchaseInvoiceBean.getJvNo();
			System.out.println(":old_jv_no:::::::::::" + sJvNO);
			String newJVNo = "";
	/*		if (sJvNO != null && sJvNO != "") {
				newJVNo = ReverseJV(sJvNO, invoiceBean);
				System.out.println(":old_jv_no:::::::::::" + newJVNo);
				jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_JVNO_PIN_HDR, new Object[] { newJVNo, objPurchaseInvoiceBeanNew.getPuchaseInvoiceNo() });
			}
*/
			jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_ACTUAL_PIN_NO_CASHBANK_HDR,
					new Object[] { objPurchaseInvoiceBeanNew.getPuchaseInvoiceNo(), invoiceBean.getPuchaseInvoiceNo() });
			List<PurchaseInvDueDateBean> lDtlList = new ArrayList<>();

			
			jdbcTemplate.update(PurchaseInvoiceQueryUtil.INSERT_PIN_MULTI_DUE_DATE_DTL,
					new Object[] { objPurchaseInvoiceBeanNew.getPuchaseInvoiceNo(), objPurchaseInvoiceBeanNew.getPuchaseInvoiceNo(), invoiceBean.getPuchaseInvoiceNo() });
			FileCopyThread(invoiceBean.getPuchaseInvoiceNo(), objPurchaseInvoiceBeanNew.getPuchaseInvoiceNo());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private String ReverseJV(String sJvNO, PurchaseInvoiceListBean invoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String newJournalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { sJvNO }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));

			List<JournalVoucherBean> lDtlList = new ArrayList<>();

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { sJvNO }, new BeanPropertyRowMapper<>(JournalVoucherBean.class));

			newJournalNumber = generateJournalVoucherNumber_New(lDtlList.get(0).getCompanyCode(), invoiceBean.getPuchaseInvoiceDate());
			String sJournalRefNo = getJournalRefernceNo(lDtlList.get(0).getCompanyCode(), newJournalNumber);

			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_JV_MODULE, new Object[] { newJournalNumber, invoiceBean.getPuchaseInvoiceDate(), "REVERSE FOR " + sJvNO,
					userId, objJournalVoucher.getCompany(), sJournalRefNo,objJournalVoucher.isTradeflag() });

			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate.update(
						JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { newJournalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
								-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
								objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
								objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
								-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(),
								objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
								objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
								objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
								objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), sJournalRefNo, objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), -objJournalVoucherBean.getLocalDebitAmount(), -objJournalVoucherBean.getLocalCreditAmount() });

				iJvDtlCount++;
			}
		} catch (CustomException | ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return newJournalNumber;
	}

	private PurchaseInvoiceListBean ReversePurchaseInvoiceHdr(PurchaseInvoiceListBean objPurchaseInvoiceBean, String userId, String company, PurchaseInvoiceListBean invoiceBean) {
		boolean isSuccess = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String location = getLocationForCompany(objPurchaseInvoiceBean.getCompany());
			String sInvoice = getInvoiceNo(invoiceBean.getPuchaseInvoiceDate(), location);
			String sRefNo = getRefernceNo(objPurchaseInvoiceBean.getCompany(), sInvoice);
			objPurchaseInvoiceBean.setPuchaseInvoiceNo(sInvoice);
			objPurchaseInvoiceBean.setRefNo(sRefNo);
			objPurchaseInvoiceBean.setTcAmount(-objPurchaseInvoiceBean.getTcAmount());
			objPurchaseInvoiceBean.setBcAmount(-objPurchaseInvoiceBean.getBcAmount());
			objPurchaseInvoiceBean.setExchangeRate(objPurchaseInvoiceBean.getExgRate());
			objPurchaseInvoiceBean.setLocalAmount(-objPurchaseInvoiceBean.getLocalAmount());
			int iTemp = jdbcTemplate.update(
					PurchaseInvoiceQueryUtil.sAddPurchaseInvoice,
					new Object[] { sInvoice, invoiceBean.getPuchaseInvoiceDate(), objPurchaseInvoiceBean.getPurchaseOrderNo(), objPurchaseInvoiceBean.getSupplier(),
							objPurchaseInvoiceBean.getDueDate(), objPurchaseInvoiceBean.getCurrency(), objPurchaseInvoiceBean.getExchangeRate(), userId,
							objPurchaseInvoiceBean.getPartyInvoiceNo(), objPurchaseInvoiceBean.getPartyInvoiceDate(), objPurchaseInvoiceBean.getBcAmount(),
							objPurchaseInvoiceBean.getTcAmount(), objPurchaseInvoiceBean.getCompany(), objPurchaseInvoiceBean.getDescription() + "_Reversal",
							AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo,objPurchaseInvoiceBean.isMsaFlag(),objPurchaseInvoiceBean.isTradeflag(),objPurchaseInvoiceBean.getLocalAmount() });

			savePurchaseInvoiceReverseCreditHeaderProcedureCall(objPurchaseInvoiceBean, invoiceBean);
			if (iTemp > 0) {
				isSuccess = saveReversePurchaseInvoiceDetail(objPurchaseInvoiceBean);
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Reverse Creating New PIN", e);
		}
		return objPurchaseInvoiceBean;
	}

	private boolean savePurchaseInvoiceReverseCreditHeaderProcedureCall(PurchaseInvoiceListBean objPurchaseInvoiceListBean, PurchaseInvoiceListBean invoiceBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objPurchaseInvoiceListBean.getPuchaseInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objPurchaseInvoiceListBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objPurchaseInvoiceListBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objPurchaseInvoiceListBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objPurchaseInvoiceListBean.getTcAmount());
			objGeneralLedgerProcedureBean.setLedgerDate(invoiceBean.getPuchaseInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objPurchaseInvoiceListBean.getSupplier());
			objGeneralLedgerProcedureBean.setNarration(objPurchaseInvoiceListBean.getDescription());
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(objPurchaseInvoiceListBean.getPartyInvoiceDate());
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(objPurchaseInvoiceListBean.getPartyInvoiceNo());
			objGeneralLedgerProcedureBean.setRefNo(objPurchaseInvoiceListBean.getRefNo());
			objGeneralLedgerProcedureBean.setTradeflag(objPurchaseInvoiceListBean.isTradeflag());
			objGeneralLedgerProcedureBean.setLocalAmount(objPurchaseInvoiceListBean.getLocalAmount());
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());
			
			jdbcTemplate.queryForList(
					PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW,
					new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(), 0,
							objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), "INSERT",
							objGeneralLedgerProcedureBean.getLedgerDate(), 0,
							objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(),
							objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
							objGeneralLedgerProcedureBean.getPartyInvoiceDate(),
							objGeneralLedgerProcedureBean.getRefNo(),objGeneralLedgerProcedureBean.isTradeflag(),0.0,objGeneralLedgerProcedureBean.getLocalAmount()});

			// isSuccess =
			// GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean,
			// conn);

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

	private boolean saveReversePurchaseInvoiceDetail(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		boolean flag = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int iCounter = 1;
			List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceBean.getPurchaseInvoiceDetail();
			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
				objPurchaseInvoiceDetailBean.setTcAmount(-objPurchaseInvoiceDetailBean.getTcAmount());
				objPurchaseInvoiceDetailBean.setBcAmount(-objPurchaseInvoiceDetailBean.getBcAmount());
				jdbcTemplate.update(
						PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL,
						new Object[] { objPurchaseInvoiceBean.getPuchaseInvoiceNo(), objPurchaseInvoiceDetailBean.getAccountHeadCode(),
								objPurchaseInvoiceDetailBean.getShortDetail(), objPurchaseInvoiceDetailBean.getCurrency(), objPurchaseInvoiceDetailBean.getExchangeRate(),
								objPurchaseInvoiceDetailBean.getBcAmount(), objPurchaseInvoiceDetailBean.getTcAmount(), objPurchaseInvoiceDetailBean.getDepartmentCode(),
								objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(), objPurchaseInvoiceDetailBean.getSectorCode(),
								objPurchaseInvoiceDetailBean.getSubGrpCode(), iCounter, objPurchaseInvoiceDetailBean.getSubAccountCode(),
								objPurchaseInvoiceDetailBean.getEmployeeCode(), objPurchaseInvoiceDetailBean.getPortCode(), objPurchaseInvoiceDetailBean.getAgentCode(),
								objPurchaseInvoiceDetailBean.getCountryCode(), objPurchaseInvoiceDetailBean.getCustomerCode(), objPurchaseInvoiceDetailBean.getSupplierCode(),
								objPurchaseInvoiceDetailBean.getDesignationCode(), objPurchaseInvoiceDetailBean.getCompanyCode(), objPurchaseInvoiceDetailBean.getCostCenter(),
								objPurchaseInvoiceDetailBean.getQuantityGO(), objPurchaseInvoiceDetailBean.getQuantityFO(), objPurchaseInvoiceDetailBean.getPortSequence(),
								objPurchaseInvoiceBean.getRefNo(), objPurchaseInvoiceDetailBean.getAssetCode(), objPurchaseInvoiceDetailBean.getFromDate(),
								objPurchaseInvoiceDetailBean.getToDate(),objPurchaseInvoiceDetailBean.getJvType(),-objPurchaseInvoiceDetailBean.getLocalAmt() });
				iCounter++;
				
				if(userDetails.getUserId().equalsIgnoreCase("E956") && objPurchaseInvoiceDetailBean.getCompanyCode().equalsIgnoreCase("C0028")){
					objPurchaseInvoiceBean.setTradeflag(true);
				}
			}
			
		
			
				if(userDetails.getUserId().equalsIgnoreCase("E956") && objPurchaseInvoiceBean.getCompany().equalsIgnoreCase("C0028")){
					objPurchaseInvoiceBean.setTradeflag(true);
					
					if(objPurchaseInvoiceBean.isTradeflag()){
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objPurchaseInvoiceBean.getPuchaseInvoiceNo() });
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objPurchaseInvoiceBean.getPuchaseInvoiceNo() });
					}
					
					
			}
				
				List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_PIN(?)", 
						new Object[] {objPurchaseInvoiceBean.getPuchaseInvoiceNo()});

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
		return flag;
	}

	@Override
	public String getvalue(String subAcctCode) {
		String sAccountHeadCode = "";

		/*
		 * if (subAcctCode.startsWith("V")) { List<Map<String, Object>> rows =
		 * jdbcTemplate
		 * .queryForList(PurchaseInvoiceQueryUtil.GET_SUB_ACCOUNT_CODE_VENDOR,
		 * new Object[] { subAcctCode }); for (Map row : rows) {
		 * sAccountHeadCode = (String) row.get("ACCT_HEAD_CODE"); } } else if
		 * (subAcctCode.startsWith("P")) { List<Map<String, Object>> rows =
		 * jdbcTemplate
		 * .queryForList(PurchaseInvoiceQueryUtil.GET_SUB_ACCOUNT_CODE_PAYER,
		 * new Object[] { subAcctCode }); for (Map row : rows) {
		 * sAccountHeadCode = (String) row.get("ACCT_HEAD_CODE"); } } else {
		 */
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_SUB_ACCOUNT_CODE_CUSTOMER, new Object[] { subAcctCode });

		for (Map row : rows) {
			sAccountHeadCode = (String) row.get("subacct");
		}

		return sAccountHeadCode;
	}

	@Override
	public List<PurchaseInvoiceListBean> getListByDate(PurchaseInvoiceListBean purchaseInvoiceListBean) throws CustomException {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			
			String query = PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_date;
			if ((purchaseInvoiceListBean.getFromDate() != "" && purchaseInvoiceListBean.getFromDate() != null)
					&& (purchaseInvoiceListBean.getToDate() != "" && purchaseInvoiceListBean.getToDate() != null))
				query += " and d.invoice_dt  between to_date('" + purchaseInvoiceListBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + purchaseInvoiceListBean.getToDate()
						+ "','dd/mm/yyyy')";
			else if (purchaseInvoiceListBean.getFromDate() != "" && purchaseInvoiceListBean.getFromDate() != null)
				query += " and d.invoice_dt  >= to_date('" + purchaseInvoiceListBean.getFromDate() + "','dd/mm/yyyy')";
			else if (purchaseInvoiceListBean.getToDate() != "" && purchaseInvoiceListBean.getToDate() != null)
				query += " and d.invoice_dt  <= to_date('" + purchaseInvoiceListBean.getToDate() + "','dd/mm/yyyy') order by d.invoice_dt desc";
			
			else if ((purchaseInvoiceListBean.getPuchaseInvoiceNo() != "" && purchaseInvoiceListBean.getPuchaseInvoiceNo() != null) )
				query += "and d.invoice_no= '" + purchaseInvoiceListBean.getPuchaseInvoiceNo() + "'";
			query += " order by d.invoice_dt desc ";
			
			rows = jdbcTemplate.queryForList(query, new Object[] { userDetails.getUserId() });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPuchaseInvoiceNo((String) row.get("puchaseInvoiceNo"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setReversedFor((String) row.get("reversedFor"));
				objPurchaseInvoiceBean.setCreatedBy((String) row.get("createdBy"));
				objPurchaseInvoiceBean.setVerified((boolean) row.get("isVerified"));
				objPurchaseInvoiceBean.setApprovedby((String) row.get("approvedby"));
				objPurchaseInvoiceBean.setPayment_order_no((String) row.get("payment_order_no"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return purInvLstListBean;
	}

	@Override
	public boolean toVerify(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean verified = false;
		try {
			int iTemp = jdbcTemplate.update(PurchaseInvoiceQueryUtil.update_verify, new Object[] { userDetails.getUserId(), objPurchaseInvoiceBean.getPuchaseInvoiceNo() });
			if (iTemp > 0) {
				verified = true;
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Add Account Head Master", e);
		}

		return verified;
	}

	@Override
	public List<PurchaseInvoiceListBean> getVoucherCode(String jvcode) {

		List<PurchaseInvoiceListBean> lQuotationBean = new ArrayList<>();
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = PurchaseInvoiceQueryUtil.GET_VOUCHERNO;
			query = query + "  where invoice_no like '%" + checkData(jvcode).toUpperCase() + "%' limit 50";

			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
				bean.setId((String) row.get("puchaseInvoiceNo"));
				bean.setText((String) row.get("puchaseInvoiceNo"));
				bean.setPuchaseInvoiceNo((String) row.get("puchaseInvoiceNo"));
				// bean.setJournalNo((String) row.get("jvNumber"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoucherNo", e);
		}
		return lQuotationBean;
	}

	@Override
	public String checkPINExist(PurchaseInvoiceListBean bean) {
		String sInvoiceNo = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPINExists,
					new Object[] { bean.getSupplier(), bean.getDescription(), bean.getBcAmount(), bean.getPartyInvoiceNo() });

			if (rows.size() > 0) {
				for (Map row : rows) {
					sInvoiceNo = (String) row.get("invoice_no");
				}
			} else {
				sInvoiceNo = "";
			}
			return sInvoiceNo;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Purchase No List", e);
		}
		return sInvoiceNo;
	}

	/*
	 * @Override public String checkPendPINExist(PurchaseInvoiceListBean bean) {
	 * String sInvoiceNo = ""; try { List<Map<String, Object>> rows =
	 * jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPINExists, new
	 * Object[] { bean.getSupplier(), bean.getDescription(), bean.getBcAmount(),
	 * bean.getPartyInvoiceNo() });
	 * 
	 * if (rows.size() > 0) { for (Map row : rows) { sInvoiceNo = (String)
	 * row.get("invoice_no"); } } else { sInvoiceNo = ""; } return sInvoiceNo; }
	 * catch (DataAccessException e) {
	 * //LOGGER.error("Error in Get Purchase No List", e); } return sInvoiceNo; }
	 */
	@Override
	public PurchaseInvoiceResultBean getVatTax(String accountCode, String supplierCode, String company) throws CustomException {
		PurchaseInvoiceResultBean purchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		PurchaseInvoiceDetailBean purchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compName = null;
		boolean isCompany = false;
		if (company.equals("C0001")) {
			compName = "Feeders";
			isCompany = true;
		} else if (company.equals("C0002")) {
			compName = "Owners";
			isCompany = true;
		} else if (company.equals("C0027")) {
			compName = "Marsa Ocean";
			isCompany = true;
		}

		int checkVat = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.checkVat, Integer.class, accountCode, supplierCode, compName);
		if (checkVat > 0) {
			purchaseInvoiceDetailBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getVatTax, new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class), accountCode,
					supplierCode, compName);
			purchaseInvoiceResultBean.setSuccess(true);
		} else {
			if (isCompany) {
				purchaseInvoiceDetailBean.setVatTaxAcctCode("10090023");
				purchaseInvoiceDetailBean.setVatTaxAcctName("AE VAT ZERO");
				purchaseInvoiceDetailBean.setVatTaxPercent(0);
				purchaseInvoiceDetailBean.setVatTaxExcRate(3.6725);
				purchaseInvoiceResultBean.setSuccess(true);
			} else
				purchaseInvoiceResultBean.setSuccess(false);
		}
		purchaseInvoiceResultBean.setPurchaseInvoiceDetailBean(purchaseInvoiceDetailBean);

		return purchaseInvoiceResultBean;
	}

	
	@Override
	public PurchaseInvoiceResultBean getaccounttype(String accountType) throws CustomException {
		PurchaseInvoiceResultBean purchaseInvoiceResultBean = new PurchaseInvoiceResultBean();
		PurchaseInvoiceDetailBean purchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	

	String checkVat = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.accountheadtype, String.class, accountType);
	
	purchaseInvoiceResultBean.setAccountType(checkVat);
		//purchaseInvoiceResultBean.setPurchaseInvoiceDetailBean(purchaseInvoiceDetailBean);

		return purchaseInvoiceResultBean;
	}

	@Override
	public List<PurchaseInvoiceListBean> DashBoardListCh() {
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft_DAshboard, new Object[] {});
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setCharterHire((String) row.get("charter_hirecode"));
				objPurchaseInvoiceBean.setCharterName((String) row.get("charter_name"));
				objPurchaseInvoiceBean.setVesselName((String) row.get("vessel_name"));
				objPurchaseInvoiceBean.setStatemnetCode((String) row.get("statement_code"));

				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);

		}
		return purInvLstListBean;
	}

	private PurchaseInvoiceListBean getPurchaseInvoiceHeaderDetailDraftCHA(String sPurchaseInvoiceNo) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {

			objPurchaseInvoiceListBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft_DAshboard_Edit, new Object[] { sPurchaseInvoiceNo },
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceListBean.setSubAccountCodeList(getSubAccountList());
			objPurchaseInvoiceListBean.setpOList(getPurchaseNoEdit());
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get PUR INV HDR list", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objPurchaseInvoiceListBean;
	}

	public List<PurchaseInvoiceDetailBean> getPurchaseInvoiceDetailListDraftCHA(String purchaseInvoiceNo) throws CustomException {
		List<PurchaseInvoiceDetailBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.GET_PURCHASE_INVOICE_DTL_TEMP_EDIT, new Object[] { purchaseInvoiceNo }, new BeanPropertyRowMapper<>(
					PurchaseInvoiceDetailBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnBR() throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwnBR);
			for (Map row : rows) {
				PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
				bean.setId((String) row.get("accountHeadCode"));
				bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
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

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	private List<QuotationFileBean> fetchFileName(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();

		try {
			String filepath = ConfigurationProps.quotationFilesPath + "/" + invoiceno;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setInvoice(invoiceno);
						;
						quotCharges.add(bean);

					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	private List<QuotationFileBean> fetchFileNameL2(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();

		try {
				String	refNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO, new Object[] { invoiceno }, String.class);
				
				if(refNo!=null && !refNo.equalsIgnoreCase("")) {
					Integer documentCount = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DOC_COUNT, new Object[] { refNo }, Integer.class);
					if(documentCount>0) {
						List<Map<String, Object>> row = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GET_DOCUMENT_LIST, new Object[] { refNo });
						for (Map docRow : row) {
						

						
								QuotationFileBean bean = new QuotationFileBean();
								bean.setFilename(docRow.get("file_name").toString());
								bean.setFilepath(docRow.get("file_path").toString());
								bean.setInvoice(invoiceno);
								;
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
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftListInsurancePIN(String formCode, String userId) {
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft_PIN_APPROVAL, new Object[] { formCode, userId });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);

		}
		return purInvLstListBean;
	}

	public List<PurchaseInvoiceDetailBean> getPINDRaftDTLS_APPROVAL(String purchaseInvoiceNo) throws CustomException {
		List<PurchaseInvoiceDetailBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.sGetPIN_DTL_DRAFT_INSURANCE_APPROVE_EDIT, new Object[] { purchaseInvoiceNo }, new BeanPropertyRowMapper<>(
					PurchaseInvoiceDetailBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	private PurchaseInvoiceListBean getPINDraftInsuranceApproval(String sPurchaseInvoiceNo) {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {

			objPurchaseInvoiceListBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.sGetPIN_HDR_DRAFT_INSURANCE_APPROVE_EDIT, new Object[] { sPurchaseInvoiceNo },
					new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
			objPurchaseInvoiceListBean.setSubAccountCodeList(getSubAccountList());
			objPurchaseInvoiceListBean.setpOList(getPurchaseNoEdit());
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get PUR INV HDR list", e);
		} catch (CustomException e) {
			e.printStackTrace();
		}
		return objPurchaseInvoiceListBean;
	}

	@Override
	public PurchaseInvoiceListBean deleteLastPurchaseInvoice(String invoiceNo) throws CustomException {
		// TODO Auto-generated method stub
		// boolean isDeleted = false;
		PurchaseInvoiceListBean newbean1 = new PurchaseInvoiceListBean();
		String maxInvoiceNo = "";

		try {
			if (invoiceNo.startsWith("GSIPIN")) {
				maxInvoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_MAX_PIN_SINGAPORE, new Object[] {}, String.class);
			} else if (invoiceNo.startsWith("MPIN")) {
				maxInvoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_MAX_PIN_DU, new Object[] {}, String.class);

			}

			if (maxInvoiceNo.equals(invoiceNo)) {
				int value = jdbcTemplate.update(PurchaseInvoiceQueryUtil.DELETE_PIN_GI, invoiceNo);
				if (value > 0) {
					int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.DELETE_PIN_DTL, invoiceNo);
					if (val > 0) {
						jdbcTemplate.update(PurchaseInvoiceQueryUtil.DELETE_PIN_HDR, invoiceNo);
					}
					deleteSavedFile(invoiceNo);
					newbean1.setMessage("Deleted Successfully");
					// isDeleted = true;
				}
			} else {
				newbean1.setMessage("Currently this is not the last Invoice. Hence not deleted.");
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return newbean1;
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInoviceHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode) {

		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.GetPurchaseInvoicePendingList, new Object[] { formCode, userId, companyCode });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				objPurchaseInvoiceBean.setApproveStatus((String) row.get("approveStatus"));
				objPurchaseInvoiceBean.setCreatedDt((String) row.get("createdDt"));
				objPurchaseInvoiceBean.setCreatedName((String) row.get("createdName"));
				objPurchaseInvoiceBean.setFilecount(Integer.parseInt(row.get("filecount").toString()));
				objPurchaseInvoiceBean.setClaimid((String) row.get("claimid"));
				objPurchaseInvoiceBean.setAgentCorrectionId((String) row.get("agentCorrectionId"));

				purInvLstListBean.add(objPurchaseInvoiceBean);
			}
			
			for(PurchaseInvoiceListBean objPurchaseInvoiceListBean : purInvLstListBean) {
				if(objPurchaseInvoiceListBean.getFilecount() > 0) {
				List<PurchaseInvoiceListBean> fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileListPurchaseInvoiceList, new Object[] {objPurchaseInvoiceListBean.getPurchaseDraftNo()},
						new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));
				objPurchaseInvoiceListBean.setFileList(fileList);
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Account Head Master", e);

		}
		return purInvLstListBean;
	}

	
	private PurchaseInvoiceResultBean savePINHDRfromdraft(String PinNumber, String userId,String approveDate) {
		boolean flag = false;
		PurchaseInvoiceResultBean objresult = new PurchaseInvoiceResultBean();
		try {
			
			int i = 0;
			String claim_id = "";
			
			PurchaseInvoiceListBean objpinbean = new PurchaseInvoiceListBean();
			objpinbean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PIN_HDR_FOR_GL, new Object[] { PinNumber }, new BeanPropertyRowMapper<>(
					PurchaseInvoiceListBean.class));
			String location = getLocationForCompany(objpinbean.getCompany());
			String sInvoice = getInvoiceNo(approveDate, location);
			System.out.println("sInvoice" + sInvoice);
			objresult.setPurchaseInvoiceNo(sInvoice);
				//int iCrHdr = jdbcTemplate.update(PurchaseInvoiceQueryUtil.saveAsMainHDR, new Object[] { sInvoice, approveDate,userId,PinNumber });
			
			// ADDE BY SUGAND IF IT IS NOT WORKED THEN UNCOMMENT THE PREVIOUS
			int iCrHdr = jdbcTemplate.update(PurchaseInvoiceQueryUtil.saveAsMainHDRClaim, new Object[] { sInvoice, approveDate,userId,PinNumber });
				if (iCrHdr > 0)
					flag = true;
			
			flag = Updateactualinvoice(sInvoice, PinNumber,userId);
			//flag=savePINDtlfromdraft(objpinbean,PinNumber,userId,approveDate);
			
			
			i = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdfromDPICount,new Object[] { PinNumber }, Integer.class);
			 
			 if(i>0){
				claim_id = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getClaimIdfromDPI,new Object[] { PinNumber }, String.class);
			 }
			 
			 
			 if(claim_id!=null && !claim_id.equalsIgnoreCase("")) {
				
				List<Map<String, Object>> row = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.getFileListForMSAClaim, new Object[] { Integer.parseInt(claim_id) });
				
				for(Map docRow : row) {
					
					jdbcTemplate.update(PurchaseInvoiceQueryUtil.INSERT_QUOTATION_FILES, new Object[] {sInvoice,docRow.get("file_name"), docRow.get("file_path")});
					
				}
				
			}
			
//		} catch (DataAccessException | CustomException | ParseException e) {
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objresult;
	}

	private boolean savePINDtlfromdraft(String draftpin, String userId,String approveDate) {
		boolean flag = false;
		int iCounter = 0;
		int siNo = 1;
		String sCompanyCode = "";
		boolean isSuccess = false;
		boolean isInterCompanyTransaction = false;
		List<JournalVoucherBean> lJournalVoucherList = new ArrayList<>();
		List<PurchaseInvoiceDetailBean> alDetailList1 =new ArrayList<>();
		//PurchaseInvoiceListBean objPurchaseInvoiceListBean=new PurchaseInvoiceListBean();
		String query = " set datestyle to DMY" ;
		jdbcTemplate.execute(query);
		try {
			 PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
			 objPurchaseInvoiceListBean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PIN_HDR_FOR_GL, new Object[] { draftpin }, new BeanPropertyRowMapper<>(
						PurchaseInvoiceListBean.class));
			alDetailList1 = jdbcTemplate.query(PurchaseInvoiceQueryUtil.SELECT_PURCHASEDRAFET, new Object[] { draftpin,draftpin },new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));
			//iCrDtl=objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
			objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(alDetailList1);
			List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {

				// code added for inter-company transaction
				if (!(objPurchaseInvoiceListBean.getCompany().equals(objPurchaseInvoiceDetailBean.getCompanyCode()))) {
					JournalVoucherBean objJournalVoucherCreditBean = new JournalVoucherBean();
					isInterCompanyTransaction = true;
					String creditaccount = "";
					String debitaccount = "";
					String debitnarration = "";
					String creditnarration = "";
					List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseInvoiceDetailBean.getCompanyCode() });
					for (Map row : rowsdata) {
						debitaccount = String.valueOf(row.get("account_head"));
						debitnarration = String.valueOf(row.get("intra_name"));
					}

					List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
							new Object[] { objPurchaseInvoiceListBean.getCompany() });
					for (Map row : rowsdata1) {
						creditaccount = String.valueOf(row.get("account_head"));
						creditnarration = String.valueOf(row.get("intra_name"));
					}

					// credit entry
					objJournalVoucherCreditBean.setAccountCode(creditaccount);
					objJournalVoucherCreditBean.setCurrency(objPurchaseInvoiceDetailBean.getCurrency());
					objJournalVoucherCreditBean.setExchangeRate(objPurchaseInvoiceDetailBean.getExchangeRate());
					objJournalVoucherCreditBean.setTcDebitAmount(0.0);
					//objJournalVoucherCreditBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
					objJournalVoucherCreditBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
					objJournalVoucherCreditBean.setTcCreditAmount(objPurchaseInvoiceDetailBean.getTcAmount());
					objJournalVoucherCreditBean.setDepartmentCode(objPurchaseInvoiceDetailBean.getDepartmentCode());
					objJournalVoucherCreditBean.setVoyageCode(objPurchaseInvoiceDetailBean.getVoyageCode());
					objJournalVoucherCreditBean.setVesselCode(objPurchaseInvoiceDetailBean.getVesselCode());
					objJournalVoucherCreditBean.setSectorCode(objPurchaseInvoiceDetailBean.getSectorCode());
					objJournalVoucherCreditBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherCreditBean.setBcDebitAmount(0.0);
					objJournalVoucherCreditBean.setBcCreditAmount(objPurchaseInvoiceDetailBean.getBcAmount());
					 objJournalVoucherCreditBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherCreditBean.setEmployeeCode(objPurchaseInvoiceDetailBean.getEmployeeCode());
					objJournalVoucherCreditBean.setPortCode(objPurchaseInvoiceDetailBean.getPortCode());
					objJournalVoucherCreditBean.setAgentCode(objPurchaseInvoiceDetailBean.getAgentCode());
					objJournalVoucherCreditBean.setCountryCode(objPurchaseInvoiceDetailBean.getCountryCode());
					objJournalVoucherCreditBean.setCustomerCode(objPurchaseInvoiceDetailBean.getCustomerCode());
					objJournalVoucherCreditBean.setSupplierCode(objPurchaseInvoiceDetailBean.getSupplierCode());
					objJournalVoucherCreditBean.setDesignationCode(objPurchaseInvoiceDetailBean.getDesignationCode());
					objJournalVoucherCreditBean.setCompanyCode(objPurchaseInvoiceDetailBean.getCompanyCode());
					objJournalVoucherCreditBean.setCostCenter(objPurchaseInvoiceDetailBean.getCostCenter());
					objJournalVoucherCreditBean.setQuantityGO(objPurchaseInvoiceDetailBean.getQuantityGO());
					objJournalVoucherCreditBean.setQuantityFO(objPurchaseInvoiceDetailBean.getQuantityFO());
					objJournalVoucherCreditBean.setPortSequence(objPurchaseInvoiceDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objPurchaseInvoiceDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherCreditBean);

					// debit entry
					JournalVoucherBean objJournalVoucherDebitBean = new JournalVoucherBean();

					objJournalVoucherDebitBean.setAccountCode(debitaccount);
					objJournalVoucherDebitBean.setCurrency(objPurchaseInvoiceDetailBean.getCurrency());
					objJournalVoucherDebitBean.setExchangeRate(objPurchaseInvoiceDetailBean.getExchangeRate());
					objJournalVoucherDebitBean.setTcDebitAmount(objPurchaseInvoiceDetailBean.getTcAmount());
					//objJournalVoucherDebitBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + debitnarration);
					objJournalVoucherDebitBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
					objJournalVoucherDebitBean.setTcCreditAmount(0.0);
					objJournalVoucherDebitBean.setDepartmentCode(objPurchaseInvoiceDetailBean.getDepartmentCode());
					objJournalVoucherDebitBean.setVoyageCode(objPurchaseInvoiceDetailBean.getVoyageCode());
					objJournalVoucherDebitBean.setVesselCode(objPurchaseInvoiceDetailBean.getVesselCode());
					objJournalVoucherDebitBean.setSectorCode(objPurchaseInvoiceDetailBean.getSectorCode());
					objJournalVoucherDebitBean.setSubGroupAccount(AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG);
					objJournalVoucherDebitBean.setBcDebitAmount(objPurchaseInvoiceDetailBean.getBcAmount());
					objJournalVoucherDebitBean.setBcCreditAmount(0.0);
					// objJournalVoucherDebitBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
					objJournalVoucherDebitBean.setEmployeeCode(objPurchaseInvoiceDetailBean.getEmployeeCode());
					objJournalVoucherDebitBean.setPortCode(objPurchaseInvoiceDetailBean.getPortCode());
					objJournalVoucherDebitBean.setAgentCode(objPurchaseInvoiceDetailBean.getAgentCode());
					objJournalVoucherDebitBean.setCountryCode(objPurchaseInvoiceDetailBean.getCountryCode());
					objJournalVoucherDebitBean.setCustomerCode(objPurchaseInvoiceDetailBean.getCustomerCode());
					objJournalVoucherDebitBean.setSupplierCode(objPurchaseInvoiceDetailBean.getSupplierCode());
					objJournalVoucherDebitBean.setDesignationCode(objPurchaseInvoiceDetailBean.getDesignationCode());
					objJournalVoucherDebitBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
					objJournalVoucherDebitBean.setCostCenter(objPurchaseInvoiceDetailBean.getCostCenter());
					objJournalVoucherDebitBean.setQuantityGO(objPurchaseInvoiceDetailBean.getQuantityGO());
					objJournalVoucherDebitBean.setQuantityFO(objPurchaseInvoiceDetailBean.getQuantityFO());
					objJournalVoucherDebitBean.setPortSequence(objPurchaseInvoiceDetailBean.getPortSequence());
					objJournalVoucherCreditBean.setAssetCode(objPurchaseInvoiceDetailBean.getAssetCode());
					lJournalVoucherList.add(objJournalVoucherDebitBean);

					// VAT credit entry

					if (objPurchaseInvoiceDetailBean.isVatCheck()) {
						if (objPurchaseInvoiceDetailBean.getVatTaxAcctCode() != null && !objPurchaseInvoiceDetailBean.getVatTaxAcctCode().equalsIgnoreCase(""))
						// VAT credit entry
						{
							JournalVoucherBean objJournalVoucherCreditVatBean = new JournalVoucherBean();
							objJournalVoucherCreditVatBean.setAccountCode(objPurchaseInvoiceDetailBean.getVatTaxAcctCode());
							objJournalVoucherCreditVatBean.setCurrency("AED");
							objJournalVoucherCreditVatBean.setExchangeRate(objPurchaseInvoiceDetailBean.getVatTaxExcRate());
							objJournalVoucherCreditVatBean.setTcDebitAmount(0.0);
							//objJournalVoucherCreditVatBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
							objJournalVoucherCreditVatBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
							objJournalVoucherCreditVatBean.setTcCreditAmount(objPurchaseInvoiceDetailBean.getVatTaxAmount());
							objJournalVoucherCreditVatBean.setDepartmentCode(null);
							objJournalVoucherCreditVatBean.setVoyageCode(null);
							objJournalVoucherCreditVatBean.setVesselCode(null);
							objJournalVoucherCreditVatBean.setSectorCode(null);
							objJournalVoucherCreditVatBean.setSubGroupAccount(objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4));
							objJournalVoucherCreditVatBean.setBcDebitAmount(0.0);
							objJournalVoucherCreditVatBean.setBcCreditAmount(objPurchaseInvoiceDetailBean.getVatTaxBcAmount());
							// objJournalVoucherCreditVatBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
							objJournalVoucherCreditVatBean.setEmployeeCode(null);
							objJournalVoucherCreditVatBean.setPortCode(null);
							objJournalVoucherCreditVatBean.setAgentCode(null);
							objJournalVoucherCreditVatBean.setCountryCode(null);
							objJournalVoucherCreditVatBean.setCustomerCode(null);
							objJournalVoucherCreditVatBean.setSupplierCode(null);
							objJournalVoucherCreditVatBean.setDesignationCode(null);
							objJournalVoucherCreditVatBean.setCompanyCode(objPurchaseInvoiceDetailBean.getCompanyCode());
							objJournalVoucherCreditVatBean.setCostCenter(null);
							objJournalVoucherCreditVatBean.setQuantityGO(null);
							objJournalVoucherCreditVatBean.setQuantityFO(null);
							objJournalVoucherCreditVatBean.setPortSequence(null);
							objJournalVoucherCreditVatBean.setAssetCode(null);
							lJournalVoucherList.add(objJournalVoucherCreditVatBean);

							// VAT debit entry
							JournalVoucherBean objJournalVoucherDebitVatBean = new JournalVoucherBean();
							objJournalVoucherDebitVatBean.setAccountCode(objPurchaseInvoiceDetailBean.getVatTaxAcctCode());
							objJournalVoucherDebitVatBean.setCurrency("AED");
							objJournalVoucherDebitVatBean.setExchangeRate(objPurchaseInvoiceDetailBean.getVatTaxExcRate());
							objJournalVoucherDebitVatBean.setTcDebitAmount(objPurchaseInvoiceDetailBean.getVatTaxAmount());
							//objJournalVoucherDebitVatBean.setNarration(AccountsConstants.SYSTEM_BALANCE_TRANSACION + " - " + creditnarration);
							objJournalVoucherDebitVatBean.setNarration(objPurchaseInvoiceDetailBean.getShortDetail());
							objJournalVoucherDebitVatBean.setTcCreditAmount(0.0);
							objJournalVoucherDebitVatBean.setDepartmentCode(null);
							objJournalVoucherDebitVatBean.setVoyageCode(null);
							objJournalVoucherDebitVatBean.setVesselCode(null);
							objJournalVoucherDebitVatBean.setSectorCode(null);
							objJournalVoucherDebitVatBean.setSubGroupAccount(objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4));
							objJournalVoucherDebitVatBean.setBcDebitAmount(objPurchaseInvoiceDetailBean.getVatTaxBcAmount());
							objJournalVoucherDebitVatBean.setBcCreditAmount(0.0);
							// objJournalVoucherDebitVatBean.setSubAccountCode(objPurchaseInvoiceDetailBean.getSubAccountCode());
							objJournalVoucherDebitVatBean.setEmployeeCode(null);
							objJournalVoucherDebitVatBean.setPortCode(null);
							objJournalVoucherDebitVatBean.setAgentCode(null);
							objJournalVoucherDebitVatBean.setCountryCode(null);
							objJournalVoucherDebitVatBean.setCustomerCode(null);
							objJournalVoucherDebitVatBean.setSupplierCode(null);
							objJournalVoucherDebitVatBean.setDesignationCode(null);
							objJournalVoucherDebitVatBean.setCompanyCode(objPurchaseInvoiceListBean.getCompany());
							objJournalVoucherDebitVatBean.setCostCenter(null);
							objJournalVoucherDebitVatBean.setQuantityGO(null);
							objJournalVoucherDebitVatBean.setQuantityFO(null);
							objJournalVoucherDebitVatBean.setPortSequence(null);
							objJournalVoucherDebitVatBean.setAssetCode(null);
							lJournalVoucherList.add(objJournalVoucherDebitVatBean);

						}
					}

				}

				objPurchaseInvoiceDetailBean.setSubGrpCode(objPurchaseInvoiceDetailBean.getAccountHeadCode().substring(0, 4));
				if (objPurchaseInvoiceDetailBean.getShortDetail() == null || objPurchaseInvoiceDetailBean.getShortDetail().equalsIgnoreCase("")) {
					objPurchaseInvoiceDetailBean.setShortDetail("TEST");
				}
				if(objPurchaseInvoiceDetailBean.getPortCode()!=null){
				if(objPurchaseInvoiceDetailBean.getPortCode().contains("-")){
					String[] polseq=objPurchaseInvoiceDetailBean.getPortCode().split("-");
					objPurchaseInvoiceDetailBean.setPortSequence(polseq[0]);
					objPurchaseInvoiceDetailBean.setPortCode(polseq[1]);
					}
				}

				int iPinDtl = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL_VAT, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo(),
						objPurchaseInvoiceDetailBean.getAccountHeadCode(), objPurchaseInvoiceDetailBean.getShortDetail(), objPurchaseInvoiceDetailBean.getCurrency(),
						objPurchaseInvoiceDetailBean.getExchangeRate(), objPurchaseInvoiceDetailBean.getBcAmount(), objPurchaseInvoiceDetailBean.getTcAmount(),
						objPurchaseInvoiceDetailBean.getDepartmentCode(), objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(),
						objPurchaseInvoiceDetailBean.getSectorCode(), objPurchaseInvoiceDetailBean.getSubGrpCode(), siNo, objPurchaseInvoiceDetailBean.getSubAccountCode(),
						objPurchaseInvoiceDetailBean.getEmployeeCode(), objPurchaseInvoiceDetailBean.getPortCode(), objPurchaseInvoiceDetailBean.getAgentCode(),
						objPurchaseInvoiceDetailBean.getCountryCode(), objPurchaseInvoiceDetailBean.getCustomerCode(), objPurchaseInvoiceDetailBean.getSupplierCode(),
						objPurchaseInvoiceDetailBean.getDesignationCode(), objPurchaseInvoiceDetailBean.getCompanyCode(), objPurchaseInvoiceDetailBean.getCostCenter(),
						objPurchaseInvoiceDetailBean.getQuantityGO(), objPurchaseInvoiceDetailBean.getQuantityFO(), objPurchaseInvoiceDetailBean.getPortSequence(),
						objPurchaseInvoiceListBean.getRefNo(), objPurchaseInvoiceDetailBean.getAssetCode(), objPurchaseInvoiceDetailBean.getFromDate(),
						objPurchaseInvoiceDetailBean.getToDate(), objPurchaseInvoiceDetailBean.getVatTaxPercent(), objPurchaseInvoiceDetailBean.getVatTaxExcRate(),
						objPurchaseInvoiceDetailBean.getVatTaxAmount(), objPurchaseInvoiceDetailBean.getVatTaxBcAmount(),objPurchaseInvoiceDetailBean.getJvType(),objPurchaseInvoiceDetailBean.getLocalAmt() });
				siNo++;
				if (objPurchaseInvoiceDetailBean.isVatCheck()) {
					
					jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL, new Object[] { objPurchaseInvoiceListBean.getPuchaseInvoiceNo(),
							objPurchaseInvoiceDetailBean.getVatTaxAcctCode(), objPurchaseInvoiceDetailBean.getShortDetail(), "AED",
							objPurchaseInvoiceDetailBean.getVatTaxExcRate(), objPurchaseInvoiceDetailBean.getVatTaxBcAmount(), objPurchaseInvoiceDetailBean.getVatTaxAmount(),
							null, objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(), null, objPurchaseInvoiceDetailBean.getVatTaxAcctCode().substring(0, 4), siNo, objPurchaseInvoiceDetailBean.getSubAccountCode(), null,
							null, null, null, null, null, null, objPurchaseInvoiceDetailBean.getCompanyCode(), null, null, null, null, objPurchaseInvoiceListBean.getRefNo(), null,
							null, null ,objPurchaseInvoiceDetailBean.getJvType(), objPurchaseInvoiceDetailBean.getVatTaxAmount()});
					
					siNo++;
					
					
				}
				
				if (iPinDtl > 0) {
					isSuccess = true;
					weeklyPerformanceDao.closeWprIfUnlocked(objPurchaseInvoiceDetailBean.getVoyageCode());
					UserLog userLog = userlogDao.userLogForInsert(objPurchaseInvoiceDetailBean, objPurchaseInvoiceListBean.getPuchaseInvoiceNo(), userId);
					auditLogDao.auditLogForInsert(objPurchaseInvoiceDetailBean, userLog, null);
				}
				
			

				iCounter++;

			}
			//int iCrDtl = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL_MAIN, new Object[] { draftpin,draftpin });

			
			// Auto generated jv for inter-company transaction
			isInterCompanyTransaction=false;
			if (isInterCompanyTransaction) {
				try {
					String journalNumber = generateJournalVoucherNumber_New(objPurchaseInvoiceListBean.getCompany(), approveDate);
					String journalRefNo = getJournalRefernceNo(objPurchaseInvoiceListBean.getCompany(), journalNumber);
					int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNumber, approveDate, AccountsConstants.SYSTEM_BALANCE_TRANSACION, userId,
									objPurchaseInvoiceListBean.getCompany(), journalRefNo,null});

					int iJvDtlCount = 1;
					for (JournalVoucherBean objJournalVoucherBean : lJournalVoucherList) {
						jdbcTemplate.update(
								JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
										objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), objJournalVoucherBean.getBcDebitAmount(),
										objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(),
										objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(),
										objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(),
										objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), journalRefNo, objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit() });

						iJvDtlCount++;
					}

					// updating Purchase Invoice hdr table- for relating jv.no

					jdbcTemplate.update(PurchaseInvoiceQueryUtil.UPDATE_JVNO_PURCHASE_INV_HDR, new Object[] { journalNumber, objPurchaseInvoiceListBean.getPuchaseInvoiceNo() });
				} catch (Exception e) {
					//LOGGER.error("Error in ", e);
				}
				
				
			
		}
			
			List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList("select ins_inter_company_entries_for_PIN(?)", 
					new Object[] {objPurchaseInvoiceListBean.getPuchaseInvoiceNo()});
			
			/*if (iCounter > 0)
			flag = true;*/
		}catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Credit Note Detail Records!", e);
		}
		return true;
	}


	@Override
	public PurchaseInvoiceResultBean addPurchaseInvoiceMain(String purchaseInvoiceNo, String userId, String approveDate) throws CustomException, ParseException {
		
		PurchaseInvoiceResultBean objresult = new PurchaseInvoiceResultBean();
		boolean isSuccess = false;
		PurchaseInvoiceListBean obj = new PurchaseInvoiceListBean();
		int j = 0;
		String sInvoice = "";
		String draftNo = "";
		int pinFileCountChk=0;
		String sMessage = "";
		String wprVoyageChk="";
		boolean checkDate = false;
		
		try {
			
			String approvate = approveDate;
			String[] apprdt = approvate.split("/");
			checkDate = objCashBankReceiptDAO.getloggedcompany(approvate);

			if (checkDate) {
				sMessage = "Account Closed for Year " + apprdt[2];
				objresult.setMessage(sMessage);
				objresult.setSuccess(false);
			}else {
			
			String SelectedIds[] = purchaseInvoiceNo.split(",");

			for (int i = 0; i < SelectedIds.length; i++) {
				wprVoyageChk = checkClosedWprVoyage(SelectedIds[i]);
                if(wprVoyageChk!=null && !wprVoyageChk.isEmpty()) {
    				objresult.setMessage(wprVoyageChk);
    				objresult.setSuccess(false);
    				return objresult;
                }
				isSuccess = UpdateTempPIN(SelectedIds[i], userId);

				objresult = savePINHDRfromdraft(SelectedIds[i], userId, approveDate);

				// ADDED BY SUNDAR FOR DRAFT FILE INSERTIONS

				if (objresult.getPurchaseInvoiceNo() != null && !objresult.getPurchaseInvoiceNo().isEmpty()) {

					sInvoice = objresult.getPurchaseInvoiceNo();
					draftNo = purchaseInvoiceNo;

					j = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getDraftFileCount, new Object[] { draftNo }, Integer.class);

					if (j > 0) {

						FileCopyThread(draftNo, sInvoice);

						jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteQuotationFiles, draftNo);

					}

				}

				// END
				pinFileCountChk = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.FILE_UPLOAD_CHECK, new Object[] { sInvoice }, Integer.class);
				
				if(pinFileCountChk >0) {
					isSuccess = savePINDtlfromdraft(SelectedIds[i], userId, approveDate);
					isSuccess = savePINHeaderProcedureCall(SelectedIds[i], userId, approveDate);
				}

				objresult.setSuccess(isSuccess);

			}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objresult;
	}

	private boolean UpdateTempPIN(String purchaseInvoiceNo, String userId) {
		boolean flag = false;
		/*UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();*/
		try {
			int iCrHdr = jdbcTemplate.update(PurchaseInvoiceQueryUtil.update_purchaseinvoice_hdr_temp, new Object[] { "Y", userId, purchaseInvoiceNo });

			if (iCrHdr > 0)
				flag = true;
			System.out.println("updateStatusPurchaseInvTempHdrData:::::::::::::::::::::::::::" + flag +"invoice No :::"+purchaseInvoiceNo);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Status of Credit Note Temp Header Records!", e);
		}
		return flag;
		
	}
	
	private boolean Updateactualinvoice(String originalinv, String draftinv, String userId ) {
		boolean flag = false;
		/*UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();*/
		try {
			int iCrHdr = jdbcTemplate.update(PurchaseInvoiceQueryUtil.update_purchaseinvoice_hdr_temp_ACTUVAL_INV, new Object[] { originalinv, draftinv });

			if (iCrHdr > 0)
				flag = true;
			System.out.println("Update actual invoice::::::::::::::::::::::::::" + originalinv +"Draft  No :::"+draftinv);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in update Status of Credit Note Temp Header Records!", e);
		}
		return flag;
		
	}


	
	
	
	private boolean savePINHeaderProcedureCall(String PinNumber, String sUserId, String approveDate) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			PurchaseInvoiceListBean objpinbean = new PurchaseInvoiceListBean();
			objpinbean = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_PIN_HDR_FOR_GL, new Object[] { PinNumber }, new BeanPropertyRowMapper<>(
					PurchaseInvoiceListBean.class));

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objpinbean.getPuchaseInvoiceNo());
//			objGeneralLedgerProcedureBean.setTransactionNo(objpinbean.getPuchaseInvoiceNo());

			objGeneralLedgerProcedureBean.setCurrencyCode(objpinbean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objpinbean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(objpinbean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objpinbean.getTcAmount());

			objGeneralLedgerProcedureBean.setLedgerDate(approveDate);
			objGeneralLedgerProcedureBean.setCompanyCode(objpinbean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objpinbean.getSupplier());
			objGeneralLedgerProcedureBean.setNarration(objpinbean.getDescription());
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(objpinbean.getPartyInvoiceDate());
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(objpinbean.getPartyInvoiceNo());
			objGeneralLedgerProcedureBean.setRefNo(objpinbean.getRefNo());
			
		
			System.out.println("LEDGERdATE::::::::::::::::" + objGeneralLedgerProcedureBean.getLedgerDate());
			System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::"
					+ CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1));
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());

			jdbcTemplate.queryForList(
					PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION,
					new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
							objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(), objGeneralLedgerProcedureBean.getExchangeRate(), 0,
							objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), "INSERT",
							CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0,
							objGeneralLedgerProcedureBean.getCompanyCode(), objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(),
							objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
							CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(), CommonUtil.DISPLAY_DATE_FORMAT1),
							objGeneralLedgerProcedureBean.getRefNo() });

			isSuccess = true;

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
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private boolean checkInvoiceExist(String InvocieNumber) {
		String sInvoiceNo = "";
		boolean isSuccess = true;
		String invoiceNo;
		String supplier = null;
		String description = null;
		String bcamount = null;
		String partyinvoiceno = null;
		String supplier1 = "";
		String description1 = "";
		String bcamount1 = "";
		String partyinvoiceno1 = "";
		String invoiceNo1;

		jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(
				"select invoice_no,supplier,description, bc_amount , partyinvoice_no from pur_inv_hdrtemp_pending where invoice_no = ?", new Object[] { InvocieNumber });
		for (Map row : rows) {

			invoiceNo = checkData(String.valueOf(row.get("invoice_no")));
			supplier = checkData(String.valueOf(row.get("supplier")));
			description = checkData(String.valueOf(row.get("description")));
			bcamount = checkData(String.valueOf(row.get("bc_amount")));
			partyinvoiceno = checkData(String.valueOf(row.get("partyinvoice_no")));
		}
		List<Map<String, Object>> row1s = jdbcTemplate.queryForList(
				"select invoice_no,supplier,description, bc_amount , partyinvoice_no from purchase_invoice_hdr where invoice_no = ?", new Object[] { InvocieNumber });
		for (Map row1 : row1s) {

			invoiceNo1 = checkData(String.valueOf(row1.get("invoice_no")));
			supplier1 = checkData(String.valueOf(row1.get("supplier")));
			description1 = checkData(String.valueOf(row1.get("description")));
			bcamount1 = checkData(String.valueOf(row1.get("bc_amount")));
			partyinvoiceno1 = checkData(String.valueOf(row1.get("partyinvoice_no")));
		}
		if (supplier.equals(supplier1) && (description.equals(description1))) {
			if (bcamount.equals(bcamount1) && (partyinvoiceno.equals(partyinvoiceno1))) {
				isSuccess = false;
			}

		}
		return isSuccess;

	}

	@Override
	public boolean approveCreditNoteData(String creditnoteCode, String userId) {
		// TODO Auto-generated method stub
		return false;
	}
	
	// ADDED BY SUNDAR 
	
	@Override
	public PurchaseInvoiceResultBean fileUploadCheck(String purchaseDraftNo) throws Exception {
		
		PurchaseInvoiceResultBean bean =  new PurchaseInvoiceResultBean ();
		
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			int j = jdbcTemplate.queryForInt(PurchaseInvoiceQueryUtil.FILE_UPLOAD_CHECK,new Object[]{purchaseDraftNo.trim()});
			
			if(j>0) {
				bean.setSuccess(true);
			}else {
			    bean.setSuccess(false);
			}
			
		}
		
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return bean;
		
	}
	
	private void FileCopyThread(String draftno, String sInvoice) {
		System.out.println("Thread");

		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		String claim_id = "", originalPath = "";
		try {
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { draftno }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class));

			for (PurchaseInvoiceListBean objFileList : fileList) {
				
				// ADDED BY SUNDAR FOR UNBEDGET CLAIM SIDE FILE INSERTIONS FROM MSA SCREEN

				claim_id = objQuotationService.claimIdCheck(draftno);
				if (claim_id != null && !claim_id.isEmpty()) {
					originalPath = ConfigurationProps.exportFilesPath + "/" + claim_id;
				} else {
					originalPath = ConfigurationProps.quotationFilesPath + "/" + draftno;
				}

				// END

				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + sInvoice;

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
					com.google.common.io.Files.copy(original, destination);
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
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
	
	// ADDED BY SUNDAR END
	
	@Override
	public boolean deleteFile(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			isdeleted = deleteSavedFiles(objPurchaseInvoiceBean.getPurchaseDraftNo(),objPurchaseInvoiceBean.getFilename());
			jdbcTemplate.update(PurchaseInvoiceQueryUtil.delete_Files, objPurchaseInvoiceBean.getPurchaseDraftNo(),objPurchaseInvoiceBean.getFilename());
			
		} catch (Exception e) {
			e.printStackTrace();
			isdeleted= false;
		}
		return isdeleted;
	}

	private boolean deleteSavedFiles(String purchaseDraftNo, String filename) {
		// TODO Auto-generated method stub
		boolean result = false;
		try { 
			
		 String filepath = ConfigurationProps.quotationFilesPath+"/"+purchaseDraftNo+"/"+filename;
		 File file = new File(filepath);
		 result = Files.deleteIfExists(file.toPath());
 
        } 
        catch(NoSuchFileException e) 
        { 
            System.out.println("No such file/directory exists"); 
        } 
        catch(DirectoryNotEmptyException e) 
        { 
            System.out.println("Directory is not empty."); 
        } 
        catch(IOException e) 
        { 
            System.out.println("Invalid permissions."); 
        } 

        System.out.println("Deletion successful.");
        
		if (result) {
			return true;
		} else {
			return false;
		}
       
        
	}

	@Override
	public List<PurchaseInvoiceListBean> getAccountListMda() throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<PurchaseInvoiceListBean> acctDrpDwn = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn1);
				for (Map row : rows) {
					PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
					bean.setId((String) row.get("accountHeadCode"));
					bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
					bean.setAccountHeadCode((String) row.get("accountHeadCode"));
					bean.setAccountHeadName((String) row.get("accountHeadName"));
					bean.setCurrency((String) row.get("currency"));
					if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
						bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
					}
					bean.setAcctType((String) row.get("acct_head_for"));
					
					acctDrpDwn.add(bean);
				}
			} else {
				List<Map<String, Object>> rows= null;
				if("E739".equalsIgnoreCase(userDetails.getUserId()) || "E849".equalsIgnoreCase(userDetails.getUserId()) || "E1150".equalsIgnoreCase(userDetails.getUserId())) {
					rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra1);
				}else {
						rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI1);
				}
				for (Map row : rows) {
					PurchaseInvoiceListBean bean = new PurchaseInvoiceListBean();
					bean.setId((String) row.get("accountHeadCode"));
					bean.setText((String) row.get("accountHeadCode") + " - " + (String) row.get("accountHeadName"));
					bean.setAccountHeadCode((String) row.get("accountHeadCode"));
					bean.setAccountHeadName((String) row.get("accountHeadName"));
					bean.setCurrency((String) row.get("currency"));
					if (row.get("exchangeRate") != null && row.get("exchangeRate") != "") {
						bean.setExchangeRate(Double.parseDouble((String) row.get("exchangeRate")));
					}
					bean.setAcctType((String) row.get("acct_head_for"));
					acctDrpDwn.add(bean);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
			throw new CustomException("Error in Get Voyage List");
		}
		return acctDrpDwn;
	}
	
	private String checkClosedWprVoyage(String Pin) {
		  try {
				List<Map<String, Object>> row = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.getPinDetails, new Object[] { Pin });
				double totalBcAmount = row.stream().mapToDouble(m -> m.get("bc_amount") != null ? ((Number) m.get("bc_amount")).doubleValue() : 0.0) .sum();
              for(Map val:row) {
				  PurchaseInvoiceListBean bean =  getVoyagecheck(((String)val.get("voyage")), ((String)val.get("act_name")));
	               if(bean.isSuccess() && totalBcAmount>500.0) {
	              	 return "voyage "+ ((String)val.get("voyage")) + " is closed in the wpr. And the Total amount is above $500 ";
	               }
              }
			  
		  }catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	
	@Override
	public PurchaseInvoiceResultBean addRecurringPIN(PurchaseInvoiceListBean objPurchaseInvoice, String userId) {

	    boolean isSuccess = false;
	    boolean checkDate = false;
	    PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
	    List<PurchaseInvoiceListBean> finalList = new ArrayList<>();

	    try {
	        // VALIDATION — Ensure DateList is populated
	        if (objPurchaseInvoice.getDateList() == null || objPurchaseInvoice.getDateList().isEmpty()) {
	            objResultBean.setSuccess(false);
	            objResultBean.setMessage("Date List is empty");
	            return objResultBean;
	        }
	        
	        
//	        Validate ALL dates first
	        for (PurchaseInvoiceListBean beav : objPurchaseInvoice.getDateList()) {
	            String invDateStr = beav.getPuchaseInvoiceDate();
	            String[] dateArr = invDateStr.split("/");
	            String year = dateArr[2];

	            if (isAccountClosed(invDateStr)) {
	                objResultBean.setSuccess(false);
	                objResultBean.setMessage("Account Closed for year of entry: " + year);
	                return objResultBean;
	            }
	        }

	        // Build cloned list for each date
	        for (PurchaseInvoiceListBean beav : objPurchaseInvoice.getDateList()) {
	            PurchaseInvoiceListBean editBean = getPurchaseInvoiceDetail(objPurchaseInvoice.getPuchaseInvoiceNo());
	            if (editBean == null) {
	                throw new Exception("Could not fetch details for Purchase Invoice: " + objPurchaseInvoice.getPuchaseInvoiceNo());
	            }

	            // Assign new date
	            editBean.setPuchaseInvoiceDate(beav.getPuchaseInvoiceDate());
	            finalList.add(editBean);
	        }

	        // Now loop through each cloned object
	        for (PurchaseInvoiceListBean objPINData : finalList) {
	        	
	            // --- DATE VALIDATION ---
	            DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	            Date date = formatter.parse(objPINData.getPuchaseInvoiceDate());

	            SimpleDateFormat df = new SimpleDateFormat("yyyy");
	            String pinYear = df.format(date);
	            String pinDate = pinYear.substring(2);

	            // FETCH DETAIL LIST
	            if (objPINData.getPurchaseInvoiceDetail() == null ||
	                objPINData.getPurchaseInvoiceDetail().isEmpty()) {
	                throw new Exception("Invoice Details are empty for base invoice: " + objPINData.getPuchaseInvoiceNo());
	            }

	            // Get company and generate PIN number
	            PurchaseInvoiceDetailBean objBean = objPINData.getPurchaseInvoiceDetail().get(0);
	            String sLocation = getLocationForCompany(objBean.getCompanyCode());
	            String pinNumber = getInvoiceNo(objPINData.getPuchaseInvoiceDate(), sLocation);

	            if (pinNumber == null || pinNumber.isEmpty()) {
	                throw new Exception("Failed to generate Invoice Number sequence.");
	            }

	            // ASSIGN NEW NUMBER + REF
	            objPINData.setPuchaseInvoiceNo(pinNumber);
	            objPINData.setRefNo(pinNumber);

	            List<PurchaseInvoiceDetailBean> lDetailList = objPINData.getPurchaseInvoiceDetail();

	            // **************************************
	            // SUB ACCOUNT VALIDATION (temporarily simple)
	            // **************************************
	            int acccount = lDetailList.size();

	            if (lDetailList.size() != acccount) {
	                objResultBean.setMessage("Sub account validation failed.");
	                objResultBean.setSuccess(false);
	                return objResultBean;
	            }

	            // **************************************
	            // TOTAL VALIDATION
	            // **************************************
	            if (objPINData.getBcTotal() != objPINData.getTcTotal()) {
	                objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
	                objResultBean.setSuccess(false);
	                return objResultBean;
	            }

	            // **************************************
	            // INSERT HEADER
	            // **************************************
	            int pinHdr = jdbcTemplate.update(
	                    PurchaseInvoiceQueryUtil.sAddPurchaseInvoice,
	                    new Object[]{
	                            pinNumber,                     
	                            objPINData.getPuchaseInvoiceDate(),
	                            objPINData.getPurchaseOrderNo(),     
	                            objPINData.getSupplier(),            
	                            objPINData.getDueDate(),             
	                            objPINData.getCurrency(),            
	                            objPINData.getExchangeRate(),        
	                            userId,                             
	                            objPINData.getPartyInvoiceNo(),      
	                            objPINData.getPartyInvoiceDate(),    
	                            objPINData.getBcAmount(),            
	                            objPINData.getTcAmount(),            
	                            objPINData.getCompany(),             
	                            objPINData.getDescription(),         
	                            AccountsConstants.TRADE_CREDITORS_AH,
	                            AccountsConstants.TRADE_CREDITORS_SG,
	                            pinNumber,                           
	                            objPINData.isMsaFlag(),              
	                            objPINData.isTradeflag()             
	                    }
	            );

	            if (pinHdr <= 0) {
	                objResultBean.setSuccess(false);
	                objResultBean.setMessage("Header Insert Failed for " + pinNumber);
	                return objResultBean;
	            }

	            // **************************************
	            // SAVE DETAILS
	            // **************************************
	            isSuccess = savePurchaseInvoiceCreditHeaderProcedureCall(objPINData);
	            isSuccess = savePurchaseInvoiceDueDateDetail(objPINData);
	            isSuccess = savePurchaseInvoiceDetail(objPINData, userId, objPINData.getPuchaseInvoiceDate());

	            if (!isSuccess) {
	                objResultBean.setSuccess(false);
	                objResultBean.setMessage("Header saved but Details failed to save for " + pinNumber);
	                return objResultBean;
	            }

	            objResultBean.setPurchaseInvoiceNo(pinNumber);
	            objResultBean.setSuccess(true);
	        }

	    } catch (DataAccessException e) {
	        e.printStackTrace();  // important
	        objResultBean.setSuccess(false);
	        objResultBean.setMessage("DATABASE ERROR: " + e.getRootCause().getMessage());
	        return objResultBean;

	    } catch (Exception e) {
	        e.printStackTrace();
	        objResultBean.setSuccess(false);
	        objResultBean.setMessage("SYSTEM ERROR: " + e.getMessage());
	        return objResultBean;
	    }

	    return objResultBean;
	}
	@Override
	public List<Map<String, Object>> getPurchaseInvoiceExportData(String fromDate, String toDate) {
		String query = "SELECT * FROM get_purchase_invoice_details(TO_DATE(?, 'DD/MM/YYYY'), TO_DATE(?, 'DD/MM/YYYY'))";
		return jdbcTemplate.queryForList(query, fromDate, toDate);
	}

	private boolean isAccountClosed(String invDateStr) {
	    
		try {
	        boolean checkDate = objCashBankReceiptDAO.getloggedcompany(invDateStr);

	        if (checkDate) {
	            return true; // year closed
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}
}

