package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFPrintSetup;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDAO;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("CreditNoteAgainstGIGroupInvoiceHAP")
public class CreditNoteAgainstGIGroupInvoiceHAP extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceNewDAO;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.CNAgnstHAPGroupInvoiceGI}")
	public void setScheduleId(String val) {
		CreditNoteAgainstGIGroupInvoiceHAP.scheduleId = val;
	}

	/*@Value("${export.files.path.schedulers}")
	public String path;*/

//	public String path = ConfigurationProps.exportFilesPath;
	
	public void runScheduleJob() throws Exception {
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		Connection conn = null;
		
		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(db,user,password);
		
		String ip ;
		 try(final DatagramSocket socket = new DatagramSocket()){
			  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
			  ip = socket.getLocalAddress().getHostAddress();
			}
		
		ResultSet rsSeqmanual = null;
		String schedularSeqId = null;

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
		psl.setString(2, "Credit Note Against GI Group Invoice (HAP) scheduler start");
		psl.setString(3, schedularSeqId);
		psl.setString(4, ip);
		psl.execute();

		ResultSet rs = null;

		Set<String> pendingVoaygeList = new HashSet<>();

		try {

			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			java.util.Date today = new java.util.Date();

			PreparedStatement pst = null;

			String loadquery = " select cth.creditnote_no, cth.creditnote_invoice_no,gimg2.general_inv_no,cth.creditnote_currency, cth.bc_amount,cth.tc_amount from creditnote_temp_hdr cth join group_invoice_mapping_gi gimg2 on gimg2.single_inv_no=cth.creditnote_invoice_no where  cth.created_date::date between (current_date at time zone 'UTC' - interval '7 days')::date and current_date::date  ";

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();
			
			System.out.println("CN Schedule Opening time ==============>" + today.getTime());

			String filename = createExceltomail(rs, date, conn,  ConfigurationProps.exportFilesPath);

			File fc = new File( ConfigurationProps.exportFilesPath);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			System.out.println( ConfigurationProps.exportFilesPath);

			Email email = new Email();

			String from = "appsupport@marsaocean.com";

			String[] to = { "appsupport@marsaocean.com"};

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - MARSALINER");

			email.setBodyText(st.toString());
			email.setSubject("Credit Note against Freight Invoice & GI (HAP) - MARSALINER ");
			String[] bccMail = { "support@paragondynamics.in"  };
			email.setBccEmailAddress(bccMail);
			sendMail(email,  ConfigurationProps.exportFilesPath + filename);
			
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Credit Note Against GI Group Invoice (HAP) scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

			System.out.println("CN Schedule Closing time ==============>" + today.getTime());
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			throw e;

		}finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}

	public static String createExceltomail(ResultSet rs, String date, Connection connect, String path) throws Exception {

		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet1 = wb.createSheet("Credit Note");
		sheet1.setZoom(4, 5);
		XSSFRow header = sheet1.createRow((short) 0);
		XSSFCellStyle style = wb.createCellStyle();
		XSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		XSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Credit Note");

		sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 5));

		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
		XSSFPrintSetup ps = sheet1.getPrintSetup();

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
		XSSFRow hssfRow = null;

		int p1 = 2;

		// CellStyle dateCellStyle = wb.createCellStyle();

		XSSFCellStyle dateCellStyle = wb.createCellStyle();

		XSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);


		while(rs.next()) {

			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("creditnote_no"));
			
			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs.getString("creditnote_invoice_no"));

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getString("general_inv_no"));

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs.getString("creditnote_currency"));

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs.getString("bc_amount"));

			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(rs.getString("tc_amount"));

			p1++;

		}

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		FileOutputStream fileOut = new FileOutputStream(path + "/Credit_Note_against_Inv-" + date + ".xlsx");
		wb.write(fileOut);
		fileOut.close();
		return "/Credit_Note_against_Inv-" + date + ".xlsx";

	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {

		XSSFRow row1 = sheet1.createRow((short) 1);
		XSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("CREDIT NOTE NO");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("SINGLE INVOICE NO");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("GENERAL INVOICE NO");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("CURRENCY");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("BC AMOUNT");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("TC AMOUNT");

	}

	private static void setHeading(XSSFWorkbook wb, XSSFCellStyle cellStyle) {
		XSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);

	}

	public static String checkEmptyStringSToHypen(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("")) {
			return "-";
		} else {
			return s1;
		}
	}

	public static String checkEmptyString(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}

	public static int convertStringToInt(String s) {

		if (s == null || "null".equalsIgnoreCase(s)) {

			return 0;

		} else if (s.trim().length() <= 0) {

			return 0;

		} else {

			return Integer.parseInt(s);

		}

	}

	public static boolean isEmpty(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("")) {
			return true;
		} else {
			return false;
		}
	}


}


