package com.feedertech.commercial.bunkerRateSurvayor.surveyorNotification;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.commercial.purchaseOrder.PurchaseOrderBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class SurveyorNotificationDAOImpl implements SurveyorNotificationDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SurveyorNotificationDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public SurveyorNotificationResultBean getSurveyorNotificationList(String formCode, String userId) throws Exception {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		List<SurveyorNotificationBean> surveyorNotificationList = new ArrayList<>();
		List<SelectivityBean> surveyorList = new ArrayList<>();
		try {
			//SELECT_BUNKER_NOTIFICATION_LIST
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			surveyorNotificationList = jdbcTemplate.query(SurveyorNotificationQueryUtil.SELECT_BUNKER_NOTIFICATION_NTARGD_LIST,
					new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(SurveyorNotificationBean.class));
			for (SurveyorNotificationBean notificationBean : surveyorNotificationList) {
				if (notificationBean.getPort() != null) {
					surveyorList = jdbcTemplate.query(SurveyorNotificationQueryUtil.SELECT_SURVEYOR_LIST, new Object[] { notificationBean.getPort() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
					notificationBean.setSurveyorList(surveyorList);
				}
			}
			notificationResultBean.setSurveyorNotificationList(surveyorNotificationList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0314","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return notificationResultBean;

	}
	
	@Override
	public SurveyorNotificationResultBean getSurveyorNotificationArgdList(String formCode, String userId) throws Exception {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		List<SurveyorNotificationBean> surveyorNotificationList = new ArrayList<>();
		List<SelectivityBean> surveyorList = new ArrayList<>();
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			surveyorNotificationList = jdbcTemplate.query(SurveyorNotificationQueryUtil.SELECT_BUNKER_NOTIFICATION_ARGD_LIST,
					new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(SurveyorNotificationBean.class));
			for (SurveyorNotificationBean notificationBean : surveyorNotificationList) {
				if (notificationBean.getPort() != null) {
					surveyorList = jdbcTemplate.query(SurveyorNotificationQueryUtil.SELECT_SURVEYOR_LIST, new Object[] { notificationBean.getPort() },
							new BeanPropertyRowMapper<>(SelectivityBean.class));
					notificationBean.setSurveyorList(surveyorList);
				}
			}
			notificationResultBean.setSurveyorNotificationList(surveyorNotificationList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;

	}
	
	@Override
	public SurveyorNotificationResultBean getSurveyorReportList(String fromDate, String toDate,String surveyorId) throws Exception {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		List<SurveyorNotificationBean> surveyorNotificationList = new ArrayList<>();
		List<SelectivityBean> surveyorList = new ArrayList<>();
		String whereCon = "";
		try {
			
			java.sql.Date fDate=null;
			java.sql.Date tDate=null;
			
			if(!fromDate.trim().equals(""))
			{
				Date date1 = new SimpleDateFormat("dd/MM/yyyy").parse(fromDate);
				fDate=new java.sql.Date(date1.getTime());
			}
			if(!toDate.trim().equals(""))
			{
				Date date2 = new SimpleDateFormat("dd/MM/yyyy").parse(toDate);
				tDate=new java.sql.Date(date2.getTime());
			}

			//if(surveyorId=="")	surveyorId = null;
			
			
			if(fromDate.trim().equals("") && toDate.trim().equals("") && surveyorId.trim().equals("")){
				whereCon = " and null is null ";
			}else if(!fromDate.trim().equals("") && !toDate.trim().equals("") && !surveyorId.trim().equals("")){
				whereCon = " and PURCHASE_ORDER_DT  >= '"+ fDate +"' and PURCHASE_ORDER_DT  <= '"+ tDate +"' and m_name = '"+ surveyorId +"' ";
			}else if(!fromDate.trim().equals("") && !toDate.trim().equals("") && surveyorId.trim().equals("")){
				whereCon = " and PURCHASE_ORDER_DT  >= '"+ fDate +"' and PURCHASE_ORDER_DT  <= '"+ tDate +"' ";
			}else if(!fromDate.trim().equals("") && toDate.trim().equals("") && surveyorId.trim().equals("")){
				whereCon = " and PURCHASE_ORDER_DT  >= '"+ fDate +"' ";
			}else if(fromDate.trim().equals("") && !toDate.trim().equals("") && surveyorId.trim().equals("")){
				whereCon = " and PURCHASE_ORDER_DT  <= '"+ tDate +"' ";
			}else if(fromDate.trim().equals("") && toDate.trim().equals("") && !surveyorId.trim().equals("")){
				whereCon = " and m_name = '"+ surveyorId +"' ";
			}else if(!fromDate.trim().equals("") && toDate.trim().equals("") && !surveyorId.trim().equals("")){
				whereCon = " and PURCHASE_ORDER_DT  >= '"+ fDate +"' and m_name = '"+ surveyorId +"' ";
			}else if(fromDate.trim().equals("") && !toDate.trim().equals("") && surveyorId.trim().equals("")){
				whereCon = " and PURCHASE_ORDER_DT  <= '"+ tDate +"' and m_name = '"+ surveyorId +"'  ";
			}
			
			
			String BUNKER_SURVEYOR_REPORT_LIST = " select distinct * from (SELECT PURCHASE_ORDER_NO as purchaseOrderNo, "
					+ "PURCHASE_REF_NO AS bunkerConf, TO_CHAR(PURCHASE_ORDER_DT,'dd/mm/yyyy') AS supplierDate, REQUEST_NO as requestNo, "
					+ "(SELECT VENDOR_NAME FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS supplierName, SUPPLIER_ID as supplierCode, "
					+ "SUPPLIED_DT AS supplyDate, bca.BUN_QUO_NO as bunkerQuotId, "
					+ "(SELECT vessel_name FROM vessel_master WHERE Vessel_Code=VESSEL_ID) AS vessel, VESSEL_ID as vesselId, VOYAGE_ID AS voyage, "
					+ "pbs.CONTACT_PERSON as contactPerson, remarks as remarks, VERIFY_REMARKS as verifyRemarks, VERIFY_FLAG as verifyFlag, "
					+ "(SELECT (VENDOR_ADDRESS) FROM vendor_master WHERE VENDOR_CODE=SUPPLIER_ID) AS address, SUPPLIED_PORT AS port, "
					+ "bca.bun_ref_no bunkerRefNo, bs.manage_id manageId, surname.VENDOR_NAME manageName ,filePath,m_name as surveyorCode FROM "
					+ "po_bunker_supplied pbs inner join bunkerconfirm_approve bca on bca.BUN_REF_NO = pbs.PURCHASE_REF_NO "
					+ "left join bunker_surveyor bs on bca.bun_ref_no=bs.bun_ref_no  left join MANAGE_SURVEYOR ms on "
					+ "ms.manage_id=bs.manage_id "
					+ "left join vendor_master surname on surname.vendor_code = ms.m_name inner join view_user_rights_for_list ur on "
					+ "ur.company_code=pbs.company_code where po_cancel is null "+whereCon+" and bs.manage_id is not null ) t order by bunkerConf desc";
			
			
			
			surveyorNotificationList = jdbcTemplate.query(BUNKER_SURVEYOR_REPORT_LIST,
					 new BeanPropertyRowMapper<>(SurveyorNotificationBean.class));
			notificationResultBean.setSurveyorNotificationList(surveyorNotificationList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0315","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return notificationResultBean;

	}

	@Override
	public SurveyorNotificationResultBean arrangeSurveyor(SurveyorNotificationBean notificationBean) throws Exception {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {
			if (notificationBean.getManageId() != null && notificationBean.getBunkerRefNo() != null && !notificationBean.getBunkerRefNo().isEmpty()) {
				jdbcTemplate.update(SurveyorNotificationQueryUtil.INSERT_BUNKER_SURVEYOR, notificationBean.getManageId(),
						notificationBean.getBunkerRefNo());
				String manageName = jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.SELECT_MANAGE_NAME_BY_ID,
						new Object[] { notificationBean.getManageId() }, String.class);
				notificationResultBean.setManageName(manageName);
				notificationResultBean.setSuccess(true);
				email(notificationBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}
	
	@Override
	public SurveyorNotificationResultBean arrangeWithoutSurveyor(SurveyorNotificationBean notificationBean) throws Exception {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {
			
			if (notificationBean.getManageId() != null && notificationBean.getBunkerRefNo() != null && !notificationBean.getBunkerRefNo().isEmpty()) {
				jdbcTemplate.update(SurveyorNotificationQueryUtil.INSERT_BUNKER_SURVEYOR, notificationBean.getManageId(),
						notificationBean.getBunkerRefNo());
				String manageName = jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.SELECT_MANAGE_NAME_BY_ID,
						new Object[] { notificationBean.getManageId() }, String.class);
				notificationResultBean.setManageName(manageName);
				notificationResultBean.setSuccess(true);
				
			}else if (notificationBean.getBunkerRefNo() != null && !notificationBean.getBunkerRefNo().isEmpty()) {
				jdbcTemplate.update(SurveyorNotificationQueryUtil.INSERT_BUNKER_SURVEYOR, 0,
						notificationBean.getBunkerRefNo());
				notificationResultBean.setManageName("-");
				notificationResultBean.setSuccess(true);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}
	

	@Override
	public SurveyorNotificationResultBean resendMailArrangedSurveyor(SurveyorNotificationBean notificationBean) {
		SurveyorNotificationResultBean notificationResultBean = new SurveyorNotificationResultBean();
		try {
			if (notificationBean.getManageId() != null && notificationBean.getBunkerRefNo() != null && !notificationBean.getBunkerRefNo().isEmpty()) {

				String manageName = jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.SELECT_MANAGE_NAME_BY_ID,
						new Object[] { notificationBean.getManageId() }, String.class);
				notificationResultBean.setManageName(manageName);
				notificationResultBean.setSuccess(true);
				email(notificationBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return notificationResultBean;
	}

	public boolean email(SurveyorNotificationBean notificationBean) throws Exception {
		boolean isSuccess = false;
		int iCount = 1;
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
			
			String companyCode =   jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.getCompanyCode, new Object[] { notificationBean.getRequestNo() }, String.class);


			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));
			SurveyorNotificationBean surveyorDtl = jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.GET_SURVEYOR_MAIL_ID,
					new Object[] { notificationBean.getManageId() },
					new BeanPropertyRowMapper<>(SurveyorNotificationBean.class));
			List<SurveyorNotificationBean> bunkerDtl = jdbcTemplate.query(SurveyorNotificationQueryUtil.SELECT_GRADE_QTY,
					new Object[] { notificationBean.getPurchaseOrderNo() },
					new BeanPropertyRowMapper<>(SurveyorNotificationBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = surveyorDtl.getMailId();
			String[] toMailAddress =  getMailIdSeparate(toMailIds) ;
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);

			if("C0001".equalsIgnoreCase(companyCode)){
				String toCCMailIds = "";
				if(notificationBean.getPort().contains("JEA")){
					 toCCMailIds = "appsupport@marsaocean.com";
				}else{
					 toCCMailIds = "appsupport@marsaocean.com";
				}
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
			  	email.setCcEmailAddress(ccEmailAddress);
			}else{
				String toCCMailIds = "appsupport@marsaocean.com";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
			 	email.setCcEmailAddress(ccEmailAddress);
			}
			

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + CommonUtil.returnEmptyForNull(surveyorDtl.getContactPerson()) + ",</div><br><br>");
			sb.append("<div style=\"width:100%\">Please be informed, we appoint " + "<b>" + CommonUtil.returnEmptyForNull(surveyorDtl.getManageName())
					+ "</b>" + " as the bunker quantity surveyor as per below details</div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">S/NO</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">VESSEL NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">PORT</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">ETA</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">TYPE</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">QUANTITY</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">SUPPLIER</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">MODE OF SUPPLY</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">REMARKS</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			for (SurveyorNotificationBean bunkerDtlBean : bunkerDtl) {
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + iCount + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + notificationBean.getVessel() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + notificationBean.getPort() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(notificationBean.getSupplyDate()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(bunkerDtlBean.getGrade()) + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + bunkerDtlBean.getQuantity() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + notificationBean.getSupplierName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + "By Barge" + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
						+ CommonUtil.returnEmptyForNull(notificationBean.getRemarks()) + "</td>";
				sTrHtml += "</tr> ";

				trTag = trTag + sTrHtml;

				iCount++;
			}
			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Please confirm your surveyor’s attendance...</p><br><br>");
			
			sb.append("<div style=\"width:100%\"><U>NOTE :- " + "</U> <br>" + 
					"1. Surveyor should board the vessel immediately on berthing with liaise of our Ops/ Agency team and do the pre-sounding of the vessel.<br>"
		           + "2. Surveyor has to make sure that all samples have taken from vessel’s manifold.<br> "
		           + "3. All Pre & Post soundings of vessel as well as Barge should be taken physically by the surveyor and do not take vessel crew’s figures.<br>"
		           + "4. If you experience any of the following case during the survey, you can call us immediately (24x7) to resolve the issues.<br>"
		           + "   (Bunker Shortage or Cappuccino Effect on bunker supplied , Bunker Quantity Mis-Match on Barge or vessel before & after Supply,   Split up supply from more than one barge, <br>"
		           + "   Barge delays , Problem with crew or any unusual situations on board. Etc.)<br>"
		           + "5. At no point Master or surveyor should sign the BDN copy without solving the problem if any arise. </div><br><br>");
			
			sb.append("<p style=\"width:50%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards <br>");
			
			if("E536".equalsIgnoreCase(userDetail.getUserId()) ){
			sb.append(" Prabhu R L"	+ "<br>" + "Commercial Executive" + "</p>");
			} 
			else if ("E411".equalsIgnoreCase(userDetail.getUserId())|| "M001".equalsIgnoreCase(userDetail.getUserId())){
				sb.append( "Administrator"+ "<br>" + "Deputy Manager - Commercial" + "</p>");
			}
			else{
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName().toLowerCase())
				+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			} 
			//
			 if("E411".equalsIgnoreCase(userDetail.getUserId())|| "M001".equalsIgnoreCase(userDetail.getUserId())){
			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">"
					+ "Marsa Liner Shipping LLC" +   "<br>" + "Building No.4, Third Floor, Bay square, Business Bay," + "<br>" + "Dubai - UAE" + "<br>"  
					+ "T: +9714 3663838, Ext: 221" +"<br> F: +9714 4522249"
					+ "<br>M: " + "+97150 6580645" + "<br> http://www.marsaocean.com" + "</p>");
			}
			 else if("E536".equalsIgnoreCase(userDetail.getUserId())){
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">"
						+ "Marsa Liner Shipping LLC" +   "<br>" + "Building No.4, Third Floor, Bay square, Business Bay," + "<br>" + "Dubai - UAE" + "<br>" 
						+ "T: +9714 3663838, Ext: 210 "+"<br> F: +971 4 - 4522249"  
						+ "<br>HP: " + "+971501892411" + "<br> http://www.marsaocean.com" + "</p>" );
				}
			 else{
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
				sb.append("<address style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</address>");
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone())
						+ "<br>F: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "</p>");
			}
			 
		 
			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(notificationBean.getVessel()) + " - Bunker Quantity Survey");

		 MailUtility.sendMail(email, path);
			isSuccess = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	/**
	 * Get Comma Separated Mail Id's
	 * 
	 * @param emailids1
	 * @return
	 */
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	@Override
	public boolean uploadFile(SurveyorNotificationBean objSurveyorNotificationBean) throws CustomException {
		boolean issucces = false;
		int value = 1;
		try {
			value = jdbcTemplate.update(SurveyorNotificationQueryUtil.SUpadatesurveyorUploadFile, new Object[] {
					objSurveyorNotificationBean.getFilePath(), objSurveyorNotificationBean.getEmpId(), objSurveyorNotificationBean.getBunkerConf() });

			if (value != 0) {
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public String downloadfile(String bcNo) {
		String filePath = "";
		try {
			filePath = jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.sgetDownloadFileePath, new Object[] { bcNo }, String.class);

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
		}
		return filePath;
	}

	@Override
	public SurveyorNotificationResultBean sendMailToMaster(SurveyorNotificationBean notificationBean) {
		SurveyorNotificationResultBean objSurveyorNotificationResultBean = new SurveyorNotificationResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));
			
			List<PurchaseOrderBean> purchaseDtlList = new ArrayList<>();
			purchaseDtlList = jdbcTemplate.query(SurveyorNotificationQueryUtil.GET_BUNKERCONF_PO_SUPPLY_DETAILS_FOR_MAIL, new Object[] { notificationBean.getBunkerConf() },
					new BeanPropertyRowMapper<>(PurchaseOrderBean.class));
			
			SurveyorNotificationBean surveyorDtl = jdbcTemplate.queryForObject(SurveyorNotificationQueryUtil.GET_SURVEYOR_MAIL_ID_by_BCNO,
					new Object[] { notificationBean.getBunkerConf() },
					new BeanPropertyRowMapper<>(SurveyorNotificationBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = notificationBean.getEmailId(); 
			String[] toMailAddress =  getMailIdSeparate(toMailIds) ;
			email.setFromEmailAddress(fromEmailId);
			email.setToEmailAddress(toMailAddress);

				String toCCMailIds = "appsupport@marsaocean.com";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
				 email.setCcEmailAddress(ccEmailAddress);
			 
			

			StringBuffer sb = new StringBuffer();
			String path = "";
			String grade="";
			for (PurchaseOrderBean objBean : purchaseDtlList) {
				if("".equalsIgnoreCase(grade)){
					grade =objBean.getGrade();
				}else{
					grade =grade+","+objBean.getGrade();
				}
				
			}

			sb.append("<html><body>");
			sb.append("<div>Dear Capt.,</div><br> ");
			sb.append("<div>Good day,</div><br> ");
			sb.append("<div style=\"width:100%\">Please be informed, we have arranged "+grade+" for your Good Vessel. Details as below. "  + " </div><br>");
			sb.append("<div style=\"width:100%\">Please confirm receipt and understanding. "  + " </div><br>");
			String divTag = "";
			String port="";
			for (PurchaseOrderBean objBean : purchaseDtlList) {
				String sDivHtml = "";
				port = objBean.getPort();
				if (objBean.getTypeOfFuel().equalsIgnoreCase("Fuel Oil")) {
					sDivHtml += "<p>"+/*"<p style=\"padding-left: 45px;\">"+*/
				"Type : " + objBean.getGrade() + " mt" +" <br>";
					sDivHtml += "Qty : " + objBean.getSupplyQty() + "<br>";
					sDivHtml += "Supply Port  : " + objBean.getPort() + "<br>";
					sDivHtml += "Supply date : " + objBean.getSupplyDate() + " - " + objBean.getSupplyDateto() + "<br>";
					sDivHtml += "Bunker Supplier : " + objBean.getSupplierName() + "<br>";
					sDivHtml += "Supplier Mail ID :" +   objBean.getMailId()  + "</p><br>";
				} else if (objBean.getTypeOfFuel().equalsIgnoreCase("Gas Oil")) {
					sDivHtml += "<p>"+/*"<p style=\"padding-left: 45px;\">"+*/
				"Type : " + objBean.getGrade() + " mt" +"<br>";
					sDivHtml += "Qty : " + objBean.getSupplyQty() + "<br>";
					sDivHtml += "Supply Port  : " + objBean.getPort() + "<br>";
					sDivHtml += "Supply date : " + objBean.getSupplyDate() + " - " + objBean.getSupplyDateto() + "<br>";
					sDivHtml += "Bunker Supplier : " + objBean.getSupplierName() + "<br>";
					sDivHtml += "Supplier Mail ID :" +   objBean.getMailId()  + "</p><br>";
				} else {
					 
					sDivHtml += "<p>"+/*"<p style=\"padding-left: 45px;\">"+*/
					"Type : " + objBean.getGrade() + " mt" +" <br>";
					sDivHtml += "Qty : " + objBean.getSupplyQty() + "<br>";
					sDivHtml += "Supply Port  : " + objBean.getPort() + "<br>";
					sDivHtml += "Supply date : " + objBean.getSupplyDate() + " - " + objBean.getSupplyDateto() + "<br>";
					sDivHtml += "Bunker Supplier : " + objBean.getSupplierName() + "<br>";
					sDivHtml += "Supplier Email ID :" +   objBean.getMailId()  + "</p><br>";
					
				}


				divTag = divTag + sDivHtml;
			}
		 
			
			String sDivHtml1 = "";
			
			sDivHtml1 += "<p>"+"Bunker Qty Surveyor: " + surveyorDtl.getManageName()  +" <br>";
			sDivHtml1 += "Surveyor mail ID : " + surveyorDtl.getMailId() + "</p><br><br>";
			
			divTag = divTag + sDivHtml1 ;
			
			sb.append(divTag);
			
			String[] words = notificationBean.getEmailNotes().trim().split("\\.(?!\\d)"); 
              
			sb.append("<div style=\"width:100%;font-size: 14px;text-align: left;color: #000;\"><u>Note: "+ "</u></b>" + " </div>");
			for (int i = 0; i < words.length; i++){
				sb.append("<div style=\"width:100%;font-size: 14px;text-align: left;color: #000; padding-left: 45px;\"> "+"<b>"+". "+"</b>"+ words[i] +"<br></div>");  
			}
			/*sb.append("<div style=\"width:100%;font-size: 14px;text-align: left;color: #000; padding-left: 45px;\"> "+"<b>"+"."+"</b>"+" Please check if the surveyor is onboard prior to bunkering operation (for the initial soundings)."+"<b>"+" Bunkering should not commence without surveyor onboard"+"</b><br>"+  
			""+"<b>"+"."+"</b>"+" Please send  "+"<b>"+"72/48/24/12/6 hrs notice"+"</b>"+" to the supplier and keep us in copy."+ " <br><br></div>");*/
		 
			
			
			
		/*	sb.append("<div style=\"width:100%;font-size: 14px;text-align: left;color: #000;\">Please note : "+ "</b>" + " </div>");
			sb.append("<div style=\"width:100%;text-align: left;color: #000; padding-left: 45px;\"> 	- send 72/48/24/12/6 hrs notice to the supplier and keep us in copy "+ "</b>" + " </div>");
			sb.append("<div style=\"width:100%;text-align: left;color: #000; padding-left: 45px;\">		- see to it that the surveyor is onboard prior to bunkering operation (for the initial soundings) "+ "</b>" + " </div>");
			sb.append("<div style=\"width:100%;text-align: left;color: #000; padding-left: 45px;\">		- Bunkering should not commence without surveyor onboard. "+ "</b>" + " </div><br>");
			*/
			sb.append("<div style=\"width:100%;font-size: 14px;text-align: left;color: #000;\"><u>Remarks : "+ "</u></b>" + " </div>");
			sb.append("<div style=\"width:100%;font-size: 14px;text-align: left;color: #000; padding-left: 45px;\"> "+"<b>"+"."+"</b>"+ notificationBean.getEmailRemarks()  + "</div><br>");
			
		/*	if("C0001".equalsIgnoreCase(notificationBean.getCompany())){
			sb.append("<div style=\"width:100%;text-align: left;color: #000;\">For further assistance, please contact Ops PIC. "+ "</b>" + " </div><br>");
			}else{
			 sb.append("<div style=\"width:100%;text-align: left;color: #000;\">For further assistance, pls contact Simatech JEA Agents 24hrs number (Mob no. +971 56 536 7822) / (Mob no. +971 56 536 7823) for berthing details. "+ "</b>" + " </div><br>");
			}*/
			 
	 
			sb.append("</body>");

			sb.append("</table></body></html>");

			/*sb.append("<p style=\"width:100%;padding:15px 0 0 0;font-size: 10.0pt;color:#000;\">Please confirm receipt and understanding.</p>");*/
			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");
			if("E536".equalsIgnoreCase(userDetail.getUserId()) || "M001".equalsIgnoreCase(userDetail.getUserId())){
				sb.append(" Prabhu R L"	+ "<br>" + "Commercial Executive" + "</p>");
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;font-size: 10.0pt;color:#000;\">"
						+ "Marsa Liner Shipping LLC" +   "<br>" + "Building No.4, Third Floor, Bay square, Business Bay," + "<br>" + "Dubai - UAE" + "<br>" 
						+ "T: +9714 3663838, Ext: 210 "+"<br> F: +971 4 - 4522249"  
						+ "<br>HP: " + "+971501892411" + "<br> http://www.marsaocean.com" + "</p>" );
			}else{
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName().toLowerCase())
				+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			 
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<address style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</address>");
			 
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone())
							+ "<br>F: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "</p>");
			}
			System.out.println("Html :"+sb.toString());
			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(notificationBean.getVessel()) + " - Bunker Arranged @ "+CommonUtil.returnEmptyForNull(port));
			
			jdbcTemplate.update(SurveyorNotificationQueryUtil.INSERT_BUNKER_SURVEYOR_Capt_dtl, notificationBean.getBunkerConf(),notificationBean.getEmailId(),notificationBean.getEmailRemarks());
		 try {
			MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
		 objSurveyorNotificationResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		

		return objSurveyorNotificationResultBean;
	}
}
