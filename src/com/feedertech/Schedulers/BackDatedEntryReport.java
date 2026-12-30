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

@Component("BackDatedEntryReport")
public class BackDatedEntryReport extends MailUtility{

	
	private static String scheduleId;
	@Value("${scheduler.BackDatedEntry.Report}")
	public void setScheduleId(String val) {
		BackDatedEntryReport.scheduleId = val;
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
			System.out.println("BackDatedEntryReport####START####");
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
			psl.setString(2, "Back Dated Report Scheduler start");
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
				boolean flagrs1=false,flagrs2=false,flagrs3=false,flagrs4=false,flagrs5=false,flagrs6=false,flagrs7=false,flagrs8=false,flagrs9=false,flagrs10=false,flagrs11=false,flagrs12=false,flagrs13=false,flagrs14=false;

				st.append("Back Dated Entry Report(MARSALINER)\n\n");

				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SINGLE INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
			String si="SINGLE INVOICE";
			System.out.println("sin=>"+si);
			String finalquery1 = " select s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from singleinvoice_hdr s  " + 
					"     inner join employee_master e on e.emp_id = s.created_by  " + 
					"     where s.invoice_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date " + 
					"     group by s.invoice_no,s.created_by,emp_name order by inv desc";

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
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(5)+
			"</font></TD></TR>");
			flagrs1=true;
						}
			if(!flagrs1){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String gi="GENERAL INVOICE";
				String finalquery2 = "select s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from generalinvoice_hdr s  " + 
						"	 inner join employee_master e on e.emp_id = s.created_by  " + 
						"	 where s.invoice_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date " + 
						"	 group by s.invoice_no,s.created_by,emp_name order by inv desc";
 System.out.println(finalquery2);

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
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(5)+
			"</font></TD></TR>");
			flagrs2=true;
						}
			if(!flagrs2){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String pi="PURCHASE INVOICE";
				String finalquery3 = " select s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from purchase_invoice_hdr s  " + 
						"		 inner join employee_master e on e.emp_id = s.created_by  " + 
						"		 where s.invoice_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date " + 
						"		 group by s.invoice_no,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst3 = conn.prepareStatement(finalquery3);
			ResultSet rs3 = pst3.executeQuery();

			while (rs3.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(5)+
			"</font></TD></TR>");
			flagrs3=true;
						}
			if(!flagrs3){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



 				//}
				String phc="PHC INVOICE";
				String finalquery4 = "select s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from phc_invoice_hdr s  " + 
						"		 inner join employee_master e on e.emp_id = s.created_by  " + 
						"		 where s.invoice_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date  " + 
						"		 group by s.invoice_no,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst4 = conn.prepareStatement(finalquery4);
			ResultSet rs4 = pst4.executeQuery();

			while (rs4.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(5)+
			"</font></TD></TR>");
			flagrs4=true;
						}
			if(!flagrs4){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String Provisonal="PROVISIONAL INVOICE";
				String finalquery5 = "select s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from voyage_provi_alloc s  " + 
						"		inner join employee_master e on e.emp_id = s.created_by  " + 
						"		where s.invoice_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date   " + 
						"		group by s.invoice_no,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst5 = conn.prepareStatement(finalquery5);
			ResultSet rs5 = pst5.executeQuery();

			while (rs5.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(5)+
			"</font></TD></TR>");
			flagrs5=true;
						}
			if(!flagrs5){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JV DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String JV="JV";
				String finalquery6 = " select s.journal_no as inv,to_char(coalesce(s.journal_date),'dd/MM/YYYY') as journal_date,to_char(coalesce(s.journal_created_dt),'dd/MM/YYYY') journal_created_dt,s.journal_created_by ,emp_name from journalvoucher_hdr s " + 
						"	inner join employee_master e on e.emp_id = s.journal_created_by " + 
						"	where s.journal_date::date <now()::date - 10 and s.journal_created_dt::date >=now()::date -10 and s.journal_created_dt::date <=now()::date " + 
						"	and journal_no in (select journal_no from journalvoucher_dtl group by journal_no having sum(journal_credit) > 0) " + 
						"	group by s.journal_no,s.journal_created_by,emp_name order by inv desc ";

			PreparedStatement pst6 = conn.prepareStatement(finalquery6);
			ResultSet rs6 = pst6.executeQuery();

			while (rs6.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(5)+
			"</font></TD></TR>");
			flagrs6=true;
						}
			if(!flagrs6){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//CREDIT NOTE
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREDITNOTE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String CN="CN";
				String finalquery7 = " select s.creditnote_no as inv,to_char(coalesce(s.creditnote_date),'dd/MM/YYYY') as creditnote_date,to_char(coalesce(s.created_date),'dd/MM/YYYY') created_date,s.created_by ,emp_name from creditnote_hdr s  " + 
						"		inner join employee_master e on e.emp_id = s.created_by  " + 
						"		where s.creditnote_date::date <now()::date - 10 and s.created_date::date >=now()::date -10 and s.created_date::date <=now()::date   " + 
						"		group by s.creditnote_no,s.created_by,emp_name order by inv desc  ";

			PreparedStatement pst7 = conn.prepareStatement(finalquery7);
			ResultSet rs7 = pst7.executeQuery();

			while (rs7.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(5)+
			"</font></TD></TR>");
			flagrs7=true;
						}
			if(!flagrs7){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");

//DEBIT NOTE
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DEBITNOTE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String DN="DN";
				String finalquery8 = " select s.debitnote_no as inv,to_char(coalesce(s.debitnote_date),'dd/MM/YYYY') as debitnote_date,to_char(coalesce(s.created_date),'dd/MM/YYYY') created_date,s.created_by ,emp_name from debitnote_hdr s  " + 
						"		inner join employee_master e on e.emp_id = s.created_by   " + 
						"		where s.debitnote_date::date <now()::date - 10 and s.created_date::date >=now()::date -10 and s.created_date::date <=now()::date " + 
						"		group by s.debitnote_no,s.created_by,emp_name order by inv desc ";
System.out.println(finalquery8);

			PreparedStatement pst8 = conn.prepareStatement(finalquery8);
			ResultSet rs8 = pst8.executeQuery();

			while (rs8.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(5)+
			"</font></TD></TR>");
			flagrs8=true;
						}
			if(!flagrs8){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");

//CBP
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CBP VOUCHER</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String CBP="CBP";
				String finalquery9 = " select s.voucher_no as inv,to_char(coalesce(s.voucher_dt),'dd/MM/YYYY') as voucher_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from cashbank_pay_hdr s  " + 
						"		inner join employee_master e on e.emp_id = s.created_by  " + 
						"		where s.voucher_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date  " + 
						"		group by s.voucher_no,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst9 = conn.prepareStatement(finalquery9);
			ResultSet rs9 = pst9.executeQuery();

			while (rs9.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(5)+
			"</font></TD></TR>");
			flagrs9=true;
						}
			if(!flagrs9){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//CBR
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CBR VOUCHER</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String CBR="CBR";
				String finalquery10 = "select s.voucher_no as inv,to_char(coalesce(s.voucher_dt),'dd/MM/YYYY') as voucher_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from cashbank_receipt_hdr s  " + 
						"	inner join employee_master e on e.emp_id = s.created_by  " + 
						"	where s.voucher_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date" + 
						"	group by s.voucher_no,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst10 = conn.prepareStatement(finalquery10);
			ResultSet rs10 = pst10.executeQuery();

			while (rs10.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(5)+
			"</font></TD></TR>");
			flagrs10=true;
						}
			if(!flagrs10){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");

//CONTRA
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CONTRA NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CONTRA DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String CONTRA="CONTRA";
				String finalquery11 = "select s.contra_no as inv,to_char(coalesce(s.contra_dt),'dd/MM/YYYY') as contra_dt,to_char(coalesce(s.contra_dt),'dd/MM/YYYY') contra_dt,s.created_by ,emp_name from contra_entry s   " + 
						"		 inner join employee_master e on e.emp_id = s.created_by   " + 
						"		 where s.contra_dt <now()::date - 10 and s.contra_dt::date >=now()::date -10 and s.contra_dt::date <=now()::date    " + 
						"		 group by s.contra_no,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst11 = conn.prepareStatement(finalquery11);
			ResultSet rs11 = pst11.executeQuery();

			while (rs11.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(5)+
			"</font></TD></TR>");
			flagrs11=true;
						}
			if(!flagrs11){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//SETOFF
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SETOFF NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SETOFF DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String SETOFF="SETOFF";
				String finalquery12 = "select s.setoff_no as inv,to_char(coalesce(s.setoff_dt),'dd/MM/YYYY') as setoff_dt,to_char(coalesce(s.setoff_dt),'dd/MM/YYYY') setoff_dt,s.created_by ,emp_name from setoff s   " + 
						"		inner join employee_master e on e.emp_id = s.created_by   " + 
						"		where s.setoff_dt::date <now()::date - 10 and s.setoff_dt::date >=now()::date -10 and s.setoff_dt::date <=now()::date   " + 
						"		group by s.setoff_no,s.created_by,emp_name order by inv desc  ";

			PreparedStatement pst12 = conn.prepareStatement(finalquery12);
			ResultSet rs12 = pst12.executeQuery();

			while (rs12.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(5)+
			"</font></TD></TR>");
			flagrs12=true;
						}
			if(!flagrs12){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");





//PCN
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE CN NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE CN DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String PCN="PCN";
				String finalquery13 = "select s.pur_creditnote_no as inv,to_char(coalesce(s.pur_creditnote_date),'dd/MM/YYYY') as pur_creditnote_date,to_char(coalesce(s.pur_created_date),'dd/MM/YYYY') pur_created_date,s.pur_created_by ,emp_name from purchase_creditnote_hdr s   " + 
						"		inner join employee_master e on e.emp_id = s.pur_created_by   " + 
						"		where s.pur_creditnote_date <now()::date - 10 and s.pur_created_date::date >=now()::date -10 and s.pur_created_date::date <=now()::date  " + 
						"		group by s.pur_creditnote_no,s.pur_created_by,emp_name order by inv desc ";

			PreparedStatement pst13 = conn.prepareStatement(finalquery13);
			ResultSet rs13 = pst13.executeQuery();

			while (rs13.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(5)+
			"</font></TD></TR>");
			flagrs13=true;
						}
			if(!flagrs13){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//PDA
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PDA INVOICE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PDA INVOICE DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE ID</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE NAME</b></font></td>"
						+ "</TR>");



				//}
				String PDA="PDA";
				String finalquery14 = "select s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name from voyage_provi_alloc_draft s   " + 
						"	inner join employee_master e on e.emp_id = s.created_by   " + 
						"	where s.invoice_dt::date <now()::date - 10 and s.created_dt::date >=now()::date -10 and s.created_dt::date <=now()::date   " + 
						"	group by s.invoice_no,s.invoice_dt,s.created_dt,s.created_by,emp_name order by inv desc ";

			PreparedStatement pst14 = conn.prepareStatement(finalquery14);
			ResultSet rs14 = pst14.executeQuery();

			while (rs14.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(5)+
			"</font></TD></TR>");
			flagrs14=true;
						}
			if(!flagrs14){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");



			st.append("\n\n\n\nThanks,\n\n");
			st.append("\n\n Team - Marsa Ocean");

 			rs3.close();
 			pst3.close();
 			
 			String from = "appsupport@marsaocean.com";
 			
 			String[] to = {"appsupport@marsaocean.com"};
 			//String[] to = {"arockiaraj@paragondynamics.in"};
  			
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			//String[] bccMail = {"arockiaraj@paragondynamics.in"};
			email.setBccEmailAddress(bccMail);
			email.setSubject("Back Dated Entry for the Past 10 Days (MARSALINER):"+date);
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
			psl.setString(2, "Back Dated Report Scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		    System.out.println("BackDatedEntryReport####COMPLETED####");

			} catch (Exception e) {
				System.out.println("BackDatedEntryReport####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				throw e;
			} finally{
				conn.close();
			}
		
}
 


}
