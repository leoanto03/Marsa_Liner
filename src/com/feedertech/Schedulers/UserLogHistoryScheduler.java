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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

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
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("UserLogHistoryScheduler")
public class UserLogHistoryScheduler extends MailUtility {

	private static String scheduleId;
	@Value("${scheduler.UserLogHistory}")
	public void setScheduleId(String val) {
		UserLogHistoryScheduler.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	public  void runScheduleJob() throws Exception {

		String path =  ConfigurationProps.exportFilesPath;
		String schedularSeqId = null;

		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		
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
		psl.setString(2, "User Log History scheduler start");
		psl.setString(3, schedularSeqId);
		psl.setString(4, ip);
		psl.execute();

			UserLogHistorySchedulerBean loginBean = null;
			List<UserLogHistorySchedulerBean> loginDetailList = new ArrayList<>();
			
			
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

			String probFile = ConfigurationProps.exportFilesPath;

			DateFormat df = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));
			String current = df.format(dateobj);

			
			Statement stq = null;

			String query = "delete from TEMP_FLS_SLOT_MAIL2";
			stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			PreparedStatement psmt = null;
			ResultSet rst = null;
			String userloghistory ="select concat(ul.employee_id,' - ',em.emp_name) userid,concat(ul.form_code,' - ',fmn.form_name) formname,primary_data_id as identifier,action_type actiontype,log_description logdesc,log_date logdate,userip from user_log ul left join employee_master em on em.emp_id=ul.employee_id left join form_master_new fmn on fmn.form_code=ul.form_code where ul.log_date::date=NOW()::date order by ul.log_date desc ";


			psmt = conn.prepareStatement(userloghistory);
			rst = psmt.executeQuery();
			while (rst.next()) {
				loginBean = new UserLogHistorySchedulerBean();
				loginBean.setUserId(rst.getString("userid"));
				loginBean.setFormName(rst.getString("formname"));
				loginBean.setIdentifier(rst.getString("identifier"));
				loginBean.setActionType(rst.getString("actiontype"));
				loginBean.setLogDesc(rst.getString("logdesc"));
				loginBean.setLogDate(rst.getString("logdate"));
				loginBean.setIpAddress(rst.getString("userip"));
				
				loginDetailList.add(loginBean);
			}
			rst.close();
			psmt.close();

			String filename = createExceltomail(loginDetailList, date, conn, path);

			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			System.out.println(path);

			Email email = new Email();
			
			String from = "appsupport@marsaocean.com";

			// String[] to = {"iffah@feedertech.sg","support@feedertech.sg"};
						String[] to = {"support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com"};

						// String[] to = {"md.abbasworld@gmail.com"};
						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);

						StringBuffer st = new StringBuffer();
						st.append("<html><body>");
						st.append("\n\n\n\nThanks,\n\n<br>");
						st.append("\n\n Team - Marsa Ocean");
						st.append("</body></html>");

						email.setBodyHtml(st.toString());
						email.setSubject("User Log History - (MARSALINER) - "+date);
						String[] bccMail = { "kishore@paragondynamics.in"  };
						email.setBccEmailAddress(bccMail);
						sendMail(email, path + filename);
						
						psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
						psl.setString(1, scheduleId);
						psl.setString(2, "User Log History scheduler end");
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

	public static String[] separtormailIds(String toAdd) throws Exception {

		String[] str = toAdd.split(",");
		return str;
	}
	
	
	public static String createExceltomail(List<UserLogHistorySchedulerBean> loginList, String date, Connection connect, String path) throws Exception {

		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet1 = wb.createSheet("User Log");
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
		cell.setCellValue("User Log History");

		sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 6));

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

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

		for (UserLogHistorySchedulerBean loginBeaninner : loginList) {


			String status = "";
			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(loginBeaninner.getUserId());

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(loginBeaninner.getFormName());

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(loginBeaninner.getIdentifier());

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(loginBeaninner.getActionType());

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(loginBeaninner.getLogDesc());
			
			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(loginBeaninner.getLogDate());
			
			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(loginBeaninner.getIpAddress());

			p1++;

		}

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		FileOutputStream fileOut = new FileOutputStream(path + "UserLogDetails-" + date + ".xlsx");
		wb.write(fileOut);
		fileOut.close();
		return "UserLogDetails-" + date + ".xlsx";

	}
	
	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {

		XSSFRow row1 = sheet1.createRow((short) 1);
		XSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("USER ID");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("FORM NAME");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("IDENTIFIER");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("ACTION TYPE");		

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("LOG DESCRIPTION");	

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("LOG DATE");	

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("IP ADDRESS");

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
}
