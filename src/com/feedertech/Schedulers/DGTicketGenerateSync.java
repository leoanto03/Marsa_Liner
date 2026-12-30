package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.dangerousGoods.DangerousGoodsResultBean;
import com.feedertech.operations.dangerousGoods.DangerousGoodsService;

@Component("DGTicketGenerateSync")
@Async
public class DGTicketGenerateSync extends MailUtility {
	private static String scheduleId;

	@Value("${scheduler.DGTicketGenerateSync}")
	public void setScheduleId(String val) {
		DGTicketGenerateSync.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DangerousGoodsService DangerousGoodsService;
	@Autowired
	SchedularSummary schedularSummary;
	
 	public void runScheduleJob() throws Exception {
		Connection conn = null;
	        
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		
		try {
			
			System.out.println("DG Sync at DB connection.....starts");
			
  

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
			psl.setString(2, "DG Mail Sync scheduler Starts");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			DangerousGoodsResultBean result = new DangerousGoodsResultBean ();
			
			result = DangerousGoodsService.getDGTicketsync();
			
		 
			
			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "DG Mail Sync scheduler Ends");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			
			if (result.getMessage() != null) {
				
				msg = result.getMessage();
				
			} 
			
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
