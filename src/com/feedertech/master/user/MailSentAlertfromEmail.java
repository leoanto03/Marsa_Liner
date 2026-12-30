package com.feedertech.master.user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.search.ComparisonTerm;
import javax.mail.search.ReceivedDateTerm;
import javax.mail.search.SearchTerm;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("MailSentAlertfromEmail")
public class MailSentAlertfromEmail {

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	private static String scheduleId;
	@Value("${scheduler.MailSentAlertfromEmail}")
	public void setScheduleId(String val) {
		MailSentAlertfromEmail.scheduleId = val;
	}

	
	public void runScheduleJob() throws Exception {
		
		try {
			
			Connection conn = getConnection();
			
			// -- Run Scheduler Only when it is on
			
			PreparedStatement checkIsSchedulerOn = conn.prepareStatement(SchedulerQueryUtil.IS_SCHEDULER_ON);
			checkIsSchedulerOn.setString(1,scheduleId);
			ResultSet schedulerCheckResultSet = checkIsSchedulerOn.executeQuery();
			boolean isSchedulerOn = false;
			if(schedulerCheckResultSet.next()) {
				isSchedulerOn = schedulerCheckResultSet.getBoolean(1);
			}
			if(!isSchedulerOn) {
				return;
			}
			
		} catch(Exception e) {
			System.out.println("Error while checking scheduler on off info");
			e.printStackTrace();
		}
		
		
		System.out.println("************ marsafeeders@gmail.com : mail reading Started ************");
		// Inputs
		
		String host = "imap.gmail.com";
		String port = "993";
		String userName = "marsafeeders@gmail.com";
		String password = "fndeixrylmplemzb";
		//String password = "MARSALINER$new@22";
		
		// server setting
        Properties properties = new Properties();
        properties.put("mail.imap.host", host);
        properties.put("mail.imap.port", port);
 
        // SSL setting
        properties.setProperty("mail.imap.socketFactory.class",
                "javax.net.ssl.SSLSocketFactory");
        properties.setProperty("mail.imap.socketFactory.fallback", "false");
        properties.setProperty("mail.imap.socketFactory.port",
                String.valueOf(port));
 
        Session session = Session.getDefaultInstance(properties);
	    
	    //Create POP3 store object and connect with the server
	    Store store = session.getStore("imap");
        store.connect(userName, password);
        
		// Date

		String dateTimePattern = "ddMMyyyy";
		SimpleDateFormat format = new SimpleDateFormat(dateTimePattern);
		String datetime = format.format(new Date());
		try {

		// opens the inbox folder
		Folder folderInbox = store.getFolder("INBOX");
		// folderInbox.open(Folder.READ_ONLY);
		folderInbox.open(Folder.READ_WRITE);
		
		int total = folderInbox.getMessageCount();
		System.out.println("Mail Count Total : " + total);
		
		SimpleDateFormat df1 = new SimpleDateFormat( "MM/dd/yy" );
		java.util.Date dateNew = new java.util.Date();
		System.out.println("Current Date : " + dateNew);
		
		 Calendar cal = Calendar.getInstance();
		 cal.roll(Calendar.MONTH, false);
		 SearchTerm st = new ReceivedDateTerm(ComparisonTerm.EQ,dateNew);
		 Message[] messages = folderInbox.search(st);
		    
		//Message[] messages = folderInbox.getMessages();
		System.out.println("Mail Count Current Date : " + messages.length);

		//Sort messages from recent to oldest
		Arrays.sort(messages, new Comparator<Message>() {
			@Override
			public int compare(Message m1, Message m2) {
				try {
					return m2.getSentDate().compareTo(m1.getSentDate());
				} catch (MessagingException e) {
					throw new RuntimeException(e);
				}
			}
		});

		// fetches new messages from server
		List<Map<String, Object>> list = new ArrayList<>();
		for (Message message : messages) {
			Map<String, Object> map = new HashMap<>();
			SimpleDateFormat format1 = new SimpleDateFormat("ddMMyyyy");
			String date1 = format1.format(message.getReceivedDate());
			if (datetime.equalsIgnoreCase(date1)) {
					if (message.getReceivedDate() != null  && !message.getReceivedDate().toString().isEmpty() && message.getSubject() != null  && !message.getSubject().isEmpty() && message.getFrom() != null  && !message.getFrom().toString().isEmpty()) {
						System.out.println(" ReceiveDate: " + message.getReceivedDate() + " Subject : " + message.getSubject() +" Sender : "+message.getFrom().toString());
					}
					if (message.getSubject().toString() != null && !message.getSubject().isEmpty()) {
						map.put("Date", message.getReceivedDate());
						map.put("Subject", message.getSubject().toString());
						map.put("Sender", message.getFrom().toString());
						list.add(map);
					}
			}

		}
		System.out.println("Mail Reading Done");

		// disconnect
		folderInbox.close(false);
		store.close();
		 String queryFailed = "select * from ("
			 		+ " select distinct s.voyage, s.invoice_no, m.from_email_id, m.to_email_id, get_inv_payer(s.invoice_no) as payer, 'Mail Sent Failed' as result from singleinvoice_bl_dtl s "
			 		+ " left outer join	mail_sent_invoice m on m.invoice_no = s.invoice_no  where "
			 		+ " to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.send_dt is not null and m.sent_dt is null "
			 		+ "   and s.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null)) t order by t.voyage,t.result ";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryFailed);
		System.out.println("query : " +queryFailed);
		for (Map<String, Object> forLoopOuter : rows) {
			for (Map<String, Object> forLoopInner : list) {
				if (String.valueOf(forLoopInner.get("Subject")).toUpperCase().contains(String.valueOf(forLoopOuter.get("invoice_no")).toUpperCase())) {
					jdbcTemplate.update(" update mail_sent_invoice set sent_dt=send_dt,error_log='SENT SUCCESS' where invoice_no=? and (sent_dt is null or error_log is null) ", new Object[] { forLoopOuter.get("invoice_no") });						
				}
			}
		}
		System.out.println("************ marsafeeders@gmail.com : mail reading End ************");
	} catch (Exception ex) {
		System.out.println("marsafeeders@gmail.com : mail reading Exceptions " + ex.getMessage());
		ex.printStackTrace();
		System.out.println("************ marsafeeders@gmail.com : mail reading Error ************");
	}

}
	
private Connection getConnection() {
	Connection conn = null;
	try {

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(db, user, password);

	} catch (Exception e) {
		e.printStackTrace();
	}
	return conn;
}
	
}
