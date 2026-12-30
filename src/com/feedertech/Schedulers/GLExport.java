package com.feedertech.Schedulers;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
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
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("GLDailyReport")
public class GLExport extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.GLDailyReport}")
	public void setScheduleId(String val) {
		GLExport.scheduleId = val;
	}
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;


	try {

		 /*	String probFile = "D://Schedulers//NewSSFDBConfig//config.properties";

		Properties prop = new Properties();
		InputStream input = new FileInputStream(probFile);
		prop.load(input);

		String dbUrl = prop.getProperty("database");
		String dbUname = prop.getProperty("dbuser");
		String dbPwd = prop.getProperty("dbpassword");
		String dbDecPwd = base64decode(dbPwd);


		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(dbUrl, dbUname, dbDecPwd);
*/
		 Class.forName("org.postgresql.Driver");
		 /*conn = DriverManager.getConnection("jdbc:postgresql://213.42.28.68:5432/gfs_db", "postgres", "Paragon@02");*/
		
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
			psl.setString(2, "GLDailyReport scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

		 String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yyyy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

		String  query1 = " select ledger_no, ledger_dt, account_head, particulars, debit, credit, balance, financial_year, sub_group_code, currency_code, conversion_rate,  "+
			" local_debit, local_credit, sl_no, company_code, sub_account_code, party_inv_no, party_inv_dt, voyage_code, voyage_name, "+
			" vessel_code, vessel_name, narration, sector_code, port_code, port_seq, department_code, designation_code, agent_code, "+
			" customer_code, supplier_code, country_code, cost_centre, quantity_go, quantity_fo, employee_code, ref_no, asset_code,  "+
			" pod, pod_seq, allocation_status, allocated_to, pin_no, reconciliation_state, loan_code, allocated_amount, vessel_operator from general_ledger"
			+ " WHERE to_char(ledger_dt, 'YYYYMMDD') >= to_char((now() - interval '20 day'), 'YYYYMMDD')  ";
		PreparedStatement pst = conn.prepareStatement(query1);
		ResultSet rs  = pst.executeQuery();
		System.out.println("query1 :" +query1);


		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet1 = wb.createSheet("GL");

		sheet1.setZoom(4, 5);

		XSSFCellStyle style = wb.createCellStyle();
		XSSFFont font = wb.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);

		XSSFPrintSetup ps = sheet1.getPrintSetup();
		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);
		getheadings(sheet1, wb);



		int count=0;

		while(rs.next()){
			XSSFRow header1 = sheet1.createRow( ++count);

			Cell cell = header1.createCell( 0);
			cell.setCellValue(rs.getInt("ledger_no"));

			cell = header1.createCell( 1);
			cell.setCellValue(rs.getString("ledger_dt"));

			cell = header1.createCell( 2);
			cell.setCellValue(rs.getString("account_head"));

			cell = header1.createCell( 3);
			cell.setCellValue(rs.getString("particulars"));

			cell = header1.createCell( 4);
			cell.setCellValue(rs.getDouble("debit"));

			cell = header1.createCell( 5);
			cell.setCellValue(rs.getDouble("credit"));

			cell = header1.createCell( 6);
			cell.setCellValue(rs.getDouble("balance"));

			cell = header1.createCell( 7);
			cell.setCellValue(rs.getInt("financial_year"));

			cell = header1.createCell( 8);
			cell.setCellValue(rs.getInt("sub_group_code"));

			cell = header1.createCell( 9);
			cell.setCellValue(rs.getString("currency_code"));

			cell = header1.createCell( 10);
			cell.setCellValue(rs.getDouble("conversion_rate"));

			cell = header1.createCell( 11);
			cell.setCellValue(rs.getDouble("local_debit"));

			cell = header1.createCell( 12);
			cell.setCellValue(rs.getDouble("local_credit"));

			cell = header1.createCell( 13);
			cell.setCellValue(rs.getInt("sl_no"));

			cell = header1.createCell( 14);
			cell.setCellValue(rs.getString("company_code"));

			cell = header1.createCell( 15);
			cell.setCellValue(rs.getString("sub_account_code"));

			cell = header1.createCell( 16);
			cell.setCellValue(rs.getString("party_inv_no"));

			cell = header1.createCell( 17);
			cell.setCellValue(rs.getString("party_inv_dt"));

			cell = header1.createCell( 18);
			cell.setCellValue(rs.getString("voyage_code"));

			cell = header1.createCell( 19);
			cell.setCellValue(rs.getString("voyage_name"));

			cell = header1.createCell( 20);
			cell.setCellValue(rs.getString("vessel_code"));

			cell = header1.createCell( 21);
			cell.setCellValue(rs.getString("vessel_name"));

			cell = header1.createCell( 22);
			cell.setCellValue(rs.getString("narration"));

			cell = header1.createCell( 23);
			cell.setCellValue(rs.getString("sector_code"));

			cell = header1.createCell( 24);
			cell.setCellValue(rs.getString("port_code"));

			cell = header1.createCell(25);
			cell.setCellValue(rs.getString("port_seq"));

			cell = header1.createCell( 26);
			cell.setCellValue(rs.getString("department_code"));

			cell = header1.createCell( 27);
			cell.setCellValue(rs.getString("designation_code"));

			cell = header1.createCell( 28);
			cell.setCellValue(rs.getString("agent_code"));

			cell = header1.createCell( 29);
			cell.setCellValue(rs.getString("customer_code"));

			cell = header1.createCell( 30);
			cell.setCellValue(rs.getString("supplier_code"));

			cell = header1.createCell( 31);
			cell.setCellValue(rs.getString("country_code"));

			cell = header1.createCell( 32);
			cell.setCellValue(rs.getString("cost_centre"));

			cell = header1.createCell( 33);
			cell.setCellValue(rs.getString("quantity_go"));

			cell = header1.createCell( 34);
			cell.setCellValue(rs.getString("quantity_fo"));

			cell = header1.createCell( 35);
			cell.setCellValue(rs.getString("employee_code"));

			cell = header1.createCell( 36);
			cell.setCellValue(rs.getString("ref_no"));

			cell = header1.createCell( 37);
			cell.setCellValue(rs.getString("pod"));

			cell = header1.createCell( 38);
			cell.setCellValue(rs.getString("pod_seq"));

			cell = header1.createCell( 39);
			cell.setCellValue(rs.getString("allocation_status"));

			cell = header1.createCell( 40);
			cell.setCellValue(rs.getString("allocated_to"));

			cell = header1.createCell( 41);
			cell.setCellValue(rs.getString("pin_no"));

			cell = header1.createCell( 42);
			cell.setCellValue(rs.getString("reconciliation_state"));

			cell = header1.createCell( 43);
			cell.setCellValue(rs.getString("loan_code"));

			cell = header1.createCell( 44);
			cell.setCellValue(rs.getString("allocated_amount"));

			cell = header1.createCell( 45);
			cell.setCellValue(rs.getString("vessel_operator"));

		}


		Properties pr = System.getProperties();
		String path = ConfigurationProps.exportFilesPath;
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
			FileOutputStream fileOut = new FileOutputStream(path+ "GL Report-"+ date + ".xlsx");
			 	wb.write(fileOut);
			 	fileOut.close();

			String fileName ="GL Report-" + date + ".xlsx";
			compressFileNew(path + "GL Report-" + date + ".xlsx", path + "GL Report-" + date + ".zip",fileName);



			

		String toEmail= "support@paragondynamics.in,marsafeeders@gmail.com,sgopes@gmail.com";
 		String[] toMailAddress =  getMailIdSeparate(toEmail) ;

				System.out.println(path);

				Email email = new Email();

				String from = "appsupport@marsaocean.com";

				String toCCMailIds = "";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				// email.setCcEmailAddress(ccEmailAddress);

				email.setFromEmailAddress(from);
				email.setToEmailAddress(toMailAddress);

				StringBuffer st = new StringBuffer();

				st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
				st.append("\n\n\n Thanks,\n Team - marsashipping");

				email.setBodyText(st.toString());
				email.setSubject("GL Report (MARSALINER) - "+date);

				sendMail(email, path + "GL Report-"+ date + ".zip");
				String finalstring="";
				for (int i = 0; i<toMailAddress.length; i++) {
					finalstring += toMailAddress[i]+",";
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
				psl.setString(2, "GLDailyReport scheduler end");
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
		}finally{
			conn.close();
		}




}


public static void compressFileNew(String filename, String outfilename, String fileName) {

		try {

			 FileInputStream in = new FileInputStream(filename);
		        // out put file
		        ZipOutputStream out =new ZipOutputStream(new FileOutputStream(outfilename));
		         // name of file in zip folder
		        out.putNextEntry(new ZipEntry(fileName));

		        byte[] b = new byte[1024];

		        int count;

		        // writing files to new zippedtxt file
		        while ((count = in.read(b)) > 0) {
		            System.out.println();

		         out.write(b, 0, count);
		        }
		        out.close();
		        in.close();

			File file = new File(filename);
			file.delete();

		} catch (Exception e) {
			System.out.println("Exception occurred: " + e);
		}

	}
	private static String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {

		XSSFRow row1 = sheet1.createRow( 0);
		XSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCell cell = row1.createCell( 0);
		cell.setCellStyle(style);
		cell.setCellValue("ledger_no");

	   cell = row1.createCell( 1);
		cell.setCellStyle(style);
		cell.setCellValue("ledger_dt");

		cell = row1.createCell( 2);
		cell.setCellStyle(style);
		cell.setCellValue("account_head");

		cell = row1.createCell( 3);
		cell.setCellStyle(style);
		cell.setCellValue("particulars");

		cell = row1.createCell( 4);
		cell.setCellStyle(style);
		cell.setCellValue("debit");

		cell = row1.createCell( 5);
		cell.setCellStyle(style);
		cell.setCellValue("credit");

		cell = row1.createCell( 6);
		cell.setCellStyle(style);
		cell.setCellValue("balance");

		cell = row1.createCell( 7);
		cell.setCellStyle(style);
		cell.setCellValue("financial_year");

		cell = row1.createCell( 8);
		cell.setCellStyle(style);
		cell.setCellValue("sub_group_code");

		cell = row1.createCell( 9);
		cell.setCellStyle(style);
		cell.setCellValue("currency_code");

		cell = row1.createCell( 10);
		cell.setCellStyle(style);
		cell.setCellValue("conversion_rate");

		cell = row1.createCell( 11);
		cell.setCellStyle(style);
		cell.setCellValue("local_debit");

		cell = row1.createCell( 12);
		cell.setCellStyle(style);
		cell.setCellValue("local_credit");

		cell = row1.createCell( 13);
		cell.setCellStyle(style);
		cell.setCellValue("sl_no");

		cell = row1.createCell( 14);
		cell.setCellStyle(style);
		cell.setCellValue("company_code");

		cell = row1.createCell( 15);
		cell.setCellStyle(style);
		cell.setCellValue("sub_account_code");

		cell = row1.createCell( 16);
		cell.setCellStyle(style);
		cell.setCellValue("party_inv_no");

		cell = row1.createCell( 17);
		cell.setCellStyle(style);
		cell.setCellValue("party_inv_dt");

		cell = row1.createCell( 18);
		cell.setCellStyle(style);
		cell.setCellValue("voyage_code");

		cell = row1.createCell( 19);
		cell.setCellStyle(style);
		cell.setCellValue("voyage_name");

		cell = row1.createCell( 20);
		cell.setCellStyle(style);
		cell.setCellValue("vessel_code");

		cell = row1.createCell( 21);
		cell.setCellStyle(style);
		cell.setCellValue("narration");

		cell = row1.createCell( 22);
		cell.setCellStyle(style);
		cell.setCellValue("sector_code");

		cell = row1.createCell( 23);
		cell.setCellStyle(style);
		cell.setCellValue("port_code");

		cell = row1.createCell( 24);
		cell.setCellStyle(style);
		cell.setCellValue("port_seq");

		cell = row1.createCell( 25);
		cell.setCellStyle(style);
		cell.setCellValue("department_code");

		cell = row1.createCell( 26);
		cell.setCellStyle(style);
		cell.setCellValue("designation_code");

		cell = row1.createCell( 27);
		cell.setCellStyle(style);
		cell.setCellValue("agent_code");

		cell = row1.createCell( 28);
		cell.setCellStyle(style);
		cell.setCellValue("customer_code");

		cell = row1.createCell( 29);
		cell.setCellStyle(style);
		cell.setCellValue("supplier_code");

		cell = row1.createCell( 30);
		cell.setCellStyle(style);
		cell.setCellValue("country_code");

		cell = row1.createCell( 31);
		cell.setCellStyle(style);
		cell.setCellValue("cost_centre");

		cell = row1.createCell( 32);
		cell.setCellStyle(style);
		cell.setCellValue("quantity_go");

		cell = row1.createCell( 33);
		cell.setCellStyle(style);
		cell.setCellValue("quantity_fo");

		cell = row1.createCell( 34);
		cell.setCellStyle(style);
		cell.setCellValue("employee_code");

		cell = row1.createCell( 35);
		cell.setCellStyle(style);
		cell.setCellValue("ref_no");

		cell = row1.createCell( 36);
		cell.setCellStyle(style);
		cell.setCellValue("asset_code");

		cell = row1.createCell( 37);
		cell.setCellStyle(style);
		cell.setCellValue("pod");

		cell = row1.createCell( 38);
		cell.setCellStyle(style);
		cell.setCellValue("pod_seq");

		cell = row1.createCell( 39);
		cell.setCellStyle(style);
		cell.setCellValue("allocation_status");

		cell = row1.createCell( 40);
		cell.setCellStyle(style);
		cell.setCellValue("allocated_to");

		cell = row1.createCell( 41);
		cell.setCellStyle(style);
		cell.setCellValue("pin_no");

		cell = row1.createCell( 42);
		cell.setCellStyle(style);
		cell.setCellValue("reconciliation_state");

		cell = row1.createCell( 43);
		cell.setCellStyle(style);
		cell.setCellValue("loan_code");

		cell = row1.createCell( 44);
		cell.setCellStyle(style);
		cell.setCellValue("allocated_amount");

		cell = row1.createCell( 45);
		cell.setCellStyle(style);
		cell.setCellValue("vessel_operator");

}

private static void setHeading(XSSFWorkbook wb, XSSFCellStyle cellStyle) {
XSSFFont font = wb.createFont();
font.setColor(HSSFColor.BLACK.index);
font.setFontName("Arial");
font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
font.setFontHeightInPoints((short) 9);
cellStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
cellStyle.setFont(font);
cellStyle.setWrapText(true);

}

private static void setHeadingborder(XSSFWorkbook wb,
	XSSFCellStyle cellStyle) {
XSSFFont font = wb.createFont();
font.setColor(HSSFColor.BLACK.index);
font.setFontName("Arial");
font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
font.setFontHeightInPoints((short) 9);
cellStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
cellStyle.setFont(font);
cellStyle.setWrapText(true);
cellStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
cellStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
cellStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
cellStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
cellStyle.setTopBorderColor(HSSFColor.BLACK.index);

}



	}