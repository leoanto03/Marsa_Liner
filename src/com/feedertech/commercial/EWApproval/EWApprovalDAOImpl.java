package com.feedertech.commercial.EWApproval;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections4.map.HashedMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class EWApprovalDAOImpl implements EWApprovalDAO{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public EWApprovalResultBean getHMApprovalList(String selYear,String vessel) {
		// TODO Auto-generated method stub
		EWApprovalResultBean hmApprovalResultBean=new EWApprovalResultBean();
		List<EWApproval> lhmApproval = new ArrayList<EWApproval>();
		List<EWApproval> lhmApprovalTemp = new ArrayList<EWApproval>();
		//List<HMApprovalDtlBean> lhmApprovalDtl = new ArrayList<HMApprovalDtlBean>();
		List<EWApprovalDtlBean> hmIVList  = new ArrayList<EWApprovalDtlBean>();
		 List<EWApprovalDtlBean> hmWarRiskList  = new ArrayList<EWApprovalDtlBean>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		String vesselwrcnd = " " ;
		try{
			
			hmWarRiskList = jdbcTemplate.query(EWApprovalQueryUtil.GET_HM_APPROVED_LIST + " and upper(ica.vessel_Name)=upper(simvesselname(?))  ", new BeanPropertyRowMapper<EWApprovalDtlBean>(EWApprovalDtlBean.class),new Object[]{selYear,selYear,selYear,vessel});
			lhmApprovalTemp=jdbcTemplate.query(EWApprovalQueryUtil.GET_HM_APPROVAL_LIST + " and  im.vessel_code= ? ", new BeanPropertyRowMapper<EWApproval>(EWApproval.class),new Object[]{selYear,vessel});
			for (EWApproval hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				totalValue=totalValue+hMApproval.getValues();
				totalIncValue=totalIncValue+hMApproval.getIncreasedValue();
				totPremValue=totPremValue+hMApproval.getPremiumValue();
				totPremIValue=totPremIValue+hMApproval.getPremiumIncreasedValue();
				totIssuanceFee=totIssuanceFee+hMApproval.getIssuanceFee();
				totPreIssuanceFee=totPreIssuanceFee+hMApproval.getTotalIssuance();
				totPremWarRisk=hMApproval.getPremiumWarRisk();
				totPremIssuWarRisk=totPremIssuWarRisk+hMApproval.getWarIssuance();
				totWar=totWar+hMApproval.getTotalWar();
				grandTot=grandTot+(totPremValue+totPremIValue+totPremWarRisk-hMApproval.getNcb() );
				
			}
			
			lhmApproval.addAll(lhmApprovalTemp);
			hmApprovalResultBean.setTotalValue(String.valueOf(totalValue));
			hmApprovalResultBean.setTotalIncValue(String.valueOf(totalIncValue));
			hmApprovalResultBean.setTotPremValue(String.valueOf(totPremValue));
			hmApprovalResultBean.setTotPremIValue(String.valueOf(totPremIValue));
			hmApprovalResultBean.setTotIssuanceFee(String.valueOf(totIssuanceFee));
			hmApprovalResultBean.setTotPreIssuanceFee(String.valueOf(totPreIssuanceFee));
			hmApprovalResultBean.setTotPremWarRisk(String.valueOf(totPremWarRisk));
			hmApprovalResultBean.setTotPremIssuWarRisk(String.valueOf(totPremIssuWarRisk));
			hmApprovalResultBean.setTotWar(String.valueOf(totWar));
			hmApprovalResultBean.setGrandTot(String.valueOf(grandTot));
			hmApprovalResultBean.setLhmApproval(lhmApproval);
			hmApprovalResultBean.setVesselName(vesselName);
			hmApprovalResultBean.setHmIVList(hmIVList);
			hmApprovalResultBean.setHmWarRiskList(hmWarRiskList);
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@Override
	public EWApprovalResultBean getVesselQtrAmt(String selYear,String vessel) {
		// TODO Auto-generated method stub
		EWApprovalResultBean hmApprovalResultBean=new EWApprovalResultBean();
		List<EWApproval> lhmApproval = new ArrayList<EWApproval>();
		List<EWApproval> lhmApprovalTemp = new ArrayList<EWApproval>();
		
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(selYear))){
			 System.out.println(selYear);
			lhmApprovalTemp=jdbcTemplate.query(EWApprovalQueryUtil.GET_HM_APPROVAL_LIST + " and  upper(simvesselname(im.vessel_code))= upper(? ) ", new BeanPropertyRowMapper<EWApproval>(EWApproval.class),new Object[]{selYear,vessel});
			for (EWApproval hMApproval:lhmApprovalTemp){
				vesselName=vesselName+hMApproval.getVesselName()+',';
				totalValue=totalValue+hMApproval.getValues();
				totalIncValue=totalIncValue+hMApproval.getIncreasedValue();
				totPremValue=totPremValue+hMApproval.getPremiumValue();
				totPremIValue=totPremIValue+hMApproval.getPremiumIncreasedValue();
				totIssuanceFee=totIssuanceFee+hMApproval.getIssuanceFee();
				totPreIssuanceFee=totPreIssuanceFee+hMApproval.getTotalIssuance();
				totPremWarRisk=hMApproval.getPremiumWarRisk();
				totPremIssuWarRisk=totPremIssuWarRisk+hMApproval.getWarIssuance();
				totWar=totWar+hMApproval.getTotalWar();
				grandTot=grandTot+(totPreIssuanceFee+totWar);
				
			}
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select (sum(actual_amount))::varchar as total,insurance_type as insType From hm_approval_dtl where vessel_name like ? and year = ?::numeric group by insurance_type",vessel,selYear);
			String totalHMDtlAmt = "0";
			String totalWARDtlAmt = "0";
			for (Map<String, Object> row : rows) {
				if(((String) row.get("insType")).equalsIgnoreCase("H&M + IV invoices")){
					totalHMDtlAmt = ((String) row.get("total"));
				}else if(((String) row.get("insType")).equalsIgnoreCase("War Risk Invoices")){
					totalWARDtlAmt = ((String) row.get("total"));
				}
			}
			hmApprovalResultBean.setTotalHMDtlAmt(totalHMDtlAmt);
			hmApprovalResultBean.setTotalWARDtlAmt(totalWARDtlAmt);
			
			lhmApproval.addAll(lhmApprovalTemp);
			
			
			
			
			
			hmApprovalResultBean.setTotalValue(String.valueOf(totalValue));
			hmApprovalResultBean.setTotalIncValue(String.valueOf(totalIncValue));
			hmApprovalResultBean.setTotPremValue(String.valueOf(totPremValue));
			hmApprovalResultBean.setTotPremIValue(String.valueOf(totPremIValue));
			hmApprovalResultBean.setTotIssuanceFee(String.valueOf(totIssuanceFee));
			hmApprovalResultBean.setTotPreIssuanceFee(String.valueOf(totPreIssuanceFee));
			hmApprovalResultBean.setTotPremWarRisk(String.valueOf(totPremWarRisk));
			hmApprovalResultBean.setTotPremIssuWarRisk(String.valueOf(totPremIssuWarRisk));
			hmApprovalResultBean.setTotWar(String.valueOf(totWar));
			hmApprovalResultBean.setGrandTot(String.valueOf(grandTot));
			hmApprovalResultBean.setLhmApproval(lhmApproval);
			hmApprovalResultBean.setVesselName(vesselName);
			}
			hmApprovalResultBean.setSuccess(true);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

	@Override
	public EWApprovalResultBean saveHMDetail(EWApproval hmApproval) {
		// TODO Auto-generated method stub
		EWApprovalResultBean hmApprovalResultBean = new EWApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String HmIVBroker = null,HmWarRiskBroker = null,HmIVPeriod = null,HmWarRiskPeriod = null;
		
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		Map<String,Double> insTmp = new HashedMap<>();

		try{
			
			Integer lohAppId = null;
			boolean is_save = false;
			////////is_save = false - > then not allowed to save///// 
			try{
				lohAppId = jdbcTemplate.queryForInt(EWApprovalQueryUtil.COUNT_CL, 1, hmApproval.getSelectedYear());
			}catch(EmptyResultDataAccessException ex){
				
			}
			if (lohAppId == null || lohAppId==0) {
				//////To allow direct save instead of checking detail table as it is  new header created////
				is_save = true;
				lohAppId = jdbcTemplate.queryForInt(EWApprovalQueryUtil.INSERT_CL_APPROVE, 1, hmApproval.getSelectedYear());
			}
			
			for (EWApprovalDtlBean lohApprovalDtl : hmApproval.getHmWarRiskList()) {
				if (lohApprovalDtl.getDueDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getActualAmount()>0) {
					if (insTmp == null || insTmp.isEmpty()) {
						insTmp = new HashedMap<>();
						insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getActualAmount());
					} else {
						if (insTmp.containsKey(lohApprovalDtl.getVesselName().toUpperCase())) {
							insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), (insTmp.get(lohApprovalDtl.getVesselName().toUpperCase()) + lohApprovalDtl.getActualAmount()));
						} else {
							insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getActualAmount());
						}
					}
				}
			}
			
			List<Map<String, Object>> vslAmtList = jdbcTemplate.queryForList(EWApprovalQueryUtil.GET_VESSEL_AMOUNT, hmApproval.getSelectedYear(), (hmApproval.getSelectedYear()) );
			
			if(is_save==false){
			/////this is checked if header already exists//////
							/////initializing as true////
				is_save = true;
				for (Entry<String, Double> entry : insTmp.entrySet()) {
					for (Map<String, Object> row3 : vslAmtList) {
						if(row3.get("vesselname") != null && row3.get("vesselname").toString().equals(entry.getKey()) && entry.getValue()>Double.parseDouble(row3.get("tobepaid").toString()) ){
							is_save = false;
							break;
						}
					}
				}
				
				if(is_save==true){
					for (EWApprovalDtlBean lohApprovalDtl : hmApproval.getHmWarRiskList()) {
						if (lohApprovalDtl.getDueDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getActualAmount()>0) {
							////// checking count////
							int count = jdbcTemplate.queryForObject(EWApprovalQueryUtil.CHECK_CL_COUNT,
									new Object[] { lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getActualAmount(), lohApprovalDtl.getVesselName() }, Integer.class);
							if (count > 0) {
								/////// breaking the loop if any of the detail
								/////// is already available in system/////
								is_save = false;
								break;
							}
						}
					}
				}
			}
			
			if(is_save){
				for (EWApprovalDtlBean lohApprovalDtl : hmApproval.getHmWarRiskList()) {
					if (lohApprovalDtl.getDueDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getActualAmount() >0) {
						jdbcTemplate.update(EWApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getDueDate(),
								lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getActualAmount(), lohApprovalDtl.getVesselName(), hmApproval.getSelectedYear(), lohApprovalDtl.getRemarks(),
								1, lohApprovalDtl.getQuarter(), lohApprovalDtl.getInstalment());
						System.out.println("INSERT_LOH_APPROVE_DTL");
					}

					System.out.println("SAVE");
					hmApprovalResultBean.setSuccess(true);
				}
			}else{
				hmApprovalResultBean.setMessage("Already exists for the same!");
				hmApprovalResultBean.setSuccess(false);
			}

			
			
			
			
			
//			int hmId = jdbcTemplate.queryForObject(EWApprovalQueryUtil.SAVE_HM_APPROVAL_HEADER_DETAIL,new Object[]{hmApproval.getSelectedYear(), hmApproval.getHmApprovalList().get(0).getFromDate(), hmApproval.getHmApprovalList().get(0).getToDate(),userDetails.getUserId()},Integer.class);
//			for (EWApproval hmApprovalId:hmApproval.getHmApprovalList()){
//				jdbcTemplate.update(EWApprovalQueryUtil.SAVE_HM_APPROVAL_INSURANCE_ID,new Object[]{hmId,hmApprovalId.getInsuranceMasterId() });
//				
//				if(hmApprovalId.getVesselName().equalsIgnoreCase(hmApproval.getHmIVList().get(0).getVesselName())){
//					System.out.println(hmApprovalId.getVesselName());
//					HmIVBroker = hmApprovalId.getBrokerCode();
//					HmIVPeriod = hmApprovalId.getFromDate()+" to "+hmApprovalId.getToDate();
//				}
//				if(hmApprovalId.getVesselName().equalsIgnoreCase(hmApproval.getHmWarRiskList().get(0).getVesselName())){
//					System.out.println(hmApprovalId.getVesselName());
//					HmWarRiskBroker = hmApprovalId.getBrokerCode();
//					HmWarRiskPeriod = hmApprovalId.getFromDate()+" to "+hmApprovalId.getToDate();
//				}
//			}
//			for (EWApprovalDtlBean hmIVDtlBean : hmApproval.getHmWarRiskList()) {
//				 if(hmIVDtlBean.getIsApprove().equalsIgnoreCase("true")){
//					System.out.println("War Risk Invoices");
//					
//					String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmWarRiskBroker}, String.class);
//					System.out.println(agentName);
//					String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
//					String location = objPurchaseInvoiceDAO.getLocationForCompany("C0002");
//					System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
//					String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
//					String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);
//					
//					
//					hmIVDtlBean.setInsuranceType( "War Risk Invoices");
//					jdbcTemplate.update(EWApprovalQueryUtil.SAVE_HM_APPROVAL_WAR_RISK_DETAIL,new Object[]{hmId,hmIVDtlBean.getVesselName(),hmIVDtlBean.getInsuranceType(),hmIVDtlBean.getQuarter(),hmIVDtlBean.getInvoiceNo(),
//							hmIVDtlBean.getDueDate(),hmIVDtlBean.getCalcAmount(),hmIVDtlBean.getActualAmount(),hmIVDtlBean.getRemarks(),null,hmApproval.getSelectedYear() });
//							
//					/*to_date(?,'dd-mm-yy')*/
//					/*System.out.println(hmIVDtlBean.getDueDate());
//						int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_HDR,
//								new Object[] {sInvoice,agentAcctCode,hmIVDtlBean.getDueDate(),"USD",1,hmIVDtlBean.getVesselName() + " - War Risk invoices - " + HmWarRiskPeriod,
//												hmIVDtlBean.getActualAmount(),hmIVDtlBean.getActualAmount(),"","C0002",
//												AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId});
//						
//						jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
//								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,sInvoice,"USD",1,0,hmIVDtlBean.getActualAmount(),
//								0, hmIVDtlBean.getActualAmount(),"INSERT", CommonUtil.stringToSqlDate(strDate,CommonUtil.DISPLAY_DATE_FORMAT1),0,
//								"C0002",agentAcctCode,hmIVDtlBean.getVesselName() + " - War Risk invoices - " +HmWarRiskPeriod,null,
//								CommonUtil.stringToSqlDate(null,CommonUtil.DISPLAY_DATE_FORMAT1),
//								sRefNo});
//					
//						int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_DTL,
//								new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,hmIVDtlBean.getVesselName() + " - War Risk invoices - " + HmWarRiskPeriod,"USD",1,
//								hmIVDtlBean.getActualAmount(),hmIVDtlBean.getActualAmount(),
//								AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,"C0002",sRefNo});
//					 
//					System.out.println(sInvoice);*/
//				}
//		 }
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}
	
	@Override
	public HashMap<String, String> geInsurancevesselList() {
		HashMap<String, String> map = new HashMap<String, String>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EWApprovalQueryUtil.getVessellist);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("vessel_code")), String.valueOf(row.get("for_year")));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return map;
	}
	
	@Override
	public String getVesselCode(String vesselName) {
		String vesselCode="";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EWApprovalQueryUtil.getVesselCode, new Object[] {vesselName.trim().toUpperCase()});

			for (Map row : rows) {

				vesselCode= String.valueOf(row.get("vessel_code"));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return vesselCode;
	}
	
	@Override
	public boolean checkAmount(EWApprovalDtlBean obj) {
		boolean check=false;
		double hm_premium_value =0.0;
		double premium_war_risk =0.0;
		double paidAmt =0.0;
		List<Map<String, Object>> rows=null;
		List<Map<String, Object>> rows1=null;
		try {

			 if (obj.getInsType().equalsIgnoreCase("H&M")){
				  rows = jdbcTemplate.queryForList(EWApprovalQueryUtil.getPremium, new Object[] {obj.getYear(),obj.getVesselName()});
				  rows1 = jdbcTemplate.queryForList(EWApprovalQueryUtil.getHmAppAmt, new Object[] {obj.getYear(),obj.getVesselName(),"H&M + IV INVOICES"});
			}else if (obj.getInsType().equalsIgnoreCase("WAR")){
				 rows = jdbcTemplate.queryForList(EWApprovalQueryUtil.getPremium, new Object[] {obj.getYear(),obj.getVesselName()});
				  rows1 = jdbcTemplate.queryForList(EWApprovalQueryUtil.getHmAppAmt, new Object[] {obj.getYear(),obj.getVesselName(),"WAR RISK INVOICES"});

			}
			

			for (Map row : rows) {

				hm_premium_value= Double.parseDouble(String.valueOf(row.get("hm_premium_value")));
				premium_war_risk= Double.parseDouble(String.valueOf(row.get("premium_war_risk")));
			}
			
			for (Map row : rows1) {

				paidAmt= Double.parseDouble(String.valueOf(row.get("amt")));
			}

			 if (obj.getInsType().equalsIgnoreCase("H&M")){
				 if(paidAmt <=hm_premium_value  ){
					 check =true; 
				 }
			 }else if (obj.getInsType().equalsIgnoreCase("WAR")){
				 if(paidAmt <=premium_war_risk  ){
					 check =true; 
				 } 
			 }
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return check;
	}
	
	@Override
	public String insertUploadData(List<EWApprovalDtlBean> listbean){
		String alrtMsg ="";
		int value=0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String HmIVBroker = "", HmIVPeriod = "" ;
		
		for(EWApprovalDtlBean dtlbean:listbean){}
		
		
		
		return alrtMsg;
	}

	@Override
	public EWApprovalResultBean update(EWApprovalDtlBean hmApproval) {
		EWApprovalResultBean hmApprovalResultBean = new EWApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		try{
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			jdbcTemplate.update(EWApprovalQueryUtil.UPDATE_EW_APPROVE_DTL,new Object[]{hmApproval.getInvoiceNo(),
					hmApproval.getDueDate(),hmApproval.getCalcAmount(),hmApproval.getActualAmount(),hmApproval.getRemarks(), 
					hmApproval.getId()});
			
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			hmApprovalResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}


	@Override
	public EWApprovalResultBean AprroveWarRisk(EWApproval hmApproval) {
		// TODO Auto-generated method stub
		EWApprovalResultBean hmApprovalResultBean = new EWApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String HmIVBroker = null,HmWarRiskBroker = null,HmIVPeriod = null,HmWarRiskPeriod = null,HmWarRiskInsurer = null;
		
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		try{
			for (EWApprovalDtlBean lohApprovalDtl : hmApproval.getHmIVList() ) {
				String agentAcctCode = "";
				String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
				System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			//	String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
				//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
				//String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0001", sInvoice);	
				String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
				String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
				
				int iTempUD = jdbcTemplate.update(EWApprovalQueryUtil.UPDATE_CL_APPROVE_STATUS, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getDueDate(),
						lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getActualAmount(), userDetails.getUserId(), lohApprovalDtl.getVesselName(),sInvoice,lohApprovalDtl.getRemarks(), lohApprovalDtl.getId() );
				if(iTempUD > 0){
					int iTemp = jdbcTemplate.update(EWApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft,
							new Object[] {sInvoice,agentAcctCode,"",lohApprovalDtl.getDueDate(),"USD",1,userId,"",lohApprovalDtl.getDueDate(),
							lohApprovalDtl.getActualAmount(),lohApprovalDtl.getActualAmount(),userDetails.getCompanyCode(),lohApprovalDtl.getVesselName() + " - EWRI invoices",
							AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo, "D" });
				
				
					int iTemp2 = jdbcTemplate.update(EWApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
							new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,lohApprovalDtl.getVesselName() + " - EWRI invoices" ,"USD",1,
							lohApprovalDtl.getActualAmount(),lohApprovalDtl.getActualAmount(),
							AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,userDetails.getUserId(),sRefNo});
				}
				 
				System.out.println(sInvoice);
			}
			// }
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

	@Override
	public EWApprovalResultBean sendMail(EWApprovalDtlBean hmApproval) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		EWApprovalResultBean objhMApprovalResultBean =new EWApprovalResultBean();
		try {
			 
			
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<BunkerRateEmployeeBean>(BunkerRateEmployeeBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = "appsupport@marsaocean.com";
			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			System.out.println("fromEmailId :" + fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String toCCMailIds = "appsupport@marsaocean.com";
			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			 email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + " All " + ",</div>Good day<br><br>");

			sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(hmApproval.getVesselName())  +" - "+hmApproval.getInsuranceType()
					 + "</b> </div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Invoice No</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Due Date</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Quarter</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Supp inv no</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";

			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + hmApproval.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(hmApproval.getPurchaseInvNO()) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + hmApproval.getDueDate()	+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + hmApproval.getQuarter() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + hmApproval.getActualAmount()  + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + hmApproval.getInvoiceNo()   + "</td>";

			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(hmApproval.getVesselName()) + " - "+hmApproval.getInsuranceType() + " - "+hmApproval.getQuarter());

			try {
				MailUtility.sendMail(email, path);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			objhMApprovalResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objhMApprovalResultBean;
	}
	
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	@Override
	public	CommonUtilityResultBean getCLVessel(){
		CommonUtilityResultBean rsbean = new CommonUtilityResultBean();
		try{
			rsbean.setCommonUtilityBean(  jdbcTemplate.query(EWApprovalQueryUtil.GET_HM_VESSEL_LIST  , new BeanPropertyRowMapper<CommonUtilityBean>(CommonUtilityBean.class),new Object[]{}) );
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsbean;
	}

	@Override
	public EWApprovalResultBean ApprovedList(String year,String vessel) {
		EWApprovalResultBean resultBean = new EWApprovalResultBean();

		List<EWApprovalDtlBean> lohApprovedDtlList = new ArrayList<EWApprovalDtlBean>();
		try {
			System.out.println("year :"+year);
			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			lohApprovedDtlList = jdbcTemplate.query(EWApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST, new BeanPropertyRowMapper<EWApprovalDtlBean>(EWApprovalDtlBean.class), year);
			resultBean.setApprovedList(lohApprovedDtlList);
			lohApprovedDtlList = jdbcTemplate.query(EWApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST+" and upper(simvesselname("+vessel+")) ", new BeanPropertyRowMapper<EWApprovalDtlBean>(EWApprovalDtlBean.class), year);
			resultBean.setApprovedListVsl(lohApprovedDtlList);
		} catch (Exception e) {
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
}
