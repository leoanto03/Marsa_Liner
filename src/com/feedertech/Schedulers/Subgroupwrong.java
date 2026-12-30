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

@Component("Subgroupwrong")
public class Subgroupwrong extends MailUtility{

	
	private static String scheduleId;
	@Value("${scheduler.Subgroupwrong}")
	public void setScheduleId(String val) {
		Subgroupwrong.scheduleId = val;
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
			System.out.println("Subgroupwrong Scheduler####START####");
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
			psl.setString(2, "Subgroupwrong Scheduler start");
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
				boolean flagrs1=false,flagrs2=false,flagrs3=false,flagrs4=false,flagrs5=false,flagrs6=false,flagrs7=false,flagrs8=false,flagrs9=false,flagrs10=false,flagrs11=false,flagrs12=false,flagrs13=false,flagrs14=false,flagrs15=false;

				st.append("Wrong Sub Group / Account posted in GL Report(MARSALINER)\n\n");

				st.append("<html><body>");
				
st.append(
		"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
			+ "</b></FONT></td></tr></TABLE><br> ");
st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>TRANSACTION NO</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LEDGER DATE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>MAIN ACCOUNT CODE-NAME</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>WRONG SUB GROUP CODE - NAME</b></font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CORRECT SUB GROUP CODE - NAME</b></font></td>"


			+ "</TR>");



	//}
	String PDA1="PDA";
	String finalquery15 = ""
			+ "select distinct particulars, to_char(ledger_dt,'dd/mm/yyyy') ledgerDt, concat(ah.acct_head_code || '-' || ah.acct_head_name) mainAcc, "
			+ "concat(substring(gl.sub_group_code,1,4) || '-' || sub1.sub_group_acct_name) wrongSubGroup "
			+ ", concat(sub.sub_group_acct_code || '-' || sub.sub_group_acct_name) correctSubGroup "
			+ "from general_ledger gl "
			+ "		left join account_head_master ah on ah.acct_head_code = account_head "
			+ "		left join sub_group_acct_master sub on sub.sub_group_acct_code=substring(account_head,1,4) "
			+ "		left join sub_group_acct_master sub1 on sub1.sub_group_acct_code=gl.sub_group_code "
			+ "		where sub_group_code != substring(account_head,1,4) order by to_char(ledger_dt,'dd/mm/yyyy')";
	
PreparedStatement pst15 = conn.prepareStatement(finalquery15);
ResultSet rs15 = pst15.executeQuery();

while (rs15.next()) {
st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(1)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(2)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(3)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(4)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(5)+


"</font></TD></TR>");
flagrs15=true;
			}
if(!flagrs15){
	st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
}
st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");



			st.append("\n\n\n\nThanks,\n\n<br>");
			st.append("\n\n Team - Marsa Ocean");

 			/*rs3.close();
 			pst3.close();*/
 			
 			String from = "appsupport@marsaocean.com";
 			String[] to = {"support@paragondynamics.in"};
 			
 			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString()); 
			email.setSubject("MARSALINER - Wrong Sub Group / account posted in GL :"+date);
 			sendMail(email, "");
 		    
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
			psl.setString(2, "Subgroupwrong Scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		    System.out.println("Subgroupwrong####COMPLETED####");

			} catch (Exception e) {
				System.out.println("Subgroupwrong####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				throw e;
			} finally{
				conn.close();
			}
		
}
 


}
