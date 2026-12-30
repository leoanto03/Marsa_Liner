package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("InvoiceMailSent")
public class InvoiceMailSent extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.InvoiceMail.Sent}")
	public void setScheduleId(String val) {
		InvoiceMailSent.scheduleId = val;
	}
	
	

	public void runScheduleJob() throws Exception {
		Connection conn = null;
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("InvoiceMailSent ####START####");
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
				psl.setString(2, "InvoiceMailSent scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
			    StringBuffer st = new StringBuffer();
				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();


				Email email = new Email();

				st.append("MARSALINER Invoice Mails Sent Alert \n\n");

				st.append("<html><body>");
				
				
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<tr style='background-color: #800080;'><td align='center' height='22' colspan = '5'><FONT style='color:white;' face=Verdana size=2><b> Invoice Mail Status Summary </b></FONT></td></tr>"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>TOT. INVOICE</b></font></TD>"
									+ "<TD style='background-color: #00FF00;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SENT SUCCESS</b></font></TD>"
									+ "<TD style='background-color: #ef1313;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FAILED</b></font></td>"
									+ "<TD style='background-color: orange;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>NOT YET SENT</b></font></TD>"

						+ "</TR>");



 				//}



// String finalquery = 	"with a as (select * from (select distinct s.voyage, s.invoice_no, 'Mail Sent Success' as result " +
//	" from singleinvoice_bl_dtl s 	left outer join mail_sent_invoice m on m.invoice_no = s.invoice_no   where " +
//	" to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.sent_dt is not null " +
//	"	union " +
//	" select distinct s.voyage, s.invoice_no, 'Mail Sent Failed' as result " +
//	" from singleinvoice_bl_dtl s " +
//	" left outer join " +
//	" mail_sent_invoice m on m.invoice_no = s.invoice_no  where " +
//	" to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date " +
//	" and m.send_dt is not null and (m.sent_dt is null or m.error_log is null) and s.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null) " +
//	" union " +
//	" select distinct s.voyage, s.invoice_no, 'Not Yet send' as result  from singleinvoice_bl_dtl s " +
//	" left outer join 	mail_sent_invoice m on m.invoice_no = s.invoice_no  where " +
//	" to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date " +
//	" and m.send_dt is null and m.sent_dt is null and s.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)) t order by t.voyage,t.result ) ,ab " +
//	" as (select voyage,count(*) as tot_inv from a group by voyage ),b " +
//	" as (select voyage,count(*) as mail_sent_success from a where result='Mail Sent Success' group by voyage ),C " +
//	" as (select voyage,count(*) as mail_sent_failed from a where result='Mail Sent Failed' group by voyage ),d " +
//	" as (select voyage,count(*) as mail_not_yet_sent from a where result='Not Yet send' group by voyage ) " +
//	" select ab.voyage,COALESCE(tot_inv,0),COALESCE(mail_sent_success,0),COALESCE(mail_sent_failed,0),COALESCE(mail_not_yet_sent,0)t " +
//	" from ab left outer join b on ab.voyage=b.voyage " +
//	" left outer join c on ab.voyage=C.voyage " +
//	" left outer join d on ab.voyage=D.voyage ";
 			
 			
 	String finalquery = " with a as (select * from (select distinct s.voyage, s.invoice_no, 'Mail Sent Success' as result "
 			+ "	 from singleinvoice_bl_dtl s 	left outer join mail_sent_invoice m on m.invoice_no = s.invoice_no   where "
 			+ "	 to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.sent_dt is not null "
 			+ "	 union "
 			+ "	 select distinct s.voyage, s.invoice_no, 'Mail Sent Failed' as result "
 			+ "	 from singleinvoice_bl_dtl s left outer join  mail_sent_invoice m on m.invoice_no = s.invoice_no  where "
 			+ "	 to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
 			+ "	 and m.send_dt is not null and (m.sent_dt is null or m.error_log is null) and s.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null) "
 			+ "	 union "
 			+ "	 select distinct s.voyage, s.invoice_no, 'Not Yet send' as result  from singleinvoice_bl_dtl s "
 			+ "	 left outer join 	mail_sent_invoice m on m.invoice_no = s.invoice_no  where "
 			+ "	 to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.send_dt is null and m.sent_dt is null and s.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)"
 			+ "	 union"
 			+ "	 select distinct gd.voyage voyage, gh.invoice_no, 'Mail Sent Success' as result "
 			+ "	 from generalinvoice_hdr gh left outer join mail_sent_invoice m on m.invoice_no = gh.invoice_no   "
 			+ "	 left join generalinvoice_dtl gd on gd.invoice_no=gh.invoice_no where to_date(to_char(gh.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.sent_dt is not null "
 			+ "	 union "
 			+ "	 select distinct gd.voyage voyage, gh.invoice_no, 'Mail Sent Failed' as result "
 			+ "	 from generalinvoice_hdr gh left outer join mail_sent_invoice m on m.invoice_no = gh.invoice_no  "
 			+ "	 left join generalinvoice_dtl gd on gd.invoice_no=gh.invoice_no where to_date(to_char(gh.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
 			+ "	 and m.send_dt is not null and (m.sent_dt is null or m.error_log is null)  and gh.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null) "
 			+ "	 union "
 			+ "	 select distinct gd.voyage voyage, gh.invoice_no, 'Not Yet send' as result  from generalinvoice_hdr gh"
 			+ "	 left outer join mail_sent_invoice m on m.invoice_no = gh.invoice_no "
 			+ "	 left join generalinvoice_dtl gd on gd.invoice_no=gh.invoice_no where to_date(to_char(gh.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
 			+ "	 and m.send_dt is null and m.sent_dt is null  and gh.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)"
 			+ "	 union"
 			+ "	 select distinct pibd.voyage, pibd.invoice_no, 'Mail Sent Success' as result "
 			+ "	 from phc_invoice_bl_dtl pibd 	left outer join mail_sent_invoice m on m.invoice_no = pibd.invoice_no   where "
 			+ "	 to_date(to_char(pibd.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.sent_dt is not null"
 			+ "	 union "
 			+ "	 select distinct pibd.voyage, pibd.invoice_no, 'Mail Sent Failed' as result "
 			+ "	 from phc_invoice_bl_dtl pibd left outer join  mail_sent_invoice m on m.invoice_no = pibd.invoice_no  where "
 			+ "	 to_date(to_char(pibd.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
 			+ "	 and m.send_dt is not null and (m.sent_dt is null or m.error_log is null)  and pibd.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null) "
 			+ "	 union "
 			+ "	 select distinct pibd.voyage, pibd.invoice_no, 'Not Yet send' as result  "
 			+ "	 from phc_invoice_bl_dtl pibd left outer join 	mail_sent_invoice m on m.invoice_no = pibd.invoice_no  where "
 			+ "	 to_date(to_char(pibd.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
 			+ "	 and m.send_dt is null and m.sent_dt is null and pibd.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)"
 			+ "	 ) t order by t.voyage,t.result ) ,ab "
 			+ "	 as (select voyage,count(*) as tot_inv from a group by voyage ),b "
 			+ "	 as (select voyage,count(*) as mail_sent_success from a where result='Mail Sent Success' group by voyage ),C "
 			+ "	 as (select voyage,count(*) as mail_sent_failed from a where result='Mail Sent Failed' group by voyage ),d "
 			+ "	 as (select voyage,count(*) as mail_not_yet_sent from a where result='Not Yet send' group by voyage ) "
 			+ "	 select ab.voyage,COALESCE(tot_inv,0),COALESCE(mail_sent_success,0),COALESCE(mail_sent_failed,0),COALESCE(mail_not_yet_sent,0)t "
 			+ "	 from ab left outer join b on ab.voyage=b.voyage "
 			+ "	 left outer join c on ab.voyage=C.voyage "
 			+ "	 left outer join d on ab.voyage=D.voyage " ;
 
 String queryFailed = "select * from ("
	 		+ " select distinct s.voyage, s.invoice_no, m.from_email_id, m.to_email_id, get_inv_payer(s.invoice_no) as payer, 'Mail Sent Failed' as result from singleinvoice_bl_dtl s "
	 		+ " left outer join	mail_sent_invoice m on m.invoice_no = s.invoice_no  where "
	 		+ " to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  and m.send_dt is not null and (m.sent_dt is null or m.error_log is null) "
	 		+ " and s.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null)"
	 		+ " union"
	 		+ "	select distinct pibd.voyage, pibd.invoice_no, m.from_email_id, m.to_email_id, pm.payer_short_name || ' / ' || pm.payer_name as payer, 'Mail Sent Failed' as result "
	 		+ "	from phc_invoice_bl_dtl pibd left outer join mail_sent_invoice m on m.invoice_no = pibd.invoice_no  "
	 		+ "	left join payer_master pm on pm.acct_head_code =pibd.pyr_code where "
	 		+ "	to_date(to_char(pibd.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  "
	 		+ "	and m.send_dt is not null and (m.sent_dt is null or m.error_log is null) "
	 		+ "	and pibd.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null)"
	 		+ "	union "
	 		+ "	select distinct gd.voyage, gh.invoice_no, m.from_email_id, m.to_email_id, pm.payer_short_name || ' / ' || pm.payer_name as payer, 'Mail Sent Failed' as result "
	 		+ "	from generalinvoice_hdr gh left join generalinvoice_dtl gd on gd.invoice_no=gh.invoice_no "
	 		+ "	left join payer_master pm on pm.acct_head_code =gh.mlo"
	 		+ "	left outer join mail_sent_invoice m on m.invoice_no = gh.invoice_no  where "
	 		+ "	to_date(to_char(gh.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date  "
	 		+ " and m.send_dt is not null and (m.sent_dt is null or m.error_log is null) "
	 		+ "	and gh.invoice_no not in (select invoice_no from mail_sent_invoice where error_log like  '%SENT SUCCESS%' and sent_dt is not null)) t order by t.voyage,t.result ";


String queryYet = "select * from ("
	 		+ " select distinct s.voyage, s.invoice_no, m.from_email_id, m.to_email_id, get_inv_payer(s.invoice_no) as payer, 'Not Yet send' as result   from singleinvoice_bl_dtl s "
	 		+ " left outer join mail_sent_invoice m on m.invoice_no = s.invoice_no  where "
	 		+ " to_date(to_char(s.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
	 		+ " and m.send_dt is null and m.sent_dt is null "
	 		+ " and s.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)"
	 		+ " union"
	 		+ "	select distinct pibd.voyage, pibd.invoice_no, m.from_email_id, m.to_email_id, pm.payer_short_name || ' / ' || pm.payer_name as payer, 'Not Yet send' as result  "
	 		+ "	from phc_invoice_bl_dtl pibd "
	 		+ "	left outer join mail_sent_invoice m on m.invoice_no = pibd.invoice_no  "
	 		+ "	left join payer_master pm on pm.acct_head_code =pibd.pyr_code where "
	 		+ "	to_date(to_char(pibd.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
	 		+ "	and m.send_dt is null and m.sent_dt is null "
	 		+ "	and pibd.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)"
	 		+ "	union"
	 		+ "	select distinct gd.voyage, gh.invoice_no, m.from_email_id, m.to_email_id, pm.payer_short_name || ' / ' || pm.payer_name as payer, 'Not Yet send' as result  "
	 		+ "	from generalinvoice_hdr gh left join generalinvoice_dtl gd on gd.invoice_no=gh.invoice_no "
	 		+ "	left outer join mail_sent_invoice m on m.invoice_no = gh.invoice_no  "
	 		+ "	left join payer_master pm on pm.acct_head_code =gh.mlo where "
	 		+ "	to_date(to_char(gh.invoice_dt,'dd/mm/yyyy'),'dd/mm/yyyy') = now()::date "
	 		+ "	and m.send_dt is null and m.sent_dt is null "
	 		+ "	and gh.invoice_no not in (select invoice_no from mail_sent_invoice where sent_dt is not null)) t order by t.voyage,t.result ";



			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			ResultSet rs3 = pst3.executeQuery();

			PreparedStatement pst4 = conn.prepareStatement(finalquery);
			ResultSet rs4 = pst4.executeQuery();
			//int rowCount = rs3.getRow();

			
			PreparedStatement pstF = conn.prepareStatement(queryFailed);
			ResultSet rsF = pstF.executeQuery();
			
			PreparedStatement pstY = conn.prepareStatement(queryYet);
			ResultSet rsY = pstY.executeQuery();
			
			
			boolean flag=false;
			boolean failedFlag=false;
			boolean yetFlag=false;
			
            int tot = 0,totSuccess = 0,totFailed = 0,totNotsent = 0;
            String totString =  "TOTAL";


			while (rs3.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(5)+
						"</font></TD></TR>");
						flag=true;

						tot = tot + Integer.parseInt(rs3.getString(2));
						totSuccess = totSuccess + Integer.parseInt(rs3.getString(3));
						totFailed = totFailed + Integer.parseInt(rs3.getString(4));
						totNotsent = totNotsent + Integer.parseInt(rs3.getString(5));
			}

			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2><b>"+totString+
						"</b></font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2><b>"+tot+
									"</b></font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2><b>"+totSuccess+
									"</b></font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2><b>"+totFailed+
									"</b></font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2><b>"+totNotsent+
						"</b></font></TD></TR>");

			st.append("</table><BR>");
			
			
			//if(rsF.getRow() > 0){
			
			
			st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<tr style='background-color: #efde2e;'><td align='center' height='22' colspan = '5'><FONT face=Verdana size=2><b> Mail Sent Failed Details </b></FONT></td></tr>"
								+ "<TR style='background-color: #ef1313;'>"
								+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
									+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO.</b></font></TD>"
								+ "<TD align='center'  width='15%' height='22' ><FONT face=Verdana size=2><b>FROM EMAIL ID</b></font></TD>"
								+ "<TD align='center'  width='20%' height='22' ><FONT face=Verdana size=2><b>TO EMAIL IDs</b></font></td>"
								+ "<TD align='center'  width='20%' height='22' ><FONT face=Verdana size=2><b>PAYER SHORT NAME / PAYER NAME</b></font></td>"

					+ "</TR>");
			
			
			while (rsF.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rsF.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rsF.getString(2)+
						"</font></TD><TD align='left'  width='15%' height='22'> <FONT face=Verdana size=2>"+rsF.getString(3)+
						"</font></TD><TD align='left'  width='20%' height='22'> <FONT face=Verdana size=2>"+rsF.getString(4)+
						"</font></TD><TD align='left'  width='20%' height='22'> <FONT face=Verdana size=2>"+rsF.getString(5)+
						"</font></TD></TR>");
			failedFlag=true;

				}
			
			if(!failedFlag){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
			
			st.append("</table><BR>");
			
			
			//}
			
			
			//if(yet){
				
						
			st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<tr style='background-color: #efde2e;'><td align='center' height='22' colspan = '5'><FONT face=Verdana size=2><b> Not Yet Sent Details </b></FONT></td></tr>"
								+ "<TR style='background-color: orange;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE NO.</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FROM EMAIL ID</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TO EMAIL IDs</b></font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PAYER SHORT NAME / PAYER NAME</b></font></td>"

					+ "</TR>");
			
			
			while (rsY.next()) {
			st.append("<TR><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"+rsY.getString(1)+
			"</font></TD><TD align='center'  width='5%' height='22'> <FONT face=Verdana size=2>"+rsY.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+"-"+
						"</font></TD><TD align='left'  width='20%' height='22'> <FONT face=Verdana size=2>"+"-"+
						"</font></TD><TD align='left'  width='20%' height='22'> <FONT face=Verdana size=2>"+rsY.getString(5)+
						"</font></TD></TR>");
			yetFlag=true;

				}
			
			if(!yetFlag){
				st.append("<tr><td align='left' height='22' colspan = '5'><FONT face=Verdana size=2><b> No records found! </b></FONT></td></tr>");	
			}
			
			st.append("</table><BR>");
				
			//}
			
			st.append("</body></html>");
			System.out.println("Row count is flag:"+flag);

			st.append("\n\n\n\nThanks,");
			st.append("\n\n Team - marsashipping");

 			rs3.close();
 			pst3.close();
 			
 			rsF.close();
 			pstF.close();

 			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}
			
 			String filename = createExceltomail(rs4, date, path);


 			String from = "appsupport@marsaocean.com"; 			
 			String[] to = {"appsupport@marsaocean.com"};
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("MARSALINER Invoice Mails Sent Alert :"+date);
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
		    if(flag){
			sendMail(email, path + filename);
			//sendMail(email, "");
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
					psl.setString(2, "InvoiceMailSent scheduler end");
					psl.setString(3, schedularSeqId);
					psl.setString(4, ip);
					psl.execute();
					
					String msg ="Success";
					schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
					
					psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
					psl.setString(1, scheduleId);
					psl.execute();
					conn.close();

					System.out.println("InvoiceMailSent ####COMPLETED####");
			} catch (Exception e) {
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
				System.out.println("InvoiceMailSent ####ERROR####");
				e.printStackTrace();
				throw e;
			}finally{
				conn.close();
			}
}


	public static String createExceltomail(ResultSet rs, String date, String path)
			throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("InvoiceMailsSent");
		sheet1.setZoom(4, 5);
		HSSFRow header = sheet1.createRow((short) 0);
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		HSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("MARSALINER Invoice Mails Sent");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 4));

		// HSSFFooter footer = sheet1.getFooter();
		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
		// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
		HSSFPrintSetup ps = sheet1.getPrintSetup();

		// sheet1.setAutobreaks(true);

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);
		getheadings(sheet1, wb);
		HSSFRow hssfRow = null;

		int p1 = 2;

		//CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle1 = wb.createCellStyle();


		HSSFFont redFont = wb.createFont();
		redFont.setColor(HSSFColor.RED.index);

		HSSFFont greenFont = wb.createFont();
		greenFont.setColor(HSSFColor.BLUE.index);

		colorCellStyle.setFont(redFont);
		colorCellStyle1.setFont(greenFont);

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);



       int tot = 0,totSuccess = 0,totFailed = 0,totNotsent = 0;

			while(rs.next()){

						hssfRow = sheet1.createRow((short) p1);

						cell = hssfRow.createCell((short) 0);
						cell.setCellValue(rs.getString(1));

						cell = hssfRow.createCell((short) 1);
						cell.setCellValue(rs.getInt(2));

						cell = hssfRow.createCell((short) 2);
						cell.setCellValue(rs.getInt(3));

						cell = hssfRow.createCell((short) 3);
						cell.setCellValue(rs.getInt(4));

						cell = hssfRow.createCell((short) 4);
						cell.setCellValue(rs.getInt(5));


						tot = tot + Integer.parseInt(rs.getString(2));
						totSuccess = totSuccess + Integer.parseInt(rs.getString(3));
						totFailed = totFailed + Integer.parseInt(rs.getString(4));
						totNotsent = totNotsent + Integer.parseInt(rs.getString(5));


					p1++;

		}

								hssfRow = sheet1.createRow((short) p1);

								cell = hssfRow.createCell((short) 0);
								cell.setCellValue("TOTAL");

								cell = hssfRow.createCell((short) 1);
								cell.setCellValue(tot);

								cell = hssfRow.createCell((short) 2);
								cell.setCellValue(totSuccess);

								cell = hssfRow.createCell((short) 3);
								cell.setCellValue(totFailed);

								cell = hssfRow.createCell((short) 4);
						        cell.setCellValue(totNotsent);




		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path
				+ "InvoiceMailsSent-" + date + ".xls");
		// BufferedOutputStream buffout = new BufferedOutputStream(new
		// FileOutputStream(path + "Raterpt.xls"));
		wb.write(fileOut);
		fileOut.close();
		return "InvoiceMailsSent-" + date + ".xls";
	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

				HSSFRow row1 = sheet1.createRow((short) 1);
				// Or do it on one line.
				HSSFCellStyle style = wb.createCellStyle();

				setHeading(wb, style);
				setHeadingborder(wb, style);

				HSSFCell cell = row1.createCell((short) 0);
				cell.setCellStyle(style);
				cell.setCellValue("VOYAGE");

				cell = row1.createCell((short) 1);
				cell.setCellStyle(style);
				cell.setCellValue("TOT. INVOICE");

				cell = row1.createCell((short) 2);
				cell.setCellStyle(style);
				cell.setCellValue("SENT SUCCESS");

				cell = row1.createCell((short) 3);
				cell.setCellStyle(style);
				cell.setCellValue("FAILED");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(style);
				cell.setCellValue("NOT YET SENT");



	}

		private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
			HSSFFont font = wb.createFont();
			font.setColor(HSSFColor.BLACK.index);
			font.setFontName("Arial");
			font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 9);
			cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			cellStyle.setFont(font);
			cellStyle.setWrapText(true);

		}

		private static void setHeadingborder(HSSFWorkbook wb,
				HSSFCellStyle cellStyle) {
			HSSFFont font = wb.createFont();
			font.setColor(HSSFColor.BLACK.index);
			font.setFontName("Arial");
			font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 9);
			cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			cellStyle.setFont(font);
			cellStyle.setWrapText(true);
			cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
			cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
			cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
			cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellStyle.setTopBorderColor(HSSFColor.BLACK.index);


	}


}