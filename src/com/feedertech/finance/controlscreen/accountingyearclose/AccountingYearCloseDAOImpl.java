package com.feedertech.finance.controlscreen.accountingyearclose;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountHeadMasterBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class AccountingYearCloseDAOImpl implements AccountingYearCloseDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(AccountingYearCloseDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	
	@Override
	public List<AccountingYearCloseBean> getList() {

		List<AccountingYearCloseBean> list = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AccountingYearCloseQueryUtil.list);
			 
			 for (Map row : rows) {
				AccountingYearCloseBean bean=new AccountingYearCloseBean();
				bean.setFromdate(String.valueOf(row.get("fromdate")));
				bean.setTodate(String.valueOf(row.get("todate")));
				bean.setLocation(String.valueOf(row.get("company_name")));
				bean.setCompanyCode(String.valueOf(row.get("company_code")));

			 	list.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}finally {
			try {
				AccountingYearCloseBean beanLog = new AccountingYearCloseBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return list;
	}
	@Override
	public AccountingYearCloseResultBean save(AccountingYearCloseBean objAccountingYearCloseBean) {
		Integer save = null;
		int val = 1;
		AccountingYearCloseResultBean objCurrencyResult = new AccountingYearCloseResultBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String fromdate = objAccountingYearCloseBean.getFromdate();
			String todate = objAccountingYearCloseBean.getTodate();
		     String multicompany ="";
		     String groupCode="";
				if(objAccountingYearCloseBean.getLocation() !=""){
					String groupCodes[] = objAccountingYearCloseBean.getLocation().split(",");
					for(int i=0;i<groupCodes.length;i++){
							groupCode=groupCodes[i];
							int j = jdbcTemplate.queryForInt(AccountingYearCloseQueryUtil.dateExists, new Object[] { objAccountingYearCloseBean.getFromdate(),objAccountingYearCloseBean.getTodate(),groupCode });
							
							if (j == 0) {
				                    save = jdbcTemplate.update(AccountingYearCloseQueryUtil.save, new Object[] { objAccountingYearCloseBean.getFromdate(),objAccountingYearCloseBean.getTodate(), userDetails.getUserId(), groupCode });
							
									if (save > 0) {
										UserLog userLog = userlogDao.userLogForInsert(objAccountingYearCloseBean, objAccountingYearCloseBean.getFromdate()+"-"+objAccountingYearCloseBean.getTodate(), userDetails.getUserId());
										auditLogDao.auditLogForInsert(objAccountingYearCloseBean, userLog, null);
									}
									objCurrencyResult.setSuccess(true);
									 sendMail(objAccountingYearCloseBean, userDetails.getUserId(),groupCode);
								} else {
									objCurrencyResult.setErrors("Already Account Closed for this period");
									objCurrencyResult.setSuccess(false);

								}
					}
				}
				
			
			



		} catch (DataAccessException e) {

			//LOGGER.error("AccountingYearCloseBean " + e);

		}

		return objCurrencyResult;
	}
	
	
	private void sendMail(AccountingYearCloseBean customerMasterBean, String userId,String groupCode) {
		String mailid = "";
		String bodytext = "";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String shortname="";
            String date="";
            String query1="";
            String query4 = " set datestyle to DMY" ;
          
			jdbcTemplate.execute(query4);
            query="select short_name from company_master where company_code='"+groupCode+"'";
            query1="select to_char(created_dt,'dd/mm/yyyy HH24:MI:SS') from closing_account where fromdate='"+customerMasterBean.getFromdate()+"' and company_code='"+groupCode+"'";
			
            shortname = jdbcTemplate.queryForObject(query, String.class);
            date=jdbcTemplate.queryForObject(query1, String.class);
            
            mailid = "appsupport@marsaocean.com"; 
        	String[] to = {"subhasis@marsagrp.com"};
        	String[] toCCMailIds = {"ashok@marsagrp.com","sgopes@gmail.com","support@paragondynamics.in"};
           
        	String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(toCCMailIds);
		//	email.setBccEmailAddress(BCC);
			email.setSubject("MARSALINER SYSTEM ACCOUNTING PERIOD - LOCK :(" + groupCode+"-"+shortname + ")");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">COMPANY NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">FORM DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">TO DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CREATED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + groupCode+"-"+shortname + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getFromdate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getTodate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> LOCK </td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ userId+"-" +CommonUtil.returnEmptyForNull(userDetails.getUsername()) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			
			sb.append("</tbody>");
			
			sb.append("</table>");
			sb.append("</body>");
			sb.append("\n\n\n\n\n Thanks,\n Team - MARSALINER OCEAN SHIPPING LLC");
			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public AccountingYearCloseResultBean update(AccountingYearCloseBean objAccountingYearCloseBean){
		AccountingYearCloseResultBean objCurrencyResult = new AccountingYearCloseResultBean();
		String startDate = null;
		String endDate = null;
		String companyCode = objAccountingYearCloseBean.getCompanyCode();
		List<AccountingYearCloseBean> AccountingYearCloseBean =new ArrayList<>();
		try{
			String query="set datestyle to DMY";
			jdbcTemplate.execute(query);
			query = jdbcTemplate.queryForObject(AccountingYearCloseQueryUtil.maxdate,new Object[]{companyCode},String.class);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(objAccountingYearCloseBean.getFromdate() != null && objAccountingYearCloseBean.getTodate() != "")
				startDate = objAccountingYearCloseBean.getFromdate();
			if(objAccountingYearCloseBean.getTodate() != null && objAccountingYearCloseBean.getTodate() != "")
				endDate = objAccountingYearCloseBean.getTodate();
			int j = jdbcTemplate.queryForInt(AccountingYearCloseQueryUtil.delcheck,new Object[] {objAccountingYearCloseBean.getTodate(),companyCode});
			AccountingYearCloseBean= jdbcTemplate.query(AccountingYearCloseQueryUtil.rangeCheck,new Object[] {companyCode,query},new BeanPropertyRowMapper<>(AccountingYearCloseBean.class));
			objCurrencyResult.setList(AccountingYearCloseBean);
			if(j==0) {
				sendMail(objAccountingYearCloseBean);
			jdbcTemplate.update(AccountingYearCloseQueryUtil.open_account,new Object[]{objAccountingYearCloseBean.getCompanyCode(),startDate,endDate});
			objCurrencyResult.setSuccess(true);
			}else{
				objCurrencyResult.setErrors("Please delete the maximum closing date period.");
				objCurrencyResult.setSuccess(false);	
			}
		}catch(Exception e){
			LOGGER.error("Error", e);
		}
		return objCurrencyResult;
	}
	
	
	
	
	private void sendMail(AccountingYearCloseBean customerMasterBean) {
		String mailid = "";
		String bodytext = "";
		
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String query="";
            String shortname="";
            String date="";
            String query1="";
            String userId="";
            String query2="";
            String query3="";
            String groupCode="";
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();

			dtf.format(now);
            String query4 = " set datestyle to DMY" ;
     		jdbcTemplate.execute(query4);
            query="select short_name from company_master where company_code='"+customerMasterBean.getCompanyCode()+"'";
            query3="select company_code groupCode from company_master where company_code='"+customerMasterBean.getCompanyCode()+"'";
            query1="select to_char(created_dt,'dd/mm/yyyy HH24:MI:SS') from closing_account where fromdate='"+customerMasterBean.getFromdate()+"' and company_code='"+customerMasterBean.getCompanyCode()+"'";
            query2="select created_by from closing_account where fromdate='"+customerMasterBean.getFromdate()+"' and company_code='"+customerMasterBean.getCompanyCode()+"'";

            shortname = jdbcTemplate.queryForObject(query, String.class);
            groupCode = jdbcTemplate.queryForObject(query3, String.class);
            date=jdbcTemplate.queryForObject(query1, String.class);
            userId=jdbcTemplate.queryForObject(query2, String.class);
            mailid = "appsupport@marsaocean.com"; 
            String[] to = {"subhasis@marsagrp.com"};
        	String[] toCCMailIds = {"ashok@marsagrp.com","sgopes@gmail.com","support@paragondynamics.in"};
        	
        	String path = "";
			Email email = new Email();
			email.setFromEmailAddress(mailid);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(toCCMailIds);
		//	email.setBccEmailAddress(BCC);
			email.setSubject("MARSALINER SYSTEM ACCOUNTING PERIOD - UNLOCK :(" + groupCode+"-"+shortname + ")");

			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append(
					"<div style=\"width:100%\">" + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#42A5F5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">COMPANY NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">FORM DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">TO DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">ACTION DATE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">CREATED BY</th>"
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getCompanyCode()+"-"+shortname + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getFromdate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerMasterBean.getTodate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> UNLOCK </td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + dtf.format(now) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">"
					+ userId+"-" +CommonUtil.returnEmptyForNull(userDetails.getUsername()) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;

			sb.append(trTag);
			
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");
			sb.append("\n\n\n\n\n Thanks,\n Team - MARSALINER OCEAN SHIPPING LLC");
			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, path);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
