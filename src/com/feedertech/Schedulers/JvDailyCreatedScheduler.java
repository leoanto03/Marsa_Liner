package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;


@Component("JVDailyCreated")
public class JvDailyCreatedScheduler extends MailUtility{
	


	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.JVDailyCreatedScehdule}")
	public void setScheduleId(String val) {
		JvDailyCreatedScheduler.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			
			Class.forName("org.postgresql.Driver");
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
			psl.setString(2, "MJVPR Daily Created scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			Email email = new Email();
			
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));
				
			boolean flag=false, flag1 = false;
			System.out.println("Row count is flag:"+flag);

			StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							
							st.append("\n\n\n\n Dear All,<br>");
							st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the estimate approved journal voucher details.,<br><br><br><br> ");
						
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
													+ "<tr style='background-color: yellow;'><td align='center' height='22' colspan = '8'><FONT face=Verdana size=2><b>Approved Estimate JVPR Details.</b></FONT></td></tr>"
													+ "<TR style='background-color: yellow;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL NO.</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>JOURNAL DATE</b></font></TD>"
												+ "<TD align='center' width='25%' height='22' ><FONT face=Verdana size=2><b>JOURNAL NARRATION</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></td>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>PORT</b></font></TD>"
 												+ "</TR>");



				String	 finalquery="select a.journal_no as journal_no,to_char(journal_date,'DD/MM/YYYY') as journal_date,b.journal_narration as journal_narration,journal_voyage,concat(b.port_sequence,'-',COALESCE(b.port,'') ) as port,sum(journal_creditusd) as amount from journalvoucher_hdr a inner join journalvoucher_dtl b on a.journal_no=b.journal_no where a.journal_no like '%MJVPR%' and journal_created_dt::date =now()::date - 1 and a.journal_narration like 'Auto Approved Estimate%' group by a.journal_no,journal_date,b.journal_narration,journal_voyage,port,port_sequence order by a.journal_no ";
				

					    PreparedStatement pst3 = conn.prepareStatement(finalquery);
					    ResultSet rs3 = pst3.executeQuery();

						flag=false;
						
						while (rs3.next()) {

						st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("journal_no")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("journal_date")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='25%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("journal_narration")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("journal_voyage")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("port")+
									"</font></TD></TR>");
									flag=true;
						}
						
						if(!flag) {
							
							st.append("<tr>");
							st.append("<TD align='center'  width='100%' height='22' colspan = '8'  > <FONT face=Verdana size=2 color='Red'>No Records Found!</font></TD>");
							st.append("</tr>");
						
						}
						
						st.append("</table>");
						
						
						
						//Un Approved loading details......................................
						
						st.append("<br><br><br>");
						
						st.append("&nbsp;&nbsp;&nbsp; Estimate not approved loading details ... <br><br> ");
						
						st.append(
							"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
								+ "</b></FONT></td></tr></TABLE><br> ");
		 			st.append(
										"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
												+ "<tr style='background-color: yellow;'><td align='center' height='22' colspan = '8'><FONT face=Verdana size=2><b>Not Approved Loading Details.</b></FONT></td></tr>"
												+ "<TR style='background-color: yellow;'>"
											+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
											+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
											+ "<TD align='center' width='25%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
											+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>LOADING NO</b></font></td>"
												+ "</TR>");



		 			String	 finalqueryy="select pq.voyage_id, pq.pol,pq.pod,pq.loading_id from pq_estimate_missed_charges pq inner join loading_summary lo on pq.loading_id = lo.loading_id where approved_dt ::date = now()::date ";
			

				    PreparedStatement pst33 = conn.prepareStatement(finalqueryy);
				    ResultSet rs33 = pst33.executeQuery();

					flag1=false;
					
					while (rs3.next()) {

					st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("voyage_id")+
							"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("pol")+
							"</font></TD><TD align='left' style='padding-left: 10px'; width='25%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("pod")+
								"</font></TD><TD align='left' style='padding-left: 10px';  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("loading_id")+
								"</font></TD></TR>");
								flag1=true;
					}
					
					if(!flag1) {
						
						st.append("<tr>");
						st.append("<TD align='center'  width='100%' height='22' colspan = '8'  > <FONT face=Verdana size=2 color='Red'>No Records Found!</font></TD>");
						st.append("</tr>");
					
					}
					
					st.append("</table>");

//Un Approved Loading Details .....................................................						
						
						
						
						st.append("\n\n\n\nThanks,\n\n<br>");
						st.append("\n\n Team - Feeder Support");
						st.append("</body></html>");
						System.out.println("Row count is flag:"+flag);

			 			rs3.close();
			 			pst3.close();
			 			
		 			
						String from ="appsupport@marsaocean.com";
						String[] to = {"appsupport@marsaocean.com"};
 
						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBodyHtml(st.toString());
						email.setSubject("MARSALINER Automated JVPR List - "+df.format(dateobj));
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
						email.setBccEmailAddress(bccMail);
						 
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
						psl.setString(2, "MJVPR Daily Created   scheduler end");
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
