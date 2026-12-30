package com.feedertech.Schedulers;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("Thc_Rev_Cost")
@Async
public class Thc_Rev_Cost  extends MailUtility {
 	 
 	 private static String scheduleId;
	@Value("${scheduler.Thc_Rev_Cost}")
	public void setScheduleId(String val) {
		Thc_Rev_Cost.scheduleId = val;
	} 
	
	@Async
		public static void runScheduleJob()  throws Exception  {
			// public static void main(String[] args){
		Connection connection = null;
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		try {

			Class.forName("org.postgresql.Driver");
			connection = DriverManager.getConnection(db,user,password);
			//connection = DriverManager.getConnection("jdbc:postgresql://80.227.247.14:5441/marsa", "postgres","Paragon@01");
			//connection = DriverManager.getConnection("jdbc:postgresql://183.82.246.242:5400/gfs_live_8_1_2021", "postgres","paragon01");
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
 
			 ResultSet rsSeqmanual = null;
				String schedularSeqId = null;
  
				PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

					PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
					rsSeq = pslSeq.executeQuery();
					while (rsSeq.next()) {
						schedularSeqId = rsSeq.getString("scheduler_id");
					}
				}

				PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "THC REV & COST Start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				 
    /*
       String query =" with rev as(   " + 
       		"	select sum(journal_Creditusd) rev,journal_voyage rev_voyage,max(journal_created_dt)  created_dt,port as pol,pod, " + 
       		"	split_part(split_part(journalvoucher_hdr.journal_narration,'T/S Transfer ENTRY ',2),'-',1)  invoice,   " + 
       		"	split_part(split_part(journalvoucher_hdr.journal_narration,'T/S Transfer ENTRY ',2),'-',2)  customer    " + 
       		"	 from journalvoucher_dtl, 	journalvoucher_hdr    where journalvoucher_hdr.journal_no=journalvoucher_dtl.journal_no   " + 
       		"	and journalvoucher_dtl.journal_no  like '%JVT%' and journalvoucher_dtl.journal_no  not like '%JVTS%'  and journal_account_head='40010010'   " + 
       		"	group by journal_voyage ,port,pod,journalvoucher_hdr.journal_narration  " + 
       		" )  " + 
       		", cost as(   " + 
       		"	select sum(credit) as cost,voyage_code cost_voyage,max(ledger_dt) ledger_dt from general_ledger  where particulars  like '%JVTS%'   " + 
       		"	and account_head='20050017'  group by voyage_code   " + 
       		"  )  " + 
       		",r as  (   " + 
       		"	select rev_voyage,null_or_empty(rev,0) rev,null_or_empty(cost,0) as cost,created_dt,rev-cost as diff,ledger_dt,pol,pod ,invoice, customer  " + 
       		"	from rev left join cost on rev_voyage=cost_voyage order by created_dt desc   " + 
       		"	)   " + 
       		"	select rev_voyage,pol,pod,rev,cost,diff,invoice, customer ,to_char(ledger_dt,'Mon') as month,to_char(ledger_dt,'YYYY') as year,  " + 
       		"	(select sum(null_or_empty(jeacost,0))+sum(null_or_empty(cmbcost,0))   from tbl_trans_revenue_cost where loading_id in   " + 
       		"	(select loading_id from loading_summary where voyage_id=rev_voyage)) as normalcal  " + 
       		"	from r,voyage where rev_voyage=voyage_id  and (cost is not null and cost <>0)   " + 
       		"	and ledger_dt>=to_date(to_char(current_date,'YYYY') ,'YYYY')     " + 
       		"	and (to_char(ledger_dt,'MM')::int>=to_char(current_date ,'MM')::int-2  )   " + 
       		"	and rev_voyage in (select voyage_id from voyage  where company_wise='C0001')  and rev<>0 order by ledger_dt asc  "; */
       
       String query =  " select rev.voyage_id rev_voyage,pol,pod,fpod,round(rev.credit::numeric,2) rev ,sum(round(cost.credit::numeric,2)) as cost,round(rev.credit::numeric,2)   -  sum(round(cost.credit::numeric,2)) as diff,   " + 
       		"       		       rev.invoice_no invoice,cost.loading_no,rev.systemnarration,split_part(split_part(rev.systemnarration,'T/S Transfer ENTRY ',2),'-',2) customer ,to_char(rev.invoice_dt,'Mon') as month,to_char(rev.invoice_dt,'YYYY') as year,rev.quotation_no   " + 
       		"       		       from jv_ts_port_cost_proforma cost , trans_posting_with_thcphc_old_provision rev    " + 
       		"       		       where cost.loading_no = rev.loading_no and cost.account_head = '20050017' and rev.account_head ='40010010' and round(cost.credit::numeric,2)<>round(rev.credit::numeric,2)   " + 
       		"       		       and  rev.invoice_dt::date >= (now()-interval '2 day')::date group by rev.voyage_id,pol,pod,fpod,round(rev.credit::numeric,2),rev.invoice_no,cost.loading_no,rev.customer,month,year,rev.systemnarration,rev.quotation_no " +
       		" having round(rev.credit::numeric,2)   -  sum(round(cost.credit::numeric,2)) >=0 order by rev.invoice_no ";
      // + "rev.voyage_id,pol,pod,fpod,10 ";
				PreparedStatement ps1  = connection.prepareStatement(query);
				 ResultSet rs1 = ps1 .executeQuery();

			Email email = new Email();

			StringBuffer st = new StringBuffer();
			st.append("<html><body>");
			st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "THC REV AND COST </b></FONT></td></tr></TABLE><br> ");

			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: black;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Voyage</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Pol</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>pod</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Fpod</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Rev</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Cost</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Diff</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Invoice</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Quotation</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Customer</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Month</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Year</b></font></TD>"
							+ "</TR>");
 
			while (rs1.next()) { 
				
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString("rev_voyage")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString("pol") + "</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString("pod")+ "</font></TD> "
						+ " <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2> " + rs1.getString("fpod") 
					    +  "</font></TD> <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getDouble("rev")
						+ "</font></TD> <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getDouble("cost")
						+ "</font></TD> <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getDouble("diff")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString("invoice")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString("quotation_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2> " + rs1.getString("customer")
						+ "</font></TD> <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getString("month")
						+ "</font></TD> <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs1.getInt("year") + "</font></TD></tr>");

			}

			st.append("</TABLE></body></html>");
			String from = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in","sgopes@gmail.com"};				
 

				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("MARSALINER THC REV & COST");
				email.setBodyHtml(st.toString());
 				sendMail(email, "");
				  
			 	psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "THC REV & COST end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
 
				connection.close();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

}

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

	
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    BigDecimal bd = new BigDecimal(value);
	    bd = bd.setScale(places, RoundingMode.HALF_UP);
	    return bd.doubleValue();
	}
	 
	
	
}
