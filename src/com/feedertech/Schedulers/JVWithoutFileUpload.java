package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("JVWithoutFileUpload")
public class JVWithoutFileUpload {
	
	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	static String scheduleId;
	@Value("${scheduler.JvWithOutFileUpload.Sent}")
	public void setScheduleId(String val) {
		JVWithoutFileUpload.scheduleId = val;
	}
	
	@SuppressWarnings({ "unlikely-arg-type", "unused" })
	public void JVWithoutFileUploadScheduler() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;

		try {
			
			System.out.println("Method JV WithOutFileUpload Calling .................."+ dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);
			
			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = pgConn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "JVWithOutFileUpload scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			StringBuffer st = new StringBuffer();
			String date = null;
			PreparedStatement ps2 = pgConn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();
			
			boolean flagrs1=false;
			Email email = new Email();
			StringBuffer stb = new StringBuffer();
			String queryForEmail = null;
			String noOfDaysDelay = null;
			String[] emailIds = null;
			
			stb.append("<html><body>");
			stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "Manual Journal Voucher without supporting file details </b></FONT></td></tr></TABLE><br> ");
			
			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>JOURNAL VOUCHER NO</b></font></TD>"	
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>JOURNAL VOUCHER DATE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED BY</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NO OF DAYS PENDING</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>STATUS</b></font></TD>"
						+ "</TR>");
			
			try {
				
				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;
				
				queries = "WITH A AS (SELECT DISTINCT JOURNAL_NO FROM JOURNALVOUCHER_HDR WHERE JOURNAL_NO NOT IN (SELECT DISTINCT QUOTATION_NO FROM QUOTATION_FILES WHERE QUOTATION_NO LIKE '%JV%') ORDER BY JOURNAL_NO ASC ) "  
						+" SELECT DISTINCT JHDR.JOURNAL_NO AS jvNumber,TO_CHAR(JOURNAL_DATE,'dd/mm/yyyy') as dataOfIssue,JHDR.JOURNAL_NARRATION as narration,JOURNAL_CREATED_BY||'-'||EMP_NAME as createdby, "  
						+" TO_CHAR(JOURNAL_CREATED_DT,'dd/mm/yyyy') as createdDate,(CURRENT_DATE::date - JHDR.JOURNAL_CREATED_DT::date) as noOfDaysDelay,'FILE YET TO BE UPLOADED' as FILE_MESSAGE FROM JOURNALVOUCHER_HDR JHDR "
						+" INNER JOIN JOURNALVOUCHER_DTL JDTL ON JDTL.JOURNAL_NO=JHDR.JOURNAL_NO "
						+" INNER JOIN EMPLOYEE_MASTER EMP ON EMP.EMP_ID = JHDR.JOURNAL_CREATED_BY "  
						+" INNER JOIN A ON A.JOURNAL_NO = JHDR.JOURNAL_NO "  
						+" WHERE JHDR.UPLOAD_FLAG = 'YES' AND NULL_OR_EMPTY(A.JOURNAL_NO)=false AND JHDR.JOURNAL_CREATED_DT >= to_date('20/07/2022','dd/mm/yyyy') ORDER BY noOfDaysDelay DESC";
				
				st1 = pgConn.createStatement();
				rs1=st1.executeQuery(queries);
				String tempstring="";
				
				queryForEmail = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_EMAIL_FOR_UPLOAD,new Object[]{}, String.class);
				
				
				if(queryForEmail == null || queryForEmail.equals("")) {
					
					emailIds = new String[1];
					
					emailIds[0] = "support@paragondynamics.in";
					
				}else {
					
					emailIds = queryForEmail.split(",");
					
				}
				
				while (rs1.next()) {
					tempstring=rs1.getString(1);
					noOfDaysDelay = rs1.getString(6);
					int i=Integer.parseInt(noOfDaysDelay); 
					if (i >= 7) {
						stb.append("<TR style='background-color: red;'>" + "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(2) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(4) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(5) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(6) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(7) + "</font></td>" + "</TR>");
						flagrs1 = true;
					} else {
						stb.append("<TR>" + "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(2) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(4) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(5) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(6) + "</font></td>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(7) + "</font></td>" + "</TR>");
						flagrs1 = true;
					}
						
	                }
				if(!flagrs1){
					stb.append("<tr><td align='left' height='22' colspan = '7'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
		            +"<br><br>Best Regards,<br>MARSALINER Team");
            stb.append("</body></html>");
            String from = "appsupport@marsaocean.com";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(emailIds);
			String[] cc = {"support@paragondynamics.in","appsupport@marsaocean.com"};
			email.setCcEmailAddress(cc);
			email.setSubject("THE SUPPORTING FILE IS YET TO BE UPLOADED IN MANUAL JV / BULK JV UPLOAD DETAILS -" + " " + dateTimeFormat.format(new Date()));
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");
			
			String finalstring="";
			for (int i = 0; i<emailIds.length; i++) {
				finalstring += emailIds[i]+",";
				}
			finalstring = finalstring.substring(0,finalstring.length()-1);
			System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
		" values (?,?,?,?,now()) ";
			
			 PreparedStatement pstInsert = pgConn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			 pstInsert.setString(1, email.getSubject());
			 pstInsert.setString(2, email.getFromEmailAddress());
		     pstInsert.setString(3, finalstring);
			 pstInsert.setString(4, "N");
			 int affectedRows = pstInsert.executeUpdate();
			 System.out.println(affectedRows + " row(s) affected !!");
			 pstInsert.close();
			 
			 psl=pgConn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "JVWithOutFileUpload scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				pgConn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pgConn != null && !pgConn.isClosed()) {
					if (pgPreStatement != null)
						pgPreStatement.close();
					pgConn.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

	}

}
