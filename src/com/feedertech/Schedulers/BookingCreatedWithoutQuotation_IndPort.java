package com.feedertech.Schedulers;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("BookingCreatedWithoutQuotation_IndPort")
public class BookingCreatedWithoutQuotation_IndPort extends MailUtility {

	private static String scheduleId;
	@Value("${scheduler.BookingCreatedWithoutQuotation.IndPort}")
	public void setScheduleId(String val) {
		BookingCreatedWithoutQuotation_IndPort.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;


	public  void runScheduleJob() throws Exception {
		Connection conn = null;
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {

			String probFile = ConfigurationProps.exportFilesPath;

			/*Properties prop = new Properties();
			InputStream input = new FileInputStream(probFile);
			prop.load(input);*/

	/*		String dbUrl = prop.getProperty("database");
			String dbUname = prop.getProperty("dbuser");
			String dbPwd = prop.getProperty("dbpassword");*/


			Class.forName("org.postgresql.Driver");
//			conn = DriverManager.getConnection(dbUrl, dbUname, dbDecPwd);

			//Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);

			//conn = jdbcTemplate.getDataSource().getConnection();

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
			psl.setString(2, "Booking w/o quoation_IndPort scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			ResultSet rs = null;
			ResultSet rs1 = null;
			PreparedStatement pst = null;
			PreparedStatement pst1 = null;
			Statement stq = null;

			String query = "delete from TEMP_FLS_SLOT_MAIL2";
			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			/*String flsquery =
							"SELECT DISTINCT vessel, voyage, service, pol, pod, fpod,   mlo, emp_name, created_date, voyage_hub, ts,Checkfpod,subSlot "
							+ "from "
							+ "( "
							+ "select DISTINCT vessel, voyage, service, pol, pod, fpod, mlo_short_name mlo, emp_name, created_date, voyage_hub, ts,mlo_code,Checkfpod,subSlot "
							+ "  from "
							+ "   ( select b.book_dtl_id,b.book_req_id ,v.vessel_name as vessel,a.voyage_no voyage,pol,pod,(case when b.FPOD <> b.pod then b.FPOD else '-' end) as fpod, "
							+ "     mlo_short_name, mlo, TO_CHAR(b.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE ,  sector_name AS service, emp_name, "
							+ "      date_part('epoch',now() - b.created_date) / 60 / 60 / 24 AS days,  date_part('epoch',now() - b.created_date) / 60 / 60 AS hrs, "
							+ "    ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub, "
							+ "    (case when b.FPOD <> b.pod then 'YES' else 'NO' end) as TS ,mlo_code, "
							+ "    (case when b.FPOD <> b.pod then b.FPOD else b.pod end) as Checkfpod,get_company(b.SUBSLOT) as subSlot "
							+ "    FROM booking_request_header a, booking_request_detail b, vessel_master v, voyage vo,  mlo_master, sector_master s, employee_master e "
							+ "   WHERE a.book_req_id = b.book_req_id AND vo.vessel_id = v.vessel_code AND   a.voyage_no = vo.voyage_id AND mlo_code = b.mlo "
							+ "        AND b.slot = 'BA1000' AND s.sector_code = vo.sector_id AND b.created_by = e.emp_id AND b.created_date::date = now()::date-1 "
							+ "        AND b.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced') and pol in ('ADANI','IJNPT','INCCU','INPAVS','INPAV','INMAA') "
							+ "  ) T "
							+ "  where (mlo_code, pol, Checkfpod)  NOT IN "
							+ "        ( SELECT DISTINCT mlo_id, pol, pod from  quotation q, quotation_port_pair pp "
							+ "           WHERE q.quotation_no = pp.quotation_no AND q.active = 'Y' AND pp.active='Y' AND now()::date-1 BETWEEN valid_from AND valid_till ) "
							+ ") T "
+ "ORDER BY vessel, voyage, service, pol, Checkfpod, mlo, emp_name";*/
			String excludeBookingsQuery = " with bookings as ( "
					+ "select * from booking_request_detail brd "
					+ "		where (get_port_iso(pol)='AEJEA' or get_port_iso(pol)='INNSA' or get_port_iso(pol)='INMUN' or get_port_iso(pol)='SAJED') and (brd.special='One-Off Rate' or brd.billing_terms='One-Off Rate') and brd.created_date::date = 		now()::date-1 AND brd.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and slot = 'BA1000' "
					+ "), excludeOneBookfromGrou as ( "
					+ "	select split_part(bookings,',',1) as excludebookings from ( "
					+ "		select count(*) "
					+ " count,string_agg(brd.book_dtl_id,',') as bookings "
					+ "		from bookings brd group by 	brd.book_req_id,get_port_iso(pol),get_port_iso(pod),get_port_iso(fpod),mlo "
					+ "	) booking where count>1 "
					+ ") "
					+ ", totalOneOffbookings as ( "
					+ "	select UNNEST(STRING_TO_ARRAY(bookingexclude.bookings, ',')) as bookings from ( "
					+ "		select count(*),string_agg(brd.book_dtl_id,',') as bookings "
					+ "		from bookings brd  group by brd.book_req_id,get_port_iso(pol),get_port_iso(pod),get_port_iso(fpod),mlo "
					+ "	) bookingexclude where count>1 "
					+ " ) "
					+ "select concat('''',string_agg(bookings, ''','''),'''')  from totalOneOffbookings where bookings not in (select *  from excludeOneBookfromGrou) ";
			
			String excludeBookings = "", excludeBookingCondition = "";
			excludeBookings = jdbcTemplate.queryForObject(excludeBookingsQuery, String.class);
			if (excludeBookings != null && !excludeBookings.isEmpty() && !excludeBookings.equals("") && excludeBookings.contains("BD")) {
				excludeBookingCondition = " bd.book_dtl_id not in ( "+excludeBookings+")";
			} else {
				excludeBookingCondition = " 1=1 ";
			}

			//String flsquery = " select distinct * from ( select v.vessel_name as vessel,bh.voyage_no voyage,s.sector_code as service,pol,pod,(case when bd.FPOD <> bd.pod then bd.FPOD else '-' end) as fpod,mlo_short_name as mlo,emp_name,TO_CHAR(bd.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,(case when bd.FPOD <> bd.pod then 'YES' else 'NO' end) as TS ,(case when bd.FPOD <> bd.pod then bd.FPOD else bd.pod end) as Checkfpod,get_company(bd.SUBSLOT) as subSlot, total_tues as totalTues, get_sailing_date(bh.voyage_no,pol,polseq::text ) sailingDate, null_or_empty((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),(select get_crr_by_booking_for_alert(book_dtl_id) order by get_crr_by_booking_for_alert limit 1)) as quotation_no, book_dtl_id, case when null_or_empty((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),(select get_crr_by_booking_for_alert(book_dtl_id) order by get_crr_by_booking_for_alert limit 1)) like 'RR%' then  coalesce(get_crr_remarks(book_dtl_id,coalesce((select  get_crr_by_booking_for_alert(book_dtl_id) order by get_crr_by_booking_for_alert limit 1),null)),null) else  coalesce(get_quotation_remarks(book_dtl_id,coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null)),null) end remarks, coalesce(get_booking_sepcial_container_remarks(book_dtl_id),null) as bookingContainerSpecial, concat(case when upper(special) like '%ONE-OFF RATE%' then 'Special updated as ONE-OFF RATE<br>' else '' end,case when upper(billing_terms) like '%ONE-OFF RATE%' then 'Billing Term updated as ONE-OFF RATE<br>' else '' end) as specialbillingStatus from booking_request_detail bd inner join booking_request_header bh on bh.book_req_id=bd.book_req_id inner join voyage vo on vo.voyage_id=bh.voyage_no inner join vessel_master v on v.vessel_code=vo.vessel_id inner join sector_master s on vo.sector_id=s.sector_code inner join employee_master e on e.emp_id=bd.created_by inner join mlo_master mlo on mlo.mlo_code=bd.mlo where "+excludeBookingCondition+" and bd.created_date::date = now()::date-1 AND bd.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and slot = 'BA1000') booking where pol in ('ADANI','IJNPT','INCCU','INPAVS','INPAV','INMAA') "
			String flsquery = " select distinct * from ( select v.vessel_name as vessel,bh.voyage_no voyage,s.sector_code as service,pol,pod,(case when bd.FPOD <> bd.pod then bd.FPOD else '-' end) as fpod,mlo_short_name as mlo,emp_name,TO_CHAR(bd.CREATED_DATE,'DD/MM/YYYY') CREATED_DATE , ( case when SEC_COMPANY_CODE='C0003' then 'SINGAPORE' else 'DUBAI' end) as voyage_hub,(case when bd.FPOD <> bd.pod then 'YES' else 'NO' end) as TS ,(case when bd.FPOD <> bd.pod then bd.FPOD else bd.pod end) as Checkfpod,get_company(bd.SUBSLOT) as subSlot, total_tues as totalTues, get_sailing_date(bh.voyage_no,pol,polseq::text ) sailingDate, coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null) as quotation_no, coalesce((select get_crr_by_booking_for_alert(book_dtl_id) order by get_crr_by_booking_for_alert limit 1),'') as crr_no, book_dtl_id, coalesce(get_quotation_remarks(book_dtl_id,coalesce((select  get_quote_by_booking_for_alert(book_dtl_id) order by get_quote_by_booking_for_alert limit 1),null)),null) remarks, coalesce(get_booking_sepcial_container_remarks(book_dtl_id),null) as bookingContainerSpecial, concat(case when upper(special) like '%ONE-OFF RATE%' then 'Special updated as ONE-OFF RATE<br>' else '' end,case when upper(billing_terms) like '%ONE-OFF RATE%' then 'Billing Term updated as ONE-OFF RATE<br>' else '' end) as specialbillingStatus from booking_request_detail bd inner join booking_request_header bh on bh.book_req_id=bd.book_req_id inner join voyage vo on vo.voyage_id=bh.voyage_no inner join vessel_master v on v.vessel_code=vo.vessel_id inner join sector_master s on vo.sector_id=s.sector_code inner join employee_master e on e.emp_id=bd.created_by inner join mlo_master mlo on mlo.mlo_code=bd.mlo where "+excludeBookingCondition+" and bd.total_tues>0 and bd.remarks not ilike '%NIL Loading%' and bd.created_date::date = now()::date-1 AND bd.flag in ('0','1') and billing_terms not in ('DF','SWAP','Not to be Invoiced')  and slot = 'BA1000') booking where pol in ('ADANI','IJNPT','INCCU','INPAVS','INPAV','INMAA') ";

			String insertquery = "insert into TEMP_FLS_SLOT_MAIL2 (vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,created_date,fpod,ts,subslot,quotation_no,book_dtl_id,sailingDate,remarks,container_special_con,total_tues,special_billing_status,crr_no) VALUES (?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?,?,?,?,?,?)";

			pst = conn.prepareStatement(flsquery);

			rs = pst.executeQuery();

			while (rs.next()) {
				PreparedStatement pstinsert = conn.prepareStatement(insertquery);
				pstinsert.setString(1, rs.getString("vessel"));
				pstinsert.setString(2, rs.getString("voyage"));
				pstinsert.setString(3, rs.getString("service"));
				pstinsert.setString(4, rs.getString("pol"));
				pstinsert.setString(5, rs.getString("pod"));
				pstinsert.setString(6, rs.getString("mlo"));
				pstinsert.setString(7, rs.getString("voyage_hub"));
				pstinsert.setString(8, rs.getString("emp_name"));
				pstinsert.setString(9, rs.getString("CREATED_DATE"));
				pstinsert.setString(10, rs.getString("FPOD"));
				pstinsert.setString(11, rs.getString("TS"));
				pstinsert.setString(12, rs.getString("subslot"));
				pstinsert.setString(13, rs.getString("quotation_no"));
				pstinsert.setString(14, rs.getString("book_dtl_id"));
				pstinsert.setTimestamp(15, rs.getTimestamp("sailingDate"));
				pstinsert.setString(16, rs.getString("remarks"));
				pstinsert.setString(17, rs.getString("bookingContainerSpecial"));
				pstinsert.setInt(18, rs.getInt("totalTues"));
				pstinsert.setString(19, rs.getString("specialbillingStatus"));
				pstinsert.setString(20, rs.getString("crr_no"));
				pstinsert.execute();
				pstinsert.close();
			}
			pst.close();
			rs.close();

			Email email = new Email();
			String[] cc = {"Makhdoom@marsaocean.com"};
			email.setCcEmailAddress(cc);
			PreparedStatement psEmail = null;
			ResultSet rsEmail = null;

			psEmail = conn.prepareStatement("select distinct VESSEL from TEMP_FLS_SLOT_MAIL2");
			rsEmail = psEmail.executeQuery();
			String checkHub="";
			String vessel = "";
			
			while (rsEmail.next()) {
				boolean flag = false;
				boolean flagforQuotation = false;
				boolean sector = false;
				StringBuffer st = new StringBuffer();
				StringBuffer sbNew = new StringBuffer();
				
				vessel = rsEmail.getString(1);
				int count = 0;
				String countQuery = "SELECT count(*) FROM TEMP_FLS_SLOT_MAIL2 where vessel = ? and quotation_no is null  ";
				PreparedStatement pstNew = conn.prepareStatement(countQuery);
				pstNew.setString(1, rsEmail.getString(1));

				ResultSet rsNew = pstNew.executeQuery();

				while (rsNew.next()) {
					count = rsNew.getInt("count") ;
				}
				if (count>0) {
				st.append("<html><body>");
				st.append(
						"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
								+ "The following Bookings are Created but quotation not yet created in the system</b></FONT></td></tr></TABLE><br> ");

				st.append(
						"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: yellow;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TEUS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Sailing Date</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Special Container Available Remarks</b></font></TD>"
								+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>ONE OFF STATUS</b></font></TD>"
								+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>CRR NO</b></font></TD>"
								+ "</TR>");

				String finalquery = "SELECT distinct  vessel,voyage,pol,service,created_by,TO_CHAR(CREATED_DATE,'DD/MM/YYYY') as CREATED_DATE,MLO,pod,voyage_hub,fpod,ts,subslot,sailingDate,container_special_con,total_tues,special_billing_status,crr_no FROM TEMP_FLS_SLOT_MAIL2 where vessel = ? and quotation_no is null order by vessel,voyage,pol,pod,MLO,subslot";
				PreparedStatement pst3 = conn.prepareStatement(finalquery);
				pst3.setString(1, rsEmail.getString(1));
				ResultSet rs3 = pst3.executeQuery();
				while (rs3.next()) {
					checkHub="";
					st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("vessel")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("service")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pol")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("fpod")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("MLO")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("subslot")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("total_tues")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("created_by")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("CREATED_DATE")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage_hub")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("ts")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("sailingDate")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("container_special_con")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("special_billing_status")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("crr_no")
							 + "</font></TD></TR>");
					flag = true;
					email.setSubject("Booking Created Without Valid Quotation for (MARSALINER)- " + rs3.getString("vessel") + " - "
							+ rs3.getString("voyage"));
							checkHub = rs3.getString("voyage_hub");
							
							if(rs3.getString("service").equalsIgnoreCase("COLOMBO COCHIN GULF SERVICE") || rs3.getString("service").equalsIgnoreCase("INDIA WEST COAST SERVICE")){
								sector = true;
							}
				}
				st.append("</table></body></html>");
				rs3.close();
				pst3.close();
			}
			
				int count1 = 0;
				String countQuery1 = "SELECT count(*) from TEMP_FLS_SLOT_MAIL2 tfl where vessel= ? and quotation_no is not null  and ((oog_check=true and oog_charge='NO') or (imco_check=true and imco_charge='NO') or (flexi_check=true and flexi_charge='NO') or (reefer_check=true and reefer_charge='NO')) ";
				PreparedStatement pst2 = conn.prepareStatement(countQuery1);
				pst2.setString(1, vessel);

				ResultSet rs2 = pst2.executeQuery();

				while (rs2.next()) {
					count1 = rs2.getInt("count") ;
				}
				if (count1>0) {
				sbNew = createEmailNew(vessel, conn);
				st.append(sbNew);
				flagforQuotation = true;
				if (flag == false && flagforQuotation == true) {
					String toMailQuery = "SELECT distinct  vessel,voyage,pol,service,created_by,TO_CHAR(CREATED_DATE,'DD/MM/YYYY') as CREATED_DATE,MLO,pod,voyage_hub,fpod,ts,subslot,total_tues,quotation_no,book_dtl_id,oog_check,imco_check,flexi_check,reefer_check,oog_charge,imco_charge,flexi_charge,reefer_charge,sailingDate FROM TEMP_FLS_SLOT_MAIL2 where vessel = ?  and quotation_no is not null  and null_or_empty(remarks)=false order by vessel,voyage,pol,pod,MLO,subslot limit 1 ";
					PreparedStatement pstNew2 = conn.prepareStatement(toMailQuery);
					pstNew2.setString(1, vessel);
					ResultSet rsNew2 = pstNew2.executeQuery();
					while (rsNew2.next()) {
						if(rsNew2.getString("service").equalsIgnoreCase("COLOMBO COCHIN GULF SERVICE") || rsNew2.getString("service").equalsIgnoreCase("INDIA WEST COAST SERVICE")){
							sector = true;
						}	
						email.setSubject("Booking Created Without Valid Quotation for (MARSALINER) - " + rsNew2.getString("vessel") + " - " + rsNew2.getString("voyage"));				
					}
				}
				}
				

				String from = "appsupport@marsaocean.com";

				 String toIds ="";
				 String emailids1 ="";

				/* if("DUBAI".equalsIgnoreCase(checkHub)){
				 toIds = "appsupport@marsaocean.com,support@paragondynamics.in";
				 }else if ("SINGAPORE".equalsIgnoreCase(checkHub)){
				   toIds = "support@paragondynamics.in,sales@paragondynamics.in.sg,csr@paragondynamics.in.sg";,"marsafeeders@gmail.com","sgopes@gmail.com"
				}*/
				 if(sector == true){
		 				toIds = "support@paragondynamics.in";
				 }else{
		 				toIds = "support@paragondynamics.in";

				 }
				//toIds = "shailaja@simatech.in,support@paragondynamics.in";
				 //toIds = "sureshchann@gmail.com";
				String[] to = separtormailIds(toIds);
				 to= new String[0];
				

				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				System.out.println(st.toString());
				email.setBodyHtml(st.toString());
				String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
				email.setBccEmailAddress(bccMail);
				if (flag == true ||  flagforQuotation == true) {
					//sendMail(email, "");
				}
				
				String finalstring="";
				for (int i = 0; i<to.length; i++) {
					finalstring += to[i]+",";
					}
				finalstring = finalstring.substring(0,finalstring.length()-1);
//				System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

  			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
			" values (?,?,?,?,now()) ";

			 PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			 pstInsert.setString(1, email.getSubject());
			 pstInsert.setString(2, email.getFromEmailAddress());
		     pstInsert.setString(3, finalstring);
			 pstInsert.setString(4, "N");
			 int affectedRows = pstInsert.executeUpdate();
//			 System.out.println(affectedRows + " row(s) affected !!");
			 pstInsert.close();


			}
			rsEmail.close();
			psEmail.close();

			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Booking w/o quoation_IndPort scheduler end");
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
	
	public static StringBuffer  createEmailNew(String vessel, Connection conn)
			throws Exception {
		StringBuffer sb = new StringBuffer();
		try{
			String finalquery = "SELECT distinct  vessel,voyage,pol,service,created_by,TO_CHAR(CREATED_DATE,'DD/MM/YYYY') as CREATED_DATE,MLO,pod,voyage_hub,fpod,ts,subslot,total_tues,quotation_no,book_dtl_id,oog_check,imco_check,flexi_check,reefer_check,oog_charge,imco_charge,flexi_charge,reefer_charge,sailingDate,remarks,container_special_con,total_tues,special_billing_status,quotation_no FROM TEMP_FLS_SLOT_MAIL2 where vessel = ?  and quotation_no is not null  and null_or_empty(remarks)=false order by vessel,voyage,pol,pod,MLO,subslot";
			PreparedStatement pst3 = conn.prepareStatement(finalquery);
			pst3.setString(1, vessel);

			ResultSet rs3 = pst3.executeQuery();
	
			sb.append("<br><br><html><body>");
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "The following Bookings are Created with quotation and missing surcharge details.</b></FONT></td></tr></TABLE><br> ");

			sb.append(
					"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
							+ "<TR style='background-color: yellow;'>"
							+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SERVICE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POD</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</font></td>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUB SLOT</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TEUS</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_BY</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CREATED_DATE</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>VOYAGE_HUB</b></font></TD>"
							+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>TS</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>Remarks</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>Special Container Available Remarks</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>Quotation No</b></font></TD>"
							+ "<TD align='center'  width='25%' height='22' ><FONT face=Verdana size=2><b>ONE OFF STATUS</b></font></TD>"
							+ "</TR>");

			while (rs3.next()) {
				  sb.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("vessel")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("service")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pol")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("pod")
								+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("fpod")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("MLO")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("subslot")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("total_tues")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("created_by")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("CREATED_DATE")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("voyage_hub")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("ts")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("remarks")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("container_special_con")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("quotation_no")
							+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
							+ rs3.getString("special_billing_status")
							 + "</font></TD></TR>");
				  
				}

		sb.append("</table></body></html>");

		}catch(Exception e){
			e.printStackTrace();
		}
		return sb;
	}

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}
}