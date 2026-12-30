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
@Component("OneOffQuotationInactivate")
public class OneOffQuotationInactivate extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.OneOffQuotationInactivate}")
	public void setScheduleId(String val) {
		OneOffQuotationInactivate.scheduleId = val;
	}

//	@Async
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
			psl.setString(2, "OneOffQuotationInactivate scheduler start");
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
													+ "<tr style='background-color: yellow;'><td align='center' height='22' colspan = '6'><FONT face=Verdana size=2><b> Below One-Off Quotations got invoiced. Hence inactivated. </b></FONT></td></tr>"
													+ "<TR style='background-color: yellow;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>QUOTATION</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>INVOICE</b></font></TD>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></td>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
												+ "<TD align='center' width='20%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
									+ "</TR>");



				String	 finalquery="select * from (select q.mlo_id,mlo.mlo_name,lo.voyage_id,lo.pol,lo.pod,lo.loading_id,bl.bl_no,q.quotation_no,si.invoice_no,lo.invoice_to,qp.shipper_id,qp.qpp_id "
						+ " from loading_summary lo  "
						+ " inner join bill_of_lading_hdr bl on bl.loading_no = lo.loading_id "
						+ " inner join singleinvoice_bl_dtl si on si.bl_no = bl.bl_no "
						+ " inner join quotation q on q.voyage = lo.voyage_id and lo.mlo = q.mlo_id and q.active='Y' and q.quotation_type ='ONEOFF' "
						+ " inner join singleinvoice_hdr sih on sih.invoice_no = si.invoice_no and q.quotation_no=sih.quotation_no "
						+ "inner join mlo_master mlo on mlo.mlo_code = q.mlo_id"
						+ " inner join quotation_port_pair qp on qp.quotation_no = q.quotation_no and qp.pol = lo.pol and qp.pod = lo.fpod and qp.active = 'Y' and lo.sailing_dt::date >= qp.valid_from::date AND lo.sailing_dt::date <= qp.valid_till::date "
						+ " where lo.special = 'One-Off Rate' and ((lo.invoice_to is null or lo.invoice_to ='') or lo.invoice_to = qp.shipper_id ) "
						+ " and lo.approved_dt is not null order by lo.voyage_id) temp where temp.invoice_no is not null "
						+ " and temp.quotation_no in(select quotation_no from singleinvoice_hdr) and temp.quotation_no not in "
						+ " (select quotation_no from (select lo.voyage_id,lo.pol,lo.pod,lo.loading_id,bl.bl_no,q.quotation_no,si.invoice_no,lo.invoice_to,qp.shipper_id,qp.qpp_id from loading_summary lo "
						+ " left join bill_of_lading_hdr bl on bl.loading_no = lo.loading_id "
						+ " left join singleinvoice_bl_dtl si on si.bl_no = bl.bl_no "
						+ " inner join quotation q on q.voyage = lo.voyage_id and lo.mlo = q.mlo_id and q.active='Y' and q.quotation_type ='ONEOFF' "
						+ " inner join singleinvoice_hdr sih on sih.invoice_no = si.invoice_no and q.quotation_no=sih.quotation_no "
						+ " inner join quotation_port_pair qp on qp.quotation_no = q.quotation_no and qp.pol = lo.pol and qp.pod = lo.fpod and qp.active = 'Y' and lo.sailing_dt::date >= qp.valid_from::date AND lo.sailing_dt::date <= qp.valid_till::date "
						+ " where lo.special = 'One-Off Rate' and ((lo.invoice_to is null or lo.invoice_to ='') or lo.invoice_to = qp.shipper_id ) "
						+ " and lo.approved_dt is not null order by lo.voyage_id) temp where temp.invoice_no is null) ";
				

					    PreparedStatement pst3 = conn.prepareStatement(finalquery);
					    ResultSet rs3 = pst3.executeQuery();

						flag=false;
						
						while (rs3.next()) {
						
						PreparedStatement psInsert=conn.prepareStatement("insert into oneoff_quot_inactived_list(quotation_no,qpp_id,created_dt) values(?,?,now())");
						psInsert.setString(1, rs3.getString("QUOTATION_NO"));
						psInsert.setInt(2, rs3.getInt("QPP_ID"));
						psInsert.execute();	
							
						PreparedStatement psUpdate=conn.prepareStatement("update quotation_port_pair set active = 'N' where quotation_no = ? and qpp_id = ?");
						psUpdate.setString(1, rs3.getString("QUOTATION_NO"));
						psUpdate.setInt(2, rs3.getInt("QPP_ID"));
						psUpdate.execute();
						
							
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("QUOTATION_NO")+
								"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("INVOICE_NO")+
								"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("VOYAGE_ID")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("POL")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("POD")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("mlo_name")+
									"</font></TD></TR>");
									flag=true;
						}
						st.append("</table></body></html>");
						System.out.println("Row count is flag:"+flag);

			 			rs3.close();
			 			pst3.close();
			 			
		 			
						String from ="appsupport@marsaocean.com";
						String[] to = {"appsupport@marsaocean.com"};
 
						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBodyHtml(st.toString());
						email.setSubject("One-Off Quotations inactivated - MARSALINER");
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
						email.setBccEmailAddress(bccMail);
						if(flag){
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
						psl.setString(2, "OneOffQuotationInactivate scheduler end");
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