package com.feedertech.finance.controlscreen.tariffTicketRequest;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.ITSupport.ITSupportResultBean;
import com.feedertech.master.user.UserDetail;

@Service
public class TariffTicketServiceImpl implements TariffTicketService {
	
	@Autowired
	private TariffTicketDao tariffTicketDao;

	@Value("${export.files.absolutePath}")
	private String systemPath;
	
	private static final String SERVER_URL = "https://80.227.247.14:8041/MARSALINER/";
	//private static final String SERVER_URL = "http://localhost:8086/MARSALINER/";


	@Override
	public List<TariffRequestBean> getTariffTicketList(String tariffType, String port, String status, int limit, int offset) {
		return tariffTicketDao.getTariffTicketList(tariffType, port, status, limit, offset);
	}
	
	@Override
	public List<TariffRequestBean> getRequestList(String ticketNo) {
		return tariffTicketDao.getRequestList(ticketNo);
	}
	
	@Override
	public List<TariffResponseBean> getResponseList(String ticketNo) {
		return tariffTicketDao.getResponseList(ticketNo);
	}
	
	@Override
	public String generateNewTicket() {
		return tariffTicketDao.generateNewTicket();
	}

	@Override
	public TariffRequestBean getRequest(String ticketNo) {
		return tariffTicketDao.getRequest(ticketNo);
	}

	@Override
	public TariffResponseBean getResponse(String ticketNo) {
		return tariffTicketDao.getResponse(ticketNo);
	}

	@Override
	public TariffTicketBean getTariffTicket(String ticketNo) {
		return tariffTicketDao.getTariffTicket(ticketNo);
	}

	@Override
	public List<CommonUtilityBean> getApproveUserList() {
		return tariffTicketDao.getApproveUserList();
	}
	
	@Override
	public ITSupportResultBean getSupportTeamUsersList() throws Exception {
		// TODO Auto-generated method stub
		return tariffTicketDao.getSupportTeamUsersList();
	}

	@Override
	public void saveRequest(TariffRequestBean tariffRequest) {
		UserDetail userDetail = (UserDetail)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		tariffRequest.setRequestBy(userDetail.getUserId());
		
		tariffTicketDao.saveRequest(tariffRequest);
	}
	
	@Override
	public void updateRequest(TariffRequestBean tariffRequest) {
		tariffTicketDao.updateRequest(tariffRequest);
	}

	@Override
	public void submitRequest(TariffRequestBean tariffRequest) {
		tariffTicketDao.submitRequest(tariffRequest);
	}
	
	@Override
	public boolean approveRequest(String ticketNo, String approverRemarks) {
		return tariffTicketDao.approveRequest(ticketNo, approverRemarks);
	}

	@Override
	public void saveResponse(TariffResponseBean tariffResponse) {
		tariffTicketDao.saveResponse(tariffResponse);
	}

	@Override
	public void updateResponse(TariffResponseBean tariffResponse) {
		tariffTicketDao.updateResponse(tariffResponse);
	}

	@Override
	public void submitResponse(TariffResponseBean tariffResponse) {
		tariffTicketDao.submitResponse(tariffResponse);
	}

	@Override
	public boolean isResponseSaved(String ticketNo) {
		return tariffTicketDao.isResponseSaved(ticketNo);
	}

	@Override
	public void saveUploadFiles(List<String> fileNames, String folderPath, String tariffTicketNo,
			String uploadType) {
		tariffTicketDao.saveUploadFiles(fileNames, folderPath, tariffTicketNo, uploadType);
	}
	

	@Override
	public void saveDiscussion(TariffTicketDiscussionBean discussionBean) {
		tariffTicketDao.saveDiscussion(discussionBean);
	}
	
	@Override
	public void sendSubmitAlert(String tariffTicketNo) {
		
		try {
						
		TariffRequestBean tariffRequest = tariffTicketDao.getRequest(tariffTicketNo);
		
		// SEND SUBMIT ALERT MAIL
		String fromMailId = tariffTicketDao.getUserMailId(tariffRequest.getRequestBy());
		String approverMailId = tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy());
		String[] toMailIds = { approverMailId };
		String[] ccMailIds = { "support@paragondynamics.in", "appsupport@marsaocean.com", fromMailId };
		
		String directApproveUrl = SERVER_URL + "app/tariffticketmailapproval/approveRequest?tariffTicketId=" + tariffRequest.getTariffTicketNo();
		String approvePageUrl = SERVER_URL + "#/controlscreen/tariffticket/approveRequest/" + tariffRequest.getTariffTicketNo();
		
		StringBuffer mailContent = new StringBuffer();
		mailContent.append("<html><body>");
		mailContent.append(getMailSendingInformation(fromMailId, toMailIds, ccMailIds));
		
		// -------------------------------------------------------------------------------------
		mailContent.append("<div style=\"width:100%\"><h2>Tariff Ticket Request Submitted</h2></div><br>");

		// ------------------------ Mail Content Logic ------------------------------------

		mailContent.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
				+ "<TD align='center' width='5%' height='25' ><FONT face=Verdana size=2><b></b></font></TD>"
				+ "<TD align='center'  width='10%' height='25' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Tariff Ticket Id</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffRequest.getTariffTicketNo() + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Request By</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getUserMailId(tariffRequest.getRequestBy()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Tariff Type</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getTariffType(tariffRequest.getTariffType()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Ports</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + String.join(", ", tariffRequest.getPorts()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Effective Date</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffRequest.getEffectiveDate() + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>To be Approved By</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Approve</font></TD>"
				+ "<TD align='center'  width='10%' height='23'> <a href='" + directApproveUrl
				+ "'  target=\"_blank\" style=\"background-color: red; border: none; color: white; padding: 6px 10px; text-align: center; text-decoration: none; display: inline-block; font-size: 13px; margin: 4px 2px; cursor: pointer;\">"
				+ "Direct Approve</a>");
		mailContent.append("&nbsp;<a style=\"background-color: #4CAF50; border: none; color: white; padding: 6px 10px; text-align: center; text-decoration: none; display: inline-block; font-size: 13px; margin: 4px 2px; cursor: pointer;\" href='" + approvePageUrl
				+ "'>Approve Page</a>");
		mailContent.append("</TD></TR>");
		mailContent.append("</table>");		

		// -------------------------------------------------------------------------------------
		
		mailContent.append("<br><h3>Description</h3>");
		mailContent.append(tariffRequest.getDescription());
		mailContent.append("</body></html>");
		
		Email email = new Email();
		email.setFromEmailAddress(fromMailId);
		email.setToEmailAddress(toMailIds);
		email.setCcEmailAddress(ccMailIds);
		email.setSubject(tariffRequest.getSubject());
		email.setBodyText(mailContent.toString());
		
		List<String> attachmentFiles = getAttachmentFiles(tariffRequest);
				
		MailUtility.sendMailMultipleAttachments(email, attachmentFiles);
				
		} catch(Exception e) {
			System.out.println("TARIFF TICKET LOG :::::::: SUBMITTED SUCCESSFULLY ! ERROR WHILE SENDING MAIL");
			e.printStackTrace();
		}
		
		System.out.println("TARIFF TICKET LOG :::::::: AFTER SENDING MAIL");
		
	}

	@Override
	public void sendApproveAlert(String ticketNo) {
		
		TariffRequestBean tariffRequest = tariffTicketDao.getRequest(ticketNo);
		
		try {
		// SEND SUBMIT ALERT MAIL
		String fromMailId = tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy());
		String requestedUserMailId = tariffTicketDao.getUserMailId(tariffRequest.getRequestBy());
		String[] toMailIds = { "support@paragondynamics.in" };
		String[] ccMailIds = { requestedUserMailId, "appsupport@marsaocean.com", fromMailId };
		
		String amendUrl = SERVER_URL + "#/controlscreen/tariffticket/amendRequest/" + tariffRequest.getTariffTicketNo();
		
		StringBuffer mailContent = new StringBuffer();
		mailContent.append("<html><body>");
		mailContent.append(getMailSendingInformation(fromMailId, toMailIds, ccMailIds));
		
		// -------------------------------------------------------------------------------------
		mailContent.append("<div style=\"width:100%\"><h2>Tariff Ticket Request Approved</h2></div><br><br>");
		mailContent.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");

		// Header row
		mailContent.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">")
		           .append("<tr>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Tariff Ticket Id</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Request By</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Approver Remarks</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Approved Date</td>")
		           .append("<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>")
		           .append("</tr></tbody>");

		// Data row
		mailContent.append("<tbody style=\"background: #efeded;\">")
		           .append("<tr>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffRequest.getTariffTicketNo()).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffTicketDao.getUserMailId(tariffRequest.getRequestBy())).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy())).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffRequest.getApproverRemarks()).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffRequest.getApprovedDate()).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">")
		           .append("<a style=\"text-decoration:none; background-color: #4CAF50; border: none; padding: 8px 8px; color: white;")
		           .append("text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\" href='")
		           .append(amendUrl)
		           .append("'>Amend Request</a></td>")
		           .append("</tr></tbody></table><br><br><hr><br>");

		// -------------------------------------------------------------------------------------
		
		//mailContent.append(tariffRequest.getDescription());
		mailContent.append("</body></html>");
		
		Email email = new Email();
		email.setFromEmailAddress(fromMailId);
		email.setToEmailAddress(toMailIds);
		email.setCcEmailAddress(ccMailIds);
		email.setSubject(tariffRequest.getSubject());
		email.setBodyHtml(mailContent.toString());
		
		MailUtility.sendMail(email, "");
		
		} catch(Exception e) {
			System.out.println("ADDED LOG : APPROVED SUCCESSFULLY! Error while SENDING MAIL");
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void sendAmendmentAlert(TariffResponseBean tariffResponse) {
				
		try {
			
		TariffRequestBean tariffRequest = tariffTicketDao.getRequest(tariffResponse.getTariffTicketNo());
		String amendmentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		
		// SEND SUBMIT ALERT MAIL
		String fromMailId = "support@paragondynamics.in";
		String requestedUserMailId = tariffTicketDao.getUserMailId(tariffRequest.getRequestBy());
		String approverMailId = tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy());
		String[] toMailIds = { requestedUserMailId };
		String[] ccMailIds = { approverMailId, "appsupport@marsaocean.com", fromMailId };
		
		String viewUrl = SERVER_URL + "#/controlscreen/tariffticket/view/" + tariffRequest.getTariffTicketNo();
		
		StringBuffer mailContent = new StringBuffer();
		mailContent.append("<html><body>");
		mailContent.append(getMailSendingInformation(fromMailId, toMailIds, ccMailIds));
		
		// -------------------------------------------------------------------------------------
		mailContent.append("<div style=\"width:100%\"><h2>Tariff Ticket Request Amended</h2></div><br><br>");
		mailContent.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");

		// Header row
		mailContent.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">")
		           .append("<tr>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Tariff Ticket Id</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Requested Date</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Approved Date</td>")
		           .append("<td style=\"padding: 10px; background-color: #42A5F5;\">Amendment Date</td>")
		           .append("<td style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</td>")
		           .append("</tr></tbody>");

		// Data row
		mailContent.append("<tbody style=\"background: #efeded;\">")
		           .append("<tr>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffRequest.getTariffTicketNo()).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffTicketDao.getUserMailId(tariffRequest.getRequestBy())).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffRequest.getRequestDate()).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy())).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(tariffRequest.getApprovedDate()).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">")
		           .append(amendmentDate).append("</td>")
		           .append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">")
		           .append("<a style=\"text-decoration:none; background-color: #4CAF50; border: none; padding: 8px 8px; color: white;")
		           .append("text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\" href='")
		           .append(viewUrl)
		           .append("'>View</a></td>")
		           .append("</tr></tbody></table><br><br><hr><br>");

		// -------------------------------------------------------------------------------------
		
		//mailContent.append("Empty Description");
		mailContent.append("</body></html>");
		
		Email email = new Email();
		email.setFromEmailAddress(fromMailId);
		email.setToEmailAddress(toMailIds);
		email.setCcEmailAddress(ccMailIds);
		email.setSubject(tariffRequest.getSubject());
		email.setBodyHtml(mailContent.toString());
		
		MailUtility.sendMail(email, "");
		
		} catch(Exception e) {
			System.out.println("ADDED LOG : AMENDED SUCCESSFULLY! Error while SENDING MAIL");
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void sendDeleteAlert(TariffRequestBean tariffRequest) {
		
		try {
								
		// SEND SUBMIT ALERT MAIL
		String fromMailId = "support@paragondynamics.in";
		String requestedUserMailId = tariffTicketDao.getUserMailId(tariffRequest.getRequestBy());
		String approverMailId = tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy());
		String[] toMailIds = { requestedUserMailId, approverMailId };
		String[] ccMailIds = { "appsupport@marsaocean.com", fromMailId };
		UserDetail userDetail = (UserDetail)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String deletedUser = userDetail.getUserId();
		
		StringBuffer mailContent = new StringBuffer();
		mailContent.append("<html><body>");
		mailContent.append(getMailSendingInformation(fromMailId, toMailIds, ccMailIds));
		
		// -------------------------------------------------------------------------------------
		mailContent.append("<div style=\"width:100%\"><h2>Tariff Ticket Request Deleted</h2></div><br>");

		// ------------------------ Mail Content Logic ------------------------------------

		mailContent.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
				+ "<TD align='center' width='5%' height='25' ><FONT face=Verdana size=2><b></b></font></TD>"
				+ "<TD align='center'  width='10%' height='25' ><FONT face=Verdana size=2><b>TARIFF REQUEST DETAILS</b></font></TD>" + "</TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Tariff Ticket Id</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffRequest.getTariffTicketNo() + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Request By</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getUserMailId(tariffRequest.getRequestBy()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Tariff Type</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getTariffType(tariffRequest.getTariffType()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Ports</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + String.join(", ", tariffRequest.getPorts()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>To be Approved By</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getUserMailId(tariffRequest.getApprovedBy()) + "</font></TD></TR>");
		mailContent.append("<TR><TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>Deleted By</font></TD>"
				+ "<TD align='center'  width='10%' height='25'> <FONT face=Verdana size=2>" + tariffTicketDao.getUserMailId(deletedUser) + "</font></TD></TR>");
		mailContent.append("</TD></TR>");
		mailContent.append("</table>");		

		// -------------------------------------------------------------------------------------
		mailContent.append("</body></html>");
		
		Email email = new Email();
		email.setFromEmailAddress(fromMailId);
		email.setToEmailAddress(toMailIds);
		email.setCcEmailAddress(ccMailIds);
		email.setSubject(tariffRequest.getTariffTicketNo() + " - DELETED");
		email.setBodyText(mailContent.toString());
		
		List<String> attachmentFiles = getAttachmentFiles(tariffRequest);
				
		MailUtility.sendMailMultipleAttachments(email, attachmentFiles);
				
		} catch(Exception e) {
			System.out.println("TARIFF TICKET LOG :::::::: SUBMITTED SUCCESSFULLY ! ERROR WHILE SENDING MAIL");
			e.printStackTrace();
		}
		
		System.out.println("TARIFF TICKET LOG :::::::: AFTER SENDING MAIL");
		
	}
	
	private StringBuffer getMailSendingInformation(String fromMailId, String[] toMailIds, String[] ccMailIds) {
		StringBuffer sb = new StringBuffer();
		sb.append("<html><body>");
		sb.append("<div>From : " + fromMailId + "</div><br>");
		sb.append("<div>To : " + String.join(", ", toMailIds) + "</div><br>");
		sb.append("<div>CC : " + String.join(", ", ccMailIds) + "</div><br>");

		return sb;
	}
		
	private List<String> getAttachmentFiles(TariffRequestBean tariffRequest) {
		String attachmentsPath = tariffRequest.getFiles().get(0).getFilePath();
		List<String> files = new ArrayList<>();
		File folder = new File(attachmentsPath);
		if(folder.listFiles() != null) {
			for(File fileEntry : folder.listFiles()) {
				if(!fileEntry.isDirectory()) {
					files.add(attachmentsPath + "/" + fileEntry.getName());
				}
			}
		}
		
		return files;
	}

	@Override
	public void deleteTariffRequest(String tariffTicketNo) {
		
		TariffRequestBean tariffRequest = tariffTicketDao.getRequest(tariffTicketNo);
		
		tariffTicketDao.deleteTariffRequest(tariffTicketNo);
		deleteSavedFiles(tariffTicketNo);

		if(tariffRequest.getStatus().equals("SUBMITTED")) {
			sendDeleteAlert(tariffRequest);
		}
	}

	private void deleteSavedFiles(String tariffTicketNo) {

		try {
			String filepath = systemPath + "/TARIFF_TICKETS" + "/" + tariffTicketNo;
			File folder = new File(filepath);
			if (folder.exists()) {
                // Delete folder and its contents
                FileUtils.deleteDirectory(folder);
                System.out.println("Folder deleted successfully: " + folder.getAbsolutePath());
            }

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("ADDED LOG : ERROR WHILE DELETING FILES");
		}
	}


}
