package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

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
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportQueryUtil;

@Component("PIARevSchedulerMailSend")
public class PIARevSchedulerMailSend extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransRevenueReportDAO resn;
	
	@Autowired
	SchedularSummary schedularSummary;
	

	private static String scheduleId;
	@Value("${scheduler.PIAscheduler}")
	public void setScheduleId(String val) {
	PIARevSchedulerMailSend.scheduleId = val;
	}
	
	public void piaRunScheduleJob() throws Exception {
	Connection conn = null;

	String db = ConfigurationProps.DBConnection;
	String user = ConfigurationProps.DBuserName;
	String password = ConfigurationProps.DBpassword;
	String schedularSeqId = null;

	try {
	System.out.println("THC_REVENUE ####START####");
	//conn = jdbcTemplate.getDataSource().getConnection();

	Class.forName("org.postgresql.Driver");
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
	psl.setString(2, "PIA_REV Invoice");
	psl.setString(3, schedularSeqId);
	psl.setString(4, ip);
	psl.execute();

	StringBuffer st = new StringBuffer();
	String date = null;
	PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy') ");
	ResultSet	rsw = ps2.executeQuery();
	while (rsw.next()) {
	date=rsw.getString(1);
	}
	rsw.close();
	ps2.close();
	List<CommonUtilityBean> pialist = new ArrayList<>();
	ResultSet rs = null;
	PreparedStatement pst = null;
	Statement stq = null;
	Statement stq1 = null;
	

	String query1 = "set datestyle to DMY";
	stq1 = conn.createStatement();
	stq1.executeUpdate(query1);
	stq1.close();

	
	pialist = jdbcTemplate.query(TransRevenueReportQueryUtil.GET_THC_REV_PENDING_TO_BE_BILLED_WITH_PROVISION, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	
	String path = ConfigurationProps.exportFilesPath;
	File fc = new File(path);
	if (fc.exists()) {
	} else {
	fc.mkdirs();
	}
	Email email = new Email();
	String subject= "THC Revenue - Pending To Be Billed With Provision_GFS "+date;
	email.setSubject(subject);
	String filename = createExceltomail(pialist, date, path);

	String from = "appsupport@marsaocean.com"; 

 	String[] to ={"appsupport@marsaocean.com","sgopes@gmail.com","support@paragondynamics.in"};
 
	email.setFromEmailAddress(from);
	email.setToEmailAddress(to);
	String body="<!DOCTYPE html><html>"
	+"<body>"
	+"<p>Hi Team,</p><p>Please find attached report for THC Revenue - Pending To Be Billed With Provision_GFS..</p>"
	+"<p>Best Regards,</p><p>MARSALINER</p>"
	+"</body>"
	+ "</html>";
	email.setBodyHtml(body);
	//email.setBodyText(body);	
	sendMail(email, path + filename);	


	String finalstring="";
	for (int i = 0; i<to.length; i++) {
	finalstring += to[i]+",";
	}
	finalstring = finalstring.substring(0,finalstring.length()-1);
	System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

	String insert_SCHEDULE_MAIL_LOG = " insert into SCHEDULE_MAIL_LOG (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
	" values (?,?,?,?,now()) ";

	PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
	pstInsert.setString(1, email.getSubject());
 pstInsert.setString(2, email.getFromEmailAddress());
	pstInsert.setString(3, finalstring);
	pstInsert.setString(4, "N");
	int affectedRows = pstInsert.executeUpdate();
	System.out.println(affectedRows + " row(s) affected !!");
	pstInsert.close();	




	/*stq = conn.createStatement();
	stq.executeUpdate(query);
	stq.close();*/

	psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
	psl.setString(1, scheduleId);
	psl.setString(2, "PIA_REV scheduler end");
	psl.setString(3, schedularSeqId);
	psl.setString(4, ip);
	psl.execute();

	psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
	psl.setString(1, scheduleId);
	psl.execute();
	conn.close();
	String msg ="Success";
	schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );


	System.out.println("THC_REVENUE####COMPLETED####");
	} catch (Exception e) {
	System.out.println("THC_REVENUE ####ERROR####");
	e.printStackTrace();
	schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
	throw e;
	}finally{
	conn.close();
	}
	}



	public static String createExceltomail(List<CommonUtilityBean> list, String date, String path)
	throws Exception {

	HSSFWorkbook wb = new HSSFWorkbook();
	HSSFSheet sheet1 = wb.createSheet("PIA");
	sheet1.setZoom(4, 5);
	HSSFRow header = sheet1.createRow((short) 0);
	HSSFCellStyle style = wb.createCellStyle();
	HSSFFont font = wb.createFont();

	font.setFontHeight((short) 200);
	font.setFontName("Tahoma");
	font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	style.setFont(font);
	style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	HSSFCell cell = header.createCell((short) 0);
	cell.setCellStyle(style);
	cell.setCellValue("MARSALINER - THC Revenue - Pending To Be Billed With Provision");

	sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 8));

	// HSSFFooter footer = sheet1.getFooter();
 sheet1.setFitToPage(true);
	sheet1.setMargin((short) 0, 0.20);
	sheet1.setMargin((short) 1, 0.20);
	sheet1.setMargin((short) 2, 0.20);
	sheet1.setMargin((short) 3, 0.20);
	sheet1.setMargin((short) 4, 0.20);
	sheet1.setMargin((short) 5, 0.20);
/*	sheet1.setMargin((short) 6, 0.20);
	sheet1.setMargin((short) 7, 0.20);
	sheet1.setMargin((short) 8, 0.20);*/

	
	
	// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
	HSSFPrintSetup ps = sheet1.getPrintSetup();

	// sheet1.setAutobreaks(true);

	ps.setFitHeight((short) 1.5);
	ps.setFitWidth((short) 1.5);
	ps.setFooterMargin(0);
	ps.setLandscape(true);
	ps.setLeftToRight(true);
	ps.setScale((short) 100);
	ps.setPaperSize((short) 11);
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



	
	
	for( CommonUtilityBean list1 : list){
	hssfRow = sheet1.createRow((short) p1);

	cell = hssfRow.createCell((short) 0);
	cell.setCellValue(list1.getRotation_number());

	cell = hssfRow.createCell((short) 1);
	cell.setCellValue(list1.getCurr_rotation());
	
	cell = hssfRow.createCell((short) 2);
	cell.setCellValue("MARSALINER");

	cell = hssfRow.createCell((short) 3);
	cell.setCellValue(list1.getLoading_id());
	
	cell = hssfRow.createCell((short) 4);
	cell.setCellValue(list1.getVessel_name());
	
	cell = hssfRow.createCell((short) 5);
	cell.setCellValue(list1.getVoyage_id());
	
	cell = hssfRow.createCell((short) 6);
	cell.setCellValue(list1.getDischarge_dt());

	cell = hssfRow.createCell((short) 7);
	cell.setCellValue(list1.getShipment_term());
	
	cell = hssfRow.createCell((short) 8);
	cell.setCellValue(list1.getProvision());
	
	cell = hssfRow.createCell((short) 9);
	cell.setCellValue(list1.getDischargePIA());
	
	cell = hssfRow.createCell((short) 10);
	cell.setCellValue(list1.getDischargeTCAmount());
	
	cell = hssfRow.createCell((short) 11);
	cell.setCellValue(list1.getDischargeInvoiceDt());
	
	cell = hssfRow.createCell((short) 12);
	cell.setCellValue(list1.getCurrentPIA());
	
	cell = hssfRow.createCell((short) 13);
	cell.setCellValue(list1.getCurrentTCAmount());
	
	cell = hssfRow.createCell((short) 14);
	cell.setCellValue(list1.getCurrInvoiceDt());
	
	p1++;
	}




	// System.out.println(path);
	FileOutputStream fileOut = new FileOutputStream(path
	+ "THC Revenue - Pending To Be Billed With Provision_GFS_" +date+ ".xls");
	// BufferedOutputStream buffout = new BufferedOutputStream(new
	// FileOutputStream(path + "Raterpt.xls"));
	wb.write(fileOut);
	fileOut.close();
	return "THC Revenue - Pending To Be Billed With Provision_GFS_" +date+ ".xls";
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
	cell.setCellValue("DISCHARGE ROTATION");
	
	cell = row1.createCell((short) 1);
	cell.setCellStyle(style);
	cell.setCellValue("CURRENT ROTATION");
		
	cell = row1.createCell((short) 2);
	cell.setCellStyle(style);
	cell.setCellValue("LINE CODE");

	cell = row1.createCell((short) 3);
	cell.setCellStyle(style);
	cell.setCellValue("LOADING ID");
	
	cell = row1.createCell((short) 4);
	cell.setCellStyle(style);
	cell.setCellValue("VESSEL");

	cell = row1.createCell((short) 5);
	cell.setCellStyle(style);
	cell.setCellValue("VOYAGE");
		
	cell = row1.createCell((short) 6);
	cell.setCellStyle(style);
	cell.setCellValue("DISCHARGE DATE");
	
	cell = row1.createCell((short) 7);
	cell.setCellStyle(style);
	cell.setCellValue("SHIPMENT TERM");
	
	cell = row1.createCell((short) 8);
	cell.setCellStyle(style);
	cell.setCellValue("PROVISIONAL REVENUE");

	cell = row1.createCell((short) 9);
	cell.setCellStyle(style);
	cell.setCellValue("COST BOOKED VOUCHER NO : (PIA - Discharge)");
	
	cell = row1.createCell((short) 10);
	cell.setCellStyle(style);
	cell.setCellValue("COST BOOKED AMOUNT(Discharge)");
	
	cell = row1.createCell((short) 11);
	cell.setCellStyle(style);
	cell.setCellValue("COST BOOKED VOUCHER DATE(Discharge)");
	
	cell = row1.createCell((short) 12);
	cell.setCellStyle(style);
	cell.setCellValue("COST BOOKED VOUCHER NO : (PIA - Load)");
	
	cell = row1.createCell((short) 13);
	cell.setCellStyle(style);
	cell.setCellValue("COST BOOKED AMOUNT(Load)");
	
	cell = row1.createCell((short) 14);
	cell.setCellStyle(style);
	cell.setCellValue("COST BOOKED VOUCHER DATE(Load)");
	
	}

	private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
	HSSFFont font = wb.createFont();
	font.setColor(HSSFColor.BLACK.index);
	font.setFontName("Tahoma");
	font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 11);
	cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	cellStyle.setFont(font);
	cellStyle.setWrapText(true);

	}

	private static void setHeadingborder(HSSFWorkbook wb,
	HSSFCellStyle cellStyle) {
	HSSFFont font = wb.createFont();
	font.setColor(HSSFColor.BLACK.index);
	font.setFontName("Tahoma");
	font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 11);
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