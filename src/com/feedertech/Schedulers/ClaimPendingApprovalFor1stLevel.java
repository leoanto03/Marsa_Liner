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



@Component("ClaimPendingFor1stLevel")
public class ClaimPendingApprovalFor1stLevel extends MailUtility {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.ClaimPendingFor1stLevel}")
	public void setScheduleId(String val) {
		ClaimPendingApprovalFor1stLevel.scheduleId = val;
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
			psl.setString(2, "Claim Pending Approval for 1st Level scheduler Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			PreparedStatement pst3 = null;
		    ResultSet rs3 = null;
			Email email = new Email();
			
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));
			
			//Pending more than 60 days...				
			String mailidQuery60 ="select  distinct emp_name , approved_by,department,upper(dept_name) as departmentname from agent_correction ac , employee_master em, department_master dm where department = dept_code and em.email_id = ac.approved_by and ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+60 order by approved_by";

			PreparedStatement pst260 = conn.prepareStatement(mailidQuery60);
		    ResultSet rs260 = pst260.executeQuery();

					    
					    while (rs260.next()) {
					    	
					    	StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							
							st.append("\n\n\n\n Dear "+ rs260.getString("emp_name") +",<br>");
							st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the Claim Pending for Approval :-<br><br><br><br> ");
						
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
													+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>Claim Pending for Level-1 Approval.</b></FONT></td></tr>"
													+ "<TR style='background-color: #42A5F5;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim No.</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent</b></font></TD>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested by</b></font></td>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested Date</b></font></TD>"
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



					    	 
					    	String[] to = { };
					    	
					    	String	 finalquery=" with a as ( \n" + 
					    			"	select agent_correction_id,claim_id,vendor,agent,agent_claim_id,department, vessel,voyage,COALESCE(port_code,'') as port_code,approved_by as approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,status,created_on,level1_approval,to_char(created_on::date,'DD/MM/YYYY') as createdDate\n" + 
					    			"	from agent_correction ac  \n" + 
					    			"	where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+60 order by ac.claim_id desc  \n" + 
					    			"	) \n" + 
					    			"	select agent_correction_id,claim_id,vm.vendor_name as agent,em.emp_name as RequestBy,agent_claim_id,dm.dept_name as department, vessel,voyage,port_code,approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,createdDate  from a  \n" + 
					    			"	inner join employee_master em on a.agent=em.emp_id  \n" + 
					    			"	inner join department_master dm on a.department=dm.dept_code  \n" + 
					    			"	inner join vendor_master vm on a.vendor=vm.vendor_code where 1=1 and department = '"+rs260.getString("department")+"' and approver like '%"+rs260.getString("approved_by")+"%'  \n" + 
					    			"	order by claim_id,approver ";
					    	String toNew = "";
					    		toNew = rs260.getString("approved_by");
					    	/*}*/
					    	to = toNew.split(",");
							System.out.println("INSIDE LOOP===> TO:  "+rs260.getString("approved_by"));
							
						     pst3 = conn.prepareStatement(finalquery);
						     rs3 = pst3.executeQuery();
						
						while (rs3.next()) {

						st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> "
								+ "<FONT face=Verdana size=2>"+rs3.getString("claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent_claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("RequestBy")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("createdDate")+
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
						}
						
						rs3.close();
			 			pst3.close();
						
						
						st.append("</table>");
						st.append("\n\n\n\nThanks,\n\n<br>");
						st.append("\n\n Team - Feeder Support");
						st.append("</body></html>");
						
						String from ="appsupport@marsaocean.com";
						
						String [] cc = {"appsupport@marsaocean.com"};
						
						if(rs260.getString("departmentname").equalsIgnoreCase("ACCOUNTS")){
							
							cc = new String[] {"appsupport@marsaocean.com"};
							
						}else if(rs260.getString("departmentname").equalsIgnoreCase("OPERATION")){
							
							cc = new String[] {"appsupport@marsaocean.com","support@paragondynamics.in"};
							
						}else if(rs260.getString("departmentname").equalsIgnoreCase("COMMERCIAL")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs260.getString("departmentname").equalsIgnoreCase("TRADE")){
							
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs260.getString("departmentname").equalsIgnoreCase("MIS")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else{
							
							cc = new String[] {"appsupport@marsaocean.com"};
						} 

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setCcEmailAddress(cc);
						email.setBodyHtml(st.toString());
						email.setSubject("Reminder: MARSALINER Claim Pending for 1st Level Approval after 2 month - "+df.format(dateobj));
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
						email.setBccEmailAddress(bccMail);
						 
						System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+rs260.getString("approved_by"));

			            sendMail(email, "");
			            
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
					 
		}
					    rs260.close();
			 			pst260.close();
			
			
			//Pending more than 30 days...				
			String mailidQuery30 ="select  distinct emp_name , approved_by,department,upper(dept_name) as departmentname from agent_correction ac , employee_master em, department_master dm where department = dept_code and em.email_id = ac.approved_by and ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+30 and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+60) order by approved_by";

			PreparedStatement pst230 = conn.prepareStatement(mailidQuery30);
		    ResultSet rs230 = pst230.executeQuery();

					    
					    while (rs230.next()) {
					    	
					    	StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							
							st.append("\n\n\n\n Dear "+ rs230.getString("emp_name") +",<br>");
							st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the Claim Pending for Approval :-<br><br><br><br> ");
						
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
													+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>Claim Pending for Level-1 Approval.</b></FONT></td></tr>"
													+ "<TR style='background-color: #42A5F5;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim No.</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent</b></font></TD>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested by</b></font></td>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested Date</b></font></TD>"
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



					    	 
					    	String[] to = { };
					    	
					    	String	 finalquery=" with a as ( \n" + 
					    			"	select agent_correction_id,claim_id,vendor,agent,agent_claim_id,department, vessel,voyage,COALESCE(port_code,'') as port_code,approved_by as approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,status,created_on,level1_approval,to_char(created_on::date,'DD/MM/YYYY') as createdDate\n" + 
					    			"	from agent_correction ac  \n" + 
					    			"	where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+30 and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+60) order by ac.claim_id desc  \n" + 
					    			"	) \n" + 
					    			"	select agent_correction_id,claim_id,vm.vendor_name as agent,em.emp_name as RequestBy,agent_claim_id,dm.dept_name as department, vessel,voyage,port_code,approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,createdDate  from a  \n" + 
					    			"	inner join employee_master em on a.agent=em.emp_id  \n" + 
					    			"	inner join department_master dm on a.department=dm.dept_code  \n" + 
					    			"	inner join vendor_master vm on a.vendor=vm.vendor_code where 1=1 and department = '"+rs230.getString("department")+"' and approver like '%"+rs230.getString("approved_by")+"%'  \n" + 
					    			"	order by claim_id,approver ";
					    	String toNew = "";
					 
					    		toNew = rs230.getString("approved_by");
					    	/*}*/
					    	to = toNew.split(",");
							System.out.println("INSIDE LOOP===> TO:  "+rs230.getString("approved_by"));
							
						     pst3 = conn.prepareStatement(finalquery);
						     rs3 = pst3.executeQuery();
						
						while (rs3.next()) {

						st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> "
								+ "<FONT face=Verdana size=2>"+rs3.getString("claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent_claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("RequestBy")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("createdDate")+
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
						}
						
						rs3.close();
			 			pst3.close();
						
						
						st.append("</table>");
						st.append("\n\n\n\nThanks,\n\n<br>");
						st.append("\n\n Team - Feeder Support");
						st.append("</body></html>");
						
						String from ="appsupport@marsaocean.com";
						
						String [] cc = {"appsupport@marsaocean.com"};
						
						if(rs230.getString("departmentname").equalsIgnoreCase("ACCOUNTS")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs230.getString("departmentname").equalsIgnoreCase("OPERATION")){
							
//						
							cc = new String[] {"appsupport@marsaocean.com","appsupport@marsaocean.com","support@paragondynamics.in"};
							
						}else if(rs230.getString("departmentname").equalsIgnoreCase("COMMERCIAL")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs230.getString("departmentname").equalsIgnoreCase("TRADE")){
							
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs230.getString("departmentname").equalsIgnoreCase("MIS")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else{
							
							cc = new String[] {"appsupport@marsaocean.com"};
						} 

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setCcEmailAddress(cc);
						email.setBodyHtml(st.toString());
						email.setSubject("Reminder: MARSALINER Claim Pending for 1st Level Approval after 1 month - "+df.format(dateobj));
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
						email.setBccEmailAddress(bccMail);
						 
						System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+rs230.getString("approved_by"));

			            sendMail(email, "");
			            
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
					 
		}
					    rs230.close();
			 			pst230.close();
				
			//Pending more than 15 days...				
			String mailidQuery ="select  distinct emp_name , approved_by,department,upper(dept_name) as departmentname from agent_correction ac , employee_master em, department_master dm where department = dept_code and em.email_id = ac.approved_by and ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+15 and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+30) order by approved_by";

			PreparedStatement pst2 = conn.prepareStatement(mailidQuery);
		    ResultSet rs2 = pst2.executeQuery();

					    
					    while (rs2.next()) {
					    	
					    	StringBuffer st = new StringBuffer();

							st.append("<html><body>");
							
							st.append("\n\n\n\n Dear "+ rs2.getString("emp_name") +",<br>");
							st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the Claim Pending for Approval :-<br><br><br><br> ");
						
							st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
									+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
									+ "</b></FONT></td></tr></TABLE><br> ");
			 			st.append(
											"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
													+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>Claim Pending for Level-1 Approval.</b></FONT></td></tr>"
													+ "<TR style='background-color: #42A5F5;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim No.</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent</b></font></TD>"
												+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested by</b></font></td>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested Date</b></font></TD>"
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



					    	 
					    	String[] to = { };
					    	
					    	String	 finalquery=" with a as ( \n" + 
					    			"	select agent_correction_id,claim_id,vendor,agent,agent_claim_id,department, vessel,voyage,COALESCE(port_code,'') as port_code,approved_by as approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,status,created_on,level1_approval,to_char(created_on::date,'DD/MM/YYYY') as createdDate\n" + 
					    			"	from agent_correction ac  \n" + 
					    			"	where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+15 and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+30) order by ac.claim_id desc  \n" + 
					    			"	) \n" + 
					    			"	select agent_correction_id,claim_id,vm.vendor_name as agent,em.emp_name as RequestBy,agent_claim_id,dm.dept_name as department, vessel,voyage,port_code,approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,createdDate  from a  \n" + 
					    			"	inner join employee_master em on a.agent=em.emp_id  \n" + 
					    			"	inner join department_master dm on a.department=dm.dept_code  \n" + 
					    			"	inner join vendor_master vm on a.vendor=vm.vendor_code where 1=1 and department = '"+rs2.getString("department")+"' and approver like '%"+rs2.getString("approved_by")+"%'  \n" + 
					    			"	order by claim_id,approver ";
					    	String toNew = "";
					  
					    		toNew = rs2.getString("approved_by");
					    	/*}*/
					    	to = toNew.split(",");
							System.out.println("INSIDE LOOP===> TO:  "+rs2.getString("approved_by"));
							
						     pst3 = conn.prepareStatement(finalquery);
						     rs3 = pst3.executeQuery();
						
						while (rs3.next()) {

						st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> "
								+ "<FONT face=Verdana size=2>"+rs3.getString("claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent_claim_id")+
								"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("RequestBy")+
									"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("createdDate")+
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
						}
						
						rs3.close();
			 			pst3.close();
						
						
						st.append("</table>");
						st.append("\n\n\n\nThanks,\n\n<br>");
						st.append("\n\n Team - Feeder Support");
						st.append("</body></html>");
						
						String from ="appsupport@marsaocean.com";
						
						String [] cc = {"appsupport@marsaocean.com"};
						
						if(rs2.getString("departmentname").equalsIgnoreCase("ACCOUNTS")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs2.getString("departmentname").equalsIgnoreCase("OPERATION")){
							

							cc = new String[] {"appsupport@marsaocean.com","appsupport@marsaocean.com","support@paragondynamics.in"};
							
						}else if(rs2.getString("departmentname").equalsIgnoreCase("COMMERCIAL")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs2.getString("departmentname").equalsIgnoreCase("TRADE")){
							
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else if(rs2.getString("departmentname").equalsIgnoreCase("MIS")){
							
							cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
							
						}else{
							
							cc = new String[] {"appsupport@marsaocean.com"};
						} 

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setCcEmailAddress(cc);
						email.setBodyHtml(st.toString());
						email.setSubject("Reminder: MARSALINER Claim Pending for 1st Level Approval after 15 days - "+df.format(dateobj));
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
						email.setBccEmailAddress(bccMail);
						 
						System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+rs2.getString("approved_by"));

			            sendMail(email, "");
			            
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
					 
		}
					    rs2.close();
			 			pst2.close();
			 			
			 			
			//Claims pending more than 4 days........... 		
						String mailidQuery4Days ="select  distinct emp_name , approved_by,department,upper(dept_name) as departmentname from agent_correction ac , employee_master em, department_master dm where department = dept_code and em.email_id = ac.approved_by and ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+4 and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+15) order by approved_by";

						PreparedStatement pst22 = conn.prepareStatement(mailidQuery4Days);
					    ResultSet rs22 = pst22.executeQuery();

								    
								    while (rs22.next()) {
								    	
								    	StringBuffer st = new StringBuffer();

										st.append("<html><body>");
										
										st.append("\n\n\n\n Dear "+ rs22.getString("emp_name") +",<br>");
										st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the Claim Pending for Approval :-<br><br><br><br> ");
									
										st.append(
											"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
												+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
												+ "</b></FONT></td></tr></TABLE><br> ");
						 			st.append(
														"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
																+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>Claim Pending for Level-1 Approval.</b></FONT></td></tr>"
																+ "<TR style='background-color: #42A5F5;'>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim No.</b></font></TD>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim</b></font></TD>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent</b></font></TD>"
															+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested by</b></font></td>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested Date</b></font></TD>"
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



								    	 
								    	String[] to = { };
								    	
								    	String	 finalquery=" with a as ( \n" + 
								    			"	select agent_correction_id,claim_id,vendor,agent,agent_claim_id,department, vessel,voyage,COALESCE(port_code,'') as port_code,approved_by as approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,status,created_on,level1_approval,to_char(created_on::date,'DD/MM/YYYY') as createdDate\n" + 
								    			"	from agent_correction ac  \n" + 
								    			"	where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+4 "
								    			+ " and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+15) "
								    			+ " order by ac.claim_id desc  \n" + 
								    			"	) \n" + 
								    			"	select agent_correction_id,claim_id,vm.vendor_name as agent,em.emp_name as RequestBy,agent_claim_id,dm.dept_name as department, vessel,voyage,port_code,approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,createdDate  from a  \n" + 
								    			"	inner join employee_master em on a.agent=em.emp_id  \n" + 
								    			"	inner join department_master dm on a.department=dm.dept_code  \n" + 
								    			"	inner join vendor_master vm on a.vendor=vm.vendor_code where 1=1 and department = '"+rs22.getString("department")+"' and approver like '%"+rs22.getString("approved_by")+"%'  \n" + 
								    			"	order by claim_id,approver ";
								    	String toNew = "";
								  
								    		toNew = rs22.getString("approved_by");
								    	/*}*/
								    	to = toNew.split(",");
										System.out.println("INSIDE LOOP===> TO:  "+rs22.getString("approved_by"));
										
									     pst3 = conn.prepareStatement(finalquery);
									     rs3 = pst3.executeQuery();
									
									while (rs3.next()) {

									st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> "
											+ "<FONT face=Verdana size=2>"+rs3.getString("claim_id")+
											"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent_claim_id")+
											"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent")+
												"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("RequestBy")+
												"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("createdDate")+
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
									}
									
									rs3.close();
						 			pst3.close();
									
									
									st.append("</table>");
									st.append("\n\n\n\nThanks,\n\n<br>");
									st.append("\n\n Team - Feeder Support");
									st.append("</body></html>");
									
									String from ="appsupport@marsaocean.com";
									String [] cc = {"appsupport@marsaocean.com"};
									
									if(rs22.getString("departmentname").equalsIgnoreCase("ACCOUNTS")){
										
										cc = new String[] {"appsupport@marsaocean.com"};
										
									}else if(rs22.getString("departmentname").equalsIgnoreCase("OPERATION")){
										
										cc = new String[] {"appsupport@marsaocean.com","appsupport@marsaocean.com","support@paragondynamics.in"};
										
									}else if(rs22.getString("departmentname").equalsIgnoreCase("COMMERCIAL")){
										
										cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
										
									}else if(rs22.getString("departmentname").equalsIgnoreCase("TRADE")){
										
										cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
										
									}else if(rs22.getString("departmentname").equalsIgnoreCase("MIS")){
										
										cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in","appsupport@marsaocean.com"};
										
									}else{
										
										cc = new String[] {"appsupport@marsaocean.com","appsupport@marsaocean.com"};
									}

									email.setFromEmailAddress(from);
									email.setToEmailAddress(to);
									email.setCcEmailAddress(cc);
									email.setBodyHtml(st.toString());
									email.setSubject("Reminder: MARSALINER Claim Pending for 1st Level Approval after 4 days - "+df.format(dateobj));
									String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
									email.setBccEmailAddress(bccMail);
									 
									System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+rs22.getString("approved_by"));

						            sendMail(email, "");
						            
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
								 
					}
					    rs22.close();
			 			pst22.close();
			 			
			 		
			 			
			 			
			//Claims pending more than 2 days........... 			
						String mailidQuery2Days ="select  distinct emp_name , approved_by,department,upper(dept_name) as departmentname from agent_correction ac , employee_master em, department_master dm where department = dept_code and em.email_id = ac.approved_by and ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+2  and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+4) order by approved_by";

						PreparedStatement pst23 = conn.prepareStatement(mailidQuery2Days);
					    ResultSet rs23 = pst23.executeQuery();

								    
								    while (rs23.next()) {
								    	
								    	StringBuffer st = new StringBuffer();

										st.append("<html><body>");
										
										st.append("\n\n\n\n Dear "+ rs23.getString("emp_name") +",<br>");
										st.append("\n\n &nbsp;&nbsp;&nbsp;  Please find the Claim Pending for Approval :-<br><br><br><br> ");
									
										st.append(
											"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
												+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
												+ "</b></FONT></td></tr></TABLE><br> ");
						 			st.append(
														"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
																+ "<tr style='background-color: #42A5F5;'><td align='center' height='22' colspan = '16'><FONT face=Verdana size=2><b>Claim Pending for Level-1 Approval.</b></FONT></td></tr>"
																+ "<TR style='background-color: #42A5F5;'>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Claim No.</b></font></TD>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent Claim</b></font></TD>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Agent</b></font></TD>"
															+ "<TD align='center'  width='5%' height='22' ><FONT face=Verdana size=2><b>Requested by</b></font></td>"
															+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested Date</b></font></TD>"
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



								    	 
								    	String[] to = { };
								    	
								    	String	 finalquery=" with a as ( \n" + 
								    			"	select agent_correction_id,claim_id,vendor,agent,agent_claim_id,department, vessel,voyage,COALESCE(port_code,'') as port_code,approved_by as approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,status,created_on,level1_approval,to_char(created_on::date,'DD/MM/YYYY') as createdDate\n" + 
								    			"	from agent_correction ac  \n" + 
								    			"	where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+2 and agent_correction_id not in (select agent_correction_id  from agent_correction ac where ac.status='Pending' and ac.level1_approval='Pending' and now()::date >= created_on::date+4) order by ac.claim_id desc  \n" + 
								    			"	) \n" + 
								    			"	select agent_correction_id,claim_id,vm.vendor_name as agent,em.emp_name as RequestBy,agent_claim_id,dm.dept_name as department, vessel,voyage,port_code,approver,claim_reason,nature_of_expenses, currency,exchange_rate,tc_amount,bc_amount,createdDate  from a  \n" + 
								    			"	inner join employee_master em on a.agent=em.emp_id  \n" + 
								    			"	inner join department_master dm on a.department=dm.dept_code  \n" + 
								    			"	inner join vendor_master vm on a.vendor=vm.vendor_code where 1=1 and department = '"+rs23.getString("department")+"' and approver like '%"+rs23.getString("approved_by")+"%'  \n" + 
								    			"	order by claim_id,approver ";
								    	String toNew = "";
								    
								    		toNew = rs23.getString("approved_by");
								    	/*}*/
								    	to = toNew.split(",");
										System.out.println("INSIDE LOOP===> TO:  "+rs23.getString("approved_by"));
										
									     pst3 = conn.prepareStatement(finalquery);
									     rs3 = pst3.executeQuery();
									
									while (rs3.next()) {

									st.append("<TR><TD align='left' style='padding-left: 10px'; width='5%' height='22'> "
											+ "<FONT face=Verdana size=2>"+rs3.getString("claim_id")+
											"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent_claim_id")+
											"</font></TD><TD align='left' style='padding-left: 10px'; width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("agent")+
												"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("RequestBy")+
												"</font></TD><TD align='left' style='padding-left: 10px';  width='5%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("createdDate")+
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
									}
									
									rs3.close();
						 			pst3.close();
									
									
									st.append("</table>");
									st.append("\n\n\n\nThanks,\n\n<br>");
									st.append("\n\n Team - Feeder Support");
									st.append("</body></html>");
									
									String from ="appsupport@marsaocean.com";


									String [] cc = {"appsupport@marsaocean.com"};
									
									if(rs23.getString("departmentname").equalsIgnoreCase("ACCOUNTS")){
										
										cc = new String[] {"appsupport@marsaocean.com"};
										
									}else if(rs23.getString("departmentname").equalsIgnoreCase("OPERATION")){
										
										cc = new String[] {"appsupport@marsaocean.com","support@paragondynamics.in"};
										
									}else if(rs23.getString("departmentname").equalsIgnoreCase("COMMERCIAL")){
										
										cc = new String[] {"appsupport@marsaocean.com"};
										
									}else if(rs23.getString("departmentname").equalsIgnoreCase("TRADE")){
										
										cc = new String[] {"appsupport@marsaocean.com,leo@paragondynamics.in"};
										
									}else if(rs23.getString("departmentname").equalsIgnoreCase("MIS")){
										
										cc = new String[] {"appsupport@marsaocean.com"};
										
									}else{
										
										cc = new String[] {"appsupport@marsaocean.com","appsupport@marsaocean.com"};
									}
									
									

									email.setFromEmailAddress(from);
									email.setToEmailAddress(to);
									email.setCcEmailAddress(cc);
									email.setBodyHtml(st.toString());
									email.setSubject("Reminder: MARSALINER Claim Pending for 1st Level Approval after 2 days   - "+df.format(dateobj));
									String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
									email.setBccEmailAddress(bccMail);
									 
									System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+rs23.getString("approved_by"));

						            sendMail(email, "");
						            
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
								 
					}
					    rs23.close();
			 			pst23.close();
			 			
			 			
			 			
			 			
					 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
						psl.setString(1, scheduleId);
						psl.setString(2, "Claim Pending Approval for 1st Level  scheduler end");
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
