package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("EstimateApprovalAlert")


public class EstimateApprovalAlert extends MailUtility {
	
	private static String scheduleId;
	@Value("${scheduler.EstimateApprovalAlert}")

	public void setScheduleId(String val) {
		EstimateApprovalAlert.scheduleId = val;
		
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	public void runScheduleJob() throws Exception {
	Connection conn = null;
	StringBuffer st = new StringBuffer();
	String schedularSeqId = null;

	String db = ConfigurationProps.DBConnection;
	String user = ConfigurationProps.DBuserName;
	String password = ConfigurationProps.DBpassword;
	
	 try {

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Missed Charges in PQ for Estimates scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;

			String loadquery = null;

			loadquery = " select distinct loading_id,voyage_id,quotation_no,status from pq_estimate_missed_charges  where quotation_no not in ('PQ03042','PQ03034','PQ03093','PQ03078','PQ03113','PQ02929') ";

			Email email = new Email();

			st.append("<html><body>");
			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' style='background-color: orange;'><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "Missed Charges in PQ for Estimates</b></FONT></td></tr></TABLE><br> ");

			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Loading_Id</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage_Id</b></font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Quotation_No</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Status</b></font></TD>" + "</TR>");
					 

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();
			boolean flag = false;
			while (rs.next()) {

//				PreparedStatement pstinsert = conn.prepareStatement(loadquery);
//				pstinsert.execute();
//				pstinsert.close();

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(2)
						+ "</font></TD><TD align='center'  width='13%' height='22'> <FONT face=Verdana size=2>" + rs.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(4)
					    + "</font></TD></TR>");
				flag = true;
			}
			st.append("</table></body></html>");
			pst.close();
			rs.close();

			String from = "appsupport@marsaocean.com";

			 String[] to = {"appsupport@marsaocean.com" };
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			Calendar cal = Calendar.getInstance();
			email.setBodyHtml(st.toString());
			email.setSubject("Missed Charges in PQ for Estimates");
 			String[] bccMail = { "support@paragondynamics.in" };
 			email.setBccEmailAddress(bccMail);
			if (flag) {
				sendMail(email, "");
			}
			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, email.getSubject());
			pstInsert.setString(2, email.getFromEmailAddress());
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			int affectedRows = pstInsert.executeUpdate();
			System.out.println(affectedRows + " row(s) affected !!");
			pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Missed Charges in PQ for Estimates scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

		}
	catch (Exception e) {
		e.printStackTrace();
		schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
		throw e;
	}finally {
		if (conn != null)
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}

}
}
