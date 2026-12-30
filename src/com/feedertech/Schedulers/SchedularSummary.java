package com.feedertech.Schedulers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.quartz.CronTrigger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("schedularSummery")
@Async
public class SchedularSummary extends MailUtility {

	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@SuppressWarnings("deprecation")
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		try {
			System.out.println("schedular summary ####START####");
			conn = jdbcTemplate.getDataSource().getConnection();
			
			ResultSet rs = null;
			PreparedStatement pst = null;
			Statement stq = null;
			Statement stq1 = null;

			//String query = "";
			
						String cronecountquery = "with tt as ( \n" + 
								"select scheno,scheduler_id,count(scheduler_id), \n" + 
								"case  when scheduler_id like '%SC%' and count(scheduler_id) %2 =0 then 'Pass'  \n" + 
								"when scheduler_id like '%SM%' and count(scheduler_id) %2 =0 then 'Pass' \n" + 
								"when scheduler_id like '%SM%' and count(scheduler_id)%2 !=0 then 'Fail' \n" + 
								"when scheduler_id like '%SC%' and count(scheduler_id)%2 !=0 then 'Fail'end as status, \n" + 
								"case when scheduler_id like '%SM%' then 'Manual' else 'Auto' end as mode, ip_address  \n" + 
								"from schedulerinfo_log   \n" + 
								"where log_date >=(now()-interval '24 Hour')  \n" + 
								"group by scheduler_id,ip_address,scheno having count(scheduler_id)>=1 \n" + 
								")  \n" + 
								"select (select count(*) as count  from tt where status='Pass') as pass, \n" + 
								"(select count(*) as count  from tt where status='Fail') as fail, \n" + 
								"(select count(*) as count  from tt ) as total , \n" + 
								"(select count(*) as count  from tt where scheduler_id like '%SM%' ) as manual,  \n" + 
								"((select count(*) as count  from tt ) - (select count(*) as count  from tt where status='Pass') - (select count(*) as count  from tt where status='Fail')) as noresult  from tt  limit 1 ";

						/*String insertquery = "insert into temp_fls_quot_mail (loading_id,vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,sailing_date,fpod,ts,subslot,bl,shipment,teus)VALUES(?,?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?)";

						*/
						SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");  
					    Date date = new Date();  
					    System.out.println(formatter.format(date));
					    String now = formatter.format(date);
						String total = null;
						String pass = null;
						String fail = null;
						String manual = null;
						String noresult = null;
						pst = conn.prepareStatement(cronecountquery);

						rs = pst.executeQuery();
						while (rs.next()) {
							//PreparedStatement pstinsert = conn.prepareStatement(cronecountquery);
						 total = rs.getString("total");
						 pass = rs.getString("pass");
						 fail = rs.getString("fail");
						 manual = rs.getString("manual"); 
						 noresult = rs.getString("noresult");
							//pstinsert.execute();
						//pst.close();
						}
						pst.close();
						rs.close();

						Email email = new Email();
						PreparedStatement psEmail = null;
						ResultSet rsEmail = null;

						//psEmail = conn.prepareStatement("select distinct voyage_hub from temp_fls_quot_mail");
						//rsEmail = psEmail.executeQuery();
						
						//while (rsEmail.next()) {
							StringBuffer st = new StringBuffer();
							st.append("<html><body>");
							st.append(
									"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
											+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
											+ "Scheduler Summary Report"+" "+now+"</b></FONT></td></tr></TABLE><br> ");

							st.append(
									"<TABLE  border='1' bordercolor='#000000' width='30%'> "
											+ "<tr>"
											+ "<td align='left'>Total"
											
											+ "</td>"
											+ "<td align='left'>"+total
											
											+ "</td>"
											+ "</tr>"
											+ "<tr>"
											+ "<td align='left'>Pass"
											
											+ "</td>"
											+ "<td align='left'>"+pass
											
											+ "</td>"
											+ "</tr>"
											+ "<tr>"
											+ "<td align='left'>Fail"
											
											+ "</td>"
											+ "<td align='left'>"+fail
											
											+ "</td>"
											+ "</tr>"
											+ "<tr>"
											+ "<td align='left'>Manual"
											
											+ "</td>"
											+ "<td align='left'>"+manual
											
											+ "</td>"
											+ "</tr>"
											+ "<tr>"
											+ "<td align='left'>Noresult"
											
											+ "</td>"
											+ "<td align='left'>"+noresult
											
											+ "</td>"
											+ "</tr>"
											
											+ "</TABLE><br> ");
							
							st.append(
									"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
											+ "<TR style='background-color: yellow;'>"
											+ "<TD align='left' width='5%' height='22' ><FONT face=Verdana size=2><b>Subject</b></font></TD>"
											+ "<TD align='left' width='5%' height='22' ><FONT face=Verdana size=2><b>Scheduled Run Time</b></font></TD>"
											+ "<TD align='left' width='5%' height='22' ><FONT face=Verdana size=2><b> Actual Run Time</b></font></TD>"
											+ "<TD align='left'  width='10%' height='22' ><FONT face=Verdana size=2><b>Run Status</b></font></TD>"
											+ "<TD align='left'  width='10%' height='22' ><FONT face=Verdana size=2><b>Mode</b></font></TD>"
											+ "<TD align='left'  width='10%' height='22' ><FONT face=Verdana size=2><b>IP Address</b></font></TD>"
											+ "<TD align='left'  width='10%' height='22' ><FONT face=Verdana size=2><b>Message</b></font></TD>"
								
											+ "</TR>");
							
							String finalquery = "with aa as ( with tt as (select scheno,scheduler_id,count(scheduler_id), case "
									+ "when scheduler_id like '%SC%' and count(scheduler_id) %2 =0 then 'Pass' "
									+ "when scheduler_id like '%SM%' and count(scheduler_id) %2 =0 then 'Pass' "
									+ "when scheduler_id like '%SM%' and count(scheduler_id)%2 !=0 then 'Fail' "
									+ "when scheduler_id like '%SC%' and count(scheduler_id)%2 !=0 then 'Fail' end as status, "
									+ "case when scheduler_id like '%SM%' then 'Manual' else 'Auto' end as mode, ip_address "
									+ "from schedulerinfo_log  where log_date >= (now()-interval '24 Hour') "
									+ "group by scheduler_id,ip_address,scheno,error_msg having count(scheduler_id)>=1) "
									+ "select *,case when status='Pass' then 'Success' else '' end as error_msg,(select log_date from  schedulerinfo_log "
									+ "where log_date >= (now()-interval '24 Hour')  and "
									+ "scheduler_id=tt.scheduler_id group by scheduler_id, "
									+ "log_date having count(scheduler_id)>=1  order by "
									+ "log_date asc limit 1) as acheive, "
									+ "(select to_char(NEXTRUNTIME,'dd/mm/yyyy hh24:mi') from  schedulerinfo  where scheno=tt.scheno) as scheduletime, "
									+ "(select cron from  schedulerinfo  where scheno=tt.scheno) as cron, "
									+ "(select taskname from  schedulerinfo  where scheno=tt.scheno) as subject from tt   order by acheive,scheno asc "
									+ ") select * from aa where cron is not null";
							
							PreparedStatement pst3 = conn.prepareStatement(finalquery);
							//pst3.setString(1, rsEmail.getString(1));
							ResultSet rs3 = pst3.executeQuery();
							

							DateFormat df = new SimpleDateFormat("HH:mm:ss");

						
						
							boolean flag = false;
							while (rs3.next()) {
 								CronTrigger tr = new CronTrigger();
								tr.setCronExpression(rs3.getString("cron"));
//								tr.setCronExpression("0 5 * * * ?");
								Calendar cal = Calendar.getInstance();
								cal.add(Calendar.DATE, -2);
								Date currTime = cal.getTime();
								Date nextFireAt = tr.getFireTimeAfter(currTime);

								 String scheduleTime =df.format(nextFireAt);

								String scheduletime = scheduleTime;
								if(scheduletime == null){
									scheduletime = "";
									
								}
								
								String subject =  rs3.getString("subject");
								if(subject == null){
									subject = "";
									
								}
								
								String acheive =  rs3.getString("acheive");
								if(acheive == null){
									acheive = "";
									
								}
								
								String status =  rs3.getString("status");
								if(status == null){
									status = "";
									
								}
								
								String mode =  rs3.getString("mode");
								if(mode == null){
									mode = "";
									
								}
								
								String ipAddress =  rs3.getString("ip_address");
								if(ipAddress == null){
									ipAddress = "";
									
								}
								String errorMsg =  rs3.getString("error_msg");
								if(errorMsg == null){
									errorMsg = "";
									
								}
								st.append("<TR><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ subject
										+ "</font></TD><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ scheduletime
										+ "</font></TD><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ acheive
										+ "</font></TD><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ status
										+ "</font></TD><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ mode
										+ "</font></TD><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ ipAddress
										+ "</font></TD><TD align='left'  width='10%' height='22'> <FONT face=Verdana size=2>"
										+ errorMsg
										+ "</font></TD></TR>");
								flag = true;
								email.setSubject("Scheduler Summary Report - MARSALINER"+" "+now);
							}
							st.append("</table></body></html>");
							rs3.close();
							pst3.close();

							String from = "appsupport@marsaocean.com"; 
							String[] to = {"support@paragondynamics.in","marsafeeders@gmail.com"}; 
						String[] cc = {"sgopes@gmail.com"}; 
  							email.setFromEmailAddress(from);
							email.setToEmailAddress(to);
					     	email.setCcEmailAddress(cc);
							email.setBodyHtml(st.toString());
                           
 							if (flag == true) {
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
							
						//}
						//rsEmail.close();
						//psEmail.close();

						stq = conn.createStatement();
						//stq.executeUpdate(query);
						stq.close();
						//System.out.println("LoadingApprovedWithoutQuotation ####COMPLETED####");
					} catch (Exception e) {
						System.out.println("Schedular Summary ####ERROR####");
						e.printStackTrace();
						throw e;
					}finally{
						conn.close();
					}
	}


public  String MsaBalanceScheduler(){

	Connection conn = null;
	try {
		System.out.println("schedular summary ####START####");
		conn = jdbcTemplate.getDataSource().getConnection();
		
		ResultSet rs = null;
		ResultSet rs1 = null;
		ResultSet rs2 = null;
		PreparedStatement pst = null;
		PreparedStatement pst1 = null;
		PreparedStatement pst2 = null;
		Statement stq = null;
		Statement stq1 = null;
		Statement stq2 = null;

//					String cronecountquery = "with t as ( "
//							+ "select company_code,supplier_code, supplier_name,month, year,is_submit,opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount ,closing_balance_tc_amount from mda_hdr where year >= 2018 and case when year = 2018 then month > 4 else 1=1 end order by supplier_code, month), "
//							+ "t1 as ( "
//							+ "select company_code,supplier_code, supplier_name,case when month = 1 then 12 else month - 1 end as month, case when month = 1 then year-1 else year end as year,is_submit,opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount ,closing_balance_tc_amount from mda_hdr order by supplier_code, month), "
//							+ "t3 as ( "
//							+ "select t.company_code, t.supplier_code, t.supplier_name,t.month, t.year,t.closing_balance_bc_amount ,t.closing_balance_tc_amount,t1.opening_balance_bc_amount,t1.opening_balance_tc_amount , t.closing_balance_bc_amount - t1.opening_balance_bc_amount as diffBC,t.closing_balance_tc_amount - t1.opening_balance_tc_amount as diffTC from t , t1 where t.supplier_code = t1.supplier_code and t.month = t1.month and t.year = t1.year and t.company_code = t1.company_code) "
//							+ "select * from t3 where abs(diffBC) > 1 or abs(diffTC) > 1 and  year >= EXTRACT(YEAR FROM now()) "
//							+ "union "
//							+ "select company_code,supplier_code, supplier_name,month, year,opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount ,closing_balance_tc_amount,0,0 from mda_hdr where year >= EXTRACT(YEAR FROM now()) and case when year = 2018 then month > 4 else 1=1 end and closing_balance_bc_amount is null";
		
		            String cronecountquery = " select * from vw_msa_bc_tc_balance ";
					
//					
					
					// COMMENTED BY SUGAND BC AMOUNT
//					String cronecountquery1 = "with hdr as (select mda_no, supplier_code,supplier_name, month, year, coalesce(exg_amount,0) as exg_amount, opening_balance_ex_rate, opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount , closing_balance_tc_amount from mda_hdr where is_submit ='Submitted' and year > 2018 and case when year = 2018 then month >4 else 1=1 end and mda_no <> 'MDA00636' "
//							+ "order by supplier_code , year , month ), "
//							+ "mda_dtl as ( "
//							+ "select mda_no ,type , sum(bc_amount) bc, sum(tc_amount) tc from mda_dtl group by type ,mda_no) , "
//							+ "dtls as ( "
//							+ "select mda_no , sum(case when type = 'DA' then bc else 0 end) as da_bc ,sum(case when type = 'DA' then tc else 0 end) as da_tc "
//							+ ", sum(case when type = 'OCR' then bc else 0 end) as ocr_bc ,sum(case when type = 'OCR' then tc else 0 end) as oc_tc "
//							+ ", sum(case when type = 'RP' then bc else 0 end) as rp_bc ,sum(case when type = 'RP' then tc else 0 end) as rp_tc "
//							+ ", sum(case when type = 'OD' then bc else 0 end) as od_bc ,sum(case when type = 'OD' then tc else 0 end) as od_tc "
//							+ ", sum(case when type = 'OC' then bc else 0 end) as oc_bc ,sum(case when type = 'OC' then tc else 0 end) as ocr_tc "
//							+ ", sum(case when type = 'AC' then bc else 0 end) as ac_bc ,sum(case when type = 'AC' then tc else 0 end) as ac_tc "
//							+ ", sum(case when type = 'RR' then bc else 0 end) as rr_bc ,sum(case when type = 'RR' then tc else 0 end) as rr_tc "
//							+ "from mda_dtl group by mda_no), "
//							+ "cal as (select hdr.mda_no, supplier_code,replace(supplier_name, ',', '') supplier, month, year, opening_balance_ex_rate, coalesce(opening_balance_bc_amount,0) as opening, "
//							+ "da_bc,oc_bc, rp_bc, ocr_bc,ac_bc,rr_bc,exg_amount, "
//							+ "case when coalesce(exg_amount,0) >= 0 then coalesce((opening_balance_bc_amount+da_bc+oc_bc+rp_bc+od_bc)-(ocr_bc+ac_bc+rr_bc+exg_amount),0) else "
//							+ "coalesce(opening_balance_bc_amount+da_bc+oc_bc+rp_bc+od_bc-ocr_bc-ac_bc-rr_bc-exg_amount,0) end calc_closing_bc, closing_balance_bc_amount "
//							+ ", rank() OVER (PARTITION BY supplier_code ORDER BY year, month) from hdr inner join dtls on hdr.mda_no = dtls.mda_no order by supplier_name , year , month) "
//							+ "select * ,calc_closing_bc - closing_balance_bc_amount as diff from cal where (case when coalesce(exg_amount,0) >= 0 then "
//							+ "abs( (calc_closing_bc - closing_balance_bc_amount)) else abs( (calc_closing_bc - closing_balance_bc_amount)) end > 1) "
//							+ "and year>2020 and mda_no!='MDA00890' order by supplier , year , month";
					
					// ADDED BY SUG
//					String cronecountquery1 = "with hdr as (select mda_no, supplier_code,supplier_name, month, year, coalesce(exg_amount,0) as exg_amount, opening_balance_ex_rate, opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount , closing_balance_tc_amount from mda_hdr where is_submit ='Submitted' and year > 2018 and case when year = 2018 then month >4 else 1=1 end and mda_no <> 'MDA00636' "
//							+ "							order by supplier_code , year , month ), "
//							+ "							mda_dtl as ( "
//							+ "							select mda_no ,type , sum(bc_amount) bc, sum(tc_amount) tc from mda_dtl group by type ,mda_no) , "
//							+ "							dtls as ( "
//							+ "							select mda_no , sum(case when type = 'DA' then bc else 0 end) as da_bc ,sum(case when type = 'DA' then tc else 0 end) as da_tc "
//							+ "                         , sum(case when type = 'PDA' then bc else 0 end) as pda_bc ,sum(case when type = 'PDA' then tc else 0 end) as pda_tc "
//							+ "							, sum(case when type = 'OCR' then bc else 0 end) as ocr_bc ,sum(case when type = 'OCR' then tc else 0 end) as oc_tc "
//							+ "							, sum(case when type = 'RP' then bc else 0 end) as rp_bc ,sum(case when type = 'RP' then tc else 0 end) as rp_tc "
//							+ "							, sum(case when type = 'OD' then bc else 0 end) as od_bc ,sum(case when type = 'OD' then tc else 0 end) as od_tc "
//							+ "							, sum(case when type = 'OC' then bc else 0 end) as oc_bc ,sum(case when type = 'OC' then tc else 0 end) as ocr_tc "
//							+ "							, sum(case when type = 'AC' then bc else 0 end) as ac_bc ,sum(case when type = 'AC' then tc else 0 end) as ac_tc "
//							+ "							, sum(case when type = 'RR' then bc else 0 end) as rr_bc ,sum(case when type = 'RR' then tc else 0 end) as rr_tc "
//							+ "							, sum(case when type = 'FCM' then bc else 0 end) as fcm_bc ,sum(case when type = 'FCM' then tc else 0 end) as fcm_tc "
//							+ "                         , sum(case when type = 'RDA' then bc else 0 end) as rda_bc ,sum(case when type = 'RDA' then tc else 0 end) as rda_tc "  
//							+ "                         , sum(case when type = 'SO' then bc else 0 end) as so_bc ,sum(case when type = 'SO' then tc else 0 end) as so_tc " 
//							+ "                         , sum(case when type = 'AMF' then bc else 0 end) as amf_bc ,sum(case when type = 'AMF' then tc else 0 end) as amf_tc "
//							+ "							from mda_dtl group by mda_no), "
//							+ "							cal as (select hdr.mda_no, supplier_code,replace(supplier_name, ',', '') supplier, month, year, opening_balance_ex_rate, coalesce(opening_balance_bc_amount,0) as opening, "
//							+ "							da_bc,pda_bc,oc_bc, rp_bc, ocr_bc,ac_bc,rr_bc,exg_amount, "
//							+ "							case when coalesce(exg_amount,0) >= 0 then coalesce((opening_balance_bc_amount+da_bc+pda_bc+oc_bc+rp_bc+od_bc+rda_bc+amf_bc)-(ocr_bc+ac_bc+rr_bc+fcm_bc+so_bc+exg_amount),0) else "
//							+ "							coalesce(opening_balance_bc_amount+da_bc+pda_bc+oc_bc+rp_bc+od_bc-ocr_bc-ac_bc-rr_bc+fcm_bc+rda_bc+amf_bc-so_bc-exg_amount,0) end calc_closing_bc, closing_balance_bc_amount "
//							+ "							, rank() OVER (PARTITION BY supplier_code ORDER BY year, month) from hdr inner join dtls on hdr.mda_no = dtls.mda_no order by supplier_name , year , month) "
//							+ "							select * ,calc_closing_bc - closing_balance_bc_amount as diff from cal where (case when coalesce(exg_amount,0) >= 0 then "
//							+ "							abs( (calc_closing_bc - closing_balance_bc_amount)) else abs( (calc_closing_bc - closing_balance_bc_amount)) end > 1) "
//							+ "							and year>2020 and mda_no!='MDA00890' order by supplier , year , month";
		            
		            String cronecountquery1 = " select * from vw_msa_bc_balance ";

					// COMMENTED BY SUG TC QUERY BACKUP
					
					/*String cronecountquery2 = "with hdr as (select mda_no, supplier_code,supplier_name, month, year, opening_balance_ex_rate, opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount , closing_balance_tc_amount, coalesce(exg_amount_tc,0) as exg_amount_tc from mda_hdr where is_submit ='Submitted' and year > 2018 and case when year = 2018 then month >11 else 1=1 end "
							+ "							order by supplier_code , year , month ), "
							+ "							mda_dtl as ( "
							+ "							select mda_no ,type , sum(bc_amount) bc, sum(tc_amount) tc from mda_dtl group by type ,mda_no) , "
							+ "							dtls as ( "
							+ "							select mda_no , sum(case when type = 'DA' then bc else 0 end) as da_bc ,sum(case when type = 'DA' then tc else 0 end) as da_tc "
							+ "							, sum(case when type = 'OCR' then bc else 0 end) as ocr_bc ,sum(case when type = 'OCR' then tc else 0 end) as ocr_tc "
							+ "							, sum(case when type = 'RP' then bc else 0 end) as rp_bc ,sum(case when type = 'RP' then tc else 0 end) as rp_tc "
							+ "							, sum(case when type = 'OC' then bc else 0 end) as oc_bc ,sum(case when type = 'OC' then tc else 0 end) as oc_tc "
							+ "							, sum(case when type = 'AC' then bc else 0 end) as ac_bc ,sum(case when type = 'AC' then tc else 0 end) as ac_tc "
							+ "							, sum(case when type = 'RR' then bc else 0 end) as rr_bc ,sum(case when type = 'RR' then tc else 0 end) as rr_tc "
							+ "							, sum(case when type = 'OD' then bc else 0 end) as od_bc ,sum(case when type = 'OD' then tc else 0 end) as od_tc "
							+ "							from mda_dtl group by mda_no), "
							+ "							cal as (select hdr.mda_no, supplier_code,replace(supplier_name, ',', '') supplier, month, year, opening_balance_ex_rate, coalesce(opening_balance_tc_amount,0) as opening, "
							+ "							da_tc,oc_tc, rp_tc, ocr_tc,ac_tc,rr_tc , "
							+ "							case when coalesce(exg_amount_tc,0) >= 0 then "
							+ "							coalesce((opening_balance_tc_amount + da_tc+oc_tc+ rp_tc+od_tc)- (ocr_tc+ac_tc+rr_tc+exg_amount_tc),0) else "
							+ "							coalesce((opening_balance_tc_amount + da_tc+oc_tc+ rp_tc+od_tc)- (ocr_tc+ac_tc+rr_tc+exg_amount_tc),0) end "
							+ "							as calc_closing_tc, "
							+ "							closing_balance_tc_amount , rank() OVER (PARTITION BY supplier_code ORDER BY year, month) from hdr inner join dtls on hdr.mda_no = dtls.mda_no order by supplier_name , year , month) "
							+ "							select * ,calc_closing_tc - closing_balance_tc_amount as diff from cal where abs( calc_closing_tc - closing_balance_tc_amount) > 1 order by supplier,year, month";*/

					
					// END
					
					// ADDED BY SUG TC QUERY CHANGES
					
//					String cronecountquery2 = "with hdr as (select mda_no, supplier_code,supplier_name, month, year, opening_balance_ex_rate, opening_balance_bc_amount,opening_balance_tc_amount, closing_balance_bc_amount , closing_balance_tc_amount, coalesce(exg_amount_tc,0) as exg_amount_tc from mda_hdr where is_submit ='Submitted' and year > 2018 and case when year = 2018 then month >11 else 1=1 end "
//							+ "														order by supplier_code , year , month ), "
//							+ "														mda_dtl as ( "
//							+ "														select mda_no ,type , sum(bc_amount) bc, sum(tc_amount) tc from mda_dtl group by type ,mda_no) , "
//							+ "														dtls as ( "
//							+ "														select mda_no , sum(case when type = 'DA' then bc else 0 end) as da_bc ,sum(case when type = 'DA' then tc else 0 end) as da_tc "
//							+ "                                                     , sum(case when type = 'PDA' then bc else 0 end) as pda_bc ,sum(case when type = 'PDA' then tc else 0 end) as pda_tc "
//							+ "														, sum(case when type = 'OCR' then bc else 0 end) as ocr_bc ,sum(case when type = 'OCR' then tc else 0 end) as ocr_tc "
//							+ "														, sum(case when type = 'RP' then bc else 0 end) as rp_bc ,sum(case when type = 'RP' then tc else 0 end) as rp_tc "
//							+ "														, sum(case when type = 'OC' then bc else 0 end) as oc_bc ,sum(case when type = 'OC' then tc else 0 end) as oc_tc "
//							+ "														, sum(case when type = 'AC' then bc else 0 end) as ac_bc ,sum(case when type = 'AC' then tc else 0 end) as ac_tc "
//							+ "														, sum(case when type = 'RR' then bc else 0 end) as rr_bc ,sum(case when type = 'RR' then tc else 0 end) as rr_tc "
//							+ "														, sum(case when type = 'OD' then bc else 0 end) as od_bc ,sum(case when type = 'OD' then tc else 0 end) as od_tc "
//							+ "														, sum(case when type = 'FCM' then bc else 0 end) as fcm_bc ,sum(case when type = 'FCM' then tc else 0 end) as fcm_tc "
//							+ "                                                     , sum(case when type = 'RDA' then bc else 0 end) as rda_bc ,sum(case when type = 'RDA' then tc else 0 end) as rda_tc " 
//							+ "                                                     , sum(case when type = 'SO' then bc else 0 end) as so_bc ,sum(case when type = 'SO' then tc else 0 end) as so_tc " 
//							+ "                                                     , sum(case when type = 'AMF' then bc else 0 end) as amf_bc ,sum(case when type = 'AMF' then tc else 0 end) as amf_tc "
//							+ "														from mda_dtl group by mda_no), "
//							+ "														cal as (select hdr.mda_no, supplier_code,replace(supplier_name, ',', '') supplier, month, year, opening_balance_ex_rate, coalesce(opening_balance_tc_amount,0) as opening, "
//							+ "														da_tc,pda_tc,oc_tc, rp_tc, ocr_tc,ac_tc,rr_tc , "
//							+ "														case when coalesce(exg_amount_tc,0) >= 0 then "
//							+ "														coalesce((opening_balance_tc_amount + da_tc+pda_tc+oc_tc+ rp_tc+od_tc+rda_tc+amf_tc)- (ocr_tc+ac_tc+rr_tc+fcm_tc+so_tc+exg_amount_tc),0) else "
//							+ "														coalesce((opening_balance_tc_amount + da_tc+pda_tc+oc_tc+ rp_tc+od_tc+rda_tc+amf_tc)- (ocr_tc+ac_tc+rr_tc+fcm_tc+so_tc+exg_amount_tc),0) end "
//							+ "														as calc_closing_tc, "
//							+ "														closing_balance_tc_amount , rank() OVER (PARTITION BY supplier_code ORDER BY year, month) from hdr inner join dtls on hdr.mda_no = dtls.mda_no order by supplier_name , year , month) "
//							+ "														select * ,calc_closing_tc - closing_balance_tc_amount as diff from cal where abs( calc_closing_tc - closing_balance_tc_amount) > 1 order by supplier,year, month";
		            
		            String cronecountquery2 = " select * from vw_msa_tc_balance ";
					
					//// END
					SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");  
				    Date date = new Date();  
				    System.out.println(formatter.format(date));
				    String now = formatter.format(date);
					String total = null;
					String pass = null;
					String fail = null;
					String manual = null;
					pst = conn.prepareStatement(cronecountquery);
					pst1 = conn.prepareStatement(cronecountquery1);
					pst2 = conn.prepareStatement(cronecountquery2);

					rs = pst.executeQuery();
					rs1 = pst1.executeQuery();
					rs2 = pst2.executeQuery();

					
					//psEmail = conn.prepareStatement("select distinct voyage_hub from temp_fls_quot_mail");
					//rsEmail = psEmail.executeQuery();
					Email email = new Email();
					PreparedStatement psEmail = null;
					ResultSet rsEmail = null;
					StringBuffer st = new StringBuffer();
			        NumberFormat myFormat = NumberFormat.getInstance();

					//while (rsEmail.next()) {

					

						
						st.append("<html><body>");
						st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "MSA BALANCE DIFFERENCE "+"</b></FONT></td></tr></TABLE><br> ");

						st.append(
								"<TABLE  border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<TR style='background-color: green;'>"
+ "<td align='left'><FONT face=Verdana size=2><b>Supplier  Code</b></font>"
										
										+ "</td>"
										+ "<td align='center'><FONT face=Verdana size=2><b>Supplier Name</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Month</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Year</b></font>"
										
										+ "</td>" 
										
                                  + "<td align='left'><FONT face=Verdana size=2><b>Closing Balance BC Amount</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>Closing Balance TC Amount</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>Opening Balance BC Amount</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>Opening Balance TC Amount</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>Diff BC</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>Diff TC</b></font>"

										+ "</td>" 
										
/*		+ "<td align='left'><FONT face=Verdana size=2><b>Above 60 Days</b></font>"
*/
										+ "</td>" 
										+ "</TR>"
						
								
								);
						while (rs.next()) { 
							
							 double value = rs.getDouble("closing_balance_bc_amount");
							 DecimalFormat myFormatter = new DecimalFormat("#,###");
							 String output = myFormatter.format(value) ;
							 System.out.println(output);
							 double value1 = rs.getDouble("closing_balance_tc_amount");
							 DecimalFormat myFormatter1 = new DecimalFormat("#,###");
							 String output1 = myFormatter1.format(value1) ;
							 System.out.println(output);
							 double value2 = rs.getDouble("opening_balance_bc_amount");
							 DecimalFormat myFormatter2 = new DecimalFormat("#,###");
							 String output2 = myFormatter.format(value2) ;
							 System.out.println(output);
							 double value3 = rs.getDouble("opening_balance_tc_amount");
							 DecimalFormat myFormatter3 = new DecimalFormat("#,###");
							 String output3 = myFormatter3.format(value3) ;
							 System.out.println(output);
							 double value4 = rs.getDouble("diffTC");
							 DecimalFormat myFormatter4 = new DecimalFormat("#,###");
							 String output4 = myFormatter.format(value4) ;
							 System.out.println(output);
							 double value5 = rs.getDouble("diffBC");
							 DecimalFormat myFormatter5 = new DecimalFormat("#,###");
							 String output5 = myFormatter5.format(value5) ;
							 System.out.println(output);
							
						st.append(
 										 "<TR>"
 												+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+rs.getString("supplier_code")+"</b></font></TD>"
										+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2 ><b>"+rs.getString("supplier_name")+"</b></font></TD>"
										
									 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs.getInt("month")+"</b></font></TD>"
											 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs.getInt("year")+"</b></font></TD>"


									 	+ "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='blue'><b> "+output+"</b></font></TD>"
						
									   + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2  color='green'><b> "+output1+"</b></font></TD>"		 	
							            + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='green' ><b> "+output2+"</b></font></TD>"
							            + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2  color='green'><b> "+output3+"</b></font></TD>"		 	
							            + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='green' ><b> "+output4+"</b></font></TD>"
							            + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2  color='green'><b> "+output5+"</b></font></TD>	</tr> "	 	
							          );						 	
											/*if( output3.equalsIgnoreCase("0") ) {
										st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='green'>" + output3 + "</TD> ");
									}else if ( !output3.equalsIgnoreCase("0")){
										st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + output3 + "</TD> ");
									}
											if(output4.equalsIgnoreCase("0")) {
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='green'>" + output4 + "</TD> ");
											}else if (!output4.equalsIgnoreCase("0")){
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + output4 + "</TD> ");
											}
											if(output5.equalsIgnoreCase("0")) {
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='green'>" + output5 + "</TD> ");
											}else if (!output5.equalsIgnoreCase("0")){
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + output5 + "</TD> ");
											}
											*/
											
								//	st.append( " <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + rs.getDouble("days60andabove") + "</TD> ");	
										
						
					} 						st.append("</table><br></body></html>");

						st.append("<html><body>");

						st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "Calculated Balance Vs System Balance (BC Amount)"+"</b></FONT></td></tr></TABLE><br> ");

						st.append(
								"<TABLE  border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<TR style='background-color: green;'>"
+ "<td align='center'><FONT face=Verdana size=2><b>Supplier  Code</b></font>"
										
										+ "</td>"
										+ "<td align='center'><FONT face=Verdana size=2><b>Supplier Name</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Month</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Year</b></font>"
										
										+ "</td>" 
										
                                  		+ "<td align='center'><FONT face=Verdana size=2><b>Calculated Balance</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>System Balance</b></font>"

										+ "</td>" 
										
/*		+ "<td align='left'><FONT face=Verdana size=2><b>Above 60 Days</b></font>"
*/
										+ "</td>" 
										+ "</TR>"
						
								
								);
						while (rs1.next()) { 
							
							 double value = rs1.getDouble("calc_closing_bc");
							 DecimalFormat myFormatter = new DecimalFormat("#,###");
							 String output = myFormatter.format(value) ;
							 System.out.println(output);
							 double value1 = rs1.getDouble("closing_balance_bc_amount");
							 DecimalFormat myFormatter1 = new DecimalFormat("#,###");
							 String output1 = myFormatter1.format(value1) ;
							 System.out.println(output);
							
						st.append(
 										 "<TR>"
 												+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+rs1.getString("supplier_code")+"</b></font></TD>"
										+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2 ><b>"+rs1.getString("supplier")+"</b></font></TD>"
										
									 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs1.getInt("month")+"</b></font></TD>"
											 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs1.getInt("year")+"</b></font></TD>"


									 	+ "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='blue'><b> "+output+"</b></font></TD>"
						
									   + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2  color='green'><b> "+output1+"</b></font></TD>"		 	
							          	 	
							          );						 	
												
						
					}
 					/*pst.close();
					rs.close();
					pst1.close();
					rs1.close();
						 email.setSubject("MSA BALANCE DIFFERENCE ");*/
 						st.append("</table></body></html>");
 						
 						
 						st.append("<html><body>");

						st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "Calculated Balance Vs System Balance (TC Amount)"+"</b></FONT></td></tr></TABLE><br> ");

						st.append(
								"<TABLE  border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<TR style='background-color: green;'>"
+ "<td align='center'><FONT face=Verdana size=2><b>Supplier  Code</b></font>"
										
										+ "</td>"
										+ "<td align='center'><FONT face=Verdana size=2><b>Supplier Name</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Month</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Year</b></font>"
										
										+ "</td>" 
										
                                  		+ "<td align='center'><FONT face=Verdana size=2><b>Calculated Balance</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>System Balance</b></font>"

										+ "</td>" 
										
/*		+ "<td align='left'><FONT face=Verdana size=2><b>Above 60 Days</b></font>"
*/
										+ "</td>" 
										+ "</TR>"
						
								
								);
						while (rs2.next()) { 
							
							 double value = rs2.getDouble("calc_closing_tc");
							 DecimalFormat myFormatter = new DecimalFormat("#,###");
							 String output = myFormatter.format(value) ;
							 System.out.println(output);
							 double value1 = rs2.getDouble("closing_balance_tc_amount");
							 DecimalFormat myFormatter1 = new DecimalFormat("#,###");
							 String output1 = myFormatter1.format(value1) ;
							 System.out.println(output);
							
						st.append(
 										 "<TR>"
 												+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+rs2.getString("supplier_code")+"</b></font></TD>"
										+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2 ><b>"+rs2.getString("supplier")+"</b></font></TD>"
										
									 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs2.getInt("month")+"</b></font></TD>"
											 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs2.getInt("year")+"</b></font></TD>"


									 	+ "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='blue'><b> "+output+"</b></font></TD>"
						
									   + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2  color='green'><b> "+output1+"</b></font></TD>"		 	
							          	 	
							          );						 	
												
						
					}
 					pst.close();
					rs.close();
					pst1.close();
					rs1.close();
					pst2.close();
					rs2.close();
						 email.setSubject("MSA BALANCE DIFFERENCE ");
 						st.append("</table></body></html>");
					 

						String from = "appsupport@marsaocean.com"; 
				        String[] to = {"support@paragondynamics.in" }; 
						String[] cc = {"support@paragondynamics.in" }; 
 						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setCcEmailAddress(cc);
						email.setBodyHtml(st.toString());
                       
  							sendMail(email, "");
						 
						
			 
		 		 
						
				 
					conn.close();
					//System.out.println("LoadingApprovedWithoutQuotation ####COMPLETED####");
				} catch (Exception e) {
					System.out.println("Schedular Summary ####ERROR####");
					e.printStackTrace();
					 
				} finally {
					if (conn != null)
						try {
							conn.close();
						} catch (SQLException e) {
							e.printStackTrace();
						}
				}
	return null;

}
	
	public  void updateErrorMsg(String scheno, String schedularSeqId, String e) {
		try {
		String query = "update schedulerinfo_log set error_msg=? where scheno = ? and scheduler_id =?";
		
		int i = jdbcTemplate.update(query,e.toString(),scheno,schedularSeqId);
		}
		catch (Exception e2){
			e2.printStackTrace();
		}
	}
	
 

public  String SendMailAlertByDepositCheque(){

	Connection conn = null;
	try {
		System.out.println("schedular summary ####START####");
		conn = jdbcTemplate.getDataSource().getConnection();
		
		ResultSet rs = null;
		PreparedStatement pst = null;
		Statement stq = null;
		Statement stq1 = null;

					String cronecountquery = "  select payercode,payername, balance,creditdays,below15days, days30, days30to45,days45to60, days60andabove,payercreditlimit,balance,pdcamount,(payercreditlimit - balance) as availableCredit from vw_cheque_deposit_summary1('C0001',null,null,'D',null,null)"
			+"		   where (payercreditlimit - balance) <= ((payercreditlimit - balance)/100)*15 order by payername ";
					/*String insertquery = "insert into temp_fls_quot_mail (loading_id,vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,sailing_date,fpod,ts,subslot,bl,shipment,teus)VALUES(?,?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?)";

					*/
					SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");  
				    Date date = new Date();  
				    System.out.println(formatter.format(date));
				    String now = formatter.format(date);
					String total = null;
					String pass = null;
					String fail = null;
					String manual = null;
					pst = conn.prepareStatement(cronecountquery);

					rs = pst.executeQuery();
			
					
					//psEmail = conn.prepareStatement("select distinct voyage_hub from temp_fls_quot_mail");
					//rsEmail = psEmail.executeQuery();
					Email email = new Email();
					PreparedStatement psEmail = null;
					ResultSet rsEmail = null;
					StringBuffer st = new StringBuffer();
			        NumberFormat myFormat = NumberFormat.getInstance();

					//while (rsEmail.next()) {

					

						
						st.append("<html><body>");
						st.append(
								"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
										+ "DEPOSIT CHEQUE CUSTOMER OUTSTANDING "+" "+now+"</b></FONT></td></tr></TABLE><br> ");

						st.append(
								"<TABLE  border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
										+ "<TR style='background-color: green;'>"
+ "<td align='left'><FONT face=Verdana size=2><b>Cust Code</b></font>"
										
										+ "</td>"
										+ "<td align='center'><FONT face=Verdana size=2><b>Cust Name</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Credit Amount</b></font>"
										
										+ "</td>"
										 
										+ "<td align='center'><FONT face=Verdana size=2><b>Excess Credit</b></font>"
										
										+ "</td>" 
										
+ "<td align='left'><FONT face=Verdana size=2><b>Credit Days</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>Total</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>0-15 Days</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>16-30 Days</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>31-45 Days</b></font>"

										+ "</td>" 
										+ "<td align='center'><FONT face=Verdana size=2><b>46-60 Days</b></font>"

										+ "</td>" 
										
		+ "<td align='left'><FONT face=Verdana size=2><b>Above 60 Days</b></font>"

										+ "</td>" 
										+ "</TR>"
						
								
								);
						while (rs.next()) { 
							
							 double value = rs.getDouble("balance");
							 DecimalFormat myFormatter = new DecimalFormat("#,###");
							 String output = myFormatter.format(value) ;
							 System.out.println(output);
							 double value1 = rs.getDouble("below15days");
							 DecimalFormat myFormatter1 = new DecimalFormat("#,###");
							 String output1 = myFormatter1.format(value1) ;
							 System.out.println(output);
							 double value2 = rs.getDouble("days30");
							 DecimalFormat myFormatter2 = new DecimalFormat("#,###");
							 String output2 = myFormatter.format(value2) ;
							 System.out.println(output);
							 double value3 = rs.getDouble("days30to45");
							 DecimalFormat myFormatter3 = new DecimalFormat("#,###");
							 String output3 = myFormatter3.format(value3) ;
							 System.out.println(output);
							 double value4 = rs.getDouble("days45to60");
							 DecimalFormat myFormatter4 = new DecimalFormat("#,###");
							 String output4 = myFormatter.format(value4) ;
							 System.out.println(output);
							 double value5 = rs.getDouble("days60andabove");
							 DecimalFormat myFormatter5 = new DecimalFormat("#,###");
							 String output5 = myFormatter5.format(value5) ;
							 System.out.println(output);
							
						st.append(
 										 "<TR>"
 												+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+rs.getString("payercode")+"</b></font></TD>"
										+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2 ><b>"+rs.getString("payername")+"</b></font></TD>"
										+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+rs.getDouble("payercreditlimit")+"</b></font></TD>"
										+ "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs.getDouble("pdcamount")+"</b></font></TD>"
									 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+rs.getInt("creditDays")+"</b></font></TD>"
										+ "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='blue'><b> "+output+"</b></font></TD>"

									   + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2  color='green'><b> "+output1+"</b></font></TD>"		 	
							            + "<TD align='right' width='10%' height='22' ><FONT face=Verdana size=2 color='green' ><b> "+output2+"</b></font></TD>"	);						 	
											if( output3.equalsIgnoreCase("0") ) {
										st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='green'>" + output3 + "</TD> ");
									}else if ( !output3.equalsIgnoreCase("0")){
										st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + output3 + "</TD> ");
									}
											if(output4.equalsIgnoreCase("0")) {
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='green'>" + output4 + "</TD> ");
											}else if (!output4.equalsIgnoreCase("0")){
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + output4 + "</TD> ");
											}
											if(output5.equalsIgnoreCase("0")) {
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='green'>" + output5 + "</TD> ");
											}else if (!output5.equalsIgnoreCase("0")){
												st.append( " <TD align='right'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + output5 + "</TD> ");
											}
								//	st.append( " <TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2 color='red'>" + rs.getDouble("days60andabove") + "</TD> ");	
						
						
						
					}
 					pst.close();
					rs.close(); 
						 email.setSubject("DEPOSIT CHEQUE CUSTOMER OUTSTANDING - MARSALINER"+" "+now);
 						st.append("</table></body></html>");
					 

						String from = "appsupport@marsaocean.com";
  				        String[] to = {"support@paragondynamics.in" }; 
						String[] cc = {"support@paragondynamics.in" }; 
 						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setCcEmailAddress(cc);
						email.setBodyHtml(st.toString());
                       
  							sendMail(email, "");
						 
						
			 
		 		 
						
				 
					conn.close();
					//System.out.println("LoadingApprovedWithoutQuotation ####COMPLETED####");
				} catch (Exception e) {
					System.out.println("Schedular Summary ####ERROR####");
					e.printStackTrace();
					 
				} finally {
					if (conn!= null)
						try {
							conn.close();
						} catch (SQLException e) {
							e.printStackTrace();
						}
				}
	return null;

}
	
public static String[] separtormailIds(String toAdd) throws Exception {

	String[] str = toAdd.split(",");
	return str;
}

}