package com.feedertech.commercial.bunkerRequest;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class BunkerRequestDAOImpl implements BunkerRequestDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerRequestDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	private String getquotationstatus(String request_id) throws SQLException {
		String bunkerquotationstatus = "select count(*) from bunker_quotation " + "where request_no = ? " + " AND APPROVED_BY IS NOT NULL";
		String status = "Not Arranged";
		int count = jdbcTemplate.queryForObject(bunkerquotationstatus, new Object[] { request_id }, Integer.class);
		if (count > 0) {
			status = "Arranged";
		}

		return status;

	}

	@Override
	public List<BunkerRequestBean> getBunkerRequestList() throws CustomException {
		// TODO Auto-generated method stub
		List bunkerList = new ArrayList();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String app = "";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.bunkerqueryList);
		for (Map row : rows) {
			BunkerRequestBean bean = new BunkerRequestBean();
			String requestno = (String) row.get("requestNo");
			bean.setRequestNo(requestno);
			bean.setRequestDate((String) row.get("requestDate"));
			bean.setVoyage((String) row.get("voyage"));
			bean.setRequiredDate((String) row.get("requiredDate"));
			bean.setPlaceofSupply((String) row.get("placeofSupply"));
			bean.setVesselPosition((String) row.get("vesselPosition"));
			bean.setAproveMail((String) row.get("aproveMail"));
			bean.setVessel((String) row.get("vessel_name"));
			String app_by = (String) row.get("bunkerApp");
			if (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(app_by)) && !app_by.isEmpty()) {
				// doSomething
				app = "Approve";
				// System.out.println("app_by" + app);
			} else {
				app = "Not Approve";
				// System.out.println("elseeeeeee" + app);
			}

			bean.setBunkerApp(app);

			try {
				// System.out.println("numberrr" + requestno);
				String status = getquotationstatus(requestno);
				// System.out.println("numberrrrrrrrrrrrrrrrrrrrrrrrrrrr" +
				// status);
				bean.setBunkerQuo(status);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			bunkerList.add(bean);
		}
		try {
			BunkerRequestBean beanLog = new BunkerRequestBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return bunkerList;
	}
	
	@Override
	public List<BunkerRequestBean> getBunkerRequestConfirmList() throws CustomException {
		// TODO Auto-generated method stub
		List bunkerList = new ArrayList();
		String app = "";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.bunkerqueryConfirmList);
		for (Map row : rows) {
			BunkerRequestBean bean = new BunkerRequestBean();
			String requestno = (String) row.get("requestNo");
			bean.setRequestNo(requestno);
			bean.setRequestDate((String) row.get("requestDate"));
			bean.setVoyage((String) row.get("voyage"));
			bean.setRequiredDate((String) row.get("requiredDate"));
			bean.setPlaceofSupply((String) row.get("placeofSupply"));
			bean.setVesselPosition((String) row.get("vesselPosition"));
			bean.setAproveMail((String) row.get("aproveMail"));

			String app_by = (String) row.get("bunkerApp");
			if (app_by != null && !app_by.isEmpty()) {
				// doSomething
				app = "Approve";
				// System.out.println("app_by" + app);
			} else {
				app = "Not Approve";
				// System.out.println("elseeeeeee" + app);
			}

			bean.setBunkerApp(app);

			try {
				// System.out.println("numberrr" + requestno);
				String status = getquotationstatus(requestno);
				// System.out.println("numberrrrrrrrrrrrrrrrrrrrrrrrrrrr" +
				// status);
				bean.setBunkerQuo(status);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			bunkerList.add(bean);
		}

		return bunkerList;
	}


	@Override
	public String getFlag(String vesselId) {

		String flag = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.vessel_check, new Object[] { vesselId });

		for (Map row : rows) {

			flag = (String) row.get("FLAG");

		}
		 if(flag.equalsIgnoreCase("S")){
			 flag="Owned - MARSALINER";
         } else if (flag.equalsIgnoreCase("O")){
        	 flag="Owned - Chartered out";
         } else if (flag.equalsIgnoreCase("C")){
        	 flag="Chartered - MARSALINER";
         }else if (flag.equalsIgnoreCase("J")){
        	 flag="Chartered - JV";
         } else if (flag.equalsIgnoreCase("T")){
        	 flag="Third Party";
         } else if (flag.equalsIgnoreCase("R")){
        	 flag="Owners Trading";
         } 
         else if (flag.equalsIgnoreCase("U")){
        	 flag="Owners - ThirdParty";
         }
		return flag;
	}

	@Override
	public boolean checkETDofPort(String voyage, String port, String requiredDateFrom) {
		boolean flag = false;
		int count = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.check_required_date_valid, new Object[] { voyage, port, requiredDateFrom }, Integer.class);
		 if(count>0){
			 flag=true;
         }
		 return flag;
	}

	@Override
	public List getVoyage() {

		List requestBean = new ArrayList();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.getvoyageid);
		for (Map row : rows) {
			BunkerRequestBean bean = new BunkerRequestBean();
			bean.setVoyage((String) row.get("voyage_id"));
			System.out.println("voyudageee" + row.get("voyage_id"));
			requestBean.add(bean);
		}
		return requestBean;
	}

	@Override
	public BunkerRequestResultBean getPortList() {
		List<BunkerRequestBean> requestList = new ArrayList<>();
		BunkerRequestResultBean resultBean = new BunkerRequestResultBean();

		requestList = jdbcTemplate.query(BunkerRequestQueryUtil.getport, new BeanPropertyRowMapper<>(BunkerRequestBean.class));
		resultBean.setPortofSupplyList(requestList);

		return resultBean;
	}

	public Date datetoString(String requestdate) {
		System.out.println("dateefunctionnnn" + requestdate);

		DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

		Date date = null;
		try {
			date = formatter.parse(requestdate);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());

		return date;

	}

	public long DATEDIFF(String date1, String date2) {
		long MILLISECS_PER_DAY = 24 * 60 * 60 * 1000;
		long days = 0l;
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy"); // "dd/MM/yyyy
																		// HH:mm:ss");

		Date dateIni = null;
		Date dateFin = null;
		try {
			dateIni = format.parse(date1);
			dateFin = format.parse(date2);
			days = (dateFin.getTime() - dateIni.getTime()) / MILLISECS_PER_DAY;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return days;
	}

	@Override
	@Transactional
	public synchronized BunkerRequestBean saveRequest(BunkerRequestBean objRequestBean, String userId, String companyCode, HttpServletRequest request)
			throws CustomException {
		BunkerRequestBean lBunkerRequest = new BunkerRequestBean();
		boolean isSuccess = false;
		String request_id = "";

		int days = objRequestBean.getNoofSailingDaysPriorSupply();
		double noOfSailingDays = days;
		long noOfdiffDays =0;
		String sysdate="";
		try {

			request_id = getBunkerReqid(objRequestBean.getVesselCode());
			
			
			String sec_cmp=getSectorCompany(objRequestBean.getVoyage());
			
			if(sec_cmp.equalsIgnoreCase("C0028")){
			
				companyCode=sec_cmp;
				
			}
			

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date = new Date();
			  sysdate = dateFormat.format(date);
			String requestedDate = objRequestBean.getRequiredDate();
			  noOfdiffDays = DATEDIFF(sysdate, requestedDate);
			System.out.println("noOfdiffDays : " + noOfdiffDays);

//			if (noOfdiffDays <= 10) {
//				try {
//					if (!"S".equalsIgnoreCase(getVesselFlag(objRequestBean.getVesselCode()))) {
//						bunkerSendMail(objRequestBean, userId, request_id, noOfdiffDays, sysdate, request,1);
//					}
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
			
			//////adding port eta based check...////
//			Boolean isETAAlert = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.GET_PORT_ETA_CHECK, new Object[] { objRequestBean.getPortofSupply(),objRequestBean.getVoyage(),objRequestBean.getPortofSupply(),objRequestBean.getVoyage(),objRequestBean.getRequiredDate() },
//					Boolean.class);
//			if(isETAAlert){
//				bunkerSendMail(objRequestBean, userId, request_id, noOfdiffDays, sysdate, request,2);
//			}

			int save = jdbcTemplate.update(BunkerRequestQueryUtil.addbunker_request,
					new Object[] { request_id, objRequestBean.getRequestDate(), userId, objRequestBean.getVesselCode(), objRequestBean.getVoyage(),
							objRequestBean.getRequiredDate(), objRequestBean.getPortofSupply(), noOfSailingDays,
							objRequestBean.getCurrentVesselPosition(), objRequestBean.getRemarks(), userId, objRequestBean.getRequiredDateTo(),
							objRequestBean.getPortofSupply1(), companyCode });
			if (save > 0) {			
				isSuccess = saveRequestDtl(objRequestBean, jdbcTemplate, request_id);
				isSuccess = true;
				bunkerSendMailAll(objRequestBean, userId, request_id, noOfdiffDays, sysdate, request );
			lBunkerRequest.setSaveSuccess(isSuccess);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		    UserLog userLog = userlogDao.userLogForInsert(objRequestBean, request_id, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objRequestBean, userLog, null);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in Insert Save Request", ae);
//			lBunkerRequest.setSaveSuccess(isSuccess);
//			int save = jdbcTemplate.update(BunkerRequestQueryUtil.addbunker_request,
//					new Object[] { request_id, objRequestBean.getRequestDate(), userId, objRequestBean.getVesselCode(), objRequestBean.getVoyage(),
//							objRequestBean.getRequiredDate(), objRequestBean.getPortofSupply(), noOfSailingDays,
//							objRequestBean.getCurrentVesselPosition(), objRequestBean.getRemarks(), userId, objRequestBean.getRequiredDateTo(),
//							objRequestBean.getPortofSupply1(), companyCode });
//			if (save > 0) {			
//				isSuccess = saveRequestDtl(objRequestBean, jdbcTemplate, request_id);				
//			lBunkerRequest.setSaveSuccess(true);
//			try {
//				bunkerSendMailAll(objRequestBean, userId, request_id, noOfdiffDays, sysdate, request );
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		    UserLog userLog = userlogDao.userLogForInsert(objRequestBean, request_id, userDetails.getUserId());
//			auditLogDao.auditLogForInsert(objRequestBean, userLog, null);
//			}
			
			e.printStackTrace();
		}

		return lBunkerRequest;
	}

	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	private static final AtomicInteger counter = new AtomicInteger();

	public static int nextValue() {
		return counter.getAndIncrement();
	}
	
	private void bunkerSendMailAll(BunkerRequestBean objRequestBean, String userId, String request_id, long noOfdiffDays, String sysdate,
			HttpServletRequest request ) throws Exception {
		try {
			String BR_RefNoForApproval = "";
			String companyCode ="";

			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String vesselName = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetVesselName, new Object[] { objRequestBean.getVesselCode() },
					String.class);
			//if("TP_VOYAGE".equalsIgnoreCase(objRequestBean.getVoyage())){
			if(objRequestBean.getVoyage().matches("TP_VOYAGE|ADHOC|REPOSITION")){	
				companyCode ="C0001";
			}else{
			  companyCode = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetvoyageCompany, new Object[] { objRequestBean.getVoyage() },
					String.class);
			}

			final Email email = new Email();
			String fromEmailId = "appsupport@marsaocean.com";
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			email.setFromEmailAddress(fromEmailId);
			String toMailIds = "appsupport@marsaocean.com,marsafeeders@gmail.com";
				String[] toMailAddress = getMailIdSeparate(toMailIds);
				email.setToEmailAddress(toMailAddress);
				BR_RefNoForApproval = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetBR_REFNO_APP, String.class);
  
/*
				String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
						+ "/bunkerRequest/approveBunkerMail?requestid=" + BR_RefNoForApproval;

				System.out.println("url :" + url);*/

				StringBuffer sb = new StringBuffer();
				final String path = "";

				sb.append("<html><body>");
				sb.append("<div>Dear All</div><br><br>");
				//sb.append("<div>To Be Notified</div><br><br>");
				sb.append("<div>Bunker Supply Has Been Requested As Below</div><br><br>");
				 
					sb.append(
							//"<div style=\"width:100%\">Bunker Supply Requested in " + noOfdiffDays + " Days  From current Date  " + "</b></div><br><br>");
					"<div style=\"width:100%\"> " + "</b></div><br><br>");
				 			
			//	sb.append("<div> Note : Please click on Below Bunker Request Number To Approve.</div><br><br>");
				sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
				sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Bunker Request No</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Voyage</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">PORT</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Requested Date</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Supply Date</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Requested By</th></thead>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				/*sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";
				sTrHtml = sTrHtml.concat(url);*/
				// +
				// "http://localhost:8081/bunkerRequest/approveBunkerMail?requestid="
				// + BR_RefNoForApproval + "\">"
				//sTrHtml += "\">" + request_id + "</a>" + "</td>";
				sTrHtml += "<td style=\\\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + request_id + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + vesselName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objRequestBean.getVoyage() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objRequestBean.getPortofSupply()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + sysdate + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objRequestBean.getRequiredDate()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(userDetail.getUsername()) + "</td>";
				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;

				sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");
				sb.append("</body>");

				sb.append("</table></body></html>");

				email.setBodyHtml(sb.toString());
					email.setSubject("Bunker Supply Requested in " + noOfdiffDays + " Days From current Date For - " + vesselName);
					
					new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								MailUtility.sendMail(email, path);
							} catch (Exception e) {

								e.printStackTrace();
							}

						}
					}).start();
				
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Email Sent", e);
		}

	}

	private void bunkerSendMail(BunkerRequestBean objRequestBean, String userId, String request_id, long noOfdiffDays, String sysdate,
			HttpServletRequest request,int mailFlag) throws Exception {
		try {
			String BR_RefNoForApproval = "";
			String companyCode ="";

			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			String vesselName = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetVesselName, new Object[] { objRequestBean.getVesselCode() },
					String.class);
			//if("TP_VOYAGE".equalsIgnoreCase(objRequestBean.getVoyage())){
			if(objRequestBean.getVoyage().matches("TP_VOYAGE|ADHOC|REPOSITION")){	
				companyCode ="C0001";
			}else{
			  companyCode = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetvoyageCompany, new Object[] { objRequestBean.getVoyage() },
					String.class);
			}

			final Email email = new Email();
			String fromEmailId = "appsupport@marsaocean.com";
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			email.setFromEmailAddress(fromEmailId);

			HashMap<String, String> hm = new HashMap<>();
			hm.put("E402", "appsupport@marsaocean.com");
			hm.put("E367", "appsupport@marsaocean.com");
			hm.put("E1134", "appsupport@marsaocean.com");
			if("C0003".equalsIgnoreCase(companyCode)){
				hm.put("E472", "appsupport@marsaocean.com");
				hm.put("E471", "appsupport@marsaocean.com");
				hm.put("E250", "appsupport@marsaocean.com");
				hm.put("E473", "appsupport@marsaocean.com");
				hm.put("E868", "appsupport@marsaocean.com");
			}

			HashMap map = hm;
			for (Object key : map.keySet()) {
				String[] toMailAddress = new String[] { map.get(key).toString() };
				email.setToEmailAddress(toMailAddress);
				BR_RefNoForApproval = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetBR_REFNO_APP, String.class);

				System.out.println("key = " + key);
				System.out.println("val = " + map.get(key));

				jdbcTemplate.update(BunkerRequestQueryUtil.BunkerRequestApproval_mail,
						new Object[] { Integer.parseInt(BR_RefNoForApproval), request_id, key, map.get(key) });

				String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
						+ "/bunkerRequest/approveBunkerMail?requestid=" + BR_RefNoForApproval;

				System.out.println("url :" + url);

				StringBuffer sb = new StringBuffer();
				final String path = "";

				sb.append("<html><body>");
				sb.append("<div>Dear All</div><br><br>");
				sb.append("<div>To Be Notified</div><br><br>");
				if(mailFlag==1){
					sb.append(
							"<div style=\"width:100%\">Bunker Supply Requested in " + noOfdiffDays + " Days  From current Date  " + "</b></div><br><br>");
				}else{
					sb.append(
							"<div style=\"width:100%\">Bunker Supply Requested Date for the port do not match with system ETA!" + "</b></div><br><br>");
				}				
				sb.append("<div> Note : Please click on Below Bunker Request Number To Approve.</div><br><br>");
				sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
				sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Bunker Request No</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Voyage</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">PORT</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Requested Date</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Supply Date</th>"
						+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Requested By</th></thead>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";
				sTrHtml = sTrHtml.concat(url);
				// +
				// "http://localhost:8081/bunkerRequest/approveBunkerMail?requestid="
				// + BR_RefNoForApproval + "\">"
				sTrHtml += "\">" + request_id + "</a>" + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + vesselName + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objRequestBean.getVoyage() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objRequestBean.getPortofSupply()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + sysdate + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(objRequestBean.getRequiredDate()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(userDetail.getUsername()) + "</td>";
				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;

				sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");
				sb.append("</body>");

				sb.append("</table></body></html>");

				email.setBodyHtml(sb.toString());
				if(mailFlag==1){
					email.setSubject("Bunker Supply Requested in " + noOfdiffDays + " Days From current Date For - " + vesselName);
				}else{
					email.setSubject("Bunker Supply Requested Port Out of ETA For - " + vesselName);
				}

				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							MailUtility.sendMail(email, path);
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();
				
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Email Sent", e);
		}

	}

	@SuppressWarnings("rawtypes")
	private boolean saveRequestDtl(BunkerRequestBean objRequestBean, JdbcTemplate jdbcTemplate, String request_id) {
		boolean isSuccess = false;
		try {
			for (BunkerRequestDetailBean objDtlBean : objRequestBean.getBreqtables()) {

				if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(objDtlBean.getQty())))
						&& !CommonExcelUtils.checkEmptyString(String.valueOf(objDtlBean.getQty())).matches("0|0.0")){
				String bunker_id = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.buker_type, new Object[] { objDtlBean.getType() },
						String.class);
				jdbcTemplate.update(BunkerRequestQueryUtil.bunkreq_dtl,
						new Object[] { request_id, bunker_id, objDtlBean.getQty(), objDtlBean.getRob(), objDtlBean.getGrade() });
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objDtlBean, request_id, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objDtlBean, userLog, null);
				isSuccess = true;
			}
			}
		} catch (DataAccessException ae) {
			//LOGGER.error("Error in Insert Save Request", ae);
		}

		return isSuccess;
	}

	public String getBunkerReqid(String vessel) {
		String request_id = "";
		String flag = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.vessel_check, new Object[] { vessel });
		for (Map row : rows) {

			flag = (String) row.get("FLAG");
			System.out.println("flagg" + flag);

		}
		if ("T".equals(flag)) {
			request_id = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.requestidThirdparty, String.class);

			System.out.println("Request_id" + request_id);
		} else {

			request_id = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.requestid, String.class);
			System.out.println("else" + request_id);
			// }
		}
		return request_id;
	}

	@Override
	public BunkerRequestBean editdata(String requestid) {
		BunkerRequestBean objbean = new BunkerRequestBean();
		try {

			objbean = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.GET_BUNKER_REQUEST_HDR_FOR_EDIT, new Object[] { requestid },
					new BeanPropertyRowMapper<>(BunkerRequestBean.class));

			List<BunkerRequestDetailBean> dtlList = jdbcTemplate.query(BunkerRequestQueryUtil.bunker_qtl_edit, new Object[] { requestid },
					new BeanPropertyRowMapper<>(BunkerRequestDetailBean.class));

			objbean.setBreqtables(dtlList);

		} catch (DataAccessException ae) {
			//LOGGER.error("Error in get Edit Data", ae);
		}

		return objbean;
	}

	public static String dateConversion(String dateString1) {
		String outputString = "";
		try {
			DateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date date = inputFormat.parse(dateString1);
			DateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.S");
			outputString = outputFormat.format(date);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return outputString;
	}

	public String EditVessel(String vesselId) {

		String vessel = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.editVessel, new Object[] { vesselId }, String.class);

		return vessel;

	}

	@Override
	public BunkerRequestResultBean getVesselList(String formCode, String userId) throws Exception {

		List<BunkerRequestBean> requestList = new ArrayList<>();
		BunkerRequestResultBean resultBean = new BunkerRequestResultBean();
		try {

			requestList = jdbcTemplate.query(BunkerRequestQueryUtil.getvessel, new BeanPropertyRowMapper<>(BunkerRequestBean.class));
			resultBean.setVesselList(requestList);

		} catch (Exception e) {

		}
		return resultBean;
	}

	@Override
	public BunkerRequestResultBean getVoyageList(String vesselCode) throws Exception {
		List<BunkerRequestBean> requestList = new ArrayList<>();
		BunkerRequestResultBean resultBean = new BunkerRequestResultBean();
		try {
			requestList = jdbcTemplate.query(BunkerRequestQueryUtil.getvoyage, new BeanPropertyRowMapper<>(BunkerRequestBean.class),
					new Object[] { vesselCode });
			resultBean.setVoyageList(requestList);
		} catch (Exception e) {

		}

		return resultBean;
	}

	@Override
	public boolean updateData(BunkerRequestBean objRequestBean, String userId, String companyCode) throws Exception {
		boolean isUpdated = false;
		try {
			String requestno = objRequestBean.getRequestNo();

			int days = objRequestBean.getNoofSailingDaysPriorSupply();
			double noOfSailingDays = days;
			BunkerRequestBean oldempmasterbean = getBunker(requestno);
			
			String sec_cmp=getSectorCompany(objRequestBean.getVoyage());

			if(sec_cmp.equalsIgnoreCase("C0028")){
						
							companyCode=sec_cmp;
							
		    }

			int value = jdbcTemplate.update(BunkerRequestQueryUtil.updatebunker_request1,
					new Object[] { objRequestBean.getRequestDate(), userId, objRequestBean.getVesselCode(), objRequestBean.getVoyage(),
							objRequestBean.getRequiredDate(), objRequestBean.getPortofSupply(), objRequestBean.getCurrentVesselPosition(),
							noOfSailingDays, userId, objRequestBean.getRemarks(), objRequestBean.getRequiredDateTo(),
							objRequestBean.getPortofSupply1(),companyCode, objRequestBean.getRequestNo() });
			if (value > 0) {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(oldempmasterbean, objRequestBean, requestno, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldempmasterbean, objRequestBean, userLog, null);
				jdbcTemplate.update(BunkerRequestQueryUtil.DELETE_ALL_BUNKER, new Object[] { requestno });

				saveRequestDtl(objRequestBean, jdbcTemplate, requestno);
				isUpdated = true;
			}
			System.out.println("isUpdated::::::::;" + isUpdated);
		} catch (Exception ae) {
			//LOGGER.error("Error in Update", ae);
		}

		return isUpdated;
	}

	public BunkerRequestBean getBunker(String requestno) throws CustomException {
		try {
			BunkerRequestBean obj = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.GET_BUNKER_REQUEST_HDR_FOR_EDIT, new Object[] { requestno },
					new BeanPropertyRowMapper<>(BunkerRequestBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		
		}		
		}

	@Override
	public boolean deleteData(String requestid) throws Exception {
		boolean issucces = false;
		try {
			BunkerRequestBean oldempmasterbean = getBunker(requestid);
			int value1 = jdbcTemplate.update(BunkerRequestQueryUtil.bunkerreq_dtldelete, requestid);
			int value = jdbcTemplate.update(BunkerRequestQueryUtil.bunkerdelete, requestid);
			int value2 = jdbcTemplate.update(BunkerRequestQueryUtil.bunkerreq_MailApprove_delete, requestid);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
				UserLog userLog = userlogDao.userLogForDelete(oldempmasterbean, requestid, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldempmasterbean, userLog, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public boolean approveBunker(String requestid, String userId, String companyCode) throws Exception {
		boolean issucces = false;
		try {

			int value = jdbcTemplate.update(BunkerRequestQueryUtil.bunkerreq_approve, new Object[] { userId, requestid });
			if (value > 0) {
				issucces = true;
			}
		} catch (DataAccessException ae) {
			//LOGGER.error("Error In Approve Bunker", ae);
		}

		return issucces;
	}

	@Override
	public boolean unlockBunker(String requestid) throws Exception {
		// TODO Auto-generated method stub
		boolean issucces = false;

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { requestid };

		int value = jdbcTemplate.update(BunkerRequestQueryUtil.bunkerreq_unlock, requestid);
		if (value != 0) {
			issucces = true;

		}

		return issucces;
	}

	@Override
	public String generateExcelReport(BunkerRequestBean objRequestBean, String path, String number) throws IOException {
		String fileName = "";
		
		
		String Formcode = "F0128";
		String Exporttype=".xlsx";
		String ExportName="BunkerReport";
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("BUNKER REPORT");
			sheet1.setZoom(4, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			org.apache.poi.ss.usermodel.Cell cell;
			setHeading(wb, style);

			cell = row0.createCell((short) 6);
			cell.setCellValue("BUNKER REPORT");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 6, (short) 9));

			cell = row1.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIER");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(style);
			cell.setCellValue("CREDIT DAYS");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(style);
			cell.setCellValue("BUNKER CONFIRMATION NUMBER");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(style);
			cell.setCellValue("AMOUNT(USD)");

			cell = row1.createCell((short) 4);
			cell.setCellStyle(style);
			cell.setCellValue("INVOICE DT");

			cell = row1.createCell((short) 5);
			cell.setCellStyle(style);
			cell.setCellValue("VESSEL NAME");

			cell = row1.createCell((short) 6);
			cell.setCellStyle(style);
			cell.setCellValue("VOYAGE");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIED PORT");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIED DT");

			cell = row1.createCell((short) 9);
			cell.setCellStyle(style);
			cell.setCellValue("DUE DT");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(style);
			cell.setCellValue("FUEL OIL");
			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 10, (short) 12));

			cell = row2.createCell((short) 10);
			cell.setCellStyle(style);
			cell.setCellValue("QUANTITY");

			cell = row2.createCell((short) 11);
			cell.setCellStyle(style);
			cell.setCellValue("RATE / MT");

			cell = row2.createCell((short) 12);
			cell.setCellStyle(style);
			cell.setCellValue("AMOUNT (USD)");

			cell = row1.createCell((short) 13);
			cell.setCellStyle(style);
			cell.setCellValue("GAS OIL");
			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 13, (short) 15));

			cell = row2.createCell((short) 13);
			cell.setCellStyle(style);
			cell.setCellValue("QUANTITY");

			cell = row2.createCell((short) 14);
			cell.setCellStyle(style);
			cell.setCellValue("RATE / MT");

			cell = row2.createCell((short) 15);
			cell.setCellStyle(style);
			cell.setCellValue("AMOUNT (USD)");
			
			cell = row1.createCell((short) 16);
			cell.setCellStyle(style);
			cell.setCellValue("C0NFIRMED FUEL OIL");
			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 16, (short) 18));
			
			cell = row2.createCell((short) 16);
			cell.setCellStyle(style);
			cell.setCellValue("QUANTITY");

			cell = row2.createCell((short) 17);
			cell.setCellStyle(style);
			cell.setCellValue("RATE / MT");

			cell = row2.createCell((short) 18);
			cell.setCellStyle(style);
			cell.setCellValue("AMOUNT (USD)");
			
			cell = row1.createCell((short) 19);
			cell.setCellStyle(style);
			cell.setCellValue("C0NFIRMED GAS OIL");
			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 19, (short) 21));
			
			cell = row2.createCell((short) 19);
			cell.setCellStyle(style);
			cell.setCellValue("QUANTITY");

			cell = row2.createCell((short) 20);
			cell.setCellStyle(style);
			cell.setCellValue("RATE / MT");

			cell = row2.createCell((short) 21);
			cell.setCellStyle(style);
			cell.setCellValue("AMOUNT (USD)");
			
			cell = row1.createCell((short) 22);
			cell.setCellStyle(style);
			cell.setCellValue("PIN NO");

			cell = row1.createCell((short) 23);
			cell.setCellStyle(style);
			cell.setCellValue("VOYAGE HUB");
	
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(BunkerRequestQueryUtil.sgetBunkerReport,
					new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate() });

			for (Map<String, Object> values : lbunkerVal) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

				cell = row.createCell((short) 0);
				cell.setCellValue(values.get("VENDOR_NAME").toString());

				cell = row.createCell((short) 1);
				cell.setCellValue(Integer.parseInt(values.get("VENDOR_CREDIT_PERIOD").toString()));

				cell = row.createCell((short) 2);
				cell.setCellValue(values.get("BUN_REF_No").toString());

				cell = row.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(values.get("inv_usd_amt").toString()));

				cell = row.createCell((short) 4);
				cell.setCellValue(values.get("INVOICE_DT").toString());

				cell = row.createCell((short) 5);
				cell.setCellValue(values.get("VESSEL_name").toString());

				cell = row.createCell((short) 6);
				cell.setCellValue(values.get("VOYAGE_ID").toString());

				cell = row.createCell((short) 7);
				cell.setCellValue(values.get("SUPPLIED_PORT").toString());

				cell = row.createCell((short) 8);
				cell.setCellValue(values.get("REQUEST_DATE").toString());

				cell = row.createCell((short) 9);
				cell.setCellValue(values.get("DUE_DT").toString());

				cell = row.createCell((short) 10);
				cell.setCellValue(Double.parseDouble(values.get("FUEL_QUANTITY").toString()));

				cell = row.createCell((short) 11);
				cell.setCellValue(Double.parseDouble(values.get("FUEL_RATE").toString()));

				cell = row.createCell((short) 12);
				cell.setCellValue(Double.parseDouble(values.get("FUEL_TOTAL").toString()));

				cell = row.createCell((short) 13);
				cell.setCellValue(Double.parseDouble(values.get("gas_QUANTITY").toString()));

				cell = row.createCell((short) 14);
				cell.setCellValue(Double.parseDouble(values.get("gas_RATE").toString()));

				cell = row.createCell((short) 15);
				cell.setCellValue(Double.parseDouble(values.get("GAS_TOTAL").toString()));
				
				cell = row.createCell((short) 16);
				cell.setCellValue(Double.parseDouble(values.get("confirmFuelQty").toString()));

				cell = row.createCell((short) 17);
				cell.setCellValue(Double.parseDouble(values.get("confirmFuelRate").toString()));

				cell = row.createCell((short) 18);
				cell.setCellValue(Double.parseDouble(values.get("confirmFuelTotal").toString()));

				cell = row.createCell((short) 19);
				cell.setCellValue(Double.parseDouble(values.get("confirmGasQty").toString()));

				cell = row.createCell((short) 20);
				cell.setCellValue(Double.parseDouble(values.get("confirmGasRate").toString()));

				cell = row.createCell((short) 21);
				cell.setCellValue(Double.parseDouble(values.get("confirmGasTotal").toString()));

				cell = row.createCell((short) 22);
				cell.setCellValue(values.get("invoice_no").toString());
				
				cell = row.createCell((short) 23);
				cell.setCellValue(values.get("voyage_HUB").toString());

			}

			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void setHeading(Workbook wb, CellStyle cellStyle) {
		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Bell MT");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
		String l_str_file_out = filePath  +File.separator + "/BunkerReport" + number + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@Override
	public String approveBunkerMail(String requestid) {
		String getEmpID = "";
		String request_id = "";
		try {
			BunkerRequestBean objbean = new BunkerRequestBean();

			String checkApproved = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.sgetCheckApproved, new Object[] { requestid }, String.class);

			if ("-".equalsIgnoreCase(checkApproved)) {

				List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(BunkerRequestQueryUtil.sgetEmpID, new Object[] { requestid });

				for (Map<String, Object> values : lbunkerVal) {
					getEmpID = values.get("emp_id").toString();
					request_id = values.get("request_id").toString();
				}

				int value = jdbcTemplate.update(BunkerRequestQueryUtil.updateBunkerApprovalMail, new Object[] { getEmpID, request_id });
				if (value > 0) {

				}
			} else {
				List<Map<String, Object>> lbunkerVa = jdbcTemplate.queryForList(BunkerRequestQueryUtil.sgetEmpID, new Object[] { requestid });

				for (Map<String, Object> values : lbunkerVa) {
					getEmpID = values.get("emp_id").toString();
					request_id = values.get("request_id").toString();
				}
			}
		} catch (Exception ae) {
			////LOGGER.error("Error in approveBunkerMail", ae);
			ae.printStackTrace();
		}

		return request_id;
	}

	public String getVesselFlag(String vessel) {
		String request_id = "";
		String flag = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.vessel_check, new Object[] { vessel });
		for (Map row : rows) {

			flag = (String) row.get("FLAG");
			System.out.println("flagg" + flag);

		}

		return flag;
	}

	@Override
	public List getVessel() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean approveBunkerRow(String requestid) throws Exception {
		boolean issucces = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		int value = jdbcTemplate.update(BunkerRequestQueryUtil.updateBunkerApprovalMail, new Object[] { userId,requestid});
		if (value != 0) {
			issucces = true;
		}

		return issucces;
	}	
	
	DecimalFormat d = new DecimalFormat("#.00");
	DecimalFormat d1 = new DecimalFormat("#.0000");
	
	@Override
	public String generateBunkerDueReport(BunkerRequestBean objRequestBean, String exportFilesPath) {
		String fileName = "";
		
		
		String Formcode = "F3461";
		String Exporttype=".xlsx";
		String ExportName="BunkerDueReport";
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("BUNKER DUE REPORT");
			sheet1.setZoom(4, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 2;
			double total=0.0;

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(2);
			Row row2 = sheet1.createRow(3);
			org.apache.poi.ss.usermodel.Cell cell;
			setHeading(wb, style);

			cell = row0.createCell((short) 6);
			cell.setCellValue("BUNKER DUE REPORT");
			cell.setCellStyle(style);
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 6, (short) 9));
			
			

			cell = row1.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("Sl NO");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIER");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(style);
			cell.setCellValue("VESSEL");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(style);
			cell.setCellValue("VOYAGE");

			cell = row1.createCell((short) 4);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLY DATE");

			cell = row1.createCell((short) 5);
			cell.setCellStyle(style);
			cell.setCellValue("DUE DATE");
			
			
			cell = row1.createCell((short) 6);
			cell.setCellStyle(style);
			cell.setCellValue("REQUESTED QUANTITY");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIED QUANTITY");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(style);
			cell.setCellValue("RATE");

			cell = row1.createCell((short) 9);
			cell.setCellStyle(style);
			cell.setCellValue("TOTAL");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(style);
			cell.setCellValue("INVOICE_NO");

			cell = row1.createCell((short) 11);
			cell.setCellStyle(style);
			cell.setCellValue("FUEL TYPE");

			cell = row1.createCell((short) 12);
			cell.setCellStyle(style);
			cell.setCellValue("LOCATION");

			cell = row1.createCell((short) 13);
			cell.setCellStyle(style);
			cell.setCellValue("MONTH");
			
			cell = row1.createCell((short) 14);
			cell.setCellStyle(style);
			cell.setCellValue("YEAR");
			
			cell = row1.createCell((short) 15);
			cell.setCellStyle(style);
			cell.setCellValue("BC NO");
			
			cell = row1.createCell((short) 16);
			cell.setCellStyle(style);
			cell.setCellValue("Request No");
			
			String query = " select poNo,bcNO,request_no,supplier,vessel,voyage_id,to_char(to_date(supplyDt,'dd/mm/yyyy'::text),'dd/mm/yyyy'::text) as supplyDt ,to_char(to_date(dueDt::text,'dd/mm/yyyy'::text),'dd/mm/yyyy'::text) dueDt,fuel_Type,round(requested_qty,4) as requested_qty,round(quantity,4) as quantity,round(rate,2) as rate,round(total,2) as total,coalesce(invNo,'-') invNo,location,syear :: text as syear,mon from bunker_due_report "+
							" where LOCATION_CODE in ('"+objRequestBean.getCompany()+"') ";
			
			if (!"".equalsIgnoreCase(objRequestBean.getYear())){
				query =query+ " and syear = '"+objRequestBean.getYear()+"' ";
			}

			if(!"".equalsIgnoreCase(objRequestBean.getMonth())){
				query =query+ " and smonth = '"+objRequestBean.getMonth()+"' ";
			}
			System.out.println(" query :"+query);
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(query); 

			int slno=0;
			for (Map<String, Object> values : lbunkerVal) {
				rowNumber += 1;
				total +=  Double.parseDouble(values.get("total").toString()) ;
				Row row = sheet1.createRow((short) rowNumber);

				cell = row.createCell((short) 0);
				cell.setCellValue(++slno);

				cell = row.createCell((short) 1);
				cell.setCellValue(values.get("supplier").toString());

				cell = row.createCell((short) 2);
				cell.setCellValue(values.get("vessel").toString());

				cell = row.createCell((short) 3);
				cell.setCellValue(values.get("voyage_id").toString());

				cell = row.createCell((short) 4);
				cell.setCellValue(values.get("supplyDt").toString());

				cell = row.createCell((short) 5);
				cell.setCellValue(values.get("dueDt").toString());
				
				cell = row.createCell((short) 6);
				cell.setCellValue(d1.format(Double.parseDouble(values.get("requested_qty").toString())));

				cell = row.createCell((short) 7);
				cell.setCellValue(d1.format(Double.parseDouble(values.get("quantity").toString())));

				cell = row.createCell((short) 8);
				cell.setCellValue(d.format(Double.parseDouble(values.get("rate").toString())));

				cell = row.createCell((short) 9);
				cell.setCellValue(d.format(Double.parseDouble(values.get("total").toString())));

				cell = row.createCell((short) 10);
				cell.setCellValue(values.get("invNo").toString());
				
				cell = row.createCell((short) 11);
				if(values.get("fuel_Type") != null){
					cell.setCellValue(values.get("fuel_Type").toString());
				}else{
					cell.setCellValue("FUEL");
				}
				
				cell = row.createCell((short) 12);
				if(values.get("location") != null){
					cell.setCellValue(values.get("location").toString());
				}else{
					cell.setCellValue("-");
				}

				cell = row.createCell((short) 13);
				cell.setCellValue(values.get("mon").toString());
				
				cell = row.createCell((short) 14);
				cell.setCellValue(values.get("syear").toString());
				
				cell = row.createCell((short) 15);
				cell.setCellValue(values.get("bcno").toString());
				
				cell = row.createCell((short) 16);
				cell.setCellValue(values.get("request_no").toString());

			}
			
			Row row = sheet1.createRow((short) ++rowNumber);

			cell = row.createCell((short) 8);
			cell.setCellValue("TOTAL");

			cell = row.createCell((short) 9);
			cell.setCellValue(d.format(total));

			fileName = writeExcelBunkerDue(wb, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean); 

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3461","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return fileName;
	}
	
	private static String writeExcelBunkerDue(XSSFWorkbook myWorkBook, String filePath) {
		
		Random r = new Random();
		String number = String.valueOf(r.nextInt()).substring(1, 3);
		String l_str_file_out = filePath +File.separator+"BunkerDueReport" + number + ".xlsx";
		//String l_str_file_out = "D://GeneratedExcelfiles//MISreports" +File.separator+"BunkerDueReport" + number + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return "BunkerDueReport" + number + ".xlsx";
	}
	
	
	@Override
	public BunkerRequestResultBean sendBunekrDueMail(BunkerRequestBean objRequestBean) {
		BunkerRequestResultBean objBunkerRequestResultBean = new BunkerRequestResultBean();
		try {
			
			String query = " select poNo,bcNO,request_no,supplier,vessel,voyage_id,to_char(to_date(supplyDt,'dd/mm/yyyy'::text),'dd/mm/yyyy'::text) as supplyDt ,to_char(to_date(dueDt::text,'dd/mm/yyyy'::text),'dd/mm/yyyy'::text) dueDt,fuel_Type,round(requested_qty,4) as requested_qty,round(quantity,4) as quantity,round(rate,2) as rate,round(total,2) as total,coalesce(invNo,'-') invNo,location,syear :: text as syear,mon from bunker_due_report "+
					" where LOCATION_CODE in ('"+objRequestBean.getCompany()+"') ";
	
			if (!"".equalsIgnoreCase(objRequestBean.getYear())){
				query =query+ " and syear = '"+objRequestBean.getYear()+"' ";
			}
		
			if(!"".equalsIgnoreCase(objRequestBean.getMonth())){
				query =query+ " and smonth = '"+objRequestBean.getMonth()+"' ";
			}
			
			System.out.println(" query :"+query);
			
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(query);  	     
			
	if(lbunkerVal.size() == 0)
	       { 
	    	   
	    	   objBunkerRequestResultBean.setSuccess(false);
	       }
	       else
	       {
		   email(lbunkerVal );
		   objBunkerRequestResultBean.setSuccess(true);
	       }
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3461","","SENDMAIL");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objBunkerRequestResultBean;
	}
	
	
	public boolean email(List<Map<String, Object>> lbunkerVal) throws Exception {
		boolean isSuccess = false;
		int iCount = 1;
		double total =0.0;
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));
			 

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = "appsupport@marsaocean.com,suppport@paragondynamics.in";
		 //	String toMailIds = "appsupport@marsaocean.com";
			String[] toMailAddress =  getMailIdSeparate(toMailIds)  ;
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);

		//	String toCCMailIds = "appsupport@marsaocean.com";
			//String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			//System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
		//	email.setCcEmailAddress(ccEmailAddress);


			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br><br>");
			sb.append("<div style=\"width:100%\">Please Find the Bunker Due Report  " + "<b>"  
					+ "</b>" + " </div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 3px; background-color: #19a9d5;\">S/NO</th>"
					+ "<th style=\"padding: 15px; background-color: #19a9d5;\">SUPPLIER</th>"
					+ "<th style=\"padding: 6px; background-color: #19a9d5;\">VESSEL</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">VOYAGE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">SUPPLY DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">DUE DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">REQUESTED QUANTITY</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">SUPPLIED QUANTITY</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">RATE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">TOTAL</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">INVOICE_NO</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">FUEL TYPE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">LOCATION</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">MONTH</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">YEAR</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">BC_NO</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">REQUEST_NO</th>"
					 +"</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			for (Map<String, Object> values : lbunkerVal) {
				total += Double.parseDouble(values.get("total").toString());
				String fVal="";
				if(values.get("fuel_Type") != null){
					fVal=values.get("fuel_Type").toString();
				}else{
					fVal="FUEL";
				}
				
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 2px;font-size: 14px;text-align: left;color: #000;\">" + iCount + "</td>";
				sTrHtml += "<td style=\"padding: 15px;font-size: 14px;text-align: left;color: #000;\">" + values.get("supplier").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("vessel").toString()+ "</td>";
				sTrHtml += "<td style=\"padding: 10px;font-size: 14px;text-align: left;color: #000;\">"+ values.get("voyage_id").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"+ values.get("supplyDt").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("dueDt").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + d1.format(Double.parseDouble(values.get("requested_qty").toString())) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + d1.format(Double.parseDouble(values.get("quantity").toString())) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + d.format(Double.parseDouble(values.get("rate").toString())) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + d.format(Double.parseDouble(values.get("total").toString())) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("invNo").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + fVal + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" +values.get("location").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("mon").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("syear").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("bcno").toString() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + values.get("request_no").toString() + "</td>";
				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;

				iCount++;
			}
			
			String sTrHtml1 = "<tr>";
			sTrHtml1 +="<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>";
			sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + "TOTAL" + "</td>";
			sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + truncateDecimal(total)+ "</td>";
			sTrHtml1 +="<td></td><td></td><td></td><td></td><td></td><td></td><td></td>";
			trTag = trTag + sTrHtml1;
			
			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");
			if("E422".equalsIgnoreCase(userDetail.getUserId())){
			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + "Surya Jawahar"
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			}else{
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName().toLowerCase())
				+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			}
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<address style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</address>");
			
			if("E422".equalsIgnoreCase(userDetail.getUserId())){
				sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone())
				+ "<br>M: " + "+971 50 1892411" + "<br>Email: "
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");
			}else{
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone())
							+ "<br>F: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "</p>");
			}
			email.setBodyHtml(sb.toString());
			email.setSubject(" Bunker Due Report  " );

			 MailUtility.sendMail(email, path);
			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	private static BigDecimal truncateDecimal(double x ) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(2, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(2, BigDecimal.ROUND_CEILING);
		}
	}

	@Override
	public String generateBunkerDueReportNew(BunkerRequestBean objRequestBean, String exportFilesPath) {
		String fileName = "";
		
		
		String Formcode = "F3461";
		String Exporttype=".xlsx";
		String ExportName="BunkerDueReport";
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Details of Bunker Purchases");
			sheet1.setZoom(4, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			
				
			CellStyle style2 = wb.createCellStyle();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style2.setFont(font);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			double total=0.0;

			Row row0 = sheet1.createRow((short) 1);
			Row row1 = sheet1.createRow((short) 3);
			Row row2 = sheet1.createRow(2);
			org.apache.poi.ss.usermodel.Cell cell;
			setHeading(wb, style);

			cell = row0.createCell((short) 0);
			cell.setCellValue("Details of Bunker Purchases " +objRequestBean.getYear()  );
			cell.setCellStyle(style);
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 4));
			
			cell = row2.createCell((short) 10);
			cell.setCellValue("FO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 11);
			cell.setCellValue("FO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 12);
			cell.setCellValue("VLSFO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 13);
			cell.setCellValue("VLSFO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 14);
			cell.setCellValue("Amt (USD)");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 15);
			cell.setCellValue("GO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 16);
			cell.setCellValue("GO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 17);
			cell.setCellValue("LSMGO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 18);
			cell.setCellValue("LSMGO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 19);
			cell.setCellValue("Amt (USD)");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 20);
			cell.setCellValue("PAYMENT DETAILS");
			cell.setCellStyle(style);
			
			sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 21, (short) 22));
			

			cell = row1.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIER");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(style);
			cell.setCellValue("CREDIT DAYS");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(style);
			cell.setCellValue("Bunker Invoice number");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(style);
			cell.setCellValue("Amt(USD)");

			cell = row1.createCell((short) 4);
			cell.setCellStyle(style);
			cell.setCellValue("Inv.Dt");

			cell = row1.createCell((short) 5);
			cell.setCellStyle(style);
			cell.setCellValue("Vsl");
			
			
			cell = row1.createCell((short) 6);
			cell.setCellStyle(style);
			cell.setCellValue("VOY");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(style);
			cell.setCellValue("Supplied Port");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(style);
			cell.setCellValue("Supply dt.");
			
			cell = row1.createCell((short) 9);
			cell.setCellStyle(style);
			cell.setCellValue("Tentative Date");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(style);
			cell.setCellValue("Due Date");

			cell = row1.createCell((short) 11);
			cell.setCellStyle(style2);
			sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 11, (short) 15));
			cell.setCellValue("FOIL");

			cell = row1.createCell((short) 16);
			cell.setCellStyle(style2);
			sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 16, (short) 20));
			cell.setCellValue("GOIL");

			
			cell = row1.createCell((short) 21);
			cell.setCellStyle(style);
			cell.setCellValue("PAYMENT STATUS");
			
			
			cell = row1.createCell((short) 22);
			cell.setCellStyle(style);
			cell.setCellValue("BC NO");
			
			cell = row1.createCell((short) 23);
			cell.setCellStyle(style);
			cell.setCellValue("PO Approved");
			
			cell = row1.createCell((short) 24);
			cell.setCellStyle(style);
			cell.setCellValue("Bunker Approved");
			
			
			
			String query =  "  select distinct * from (  "
  +" SELECT   vendor_master.vendor_name AS supplier,vendor_credit_period,coalesce((h.remarks),'-')  invno, to_char((h.modified_dt)::timestamp WITH time zone, "
	+" 'dd/mm/yyyy'::text) AS invoice_dt, "
	+" vessel_master.vessel_name AS vessel, h.voyage_id, h.supplied_port, "
	+" to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'dd/mm/yyyy'::text) AS supplydt, "
	+" to_char((to_date(to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'dd/mm/yyyy'::text), 'dd/mm/yyyy'::text) + "
	+" ('1 day'::interval day * (vendor_master.vendor_credit_period)::DOUBLE PRECISION)), 'dd/mm/yyyy'::text) AS duedt, "
	+" COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT001'  and purchase_order_no=h.purchase_order_no),0)  as fo_oil, "
	+" COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2) from po_bunker_supplied_dtl "
	+" where bunker_type_id='BT001' "
	+"  and purchase_order_no=h.purchase_order_no),0)  as fo_rate,"
	+ " COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT012'  and purchase_order_no=h.purchase_order_no),0) vlsfo_oil,"
	+ " COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2) from po_bunker_supplied_dtl  where bunker_type_id='BT012'   and purchase_order_no=h.purchase_order_no),0)  as vlsfo_rate, "
	+" COALESCE((select sum(round(COALESCE(amount_usd, (0)::numeric)) ) from po_bunker_supplied_dtl where bunker_type_id in('BT001','BT012') and "
	+" purchase_order_no=h.purchase_order_no),0) "
	+"  + COALESCE((select amount_usd from po_bunker_supplied_dtl where bunker_type_id='BT005'  and purchase_order_no=h.purchase_order_no),0) "
	+" as fo_total, "
	+" COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT002' and purchase_order_no=h.purchase_order_no),0) as go_oil, "
	+" COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2)  from po_bunker_supplied_dtl "
	+" where bunker_type_id='BT002' "
	+" and purchase_order_no=h.purchase_order_no),0)  as go_rate,"
	+ " COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT010' and purchase_order_no=h.purchase_order_no),0) as lsmgo_oil, "
	+ " COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2)  from po_bunker_supplied_dtl  where bunker_type_id='BT010'  and purchase_order_no=h.purchase_order_no),0)  as lsmgo_rate, "
	+" COALESCE((select sum(round(COALESCE(amount_usd, (0)::numeric)) )  from po_bunker_supplied_dtl where bunker_type_id in('BT002','BT010') "
	+" and purchase_order_no=h.purchase_order_no),0) "
	+"  + COALESCE((select amount_usd from po_bunker_supplied_dtl where bunker_type_id='BT005'  and purchase_order_no=h.purchase_order_no),0) "
	+" as go_total,coalesce((purchase_inv_no),'-')  purchase_inv_no , "
	+"     case when ( "
	+" select count(*) from cashbank_pay_dtl where allocated_bill in (  select payment_order_no from payment_order "
	+"  where pur_inv_no =purchase_inv_no  )  )  >= 1 then 'PAID' else 'NOT PAID' end as paid_stat, "
	+"   coalesce((h.remarks),'-')  remarks,h.purchase_order_no AS pono, "
	+" h.purchase_ref_no   AS bcno, "
	+" h.request_no, "
	+" h.company_code    AS location_code, "
	+" date_part('year'::text, h.PURCHASE_ORDER_DT::date )     AS syear, "
	+" (to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'MM'::text))::numeric AS smonth, "
	+" to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'MONTH'::text)         AS mon,bq.bunker_quot_dt as tentative_date,jh.journal_no as jv_number"
	+" FROM   po_bunker_supplied h   "
	+ "LEFT JOIN po_bunker_supplied_dtl d  ON     h.purchase_order_no::text = d.purchase_order_no::text and nullif(h.po_cancel,'') is null    "
	+ "JOIN      vendor_master  ON h.supplier_id::text = vendor_master.vendor_code::text "
	+ "JOIN      vessel_master  ON   h.vessel_id::text = vessel_master.vessel_code::text   "
	+ "JOIN      bunker_request br  ON     br.request_id::text = h.request_no::text    "
	+ "JOIN      bunker_request_dtl brd  ON         "
	+ "   br.request_id::text = brd.request_id::text             AND   brd.request_id::text = h.request_no::text    AND                                        brd.bunker_type_id::text = d.bunker_type_id::text   "
	+ "   JOIN      bunker_quotation bq  ON   br.request_id::text = bq.request_no::text  "
	+ "   JOIN      bunker_quotation_dtl bqd  ON   br.request_id::text = bqd.request_no::text    "
	+ "   JOIN      bunkerconfirm_approve bca  ON   br.request_id::text =bca.bun_req_no::text    AND    bq.bunker_quot_id::text = bca.bun_quo_no::text "
	+" LEFT JOIN journalvoucher_hdr jh ON jh.journal_narration::text = h.purchase_order_no::text "
	+ " LEFT JOIN purchase_invoice_hdr pih ON  pih.purchase_no::text=h.purchase_order_no::text "
	+ "   WHERE     (d.quantity_delivered <> (0)::numeric or d.quantity <> (0)::numeric)   "
	+ "   ORDER BY  date_part('month'::text, h.PURCHASE_ORDER_DT::date ),  date_part('year'::text, h.PURCHASE_ORDER_DT::date),  vendor_master.vendor_name,   "
	+ "   CASE    "
	+ "	   WHEN    h.company_code::text = 'C0001'::text  THEN 'DUBAI'::text    "
	+ "   WHEN    h.company_code::text = 'C0003'::text or h.company_code::text = 'C0028'::text THEN 'SINGAPORE'::text    "
	+ "   WHEN    h.company_code::text = 'C0021'::text THEN 'MALAYSIA'::text     "
	+ "   ELSE NULL::text   "
	+ "   END  "
	+" ) as t where pono is not null";
			
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objRequestBean.getCompany()))){
				query  = query +" and location_code in ('"+objRequestBean.getCompany()+"') ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objRequestBean.getYear()))){
				query  = query +" and syear='"+objRequestBean.getYear()+"' ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objRequestBean.getMonth()))){
				query  = query +" and smonth='"+objRequestBean.getMonth()+"' ";
			}
			
			System.out.println(" query :"+query);
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(query); 

			int slno=0;
			for (Map<String, Object> values : lbunkerVal) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

			

				cell = row.createCell((short) 0);
				cell.setCellValue(values.get("supplier").toString());

				cell = row.createCell((short) 1);
				cell.setCellValue(Double.parseDouble(values.get("vendor_credit_period").toString()));
				cell = row.createCell((short) 2);
				cell.setCellValue(values.get("invno").toString());
				
				cell = row.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(values.get("fo_total").toString())+Double.parseDouble(values.get("go_total").toString()));


				cell = row.createCell((short) 4);
				cell.setCellValue(values.get("invoice_dt")!=null?values.get("invoice_dt").toString():null);
				
				

				cell = row.createCell((short) 5);
				cell.setCellValue(values.get("vessel").toString());
				
				cell = row.createCell((short) 6);
				cell.setCellValue(values.get("voyage_id").toString());
				
				cell = row.createCell((short) 7);
				cell.setCellValue(values.get("supplied_port").toString());
				
				cell = row.createCell((short) 8);
				cell.setCellValue(values.get("supplydt").toString());
				
				cell = row.createCell((short) 9);
				cell.setCellValue(values.get("tentative_date").toString());
				
				cell = row.createCell((short) 10);
				cell.setCellValue(values.get("duedt").toString());
				
				cell = row.createCell((short) 11);
				cell.setCellValue(d1.format(Double.parseDouble(values.get("fo_oil").toString())));

				cell = row.createCell((short) 12);
				cell.setCellValue(d1.format(Double.parseDouble(values.get("fo_rate").toString())));
				
				cell = row.createCell((short) 13);
				cell.setCellValue(d1.format(Double.parseDouble(values.get("vlsfo_oil").toString())));

				cell = row.createCell((short) 14);
				cell.setCellValue(d1.format(Double.parseDouble(values.get("vlsfo_rate").toString())));

				cell = row.createCell((short) 15);
				cell.setCellValue(d.format(Double.parseDouble(values.get("fo_total").toString())));

				cell = row.createCell((short) 16);
				cell.setCellValue(d.format(Double.parseDouble(values.get("go_oil").toString())));
				
				cell = row.createCell((short) 17);
				cell.setCellValue(d.format(Double.parseDouble(values.get("go_rate").toString())));

				cell = row.createCell((short) 18);
				cell.setCellValue(d.format(Double.parseDouble(values.get("lsmgo_oil").toString())));
				
				cell = row.createCell((short) 19);
				cell.setCellValue(d.format(Double.parseDouble(values.get("lsmgo_rate").toString())));
				
				cell = row.createCell((short) 20);
				cell.setCellValue(d.format(Double.parseDouble(values.get("go_total").toString())));
				
				cell = row.createCell((short) 21);
				cell.setCellValue(values.get("paid_stat").toString());
				
				cell = row.createCell((short) 22);
				cell.setCellValue(values.get("bcno").toString());
				
				cell = row.createCell((short) 23);
				cell.setCellValue(values.get("jv_number").toString());
				
				cell = row.createCell((short) 24);
				cell.setCellValue(values.get("purchase_inv_no").toString());

			}
			
			Row row = sheet1.createRow((short) ++rowNumber);

		/*	cell = row.createCell((short) 8);
			cell.setCellValue("TOTAL");

			cell = row.createCell((short) 9);
			cell.setCellValue(d.format(total));*/

			fileName = writeExcelBunkerDue(wb, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3461","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return fileName;
	}
	
	
	public String getSectorCompany(String voyage) {
		String company_id = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.SECTOT_COMPANY, new Object[] { voyage });
		for (Map row : rows) {
			
			company_id = (String) row.get("sec_company_code");

		}
		return company_id;
	}
	
	@Override
	public String generatePaidSuppliedReport(BunkerRequestBean objRequestBean, String exportFilesPath) {
		String fileName = "";
		
		
		String Formcode = "F0356";
		String Exporttype=".xlsx";
		String ExportName="Paid & Supplied Details";
		
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Paid & Supplied Details");
			sheet1.setZoom(4, 5);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			
				
			CellStyle style2 = wb.createCellStyle();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style2.setFont(font);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			double total=0.0;

			Row row0 = sheet1.createRow((short) 1);
			Row row1 = sheet1.createRow((short) 3);
			Row row2 = sheet1.createRow(2);
			org.apache.poi.ss.usermodel.Cell cell;
			setHeading(wb, style);

			cell = row0.createCell((short) 0);
			cell.setCellValue("Paid & Supplied Details " +objRequestBean.getYear()  );
			cell.setCellStyle(style);
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 4));
			
			cell = row2.createCell((short) 10);
			cell.setCellValue("FO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 11);
			cell.setCellValue("FO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 12);
			cell.setCellValue("VLSFO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 13);
			cell.setCellValue("VLSFO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 14);
			cell.setCellValue("Amt (USD)");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 15);
			cell.setCellValue("GO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 16);
			cell.setCellValue("GO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 17);
			cell.setCellValue("LSMGO Qty");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 18);
			cell.setCellValue("LSMGO Rate/mt");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 19);
			cell.setCellValue("Amt (USD)");
			cell.setCellStyle(style);
			
			cell = row2.createCell((short) 20);
			cell.setCellValue("PAYMENT DETAILS");
			cell.setCellStyle(style);
			
			sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 21, (short) 22));
			

			cell = row1.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("SUPPLIER");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(style);
			cell.setCellValue("CREDIT DAYS");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(style);
			cell.setCellValue("Inv.No.");

			cell = row1.createCell((short) 3);
			cell.setCellStyle(style);
			cell.setCellValue("Amt(USD)");

			cell = row1.createCell((short) 4);
			cell.setCellStyle(style);
			cell.setCellValue("Inv.Dt");

			cell = row1.createCell((short) 5);
			cell.setCellStyle(style);
			cell.setCellValue("Vsl");
			
			
			cell = row1.createCell((short) 6);
			cell.setCellStyle(style);
			cell.setCellValue("VOY");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(style);
			cell.setCellValue("Supplied Port");

			cell = row1.createCell((short) 8);
			cell.setCellStyle(style);
			cell.setCellValue("Supply dt.");

			cell = row1.createCell((short) 9);
			cell.setCellStyle(style);
			cell.setCellValue("Due Date");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(style2);
			sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 10, (short) 14));
			cell.setCellValue("FOIL");

			cell = row1.createCell((short) 15);
			cell.setCellStyle(style2);
			sheet1.addMergedRegion(new CellRangeAddress(3, (short) 3, 15, (short) 19));
			cell.setCellValue("GOIL");

			cell = row1.createCell((short) 20);
			cell.setCellStyle(style);
			cell.setCellValue("JRNL #");

			cell = row1.createCell((short) 21);
			cell.setCellStyle(style);
			cell.setCellValue("DUE DATE");
			
			cell = row1.createCell((short) 22);
			cell.setCellStyle(style);
			cell.setCellValue("PAYMENT STATUS");
			
			cell = row1.createCell((short) 23);
			cell.setCellStyle(style);
			cell.setCellValue("REMARKS");
			
			cell = row1.createCell((short) 24);
			cell.setCellStyle(style);
			cell.setCellValue("BC NO");
			
			
			
			String query = "  select distinct * from (  "
					+ " SELECT   vendor_master.vendor_name AS supplier,vendor_credit_period,coalesce((h.remarks),'-')  invno, to_char((h.modified_dt)::timestamp WITH time zone, "
					+ " 'dd/mm/yyyy'::text) AS invoice_dt, " + " vessel_master.vessel_name AS vessel, h.voyage_id, h.supplied_port, "
					+ " to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'dd/mm/yyyy'::text) AS supplydt, "
					+ " to_char((to_date(to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'dd/mm/yyyy'::text), 'dd/mm/yyyy'::text) + "
					+ " ('1 day'::interval day * (vendor_master.vendor_credit_period)::DOUBLE PRECISION)), 'dd/mm/yyyy'::text) AS duedt, "
					+ " ROUND(COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT001'  and purchase_order_no=h.purchase_order_no),0),2)  as fo_oil,  "
					+ "ROUND(COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2) from po_bunker_supplied_dtl  "
					+ "where bunker_type_id='BT001' and purchase_order_no=h.purchase_order_no),0),2)  as fo_rate, "
					+ "ROUND(COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT012'  and purchase_order_no=h.purchase_order_no),0),2) as vlsfo_oil, "
					+ "ROUND(COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2) from po_bunker_supplied_dtl   "
					+ "where bunker_type_id='BT012'   and purchase_order_no=h.purchase_order_no),0),2)  as vlsfo_rate,  "
					+ "ROUND(COALESCE((select sum(round(COALESCE(amount_usd, (0)::numeric)) ) from po_bunker_supplied_dtl where bunker_type_id in('BT001','BT012') and  "
					+ "purchase_order_no=h.purchase_order_no),0) + COALESCE((select amount_usd from po_bunker_supplied_dtl where bunker_type_id='BT005'  and purchase_order_no=h.purchase_order_no),0),2)  "
					+ "as fo_total,  "
					+ "ROUND(COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT002' and purchase_order_no=h.purchase_order_no),0),2) as go_oil,  "
					+ "COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2)  from po_bunker_supplied_dtl  "
					+ "where bunker_type_id='BT002' and purchase_order_no=h.purchase_order_no),0)  as go_rate, "
					+ "ROUND(COALESCE((select case when quantity_delivered=0 then quantity else quantity_delivered end from po_bunker_supplied_dtl where bunker_type_id='BT010' and purchase_order_no=h.purchase_order_no),0),2) as lsmgo_oil,  "
					+ "ROUND(COALESCE((select round((COALESCE(amount_usd, (0)::numeric) / COALESCE(case when quantity_delivered=0 then quantity else quantity_delivered end, (1)::numeric)), 2)  from po_bunker_supplied_dtl  where bunker_type_id='BT010'  and purchase_order_no=h.purchase_order_no),0),2)  as lsmgo_rate,  "
					+ "ROUND(COALESCE((select sum(round(COALESCE(amount_usd, (0)::numeric)) )  from po_bunker_supplied_dtl where bunker_type_id in('BT002','BT010')  "
					+ "and purchase_order_no=h.purchase_order_no),0) + COALESCE((select amount_usd from po_bunker_supplied_dtl where bunker_type_id='BT005'   "
					+ "and purchase_order_no=h.purchase_order_no),0),2) as go_total,coalesce((purchase_inv_no),'-')  purchase_inv_no , " + "     case when ( "
					+ " select count(*) from cashbank_pay_dtl where allocated_bill in (  select payment_order_no from payment_order "
					+ "  where pur_inv_no =purchase_inv_no  )  )  >= 1 then 'PAID' else 'NOT PAID' end as paid_stat, "
					+ "   coalesce((h.remarks),'-')  remarks,h.purchase_order_no AS pono, " + " h.purchase_ref_no   AS bcno, " + " h.request_no, "
					+ " h.company_code    AS location_code, " + " date_part('year'::text, to_date((h.PURCHASE_ORDER_DT)::text, 'yyyy'::text))     AS syear, "
					+ " (to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'MM'::text))::numeric AS smonth, "
					+ " to_char((h.PURCHASE_ORDER_DT)::timestamp WITH time zone, 'MONTH'::text)         AS mon   "
					+ " FROM po_bunker_supplied h   "
					+ "LEFT JOIN po_bunker_supplied_dtl d  ON     h.purchase_order_no::text = d.purchase_order_no::text  and nullif(h.po_cancel,'') is null     "
					+ "JOIN      vendor_master  ON    h.supplier_id::text = vendor_master.vendor_code::text   "
					+ "JOIN      vessel_master  ON     h.vessel_id::text = vessel_master.vessel_code::text   "
					+ "JOIN      bunker_request br  ON   br.request_id::text = h.request_no::text  "
					+ "JOIN bunker_request_dtl brd ON br.request_id::text =brd.request_id::text AND brd.request_id::text = h.request_no::text AND brd.bunker_type_id::text= d.bunker_type_id::text  "
					+ "JOIN      bunker_quotation bq  ON br.request_id::text = bq.request_no::text  "
					+ "JOIN      bunker_quotation_dtl bqd  ON br.request_id::text = bqd.request_no::text  "
					+ "JOIN      bunkerconfirm_approve bca  ON br.request_id::text = bca.bun_req_no::text    AND bq.bunker_quot_id::text = bca.bun_quo_no::text  "
					+ "WHERE     d.quantity_delivered <> (0)::numeric or d.quantity <> (0)::numeric "
					+ "ORDER BY  date_part('month'::text, h.PURCHASE_ORDER_DT::date),  date_part('year'::text, h.PURCHASE_ORDER_DT::date ),  vendor_master.vendor_name,   "
					+ "CASE    WHEN     h.company_code::text = 'C0001'::text THEN 'DUBAI'::text     "
					+ " WHEN h.company_code::text = 'C0003'::text or h.company_code::text = 'C0028'::text THEN 'SINGAPORE'::text    "
					+ "     WHEN  h.company_code::text = 'C0021'::text THEN 'MALAYSIA'::text     "
					+ "     ELSE NULL::text  END   "
					+ "     ) as t where pono is not null and paid_stat = 'PAID' ";
			
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objRequestBean.getCompany()))){
				query  = query +" and location_code in ('"+objRequestBean.getCompany()+"') ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objRequestBean.getYear()))){
				query  = query +" and syear='"+objRequestBean.getYear()+"' ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objRequestBean.getMonth()))){
				query  = query +" and smonth='"+objRequestBean.getMonth()+"' ";
			}
			
			System.out.println(" query :"+query);
			List<Map<String, Object>> lbunkerVal = jdbcTemplate.queryForList(query); 

			int slno=0;
			for (Map<String, Object> values : lbunkerVal) {
				rowNumber += 1;
				Row row = sheet1.createRow((short) rowNumber);

			

				cell = row.createCell((short) 0);
				cell.setCellValue(values.get("supplier").toString());

				cell = row.createCell((short) 1);
				cell.setCellValue(Double.parseDouble(values.get("vendor_credit_period").toString()));
				cell = row.createCell((short) 2);
				cell.setCellValue(values.get("invno").toString());
				
				cell = row.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(values.get("fo_total").toString())+Double.parseDouble(values.get("go_total").toString()));


				cell = row.createCell((short) 4);
				cell.setCellValue(values.get("invoice_dt")!=null?values.get("invoice_dt").toString():null);
				
				

				cell = row.createCell((short) 5);
				cell.setCellValue(values.get("vessel").toString());
				
				cell = row.createCell((short) 6);
				cell.setCellValue(values.get("voyage_id").toString());
				
				cell = row.createCell((short) 7);
				cell.setCellValue(values.get("supplied_port").toString());
				
				cell = row.createCell((short) 8);
				cell.setCellValue(values.get("supplydt").toString());
				
				cell = row.createCell((short) 9);
				cell.setCellValue(values.get("duedt").toString()); 
				
				cell = row.createCell((short) 10);
				cell.setCellValue(Double.parseDouble(values.get("fo_oil").toString()));

				cell = row.createCell((short) 11);
				cell.setCellValue(Double.parseDouble(values.get("fo_rate").toString()));
				
				cell = row.createCell((short) 12);
				cell.setCellValue(Double.parseDouble(values.get("vlsfo_oil").toString()));

				cell = row.createCell((short) 13);
				cell.setCellValue(Double.parseDouble(values.get("vlsfo_rate").toString()));

				cell = row.createCell((short) 14);
				cell.setCellValue(Double.parseDouble(values.get("fo_total").toString()));

				cell = row.createCell((short) 15);
				cell.setCellValue(Double.parseDouble(values.get("go_oil").toString()));
				
				cell = row.createCell((short) 16);
				cell.setCellValue(Double.parseDouble(values.get("go_rate").toString()));

				cell = row.createCell((short) 17);
				cell.setCellValue(Double.parseDouble(values.get("lsmgo_oil").toString()));
				
				cell = row.createCell((short) 18);
				cell.setCellValue(Double.parseDouble(values.get("lsmgo_rate").toString()));
				
				cell = row.createCell((short) 19);
				cell.setCellValue(Double.parseDouble(values.get("go_total").toString()));


				cell = row.createCell((short) 20);
				cell.setCellValue(values.get("purchase_inv_no").toString());
				
				cell = row.createCell((short) 21);
				cell.setCellValue(values.get("duedt").toString());
				
				cell = row.createCell((short) 22);
				cell.setCellValue(values.get("paid_stat").toString());

				cell = row.createCell((short) 23);
				cell.setCellValue(values.get("remarks").toString());
				
				cell = row.createCell((short) 24);
				cell.setCellValue(values.get("bcno").toString());

			}
			
			Row row = sheet1.createRow((short) ++rowNumber);

		/*	cell = row.createCell((short) 8);
			cell.setCellValue("TOTAL");

			cell = row.createCell((short) 9);
			cell.setCellValue(d.format(total));*/

			fileName = writeExcelBunkerDue(wb, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3461","","EXPORT");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return fileName;
	}

	@Override
	public BunkerRequestBean saveBunkerROB(BunkerRequestBean objRequestBean, String userId, HttpServletRequest request) {
		BunkerRequestBean lBunkerRequest = new BunkerRequestBean();
		boolean isSuccess = false;
		String bunker_id = ""; 
		try { 
			bunker_id = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.Bunker_Rob_id, String.class); 
			int save = jdbcTemplate.update(BunkerRequestQueryUtil.addbunker_rob_entry,
					new Object[] { bunker_id, objRequestBean.getVesselCode(), objRequestBean.getVoyageCode(),
							objRequestBean.getLastPort(), objRequestBean.getLsfo(), objRequestBean.getLsgo(),objRequestBean.getVsfo(), objRequestBean.getVsgo(),objRequestBean.getDate(),userId});
			if (save > 0) {		 
			lBunkerRequest.setSaveSuccess(true); 
			}
		} catch (Exception e) {
			lBunkerRequest.setSaveSuccess(isSuccess);
			 e.printStackTrace();
		}

		return lBunkerRequest;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<BunkerRequestBean> getbunkerRobEntrylist() {
		// TODO Auto-generated method stub
		List bunkerROBList = new ArrayList();  
		try {
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BunkerRequestQueryUtil.bunkerRobList);
		for (Map row : rows) {
			BunkerRequestBean bean = new BunkerRequestBean();
			String id = (String) row.get("id");
			bean.setId(id);
			bean.setVesselCode((String) row.get("vesselCode"));
			bean.setVoyageCode((String) row.get("voyageCode"));
			bean.setLastPort((String) row.get("lastPort"));
			bean.setLsfo((((BigDecimal) row.get("lsfo")).doubleValue()));
			bean.setLsgo((((BigDecimal) row.get("lsgo")).doubleValue()));
			bean.setVsfo((((BigDecimal) row.get("vsfo")).doubleValue()));
			bean.setVsgo((((BigDecimal) row.get("vsgo")).doubleValue())); 
			bean.setDate((String) row.get("date"));
			bunkerROBList.add(bean);
		 } 	 
 	   } catch (Exception e) { 
		 e.printStackTrace(); 
	 } 
		return bunkerROBList;
	}

	@Override
	public BunkerRequestResultBean getLastPort(String voyage) {
		String lastPort = "";
		BunkerRequestResultBean bunkerRequestBean = new BunkerRequestResultBean();
		try {
			lastPort = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.GET_LAST_PORT,new Object[] {voyage},String.class);
			bunkerRequestBean.setCode(lastPort);
		}catch(Exception e){
			e.printStackTrace();
		}
		return bunkerRequestBean;
	}

	@Override
	public BunkerRequestBean bunkerRObEdit(String requestid) {
		BunkerRequestBean objbean = new BunkerRequestBean();
		try {

			objbean = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.GET_BUNKER_ROB_FOR_EDIT, new Object[] { requestid },
					new BeanPropertyRowMapper<>(BunkerRequestBean.class)); 

		} catch (DataAccessException ae) {
			ae.printStackTrace();
		}

		return objbean;
	}

	@Override
	public BunkerRequestBean updateBunkerROB(BunkerRequestBean objRequestBean, String userId) {
		BunkerRequestBean lBunkerRequest = new BunkerRequestBean();
		boolean isSuccess = false;
		String bunker_id = objRequestBean.getId(); 
		try { 
			  
			int save = jdbcTemplate.update(BunkerRequestQueryUtil.update_bunker_rob_entry,
					new Object[] {objRequestBean.getVesselCode(), objRequestBean.getVoyageCode(),
							objRequestBean.getLastPort(), objRequestBean.getLsfo(), objRequestBean.getLsgo(),objRequestBean.getVsfo(), objRequestBean.getVsgo(),objRequestBean.getDate(),userId,bunker_id});
			if (save > 0) {		 
			lBunkerRequest.setSaveSuccess(true); 
			}
		} catch (Exception e) {
			lBunkerRequest.setSaveSuccess(isSuccess);
			 e.printStackTrace();
		}

		return lBunkerRequest;
	}

	@Override
	public boolean deleteBunkerRob(String requestid) {
		boolean issucces = false; 
		int value = jdbcTemplate.update(BunkerRequestQueryUtil.bunkerRobdelete, requestid); 
		if (value != 0) {
			issucces = true; 
		}

		return issucces;
	}


	
	@Override
	public boolean sendPriceEnquiry(BunkerRequestBean enquiryBean) throws Exception {
	    boolean isSent = false;
	    try {
	        // 1. Get Logged-in User Details for "From" Address
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	        String fromEmail = userDetails.getEmail(); 
	        
	        // 2. Fetch Bunker Request Data (Header and Details)
	        BunkerRequestBean bean = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.GET_BUNKER_APPROVAL_HDR, 
	                new Object[]{enquiryBean.getRequestNo()}, new BeanPropertyRowMapper<>(BunkerRequestBean.class));
	        
	        List<BunkerRequestDetailBean> details = jdbcTemplate.query(BunkerRequestQueryUtil.GET_BUNKER_APPROVAL_DTL, 
	                new Object[]{enquiryBean.getRequestNo()}, new BeanPropertyRowMapper<>(BunkerRequestDetailBean.class));
	        bean.setBreqtables(details);

	        // 3. Construct Email Object
	        final Email email = new Email();
	        email.setFromEmailAddress(fromEmail); 
	        
	        // Split the comma-separated string into the array expected by MailUtility
	        String[] toMailAddress = enquiryBean.getToEmail().split("\\s*,\\s*");
	        email.setToEmailAddress(toMailAddress);
	        
	        email.setSubject("BUNKER PRICE ENQUIRY - " + enquiryBean.getRequestNo() );

	        StringBuilder sb = new StringBuilder();
	        sb.append("<html><body><div style='font-family: Calibri, sans-serif;'>");
	        sb.append("<p>Dear Sir/Madam,</p>");
	        
	        // Header Table (Including Current Vessel Position)
	        sb.append("<table style='border: 1px solid #ddd; border-collapse: collapse; width: 550px;'>");
	        sb.append("<tr><td style='padding:6px; border:1px solid #ddd; background:#f2f2f2; width:200px;'><b>Vessel</b></td><td style='padding:6px; border:1px solid #ddd;'>").append(CommonUtil.returnEmptyForNull(bean.getVessel())).append("</td></tr>");
	        sb.append("<tr><td style='padding:6px; border:1px solid #ddd; background:#f2f2f2;'><b>Voyage</b></td><td style='padding:6px; border:1px solid #ddd;'>").append(CommonUtil.returnEmptyForNull(bean.getVoyage())).append("</td></tr>");
	        sb.append("<tr><td style='padding:6px; border:1px solid #ddd; background:#f2f2f2;'><b>Port of Supply</b></td><td style='padding:6px; border:1px solid #ddd;'>").append(CommonUtil.returnEmptyForNull(bean.getPortofSupply())).append("</td></tr>");
	        sb.append("<tr><td style='padding:6px; border:1px solid #ddd; background:#f2f2f2;'><b>Required Date From</b></td><td style='padding:6px; border:1px solid #ddd;'>").append(CommonUtil.returnEmptyForNull(bean.getRequiredDate())).append("</td></tr>");
	        sb.append("<tr><td style='padding:6px; border:1px solid #ddd; background:#f2f2f2;'><b>Required Date To</b></td><td style='padding:6px; border:1px solid #ddd;'>").append(CommonUtil.returnEmptyForNull(bean.getRequiredDateTo())).append("</td></tr>");
	        // Added Current Vessel Position
	        sb.append("<tr><td style='padding:6px; border:1px solid #ddd; background:#f2f2f2;'><b>Current Vessel Position</b></td><td style='padding:6px; border:1px solid #ddd;'>").append(CommonUtil.returnEmptyForNull(bean.getCurrentVesselPosition())).append("</td></tr>");
	        sb.append("</table><br>");

	        // Details Table
	        sb.append("<b>Bunker Details:</b><br>");
	        sb.append("<table style='border: 1px solid #000; border-collapse: collapse; width: 100%;'>");
	        sb.append("<thead style='background-color: #19a9d5; color: #fff;'><tr>");
	        sb.append("<th style='border: 1px solid #000; padding: 8px;'>Type</th>");
	        sb.append("<th style='border: 1px solid #000; padding: 8px;'>ISO Standard</th>");
	        sb.append("<th style='border: 1px solid #000; padding: 8px;'>Quantity (MT)</th>");
	        sb.append("<th style='border: 1px solid #000; padding: 8px;'>ROB at the time of Requisition (MT)</th>");
	        sb.append("</tr></thead><tbody>");

	        for (BunkerRequestDetailBean detail : bean.getBreqtables()) {
	            if (detail.getQty() != null && detail.getQty() > 0) {
	                sb.append("<tr>");
	                sb.append("<td style='border: 1px solid #ddd; padding: 6px;'>").append(detail.getType()).append("</td>");
	                sb.append("<td style='border: 1px solid #ddd; padding: 6px;'>").append(CommonUtil.returnEmptyForNull(detail.getGrade())).append("</td>");
	                sb.append("<td style='border: 1px solid #ddd; padding: 6px; text-align: right;'>").append(detail.getQty()).append("</td>");
	                // ROB Null Check: Displays empty string if null
	                sb.append("<td style='border: 1px solid #ddd; padding: 6px; text-align: right;'>").append(detail.getRob() == null ? "" : detail.getRob()).append("</td>");
	                sb.append("</tr>");
	            }
	        }
	        sb.append("</tbody></table>");
	        sb.append("<p>Regards,<br>").append(userDetails.getUsername()).append("</p>");
	        sb.append("</div></body></html>");

	        email.setBodyHtml(sb.toString());

	        // Send Email using existing MailUtility
	        new Thread(() -> {
	            try {
	                MailUtility.sendMail(email, "");
	            } catch (Exception e) { e.printStackTrace(); }
	        }).start();

	        isSent = true;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return isSent;
	}
	
}
