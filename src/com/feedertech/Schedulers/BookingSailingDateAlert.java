package com.feedertech.Schedulers;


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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("BookingSailingDateAlert")
public class BookingSailingDateAlert extends MailUtility{

	private static String scheduleId;
	@Value("${scheduler.BookingSailingDateAlert}")
	public void setScheduleId(String val) {
		BookingSailingDateAlert.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	

	@Autowired
	SchedularSummary schedularSummary;
	
public void runScheduleJob() throws Exception {
		Connection conn = null;
		StringBuffer st = new StringBuffer();
		StringBuffer st1 = new StringBuffer();
		
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;
		try {

			 String probFile = ConfigurationProps.exportFilesPath;

			/*Properties prop = new Properties();
			InputStream input = new FileInputStream(probFile);
			prop.load(input);*/

			/*String dbUrl = prop.getProperty("database");
			String dbUname = prop.getProperty("dbuser");
			String dbPwd = prop.getProperty("dbpassword");*/


			Class.forName("org.postgresql.Driver");
//			conn = DriverManager.getConnection(dbUrl, dbUname, dbDecPwd);

			conn = DriverManager.getConnection(db,user,password);

			//conn = jdbcTemplate.getDataSource().getConnection();
			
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
			psl.setString(2, "Booking Sailing Date Alert scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy')  ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();


				Email email = new Email();
				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE NO</b></font></TD>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOK DTL ID</b></font></TD>"											
						            + "</TR>");

			
			String finalquery = ""
					+ "with V as ( select vessel_id ,sector_name, created_date,sch_end_date, voyage_id, lead(voyage_id) OVER (partition by vessel_id ORDER BY created_date ASC ) as next_voy from voyage inner join sector_master on sector_id=sector_code where created_date>=to_date('01/01/2020','dd/mm/yyyy') "
					+ ") ,OV as ( select voyage_id voyage_no,sector_name, to_char(created_date,'dd/mm/yyyy hh24:mi') as created_date, 'Voyage Open' voyage_status, to_char(sch_end_date,'dd/mm/yyyy hh24:mi') sch_end_date from V where voyage_id not in (select voyage_no from actual_voyage_time) and (next_voy not in (select voyage_id from vessel_arrival_hdr where port_sequence::int = 1) or next_voy is null or next_voy='') "
					+ ") , B as ( "
					+ " select distinct book_dtl_id,voyage_no,pol,polseq, 'booking done' booking_status,get_sailing_date(voyage_no,pol,polseq::text) sailDate from booking_request_header inner join booking_request_detail using (book_req_id) where voyage_no in(select voyage_id from voyage where created_date>=to_date('01/01/2020','dd/mm/yyyy'))) , TDR as ( "
					+ " select distinct book_dtl_id,voyage_id,pol,port_sequence from loading_summary where approved_by is not null)"
					+ " select book_dtl_id,sector_name,voyage_no,pol,polseq::int as seq,booking_status,created_date,voyage_status, 'No TDR' tdr_status,sch_end_date,sailDate from B left join OV using (voyage_no) where (now()-interval'1 day' )::date =sailDate::date and voyage_status is not null and (book_dtl_id) not in (select book_dtl_id from TDR) order by voyage_no,pol,polseq::int "; 

			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			ResultSet rs3 = pst3.executeQuery();

			 boolean flag=false;
			while (rs3.next()) {
				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("sector_name")
		         		+	"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("voyage_no")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("pol")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("sailDate")
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs3.getString("book_dtl_id") 
						+ "</font></TD></TR>");
				flag = true;
			}
			st.append("</table></body></html>");
			System.out.println("Row count is flag:"+flag);


 			rs3.close();
 			pst3.close();

			String from ="appsupport@marsaocean.com";
			String[] to = { "support@paragondynamics.in"};


			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("Booking Sailing Date Alert (MARSALINER)");
			if(flag)
			{
			sendMail(email, "");
		}
			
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
			psl.setString(2, "Booking Sailing Date Alert end");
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