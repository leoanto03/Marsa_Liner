package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.EstimatesDAOImpl;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PrintPurchaseInvoiceBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDetailBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingDAO;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingDAOImpl;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingResultBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingService;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDAO;
import com.feedertech.salesmktg.porttariff.PortTariffBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelDAO;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Repository
public class DisbursementInvoiceDaoImpl implements DisbursementInvoiceDao {
	
	@Autowired
	private PortTariffDetailExcelService portTariffDetailExcelService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	private AgencyTariffDetailService agencyTariffService;
	
	@Autowired
	private LoadingSummaryDAO objLoadingSummaryDAO;
	
	@Autowired
	PortTariffDetailExcelDAO objPortTariffDetailExcelDAO;
	
	@Autowired
	CommonUtilityDAO objCommonUtilityDAO;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(DocumentInfoDAOImpl.class);
	
	@Autowired
	EstimatesDAOImpl estimatesDAOImpl;
	
	@Autowired
	private DisbursementAccountingService disbursementAccountingService;
	
	final DecimalFormat dfNew = new DecimalFormat("0.00");

	
	@Override
	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceList(String formCode, String userId) {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_INVOICE_LIST,new Object[] {userDetails.getUserId(),userDetails.getUserId(),userDetails.getUserId()},
					new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
			
			 String maxPIAnumdu = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_PIA_NUM,new Object[] {},String.class);
			 String maxPDAnumsin = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_SIN_NUM,new Object[] {},String.class);

			 for (DisbursementInvoiceBean objDisbursementInvoiceBean : lDisbursementInvoiceList) {
				
				 
					if (objDisbursementInvoiceBean.getPuchaseInvoiceNo().equals(maxPIAnumdu) || objDisbursementInvoiceBean.getPuchaseInvoiceNo().equals(maxPDAnumsin) ) {
						objDisbursementInvoiceBean.setDelete(true);
					}
					else
					{
						objDisbursementInvoiceBean.setDelete(false);
					}
					
					 // ADDED BY SUGAND
					 if(objDisbursementInvoiceBean.getPuchaseInvoiceNo().contains("GPDA")){
						 if(objDisbursementInvoiceBean.getUserId().equalsIgnoreCase(userDetails.getUserId())){
							 objDisbursementInvoiceBean.setDelete(true);
						 }
					 }
					
					 // END
					

			 }
			 auditLogDao.auditLogForInsertList(new Object(), "F0403", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lDisbursementInvoiceList;

	}
	
	
	
	@Override
	public List<DisbursementInvoiceBean> getdisbursementinvoice(String pocode) { 
		List<DisbursementInvoiceBean> lBean = new ArrayList<>();
		try {
			
			String where =" where invoice_no ilike '%"+pocode+"%' and null_or_empty(invoice_no)=false";
			String con =" order by invoice_no";
			String query = (DisbursementInvoiceQueryUtil.GET_ALLOCATION_INVOICE+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				DisbursementInvoiceBean bean = new DisbursementInvoiceBean();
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
	public List<DisbursementInvoiceBean> getDisbursemenrSerachInvoiceList(String formCode, String userId,String allocno) {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_INVOICE_SERACH_LIST,new Object[] {allocno,userDetails.getUserId()},
					new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class)); //,userDetails.getUserId(),userDetails.getUserId(),
			
			 String maxPIAnumdu = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_PIA_NUM,new Object[] {},String.class);
			 String maxPDAnumsin = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_SIN_NUM,new Object[] {},String.class);

			 //String maxPDAnum = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_PDA_NUM,new Object[] {},String.class);

			 for (DisbursementInvoiceBean objDisbursementInvoiceBean : lDisbursementInvoiceList) {
				
					if (objDisbursementInvoiceBean.getPuchaseInvoiceNo().equals(maxPIAnumdu) || objDisbursementInvoiceBean.getPuchaseInvoiceNo().equals(maxPDAnumsin) ) {
						objDisbursementInvoiceBean.setDelete(true);
					}
					else
					{
						objDisbursementInvoiceBean.setDelete(false);
					}
					

			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lDisbursementInvoiceList;

	}
	
	@Override
	public List<ProvisionalAllocationBean> getSavedAllocationList() {
		List<ProvisionalAllocationBean> lProvisionalAllocationList = new ArrayList<>();
		try {
			lProvisionalAllocationList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_SAVED_ALLOCATED_LIST,
					new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lProvisionalAllocationList;
	}


	@Override
	public boolean saveProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		/*try {*/
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			//String sInvoice = getInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)), location);
			String sInvoice = getInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6), location);
			//
			
			// create JV 
			String journalNumber = generateJournalNumber(objDisbursementInvoiceBean.getCompany());
			String sRefNo = getRefernceNoEx(objDisbursementInvoiceBean.getCompany(), journalNumber);
			
			objDisbursementInvoiceBean.setJvNo(journalNumber);
			objDisbursementInvoiceBean.setRefNo(sRefNo);
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, sCurrentdate,
					"DISBURSEMENT ALLOCATION ", "M001",objDisbursementInvoiceBean.getCompany(), sRefNo, userDetails.getUserId() });
			
			objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
			
			if("".equalsIgnoreCase(objDisbursementInvoiceBean.getCreatedBy()) || objDisbursementInvoiceBean.getCreatedBy() == null){
				objDisbursementInvoiceBean.setCreatedBy(userId);
			}
			int iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE,
					new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(),
							objDisbursementInvoiceBean.getCurrency(), objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(),
							objDisbursementInvoiceBean.getPartyInvoiceNo(), objDisbursementInvoiceBean.getPartyInvoiceDate(),
							objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
							objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(),
							AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,journalNumber, userId });
			
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_PROVIOSNAL_ALLOCATION_HDR,
					new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(),
							objDisbursementInvoiceBean.getCurrency(), objDisbursementInvoiceBean.getExchangeRate(), userId,
							objDisbursementInvoiceBean.getPartyInvoiceNo(), objDisbursementInvoiceBean.getPartyInvoiceDate(),
							objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
							objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(),
							AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,journalNumber });

			if (iTemp > 0) {
				
				isSuccess = saveProvisionAllocDetail(objDisbursementInvoiceBean);
			}

		/*} catch (Exception e) {
			e.printStackTrace();
		}*/
		return isSuccess;
	
	}
	public boolean saveProvisionAllocDetail(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		/*try {*/
			int iCounter=1;
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
			boolean tradeFlag = false;
			
			int iJvDtlCount=1;
			
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				
				String sPortCode = null;
				int iPortSeq = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// save inv detail
				double excessAmt=0,lessAmt=0,actualAmt=0;
				actualAmt=objDisbursementInvoiceDtlBean.getDisbAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
				if(objDisbursementInvoiceDtlBean.getBalanceAmount()>actualAmt){
					excessAmt=objDisbursementInvoiceDtlBean.getBalanceAmount()-actualAmt;
				}
				if(objDisbursementInvoiceDtlBean.getBalanceAmount()<=actualAmt){
					lessAmt=actualAmt-objDisbursementInvoiceDtlBean.getBalanceAmount();
				}
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount()});
				
				
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_PROVIOSNAL_ALLOCATION_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								objDisbursementInvoiceDtlBean.getDisbAmount(),
								objDisbursementInvoiceDtlBean.getBalanceAmount(),
								excessAmt,lessAmt,
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus()});
				
				
				iCounter++;

				jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
						new Object[] {sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getVoyageCode()
								});
				
				// creation of JV code continues here
				
				
				
				jdbcTemplate.update(
						DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objDisbursementInvoiceBean.getJvNo(), objDisbursementInvoiceDtlBean.getAccountHeadCode(), "USD", 1.0,
								objDisbursementInvoiceDtlBean.getBcAmount(), 0, "DISBURSEMET ALLOCATION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
								objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4), objDisbursementInvoiceDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, sPortCode, null, null,
								null, null, null, "C0001", null, null, null, null, objDisbursementInvoiceBean.getRefNo() });
				iJvDtlCount++;
				
				jdbcTemplate.update(
						DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objDisbursementInvoiceBean.getJvNo(), AccountsConstants.TRADE_CREDITORS_AH, "USD", 1.0,
								0,objDisbursementInvoiceDtlBean.getBcAmount(), "DISBURSEMET ALLOCATION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
								AccountsConstants.TRADE_CREDITORS_SG, 0,objDisbursementInvoiceDtlBean.getBcAmount(),  iJvDtlCount, objDisbursementInvoiceBean.getSupplier(), null, sPortCode, null, null,
								null, null, null, "C0001", null, null, null, null, objDisbursementInvoiceBean.getRefNo() });
				iJvDtlCount++;
				System.out.println("STatus="+objDisbursementInvoiceDtlBean.getStatus()+"="+objDisbursementInvoiceDtlBean.getBalanceAmount());
				if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && objDisbursementInvoiceDtlBean.getBalanceAmount()>0){/*
					double dAmount = objDisbursementInvoiceDtlBean.getDisbAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					//dAmount=dAmount-objDisbursementInvoiceDtlBean.getBalanceAmount();
					if(dAmount>objDisbursementInvoiceDtlBean.getBalanceAmount()){
						dAmount=dAmount-objDisbursementInvoiceDtlBean.getBalanceAmount();
						if(dAmount>0){
							jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
											dAmount, 0, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, null,  objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
							
							jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
											0,dAmount, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, null,  objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
							}
					}
					 dAmount = objDisbursementInvoiceDtlBean.getDisbAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount<objDisbursementInvoiceDtlBean.getBalanceAmount()){
						 dAmount = objDisbursementInvoiceDtlBean.getBalanceAmount()-(objDisbursementInvoiceDtlBean.getDisbAmount()-objDisbursementInvoiceDtlBean.getBcAmount());
						//dAmount=objDisbursementInvoiceDtlBean.getBalanceAmount()+dAmount;
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
										dAmount, 0, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, "C0001", null, null, null, null, objDisbursementInvoiceBean.getRefNo() });
						iJvDtlCount++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										0,dAmount, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, "C0001", null, null, null, null,  objDisbursementInvoiceBean.getRefNo() });
						iJvDtlCount++;
					}
					System.out.println("P: "+dAmount);
					
				*/}
				
				
				if("A".equals(objDisbursementInvoiceDtlBean.getStatus())){
				
				if(objDisbursementInvoiceDtlBean.getDisbAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getDisbAmount();
					dAmount=dAmount-objDisbursementInvoiceDtlBean.getBalanceAmount();
					if(dAmount!=0){
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
									dAmount, 0, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, null, objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
									0,dAmount, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, null,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					}
					
				}else if(objDisbursementInvoiceDtlBean.getDisbAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getDisbAmount()-(objDisbursementInvoiceDtlBean.getBcAmount()+objDisbursementInvoiceDtlBean.getBalanceAmount());
					if(dAmount!=0){
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										dAmount, 0, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, "C0001", null, null, null, null,  objDisbursementInvoiceBean.getRefNo() });
						iJvDtlCount++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
										0,dAmount, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, "C0001", null, null, null, null,  objDisbursementInvoiceBean.getRefNo() });
						iJvDtlCount++;
					}
				}
				}
				
				if(objDisbursementInvoiceDtlBean.getCompanyCode().trim().equalsIgnoreCase("C0028") && !tradeFlag) {
					tradeFlag = true;
				}
				
			}
			
			// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
			
			if(!tradeFlag && objDisbursementInvoiceBean.getCompany().trim().equalsIgnoreCase("C0028")) {
				tradeFlag = true;
			}

			if(tradeFlag) {
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
			}
						
			// END

		/*} catch (Exception e) {
			e.printStackTrace();
		}*/
		return true;
	}
	/*
	 * Voyage provision allocation save methods
	 */
	@Override
	public DisbursementInvoiceResultBean allocateInvoice(DisbursementInvoiceBean objDisbursementInvoiceBean) {

		String userId = "";
		String draftNo = "";

		draftNo = objDisbursementInvoiceBean.getPuchaseInvoiceNo();

		if (objDisbursementInvoiceBean.getUserId() != null) {
			if (!"".equalsIgnoreCase(objDisbursementInvoiceBean.getUserId())) {
				userId = objDisbursementInvoiceBean.getUserId();
			}
		} else {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();
		}
		boolean isEstAmt = false;
		boolean isSuccess = false;
		DisbursementInvoiceResultBean disbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		 try { 

		boolean isShortProv = objDisbursementInvoiceBean.isShortProvision();
		boolean isExcessProv = objDisbursementInvoiceBean.isExcessProvision();

		System.out.println("getIsPartial" + objDisbursementInvoiceBean.getIsPartial());

		boolean valid = chkExchnageRate(objDisbursementInvoiceBean);

		for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : objDisbursementInvoiceBean
				.getPurchaseInvoiceDetail()) {

			String sPortCode = "";
			int iPortSeq = 0;
			if (objDisbursementInvoiceDtlBean.getPortCode() != null
					&& !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}

			boolean auditchk = true;
			boolean overtimechk = true;

			if (objDisbursementInvoiceDtlBean.getOtherChargeList() != null) {

				for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {
					isEstAmt = true;
					if (obj.isSelect() && !obj.getChargeType().equalsIgnoreCase("Audit Fee")) {

						auditchk = false;

					} else if (obj.isSelect() && !obj.getChargeType().equalsIgnoreCase("Overtime")) {

						overtimechk = false;
					}
				}

				for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {
					isEstAmt = true;
					if (obj.isSelect()) {

						if (sPortCode.matches("NSICT|BMCT|GTI|IJNPT|NSIGT")) {

							if (auditchk) {

								if (obj.getChargeType().equalsIgnoreCase("Audit Fee")) {

									if (objDisbursementInvoiceDtlBean.getBcAmount() <= 14) {

										isShortProv = false;
										isExcessProv = false;

									}

								}
							}
						}

						if (sPortCode.matches("SAGT|CICT|JCT")) {
							if (overtimechk) {
								if (obj.getChargeType().equalsIgnoreCase("Overtime")) {

									if (objDisbursementInvoiceDtlBean.getBcAmount() <= 300) {

										isShortProv = false;
										isExcessProv = false;

									}

								}

							}
						}

					}

				}
			}

		}

		// JEA tug Charges check

		for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : objDisbursementInvoiceBean
				.getPurchaseInvoiceDetail()) {

			String sPortCode = "";
			int iPortSeq = 0;
			if (objDisbursementInvoiceDtlBean.getPortCode() != null
					&& !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}

			boolean tugchk = true;

			if (objDisbursementInvoiceDtlBean.getPortChargeList() != null) {
				for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
					isEstAmt = true;
					if (obj.isSelect() && !obj.getChargeType().equalsIgnoreCase("TUG USAGE CHRGS")) {

						tugchk = false;

					}
				}

				for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
					isEstAmt = true;
					if (obj.isSelect()) {

						if (sPortCode.contains("JEA")) {

							double convAEDAmount = 0.0;
							double diffAmount = 0.0;

							if (tugchk) {

								if (obj.getChargeType().equalsIgnoreCase("TUG USAGE CHRGS")) {
									// if(objDisbursementInvoiceDtlBean.getCurrency().equalsIgnoreCase("AED")){
									convAEDAmount = objDisbursementInvoiceDtlBean.getSysBcAmount()
											* objDisbursementInvoiceDtlBean.getExchangeRate();
									// }

									diffAmount = convAEDAmount - objDisbursementInvoiceDtlBean.getTcAmount();

									diffAmount = Math.abs(diffAmount);

									if (diffAmount <= 8410) {

										isShortProv = false;
										isExcessProv = false;

									}

								}
							}
						}

					}

				}
			}
		}

		// End jea tug charges check

		if (valid) {

			// ADDED BY SUGAND
			if (objDisbursementInvoiceBean.getBcAmount() <= 100 && isEstAmt) {
				isShortProv = false;
				isExcessProv = false;
			}

			// END

			if (!isShortProv && !isExcessProv) {

				String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
				// String sInvoice =
				// getInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)),
				// location);
				String sInvoice = getInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6),
						location);
				//
				System.out.println(sInvoice);
				objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
				if ("".equalsIgnoreCase(objDisbursementInvoiceBean.getCreatedBy())
						|| objDisbursementInvoiceBean.getCreatedBy() == null) {
					objDisbursementInvoiceBean.setCreatedBy(userId);
				}

				String quotno = "";

				if (objDisbursementInvoiceBean.getQuotNo() == null
						|| objDisbursementInvoiceBean.getQuotNo().isEmpty()) {
					quotno = "-";
				} else {
					quotno = objDisbursementInvoiceBean.getQuotNo();
				}

				int iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_PAR,
						new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(),
								objDisbursementInvoiceBean.getPurchaseOrderNo(),
								objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(),
								objDisbursementInvoiceBean.getCurrency(), objDisbursementInvoiceBean.getExchangeRate(),
								objDisbursementInvoiceBean.getCreatedBy(),
								objDisbursementInvoiceBean.getPartyInvoiceNo(),
								objDisbursementInvoiceBean.getPartyInvoiceDate(),
								objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
								objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(),
								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, null,
								objDisbursementInvoiceBean.getIsPartial(), userId, draftNo, quotno, objDisbursementInvoiceBean.getLocalCurrencyExchangeRate(), objDisbursementInvoiceBean.getLocalAmount() });

				objDisbursementInvoiceBean.setAction("Approved - Voyage Provi Alloc");

				if (iTemp > 0) {

					if (objDisbursementInvoiceBean.getUserId() == null
							|| "".equalsIgnoreCase(objDisbursementInvoiceBean.getUserId())) {

						UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceBean, sInvoice,
								objDisbursementInvoiceBean.getCreatedBy());
						auditLogDao.auditLogForInsert(objDisbursementInvoiceBean, userLog, null);
					}

					savePurchaseInvoiceCreditHeaderProcedureCall(objDisbursementInvoiceBean);
					isSuccess = AllocateInvoiceDetailGL(objDisbursementInvoiceBean);
					disbursementInvoiceResultBean.setCode(sInvoice);

					jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.INSERT_INTER_COMP_ENTR,
							new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo() });
				}

				disbursementInvoiceResultBean.setSuccess(isSuccess);

				// ADDED BY SUGAND
				int filescount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_FILES_COUNT,
						new Object[] { draftNo.trim() }, Integer.class);
				List<ProvisionalAllocationBean> files = new ArrayList<>();
				if (filescount > 0) {
					files = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_FILES, new Object[] { draftNo.trim() },
							new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));

					for (ProvisionalAllocationBean bean : files) {
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES,
								new Object[] { sInvoice, bean.getFilename(), bean.getFilePath() });
					}

				}

			} else {

				// save invoice in draft mode
				String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
				// String sInvoice =
				// getDraftInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)),
				// location);
				String sInvoice = getDraftInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6),
						location);

				objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
				int iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_DRAFT_PAR,
						new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(),
								objDisbursementInvoiceBean.getPurchaseOrderNo(),
								objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(),
								objDisbursementInvoiceBean.getCurrency(), objDisbursementInvoiceBean.getExchangeRate(),
								userId, objDisbursementInvoiceBean.getPartyInvoiceNo(),
								objDisbursementInvoiceBean.getPartyInvoiceDate(),
								objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
								objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(),
								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, null, "D",
								objDisbursementInvoiceBean.getIsPartial(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate(), objDisbursementInvoiceBean.getLocalAmount() });

				if (iTemp > 0) {
					isSuccess = AllocateInvoiceDetailGLDRAFT(objDisbursementInvoiceBean);
					disbursementInvoiceResultBean.setCode(sInvoice);
				}

				disbursementInvoiceResultBean.setSuccess(isSuccess);
			}
		} else {

			disbursementInvoiceResultBean.setSuccess(false);
		}

		disbursementInvoiceResultBean.setShortProvision(isShortProv);
		disbursementInvoiceResultBean.setExcessProvision(isExcessProv);
		
		  } catch (Exception e) { 
			  e.printStackTrace(); 
			  disbursementInvoiceResultBean.setSuccess(false);
			  disbursementInvoiceResultBean.setHasError(true);;
		}
		 
		return disbursementInvoiceResultBean;
	}
	
	
	@Override
	public DisbursementInvoiceResultBean getDisPortCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean  disbursementInvoiceResultBean=new DisbursementInvoiceResultBean();
		List<PortTariffBean> approvelist = new ArrayList<>();	
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		double total=0.0;
		double CorrectedEstTotal=0.0,CorrectedEstJVTotal=0.0, stateAgentEmptyMonitoringTcAmt = 0, exchangeRate = 1, stateAgentEmptyMonitoringAmt = 0;
		String voyageThirdParty = "";
		int stateAgentEmptyMonitoringCount = 0;
		try {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_PORT_COST_AMOUNT,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
				 String vesselCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_VESSEL_CODE,new Object[] {objDisbursementInvoiceBean.getVoyageCode()},String.class);
				 
				 String portCode = jdbcTemplate.queryForObject(
						 DisbursementInvoiceQueryUtil.GET_PORT_CODE, new Object[] {
								 objDisbursementInvoiceBean.getVoyageCode(), objDisbursementInvoiceBean.getPortSeq() },
						 String.class);

				String path="";
				List<PortTariffDetailsBean> test = new ArrayList<>();	
				approvelist=portTariffDetailExcelService.portTariffExcelExportCorrected(path, objDisbursementInvoiceBean.getVoyageCode(), vesselCode, test, objDisbursementInvoiceBean.getPortSeq());
				
			// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
				
			/*
			 * voyageThirdParty =
			 * objLoadingSummaryDAO.getVoyageType(objDisbursementInvoiceBean.getVoyageCode()
			 * );
			 * 
			 * if (voyageThirdParty.equalsIgnoreCase("T") && approvelist.isEmpty() &&
			 * (portCode.trim().equalsIgnoreCase("ICT") ||
			 * portCode.trim().equalsIgnoreCase("IQBGT") ||
			 * portCode.trim().equalsIgnoreCase("UQR"))) {
			 * 
			 * stateAgentEmptyMonitoringCount = jdbcTemplate.queryForObject(
			 * VoyageCostingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COUNT, Integer.class,
			 * objDisbursementInvoiceBean.getVoyageCode().trim(), portCode.trim(),
			 * String.valueOf(objDisbursementInvoiceBean.getPortSeq()).trim(), "IQD");
			 * 
			 * if (stateAgentEmptyMonitoringCount > 0) {
			 * 
			 * stateAgentEmptyMonitoringTcAmt = jdbcTemplate.queryForObject(
			 * VoyageCostingQueryUtil.GET_TOTAL_TC_FOR_STATE_AGENT_EMPTY_MONITORING, new
			 * Object[] { objDisbursementInvoiceBean.getVoyageCode().trim(),
			 * portCode.trim(),
			 * String.valueOf(objDisbursementInvoiceBean.getPortSeq()).trim(), "IQD" },
			 * Double.class);
			 * 
			 * exchangeRate = jdbcTemplate.queryForObject(
			 * VoyageCostingQueryUtil.GET_EXG_RATE_FOR_STATE_AGENT_EMPTY_MONITORING, new
			 * Object[] { objDisbursementInvoiceBean.getVoyageCode().trim(),
			 * portCode.trim(),
			 * String.valueOf(objDisbursementInvoiceBean.getPortSeq()).trim(), "IQD" },
			 * Double.class);
			 * 
			 * stateAgentEmptyMonitoringAmt = jdbcTemplate.queryForObject(
			 * VoyageCostingQueryUtil.GET_TOTAL_FOR_STATE_AGENT_EMPTY_MONITORING, new
			 * Object[] { objDisbursementInvoiceBean.getVoyageCode().trim(),
			 * portCode.trim(),
			 * String.valueOf(objDisbursementInvoiceBean.getPortSeq()).trim(), "IQD" },
			 * Double.class);
			 * 
			 * PortTariffBean bean1 = new PortTariffBean();
			 * bean1.setChargetype1("STATE AGENT EMPTY MONITORING");
			 * bean1.setPortTypeAmt(stateAgentEmptyMonitoringAmt);
			 * bean1.setPortTypeAmtTc(stateAgentEmptyMonitoringTcAmt);
			 * bean1.setPort(portCode.trim());
			 * bean1.setPortSeq(objDisbursementInvoiceBean.getPortSeq());
			 * bean1.setVoyage(objDisbursementInvoiceBean.getVoyageCode().trim());
			 * bean1.setExchange(exchangeRate); approvelist.add(bean1);
			 * 
			 * }
			 * 
			 * }
			 */
							
			// END
				
				List<String> portchargeCorrected = new ArrayList<>();
				List<String> portchargeApproved =new ArrayList<>();
				
				for(PortTariffBean  corrected1 :  approvelist){
					
					portchargeCorrected.add(corrected1.getChargetype1());
					
				}
				
				for(DisbursementInvoiceBean  estimated1 :  lDisbursementInvoiceList){
					
					portchargeApproved.add(estimated1.getChargeType());
					
				}
				
				portchargeCorrected.removeAll(portchargeApproved);
				
				for(DisbursementInvoiceBean  estimated :  lDisbursementInvoiceList){
					
					for(PortTariffBean  corrected :  approvelist){
						
						if(estimated.getChargeType().equalsIgnoreCase(corrected.getChargetype1())){
							
							System.out.println("estimate"+estimated.getChargeType()+"corrected"+corrected.getChargetype1());
							
							System.out.println("estimate"+corrected.getPortTypeAmt());
							if(estimated.getVoyage().equalsIgnoreCase("GALXY-02207") || estimated.getVoyage().equalsIgnoreCase("GALXY-02221") || estimated.getVoyage().equalsIgnoreCase("GALXY-02214")){
								if(estimated.getChargeType().equalsIgnoreCase("TONNAGE DUES - SYSTEM CALCULATED")){
									estimated.setBcAmountCorrected(0);
								}else{
									estimated.setBcAmountCorrected(round(corrected.getPortTypeAmt(),2));
								}
							}else{
								estimated.setBcAmountCorrected(round(corrected.getPortTypeAmt(),2));
							}
							
							
							total=total+corrected.getPortTypeAmt();
							
						}
						
					}
					
				}
				
			// new element after approval	
          if(portchargeCorrected.size()>0 && lDisbursementInvoiceList.size()>0){
        	  
        	  for(String  newElement :  portchargeCorrected){
        		  
        		  if(newElement!=null){
        	  
        	  for(PortTariffBean  corrected :  approvelist){
					
					if(newElement.equalsIgnoreCase(corrected.getChargetype1())){
						DisbursementInvoiceBean  temp=new DisbursementInvoiceBean();
						
						temp.setChargeType(corrected.getChargetype1());
						temp.setBcAmountCorrected(round(corrected.getPortTypeAmt(),2));
						temp.setNewElement("YES");
						temp.setVoyage(corrected.getVoyage());
						temp.setPortSequence(Integer.toString(corrected.getPortSeq()));
						temp.setPort(corrected.getPort());
						temp.setExchangeRate(corrected.getExchange());
						temp.setSlno(0);
						temp.setTax(0.0);
						lDisbursementInvoiceList.add(temp);
						
					}
					
				}
        	  }
        	  
          }
        	  
        	  
          }
				
				
			    	for(PortTariffBean  corrected :  approvelist){
		
						total=total+corrected.getPortTypeAmt();
					}
			    	

			    	 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_PORT, new Object[] {
			    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),
			    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getInvoiceNo()
			    	 });
			    	 
			    	 for (Map row : rows) {
			 			
			    		 CorrectedEstTotal=((BigDecimal) row.get("balance")).doubleValue();
			 		}
					
			    	 if(approvelist.size() == 0) {
			    		 rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_JV_AMT_PORT, new Object[] {
				    			 objDisbursementInvoiceBean.getVoyageCode(), objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq()});
			    		 
			    		 for (Map row : rows1) {	
				    		 CorrectedEstJVTotal=((BigDecimal) row.get("CHARGES")).doubleValue();
				 		}
			    		 total= CorrectedEstJVTotal-CorrectedEstTotal;
			    	 }else {
			    		 total=total-CorrectedEstTotal;
			    	 }
			    	
			    	disbursementInvoiceResultBean.setlDisbursementInvoiceList(lDisbursementInvoiceList);
			    	disbursementInvoiceResultBean.setTotal(total);
				System.out.println("--------------total-------"+total);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementInvoiceResultBean;
	}
	
	
	@Override
	public DisbursementInvoiceResultBean getDisAgencyCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		List<DisbursementInvoiceBean> correctedList = new ArrayList<>();
		DisbursementInvoiceResultBean  disbursementInvoiceResultBean=new DisbursementInvoiceResultBean();
		List<PortTariffBean> approvelist = new ArrayList<>();	
		List<Map<String, Object>> rows = null;
		double total=0.0;
		double CorrectedEstTotal=0.0;
		try {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_AGENCY_COST,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
				
				correctedList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_CORRECTED_AGENCY_COST,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
				List<String> AgencychargeCorrected = new ArrayList<>();
				List<String> AgencychargeApproved =new ArrayList<>();
				
				
                 for(DisbursementInvoiceBean  corrected1 :  correctedList){
					
                	 AgencychargeCorrected.add(corrected1.getChargeType());
					
				}
				
				for(DisbursementInvoiceBean  estimated1 :  lDisbursementInvoiceList){
					
					AgencychargeApproved.add(estimated1.getChargeType());
					
				}
				
				AgencychargeCorrected.removeAll(AgencychargeApproved);
				
				for(DisbursementInvoiceBean  estimated :  lDisbursementInvoiceList){
					
					for(DisbursementInvoiceBean  corrected :  correctedList){
						
						if(estimated.getChargeType().equalsIgnoreCase(corrected.getChargeType())){
							
							System.out.println("estimate"+estimated.getChargeType()+"corrected"+corrected.getChargeType());
							
							System.out.println("estimate"+corrected.getBcAmountCorrected());
							estimated.setBcAmountCorrected(round(corrected.getBcAmountCorrected(),2));
							
							total=total+corrected.getBcAmountCorrected();
							
						}
						
					}
					
				}
				
				// new element after approval	
		          if(AgencychargeCorrected.size()>0 && lDisbursementInvoiceList.size()>0){
		        	  
		        	  for(String  newElement :  AgencychargeCorrected){
		        		  
		        		  if(newElement!=null){
		        	  
		        	  for(DisbursementInvoiceBean  corrected :  correctedList){
							
							if(newElement.equalsIgnoreCase(corrected.getChargeType())){
								DisbursementInvoiceBean  temp=new DisbursementInvoiceBean();
								
								temp.setChargeType(corrected.getChargeType());
								temp.setBcAmountCorrected(round(corrected.getBcAmountCorrected(),2));
								temp.setNewElement("YES");
								temp.setVoyage(corrected.getVoyage());
								temp.setPortSequence(corrected.getPortSequence());
								temp.setPort(corrected.getPort());
								temp.setExchangeRate(corrected.getExchangeRate());
								temp.setSlno(0);
								temp.setTax(0.0);
								lDisbursementInvoiceList.add(temp);
								
							}
							
						}
		        	  }
		        	  
		          }
		        	  
		        	  
		          }
		          
				for(DisbursementInvoiceBean  corrected :  correctedList){
					
					total=total+corrected.getBcAmountCorrected();
				}
				
				 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_AGENCY, new Object[] {
						 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),
		    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getInvoiceNo()
		    	 });
		    	 
		    	 for (Map row : rows) {
		 			
		    		 CorrectedEstTotal=((BigDecimal) row.get("balance")).doubleValue();
		 		}
				
		    	 total=total-CorrectedEstTotal;
				
			    	 
			    	disbursementInvoiceResultBean.setlDisbursementInvoiceList(lDisbursementInvoiceList);
			    	disbursementInvoiceResultBean.setTotal(total);
				System.out.println("--------------total-------"+total);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementInvoiceResultBean;
	}
	
	//added by gokul
		@Override
		public DisbursementInvoiceResultBean getAgencyMonFeeSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isSuccess = false;
			List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
			DisbursementInvoiceResultBean  disbursementInvoiceResultBean=new DisbursementInvoiceResultBean();
			List<Map<String, Object>> rows = null;
			double total=0.0;
			double CorrectedEstTotal=0.0;
			try {
					
					lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_AGENCY_MON_FEE,new Object[] {objDisbursementInvoiceBean.getAccountHeadCode(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPort(),objDisbursementInvoiceBean.getPortSeq(),
							objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPort(),objDisbursementInvoiceBean.getPortSeq()},
							new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
					
				    	disbursementInvoiceResultBean.setlDisbursementInvoiceList(lDisbursementInvoiceList);
				    	disbursementInvoiceResultBean.setTotal(total);
					System.out.println("--------------total-------"+total);
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return disbursementInvoiceResultBean;
		}
	
	@Override
	public DisbursementInvoiceResultBean getDisOtherCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		List<DisbursementInvoiceBean> correctedList = new ArrayList<>();
		DisbursementInvoiceResultBean  disbursementInvoiceResultBean=new DisbursementInvoiceResultBean();
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
		List<PortTariffBean> approvelist = new ArrayList<>();	
		List<String> portchangechargeapplicableports = new ArrayList<>();
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		double total=0.0;
		double CorrectedEstTotal=0.0;
		double BCamount=0.0;
		double BCamountunlash=0.0;
		String otherPort = "";
		Integer otherPortSeq = 0;
		
		String sPortCode = null;
		int iPortSeq = 0;
		if (objDisbursementInvoiceBean.getPort() != null && !objDisbursementInvoiceBean.getPort().trim().isEmpty()) {
			String portArr[] = objDisbursementInvoiceBean.getPort().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}

		try {
			
			List<String> turkeyPortList = new ArrayList<>();
			turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

			portchangechargeapplicableports = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_PORT_CHANGE_CHARGE_APPLICABLE_PORTS, String.class);
			
			if(portchangechargeapplicableports.contains(sPortCode)) {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_OTHER_COST_THLCH,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
			} else {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_OTHER_COST,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},//,objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
			}
			
				for(DisbursementInvoiceBean  estimated :  lDisbursementInvoiceList){
					
						
						if(estimated.getChargeType().equalsIgnoreCase("Audit Fee")){
							
							BCamount=12.00;
							
							
							/*System.out.println("estimate"+estimated.getChargeType()+"corrected"+corrected.getChargeType());
							System.out.println("estimate"+corrected.getBcAmountCorrected());*/
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							//total=total+BCamount;
							
						}
						else if(estimated.getChargeType().equalsIgnoreCase("Terminal Stevedore")){
							
							if(!sPortCode.contains("CNDCB") && !sPortCode.contains("CNXMN") &&
									!sPortCode.contains("CNTSN") && !sPortCode.contains("CNHUA") &&
									!sPortCode.contains("CNTAO") && !sPortCode.contains("CNSHA") &&
									!sPortCode.contains("CNSHK") && !sPortCode.contains("CNNGB") &&
									!sPortCode.contains("CNXGG") && !sPortCode.contains("KRINC") &&
									!sPortCode.contains("KRPUS") && !sPortCode.contains("CNNSA") &&
									!sPortCode.contains("KRKAN") && !sPortCode.contains("THLCH") &&
									!sPortCode.equalsIgnoreCase("JCT") && !sPortCode.equalsIgnoreCase("SAGT") && !sPortCode.equalsIgnoreCase("CICT") &&
									!turkeyPortList.contains(sPortCode.trim())){
							
							rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
							
							
							 for (Map row : rows1) {
						 			
					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
					 		}
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							//total=total+BCamount;
							}
							
						}
                       else if(estimated.getChargeType().equalsIgnoreCase("Tally")){
							
						
                    	   rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TALLY_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
							
							
							 for (Map row : rows1) {
						 			
					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
					 		}
							
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							//total=total+BCamount;
							
						} 
						
				// ADDED BY SUNDAR FOR TALLY EDI

				else if (estimated.getChargeType().equalsIgnoreCase("Tally Edi")) {

					if (sPortCode.equalsIgnoreCase("CNNGB")) {

						rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.get_tally_edi,
								new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

						for (Map row : rows1) {

							BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
						}

					} else {

						BCamount = 0.0;

					}

					estimated.setBcAmountCorrected(round(BCamount, 2));

				}else if(estimated.getChargeType().equalsIgnoreCase("Agency Crc")){
							
							  rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.AGENYC_CRC_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
								
								
								 for (Map row : rows1) {
							 			
						    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
						 		}	
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							//total=total+BCamount;
							
						}
                       else if(estimated.getChargeType().equalsIgnoreCase("Lashing")){
                    	   
                    	   if(sPortCode.equalsIgnoreCase("KRPUS") || sPortCode.equalsIgnoreCase("KRKAN")){
							
                    	       rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.LASHING_GALEX_CIX_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});
                    	       
                    	       
                    	       for (Map row : rows1) {
						 			
  					    		 BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
  					 		}	
                    	   
                    	   }else if(sPortCode.equalsIgnoreCase("PSA")){
                    		   
                    		   rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.LASHING_GALEX_CIX_LOAD, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,Integer.toString(objDisbursementInvoiceBean.getPortSeq())});
                    		   
                    		   for (Map row : rows1) {
						 			
  					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
  					 		}	
                    		   
                    	   }else{
                    		   
                    		   BCamount=0.0;
							
							 
                    	   }
						
						estimated.setBcAmountCorrected(round(BCamount,2));
						
						//total=total+BCamount;
							
						}else if(estimated.getChargeType().equalsIgnoreCase("UnLashing")){
	                    	   
	                    	   if(sPortCode.equalsIgnoreCase("PSA")){
	                    		   
	                    		   rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.LASHING_GALEX_CIX_DISCHARGE, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,Integer.toString(objDisbursementInvoiceBean.getPortSeq())});
	                    		   
	                    		   for (Map row : rows1) {
							 			
	  					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
	  					 		}	
	                    		   
	                    	   }else{
	                    		   
	                    		   BCamount=0.0;
								
								 
	                    	   }
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							//total=total+BCamount;
								
							}else if(estimated.getChargeType().equalsIgnoreCase("Other Cost")){
		                    	   
								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.OTHER_COST_CALCULATION, new Object[] 
										{ objDisbursementInvoiceBean.getAccountHeadCode(),objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
								
								if(!sPortCode.equalsIgnoreCase(otherPort) && objDisbursementInvoiceBean.getPortSeq() != otherPortSeq) {
									
									for (Map row : rows1) {
							 			
							    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
							 		}
									 
									 otherPort = sPortCode;
									 otherPortSeq = objDisbursementInvoiceBean.getPortSeq();
									
								}else {
									
									BCamount=0.0;
									
								}
								
								estimated.setBcAmountCorrected(round(BCamount,2));
								
								//total=total+BCamount;
									
								}
						// Misc Cost ADDED BY GOKUL
						else if (estimated.getChargeType().equalsIgnoreCase("MISC COST")) {
							
							List<EstimatesDtlBean> miscCostListNew = new ArrayList<>();							
							miscCostListNew = estimatesDAOImpl.getMiscCost(objDisbursementInvoiceBean.getVoyageCode());

							for (EstimatesDtlBean row : miscCostListNew) {
								
								if (sPortCode.equalsIgnoreCase(row.getPort())) {
									
									
									BCamount = row.getMiscCost();
									
								}
								
							}
							
							estimated.setBcAmountCorrected(round(BCamount,2));

						} 
						
						//ADDED BY GOKUL FOR (PORT CHANGE CHARGE / ITT CHARGES / LASHING/UNLASHING / DARDANELLES);
						
						else if (estimated.getChargeType().equalsIgnoreCase("PORT CHANGE CHARGE")) {

							if (sPortCode.equalsIgnoreCase("THLCH")) {

								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_PORT_CHANGE_CHARGE_COST,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

								for (Map row : rows1) {

									BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
								}

							} else {

								BCamount = 0.0;

							}

							estimated.setBcAmountCorrected(round(BCamount, 2));

						}  
						
						// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
						
						else if (estimated.getChargeType().equalsIgnoreCase("STATE AGENT EMPTY MONITORING")) {

							if (sPortCode.trim().equalsIgnoreCase("ICT") || sPortCode.trim().equalsIgnoreCase("IQBGT") || sPortCode.trim().equalsIgnoreCase("UQR")) {

								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COST,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()), "IQD" });

								for (Map row : rows1) {

									BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
								}

							} else {

								BCamount = 0.0;

							}

							estimated.setBcAmountCorrected(round(BCamount, 2));

						}
						
						// END
						
						// ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

						else if (estimated.getChargeType().equalsIgnoreCase("T/S COST FOR PRIVATE VENDOR")) {

							int tsCostPrivateVendorCount = 0;
							// double tsCostPrivateVendorAmt= 0.0;
							int portSequence = Integer.parseInt(String.valueOf(objDisbursementInvoiceBean.getPortSeq()));

							if (sPortCode.trim().equalsIgnoreCase("KEMBA")) {

								tsCostPrivateVendorCount = jdbcTemplate.queryForObject(
										VoyageCostingQueryUtil.GET_TS_COST_FOR_PRIVATE_VENDOR_COUNT, Integer.class,
										objDisbursementInvoiceBean.getVoyageCode(), sPortCode,portSequence);

								if (tsCostPrivateVendorCount > 0) {

									BCamount = jdbcTemplate.queryForObject(
											VoyageCostingQueryUtil.GET_TOTAL_TS_COST_FOR_PRIVATE_VENDOR,
											new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, portSequence },
											Double.class);

								} else {
									BCamount = 0.0;
								}

							} else {

								BCamount = 0.0;

							}

							estimated.setBcAmountCorrected(round(BCamount, 2));

						}

						//END T/S COST FOR PRIVATE VENDOR
						
						else if (estimated.getChargeType().equalsIgnoreCase("ITT CHARGES")) {

					if (sPortCode.equalsIgnoreCase("JCT") || sPortCode.equalsIgnoreCase("SAGT") || sPortCode.equalsIgnoreCase("CICT") || sPortCode.equalsIgnoreCase("AEJE1")
							|| sPortCode.equalsIgnoreCase("AEJE2") || sPortCode.equalsIgnoreCase("AEJE3") || sPortCode.equalsIgnoreCase("AEJE4")) {

								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ITT_CHARGES_COST,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

								for (Map row : rows1) {

									BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
								}

							} else {

								BCamount = 0.0;

							}

							estimated.setBcAmountCorrected(round(BCamount, 2));

						} else if (estimated.getChargeType().equalsIgnoreCase("LASHING/UNLASHING")) {
							if (turkeyPortList.contains(sPortCode.trim())) {

								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_LASHING_UNLASHING_COST,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

								for (Map row : rows1) {

									BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
								}

							} else {

								BCamount = 0.0;

							}

							estimated.setBcAmountCorrected(round(BCamount, 2));

						} else if (estimated.getChargeType().equalsIgnoreCase("DARDANELLES")) {

							if (turkeyPortList.contains(sPortCode.trim())) {

								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_DARDANELLES_COST,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

								for (Map row : rows1) {

									BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
								}

							} else {

								BCamount = 0.0;

							}

							estimated.setBcAmountCorrected(round(BCamount, 2));

						}
					
					
				}
				
				
				// corrected estimate 
				
				if(sPortCode.equalsIgnoreCase("NSICT") || sPortCode.equalsIgnoreCase("NSIGT")
		             || sPortCode.equalsIgnoreCase("IJNPT")|| sPortCode.equalsIgnoreCase("BMCT")|| sPortCode.equalsIgnoreCase("GTI")){
					
					
					BCamount=12.00;
					total=total+BCamount;
					
				    }
				
					
				
				if(!sPortCode.contains("CNDCB") && !sPortCode.contains("CNXMN") &&
						!sPortCode.contains("CNTSN") && !sPortCode.contains("CNHUA") &&
						!sPortCode.contains("CNTAO") && !sPortCode.contains("CNSHA") &&
						!sPortCode.contains("CNSHK") && !sPortCode.contains("CNNGB") &&
						!sPortCode.contains("CNXGG") && !sPortCode.contains("KRINC") &&
						!sPortCode.contains("KRPUS") && !sPortCode.contains("CNNSA") &&
						!sPortCode.contains("KRKAN") && !sPortCode.contains("THLCH") &&
						!sPortCode.equalsIgnoreCase("JCT") && !sPortCode.equalsIgnoreCase("SAGT") && !sPortCode.equalsIgnoreCase("CICT") &&
						!turkeyPortList.contains(sPortCode.trim())){
					rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
					
					
					 for (Map row : rows1) {
				 			
			    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
			 		}
					
					//estimated.setBcAmountCorrected(round(BCamount,2));
					
					total=total+BCamount;
					
				}
					
				
            	   rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TALLY_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
					
					
					 for (Map row : rows1) {
				 			
			    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
			 		}
					
					
					//estimated.setBcAmountCorrected(round(BCamount,2));
					
					total=total+BCamount;
					
			// ADDED BY SUNDAR FOR TALLY EDI

			if (sPortCode.equalsIgnoreCase("CNNGB")) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.get_tally_edi,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			//ADDED BY GOKUL FOR (PORT CHANGE CHARGE / ITT CHARGES / LASHING/UNLASHING / DARDANELLES);
			
			if (sPortCode.equalsIgnoreCase("THLCH")) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_PORT_CHANGE_CHARGE_COST,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
			
			if (sPortCode.trim().equalsIgnoreCase("ICT") || sPortCode.trim().equalsIgnoreCase("IQBGT") || sPortCode.trim().equalsIgnoreCase("UQR")) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COST,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()), "IQD" });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			
			// ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

			int tsCostPrivateVendorCount = 0;
			// double tsCostPrivateVendorAmt= 0.0;
			int portSequence = Integer.parseInt(String.valueOf(objDisbursementInvoiceBean.getPortSeq()));

			if (sPortCode.trim().equalsIgnoreCase("KEMBA")) {

				tsCostPrivateVendorCount = jdbcTemplate.queryForObject(
						VoyageCostingQueryUtil.GET_TS_COST_FOR_PRIVATE_VENDOR_COUNT, Integer.class,
						objDisbursementInvoiceBean.getVoyageCode(), sPortCode,portSequence);

				if (tsCostPrivateVendorCount > 0) {

					BCamount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_TS_COST_FOR_PRIVATE_VENDOR,
							new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode,portSequence },
							Double.class);

				} else {
					BCamount = 0.0;
				}

			} else {

				BCamount = 0.0;

			}
			
			total = total + BCamount;

			// END T/S COST FOR PRIVATE VENDOR			
			
			// ADDED BY SUNDAR FOR FREIGHT TAX
			
			if (sPortCode.equalsIgnoreCase("THLCH")) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_FREIGHT_TAX_AMOUNT_DA, new Object[] { objDisbursementInvoiceBean.getVoyageCode().trim() });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("freightTaxAmt").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			if (sPortCode.equalsIgnoreCase("JCT") || sPortCode.equalsIgnoreCase("SAGT") || sPortCode.equalsIgnoreCase("CICT") || sPortCode.equalsIgnoreCase("AEJE1")
					|| sPortCode.equalsIgnoreCase("AEJE2") || sPortCode.equalsIgnoreCase("AEJE3") || sPortCode.equalsIgnoreCase("AEJE4")) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ITT_CHARGES_COST,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			if (turkeyPortList.contains(sPortCode.trim())) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_LASHING_UNLASHING_COST,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			if (turkeyPortList.contains(sPortCode.trim())) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_DARDANELLES_COST,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) });

				for (Map row : rows1) {

					BCamount = Double.parseDouble(row.get("bcAmountOpr").toString());
				}

			} else {

				BCamount = 0.0;

			}

			total = total + BCamount;
			
			
			//MISC COST ADDED BY GOKUL
			
			List<EstimatesDtlBean> miscCostListNew = new ArrayList<>();							
			miscCostListNew = estimatesDAOImpl.getMiscCost(objDisbursementInvoiceBean.getVoyageCode());

			for (EstimatesDtlBean row : miscCostListNew) {
				
				if (sPortCode.equalsIgnoreCase(row.getPort())) {
					
					if (!objDisbursementInvoiceBean.isCheckBasedOnPortSeq() || iPortSeq == row.getPolSeq()) { 
						BCamount = row.getMiscCost();
					}
					
				}
				
			}
			
			total = total + BCamount;
			
			//END
					
					
					  rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.AGENYC_CRC_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
						
						
						 for (Map row : rows1) {
					 			
				    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
				 		}	
					
					//estimated.setBcAmountCorrected(round(BCamount,2));
					
					total=total+BCamount;
              
            	   
            	   if(sPortCode.equalsIgnoreCase("KRPUS")){
					
            	       rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.LASHING_GALEX_CIX_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});
            	       
            	       
            	       for (Map row : rows1) {
				 			
				    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
				 		}	
            	   
            	   }else if(sPortCode.equalsIgnoreCase("PSA")){
            		   
            		   
            		   rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.LASHING_GALEX_CIX_LOAD, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,Integer.toString(objDisbursementInvoiceBean.getPortSeq())});
            		   
            		   for (Map row : rows1) {
				 			
				    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
				 		}	
            		   
            		   
            		   rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.LASHING_GALEX_CIX_DISCHARGE, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,Integer.toString(objDisbursementInvoiceBean.getPortSeq())});
            		   
            		   for (Map row : rows1) {
				 			
            			   BCamountunlash=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
				 		}	
            		   
            		   BCamount=BCamount+BCamountunlash;
            		   
            	   }else{
            		   
            		   BCamount=0.0;
					 
            	   }
				
				//estimated.setBcAmountCorrected(round(BCamount,2));
				
				total=total+BCamount;
					
			
				
				 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_OTHER, new Object[] {
						 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),
		    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getInvoiceNo()
		    	 });
		    	 
		    	 for (Map row : rows) {
		 			
		    		 CorrectedEstTotal=((BigDecimal) row.get("balance")).doubleValue();
		 		}
				
		    	 total=total-CorrectedEstTotal;
				
			    	 
			    	disbursementInvoiceResultBean.setlDisbursementInvoiceList(lDisbursementInvoiceList);
			    	disbursementInvoiceResultBean.setTotal(total);
				System.out.println("--------------total-------"+total);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementInvoiceResultBean;
	}
	
	@Override
	public DisbursementInvoiceResultBean getDisTHCCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		boolean isSuccess = false;
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		List<DisbursementInvoiceBean> correctedList = new ArrayList<>();
		DisbursementInvoiceResultBean  disbursementInvoiceResultBean=new DisbursementInvoiceResultBean();
		DisbursementAccountingResultBean resultBean = new DisbursementAccountingResultBean();
		List<PortTariffBean> approvelist = new ArrayList<>();	
		List<String> portchangechargeapplicableports = new ArrayList<>();
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rows1 = null;
		double total=0.0;
		double CorrectedEstTotal=0.0;
		double BCamount=0.0;
		double BCamountunlash=0.0;
		DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		
		
		String sPortCode = null;
		int iPortSeq = 0;
		if (objDisbursementInvoiceBean.getPort() != null && !objDisbursementInvoiceBean.getPort().trim().isEmpty()) {
			String portArr[] = objDisbursementInvoiceBean.getPort().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}

		
		try {
			
              portchangechargeapplicableports = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_PORT_CHANGE_CHARGE_APPLICABLE_PORTS, String.class);
			
			if(portchangechargeapplicableports.contains(sPortCode)) {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_OTHER_COST_TERMINAL,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
				
			} else {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_THC_COST,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
			}	

				for(DisbursementInvoiceBean  estimated :  lDisbursementInvoiceList){
					
						
						if(estimated.getChargeType().equalsIgnoreCase("THC LOAD")){
							
							rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
							
							
							 for (Map row : rows1) {
						 			
					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
					 		}
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
						}
						else if(estimated.getChargeType().equalsIgnoreCase("THC DISCHARGE")){
							
							rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
							
							
							 for (Map row : rows1) {
						 			
					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
					 		}
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							
						}else if(estimated.getChargeType().equalsIgnoreCase("Terminal Stevedore")){
							
							if(sPortCode.contains("CNDCB") || sPortCode.contains("CNXMN") ||
									sPortCode.contains("CNTSN") || sPortCode.contains("CNHUA") ||
									sPortCode.contains("CNTAO") || sPortCode.contains("CNSHA") ||
									sPortCode.contains("CNSHK") || sPortCode.contains("CNNGB") ||
									sPortCode.contains("CNXGG") || sPortCode.contains("KRINC") ||
									sPortCode.contains("KRPUS") || sPortCode.contains("CNNSA") ||
									sPortCode.contains("KRKAN")){
							
							rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
							
							
							 for (Map row : rows1) {
						 			
					    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
					 		}
							
							estimated.setBcAmountCorrected(round(BCamount,2));
							
							//total=total+BCamount;
							
							}
							
							else if(sPortCode.contains("ESBST")) {
								Integer totalteus = 0;
								double bcAmtEsbst = 0.0;
								totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() }, Integer.class);
								if (totalteus < 80) {
									List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
											new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });
									for (Map row : sailingDtRow) {
										disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
									}
									DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
									objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR", disbursementAccountingBean.getSailedDate());
									Double exRate = objCommonUtilityBean.getExchangeRate();
									bcAmtEsbst = 8045.36 / exRate; // (8045.36 - Tc Amount)
									BCamount = Double.parseDouble(dfNew.format(bcAmtEsbst));

									estimated.setBcAmountCorrected(round(BCamount, 2));

								} else {
									rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW,
											new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });

									for (Map row : rows1) {

										BCamount = ((BigDecimal) row.get("bcAmountOpr")).doubleValue();
									}

									estimated.setBcAmountCorrected(round(BCamount, 2));

								}
							}
							
							else if(sPortCode.contains("ESBCN")) {
								Integer totalteus = 0;
								double bcAmtEsbcn = 0.0;
								totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() }, Integer.class);
								if (totalteus < 50) {
									List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
											new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });
									for (Map row : sailingDtRow) {
										disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
									}
									DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
									objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR", disbursementAccountingBean.getSailedDate());
									Double exRate = objCommonUtilityBean.getExchangeRate();
									bcAmtEsbcn = 4719.50 / exRate; // (4719.50 - Tc Amount)
									BCamount = Double.parseDouble(dfNew.format(bcAmtEsbcn));

									estimated.setBcAmountCorrected(round(BCamount, 2));

								} else {
									rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW,
											new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });

									for (Map row : rows1) {

										BCamount = ((BigDecimal) row.get("bcAmountOpr")).doubleValue();
									}

									estimated.setBcAmountCorrected(round(BCamount, 2));

								}
							}
							
						}
                       
					
					
				}
				
				
			
				
					
				  /*rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_LOAD, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
				
				
				  for (Map row : rows1) {
			 			
		    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
		 	 	}
					
					
					
					total=total+BCamount;
					
				
					rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_THC_AT_UQR_COST_PSA_SPLIT_DIS, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
					
					
					 for (Map row : rows1) {
				 			
			    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
			 		}*/
					 
					 
						total=total+BCamount;
					
						if(sPortCode.contains("CNDCB") || sPortCode.contains("CNXMN") ||
								sPortCode.contains("CNTSN") || sPortCode.contains("CNHUA") ||
								sPortCode.contains("CNTAO") || sPortCode.contains("CNSHA") ||
								sPortCode.contains("CNSHK") || sPortCode.contains("CNNGB") ||
								sPortCode.contains("CNXGG") || sPortCode.contains("KRINC") ||
								sPortCode.contains("KRPUS")  || sPortCode.contains("CNNSA") ||
								sPortCode.contains("KRKAN") || sPortCode.contains("THLCH")){
							
					 rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[] { objDisbursementInvoiceBean.getVoyageCode(),sPortCode,objDisbursementInvoiceBean.getPortSeq()});	
						
						
					 for (Map row : rows1) {
				 			
			    		 BCamount=((BigDecimal) row.get("bcAmountOpr")).doubleValue();
			 		}
					
					//estimated.setBcAmountCorrected(round(BCamount,2));
					
					total=total+BCamount;
					
						}
						
						else if(sPortCode.contains("ESBST")) {
							Integer totalteus = 0;
							double bcAmtEsbst = 0.0;
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
									new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) }, Integer.class);
							if (totalteus < 80) {
								List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });
								for (Map row : sailingDtRow) {
									disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
								}
								DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
								objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR", disbursementAccountingBean.getSailedDate());
								Double exRate = objCommonUtilityBean.getExchangeRate();
								bcAmtEsbst = 8045.36 / exRate; // (8045.36 - Tc Amount)
								BCamount = Double.parseDouble(dfNew.format(bcAmtEsbst));

								total=total+BCamount;

							} else {
								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });

								for (Map row : rows1) {

									BCamount = ((BigDecimal) row.get("bcAmountOpr")).doubleValue();
								}

								total=total+BCamount;

							}
						}
						
						else if(sPortCode.contains("ESBCN")) {
							Integer totalteus = 0;
							double bcAmtEsbcn = 0.0;
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
									new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, String.valueOf(objDisbursementInvoiceBean.getPortSeq()) }, Integer.class);
							if (totalteus < 50) {
								List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });
								for (Map row : sailingDtRow) {
									disbursementAccountingBean.setSailedDate(String.valueOf(row.get("SAILING_DT")));
								}
								DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
								objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR", disbursementAccountingBean.getSailedDate());
								Double exRate = objCommonUtilityBean.getExchangeRate();
								bcAmtEsbcn = 4719.50 / exRate; // (4719.50 - Tc Amount)
								BCamount = Double.parseDouble(dfNew.format(bcAmtEsbcn));

								total=total+BCamount;

							} else {
								rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.TERMINAL_STEVEDORE_NEW,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });

								for (Map row : rows1) {

									BCamount = ((BigDecimal) row.get("bcAmountOpr")).doubleValue();
								}

								total=total+BCamount;

							}
						}
						
						// ADDED BY MOHAMED FOR PORT INCCU (Stevedore - INCCU)
						
						else if (sPortCode.equalsIgnoreCase("INCCU")) {
							double bcAmtInccu = 0.0;
							double termAmt = 0.0;
							SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
							String sailingDate = "";
							List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
									new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });
							for (Map row : sailingDtRow) {
								sailingDate = String.valueOf(row.get("SAILING_DT"));
							}
							if (sailingDate.equalsIgnoreCase("")) {
								List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ETA_DATE,
										new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });
								for (Map row : etaDtRow) {
									sailingDate = String.valueOf(row.get("ETA_DT"));
								}
							}
							if (!sailingDate.equalsIgnoreCase("")) {
								Date dateSailed = sdf.parse(sailingDate);
								Date dateForTerminalActive = sdf.parse("01/03/2023");
								if (dateSailed.after(dateForTerminalActive) || dateSailed.equals(dateForTerminalActive)) {
									String vesselOptr = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE, new Object[] { objDisbursementInvoiceBean.getVoyageCode().trim() },
											String.class);
									if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
										DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
										objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("INR", sailingDate);
										Double exRate = objCommonUtilityBean.getExchangeRate();
										bcAmtInccu = 9440.00 / exRate; // (9440.00 - Tc Amount)
										termAmt = Double.parseDouble(dfNew.format(bcAmtInccu));
										total = termAmt;
									}
								}

							}
						}
						
						// END
						
						
			// ADDED BY SUNDAR FOR SOBBO PORT (LANCER CONTAINERS COUNT NOT INCLUDED - RUBY-0055,RANA-SOBBO) && (THC - PSA)

			if (sPortCode.contains("SOBBO") || sPortCode.contains("PSA")) {

				rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.THC_EXPENSES_NEW,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode(), sPortCode, objDisbursementInvoiceBean.getPortSeq() });

				for (Map row : rows1) {

					BCamount = ((BigDecimal) row.get("bcAmountOpr")).doubleValue();
				}

				// estimated.setBcAmountCorrected(round(BCamount,2));

				total = total + BCamount;

			}
						
						// END
					
					
				
				 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_THC, new Object[] {
						 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),
		    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getInvoiceNo()
		    	 });
		    	 
		    	 for (Map row : rows) {
		 			
		    		 CorrectedEstTotal=((BigDecimal) row.get("balance")).doubleValue();
		 		}
				
		    	 total=total-CorrectedEstTotal;
				
			    	 
			    	disbursementInvoiceResultBean.setlDisbursementInvoiceList(lDisbursementInvoiceList);
			    	disbursementInvoiceResultBean.setTotal(total);
				System.out.println("--------------total-------"+total);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementInvoiceResultBean;
	}
	
	// TS THC JEDDAH
	
	@Override
	public DisbursementInvoiceResultBean getDisTSTHCCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		List<DisbursementInvoiceBean> lDisbursementInvoiceListCorrected = new ArrayList<>();
		DisbursementInvoiceResultBean  disbursementInvoiceResultBean=new DisbursementInvoiceResultBean();
		List<Map<String, Object>> rows = null;
		double total=0.0;
		double CorrectedEstTotal=0.0;
		
		String sPortCode = null;
		int iPortSeq = 0;
		if (objDisbursementInvoiceBean.getPort() != null && !objDisbursementInvoiceBean.getPort().trim().isEmpty()) {
			String portArr[] = objDisbursementInvoiceBean.getPort().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}
		
		try {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_TSTHC_COST,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
				
				lDisbursementInvoiceListCorrected = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_TSTHC_COST_CORRECTED,new Object[] {objDisbursementInvoiceBean.getVoyageCode(),objDisbursementInvoiceBean.getPortSeq()},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
							
		
				
				List<String> portchargeCorrected = new ArrayList<>();
				List<String> portchargeApproved =new ArrayList<>();
				
				for(DisbursementInvoiceBean  corrected1 :  lDisbursementInvoiceListCorrected){
					
					portchargeCorrected.add(corrected1.getChargeType());
					
				}
				
				for(DisbursementInvoiceBean  estimated1 :  lDisbursementInvoiceList){
					
					portchargeApproved.add(estimated1.getChargeType());
					
				}
				
				portchargeCorrected.removeAll(portchargeApproved);
				
				for(DisbursementInvoiceBean  estimated :  lDisbursementInvoiceList){
					
					for(DisbursementInvoiceBean  corrected :  lDisbursementInvoiceListCorrected){
						
						if(estimated.getChargeType().equalsIgnoreCase(corrected.getChargeType())){
							
							System.out.println("estimate"+estimated.getChargeType()+"corrected"+corrected.getChargeType());
							
							System.out.println("estimate"+corrected.getBcAmount());
							estimated.setBcAmountCorrected(round(corrected.getBcAmount(),2));
							
							total=total+corrected.getBcAmount();
							
						}
						
					}
					
				}
				
			// new element after approval	
          if(portchargeCorrected.size()>0 && lDisbursementInvoiceList.size()>0){
        	  
        	  for(String  newElement :  portchargeCorrected){
        		  
        		  if(newElement!=null){
        	  
        	  for(DisbursementInvoiceBean  corrected :  lDisbursementInvoiceListCorrected){
					
					if(newElement.equalsIgnoreCase(corrected.getChargeType())){
						DisbursementInvoiceBean  temp=new DisbursementInvoiceBean();
						
						temp.setChargeType(corrected.getChargeType());
						temp.setBcAmountCorrected(round(corrected.getBcAmount(),2));
						temp.setNewElement("YES");
						temp.setVoyage(corrected.getVoyage());
						temp.setPortSequence(corrected.getPortSequence());
						temp.setPort(corrected.getPort());
						temp.setExchangeRate(0);
						temp.setSlno(0);
						temp.setTax(0.0);
						lDisbursementInvoiceList.add(temp);
						
					}
					
				}
        	  }
        	  
          }
        	  
        	  
          }
				
				
			    	for(DisbursementInvoiceBean  corrected :  lDisbursementInvoiceListCorrected){
		
						total=total+corrected.getBcAmount();
					}
			    	

			    	 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_TSTHC, new Object[] {
			    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),
			    			 objDisbursementInvoiceBean.getVoyageCode()	,objDisbursementInvoiceBean.getPortSeq(),objDisbursementInvoiceBean.getInvoiceNo()
			    	 });
			    	 
			    	 for (Map row : rows) {
			 			
			    		 CorrectedEstTotal=((BigDecimal) row.get("balance")).doubleValue();
			 		}
					
			    	 total=total-CorrectedEstTotal;
			    	 
			    	disbursementInvoiceResultBean.setlDisbursementInvoiceList(lDisbursementInvoiceList);
			    	disbursementInvoiceResultBean.setTotal(total);
				System.out.println("--------------total-------"+total);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return disbursementInvoiceResultBean;
	}
	
	// END TS THC JEDDAH
	
	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}
	
	
	@Override
	public List<DisbursementInvoiceBean> getDisPortCostSplitforExport(String voyage,String portseq) {
	
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
			
		try {
				
				lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_PORT_COST_AMOUNT_EXPORT,new Object[] {voyage,portseq},
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
				
				
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lDisbursementInvoiceList;
	}

	public boolean AllocateInvoiceDetailGLDRAFT(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		try {
			int iCounter=1;
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				
				String sPortCode = null;
				int iPortSeq = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// save inv detail
				System.out.println("Going to create PDA Voyage: "+objDisbursementInvoiceBean.getVoyageCode());
				System.out.println("Insert PDA Detail  Voyage: "+objDisbursementInvoiceDtlBean.getVoyageCode());


				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL_DRAFT,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4),
								"DISBURSEMET ALLOCATION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount() });
				iCounter++;
				
				if(objDisbursementInvoiceDtlBean.getPortChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {


					if(obj.isSelect()){

					obj.setDraft("D");
					
					System.out.println("--------------new element-------"+obj.getNewElement()+"charge"+obj.getChargeType());
					if(!obj.getNewElement().equalsIgnoreCase("YES") ){
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_PORT_CHARGE_TYPE1,
								new Object[] {obj.getDraft(),objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
						
					
					}else{
						
					
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_PORT_CHARGE_TYPE,
								new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getExchangeRate(),obj.getDraft()});
								
						}
						
					}else{
						System.out.println("--------------new element-------"+obj.getNewElement()+"charge"+obj.getChargeType());
						if(!obj.getNewElement().equalsIgnoreCase("YES")  ){
							
							
	                    if (obj.getPiaNo()==null ||obj.getPiaNo().equalsIgnoreCase("") || obj.getPiaNo().equalsIgnoreCase(objDisbursementInvoiceBean.getPuchaseInvoiceNo()) ){
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_PORT_CHARGE_TYPE1,
										new Object[] {null,null,obj.getSlno()});
								
								
							}
							
							
							
						
						}else{
							

							jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_PORT_CHARGE_TYPE,
									new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,null,obj.getExchangeRate(),null});
							
							
						}
						
						
					}

					}

					}
				
				else if(objDisbursementInvoiceDtlBean.getTsthcChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getTsthcChargeList()) {

					if(obj.isSelect()){

					obj.setDraft("D");
					
					if(!obj.getNewElement().equalsIgnoreCase("YES") ){
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TSTHC_CHARGE_TYPE1,
								new Object[] {
										obj.getDraft(),objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getVoyage(),obj.getPortSequence(),obj.getChargeType()});
						
					
					}else{
						
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_TSTHC_CHARGE_TYPE,
								new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getExchangeRate(),obj.getDraft()});
								
						}
						
					}else{
						if(!obj.getNewElement().equalsIgnoreCase("YES")  ){
							
	                    if (obj.getPiaNo()==null ||obj.getPiaNo().equalsIgnoreCase("") || obj.getPiaNo().equalsIgnoreCase(objDisbursementInvoiceBean.getPuchaseInvoiceNo()) ){
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TSTHC_CHARGE_TYPE1,
										new Object[] {null,null,obj.getVoyage(),obj.getPortSequence(),obj.getChargeType()});
								
							}
						
						}else{

							jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_TSTHC_CHARGE_TYPE,
									new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,null,obj.getExchangeRate(),null});
							
							
						}
						
					}

					}

					}
				
				else if(objDisbursementInvoiceDtlBean.getAgencyChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getAgencyChargeList()) {


					if(obj.isSelect()){

					obj.setDraft("D");

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_AGENCY_CHARGE_TYPE1,
					new Object[] {obj.getDraft(),objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});

					}else{
						
						if (obj.getPiaNo()==null ||obj.getPiaNo().equalsIgnoreCase("") || obj.getPiaNo().equalsIgnoreCase(objDisbursementInvoiceBean.getPuchaseInvoiceNo()) ){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_AGENCY_CHARGE_TYPE1,
									new Object[] {null,null,obj.getSlno()});
							
							
						}
						
						
					}

					}

					}
				
				
				else if(objDisbursementInvoiceDtlBean.getOtherChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {


					if(obj.isSelect()){

					obj.setDraft("D");

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_OTHER_CHARGE_TYPE1,
					new Object[] {obj.getDraft(),objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});

					}else{
						
						if (obj.getPiaNo()==null ||obj.getPiaNo().equalsIgnoreCase("") || obj.getPiaNo().equalsIgnoreCase(objDisbursementInvoiceBean.getPuchaseInvoiceNo()) ){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_OTHER_CHARGE_TYPE1,
									new Object[] {null,null,obj.getSlno()});
							
							
						}
						
						
					}

					}

					}
				
				else if(objDisbursementInvoiceDtlBean.getThcChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getThcChargeList()) {


					if(obj.isSelect()){

					obj.setDraft("D");

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_THC_CHARGE_TYPE1,
					new Object[] {obj.getDraft(),objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});

					}else{
						
						if (obj.getPiaNo()==null ||obj.getPiaNo().equalsIgnoreCase("") || obj.getPiaNo().equalsIgnoreCase(objDisbursementInvoiceBean.getPuchaseInvoiceNo()) ){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_THC_CHARGE_TYPE1,
									new Object[] {null,null,obj.getSlno()});
							
							
						}
						
						
					}

					}

					}
				
				
				
				
				
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return true;
	}
	
	public boolean AllocateInvoiceDetailGL(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		/*try {*/
			int iCounter=1;
			//harsha1
			boolean check=false, tradeFlag = false;
			String journalNumber="";
			String sRefNo="";
			
			String DrAcctHead="";
			String CrAcctHead="";
			String DrSubHead="";
			String CrSubHead="";
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
			
			
			int iJvDtlCount=1;
			
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				
				String sPortCode = null;
				int iPortSeq = 0, provisionCount = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// ADDED BY SUNDAR FOR PROVISION FLAG CHECKS (Debit balance in analytical report)
				
				int jvprCountCheck = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_JVPR_COUNT_CHECK,
						new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode().trim(), objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(), String.valueOf(iPortSeq).trim() }, Integer.class);
				
				int provisionCountCheck = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PIA_COUNT_CHECK,
						new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode().trim(), objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(), String.valueOf(iPortSeq).trim() }, Integer.class);
				
				if(jvprCountCheck > 0 && provisionCountCheck > 0) {
					
					boolean provisionFlagCheck = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PROVISION_STATUS,
						new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode().trim(),
								objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode.trim(),
								String.valueOf(iPortSeq).trim() },
						Boolean.class);
					
					if(provisionFlagCheck) {
						provisionCount = 1;
					}
					
				}
				
				// END
				
				// ADDED BY SUNDAR (Debit balance-Rana-0022_2-SASCT)
				
				if (provisionCount == 0
						&& objDisbursementInvoiceDtlBean.getVoyageCode().trim().equalsIgnoreCase("RANA-0022")
						&& iPortSeq == 2) {
					if (objDisbursementInvoiceDtlBean.getAccountHeadCode().trim().equalsIgnoreCase("20050005")
							&& objDisbursementInvoiceDtlBean.getPortChargeList() != null) {
						for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
							if (obj.isSelect()) {
								int countCheck = jdbcTemplate
										.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_CHARGE_COUNT_CHECK,
												new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
														sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
												Integer.class);
								if (countCheck > 0) {
									double bcAmount = jdbcTemplate
											.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_CHARGE,
													new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
															sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
													Double.class);
									if ((bcAmount == objDisbursementInvoiceDtlBean.getEstAmount())
											&& objDisbursementInvoiceDtlBean.getSysBcAmount() != 0) {
										provisionCount = 1;
									}
								}
							}
						}
					}
	
					if (objDisbursementInvoiceDtlBean.getAccountHeadCode().trim().equalsIgnoreCase("20050001")
							&& objDisbursementInvoiceDtlBean.getAgencyChargeList() != null) {
						for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getAgencyChargeList()) {
							if (obj.isSelect()) {
								int countCheck = jdbcTemplate
										.queryForObject(DisbursementInvoiceQueryUtil.GET_AGENCY_CHARGE_COUNT_CHECK,
												new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
														sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
												Integer.class);
								if (countCheck > 0) {
									double bcAmount = jdbcTemplate
											.queryForObject(DisbursementInvoiceQueryUtil.GET_AGENCY_CHARGE,
													new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
															sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
													Double.class);
									if ((bcAmount == objDisbursementInvoiceDtlBean.getEstAmount())
											&& objDisbursementInvoiceDtlBean.getSysBcAmount() != 0) {
										provisionCount = 1;
									}
								}
							}
						}
					}
	
				}
				
				// END
				
				// save inv detail
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4),
								"DISBURSEMET ALLOCATION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount()});
				iCounter++;
				
				if(objDisbursementInvoiceBean.getQuotNo() != null && objDisbursementInvoiceBean.getQuotNo() != "") {
					if(objDisbursementInvoiceBean.getQuotNo().startsWith("DF")) {
					String exno = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getJV,new Object[] {objDisbursementInvoiceBean.getQuotNo(),objDisbursementInvoiceBean.getSupplier(),objDisbursementInvoiceDtlBean.getVoyageCode()},String.class);
					FileCopyThread(exno,objDisbursementInvoiceBean.getPuchaseInvoiceNo());
					}
				}
				
				
				if(objDisbursementInvoiceDtlBean.getAccountHeadCode().matches("20050005|20050026|20050001|20050002|20050003|20050004|20050021|20050017")){
					
					if("50080001".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode()) || "20050005".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ // port dues
						DrAcctHead="50080001";
						DrSubHead= "5008";
						CrAcctHead="20050005";
						CrSubHead= "2005";
					}else if("50010002".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode()) || "20050001".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //agf
						DrAcctHead="50010002";
						DrSubHead= "5001";
						CrAcctHead="20050001";
						CrSubHead= "2005";
					}else if("50130008".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode()) || "20050004".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ // thc 
						if(sPortCode.equalsIgnoreCase("PSA")){
							DrAcctHead="50130006";
							DrSubHead= "5013";
						
						}else if((sPortCode.equalsIgnoreCase("CNDCB")) || (sPortCode.equalsIgnoreCase("CNXMN")) || (sPortCode.equalsIgnoreCase("CNTSN")) ||
								 (sPortCode.equalsIgnoreCase("CNHUA")) || (sPortCode.equalsIgnoreCase("CNTAO")) || (sPortCode.equalsIgnoreCase("CNSHA")) ||
								 (sPortCode.equalsIgnoreCase("CNSHK")) || (sPortCode.equalsIgnoreCase("CNNGB")) || (sPortCode.equalsIgnoreCase("CNXGG")) ||
								 (sPortCode.equalsIgnoreCase("KRINC")) || (sPortCode.equalsIgnoreCase("KRPUS")) || (sPortCode.equalsIgnoreCase("KRKAN")) ||
								 (sPortCode.equalsIgnoreCase("CNNSA"))){
							
							DrAcctHead="50130013";
							DrSubHead= "5013";
							
						}else{
							DrAcctHead="50130008";
							DrSubHead= "5013";
						}
						CrAcctHead="20050004";
						CrSubHead= "2005";
					}else if("20050019".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //insurance
						DrAcctHead="20050019";
						DrSubHead= "2005";
						CrAcctHead="20050004";
						CrSubHead= "2005";
					}else if("20050021".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode()) || "50110004".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //vessel insurance
						DrAcctHead="50110004";
						DrSubHead= "5011";
						CrAcctHead="20050021";
						CrSubHead= "2005";
					}else if("20050003".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode()) || "50000003".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //vessel insurance
						DrAcctHead="50000003";
						DrSubHead= "5000";
						CrAcctHead="20050003";
						CrSubHead= "2005";
					}else if("20050017".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //TS THC
						DrAcctHead="50130007";
						DrSubHead= "5013";
						CrAcctHead="20050017";
						CrSubHead= "2005";
					}else if("20050026".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //TS THC
						DrAcctHead="50130013";
						DrSubHead= "5013";
						CrAcctHead="20050026";
						CrSubHead= "2005";
					}
					else if("20050002".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ //TS THC
						DrAcctHead="50080002";
						DrSubHead= "5008";
						CrAcctHead="20050002";
						CrSubHead= "2005";
					}else{
						DrAcctHead="50080001";
						DrSubHead= "5008";
						CrAcctHead="20050005";
						CrSubHead= "2005";
					}
					
					if(objDisbursementInvoiceDtlBean.getEstAmount() == 0 && provisionCount > 0){
					/*if(objDisbursementInvoiceDtlBean.getSysBcAmount() == 0){*/
						
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
							new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									DrAcctHead,
									objDisbursementInvoiceDtlBean.getCurrency(),
									objDisbursementInvoiceDtlBean.getExchangeRate(),
									objDisbursementInvoiceDtlBean.getTcAmount(),
									objDisbursementInvoiceDtlBean.getBcAmount(),
									objDisbursementInvoiceDtlBean.getVoyageCode(),
									sPortCode,iPortSeq,
									objDisbursementInvoiceDtlBean.getEstAmount(),
									iCounter,
									objDisbursementInvoiceDtlBean.getCompanyCode(),
									objDisbursementInvoiceDtlBean.getStatus(),DrSubHead,
									"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
					iCounter++;
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
							new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
							CrAcctHead,
									objDisbursementInvoiceDtlBean.getCurrency(),
									objDisbursementInvoiceDtlBean.getExchangeRate(),
									-objDisbursementInvoiceDtlBean.getTcAmount(),
									-objDisbursementInvoiceDtlBean.getBcAmount(),
									objDisbursementInvoiceDtlBean.getVoyageCode(),
									sPortCode,iPortSeq,
									objDisbursementInvoiceDtlBean.getEstAmount(),
									iCounter,
									objDisbursementInvoiceDtlBean.getCompanyCode(),
									objDisbursementInvoiceDtlBean.getStatus(),CrSubHead,
									"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
					iCounter++;
				} else if(objDisbursementInvoiceDtlBean.getEstAmount() == 0) {
					
					String drAcct = "", creditAcct = "";
					creditAcct = objDisbursementInvoiceDtlBean.getAccountHeadCode();

					if (creditAcct.equalsIgnoreCase("20050017")) {
						String portIsoCode = "";

						if (CommonUtil.returnEmptyForNull(sPortCode).isEmpty()
								&& CommonUtil.returnEmptyForNull(objDisbursementInvoiceDtlBean.getRemarks())
										.contains("System Invoice Approval")) {
							sPortCode = "AEJE1";
						}
						try {
							portIsoCode = jdbcTemplate.queryForObject(
									"select port_iso_code from port_master where port_code='" + sPortCode + "'",
									String.class);
						} catch (Exception e) {
							e.printStackTrace();
						}
						if (portIsoCode.equals("LKCMB"))
							portIsoCode = "CMB";
						if (portIsoCode != null && !portIsoCode.equalsIgnoreCase("")) {
							drAcct = jdbcTemplate.queryForObject(
									"select coalesce((select acct_head_code from account_head_master where acct_head_name like '%T/S THC EXPENSES%"
											+ portIsoCode + "'),'50130007')",
									String.class);
						} else {
							drAcct = "50130007";
						}
					} else {
						List<Map<String, Object>> RowData = jdbcTemplate.queryForList(
								DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq,
										creditAcct });
						for (Map<String, Object> row : RowData) {
							drAcct = (String) row.get("acct_head_code");
						}

						if (drAcct == null || drAcct.equalsIgnoreCase("")) {
							List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(
									DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT2, new Object[] { creditAcct });
							for (Map<String, Object> row : RowData2) {
								drAcct = (String) row.get("acct_head_code");
							}
						}
						if (drAcct == null || drAcct.equalsIgnoreCase("")) {
							drAcct = objDisbursementInvoiceDtlBean.getAccountHeadCode();
						}
					}

					if (objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount()) {
						double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()
								- objDisbursementInvoiceDtlBean.getEstAmount();

						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), drAcct, "USD", 1.0,
										dAmount, dAmount, objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), drAcct.substring(0, 4),
										"SHORT PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(), 0, 0 });
						iCounter++;

						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), creditAcct, "USD", 1.0,
										-dAmount, -dAmount, objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), creditAcct.substring(0, 4),
										"SHORT PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(), 0, 0 });
						iCounter++;

					} else if (objDisbursementInvoiceDtlBean.getEstAmount() > objDisbursementInvoiceDtlBean
							.getBcAmount()) {
						double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()
								- objDisbursementInvoiceDtlBean.getBcAmount();

						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), creditAcct, "USD", 1.0,
										dAmount, dAmount, objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), creditAcct.substring(0, 4),
										"EXCESS PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(), 0, 0 });
						iCounter++;

						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo(), drAcct, "USD", 1.0,
										-dAmount, -dAmount, objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										iPortSeq, 0, iCounter, objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(), drAcct.substring(0, 4),
										"EXCESS PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),
										objDisbursementInvoiceDtlBean.getSubAccountCode(), 0, 0 });
						iCounter++;

					}
					
				}
				 }
				
				objDisbursementInvoiceDtlBean.setAction("Approved - Voyage Provi Alloc");
				
				if(objDisbursementInvoiceBean.getUserId() == null || "".equalsIgnoreCase(objDisbursementInvoiceBean.getUserId())){
					UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceDtlBean,objDisbursementInvoiceBean.getPuchaseInvoiceNo(), objDisbursementInvoiceBean.getCreatedBy());
					auditLogDao.auditLogForInsert(objDisbursementInvoiceDtlBean, userLog, null);
				}
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
						new Object[] {sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getVoyageCode()
								});
				
				
			
				// create JV 
				/*if(objDisbursementInvoiceDtlBean.getEstAmount() == 0){
				try {
					int count =0;
					
					if(check == false){
					 journalNumber = generateJournalNumber(objDisbursementInvoiceBean.getCompany());
						
					sRefNo = getRefernceNo(objDisbursementInvoiceBean.getCompany(), journalNumber);
					check=true;
					
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = sdf.format(new Date());
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, sCurrentdate,
						"DISBURSEMENT ALLOCATION ", userDetails.getUserId(), objDisbursementInvoiceBean.getCompany(), sRefNo });
					}
					
					count++;
					 jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
										objDisbursementInvoiceDtlBean.getBcAmount(), 0, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), objDisbursementInvoiceDtlBean.getBcAmount(), 0, count, null, null, sPortCode, null, null,
										null, null, null,objDisbursementInvoiceDtlBean.getCompanyCode(), null, null, null, iPortSeq, sRefNo });
					 count++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										0,objDisbursementInvoiceDtlBean.getBcAmount(), "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,objDisbursementInvoiceDtlBean.getBcAmount(),  count, null, null, sPortCode, null, null,
										null, null, null, objDisbursementInvoiceDtlBean.getCompanyCode(), null, null, null, iPortSeq,  sRefNo });
						 
				} catch (CustomException e) {
					e.printStackTrace();
				}
			}*/
				
				if(objDisbursementInvoiceDtlBean.getEstAmount()>0){
				/*if(objDisbursementInvoiceDtlBean.getSysBcAmount()>0){*/
				String drAcct="",creditAcct="";
				creditAcct=objDisbursementInvoiceDtlBean.getAccountHeadCode();
				
				if(creditAcct.equalsIgnoreCase("20050017")){
					String portIsoCode ="";
					
					if(CommonUtil.returnEmptyForNull(sPortCode).isEmpty() && CommonUtil.returnEmptyForNull(objDisbursementInvoiceDtlBean.getRemarks()).contains("System Invoice Approval")){
						sPortCode="AEJE1";
					}
					try{
						  portIsoCode = jdbcTemplate.queryForObject("select port_iso_code from port_master where port_code='"+sPortCode+"'",String.class);
						}catch(Exception e){
							e.printStackTrace();
						}
					if(portIsoCode.equals("LKCMB"))
						portIsoCode = "CMB";
					if(portIsoCode != null && !portIsoCode.equalsIgnoreCase("")){
					drAcct = jdbcTemplate.queryForObject("select coalesce((select acct_head_code from account_head_master where acct_head_name like '%T/S THC EXPENSES%"+portIsoCode+"'),'50130007')", String.class);
					}else{
						drAcct = "50130007";
					}
					} else {
					List<Map<String, Object>> RowData = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(),
							sPortCode,iPortSeq,creditAcct });
					for (Map<String, Object> row : RowData) {
						drAcct = (String) row.get("acct_head_code");
					}
					
					if(drAcct == null || drAcct.equalsIgnoreCase("")){
						List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT2, new Object[] { creditAcct });
						for (Map<String, Object> row : RowData2) {
							drAcct = (String) row.get("acct_head_code");
						}
					}
					if(drAcct == null || drAcct.equalsIgnoreCase("")){
						drAcct = objDisbursementInvoiceDtlBean.getAccountHeadCode();
					}
					
					// Double Entry _ Agency Fee
					
					if (creditAcct.equalsIgnoreCase("20050001") && !drAcct.equalsIgnoreCase("50010002")) {
						drAcct = "50010002";
					}
					if (creditAcct.equalsIgnoreCase("20050005") && !drAcct.equalsIgnoreCase("50080001")) {
						drAcct = "50080001";
					}
				}
				
				
				// 
				/*List<Map<String, Object>> RowData = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_VOYAGE_OPR, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode() });
				String voyageOpr="";
				
				for (Map<String, Object> row : RowData) {
					voyageOpr = (String) row.get("third_party");
				}
				
				if(voyageOpr!=null && !voyageOpr.isEmpty() && voyageOpr.trim().equalsIgnoreCase("T")){
					drAcct=objDisbursementInvoiceDtlBean.getAccountHeadCode();
				}else{
					drAcct=AccountsConstants.PORT_DUES;
				}*/
				
				if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && objDisbursementInvoiceDtlBean.getBalanceAmount()>0){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount>objDisbursementInvoiceDtlBean.getBalanceAmount()){
						dAmount=dAmount-objDisbursementInvoiceDtlBean.getBalanceAmount();
						if(dAmount>0){/*
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
											creditAcct,"USD",1.0,dAmount,dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
											"EXCESS PROVISION"});
							iCounter++;
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,-dAmount,-dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"EXCESS PROVISION"});
							iCounter++;
						
							*/}
					}
					
					 dAmount = objDisbursementInvoiceDtlBean.getSysBcAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount>0){/*
						 //dAmount = objDisbursementInvoiceDtlBean.getBalanceAmount()-(objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount());
						///////////////////dAmount=objDisbursementInvoiceDtlBean.getBalanceAmount()+dAmount;
						 
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,dAmount,dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"SHORT PROVISION"});
							iCounter++;
							
							 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
										new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
												creditAcct,"USD",1.0,-dAmount,-dAmount,
												objDisbursementInvoiceDtlBean.getVoyageCode(),
												sPortCode,iPortSeq,
												0,
												iCounter,
												objDisbursementInvoiceDtlBean.getCompanyCode(),
												objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
												"SHORT PROVISION"});
								iCounter++;
					*/}
					System.out.println("P: "+dAmount);
					
				}
int accPurSlot=jdbcTemplate.queryForObject("select count(*) from voyage  where (sector_id='IWCS'  or  sector_id='CCG SERVICE') and voyage_id=?  and '20050003'=?", new Object[]{ objDisbursementInvoiceDtlBean.getVoyageCode(),objDisbursementInvoiceDtlBean.getAccountHeadCode()  }, Integer.class);
				
				if(accPurSlot == 0){
				//Kathir Added 	20050003
				if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && (objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount())){
				/*if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && (objDisbursementInvoiceDtlBean.getSysBcAmount() < objDisbursementInvoiceDtlBean.getBcAmount())){*/
					double dAmount1 = objDisbursementInvoiceDtlBean.getSysBcAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount1>0){
						 //dAmount = objDisbursementInvoiceDtlBean.getBalanceAmount()-(objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount());
						///////////////////dAmount=objDisbursementInvoiceDtlBean.getBalanceAmount()+dAmount;
						 
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,dAmount1,dAmount1,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"SHORT PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
							iCounter++;
							
							 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
										new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
												creditAcct,"USD",1.0,-dAmount1,-dAmount1,
												objDisbursementInvoiceDtlBean.getVoyageCode(),
												sPortCode,iPortSeq,
												0,
												iCounter,
												objDisbursementInvoiceDtlBean.getCompanyCode(),
												objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
												"SHORT PROVISION" , objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
								iCounter++;
					}
					
				}
				}
				
				if("A".equals(objDisbursementInvoiceDtlBean.getStatus())){
				
				if(objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getEstAmount();
				/*if(objDisbursementInvoiceDtlBean.getSysBcAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getSysBcAmount();*/
					
					 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
							 drAcct,"USD",1.0,dAmount,dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
										"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
						
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
											creditAcct,"USD",1.0,-dAmount,-dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
											"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
							iCounter++;
					
				}else if(objDisbursementInvoiceDtlBean.getEstAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
				/*}else if(objDisbursementInvoiceDtlBean.getSysBcAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getSysBcAmount()-objDisbursementInvoiceDtlBean.getBcAmount();*/
					
					 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
										creditAcct,"USD",1.0,dAmount,dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
										"EXCESS PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
					
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								drAcct,"USD",1.0,-dAmount,-dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
										"EXCESS PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
			
				}
				}
			}
				
				
				
				if(objDisbursementInvoiceDtlBean.getPortChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {

						if(obj.isSelect()){
							
							System.out.println("--------------new element-------"+obj.getNewElement()+"charge"+obj.getChargeType());
							if(!obj.getNewElement().equalsIgnoreCase("YES")){
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_PORT_CHARGE_TYPE,new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
								
								
							
							}else{
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_PORT_CHARGE_TYPE,
										new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getExchangeRate(),null});
							
								
								}
								
	
							
	
	
						}else{
							
							System.out.println("--------------new element-------"+obj.getNewElement()+"charge"+obj.getChargeType());
							if(!obj.getNewElement().equalsIgnoreCase("YES") ){
								
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_PORT_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
							}else{
								
								
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_PORT_CHARGE_TYPE,new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,null,obj.getExchangeRate(),null});
								
								}
							
							
							
						}

					}

				}
				
				
				else if(objDisbursementInvoiceDtlBean.getTsthcChargeList()!=null){

					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getTsthcChargeList()) {

						if(obj.isSelect()){
							
							if(!obj.getNewElement().equalsIgnoreCase("YES")){
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TSTHC_CHARGE_TYPE,new Object[] {true,
										objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getVoyage(),obj.getPortSequence(),obj.getChargeType()});
								
							
							}else{
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_TSTHC_CHARGE_TYPE,
										new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getExchangeRate(),null});
								
								}
	
						}else{
							
							if(!obj.getNewElement().equalsIgnoreCase("YES") ){
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_TSTHC_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getVoyage(),obj.getPortSequence(),obj.getChargeType() });
							
							}else{
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_TSTHC_CHARGE_TYPE,new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,null,obj.getExchangeRate(),null});
								
								}
						}

					}

				}
				
				else if(objDisbursementInvoiceDtlBean.getAgencyChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getAgencyChargeList()) {
						
						if(obj.isSelect()){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_AGENCY_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
							
							
						}else{
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_AGENCY_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
						}
						
					}
				}
				
				else if(objDisbursementInvoiceDtlBean.getOtherChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {
						
						if(obj.isSelect()){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_OTHER_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
							
							
						}else{
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_OTHER_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
						}
						
					}
				}
				
				else if(objDisbursementInvoiceDtlBean.getThcChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getThcChargeList()) {
						
						if(obj.isSelect()){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_THC_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
							
							
						}else{
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_THC_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
						}
						
					}
				}
				
				if(objDisbursementInvoiceDtlBean.getCompanyCode().trim().equalsIgnoreCase("C0028") && !tradeFlag) {
					tradeFlag = true;
				}
				
			}
			
			// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
			
			if(!tradeFlag && objDisbursementInvoiceBean.getCompany().trim().equalsIgnoreCase("C0028")) {
				tradeFlag = true;
			}

			if(tradeFlag) {
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
			}
			
			// END

		/*} catch (Exception e) {
			e.printStackTrace();
		}*/
		return true;
	}
	
	private void FileCopyThread(String exnono, String sInvoice) {
		System.out.println("Thread");
		List<PurchaseInvoiceListBean> fileList = new ArrayList<>();
		try {
			fileList = jdbcTemplate.query(PurchaseInvoiceQueryUtil.getFileList, new Object[] { exnono }, new BeanPropertyRowMapper<>(PurchaseInvoiceListBean.class)); 

			for (PurchaseInvoiceListBean objFileList : fileList) {

				String originalPath = ConfigurationProps.quotationFilesPath + "/" + exnono;
				String DestinationPath = ConfigurationProps.vpaPath + "/" + sInvoice;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());

					com.google.common.io.Files.copy(original, destination);
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES, new Object[] { sInvoice, objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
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
	
	public boolean AllocateInvoiceDetail(DisbursementInvoiceBean objDisbursementInvoiceBean) {

		try {
			int iCounter=1;
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
			boolean tradeFlag = false;
			
			int iJvDtlCount=1;
			
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				
				String sPortCode = null;
				int iPortSeq = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// save inv detail
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount()});
				iCounter++;

				jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
						new Object[] {sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getVoyageCode()
								});
				
				// creation of JV code continues here
				
				
				
				jdbcTemplate.update(
						DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objDisbursementInvoiceBean.getJvNo(), objDisbursementInvoiceDtlBean.getAccountHeadCode(), "USD", 1.0,
								objDisbursementInvoiceDtlBean.getBcAmount(), 0, "DISBURSEMET ALLOCATION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
								objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4), objDisbursementInvoiceDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, sPortCode, null, null,
								null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
				iJvDtlCount++;
				
				jdbcTemplate.update(
						DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objDisbursementInvoiceBean.getJvNo(), AccountsConstants.TRADE_CREDITORS_AH, "USD", 1.0,
								0,objDisbursementInvoiceDtlBean.getBcAmount(), "DISBURSEMET ALLOCATION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
								AccountsConstants.TRADE_CREDITORS_SG, 0,objDisbursementInvoiceDtlBean.getBcAmount(),  iJvDtlCount, objDisbursementInvoiceBean.getSupplier(), null, sPortCode, null, null,
								null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
				iJvDtlCount++;
				
				if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && objDisbursementInvoiceDtlBean.getBalanceAmount()>0){/*
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount>objDisbursementInvoiceDtlBean.getBalanceAmount()){
						dAmount=dAmount-objDisbursementInvoiceDtlBean.getBalanceAmount();
						if(dAmount>0){
							jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
											dAmount, 0, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
							
							jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
											0,dAmount, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
							}
					}
					 dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount<objDisbursementInvoiceDtlBean.getBalanceAmount()){
						 dAmount = objDisbursementInvoiceDtlBean.getBalanceAmount()-(objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount());
						//dAmount=objDisbursementInvoiceDtlBean.getBalanceAmount()+dAmount;
						 jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
											dAmount, 0, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
							
							jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
											0,dAmount, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
					}
					System.out.println("P: "+dAmount);
					
				*/}
				
				
				if("A".equals(objDisbursementInvoiceDtlBean.getStatus())){
				
				if(objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getEstAmount();
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
									dAmount, 0, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
									0,dAmount, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
				}else if(objDisbursementInvoiceDtlBean.getEstAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
									dAmount, 0, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
									0,dAmount, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
				}
				}
				
				if(objDisbursementInvoiceDtlBean.getCompanyCode().trim().equalsIgnoreCase("C0028") && !tradeFlag) {
					tradeFlag = true;
				}
				
			}
			
			// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
			
			if(!tradeFlag && objDisbursementInvoiceBean.getCompany().trim().equalsIgnoreCase("C0028")) {
				tradeFlag = true;
			}

			if(tradeFlag) {
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
			}
						
			// END


		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}
	public String getInvoiceNo(String invoicedate, String Location) throws CustomException {
		String invoiceNo = "";
		
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date;
		try {
			date = formatter.parse(invoicedate);
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String invYear = df.format(date);
		String fninvYr = invYear.substring(2);
		

		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "MPIA" + fninvYr.substring(2);
			String sIndexWithPer = sLocnName + "MPIA" + fninvYr.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO, new Object[] { sIndex,sIndex,sIndexWithPer }, String.class);
		} else {
			String sIndex = "MPIA" + fninvYr.substring(2);
			String sIndexWithPer = "MPIA" + fninvYr.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO, new Object[] { sIndex,sIndex, sIndexWithPer }, String.class);
		}

	
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return invoiceNo;
	}
	
	public String getDraftInvoiceNo(String fullYear, String Location) throws CustomException {
		String invoiceNo = "";

		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "GPDA" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "GPDA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO_DRAFT, new Object[] { sIndex,sIndex,sIndexWithPer }, String.class);
		} else {
			String sIndex = "GPDA" + fullYear.substring(2);
			String sIndexWithPer = "GPDA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO_DRAFT, new Object[] { sIndex,sIndex, sIndexWithPer }, String.class);
		}

		return invoiceNo;
	}
	
	public String getInvoiceNoEx(String fullYear, String Location) {
		String invoiceNo = "";

		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "MPIA" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "MPIA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_SI_NO, new Object[] { sIndex,sIndex,sIndexWithPer }, String.class);
		} else {
			String sIndex = "MPIA" + fullYear.substring(2);
			String sIndexWithPer = "MPIA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO, new Object[] { sIndex,sIndex, sIndexWithPer }, String.class);
		}

		return invoiceNo;
	}
	
	public String getDraftInvoiceNoEx(String fullYear, String Location) {
		String invoiceNo = "";

		String sLocnName = Location.substring(0, 2);
		if (!sLocnName.equalsIgnoreCase("DU")) {
			String sIndex = sLocnName + "GPDA" + fullYear.substring(2);
			String sIndexWithPer = sLocnName + "GPDA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_SI_NO_DRAFT, new Object[] { sIndex,sIndex,sIndexWithPer }, String.class);
		} else {
			String sIndex = "GPDA" + fullYear.substring(2);
			String sIndexWithPer = "GPDA" + fullYear.substring(2) + "%";
			//int sindexLength = sIndex.length() + 1;
			invoiceNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ALLOCATION_NO_DRAFT, new Object[] { sIndex,sIndex, sIndexWithPer }, String.class);
		}

		return invoiceNo;
	}
	
	public String getLocationForCompany(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	@Override
	public DisbursementInvoiceBean getViewData(String disbursementNo) {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		int filesCount = 0;
		List<ProvisionalAllocationBean> files = new ArrayList<>();
		List<ProvisionalAllocationBean> filesListPDACheck = new ArrayList<>();
		try {
			
			if(disbursementNo.contains("PDA")){
				objDisbursementInvoiceBean = getInvoiceAllocationHeaderDetailDraft(disbursementNo);
				List<DisbursementInvoiceDtlBean> lDetailList = new ArrayList<>();
				lDetailList = getPurchaseInvoiceDetailListDraft(disbursementNo);
				objDisbursementInvoiceBean.setPurchaseInvoiceDetail(lDetailList);
			}else{
				objDisbursementInvoiceBean = getInvoiceAllocationHeaderDetail(disbursementNo);
				List<DisbursementInvoiceDtlBean> lDetailList = new ArrayList<>();
				lDetailList = getPurchaseInvoiceDetailList(disbursementNo);
				objDisbursementInvoiceBean.setPurchaseInvoiceDetail(lDetailList);
			}
			
			// LOGIC ADDED BY SUGAND
			
			filesCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_FILES_COUNT, new Object[] { disbursementNo.trim() }, Integer.class);
			
			if(filesCount>0){
				files = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_FILES,
						new Object[] { disbursementNo.trim() }, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
				
				for(ProvisionalAllocationBean bean : files){
					int count  = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PDA_COUNT_IN_PIA, new Object[] { bean.getPiaNo().trim() }, Integer.class);
					if(count>0){
					String pdaNo = 	jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PDA_NO_IN_PIA, new Object[] { bean.getPiaNo().trim() }, String.class);
					bean.setPiaNo(pdaNo);
					}
					filesListPDACheck.add(bean);
				}
				
				
				objDisbursementInvoiceBean.setFiles(filesListPDACheck);
			}
			
			// END
			

		} catch (CustomException e) {
		}

		return objDisbursementInvoiceBean;
	}
	
	@Override
	public DisbursementInvoiceBean getViewPIAData(String disbursementNo) {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {
			
			if(disbursementNo.contains("PDA")){
				objDisbursementInvoiceBean = getInvoiceAllocationHeaderDetailDraft(disbursementNo);
				List<DisbursementInvoiceDtlBean> lDetailList = new ArrayList<>();
				lDetailList = getPurchaseInvoiceDetailListDraft(disbursementNo);
				objDisbursementInvoiceBean.setPurchaseInvoiceDetail(lDetailList);
			}else{
				objDisbursementInvoiceBean = getInvoiceAllocationHeaderDetail(disbursementNo);
				List<DisbursementInvoiceDtlBean> lDetailList = new ArrayList<>();
				List<DisbursementInvoiceDtlBean> lDetailList2 = new ArrayList<>();
				lDetailList = getPurchaseInvoiceDetailListPIA(disbursementNo);
				objDisbursementInvoiceBean.setPurchaseInvoiceDetailNG(lDetailList);
				lDetailList2 = getPurchaseInvoiceDetailListNG(disbursementNo);				
				objDisbursementInvoiceBean.setPurchaseInvoiceDetail(lDetailList2);
			}
			

		} catch (CustomException e) {
		}

		return objDisbursementInvoiceBean;
	}
	
	private DisbursementInvoiceBean getInvoiceAllocationHeaderDetail(String disbursementNo) {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {

			objDisbursementInvoiceBean = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.VIEW_IA_HDR,
					new Object[] { disbursementNo }, new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
		}  catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceBean;
	}

	private DisbursementInvoiceBean getInvoiceAllocationHeaderDetailDraft(String disbursementNo) {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {

			objDisbursementInvoiceBean = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.VIEW_IA_HDR_DRAFT,
					new Object[] { disbursementNo }, new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
		}  catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceBean;
	}
	
	public List<DisbursementInvoiceDtlBean> getPurchaseInvoiceDetailList(String disbursementNo) throws CustomException {
		List<DisbursementInvoiceDtlBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.VIEW_IA_DTL, new Object[] { disbursementNo },
					new BeanPropertyRowMapper<>(DisbursementInvoiceDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtlDataList;
	}
	
	public List<DisbursementInvoiceDtlBean> getPurchaseInvoiceDetailListPIA(String disbursementNo) throws CustomException {
		List<DisbursementInvoiceDtlBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.VIEW_IA_DTL+ " and status != 'NG'", new Object[] { disbursementNo },
					new BeanPropertyRowMapper<>(DisbursementInvoiceDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtlDataList;
	}
	
	public List<DisbursementInvoiceDtlBean> getPurchaseInvoiceDetailListNG(String disbursementNo) throws CustomException {
		List<DisbursementInvoiceDtlBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.VIEW_IA_DTL2+ " and status = 'NG'", new Object[] { disbursementNo },
					new BeanPropertyRowMapper<>(DisbursementInvoiceDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtlDataList;
	}

	public List<DisbursementInvoiceDtlBean> getPurchaseInvoiceDetailListDraft(String disbursementNo) throws CustomException {
		List<DisbursementInvoiceDtlBean> dtlDataList = new ArrayList<>();
		try {

			dtlDataList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.VIEW_IA_DTL_DRAFT, new Object[] { disbursementNo },
					new BeanPropertyRowMapper<>(DisbursementInvoiceDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dtlDataList;
	}
	
	@Override
	public DisbursementInvoiceDtlBean getEstAmount(DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean) {
		DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBeanResult = new DisbursementInvoiceDtlBean();
		String sPortCode = null;
		int iPortSeq = 0;
		if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
			String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}
		
		List<String> terminalStevedorePortList = new ArrayList<>();
		terminalStevedorePortList = jdbcTemplate .queryForList(DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_PORT_LIST, String.class);
		
		System.out.println(objDisbursementInvoiceDtlBean.getAccountHeadCode()+"="+objDisbursementInvoiceDtlBean.getVoyageCode()+"="+sPortCode+"="+iPortSeq);
		String where = "";
		if(sPortCode == null ){
			where=" and ESTIMATES_DTL.PORT is null ";
		}else{
			where=" and ESTIMATES_DTL.PORT = '"+sPortCode+"'";
		}
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ACTUAL_EST_AMT+where, new Object[] { 
				objDisbursementInvoiceDtlBean.getAccountHeadCode(),
				iPortSeq,
				objDisbursementInvoiceDtlBean.getVoyageCode()
				 });
		
		for (Map row1 : rows1) {
			if(row1.get("actualEstAmt")!=null){
				objDisbursementInvoiceDtlBeanResult.setActualEstAmt(((BigDecimal) row1.get("actualEstAmt")).doubleValue());
			}else{
				objDisbursementInvoiceDtlBeanResult.setActualEstAmt(0.0);
			}
			if(row1.get("IS_APPROVED")!=null){
				objDisbursementInvoiceDtlBeanResult.setIsApproved((String) row1.get("IS_APPROVED"));
			}else{
				objDisbursementInvoiceDtlBeanResult.setIsApproved("N");
			}
		}
		List<Map<String, Object>> rows = null;
		List<Map<String, Object>> rowsEst = null;
		System.out.println("iPortSeq--------"+String.valueOf(iPortSeq));
		if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
		 
			
			// ADDED BY SUGAND
			System.out.println(objDisbursementInvoiceDtlBean.getAccountHeadCode() + " "+objDisbursementInvoiceDtlBean.getVoyageCode()+" "+sPortCode+" "+String.valueOf(iPortSeq));

			if(objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050017")){ // TS THC ESTIMATES AMT BY SUGAND
				rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_TS_THC, new Object[] { 	
						objDisbursementInvoiceDtlBean.getAccountHeadCode(),
						objDisbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode ,String.valueOf(iPortSeq),
						objDisbursementInvoiceDtlBean.getAccountHeadCode(),
						objDisbursementInvoiceDtlBean.getVoyageCode(),
						String.valueOf(iPortSeq),
						objDisbursementInvoiceDtlBean.getAccountHeadCode(),
						objDisbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode,
						objDisbursementInvoiceDtlBean.getAccountHeadCode(),
						objDisbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode ,iPortSeq,objDisbursementInvoiceDtlBean.getInvoiceNo()
						});
			}else{
				 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT, new Object[] { 	
							objDisbursementInvoiceDtlBean.getAccountHeadCode(),
							objDisbursementInvoiceDtlBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							objDisbursementInvoiceDtlBean.getAccountHeadCode(),
							objDisbursementInvoiceDtlBean.getVoyageCode(),
							sPortCode,String.valueOf(iPortSeq),
							objDisbursementInvoiceDtlBean.getAccountHeadCode(),
							objDisbursementInvoiceDtlBean.getVoyageCode(),
							sPortCode,
							objDisbursementInvoiceDtlBean.getAccountHeadCode(),
							objDisbursementInvoiceDtlBean.getVoyageCode(),
							sPortCode ,iPortSeq,objDisbursementInvoiceDtlBean.getInvoiceNo()
							});
			}
			
			// END 
		
		
		
		//Kathir Added
		 rowsEst = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ACTUAL_EST_AMT_Calc, new Object[] { 	
				objDisbursementInvoiceDtlBean.getAccountHeadCode(),
				objDisbursementInvoiceDtlBean.getVoyageCode(),
				sPortCode ,String.valueOf(iPortSeq),
				objDisbursementInvoiceDtlBean.getAccountHeadCode(),
				objDisbursementInvoiceDtlBean.getVoyageCode(),
				sPortCode ,iPortSeq,objDisbursementInvoiceDtlBean.getInvoiceNo()
				});
		 
			
		 double allocatedAmt=0;
			for (Map rowEst : rowsEst) {
				if(rowEst.get("CHARGES")!=null){
					allocatedAmt=((BigDecimal) rowEst.get("CHARGES")).doubleValue();
				}
					
			}
			
			//
		 
		 
		 if(objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050004")){   // THC
			 
			 double bcAmtInccu = 0.0, termAmt = 0.0, bcAmount = 0.0;

				if (sPortCode.trim().equalsIgnoreCase("INCCU")) {

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					String sailingDate = "";
					List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(
							DisbursementAccountingQueryUtil.GET_SAILING_DATE,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
									iPortSeq });
					for (Map row : sailingDtRow) {
						sailingDate = String.valueOf(row.get("SAILING_DT"));
					}
					if (sailingDate.equalsIgnoreCase("")) {
						List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(
								DisbursementAccountingQueryUtil.GET_ETA_DATE,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
										sPortCode.trim(), iPortSeq });
						for (Map row : etaDtRow) {
							sailingDate = String.valueOf(row.get("ETA_DT"));
						}
					}
					if (!sailingDate.equalsIgnoreCase("")) {
						Date dateSailed = null, dateForTerminalActive = null;
						try {
							dateSailed = sdf.parse(sailingDate);
							dateForTerminalActive = sdf.parse("01/03/2023");
						} catch (ParseException e) {
							e.printStackTrace();
						}
						if (dateSailed.after(dateForTerminalActive) || dateSailed.equals(dateForTerminalActive)) {
							String vesselOptr = jdbcTemplate.queryForObject(
									PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim() },
									String.class);
							if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
								DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
								objCommonUtilityBean = disbursementAccountingService
										.getExchangeRateWithSailed("INR", sailingDate);
								Double exRate = objCommonUtilityBean.getExchangeRate();
								bcAmtInccu = 9440.00 / exRate; // (9440.00 - Tc Amount)
								termAmt = Double.parseDouble(dfNew.format(bcAmtInccu));
								if (termAmt > 0) {
									bcAmount = termAmt;
								}
							}
						} else {
							int terminalTariffCount = jdbcTemplate.queryForObject(
									DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), String.valueOf(iPortSeq) },
									(Integer.class));
							if (terminalTariffCount > 0) {
								String thcAmount = jdbcTemplate.queryForObject(
										EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
										new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
												sPortCode.trim(), String.valueOf(iPortSeq) },
										String.class);
								if (Double.parseDouble(thcAmount) > 0) {
									bcAmount = Double.parseDouble(thcAmount);
								}
							}
						}
					} else {
						int terminalTariffCount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
										sPortCode.trim(), String.valueOf(iPortSeq) },
								(Integer.class));
						if (terminalTariffCount > 0) {
							String thcAmount = jdbcTemplate.queryForObject(
									EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), String.valueOf(iPortSeq) },
									String.class);
							if (Double.parseDouble(thcAmount) > 0) {
								bcAmount = Double.parseDouble(thcAmount);
							}
						}
					}

				} else if (sPortCode.trim().equalsIgnoreCase("THLCH")) {

					int terminalTariffCount = jdbcTemplate.queryForObject(
							DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_THLCH_COUNT,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
									String.valueOf(iPortSeq) },
							(Integer.class));
					if (terminalTariffCount > 0) {
						String thcAmount = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW_THLCH,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
										sPortCode.trim(), String.valueOf(iPortSeq) },
								String.class);
						if (Double.parseDouble(thcAmount) > 0) {
							bcAmount = Double.parseDouble(thcAmount);
						}
					}

				} else if (terminalStevedorePortList.contains(sPortCode.trim())) {

					int terminalTariffCount = jdbcTemplate.queryForObject(
							DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
									String.valueOf(iPortSeq) },
							(Integer.class));
					if (terminalTariffCount > 0) {
						String thcAmount = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
										sPortCode.trim(), String.valueOf(iPortSeq) },
								String.class);
						if (Double.parseDouble(thcAmount) > 0) {
							bcAmount = Double.parseDouble(thcAmount);
						}
					}

				} else {
					
					bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_USD,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,String.valueOf(iPortSeq) }, Double.class);
					
				}
			 

				/*if (!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(sPortCode))) {*/
					
					objDisbursementInvoiceDtlBeanResult.setSysBcAmount(bcAmount-allocatedAmt);

				/*} else {
					double bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_PSA_PHC_USD,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,String.valueOf(iPortSeq)}, Double.class);
					
					objDisbursementInvoiceDtlBeanResult.setSysBcAmount(bcAmount-allocatedAmt);
				}*/
			 
		 }else if(objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050017")){  // TS THC
			 
				int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_TS_THC_SAMEPORT_COUNT,
						new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), String.valueOf(iPortSeq), sPortCode, sPortCode }, Integer.class);

				double bcAmount = 0.0;

				if (count > 0) {

					bcAmount = jdbcTemplate.queryForObject(
							DisbursementAccountingQueryUtil.sGetTTHCExpensesList, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), String.valueOf(iPortSeq), sPortCode,
									objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq), objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode },
							Double.class);

				} else {

//					bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesList1,
//							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), String.valueOf(iPortSeq), sPortCode }, Double.class);
					
					bcAmount = jdbcTemplate.queryForObject(
							DisbursementAccountingQueryUtil.sGetTTHCExpensesListForEstimatedAmount, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode() ,sPortCode,String.valueOf(iPortSeq) },
							Double.class);
					
					

				}

				System.out.println(bcAmount);
				objDisbursementInvoiceDtlBeanResult.setSysBcAmount(bcAmount - allocatedAmt);
			 
		 }else if(objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050003")){  //Slot
			 
			 double bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SLOT_COST, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) }, Double.class);
			 
			 int addcount  = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SLOT_Count, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,iPortSeq}, Integer.class);
			 //Manual entry  
			 int redcount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Red_SLOT_Count, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,iPortSeq}, Integer.class);
			 //Manual entry JV
			 int jvredcount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_jvRed_SLOT_Count, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode}, Integer.class);
			 
			 double overallSlotAmount = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_OVERALL_SLOT_AMOUNT_BY_SEQ, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) }, Double.class);
			 double weightOvertueDifference = 0.0;
			 if(overallSlotAmount > bcAmount) {
				 weightOvertueDifference = Math.round(overallSlotAmount - bcAmount);
			 }

			double addtionalAmount = 0.0;
			double reducedAmount = 0.0;
			double jvreducedAmount=0.0;
			 if (addcount > 0 || redcount > 0 || jvredcount > 0) {
			 addtionalAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_addtionalslot_COST, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,iPortSeq }, Double.class);
			 reducedAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_Reducedslot_COST, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,iPortSeq }, Double.class);
			 jvreducedAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_jvreducedslot_COST, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode }, Double.class);
			 }
			 objDisbursementInvoiceDtlBeanResult.setSysBcAmount((bcAmount + addtionalAmount + jvreducedAmount + weightOvertueDifference)-(allocatedAmt+reducedAmount));
		 }else if(objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050031")){  //Slot
			 
			 double bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_MON_COST, new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode(),
						objDisbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode ,String.valueOf(iPortSeq) }, Double.class);
			 
			 objDisbursementInvoiceDtlBeanResult.setSysBcAmount(bcAmount-allocatedAmt);
		 }
		 
			if (CommonUtil.checkEmptyString(objDisbursementInvoiceDtlBeanResult.getIsApproved()).equalsIgnoreCase("N")) {

				if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050001")) {

					try {
						agencyTariffService.refreshData(objDisbursementInvoiceDtlBean.getVoyageCode().trim());
						int agencyTariffCount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.GET_TARIFF_COUNT_CHECK,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
										iPortSeq },
								(Integer.class));
						if (agencyTariffCount > 0) {
							double agencyTariffAmount = jdbcTemplate.queryForObject(
									DisbursementAccountingQueryUtil.GET_AGENCY_TARIFF_AMOUNT,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), iPortSeq },
									Double.class);
							if (agencyTariffAmount > 0) {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
							} else {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
							}
						} else {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
						}
					} catch (Exception e) {
						e.printStackTrace();
					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050005")) {

					List<PortTariffDetailsBean> objlist = new ArrayList<>();
					
					String vesselOptr = jdbcTemplate.queryForObject(
							PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim().split("-")[0] },
							String.class);
					
					if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {

						try {

							objlist = portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath,
									objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
									objDisbursementInvoiceDtlBean.getVoyageCode().trim().split("-")[0], objlist, false);
							PortTariffDetailsService.refreshdata(objlist,
									objDisbursementInvoiceDtlBean.getVoyageCode().trim().split("-")[0],
									objDisbursementInvoiceDtlBean.getVoyageCode().trim());
							int portTariffCount = jdbcTemplate.queryForObject(
									DisbursementAccountingQueryUtil.GET_TARIFF_COUNT_CHECK,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), iPortSeq },
									(Integer.class));
							if (portTariffCount > 0) {
								double portTariffAmount = jdbcTemplate.queryForObject(
										DisbursementAccountingQueryUtil.GET_PORT_TARIFF_AMOUNT,
										new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
												sPortCode.trim(), iPortSeq },
										Double.class);
								if (portTariffAmount > 0) {
									objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
								} else {
									objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
								}
							} else {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
							}

						} catch (CustomException e) {
							e.printStackTrace();
						}

					} else {
						
						int stateAgentEmptyMonitoringCount = jdbcTemplate.queryForObject(
								VoyageCostingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COUNT, Integer.class,
								objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
								String.valueOf(iPortSeq).trim(), "IQD");

						if (stateAgentEmptyMonitoringCount > 0) {

							double stateAgentEmptyMonitoringAmt = jdbcTemplate
									.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_STATE_AGENT_EMPTY_MONITORING,
											new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
													sPortCode.trim(), String.valueOf(iPortSeq).trim(), "IQD" },
											Double.class);

							if (stateAgentEmptyMonitoringAmt > 0) {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
							} else {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
							}

						} else {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
						}

					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050003")) {

					double slotAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_SLOT_COST,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
									String.valueOf(iPortSeq) },
							Double.class);

					if (slotAmount > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050004")) {

					double bcAmtInccu = 0.0, termAmt = 0.0;

					if (sPortCode.trim().equalsIgnoreCase("INCCU")) {

						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						String sailingDate = "";
						List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(
								DisbursementAccountingQueryUtil.GET_SAILING_DATE,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
										iPortSeq });
						for (Map row : sailingDtRow) {
							sailingDate = String.valueOf(row.get("SAILING_DT"));
						}
						if (sailingDate.equalsIgnoreCase("")) {
							List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(
									DisbursementAccountingQueryUtil.GET_ETA_DATE,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), iPortSeq });
							for (Map row : etaDtRow) {
								sailingDate = String.valueOf(row.get("ETA_DT"));
							}
						}
						if (!sailingDate.equalsIgnoreCase("")) {
							Date dateSailed = null, dateForTerminalActive = null;
							try {
								dateSailed = sdf.parse(sailingDate);
								dateForTerminalActive = sdf.parse("01/03/2023");
							} catch (ParseException e) {
								e.printStackTrace();
							}
							if (dateSailed.after(dateForTerminalActive) || dateSailed.equals(dateForTerminalActive)) {
								String vesselOptr = jdbcTemplate.queryForObject(
										PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE,
										new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim() },
										String.class);
								if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
									DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
									objCommonUtilityBean = disbursementAccountingService
											.getExchangeRateWithSailed("INR", sailingDate);
									Double exRate = objCommonUtilityBean.getExchangeRate();
									bcAmtInccu = 9440.00 / exRate; // (9440.00 - Tc Amount)
									termAmt = Double.parseDouble(dfNew.format(bcAmtInccu));
									if (termAmt > 0) {
										objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
									} else {
										objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
									}
								}
							} else {
								int terminalTariffCount = jdbcTemplate.queryForObject(
										DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
										new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
												sPortCode.trim(), String.valueOf(iPortSeq) },
										(Integer.class));
								if (terminalTariffCount > 0) {
									String thcAmount = jdbcTemplate.queryForObject(
											EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
											new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
													sPortCode.trim(), String.valueOf(iPortSeq) },
											String.class);
									if (Double.parseDouble(thcAmount) > 0) {
										objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
									} else {
										objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
									}
								} else {
									objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
								}
							}
						} else {
							int terminalTariffCount = jdbcTemplate.queryForObject(
									DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), String.valueOf(iPortSeq) },
									(Integer.class));
							if (terminalTariffCount > 0) {
								String thcAmount = jdbcTemplate.queryForObject(
										EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
										new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
												sPortCode.trim(), String.valueOf(iPortSeq) },
										String.class);
								if (Double.parseDouble(thcAmount) > 0) {
									objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
								} else {
									objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
								}
							} else {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
							}
						}

					} else if (sPortCode.trim().equalsIgnoreCase("THLCH")) {

						int terminalTariffCount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_THLCH_COUNT,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
										String.valueOf(iPortSeq) },
								(Integer.class));
						if (terminalTariffCount > 0) {
							String thcAmount = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW_THLCH,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), String.valueOf(iPortSeq) },
									String.class);
							if (Double.parseDouble(thcAmount) > 0) {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
							} else {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
							}
						} else {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
						}

					} else if (terminalStevedorePortList.contains(sPortCode.trim())) {

						int terminalTariffCount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.GET_TERMINAL_STEVEDORE_COUNT,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
										String.valueOf(iPortSeq) },
								(Integer.class));
						if (terminalTariffCount > 0) {
							String thcAmount = jdbcTemplate.queryForObject(EstimatesQueryUtil.TERMINAL_STEVEDORE_NEW,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
											sPortCode.trim(), String.valueOf(iPortSeq) },
									String.class);
							if (Double.parseDouble(thcAmount) > 0) {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
							} else {
								objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
							}
						} else {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
						}

					} else {

						double thcAmount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.GET_THC_AT_UQR_COST_USD,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(),
										String.valueOf(iPortSeq) },
								Double.class);

						if (thcAmount > 0) {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
						} else {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
						}

					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050017")) {

					int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_TS_THC_SAMEPORT_COUNT,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), String.valueOf(iPortSeq),
									sPortCode, sPortCode },
							Integer.class);

					double bcAmount = 0.0;

					if (count > 0) {

						bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesList,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), String.valueOf(iPortSeq),
										sPortCode, objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										String.valueOf(iPortSeq), objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode },
								Double.class);

					} else {

						bcAmount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.sGetTTHCExpensesListForEstimatedAmount,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										String.valueOf(iPortSeq) },
								Double.class);

					}

					if (bcAmount > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050002")) { 
					
					// tally && AGENYC_CRC && Lashing && LASHING/UNLASHING && DARDANELLES && PORT CHANGE CHARGE && Audit Fee && Overtime
 
					String tallyCost = "";
					tallyCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.TALLY_NEW, new Object[] {
							objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) },
							String.class);

					String agencyCRCCost = "";
					agencyCRCCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.AGENYC_CRC_NEW, new Object[] {
							objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) },
							String.class);
					
					String lashingCost = "";
					lashingCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.LASHING_GALEX_CIX_NEW_ONE,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) }, String.class);
					
					String lashingUnlashingCharges = "0";
					
					List<String> turkeyPortList = new ArrayList<>();

					turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

					if (turkeyPortList.contains(sPortCode)) {

						lashingUnlashingCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode }, String.class);

					}
					
					String dardanellesCharges = "0";
					
					if (turkeyPortList.contains(sPortCode)) {

						String arr[] = objDisbursementInvoiceDtlBean.getVoyageCode().split("-");
						String vesselCode = arr[0];

						dardanellesCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_DARDANELLES_AMOUNT,
								new Object[] { vesselCode.trim(), objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) }, String.class);

					}
					
					String portChangeCharges = "0";

					if (sPortCode.equalsIgnoreCase("THLCH")) {

						portChangeCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_PORT_CHANGE_CHARGE,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) }, String.class);

					}
					
					int countAudit = 0, countAuditNew = 0;

					String auditCost = "0";
					countAudit = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AUDIT_COST_COUNT, Integer.class, objDisbursementInvoiceDtlBean.getVoyageCode());
					countAuditNew = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AUDIT_COST_COUNT_NEW, Integer.class, objDisbursementInvoiceDtlBean.getVoyageCode());

					if (countAudit > 0) {
						auditCost = String.valueOf(12.00);
					} else {
						if (countAuditNew > 0) {
							auditCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_AUDIT_COST, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode() }, String.class);
						} else {
							auditCost = String.valueOf(0.00);
						}
					}
					
					int countOvertime = 0;
					
					String overTimeCost = "0";

					countOvertime = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_OVERTIME_CHARGES_COUNT, Integer.class, sPortCode);

					if (countOvertime > 0) {
						
						overTimeCost = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_OVERTIME_CHARGES,
								new Object[] {objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq) }, String.class);

					}

					if (Double.parseDouble(tallyCost) > 0 || Double.parseDouble(agencyCRCCost) > 0 || Double.parseDouble(lashingCost) > 0 || Double.parseDouble(lashingUnlashingCharges) > 0 || Double.parseDouble(dardanellesCharges) > 0|| Double.parseDouble(portChangeCharges) > 0|| Double.parseDouble(auditCost) > 0|| Double.parseDouble(overTimeCost) > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("40070002")) { // AQABA Cost

					String AQABAPortCount1 = "select count(*) from get_Aqaba_port_RebateAmt(?,?)";

					Integer countAQABAPort = jdbcTemplate.queryForObject(AQABAPortCount1,
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode }, Integer.class);

					if (countAQABAPort > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050032")) { // ITT CHARGES

					String ittCharges = "";

					if (sPortCode.equalsIgnoreCase("SAGT") || sPortCode.equalsIgnoreCase("CICT") || sPortCode.equalsIgnoreCase("AEJE1")
							|| sPortCode.equalsIgnoreCase("AEJE2") || sPortCode.equalsIgnoreCase("AEJE3")
							|| sPortCode.equalsIgnoreCase("AEJE4") || sPortCode.equalsIgnoreCase("IMICT")) {
						ittCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_TOTAL_COUNT,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										String.valueOf(iPortSeq) },
								String.class);

						if (Double.parseDouble(ittCharges) > 0) {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
						} else {
							objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
						}
					}else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}
				} else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050033")) { // SUEZ CANAL TRANS CHARGES

					String suezCanalTransitCharges = "";

					if (sPortCode.equalsIgnoreCase("EGSUZ")) {

						int suezCanalTransitChargesDepartureCount = 0;

						suezCanalTransitChargesDepartureCount = jdbcTemplate.queryForObject(
								VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT, Integer.class,
								objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq));

						if (suezCanalTransitChargesDepartureCount > 0) {

							suezCanalTransitCharges = jdbcTemplate.queryForObject(
									VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES,
									new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
											String.valueOf(iPortSeq) },
									String.class);

						}

					}

					if (Double.parseDouble(suezCanalTransitCharges) > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				}else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050026")) { // IPA STEVEDORING Cost

					int countIPA = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORE_COUNT, Integer.class, objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
							String.valueOf(iPortSeq));

					String ipaStevedoreCost = "";
					if (countIPA > 0) {
						

						ipaStevedoreCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_IPA_STEVEDORING_NEW,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										String.valueOf(iPortSeq) }, String.class);

					}

					if (Double.parseDouble(ipaStevedoreCost) > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				}else if (objDisbursementInvoiceDtlBean.getAccountHeadCode().equalsIgnoreCase("20050031")) { // Agency Monitoring Fee

					String AgencyMonitoringFeeCharges = "";

					int countAgencyMonitoringFee = 0;
					
					countAgencyMonitoringFee = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_AGENCYMONITORINGFEE_COUNT, 
							new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
									String.valueOf(iPortSeq)  }, Integer.class);
					
					if(countAgencyMonitoringFee > 0) {
						
						AgencyMonitoringFeeCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_TUES_AGENCYMONITORINGFEE,
								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode,
										String.valueOf(iPortSeq)  }, String.class);
						
					}
					if (Double.parseDouble(AgencyMonitoringFeeCharges) > 0) {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("A");
					} else {
						objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
					}

				}else {
					objDisbursementInvoiceDtlBeanResult.setIsJVPRFlag("N");
				}

			}
		 
		}else{			 
		
		System.out.println(objDisbursementInvoiceDtlBean.getAccountHeadCode() + " "+objDisbursementInvoiceDtlBean.getVoyageCode()+" "+sPortCode+" "+String.valueOf(iPortSeq));
		 rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT1, new Object[] { 	
				objDisbursementInvoiceDtlBean.getAccountHeadCode(),
				objDisbursementInvoiceDtlBean.getVoyageCode(),
				objDisbursementInvoiceDtlBean.getAccountHeadCode(),
				objDisbursementInvoiceDtlBean.getVoyageCode(),objDisbursementInvoiceDtlBean.getInvoiceNo()
				});
		
		}
		for (Map row : rows) {
			//System.out.println("Estemates charges="+row.get("CHARGES"));
			if(row.get("CHARGES")!=null){
				objDisbursementInvoiceDtlBeanResult.setEstAmount(((BigDecimal) row.get("CHARGES")).doubleValue());
			}else{
				objDisbursementInvoiceDtlBeanResult.setEstAmount(0.0);
			}
			
			if(objDisbursementInvoiceDtlBeanResult.getEstAmount()<0){
				objDisbursementInvoiceDtlBeanResult.setEstAmount(0.0);
			}
		
				
		}

		
		return objDisbursementInvoiceDtlBeanResult;
	}

	

	

	@Override
	public DisbursementInvoiceResultBean getProvisionalList(ProvisionalAllocationBean objProvisionalAllocationBean) {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		List<ProvisionalAllocationBean> lProvisionalAllocationList = new ArrayList<>();
		/*try {
			
			String sPortCode = null,acctHead="%";
			int iPortSeq = 0;
			if (objProvisionalAllocationBean.getPortCode() != null && !objProvisionalAllocationBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objProvisionalAllocationBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			System.out.println("acct head code: "+objProvisionalAllocationBean.getAcctHeadCode()+"="+objProvisionalAllocationBean.getMonthOfYear());
			System.out.println("agenet code: "+objProvisionalAllocationBean.getAgentCode());
			if(objProvisionalAllocationBean.getAcctHeadCode()!=null && !objProvisionalAllocationBean.getAcctHeadCode().trim().isEmpty()){
				acctHead=objProvisionalAllocationBean.getAcctHeadCode();
			}
			lProvisionalAllocationList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_UNALLOCCATED_LIST, new Object[] { 
					objProvisionalAllocationBean.getAgentCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getMonthOfYear(),
					
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,		
					
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getAgentCode(),"C0001",
					
					acctHead,"C0001",
					
					objProvisionalAllocationBean.getAgentCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getMonthOfYear(),"C0001","EC007"},
					new BeanPropertyRowMapper<ProvisionalAllocationBean>(ProvisionalAllocationBean.class));
			System.out.println("Disb: "+lProvisionalAllocationList.size());
			objDisbursementInvoiceResultBean.setlProvisionalAllocationList(lProvisionalAllocationList);
		} catch (Exception e) {
			e.printStackTrace();
		}*/
		return objDisbursementInvoiceResultBean;
	}
	
	@Override
	public double getDisbEstAmountOthers(ProvisionalAllocationBean objProvisionalAllocationBean) {
		double estAmt=0;
	
		try{	
			String sPortCode = null;
			int iPortSeq = 0;
			if (objProvisionalAllocationBean.getPortCode() != null && !objProvisionalAllocationBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objProvisionalAllocationBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			
			List<Map<String, Object>> rows = null;
		System.out.println(objProvisionalAllocationBean.getAcctHeadCode()+" : "+objProvisionalAllocationBean.getVoyageCode()+" : "+sPortCode+" : "+iPortSeq);
		if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT, new Object[] { 
							
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,iPortSeq,objProvisionalAllocationBean.getInvoiceNo()
					/*objProvisionalAllocationBean.getAcctHeadCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode ,String.valueOf(iPortSeq),
					objProvisionalAllocationBean.getAcctHeadCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode ,
					objProvisionalAllocationBean.getAcctHeadCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode ,iPortSeq,objProvisionalAllocationBean.getInvoiceNo()*/
					});
		}else{			 
			rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT1, new Object[] { 	
					objProvisionalAllocationBean.getAcctHeadCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					objProvisionalAllocationBean.getAcctHeadCode(),
					objProvisionalAllocationBean.getVoyageCode(),objProvisionalAllocationBean.getInvoiceNo()
					});

	}
			
			
			for (Map row : rows) {
				System.out.println( ((BigDecimal) row.get("CHARGES")).doubleValue());
				if(row.get("CHARGES")!=null){
					estAmt = ((BigDecimal) row.get("CHARGES")).doubleValue();
				}else{
					estAmt=0;
				}
				
				if(estAmt<0){
					estAmt=0;
				}
				
			}
		}catch(Exception e){
			System.out.println(e);
		}
		return estAmt;
	}

	
	@Override
	public List<ProvisionalAllocationDtlBean> getDisbEstAmount(ProvisionalAllocationBean objProvisionalAllocationBean) {
		List<ProvisionalAllocationDtlBean> lProvisionalAllocationList = new ArrayList<>();
		String sPortCode = null;
		int iPortSeq = 0;
		if (objProvisionalAllocationBean.getPortCode() != null && !objProvisionalAllocationBean.getPortCode().trim().isEmpty()) {
			String portArr[] = objProvisionalAllocationBean.getPortCode().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}
		
		
		
		double exchangeRate=jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_EXCHAGE_RATE,  new Object[] { 
				objProvisionalAllocationBean.getAgentCode(),objProvisionalAllocationBean.getVoyageCode(),
				sPortCode ,iPortSeq,
				objProvisionalAllocationBean.getMonthOfYear()
		},Double.class);
		objProvisionalAllocationBean.setExchangeRate(exchangeRate);
		System.out.println("Exchanage Rate:: "+objProvisionalAllocationBean.getExchangeRate());
	//	System.out.println(objProvisionalAllocationBean.getAccountHeadCode()+"="+objProvisionalAllocationBean.getVoyageCode()+"="+sPortCode+"="+iPortSeq);
		/*List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ACTUAL_DIS_AMT, new Object[] { 
				objProvisionalAllocationBean.getAgentCode(),objProvisionalAllocationBean.getVoyageCode(),
				sPortCode ,iPortSeq,
				objProvisionalAllocationBean.getMonthOfYear()
		});*/
		//27-10-2016
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ACTUAL_DIS_AMT_EXPENC, new Object[] { 
				objProvisionalAllocationBean.getAgentCode(),objProvisionalAllocationBean.getVoyageCode(),
				sPortCode ,iPortSeq,
				objProvisionalAllocationBean.getMonthOfYear()
		});
		
		for (Map row1 : rows1) {
			String acctHeadCode=(String)row1.get("accountheadcode");
			String acctHeadName=(String)row1.get("acctHeadName");
			String expType=(String)row1.get("expensetype");
			//27-10-2016
			String expDesc=(String)row1.get("EXPENSEDESC");
			
			Double disTcAmount=((BigDecimal) row1.get("tcamount")).doubleValue();
			Double disBcAmount=((BigDecimal) row1.get("bcamount")).doubleValue();
			Double sysBcAmount=((BigDecimal) row1.get("sysbcamount")).doubleValue();
			ProvisionalAllocationDtlBean provAlloc=new ProvisionalAllocationDtlBean();
			
			if("PORT EXPENSES".equalsIgnoreCase(expType)){
				 disTcAmount=((BigDecimal) row1.get("tcamount")).doubleValue();
				 if((BigDecimal) row1.get("gst_actual") != null){
				 disTcAmount = disTcAmount +((BigDecimal) row1.get("gst_actual")).doubleValue();
				 }
				
				 disBcAmount=((BigDecimal) row1.get("bcamount")).doubleValue();
				 if((BigDecimal) row1.get("gst_local_actual") != null){

				 disBcAmount = disBcAmount + ((BigDecimal) row1.get("gst_local_actual")).doubleValue();
				 }
			}
			
			if("OTHER PORT EXPENSES".equalsIgnoreCase(expType)){
				provAlloc.setAcctHeadCode(null);
				provAlloc.setAcctHeadName(null);
			}else{
				provAlloc.setAcctHeadCode(acctHeadCode);
				provAlloc.setAcctHeadName(acctHeadName);
				objProvisionalAllocationBean.setAcctHeadCode(acctHeadCode);
				
			}
			
			objProvisionalAllocationBean.setAcctHeadCode(acctHeadCode);
			provAlloc.setDisTcAmount(disTcAmount);
			provAlloc.setDisBcAmount(disBcAmount);
			provAlloc.setSysBcAmount(sysBcAmount);
			provAlloc.setExpenseName(expType);
			provAlloc.setExpenseDesc(expDesc);//27-10-2016
			provAlloc.setCompanyCode((String)row1.get("companyCode"));
			provAlloc.setExchangeRate(objProvisionalAllocationBean.getExchangeRate());
			/*public static String GET_EST_AMT="select COALESCE(SUM(CHARGES),0) as CHARGES  from ("
					+" select COALESCE((SUM(CREDIT) - sum(DEBIT)),0.0) as CHARGES from GENERAL_LEDGER "
					+" where (PARTICULARS like '%JV%' or PARTICULARS like 'PIA%') and  ACCOUNT_HEAD=? " 
					+" and VOYAGE_CODE=? AND PORT_CODE=? and  PORT_SEQ=? "
					+" union " 
					+" select -COALESCE(SUM(dtl.bc_amount),0) as CHARGES  from voyage_provi_alloc_draft hdr join "
					+" voyage_provi_alloc_dtl_draft dtl on hdr.invoice_no=dtl.ia_no where acct_code=? "
					+" and dtl.voyage=? and dtl.port=? and dtl.port_sequence=? and hdr.is_approved='D' ) aa" ; */
			List<Map<String, Object>> rows;
			
			if("TRANSHIPMENT CHARGES IMPORT/EXPORT".equalsIgnoreCase(expType)){
				if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					// COMMENTED BY SUGAND
//					rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_TS, new Object[] { 
//							"20050017",
//							objProvisionalAllocationBean.getVoyageCode(),
//							sPortCode ,String.valueOf(iPortSeq),
//							"20050017",
//							objProvisionalAllocationBean.getVoyageCode(),
//							sPortCode ,
//							"20050017",
//							objProvisionalAllocationBean.getVoyageCode(),
//							sPortCode ,iPortSeq,objProvisionalAllocationBean.getInvoiceNo(),
//							objProvisionalAllocationBean.getVoyageCode(),
//							sPortCode ,String.valueOf(iPortSeq),
//							objProvisionalAllocationBean.getVoyageCode(),
//							sPortCode
//							});
					
					rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_TS_THC, new Object[] { 	
							"20050017",
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							"20050017",
							objProvisionalAllocationBean.getVoyageCode(),
							String.valueOf(iPortSeq),
							"20050017",
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode,
							"20050017",
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,iPortSeq,null
							});
					
					
					
					// ADDED BY SUGAND - Difference in Corrected Estimates
					
					int count = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_TS_THC_SAMEPORT_COUNT,
							new Object[] { objProvisionalAllocationBean.getVoyageCode(), String.valueOf(iPortSeq), sPortCode, sPortCode }, Integer.class);

					double bcAmount = 0.0;

					if (count > 0) {

						bcAmount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.sGetTTHCExpensesList, new Object[] { objProvisionalAllocationBean.getVoyageCode(), String.valueOf(iPortSeq), sPortCode,
										objProvisionalAllocationBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq), objProvisionalAllocationBean.getVoyageCode(), sPortCode },
								Double.class);

					} else {

//						bcAmount = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.sGetTTHCExpensesList1,
//								new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(), String.valueOf(iPortSeq), sPortCode }, Double.class);
						
						bcAmount = jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.sGetTTHCExpensesListForEstimatedAmount, new Object[] { objProvisionalAllocationBean.getVoyageCode() ,sPortCode,String.valueOf(iPortSeq) },
								Double.class);
						
						

					}
					
					provAlloc.setSysBcAmount(bcAmount);
					
					// END
					
					
				}
				else{			 
						rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT1_TS, new Object[] { 	
								"20050017",
								objProvisionalAllocationBean.getVoyageCode(),
								"20050017",
								objProvisionalAllocationBean.getVoyageCode(),objProvisionalAllocationBean.getInvoiceNo()
								});

				}
			}else{
				if(sPortCode!=null && !sPortCode.isEmpty() && String.valueOf(iPortSeq)!=null && !String.valueOf(iPortSeq).isEmpty() && !String.valueOf(iPortSeq).equals("0")){
					rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT, new Object[] { 
							
							
							
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,
							objProvisionalAllocationBean.getAcctHeadCode(),
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,iPortSeq,objProvisionalAllocationBean.getInvoiceNo()
							/*acctHeadCode,
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,String.valueOf(iPortSeq),
							acctHeadCode,
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,
							acctHeadCode,
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,
							acctHeadCode,
							objProvisionalAllocationBean.getVoyageCode(),
							sPortCode ,iPortSeq,objProvisionalAllocationBean.getInvoiceNo()*/
							});
					
					
					// ADDED BY SUGAND - RUBY-0053 UQR -PORT Corrected Estimate wrong
				if("IPA STEVEDORING".equalsIgnoreCase(expType)){
						
						double bcAmountIPA = 0.0;
						
						jdbcTemplate.execute(" set datestyle to DMY");
						
						bcAmountIPA = 	jdbcTemplate.queryForObject(
								DisbursementAccountingQueryUtil.getIPAStevedoringCorrectedEstAmt, new Object[] { objProvisionalAllocationBean.getVoyageCode() ,sPortCode,String.valueOf(iPortSeq) },
								Double.class);
						
						provAlloc.setSysBcAmount(bcAmountIPA);
						
					}
					
					// END
					
					
				}else{			 
						rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT1, new Object[] { 	
								acctHeadCode,
								objProvisionalAllocationBean.getVoyageCode(),
								acctHeadCode,
								objProvisionalAllocationBean.getVoyageCode(),objProvisionalAllocationBean.getInvoiceNo()
								});
	
				}
			}
			
			for (Map row : rows) {
				if(row.get("CHARGES")!=null){
					provAlloc.setEstBcAmount(((BigDecimal) row.get("CHARGES")).doubleValue());
				}
//				 else if ((row.get("CHARGES")!=null) && ((!"IPA STEVEDORING".equalsIgnoreCase(expType)) && (sPortCode!="ICT" ||sPortCode!="UQR" || sPortCode!="IQBGT" ))) {
//					 provAlloc.setEstBcAmount(((BigDecimal) row.get("CHARGES")).doubleValue());	
//					}
				 else{
					provAlloc.setEstBcAmount(0.0);
				}
				
				/*if(row.get("IS_APPROVED")!=null){
					objDisbursementInvoiceDtlBeanResult.setIsApproved((String) row.get("IS_APPROVED"));
				}else{
					objDisbursementInvoiceDtlBeanResult.setIsApproved("N");
				}*/
				
				if(provAlloc.getEstBcAmount()<0){
					provAlloc.setEstBcAmount(0.0);
				}
				 
					
			}
			
			
			
			lProvisionalAllocationList.add(provAlloc);
		}
		
		return lProvisionalAllocationList;
	}
	
	/*public DisbursementInvoiceDtlBean getDisbEstAmountOld1(ProvisionalAllocationBean objProvisionalAllocationBean) {
		DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean = new DisbursementInvoiceDtlBean();
		List<ProvisionalAllocationBean> lProvisionalAllocationList = new ArrayList<ProvisionalAllocationBean>();
		try {

			String sPortCode = null,acctHead="%";
			int iPortSeq = 0;
			if (objProvisionalAllocationBean.getPortCode() != null && !objProvisionalAllocationBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objProvisionalAllocationBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			System.out.println("acct head code dist amt: "+objProvisionalAllocationBean.getAcctHeadCode()+"="+objProvisionalAllocationBean.getAgentCode()+"="+objProvisionalAllocationBean.getVoyageCode()+"="+objProvisionalAllocationBean.getPortCode());
			if(objProvisionalAllocationBean.getAcctHeadCode()!=null && !objProvisionalAllocationBean.getAcctHeadCode().trim().isEmpty()){
				acctHead=objProvisionalAllocationBean.getAcctHeadCode();
			}
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ALLOCATED_DISBURSE_AMT, new Object[] { 					
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getAgentCode(),				
					acctHead,objProvisionalAllocationBean.getCompanyCode()});
			double disbamount=0,balanceamt=0,glamount=0,alloctedAmt=0,excessAmt=0,lessamt=0;
			for (Map row : rows1) {
				alloctedAmt=((BigDecimal) row.get("BC_AMOUNT")).doubleValue();
				disbamount=((BigDecimal) row.get("DISB_AMT")).doubleValue();				
				balanceamt=((BigDecimal) row.get("BALANCE_AMT")).doubleValue();				
				System.out.println("alloctedAmt: "+alloctedAmt);
				System.out.println("disbamount: "+disbamount);
				System.out.println("balanceamt: "+balanceamt);
				System.out.println("glamount: "+glamount);
				break;
			}
			double disbamount2=0,balanceamt2=0,glamount2=0,alloctedTotAmt=0;
		
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ALLOCATED_DISBURSE_TOTAL_AMT, new Object[] { 					
						objProvisionalAllocationBean.getVoyageCode(),
						sPortCode,iPortSeq,objProvisionalAllocationBean.getAgentCode(),				
						acctHead,objProvisionalAllocationBean.getCompanyCode()});
			
				for (Map row : rows2) {
					alloctedTotAmt=((BigDecimal) row.get("BC_AMOUNT")).doubleValue();
					excessAmt=((BigDecimal) row.get("EXCESS_AMT")).doubleValue();				
					lessamt=((BigDecimal) row.get("LESS_AMT")).doubleValue();
					System.out.println("disbamount2: "+disbamount2);
					break;
				}
			
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_UNALLOCCATED_LIST, new Object[] { 
					objProvisionalAllocationBean.getAgentCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getMonthOfYear(),
					
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,		
					
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getAgentCode(),"C0001",
					
					acctHead,"C0001",
					
					objProvisionalAllocationBean.getAgentCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getMonthOfYear(),"C0001","EC007"});
			for (Map row : rows) {
				System.out.println("EST AMT: "+row.get("estbcamount"));
				System.out.println("DIS AMT: "+row.get("disbcamount"));
				objDisbursementInvoiceDtlBean.setEstAmount(((BigDecimal) row.get("estbcamount")).doubleValue());
				//	objDisbursementInvoiceDtlBean.setDisbAmount(balanceamt-((BigDecimal) row.get("disbcamount")).doubleValue()-glamount);
				double disbamount1=((BigDecimal) row.get("disbcamount")).doubleValue();
				System.out.println("remaining disb amt: "+disbamount1);
					double remDisbAmt=0,totDisbAmt=0;
					remDisbAmt=(disbamount-alloctedAmt);
					
					if(alloctedAmt>0){
						if(alloctedAmt>=balanceamt){
						System.out.println("iff");
							totDisbAmt=balanceamt;
						}else{
							System.out.println("else iff");
							if(remDisbAmt<balanceamt){
								System.out.println("iff 111");
								totDisbAmt=remDisbAmt+(balanceamt-remDisbAmt);
							}
							if(remDisbAmt>=balanceamt){
								System.out.println("iff 222222");
								totDisbAmt=remDisbAmt+(remDisbAmt-balanceamt);
							}
						}
					}else{
						totDisbAmt=disbamount1;
					}
					if(balanceamt==0 && alloctedAmt>0 ){
						System.out.println("balance amt 0");
						totDisbAmt=disbamount1-disbamount2;
					}
					objDisbursementInvoiceDtlBean.setDisbAmount(totDisbAmt);
					
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceDtlBean;
	}
	*/
/*	public DisbursementInvoiceDtlBean getDisbEstAmountOld(ProvisionalAllocationBean objProvisionalAllocationBean) {
		DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean = new DisbursementInvoiceDtlBean();
		List<ProvisionalAllocationBean> lProvisionalAllocationList = new ArrayList<ProvisionalAllocationBean>();
		try {

			String sPortCode = null,acctHead="%";
			int iPortSeq = 0;
			if (objProvisionalAllocationBean.getPortCode() != null && !objProvisionalAllocationBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objProvisionalAllocationBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			System.out.println("acct head code dist amt: "+objProvisionalAllocationBean.getAcctHeadCode()+"="+objProvisionalAllocationBean.getAgentCode()+"="+objProvisionalAllocationBean.getVoyageCode()+"="+objProvisionalAllocationBean.getPortCode());
			if(objProvisionalAllocationBean.getAcctHeadCode()!=null && !objProvisionalAllocationBean.getAcctHeadCode().trim().isEmpty()){
				acctHead=objProvisionalAllocationBean.getAcctHeadCode();
			}
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ALLOCATED_DISBURSE_AMT, new Object[] { 					
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,objProvisionalAllocationBean.getAgentCode(),				
					acctHead,objProvisionalAllocationBean.getCompanyCode()});
			double disbamount=0,balanceamt=0,glamount=0,alloctedAmt=0,excessAmt=0,lessamt=0;
			for (Map row : rows1) {
				alloctedAmt=((BigDecimal) row.get("BC_AMOUNT")).doubleValue();
				disbamount=((BigDecimal) row.get("DISB_AMT")).doubleValue();				
				balanceamt=((BigDecimal) row.get("BALANCE_AMT")).doubleValue();				
				System.out.println("alloctedAmt: "+alloctedAmt);
				System.out.println("disbamount: "+disbamount);
				System.out.println("balanceamt: "+balanceamt);
				System.out.println("glamount: "+glamount);
				break;
			}
			double disbamount2=0,balanceamt2=0,glamount2=0,alloctedTotAmt=0;
		
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_ALLOCATED_DISBURSE_TOTAL_AMT, new Object[] { 					
						objProvisionalAllocationBean.getVoyageCode(),
						sPortCode,iPortSeq,objProvisionalAllocationBean.getAgentCode(),				
						acctHead,objProvisionalAllocationBean.getCompanyCode()});
			
				for (Map row : rows2) {
					alloctedTotAmt=((BigDecimal) row.get("BC_AMOUNT")).doubleValue();
					excessAmt=((BigDecimal) row.get("EXCESS_AMT")).doubleValue();				
					lessamt=((BigDecimal) row.get("LESS_AMT")).doubleValue();
					System.out.println("disbamount2: "+disbamount2);
					break;
				}
			
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_UNALLOCCATED_LIST, new Object[] { 
					objProvisionalAllocationBean.getAgentCode(),
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,iPortSeq,
					objProvisionalAllocationBean.getVoyageCode(),
					sPortCode,acctHead,objProvisionalAllocationBean.getCompanyCode()});
			for (Map row : rows) {
				System.out.println("EST AMT: "+row.get("estbcamount"));
				System.out.println("DIS AMT: "+row.get("disbcamount"));
				objDisbursementInvoiceDtlBean.setEstAmount(((BigDecimal) row.get("estbcamount")).doubleValue());
				//	objDisbursementInvoiceDtlBean.setDisbAmount(balanceamt-((BigDecimal) row.get("disbcamount")).doubleValue()-glamount);
				double disbamount1=((BigDecimal) row.get("disbcamount")).doubleValue();
				System.out.println("remaining disb amt: "+disbamount1);
					double remDisbAmt=0,totDisbAmt=0;
					remDisbAmt=(disbamount-alloctedAmt);
					
					if(alloctedAmt>0){
						if(alloctedAmt>=balanceamt){
						System.out.println("iff");
							totDisbAmt=balanceamt;
						}else{
							System.out.println("else iff");
							if(remDisbAmt<balanceamt){
								System.out.println("iff 111");
								totDisbAmt=remDisbAmt+(balanceamt-remDisbAmt);
							}
							if(remDisbAmt>=balanceamt){
								System.out.println("iff 222222");
								totDisbAmt=remDisbAmt+(remDisbAmt-balanceamt);
							}
						}
					}else{
						totDisbAmt=disbamount1;
					}
					if(balanceamt==0 && alloctedAmt>0 ){
						System.out.println("balance amt 0");
						totDisbAmt=disbamount1-disbamount2;
					}
					objDisbursementInvoiceDtlBean.setDisbAmount(totDisbAmt);
					
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDisbursementInvoiceDtlBean;
	}
*/
	public boolean prvisionalAllocateInvoice(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			String sInvoice = getInvoiceNo(objDisbursementInvoiceBean.getPuchaseInvoiceDate(), location);
			
			
			// create JV 
			String journalNumber = generateJournalNumber(objDisbursementInvoiceBean.getCompany());
			String sRefNo = getRefernceNo(objDisbursementInvoiceBean.getCompany(), journalNumber);
			
			objDisbursementInvoiceBean.setJvNo(journalNumber);
			objDisbursementInvoiceBean.setRefNo(sRefNo);
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, sCurrentdate,
					"DISBURSEMENT ALLOCATION ", "M001",objDisbursementInvoiceBean.getCompany(), sRefNo, userDetails.getUserId() });
			
			objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
			
			if("".equalsIgnoreCase(objDisbursementInvoiceBean.getCreatedBy()) || objDisbursementInvoiceBean.getCreatedBy() == null){
				objDisbursementInvoiceBean.setCreatedBy(userId);
			}
			
			int iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE,
					new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(),
							objDisbursementInvoiceBean.getCurrency(), objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(),
							objDisbursementInvoiceBean.getPartyInvoiceNo(), objDisbursementInvoiceBean.getPartyInvoiceDate(),
							objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
							objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(),
							AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,journalNumber, userId });

			if (iTemp > 0) {
				
				isSuccess = AllocateInvoiceDetail(objDisbursementInvoiceBean);
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	private boolean savePurchaseInvoiceCreditHeaderProcedureCall(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		boolean isSuccess = false;
		/*Connection conn = null;*/
		/*try {*/
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);			
			objGeneralLedgerProcedureBean.setTransactionNo(objDisbursementInvoiceBean.getPuchaseInvoiceNo());
			
			objGeneralLedgerProcedureBean.setCurrencyCode(objDisbursementInvoiceBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objDisbursementInvoiceBean.getExchangeRate());			
			objGeneralLedgerProcedureBean.setBcAmount(objDisbursementInvoiceBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objDisbursementInvoiceBean.getTcAmount());
			
			objGeneralLedgerProcedureBean.setLedgerDate(objDisbursementInvoiceBean.getPuchaseInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objDisbursementInvoiceBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objDisbursementInvoiceBean.getSupplier());
			objGeneralLedgerProcedureBean.setNarration(objDisbursementInvoiceBean.getDescription());
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(objDisbursementInvoiceBean.getPartyInvoiceDate());
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(objDisbursementInvoiceBean.getPartyInvoiceNo());
			System.out.println("LEDGERdATE::::::::::::::::"+objGeneralLedgerProcedureBean.getLedgerDate());
			System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::"+CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1));
			
//			objGeneralLedgerProcedureBean.setTradeflag(objDisbursementInvoiceBean.isTradeFlag());
			
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());

			jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0, objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(),CommonUtil.DISPLAY_DATE_FORMAT1),
					objGeneralLedgerProcedureBean.getRefNo()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		/*} catch (DataAccessException e) {
			
			isSuccess = false;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}*/

		return isSuccess;
	}
	
	private boolean savePurchaseInvoiceCreditHeaderProcedureCallForMonitoringFee(DisbursementInvoiceBean objDisbursementInvoiceBean,String mdaNo) {
		boolean isSuccess = false;
		/*Connection conn = null;*/
		/*try {*/
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode("20010001");
			objGeneralLedgerProcedureBean.setSubGroupCode("2001");			
			objGeneralLedgerProcedureBean.setTransactionNo(objDisbursementInvoiceBean.getPuchaseInvoiceNo());
			
			objGeneralLedgerProcedureBean.setCurrencyCode(objDisbursementInvoiceBean.getCurrency());
			objGeneralLedgerProcedureBean.setExchangeRate(objDisbursementInvoiceBean.getExchangeRate());			
			objGeneralLedgerProcedureBean.setBcAmount(objDisbursementInvoiceBean.getBcAmount());
			objGeneralLedgerProcedureBean.setTcAmount(objDisbursementInvoiceBean.getTcAmount());
			
			objGeneralLedgerProcedureBean.setLedgerDate(objDisbursementInvoiceBean.getPuchaseInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objDisbursementInvoiceBean.getCompany());
			objGeneralLedgerProcedureBean.setSubAccountCode(objDisbursementInvoiceBean.getSupplier());
			objGeneralLedgerProcedureBean.setNarration(mdaNo + "-Approved-AGENCY MONITORING FEE");
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(objDisbursementInvoiceBean.getPartyInvoiceDate());
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(objDisbursementInvoiceBean.getPartyInvoiceNo());
			System.out.println("LEDGERdATE::::::::::::::::"+objGeneralLedgerProcedureBean.getLedgerDate());
			System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::"+CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1));
			
//			objGeneralLedgerProcedureBean.setTradeflag(objDisbursementInvoiceBean.isTradeFlag());
			
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());

			jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0, objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(),CommonUtil.DISPLAY_DATE_FORMAT1),
					objGeneralLedgerProcedureBean.getRefNo()});
			
			//isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);

		/*} catch (DataAccessException e) {
			
			isSuccess = false;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}*/

		return isSuccess;
	}
	
	public boolean prvisionalAllocateInvoiceDetail(DisbursementInvoiceBean objDisbursementInvoiceBean) {

		try {
			int iCounter=1;
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
			
			
			int iJvDtlCount=1;
			
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				
				String sPortCode = null;
				int iPortSeq = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// save inv detail
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount()});
				iCounter++;

				jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
						new Object[] {sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getVoyageCode()
								});
				
				// creation of JV code continues here
				
				
				
				jdbcTemplate.update(
						DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objDisbursementInvoiceBean.getJvNo(), objDisbursementInvoiceDtlBean.getAccountHeadCode(), "USD", 1.0,
								objDisbursementInvoiceDtlBean.getBcAmount(), 0, "DISBURSEMET ALLOCATION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
								objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4), objDisbursementInvoiceDtlBean.getBcAmount(), 0, iJvDtlCount, null, null, sPortCode, null, null,
								null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
				iJvDtlCount++;
				
				jdbcTemplate.update(
						DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objDisbursementInvoiceBean.getJvNo(), AccountsConstants.TRADE_CREDITORS_AH, "USD", 1.0,
								0,objDisbursementInvoiceDtlBean.getBcAmount(), "DISBURSEMET ALLOCATION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
								AccountsConstants.TRADE_CREDITORS_SG, 0,objDisbursementInvoiceDtlBean.getBcAmount(),  iJvDtlCount, objDisbursementInvoiceBean.getSupplier(), null, sPortCode, null, null,
								null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
				iJvDtlCount++;
				
				if(objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getEstAmount();
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
									dAmount, 0, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq, objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
									0,dAmount, "SHORT PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
				}else if(objDisbursementInvoiceDtlBean.getEstAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
									dAmount, 0, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
					
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.PORT_DUES, "USD", 1.0,
									0,dAmount, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
									AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
					iJvDtlCount++;
				}
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}
	
	
	
	
	
	
	@Override
	public boolean allocateProvisionalInvoice(ProvisionalAllocationBean objProvisionalAllocationBean){
			boolean isSuccess = false;
			try {
				System.out.println("Alloc Type="+objProvisionalAllocationBean.getProvisionalList().get(0).isAllocType());
				String sPortCode = null;
				int iPortSeq = 0;
				if (objProvisionalAllocationBean.getPortCode() != null && !objProvisionalAllocationBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objProvisionalAllocationBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				// create JV 
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String journalNumber = generateJournalNumber(objProvisionalAllocationBean.getCompanyCode());
				String sRefNo = getRefernceNo(objProvisionalAllocationBean.getCompanyCode(), journalNumber);
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = sdf.format(new Date());
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, sCurrentdate,
						"DISBURSEMENT ALLOCATION ", "M001", objProvisionalAllocationBean.getCompanyCode(), sRefNo, userDetails.getUserId() });
				
				List<ProvisionalAllocationDtlBean> provisionallocDtlList = new ArrayList<>();
				if (objProvisionalAllocationBean.getProvisionalList() != null && objProvisionalAllocationBean.getProvisionalList().size() > 0) {
					provisionallocDtlList.addAll(objProvisionalAllocationBean.getProvisionalList());
				}
				/*if (objProvisionalAllocationBean.getOtherProvisionalList() != null && objProvisionalAllocationBean.getOtherProvisionalList().size() > 0) {
					provisionallocDtlList.addAll(objProvisionalAllocationBean.getOtherProvisionalList());
				}*/
				for(ProvisionalAllocationDtlBean provAllocObj:objProvisionalAllocationBean.getProvisionalList())
				{
					System.out.println("acct head code: "+provAllocObj.getAcctHeadCode());
					provAllocObj.setVoyageCode(objProvisionalAllocationBean.getVoyageCode());
					provAllocObj.setAgentCode(objProvisionalAllocationBean.getAgentCode());
					provAllocObj.setCompanyCode(objProvisionalAllocationBean.getCompanyCode());
				int iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_DIS_PROVIOSNAL_ALLOCATION,
						new Object[] { 
						provAllocObj.getAcctHeadCode(),
						provAllocObj.getExpensecode(),
						provAllocObj.getEstTcAmount(),
						provAllocObj.getEstBcAmount(),
						provAllocObj.getApprovedTcAmount(),
						provAllocObj.getApprovedBcAmount(),
						provAllocObj.getRemarks(),
						sPortCode,
						provAllocObj.getVoyageCode(),
						iPortSeq,
						provAllocObj.getAgentCode(),
						provAllocObj.getCompanyCode(),											
						journalNumber,provAllocObj.getBalanceAmount(),"USD",1});

				if (iTemp > 0) {
					isSuccess = true;
					//  approve disbursement detail
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_DISBURSEMENT_DTL,
							new Object[] {
							sPortCode,iPortSeq,
							provAllocObj.getExpensecode(),
							provAllocObj.getVoyageCode()
					});
					// approve estimation detail
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
							new Object[] {
							sPortCode,iPortSeq,
							provAllocObj.getExpensecode(),
							provAllocObj.getVoyageCode()
					});
					
					int iJvDtlCount=1;
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, provAllocObj.getAcctHeadCode(), "USD", 1.0,
									provAllocObj.getDisBcAmount(), 0, "DISBURSEMET ALLOCATION", null, provAllocObj.getVoyageCode(), null, null,
									provAllocObj.getAcctHeadCode().substring(0, 4), provAllocObj.getDisBcAmount(), 0, iJvDtlCount, null, null, sPortCode, null, null,
									null, null, null, provAllocObj.getCompanyCode(), null, null, null, null, sRefNo });
					iJvDtlCount++;
					
					jdbcTemplate.update(
							DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
							new Object[] { journalNumber, AccountsConstants.TRADE_CREDITORS_AH, "USD", 1.0,
									0,provAllocObj.getDisBcAmount(), "DISBURSEMET ALLOCATION", null, provAllocObj.getVoyageCode(), null, null,
									AccountsConstants.TRADE_CREDITORS_SG, 0,provAllocObj.getDisBcAmount(),  iJvDtlCount, provAllocObj.getAgentCode(), null, sPortCode, null, null,
									null, null, null, provAllocObj.getCompanyCode(), null, null, null, null, sRefNo });
					iJvDtlCount++;
					String allocType="";
					if(provAllocObj.isAllocType()){
						allocType="P";
					}else {
						allocType="A";
					}
					
					

					if("P".equals(allocType) && provAllocObj.getBalanceAmount()>0){
//harsha
					/*	double dAmount = provAllocObj.getDisBcAmount()-provAllocObj.getApprovedBcAmount();
						if(dAmount>provAllocObj.getBalanceAmount()){
							dAmount=dAmount-provAllocObj.getBalanceAmount();
							if(dAmount>0){
								jdbcTemplate.update(
										DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
										new Object[] {  journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
												dAmount, 0, "EXCESS PROVISION", null, provAllocObj.getVoyageCode(), null, null,
												AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
												null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq,  sRefNo});
								iJvDtlCount++;
								
								jdbcTemplate.update(
										DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
										new Object[] {  journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
												0,dAmount, "EXCESS PROVISION", null, provAllocObj.getVoyageCode(), null, null,
												AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
												null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq,  sRefNo });
								iJvDtlCount++;
								}
						}
						 dAmount = provAllocObj.getDisBcAmount()-provAllocObj.getApprovedBcAmount();
						if(dAmount<provAllocObj.getBalanceAmount()){
							 dAmount = provAllocObj.getBalanceAmount()-(provAllocObj.getDisBcAmount()-provAllocObj.getApprovedBcAmount());
							//dAmount=provAllocObj.getBalanceAmount()+dAmount;
							 jdbcTemplate.update(
										DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
										new Object[] {  journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
												dAmount, 0, "SHORT PROVISION", null, provAllocObj.getVoyageCode(), null, null,
												AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
												null, null, null,provAllocObj.getCompanyCode(), null, null, null, iPortSeq, sRefNo });
								iJvDtlCount++;
								
								jdbcTemplate.update(
										DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
										new Object[] {  journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
												0,dAmount, "SHORT PROVISION", null, provAllocObj.getVoyageCode(), null, null,
												AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
												null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq,  sRefNo });
								iJvDtlCount++;
						}
						System.out.println("P: "+dAmount);
					//harsha	
					*/}
					if("A".equals(allocType)){
					
					if(provAllocObj.getDisBcAmount() < provAllocObj.getApprovedBcAmount()){
						double dAmount = provAllocObj.getApprovedBcAmount()-provAllocObj.getDisBcAmount();
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
										dAmount, 0, "SHORT PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq, sRefNo});
						iJvDtlCount++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										0,dAmount, "SHORT PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq,  sRefNo});
						iJvDtlCount++;
						
					}else if(provAllocObj.getDisBcAmount() > provAllocObj.getApprovedBcAmount()){
						double dAmount = provAllocObj.getDisBcAmount()-provAllocObj.getApprovedBcAmount();
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										dAmount, 0, "EXCESS PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq,  sRefNo });
						iJvDtlCount++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] {  journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
										0,dAmount, "EXCESS PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, iPortSeq,  sRefNo });
						iJvDtlCount++;
					}
					}
					
					
					
					/*
					if(allocType.equals("A")){
					if(provAllocObj.getEstBcAmount() < provAllocObj.getDisBcAmount()){
						double dAmount = provAllocObj.getDisBcAmount()-provAllocObj.getEstBcAmount();
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
										dAmount, 0, "SHORT PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, null, sRefNo });
						iJvDtlCount++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										0,dAmount, "SHORT PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, null, sRefNo });
						iJvDtlCount++;
						
					}else if(provAllocObj.getEstBcAmount() > provAllocObj.getDisBcAmount()){
						double dAmount = provAllocObj.getEstBcAmount() - provAllocObj.getDisBcAmount();
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
										dAmount, 0, "EXCESS PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, null, sRefNo });
						iJvDtlCount++;
						
						jdbcTemplate.update(
								DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, AccountsConstants.PORT_DUES, "USD", 1.0,
										0,dAmount, "EXCESS PROVISION", null, provAllocObj.getVoyageCode(), null, null,
										AccountsConstants.PORT_DUES.substring(0, 4), 0,dAmount,  iJvDtlCount, null, null, sPortCode, null, null,
										null, null, null, provAllocObj.getCompanyCode(), null, null, null, null, sRefNo });
						iJvDtlCount++;
					}
					}*/
				}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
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
				sJVYearWithLike = sLocnName+"MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName+"MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN,
						new Object[] { sJVYear,sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "mJVPR" + sCurrentYear;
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
	
	public String generateJournalNumberOracle(String sCompanyCode) {
System.out.println("companyCode="+sCompanyCode);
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
				sJVYearWithLike = sLocnName+"JVPR" + sCurrentYear + "%";
				sJVYear = sLocnName+"JVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_JOURNAL_NO_PROV_SIN,
						new Object[] { sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "JVPR" + sCurrentYear + "%";
				sJVYear = "JVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_JOURNAL_PROV_NO,
						new Object[] { sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	public List<ProvisionalAllocationBean> getSavedAllocationListOld() {
		List<ProvisionalAllocationBean> lProvisionalAllocationList = new ArrayList<>();
		try {
				lProvisionalAllocationList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_SAVED_ALLOCATED_LIST,
					new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lProvisionalAllocationList;
	}


	@Override
	public List<DisbursementInvoiceBean> getMonthlyDisbursementList(String agentCode) {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<DisbursementInvoiceBean> lDisbursementInvoiceList1 = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_MONTHLY_DISBURSEMENT_LIST,new Object[] {userDetails.getUserId(), agentCode },
					new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
			 for(DisbursementInvoiceBean disObj:lDisbursementInvoiceList1){
					int count= jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_MONTHLY_STATUS,
								new Object[] {disObj.getSupplier(),disObj.getMonthOfYear()  },Integer.class);
					if(count>0){
						disObj.setStatus("Pending");
					}else{
						disObj.setStatus("Approved");
					}
				
					lDisbursementInvoiceList.add(disObj);
				 }
		
			
		} catch (DataAccessException e) {
		}
		return lDisbursementInvoiceList;

	}
	
	@Override
	public List<DisbursementInvoiceBean> getAgentDisbList() {
		List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<DisbursementInvoiceBean> lDisbursementInvoiceList1 = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_AGENT_DISBURSEMENT_LIST,new Object[] { userDetails.getUserId() },
					new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
			 
			 for(DisbursementInvoiceBean disObj:lDisbursementInvoiceList1){
					int count= jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_AGENT_STATUS,
								new Object[] {disObj.getSupplier() },Integer.class);
					if(count>0){
						disObj.setStatus("Pending");
					}else{
						disObj.setStatus("Approved");
					}
				System.out.println(disObj.getStatus()+": "+disObj.getSupplierName());
					lDisbursementInvoiceList.add(disObj);
				 }
			 auditLogDao.auditLogForInsertList(new Object(), "F0378", "", "LIST");
			// System.out.println(lDisbursementInvoiceList.get(1).getStatus()+": "+lDisbursementInvoiceList.get(1).getSupplierName());
		} catch (DataAccessException e) {
		}
		return lDisbursementInvoiceList;

	}

	
	@Override
	public DisbursementInvoiceResultBean getMonthlyDisbursementVoyageList(String agent,String month) {
		List<DisbursementAccountingBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean disbResultBean=new DisbursementInvoiceResultBean();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			//new Object[] { agent },
			System.out.println(agent+"==="+month);
			List<DisbursementAccountingBean> lDisbursementInvoiceList1 = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_MONTHLY_DISB_VOYAGE_WISE_LIST,new Object[] { userDetails.getUserId(),agent,month },
						new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			 for(DisbursementAccountingBean disObj:lDisbursementInvoiceList1){
				 
				String query ="", query1 = " and hdr.description like '%"+disObj.getMonthOfYear()+"%'  order by hdr.invoice_no";
					
				int count= jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS,
							new Object[] {disObj.getSupplierCode(),
						 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()  },Integer.class);
				if(count>0){
					int pendingCount= jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_PENDING_STATUS,
							new Object[] {disObj.getSupplierCode(),
						 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()  },Integer.class);
					if(pendingCount>0)
						disObj.setStatus("Pending");
					else
						disObj.setStatus("Rejected");
				}else{
					int draftcount= jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DIS_ALLOC_STATUS_DRAFT,
							new Object[] {disObj.getSupplierCode(),
						 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()  },Integer.class);
					if(draftcount>0){
					disObj.setStatus("Draft");
					
					query = DisbursementInvoiceQueryUtil.GET_PDA_NO +""+query1;
					
					//CODE ADDED ON 24 OCT 2016
					List<SelectivityBean> invoicedftList = jdbcTemplate.query(query, new Object[] { 					
							disObj.getSupplierCode(),disObj.getVoyageNo(),
							disObj.getPortCode(),disObj.getSupplierCode(),
							 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()
							},new BeanPropertyRowMapper<>(SelectivityBean.class));
					disObj.setInvoicedftList(invoicedftList); 
					System.out.println(disObj.getSupplierCode() + " " +disObj.getVoyageNo() + " " +disObj.getPortCode()+" "+disObj.getMonthOfYear());
					//lDisbursementInvoiceList.add(disObj);
					//CODE ADDED ON 24 OCT 2016 - END
					
					}else if(draftcount == 0) {
						
						query = DisbursementInvoiceQueryUtil.GET_PDA_NO +""+query1;
						
						List<SelectivityBean> invoicedftList = jdbcTemplate.query(query, new Object[] { 					
								disObj.getSupplierCode(),disObj.getVoyageNo(),
								disObj.getPortCode(),disObj.getSupplierCode(),
								 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()
								},new BeanPropertyRowMapper<>(SelectivityBean.class));
						disObj.setInvoicedftList(invoicedftList); 
						if(invoicedftList.size() > 0)
							disObj.setStatus("Draft");
						else
							disObj.setStatus("Approved");
						
					}else{
						disObj.setStatus("Approved");
					}					
					
				}
				System.out.println("DA:******"+DisbursementInvoiceQueryUtil.GET_EST_AMT_ACCTHEAD_ALL);
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_EST_AMT_ACCTHEAD_ALL, new Object[] { 					
						disObj.getVoyageNo(),
						disObj.getPortCode(),disObj.getSupplierCode(),
						 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()
						});
				for (Map row : rows) {
					if(row.get("CHARGES")!=null){
						disObj.setEstimateAmt(((BigDecimal) row.get("CHARGES")).doubleValue());
					}else{
						disObj.setEstimateAmt(0.0);
					}
				}
				
				query = DisbursementInvoiceQueryUtil.GET_PIA_NO +""+query1;
				
				List<SelectivityBean> invoiceList = jdbcTemplate.query(query, new Object[] { 					
						disObj.getSupplierCode(),disObj.getVoyageNo(),
						disObj.getPortCode(),disObj.getSupplierCode(),
						 disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear()
						},new BeanPropertyRowMapper<>(SelectivityBean.class));
				disObj.setInvoiceList(invoiceList);
				String disbursementCode = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDisbursementCode, String.class, disObj.getSupplierCode(),disObj.getVoyageNo(),disObj.getPortCode(),disObj.getMonthOfYear());
				disObj.setFiles(DisbursementAccountingDAOImpl.fetchFileName(disbursementCode));
				lDisbursementInvoiceList.add(disObj);
			 }
			 
			 disbResultBean.setlDisbursementAccountingBeanList(lDisbursementInvoiceList);
			 
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return disbResultBean;

	}
	
	
	@Override
	public DisbursementInvoiceResultBean getEstAmtList(String acctHdCode,String voyage) {
		List<DisbursementAccountingBean> lDisbursementInvoiceList = new ArrayList<>();
		DisbursementInvoiceResultBean disbResultBean=new DisbursementInvoiceResultBean();
		try {
			lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_EST_AMT_ACCTHEAD_DTL, new Object[] { voyage, acctHdCode }, new BeanPropertyRowMapper<>(DisbursementAccountingBean.class));
			disbResultBean.setlDisbursementAccountingBeanList(lDisbursementInvoiceList);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return disbResultBean;

	}

	@Override
	public PrintPurchaseInvoiceBean getPurchaseInvoiceForView(String sInvoiceNo) {
		PrintPurchaseInvoiceBean objPurchaseInvoiceBean = null;
		List<PurchaseInvoiceDetailBean> lPINDetList = new ArrayList<>();
		try {
			objPurchaseInvoiceBean = new PrintPurchaseInvoiceBean();
			
			if (!sInvoiceNo.contains("GPDA") && !sInvoiceNo.contains("SIGPDA")) {

				objPurchaseInvoiceBean = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_INVOICE_HDR_VIEW, new Object[] { sInvoiceNo },
						new BeanPropertyRowMapper<>(PrintPurchaseInvoiceBean.class));

				lPINDetList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_INVOICE_DTL_VIEW, new Object[] { sInvoiceNo },
						new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));

			} else {

				objPurchaseInvoiceBean = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_INVOICE_HDR_DRAFT_VIEW, new Object[] { sInvoiceNo },
						new BeanPropertyRowMapper<>(PrintPurchaseInvoiceBean.class));

				lPINDetList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_INVOICE_DTL_DRAFT_VIEW, new Object[] { sInvoiceNo },
						new BeanPropertyRowMapper<>(PurchaseInvoiceDetailBean.class));

			}
			
			double dTcAmountDtl = 0.0, dBcAmountDtl = 0.0;
			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : lPINDetList) {
				dTcAmountDtl = dTcAmountDtl + objPurchaseInvoiceDetailBean.getTcAmount();
				dBcAmountDtl = dBcAmountDtl + objPurchaseInvoiceDetailBean.getBcAmount();

			}
			objPurchaseInvoiceBean.setPurchaseInvoiceDetail(lPINDetList);

			objPurchaseInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalTCamount(), "(TC Amount)"));
			objPurchaseInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objPurchaseInvoiceBean.getTotalBCamount(), "(BC Amount)"));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPurchaseInvoiceBean;
	}
	
	@Override
	public DisbursementInvoiceResultBean approveMonitoringFee(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		DisbursementInvoiceResultBean resultBean=new DisbursementInvoiceResultBean();
		boolean isSuccess = false, tradeFlag = false;
		try {
            String sInvoice = null;
            String userId = "";
            int iCounter=1, iCounter1 = 1;
            boolean estimateVoyageCheck = false;
            StringBuilder sb = new StringBuilder();
            
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();
            
            // ADDED BY SUNDAR FOR VOYAGE ESTIMATES CHECK (Accr Agency Monitoring Fee _ Recon _ Jan-25)
			
			for (DisbursementInvoiceBean objDisbursementInvoiceBean2 : objDisbursementInvoiceBean.getAmfSplitup()) {

				int count = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_ESTIMATES_APPROVE_COUNT,
						Integer.class, objDisbursementInvoiceBean2.getVoyage(), objDisbursementInvoiceBean2.getPort(),
						objDisbursementInvoiceBean2.getPortSeq());

				if (count == 0) {
					sb.append(iCounter1 + "." + objDisbursementInvoiceBean2.getVoyage() + ", "
							+ objDisbursementInvoiceBean2.getPort() + ", " + objDisbursementInvoiceBean2.getPortSeq() + "\n");
					iCounter1++;
					estimateVoyageCheck = true;
				}

			}

			if (estimateVoyageCheck) {

				resultBean.setSuccess(false);
				resultBean.setMessage(sb.toString());
				return resultBean;

			} else {
			
			// END
			
			objDisbursementInvoiceBean.setPartyInvoiceDate(objDisbursementInvoiceBean.getMonDate());
			objDisbursementInvoiceBean.setCurrency("USD");
			objDisbursementInvoiceBean.setExchangeRate(1.0);
			objDisbursementInvoiceBean.setPuchaseInvoiceDate(objDisbursementInvoiceBean.getMonDate());
			objDisbursementInvoiceBean.setCreatedBy(userId);
			
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			
			sInvoice = getInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6), location);
			
			objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
			
			String arr[] = objDisbursementInvoiceBean.getDescription().split("-");
			String mdaNo = arr[0];
			
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE,
					new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
							objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(), objDisbursementInvoiceBean.getPartyInvoiceNo(),
							objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
							objDisbursementInvoiceBean.getCompany(), mdaNo + "-Approved-AGENCY MONITORING FEE", "20010001",
							"2001", null, userId });
			
			savePurchaseInvoiceCreditHeaderProcedureCallForMonitoringFee(objDisbursementInvoiceBean,mdaNo);
			
			for (DisbursementInvoiceBean objDisbursementInvoiceBean1 : objDisbursementInvoiceBean.getAmfSplitup()) {
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								"20050031",
								objDisbursementInvoiceBean.getCurrency(),
								objDisbursementInvoiceBean.getExchangeRate(),
								objDisbursementInvoiceBean1.getTotalTues(),
								objDisbursementInvoiceBean1.getTotalTues(),
								objDisbursementInvoiceBean1.getVoyage(), objDisbursementInvoiceBean1.getPort(),objDisbursementInvoiceBean1.getPortSeq(),
								objDisbursementInvoiceBean1.getTotalTues(),
								iCounter,
								objDisbursementInvoiceBean.getCompany(),
								"A","2005",
								mdaNo + "-Approved-AGENCY MONITORING FEE",objDisbursementInvoiceBean.getRemarks(),null,objDisbursementInvoiceBean1.getTotalTues(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceBean1.getTotalTues()});
				
			}
			
			// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
			
			if(objDisbursementInvoiceBean.getCompany().trim().equalsIgnoreCase("C0028")) {
				tradeFlag = true;
			}

			if(tradeFlag) {
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
			}
						
			// END
			
				isSuccess=true;
				resultBean.setCode(sInvoice);
			
			
			
			resultBean.setSuccess(isSuccess);
			
		 }		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public DisbursementInvoiceResultBean saveDisAllocation(ProvisionalAllocationBean provAllocBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DisbursementInvoiceResultBean resultBean=new DisbursementInvoiceResultBean();
		boolean isSuccess = false;
		try {
			
			String sPortCode = null;
			int iPortSeq = 0;
			if (provAllocBean.getPortCode() != null && !provAllocBean.getPortCode().trim().isEmpty()) {
				String portArr[] = provAllocBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			
			String temp = "";
			for(ProvisionalAllocationDtlBean provAllocDtl: provAllocBean.getProvisionalList()){
				if( provAllocDtl.isSelect() && provAllocDtl.getApprovedBcAmount()!=0){
					
					temp+=provAllocDtl.getExpenseName()+"/";
					//sb.append("Best Regards" + "\n\n");
					
				}
				
			}
					
			StringBuffer sb1= new StringBuffer(temp);  
			sb1.deleteCharAt(sb1.length()-1);
			
			
			
			String daCode  = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.DA_CODE,String.class,provAllocBean.getAgentCode(),
					provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear()  );
		
			System.out.println("Save disbursement alloc date: "+provAllocBean.getDisDate()+" : "+provAllocBean.getMonthOfYear());
			
			System.out.println("Approve Disbursement Voyage: "+provAllocBean.getVoyageCode());

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		//	String sCurrentdate = sdf.format(new Date());
			DisbursementInvoiceBean objDisbursementInvoiceBean=new DisbursementInvoiceBean();
			provAllocBean.setCompanyCode(provAllocBean.getCompanyCode());
			objDisbursementInvoiceBean.setPartyInvoiceNo(provAllocBean.getVoyageCode());
			objDisbursementInvoiceBean.setPartyInvoiceDate(provAllocBean.getDisDate());
			objDisbursementInvoiceBean.setCompany(provAllocBean.getCompanyCode());
			objDisbursementInvoiceBean.setSupplier(provAllocBean.getAgentCode());
			objDisbursementInvoiceBean.setCurrency(provAllocBean.getCurrency());
			objDisbursementInvoiceBean.setExchangeRate((provAllocBean.getApprovedTcAmtTotal()/provAllocBean.getApprovedBcAmtTotal()));
			objDisbursementInvoiceBean.setPuchaseInvoiceDate(provAllocBean.getDisDate());
			objDisbursementInvoiceBean.setCompany(provAllocBean.getCompanyCode());
			objDisbursementInvoiceBean.setTcAmount(provAllocBean.getApprovedTcAmtTotal());
			objDisbursementInvoiceBean.setBcAmount(provAllocBean.getApprovedBcAmtTotal());
			objDisbursementInvoiceBean.setCompany(provAllocBean.getCompanyCode());
	//		objDisbursementInvoiceBean.setDescription("DPA FOR "+provAllocBean.getMonthOfYear()+" "+provAllocBean.getVoyageCode()+" "+provAllocBean.getPortCode());
			objDisbursementInvoiceBean.setDescription("DA Approval("+daCode+") - "+sb1+" "+provAllocBean.getVoyageCode()+" "+provAllocBean.getPortCode()+" for "+provAllocBean.getMonthOfYear());
			objDisbursementInvoiceBean.setShortProvision(provAllocBean.isShortProvision());
			objDisbursementInvoiceBean.setExcessProvision(provAllocBean.isExcessProvision());
			objDisbursementInvoiceBean.setVoyageCode(provAllocBean.getVoyageCode());
			String status="A";
			
			List<DisbursementInvoiceDtlBean> disbInvDtlBeanList = new ArrayList<>();
			for(ProvisionalAllocationDtlBean provAllocDtl: provAllocBean.getProvisionalList()){
				System.out.println("Save dist Exchange: "+provAllocDtl.getExchangeRate());
					
				if( provAllocDtl.isSelect() && provAllocDtl.getApprovedBcAmount()!=0){
					DisbursementInvoiceDtlBean disbInvDtlBean=new DisbursementInvoiceDtlBean();
					disbInvDtlBean.setAccountHeadCode(provAllocDtl.getAcctHeadCode());
					disbInvDtlBean.setCurrency(provAllocBean.getCurrency());
					disbInvDtlBean.setExchangeRate(provAllocDtl.getExchangeRate());
					disbInvDtlBean.setTcAmount(provAllocDtl.getApprovedTcAmount());
					disbInvDtlBean.setBcAmount(provAllocDtl.getApprovedBcAmount());
					disbInvDtlBean.setBalanceAmount(provAllocDtl.getBalanceAmount());
					disbInvDtlBean.setVoyageCode(provAllocBean.getVoyageCode());
					disbInvDtlBean.setPortCode(provAllocBean.getPortCode());
					disbInvDtlBean.setEstAmount(provAllocDtl.getEstBcAmount());
					disbInvDtlBean.setStatus((provAllocDtl.isAllocType()?"P":"A"));
					disbInvDtlBean.setCompanyCode(provAllocBean.getCompanyCode());
					disbInvDtlBean.setBalanceToKeptAmount(provAllocDtl.getBalanceToKeptAmount());
					disbInvDtlBean.setRemarks(provAllocDtl.getRemarks());
					disbInvDtlBean.setPortChargeList(provAllocDtl.getPortChargeList());
					disbInvDtlBean.setAgencyChargeList(provAllocDtl.getAgencyChargeList());
					disbInvDtlBean.setOtherChargeList(provAllocDtl.getOtherChargeList());
					disbInvDtlBean.setThcChargeList(provAllocDtl.getThcChargeList());
					disbInvDtlBean.setTsthcChargeList(provAllocDtl.getTsthcChargeList());
					disbInvDtlBean.setSysBcAmount(provAllocDtl.getSysBcAmount());

					disbInvDtlBeanList.add(disbInvDtlBean);
					if(provAllocBean.getCompanyCode().equals("C0003"))
						if(provAllocDtl.getExpenseName().equals("CONTAINER RELATED EXPENSES") || provAllocDtl.getExpenseName().equals("OTHER EXPENSES APPROVED BY PRINCIPAL") || provAllocDtl.getExpenseName().equals("TRANSHIPMENT CHARGES IMPORT/EXPORT")){
							objDisbursementInvoiceBean.setExcessProvision(true);
						}
				}
			}
		
			
			objDisbursementInvoiceBean.setPurchaseInvoiceDetail(disbInvDtlBeanList);
			
			boolean validExg = chkExchnageRate(objDisbursementInvoiceBean);
			
			if(validExg){
				
				String sInvoice=allocateDisbInvoice(objDisbursementInvoiceBean,"Disbursement_Provisional");
				
				if (!sPortCode.equalsIgnoreCase("") && iPortSeq > 0 && !objDisbursementInvoiceBean.getVoyageCode().equalsIgnoreCase(null)) {
					
					String disbursementNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_NO,
							new Object[] { objDisbursementInvoiceBean.getVoyageCode().trim(), sPortCode.trim(), iPortSeq }, String.class);
					
					if (!disbursementNo.equalsIgnoreCase("") && !disbursementNo.equalsIgnoreCase(null)) {
						resultBean.setDisbursementCode(disbursementNo);
					}
					
				}
				
				
				//if(objDisbursementInvoiceBean.isShortProvision() || objDisbursementInvoiceBean.isExcessProvision()){
				
				if(sInvoice.contains("PDA")){
					status="DS";
				}
				
				/*String sPortCode = null;
				
				
				int iPortSeq = 0;
				if (provAllocBean.getPortCode() != null && !provAllocBean.getPortCode().trim().isEmpty()) {
					String portArr[] = provAllocBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}*/
				
				for(ProvisionalAllocationDtlBean provAllocDtl: provAllocBean.getProvisionalList()){				
					if( (provAllocDtl.isSelect() && provAllocDtl.getApprovedBcAmount()!=0) || ( provAllocDtl.isSelect() && "60040001".equalsIgnoreCase(provAllocDtl.getAcctHeadCode()))){	
						
				
						
						int count  = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.checkOtherExpenses,Integer.class,provAllocBean.getAgentCode(),provAllocDtl.getAcctHeadCode(),provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear());
						if(count==0)
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.updateOtherExpenses, provAllocDtl.getAcctHeadCode(), provAllocDtl.getExpenseName(), provAllocBean.getAgentCode(), provAllocBean.getVoyageCode(), sPortCode, iPortSeq, provAllocBean.getMonthOfYear());
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DIS_DTL_STATUS,
								new Object[] {status,provAllocBean.getAgentCode(),provAllocDtl.getAcctHeadCode(),
								provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear()  });
					
				}
				}
			
				isSuccess=true;
				resultBean.setCode(sInvoice);
			}
			
			
			resultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	
	public String allocateDisbInvoice(DisbursementInvoiceBean objDisbursementInvoiceBean,String approvalScreen) {
		System.out.println("Approve Disbursement Voyage: "+objDisbursementInvoiceBean.getVoyageCode());

		String userId = "";
		if(objDisbursementInvoiceBean.getUserId() != null){
			if(!"".equalsIgnoreCase(objDisbursementInvoiceBean.getUserId())){
				userId = objDisbursementInvoiceBean.getUserId();
			}
		}else{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();
		}
		boolean isEstAmt = false;
		boolean isSuccess = false;
		boolean partialAlloc = false;
		String sInvoice="";
		String sPortCode = "";
		int iPortSeq = 0;
		/*try {*/
		
		for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : objDisbursementInvoiceBean.getPurchaseInvoiceDetail()) {
			if("P".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getStatus()) && approvalScreen.equals("Disbursement_Provisional")){
				partialAlloc =true;
				break;
			}
		}
			
			boolean isShortProv = objDisbursementInvoiceBean.isShortProvision();
			boolean isExcessProv = objDisbursementInvoiceBean.isExcessProvision();
			
			System.out.println("Short provision : "+objDisbursementInvoiceBean.isShortProvision());
			
			
			if(!approvalScreen.equalsIgnoreCase("Voyage_Provisional")){
			
           for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : objDisbursementInvoiceBean.getPurchaseInvoiceDetail()) {
        	   
        	if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
				String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			
			boolean auditchk=true;
			boolean overtimechk=true;
			
			if(objDisbursementInvoiceDtlBean.getOtherChargeList()!=null){
			
			for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {
				isEstAmt = true;
				if(obj.isSelect() && !obj.getChargeType().equalsIgnoreCase("Audit Fee")){
					
					auditchk=false;
					
					
				}else if(obj.isSelect() && !obj.getChargeType().equalsIgnoreCase("Overtime")){
					
				    overtimechk=false;
				}
			}
			

			
								for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {
									isEstAmt = true;
									if(obj.isSelect()){
										
										
								if(sPortCode.matches("NSICT|BMCT|GTI|IJNPT|NSIGT")){
									
									if(auditchk){
										
									if(obj.getChargeType().equalsIgnoreCase("Audit Fee")){
										
										
										if(objDisbursementInvoiceDtlBean.getBcAmount()<=14){
											
											isShortProv=false;
											isExcessProv=false;
											partialAlloc=false;
											
										}
										
									}}
										}
									
										
								     if(sPortCode.matches("SAGT|CICT|JCT")){
											if(overtimechk){
									if(obj.getChargeType().equalsIgnoreCase("Overtime")){
										
                                    if(objDisbursementInvoiceDtlBean.getBcAmount()<=300){
											
											isShortProv=false;
											isExcessProv=false;
											partialAlloc=false;
											
										}
										
									}
									
										}
										}
										
										
									}
									
								}
							}}
           
           // JEA tug Charges check
           
           for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : objDisbursementInvoiceBean.getPurchaseInvoiceDetail()) {
        	   
          	if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
  				String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
  				iPortSeq = Integer.parseInt(portArr[0].trim());
  				sPortCode = portArr[1];
  			}
  			
  			boolean tugchk=true;
  		
  			
  			if(objDisbursementInvoiceDtlBean.getPortChargeList()!=null){
  			for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
  				isEstAmt = true;
  				if(obj.isSelect() && !obj.getChargeType().equalsIgnoreCase("TUG USAGE CHRGS")){
  					
  					tugchk=false;
  					
  					
  				}
  			}
  								for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
  									
  									if(obj.isSelect()){
  										
  										
  								if(sPortCode.contains("JEA")){
  									double convAEDAmount = 0.0;
  									double diffAmount = 0.0;
  									
  									if(tugchk){
  										
  									if(obj.getChargeType().equalsIgnoreCase("TUG USAGE CHRGS")){
  										//if(objDisbursementInvoiceDtlBean.getCurrency().equalsIgnoreCase("AED")){
  											convAEDAmount = objDisbursementInvoiceDtlBean.getSysBcAmount()*objDisbursementInvoiceDtlBean.getExchangeRate();
  										//}
  										
  										diffAmount = convAEDAmount - objDisbursementInvoiceDtlBean.getTcAmount();
  										
  										diffAmount = Math.abs(diffAmount);
  										
  										
  										if(diffAmount<=8410){
  											
  											isShortProv=false;
  											isExcessProv=false;
  											partialAlloc=false;
  											
  										}
  										
  									}}
  										}
  										
  									}
  									
  								}
  							}}
           
           // End jea tug charges check
			
	}
			
			// ADDED BY SUGAND
			
			if(objDisbursementInvoiceBean.getBcAmount()<=100 && isEstAmt){
				isShortProv=false;
				isExcessProv=false;
				partialAlloc=false;
			}
			
			// END
			
			if("".equalsIgnoreCase(objDisbursementInvoiceBean.getCreatedBy()) || objDisbursementInvoiceBean.getCreatedBy() == null){
				objDisbursementInvoiceBean.setCreatedBy(userId);
			}
			
			int documentCount = 0;
			String disbursementNo = "";
			
			if(!isShortProv && !isExcessProv && !partialAlloc){
				
				String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
				//objDisbursementInvoiceBean.getPuchaseInvoiceDate();//anandh
				//sInvoice = getInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)), location);
				sInvoice = getInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6), location);
				
				objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice);
				if("".equalsIgnoreCase(objDisbursementInvoiceBean.getCreatedBy()) || objDisbursementInvoiceBean.getCreatedBy() == null){
					objDisbursementInvoiceBean.setCreatedBy(userId);
				}
				
				System.out.println("Insert PIA Voyage: "+objDisbursementInvoiceBean.getVoyageCode());
				
				int iTemp = 0;
				
			// ADDED BY SUNDAR FOR ATTACHMENTS (GFSTKT0512202270)

			if (!sPortCode.equalsIgnoreCase("") && iPortSeq > 0 && !objDisbursementInvoiceBean.getVoyageCode().equalsIgnoreCase(null)) {
				disbursementNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_NO,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode().trim(), sPortCode.trim(), iPortSeq }, String.class);
				if (!disbursementNo.equalsIgnoreCase("") && !disbursementNo.equalsIgnoreCase(null)) {
					iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_NEW,
							new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
									objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
									objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(), objDisbursementInvoiceBean.getPartyInvoiceNo(),
									objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
									objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
									AccountsConstants.TRADE_CREDITORS_SG, null, userId, disbursementNo });

					if (iTemp > 0) {
						documentCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDocumentCount, new Object[] { disbursementNo.trim() }, Integer.class);
						if (documentCount > 0) {
							List<Map<String, Object>> row = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_DOCUMENT_LIST, new Object[] { disbursementNo.trim() });
							for (Map docRow : row) {
								int iTemp1 = jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES,
										new Object[] { sInvoice, docRow.get("file_name"), docRow.get("file_path") });
							}
						}
					}

				} else {
					iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE,
							new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
									objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
									objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(), objDisbursementInvoiceBean.getPartyInvoiceNo(),
									objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
									objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
									AccountsConstants.TRADE_CREDITORS_SG, null, userId });
				}
			} else {
				iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE,
						new Object[] { sInvoice, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
								objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
								objDisbursementInvoiceBean.getExchangeRate(), objDisbursementInvoiceBean.getCreatedBy(), objDisbursementInvoiceBean.getPartyInvoiceNo(),
								objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
								objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
								AccountsConstants.TRADE_CREDITORS_SG, null, userId });
			}

			// END
	
				if (iTemp > 0) {
					
					if(objDisbursementInvoiceBean.getUserId() == null || "".equalsIgnoreCase(objDisbursementInvoiceBean.getUserId())){
						
//						UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceBean,sInvoice, objDisbursementInvoiceBean.getCreatedBy());
//						auditLogDao.auditLogForInsert(objDisbursementInvoiceBean, userLog, null);
					}
					savePurchaseInvoiceCreditHeaderProcedureCall(objDisbursementInvoiceBean);
					isSuccess = allocateDisbInvoiceDetailGL(objDisbursementInvoiceBean);
					
					
					jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.INSERT_INTER_COMP_ENTR, new Object[]{objDisbursementInvoiceBean.getPuchaseInvoiceNo()});
				}
			}else{
				// save invoice in draft mode
				String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
				//String	 sInvoice1 = getDraftInvoiceNoEx(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)), location);
			String	 sInvoice1 = getDraftInvoiceNoEx(objDisbursementInvoiceBean.getPuchaseInvoiceDate().substring(6), location);
			
			int iTemp = 0;
				
				objDisbursementInvoiceBean.setPuchaseInvoiceNo(sInvoice1);
				System.out.println("Insert header PDA Voyage: "+objDisbursementInvoiceBean.getVoyageCode());
				
			// ADDED BY SUNDAR FOR ATTACHMENTS (GFSTKT0512202270)

			if (!sPortCode.equalsIgnoreCase("") && iPortSeq > 0 && !objDisbursementInvoiceBean.getVoyageCode().equalsIgnoreCase(null)) {
				disbursementNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_NO,
						new Object[] { objDisbursementInvoiceBean.getVoyageCode().trim(), sPortCode.trim(), iPortSeq }, String.class);
				if (!disbursementNo.equalsIgnoreCase("") && !disbursementNo.equalsIgnoreCase(null)) {
					iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_DRAFT_NEW,
							new Object[] { sInvoice1, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
									objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
									objDisbursementInvoiceBean.getExchangeRate(), userId, objDisbursementInvoiceBean.getPartyInvoiceNo(),
									objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
									objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
									AccountsConstants.TRADE_CREDITORS_SG, null, "D", disbursementNo });

					if (iTemp > 0) {
						documentCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getDocumentCount, new Object[] { disbursementNo.trim() }, Integer.class);
						if (documentCount > 0) {
							List<Map<String, Object>> row = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_DOCUMENT_LIST, new Object[] { disbursementNo.trim() });
							for (Map docRow : row) {
								int iTemp1 = jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES,
										new Object[] { sInvoice1, docRow.get("file_name"), docRow.get("file_path") });
							}
						}
					}
				} else {
					iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_DRAFT,
							new Object[] { sInvoice1, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
									objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
									objDisbursementInvoiceBean.getExchangeRate(), userId, objDisbursementInvoiceBean.getPartyInvoiceNo(),
									objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
									objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
									AccountsConstants.TRADE_CREDITORS_SG, null, "D" });
				}
			} else {
				iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.ALLOCATE_INVOICE_DRAFT,
						new Object[] { sInvoice1, objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
								objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(), objDisbursementInvoiceBean.getCurrency(),
								objDisbursementInvoiceBean.getExchangeRate(), userId, objDisbursementInvoiceBean.getPartyInvoiceNo(),
								objDisbursementInvoiceBean.getPartyInvoiceDate(), objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
								objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(), AccountsConstants.TRADE_CREDITORS_AH,
								AccountsConstants.TRADE_CREDITORS_SG, null, "D" });
			}

			// END

				if (iTemp > 0) {
					isSuccess = AllocateInvoiceDetailGLDRAFT(objDisbursementInvoiceBean);
					//disbursementInvoiceResultBean.setCode(sInvoice);
				}
				
				//disbursementInvoiceResultBean.setSuccess(isSuccess);
				
				sInvoice=sInvoice1;
			}

		/*} catch (Exception e) {
			e.printStackTrace();
		}*/
		return sInvoice;
	}

	public boolean allocateDisbInvoiceDetailGL(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		/*try {*/
			int iCounter=1;
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
			boolean tradeFlag = false;
			
			int iJvDtlCount=1;
			
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				
				String sPortCode = null;
				int iPortSeq = 0, provisionCount = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// ADDED BY SUNDAR FOR PROVISION FLAG CHECKS (Debit balance in analytical report)
				
				int jvprCountCheck = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_JVPR_COUNT_CHECK,
						new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode().trim(), objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(), String.valueOf(iPortSeq).trim() }, Integer.class);
				
				int provisionCountCheck = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PIA_COUNT_CHECK,
						new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode().trim(), objDisbursementInvoiceDtlBean.getVoyageCode().trim(), sPortCode.trim(), String.valueOf(iPortSeq).trim() }, Integer.class);
				
				if(jvprCountCheck > 0 && provisionCountCheck > 0) {
					
					boolean provisionFlagCheck = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PROVISION_STATUS,
						new Object[] { objDisbursementInvoiceDtlBean.getAccountHeadCode().trim(),
								objDisbursementInvoiceDtlBean.getVoyageCode(), sPortCode.trim(),
								String.valueOf(iPortSeq).trim() },
						Boolean.class);
					
					if(provisionFlagCheck) {
						provisionCount = 1;
					}
					
				}
				
				// END
				
				// ADDED BY SUNDAR (Debit balance-Rana-0022_2-SASCT)
				
				if (provisionCount == 0
						&& objDisbursementInvoiceDtlBean.getVoyageCode().trim().equalsIgnoreCase("RANA-0022")
						&& iPortSeq == 2) {
					if (objDisbursementInvoiceDtlBean.getAccountHeadCode().trim().equalsIgnoreCase("20050005")
							&& objDisbursementInvoiceDtlBean.getPortChargeList() != null) {
						for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
							if (obj.isSelect()) {
								int countCheck = jdbcTemplate
										.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_CHARGE_COUNT_CHECK,
												new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
														sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
												Integer.class);
								if (countCheck > 0) {
									double bcAmount = jdbcTemplate
											.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_CHARGE,
													new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
															sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
													Double.class);
									if ((bcAmount == objDisbursementInvoiceDtlBean.getEstAmount())
											&& objDisbursementInvoiceDtlBean.getSysBcAmount() != 0) {
										provisionCount = 1;
									}
								}
							}
						}
					}
	
					if (objDisbursementInvoiceDtlBean.getAccountHeadCode().trim().equalsIgnoreCase("20050001")
							&& objDisbursementInvoiceDtlBean.getAgencyChargeList() != null) {
						for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getAgencyChargeList()) {
							if (obj.isSelect()) {
								int countCheck = jdbcTemplate
										.queryForObject(DisbursementInvoiceQueryUtil.GET_AGENCY_CHARGE_COUNT_CHECK,
												new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
														sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
												Integer.class);
								if (countCheck > 0) {
									double bcAmount = jdbcTemplate
											.queryForObject(DisbursementInvoiceQueryUtil.GET_AGENCY_CHARGE,
													new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode().trim(),
															sPortCode.trim(), iPortSeq, obj.getChargeType().trim() },
													Double.class);
									if ((bcAmount == objDisbursementInvoiceDtlBean.getEstAmount())
											&& objDisbursementInvoiceDtlBean.getSysBcAmount() != 0) {
										provisionCount = 1;
									}
								}
							}
						}
					}
	
				}
				
				// END
				
				// save inv detail
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4),
								"DISBURSEMET ALLOCATION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount() });
				iCounter++;
				
				if(objDisbursementInvoiceDtlBean.getPortChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getPortChargeList()) {
						
						if(obj.isSelect()){
							
							System.out.println("--------------new element-------"+obj.getNewElement()+"charge"+obj.getChargeType());
							if(!obj.getNewElement().equalsIgnoreCase("YES") ){
								

								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_PORT_CHARGE_TYPE,
										new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
								
							
							}else{
								
								
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_PORT_CHARGE_TYPE,
										new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getExchangeRate(),null});
								
								}
							
						
							
							
						}else{
							
							System.out.println("--------------new element-------"+obj.getNewElement()+"charge"+obj.getChargeType());
							if(!obj.getNewElement().equalsIgnoreCase("YES") ){
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_PORT_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
								
							
							}else{
								
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_PORT_CHARGE_TYPE,
										new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,null,obj.getExchangeRate(),null});
								}
							
						
							
						}
						
					}
				}
				
				else if(objDisbursementInvoiceDtlBean.getTsthcChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getTsthcChargeList()) {
						if(obj.isSelect()){
							
							if(!obj.getNewElement().equalsIgnoreCase("YES") ){

								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TSTHC_CHARGE_TYPE,
										new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),objDisbursementInvoiceBean.getVoyage(),obj.getPortSequence(),obj.getChargeType()});
							
							}else{
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_TSTHC_CHARGE_TYPE,
										new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getExchangeRate(),null});
								
								}
							
						}else{
							
							if(!obj.getNewElement().equalsIgnoreCase("YES") ){
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_TSTHC_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),objDisbursementInvoiceBean.getVoyage(),obj.getPortSequence(),obj.getChargeType()});
								
							
							}else{
								
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.ADD_TSTHC_CHARGE_TYPE,
										new Object[] {obj.getVoyage(),obj.getPort(),obj.getPortSequence(),obj.getChargeType(),false,null,obj.getExchangeRate(),null});
								}
							
						}
						
					}
				}
				
				else if(objDisbursementInvoiceDtlBean.getAgencyChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getAgencyChargeList()) {
						
						if(obj.isSelect()){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_AGENCY_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
							
							
						}else{
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_AGENCY_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
						}
						
					}
				}
				
				else if(objDisbursementInvoiceDtlBean.getOtherChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getOtherChargeList()) {
						
						if(obj.isSelect()){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_OTHER_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
							
							
						}else{
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_OTHER_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
						}
						
					}
				}
				
				else if(objDisbursementInvoiceDtlBean.getThcChargeList()!=null){
					for (ProvisionalAllocationDtlBean obj : objDisbursementInvoiceDtlBean.getThcChargeList()) {
						
						if(obj.isSelect()){
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_THC_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),obj.getSlno()});
							
							
						}else{
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_THC_EXP1, new Object[] { objDisbursementInvoiceDtlBean.getInvoiceNo(),obj.getSlno() });
							
						}
						
					}
				}
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				/*else{
					if("20050005".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){
						
						int pdaNo  = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.checkPDA,Integer.class,objDisbursementInvoiceDtlBean.getInvoiceNo());
						
						if(pdaNo > 0){
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.APROVE_PORT_CHARGE_TYPE,
									new Object[] {true,objDisbursementInvoiceBean.getPuchaseInvoiceNo(),objDisbursementInvoiceDtlBean.getInvoiceNo()});
						}
						
					}
				}*/
				
	// Invioce Allocation -- Agency Fee,Other DA item , Claims
				
//			if(objDisbursementInvoiceDtlBean.getAccountHeadCode() == "")	{
//				
//			}else if(objDisbursementInvoiceDtlBean.getAccountHeadCode() == "") {
//				
//			}
//				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
//						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
//								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
//								objDisbursementInvoiceDtlBean.getCurrency(),
//								objDisbursementInvoiceDtlBean.getExchangeRate(),
//								objDisbursementInvoiceDtlBean.getTcAmount(),
//								objDisbursementInvoiceDtlBean.getBcAmount(),
//								objDisbursementInvoiceDtlBean.getVoyageCode(),
//								sPortCode,iPortSeq,
//								objDisbursementInvoiceDtlBean.getEstAmount(),
//								iCounter,
//								objDisbursementInvoiceDtlBean.getCompanyCode(),
//								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4),
//								"DISBURSEMET ALLOCATION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode()});
//				iCounter++;
				
				//........................
				
			
				if(objDisbursementInvoiceBean.getUserId() == null || "".equalsIgnoreCase(objDisbursementInvoiceBean.getUserId())){
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceDtlBean,objDisbursementInvoiceBean.getPuchaseInvoiceNo(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objDisbursementInvoiceDtlBean, userLog, null);
				}
				

				jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
						new Object[] {sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getVoyageCode()
								});
				
				String DrAcctHead="";
				String CrAcctHead="";
				String DrSubHead="";
				String CrSubHead="";
				
				if(objDisbursementInvoiceDtlBean.getEstAmount()>0){
				/*if(objDisbursementInvoiceDtlBean.getSysBcAmount()>0){*/
				String drAcct="",creditAcct="";
				creditAcct=objDisbursementInvoiceDtlBean.getAccountHeadCode();
				
				if(creditAcct.equalsIgnoreCase("20050017")){
					String portIsoCode = jdbcTemplate.queryForObject("select port_iso_code from port_master where port_code='"+sPortCode+"'",String.class);
					if(portIsoCode.equals("LKCMB"))
						portIsoCode = "CMB";
					drAcct = jdbcTemplate.queryForObject("select coalesce((select acct_head_code from account_head_master where acct_head_name like '%T/S THC EXPENSES%"+portIsoCode+"'),'50130007')", String.class);
				} else {
					List<Map<String, Object>> RowData = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(),
							sPortCode,iPortSeq,creditAcct });
					for (Map<String, Object> row : RowData) {
						drAcct = (String) row.get("acct_head_code");
					}
					
					if(drAcct == null || drAcct.equalsIgnoreCase("")){
						List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT2, new Object[] { creditAcct });
						for (Map<String, Object> row : RowData2) {
							drAcct = (String) row.get("acct_head_code");
						}
					}
					
					// 05/Jan/2018
					if(drAcct == null || drAcct.equalsIgnoreCase("")){
						drAcct = objDisbursementInvoiceDtlBean.getAccountHeadCode();
					}
					
					if( sPortCode.equalsIgnoreCase("PSA") && "50130013".equalsIgnoreCase(drAcct)){
						drAcct = "50130006";
					}
					
					// Double Entry _ Agency Fee
					
					if (creditAcct.equalsIgnoreCase("20050001") && !drAcct.equalsIgnoreCase("50010002")) {
						drAcct = "50010002";
					}
					if (creditAcct.equalsIgnoreCase("20050005") && !drAcct.equalsIgnoreCase("50080001")) {
						drAcct = "50080001";
					}
					
					// -- Excess Provision Entry 
					if("50130008".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode()) || "20050004".equalsIgnoreCase(objDisbursementInvoiceDtlBean.getAccountHeadCode())){ // thc 
						if(sPortCode.equalsIgnoreCase("PSA")){
							drAcct="50130006";
						
						}else if((sPortCode.equalsIgnoreCase("CNDCB")) || (sPortCode.equalsIgnoreCase("CNXMN")) || (sPortCode.equalsIgnoreCase("CNTSN")) ||
								 (sPortCode.equalsIgnoreCase("CNHUA")) || (sPortCode.equalsIgnoreCase("CNTAO")) || (sPortCode.equalsIgnoreCase("CNSHA")) ||
								 (sPortCode.equalsIgnoreCase("CNSHK")) || (sPortCode.equalsIgnoreCase("CNNGB")) || (sPortCode.equalsIgnoreCase("CNXGG")) ||
								 (sPortCode.equalsIgnoreCase("KRINC")) || (sPortCode.equalsIgnoreCase("KRPUS")) || (sPortCode.equalsIgnoreCase("KRKAN")) ||
								 (sPortCode.equalsIgnoreCase("CNNSA"))){
							
							drAcct="50130013";
							
						}else{
							drAcct="50130008";
						}
						CrAcctHead="20050004";
						CrSubHead= "2005";
					}
					
					// 
				}
				/*List<Map<String, Object>> RowData = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_VOYAGE_OPR, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode() });
				String voyageOpr="";
				
				for (Map<String, Object> row : RowData) {
					voyageOpr = (String) row.get("third_party");
				}
				
				if(voyageOpr!=null && !voyageOpr.isEmpty() && voyageOpr.trim().equalsIgnoreCase("T")){
					drAcct=objDisbursementInvoiceDtlBean.getAccountHeadCode();
				}else{
					drAcct=AccountsConstants.PORT_DUES;
				}*/
				System.out.println("objDisbursementInvoiceDtlBean.getBalanceToKeptAmount(): "+objDisbursementInvoiceDtlBean.getBalanceToKeptAmount()+" balance amt : "+objDisbursementInvoiceDtlBean.getBalanceAmount());
				if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && objDisbursementInvoiceDtlBean.getBalanceAmount()>0){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount>objDisbursementInvoiceDtlBean.getBalanceAmount()){
						dAmount=dAmount-objDisbursementInvoiceDtlBean.getBalanceAmount();
						if(dAmount>0){/*
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
											creditAcct,"USD",1.0,dAmount,dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
											"EXCESS PROVISION"});
							iCounter++;
					/////////////////////////////////////		
							jdbcTemplate.update(
									DisbursementInvoiceQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] {  objDisbursementInvoiceBean.getJvNo(), AccountsConstants.ACCRUED_VOYAGE_EXPENSE, "USD", 1.0,
											dAmount, 0, "EXCESS PROVISION", null, objDisbursementInvoiceDtlBean.getVoyageCode(), null, null,
											AccountsConstants.ACCRUED_VOYAGE_EXPENSE.substring(0, 4), dAmount, 0, iJvDtlCount, null, null, sPortCode, null, null,
											null, null, null, "C0001", null, null, null, iPortSeq,  objDisbursementInvoiceBean.getRefNo() });
							iJvDtlCount++;
						/////////////////////////////////////////////	
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,-dAmount,-dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"EXCESS PROVISION"});
							iCounter++;
							
							*/}
					}
					 dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount<objDisbursementInvoiceDtlBean.getBalanceAmount()){/*
						 dAmount = objDisbursementInvoiceDtlBean.getBalanceAmount()-(objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount());
						////////////////////////////dAmount=objDisbursementInvoiceDtlBean.getBalanceAmount()+dAmount;
						 
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,dAmount,dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"SHORT PROVISION"});
							iCounter++;
							
					
							
							 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
										new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
												creditAcct,"USD",1.0,-dAmount,-dAmount,
												objDisbursementInvoiceDtlBean.getVoyageCode(),
												sPortCode,iPortSeq,
												0,
												iCounter,
												objDisbursementInvoiceDtlBean.getCompanyCode(),
												objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
												"SHORT PROVISION"});
								iCounter++;
								
								
					
					*/}
					
					
					
					if(objDisbursementInvoiceDtlBean.getBalanceToKeptAmount()>0){/*
						 dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getBalanceToKeptAmount();
						
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
											creditAcct,"USD",1.0,dAmount,dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
											"EXCESS PROVISION"});
							iCounter++;
						
						
					
							
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,-dAmount,-dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"EXCESS PROVISION"});
							iCounter++;
						
				
					*/}
					
					System.out.println("P: "+dAmount);
					
				}
				
				int accPurSlot=jdbcTemplate.queryForObject("select count(*) from voyage  where (sector_id='IWCS'  or  sector_id='CCG SERVICE') and voyage_id=?  and '20050003'=?", new Object[]{ objDisbursementInvoiceDtlBean.getVoyageCode(),objDisbursementInvoiceDtlBean.getAccountHeadCode()  }, Integer.class);
				
				if(accPurSlot == 0){
				//Kathir Added  
				if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && (objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount())){
				/*if("P".equals(objDisbursementInvoiceDtlBean.getStatus()) && (objDisbursementInvoiceDtlBean.getSysBcAmount() < objDisbursementInvoiceDtlBean.getBcAmount())){*/
					double dAmount1 = objDisbursementInvoiceDtlBean.getSysBcAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					if(dAmount1>0){
						 //dAmount = objDisbursementInvoiceDtlBean.getBalanceAmount()-(objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount());
						///////////////////dAmount=objDisbursementInvoiceDtlBean.getBalanceAmount()+dAmount;
						 
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									drAcct,"USD",1.0,dAmount1,dAmount1,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
											"SHORT PROVISION", objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
							iCounter++;
							
							 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
										new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
												creditAcct,"USD",1.0,-dAmount1,-dAmount1,
												objDisbursementInvoiceDtlBean.getVoyageCode(),
												sPortCode,iPortSeq,
												0,
												iCounter,
												objDisbursementInvoiceDtlBean.getCompanyCode(),
												objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
												"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
								iCounter++;
					}
					
				}
				}
				
				if("A".equals(objDisbursementInvoiceDtlBean.getStatus())){
				
				if(objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getEstAmount();
				/*if(objDisbursementInvoiceDtlBean.getSysBcAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getSysBcAmount();*/
					
					 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
							 drAcct,"USD",1.0,dAmount,dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
										"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
						
					
					
				
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
											creditAcct,"USD",1.0,-dAmount,-dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
											"SHORT PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
							iCounter++;
				
					
				}else if(objDisbursementInvoiceDtlBean.getEstAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
				/*}else if(objDisbursementInvoiceDtlBean.getSysBcAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getSysBcAmount()-objDisbursementInvoiceDtlBean.getBcAmount();*/
					
					 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
										creditAcct,"USD",1.0,dAmount,dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
										"EXCESS PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
					
					
				
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								drAcct,"USD",1.0,-dAmount,-dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
										"EXCESS PROVISION",objDisbursementInvoiceDtlBean.getRemarks(),objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
					
			
				}
				}
			}
				
				if(objDisbursementInvoiceDtlBean.getCompanyCode().trim().equalsIgnoreCase("C0028") && !tradeFlag) {
					tradeFlag = true;
				}
				
			}
			
			// ADDED BY SUNDAR FOR TRADE FLAG CHANGES (Marsa Shipping Pte. Ltd. - 31 December 2023 - Management Letter Point (tagging for Trade/NT))
			
			if(!tradeFlag && objDisbursementInvoiceBean.getCompany().trim().equalsIgnoreCase("C0028")) {
				tradeFlag = true;
			}

			if(tradeFlag) {
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objDisbursementInvoiceBean.getPuchaseInvoiceNo().trim() });
			}
						
			// END
			
		/*} catch (Exception e) {
			e.printStackTrace();
		}*/
		return true;
	}

	@Override
	@Transactional
	public DisbursementInvoiceResultBean approve(String disbursementNo, String invoiceDate) throws Exception {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		/*try{*/
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_PIA_DRAFT,
					new Object[] {disbursementNo});
			
			// create PIA
			DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
			objDisbursementInvoiceBean=getViewData(disbursementNo);
			 String pattern = "dd/MM/yyyy";
			 String dateInString =new SimpleDateFormat(pattern).format(new Date());
			 UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 if(userDetails.getCompanyCode().equals("C0001") || userDetails.getCompanyCode().equals("C0003"))
				 objDisbursementInvoiceBean.setPuchaseInvoiceDate(invoiceDate);
			 else
				 objDisbursementInvoiceBean.setPuchaseInvoiceDate(dateInString);
			
			objDisbursementInvoiceBean.setShortProvision(false);
			if(objDisbursementInvoiceBean.getDescription()!=null && (objDisbursementInvoiceBean.getDescription().startsWith("DPA") || 
					objDisbursementInvoiceBean.getDescription().startsWith("DA Approval"))){
				String invoiceNo =allocateDisbInvoice(objDisbursementInvoiceBean,"Voyage_Provisional");
				 objDisbursementInvoiceResultBean.setCode(invoiceNo);
				 objDisbursementInvoiceResultBean.setSuccess(true);
				 String monthYear ="";
					if(objDisbursementInvoiceBean.getDescription()!=null && !objDisbursementInvoiceBean.getDescription().trim().isEmpty())
					{
						monthYear=objDisbursementInvoiceBean.getDescription().trim().substring(8, 16);
						
						if(objDisbursementInvoiceBean.getDescription().startsWith("DA Approval")){
							
							monthYear=objDisbursementInvoiceBean.getDescription().trim().substring(objDisbursementInvoiceBean.getDescription().length()-8 ,
									objDisbursementInvoiceBean.getDescription().length());
						}
					}
					if(objDisbursementInvoiceBean.getDescription()!=null && (objDisbursementInvoiceBean.getDescription().startsWith("DPA")
							|| objDisbursementInvoiceBean.getDescription().startsWith("DA Approval"))){
						for(DisbursementInvoiceDtlBean provAllocDtl: objDisbursementInvoiceBean.getPurchaseInvoiceDetail()){				
							
								String sPortCode = null;
								int iPortSeq = 0;
								if (provAllocDtl.getPortCode() != null && !provAllocDtl.getPortCode().trim().isEmpty()) {
									String portArr[] = provAllocDtl.getPortCode().trim().split("-");
									iPortSeq = Integer.parseInt(portArr[0].trim());
									sPortCode = portArr[1];
								}
								
								
								System.out.println(objDisbursementInvoiceBean.getSupplier()+" "+provAllocDtl.getAccountHeadCode()+" "+provAllocDtl.getVoyageCode());
								System.out.println(sPortCode+" "+iPortSeq+" "+monthYear +" "+objDisbursementInvoiceBean.getDescription());
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DIS_DTL_STATUS_PENDING,
										new Object[] {"A",objDisbursementInvoiceBean.getSupplier(),provAllocDtl.getAccountHeadCode(),
										provAllocDtl.getVoyageCode(),sPortCode,iPortSeq,monthYear  });
							
						}
					}
					
					int filescount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_FILES_COUNT, new Object[] { disbursementNo.trim() }, Integer.class);
					List<ProvisionalAllocationBean> files = new ArrayList<>();
					if(filescount>0){
						files = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_FILES,
								new Object[] { disbursementNo.trim() }, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
						
						for(ProvisionalAllocationBean bean :files){
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES, new Object[] { invoiceNo, bean.getFilename(),bean.getFilePath() });
						}
						
					}
			}else{
				objDisbursementInvoiceResultBean =allocateInvoice(objDisbursementInvoiceBean);
				if(objDisbursementInvoiceResultBean.isHasError()) {
					throw new Exception();
				}
			}
		/*}catch(Exception e){
			e.printStackTrace();
		}*/
		
		return objDisbursementInvoiceResultBean;
	}
	
	@Override
	@Transactional
	public DisbursementInvoiceResultBean approveNew(DisbursementInvoiceBean objDisbursementInvoiceBean1) throws Exception{
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		/*try{*/
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_PIA_DRAFT,
					new Object[] {objDisbursementInvoiceBean1.getPuchaseInvoiceNo()});
			
			// create PIA
			DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
			objDisbursementInvoiceBean=getViewData(objDisbursementInvoiceBean1.getPuchaseInvoiceNo());
			
			if(objDisbursementInvoiceBean1.getPurchaseInvoiceDetail() != null){
				if(objDisbursementInvoiceBean1.getPurchaseInvoiceDetail().size() > 0)
					objDisbursementInvoiceBean.setPurchaseInvoiceDetail(objDisbursementInvoiceBean1.getPurchaseInvoiceDetail());
			}
			
			String companyCode = "";
			
			if(objDisbursementInvoiceBean1.getUserId() != null){
				if(!"".equalsIgnoreCase(objDisbursementInvoiceBean1.getUserId())){
					objDisbursementInvoiceBean.setUserId(objDisbursementInvoiceBean1.getUserId());
					companyCode = "C0001";
				}
			}else{
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				companyCode = userDetails.getCompanyCode();
			}
			
			 String pattern = "dd/MM/yyyy";
			 String dateInString =new SimpleDateFormat(pattern).format(new Date());
			 
			 if(companyCode.equals("C0001") || companyCode.equals("C0003"))
				 objDisbursementInvoiceBean.setPuchaseInvoiceDate(objDisbursementInvoiceBean1.getPuchaseInvoiceDate());
			 else
				 objDisbursementInvoiceBean.setPuchaseInvoiceDate(dateInString);
			
			objDisbursementInvoiceBean.setShortProvision(false);
			if(objDisbursementInvoiceBean.getDescription()!=null && (objDisbursementInvoiceBean.getDescription().startsWith("DPA") || 
					objDisbursementInvoiceBean.getDescription().startsWith("DA Approval"))){
				String invoiceNo =allocateDisbInvoice(objDisbursementInvoiceBean,"Voyage_Provisional");
				 objDisbursementInvoiceResultBean.setCode(invoiceNo);
				 objDisbursementInvoiceResultBean.setSuccess(true);
				 String monthYear ="";
					if(objDisbursementInvoiceBean.getDescription()!=null && !objDisbursementInvoiceBean.getDescription().trim().isEmpty())
					{
						monthYear=objDisbursementInvoiceBean.getDescription().trim().substring(8, 16);
						
	                     if(objDisbursementInvoiceBean.getDescription().startsWith("DA Approval")){
							
							monthYear=objDisbursementInvoiceBean.getDescription().trim().substring(objDisbursementInvoiceBean.getDescription().length()-8 ,
									objDisbursementInvoiceBean.getDescription().length());
						}
					}
					if(objDisbursementInvoiceBean.getDescription()!=null && (objDisbursementInvoiceBean.getDescription().startsWith("DPA") || 
							objDisbursementInvoiceBean.getDescription().startsWith("DA Approval"))){
						for(DisbursementInvoiceDtlBean provAllocDtl: objDisbursementInvoiceBean.getPurchaseInvoiceDetail()){				
							
								String sPortCode = null;
								int iPortSeq = 0;
								if (provAllocDtl.getPortCode() != null && !provAllocDtl.getPortCode().trim().isEmpty()) {
									String portArr[] = provAllocDtl.getPortCode().trim().split("-");
									iPortSeq = Integer.parseInt(portArr[0].trim());
									sPortCode = portArr[1];
								}
								
								
								System.out.println(objDisbursementInvoiceBean.getSupplier()+" "+provAllocDtl.getAccountHeadCode()+" "+provAllocDtl.getVoyageCode());
								System.out.println(sPortCode+" "+iPortSeq+" "+monthYear +" "+objDisbursementInvoiceBean.getDescription());
								jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DIS_DTL_STATUS_PENDING,
										new Object[] {"A",objDisbursementInvoiceBean.getSupplier(),provAllocDtl.getAccountHeadCode(),
										provAllocDtl.getVoyageCode(),sPortCode,iPortSeq,monthYear  });
							
						}
					}
					
					int filescount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_FILES_COUNT, new Object[] { objDisbursementInvoiceBean1.getPuchaseInvoiceNo().trim() }, Integer.class);
					List<ProvisionalAllocationBean> files = new ArrayList<>();
					if(filescount>0){
						files = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_FILES,
								new Object[] { objDisbursementInvoiceBean1.getPuchaseInvoiceNo().trim() }, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
						
						for(ProvisionalAllocationBean bean :files){
							jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES, new Object[] { invoiceNo, bean.getFilename(),bean.getFilePath() });
						}
						
					}
			}else{
				objDisbursementInvoiceResultBean =allocateInvoice(objDisbursementInvoiceBean);
				if(objDisbursementInvoiceResultBean.isHasError()) {
					throw new Exception();
				}
			}
		/*}catch(Exception e){
			e.printStackTrace();
		}*/
		
		return objDisbursementInvoiceResultBean;
	}

	@Override
	public DisbursementInvoiceBean reject(String disbursementNo) {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try{
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.REJECT_PIA_DRAFT,
					new Object[] {disbursementNo});
			DisbursementInvoiceBean objDisbursementInvoiceBean1 = new DisbursementInvoiceBean();
			objDisbursementInvoiceBean1=getViewData(disbursementNo);
			String monthYear ="";
			if(objDisbursementInvoiceBean1.getDescription()!=null && !objDisbursementInvoiceBean1.getDescription().trim().isEmpty())
			{
				monthYear=objDisbursementInvoiceBean1.getDescription().trim().substring(8, 16);
				
				if(objDisbursementInvoiceBean1.getDescription().startsWith("DA Approval")){
					
					monthYear=objDisbursementInvoiceBean1.getDescription().trim().substring(objDisbursementInvoiceBean1.getDescription().length()-19 ,
							objDisbursementInvoiceBean1.getDescription().length()-11);
				}
			}
			if(objDisbursementInvoiceBean1.getDescription()!=null && (objDisbursementInvoiceBean1.getDescription().startsWith("DPA") || 
					objDisbursementInvoiceBean1.getDescription().startsWith("DA Approval"))){
				for(DisbursementInvoiceDtlBean provAllocDtl: objDisbursementInvoiceBean1.getPurchaseInvoiceDetail()){				
					
						String sPortCode = null;
						int iPortSeq = 0;
						if (provAllocDtl.getPortCode() != null && !provAllocDtl.getPortCode().trim().isEmpty()) {
							String portArr[] = provAllocDtl.getPortCode().trim().split("-");
							iPortSeq = Integer.parseInt(portArr[0].trim());
							sPortCode = portArr[1];
						}
						
						
						System.out.println(objDisbursementInvoiceBean1.getSupplier()+" "+provAllocDtl.getAccountHeadCode()+" "+provAllocDtl.getVoyageCode());
						System.out.println(sPortCode+" "+iPortSeq+" "+monthYear +" "+objDisbursementInvoiceBean1.getDescription());
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DIS_DTL_STATUS_PENDING,
								new Object[] {null,objDisbursementInvoiceBean1.getSupplier(),provAllocDtl.getAccountHeadCode(),
								provAllocDtl.getVoyageCode(),sPortCode,iPortSeq,monthYear  });
					
				}
			}
			
			
            jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_PORT_EXP, new Object[] { disbursementNo });
			
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_AGENCY_EXP, new Object[] { disbursementNo });
			
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_OTHER_EXP, new Object[] { disbursementNo });
			
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_THC_EXP, new Object[] { disbursementNo });
			
			jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_TSTHC_EXP, new Object[] { disbursementNo });
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return objDisbursementInvoiceBean;
	}
	

	
	
	@Override
	public boolean updateProvisionAllocDraft(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
		 
			System.out.println(objDisbursementInvoiceBean.getPuchaseInvoiceNo());
			int iTemp = jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_ALLOCATE_INVOICE_DRAFT,
					new Object[] {  objDisbursementInvoiceBean.getPuchaseInvoiceDate(), objDisbursementInvoiceBean.getPurchaseOrderNo(),
							objDisbursementInvoiceBean.getSupplier(), objDisbursementInvoiceBean.getDueDate(),
							objDisbursementInvoiceBean.getCurrency(), objDisbursementInvoiceBean.getExchangeRate(), userId,
							objDisbursementInvoiceBean.getPartyInvoiceNo(), objDisbursementInvoiceBean.getPartyInvoiceDate(),
							objDisbursementInvoiceBean.getBcAmount(), objDisbursementInvoiceBean.getTcAmount(),
							objDisbursementInvoiceBean.getCompany(), objDisbursementInvoiceBean.getDescription(),
							AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,null,"D",objDisbursementInvoiceBean.getIsPartial(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate(), objDisbursementInvoiceBean.getLocalAmount() ,objDisbursementInvoiceBean.getPuchaseInvoiceNo() });

			if(iTemp > 0){
				System.out.println(objDisbursementInvoiceBean.getPuchaseInvoiceNo());
				jdbcTemplate.update("DELETE FROM VOYAGE_PROVI_ALLOC_DTL_DRAFT WHERE IA_NO = ? ", new Object[]{ objDisbursementInvoiceBean.getPuchaseInvoiceNo() });
				
				isSuccess = AllocateInvoiceDetailGLDRAFT(objDisbursementInvoiceBean);
			}
		}catch(Exception e){
			//LOGGER.error("Error in UpdateProvisionAllocDraft", e);
		}


		return isSuccess;
	}
	
	@Override
	public boolean approveProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			/*(INVOICE_NO, INVOICE_DT,            PURCHASE_NO,SUPPLIER, DUE_DT,                   CURRENCY,EXCHANGE_RATE,MODIFIED_BY, MODIFIED_DT,PARTYINVOICE_NO,      PARTYINVOICE_DT,        BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE ,SUB_GROUP_CODE,JOURNAL_NO,IS_APPROVED,isPartial)
			VALUES(?,   to_date(?,'dd-mm-yy'),  ?,          ?,          to_date(?,'dd-mm-yy'),  ?,          ?,          ?,          now(),      ?,                  to_date(?,'dd-mm-yy'),      ?,      ?,      'T',        ?,          ?,          ?,                  ?,          ?,          ?,              ?)
*/
			System.out.println(objDisbursementInvoiceBean.getPuchaseInvoiceNo());


				System.out.println(objDisbursementInvoiceBean.getPuchaseInvoiceNo());
				jdbcTemplate.update("DELETE FROM VOYAGE_PROVI_ALLOC_DTL WHERE IA_NO = ? AND STATUS = 'NG'", new Object[]{ objDisbursementInvoiceBean.getPuchaseInvoiceNo() });
				
				isSuccess = AllocateInvoiceDetailGLNG(objDisbursementInvoiceBean);

		}catch(Exception e){
			e.printStackTrace();
		}


		return true;
	}
	
	public boolean AllocateInvoiceDetailGLNG(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		/*try {*/
			int iCounter=jdbcTemplate.queryForObject("select max(sl_no)+1 as slNO from voyage_provi_alloc_dtl where ia_no = ?", new Object[]{ objDisbursementInvoiceBean.getPuchaseInvoiceNo() }, Integer.class);
			List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
						
			for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
				objDisbursementInvoiceDtlBean.setStatus("A");
				String sPortCode = null;
				int iPortSeq = 0;
				if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
					String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
					iPortSeq = Integer.parseInt(portArr[0].trim());
					sPortCode = portArr[1];
				}
				
				// save inv detail
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
						new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getCurrency(),
								objDisbursementInvoiceDtlBean.getExchangeRate(),
								objDisbursementInvoiceDtlBean.getTcAmount(),
								objDisbursementInvoiceDtlBean.getBcAmount(),
								objDisbursementInvoiceDtlBean.getVoyageCode(),
								sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getEstAmount(),
								iCounter,
								objDisbursementInvoiceDtlBean.getCompanyCode(),
								objDisbursementInvoiceDtlBean.getStatus(),objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4),
								"DISBURSEMET ALLOCATION",objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount()});
				iCounter++;
				
				objDisbursementInvoiceDtlBean.setAction("Approved - Voyage Provi Alloc");
				
				UserLog userLog = userlogDao.userLogForInsert(objDisbursementInvoiceDtlBean,objDisbursementInvoiceBean.getPuchaseInvoiceNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objDisbursementInvoiceDtlBean, userLog, null);

				jdbcTemplate.update(DisbursementInvoiceQueryUtil.APPROVE_ESTIMATE_DTL,
						new Object[] {sPortCode,iPortSeq,
								objDisbursementInvoiceDtlBean.getAccountHeadCode(),
								objDisbursementInvoiceDtlBean.getVoyageCode()
								});
				
			
				/*if(objDisbursementInvoiceDtlBean.getEstAmount()>0){*/
				String drAcct="",creditAcct="";
				creditAcct=objDisbursementInvoiceDtlBean.getAccountHeadCode();
				
				List<Map<String, Object>> RowData = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT, new Object[] { objDisbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode,iPortSeq,creditAcct });
				for (Map<String, Object> row : RowData) {
					drAcct = (String) row.get("acct_head_code");
				}
				
				if(drAcct == null || drAcct.equalsIgnoreCase("")){
					List<Map<String, Object>> RowData2 = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_CREDIT_ACCOUNT2, new Object[] { creditAcct });
					for (Map<String, Object> row : RowData2) {
						drAcct = (String) row.get("acct_head_code");
					}
				}

				
				if("A".equals(objDisbursementInvoiceDtlBean.getStatus())){
				
				if(objDisbursementInvoiceDtlBean.getEstAmount() < objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getBcAmount()-objDisbursementInvoiceDtlBean.getEstAmount();
					
					 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
							 drAcct,"USD",1.0,dAmount,dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
										"SHORT PROVISION",objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
						
						 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
									new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
											creditAcct,"USD",1.0,-dAmount,-dAmount,
											objDisbursementInvoiceDtlBean.getVoyageCode(),
											sPortCode,iPortSeq,
											0,
											iCounter,
											objDisbursementInvoiceDtlBean.getCompanyCode(),
											objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
											"SHORT PROVISION",objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
							iCounter++;
					
				}else if(objDisbursementInvoiceDtlBean.getEstAmount() > objDisbursementInvoiceDtlBean.getBcAmount()){
					double dAmount = objDisbursementInvoiceDtlBean.getEstAmount()-objDisbursementInvoiceDtlBean.getBcAmount();
					
					 jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
										creditAcct,"USD",1.0,dAmount,dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),creditAcct.substring(0, 4),
										"EXCESS PROVISION",objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
					
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
								new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
								drAcct,"USD",1.0,-dAmount,-dAmount,
										objDisbursementInvoiceDtlBean.getVoyageCode(),
										sPortCode,iPortSeq,
										0,
										iCounter,
										objDisbursementInvoiceDtlBean.getCompanyCode(),
										objDisbursementInvoiceDtlBean.getStatus(),drAcct.substring(0, 4),
										"EXCESS PROVISION",objDisbursementInvoiceDtlBean.getSubAccountCode(),0, 0});
						iCounter++;
			
				}
				}
			/*}*/
			}


		/*} catch (Exception e) {
			e.printStackTrace();
		}*/
		return true;
	}
	
	@Override
	public boolean updateProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		try {
			String userId = userDetails.getUserId();
			String location = getLocationForCompany(objDisbursementInvoiceBean.getCompany());
			/*(INVOICE_NO, INVOICE_DT,            PURCHASE_NO,SUPPLIER, DUE_DT,                   CURRENCY,EXCHANGE_RATE,MODIFIED_BY, MODIFIED_DT,PARTYINVOICE_NO,      PARTYINVOICE_DT,        BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE ,SUB_GROUP_CODE,JOURNAL_NO,IS_APPROVED,isPartial)
			VALUES(?,   to_date(?,'dd-mm-yy'),  ?,          ?,          to_date(?,'dd-mm-yy'),  ?,          ?,          ?,          now(),      ?,                  to_date(?,'dd-mm-yy'),      ?,      ?,      'T',        ?,          ?,          ?,                  ?,          ?,          ?,              ?)
*/
			System.out.println(objDisbursementInvoiceBean.getPuchaseInvoiceNo());


				System.out.println(objDisbursementInvoiceBean.getPuchaseInvoiceNo());
				jdbcTemplate.update("DELETE FROM VOYAGE_PROVI_ALLOC_DTL WHERE IA_NO = ? AND STATUS = 'NG'", new Object[]{ objDisbursementInvoiceBean.getPuchaseInvoiceNo() });
				
				//isSuccess = AllocateInvoiceDetailGLNG(objDisbursementInvoiceBean);
				int iCounter=jdbcTemplate.queryForObject("select max(sl_no)+1 as slNO from voyage_provi_alloc_dtl where ia_no = ?", new Object[]{ objDisbursementInvoiceBean.getPuchaseInvoiceNo() }, Integer.class);
				List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
				for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
					String sPortCode = null;
					int iPortSeq = 0;
					if (objDisbursementInvoiceDtlBean.getPortCode() != null && !objDisbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
						String portArr[] = objDisbursementInvoiceDtlBean.getPortCode().trim().split("-");
						iPortSeq = Integer.parseInt(portArr[0].trim());
						sPortCode = portArr[1];
					}					
					// save inv detail					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.SAVE_VOYAGE_INV_ALLOCATE_DTL,
							new Object[] {objDisbursementInvoiceBean.getPuchaseInvoiceNo(),
									objDisbursementInvoiceDtlBean.getAccountHeadCode(),
									objDisbursementInvoiceDtlBean.getCurrency(),
									objDisbursementInvoiceDtlBean.getExchangeRate(),
									objDisbursementInvoiceDtlBean.getTcAmount(),
									objDisbursementInvoiceDtlBean.getBcAmount(),
									objDisbursementInvoiceDtlBean.getVoyageCode(),
									sPortCode,iPortSeq,
									objDisbursementInvoiceDtlBean.getEstAmount(),
									iCounter,
									objDisbursementInvoiceDtlBean.getCompanyCode(),
									"NG",objDisbursementInvoiceDtlBean.getAccountHeadCode().substring(0, 4),
									"DISBURSEMET ALLOCATION",objDisbursementInvoiceDtlBean.getSubAccountCode(),objDisbursementInvoiceDtlBean.getSysBcAmount(), objDisbursementInvoiceBean.getLocalCurrencyExchangeRate() * objDisbursementInvoiceDtlBean.getBcAmount()});
					iCounter++;
				}

		}catch(Exception e){
			e.printStackTrace();
		}


		return true;
	}
	
	@Override
	public DisbursementInvoiceResultBean checkDraft(String acctHead,String voyage,String port,String invoiceNo) {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		List<DisbursementInvoiceBean> lDisbursementInvoiceList;
		try {
			String sPortCode = null;
			String pdaNo = "";
			int iPortSeq = 0;
			if (port != null && !port.trim().isEmpty()) {
				String portArr[] = port.trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			//Double estAmount = 0.0;
			int checkDraft = 0;int checkDraftPar = 0;
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList("select count(*)::text as checkDraft from voyage_provi_alloc_draft h, voyage_provi_alloc_dtl_draft d where d.acct_code = ? and d.voyage = ? and d.port_sequence||'-'||d.port = ? and d.status = 'A' and h.invoice_no = d.ia_No and h.is_approved not in ('R','A') and h.invoice_no is distinct from ? ", new Object[] { acctHead,voyage,port,invoiceNo });

			for (Map<String, Object> row : RowData) {
				checkDraft = (Integer.parseInt((String) row.get("checkDraft")));
			}
			System.out.println("checkDraft=>"+checkDraft);
			if(checkDraft>0){
				objDisbursementInvoiceResultBean.setSuccess(false);
				List<Map<String, Object>> RowInvNo = jdbcTemplate.queryForList("select ia_no as invoiceNo from voyage_provi_alloc_draft h, voyage_provi_alloc_dtl_draft d  where d.acct_code = ? and d.voyage = ? and d.port_sequence||'-'||d.port = ? and d.status = 'A' and h.invoice_no = d.ia_No and h.is_approved not in ('R','A') and h.invoice_no is distinct from ? limit 1", new Object[] { acctHead,voyage,port,invoiceNo });

				for (Map<String, Object> row : RowInvNo) {
					pdaNo = (((String) row.get("invoiceNo")));
				}
				objDisbursementInvoiceResultBean.setCode(pdaNo);
			}else{
				List<Map<String, Object>> RowDataPar = jdbcTemplate.queryForList("select count(*)::text as checkDraft from voyage_provi_alloc_draft h, voyage_provi_alloc_dtl_draft d where d.acct_code = ? and d.voyage = ? and d.port_sequence||'-'||d.port = ? and d.status = 'P' and h.invoice_no = d.ia_No and h.is_approved not in ('R','A') and h.invoice_no is distinct from ? ", new Object[] { acctHead,voyage,port,invoiceNo });
				for (Map<String, Object> row : RowDataPar) {
					checkDraftPar = (Integer.parseInt((String) row.get("checkDraft")));
				}
				if(checkDraftPar>0){
					
					 	objDisbursementInvoiceResultBean.setSuccess(false);
					 	objDisbursementInvoiceResultBean.setMessage("PA");
					 	List<Map<String, Object>> RowInvNo = jdbcTemplate.queryForList("select ia_no as invoiceNo from voyage_provi_alloc_draft h, voyage_provi_alloc_dtl_draft d  where d.acct_code = ? and d.voyage = ? and d.port_sequence||'-'||d.port = ? and d.status = 'P' and h.invoice_no = d.ia_No and h.is_approved not in ('R','A') and h.invoice_no is distinct from ? limit 1", new Object[] { acctHead,voyage,port,invoiceNo });

						for (Map<String, Object> row : RowInvNo) {
							pdaNo = (((String) row.get("invoiceNo")));
						}
						objDisbursementInvoiceResultBean.setCode(pdaNo);
				}else{
					objDisbursementInvoiceResultBean.setSuccess(true);
				}		
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@Override
	public String checkPartyInv(String partyInvNo) {
		String sInvoiceNo ="";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.sGetPartyInvNo, new Object[] { partyInvNo });

			if(rows.size()>0){
				for (Map row : rows) {
					sInvoiceNo=(String) row.get("invoice_no");
				}
			}else{
				sInvoiceNo="";
			}
			return sInvoiceNo;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get PIA No List", e);
		}
		return sInvoiceNo;
	}

	@Override
	public DisbursementInvoiceResultBean rejectDisAllocation(ProvisionalAllocationBean provAllocBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DisbursementInvoiceResultBean resultBean=new DisbursementInvoiceResultBean();
		boolean isSuccess = false;
		String sPortCode = null;		
		int iPortSeq = 0;
		String toMailId ="";
		String toMailName ="";
		
		
		try{
			
			System.out.println("Save disbursement alloc date: "+provAllocBean.getDisDate()+" : "+provAllocBean.getMonthOfYear());
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
			
			if (provAllocBean.getPortCode() != null && !provAllocBean.getPortCode().trim().isEmpty()) {
				String portArr[] = provAllocBean.getPortCode().trim().split("-");
				iPortSeq = Integer.parseInt(portArr[0].trim());
				sPortCode = portArr[1];
			}
			String status = "R";
			
			
			
			//mail for agent 
			Integer counter = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.toMailId_count, Integer.class, provAllocBean.getAgentCode(),provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear());
			if(counter > 0){
				toMailId = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.toMailId, String.class, provAllocBean.getAgentCode(),provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear());
				toMailName = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.toMailName, String.class, provAllocBean.getAgentCode(),provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear());
			}
			
			
			for(ProvisionalAllocationDtlBean provAllocDtl: provAllocBean.getProvisionalList()){				
				if(provAllocDtl.isSelect()){	
					
					
					String getdisbursementCode="";
					getdisbursementCode  = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.Get_DISBURSEMENT_Code,new Object[] { provAllocBean.getAgentCode(),provAllocDtl.getAcctHeadCode(),
							provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear() }, String.class);
					
					provAllocDtl.setDisbursementCode(getdisbursementCode);
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DIS_DTL_STATUS_REMARKS,
							new Object[] {status,provAllocBean.getRemarks(),provAllocBean.getAgentCode(),provAllocDtl.getAcctHeadCode(),
							provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear()  });
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_REJECTED_DETAILS,
							new Object[] {userDetails.getUserId(),userDetails.getUserId(),provAllocBean.getAgentCode(),
							provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear()  });
					
					/*jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_DIS_DTL_STATUS_REMARKS, new Object[]{ status,provAllocBean.getAgentCode(),provAllocDtl.getAcctHeadCode(),
							provAllocBean.getVoyageCode(),sPortCode,iPortSeq,provAllocBean.getMonthOfYear() });
					
					
					
					int count = 0;
					count = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.CHECK_DISBURSEMENT_HDR_COUNT,
							new Object[] { provAllocDtl.getDisbursementCode() }, Integer.class);
					if(count ==0){
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_DISBURSEMENT_HDR_COUNT, new Object[]{ provAllocDtl.getDisbursementCode()  });
					}*/
					
					
				}
			}
			
			
			
			
			sendMail(provAllocBean.getAgentCode(),provAllocBean.getVoyageCode(),iPortSeq,sPortCode,provAllocBean.getMonthOfYear(),provAllocBean.getCc(),provAllocBean.getAgentName(),provAllocBean.getVesselName(),provAllocBean.getRemarks(),toMailId,toMailName);
		
			isSuccess=true;
			resultBean.setSuccess(isSuccess);
			
			
		}catch(Exception e){
			String errorStatus = e.getMessage();		
			errorsendMail(provAllocBean.getAgentCode(),provAllocBean.getVoyageCode(),iPortSeq,sPortCode,provAllocBean.getMonthOfYear(),provAllocBean.getCc(),provAllocBean.getAgentName(),provAllocBean.getVesselName(),provAllocBean.getRemarks(),toMailId,toMailName,errorStatus);
			e.printStackTrace();
			
			
		}
		
			
			
		return resultBean;
	}
	
	
	private void errorsendMail(String agent, String voyageCode, int portSeq, String portCode, String monthYear, String cc, String agentName, String vesselName, String remarks,String toMailId,String toMailName,String errorStatus) {
		
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			
			String fromMail = userDetails.getEmail();	
			String toMail="support@paragondynamics.in";
			String toName="Support";
			String ccMailId="marsafeeders@gmail.com";
			
			String[] to = { toMail };
			String[] ccList = { cc };			
			String empty ="";
			
			Email email = new Email();
			email.setFromEmailAddress(fromMail);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(ccList);			
			email.setSubject("Error in Sending Mail :" + " DA Rejection");
			
			
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Dear "+toName+",</div><br><br><br><br>");
			sb.append("<div>Agent : "+agent +" - "+ agentName +",</div><br><br>");
			sb.append("<div>Voyage : "+voyageCode+",</div><br><br>");
			sb.append("<div>Port : "+portSeq +"-"+ portCode +",</div><br><br>");
			sb.append("<div>Month & Year : "+monthYear+",</div><br><br>");
			sb.append("<div>Error Status : "+errorStatus+",</div><br><br>");
			sb.append("</body>");
			sb.append("</html>");
			email.setBodyHtml(sb.toString());
			
			
			MailUtility.sendMail(email, empty);
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	
	private void sendMail(String agent, String voyageCode, int portSeq, String portCode, String monthYear, String cc, String agentName, String vesselName, String remarks,String toMailId,String toMailName) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String date="";
            String toEmpName="";          
            
            mailid = userDetails.getEmail();
            
            if(toMailId=="" || toMailId.isEmpty()){
            	toMailId="support@paragondynamics.in";
            	toMailName="Support";
            }
            
            if(cc != null || cc != ""){
            	cc = cc + "," + "support@paragondynamics.in";
            }
            
        	String[] to = { toMailId };
			String[] toCCMailIds = cc.split(",");
			String[] BCC = { "marsafeeders@gmail.com"};
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(toCCMailIds);
			email.setBccEmailAddress(BCC);
			email.setSubject("Disbursement Allocation Rejection");

			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<div>Dear "+toMailName+",</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Disbursement Allocation Rejected" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Agent</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Port</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Month-Year</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + agentName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + vesselName + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> "+ voyageCode +" </td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + portCode + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + portSeq + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + monthYear + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			
			sb.append("<br><div style=\"width:100%\"><label>Remarks : "+ remarks +" </label></div><br>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
			MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public DisbursementInvoiceResultBean getAmount(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) {
		DisbursementInvoiceResultBean bean = new DisbursementInvoiceResultBean();
		List<ProvisionalAllocationBean>  list = new ArrayList<>();
		  String[] portCode = disbursementInvoiceDtlBean.getPortCode().split("-");
          String port = portCode[1];
          String str = portCode[0];
          double d =Double.parseDouble(str);
          
		double amount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.amount1,Double.class,
				disbursementInvoiceDtlBean.getAccountHeadCode(),disbursementInvoiceDtlBean.getVoyageCode(),port,d);
		list= jdbcTemplate.query(DisbursementInvoiceQueryUtil.invoiceList,new Object[]{disbursementInvoiceDtlBean.getAccountHeadCode(),disbursementInvoiceDtlBean.getVoyageCode(),port,d}, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
       bean.setlProvisionalAllocationList(list);
		bean.setTotal(amount);
		return bean;
	}
	
	@Override
	public List<ProvisionalAllocationBean> getCharges(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) {
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		String sPortCode = null;
		int iPortSeq = 0;
		
		try{
		if (disbursementInvoiceDtlBean.getPortCode() != null && !disbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
			String portArr[] = disbursementInvoiceDtlBean.getPortCode().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}
		
		if("20050017".equalsIgnoreCase(disbursementInvoiceDtlBean.getAccountHeadCode())){
			
			String sPortCodeLike = sPortCode + "%";
			
//			chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesListTSTHC, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
//					disbursementInvoiceDtlBean.getVoyageCode() ,iPortSeq,sPortCode,disbursementInvoiceDtlBean.getVoyageCode() ,sPortCode, sPortCodeLike);
			
			chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesListTSTHCFunc, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
					disbursementInvoiceDtlBean.getVoyageCode() ,sPortCode,String.valueOf(iPortSeq));

			
			
		} else if("20050001".equalsIgnoreCase(disbursementInvoiceDtlBean.getAccountHeadCode())){
			
			chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesListAgency, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
					disbursementInvoiceDtlBean.getVoyageCode() ,String.valueOf(iPortSeq),	sPortCode);
			/*
			if(chargesList.get(0).getHusbandryFee() - chargesList.get(0).getTotal() == 0){
				
				
				chargesList.get(0).setTotal_mty_export20(0.0);
				chargesList.get(0).setTotal_mty_export40(0.0);
				chargesList.get(0).setTotal_mty_exports(0.0);
				chargesList.get(0).setTotal_mty_import20(0.0);
				chargesList.get(0).setTotal_mty_import40(0.0);
				chargesList.get(0).setTotal_mty_imports(0.0);
				
				chargesList.get(0).setTotal_laden_exports(0.0);
				chargesList.getchargesList(0).setTotal_laden_exports20(0.0);
				chargesList.get(0).setTotal_laden_exports40(0.0);
				chargesList.get(0).setTotal_laden_import20(0.0);
				chargesList.get(0).setTotal_laden_import40(0.0);
				chargesList.get(0).setTotal_laden_imports(0.0);
				chargesList.get(0).setTotal(chargesList.get(0).getHusbandryFee());
				
				
			}else if(chargesList.get(0).getBoxcommission() - chargesList.get(0).getTotal() == 0){
				
				chargesList.get(0).setHusbandryFee(0.0);
				
			}else{
				
			}
			*/	if (chargesList.get(0).getImport_empty_basics_payment().equalsIgnoreCase("Term")) {

				chargesList.get(0).setMty_imports_rate40(chargesList.get(0).getMty_imports_rate() * 2);
			} else {

				chargesList.get(0).setMty_imports_rate40(chargesList.get(0).getMty_imports_rate());
			}

			if (chargesList.get(0).getExport_empty_basics_payment().equalsIgnoreCase("Term")) {

				chargesList.get(0).setMty_exports_rate40(chargesList.get(0).getMty_exports_rate() * 2);
			} else {
				chargesList.get(0).setMty_exports_rate40(chargesList.get(0).getMty_exports_rate());
			}

			if (chargesList.get(0).getImport_laden_basics_payment().equalsIgnoreCase("Term")) {

				chargesList.get(0).setLaden_imports_rate40(chargesList.get(0).getLaden_imports_rate() * 2);
			} else {
				chargesList.get(0).setLaden_imports_rate40(chargesList.get(0).getLaden_imports_rate());
			}

			if (disbursementInvoiceDtlBean.getPortCode().contains("CNSHA") || disbursementInvoiceDtlBean.getPortCode().contains("CNDCB")
					|| disbursementInvoiceDtlBean.getPortCode().contains("CNXMN") || disbursementInvoiceDtlBean.getPortCode().contains("CNTAO")
					|| disbursementInvoiceDtlBean.getPortCode().contains("CNNGB") || disbursementInvoiceDtlBean.getPortCode().contains("CNSHK")
					 || disbursementInvoiceDtlBean.getPortCode().contains("CNNSA")) {
				chargesList.get(0).setLaden_exports_rate40(chargesList.get(0).getLaden_exports_rate40());
			} else {
				if (chargesList.get(0).getExport_laden_basics_payment().equalsIgnoreCase("Term")) {

					chargesList.get(0).setLaden_exports_rate40(chargesList.get(0).getLaden_exports_rate() * 2);
				} else {
					chargesList.get(0).setLaden_exports_rate40(chargesList.get(0).getLaden_exports_rate());
				}
			}

			
			/*chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesListAgency, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
					disbursementInvoiceDtlBean.getVoyageCode() ,String.valueOf(iPortSeq),	sPortCode,
					disbursementInvoiceDtlBean.getVoyageCode() ,String.valueOf(iPortSeq),	sPortCode,
					disbursementInvoiceDtlBean.getVoyageCode() ,String.valueOf(iPortSeq),	sPortCode,
					disbursementInvoiceDtlBean.getVoyageCode() ,String.valueOf(iPortSeq),	sPortCode,
					disbursementInvoiceDtlBean.getVoyageCode() ,String.valueOf(iPortSeq),	sPortCode);*/
		}  else if("20050004".equalsIgnoreCase(disbursementInvoiceDtlBean.getAccountHeadCode())){
			
			/*if("PSA".equalsIgnoreCase(sPortCode)){
				int i = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getChargesListPsaTHC, new Object[] { disbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode ,String.valueOf(iPortSeq) },Integer.class);
				
				chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesPsaTHC, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));
				
				chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesPsaTHC, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
						disbursementInvoiceDtlBean.getVoyageCode() ,sPortCode, String.valueOf(iPortSeq));
				
				chargesList.get(0).setM20Cts(chargesList.get(1).getM20C());
				chargesList.get(0).setM40Cts(chargesList.get(1).getM40C());
				chargesList.get(0).setM45Cts(chargesList.get(1).getM45C());
				chargesList.get(0).setD20Cts(chargesList.get(1).getD20C());
				chargesList.get(0).setD40Cts(chargesList.get(1).getD40C());
				chargesList.get(0).setD45Cts(chargesList.get(1).getD45C());
				chargesList.get(0).setR20Cts(chargesList.get(1).getR20C());
				chargesList.get(0).setR40Cts(chargesList.get(1).getR40C());
				chargesList.get(0).setOog20Cts(chargesList.get(1).getOog20C());
				chargesList.get(0).setOog40Cts(chargesList.get(1).getOog40C());
				chargesList.get(0).setRi20Cts(chargesList.get(1).getRi20C());
				chargesList.get(0).setRi40Cts(chargesList.get(1).getRi40C());
				chargesList.get(0).setMh40Cts(chargesList.get(1).getMh40C());
				chargesList.get(0).setRh40Cts(chargesList.get(1).getRh40C());
				chargesList.get(0).setDh40Cts(chargesList.get(1).getDh40C());
				chargesList.get(0).setDi20Cts(chargesList.get(1).getDi20C());
				chargesList.get(0).setDi40Cts(chargesList.get(1).getDi40C());
				chargesList.get(0).setImco20Cts(chargesList.get(1).getImco20C());
				chargesList.get(0).setImco40Cts(chargesList.get(1).getImco40C());
				chargesList.get(0).setMi20Cts(chargesList.get(1).getMi20C());
				chargesList.get(0).setMi40Cts(chargesList.get(1).getMi40C());
				chargesList.get(0).setOogi20Cts(chargesList.get(1).getOogi20C());
				chargesList.get(0).setOogi40Cts(chargesList.get(1).getOogi40C());
				
				chargesList.get(0).setM20Ets(chargesList.get(1).getM20E());
				chargesList.get(0).setM40Ets(chargesList.get(1).getM40E());
				chargesList.get(0).setM45Ets(chargesList.get(1).getM45E());
				chargesList.get(0).setD20Ets(chargesList.get(1).getD20E());
				chargesList.get(0).setD40Ets(chargesList.get(1).getD40E());
				chargesList.get(0).setD45Ets(chargesList.get(1).getD45E());
				chargesList.get(0).setR20Ets(chargesList.get(1).getR20E());
				chargesList.get(0).setR40Ets(chargesList.get(1).getR40E());
				chargesList.get(0).setOog20Ets(chargesList.get(1).getOog20E());
				chargesList.get(0).setOog40Ets(chargesList.get(1).getOog40E());
				chargesList.get(0).setRi20Ets(chargesList.get(1).getRi20E());
				chargesList.get(0).setRi40Ets(chargesList.get(1).getRi40E());
				chargesList.get(0).setMh40Ets(chargesList.get(1).getMh40E());
				chargesList.get(0).setRh40Ets(chargesList.get(1).getRh40E());
				chargesList.get(0).setDh40Ets(chargesList.get(1).getDh40E());
				chargesList.get(0).setDi20Ets(chargesList.get(1).getDi20E());
				chargesList.get(0).setDi40Ets(chargesList.get(1).getDi40E());
				chargesList.get(0).setImco20Ets(chargesList.get(1).getImco20E());
				chargesList.get(0).setImco40Ets(chargesList.get(1).getImco40E());
				chargesList.get(0).setMi20Ets(chargesList.get(1).getMi20E());
				chargesList.get(0).setMi40Ets(chargesList.get(1).getMi40E());
				chargesList.get(0).setOogi20Ets(chargesList.get(1).getOogi20E());
				chargesList.get(0).setOogi40Ets(chargesList.get(1).getOogi40E());
				
				chargesList.get(0).setM20Its(chargesList.get(1).getM20I());
				chargesList.get(0).setM40Its(chargesList.get(1).getM40I());
				chargesList.get(0).setM45Its(chargesList.get(1).getM45I());
				chargesList.get(0).setD20Its(chargesList.get(1).getD20I());
				chargesList.get(0).setD40Its(chargesList.get(1).getD40I());
				chargesList.get(0).setD45Its(chargesList.get(1).getD45I());
				chargesList.get(0).setR20Its(chargesList.get(1).getR20I());
				chargesList.get(0).setR40Its(chargesList.get(1).getR40I());
				chargesList.get(0).setOog20Its(chargesList.get(1).getOog20I());
				chargesList.get(0).setOog40Its(chargesList.get(1).getOog40I());
				chargesList.get(0).setRi20Its(chargesList.get(1).getRi20I());
				chargesList.get(0).setRi40Its(chargesList.get(1).getRi40I());
				chargesList.get(0).setMh40Its(chargesList.get(1).getMh40I());
				chargesList.get(0).setRh40Its(chargesList.get(1).getRh40I());
				chargesList.get(0).setDh40Its(chargesList.get(1).getDh40I());
				chargesList.get(0).setDi20Its(chargesList.get(1).getDi20I());
				chargesList.get(0).setDi40Its(chargesList.get(1).getDi40I());
				chargesList.get(0).setImco20Its(chargesList.get(1).getImco20I());
				chargesList.get(0).setImco40Its(chargesList.get(1).getImco40I());
				chargesList.get(0).setMi20Its(chargesList.get(1).getMi20I());
				chargesList.get(0).setMi40Its(chargesList.get(1).getMi40I());
				chargesList.get(0).setOogi20Its(chargesList.get(1).getOogi20I());
				chargesList.get(0).setOogi40Its(chargesList.get(1).getOogi40I());
				
				chargesList.get(0).setM20A(chargesList.get(0).getM20A()+chargesList.get(1).getM20A());
				chargesList.get(0).setM40A(chargesList.get(0).getM40A()+chargesList.get(1).getM40A());
				chargesList.get(0).setM45A(chargesList.get(0).getM45A()+chargesList.get(1).getM45A());
				chargesList.get(0).setD20A(chargesList.get(0).getD20A()+chargesList.get(1).getD20A());
				chargesList.get(0).setD40A(chargesList.get(0).getD40A()+chargesList.get(1).getD40A());
				chargesList.get(0).setD45A(chargesList.get(0).getD45A()+chargesList.get(1).getD45A());
				chargesList.get(0).setR20A(chargesList.get(0).getR20A()+chargesList.get(1).getR20A());
				chargesList.get(0).setR40A(chargesList.get(0).getR40A()+chargesList.get(1).getR40A());
				chargesList.get(0).setOog20A(chargesList.get(0).getOog20A()+chargesList.get(1).getOog20A());
				chargesList.get(0).setOog40A(chargesList.get(0).getOog40A()+chargesList.get(1).getOog40A());
				chargesList.get(0).setRi20A(chargesList.get(0).getRi20A()+chargesList.get(1).getRi20A());
				chargesList.get(0).setRi40A(chargesList.get(0).getRi40A()+chargesList.get(1).getRi40A());
				chargesList.get(0).setMh40A(chargesList.get(0).getMh40A()+chargesList.get(1).getMh40A());
				chargesList.get(0).setRh40A(chargesList.get(0).getRh40A()+chargesList.get(1).getRh40A());
				chargesList.get(0).setDh40A(chargesList.get(0).getDh40A()+chargesList.get(1).getDh40A());
				chargesList.get(0).setDi20A(chargesList.get(0).getDi20A()+chargesList.get(1).getDi20A());
				chargesList.get(0).setDi40A(chargesList.get(0).getDi40A()+chargesList.get(1).getDi40A());
				chargesList.get(0).setImco20A(chargesList.get(0).getImco20A()+chargesList.get(1).getImco20A());
				chargesList.get(0).setImco40A(chargesList.get(0).getImco40A()+chargesList.get(1).getImco40A());
				chargesList.get(0).setMi20A(chargesList.get(0).getMi20A()+chargesList.get(1).getMi20A());
				chargesList.get(0).setMi40A(chargesList.get(0).getMi40A()+chargesList.get(1).getMi40A());
				chargesList.get(0).setOogi20A(chargesList.get(0).getOogi20A()+chargesList.get(1).getOogi20A());
				chargesList.get(0).setOogi40A(chargesList.get(0).getOogi40A()+chargesList.get(1).getOogi40A());
				
				chargesList.get(0).setM20T(chargesList.get(0).getM20T()+chargesList.get(1).getM20T());
				chargesList.get(0).setM40T(chargesList.get(0).getM40T()+chargesList.get(1).getM40T());
				chargesList.get(0).setM45T(chargesList.get(0).getM45T()+chargesList.get(1).getM45T());
				chargesList.get(0).setD20T(chargesList.get(0).getD20T()+chargesList.get(1).getD20T());
				chargesList.get(0).setD40T(chargesList.get(0).getD40T()+chargesList.get(1).getD40T());
				chargesList.get(0).setD45T(chargesList.get(0).getD45T()+chargesList.get(1).getD45T());
				chargesList.get(0).setR20T(chargesList.get(0).getR20T()+chargesList.get(1).getR20T());
				chargesList.get(0).setR40T(chargesList.get(0).getR40T()+chargesList.get(1).getR40T());
				chargesList.get(0).setOog20T(chargesList.get(0).getOog20T()+chargesList.get(1).getOog20T());
				chargesList.get(0).setOog40T(chargesList.get(0).getOog40T()+chargesList.get(1).getOog40T());
				chargesList.get(0).setRi20T(chargesList.get(0).getRi20T()+chargesList.get(1).getRi20T());
				chargesList.get(0).setRi40T(chargesList.get(0).getRi40T()+chargesList.get(1).getRi40T());
				chargesList.get(0).setMh40T(chargesList.get(0).getMh40T()+chargesList.get(1).getMh40T());
				chargesList.get(0).setRh40T(chargesList.get(0).getRh40T()+chargesList.get(1).getRh40T());
				chargesList.get(0).setDh40T(chargesList.get(0).getDh40T()+chargesList.get(1).getDh40T());
				chargesList.get(0).setDi20T(chargesList.get(0).getDi20T()+chargesList.get(1).getDi20T());
				chargesList.get(0).setDi40T(chargesList.get(0).getDi40T()+chargesList.get(1).getDi40T());
				chargesList.get(0).setImco20T(chargesList.get(0).getImco20T()+chargesList.get(1).getImco20T());
				chargesList.get(0).setImco40T(chargesList.get(0).getImco40T()+chargesList.get(1).getImco40T());
				chargesList.get(0).setMi20T(chargesList.get(0).getMi20T()+chargesList.get(1).getMi20T());
				chargesList.get(0).setMi40T(chargesList.get(0).getMi40T()+chargesList.get(1).getMi40T());
				chargesList.get(0).setOogi20T(chargesList.get(0).getOogi20T()+chargesList.get(1).getOogi20T());
				chargesList.get(0).setOogi40T(chargesList.get(0).getOogi40T()+chargesList.get(1).getOogi40T());
				
				chargesList.get(0).setStevedore(chargesList.get(1).getStevedore());
				chargesList.get(0).setGeneralMertic(chargesList.get(1).getGeneralMertic());
				chargesList.get(0).setMuntajatCargo(chargesList.get(1).getMuntajatCargo());
				
				chargesList.get(0).setTotal(chargesList.get(0).getM20A()+
											chargesList.get(0).getM40A()+
											chargesList.get(0).getM45A()+
											chargesList.get(0).getD20A()+
											chargesList.get(0).getD40A()+
											chargesList.get(0).getD45A()+
											chargesList.get(0).getR20A()+
											chargesList.get(0).getR40A()+
											chargesList.get(0).getOog20A()+
											chargesList.get(0).getOog40A()+
											chargesList.get(0).getRi20A()+
											chargesList.get(0).getRi40A()+
											chargesList.get(0).getMh40A()+
											chargesList.get(0).getRh40A()+
											chargesList.get(0).getDh40A()+
											chargesList.get(0).getDi20A()+
											chargesList.get(0).getDi40A()+
											chargesList.get(0).getImco20A()+
											chargesList.get(0).getImco40A()+
											chargesList.get(0).getMi20A()+
											chargesList.get(0).getMi40A()+
											chargesList.get(0).getOogi20A()+
											chargesList.get(0).getOogi40A());
				
				
				chargesList.remove(1);
			}
			else{*/
				/*int i = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.getChargesListTHC,new Object[] { disbursementInvoiceDtlBean.getVoyageCode(),
						sPortCode ,String.valueOf(iPortSeq) },Integer.class);
				
				chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesTHC, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class));*/
			
				chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesListTHC, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
						disbursementInvoiceDtlBean.getVoyageCode() ,sPortCode, String.valueOf(iPortSeq));
				
				
				
			/*}*/
			
			
		} 
		// ADDED BY MOHAMED FOR FREIGHT TAX CHARGES 
		else if ("20050002".equalsIgnoreCase(disbursementInvoiceDtlBean.getAccountHeadCode())) {
			ProvisionalAllocationBean frightbean = new ProvisionalAllocationBean();
			String FreightTaxcheck = "select count(*) as count from estimates_dtl where costtype ='Freight Tax' and VOYAGE_CODE = ? and journal_no is not null and journal_no !='' ";
			Integer FreightTaxDuplicateCount = jdbcTemplate.queryForObject(FreightTaxcheck, new Object[] { disbursementInvoiceDtlBean.getVoyageCode() }, Integer.class);

			if (FreightTaxDuplicateCount > 0) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_FreightTax_List,
						new Object[] { disbursementInvoiceDtlBean.getVoyageCode() });

				double totalteus = 0.0;
				for (Map row : rows) {
					frightbean = new ProvisionalAllocationBean();
					disbursementInvoiceDtlBean.setSector_wise_rate(row.get("sector_wise_rate").toString());
					totalteus = totalteus + Double.parseDouble(row.get("sector_wise_rate").toString());
					// pol,pod,loading_id,twenty_s,forty_s,no_of_teus,rate,sector_wise_rate

					frightbean.setPol(row.get("pol").toString());
					frightbean.setPod(row.get("pod").toString());
					frightbean.setLoading_id(row.get("loading_id").toString());
					frightbean.setTwenty_s(row.get("twenty_s").toString());
					frightbean.setForty_s(row.get("forty_s").toString());
					frightbean.setNo_of_teus(row.get("no_of_teus").toString());
					frightbean.setTax_rate(row.get("rate").toString());
					frightbean.setSector_wise_rate(row.get("sector_wise_rate").toString());
					chargesList.add(frightbean);

				}
				frightbean = new ProvisionalAllocationBean();
				// GET_FreightTax_invoiceamt
				String invoiceamt = "";
				invoiceamt = jdbcTemplate.queryForObject(DisbursementAccountingQueryUtil.GET_FreightTax_invoiceamt, new Object[] { disbursementInvoiceDtlBean.getVoyageCode() },
						String.class);

				// Parse invoiceamt to double
				double invoiceAmtDouble = Double.parseDouble(invoiceamt);

				// Calculate total amount
				double totalAmount = totalteus + invoiceAmtDouble;

				// Calculate FreightTaxamt
				double freightTaxAmt = (totalAmount * 1.5) / 100;

				frightbean.setTotalteus(totalteus);
				frightbean.setInvoiceAmtDouble(invoiceAmtDouble);
				frightbean.setTotalAmount(totalAmount);
				frightbean.setFreightTaxAmt(freightTaxAmt);

				chargesList.add(frightbean);

			} else {
				chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesList, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class),
						disbursementInvoiceDtlBean.getAccountHeadCode(), disbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq),
						disbursementInvoiceDtlBean.getAccountHeadCode(), disbursementInvoiceDtlBean.getVoyageCode(), sPortCode, iPortSeq,
						disbursementInvoiceDtlBean.getInvoiceNo());
			}
		}
		//end 
		
			// ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)

			else if ("20050032".equalsIgnoreCase(disbursementInvoiceDtlBean.getAccountHeadCode())) {

				chargesList = jdbcTemplate.query(DisbursementAccountingQueryUtil.GET_ITT_CHARGES_BREAKUP, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class),
						disbursementInvoiceDtlBean.getVoyageCode(), sPortCode, String.valueOf(iPortSeq));

			}

			// END
		
		else{
		chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.getChargesList, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
				disbursementInvoiceDtlBean.getAccountHeadCode(),
				disbursementInvoiceDtlBean.getVoyageCode(),
				sPortCode ,String.valueOf(iPortSeq),
				disbursementInvoiceDtlBean.getAccountHeadCode(),
				disbursementInvoiceDtlBean.getVoyageCode(),
				sPortCode ,iPortSeq,disbursementInvoiceDtlBean.getInvoiceNo());
		}
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return chargesList;
	}
	
	@Override
	public List<ProvisionalAllocationBean> getAllocateCharges(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) {
		List<ProvisionalAllocationBean> chargesList = new ArrayList<>();
		String sPortCode = null;
		int iPortSeq = 0;
		
		try{
		if (disbursementInvoiceDtlBean.getPortCode() != null && !disbursementInvoiceDtlBean.getPortCode().trim().isEmpty()) {
			String portArr[] = disbursementInvoiceDtlBean.getPortCode().trim().split("-");
			iPortSeq = Integer.parseInt(portArr[0].trim());
			sPortCode = portArr[1];
		}
		
		
		chargesList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GETALLOCATEDCHARGESLIST, new BeanPropertyRowMapper<>(ProvisionalAllocationBean.class), 
				disbursementInvoiceDtlBean.getAccountHeadCode(),
				disbursementInvoiceDtlBean.getVoyageCode()
				 ,iPortSeq,
				disbursementInvoiceDtlBean.getAccountHeadCode(),
				disbursementInvoiceDtlBean.getVoyageCode()
			   ,iPortSeq);
		
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return chargesList;
	}
	


@Override
	public DisbursementInvoiceDtlBean deletePIA(String PIANo) throws CustomException {

		//boolean issucces = false;
	String message= "";
	DisbursementInvoiceDtlBean newbean1 = new DisbursementInvoiceDtlBean();

		String maxPIANo;
		int value = 0;
		String desc ="",rotationNo ="";
		String voyage = "", port = "", portSeq = "";
		try {
			
			maxPIANo =jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_PIA_NUM,new Object[] {},String.class);
			
			if(!PIANo.contains("GPDA") && !PIANo.contains("SIGPDA")) {
				
				if (maxPIANo.equals(PIANo))
				{
				desc = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DESC, new Object[] { PIANo },String.class);
				
				if (desc.contains("System Invoice Approval "))
				{
					rotationNo = desc.substring(24);
					
					if ( !rotationNo.equals(null) && !rotationNo.equals(""))
					{
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_TRANS_VOYAGE_INVOICE_APPROVAL_CONT, new Object[] { rotationNo , PIANo });
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_TRANS_VOYAGE_INVOICE_APPROVAL, new Object[] { rotationNo , PIANo });
						
						jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_pia_gener_inv_appr, new Object[] { rotationNo });

					}
				}
					
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PIA_GL, new Object[] { PIANo });
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PIA_DTL, new Object[] { PIANo });
				
				// ADDED BY SUNDAR DRAFT STATUS CHANGE
				
				int draftCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DRAFT_COUNT_FOR_DELETED_PIA, new Object[] { PIANo.trim() }, Integer.class);
				
				if (draftCount > 0) {
					
					String draftNo = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DRAFT_NO_FOR_DELETED_PIA,new Object[] { PIANo.trim() },String.class);
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DRAFT_STATUS, new Object[] { draftNo });
					
				}
				
				
				// ADDED BY SUNDAR FILES DELETE FROM DB & SERVER
				
				int filesCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_VPA_ATTACHMENT_CNT, new Object[] { PIANo.trim() }, Integer.class);
				
				if(filesCount > 0) {
					
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_VPA_ATTACHMENT_FILES, new Object[] { PIANo });
					deleteSavedFile(PIANo);
					
				}
				
				// END
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PIA_HDR, new Object[] { PIANo });
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_PORT_EXP, new Object[] { PIANo });
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_AGENCY_EXP, new Object[] { PIANo });
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_OTHER_EXP, new Object[] { PIANo });
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.REMOVE_PIA_THC_EXP, new Object[] { PIANo });
				
				// END
				
				// ADDED BY SUNDAR 

				int portTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (portTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_PORT_TARIFF_PIA, new Object[] { PIANo.trim() });

				}

				int agencyTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_AGENCY_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (agencyTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_AGENCY_TARIFF_PIA, new Object[] { PIANo.trim() });

				}
				
				int otherExpensesTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_OTHER_EXPENSES_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);
				
				if (otherExpensesTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_OTHER_EXPENSES_TARIFF_PIA, new Object[] { PIANo.trim() });

				}
				
				int thcExpensesTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_THC_EXPENSES_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (thcExpensesTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_THC_EXPENSES_TARIFF_PIA, new Object[] { PIANo.trim() });

				}
				
			// END

				newbean1.setMessage( "Deleted Successfully");
				}
				
			}
			
			// ADDED BY SUGAND
			else if(PIANo.contains("GPDA") || PIANo.contains("SIGPDA")){
				
				// ADDED BY SUNDAR

				int count = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DA_PDA_DS_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (count > 0) {

					voyage = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_VOYAGE_FOR_PDA, new Object[] { PIANo.trim() }, String.class);

					port = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_FOR_PDA, new Object[] { PIANo.trim() }, String.class);

					portSeq = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PORTSEQ_FOR_PDA, new Object[] { PIANo.trim() }, String.class);
					
					if (!voyage.equalsIgnoreCase("") && !port.equalsIgnoreCase("") && !portSeq.equalsIgnoreCase("")) {

						int countForDA = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_DA_PDA_DS_CNT_UPDATE, new Object[] { voyage.trim(), port.trim(), portSeq.trim() },
								Integer.class);

						if (countForDA > 0) {

							jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_DA_STATUS_PDA, new Object[] { voyage.trim(), port.trim(), portSeq.trim() });

						}

					}

				}

				// END
				

				// ADDED BY SUNDAR FILES DELETE FROM DB & SERVER

				int filesCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_VPA_ATTACHMENT_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (filesCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_VPA_ATTACHMENT_FILES, new Object[] { PIANo });
					deleteSavedFile(PIANo);

				}
				
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PDA_DTL, new Object[] { PIANo });
				jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PDA_HDR, new Object[] { PIANo });
				
				int filescount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_LEDGER_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if(filescount>0){
					jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PDA_LEDGER, new Object[] { PIANo });
				
				}

				// END

            // ADDED BY SUNDAR 

				int portTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_PORT_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (portTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_PORT_TARIFF, new Object[] { PIANo.trim() });

				}

				int agencyTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_AGENCY_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (agencyTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_AGENCY_TARIFF, new Object[] { PIANo.trim() });

				}
				
				int otherExpensesTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_OTHER_EXPENSES_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);
				
				if (otherExpensesTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_OTHER_EXPENSES_TARIFF, new Object[] { PIANo.trim() });

				}
				
				int thcExpensesTariffCount = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_THC_EXPENSES_TARIFF_CNT, new Object[] { PIANo.trim() }, Integer.class);

				if (thcExpensesTariffCount > 0) {

					jdbcTemplate.update(DisbursementInvoiceQueryUtil.UPDATE_THC_EXPENSES_TARIFF, new Object[] { PIANo.trim() });

				}
				
			// END

newbean1.setMessage( "Deleted Successfully");
				
			}
			
			//END
			else
			{
				newbean1.setMessage("Currently this is not the last PIA. Hence not deleted.");
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return newbean1;
	}

@Override
public List<DisbursementInvoiceBean> getvoyageUnallocatedList(DisbursementInvoiceBean invoiceBean) {
	List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
	List<DisbursementInvoiceBean> lDisbursementInvoiceList1 = new ArrayList<>();
	DisbursementInvoiceBean lDisbursementInvoice = new DisbursementInvoiceBean();
	
	String whereCond = "";
	try {
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		if (invoiceBean.getAccountHeadCode() != null && !invoiceBean.getAccountHeadCode().isEmpty()) {
			whereCond = whereCond + " and account_head='" + invoiceBean.getAccountHeadCode() + "'";
		}
		if (invoiceBean.getVessel() != null && !invoiceBean.getVessel().isEmpty()){
			whereCond = whereCond + " and vessel_code='" + invoiceBean.getVessel() + "'";
		}
		if (invoiceBean.getVoyage() != null && !invoiceBean.getVoyage().isEmpty()){
			whereCond = whereCond + " and voyage_code='" + invoiceBean.getVoyage() + "'";
		}
		
		 lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST + whereCond ,
				new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
		 
		/* lDisbursementInvoiceList1 = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE + whereCond ,
					new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));*/
		 
		 /*lDisbursementInvoice.setDisbursementInvoiceList(lDisbursementInvoiceList);
		 lDisbursementInvoice.setDisbursementInvoiceListTerm(lDisbursementInvoiceList1);*/
		 

	} catch (Exception e) {
		e.printStackTrace();
	}
	return lDisbursementInvoiceList;

}

@Override
public DisbursementInvoiceBean getvoyageUnallocatedList1(DisbursementInvoiceBean invoiceBean) {
	List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
	List<DisbursementInvoiceBean> lDisbursementInvoiceList1 = new ArrayList<>();
	List<DisbursementInvoiceBean> lDisbursementInvoiceListNew = new ArrayList<>();
	List<DisbursementInvoiceBean> lDisbursementInvoiceListNew1 = new ArrayList<>();
	DisbursementInvoiceBean lDisbursementInvoice = new DisbursementInvoiceBean();
	
	String whereCond = "",whereCond1 ="",whereCond2="";
	try {
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		if (invoiceBean.getAccountHeadCode() != null && !invoiceBean.getAccountHeadCode().isEmpty()) {
			whereCond = whereCond + " and account_head='" + invoiceBean.getAccountHeadCode() + "'";
			whereCond1 = whereCond1 + " and account_head='" + invoiceBean.getAccountHeadCode() + "'";
		}
		if (invoiceBean.getVessel() != null && !invoiceBean.getVessel().isEmpty()){
			whereCond = whereCond + " and vessel_code='" + invoiceBean.getVessel() + "'";
			whereCond1 = whereCond1 + " and vessel_code='" + invoiceBean.getVessel() + "'";
			whereCond2 = whereCond2 + " and vessel_code='" + invoiceBean.getVessel() + "'";
		}
		if (invoiceBean.getVoyage() != null && !invoiceBean.getVoyage().isEmpty()){
			whereCond = whereCond + " and voyage_code='" + invoiceBean.getVoyage() + "'";
			whereCond1 = whereCond1 + " and voyage_code='" + invoiceBean.getVoyage() + "'";
			whereCond2 = whereCond2 + " and vessel_code='" + invoiceBean.getVessel() + "'";
		}
		
		if(invoiceBean.getFromDate() != null && !invoiceBean.getFromDate().equalsIgnoreCase("")) {
			whereCond = whereCond + " and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy')";
			whereCond1 = whereCond1 + " and ledger_dt between to_date('" + invoiceBean.getFromDate() + "','dd/mm/yyyy')";
			if(invoiceBean.getToDate()==null || invoiceBean.getToDate().equalsIgnoreCase("")) {
				whereCond = whereCond + " and now()";
				whereCond1 = whereCond1 + " and now()";
			}
		}
		
		if(invoiceBean.getToDate()!=null && !invoiceBean.getToDate().equalsIgnoreCase("")) {
			whereCond = whereCond + " and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy')";
			whereCond1 = whereCond1 + " and to_date('" + invoiceBean.getToDate() + "','dd/mm/yyyy')";
		}
		
		if (invoiceBean.getCompanyCode() != null && !invoiceBean.getCompanyCode().isEmpty()) {
			whereCond = whereCond + " and company_code='" + invoiceBean.getCompanyCode() + "'";
		}
		
		
		
			if (invoiceBean.getPort() != null && !invoiceBean.getPort().equalsIgnoreCase("")) {

				String port[] = invoiceBean.getPort().split(",");
				for (int i = 0; i < port.length; i++) {

					lDisbursementInvoiceListNew = jdbcTemplate.query(
							DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH_PORT + " and  port_code in ('" + port[i] + "')" + whereCond + "  order by vessel_code,voyage_code,account_head,4 ",
							new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));

					lDisbursementInvoiceList.addAll(lDisbursementInvoiceListNew);

					lDisbursementInvoiceListNew1 = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH_PORT + whereCond1
							+ "  order by vessel_code,voyage_code,account_head,4 ", new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class), port[i]);

					lDisbursementInvoiceList1.addAll(lDisbursementInvoiceListNew1);

				}

			} else {

				/*lDisbursementInvoiceList = jdbcTemplate.query(
						DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH + whereCond + "  order by vessel_code,voyage_code,account_head,4 ",
						new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));*/
				
				if (invoiceBean.getAccountHeadCode().trim() != null && !invoiceBean.getAccountHeadCode().trim().equalsIgnoreCase("")) {
					
					lDisbursementInvoiceList = jdbcTemplate.query(
							DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH1(invoiceBean, whereCond2),new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));

					lDisbursementInvoiceList1 = jdbcTemplate.query(
							DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH + whereCond1 + "  order by vessel_code,voyage_code,account_head,4 ",
							new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
					
				} else {
					
					lDisbursementInvoiceList = jdbcTemplate.query(
							DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_SEARCH(invoiceBean, whereCond),new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));

					lDisbursementInvoiceList1 = jdbcTemplate.query(
							DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_UNALLOC_VOYAGE_LIST_TERM_WISE_SEARCH + whereCond1 + "  order by vessel_code,voyage_code,account_head,4 ",
							new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
					
				}
				
			}
			
			Double openingbalancebc =0.0;
			if (invoiceBean.getAccountHeadCode() != null && !invoiceBean.getAccountHeadCode().isEmpty()) {
				 openingbalancebc = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_OPENING_BALANCE_BC,new Object[] {invoiceBean.getCompanyCode(),invoiceBean.getFromDate(),invoiceBean.getToDate(),invoiceBean.getAccountHeadCode()},Double.class);
			}else {
				 openingbalancebc = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_OPENING_BALANCE_BC_WITHOUT_ACC,new Object[] {invoiceBean.getCompanyCode(),invoiceBean.getFromDate(),invoiceBean.getToDate()},Double.class);
			}
			
		
	     lDisbursementInvoice.setOpeningbalancebc(openingbalancebc);
		 lDisbursementInvoice.setDisbursementInvoiceList(lDisbursementInvoiceList);
		 lDisbursementInvoice.setDisbursementInvoiceListTerm(lDisbursementInvoiceList1);
		 

	} catch (Exception e) {
		e.printStackTrace();
	}
	return lDisbursementInvoice;

}

public boolean chkExchnageRate(DisbursementInvoiceBean objDisbursementInvoiceBean){
	boolean isValid = false , hdrValid = false, dtlValid = true;
	try {
		
		if(objDisbursementInvoiceBean != null){
			
			if(objDisbursementInvoiceBean.getExchangeRate() > 0 && !"".equalsIgnoreCase(objDisbursementInvoiceBean.getCurrency()) && objDisbursementInvoiceBean.getCurrency() != null){
				
				List<CommonUtilityBean> bean = jdbcTemplate.query(CommonUtilityQueryUtil.GET_EXCHANGE_RATE_WITH_CURR,	new Object[]{objDisbursementInvoiceBean.getCurrency()}, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
				
				if(objDisbursementInvoiceBean.getExchangeRate() >= bean.get(0).getFromCurrency() && objDisbursementInvoiceBean.getExchangeRate() <= bean.get(0).getToCurrency()){
					 
					hdrValid = true;
				}
				
				
				if(objDisbursementInvoiceBean.getPurchaseInvoiceDetail().size() > 0){
					
					List<DisbursementInvoiceDtlBean> alDetailList = objDisbursementInvoiceBean.getPurchaseInvoiceDetail();
					
					for (DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean : alDetailList) {
						
						List<CommonUtilityBean> bean1 = jdbcTemplate.query(CommonUtilityQueryUtil.GET_EXCHANGE_RATE_WITH_CURR, new Object[]{objDisbursementInvoiceDtlBean.getCurrency()},	new BeanPropertyRowMapper<>(CommonUtilityBean.class));
						
						if(objDisbursementInvoiceDtlBean.getExchangeRate() >= bean1.get(0).getFromCurrency() && objDisbursementInvoiceDtlBean.getExchangeRate() <= bean1.get(0).getToCurrency()){
							 
						}else{
							
							dtlValid = false;
						}
					}
					
				}else{
					dtlValid = false;
					
				}
			}
		}
		
		isValid = hdrValid && dtlValid;
		
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
	
	return isValid;
}

@Override
public List<DisbursementInvoiceBean> getDisbursemenrInvoiceListAll(String formCode, String userId) {
	List<DisbursementInvoiceBean> lDisbursementInvoiceList = new ArrayList<>();
	try {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 lDisbursementInvoiceList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.GET_DISBURSEMENT_INVOICE_ALL_LIST,new Object[] {userDetails.getUserId(),userDetails.getUserId(),userDetails.getUserId()},
				new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
		
		 String maxPIAnum = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_PIA_NUM,new Object[] {},String.class);
		 //String maxPDAnum = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_MAX_PDA_NUM,new Object[] {},String.class);

		 for (DisbursementInvoiceBean objDisbursementInvoiceBean : lDisbursementInvoiceList) {
			
				if (objDisbursementInvoiceBean.getPuchaseInvoiceNo().equals(maxPIAnum)) {
					objDisbursementInvoiceBean.setDelete(true);
				}
				else
				{
					objDisbursementInvoiceBean.setDelete(false);
				}
				

		 }

	} catch (Exception e) {
		e.printStackTrace();
	}
	return lDisbursementInvoiceList;

}



@Override
public void insertFiles(String piano, String originalFilename, String filepath) {
	// TODO Auto-generated method stub

	try {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
		 	jdbcTemplate.update(DisbursementInvoiceQueryUtil.INSERT_FILES, new Object[] { piano, originalFilename,filepath });
		 
	}catch (Exception se) {
		se.printStackTrace();
		throw se;
	}
	

}

	@Override
	public List<DisbursementInvoiceBean> getPortList(String voyage) {

		List<DisbursementInvoiceBean> lDisbursementInvoiceBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_PORT_LIST, new Object[] { voyage });
			for (Map row : rows) {
				DisbursementInvoiceBean bean = new DisbursementInvoiceBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_name"));
				lDisbursementInvoiceBean.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return lDisbursementInvoiceBean;
	}
	
	// ADDED BY SUNDAR FOR DELETE SERVER FILES

	public void deleteSavedFile(String disbursementNo) {
		try {
			String filepath = ConfigurationProps.vpaPath + "/" + disbursementNo;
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

	// END

	@Override
	public List<DisbursementInvoiceBean> getSmileCcgSeviceVoyagesList() throws CustomException {
		List<DisbursementInvoiceBean> supplierList = null;
		try {
			supplierList = jdbcTemplate.query(DisbursementInvoiceQueryUtil.sGetVoyageList, new BeanPropertyRowMapper<>(DisbursementInvoiceBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return supplierList;
	}
	
	@Override
	public List getPortList1() {

		List<DisbursementInvoiceBean> lDisbursementInvoiceBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.GET_PORT_LIST1);
			for (Map row : rows) {
				DisbursementInvoiceBean bean = new DisbursementInvoiceBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_name"));
				lDisbursementInvoiceBean.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return lDisbursementInvoiceBean;
	}

	@Override
	public List<String> getWPRDisabledAccountHeads() throws CustomException {
		List<String> supplierList = new ArrayList<>();
		try {
			supplierList = jdbcTemplate.queryForList(DisbursementInvoiceQueryUtil.WPR_DISABLED_ACCOUNT_HEADS, String.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return supplierList;
	}



	@Override
	public void insertInvoiceFile(String invoiceNo, List<String> fileNames, String filePath) {
		for(String fileName : fileNames){
			insertFiles(invoiceNo,fileName, filePath);
	    }
	}



	@Override
	public void deleteInvoice(String invoiceNo) {
	    
	    String folderPath = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_FILE_PATH, new Object[] { invoiceNo }, String.class);
		if(folderPath == null) {
			folderPath = ConfigurationProps.vpaPath +"/" + invoiceNo;
		}
		
		objCommonUtilityDAO.deleteUploadFiles(folderPath);
		
		try {
			deletePIA(invoiceNo);
		} catch(Exception e) { }
		
		jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PIA_GL, new Object[] { invoiceNo });
		jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_VPA_ATTACHMENT_FILES, new Object[] { invoiceNo } );
		jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PIA_DTL, new Object[] { invoiceNo } );
		jdbcTemplate.update(DisbursementInvoiceQueryUtil.DELETE_PIA_HDR, new Object[] { invoiceNo });
	}
	
}
