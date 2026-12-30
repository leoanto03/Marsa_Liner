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

@Component("OverAllocationofInvoices")
public class OverAllocationofInvoices extends MailUtility {
	
	
	private static String scheduleId;
	@Value("${scheduler.OverAllocationofInvoices}")
	public void setScheduleId(String val) {
		OverAllocationofInvoices.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	

	@Autowired
	SchedularSummary schedularSummary;
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		StringBuffer st = new StringBuffer();
		StringBuffer st1 = new StringBuffer();
		
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;
		try {
			
			String probFile = ConfigurationProps.exportFilesPath;
			conn = DriverManager.getConnection(db, user, password);
			
			Class.forName("org.postgresql.Driver");
			
			String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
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
				
				PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Over Allocation of Invoice Alert scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy')  ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();
				
				Email email = new Email();
				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
				
				st.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Invoice No</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Receipt NO</b></font></TD>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Payer</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Receipt Amount</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Invoice Amount</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Allocated Amount</b></font></TD>"
							+"<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Dif in Rec_Allo amount</b></font></TD>"
							+"<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Dif in Allo_Inv amount</b></font></TD>"
							+"<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Difference</b></font></TD>"
							+"<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Status</b></font></TD>"
				            + "</TR>");
				
				String finalquery = "with cbr as(\r\n" + 
						"select receipt_voucher_no,invoice,rcd_amt_usd,invoice_amt,acct_head,alloted_dt from cb_receipt_invoice_dtl\r\n" + 
						")\r\n" + 
						",cb as(\r\n" + 
						"select receipt_voucher_no,invoice,rcd_amt_usd,invoice_amt,alloted_dt,sum(cd.bc_amount) cdl_bc_amt,cbr.acct_head payer from cbr\r\n" + 
						"left outer join cashbank_receipt_hdr ch on ch.voucher_no = cbr.receipt_voucher_no\r\n" + 
						"left outer join cashbank_receipt_dtl cd on cd.voucher_no = ch.voucher_no and cd.voucher_no = cbr.receipt_voucher_no\r\n" + 
						"group by receipt_voucher_no,invoice,rcd_amt_usd,invoice_amt,alloted_dt,cbr.acct_head\r\n" + 
						")\r\n" + 
						",sum_cb as(\r\n" + 
						"select distinct receipt_voucher_no,string_agg(invoice,',') invoice , sum(rcd_amt_usd) rcd_amt_usd, sum(invoice_amt) invoice_amt, cdl_bc_amt,string_agg(payer,',') payer from cb\r\n" + 
						"where alloted_dt = now()::date group by receipt_voucher_no,cdl_bc_amt order by receipt_voucher_no,invoice\r\n" + 
						")\r\n" + 
						", res1 as(\r\n" + 
						"select receipt_voucher_no as receiptNo,invoice as invoiceNo,payer, rcd_amt_usd as receiptAmount, invoice_amt as invoiceAmount, cdl_bc_amt as allocatedAmount, \r\n" + 
						"(cdl_bc_amt - rcd_amt_usd) diff_rec_alloc, \r\n" + 
						"(rcd_amt_usd - invoice_amt) diff_alloc_inv, \r\n" + 
						"(cdl_bc_amt - rcd_amt_usd) diff, case when cdl_bc_amt > rcd_amt_usd then 'Allocation amount is exceeding Receipt amount' when rcd_amt_usd > invoice_amt then 'Allocation Invoice amount is exceeding Receipt amount' else 'Cleared' end as status from sum_cb \r\n" + 
						"order by receipt_voucher_no )\r\n" + 
						"select * from res1 where status !='Cleared' order by receiptNo";
				
				PreparedStatement pst3 = conn.prepareStatement(finalquery);
				ResultSet rs3 = pst3.executeQuery();
				
				boolean flag=false;
				while (rs3.next()) {
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("invoiceNo")
			         		+	"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("receiptNo")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("payer")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("receiptAmount")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("invoiceAmount")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("allocatedAmount")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("diff_rec_alloc")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("diff_alloc_inv")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("diff")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("status")
							+ "</font></TD></TR>");
					flag = true;
				}
				
				st.append("</table></body></html>");
				System.out.println("Row count is flag:"+flag);
				
				rs3.close();
	 			pst3.close();

				String from ="support@paragondynamics.in";
				String[] to = { "karthiksurya2396@gmail.com"};
				
				String[] Cc = {"sgopes@gmail.com"};
				email.setCcEmailAddress(Cc);
				
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(st.toString());
				System.out.print(email.getBodyHtml());
				email.setSubject("Over Allocation of Invoices (MARSALINER)");
//				if(!flag)
//				{
				sendMail(email, "");
			//}
				
				String finalstring="";
				for (int i = 0; i<to.length; i++) {
					finalstring += to[i]+",";
					}
				finalstring = finalstring.substring(0,finalstring.length()-1);
				System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

				String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
			" values (?,?,?,?,now()) ";

			 PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			 pstInsert.setString(1, email.getSubject());
			 pstInsert.setString(2, email.getFromEmailAddress());
		     pstInsert.setString(3, finalstring);
			 pstInsert.setString(4, "N");
			 int affectedRows = pstInsert.executeUpdate();
			 System.out.println(affectedRows + " row(s) affected !!");
			 pstInsert.close();
			 
				psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Over Allocation of Invoice Alert scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

				} catch (Exception e) {
					e.printStackTrace();
					schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

					throw e;
				}finally{
					conn.close();
				}
	}

}
