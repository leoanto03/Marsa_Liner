package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Async
@Component("Voyagecreate")
public class Voyagecreate extends MailUtility {
	
	private static String scheduleId;
	
	@Value("${scheduler.Voyagecreate}")
	public void setScheduleId(String val) {
		Voyagecreate.scheduleId = val;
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

			System.out.println("Voyagecreate####START####");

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
			psl.setString(2, "Voyages Created But Bookings Not Available Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			java.util.Date today = new java.util.Date();

			Email email = new Email();

			StringBuffer stb = new StringBuffer();
			String subject = "Voyages Created But Bookings Not Available";

			stb.append("<html><body>");
			stb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + " </b></FONT></td></tr></TABLE><br> ");

			stb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: black;'>"
					+ "<TD style='color: white;' align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
					+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SCHEDULED START DATE</b></font></TD>"
					+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SCHEDULED END DATE</b></font></TD>"
					+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></td>"
					+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE TYPE</b></font></TD>" + "</TR>");

			try {
				Statement st1 = null;
				ResultSet rs1 = null;
				String queries = null;

				st1 = conn.createStatement();

				//removed ADHOC, REPO & IDLE voyages from the alert based on mail "Voyages Created But Bookings Not Available" - ticket no "GFSTKT170720252009"
				queries = " select v.voyage_id as voyageId,to_char(v.sch_start_date,'dd/mm/yyyy hh24:mm') as schStartDate, "
						+ " to_char(v.sch_end_date,'dd/mm/yyyy hh24:mm') as schEndDate,v.sector_id as sectorName, "
						+ " case v.third_party when 'T' then 'Third Party Voyage' when 'S' then 'Own Voyage' END as voyageType FROM VOYAGE v "
						+ " where VOYAGE_ID not in (select BOOKING_REQUEST_HEADER.VOYAGE_NO from BOOKING_REQUEST_HEADER) "
						+ " and  (sch_start_date   between NOW() - INTERVAL '8' Month and NOW() or NOW() between v.sch_start_date::date and v.sch_end_date::date) "
						+ " and v.sector_id not in ('ADHOC','REPO') and v.voyage_id not ilike '%IDLE%' order by v.sch_start_date ";
				System.out.println(queries);
				rs1 = st1.executeQuery(queries);
				String tempstring = "";
				String particulars = "&nbsp;";
				while (rs1.next()) {

					if (rs1.getString(1).equals(tempstring)) {
						particulars = "&nbsp;";

					} else {
						particulars = rs1.getString(1);

					}

					tempstring = rs1.getString(1);
					System.out.println("Temp = " + tempstring);
					stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(2) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(4) + "</font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(5) + "</font></TD>" + "</TR>");

				}

				st1.close();
				rs1.close();
				
				psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Voyages Created But Bookings Not Available End");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();

				psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

			} catch (Exception e) {
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			}
			stb.append("</TABLE>");

			stb.append("</body></html>");

			String from = "appsupport@marsaocean.com";

			String[] to = {"appsupport@marsaocean.com,leo@paragondynamics.in"};

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(stb.toString());
			email.setSubject(subject);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			MailUtility.sendMail(email, "");

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}

			conn.close();
			String msg = "Success";

			System.out.println("Voyagecreate####COMPLETED####");
		} catch (Exception e) {
			System.out.println("Voyagecreate####ERROR####");
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}

	}

	/**
	 * @return
	 */
	private static String gettingDate() {
		String DATE = null;
		String MONTH = null;
		String YEAR = null;

		String D[] = { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10" };
		String Month[] = { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" };

		Calendar cal = Calendar.getInstance();
		int date = cal.get(Calendar.DATE);
		if (date < 10) {
			DATE = String.valueOf(D[date - 1]);
		} else {
			DATE = String.valueOf(date);
		}

		MONTH = Month[cal.get(Calendar.MONTH)];

		YEAR = String.valueOf(cal.get(Calendar.YEAR));

		String fulldate = (((DATE.concat("-")).concat(MONTH)).concat("-")).concat(YEAR);

		return fulldate;
	}

}
