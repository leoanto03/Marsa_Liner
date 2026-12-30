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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.salesmktg.bksummary.BookingSummary;
import com.feedertech.salesmktg.bksummary.BookingSummaryResultBean;

@Component("BookingDetailsAgainstEachVoyage24hrs")
public class BookingDetailsAgainstEachVoyage24hrs {

	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy");

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	JdbcTemplate jdbcTemplate;

	private static String scheduleId;

	@Value("${scheduler.BookingDetailsAgainstEachVoyage24hrs}")
	public void setScheduleId(String val) {
		BookingDetailsAgainstEachVoyage24hrs.scheduleId = val;
	}

	public void runScheduleMethod() throws Exception {

		Connection pgConn = null;
		PreparedStatement pgPreStatement = null;
		String schedularSeqId = null;
		BookingSummaryResultBean rBean = new BookingSummaryResultBean();

		try {

			System.out.println("Method BookingDetailsAgainstEachVoyage24hrs Calling .................." + dateTimeFormat.format(new Date()));
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
			Properties props = new Properties();
			props.setProperty("user", "postgres");
			props.setProperty("password", "Paragon@01");
			pgConn = DriverManager.getConnection(url, props);

			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = pgConn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

				PreparedStatement pslSeq = pgConn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Booking Details Against Each Voyage Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			Email email = new Email();
			List<BookingSummary> lBookingSummary = new ArrayList<>();

			String listQuery = "with voy as (					    "
					+ " select distinct bh.voyage_no,bd.pol,bd.polseq  from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID join voyage v on v.voyage_id = bh.voyage_no where  v.sector_id in ('ECS 2') and to_char(get_sailing_date(bh.voyage_no, bd.pol, bd.polseq::text),'dd/mm/yyyy') = to_char((current_date + interval '1 days'),'dd/mm/yyyy')  "
					+ ") "
					+ " SELECT  bd.MLO,bd.pol,bd.POLSEQ,bd.pod,case when bd.pod = bd.fpod then bd.fpod else bd.fpod end as fpod,bd.special as special,bd.billing_terms as billingTerms , "
					+ "					(select port_iso_code from port_master where port_code=bd.pol) polIsoCode,  "
					+ "					(select port_iso_code from port_master where port_code=bd.pod) podIsoCode,  "
					+ "					case when bd.pod = bd.fpod then (select port_iso_code from port_master where port_code=bd.fpod) else (select port_iso_code from port_master where port_code=bd.fpod) end as  fpodIsoCode,  "
					+ "					 	COALESCE(pdl.TERMINAL_CODE,'') as terminalCode, bd.SLOT,bd.subslot as subSlot, bd.M20, bd.M40, ml.MLO_SHORT_NAME as slotShortName ,mlo.MLO_SHORT_NAME as subslotShortName,   "
					+ "					 	mm.MLO_SHORT_NAME as mloShortName,bd.M45,0,  bd.D20, bd.D40,bd.D45, bd.R20,bd.R40,bd.OOG20,bd.OOG40,bd.RI20,bd.RI40,bd.DH40,bd.MH40,   "
					+ "					 	bd.RH40,bd.DI20,bd.DI40,bd.DI45,bd.MI20,bd.MI40,bd.ODO20,bd.ODO40,bd.OOGI20,bd.OOGI40,coalesce(bd.FLEXI_20,0) FLEXI_20,coalesce(bd.FLEXI_40,0) FLEXI_40,   "
					+ "					     bd.TOTAL_TUES as TOTAL_TUES,bd.WEIGHT,bd.OOG_SLOT_LOSS as oogsl,COALESCE(bd.REMARKS,'') remarks,COALESCE(bd.EX_VOYAGE,'') as exvoyage, bd.WO_NO as wo,   "
					+ "					 	coalesce(bd.IM51_20,0) IM51_20,coalesce(bd.IM51_40,0) IM51_40, bd.STACK , bd.IMCHARGE,GET_PAYER_SHORTNAME(bd.INVOICE_TO) as invoiceTo,bd.SHIPMENT,   "
					+ "					 	bd.STATUS,bh.vessel_id,ve.vessel_name,bh.VOYAGE_NO,COALESCE((bd.M20+bd.D20+bd.R20+bd.OOG20+bd.RI20+bd.FLEXI_20+bd.IM51_20),0) as total20 ,   "
					+ "					 	COALESCE((bd.M40+bd.M45+bd.D40+bd.D45+bd.R40+bd.RI40+bd.OOG40+bd.FLEXI_40+bd.IM51_40),0)as total40 ,(bd.M20+ bd.M40 + bd.M45) as totalEmpty,   "
					+ "					 	COALESCE((bd.R20+bd.R40+bd.RI20+ bd.RI40),0) as totalRefer ,COALESCE((bd.OOG20+ bd.OOG40),0) as totaloogSlot ,COALESCE(bd.M20+ bd.M40 +bd.M45,0) as totalEmptyMoves,   "
					+ "					 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40),0) as totalLatentMoves,   "
					+ "					 	COALESCE((bd.D20+bd.R20+bd.R40+bd.OOG20+bd.D40+bd.D45+bd.OOG40+bd.RI20+ bd.RI40+bd.FLEXI_20+bd.FLEXI_40+bd.IM51_20+bd.IM51_40) +   "
					+ "					 (bd.M20+ bd.M40 +bd.M45),0) as totalMoves,COALESCE((bd.DI20+bd.ri20+bd.mi20+bd.oogi20+im51_20+bd.di40+bd.di45+bd.ri40+bd.im51_40+mi40+bd.oogi40),0) as totalImco,bd.doc_File as docFile,book_dtl_id as bookDtlId	from  BOOKING_REQUEST_DETAIL bd INNER JOIN BOOKING_REQUEST_HEADER bh on bh.BOOK_REQ_ID = bd.BOOK_REQ_ID inner join MLO_MASTER ml  "
					+ "					     on bd.Slot = ml.MLO_CODE     inner join MLO_MASTER mlo       on bd.subSLOT = mlo.MLO_CODE   "
					+ "					   inner join MLO_MASTER mm on bd.MLO = mm.MLO_CODE inner join vessel_master ve on ve.VESSEL_CODE = bh.VESSEL_ID   "
					+ "					   left join PORT_MASTER pm on bd.pol = pm.PORT_CODE left join PORT_TERMINAL pdl on bd.pol = pdl.PORT_CODE  "
					+ "					   where (voyage_no,POLSEQ||'-'||POL) IN  (select voyage_no,polseq||'-'||pol from voy) order by voyage_no,polseq,pol ";

			lBookingSummary = jdbcTemplate.query(listQuery, new BeanPropertyRowMapper<>(BookingSummary.class));

			rBean.setlBookingSummary(lBookingSummary);

			excellexport(rBean, ConfigurationProps.exportFilesPath, "Booking_Details_(CBF)_24");
			String pathName = ConfigurationProps.exportFilesPath + "/Booking_Details_(CBF)_24.xlsx";

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
	
			String[] to = { "support@paragondynamics.in","appsupport@marsaocean.com" };
			String[] cc = { "support@paragondynamics.in" };
			email.setToEmailAddress(to);
			email.setCcEmailAddress(cc);
			email.setSubject("Booking Details (CBF) @" + " " + dateTimeFormat.format(new Date()));
			MailUtility.sendMail(email, pathName);

			psl = pgConn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Booking Details Against Each Voyage end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = pgConn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
		} finally {
			try {
				if (pgConn != null && !pgConn.isClosed()) {
					if (pgPreStatement != null) {
						pgPreStatement.close();
					}
					pgConn.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}

	private void excellexport(BookingSummaryResultBean rBean, String exportFilesPath, String fileName) {
		// TODO Auto-generated method stub

		String voyage = "";
		String vessel = "";
		String pol = "";
		List<BookingSummary> lBookSum = rBean.getlBookingSummary();
		int rCount = 5;
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font11 = workbook.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setColor(HSSFColor.BLACK.index);
			font11.setFontHeightInPoints((short) 10);

			my_style2.setFont(font11);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);


			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			// Create a blank sheet
			XSSFSheet excelsheet = null;

			for (int i = 0; i < lBookSum.size(); i++) {

				int count = 0;

				if (!voyage.equalsIgnoreCase(lBookSum.get(i).getVoyageNo())) {
					voyage = "";
				}

				if (voyage.isEmpty()) {

					excelsheet = workbook.createSheet(lBookSum.get(i).getVoyageNo());

					Row row = excelsheet.createRow(0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(mainHeaderStyle);
					cell.setCellValue("Booking Summary");
					excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 50));

					row = excelsheet.createRow(2);
					cell = row.createCell((short) 0);
					cell.setCellStyle(mainHeaderStyle);
					cell.setCellValue("Vessel");

					cell = row.createCell((short) 1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getVesselId());

					cell = row.createCell((short) 2);
					cell.setCellStyle(mainHeaderStyle);
					cell.setCellValue("Voyage");

					cell = row.createCell((short) 3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getVoyageNo());

					setsubheader(excelsheet, subHeaderStyle);

					voyage = lBookSum.get(i).getVoyageNo();
				}
				
				if(pol.isEmpty() || pol.equalsIgnoreCase(lBookSum.get(i).getPol())) {

				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getPol());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getPod());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getFpod());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getPolIsoCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getPodIsoCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getFpodIsoCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getMloShortName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getStack());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getSlotshortName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lBookSum.get(i).getSubslotShortName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (lBookSum.get(i).getBookDtlId() != null && lBookSum.get(i).getBookDtlId() != "" && !lBookSum.get(i).getBookDtlId().isEmpty()) {
					cell.setCellValue(lBookSum.get(i).getBookDtlId());
				} else {
					cell.setCellValue("-");
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getM20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getM40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getM45());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getD20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getD40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getD45());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getR20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getR40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOog20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOog40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getRi20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getRi40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotal20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotal40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotal_tues());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getMh40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getDh40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getRh40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getDi20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getDi40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getDi45());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getMi20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getMi40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOdo20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOdo40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOdo20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOogi40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getFlexi_20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getFlexi_40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getWeight());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getOogsl());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getRemarks());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getExvoyage());

				cell = row.createCell(count++);

				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getWo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getIm51_20());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getIm51_40());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getImCharge());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getInvoiceTo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getShipment());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getSpecial());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getBillingTerms());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotalEmpty());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotalRefer());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lBookSum.get(i).getTotaloogSlot());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotalEmptyMoves());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotalLatentMoves());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotalMoves());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lBookSum.get(i).getTotalImco());
				
				} else {
					
					//same voyage but different pol
					
					rCount = rCount + 1;
					
					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getPol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getPolIsoCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getPodIsoCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getFpodIsoCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getMloShortName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getStack());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getSlotshortName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookSum.get(i).getSubslotShortName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					if (lBookSum.get(i).getBookDtlId() != null && lBookSum.get(i).getBookDtlId() != "" && !lBookSum.get(i).getBookDtlId().isEmpty()) {
						cell.setCellValue(lBookSum.get(i).getBookDtlId());
					} else {
						cell.setCellValue("-");
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getM20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getM40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getM45());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getD20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getD40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getD45());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getR20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getR40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOog20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOog40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getRi20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getRi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotal20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotal40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotal_tues());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getMh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getDh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getRh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getDi20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getDi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getDi45());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getMi20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getMi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOdo20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOdo40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOdo20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOogi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getFlexi_20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getFlexi_40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getOogsl());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getRemarks());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getExvoyage());

					cell = row.createCell(count++);

					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getWo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getIm51_20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getIm51_40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getImCharge());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getInvoiceTo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getSpecial());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotalEmpty());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotalRefer());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(lBookSum.get(i).getTotaloogSlot());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotalEmptyMoves());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotalLatentMoves());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotalMoves());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(lBookSum.get(i).getTotalImco());
					
					
				}

				rCount = rCount + 1;

			}
			
			writeExcel(workbook, exportFilesPath, fileName);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		
		String fileName = filePath + "/" + filePathName + ".xlsx";
		
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			workbook.write(fileOut);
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

	private void setsubheader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		int count = 0;
		try {

			Row row = excelsheet.createRow(4);
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STACK");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Book Detail ID");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Teus");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FL20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FL40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WO NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("51_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("51_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCharge");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICETO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHIPMENT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SPECIAL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLING TERMS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL REFER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL OOGSLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL IMCO");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
