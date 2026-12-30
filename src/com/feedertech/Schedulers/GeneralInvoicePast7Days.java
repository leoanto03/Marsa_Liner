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
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("GeneralInvoicePast7Days")
public class GeneralInvoicePast7Days {

	@Autowired
	SchedularSummary schedularSummary;
	
	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
	
	static String scheduleId;
	@Value("${scheduler.GeneralInvoicePast7Days.Sent}")
	public void setScheduleId(String val) {
		GeneralInvoicePast7Days.scheduleId = val;
	}
	
	public void generalinvoicepast7days() throws Exception {
		
		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;
		
		try {
			
			System.out.println("Method GeneralInvoice Calling .................."+ dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);
			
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
			psl.setString(2, "GeneralInvoicePast7Days scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			StringBuffer st = new StringBuffer();
			String date = null;
			PreparedStatement ps2 = pgConn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();
			
			boolean flagrs1=false;
			Email email = new Email();
			StringBuffer stb = new StringBuffer();
			
			stb.append("<html><body>");
			stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "General Invoices Generated 7 Days Past Sailing Date</b></FONT></td></tr></TABLE><br> ");
			
			stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"	
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>INVOICE DATE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PAYER</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE CODE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>AMOUNT</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED DATE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DATE</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
						+ "<TD style='color: black;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DIFFERENCE DATE</b></font></TD>"
						+ "</TR>");
			
			try {
				
				String queries = null;
				Statement st1 = null;
				ResultSet rs1 = null;
				
			    queries = "with gi as ( " + 
			    		"select gh.invoice_no,gh.invoice_dt,gh.customer,gh.mlo,gh.voyage_code ,  gh.bc_amount as amount,gh.created_dt::date, "
			    		+ "SUBSTRING ( gh.pol ,POSITION('-' in gh.pol)+1 , length(gh.pol) ) as pol,gb.bl_no  from generalinvoice_hdr gh "
			    		+ " left join general_invoice_bl gb on gb.invoice_no=gh.invoice_no  where gh.created_dt  ::date=(now() )::date " + 
			    		"),a1 as ( " + 
			    		"    select gh.invoice_no as invoice_no,gh.invoice_dt as invoice_dt,gh.customer||'-'||mm.mlo_name as customer,gh.mlo||'-'||pm.payer_name as payer,"
			    		+ "gh.voyage_code as voyage_code,  gh.  amount,gh.created_dt::date as created_dt,"
			    		+ "coalesce(coalesce(coalesce(coalesce(coalesce(coalesce(l.sailing_dt::date,ls.wlportsaildate),ls1.wolportsaildate),dp.wdportsaildate),dp1.wodportsaildate),pl.wvportsaildate),"
			    		+ "pl1.wovportsaildate)::date as sailingdate,gh.pol as pol from gi gh   " + 
			    		"    left join bill_of_lading_hdr bl on bl.bl_no=gh.bl_no  " + 
			    		"     left join loading_summary l on l.loading_id=bl.loading_no  " + 
			    		"      left join (select voyage_id ,min(sailing_dt)::date wlportsaildate,pol  from loading_summary group by voyage_id,pol ) ls on ls.voyage_id=gh.voyage_code and ls.pol=gh.pol  " + 
			    		"       left join (select voyage_id ,min(sailing_dt)::date wolportsaildate from loading_summary group by voyage_id) ls1 on ls1.voyage_id=gh.voyage_code  " + 
			    		"        left join (select voyage_no ,min(vessel_sailed)::date wdportsaildate,PORT_ID  from vessel_departure_hdr group by voyage_no,PORT_ID )  dp on dp.voyage_no=gh.voyage_code and dp.PORT_ID=gh.pol  " + 
			    		"         left join mlo_master mm on mm.mlo_code=gh.customer  left join payer_master pm on pm.acct_head_code=gh.mlo  " + 
			    		"         left join (select voyage_no ,min(vessel_sailed)::date wodportsaildate  from vessel_departure_hdr group by voyage_no ) dp1 on dp1.voyage_no=gh.voyage_code  " + 
			    		"          left join (SELECT distinct  a.VOYAGE_ID,FROM_PORT_ID,min((eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min)) ::timestamp)   wvportsaildate"
			    		+ "  FROM VOYAGE a join  VOYAGE_PORT b on a.VOYAGE_ID = b.VOYAGE_ID  group by a.VOYAGE_ID,FROM_PORT_ID) pl on pl.voyage_id=gh.voyage_code and pl.FROM_PORT_ID=gh.pol "
			    		+ " left join (SELECT distinct  a.VOYAGE_ID ,min((eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min)) ::timestamp) wovportsaildate FROM VOYAGE a"
			    		+ "  join  VOYAGE_PORT b on a.VOYAGE_ID = b.VOYAGE_ID  group by a.VOYAGE_ID ) pl1 on pl1.voyage_id=gh.voyage_code   " + 
			    		"    )  select invoice_no,invoice_dt,customer,payer,voyage_code,amount,created_dt,sailingdate,CASE WHEN null_or_empty(pol) THEN 'N/A' else pol end as pol,"
			    		+ "(a1.created_dt-a1.sailingdate::date) as difference_date from a1 where sailingdate is not null and (a1.created_dt-a1.sailingdate::date)>7";
			    
			    st1 = pgConn.createStatement();
				rs1=st1.executeQuery(queries);
				String tempstring="";
				
				while (rs1.next()) {
					tempstring=rs1.getString(1);
						stb.append(
							"<TR>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(1)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(2)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(3)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(4)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(5)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(6)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(7)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(8)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(9)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(10)
								+ "</font></td>"
								+ "</TR>");
						flagrs1=true;
	                }
				if(!flagrs1){
					stb.append("<tr><td align='left' height='22' colspan = '7'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
				}
				stb.append("</table>\n\n\n\n\n\n\n\n");
				st1.close();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			stb.append("</TABLE>");
			stb.append("<style>td {border: 1px solid black;} .aBn{border:0px !important;}</style>"
		            +"<br><br>Best Regards,<br>MARSALINER Support.");
            stb.append("</body></html>");
            String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			String[] to = {"appsupport@marsaocean.com"};
			String[] cc = { "support@paragondynamics.in"};
 			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
 			email.setSubject("General Invoices Generated 7 Days Past Sailing Date");
			email.setBodyHtml(stb.toString());
			MailUtility.sendMail(email, "");

			psl=pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "GeneralInvoicePast7Days scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			pgConn.close();
			
			System.out.println("GeneralInvoicePast7Days scheduler end");
			
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			
		}catch(Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
		} finally {
			try {
				if (pgConn != null && !pgConn.isClosed()) {
					if (pgPreStatement != null) {
						pgPreStatement.close();
					}
					pgConn.close();
					System.out.println("conn closed gnlinv7days sch!");
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		
		
	}

}
