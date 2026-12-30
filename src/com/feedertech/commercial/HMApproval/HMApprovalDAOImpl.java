package com.feedertech.commercial.HMApproval;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class HMApprovalDAOImpl implements HMApprovalDAO{
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public HMApprovalResultBean getHMApprovalList(String selYear) {
		// TODO Auto-generated method stub
		HMApprovalResultBean hmApprovalResultBean=new HMApprovalResultBean();
		List<HMApproval> lhmApproval = new ArrayList<HMApproval>();
		List<HMApproval> lhmApprovalTemp = new ArrayList<HMApproval>();
		//List<HMApprovalDtlBean> lhmApprovalDtl = new ArrayList<HMApprovalDtlBean>();
		List<HMApprovalDtlBean> hmIVList  = new ArrayList<HMApprovalDtlBean>();
		 List<HMApprovalDtlBean> hmWarRiskList  = new ArrayList<HMApprovalDtlBean>();
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			
			//lhmApprovalDtl = jdbcTemplate.query(HMApprovalQueryUtil.GET_HM_APPROVED_LIST , new BeanPropertyRowMapper<HMApprovalDtlBean>(HMApprovalDtlBean.class),new Object[]{ selYear });
			hmIVList = jdbcTemplate.query(HMApprovalQueryUtil.GET_HM_APPROVED_LIST + " and insurance_type ='H&M + IV invoices' ", new BeanPropertyRowMapper<HMApprovalDtlBean>(HMApprovalDtlBean.class),new Object[]{selYear});
			hmWarRiskList = jdbcTemplate.query(HMApprovalQueryUtil.GET_HM_APPROVED_LIST + " and insurance_type ='War Risk Invoices' ", new BeanPropertyRowMapper<HMApprovalDtlBean>(HMApprovalDtlBean.class),new Object[]{selYear});
			
			lhmApprovalTemp=jdbcTemplate.query(HMApprovalQueryUtil.GET_HM_APPROVAL_LIST, new BeanPropertyRowMapper<HMApproval>(HMApproval.class),new Object[]{selYear});
			for (HMApproval hMApproval:lhmApprovalTemp){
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
	public HMApprovalResultBean getVesselQtrAmt(String selYear,String vessel) {
		// TODO Auto-generated method stub
		HMApprovalResultBean hmApprovalResultBean=new HMApprovalResultBean();
		List<HMApproval> lhmApproval = new ArrayList<HMApproval>();
		List<HMApproval> lhmApprovalTemp = new ArrayList<HMApproval>();
		
		double totalValue=0,totalIncValue=0,totPremValue=0,totPremIValue=0,totIssuanceFee=0,totPreIssuanceFee=0;
		double totPremWarRisk=0,totPremIssuWarRisk=0,totWar=0,grandTot=0;
		String vesselName=" ";
		try{
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(selYear))){
			 System.out.println(selYear);
			lhmApprovalTemp=jdbcTemplate.query(HMApprovalQueryUtil.GET_HM_APPROVAL_LIST + " and v.vessel_name like ?", new BeanPropertyRowMapper<HMApproval>(HMApproval.class),new Object[]{selYear,vessel});
			for (HMApproval hMApproval:lhmApprovalTemp){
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
	public HMApprovalResultBean saveHMDetail(HMApproval hmApproval) {
		// TODO Auto-generated method stub
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String HmIVBroker = null,HmWarRiskBroker = null,HmIVPeriod = null,HmWarRiskPeriod = null;
		
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		try{
			int hmId = jdbcTemplate.queryForObject(HMApprovalQueryUtil.SAVE_HM_APPROVAL_HEADER_DETAIL,new Object[]{hmApproval.getSelectedYear(), hmApproval.getHmApprovalList().get(0).getFromDate(), hmApproval.getHmApprovalList().get(0).getToDate(),userDetails.getUserId()},Integer.class);
			for (HMApproval hmApprovalId:hmApproval.getHmApprovalList()){
				jdbcTemplate.update(HMApprovalQueryUtil.SAVE_HM_APPROVAL_INSURANCE_ID,new Object[]{hmId,hmApprovalId.getInsuranceMasterId() });
				
				if(hmApprovalId.getVesselName().equalsIgnoreCase(hmApproval.getHmIVList().get(0).getVesselName())){
					System.out.println(hmApprovalId.getVesselName());
					HmIVBroker = hmApprovalId.getBrokerCode();
					HmIVPeriod = hmApprovalId.getFromDate()+" to "+hmApprovalId.getToDate();
				}
				if(hmApprovalId.getVesselName().equalsIgnoreCase(hmApproval.getHmWarRiskList().get(0).getVesselName())){
					System.out.println(hmApprovalId.getVesselName());
					HmWarRiskBroker = hmApprovalId.getBrokerCode();
					HmWarRiskPeriod = hmApprovalId.getFromDate()+" to "+hmApprovalId.getToDate();
				}
			}
			for (HMApprovalDtlBean hmIVDtlBean : hmApproval.getHmIVList()) {
				if(hmIVDtlBean.getIsApprove().equalsIgnoreCase("true")){
					System.out.println("H&M + IV invoices");
					
					String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmIVBroker}, String.class);
					System.out.println(agentName);
					String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
					String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
					System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
					String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
					String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);					
					
					hmIVDtlBean.setInsuranceType( "H&M + IV invoices");
					jdbcTemplate.update(HMApprovalQueryUtil.SAVE_HM_APPROVAL_IV_DETAIL,new Object[]{hmId,hmIVDtlBean.getVesselName(),hmIVDtlBean.getInsuranceType(),hmIVDtlBean.getQuarter(),hmIVDtlBean.getInvoiceNo(),
							hmIVDtlBean.getDueDate(),hmIVDtlBean.getCalcAmount(),hmIVDtlBean.getActualAmount(),hmIVDtlBean.getRemarks(),null,hmApproval.getSelectedYear() });
									
					/*
						int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_HDR,
								new Object[] {sInvoice,agentAcctCode,hmIVDtlBean.getDueDate(),"USD",1,hmIVDtlBean.getVesselName() + " - H&M + IV invoices - "+HmIVPeriod,
												hmIVDtlBean.getActualAmount(),hmIVDtlBean.getActualAmount(),"","C0002",
												AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId});
						
						jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,sInvoice,"USD",1,0,hmIVDtlBean.getActualAmount(),
								0, hmIVDtlBean.getActualAmount(),"INSERT",CommonUtil.stringToSqlDate(strDate,CommonUtil.DISPLAY_DATE_FORMAT1),0,
								"C0002",agentAcctCode,hmIVDtlBean.getVesselName() + " - H&M + IV invoices - " + HmIVPeriod,null,
								CommonUtil.stringToSqlDate(null,CommonUtil.DISPLAY_DATE_FORMAT1),sRefNo});
					
						int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_DTL,
								new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,hmIVDtlBean.getVesselName() + " - H&M + IV invoices - " + HmIVPeriod,"USD",1,
								hmIVDtlBean.getActualAmount(),hmIVDtlBean.getActualAmount(),
								AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,"C0002",sRefNo});
					 
					System.out.println(sInvoice);*/
				}
			}
			for (HMApprovalDtlBean hmIVDtlBean : hmApproval.getHmWarRiskList()) {
				 if(hmIVDtlBean.getIsApprove().equalsIgnoreCase("true")){
					System.out.println("War Risk Invoices");
					
					String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmWarRiskBroker}, String.class);
					System.out.println(agentName);
					String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
					String location = objPurchaseInvoiceDAO.getLocationForCompany("C0002");
					System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
					String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
					String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);
					
					
					hmIVDtlBean.setInsuranceType( "War Risk Invoices");
					jdbcTemplate.update(HMApprovalQueryUtil.SAVE_HM_APPROVAL_WAR_RISK_DETAIL,new Object[]{hmId,hmIVDtlBean.getVesselName(),hmIVDtlBean.getInsuranceType(),hmIVDtlBean.getQuarter(),hmIVDtlBean.getInvoiceNo(),
							hmIVDtlBean.getDueDate(),hmIVDtlBean.getCalcAmount(),hmIVDtlBean.getActualAmount(),hmIVDtlBean.getRemarks(),null,hmApproval.getSelectedYear() });
							
					/*to_date(?,'dd-mm-yy')*/
					/*System.out.println(hmIVDtlBean.getDueDate());
						int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_HDR,
								new Object[] {sInvoice,agentAcctCode,hmIVDtlBean.getDueDate(),"USD",1,hmIVDtlBean.getVesselName() + " - War Risk invoices - " + HmWarRiskPeriod,
												hmIVDtlBean.getActualAmount(),hmIVDtlBean.getActualAmount(),"","C0002",
												AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId});
						
						jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,sInvoice,"USD",1,0,hmIVDtlBean.getActualAmount(),
								0, hmIVDtlBean.getActualAmount(),"INSERT", CommonUtil.stringToSqlDate(strDate,CommonUtil.DISPLAY_DATE_FORMAT1),0,
								"C0002",agentAcctCode,hmIVDtlBean.getVesselName() + " - War Risk invoices - " +HmWarRiskPeriod,null,
								CommonUtil.stringToSqlDate(null,CommonUtil.DISPLAY_DATE_FORMAT1),
								sRefNo});
					
						int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_DTL,
								new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,hmIVDtlBean.getVesselName() + " - War Risk invoices - " + HmWarRiskPeriod,"USD",1,
								hmIVDtlBean.getActualAmount(),hmIVDtlBean.getActualAmount(),
								AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,"C0002",sRefNo});
					 
					System.out.println(sInvoice);*/
				}
		 }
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

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(HMApprovalQueryUtil.getVessellist);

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

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(HMApprovalQueryUtil.getVesselCode, new Object[] {vesselName.trim().toUpperCase()});

			for (Map row : rows) {

				vesselCode= String.valueOf(row.get("vessel_code"));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return vesselCode;
	}
	
	@Override
	public boolean checkAmount(HMApprovalDtlBean obj) {
		boolean check=false;
		double hm_premium_value =0.0;
		double premium_war_risk =0.0;
		double paidAmt =0.0;
		List<Map<String, Object>> rows=null;
		List<Map<String, Object>> rows1=null;
		try {

			 if (obj.getInsType().equalsIgnoreCase("H&M")){
				  rows = jdbcTemplate.queryForList(HMApprovalQueryUtil.getPremium, new Object[] {obj.getYear(),obj.getVesselName()});
				  rows1 = jdbcTemplate.queryForList(HMApprovalQueryUtil.getHmAppAmt, new Object[] {obj.getYear(),obj.getVesselName(),"H&M + IV INVOICES"});
			}else if (obj.getInsType().equalsIgnoreCase("WAR")){
				 rows = jdbcTemplate.queryForList(HMApprovalQueryUtil.getPremium, new Object[] {obj.getYear(),obj.getVesselName()});
				  rows1 = jdbcTemplate.queryForList(HMApprovalQueryUtil.getHmAppAmt, new Object[] {obj.getYear(),obj.getVesselName(),"WAR RISK INVOICES"});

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
	public String insertUploadData(List<HMApprovalDtlBean> listbean){
		String alrtMsg ="";
		int value=0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String HmIVBroker = "", HmIVPeriod = "" ;
		
		for(HMApprovalDtlBean dtlbean:listbean){
			String fDate = "", tDate = "", HMAmt = "", WARAmt = "", InsType = "" ,insurance_master_id="";
			
			List<Map<String,Object>> getRow = jdbcTemplate.queryForList("select to_char(hm.from_date,'DD/MM/YYYY') as fdate,to_char(hm.to_Date,'DD/MM/YYYY') as tdate, premium_value::text as hmamt, premium_war_risk::text as waramt,insurance_type_id::text as instypeid,hm.insurance_master_id::text as insurance_master_id,hm.broker_code::text HmIVBroker   FROM INSURANCE_TYPE_HM hm join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ? and upper(v.vessel_name) = upper( ? )", new Object[] { dtlbean.getYear(),dtlbean.getVesselName()});
				for(Map<String,Object> getData : getRow){
					fDate = ((String) getData.get("fdate"));
					tDate = ((String) getData.get("tdate"));
					HMAmt = ((String) getData.get("hmamt"));
					WARAmt = ((String) getData.get("waramt"));
					InsType = ((String) getData.get("instypeid"));
					insurance_master_id =  ((String) getData.get("insurance_master_id"));
					HmIVBroker  =  ((String) getData.get("HmIVBroker"));
				}
				
				int hmId = jdbcTemplate.queryForObject(HMApprovalQueryUtil.SAVE_HM_APPROVAL_HEADER_DETAIL,new Object[]{dtlbean.getYear(), fDate, tDate,userDetails.getUserId()},Integer.class);
				jdbcTemplate.update(HMApprovalQueryUtil.SAVE_HM_APPROVAL_INSURANCE_ID,new Object[]{hmId,insurance_master_id });
				HmIVPeriod = fDate+" to "+tDate;
				String agentName = jdbcTemplate.queryForObject("SELECT BROKER_NAME FROM INSURANCE_BROKER_MASTER where BROKER_CODE::int = ?::int", new Object[] {HmIVBroker}, String.class);
				String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
				
				if(dtlbean.getInsType().equalsIgnoreCase("H&M")){
					InsType = "H&M + IV invoices";
					value=	jdbcTemplate.update(HMApprovalQueryUtil.SAVE_HM_APPROVAL_IV_DETAIL,new Object[]{hmId,dtlbean.getVesselName().toUpperCase(),"H&M + IV invoices",dtlbean.getQuarter(),dtlbean.getInvoiceNo(),
							dtlbean.getDueDate(),HMAmt,dtlbean.getActualAmount(),dtlbean.getRemarks(),null,dtlbean.getYear() });
				}else if(dtlbean.getInsType().equalsIgnoreCase("WAR")){
					InsType = "War Risk Invoices";
					value=	jdbcTemplate.update(HMApprovalQueryUtil.SAVE_HM_APPROVAL_WAR_RISK_DETAIL,new Object[]{hmId,dtlbean.getVesselName(),"War Risk Invoices",dtlbean.getQuarter(),dtlbean.getInvoiceNo(),
							dtlbean.getDueDate(),WARAmt,dtlbean.getActualAmount(),dtlbean.getRemarks(),null,dtlbean.getYear() });
				}
				
				if (value != 0) {
					alrtMsg = listbean.size() + " Rows uploaded successfully!";
				} else {
					alrtMsg = "File Upload Failed!";
				}

				
		}
		
		
		
		return alrtMsg;
	}

	@Override
	public HMApprovalResultBean update(HMApprovalDtlBean hmApproval) {
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		try{
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			jdbcTemplate.update(HMApprovalQueryUtil.Update_HM_DETAIL,new Object[]{hmApproval.getInvoiceNo(),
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
	public HMApprovalResultBean ApproveHM(HMApproval hmApproval) {
		// TODO Auto-generated method stub
				HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				String HmIVBroker = "",HmWarRiskBroker = "",HmIVPeriod = "",HmWarRiskPeriod = "",HmIVInsurer="";
				
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				try{
					 for (HMApproval hmApprovalId : hmApproval.getHmApprovalList() ) {
						 
						if(hmApprovalId.getVesselName().equalsIgnoreCase(hmApproval.getHmIVList().get(0).getVesselName())){
							System.out.println(hmApprovalId.getVesselName());
							HmIVBroker = hmApprovalId.getBrokerCode();
							HmIVInsurer = hmApprovalId.getInsurerCode();
							HmIVPeriod = hmApprovalId.getFromDate()+" to "+hmApprovalId.getToDate();
						
						 
					 
						//if(hmApproval.getHmIVList().get(0).getIsApprove().equalsIgnoreCase("true")){
							System.out.println("H&M + IV invoices");
							
							String agentName = jdbcTemplate.queryForObject(" SELECT insurer_name FROM INSURANCE_insurer_MASTER where insurer_CODE::int = ?::int", new Object[] {HmIVInsurer}, String.class);
							System.out.println(agentName);
							String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
							String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
							System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
							//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
							//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
							//String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0001", sInvoice);	
							String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
							String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);					
							
							hmApproval.getHmIVList().get(0).setInsuranceType( "H&M + IV invoices");
							jdbcTemplate.update(HMApprovalQueryUtil.update_HM_APPROVAL_IV_DETAIL,new Object[]{sInvoice,hmApproval.getHmIVList().get(0).getId()  });
											
						 
								int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft,
										new Object[] {sInvoice,agentAcctCode,"",hmApproval.getHmIVList().get(0).getDueDate(),"USD",1,"",hmApproval.getHmIVList().get(0).getDueDate(),
										hmApproval.getHmIVList().get(0).getActualAmount(),hmApproval.getHmIVList().get(0).getActualAmount(),userDetails.getCompanyCode(),
										hmApproval.getHmIVList().get(0).getVesselName() + " - H&M + IV invoices - "+HmIVPeriod,
										AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,"D" });
														

								int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
										new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,hmApproval.getHmIVList().get(0).getVesselName() + " - H&M + IV invoices - " + HmIVPeriod,"USD",1,
										hmApproval.getHmIVList().get(0).getActualAmount(),hmApproval.getHmIVList().get(0).getActualAmount(),
										AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,userDetails.getCompanyCode(),sRefNo});
								
								
								
							 
							System.out.println(sInvoice); 
						}
					}
					// }
					hmApprovalResultBean.setSuccess(true);
				}catch(Exception e){
					e.printStackTrace();
				}
				return hmApprovalResultBean;
	}

	@Override
	public HMApprovalResultBean AprroveWarRisk(HMApproval hmApproval) {
		// TODO Auto-generated method stub
		HMApprovalResultBean hmApprovalResultBean = new HMApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String HmIVBroker = null,HmWarRiskBroker = null,HmIVPeriod = null,HmWarRiskPeriod = null,HmWarRiskInsurer = null;
		
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		try{
			 for (HMApproval hmApprovalId : hmApproval.getHmApprovalList() ) {
				 
				if(hmApprovalId.getVesselName().equalsIgnoreCase(hmApproval.getHmIVList().get(0).getVesselName())){
					System.out.println(hmApprovalId.getVesselName());
					HmWarRiskBroker = hmApprovalId.getBrokerCode();
					HmWarRiskInsurer=hmApprovalId.getInsurerCode();
					HmWarRiskPeriod = hmApprovalId.getFromDate()+" to "+hmApprovalId.getToDate();
				
				//if(hmApproval.getHmIVList().get(0).getIsApprove().equalsIgnoreCase("true")){
					
					String agentName = jdbcTemplate.queryForObject(" SELECT insurer_name FROM INSURANCE_insurer_MASTER where insurer_CODE::int ", new Object[] {HmWarRiskInsurer}, String.class);
					System.out.println(agentName);
					String agentAcctCode = jdbcTemplate.queryForObject("select acct_head_code from vendor_master where lower(vendor_name) like lower(?)", new Object[] {agentName+"%"}, String.class);
					String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
					System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
					//String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
					//String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);	
					String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
					String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
					
					
					hmApproval.getHmIVList().get(0).setInsuranceType( "H&M + IV invoices");
					jdbcTemplate.update(HMApprovalQueryUtil.update_HM_APPROVAL_IV_DETAIL,new Object[]{sInvoice,hmApproval.getHmIVList().get(0).getId()  });
									
				 
					int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft_1,
							new Object[] {sInvoice,agentAcctCode,hmApproval.getHmIVList().get(0).getDueDate(),"USD",1,hmApproval.getHmIVList().get(0).getVesselName() + " - War Risk invoices - " + HmWarRiskPeriod,
							hmApproval.getHmIVList().get(0).getActualAmount(),hmApproval.getHmIVList().get(0).getActualAmount(),"",userDetails.getCompanyCode(),
											AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId,"D"});
					
					int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
							new Object[] {sInvoice,AccountsConstants.TRADE_CREDITORS_AH,hmApproval.getHmIVList().get(0).getVesselName() + " - War Risk invoices - " + HmWarRiskPeriod,"USD",1,
							hmApproval.getHmIVList().get(0).getActualAmount(),hmApproval.getHmIVList().get(0).getActualAmount(),
							AccountsConstants.TRADE_CREDITORS_SG,1,agentAcctCode,userDetails.getCompanyCode(),sRefNo});
					 
					System.out.println(sInvoice); 
				}
			}
			// }
			hmApprovalResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return hmApprovalResultBean;
	}

	@Override
	public HMApprovalResultBean sendMail(HMApprovalDtlBean hmApproval) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		HMApprovalResultBean objhMApprovalResultBean =new HMApprovalResultBean();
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

	

}
