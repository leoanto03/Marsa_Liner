package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("VoyagesYetToBeClosed")
public class VoyagesYetToBeClosed extends MailUtility {
	private static String scheduleId;

	@Value("${scheduler.VoyagesYetToBeClosed}")
	public void setScheduleId(String val) {
		VoyagesYetToBeClosed.scheduleId = val;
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
			psl.setString(2, "Voyages yet to be Completed scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;

			String loadquery = null;

			loadquery = "select vessel_name as vesselName,voyage_no as voyageName,sector_id serviceName,teus,(select to_char(sch_start_date,'DD-MM-YYYY') from voyage  where voyage_id =voyage_no) as startDate, to_char(completion_date,'DD-MM-YYYY') as estimatedCloseDate,"
					+ " port_rotation portRotation,revenue::numeric(18,0),cost::numeric(18,0),revenue::numeric(18,0)-cost::numeric(18,0) as pl from ( select * from ( with wpr as ( select * from vw_wpr_performance_sailing_report_test ) SELECT distinct voyage_no, "
					+ "completion_date, year,  week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, teus,  (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue, (CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, "
					+ "wpr.vessel_optr as vesselOptr,v.activity_code, case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and "
					+ "voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID  and next_voyage is not null limit 1))=1 then 'P' else 'I' end) else '' end  as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( v.third_party='S'  ) "
					+ "and COMPANY_CODE in ('C0001') )intt where completionFlag='P' ) aa where ( third_party='S' ) and voyage_no not in(select VOYAGE_NO from ACTUAL_VOYAGE_TIME) "
					+ " and completion_date::date<now()::date and voyage_no not in ('INMU-0058','ADST-02019','SPCT-0085','MAHI-0087') order by completion_date ";

			Email email = new Email();

			st.append("<html><body>");
			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' style='background-color: orange;'><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "Voyages yet to be closed</b></FONT></td></tr></TABLE><br> ");

			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage_Id</b></font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Schedule Start Date</b></font></TD>"
					+ "<TD align='center'  width='7%' height='22' ><FONT face=Verdana size=2><b>Schedule End Date</b></font></TD>" + "</TR>");

			pst = conn.prepareStatement(loadquery);
			
			String query = " set datestyle to DMY ";
			Statement stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			rs = pst.executeQuery();
			boolean flag = false;
			while (rs.next()) {

				PreparedStatement pstinsert = conn.prepareStatement(loadquery);
				pstinsert.execute();
				pstinsert.close();

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(2)
						+ "</font></TD><TD align='center'  width='13%' height='22'> <FONT face=Verdana size=2>" + rs.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(5)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(6) + "</font></TD></TR>");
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
			Calendar cal = Calendar.getInstance();
			email.setBodyHtml(st.toString());
			email.setSubject("Voyages yet to be closed.");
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
			psl.setString(2, "Voyages yet to be Completed scheduler end");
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
