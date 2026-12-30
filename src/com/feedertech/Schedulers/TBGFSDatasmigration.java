package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("TBGFSDatasmigration")
public class TBGFSDatasmigration extends MailUtility {

	//@Scheduled(cron = "0 00 04 * * *")
	public static void runScheduleJob() throws Exception {

		Connection connection = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		try {

			Class.forName("org.postgresql.Driver");
			
		
		
			 connection = DriverManager.getConnection(db,user,password);

			Statement stmt = connection.createStatement(); 
			Statement stmt1 = connection.createStatement(); 
			Statement stmt2 = connection.createStatement(); 
			Statement stmt3 = connection.createStatement(); 
			Statement stmt4 = connection.createStatement();
			Statement stmt5 = connection.createStatement();
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			LocalDateTime starttime = LocalDateTime.now();
			System.out.println("start Time :"+dtf.format(starttime)); 

			PreparedStatement ps19 = connection.prepareStatement("select * from glall_from_mis()");
			ResultSet rs19 = ps19.executeQuery();
			
		

			LocalDateTime endtime = LocalDateTime.now();
			System.out.println("End Time :"+dtf.format(endtime)); 
			System.out.println("Scheduler Running");

			Email email = new Email();

			StringBuffer st = new StringBuffer();

			st.append("ALL Trial Balance Consoildate DB Data Migration Finished - Start Time ( " + dtf.format(starttime) + " ) &  End Time  ( " + dtf.format(endtime) + " )  \n\n");

			String from = "appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in"};

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setSubject("ALL Trial Balance Consoildate DB Data Migration - " + gettingDate());
			email.setBodyHtml(st.toString());

			sendMail(email, "");
			stmt.close();
			stmt1.close();
			stmt2.close();
			stmt3.close();
			stmt4.close();
			stmt5.close();
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	private static String gettingDate() {
		String DATE = null;
		String MONTH = null;
		String YEAR = null;

		String D[] = { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10" };
		String Month[] = { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" };

		Calendar cal = Calendar.getInstance();
		int date = cal.get(Calendar.DATE);
		if (date < 10) {
			DATE = String.valueOf(D[date - 1]);
		} else {
			DATE = String.valueOf(date);
		}

		MONTH = Month[cal.get(Calendar.MONTH)];

		YEAR = String.valueOf(cal.get(Calendar.YEAR));

		String fulldate = (((DATE.concat("-")).concat(MONTH)).concat("-")).concat(YEAR);

		return fulldate;
	}

}
