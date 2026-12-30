package com.feedertech.Schedulers;


import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("GLWithVoyagewithoutSector")
public class GLWithVoyagewithoutSector  extends MailUtility {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.GLWithVoyage.withoutSector}")
	public void setScheduleId(String val) {
		GLWithVoyagewithoutSector.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;
		try {

			System.out.println("GLWithVoyagewithoutSector####Start####");
			 Class.forName("org.postgresql.Driver");
			 //conn = jdbcTemplate.getDataSource().getConnection();
			 conn = DriverManager.getConnection(db,user,password);
			 
				// -- Run Scheduler Only when it is on
				
				PreparedStatement checkIsSchedulerOn = conn.prepareStatement(SchedulerQueryUtil.IS_SCHEDULER_ON);
				checkIsSchedulerOn.setString(1,scheduleId);
				ResultSet schedulerCheckResultSet = checkIsSchedulerOn.executeQuery();
				boolean isSchedulerOn = false;
				if(schedulerCheckResultSet.next()) {
					isSchedulerOn = schedulerCheckResultSet.getBoolean(1);
				}
				if(!isSchedulerOn) {
					return;
				}
				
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
				psl.setString(2, "GLWithVoyagewithoutSector scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
			 String currentDate ="";
			 PreparedStatement ps  = conn.prepareStatement("select to_char(current_date,'dd/mm/yyyy') as date ");
			ResultSet rs = ps .executeQuery();
			while (rs.next()) {
				currentDate = rs.getString("date");
			}
			rs.close();
			ps.close();

			String query = " set datestyle to DMY ";
						Statement
						stq = conn.createStatement();
						stq.executeUpdate(query);
			stq.close();


			PreparedStatement ps1  = conn.prepareStatement("select ledger_no, ledger_dt ,transno,accounthead,sl_no,sub_account_code,voy, sec,company_code from gl_vsl_voy_missing() order by ledger_dt::date desc");

				//"select ledger_no,to_char(ledger_dt,'dd/mm/yyyy') as ledger_dt,Particulars,account_head,sl_no,sub_account_code,voyage_code, "
			//		+ " sector_code from general_ledger where length(voyage_code)>0 and sector_code is null and voyage_code in (select voyage_id from voyage) order by Particulars");
			ResultSet rs1 = ps1 .executeQuery();

			Email email = new Email();

			StringBuffer st = new StringBuffer();
			st.append("<html><body>");
			st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ " GL With Voyage without Sector     </b></FONT></td></tr></TABLE><br> ");
			st.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: green;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>LEDGER_NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>LEDGER_DT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>PARTCULARS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>ACCOUNT_HEAD</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>SL_NO</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>SUB_ACCOUNT_CODE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>VOYAGE_CODE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2 style='color: white;'><b>SECTOR_CODE</b></font></TD>"
							+ "</TR>");


			while (rs1.next()) {

				st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(1)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(2)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(3)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(4)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(5)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkEmptyString(rs1.getString(6))
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ rs1.getString(7)
						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
						+ checkEmptyString(rs1.getString(8))
						+ "</font></TD></TR>");

			}


			rs1.close();
			ps1.close();
			

			String from = "appsupport@marsaocean.com";
		 	   String toIds  = "support@paragondynamics.in,sgopes@gmail.com";
		 	  // String toIds  = "appsupport@marsaocean.com";

		 	 //String[] bcc = separtormailIds("sgopes@gmail.com");

		 	 String[] to = separtormailIds(toIds);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				//email.setBccEmailAddress(bcc);
				email.setSubject(" GL With Voyage without Sector (MARSALINER)" +currentDate  );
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
				psl.setString(2, "GLWithVoyagewithoutSector scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			 
				System.out.println("GLWithVoyagewithoutSector####COMPLETED####");
		}catch(Exception e){
			System.out.println("GLWithVoyagewithoutSector####ERROR####");
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			e.printStackTrace();
		}finally{
			conn.close();
		}

}

	public static String checkEmptyString(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("") ) {
			return "";
		} else {
			return s1;
		}
	}

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

}