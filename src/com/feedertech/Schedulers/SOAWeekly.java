package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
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

@Component("SOAWeeklyschedular")
public class SOAWeekly  extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;


	private static String scheduleId;
	@Value("${scheduler.SoaWeekly.View}")
	public void setScheduleId(String val) {
		SOAWeekly.scheduleId = val;
	}


	public void SoaWeekly() throws Exception {
		Connection conn = null;
		Connection conn1 = null;
		Connection conn2 = null;
		
		 String db = ConfigurationProps.DBConnection;
		 String user = ConfigurationProps.DBuserName;
		 String password = ConfigurationProps.DBpassword;

		try {
			conn = DriverManager.getConnection(db, user, password);//MARSALINER
			conn1 = DriverManager.getConnection("jdbc:postgresql://91.75.72.212:5432/NASIR_TEST", "postgres","IWS@Paragon$321");//Nasir
			conn2 = DriverManager.getConnection("jdbc:postgresql://213.42.28.70:1521/feedertech_db", "postgres","Paragon@01");//SSF

			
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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Soa Weekly scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute(); 

			ResultSet rs = null;
			PreparedStatement pst = null;
			ResultSet rs1 = null;
			PreparedStatement pst1 = null;
			ResultSet rs2 = null;
			PreparedStatement pst2 = null;

			String sToDate = "";
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			sToDate = sdf.format(new Date());
			
			PreparedStatement j = conn.prepareStatement("Delete from soa_weekly_temp");
			j.execute();
			
			String gfsQuery= " with a as ( " + 
					"	  select * from vw_soa_consolidated('COMPANYWISE', null, null, null, null, '" + sToDate + "') order by balanceamount desc limit 20 " + 
					"  ) " + 
					"	  select payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
					"	 0 as creditcap,credit_days, 0 as lastweekremit,0 as todayremit,'MARSALINER'::character varying as company from a join payer_master on payercode=acct_head_code ";

			pst = conn.prepareStatement(gfsQuery);
			rs = pst.executeQuery();
			
			while (rs.next()) {

				PreparedStatement i = conn.prepareStatement("Insert into soa_weekly_temp(payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
						" creditcap, creditdays, lastweekremit, todayremit, company)" + "Values('"
						+ rs.getString("payercode")
						+ "','"
						+ rs.getString("payername")
						+ "','"
						+ rs.getDouble("balanceamount")
						+ "','"
						+ rs.getDouble("days0to30")
						+ "',"
						+ rs.getDouble("days30to45")
						+ ","
						+ rs.getDouble("days45to60")
						+ ","
						+ rs.getDouble("days60andabove")
						+ ","
						+ rs.getDouble("days90andabove")
						+ ",'"
						+ rs.getDouble("days100andabove")
						+ "','"
						+ rs.getInt("creditcap")
						+ "','"
						+ rs.getInt("credit_days")
						+ "','"
						+ rs.getInt("lastweekremit")
						+ "','"
						+ rs.getInt("todayremit")
						+ "','"
						+ rs.getString("company")+ "')");
				i.execute(); 

			}
			pst.close();
			rs.close();


			try {
				String iwsQuery= " with a as ( " + 
						"	  select * from vw_soa_consolidated('COMPANYWISE', null, null, null, null, '" + sToDate + "') order by balanceamount desc limit 20 " + 
						"  ) " + 
						"	  select payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
						"	 0 as creditcap,credit_days, 0 as lastweekremit,0 as todayremit,'IWS'::character varying as company from a join payer_master on payercode=acct_head_code ";

				pst1 = conn1.prepareStatement(iwsQuery);
				rs1 = pst1.executeQuery();
				
				while (rs1.next()) {


					PreparedStatement i = conn.prepareStatement("Insert into soa_weekly_temp(payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
						" creditcap, creditdays, lastweekremit, todayremit, company)" + "Values('"
						+ rs1.getString("payercode")
						+ "','"
						+ rs1.getString("payername")
						+ "','"
						+ rs1.getDouble("balanceamount")
						+ "','"
						+ rs1.getDouble("days0to30")
						+ "',"
						+ rs1.getDouble("days30to45")
						+ ","
						+ rs1.getDouble("days45to60")
						+ ","
						+ rs1.getDouble("days60andabove")
						+ ","
						+ rs1.getDouble("days90andabove")
						+ ",'"
						+ rs1.getDouble("days100andabove")
						+ "','"
						+ rs1.getInt("creditcap")
						+ "','"
						+ rs1.getInt("credit_days")
						+ "','"
						+ rs1.getInt("lastweekremit")
						+ "','"
						+ rs1.getInt("todayremit")
						+ "','"
						+ rs1.getString("company")+ "')");
					i.execute(); 
							 
				}
				pst1.close();
				rs1.close();
				conn1.close();

			} catch (Exception e) {
				e.printStackTrace();
				throw e;
			}
			
			
			
			try {
				String ssfQuery= " with a as ( " + 
						"	  select * from vw_soa_consolidated('COMPANYWISE', null, null, null, null, '" + sToDate + "') order by balanceamount desc limit 10 " + 
						"  ) " + 
						"	  select payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
						"	 0 as creditcap,credit_days, 0 as lastweekremit,0 as todayremit,'MARSALINER'::character varying as company from a join payer_master on payercode=acct_head_code ";

				pst2 = conn2.prepareStatement(ssfQuery);
				rs2 = pst2.executeQuery();
			 
				
				while (rs2.next()) {


					PreparedStatement i = conn.prepareStatement("Insert into soa_weekly_temp(payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
						" creditcap, creditdays, lastweekremit, todayremit, company)" + "Values('"
						+ rs2.getString("payercode")
						+ "','"
						+ rs2.getString("payername")
						+ "','"
						+ rs2.getDouble("balanceamount")
						+ "','"
						+ rs2.getDouble("days0to30")
						+ "',"
						+ rs2.getDouble("days30to45")
						+ ","
						+ rs2.getDouble("days45to60")
						+ ","
						+ rs2.getDouble("days60andabove")
						+ ","
						+ rs2.getDouble("days90andabove")
						+ ",'"
						+ rs2.getDouble("days100andabove")
						+ "','"
						+ rs2.getInt("creditcap")
						+ "','"
						+ rs2.getInt("credit_days")
						+ "','"
						+ rs2.getInt("lastweekremit")
						+ "','"
						+ rs2.getInt("todayremit")
						+ "','"
						+ rs2.getString("company")+ "')");
					i.execute(); 
							 
				}
				pst2.close();
				rs2.close();
				conn2.close();

			} catch (Exception e) {
				e.printStackTrace();
				throw e;
			}
			
			int week = 0;
		    PreparedStatement psw  = conn.prepareStatement("select * from get_week_no_current_date()");
			ResultSet rsw = psw .executeQuery();
			while (rsw.next()) {
				  week = rsw.getInt(1);

			}
			rsw.close();
			psw.close();
			
			Email email = new Email();
			StringBuffer st = new StringBuffer();
			st.append("Dear Team, Please Find the Attached SOA Week Report : "+week);
			st.append(System.getProperty("line.separator"));
			st.append(System.getProperty("line.separator"));
			st.append(System.getProperty("line.separator"));
			st.append("\n\n\n\nThanks,");
			st.append(System.getProperty("line.separator"));
			st.append("\n\n Team - marsashipping");
			
			 String finalquery = 	 
			 		" select payercode,payername,balanceamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove, " + 
			 		" creditcap, creditdays, lastweekremit, todayremit, company from soa_weekly_temp order by ( (regexp_split_to_array(BTRIM(payername), '\\s+'))[1])  asc ";
					 

				PreparedStatement pst4 = conn.prepareStatement(finalquery);
				ResultSet rs4 = pst4.executeQuery();
			
			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}
			
 			String filename = createExceltomail(rs4, sToDate,week, path);


 			String from = "appsupport@marsaocean.com"; 			
 			String[] to = {"appsupport@marsaocean.com" };
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyHtml(st.toString());
			email.setSubject("SOA Week Report : "+week);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			sendMail(email, path + filename);
			 
			 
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
					int affectedRows = pstInsert.executeUpdate();
					System.out.println(affectedRows + " row(s) affected !!");
					pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Soa Weekly scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close(); 

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} finally {
			conn.close();
			conn1.close();
			conn2.close();
		}
	}
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	
	public static String createExceltomail(ResultSet rs, String date,Integer week, String path)
			throws Exception {

		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet1 = wb.createSheet("SOA - "+week);
		sheet1.setZoom(4, 5);
		XSSFRow header = sheet1.createRow((short) 0);
		XSSFCellStyle style = wb.createCellStyle();
		XSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		XSSFCell cell = header.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("WEEK     -");
		
		 cell = header.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue(week);
 
		sheet1.setFitToPage(true);
		sheet1.setZoom(4, 5);
		XSSFPrintSetup ps = sheet1.getPrintSetup();

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);
		
		XSSFRow hssfRow = null;

		int p1 = 2;

		XSSFColor color_green = getXSSFColor("79F9AF");
		XSSFColor color_orange = getXSSFColor("F48D4A");
		XSSFColor color_blue = getXSSFColor("809AF9");
		
		Font font1 = wb.createFont();
		XSSFCellStyle gfsstyle = wb.createCellStyle();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial Black");
		gfsstyle.setFillForegroundColor(color_green);
		gfsstyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		gfsstyle.setFont(font1);
		//gfsstyle.setWrapText(true);
		//gfsstyle.setAlignment(CellStyle.ALIGN_CENTER);
		gfsstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
		 
		
		Font font5 = wb.createFont();
		XSSFCellStyle iwsstyle = wb.createCellStyle();
		font5.setFontHeight((short) 200);
		font5.setFontName("Arial Black");
		iwsstyle.setFillForegroundColor(color_orange);
		iwsstyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
		iwsstyle.setFont(font5);
		//iwsstyle.setWrapText(true);
		//iwsstyle.setAlignment(CellStyle.ALIGN_CENTER);
		iwsstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
		  
		Font font6 = wb.createFont();
		XSSFCellStyle my_style = wb.createCellStyle();
		font6.setFontHeight((short) 200);
		font6.setFontName("Arial Black");
		font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font6.setColor(IndexedColors.WHITE.getIndex());
		my_style.setFillForegroundColor(color_blue);
		my_style.setFillPattern(CellStyle.SOLID_FOREGROUND);
		my_style.setFont(font6);
		my_style.setWrapText(true);
		my_style.setAlignment(CellStyle.ALIGN_CENTER);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style.setBottomBorderColor(HSSFColor.BLACK.index);
		my_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style.setLeftBorderColor(HSSFColor.BLACK.index);
		my_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style.setRightBorderColor(HSSFColor.BLACK.index);
		my_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style.setTopBorderColor(HSSFColor.BLACK.index);
		my_style.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


		getheadings(sheet1, wb,my_style);
		sheet1.createFreezePane(0, 2);
       int slno=1 ;

			while(rs.next()){
				XSSFCellStyle sstyle=null;
						hssfRow = sheet1.createRow((short) p1);
						int calcrow1=p1+1;
						if("MARSALINER".equalsIgnoreCase(rs.getString("company"))){
							sstyle= gfsstyle;
						}else {
							sstyle=iwsstyle;
						}

						cell = hssfRow.createCell((short) 0);
						cell.setCellValue(slno++);

						cell = hssfRow.createCell((short) 1);
						cell.setCellValue(rs.getString("payername"));
						cell.setCellStyle(sstyle);

						cell = hssfRow.createCell((short) 2);
						cell.setCellValue(rs.getInt("creditcap"));
						cell.setCellStyle(sstyle);

						cell = hssfRow.createCell((short) 3);
						cell.setCellValue(rs.getInt("creditdays"));
						cell.setCellStyle(sstyle);

						cell = hssfRow.createCell((short) 4);
						cell.setCellValue(rs.getDouble("balanceamount"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 5);
						cell.setCellValue(rs.getDouble("days0to30"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 6);
						cell.setCellValue(rs.getDouble("days30to45"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 7);
						cell.setCellValue(rs.getDouble("days45to60"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 8);
						cell.setCellValue(rs.getDouble("days60andabove"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 9);
						cell.setCellValue(rs.getDouble("days90andabove"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 10);
						cell.setCellValue(rs.getDouble("days100andabove"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 11);
						cell.setCellValue(rs.getDouble("lastweekremit"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 12);
						cell.setCellValue(rs.getDouble("todayremit"));
						cell.setCellStyle(sstyle);
						
						cell = hssfRow.createCell((short) 13);
						cell.setCellFormula("SUM(G"+calcrow1+"+H"+calcrow1+"+I"+calcrow1+"+J"+calcrow1+"+K"+calcrow1+")");
						cell.setCellStyle(sstyle);

					p1++;
		}
								int calcrow=p1;
								hssfRow = sheet1.createRow((short) p1);
								
								cell = hssfRow.createCell((short) 0);
								cell.setCellValue("");
								cell.setCellStyle(my_style);
									
								cell = hssfRow.createCell((short) 1);
								cell.setCellValue("TOTAL");
								cell.setCellStyle(my_style);
								
								cell = hssfRow.createCell((short) 2);
								cell.setCellValue("");
								cell.setCellStyle(my_style);
								
								cell = hssfRow.createCell((short) 3);
								cell.setCellValue("");
								cell.setCellStyle(my_style);

								cell = hssfRow.createCell((short) 4);
								cell.setCellFormula("SUM(E2:E" + calcrow + ")");
								cell.setCellStyle(my_style);

								cell = hssfRow.createCell((short) 5);
								cell.setCellFormula("SUM(F2:F" + calcrow + ")");
								cell.setCellStyle(my_style);

								cell = hssfRow.createCell((short) 6);
								cell.setCellFormula("SUM(G2:G" + calcrow + ")");
								cell.setCellStyle(my_style);

								cell = hssfRow.createCell((short)7);
								cell.setCellFormula("SUM(H2:H" + calcrow + ")");
								cell.setCellStyle(my_style);
						        
						        cell = hssfRow.createCell((short)8);
						        cell.setCellFormula("SUM(I2:I" + calcrow + ")");
						        cell.setCellStyle(my_style);
						        
						        cell = hssfRow.createCell((short)9);
						        cell.setCellFormula("SUM(J2:J" + calcrow + ")");
						        cell.setCellStyle(my_style);

						        cell = hssfRow.createCell((short)10);
						        cell.setCellFormula("SUM(K2:K" + calcrow + ")");
						        cell.setCellStyle(my_style);
						        
						        cell = hssfRow.createCell((short)11);
						        cell.setCellFormula("SUM(L2:L" + calcrow + ")");
						        cell.setCellStyle(my_style);
						        
						        cell = hssfRow.createCell((short)12);
						        cell.setCellFormula("SUM(M2:M" + calcrow + ")");
						        cell.setCellStyle(my_style);
						        
						        cell = hssfRow.createCell((short)13);
						        cell.setCellFormula("SUM(N2:N" + calcrow + ")");
						        cell.setCellStyle(my_style);

						        for (int i = 0; i < 13; i++) {
									sheet1.autoSizeColumn(i);
								}

		 System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path
				+ "SOA Weekly Report-" + week + ".xlsx");
		wb.write(fileOut);
		fileOut.close();
		return "SOA Weekly Report-" + week + ".xlsx";
	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb,XSSFCellStyle style) {

				XSSFRow row1 = sheet1.createRow((short) 1);
				// Or do it on one line.

				XSSFCell cell = row1.createCell((short) 0);
				cell.setCellStyle(style);
				cell.setCellValue("SlNo");

				cell = row1.createCell((short) 1);
				cell.setCellStyle(style);
				cell.setCellValue("Customer");

				cell = row1.createCell((short) 2);
				cell.setCellStyle(style);
				cell.setCellValue("Credit Cap");

				cell = row1.createCell((short) 3);
				cell.setCellStyle(style);
				cell.setCellValue("Credit Days");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(style);
				cell.setCellValue("Total");
				
				cell = row1.createCell((short) 5);
				cell.setCellStyle(style);
				cell.setCellValue("1-30");

				cell = row1.createCell((short) 6);
				cell.setCellStyle(style);
				cell.setCellValue("30-45");

				cell = row1.createCell((short) 7);
				cell.setCellStyle(style);
				cell.setCellValue("45-60");

				cell = row1.createCell((short) 8);
				cell.setCellStyle(style);
				cell.setCellValue("60-90");
				
				cell = row1.createCell((short) 9);
				cell.setCellStyle(style);
				cell.setCellValue("90-100");
				
				cell = row1.createCell((short) 10);
				cell.setCellStyle(style);
				cell.setCellValue("100+");

				cell = row1.createCell((short) 11);
				cell.setCellStyle(style);
				cell.setCellValue("Last Week Remit");

				cell = row1.createCell((short) 12);
				cell.setCellStyle(style);
				cell.setCellValue("Today Remit");

				cell = row1.createCell((short) 13);
				cell.setCellStyle(style);
				cell.setCellValue("Due Amt/ Sch");



	}

		 
}
