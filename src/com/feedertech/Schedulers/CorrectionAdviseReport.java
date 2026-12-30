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

@Component("CorrectionAdviseReport")
public class CorrectionAdviseReport extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.CorrectionAdvice.CorrectionAdviceReport}")
	public void setScheduleId(String val) {
		CorrectionAdviseReport.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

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
			psl.setString(2, "Correction Advices Pending For Approval ");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			Email email = new Email();
			StringBuffer st = new StringBuffer();
			StringBuffer st1 = new StringBuffer();
			StringBuffer st2 = new StringBuffer();
			StringBuffer st3 = new StringBuffer();
			StringBuffer st5 = new StringBuffer();
			StringBuffer st6 = new StringBuffer();
			StringBuffer st7 = new StringBuffer();
			boolean flag1 = false;boolean flag2 = false;boolean flag3 = false;boolean flag4 = false, flag5 = false, flag6 = false,flag7 = false;
			
			//Included below logic to sent SPM, STS & IMS sector CA to Sherry, Sanil & Christopher in separate email 
			boolean sherrysanilChristopher1 = false;
			boolean sherrysanilChristopher2 = false;
			boolean sherrysanilChristopher3 = false;
			boolean sherrysanilChristopher4 = false;
			boolean sherrysanilChristopher5 = false;
			boolean sherrysanilChristopher6 = false;
			boolean sherrysanilChristopher7 = false;

			StringBuffer ssc1 = new StringBuffer();
			StringBuffer ssc2 = new StringBuffer();
			StringBuffer ssc3 = new StringBuffer();
			StringBuffer ssc4 = new StringBuffer();
			StringBuffer ssc5 = new StringBuffer();
			StringBuffer ssc6 = new StringBuffer();
			StringBuffer ssc7 = new StringBuffer();
			
			//For OPERATION 
			String queryforoper = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo  where ca.status in ('PA','W') and ca.department in ('DP002') order by ca.department,requestdate ";
			PreparedStatement pst3 = conn.prepareStatement(queryforoper);
			ResultSet rs3 = pst3.executeQuery();

			st.append("<html><body>");
			st.append("<div>Dear User,</div><br>");
			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");
			
			//For Sherry, Sanil & Christopher
			ssc1.append("<html><body>");
			ssc1.append("<div>Dear User,</div><br>");
			ssc1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			while (rs3.next()) {
				if (rs3.getString("departmentcode") != null && rs3.getString("departmentcode").equalsIgnoreCase("DP002")) {

					if (rs3.getString("sector").toString().equalsIgnoreCase("SPM") || rs3.getString("sector").toString().equalsIgnoreCase("STS") || rs3.getString("sector").toString().equalsIgnoreCase("IMS")) {
						sherrysanilChristopher1 = true;
						ssc1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("requestdate") + "</font></TD></TR>");
					} else {
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("vessel")		
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("requestdate") + "</font></TD></TR>");
						flag1 = true;
					}
				}
			}
			if(!flag1) {
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				flag1 = true;
			}
			
			//Commented based on Sherry Req
			/*
			 * if(!sherrysanilChristopher1) { ssc1.
			 * append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			 * + "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" +
			 * "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
			 * sherrysanilChristopher1 = true; }
			 */
			st.append("</table></body></html>");
			ssc1.append("</table></body></html>");
			rs3.close();
			pst3.close();
			st.append("<br>");
			ssc1.append("<br>");

			String from = "appsupport@marsaocean.com";
			String toMail = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - OPERATION");
			String[] to = {};
			to = toMail.split(",");
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			//System.out.println("OPERATION = " + flag1);
			if (flag1) {
				sendMail(email, "");
			}
			
			String fromSSC1 = "appsupport@marsaocean.com";
			String toMailSSC1 = "appsupport@marsaocean.com,leo@paragondynamics.in";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - OPERATION");
			String[] toSSC1 = {};
			toSSC1 = toMailSSC1.split(",");
			email.setFromEmailAddress(fromSSC1);
			email.setToEmailAddress(toSSC1);
			email.setBodyHtml(ssc1.toString());
			if (sherrysanilChristopher1) {
				sendMail(email, "");
			}
			//For OPERATION close			
			
			//For Trade
			String finalquery = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo where ca.status in ('PA','W') and ca.department in ('DP015') order by ca.department,requestdate ";
			PreparedStatement psst3 = conn.prepareStatement(finalquery);
			ResultSet rss3 = psst3.executeQuery();
			
			
			
			
			st1.append("<html><body>");
			st1.append("<div>Dear User,</div><br>");
			st1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			//For Sherry, Sanil & Christober
			ssc2.append("<html><body>");
			ssc2.append("<div>Dear User,</div><br>");
			ssc2.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc2.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			while (rss3.next()) {
				if (rss3.getString("departmentcode") != null && rss3.getString("departmentcode").equalsIgnoreCase("DP015")) {

					if (rss3.getString("sector").toString().equalsIgnoreCase("SPM") || rss3.getString("sector").toString().equalsIgnoreCase("STS") || rss3.getString("sector").toString().equalsIgnoreCase("IMS")) {
						ssc2.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("fc_advise_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("vessel")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("sector")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("pod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("fpod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("mlo")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("slot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("subslot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("special")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("billingterms")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("invoiceno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("depname")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("teus")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("requestdate") + "</font></TD></TR>");
						sherrysanilChristopher2 = true;
					} else {
						st1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss3.getString("requestdate") + "</font></TD></TR>");
						flag2 = true;
					}

				}

			}
			//Commented based on Sherry Req
			/*if(!flag2) {
				st1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				flag2 = true;
			}*/

			//Commented based on Sherry Req
			/*if (!sherrysanilChristopher2) {
				ssc2.append(
						"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>"
								+ "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				sherrysanilChristopher2 = true;
			}*/
			 
			st1.append("</table></body></html>");
			ssc2.append("</table></body></html>");
			rss3.close();
			psst3.close();
			st1.append("<br>");
			ssc2.append("<br>");

			String from1 = "appsupport@marsaocean.com";
			String toMail1 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - TRADE");
			String[] to1 = {};
			to1 = toMail1.split(",");
			email.setFromEmailAddress(from1);
			email.setToEmailAddress(to1);
			email.setBodyHtml(st1.toString());
			//System.out.println("Customer Service = " + flag2);
			if (flag2) {
				sendMail(email, "");
			}
			String fromssc2 = "appsupport@marsaocean.com";
			String toMailssc2 = "appsupport@marsaocean.com,leo@paragondynamics.in";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - TRADE");
			String[] tossc2 = {};
			tossc2 = toMailssc2.split(",");
			email.setFromEmailAddress(fromssc2);
			email.setToEmailAddress(tossc2);
			email.setBodyHtml(ssc2.toString());
			if (sherrysanilChristopher2) {
				sendMail(email, "");
			}
			//For Trade close

			//For Customer Service
			String queryfor = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo where ca.status in ('PA','W') and ca.department in ('DP003') order by ca.department,requestdate ";
			PreparedStatement psst1 = conn.prepareStatement(queryfor);
			ResultSet rss1 = psst1.executeQuery();
			
			st2.append("<html><body>");
			st2.append("<div>Dear User,</div><br>");
			st2.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st2.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			//For Sherry, Sanil & Christober
			ssc3.append("<html><body>");
			ssc3.append("<div>Dear User,</div><br>");
			ssc3.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc3.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");
			while (rss1.next()) {
				if (rss1.getString("departmentcode") != null && rss1.getString("departmentcode").equalsIgnoreCase("DP003")) {
					if (rss1.getString("sector").toString().equalsIgnoreCase("SPM") || rss1.getString("sector").toString().equalsIgnoreCase("STS") || rss1.getString("sector").toString().equalsIgnoreCase("IMS")) {
						ssc3.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("fc_advise_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("vessel")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("sector")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("pod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("fpod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("mlo")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("slot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("subslot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("special")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("billingterms")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("invoiceno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("depname")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("teus")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("requestdate") + "</font></TD></TR>");
						sherrysanilChristopher3 = true;
					} else {
						st2.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss1.getString("requestdate") + "</font></TD></TR>");
						flag3 = true;
					}
				}

			}
			if(!flag3) {
				st2.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available !</b></FONT></td></tr></TABLE><br> ");
				flag3 = true;
			}

			//Commented based on Sherry Req
			/*
			 * if(!sherrysanilChristopher3) { ssc3.
			 * append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			 * + "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" +
			 * "No Pending Records Available !</b></FONT></td></tr></TABLE><br> ");
			 * sherrysanilChristopher3 = true; }
			 */
			st2.append("</table></body></html>");
			ssc3.append("</table></body></html>");
			rss1.close();
			psst1.close();
			st2.append("<br>");
			ssc3.append("<br>");

			String from11 = "appsupport@marsaocean.com";
			String toMail11 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - Customer Service");
			String[] to11 = {};
			to11 = toMail11.split(",");
			email.setFromEmailAddress(from11);
			email.setToEmailAddress(to11);
			email.setBodyHtml(st2.toString());
			//System.out.println("PRICING = " + flag3);
			if (flag3) {
				sendMail(email, "");
			}
			String fromssc3 = "appsupport@marsaocean.com";
			String toMailssc3 = "appsupport@marsaocean.com,leo@paragondynamics.in";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - Customer Service");
			String[] tossc3 = {};
			tossc3 = toMailssc3.split(",");
			email.setFromEmailAddress(fromssc3);
			email.setToEmailAddress(tossc3);
			email.setBodyHtml(ssc3.toString());
			if (sherrysanilChristopher3) {
				sendMail(email, "");
			}
			//For Customer Service close
			
			//For  PRICING
			String queryforobj = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo where ca.status in ('PA','W') and ca.department in ('DP013') order by ca.department,requestdate ";
			PreparedStatement psst2 = conn.prepareStatement(queryforobj);
			ResultSet rss2 = psst2.executeQuery();
			st3.append("<html><body>");
			st3.append("<div>Dear User,</div><br>");
			st3.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st3.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");
			
			ssc4.append("<html><body>");
			ssc4.append("<div>Dear User,</div><br>");
			ssc4.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc4.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			while (rss2.next()) {
				if (rss2.getString("departmentcode") != null && rss2.getString("departmentcode").equalsIgnoreCase("DP013")) {

					if (rss2.getString("sector").toString().equalsIgnoreCase("SPM") || rss2.getString("sector").toString().equalsIgnoreCase("STS") || rss2.getString("sector").toString().equalsIgnoreCase("IMS")) {
						ssc4.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("fc_advise_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("vessel")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("sector")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("pod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("fpod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("mlo")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("slot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("subslot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("special")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("billingterms")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("invoiceno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("depname")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("teus")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("requestdate") + "</font></TD></TR>");
						sherrysanilChristopher4 = true;
					} else {
						st3.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss2.getString("requestdate") + "</font></TD></TR>");
						flag4 = true;
					}
				}

			}
			if(!flag4) {
				st3.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				flag4 = true;
			}

			//Commented based on Sherry Req
			/*
			 * if(!sherrysanilChristopher4) { ssc4.
			 * append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			 * + "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" +
			 * "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
			 * sherrysanilChristopher4 = true; }
			 */

			st3.append("</table></body></html>");
			ssc4.append("</table></body></html>");
			rss2.close();
			psst2.close();
			st3.append("<br>");
			ssc4.append("<br>");

			String from111 = "appsupport@marsaocean.com";
			String toMail111 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - PRICING ");
			String[] to111 = {};
			to111 = toMail111.split(",");
			email.setFromEmailAddress(from111);
			email.setToEmailAddress(to111);
			email.setBodyHtml(st3.toString());
			//System.out.println("TRADE = " + flag4);
			if (flag4) {
				sendMail(email, "");
			}
			String fromssc4 = "appsupport@marsaocean.com";
			String toMailssc4 = "appsupport@marsaocean.com,leo@paragondynamics.in";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - PRICING ");
			String[] tossc4 = {};
			tossc4 = toMailssc4.split(",");
			email.setFromEmailAddress(fromssc4);
			email.setToEmailAddress(tossc4);
			email.setBodyHtml(ssc4.toString());
			if (sherrysanilChristopher4) {
				sendMail(email, "");
			}
			//For  PRICING close
			
			
			//For Tender
			String queryForTender = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo where ca.status in ('PA','W') and ca.department in ('DP022') order by ca.department,requestdate ";
			PreparedStatement psst5 = conn.prepareStatement(queryForTender);
			ResultSet rss5 = psst5.executeQuery();
			
			
			
			
			st5.append("<html><body>");
			st5.append("<div>Dear User,</div><br>");
			st5.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st5.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			//For Sherry, Sanil & Christober
			ssc5.append("<html><body>");
			ssc5.append("<div>Dear User,</div><br>");
			ssc5.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc5.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			while (rss5.next()) {
				if (rss5.getString("departmentcode") != null && rss5.getString("departmentcode").equalsIgnoreCase("DP022")) {

					if (rss5.getString("sector").toString().equalsIgnoreCase("SPM") || rss5.getString("sector").toString().equalsIgnoreCase("STS") || rss5.getString("sector").toString().equalsIgnoreCase("IMS")) {
						ssc5.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("fc_advise_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("vessel")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("sector")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("pod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("fpod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("mlo")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("slot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("subslot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("special")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("billingterms")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("invoiceno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("depname")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("teus")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("requestdate") + "</font></TD></TR>");
						sherrysanilChristopher5 = true;
					} else {
						st5.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss5.getString("requestdate") + "</font></TD></TR>");
						flag5 = true;
					}

				}

			}
			if(!flag5) {
				st5.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				flag5 = true;
			}

			//Commented based on Sherry Req
			/*
			 * if(!sherrysanilChristopher5) { ssc5.
			 * append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			 * + "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" +
			 * "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
			 * sherrysanilChristopher5 = true; }
			 */
			st5.append("</table></body></html>");
			ssc5.append("</table></body></html>");
			rss5.close();
			psst5.close();
			st5.append("<br>");
			ssc5.append("<br>");

			String from5 = "appsupport@marsaocean.com";
			String toMail5 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - TENDER");
			String[] to5 = {};
			to5 = toMail5.split(",");
			email.setFromEmailAddress(from5);
			email.setToEmailAddress(to5);
			email.setBodyHtml(st5.toString());
			//System.out.println("Customer Service = " + flag2);
			if (flag5) {
				sendMail(email, "");
			}
			String fromssc5 = "appsupport@marsaocean.com";
			String toMailssc5 = "appsupport@marsaocean.com,leo@paragondynamics.in";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - TENDER");
			String[] tossc5 = {};
			tossc5 = toMailssc5.split(",");
			email.setFromEmailAddress(fromssc5);
			email.setToEmailAddress(tossc5);
			email.setBodyHtml(ssc5.toString());
			if (sherrysanilChristopher5) {
				sendMail(email, "");
			}
			//For Tender close
			
			
			//For REDSEA
			String queryForRedSea = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo where ca.status in ('PA','W') and ca.department in ('DP023') order by ca.department,requestdate ";
			PreparedStatement psst6 = conn.prepareStatement(queryForRedSea);
			ResultSet rss6 = psst6.executeQuery();
			
			
			
			
			st6.append("<html><body>");
			st6.append("<div>Dear User,</div><br>");
			st6.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st6.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			//For Sherry, Sanil & Christober
			ssc6.append("<html><body>");
			ssc6.append("<div>Dear User,</div><br>");
			ssc6.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc6.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			while (rss6.next()) {
				if (rss6.getString("departmentcode") != null && rss6.getString("departmentcode").equalsIgnoreCase("DP023")) {

					if (rss6.getString("sector").toString().equalsIgnoreCase("SPM") || rss6.getString("sector").toString().equalsIgnoreCase("STS") || rss6.getString("sector").toString().equalsIgnoreCase("IMS")) {
						ssc6.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("fc_advise_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("vessel")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("sector")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("pod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("fpod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("mlo")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("slot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("subslot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("special")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("billingterms")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("invoiceno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("depname")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("teus")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("requestdate") + "</font></TD></TR>");
						sherrysanilChristopher6 = true;
					} else {
						st6.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss6.getString("requestdate") + "</font></TD></TR>");
						flag6 = true;
					}

				}

			}
			if(!flag6) {
				st6.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				flag6 = true;
			}

			//Commented based on Sherry Req
			/*
			 * if(!sherrysanilChristopher6) { ssc6.
			 * append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			 * + "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" +
			 * "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
			 * sherrysanilChristopher6 = true; }
			 */
			st6.append("</table></body></html>");
			ssc6.append("</table></body></html>");
			rss6.close();
			psst6.close();
			st6.append("<br>");
			ssc6.append("<br>");

			String from6 = "appsupport@marsaocean.com";
			String toMail6 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - REDSEA");
			String[] to6 = {};
			to6 = toMail6.split(",");
			email.setFromEmailAddress(from6);
			email.setToEmailAddress(to6);
			email.setBodyHtml(st6.toString());
			//System.out.println("Customer Service = " + flag2);
			if (flag6) {
				sendMail(email, "");
			}
			String fromssc6 = "appsupport@marsaocean.com";
			String toMailssc6 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - REDSEA");
			String[] tossc6 = {};
			tossc6 = toMailssc6.split(",");
			email.setFromEmailAddress(fromssc6);
			email.setToEmailAddress(tossc6);
			email.setBodyHtml(ssc6.toString());
			if (sherrysanilChristopher6) {
				sendMail(email, "");
			}
			//For REDSEA close
			
			
			//For SINGAPORE TEAM
			String queryForSG = "select vessel,voyage,v.sector_id as sector ,pol,pod,fpod,get_company(slot) as slot,get_company(subslot) as subslot,case when special is null then ' ' else (case when special <> '' then special else ' ' end )end special,case when billingterms is null then ' ' else (case when billingterms <> '' then billingterms else ' ' end )end billingterms, "
					+ " case when invoice_no is null then ' ' else (case when invoice_no <> '' then invoice_no else ' ' end )end as invoiceno,no_of_teus as teus,TO_CHAR(ca.created_dt,'DD/MM/YYYY' )as requestdate,department as departmentcode, dept_name as depname,mlo_name as mlo ,ca.fc_advise_no from  correction_advise ca "
					+ " inner join voyage v on v.vessel_id = ca.vessel  and voyage_id = ca.voyage "
					+ " inner join department_master dp on dp.dept_code=ca.department left join mlo_master on mlo_code = mlo where ca.status in ('PA','W') and ca.department in ('DP025') order by ca.department,requestdate ";
			PreparedStatement psst7 = conn.prepareStatement(queryForSG);
			ResultSet rss7 = psst7.executeQuery();
			
			
			
			
			st7.append("<html><body>");
			st7.append("<div>Dear User,</div><br>");
			st7.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			st7.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			//For Sherry, Sanil & Christober
			ssc7.append("<html><body>");
			ssc7.append("<div>Dear User,</div><br>");
			ssc7.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='green'><b>" + "Correction Advices Pending For Approval  </b></FONT></td></tr></TABLE><br> ");
			ssc7.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CA No.</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pol</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Pod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Fpod</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Department </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>No of Tues </b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=3><b>Requested Date</b></font></TD>" + "</TR>");

			while (rss7.next()) {
				if (rss7.getString("departmentcode") != null && rss7.getString("departmentcode").equalsIgnoreCase("DP025")) {

					if (rss7.getString("sector").toString().equalsIgnoreCase("SPM") || rss7.getString("sector").toString().equalsIgnoreCase("STS") || rss7.getString("sector").toString().equalsIgnoreCase("IMS")) {
						ssc7.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("fc_advise_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("vessel")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("sector")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("pod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("fpod")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("mlo")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("slot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("subslot")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("special")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("billingterms")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("invoiceno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("depname")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("teus")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("requestdate") + "</font></TD></TR>");
						sherrysanilChristopher7 = true;
					} else {
						st7.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("fc_advise_no")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("voyage")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("fpod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("mlo")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("slot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("subslot")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("special")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("billingterms")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("invoiceno")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("depname")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("teus")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rss7.getString("requestdate") + "</font></TD></TR>");
						flag7 = true;
					}

				}

			}
			if(!flag7) {
				st7.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" + "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
				flag7 = true;
			}

			//Commented based on Sherry Req
			/*
			 * if(!sherrysanilChristopher6) { ssc6.
			 * append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			 * + "<tr><td align='center' ><FONT face=Verdana size=2 color='red'><b>" +
			 * "No Pending Records Available ! </b></FONT></td></tr></TABLE><br> ");
			 * sherrysanilChristopher6 = true; }
			 */
			st7.append("</table></body></html>");
			ssc7.append("</table></body></html>");
			rss7.close();
			psst7.close();
			st7.append("<br>");
			ssc7.append("<br>");

			String from7 = "appsupport@marsaocean.com";
			String toMail7 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval - SINGAPORE TEAM");
			String[] to7 = {};
			to7 = toMail7.split(",");
			email.setFromEmailAddress(from7);
			email.setToEmailAddress(to7);
			email.setBodyHtml(st7.toString());
			//System.out.println("Customer Service = " + flag2);
			if (flag7) {
				sendMail(email, "");
			}
			String fromssc7 = "appsupport@marsaocean.com";
			String toMailssc7 = "appsupport@marsaocean.com";
			email.setSubject("Correction Advices Pending For Approval (SPM, STS & IMS Sectors) - SINGAPORE TEAM");
			String[] tossc7 = {};
			tossc7 = toMailssc7.split(",");
			email.setFromEmailAddress(fromssc7);
			email.setToEmailAddress(tossc7);
			email.setBodyHtml(ssc7.toString());
			if (sherrysanilChristopher7) {
				sendMail(email, "");
			}
			//For SINGAPORE TEAM close
						
			
			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Correction Advices Pending For Approval ");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			e.printStackTrace();

			throw e;
		} finally {

			conn.close();
		}
	}
}
