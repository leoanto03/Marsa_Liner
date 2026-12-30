package com.feedertech.salesmktg.transquotnew;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Transactional
@Service
public class TransQuotSelServiceImpl implements TransQuotSelService {

	@Autowired
	TransQuotSelDAO transQuotDAO;

	@Override
 
	public List<TransQuotSelBean> gettransQuotList(int limit, int offset, String gettransQuotList) throws Exception {	 
		return transQuotDAO.getTransQuotList(limit, offset);
	}

	@Override
	public List getQuotation(String quotation) {

		return transQuotDAO.getQuotation(quotation);
	}

	@Override
	public List getPort() {
		return transQuotDAO.getPort();
	}

	@Override
	public List getServicePort(String service) {
		return transQuotDAO.getServicePort(service);
	}

	@Override
	public List<TransQuotSelBean> searchTransQuot(TransQuotSelBean transQuotBean) {
		return transQuotDAO.searchTransQuot(transQuotBean);

	}

	@Override
	public List getSurcharge() {
		return transQuotDAO.getSurcharge();
	}

	@Override
	public List getContainer() {
		return transQuotDAO.getContainer();
	}

	@Override
	public List getMloMaster() {
		return transQuotDAO.getMloMaster();
	}

	@Override
	public List getColumnType() {
		return transQuotDAO.getColumnType();
	}

	@Override
	public List<TransQuotSelBean> saveQuotationHeader(TransQuotSelBean lTransQuotBean,int saveType) throws Exception {
		return transQuotDAO.saveQuotationHeader(lTransQuotBean,saveType);

	}

	@Override
	public List<TransQuotSelBean> getQuotationSummary(String quotation) {
		return transQuotDAO.getQuotationSummary(quotation);
	}

	@Override
	public List<TransQuotSelBean> editQuotationSummary(String quotation) {
		return transQuotDAO.editQuotationSummary(quotation);
	}

	@Override
	public List getSurchargeNOTDefault() {
		return transQuotDAO.getSurchargeNOTDefault();
	}

	@Override
	public List getSurchargeDefault() {
		return transQuotDAO.getSurchargeDefault();
	}

	@Override
	public void deleteQuotation(String quotation,String qppid) {
		transQuotDAO.deleteQuotation(quotation,qppid);

	}

	@Override
	public List<TransQuotSelBean> updateQuotationHeader(TransQuotSelBean lTransQuotBean,int saveType) throws Exception {
		return transQuotDAO.updateQuotationHeader(lTransQuotBean, saveType);
	}

	@Override
	public List<TransQuotSelBean> getVessel() {
		return transQuotDAO.getVessel();
	}

	@Override
	public List<TransQuotSelBean> getVoyage() {
		return transQuotDAO.getVoyage();
	}

	@Override
	public List getDropDownValue() {
		return transQuotDAO.getDropDownValue();
	}

	@Override
	public List<TransQuotSelBean> getVesselVoyage(String vessel) {
		return transQuotDAO.getVesselVoyage(vessel);
	}

	@Override
	public List getPotPort() {
		return transQuotDAO.getPotPort();
	}

	@Override
	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean) {
		return transQuotDAO.selectQuoation(quotationBean);
	}

	@Override
	public boolean sendMail(String quotationNo) {
		boolean result = false;
		try {

			String Path = ConfigurationProps.quotationFilesPath;

			Email email = new Email();

			List<TransQuotSelBean> list = transQuotDAO.getQuotationSummary(quotationNo);

			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>" + "<table style='border-collapse: collapse;    width: 100%;' border=\"1\">");
			sb.append("<tr style='background: rgb(211, 190, 214)'>");

			sb.append("<th style=\"border: 1px solid black;\">Quotation No</th>");
			sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
			sb.append("<th style=\"border: 1px solid black;\">Customer</th>");
			sb.append("<th style=\"border: 1px solid black;\">Payer</th>");
			sb.append("<th style=\"border: 1px solid black;\">Remarks</th>");
			sb.append("<th style=\"border: 1px solid black;\">Quotation Type</th>");
			sb.append("<th style=\"border: 1px solid black;\">Vessel</th>");
			sb.append("<th style=\"border: 1px solid black;\">Voyage</th>");
			sb.append("</tr>");
			String mlocode = "";
			if (list.size() > 0) {
				for (TransQuotSelBean bean : list) {
					mlocode = bean.getMlo();
					sb.append("<tr >");
					sb.append("<td style=\"border: 1px solid black;\">" + quotationNo + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getDataOfIssue()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getMloCode()) + "<br>" + checkData(bean.getMloAddress())
							+ "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getPayerCode()) + "<br>" + checkData(bean.getPayerAddress())
							+ "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getRemarks()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVessel()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVoyage()) + "</td>");
					sb.append("</tr>");

					for (int i = 0; i < bean.getCharges().size(); i++) {

						TransQuotSelBean chargedetails = (TransQuotSelBean) bean.getCharges().get(i);
						for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
							sb.append("<tr style='background: rgb(184, 200, 214)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=2>SHIPMENT</th>");
							sb.append("<th style=\"border: 1px solid black;\" >POL</th>");
							sb.append("<th style=\"border: 1px solid black;\" colspan=2>POT</th>");
							sb.append("<th style=\"border: 1px solid black;\">FPOD</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");

							sb.append("</tr>");

							TransQuotSelBean details = (TransQuotSelBean) chargedetails.getChargesDetails().get(c);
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
									sb.append("</tr>");
								}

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
								}

							}
						}

					}

				}
			}

			String toAdd = transQuotDAO.getCustomerEmail(mlocode);
			System.out.println("toAdd" + toAdd);
		 
			if (!checkData(toAdd).isEmpty()) {
				toAdd = toAdd ;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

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

			email.setToEmailAddress(emailSet.toArray(new String[0]));
			
			sb.append("</table></body></html>");

			email.setSubject("Quotation:" + quotationNo);
			email.setBodyText("Quotation Details");
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			// email.setBodyHtml(sb.toString());

			BufferedWriter bw = new BufferedWriter(new FileWriter(Path + "//" + quotationNo + ".html"));
			bw.write(sb.toString());
			bw.close();

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, Path + "//" + quotationNo + ".html");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() ? "" : value;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return value;
	}

	@Override
	public List<TransQuotSelBean> saveAsQuotSummary(String quotation) {	 
		return transQuotDAO.saveAsQuotSummary(quotation);
	}

	@Override
	public List getPortIsoCode() {
		return transQuotDAO.getPortIsoCode();
	}
	
	
	@Override
	public TransQuotSelResultBean checkDuplicatQuot(TransQuotSelBean lTransQuotBean,int flag){
		TransQuotSelResultBean bean=new TransQuotSelResultBean();
		String alert="";
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			ArrayList chargesDetails = lTransQuotBean.getChargesDetails();
			String quotationNo=lTransQuotBean.getQuotationNo();
			String payer = lTransQuotBean.getPayerName();
			if(flag ==0){
				for (int j = 0; j < chargesDetails.size(); j++) {
					
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");		 
					ArrayList service = (ArrayList) objchargesDetails.get("service"); 	
						String location = userDetails.getCompanyCode();
						System.out.println(location);
						if(!location.equals("C0001")){
							alert= 	transQuotDAO.sinOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
						 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
						 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
						 					checkData((String) objchargesDetails.get("fpod")),payer
						 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
						 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
						 			checkData((String) objchargesDetails.get("subValidfroms")),checkData((String) objchargesDetails.get("subValidTos")),
						 			(String) objchargesDetails.get("pot1"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc());

					 
						}
				}
			}else{
				////Iso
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
						String location = userDetails.getCompanyCode();
						System.out.println(location);
						if(!location.equals("C0001")){
							alert= 	transQuotDAO.sinOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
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
	public TransQuotSelResultBean checkDiffPayer(TransQuotSelBean lTransQuotBean,int flag) {
		TransQuotSelResultBean bean=new TransQuotSelResultBean();
		String alert="";
		try{
			ArrayList chargesDetails = lTransQuotBean.getChargesDetails();
			String quotationNo=lTransQuotBean.getQuotationNo();
			String payer = lTransQuotBean.getPayerName();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(flag==0){
				for (int j = 0; j < chargesDetails.size(); j++) {
					
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");		 
					ArrayList service = (ArrayList) objchargesDetails.get("service"); 	
						String location = userDetails.getCompanyCode();
						System.out.println(location);
						//if(!location.equals("C0001")){
							alert= 	transQuotDAO.sinOldPayerQuotation(checkData((String) objchargesDetails.get("subValidTo")),
						 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
						 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
						 					checkData((String) objchargesDetails.get("fpod")),payer
						 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
						 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
						 			checkData((String) objchargesDetails.get("subValidfroms")),checkData((String) objchargesDetails.get("subValidTos")),
						 			(String) objchargesDetails.get("pot1"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc());

					 
			//	}
				}
			}else{
				for (int j = 0; j < chargesDetails.size(); j++) {
					
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList pot = (ArrayList) objchargesDetails.get("potList");		 
					ArrayList service = (ArrayList) objchargesDetails.get("service"); 	
						String location = userDetails.getCompanyCode();
						String pol = "";
						String fpod = ""; 
						if(objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList")){
							pol = ((HashMap) (((ArrayList)objchargesDetails.get("pol")).get(0))).get("id").toString();
						}
						if(objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList")){
							fpod = ((HashMap) (((ArrayList)objchargesDetails.get("fpod")).get(0))).get("id").toString();
						}
						System.out.println(location);
						//if(!location.equals("C0001")){
							alert= 	transQuotDAO.sinOldPayerQuotation(checkData((String) objchargesDetails.get("subValidTo")),
						 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
						 			checkData((String) objchargesDetails.get("termsofshipment")),checkData(pol),
						 					checkData(fpod),payer
						 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
						 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
						 			checkData((String) objchargesDetails.get("subValidfroms")),checkData((String) objchargesDetails.get("subValidTos")),
						 			(String) objchargesDetails.get("pot1"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc());

					 
			//	}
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
	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod) {
		return transQuotDAO.checkPayerLinkStatus(mloCode,payerCode, pol, fpod);
	}

	@Override
	public TransQuotSelResultBean popupQuotationCheck(String transQuotSelBean) throws Exception {
		return transQuotDAO.popupQuotationCheck(transQuotSelBean); 
	}
}
