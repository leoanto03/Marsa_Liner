package com.feedertech.reports.finance.staffLedger;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
@Repository
public class StaffLedgerDaoImpl implements StaffLedgerDao {
	@Autowired
	JdbcTemplate jdbcTemplate;

	////private final static Logger LOGGER = LoggerFactory.getLogger(PayerMasterDAOImpl.class);
	@Autowired
	DataSource dataSource;

	//@Autowired
	//JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;	
	
	
	@Override
	public List<StaffLedgerBean> getStaffLedgerReport(StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		try {
			objStaffLedgerBean.getFromCode();
			objStaffLedgerBean.getToCode();
			objStaffLedgerBean.getFromDate();
			objStaffLedgerBean.getToDate();
			objStaffLedgerBean.getEmployeeCode();
			String sDynamicQuery = StaffLedgerQueryUtil.GET_STAFF_LEDGER_LIST_PRINT_HDR_FN_CMPNAME_STATUS;//GET_STAFF_LEDGER_LIST_PRINT_HDR_FN - GET_STAFF_LEDGER_LIST_PRINT_HDR_FN_STATUS
			if (objStaffLedgerBean.getEmployeeCode() != null && objStaffLedgerBean.getEmployeeCode() != "") {
				sDynamicQuery = sDynamicQuery + " WHERE employeeCode ='" + objStaffLedgerBean.getEmployeeCode() + "'";
			} else if (objStaffLedgerBean.getFromCode() != null && objStaffLedgerBean.getFromCode() != "" && objStaffLedgerBean.getToCode() != null
					&& objStaffLedgerBean.getToCode() != "") {
				sDynamicQuery = sDynamicQuery + " WHERE employeeCode BETWEEN '" + objStaffLedgerBean.getFromCode() + "' AND '"
						+ objStaffLedgerBean.getToCode() + "'";
			} else if (objStaffLedgerBean.getFromCode() != null && objStaffLedgerBean.getFromCode() != ""
					&& (objStaffLedgerBean.getToCode() == null && objStaffLedgerBean.getToCode() == "")) {
				sDynamicQuery = sDynamicQuery + " WHERE employeeCode >= '" + objStaffLedgerBean.getFromCode() + "'";
			}else{
				sDynamicQuery = sDynamicQuery + " WHERE 1=1";
			}
			
			if (objStaffLedgerBean.getCompanyCode() != null && objStaffLedgerBean.getCompanyCode() != "") {
				sDynamicQuery = sDynamicQuery + " and company ='" + objStaffLedgerBean.getCompanyCode() + "'";
			}
			
			if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("Y")){
				sDynamicQuery = sDynamicQuery + " and sm.status like 'Y'";
			}else if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("N")){
				sDynamicQuery = sDynamicQuery + " and sm.status like 'N'";
			}/*else if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("A")){
				sDynamicQuery = sDynamicQuery + " and status like '%'";
			}*/
			//System.out.println("Called"+objStaffLedgerBean.getIsActive());
			sDynamicQuery =sDynamicQuery +" order by employeeName";
			System.out.println(sDynamicQuery);
			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery, new Object[] { objStaffLedgerBean.getCompanyCode(),objStaffLedgerBean.getFromDate(), objStaffLedgerBean.getToDate()},
					new BeanPropertyRowMapper<StaffLedgerBean>(StaffLedgerBean.class));

			try {
				StaffLedgerBean beanLog = new StaffLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0372","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lStaffLedgerList;
	}

	@Override
	public List<SelectivityBean> getActiveEmployeeList(String company) {
		List<SelectivityBean> lStaffList = new ArrayList<SelectivityBean>();
		try {
			String sDynamicQuery = StaffLedgerQueryUtil.GET_EMPLOYEE_LIST;
			
			lStaffList = jdbcTemplate.query(sDynamicQuery,
					new Object[] { company.toUpperCase() },new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (DataAccessException e) {

		}
		return lStaffList;
	}
	
	@Override
	public List<SelectivityBean> getCompanyList(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<SelectivityBean> lCompanyList = new ArrayList<SelectivityBean>();
		try {
			lCompanyList = jdbcTemplate.query(StaffLedgerQueryUtil.GETCOMPANYUSERLISTSTAFFMAST, new Object[] {},
					new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));//GETCOMPANYUSERLIST
		} catch (DataAccessException e) {
			////LOGGER.error("Error in Port LIST", e);
		}
		return lCompanyList;
	}

	@Override
	public List<StaffLedgerBean> getstaffLedgerDtlReport(StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		try {
			String sDynamicQuery = StaffLedgerQueryUtil.GET_STAFF_LEDGER_LIST_PRINT_DTL;

			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objStaffLedgerBean.getFromDate(), objStaffLedgerBean.getToDate(), objStaffLedgerBean.getFilterEmployeeCode() },
					new BeanPropertyRowMapper<StaffLedgerBean>(StaffLedgerBean.class));
		} catch (DataAccessException e) {

		}
		return lStaffLedgerList;
	}
	
	@Override
	public List<StaffLedgerBean> getstaffLedgerEmpList(String company, String employee, String status) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		try {
			String sDynamicQuery = StaffLedgerQueryUtil.GET_STAFF_LEDGER_EMP_LIST;
			if(status.equalsIgnoreCase("Y")){
				sDynamicQuery += " where status like 'Y' ";
			}else if(status.equalsIgnoreCase("N")){
				sDynamicQuery += " where status like 'N' ";
			}/*else if(status.equalsIgnoreCase("A")){
				sDynamicQuery += " where status like '%' ";
			}*/
			
			if(company != null && company != ""){ 
				sDynamicQuery += " and company like '"+company+"%' ";
			}
			if(employee != null && employee != ""){
				sDynamicQuery += " and acct_code like '"+employee+"' ";
			}
			
			sDynamicQuery += " order by employeename asc";
			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery,new BeanPropertyRowMapper<StaffLedgerBean>(StaffLedgerBean.class));
		} catch (DataAccessException e) {

		}
		return lStaffLedgerList;
	}
	
	@Override
	public List<StaffLedgerBean> editstaffLedgerEmpList(String status, String empCode) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<StaffLedgerBean>();
		try {
			/*jdbcTemplate.update(UserMasterQueryUtil.INSERT_COMPANY_TO_COMPANY, new Object[] { toCompUserId, fromCompUserId });*/
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if((status.equalsIgnoreCase("Y") || status.equalsIgnoreCase("N")) && (empCode !=null || empCode !="")){
				jdbcTemplate.update(StaffLedgerQueryUtil.EDIT_STAFF_LEDGER_EMP_LIST, new Object[] { status, empCode});	
				System.out.println("update" + status +" "+ empCode+" User id="+userId );
				UpdateMail(status, userDetails.getUserId(),empCode);
			}		
			
			String sDynamicQuery = StaffLedgerQueryUtil.GET_STAFF_LEDGER_EMP_LIST;

			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery,new BeanPropertyRowMapper<StaffLedgerBean>(StaffLedgerBean.class));
		} catch (DataAccessException e) {

		}
		return lStaffLedgerList;
	}

	@Override
	public List<StaffLedgerBean> getStaffLedgerList(StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lGeneralLedgerMainList = new ArrayList<StaffLedgerBean>();
		try {
			List<StaffLedgerBean> lGeneralLedgerHdrList = new ArrayList<StaffLedgerBean>();
			lGeneralLedgerHdrList = getStaffLedgerReport(objStaffLedgerBean);

			for (StaffLedgerBean objStaffHdrLedgerBean : lGeneralLedgerHdrList) {
				List<StaffLedgerBean> lStaffLedgerDtlList = new ArrayList<StaffLedgerBean>();
				objStaffHdrLedgerBean.setFromDate(objStaffLedgerBean.getFromDate());
				objStaffHdrLedgerBean.setToDate(objStaffLedgerBean.getToDate());
				objStaffHdrLedgerBean.setCompanyCode(objStaffLedgerBean.getCompanyCode());
				objStaffHdrLedgerBean.setFilterEmployeeCode(objStaffHdrLedgerBean.getEmployeeCode());
				lStaffLedgerDtlList = getstaffLedgerDtlReport(objStaffHdrLedgerBean);

				objStaffHdrLedgerBean.setlStaffDtlList(lStaffLedgerDtlList);
				lGeneralLedgerMainList.add(objStaffHdrLedgerBean);
			}
		} catch (DataAccessException e) {
		}
		return lGeneralLedgerMainList;
	}

	@Override
	public StaffLedgerResultBean getStaffLedgerReportPrint(StaffLedgerBean objStaffLedgerBean) {
		StaffLedgerResultBean objResultBean = new StaffLedgerResultBean();
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<>();
		List<StaffLedgerBean> lStaffLedgerDtlList = new ArrayList<>();

		try {
			objStaffLedgerBean.getFromCode();
			objStaffLedgerBean.getToCode();
			objStaffLedgerBean.getFromDate();
			objStaffLedgerBean.getToDate();
			objStaffLedgerBean.getEmployeeCode();
			String sDynamicQuery = StaffLedgerQueryUtil.GET_STAFF_LEDGER_LIST_PRINT_HDR_FN_CMPNAME_STATUS;//GET_STAFF_LEDGER_LIST_PRINT_HDR_FN - GET_STAFF_LEDGER_LIST_PRINT_HDR_FN_STATUS
			if (objStaffLedgerBean.getEmployeeCode() != null && objStaffLedgerBean.getEmployeeCode() != "") {
				sDynamicQuery = sDynamicQuery + " WHERE employeeCode ='" + objStaffLedgerBean.getEmployeeCode() + "'";
			} else if (objStaffLedgerBean.getFromCode() != null && objStaffLedgerBean.getFromCode() != "" && objStaffLedgerBean.getToCode() != null
					&& objStaffLedgerBean.getToCode() != "") {
				sDynamicQuery = sDynamicQuery + " WHERE employeeCode BETWEEN '" + objStaffLedgerBean.getFromCode() + "' AND '"
						+ objStaffLedgerBean.getToCode() + "'";
			} else if (objStaffLedgerBean.getFromCode() != null && objStaffLedgerBean.getFromCode() != ""
					&& (objStaffLedgerBean.getToCode() == null && objStaffLedgerBean.getToCode() == "")) {
				sDynamicQuery = sDynamicQuery + " WHERE employeeCode >= '" + objStaffLedgerBean.getFromCode() + "'";
			}else{
				sDynamicQuery = sDynamicQuery + " WHERE 1=1";
			}
			
			if (objStaffLedgerBean.getCompanyCode() != null && objStaffLedgerBean.getCompanyCode() != "") {
				sDynamicQuery = sDynamicQuery + " and company ='" + objStaffLedgerBean.getCompanyCode() + "'";
			}
			
			if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("Y")){
				sDynamicQuery = sDynamicQuery + " and sm.status like 'Y'";
			}else if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("N")){
				sDynamicQuery = sDynamicQuery + " and sm.status like 'N'";
			}/*else if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("A")){
				sDynamicQuery = sDynamicQuery + " and status like '%'";
			}*/

			sDynamicQuery =sDynamicQuery +" order by employeeName";
			
			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery, new Object[] {objStaffLedgerBean.getCompanyCode(),objStaffLedgerBean.getFromDate(), objStaffLedgerBean.getToDate()},
					new BeanPropertyRowMapper<>(StaffLedgerBean.class));

			for (StaffLedgerBean objBean : lStaffLedgerList) {
				double totalbc = 0, totaltc = 0;
				lStaffLedgerDtlList = getstaffLedgerDtlReportPrint(objBean, objStaffLedgerBean);
				objBean.setlStaffDtlList(lStaffLedgerDtlList);
				for (StaffLedgerBean dtlBean : objBean.getlStaffDtlList()) {
					double totalBcAmt = dtlBean.getBcDebit() - dtlBean.getBcCredit();
					double totalTcAmt = dtlBean.getTcDebit() - dtlBean.getTcCredit();
					totalbc = totalbc + totalBcAmt;
					totaltc = totaltc + totalTcAmt;
				}
				objBean.setTotalBCAmount(totalbc);
				objBean.setTotalTCAmount(totaltc);
			}

			objStaffLedgerBean.setlStaffHdrList(lStaffLedgerList);
			objResultBean.setObjStaffLedger(objStaffLedgerBean);
			// objResultBean.setlStaffLedger(lStaffLedgerList);
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	public List<StaffLedgerBean> getstaffLedgerDtlReportPrint(StaffLedgerBean objStaffLedgerBean, StaffLedgerBean objBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<>();
		try {
			String sDynamicQuery = StaffLedgerQueryUtil.GET_STAFF_LEDGER_LIST_PRINT_DTL;

			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery,
					new Object[] { objBean.getFromDate(), objBean.getToDate(), objStaffLedgerBean.getEmployeeCode() },
					new BeanPropertyRowMapper<>(StaffLedgerBean.class));
		} catch (DataAccessException e) {

		}
		return lStaffLedgerList;
	}

	@Override
	public List<StaffLedgerBean> getConsolidatedStaffLedgerList(StaffLedgerBean objStaffLedgerBean) {
		List<StaffLedgerBean> lStaffLedgerList = new ArrayList<>();
		try {
			String sDynamicQuery = StaffLedgerQueryUtil.GET_CONSOLIDATED_STAFF_DATA;

			if (objStaffLedgerBean.getEmployeeCode() != "") {
				sDynamicQuery += " AND subaccountcode = '" + objStaffLedgerBean.getEmployeeCode() + "'";
			}
			
			if (objStaffLedgerBean.getCompanyCode() != null && objStaffLedgerBean.getCompanyCode() != "") {
				sDynamicQuery = sDynamicQuery + " and company ='" + objStaffLedgerBean.getCompanyCode() + "'";
			}
			
			
			/*if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("Y")){
				sDynamicQuery += " and SM.status = 'Y'";
				//System.out.println("Active");
			}*/
			
			if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("Y")){
				sDynamicQuery = sDynamicQuery + " and SM.status like 'Y'";
			}else if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("N")){
				sDynamicQuery = sDynamicQuery + " and SM.status like 'N'";
			}/*else if(objStaffLedgerBean.getIsActive().equalsIgnoreCase("A")){
				sDynamicQuery = sDynamicQuery + " and SM.status like '%'";
			}*/
			//System.out.println("status:"+objStaffLedgerBean.getIsActive());

			sDynamicQuery += " order by mainAccountCode,subAccountCode,transactionDate ";
			System.out.println(sDynamicQuery);
			lStaffLedgerList = jdbcTemplate.query(sDynamicQuery, new Object[] { objStaffLedgerBean.getFromDate(), objStaffLedgerBean.getToDate() },
					new BeanPropertyRowMapper<>(StaffLedgerBean.class));
		} catch (DataAccessException e) {

		}
		return lStaffLedgerList;
	}
	
	
	private void UpdateMail(String status, String userId,String customerCode) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String query1="";
            String date="";
            String name="";
            query="select now()::date from staff_master where acct_code='"+customerCode+"'";
            query1="select name from staff_master where acct_code='"+customerCode+"'";

	System.out.println("<== Mail Function Calls ==>");		
            JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			date = jdbcTemplate.queryForObject(query, String.class);
			name = jdbcTemplate.queryForObject(query1, String.class);

			mailid = "appsupport@marsaocean.com";
			String[] to = { "appsupport@marsaocean.com","sgopes@gmail.com" };
			String[] toCCMailIds = {"support@paragondynamics.in"};
			String[] BCC = { "appsupport@marsaocean.com" };
			
			String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(toCCMailIds);
			email.setBccEmailAddress(BCC);
			email.setSubject("STAFF MASTER - UPDATE");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Nagaraj/Mithu,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">Staff Master has been Updated" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">STAFF ID</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">UPDATED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
//			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > " + "<a href=\"";

			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + name + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerCode + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + status +"</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(userDetails.getUsername()+"-" +userId) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, path);
		System.out.println("Mail sent succ");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
}
