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
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("AutoClosedITSupportSchedule")
public class AutoClosedITSupportSchedule {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.AutoClose.AutoClosedITSupportTicket}")
	public void setScheduleId(String val) {
		AutoClosedITSupportSchedule.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {

		Connection conn = null;

		String db = "jdbc:postgresql://80.227.247.14:5441/marsa";
		String user = "postgres";
		String password = "Paragon@01";
		String schedularSeqId = null;
		PreparedStatement psl2 = null;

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
			System.out.println("Auto Closed IT Support scheduler start");
			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Auto Closed IT Support scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			String query = "select i.ticket_number as ticketNumber from it_support i  left join support_team s on s.support_team_id::text=assigned_to  left join user_master u on u.user_id=i.modified_by  left join user_master um on um.user_name=i.raised_by  where 1=1  and (now()::date-modified_datetime::date)> 5  and (i.status='Waiting for User Confirmation')  order by request_date desc ";

			String resultcount = "";
			ResultSet rsCount = null;
			PreparedStatement psCount = conn.prepareStatement(query);
			rsCount = psCount.executeQuery();
			while (rsCount.next()) {
				resultcount = rsCount.getString("ticketNumber");
				String updatequery = "update it_support set status='Auto Closed',remarks=concat(remarks,' Auto Closed within 120 hours user has not confirmed'), modified_by='M001', modified_datetime=now()   where  ticket_number =  '"
						+ rsCount.getString("ticketNumber") + "'";

				PreparedStatement psupdate = conn.prepareStatement(updatequery);
				boolean rs = psupdate.execute();

			}
			// Commented the update process for auto close after status is "Accepted"
			/*String queryAccepted = "select i.ticket_number as ticketNumber from it_support i  left join support_team s on s.support_team_id::text=assigned_to  left join user_master u on u.user_id=i.modified_by  left join user_master um on um.user_name=i.raised_by  where 1=1 and (now()::date-modified_datetime::date)> 5 and (i.status='Accepted') and i.issue_type in ('Technical Issue','Change Request','New Feature','New Report') order by request_date desc ";

			String resultcountAccepted = "";
			ResultSet rsCountAccepted = null;
			PreparedStatement psCountAccepted = conn.prepareStatement(queryAccepted);
			rsCountAccepted = psCountAccepted.executeQuery();
			while (rsCountAccepted.next()) {
				resultcountAccepted = rsCountAccepted.getString("ticketNumber");
				String updatequeryAccepted = "update it_support set status='Auto Closed',remarks=concat(remarks,' Auto Closed within 120 hours user has not confirmed'), modified_by='M001', modified_datetime=now()   where  ticket_number =  '"
						+ rsCountAccepted.getString("ticketNumber") + "'";

				PreparedStatement psupdateAccepted = conn.prepareStatement(updatequeryAccepted);
				boolean rs = psupdateAccepted.execute();

			}*/
			 
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Auto Closed IT Support scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			
			System.out.println("Auto Closed IT Support scheduler end");
			
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
		} finally {
			conn.close();
		}

	}
}
