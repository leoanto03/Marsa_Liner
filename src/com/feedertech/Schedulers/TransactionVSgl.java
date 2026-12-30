package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;


@Component("TransactionVSgl")
public class TransactionVSgl  extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		try {
			
			conn = jdbcTemplate.getDataSource().getConnection();

			
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();



            java.util.Date today = new java.util.Date();
			
			   Email email = new Email();
			   PreparedStatement psEmail = null;
				ResultSet rsEmail = null;
			   String flsquery =
						"  select transaction_no,transaction_dt,t_slno,t_debit,t_credit,t_company,particulars,ledger_dt,gl_slno,gl_debit,gl_credit,gl_company from vw_match_GL_with_Transaction()   ";

		psEmail = conn.prepareStatement(flsquery);
		rsEmail = psEmail.executeQuery();

		StringBuffer st = new StringBuffer();
		st.append("<html><body>");
		st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "MARSALINER TRANSACTION vs GL</b></FONT></td></tr></TABLE><br> ");

		st.append(
				"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>TRANSACTION_NO</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TRANSACTION_DATE</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>T_SLNO</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>T_DEBIT</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>T_CREDIT</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>T_COMPANY</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>PARTICULARS</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LEDGER_DT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>GL_SLNO</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>GL_DEBIT</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>GL_CREDIT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>GL_COMPANY</b></font></TD>"
						+ "</TR>");
		st.append("<html><body>");

		while (rsEmail.next()) {

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkNullString(rsEmail.getString("transaction_no"))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkNullString(rsEmail.getString("transaction_dt"))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+  rsEmail.getInt("t_slno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+   rsEmail.getDouble("t_debit")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+  rsEmail.getDouble("t_credit")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkNullString(rsEmail.getString("t_company"))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkNullString(rsEmail.getString("particulars"))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkNullString(rsEmail.getString("ledger_dt"))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+  rsEmail.getInt("gl_slno")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+  rsEmail.getDouble("gl_debit")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+  rsEmail.getDouble("gl_credit")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkNullString(rsEmail.getString("gl_company"))
						 + "</font></TD></TR>");

			}


				email.setSubject("TRANSACTION vs GL" );

			st.append("</table></body></html>");
			rsEmail.close();
			psEmail.close();

			String from = "appsupport@marsaocean.com";

		 	 // String toIds ="";

 		 	String toIds = "support@paragondynamics.in";
			String[] to = separtormailIds(toIds);
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());

	 					sendMail(email, "");
			conn.close();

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
	
	
	public static String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

}
