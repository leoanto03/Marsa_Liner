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

@Component("Subaccountempty")
public class Subaccountempty extends MailUtility{

	
	private static String scheduleId;
	@Value("${scheduler.Subaccountempty}")
	public void setScheduleId(String val) {
		Subaccountempty.scheduleId = val;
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
			System.out.println("SUB Account empty Scheduler####START####");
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
			psl.setString(2, "SUB Account empty Scheduler start");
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

				st.append("SUB Account Empty Report(MARSALINER)\n\n");

				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREDIT NOTE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREDIT NOTE DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"

						+ "</TR>");



 				//}
			String si="CREDIT NOTE";
			System.out.println("sin=>"+si);
			String finalquery1 = ""
					+ "select gd.creditnote_no as inv,to_char(coalesce(gh.creditnote_date),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_date),'DD/MM/YYYY') as created_dt,gd.creditnote_account_head|| '-' ||ah.acct_head_name as accounthead, "
					+ "gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
					+ "gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company from CREDITNOTE_dtl gd "
					+ "inner join CREDITNOTE_hdr gh on gh.creditnote_no=gd.creditnote_no "
					+ "inner join employee_master e on e.emp_id = gh.created_by "
					+ "inner join account_head_master ah on ah.acct_head_code = gd.creditnote_account_head "
					+ "inner join company_master co on co.company_code = gh.company_code "
					+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
					+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
					+ "LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
					+ "left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
					+ "where null_or_empty(gd.sub_account_code)=true "
					+ "and gd.creditnote_account_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001') "
					+ "and gh.created_date >=to_date('01/01/2025','dd/MM/YYYY')  order by gh.created_date desc";
			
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
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(7)+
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
										+ "<TR style='background-color: lightblue;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DEBIT NOTE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DEBIT NOTE DATE </b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



 				//}
				String gi="DEBIT NOTE";
				String finalquery2 = ""
						+ "select gd.debitnote_no as inv,to_char(coalesce(gh.debitnote_date),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_date),'DD/MM/YYYY') as created_dt,gd.debitnote_account_head|| '-' ||ah.acct_head_name as accounthead, "
						+ "gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company "
						+ "from DEBITNOTE_dtl gd inner join DEBITNOTE_hdr gh on gh.debitnote_no=gd.debitnote_no "
						+ "inner join employee_master e on e.emp_id = gh.created_by "
						+ "inner join account_head_master ah on ah.acct_head_code = gd.debitnote_account_head "
						+ "inner join company_master co on co.company_code = gh.company_code "
						+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "where null_or_empty(gd.sub_account_code)=true "
						+ "and gd.debitnote_account_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_date >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_date desc";
				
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
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(7)+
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
										+ "<TR style='background-color: lightblue;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL VOUCHER</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL DATE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



 				//}
				String pi="JOURNAL VOUCHER";
				String finalquery3 =""
						+ "select gd.journal_no as inv,to_char(coalesce(gh.journal_date),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.journal_created_dt),'DD/MM/YYYY') as created_dt,gd.journal_account_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.journal_created_by|| '-' || e.emp_name as employee,gh.journal_company_code||'-'||co.short_name as company   from journalvoucher_dtl gd inner join journalvoucher_hdr gh on gh.journal_no=gd.journal_no "
						+ "											inner join employee_master e on e.emp_id = gh.journal_created_by "
						+ "											inner join account_head_master ah on ah.acct_head_code = gd.journal_account_head "
						+ "											inner join company_master co on co.company_code = gh.journal_company_code "
						+ "											left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "											left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "											LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "											left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "											where null_or_empty(gd.sub_account_code)=true and gd.journal_account_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10070001','10080001')  and gh.journal_created_dt >=to_date('01/01/2025','dd/MM/YYYY') "
						+ "and gd.journal_no not in (select distinct jvnumber from robrevenueamounts union select distinct jvnumber from robcosamounts union select distinct jvnumber from ufjvrevamount union "
						+ "select distinct jvnumber from ufjvcosamount union select distinct jvnumber from comjvrevamount union select distinct jvnumber from comjvcosamount) "
						+ "and gd.journal_narration like any(array['%unfinished voyage income of%','%ROB Revenue for Voyages_%','%ROB Revenue for Voyages_%','%Finished voyage- Income for%','%unfinished voyage expense of%','%Finished voyage- Expense for%']) order by gh.journal_created_dt desc";
			PreparedStatement pst3 = conn.prepareStatement(finalquery3);
			ResultSet rs3 = pst3.executeQuery();

			while (rs3.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(7)+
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
										+ "<TR style='background-color: lightblue;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CASH BANK PAYMENT</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DATE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



 				//}
				String phc="CASH BANK PAYMENT";
				String finalquery4 =""
						+ "select gd.voucher_no as inv,to_char(coalesce(gh.voucher_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.acct_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company "
						+ "					from CASHBANK_PAY_dtl gd inner join CASHBANK_PAY_hdr gh on gh.voucher_no=gd.voucher_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_head "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.acct_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10070001','10080001')  and gh.created_dt::date >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";
			PreparedStatement pst4 = conn.prepareStatement(finalquery4);
			ResultSet rs4 = pst4.executeQuery();

			while (rs4.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(7)+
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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PROVISIONAL INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String Provisonal="PROVISIONAL INVOICE";
				String finalquery5 = ""
						+ "select gd.ia_no as inv,to_char(coalesce(gh.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.acct_code|| '-' ||ah.acct_head_name as accounthead,gd.sub_acct_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company "
						+ "					from voyage_provi_alloc_dtl gd inner join voyage_provi_alloc gh on gh.invoice_no=gd.ia_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_code "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.sub_acct_code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.sub_acct_code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.sub_acct_code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.sub_acct_code "
						+ "					where null_or_empty(gd.sub_acct_code)=true and gd.acct_code in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";

			PreparedStatement pst5 = conn.prepareStatement(finalquery5);
			ResultSet rs5 = pst5.executeQuery();

			while (rs5.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(7)+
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
										+ "<TR style='background-color: lightblue;'>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CASH BANK RECEIPTS</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DATE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String JV="CASH BANK RECEIPTS";
				String finalquery6 =""
						+ "select gd.voucher_no as inv,to_char(coalesce(gh.voucher_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.acct_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company from CASHBANK_RECEIPT_dtl gd inner join CASHBANK_RECEIPT_hdr gh on gh.voucher_no=gd.voucher_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_head "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.acct_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10070001','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";
			PreparedStatement pst6 = conn.prepareStatement(finalquery6);
			ResultSet rs6 = pst6.executeQuery();

			while (rs6.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(7)+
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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE CREDIT NOTE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE CREDIT DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String CN="CN";
				String finalquery7 =""
						+ "select gd.pur_creditnote_no as inv,to_char(coalesce(gh.pur_creditnote_date),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.pur_created_date),'DD/MM/YYYY') as created_dt,gd.pur_creditnote_acct_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.pur_created_by|| '-' || e.emp_name as employee,gh.pur_company_code||'-'||co.short_name as company from purchase_creditnote_dtl gd inner join purchase_creditnote_hdr gh on gh.pur_creditnote_no=gd.pur_creditnote_no "
						+ "					inner join employee_master e on e.emp_id = gh.pur_created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.pur_creditnote_acct_head "
						+ "					inner join company_master co on co.company_code = gh.pur_company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.pur_creditnote_acct_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.pur_created_date >=to_date('01/01/2025','dd/MM/YYYY') order by gh.pur_created_date desc";

			PreparedStatement pst7 = conn.prepareStatement(finalquery7);
			ResultSet rs7 = pst7.executeQuery();

			while (rs7.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(7)+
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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENCY RECEIPTS</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String DN="DN";
				String finalquery8 = ""
						+ "select gd.voucher_no as inv,to_char(coalesce(gh.voucher_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.acct_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company from CASHBANK_RECEIPT_dtl gd inner join CASHBANK_RECEIPT_hdr gh on gh.voucher_no=gd.voucher_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_head "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.acct_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10070001','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";
System.out.println(finalquery8);

			PreparedStatement pst8 = conn.prepareStatement(finalquery8);
			ResultSet rs8 = pst8.executeQuery();

			while (rs8.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(7)+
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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>REMITTENCE RECEIVED</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String CBP="CBP";
				String finalquery9 = ""
						+ "select gd.voucher_no as inv,to_char(coalesce(gh.voucher_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.acct_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company from remittance_rpt_dtl gd inner join remittance_rpt_hdr gh on gh.voucher_no=gd.voucher_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_head "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.acct_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";
			PreparedStatement pst9 = conn.prepareStatement(finalquery9);
			ResultSet rs9 = pst9.executeQuery();

			while (rs9.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(7)+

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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>REMITTENCE PAID </b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String CBR="CBR";
				String finalquery10 = ""
						+ "select gd.voucher_no as inv,to_char(coalesce(gh.voucher_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.acct_head|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company from remittance_paid_dtl gd inner join remittance_paid_hdr gh on gh.voucher_no=gd.voucher_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_head "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.acct_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";

			PreparedStatement pst10 = conn.prepareStatement(finalquery10);
			ResultSet rs10 = pst10.executeQuery();

			while (rs10.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(7)+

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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String CONTRA="CONTRA";
				String finalquery11 = ""
						+ "select gd.purchase_inv_no as inv,to_char(coalesce(gh.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.act_name|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company from purchase_invoice_dtl gd inner join purchase_invoice_hdr gh on gh.invoice_no=gd.purchase_inv_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.act_name "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.act_name in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";

			PreparedStatement pst11 = conn.prepareStatement(finalquery11);
			ResultSet rs11 = pst11.executeQuery();

			while (rs11.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs11.getString(7)+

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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LPO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LPO DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String SETOFF="SETOFF";
				String finalquery12 = ""
						+ "select gd.lpo_no as inv,to_char(coalesce(gh.lpo_date),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_date),'DD/MM/YYYY') as created_dt,gd.acct_name|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.company_code||'-'||co.short_name as company  from lpo_dtl gd inner join lpo_hdr gh on gh.lpo_no=gd.lpo_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.acct_name "
						+ "					inner join company_master co on co.company_code = gh.company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.acct_name in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_date >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_date desc";

			PreparedStatement pst12 = conn.prepareStatement(finalquery12);
			ResultSet rs12 = pst12.executeQuery();

			while (rs12.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(7)+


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
									+ "<TR style='background-color: lightblue;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>GENERAL INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE DATE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>EMPLOYEE</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


						+ "</TR>");



				//}
				String PCN="PCN";
				String finalquery13 = ""
						+ "select gd.invoice_no as inv,to_char(coalesce(gh.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(gh.created_dt),'DD/MM/YYYY') as created_dt,gd.PARTICULARS|| '-' ||ah.acct_head_name as accounthead,gd.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,gh.created_by|| '-' || e.emp_name as employee,gh.gi_company_code||'-'||co.short_name as company from generalinvoice_dtl gd inner join generalinvoice_hdr gh on gh.invoice_no=gd.invoice_no "
						+ "					inner join employee_master e on e.emp_id = gh.created_by "
						+ "					inner join account_head_master ah on ah.acct_head_code = gd.PARTICULARS "
						+ "					inner join company_master co on co.company_code = gh.gi_company_code "
						+ "					left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gd.Sub_Account_Code "
						+ "					left join vessel_master vs on vs.vessel_code = gd.Sub_Account_Code "
						+ "					where null_or_empty(gd.sub_account_code)=true and gd.particulars in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10080001')  and gh.created_dt >=to_date('01/01/2025','dd/MM/YYYY') order by gh.created_dt desc";
			PreparedStatement pst13 = conn.prepareStatement(finalquery13);
			ResultSet rs13 = pst13.executeQuery();

			while (rs13.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(7)+

			"</font></TD></TR>");
			flagrs13=true;
						}
			if(!flagrs13){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");





st.append(
		"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
			+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
			+ "</b></FONT></td></tr></TABLE><br> ");
st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: lightblue;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LEDGER NO</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LEDGER DATE</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>TRANSACTION NO</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT CODE-NAME</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE - NAME</b></font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></td>"


			+ "</TR>");



	//}
	String PDA1="GENERAL_LEDGER";
	String finalquery15 = ""
			+ "select general_ledger.ledger_no as inv,to_char(coalesce(general_ledger.ledger_dt),'DD/MM/YYYY') as created_dt,general_ledger.particulars,general_ledger.account_head|| '-' ||ah.acct_head_name as accounthead,general_ledger.sub_account_code||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName,general_ledger.company_code||'-'||co.short_name as company "
			+ "								from general_ledger "
			+ "								inner join account_head_master ah on ah.acct_head_code = general_ledger.account_head "
			+ "								inner join company_master co on co.company_code = general_ledger.company_code "
			+ "								left join mlo_master mlo on mlo.ACCT_HEAD_CODE = general_ledger.Sub_Account_Code "
			+ "								left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = general_ledger.Sub_Account_Code "
			+ "								LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = general_ledger.Sub_Account_Code "
			+ "								left join vessel_master vs on vs.vessel_code = general_ledger.Sub_Account_Code "
			+ "								where null_or_empty(general_ledger.sub_account_code)=true and general_ledger.account_head in ('10050001','10050002','10050006','10050007','10070004','10090004','20010001','20020006','20020002','10040004','10070001','10080001')  and general_ledger.ledger_dt >=to_date('01/01/2025','dd/MM/YYYY') "
			+ "and general_ledger.particulars not in (select distinct jvnumber from robrevenueamounts union select distinct jvnumber from robcosamounts union select distinct jvnumber from ufjvrevamount union "
			+ "select distinct jvnumber from ufjvcosamount union select distinct jvnumber from comjvrevamount union select distinct jvnumber from comjvcosamount) "
			+ "and general_ledger.particulars like any(array['unfinished voyage income of%','ROB Revenue for Voyages_%','ROB Revenue for Voyages_%','Finished voyage- Income for%','unfinished voyage expense of%','Finished voyage- Expense for%']) "
			+ "order by general_ledger.ledger_dt desc;";
	
PreparedStatement pst15 = conn.prepareStatement(finalquery15);
ResultSet rs15 = pst15.executeQuery();

while (rs15.next()) {
st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(1)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(2)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(3)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(4)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(5)+
"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(6)+


"</font></TD></TR>");
flagrs15=true;
			}
if(!flagrs15){
	st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
}
st.append("</table>\n\n\n\n\n\n\n\n");

			st.append("</body></html>");



			st.append("\n\n\n\nThanks,\n\n");
			st.append("\n\n Team - Marsa Ocean");

 			rs3.close();
 			pst3.close();
 			
 			String from = "appsupport@marsaocean.com";
 			String[] to = {"support@paragondynamics.in","sgopes@gmail.com"};
 			 
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			String[] bccMail = {"support@paragondynamics.in" };
 		   email.setBccEmailAddress(bccMail);
			email.setSubject("Subaccount is empty for the mandatory field in Transaction (MARSALINER):"+date);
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
			psl.setString(2, "SUB Account empty Scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		    System.out.println("SUB Account empty####COMPLETED####");

			} catch (Exception e) {
				System.out.println("SUB Account empty####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				throw e;
			} finally{
				conn.close();
			}
		
}
 


}
