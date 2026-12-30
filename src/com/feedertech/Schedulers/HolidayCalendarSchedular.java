package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("HolidayCalendar")
public class HolidayCalendarSchedular extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.HolidayCalendar}")
	public void setScheduleId(String val) {
		HolidayCalendarSchedular.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			
			//conn = jdbcTemplate.getDataSource().getConnection();
			Class.forName("org.postgresql.Driver");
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
			psl.setString(2, "HolidayCalendar scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			Email email = new Email();
				
			boolean flag=false;
			System.out.println("Row count is flag:"+flag);

			StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
												+ "<TR style='background-color: #00ff6f;'>"
												+ "<TD align='center' colspan='6' ><FONT face=Verdana size=2><b>HOLIDAY LIST</b></font></TD>"
												+ "</TR>"
												+ "<TR style='background-color: yellow;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>From Date</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>To Date</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Port</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Description</b></font></td>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Port Functioning</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Office Functioning</b></font></TD>" 
									+ "</TR>");



				String	  finalquery="select to_char(fromdate,'FMDay,DD/MM/YYYY') as fromDate,to_char(todate, 'FMDay,DD/MM/YYYY') as toDate,port as port,description as description, "
						+ "CASE  WHEN active_flag = 'Y' THEN 'Yes' WHEN active_flag = 'N' THEN 'No' ELSE active_flag "
						+ "END as port_functioning, "
						+ "CASE   WHEN office_function = 'Y' THEN 'Yes'  WHEN office_function = 'N' THEN 'No' ELSE office_function "
						+ "END as office_functioning "
						+ "from holiday_calendar where   option = '1'  AND fromdate >= current_date "
						+ "AND fromdate <= current_date + interval '45 days'  order by fromdate::date asc";


					PreparedStatement pst3 = conn.prepareStatement(finalquery);
					ResultSet rs3 = pst3.executeQuery();

						   flag=false;
						while (rs3.next()) {
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("fromDate")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("toDate")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("port")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("description")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("port_functioning")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("office_functioning")+
									"</font></TD></TR>");
									flag=true;
						}
						st.append("</table></body></html>");
						System.out.println("Row count is flag:"+flag);

			 			rs3.close();
			 			pst3.close();
			 			
						String from ="appsupport@marsaocean.com";
						String[] to = {"support@paragondynamics.in"};
						 String[]  bccMail = {"appsupport@marsaocean.com"};
						 String[]  bccMail2 = {"appsupport@marsaocean.com"};
						

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBccEmailAddress(bccMail);
						email.setBodyHtml(st.toString());
						Calendar calendar = Calendar.getInstance();
						Date currentDate = calendar.getTime();

						// Calculate the date 30 days from now
						calendar.add(Calendar.DAY_OF_MONTH, 45);
						Date futureDate = calendar.getTime();

						// Format the dates into strings
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
						String currentDateString = dateFormat.format(currentDate);
						String futureDateString = dateFormat.format(futureDate);
						String subject = "Upcoming Holidays in Ports from " + currentDateString + " to " + futureDateString;
						email.setSubject(subject);

			            sendMail(email, "");
			            email.setBccEmailAddress(bccMail2);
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
						psl.setString(2, "HolidayCalendar scheduler end");
						psl.setString(3, schedularSeqId);
						psl.setString(4, ip);
						psl.execute();
						
						psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
						psl.setString(1, scheduleId);
						psl.execute();
						conn.close();
						String msg ="Success";
						schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

			} catch (Exception e) {
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
				throw e;
			}finally{
				conn.close();
			}
}





}