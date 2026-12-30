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


@Component("ClaimPendingFor2ndLevel")
public class ClaimPendingApprovalFor2ndLevel extends MailUtility{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.ClaimPendingFor2ndLevel}")
	public void setScheduleId(String val) {
		ClaimPendingApprovalFor2ndLevel.scheduleId = val;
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
			psl.setString(2, "Claim Pending Approval for 2nd Level scheduler Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			PreparedStatement pst3 = null;
		    ResultSet rs3 = null;
			Email email = new Email();
			
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));
				
			boolean flag=false;
			System.out.println("Row count is flag:"+flag);
			
					    	StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							
							st.append("\n\n\n\n Dear All,<br>");
							st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the Claim Pending for Approval :-<br><br><br><br> ");
						
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
													+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>Claim Pending for Level-2 Approval.</b></FONT></td></tr>"
													+ "<TR style='background-color: #42A5F5;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim No.</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent</b></font></TD>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested by</b></font></td>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Level-1 Approver</b></font></td>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested Date</b></font></td>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Department</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim Reasons</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Nature of Expenses Reasons</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Currency</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Exchange Rate</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Tc Amount</b></font></TD>"
 												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Bc Amount</b></font></TD>"
  									+ "</TR>");


 					    	
					    	String	 finalquery="with aaa as (  \n" + 
					    			"		select agent_correction_id,claim_id,agent,vendor,apprej_level1_created_by,agent_claim_id,department, vessel,voyage,approved_by_l2 as approverLevel2,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,status,created_on,level1_approval,to_char(apprej_level1_created_date::date,'DD/MM/YYYY') as levelOneapprovalCreatedDate\n" + 
					    			"		from agent_correction ac   \n" + 
					    			"		where ac.status='Pending' and ac.level1_approval='Level One Approved' and level2_approval='Pending' and now()::date >= apprej_level1_created_date::date+2 order by ac.claim_id desc  \n" + 
					    			"		)  \n" + 
					    			"		select agent_correction_id,claim_id,vm.vendor_name  as agent, em1.emp_name as RequestBy,em.emp_name as level1Approver,agent_claim_id,dm.dept_name as department, vessel,voyage,approverLevel2,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,levelOneapprovalCreatedDate from aaa a   \n" + 
					    			"		inner join employee_master em on a.apprej_level1_created_by=em.emp_id  \n" + 
					    			"		inner join employee_master em1 on a.agent=em1.emp_id  \n" + 
					    			"		inner join department_master dm on a.department=dm.dept_code  \n" + 
					    			"		inner join vendor_master vm on a.vendor=vm.vendor_code  \n" + 
					    			"		where 1=1 order by claim_id ";
					    	
						     pst3 = conn.prepareStatement(finalquery);
						     rs3 = pst3.executeQuery();
						    
						
						while (rs3.next()) {

						st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> "
								+ "<FONT face=Verdana size=2>"+rs3.getString("claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent_claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("RequestBy")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("level1Approver")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("levelOneapprovalCreatedDate")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("department")+
									"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("vessel")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("voyage")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("claim_reason")+
									"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("nature_of_expenses")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("currency")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("exchange_rate")+
									"</font></TD><TD align='right' style='padding-right: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("tc_amount")+
									"</font></TD><TD align='right' style='padding-right: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("bc_amount")+
 									"</font></TD></TR>");
						flag=true;
						}

						st.append("</table>");
						st.append("\n\n\n\nThanks,\n\n<br>");
						st.append("\n\n Team - Feeder Support");
						st.append("</body></html>");
						System.out.println("Row count is flag:"+flag);

						rs3.close();
			 			pst3.close();
			 			
		 			
						String from ="appsupport@marsaocean.com";
						String [] to = {"appsupport@marsaocean.com"};
 
						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
 						email.setBodyHtml(st.toString());
						email.setSubject("Reminder: MARSALINER Claim Pending for 2nd Level Approval   - "+df.format(dateobj));
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
						email.setBccEmailAddress(bccMail);
						 
						System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+to);
						
						if(flag) {
			            sendMail(email, "");
						}


		  			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
					" values (?,?,?,?,now()) ";

		  			
		  			
		 			
					 PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
					 pstInsert.setString(1, email.getSubject());
					 pstInsert.setString(2, email.getFromEmailAddress());
				     pstInsert.setString(3, to.toString());
					 pstInsert.setString(4, "N");
					 int affectedRows = pstInsert.executeUpdate();
					 System.out.println(affectedRows + " row(s) affected !!");
					 pstInsert.close();
	
			 			
					 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
						psl.setString(1, scheduleId);
						psl.setString(2, "Claim Pending Approval for 2nd Level  scheduler end");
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
