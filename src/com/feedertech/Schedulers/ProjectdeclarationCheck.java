package com.feedertech.Schedulers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionQueryUtil;
import com.feedertech.operations.service.serviceReport.PortRotationBean;
import com.feedertech.operations.service.serviceReport.PortRotationResultBean;
import com.feedertech.operations.service.serviceReport.PortRotationService;


@Component("projectdeclarationCheck")
public class ProjectdeclarationCheck {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	private PortRotationService PortRotationService;
	
	public void runScheduleJob() throws Exception {
		
		PortRotationResultBean resultBean = new PortRotationResultBean();
		
		try{
			
			String userId = "M001";	
			Email email = new Email();
			String emailEmp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.email, new Object[] { userId }, String.class);
			resultBean = PortRotationService.getprojectschedularDtl();
			String sFromAddress = emailEmp;
			email.setFromEmailAddress(sFromAddress);
			
			String toMailID = "appsupport@marsaocean.com,leo@paragondynamics.in";
			String[] toEmailIds = toMailID.split(",");
			email.setToEmailAddress(toEmailIds);
			
			//subject
			email.setSubject("Voyage Created - Proforma not declared");
			
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<table align='center' border='0' style=\"width:1598px;border: 1px solid #000;max-width: 100%;\">");

			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" 
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Service</td>"
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" 
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Created By</td>" 
					+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Created Date</td></tr></tbody>");					
					
			
			
			
			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "";
			
			for(PortRotationBean bean : resultBean.getlServiceBean()){		
				
				sb.append("<tr>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselId() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getServiceName() + "</td>");	
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageNo() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getEmpName() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getCreatedDate() + "</td>");				
				sb.append("</tr>");
				
			}
			sb.append("</tbody>");
			trTag = trTag + sTrHtml;

			sb.append(trTag);

			

			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.emp, new Object[] { userId }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());		

			
			MailUtility.sendMail(email, "");
					
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}

}
