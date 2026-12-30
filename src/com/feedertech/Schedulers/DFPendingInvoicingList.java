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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("DFPendingInvoicingList")
public class DFPendingInvoicingList {

	private static String scheduleId;

	@Value("${scheduler.DFPendingInvoicingList}")
	public void setScheduleId(String val) {
		DFPendingInvoicingList.scheduleId = val;
	}

	@Autowired
	SchedularSummary schedularSummary;

	public void dfpendinginvoicinglist() throws Exception {
		DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy");
		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;
		try {

			pgConn = DriverManager.getConnection(db, user, password);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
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

			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "DF Pending Invoicing Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			boolean flagrs1 = false;
			Email email = new Email();
			StringBuffer stb = new StringBuffer();

			stb.append("<html><body>");
			stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "DF Pending Invoice List </b></FONT></td></tr></TABLE><br> ");

			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DF INVOICE NO</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EXCESS INVOICE NO</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL ID</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DATE</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TYPE</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR NAME</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>QUOTATION NO</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DF AMOUNT</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DF TUES</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DF RATE</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>REMARKS</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VALID FROM</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VALID TILL</b></font></TD>"
							+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD>"
							+ "</TR>");

			try {

				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;

				queries = "    with loadingdf as ( "
						+ "        select distinct  loading_id,voyage_id,pol,fpod,sailing_dt from loading_summary  where ( billing_terms ='DF'or special ='DF' )  order by voyage_id,pol,fpod "
						+ "        ) , b as ( "
						+ "select distinct gh.invoice_no dfInvoiceNo,qi.gen_inv_no as excessInvoiceNo,a.df_vessel vesselId,a.df_voyage voyage,to_char(a.df_sailing_date,'dd/mm/yyyy') sailingDate,   case when a.option='1' then 'Multiple Port Pair' when a.option='2' then 'Round Trip' when a.option='3' then 'Legwise' end as type, df_service sectorName,a.created_dt,a.quotation_no quotationNo,df_amount dfAmount,df_teus dfTeus,rate dfRate,a.remarks,qpp.pol,a.customer,    qpp.pod,case when TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') ='01/01/0001' then ''   else TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY') end  validFrom,    case when TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') ='01/01/0001' then '' else TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY') end validTill,mlo_short_name||'-'||mlo_name as customerCode,case when is_df_draft='N' then 'Approved' when is_df_draft='Y' then 'Draft' else 'Draft' end isDraft,(select string_agg(loading_id,',') from loadingdf where a.df_voyage=loadingdf.voyage_id and loadingdf.pol=qpp.pol and loadingdf.fpod=qpp.pod) as loading_id  "
						+ "        from df_quotation a join df_QUOTATION_PORT_PAIR QPP on qpp.quotation_no=a.quotation_no left join quoteandinv qi on qi.quote_no= a.quotation_no   "
						+ "          left join mlo_master mlo on mlo.acct_head_code=a.customer  "
						+ "            left join generalinvoice_hdr gh on gh.inv_quotation =a.quotation_no where a.quotation_no not in('DF1017','DF1018') and a.active='Y' and gh.invoice_no IS NULL and a.df_voyage is not null and QPP.hold_release = 'false' and a.is_df_draft = 'N' order by a.CREATED_DT "
						+ "        )   "
						+ "               select case when null_or_empty(dfInvoiceNo) THEN 'N/A' else dfInvoiceNo end as dfInvoiceNo,case when null_or_empty(excessInvoiceNo) THEN 'N/A' else excessInvoiceNo end as excessInvoiceNo,   vesselId,voyage,sailingDate,type,case when null_or_empty(sectorName) THEN 'N/A' else sectorName end as sectorName,to_char(created_dt,'dd/mm/yyyy') created_dt,   quotationNo,dfAmount,dfTeus,dfRate,case when null_or_empty(remarks) THEN 'N/A' else remarks end as remarks,pol,customer,customerCode,pod,validfrom,validtill,   case when null_or_empty(loading_id) THEN 'N/A' else loading_id end as loading_id from b";

				st1 = pgConn.createStatement();
				rs1 = st1.executeQuery(queries);
				String tempstring = "";

				while (rs1.next()) {
					tempstring = rs1.getString(1);
					stb.append("<TR>" + "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(1) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(2) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(3) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(4) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(5) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(6) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(7) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(8) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(9) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(10) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(11) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(12) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(13) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(14) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(16) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(17) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(18) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(19) + "</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
							+ rs1.getString(20) + "</font></td>" + "</TR>");
					flagrs1 = true;
				}
				if (!flagrs1) {
					stb.append(
							"<tr><td align='left' height='22' colspan = '7'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();

			} catch (Exception e) {
				e.printStackTrace();
			}
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
					+ "<br><br>Best Regards,<br>MARSALINER Support.");
			stb.append("</body></html>");
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			String[] to = { "appsupport@marsaocean.com" };
			String[] cc = { "support@paragondynamics.in" };
 			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
			email.setSubject("DF Pending Invoicing List @" + " " + dateTimeFormat.format(new Date()));
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");

			psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "DF Pending Invoicing end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			e.printStackTrace();
			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Error_" + e.toString();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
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
				PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
				psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				String msg = "Error_" + e.toString();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			}

		}

	}

}
