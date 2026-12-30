package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("VoyagesWithoutPurchaseQuote")
public class VoyagesWithoutPurchaseQuote {
	
	
	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	
	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	private static String scheduleId;
	@Value("${scheduler.VoyagesWithoutPurchaseQuote}")
	public void setScheduleId(String val) {
		VoyagesWithoutPurchaseQuote.scheduleId = val;
	}
	
	
	public void runSchedule() throws Exception {
		
		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		 String schedularSeqId = null;
		
		try {
			System.out.println("Voyages W/o PQ ####SCHEDULER START####"+ dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);
			
			String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			 
            ResultSet rsSeqmanual = null;
			
			PreparedStatement pslSeqmanual = pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

				PreparedStatement pslSeq = pgConn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl=pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Voyages W/o PQ Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			String deleteQuery = "TRUNCATE table voyages_wo_pq_temp";
			jdbcTemplate.update(deleteQuery);
			
			String updateQuery = " insert into voyages_wo_pq_temp (voyage,pol,pol_seq,pod,pod_seq,pquot_no,vessel_operator_code,etd,created_dt) select voyage_id,pol,polseq,pod,podseq,quotation_no,vendor_code,etd,now() from vw_voyages_without_pq order by voyage_id,polseq,podseq ";
			jdbcTemplate.update(updateQuery);
			
			String listQ = " select distinct v.pq_finalizing_pic,em.emp_name from voyages_wo_pq_temp vpq join voyage v on v.voyage_id=vpq.voyage left join employee_master em on lower(em.email_id) =lower(v.pq_finalizing_pic) where null_or_empty(pquot_no) ";
			
			List<Map<String, Object>> rowss = jdbcTemplate.queryForList(listQ);
			for (Map<String, Object> finalizingUserID : rowss) {
				boolean flagrs1 = false;
				Email email = new Email();
				StringBuffer stb = new StringBuffer();

				stb.append("<html><body>");
				if (finalizingUserID.get("emp_name") != null && !finalizingUserID.get("emp_name").toString().isEmpty()) {
					stb.append("<div>Dear " + finalizingUserID.get("emp_name").toString() + ",</div><br><br>");
					email.setSubject("Voyages available without Purchase Quote (" + finalizingUserID.get("emp_name").toString() + ") ");
				} else {
					stb.append("<div>Dear " + finalizingUserID.get("pq_finalizing_pic").toString() + ",</div><br><br>");
					email.setSubject("Voyages available without Purchase Quote (" + finalizingUserID.get("pq_finalizing_pic").toString() + ") ");
				}
				stb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana color='BLACK'><b>" + "Voyages available without Purchase Quote</b></FONT></td></tr></TABLE><br> ");
				stb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: BLACK;'>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL SEQ</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD SEQ</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
						+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL OPERATOR</b></font></TD>"
						+ "</TR>");

				try {
					String queries = null;
					Statement st1 = null;
					ResultSet rs1 = null;
					queries = " select vpq.voyage,v.sector_id,vpq.pol_seq, vpq.pol,vpq.pod_seq, vpq.pod,to_Char(vpq.etd,'dd/MM/yyyy hh24:mi') etd,vm.vendor_short_name, v.pq_finalizing_pic from voyages_wo_pq_temp vpq join voyage v on v.voyage_id=vpq.voyage join vendor_master vm on vm.vendor_code=vpq.vessel_operator_code where pq_finalizing_pic='"
							+ finalizingUserID.get("pq_finalizing_pic").toString() + "' and null_or_empty(pquot_no) order by voyage,pol_seq ";
					st1 = pgConn.createStatement();
					rs1 = st1.executeQuery(queries);
					while (rs1.next()) {
						stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(2) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(4) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(5) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(6) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(7) + "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(8) + "</font></td>" + "</TR>");
						flagrs1 = true;
					}
					stb.append("</table>\n\n\n\n\n\n\n\n");
					st1.close();

					stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>" + "<br><br>Best Regards,<br>MARSALINER Support.");
					stb.append("</body></html>");

					String from = "support@paragondynamics.in";
					email.setFromEmailAddress(from);

					String[] tempArray = getMailIdSeparate(finalizingUserID.get("pq_finalizing_pic").toString());
					email.setToEmailAddress(tempArray);

					String[] ccEmailAddress = getMailIdSeparate("appsupport@marsaocean.com,leo@paragondynamics.in");
					email.setCcEmailAddress(ccEmailAddress);

					String[] bcc = { "support@paragondynamics.in" };
					email.setBccEmailAddress(bcc);

					email.setBodyHtml(stb.toString());
					if (flagrs1) {
						MailUtility.sendMail(email, "");
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			psl=pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Voyages W/o PQ End");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		}catch(Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
	} finally {
		try {
			if (pgConn != null && !pgConn.isClosed()) {
				if (pgPreStatement != null) {
					pgPreStatement.close();
				}
				pgConn.close();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
		
		
	}
	

	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

}
