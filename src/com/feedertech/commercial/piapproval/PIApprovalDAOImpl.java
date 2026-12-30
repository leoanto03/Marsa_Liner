package com.feedertech.commercial.piapproval;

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

import com.feedertech.commercial.HMApproval.HMApprovalQueryUtil;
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
public class PIApprovalDAOImpl implements PIApprovalDAO {
@Autowired
JdbcTemplate jdbcTemplate;

@Autowired	
PurchaseInvoiceDAO objPurchaseInvoiceDAO;

@Override
public PIApprovalResultBean getPIApproval(String yearValue) {
	// TODO Auto-generated method stub
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	List<PIApprovalBean> liPIApprovalBean=new ArrayList<PIApprovalBean>();
	List<PIApprovalBean> liPIApprovalBeanTemp=new ArrayList<PIApprovalBean>();
	List<PIApprovalDtlBean> liPIApprovedDtlList = new ArrayList<PIApprovalDtlBean>();
	double totPIPremium=0,totalTotPIPremium=0,totAdjustment=0,totFDD=0,totalPIFDD=0;
	try{
		liPIApprovalBeanTemp=jdbcTemplate.query(PIApprovalQueryUtil.GETPI_APPROVAL_LIST,new Object[]{yearValue},new BeanPropertyRowMapper<PIApprovalBean>(PIApprovalBean.class));
		for (PIApprovalBean piApprovalBean : liPIApprovalBeanTemp) {
			totPIPremium=totPIPremium + piApprovalBean.getPniPremium();
			totAdjustment=totAdjustment+piApprovalBean.getAdjustment();
			totalTotPIPremium=totalTotPIPremium+totPIPremium+totAdjustment;
			totFDD=totFDD+piApprovalBean.getFdndPremium();
			totalPIFDD=totalPIFDD+piApprovalBean.getTotalFdndPniPremium();
		}
		
		String query="select pi_id as id,to_char(due_Date,'dd/mm/yyyy') as dueDate,actual_amount as actualAmount,vessel_name as vesselName, invoice as invoiceNo, pin_no as purchaseInvNO,quarter, remarks as remarks,invoice_type as type from pi_approval inner join vessel_master using(vessel_code) where for_year::numeric = ?::numeric and (pin_no is null or pin_no='') order by pi_id" ;
		liPIApprovedDtlList = jdbcTemplate.query(query,new Object[]{yearValue}, new BeanPropertyRowMapper<PIApprovalDtlBean>(PIApprovalDtlBean.class) );
		piApprovalResultBean.setTotPIPremium(totPIPremium);
		piApprovalResultBean.setTotAdjustment(totAdjustment);
		piApprovalResultBean.setTotalTotPIPremium(totalTotPIPremium);
		piApprovalResultBean.setTotFDD(totFDD);
		piApprovalResultBean.setTotalPIFDD(totalPIFDD);
		liPIApprovalBean.addAll(liPIApprovalBeanTemp);
		piApprovalResultBean.setlPIApprovalBean(liPIApprovalBean);
		piApprovalResultBean.setlPIApproveDtlBean(liPIApprovedDtlList);
		piApprovalResultBean.setSuccess(true);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResultBean;
}

@Override
public PIApprovalResultBean approvedList(String yearValue) {
	// TODO Auto-generated method stub
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	List<PIApprovalDtlBean> liPIApprovedDtlList = new ArrayList<PIApprovalDtlBean>();
	try{
		String query="select pi_id as id,to_char(due_Date,'dd/mm/yyyy') as dueDate,actual_amount as actualAmount,vessel_name as vesselName, invoice as invoiceNo, pin_no as purchaseInvNO,quarter, remarks as remarks,invoice_type as type from pi_approval inner join vessel_master using(vessel_code) where for_year::numeric = ?::numeric and (pin_no is not null and pin_no <> '') order by pi_id" ;
		liPIApprovedDtlList = jdbcTemplate.query(query,new Object[]{yearValue}, new BeanPropertyRowMapper<PIApprovalDtlBean>(PIApprovalDtlBean.class) );

		piApprovalResultBean.setApprovedList(liPIApprovedDtlList);
		piApprovalResultBean.setSuccess(true);
				
	
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResultBean;
}

@Override
public PIApprovalResultBean getVslPIApproval(String yearValue,String vessel) {
	// TODO Auto-generated method stub
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	List<PIApprovalBean> liPIApprovalBean=new ArrayList<PIApprovalBean>();
	List<PIApprovalBean> liPIApprovalBeanTemp=new ArrayList<PIApprovalBean>();
	List<PIApprovalDtlBean> liPIApprovedDtlList = new ArrayList<PIApprovalDtlBean>();
	double totPIPremium=0,totalTotPIPremium=0,totAdjustment=0,totFDD=0,totalPIFDD=0;
	try{
		liPIApprovalBeanTemp=jdbcTemplate.query(PIApprovalQueryUtil.GETPI_APPROVAL_LIST_DTL,new Object[]{yearValue,vessel},new BeanPropertyRowMapper<PIApprovalBean>(PIApprovalBean.class));
		for (PIApprovalBean piApprovalBean : liPIApprovalBeanTemp) {
			totPIPremium=totPIPremium + piApprovalBean.getPniPremium();
			totAdjustment=totAdjustment+piApprovalBean.getAdjustment();
			totalTotPIPremium=totalTotPIPremium+totPIPremium+totAdjustment;
			totFDD=totFDD+piApprovalBean.getFdndPremium();
			totalPIFDD=totalPIFDD+piApprovalBean.getTotalFdndPniPremium();
		}
		if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(yearValue))){
			yearValue = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		}
		System.out.println(yearValue);
		String totalDtlAmt = jdbcTemplate.queryForObject("select sum(actual_amount) as totalDtlAMt From pi_approval where for_year = ? and vessel_code  like ?", new Object[] { yearValue, vessel }, String.class);
		String query="select pi_id as id,to_char(due_Date,'dd/mm/yyyy') as dueDate,actual_amount as actualAmount,premium_amount as calcAmount,vessel_name as vesselName, invoice as invoiceNo, pin_no as purchaseInvNO,quarter, remarks as remarks,invoice_type as type from pi_approval inner join vessel_master using(vessel_code) where for_year::numeric = ?::numeric and vessel_name like ? order by pi_id" ;
		liPIApprovedDtlList = jdbcTemplate.query(query,new Object[]{yearValue,vessel}, new BeanPropertyRowMapper<PIApprovalDtlBean>(PIApprovalDtlBean.class) );
		liPIApprovedDtlList.get(0).setTotalDtlAmt(totalDtlAmt);
		piApprovalResultBean.setTotPIPremium(totPIPremium);
		piApprovalResultBean.setTotAdjustment(totAdjustment);
		piApprovalResultBean.setTotalTotPIPremium(totalTotPIPremium);
		piApprovalResultBean.setTotFDD(totFDD);
		piApprovalResultBean.setTotalPIFDD(totalPIFDD);
		liPIApprovalBean.addAll(liPIApprovalBeanTemp);
		piApprovalResultBean.setlPIApprovalBean(liPIApprovalBean);
		piApprovalResultBean.setlPIApproveDtlBean(liPIApprovedDtlList);
		piApprovalResultBean.setSuccess(true);
	}catch(Exception e){
		e.printStackTrace();
	}
	return piApprovalResultBean;
}

@Override
public PIApprovalResultBean approveDetail(PIApproveBeanDto PIApprovalBean) {
	// TODO Auto-generated method stub
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	//System.out.println(PIApprovalBean.getpIApprovalList().get(0).getVesselName());
	
	try{
		 for (PIApprovalBean piApprovalBean : PIApprovalBean.getpIApprovalList() ) {
			 if(piApprovalBean.getVesselName().equalsIgnoreCase(PIApprovalBean.getpIList().get(0).getVesselName())){
			jdbcTemplate.update(PIApprovalQueryUtil.INSERT_PREMIUM_DETAIL,new Object[]{piApprovalBean.getInsuranceTypeId(),
					piApprovalBean.getForYear(),piApprovalBean.getFromDate(),piApprovalBean.getToDate(),piApprovalBean.getClubCode(),
					piApprovalBean.getVesselCode(),piApprovalBean.getTotalFdndPniPremium(),piApprovalBean.getCreaditNote(),piApprovalBean.getCreatitNoteAmt(),
					PIApprovalBean.getpIList().get(0).getRemarks(),PIApprovalBean.getpIList().get(0).getQuarter(),
					PIApprovalBean.getpIList().get(0).getActualAmount(),PIApprovalBean.getpIList().get(0).getInvoiceNo(),
					PIApprovalBean.getpIList().get(0).getDueDate(),"",	PIApprovalBean.getpIList().get(0).getInstalment(),userDetails.getUserId()});
			 }
		} 
		
		piApprovalResultBean.setSuccess(true);
	}catch(Exception e){
		e.printStackTrace();
	}
	
	return piApprovalResultBean;
}

@Override
public PIApprovalResultBean updateDetail(PIApprovalDtlBean pIApprovalBean) {
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
	
	try{
			jdbcTemplate.update(PIApprovalQueryUtil.Update_PREMIUM_DETAIL,new Object[]{pIApprovalBean.getInvoiceNo(),
					pIApprovalBean.getDueDate(),pIApprovalBean.getActualAmount(),pIApprovalBean.getRemarks(),userDetails.getUserId(),
					pIApprovalBean.getId()});
		
		piApprovalResultBean.setSuccess(true);
	}catch(Exception e){
		e.printStackTrace();
	}
	
	return piApprovalResultBean;
}
//
//@Override
//public PIApprovalResultBean AprrovePi(PIApproveBeanDto pIApprovalBean) {
//	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
//	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//	System.out.println(pIApprovalBean.getpIApprovalList().get(0).getVesselName());
//	String userId = userDetails.getUserId();
//	SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
//	String strDate = sm.format(new Date());
//	try{
//		 for (PIApprovalBean piApprovalBean : pIApprovalBean.getpIApprovalList() ) {
//			 if(piApprovalBean.getVesselName().equalsIgnoreCase(pIApprovalBean.getpIList().get(0).getVesselName())){
//				 
//				 String agentAcctCode = "";
//					String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
//					System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
//					String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
//					String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);		
//					
//					jdbcTemplate.update(PIApprovalQueryUtil.Update_Pin_no,sInvoice, pIApprovalBean.getpIList().get(0).getId());
//					
//					if(piApprovalBean.getClubCode().equalsIgnoreCase("SSM")){
//						agentAcctCode="VTHE0003" ;
//					}else if (piApprovalBean.getClubCode().equalsIgnoreCase("LC")){
//						agentAcctCode ="VTHE0002" ;
//					}else if (piApprovalBean.getClubCode().startsWith("TT")){
//					agentAcctCode ="VTTC0001";
//			 }
//					
//						int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_HDR,
//								new Object[] {sInvoice,agentAcctCode,pIApprovalBean.getpIList().get(0).getDueDate(),"USD",1,pIApprovalBean.getpIList().get(0).getVesselName() + " - P&i invoices",
//								pIApprovalBean.getpIList().get(0).getActualAmount(),pIApprovalBean.getpIList().get(0).getActualAmount(),"","C0002",
//												AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId});
//						
//						jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
//								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG,sInvoice,"USD",1,0,pIApprovalBean.getpIList().get(0).getActualAmount(),
//								0, pIApprovalBean.getpIList().get(0).getActualAmount(),"INSERT",CommonUtil.stringToSqlDate(strDate,CommonUtil.DISPLAY_DATE_FORMAT1),0,
//								"C0002",agentAcctCode,pIApprovalBean.getpIList().get(0).getActualAmount() + " - p&I invoices",null,
//								CommonUtil.stringToSqlDate(null,CommonUtil.DISPLAY_DATE_FORMAT1),sRefNo});
//					
//						int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.INSERT_PURCHASE_INVOICE_DTL,
//								new Object[] {sInvoice,"10060010",pIApprovalBean.getpIList().get(0).getVesselName()+ " - P&I invoices" ,"USD",1,
//								pIApprovalBean.getpIList().get(0).getActualAmount(),pIApprovalBean.getpIList().get(0).getActualAmount(),
//								"1006",1,null,"C0002",sRefNo});
//					 
//					System.out.println(sInvoice);
//					 
//				 
//			 }
//		 }
//	piApprovalResultBean.setSuccess(true);
//}catch(Exception e){
//	e.printStackTrace();
//}
//return piApprovalResultBean;
//}

@Override
public PIApprovalResultBean AprrovePi(PIApproveBeanDto pIApprovalBean) {
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	System.out.println(pIApprovalBean.getpIApprovalList().get(0).getVesselName());
	String userId = userDetails.getUserId();
	SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
	String strDate = sm.format(new Date());
	try{
		 for (PIApprovalBean piApprovalBean : pIApprovalBean.getpIApprovalList() ) {
			 if(piApprovalBean.getVesselName().equalsIgnoreCase(pIApprovalBean.getpIList().get(0).getVesselName())){
				 
				 String agentAcctCode = "";
					String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
					System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
//					String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate, location);
//					String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0002", sInvoice);		
					String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
					String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);
					
					jdbcTemplate.update(PIApprovalQueryUtil.Update_Pin_no,sInvoice, pIApprovalBean.getpIList().get(0).getId());
					
					if(piApprovalBean.getClubCode().equalsIgnoreCase("SSM")){
						agentAcctCode="VTHE0003" ;
					}else if (piApprovalBean.getClubCode().equalsIgnoreCase("LC")){
						agentAcctCode ="VTHE0002" ;
					}else if (piApprovalBean.getClubCode().startsWith("TT")){
					agentAcctCode ="VTTC0001";
			 }
					
						int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft_1,
								new Object[] {sInvoice,agentAcctCode,pIApprovalBean.getpIList().get(0).getDueDate(),"USD",1,pIApprovalBean.getpIList().get(0).getVesselName() + " - P&i invoices",
								pIApprovalBean.getpIList().get(0).getActualAmount(),pIApprovalBean.getpIList().get(0).getActualAmount(),"",userDetails.getCompanyCode(),
												AccountsConstants.TRADE_CREDITORS_AH,AccountsConstants.TRADE_CREDITORS_SG,sRefNo,userId,"D"});
						
					
						int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
								new Object[] {sInvoice,"10060010",pIApprovalBean.getpIList().get(0).getVesselName()+ " - P&I invoices" ,"USD",1,
								pIApprovalBean.getpIList().get(0).getActualAmount(),pIApprovalBean.getpIList().get(0).getActualAmount(),
								"1006",1,null,userDetails.getCompanyCode(),sRefNo});
					 
					System.out.println(sInvoice);
					 
				 
			 }
		 }
	piApprovalResultBean.setSuccess(true);
}catch(Exception e){
	e.printStackTrace();
}
return piApprovalResultBean;
}

 

private String[] getMailIdSeparate(String emailids1) {
	String[] toIds = emailids1.split(",");
	return toIds;
}

@Override
public PIApprovalResultBean sendMail(PIApproveBeanDto pIApprovalBean) {
	UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	PIApprovalResultBean piApprovalResultBean =new PIApprovalResultBean();
	try {
		 
		
		BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

		objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
				new BeanPropertyRowMapper<BunkerRateEmployeeBean>(BunkerRateEmployeeBean.class));

		Email email = new Email();
		String fromEmailId = objEmployeeBean.getEmployeeEmailId();
 		String toMailIds ="appsupport@marsaocean.com";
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

		sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(pIApprovalBean.getpIList().get(0).getVesselName())
				+ " P&I Insuarance  " + "</b> </div><br>");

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
		sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + pIApprovalBean.getpIList().get(0).getVesselName() + "</td>";
		sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
				+ CommonUtil.returnEmptyForNull(pIApprovalBean.getpIList().get(0).getPurchaseInvNO()) + "</td>";
		sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + pIApprovalBean.getpIList().get(0).getDueDate()	+ "</td>";
		sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + pIApprovalBean.getpIList().get(0).getQuarter() + "</td>";
		sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + pIApprovalBean.getpIList().get(0).getActualAmount()  + "</td>";
		sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + pIApprovalBean.getpIList().get(0).getInvoiceNo()   + "</td>";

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
		email.setSubject(CommonUtil.returnEmptyForNull(pIApprovalBean.getpIList().get(0).getVesselName()) + " - P&I insurance "+pIApprovalBean.getpIList().get(0).getQuarter());

		try {
			MailUtility.sendMail(email, path);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		piApprovalResultBean.setSuccess(true);
	} catch (DataAccessException e) {
		e.printStackTrace();
	}
	return piApprovalResultBean;
}

@Override
public String insertUploadData(List<PIApprovalDtlBean> listbean){
	String alrtMsg ="";
	Integer value=0;
	
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	String HmIVBroker = "" ,club_code="";
	
	for(PIApprovalDtlBean dtlbean:listbean){
		String fDate = "", tDate = "", HMAmt = "", InsType = "" ,insurance_master_id="";
		
		List<Map<String,Object>> getRow = jdbcTemplate.queryForList(" select club_code, to_char( hm.FROM_DATE,'DD/MM/YYYY') as fdate,to_char( hm.TO_DATE,'DD/MM/YYYY') as tdate, TOTAL_FDND_PNI_PREMIUM::text as hmamt, insurance_type_id::text as instypeid,hm.insurance_master_id::text as insurance_master_id,hm.broker_code::text HmIVBroker FROM INSURANCE_TYPE_PI hm join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v on v.vessel_code=im.vessel_code WHERE im.for_year = ? and upper(v.vessel_name) = upper(?) ", new Object[] { dtlbean.getYear(),dtlbean.getVesselName()});
			for(Map<String,Object> getData : getRow){
				fDate = ((String) getData.get("fdate"));
				tDate = ((String) getData.get("tdate"));
				HMAmt = ((String) getData.get("hmamt"));
				InsType = ((String) getData.get("instypeid"));
				insurance_master_id =  ((String) getData.get("insurance_master_id"));
				HmIVBroker  =  ((String) getData.get("HmIVBroker"));
				club_code  =  ((String) getData.get("club_code"));
			}
			
			String invoice= String.valueOf( dtlbean.getInvoiceNo()).split("\\.")[0];
			value=jdbcTemplate.update(PIApprovalQueryUtil.INSERT_PREMIUM_DETAIL,new Object[]{InsType,
					 dtlbean.getYear(),fDate,tDate,dtlbean.getClubCode(),
					 dtlbean.getVesselCode(),HMAmt,null,dtlbean.getActualAmount(),
					 dtlbean.getRemarks(),dtlbean.getQuarter(),
					 dtlbean.getActualAmount(),invoice,
					dtlbean.getDueDate(),null,	dtlbean.getInstalment(),userDetails.getUserId(),dtlbean.getType().toUpperCase()});
			
			if (value != 0) {
				alrtMsg = listbean.size() + " Rows uploaded successfully!";
			} else {
				alrtMsg = "File Upload Failed!";
			}

		 
	}
	
	return alrtMsg;
}


@Override
public Integer getVesselCount(String vesselNamed) {

	String check="";
	Integer count = 0;
	
	try{
		
		check = jdbcTemplate.queryForObject(PIApprovalQueryUtil.GET_VESSEL_COUNT, new Object[] {vesselNamed}, String.class);
		count = Integer.parseInt(check);
		
	}catch (Exception e){
		
		e.printStackTrace();
	}
	
	return count;
}

@Override
public Integer getInsuranceCount(String vesselNamed,String year) {

	String check="";
	Integer count = 0;
	
	try{
		
		List<Map<String,Object>> getRow = jdbcTemplate.queryForList(" select club_code, to_char( hm.FROM_DATE,'DD/MM/YYYY') as fdate,to_char( hm.TO_DATE,'DD/MM/YYYY') as tdate, TOTAL_FDND_PNI_PREMIUM::text as hmamt, insurance_type_id::text as instypeid,hm.insurance_master_id::text as insurance_master_id,hm.broker_code::text HmIVBroker FROM INSURANCE_TYPE_PI hm join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v on v.vessel_code=im.vessel_code WHERE im.for_year = ? and upper(v.vessel_name) = upper(?) ", new Object[] { year,vesselNamed});
		
		if(getRow.size() > 0){
			
			count = getRow.size();
		}
	}catch (Exception e){
		
		e.printStackTrace();
	}
	
	return count;
}

 
}
