package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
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

@Component("ROBCODMailSent")
public class ROBCODMailSent extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.robcodpendingalert}")
	public void setScheduleId(String val) {
		ROBCODMailSent.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

		try {
			System.out.println("ROBCOD Pending ####START####");
			// conn = jdbcTemplate.getDataSource().getConnection();
			conn = DriverManager.getConnection(db, user, password);

			/*
			 * String schedularSeqId = null; ResultSet rsSeq=null;
			 * PreparedStatement
			 * pslSeq=conn.prepareStatement(SchedulerQueryUtil.
			 * Generate_Sch_seq); rsSeq= pslSeq.executeQuery();
			 * while(rsSeq.next()){ schedularSeqId =
			 * rsSeq.getString("scheduler_id"); }
			 */
			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "ROBCODMailSent scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			StringBuffer st = new StringBuffer();
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy')  ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}

			Email email = new Email();

			st.append("MARSALINER ROB/COD Pending Alert \n\n");

			/*String finalquery = " select rob_id as robNo, rob_code as robCode, vessel,tues_20 as unit20,tues_40 as unit40, container_num as container,"
					+ "case when chargeable_to = '1' then 'Customer' "
					+ " when chargeable_to ='2' then 'Agent' when chargeable_to ='3' then 'MARSALINER' end as charge,rob_reason as robReason,"
					+ "COALESCE (rob_cost,0.00) as robCost , case when trade ='1' then 'Approved' when trade ='2' then 'Rejected' "
					+ " when null_or_empty(trade) then 'Pending' end as trade, approver_cmmnts as comments,"
					+ "cstmr_name as mlo,(select mlo_name from mlo_master where mlo_code = cstmr_name) as mloName, "
					+ "(select emp_name from employee_master where emp_id =created_by) as createdBy,"
					+ " to_char(created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, empty_laden as emptyLaden,"
					+ "voyage,to_char(sailing_date,'dd/mm/yyyy') as sailingDate, to_char(approved_reject_date,'dd/mm/yyyy') as approvedDate,"
					+ "approved_reject_by as approvedBy, COALESCE (cod_fee,0.00) as codFee,payer,(select payer_name from payer_master "
					+ "where payer_code = payer), slot as slotId ,(select mlo_name from mlo_master where mlo_code = slot) as slotName,"
					+ "get_sector(voyage) sectorId,rob_pending_reason(rob_code) reason  from rob_cod where trade ='1' "
					+ " and strpos((select upper(string_agg(subject,',')) from generalinvoice_hdr   "
					+ "where (upper(subject)  like '%COD%' or upper(subject)  like '%COD%' ) ),upper(container_num) )  = 0 ";
*/
			
			String finalquery = " select rob_id as robNo, gen.rob_code as robCode, gen.vessel,gen.tues_20 as unit20,"
					+ " gen.tues_40 as unit40, gen.container_num as container,"
					+ " case when gen.chargeable_to = '1' then 'Customer'"
					+ " when gen.chargeable_to ='2' then 'Agent' "
					+ " when gen.chargeable_to ='3' then 'MARSALINER' end as charge,"
					+ " gen.rob_reason as robReason, COALESCE (gen.rob_cost,0.00) as robCost ,"
					+ " case when gen.trade ='1' then 'Approved' "
					+ " when gen.trade ='2' then 'Rejected'"
					+ " when null_or_empty(gen.trade) then 'Pending' end as trade, "
					+ " gen.approver_cmmnts as comments,"
					+ " gen.cstmr_name as mlo,(select mlo_name from mlo_master where mlo_code = gen.cstmr_name) as mloName, "
					+ " (select emp_name from employee_master where emp_id =gen.created_by) as createdBy,"
					+ " to_char(gen.created_dt,'dd/mm/yyyy') as createdDate, from_port as pol,to_port as pod, "
					+ " empty_laden as emptyLaden, voyage,to_char(gen.sailing_date,'dd/mm/yyyy') as sailingDate, "
					+ " to_char(gen.approved_reject_date,'dd/mm/yyyy') as approvedDate,"
					+ " gen.approved_reject_by as approvedBy, COALESCE (gen.cod_fee,0.00) as codFee,gen.payer,"
					+ " (select payer_name from payer_master "
					+ " where payer_code = payer), slot as slotId ,"
					+ " (select mlo_name from mlo_master where mlo_code = slot) as slotName,"
					+ " get_sector(voyage) sectorId, rob_pending_reason(gen.rob_code) reason  from rob_cod gen "
					+ " left join rob_cod_removal rob on gen.rob_code = rob.rob_code where "
					+ " null_or_empty(gen.robcod_invoice_no)=true and gen.trade ='1' "
					+ " and gen.rob_code is not null and "
					+ " rob.remarks is null and (null_or_empty(gen.cod_fee,0.0)+null_or_empty(gen.rob_cost,0.0))>0 "
					+ " and (case when (slot ='BA1000') then payer when ( (get_vessel_optr(voyage)  in('BA1000','C01224','C01225') ) and slot='BA1000') then payer "
					+ " when (get_vessel_optr(voyage) ='BA1000' and slot in('C01224','C01225') ) then payer else null end ) is not null" ;
				
			PreparedStatement pst4 = conn.prepareStatement(finalquery);
			ResultSet rs4 = pst4.executeQuery();

			st.append("</body></html>");
			// System.out.println("Row count is flag:"+flag);

			st.append("\n\n\n\nThanks,");
			st.append("\n\n Team - marsashipping");


			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			String filename = createExceltomail(rs4, date, path);

			String from = "appsupport@marsaocean.com";
			String[] to = { "appsupport@marsaocean.com" };
			String[] cc = { "leo@paragondynamics.in" };
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
			email.setBodyHtml(st.toString());
			email.setSubject("MARSALINER ROB/COD Pending Alert :" + date); 
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			sendMail(email, path + filename);
 
			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);
			System.out.println("subject = " + email.getSubject() + " from id= " + from + " to id =" + finalstring);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, email.getSubject());
			pstInsert.setString(2, email.getFromEmailAddress());
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			int affectedRows = pstInsert.executeUpdate();
			System.out.println(affectedRows + " row(s) affected !!");
			pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "ROBCODMailSent scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			
			System.out.println("ROBCODPending alert ####End####");
		} catch (Exception e) {
			System.out.println("ROBCODPending alert ####ERROR####");
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
		}
	}

	public static String createExceltomail(ResultSet rs3, String date, String path) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("ROBCODMailsSent");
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
		cell.setCellValue("MARSALINER ROBCOD Mails Sent");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 19));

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
		getheadings(sheet1, wb);
		HSSFRow hssfRow = null;

		int p1 = 2;

		// CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle1 = wb.createCellStyle();

		HSSFFont redFont = wb.createFont();
		redFont.setColor(HSSFColor.RED.index);

		HSSFFont greenFont = wb.createFont();
		greenFont.setColor(HSSFColor.BLUE.index);

		colorCellStyle.setFont(redFont);
		colorCellStyle1.setFont(greenFont);

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		while (rs3.next()) {

			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs3.getString(2)); // ROB NO

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs3.getString(3)); // VESSEL

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs3.getInt(4)); // UNIT20

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs3.getInt(5));// UNIT40

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs3.getString(6)); // CONTAINER

			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(rs3.getString(7)); // CHARGE

			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(rs3.getString(8)); // ROB REASON

			cell = hssfRow.createCell((short) 7);
			cell.setCellValue(rs3.getDouble(9)); // ROB COST

			cell = hssfRow.createCell((short) 8);
			cell.setCellValue(rs3.getString(10)); // TRADE

			cell = hssfRow.createCell((short) 9);
			cell.setCellValue(rs3.getString(11)); // COMMENTS

			cell = hssfRow.createCell((short) 10);
			cell.setCellValue(rs3.getString(13)); // MLO NAME

			cell = hssfRow.createCell((short) 11);
			cell.setCellValue(rs3.getString(16)); // POL

			cell = hssfRow.createCell((short) 12);
			cell.setCellValue(rs3.getString(17)); // POD

			cell = hssfRow.createCell((short) 13);
			cell.setCellValue(rs3.getString(18)); // EMPTY LADEN

			cell = hssfRow.createCell((short) 14);
			cell.setCellValue(rs3.getString(19)); // VOYAGE

			cell = hssfRow.createCell((short) 15);
			cell.setCellValue(rs3.getString(20)); // SAILING DATE

			cell = hssfRow.createCell((short) 16);
			cell.setCellValue(rs3.getDouble(23)); // COD FEE

			cell = hssfRow.createCell((short) 17);
			cell.setCellValue(rs3.getString(25)); // PAYER NAME

			cell = hssfRow.createCell((short) 18);
			cell.setCellValue(rs3.getString(27)); // SLOT NAME

			cell = hssfRow.createCell((short) 19);
			cell.setCellValue(rs3.getString(28)); // SECTOR ID

			cell = hssfRow.createCell((short) 20);
			cell.setCellValue(rs3.getString(29));
			p1++;

			for (int i = 0; i < 20; i++) {
				sheet1.autoSizeColumn(i);
			}

		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path + "ROBCODMailsSent-" + date + ".xls");
		// BufferedOutputStream buffout = new BufferedOutputStream(new
		// FileOutputStream(path + "Raterpt.xls"));
		wb.write(fileOut);
		fileOut.close();
		return "ROBCODMailsSent-" + date + ".xls";
	}

	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

		HSSFRow row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		HSSFCellStyle style = wb.createCellStyle();

		setHeading(wb, style);
		setHeadingborder(wb, style);

		HSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("ROB CODE");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("UNIT20");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("UNIT40");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("CONTAINER NUMBER");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("CHARGE");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("ROB REASON");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("ROB COST");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("TRADE");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("COMMENTS");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("MLO NAME");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style);
		cell.setCellValue("EMPTY LADEN");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style);
		cell.setCellValue("VOYAGE");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style);
		cell.setCellValue("SAILING DATE");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style);
		cell.setCellValue("COD FEE");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style);
		cell.setCellValue("PAYER NAME");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style);
		cell.setCellValue("SLOT NAME");

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style);
		cell.setCellValue("SECTION ID");
		
		cell = row1.createCell((short) 20);
		cell.setCellStyle(style);
		cell.setCellValue("Reason");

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

	private static void setHeadingborder(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);

	}

}