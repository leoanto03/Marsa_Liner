package com.feedertech.finance.transaction.approvals.ownerExpense;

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
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class OwnersExpenseDaoImpl implements OwnersExpenseDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Override
	public OwnersExpenseResultBean getOwnersExpenseList() {
		OwnersExpenseResultBean objOwnersExpenseResultBean=new OwnersExpenseResultBean();
		List<OwnersExpenseBean> lOwnersExpenseList=new ArrayList<>();
		try{
			lOwnersExpenseList=jdbcTemplate.query(OwnersExpenseQueryUtil.GET_OWNER_EXP_LIST,new BeanPropertyRowMapper<>(OwnersExpenseBean.class));
			objOwnersExpenseResultBean.setlOwnerExpenseList(lOwnersExpenseList);		
			objOwnersExpenseResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
	}

	@Override
	public OwnersExpenseResultBean getFilterList(String sType) {
		OwnersExpenseResultBean objOwnersExpenseResultBean=new OwnersExpenseResultBean();
		List<OwnersExpenseBean> lOwnersExpenseList=new ArrayList<>();
		try{
			if("U".equalsIgnoreCase(sType))
				lOwnersExpenseList=jdbcTemplate.query(OwnersExpenseQueryUtil.GET_OWNER_EXP_LIST,new BeanPropertyRowMapper<>(OwnersExpenseBean.class));
			else if("A".equalsIgnoreCase(sType))
				lOwnersExpenseList=jdbcTemplate.query(OwnersExpenseQueryUtil.GET_APPROVED_OWNER_EXP_LIST,new BeanPropertyRowMapper<>(OwnersExpenseBean.class));
			else if("W".equalsIgnoreCase(sType))
				lOwnersExpenseList=jdbcTemplate.query(OwnersExpenseQueryUtil.GET_UNAPPROVED_OWNER_EXP_LIST,new BeanPropertyRowMapper<>(OwnersExpenseBean.class));
			
			objOwnersExpenseResultBean.setlOwnerExpenseList(lOwnersExpenseList);		
			objOwnersExpenseResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
	}
	
	@Override
	public OwnersExpenseResultBean saveOwnersExpenselist(OwnersExpenseResultBean objOwnersExpenseResultBean) {
		OwnersExpenseResultBean objOwnersExpenseResultretBean = new OwnersExpenseResultBean();
		try {

			
			Double grandBcTotal =  0.00; 
			String sVessel="";
			String sVesselOwner="";
			String sCompanyCode="";
			OwnersExpenseBean objTempBean = new OwnersExpenseBean();
			for (OwnersExpenseBean objOwnersExpenseBean : objOwnersExpenseResultBean.getlOwnerExpenseList()) {
				sVessel=objOwnersExpenseBean.getVessel();
				sVesselOwner=objOwnersExpenseBean.getVesselOwnerCode();
				sCompanyCode=objOwnersExpenseBean.getCompanyCode();
			}
			
			if(sVesselOwner != null && sVesselOwner !=""){
				for (OwnersExpenseBean objOwnersExpenseBean : objOwnersExpenseResultBean.getlOwnerExpenseList()) {
					objTempBean =objOwnersExpenseBean;
					jdbcTemplate.update(
							OwnersExpenseQueryUtil.SAVE_OWNERS_EXPENSE,
							new Object[] { objOwnersExpenseBean.getCompanyCode(),
									objOwnersExpenseBean.getInvoiceNo(),
									objOwnersExpenseBean.getCurrencyCode(),
									objOwnersExpenseBean.getDescription(),
									objOwnersExpenseBean.getExchangeRate(),
									objOwnersExpenseBean.getTcAmount(),
									objOwnersExpenseBean.getBcAmount(),
									objOwnersExpenseBean.getVessel()});
					

				}
				OwnersExpenseBean objAgencyCommision =objOwnersExpenseResultBean.getAgencyCommision();
				objTempBean.setHdrDescription(objAgencyCommision.getHdrDescription());
				
				DateFormat formatter;
				formatter = new SimpleDateFormat("dd/MM/yyyy");
				Date date = formatter.parse(objAgencyCommision.getDaDate());
				SimpleDateFormat df = new SimpleDateFormat("yyyy");
				String jvYear = df.format(date);
				String jvDate = jvYear.substring(2);
				
				// generate DA seq
				String sDaNo = getInvoiceNo(jvYear);
				// add da hdr
				jdbcTemplate.update(OwnersExpenseQueryUtil.SAVE_DA_HDR,
						new Object[] { sDaNo,objAgencyCommision.getDaDate(),sVessel,sVesselOwner,objAgencyCommision.getHdrDescription()});
				
				// add da dtl
				for (OwnersExpenseBean objOwnersExpenseBean : objOwnersExpenseResultBean.getlOwnerExpenseList()) {
					jdbcTemplate.update(OwnersExpenseQueryUtil.SAVE_DA_DTL,
							new Object[] { sDaNo,
									objOwnersExpenseBean.getCompanyCode(),
									objOwnersExpenseBean.getInvoiceNo(),
									objOwnersExpenseBean.getCurrencyCode(),
									objOwnersExpenseBean.getDescription(),
									objOwnersExpenseBean.getExchangeRate(),
									objOwnersExpenseBean.getTcAmount(),
									objOwnersExpenseBean.getBcAmount()});
					
					
					grandBcTotal += objOwnersExpenseBean.getBcAmount();
					
				}
				String result= "";
				int i = 0;
	 List<String> invoiceNo = jdbcTemplate.queryForList(OwnersExpenseQueryUtil.GET_INVOICE_NO, new Object[] { sDaNo}, String.class);
	     for(String s : invoiceNo)
	     {
	    	 if(i == 0){
	    		 i = 1;
	    		 result = s;
	    	 } else
	    		 result += "," +s;
	     }
				
				// add agency commision
				
				jdbcTemplate.update(OwnersExpenseQueryUtil.SAVE_DA_DTL,
						new Object[] { sDaNo,
								sCompanyCode,
								"",
								objAgencyCommision.getCurrencyCode(),
								objAgencyCommision.getDescription(),
								objAgencyCommision.getExchangeRate(),
								objAgencyCommision.getTcAmount(),
								objAgencyCommision.getBcAmount()});

				grandBcTotal += objAgencyCommision.getBcAmount();
				
					System.out.println("Print Grand BC" + grandBcTotal);
				// genereate PCN for this expense
				String sPcnNO=generateOwnersExpense(sDaNo,objTempBean,grandBcTotal,objOwnersExpenseResultBean,result);
							
				jdbcTemplate.update(OwnersExpenseQueryUtil.UPDATE_PCN_HDR,
						new Object[] { sPcnNO,sDaNo});
				
				objOwnersExpenseResultretBean.setSuccess(true);
			}else{
				objOwnersExpenseResultretBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			objOwnersExpenseResultretBean.setSuccess(false);
		}
		return objOwnersExpenseResultretBean;
	}

	private String getInvoiceNo(String year) {
		String sDaNo="";
		String startingNo = "DA" + year.substring(2);
		String sLike = "DA" + year.substring(2)+"%";
		System.out.println("sLike");
		
		System.out.println(sLike);
		
		sDaNo = jdbcTemplate.queryForObject(OwnersExpenseQueryUtil.GET_DA_NO, 
				new Object[] {startingNo,sLike }, String.class);
		
		return sDaNo;
	}

	public String generateOwnersExpense( String sDaNo,OwnersExpenseBean objOwnersExpenseBean, 
			double grandBcTotal,OwnersExpenseResultBean objOwnersExpenseResultBean ,String result) throws ParseException{

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Double grandTcTotal = 0.00;
		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetLocationWithInvoiceNo,
				new Object[] { objOwnersExpenseBean.getCompanyCode() });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}

		OwnersExpenseBean objAgencyCommision =objOwnersExpenseResultBean.getAgencyCommision();

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String sCurrentdate = objAgencyCommision.getDaDate();
		
		String creditNoteNo = generateCreditNoteNumber_New(sLocnName ,sCurrentdate  );
		String creditNoteDate = sCurrentdate;
		String acctHeadCode = objOwnersExpenseBean.getVesselOwnerCode();	
		PurchaseCreditNoteBean objPurchaseCreditNoteBean = new PurchaseCreditNoteBean();
		objPurchaseCreditNoteBean.setNarration(objOwnersExpenseBean.getHdrDescription());
		objPurchaseCreditNoteBean.setExchangeRate(objOwnersExpenseBean.getExchangeRate());
		objPurchaseCreditNoteBean.setCurrencyCode(objOwnersExpenseBean.getCurrencyCode());
		objPurchaseCreditNoteBean.setCompanyCode(objOwnersExpenseBean.getCompanyCode());
		objPurchaseCreditNoteBean.setAccountName(acctHeadCode);
		objPurchaseCreditNoteBean.setCreditNoteDate(creditNoteDate);
		String invoiceNo = result;
		String currencyCode = objPurchaseCreditNoteBean.getCurrencyCode();
		double exchangeRate = objPurchaseCreditNoteBean.getExchangeRate();
		String narration = objPurchaseCreditNoteBean.getNarration();
		String voyage = "";
		String creditNoteRefNo = creditNoteNo;
		String mainAcctCode = AccountsConstants.TRADE_CREDITORS_AH;
		String mainSubGroupCode = AccountsConstants.TRADE_CREDITORS_SG;
		objPurchaseCreditNoteBean.setCreditNoteNo(creditNoteNo);
		
		//Get currency exchange rate by passig supplier
		System.out.println("acctHeadCode");
		System.out.println(acctHeadCode);
		Map portMasterVal = jdbcTemplate.queryForMap(OwnersExpenseQueryUtil.GET_SUPPLIER_INFO, new Object[] { acctHeadCode} );
		 currencyCode = (String) portMasterVal.get("vendorCurrencyCode");
		 exchangeRate = Double.parseDouble(String.valueOf(portMasterVal.get("exchangeRate")));
		 System.out.println("exchangeRate" +exchangeRate);
	/*	try{
		 exchangeRate = Double.parseDouble(String.valueOf(portMasterVal.get("exchangeRate")));
		}catch(Exception e){
			e.printStackTrace();
			if(!CommonUtil.returnEmptyForNull(e.getMessage()).isEmpty()){
				objOwnersExpenseResultretBean.setMessage("hi");
			}
		}*/
		//Calculation grand Total
		grandTcTotal = grandBcTotal * (exchangeRate);
		
		int iCNHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteData_owner,
				new Object[] { creditNoteNo, creditNoteDate, acctHeadCode, currencyCode, exchangeRate, invoiceNo, 
				narration, objOwnersExpenseBean.getCompanyCode(), userDetails.getUserId(),
						"N", voyage, grandBcTotal,grandTcTotal, mainAcctCode, mainSubGroupCode,
						creditNoteRefNo });

		String company_code="";
		if (iCNHdr > 0) {
			jdbcTemplate.update(OwnersExpenseQueryUtil.INSERT_GL_PCN,
					new Object[] { creditNoteDate,mainAcctCode,creditNoteNo ,grandBcTotal,0.00,0,mainSubGroupCode,
					currencyCode,exchangeRate,grandTcTotal,0.00,0,objOwnersExpenseBean.getCompanyCode(),acctHeadCode});
					
					
			//GENERAL LEDGER
			
			
			
			
			
			
			savecreditHeaderProcedureCall(objPurchaseCreditNoteBean, "save",grandBcTotal,grandTcTotal);
			int iCounter =1;
			for (OwnersExpenseBean objOwnersExpenseloopBean : objOwnersExpenseResultBean.getlOwnerExpenseList()) {
				 company_code=objOwnersExpenseloopBean.getCompanyCode();
				jdbcTemplate
						.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData_owner,
								
								new Object[] { creditNoteNo, "10120001", objOwnersExpenseloopBean.getCurrencyCode(),
										objOwnersExpenseloopBean.getExchangeRate(), objOwnersExpenseloopBean.getTcAmount(),
										objOwnersExpenseloopBean.getDescription(), objOwnersExpenseloopBean.getBcAmount(), iCounter,
										"10120001".substring(0, 4), objOwnersExpenseloopBean.getVesselOwnerCode(),
										"", "",	"", "",	"", "",	"", "",	"", "",	"", "",	"", "",
										objOwnersExpenseloopBean.getVessel(), "" ,objOwnersExpenseloopBean.getCompanyCode()});

				iCounter++;
			}
			
			//OwnersExpenseBean objAgencyCommision =objOwnersExpenseResultBean.getAgencyCommision();
			
			jdbcTemplate
			.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetailData_owner,
					new Object[] { creditNoteNo, "40020001", objAgencyCommision.getCurrencyCode(),
							objAgencyCommision.getExchangeRate(), objAgencyCommision.getTcAmount(),
							objAgencyCommision.getDescription(), objAgencyCommision.getBcAmount(), iCounter,
							"40020001".substring(0, 4), "",
							"", "",	"", "",	"", "",	"", "",	"", "",	"", "",	"", "",
							"", "" ,company_code});
			grandTcTotal += objAgencyCommision.getTcAmount();
			grandBcTotal += objAgencyCommision.getBcAmount();
			
		}  
		String a[]=new String[100];
		if(result.contains(",")){
			a=result.split(",");
		}else{
			a[0]=result;
		}
		String data="";
		for(int i=0;i<a.length;i++){
			if(i>0){
				data=data+"','";
			}
			data=data+a[i];
		}
		Object[] params = new Object[] { creditNoteNo};
	    	int row = jdbcTemplate.update(OwnersExpenseQueryUtil.UPDATE_INVOICE_ALLOCATED + " where particulars in  ('"+data+"') " , params);
		objPurchaseCreditNoteBean.setCreditNoteCode(creditNoteNo);
		
		return creditNoteNo;
	}
	
	private boolean savecreditHeaderProcedureCall(PurchaseCreditNoteBean objCreditNoteBean, String method ,double totalBcAmount,double totalTcAmount) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(objCreditNoteBean.getCreditNoteNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objCreditNoteBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(objCreditNoteBean.getExchangeRate());
			objGeneralLedgerProcedureBean.setBcAmount(totalBcAmount);
			objGeneralLedgerProcedureBean.setTcAmount(totalTcAmount);
			objGeneralLedgerProcedureBean.setLedgerDate(objCreditNoteBean.getCreditNoteDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objCreditNoteBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objCreditNoteBean.getAccountName());
			objGeneralLedgerProcedureBean.setNarration(objCreditNoteBean.getNarration());
			

			
			if (method.equalsIgnoreCase("save")){		
				
		//		String currencyCode = 	 jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
				jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
						objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
						objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
						objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
						 objGeneralLedgerProcedureBean.getBcAmount(),0,objGeneralLedgerProcedureBean.getLedgerDate(),0,
						objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
						objGeneralLedgerProcedureBean.getNarration(),null,null,null});

			//	isSuccess = GeneralLedgerProcedureUtil.saveCreditEntryForHeaderProcedureCallNEW(objGeneralLedgerProcedureBean, conn);
			}
				
			else{
				//GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);	
			}
				

			
		} catch (DataAccessException e) {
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
	
	public String generateCreditNoteNumber_New(String sLocnName , String recDate) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "",sCNStartingNo="";
		//	sCurrentYear = sCurrentYear.substring(2);
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		Date date = formatter.parse(recDate);
		SimpleDateFormat df = new SimpleDateFormat("yyyy");
		String receiptDateyear = df.format(date);
		String sCurrentYear = receiptDateyear.substring(2);
		try {
		//	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			
			if (!sLocnName.equalsIgnoreCase("DU")) {
				//	sCurrentYear = sCurrentYear.substring(2);
					//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
					//sCNLocn = "PCN" + sLocnName + sCurrentYear;
					
					sCNYear = "GPCN" + sCurrentYear + "%";
					sCNLocn =  "GPCN";
					sCNStartingNo= "GPCN" + sCurrentYear+"00001";
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
							new Object[] { sCNStartingNo, sCNLocn, sCNYear });
					for (Map row : rows) {
						creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
					}
				} else {
					//sCurrentYear = sCurrentYear.substring(2);
					sCNYear = "GPCN" + sCurrentYear + "%";
					sCNLocn = "GPCN";
					sCNStartingNo="GPCN" + sCurrentYear+"00001";
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
							new Object[] { sCNStartingNo, sCNLocn, sCNYear });
					for (Map row : rows) {
						creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
					}
				}
//			if (!sLocnName.equalsIgnoreCase("DU")) {
//				sCurrentYear = sCurrentYear.substring(2);
//				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
//				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
//				
//				sCNYear = sLocnName + "PCN" + sCurrentYear + "%";
//				sCNLocn = sLocnName + "PCN";
//				sCNStartingNo=sLocnName+"PCN" + sCurrentYear+"00001";
//				
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
//						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
//				for (Map row : rows) {
//					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
//				}
//			} else {
////				sCurrentYear = sCurrentYear.substring(2);
//				sCNYear = "PCN" + sCurrentYear + "%";
//				sCNLocn = "PCN";
//				sCNStartingNo="PCN" + sCurrentYear+"00001";
//				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
//						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
//				for (Map row : rows) {
//					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
//				}
//			}

		} catch (DataAccessException e) {
		}
		return creditNoteNoValue;
	}
	
	
	public String generateCreditNoteNumber(String sLocnName) {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "",sCNStartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
				sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = sLocnName + "PCN" + sCurrentYear + "%";
				sCNLocn = sLocnName + "PCN";
				sCNStartingNo=sLocnName+"PCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "PCN" + sCurrentYear + "%";
				sCNLocn = "PCN";
				sCNStartingNo="PCN" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return creditNoteNoValue;
	}
	
	
	@Override
	public List<OwnersExpenseBean> getDAlist() {
		List<OwnersExpenseBean> lDAList=new ArrayList<>();
		try{
			lDAList=jdbcTemplate.query(OwnersExpenseQueryUtil.GET_DA_LIST,new BeanPropertyRowMapper<>(OwnersExpenseBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return lDAList;
	}

	@Override
	public OwnersExpenseResultBean getUnAllocatedList(OwnersExpenseBean objOwnersExpenseBean) {
		OwnersExpenseResultBean objOwnersExpenseResultBean=new OwnersExpenseResultBean();
		List<OwnersExpenseBean> lOwnersExpenseList=new ArrayList<>();
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			System.out.println("companyCode " + userDetails.getCompanyCode());
			String sDynamicQuery=" select * from vw_owners_expenses_new('"+userDetails.getCompanyCode()+"') where invoiceno  is not null ";
			
			if(objOwnersExpenseBean.getVessel() !=null && objOwnersExpenseBean.getVessel()!="" ){
				sDynamicQuery += " and vessel='"+objOwnersExpenseBean.getVessel()+"'";
			}
				
			if(objOwnersExpenseBean.getVesselOwnerCode() !=null && objOwnersExpenseBean.getVesselOwnerCode() != "" ){
				sDynamicQuery += " and vesselownercode='"+objOwnersExpenseBean.getVesselOwnerCode()+"'";
			}
			
			if(!objOwnersExpenseBean.getFromDate().equals("") && !objOwnersExpenseBean.getToDate().equals("")){
				sDynamicQuery += " and invoicedt BETWEEN TO_DATE('"+objOwnersExpenseBean.getFromDate()+"','DD-MM-YYYY') AND TO_DATE('"+objOwnersExpenseBean.getToDate()+"','DD-MM-YYYY') ";
			}
			
			lOwnersExpenseList=jdbcTemplate.query(sDynamicQuery,new BeanPropertyRowMapper<>(OwnersExpenseBean.class));
			objOwnersExpenseResultBean.setlOwnerExpenseList(lOwnersExpenseList);		
			objOwnersExpenseResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objOwnersExpenseResultBean;
	}

	@Override
	public List<Map<String, Object>> generateExcelExport() {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    rows = jdbcTemplate.queryForList(OwnersExpenseQueryUtil.Excel);
	    return rows;
	}

}
