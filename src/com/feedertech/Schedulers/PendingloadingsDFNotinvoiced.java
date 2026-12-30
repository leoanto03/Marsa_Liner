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
import java.util.Date;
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
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.pendingBL.PendingBLBean;
import com.feedertech.finance.transaction.pendingBL.PendingBLQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;

@Component("PendingloadingsDFNotinvoiced")
public class PendingloadingsDFNotinvoiced extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	SchedularSummary schedularSummary;

	private static String scheduleId;

	@Value("${scheduler.Pendingloadings.DFNotinvoiced}")
	public void setScheduleId(String val) {
		PendingloadingsDFNotinvoiced.scheduleId = val;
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
			psl.setString(2, "PendingloadingsNotinvoiced DF scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			// Class.forName("org.postgresql.Driver");
			// conn =
			// DriverManager.getConnection("jdbc:postgresql://10.4.27.6:1521/feedertech_db",
			// "postgres","Paragon@01");
			ResultSet rs = null;

			PreparedStatement pst = null;
			// boolean flag = false;
			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			String loadquery = " select TBL_PBL.vessel,TBL_PBL.VOYAGE_ID,TBL_PBL.sector_id sector,TBL_PBL.LOADING_ID,TBL_PBL.BL_NO, TBL_PBL.pol,TBL_PBL.POT,TBL_PBL.POT2,TBL_PBL.POT3,TBL_PBL.POT4,TBL_PBL.pod,TBL_PBL.FPOD,TBL_PBL.POL_SEQ,TBL_PBL.customer,TBL_PBL.PAYER,TBL_PBL.slot,TBL_PBL.sub_slot,  "
					+ "   to_char(TBL_PBL.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(TBL_PBL.approved_dt,'dd/mm/yyyy') approved_dt,    "
					+ "   TBL_PBL.M20,TBL_PBL.M40,TBL_PBL.M45,TBL_PBL.D20,TBL_PBL.D40	,TBL_PBL.D45,TBL_PBL.R20,TBL_PBL.R40,TBL_PBL.OOG20,TBL_PBL.OOG40,TBL_PBL.RI20,TBL_PBL.RI40,TBL_PBL.MH40,TBL_PBL.DH40,TBL_PBL.RH40,TBL_PBL.DI20,TBL_PBL.DI40,TBL_PBL.MI20,TBL_PBL.MI40,TBL_PBL.FLEXI_20,TBL_PBL.FLEXI_40	,TBL_PBL.IMco_20,TBL_PBL.IMco_40 ,   "
					+ "  TBL_PBL.OOG_SLOT_LOSS,TBL_PBL.no_of_teus TEUS,TBL_PBL.REMARKS,TBL_PBL.STACK_TYPE,TBL_PBL.SPECIAL,TBL_PBL.fls_shipment_terms SHIPMENT,quotation_shipment_terms,TBL_PBL.FLAG,TBL_PBL.TWNTYS,FORTYS,TBL_PBL.QUOTATION_NO,TBL_PBL.MISSING_SC,TBL_PBL.SLOT_STATUS,   "
					+ " V_D20,V_D40,V_DI20,V_DI40,V_R20,V_R40,V_OOG20,V_OOG40,V_M20,V_M40,LOCATION,TBL_PBL.approved_by,PERSON_IN_CHARGE,no_of_days_delayed, case when NULLIF(invoice_to,'') ='' then '' else get_payer_shortname(invoice_to) end invoiceto,get_slot_code(TBL_PBL.slot) as slot_code,loading_summary.wo_no,loading_summary.billing_terms from "
					+ " vw_pbl_df() TBL_PBL inner join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id  "
					+ "  where TBL_PBL.approved_dt ::date <= now()::date-1 and (loading_summary.mlo,loading_summary.pol,loading_summary.pod) not in (select mlo_id,pol,pod from quotation,quotation_port_pair where quotation.quotation_no=quotation_port_pair.quotation_no  and is_private='Y') order by TBL_PBL.no_of_days_delayed desc";

			// TBL_PBL.bl_no = 'BL0392364' and

			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();

			int vo = 0;
			vo = createExceltomail(rs, date, vo);
			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}


			Email email = new Email();

			String from = "appsupport@marsaocean.com";
 			String[] to = { "appsupport@marsaocean.com"};

			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			Calendar cal = Calendar.getInstance();

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - marsashipping");

			email.setBodyText(st.toString());
			email.setSubject("Pending to be Invoiced DF (MARSALINER)");
			String[] bccMail = { "support@paragondynamics.in", "marsafeeders@gmail.com", "sgopes@gmail.com" };
			email.setBccEmailAddress(bccMail);
			if (vo > 2) {
				sendMail(email, path + "/Pending BL-DF-" + date + ".xls");
			}

			String finalstring = "";
			for (int i = 0; i < to.length; i++) {
				finalstring += to[i] + ",";
			}
			finalstring = finalstring.substring(0, finalstring.length() - 1);

			String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) " + " values (?,?,?,?,now()) ";

			PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
			pstInsert.setString(1, email.getSubject());
			pstInsert.setString(2, email.getFromEmailAddress());
			pstInsert.setString(3, finalstring);
			pstInsert.setString(4, "N");
			pstInsert.executeUpdate();
			pstInsert.close();

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "PendingloadingsDFNotinvoiced scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			conn.close();
		}
	}

	public int createExceltomail(ResultSet rs, String date, int vo) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("Pending BL DF");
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
		cell.setCellValue("Pending BL DF");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 71));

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

		// CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
		// Map prvAmount = getProvFrtInvAmtLoadingNoWise();

		while (rs.next()) {
			vo++;
			hssfRow = sheet1.createRow((short) p1);

			String flsStack = CommonExcelUtils.checkEmptyString(String.valueOf(rs.getString("STACK_TYPE")));
			String personIncharge = "BILLING";
			String userRemarks = "";
			// CommonExcelUtils.checkEmptyString(String.valueOf(rs.getString("PERSON_IN_CHARGE")));
			String slotStatus = rs.getString("SLOT_STATUS");
			String pendingReason = "";

			String userUpdate = "NIL";
			String systemUpdate = "BILLING";

			boolean multiStack = false;
			if (CommonExcelUtils.checkEmptyStringSToHypen(flsStack).contains(",") && slotStatus.equalsIgnoreCase("Y")) {
				multiStack = true;
			}

			if (rs.getString("QUOTATION_NO") != null && !rs.getString("QUOTATION_NO").isEmpty()) {

			} else {
				String woNumber = "";

				if (rs.getString("POL").toString().contains("JEA")
						&& (rs.getString("customer").equalsIgnoreCase("HMM") || rs.getString("customer").equalsIgnoreCase("HAP"))) {  //|| rs.getString("customer").equalsIgnoreCase("ONE")
					woNumber = jdbcTemplate.queryForObject(PendingBLQueryUtil.check_WO_NO_exist, new Object[] { rs.getString("BL_NO") }, String.class);

					if ((rs.getString("BILLING_TERMS") != null && !rs.getString("BILLING_TERMS").isEmpty()) && (rs.getString("BILLING_TERMS").equalsIgnoreCase("DF"))) {
						systemUpdate = "BILLING";
						personIncharge = "BILLING";
					} else if ((rs.getString("SPECIAL") != null && !rs.getString("SPECIAL").isEmpty()) && (rs.getString("SPECIAL").equalsIgnoreCase("DF"))) {
						systemUpdate = "BILLING";
						personIncharge = "BILLING";
					} else if (woNumber != null && !woNumber.isEmpty() && !woNumber.equalsIgnoreCase("TBA") && !woNumber.equalsIgnoreCase("0") && !woNumber.equalsIgnoreCase("1")) {
						systemUpdate = "PRICING";

						Integer blcount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForDepartment, new Object[] { rs.getString("BL_NO") }, Integer.class);
						PendingBLBean pendingBLdeptChk = new PendingBLBean();

						if (blcount > 0) {
							pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") }, new BeanPropertyRowMapper<>(
									PendingBLBean.class));
							personIncharge = pendingBLdeptChk.getDepartment();
							String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);
							userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " " + createdBy + " "
									+ "on  " + pendingBLdeptChk.getCreatedOn() + " " + pendingBLdeptChk.getUserRemarks();

							userUpdate = personIncharge;

						} else {
							personIncharge = "PRICING";
							userRemarks = "";
						}

						pendingReason = "NO QUOTATION";
					} else {
						systemUpdate = "PRICING / CSR";

						Integer blcount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForDepartment, new Object[] { rs.getString("BL_NO") }, Integer.class);
						PendingBLBean pendingBLdeptChk = new PendingBLBean();

						if (blcount > 0) {
							pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") }, new BeanPropertyRowMapper<>(
									PendingBLBean.class));
							personIncharge = pendingBLdeptChk.getDepartment();
							String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);
							userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " " + createdBy + " "
									+ "on  " + pendingBLdeptChk.getCreatedOn() + " " + pendingBLdeptChk.getUserRemarks();

							userUpdate = personIncharge;

						} else {
							personIncharge = "PRICING / CSR";
							userRemarks = "";
						}

						pendingReason = "NO QUOTATION / WO NOT UPDATED";

					}
				} else if ((rs.getString("BILLING_TERMS") != null && !rs.getString("BILLING_TERMS").isEmpty()) && (rs.getString("BILLING_TERMS").equalsIgnoreCase("DF"))) {
					systemUpdate = "BILLING";
					personIncharge = "BILLING";
				} else if ((rs.getString("SPECIAL") != null && !rs.getString("SPECIAL").isEmpty()) && (rs.getString("SPECIAL").equalsIgnoreCase("DF"))) {
					systemUpdate = "BILLING";
					personIncharge = "BILLING";
				} else {
					systemUpdate = "PRICING";

					Integer blcount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForDepartment, new Object[] { rs.getString("BL_NO") }, Integer.class);
					PendingBLBean pendingBLdeptChk = new PendingBLBean();

					if (blcount > 0) {
						pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") }, new BeanPropertyRowMapper<>(
								PendingBLBean.class));
						personIncharge = pendingBLdeptChk.getDepartment();
						String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);
						userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " " + createdBy + " "
								+ "on  " + pendingBLdeptChk.getCreatedOn() + " " + pendingBLdeptChk.getUserRemarks();

						userUpdate = personIncharge;

					} else {
						personIncharge = "PRICING";
						userRemarks = "";
					}

					pendingReason = "NO QUOTATION";

				}
			}

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(rs.getString("vessel"));

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(rs.getString("VOYAGE_ID"));

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(rs.getString("sector"));

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(rs.getString("LOADING_ID"));

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(rs.getString("BL_NO"));

			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(rs.getString("POL"));

			/*
			 * cell = hssfRow.createCell((short) 6);
			 * cell.setCellValue(rs.getString("POT"));
			 * 
			 * cell = hssfRow.createCell((short) 7);
			 * cell.setCellValue(rs.getString("POT2"));
			 * 
			 * cell = hssfRow.createCell((short) 8);
			 * cell.setCellValue(rs.getString("POT3"));
			 * 
			 * cell = hssfRow.createCell((short) 9);
			 * cell.setCellValue(rs.getString("POT4"));
			 */

			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(rs.getString("POD"));

			cell = hssfRow.createCell((short) 7);
			cell.setCellValue(rs.getString("FPOD"));

			cell = hssfRow.createCell((short) 8);
			cell.setCellValue(rs.getInt("POL_SEQ"));

			cell = hssfRow.createCell((short) 9);
			cell.setCellValue(rs.getString("customer"));

			cell = hssfRow.createCell((short) 10);
			cell.setCellValue(rs.getString("PAYER"));

			cell = hssfRow.createCell((short) 11);
			cell.setCellValue(rs.getString("SLOT"));

			cell = hssfRow.createCell((short) 12);
			cell.setCellValue(rs.getString("SUB_SLOT"));

			cell = hssfRow.createCell((short) 13);
			cell.setCellValue(rs.getString("WO_NO"));

			System.out.println("Sail Dt=" + rs.getString("SAILING_DT"));
			Date today = dt1.parse(rs.getString("SAILING_DT"));

			cell = hssfRow.createCell((short) 14);
			cell.setCellValue(today);
			cell.setCellStyle(dateCellStyle);

			Date today1 = dt1.parse(rs.getString("APPROVED_DT"));

			cell = hssfRow.createCell((short) 15);
			cell.setCellValue(today1);
			cell.setCellStyle(dateCellStyle);

			cell = hssfRow.createCell((short) 16);
			cell.setCellValue(rs.getString("no_of_days_delayed"));

			cell = hssfRow.createCell((short) 17);
			cell.setCellValue(rs.getString("QUOTATION_NO"));

			cell = hssfRow.createCell((short) 18);
			// cell.setCellValue(rs.getString("MISSING_SC"));
			cell.setCellValue(pendingReason);

			cell = hssfRow.createCell((short) 19);
			// cell.setCellValue(rs.getString("PERSON_IN_CHARGE"));
			cell.setCellValue(personIncharge);

			cell = hssfRow.createCell((short) 20);
			cell.setCellValue(rs.getString("SLOT_STATUS"));

			cell = hssfRow.createCell((short) 21);
			cell.setCellValue(rs.getInt("M20"));

			cell = hssfRow.createCell((short) 22);
			cell.setCellValue(rs.getInt("M40"));

			cell = hssfRow.createCell((short) 23);
			cell.setCellValue(rs.getInt("M45"));

			cell = hssfRow.createCell((short) 24);
			cell.setCellValue(rs.getInt("D20"));

			cell = hssfRow.createCell((short) 25);
			cell.setCellValue(rs.getInt("D40"));

			cell = hssfRow.createCell((short) 26);
			cell.setCellValue(rs.getInt("D45"));

			cell = hssfRow.createCell((short) 27);
			cell.setCellValue(rs.getInt("R20"));

			cell = hssfRow.createCell((short) 28);
			cell.setCellValue(rs.getInt("R40"));

			cell = hssfRow.createCell((short) 29);
			cell.setCellValue(rs.getInt("OOG20"));

			cell = hssfRow.createCell((short) 30);
			cell.setCellValue(rs.getInt("OOG40"));

			cell = hssfRow.createCell((short) 31);
			cell.setCellValue(rs.getInt("RI20"));

			cell = hssfRow.createCell((short) 32);
			cell.setCellValue(rs.getInt("RI40"));

			cell = hssfRow.createCell((short) 33);
			cell.setCellValue(rs.getInt("MH40"));

			cell = hssfRow.createCell((short) 34);
			cell.setCellValue(rs.getInt("DH40"));

			cell = hssfRow.createCell((short) 35);
			cell.setCellValue(rs.getInt("RH40"));

			cell = hssfRow.createCell((short) 36);
			cell.setCellValue(rs.getInt("DI20"));

			cell = hssfRow.createCell((short) 37);
			cell.setCellValue(rs.getInt("DI40"));

			cell = hssfRow.createCell((short) 38);
			cell.setCellValue(rs.getInt("MI20"));

			cell = hssfRow.createCell((short) 39);
			cell.setCellValue(rs.getInt("MI40"));

			cell = hssfRow.createCell((short) 40);
			cell.setCellValue(rs.getInt("FLEXI_20"));

			cell = hssfRow.createCell((short) 41);
			cell.setCellValue(rs.getInt("FLEXI_40"));

			cell = hssfRow.createCell((short) 42);
			cell.setCellValue(rs.getInt("IMCO_20"));

			cell = hssfRow.createCell((short) 43);
			cell.setCellValue(rs.getInt("IMCO_40"));

			cell = hssfRow.createCell((short) 44);
			cell.setCellValue(rs.getInt("OOG_SLOT_LOSS"));

			cell = hssfRow.createCell((short) 45);
			cell.setCellValue(rs.getInt("TEUS"));

			cell = hssfRow.createCell((short) 46);
			cell.setCellValue(rs.getString("REMARKS"));

			cell = hssfRow.createCell((short) 47);
			cell.setCellValue(rs.getString("STACK_TYPE"));

			cell = hssfRow.createCell((short) 48);
			cell.setCellValue(rs.getString("SPECIAL"));

			cell = hssfRow.createCell((short) 49);
			cell.setCellValue(rs.getString("BILLING_TERMS"));

			cell = hssfRow.createCell((short) 50);
			cell.setCellValue(rs.getString("SHIPMENT"));

			cell = hssfRow.createCell((short) 51);
			cell.setCellValue(rs.getString("quotation_shipment_terms"));

			//

			String quotNo = "";
			String bookShip = "";
			String quotShip = "";
			String special = "";
			String shiptermMsg = "SHIPMENT TERMS MISMATCHES!";

			if (rs.getString("QUOTATION_NO") != null)
				quotNo = rs.getString("QUOTATION_NO");

			if (rs.getString("SHIPMENT") != null)
				bookShip = rs.getString("SHIPMENT");

			if (bookShip.equals("CYFO")) {
				bookShip = "CY/FO";
			}

			if (rs.getString("quotation_shipment_terms") != null)
				quotShip = rs.getString("quotation_shipment_terms");

			String customer = rs.getString("customer");

			if (rs.getString("SPECIAL") != null)
				special = rs.getString("SPECIAL");

			boolean shiptermFlag = true;

			if (bookShip.equals(quotShip) || (bookShip.equals("") && quotShip.equals("FIFO"))) {

			} else {

				if (bookShip.equals("CY/FO") || bookShip.equals("CYFO")) {

					if ((customer.equals("CARA") || customer.equals("IACC") || customer.equals("FPL")) && special.equals("Stack Usage")) {

					} else {

						shiptermFlag = false;
					}

				} else {

					shiptermFlag = false;

				}
			}

			if (quotNo.equals(""))
				shiptermFlag = true;

			if (shiptermFlag) {
				cell = hssfRow.createCell((short) 52);
				cell.setCellValue("");
			} else {
				cell = hssfRow.createCell((short) 52);
				cell.setCellValue(shiptermMsg);
			}

			//

			cell = hssfRow.createCell((short) 53);
			cell.setCellValue(rs.getInt("FLAG"));

			cell = hssfRow.createCell((short) 54);
			cell.setCellValue(rs.getInt("TWNTYS"));

			cell = hssfRow.createCell((short) 55);
			cell.setCellValue(rs.getInt("FORTYS"));

			if (multiStack) {
				cell = hssfRow.createCell((short) 56);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 57);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 58);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 59);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 60);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 61);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 62);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 63);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 64);
				cell.setCellValue(0);

				cell = hssfRow.createCell((short) 65);
				cell.setCellValue(0);

			} else {

				cell = hssfRow.createCell((short) 56);
				cell.setCellValue(rs.getInt("V_M20"));

				cell = hssfRow.createCell((short) 57);
				cell.setCellValue(rs.getInt("V_M40"));

				cell = hssfRow.createCell((short) 58);
				cell.setCellValue(rs.getInt("V_D20"));

				cell = hssfRow.createCell((short) 59);
				cell.setCellValue(rs.getInt("V_D40"));

				cell = hssfRow.createCell((short) 60);
				cell.setCellValue(rs.getInt("V_R20"));

				cell = hssfRow.createCell((short) 61);
				cell.setCellValue(rs.getInt("V_R40"));

				cell = hssfRow.createCell((short) 62);
				cell.setCellValue(rs.getInt("V_OOG20"));

				cell = hssfRow.createCell((short) 63);
				cell.setCellValue(rs.getInt("V_OOG40"));

				cell = hssfRow.createCell((short) 64);
				cell.setCellValue(rs.getInt("V_DI20"));

				cell = hssfRow.createCell((short) 65);
				cell.setCellValue(rs.getInt("V_DI40"));

				/*
				 * cell = hssfRow.createCell((short) 68);
				 * cell.setCellValue(rs.getInt("V_W"));
				 */

			}

			cell = hssfRow.createCell((short) 66);
			cell.setCellValue(rs.getString("LOCATION"));

			cell = hssfRow.createCell((short) 67);
			cell.setCellValue(rs.getString("approved_by"));

			cell = hssfRow.createCell((short) 68);
			cell.setCellValue(rs.getString("invoiceto"));

			cell = hssfRow.createCell((short) 69);
			String prvAmt = "";
			cell.setCellValue(Double.parseDouble((prvAmt == null || prvAmt.isEmpty()) ? "0.0" : prvAmt));

			cell = hssfRow.createCell((short) 70);
			cell.setCellValue(userRemarks);

			cell = hssfRow.createCell((short) 71);
			cell.setCellValue("User Update :- " + userUpdate + ",\n System Update :- " + systemUpdate);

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
		FileOutputStream fileOut = new FileOutputStream(path + "/Pending BL-DF-" + date + ".xls");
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

		HSSFRow row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		HSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		HSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("VESSEL");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("VOYAGE_ID");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("SECTOR");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("LOADING_ID");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("BL_NO");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("POL");

		/*
		 * cell = row1.createCell((short) 6); cell.setCellStyle(style);
		 * cell.setCellValue("POT1");
		 * 
		 * cell = row1.createCell((short) 7); cell.setCellStyle(style);
		 * cell.setCellValue("POT2");
		 * 
		 * cell = row1.createCell((short) 8); cell.setCellStyle(style);
		 * cell.setCellValue("POT3");
		 * 
		 * cell = row1.createCell((short) 9); cell.setCellStyle(style);
		 * cell.setCellValue("POT4");
		 */

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("FPOD");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("POL_SEQ");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("SLOT");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style);
		cell.setCellValue("SUB SLOT");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style);
		cell.setCellValue("WO NO");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style);
		cell.setCellValue("SAILING DT");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style);
		cell.setCellValue("APPROVED DT");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style);
		cell.setCellValue("NO OF DAYS DELAYED");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style);
		cell.setCellValue("QUOTATION_NO");

		cell = row1.createCell((short) 18);
		cell.setCellStyle(style);
		cell.setCellValue("MISSING_SC");

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style);
		cell.setCellValue("PERSON IN CHARGE");

		cell = row1.createCell((short) 20);
		cell.setCellStyle(style);
		cell.setCellValue("SLOT STATUS");

		cell = row1.createCell((short) 21);
		cell.setCellStyle(style);
		cell.setCellValue("M20");

		cell = row1.createCell((short) 22);
		cell.setCellStyle(style);
		cell.setCellValue("M40");

		cell = row1.createCell((short) 23);
		cell.setCellStyle(style);
		cell.setCellValue("M45");

		cell = row1.createCell((short) 24);
		cell.setCellStyle(style);
		cell.setCellValue("D20");

		cell = row1.createCell((short) 25);
		cell.setCellStyle(style);
		cell.setCellValue("D40");

		cell = row1.createCell((short) 26);
		cell.setCellStyle(style);
		cell.setCellValue("D45");

		cell = row1.createCell((short) 27);
		cell.setCellStyle(style);
		cell.setCellValue("R20");

		cell = row1.createCell((short) 28);
		cell.setCellStyle(style);
		cell.setCellValue("R40");

		cell = row1.createCell((short) 29);
		cell.setCellStyle(style);
		cell.setCellValue("OOG20");

		cell = row1.createCell((short) 30);
		cell.setCellStyle(style);
		cell.setCellValue("OOG40");

		cell = row1.createCell((short) 31);
		cell.setCellStyle(style);
		cell.setCellValue("RI20");

		cell = row1.createCell((short) 32);
		cell.setCellStyle(style);
		cell.setCellValue("RI40");

		cell = row1.createCell((short) 33);
		cell.setCellStyle(style);
		cell.setCellValue("MH40");

		cell = row1.createCell((short) 34);
		cell.setCellStyle(style);
		cell.setCellValue("DH40");

		cell = row1.createCell((short) 35);
		cell.setCellStyle(style);
		cell.setCellValue("RH40");

		cell = row1.createCell((short) 36);
		cell.setCellStyle(style);
		cell.setCellValue("DI20");

		cell = row1.createCell((short) 37);
		cell.setCellStyle(style);
		cell.setCellValue("DI40");

		cell = row1.createCell((short) 38);
		cell.setCellStyle(style);
		cell.setCellValue("MI20");

		cell = row1.createCell((short) 39);
		cell.setCellStyle(style);
		cell.setCellValue("MI40");

		cell = row1.createCell((short) 40);
		cell.setCellStyle(style);
		cell.setCellValue("FLEXI 20");

		cell = row1.createCell((short) 41);
		cell.setCellStyle(style);
		cell.setCellValue("FLEXI 40");

		cell = row1.createCell((short) 42);
		cell.setCellStyle(style);
		cell.setCellValue("IM51 20");

		cell = row1.createCell((short) 43);
		cell.setCellStyle(style);
		cell.setCellValue("IM51 40");

		cell = row1.createCell((short) 44);
		cell.setCellStyle(style);
		cell.setCellValue("OOG SL");

		cell = row1.createCell((short) 45);
		cell.setCellStyle(style);
		cell.setCellValue("TOT TEUS");

		cell = row1.createCell((short) 46);
		cell.setCellStyle(style);
		cell.setCellValue("REMARKS");

		cell = row1.createCell((short) 47);
		cell.setCellStyle(style);
		cell.setCellValue("STACK");

		cell = row1.createCell((short) 48);
		cell.setCellStyle(style);
		cell.setCellValue("SPECIAL");

		cell = row1.createCell((short) 49);
		cell.setCellStyle(style);
		cell.setCellValue("BILLING TERMS");

		cell = row1.createCell((short) 50);
		cell.setCellStyle(style);
		cell.setCellValue("SHIP. TERM FLS");

		cell = row1.createCell((short) 51);
		cell.setCellStyle(style);
		cell.setCellValue("SHIP. TERM QUOT");

		cell = row1.createCell((short) 52);
		cell.setCellStyle(style);
		cell.setCellValue("SHIP. TERM MSG");

		cell = row1.createCell((short) 53);
		cell.setCellStyle(style);
		cell.setCellValue("FLAG");

		cell = row1.createCell((short) 54);
		cell.setCellStyle(style);
		cell.setCellValue("TWENTY'S");

		cell = row1.createCell((short) 55);
		cell.setCellStyle(style);
		cell.setCellValue("FORTY'S");

		cell = row1.createCell((short) 56);
		cell.setCellStyle(style);
		cell.setCellValue("VAR M20");

		cell = row1.createCell((short) 57);
		cell.setCellStyle(style);
		cell.setCellValue("VAR M40");

		cell = row1.createCell((short) 58);
		cell.setCellStyle(style);
		cell.setCellValue("VAR D20");

		cell = row1.createCell((short) 59);
		cell.setCellStyle(style);
		cell.setCellValue("VAR D40");

		cell = row1.createCell((short) 60);
		cell.setCellStyle(style);
		cell.setCellValue("VAR R20");

		cell = row1.createCell((short) 61);
		cell.setCellStyle(style);
		cell.setCellValue("VAR R40");

		cell = row1.createCell((short) 62);
		cell.setCellStyle(style);
		cell.setCellValue("VAR OOG20");

		cell = row1.createCell((short) 63);
		cell.setCellStyle(style);
		cell.setCellValue("VAR OOG40");

		cell = row1.createCell((short) 64);
		cell.setCellStyle(style);
		cell.setCellValue("VAR DI20");

		cell = row1.createCell((short) 65);
		cell.setCellStyle(style);
		cell.setCellValue("VAR DI40");

		cell = row1.createCell((short) 66);
		cell.setCellStyle(style);
		cell.setCellValue("LOCATION");

		cell = row1.createCell((short) 67);
		cell.setCellStyle(style);
		cell.setCellValue("APPROVED BY");

		cell = row1.createCell((short) 68);
		cell.setCellStyle(style);
		cell.setCellValue("INVOICE TO");

		cell = row1.createCell((short) 69);
		cell.setCellStyle(style);
		cell.setCellValue("PROVISION AMOUNT");

		cell = row1.createCell((short) 70);
		cell.setCellStyle(style);
		cell.setCellValue("USER REMARKS");

		cell = row1.createCell((short) 71);
		cell.setCellStyle(style);
		cell.setCellValue("DEPARTMENT LOG");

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
