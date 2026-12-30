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

@Component("MaerskGroupInvoice")
public class MaerskGroupInvoicePendingList extends MailUtility {

	private static String scheduleId;

	@Value("${scheduler.MaerskGroupInvoice}")
	public void setScheduleId(String val) {
		MaerskGroupInvoicePendingList.scheduleId = val;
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
			psl.setString(2, "MAERSK Group Invoice Pending List");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			ResultSet rs = null;
			PreparedStatement pst = null;

			String loadquery = null;


			loadquery = " select 'false' as select,i.invoice_no as invoiceNo, to_char(i.invoice_dt,'dd-mm-yyyy') as invoiceDt, i.voyage as voyage, get_customer_name(h.customer) as mlo,  "
					+ "b.pol as pol, b.pod as pod, v.sector_id as sector, l.wo_no as workOrder, h.amttotal as totaAmt,l.sailing_dt,h.quotation_no quotation_no,"
					+ "case when extract(day from l.sailing_dt) < 15 then  to_char(l.sailing_dt, 'Mon') || '-1' else  to_char(l.sailing_dt, 'Mon') || '-2'  end as period "
					+ "from  singleinvoice_bl_dtl i inner join singleinvoice_hdr h on i.invoice_no = h.invoice_no  inner join bill_of_lading_hdr b  on i.bl_no = b.bl_no   "
					+ "inner join loading_summary l on b.loading_no = l.loading_id  inner join voyage v on l.voyage_id = v.voyage_id  "
					+ "where v.sector_id in ('ECS 1', 'ECS 2') and l.mlo= 'C00042' and l.pol in ('EGPSD','EGPSE') and l.pod in ('EGPSD','EGPSE') "
					+ "and i.invoice_no not in (select single_inv_no from group_invoice_mapping_gi) "
					+ "AND l.sailing_dt >= DATE '2024-10-01' AND l.sailing_dt <= CURRENT_DATE  order by l.sailing_dt desc; ";
			Email email = new Email();

			st.append("<html><body>");
			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' style='background-color: orange;'><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "MAERSK Group Invoice Pending List</b></FONT></td></tr></TABLE><br> ");

			st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: green;'>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice No.</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice Date</b></font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sector</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Total Amount</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice Cycle</b></font></TD>" + "</TR>");

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();
			boolean flag = false;
			while (rs.next()) {

				PreparedStatement pstinsert = conn.prepareStatement(loadquery);
				pstinsert.execute();
				pstinsert.close();

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(3)
						+ "</font></TD><TD align='center'  width='13%' height='22'> <FONT face=Verdana size=2>" + rs.getString(4)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(5)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(6)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(7)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(8)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(10)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString(13) + "</font></TD></TR>");
				flag = true;
			}
			st.append("</table></body></html>");
			pst.close();
			rs.close();

			String from = "appsupport@marsaocean.com";
			String[] to = { "appsupport@marsaocean.com"};
			String[] cc = { "support@paragondynamics.in"};
			//String[] to = { "kavashkar@paragondynamics.in" };
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
			
			email.setBodyHtml(st.toString());
			email.setSubject("MAERSK Group Invoice Pending List");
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
			psl.setString(2, "MAERSK Group Invoice Pending List");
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
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

}
