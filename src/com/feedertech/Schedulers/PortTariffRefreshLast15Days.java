package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;



@Component("PortTariffRefreshLast15Days")
public class PortTariffRefreshLast15Days extends MailUtility {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
     private static String scheduleId;
     
 	@Value("${scheduler.PortTariffRefreshLast15Days}")
 	public void setScheduleId(String val) {
 		PortTariffRefreshLast15Days.scheduleId = val;
 	}

	public void runScheduleJob() throws Exception {
		
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
	     String schedularSeqId = null;

		try {
			
			// log for schdeular
			conn = DriverManager.getConnection(db,user,password);
			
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
			psl.setString(2, "PORT COST REFRESH REPORT start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			// end log for schedular
			
			System.out.println("############### port tariff refresh start ####################");
			 
			 List<PortTariffDetailsBean> voyageList = new ArrayList<>();
			 List<PortTariffDetailsBean> voyageList1 = new ArrayList<>();
			
			 voyageList=PortTariffDetailsService.getVoyageCompletedLast15Days();
			 
			 long  totalTimediff=0;
			 
			 for(PortTariffDetailsBean  list:voyageList){
			 
				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				
				String  timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());

				 long start_time =Calendar.getInstance().getTime().getTime(); 
						   
				list.setStartTime(timeStamp);
				
				int departureCountCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DEPARTURE_COUNT, new Object[] { list.getVoyage() }, Integer.class);

				int arrivalCountCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_ARRIVAL_COUNT, new Object[] { list.getVoyage() }, Integer.class);
				
				if(departureCountCheck > 0 && arrivalCountCheck > 0) {
					
				System.out.println(list.getVoyage());
			 
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, list.getVoyage(), list.getVessel(), objlist, false);			
				PortTariffDetailsService.refreshdata(objlist,list.getVessel(),list.getVoyage());
				
				timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				list.setEndTime(timeStamp);
				 
				long end_time =Calendar.getInstance().getTime().getTime(); 
				
				   long time_difference = end_time-start_time;  
			       long hours_difference = (time_difference / (1000*60*60)) % 24; 
			       long minutes_difference = (time_difference / (1000*60)) % 60;   
			       long seconds_difference = (time_difference / 1000)% 60;  
			       
			  	 totalTimediff=	 totalTimediff+time_difference;
			       
			      String diff=hours_difference+" Hrs "+minutes_difference+" Mins "+ seconds_difference +" Secs";
				
				list.setDiff(diff);
				voyageList1.add(list);
				}
			 }
			 
		       long hours_difference = (totalTimediff / (1000*60*60)) % 24; 
		       long minutes_difference = (totalTimediff / (1000*60)) % 60;   
		       long seconds_difference = (totalTimediff / 1000)% 60; 
			 
		       String Totaldiff=hours_difference+" Hrs "+minutes_difference+" Mins "+ seconds_difference +" Secs";
			 
			 
			Boolean success= PortTariffDetailsService.savePortCostRefreshdetails(voyageList1);
			 
			 
			 //end tariff refresh
	
			Email email = new Email();
			
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));

					    	
					    	StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							
							st.append("\n\n\n\n Dear All,<br>");
							st.append("\n\n &nbsp;&nbsp;&nbsp;<br> ");
						
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
													+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>PORT COST REFRESH STATUS REPORT</b></FONT></td></tr>"
													+ "<TR style='background-color: #42A5F5;'>"
												+ "<TD align='center' width='2%' height='22' ><FONT face=Verdana size=2><b>Sl No.</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Start Time</b></font></td>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>End Time</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Time Taken</b></font></TD>"
  									+ "</TR>");
						
			 		    int i=1;
					    for(PortTariffDetailsBean obj:voyageList1) {

						st.append("<TR><TD align='left' style='padding-left: 10px';  width='2%' height='22'> <FONT face=Verdana size=2>"+i+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+obj.getVessel()+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+obj.getVoyage()+
									"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+obj.getStartTime()+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+obj.getEndTime()+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+obj.getDiff()+
 									"</font></TD></TR>");
						
						i++;
						}
					    
					 	st.append("<TR><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2><b></b> " +
								"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2><b></b> " +
								"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2><b></b> " +
								"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2><b></b> " +
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2><b>Total Time Taken</b> " +
								"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+Totaldiff+
									"</font></TD></TR>");
						
						st.append("</table>");
						st.append("\n\n\n\n<br>Thanks,\n\n<br>");
						st.append("\n\n Team - Feeder Support");
						st.append("</body></html>");
						
					    
	                    String from ="appsupport@marsaocean.com";
	                	
	                    String []  to = {"support@paragondynamics.in","sudhakar@paragondynamics.in"};
						
 						
						
						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBodyHtml(st.toString());
						email.setSubject("PORT COST REFRESH REPORT - "+df.format(dateobj));
			            
			            
			            // log for schedule
			      
						 
						 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
							psl.setString(1, scheduleId);
							psl.setString(2, "PORT COST REFRESH REPORT end");
							psl.setString(3, schedularSeqId);
							psl.setString(4, ip);
							psl.execute();
							
							psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
							psl.setString(1, scheduleId);
							psl.execute();
							conn.close();
							String msg ="Success";
							schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			            
			            // end log for schedule
							
						sendMail(email, "");
			            
			        	System.out.println("############### port tariff refresh end #####################");
			
						
			 			
			} catch (Exception e) {
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
				throw e;
			}finally {
				if (conn != null)
					try {
						conn.close();
					} catch (SQLException e) {
						e.printStackTrace();
						schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
					}
			}
}









}
