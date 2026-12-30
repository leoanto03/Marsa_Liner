package com.feedertech.Schedulers;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("Stackusageaccruals")
@Async
public class Stackusageaccruals {
	
	
	/*@Autowired
	SchedularSummary schedularSummary;
*/
	//public static String scheduleId;

	/*@Value("${scheduler.Schedulestackusagebktable}")
	public void setScheduleId(String val) {
		Schedulestackusagebktable.scheduleId = val;
	}*/
	
	
	 public static final String DEFAULT_ENCODING = "UTF-8";
	  static BASE64Encoder enc = new BASE64Encoder();
	    static BASE64Decoder dec = new BASE64Decoder();
	Connection connection =null;

	    private static Stackusageaccruals obj= new Stackusageaccruals();
		 public void dropquery(){
			 
			  try{
					connection=	obj.getConnection();
				    	String sql = "DROP TABLE stack_inv_cost_stap_bk ";
				    	PreparedStatement ps=connection.prepareStatement(sql);
				    	ps.executeUpdate();
				    	ps.close();
				    	connection.close();
				}catch(Exception e){
				    		e.printStackTrace();
				    	}
		 }
		 public void insertquery(){
			 
			 try{
					connection=	obj.getConnection();
	    	String sql = "create table stack_inv_cost_stap_bk as(select * from stack_inv_cost_stap,now() as created_dt)";
				 PreparedStatement	 ps=connection.prepareStatement(sql);
				    	ps.executeUpdate();
	    	ps.close();
	    		connection.close();
}catch(Exception e){
	    		e.printStackTrace();
	    	}
		 }
		 
		 private Connection getConnection()   {
			    String db = ConfigurationProps.DBConnection;
			    String user = ConfigurationProps.DBuserName;
			    String password = ConfigurationProps.DBpassword;
				 Connection conn=null;
				try {

					 conn = DriverManager.getConnection(db,user,password);
					 // conn = DriverManager.getConnection("jdbc:postgresql://213.42.28.68:5432/gfs_new", "postgres","Paragon@02");

				} catch (Exception e) {
					e.printStackTrace();
				}
				return conn;
			}
			public static void main(String [] a){
				try {

				 

					obj.stackusage();
					
					System.out.println("Stack usage schedular started");
					

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		 
		 
		 //scedulers start
		 
		 public void stackusage(){
				String schedularSeqId = null;
			
				try{
					DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
					StringBuffer sb = new StringBuffer();
					sb.append("<html><body>");
					sb.append("<div>Hi,</div><br>");
					sb.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">Stack Usage Accruals posting Scheduler Started.</div></body></html>");
					System.out.println("Start");
					Email email = new Email();

 					String toAdd = "support@paragondynamics.in,arockiaraj@paragondynamics.in";
					String[] to = toAdd.split(",");
				
					String from = " appsupport@marsaocean.com";
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);

					email.setSubject("MARSALINER - Stack Usage Accruals posting");
					email.setBodyHtml(sb.toString());

					if (!"".equals(from) && !"".equals(toAdd)) {
						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					
					DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					Date sdate = new Date();
					String currentdate=dateFormat.format(sdate);
					System.out.println(dateFormat.format(sdate));
					connection=	obj.getConnection();
					
					Stackusageaccruals sche=new Stackusageaccruals();
					sche.dropquery();
					sche.insertquery();
				
					//TransCost objTransCost=new TransCost();
					//String date = null;

				

					StringBuffer sb1 = new StringBuffer();
					sb1.append("<html><body>");
					sb1.append("<div>Hi,</div><br>");
					sb1.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">Stack Usage Accruals posting Scheduler completed Successfully.</div></body></html>");
					System.out.println("End");
					Email email1 = new Email();
				
					String toAdd1 = "support@paragondynamics.in,arockiaraj@paragondynamics.in";
 					String[] to1 = toAdd1.split(",");

					String from1 = "appsupport@marsaocean.com";
					email1.setFromEmailAddress(from1);
					email1.setToEmailAddress(to1);

					email1.setSubject("MARSALINER - Stack Usage Accruals posting");
					email1.setBodyHtml(sb1.toString());

					if (!"".equals(from1) && !"".equals(toAdd1)) {
						try {
							MailUtility.sendMail(email1, "");
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
					
		 

				}catch(Exception e){
					System.out.println("ERROR");
					e.printStackTrace();
					//schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
					Stackusageaccruals.sendErrorMail(e.getMessage());
					
				}finally{
					try {
						connection.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				System.out.println("COMPLETED");
				
				
				
			}
		 
		 
		 
		 public static boolean sendErrorMail(String values) {
				boolean result = false;
				try {
					Email email = new Email();
					StringBuffer sb = new StringBuffer();
					sb.append("<html><body>");
					sb.append("<div>Hi,</div><br>");
					sb.append("<div style=\"width:100%;color:red;font-size: 35px;text-align: center;\">"+values+"</div></body></html>");
					
					String toAdd = "support@paragondynamics.in,arockiaraj@paragondynamics.in";
					String[] to = toAdd.split(",");

					String from = "appsupport@marsaocean.com";
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);

					email.setSubject("MARSALINER - Stack Usage Accruals posting - FIND ERROR");
					email.setBodyHtml(sb.toString());

					if (!"".equals(from) && !"".equals(toAdd)) {
						MailUtility.sendMail(email, "");
					}
					result = true;
				} catch (Exception e) {
					e.printStackTrace();
					result = false;
				}
				return result;
			}
		 
}

