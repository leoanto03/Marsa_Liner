package com.feedertech.schedule.thcaccountposting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;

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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

public class TransCost {
	public static final String DEFAULT_ENCODING = "UTF-8";
	static BASE64Encoder enc = new BASE64Encoder();
	static BASE64Decoder dec = new BASE64Decoder();

	public static String base64encode(String text) {
		try {
			return enc.encode(text.getBytes(DEFAULT_ENCODING));
		} catch (UnsupportedEncodingException e) {
			return null;
		}
	}// base64encode

	public static String base64decode(String text) {
		try {
			return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
		} catch (IOException e) {
			return null;
		}
	}

	private Connection getConnection() {

		Connection conn = null;
		try {

			 

			conn = DriverManager.getConnection("jdbc:postgresql://80.227.247.14:5441/marsa", "postgres", "Paragon@01");
			 
			conn.setAutoCommit(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}

	Connection connection = null;
	private static TransCost objTransCost = new TransCost();

	public static void main(String[] a) {
		try {

			String date = null;

			objTransCost.createExceltomail(date);
		 	objTransCost.createReferencetomail(date);

		} catch (Exception e) {
			e.printStackTrace();
		}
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

	public String createExceltomail(String date) throws Exception {

		connection = objTransCost.getConnection();
		PreparedStatement ps2 = connection
				.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
		ResultSet rsw = ps2.executeQuery();
		while (rsw.next()) {
			date = rsw.getString(1);
		}
		HSSFWorkbook wb = new HSSFWorkbook();
		//Rev
		
		
		
		
		// STa
		HSSFSheet sheet1 = wb.createSheet("THC COST AND REV");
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
		cell.setCellValue("THC COST AND REV");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 30));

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
		setHeading(wb, style);

		HSSFCell cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("VOYAGE");

		cell1 = row1.createCell((short) 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("REV");

		cell1 = row1.createCell((short) 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("COST");

		cell1 = row1.createCell((short) 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("Month");

		cell1 = row1.createCell((short) 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("Year");
		cell1 = row1.createCell((short) 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("Rev - Cost");

		HSSFRow hssfRow = null;

		int p1 = 2;

		// CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

		String query = "	with rev as( "
				+ " select sum(journal_Creditusd) rev,journal_voyage rev_voyage,max(journal_created_dt)  created_dt from journalvoucher_dtl,"
				+ "  journalvoucher_hdr  where journalvoucher_hdr.journal_no=journalvoucher_dtl.journal_no "
				+ " and journalvoucher_dtl.journal_no  like '%JVT%' and journalvoucher_dtl.journal_no  not like '%JVTS%'  and journal_account_head='40010010'"
				+ " group by journal_voyage"
				+ " ), cost as("
				+ " select sum(journal_Creditusd) as cost,journal_voyage cost_voyage from journalvoucher_dtl  where journal_no  like '%JVTS%'"
				+ " and journal_account_head='20050017'"
				+ " group by journal_voyage"
				+ " ),r as"
				+ " ("
				+ " select rev_voyage,rev,cost,created_dt,rev-cost as diff from rev left join cost on rev_voyage=cost_voyage order by created_dt desc"
				+ " ) select rev_voyage,rev,cost,to_char(created_date,'Mon') as month,to_char(created_date,'YYYY') as year from r,voyage where rev_voyage=voyage_id and rev>0 and (cost is not null and cost <>0) and to_char(created_date,'YYYY')= '2017' and (to_char(created_date,'MM')='01' or to_char(created_date,'MM')='02' or to_char(created_date,'MM')='03'  ) order by created_date desc";

		query = "with rev as( "
				+ "						  select sum(journal_Creditusd) rev,journal_voyage rev_voyage,max(journal_created_dt)  created_dt from journalvoucher_dtl, "
				+ "						   journalvoucher_hdr  where journalvoucher_hdr.journal_no=journalvoucher_dtl.journal_no "
				+ "						 and journalvoucher_dtl.journal_no  like '%JVT%' and journalvoucher_dtl.journal_no  not like '%JVTS%'  and journal_account_head='40010010' "
				+ "								 group by journal_voyage "
				+ "						  ), cost as( "
				+ "								 select sum(credit) as cost,voyage_code cost_voyage,max(ledger_dt) ledger_dt from general_ledger  where particulars  like '%JVTS%' "
				+ "						 and account_head='20050017' "
				+ "								 group by voyage_code "
				+ "						  ),r as "
				+ "						 ( "
				+ "								 select rev_voyage,null_or_empty(rev,0) rev,null_or_empty(cost,0) as cost,created_dt,rev-cost as diff,ledger_dt from rev left join cost on rev_voyage=cost_voyage order by created_dt desc "
				+ "						 ) select rev_voyage,rev,cost,diff,to_char(ledger_dt,'Mon') as month,to_char(ledger_dt,'YYYY') as year,(select sum(null_or_empty(jeacost,0))+sum(null_or_empty(cmbcost,0))   from tbl_trans_revenue_cost where loading_id in (select loading_id from loading_summary where voyage_id=rev_voyage)) as normalcal from r,voyage where rev_voyage=voyage_id  and (cost is not null and cost <>0) "
				+ "						 and ledger_dt>=to_date(to_char(current_date,'YYYY') ,'YYYY')   "
				+ "						  and (to_char(ledger_dt,'MM')::int>=to_char(current_date ,'MM')::int-2  ) and rev_voyage in (select voyage_id from voyage  where company_wise='C0001')  order by ledger_dt asc;";
		PreparedStatement ps1 = connection.prepareStatement(query);
		ResultSet rs = ps1.executeQuery();
		while (rs.next()) {

			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("rev_voyage"));

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs.getDouble("rev"));
			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getDouble("cost"));

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs.getString("month"));
			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs.getString("year"));
			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(rs.getDouble("diff"));


			p1++;

		}
		rs.close();
		ps1.close();

		String query1 = "		select  distinct trim(journal_voyage) journal_voyage from journalvoucher_dtl where journal_no  like '%JVT%'"
				+ " and journal_no  not like '%JVTS%' and  journal_voyage not in ("
				+ " select  trim(journal_voyage) from journalvoucher_dtl where"
				+ " journal_no    like '%JVTS%') ";

		p1 = 2;

		
		HSSFSheet sheet2 = wb.createSheet(" STACK COST AND REV");
		sheet2.setZoom(4, 5);
		  header = sheet2.createRow((short) 0);
		  style = wb.createCellStyle();
		  font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		  cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("STACK COST AND REV");

		sheet2.addMergedRegion(new Region(0, (short) 0, 0, (short) 30));

		// HSSFFooter footer = sheet1.getFooter();
		sheet2.setFitToPage(true);
		sheet2.setMargin((short) 0, 0.20);
		sheet2.setMargin((short) 1, 0.20);
		sheet2.setMargin((short) 2, 0.20);
		sheet2.setMargin((short) 3, 0.20);
		// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
		HSSFPrintSetup ps3 = sheet2.getPrintSetup();

		// sheet1.setAutobreaks(true);

		ps3.setFitHeight((short) 1);
		ps3.setFitWidth((short) 1);
		ps3.setFooterMargin(0);
		ps3.setLandscape(true);
		ps3.setLeftToRight(true);
		ps3.setScale((short) 75);
		ps3.setPaperSize((short) 9);
		ps3.setHeaderMargin(0);

		  row1 = sheet2.createRow((short) 1);
		// Or do it on one line.
		HSSFCellStyle style2 = wb.createCellStyle();
		setHeading(wb, style);

		  cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("VOYAGE");

		cell1 = row1.createCell((short) 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("REV");

		cell1 = row1.createCell((short) 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("COST");
 

		cell1 = row1.createCell((short) 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("Year");
		cell1 = row1.createCell((short) 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("Rev - Cost");

		 
 

		// CellStyle dateCellStyle = wb.createCellStyle();

		  dateCellStyle = wb.createCellStyle();

		  dataFormat = wb.createDataFormat();
		  format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		  

		  query ="SELECT to_char(current_date,'YYYY') AS YEAR,* FROM "
				+ " ( "
				+ "SELECT SUM(CASE WHEN PARTICULARS='40070010' THEN NULL_OR_EMPTY(GENERALINVOICE_dtl.BC_AMOUNT,0) ELSE 0 END) REV, "
				+ "   "
				+ "    VOYAGE_CODE FROM   GENERALINVOICE_HDR,GENERALINVOICE_dtl WHERE "
				+ "    GENERALINVOICE_dtl.invoice_no=GENERALINVOICE_HDR.invoice_no AND GENERALINVOICE_HDR.invoice_no  like '%SU%' and INVOICE_DT>=to_date(to_char(current_date,'YYYY') ,'YYYY')   GROUP BY VOYAGE_CODE ) A, "
				+ "   ( "
				+ "SELECT  "
				+ "   SUM(CASE WHEN journal_account_head='50130032' THEN NULL_OR_EMPTY(journal_Creditusd,0)+NULL_OR_EMPTY(journal_DEBITusd,0) ELSE 0 END) AS cost, "
				+ "    JOURNAL_VOYAGE FROM  journalvoucher_dtl,journalvoucher_HDR WHERE "
				+ "    journalvoucher_dtl.JOURNAL_NO=journalvoucher_HDR.JOURNAL_NO AND journalvoucher_dtl.journal_no  like '%JVTS%' and JOURNAL_DATE>=to_date(to_char(current_date,'YYYY') ,'YYYY')   GROUP BY JOURNAL_VOYAGE) B   WHERE JOURNAL_VOYAGE=VOYAGE_CODE";
		  ps1 = connection.prepareStatement(query);
		  rs = ps1.executeQuery();
		while (rs.next()) {

			hssfRow = sheet2.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("VOYAGE_CODE"));

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs.getDouble("rev"));
			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getDouble("cost")); 
			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs.getString("YEAR"));
			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs.getDouble("rev")-rs.getDouble("cost"));


			p1++;

		}
		rs.close();
		ps1.close();
		Properties pr = System.getProperties();
		String path = ConfigurationProps.exportFilesPath+"/";
	//	path="C://vijitha//BackUpexcel";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path + "THC COST-"
				+ date + ".xls");

		wb.write(fileOut);
		fileOut.close();

		String filename = "THC COST-" + date + ".xls";
		;

		Email email = new Email();

		String from = "appsupport@marsaocean.com";

 		   String[] to =
 	 	  	   {"appsupport@marsaocean.com"};


		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);

		Calendar cal = Calendar.getInstance();

		StringBuffer st = new StringBuffer();

		st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
		st.append("\n\n\n Thanks,\n Team - Marsa Ocean");

		email.setBodyText(st.toString());
		email.setSubject("MARSALINER THC REV AND COST");
		String[] bccMail = { "marsafeeders@gmail.com","sgopes@gmail.com","support@paragondynamics.in" };
		email.setBccEmailAddress(bccMail);
		MailUtility.sendMail(email, path + filename);

		return "THC COST-" + date + ".xls";
	}

	public String createReferencetomail(String date) throws Exception {

		connection = objTransCost.getConnection();
		PreparedStatement ps2 = connection
				.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
		ResultSet rsw = ps2.executeQuery();
		while (rsw.next()) {
			date = rsw.getString(1);
		}
		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("THC COST AND REV");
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
		cell.setCellValue("THC COST AND REV");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 30));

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
		setHeading(wb, style);

		HSSFCell cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("VOYAGE");

		cell1 = row1.createCell((short) 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("REV INVOICE");

		cell1 = row1.createCell((short) 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("COST INVOICE");

		HSSFRow hssfRow = null;

		int p1 = 2;

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

		String query = "with rev as(   select count(*) revinvoice,journal_voyage from ( "
				+ "  select distinct substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1),journal_voyage "
				+ "   from journalvoucher_dtl where journal_no like '%JVT%'  and journal_no not like '%JVTS%' and "
				+ "    journal_voyage in (select voyage_id from voyage where created_date>=to_date(to_char(current_date,'YYYY') ,'YYYY')  ) "
				+ "    ) a group by journal_voyage "
				+ "						  ), cost as( "
				+ "							   select count(*) costinvoice,journal_voyage from ( "
				+ "     select distinct substring(journal_narration,35, position('-' in substring(journal_narration,35,length(journal_narration)))-1) as invoice"
				+ ",journal_voyage "
				+ "   from journalvoucher_dtl where journal_no like '%JVTS%' "
				+ "    and  journal_voyage in (select voyage_id from voyage where created_date>=to_date(to_char(current_date,'YYYY') ,'YYYY')   ) )  b  where invoice like 'DIN%' or invoice like 'SIN%' group by journal_voyage "
				+ "						  ),r as "
				+ "						 (  select rev.journal_voyage,revinvoice,costinvoice "
				+ "						 from rev,cost where rev.journal_voyage=cost.journal_voyage "
				+ "						 )  select * from r where revinvoice<>costinvoice";
		PreparedStatement ps1 = connection.prepareStatement(query);
		ResultSet rs = ps1.executeQuery();
		while (rs.next()) {

			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("journal_voyage"));

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs.getInt("revinvoice"));
			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getInt("costinvoice"));

			p1++;

		}
		rs.close();
		ps1.close();

		String query1 = "		select  distinct trim(journal_voyage) journal_voyage from journalvoucher_dtl where journal_no  like '%JVT%'"
				+ " and journal_no  not like '%JVTS%' and  journal_voyage not in ("
				+ " select  trim(journal_voyage) from journalvoucher_dtl where"
				+ " journal_no    like '%JVTS%') ";

		p1 = 2;
		HSSFSheet sheet2 = wb.createSheet("COST MISSING VOYAGE");
		row1 = sheet2.createRow((short) 1);
		cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("COST MISSING VOYAGE");

		ps1 = connection.prepareStatement(query1);
		rs = ps1.executeQuery();
		while (rs.next()) {
			p1++;

			hssfRow = sheet2.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("journal_voyage"));
		}

		rs.close();
		ps1.close();


		HSSFSheet sheet3 = wb.createSheet("REVENUE AND COST");
		row1 = sheet3.createRow((short) 1);
		cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("VOYAGE");

		cell1 = row1.createCell((short) 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("REV");

		cell1 = row1.createCell((short) 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("COST");

		cell1 = row1.createCell((short) 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("Month");

		cell1 = row1.createCell((short) 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("Year");
		cell1 = row1.createCell((short) 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("Rev - Cost");

		cell1 = row1.createCell((short) 6);
		cell1.setCellStyle(style);
		cell1.setCellValue("Actual Cost");

		cell1 = row1.createCell((short) 7);
		cell1.setCellStyle(style);
		cell1.setCellValue("Cost-Actual Cost");

		cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(style);
				cell1.setCellValue("Actual Rev");

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(style);
		cell1.setCellValue("Rev-Actual Rev");

		HSSFRow hssfRow1 = null;

		query = "with rev as( "
				+ "						  select sum(journal_Creditusd) rev,journal_voyage rev_voyage,max(journal_created_dt)  created_dt from journalvoucher_dtl, "
				+ "						   journalvoucher_hdr  where journalvoucher_hdr.journal_no=journalvoucher_dtl.journal_no "
				+ "						 and journalvoucher_dtl.journal_no  like '%JVT%' and journalvoucher_dtl.journal_no  not like '%JVTS%'  and journal_account_head='40010010' "
				+ "								 group by journal_voyage "
				+ "						  ), cost as( "
				+ "								 select sum(credit) as cost,voyage_code cost_voyage,max(ledger_dt) ledger_dt from general_ledger  where particulars  like '%JVTS%' "
				+ "						 and account_head='20050017' "
				+ "								 group by voyage_code "
				+ "						  ),r as "
				+ "						 ( "
				+ "								 select rev_voyage,null_or_empty(rev,0) rev,null_or_empty(cost,0) as cost,created_dt,rev-cost as diff,ledger_dt from rev left join cost on rev_voyage=cost_voyage order by created_dt desc "
				+ "						 ) select rev_voyage,rev,cost,diff,to_char(ledger_dt,'Mon') as month,to_char(ledger_dt,'YYYY') as year,(select sum(null_or_empty(jeacost,0))+sum(null_or_empty(cmbcost,0))   from tbl_trans_revenue_cost where loading_id in (select loading_id from loading_summary where voyage_id=rev_voyage)) as normalcal ,"+
				" (select sum(null_or_empty(thcrev,0))   from tbl_trans_revenue_cost where loading_id in (select loading_id from loading_summary where voyage_id=rev_voyage)) as thcrevac from r,voyage where rev_voyage=voyage_id  and (cost is not null and cost <>0) "
				+ "						 and ledger_dt>=to_date(to_char(current_date,'YYYY') ,'YYYY')   "
				+ "						  and (to_char(ledger_dt,'MM')::int>=to_char(current_date ,'MM')::int-2   )  and rev_voyage in (select voyage_id from voyage  where company_wise='C0001')   order by ledger_dt asc;";
		ps1 = connection.prepareStatement(query);
		rs = ps1.executeQuery();
		p1=2;
		while (rs.next()) {

			hssfRow1 = sheet3.createRow((short) p1);

			cell = hssfRow1.createCell((short) 0);
			cell.setCellValue(rs.getString("rev_voyage"));

			cell = hssfRow1.createCell((short) 1);
			cell.setCellValue(rs.getDouble("rev"));
			cell = hssfRow1.createCell((short) 2);
			cell.setCellValue(rs.getDouble("cost"));

			cell = hssfRow1.createCell((short) 3);
			cell.setCellValue(rs.getString("month"));
			cell = hssfRow1.createCell((short) 4);
			cell.setCellValue(rs.getString("year"));
			cell = hssfRow1.createCell((short) 5);
			cell.setCellValue(rs.getDouble("diff"));
			cell = hssfRow1.createCell((short) 6);
			cell.setCellValue(rs.getDouble("normalcal"));

			cell = hssfRow1.createCell((short) 7);
			cell.setCellValue(rs.getDouble("cost")-rs.getDouble("normalcal"));
			cell = hssfRow1.createCell((short) 8);
									cell.setCellValue(rs.getDouble("thcrevac"));


			cell = hssfRow1.createCell((short) 9);
						cell.setCellValue(rs.getDouble("rev")-rs.getDouble("thcrevac"));




			p1++;

		}
		rs.close();
		ps1.close();

		Properties pr = System.getProperties();
		String path = ConfigurationProps.exportFilesPath+"/";
		//path="C://vijitha//BackUpexcel";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path + "THC COST-"
				+ date + ".xls");

		wb.write(fileOut);
		fileOut.close();

		String filename = "THC COST-" + date + ".xls";
		;

		Email email = new Email();

		String from = "appsupport@marsaocean.com";

		String[] to = { "support@paragondynamics.in" };

		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);

		Calendar cal = Calendar.getInstance();

		StringBuffer st = new StringBuffer();

		st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
		st.append("\n\n\n Thanks,\n Team - Marsa Ocean");

		email.setBodyText(st.toString());
		email.setSubject("MARSALINER THC REV AND COST");

		MailUtility.sendMail(email, path + filename);

		return "THC COST-" + date + ".xls";
	}
	
	
	public String createTransFreightTrasdermail(String date) throws Exception {

		connection = objTransCost.getConnection();
		PreparedStatement ps2 = connection
				.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
		ResultSet rsw = ps2.executeQuery();
		while (rsw.next()) {
			date = rsw.getString(1);
		}
		HSSFWorkbook wb = new HSSFWorkbook();
		//Rev
		
		
		
		
		// STa
		HSSFSheet sheet1 = wb.createSheet("TRANSHIPMENT FREIGHT TRANSFER");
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
		cell.setCellValue("FREIGHT TRANSFER");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 30));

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
		setHeading(wb, style);

		HSSFCell cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("BL NO");

		cell1 = row1.createCell((short) 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("LOADING");

		cell1 = row1.createCell((short) 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("QUOTATION");

		cell1 = row1.createCell((short) 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("POL");

		cell1 = row1.createCell((short) 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("POD");
		cell1 = row1.createCell((short) 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("FPOD");
		cell1 = row1.createCell((short) 6);
		cell1.setCellStyle(style);
		cell1.setCellValue("VOYAGE");
		cell1 = row1.createCell((short) 7);
		cell1.setCellStyle(style);
		cell1.setCellValue("NO OF TEUS");
		cell1 = row1.createCell((short) 8);
		cell1.setCellStyle(style);
		cell1.setCellValue("SAILING DT");
		cell1 = row1.createCell((short) 9);
		cell1.setCellStyle(style);
		cell1.setCellValue("REASON");
		HSSFRow hssfRow = null;

		int p1 = 2;

		// CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

		String query ="with gldtl as ("
				+ " select * from general_ledger where general_ledger.account_head ='20050006'  and particulars like '%JVT%'  "
				+ " union "
				//////----to get ts leg reversal  entries
				+ " select * from general_ledger where general_ledger.debit<0 and general_ledger.account_head ='20050006'  and particulars like '%JV%' and  particulars not like '%JVT%' "
				+ " ),gl as ("
				+ " select transhipment_dtl_id,substring(narration,20, position('-' in substring(narration,20,length(narration)))-1) invoice,credit,debit,particulars,voyage_code   ,bl.bl_no,bl.loading_no, ((COALESCE(ls.M20, 0) + COALESCE(ls.D20, 0) + COALESCE(ls.R20, 0) + COALESCE(ls.OOG20, 0) + COALESCE(ls.RI20, 0) + COALESCE(ls.FLEXI_20,0) + COALESCE(ls.IMCO_20,0)+ls.oog_slot_loss ) + 2*(COALESCE(ls.M40, 0) + COALESCE(ls.M45, 0) + COALESCE(ls.D40, 0) + COALESCE(ls.D45, 0) + COALESCE(ls.R40, 0) + COALESCE(ls.OOG40, 0) + COALESCE(ls.RI40, 0) + COALESCE(ls.FLEXI_40,0) + COALESCE(ls.IMCO_40,0) ) ) as no_of_teus,hdr.quotation_no, ls.pol,ls.pod,ls.fpod,sailing_dt "
				+ " from  gldtl  	 "
				+ " inner join singleinvoice_bl_dtl bldtl on bldtl.invoice_no=substring(narration,20, position('-' in substring(narration,20,length(narration)))-1)  inner join singleinvoice_hdr hdr on hdr.invoice_no=bldtl.invoice_no   "
				+ " inner join bill_of_lading_hdr bl on bldtl.bl_no=bl.bl_no   "
				+ " inner join loading_summary ls on  ls.loading_id=bl.loading_no  "
				+ " inner join transhipment_request_detail ts on  ts.booking_req_dtl_id=ls.book_dtl_id  "
				+ " where ls.sailing_dt>=to_date('01/01/2022','dd/mm/yyyy') and voyage_code in(  select voyage_code from gldtl where   account_head ='20050006' )"
				+ " ) ,invoice as (select invoice,transhipment_dtl_id transhipment_id,sum(credit) credit,sum(debit) debit,sum(credit-debit) diff,array_to_string(array_agg(distinct null_or_empty(particulars,'')), ',')particulars,voyage_code,bl_no,loading_no, no_of_teus,quotation_no,pol,pod,fpod,to_char(sailing_dt,'dd/mm/YYYY')  sailing_dt "
				+ "	 from gl "
				+ "	   group by invoice,voyage_code,bl_no,loading_no, no_of_teus,quotation_no,pol,pod,fpod,sailing_dt,transhipment_dtl_id having sum(credit-debit)<>0 "
				+ "	  order by voyage_code "
				+ "	 ) , r as ( "
				+ "	  select  invoice.*, "
				+ "	   case "
				+ "	   when booking_request_detail.book_dtl_id is null or booking_request_detail.book_dtl_id ='' then   'Second Leg not assigned' "
				+ "	    when loading_summary.approved_by is null or loading_summary.approved_by ='' then   'Loading Not Approve' "
				+ "	    when debit>credit then 'First leg AMOUNT less than 2 leg Amount' else '' end reason from invoice "
				+ "	  left join booking_request_detail on transhipment_id=transhipment_dtl_id "
				+ "	  left join loading_summary on loading_summary.book_dtl_id=booking_request_detail.book_dtl_id "
				+ "	  )select * from r where   reason in ('Second Leg not assigned','Loading Not Approve')";;
		PreparedStatement ps1 = connection.prepareStatement(query);
		ResultSet rs = ps1.executeQuery();
		while (rs.next()) {

			hssfRow = sheet1.createRow((short) p1);
			 
			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("bl_no"));

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs.getString("loading_no"));
			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getString("quotation_no"));

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs.getString("pol"));
			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs.getString("pod"));
			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(rs.getString("fpod"));
			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(rs.getString("voyage_code"));
			cell = hssfRow.createCell((short) 7);
			cell.setCellValue(rs.getInt("no_of_teus"));
			cell = hssfRow.createCell((short) 8);
			cell.setCellValue(rs.getString("sailing_dt"));
			cell = hssfRow.createCell((short) 9);
			cell.setCellValue(rs.getString("reason"));
			p1++;

		}
		rs.close();
		ps1.close();

	 
		Properties pr = System.getProperties();
		String path = "D://GeneratedExcelfiles//MISreports//";
	path=ConfigurationProps.exportFilesPath+"//";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path + "THC COST-"
				+ date + ".xls");

		wb.write(fileOut);
		fileOut.close();

		String filename = "THC COST-" + date + ".xls";
		;

		Email email = new Email();

		String from = "appsupport@marsaocean.com";

 		   String[] to =
 	 	  	   {"sgopes@gmail.com","support@paragondynamics.in","appsupport@marsaocean.com"};


		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);

		Calendar cal = Calendar.getInstance();

		StringBuffer st = new StringBuffer();

		st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
		st.append("\n\n\n Thanks,\n Team - Marsa Ocean");

		email.setBodyText(st.toString());
		email.setSubject("MARSALINER TRANSHIPMENT FREIGHT TRANSFER A/C ");
		String[] bccMail = { "support@paragondynamics.in" };
		email.setBccEmailAddress(bccMail);
		MailUtility.sendMail(email, path + filename);

		return "TRANSHIPMENT FREIGHT TRANSFER A/C-" + date + ".xls";
	}
}
