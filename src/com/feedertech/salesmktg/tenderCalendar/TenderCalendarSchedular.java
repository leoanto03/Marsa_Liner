package com.feedertech.salesmktg.tenderCalendar;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.Schedulers.SchedularSummary;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;


@Component("TenderCalendarSchedular")
public class TenderCalendarSchedular extends MailUtility   {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;

	public static String scheduleId;
	public static String scheduleCron;

	@Value("${scheduler_tender_calendar}")
	public void setScheduleId(String exportFilesPath) {
		TenderCalendarSchedular.scheduleId = exportFilesPath;
	}
	

	
	public void tenderCalender() throws Exception {
		Connection conn = null;
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
		
System.out.println("TenderCalendarSchedular####Start####");
			Class.forName("org.postgresql.Driver");
			//conn = jdbcTemplate.getDataSource().getConnection();
			conn = DriverManager.getConnection(db,user,password);
//			conn1 = DriverManager.getConnection("jdbc:postgresql://localhost:5432/feedertech_jan_23", "postgres", "paragon01");
			// boolean flag = false;
			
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
			
			PreparedStatement ps=conn.prepareStatement(SchedulerQueryUtil.log_update);
			ps.setString(1, scheduleId);
			ps.setString(2, "Tender calendar scheduler start");
			ps.setString(3, schedularSeqId);
			ps.setString(4, ip);
			ps.execute();
			
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "The following Tender/Contract are going to expire  </b></FONT></td></tr></TABLE><br> ");

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Start Date</b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>End Date</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Revalid Date</font></td>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Contact Person</font></td>"
					
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Remarks</font></td>" + "</TR>");

			PreparedStatement psEmail = conn.prepareStatement("select tender_calendar_id as tenderCalendarId,tender_contract as tenderContract,customer as customer, "
					+ "to_char(start_date,'dd/mm/yyyy') as startDate,to_char(end_date,'dd/mm/yyyy')   as endDate,to_char(revalid_date,'dd/mm/yyyy') as revalidDate "
					+ ",contact_person as contactPerson,email_address as emailAddress,remarks as remarks from tender_calendar "
					+ "where revalid_date ::date <= now()::date+interval '7' day and status = 'true' and  now()::date<=end_date::date");
			ResultSet rsEmail = psEmail.executeQuery();

			while (rsEmail.next()) {

				sb.append("<TR> "
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsEmail.getString("customer")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsEmail.getString("startDate")
						+ "</font></TD> <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsEmail.getString("endDate")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsEmail.getString("revalidDate")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsEmail.getString("contactPerson")

						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsEmail.getString("remarks") + "</font></TD> </TR>");
			}
			sb.append("</table></body></html>");
			Email email = new Email();

			// String from = "appsupport@marsaocean.com";
			// String toIds
 			// ;

			String from = "appsupport@marsaocean.com";
			String toIds = "marsafeeders@gmail.com,sgopes@gmail.com";

			String[] to = separtormailIds(toIds);
			// String[] to = { "appsupport@marsaocean.com" };

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setBodyHtml(sb.toString());
			email.setSubject("Tender/Contract Alert Mail ");

			sendMail(email, "");
			ps=conn.prepareStatement(SchedulerQueryUtil.log_update);
			ps.setString(1, scheduleId);
			ps.setString(2, "Tender calendar scheduler end");
			ps.setString(3, schedularSeqId);
			ps.setString(4, ip);
			ps.execute();
			
			ps=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			ps.setString(1, scheduleId);
			ps.execute();
			conn.close();
			ps.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		} catch (Exception e) {
			System.out.println("TenderCalendarSchedular####Error####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		}finally{
			conn.close();
		}
		System.out.println("TenderCalendarSchedular####Completed####");
	}

	public  String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

}
