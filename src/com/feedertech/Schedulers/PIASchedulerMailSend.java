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

@Component("PIASchedulerMailSend")
public class PIASchedulerMailSend extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransRevenueReportDAO resn;
	
	@Autowired
	SchedularSummary schedularSummary;
	

	private static String scheduleId;
	@Value("${scheduler.PIAscheduler}")
	public void setScheduleId(String val) {
	PIASchedulerMailSend.scheduleId = val;
	}
	
	public void piaRunScheduleJob() throws Exception {
	Connection conn = null;

	String db = ConfigurationProps.DBConnection;
	String user = ConfigurationProps.DBuserName;
	String password = ConfigurationProps.DBpassword;
	String schedularSeqId = null;

	try {
	System.out.println("PIA ####START####");
	//conn = jdbcTemplate.getDataSource().getConnection();

	Class.forName("org.postgresql.Driver");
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
	psl.setString(2, "PIA Invoice");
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

	/*String piaquery ="with tdl as ( select distinct roNum from( "
	+ "select distinct trim(rotation_number) as roNum from (select rotation_number , created_dt from trans_discharge_load where null_or_empty(rotation_number)=false and line_code='MARSALINER' and created_dt >= '2019-01-01' and rotation_number<>'-' and rotation_number<>'.' and reversed is null "
	+ "union all select curr_rotation , created_dt from trans_discharge_load where null_or_empty(curr_rotation)=false and line_code='MARSALINER' and created_dt >= '2019-01-01' and curr_rotation<>'-' and curr_rotation<>'.' and reversed is null ) as a order by 1 )t1 ), "
	+ "pia as (select LTRIM(description, 'System Invoice Approval ') as roNumber from voyage_provi_alloc where description like 'System Invoice Approval%' ), "
	+ "ro as (select NULLIF(regexp_replace(roNum, '[^0-9.]*','','g'), '') as rotatioNo from tdl where roNum not in (select roNumber from pia)) "
	+ "select rotatioNo from ro where rotatioNo<>'' order by rotatioNo ";

	//	String insertquery = "insert into temp_fls_quot_mail (loading_id,vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,sailing_date,fpod,ts,subslot,bl,shipment,teus)VALUES(?,?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?,?,?,?)";

	pst = conn.prepareStatement(piaquery);
	//List<CommonUtilityBean> pialist = new ArrayList<>();
	rs = pst.executeQuery();
	//	List list=new ArrayList();
	jdbcTemplate.update(TransRevenueReportQueryUtil.DELETE_PIA_SCHEDULER_REASON);
	while (rs.next()) {
	CommonUtilityBean pia = new CommonUtilityBean();
	String rotation = rs.getString("rotatioNo");
	// String rotation = "842654";
	
	String Reason = "";

	String GET_LoadingNO ="select * from fn_invoice_approval('840849','MARSALINER')";
	List<TransRevenueReportBean> list = jdbcTemplate.query(GET_LoadingNO , new BeanPropertyRowMapper<>(TransRevenueReportBean.class)); 
	String loading_id = "" ;
	System.out.println(list);
	TransRevenueReportBean bean= new TransRevenueReportBean();
 List<InvoiceApprovalBean> invoiceBean=null;
	bean.setRotation(rotation);
	bean.setLinecode("MARSALINER");
	
	invoiceBean=resn.piaSchedulerInvoiceApproval(bean);
	
	if(invoiceBean.size()>0) {
	if(invoiceBean.get(0).getReason() != null || "".equals(invoiceBean.get(0).getReason())){
	String status=invoiceBean.get(0).getReason().replaceAll("<li>","");
	status=status.replaceAll("</li>","\n");
	if(!"".equalsIgnoreCase(status) && status != null){
	pia = new CommonUtilityBean();
	pia.setRotation(rotation);
	pia.setReason(status);
	pialist.add(pia);
	System.out.println(status);
	
	//jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_PIA_SCHEDULER_REASON, new Object[] { rotation, "MARSALINER", status});
	int seq = 0, value = 0;
	List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_PIA_SCHEDULER_REASON_SEQ);
	for (Map<String, Object> row : rows) {
	seq = Integer.parseInt(row.get("SEQ_NO").toString());
	}

	value = jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_PIA_SCHEDULER_REASON, new Object[] { seq,rotation, "MARSALINER", status});
	if (value > 0)
	value = seq;
	}
	}else{
	pia = new CommonUtilityBean();
	pia.setRotation(rotation);
	pia.setReason("Ready to generate the PIA");
	pialist.add(pia);
	}
	
	
	
	}
	}
	
	pst.close();
	rs.close();*/
	
	//String query =jdbcTemplate.update(TransRevenueReportQueryUtil"select seq,rotation,line_code,reason from pia_pending_reason";
	/*pialist = jdbcTemplate
	.query(TransRevenueReportQueryUtil.GET_PIA_SCHEDULER_REASON, new Object[] { CommonUtilityBean.class },
	new BeanPropertyRowMapper<>(CommonUtilityBean.class));*/
	pialist = jdbcTemplate.query(TransRevenueReportQueryUtil.GET_PIA_SCHEDULER_REASON, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	
	
 //String path = "E:/Exports/";
	String path = ConfigurationProps.exportFilesPath;
	File fc = new File(path);
	if (fc.exists()) {
	} else {
	fc.mkdirs();
	}
	Email email = new Email();
	String subject= "PIA_PendingToBeApproved_GFS "+date;
	email.setSubject(subject);
	String filename = createExceltomail(pialist, date, path);

	String from = "appsupport@marsaocean.com"; 

	String[] to ={"appsupport@marsaocean.com","support@paragondynamics.in"};
 	email.setFromEmailAddress(from);
	email.setToEmailAddress(to);
	String body="<!DOCTYPE html><html>"
	+"<body>"
	+"<p>Hi Team,</p><p>Please find attached report for MARSALINER - PIA - Pending to be approved..</p>"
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
	psl.setString(2, "PIA scheduler end");
	psl.setString(3, schedularSeqId);
	psl.setString(4, ip);
	psl.execute();

	psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
	psl.setString(1, scheduleId);
	psl.execute();
	conn.close();
	String msg ="Success";
	schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );


	System.out.println("PIA####COMPLETED####");
	} catch (Exception e) {
	System.out.println("PIA ####ERROR####");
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
	cell.setCellValue("GFS_PIA - Pending to be approved");

	sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 7));

	// HSSFFooter footer = sheet1.getFooter();
 sheet1.setFitToPage(true);
	sheet1.setMargin((short) 0, 0.20);
	sheet1.setMargin((short) 1, 0.20);
	sheet1.setMargin((short) 2, 0.20);
	sheet1.setMargin((short) 3, 0.20);
	sheet1.setMargin((short) 4, 0.20);
	sheet1.setMargin((short) 5, 0.20);
	/*sheet1.setMargin((short) 6, 0.20);
	sheet1.setMargin((short) 7, 0.20);*/

	
	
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



	// int tot = 0,totSuccess = 0,totFailed = 0,totNotsent = 0;

	/*while(rs.next()){

	hssfRow = sheet1.createRow((short) p1);

	cell = hssfRow.createCell((short) 0);
	cell.setCellValue(rs.getString(1));

	cell = hssfRow.createCell((short) 1);
	cell.setCellValue(rs.getString(2));

	cell = hssfRow.createCell((short) 2);
	cell.setCellValue(rs.getString(3));

	cell = hssfRow.createCell((short) 3);
	cell.setCellValue(rs.getInt(4));

	cell = hssfRow.createCell((short) 4);
 cell.setCellValue(rs.getInt(5));


	tot = tot + Integer.parseInt(rs.getString(2));
	totSuccess = totSuccess + Integer.parseInt(rs.getString(3));
	totFailed = totFailed + Integer.parseInt(rs.getString(4));
	totNotsent = totNotsent + Integer.parseInt(rs.getString(5));


	p1++;

	}*/
	
	for( CommonUtilityBean list1 : list){
	hssfRow = sheet1.createRow((short) p1);

	cell = hssfRow.createCell((short) 0);
	cell.setCellValue(list1.getRoNum());

	cell = hssfRow.createCell((short) 1);
	cell.setCellValue("MARSALINER");

	cell = hssfRow.createCell((short) 2);
	cell.setCellValue(list1.getExvsl());
	
	cell = hssfRow.createCell((short) 3);
	cell.setCellValue(list1.getExvoyage());
	
	cell = hssfRow.createCell((short) 4);
	cell.setCellValue(list1.getShipmentterm());
	
	cell = hssfRow.createCell((short) 5);
	cell.setCellValue(list1.getDischargedt());

	cell = hssfRow.createCell((short) 6);
	cell.setCellValue(list1.getCurrvsl());

	cell = hssfRow.createCell((short) 7);
	cell.setCellValue(list1.getCurrvye());

	cell = hssfRow.createCell((short) 8);
	cell.setCellValue(list1.getReason());
	
	p1++;
	}

	//	CommonUtilityBean list1 = new CommonUtilityBean();
	
	

	
	/*cell = hssfRow.createCell((short) 3);
	cell.setCellValue(totFailed);

	cell = hssfRow.createCell((short) 4);
	cell.setCellValue(totNotsent);*/




	// System.out.println(path);
	FileOutputStream fileOut = new FileOutputStream(path
	+ "PIA_PendingToBeApproved_GFS_" +date+ ".xls");
	// BufferedOutputStream buffout = new BufferedOutputStream(new
	// FileOutputStream(path + "Raterpt.xls"));
	wb.write(fileOut);
	fileOut.close();
	return "PIA_PendingToBeApproved_GFS_" +date+ ".xls";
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
	cell.setCellValue("DISCHARGE / LOAD ROTATION ");

	cell = row1.createCell((short) 1);
	cell.setCellStyle(style);
	cell.setCellValue("LINE CODE");
	cell = row1.createCell((short) 2);
	cell.setCellStyle(style);
	cell.setCellValue("DISCHARGE VESSEL");

	cell = row1.createCell((short) 3);
	cell.setCellStyle(style);
	cell.setCellValue("DISCHARGE VOYAGE");
	
	cell = row1.createCell((short) 4);
	cell.setCellStyle(style);
	cell.setCellValue("SHIPMENT TERM");
	
	cell = row1.createCell((short) 5);
	cell.setCellStyle(style);
	cell.setCellValue("DISCHARGE DATE");
	
	cell = row1.createCell((short) 6);
	cell.setCellStyle(style);
	cell.setCellValue("LOAD VESSEL");
	
	cell = row1.createCell((short) 7);
	cell.setCellStyle(style);
	cell.setCellValue("LOAD VOYAGE");
	
	cell = row1.createCell((short) 8);
	cell.setCellStyle(style);
	cell.setCellValue("REASON");

	/*cell = row1.createCell((short) 3);
	cell.setCellStyle(style);
	cell.setCellValue("FAILED");

	cell = row1.createCell((short) 4);
	cell.setCellStyle(style);
	cell.setCellValue("NOT YET SENT");*/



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