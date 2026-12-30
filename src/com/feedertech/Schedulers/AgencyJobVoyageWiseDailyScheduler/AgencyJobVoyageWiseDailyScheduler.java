package com.feedertech.Schedulers.AgencyJobVoyageWiseDailyScheduler;

import java.io.File;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.Schedulers.SchedularSummary;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("AgencyJobVoyageWiseDailyScheduler")
public class AgencyJobVoyageWiseDailyScheduler extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	
	@Value("${scheduler.AgencyJobVoyageWiseDailyScheduler}")
	public void setScheduleId(String val) {
		AgencyJobVoyageWiseDailyScheduler.scheduleId = val;
	}
	
	
	@Async
	public void runScheduleJob() throws Exception {
		Connection conn = null;
	    String db = ConfigurationProps.DBConnection;
	    String user = ConfigurationProps.DBuserName;
	    String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

		try {
				System.out.println("AgencyJobVoyageWiseDailyScheduler ####START####");
				//conn = jdbcTemplate.getDataSource().getConnection();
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
				psl.setString(2, "AgencyJobVoyageWiseDailyScheduler scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
			    StringBuffer st = new StringBuffer();
				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();


				Email email = new Email();

				st.append("Agency Job Voyage Wise Daily Scheduler Alert \n\n");

				st.append("<html><body>");
				
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "</b></FONT></td></tr></TABLE><br> ");
				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<tr style='background-color: #4ed7b1c4;'>"
							+ "<td align='center' height='22' colspan = '8'><FONT style='color:white;' face=Verdana size=2><b> Agency Job Voyage Wise Schedule </b></FONT></td>"
							+ "</tr>"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ROTATION NO</b></font></TD>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>From Port</b></font></TD>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>To Port</b></font></td>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETA</b></font></TD>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETB</b></font></TD>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
							+ "<TD style='background-color: #4ed7b1c4;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>JOB TYPE</b></font></TD>"
							+ "</TR>");

 			//String finalquery = " with jt as (select 'PORT HUSBANDRY' as jobType union select 'CARGO RELATED'), src as (select jobType, voyage_id as voyageNo,rotation_no rotationNo,port_sequence portSeq,concat(port_sequence,'-',from_port_id) fromPort, null_or_empty(to_port_id,'') toPort,eta, eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') as etb, eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') + (stay_hrs * interval '1 hour') +(stay_min * interval '1 minute')  etd,'Pending' as status from voyage_port,jt where eta ::date between now()::date and now()::date + 4 and from_port_id like 'JEA%' and (jobType,voyage_id, port_sequence,from_port_id) not in ( select job_type,voyage_id,port_sequence,port_id from agency_job_voyagewise_hdr) ) select * from src   order by eta , 2,1 ";
 			String finalquery = " with jt as (select 'PORT HUSBANDRY' as jobType union select 'CARGO RELATED'), src as (select jobType, voyage_id as voyageNo,rotation_no rotationNo,port_sequence portSeq,concat(port_sequence,'-',from_port_id) fromPort, coalesce(to_port_id,'') toPort, eta, eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') as etb, eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') + (stay_hrs * interval '1 hour') +(stay_min * interval '1 minute')  etd, (select (eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') + (stay_hrs * interval '1 hour') +(stay_min * interval '1 minute')) as etd1 from voyage_port where voyage_port.voyage_id=vp.voyage_id and from_port_id like 'JEA%' order by port_sequence desc limit 1), 'Pending' as status  from voyage_port vp,jt where eta ::date between now()::date and now()::date + 4 and from_port_id like 'JEA%' and (jobType,voyage_id, port_sequence,from_port_id) not in (select job_type,voyage_id,port_sequence,port_id from agency_job_voyagewise_hdr) and voyage_id in (select voyage_id from voyage where third_party='S') and (from_port_id,voyage_id,port_sequence) in (WITH voy AS (SELECT from_port_id, voyage_id, port_sequence, row_number() OVER(PARTITION BY voyage_id ORDER BY port_sequence ASC) AS rn FROM   voyage_port  where eta ::date between now()::date and now()::date + 4 and from_port_id like 'JEA%' and voyage_id in (select voyage_id from voyage where third_party='S') order by voyage_id ) SELECT from_port_id, voyage_id, port_sequence FROM voy WHERE  rn = 1) union  select job_type as jobType, hdr.voyage_id as voyageNo,hdr.rotation_no rotationNo,hdr.port_sequence portSeq,concat(hdr.port_sequence,port_id) as fromPort, '' as toPort ,eta, eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') as etb, eta + (berth_hour * interval '1 hour')+ (berth_min * interval '1 minute') + (stay_hrs * interval '1 hour') +(stay_min * interval '1 minute')  etd,null as etd1,status from agency_job_voyagewise_hdr hdr ,voyage_port vp where hdr.voyage_id = vp.voyage_id and from_port_id = port_id and hdr.port_sequence = vp.port_sequence) select * from src order by eta, 2,1 ";
			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			ResultSet rs3 = pst3.executeQuery();
			
			boolean flag=false;
			

			while (rs3.next()) {
			st.append("<TR>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(5)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(6)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(7)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(8)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(9)+"</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+"</font></TD>"
					+ "</TR>");
					flag=true;
			}

			st.append("</table><BR>");
			
			
			
			st.append("</body></html>");
			System.out.println("Row count is flag:"+flag);

			st.append("\n\n\n\nThanks,");
			st.append("\n\n Team - marsashipping");

 			rs3.close();
 			pst3.close();

 			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

 			String from = "appsupport@marsaocean.com"; 			
 			
 			String[] to = {"vijay@paragondynamics.in"};
 			String[] ccMail = {"appsupport@marsaocean.com"};
		
			String[] bccMail = { "support@paragondynamics.in" };
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(ccMail);
			email.setBccEmailAddress(bccMail);
			email.setBodyHtml(st.toString());
			email.setSubject("Agency Job Voyage Wise Daily Scheduler Alert : "+date);
		    if(flag){
		    	//sendMail(email, path + filename);
		    	sendMail(email, "");
		    }

				String finalstring="";
				for (int i = 0; i<to.length; i++) {
					finalstring += to[i]+",";
				}
				finalstring = finalstring.substring(0,finalstring.length()-1);
				System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

		  		String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) values (?,?,?,?,now()) ";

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
				psl.setString(2, "AgencyJobVoyageWiseDailyScheduler scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
					
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
					
				System.out.println("AgencyJobVoyageWiseDailyScheduler ####COMPLETED####");
			} catch (Exception e) {
				System.out.println("AgencyJobVoyageWiseDailyScheduler ####ERROR####");
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

				e.printStackTrace();
				throw e;
			}finally{
				conn.close();
			}
}

}