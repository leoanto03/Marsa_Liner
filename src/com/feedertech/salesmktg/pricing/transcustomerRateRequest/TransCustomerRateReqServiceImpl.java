package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqDAO;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelDAO;
import com.feedertech.salesmktg.transquotnew.TransQuotSelResultBean;
import com.google.gson.Gson;

@Service
public class TransCustomerRateReqServiceImpl implements TransCustomerRateReqService {

	@Autowired
	TransCustomerRateReqDAO objTransCustomerRateReqDAO;

	@Autowired
	CustomerRateReqDAO objCustomerRateReqDAO;
	
	@Autowired
	TransQuotSelDAO objTransQuotSelDAO;


	
	@Override
	public List<QuotationBean> getTransCRRList(int limit, int offset) {
	 return objTransCustomerRateReqDAO.getTransCRRList(limit, offset);
	}

	@Override
	public List<TransQuotSelBean> save(TransQuotSelBean lTransQuotBean,int flag) throws Exception {		 
		return objTransCustomerRateReqDAO.save(lTransQuotBean,flag);
	}

	private String formatDecimal(Object value) {
	    if (value == null) {
	        return "";
	    }
	    try {
	        double d = Double.parseDouble(value.toString());
	        return String.format("%.2f", d); // always 2 decimals
	    } catch (Exception e) {
	        return value.toString();
	    }
	}
	@Override
	public boolean sendMail(String quotationNo, HttpServletRequest request) {
		boolean result = false;
		try {
			String subject="";
			String issueDate="";
			int size=0;
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
					+ "/app/transCustrateReq/mailview?customerRate=" + quotationNo;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String toAdd =  "";
			Email email = new Email();
			System.out.println("quotationNo"+quotationNo);
			List<TransQuotSelBean> list = objTransCustomerRateReqDAO.getSummary(quotationNo);

			
			String mlocode = "";
			if (list.size() > 0) {
				for (TransQuotSelBean bean : list) {
					bean.setCustEmailId(userDetails.getEmail());
					toAdd=bean.getCustEmailId();
					String[] toEmailId = toAdd.split(",");
					for(int e=0;e<toEmailId.length;e++){
					mlocode = bean.getMlo();
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");
					sb.append("<div>Dear Customer,</div><br><br>");

					sb.append("<div> Please check  Customer rate request. " + "</a></div><br><br>");
					sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
					sb.append("<tr style='background: rgb(211, 190, 214)'>");

					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Quotation Number</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Issue Date</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Customer</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Payer</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Remarks</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Quotation Type</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Vessel</th>");
					sb.append("<th style=\"border: 1px solid black; text-transform: uppercase;\">Voyage</th>");
					sb.append("<th style=\"border: 1px solid black;\"></th>");
					sb.append("</tr>");
					sb.append("<tr >");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + quotationNo + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getDataOfIssue()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getMloCode()) + "<br>" + checkData(bean.getMloAddress())
							+ "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getPayerCode()) + "<br>" + checkData(bean.getPayerAddress())
							+ "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getRemarks()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getQuotationType()).toUpperCase() + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getVessel()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getVoyage()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\"> </td>");
					sb.append("</tr>");

					for (int i = 0; i < bean.getCharges().size(); i++) {

						TransQuotSelBean chargedetails = (TransQuotSelBean) bean.getCharges().get(i);
						for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
							if(c>0){
								sb.append("<tr>");
								sb.append("<td colspan=9 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
								sb.append("</tr>");
							}
							sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=2>SHIPMENT</th>");
							sb.append("<th style=\"border: 1px solid black;\" >POL</th>");
							sb.append("<th style=\"border: 1px solid black;\" colspan=2>POT</th>");
							sb.append("<th style=\"border: 1px solid black;\">FPOD</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
							if(checkData(toEmailId[e]).toLowerCase().contains("simatech")){
							sb.append("<th style=\"border: 1px solid black;\">ACTION</th>");
							}else{
								sb.append("<th style=\"border: 1px solid black;\"></th>");
							}
							sb.append("</tr>");
							
							TransQuotSelBean details = (TransQuotSelBean) chargedetails.getChargesDetails().get(c);
							size=chargedetails.getChargesDetails().size();
							subject = " Issue Date :"+checkData(bean.getDataOfIssue())+" POL :" +checkData(details.getPol()) +  " POD :"+checkData(details.getPod());
									
							issueDate = " Issue Date :"+checkData(bean.getDataOfIssue());
							String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=A&portpairid="+details.getQpp_id();
							String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=R&portpairid="+details.getQpp_id();


							
							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(details.getTermsofshipment()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPol()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>");

							for (int pot = 1; pot <= details.getPotList().size(); pot++) {
								HashMap map = (HashMap) details.getPotList().get(pot - 1);
								sb.append("<b> POT" + pot + " - </b>" + checkData(String.valueOf(map.get("pot"))));
							}

							sb.append("</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPod()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getValidFrom()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getValidTill()) + "</td>");
							if(checkData(toEmailId[e]).toLowerCase().contains("simatech")){
							
							if(checkData(details.getReqStatus()).equals("WAITING") ){
								sb.append("<td style=\"border: 1px solid black;\">");
								sb.append("<a href="
										+ url1
										+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
										+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
								sb.append("<a href="
										+ url2
										+ "><button style=\"background-color: #AF4C6C;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
										+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
								sb.append("</td>");
							}else{
								sb.append("<td style=\"border: 1px solid black;\">");
								sb.append(details.getReqStatus());
								sb.append("</td>");
							}
							
							}else{
								sb.append("<td style=\"border: 1px solid black;\">");
								 
								sb.append("</td>");
							}
							sb.append("</tr>");

							System.out.println(details.getHandson());

							for (int h = 0; h < details.getHandson().size(); h++) {
								if (h == 0) {
									sb.append("<tr  style='background: rgb(230, 206, 221)'>");

									sb.append("<th style=\"border: 1px solid black; text-align: center;\" colspan=2>TYPE OF CHARGES	(" + details.getHeading().get(h)
											+ ")</th>");
									sb.append("<th style=\"border: 1px solid black;\">M20</th>");
									sb.append("<th style=\"border: 1px solid black;\">M40</th>");
									sb.append("<th style=\"border: 1px solid black;\">M45</th>");
									sb.append("<th style=\"border: 1px solid black; width:120px;\">D20</th>");
									sb.append("<th style=\"border: 1px solid black; width:120px;\">D40</th>");
									sb.append("<th style=\"border: 1px solid black; width:120px;\">D45</th>");
									sb.append("<th style=\"border: 1px solid black;\"></th>");
									sb.append("</tr>");
								

								List handson = (ArrayList) details.getHandson().get(h);
								for (int k = 0; k < handson.size(); k++) {
									HashMap map = (HashMap) handson.get(k);
									sb.append("<tr>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\" colspan=2 >" + map.get("Type") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M20")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M40")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M45")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D20")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D40")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D45")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\"></td>");
									sb.append("</tr>");
								}
								}  

							}
						}

					}
					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
							+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=A&portpairid=0";
					String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
							+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=R&portpairid=0";
					sb.append("</table><br><br><br><br>");
					sb.append("<div ><center>");
					if(checkData(toEmailId[e]).toLowerCase().contains("simatech")){
					sb.append("<a href="
							+ url1
							+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
					sb.append("<a href="
							+ url2
							+ "><button style=\"background-color: #4CAF81;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
					}
					sb.append("</center></div>");

					sb.append("</body></html>");
					
					String companyCode=userDetails.getCompanyCode();
					
					if(companyCode.equals("C0001")){
					//	toAdd=toAdd+",appsupport@marsaocean.com";
					}else{
 					}
					
					
					email.setBodyHtml(sb.toString());
					
					
 
					String from = "support@paragondynamics.in";
					email.setFromEmailAddress(from);
					String [] se=new String[1];
					se[0]=toEmailId[e];
					email.setToEmailAddress(se);
				//	email.setBccEmailAddress(bccEmailId);
					if(companyCode.equals("C0001")){
						email.setSubject("T/S Customer Rate Request ."+issueDate);
						if(size==1){
							email.setSubject("T/S Customer Rate Request  ." +issueDate);
						}
					}else{
						email.setSubject("Rate RequestBy :"+userDetails.getUsername()+".");
						if(size==1){
							email.setSubject("Rate Request By :"+userDetails.getUsername()+"." +subject);
						}
					}
				
					
					
					objCustomerRateReqDAO.insertMailLog(email.getSubject(),email.getFromEmailAddress(),toAdd); 
					 
					if (!"".equals(from) && !"".equals(toAdd)) {
						MailUtility.sendMail(email, "");
					}
					result = true;
				}
				}
			}

		
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	@Override
	public boolean customerResponse(TransQuotSelBean lTransQuotSelBean, HttpServletRequest request) {

		boolean result = false;
		int index = 0;
		int accept=0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			TransQuotSelBean approvedbean =new TransQuotSelBean();
			
			approvedbean=	lTransQuotSelBean;
			approvedbean.setOldQuotation(lTransQuotSelBean.getQuotationNo());
			approvedbean.setPayername(lTransQuotSelBean.getPayerName());
			ArrayList charges=new ArrayList();
			
			Email email = new Email();
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
					+ "/app/customerRateRequest/mailview?customerRate=" + lTransQuotSelBean.getQuotationNo();

			String custResponse = lTransQuotSelBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";

			String mlocode = "";
			String customeremails="";
			
			List<TransQuotSelBean> list = objTransCustomerRateReqDAO.getSummary(lTransQuotSelBean.getQuotationNo());
			
			StringBuffer sb = new StringBuffer();
			if(list.size()>0){
			for (TransQuotSelBean bean : list) {
				bean.setCustEmailId(userDetails.getEmail());
				customeremails=bean.getCustEmailId();
				mlocode = bean.getMlo();
				  sb = new StringBuffer();
				sb.append("<html><body>");
				sb.append("<div>Dear All,</div><br><br>");

				sb.append("<div style=\"width:100%\">The following rate request " + custResponse + " by " + userDetails.getUsername() +". </b></div><br><br>");

				sb.append("<div> Note : Please check Below Customer Rate Request Details .  	</a></div><br><br>");

				sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
				sb.append("<tr style='background: rgb(211, 190, 214)'>");

				sb.append("<th style=\"border: 1px solid black;\">Quotation No</th>");
				sb.append("<th style=\"border: 1px solid black;\" colspan=2>Customer</th>");
				sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
				sb.append("<th style=\"border: 1px solid black;\">Currency</th>");
				sb.append("<th style=\"border: 1px solid black;\">Quotation Type</th>");
				sb.append("<th style=\"border: 1px solid black;\">Vessel</th>");
				sb.append("<th style=\"border: 1px solid black;\">Voyage</th>");
				sb.append("<th style=\"border: 1px solid black;\"></th>");
				sb.append("</tr>");
				sb.append("<tr >");
				sb.append("<td style=\"border: 1px solid black; text-align: center\">" + lTransQuotSelBean.getQuotationNo() + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\" colspan=2>" + checkData(bean.getMloCode()) + "<br>" + checkData(bean.getMloAddress())
						+ "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(bean.getDataOfIssue()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(bean.getCurrencyCode()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(bean.getQuotationType()).toUpperCase() + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(bean.getVessel()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(bean.getVoyage()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center\"> </td>");
				sb.append("</tr>");

				for (int i = 0; i < bean.getCharges().size(); i++) {

					TransQuotSelBean chargedetails = (TransQuotSelBean) bean.getCharges().get(i);
					for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
						if(c>0){
							sb.append("<tr>");
							sb.append("<td colspan=9 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
							sb.append("</tr>");
						}
						TransQuotSelBean details = (TransQuotSelBean) chargedetails.getChargesDetails().get(c);
					
						if(checkData(details.getReqStatus()).equalsIgnoreCase(custResponse)){
							
							accept++;
						 
						sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");

						sb.append("<th style=\"border: 1px solid black;\" colspan=2>SHIPMENT</th>");
						sb.append("<th style=\"border: 1px solid black;\" >POL</th>");
						sb.append("<th style=\"border: 1px solid black;\" colspan=2>POT</th>");
						sb.append("<th style=\"border: 1px solid black;\">FPOD</th>");
						sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
						sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");					 
						sb.append("</tr>");
						
						
						 		
						
						 

						
						sb.append("<tr>");
						sb.append("<td style=\"border: 1px solid black; text-align: center\" colspan=2>" + checkData(details.getTermsofshipment()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(details.getPol()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center\" colspan=2>");
						for (int pot = 1; pot <= details.getPotList().size(); pot++) {
							HashMap map = (HashMap) details.getPotList().get(pot - 1);
							sb.append("<b> POT" + pot + " - </b>" + checkData(String.valueOf(map.get("pot"))));
						}

						sb.append("</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(details.getPod()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(details.getValidFrom()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center\">" + checkData(details.getValidTill()) + "</td>");
					 
						sb.append("</tr>");

						System.out.println(details.getHandson());

						for (int h = 0; h < details.getHandson().size(); h++) {
							if (h == 0) {
								sb.append("<tr  style='background: rgb(230, 206, 221)'>");

								sb.append("<th style=\"border: 1px solid black;\" colspan=2>TYPE OF CHARGES	(" + details.getHeading().get(h)
										+ ")</th>");
								sb.append("<th style=\"border: 1px solid black;\">M20</th>");
								sb.append("<th style=\"border: 1px solid black;\">M40</th>");
								sb.append("<th style=\"border: 1px solid black;\">M45</th>");
								sb.append("<th style=\"border: 1px solid black;\">D20</th>");
								sb.append("<th style=\"border: 1px solid black;\">D40</th>");
								sb.append("<th style=\"border: 1px solid black;\">D45</th>");
								sb.append("<th style=\"border: 1px solid black;\"></th>");
								sb.append("</tr>");
							} else {
								sb.append("<tr  style='background: rgb(220, 209, 216)'>");

								sb.append("<th style=\"border: 1px solid black;\" colspan=2>TYPE OF CHARGES	(" + details.getHeading().get(h)
										+ ")</th>");
								sb.append("<th style=\"border: 1px solid black;\">M20</th>");
								sb.append("<th style=\"border: 1px solid black;\">M40</th>");
								sb.append("<th style=\"border: 1px solid black;\">M45</th>");
								sb.append("<th style=\"border: 1px solid black;\">D20</th>");
								sb.append("<th style=\"border: 1px solid black;\">D40</th>");
								sb.append("<th style=\"border: 1px solid black;\">D45</th>");
								sb.append("<th style=\"border: 1px solid black;\"></th>");
								sb.append("</tr>");
							}

							List handson = (ArrayList) details.getHandson().get(h);
							for (int k = 0; k < handson.size(); k++) {
								HashMap map = (HashMap) handson.get(k);
								sb.append("<tr>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" colspan=2 >" + map.get("Type") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\">" + map.get("M20") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\">" + map.get("M40") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\">" + map.get("M45") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\">" + map.get("D20") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\">" + map.get("D40") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\">" + map.get("D45") + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center\" align=\"right\"></td>");
								sb.append("</tr>");
							}

						}

					}
					}

				}
				
				sb.append("</table>");

				sb.append("</body></html>");
			}
		}
			
		
		
			String emails= "";
			//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			if(!companyCode.equals("C0003")){
			//	emails="appsupport@marsaocean.com";
			}else{
 			}
			
		
			
			
			if(!emails.isEmpty() && !customeremails.isEmpty()){
				emails=emails+","+customeremails;
			}else{
				emails=customeremails;
			}
			 
		
			if(emails.contains(",")){
				String[] toEmailId = emails.split(",");
				email.setToEmailAddress(toEmailId);
			}else{
				String[] toEmailId = new String[1];
				toEmailId[0]=emails;				
				email.setToEmailAddress(toEmailId);
			}
			
			Set<String> emailSet = new HashSet<>();

			String[] existingEmails = email.getToEmailAddress();
			if (existingEmails != null) {
			    emailSet.addAll(Arrays.asList(existingEmails));
			}

			emailSet.add("rashmi@marsaocean.com");
			emailSet.add("rensha@marsaocean.com");
			emailSet.add("makhdoom@marsaocean.com");
			emailSet.add("linton@marsaocean.com");
			emailSet.add("reshmi@marsaocean.com");
			emailSet.add("serina@marsaexpress.com");

			email.setToEmailAddress(emailSet.toArray(new String[0]));
			
 			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
		 
		//	email.setBccEmailAddress(bccEmailId);
			email.setSubject("Rate Filing Status.");
		  
			 if(accept>0){
					if (!"".equals(from) && !"".equals(customeremails)) {
					
						int j=0;
						if(lTransQuotSelBean.getReqStatus().equals("A")){
							HashMap chargesDetails=new HashMap();
							 list = objTransCustomerRateReqDAO.edit(lTransQuotSelBean.getQuotationNo());
							 for (TransQuotSelBean bean : list) {
							 for (int i = 0; i < bean.getCharges().size(); i++) {

									TransQuotSelBean chargedetails = (TransQuotSelBean) bean.getCharges().get(i);
									for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
										TransQuotSelBean details = (TransQuotSelBean) chargedetails.getChargesDetails().get(c);
									
										if(checkData(details.getReqStatus()).equalsIgnoreCase("ACCEPTED") && checkData(details.getCreated_quot_no()).isEmpty() ){
											String json = new Gson().toJson(details);
											ObjectMapper m = new ObjectMapper();
											Map<String,Object> props = m.convertValue(details, Map.class);
											chargesDetails.put(j,json);
											charges.add(props);
										j++;
										}
									}
							 }
							 }
							 if(charges.size()>0){

								 
								 approvedbean.setChargesDetails(charges);
								 List<TransQuotSelBean> quot=	 objTransCustomerRateReqDAO.saveQuotationHeader(approvedbean);
									 lTransQuotSelBean.setNewQuot(quot.get(0).getNewQuot());
									//QuotationBean qbean=new QuotationBean();
									//qbean.setQuotationNo(resultlist.get(0).getQuotationNo());
									//qbean.setOldQuotationNo(resultlist.get(0).getOldQuotation());
									//objCustomerRateReqDAO.updateCustomerQy(qbean);
									result=true;
							 }
							
						}
						MailUtility.sendMail(email, "");
					}
			 }
		
			
			objCustomerRateReqDAO.insertMailLog(email.getSubject(),email.getFromEmailAddress(),emails);
		} catch (Exception e) {
			e.printStackTrace();
		}
		 return result;
	}
	public String checkData(String value) {
		value = value == null || value.isEmpty() || value == "null" ? "" : value;
		return value;
	}

	@Override
	public List<TransQuotSelBean> getSummary(String quotation) {		 
		return objTransCustomerRateReqDAO.getSummary(quotation);
	}

	@Override
	public List<TransQuotSelBean> updateCustomerResponse(TransQuotSelBean lTransQuotSelBean) {		 
		return objTransCustomerRateReqDAO.updateCustomerResponse(lTransQuotSelBean);
	}

	@Override
	public List<TransQuotSelBean> updateCustomereachportpairResponse(TransQuotSelBean lTransQuotSelBean) {
		return objTransCustomerRateReqDAO.updateCustomereachportpairResponse(lTransQuotSelBean);
	}

	@Override
	public List<TransQuotSelBean> update(TransQuotSelBean lTransQuotBean,int savetype) throws Exception {
		return objTransCustomerRateReqDAO.update(lTransQuotBean,savetype);
	}

	@Override
	public List<TransQuotSelBean> edit(String quotation) {
		List<TransQuotSelBean> bean = null;
		if(quotation.indexOf("RR") != -1) {
			bean = objTransCustomerRateReqDAO.edit(quotation);
		} else {
			bean = objTransCustomerRateReqDAO.getTransQuotData(quotation);
		}
		
		return bean;
	}

	@Override
	public List<QuotationBean> search(QuotationBean quotationBean) {
		return objTransCustomerRateReqDAO.search(quotationBean);
	}
	
	@Override
	public void deleteQuotation(String quotation) {
		 objTransCustomerRateReqDAO.deleteQuotation(quotation);
	}

	@Override
	public List<HashMap<String, Object>> getTSTHCCOST() {
		return objTransCustomerRateReqDAO.getTSTHCCOST();
	}

	@Override
	public List<CommonUtilityBean> getSinPort() {
		 return objTransCustomerRateReqDAO.getSinPort();
	}

	@Override
	public List<QuotationBean> getQuotation(String quotation) {
		return objTransCustomerRateReqDAO.getQuotation(quotation);
	}
	@Override
	public boolean sendBulkMail(String quotationNo,String emailIds, HttpServletRequest request) {
		boolean result = false;
		try {
			String subject="";
			String issueDate="";
			int size=0;
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
					+ "/app/transCustrateReq/mailview?customerRate=" + quotationNo;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String toAdd =  "";
			Email email = new Email();
			System.out.println("quotationNo"+quotationNo);
			List<TransQuotSelBean> list = objTransCustomerRateReqDAO.getSummary(quotationNo);

			

			
			String mlocode = "";
			if (list.size() > 0) {
				for (TransQuotSelBean bean : list) {
					toAdd=emailIds;
					String[] toEmailId = toAdd.split(",");
					for(int e=0;e<toEmailId.length;e++){
						StringBuffer sb = new StringBuffer();
						sb.append("<html><body>");
						sb.append("<div>Dear Customer,</div><br><br>");

						sb.append("<div> Please check  Customer rate request. " + "</a></div><br><br>");
						sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
						sb.append("<tr style='background: rgb(211, 190, 214)'>");

						sb.append("<th style=\"border: 1px solid black;\">Quotation No</th>");
						sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
						sb.append("<th style=\"border: 1px solid black;\">Customer</th>");
						sb.append("<th style=\"border: 1px solid black;\">Payer</th>");
						sb.append("<th style=\"border: 1px solid black;\">Remarks</th>");
						sb.append("<th style=\"border: 1px solid black;\">Quotation Type</th>");
						sb.append("<th style=\"border: 1px solid black;\">Vessel</th>");
						sb.append("<th style=\"border: 1px solid black;\">Voyage</th>");
						sb.append("<th style=\"border: 1px solid black;\"></th>");
						sb.append("</tr>");
						
					mlocode = bean.getMlo();
					sb.append("<tr >");
					sb.append("<td style=\"border: 1px solid black;\">" + quotationNo + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getDataOfIssue()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getMloCode()) + "<br>" + checkData(bean.getMloAddress())
							+ "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getPayerCode()) + "<br>" + checkData(bean.getPayerAddress())
							+ "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getRemarks()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getQuotationType()).toUpperCase() + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVessel()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVoyage()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\"> </td>");
					sb.append("</tr>");

					for (int i = 0; i < bean.getCharges().size(); i++) {

						TransQuotSelBean chargedetails = (TransQuotSelBean) bean.getCharges().get(i);
						for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
							if(c>0){
								sb.append("<tr>");
								sb.append("<td colspan=9 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
								sb.append("</tr>");
							}
							sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=2>SHIPMENT</th>");
							sb.append("<th style=\"border: 1px solid black;\" >POL</th>");
							sb.append("<th style=\"border: 1px solid black;\" colspan=2>POT</th>");
							sb.append("<th style=\"border: 1px solid black;\">FPOD</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
							if(checkData(toEmailId[e]).toLowerCase().contains("simatech")){
							sb.append("<th style=\"border: 1px solid black;\">ACTION</th>");
							}else{
								sb.append("<th style=\"border: 1px solid black;\"></th>");
							}
							sb.append("</tr>");
							
							TransQuotSelBean details = (TransQuotSelBean) chargedetails.getChargesDetails().get(c);
							size=chargedetails.getChargesDetails().size();
							subject = " Issue Date :"+checkData(bean.getDataOfIssue())+" POL :" +checkData(details.getPol()) +  " POD :"+checkData(details.getPod());
									
							issueDate = " Issue Date :"+checkData(bean.getDataOfIssue());
							String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=A&portpairid="+details.getQpp_id();
							String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=R&portpairid="+details.getQpp_id();


							
							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black;\" colspan=2>" + checkData(details.getTermsofshipment()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPol()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" colspan=2>");

							for (int pot = 1; pot <= details.getPotList().size(); pot++) {
								HashMap map = (HashMap) details.getPotList().get(pot - 1);
								sb.append("<b> POT" + pot + " - </b>" + checkData(String.valueOf(map.get("pot"))));
							}

							sb.append("</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPod()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidFrom()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidTill()) + "</td>");
							if(checkData(toEmailId[e]).toLowerCase().contains("simatech")){
							
							if(checkData(details.getReqStatus()).equals("WAITING") ){
								sb.append("<td style=\"border: 1px solid black;\">");
								sb.append("<a href="
										+ url1
										+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
										+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
								sb.append("<a href="
										+ url2
										+ "><button style=\"background-color: #AF4C6C;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
										+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
								sb.append("</td>");
							}else{
								sb.append("<td style=\"border: 1px solid black;\">");
								sb.append(details.getReqStatus());
								sb.append("</td>");
							}
							
							}else{
								sb.append("<td style=\"border: 1px solid black;\">");
								 
								sb.append("</td>");
							}
							sb.append("</tr>");

							System.out.println(details.getHandson());

							for (int h = 0; h < details.getHandson().size(); h++) {
								if (h == 0) {
									sb.append("<tr  style='background: rgb(230, 206, 221)'>");

									sb.append("<th style=\"border: 1px solid black;\" colspan=2>TYPE OF CHARGES	(" + details.getHeading().get(h)
											+ ")</th>");
									sb.append("<th style=\"border: 1px solid black;\">M20</th>");
									sb.append("<th style=\"border: 1px solid black;\">M40</th>");
									sb.append("<th style=\"border: 1px solid black;\">M45</th>");
									sb.append("<th style=\"border: 1px solid black;\">D20</th>");
									sb.append("<th style=\"border: 1px solid black;\">D40</th>");
									sb.append("<th style=\"border: 1px solid black;\">D45</th>");
									sb.append("<th style=\"border: 1px solid black;\"></th>");
									sb.append("</tr>");
								

								List handson = (ArrayList) details.getHandson().get(h);
								for (int k = 0; k < handson.size(); k++) {
									HashMap map = (HashMap) handson.get(k);
									sb.append("<tr>");
									sb.append("<td style=\"border: 1px solid black;\" colspan=2 >" + map.get("Type") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M20") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M40") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M45") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D20") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D40") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D45") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"right\"></td>");
									sb.append("</tr>");
								}
								}  

							}
						}

					}
					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
							+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=A&portpairid=0";
					String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
							+ "/app/transCustrateReq/acceptorreject?customerRate=" + quotationNo + "&customerStatus=R&portpairid=0";
					sb.append("</table><br><br><br><br>");
					sb.append("<div ><center>");
					if(checkData(toEmailId[e]).toLowerCase().contains("simatech")){
					sb.append("<a href="
							+ url1
							+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
					sb.append("<a href="
							+ url2
							+ "><button style=\"background-color: #4CAF81;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
					}
					sb.append("</center></div>");

					sb.append("</body></html>");
					
					String companyCode=userDetails.getCompanyCode();
					
					if(companyCode.equals("C0001")){
					//	toAdd=toAdd+",appsupport@marsaocean.com";
					}else{
 					}
					
					
					email.setBodyHtml(sb.toString());
					
					
 
					String from = "support@paragondynamics.in";
					email.setFromEmailAddress(from);
					String [] se=new String[1];
					se[0]=toEmailId[e];
					email.setToEmailAddress(se);
				//	email.setBccEmailAddress(bccEmailId);
					if(companyCode.equals("C0001")){
						email.setSubject("T/S Customer Rate Request ."+issueDate);
						if(size==1){
							email.setSubject("T/S Customer Rate Request  ." +issueDate);
						}
					}else{
						email.setSubject("Rate RequestBy :"+userDetails.getUsername()+".");
						if(size==1){
							email.setSubject("Rate Request By :"+userDetails.getUsername()+"." +subject);
						}
					}
				
					
					
					objCustomerRateReqDAO.insertMailLog(email.getSubject(),email.getFromEmailAddress(),toAdd); 
					 
					if (!"".equals(from) && !"".equals(toAdd)) {
						MailUtility.sendMail(email, "");
					}
					result = true;
				}
				}
			}

		
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	
	@Override
	public TransQuotSelResultBean checkDuplicatQuot(TransQuotSelBean lTransQuotBean,int flag){
		TransQuotSelResultBean bean=new TransQuotSelResultBean();
		String alert="";
		try{
			ArrayList chargesDetails = lTransQuotBean.getChargesDetails();
			String quotationNo=lTransQuotBean.getQuotationNo();
			String payer = lTransQuotBean.getPayerName();
			
			if(flag==0){
				////non iso
				for (int j = 0; j < chargesDetails.size(); j++) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");		 
					ArrayList service = (ArrayList) objchargesDetails.get("service"); 	
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String location = userDetails.getCompanyCode();
						System.out.println(location);
						if(!location.equals("C0001")){
							alert= 	objTransQuotSelDAO.sinOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
						 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
						 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
						 					checkData((String) objchargesDetails.get("fpod")),payer
						 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
						 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
						 			checkData((String) objchargesDetails.get("subValidfroms")),checkData((String) objchargesDetails.get("subValidTos")),
						 			(String) objchargesDetails.get("pot1"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc());
						}
				}
			}else if(flag==1){
				////ISO
				for (int j = 0; j < chargesDetails.size(); j++) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					String pol = "";
					String fpod = ""; 
					if(objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList")){
						pol = ((HashMap) (((ArrayList)objchargesDetails.get("pol")).get(0))).get("id").toString();
					}
					if(objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList")){
						fpod = ((HashMap) (((ArrayList)objchargesDetails.get("fpod")).get(0))).get("id").toString();
					}
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");		 
					ArrayList service = (ArrayList) objchargesDetails.get("service"); 	
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String location = userDetails.getCompanyCode();
						System.out.println(location);
						if(!location.equals("C0001")){
							alert= 	objTransQuotSelDAO.sinOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
						 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
						 			checkData((String) objchargesDetails.get("termsofshipment")),checkData(pol),
						 					checkData(fpod),payer
						 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
						 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
						 			checkData((String) objchargesDetails.get("subValidfroms")),checkData((String) objchargesDetails.get("subValidTos")),
						 			(String) objchargesDetails.get("pot1"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc());
						}
				}
			}
			
			bean.setSuccess(true);
			if(alert!=null && !alert.isEmpty()){
				bean.setSuccess(false);
				bean.setMessage(alert);
			}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;
	
	}

	@Override
	public void updateRemarks(List<TransQuotSelBean>  list) {
		objTransCustomerRateReqDAO.updateRemarks(list);
		
	}

	@Override
	public String checkTranspayerinrateReq(String quotation) {
		// TODO Auto-generated method stub
		return objTransCustomerRateReqDAO.checkTranspayerinrateReq(quotation);
	}

	@Override
	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean) {
		return objTransCustomerRateReqDAO.selectQuoation(quotationBean);
	}
}
