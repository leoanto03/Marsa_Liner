package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDao;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDtlBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceService;
import com.feedertech.finance.controlscreen.estimatesAfterCorrection.EstimatesAfterCorrectionDao;
import com.feedertech.finance.costingschedulerlog.CostingSchedulerLog;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Repository
@Component("EstimatesAfterCorrectionAlertScheduler")
public class EstimatesAfterCorrectionAlertScheduler extends MailUtility {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	DisbursementInvoiceDao disbursementInvoiceDao;
	
	@Autowired
	DisbursementInvoiceService disbursementInvoiceService;
	
	@Autowired
	EstimatesAfterCorrectionDao estimatesAfterCorrectionDao;
	
	@Autowired
	CostingSchedulerLog costingLog;
	
	private static String schedulerId;
	
	private static int costingSchedulerId;
	
	@Value("${scheduler.EstimatesAfterCorrectionAlertScheduler}")
	public void setScheduleId(String val) {
		EstimatesAfterCorrectionAlertScheduler.schedulerId = val;
	}

	public void runScheduleJob() throws Exception {
		
		Connection conn = null;
		String schedularSeqId = null;
		
		try {
			System.out.println("*** ADDED LOG : Estimate After Correction Scheduler Started ***");
			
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
			
//			PreparedStatement psLog = conn.prepareStatement(SchedulerQueryUtil.log_update);
//			psLog.setString(1, schedulerId);
//			psLog.setString(2, "Estimate After Correction Scheduler Started");
//			psLog.setString(3, schedularSeqId);
//			psLog.setString(4, ip);
//			psLog.execute();
			
			
			// -------------- START OF LOGIC  ---------------
			
			costingSchedulerId = costingLog.addSchedulerStartLog("EstimatesAfterCorrectionAlertScheduler");
			
			// TO CHANGE FOR LIVE
			String primaryQuery = "with all_cr as ( "
					+ "select voyage_id_cr as voyageCode, to_port_cr as port, port_sequence_cr as portSequence, null_or_empty(cr_reason, '') as remarks from vessel_arrival_hdr_crt_req vahcr "
					+ "WHERE vahcr.level2_apprej_date > NOW() - interval '24 HOURS' and vahcr.level_two_approved = 'Level Two Approved' "
					+ " "
					+ "union "
					+ " "
					+ "select voyage_no_cr as voyageCode, port_id_cr as port, port_sequence_cr as portSequence, null_or_empty(cr_reason, '') as remarks from vessel_departure_hdr_crt_req vdhcr "
					+ "where vdhcr.level2_apprej_date > NOW() - interval '24 HOURS' and vdhcr.level_two_approved = 'Level Two Approved' "
					+ " "
					+ "union "
					+ " "
					+ "select voyage as voyageCode, pol as port, port_sequence as portSequence, case when null_or_empty(string_agg(remarks, '')::varchar) = true then string_agg(fc_advise_no, '/') else string_agg(remarks, ' ')::varchar end as remarks from correction_advise ca "
					+ "where ca.approved_date > NOW() - interval '24 HOURS' and ca.approved_by is not null group by ca.voyage, ca.pol, ca.port_sequence, ca.remarks "
					+ " "
					+ "union "
					+ "	"
					+ "select voyage as voyageCode, ca.pod as port, ca.pod_seq as portSequence, case when null_or_empty(string_agg(remarks, '')::varchar) = true then string_agg(fc_advise_no, '/') else string_agg(remarks, ' ')::varchar end as remarks from correction_advise ca "
					+ "where ca.approved_date > NOW() - interval '24 HOURS' and ca.approved_by is not null group by ca.voyage, ca.pod, ca.pod_seq, ca.remarks "
					+ ") "
					+ "select voyageCode, port, portSequence, string_agg(remarks, ', ') as remarks from all_cr where voyageCode in (select distinct e.voyage_code from estimates e) group by voyageCode, port, portSequence"
					;
			
			//List<String> chargeList = Arrays.asList("20050001", "20050005", "20050004");
									
//			List<String> chargeList = Arrays.asList("20050001", "20050005", "10070004", "10050001", "10050002", "10050006", "10050007", "20050002", "20050004", "20050013", "20050021"
//					, "20050029", "20050027", "40070002", "20050032", "20050033", "20050026", "20050031", "20050005");
			
			
			PreparedStatement pst = conn.prepareStatement(primaryQuery);
			List<DisbursementInvoiceDtlBean> correctedList = new ArrayList<>();
			ResultSet rs = pst.executeQuery();
			List<String> voyagesLog = new ArrayList<>();
			while(rs.next()) {
				DisbursementInvoiceDtlBean schBean = new DisbursementInvoiceDtlBean();
				schBean.setVoyageCode(rs.getString("voyageCode"));
				schBean.setPortCode(rs.getString("portSequence").trim() + "-" + rs.getString("port").trim());
				schBean.setRemarks(rs.getString("remarks"));
				schBean.setAccountHeadCode("");
				schBean.setRefreshBy("SYSTEM");
				voyagesLog.add(rs.getString("voyageCode"));
				correctedList.add(schBean);
			}
			
			costingLog.addVoyagesLog(costingSchedulerId, voyagesLog);
			
			List<DisbursementInvoiceDtlBean> correctionChangesList = estimatesAfterCorrectionDao.getChargeDifference(correctedList, costingSchedulerId);
			
			sendAlertMail(correctionChangesList);
			costingLog.addSchedulerEndLog(costingSchedulerId);
			
			
			
			// -------------- END OF LOGIC ------------------------
			
//			psLog=conn.prepareStatement(SchedulerQueryUtil.log_update);
//			psLog.setString(1, schedulerId);
//			psLog.setString(2, "Estimate After Correction Scheduler END");
//			psLog.setString(3, schedularSeqId);
//			psLog.setString(4, ip);
//			psLog.execute();
//			
//			psLog = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
//			psLog .setString(1, schedulerId);
//			psLog .execute();
			conn.close();
			
		} catch(Exception e) {
			System.out.println("*** ADDED LOG : Error while executing scheduler ***");
			e.printStackTrace();
			costingLog.addSchedulerErrorLog(costingSchedulerId, e);
			//schedularSummary.updateErrorMsg(schedulerId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
		
	}

	private void sendAlertMail(List<DisbursementInvoiceDtlBean> correctionChangesList) throws Exception {
		
		try {

			Email email = new Email();

			StringBuffer mailContent = new StringBuffer("");
			mailContent.append("<html><body>");

			mailContent.append("<table align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'>"
					+ "	<tr style='background-color: yellow;'>"
					+ "	<td align='center' width='5%' height='22'><FONT face=Verdana size=2><b>Voyage</b></font></td>"
					+ "	<td align='center' width='5%' height='22'><FONT face=Verdana size=2><b>Port</b></font></td>"
					+ "	<td align='center' width='5%' height='22'><FONT face=Verdana size=2><b>Expense</b></font></td>"
					+ "	<td align='center' width='10%' height='22'><FONT face=Verdana size=2><b>Estimate Amount</b></font></td>"
					+ "	<td align='center' width='10%' height='22'><FONT face=Verdana size=2><b>Corrected Estimate Amount</b></font></td>"
					+ "	<td align='center' width='10%' height='22'><FONT face=Verdana size=2><b>Difference Amount</b></font></td>"
					+ "	<td align='center' width='10%' height='22'><FONT face=Verdana size=2><b>Reason</b></font></td></tr>");
			
			for(DisbursementInvoiceDtlBean bean : correctionChangesList) {
				mailContent.append("<tr>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyageCode() + "</font></td>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPortCode() + "</font></td>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getAccountHeadName() + "</font></td>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + Math.round(bean.getEstAmount()) + "</font></td>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + Math.round(bean.getCorrEstAmount()) + "</font></td>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + Math.round(bean.getAmountDifference()) + "</font></td>"
						+ "	<td align='center' width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getRemarks() + "</font></td></tr>");
			}

			mailContent.append("</table></body></html>");

			
			String fromAddress = "appsupport@marsaocean.com";
			String[] toAddress = { "appsupport@marsaocean.com" };
			String[] ccAddress = { "support@paragondynamics.in" };
			
			email.setFromEmailAddress(fromAddress);
			email.setToEmailAddress(toAddress);
			email.setCcEmailAddress(ccAddress);
			email.setSubject("Correction Request Changes");
			email.setBodyHtml(mailContent.toString());
			sendMail(email, "");
			
			System.out.println("MAIL SENT SUCCESSFULLY");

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
