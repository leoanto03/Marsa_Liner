package com.feedertech.master.ITSupport;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.mail.MessagingException;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.google.common.io.Files;

@Repository
public class ITSupportDAOImpl implements ITSupportDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	CommonUtilityService commonUtilityService;

	@Value("${file.asset.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${file.asset.serverPath}")
	private String getFileServerPath;

	@Override
	@Transactional
	public ITSupportResultBean save(ITSupportBean ITSupportBean) throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<String> lFilePathList = new ArrayList<>();
		Boolean isSuccess = false;
		String userId = "";
		String userName = "";
		String toEmailID = "";
		if (ITSupportBean.getRaisedBy() == null || ITSupportBean.getRaisedBy().trim().isEmpty()) {
			ITSupportBean.setRaisedBy(userDetails.getUserId());
		}
		if (ITSupportBean.getStatus() == null || ITSupportBean.getStatus().trim().isEmpty()) {
			ITSupportBean.setStatus("Open");
		}
		if (userDetails.getUserId().equalsIgnoreCase("M001")) {
			userId = ITSupportBean.getRaisedBy();
			userName = ITSupportBean.getRaisedByUserName();
			toEmailID =  jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_RAISED_EMPLOYEE_EMAIL_ID, new Object[] { ITSupportBean.getRaisedBy() }, String.class);

		} else {
			userId = userDetails.getUserId();
			userName = userDetails.getUsername();
			toEmailID = userDetails.getEmail();
		}
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int maxcount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_SUPPORT_ID_MAX, Integer.class);
			int maxSupportId = maxcount + 1;
			String TKTText = "MOTKT";
			DateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
			Date date = new Date();
			String formatdate = dateFormat.format(date);

			String ticketNumber = TKTText + formatdate + maxSupportId;

			DateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String formatdate1 = dateFormat1.format(date1);

			int i = jdbcTemplate.queryForObject(ITSupportQueryUtil.INSERT_IT_SUPPORT,
					new Object[] { ITSupportBean.getIssueType(), ITSupportBean.getModeofReq(), ITSupportBean.getSubject(),
							ITSupportBean.getDescription(), ITSupportBean.getRaisedBy(), ITSupportBean.getAssignedTo(),
							ITSupportBean.getStatus(), ITSupportBean.getRemarks(), ticketNumber,
							ITSupportBean.getIssueFlag(), ITSupportBean.getTimelineDateComplete(),
							ITSupportBean.getModule(), ITSupportBean.getModuleHead(), ITSupportBean.getRegionalHead(),
							ITSupportBean.getCsaLogo(),userDetails.getUserId(),
							ITSupportBean.getAssignedToSupportTeam(),ITSupportBean.getFirstStatusDate(),
							ITSupportBean.getSecondStatusDate(),ITSupportBean.getThirdStatusDate(), ITSupportBean.getAddCCEmails() },
					Integer.class);
			String assignedName = "";
			if (!ITSupportBean.getAssignedTo().equals("") && !ITSupportBean.getAssignedTo().equals(null)) {
				assignedName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_SUPPORT_NAME, new Object[] { ITSupportBean.getAssignedTo() }, String.class);
			}
			String assignedSupportUserName = "";
			if (!ITSupportBean.getAssignedToSupportTeam().equals("") && !ITSupportBean.getAssignedToSupportTeam().equals(null)) {
				assignedSupportUserName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_SUPPORT_USER_TEAM, new Object[] { ITSupportBean.getAssignedToSupportTeam() }, String.class);
			}

			String assignedToMailId = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_MAILID, new Object[] { ITSupportBean.getAssignedTo() }, String.class);
			String assignedToSupportTeamMailId = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_SUPPORT_MAILID, new Object[] { ITSupportBean.getAssignedToSupportTeam() }, String.class);

			String regionalName = "";
			if (!ITSupportBean.getRegionalHead().equals("") && !ITSupportBean.getRegionalHead().equals(null)) {
				regionalName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_REGINAL_NAME, new Object[] { ITSupportBean.getRegionalHead() }, String.class);
			}

			String moduleName = "";
			if (!ITSupportBean.getModule().equals("") && !ITSupportBean.getModule().equals(null)) {
				moduleName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_MODULE_HEAD_NAME, new Object[] { ITSupportBean.getModule() }, String.class);
			}

			if (i > 0) {
				if (ITSupportBean.getTimelineDateComplete() == null) {
					ITSupportBean.setTimelineDateComplete("");
				}
				String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
				
				Email email1 = new Email();
				StringBuffer sbq = new StringBuffer();
				email1.setSubject(userName + " - " + userId + " Raised Ticket " + " - " + ticketNumber + " - " + ITSupportBean.getModeofReq() + " - " + ITSupportBean.getSubject() + " ( " + ITSupportBean.getIssueType() + " )");

				boolean urgent = "URGENT".equalsIgnoreCase(ITSupportBean.getIssueFlag());
				String priorityBg    = urgent ? "#eb3349" : "#11998e";
				String priorityLabel = urgent ? "URGENT" : "NORMAL";
				String priorityIcon  = urgent ? "&#9888;" : "&#10003;";

				sbq.append(emailOpen("New IT Support Ticket"));

				// Header band
				sbq.append("<tr><td bgcolor='#1e2a4a' style='background:#1e2a4a;background:linear-gradient(135deg,#1e2a4a 0%,#2c3e67 50%,#3b5998 100%);padding:28px 32px;color:#ffffff;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
				sbq.append("<tr>");
				sbq.append("<td>");
				sbq.append("<div style='display:inline-block;background:rgba(255,255,255,0.18);padding:4px 12px;border-radius:14px;font-size:10.5px;font-weight:700;letter-spacing:1.2px;text-transform:uppercase;'>&#127903; New Ticket</div>");
				sbq.append("<div style='font-size:24px;font-weight:800;letter-spacing:-0.3px;margin:10px 0 4px 0;'>" + safe(ITSupportBean.getSubject()) + "</div>");
				sbq.append("<div style='font-size:13px;opacity:0.85;'>A new IT support ticket has been raised and is awaiting action.</div>");
				sbq.append("</td>");
				sbq.append("<td align='right' valign='top' style='min-width:140px;'>");
				sbq.append("<div style='background:rgba(255,255,255,0.15);border:1px solid rgba(255,255,255,0.2);padding:10px 14px;border-radius:10px;text-align:center;'>");
				sbq.append("<div style='font-size:10px;opacity:0.85;letter-spacing:1.2px;font-weight:700;text-transform:uppercase;'>Ticket #</div>");
				sbq.append("<div style='font-size:16px;font-weight:800;margin-top:2px;'>" + ticketNumber + "</div>");
				sbq.append("</div>");
				sbq.append("</td>");
				sbq.append("</tr></table>");
				sbq.append("</td></tr>");

				// Summary card row
				sbq.append("<tr><td style='padding:22px 32px 4px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
				sbq.append("<tr>");
				sbq.append(emailSummaryCell("&#128100;", "RAISED BY", ITSupportBean.getRaisedBy() + " - " + userName, "#6c7fd8", false));
				sbq.append(emailSummaryCell("&#128197;", "DATE", formatdate1, "#11998e", false));
				sbq.append(emailSummaryPriorityCell(priorityIcon, "PRIORITY", priorityLabel, priorityBg));
				sbq.append("</tr></table></td></tr>");

				// Section: Details
				sbq.append(emailSectionTitle("Ticket Details", "&#128196;"));
				sbq.append("<tr><td style='padding:0 32px 8px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='border-collapse:separate;border-spacing:0;border:1px solid #e6ecf4;border-radius:10px;overflow:hidden;'>");
				sbq.append(emailRow("Module", moduleName, true));
				sbq.append(emailRow("Module Head", ITSupportBean.getModuleHead(), false));
				sbq.append(emailRow("Issue Type", ITSupportBean.getIssueType(), true));
				sbq.append(emailRow("Ticket Type", ITSupportBean.getModeofReq(), false));
				sbq.append(emailRow("Timeline Date of Completion", ITSupportBean.getTimelineDateComplete(), true));
				sbq.append(emailRow("Assigned Super User", assignedName, false));
				sbq.append(emailRow("Assigned Support User", assignedSupportUserName, true));
				sbq.append(emailStatusRow("Status", ITSupportBean.getStatus(), false));
				sbq.append("</table></td></tr>");

				// Section: Description
				sbq.append(emailSectionTitle("Description", "&#128221;"));
				sbq.append("<tr><td style='padding:0 32px 8px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='background:#ffffff;border:1px solid #e6ecf4;border-radius:10px;'>");
				sbq.append("<tr><td style='padding:0;background:#1171ef;width:5px;'></td>");
				sbq.append("<td style='padding:18px 20px;font-size:13.5px;line-height:1.7;color:#2c3e67;'>");
				sbq.append(ITSupportBean.getDescription() != null && !ITSupportBean.getDescription().trim().isEmpty()
						? ITSupportBean.getDescription()
						: "<em style='color:#8a94a8;'>No description provided.</em>");
				sbq.append("</td></tr></table></td></tr>");

				// Section: Remarks (optional)
				if (ITSupportBean.getRemarks() != null && !ITSupportBean.getRemarks().trim().isEmpty()) {
					sbq.append(emailSectionTitle("Remarks", "&#128172;"));
					sbq.append("<tr><td style='padding:0 32px 8px 32px;'>");
					sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='background:#fffbeb;border:1px solid #f0df9a;border-radius:10px;'>");
					sbq.append("<tr><td style='padding:0;background:#e67e22;width:5px;'></td>");
					sbq.append("<td style='padding:14px 20px;font-size:13px;line-height:1.65;color:#2c3e67;'>");
					sbq.append(ITSupportBean.getRemarks());
					sbq.append("</td></tr></table></td></tr>");
				}

				sbq.append(emailFooter(logoImage));
				sbq.append(emailClose());
				
				String from = "appinfo@marsaocean.com";
				String toMail = toEmailID;
				String addCC = "appsupport@marsaocean.com,kausalya@marsagrp.com,sgopes@gmail.com";

				if(moduleName.equals("FINANCE")) {
					addCC = addCC+ "," +"sheena@marsaocean.com";
				}
				if(moduleName.equals("MASTER") || moduleName.equals("COMMERCIAL") ||  moduleName.equals("SALES") || moduleName.equals("MIS") || moduleName.equals("EDI")) {
					addCC = addCC+ "," +"Makhdoom@marsaocean.com";
				}
				if(moduleName.equals("OPERATIONS")) {
					addCC = addCC+ "," +"anoop@marsaocean.com";
				}
//				if(moduleName.equals("COMMERCIAL")) {
//					addCC = addCC+ "," +"appsupport@marsaocean.com";
//				}
				if (ITSupportBean.getAddCCEmails() != null && !ITSupportBean.getAddCCEmails().isEmpty()) {
					addCC = addCC+ "," +ITSupportBean.getAddCCEmails();
				}
				
				if (assignedToMailId != null && !assignedToMailId.isEmpty()) {
					toMail = toMail + "," + assignedToMailId;
				}
				
				if (assignedToSupportTeamMailId != null && !assignedToSupportTeamMailId.isEmpty()) {
					toMail = toMail + "," + assignedToSupportTeamMailId;
				}
				String bccMail = "marsafeeders@gmail.com";

				// String bccMail = "sgopes@gmail.com";
				
				// Use a Set to remove duplicates
		        String[] toArray = toMail.split(",");
		        Set<String> toSet = new HashSet<>();
		        for (String email : toArray) {
		            toSet.add(email.trim()); // trim() removes any extra spaces
		        }
		        // Convert the Set back to an array
		        String[] to = toSet.toArray(new String[0]);
				email1.setToEmailAddress(to);

				// Use a Set to remove duplicates
		        String[] ccArray = addCC.split(",");
		        Set<String> ccSet = new HashSet<>();
		        for (String email : ccArray) {
		        	ccSet.add(email.trim()); // trim() removes any extra spaces
		        }
		        // Convert the Set back to an array
		        String[] cc = ccSet.toArray(new String[0]);
				email1.setCcEmailAddress(cc);

				// Use a Set to remove duplicates
		        String[] bccArray = bccMail.split(",");
		        Set<String> bccSet = new HashSet<>();
		        for (String email : bccArray) {
		        	bccSet.add(email.trim()); // trim() removes any extra spaces
		        }
		        // Convert the Set back to an array
		        String[] bcc = bccSet.toArray(new String[0]);
				email1.setBccEmailAddress(bcc);
				
				email1.setFromEmailAddress(from);
				//email1.setBodyHtml(sbq.toString());
				email1.setBodyText(sbq.toString());
				// System.out.println("sendingMail");

				// Single Attachment
				//
				// String itSupportAttach = ITSupportBean.getCsaLogo();
				// System.out.println(itSupportAttach.substring(itSupportAttach.lastIndexOf("/")
				// + 1));
				// String supportFile =
				// itSupportAttach.substring(itSupportAttach.lastIndexOf("/") +
				// 1);
				// String attach = "";
				// if (!supportFile.equals("") && !supportFile.equals(null)) {
				// attach = getFilePropertyUrl + "/" + supportFile;
				// }

				// Mutliple Attachment

				String itSupportAttach = ITSupportBean.getCsaLogo();
				String[] supportAttachArr = itSupportAttach.split(",");
				ArrayList<String> attachArr = new ArrayList<>();

				for (String fileName : supportAttachArr) {
					String supportFile = fileName;
					String attach = "";

					if (!supportFile.equals("") && !supportFile.equals(null)) {

						attach = getFilePropertyUrl + "/" + supportFile;

						System.out.println(attach);
						attachArr.add(attach);
					}
				}

				
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							MailUtility.sendMailMultipleAttachments(email1, attachArr);
							String msg = "";
							System.out.println("SENDING IT SUPPORT MAIL");
							insertMailLog(ITSupportBean, email1, itSupportAttach,attachArr,ticketNumber, msg);
						} catch (MessagingException e) {
							e.printStackTrace();
							String error = ExceptionUtils.getRootCauseMessage(e);
							insertMailLog(ITSupportBean, email1, itSupportAttach,attachArr,ticketNumber,"mail failed", error);

						}
					}
				}).start();
				

				isSuccess = true;
				bean.setSuccess(true);

				UserLog userLog = userlogDao.userLogForInsert(ITSupportBean, ITSupportBean.getTicketNumber(), userDetails.getUserId());

			}
		} catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in save :" + e.getMessage());
		}
		return bean;
	}
	
	private void insertMailLog(ITSupportBean ITSupportBean, Email email, String type, List<String> attachments,String ticketNumber,String msg) {
			int value = 0;
			int seq = 0;
			String userId = ITSupportBean.getRaisedBy();
			String tomail = String.join(", ", email.getToEmailAddress());
			
			
			
			try {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(ITSupportQueryUtil.GET_MAIL_SENT_SEQ);
				
				for (Map<String, Object> row : rows) {
					seq = Integer.parseInt(row.get("SEQ_NO").toString());
				}
				value = jdbcTemplate.update(ITSupportQueryUtil.mail_sent_it_support, new Object[] { seq,ticketNumber , userId,email.getFromEmailAddress(), tomail,
						attachments.toString(),"Mail Sent Succesfully" });
				if (value != 0)
					value = seq;

			} catch (DataAccessException e) {
				System.out.println("ERROR WHILE ADDING LOG");
				e.printStackTrace();
			}

			
		}
	
	private void insertMailLog(ITSupportBean ITSupportBean, Email email, String type, List<String> attachments,String ticketNumber,String statusMessage, String error) {
		int value = 0;
		int seq = 0;
		String userId = ITSupportBean.getRaisedBy();
		String tomail = String.join(", ", email.getToEmailAddress());
		
		
		
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ITSupportQueryUtil.GET_MAIL_SENT_SEQ);
			for (Map<String, Object> row : rows) {
				seq = Integer.parseInt(row.get("SEQ_NO").toString());
			}

			value = jdbcTemplate.update(ITSupportQueryUtil.mail_sent_it_support, new Object[] { seq,ticketNumber , userId,email.getFromEmailAddress(), tomail,
					attachments.toString(),error.toString() });
			if (value != 0)
				value = seq;

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		
	}
		
		
	

	@Override
	public ITSupportResultBean getSupportTeamList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> teamList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			teamList = jdbcTemplate.query(ITSupportQueryUtil.GET_SUPPORT_TEAM, new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setTeamList(teamList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_TEAM :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getRegionHeadList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportRegionBean> regionHeadList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			regionHeadList = jdbcTemplate.query(ITSupportQueryUtil.GET_REGION_HEAD_LIST, new BeanPropertyRowMapper<>(ITSupportRegionBean.class));
			bean.setRegionHeadList(regionHeadList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_REGION_HEAD_LIST :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getSupportList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> supportList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			supportList = jdbcTemplate.query(ITSupportQueryUtil.GET_SUPPORT_LIST, new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setSupportList(supportList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_LIST :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportTicketSummaryBean getMyTicketSummary(String userId, boolean allTickets, int limit) throws Exception {
		ITSupportTicketSummaryBean bean = new ITSupportTicketSummaryBean();
		bean.setAllTickets(allTickets);
		try {
			NamedParameterJdbcTemplate jdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			MapSqlParameterSource params = new MapSqlParameterSource().addValue("uid", userId).addValue("allTickets", allTickets);
			Map<String, Object> counts = jdbcTemplate.queryForMap(ITSupportQueryUtil.GET_MY_TICKET_COUNTS, params);
			bean.setOpenCount(((Number) counts.get("opencount")).intValue());
			bean.setPendingCount(((Number) counts.get("pendingcount")).intValue());
			bean.setActionCount(((Number) counts.get("actioncount")).intValue());
			// The header asks for counts only (limit 0), so the items query costs nothing on each poll.
			if (limit > 0 && bean.getPendingCount() > 0) {
				params.addValue("lim", limit);
				bean.setItems(jdbcTemplate.query(ITSupportQueryUtil.GET_MY_TICKET_ITEMS, params, new BeanPropertyRowMapper<>(ITSupportTicketItemBean.class)));
			}
			bean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
			bean.setSuccess(false);
			bean.setMessage("Unable to load ticket summary");
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getSupportListBasedUser() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> supportListBasedOnUser = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			supportListBasedOnUser = jdbcTemplate.query(ITSupportQueryUtil.GET_SUPPORT_LIST_BASED_ON_USER, new Object[] { userDetails.getUserId(), userDetails.getUserId(), userDetails.getUserId(), userDetails.getUserId() }, new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setSupportListBasedOnUser(supportListBasedOnUser);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_LIST :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public boolean deleteSupport(Integer supportId) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ITSupportResultBean bean = new ITSupportResultBean();
		ITSupportBean ITSupportBean = new ITSupportBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			jdbcTemplate.update(ITSupportQueryUtil.DELETE_SUPPORT, supportId);
			isDeleted = true;

			UserLog userLog = userlogDao.userLogForDelete(ITSupportBean, ITSupportBean.getTicketNumber(), userDetails.getUserId());

		} catch (DataAccessException e) {
		}

		return isDeleted;
	}

	@Override
	public ITSupportResultBean getEdit(Integer supportId) {
		ITSupportBean bean = new ITSupportBean();
		ITSupportResultBean resultBean = new ITSupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			bean = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_SUPPORT_EDIT, new Object[] { supportId }, new BeanPropertyRowMapper<>(ITSupportBean.class));
			// bean.setIsAgent(userDetails.getIsVendor());
			resultBean.setSupportBean(bean);
			
			try {
				List<WorklogBean> worklogRows = jdbcTemplate.query(ITSupportQueryUtil.GET_WORKLOG, new Object[] { supportId }, new BeanPropertyRowMapper<>(WorklogBean.class));
				bean.setWorklogRows(worklogRows);
			} catch (Exception e) {}
			
			try {
				ITSupportRcaBean rcaForm = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_RCA, new Object[] { supportId }, new BeanPropertyRowMapper<>(ITSupportRcaBean.class));
				bean.setRcaForm(rcaForm);
			} catch (Exception e) {
				// No RCA captured yet for this ticket
			}
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		
		return resultBean;
	}

	@Override
	public ITSupportResultBean update(ITSupportBean ITSupportBean) throws Exception {
		Boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ITSupportBean oldData = new ITSupportBean();
		ITSupportResultBean bean = new ITSupportResultBean();
		List<String> lFilePathList = new ArrayList<>();
		String ticketNumber = ITSupportBean.getTicketNumber();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = "where support_id=" + ITSupportBean.getSupportId();

			// An edit must never wipe the status: keep whatever is already stored.
			if (ITSupportBean.getStatus() == null || ITSupportBean.getStatus().trim().isEmpty()) {
				String existingStatus = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_STATUS_BY_ID,
						new Object[] { ITSupportBean.getSupportId() }, String.class);
				ITSupportBean.setStatus(existingStatus == null || existingStatus.trim().isEmpty() ? "Open" : existingStatus);
			}

			if (ITSupportBean.getStatus().equals("Closed")) {
				query = ",closed_time=now()" + query;
			}

			if (ITSupportBean.getStatus().equals("Waiting for User Confirmation")) {
				query = ",wfuc_time=now(),wfuc_assign_person=" + ITSupportBean.getAssignedTo() + query;
			}

			if (ITSupportBean.getStatus().equals("Waiting for Approval")) {
				query = ",waiting_for_approval=now(),waiting_for_approval_person=" + ITSupportBean.getAssignedTo() + query;
			}

			if (ITSupportBean.getStatus().equals("Waiting for Clarification")) {
				query = ",waiting_for_clarification=now(),waiting_for_clarification_person=" + ITSupportBean.getAssignedTo() + query;
			}

			oldData = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_MAIL_DETAILS, new Object[] { ITSupportBean.getSupportId() }, new BeanPropertyRowMapper<>(ITSupportBean.class));

			// Strip the " - <name>" suffix that the edit query attaches (concat
			// produces "M001 - JOHN", or " - " when both sides are null/missing).
			// Use limit=2 so trailing empties aren't dropped, then null/length-check
			// before indexing — fixes ArrayIndexOutOfBoundsException on " - ".
			String _rb = ITSupportBean.getRaisedBy();
			if (_rb != null && _rb.contains(" - ")) {
				String[] raiseBy = _rb.split(" - ", 2);
				if (raiseBy.length > 0 && raiseBy[0] != null && !raiseBy[0].trim().isEmpty()) {
					ITSupportBean.setRaisedBy(raiseBy[0].trim());
				} else if (raiseBy.length > 1 && raiseBy[1] != null && !raiseBy[1].trim().isEmpty()) {
					// id-side was empty (e.g. " - JOHN"); fall back to whatever
					// non-empty token we have so the update doesn't insert ' - '
					ITSupportBean.setRaisedBy(raiseBy[1].trim());
				} else {
					ITSupportBean.setRaisedBy("");
				}
			}
			jdbcTemplate.update(ITSupportQueryUtil.UPDATE + query, ITSupportBean.getIssueType(), ITSupportBean.getModeofReq(), ITSupportBean.getSubject(), ITSupportBean.getDescription(), ITSupportBean.getRaisedBy(), ITSupportBean.getAssignedTo(), ITSupportBean.getAssignedToSupportTeam(), ITSupportBean.getStatus(), ITSupportBean.getRemarks(), ITSupportBean.getIssueFlag(), ITSupportBean.getTimelineDateComplete(), ITSupportBean.getModule(), ITSupportBean.getModuleHead(), ITSupportBean.getRegionalHead(), ITSupportBean.getCsaLogo(), userDetails.getUserId(),
					ITSupportBean.getAddCCEmails());
			if (userDetails.getUserId().equalsIgnoreCase("M001")) {
				jdbcTemplate.update(ITSupportQueryUtil.UPDATE_TIME_TAKEN, ITSupportBean.getTimeTakenDays(), ITSupportBean.getTimeTakenHours(), ITSupportBean.getSupportId());
				jdbcTemplate.update(ITSupportQueryUtil.DELETE_WORKLOG, ITSupportBean.getSupportId());
				if (ITSupportBean.getWorklogRows() != null) {
					int srno = 1;
					for (WorklogBean wl : ITSupportBean.getWorklogRows()) {
						jdbcTemplate.update(ITSupportQueryUtil.INSERT_WORKLOG, ITSupportBean.getSupportId(), srno++, wl.getWorkDate(), wl.getDeveloper(), wl.getTaskDescription(), wl.getWorkDays(), wl.getWorkHours(), userDetails.getUserId());
					}
				}
				// RCA form (Technical Issue / Waiting for User Confirmation) - upsert
				persistRca(jdbcTemplate, ITSupportBean, userDetails.getUserId());
			}

			String regionalName = "";
			if (!ITSupportBean.getRegionalHead().equals("") && !ITSupportBean.getRegionalHead().equals(null)) {
				regionalName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_REGINAL_NAME, new Object[] { ITSupportBean.getRegionalHead() }, String.class);
			}

			String assignedName = "";
			if (!ITSupportBean.getAssignedTo().equals("") && !ITSupportBean.getAssignedTo().equals(null)) {
				assignedName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_SUPPORT_NAME, new Object[] { ITSupportBean.getAssignedTo() }, String.class);
			}
			
			String assignedSupportUserName = "";
			if (!ITSupportBean.getAssignedToSupportTeam().equals("") && !ITSupportBean.getAssignedToSupportTeam().equals(null)) {
				assignedSupportUserName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_SUPPORT_USER_TEAM, new Object[] { ITSupportBean.getAssignedToSupportTeam() }, String.class);
			}
			
			String raisedByUserName = "";
			if (!ITSupportBean.getRaisedBy().equals("") && !ITSupportBean.getRaisedBy().equals(null)) {
				raisedByUserName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_REGINAL_NAME, new Object[] { ITSupportBean.getRaisedBy() }, String.class);
			}

			String moduleName = "";
			if (!ITSupportBean.getModule().equals("") && !ITSupportBean.getModule().equals(null)) {
				moduleName = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_MODULE_HEAD_NAME, new Object[] { ITSupportBean.getModule() }, String.class);
			}

			// isSuccess = true;
			// bean.setSuccess(true);

			if ((!oldData.getAssignedToID().equals(ITSupportBean.getAssignedToID())) || (!oldData.getAssignedToSupportTeam().equals(ITSupportBean.getAssignedToSupportTeam())) || !(oldData.getStatus().equals(ITSupportBean.getStatus()))) {

				String assignedToMailId = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_MAILID, new Object[] { ITSupportBean.getAssignedTo() }, String.class);

				String assignedToSupportTeamMailId = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_SUPPORT_MAILID, new Object[] { ITSupportBean.getAssignedToSupportTeam() }, String.class);

				Email email1 = new Email();
				StringBuffer sbq = new StringBuffer();

				if (ITSupportBean.getStatus().equals("Closed")) {
					email1.setSubject(userDetails.getUsername() + " - " + userDetails.getUserId() + " Closed Ticket " + " - " + ITSupportBean.getTicketNumber());
				} else if (!ITSupportBean.getStatus().equals("Closed")) {
					email1.setSubject(userDetails.getUsername() + " - " + userDetails.getUserId() + " Updated Ticket " + " - " + ITSupportBean.getTicketNumber() + " - " + ITSupportBean.getStatus()+ " - " + ITSupportBean.getModeofReq()+ " - " + ITSupportBean.getSubject() + " ( " + ITSupportBean.getIssueType() + " )");

				}

				String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";

				boolean isClosed = "Closed".equalsIgnoreCase(ITSupportBean.getStatus());
				String headerBadge = isClosed ? "&#10003; TICKET CLOSED" : "&#128221; TICKET UPDATED";
				String headerTagline = isClosed
						? "This IT support ticket has been resolved and marked as closed."
						: "The status or details of this IT support ticket have been updated.";

				sbq.append(emailOpen(isClosed ? "Ticket Closed" : "Ticket Updated"));

				// Header
				sbq.append("<tr><td bgcolor='#1e2a4a' style='background:#1e2a4a;background:linear-gradient(135deg,#1e2a4a 0%,#2c3e67 50%,#3b5998 100%);padding:28px 32px;color:#ffffff;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
				sbq.append("<tr>");
				sbq.append("<td>");
				sbq.append("<div style='display:inline-block;background:rgba(255,255,255,0.18);padding:4px 12px;border-radius:14px;font-size:10.5px;font-weight:700;letter-spacing:1.2px;text-transform:uppercase;'>" + headerBadge + "</div>");
				sbq.append("<div style='font-size:24px;font-weight:800;letter-spacing:-0.3px;margin:10px 0 4px 0;'>" + safe(ITSupportBean.getSubject()) + "</div>");
				sbq.append("<div style='font-size:13px;opacity:0.85;'>" + headerTagline + "</div>");
				sbq.append("</td>");
				sbq.append("<td align='right' valign='top' style='min-width:140px;'>");
				sbq.append("<div style='background:rgba(255,255,255,0.15);border:1px solid rgba(255,255,255,0.2);padding:10px 14px;border-radius:10px;text-align:center;'>");
				sbq.append("<div style='font-size:10px;opacity:0.85;letter-spacing:1.2px;font-weight:700;text-transform:uppercase;'>Ticket #</div>");
				sbq.append("<div style='font-size:16px;font-weight:800;margin-top:2px;'>" + ITSupportBean.getTicketNumber() + "</div>");
				sbq.append("</div>");
				sbq.append("</td>");
				sbq.append("</tr></table>");
				sbq.append("</td></tr>");

				// Updated-by banner
				sbq.append("<tr><td style='padding:22px 32px 4px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='background:#f3f6fb;border-radius:10px;'>");
				sbq.append("<tr><td style='padding:0;background:#6c7fd8;width:5px;'></td>");
				sbq.append("<td style='padding:12px 18px;font-size:13px;color:#2c3e67;'>");
				sbq.append("<div style='font-size:10.5px;font-weight:700;color:#6c7fd8;text-transform:uppercase;letter-spacing:1px;margin-bottom:4px;'>Updated By</div>");
				sbq.append("<div style='font-weight:600;'>" + userDetails.getUsername() + " <span style='color:#8a94a8;font-weight:500;'>(" + userDetails.getUserId() + ")</span></div>");
				sbq.append("</td></tr></table></td></tr>");

				// Summary row
				sbq.append("<tr><td style='padding:14px 32px 4px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
				sbq.append("<tr>");
				sbq.append(emailSummaryCell("&#128100;", "RAISED BY", ITSupportBean.getRaisedBy() + " - " + raisedByUserName, "#6c7fd8", false));
				sbq.append(emailSummaryCell("&#128197;", "DATE", ITSupportBean.getRequestDate(), "#11998e", false));
				sbq.append(emailSummaryStatusCell("&#128200;", "STATUS", ITSupportBean.getStatus()));
				sbq.append("</tr></table></td></tr>");

				// Details
				sbq.append(emailSectionTitle("Ticket Details", "&#128196;"));
				sbq.append("<tr><td style='padding:0 32px 8px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='border-collapse:separate;border-spacing:0;border:1px solid #e6ecf4;border-radius:10px;overflow:hidden;'>");
				sbq.append(emailRow("Module", moduleName, true));
				sbq.append(emailRow("Module Head", ITSupportBean.getModuleHead(), false));
				sbq.append(emailRow("Issue Type", ITSupportBean.getIssueType(), true));
				sbq.append(emailRow("Ticket Type", ITSupportBean.getModeofReq(), false));
				sbq.append(emailRow("Timeline Date of Completion", ITSupportBean.getTimelineDateComplete(), true));
				sbq.append(emailRow("Assigned Super User", assignedName, false));
				sbq.append(emailRow("Assigned Support User", assignedSupportUserName, true));
				sbq.append("</table></td></tr>");

				// Description
				sbq.append(emailSectionTitle("Description", "&#128221;"));
				sbq.append("<tr><td style='padding:0 32px 8px 32px;'>");
				sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='background:#ffffff;border:1px solid #e6ecf4;border-radius:10px;'>");
				sbq.append("<tr><td style='padding:0;background:#1171ef;width:5px;'></td>");
				sbq.append("<td style='padding:18px 20px;font-size:13.5px;line-height:1.7;color:#2c3e67;'>");
				sbq.append(ITSupportBean.getDescription() != null && !ITSupportBean.getDescription().trim().isEmpty()
						? ITSupportBean.getDescription()
						: "<em style='color:#8a94a8;'>No description provided.</em>");
				sbq.append("</td></tr></table></td></tr>");

				// Remarks
				if (ITSupportBean.getRemarks() != null && !ITSupportBean.getRemarks().trim().isEmpty()) {
					sbq.append(emailSectionTitle("Remarks", "&#128172;"));
					sbq.append("<tr><td style='padding:0 32px 8px 32px;'>");
					sbq.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' style='background:#fffbeb;border:1px solid #f0df9a;border-radius:10px;'>");
					sbq.append("<tr><td style='padding:0;background:#e67e22;width:5px;'></td>");
					sbq.append("<td style='padding:14px 20px;font-size:13px;line-height:1.65;color:#2c3e67;'>");
					sbq.append(ITSupportBean.getRemarks());
					sbq.append("</td></tr></table></td></tr>");
				}

				sbq.append(emailFooter(logoImage));
				sbq.append(emailClose());
				String from = "appinfo@marsaocean.com";
				String headMail = ITSupportBean.getModuleHeadMailId();
				// String headMail = "anbarasan@paragondynamics.in";

				
				String toMail = userDetails.getEmail() + "," + oldData.getUserMailID() + "," + assignedToMailId + "," + assignedToSupportTeamMailId;
				String addCC = "appsupport@marsaocean.com,kausalya@marsagrp.com,sgopes@gmail.com";
				// String toMail = "aarasan67@gmail.com";

				if(moduleName.equals("FINANCE")) {
					addCC = addCC+ "," +"sheena@marsaocean.com";
				}
				if(moduleName.equals("MASTER") || moduleName.equals("COMMERCIAL") ||  moduleName.equals("SALES") || moduleName.equals("MIS") || moduleName.equals("EDI")) {
					addCC = addCC+ "," +"Makhdoom@marsaocean.com";
				}
				if(moduleName.equals("OPERATIONS")) {
					addCC = addCC+ "," +"anoop@marsaocean.com";
				}
				/*if(moduleName.equals("COMMERCIAL")) {
					addCC = addCC+ "," +"appsupport@marsaocean.com";
				}*/
				if (ITSupportBean.getAddCCEmails() != null && !ITSupportBean.getAddCCEmails().isEmpty()) {
					addCC = addCC+ "," +ITSupportBean.getAddCCEmails();
				}
				
				if (assignedToMailId != null && !assignedToMailId.isEmpty()) {
					toMail = toMail + "," + assignedToMailId;
				}
				
				if (ITSupportBean.getStatus().equalsIgnoreCase("Waiting for User Confirmation")) {
					if (oldData.getRaisedBymailId() != null) {
						if (oldData.getRaisedBymailId() != "") {
							toMail = toMail + "," + oldData.getRaisedBymailId();
							// toMail = "aarasan67@gmail.com";
						}
					}
				}

				if (ITSupportBean.getStatus().equalsIgnoreCase("Waiting for Approval")) {
					if (oldData.getRaisedBymailId() != null) {
						if (oldData.getRaisedBymailId() != "") {
							toMail = toMail + "," + oldData.getRaisedBymailId();
							// toMail = "aarasan67@gmail.com";
						}
					}
				}

				if (ITSupportBean.getStatus().equalsIgnoreCase("Waiting for Clarification")) {
					if (oldData.getRaisedBymailId() != null) {
						if (oldData.getRaisedBymailId() != "") {
							toMail = toMail + "," + oldData.getRaisedBymailId();
							// toMail = "aarasan67@gmail.com";
						}
					}
				}

				// ccMail = ccMail + "," + headMail;
				String bccMail = "marsafeeders@gmail.com";

				
				// Use a Set to remove duplicates
		        String[] toArray = toMail.split(",");
		        Set<String> toSet = new HashSet<>();
		        for (String email : toArray) {
		            toSet.add(email.trim()); // trim() removes any extra spaces
		        }
		        // Convert the Set back to an array
		        String[] to = toSet.toArray(new String[0]);
				email1.setToEmailAddress(to);

				// Use a Set to remove duplicates
		        String[] ccArray = addCC.split(",");
		        Set<String> ccSet = new HashSet<>();
		        for (String email : ccArray) {
		        	ccSet.add(email.trim()); // trim() removes any extra spaces
		        }
		        // Convert the Set back to an array
		        String[] cc = ccSet.toArray(new String[0]);
				email1.setCcEmailAddress(cc);

				// Use a Set to remove duplicates
		        String[] bccArray = bccMail.split(",");
		        Set<String> bccSet = new HashSet<>();
		        for (String email : bccArray) {
		        	bccSet.add(email.trim()); // trim() removes any extra spaces
		        }
		        // Convert the Set back to an array
		        String[] bcc = bccSet.toArray(new String[0]);
				email1.setBccEmailAddress(bcc);
				
				email1.setFromEmailAddress(from);
				email1.setBodyHtml(sbq.toString());
				// System.out.println("sendingMail");
				email1.setBodyText(sbq.toString());

				String itSupportAttach = ITSupportBean.getCsaLogo();
				String[] supportAttachArr = itSupportAttach.split(",");
				ArrayList<String> attachArr = new ArrayList<>();

				for (String fileName : supportAttachArr) {
					String supportFile = fileName;
					String attach = "";

					if (!supportFile.equals("") && !supportFile.equals(null)) {

						attach = getFilePropertyUrl + "/" + supportFile;

						System.out.println(attach);
						attachArr.add(attach);
					}
				}

				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							MailUtility.sendMailMultipleAttachments(email1, attachArr);
							String msg = "";
							System.out.println("SENDING IT SUPPORT MAIL");
							insertMailLog(ITSupportBean, email1, itSupportAttach,attachArr, ticketNumber,msg );
						} catch (MessagingException e) {
							e.printStackTrace();
							String error = ExceptionUtils.getRootCauseMessage(e);
							insertMailLog(ITSupportBean, email1, itSupportAttach,attachArr,ticketNumber,"mail failed", error);
						}
					}
				}).start();

			}
			isSuccess = true;
			bean.setSuccess(true);

			UserLog userLog = userlogDao.userLogForUpdate(oldData, ITSupportBean, ITSupportBean.getTicketNumber(), userDetails.getUserId());

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in Update :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getRaisedByList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportSelectivityBean> raisedByList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			raisedByList = jdbcTemplate.query(ITSupportQueryUtil.GET_RAISED_BY, new BeanPropertyRowMapper<>(ITSupportSelectivityBean.class));
			bean.setRaisedByList(raisedByList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_RAISED_BY :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean WaitUserConfirmCountList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		Boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int wfsc = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_WAITUSERCONFIRMATON_COUNT, new Object[] { userDetails.getUserId() }, Integer.class);
			bean.setWaitUserConfirmCount(wfsc);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_WAITUSERCONFIRMATON_COUNT :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getModulesList(boolean editflag) throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportSelectivityBean> modulesList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			// if(editflag == true) {

			modulesList = jdbcTemplate.query(ITSupportQueryUtil.GET_MODULE_LIST_EDIT, new BeanPropertyRowMapper<>(ITSupportSelectivityBean.class));

			// }else {
			// modulesList =
			// jdbcTemplate.query(ITSupportQueryUtil.GET_MODULE_LIST,
			// new
			// BeanPropertyRowMapper<ITSupportSelectivityBean>(ITSupportSelectivityBean.class));
			// }
			bean.setModulesList(modulesList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_MODULE_LIST :" + e.getMessage());
		}
		return bean;
	}
	
	@Override
	public ITSupportResultBean getEmployeeMasterList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportSelectivityBean> supportTeamUserList = new ArrayList<>();
		Boolean isSuccess = false;
		try {			
			supportTeamUserList = jdbcTemplate.query(ITSupportQueryUtil.GET_EMPLOYEE_MASTER_LIST_ALL,
					new BeanPropertyRowMapper<>(ITSupportSelectivityBean.class));
			bean.setEmployeeMasterList(supportTeamUserList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_TEAM_USERS :" + e.getMessage());
		}
		return bean;
	}
	
	@Override
	public ITSupportResultBean getSupportTeamUsersList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> supportTeamUserList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			
			supportTeamUserList = jdbcTemplate.query(ITSupportQueryUtil.GET_SUPPORT_TEAM_USERS_LIST_ALL,
					new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setSupportTeamUserList(supportTeamUserList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_TEAM_USERS :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getSupportTeamListNMUSer() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> teamListNM = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			
			teamListNM = jdbcTemplate.query(ITSupportQueryUtil.GET_SUPPORT_TEAM_NM_USER,
					new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setTeamListNM(teamListNM);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SUPPORT_TEAM :" + e.getMessage());
		}
		return bean;
	}
	
	@Override
	public ITSupportResultBean getModuleHeads(String moduleHead) throws Exception {
		ITSupportResultBean result = new ITSupportResultBean();
		ITSupportBean bean = new ITSupportBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			// Use query() instead of queryForObject() to gracefully handle the case
			// where the selected module has no head configured (zero rows would
			// otherwise throw EmptyResultDataAccessException).
			List<ITSupportBean> rows = jdbcTemplate.query(
					ITSupportQueryUtil.GET_MODULE_HEADS_LIST,
					new Object[] { moduleHead },
					new BeanPropertyRowMapper<>(ITSupportBean.class));

			if (rows != null && !rows.isEmpty()) {
				bean = rows.get(0);
				result.setMessage("Fetched module head successfully");
			} else {
				// No module head configured — return an empty bean so the UI
				// can render without a server error.
				result.setMessage("No module head configured for module: " + moduleHead);
			}

			result.setModulesHeads(bean);
			result.setSuccess(true);

		} catch (DataAccessException e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error in GET_MODULE_HEADS: " + e.getMessage());
		}
		return result;
	}

	@Override
	public ITSupportResultBean getSearchList(ITSupportBean ITSupportBean) throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> supportList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		Boolean isSuccess = false;
		int assignedCount = 0;
		int agendaCount = 0;
		int closedCount = 0;
		int completeCount = 0;
		int pendingCount = 0;
		int pendingWithUserCount = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String WhereContition = "";
			String WhereContitionTotalCount = "";
			if (ITSupportBean.getFromDate() !=null && !ITSupportBean.getFromDate().isEmpty() && ITSupportBean.getToDate() !=null && !ITSupportBean.getToDate().isEmpty()) {
				WhereContition = " and s.request_date between to_date('" + ITSupportBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + ITSupportBean.getToDate() + "','dd/mm/yyyy') ";
				WhereContitionTotalCount = " and s.request_date between to_date('" + ITSupportBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + ITSupportBean.getToDate() + "','dd/mm/yyyy') ";
			}
			if (ITSupportBean.getStatus() != null && !ITSupportBean.getStatus().isEmpty()) {
				if ((userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022")  || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) && ITSupportBean.getStatus().equals("Not Closed")) {
					WhereContition = WhereContition + " and s.status in ('Preliminary Analysis','Work InProgress')";
				} else {
					WhereContition = WhereContition + " and s.status = '" + ITSupportBean.getStatus() + "'";
				}
			}
			if (ITSupportBean.getRaisedBy() != null && !ITSupportBean.getRaisedBy().isEmpty()) {
				WhereContition = WhereContition + " and s.raised_by = '" + ITSupportBean.getRaisedBy() + "'";
				WhereContitionTotalCount = WhereContitionTotalCount + " and s.raised_by = '" + ITSupportBean.getRaisedBy() + "'";

			}
			String WhereContitionvendor = "";

			// if (userDetails.getIsVendor().equalsIgnoreCase("Y")) {
			// WhereContitionvendor = WhereContitionvendor + " and created_by =
			// '" + userDetails.getUserId() + "' or (select user_id from
			// user_master where user_ref_id_emp =regionalhead) = '" +
			// userDetails.getUserId() + "' or (select user_id from support_team
			// where support_team_id = assigned_to::int)= '" +
			// userDetails.getUserId() + "' or module = ANY (
			// string_to_array((select string_agg(module_code,',') from
			// module_head where '" + userDetails.getUserId()
			// + "' = ANY(string_to_array(user_id, ','))), ',')) or (select
			// user_id from support_team where support_team_id =
			// super_user::int)= '" + userDetails.getUserId() + "'";
			//
			// } else {
			// WhereContitionvendor = " ";
			// }

			supportList = jdbcTemplate.query(ITSupportQueryUtil.GET_SEARCH_LIST + WhereContition + WhereContitionvendor + " order by support_id desc,request_date desc",
					new BeanPropertyRowMapper<>(ITSupportBean.class));
			
			bean.setSupportList(supportList);

			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				assignedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_COUNT_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				assignedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_COUNT + WhereContitionTotalCount, Integer.class,
						userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				agendaCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_AGENDA_COUNT_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				agendaCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_AGENDA_COUNT + WhereContitionTotalCount, Integer.class, userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				closedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_CLOSED_COUNT_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				closedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_CLOSED_COUNT + WhereContitionTotalCount, Integer.class, userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				pendingCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_SUPPORT_LIST_ADMIN + WhereContitionTotalCount,
						Integer.class);
			} else {
				pendingCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_SUPPORT_LIST + WhereContitionTotalCount, Integer.class,
						userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				pendingWithUserCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_USER_LIST_ADMIN + WhereContitionTotalCount,
						Integer.class);
			} else {
				pendingWithUserCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_USER_LIST + WhereContitionTotalCount,
						Integer.class, userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("M022")  || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				completeCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_COMPLETED_LIST_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				completeCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_COMPLETED_LIST + WhereContitionTotalCount, Integer.class,
						userDetails.getUserId());
			}
			bean.setAssignedCount(assignedCount);
			bean.setAgendaCount(agendaCount);
			bean.setClosedCount(closedCount);
			bean.setCompletedCount(completeCount);
			bean.setPendingCount(pendingCount);
			bean.setPendingWithUserCount(pendingWithUserCount);
			
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SEARCH_LIST :" + e.getMessage());
		}
		return bean;
	}
	

	@Override
	public ITSupportResultBean getSearchListBasedUser(ITSupportBean ITSupportBean) throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> supportList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		Boolean isSuccess = false;
		int assignedCount = 0;
		int agendaCount = 0;
		int closedCount = 0;
		int completeCount = 0;
		int pendingCount = 0;
		int pendingWithUserCount = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String WhereContition = "";
			String WhereContitionTotalCount = "";
			if (ITSupportBean.getFromDate() != null && !ITSupportBean.getFromDate().isEmpty()
					&& ITSupportBean.getToDate() != null && !ITSupportBean.getToDate().isEmpty()) {
				WhereContition = " and s.request_date between to_date('" + ITSupportBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + ITSupportBean.getToDate() + "','dd/mm/yyyy') ";
				WhereContitionTotalCount = " and s.request_date between to_date('" + ITSupportBean.getFromDate() + "','dd/mm/yyyy') and to_date('" + ITSupportBean.getToDate() + "','dd/mm/yyyy') ";
			}
			if (ITSupportBean.getStatus() != null && !ITSupportBean.getStatus().isEmpty()) {
				if (userDetails.getUserId().equals("M001") && ITSupportBean.getStatus().equals("Not Closed")) {
					WhereContition = WhereContition + " and s.status in ('Preliminary Analysis','Work InProgress')";
				} else {
					WhereContition = WhereContition + " and s.status = '" + ITSupportBean.getStatus() + "'";
				}
			}
			if (ITSupportBean.getRaisedBy() != null && !ITSupportBean.getRaisedBy().isEmpty()) {
				WhereContition = WhereContition + " and s.raised_by = '" + ITSupportBean.getRaisedBy() + "'";
				WhereContitionTotalCount = WhereContitionTotalCount + " and s.raised_by = '" + ITSupportBean.getRaisedBy() + "'";
			}
			String WhereContitionvendor = "";

			// if (userDetails.getIsVendor().equalsIgnoreCase("Y")) {
			// WhereContitionvendor = WhereContitionvendor + " and created_by =
			// '" + userDetails.getUserId() + "' or (select user_id from
			// user_master where user_ref_id_emp =regionalhead) = '" +
			// userDetails.getUserId() + "' or (select user_id from support_team
			// where support_team_id = assigned_to::int)= '" +
			// userDetails.getUserId() + "' or module = ANY (
			// string_to_array((select string_agg(module_code,',') from
			// module_head where '" + userDetails.getUserId()
			// + "' = ANY(string_to_array(user_id, ','))), ',')) or (select
			// user_id from support_team where support_team_id =
			// super_user::int)= '" + userDetails.getUserId() + "'";
			//
			// } else {
			// WhereContitionvendor = " ";
			// }

			supportList = jdbcTemplate.query(ITSupportQueryUtil.GET_SEARCH_LIST_BASED_ON_USER + WhereContition + WhereContitionvendor + " order by support_id desc,request_date desc",
					new Object[] { userDetails.getUserId(), userDetails.getUserId(), userDetails.getUserId(), userDetails.getUserId() }, new BeanPropertyRowMapper<>(ITSupportBean.class));

			bean.setSupportList(supportList);

			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				assignedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_COUNT_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				assignedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_COUNT + WhereContitionTotalCount, Integer.class,
						userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				agendaCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_AGENDA_COUNT_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				agendaCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_AGENDA_COUNT + WhereContitionTotalCount, Integer.class, userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				closedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_CLOSED_COUNT_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				closedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_CLOSED_COUNT + WhereContitionTotalCount, Integer.class, userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				completeCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_COMPLETED_LIST_ADMIN + WhereContitionTotalCount, Integer.class);
			} else {
				completeCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_COMPLETED_LIST + WhereContitionTotalCount, Integer.class,
						userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				pendingCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_SUPPORT_LIST_ADMIN + WhereContitionTotalCount,
						Integer.class);
			} else {
				pendingCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_SUPPORT_LIST + WhereContitionTotalCount, Integer.class,
						userDetails.getUserId());
			}
			if (userDetails.getUserId().equals("M001") || userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E1385")) {
				pendingWithUserCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_USER_LIST_ADMIN + WhereContitionTotalCount,
						Integer.class);
			} else {
				pendingWithUserCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_USER_LIST + WhereContitionTotalCount,
						Integer.class, userDetails.getUserId());
			}
			bean.setAssignedCount(assignedCount);
			bean.setAgendaCount(agendaCount);
			bean.setClosedCount(closedCount);
			bean.setCompletedCount(completeCount);
			bean.setPendingCount(pendingCount);
			bean.setPendingWithUserCount(pendingWithUserCount);
			
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_SEARCH_LIST :" + e.getMessage());
		}
		return bean;
	}


	@Override
	public ITSupportResultBean getCompletedList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		Boolean isSuccess = false;
		int completeCount = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String UserId = userDetails.getUserId();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (UserId.equals("M001") || UserId.equals("E046") || UserId.equals("E1385")) {
				completeCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_COMPLETED_LIST_ADMIN, Integer.class);
			} else {
				completeCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_COMPLETED_LIST, Integer.class,
						UserId);
			}
			bean.setCompletedCount(completeCount);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_COMPLETED_LIST :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getPendingList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		Boolean isSuccess = false;
		int pendingCount = 0;
		int pendingWithUserCount = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String UserId = userDetails.getUserId();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (UserId.equals("M001") || UserId.equals("E046") || UserId.equals("E1385")) {
				pendingCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_SUPPORT_LIST_ADMIN,
						Integer.class);
			} else {
				pendingCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_SUPPORT_LIST, Integer.class,
						UserId);
			}
			bean.setPendingCount(pendingCount);
			if (UserId.equals("M001") || UserId.equals("E046") || UserId.equals("E1385")) {
				pendingWithUserCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_USER_LIST_ADMIN,
						Integer.class);
			} else {
				pendingWithUserCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_PENDING_USER_LIST,
						Integer.class, UserId);
			}
			bean.setPendingWithUserCount(pendingWithUserCount);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_PENDING_LIST :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getAssginedList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		Boolean isSuccess = false;
		int assignedCount = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String UserId = userDetails.getUserId();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (UserId.equals("M001") || UserId.equals("E046") || UserId.equals("E1385")) {
				assignedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_COUNT_ADMIN, Integer.class);
			} else {
				assignedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_ASSIGNED_COUNT, Integer.class,
						UserId);
			}
			bean.setAssignedCount(assignedCount);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_ASSIGNED_COUNT :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getAgendaList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		Boolean isSuccess = false;
		int agendaCount = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String UserId = userDetails.getUserId();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (UserId.equals("M001") || UserId.equals("E046") || UserId.equals("E1385")) {
				agendaCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_AGENDA_COUNT_ADMIN, Integer.class);
			} else {
				agendaCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_AGENDA_COUNT, Integer.class, UserId);
			}
			bean.setAgendaCount(agendaCount);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_AGENDA_COUNT :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getClosedList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		Boolean isSuccess = false;
		int closedCount = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String UserId = userDetails.getUserId();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (UserId.equals("M001") || UserId.equals("E046") || UserId.equals("E1385")) {
				closedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_CLOSED_COUNT_ADMIN, Integer.class);
			} else {
				closedCount = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_CLOSED_COUNT, Integer.class, UserId);
			}
			bean.setClosedCount(closedCount);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_CLOSED_COUNT :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getitSupportToday() {

		ITSupportResultBean resultBean = new ITSupportResultBean();

		List<ITSupportBean> itSupportToday = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			itSupportToday = jdbcTemplate.query("select * from it_support_todat_list()", new BeanPropertyRowMapper<>(ITSupportBean.class));

			resultBean.setItSupportToday(itSupportToday);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return resultBean;
	}

	@Override
	public ITSupportResultBean getitSupportWaiting() {

		ITSupportResultBean resultBean = new ITSupportResultBean();

		List<ITSupportBean> itSupportToday = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			itSupportToday = jdbcTemplate.query("select * from it_support_waiting_list()", new BeanPropertyRowMapper<>(ITSupportBean.class));

			resultBean.setItSupportWaiting(itSupportToday);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return resultBean;
	}

	@Override
	public ITSupportResultBean getglobalInventory() {

		ITSupportResultBean resultBean = new ITSupportResultBean();

		List<ITSupportBean> globalinventory = new ArrayList();
		List<ITSupportBean> containerList = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			globalinventory = jdbcTemplate.query("select * from global_inventory()", new BeanPropertyRowMapper<>(ITSupportBean.class));
			containerList = jdbcTemplate.query("select * from inventory_varience_container_list()", new BeanPropertyRowMapper<>(ITSupportBean.class));

			resultBean.setGlobalinventory(globalinventory);
			resultBean.setContainerList(containerList);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return resultBean;
	}

	@Override
	public ITSupportResultBean getitSupportTwoDayBack() {

		ITSupportResultBean resultBean = new ITSupportResultBean();

		List<ITSupportBean> itSupportTwodays = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			itSupportTwodays = jdbcTemplate.query("select * from it_support_two_daysback_list()", new BeanPropertyRowMapper<>(ITSupportBean.class));

			resultBean.setItSupportTwodays(itSupportTwodays);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return resultBean;
	}

	@Override
	public ITSupportResultBean getitSupportYesterday() {

		ITSupportResultBean resultBean = new ITSupportResultBean();

		List<ITSupportBean> itSupportToday = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			itSupportToday = jdbcTemplate.query("select * from it_support_yesterday_list()", new BeanPropertyRowMapper<>(ITSupportBean.class));

			resultBean.setItSupportyesterday(itSupportToday);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return resultBean;
	}

	@Override
	public List<ITSupportBean> getsuperUserList(String userId) {
		List<ITSupportBean> teamList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			teamList = jdbcTemplate.query(ITSupportQueryUtil.GET_SUPERUSER_LIST, new BeanPropertyRowMapper<>(ITSupportBean.class));
			isSuccess = true;

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
		}
		return teamList;
	}

	@Override
	public ITSupportResultBean getsuperUserListount(String userId) {
		List<ITSupportBean> teamList = new ArrayList<>();
		ITSupportResultBean rsbean = new ITSupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// Integer Count = jdbcTemplate.queryForObject("select count(*) from
			// super_user where user_id = '" + userDetails.getUserId() + "' and
			// region = '" + userDetails.getUserregion() + "' ", Integer.class);
			// if (Count > 0) {
			// rsbean.setSuperUserFlag(true);
			// } else
			// rsbean.setSuperUserFlag(false);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rsbean;
	}

	@Override
	public ITSupportResultBean getsuperUserId(ITSupportBean iTSupportBean) {
		List<ITSupportBean> teamList = new ArrayList<>();
		ITSupportResultBean rsbean = new ITSupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		try {
			
			Integer Count = jdbcTemplate.queryForObject("select count(*) from super_user where  module_code = '"+iTSupportBean.getModule()+"' ",
					Integer.class);
		if(Count>0) {
		String id = jdbcTemplate.queryForObject("select user_id as id from super_user where  module_code = '"+iTSupportBean.getModule()+"' limit 1 ",
					String.class);
		
		if(!id.equalsIgnoreCase("")) {
			String supportid = jdbcTemplate.queryForObject("select support_team_id as id from support_team where  user_id ='"+id+"' ",
						String.class);
			
			rsbean.setSuperUser(supportid);
		}else
			rsbean.setSuperUser("0");
		}else {
			rsbean.setSuperUser("5");
		}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rsbean;
	}

	@Override
	public ITSupportResultBean uploadfileItSupport(MultipartFile file) {
		// TODO Auto-generated method stub
		ITSupportResultBean ResultBean = new ITSupportResultBean();

		String serverPath = getFileServerPath;
		String url = "";

		Calendar cal = Calendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat("_dd_MM_yyyy_HH_mm_ss");
		String strDate = sdf.format(cal.getTime());
		if (!file.isEmpty()) {
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				byte[] bytes = file.getBytes();
				String name = file.getOriginalFilename();
				
				// SANITIZE ORIGINAL FILE NAME
				 name = sanitizeFileName(name);
				
				int dot = name.lastIndexOf('.');
				String base = (dot == -1) ? name : name.substring(0, dot);
				String extension = (dot == -1) ? "" : name.substring(dot + 1);

				Date date = new Date();

				if (extension.equals("eml")) {
					base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + ".txt";
				} else {
					base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + "." + extension;
				}

				File dirCreatory = new File(getFilePropertyUrl);
				if (!dirCreatory.exists()) {
					dirCreatory.mkdir();
				}
				if (file.getSize() > 0) {
					File destinationFile = new File(getFilePropertyUrl + "/" + base);
					Files.write(file.getBytes(), destinationFile);
					// url = serverPath + File.separator + base;
					url = base;
					System.out.println("serverpath is" + serverPath);
					System.out.println("name" + url);
				}

				/*
				 * myName = "upload" + strDate; String localPath =
				 * getFilePropertyUrl; System.out.println(localPath); String
				 * name = file.getOriginalFilename(); int dot =
				 * name.lastIndexOf('.'); String base = (dot == -1) ? name :
				 * name.substring(0, dot); String extension = (dot == -1) ? "" :
				 * name.substring(dot + 1); File dir = new File(localPath);
				 * 
				 * Date date = new Date();
				 * 
				 * if (extension.equals("eml")) { base = base + "_" +
				 * date.getHours() + "_" + date.getMinutes() + "_" +
				 * date.getSeconds() + ".txt"; } else { base = base + "_" +
				 * date.getHours() + "_" + date.getMinutes() + "_" +
				 * date.getSeconds() + "." + extension; }
				 * 
				 * File serverFile = new File(dir.getAbsolutePath() +
				 * File.separator + base); BufferedOutputStream stream = new
				 * BufferedOutputStream(new FileOutputStream(serverFile));
				 * stream.write(bytes); stream.close();
				 * 
				 * serverPath = base;
				 */
				// serverPath = "/filePath/" + base;
				ResultBean.setImgPath(url);

				ResultBean.setSuccess(true);

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return ResultBean;
	}
	
	private String sanitizeFileName(String fileName) {
	    if (StringUtils.isBlank(fileName)) {
	        return "unnamed_file";
	    }

	    // Trim and replace spaces with underscore
	    String sanitized = fileName.trim().replaceAll("\\s+", "_");

	    // Replace special characters with underscore
	    sanitized = sanitized.replaceAll("[^a-zA-Z0-9._-]", "_");

	    // Remove multiple underscores
	    sanitized = sanitized.replaceAll("_+", "_");

	    // Remove leading/trailing underscores
	    sanitized = sanitized.replaceAll("^_+|_+$", "");

	    // Default fallback
	    if (StringUtils.isBlank(sanitized) || sanitized.equals(".")) {
	        return "unnamed_file";
	    }

	    return sanitized;
	}

	@Override
	public ITSupportResultBean getAssignedToList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportSelectivityBean> assignedToList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			
			assignedToList = jdbcTemplate.query(ITSupportQueryUtil.GET_ASSIGNEDTO_LIST,
					new BeanPropertyRowMapper<>(ITSupportSelectivityBean.class));
			bean.setAssignedToList(assignedToList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET_ASSIGNED_TO :" + e.getMessage());
		}
		return bean;
	}

	@Override
	public ITSupportResultBean getdiscription(Integer supportId) {
		ITSupportBean bean = new ITSupportBean();
		ITSupportResultBean resultBean = new ITSupportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			bean = jdbcTemplate.queryForObject(ITSupportQueryUtil.GET_DISCRIPTION, new Object[] { supportId }, new BeanPropertyRowMapper<>(ITSupportBean.class));
			// bean.setIsAgent(userDetails.getIsVendor());
			resultBean.setSupportBean(bean);
		} catch (DataAccessException e) {
		}
		return resultBean;
	}
	
	@Override
	public ITSupportResultBean getAdditionalCCMailList() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportSelectivityBean> additionalCCMailList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 
			additionalCCMailList = jdbcTemplate.query(ITSupportQueryUtil.GET_ADDITIONAL_CC_MAIL, new BeanPropertyRowMapper<>(ITSupportSelectivityBean.class));
 
			bean.setAdditionalCCMailList(additionalCCMailList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in ADDITIONAL_CC_MAIL :" + e.getMessage());
		}
		return bean;
	}
	
	@Override
	public ITSupportResultBean getissueTypeDetails() throws Exception {
		ITSupportResultBean bean = new ITSupportResultBean();
		List<ITSupportBean> issueTypeList = new ArrayList<>();
		Boolean isSuccess = false;
		try {
			
			issueTypeList = jdbcTemplate.query(ITSupportQueryUtil.GET_ISSUE_TYPE_DETAILS,
					new BeanPropertyRowMapper<>(ITSupportBean.class));
			bean.setIssueTypeDetailsList(issueTypeList);
			isSuccess = true;
			bean.setSuccess(true);
			bean.setMessage("Fetched List Successfully");

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
			bean.setMessage("Error in GET ISSUE TYPE DETAILS :" + e.getMessage());
		}
		return bean;
	}

	// ========== Email formatting helpers ==========
	private String safe(String v) {
		return (v == null || v.trim().isEmpty()) ? "-" : v;
	}

	private String emailOpen(String title) {
		StringBuilder sb = new StringBuilder();
		sb.append("<!doctype html><html><head><meta charset='utf-8'>");
		sb.append("<meta name='viewport' content='width=device-width,initial-scale=1'>");
		sb.append("<title>").append(title).append("</title></head>");
		sb.append("<body style='margin:0;padding:0;background:#eef2f8;font-family:Segoe UI,Tahoma,Arial,sans-serif;color:#2c3e67;'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%' bgcolor='#eef2f8' style='background:#eef2f8;padding:28px 0;'>");
		sb.append("<tr><td align='center'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='700' bgcolor='#ffffff' style='max-width:700px;background:#ffffff;border-radius:14px;overflow:hidden;box-shadow:0 10px 30px rgba(27,46,94,0.12);'>");
		return sb.toString();
	}

	private String emailClose() {
		return "</table></td></tr></table></body></html>";
	}

	private String emailFooter(String logoImage) {
		StringBuilder sb = new StringBuilder();
		sb.append("<tr><td style='padding:22px 32px;background:#f8fafc;border-top:1px solid #eef2f8;'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
		sb.append("<tr>");
		sb.append("<td style='font-size:11.5px;color:#8a94a8;line-height:1.6;'>");
		sb.append("<strong style='color:#2c3e67;'>Marsa IT Support System</strong><br>");
		sb.append("This is an automated notification. Please do not reply directly to this email.");
		sb.append("</td>");
		sb.append("<td align='right' valign='middle'><img style='width:90px;height:34px;' src='").append(logoImage).append("' alt='Marsa'></td>");
		sb.append("</tr></table></td></tr>");
		return sb.toString();
	}

	private String emailSectionTitle(String title, String icon) {
		StringBuilder sb = new StringBuilder();
		sb.append("<tr><td style='padding:18px 32px 10px 32px;'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0'>");
		sb.append("<tr>");
		sb.append("<td style='font-size:14px;color:#6c7fd8;padding-right:8px;'>").append(icon).append("</td>");
		sb.append("<td style='font-size:12px;font-weight:800;color:#2c3e67;text-transform:uppercase;letter-spacing:1.4px;'>").append(title).append("</td>");
		sb.append("</tr></table></td></tr>");
		return sb.toString();
	}

	private String emailSummaryCell(String icon, String label, String value, String accent, boolean last) {
		String borderRight = last ? "" : "border-right:1px solid #e6ecf4;";
		StringBuilder sb = new StringBuilder();
		sb.append("<td style='width:33.33%;padding:14px 16px;background:#f8fafc;border:1px solid #e6ecf4;border-radius:10px;vertical-align:top;'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
		sb.append("<tr>");
		sb.append("<td style='font-size:18px;color:").append(accent).append(";width:28px;vertical-align:top;padding-top:2px;'>").append(icon).append("</td>");
		sb.append("<td style='vertical-align:top;'>");
		sb.append("<div style='font-size:10px;font-weight:800;color:").append(accent).append(";text-transform:uppercase;letter-spacing:1.1px;margin-bottom:3px;'>").append(label).append("</div>");
		sb.append("<div style='font-size:13px;font-weight:700;color:#2c3e67;line-height:1.4;'>").append(safe(value)).append("</div>");
		sb.append("</td>");
		sb.append("</tr></table>");
		sb.append("</td>");
		sb.append("<td style='width:10px;'>&nbsp;</td>");
		return sb.toString();
	}

	private String emailSummaryPriorityCell(String icon, String label, String priority, String bg) {
		StringBuilder sb = new StringBuilder();
		sb.append("<td style='width:33.33%;padding:14px 16px;background:#f8fafc;border:1px solid #e6ecf4;border-radius:10px;vertical-align:top;'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
		sb.append("<tr>");
		sb.append("<td style='font-size:18px;color:").append(bg).append(";width:28px;vertical-align:top;padding-top:2px;'>").append(icon).append("</td>");
		sb.append("<td style='vertical-align:top;'>");
		sb.append("<div style='font-size:10px;font-weight:800;color:").append(bg).append(";text-transform:uppercase;letter-spacing:1.1px;margin-bottom:5px;'>").append(label).append("</div>");
		sb.append("<span style='display:inline-block;padding:4px 12px;border-radius:14px;font-size:11px;font-weight:800;letter-spacing:0.5px;color:#ffffff;background:").append(bg).append(";'>").append(priority).append("</span>");
		sb.append("</td>");
		sb.append("</tr></table>");
		sb.append("</td>");
		return sb.toString();
	}

	private String emailSummaryStatusCell(String icon, String label, String status) {
		String[] c = statusPalette(status);
		StringBuilder sb = new StringBuilder();
		sb.append("<td style='width:33.33%;padding:14px 16px;background:#f8fafc;border:1px solid #e6ecf4;border-radius:10px;vertical-align:top;'>");
		sb.append("<table role='presentation' cellpadding='0' cellspacing='0' border='0' width='100%'>");
		sb.append("<tr>");
		sb.append("<td style='font-size:18px;color:").append(c[1]).append(";width:28px;vertical-align:top;padding-top:2px;'>").append(icon).append("</td>");
		sb.append("<td style='vertical-align:top;'>");
		sb.append("<div style='font-size:10px;font-weight:800;color:").append(c[1]).append(";text-transform:uppercase;letter-spacing:1.1px;margin-bottom:5px;'>").append(label).append("</div>");
		sb.append("<span style='display:inline-block;padding:4px 12px;border-radius:14px;font-size:11px;font-weight:800;letter-spacing:0.5px;background:").append(c[0]).append(";color:").append(c[1]).append(";border:1px solid ").append(c[2]).append(";'>").append(safe(status)).append("</span>");
		sb.append("</td>");
		sb.append("</tr></table>");
		sb.append("</td>");
		return sb.toString();
	}

	private String emailRow(String label, String value, boolean shaded) {
		String bg = shaded ? "#f8fafc" : "#ffffff";
		String safeValue = (value == null || value.trim().isEmpty())
				? "<span style='color:#8a94a8;font-style:italic;'>-</span>" : value;
		StringBuilder sb = new StringBuilder();
		sb.append("<tr>");
		sb.append("<td style='width:34%;padding:11px 16px;background:").append(bg).append(";font-size:11px;color:#6c7fd8;font-weight:800;text-transform:uppercase;letter-spacing:0.8px;border-bottom:1px solid #eef2f8;vertical-align:top;'>").append(label).append("</td>");
		sb.append("<td style='padding:11px 16px;background:").append(bg).append(";font-size:13px;color:#2c3e67;font-weight:600;border-bottom:1px solid #eef2f8;vertical-align:top;'>").append(safeValue).append("</td>");
		sb.append("</tr>");
		return sb.toString();
	}

	private String emailStatusRow(String label, String status, boolean shaded) {
		String bg = shaded ? "#f8fafc" : "#ffffff";
		String[] c = statusPalette(status);
		String chip = "<span style='display:inline-block;padding:4px 12px;border-radius:12px;font-size:11px;font-weight:800;text-transform:uppercase;letter-spacing:0.4px;background:" + c[0] + ";color:" + c[1] + ";border:1px solid " + c[2] + ";'>" + (status != null ? status : "-") + "</span>";
		StringBuilder sb = new StringBuilder();
		sb.append("<tr>");
		sb.append("<td style='width:34%;padding:11px 16px;background:").append(bg).append(";font-size:11px;color:#6c7fd8;font-weight:800;text-transform:uppercase;letter-spacing:0.8px;vertical-align:top;'>").append(label).append("</td>");
		sb.append("<td style='padding:11px 16px;background:").append(bg).append(";vertical-align:top;'>").append(chip).append("</td>");
		sb.append("</tr>");
		return sb.toString();
	}

	private String[] statusPalette(String status) {
		// returns { bg, color, border }
		String bg = "#e0f2ff", color = "#0c5aa6", border = "#b6d9f6"; // default blue
		if (status != null) {
			String s = status.toLowerCase();
			if (s.contains("closed"))                  { bg = "#dcf7e5"; color = "#167934"; border = "#b7e0c2"; }
			else if (s.contains("reopened"))           { bg = "#fff3e0"; color = "#b0621e"; border = "#f5d4a3"; }
			else if (s.contains("progress")
					|| s.contains("work inprogress")
					|| s.contains("approved")
					|| s.contains("deployed"))         { bg = "#fff8dc"; color = "#8d6200"; border = "#f0df9a"; }
			else if (s.contains("waiting"))            { bg = "#ffe4e4"; color = "#b0221e"; border = "#f3c1c1"; }
			else if (s.contains("auto"))               { bg = "#f0e3fe"; color = "#6929c4"; border = "#d5bff9"; }
		}
		return new String[] { bg, color, border };
	}
	
	private void persistRca(JdbcTemplate jdbcTemplate, ITSupportBean ITSupportBean, String userId) {
		try {
			ITSupportRcaBean rca = ITSupportBean.getRcaForm();
			if (rca == null) {
				return;
			}
			Integer supportId = ITSupportBean.getSupportId();
			Integer existing = jdbcTemplate.queryForObject(ITSupportQueryUtil.RCA_EXISTS, new Object[] { supportId }, Integer.class);
			if (existing != null && existing > 0) {
				jdbcTemplate.update(ITSupportQueryUtil.UPDATE_RCA, rca.getTicketNumber(), rca.getRcaDate(),
						rca.getIssueReportedDate(), rca.getMode(), rca.getIssueDescription(), rca.getLastCommittedDeveloper(),
						rca.getLastCommittedDate(), rca.getRootCause(), rca.getIssueFixedBy(), rca.getIssueFixedDate(),
						rca.getEffortHours(), rca.getRepeatedIssue(), rca.getRecordsAffected(), rca.getFinancialImpactUsd(),
						rca.getFixApplied(), rca.getCapa(), rca.getTestCasesExecuted(), rca.getTestCasesAttached(),
						rca.getTesterName(), rca.getMovedTo(), rca.getReasonDirectProduction(), rca.getAttachment(), userId,
						supportId);
			} else {
				jdbcTemplate.update(ITSupportQueryUtil.INSERT_RCA, supportId, rca.getTicketNumber(), rca.getRcaDate(),
						rca.getIssueReportedDate(), rca.getMode(), rca.getIssueDescription(), rca.getLastCommittedDeveloper(),
						rca.getLastCommittedDate(), rca.getRootCause(), rca.getIssueFixedBy(), rca.getIssueFixedDate(),
						rca.getEffortHours(), rca.getRepeatedIssue(), rca.getRecordsAffected(), rca.getFinancialImpactUsd(),
						rca.getFixApplied(), rca.getCapa(), rca.getTestCasesExecuted(), rca.getTestCasesAttached(),
						rca.getTesterName(), rca.getMovedTo(), rca.getReasonDirectProduction(), rca.getAttachment(), userId);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
