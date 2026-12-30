package com.feedertech.common.dao;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.Schedulers.SchedularSummary;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;


@Component("bookingWithoutPurchase")
public class BookingCreatedWithoutPurchaseQuotation extends MailUtility {
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.booking.without.purchasequot}")
	public void setScheduleId(String val) {
		BookingCreatedWithoutPurchaseQuotation.scheduleId = val;
	}
	
	public static final String DEFAULT_ENCODING = "UTF-8";

	/*
	 * static BASE64Encoder enc = new BASE64Encoder(); static BASE64Decoder dec
	 * = new BASE64Decoder();
	 */
	@Async
	public  void bookingWithoutPurchaseQuote() throws Exception {
		Connection conn = null;
		
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		
			String schedularSeqId = null;

		try {
			System.out.println("Booking Without Purchase Quote Starts");

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);
			
			// -- Run Scheduler Only when it is on

			PreparedStatement checkIsSchedulerOn = conn.prepareStatement(SchedulerQueryUtil.IS_SCHEDULER_ON);
			checkIsSchedulerOn.setString(1, scheduleId);
			ResultSet schedulerCheckResultSet = checkIsSchedulerOn.executeQuery();
			boolean isSchedulerOn = false;
			if (schedulerCheckResultSet.next()) {
				isSchedulerOn = schedulerCheckResultSet.getBoolean(1);
			}
			if (!isSchedulerOn) {
				return;
			}
			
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
			psl.setString(2, "Booking w/o pq scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			ResultSet rs = null;
			PreparedStatement pst = null;
			Statement stq = null;

//			String query = "delete from TEMP_FLS_SLOT_MAIL2";
//			stq = conn.createStatement();
//			stq.executeUpdate(query);
//			stq.close();

			String flsquery = "with t as ( select vendor_code,b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,pod,vm.vendor_name,mlo_name,s.sector_name,s.sec_company_code,  " 
 + " mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS sector,case when e.emp_id='E390' then '' else (e.emp_id||'-'|| emp_name) end as emp_name,vessel_optr,    "
 + "  date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, " 
 + " coalesce(vp.eta+ interval '1h' *(vp.STAY_HRS + vp.berth_hour+vp.STAY_HRS_CON)+interval '1min'*(vp.STAY_MIN+vp.berth_min),vp.eta) as etd, " 
 + " vo.sector_id    "
 + " FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master m, sector_master s, employee_master e, " 
 + " voyage_port vp,  vendor_master vm   "
 + " WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id " 
 + " AND s.sector_code = vo.sector_id and vp.port_sequence=b.polseq and vp.voyage_id=a.voyage_no and vp.from_port_id=b.pol AND vo.third_party='T' " 
 + " and  vo.vessel_optr=vm.vendor_short_name  AND vo.activity_Code='A0003' and m.mlo_code=b.mlo and  "
 + " upper(trim(vo.vessel_optr)) not in ('IWS')  AND vo.sector_id NOT IN ('CCG SERVICE')  "
 + " AND b.created_by = e.emp_id AND b.created_date::date >= now()::date-1 " 
 + " ) , "
 + " t3 as (select * from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO "  
 + " inner join t on t.vendor_code=vendor_id and get_port_iso(t.pol)=get_port_iso(pqd.pol) and get_port_iso(t.pod) = get_port_iso(pqd.pod) "   
 + " where case when t.sector_id='COASTAL' then  (  pqd.customer_id = t.mlo) else true end and   (t.etd::date)>=valid_from::date and  "
 + " case when valid_till is null then true else (t.etd::date)<= valid_till::date end ) "
 + "  select t.*,to_char(t.etd,'dd/mm/yyyy hh24:mi') as etda  from t where t.book_dtl_id not in(select book_dtl_id from t3)  ";

//			String insertquery = "insert into TEMP_FLS_SLOT_MAIL2 (vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,created_date,fpod,ts,subslot)VALUES(?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?)";
			Boolean value=false;
			pst = conn.prepareStatement(flsquery);
			rs = pst.executeQuery();
			if(!rs.wasNull()){
				value = sendPendingPurInvoice(rs,"appsupport@marsaocean.com",conn,"C0001");
			} 
			
			rs.close();
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Booking w/o pq scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			System.out.println("Booking Without Purchase Quote Ends");
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
	}

	public static boolean sendPendingPurInvoice(ResultSet rs,String serviceToId,Connection conn,String companyCode){
		try {
				Email email = new Email();
				Email emailJEA = new Email();
				StringBuffer st = new StringBuffer();
				StringBuffer sb = new StringBuffer();
				st.append("<html><body>");
				st.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following Bookings are Created but Purchase Quotation not yet available in the system</b></FONT></td></tr></TABLE><br> ");

				st.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
//					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL OPERATOR</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOKING DETAIL ID </font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOKING CREATED BY</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOKING DATE</b></font></TD>");
//					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
//					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>" + "</TR>");
				sb.append("<html><body>");
				sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following Bookings are Created but Purchase Quotation not yet available in the system</b></FONT></td></tr></TABLE><br> ");

				sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
//					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL OPERATOR</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECTOR</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOKING DETAIL ID </font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>ETD</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOKING CREATED BY</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>BOOKING DATE</b></font></TD>");
//					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
//					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>" + "</TR>");

				boolean flag = false;
				boolean flagSin = false;
				boolean jeaPortflag = false;
				String checkHub = "";
				
				
				   /* int counted = rs.getRow();
				System.out.println(counted);
				
				for(int k=0;k<counted;k++){*/
			   while(rs.next()){
				PreparedStatement	pst1 = conn.prepareStatement("select count(*) countdata from vw_pq_report_booking ('"+rs.getString("voyage")+"') where loading_id ='"+rs.getString("book_dtl_id")+"' ");
				ResultSet rs1 = pst1.executeQuery();
					
				int count=0;
				while(rs1.next()){
					count=rs1.getInt("countdata");
				}
//				email.setSubject("Booking Created Without Valid Purchase Quotation");
				if(count!=0){
				
					flag = false;
					flagSin = false;
//				if (!"PSA".equalsIgnoreCase(rs.getString("pol"))) {
					if ("AEJE1".equalsIgnoreCase(rs.getString("pol")) || "AEJE2".equalsIgnoreCase(rs.getString("pol")) || "AEJE3".equalsIgnoreCase(rs.getString("pol")) || "AEJE4".equalsIgnoreCase(rs.getString("pol")) || "JEA ANCH".equalsIgnoreCase(rs.getString("pol"))) {
						checkHub = "";
						sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("vessel")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("voyage")
//							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("service")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("vessel_optr")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("sector")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("book_dtl_id")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("pol")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("mlo_short_name")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("etda")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("emp_name")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("CREATED_DATE"));
//							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("voyage_hub")
//							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("ts") + "</font></TD></TR>");
						jeaPortflag = true;

						emailJEA.setSubject("Booking Created Without Valid Purchase Quotation On -"+rs.getString("CREATED_DATE"));
						
				} else {
					checkHub = "";
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("vessel")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("voyage")
//						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("service")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("vessel_optr")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("sector")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("book_dtl_id")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("pol")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("pod")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("mlo_short_name")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("etda")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("emp_name")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("CREATED_DATE"));
//						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("voyage_hub")
//						+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rs.getString("ts") + "</font></TD></TR>");
					flag = true;

					email.setSubject("Booking Created Without Valid Purchase Quotation On -"+rs.getString("CREATED_DATE"));
					
			}
				}
					}


//				checkHub = rs.getString("voyage_hub");
//			}
				st.append("</table></body></html>");
				sb.append("</table></body></html>");
				
//			pst3.close();
				String from = "appsupport@marsaocean.com";
 				String toIds ="";
				String toIdJEA ="";
				if(companyCode.equalsIgnoreCase("C0001")){
					toIds= "appsupport@marsaocean.com,marsafeeders@gmail.com,sgopes@gmail.com,"+serviceToId;
				}
				else{
					 toIds = serviceToId+",";
				}
				if (jeaPortflag) {
					if(companyCode.equalsIgnoreCase("C0001")){
						toIdJEA= "appsupport@marsaocean.com,marsafeeders@gmail.com,sgopes@gmail.com,"+serviceToId;
					}
					else{
						toIdJEA = serviceToId+",";
					}

					String[] to = separtormailIds(toIdJEA);
//					String[] cc = separtormailIds(ccid);
					emailJEA.setFromEmailAddress(from);
//					emailJEA.setCcEmailAddress(cc);;
					emailJEA.setToEmailAddress(to);
					String[] bccMail = { "support@paragondynamics.in" };
					emailJEA.setBccEmailAddress(bccMail);
					emailJEA.setBodyHtml(sb.toString());
					sendMail(emailJEA, "");
				
				}
				
 				if (flag == true) {

					String[] to = separtormailIds(toIds);
//					String[] cc = separtormailIds(ccid);
					email.setFromEmailAddress(from);
//					email.setCcEmailAddress(cc);;
					email.setToEmailAddress(to);
					String[] bccMail = { "support@paragondynamics.in" };
					email.setBccEmailAddress(bccMail);
					email.setBodyHtml(st.toString());
				} /*else if (flagSin == true) {
					String[] to = separtormailIds(toIds);
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);
					email.setBodyHtml(sb.toString());
				}*/

				sendMail(email, "");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
	}
	
	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}

}
