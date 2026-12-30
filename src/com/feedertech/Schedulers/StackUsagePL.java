package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramSocket;
import java.net.InetAddress;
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


@Component("StackUsagePLschedular")
public class StackUsagePL extends MailUtility {
	
	private static String scheduleId;
	@Value("${scheduler.stockusage.pl}")
	public void setScheduleId(String val) {
		StackUsagePL.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;

    public static final String DEFAULT_ENCODING = "UTF-8";
    static BASE64Encoder enc = new BASE64Encoder();
    static BASE64Decoder dec = new BASE64Decoder();

    public String path = ConfigurationProps.exportFilesPath;

    
	public void stackUsagePL() throws Exception {
		Connection conn = null;
	     String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {

			System.out.println("StackUsagePLschedular####Start####");
			//String probFile = ConfigurationProps.exportFilesPath;
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);
			
			// -- Run Scheduler Only when it is on
			
			PreparedStatement checkIsSchedulerOn = conn.prepareStatement(SchedulerQueryUtil.IS_SCHEDULER_ON);
			checkIsSchedulerOn.setString(1,scheduleId);
			ResultSet schedulerCheckResultSet = checkIsSchedulerOn.executeQuery();
			boolean isSchedulerOn = false;
			if(schedulerCheckResultSet.next()) {
				isSchedulerOn = schedulerCheckResultSet.getBoolean(1);
			}
			if(!isSchedulerOn) {
				return;
			}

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
			psl.setString(2, "Stock PL scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			
			ResultSet rs = null;

			PreparedStatement pst = null;
			// boolean flag = false;
			String date = null;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String loadquery = null;

             // where   approved_dt ::date <= now()::date-1 ";

			loadquery = "select * from (select Distinct STACK_USAGE_ID stackUsageId,SIMCOMPANYNAME(cusid) CUSTOMER , "
					+ "	 VOYAGE_NAME vesselname,EX_VOYAGE_NAME exvoyage, coalesce(D20,0) D20,coalesce(D40,0) D40,coalesce(D45,0) D45, "
					+ "	coalesce(M20,0) M20,coalesce(M40,0) M40,coalesce(M45,0) M45, coalesce(R20,0) R20,coalesce(R40,0) R40,coalesce(OOG20,0) OOG20, "
					+ "	coalesce(OOG40,0) OOG40, coalesce(RI20,0) RI20,coalesce(RI40,0) RI40,coalesce(IMCO_20,0) imco20,coalesce(IMCO_40,0) imco40, "
					+ " coalesce(IMCO51_20,0) imco5120,coalesce(IMCO51_40,0) imco5140, "
					+ "	case when stack_invoice_id is null or coalesce(stack_invoice_id,'') ='' or coalesce(trim(stack_invoice_id),'')='' then 'N' else 'Y' end stackInvoice,discharge_dt "
					+ "	,approved,approvename,COALESCE(to_date(discharge_dt,'dd-MON-yyyy'),null) discharge_dt1,reason, pic from vw_stack_invoice_PL order by  STACK_USAGE_ID) t where t.stackinvoice='N' and discharge_dt <>'' and discharge_dt  is not null and discharge_dt::date>=to_date('1/07/2016','dd/mm/yyyy') "
					+ " and stackusageid not in('FC2065','FC2067','FC2069')";

			System.out.println("Query = "+loadquery);

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();

			String filename = createExceltomail(rs, date);
			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			 System.out.println(path);

			Email email = new Email();

			String from = "appsupport@marsaocean.com";

        

		    String[] to = {"appsupport@marsaocean.com"};
 		    
		    String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			Calendar cal = Calendar.getInstance();

			StringBuffer st = new StringBuffer();

			st.append("MARSALINER Stack Usage PL Alert");
			st.append("\n\n\n Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n Thanks,\n Team - marsashipping");

			email.setBodyText(st.toString());
			email.setSubject("MARSALINER Stack Usage PL Alert");

			sendMail(email, path + filename);

	String finalstring="";
				for (int i = 0; i<to.length; i++) {
					finalstring += to[i]+",";
					}
				finalstring = finalstring.substring(0,finalstring.length()-1);
				System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

  			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SCHEDULE_ID,MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
			" values (nextval('SCHEDULE_MAIL_LOG_SEQ'),?,?,?,?,current_date) ";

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
			psl.setString(2, "Stock scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			System.out.println("StackUsagePLschedular####Completed####");

		} catch (Exception e) {
			System.out.println("StackUsagePLschedular####Error####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;

		}finally{
			conn.close();
		}
		
	}

	public static String createExceltomail(ResultSet rs, String date)
			throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("StackUsagePL");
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
		cell.setCellValue("StackUsage Pending List");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 24));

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

		//CellStyle dateCellStyle = wb.createCellStyle();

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

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

		 

			while(rs.next()){

						hssfRow = sheet1.createRow((short) p1);

						cell = hssfRow.createCell((short) 0);
						cell.setCellValue(rs.getString("stackUsageId"));
						cell = hssfRow.createCell((short) 1);
						cell.setCellValue(rs.getDate("discharge_dt1"));
						cell.setCellStyle(dateCellStyle);
						/*cell = hssfRow.createCell((short) 1);
						cell.setCellValue(rs.getString("discharge_dt"));*/

						/*Date today0 = dt1.parse(rs.getString("INVOICE_DT"));

						cell = hssfRow.createCell((short) 1);
						cell.setCellValue(today0);
						cell.setCellStyle(dateCellStyle);*/

						cell = hssfRow.createCell((short) 2);
						cell.setCellValue(rs.getString("CUSTOMER"));



						cell = hssfRow.createCell((short) 3);
						cell.setCellValue(rs.getString("exvoyage"));
						cell = hssfRow.createCell((short) 4);
						cell.setCellValue(rs.getString("vesselname"));

						cell = hssfRow.createCell((short) 5);
						cell.setCellValue(rs.getInt("D20"));

						cell = hssfRow.createCell((short) 6);
						cell.setCellValue(rs.getInt("D40"));

						cell = hssfRow.createCell((short) 7);
						cell.setCellValue(rs.getInt("D45"));

						cell = hssfRow.createCell((short) 8);
						cell.setCellValue(rs.getInt("M20"));

						cell = hssfRow.createCell((short) 9);
						cell.setCellValue(rs.getInt("M40"));

						cell = hssfRow.createCell((short) 10);
						cell.setCellValue(rs.getInt("M45"));

						cell = hssfRow.createCell((short) 11);
						cell.setCellValue(rs.getInt("R20") );

						cell = hssfRow.createCell((short) 12);
						cell.setCellValue(rs.getInt("R40"));

						cell = hssfRow.createCell((short) 13);
						cell.setCellValue(rs.getInt("OOG20"));

						cell = hssfRow.createCell((short) 14);
						cell.setCellValue(rs.getInt("OOG40"));

						cell = hssfRow.createCell((short) 15);
						cell.setCellValue(rs.getInt("RI20"));

						cell = hssfRow.createCell((short) 16);
						cell.setCellValue(rs.getInt("RI40"));


						cell = hssfRow.createCell((short) 17);
						cell.setCellValue(rs.getInt("imco20"));

						cell = hssfRow.createCell((short) 18);
						cell.setCellValue(rs.getInt("imco40"));
						
						cell = hssfRow.createCell((short) 19);
						cell.setCellValue(rs.getInt("imco5120"));

						cell = hssfRow.createCell((short) 20);
						cell.setCellValue(rs.getInt("imco5140"));


						cell = hssfRow.createCell((short) 21);
						cell.setCellValue(rs.getString("stackinvoice"));
						
						cell = hssfRow.createCell((short) 22);
						cell.setCellValue(rs.getString("approved"));
						
						cell = hssfRow.createCell((short) 23);
						cell.setCellValue(rs.getString("reason"));
						
						cell = hssfRow.createCell((short) 24);
						cell.setCellValue(rs.getString("pic"));

					p1++;

		}




		Properties pr = System.getProperties();
		String path = ConfigurationProps.exportFilesPath;
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path
				+ "GFSStackUsagePL-" + date + ".xls");
		// BufferedOutputStream buffout = new BufferedOutputStream(new
		// FileOutputStream(path + "Raterpt.xls"));
		wb.write(fileOut);
		fileOut.close();
		return "GFSStackUsagePL-" + date + ".xls";
	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

				HSSFRow row1 = sheet1.createRow((short) 1);
				// Or do it on one line.
				HSSFCellStyle style = wb.createCellStyle();

				setHeading(wb, style);
				setHeadingborder(wb, style);

				HSSFCell cell = row1.createCell((short) 0);
				cell.setCellStyle(style);
				cell.setCellValue("STACK USAGE ID");

				cell = row1.createCell((short) 1);
				cell.setCellStyle(style);
				cell.setCellValue("DISCHARGE DT.");

				cell = row1.createCell((short) 2);
				cell.setCellStyle(style);
				cell.setCellValue("CUSTOMER");

				cell = row1.createCell((short) 3);
				cell.setCellStyle(style);
				cell.setCellValue("EX-VESSEL");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(style);
				cell.setCellValue("LOAD-VESSEL");


				cell = row1.createCell((short) 5);
				cell.setCellStyle(style);
				cell.setCellValue("D20");

				cell = row1.createCell((short) 6);
				cell.setCellStyle(style);
				cell.setCellValue("D40");

				cell = row1.createCell((short) 7);
				cell.setCellStyle(style);
				cell.setCellValue("D45");


				cell = row1.createCell((short) 8);
				cell.setCellStyle(style);
				cell.setCellValue("M20");

				cell = row1.createCell((short) 9);
				cell.setCellStyle(style);
				cell.setCellValue("M40");

				cell = row1.createCell((short) 10);
				cell.setCellStyle(style);
				cell.setCellValue("M45");

				cell = row1.createCell((short) 11);
				cell.setCellStyle(style);
				cell.setCellValue("R20");

				cell = row1.createCell((short) 12);
				cell.setCellStyle(style);
				cell.setCellValue("R40");


				cell = row1.createCell((short) 13);
				cell.setCellStyle(style);
				cell.setCellValue("OOG20");

				cell = row1.createCell((short) 14);
				cell.setCellStyle(style);
				cell.setCellValue("OOG40");

				cell = row1.createCell((short) 15);
				cell.setCellStyle(style);
				cell.setCellValue("RI20");

				cell = row1.createCell((short) 16);
				cell.setCellStyle(style);
				cell.setCellValue("RI40");
				
				cell = row1.createCell((short) 17);
				cell.setCellStyle(style);
				cell.setCellValue("IMCO20");

				cell = row1.createCell((short) 18);
				cell.setCellStyle(style);
				cell.setCellValue("IMCO40");

				cell = row1.createCell((short) 19);
				cell.setCellStyle(style);
				cell.setCellValue("IMCO51_20");

				cell = row1.createCell((short) 20);
				cell.setCellStyle(style);
				cell.setCellValue("IMCO51_40");

				cell = row1.createCell((short) 21);
				cell.setCellStyle(style);
				cell.setCellValue("IS INVOICED");

				cell = row1.createCell((short) 22);
								cell.setCellStyle(style);
				cell.setCellValue("IS APPROVED");
				
				cell = row1.createCell((short) 23);
				cell.setCellStyle(style);
				cell.setCellValue("Reason");

				cell = row1.createCell((short) 24);
				cell.setCellStyle(style);
				cell.setCellValue("Person Incharge");
			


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

	private static void setHeadingborder(HSSFWorkbook wb,
			HSSFCellStyle cellStyle) {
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

