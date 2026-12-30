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

@Component("SalesReport")
public class SalesReport extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.SalesReport}")
	public void setScheduleId(String val) {
		SalesReport.scheduleId = val;
	}

//	@Async
	public void runScheduleJob() throws Exception {
		Connection conn = null;
		// String[] seqnum = seq;
		// System.out.println(args);

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

		try {
			System.out.println("SalesReport####START####");
			// conn = jdbcTemplate.getDataSource().getConnection();
			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, user, password);

			/*
			 * String schedularSeqId = null; ResultSet rsSeq=null;
			 * PreparedStatement
			 * pslSeq=conn.prepareStatement(SchedulerQueryUtil.
			 * Generate_Sch_seq); rsSeq= pslSeq.executeQuery();
			 * while(rsSeq.next()){ schedularSeqId =
			 * rsSeq.getString("scheduler_id"); }
			 */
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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "SalesReport scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yyyy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String query1 = " select bl_no,hub as Service_Hub, VESSEL,  VOYAGE_ID as Voyage, SECTOR,  TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'dd mon YYYY') as SailingDate, "
					+ "  TO_CHAR(to_date(APPROVED_DT,'dd-mon-yyyy') ,'dd mon YYYY') as ApprovedDate,  MLO as CUSTOMER, STACK, pol, POL_ISO_CODE , pod,  POD_ISO_CODE , fpod,FPOD_ISO_CODE,  "
					+ "  (case when POD_ISO_CODE = fpod_iso_code then 'N' else 'Y' end) as TS,'1-'||TO_CHAR(to_date(SAILING_DT,'dd-mon-yyyy') ,'Mon-YY') as month, SLOP_CODE as SLOT,SUBSLOT, m20,m40, m45, d20, d40,d45,  r20,r40,  oog20, oog40, "
					+ "  RI20,RI40, mh40,dh40,rh40, di20,di40,mi20,mi40, FLEXI_20,FLEXI_40,IMCO_20 as IMCO51_20,IMCO_40 as IMCO51_40,SLOT_LOSS as slotLoss, TOT_20S,  TOT_40S, "
					+ "  total_teus as TOTALTEUS, TOTAL_MTYS,TOTAL_LADEN, TOTAL_DRY ,TOTAL_RFS , TOTAL_OOG,  TOTAL_IMCO , weight,(case when WEEK = '53' then '01' else WEEK end) as WEEK, "
					+ " remarks,INCHARGE,INVOICE_TO,SHIPMENT, SPECIAL,billing_terms,WO_NO,VESSEL_OPTR, ACTIVITY_NAME,MLO_CATEGORY,total_mtys_moves_20 mtys_moves_20, total_mtys_moves_40 mtys_moves_40, total_laden_moves_20 laden_moves_20,"
					+ " total_laden_moves_40 laden_moves_40, total_moves,GET_VOYAGE_MKTG(VOYAGE_ID) Flag,"
					+" coalesce((select customer_group_name from customer_group_master  where customer_group_id  in (select customer_group_id from customer_group_detail_master where  customer_code  in (select mlo_code  from mlo_master  where  mlo_short_name=MLO))),MLO) as mloGroupName "
					+" from VW_SALES_RPT_NEW_FEEDER"
					+ "  where hub='SINGAPORE' and to_char(SAILING_DT::date, 'YYYYMMDD') >= to_char((now() - interval '30 day'), 'YYYYMMDD') order by  sailingDate  ,Voyage";
			PreparedStatement pst = conn.prepareStatement(query1);
			ResultSet rs = pst.executeQuery();
			System.out.println("query1 :" + query1);

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("Sales Report");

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

			int count = 0;

			while (rs.next()) {
				XSSFRow header1 = sheet1.createRow(++count);

				Cell cell = header1.createCell(0);
				cell.setCellValue(rs.getString("bl_no"));

				cell = header1.createCell(1);
				cell.setCellValue(rs.getString("Service_Hub"));

				cell = header1.createCell(2);
				cell.setCellValue(rs.getString("VESSEL"));

				cell = header1.createCell(3);
				cell.setCellValue(rs.getString("Voyage"));

				cell = header1.createCell(4);
				cell.setCellValue(rs.getString("SECTOR"));

				cell = header1.createCell(5);
				cell.setCellValue(rs.getString("SailingDate"));

				cell = header1.createCell(6);
				cell.setCellValue(rs.getString("ApprovedDate"));

				cell = header1.createCell(7);
				cell.setCellValue(rs.getString("CUSTOMER"));

				cell = header1.createCell(8);
				cell.setCellValue(rs.getString("STACK"));

				cell = header1.createCell(9);
				cell.setCellValue(rs.getString("pol"));

				cell = header1.createCell(10);
				cell.setCellValue(rs.getString("POL_ISO_CODE"));

				cell = header1.createCell(11);
				cell.setCellValue(rs.getString("pod"));

				cell = header1.createCell(12);
				cell.setCellValue(rs.getString("POD_ISO_CODE"));

				cell = header1.createCell(13);
				cell.setCellValue(rs.getString("fpod"));
				
				cell = header1.createCell(14);
				cell.setCellValue(rs.getString("FPOD_ISO_CODE"));

				cell = header1.createCell(15);
				cell.setCellValue(rs.getString("TS"));

				cell = header1.createCell(16);
				cell.setCellValue(rs.getString("month"));

				cell = header1.createCell(17);
				cell.setCellValue(rs.getString("SLOT"));

				cell = header1.createCell(18);
				cell.setCellValue(rs.getString("SUBSLOT"));

				cell = header1.createCell(19);
				cell.setCellValue(rs.getInt("m20"));

				cell = header1.createCell(20);
				cell.setCellValue(rs.getInt("m40"));

				cell = header1.createCell(21);
				cell.setCellValue(rs.getInt("m45"));

				cell = header1.createCell(22);
				cell.setCellValue(rs.getInt("d20"));

				cell = header1.createCell(23);
				cell.setCellValue(rs.getInt("d40"));

				cell = header1.createCell(24);
				cell.setCellValue(rs.getInt("d45"));

				cell = header1.createCell(25);
				cell.setCellValue(rs.getInt("r20"));

				cell = header1.createCell(26);
				cell.setCellValue(rs.getInt("r40"));

				cell = header1.createCell(27);
				cell.setCellValue(rs.getInt("oog20"));

				cell = header1.createCell(28);
				cell.setCellValue(rs.getInt("oog40"));

				cell = header1.createCell(29);
				cell.setCellValue(rs.getInt("RI20"));

				cell = header1.createCell(30);
				cell.setCellValue(rs.getInt("RI40"));

				cell = header1.createCell(31);
				cell.setCellValue(rs.getInt("mh40"));

				cell = header1.createCell(32);
				cell.setCellValue(rs.getInt("dh40"));

				cell = header1.createCell(33);
				cell.setCellValue(rs.getInt("rh40"));

				cell = header1.createCell(34);
				cell.setCellValue(rs.getInt("di20"));

				cell = header1.createCell(35);
				cell.setCellValue(rs.getInt("di40"));

				cell = header1.createCell(36);
				cell.setCellValue(rs.getInt("mi20"));

				cell = header1.createCell(37);
				cell.setCellValue(rs.getInt("mi40"));

				cell = header1.createCell(38);
				cell.setCellValue(rs.getInt("FLEXI_20"));

				cell = header1.createCell(39);
				cell.setCellValue(rs.getInt("FLEXI_40"));

				cell = header1.createCell(40);
				cell.setCellValue(rs.getInt("IMCO51_20"));

				cell = header1.createCell(41);
				cell.setCellValue(rs.getInt("IMCO51_40"));

				cell = header1.createCell(42);
				cell.setCellValue(rs.getInt("slotLoss"));

				cell = header1.createCell(43);
				cell.setCellValue(rs.getInt("TOT_20S"));

				cell = header1.createCell(44);
				cell.setCellValue(rs.getInt("TOT_40S"));

				cell = header1.createCell(45);
				cell.setCellValue(rs.getInt("TOTALTEUS"));

				cell = header1.createCell(46);
				cell.setCellValue(rs.getInt("TOTAL_MTYS"));

				cell = header1.createCell(47);
				cell.setCellValue(rs.getInt("TOTAL_LADEN"));

				cell = header1.createCell(48);
				cell.setCellValue(rs.getInt("TOTAL_DRY"));

				cell = header1.createCell(49);
				cell.setCellValue(rs.getInt("TOTAL_RFS"));

				cell = header1.createCell(50);
				cell.setCellValue(rs.getInt("TOTAL_OOG"));

				cell = header1.createCell(51);
				cell.setCellValue(rs.getInt("TOTAL_IMCO"));

				cell = header1.createCell(52);
				cell.setCellValue(rs.getDouble("weight"));

				cell = header1.createCell(53);
				cell.setCellValue(rs.getInt("WEEK"));

				cell = header1.createCell(54);
				cell.setCellValue(rs.getString("remarks"));

				cell = header1.createCell(55);
				cell.setCellValue(rs.getString("INCHARGE"));

				cell = header1.createCell(56);
				cell.setCellValue(rs.getString("INVOICE_TO"));

				cell = header1.createCell(57);
				cell.setCellValue(rs.getString("SHIPMENT"));

				cell = header1.createCell(58);
				cell.setCellValue(rs.getString("SPECIAL"));

				cell = header1.createCell(59);
				cell.setCellValue(rs.getString("billing_terms"));

				cell = header1.createCell(60);
				cell.setCellValue(rs.getString("WO_NO"));

				cell = header1.createCell(61);
				cell.setCellValue(rs.getString("VESSEL_OPTR"));

				cell = header1.createCell(62);
				cell.setCellValue(rs.getString("ACTIVITY_NAME"));

				cell = header1.createCell(63);
				cell.setCellValue(rs.getString("MLO_CATEGORY"));
				
				cell = header1.createCell(64);
				cell.setCellValue(rs.getInt("mtys_moves_20"));
				
				cell = header1.createCell(65);
				cell.setCellValue(rs.getInt("mtys_moves_40"));
				
				cell = header1.createCell(66);
				cell.setCellValue(rs.getInt("laden_moves_20"));
				
				cell = header1.createCell(67);
				cell.setCellValue(rs.getInt("laden_moves_40"));
				
				cell = header1.createCell(68);
				cell.setCellValue(rs.getInt("total_moves"));
				
				cell = header1.createCell(69);
				cell.setCellValue(rs.getString("Flag"));
				
				cell = header1.createCell(70);
				cell.setCellValue(rs.getString("mloGroupName"));
				

			}

			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}
			FileOutputStream fileOut = new FileOutputStream(path + "GFSSalesReport" + date + ".xlsx");
			wb.write(fileOut);
			fileOut.close();

			String fileName = "GFSSalesReport" + date + ".xlsx";
			compressFileNew(path + "GFSSalesReport" + date + ".xlsx", path + "GFSSalesReport" + date + ".zip", fileName);

			Email email = new Email();

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - marsashipping");

			String from = "appsupport@marsaocean.com";
			String[] to = {   "appsupport@marsaocean.com" };			 

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setBodyText(st.toString());
			email.setSubject("GFSSalesRpt" + date);
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
			email.setBccEmailAddress(bccMail);
			sendMail(email, path + "GFSSalesReport" + date + ".zip");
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
			psl.setString(2, "SalesReport scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

			System.out.println("SalesReport####COMPLETED####");
		} catch (Exception e) {
			System.out.println("SalesReport####ERROR####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

		} finally {
			conn.close();
		}

	}

	public static void compressFileNew(String filename, String outfilename, String fileName) {

		try {

			FileInputStream in = new FileInputStream(filename);
			// out put file
			ZipOutputStream out = new ZipOutputStream(new FileOutputStream(outfilename));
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

	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {

		XSSFRow row1 = sheet1.createRow(0);
		XSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCell cell = row1.createCell(0);
		cell.setCellStyle(style);
		cell.setCellValue("bl_no");

		cell = row1.createCell(1);
		cell.setCellStyle(style);
		cell.setCellValue("Service_Hub");

		cell = row1.createCell(2);
		cell.setCellStyle(style);
		cell.setCellValue("VESSEL");

		cell = row1.createCell(3);
		cell.setCellStyle(style);
		cell.setCellValue("Voyage");

		cell = row1.createCell(4);
		cell.setCellStyle(style);
		cell.setCellValue("SECTOR");

		cell = row1.createCell(5);
		cell.setCellStyle(style);
		cell.setCellValue("SailingDate");

		cell = row1.createCell(6);
		cell.setCellStyle(style);
		cell.setCellValue("ApprovedDate");

		cell = row1.createCell(7);
		cell.setCellStyle(style);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell(8);
		cell.setCellStyle(style);
		cell.setCellValue("STACK");

		cell = row1.createCell(9);
		cell.setCellStyle(style);
		cell.setCellValue("pol");

		cell = row1.createCell(10);
		cell.setCellStyle(style);
		cell.setCellValue("POL_ISO_CODE");

		cell = row1.createCell(11);
		cell.setCellStyle(style);
		cell.setCellValue("pod");

		cell = row1.createCell(12);
		cell.setCellStyle(style);
		cell.setCellValue("POD_ISO_CODE");

		cell = row1.createCell(13);
		cell.setCellStyle(style);
		cell.setCellValue("fpod");
		
		cell = row1.createCell(14);
		cell.setCellStyle(style);
		cell.setCellValue("FPOD_ISO_CODE");
		
		cell = row1.createCell(15);
		cell.setCellStyle(style);
		cell.setCellValue("T/S");

		cell = row1.createCell(16);
		cell.setCellStyle(style);
		cell.setCellValue("month");

		cell = row1.createCell(17);
		cell.setCellStyle(style);
		cell.setCellValue("SLOT");

		cell = row1.createCell(18);
		cell.setCellStyle(style);
		cell.setCellValue("SUBSLOT");

		cell = row1.createCell(19);
		cell.setCellStyle(style);
		cell.setCellValue("m20");

		cell = row1.createCell(20);
		cell.setCellStyle(style);
		cell.setCellValue("m40");

		cell = row1.createCell(21);
		cell.setCellStyle(style);
		cell.setCellValue("m45");

		cell = row1.createCell(22);
		cell.setCellStyle(style);
		cell.setCellValue("d20");

		cell = row1.createCell(23);
		cell.setCellStyle(style);
		cell.setCellValue("d40");

		cell = row1.createCell(24);
		cell.setCellStyle(style);
		cell.setCellValue("d45");

		cell = row1.createCell(25);
		cell.setCellStyle(style);
		cell.setCellValue("r20");

		cell = row1.createCell(26);
		cell.setCellStyle(style);
		cell.setCellValue("r40");

		cell = row1.createCell(27);
		cell.setCellStyle(style);
		cell.setCellValue("oog20");

		cell = row1.createCell(28);
		cell.setCellStyle(style);
		cell.setCellValue("oog40");

		cell = row1.createCell(29);
		cell.setCellStyle(style);
		cell.setCellValue("RI20");

		cell = row1.createCell(30);
		cell.setCellStyle(style);
		cell.setCellValue("RI40");

		cell = row1.createCell(31);
		cell.setCellStyle(style);
		cell.setCellValue("mh40");

		cell = row1.createCell(32);
		cell.setCellStyle(style);
		cell.setCellValue("dh40");

		cell = row1.createCell(33);
		cell.setCellStyle(style);
		cell.setCellValue("rh40");

		cell = row1.createCell(34);
		cell.setCellStyle(style);
		cell.setCellValue("di20");

		cell = row1.createCell(35);
		cell.setCellStyle(style);
		cell.setCellValue("di40");

		cell = row1.createCell(36);
		cell.setCellStyle(style);
		cell.setCellValue("mi20");

		cell = row1.createCell(37);
		cell.setCellStyle(style);
		cell.setCellValue("mi40");

		cell = row1.createCell(38);
		cell.setCellStyle(style);
		cell.setCellValue("FLEXI_20");

		cell = row1.createCell(39);
		cell.setCellStyle(style);
		cell.setCellValue("FLEXI_40");

		cell = row1.createCell(40);
		cell.setCellStyle(style);
		cell.setCellValue("IMCO51_20");

		cell = row1.createCell(41);
		cell.setCellStyle(style);
		cell.setCellValue("IMCO51_40");

		cell = row1.createCell(42);
		cell.setCellStyle(style);
		cell.setCellValue("slotLoss");

		cell = row1.createCell(43);
		cell.setCellStyle(style);
		cell.setCellValue("TOT_20S");

		cell = row1.createCell(44);
		cell.setCellStyle(style);
		cell.setCellValue("TOT_40S");

		cell = row1.createCell(45);
		cell.setCellStyle(style);
		cell.setCellValue("TOTALTEUS");

		cell = row1.createCell(46);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_MTYS");

		cell = row1.createCell(47);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_LADEN");

		cell = row1.createCell(48);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_DRY");

		cell = row1.createCell(49);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_RFS");

		cell = row1.createCell(50);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_OOG");

		cell = row1.createCell(51);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_IMCO");

		cell = row1.createCell(52);
		cell.setCellStyle(style);
		cell.setCellValue("weight");

		cell = row1.createCell(53);
		cell.setCellStyle(style);
		cell.setCellValue("WEEK");

		cell = row1.createCell(54);
		cell.setCellStyle(style);
		cell.setCellValue("remarks");

		cell = row1.createCell(55);
		cell.setCellStyle(style);
		cell.setCellValue("INCHARGE");

		cell = row1.createCell(56);
		cell.setCellStyle(style);
		cell.setCellValue("INVOICE_TO");

		cell = row1.createCell(57);
		cell.setCellStyle(style);
		cell.setCellValue("SHIPMENT");

		cell = row1.createCell(58);
		cell.setCellStyle(style);
		cell.setCellValue("SPECIAL");

		cell = row1.createCell(59);
		cell.setCellStyle(style);
		cell.setCellValue("billing_terms");

		cell = row1.createCell(60);
		cell.setCellStyle(style);
		cell.setCellValue("WO_NO");

		cell = row1.createCell(61);
		cell.setCellStyle(style);
		cell.setCellValue("VESSEL_OPTR");

		cell = row1.createCell(62);
		cell.setCellStyle(style);
		cell.setCellValue("ACTIVITY_NAME");

		cell = row1.createCell(63);
		cell.setCellStyle(style);
		cell.setCellValue("MLO_CATEGORY");
		
		cell = row1.createCell(64);
		cell.setCellStyle(style);
		cell.setCellValue("MTYS_MOVES_20");
		
		cell = row1.createCell(65);
		cell.setCellStyle(style);
		cell.setCellValue("MTYS_MOVES_40");
		
		cell = row1.createCell(66);
		cell.setCellStyle(style);
		cell.setCellValue("LADEN_MOVES_20");
		
		cell = row1.createCell(67);
		cell.setCellStyle(style);
		cell.setCellValue("LADEN_MOVES_40");
		
		cell = row1.createCell(68);
		cell.setCellStyle(style);
		cell.setCellValue("TOTAL_MOVES");
		
		cell = row1.createCell(69);
		cell.setCellStyle(style);
		cell.setCellValue("FLAG");
		
		cell = row1.createCell(70);
		cell.setCellStyle(style);
		cell.setCellValue("MLOGROUPNAME");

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

}
