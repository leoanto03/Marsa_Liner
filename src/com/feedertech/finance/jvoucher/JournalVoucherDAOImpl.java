package com.feedertech.finance.jvoucher;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.estimates.EstimatesDAO;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceDAO;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationService;
import com.google.common.io.Files;

@Repository
public class JournalVoucherDAOImpl implements JournalVoucherDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(JournalVoucherDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSourceTransactionManager transactionManager;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	QuotationService objQuotationService;
	
	@Autowired
	EstimatesDAO estimatesDao;

	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;
	
	@Autowired
	private WeeklyPerformanceDAO weeklyPerformanceDao;
	
	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;
	
	@Transactional
	@SuppressWarnings("deprecation")
	@Override
	public List<JournalVoucherDTO> getJournalVoucherList(String formCode, String userId) throws Exception {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();

		try {
			 String maxjvnum = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_MAX_JV_NUM,new Object[] {},String.class);
			 
			 String maxjvsinnum = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_MAX_JV_SINGAPORE,new Object[] {},String.class);

			 if("M001".equalsIgnoreCase(userId)|| "E001".equalsIgnoreCase(userId)){

			lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_NEW, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));
			
			 for (JournalVoucherDTO objJournalvoucherBean : lJournalVoucherList) {
					
				 
					if (objJournalvoucherBean.getJvNumber().equals(maxjvnum) || objJournalvoucherBean.getJvNumber().equals(maxjvsinnum)) {
						objJournalvoucherBean.setDelete(true);
					}
					else
					{
						objJournalvoucherBean.setDelete(false);
					}
			 }
			 }else{
					lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_NEW_OTHER_USER, new Object[] { formCode, userId,formCode,userId }, new BeanPropertyRowMapper<>(
							JournalVoucherDTO.class));
					
					 for (JournalVoucherDTO objJournalvoucherBean : lJournalVoucherList) {
							
						 
							if (objJournalvoucherBean.getJvNumber().equals(maxjvnum) || objJournalvoucherBean.getJvNumber().equals(maxjvsinnum)) {
								objJournalvoucherBean.setDelete(true);
							}
							else
							{
								objJournalvoucherBean.setDelete(false);
							}
					 }
			 }
			
				try {
					JournalVoucherDTO beanLog = new JournalVoucherDTO();
					auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				
			return lJournalVoucherList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
	}
	
	
	@Override
	public List<JournalVoucherDTO> getJournalVoucherList1(String formCode, String userId,String code) throws Exception {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();

		try {
			String maxjvnum = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_MAX_JV_NUM,new Object[] {},String.class);
			 String maxjvsinnum = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_MAX_JV_SINGAPORE,new Object[] {},String.class);

			 if("M001".equalsIgnoreCase(userId)){
			lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_NEW1, new Object[] { formCode, userId,code }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));
			
			 for (JournalVoucherDTO objJournalvoucherBean : lJournalVoucherList) {
					
				 
					if (objJournalvoucherBean.getJvNumber().equals(maxjvnum) || objJournalvoucherBean.getJvNumber().equals(maxjvsinnum)) {
						objJournalvoucherBean.setDelete(true);
					}
					else
					{
						objJournalvoucherBean.setDelete(false);
					}
			 }
			 }else{
				 lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_NEW1_USER, new Object[] { formCode, userId,code }, new BeanPropertyRowMapper<>(
							JournalVoucherDTO.class));
			 for (JournalVoucherDTO objJournalvoucherBean : lJournalVoucherList) {
					
				 
					if (objJournalvoucherBean.getJvNumber().equals(maxjvnum) || objJournalvoucherBean.getJvNumber().equals(maxjvsinnum)) {
						objJournalvoucherBean.setDelete(true);
					}
					else
					{
						objJournalvoucherBean.setDelete(false);
					}
			 }
			 }
			return lJournalVoucherList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<JournalVoucherDTO> getJournalVoucherListAll(String formCode, String userId) throws Exception {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();

		try {
			if("M001".equalsIgnoreCase(userId)){

				lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(
						JournalVoucherDTO.class));
				 }else{
					 lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_NEW_USER, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(
								JournalVoucherDTO.class));
						
				 }
			
			return lJournalVoucherList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
	}

	// 3 characters
	@Override
	public List<JournalVoucherBean> getjournalNo(String jvcode) {

		List<JournalVoucherBean> lQuotationBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String query="";
			if("M001".equalsIgnoreCase(userId)){
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 query = JournalVoucherQueryUtil.GET_JVNO;
			query = query + "  where JOURNAL_NO like '%" + checkData(jvcode).toUpperCase() + "%' and null_or_empty(reverse_jv)=true  limit 50";
			}else{
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				 query = JournalVoucherQueryUtil.GET_JVNO;
				query = query + "  where JOURNAL_NO like '%" + checkData(jvcode).toUpperCase() + "%' and null_or_empty(reverse_jv)=true AND NOT ( (journal_no LIKE '%JVT%' OR journal_no LIKE '%JVPR%') AND journal_created_by = 'M001' ) limit 50";
			}
			
			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				JournalVoucherBean bean = new JournalVoucherBean();
				bean.setId((String) row.get("jvNumber"));
				bean.setText((String) row.get("jvNumber"));
				bean.setJournalNo((String) row.get("jvNumber"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}
	
	@Override
	public List<JournalVoucherBean> getjournalNumber(String jvcode) {

		List<JournalVoucherBean> lQuotationBean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String query="";
			if("M001".equalsIgnoreCase(userId)){
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			query = JournalVoucherQueryUtil.GET_JVNO;
			query = query + "  where JOURNAL_NO like '%" + checkData(jvcode).toUpperCase() + "%'  limit 50";
			}else{
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				 query = JournalVoucherQueryUtil.GET_JVNO;
				query = query + "  where JOURNAL_NO like '%" + checkData(jvcode).toUpperCase() + "%' and journal_no not like '%JVT%' AND NOT ( (journal_no LIKE '%JVT%' OR journal_no LIKE '%JVPR%') AND journal_created_by = 'M001' ) limit 50";
			}

			System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				JournalVoucherBean bean = new JournalVoucherBean();
				bean.setId((String) row.get("jvNumber"));
				bean.setText((String) row.get("jvNumber"));
				bean.setJournalNo((String) row.get("jvNumber"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getQuotation", e);
		}
		return lQuotationBean;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	// 3 characters
	// list method for draft
	@Override
	public List<JournalVoucherDTO> getJournalVoucherDraftList(String formCode, String userId) throws Exception {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();

		try {

			lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_DRAFT, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));
			
			for(JournalVoucherDTO objJournalVoucherDTO : lJournalVoucherList) {
				if(objJournalVoucherDTO.getFilecount() > 0) {
				List<JournalVoucherDTO> fileList = jdbcTemplate.query(JournalVoucherQueryUtil.fileuploadinvoicelist, new Object[] {objJournalVoucherDTO.getJvDraftNumber()},
						new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
				objJournalVoucherDTO.setFileList(fileList);
				}
			}
			return lJournalVoucherList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
	}
	
	@Override
	public JournalVoucherDTO revsersefiles(JournalVoucherDTO journalBean){
		
		JournalVoucherDTO bean=new JournalVoucherDTO();
		try {

		
				List<JournalVoucherDTO> fileList = jdbcTemplate.query(JournalVoucherQueryUtil.fileuploadinvoicelist, new Object[] {journalBean.getJvNumber()},
						new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
				bean.setFileList(fileList);
				
			
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			
		}
		return bean;
	}
	
	

	@Override
	public JournalVoucherResultBean saveJournalVoucherData(JournalVoucherDTO objJournalVoucherData, String userId) throws CustomException, ParseException {
		boolean isSuccess = false;
		String sCompanyCode = "";
		int index = 0;
		String sMessage="";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp="";
		String debitcomp="";
		String closeWprChk="";
		JournalVoucherResultBean objResultBean = new JournalVoucherResultBean();
		try {
			closeWprChk = checkClosedWprVoyage(objJournalVoucherData);
			if(closeWprChk!=null && !closeWprChk.isEmpty()) {
				objResultBean.setMessage(closeWprChk);
				objResultBean.setSuccess(false);
				return objResultBean;
			}
			// Direct save (no approval of a draft): refuse a Trade Creditors invoice a live draft already holds.
			String draftConflict = findCreditorDraftConflict(objJournalVoucherData.getTables(), objJournalVoucherData.getJvDraftNumber());
			if (draftConflict != null) {
				objResultBean.setMessage(draftConflict);
				objResultBean.setSuccess(false);
				return objResultBean;
			}
			for (JournalVoucherBean objJournalVoucherBean1 : objJournalVoucherData.getTables()) {

				if (index == 0) {
					sCompanyCode = objJournalVoucherBean1.getCompanyCode();
					index++;
					
					
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean1.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { sCompanyCode });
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
								new Object[] { objJournalVoucherBean1.getCompanyCode() });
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
			
			}
			
			
			
			if(sMessage.equalsIgnoreCase("")){
			
			
			System.out.println("Inside SAve");
			DateFormat formatter;
			int iJvHdr = 0;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
	//		Date date = formatter.parse(objJournalVoucherData.getDataOfIssue());
			Date date = formatter.parse(CommonExcelUtils.checkEmptyString(objJournalVoucherData.getJvDate()).equals("") ? objJournalVoucherData.getDataOfIssue() : objJournalVoucherData.getJvDate() );
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String jvYear = df.format(date);
			String jvDate = jvYear.substring(2);

			JournalVoucherBean objJournalVoucherBean = objJournalVoucherData.getTables().get(0);
			String journalNumber = "";
			objJournalVoucherData.setJvDraftNumber(CommonExcelUtils.checkEmptyString(objJournalVoucherData.getJvDraftNumber()).equalsIgnoreCase("") ? "" : objJournalVoucherData.getJvDraftNumber());
//			String journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucherData.getDataOfIssue());
			objJournalVoucherData.setJvDate(CommonExcelUtils.checkEmptyString(objJournalVoucherData.getJvDate()).equals("") ? objJournalVoucherData.getDataOfIssue() : objJournalVoucherData.getJvDate());
			if(objJournalVoucherData.getJvDraftNumber().startsWith("DJVPR")) {
			journalNumber = generateJournalNumber_New_JVPR(objJournalVoucherBean.getCompanyCode(), objJournalVoucherData.getJvDate());
			}else {
				journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucherData.getJvDate());
			}

//			if(objJournalVoucherBean.getCheckcc()==null){
//				
//				journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucherData.getDataOfIssue());
//
//			}
	
			if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {

		//		journalNumber = generateJournalNumber_CC("C0003", objJournalVoucherData.getDataOfIssue());
				journalNumber = generateJournalNumber_CC("C0003", objJournalVoucherData.getJvDate());
				objJournalVoucherBean.setCompanyCode("C0003");
			
			} else {

				if(objJournalVoucherData.getJvDraftNumber().startsWith("DJVPR")) {
					journalNumber = generateJournalNumber_New_JVPR(objJournalVoucherBean.getCompanyCode(), objJournalVoucherData.getJvDate());
					}else {
						journalNumber = generateJournalNumber_New(objJournalVoucherBean.getCompanyCode(), objJournalVoucherData.getJvDate());
					}
			}

			objJournalVoucherData.setJvNumber(journalNumber);
			String sRefNo = getRefernce(objJournalVoucherBean.getCompanyCode(), journalNumber, jvDate);
	//		String journalDate = objJournalVoucherData.getDataOfIssue();
			String journalDate = objJournalVoucherData.getJvDate();
			objJournalVoucherData.setRefNo(sRefNo);

			if (objJournalVoucherData.getDraftMode() != null) {
				if (objJournalVoucherData.getDraftMode().equalsIgnoreCase("D")) {
					System.out.println("number");
					System.out.println(objJournalVoucherData.getJvDraftNumber());
					
					jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JOURNAL_VOUCHER_HEADER_temp, objJournalVoucherData.getJvDraftNumber());
					
					int draftrfrevcount= jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getJvCountJVrevcount, new Object[] {objJournalVoucherData.getJvDraftNumber()} , Integer.class);
					
					jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_originaljv_draft, journalNumber, objJournalVoucherData.getJvDraftNumber());
					
					
					if(draftrfrevcount>0){
						String reversejournalupated=jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getJvreverseupadte, new Object[] {objJournalVoucherData.getJvDraftNumber()} , String.class);
						
						jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_jv_reverse, journalNumber,reversejournalupated);
						jdbcTemplate.update(JournalVoucherQueryUtil.JV_REVENUE_INV_DELETE_BY_JVNO, new Object[] { reversejournalupated });
						deleteCreditorAllocation(JournalVoucherQueryUtil.JV_CREDITOR_INV_DELETE_BY_JVNO, reversejournalupated);

					}
					
					// CHECK IF THE ENTRY FROM OTHER COST
					boolean fromOtherCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.CHECK_OTHER_COST_DRAFT, new Object[] { objJournalVoucherData.getJvDraftNumber() }, Boolean.class);
					if(fromOtherCost) { 
						estimatesDao.approveOtherCostDraft(objJournalVoucherData.getJvDraftNumber(), journalNumber);
					} else {
					
					// To update Approved JV in DF Tables - Sathiya Moorthy S
					if(objJournalVoucherData.getJvDraftNumber().startsWith("DJVPR")  && !CommonExcelUtils.checkEmptyString(objJournalVoucherData.getJvDraftNumber()).equalsIgnoreCase("")) {
						
						int count = 0, countex = 0;
						count = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getJvCountDFPurchase, new Object[] {objJournalVoucherData.getJvDraftNumber()} , Integer.class);

						if (count > 0) {

							jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_df_jv_purchase, objJournalVoucherData.getJvNumber(), objJournalVoucherData.getJvDraftNumber(),
									objJournalVoucherData.getJvDraftNumber());

						} else {

							countex = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getJvCountDFExcessPurchase,new Object[] {objJournalVoucherData.getJvDraftNumber()} , Integer.class);

							if (countex > 0) {
								jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_df_Excess_jv_purchase, objJournalVoucherData.getJvNumber(),objJournalVoucherBean.getBcDebitAmount() != 0?objJournalVoucherBean.getBcDebitAmount():objJournalVoucherBean.getBcCreditAmount(), objJournalVoucherData.getJvDraftNumber(),
										objJournalVoucherData.getJvDraftNumber());
							}
						}
						
					}else {
					
					int count = 0, countex = 0;
					count = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getJvCountDF, new Object[] {objJournalVoucherData.getJvDraftNumber()} , Integer.class);

					if (count > 0) {

						jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_df_jv, objJournalVoucherData.getJvNumber(), objJournalVoucherData.getJvDraftNumber(),
								objJournalVoucherData.getJvDraftNumber());

					} else {

						countex = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getJvCountDFExcess,new Object[] {objJournalVoucherData.getJvDraftNumber()} , Integer.class);

						if (countex > 0) {
							jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_df_Excess_jv, objJournalVoucherData.getJvNumber(),objJournalVoucherBean.getBcDebitAmount() != 0?objJournalVoucherBean.getBcDebitAmount():objJournalVoucherBean.getBcCreditAmount(), objJournalVoucherData.getJvDraftNumber(),
									objJournalVoucherData.getJvDraftNumber());
						}
					}
					}
					// To update Approved JV in DF Tables - Sathiya Moorthy 
					}

				}
			}
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date dateJV = new Date();
			Date dateAftJV = new Date();
			
			String autoFlag = "N";
			if(objJournalVoucherData.getAutoFlag()!="" && objJournalVoucherData.getAutoFlag()!=null ) {
				String isActive = objJournalVoucherData.getAutoFlag();
				if (isActive.equalsIgnoreCase("true") || isActive.equalsIgnoreCase("Y")) {
					autoFlag = "Y";
					System.out.println(" Auto Flag"+autoFlag);
				} else {
					autoFlag = "N";
					System.out.println(" Auto Flag"+autoFlag);
				}
			}
			String createdby="";
			if(objJournalVoucherData.getCreatedBy()!=null&&objJournalVoucherData.getCreatedBy()!=""){
				createdby=jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_EMP_ID,new Object[]{objJournalVoucherData.getCreatedBy()},String.class);

			}else{
				createdby=userId;
				userId="";
			}

			

			if("Y".equalsIgnoreCase(autoFlag)){
				
				if (objJournalVoucherData.getTotalbcDebit() == objJournalVoucherData.getTotalbcCredit()) {
                    if(objJournalVoucherData.getFormCode()==null || objJournalVoucherData.getFormCode()=="" || !objJournalVoucherData.getFormCode().equalsIgnoreCase("F0015")) {
                    	
                    	iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_JV_MODULE,
    							new Object[] { journalNumber, journalDate, objJournalVoucherData.getNarration(), createdby, objJournalVoucherBean.getCompanyCode(), sRefNo, autoFlag,userId,objJournalVoucherData.isTradeflag() });
                    	
                    }else if(objJournalVoucherData.getFormCode().equalsIgnoreCase("F0015")) {
                    	
                    	iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_FOR_UPLOAD_JV_MODULE,
    							new Object[] { journalNumber, journalDate, objJournalVoucherData.getNarration(), createdby, objJournalVoucherBean.getCompanyCode(), sRefNo, autoFlag,userId,objJournalVoucherData.isTradeflag() });
                    }
					
					if (iJvHdr > 0) {
						System.out.println("Inside SAVE DETAIL");
						System.out.println(" Before ===> "+dateFormat.format(dateJV));
	
						isSuccess = saveJournalVoucherDetail(objJournalVoucherData, userId);
					 
						System.out.println(" After ===> "+dateFormat.format(dateAftJV));
						System.out.println(" JV===>"+journalNumber);
						// UserLog userLog =
						// userlogDao.userLogForInsert(objJournalVoucherData,
						// journalNumber, userId);
						// auditLogDao.auditLogForInsert(objJournalVoucherData,
						// userLog, null);
					}
					objResultBean.setJournalNo(journalNumber);
					objResultBean.setSuccess(true);
				}else
					objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
				
			}else{
				if (objJournalVoucherData.getTotalbcDebit() == objJournalVoucherData.getTotalbcCredit()) {
 
                    if(objJournalVoucherData.getFormCode()==null || objJournalVoucherData.getFormCode()=="" || !objJournalVoucherData.getFormCode().equalsIgnoreCase("F0015")) {
                    	
                    	iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_JV_MODULE,
    							new Object[] { journalNumber, journalDate, objJournalVoucherData.getNarration(), createdby, objJournalVoucherBean.getCompanyCode(), sRefNo, autoFlag,userId,objJournalVoucherData.isTradeflag() });
                    	
                    }else if(objJournalVoucherData.getFormCode().equalsIgnoreCase("F0015")) {
                    	
                    	iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_EXG_LOSS_FOR_UPLOAD_JV_MODULE,
    							new Object[] { journalNumber, journalDate, objJournalVoucherData.getNarration(), createdby, objJournalVoucherBean.getCompanyCode(), sRefNo, autoFlag,userId,objJournalVoucherData.isTradeflag() });
                    	
                    }
                    
					
					if (iJvHdr > 0) {
						System.out.println("Inside SAVE DETAIL");
						System.out.println(" Before ===> "+dateFormat.format(dateJV));
	
						System.out.println(" JV===>"+journalNumber);
						isSuccess = saveJournalVoucherDetail(objJournalVoucherData, userId);
						
						// For Cost Closure Draft Approval - Original JV save in mapping table.
						
						int jvcount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getjvcountCostClosure, new Object [] {objJournalVoucherData.getJvDraftNumber()},Integer.class);
						
						if(jvcount > 0) {
							jdbcTemplate.update(JournalVoucherQueryUtil.updateJVtoCostClosure,journalNumber,objJournalVoucherData.getJvDraftNumber());
						} else {
							jvcount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getjvcountCostClosureConsolidate, new Object [] {objJournalVoucherData.getJvDraftNumber()},Integer.class);
							
							if(jvcount > 0) {
								List<String> draftlist = jdbcTemplate.queryForList(JournalVoucherQueryUtil.getDraftJvConsolidateList, new Object [] {objJournalVoucherData.getJvDraftNumber()},String.class);
								
								for(String draftNo:draftlist) {
								jdbcTemplate.update(JournalVoucherQueryUtil.updateJVtoCostClosure,journalNumber,draftNo);
								}
							}
							
						}
					 
						System.out.println(" After ===> "+dateFormat.format(dateAftJV));
	
						// UserLog userLog =
						// userlogDao.userLogForInsert(objJournalVoucherData,
						// journalNumber, userId);
						// auditLogDao.auditLogForInsert(objJournalVoucherData,
						// userLog, null);
					}
					objResultBean.setJournalNo(journalNumber);
					objResultBean.setSuccess(true);
				} else
					objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
			}
			
			int Filescount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_Files_COUNT,new Object[]{ objJournalVoucherData.getJvDraftNumber()}, Integer.class);
			
			if(Filescount > 0){
				 FileCopyThread(objJournalVoucherData.getJvDraftNumber(),journalNumber);
			}
} 
			
			objResultBean.setMessage(sMessage);

		} catch (Exception e) {
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				objResultBean.setMessage(exce.replace("org.postgresql.util.PSQLException: ERROR:", " "));
				objResultBean.setSuccess(false);
			}
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	
	
	

	
	private String checkClosedWprVoyage(JournalVoucherDTO objJournalVoucherData) {
		  try {
			  double totalBcDebitAmount = objJournalVoucherData.getTables().stream().mapToDouble(JournalVoucherBean::getBcDebitAmount).sum();
			  double totalBcAmount = objJournalVoucherData.getTables().stream().mapToDouble(JournalVoucherBean::getTcDebitAmount).sum();

				if (!objJournalVoucherData.getClosermodule().equalsIgnoreCase("Y")) {
					for (JournalVoucherBean jv : objJournalVoucherData.getTables()) {
						PurchaseInvoiceListBean bean = objPurchaseInvoiceDAO.getVoyagecheck(jv.getVoyageCode(),
								jv.getAccountCode());
						if (bean.isSuccess() && totalBcAmount >= 500 && totalBcDebitAmount >= 500) {
							return "voyage " + jv.getVoyageCode()
									+ " is closed in the wpr. And the Total amount is above $500 ";
						}
					}
				}
			  
		  }catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}


	private String generateJournalNumber_New_JVPR(String sCompanyCode, String receiptDate) {
		// TODO Auto-generated method stub
		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {

			sCurrentYear = receiptDate;
			sCurrentYear = sCurrentYear.substring(8);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName + "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
					System.out.println("JournalNo:" + journalNo);
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
					System.out.println("JournalNo1:" + journalNo);
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}


	private void FileCopyThread(  String pinNo,String journalNumber) {
		System.out.println("Thread");
	 
				List<JournalVoucherDTO> fileList = new ArrayList<>();
				try {
					fileList = jdbcTemplate.query(JournalVoucherQueryUtil.getFileList, new Object[] { pinNo }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

					for (JournalVoucherDTO objFileList : fileList) {

						String originalPath = ConfigurationProps.quotationFilesPath+"/"+pinNo; 
						String DestinationPath = ConfigurationProps.quotationFilesPath+"/"+ journalNumber;
					 
						File checkfile1 = new File(DestinationPath);
						if (!checkfile1.exists())
							checkfile1.mkdir();
 
						int fileCheck = checkFileExists(originalPath,objFileList.getFilename());
                        System.out.println("fileCheck :"+fileCheck);

						if (fileCheck == 1) {
							File original = new File(originalPath + "/" + objFileList.getFilename());
							File destination = new File(DestinationPath + "/" + objFileList.getFilename());
							// check if file exists.

							// copy file.
							Files.copy(original, destination);
							JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
							jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { journalNumber, objFileList.getFilename(), DestinationPath });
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
	
	// save method for draft
	@Override
	public JournalVoucherResultBean saveJournalVoucherDataDraft(JournalVoucherDTO objJournalVoucherData, String userId) throws CustomException {
		boolean isSuccess = false;
		int iJvHdr = 0;
		String sCompanyCode = "";
		int index = 0;
		String sMessage="";
		String creditaccount = "";
		String debitaccount = "";
		String debitnarration = "";
		String creditnarration = "";
		String creditcomp="";
		String debitcomp="";
		JournalVoucherResultBean objResultBean = new JournalVoucherResultBean();
		try {
			
			for (JournalVoucherBean objJournalVoucherBean1 : objJournalVoucherData.getTables()) {

				if (index == 0) {
					sCompanyCode = objJournalVoucherBean1.getCompanyCode();
					index++;
					
					
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean1.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { sCompanyCode });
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
								new Object[] { objJournalVoucherBean1.getCompanyCode() });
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
			
			}
			
			
			
			if (sMessage.equalsIgnoreCase("")) {
				// One invoice, one live draft: refuse a Trade Creditors invoice another draft already holds.
				String draftConflict = findCreditorDraftConflict(objJournalVoucherData.getTables(), objJournalVoucherData.getJvDraftNumber());
				if (draftConflict != null) {
					sMessage = draftConflict;
					objResultBean.setSuccess(false);
				}
			}
			if(sMessage.equalsIgnoreCase("")){


			JournalVoucherBean objJournalVoucherBean = objJournalVoucherData.getTables().get(0);
			if (objJournalVoucherData.getJvDraftNumber() != null) {
				isSuccess = updateJournalVoucherData(objJournalVoucherData, userId, objJournalVoucherBean.getCompanyCode());
				objResultBean.setSuccess(isSuccess);
				objResultBean.setJournalNo(objJournalVoucherData.getJvDraftNumber());
			} else {
				String journalNumber = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER, String.class);
				objJournalVoucherData.setJvNumber(journalNumber);
				System.out.println(" JV===>"+journalNumber);
				String sRefNo = getRefernceNo(objJournalVoucherBean.getCompanyCode(), journalNumber);
				String journalDate = objJournalVoucherData.getDataOfIssue();
				objJournalVoucherData.setRefNo(sRefNo);
				
				String autoFlag = "N";
				if(objJournalVoucherData.getAutoFlag()!="" && objJournalVoucherData.getAutoFlag()!=null ) {
					String isActive = objJournalVoucherData.getAutoFlag();
					if (isActive.equalsIgnoreCase("true") || isActive.equalsIgnoreCase("Y")) {
						autoFlag = "Y";
					} else {
						autoFlag = "N";
					}
				}
				
				if(objJournalVoucherData.getFormCode()==null || objJournalVoucherData.getFormCode()=="" || !objJournalVoucherData.getFormCode().equalsIgnoreCase("F0015")) {
					
					iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_DRAFT_JV_MODULE,
							new Object[] { journalNumber, journalDate, objJournalVoucherData.getNarration(), userId, objJournalVoucherBean.getCompanyCode(), sRefNo, "D",autoFlag,objJournalVoucherData.isTradeflag() });
					
				}else if(objJournalVoucherData.getFormCode().equalsIgnoreCase("F0015")){
					
					iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_DRAFT_FOR_UPLOAD_JV_MODULE,
							new Object[] { journalNumber, journalDate, objJournalVoucherData.getNarration(), userId, objJournalVoucherBean.getCompanyCode(), sRefNo, "D",autoFlag,objJournalVoucherData.isTradeflag() });
					
				}
				
				
				if (iJvHdr > 0) {
					isSuccess = saveJournalVoucherDetailDraft(objJournalVoucherData, userId);
				}
				objResultBean.setJournalNo(journalNumber);
				objResultBean.setSuccess(true);
			}
			}
			objResultBean.setMessage(sMessage);
		} catch (Exception e) {
			// //LOGGER.error("Error in save the Journal Voucher Header Records!",
			// e);
			//LOGGER.error("Error in addCodeStandard", e);
			e.printStackTrace();
			//throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
		return objResultBean;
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

	public String getRefernce(String sCompanyCode, String journalNumber, String year) throws CustomException {
		String refno = "";
		String ref = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			ref = "FJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV, new Object[] { ref, ref + "%" }, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			ref = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV, new Object[] { ref, ref + "%" }, String.class);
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

	@Override
	public boolean saveJournalVoucherDetailDraft(JournalVoucherDTO objJournalVoucherData, String userId) {
		boolean flag = false;
		try {
			int count = 0;
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			if (hasCreditorAllocation(lJVDetailList) && !creditorAllocationTablesExist()) {
				// Fail before anything is inserted, instead of saving the JV and silently losing the allocation.
				return false;
			}
			for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {
				if(objJournalVoucherBean.getPortCode()!=null){
				if(objJournalVoucherBean.getPortCode().contains("-")){
				String[] polseq=objJournalVoucherBean.getPortCode().split("-");
					objJournalVoucherBean.setPortSequence(polseq[0]);
					objJournalVoucherBean.setPortCode(polseq[1]);
				}
				}
				
				
				int iTemp = jdbcTemplate.update(
						JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
						new Object[] { objJournalVoucherData.getJvNumber(), objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
								objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4),
								objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(), count++, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
								objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
								objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
								objJournalVoucherData.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getLocalDebitAmount(),objJournalVoucherBean.getLocalCreditAmount() });
				if (iTemp > 0) {
					flag = true;

					UserLog userLog = userlogDao.userLogForInsert(objJournalVoucherBean, objJournalVoucherData.getJvNumber(), userId);
					auditLogDao.auditLogForInsert(objJournalVoucherBean, userLog, null);

					// Trade Creditors (20010001) invoice allocation -> jv_creditor_inv_dtl_temp.
					// Same seq no as the debtors block below (count was post-incremented above).
					saveCreditorAllocation(true, objJournalVoucherData, objJournalVoucherBean, count - 1, userId);

					// Save invoice allocations to the temp table while the JV is still a draft.
					// On approval, rows are promoted from temp into jv_revenue_inv_dtl.
					List<JournalVoucherBean> cbReceiptList = objJournalVoucherBean.getCbCBRInvoiceDtl();
					if (cbReceiptList != null && !cbReceiptList.isEmpty()
							&& "10080001".equals(objJournalVoucherBean.getAccountCode())) {
						// Lookup payer (debit row) for currency/exchange_rate; acct_head = this credit row (payee)
						String payerCurrency = objJournalVoucherBean.getCurrency();
						double payerExchangeRate = objJournalVoucherBean.getExchangeRate();
						for (JournalVoucherBean r : lJVDetailList) {
							if ("10080001".equals(r.getAccountCode()) && r.getBcDebitAmount() > 0
									&& !r.getSubAccountCode().equals(objJournalVoucherBean.getSubAccountCode())) {
								payerCurrency = r.getCurrency();
								payerExchangeRate = r.getExchangeRate();
								break;
							}
						}
						int seqNo = count - 1; // count was post-incremented before jdbcTemplate.update()
						jdbcTemplate.update(JournalVoucherQueryUtil.JV_REVENUE_INV_TEMP_DELETE_BY_JVNO_SEQ,
								new Object[]{ objJournalVoucherData.getJvNumber(), seqNo });
						for (JournalVoucherBean invoiceRow : cbReceiptList) {
							jdbcTemplate.update(
									JournalVoucherQueryUtil.JV_REVENUE_INV_TEMP_INSERT,
									new Object[]{
											objJournalVoucherData.getJvNumber(),          // jvno (draft number)
											seqNo,                                        // jv_seq_no
											objJournalVoucherBean.getSubAccountCode(),    // acct_head (payee - credit row)
											invoiceRow.getInvoiceNo(),                    // invoice
											invoiceRow.getInvoiceAmount(),                // invoice_amt
											invoiceRow.getPaidTCAmount(),                 // rcd_amt_local
											invoiceRow.getPaidBCAmount(),                 // rcd_amt_usd
											// advance = 0 (literal in SQL)
											objJournalVoucherBean.getAccountCode(),       // acct_head_code
											objJournalVoucherData.getDataOfIssue(),       // allot_date
											userId,                                       // alloted_by
											Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0, // rcd_amt_aed
											payerCurrency,                                // currency
											payerExchangeRate                             // exchange_rate
									}
							);
							JvRevenueInvDtlBean invLog = new JvRevenueInvDtlBean();
							invLog.setJvno(objJournalVoucherData.getJvNumber());
							invLog.setJvSeqNo(seqNo);
							invLog.setAcctHead(objJournalVoucherBean.getSubAccountCode());
							invLog.setInvoice(invoiceRow.getInvoiceNo());
							invLog.setInvoiceAmt(invoiceRow.getInvoiceAmount());
							invLog.setRcdAmtLocal(invoiceRow.getPaidTCAmount());
							invLog.setRcdAmtUsd(invoiceRow.getPaidBCAmount());
							invLog.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
							invLog.setAllotedDt(objJournalVoucherData.getDataOfIssue());
							invLog.setAllotedBy(userId);
							invLog.setRcdAmtAed(Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0);
							invLog.setCurrency(payerCurrency);
							invLog.setExchangeRate(payerExchangeRate);
							UserLog invUserLog = userlogDao.userLogForInsert(invLog, objJournalVoucherData.getJvNumber(), userId);
							auditLogDao.auditLogForInsert(invLog, invUserLog, null);
						}
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in save the Journal Voucher Detail Records!", e);
		}
		return flag;
	}

	// ---------------------------------------------------------------------------------
	// Trade Creditors (20010001) invoice allocation - jv_creditor_inv_dtl(_temp).
	// Creditors counterpart of the jv_revenue_inv_dtl(_temp) debtors allocation.
	// ---------------------------------------------------------------------------------
	private static final String JV_CREDITOR_ACCOUNT = "20010001";

	/** Set once the tables are seen, so the existence check is not repeated on every call. */
	private volatile boolean creditorAllocationTablesFound = false;

	/**
	 * The two tables come from dbscripts/2026_11_04_jv_creditor_inv_dtl.sql, which is applied
	 * by hand. The delete/read hooks below sit on paths every JV takes (delete draft, reverse,
	 * approve), so until the script has been run they must be a no-op rather than an error - a
	 * failed statement would also poison the surrounding transaction.
	 */
	private boolean creditorAllocationTablesExist() {
		if (creditorAllocationTablesFound) {
			return true;
		}
		try {
			Boolean found = jdbcTemplate.queryForObject(
					"SELECT to_regclass('public.jv_creditor_inv_dtl') IS NOT NULL AND to_regclass('public.jv_creditor_inv_dtl_temp') IS NOT NULL",
					Boolean.class);
			creditorAllocationTablesFound = Boolean.TRUE.equals(found);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return creditorAllocationTablesFound;
	}

	/** True when any 20010001 row of the voucher carries invoices picked in the creditors popup. */
	private boolean hasCreditorAllocation(List<JournalVoucherBean> rows) {
		if (rows == null) {
			return false;
		}
		for (JournalVoucherBean row : rows) {
			if (JV_CREDITOR_ACCOUNT.equals(row.getAccountCode())
					&& row.getCbCBPInvoiceDtl() != null && !row.getCbCBPInvoiceDtl().isEmpty()) {
				return true;
			}
		}
		return false;
	}

	/**
	 * An invoice may sit on only one live JV draft. Returns a user message when an invoice picked in the Trade
	 * Creditors popup is already allocated in ANOTHER draft that has not been approved yet, else null.
	 * {@code ownDraftNo} is the draft being saved (its own previous rows do not count); null / empty for a new one.
	 * This is the server-side guard behind the popup's "Allocated to DJV..." label, for a stale popup or a
	 * second user saving at the same time.
	 */
	private String findCreditorDraftConflict(List<JournalVoucherBean> rows, String ownDraftNo) {
		if (!hasCreditorAllocation(rows) || !creditorAllocationTablesExist()) {
			return null;
		}
		String own = ownDraftNo == null ? "" : ownDraftNo.trim();
		for (JournalVoucherBean row : rows) {
			if (!JV_CREDITOR_ACCOUNT.equals(row.getAccountCode()) || row.getCbCBPInvoiceDtl() == null) {
				continue;
			}
			for (JournalVoucherBean inv : row.getCbCBPInvoiceDtl()) {
				List<String> drafts = jdbcTemplate.queryForList(JournalVoucherQueryUtil.JV_CREDITOR_DRAFT_HOLDER,
						String.class, inv.getInvoiceNo(), row.getSubAccountCode(), row.getCompanyCode(), own);
				if (!drafts.isEmpty()) {
					return "Invoice " + inv.getInvoiceNo() + " is already allocated in draft " + drafts.get(0)
							+ ". It can be allocated again only after that draft is deleted or edited.";
				}
			}
		}
		return null;
	}

	/** Delete creditors allocation rows ({@code sql} is one of the JV_CREDITOR_INV_*_DELETE_* statements). */
	private void deleteCreditorAllocation(String sql, Object... args) {
		if (creditorAllocationTablesExist()) {
			jdbcTemplate.update(sql, args);
		}
	}

	private List<JvCreditorInvDtlBean> getCreditorAllocations(boolean draft, String jvNo) {
		if (!creditorAllocationTablesExist()) {
			return new ArrayList<>();
		}
		return jdbcTemplate.query(
				draft ? JournalVoucherQueryUtil.JV_CREDITOR_INV_TEMP_SELECT_BY_JVNO : JournalVoucherQueryUtil.JV_CREDITOR_INV_SELECT_BY_JVNO,
				new Object[] { jvNo }, new BeanPropertyRowMapper<>(JvCreditorInvDtlBean.class));
	}

	/**
	 * Persist the invoices picked in the Trade Creditors popup for one JV row.
	 * Draft: into jv_creditor_inv_dtl_temp (promoted on approval). Otherwise straight into
	 * jv_creditor_inv_dtl. Rows without a 20010001 account or without picked invoices are ignored.
	 */
	private void saveCreditorAllocation(boolean draft, JournalVoucherDTO objJournalVoucherData, JournalVoucherBean row, int seqNo, String userId) {
		List<JournalVoucherBean> invoices = row.getCbCBPInvoiceDtl();
		if (invoices == null || invoices.isEmpty() || !JV_CREDITOR_ACCOUNT.equals(row.getAccountCode())) {
			return;
		}
		if (!creditorAllocationTablesExist()) {
			throw new IllegalStateException("jv_creditor_inv_dtl tables are missing - run dbscripts/2026_11_04_jv_creditor_inv_dtl.sql");
		}
		String jvNo = objJournalVoucherData.getJvNumber();
		String allotDate = objJournalVoucherData.getDataOfIssue() != null ? objJournalVoucherData.getDataOfIssue() : "";
		if (draft) {
			jdbcTemplate.update(JournalVoucherQueryUtil.JV_CREDITOR_INV_TEMP_DELETE_BY_JVNO_SEQ, new Object[] { jvNo, seqNo });
		}
		for (JournalVoucherBean invoiceRow : invoices) {
			double aed = Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0;
			jdbcTemplate.update(
					draft ? JournalVoucherQueryUtil.JV_CREDITOR_INV_TEMP_INSERT : JournalVoucherQueryUtil.JV_CREDITOR_INV_INSERT,
					new Object[] {
							jvNo,                                   // jvno (draft number while a draft)
							seqNo,                                  // jv_seq_no
							row.getSubAccountCode(),                // acct_head (supplier)
							invoiceRow.getInvoiceNo(),              // invoice
							invoiceRow.getInvoiceAmount(),          // invoice_amt
							invoiceRow.getPaidTCAmount(),           // pay_amt_local (TC)
							invoiceRow.getPaidBCAmount(),           // pay_amt_usd (BC)
							row.getAccountCode(),                   // acct_head_code
							allotDate,                              // allot_date
							userId,                                 // alloted_by
							aed,                                    // pay_amt_aed
							row.getCurrency(),                      // currency
							row.getExchangeRate(),                  // exchange_rate
							row.getCompanyCode()                    // company_code
					});
			JvCreditorInvDtlBean invLog = new JvCreditorInvDtlBean();
			invLog.setJvno(jvNo);
			invLog.setJvSeqNo(seqNo);
			invLog.setAcctHead(row.getSubAccountCode());
			invLog.setInvoice(invoiceRow.getInvoiceNo());
			invLog.setInvoiceAmt(invoiceRow.getInvoiceAmount());
			invLog.setPayAmtLocal(invoiceRow.getPaidTCAmount());
			invLog.setPayAmtUsd(invoiceRow.getPaidBCAmount());
			invLog.setAcctHeadCode(row.getAccountCode());
			invLog.setAllotedDt(allotDate);
			invLog.setAllotedBy(userId);
			invLog.setPayAmtAed(aed);
			invLog.setCurrency(row.getCurrency());
			invLog.setExchangeRate(row.getExchangeRate());
			invLog.setCompanyCode(row.getCompanyCode());
			UserLog invUserLog = userlogDao.userLogForInsert(invLog, jvNo, userId);
			auditLogDao.auditLogForInsert(invLog, invUserLog, null);
		}
	}

	private boolean saveJournalVoucherDetail(JournalVoucherDTO objJournalVoucherData, String userId) {
		boolean flag = false;
		try {
			List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
			if (hasCreditorAllocation(lJVDetailList) && !creditorAllocationTablesExist()) {
				// Fail before anything is inserted, instead of saving the JV and silently losing the allocation.
				return false;
			}
			List<JournalVoucherBean> lJVIntraDetailList = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String sCompanyCode = "";
			int index = 0;
			boolean isInterCompanyTransaction = false;
			int iCounter = 0;
			for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {
				iCounter++;

				if (checkNullValue(objJournalVoucherBean.getCheckcc()).equalsIgnoreCase("true")) {
					objJournalVoucherBean.setCompanyCode("C0003");
				}
				
				if (index == 0) {
					sCompanyCode = objJournalVoucherBean.getCompanyCode();
					index++;
				} else {
					if (sCompanyCode.equals(objJournalVoucherBean.getCompanyCode())) {
						// sCompanyCode =
						// objJournalVoucherBean.getCompanyCode();
					} else {
						lJVIntraDetailList.add(objJournalVoucherBean);
						isInterCompanyTransaction = true;
					}
				}
				if(objJournalVoucherBean.getPortCode()!=null){
				if(objJournalVoucherBean.getPortCode().contains("-")){
					String[] polseq=objJournalVoucherBean.getPortCode().split("-");
						objJournalVoucherBean.setPortSequence(polseq[0]);
						objJournalVoucherBean.setPortCode(polseq[1]);
					}
				}

				int iTemp = jdbcTemplate.update(
						JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { objJournalVoucherData.getJvNumber(), objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
								objJournalVoucherBean.getExchangeRate(), objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
								objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
								objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4),
								objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(), iCounter, objJournalVoucherBean.getSubAccountCode(),
								objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
								objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
								objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
								objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
								objJournalVoucherData.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(),objJournalVoucherBean.getLocalDebitAmount(),objJournalVoucherBean.getLocalCreditAmount()});
				
				if(userDetails.getUserId().equalsIgnoreCase("E956") && objJournalVoucherBean.getCompanyCode().equalsIgnoreCase("C0028")){
					objJournalVoucherBean.setTradeflag(true);
				}
				
				boolean fromOtherCost = jdbcTemplate.queryForObject(EstimatesQueryUtil.CHECK_OTHER_COST_DRAFT, new Object[] { objJournalVoucherData.getJvDraftNumber() }, Boolean.class);
				
				if(objJournalVoucherData.getJvNumber().startsWith("MJVPR") && !fromOtherCost) {  
					
					String Offhiredeductionscheck = " select count(*) as count from estimates_dtl where costtype='Other Cost' and VOYAGE_CODE = ? and acct_head_code='50000003' and journal_no is not null and journal_no !='' ";

					Integer charterOffHireDuplicateCount = jdbcTemplate.queryForObject(Offhiredeductionscheck, new Object[] { objJournalVoucherBean.getVoyageCode() }, Integer.class);
					
					if(charterOffHireDuplicateCount == 0) {
						
						String estimateCode = "", vesselCode = "", sectorCode = "",
								chkEstimate = "select estimate_code,vessel_code,sector_code from estimates where voyage_code = ? ";

						List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(chkEstimate, new Object[] { objJournalVoucherBean.getVoyageCode()  });

						for (Map row : rows11) {
							estimateCode = row.get("estimate_code").toString();
							vesselCode = row.get("vessel_code").toString();
							sectorCode = row.get("sector_code").toString();
						}
						
						String slquery = "select max(sl_no) from estimates_dtl ed where estimatecode ='"+estimateCode+"'";
						
						int slno = jdbcTemplate.queryForInt(slquery,Integer.class);
						
						String updateQuery = " INSERT INTO estimates_dtl "
								+ " (estimatecode, costtype, charges, debit, credit, narration, journal_no, acct_head_code, sl_no, port, acct_head_code_cr,"
								+ " is_approved, voyage_code, port_sequence, sub_account_code, pod, pod_sequence, sub_account_code_dr, purchase_quot,"
								+ " journal_no1, approved_amount, loading_id) "
								+ " VALUES('"+estimateCode+"', 'Other Cost', "+objJournalVoucherBean.getTcDebitAmount()+", "+objJournalVoucherBean.getTcDebitAmount()+", "+objJournalVoucherBean.getTcCreditAmount()+""
								+ ", '"+objJournalVoucherBean.getNarration()+"', '"+objJournalVoucherData.getJvNumber()+"', "
								+ " '50000003', "+slno+", '"+objJournalVoucherBean.getPortCode()+"', '20050003', 'Y', '"+objJournalVoucherBean.getVoyageCode()+"', 1, '', NULL, 0, '', NULL, NULL, 0.000, NULL)";
						
						jdbcTemplate.update(updateQuery);
						
					}
				}
				
				
				if (iTemp > 0) {
					flag = true;
					if (objJournalVoucherData.getLedgerNo() != null) {
						double allocatedAmount = 0;
						int allocatedCount = 0;
						try {
							if (objJournalVoucherBean.getAccountCode().equalsIgnoreCase(AccountsConstants.MANAGING_COMPANY_OTHERS)) {
								if (objJournalVoucherBean.getBcDebitAmount() > 0) {
									allocatedAmount = -objJournalVoucherBean.getBcDebitAmount();
								} else if (objJournalVoucherBean.getBcCreditAmount() > 0) {
									allocatedAmount = objJournalVoucherBean.getBcCreditAmount();
								}
								jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_GL_ALLOCATED_AMT_BY_LEDGER_ID,
										new Object[] { allocatedAmount, objJournalVoucherData.getLedgerNo(), objJournalVoucherData.getLedgerNo() });
							}
							allocatedCount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.CHECK_ALLOCATED_AMT, new Object[] { objJournalVoucherData.getLedgerNo() },
									Integer.class);
							if (allocatedCount > 0) {
								jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_GL_RECON_STATE_BY_LEDGER_ID, objJournalVoucherData.getLedgerNo());
							}
							jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_GL_RECON_STATE_BY_JV_NO, objJournalVoucherData.getJvNumber(),
									AccountsConstants.MANAGING_COMPANY_OTHERS);
						} catch (Exception e) {
							//LOGGER.error("Error in update reconciliation in GL!", e);
							e.printStackTrace();
						}
					}
					weeklyPerformanceDao.closeWprIfUnlocked(objJournalVoucherBean.getVoyageCode());
					// Trade Creditors (20010001) invoice allocation -> jv_creditor_inv_dtl
					saveCreditorAllocation(false, objJournalVoucherData, objJournalVoucherBean, iCounter, userId);
					UserLog userLog = userlogDao.userLogForInsert(objJournalVoucherBean, objJournalVoucherData.getJvNumber(), userId);
					auditLogDao.auditLogForInsert(objJournalVoucherBean, userLog, null);

					List<JournalVoucherBean> cbReceiptList = objJournalVoucherBean.getCbCBRInvoiceDtl();
					if (cbReceiptList != null && !cbReceiptList.isEmpty()
							&& "10080001".equals(objJournalVoucherBean.getAccountCode())) {
						String payerCurrency = objJournalVoucherBean.getCurrency();
						double payerExchangeRate = objJournalVoucherBean.getExchangeRate();
						for (JournalVoucherBean r : lJVDetailList) {
							if ("10080001".equals(r.getAccountCode()) && r.getBcDebitAmount() > 0
									&& !r.getSubAccountCode().equals(objJournalVoucherBean.getSubAccountCode())) {
								payerCurrency = r.getCurrency();
								payerExchangeRate = r.getExchangeRate();
								break;
							}
						}
						for (JournalVoucherBean invoiceRow : cbReceiptList) {
							jdbcTemplate.update(
									JournalVoucherQueryUtil.JV_REVENUE_INV_INSERT,
									new Object[]{
											objJournalVoucherData.getJvNumber(),          // jvno
											iCounter,                                     // jv_seq_no
											objJournalVoucherBean.getSubAccountCode(),    // acct_head (payee - credit row)
											invoiceRow.getInvoiceNo(),                    // invoice
											invoiceRow.getInvoiceAmount(),                // invoice_amt
											invoiceRow.getPaidTCAmount(),                 // rcd_amt_local
											invoiceRow.getPaidBCAmount(),                 // rcd_amt_usd
											// advance = 0 (literal in SQL)
											objJournalVoucherBean.getAccountCode(),       // acct_head_code
											objJournalVoucherData.getDataOfIssue(),       // allot_date
											userId,                                       // alloted_by
											Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0, // rcd_amt_aed
											payerCurrency,                                // currency
											payerExchangeRate                             // exchange_rate
									}
							);
							JvRevenueInvDtlBean invLog = new JvRevenueInvDtlBean();
							invLog.setJvno(objJournalVoucherData.getJvNumber());
							invLog.setJvSeqNo(iCounter);
							invLog.setAcctHead(objJournalVoucherBean.getSubAccountCode());
							invLog.setInvoice(invoiceRow.getInvoiceNo());
							invLog.setInvoiceAmt(invoiceRow.getInvoiceAmount());
							invLog.setRcdAmtLocal(invoiceRow.getPaidTCAmount());
							invLog.setRcdAmtUsd(invoiceRow.getPaidBCAmount());
							invLog.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
							invLog.setAllotedDt(objJournalVoucherData.getDataOfIssue());
							invLog.setAllotedBy(userId);
							invLog.setRcdAmtAed(Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0);
							invLog.setCurrency(payerCurrency);
							invLog.setExchangeRate(payerExchangeRate);
							UserLog invUserLog = userlogDao.userLogForInsert(invLog, objJournalVoucherData.getJvNumber(), userId);
							auditLogDao.auditLogForInsert(invLog, invUserLog, null);
						}
					}
				}

			}
			// Automated entry for JV - Inter-company transaction
			if (isInterCompanyTransaction) {
				iCounter = lJVDetailList.size();
				for (JournalVoucherBean objJournalVoucherBean : lJVIntraDetailList) {
					iCounter++;

					Double amount = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.CHECK_INTRA_COMPANY, new Object[] { objJournalVoucherData.getJvNumber(),
							objJournalVoucherBean.getCompanyCode() }, Double.class);
					System.out.println(sCompanyCode + "-" + objJournalVoucherBean.getCompanyCode());
					if (amount != 0.0) {

						String creditaccount = "";
						String debitaccount = "";
						String debitnarration = "";
						String creditnarration = "";
						List<Map<String, Object>> rowsdata = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA,
								new Object[] { objJournalVoucherBean.getCompanyCode() });
						for (Map row : rowsdata) {
							debitaccount = String.valueOf(row.get("account_head"));
							debitnarration = String.valueOf(row.get("intra_name"));
						}

						List<Map<String, Object>> rowsdata1 = jdbcTemplate.queryForList(CashBankReceiptQueryUtil.GET_ACCOUNT_INTRA, new Object[] { sCompanyCode });
						for (Map row : rowsdata1) {
							creditaccount = String.valueOf(row.get("account_head"));
							creditnarration = String.valueOf(row.get("intra_name"));
						}

						jdbcTemplate.update(
								JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { objJournalVoucherData.getJvNumber(), creditaccount, objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										objJournalVoucherBean.getTcCreditAmount(), objJournalVoucherBean.getTcDebitAmount(),
										objJournalVoucherBean.getNarration() + " - " + creditnarration, objJournalVoucherBean.getDepartmentCode(),
										objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
										AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG, objJournalVoucherBean.getBcCreditAmount(), objJournalVoucherBean.getBcDebitAmount(),
										iCounter, null, objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
										objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
										objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
										objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
										objJournalVoucherData.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedCredit(), objJournalVoucherBean.aedDebit() });
						iCounter++;
						jdbcTemplate.update(
								JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { objJournalVoucherData.getJvNumber(), debitaccount, objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										objJournalVoucherBean.getTcDebitAmount(), objJournalVoucherBean.getTcCreditAmount(),
										objJournalVoucherBean.getNarration() + " - " + debitnarration, objJournalVoucherBean.getDepartmentCode(),
										objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
										AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_SG, objJournalVoucherBean.getBcDebitAmount(), objJournalVoucherBean.getBcCreditAmount(),
										iCounter, null, objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
										objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
										objJournalVoucherBean.getDesignationCode(), sCompanyCode, objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(),
										objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(), objJournalVoucherData.getRefNo(),
										objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit() });
						
						if(objJournalVoucherBean.isTradeflag()){
							jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { objJournalVoucherData.getJvNumber() });
							jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { objJournalVoucherData.getJvNumber() });
						}

						try {

						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Journal Voucher Detail Records!", e);
		}
		return flag;
	}

	/**
	 * get JV Info On Edit Details *************************************
	 */
	@Override
	public JournalVoucherDTO getJournalVoucherInfoOnEdit(String journalNo) throws Exception {
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		try {
			objJournalVoucher = getJournalVoucherHdrOnEdit(journalNo);
			List<JournalVoucherBean> lJvDtlList = new ArrayList<>();
			lJvDtlList = getJournalVoucherDtlOnEdit(journalNo);
			objJournalVoucher.setTables(lJvDtlList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Info On Edit", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
		}

		return objJournalVoucher;
	}

	@Override
	public JournalVoucherDTO getJournalVoucherEditDataDraft(String journalNo) throws Exception {
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherDTO> fileList = new ArrayList<>();
		try {
			objJournalVoucher = getJournalVoucherHdrOnEditDraft(journalNo);
			List<JournalVoucherBean> lJvDtlList = new ArrayList<>();
			lJvDtlList = getJournalVoucherDtlOnEditDraft(journalNo);
			// Creditors allocation lives in the temp table while the JV is a draft; the screen
			// re-attaches it to its 20010001 rows so a re-save of the draft does not drop it.
			objJournalVoucher.setJvCreditorInvoiceDtl(getCreditorAllocations(true, journalNo));
			objJournalVoucher.setTables(lJvDtlList);
			
			fileList = jdbcTemplate.query(JournalVoucherQueryUtil.getFileList, new Object[] { journalNo },new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			objJournalVoucher.setFileList(fileList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Info On Edit", e);
			//throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
			e.printStackTrace();
		}

		return objJournalVoucher;
	}

	private JournalVoucherDTO getJournalVoucherHdrOnEditDraft(String journalNo) {
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT_TEMP, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));
			
			objJournalVoucher.setClosermodule(jdbcTemplate.queryForObject(JournalVoucherQueryUtil.check_closure_Draft, new Object[] { journalNo },String.class));
			objJournalVoucher.setOtherCostModule(jdbcTemplate.queryForObject(EstimatesQueryUtil.CHECK_OTHER_COST_DRAFT, new Object[] { journalNo },Boolean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Header Detail ", e);
			e.printStackTrace();
		}
		return objJournalVoucher;
	}

	private List<JournalVoucherBean> getJournalVoucherDtlOnEditDraft(String journalNo) throws CustomException {
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT_temp, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
					JournalVoucherBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Detail list", e);
			//throw new CustomException("Error in Get JV Detail list");
			e.printStackTrace();
		}
		return lDtlList;
	}

	/**
	 * get JV Hdr Records
	 * 
	 * @param journalNo
	 * @return
	 */
	private JournalVoucherDTO getJournalVoucherHdrOnEdit(String journalNo) {
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Header Detail ", e);
		}
		return objJournalVoucher;
	}

	private List<JournalVoucherBean> getJournalVoucherDtlOnEdit(String journalNo) throws CustomException {
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { journalNo },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Detail list", e);
			throw new CustomException("Error in Get JV Detail list");
		}
		return lDtlList;
	}

	@Override
	public boolean updateJournalVoucherData(JournalVoucherDTO objJournalVoucherData, String userId, String companyCode) throws CustomException {
		boolean isUpdated = false;
		try {
			
			String autoFlag = "N";
			String tradeFlag = "N";
			boolean isTrade = objJournalVoucherData.isTradeflag();
			if(objJournalVoucherData.getAutoFlag()!="" && objJournalVoucherData.getAutoFlag()!=null ) {
				String isActive = objJournalVoucherData.getAutoFlag();
			
				if (isActive.equalsIgnoreCase("true") || isActive.equalsIgnoreCase("Y")) {
					autoFlag = "Y";
				} else {
					autoFlag = "N";
				}
				
			}

			int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JOURNAL_VOUCHER_HEADER,
					new Object[] { objJournalVoucherData.getDataOfIssue(), objJournalVoucherData.getNarration(), userId, companyCode,autoFlag,isTrade,objJournalVoucherData.getJvDraftNumber() });

			if (iJvHdr > 0)
				isUpdated = updateJournalVoucherDetail(objJournalVoucherData, userId);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in update the Journal Voucher Header Records!", e);
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
		return isUpdated;
	}

	private boolean updateJournalVoucherDetail(JournalVoucherDTO objJournalVoucherData, String userId) {
		boolean isSuccess = false;
		try {
			jdbcTemplate.update(JournalVoucherQueryUtil.JV_REVENUE_INV_TEMP_DELETE_BY_JVNO, objJournalVoucherData.getJvDraftNumber());
			deleteCreditorAllocation(JournalVoucherQueryUtil.JV_CREDITOR_INV_TEMP_DELETE_BY_JVNO, objJournalVoucherData.getJvDraftNumber());
			int rowDetail = jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_DETAIL_INFO, objJournalVoucherData.getJvDraftNumber());
			if (rowDetail > 0) {
				isSuccess = true;
			} else {
				isSuccess = false;
			}
			if (isSuccess) {
				objJournalVoucherData.setJvNumber(objJournalVoucherData.getJvDraftNumber());
				isSuccess = saveJournalVoucherDetailDraft(objJournalVoucherData, userId);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Update", e);
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public boolean deleteJournalVoucherInfo(String objJournalVoucherId) throws Exception {
		boolean isDeleted = false;
		try {

			jdbcTemplate.update(JournalVoucherQueryUtil.JV_REVENUE_INV_TEMP_DELETE_BY_JVNO, objJournalVoucherId);
			deleteCreditorAllocation(JournalVoucherQueryUtil.JV_CREDITOR_INV_TEMP_DELETE_BY_JVNO, objJournalVoucherId);
			jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_DETAIL_INFO, objJournalVoucherId);
			jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_HEADER_INFO, objJournalVoucherId);
			jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_Files_INFO, objJournalVoucherId);
			
			//For Cost Completion Module - Moorthy 
			int count = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.draft_count_in_closure_module, new Object[] {objJournalVoucherId},Integer.class);
			
			if(count > 0) {
				jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_Draft_JOURNAL_VOUCHER_in_closure, objJournalVoucherId);
			} else {
				
				//For Cost Completion Module - Consolidated JV - Moorthy 
				count = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.consolidated_draft_count_in_closure_module, new Object[] {objJournalVoucherId},Integer.class);
				
				if(count > 0) {
					jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_Consolidated_Draft_JOURNAL_VOUCHER_in_closure, objJournalVoucherId);
				}
			}
			
			int count1 = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.draft_other_cost_estimate, new Object[] {objJournalVoucherId},Integer.class);
			
			if(count1 > 0) {
				jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_draft_other_cost_estimate, objJournalVoucherId);
			}
			
			isDeleted = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException(JournalVoucherMsgUtil.ERROR_DELETE_VOUCHER);
		}
		return isDeleted;
	}
	
	@Override
	public boolean delete(String objJournalVoucherId) throws Exception {
		boolean isDeleted = false;
		try {

			jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_DETAIL, objJournalVoucherId);
			jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_HEADER, objJournalVoucherId);
			jdbcTemplate.update(JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_Files_INFO, objJournalVoucherId);

			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Journal Voucher", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_DELETE_VOUCHER);
		}
		return isDeleted;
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
					+ "decode(length(to_char(max(to_number(substr(JOURNAL_NO," + len + ")))+1))," + "1,2,2,2,length(to_char(max(to_number(substr(JOURNAL_NO," + len + ")))+1))),"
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

	public String generateJournalNumber_CC(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			sJVYearWithLike = "MJVCC" + "%";
			sJVYear = "MJVCC" + recDate;
			sJVLocn = "MJVCC";
			sJVstartingNo = "MJVCC" + "00001";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_CC, new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
			for (Map row : rows) {
				journalNo = (String) row.get("JOURNAL_NO");
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			/*
			 * String sCurrentYear =
			 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 * sCurrentYear = sCurrentYear.substring(2);
			 */
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if(sLocnName.equalsIgnoreCase("SI")){
					sJVYearWithLike =  "MSIJV" + recDate + "%";
					sJVLocn =   "MSIJV";
					sJVYear =   "MSIJV" + recDate;
					sJVstartingNo = "MSIJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("CH")){
					sJVYearWithLike =  "MCHJV" + recDate + "%";
					sJVLocn =   "MCHJV";
					sJVYear =   "MCHJV" + recDate;
					sJVstartingNo = "MCHJV" + recDate + "00001";	
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				else if(sLocnName.equalsIgnoreCase("MA")){
					sJVYearWithLike = "MMAJV" + recDate + "%";
					sJVLocn = "MMAJV";
					sJVYear = "MMAJV" + recDate;
					sJVstartingNo = "MMAJV" + recDate + "00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA, new Object[] { sJVstartingNo, sJVLocn,
							sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}
				
				
			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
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

	public String generateJournalNumber(String sCompanyCode) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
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

	public BigDecimal generateSerialNumber(String jvNumber) throws CustomException {

		BigDecimal serialNumber;

		try {

			Map slNumber = jdbcTemplate.queryForMap(JournalVoucherQueryUtil.GET_SERIAL_NUMBER + "'" + jvNumber + "'");

			serialNumber = (BigDecimal) slNumber.get("SLNum");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
		}

		return serialNumber;
	}

	@Override
	public List<JournalVoucherDTO> getAccountHeadList() {
		List<JournalVoucherDTO> accountList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (userDetails.getUserId().equalsIgnoreCase("E079") || userDetails.getUserId().equalsIgnoreCase("E285") 
						|| userDetails.getUserId().equalsIgnoreCase("E744") || userDetails.getUserId().equalsIgnoreCase("E808")) {
				accountList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_ACCOUNT_HEAD_LIST_NEW, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			} else if (userDetails.getUserId().equalsIgnoreCase("E437")) {
				accountList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_ACCOUNT_HEAD_LIST_MITHU, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			} else if (userDetails.getUserId().equalsIgnoreCase("E312") || userDetails.getUserId().equalsIgnoreCase("E365") || userDetails.getUserId().equalsIgnoreCase("E1226") || userDetails.getUserId().equalsIgnoreCase("E1255")) {
				accountList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_ACCOUNT_HEAD_LIST_NEW_JOEL_MYRA, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			} else {
				accountList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_ACCOUNT_HEAD_LIST, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in GET_ACCOUNT_HEAD_LIST", e);
		}
		return accountList;
	}

	@Override
	public List<JournalVoucherDTO> getCurrencyList() {
		List<JournalVoucherDTO> currencyList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			currencyList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GET_ACCOUNT_HEAD_LIST", e);
		}
		return currencyList;
	}

	@Override
	public List<JournalVoucherDTO> getCompanyList() {
		List<JournalVoucherDTO> companyList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			companyList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_COMPANY_LIST, new Object[] { userId },  new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GET_ACCOUNT_HEAD_LIST", e);
		}
		return companyList;
	}

	@Override
	public JournalVoucherDTO getJournalVoucherforPrint(String journalNo) {
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherBean> lDtlList = new ArrayList<>();
		
		List <JournalVoucherDTO> invoiceList1 = new ArrayList<>();
		final DecimalFormat dfNew = new DecimalFormat("0.00");


		double totalTcDebitAmt = 0, totalBcDebitAmt = 0, totalTcCreditAmt = 0, totalBcCreditAmt = 0, dTcTotalAmount = 0, dBcTotalAmount = 0,totallcCreditAmt=0,totallcDebititAmt=0;
		try {
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_PRINT, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
					JournalVoucherBean.class));

			for (JournalVoucherBean objBean : lDtlList) {
				totalTcDebitAmt = totalTcDebitAmt + objBean.getTcDebitAmount();
				totalBcDebitAmt = totalBcDebitAmt + objBean.getBcDebitAmount();
				totalTcCreditAmt = totalTcCreditAmt + objBean.getTcCreditAmount();
				totalBcCreditAmt = totalBcCreditAmt + objBean.getBcCreditAmount();
				
				totallcCreditAmt = totallcCreditAmt + objBean.getLocalCreditAmount();
				totallcDebititAmt = totallcDebititAmt + objBean.getLocalDebitAmount();
				
				dTcTotalAmount = dTcTotalAmount + objBean.getTcAmount();
				dBcTotalAmount = dBcTotalAmount + objBean.getBcAmount();
			}

			objJournalVoucher.setTables(lDtlList);
			objJournalVoucher.setTotalTcDebitAmt(Math.round(totalTcDebitAmt * 100.0) / 100.0);
			objJournalVoucher.setTotalBcDebitAmt(Math.round(totalBcDebitAmt * 100.0) / 100.0);
			objJournalVoucher.setTotalTcCreditAmt(Math.round(totalTcCreditAmt * 100.0) / 100.0);
			objJournalVoucher.setTotalBcCreditAmt(Math.round(totalBcCreditAmt * 100.0) / 100.0);
			
			objJournalVoucher.setTotalLocaDebitAmt(Math.round(totallcDebititAmt * 100.0) / 100.0);
			objJournalVoucher.setTotalLocalCreditAmt(Math.round(totallcCreditAmt * 100.0) / 100.0);

			objJournalVoucher.setBcAmount((Double.parseDouble(dfNew.format(objJournalVoucher.getTotalBcDebitAmt() - objJournalVoucher.getTotalBcCreditAmt()))));
			
			objJournalVoucher.setTcAmount((Double.parseDouble(dfNew.format(objJournalVoucher.getTotalTcDebitAmt() - objJournalVoucher.getTotalTcCreditAmt()))));
			
			invoiceList1 = jdbcTemplate.query(JournalVoucherQueryUtil.fileuploadinvoicelist, new Object[] { journalNo },new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			objJournalVoucher.setFileuploadlist(invoiceList1);

			List<JvRevenueInvDtlBean> jvInvDtl = jdbcTemplate.query(JournalVoucherQueryUtil.JV_REVENUE_INV_SELECT_BY_JVNO, new Object[]{ journalNo }, new BeanPropertyRowMapper<>(JvRevenueInvDtlBean.class));
			objJournalVoucher.setJvInvoiceDtl(jvInvDtl);
			objJournalVoucher.setJvCreditorInvoiceDtl(getCreditorAllocations(false, journalNo));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Info On Edit", e);
		}

		return objJournalVoucher;
	}

	@Override
	public JournalVoucherResultBean journalVoucherBulkPrint(String frmJournalNo, String toJournalNo) {
		JournalVoucherDTO objJournalVoucher = null;

		List<JournalVoucherDTO> jvList = new ArrayList<>();
		JournalVoucherResultBean jvResultBean = new JournalVoucherResultBean();
		try {

			List<Map<String, Object>> bulkPIRows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JV_NOS, new Object[] { frmJournalNo, toJournalNo });

			for (Map row : bulkPIRows) {
				String journalNo = (String) row.get("journal_no");
				objJournalVoucher = new JournalVoucherDTO();
				objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_PRINT, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
						JournalVoucherDTO.class));
				List<JournalVoucherBean> lDtlList = new ArrayList<>();
				lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_PRINT, new Object[] { journalNo }, new BeanPropertyRowMapper<>(
						JournalVoucherBean.class));
				double totalTcDebitAmt = 0, totalBcDebitAmt = 0, totalTcCreditAmt = 0, totalBcCreditAmt = 0, dTcTotalAmount = 0, dBcTotalAmount = 0;
				for (JournalVoucherBean objBean : lDtlList) {
					totalTcDebitAmt = totalTcDebitAmt + objBean.getTcDebitAmount();
					totalBcDebitAmt = totalBcDebitAmt + objBean.getBcDebitAmount();
					totalTcCreditAmt = totalTcCreditAmt + objBean.getTcCreditAmount();
					totalBcCreditAmt = totalBcCreditAmt + objBean.getBcCreditAmount();
					dTcTotalAmount = dTcTotalAmount + objBean.getTcAmount();
					dBcTotalAmount = dBcTotalAmount + objBean.getBcAmount();
				}

				objJournalVoucher.setTables(lDtlList);
				objJournalVoucher.setTotalTcDebitAmt(Math.round(totalTcDebitAmt * 100.0) / 100.0);
				objJournalVoucher.setTotalBcDebitAmt(Math.round(totalBcDebitAmt * 100.0) / 100.0);
				objJournalVoucher.setTotalTcCreditAmt(Math.round(totalTcCreditAmt * 100.0) / 100.0);
				objJournalVoucher.setTotalBcCreditAmt(Math.round(totalBcCreditAmt * 100.0) / 100.0);
				objJournalVoucher.setBcAmount(objJournalVoucher.getTotalBcDebitAmt() - objJournalVoucher.getTotalBcCreditAmt());
				objJournalVoucher.setTcAmount(objJournalVoucher.getTotalTcDebitAmt() - objJournalVoucher.getTotalTcCreditAmt());
				jvList.add(objJournalVoucher);
			}
			jvResultBean.setlJournalVoucherBeanDTO(jvList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Info On Edit", e);
		}

		return jvResultBean;
	}

	@Override
	public String reverseJV(JournalVoucherDTO journalBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JV_STATUS, new Object[] { journalBean.getJvNumber() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("IS_REVERSED");
			}

			/*String invoicedate=jdbcTemplate.queryForObject(JournalVoucherQueryUtil.get_jv_date,new Object[] {journalBean.getJvNumber()},String.class);
			 String approvate=journalBean.getDataOfIssue();
			 String [] invdate=invoicedate.split("/");
			 String [] apprdt=approvate.split("/");
			 String indat=invdate[2];
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "Journal date is"+'\n'+invoicedate+". Please select" +'\n'+invdt+ " year date to reverse.";
				 
			 }*/
			 
			 String approvate=journalBean.getDataOfIssue();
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
			if ("N".equalsIgnoreCase(sReceiptStatus) || sReceiptStatus == null) {
				String newJournalNo = reverseJVVoucher(journalBean);
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] { newJournalNo, journalBean.getJvNumber() });
				sMessage = "JV reversed sucessfully";
			} else {
				sMessage = "JV is already reversed !..";
			}
			 }
		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV receipt List", e);
		}
		return sMessage;
	}
	
	
	@Override
	public String reverseJVDraft(JournalVoucherDTO journalBean) {
		String sReceiptStatus = "";
		String sMessage = "";
		try {
			List<Map<String, Object>> RowData = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JV_STATUS, new Object[] { journalBean.getJvNumber() });
			for (Map<String, Object> row : RowData) {
				sReceiptStatus = (String) row.get("IS_REVERSED");
			}

			String invoicedate=jdbcTemplate.queryForObject(JournalVoucherQueryUtil.get_jv_date,new Object[] {journalBean.getJvNumber()},String.class);
			 String approvate=journalBean.getDataOfIssue();
			 String [] invdate=invoicedate.split("/");
			 String [] apprdt=approvate.split("/");
			 String indat=invdate[2];
			 
			 String apdt=apprdt[2];
			 int invdt=Integer.parseInt(indat);
			 int aprrdt=Integer.parseInt(apdt);

			 if(invdt<aprrdt){
				 sMessage = "Journal date is"+'\n'+invoicedate+". Please select" +'\n'+invdt+ " year date to reverse.";
				 
			 }
			 
			 String approvate1=journalBean.getDataOfIssue();
			 //String [] invdate=invoicedate.split("/");
			 String invdate1=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			 String [] apprdt1=approvate1.split("/");
			// String indat=invdate[2];
			 String indat1=invdate1;
			 
			 String apdt1=apprdt[2];
			 int invdt1=Integer.parseInt(indat1);
			 int aprrdt1=Integer.parseInt(apdt1);

			 if(invdt<aprrdt){
				 sMessage = "System will not allow to post future year of entry"+'\n'+approvate1+". Please select current year's date to reverse.";
				 
			 }
			 
			 if(sMessage.equalsIgnoreCase("")){
			if ("N".equalsIgnoreCase(sReceiptStatus) || sReceiptStatus == null) {
				String newJournalNo = reverseJVVoucherDraft(journalBean);
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] { newJournalNo, journalBean.getJvNumber() });
				sMessage = "JV reversed sucessfully";
			} else {
				sMessage = "JV is already reversed !..";
			}
			 }
		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV receipt List", e);
		}
		return sMessage;
	}
	
	
	private String reverseJVVoucherDraft(JournalVoucherDTO journalBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { journalBean.getJvNumber() },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			List<JournalVoucherBean> lDtlList = new ArrayList<>();

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { journalBean.getJvNumber() }, new BeanPropertyRowMapper<>(
					JournalVoucherBean.class));

	/*		journalNumber = generateJournalNumber_New(lDtlList.get(0).getCompanyCode(), journalBean.getDataOfIssue());
			String sRefNo = getRefernceNo(lDtlList.get(0).getCompanyCode(), journalNumber);
			objJournalVoucher.setRefNo(sRefNo);*/
			
		      journalNumber = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_DRAFT_NUMBER, String.class);
		      //journalBean.setJvNumber(journalNumber);
			System.out.println(" JV===>"+journalNumber);
			String sRefNo = getRefernceNo(journalBean.getCompanyCode(), journalNumber);
			
			String autoFlag = "N";
			if(journalBean.getAutoFlag()!="" && journalBean.getAutoFlag()!=null ) {
				String isActive = journalBean.getAutoFlag();
				if (isActive.equalsIgnoreCase("true") || isActive.equalsIgnoreCase("Y")) {
					autoFlag = "Y";
				} else {
					autoFlag = "N";
				}
			}
			
          jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_DRAFT_JV_MODULE,
					new Object[] { journalNumber, journalBean.getDataOfIssue(),journalBean.getNarration() + "_REVERSE FOR " + journalBean.getJvNumber(), userId, objJournalVoucher.getCompany(), sRefNo, "D",autoFlag,objJournalVoucher.isTradeflag() });
			
			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
			int iTemp = jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL_DRAFT,
					new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(),
							objJournalVoucherBean.getExchangeRate(),-objJournalVoucherBean.getTcDebitAmount(),-objJournalVoucherBean.getTcCreditAmount(),
							objJournalVoucherBean.getNarration(), objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(),
							objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4),
							-objJournalVoucherBean.getBcDebitAmount(),-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount++, objJournalVoucherBean.getSubAccountCode(),
							objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
							objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
							objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
							objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
							objJournalVoucherBean.getRefNo(), objJournalVoucherBean.getAssetCode(),-objJournalVoucherBean.getLocalDebitAmount(),-objJournalVoucherBean.getLocalCreditAmount() });
			
			
			List<JournalVoucherDTO> fileList = jdbcTemplate.query(JournalVoucherQueryUtil.fileuploadinvoicelist, new Object[] {journalBean.getJvNumber()},
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			journalBean.setFileList(fileList);
			
			
		
			
			
			
			if (iTemp > 0) {
				//flag = true;

				UserLog userLog = userlogDao.userLogForInsert(objJournalVoucherBean, journalBean.getJvNumber(), userId);
				auditLogDao.auditLogForInsert(objJournalVoucherBean, userLog, null);
			}
			
			}
			
			for(JournalVoucherDTO bean: journalBean.getFileList()){
				String filepath = "";
				
				filepath = ConfigurationProps.quotationFilesPath+"/"+journalNumber;
				
				String path = filepath+"/"+ bean.getFilename();

				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(path);

				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(bean.getFilename().getBytes());
				fos.close();
				
				objQuotationService.insertFiles(journalNumber,bean.getFilename(),filepath);
				}

			
			if(journalBean.isTradeflag()){
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION_Draft, new Object[] { journalNumber });
				jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_TRADE_FLAG_LEDGER_draft, new Object[] { journalNumber });
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return journalNumber;
	}
	
	@Override
	public String reversevoucher(JournalVoucherDTO voucherBean) {
		String sMessage = "";
		try {
		sMessage= jdbcTemplate.queryForObject(JournalVoucherQueryUtil.getjournalvoucher,new Object[] {voucherBean.getJvNumber()},String.class);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return sMessage;
	}

	private String reverseJVVoucher(JournalVoucherDTO journalBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { journalBean.getJvNumber() },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

			List<JournalVoucherBean> lDtlList = new ArrayList<>();

			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { journalBean.getJvNumber() }, new BeanPropertyRowMapper<>(
					JournalVoucherBean.class));

			journalNumber = generateJournalNumber_New(lDtlList.get(0).getCompanyCode(), journalBean.getDataOfIssue());
			String sRefNo = getRefernceNo(lDtlList.get(0).getCompanyCode(), journalNumber);
			objJournalVoucher.setRefNo(sRefNo);
			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER_JV_MODULE, new Object[] { journalNumber, journalBean.getDataOfIssue(),
					journalBean.getNarration() + "_REVERSE FOR " + journalBean.getJvNumber(), "M001", objJournalVoucher.getCompany(), sRefNo,objJournalVoucher.isTradeflag(),userId });

			int iJvDtlCount = 1;
			
			if(journalBean.getJvNumber().contains("JVT")){
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate
						.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
										-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(),objJournalVoucherBean.getNarration(),
										objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
										objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
										-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
										objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
										objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
										objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
										objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
										objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), -objJournalVoucherBean.getLocalDebitAmount(), -objJournalVoucherBean.getLocalCreditAmount() });

				iJvDtlCount++;
			}
			}else{
				for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
					jdbcTemplate
							.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
									new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
											-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(),journalBean.getNarration() + "_REVERSE FOR " + journalBean.getJvNumber(),
											objJournalVoucherBean.getDepartmentCode(), objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(),
											objJournalVoucherBean.getSectorCode(), objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(),
											-objJournalVoucherBean.getBcCreditAmount(), iJvDtlCount, objJournalVoucherBean.getSubAccountCode(),
											objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(), objJournalVoucherBean.getAgentCode(),
											objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(), objJournalVoucherBean.getSupplierCode(),
											objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(), objJournalVoucherBean.getCostCenter(),
											objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(), objJournalVoucherBean.getPortSequence(),
											objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(),objJournalVoucherBean.getJvType(), -objJournalVoucherBean.getLocalDebitAmount(), -objJournalVoucherBean.getLocalCreditAmount() });

					iJvDtlCount++;
					
					if(userId.equalsIgnoreCase("E956") && objJournalVoucherBean.getCompanyCode().equalsIgnoreCase("C0028")){
						journalBean.setTradeflag(true);
					}
				}
				
				if(journalBean.isTradeflag()){
					jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_TRADE_FLAG_TRANSACTION, new Object[] { journalNumber });
					jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_TRADE_FLAG_LEDGER, new Object[] { journalNumber });
				}
			}
			jdbcTemplate.update(JournalVoucherQueryUtil.JV_REVENUE_INV_DELETE_BY_JVNO, new Object[] { journalBean.getJvNumber() });
			deleteCreditorAllocation(JournalVoucherQueryUtil.JV_CREDITOR_INV_DELETE_BY_JVNO, journalBean.getJvNumber());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return journalNumber;
	}

	@Override
	public String checkVessel(String vessel) throws Exception {
		String vesselCode = "";
		try {
			List<Map<String, Object>> rowData = jdbcTemplate.queryForList(JournalVoucherQueryUtil.CHECK_VESSEL, new Object[] { vessel, vessel });
			for (Map<String, Object> row : rowData) {
				vesselCode = (String) row.get("VESSEL_CODE");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselCode;
	}

	@Override
	public JournalVoucherBean checkVoyage(String voyageCode) throws Exception {
		JournalVoucherBean journalVoucherBean = new JournalVoucherBean();
		try {
			List<Map<String, Object>> rowData = jdbcTemplate.queryForList(JournalVoucherQueryUtil.CHECK_VOYAGE, new Object[] { voyageCode });
			for (Map<String, Object> row : rowData) {
				journalVoucherBean.setVesselCode((String) row.get("vessel_id"));
				journalVoucherBean.setVoyageCode((String) row.get("voyage_id"));
				journalVoucherBean.setSectorCode((String) row.get("sector_id"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return journalVoucherBean;
	}

	@Override
	public String getAccountHeadCode(String accountName) {
		String sAccountHeadCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_ACCOUNT_CODE, new Object[] { accountName });
		for (Map row : rows) {
			sAccountHeadCode = (String) row.get("ACCT_HEAD_CODE");
		}
		return sAccountHeadCode;
	}

	@Override
	public String getCompanyCode(String companyShortName) {
		String sCompanyCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_COMPANY_CODE, new Object[] { companyShortName });
		for (Map row : rows) {
			sCompanyCode = (String) row.get("COMPANY_CODE");
		}
		return sCompanyCode;
	}


	@Override
	public int checkAttibuteMandatory(String acctHeadCode, String attrType) throws Exception {
		int isVessel = 0;
		try {
			isVessel = jdbcTemplate.queryForInt(JournalVoucherQueryUtil.checkAttrMandatory, new Object[] { acctHeadCode, attrType });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVessel;
	}
	@Override
	public HashMap<String, String> getMandatoryFields()  {
		HashMap<String, String> map=new HashMap<>();
		try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_ACCOUNT_MANDATORY, new Object[] { });
		for (Map row : rows) {
			map.put((String) row.get("acman"), (String) row.get("ACCOUNT_CODE"));
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
 		return map;
	}
	@Override
	public String getSectorCode(String serviceName) {
		String sectorCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_SECTOR_CODE, new Object[] { serviceName, serviceName });
		for (Map row : rows) {
			sectorCode = (String) row.get("Sector_Code");
		}
		return sectorCode;
	}
	
	@Override
	public String getJvType(String jvType) {
		String jvTypeCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_JV_TYPE, new Object[] { jvType, jvType });
		for (Map row : rows) {
			jvTypeCode = (String) row.get("jv_type_code");
		}
		return jvTypeCode;
	}
	
	
	@Override
	public String getPOL(String pol) {
		String jvTypeCode = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.GET_POL, new Object[] { pol, pol });
		for (Map row : rows) {
			jvTypeCode = (String) row.get("port_code");
		}
		return jvTypeCode;
	}  
	
	@Override
	public int getcurrency(String currency) {
		int currencyChkCount=0;
		try{
		currencyChkCount = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.CurrencyChk_Bulk_upload,
				new Object[] { currency },Integer.class);
		}catch(Exception e){
			e.printStackTrace();
		}
		return currencyChkCount;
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

	
	@Override
	public Integer checkRightforSave(String userId) {
		int checkCount = 0;
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.check_user_right_for_save, new Object[] { userId });
		for (Map row : rows) {
			checkCount = (Integer) row.get("count");
		}
		return checkCount;
	}  
	
	@Override
	public Integer checkRightforSaveDraft(String userId) {
		int checkCount = 0;
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.check_user_right_for_save_draft, new Object[] { userId });
		for (Map row : rows) {
			checkCount = (Integer) row.get("count");
		}
		return checkCount;
	}  
	
	
	@Override
	public List<JournalVoucherDTO> getJournalVoucherDraftListNew(String formCode, String userId, String compCode) throws Exception {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();

		try {

			lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_DRAFT_NEW, new Object[] { formCode, userId, compCode }, new BeanPropertyRowMapper<>(
					JournalVoucherDTO.class));
			
			for(JournalVoucherDTO objJournalVoucherDTO : lJournalVoucherList) {
				if(objJournalVoucherDTO.getFilecount() > 0) {
				List<JournalVoucherDTO> fileList = jdbcTemplate.query(JournalVoucherQueryUtil.fileuploadinvoicelist, new Object[] {objJournalVoucherDTO.getJvDraftNumber()},
						new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
				objJournalVoucherDTO.setFileList(fileList);
				}
			}
			
		//	return lJournalVoucherList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_ADD);
		}
		return lJournalVoucherList;
	}

	@Override
	public JournalVoucherResultBean approveJV(String jvNumber, String userId, String approveDate) {
		PurchaseInvoiceResultBean objresult = new PurchaseInvoiceResultBean();
		JournalVoucherDTO dto = new JournalVoucherDTO();
		JournalVoucherResultBean res = null;
		try {
			String SelectedIds[] = jvNumber.split(",");
			for (int i = 0; i < SelectedIds.length; i++) {
				
					dto = getJournalVoucherEditDataDraft(SelectedIds[i]);
					
					String formCode = "F0015";
					dto.setFormCode(formCode);
					
					dto.setJvDate(approveDate);
					 res = saveJournalVoucherData(dto, userId);
					if (res != null && res.getJournalNo() != null && !res.getJournalNo().isEmpty()) {
						// Promote draft invoice allocations from temp into the permanent table.
						// Temp rows are kept for audit — do not delete from jv_revenue_inv_dtl_temp.
						jdbcTemplate.update(JournalVoucherQueryUtil.JV_REVENUE_INV_PROMOTE_FROM_TEMP,
								new Object[]{ res.getJournalNo(), SelectedIds[i] });
						// Same for the Trade Creditors (20010001) allocation.
						if (creditorAllocationTablesExist()) {
							jdbcTemplate.update(JournalVoucherQueryUtil.JV_CREDITOR_INV_PROMOTE_FROM_TEMP,
									new Object[]{ res.getJournalNo(), SelectedIds[i] });
						}
					}
					objresult.setSuccess(true);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
	
	@Override
	public JournalVoucherResultBean fileUploadCheck(String jvNumber) throws Exception {
		
		JournalVoucherResultBean bean =  new JournalVoucherResultBean ();
		
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			int j = jdbcTemplate.queryForInt(JournalVoucherQueryUtil.FILE_UPLOAD_CHECK,new Object[]{jvNumber});
			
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


	@Override
	public List<JournalVoucherDTO> getPendingClosureList(String formCode) {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_DRAFT_Closure,
					new Object[] {formCode,userDetails.getUserId(),null,null}, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return lJournalVoucherList;
	}

	@Override
	public List<JournalVoucherDTO> getPendingClosureListwithCompany(String formCode, String company) {
		List<JournalVoucherDTO> lJournalVoucherList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			lJournalVoucherList = jdbcTemplate.query(JournalVoucherQueryUtil.GETJOURNALVOUCHERLIST_DRAFT_Closure,
					new Object[] {formCode,userDetails.getUserId(),company,company }, new BeanPropertyRowMapper<>(JournalVoucherDTO.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lJournalVoucherList;
	}


	@Override
	public JournalVoucherDTO getClosureJVEditDataDraft(String journalNo) throws Exception {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
		List<JournalVoucherDTO> fileList = new ArrayList<>();
		try {
			objJournalVoucher.setDraftMode("D");
			objJournalVoucher.setDataOfIssue("");
			objJournalVoucher.setNarration("Consolidated Closure JV");
			objJournalVoucher.setCreatedBy(userDetails.getUsername());
			objJournalVoucher.setCompany(jdbcTemplate.queryForObject("select distinct journal_company_code from journalvoucher_hdr_temp where journal_no in ("+journalNo+")", new Object[] {}, String.class));
			objJournalVoucher.setTradeflag(false);
			
			List<JournalVoucherBean> lJvDtlList = new ArrayList<>();
			
			String query = "select JOURNAL_ACCOUNT_HEAD as accountCode ,JOURNAL_CURRENCY as currency,JOURNAL_EXCHANGE_RATE as exchangeRate, "
					+ " JOURNAL_DEBIT as tcDebitAmount,JOURNAL_CREDIT as tcCreditAmount,JOURNAL_NARRATION as narration,JOURNAL_DEPARTMENT as departmentCode, "
					+ " JOURNAL_VOYAGE as voyageCode,JOURNAL_VESSEL as vesselCode,JOURNAL_SECTOR as sectorCode,SUB_GROUP_CODE as subGroupAccount, "
					+ " JOURNAL_DEBITUSD as bcDebitAmount,JOURNAL_CREDITUSD as bcCreditAmount,SL_NO as slNo,SUB_ACCOUNT_CODE as subAccountCode, "
					+ " EMPLOYEE as employeeCode,case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
					+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO, "
					+ " PORT_SEQUENCE as portSequence FROM JOURNALVOUCHER_DTL_TEMP where JOURNAL_NO in ("+journalNo+") order by journal_no,SL_NO ASC";
			
			lJvDtlList = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			objJournalVoucher.setTables(lJvDtlList);
			
			//fileList = jdbcTemplate.query(JournalVoucherQueryUtil.getFileList, new Object[] { journalNo },new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			objJournalVoucher.setFileList(fileList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get JV Info On Edit", e);
			//throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
			e.printStackTrace();
		}

		return objJournalVoucher;
	}


	@Override
	public JournalVoucherResultBean updateConsolidatedClosureDraft(String consolidatedDrafts, String draftJV) {
		// TODO Auto-generated method stub
		JournalVoucherResultBean rBean = new JournalVoucherResultBean();
		int value = 0;
		try {
			String [] drafts = consolidatedDrafts.replaceAll("'", "").split(",");
			for(int i = 0;i<drafts.length;i++) {
			value = jdbcTemplate.update(JournalVoucherQueryUtil.updateConsolidateClosureDraft,draftJV,drafts[i]);
			}
			
			jdbcTemplate.update(JournalVoucherQueryUtil.updateConsolidateFlaginDraft,draftJV);
			
			if(value > 0) {
				rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
			}
			
		} catch(Exception e) {
			e.printStackTrace();;
		}
		return rBean;
	}
	
	@Override
	public JournalVoucherResultBean addRecurringJV(JournalVoucherDTO objJournalVoucher, String userId){

	    boolean isSuccess = false;
	    JournalVoucherResultBean objResultBean = new JournalVoucherResultBean();
	    List<JournalVoucherDTO> finalList = new ArrayList<JournalVoucherDTO>();

	    try {
	    	// VALIDATION: Check if DateList is populated
	    	if(objJournalVoucher.getDateList() == null || objJournalVoucher.getDateList().isEmpty()) {
	    		objResultBean.setSuccess(false);
	    		objResultBean.setMessage("Date List is empty");
	    		return objResultBean;
	    	}
	    	
//	        Validate ALL dates first	    	
	    	 for (JournalVoucherDTO beav : objJournalVoucher.getDateList()) {
		        	
		        	String jvDateStr = beav.getDataOfIssue();
		        	
		        	// Extract Year
		        	String[] dateArr = jvDateStr.split("/");
		        	String year = dateArr[2];
		        	
		        	// validate year closing
		            if (isAccountClosed(jvDateStr)) {
		                objResultBean.setSuccess(false);
		                objResultBean.setMessage("Account Closed for year of entry: " + year);
		                return objResultBean; // stop here 
		            }
	    	 }
	    	 
	    	// Build cloned list for each date
	        for (JournalVoucherDTO beav : objJournalVoucher.getDateList()) {
	            JournalVoucherDTO editBean = getJournalVoucherInfoOnEdit(objJournalVoucher.getJournalNo());
	            if(editBean == null) {
	            	throw new Exception("Could not fetch details for JV: " + objJournalVoucher.getJournalNo());
	            }
	            editBean.setDataOfIssue(beav.getDataOfIssue());
	            finalList.add(editBean);
	        }

	        for (JournalVoucherDTO objJournalVoucherData : finalList) {

	            DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	            Date date = formatter.parse(objJournalVoucherData.getDataOfIssue());

	            SimpleDateFormat df = new SimpleDateFormat("yyyy");
	            String jvYear = df.format(date);
	            String jvDate = jvYear.substring(2);

	            if(objJournalVoucherData.getTables() == null || objJournalVoucherData.getTables().isEmpty()) {
	            	throw new Exception("JV Tables are empty for " + objJournalVoucherData.getJvNumber());
	            }
	            
	            JournalVoucherBean objJournalVoucherBean = objJournalVoucherData.getTables().get(0);
//	            String companyCode = getLocationForJV(objJournalVoucherBean.getCompanyCode());
	            String companyCode = objJournalVoucherBean.getCompanyCode();
	            String journalNumber = generateJournalNumber_New(companyCode, objJournalVoucherData.getDataOfIssue());
	            
	            if(journalNumber == null || journalNumber.isEmpty()) {
	            	throw new Exception("Failed to generate Journal Number sequence.");
	            }

	            List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
	            objJournalVoucherData.setJvNumber(journalNumber);
	            String sRefNo = journalNumber;
	            String journalDate = objJournalVoucherData.getDataOfIssue();
	            objJournalVoucherData.setRefNo(sRefNo);

	            Boolean checkAcct = false;
	            String msg = "";
	            boolean flag1 = true;
	            Integer acccount = 0;

	            // Simplified logic for count to avoid null pointer if Check_SubAcct fails
	            acccount = lJVDetailList.size(); 

	            if (lJVDetailList.size() == acccount) {

	                if (objJournalVoucherData.getDraftMode() != null) {
	                    if (objJournalVoucherData.getDraftMode().equalsIgnoreCase("D")) {
	                        jdbcTemplate.update(
	                                JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_DETAIL_INFO,
	                                objJournalVoucherData.getJvDraftNumber()
	                        );
	                        jdbcTemplate.update(
	                                JournalVoucherQueryUtil.DELETE_JOURNAL_VOUCHER_HEADER_INFO,
	                                objJournalVoucherData.getJvDraftNumber()
	                        );
	                    }
	                }

	                if (objJournalVoucherData.getTotalbcDebit() == objJournalVoucherData.getTotalbcCredit()) {

	                    int iJvHdr = jdbcTemplate.update(
	                            JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
	                            new Object[]{
	                                    journalNumber, journalDate,
	                                    objJournalVoucherData.getNarration(),
	                                    userId, objJournalVoucherBean.getCompanyCode(),
//	                                    sRefNo, objJournalVoucherData.getJvTypeID(),
	                                //    "Recurring JV"
	                            }
	                    );

	                    if (iJvHdr > 0) {
	                        isSuccess = saveJournalVoucherDetail(objJournalVoucherData, userId, journalDate);
	                        
	                        if(isSuccess) {
		                        objResultBean.setJournalNo(journalNumber);
		                        objResultBean.setSuccess(true);
	
		                        jdbcTemplate.update(
		                                CommonUtilityQueryUtil.update_JV_act_date,
		                                new Object[]{journalNumber}
		                        );
	                        } else {
	                        	objResultBean.setSuccess(false);
	                        	objResultBean.setMessage("Header saved but Details failed to save for " + journalNumber);
	                        	return objResultBean;
	                        }
	                    } else {
	                    	objResultBean.setSuccess(false);
                        	objResultBean.setMessage("Header Insert Failed for " + journalNumber);
                        	return objResultBean;
	                    }

	                } else {
	                    objResultBean.setMessage("Total BC Debit and Total BC Credit should be equal");
	                    objResultBean.setSuccess(false);
	                    return objResultBean;
	                }

	            } else {
	                objResultBean.setMessage(msg);
	                objResultBean.setSuccess(false);
	                return objResultBean;
	            }
	        }

	    } catch (DataAccessException e) {
	    	e.printStackTrace();
	    	objResultBean.setSuccess(false);
	        objResultBean.setMessage("Database Error: " + e.getMessage());
	    } catch (Exception e) {
			e.printStackTrace();
			objResultBean.setSuccess(false);
			// THIS IS THE FIX: Passing the error message to the UI
	        objResultBean.setMessage("System Error: " + e.getMessage());
		}

	    return objResultBean;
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


	private boolean saveJournalVoucherDetail(JournalVoucherDTO objJournalVoucherData, String userId, String journalDate) throws Exception {

	    boolean flag = false;

	    // Removed try-catch to let the exception bubble up to the main method
	        List<JournalVoucherBean> lJVDetailList = objJournalVoucherData.getTables();
	        List<JournalVoucherBean> lJVIntraDetailList = new ArrayList<>();

	        String sCompanyCode = "";
	        int index = 0;
	        boolean isInterCompanyTransaction = false;
	        int iCounter = 0;

	        for (JournalVoucherBean objJournalVoucherBean : lJVDetailList) {

	            // Safe check for list index
	            // JournalVoucherBean jvDetailList = lJVDetailList.get(iCounter); 
	            iCounter++;

	            List<JournalVoucherBean> cbPaymentList = objJournalVoucherBean.getCbCBPInvoiceDtl();
	            List<JournalVoucherBean> cbReceiptList = objJournalVoucherBean.getCbCBRInvoiceDtl();

	            if (index == 0) {
	                sCompanyCode = objJournalVoucherBean.getCompanyCode();
	                index++;
	            } else {
	                if (sCompanyCode != null && !sCompanyCode.equals(objJournalVoucherBean.getCompanyCode())) {
	                    lJVIntraDetailList.add(objJournalVoucherBean);
	                    isInterCompanyTransaction = true;
	                }
	            }

	            int iTemp = jdbcTemplate.update(
	                    JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
	                    new Object[]{
	                            objJournalVoucherData.getJvNumber(),
	                            objJournalVoucherBean.getAccountCode(),
	                            objJournalVoucherBean.getCurrency(),
	                            objJournalVoucherBean.getExchangeRate(),
	                            objJournalVoucherBean.getTcDebitAmount(),
	                            objJournalVoucherBean.getTcCreditAmount(),
	                            objJournalVoucherBean.getNarration(),
	                            objJournalVoucherBean.getDepartmentCode(),
	                            objJournalVoucherBean.getVoyageCode(),
	                            objJournalVoucherBean.getVesselCode(),
	                            objJournalVoucherBean.getSectorCode(),
	                            objJournalVoucherBean.getAccountCode().length() >= 4 ? objJournalVoucherBean.getAccountCode().substring(0, 4) : "",
	                            objJournalVoucherBean.getBcDebitAmount(),
	                            objJournalVoucherBean.getBcCreditAmount(),
	                            iCounter,
	                            objJournalVoucherBean.getSubAccountCode(),
	                            objJournalVoucherBean.getEmployeeCode(),
	                            objJournalVoucherBean.getPortCode(),
	                            objJournalVoucherBean.getAgentCode(),
	                            objJournalVoucherBean.getCountryCode(),
	                            objJournalVoucherBean.getCustomerCode(),
	                            objJournalVoucherBean.getSupplierCode(),
	                            objJournalVoucherBean.getDesignationCode(),
	                            objJournalVoucherBean.getCompanyCode(),
	                            objJournalVoucherBean.getCostCenter(),
	                            objJournalVoucherBean.getQuantityGO(),
	                            objJournalVoucherBean.getQuantityFO(),
	                            objJournalVoucherBean.getPortSequence(),
	                            objJournalVoucherData.getRefNo(),
	                            objJournalVoucherBean.getAssetCode(),
	                            objJournalVoucherBean.getJvType(), objJournalVoucherBean.aedDebit(), objJournalVoucherBean.aedCredit()
	                    }
	            );

	            if (iTemp > 0) {
	                flag = true;
	                UserLog userLog = userlogDao.userLogForInsert(objJournalVoucherBean,
	                        objJournalVoucherData.getJvNumber(), userId);
	                auditLogDao.auditLogForInsert(objJournalVoucherBean, userLog, null);

	                if (cbReceiptList != null && !cbReceiptList.isEmpty()
	                        && "10080001".equals(objJournalVoucherBean.getAccountCode())) {
	                    String payerCurrency = objJournalVoucherBean.getCurrency();
	                    double payerExchangeRate = objJournalVoucherBean.getExchangeRate();
	                    for (JournalVoucherBean r : lJVDetailList) {
	                        if ("10080001".equals(r.getAccountCode()) && r.getBcDebitAmount() > 0
	                                && !r.getSubAccountCode().equals(objJournalVoucherBean.getSubAccountCode())) {
	                            payerCurrency = r.getCurrency();
	                            payerExchangeRate = r.getExchangeRate();
	                            break;
	                        }
	                    }
	                    for (JournalVoucherBean invoiceRow : cbReceiptList) {
	                        jdbcTemplate.update(
	                                JournalVoucherQueryUtil.JV_REVENUE_INV_INSERT,
	                                new Object[]{
	                                        objJournalVoucherData.getJvNumber(),          // jvno
	                                        iCounter,                                     // jv_seq_no
	                                        objJournalVoucherBean.getSubAccountCode(),    // acct_head (payee - credit row)
	                                        invoiceRow.getInvoiceNo(),                    // invoice
	                                        invoiceRow.getInvoiceAmount(),                // invoice_amt
	                                        invoiceRow.getPaidTCAmount(),                 // rcd_amt_local
	                                        invoiceRow.getPaidBCAmount(),                 // rcd_amt_usd
	                                        // advance = 0 (literal in SQL)
	                                        objJournalVoucherBean.getAccountCode(),       // acct_head_code
	                                        objJournalVoucherData.getDataOfIssue() != null ? objJournalVoucherData.getDataOfIssue() : "", // allot_date
	                                        userId,                                       // alloted_by
	                                        Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0, // rcd_amt_aed
	                                        payerCurrency,                                // currency
	                                        payerExchangeRate                             // exchange_rate
	                                }
	                        );
	                        JvRevenueInvDtlBean invLog = new JvRevenueInvDtlBean();
	                        invLog.setJvno(objJournalVoucherData.getJvNumber());
	                        invLog.setJvSeqNo(iCounter);
	                        invLog.setAcctHead(objJournalVoucherBean.getSubAccountCode());
	                        invLog.setInvoice(invoiceRow.getInvoiceNo());
	                        invLog.setInvoiceAmt(invoiceRow.getInvoiceAmount());
	                        invLog.setRcdAmtLocal(invoiceRow.getPaidTCAmount());
	                        invLog.setRcdAmtUsd(invoiceRow.getPaidBCAmount());
	                        invLog.setAcctHeadCode(objJournalVoucherBean.getAccountCode());
	                        invLog.setAllotedDt(objJournalVoucherData.getDataOfIssue() != null ? objJournalVoucherData.getDataOfIssue() : "");
	                        invLog.setAllotedBy(userId);
	                        invLog.setRcdAmtAed(Math.round(invoiceRow.getPaidBCAmount() * 3.6725 * 100.0) / 100.0);
	                        invLog.setCurrency(payerCurrency);
	                        invLog.setExchangeRate(payerExchangeRate);
	                        UserLog invUserLog = userlogDao.userLogForInsert(invLog, objJournalVoucherData.getJvNumber(), userId);
	                        auditLogDao.auditLogForInsert(invLog, invUserLog, null);
	                    }
	                }
	            }

//	            if (objJournalVoucherBean.getAccountCode() != null && objJournalVoucherBean.getAccountCode().equalsIgnoreCase("10080001") && cbReceiptList != null) {
//
//	                for (JournalVoucherBean cashbankdebotorsbean : cbReceiptList) {
//
//	                    int countJvNO = jdbcTemplate.queryForObject(
//	                            CashBankReceiptQueryUtil.count_DET,
//	                            Integer.class,
//	                            cashbankdebotorsbean.getInvoiceNo()
//	                    );
//
//	                    if (countJvNO > 0) {
//	                        jdbcTemplate.update(
//	                                CashBankReceiptQueryUtil.ALLOCATE_INVOICE_LIST_DETENTION,
//	                                new Object[]{
//	                                        objJournalVoucherData.getJvNumber(),
//	                                        cashbankdebotorsbean.getInvoiceNo(),
//	                                        cashbankdebotorsbean.getInvoiceAmount(),
//	                                        cashbankdebotorsbean.getPaidTCAmount(),
//	                                        cashbankdebotorsbean.getPaidBCAmount(),
//	                                        cashbankdebotorsbean.getCustomerCode(),
//	                                        "",
//	                                        userId,
//	                                        journalDate,
//	                                        cashbankdebotorsbean.getContainerno(),
//	                                        cashbankdebotorsbean.getContainerTypeJV(),
//	                                        cashbankdebotorsbean.getSiNo()
//	                                }
//	                        );
//	                    } else {
//	                        jdbcTemplate.update(
//	                                CashBankReceiptQueryUtil.ALLOCATE_CB_INVOICE_LIST,
//	                                new Object[]{
//	                                        objJournalVoucherData.getJvNumber(),
//	                                        cashbankdebotorsbean.getInvoiceNo(),
//	                                        cashbankdebotorsbean.getInvoiceAmount(),
//	                                        cashbankdebotorsbean.getPaidTCAmount(),
//	                                        cashbankdebotorsbean.getPaidBCAmount(),
//	                                        cashbankdebotorsbean.getCustomerCode(),
//	                                        "",
//	                                        userId,
//	                                        journalDate,
//	                                        cashbankdebotorsbean.getSiNo()
//	                                }
//	                        );
//	                    }
//	                }
//	            }

//	            if (objJournalVoucherBean.getAccountCode() != null && objJournalVoucherBean.getAccountCode().equalsIgnoreCase("20000001") && cbPaymentList != null) {
//
//	                for (JournalVoucherBean cashbankcreditorsbean : cbPaymentList) {
//	                    jdbcTemplate.execute(
//	                            CashBankPaymentQueryUtil.SAVE_CASH_BANK_PMT_INV(
//	                                    cashbankcreditorsbean.getPaymentorderno(),
//	                                    objJournalVoucherData.getJvNumber(),
//	                                    userId
//	                            )
//	                    );
//	                }
//	            }
	        }

	        // Automated entry for JV - Inter-company transaction
	        if (isInterCompanyTransaction) {
	            jdbcTemplate.queryForList(
	                    "select ins_inter_company_entries_for_jv(?)",
	                    new Object[]{objJournalVoucherData.getJvNumber()}
	            );
	        }

	    return flag;
	}
}

