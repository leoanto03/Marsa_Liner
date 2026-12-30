package com.feedertech.common.auditlog;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.employee.empmaster.EmpmasterQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class AuditLogDAOImpl implements AuditLogDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AuditLogDAO.class);
 
	@Autowired
	JdbcTemplate jdbcTemplate;

//	@Autowired
//	MongoTemplate mongoTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public List<AuditLogBean> getAuditLogList(String date, String employeeNo) throws CustomException {
		// TODO Auto-generated method stub
		List<AuditLogBean> auditLogBeanList = new ArrayList<>();
		/*try {
			Query query = new Query();
			if (StringUtils.isNotBlank(date)) {
				query.addCriteria(Criteria.where("createdOn").regex(date));
			}
			if (StringUtils.isNotBlank(employeeNo)) {
				query.addCriteria(Criteria.where("employeeId").is(employeeNo));
			}
			auditLogBeanList = mongoTemplate.find(query, AuditLogBean.class, "audit_log");
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAuditLogList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}*/
		return auditLogBeanList;
	}

	@Override
	public List<SesLogBean> getSesLogList(String date, String employeeNo) throws CustomException {
		// TODO Auto-generated method stub
		List<SesLogBean> sesLogBeanList = new ArrayList<>();
		/*try {
			Query query = new Query();
			if (StringUtils.isNotBlank(date)) {
				query.addCriteria(Criteria.where("createdOn").regex(date));
			}
			if (StringUtils.isNotBlank(employeeNo)) {
				query.addCriteria(Criteria.where("employeeId").is(employeeNo));
			}
			sesLogBeanList = mongoTemplate.find(query, SesLogBean.class, "session_log");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSesLogList", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}*/
		return sesLogBeanList;
	}

	@Override
	public void auditLogForInsertList(Object newObject, String formCode, String tableName, String actionType) {
		try {
			List<AuditLogBean> auditLogList = new ArrayList<AuditLogBean>();
			String ipAddress="";
			try{
				if (newObject.getClass().isAnnotationPresent(AuditLoggableType.class)) {
					AuditLoggableType annotation = newObject.getClass().getAnnotation(AuditLoggableType.class);
					if (annotation.formCode() != null) {
						formCode = annotation.formCode();
					}
		
					if (annotation.tableName() != null) {
						tableName = annotation.tableName().toString();
					}
				}				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				ipAddress=userDetails.getUserIpAddress();
				AuditLogBean auditLog = new AuditLogBean();
				auditLog.setEmployeeId(userDetails.getUserId());
				auditLog.setFormCode(formCode);
				auditLog.setAction(actionType);
				auditLog.setTableName(tableName);
				auditLog.setIpAddrs(ipAddress);
				auditLogList.add(auditLog);
			}catch(Exception e){
				e.printStackTrace();
			}			
			this.insertAuditLog(auditLogList);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in auditLogForInsert", e);
		}
	}
	
	@Override
	public void auditLogForInsert(Object newObject, UserLog userLog, String parentId) {
		/*try {
			List<AuditLogBean> auditLogList = AuditLogUtil.auditLogForInsert(newObject, userLog, parentId);
			this.insertAuditLog(auditLogList);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in auditLogForInsert", e);
		}*/
	}

	@Override
	public void auditLogForUpdate(Object oldObject, Object newObject, UserLog userLog, String parentId) {
		/*try {
			List<AuditLogBean> auditLogList = AuditLogUtil.auditLogForUpdate(oldObject, newObject, userLog, parentId);
			this.insertAuditLog(auditLogList);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in auditLogForUpdate", e);
		}*/
	}

	@Override
	public void auditLogForDelete(Object newObject, UserLog userLog, String parentId) {
		/*try {
			List<AuditLogBean> auditLogList = AuditLogUtil.auditLogForDelete(newObject, userLog, parentId);
			this.insertAuditLog(auditLogList);
		} catch (Exception e) {
			//LOGGER.error("Error in auditLogForDelete", e);
		}*/
	}

	/*@Override
	public void insertAuditLog(List<AuditLogBean> auditLogBeanList) {
		for (AuditLogBean auditLog : auditLogBeanList) {
			// TODO Auto-generated method stub
			try {
				auditLog.setCreatedOn(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SS").format(new Date()));
				auditLog.setLogdateMillis(new Date().getTime());
				mongoTemplate.insert(auditLog, "audit_log");
			} catch (DataAccessException e) {
				//LOGGER.error("Error in insertAuditLog", e);
			}
		}
	}*/
	
	@Override
	public void insertAuditLog(List<AuditLogBean> auditLogBeanList) {
	    String sql = "INSERT INTO audit_log (employee_id, form_code, table_name, field_name, created_on, logdate_millis, action) "
	    		+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

	    for (AuditLogBean auditLog : auditLogBeanList) {
	        try {
	            Timestamp now = new Timestamp(System.currentTimeMillis());
	            long logdateMillis = now.getTime();

	            //String createdOn = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SS").format(new Date());
	            //long logdateMillis = new Date().getTime();
	            //auditLog.setCreatedOn(now);
	            //auditLog.setLogdateMillis(logdateMillis);

	            jdbcTemplate.update(sql,
	                auditLog.getEmployeeId(),
	                auditLog.getFormCode(),
	                auditLog.getTableName(),
	                "",
	                now,
	                logdateMillis,
	                auditLog.getAction()    // assuming these fields exist
	            );

	        } catch (DataAccessException e) {
	            // log the exception
	        }
	    }
	}

	@Override
	public void insertSessionLog(SesLogBean sesLogBean,AuditLogBean bean) {
		
		int countDet = 0;
		String ipAddress = "";
		String browserName = "";
		String browserVer = "";
		Integer sNo = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		mongoTemplate.insert(sesLogBean, "session_log");
		try {			
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EmpmasterQueryUtil.sGetIP,bean.getEmailId());

			for (Map row : rows) {
				ipAddress = (String) row.get("ip_addrs");
				sNo = (int) row.get("s_no");
			}
			
			List<Map<String, Object>> rowss = jdbcTemplate.queryForList(EmpmasterQueryUtil.sGetBrowserDet,bean.getEmailId());

			for (Map row2 : rowss) {
				browserName = (String) row2.get("browserName");
				browserVer = (String) row2.get("browserVersion");
			}
			
			//String ipAddress = jdbcTemplate.queryForObject(EmpmasterQueryUtil.sGetIP,new Object[] { objEmpmasterBean.getEmailId() },new BeanPropertyRowMapper<>(String.class));
			
			List<Map<String, Object>> count = jdbcTemplate.queryForList(EmpmasterQueryUtil.sGetCountDet, bean.getEmailId(),ipAddress );
			
			for (Map row1 : count) {
				countDet = Integer.parseInt(String.valueOf((long) row1.get("count")));
			}
			
			jdbcTemplate.update(EmpmasterQueryUtil.SUpadateUserIp, bean.getBrowserName(),bean.getBrowserVer(),sNo);
			
			if(countDet == 0 && !userDetails.isAgent()) {				
				
				if(browserName == null || browserName.equals("")) {
					browserName = "Others";
				}
				
				if(browserVer == null || browserVer.equals("")) {
					browserVer = " - ";
				}
				
				// String Link = "https://80.227.247.14:8041/MARSALINER/resetpwd/";
				String Link = "https://80.227.247.14:8041/MARSALINER/forgotpwd";
				
				Email email = new Email();
				StringBuffer st = new StringBuffer();
				
				st.append("<html><body>");
				st.append("<h3>Login detected on New Device</h3><br><br>");
				st.append("<div>Dear "+ userDetails.getUsername()+",</div><br><br>");
				st.append("<b>We noticed a new login for your account </b> " + bean.getEmailId()+ "<br><br><br>");
				
				st.append("<b>New Ip : </b>" + ipAddress + "<br>");
				st.append("<b>Previous Browser Name : </b>" + browserName + "<br>");
				st.append("<b>Previous Browser Version : </b>" + browserVer + "<br>");
				st.append("<b>New Browser Name : </b>" + bean.getBrowserName() + "<br>");
				st.append("<b>New Browser Version : </b>" + bean.getBrowserVer() + "<br>");
				
				st.append("<br><br><b> If this wasn't you, we recommend you to </b> <a href='" + Link + "'>" + "Reset your password" + "</a><b> by clicking on this link</b>");
				
				st.append("</body></html>");
				
				
				String from = "appsupport@marsaocean.com";
				String [] tempToEmailId = { userDetails.getEmail().toString() }; 

				email.setSubject("New Device/Location Login Alert!");	
				
				email.setFromEmailAddress(from);
				email.setToEmailAddress(tempToEmailId);
				email.setBodyHtml(st.toString());
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();

			}
			
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in insertAuditLog", e);
		}
		
	}
}
