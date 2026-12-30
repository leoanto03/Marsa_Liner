package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;


@Component("TBCompanyBasedNotificationSchedular")
public class TBCompanyBasedNotificationSchedular  extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.TBCompanyBasedNotification}")
	public void setScheduleId(String val) {
		TBCompanyBasedNotificationSchedular.scheduleId = val;
	}

	public void runJob() throws Exception {
		Connection conn = null;
		
		Class.forName("org.postgresql.Driver");
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			
			System.out.println("TBCompanyBasedNotificationSchedular####START####");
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
			psl.setString(2, "TBCompanyBasedNotification scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();


			String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();


            java.util.Date today = new java.util.Date();
			
			   Email email = new Email();
				
				StringBuffer stb = new StringBuffer();
				String subject =
					"MARSALINER TRIAL BALANCE NOTIFICATION ON COMPANY BASED"
							+ "("+gettingDate()+")";
				stb.append("<html><body>");
				stb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "MARSALINER TRIAL BALANCE NOTIFICATION ON COMPANY BASED </b></FONT></td></tr></TABLE><br> ");

				stb.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: black;'>"
							+ "<TD style='color: white;' align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>COMPANY</b></font></TD>"
							+ "<TD style='color: white;' align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>FROM DATE</b></font></TD>"
							+ "<TD style='color: white;' align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>TO DATE</b></font></TD>"
							+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>OPENING BALANCE</b></font></TD>"
							+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DEBIT AMOUNT</b></font></td>"
							+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREDIT AMOUNT</b></font></TD>"
							+ "<TD style='color: white;' align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Diff Amount(Dr -Cr)</b></font></TD>"
							+ "</TR>");

				try {
					Statement st1 = null;
					ResultSet rs1 = null;
					String queries = null;
					
					
					

					st1 = conn.createStatement();
					
					TrialBalanceBean objTrialBalanceBean=new TrialBalanceBean();
					
					String compCode = "";
					String code="";
					if (objTrialBalanceBean.getCompanyCode() == null || objTrialBalanceBean.getCompanyCode().isEmpty()) {
						List<String> lCompany = new ArrayList<>();
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_COMPANY);
						for (Map row : rows) {
							lCompany.add((String) row.get("COMPANY_CODE"));
							
							//do{
								queries ="select  (select company_code||'-'||short_name from company_master  where active='Y' and company_code='" + row.get("COMPANY_CODE") + "') as name,to_char(date_trunc('year', now())::date,'DD-MM-YYYY') as fromdate,to_char(CURRENT_DATE,'DD-MM-YYYY') as todate,coalesce(sum(openingbalancebc),0.000) as openingBalance,coalesce(sum(totalbcdebit),0) as debitAmount, coalesce(sum(totalbccredit),0) as creditAmount,coalesce(sum(totalbcdebit) -sum(totalbccredit),0.000) as diff	";					
								queries += " from  fn_trial_balance_sg('" + row.get("COMPANY_CODE") + "',date_trunc('year', now())::date,CURRENT_DATE)";
								//i++;
//							}
//							while (i < lCompany.size());
								//compCode += lCompany.get(i);
									
									
								 System.out.println(queries);
									rs1 = st1.executeQuery(queries);
									String tempstring="";
									String particulars="&nbsp;";
									while (rs1.next()) {


										stb.append(
												"<TR>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(1)
													+ "</font></td>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(2)
													+ "</font></td>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(3)
													+ "</font></td>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(4)
													+ "</font></TD>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(5)
													+ "</font></TD>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(6)
													+ "</font></TD>"
													+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2>"
													+ rs1.getString(7)
													+ "</font></TD>"
													
													+ "</TR>");

									}

									
									rs1.close();
							
							

						} 
										
							
							
							
						}
					st1.close();
						

						
					} catch (Exception e) {
					e.printStackTrace();
				}
				stb.append(
					"</TABLE>");


				stb.append("</body></html>");

				String from = "appsupport@marsaocean.com";
				
				String[] to = {"sgopes@gmail.com"  };
 				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(stb.toString());
				email.setSubject(subject);
 				String[] bccMail = { "support@paragondynamics.in" };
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
				psl.setString(2, "TBCompanyBasedNotification scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			  

			System.out.println("TBCompanyBasedNotificationSchedular####COMPLETED####");
		} catch (Exception e) {
			System.out.println("TBCompanyBasedNotificationSchedular####ERROR####");
			e.printStackTrace();
			throw e;
		}finally{
			conn.close();
		}
		
	}

	/*static <T> List<List<T>> lCompany(List<T> list, final int L) {
	    List<List<T>> parts = new ArrayList<>();
	    final int N = list.size();
	    for (int i = 0; i < N; i += L) {
	        parts.add(new ArrayList<>(
	            list.subList(i, Math.min(N, i + L)))
	        );
	    }
	    return parts;
	}*/
	/*private List<List<String>> lCompany(List<List<String>> numbers, int i) {
		// TODO Auto-generated method stub
		return null;
	}*/


	/**
		 * @return
		 */
	private static String gettingDate() {
		String DATE = null;
		String MONTH = null;
		String YEAR = null;

		String D[] =
			{ "01", "02", "03", "04", "05", "06", "07", "08", "09", "10" };
		String Month[] =
			{
				"01",
				"02",
				"03",
				"04",
				"05",
				"06",
				"07",
				"08",
				"09",
				"10",
				"11",
				"12" };

		Calendar cal = Calendar.getInstance();
		int date = cal.get(Calendar.DATE);
		if (date < 10) {
			DATE = String.valueOf(D[date - 1]);
		} else {
			DATE = String.valueOf(date);
		}

		MONTH = Month[cal.get(Calendar.MONTH)];

		YEAR = String.valueOf(cal.get(Calendar.YEAR));

		String fulldate =
			(((DATE.concat("-")).concat(MONTH)).concat("-")).concat(YEAR);

		return fulldate;
	}
	

}
