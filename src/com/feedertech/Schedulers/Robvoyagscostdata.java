package com.feedertech.Schedulers;




import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("RobVoyagesScheduler")
public class Robvoyagscostdata {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.RobVoyagesScheduler}")
	public void setScheduleId(String val) {
		Robvoyagscostdata.scheduleId = val;
	}
	public static final String DEFAULT_ENCODING = "UTF-8";
		static BASE64Encoder enc = new BASE64Encoder();
	    static BASE64Decoder dec = new BASE64Decoder();
	    Connection connection =null;

	    private static Robvoyagscostdata obj= new Robvoyagscostdata();
	    
	    

		 private Connection getConnection()   
		 {
			 String db = ConfigurationProps.DBConnection;
			 String user = ConfigurationProps.DBuserName;
			 String password = ConfigurationProps.DBpassword;
			 Connection conn=null;
			 String schedularSeqId = null;
			 try {
				 	conn = DriverManager.getConnection(db,user,password);
				 	
				 	
				 } 
			 catch (Exception e) {
					e.printStackTrace();
				}
				return conn;
		}
		
		 public static void main(String [] a)
		 {
			 try {
				 obj.robVoyageDetails();
				 System.out.println("MARSALINER - ROB Voyages Cost Details Schedular Started");
				} 
			 	catch (Exception e) {
					e.printStackTrace();
				}
		}
		 
		//scedulers start
		 public void robVoyageDetails(){
			 String schedularSeqId = null;
			 try
			 {
				 
				 
				 
				
				 DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
				 StringBuffer sb = new StringBuffer();
				 sb.append("<html><body>");
				 sb.append("<div>Hi,</div><br>");
				 sb.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">MARSALINER - ROB Voyages Cost Details Schedular Started.</div></body></html>");
				 System.out.println("Start");
				 Email email = new Email();

				String toAdd = "appsupport@marsaocean.com";
				String[] to = toAdd.split(",");
				String from = "appsupport@marsaocean.com";
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("MARSALINER - ROB Voyages Cost details");
				email.setBodyHtml(sb.toString());
				
				if (!"".equals(from) && !"".equals(toAdd)) 
				{
					try 
					{
						MailUtility.sendMail(email, "");
					} 
					catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
					
				DateFormat dateFormat = new SimpleDateFormat("MM/yyyy");
				Date sdate = new Date();
				String currentdate=dateFormat.format(sdate);
				System.out.println(dateFormat.format(sdate));
				connection=	obj.getConnection();
					
				Robvoyagscostdata sche=new Robvoyagscostdata();
	
				String ip ;
				 try(final DatagramSocket socket = new DatagramSocket()){
					  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
					  ip = socket.getLocalAddress().getHostAddress();
					}
				
				ResultSet rsSeqmanual = null;

				PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

					PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
					rsSeq = pslSeq.executeQuery();
					while (rsSeq.next()) {
						schedularSeqId = rsSeq.getString("scheduler_id");
					}
				}
				
				PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Robvoyagecostdetail scheduler start");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				//String finalquery16="";
				String date="";
				String fouthdate="";
				String todaydate="";
				String closedate="";

			  fouthdate=jdbcTemplate.queryForObject("SELECT TO_CHAR(TO_DATE('"+currentdate+"', 'MM/YYYY') + INTERVAL '3 days', 'DD/MM/YYYY') AS fourth_date",String.class);
              todaydate=jdbcTemplate.queryForObject("SELECT TO_CHAR(CURRENT_DATE, 'DD/MM/YYYY') AS formatted_date",String.class);
              
           // Parse current date from MM/yyyy format
              DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MM/yyyy");
              YearMonth yearMonth = YearMonth.parse(currentdate, inputFormatter);
              LocalDate baseDate = yearMonth.atDay(1); // first day of the month

              // Add 3 days to get the "fourth date"
              LocalDate fourthDate1 = baseDate.plusDays(3);

              // Get today's date
              LocalDate todayDate1 = LocalDate.now();
              
              if(fourthDate1.isAfter(todayDate1) || fourthDate1.isEqual(todayDate1)){
            	  date=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+currentdate+"', 'mm/yyyy')  - INTERVAL '1 day'),'dd/mm/yyyy') AS closedate",String.class);  
              }else{
                  date=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+currentdate+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day'),'dd/mm/yyyy') AS closedate",String.class); 
              }
              
              closedate=date+" 23:59";	
              System.out.println(closedate);
				String finalquery16 = ""
						+ "select  distinct v.voyage_id from vw_get_unfinished_voyages_and_schedule_at('"+closedate+"') v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise in ('C0001','C0028') and vessel_optr='MARSALINER'";
				
				/*String finalquery15 = ""
						+ "select voyageno from vw_get_unfinished_voyages_cost('"+date+"','BT012') where company in ('C0001','C0028') and vesseloptr='MARSALINER' and closingrobq=0 and closingrobusd=0";
*/
				
				 System.out.println(finalquery16);
				/*PreparedStatement pst15 = connection.prepareStatement(finalquery15);
				
				ResultSet rs15 = pst15.executeQuery();*/
				
				/*while (rs15.next()) {
					VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null, rs15.getString(1),"false", "YES");
				}*/
				
PreparedStatement pst16 = connection.prepareStatement(finalquery16);
				
				ResultSet rs16 = pst16.executeQuery();
				
				while (rs16.next()) {
					int finalquery161 = jdbcTemplate.queryForObject("select count(pre_voyage) as pre_voyage1  from voyage where voyage_id='"+rs16.getString(1)+"' and null_or_empty(pre_voyage)=false",Integer.class);
	                if(finalquery161>0){
					String finalquery18 = jdbcTemplate.queryForObject("select pre_voyage from voyage where voyage_id='"+rs16.getString(1)+"' and null_or_empty(pre_voyage)=false",String.class);
					System.out.println(finalquery18);
					VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,finalquery18,"false", "YES");
					VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,rs16.getString(1),"false", "YES");	
	                }else{
	                	VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,rs16.getString(1),"false", "YES");	
	                }
				}
				
			
					/*	int count = jdbcTemplate.queryForObject("select count(voyageno) from vw_get_unfinished_voyages_cost('"+closedate+"','BT012') where company in ('C0001','C0028') and vesseloptr='MARSALINER' and closingrobq=0 and closingrobusd=0",Integer.class);
				
						if(count!=0){
				finalquery16 = ""
						+ "select voyageno from vw_get_unfinished_voyages_cost('"+closedate+"','BT012') where company in ('C0001','C0028') and vesseloptr='MARSALINER' and closingrobq=0 and closingrobusd=0";
				
				System.out.println(finalquery16);
				
PreparedStatement pst16 = connection.prepareStatement(finalquery16);
				
				ResultSet rs16 = pst16.executeQuery();
				
				while (rs16.next()) {
					int finalquery161 = jdbcTemplate.queryForObject("select count(pre_voyage) as pre_voyage1  from voyage where voyage_id='"+rs16.getString(1)+"' and null_or_empty(pre_voyage)=false",Integer.class);
	                if(finalquery161>0){
					String finalquery18 = jdbcTemplate.queryForObject("select pre_voyage from voyage where voyage_id='"+rs16.getString(1)+"' and null_or_empty(pre_voyage)=false",String.class);
					System.out.println(finalquery18);
					VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,finalquery18,"false", "YES");
					VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,rs16.getString(1),"false", "YES");	
	                }else{
	                	VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,rs16.getString(1),"false", "YES");	
	                }
				}
			 }*/
				

				
			/*	while (rs15.next()) {
				VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null, rs15.getString(1),"false", "YES");
				int finalquery1611 = jdbcTemplate.queryForObject("with a as(select count(*) from bunker_closing_stock where voyage_id='"+rs15.getString(1)+"' and quantity=0 and rate=0 and total=0 and fuel_type in ('FO(HS)') union select count(*) from bunker_closing_stock where voyage_id='"+rs15.getString(1)+"' and quantity=0 and rate=0 and total=0 and fuel_type in ('GO') union select count(*) from bunker_closing_stock where voyage_id='"+rs15.getString(1)+"' and quantity=0 and rate=0 and total=0 and fuel_type in ('GO(LS)') union select count(*) from bunker_closing_stock where voyage_id='"+rs15.getString(1)+"' and quantity=0 and rate=0 and total=0 and fuel_type in ('FO(VLS)')) select count(*) from a",Integer.class);
				if(finalquery1611==1){
				int finalquery161 = jdbcTemplate.queryForObject("select count(pre_voyage) as pre_voyage1  from voyage where voyage_id='"+rs15.getString(1)+"' and null_or_empty(pre_voyage)=false",Integer.class);
                if(finalquery161>0){
				String finalquery16 = jdbcTemplate.queryForObject("select pre_voyage from voyage where voyage_id='"+rs15.getString(1)+"' and null_or_empty(pre_voyage)=false",String.class);
				System.out.println(finalquery16);
				VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null,finalquery16,"false", "YES");
				}
				}
				}*/
				
				StringBuffer sb1 = new StringBuffer();
				sb1.append("<html><body>");
				sb1.append("<div>Hi,</div><br>");
				sb1.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">MARSALINER - ROB Voyages Cost Scheduler Details Completed Successfully.</div></body></html>");
				System.out.println("End");
				Email email1 = new Email();
				
				String toAdd1 = "appsupport@marsaocean.com";
				String[] to1 = toAdd1.split(",");

				String from1 = "appsupport@marsaocean.com";
				email1.setFromEmailAddress(from1);
				email1.setToEmailAddress(to1);

				email1.setSubject("MARSALINER - ROB Voyages Cost Details:"+closedate);
				email1.setBodyHtml(sb1.toString());
		
				psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Robvoyagecostdetail scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				connection.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
				
				if (!"".equals(from1) && !"".equals(toAdd1)) 
				{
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
					Robvoyagscostdata.sendErrorMail(e.getMessage());
					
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
				
				String toAdd = "appsupport@marsaocean.com";
				String[] to = toAdd.split(",");

				String from = "appsupport@marsaocean.com";
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);

				email.setSubject("MARSALINER - ROB Voyages Cost Scheduler Details Error");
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

