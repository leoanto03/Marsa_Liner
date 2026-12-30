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
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

 @Component("WeeklyBilling")
public class WeeklyBilling  extends MailUtility {
	 
	private static String scheduleId;
	@Value("${scheduler.Weekly.Billing}")
	public void setScheduleId(String val) {
		WeeklyBilling.scheduleId = val;
	} 

	 public static void runScheduleJob()  throws Exception  {
	// public static void main(String[] args){
		Connection conn = null;
		Connection connection = null;
		Connection connection1 = null;
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		try {

			Class.forName("org.postgresql.Driver");
			
			connection = DriverManager.getConnection(db,user,password);
			//connection = DriverManager.getConnection("jdbc:postgresql://80.227.247.14:5441/marsa", "postgres","Paragon@01");
			connection1 = DriverManager.getConnection("jdbc:postgresql://91.75.72.212:5432/NASIR_TEST", "postgres","IWS@Paragon$321");
			 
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
				psl.setString(2, "WeeklyBilling scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
 
			int week = 0;
			int year = 0;
		    PreparedStatement ps  = connection.prepareStatement("select * from get_week_no_current_date()");
			ResultSet rs = ps .executeQuery();
			while (rs.next()) {
				  week = rs.getInt(1);

			}
			rs.close();
			ps.close();

			PreparedStatement psyr  = connection.prepareStatement("select EXTRACT(YEAR FROM current_date)::int");
				ResultSet rsyr = psyr .executeQuery();
				while (rsyr.next()) {
					year = rsyr.getInt(1);

				}
				rsyr.close();
				psyr.close(); 
				
				String sql = "delete from temp_weekly_billing_gfs ";
		    	PreparedStatement psss=connection.prepareStatement(sql);
		    	psss.executeUpdate();
		    	psss.close();
		    	
		    	String sql1 = "delete from temp_weekly_billing_iws ";
		    	PreparedStatement pss=connection.prepareStatement(sql1);
		    	pss.executeUpdate();
		    	pss.close();
		    	 
				String week_from_date=null;String week_to_date=null;
				 PreparedStatement psdt  = connection.prepareStatement("  select to_char(w_start_date,'dd/mm/yyyy') week_from_date,to_char(w_end_date,'dd/mm/yyyy') week_to_date from week_date where fin_year_id='"+year+"' and week_no::int='"+week+"'");
				ResultSet rsdt = psdt .executeQuery();
				while (rsdt.next()) {
					week_from_date = rsdt.getString("week_from_date");
					week_to_date= rsdt.getString("week_to_date");
				}
				rsdt.close();
				psdt.close();
				
				String insertgfs = " insert into  temp_weekly_billing_gfs  " + 
						" with a as(  " + 
						"select  v.INVOICE_NO , to_char(v.INVOICE_DT::date,'dd/mm/yyyy') INVOICE_DT ,v.PAYER ,v.CUSTOMER ,cmm.country_name countryName,  sum(v.TC_AMOUNT)TC_AMOUNT, " + 
						"sum(v.BC_AMOUNT)BC_AMOUNT    " + 
						"from VW_REVENUE v     " + 
						"left  join MLO_MASTER c on v.customer=c.ACCT_HEAD_CODE  " + 
						"left join PAYER_MASTER pmz on v.PAYER= pmz.ACCT_HEAD_CODE   " + 
						"left join country_master cmm  on pmz.payer_country_id = cmm.country_id      " + 
						"where v.INVOICE_NO is not null   " + 
						"and   v.COMPANY_ID in ('C0001','C0028')   " + 
						"and (v.INVOICE_DT::date >= to_date('"+week_from_date+"','dd/mm/yyyy') and v.INVOICE_DT::date <= to_date('"+week_to_date+"','dd/mm/yyyy'))   " + 
						"group by v.INVOICE_NO ,  v.INVOICE_DT  ,v.PAYER ,v.CUSTOMER , cmm.country_name    " + 
						")  " + 
						",amt as (  " + 
						"select '1. LOCAL' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where payer  not in ('PPIO0001','PPER0001','PMAR0032','PINT0035','PFRM0012','PSHA0040','PUNI0069')  " + 
						"and upper(countryname) not in ('INDIA','SINGAPORE','SOUTH KOREA','MALAYSIA','CHINA')  " + 
						"union all  " + 
						" select '2. INDIA' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  countryname  in ('INDIA')  and payer  not in ('PPIO0001','PPER0001','PMAR0032','PINT0035','PFRM0012','PSHA0040','PUNI0069')  " + 
						"union all  " + 
						"select '3. PERMA and MERLION - DUBAI' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in  ('PPIO0001','PPER0001','PMAR0032','PINT0035')  " + 
						"and countryname  in ('UNITED ARAB EMIRATES')  " + 
						"union all  " + 
						"select '4. PERMA and MERLION - INDIA' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in  ('PPIO0001','PPER0001','PMAR0032','PINT0035')  " + 
						"and countryname  in ('INDIA')  " + 
						"union all  " + 
						"select '5. SINGAPORE' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  upper(countryname)  in ('SINGAPORE','SOUTH KOREA','MALAYSIA','CHINA')  "+
						" and  payer not in  ('PPIO0001','PPER0001','PMAR0032','PINT0035','PFRM0012','PSHA0040','PUNI0069') " + 
						"union all  " + 
						"select '6. FREESEAS SHIPPING' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in  ('PFRM0012','PSHA0040')  " + 
						"union all  " + 
						"select '7. UNICON LOGISTICS' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in   ('PUNI0069')  " + 
						"union all  " + 
						"select '8. IWS/SSF/MARSALINER/IWCS' as comp, 0   as amount  " + 
						")  " + 
						"select row_number() over() as id,comp,amount  from amt order by 1 ";
		    	PreparedStatement psinsertgfs=connection.prepareStatement(insertgfs);
		    	psinsertgfs.executeUpdate();
		    	psinsertgfs.close();
 
		    	String dataiws =
		    			"  with a as( " + 
				    			" select  v.INVOICE_NO , to_char(v.INVOICE_DT::date,'dd/mm/yyyy') INVOICE_DT ,v.PAYER ,v.CUSTOMER ,cmm.country_name countryName,  sum(v.TC_AMOUNT)TC_AMOUNT,sum(v.BC_AMOUNT)BC_AMOUNT   " + 
				    			" from VW_REVENUE v    " + 
				    			" left  join MLO_MASTER c on v.customer=c.ACCT_HEAD_CODE " + 
				    			" left join PAYER_MASTER pmz on v.PAYER= pmz.ACCT_HEAD_CODE  " + 
				    			" left join country_master cmm  on pmz.payer_country_id = cmm.country_id     " + 
				    			" where v.INVOICE_NO is not null  " + 
				    			" and   v.COMPANY_ID='C0001'  " + 
				    			" and (v.INVOICE_DT::date >= to_date('"+week_from_date+"','dd/mm/yyyy') and v.INVOICE_DT::date <= to_date('"+week_to_date+"','dd/mm/yyyy'))  " + 
				    			" group by v.INVOICE_NO ,  v.INVOICE_DT  ,v.PAYER ,v.CUSTOMER , cmm.country_name   " + 
				    			" ) " + 
				    			" ,amt as ( " + 
				    			" select '1. LOCAL' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where countryname   in ('UNITED ARAB EMIRATES','Iran') " + 
				    			" and payer  not in ('PPER0002','PMAR0005','PINT0005','PFRE0002','PPIO0001')  " + 
				    			" union all " + 
				    			"  select '2. INDIA' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  countryname  in ('INDIA') and payer  not in ('PPER0002','PMAR0005','PINT0005','PFRE0002','PPIO0001') " + 
				    			" union all " + 
				    			" select '3. PERMA and MERLION - DUBAI' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in  ('PPER0002','PMAR0005','PINT0005','PPIO0001') and countryname='UNITED ARAB EMIRATES' " + 
				    			" union all " + 
				    			" select '4. PERMA and MERLION - INDIA' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in  ('PPER0002','PMAR0005','PINT0005','PPIO0001')  and countryname='INDIA' " + 
				    			" union all " + 
				    			" select '5. SINGAPORE' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  countryname  in ('SINGAPORE') " + 
				    			" union all " + 
				    			" select '6. FREESEAS SHIPPING' as comp, coalesce(sum(BC_AMOUNT),0) as amount from a where  payer in  ('PFRE0002') " + 
				    			" union all " + 
				    			" select '7. UNICON LOGISTICS' as comp, 0  as amount " + 
				    			" union all " + 
				    			" select '8. IWS/SSF/MARSALINER/IWCS' as comp, 0   as amount " + 
				    			") " + 
				    			" select row_number() over() as id,comp,amount from amt order by 1  ";
		    	PreparedStatement psiws=connection1.prepareStatement(dataiws);
		    	ResultSet rsiws = psiws.executeQuery();
				while (rsiws.next()) {
					
					PreparedStatement stmt=connection.prepareStatement("insert into temp_weekly_billing_iws values(?,?,?)");  
					stmt.setInt(1,rsiws.getInt("id"));  
					stmt.setString(2,rsiws.getString("comp"));  
					stmt.setDouble(3,rsiws.getDouble("amount"));  
					  
					int i=stmt.executeUpdate();  
					System.out.println(i+" records inserted");  
					   
				}
				rsiws.close();
				psiws.close();

			//PreparedStatement ps1  = conn.prepareStatement("select * from vw_invoice_statistics_nw(EXTRACT(YEAR FROM current_date)::int,"+week+") order by 1");
			//ResultSet rs1 = ps1 .executeQuery();
				PreparedStatement ps1  = connection.prepareStatement(" select distinct a.comp,0 as ssf,coalesce(a.amount,0) as marsa,coalesce(b.amount,0) as iws from temp_weekly_billing_gfs a left join temp_weekly_billing_iws b using(id) order by 1 ");
				 ResultSet rs1 = ps1 .executeQuery();

			Email email = new Email();

			StringBuffer st = new StringBuffer();
			st.append("<html><body>");
			st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "Weekly Billing - "+week+"  </b></FONT></td></tr></TABLE><br> ");

			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: black;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>COMPANY</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>MARSALINER</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>IWS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>TOTAL</b></font></TD>"
							+ "</TR>");

			BigDecimal constotal = BigDecimal.ZERO;
			BigDecimal iwstotal = BigDecimal.ZERO;
			BigDecimal total = BigDecimal.ZERO;
			BigDecimal ssf = BigDecimal.ZERO;
			BigDecimal iws = BigDecimal.ZERO;
	        BigDecimal hundred = new BigDecimal("100.00");

			while (rs1.next()) {
				double subtotal=0.00;
				BigDecimal ssf_iws = BigDecimal.ZERO;
				BigDecimal subtotalBig = BigDecimal.ZERO;

				ssf = rs1.getBigDecimal(2);
				iws = rs1.getBigDecimal(3);
				//total = rs1.getBigDecimal(4);
				
				subtotalBig = subtotalBig.add(rs1.getBigDecimal(2).multiply(hundred).divide(hundred));
				subtotalBig = subtotalBig.add(rs1.getBigDecimal(3).multiply(hundred).divide(hundred));
				subtotalBig = subtotalBig.add(rs1.getBigDecimal(4).multiply(hundred).divide(hundred));
				subtotalBig = subtotalBig.setScale(2, BigDecimal.ROUND_HALF_UP);
				
				subtotal += Math.round(rs1.getDouble(2) * 100 / 100);
				subtotal += Math.round(rs1.getDouble(3) * 100 / 100);
				subtotal += Math.round(rs1.getDouble(4) * 100 / 100);
				
				ssf_iws = ssf.add(iws);
				ssf_iws = ssf_iws.multiply(hundred).divide(hundred);
				ssf_iws = ssf_iws.setScale(2, BigDecimal.ROUND_HALF_UP);
				
				st.append("<TR><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(1)
						+ "</font></TD><TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ ssf_iws
						+ "</font></TD>"
						+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getBigDecimal(4)
						+ "</font></TD> <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+  subtotalBig
						+ "</font></TD></TR>");
				 
				 
				constotal = constotal.add(BigDecimal.valueOf(Math.round(rs1.getDouble(2) * 100.0 / 100) + Math.round(rs1.getDouble(3) * 100.0 / 100)));
				iwstotal = iwstotal.add(rs1.getBigDecimal(4).multiply(hundred).divide(hundred));
				total = total.add (subtotalBig);
			 
			}

			st.append("<TR style='background-color: black;'><TD align='center'  width='10%' height='22'> <FONT  face=Verdana size=2 style='color: white;'><b>TOTAL</b></font></TD> "+
					"<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+  constotal
					+ "</font></TD>"
					+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+  iwstotal
					+ "</font></TD> <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+ total
					+ "</font></TD></TR>");

			rs1.close();
			ps1.close();
 
			String query =" insert into weekly_billing_data_new  "
					+ " select  distinct "+year+","+week+", local, india, permaandmerlion, singapore, frs, unicon, iwsssfgfsiwcs,permaandmerlion_india from ( "+
					" with a as( "+
					"  select ROW_NUMBER () OVER (ORDER BY a.comp) id,a.comp, coalesce(a.amount,0) +coalesce(b.amount,0) total  "+
					" from temp_weekly_billing_gfs a left join temp_weekly_billing_iws b using(id) order by 1  "+
					"  ) "+
					"  select  (select total from a where id='1' ) as local,(select total from a where id='2' ) as  india, "+
					" (select total from a where id='3' )  as permaandmerlion,(select total from a where id='4' )  as permaandmerlion_india,  "+
					"  (select total from a where id='5' )  as singapore,(select total from a where id='6' )  as frs, "+
					"  (select total from a where id='7' )  as unicon ,(select total from a where id='8' )  as  iwsssfgfsiwcs  "+
					"  ) t ";
			PreparedStatement psl1=connection.prepareStatement(query);
			psl1.execute();
			
			String from = "appsupport@marsaocean.com";
			String[] to = {"support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com"};				
 

				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("MARSALINER WEEKLY BILLING - " + gettingDate());
				email.setBodyHtml(st.toString());

				sendMail(email, "");
				
				PreparedStatement psss1=connection.prepareStatement(sql);
		    	psss1.executeUpdate();
		    	psss1.close();
		    	
		    	PreparedStatement pss1=connection.prepareStatement(sql1);
		    	pss1.executeUpdate();
		    	pss1.close();
			 	
				psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "WeeklyBilling scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
 
				//conn.close();
				connection.close();
				connection1.close();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			if (conn != null){
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}if (connection != null){
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}if (connection1 != null){
				try {
					connection1.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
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
