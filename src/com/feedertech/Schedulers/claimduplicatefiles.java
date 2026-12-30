package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("ClaimDuplicatefiles")
@Async
public class claimduplicatefiles extends MailUtility {

	private static String scheduleId;

	@Value("${scheduler.claimDuplicatefiles}")
	public void setScheduleId(String val) {
		claimduplicatefiles.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	SchedularSummary schedularSummary;

	public void runScheduleJob() throws Exception {
		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

		try {
			System.out.println("ClaimDuplicatefiles Scheduler####START####");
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
			psl.setString(2, "ClaimDuplicatefiles Scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			StringBuffer st = new StringBuffer();
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			Email email = new Email();
			boolean flagrs15 = false;

			st.append("Claim Duplicate files \n\n");

			st.append("<html><body>");

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "</b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Quotation No</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>File Name</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>File Path</b></font></TD>" + "</TR>");

			String finalquery15 = "" + "select distinct quotation_no,file_name,file_path from quotation_files "
					+ "where quotation_no in (select quotation_no from quotation_files where file_path like '/root/MARSA1/MARSA1/MARSALINER/Documents/Exported/%' "
					+ "and quotation_no not like 'DF%' group by quotation_no,file_name,file_path having count(*) > 1 order by quotation_no asc) "
					+ "order by quotation_no,file_name,file_path";

			PreparedStatement pst15 = conn.prepareStatement(finalquery15);
			ResultSet rs15 = pst15.executeQuery();

			while (rs15.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(3) + "</font></TD></TR>");
				flagrs15 = true;
			}
			if (!flagrs15) {
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");

//			st.append("\n\n\n\nThanks,\n\n<br>");
//			st.append("\n\n Team - Marsa Ocean");
//
//			st.append("Claim Duplicate files \n\n");

			st.append("<html><body>");

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "</b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Correction Id</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>File Name</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>File Path</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Level</b></font></TD>" + "</TR>");

			String finalquery151 = "" + "select distinct agent_correction_id::int,file_name,file_path,level from unbudget_cost "
					+ "where agent_correction_id in (select agent_correction_id from unbudget_cost group by agent_correction_id,file_name,file_path,level "
					+ "having count(*) > 1 order by agent_correction_id::int asc) " + "order by agent_correction_id::int,file_name,file_path,level asc";

			PreparedStatement pst151 = conn.prepareStatement(finalquery151);
			ResultSet rs151 = pst151.executeQuery();

			while (rs151.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs151.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs151.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs151.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs151.getString(4) + "</font></TD></TR>");
				flagrs15 = true;
			}
			if (!flagrs15) {
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");
			
			
			st.append("<html><body>");

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "</b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Correction Id</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim Id</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>User Name</b></font></TD>" + "</TR>");

			String finalquery152 = ""
					+ "select distinct agent_correction_id, agent_claim_id, emp_name from agent_correction ac inner join employee_master emp on emp.emp_id = ac.created_by where extract(year from created_on)::int >= 2024 and agent_correction_id not in (select agent_correction_id from unbudget_cost) order by agent_correction_id asc";

			PreparedStatement pst152 = conn.prepareStatement(finalquery152);
			ResultSet rs152 = pst152.executeQuery();

			while (rs152.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs152.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs152.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs152.getString(3)
						+ "</font></TD></TR>");
				flagrs15 = true;
			}
			if (!flagrs15) {
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");

			st.append("\n\n\n\nThanks,\n\n<br>");
			st.append("\n\n Team - Marsa Ocean");

			String from = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in" };

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("MARSALINER - Claim Duplicatefiles :" + date);
			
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
			psl.setString(2, "ClaimDuplicatefiles Scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			
			sendMail(email, "");
			
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			System.out.println("Claim Duplicatefiles####COMPLETED####");

		} catch (Exception e) {
			System.out.println("Claim Duplicatefiles####ERROR####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			throw e;
		} finally {
			conn.close();
		}

	}

}
