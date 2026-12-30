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

@Component("CostDuplicateList")
public class CostDuplicateList extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.CostDuplicateList}")
	public void setScheduleId(String val) {
		CostDuplicateList.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {

		Connection conn = null;
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {

			System.out.println("Cost Duplicate List Scheduler ####START####");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rs1 = null, rsSeqmanual = null;
			PreparedStatement pst1 = null;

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
			psl.setString(2, "Cost Duplicate List Scheduler Start");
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
			boolean flagrs1 = false;

			st.append("Cost Duplicate List(MARSALINER)\n\n");
			st.append("<html><body>");

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "</b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: lightblue;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COST TYPE</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE CODE</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PORT</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PORT SEQUENCE</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD SEQUENCE</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></td>" + "</TR>");

			String finalquery1 = " select * from cost_duplicate_list ";

			pst1 = conn.prepareStatement(finalquery1);
			rs1 = pst1.executeQuery();

			while (rs1.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(4)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(5)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(6)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(7)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(8) + "</font></TD></TR>");
				flagrs1 = true;
			}

			if (!flagrs1) {
				st.append("<tr><td align='left' height='22' colspan = '8'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");
			rs1.close();
			pst1.close();

			String from = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in" };

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("Cost Duplicate List (MARSALINER):" + date);

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			PreparedStatement ps3 = conn.prepareStatement(SchedulerQueryUtil.log_update);
			ps3.setString(1, scheduleId);
			ps3.setString(2, "Cost Duplicate List Scheduler End");
			ps3.setString(3, schedularSeqId);
			ps3.setString(4, ip);
			ps3.execute();

			ps3 = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			ps3.setString(1, scheduleId);
			ps3.execute();
			
			sendMail(email, "");

			System.out.println("Cost Duplicate List Scheduler ###END###");

			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			System.out.println("Cost Duplicate List Scheduler ####ERROR####");
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}

	}

}
