package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.bunkerAlert.BunkerAlertQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("BunkerPortAlert")
public class BunkerPortAlert extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String schedulerId;
	
	@Value("${scheduler.BunkerRateAlert}")
	public void setScheduleId(String val) {
		BunkerPortAlert.schedulerId = val;
	}
	
	public void runScheduleJob() throws Exception {
		
		Connection conn = null;
		String schedularSeqId = null;
		
		try {
			System.out.println("*** ADDED LOG : Bunker Port Alert Scheduler Started ***");
			
			conn = getDBConnection();

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}
			
			ResultSet rsSeqManual = null;
			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, schedulerId);
			rsSeqManual = pslSeqmanual.executeQuery();
			while (rsSeqManual.next()) {
				schedularSeqId = rsSeqManual.getString("scheduler_id");
				if (schedularSeqId != null && schedularSeqId.contains("SC")) {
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
			
			PreparedStatement psLog = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psLog.setString(1, schedulerId);
			psLog.setString(2, "Bunker Port Alert Scheduler Started");
			psLog.setString(3, schedularSeqId);
			psLog.setString(4, ip);
			psLog.execute();
			
			
			// --- Logic for sending bunker mail
			
			PreparedStatement pstGetAllBunkers = conn.prepareStatement(BunkerAlertQueryUtil.GET_ALL_BUNKER_PORTS);
			ResultSet rsAllBunkers = pstGetAllBunkers.executeQuery();
			
			PreparedStatement pstGetAllVoyagesForTheBunker = conn.prepareStatement(BunkerAlertQueryUtil.GET_ALL_VOYAGE_FOR_THE_BUNKER);
			while(rsAllBunkers.next()) {
				
				String bunker = rsAllBunkers.getString(1);
				pstGetAllVoyagesForTheBunker.setString(1, bunker);
				ResultSet rsVoyagesForTheBunker = pstGetAllVoyagesForTheBunker.executeQuery();
				
				List<Map<String, String>> allVoyages = new ArrayList<>();
				while(rsVoyagesForTheBunker.next()) {
					
					Map<String, String> voyageMap = new HashMap<>();
					voyageMap.put("sectorId", rsVoyagesForTheBunker.getString(1));
					voyageMap.put("voyageId", rsVoyagesForTheBunker.getString(2));
					voyageMap.put("arrivalDate", rsVoyagesForTheBunker.getString(3).substring(0, 16));
					voyageMap.put("port", rsVoyagesForTheBunker.getString(4));
					voyageMap.put("portSequence", rsVoyagesForTheBunker.getString(5));
					
					allVoyages.add(voyageMap);
				}
				System.out.println("ADDED LOG : Total Voyages : " + allVoyages.size());
				
 				String bunkerMail = "support@paragondynamics.in" ;
				if((allVoyages.size() != 0) && (!bunkerMail.isEmpty()) && (bunkerMail != null)) {
					sendBunkerMail(conn, allVoyages, bunker, "support@paragondynamics.in", new String[]{bunkerMail});
				}
				
			}
			
			
			// -- End of Logic for sending bunker mail
			
			psLog=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psLog.setString(1, schedulerId);
			psLog.setString(2, "Bunker Port Alert Scheduler End");
			psLog.setString(3, schedularSeqId);
			psLog.setString(4, ip);
			psLog.execute();
			
			psLog = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psLog .setString(1, schedulerId);
			psLog .execute();
			conn.close();
			
			
			
		} catch(Exception e) {
			System.out.println("*** ADDED LOG : Error while executing scheduler ***");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(schedulerId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
		
	}

	private void sendBunkerMail(Connection conn, List<Map<String, String>> allVoyages, String bunker, String fromAddress, String[] toAddress) throws Exception {
		
		try {

			// Logic for sending the mail to the bunker
			Email email = new Email();

			StringBuffer mailContent = new StringBuffer("");
			mailContent.append("<html><body>");

			// Table Heading
			mailContent.append("<table align='center' border='1' bordercolor='black' cellpadding='0' cellspacing='0' width='100%'>" + "<tr style='background-color: #feca57;'>"
					+ "<td align='center' height='22' colspan='8' padding='5px'><font face='Verdana' size='2'><b>Bunker Supply to be made in 14 days</b></font></td>" + "</tr>"
					+ "<tr style='background-color: #feca57;'>" + "<td align='center' width='5%' height='22' padding='5px'><font face='Verdana' size='2'><b>Voyage</b></font></td>"
					+ "<td align='center' width='5%' height='22' padding='5px'><font face='Verdana' size='2'><b>Sector</b></font></td>"
					+ "<td align='center' width='25%' height='22' padding='5px'><font face='Verdana' size='2'><b>Arrival Date</b></font></td>"
					+ "<td align='center' width='10%' height='22' padding='5px'><font face='Verdana' size='2'><b>ROB</b></font></td>"
					+ "<td align='center' width='5%' height='22' padding='5px'><font face='Verdana' size='2'><b>Port</b></font></td>"
					+ "<td align='center' width='10%' height='22' padding='5px'><font face='Verdana' size='2'><b>Acknowledge</b></font></td>" + "</tr>");

			// Table Body
			for (Map<String, String> voyageMap : allVoyages) {
				
				String link = "https://80.227.247.14:8041/MARSALINER/bunkerPortAlert/bunkerAcknowledge/" + voyageMap.get("voyageId") + "/" + voyageMap.get("sectorId") + "/" + voyageMap.get("port") + "/" + voyageMap.get("portSequence");
				mailContent.append("<tr>" + "<td style='text-align: center;'; width='5%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("voyageId") + "</font></td>"
						+ "<td style='text-align: center;'; width='5%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("sectorId") + "</font></td>"
						+ "<td style='text-align: center;'; width='25%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("arrivalDate") + "</font></td>"
						+ "<td style='text-align: center;'; width='10%' height='45'> <font face='Verdana' size='2'>" + "ROB" + "</font></td>"
						+ "<td style='text-align: center;'; width='5%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("port") + "</font></td>"
						+ "<td style='text-align: center;'; width='15%' height='45' style='padding: 10px'><a href=\"" + link
						+ "\" style=\"background-color: #4CAF50; border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\">"
						+ "Acknowledge</a></td>"
						+ "</tr>");
			}

			mailContent.append("</table></body></html>");

			email.setFromEmailAddress(fromAddress);
			email.setToEmailAddress(toAddress);
			email.setSubject("Bunker Supply to be made in 14 days");
			email.setBodyHtml(mailContent.toString());
			MailUtility.sendMail(email, "");

			String INSERT_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) values (?, ?, ?, ?, now()) ";
			PreparedStatement pstMailSent = conn.prepareStatement(INSERT_SCHEDULE_MAIL_LOG);
			pstMailSent.setString(1, email.getSubject());
			pstMailSent.setString(2, email.getFromEmailAddress());
			pstMailSent.setString(3, String.join(", ", toAddress));
			pstMailSent.setString(4, "N");
			pstMailSent.executeUpdate();
			pstMailSent.close();

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception while sending Mail");
			throw e;
		}
		
	}
	
	private Connection getDBConnection() throws Exception {
		
		Connection conn = null;
		
		try {
		String db = ConfigurationProps.DBConnection;
		String username = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		
		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(db, username, password);
		
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("Error while getting DB Connection");
			throw e;
		}
		
		return conn;

	}
	
}
