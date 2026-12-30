package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Async
@Component("TBNotification")
public class TBNotification  extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.TBNotification}")
	public void setScheduleId(String val) {
		TBNotification.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			
			System.out.println("TBNotification####START####");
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
			psl.setString(2, "TBNotification scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			
			String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();



            java.util.Date today = new java.util.Date();
			
			   Email email = new Email();
		
				
				StringBuffer stb = new StringBuffer();
				String subject =
					"MARSALINER TRIAL BALANCE NOTIFICATION ON "
						+ gettingDate();
				stb.append("<html><body>");
				stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "MARSALINER TRIAL BALANCE NOTIFICATION </b></FONT></td></tr></TABLE><br> ");

				stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: black;'>"
						+ "<TD style='color: white;' align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PARTICULARS</b></font></TD>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>COMPANY_CODE</b></font></TD>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOCATION</b></font></TD>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DEBIT AMT</b></font></td>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREDIT AMT</b></font></TD>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DIFF AMT</b></font></TD>"
						+ "</TR>");

				try {
					Statement st1 = null;
					ResultSet rs1 = null;
					String queries = null;

					st1 = conn.createStatement();

					/*queries=  "select 'SINGLE INVOICE' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT, "
							+ "		sum(COALESCE(credit,0)) AS CREDIT,sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'DIN%' or particulars like 'SIN%') GROUP BY LOCATION ,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'GENERAL INVOICE' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'SIGI%' or particulars like 'DGI%') GROUP BY LOCATION ,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'CREDIT NOTE' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and  ( particulars like 'SICN%' or particulars like 'DCN%' )  GROUP BY LOCATION ,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'PURCHASE CREDIT NOTE' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and  ( particulars like 'PCN%' or particulars like 'SIPCN%' or particulars like 'MAPCN%' or particulars in (select jv_no from purchase_creditnote_hdr where jv_no is not null)) GROUP BY LOCATION ,A.COMPANY_CODE "
							+ "UNION ALL "


							+" select 'PURCHASE CREDIT NOTE'::varchar type_of_invoice ,A.COMPANY_CODE, B.LOCATION, sum(COALESCE(debit,0)) as DEBIT, "
							+" sum(COALESCE(credit,0)) AS CREDIT, sum(COALESCE(debit,0))- sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+" where ledger_dt between date_trunc('year', now())::date and  now() AND A.COMPANY_CODE=B.COMPANY_CODE   "
							+" and ( particulars like '%PCN%' or particulars in ( select jv_no from purchase_creditnote_hdr where jv_no is not null "
							+" and pur_creditnote_date between date_trunc('year', now())::date and now() ) )    "
							+"	GROUP BY LOCATION,A.COMPANY_CODE "

							+ "UNION ALL "
							+ "		select 'PHC INVOICE' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and particulars like 'SIPHC%' GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'PROVISIONAL ALLOC' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0))  AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and particulars like 'PIA%' GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'PURCHASE INVOICE' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION, sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		COALESCE(sum(COALESCE(debit,0))-sum(COALESCE(credit,0)),0) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'PIN%' or particulars like 'SIPIN%' or particulars like 'MAPIN%' "
							+ "		or particulars in (select jv_no from purchase_invoice_hdr where jv_no is not null))  GROUP BY LOCATION ,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'BANK RECEIPT' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'BR%' or particulars like 'SIBR%' or particulars like 'MABR%' "
							+ "		or particulars in (select jv_no from cashbank_receipt_hdr where jv_no is not null "
							+ "		and  ( voucher_no like 'BR%' or voucher_no like 'SIBR%' or voucher_no like 'MABR%')))  GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'CASH RECEIPT' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'CR%' or particulars like 'SICR%' or particulars like 'MACR%' "
							+ "		or particulars in (select jv_no from cashbank_receipt_hdr where jv_no is not null "
							+ "		and  ( voucher_no like 'CR%' or voucher_no like 'SICR%' or voucher_no like 'MACR%')))  GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'AGENCY RECEIPT' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'AR%' or particulars in (select jv_no from cashbank_receipt_hdr where jv_no is not null "
							+ "		and  ( voucher_no like  'AR%' )))  GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'BANK PAYMENT' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'BP%' or particulars like 'SIBP%' or particulars like 'MABP%' "
							+ "		or particulars in (select jv_no from cashbank_pay_hdr where jv_no is not null "
							+ "		and  ( voucher_no like 'BP%' or voucher_no like 'SIBP%' or voucher_no like 'MABP%')))  GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'CASH PAYMENT' AS TYPE_OF_INVOICE,A.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT, "
							+ "		sum(COALESCE(credit,0)) AS CREDIT, sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1, 'YYYY')),'DD-MM-YYYY') "
							+ "		and to_date(to_char(now()::date,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE "
							+ "		and ( particulars like 'CP%' or particulars like 'SICP%' or particulars like 'MACP%' "
							+ "		or particulars in (select jv_no from cashbank_pay_hdr where jv_no is not null "
							+ "		and  ( voucher_no like 'CP%' or voucher_no like 'SICP%' or voucher_no like 'MACP%')))  GROUP BY LOCATION,A.COMPANY_CODE "
							+ "UNION ALL "
							+ "		select 'JV' AS TYPE_OF_INVOICE,a.COMPANY_CODE,B.LOCATION,sum(COALESCE(debit,0)) as DEBIT,sum(COALESCE(credit,0)) AS CREDIT, "
							+ "		sum(COALESCE(debit,0))-sum(COALESCE(credit,0)) AS DIFFERENCE from general_ledger A,COMPANY_MASTER B  "
							+ "		where ledger_dt between TO_DATE(CONCAT('01-01',to_char(now()::date-1 , 'YYYY')),'DD-MM-YYYY')  "
							+ "		and to_date(to_char(now() ,'dd-mm-yyyy'),'dd-mm-yyyy') AND A.COMPANY_CODE=B.COMPANY_CODE  "
							+ "		and ( particulars like 'JV%' or particulars like 'SIJV%' or particulars like 'MAJV%' or  "
							+ "		particulars not in (select jv_no from cashbank_pay_hdr where jv_no is not null "
							+ "		union "
							+ "		select jv_no from cashbank_receipt_hdr where jv_no is not null "
							+ "		union  "
							+ "		select jv_no from purchase_invoice_hdr where jv_no is not null   union  "
							+ "		select jv_no from purchase_creditnote_hdr where jv_no is not null)) and particulars not in ('JV1600000','SIJV1600000') GROUP BY LOCATION,A.COMPANY_CODE "
							+ "ORDER BY TYPE_OF_INVOICE, COMPANY_CODE "; */

						queries="  select * from vw_tb_difference() ";
					 System.out.println(queries);
					rs1 = st1.executeQuery(queries);
					String tempstring="";
					String particulars="&nbsp;";
					while (rs1.next()) {

						if(rs1.getString(1).equals(tempstring)){
							particulars="&nbsp;";

						}else{
							particulars=rs1.getString(1);

						}

						tempstring=rs1.getString(1);
System.out.println("Temp = "+tempstring);
						stb.append(
							"<TR>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ particulars
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(2)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(3)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(4)
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(5)
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(6)
								+ "</font></TD>"
								+ "</TR>");


					}

					st1.close();
					rs1.close();

				} catch (Exception e) {
					e.printStackTrace();
				}
				stb.append(
					"</TABLE>");


				stb.append("</body></html>");

				String from = "appsupport@marsaocean.com";
				
				String[] to = {"appsupport@marsaocean.com" }; 
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(stb.toString());
				email.setSubject(subject);
				String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
				email.setBccEmailAddress(bccMail);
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
				psl.setString(2, "TBNotification scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

			System.out.println("TBNotification####COMPLETED####");
		} catch (Exception e) {
			System.out.println("TBNotification####ERROR####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		}finally{
			conn.close();
		}
		
	}


	/**
		 * @return
		 */
	private static String gettingDate() {
		String DATE = null;
		String MONTH = null;
		String YEAR = null;

		String D[] =
			{ "01", "02", "03", "04", "05", "06", "07", "08", "09", "10" };
		String Month[] =
			{
				"01",
				"02",
				"03",
				"04",
				"05",
				"06",
				"07",
				"08",
				"09",
				"10",
				"11",
				"12" };

		Calendar cal = Calendar.getInstance();
		int date = cal.get(Calendar.DATE);
		if (date < 10) {
			DATE = String.valueOf(D[date - 1]);
		} else {
			DATE = String.valueOf(date);
		}

		MONTH = Month[cal.get(Calendar.MONTH)];

		YEAR = String.valueOf(cal.get(Calendar.YEAR));

		String fulldate =
			(((DATE.concat("-")).concat(MONTH)).concat("-")).concat(YEAR);

		return fulldate;
	}
	

}
