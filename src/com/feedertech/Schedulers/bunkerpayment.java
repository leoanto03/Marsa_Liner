package com.feedertech.Schedulers;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("bunkerpayment")

public class bunkerpayment extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.bunkerpayment}")
	public void setScheduleId(String val) {
		bunkerpayment.scheduleId = val;
	}

    public static final String DEFAULT_ENCODING = "UTF-8";
    static BASE64Encoder enc = new BASE64Encoder();
    static BASE64Decoder dec = new BASE64Decoder();

//    @Async
    public  void bunkerpaymentScheduler() throws Exception {
		Connection conn = null;
		StringBuffer st = new StringBuffer();
		StringBuffer st1 = new StringBuffer();
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("bunkerpayment ####START####");
			Class.forName("org.postgresql.Driver");
			//conn = jdbcTemplate.getDataSource().getConnection();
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
			psl.setString(2, "Bunker Payment scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

				String date = null;
				PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'ddmonyy')  ");
				ResultSet	rsw = ps2.executeQuery();
				while (rsw.next()) {
					date=rsw.getString(1);
				}
				rsw.close();
				ps2.close();


				Email email = new Email();
				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>PO NUMBER</b></font></TD>"
										+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>BC NUMBER</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIER NAME</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VESSEL NAME</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIED_PORT</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUPPLIED DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>AMOUNT USD</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREDIT PERIOD</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>DUE DATE</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>REMAINING DAYS</b></font></TD>"
						+ "</TR>");



 				//}
		/*	String finalquery=  " select * from ( "
+"  select  DISTINCT po.PURCHASE_ORDER_NO,po.purchase_ref_no, VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,to_char(purchase_order_dt,'dd/mm/yyyy') supplied_dt , VENDOR_CREDIT_PERIOD,  "
+"  ((po.purchase_order_dt  ::date  +   vm.vendor_credit_period ::int) - now()::date ) AS remaining_days  "
 +" ,to_char(po.purchase_order_dt ::date +vm.vendor_credit_period ::int ,'dd/mm/yyyy') as due_date,round(sum(amount_usd),2) as amount_usd   from  "
+"     po_bunker_supplied po,po_bunker_supplied_dtl pd, vendor_master vm, vessel_master v  "
+"  WHERE po.PURCHASE_ORDER_NO::text=pd.PURCHASE_ORDER_NO::text and  vm.vendor_code::text = po.supplier_id::text AND po.supplied_dt IS NOT NULL  "
+"    AND v.vessel_code::text = po.vessel_id::text  "
+"  and  (  po.purchase_order_dt :: date   +   vm.vendor_credit_period ::int) <= (now()::date+6)  "
+"   and (  po.purchase_order_dt :: date    + vm.vendor_credit_period ::int ) >= (now()::date)  "
 +"  group by po.PURCHASE_ORDER_NO,VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,to_char(purchase_order_dt,'dd/mm/yyyy')  , VENDOR_CREDIT_PERIOD )  "
 +" as tt order by tt.remaining_days ";*/


 String finalquery= " select * from ( "
    +"  select  DISTINCT po.PURCHASE_ORDER_NO,po.purchase_ref_no, VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,to_char(purchase_order_dt,'dd/mm/yyyy') supplied_dt , VENDOR_CREDIT_PERIOD,  "
     +"              case when due_days::int > 0 then ((po.purchase_order_dt  ::date  +   po.due_days::int) - now()::date)  else "
    +"                                               ((po.purchase_order_dt  ::date  +   vm.vendor_credit_period ::int) - now()::date ) end  AS remaining_days , "
    +"               case when due_days::int > 0 then to_char(po.purchase_order_dt ::date +po.due_days::int ,'dd/mm/yyyy') "
     +"                                           else to_char(po.purchase_order_dt ::date +vm.vendor_credit_period ::int ,'dd/mm/yyyy') end as due_date,"
  +"   round(sum(amount_usd),2) as amount_usd   from   po_bunker_supplied po,po_bunker_supplied_dtl pd, vendor_master vm, vessel_master v  "
  +"   WHERE po.PURCHASE_ORDER_NO::text=pd.PURCHASE_ORDER_NO::text and  vm.vendor_code::text = po.supplier_id::text AND po.supplied_dt IS NOT NULL  "
  +"   AND v.vessel_code::text = po.vessel_id::text  "
   +"                and case when due_days::int > 0 then   (  po.purchase_order_dt :: date   +    po.due_days::int) <= (now()::date+6)  else"
    +"                                                      (  po.purchase_order_dt :: date   +   vm.vendor_credit_period ::int) <= (now()::date+6)  end"
    +"              and case when due_days::int > 0 then (  po.purchase_order_dt :: date   +    po.due_days::int)  >= (now()::date)  else "
    +"                                                      (  po.purchase_order_dt :: date    + vm.vendor_credit_period ::int ) >= (now()::date) end "
 +"   group by po.PURCHASE_ORDER_NO,VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,to_char(purchase_order_dt,'dd/mm/yyyy')  , VENDOR_CREDIT_PERIOD ) as tt order by tt.remaining_days ";


			//"select  DISTINCT PURCHASE_ORDER_NO,VENDOR_NAME,VESSEL_NAME,SUPPLIED_PORT,SUPPLIED_DT, VENDOR_CREDIT_PERIOD,REMAINING_DAYS from  BUNKER_PAYMENT_FOR_MAIL_latest where REMAINING_DAYS='3'";
			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			ResultSet rs3 = pst3.executeQuery();
			//int rowCount = rs3.getRow();

			 boolean flag=false;
			while (rs3.next()) {
			st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(1)+
			"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(2)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(3)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(4)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(5)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(6)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(10)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(7)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(9)+
						"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+rs3.getString(8)+
						"</font></TD></TR>");
						flag=true;
			}
			st.append("</table></body></html>");
			System.out.println("Row count is flag:"+flag);

				st.append("Please ignore this message if already paid");
 			rs3.close();
 			pst3.close();
			String path =  ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			
			
			String from ="appsupport@marsaocean.com";
			 String[] to = {"appsupport@marsaocean.com"};
			 

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			Calendar cal=Calendar.getInstance();
			email.setBodyHtml(st.toString());
			email.setSubject("Bunker payment alert (MARSALINER)");
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			if(flag)
			{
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
				     System.out.println("bunkerpayment####COMPLETED####");
				     
				     
					 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
						psl.setString(1, scheduleId);
						psl.setString(2, "Bunker Payment scheduler end");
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
				System.out.println("bunkerpayment####ERROR####");
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
				e.printStackTrace();
				throw e;
			}finally{
				conn.close();
			}
		
}


public static String base64encode(String text) {
    try {
        return enc.encode(text.getBytes(DEFAULT_ENCODING));
    } catch (UnsupportedEncodingException e) {
        return null;
    }
}//base64encode

public static String base64decode(String text) {
    try {
        return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
    } catch (IOException e) {
        return null;
    }
}//base64decode


}