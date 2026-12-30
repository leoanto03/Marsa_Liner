package com.feedertech.master.general.customerPayerCodeCreation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Service
public class CustPayCodeServiceImpl implements CustPayCodeService{
	
	@Autowired
	CustPayCodeDAO custPayCodeDAO;

	@Override
	public CustPayCodeResultBean save(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.save(objBean);
	}

	@Override
	public List<CustPayCodeBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.getList(limit,offset);
	}

	@Override
	public CustPayCodeBean getEditList(String customercode) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.getEditList(customercode);
	}

	@Override
	public CustPayCodeResultBean update(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.update(objBean);
	}
	
	@Override
	public boolean sendMailToLegal(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			issuccess = custPayCodeDAO.updateRequestDate(objBean);

			if (issuccess) {
				Email email = new Email();
				StringBuffer st = new StringBuffer();

//				String Link = "http://localhost:8091/MARSALINER/#/general/CustomerPayerCodeCreate/view?customerCode=" + objBean.getCustomerCode() + "";
				String Link = "https://80.227.247.14:8041/MARSALINER/#/general/CustomerPayerCodeCreate/view?customerCode=" + objBean.getCustomerCode() + "";

				st.append("<html><body>");
				st.append("<div>Dear Sir/Madam,</div><br>");
				st.append(
						"<b>" + userDetails.getUserId() + "-" + userDetails.getUsername() + " have been Requested approval for Customer/Payer Code Creation for the Customer/Payer "
								+ objBean.getCustomerCode() + "-" + objBean.getCustomerName() + " on Date - " + objBean.getRequestDate() + " </b> ");

				st.append("<br><br> Please click <a href='" + Link + "'>" + "Approve" + "</a> to give Approval for Code Creation.");

				st.append("</body></html><br><br>");

				st.append("<b>Regards,</b>");
				st.append("<br>");
				st.append("<br>");
				st.append("<b>MARSALINER Support.</b>");

				email.setSubject("Customer / Payer Code Creation Approval Request");
				email.setBodyHtml(st.toString());
				email.setFromEmailAddress(userDetails.getEmail());
				email.setToEmailAddress(new String[] { "support@paragondynamics.in","sathiyamoorthy@paragondynamics.in" });
//				email.setToEmailAddress(new String[] { "sathiyamoorthy@paragondynamics.in" });
				MailUtility.sendMail(email, "");
			}
						
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}

	@Override
	public CustPayCodeResultBean insertFiles(String customercode, String filename, String path,Integer refCode, String refId) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.insertFiles(customercode,filename,path,refCode,refId);
	}

	@Override
	public boolean sendMailToPricing(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		boolean issuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			issuccess = custPayCodeDAO.updateAppRejDate(objBean);

			if (issuccess && objBean.getStatus().equalsIgnoreCase("Approved")) {
				Email email = new Email();
				StringBuffer st = new StringBuffer();

//				String Link = "http://localhost:8091/MARSALINER/#/general/CustomerPayerCodeCreate/view?customerCode="+objBean.getCustomerCode()+"";
				String Link = "https://80.227.247.14:8041/MARSALINER/#/general/CustomerPayerCodeCreate/view?customerCode="+objBean.getCustomerCode()+"";

				st.append("<html><body>");
				st.append("<div>Dear Sir/Madam,</div><br>");
				st.append(
						"<b>" + userDetails.getUserId() + "-" + userDetails.getUsername() + " have been approved the Request for Customer/Payer Code Creation for the Customer/Payer "
								+ objBean.getCustomerCode() + "-" + objBean.getCustomerName() + " on Date - " + objBean.getApproveDate() + " </b> ");

				st.append("<br><br> Please click <a href='" + Link + "'>" + "ViewApprove" + "</a> to Create Code for the Requested Customer /Payer.");
				
				st.append(
						"<br><br> Kindly make a Note and do the Needful for the Code Creation of the Customer/Payer " + objBean.getCustomerCode() + "-" + objBean.getCustomerName() + " ");

				st.append("</body></html><br><br>");

				st.append("<b>Regards,</b>");
				st.append("<br>");
				st.append("<br>");
				st.append("<b>" + userDetails.getUsername() + "</b>");

				email.setSubject("Customer / Payer Code Creation");
				email.setBodyHtml(st.toString());
				email.setFromEmailAddress("support@paragondynamics.in");
				email.setToEmailAddress(new String[] { "support@paragondynamics.in","sathiyamoorthy@paragondynamics.in" });
//				email.setToEmailAddress(new String[] { "sathiyamoorthy@paragondynamics.in" });
				MailUtility.sendMail(email, "");
			}
						
		}catch (Exception e) {
			e.printStackTrace();
		}
		return issuccess;
	}

	@Override
	public boolean reqMoreInformation(CustPayCodeBean objBean) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.reqMoreInformation(objBean);
	}

	@Override
	public CustPayCodeResultBean delete(String customercode) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.delete(customercode);
	}

	@Override
	public CustPayCodeResultBean deleteFiles(String file, String refCode, String customercode) {
		// TODO Auto-generated method stub
		return custPayCodeDAO.deleteFiles(file,refCode,customercode);
	}

}
