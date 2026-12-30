package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;



@Component("AccountingPeriodClosedEntriesGFS")
public class AccountingPeriodClosedEntriesGFS extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	

		public void runScheduleJob() throws Exception {
		Connection conn = null;
		
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("Accounting Period Closed with Backdated entries Posted (MARSALINER)####START####");
			conn = DriverManager.getConnection(db,user,password);
			

			
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			

			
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
				boolean flagrs1=false,flagrs2=false,flagrs3=false,flagrs4=false,flagrs5=false,flagrs6=false,flagrs7=false,flagrs8=false,flagrs9=false,flagrs10=false,flagrs11=false,flagrs12=false,flagrs13=false,flagrs14=false,flagrs15=false,flagrs16=false,flagrs17=false,flagrs18=false;

				st.append("Accounting Period Closed with Backdated entries Posted (MARSALINER)\n\n");

				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SINGLE INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



 				//}
			String si="SINGLE INVOICE";
			System.out.println("sin=>"+si);
			String finalquery1 = "WITH closing_acc AS ( "
					+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
					+ "), "
					+ "max_todt AS ( "
					+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
					+ "), "
					+ "t AS ( "
					+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
					+ " emp_name, get_company_master_sht_name(s.si_company_code), s.created_dt  "
					+ "    FROM singleinvoice_hdr s "
					+ "    LEFT JOIN max_todt mt ON mt.company_code = s.si_company_code "
					+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
					+ "    WHERE mt.closing_period_created_dt < s.created_dt::DATE and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
					+ ") "
					+ "SELECT * FROM t ORDER BY inv DESC;";

			PreparedStatement pst1 = conn.prepareStatement(finalquery1);
			ResultSet rs1 = pst1.executeQuery();

			while (rs1.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(2)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(3)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(4)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(5)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(6)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(7)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs1.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>GENERAL INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



 				//}
				String gi="GENERAL INVOICE";
				String finalquery2 = "   WITH closing_acc AS ( "
						+ "    SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.gi_company_code), s.created_dt  "
						+ "    FROM generalinvoice_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.gi_company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::DATE and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";
 System.out.println(finalquery2);

			PreparedStatement pst2 = conn.prepareStatement(finalquery2);
			ResultSet rs2 = pst2.executeQuery();

			while (rs2.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(1)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs2.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



 				//}
				String pi="PURCHASE INVOICE";
				String finalquery3 = " WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.company_code), s.created_dt  "
						+ "    FROM purchase_invoice_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::DATE and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PHC INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"

						+ "</TR>");



 				//}
				String phc="PHC INVOICE";
				String finalquery4 = " WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.phc_company_code), s.created_dt  "
						+ "    FROM phc_invoice_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.phc_company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::DATE and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC ";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs4.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PROVISIONAL INVOICE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String Provisonal="PROVISIONAL INVOICE";
				String finalquery5 = "  WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.company_code), s.created_dt  "
						+ "    FROM voyage_provi_alloc s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::DATE and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs5.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JV</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JV DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String JV="JV";
				String finalquery6 = "   WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.journal_no as inv,to_char(coalesce(s.journal_date),'dd/MM/YYYY') as journal_date,to_char(coalesce(s.journal_created_dt),'dd/MM/YYYY') journal_created_dt, "
						+ " s.journal_created_by ,emp_name, get_company_master_sht_name(jd.company), s.journal_created_dt  "
						+ "    FROM journalvoucher_hdr s "
						+ "    INNER JOIN (SELECT DISTINCT journal_no, company FROM journalvoucher_dtl) jd ON jd.journal_no = s.journal_no "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = jd.company "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.journal_created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.journal_created_dt::DATE and mt.todate < s.journal_created_dt::DATE AND s.journal_date::DATE < mt.todate "
						+ "    and s.journal_no in (select journal_no from journalvoucher_dtl group by journal_no having sum(journal_credit) > 0) "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs6.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CREDITNOTE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String CN="CN";
				String finalquery7 = "   WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.creditnote_no as inv,to_char(coalesce(s.creditnote_date),'dd/MM/YYYY') as creditnote_date,to_char(coalesce(s.created_date),'dd/MM/YYYY') created_date, "
						+ " s.created_by ,emp_name, get_company_master_sht_name(s.company_code), s.created_date  "
						+ "    FROM creditnote_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_date::DATE and mt.todate < s.created_date::DATE AND s.creditnote_date::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs7.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>DEBITNOTE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String DN="DN";
				String finalquery8 = "   WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.debitnote_no as inv,to_char(coalesce(s.debitnote_date),'dd/MM/YYYY') as debitnote_date,to_char(coalesce(s.created_date),'dd/MM/YYYY') created_date, "
						+ " s.created_by ,emp_name, get_company_master_sht_name(s.company_code), s.created_date  "
						+ "    FROM debitnote_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_date::DATE and mt.todate < s.created_date::DATE AND s.debitnote_date::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";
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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs8.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CBP VOUCHER</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String CBP="CBP";
				String finalquery9 = "     WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.voucher_no as inv,to_char(coalesce(s.voucher_dt),'dd/MM/YYYY') as voucher_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.company_code), s.created_dt  "
						+ "    FROM cashbank_pay_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::date and mt.todate < s.created_dt::DATE AND s.voucher_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs9.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CBR VOUCHER</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOUCHER DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String CBR="CBR";
				String finalquery10 = "    WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.voucher_no as inv,to_char(coalesce(s.voucher_dt),'dd/MM/YYYY') as voucher_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.company_code), s.created_dt  "
						+ "    FROM cashbank_receipt_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::date and mt.todate < s.created_dt::DATE AND s.voucher_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs10.getString(8)+
						"</font></TD></TR>");
			flagrs10=true;
						}
			if(!flagrs10){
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SETOFF NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SETOFF DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String SETOFF="SETOFF";
				String finalquery12 = "WITH closing_acc AS (   "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account   "
						+ "),   "
						+ "max_todt AS (   "
						+ "SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code   "
						+ ") ,   "
						+ "t AS (   "
						+ "SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.setoff_no as inv,to_char(coalesce(s.setoff_dt),'dd/MM/YYYY') as setoff_dt,to_char(coalesce(s.setoff_dt),'dd/MM/YYYY') setoff_dt,s.created_by ,   "
						+ "emp_name, get_company_master_sht_name(gl.company_code), gl.ledger_dt     "
						+ "FROM setoff s   "
						+ "INNER JOIN (SELECT DISTINCT particulars, company_code,ledger_dt,created_dt FROM general_ledger) gl ON gl.particulars = s.setoff_no   "
						+ "LEFT JOIN max_todt mt ON mt.company_code = gl.company_code   "
						+ "INNER JOIN employee_master em ON em.emp_id = s.created_by       "
						+ "WHERE mt.closing_period_created_dt < gl.created_dt::date and  s.setoff_dt::DATE  < mt.todate   "
						+ ")   "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs12.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE CN NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PURCHASE CN DT</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String PCN="PCN";
				String finalquery13 = "      WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.pur_creditnote_no as inv,to_char(coalesce(s.pur_creditnote_date),'dd/MM/YYYY') as pur_creditnote_date,to_char(coalesce(s.pur_created_date),'dd/MM/YYYY') pur_created_date, "
						+ " s.pur_created_by ,emp_name, get_company_master_sht_name(s.pur_company_code), s.pur_created_date  "
						+ "    FROM purchase_creditnote_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.pur_company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.pur_created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.pur_created_date::date and mt.todate < s.pur_created_date::DATE AND s.pur_creditnote_date::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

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
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs13.getString(8)+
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
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PDA INVOICE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PDA Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String PDA="PDA";
				String finalquery14 = "       WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name "
						+ "    , get_company_master_sht_name(s.company_code), s.created_dt  "
						+ "    FROM voyage_provi_alloc_draft s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::date and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

			PreparedStatement pst14 = conn.prepareStatement(finalquery14);
			ResultSet rs14 = pst14.executeQuery();

			while (rs14.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(1)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs14.getString(8)+
						"</font></TD></TR>");
			flagrs14=true;
						}
			if(!flagrs14){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//SAFEEN INVOICE 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN INVOICE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String SFI="GINSF";
				String finalquery15 = "       WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name "
						+ "    , get_company_master_sht_name(s.si_company_code), s.created_dt "
						+ "    FROM safeen_invoice_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.si_company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by    "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::date and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

			PreparedStatement pst15 = conn.prepareStatement(finalquery15);
			ResultSet rs15 = pst15.executeQuery();

			while (rs15.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(1)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs15.getString(8)+
						"</font></TD></TR>");
			flagrs15=true;
						}
			if(!flagrs15){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//SAFEEN SINGAPORE INVOICE 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN SG INVOICE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN SG Transaction Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String SINSF="SINSF";
				String finalquery16 = "       WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by ,emp_name "
						+ "    , get_company_master_sht_name(s.si_company_code), s.created_dt "
						+ "    FROM safeen_sin_invoice_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.si_company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by    "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt::date and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

			PreparedStatement pst16 = conn.prepareStatement(finalquery16);
			ResultSet rs16 = pst16.executeQuery();

			while (rs16.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(1)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs16.getString(8)+
						"</font></TD></TR>");
			flagrs16=true;
						}
			if(!flagrs16){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//SAFEEN SINGAPORE CN INVOICE 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN SG CN NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN SG CN Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String SINCN="SINCN";
				String finalquery17 = "       WITH closing_acc AS ( "
						+ "SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_date),'dd/MM/YYYY') created_dt,s.created_by ,emp_name "
						+ "    , get_company_master_sht_name(s.company_code), s.created_date "
						+ "    FROM safeen_sin_creditnote_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by    "
						+ "    WHERE mt.closing_period_created_dt < s.created_date::date and mt.todate < s.created_date::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

			PreparedStatement pst17 = conn.prepareStatement(finalquery17);
			ResultSet rs17 = pst17.executeQuery();

			while (rs17.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(1)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs17.getString(8)+
						"</font></TD></TR>");
			flagrs17=true;
						}
			if(!flagrs17){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");


//SAFEEN SINGAPORE GENERAL INVOICE 
st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>A/C Period Closed Created Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN SG GENERAL INVOICE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAFEEN SG GENERAL INVOICE Dt</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Transaction's Created Dt</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Id</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Employee Name</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Company</b></font></td>"
						+ "</TR>");



				//}
				String SINSG="SINSG";
				String finalquery18 = "   WITH closing_acc AS ( "
						+ "    SELECT todate, company_code, created_dt::DATE FROM closing_account "
						+ "), "
						+ "max_todt AS ( "
						+ "    SELECT MAX(todate) AS todate, company_code, MAX(created_dt) AS closing_period_created_dt  FROM closing_acc GROUP BY company_code "
						+ "), "
						+ "t AS ( "
						+ "    SELECT mt.todate AS period_closing_dt, mt.closing_period_created_dt, s.invoice_no as inv,to_char(coalesce(s.invoice_dt),'dd/MM/YYYY') as invoice_dt,to_char(coalesce(s.created_dt),'dd/MM/YYYY') created_dt,s.created_by , "
						+ " emp_name, get_company_master_sht_name(s.gi_company_code), s.created_dt  "
						+ "    FROM safeen_sin_generalinvoice_hdr s "
						+ "    LEFT JOIN max_todt mt ON mt.company_code = s.gi_company_code "
						+ "    INNER JOIN employee_master em ON em.emp_id = s.created_by     "
						+ "    WHERE mt.closing_period_created_dt < s.created_dt and mt.todate < s.created_dt::DATE AND s.invoice_dt::DATE < mt.todate "
						+ ") "
						+ "SELECT * FROM t ORDER BY inv DESC";

			PreparedStatement pst18 = conn.prepareStatement(finalquery18);
			ResultSet rs18 = pst18.executeQuery();

			while (rs18.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(1)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs18.getString(8)+
						"</font></TD></TR>");
			flagrs18=true;
						}
			if(!flagrs18){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
st.append("</table>\n\n\n\n\n\n\n\n");

			


st.append("</body></html>");
			st.append("\n\n\n\nThanks,\n\n");
			st.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
		            +"<br><br>Best Regards,<br>Team Support.");

 			rs3.close();
 			pst3.close();
 			
 			String from = "appsupport@marsaocean.com";
 			
 			String[] to = {"support@paragondynamics.in","arockiaraj@paragondynamics.in"};

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("Accounting Period Closed with Backdated entries Posted (MARSALINER) : "+date);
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


		    System.out.println("Accounting Period Closed with Backdated entries Posted (MARSALINER)####COMPLETED####");

			} catch (Exception e) {
				System.out.println("Accounting Period Closed with Backdated entries Posted (MARSALINER)####ERROR####");
				e.printStackTrace();

				throw e;
			} finally{
				conn.close();
			}
		
}
}
