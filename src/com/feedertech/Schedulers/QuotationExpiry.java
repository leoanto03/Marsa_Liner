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

@Component("QuotationExpiry")
public class QuotationExpiry extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.QuotationExpiry}")
	public void setScheduleId(String val) {
		QuotationExpiry.scheduleId = val;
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
			psl.setString(2, "QuotationExpiry scheduler start");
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
												+ "<TR style='background-color: yellow;'>"
												+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Quotation_No</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Payer</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></td>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TERMS_OF_SHIPMENT</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VALID_FROM</b></font></TD>"
												+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VALID_TILL</b></font></TD>"
									+ "</TR>");



				String	  finalquery="  SELECT q.QUOTATION_NO  "+
			"    ,mlo_short_name   "+
			"    ,payer_short_name   "+
			"    ,POL   "+
			"    ,POD ,  "+
			"    COALESCE(SECTOR, '-') SECTOR   "+
			"  ,qpp.TERMS_OF_SHIPMENT    "+
			"    , to_char(VALID_FROM,'dd/mm/yyyy')   VALID_FROM "+
			"   , to_char(VALID_TILL,'dd/mm/yyyy')   VALID_TILL "+
			"    ,current_date+ 7 sysdate   "+
			"  FROM quotation q   "+
			"  INNER JOIN quotation_port_pair qpp ON q.QUOTATION_NO = qpp.QUOTATION_NO   "+
			"  INNER JOIN mlo_master ON mlo_code = mlo_id  "+
			"  INNER JOIN payer_master ON qpp.SHIPPER_ID = payer_code   "+
			"  where q.active='Y' and qpp.active='Y' and     q.quotation_type<>'ONEOFF'  "+
			"    AND VALID_TILL <=current_date+ 7 AND   "+
			"   VALID_TILL >= current_date and ((sector is not null and sector <>'' and  q.quotation_no like '%QO%' and sector in (select sector_code from sector_master  where sec_company_code  = 'C0001')) or ( q.quotation_no like '%QT%'  )) "+
			"  ORDER BY q.QUOTATION_NO ASC ";


					PreparedStatement pst3 = conn.prepareStatement(finalquery);
					ResultSet rs3 = pst3.executeQuery();

						   flag=false;
						while (rs3.next()) {
						st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("QUOTATION_NO")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("mlo_short_name")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("payer_short_name")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("POL")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("POD")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("SECTOR")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("TERMS_OF_SHIPMENT")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("VALID_FROM")+
									"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString("VALID_TILL")+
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
						String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
						email.setBccEmailAddress(bccMail);
						//email.setCcEmailAddress(cc);
						email.setBodyHtml(st.toString());
						email.setSubject("Below quotations are going to be expired in 7 days -MARSALINER");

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
						psl.setString(2, "QuotationExpiry scheduler end");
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