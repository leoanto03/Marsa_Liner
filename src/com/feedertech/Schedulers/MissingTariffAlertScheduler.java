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
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.transhipment.portCost.TSPortCostQueryUtil;


	
	@Component("MissingTariffAlertScheduler")
	public class MissingTariffAlertScheduler extends MailUtility {

		@Autowired
		JdbcTemplate jdbcTemplate;
		
		@Autowired
		SchedularSummary schedularSummary;
		     
		private static String schedulerId;
		
		@Value("${scheduler.MissingTariffAlertScheduler}")
		public void setScheduleId(String val) {
			MissingTariffAlertScheduler.schedulerId = val;
		}
				
		public void runScheduleJob() throws Exception {

			Connection conn = null;
			String schedularSeqId = null;

			try {
				System.out.println("*** ADDED LOG : Missing TS THC Tariff Alert Scheduler Started ***");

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
				psLog.setString(2, "Missing TS THC Tariff Alert Scheduler Started");
				psLog.setString(3, schedularSeqId);
				psLog.setString(4, ip);
				psLog.execute();

				PreparedStatement pstPortList = conn.prepareStatement(TSPortCostQueryUtil.MISSING_TARIFF_ALERT);

				ResultSet rsPortList = pstPortList.executeQuery();

				List<Map<String, String>> allVoyages = new ArrayList<>();
				while (rsPortList.next()) {

					Map<String, String> voyageMap = new HashMap<>();
					voyageMap.put("voyage", rsPortList.getString(1));
					voyageMap.put("port", rsPortList.getString(2));
					voyageMap.put("etaDate", rsPortList.getString(3));

					allVoyages.add(voyageMap);
				}
				System.out.println("ADDED LOG : Total Voyages : " + allVoyages.size());

				if (allVoyages.size() != 0) {
					sendBunkerMail(conn, allVoyages, "support@paragondynamics.in", new String[] { "appsupport@marsaocean.com" });
				}

				// -- End of Logic for sending bunker mail

				psLog = conn.prepareStatement(SchedulerQueryUtil.log_update);
				psLog.setString(1, schedulerId);
				psLog.setString(2, "Missing TS THC Tariff Alert Scheduler End");
				psLog.setString(3, schedularSeqId);
				psLog.setString(4, ip);
				psLog.execute();

				psLog = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psLog.setString(1, schedulerId);
				psLog.execute();
				conn.close();
				
				schedularSummary.updateErrorMsg(schedulerId, schedularSeqId,"Success" );

			} catch (Exception e) {
				System.out.println("*** ADDED LOG : Error while executing scheduler ***");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(schedulerId, schedularSeqId, e.toString());
				throw e;
			} finally {
				conn.close();
			}

		}

		private void sendBunkerMail(Connection conn, List<Map<String, String>> allVoyages,  String fromAddress, String[] toAddress) throws Exception {
			
			try {

				// Logic for sending the mail to the bunker
				Email email = new Email();

				StringBuffer mailContent = new StringBuffer("");
				mailContent.append("<html><body>");

				// Table Heading
				mailContent.append("<table align='center' border='1' bordercolor='black' cellpadding='0' cellspacing='0' width='100%'>" + "<tr style='background-color: #ffff00;'>"
						+ "<td align='center' height='22' colspan='8' padding='5px'><font face='Verdana' size='2'><b>T/S THC Tariff Missing Ports</b></font></td>" + "</tr>"
						+ "<tr style='background-color: #ffff00;'>" + "<td align='center' width='5%' height='22' padding='5px'><font face='Verdana' size='2'><b>Voyage</b></font></td>"
						+ "<td align='center' width='5%' height='22' padding='5px'><font face='Verdana' size='2'><b>Port</b></font></td>"
						+ "<td align='center' width='25%' height='22' padding='5px'><font face='Verdana' size='2'><b>ETA Date</b></font></td>");


				// Table Body
				for (Map<String, String> voyageMap : allVoyages) {
					
					mailContent.append("<tr>" + "<td style='text-align: center;'; width='5%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("voyage") + "</font></td>"
							+ "<td style='text-align: center;'; width='5%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("port") + "</font></td>"
							+ "<td style='text-align: center;'; width='25%' height='45'> <font face='Verdana' size='2'>" + voyageMap.get("etaDate") + "</font></td>"
							+ "</tr>");
				}

				mailContent.append("</table></body></html>");

				email.setFromEmailAddress(fromAddress);
				email.setToEmailAddress(toAddress);
				email.setCcEmailAddress(new String[] { "support@paragondynamics.in" });
				email.setSubject("T/S THC Tariff Missing Ports");
				email.setBodyHtml(mailContent.toString());
				System.out.println(email.getBodyHtml());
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