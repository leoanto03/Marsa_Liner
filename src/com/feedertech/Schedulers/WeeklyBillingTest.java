package com.feedertech.Schedulers;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;

import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("WeeklyBillingTest")
public class WeeklyBillingTest  extends MailUtility {

	public static void runScheduleJob()  throws Exception  {
		Connection conn = null;
		try {

			Class.forName("org.postgresql.Driver");
			
			conn = DriverManager.getConnection("jdbc:postgresql://213.42.28.70:1521/feedertech_db", "postgres","$im@dminTrMs@1521");


			int week = 0;
		    PreparedStatement ps  = conn.prepareStatement("select * from get_week_no_current_date()");
			ResultSet rs = ps .executeQuery();
			while (rs.next()) {
				  week = rs.getInt(1);

			}
			rs.close();
			ps.close();
			
			
			PreparedStatement ps11  = conn.prepareStatement("select * from vw_weekly_billing_iws_final()");
			ResultSet rs11 = ps11 .executeQuery();

			PreparedStatement ps2  = conn.prepareStatement("select * from vw_weekly_billing_gfs_final()");
			ResultSet rs2 = ps2 .executeQuery();
			
			//PreparedStatement ps3  = conn.prepareStatement("select * from vw_weekly_billing_iwcs_final()");
			//ResultSet rs3 = ps3 .executeQuery();

			ps11.close();
			rs11.close();
			ps2.close();
			rs2.close();
			//ps3.close();
			//rs3.close();
			
			

			PreparedStatement ps1  = conn.prepareStatement("select * from vw_invoice_statistics(EXTRACT(YEAR FROM current_date)::int,"+week+") order by 1");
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
							//+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>SSF</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>Consolidated (MARSALINER, SSF)</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>IWS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>IWCS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>TOTAL</b></font></TD>"
							+ "</TR>");

			double ssftotal=0.00;
			double ssstotal=0.00;
			double constotal=0.00;
			double iwstotal=0.00;
			double iwcstotal=0.00;
			double  total=0.00;

			while (rs1.next()) {
				double subtotal=0.00;

				subtotal += Math.round(rs1.getDouble(2) * 100 / 100);
				subtotal += Math.round(rs1.getDouble(3) * 100 / 100);
				subtotal += Math.round(rs1.getDouble(4) * 100 / 100);
				subtotal += Math.round((rs1.getDouble(5) * 100 / 100)/65) ;
				
				st.append("<TR><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(1)
						+ "</font></TD><TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ Math.round(rs1.getDouble(2)+rs1.getDouble(3)) * 100.0 / 100
						+ "</font></TD>"
						/*+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getDouble(3)
						+ "</font></TD>"*/
						+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getDouble(4)
						+ "</font></TD><TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ Math.round(rs1.getDouble(5)/65) * 100.0 / 100
						+ "</font></TD><TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ subtotal
						+ "</font></TD></TR>");
				
				ssftotal  += Math.round(rs1.getDouble(2) * 100.0 / 100);
				ssstotal  += Math.round(rs1.getDouble(3) * 100.0 / 100);
				constotal += Math.round(rs1.getDouble(2) * 100.0 / 100) + Math.round(rs1.getDouble(3) * 100.0 / 100);
				iwstotal  += Math.round(rs1.getDouble(4) * 100.0 / 100);
				iwcstotal += Math.round((rs1.getDouble(5) * 100.0 / 100)/65);
				
		 
				total += Math.round(rs1.getDouble(2) * 100.0 / 100)+Math.round(rs1.getDouble(3) * 100.0 / 100)+Math.round(rs1.getDouble(4) * 100.0 / 100)+Math.round((rs1.getDouble(5) * 100.0 / 100)/65);
			}

			st.append("<TR style='background-color: black;'><TD align='center'  width='10%' height='22'> <FONT  face=Verdana size=2 style='color: white;'><b>TOTAL</b></font></TD> "+
					"<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+ constotal
					+ "</font></TD>"
					/*+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+ ssstotal
					+ "</font></TD>"*/
					+ "<TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+ iwstotal
					+ "</font></TD><TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+ iwcstotal
					+ "</font></TD><TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 style='color: white;'>"
					+ total
					+ "</font></TD></TR>");

			rs1.close();
			ps1.close();


			String from = "appsupport@marsaocean.com";
 			String[] to = {"marsafeeders@gmail.com"};


				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("MARSALINER WEEKLY BILLING TEST - " + gettingDate());
				email.setBodyHtml(st.toString());

				sendMail(email, "");

		}catch(Exception e){
			e.printStackTrace();
		}finally {
			if (conn != null){
				try {
					conn.close();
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
