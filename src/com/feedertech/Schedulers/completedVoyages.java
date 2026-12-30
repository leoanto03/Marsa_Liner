package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("CompletedVoyagesScheduler")
public class completedVoyages {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	public static final String DEFAULT_ENCODING = "UTF-8";
		static BASE64Encoder enc = new BASE64Encoder();
	    static BASE64Decoder dec = new BASE64Decoder();
	    Connection connection =null;

	    private static completedVoyages obj= new completedVoyages();
		public void dropquery()
		{
			try{
				connection=	obj.getConnection();
				String sql = "DROP TABLE pl_completed_voyages";
				PreparedStatement ps=connection.prepareStatement(sql);
				ps.executeUpdate();
				ps.close();
				connection.close();
				}
			catch(Exception e){
				e.printStackTrace();
				}
		 }
		 public void insertquery()
		 {
			try{
				String fromDate = "01/01/2018";
				LocalDate currentDate = LocalDate.now();
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		        String toDate = currentDate.format(formatter);
				System.out.println("currentDate : " + currentDate);
				String query = "set datestyle to DMY";
				//jdbcTemplate.execute(query);
				Statement stq1 = null;
				
				connection=	obj.getConnection();
				stq1 = connection.createStatement();
				stq1.executeUpdate(query);
				stq1.close();
					String sql = 
					""
					+ "create table pl_completed_voyages as(with completedvoyages as( "
					+ "										select case when third_party in('S','T') then (select "
					+ "										case when (select count(*) "
					+ "   "
					+ "										from actual_voyage_time avt where avt.voyage_no =vwpsrt.voyage_no)>0 then 'C' "
					+ "										when (select count(*) "
					+ " from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=vwpsrt.voyage_no and next_voyage is not null limit 1))=1 then 'C' "
					+ "										else 'I' end) else '' end  as completionFlag,extract(month from completion_date) as month,* from vw_wpr_performance_sailing_report_test_pl vwpsrt "
					+ "									) "
					+ "									, slot_purc_operations as( "
					+ "										select distinct vessel_name,voyage_no, sector_id, company_code, year, month::text, now()::date created_dt from completedvoyages where (null_or_empty(year)=false and month is not null) and voyage_no not in(select distinct voyage_id from voyage where activity_code='A0003') "
					+ "										union "
					+ "										select distinct vm.vessel_name vessel_name, ls.voyage_id voyage_no, sector_id, company_wise company_code, "
					+ "										extract(year from max(ls.approved_dt))::text as year, extract(month from max(ls.approved_dt))::text as month, "
					+ "										now()::date created_dt "
					+ "										from voyage v "
					+ "										inner join vessel_master vm on vm.vessel_code= v.vessel_id "
					+ "										inner join loading_summary ls on ls.voyage_id = v.voyage_id "
					+ "										where v.activity_code='A0003' and ls.loading_id not in(select distinct ref_loading_id from correction_advise_detail where null_or_empty(ref_loading_id)=false) "
					+ "										group by vm.vessel_name,ls.voyage_id,v.sector_id,v.company_wise "
					/*+ "										"
					+ "										union " 
					+ "										select distinct vessel_id as vessel_name, voyage_id as voyage_no, sector_id, 'C0001' as company_code, EXTRACT(YEAR FROM CURRENT_DATE)::text AS year, EXTRACT(month FROM CURRENT_DATE)::text AS month, now()::date created_dt from voyage v where sector_id in('INDEFINITE') " 
					+ "										union " 
					+ "										select distinct vessel_id as vessel_name, voyage_id as voyage_no, sector_id, 'C0028' as company_code, EXTRACT(YEAR FROM CURRENT_DATE)::text AS year, EXTRACT(month FROM CURRENT_DATE)::text AS month, now()::date created_dt from voyage v where sector_id in('INDEFINITE') " 
					+ "										union " 
					+ "										select distinct vessel_id as vessel_name, voyage_id as voyage_no, sector_id, 'C0029' as company_code, EXTRACT(YEAR FROM CURRENT_DATE)::text AS year, EXTRACT(month FROM CURRENT_DATE)::text AS month, now()::date created_dt from voyage v where sector_id in('INDEFINITE') " 
					+ "										union " 
					+ "										select distinct vessel_id as vessel_name, voyage_id as voyage_no, sector_id, 'C0031' as company_code, EXTRACT(YEAR FROM CURRENT_DATE)::text AS year, EXTRACT(month FROM CURRENT_DATE)::text AS month, now()::date created_dt from voyage v where sector_id in('INDEFINITE') " 
					+ "										union " 
					+ "										select distinct vessel_id as vessel_name, voyage_id as voyage_no, sector_id, 'C0032' as company_code, EXTRACT(YEAR FROM CURRENT_DATE)::text AS year, EXTRACT(month FROM CURRENT_DATE)::text AS month, now()::date created_dt from voyage v where sector_id in('INDEFINITE') " 
					+ "										union " 
					+ "										select distinct vessel_id as vessel_name, voyage_id as voyage_no, sector_id, 'C0033' as company_code, EXTRACT(YEAR FROM CURRENT_DATE)::text AS year, EXTRACT(month FROM CURRENT_DATE)::text AS month, now()::date created_dt from voyage v where sector_id in('INDEFINITE'))"
					+ "select * from slot_purc_operations order by company_code,year, month, vessel_name, voyage_no, sector_id)";*/
					+ " ),months AS ( "
					+ "    SELECT generate_series(0, 11) AS offset "
					+ " ), "
					+ " companies AS ( "
					+ "    SELECT company_code FROM (VALUES ('C0001'), ('C0028'), ('C0029'), ('C0031'), ('C0033')) AS company_codes(company_code) "
					+ "), "
					+ " INDEFINITE_SEC AS ( "
					+ "    SELECT c.company_code, "
					+ "        EXTRACT(YEAR FROM current_date - INTERVAL '1 month' * m.offset) AS year, "
					+ "        EXTRACT(MONTH FROM current_date - INTERVAL '1 month' * m.offset) AS month "
					+ "    FROM companies c "
					+ "    CROSS JOIN months m "
					+ ") "
					+ " SELECT  "
					+ "    distinct v.vessel_name, v.voyage_no, v.sector_id, v.company_code, v.year AS year, v.month AS month, v.created_dt "
					+ " FROM  slot_purc_operations v  "
					+ " UNION ALL "
					+ " SELECT  DISTINCT v.vessel_id AS vessel_name, v.voyage_id AS voyage_no, v.sector_id, company_code AS company_code, l.year::text AS year, l.month::text AS month, now()::date AS created_dt "
					+ " FROM  voyage v "
					+ " CROSS JOIN  INDEFINITE_SEC l "
					+ " WHERE  v.sector_id IN ('INDEFINITE') "
					+ " ORDER BY  company_code, year, month, vessel_name, voyage_no, sector_id )";
					
					
					
					
					
					
					
					PreparedStatement ps=connection.prepareStatement(sql);
					
					
					
					ps.executeUpdate();
				
					ps.close();
	    		connection.close();
			 }catch(Exception e){
	    		e.printStackTrace();
	    	}
		 }
		 
		 private Connection getConnection()   
		 {
			 String db = ConfigurationProps.DBConnection;
			 String user = ConfigurationProps.DBuserName;
			 String password = ConfigurationProps.DBpassword;
			 Connection conn=null;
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
				 obj.plCompletedVoyageDetails();
				 System.out.println("MARSALINER - Profit & Loss - completed Vessel/Voyage/Sector details schedular started");
				} 
			 	catch (Exception e) {
					e.printStackTrace();
				}
		}
		 
		//scedulers start
		 public void plCompletedVoyageDetails(){
			 String schedularSeqId = null;
			 try
			 {
				 DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
				 StringBuffer sb = new StringBuffer();
				 sb.append("<html><body>");
				 sb.append("<div>Hi,</div><br>");
				 sb.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">MARSALINER - Profit & Loss - completed Vessel/Voyage/Sector details schedular started.</div></body></html>");
				 System.out.println("Start");
				 Email email = new Email();

				String toAdd = "arockiaraj@paragondynamics.in";
				String[] to = toAdd.split(",");
				String from = "appsupport@marsaocean.com";
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setSubject("MARSALINER - Profit & Loss - completed Vessel/Voyage/Sector details");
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
					
				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				Date sdate = new Date();
				String currentdate=dateFormat.format(sdate);
				System.out.println(dateFormat.format(sdate));
				connection=	obj.getConnection();
					
				completedVoyages sche=new completedVoyages();
				sche.dropquery();
				sche.insertquery();
				
				StringBuffer sb1 = new StringBuffer();
				sb1.append("<html><body>");
				sb1.append("<div>Hi,</div><br>");
				sb1.append("<div style=\"width:100%;color:green;font-size: 75px;text-align: center;\">MARSALINER - Profit & Loss - completed Vessel/Voyage/Sector details Scheduler completed Successfully.</div></body></html>");
				System.out.println("End");
				Email email1 = new Email();
				
				String toAdd1 = "arockiaraj@paragondynamics.in";
				String[] to1 = toAdd1.split(",");

				String from1 = "appsupport@marsaocean.com";
				email1.setFromEmailAddress(from1);
				email1.setToEmailAddress(to1);

				email1.setSubject("MARSALINER - Profit & Loss - completed Vessel/Voyage/Sector details");
				email1.setBodyHtml(sb1.toString());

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
					completedVoyages.sendErrorMail(e.getMessage());
					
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
				
				String toAdd = "arockiaraj@paragondynamics.in";
				String[] to = toAdd.split(",");

				String from = "appsupport@marsaocean.com";
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);

				email.setSubject("MARSALINER - Profit & Loss - completed Vessel/Voyage/Sector details");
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

