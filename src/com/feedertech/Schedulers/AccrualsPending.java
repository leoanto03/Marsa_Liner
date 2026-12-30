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

@Component("AccrualsPending")
public class AccrualsPending extends MailUtility{

	
	private static String scheduleId;
	@Value("${scheduler.AccrualsPending.Report}")
	public void setScheduleId(String val) {
		AccrualsPending.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	SchedularSummary schedularSummary;


	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("AccrualsPending####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
			conn = DriverManager.getConnection(db,user,password);
			
			/*String schedularSeqId = null;
			ResultSet rsSeq=null;
			PreparedStatement pslSeq=conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
			rsSeq= pslSeq.executeQuery();
			while(rsSeq.next()){
				schedularSeqId = rsSeq.getString("scheduler_id");
			}*/
			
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
			psl.setString(2, "Accurals Pending Loading / Invoice Scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			    StringBuffer st = new StringBuffer();
				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy') ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();

				java.util.Date today = new java.util.Date();
				Email email = new Email();
				boolean flag=false;

				st.append("Accruals Pending Loading / Invoice(MARSALINER)\n\n");

				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JVTS INVOICE / LOADING</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
						+ "</TR>");

 			String finalquery1 = "with jv as (select journal_no from journalvoucher_dtl where journal_account_head = '20050017' and journal_no like '%MJVTS%' group by journal_no having sum(journal_credit) > 0)\r\n" + 
 					"select distinct invoice_no,vessel_id,voyage_id,sector_id from jv_ts_port_cost_bk where (invoice_no,voyage_id) not in\r\n" + 
 					"(select  * from ( select distinct substring(journal_narration,35, 8) invoice_no,journal_voyage from journalvoucher_dtl where journal_no in (select *  from jv) and journal_no like '%MJVTS%' and substring(journal_narration,35, 8) like 'LO%' ) a order by invoice_no) and invoice_no like 'LO%' and invoice_dt>=to_date('01/01/2020','dd/mm/YYYY')\r\n" + 
 					"union\r\n" + 
 					"select distinct invoice_no,vessel_id,voyage_id,sector_id from jv_ts_port_cost_bk where (invoice_no,voyage_id) not in (select * from ( select distinct substring(journal_narration,35, 10) invoice_no,journal_voyage from journalvoucher_dtl where journal_no in (select * from jv) and journal_no like '%MJVTS%' and substring(journal_narration,35, 10) like 'MIN%') a order by invoice_no ) and invoice_no like 'MIN%' and invoice_dt>=to_date('01/01/2020','dd/mm/YYYY')";

			PreparedStatement pst1 = conn.prepareStatement(finalquery1);
			ResultSet rs1 = pst1.executeQuery();

			while (rs1.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}
			if(!flag){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
			st.append("</table>\n\n\n\n\n\n\n\n");
			
			
			
			//JVT//

			st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JVT INVOICE / LOADING</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
			+ "</TR>");

			String finalquery2 = "\r\n" + 
									"select distinct invoice_no,vessel_id,voyage_id,sector_id from trans_posting_with_thcphc_old_bk where   \r\n" + 
									" (invoice_no,voyage_id) not in (\r\n" + 
									" select  substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1),journal_voyage\r\n" + 
									" from JOURNALVOUCHER_DTL WHERE  journal_account_head not in ('20080008','20080001','20080028') and journal_no like '%JVT%' and journal_no not like '%JVTS%' and substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1) in (select invoice_no from trans_posting_with_thcphc_old_bk)) and invoice_dt >= '2020-01-01' ";
			 System.out.println(finalquery2);

						PreparedStatement pst2 = conn.prepareStatement(finalquery2);
						ResultSet rs2 = pst2.executeQuery();

						
						while (rs2.next()) {
							st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(1)+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(2)+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(3)+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(4)+
									"</font></TD></TR>");
									flag=true;
									}
						if(!flag){
							st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
						}
						st.append("</table>\n\n\n\n\n\n\n\n");
			st.append("</body></html>");



			st.append("\n\n\n\nThanks,\n\n");
			st.append("\n\n Team - Marsa Ocean");

 			rs1.close();
 			pst1.close();
 			
 			String from = "appsupport@marsaocean.com";
 			
 			String[] to = {"support@paragondynamics.in"};
  			
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			String[] bccMail = { "marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			email.setSubject("Accruals Pending Loading / Invoice (MARSALINER):"+date);
		    //if(flag){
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
			psl.setString(2, "Accurals Pending Loading / Invoice Scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		    System.out.println("AccrualsPending####COMPLETED####");

			} catch (Exception e) {
				System.out.println("AccrualsPending####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				throw e;
			} finally{
				conn.close();
			}
		
}
 


}
