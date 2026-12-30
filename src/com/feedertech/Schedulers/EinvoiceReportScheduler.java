package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("EinvoiceReportScheduler")
@Async
public class EinvoiceReportScheduler extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	public void runScheduleJob() throws Exception {
		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

		try {
			System.out.println("E-Invoice Submission Pending List");
			conn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			StringBuffer st = new StringBuffer();

			Email email = new Email();
			boolean flagrs1 = false, flagrs2 = false, flagrs3 = false;

			st.append("<html><body>");
			st.append("<b>1.General Invoice</b>\n\n");
			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Invoice Number</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Invoice Date</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Supplier</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Total Amount</b></font></TD>"
							+ "</TR>");

			String finalquery1 = "SELECT gh.INVOICE_NO AS InvoiceNo, TO_CHAR(gh.Invoice_dt, 'DD-MM-YYYY') AS InvoiceDate,"
					+ "CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS MloName,"
					+ "gh.tc_amount AS TotalTCamount "
					+ "FROM GENERALINVOICE_HDR gh LEFT JOIN generalinvoice_dtl gd ON gd.invoice_no = gh.invoice_no LEFT JOIN PAYER_MASTER pm ON pm.ACCT_HEAD_CODE = gh.MLO "
					+ "LEFT JOIN vendor_master vm ON vm.acct_head_code = gh.mlo WHERE gh.invoice_no LIKE '%MAGI25%' and  gh.CREATED_DT >= DATE '2025-07-01'"
					+ "and prod_uuid IS NULL OR TRIM(prod_uuid) = ''"
					+ "GROUP BY gh.INVOICE_NO, gh.Invoice_dt, gh.submissionUid, gh.uuid, gh.prod_submissionUid, gh.prod_uuid, gh.CUSTOMER, "
					+ "gh.MLO, pm.payer_name, vm.vendor_name, gh.subject, gh.currency, gh.exchange_rate, gh.tc_amount,gh.e_inv_dt_submitted,"
					+ "gh.status, gh.prod_e_inv_dt_submitted, gh.prod_status ORDER BY gh.CREATED_DT DESC";

			PreparedStatement pst1 = conn.prepareStatement(finalquery1);
			ResultSet rs1 = pst1.executeQuery();

			while (rs1.next()) {
				st.append(
						"<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString(1)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs1.getString(2)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs1.getString(3)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs1.getString(4) + "</font></TD></TR>");
				flagrs1 = true;
			}
			if (!flagrs1) {
				st.append(
						"<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");
			
			st.append("<br>\n\n\n\n\n\n\n\n");

			st.append("<b>2.Debit Note</b>\n\n");
			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Debit Number</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Date</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Supplier</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Total Amount</b></font></TD>"
							+ "</TR>");

			String finalquery2 = " SELECT pur_creditnote_no,TO_CHAR(pur_creditnote_date, 'DD-MM-YYYY') pur_creditnote_date,vm.vendor_name,tc_amount  tcamount "
					+ " FROM PURCHASE_CREDITNOTE_hdr  LEFT JOIN vendor_master vm on vm.acct_head_code=pur_creditnote_acct_head "
					+ " WHERE pur_creditnote_no like '%MAPDN25%' and  pur_created_date >= DATE '2025-07-01'  "
					+ " and prod_uuid IS NULL OR TRIM(prod_uuid) = ''ORDER BY pur_creditnote_date::date desc ";

			PreparedStatement pst2 = conn.prepareStatement(finalquery2);
			ResultSet rs2 = pst2.executeQuery();

			while (rs2.next()) {
				st.append(
						"<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs2.getString(1)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs2.getString(2)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs2.getString(3)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs2.getString(4) + "</font></TD></TR>");
				flagrs2 = true;
			}
			if (!flagrs2) {
				st.append(
						"<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");
			
			st.append("<br>\n\n\n\n\n\n\n\n");
			
			st.append("<b>3.Credit Note</b>\n\n");
			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Credit Number</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Date</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Supplier</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Total Amount</b></font></TD>"
							+ "</TR>");

			String finalquery3 = " SELECT creditnote_no,TO_CHAR(creditnote_date, 'DD-MM-YYYY') pur_created_date,"
					+ " CASE WHEN creditnote_account_head LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS MloName,cnh.tc_amount creditAmount "
					+ " FROM creditnote_hdr cnh  LEFT JOIN vendor_master vm on vm.acct_head_code=creditnote_account_head "
					+ " LEFT JOIN PAYER_MASTER pm on pm.ACCT_HEAD_CODE = creditnote_account_head WHERE creditnote_no like '%MACN25%' "
					+ " and creditnote_date >= DATE '2025-07-01' and prod_uuid IS NULL OR TRIM(prod_uuid) = '' ORDER BY creditnote_date::date desc ";

			PreparedStatement pst3 = conn.prepareStatement(finalquery3);
			ResultSet rs3 = pst3.executeQuery();

			while (rs3.next()) {
				st.append(
						"<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString(1)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString(2)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString(3)
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ rs3.getString(4) + "</font></TD></TR>");
				flagrs3 = true;
			}
			if (!flagrs3) {
				st.append(
						"<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
			}
			st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");

			String from = "appsupport@marsaocean.com";

			String[] to = {"appsupport@marsaocean.com","support@paragondynamics.in"};

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("E-Invoice Submission Pending List");

			sendMail(email, "");

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "
					+ " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, email.getSubject());
			pstInsert.setString(2, email.getFromEmailAddress());
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			int affectedRows = pstInsert.executeUpdate();
			System.out.println(affectedRows + " row(s) affected !!");
			pstInsert.close();

			System.out.println("E-Invoice Submission Pending List");

		} catch (Exception e) {
			System.out.println("E-Invoice Submission Pending List");
			e.printStackTrace();

			throw e;
		} finally {
			conn.close();
		}

	}

}
