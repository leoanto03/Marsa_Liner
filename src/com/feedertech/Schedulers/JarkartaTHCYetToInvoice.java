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

@Component("JarkartaTHCYetToInvoice")
public class JarkartaTHCYetToInvoice {

	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	DateFormat dateTimeFormat1 = new SimpleDateFormat("dd/MM/yyyy");

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	JdbcTemplate jdbcTemplate;

	private static String scheduleId;

	@Value("${scheduler.JarkartaTHCYetToInvoice}")
	public void setScheduleId(String val) {
		JarkartaTHCYetToInvoice.scheduleId = val;
	}

	public void runSchedule() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;

		try {
			System.out.println("Jakarta Pending THC ####SCHEDULER START####" + dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			
			  ResultSet rsSeqmanual = null;
			  
			  PreparedStatement pslSeqmanual =
			  pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			  pslSeqmanual.setString(1, scheduleId); rsSeqmanual =
			  pslSeqmanual.executeQuery(); while (rsSeqmanual.next()) { schedularSeqId =
			  rsSeqmanual.getString("scheduler_id"); if (schedularSeqId.contains("SC")) {
			  schedularSeqId = null; } }
			 
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = pgConn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Pending Jakarta THC");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			String listQ = "select ls.voyage_id as voyage,mm.mlo_code as customer,mm.mlo_short_name||'-'||mm.mlo_name as customerName,pm.payer_code as payer,"
					+ " pm.payer_short_name||'-'||pm.payer_name as payerName,ls.pol,ls.pod,ls.fpod,bolh.bl_no as blno,tjk.cost_id as jakId,to_char(ls.sailing_dt,'dd/mm/yyyy') sailingDt,"
					+ " ls.remarks,(COALESCE(ls.M20, 0) + COALESCE(ls.D20, 0) + COALESCE(ls.R20, 0) + COALESCE(ls.OOG20, 0) + COALESCE(ls.RI20, 0) + COALESCE(ls.FLEXI_20, 0) + COALESCE(ls.IMCO_20, 0)) AS total20,"
					+ " (COALESCE(ls.M40, 0) + COALESCE(ls.M45, 0) + COALESCE(ls.D40, 0) + COALESCE(ls.D45, 0) + COALESCE(ls.R40, 0) + COALESCE(ls.OOG40, 0) + COALESCE(ls.RI40, 0) + COALESCE(ls.FLEXI_40, 0) + COALESCE(ls.IMCO_40, 0)) AS TOTAL40 "
					+ " , case when null_or_empty(tjk.cost_id) then 'No Quotation (or) Sailing date is not between from and to date..!' else '' end as reason "
					+ " from loading_summary ls "
					+ " join ts_port_cost_idjkt tjk on tjk.cust_code = ls.mlo and ((tjk.pol = ls.pol) or (tjk.pol = ls.pod))  "
					+ " left join bill_of_lading_hdr bolh on bolh.loading_no = ls.loading_id "
					+ " left join mlo_master mm on mm.mlo_code = ls.mlo "
					+ " left join payer_master pm on pm.payer_code = tjk.payer_id  "
					+ " where ( ls.billing_terms in ('DF','D/F') or ls.special in ('DF','D/F') ) and case when ls.pol = 'IDJKT' then tjk.rate_type = 'Load' else tjk.rate_type = 'Discharge' end "
					+ " and bolh.bl_no not in (select distinct bl_no from phc_invoice_bl_dtl) and ls.sailing_dt between from_dt and to_dt "
					+ " order by ls.sailing_dt desc";

			Email email = new Email();
			StringBuffer stb = new StringBuffer();
			
			Statement st1 = null;
			ResultSet rs1 = null;

			stb.append("<html><body>");

			stb.append(
					"<h1><FONT face=Verdana color='BLACK'> Pending THC Invoices for Jakarta </FONT></h1> <br> ");
			
			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: BLACK;'>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BL No</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sailing Date</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Total 20</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Total 40</b></font></TD>"
							+ "<TD style='color: ORANGE;border-color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Missing Reason</b></font></TD>"
							+ "</TR>");
			
			st1 = pgConn.createStatement();
			rs1 = st1.executeQuery(listQ);

			while (rs1.next()) {
				stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(1) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(9) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(3) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(6) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(7) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(8) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(11) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(13) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(14) + "</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>" + rs1.getString(15) + "</font></td>"
						+ "</TR>");
			}

			stb.append("</table>\n\n\n\n\n\n\n\n");

			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
					+ "<br><br>Best Regards,<br>MARSALINER Support.");
			stb.append("</body></html>");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);

			String[] tempArray = getMailIdSeparate(
					"appsupport@marsaocean.com");
			email.setToEmailAddress(tempArray); 

			String[] bcc = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bcc);

			email.setSubject("Pending THC Invoices for Jakarta @" + dateTimeFormat1.format(new Date()));
			email.setBodyHtml(stb.toString());

			MailUtility.sendMail(email, "");

			psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Pending Jakarta THC");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			
			System.out.println("Jakarta Pending THC ####SCHEDULER END####" + dateTimeFormat.format(new Date()));
			
		} catch (Exception e) {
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
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			}

		}
	}

	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

}
