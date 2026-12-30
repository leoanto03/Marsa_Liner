package com.feedertech.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.annotation.PostConstruct;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;


@Component("TransPendingList")
public class TransPendingList extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;	
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.TransPendingList}")
	public void setScheduleId(String val) {
		TransPendingList.scheduleId = val;
	}
	
	@PostConstruct
	public void schedulerBeanLoaded() {

	    System.out.println("============================================================");
	    System.out.println("### TRANSPENDINGLIST BEAN CREATED BY SPRING ###");
	    System.out.println("Time       : " + new java.util.Date());
	    System.out.println("scheduleId : " + scheduleId);
	    System.out.println("Thread     : " + Thread.currentThread().getName());
	    System.out.println("============================================================");
	}
	

	public void runScheduleJob() throws Exception {
		
		 System.out.println("============================================================");
		    System.out.println("######## TRANSPENDINGLIST CRON FIRED ########");
		    System.out.println("Time       : " + new java.util.Date());
		    System.out.println("scheduleId : " + scheduleId);
		    System.out.println("Thread     : " + Thread.currentThread().getName());
		    System.out.println("Thread ID  : " + Thread.currentThread().getId());
		    System.out.println("Java       : " + System.getProperty("java.version"));
		    System.out.println("Java Home  : " + System.getProperty("java.home"));
		    System.out.println("============================================================");
		
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;
			
			System.out.println("STEP 01: Configuration loaded");
			System.out.println("STEP 01.1: DB configured = " + (db != null && !db.trim().isEmpty()));
			System.out.println("STEP 01.2: DB user = " + user);
			System.out.println("STEP 01.3: Password configured = "
			        + (password != null && !password.trim().isEmpty()));
			System.out.println("STEP 01.4: DB URL = " + db);

		try {
			System.out.println("TransPendingList####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
			
			   System.out.println("STEP 1: runScheduleJob() entered");
			    System.out.println("Current time: " + new java.util.Date());
			    System.out.println("scheduleId: " + scheduleId);
			    System.out.println("Thread: " + Thread.currentThread().getName());

			    System.out.println("STEP 2: Creating DB connection");

			
			    System.out.println("STEP 02: Loading PostgreSQL JDBC driver");

			    Class.forName("org.postgresql.Driver");

			    System.out.println("STEP 02.1: PostgreSQL JDBC driver loaded successfully");

			    System.out.println("STEP 03: Attempting DB connection");

			    conn = DriverManager.getConnection(db, user, password);

			    System.out.println("STEP 03.1: DB connection SUCCESS");

			    System.out.println("STEP 03.2: DB autoCommit = " + conn.getAutoCommit());
			
			/*String schedularSeqId = null;
			ResultSet rsSeq=null;
			PreparedStatement pslSeq=conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
			rsSeq= pslSeq.executeQuery();
			while(rsSeq.next()){
				schedularSeqId = rsSeq.getString("scheduler_id");
			}*/
			 String ip ;
			 
			 System.out.println("STEP 04: Determining server local IP");
			 
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				  System.out.println("STEP 04.1: Server IP = " + ip);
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
			
			System.out.println("STEP 05: Preparing scheduler START log");
			System.out.println("STEP 05.1: scheduleId = " + scheduleId);
			System.out.println("STEP 05.2: schedulerSeqId = " + schedularSeqId);
			System.out.println("STEP 05.3: server IP = " + ip);

		    System.out.println("STEP 05.4 : Preparing schedulerinfo_log INSERT");

			PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "TransPendingList scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
		//	psl.execute();

			  int affectedRows1 = psl.executeUpdate();

			  System.out.println("STEP 05.5: START scheduler log inserted");
			  System.out.println("STEP 05.6: START log affected rows = "
			          + affectedRows1);
			    
			StringBuffer st = new StringBuffer();
			Email email = new Email();

			String checkcount=	"select count(*) countdta,flag,TRANSHIPMENT_DTL_ID from (select a.TRANSHIPMENT_DTL_ID, "
				+ " b.flag,coalesce(a.M20,0)-coalesce(bM20,0) M20,coalesce(M40,0)-coalesce(bM40,0) M40,coalesce(M45,0)-coalesce(bM45,0) M45,coalesce(D20,0)-coalesce(bD20,0) D20,coalesce(D40,0)-coalesce(bD40,0) D40,coalesce(D45,0)-coalesce(bD45,0) D45, "
				+ "coalesce(a.R20,0)-coalesce(bR20,0) R20,coalesce(R40,0)-coalesce(bR40,0) R40,coalesce(OOG20,0)-coalesce(bOOG20,0) OOG20,coalesce(OOG40,0)-coalesce(bOOG40,0) OOG40,coalesce(RI20,0)-coalesce(bRI20,0) RI20,coalesce(RI40,0)-coalesce(bRI40,0) RI40, "
				+ "coalesce(a.MH40,0)-coalesce(bMH40,0) MH40,coalesce(DH40,0)-coalesce(bDH40,0) DH40,coalesce(RH40,0)-coalesce(bRH40,0) RH40,coalesce(DI20,0)-coalesce(bDI20,0) DI20,coalesce(DI40,0)-coalesce(bDI40,0) DI40,coalesce(MI20,0)-coalesce(bMI20,0) MI20, "
				+ "coalesce(a.MI40,0)-coalesce(bMI40,0) MI40,  coalesce(WEIGHT,0)-coalesce(bWEIGHT,0) WEIGHT, coalesce(oog_slot_loss,0)-coalesce(boog_slot_loss,0) oog_slot_loss from (select booking_req_dtl_id,TRANSHIPMENT_DTL_ID,ls.M20,  ls.M40,  ls.M45,  ls.D20,  ls.D40,  ls.D45,  ls.R20,  ls.R40,  ls.OOG20,  ls.OOG40,  ls.RI20,  ls.RI40, ls.MH40,  ls.DH40,  ls.RH40,  ls.DI20,  ls.DI40,  ls.MI20,  ls.MI40,    ls.NO_OF_TEUS TOTAL_TUES,  ls.TOTAL_WEIGHT WEIGHT, ls.OOG_SLOT_LOSS        from      TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,loading_summary ls "
				+ "where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and dtl.booking_req_dtl_id=ls.book_dtl_id and TRANSHIPMENT_DTL_ID=? ) A     left join "
				+ "(select    flag,TRANSHIPMENT_DTL_ID,sum(coalesce(ls.M20,0)) bM20,coalesce(sum(ls.M40),0) bM40, "
				+ "coalesce(sum(ls.M45),0) bM45, "
				+ "coalesce(sum(ls.D20),0) bD20,coalesce(sum(ls.D40),0) bD40,coalesce(sum(ls.D45),0) bD45, "
				+ "coalesce(sum(ls.R20),0) bR20,coalesce(sum(ls.R40),0) bR40,coalesce(sum(ls.OOG20),0) bOOG20,coalesce(sum(ls.OOG40),0) bOOG40,coalesce(sum(ls.RI20),0) bRI20,coalesce(sum(ls.RI40),0) bRI40,coalesce(sum(ls.MH40),0) bMH40, "
				+ "coalesce(sum(ls.DH40),0) bDH40,coalesce(sum(ls.RH40),0) bRH40,coalesce(sum(ls.DI20),0) bDI20,coalesce(sum(ls.DI40),0) bDI40,coalesce(sum(ls.DI45),0) bDI45,coalesce(sum(ls.MI20),0) bMI20,coalesce(sum(ls.MI40),0) bMI40 "
				+ ",coalesce(sum(ls.TOTAL_WEIGHT),0) bweight,coalesce(sum(ls.oog_slot_loss),0) boog_slot_loss "
				+ "from  (select BD.trans_flag flag,BD.TRANSHIPMENT_DTL_ID,ls.M20,ls.M40,ls.M45,ls.D20,ls.D40,ls.D45,ls.R20,ls.R40,ls.OOG20,ls.OOG40,ls.RI20,ls.RI40,ls.MH40,ls.DH40,ls.RH40,ls.DI20, ls.DI40,ls.DI45,ls.MI20,ls.MI40,ls.TOTAL_WEIGHT,ls.oog_slot_loss from   BOOKING_REQUEST_DETAIL BD "
				+ "inner join loading_summary ls on ls.BOOK_DTL_ID=BD.BOOK_DTL_ID where BD.approved_by is not null and  BD.approved_by<>'' "
				+ "union "
				+ "select  ls.trans_flag flag,ls.TRANSHIPMENT_DTL_ID,ls.M20,ls.M40,ls.M45,ls.D20,ls.D40,ls.D45,ls.R20,ls.R40,ls.OOG20,ls.OOG40,ls.RI20,ls.RI40,ls.MH40,ls.DH40,ls.RH40,ls.DI20, "
				+ "ls.DI40,ls.DI45,ls.MI20,ls.MI40,BD.TOTAL_WEIGHT,ls.oog_slot_loss from   BOOKING_REQUEST_DETAIL ls "
				+ "left join loading_summary BD on ls.BOOK_DTL_ID=BD.BOOK_DTL_ID where  ls.approved_by is null or  ls.approved_by='' "
				+ ") ls where ls.flag =? and TRANSHIPMENT_DTL_ID=? "
				+ " group by TRANSHIPMENT_DTL_ID ,ls.flag  ) B "
				+ " on (B.TRANSHIPMENT_DTL_ID=A.TRANSHIPMENT_DTL_ID) ) R where m20 <=0 and m40 <=0   and m45 <=0 "
				+ "and  d20 <=0 and d40 <=0   and d45 <=0 and r20<=0 and r40<=0 and oog20<=0 and oog40<=0 and ri20<=0 and ri40<=0 group by  flag,TRANSHIPMENT_DTL_ID ";
				
				st.append("<html><body>");
				st.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "</b></FONT></td></tr></TABLE><br> ");
 			st.append(
								"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: yellow;'>"
									+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE NO</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT1</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT2</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT3</b></font></TD>"
										+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT4</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></td>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DT</b></font></TD>"
	 
						+ "</TR>");



 			 
			String finalquery = "select voyage_port.ETA,date_part('day', age(current_date,sailing_dt::date)) delaydate,(case when flag12=0 then 'FLAG12'" + " when flag23=0 then 'FLAG23' "
					+ " when flag34=0 then 'FLAG34' "
					+ " when flag4f=0 then 'FLAG4F' end) tsflag ,transhipment_dtl_id,loading_id,sec_company_code,voyage_no,loading_summary.pol,pot1,transhipment_request_detail.pot2,transhipment_request_detail.pot3, "
					+ "transhipment_request_detail.pot4,loading_summary.fpod,mlo_short_name customer,slot,sub_slot,stack stack,to_char(loading_summary.sailing_dt,'dd/MM/YYYY') sailing_dt,invoice_no,to_char(invoice_dt,'dd/MM/YYYY') invoice_dt from transhipment_request_detail "
					+ "inner join transhipment_request_header on transhipment_request_header.book_req_id=transhipment_request_detail.book_req_id "
					+ "inner join loading_summary on loading_summary.book_dtl_id=transhipment_request_detail.booking_req_dtl_id "
					+ "left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no=loading_id "
					+ "left join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no=bill_of_lading_hdr.bl_no " + "inner join  voyage on voyage.voyage_id=loading_summary.voyage_id "
					+"  inner join  voyage_port on voyage.voyage_id=voyage_port.voyage_id and loading_summary.pod=from_port_id and loading_summary.pod_seq::int =voyage_port.port_sequence"
					+ " inner join sector_master on sector_code=voyage.sector_id " + "inner join mlo_master on mlo_code=loading_summary.mlo "
					+ " where     (flag4f =0 or flag34 =0 or  flag23 =0 or  flag12 =0 or   flag01  =0) " + " and  pot1<>transhipment_request_detail.fpod "
					+ "and date_part('day', age(current_date,sailing_dt::date))>=7 and  sailing_dt::date >= to_date('31/12/2021','dd/mm/yyyy') and sec_company_code='C0001' and slot='BA1000' order by sailing_dt::date asc";

			finalquery = "select voyage_port.ETA,ABS(DATEDIFF('day',current_date,to_date(coalesce(to_char((voyage_port.eta  +interval '1h' * berth_hour +interval '1h' * voyage_port.stay_hrs "
					+ " + interval '1m' * berth_min  + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (voyage_port.eta ,'dd/mm/yyyy hh24:mi')), 'dd/mm/yyyy hh24:mi'))) "
					+ " delaydate,(case when flag12=0 then 'FLAG12' when flag23=0 then 'FLAG23' when flag34=0 then 'FLAG34' when flag4f=0 then 'FLAG4F' end) tsflag, "
					+ " transhipment_dtl_id,loading_id,sec_company_code,voyage_no,loading_summary.pol,pot1,transhipment_request_detail.pot2,transhipment_request_detail.pot3, "
					+ " transhipment_request_detail.pot4,loading_summary.fpod,mlo_short_name customer,slot,sub_slot,stack stack, coalesce(to_char((voyage_port.eta  +interval "
					+ " '1h' * berth_hour   +interval '1h' * voyage_port.stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'), "
					+ " to_char (voyage_port.eta ,'dd/mm/yyyy hh24:mi')) sailing_dt,invoice_no,to_char(invoice_dt,'dd/MM/YYYY') invoice_dt, "
					+ " (case "
					+ "	when (flag12=0 and transhipment_request_detail.total_tues -(select sum(brd.total_tues) from booking_request_detail brd where flag::int=2 and  brd.transhipment_dtl_id=transhipment_request_detail.transhipment_dtl_id)!=transhipment_request_detail.total_tues) "
					+ "	or (flag23=0 and transhipment_request_detail.total_tues -(select sum(brd.total_tues) from booking_request_detail brd where flag::int=3 and  brd.transhipment_dtl_id=transhipment_request_detail.transhipment_dtl_id)!=transhipment_request_detail.total_tues) "
					+ "	or (flag34=0 and transhipment_request_detail.total_tues -(select sum(brd.total_tues) from booking_request_detail brd where flag::int=4 and  brd.transhipment_dtl_id=transhipment_request_detail.transhipment_dtl_id)!=transhipment_request_detail.total_tues) "
					+ "	or (flag4f=0 and transhipment_request_detail.total_tues -(select sum(brd.total_tues) from booking_request_detail brd where flag::int=5 and  brd.transhipment_dtl_id=transhipment_request_detail.transhipment_dtl_id)!=transhipment_request_detail.total_tues) "
					+ " then 'Partial' else 'Pending' end) assignStatus,loading_summary.no_of_teus as totalteus  "
					+ " from transhipment_request_detail "
					+ " inner join transhipment_request_header on transhipment_request_header.book_req_id=transhipment_request_detail.book_req_id "
					+ " inner join loading_summary on loading_summary.book_dtl_id=transhipment_request_detail.booking_req_dtl_id "
					+ " left join bill_of_lading_hdr on bill_of_lading_hdr.loading_no=loading_id "
					+ " left join singleinvoice_bl_dtl on singleinvoice_bl_dtl.bl_no=bill_of_lading_hdr.bl_no "
					+ " inner join  voyage on voyage.voyage_id=loading_summary.voyage_id "
					+ " inner join  voyage_port on voyage.voyage_id=voyage_port.voyage_id and loading_summary.pod=from_port_id and loading_summary.pod_seq::int =voyage_port.port_sequence inner join sector_master on sector_code=voyage.sector_id "
					+ " inner join mlo_master on mlo_code=loading_summary.mlo "
					+ " where (flag4f =0 or flag34 =0 or  flag23 =0 or  flag12 =0 or   flag01  =0) and  pot1<>transhipment_request_detail.fpod and "
					+ " ABS(DATEDIFF('day',current_date,to_date(coalesce(to_char((voyage_port.eta  +interval '1h' * berth_hour   +interval '1h' * voyage_port.stay_hrs + interval "
					+ " '1m' * berth_min  + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (voyage_port.eta ,'dd/mm/yyyy hh24:mi')), 'dd/mm/yyyy hh24:mi')))>=7 and "
					+ " to_date(coalesce(to_char((voyage_port.eta  +interval '1h' * berth_hour   +interval '1h' * voyage_port.stay_hrs + interval '1m' * berth_min  + interval "
					+ " '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (voyage_port.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi') > to_date('31/12/2024','dd/mm/yyyy') "
					+ " and sec_company_code='C0001' and slot='BA1000' order by to_date(coalesce(to_char((voyage_port.eta  +interval '1h' * berth_hour   +interval '1h' * voyage_port.stay_hrs + interval '1m' * berth_min  + interval "
					+ " '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (voyage_port.eta ,'dd/mm/yyyy hh24:mi')),'dd/mm/yyyy hh24:mi') asc ";

			boolean flag = false;
			 
			st = new StringBuffer();

			
			HSSFWorkbook wb = new HSSFWorkbook();
			HSSFSheet sheet1 = wb.createSheet("List");
			sheet1.setZoom(4, 5);
			HSSFRow header = sheet1.createRow((short) 0);
			HSSFCellStyle style = wb.createCellStyle();
			HSSFFont font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			HSSFCell cell = header.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("T/S Pending List to be assigned for More than 7 days-MARSALINER");

			sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 11));

			// HSSFFooter footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
			HSSFPrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 75);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			HSSFRow row1 = sheet1.createRow((short) 1);
			// Or do it on one line.
			HSSFCellStyle style1 = wb.createCellStyle();
			style1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			
			
			setHeading(wb, style);

			HSSFCell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style);
			cell1.setCellValue("VOYAGE NO");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style);
			cell1.setCellValue("POL");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(style);
			cell1.setCellValue("POT1");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style);
			cell1.setCellValue("POT2");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(style);
			cell1.setCellValue("POT3");
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(style);
			cell1.setCellValue("POT4");
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(style);
			cell1.setCellValue("FPOD");
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(style);
			cell1.setCellValue("CUSTOMER");
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(style);
			cell1.setCellValue("SAILING DT");
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(style);
			cell1.setCellValue("Total Teus");
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(style);
			cell1.setCellValue("ETA");
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(style);
			cell1.setCellValue("DELAY");
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(style);
			cell1.setCellValue("ASSIGN STATUS");
			
			
			HSSFRow hssfRow = null;
			st.append("<html><body>");
			st.append(
				"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "</b></FONT></td></tr></TABLE><br> ");
			st.append(
							"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
								+ "<TR style='background-color: yellow;'>"
								+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE NO</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT1</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT2</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT3</b></font></TD>"
									+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>POT4</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></td>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>CUSTOMER</b></font></TD>"
								+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SAILING DT</b></font></TD>"
 
					+ "</TR>");



			 
			 



		PreparedStatement  pst3 = conn.prepareStatement(finalquery);
		System.out.println("STEP 06.1: finalquery PreparedStatement created");
		
		System.out.println("STEP 06.2: Executing finalquery");
		ResultSet  rs3 = pst3.executeQuery();
		
		
		System.out.println("STEP 06.3: finalquery executed SUCCESSFULLY");
		//int rowCount = rs3.getRow();

		   flag=false;
		   int p1 = 2;
		while (rs3.next()) {
			int count=0;
			PreparedStatement pst4 = conn.prepareStatement(checkcount);
			pst4.setString(1, checkData(rs3.getString("transhipment_dtl_id")));
			pst4.setString(2, checkData(rs3.getString("tsflag")));
			pst4.setString(3, checkData(rs3.getString("transhipment_dtl_id")));
			ResultSet rs4 = pst4.executeQuery();
			while (rs4.next()) {
				count=rs4.getInt("countdta");
			}
			pst4.close();
			rs4.close();
			if(count==0){
				
		
		st.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("voyage_no"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("pol"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("pot1"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("pot2"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("pot3"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("pot4"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("fpod"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("customer"))+
					"</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+checkData(rs3.getString("sailing_dt"))+
					"</font></TD></TR>");
					flag=true;
					
					hssfRow = sheet1.createRow((short) p1);

					cell = hssfRow.createCell((short) 0);
					cell.setCellValue(checkData(rs3.getString("voyage_no")));

					cell = hssfRow.createCell((short) 1);
					cell.setCellValue(checkData(rs3.getString("pol")));
					cell = hssfRow.createCell((short) 2);
					cell.setCellValue(checkData(rs3.getString("pot1")));

					cell = hssfRow.createCell((short) 3);
					cell.setCellValue(checkData(rs3.getString("pot2")));
					cell = hssfRow.createCell((short) 4);
					cell.setCellValue(checkData(rs3.getString("pot3")));
					cell = hssfRow.createCell((short) 5);
					cell.setCellValue(checkData(rs3.getString("pot4")));
					cell = hssfRow.createCell((short) 6);
					cell.setCellValue(checkData(rs3.getString("fpod")));
					cell = hssfRow.createCell((short) 7);
					cell.setCellValue(checkData(rs3.getString("customer")));
					cell = hssfRow.createCell((short) 8);
					cell.setCellValue(checkData(rs3.getString("sailing_dt")));
					cell = hssfRow.createCell((short) 9);
					cell.setCellStyle(style1);
					cell.setCellValue(checkData(rs3.getString("totalteus")));
					cell = hssfRow.createCell((short) 10);
					cell.setCellValue(checkData(rs3.getString("ETA")));
					cell = hssfRow.createCell((short) 11);
					cell.setCellValue(checkData(rs3.getString("delaydate")));
					cell = hssfRow.createCell((short) 12);
					cell.setCellValue(checkData(rs3.getString("assignStatus")));
					p1++;
			}else{
				PreparedStatement pst5 = conn.prepareStatement("update transhipment_request_detail set "+rs3.getString("tsflag")+"=1 where   transhipment_dtl_id='"+rs3.getString("transhipment_dtl_id")+"'");
				pst5.executeUpdate();
				pst5.close();
			}
			
		}
		st.append("</table></body></html>");
		
		String path = ConfigurationProps.exportFilesPath;
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path + "PENDING LIST.xls");

		wb.write(fileOut);
		fileOut.close();
		System.out.println("Row count is flag:"+flag);


			rs3.close();
			pst3.close();
		
		String from = "appsupport@marsaocean.com";

		String[] to = {"Kausalya@marsagrp.com"};

		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setBodyHtml("");
		email.setSubject("T/S Pending List to be assigned for More than 7 days-(MARSALINER)");

		System.out.println("STEP 10: Preparing email");
		System.out.println("STEP 10.1: Email subject = "
		        + email.getSubject());
		System.out.println("STEP 10.2: Email from = "
		        + email.getFromEmailAddress());
		System.out.println("STEP 10.3: Attachment = "
		        + path + "PENDING LIST.xls");
		System.out.println("STEP 10.4: Calling MailUtility.sendMail()");
		
		sendMail(email, path + "PENDING LIST.xls");
		
		System.out.println("STEP 10.5: MailUtility.sendMail() RETURNED SUCCESSFULLY");
		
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
	 System.out.println("STEP 12: Preparing scheduler END log");
	 
	 int affectedRows = pstInsert.executeUpdate();
	 System.out.println(affectedRows + " row(s) affected !!");
	 pstInsert.close();
	 
	 ///// make the t/s loadings reflect in ts booking table for mismatch ////
	 ////below update part not related to this scheduler///
	 ////this triggers loading summary to update for t/s records alone///
	 PreparedStatement pst5 = conn.prepareStatement("update loading_summary set total_weight =total_weight  where flag::int<=1 and pod<>fpod and book_dtl_id in(select book_dtl_id from bk.loading_summary ls where ls.book_dtl_id like 'CBD%' and tt::date>=(now()-interval '1 day')::date and flag::int<=1 and pod<>fpod and ta='I') ");
		pst5.executeUpdate();
		pst5.close();
		
	 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
		psl.setString(1, scheduleId);
		psl.setString(2, "TransPendingList scheduler end");
		psl.setString(3, schedularSeqId);
		psl.setString(4, ip);
		psl.execute();
		
		psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
		psl.setString(1, scheduleId);
		psl.execute();
		conn.close();
		String msg ="Success";
		schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );


		System.out.println("TransPendingList####COMPLETED####");
			} catch (Exception e) {
				System.out.println("TransPendingList####ERROR####");
				e.printStackTrace();
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
				throw e;
			}finally{
				conn.close();
			}
		
}
public static String checkData(String value) {
	try {
		value = value == null || value.isEmpty() || value.equals("null") ? "" : value;
	} catch (Exception e) {
		value = "";
	}

	return value;
}



private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
	HSSFFont font = wb.createFont();
	font.setColor(HSSFColor.BLACK.index);
	font.setFontName("Arial");
	font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 9);
	cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	cellStyle.setFont(font);
	cellStyle.setWrapText(true);

}

}