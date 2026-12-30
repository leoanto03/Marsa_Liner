package com.feedertech.Schedulers;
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

 @Component("LoadingDetailsSummary")
public class LoadingDetailsSummary  extends MailUtility {
  
	private static String scheduleId;
	@Value("${scheduler.LoadingDetails.Summary}")
	public void setScheduleId(String val) {
		LoadingDetailsSummary.scheduleId = val;
	} 
 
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
			//connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/gfs1", "postgres","paragon01");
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
				psl.setString(2, "Loading Details Summary scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
  
				PreparedStatement ps11  = connection.prepareStatement("select * from vw_loading_teus_paphos_final()");
				ResultSet rs11 = ps11 .executeQuery();
				
				PreparedStatement ps12  = connection.prepareStatement("select * from vw_general_ledger_paphos_final()");
				ResultSet rs12 = ps12 .executeQuery();
				
				PreparedStatement ps13  = connection.prepareStatement("select * from sp_add_ledger_details_iwcs()");
				ResultSet rs13 = ps13 .executeQuery();
		 
				PreparedStatement ps14  = connection.prepareStatement("select * from sp_add_ledger_details_dashboard_report()");
				ResultSet rs14 = ps14 .executeQuery();
				
				Email email = new Email();
				StringBuffer st = new StringBuffer();
				st.append("<html><body>");
				st.append(
						"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
								+ "Hi Team, IWS & IWCS Data Copied to MARSALINER System"+"  </b></FONT></td></tr></TABLE><br></body></html> ");

			 
				
				String from = "appsupport@marsaocean.com";
				String[] to = {"support@paragondynamics.in"};	
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("MARSALINER Details - " + gettingDate());
				email.setBodyHtml(st.toString());

				sendMail(email, "");
				
				
				psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Loading Details Summary scheduler end");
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
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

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
