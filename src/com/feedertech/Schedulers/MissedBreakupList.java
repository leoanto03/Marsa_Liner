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
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("MissedBreakupList")
public class MissedBreakupList extends MailUtility {

	private static String scheduleId;

	@Value("${scheduler.MissedBreakupList}")
	public void setScheduleId(String val) {
		MissedBreakupList.scheduleId = val;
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
			System.out.println("MissedBreakupList Scheduler####START####");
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
			psl.setString(2, "MissedBreakupList Scheduler start");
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

			st.append("Missed Breakup List (MARSALINER)\n\n");

			st.append("<html><body>");

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "</b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COST TYPE</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VPP</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED ON</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>APPROVED AMOUNT</b></font></td>"

					+ "</TR>");

			String finalquery15 = ""
					+ "(select costtype,concat(ed.voyage_code,'-',ed.port,'-',ed.port_sequence) vpp,approved_on,ed.narration,ed.approved_amount from estimates_dtl ed "
					+ "join estimates e on ed.estimatecode = e.estimate_code " + "where ed.narration ilike '%NET AGENCY COST FOR%' "
					+ "and costtype IN ('Agency Cost') and null_or_empty(journal_no)=false and concat(ed.voyage_code,'-',ed.port,'-',ed.port_sequence) "
					+ "NOT IN (select concat(voyage,'-',port,'-',port_sequence) from agency_tariff_charge_amount) and approved_on::text ilike '2025%' order by approved_on,costtype,ed.voyage_code asc) "
					+ "union " + "(select costtype,concat(ed.voyage_code,'-',ed.port,'-',ed.port_sequence) vpp,approved_on,ed.narration,ed.approved_amount from estimates_dtl ed "
					+ "join estimates e on ed.estimatecode = e.estimate_code " + "where ed.narration ilike '%NET PORT COST FOR%' "
					+ "and costtype IN ('Port Cost') and null_or_empty(journal_no)=false and concat(ed.voyage_code,'-',ed.port,'-',ed.port_sequence) "
					+ "NOT IN (select concat(voyage,'-',port,'-',port_sequence) from port_tariff_charge_amount) and approved_on::text ilike '2025%' order by approved_on,costtype,ed.voyage_code asc)";

			PreparedStatement pst15 = conn.prepareStatement(finalquery15);
			ResultSet rs15 = pst15.executeQuery();

			while (rs15.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(4)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs15.getString(5) +

						"</font></TD></TR>");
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
			email.setSubject("MARSALINER - Missed Breakup List :" + date);
			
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
			psl.setString(2, "MissedBreakupList Scheduler end");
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
			System.out.println("MissedBreakupList####COMPLETED####");

		} catch (Exception e) {
			System.out.println("MissedBreakupList####ERROR####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			throw e;
		} finally {
			conn.close();
		}

	}

}
