package com.feedertech.Schedulers;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.dangerousGoods.DangerousGoodsService;
import com.feedertech.operations.dangerousGoods.DangerousGoodsTktBean;

@Component("DGTicketdailyReportScheduler")
@Async
public class DGTicketdailyReportScheduler extends MailUtility {
	private static String scheduleId;

	@Value("${scheduler.DGTicketdailyReportScheduler}")
	public void setScheduleId(String val) {
		DGTicketdailyReportScheduler.scheduleId = val;
	}

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;

	
	@Autowired
	DangerousGoodsService DangerousGoodsService;
	@Autowired
	SchedularSummary schedularSummary;
	
 	public void runScheduleJob() throws Exception {
		Connection conn = null;
		StringBuffer st = new StringBuffer();
		String schedularSeqId = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		try {

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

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
			psl.setString(2, "DGTicketdailyReportScheduler  start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			 ResultSet  rsspd = null;
			 String rev = "select sp_upd_dgtkt_autoclose()";
			 PreparedStatement  pstspd = conn.prepareStatement(rev); 
			 rsspd = pstspd.executeQuery();

			  

			String  query1 = "select  * from  get_dgtkt_mail_details()";

			
			PreparedStatement pst = conn.prepareStatement(query1);
			ResultSet rs  = pst.executeQuery();
			
			List<DangerousGoodsTktBean> list = new ArrayList<>();
			DangerousGoodsTktBean bean = null;

 				while (rs.next()) {
					
					bean = new DangerousGoodsTktBean();
 					bean.setSubject(rs.getString("mail_subject"));
 					bean.setFromMailId(rs.getString("from_mail"));
					bean.setReceivedDate(rs.getString("recv_updated_date"));
					bean.setDgTktNo(rs.getString("dg_tkt_no"));
					bean.setStatus(rs.getString("status"));
 					list.add(bean);
				
				}
				Date date1 = new Date();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
				
				 
				 String filePath = ConfigurationProps.exportFilesPath;
				String fileName = filePath + "/DG_TICKET_DAILY_REPORT_" + sdf1.format(date1) + ".xlsx";
				
				
				excellExport(list, fileName, sdf.format(date1));
				
				
				Email email = new Email();
				StringBuffer sbq = new StringBuffer("<HTML><BODY><span style='font-size: 11pt;color: red;'>DO NOT REPLY TO THIS EMAIL ID. THIS IS A NO-REPLY EMAIL ADDRESS</span><br><br>");
				sbq.append("<TABLE align="
						+ "'left'><TR><TD align='left'>Dear All</TD></TR><TR><TD>&nbsp;</TD></TR><TR><TD>&nbsp;</TD></TR><TR><TD>&nbsp;</TD></TR><TR><TD align='left'>Please find attached the list of tickets open or pending for more than 24 hours.</TD></TR><TR><TD>&nbsp;</TD></TR><TR><TD>&nbsp;</TD></TR><TR><TD align='left'>Thanks,<br>Team - marsashipping</td></tr></table></body></html>");
				
				
				
				String from = "appsupport@marsaocean.com"; 			
	 			String[] to = {"appsupport@marsaocean.com,appsupport@marsaocean.com" };
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBodyHtml(sbq.toString());
				email.setSubject("DG TICKET DAILY REPORT : "+sdf.format(date1));
				String[] bccMail = { "sumanSundara8@gmail.com" };
				email.setBccEmailAddress(bccMail);
				
				
				

				sendMail(email, fileName);
				 
				
				
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "DGTicketdailyReportScheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,"Success" );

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
 	
 	private void excellExport(List<DangerousGoodsTktBean> list, String fileName, String format) {

 		String file = fileName;
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();
			XSSFColor my_color_flag = new XSSFColor(new java.awt.Color(130, 157, 196));
			
 			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			mainHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			mainHeaderStyle.setFillForegroundColor(my_color_flag);	

			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
		 

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFColor newcolor = new XSSFColor(new java.awt.Color(165, 212, 118));

			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			subHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFillForegroundColor(newcolor);
			
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font fonts1 = wb.createFont();
			fonts1.setFontHeight((short) 50);
			fonts1.setFontName("Arial");
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonts1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(fonts1);
 			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			Sheet sheet1 = wb.createSheet("DG TICKET  DAILY REPORT");
			
			
			
			setExcelSubHeaderStats(sheet1,list, mainHeaderStyle,subHeaderStyle,my_style2, format);
 			
 
 			
			
			for (int i = 0; i < 4; i++) {
				sheet1.autoSizeColumn(i);
			}
			writeExcel(wb, fileName);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return;
		
		
	}

	private void setExcelSubHeaderStats(Sheet sheet1, List<DangerousGoodsTktBean> list, XSSFCellStyle mainHeaderStyle, XSSFCellStyle subHeaderStyle, XSSFCellStyle my_style2, String format) {




		try {
			
			int rowNumber = 0;			
			int count = 0;			

			Row rowHead = sheet1.createRow(rowNumber);
			rowHead.setHeight((short) 700);
			
			Cell cellH = rowHead.createCell(rowNumber++);
			cellH.setCellStyle(mainHeaderStyle);
			cellH.setCellValue("DG TICKET  DAILY REPORT - "+format);
			sheet1.addMergedRegion(new CellRangeAddress(0,1,0,5)); 

			
			
			Row row0 = sheet1.createRow(3);
			row0.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);

		    Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("S NO");
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Received From");



			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Received Date	");

			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mail Subject	");
 

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DG TKT ID	");
 		
			
			
			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ticket Status");
			 
			
			Integer record = 4;
			int sno = 1;
			for (DangerousGoodsTktBean values : list) {
				
				   int checkc = 0;
				   Row row01 = sheet1.createRow(record++);

				    Cell cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);					
				    cell2.setCellValue(sno++);
 				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getFromMailId());
				    
				    
				    
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getReceivedDate());
				    

				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getSubject());
 
					
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getDgTktNo());
					
 
				    cell2 = row01.createCell(checkc++);
				    cell2.setCellStyle(my_style2);
				    cell2.setCellValue(values.getStatus());
				     
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}


		
		
		
	}

	public   void updateErrorMsg(String scheduleId, String schedularSeqId, String msg) {
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String query = "update dg_scheduler_log set error_msg=? where scheno = ? and scheduler_id =?";
		
		int i = jdbcTemplate.update(query,msg.toString(),scheduleId,schedularSeqId);
		}
		catch (Exception e2){
			e2.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String fileName) {

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	
	public void runNoonSchedule() {
		Email email = new Email();
		
		System.out.print("Noon schduele start");

		String[] toEmailId = {
			    "Kausalya@marsagrp.com"
			};
		
	    try {

	        String sql = "SELECT " +
	                "c.noon_report_entry_id, " +
	                "CAST(c.current_rob AS NUMERIC) AS current_rob, " +
	                "h.vessel_code, " +
	                "TO_CHAR(h.report_date, 'DD-MM-YYYY') AS report_date, " +
	                "h.location, " +
	                "h.destination " +
	                "FROM noon_report_entry_consumption_tbl c " +
	                "JOIN noon_report_hdr h " +
	                "ON c.noon_report_entry_id = h.noon_report_entry_id " +
	                "WHERE c.consumption_tbl_heading = 'Total Fuel oil' " +
	                "AND c.current_rob ~ '^[0-9]+(\\.[0-9]+)?$' " +
	                "AND CAST(c.current_rob AS NUMERIC) <= 100";

	        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql);

	        // 👉 No data → no mail
	        if (list == null || list.isEmpty()) {
	            return;
	        }

	        // 👉 Build HTML Mail
	        StringBuilder html = new StringBuilder();

	        html.append("<html><body>");
	        html.append("<h3>Fuel Alert - ROB ≤ 100 MT</h3>");
	        html.append("<table border='1' style='border-collapse:collapse; width:100%;'>");

	        html.append("<tr style='background-color:#f2f2f2;'>")
	            .append("<th>Vessel</th>")
	            .append("<th>Report Date</th>")
	            .append("<th>Location</th>")
	            .append("<th>Destination</th>")
	            .append("<th>Current ROB (MT)</th>")
	            .append("</tr>");

	        for (Map<String, Object> row : list) {

	            html.append("<tr>")
	                .append("<td>").append(row.get("vessel_code")).append("</td>")
	                .append("<td>").append(row.get("report_date")).append("</td>")
	                .append("<td>").append(row.get("location")).append("</td>")
	                .append("<td>").append(row.get("destination")).append("</td>")
	                .append("<td>").append(row.get("current_rob")).append("</td>")
	                .append("</tr>");
	        }

	        html.append("</table>");
	        html.append("</body></html>");
	        String subject = "Noon Report Fuel Alert !! ";
	        email.setSubject(subject);
	        email.setToEmailAddress(toEmailId);
	        email.setBodyHtml(html.toString());

	        // 👉 Send Email
	        MailUtility.sendMail(email,"");
	    } catch (Exception e) {
	        e.printStackTrace(); // ⚠️ Replace with logger in real project
	    }
	}
	
}
