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

@Component("VoyagestobeClosed")
public class VoyagesToBeClosed extends MailUtility {
	private static String scheduleId;

	@Value("${scheduler.VoyagesToBeClosed}")
	public void setScheduleId(String val) {
		VoyagesToBeClosed.scheduleId = val;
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
			psl.setString(2, "Voyages to be Closed scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;

			String loadquery = null;

//			loadquery = " select vessel_name,voyage_id,SECTOR_ID,to_char(SCH_START_DATE,'dd/mm/yyyy hh24:mi') as ETA,to_char(SCH_END_DATE,'dd/mm/yyyy hh24:mi') as ETD , THIRD_PARTY from voyage,vessel_master where to_char(SCH_END_DATE,'dd/mm/yyyy') = to_char(now(),'dd/mm/yyyy') and vessel_code=vessel_id and THIRD_PARTY='S' and voyage_id not in(select VOYAGE_NO from ACTUAL_VOYAGE_TIME) ";

			loadquery = "with ownvoy as ( "
					+ "select * from voyage where THIRD_PARTY='S' "
					+ "), voyportnxtvoy as ("
					+ "select vp.voyage_id,vessel_id,eta,RANK () OVER ( PARTITION BY vp.voyage_id	ORDER BY port_sequence 	) vprank from voyage_port vp join ownvoy o on o.voyage_id=vp.voyage_id where is_next_voyage='Y' "
					+ "),expclosey as ("
					+ "select * from voyportnxtvoy where vprank=1 order by eta desc "
					+ "),wonxtvoy as ("
					+ "select vp.voyage_id,vessel_id,eta,RANK () OVER ( PARTITION BY vp.voyage_id	ORDER BY port_sequence desc	) vprank from voyage_port vp join ownvoy o on o.voyage_id=vp.voyage_id where vp.voyage_id not in(select voyage_id from voyportnxtvoy) order by port_sequence desc "
					+ "),expclosen as ("
					+ "select * from wonxtvoy where vprank=1 order by eta desc "
					+ "),allvoy as ("
					+ "select * from expclosey union select * from expclosen "
					+ ") select vessel_name,av.voyage_id,v.SECTOR_ID,to_char(v.SCH_START_DATE,'dd/mm/yyyy hh24:mi') as ETA,to_char(av.eta,'dd/mm/yyyy hh24:mi') as ETD  from allvoy av "
					+ "join voyage v on v.voyage_id = av.voyage_id "
					+ "join vessel_master on vessel_code=av.vessel_id "
					+ "where eta::date = (now()+interval'0 day')::date and "
					+ "av.voyage_id not in(select VOYAGE_NO from ACTUAL_VOYAGE_TIME)  "
					+ "order by eta desc " ;
			Email email = new Email();

			st.append("<html><body>");
			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' style='background-color: orange;'><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "Voyages to be closed</b></FONT></td></tr></TABLE><br> ");

			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage_Id</b></font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Schedule Start Date</b></font></TD>"
					+ "<TD align='center'  width='7%' height='22' ><FONT face=Verdana size=2><b>Schedule End Date</b></font></TD>" + "</TR>");

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();
			boolean flag = false;
			while (rs.next()) {

				PreparedStatement pstinsert = conn.prepareStatement(loadquery);
				pstinsert.execute();
				pstinsert.close();

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(2)
						+ "</font></TD><TD align='center'  width='13%' height='22'> <FONT face=Verdana size=2>" + rs.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(4)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(5) + "</font></TD></TR>");
				flag = true;
			}
			st.append("</table></body></html>");
			pst.close();
			rs.close();

			String from = "appsupport@marsaocean.com";
			String[] to = { "appsupport@marsaocean.com,leo@paragondynamics.in" };

			// String[] to = { "appsupport@marsaocean.com" };
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			Calendar cal = Calendar.getInstance();
			email.setBodyHtml(st.toString());
			email.setSubject("Voyages to be closed.");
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
			psl.setString(2, "Voyages to be Closed scheduler end");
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
