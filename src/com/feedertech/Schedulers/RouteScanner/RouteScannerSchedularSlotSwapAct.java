package com.feedertech.Schedulers.RouteScanner;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.Schedulers.SchedularSummary;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("RouteScannerSchedularSlotSwapAct")
@Async
public class RouteScannerSchedularSlotSwapAct extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.RouteScanner.RouteScannerSchedularSlotSwapAct}")
	public void setScheduleId(String val) {
		RouteScannerSchedularSlotSwapAct.scheduleId = val;
	}

	public static final String DEFAULT_ENCODING = "UTF-8";
	static BASE64Encoder enc = new BASE64Encoder();
	static BASE64Decoder dec = new BASE64Decoder();

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;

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
			psl.setString(2, "RouteScanner Slot Swap Schedular start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			System.out.println("#################### ROUTE SCANNER SLOT SWAP ACTIVITY START ####################");
			// Class.forName("org.postgresql.Driver");
			// conn =
			// DriverManager.getConnection("jdbc:postgresql://10.4.27.6:1521/feedertech_db",
			// "postgres","Paragon@01");
			ResultSet rs = null;

			PreparedStatement pst = null;
			// boolean flag = false;
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement(" select to_char(CURRENT_TIMESTAMP,'YYYYMMDDHH24MI') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String vessel = null;
			String service = null;
			
			PreparedStatement ves_ser = conn.prepareStatement(" select distinct vessel,service from ( select distinct vessel_id as vessel,sector_id as service  from voyage  where third_party='T' and created_date >= now() - interval '24 hours' union select distinct vessel_id,sector_id from bk.voyage_port vp inner join voyage v on v.voyage_id=vp.voyage_id where third_party='T' and tt>= now() - interval '24 hours' ) x order by vessel  ");
			ResultSet ves_serRes = ves_ser.executeQuery();
			while (ves_serRes.next()) {
				vessel = ves_serRes.getString(1);
				service = ves_serRes.getString(2);

			if (vessel != null && !vessel.isEmpty() && service != null && !service.isEmpty()) {
			String voyageNumbers = null;
			PreparedStatement psVoy = conn.prepareStatement(" with curVoyages as ( select voyageId from ( select VS.voyage_id voyageId,min(ETA) eta  from voyage VS  INNER JOIN voyage_port VSDTL ON VS.voyage_id=VSDTL.voyage_id  where third_party='T' and activity_code in ('A0004','A0008') and vessel_id=? and sector_id=? AND vsdtl.ETA::DATE < NOW()::DATE AND vs.voyage_id <> ('TOKO-0082A') AND vs.voyage_id not in (select DISTINCT VS.voyage_id from voyage VS INNER JOIN voyage_port VSDTL ON VS.voyage_id=VSDTL.voyage_id where vessel_id in (select vessel_id from voyage where vessel_id =? and sector_id =?) AND ETA::DATE >= NOW()::DATE) group by VS.voyage_id ) t1 order by ETA desc, regexp_replace(substring(voyageId,position('-' in voyageId)+1), '[\\\\\\\\\\\\\\\\d]', '', 'g') desc limit 8 ), preVoyages as ( select DISTINCT VS.voyage_id voyageId from voyage VS INNER JOIN voyage_port VSDTL ON VS.voyage_id=VSDTL.voyage_id where third_party='T' and activity_code in ('A0004','A0008') and vessel_id=? and sector_id=? AND ETA::DATE >= NOW()::DATE and vs.voyage_id not in('TOKO-0082A') ) select string_agg(''''||voyageId||'''',',') from ( select voyageId from curVoyages union select voyageId from preVoyages ) t1  ");
			psVoy.setString(1, vessel);
			psVoy.setString(2, service);
			psVoy.setString(3, vessel);
			psVoy.setString(4, service);
			psVoy.setString(5, vessel);
			psVoy.setString(6, service);
			ResultSet rsVoy = psVoy.executeQuery();
			while (rsVoy.next()) {
				voyageNumbers = rsVoy.getString(1);
			}
			rsVoy.close();
			psVoy.close();
			if (voyageNumbers != null && !voyageNumbers.isEmpty()) {
			String loadqueryNew = " select * from ( select v.vessel_id as vessel, (select imo_no  from vessel_master where  vessel_code= v.vessel_id ) as vesselIMO,sector_id  as sector, v.voyage_id,vp.from_port_id as startPort, vp.rotation_no rotationNo, vp.to_port_id as endPort, to_char(vp.eta,'dd/mm/yyyy hh24:mi') eta, coalesce(to_char(eta  +interval '1h' * berth_hour + interval '1m' * berth_min,'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi')) etb,coalesce(to_char((eta  +interval '1h' * berth_hour   +interval '1h' * stay_hrs + interval '1m' * berth_min  + interval '1m' * stay_min), 'dd/mm/yyyy hh24:mi'),to_char (eta ,'dd/mm/yyyy hh24:mi'))  as ets,vp.port_sequence::text as portSequence, '' remark,v.vessel_optr as operator, case when (((select count(*) from loading_summary  where port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id))>0 and ((select count(*) from loading_summary  where port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id)= (select count(*) from loading_summary  where approved_by  is not null and approved_dt is not null and port_sequence=vp.PORT_SEQUENCE::text and pol=vp.from_port_id and voyage_id =v.voyage_id))) then 'Y' else 'N' end as loaded ,case when (select count(*) from loading_summary  where approved_by  is not null and approved_dt is not null and pod_seq=vp.PORT_SEQUENCE::text and pod=vp.from_port_id and voyage_id =v.voyage_id)>0 then 'Y' else 'N' end as discharge, (select port_name  from port_master  where  port_code=vp.from_port_id limit 1) as portName  from voyage v   inner join voyage_port vp on v.voyage_id = vp.voyage_id  left join vendor_master vm on vm.vendor_code=(select owners from vessel_master where vessel_code=v.vessel_id)  where v.voyage_id in (select distinct voyage_id from voyage_port where  eta>=(select date_trunc('month', current_date)) and voyage_id in ("+voyageNumbers+") )  and to_port_id is not null and is_next_voyage='N') x order by voyage_id,portSequence::int  "; 

			pst = conn.prepareStatement(loadqueryNew);
			rs = pst.executeQuery();

			int vo = 0;
			vo = createExceltomail(rs, date, vo, service);
			String path = ConfigurationProps.exportFilesPath + "/RouteScanner/";
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}


			Email email = new Email();

			String from = "appsupport@marsaocean.com";
			String[] to = { "marsashipping@schedules.routescanner.com"};
			String[] ccMail = { "support@paragondynamics.in", "sgopes@gmail.com" };
 
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			Calendar cal = Calendar.getInstance();

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - marsashipping");

			email.setBodyText(st.toString());
			email.setSubject("RouteScanner Schedule - "+vessel+" - "+ service);
			email.setCcEmailAddress(ccMail);
			if (vo > 1) {
				sendMail(email, path + "/GFS_"+ service + "_" + date + ".xls");
			}
			}
			PreparedStatement psIns = conn.prepareStatement("INSERT INTO route_scanner(vessel_no, service_code, voyage, created_by, created_dt) VALUES (?, ?, ?, ?, now());");
			psIns.setString(1, vessel);
			psIns.setString(2, service);
			psIns.setString(3, voyageNumbers);
			psIns.setString(4, "M001");
			psIns.execute();
			}
			
			}
			
			ves_serRes.close();
			ves_ser.close();
		
			String finalstring = "marsashipping@schedules.routescanner.com";

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, "RouteScanner Schedule - ");
			pstInsert.setString(2, "appsupport@marsaocean.com");
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			pstInsert.executeUpdate();
			pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "RouteScanner Slot Swap Schedular end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			System.out.println("#################### ROUTE SCANNER SLOT SWAP ACTIVITY END ####################");
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
	}

	public int createExceltomail(ResultSet rs, String date, int vo, String service) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet(service);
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

		int p1 = 1;

		// CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy HH24:MM");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
		// Map prvAmount = getProvFrtInvAmtLoadingNoWise();

		while (rs.next()) {
			vo++;
			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("operator"));

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue("");

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getString("sector"));

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs.getString("vessel"));

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs.getString("vesselIMO"));

			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(rs.getString("voyage_id"));

			cell = hssfRow.createCell((short) 6);
			cell.setCellValue("");

			cell = hssfRow.createCell((short) 7);
			cell.setCellValue(rs.getString("startPort"));

			cell = hssfRow.createCell((short) 8);
			cell.setCellValue(rs.getString("portName"));

			cell = hssfRow.createCell((short) 9);
			cell.setCellValue(rs.getString("etb"));
			cell.setCellStyle(dateCellStyle);

			cell = hssfRow.createCell((short) 10);
			cell.setCellValue(rs.getString("ets"));
			cell.setCellStyle(dateCellStyle);

			cell = hssfRow.createCell((short) 11);
			//cell.setCellValue(rs.getString("loaded"));
			cell.setCellValue("Y");

			cell = hssfRow.createCell((short) 12);
			//cell.setCellValue(rs.getString("discharge"));
			cell.setCellValue("Y");

			cell = hssfRow.createCell((short) 13);
			cell.setCellValue("");

			cell = hssfRow.createCell((short) 14);
			cell.setCellValue("");

			cell = hssfRow.createCell((short) 15);
			cell.setCellValue(rs.getString("remark"));

			p1++;

		}

		Properties pr = System.getProperties();
		String path = ConfigurationProps.exportFilesPath + "/RouteScanner/";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		// System.out.println(path);
		FileOutputStream fileOut = new FileOutputStream(path +"/GFS_"+ service + "_" + date + ".xls");
		// BufferedOutputStream buffout = new BufferedOutputStream(new
		// FileOutputStream(path + "Raterpt.xls"));
		wb.write(fileOut);
		fileOut.close();
		return p1;
	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

		HSSFRow row1 = sheet1.createRow((short) 0);
		// Or do it on one line.
		HSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		HSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Vessel Operator");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("Modality");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("Service Code");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("Vessel");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("Vessel IMO-MMSI");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("Voyage number");
		
		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("Locode");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("Terminal Code");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("Terminal Name");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("ETB (Local Time)");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("ETD (Local Time)");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("Load");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style);
		cell.setCellValue("Discharge");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style);
		cell.setCellValue("Cutoff (Local Time)");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style);
		cell.setCellValue("Pickup (Local Time)");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style);
		cell.setCellValue("Remarks");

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

	private static void setHeadingborder(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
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
	}// base64encode

	public static String base64decode(String text) {
		try {
			return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
		} catch (IOException e) {
			return null;
		}
	}// base64decode

	/* END */

}
