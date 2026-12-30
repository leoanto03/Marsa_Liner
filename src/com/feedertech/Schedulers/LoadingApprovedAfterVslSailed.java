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

@Component("LoadingApprovedAfterVslSailed")
public class LoadingApprovedAfterVslSailed  extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.LoadingApproved.AfterVslSailed}")
	public void setScheduleId(String val) {
		LoadingApprovedAfterVslSailed.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		String schedularSeqId = null;

		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		
		try {
			System.out.println("LoadingApprovedAfterVslSailed ####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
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
			psl.setString(2, "Loading Approved After Vessel Sailed scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			String date = "";
			   PreparedStatement ps  = conn.prepareStatement("select to_char(current_date,'dd/mm/yyyy') ");
			ResultSet rs = ps .executeQuery();
			while (rs.next()) {
				date = rs.getString(1);
			}
			rs.close();
			ps.close();

			String query =" select distinct voyage_id,POL,to_char(sailing_dt,'dd/mm/yyyy') as sailing_dt,to_char(approved_dt,'dd/mm/yyyy') as approved_dt, "
					+ "age(approved_dt::date,sailing_dt::date) as  Time_Taken  from loading_summary  where voyage_id in (select voyage_id from voyage where sector_id in "
					+ " (select sector_code from sector_master where sec_company_code ='C0001'))  and current_date-to_date(to_char(sailing_dt, 'YYYY-MM-DD'), 'YYYY-MM-DD') <= 10 "
					+ "and DATE_PART('day', approved_dt - sailing_dt)>=4 order by  age(approved_dt::date,sailing_dt::date) desc " ;

			PreparedStatement ps1  = conn.prepareStatement(query);
			ResultSet rs1 = ps1 .executeQuery();

			Email email = new Email();

			StringBuffer st = new StringBuffer();
			st.append("<html><body>");
			st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "Loading Approved After Vessel Sailed  </b></FONT></td></tr></TABLE><br> ");

			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: green;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>VOYAGE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>POL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>TIME DIFF</b></font></TD>"
							+ "</TR>");



			while (rs1.next()) {

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(5)
						+ "</font></TD></TR>");


			}


			rs1.close();
			ps1.close();


			String from = "appsupport@marsaocean.com";
			String[] to = {"marsafeeders@gmail.com","sgopes@gmail.com"};
 
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("Loading Approved After Vessel Sailed - " +date);
				email.setBodyHtml(st.toString());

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
				psl.setString(2, "Loading Approved After Vessel Sailed scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
				System.out.println("LoadingApprovedAfterVslSailed####COMPLETED####");
		}catch(Exception e){
			System.out.println("LoadingApprovedAfterVslSailed####ERROR####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

		}finally{
			conn.close();
		}
		
}


}
