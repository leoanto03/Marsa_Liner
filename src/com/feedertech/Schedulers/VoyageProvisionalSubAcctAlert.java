package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;


@Component("VoyageProvisionalSubAcctAlert")
public class VoyageProvisionalSubAcctAlert  extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		
		try {
			
			conn = DriverManager.getConnection(db,user,password);
	
			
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
					"VOYAGE PROVISIONAL ALLOCATION ACCOUNT HEAD - SUB ACCOUNT CODE"
						+ gettingDate();
				stb.append("<html><body>");
				stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "VOYAGE PROVISIONAL SUBACCOUNT NOTIFICATION </b></FONT></td></tr></TABLE><br> ");

				stb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: black;'>"
						+ "<TD style='color: white;' align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>IA NO</b></font></TD>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ACCOUNT HEAD</b></font></TD>"
						+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB ACCOUNT CODE</b></font></TD>"
						+ "</TR>");

				try {
					Statement st1 = null;
					ResultSet rs1 = null;
					String queries = null;

					st1 = conn.createStatement();

					
					
					queries = "select distinct ia_no,acct_code,sub_acct_code from voyage_provi_alloc_dtl vpad inner join voyage_provi_alloc vpa on vpa.invoice_no = vpad.ia_no where acct_code = '20050005' and null_or_empty(sub_acct_code)=false and "
							+ " vpa.created_dt::date > '2022-01-01' order by ia_no";
					
					rs1 = st1.executeQuery(queries);
					String tempstring="";
					String particulars="&nbsp;";
					while (rs1.next()) {

						stb.append(
							"<TR>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(1)
								+ "</font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(2)
								+ "</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
								+ rs1.getString(3)
								+ "</font></td>"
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
				
				
				String[] to = {"support@paragondynamics.in","sudhakar@paragondynamics.in"};
				String[] cc = {"support@paragondynamics.in"};
			
				email.setCcEmailAddress(cc);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(stb.toString());
				email.setSubject(subject);

				sendMail(email, "");

		} catch (Exception e) {
			e.printStackTrace();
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
