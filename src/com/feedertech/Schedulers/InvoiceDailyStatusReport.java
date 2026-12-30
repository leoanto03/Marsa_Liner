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

@Component("InvoiceDailyStatusReport")
public class InvoiceDailyStatusReport extends MailUtility{

	
	private static String scheduleId;
	@Value("${scheduler.InvoiceDailyStatus.Report}")
	public void setScheduleId(String val) {
		InvoiceDailyStatusReport.scheduleId = val;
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
			System.out.println("InvoiceDailyStatusReport####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
			conn = DriverManager.getConnection(db,user,password);
			
			// -- Run Scheduler Only when it is on
			
			PreparedStatement checkIsSchedulerOn = conn.prepareStatement(SchedulerQueryUtil.IS_SCHEDULER_ON);
			checkIsSchedulerOn.setString(1,scheduleId);
			ResultSet rs = checkIsSchedulerOn.executeQuery();
			boolean isSchedulerOn = false;
			if(rs.next()) {
				isSchedulerOn = rs.getBoolean(1);
			}
			if(!isSchedulerOn) {
				return;
			}
			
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
			psl.setString(2, "InvoiceDailyStatus scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			    StringBuffer st = new StringBuffer();
				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date-1,'dd-mm-yyyy') ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();

				java.util.Date today = new java.util.Date();
				Email email = new Email();
				boolean flag=false;

				st.append("Daily Status Report for Invoice(MARSALINER)\n\n");

				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SINGLE INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
			String si="SINGLE INVOICE";
			System.out.println("sin=>"+si);
            String finalquery1 = " select '"+si+"' as inv,count(s.invoice_no) as count,s.created_by ,emp_name  from singleinvoice_hdr s inner join employee_master e on e.emp_id = s.created_by   where  invoice_dt::date = now()::date-1 and s.si_company_code  in ('C0001','C0002') group by s.created_by,emp_name ";

			PreparedStatement pst1 = conn.prepareStatement(finalquery1);
			ResultSet rs1 = pst1.executeQuery();

			//"select  DISTINCT PURCHASE_ORDER_NO,VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,SUPPLIED_DT, VENDOR_CREDIT_PERIOD,REMAINING_DAYS from  BUNKER_PAYMENT_FOR_MAIL_latest where REMAINING_DAYS='3'";
			//PreparedStatement pst4 = conn.prepareStatement(finalquery);
			//ResultSet rs4 = pst4.executeQuery();
			//int rowCount = rs3.getRow();

			//boolean flag=false;

			while (rs1.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}

			st.append("</table>\n\n\n\n\n\n\n\n");


//GENEERAL INVOICE

st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>GENERAL INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String gi="GENERAL INVOICE";
 String finalquery2 = " select '"+gi+"' as inv,count(g.invoice_no) as count,g.created_by ,emp_name "
 +" from generalinvoice_hdr g inner join employee_master e on e.emp_id = g.created_by   where  invoice_dt::date = now()::date-1 and g.gi_company_code  in ('C0001','C0002')  "
 +" group by g.created_by,emp_name ";

			PreparedStatement pst2 = conn.prepareStatement(finalquery2);
			ResultSet rs2 = pst2.executeQuery();

			//"select  DISTINCT PURCHASE_ORDER_NO,VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,SUPPLIED_DT, VENDOR_CREDIT_PERIOD,REMAINING_DAYS from  BUNKER_PAYMENT_FOR_MAIL_latest where REMAINING_DAYS='3'";
			//PreparedStatement pst4 = conn.prepareStatement(finalquery);
			//ResultSet rs4 = pst4.executeQuery();
			//int rowCount = rs3.getRow();

			
			while (rs2.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}

			st.append("</table>\n\n\n\n\n\n\n\n");

//PURCHASE INVOICE

st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String pi="PURCHASE INVOICE";
 String finalquery3 = " select '"+pi+"' as inv,count(p.invoice_no) as count,p.created_by ,emp_name "
 +" from purchase_invoice_hdr p inner join employee_master e on e.emp_id = p.created_by   where  invoice_dt::date = now()::date-1  and p.company_code in ('C0001','C0002') "
 +" group by p.created_by,emp_name ";

			PreparedStatement pst3 = conn.prepareStatement(finalquery3);
			ResultSet rs3 = pst3.executeQuery();

			while (rs3.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}

			st.append("</table>\n\n\n\n\n\n\n\n");


//PHC INVOICE

st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PHC INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String phc="PHC INVOICE";
 String finalquery4 = " select '"+phc+"' as inv,count(ph.invoice_no) as count,ph.created_by ,emp_name "
+" from phc_invoice_hdr ph inner join employee_master e on e.emp_id = ph.created_by   where  invoice_dt::date = now()::date-1 and ph.phc_company_code in ('C0001','C0002') "
+" group by ph.created_by,emp_name ";

			PreparedStatement pst4 = conn.prepareStatement(finalquery4);
			ResultSet rs4 = pst4.executeQuery();

			while (rs4.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}
st.append("</table>\n\n\n\n\n\n\n\n");

//Provisional
 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PROVISIONAL INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String Provisonal="PROVISIONAL INVOICE";
String finalquery5 = " select '"+Provisonal+"' as inv,count(pi.invoice_no) as count,pi.created_by ,emp_name   from voyage_provi_alloc pi inner join employee_master e on e.emp_id = pi.created_by  " + 
		" where  invoice_dt::date = now()::date-1 and pi.company_code in ('C0001','C0002')  group by pi.created_by,emp_name  ";

			PreparedStatement pst5 = conn.prepareStatement(finalquery5);
			ResultSet rs5 = pst5.executeQuery();

			while (rs5.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}
st.append("</table>\n\n\n\n\n\n\n\n");

//JV 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JV</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String JV="JV";
String finalquery6 = " select '"+JV+"' as inv,count(pi.journal_no) as count,pi.journal_created_by ,emp_name   from journalvoucher_hdr pi inner join employee_master e on e.emp_id = pi.journal_created_by  " + 
		" where  journal_created_dt::date = now()::date-1 and pi.journal_company_code in ('C0001','C0002') and journal_created_by <> 'M001'  group by pi.journal_created_by,emp_name  ";

			PreparedStatement pst6 = conn.prepareStatement(finalquery6);
			ResultSet rs6 = pst6.executeQuery();

			while (rs6.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}
st.append("</table>\n\n\n\n\n\n\n\n");
			st.append("</body></html>");



			st.append("\n\n\n\nThanks,\n\n");
			st.append("\n\n Team - Marsa Ocean");

 			rs3.close();
 			pst3.close();
 			
 			String from = "appsupport@marsaocean.com";
 			
 			String[] to = {"appsupport@marsaocean.com"};
  			
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			email.setSubject("Daily Status Report for Invoice (MARSALINER):"+date);
		    if(flag){
			sendMail(email, "");
		    }
		    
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
			psl.setString(2, "InvoiceDailyStatus scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		    System.out.println("InvoiceDailyStatusReport####COMPLETED####");

			} catch (Exception e) {
				System.out.println("InvoiceDailyStatusReport####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				throw e;
			} finally{
				conn.close();
			}
		
}
 


	public void draftApproved() throws Exception {
		Connection conn = null;
		
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("Draft Approved Report####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
			conn = DriverManager.getConnection(db,user,password);
			
			// -- Run Scheduler Only when it is on
			
//			PreparedStatement checkIsSchedulerOn = conn.prepareStatement(SchedulerQueryUtil.IS_SCHEDULER_ON);
//			checkIsSchedulerOn.setString(1,scheduleId);
//			ResultSet rs = checkIsSchedulerOn.executeQuery();
//			boolean isSchedulerOn = false;
//			if(rs.next()) {
//				isSchedulerOn = rs.getBoolean(1);
//			}
//			if(!isSchedulerOn) {
//				return;
//			}
			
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
			psl.setString(2, "Draft Approved List scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			    StringBuffer st = new StringBuffer();
				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date-1,'dd-mm-yyyy') ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();

				java.util.Date today = new java.util.Date();
				Email email = new Email();
				boolean flag=false;

				st.append("Daily Status Report for Invoice(MARSALINER) - Draft Approval\n\n");

				st.append("<html><body>");

//PURCHASE INVOICE

st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String pi="PURCHASE INVOICE";
 String finalquery3 = " select '"+pi+"' as inv,count(p.invoice_no) as count,p.approved_by ,e.emp_name " +
"from purchase_invoice_hdr_temp p inner join employee_master c on c.emp_id = p.created_by "+
"inner join employee_master e on e.emp_id = p.approved_by  where approved_date::date = now()::date-1 and p.company_code in ('C0001','C0002') "+ 
"group by p.approved_by,e.emp_name ";

			PreparedStatement pst3 = conn.prepareStatement(finalquery3);
			ResultSet rs3 = pst3.executeQuery();

			while (rs3.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}

			
			st.append("</table>\n\n\n\n\n\n\n\n");
			
			
		///////Invoice Details........
			

			st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DRAFT NO</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></TD>"
									
						+ "</TR>");

 			
			String finalquery33 = "select p.original_pin,p.invoice_no as count,p.description "
					+ "from purchase_invoice_hdr_temp p inner join employee_master c on c.emp_id = p.created_by "
					+ "inner join employee_master e on e.emp_id = p.approved_by  where approved_date::date = now()::date-1 and p.company_code in ('C0001','C0002') "
					+ "order by p.original_pin";
			
					PreparedStatement pst33 = conn.prepareStatement(finalquery33);
					ResultSet rs33 = pst33.executeQuery();
			
					while (rs33.next()) {
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs33.getString(1)+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs33.getString(2)+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs33.getString(3)+
					"</font></TD></TR>");
					flag=true;
								}
			
					
					st.append("</table>\n\n\n\n\n\n\n\n");
					
					
//Provisional
 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PROVISIONAL INVOICE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String Provisonal="PROVISIONAL INVOICE";
String finalquery5 = "select '"+Provisonal+"' as inv,count(p.invoice_no) as count ,p.approved_by ,e.emp_name "+
"from (select * from voyage_provi_alloc where (description, partyinvoice_no)  in ( "+
"select distinct description, partyinvoice_no  from voyage_provi_alloc_draft where is_approved = 'A')) p inner join employee_master c on c.emp_id = p.created_by "+ 
"inner join employee_master e on e.emp_id = p.approved_by  where approved_dt::date = now()::date-1 and p.company_code in ('C0001','C0002') "+
"group by p.approved_by ,e.emp_name ";

			PreparedStatement pst5 = conn.prepareStatement(finalquery5);
			ResultSet rs5 = pst5.executeQuery();

			while (rs5.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}
st.append("</table>\n\n\n\n\n\n\n\n");

		
			///////Invoice Details........


		st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "</b></FONT></td></tr></TABLE><br> ");
		st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: yellow;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DRAFT NO</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></TD>"
								
					+ "</TR>");

		
		String finalquery55 = "select p.invoice_no ,p.inv_no ,p.description "
				+ "from ( select a.*, d.inv_no from voyage_provi_alloc a inner join ( "
				+ "select distinct invoice_no inv_no, description, partyinvoice_no  from voyage_provi_alloc_draft where is_approved = 'A') d on a.description = d.description and a.partyinvoice_no = d.partyinvoice_no) p inner join employee_master c on c.emp_id = p.created_by "
				+ "inner join employee_master e on e.emp_id = p.approved_by  where approved_dt::date = now()::date-1 and p.company_code in ('C0001','C0002') "
				+ "order by p.invoice_no";
		
				PreparedStatement pst55 = conn.prepareStatement(finalquery55);
				ResultSet rs55 = pst55.executeQuery();
		
				while (rs55.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs55.getString(1)+
				"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs55.getString(2)+
				"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs55.getString(3)+
				"</font></TD></TR>");
				flag=true;
							}
		
				
				st.append("</table>\n\n\n\n\n\n\n\n");



//JV 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JV</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COUNT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String JV="JV";
String finalquery6 = "select '"+JV+"' as inv,count(p.journal_no) as count,p.journal_created_by ,c.emp_name "+ 
"from (select * from journalvoucher_hdr where (journal_narration , journal_created_dt::date) in ( "+
"select distinct journal_narration , tt::date from bk.journalvoucher_hdr_temp where ta = 'D') order by journal_narration) p inner join employee_master c on  c.emp_id = p.journal_created_by "+ 
"left join employee_master e on e.emp_id = p.journal_approved_by  where journal_created_dt::date = now()::date-1  and p.journal_company_code in ('C0001','C0002') group by p.journal_created_by,c.emp_name ";
		
			PreparedStatement pst6 = conn.prepareStatement(finalquery6);
			ResultSet rs6 = pst6.executeQuery();

			while (rs6.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(4)+
			"</font></TD></TR>");
			flag=true;
						}
st.append("</table>\n\n\n\n\n\n\n\n");



				///////Invoice Details........
								
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
				st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DRAFT NO</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NARRATION</b></font></TD>"
									
						+ "</TR>");
				
				
				String finalquery66 = "select p.journal_no,p.jv_no, p.journal_narration "
						+ "from (select a.*,jv_no from journalvoucher_hdr a inner join "
						+ "(select distinct journal_no jv_no,journal_narration jv_nar, tt::date jv_dt from bk.journalvoucher_hdr_temp where ta = 'D') d on a.journal_narration = d.jv_nar and a.journal_created_dt::date = jv_dt::date) p inner join employee_master c on  c.emp_id = p.journal_created_by "
						+ "left join employee_master e on e.emp_id = p.journal_approved_by  where journal_created_dt::date = now()::date-1 and p.journal_company_code in ('C0001','C0002') "
						+ "order by p.journal_no";
				
					PreparedStatement pst66 = conn.prepareStatement(finalquery66);
					ResultSet rs66 = pst66.executeQuery();
				
					while (rs66.next()) {
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs66.getString(1)+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs66.getString(2)+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs66.getString(3)+
					"</font></TD></TR>");
					flag=true;
								}
				
					
					st.append("</table>\n\n\n\n\n\n\n\n");
					
			st.append("</body></html>");



			st.append("\n\n\n\nThanks,\n\n");
			st.append("\n\n Team - Marsa Ocean");

 			rs3.close();
 			pst3.close();
 			
 			String from = "appsupport@marsaocean.com";
 			
 			String[] to = {"appsupport@marsaocean.com"};
  			
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			email.setSubject("Daily Status Report for Invoice (MARSALINER) - Draft Approval : "+date);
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
			psl.setString(2, "InvoiceDailyStatus scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		    System.out.println("Draft Approval Report####COMPLETED####");

			} catch (Exception e) {
				System.out.println("Draft Approval Report####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				throw e;
			} finally{
				conn.close();
			}
		
}


}
