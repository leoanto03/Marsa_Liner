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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.lang3.StringUtils;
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
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateDAOImpl;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.pendingBL.PendingBLBean;
import com.feedertech.finance.transaction.pendingBL.PendingBLQueryUtil;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.invoiceReasonCheck.InvoiceReasonCheckBean;
import com.feedertech.finance.invoice.invoiceReasonCheck.InvoiceReasonCheckDAO;
import com.feedertech.finance.invoice.invoiceReasonCheck.InvoiceReasonCheckResultBean;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryQueryUtil;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceQueryUtil;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;



@Component("PendingloadingsNotinvoiced")
@Async
public class PendingloadingsNotinvoiced extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	

	@Autowired
	InvoiceGenerateDAOImpl invoiceGenerateDAOImpl;

	@Autowired
	InvoiceReasonCheckDAO invoiceReasonCheckDAO;
	
	private static String scheduleId;
	@Value("${scheduler.Pendingloadings.Notinvoiced}")
	public void setScheduleId(String val) {
		PendingloadingsNotinvoiced.scheduleId = val;
	}

    public static final String DEFAULT_ENCODING = "UTF-8";
    static BASE64Encoder enc = new BASE64Encoder();
    static BASE64Decoder dec = new BASE64Decoder();

    public void runScheduleJob() throws Exception {
		Connection conn = null;
			String schedularSeqId = null;

		try {
			System.out.println("PendingloadingsNotinvoiced ####SCHEDULER START####"+System.currentTimeMillis());

			conn = jdbcTemplate.getDataSource().getConnection();
			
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
			psl.setString(2, "PendingloadingsNotinvoiced scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			//Class.forName("org.postgresql.Driver");
			//conn = DriverManager.getConnection("jdbc:postgresql://10.4.27.6:1521/feedertech_db", "postgres","Paragon@01");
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

			String loadquery = " select TBL_PBL.vessel,TBL_PBL.VOYAGE_ID,TBL_PBL.sector_id sector,TBL_PBL.LOADING_ID,TBL_PBL.BL_NO, TBL_PBL.pol,TBL_PBL.POT,TBL_PBL.POT2,TBL_PBL.POT3,TBL_PBL.POT4,TBL_PBL.pod,TBL_PBL.FPOD,TBL_PBL.POL_SEQ,TBL_PBL.customer,TBL_PBL.PAYER,TBL_PBL.slot,TBL_PBL.sub_slot,  "+
"   to_char(TBL_PBL.SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(TBL_PBL.approved_dt,'dd/mm/yyyy') approved_dt,    "+
"   TBL_PBL.M20,TBL_PBL.M40,TBL_PBL.M45,TBL_PBL.D20,TBL_PBL.D40	,TBL_PBL.D45,TBL_PBL.R20,TBL_PBL.R40,TBL_PBL.OOG20,TBL_PBL.OOG40,TBL_PBL.RI20,TBL_PBL.RI40,TBL_PBL.MH40,TBL_PBL.DH40,TBL_PBL.RH40,TBL_PBL.DI20,TBL_PBL.DI40,TBL_PBL.MI20,TBL_PBL.MI40,TBL_PBL.FLEXI_20,TBL_PBL.FLEXI_40	,TBL_PBL.IMco_20,TBL_PBL.IMco_40 ,   "+
"  TBL_PBL.OOG_SLOT_LOSS,TBL_PBL.no_of_teus TEUS,TBL_PBL.REMARKS,TBL_PBL.STACK_TYPE,TBL_PBL.SPECIAL,TBL_PBL.fls_shipment_terms SHIPMENT,quotation_shipment_terms,TBL_PBL.FLAG,TBL_PBL.TWNTYS,FORTYS,TBL_PBL.QUOTATION_NO,TBL_PBL.MISSING_SC,TBL_PBL.SLOT_STATUS,   "+
" V_D20,V_D40,V_DI20,V_DI40,V_R20,V_R40,V_OOG20,V_OOG40,V_M20,V_M40,LOCATION,TBL_PBL.approved_by,PERSON_IN_CHARGE,no_of_days_delayed, case when NULLIF(invoice_to,'') ='' then '' else get_payer_shortname(invoice_to) end invoiceto,get_slot_code(TBL_PBL.slot) as slot_code,loading_summary.wo_no,loading_summary.billing_terms from "
+ " vw_pbl_iso() TBL_PBL inner join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id  "+
"  where TBL_PBL.sailing_dt::date >= '2026-01-01' and (loading_summary.mlo,loading_summary.pol,loading_summary.pod) not in (select mlo_id,qpp.pol,qpp.pod from quotation q,quotation_port_pair qpp where q.quotation_no=qpp.quotation_no  and is_private='Y') order by TBL_PBL.no_of_days_delayed desc";

// TBL_PBL.bl_no = 'BL0392364' and
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date datePrint = new Date();
			System.out.println("Before Query Exe : " + dateFormat.format(datePrint));
			
			pst = conn.prepareStatement(loadquery);

			rs = pst.executeQuery();
			datePrint = new Date();
			System.out.println("After Query Exe : " + dateFormat.format(datePrint));


			int vo=0;
			datePrint = new Date();
			System.out.println("Inside Excel Method : " + dateFormat.format(datePrint));
			vo = createExceltomail(rs, date,vo);
			datePrint = new Date();
			System.out.println("Outside Excel Method : " + dateFormat.format(datePrint));
			String path = ConfigurationProps.exportFilesPath;
			File fc = new File(path);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}


			Email email = new Email();

			String from = "appsupport@marsaocean.com";
 			String[] to = {"appsupport@marsaocean.com","Kausalya@marsagrp.com" };


 
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			Calendar cal = Calendar.getInstance();

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - marsashipping");

			email.setBodyText(st.toString());
			email.setSubject("Pending to be Invoiced (MARSALINER)");
			String[] bccMail = { "support@paragondynamics.in","Kausalya@marsagrp.com"  };
			email.setBccEmailAddress(bccMail);
if(vo>2){
			sendMail(email, path + "/Pending BL-" + date + ".xls");
		}

	String finalstring="";
				for (int i = 0; i<to.length; i++) {
					finalstring += to[i]+",";
					}
				finalstring = finalstring.substring(0,finalstring.length()-1);
//				System.out.println("subject = "+email.getSubject()+" from id= "+from+" to id ="+finalstring);

				 PreparedStatement pstdelebk = conn.prepareStatement("DELETE FROM TBL_PBL");
				int affectedRows1 = pstdelebk.executeUpdate();

				String backuptable="insert into TBL_PBL(bl_no , loading_id , sailing_dt , voyage_id , customer , pol , pot , pot2 , pot3 , pot4 , pod , fpod , pol_seq , slot , sub_slot , d20 , d40 , di20 , di40 , r20 , r40 , oog20 , oog40 , m20 , m40 , ri20 , ri40 , imco_20 , imco_40 , flexi_20 , flexi_40 , stack_type , flag , location , special , fls_shipment_terms , quotation_shipment_terms , payer , slot_status , v_d20 , v_d40 , v_di20 , v_di40 , v_r20 , v_r40 , v_oog20 , v_oog40 , v_m20 , v_m40 , twntys , fortys , quotation_no , qpp_id , missing_sc , vessel , sector_id , approved_by , approved_dt , oog_slot_loss , no_of_teus , remarks , mi20 , mi40 , rh40 , dh40 , mh40 , d45 , m45 , vessel_code , pod_seq , company , no_of_days_delayed , person_in_charge  ) "
				+ "select bl_no , loading_id , sailing_dt , voyage_id , customer , pol , pot , pot2 , pot3 , pot4 , pod , fpod , pol_seq , slot , sub_slot , d20 , d40 , di20 , di40 , r20 , r40 , oog20 , oog40 , m20 , m40 , ri20 , ri40 , imco_20 , imco_40 , flexi_20 , flexi_40 , stack_type , flag , location , special , fls_shipment_terms , quotation_shipment_terms , payer , slot_status , v_d20 , v_d40 , v_di20 , v_di40 , v_r20 , v_r40 , v_oog20 , v_oog40 , v_m20 , v_m40 , twntys , fortys , quotation_no , qpp_id , missing_sc , vessel , sector_id , approved_by , approved_dt , oog_slot_loss , no_of_teus , remarks , mi20 , mi40 , rh40 , dh40 , mh40 , d45 , m45 , vessel_code , pod_seq , company , no_of_days_delayed , person_in_charge "
				+ "from   VW_PBL_iso()";

				 PreparedStatement pstInsertbk = conn.prepareStatement(backuptable);
int affectedRows2 = pstInsertbk.executeUpdate();

         String insert_SCHEDULE_MAIL_LOG = "  insert into SCHEDULE_MAIL_LOG  (MAIL_SUBJECT,EMAIL_FROM,EMAIL_TO,IS_TO_DO,MAIL_SENT_DATE) "+
		" values (?,?,?,?,now()) ";

		 PreparedStatement pstInsert = conn.prepareStatement(insert_SCHEDULE_MAIL_LOG);
		 pstInsert.setString(1, email.getSubject());
		 pstInsert.setString(2, email.getFromEmailAddress());
	     pstInsert.setString(3, finalstring);
		 pstInsert.setString(4, "N");
		 int affectedRows = pstInsert.executeUpdate();
		 //System.out.println(affectedRows + " row(s) affected !!");
		 pstInsert.close();
		 
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "PendingloadingsNotinvoiced scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			System.out.println("PendingloadingsNotinvoiced ####SCHEDULER COMPLETED####"+System.currentTimeMillis());
		} catch (Exception e) {
			System.out.println("PendingloadingsNotinvoiced ####SCHEDULER ERROR####"+System.currentTimeMillis());
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;

		}finally{
			conn.close();
			System.out.println("PendingloadingsNotinvoiced ####SCHEDULER FINALLY_COMPLETED####"+System.currentTimeMillis());
		}
	}

		private String pendingReasonForBl(String blno) {
		try {
			List<SelectivityBean> rcQuotes = invoiceReasonCheckDAO.getQuotationList(blno);
			if (rcQuotes == null || rcQuotes.isEmpty()) {
				return "NO QUOTATION";
			}
			InvoiceReasonCheckBean rcBean = new InvoiceReasonCheckBean();
			rcBean.setBlNo(blno);
			rcBean.setQuotationNo(rcQuotes.get(0).getId());
			InvoiceReasonCheckResultBean rcRes = invoiceReasonCheckDAO.findReason(rcBean);
			return (rcRes != null && rcRes.getReason() != null) ? rcRes.getReason() : "";
		} catch (Exception e) {
			return "";
		}
	}

	public int createExceltomail(ResultSet rs, String date,int vo)
			throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("Pending BL");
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
		cell.setCellValue("Pending BL");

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

		//CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
		Map  prvAmount = getProvFrtInvAmtLoadingNoWise();



			while(rs.next()){
				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				Date datePrint = new Date();
				System.out.println("While start : " + dateFormat.format(datePrint));
				System.out.println("BL NO : " + rs.getString("BL_NO").toString());
vo++;
						hssfRow = sheet1.createRow((short) p1);
						
						String flsStack = CommonExcelUtils.checkEmptyString(String.valueOf(rs.getString("STACK_TYPE")));
						String personIncharge = "BILLING"; 
						String userRemarks = "";
								//CommonExcelUtils.checkEmptyString(String.valueOf(rs.getString("PERSON_IN_CHARGE")));
						String slotStatus = rs.getString("SLOT_STATUS");
		                String pendingReason = "";
		                
		                String userUpdate = "NIL";
		                String systemUpdate = "BILLING";
						
                        boolean multiStack = false;
						if (CommonExcelUtils.checkEmptyStringSToHypen(flsStack).contains(",") && slotStatus.equalsIgnoreCase("Y")) {
							multiStack = true;
						}
						
						if (rs.getString("QUOTATION_NO") != null && !rs.getString("QUOTATION_NO").isEmpty()) {
							String oneOffTeusCond="";
							String polrestrict = "";
							String podrestrict = "";
							String mloRestrict = "";
							String fpodrestrict = "";
							String billingTerms = "",slShipment="";
							InvoiceGenerationValue invoiceGenerateVal = new InvoiceGenerationValue();
							invoiceGenerateVal.setVoyageId(rs.getString("VOYAGE_ID"));
							invoiceGenerateVal.setPol(rs.getString("POL"));
							
							if(rs.getString("QUOTATION_NO").contains("QT")){
								invoiceGenerateVal.setPod(rs.getString("FPOD"));
							}else{
								if (rs.getString("special") != null && !rs.getString("special").isEmpty() && rs.getString("special").equalsIgnoreCase("VESSEL SKIPPING")) {
									invoiceGenerateVal.setPod(rs.getString("FPOD"));	
								} else {									
								}
							}
							
							invoiceGenerateVal.setSlot(rs.getString("SLOT_CODE"));
							//InvoiceGenerateResultBean invoiceGenVal = invoiceGenerateDAOImpl.getShowList(invoiceGenerateVal, rs.getString("QUOTATION_NO"), rs.getString("BL_NO"),"");
							datePrint = new Date();
							System.out.println("getShowList start : " + dateFormat.format(datePrint));
							InvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, rs.getString("QUOTATION_NO"), rs.getString("BL_NO"),"");
							datePrint = new Date();
							System.out.println("getShowList end : " + dateFormat.format(datePrint));	
							
							Integer blcount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForDepartment, new Object[] { rs.getString("BL_NO") },
									Integer.class);
							PendingBLBean pendingBLdeptChk = new PendingBLBean();
							
							if (invoiceGenVal != null) {
							
//								System.out.println("Checked = "+rs.getString("BL_NO"));
								datePrint = new Date();
								System.out.println("getMessage start : " + dateFormat.format(datePrint));
								invoiceGenVal = getMessage(invoiceGenVal,rs.getString("VOYAGE_ID"));
								datePrint = new Date();
								System.out.println("getMessage end : " + dateFormat.format(datePrint));
								

								
									
								if(invoiceGenVal.getMessages() != null && !invoiceGenVal.getMessages().equals("")){
									
									systemUpdate = invoiceGenVal.getPrintList();

									if (blcount > 0) {

										pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") },
												new BeanPropertyRowMapper<>(PendingBLBean.class));
										if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
											personIncharge = pendingBLdeptChk.getDepartment();
											userUpdate = personIncharge;
										}
										
										String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);

										userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " "+ createdBy + " "+ "on" + " " + pendingBLdeptChk.getCreatedOn() + " " 
										+ pendingBLdeptChk.getUserRemarks();	
										

									} else {
										personIncharge = invoiceGenVal.getPrintList();
										userRemarks = "";

									}
									
									pendingReason = invoiceGenVal.getMessages();
									Integer blcountforperforma = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForProformaRequested, new Object[] { rs.getString("BL_NO") },
											Integer.class);
									if (blcountforperforma > 0) {
										Integer blcountforproformaInvCount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForProformaRequested_InvoicenotGen, new Object[] { rs.getString("BL_NO") },
												Integer.class);
										if (blcountforproformaInvCount > 0) {
											pendingReason = pendingReason + "Proforma Requested, Proforma Invoice not Generated.";
										}
									}
								}else{
									
									if (blcount > 0) {

										pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") },
												new BeanPropertyRowMapper<>(PendingBLBean.class));
										if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
											personIncharge = pendingBLdeptChk.getDepartment();
											userUpdate = personIncharge;
										}
										
										String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);

										userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " "+ createdBy + " "+ "on" + " " + pendingBLdeptChk.getCreatedOn() + " " 
										+ pendingBLdeptChk.getUserRemarks();		
										

									}
										Integer blcountforperforma = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForProformaRequested, new Object[] { rs.getString("BL_NO") },
												Integer.class);
										if (blcountforperforma > 0) {
											Integer blcountforproformaInvCount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForProformaRequested_InvoicenotGen, new Object[] { rs.getString("BL_NO") },
													Integer.class);
											if (blcountforproformaInvCount > 0) {
												pendingReason = pendingReason + "Proforma Requested, Proforma Invoice not Generated.";
											}
										}
									
									
								}
								
								
								
							}else{
								
								 if (rs.getString("QUOTATION_NO").toString() != null && !rs.getString("QUOTATION_NO").isEmpty()) {
									 String quotationpayerID = "";
										int polandFPOD = jdbcTemplate.queryForObject("select count(*) from quotation_port_pair where quotation_no=?  and pol in (select port_code from port_master where port_iso_code in (select port_iso_code from port_master where port_code=?)) and pod in (select port_code from port_master where port_iso_code in (select port_iso_code from port_master where port_code=?))", new Object[] {  rs.getString("QUOTATION_NO"),rs.getString("pol"),rs.getString("fpod") }, Integer.class);
										int pol = jdbcTemplate.queryForObject("select count(*) from quotation_port_pair where quotation_no=?  and pol in (select port_code from port_master where port_iso_code in (select port_iso_code from port_master where port_code=?))", new Object[] { rs.getString("QUOTATION_NO"),rs.getString("pol") }, Integer.class);

										 if (rs.getString("fpod").toString() != null && !rs.getString("fpod").isEmpty() && polandFPOD>0) {
											 	quotationpayerID = jdbcTemplate.queryForObject("select distinct shipper_id from quotation_port_pair where quotation_no=?  and pol in (select port_code from port_master where port_iso_code in (select port_iso_code from port_master where port_code=?)) and pod in (select port_code from port_master where port_iso_code in (select port_iso_code from port_master where port_code=?)) ", new Object[] { rs.getString("QUOTATION_NO"),rs.getString("pol"),rs.getString("fpod") }, String.class);
										 } else if (rs.getString("pol").toString() != null && !rs.getString("pol").isEmpty() && pol>0) {
												quotationpayerID = jdbcTemplate.queryForObject("select distinct shipper_id from quotation_port_pair where quotation_no=?  and pol in (select port_code from port_master where port_iso_code in (select port_iso_code from port_master where port_code=?)) ", new Object[] { rs.getString("QUOTATION_NO"),rs.getString("pol") }, String.class);
										 } else {
												quotationpayerID = jdbcTemplate.queryForObject("select distinct shipper_id from quotation_port_pair where quotation_no=? ", new Object[] { rs.getString("QUOTATION_NO") }, String.class);
										 }
										if (quotationpayerID != null && !quotationpayerID.isEmpty()) {
								    	int chkPyrAct = 0;				
								    	List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {quotationpayerID });
									
								    	for (Map<String, Object> chkPyrActR : chkPyrActQ) {
								    		if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
								    			chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
								    		}					
								    	}
								    	if(chkPyrAct>0) {
								    		//System.out.println("PAYER ACTIVE--===========");
								    	} else {
								    		//System.out.println("PAYER INACTIVE--===========");
								    		systemUpdate = "PRICING";
											pendingReason = "Quotation Payer is InActive.";
								    	}
								    }
									}
								
								if (blcount > 0) {

									pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") },
											new BeanPropertyRowMapper<>(PendingBLBean.class));
									if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
										personIncharge = pendingBLdeptChk.getDepartment();
										userUpdate = personIncharge;
									}
									
									String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);

									userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " "+ createdBy + " "+ "on" + " " + pendingBLdeptChk.getCreatedOn() + " " 
									+ pendingBLdeptChk.getUserRemarks();		
									

								} 
								
								
							
								
							}
							String bookingID = jdbcTemplate.queryForObject(PendingBLQueryUtil.GET_BOOKING_ID, new Object[] { rs.getString("BL_NO") },String.class);

							String company = getcompcodebysector(rs.getString("VOYAGE_ID")) ;
							List<Map<String, Object>> polpod;
							polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD,mlo  FROM BILL_OF_LADING_HDR WHERE BL_NO = ?",rs.getString("BL_NO"));
							
							for (Map<String, Object> row1 : polpod) {
								polrestrict = (String) row1.get("POL");
								podrestrict = (String) row1.get("POD");
								fpodrestrict = (String) row1.get("FPOD");
								mloRestrict = (String) row1.get("mlo");
							}
							
							if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
								if(mloRestrict.equals("C00207")){
									////hmm customer check/////
									int hmmteus = 0;
									List<Map<String, Object>> hmmteusBl = jdbcTemplate.queryForList("select null_or_empty(sum(no_of_teus )::integer,0) tteus,string_agg(bl_no,',') blnoss from loading_summary l inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where L.WO_NO!='TBA' and (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =get_bl_voyage( ? ) and   (l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or l.pod in('AEJE1','AEJE2','AEJE3','AEJE4') )AND  L.WO_NO  like '%'||split_part(get_loading_wo_no(?),'/',1)||'%'  and l.mlo='C00207'",rs.getString("BL_NO"), rs.getString("BL_NO")) ;
									for (Map<String, Object> rw : hmmteusBl) {
										if(rw.get("tteus")!=null){
											hmmteus = (int) rw.get("tteus");								
										}
									}
									oneOffTeusCond = " and ( "+hmmteus+" =COALESCE(NULLIF(quot_teus,''),null)::integer or brd.total_tues=COALESCE(NULLIF(quot_teus,''),null)::integer) ";
								}else{
									oneOffTeusCond = " and brd.total_tues=COALESCE(NULLIF(quot_teus,''),null)::integer ";						
								}
							}
							
					    	List<Map<String, Object>> quotationNoList = null;
							Integer quotationCount = 0;
					    	String QuotationNumber = "";
					    	Integer quotationCount1 = 0;
					    	if((rs.getString("SPECIAL")!= null && !rs.getString("SPECIAL").isEmpty() && !rs.getString("SPECIAL").equals("null") && rs.getString("SPECIAL").equalsIgnoreCase("One-Off Rate")) 
					    			|| (rs.getString("BILLING_TERMS")!= null && !rs.getString("BILLING_TERMS").isEmpty() && !rs.getString("BILLING_TERMS").equals("null") && rs.getString("BILLING_TERMS").equalsIgnoreCase("One-Off Rate"))){
					    		if ((rs.getString("FLAG")!= null && !rs.getString("FLAG").isEmpty() && !rs.getString("FLAG").equals("null")) && rs.getString("FLAG").equalsIgnoreCase("1")) {
									quotationNoList = jdbcTemplate.queryForList(PendingBLQueryUtil.GET_QUOTATION_FROM_BOOKING_ONEOFF+oneOffTeusCond+ " and s.quotation like '%QT%'", new Object[] {bookingID,bookingID });
									quotationCount = jdbcTemplate.queryForObject(PendingBLQueryUtil.GET_COUNT_QUOTATION_FROM_BOOKING_ONEOFF+oneOffTeusCond+ " and s.quotation like '%QT%'", new Object[] { bookingID,bookingID },Integer.class);	
					    		} else {
									quotationNoList = jdbcTemplate.queryForList(PendingBLQueryUtil.GET_QUOTATION_FROM_BOOKING_ONEOFF+oneOffTeusCond+ " and trim(qpp.sector)='"+rs.getString("sector").toString().trim()+"'", new Object[] {bookingID,bookingID });
									quotationCount = jdbcTemplate.queryForObject(PendingBLQueryUtil.GET_COUNT_QUOTATION_FROM_BOOKING_ONEOFF+oneOffTeusCond+ " and trim(qpp.sector)='"+rs.getString("sector").toString().trim()+"'", new Object[] { bookingID,bookingID },Integer.class);	
					    		}
							} else {
					    		if ((rs.getString("FLAG")!= null && !rs.getString("FLAG").isEmpty() && !rs.getString("FLAG").equals("null")) && rs.getString("FLAG").equalsIgnoreCase("1")) {
					    			quotationNoList = jdbcTemplate.queryForList(PendingBLQueryUtil.GET_QUOTATION_FROM_BOOKING_WO_ONEOFF + " and s.quotation like '%QT%'", new Object[] {bookingID });
					    			quotationCount = jdbcTemplate.queryForObject(PendingBLQueryUtil.GET_COUNT_QUOTATION_FROM_BOOKING_WO_ONEOFF + " and x.quotation like '%QT%'", new Object[] { bookingID },Integer.class);			
					    		} else {
					    			quotationNoList = jdbcTemplate.queryForList(PendingBLQueryUtil.GET_QUOTATION_FROM_BOOKING_WO_ONEOFF + " and trim(qpp.sector)='"+rs.getString("sector").toString().trim()+"'", new Object[] {bookingID });
					    			quotationCount = jdbcTemplate.queryForObject(PendingBLQueryUtil.GET_COUNT_QUOTATION_FROM_BOOKING_WO_ONEOFF + " and trim(qpp.sector)='"+rs.getString("sector").toString().trim()+"'", new Object[] { bookingID },Integer.class);						    			
					    		}
							}
					    	
							if (quotationCount > 1) {
								for (Map<String, Object> number : quotationNoList) {
									if (number.get("quotation") != null && !number.get("quotation").equals("null")) {
										QuotationNumber = (String) number.get("quotation") ;
										InvoiceGenerateResultBean invoiceGenValforMultiQuote = getShowList(invoiceGenerateVal, QuotationNumber, rs.getString("BL_NO"),"");	
										if (invoiceGenValforMultiQuote != null && invoiceGenValforMultiQuote.getSubmitDisableMode().equalsIgnoreCase("NO") && !invoiceGenValforMultiQuote.getCheckalt()) {
											quotationCount1 = quotationCount1 + 1;
										}
									}					
								}
							}
							if (quotationCount > 1 && (quotationCount == quotationCount1)) {
								pendingReason = pendingReason + "Multiple Quotation Available.";
							} 
							if (quotationCount1 >= 1 && (invoiceGenVal != null && !invoiceGenVal.getCheckalt() )) {
								if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
									personIncharge = pendingBLdeptChk.getDepartment();
									userUpdate = personIncharge;
								 }
								systemUpdate = "BILLING";
							}
							
							
						}else{
							String woNumber = "";
							
							if (rs.getString("POL").toString().contains("JEA") && (rs.getString("customer").equalsIgnoreCase("HMM") || rs.getString("customer").equalsIgnoreCase("HAP") || rs.getString("customer").equalsIgnoreCase("OOCL") || rs.getString("customer").equalsIgnoreCase("STOLT") )) {  //|| rs.getString("customer").equalsIgnoreCase("ONE")
								woNumber = jdbcTemplate.queryForObject(PendingBLQueryUtil.check_WO_NO_exist, new Object[] { rs.getString("BL_NO") }, String.class);

								if( (rs.getString("BILLING_TERMS")!= null && !rs.getString("BILLING_TERMS").isEmpty()  ) && (rs.getString("BILLING_TERMS").equalsIgnoreCase("DF") ) ){
									systemUpdate = "BILLING";
									personIncharge = "BILLING";
								} else if( ( rs.getString("SPECIAL")!= null && !rs.getString("SPECIAL").isEmpty() ) && ( rs.getString("SPECIAL").equalsIgnoreCase("DF")) ){
									systemUpdate = "BILLING";
									personIncharge = "BILLING";
								} else if(woNumber != null && !woNumber.isEmpty() && !woNumber.equalsIgnoreCase("TBA") && !woNumber.equalsIgnoreCase("0") && !woNumber.equalsIgnoreCase("1")) {
									systemUpdate = "PRICING";

									Integer blcount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForDepartment, new Object[] { rs.getString("BL_NO") }, Integer.class);
									PendingBLBean pendingBLdeptChk = new PendingBLBean();

									if (blcount > 0) {
										pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") }, new BeanPropertyRowMapper<>(
												PendingBLBean.class));
										if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
											personIncharge = pendingBLdeptChk.getDepartment();
											userUpdate = personIncharge;
										} else {
											personIncharge = "PRICING";
										}
										String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);
										userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " " + createdBy + " "+ "on  " + pendingBLdeptChk.getCreatedOn() + " "
										+ pendingBLdeptChk.getUserRemarks();
										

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
										if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
											personIncharge = pendingBLdeptChk.getDepartment();
											userUpdate = personIncharge;
										} else {
											personIncharge = "PRICING / CSR";
										}
										String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);
										userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " " + createdBy + " "+ "on  " + pendingBLdeptChk.getCreatedOn() + " "
										+ pendingBLdeptChk.getUserRemarks();
										

									} else {
										personIncharge = "PRICING / CSR";
										userRemarks = "";
									}

									pendingReason = "NO QUOTATION / WO NOT UPDATED";
									
								}
							} else if( (rs.getString("BILLING_TERMS")!= null && !rs.getString("BILLING_TERMS").isEmpty()  ) && (rs.getString("BILLING_TERMS").equalsIgnoreCase("DF") ) ){
								systemUpdate = "BILLING";
								personIncharge = "BILLING";
							} else if( ( rs.getString("SPECIAL")!= null && !rs.getString("SPECIAL").isEmpty() ) && ( rs.getString("SPECIAL").equalsIgnoreCase("DF")) ){
								systemUpdate = "BILLING";
								personIncharge = "BILLING";
							} else {
								systemUpdate = "PRICING";

								Integer blcount = jdbcTemplate.queryForObject(PendingBLQueryUtil.countForDepartment, new Object[] { rs.getString("BL_NO") }, Integer.class);
								PendingBLBean pendingBLdeptChk = new PendingBLBean();

								if (blcount > 0) {
									pendingBLdeptChk = jdbcTemplate.queryForObject(PendingBLQueryUtil.departmentCheck, new Object[] { rs.getString("BL_NO") }, new BeanPropertyRowMapper<>(
											PendingBLBean.class));
									if (pendingBLdeptChk.getDepartment() != null && !pendingBLdeptChk.getDepartment().isEmpty()) {
										personIncharge = pendingBLdeptChk.getDepartment();
										userUpdate = personIncharge;
									} else {
										personIncharge = "PRICING";
									}
									String createdBy = jdbcTemplate.queryForObject(PendingBLQueryUtil.createdBy, new Object[] { pendingBLdeptChk.getCreatedBy() }, String.class);
									userRemarks = pendingBLdeptChk.getSystemDepartment() + " " + "Changed to" + " " + pendingBLdeptChk.getDepartment() + " " + "by" + " " + createdBy + " "+ "on  " + pendingBLdeptChk.getCreatedOn() + " "
									+ pendingBLdeptChk.getUserRemarks();
									

								} else {
									personIncharge = "PRICING";
									userRemarks = "";
								}

								pendingReason = "NO QUOTATION";
								
							}
						}
						String podISOCode = jdbcTemplate.queryForObject(PendingBLQueryUtil.get_port_iso_code, new Object[] { rs.getString("POD").toString() }, String.class);
						int countCheckCCGSailing = jdbcTemplate.queryForObject(PendingBLQueryUtil.get_count_sailing_date, new Object[] { rs.getString("LOADING_ID").toString() }, Integer.class);
						if (rs.getString("sector").toString().equals("CCG SERVICE") && !rs.getString("POD").toString().equalsIgnoreCase(rs.getString("FPOD").toString()) && podISOCode.matches("INCOK|LKCMB") ) {
							if (countCheckCCGSailing > 0) {
								pendingReason = pendingReason + " For CCG SERVICE POD sailing date not yet reached current date to invoice.";
							}
						}
						String vietnamTSCondition = jdbcTemplate.queryForObject("select get_ts_assign_status(?)", new Object[] { rs.getString("LOADING_ID").toString() }, String.class);
						if ((rs.getString("POL").toString().equalsIgnoreCase("VNITC") || rs.getString("POL").toString().equalsIgnoreCase("VNCMT")) 
								&& !rs.getString("POD").toString().equalsIgnoreCase(rs.getString("FPOD").toString()) && vietnamTSCondition.equalsIgnoreCase("N")) {
							pendingReason = pendingReason + " Next Leg booking not assigned for Vietnam (VNITC/VNCMT) loadings hence it will not available for Invoice Generation.";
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

						/*cell = hssfRow.createCell((short) 6);
						cell.setCellValue(rs.getString("POT"));

						cell = hssfRow.createCell((short) 7);
						cell.setCellValue(rs.getString("POT2"));

						cell = hssfRow.createCell((short) 8);
						cell.setCellValue(rs.getString("POT3"));

						cell = hssfRow.createCell((short) 9);
						cell.setCellValue(rs.getString("POT4"));*/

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


//						System.out.println("Sail Dt="+rs.getString("SAILING_DT"));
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
						//cell.setCellValue(rs.getString("MISSING_SC"));
						String consolidatedReason = pendingReasonForBl(rs.getString("BL_NO"));
						if (consolidatedReason != null && !consolidatedReason.isEmpty()) {
							boolean hasSpecial = pendingReason != null && (pendingReason.contains("Multiple Quotation Available")
									|| pendingReason.contains("Proforma Requested") || pendingReason.contains("CCG SERVICE")
									|| pendingReason.contains("Vietnam") || pendingReason.contains("WO NOT UPDATED"));
							pendingReason = hasSpecial ? consolidatedReason + "\n" + pendingReason : consolidatedReason;
						}
						cell.setCellValue(pendingReason);
						
						cell = hssfRow.createCell((short) 19);
						//cell.setCellValue(rs.getString("PERSON_IN_CHARGE"));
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
						cell.setCellValue(rs.getInt("R20") );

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

						if(rs.getString("QUOTATION_NO") != null)
						quotNo = rs.getString("QUOTATION_NO");

						if(rs.getString("SHIPMENT") != null)
						bookShip = rs.getString("SHIPMENT");

						if(bookShip.equals("CYFO")){
						bookShip = "CY/FO";
						}

						if(rs.getString("quotation_shipment_terms") != null)
						quotShip = rs.getString("quotation_shipment_terms");

						String customer = rs.getString("customer");

						if(rs.getString("SPECIAL") != null)
						special = rs.getString("SPECIAL");

						boolean shiptermFlag = true;

			            if (bookShip.equals(quotShip)  || (bookShip.equals("") && quotShip.equals("FIFO")) ) {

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

			            if(quotNo.equals(""))
		            	shiptermFlag = true;

			            if(shiptermFlag){
						cell = hssfRow.createCell((short) 52);
						cell.setCellValue("");
			            }else{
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

				/*cell = hssfRow.createCell((short) 68);
				cell.setCellValue(rs.getInt("V_W"));*/

			}

						cell = hssfRow.createCell((short) 66);
						cell.setCellValue(rs.getString("LOCATION"));

						cell = hssfRow.createCell((short) 67);
						cell.setCellValue(rs.getString("approved_by"));

						cell = hssfRow.createCell((short) 68);
						cell.setCellValue(rs.getString("invoiceto"));
						
						cell = hssfRow.createCell((short) 69);
						String prvAmt =  (String) prvAmount.get(rs.getString("LOADING_ID"));
						cell.setCellValue(Double.parseDouble((prvAmt==null || prvAmt.isEmpty()) ? "0.0" : prvAmt));
						
						cell = hssfRow.createCell((short) 70);
					cell.setCellValue(userRemarks);	
					
					
				cell = hssfRow.createCell((short) 71);
				cell.setCellValue("User Update :- "+userUpdate+",\n System Update :- "+systemUpdate);	


					p1++;
					datePrint = new Date();
					System.out.println("While end : " + dateFormat.format(datePrint));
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
				+ "/Pending BL-" + date + ".xls");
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

				/*cell = row1.createCell((short) 6);
				cell.setCellStyle(style);
				cell.setCellValue("POT1");

				cell = row1.createCell((short) 7);
				cell.setCellStyle(style);
				cell.setCellValue("POT2");

				cell = row1.createCell((short) 8);
				cell.setCellStyle(style);
				cell.setCellValue("POT3");

				cell = row1.createCell((short) 9);
				cell.setCellStyle(style);
				cell.setCellValue("POT4");*/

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
    
    
    
    /*18.09.2018 - CODE ADDED FOR GETTING PROPER REASON WITH RESPECTING PERSON IN CHARGE OF PENDING*/
	
    // ///////////////////getshowlist//////////////////////////////
	private InvoiceGenerateResultBean getShowList(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
			List showList = new ArrayList();
			List<Map<String, Object>> retlist = new ArrayList();
			String exequery = null;
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int first = 0;
			int last = 0;
			boolean flag = true;
			String billingTerms = "";
				
			String getQuotPayerQuery = "";
			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				getQuotPayerQuery = "select distinct shipper_id,sector from vw_quotation_details where quotation_no = '" + quotno + "' and pol = '" + invoiceGenerateVal.getPol()
					+ "' and pod = '" + invoiceGenerateVal.getPod() + "'";
			} else {
				getQuotPayerQuery = "select distinct shipper_id,sector from vw_quotation_details where quotation_no = '" + quotno + "' and pol = '" + invoiceGenerateVal.getPol()+ "'";			
			}
			
			List<Map<String, Object>> rowsq = jdbcTemplate.queryForList(getQuotPayerQuery);
			for (Map<String, Object> row : rowsq) {
				quotPayer = String.valueOf(row.get("shipper_id"));
			}
			
			
			/*List<Map<String, Object>> rowsP = jdbcTemplate.queryForList(getQuotPayerQuery);
			if (rowsP.size() != 0) {
				for (Map<String, Object> row : rowsP) {
					
					quotPayer = String.valueOf(row.get("shipper_id"));
					
				}

			}*/
			
			InvoiceGenerateResultBean invoiceGenerateRes = null;
			Boolean isTsJalAct = false;
			try {
				
				String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
				String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
				String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
				String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
				String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
				String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
				String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
				
				String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

				String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
						//invoiceGenerateVal.getCompany_code(); // "SC0065";

				String query = InvoiceGenerateQuery.samplequery;
				String bboQuery=InvoiceGenerateQuery.samplequeryForBBO;
				String subSlot = gettingSubSlotName(blno);
				String invoiceToPayer = getInvoiceToPayer(blno);
				String flsSpecial = "";
				
				//invoiceToPayer,quotPayer
				String bboQry=" and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEKLF') and b.pod='SOBBO')) ";
				String notBBOQry=" and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEKLF') and b.pod='SOBBO')) ";
//				System.out.println("bbo query=>"+bboQry);
//				System.out.println("not bbo query=>"+notBBOQry);
				/*String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,quotPayer,quotPayer);
				queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,quotPayer,quotPayer) +bboQry;*/
				
				String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
//				queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,invoiceToPayer,quotPayer) +bboQry;
				
				//queryforexecute = "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
				String BTLQUERY = " select * from(with a as( "
						+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
						+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
						+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
						+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
						+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  vq.remarks, vq.shipper_id, vq.sector FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
						+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
						+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
						+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
						+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
						+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
						+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
						+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
						+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
						+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
						+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
						+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no and  " + " a.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)) tt";
//				System.out.println("queryforexecute => "+queryforexecute+" union" +BTLQUERY);
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute+" union" +BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno,blno,quotno);
				
				
				for (Map<String, Object> row : rows) {
					 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
					//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
					
					boolean chkShipment = true;
					
					/*if(((String) row.get("SHIPMENT"))!=null){
						if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
							chkShipment = true;
						}else{
							chkShipment = false;
						}
					}else{
						chkShipment = true;
					}*/
					int chkPyrAct = 0;				
					//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
					
					List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID").toString() });
					
					for (Map<String, Object> chkPyrActR : chkPyrActQ) {
						if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
							chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
						}					
					}
					
					if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
						flsSpecial = (String) row.get("SPECIAL");
					} else {
						flsSpecial="";
					}
					
					billingTerms = getBillingTerms(row.get("bl_no").toString());
					
//					if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//					else System.out.println("PAYER INACTIVE--===========");
					//if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
						if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
								|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
								|| !(quotno.contains("QT")) ) 
								|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
									&& chkShipment && chkPyrAct>0    ){
						///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//						System.out.println("conditionvalidation");
						String blSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);
						boolean isIsoBased = false;
						isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
						/////to check either POL or POd based ISO
						if(isIsoBased==false){
							isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
						}
//						if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//							isIsoBased = true;
//						}
//						if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//							isIsoBased = true;
//						}
//						if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//							isIsoBased = true;
//						}
						 Integer quotSubslotCheck=1;
						 //////////Subslot checking with quotation for dubai and singapore//////
						 if(company.equalsIgnoreCase("C0001")){
						 try{
							 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
							 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//							 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
						 }catch(Exception e){
								e.printStackTrace();
							}
					}else if (company.equalsIgnoreCase("C0003")){
						 try{
							 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
							 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//							 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
						 }catch(Exception e){
								e.printStackTrace();
							}
					}
						 ///////
						 if(quotSubslotCheck==1){
					invoiceGenerateRes = new InvoiceGenerateResultBean();

					invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

					invoiceGenerateRes.setCompany(company);

					ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

					invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

					invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

					if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
						invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
					} else {
						invoiceGenerateRes.setSpecial("");
					}
					
					if (row.get("SHIPPER_ID") != null) {
					invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

					for (Map<String, Object> row1 : rows1) {
						invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
					}
					}else{
						invoiceGenerateRes.setSubmitPayer("-");
						invoiceGenerateRes.setSubmitShortPayer("-");
					}
					

					invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
					invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

					invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
					
					if (row.get("wo_no") != null) {
					invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
					}else{
					invoiceGenerateRes.setSubmitWoNo("");	
					}
					
					invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

					invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
					try{
						invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE,
								new Object[]{row.get("quotation_no").toString()},String.class));
						invoiceGenerateRes.setSubmitQuotContainerTypeBilling(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_BILLING,
								new Object[]{row.get("quotation_no").toString()},String.class));
					}catch(Exception e){
						e.printStackTrace();
					}
					invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());

					String Pyr = invoiceGenerateRes.getSubmitPayer();
					String payCenter = getPayerPaymentCenter(Pyr);
					String payCurrency = getPayerCurrency(Pyr);
					
					if("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")){
						
						List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
						for (Map<String, Object> row2 : rows2) {
							invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
							invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

						}					
						
					}else{

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
					for (Map<String, Object> row2 : rows2) {
	                    String exRate = "";
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						
						if(row2.get("round")!= null){
							exRate = row2.get("round").toString();
						}
	//anandh
						if (Pyr.equals("P00275")) {
							invoiceGenerateRes.setSubmitex_rate("3.685");
						}else if (Pyr.equals("P00046")) {
							invoiceGenerateRes.setSubmitex_rate("3.67");
						}else if (Pyr.equals("P01753")) {
							invoiceGenerateRes.setSubmitex_rate("3.67");
						}else if (Pyr.equals("P00290")) {
							invoiceGenerateRes.setSubmitex_rate("3.68");
						}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
							//'CMA' - C00167
							//'CMACGMPKL' - P01695
							invoiceGenerateRes.setSubmitex_rate("4.00");
						}
						else {

							invoiceGenerateRes.setSubmitex_rate(exRate);

						}

					}
					}
					
					invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
					
					if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
						invoiceGenerateRes.setSubmitex_rate("1");	
					}
					int vesselskpcount = (invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
					//int	vesselskpcount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
					if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
						invoiceGenerateRes.setSubmitTranshipment("Yes");
					} else {
						invoiceGenerateRes.setSubmitTranshipment("No");
					}

					invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
					invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

					invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
					invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
					
					List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc, t_s_jal_act from quotation where quotation_no = ? ", quotno);
					
					invoiceGenerateRes.setQuotPrmoc("");
					for (Map<String, Object> Prmoc : isPrmoc) {
						if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
							invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//							isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
						}else{
							invoiceGenerateRes.setQuotPrmoc("");
						}
						if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
							isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
							invoiceGenerateRes.setTsJalAct(isTsJalAct);
						}
					}
					
					if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
						invoiceGenerateRes.setStackType((String) row.get("stackType"));
					} else {
						invoiceGenerateRes.setStackType("");
					}
					

					if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
						invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
					} else {
						invoiceGenerateRes.setSpecial("");
					}
					
//					System.out.println("Special------"+invoiceGenerateRes.getSpecial());

					if (row.get("QUOTATION_TYPE") != null) {
						invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
					} else {
						invoiceGenerateRes.setQuotType("");
					}
					
					if (row.get("QUOT_VOYAGE") != null) {
						invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
					} else {
						invoiceGenerateRes.setQuotVoyage("");
					}
					
					if (row.get("TERMS_OF_SHIPMENT") != null) {
						invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
					} else {
						invoiceGenerateRes.setQuotShip("");
					}
					
					if (row.get("SHIPMENT") != null) {
						invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
					} else {
						invoiceGenerateRes.setBookShip("");
					}
					
					
					
					String payerEmail = getPayerEmail(Pyr);
					String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
					
					if(payerEmail != null && !payerEmail.trim().isEmpty()){
						invoiceGenerateRes.setPayerEmail("Y");	
					}else{
						invoiceGenerateRes.setPayerEmail("N");
					}
					
					if(!slotCount.trim().equals("N") && slotCount != null){
						invoiceGenerateRes.setSlotAvail("Y");	
					}else{
						invoiceGenerateRes.setSlotAvail("N");
					}
					

					invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
					
					//BBO Invoice Loading Check
//					if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//							CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//							CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//							){
//						int count=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						if(count==0){
//							count= jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//							invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//						}
	//
//					}
					invoiceGenerateRes.setBboLoading( "Y");
					//POT Change
					
					if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
						invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
					} else {
						invoiceGenerateRes.setFlsPod("");
					}
					
					if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
						invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
					} else {
						invoiceGenerateRes.setFlsPot("");
					}
					
					if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
						invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
					} else {
						invoiceGenerateRes.setQuotPot("");
					}

					
					invoiceGenerateRes.setBlSector(blSector);
					
					List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
					if( (rows5==null || rows5.size()==0) && isIsoBased){
						rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
					}
						for (Map<String, Object> row3 : rows5) {

							if (row3.get("sector") != null) {
								invoiceGenerateRes.setSectorFlag(true);
							}
							if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
								invoiceGenerateRes.setService(row3.get("sector").toString());
								break;
							} else {
								invoiceGenerateRes.setService(null);
							}
						}
					if(rows5==null || rows5.size()==0){
						invoiceGenerateRes.setService(null);
					}

					
					
 					//End


					showList.add(invoiceGenerateRes);
					// ///////////////////////////To be
					// checked////////////////////////////////////////////////
					String blSectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

					String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) 
							&& (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equalsIgnoreCase("C0029"))){
						msg = "pass";
					}
					/* Code added at 10.11.15 */
					
					String referCheck = "pass";
					
					if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
						
					referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}

					/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
					
					String oogCheck = "pass";
					String oogSurchargeCheck = "pass";
					String oogCheckLumpsum = "pass";
					String ricecargoCheck = "pass";
					String oogHalfHeight = "pass";
					String breakBulk = "pass";
					String lumpsum = "pass";
					String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
					Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
					
					if(blSectorCompany.equals("C0003")){
						
						oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
						
								
						
					}else{
						if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

						 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
						
						}
						
					}
					
					if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
						oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equalsIgnoreCase("C0029"))){
					breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equalsIgnoreCase("C0029"))){
					lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
					ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag());
					}
					
					if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
						oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
									invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
						
					}
						
					
					String oogThcCheck = "pass";
					String umqThcCheck = "pass";
					String umqIPACheck = "pass";
					String hmdThcCheck = "pass";
					String shangaiTHCCheck = "pass";
					String ningBoTHCCheck = "pass";
					String umqPhcCheck = "pass";
					String imcoThcCheck = "NoNeed";
					String mtContChargeCheck = "pass";
					String cntaoTHCCheck = "pass";
					String mesaieedTHCCheck = "pass";
					String vietnamSPITCThcCheck = "pass";
					String portsudanTHCCheck = "pass";
					String imco_OOGThcCheck = "pass";
					String imco_IGThcCheck = "pass";
					String flexiGeneral = "pass";
					String flexiAlkylBenzene = "pass";
					String flexiFurnaceOil = "pass";
					String flexiBitumen = "pass";
					String flexiBaseOil = "pass";
					String flexiWhiteSpirit = "pass";
					String tankSurchargeCheck = "pass";
					String entryexitSurchargeCheck = "pass";
					String emptyThcCheck = "pass";
					
					if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
						
					oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
					if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//						&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//						(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//						(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
						hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
						
						}
					
					/////shangaiTHC Check///////////
					if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
							(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
							(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
						shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
						
						}
					
					//////////Ningbo(CNNGB) THC check/////////
					if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
							(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
							(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
						ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
						
						}
					
					//////////QINGDAO(CNTAO) THC check/////////
					if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
							(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
							(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
							
								cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
								
					}
					
					//////////MESAIEED THC check/////////
					if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
							(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
							(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
							
						mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
								
					}
					
					////////// Vietnam(VNITC) THC check/////////
					if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
							&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
									|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
									|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

						vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
								invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

					}
								
					//////////PORT SUDAN THC check/////////
					if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
							(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
							(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
							
						portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
								
					}
					
					if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
						
						imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
						
					}
					
					if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT")){
						
						if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
							umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
									invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
						}
					}
					
					if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
						//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
						umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
									invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
					}
					
//					if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//						
//						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//						
//					}
					
					if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
						///////PHC check only for UMQ south ports//////////////
						if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
							umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
									invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
							
						}
					}

					////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
					if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3")) ){
						
						mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
						
						}
				//// checked - SDPZU
					if( invoiceGenerateRes.getSubmitPol().matches("SDPZU")  || invoiceGenerateRes.getSubmitPod().matches("SDPZU")  ){
						//Command based on Sujatha mail "PLS CLEAR -- SAFEEN PEARL 22301 (BALT)"
						/* emptyThcCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_EMPTY_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased); */
					}
					
					//////////IMCO+OOG special in FLS & rate check///////////
					if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
						imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
						imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
					}

					if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL")  || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
						flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
						flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
						flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
						flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
						flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
					}
					
					if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
						flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
					}

					//////////TANK SURCHARGE special in FLS & rate check///////////
					if(invoiceGenerateRes.getSpecial().equals("TANK SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("TANK SURCHARGE")){
						tankSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
					}

					//////////ENTRY EXIT SURCHARGE special in FLS & rate check///////////
					if(invoiceGenerateRes.getSpecial().equals("ENTRY AND EXIT SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("ENTRY AND EXIT SURCHARGE")){
						entryexitSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0085",isIsoBased);
					}
					
					String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
					String slotCheck="";
					if (slotssfCheck.equals("BA1000")) {
						// String slotCheck =
						// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
						LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
						String remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
						if(remarks != null && remarks.toLowerCase().contains("bundle")){
							int count = jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist, invoiceGenerateRes.getSubmitBlno());
							if (count > 0) {
								slotCheck = "GREEN";
							} else {
								invoiceGenerateRes.setSlotAvail("N");
								slotCheck = "RED";
							}

						}else{
							slotCheck = getSlotStatusView(loadingSummaryContainerBean);
						}
						String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
						String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//						String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes,isIsoBased);
//						String odoCheck = checkOdoRate(invoiceGenerateRes);
						String otfrCheck = "pass";
						if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
							//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
							otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
									invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
						}
						
						Boolean invgen = true;
						//anandh - 26-06-2017
						// Code added 10.11.15 for REFER check
						if (!"pass".equals(msg) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("Yes");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (!"pass".equals(referCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("REFER");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}/* else if (!"pass".equals(referImcoCheck)) {
							invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
							invoiceGenerateRes.setCheckalt(true);
						}*/  if (!"pass".equals(oogCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("OOG");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (!"pass".equals(ricecargoCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (!"pass".equals(oogHalfHeight) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}					
						 if (!"pass".equals(oogCheckLumpsum) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(oogThcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(umqThcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(umqIPACheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(hmdThcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(umqPhcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (!"GREEN".equals(slotCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode(slotCheck);
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (!"NoNeed".equals(imcoCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("IMCO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}
//						if (!"NoNeed".equals(odoCheck) && invgen) {
//							invoiceGenerateRes.setSubmitDisableMode("ODO");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//						}
						if( (!"pass".equals(oogSurchargeCheck)) && invgen){
							invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("OTFR");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if ((!"NoNeed".equals(imco51Check)) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("IMCO51");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} /*if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}*/  if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (invgen && !"pass".equals(breakBulk)) {
							invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (invgen && !"pass".equals(lumpsum)) {
							invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if((!"pass".equals(mtContChargeCheck)) && invgen){
							invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if((!"pass".equals(emptyThcCheck)) && invgen){
							invoiceGenerateRes.setSubmitDisableMode("MTTHCCHARGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
							invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
							invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
							invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
							invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
				        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
				        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && invoiceGenerateRes.getCompany().equals("C0001") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && invoiceGenerateRes.getCompany().equals("C0001") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } 
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } /* if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } */if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } 
						/*
						 * if(invgen && (
						 * ((invoiceGenerateRes.getSubmitBillingTerms().
						 * equalsIgnoreCase("Diff Ex.Vsls")) &&
						 * (!invoiceGenerateRes.getSubmitQuotContainerType().
						 * equalsIgnoreCase("Diff Ex.Vsls") &&
						 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling
						 * ().equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
						 * invoiceGenerateRes.
						 * setSubmitDisableMode("Diff Ex.Vsls");
						 * invoiceGenerateRes.setCheckalt(true); invgen = false;
						 * } if(invgen && ( (
						 * (!invoiceGenerateRes.getSubmitBillingTerms().
						 * equalsIgnoreCase("Diff Ex.Vsls")) &&
						 * (invoiceGenerateRes.getSubmitQuotContainerType().
						 * equalsIgnoreCase("Diff Ex.Vsls") ||
						 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling(
						 * ).equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
						 * invoiceGenerateRes.
						 * setSubmitDisableMode("Diff Ex.Vsls");
						 * invoiceGenerateRes.setCheckalt(true); invgen = false;
						 * }
						 */
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } 
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } 
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }
				        
				        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
				            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (!invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE")  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO")  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				        } if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
				        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
				   //     } if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
				        } if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
     
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				            
				            Boolean sailingDatePOLISOCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAME_ISO_SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
				            
							Boolean sailingDateCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
							
							if (!sailingDatePOLISOCheck && !sailingDateCheck) {
				            	invoiceGenerateRes.setSubmitDisableMode("HAPSAILINGDATEMISMATCH");
								invoiceGenerateRes.setCheckalt(true);
								invgen = false;
							}
				        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
				        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3")) || 
				        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
				        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
				        	
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            } 
				        }  if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
					        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
					        	
					            if(invoiceGenerateRes.getSubmitWoNo()==null){
//					            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//									invoiceGenerateRes.setCheckalt(true);
//									invgen = false;
					            }
					            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//					            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//									invoiceGenerateRes.setCheckalt(true);
//									invgen = false;
					            } 
					        }
//				        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//				        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//				        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//				        	
//				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//				            }
//				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
//				            } 
//				        } 
				        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
				            
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
				        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
				        		invoiceGenerateRes.setCheckalt(true);
				        		invgen = false;
				        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
				        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
				        	} else if(invoiceGenerateRes.getBlSector().equals(" ") || invoiceGenerateRes.getBlSector().equals("CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else {
				        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
				        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
				        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
				        				/////to allow direct quotation only for QAHMD ports with certain shipment terms
				                    } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
				        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
				                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
				        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
				                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
				        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
				                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
				                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
				                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
				                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
				                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
					                	/////to pick direct quotation for China to Germany & Vice versa/////////////
					                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
					                	/////to pick direct quotation for China to Germany & Vice versa/////////////
					                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
					                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
					                } else {
				                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
				                    	invoiceGenerateRes.setCheckalt(true);
				                    	invgen = false;
				                    }
				        		}
				        	}
				        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
				            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
				                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
				                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
				                	////////to allow galex sectors/////////////////////////////////
				                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
				                	   /////to allow direct quotation only for QAHMD ports with certain shipment terms
				                } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
			        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
			        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
				                	   /////to allow direct quotation only for VNSGN|VNITC ports with certain shipment terms
				                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
				                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
				                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
				                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
				                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
				                	/////to pick direct quotation for FPL subslot/////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for China to Germany & Vice versa/////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for China to Germany & Vice versa/////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
				                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
				                } else if((invoiceGenerateRes.getSpecial().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"))  
				                		&& invoiceGenerateRes.getSubmitQuotContainerType().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
				                	/////to pick direct quotation for T/S ON CUSTOMER ACCOUNT AND T/S CARGO special and quotation container type /////////////
				                } else {
				                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
				                    } else {
				                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
						        		invoiceGenerateRes.setCheckalt(true);
						        		invgen = false;
				                    }
				                }
				            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
				                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
				                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
				                    	invoiceGenerateRes.setCheckalt(true);
				                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
				                        invgen = false;
				                    }
				                } else {
				                	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
				                }

				            }
				        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
				        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
				                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
				                	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
				                } else {
				                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
				                    } else {
				                    	invoiceGenerateRes.setCheckalt(true);
				                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
				                        invgen = false;
				                    }
				                }

				            }
				        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
				        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
			                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
			                }
				        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
				        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
				        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(ningBoTHCCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(cntaoTHCCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(portsudanTHCCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(tankSurchargeCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("TANKSURCHARGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(entryexitSurchargeCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("ENTRYEXITSURCHARGE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(imco_IGThcCheck) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} 
						//Comment due to time delaying by Kishore
						/* if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
							Boolean checkHmmWOGrpInv = false;
							if(isIsoBased){
								checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
							}else{
								checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
							}
							if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
								invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
								invoiceGenerateRes.setCheckalt(true);
								invgen = false;							
							}else{
								List<Map<String, Object>> altrRows = jdbcTemplate
										.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
								for (Map row1 : altrRows) {
									if (row1.get("bl_no") != null) {
										InvoiceGenerationValue invGenVal= invoiceGenerateVal;
										invGenVal.setPol("");
										invGenVal.setPod("");
										InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
										if(rsBean != null && rsBean.getCheckalt()==true){
											invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
											invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
											invgen = false;	
											break;										
										}
									}
								}
							}
						}
						if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HAP") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
							Boolean checkHapWOGrpInv = false;
							if(isIsoBased){
								checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
							}else{
								checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
							}
							if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
								invoiceGenerateRes.setSubmitDisableMode("HAPGROUPCHECK");
								invoiceGenerateRes.setCheckalt(true);
								invgen = false;							
							}else{
								List<Map<String, Object>> altrRows = new ArrayList<>();
								if(invoiceGenerateRes.getBlSector().matches("SPM|STS")) {
									altrRows = jdbcTemplate
											.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
								}else {
									altrRows = jdbcTemplate
											.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));								
								}
								for (Map row1 : altrRows) {
									if (row1.get("bl_no") != null) {
										InvoiceGenerationValue invGenVal= invoiceGenerateVal;
										invGenVal.setPol("");
										invGenVal.setPod("");
										InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
										if(rsBean != null && rsBean.getCheckalt()==true){
											invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
											invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
											invgen = false;	
											break;										
										}
									}
								}
							}
						}
						if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
							Boolean checkHapWOGrpInv = false;
							if(isIsoBased){
								checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
							}else{
								checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
							}
							if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
								invoiceGenerateRes.setSubmitDisableMode("GSLINECHECK");
								invoiceGenerateRes.setCheckalt(true);
								invgen = false;							
							} else {
								List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(invoiceGenerateVal.getVoyageId(),
										invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitMlo(), invoiceGenerateRes.getSubmitWoNo()));

								for (Map row1 : altrRows) {
									if (row1.get("bl_no") != null) {
										InvoiceGenerationValue invGenVal = invoiceGenerateVal;
										invGenVal.setPol("");
										invGenVal.setPod("");
										InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"), quotPayer);
										if (rsBean.getCheckalt() == true) {
											invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
											invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
											invgen = false;
											break;
										}
									}
								}
							}
						}
						*/
						//Comment due to time delaying by Kishore
						
						String blPolISO = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_port_iso,new Object[]{ invoiceGenerateRes.getSubmitPol() },String.class);
						if (invgen && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && (blPolISO.matches("AEJEA|INNSA|INMUN|SAJED")  ) ) {
							Boolean checkOneOffGrpInv = false;
							if(isIsoBased){
								checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
							}else{
								System.out.println(invoiceGenerateRes.getSubmitQuotationNo() + invoiceGenerateRes.getSubmitBlno() + invoiceGenerateVal.getVoyageId() );
								checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
							}
							if(checkOneOffGrpInv!=null && checkOneOffGrpInv==false){
								invoiceGenerateRes.setSubmitDisableMode("ONEOFFGROUPCHECK");
								invoiceGenerateRes.setCheckalt(true);
								invgen = false;							
							}else {
								List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_ONEOFF(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno() ));
								for (Map row1 : altrRows) {
									if (row1.get("bl_no") != null) {
										InvoiceGenerationValue invGenVal= invoiceGenerateVal;
										invGenVal.setPol("");
										invGenVal.setPod("");
										InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
										if(rsBean != null && rsBean.getCheckalt()==true){
											invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
											invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
											invgen = false;	
											break;										
										}
									}
								}
							}
						} if (!"pass".equals(flexiWhiteSpirit) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(flexiBaseOil) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(flexiBitumen) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(flexiFurnaceOil) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (!"pass".equals(flexiGeneral) && invgen) {
							invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
							invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						} if(invgen) {
							invoiceGenerateRes.setSubmitDisableMode("No");
							invoiceGenerateRes.setCheckalt(false);
						}

					}
				}
				}
				} 
					 

			} catch (Exception e) {
				e.printStackTrace();
			}
			return invoiceGenerateRes;
		}
	
	public String getcompcodebysector(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcompanycode, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("sec_company_code").toString();
			}

		} catch (DataAccessException e) {
			////LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}
	
	private String getBillingTerms(String blNo) {
		String billingTerms = new String();
		try{
			List<Map<String, Object>> loadDetails;
			loadDetails = jdbcTemplate.queryForList("select  null_or_empty(billing_terms,'') as billingTerms from loading_summary where loading_id in ("
					 +"	select loading_no from bill_of_lading_hdr where bl_no=?)", blNo.toUpperCase());
		
			for (Map<String, Object> row1 : loadDetails) {
				billingTerms = (String) row1.get("billingTerms");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return billingTerms;
	}
	
	private String gettingSubSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.selectSubSlotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SUBSLOT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private String getInvoiceToPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String payer = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_INVOICE_TO_PAYER, blno);

			for (Map<String, Object> row : rows) {
				
				if (row.get("invoice_to") != null) {
				payer = row.get("invoice_to").toString();
				}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return payer;
	}	
	
	
	private String filteringQuery(InvoiceGenerationValue invoiceGenerateVal, String query, String subSlot, String invoiceToPayer,String quotPayer) {
		int whereappand = 0;
		try {

			if (invoiceGenerateVal.getSlot() != null && !invoiceGenerateVal.getSlot().isEmpty()) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				query = query + " and c.pol='" + invoiceGenerateVal.getPol() + "'";
			}

			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				query = query + " and c.pod='" + invoiceGenerateVal.getPod() + "'";
			}
			
			
			if ("C01027".equals(subSlot) 
					|| "C00913".equals(subSlot) 
					|| "C00925".equals(subSlot) 
					|| "C00186".equals(subSlot) 
					|| "C00306".equals(subSlot) 
					|| "C00286".equals(subSlot) 
					|| "C00312".equals(subSlot) 
					|| "C00952".equals(subSlot)
					|| "C01225".equals(subSlot)
					|| "C01349".equals(subSlot)
					|| "C02182".equals(subSlot)
					|| "C01565".equals(subSlot)
					|| "C02376".equals(subSlot)) {
				
				String payer = gettingSubSlotPayer(subSlot);
				
				int count=0;
				String tempPayer ="";
				 List<Map<String, Object>> drows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_Payer_COUNT, new Object[] {subSlot});
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("count")));
					}
					
					if( count > 0){
						 List<Map<String, Object>> drow = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_subslot_payer, new Object[] {subSlot});
						 for (Map row : drow) {
							 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("payer"))))){
								 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tempPayer))){
									 tempPayer =String.valueOf(row.get("payer"));
								 }else{
									 tempPayer +="','"+String.valueOf(row.get("payer"));
								 }
								// tempPayer =  String.valueOf(row.get("payer")).replaceAll(",", "','") ;
							 }
							
							} 
						 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(payer))){
							 payer= payer+tempPayer;
						 }else{
							 payer= tempPayer;
						 }
					}
				
				
				if ("C00286".equals(subSlot)){
					payer ="P02849";
				}else if ("C00186".equals(subSlot)){
					payer ="P02849";
				}else if ("C01027".equals(subSlot)){
					payer ="P02549";
				}
				else if ("C01349".equals(subSlot)){
				     payer ="P03680";
			    }
				
				if(payer == null){
					payer = "-";	
				}
				query = query + " and a.SHIPPER_ID in ('" +payer+ "')";
				
			}else if(!"".equals(invoiceToPayer) && invoiceToPayer != null){
			
				query = query + " and a.SHIPPER_ID='" +invoiceToPayer+ "'";
				
			}else{
				if(!quotPayer.equals("P00165")){
					if (quotPayer != null && !quotPayer.isEmpty()) {
						query = query + " and a.SHIPPER_ID='" +quotPayer+ "'";
					}
				}else{
					query = query + " and a.SHIPPER_ID !='P00165'";	
				}
				
			}

			query = query + " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";
//			System.out.println("Test ==> "+ query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}	
	
	private String filteringQueryold(InvoiceGenerationValue invoiceGenerateVal, String query, String subSlot, String invoiceToPayer,String quotPayer) {
		int whereappand = 0;
		try {

			if (invoiceGenerateVal.getSlot() != null && !invoiceGenerateVal.getSlot().isEmpty()) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				query = query + " and c.pol='" + invoiceGenerateVal.getPol() + "'";
			}

			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				query = query + " and c.pod='" + invoiceGenerateVal.getPod() + "'";
			}
			
			if ("C01027".equals(subSlot) 
					|| "C00913".equals(subSlot) 
					|| "C00925".equals(subSlot) 
					|| "C00186".equals(subSlot) 
					|| "C00306".equals(subSlot) 
					|| "C00286".equals(subSlot) 
					|| "C00312".equals(subSlot) 
					|| "C00952".equals(subSlot)
					|| "C01225".equals(subSlot)
					|| "C02182".equals(subSlot)
					|| "C01565".equals(subSlot)
					|| "C02376".equals(subSlot)) {
				
				String payer = gettingSubSlotPayer(subSlot);
				
				int count=0;
				String tempPayer ="";
				 List<Map<String, Object>> drows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_Payer_COUNT, new Object[] {subSlot});
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("count")));
					}
					
					if( count > 0){
						 List<Map<String, Object>> drow = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_subslot_payer, new Object[] {subSlot});
						 for (Map row : drow) {
							 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("payer"))))){
								 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tempPayer))){
									 tempPayer =String.valueOf(row.get("payer"));
								 }else{
									 tempPayer +="','"+String.valueOf(row.get("payer"));
								 }
								// tempPayer =  String.valueOf(row.get("payer")).replaceAll(",", "','") ;
							 }
							
							} 
						 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(payer))){
							 payer= payer+tempPayer;
						 }else{
							 payer= tempPayer;
						 }
					}
				
				
				if ("C00286".equals(subSlot)){
					payer ="P02849";
				}else if ("C00186".equals(subSlot)){
					payer ="P02849";
				}else if ("C01027".equals(subSlot)){
					payer ="P02549";
				}
//				else if ("C01225".equals(subSlot)){
//				     payer ="P03243";
//			    }
				
				if(payer == null){
					payer = "-";	
				}
				query = query + " and a.SHIPPER_ID in ('" +payer+ "')";
				
			}else if(!"".equals(invoiceToPayer) && invoiceToPayer != null){
			
				query = query + " and a.SHIPPER_ID='" +invoiceToPayer+ "'";
				
			}else{
				if(!quotPayer.equals("P00165")){
					query = query + " and a.SHIPPER_ID='" +quotPayer+ "'";
				}else{
					query = query + " and a.SHIPPER_ID !='P00165'";	
				}
				
			}

			query = query + " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";
//			System.out.println("Test ==> "+ query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}	
	
	private String gettingSubSlotPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.selectPayerCode, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("PAYER_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private ArrayList getMloSlotcodeValue(String blno) {
		ArrayList mlocodeslotlist = new ArrayList();
		List<Map<String, Object>> rows;
		List<Map<String, Object>> rows1;
		String mloname = null;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();

		try {
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));
			}
			rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows1) {

				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mlocodeslotlist;
	}
	
	
	private InvoiceGenerateResultBean getMloCodeShortName(String blno) {
		List<Map<String, Object>> rows;
		String mloname = null;
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();
		try {

			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setMlo(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortMlo(row.get("COMPANY_SHORT_NAME").toString());

			}
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setSetSlot(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortSlot(row.get("COMPANY_SHORT_NAME").toString());
			}

		} catch (Exception e) {
		}
		return invoiceRes;
	}
	
	
	private String getPayerPaymentCenter(String payer) {
		String paymentCountry = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPayerPaymentCenter, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}
	
	public String getPayerCurrency(String payer) {
		String currency = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getPayerCurrency, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						currency = String.valueOf(rowValues.get("payer_curr_code"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return currency;
	}
	

	private String getSlotCount(String blno) {
		String slotCount = "N";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GETSLOTCOUNT, new Object[] { blno });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						slotCount = String.valueOf(rowValues.get("FLAG"));
						
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return slotCount;
	}
	
	private String getPayerEmail(String payer) {
		String payerEmail = "";
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GETPAYERMAILID, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						payerEmail = String.valueOf(rowValues.get("PAYER_FINANCE_EMAIL"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return payerEmail;
	}
	
	private String CheckOFQtyandRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF; // "SC0001";

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());
				

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OF,
					quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, SURCHARGE_CODE_OF,
								quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					}	
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() <= 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() <= 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()<= 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() <= 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() <= 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() <= 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)							

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	
	private String CheckQtyRateRefer(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
			//String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_RF)) {
					r20 = Integer.parseInt(row.get("R20").toString());
					r40 = Integer.parseInt(row.get("R40").toString());
				
					ri20 = Integer.parseInt(row.get("RI20").toString());
					ri40 = Integer.parseInt(row.get("RI40").toString());
				}

				if (surcode.equals(SURCHARGE_CODE_OOG) || surcode.equals(SURCHARGE_CODE_OOG_THC)) {
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				}


				if (r20 > 0 || r40 > 0 || ri20 > 0 || ri40 > 0 || oog20 > 0 || oog40 > 0) {
					
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}
							}else{
								rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);	
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					if (mapObj.isEmpty()) {
						flag = blno;
					} else {

						if ((r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
								|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
								
								|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
							    || (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							   
							    || ((oog20 > 0 ||  oog40 > 0) && Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0)) {

							flag = blno;
						} else {
							flag = "pass";
						}
						
						
						if(surcode.equals(SURCHARGE_CODE_OOG_THC)) {
							
							if ((oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
						     || (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)) {

								flag = blno;
							} else {
								flag = "pass";
							}	
							
						}

					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String getOOGSlotValue(String blno) {
		String OOGSlotVal = null;

		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.oogslotclassquery, blno);
			for (Map<String, Object> row : rows) {
				OOGSlotVal = row.get("OOG_SLOT_LOSS").toString();
			}
		} catch (Exception e) {
		}

		return OOGSlotVal;
	}
	
	private float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount,boolean isIsoBased ) {
		float rate = 0;

		try {
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRateSector_Iso, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);				
				}	
			}else{
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);	
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getLumpSumRate_ISO, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);				
				}
			}
			

			for (Map<String, Object> row : rows) {
				if(row.get("lumpsum") != null){
				rate = Float.parseFloat(row.get("lumpsum").toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}
	
	private String CheckBreakBulk(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int totCont = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerTEUS, blno);

			for (Map<String, Object> row : rows) {

				totCont = Integer.parseInt(row.get("no_of_teus").toString());

				if (totCont > 0) {

					lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, totCont,isIsoBased);

				}

				if (totCont > 0 && lumpsumRate>0) {

					flag = "pass";
				} else {
					flag = blno;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}	
	
	
	private String CheckRaceCargo(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
			 
			//code added - 09- 
			
			String sailing_date = "", voyage = "", chkloading = "";
			List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", blno);
			for (Map<String, Object> row : rowsda) {
				sailing_date = String.valueOf(row.get("sailingDt"));
				voyage = String.valueOf(row.get("voyage"));
				chkloading = String.valueOf(row.get("loadingId"));
			}
			String company = getcompcodebysector(voyage) ;
			
			SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
			Date sdate = sdf.parse(sailing_date);
			Date date = sdf.parse("15-06-2017");
			
			Integer chkSailDate = 0;
			List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", chkloading);
			for (Map<String, Object> row : rowsCount) {
				chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
			}
			
			
			
			
			String special="";
		/*	List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					special = String.valueOf(row.get("SPECIAL"));
			 
				}

			 
					
				}*/
			int count=0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_VOYAGE_DATA, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					count = Integer.parseInt(String.valueOf(row.get("countdata")));
			 
				} 
					
				}
			float weight=gettingSlotMessage(blno);

//			if (!quotno.contains("QT") && (pol.equals("INMAA") || pol.equals("INKAT") || pol.equals("INVTZ") || pol.equals("INKRI")) &&
//					(pod.equals("OMSOH") || pod.equals("SAGT") || pod.equals("JCT") || pod.equals("CICT")
//							 || pod.equals("AEJE1") || pod.equals("AEJE2") || pod.equals("AEJE3")) && count>0 && weight>0)
//					
//				 {				
//					
//					
//					
//					HashMap mapObj = new HashMap();
//					List<Map<String, Object>> rows1 = null;
//							
//							if(sectorFlag){
//							
//								rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
//							quotno, pol, pod, surcode,blSector, quotno,surcode);
//								
//							}else{
//								rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
//										quotno, pol, pod, surcode,quotno,surcode);	
//							}
//
//					for (Map<String, Object> row2 : rows1) {
//
//						mapObj.put("D20", row2.get("D20").toString());
//						mapObj.put("D40", row2.get("D40").toString());
//
//					}
//
//					
//						if (mapObj.isEmpty()) {
//							flag = blno;
//						} else {
//							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
//	
//								flag = blno;
//							} else {
//								flag = "pass";
//							}		
//						}
//					
//				}
			 if(!quotno.contains("QT") && (( pod.equals("INMAA")) && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0) && chkSailDate>0){
					 //|| pol.equals("INMAA") 
				HashMap mapObj = new HashMap();
				List<Map<String, Object>> rows1 = null;
						if(sectorFlag){
							rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
						}else{
							rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
									quotno, pol, pod, surcode,quotno,surcode);	
						}
				for (Map<String, Object> row2 : rows1) {
					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
				}
				
				if (mapObj.isEmpty()) {
					flag = blno+ ".";
				} else {
					if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
						flag = blno+ ".";
					} else {
						//
						/*if(pod.equals("INMAA") && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0 && sdate.after(date)){
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
								flag = blno + ".";
							}else{
								flag = "pass";
							}
						}else{
							flag = "pass";
						}*/
						
						flag = "pass";
					}		
				}
			}

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private Float gettingSlotMessage(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
		//	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT1, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}
	
	private Float gettingSlotMessageINMAA(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT_INMAA, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_CONTAINER_WEIGHT1_INMAA, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}	
	
	private String checkHalfHeight(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;
			
			HashMap mapObj = new HashMap();
			List<Map<String, Object>> rows1 = null;
					
					if(sectorFlag){
					
						rows1 =	jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
					quotno, pol, pod, surcode,blSector, quotno,surcode);
						if( (rows1==null || rows1.size()==0) && isIsoBased){
							rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
									quotno, pol, pod, surcode,blSector, quotno,surcode);
						}
					}else{
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);	
						if( (rows1==null || rows1.size()==0) && isIsoBased){
							rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
									quotno, pol, pod, surcode,quotno,surcode);
						}
					}

					
			for (Map<String, Object> row2 : rows1) {

				mapObj.put("D20", row2.get("D20").toString());
				mapObj.put("D40", row2.get("D40").toString());

			}

			
				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {

						flag = blno;
					} else {
						flag = "pass";
					}		
				}
			
	 

 

} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}			
	
	
	
	private String CheckUMQTHCRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
																				

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

			/*if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 ){//////checking for PHC SURCHARGE only for laden containers///////////
				 flag = "pass";
			}
			*/
			if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 && (pol.matches("AEJE1|AEJE2|AEJE3") || pod.matches("AEJE1|AEJE2|AEJE3") )){//////checking for PHC SURCHARGE only for laden containers for JAL to UMQ and vv///////////
				 flag = "pass";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	/////////////// For IPA Surcharge even if the laden rate is zero, system
	/////////////// will allow to generate invoice -- based on the mail GQT43880
	/////////////// - NIL IPA FOR LADEN UNITS NOT RELFECTING (mail Sub) as per
	/////////////// Sujatha's request discussed with Gopi on 29-06-2024
	/////////////// ///////////////
	private String CheckMT_IPARateNew(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag, String surcode, boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";

		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector, quotno,
							surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector,
								quotno, surcode);
					}
				} else {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {

					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

				// if((surcode.equalsIgnoreCase("SC0074") && ((m20 > 0 &&
				// Double.valueOf((mapObj.get("M20").toString())).intValue() ==
				// 0)
				// || (m40 > 0 &&
				// Double.valueOf((mapObj.get("M40").toString())).intValue() ==
				// 0)
				// || (m45 > 0 &&
				// Double.valueOf((mapObj.get("M45").toString())).intValue()==
				// 0)))){
				// flag = blno;
				// }else {
				// flag = "pass";
				// }

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckFlexiRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int flexi_20 = 0;
			int flexi_40 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				flexi_20 = Integer.parseInt(row.get("FLEXI_20").toString());
				flexi_40 = Integer.parseInt(row.get("FLEXI_40").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ( (flexi_20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (flexi_40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String checkIMCOTHCRateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				
				
				
			}
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	private ArrayList getDI20DI40(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";
				
				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();
				
				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
				
				vallist.add(row.get("DI20").toString());
				vallist.add(row.get("DI40").toString());
				vallist.add(row.get("mi20").toString());
				vallist.add(row.get("mi40").toString());
				vallist.add(row.get("FLEXI_20").toString());

				vallist.add(remarks);
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("FLEXI_40").toString());
				
				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());
				
				vallist.add(special);
				
				vallist.add(row.get("OOGI20").toString());
				vallist.add(row.get("OOGI40").toString());
				
				vallist.add(row.get("ODO20").toString());
				vallist.add(row.get("ODO40").toString());
				
				vallist.add(row.get("DI45").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}
	
	private String checkSlotssfAvail(String blno) {
		ResultSet rs = null;
		String flag = "GREEN";
		try {

			//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.checkSlotssfAvail, blno);

			for (Map<String, Object> row : rows) {
				flag = row.get("SLOT_CODE").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	
	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));

				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
			}

		}
		return objLoadingSummaryBean;

	}	
	
	
	private String checkOTFRRate(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR; 
		

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;


			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());


				HashMap mapObj = new HashMap();
				
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector, quotno,SURCHARGE_CODE_OT_FR);
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OT_FR,
					quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, SURCHARGE_CODE_OT_FR, quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);	
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String checkIMCOFlexiRateNew(InvoiceGenerateResultBean invoiceGenVal) {


		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		
		//JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}
			


			if (flexi20 > 0 && !"no".equals(flag)) {
				
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
				
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco20Sector,
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI,invoiceGenVal.getBlSector());
				
				}else{
					
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco20New,
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
							invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);		
					
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if (flexi40 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco40Sector,
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI,invoiceGenVal.getBlSector());
				}else{
					
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getflexiImco40New,
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),
							invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_FLEXI);	
					
				}

				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	private String CheckMTRate(String quotno, String blno, String pol, String pod,String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				if ((m20 + m40 +m45) > 0 ) {
				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0 )&& isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0 )&& isIsoBased){
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}
			}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String getSlotStatusView(LoadingSummaryContainerBean objLoadingSummaryBean) {
		boolean flag = false, isMultiStack = false;
		String woStackCount = "", recordCount = "";
		int count = 0, woCount = 0, countStack = 0;
		String stack = "", defaultFlag = "Red";
		List<Map<String, Object>> countValues = null;
		List<Map<String, Object>> stackcountValues = null;
		String query1 = "", query5 = "";
		try {

			recordCount = "select count(*) as count,l.pol,l.pod,l.fpod,l.mlo,l.port_sequence, "
					+ " l.slot_code from loading_summary l inner join loading_summary b on l.voyage_id = b.voyage_id "
					+ " and l.pol = b.pol and l.port_sequence = b.port_sequence and l.pod = b.pod ";

			if (!objLoadingSummaryBean.getFpod().equals("-")) {
				recordCount = recordCount + " and l.fpod = b.fpod ";
			} else {
				recordCount = recordCount + " and l.fpod is null ";
			}

			woStackCount = recordCount;

			if (!objLoadingSummaryBean.getStack().equals("-")) {
				recordCount = recordCount + " and l.STACK_TYPE = b.STACK_TYPE ";
			}else{
				recordCount = recordCount + " and (l.STACK_TYPE is null or l.STACK_TYPE ='') ";
			}

			recordCount = recordCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			woStackCount = woStackCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			countValues = jdbcTemplate.queryForList(recordCount);
			for (Map<String, Object> rowValue : countValues) {
				count = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}
			stackcountValues = jdbcTemplate.queryForList(woStackCount);
			for (Map<String, Object> rowValue : stackcountValues) {
				woCount = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}

			if (objLoadingSummaryBean.getStack() != null && 
					!objLoadingSummaryBean.getStack().equals("-")) {
				/*if (objLoadingSummaryBean.getStack().contains(",")) {
					isMultiStack = true;
					//stack = objLoadingSummaryBean.getStack().trim().replaceAll(",", "','").replaceAll("\\s", "");
				}*/
				stack = objLoadingSummaryBean.getStack().trim();

				/*String queryStack = "SELECT SUM(coalesce(B.D20,0)+ coalesce(B.D40,0)+ " + " coalesce(B.M20,0) + coalesce(B.M40,0)+ " + " coalesce(B.R20,0)+ coalesce(B.R40,0)+ "
						+ " coalesce(B.OOG20,0)+ coalesce(B.OOG40,0)+ " + " coalesce(B.RI20,0)+  coalesce(B.RI40,0)+ " + " coalesce(B.DI20,0)+ coalesce(B.DI40,0)) as TOT "
						+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN VW_SLOT_INV_FLS_COMPARE B "
						+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
						+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
						+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
						+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " + " and B.STACK_TYPE in ('" + stack
						+ "') where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
						+ "' )";

				countStack = jdbcTemplate.queryForInt(queryStack);*/
			}

			// if (isMultiStack) {
			/**
			 * If Multi Stack is True and Count Stack greater Than Zero!
			 */
			/*query1 = " SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40, " + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, "
					+ " B.S_RI20,B.S_RI40, " + " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, "
					+ " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, " + " sum(B.M20) as S_M20, sum(B.M40) as S_M40, "
					+ " sum(B.R20) as S_R20, sum(B.R40) as S_R40, " + " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, "
					+ " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, " + " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			*//**
			 * If Multi Stack is True and defaultFlag is Red
			 *//*

			query5 = " SELECT A.D20, A.D40, A.M20, A.M40, A.R20, A.R40,  A.OOG20, A.OOG40,  A.RI20, A.RI40, " + " A.DI20, A.DI40, "
					+ " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, " + " B.S_RI20,B.S_RI40, "
					+ " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, " + " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, "
					+ " sum(B.M20) as S_M20, sum(B.M40) as S_M40, " + " sum(B.R20) as S_R20, sum(B.R40) as S_R40, "
					+ " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, " + " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, "
					+ " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') and A.BL_NO = B.BL_NO "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			// }
			String query = "SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40," + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " coalesce(B.D20,0) as S_D20, coalesce(B.D40,0) as S_D40, " + " coalesce(B.M20,0) as S_M20, coalesce(B.M40,0) as S_M40, "
					+ " coalesce(B.R20,0) as S_R20, coalesce(B.R40,0) as S_R40, " + " coalesce(B.OOG20,0) as S_OOG20, coalesce(B.OOG40,0) as S_OOG40, "
					+ " coalesce(B.RI20,0) as S_RI20,  coalesce(B.RI40,0) as S_RI40, " + " coalesce(B.DI20,0) as S_DI20, coalesce(B.DI40,0) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) ";

			String query2 = query;
			query2 = query2 + " and A.BL_NO = B.BL_NO  where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
					+ objLoadingSummaryBean.getLoadingId() + "' )";

			if (stack != null && !stack.equals("") && !isMultiStack) {
				query = query + " and B.STACK_TYPE = '" + stack + "' ";
			}else{
				query = query + " and (B.STACK_TYPE is null or B.STACK_TYPE ='') ";	
			}

			if ((count > 1 && countStack == 0) || (stack != null && !stack.equals("") && countStack == 0 && woCount > 1)) {
				query = query + " and A.BL_NO = B.BL_NO ";
			}

			query = query + " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
					+ "' )";*/

			/*if (defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query2,objLoadingSummaryBean.getLoadingId());
			}

			if (isMultiStack && defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query5,objLoadingSummaryBean.getLoadingId());
			}*/

			if (!stack.isEmpty()) {
				defaultFlag = getSlotStatusFlag(stack,objLoadingSummaryBean.getLoadingId());
			} else {
				defaultFlag = getSlotStatusFlag("",objLoadingSummaryBean.getLoadingId());
			}

			if (defaultFlag.equalsIgnoreCase("Red")) {
				defaultFlag = "RED";
			} else {
				defaultFlag = "GREEN";
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return defaultFlag;
	}
	
	
	private String getSlotStatusFlag(String slot,String loadingId) {
		String defaultFlag = "Red";
		if(slot!=null && !slot.isEmpty()){
			slot = slot.replaceAll(",+\\s", ",");
		}
		int lri20 = 0;
		int lri40 = 0;
		int ld20 = 0;
		int ld40 = 0;
		int ldi20 = 0;
		int ldi40 = 0;
		int lmi20 = 0;
		int lmi40 = 0;
		int lr20 = 0;
		int lr40 = 0;
		int loog20 = 0;
		int loog40 = 0;
		int lm20 = 0;
		int lm40 = 0;
		double lweight=0;
		
		int lim5120 = 0;
		int lim5140 = 0;
		int lflexi20 = 0;
		int lflexi40 = 0;

		int sri20 = 0;
		int sri40 = 0;
		int sd20 = 0;
		int sd40 = 0;
		int sdi20 = 0;
		int sdi40 = 0;
		int smi20 = 0;
		int smi40 = 0;
		int sr20 = 0;
		int sr40 = 0;
		int soog20 = 0;
		int soog40 = 0;
		int sm20 = 0;
		int sm40 = 0;
		
		int sim5120 = 0;
		int sim5140 = 0;
		int sflexi20 = 0;
		int sflexi40 = 0;
		double sweight = 0;

		int vri20 = 0;
		int vri40 = 0;
		int vd20 = 0;
		int vd40 = 0;
		int vdi20 = 0;
		int vdi40 = 0;
		int vmi20 = 0;
		int vmi40 = 0;
		int vr20 = 0;
		int vr40 = 0;
		int voog20 = 0;
		int voog40 = 0;
		int vm20 = 0;
		int vm40 = 0;
		
		int vim5120 = 0;
		int vim5140 = 0;
		int vflexi20 = 0;
		int vflexi40 = 0;
		double vweight = 0;
		
		String special="";
		String query="";
		List<Map<String, Object>> rows=new ArrayList<>();
		try {
			///////weight based variance checked only for slot swap and dead freight activity type voyages/////
			String voyageActivity = getVoyageActivity(loadingId);
			////////////////
			
			try{
				special=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_SPECIAL,new Object[]{loadingId},String.class);
			}catch(EmptyResultDataAccessException e){
				
			}
			int blCount = jdbcTemplate.queryForInt(InvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
			if(!slot.isEmpty()){
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT,new Object[]{loadingId,slot});	
				}
			}else{
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT,new Object[]{loadingId});	
				}
			}
			
			if (rows.size() == 1) {
				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
						+ " where null_or_empty(status)=false and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
				if(isInvoicedSlotMsg==false){
				for (Map<String, Object> rowsToItearte : rows) {


					lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
					lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

					lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
					lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

					loog20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
					loog40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
					
					ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
					ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
					
					/*if(CommonUtil.returnEmptyForNull(special).equalsIgnoreCase("Nil Slot Loss")){
						ld20+=loog20;
						ld40+=loog40;
						loog20=0;
						loog40=0;
					}*/

					lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
					lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

					ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
					ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
					
					lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
					lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
					lweight = Double.parseDouble(String.valueOf(rowsToItearte.get("weight")));
					
					lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
					lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
					lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
					lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
					

					sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
					sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

					sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
					sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

					sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
					sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

					soog20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
					soog40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

					sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
					sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

					sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
					sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
					
					smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
					smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));					
					
					sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
					sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
					sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
					sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
					sweight = Double.parseDouble(String.valueOf(rowsToItearte.get("s_weight")));

					vd20 = ld20 - sd20;
					vd40 = ld40 - sd40;
					vdi20 = ldi20 - sdi20;
					vdi40 = ldi40 - sdi40;
					
					vmi20 = lmi20 - smi20;
					vmi40 = lmi40 - smi40;
					
					vr20 = lr20 - sr20;
					vr40 = lr40 - sr40;
					voog20 = loog20 - soog20;
					voog40 = loog40 - soog40;
					vm20 = lm20 - sm20;
					vm40 = lm40 - sm40;
					vri20 = lri20 - sri20;
					vri40 = lri40 - sri40;
					
					vim5120 = lim5120 - sim5120;
					vim5140 = lim5140 - sim5140;
					vflexi20 = lflexi20 - sflexi20;
					vflexi40 = lflexi40 - sflexi40;
					if(voyageActivity.toUpperCase().matches("A0004|A0009")){
						vweight = lweight - sweight;
					}else{
						vweight = 0.0;
					}
					

					if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || voog20 != 0 || voog40 != 0 || vm20 != 0
							|| vm40 != 0 || vri20 != 0 || vri40 != 0
							|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || !(vweight>-2 && vweight<2) ) {

						defaultFlag = "Red";

					} else {

						defaultFlag = "GREEN";
					}
				}
				}
			}
			if (rows.size() > 1) {
				defaultFlag = "Red";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return defaultFlag;
	}
	
	
	private String checkIMCORateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;

		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG20")){
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				//}
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG40")){
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				//}
				
				
				
			}
			
		   String sQuot="";
		   sQuot = invoiceGenVal.getSubmitQuotationNo().substring(0, 2);
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateSectorTrans_iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}						
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM20RateTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}						
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}						
					}
					
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}	
				}

				
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}	
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateSectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}	
					}
				}else{
					
					
					if (!sQuot.equalsIgnoreCase("QT")) {
						
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoM40RateTrans_Iso , invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}			
		
	
	private String checkIMCO51RateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;


		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}
			
			if (im20 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){

				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}
				}
				
			
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if (im40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
				rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}	
				}
				
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 


			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}	
	
private InvoiceGenerateResultBean getMessage(InvoiceGenerateResultBean bean, String voyage) {

try {

	boolean opsPendingFlag = false;
	boolean ops_csrPendingFlag = false;
	boolean pricePendingFlag = false;
	boolean billingPendingFlag = false;
	boolean creditControlPendingFlag = false;
	
	String msg = ""; 
	
    String jebelPorts = "AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH";
    String UMQSARPorts = "IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST";
   
    String firstbl = CommonUtil.returnEmptyForNull(bean.getSubmitHidBlno());
    String firstWo = CommonUtil.returnEmptyForNull(bean.getSubmitWoNo());
    String customerHap = CommonUtil.returnEmptyForNull(bean.getSubmitShortMlo());


    String exrate = CommonUtil.returnEmptyForNull(bean.getSubmitex_rate());
    if (exrate == null || exrate.equals("")) {
    	msg = msg + "No Exchange Rate defined for this Sailing Date. ";
    	billingPendingFlag = true;
    }

    String service = CommonUtil.returnEmptyForNull(bean.getService());
    String customer = CommonUtil.returnEmptyForNull(bean.getSubmitShortMlo());
    String payer = CommonUtil.returnEmptyForNull(bean.getSubmitShortPayer());
    String quotNo = CommonUtil.returnEmptyForNull(bean.getSubmitQuotationNo());
    String quotType = CommonUtil.returnEmptyForNull(bean.getQuotType());
    String quotVoyage = CommonUtil.returnEmptyForNull(bean.getQuotVoyage());
    String billingTerms = CommonUtil.returnEmptyForNull(bean.getSubmitBillingTerms());
    String special = CommonUtil.returnEmptyForNull(bean.getSpecial());
    String quotShip = CommonUtil.returnEmptyForNull(bean.getQuotShip());
    String bookShip = CommonUtil.returnEmptyForNull(bean.getBookShip());
    String trans = CommonUtil.returnEmptyForNull(bean.getSubmitTranshipment());
    String flsRemark = CommonUtil.returnEmptyForNull(bean.getSubmitFLSRemarks());
    String subSlot = CommonUtil.returnEmptyForNull(bean.getSubmitSubSlot());
    String payerEmail = CommonUtil.returnEmptyForNull(bean.getPayerEmail());
    String hub = CommonUtil.returnEmptyForNull(bean.getCompany());
    String slotAvail = CommonUtil.returnEmptyForNull(bean.getSlotAvail());

    String flsVoyage = voyage;
    
    String flsPot = CommonUtil.returnEmptyForNull(bean.getFlsPot());
    String flsPod = CommonUtil.returnEmptyForNull(bean.getFlsPod());
    String flsFpod = CommonUtil.returnEmptyForNull(bean.getSubmitPod());

    String quotPot = CommonUtil.returnEmptyForNull(bean.getQuotPot());
    String bboLoading = CommonUtil.returnEmptyForNull(bean.getBboLoading());

   // String pattVoyage = new RegExp(flsVoyage)();
    boolean resultVoyage = false;
    if(flsVoyage.equalsIgnoreCase(quotVoyage.toUpperCase())){
    	resultVoyage = true;	
    }
    
    String quotPrmoc = CommonUtil.returnEmptyForNull(bean.getQuotPrmoc());
    String stackType = CommonUtil.returnEmptyForNull(bean.getStackType());


    if (payerEmail.equalsIgnoreCase("N")) {

        msg = msg + "Payer " + payer + " not having email ids to send mail, Please update the same. ";
        pricePendingFlag = true;

    }
    
    if (service != null && !service.isEmpty() && bean.getBlSector() != null && !bean.getBlSector().isEmpty()) {
		if (!bean.getBlSector().equals(service)) {
			if (bean.getSubmitQuotationNo().indexOf("QT") == -1) {
				msg = msg + "FLS and Quotation services does not match. ";
				pricePendingFlag = true;
			} else {

			}
		}
	}
    
    if (quotType.toUpperCase().equals("PROVISIONAL")) {

        msg = msg + "Can't select Provisional Quotation for invoicing. ";
        pricePendingFlag = true;   

    }
    
    if(special.equals("PRMOC") || stackType.equals("PRMOC")){
        if(!quotPrmoc.equals("Y") && !subSlot.equals("IWS")){
            msg = msg + "Please select PRMOC Quotation for this BL. ";
            pricePendingFlag = true;
        }
    }else if (quotPrmoc.equals("Y")){
        if((!special.equals("PRMOC") && !stackType.equals("PRMOC"))){
            msg = msg + "PRMOC Quotation cannot be selected for this BL. ";
            pricePendingFlag = true;
        }
    }

    if(special.equals("MUNTAJAT CARGO / Q TERMINAL") || billingTerms.equalsIgnoreCase("MUNTAJAT")){
        if (!bean.getSubmitQuotContainerType().toUpperCase().equals("MUNTAJAT CARGO") ) {
            msg = msg + "Please select the Quotation with Type MUNTAJAT CARGO / Q TERMINAL. ";
            pricePendingFlag = true;
        }
    }
    
   /* if(special!=null && special.toUpperCase().equals("MUNTAJAT CARGO / Q TERMINAL") ){
        if (special!=null && !bean.getSubmitQuotContainerType().toUpperCase().equals("MUNTAJAT CARGO / Q TERMINAL") ) {
            msg = msg + "Please select the Quotation with Type MUNTAJAT CARGO / Q TERMINAL. ";
            pricePendingFlag = true;
        } 
    }*/
    
    if(bean.getSubmitQuotContainerType()!=null && bean.getSubmitQuotContainerType().toUpperCase().equals("MUNTAJAT CARGO") ){
        if (special!=null && (!special.toUpperCase().equals("MUNTAJAT CARGO / Q TERMINAL") && !billingTerms.toUpperCase().equals("MUNTAJAT CARGO / Q TERMINAL"))) {
            msg = msg + "MUNTAJAT CARGO / Q TERMINAL Quotation can be invoiced only for MUNTAJAT CARGO / Q TERMINAL Loadings. ";
            pricePendingFlag = true;
        } 
    }
    
    if (special.equalsIgnoreCase("One-Off Rate") || billingTerms.equalsIgnoreCase("One-Off Rate")) {

        if (quotType.toUpperCase().equals("ONEOFF") && resultVoyage) {

        } else if (quotType.toUpperCase().equals("ONEOFF") && !resultVoyage) {

            if (quotVoyage.equals("")) {
                quotVoyage = "EMPTY";
            }

            msg = msg + "FLS voyage : " + flsVoyage + " and One-Off Quotation voyage: " + quotVoyage + ". ";
            pricePendingFlag = true;

        } else {

            msg = msg + "Please select One-Off Quotation. ";
            pricePendingFlag = true;
        }

    }

    if (special != null && (special.toUpperCase().equals("SPECIAL RATE") || billingTerms.equalsIgnoreCase("SPECIAL RATE"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("SPECIAL RATE") && !bean.getSubmitQuotContainerTypeBilling().toUpperCase().equals("SPECIAL RATE")) {
			msg = msg + "Please select the Quotation with Type SPECIAL RATE. ";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && (bean.getSubmitQuotContainerType().toUpperCase().equals("SPECIAL RATE") || bean.getSubmitQuotContainerTypeBilling().toUpperCase().equals("SPECIAL RATE"))) {
		if (!special.toUpperCase().equals("SPECIAL RATE") && !billingTerms.equalsIgnoreCase("SPECIAL RATE")) {
			msg = msg + "SPECIAL RATE Quotation can be invoiced only for SPECIAL RATE Loadings. ";
			pricePendingFlag = true;
		}
	}
    
    if(bean.getSubmitQuotContainerType()!=null && bean.getSubmitQuotContainerType().toUpperCase().equals("SPECIAL RATE") ){
        if (!special.toUpperCase().equals("SPECIAL RATE") && !billingTerms.equalsIgnoreCase("SPECIAL RATE")) {
            msg = msg + "SPECIAL RATE Quotation can be invoiced only for SPECIAL RATE Loadings. ";
            pricePendingFlag = true;
        } 
    }
    

    if (special != null && (special.toUpperCase().equals("T/S") || billingTerms.equalsIgnoreCase("T/S"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("T/S") && !bean.getSubmitQuotContainerTypeBilling().toUpperCase().equals("T/S")) {
			msg = msg + "Please select the Quotation with Type T/S!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && (bean.getSubmitQuotContainerType().toUpperCase().equals("T/S") || bean.getSubmitQuotContainerTypeBilling().toUpperCase().equals("T/S"))) {
		if (!special.toUpperCase().equals("T/S") && !billingTerms.toUpperCase().equals("T/S")) {
			msg = msg + "T/S Quotation can be invoiced only for T/S Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("CAR") || billingTerms.equalsIgnoreCase("CAR"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("CARQUOTE")) {
			msg = msg + "Please select the Quotation with Type CAR!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("CARQUOTE")) {
		if (!special.toUpperCase().equals("CAR")) {
			msg = msg + "CAR Quotation can be invoiced only for CAR Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("T/S REEFER")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("T/S REEFER")) {
			msg = msg + "Please select the Quotation with Type T/S REEFER. ";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("T/S REEFER")) {
		if (!special.toUpperCase().equals("T/S REEFER")) {
			msg = msg + "T/S REEFER Quotation can be invoiced only for T/S REEFER Loadings. ";
			pricePendingFlag = true;
		}
	}
	if (special != null && special.toUpperCase().equals("OOG SPECIAL")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("OOG SPECIAL")) {
			msg = msg + "Please select the Quotation with Type OOG SPECIAL.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("OOG SPECIAL")) {
		if (!special.toUpperCase().equals("OOG SPECIAL")) {
			msg = msg + "OOG SPECIAL Quotation can be invoiced only for OOG SPECIAL Loadings. ";
			pricePendingFlag = true;
		}
	}
	if (special != null && (special.toUpperCase().equals("GWADAR") || billingTerms.equalsIgnoreCase("GWADAR"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("GWADAR")) {
			msg = msg + "Please select the Quotation with Type GWADAR.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("GWADAR")) {
		if (!special.toUpperCase().equals("GWADAR") && !billingTerms.equalsIgnoreCase("GWADAR")) {
			msg = msg + "GWADAR Quotation can be invoiced only for GWADAR Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("JV TBL") || billingTerms.equalsIgnoreCase("JV TBL"))) {
		if (!bean.getSubmitQuotContainerTypeBilling().toUpperCase().equals("JV TBL")) {
			msg = msg + "Please select the Quotation with Type JV TBL.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerTypeBilling() != null && bean.getSubmitQuotContainerTypeBilling().toUpperCase().equals("JV TBL")) {
		if (!special.toUpperCase().equals("JV TBL") && !billingTerms.equalsIgnoreCase("JV TBL")) {
			msg = msg + "JV TBL Quotation can be invoiced only for JV TBL Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("BITUTAINER")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("BITUTAINER")) {
			msg = msg + "Please select the Quotation with Type BITUTAINER.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("BITUTAINER")) {
		if (!special.toUpperCase().equals("BITUTAINER")) {
			msg = msg + "BITUTAINER Quotation can be invoiced only for BITUTAINER Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("BOROUGE")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("BOROUGE")) {
			msg = msg + "Please select the Quotation with Type BOROUGE.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("BOROUGE")) {
		if (!special.toUpperCase().equals("BOROUGE")) {
			msg = msg + "BOROUGE Quotation can be invoiced only for BOROUGE Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("IKEA BIZ")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("IKEA BIZ")) {
			msg = msg + "Please select the Quotation with Type IKEA BIZ.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("IKEA BIZ")) {
		if (!special.toUpperCase().equals("IKEA BIZ")) {
			msg = msg + "IKEA BIZ Quotation can be invoiced only for IKEA BIZ Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("T/S REEFER AND IMCO")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("T/S REEFER AND IMCO")) {
			msg = msg + "Please select the Quotation with Type T/S REEFER AND IMCO.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("T/S REEFER AND IMCO")) {
		if (!special.toUpperCase().equals("T/S REEFER AND IMCO")) {
			msg = msg + "T/S REEFER AND IMCO Quotation can be invoiced only for T/S REEFER AND IMCO Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("PALLET WIDE")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("PALLET WIDE")) {
			msg = msg + "Please select the Quotation with Type PALLET WIDE.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("PALLET WIDE")) {
		if (!special.toUpperCase().equals("PALLET WIDE")) {
			msg = msg + "PALLET WIDE Quotation can be invoiced only for PALLET WIDE Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && special.toUpperCase().equals("QATALUM CARGO")) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("QATALUM CARGO")) {
			msg = msg + "Please select the Quotation with Type QATALUM CARGO.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("QATALUM CARGO")) {
		if (!special.toUpperCase().equals("QATALUM CARGO")) {
			msg = msg + "QATALUM CARGO Quotation can be invoiced only for QATALUM CARGO Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("WET BLUE SHIPMENTS") || billingTerms.equalsIgnoreCase("WET BLUE SHIPMENTS"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("WET BLUE SHIPMENTS")) {
			msg = msg + "Please select the Quotation with Type WET BLUE SHIPMENTS.";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("WET BLUE SHIPMENTS")) {
		if (!special.toUpperCase().equals("WET BLUE SHIPMENTS") && !billingTerms.equalsIgnoreCase("WET BLUE SHIPMENTS")) {
			msg = msg + "WET BLUE SHIPMENTS Quotation can be invoiced only for WET BLUE SHIPMENTS Loadings. ";
			pricePendingFlag = true;
		}
	}
	if (special != null && (special.toUpperCase().equals("LPG TANKS") || billingTerms.equalsIgnoreCase("LPG TANKS"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("LPG TANKS")) {
			msg = msg + "Please select the Quotation with Type LPG TANKS!";
			pricePendingFlag = true;
		}
	}
	  if( ( (bean.getSpecial().equalsIgnoreCase("REEFER+OOG")  && (!bean.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
			msg = msg + "REEFER+OOG Quotation can be invoiced only for REEFER+OOG Loadings. ";
			pricePendingFlag = true;
      }  if(  ( ( ( !bean.getSpecial().equalsIgnoreCase("REEFER+OOG"))  && (bean.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
      	msg = msg + "REEFER+OOG Quotation can be invoiced only for REEFER+OOG Loadings. ";
			pricePendingFlag = true;
      } if( ( (bean.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE")  && (!bean.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
			msg = msg + "REEFER SPECIAL RATE Quotation can be invoiced only for REEFER SPECIAL RATE Loadings. ";
			pricePendingFlag = true;
      }  if(  ( ( ( !bean.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE"))  && (bean.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
      	msg = msg + "REEFER SPECIAL RATE Quotation can be invoiced only for REEFER SPECIAL RATE Loadings. ";
			pricePendingFlag = true;
      }

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("LPG TANKS")) {
		if (!special.toUpperCase().equals("LPG TANKS")) {
			msg = msg + "LPG TANKS Quotation can be invoiced only for LPG TANKS Loadings. ";
			pricePendingFlag = true;
		}
	}
	if (special != null && (special.toUpperCase().equals("T/S ON CUSTOMER ACCOUNT") || billingTerms.equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("T/S ON CUSTOMER ACCOUNT") && !bean.getTsJalAct()) {
			msg = msg + "Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && (bean.getSubmitQuotContainerType().toUpperCase().equals("T/S ON CUSTOMER ACCOUNT") || bean.getTsJalAct())) {
		if (!special.toUpperCase().equals("T/S ON CUSTOMER ACCOUNT") && !billingTerms.toUpperCase().equals("T/S ON CUSTOMER ACCOUNT")) {
			msg = msg + "T/S ON CUSTOMER ACCOUNT Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT Loadings. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("MESSAID CARGO") || billingTerms.equalsIgnoreCase("MESSAID CARGO"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("MESSAID CARGO")) {
			msg = msg + "Please select the Quotation with Type MESSAID CARGO!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("MESSAID CARGO")) {
		if (!special.toUpperCase().equals("MESSAID CARGO")) {
			msg = msg + "MESSAID CARGO Quotation can be invoiced only for MESSAID CARGO. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("MIXED IMCO") || billingTerms.equalsIgnoreCase("MIXED IMCO"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("MIXED IMCO")) {
			msg = msg + "Please select the Quotation with Type MIXED IMCO!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("MIXED IMCO")) {
		if (!special.toUpperCase().equals("MIXED IMCO")) {
			msg = msg + "MIXED IMCO Quotation can be invoiced only for MIXED IMCO. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("T/S HAZ") || billingTerms.equalsIgnoreCase("T/S HAZ"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("T/S HAZ")) {
			msg = msg + "Please select the Quotation with Type T/S HAZ!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("T/S HAZ")) {
		if (!special.toUpperCase().equals("T/S HAZ")) {
			msg = msg + "T/S HAZ Quotation can be invoiced only for T/S HAZ. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("HELIUM TANKS") || billingTerms.equalsIgnoreCase("HELIUM TANKS"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("HELIUM TANKS")) {
			msg = msg + "Please select the Quotation with Type HELIUM TANKS!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("HELIUM TANKS")) {
		if (!special.toUpperCase().equals("HELIUM TANKS")) {
			msg = msg + "HELIUM TANKS Quotation can be invoiced only for HELIUM TANKS. ";
			pricePendingFlag = true;
		}
	}
	
	if (special != null && (special.toUpperCase().equals("REEFER BAF") || billingTerms.equalsIgnoreCase("REEFER BAF"))) {
		if (!bean.getSubmitQuotContainerType().toUpperCase().equals("REEFER BAF")) {
			msg = msg + "Please select the Quotation with Type REEFER BAF!";
			pricePendingFlag = true;
		}
	}

	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("REEFER BAF")) {
		if (!special.toUpperCase().equals("REEFER BAF")) {
			msg = msg + "REEFER BAF Quotation can be invoiced only for REEFER BAF. ";
			pricePendingFlag = true;
		}
	}
    
    if(special.equals("CASHEW") && !bean.getSubmitQuotContainerType().toUpperCase().equals("CASHEW")){
        msg = msg + "Please select the Quotation with Type CASHEW. ";
        pricePendingFlag = true;
    }
	if (special.equals("ANIMAL FEED") && !bean.getSubmitQuotContainerType().toUpperCase().equals("ANIMAL FEED")) {
		msg = msg + "Please select the Quotation with Type ANIMAL FEED. ";
		pricePendingFlag = true;
	}
	if (bean.getSubmitQuotContainerType() != null && bean.getSubmitQuotContainerType().toUpperCase().equals("ANIMAL FEED")) {
		if (!special.toUpperCase().equals("ANIMAL FEED")) {
			msg = msg + "ANIMAL FEED Quotation can be invoiced only for ANIMAL FEED. ";
			pricePendingFlag = true;
		}
	}
    
    if((bean.getSubmitShortMlo().equals("HAP") || bean.getSubmitShortMlo().equals("HMM") || bean.getSubmitShortMlo().equals("GSLINE") || bean.getSubmitShortMlo().equals("OOCL") || bean.getSubmitShortMlo().equals("STOLT")) &&   (bean.getSubmitSubSlot().equals("MARSALINER") || bean.getSubmitSubSlot().equals("BA1000")) && subSlot.equals("MARSALINER")){
        
        if(bean.getSubmitWoNo()==null){
            msg = msg + "WO number Not Available ! ";
            opsPendingFlag = true;
        }
        
        if(bean.getSubmitWoNo()!=null && (bean.getSubmitWoNo().equals("") || bean.getSubmitWoNo().equals(" ") || bean.getSubmitWoNo().toLowerCase().indexOf("tba")>-1 || bean.getSubmitWoNo().equals("1") )){
            msg = msg + "WO number Not Available ! ";
            opsPendingFlag = true;
        }
    }
    
    if(  ( (bean.getSubmitShortMlo().equals("NYK")) && subSlot.equals("MARSALINER")) && 
            ( (!bean.getSubmitPol().matches(jebelPorts) && (service.equals("IGI") || service.equals("NDX")  || service.equals("ASX") || service.equals("CCG SERVICE")) ) || 
             (service.equals("IWCS")) || (  (!bean.getSubmitPol().equals("OMSOH") || !bean.getSubmitPol().equals("QAHMD")) && (service.equals("IGI") || service.equals("NDX")|| service.equals("ASX") ) ) ) ){
        if(bean.getSubmitWoNo()==null){
            msg = msg + "WO number Not Available for NYK/ONE customers. ";
            opsPendingFlag = true;
        }
        
        if(bean.getSubmitWoNo()!=null && (bean.getSubmitWoNo().equals("") || bean.getSubmitWoNo().equals(" ") || bean.getSubmitWoNo().toLowerCase().indexOf("tba")>-1 || bean.getSubmitWoNo().equals("1")) ){
            msg = msg + "WO number Not Available for NYK/ONE customers. ";
            opsPendingFlag = true;
        }
    }
    
//    if(bean.getSubmitShortMlo().equals("ONE")  && subSlot.equals("MARSALINER")){
//    	
//        if(bean.getSubmitWoNo()==null){
//            msg = msg + "WO number Not Available for NYK/ONE customers. ";
//            opsPendingFlag = true;
//        }
//        
//        if(bean.getSubmitWoNo()!=null && (bean.getSubmitWoNo().equals("") || bean.getSubmitWoNo().equals(" ") || bean.getSubmitWoNo().toLowerCase().indexOf("tba")>-1 || bean.getSubmitWoNo().equals("1")) ){
//            msg = msg + "WO number Not Available for NYK/ONE customers. ";
//            opsPendingFlag = true;
//        }	
//    	
//    }

    if( service.equals("UAE-UMQ") &&   (bean.getSubmitShortMlo().equals("ADM")) && subSlot.equals("MARSALINER") ){
        if(bean.getSubmitWoNo()==null){
            msg = msg + "WO number Not Available for ADM customers. ";
            opsPendingFlag = true;
        }
        
        if(bean.getSubmitWoNo()!=null && (bean.getSubmitWoNo().equals("") || bean.getSubmitWoNo().equals(" ") || bean.getSubmitWoNo().toLowerCase().indexOf("tba")>-1 || bean.getSubmitWoNo().equals("1")) ){
            msg = msg + "WO number Not Available for ADM customers. ";
            opsPendingFlag = true;
        }
    }
    
    if (bookShip.equals("CY/FO") || bookShip.equals("CYFO")) {

        if ((quotShip.equals("CY/FO") || quotShip.equals("CYFO")) && (String.valueOf(quotNo.charAt(1)).equals("T") || String.valueOf(quotNo.charAt(2)).equals("T"))) {

        } else {

            if ((quotShip.equals("CY/FO") || quotShip.equals("CYFO")) && (String.valueOf(quotNo.charAt(1)).equals("O") || String.valueOf(quotNo.charAt(2)).equals("O")) && hub.equals("C0003") && flsPod.equals(flsFpod)) {

            } else if (bean.getBlSector().equals("GALEX") || bean.getBlSector().equals("CSC")){
				
			} else if (!special.equals("Direct") && ((!customer.equals("CARA") || !customer.equals("IACC") ) &&  !subSlot.equals("FPL") && !special.equals("Stack Usage"))) {

                if (hub.equals("C0003")) {
                	msg = msg + "Please select CYFO Quotation for this BL no. ";
                	pricePendingFlag = true;
                	} else if((bean.getSubmitPol().equals("QAHMD") && bean.getBookShip().equals("CY/FO")) || (bean.getSubmitPod().equals("QAHMD") && bean.getBookShip().equals("FI/CY")) ){
                	
                } else if((bean.getBlSector().equals("AGI") && bean.getBookShip().equals("FI/HK") &&(bean.getSubmitPol().equals("QAHMD") || bean.getSubmitPod().equals("QAHMD")))){
                	
                	
                } else if((customer.equals("LNL") && (bean.getBookShip().equals("CYFO") || bean.getBookShip().equals("CY/FO") || bean.getBookShip().equals("FICY") || bean.getBookShip().equals("FI/CY")) && (bean.getSubmitPol().matches(UMQSARPorts) || bean.getSubmitPol().equals("ICT") || bean.getSubmitPod().equals("ICT") || UMQSARPorts.indexOf(bean.getSubmitPod())>-1) )){
                
                } else if ( ( (bean.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && bean.getSubmitPod().matches("DEHAM|NLRTM")) || (bean.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && bean.getSubmitPol().matches("DEHAM|NLRTM")) ) && (bean.getBookShip().equals("FI/FO") || bean.getBookShip().equals("FIFO") || bean.getBookShip().equals("FI/CY") || bean.getBookShip().equals("FICY") || bean.getBookShip().equals("CY/FO") || bean.getBookShip().equals("CYFO") || bean.getBookShip().equals("CY/CY") || bean.getBookShip().equals("CYCY"))){
                	/////to pick direct quotation for China to Germany & Vice versa/////////////
                } else if ( ( (bean.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && bean.getSubmitPod().matches("DEHAM|NLRTM|SOBBO")) || (bean.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && bean.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (bean.getBookShip().equals("FI/FO") || bean.getBookShip().equals("FIFO") || bean.getBookShip().equals("FI/CY") || bean.getBookShip().equals("FICY") || bean.getBookShip().equals("CY/FO") || bean.getBookShip().equals("CYFO") || bean.getBookShip().equals("CY/CY") || bean.getBookShip().equals("CYCY"))){
                	/////to pick direct quotation for AEJEA to Germany & Vice versa/////////////
                } else if( ( (bean.getSubmitPol().matches("KRPUS") && bean.getSubmitPod().matches("DEHAM|NLRTM"))||(bean.getSubmitPod().matches("KRPUS") && bean.getSubmitPol().matches("DEHAM|NLRTM")) ) && (bean.getBookShip().equals("CY/TK") ||  bean.getBookShip().equals("CYTK") ) ){
                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
                } else {
                    msg = msg + "Please select CYFO T/S Quotation for this BL no. ";
                    pricePendingFlag = true;
                }

               
            }
        }

    }

   
    boolean result = flsRemark.toLowerCase().contains("bundle");

    if (payer.equals("-")) {
        msg = msg + "Payer not mentioned for this Quotation. ";
        pricePendingFlag = true;
    }

    if (trans.equals("Yes")) {

		if (String.valueOf(quotNo.charAt(1)).equals("O") || String.valueOf(quotNo.charAt(2)).equals("O")) {

			if (special.equals("Direct") || ((customer.equals("CARA") || customer.equals("IACC") || subSlot.equals("FPL")) && special.equals("Stack Usage"))) {

			} else if (bean.getBlSector().matches("GALEX|CSC")) {
			} else if((bean.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && bean.getBookShip().equals("CY/FO")) || (bean.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && bean.getBookShip().equals("FI/CY") ) ){
            	   /////to allow direct quotation only for QAHMD ports with certain shipment terms
            } else if((bean.getSubmitPol().matches("IDJKT") && (bean.getBookShip().equals("CY/FO") || bean.getBookShip().equals("CY/HK"))) || (bean.getSubmitPod().matches("IDJKT") && (bean.getBookShip().equals("FI/CY") || bean.getBookShip().equals("CY/HK"))) ){
				/////to allow direct quotation only for Indonesia ports with certain shipment terms
            } else if((bean.getSubmitPol().matches("VNSGN|VNITC") && bean.getBookShip().equals("CY/HK")) || (bean.getSubmitPod().matches("VNSGN|VNITC") && bean.getBookShip().equals("CY/HK")) ){
         	   /////to allow direct quotation only for VNSGN|VNITC ports with certain shipment terms
            } else if( (bean.getSubmitPol().matches("MYPKG|MYPKL") || bean.getSubmitPod().matches(" MYPKG|MYPKL") ) && bean.getBookShip().equals("FI/CY")  ){
				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
            } else if ((bean.getBlSector().equals("AGI") && bean.getBookShip().equals("FI/HK") && (bean.getSubmitPol().equals("QAHMD") || bean.getSubmitPod().equals(
					"QAHMD")))) {
			} else if ((customer.equals("LNL")
					&& (bean.getBookShip().equals("CYFO") || bean.getBookShip().equals("CY/FO") || bean.getBookShip().equals("FICY") || bean.getBookShip().equals("FI/CY")) && (bean
					.getSubmitPol().matches(UMQSARPorts) || bean.getSubmitPol().equals("ICT") || bean.getSubmitPod().equals("ICT") || bean.getSubmitPod().matches(
					UMQSARPorts)))) {
			} else if (bean.getSubmitSubSlot().equals("FPL")) {
			} else if ( ( (bean.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && bean.getSubmitPod().matches("DEHAM|NLRTM")) || (bean.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && bean.getSubmitPol().matches("DEHAM|NLRTM")) ) && (bean.getBookShip().equals("FI/FO") || bean.getBookShip().equals("FIFO") || bean.getBookShip().equals("FI/CY") || bean.getBookShip().equals("FICY") || bean.getBookShip().equals("CY/FO") || bean.getBookShip().equals("CYFO") || bean.getBookShip().equals("CY/CY") || bean.getBookShip().equals("CYCY"))){
            	/////to pick direct quotation for China to Germany & Vice versa/////////////
            } else if( ( (bean.getSubmitPol().matches("KRPUS") && bean.getSubmitPod().matches("DEHAM|NLRTM"))||(bean.getSubmitPod().matches("KRPUS") && bean.getSubmitPol().matches("DEHAM|NLRTM")) ) && (bean.getBookShip().equals("CY/TK") ||  bean.getBookShip().equals("CYTK") ) ){
            	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
            } else {
				if (hub.equals("C0003") && flsPod.equals(flsFpod)) {

                } else {
                    msg = msg + "Please select Transhipment Quotation for this BL. ";
                    pricePendingFlag = true;
                }
            }
        } else if (!flsPot.equals(quotPot)) {

			if (quotPot.equals("")
					&& (quotShip.equals("CY/FO") || quotShip.equals("FI/CY") || quotShip.equals("HK/CY") || quotShip.equals("CY/HK") || quotShip.equals("TK/FO") || quotShip.equals("CY/TK") || quotShip.equals("CY/CY"))) {

				if (!flsPod.equals(flsFpod)) {

					if (quotPot.equals("")) {
						quotPot = "Empty";
					}

					msg = msg + "FLS Pot is " + flsPot + " and Quotation Pot is " + quotPot + ". So please check the quotation whether it is valid or not. ";
					pricePendingFlag = true;

				}

			} else {

				if (quotPot.equals("")) {
					quotPot = "Empty";
				}

				msg = msg + "FLS Pot is " + flsPot + " and Quotation Pot is " + quotPot + ". So please check the quotation whether it is valid or not. ";
				pricePendingFlag = true;

			}

		}

	} else {

       
        if ((String.valueOf(quotNo.charAt(1)).equals("T") || String.valueOf(quotNo.charAt(2)).equals("T")) && !billingTerms.equals("VESSEL SKIPPING") && !special.equals("VESSEL SKIPPING") && !bookShip.equals("CY/FO") && !bookShip.equals("CYFO") && !subSlot.equals("IWS") && !bookShip.equals("FICY") && !bookShip.equals("FI/CY")) {
            if (!customer.equals("CMA")) {
                msg = msg + "Please select Direct Quotation for this BL. ";
                pricePendingFlag = true;
            } else {
                if ((bean.getSubmitPol().equals("AEJE1") || bean.getSubmitPol().equals("AEJE2") || bean.getSubmitPol().equals("AEJE3") || bean.getSubmitPol().equals("AEKLF") ) && bean.getSubmitPod().equals("SOBBO")) {

                } else {
                    msg = msg + "Please select Direct Quotation for this BL. ";
                    pricePendingFlag = true;
                }
            }

        }

    }

    /*if (bean.getCheckalt1()) {

        if (bookShip.equals(quotShip) || (bookShip.equals("") && quotShip.equals("FIFO"))) {

        } else {

            if (bookShip.equals("CY/FO") || bookShip.equals("CYFO")) {

                if ((customer.equals("CARA") || customer.equals("IACC") || subSlot.equals("FPL")) && special.equals("Stack Usage")) {

                } else {

                    if (bookShip.equals("")) {
                        bookShip = "Empty";
                    }

                    msg = msg + "FLS shipment: " + bookShip + " and Quot shipment: " + quotShip + ". So Shipment terms mismatches. ";
                    pricePendingFlag = true;
                }

            } else {
                if (bookShip.equals("")) {
                    bookShip = "Empty";
                }
                pricePendingFlag = true;
                msg = msg + "FLS shipment: " + bookShip + " and Quot shipment: " + quotShip + ". So Shipment terms mismatches. ";
            }
        }

    }*/
    
    if (bboLoading != null && bboLoading.equals("N")) {
        msg = msg + "BBO invoice cannot be generated as voyage is not yet completed. ";
        opsPendingFlag = true;
    }

    String flag = "";
    
    /*String billOf = "Nil";
    String billNos = "Nil";
    String billImco51 = "Nil";
    String billImcoFlexi = "Nil";
    String billSlotVariance = "Nil";

    String billRefer = "Nil";
    String billReferImco = "Nil";

    String billOOG = "Nil";
    String billOOGSIN = "Nil";
    String billOOGTHC = "Nil";

    String billUMQTHC = "Nil";
    String billUMQPHC = "Nil";
    String billIMCOTHC = "Nil";
    String MTCHARGE = "Nil";
    String billHMDTHC = "Nil";

    String billOdo = "Nil";
    String billOTFR = "Nil";
    String billRICECARGO = "Nil";
    String billHALFHEIGHT="Nil";
    String OVERWEIGHTOOGSURCHARGE="Nil";*/
    
    String mode = bean.getSubmitDisableMode();

    if (mode.equals("Yes")) {
        flag = "ofalert";
        pricePendingFlag = true;
        
    } else if(mode.equals("BREAKBULK")){
        flag = "BREAKBULK";
        pricePendingFlag = true;
        
    } else if(mode.equals("LUMPSUM")){
        flag = "LUMPSUM";
        pricePendingFlag = true;
        
    } else if (mode.equals("RED")) {
        flag = "slotalert";
        
        if (result) {

            if (slotAvail.equals("N")) {
            	opsPendingFlag = true;
            }

        } else {
        	opsPendingFlag = true;
        }

    } else if (mode.equals("IMCO")) {
        flag = "imcoalert";
        pricePendingFlag = true;
    
    } 

    else if (mode.equals("OTFR") && special.equals("OT/FR IG")) {
        flag = "otfralert";
        pricePendingFlag = true;
        

    } else if (mode.equals("IMCO51") && !hub.equals("C0003")) {
        flag = "imco51alert";
        pricePendingFlag = true;
       

    } else if (mode.equals("IMCOFLX")) {
        flag = "imcoFlexialert";
        pricePendingFlag = true;
    

    } else if (mode.equals("REFER")) {
        flag = "referalert";
        pricePendingFlag = true;
      

    }

    else if (mode.equals("REFERIMCO")) {
        flag = "referimcoalert";
        pricePendingFlag = true;
       

    }

    else if (mode.equals("OOG")) {
        flag = "OOGalert";
        pricePendingFlag = true;
       

    }

    else if (mode.equals("OOGSIN")) {
        flag = "OOGSINalert";
        if(!bean.getSubmitShortMlo().equals("HMM")){
        	pricePendingFlag = true;
        }
      

    }

    else if (mode.equals("OOGTHC")) {
        flag = "OOGTHCalert";
        pricePendingFlag = true;
       

    }

    else if (mode.equals("UMQTHC")) {
        flag = "UMQTHCalert";
        pricePendingFlag = true;
      

    }

    else if (mode.equals("UMQIPA")) {
        flag = "UMQIPAalert";
        pricePendingFlag = true;
      

    }

    else if (mode.equals("UMQPHC")) {
        flag = "UMQPHCalert";
        pricePendingFlag = true;
      

    }

    else if (mode.equals("HMDTHC")) {
        flag = "HMDTHCalert";
        pricePendingFlag = true;
       

    }
    else if (mode.equals("IMCOTHC")) {
        flag = "IMCOTHCalert";
        pricePendingFlag = true;
    

    }else if (mode.equals("RICECARGO") && !flsVoyage.contains("GENE")) {
        flag = "RICECARGOalert";
        pricePendingFlag = true;
    

    } 
    else if (mode.equals("HALFHEIGHT")) {
        flag = "HALFHEIGHTalert";
        pricePendingFlag = true;
     
    } else if(mode.equals("MTCHARGE")){
        flag = "MTCHARGE";
        pricePendingFlag = true;
        
     
    } else if(mode.equals("OVERWEIGHTOOGSURCHARGE")){
        flag = "OVERWEIGHTOOGSURCHARGE";
        pricePendingFlag = true;
       
    } else if (mode.equals("SHIPTERMALERT")) {
		flag = "SHIPTERMALERT";
		opsPendingFlag = true;

	} else if (mode.equals("VALIDQUOTEALERT")) {
		flag = "VALIDQUOTEALERT";
		pricePendingFlag = true;

	}
	 else if (mode.equals("CNSHATHC")) {
			flag = "CNSHATHC";
			pricePendingFlag = true;

		} else if (mode.equals("CNNGBTHC")) {
			flag = "CNNGBTHC";
			pricePendingFlag = true;

		} else if (mode.equals("CNTAOTHC")) {
			flag = "CNTAOTHC";
			pricePendingFlag = true;

		} else if (mode.equals("MESAIEEDTHC")) {
			flag = "MESAIEEDTHC";
			pricePendingFlag = true;

		} else if (mode.equals("PORTSUDANTHC")) {
			flag = "PORTSUDANTHC";
			pricePendingFlag = true;

		} else if (mode.equals("IMCOOOGThC")) {
			flag = "IMCOOOGThC";
			pricePendingFlag = true;

		} else if (mode.equals("IMCOIGThC")) {
			flag = "IMCOIGThC";
			pricePendingFlag = true;

		} else if (mode.equals("TANKSURCHARGE")) {
			flag = "TANKSURCHARGE";
			pricePendingFlag = true;

		} else if (mode.equals("HMMGROUPCHECK")) {
			flag = "HMMGROUPCHECK";
			pricePendingFlag = true;

		} else if (mode.equals("FLEXIGENERAL")) {
			flag = "FLEXIGENERAL";
			pricePendingFlag = true;

		} else if (mode.equals("FLEXIALKYLBENZENE")) {
			flag = "FLEXIALKYLBENZENE";
			pricePendingFlag = true;

		} else if (mode.equals("FLEXIFURNACEOIL")) {
			flag = "FLEXIFURNACEOIL";
			pricePendingFlag = true;

		} else if (mode.equals("FLEXIBITUMEN")) {
			flag = "FLEXIBITUMEN";
			pricePendingFlag = true;

		} else if (mode.equals("FLEXIBASEOIL")) {
			flag = "FLEXIBASEOIL";
			pricePendingFlag = true;

		} else if (mode.equals("FLEXIWHITESPIRIT")) {
			flag = "FLEXIWHITESPIRIT";
			pricePendingFlag = true;

		} else if (mode.equals("TSCUSTACJAL")) {
			flag = "TSCUSTACJAL";
			pricePendingFlag = true;

		} else if (mode.equals("OOGTYPE")) {
			flag = "OOGTYPE";
			pricePendingFlag = true;

		}

	if (flag.equals("SHIPTERMALERT")) {
		msg = msg + "FLS shipment: Empty and Quot shipment: Available. So Shipment terms mismatches!";
	}
	if (flag.equals("VALIDQUOTEALERT")) {
		msg = msg + "Please check if Ocean freight is available in quotation for the this BL No. ";
	}
    
    if (flag.equals("ofalert")) {
        msg = msg + "Please check if Ocean freight is available in quotation for the this BL No. ";
    }
    if (flag.equals("slotalert")) {
		if ( bean.getSubmitShortMlo().equals("HMM") || bean.getSubmitShortMlo().equals("HAP")) {  //bean.getSubmitShortMlo().equals("ONE") ||
			if (bean.getSubmitWoNo() != null && !bean.getSubmitWoNo().isEmpty() && !bean.getSubmitWoNo().equalsIgnoreCase("TBA") && !bean.getSubmitWoNo().equalsIgnoreCase("0") && !bean.getSubmitWoNo().equalsIgnoreCase("1")) {
				msg = msg + "SLOT VARIANCE. ";
			} else {
				msg = msg + "SLOT VARIANCE / WO NOT AVAILABLE. ";
				ops_csrPendingFlag = true;						
			}
		} else {
			msg = msg + "SLOT VARIANCE. ";
		}       
    }

    if (flag.equals("imcoalert")) {
        msg = msg + "Missing IMCO Surcharge in Quotation for this BL No. ";
        

    }

    if (flag.equals("odoalert")) {
        msg = msg + "Missing ODO Surcharge in Quotation for this BL No. ";
        

    }

    if (flag.equals("otfralert")) {
        msg = msg + "Missing THC FOR OT/FR IN-GAUGE Surcharge in Quotation for this BL No. ";
        

    }

    if (flag.equals("imco51alert")) {
        msg = msg + "Missing IMCO 5.1 Surcharge in Quotation for this BL No. ";
        

    }

    if (flag.equals("imcoFlexialert")) {
        msg = msg + "Missing FLEXI Surcharge in Quotation for this BL No. ";
        

    }

    if (flag.equals("referalert")) {
        msg = msg + "Missing Refer Surcharge. ";
        

    }

    if (flag.equals("referimcoalert")) {
        msg = msg + "Missing Refer IMCO Surcharge. ";
        

    }

    if (flag.equals("OOGalert")) {
        msg = msg + "Missing OOG Surcharge. ";
        

    }

    if (flag.equals("OOGSINalert") && !bean.getSubmitShortMlo().equals("HMM") ) {
        msg = msg + "Lumpsum rate is not defined in Quotation for this BL No. ";
        

    }

    if (flag.equals("OOGTHCalert")) {
        msg = msg + "Missing OOG THC Surcharge.  ";
        

    }

    if (flag.equals("UMQPHCalert")) {
        msg = msg + "Missing UMQ PHC Surcharge. ";
        

    }

    if (flag.equals("UMQTHCalert")) {
        msg = msg + "Missing THC AT UMMQASR Surcharge. ";
        

    }

    if (flag.equals("UMQIPAalert")) {
        msg = msg + "Missing IPA ADDITIONAL STEVEDORING CHARGES	Surcharge. ";
        

    }

    if (flag.equals("HMDTHCalert")) {
        msg = msg + "Missing THC AT QAHMD Surcharge. ";
        

    }
    
    if (flag.equals("IMCOTHCalert")) {
        msg = msg + "Missing IMCO THC Surcharge. ";
        

    }  
    
    if (flag.equals("RICECARGOalert")) {
        msg = msg + "Missing OverWeight Surcharge. ";
        

    } 
    
    if (flag.equals("HALFHEIGHTalert")) {
        msg = msg + "Missing Half Height Surcharge. ";
        

    } 
    
    if(flag.equals("BREAKBULK")){
        msg = msg + "Please check LUMPSUM rate available in quotation for BREAKBULK loadings. ";
    } 
    
    if(flag.equals("LUMPSUM")){
        msg = msg + "Please check LUMPSUM rate available in quotation for LUMPSUM loadings. ";
    } 
    
    if(flag.equals("MTCHARGE")){
        msg = msg + "Please check if MT Container Monitoring Fee are available in quotation. ";
    } 
    
    if(flag.equals("OVERWEIGHTOOGSURCHARGE")){
        msg = msg + "Missing OOG Surcharge. ";
    }


	if(flag.equals("CNSHATHC")){
		msg = msg + "Please check if THC AT SHANGHAI Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("CNNGBTHC")){
		msg = msg + "Please check if THC AT NINGBO Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("CNTAOTHC")){
		msg = msg + "Please check if THC AT QINGDAO Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("MESAIEEDTHC")){
		msg = msg + "Please check if THC AT MESAIEED Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("PORTSUDANTHC")){
		msg = msg + "Please check if THC AT PORT SUDAN Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("IMCOOOGThC")){
		msg = msg + "Please check if IMCO+OOG Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("IMCOIGThC")){
		msg = msg + "Please check if IMCO+IG Surcharge is available in quotation for the Records which are disabled";
    } 
	if(flag.equals("TANKSURCHARGE")){
		msg = msg + "Please check if Tank Surcharge is available in quotation for the Records which are disabled";
    }  
	if(flag.equals("ENTRYEXITSURCHARGE")){
		msg = msg + "Please check if Entry and Exit Surcharge is available in quotation for the Records which are disabled";
    }
	if(flag.equals("HMMGROUPCHECK")){
		msg = msg + "Please check if Quote has port pair for BL having same WO number!";
    } 
	if(mode.equals("FLEXIGENERAL")){
		msg = msg + "Please check if FLEXI GENERAL Surcharge is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("FLEXIALKYLBENZENE")){
		msg = msg + "Please check if FLEXIALKYL BENZENE Surcharge is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("FLEXIFURNACEOIL")){
		msg = msg + "Please check if FLEXI FURNACE OIL Surcharge is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("FLEXIBITUMEN")){
		msg = msg + "Please check if FLEXI BITUMEN Surcharge is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("FLEXIBASEOIL")){
		msg = msg + "Please check if FLEXI BASE OIL Surcharge is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("FLEXIWHITESPIRIT")){
		msg = msg + "Please check if FLEXI WHITE SPIRIT Surcharge is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("TSCUSTACJAL")){
		msg = msg + "Please check if T/S ON CUSTOMER ACCOUNT is available in quotation for the Records which are disabled";
    } 
	if(mode.equals("OOGTYPE")){
		msg = msg + "OOG Type quote not allowed for the Records which are disabled";
    }
   // return bean.getcheckalt1;
	List<String> bd_no = new ArrayList<>();
//    System.out.println(bean.getSubmitBlno());
    
    bd_no = jdbcTemplate.queryForList(PendingBLQueryUtil.check_proforma_invoice,new Object[] { bean.getSubmitBlno() },(String.class));
    if(bd_no.size() > 0) {
		int countCR = jdbcTemplate.queryForObject(PendingBLQueryUtil.check_proforma_invoice_CR, new Object[] { bd_no.get(0) }, (Integer.class));
		if (countCR==0) {
			String proformaInvoiceNo  = jdbcTemplate.queryForObject(PendingBLQueryUtil.getProformaInvoiceNo, new Object[] { bd_no.get(0) }, String.class);

			msg = msg + "Proforma Invoice ("+proformaInvoiceNo+") Generated, Receipt not Allocated.";
			creditControlPendingFlag = true;
		}
	}
    
    if(msg!=null && !msg.isEmpty() && msg.contains("WO number")){
    	if(bean.getSubmitPol().matches("AEJE1|AEJE2|AEJE3")){
    		bean.setPrintList("CSR");	
    	}else{
    		bean.setPrintList("POL Agent");	
    	}
    }else if(pricePendingFlag && opsPendingFlag && billingPendingFlag){
    	bean.setPrintList("OPERATIONS/PRICING/BILLING");	
    }else if(pricePendingFlag && opsPendingFlag){
    	bean.setPrintList("OPERATIONS/PRICING");	
    }else if(billingPendingFlag && opsPendingFlag){
    	bean.setPrintList("OPERATIONS/BILLING");	
    }else if(pricePendingFlag){
    	bean.setPrintList("PRICING");	
    }else if(opsPendingFlag && ops_csrPendingFlag){
    	bean.setPrintList("OPERATIONS / CSR");	
    }else if(opsPendingFlag){
    	bean.setPrintList("OPERATIONS");	
    }else if(billingPendingFlag){
    	bean.setPrintList("BILLING");
    	msg = msg + "Exchange Rate Misssing. ";
    }else{
    	if(creditControlPendingFlag) {
    		bean.setPrintList("CREDIT CONTROL");
    	} else {
    		bean.setPrintList("BILLING");	
    	}
    }
    bean.setMessages(msg); 
	
} catch (Exception e) {
	e.printStackTrace();
}
return bean;
}		
	
/*END*/	

private String CheckLumpsum(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
	int quantity = 0;
	int rate = 0;
	String flag = "pass";
	ArrayList oflist = new ArrayList();

	try {
		
		int r20 = 0;
		int r40 = 0;
		
		int oog20 = 0;
		int oog40 = 0;
		int oogSL = 0;
		
		int ri20 = 0;
		int ri40 = 0;
		
		float lumpsumRate = 0;

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

		for (Map<String, Object> row : rows) {

			
			
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());
				oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
				
				if(oogSL > 0){
				
				lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
					
				}
				
				
			


			if (oog20 > 0 || oog40 > 0) {

				if (((oog20 > 0 || oog40 > 0) && lumpsumRate == 0) || (oog20 > 0 && oog40 > 0)) {

					flag = blno;
				} else {
					flag = "pass";
				}

			}

		}

	} catch (Exception e) {
		e.printStackTrace();
	}

	return flag;
}


private String CheckOOGSurchargeAvail(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
	int quantity = 0;
	int rate = 0;
	String flag = "pass";
	ArrayList oflist = new ArrayList();

	try {
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_OOG_SRCH_LIST, quotno,pol,pod);

		if( (rows==null || rows.size()==0) && isIsoBased){
			rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_OOG_SRCH_LIST_ISO, quotno,pol,pod);
		}
		if(rows==null || rows.size()==0){
			flag = "fail";
		}
	} catch (Exception e) {
		e.printStackTrace();
	}

	return flag;
}

private String getVoyageActivity(String loadingId ) {
	String activity = new String();
	try{
		activity = jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VOYAGE_ACTIVITY, String.class,loadingId);
	}catch(Exception e){
		e.printStackTrace();
	}
	return activity;
}


public Map getProvFrtInvAmtLoadingNoWise() throws CustomException {
	Map tmpProvAmt = new HashMap<String, String>();
	try{
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV_LOADING_NO, new Object[] {  });
		for (Map row : rows) {
			tmpProvAmt.put(row.get("loading_no"), row.get("inv_amount"));
		}
//		tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
	}catch(Exception e){
		e.printStackTrace();
	}
	return tmpProvAmt;
}



private InvoiceGenerateResultBean getBLQuoteCheck(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
	List showList = new ArrayList();
	List<Map<String, Object>> retlist = new ArrayList();
	String exequery = null;
//	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	int first = 0;
	int last = 0;
	boolean flag = true;
	String billingTerms = "";
    
	InvoiceGenerateResultBean invoiceGenerateRes = null;
	Boolean isTsJalAct = false;
	try {
		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
		String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
		String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		
		String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

		String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
				//invoiceGenerateVal.getCompany_code(); // "SC0065";

		String query = InvoiceGenerateQuery.samplequery;
		String bboQuery=InvoiceGenerateQuery.samplequeryForBBO;
		String subSlot = gettingSubSlotName(blno);
		String invoiceToPayer = getInvoiceToPayer(blno);
		String flsSpecial = "";
		
		//invoiceToPayer,quotPayer
		String bboQry=" and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
		String notBBOQry=" and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
//		System.out.println("bbo query=>"+bboQry);
//		System.out.println("not bbo query=>"+notBBOQry);
		/*String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,quotPayer,quotPayer);
		queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,quotPayer,quotPayer) +bboQry;*/
		
		String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
//		queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,invoiceToPayer,quotPayer) +bboQry;
		
		//queryforexecute = "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
		String BTLQUERY = " select * from(with a as( "
				+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
				+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
				+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
				+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
				+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  l.remarks, vq.shipper_id, vq.sector FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
				+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
				+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
				+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
				+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
				+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
				+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
				+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
				+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
				+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
				+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
				+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no and  " + " a.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)) tt";
//		System.out.println("queryforexecute => "+queryforexecute+" union" +BTLQUERY);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute+" union" +BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno,blno,quotno);
		
		
		for (Map<String, Object> row : rows) {
			 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
			//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
			
			boolean chkShipment = true;
			
			/*if(((String) row.get("SHIPMENT"))!=null){
				if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
					chkShipment = true;
				}else{
					chkShipment = false;
				}
			}else{
				chkShipment = true;
			}*/
			int chkPyrAct = 0;				
			//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
			
			List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID").toString() });
			
			for (Map<String, Object> chkPyrActR : chkPyrActQ) {
				if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
					chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
				}					
			}
			
			if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
				flsSpecial = (String) row.get("SPECIAL");
			} else {
				flsSpecial="";
			}
			
			billingTerms = getBillingTerms(row.get("bl_no").toString());
			
//			if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//			else System.out.println("PAYER INACTIVE--===========");
//			if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
			if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
					|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
					|| !(quotno.contains("QT")) ) 
					|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
						&& chkShipment && chkPyrAct>0    ){
				String blSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

				boolean isIsoBased = false;
				isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
			/////to check either POL or POd based ISO
				if(isIsoBased==false){
					isIsoBased = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				}
				
				///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//				if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//					isIsoBased = true;
//				}
//				if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//					isIsoBased = true;
//				}
//				if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//					isIsoBased = true;
//				}
//				 System.out.println("conditionvalidation");
				 Integer quotSubslotCheck=1;
				 //////////Subslot checking with quotation for dubai and singapore//////
				 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
				 try{
					 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
					 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//					 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
				 }catch(Exception e){
						e.printStackTrace();
					}
			}else if (company.equalsIgnoreCase("C0003")){
				 try{
					 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
					 quotSubslotCheck=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//					 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
				 }catch(Exception e){
						e.printStackTrace();
					}
			}
				 ///////
				 if(quotSubslotCheck==1){
			invoiceGenerateRes = new InvoiceGenerateResultBean();

			invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

			invoiceGenerateRes.setCompany(company);

			ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

			invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

			invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

			if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
				invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
			} else {
				invoiceGenerateRes.setSpecial("");
			}
			
			if (row.get("SHIPPER_ID") != null) {
			invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

			for (Map<String, Object> row1 : rows1) {
				invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
			}
			}else{
				invoiceGenerateRes.setSubmitPayer("-");
				invoiceGenerateRes.setSubmitShortPayer("-");
			}
			

			invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
			invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

			invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
			
			if (row.get("wo_no") != null) {
			invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
			}else{
			invoiceGenerateRes.setSubmitWoNo("");	
			}
			
			invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

			invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
			invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());
			try{
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_billing, row.get("quotation_no").toString(),invoiceGenerateRes.getSubmitSailingDate());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitQuotContainerType(row1.get("container_type").toString());
					invoiceGenerateRes.setSubmitQuotContainerTypeBilling(row1.get("container_type_billing").toString());
					invoiceGenerateRes.setQuoteCurrency(row1.get("currency").toString());
					invoiceGenerateRes.setQuoteCurrencyExRate(row1.get("value").toString());
				}
//				invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE,new Object[]{row.get("quotation_no").toString()},String.class));
//				invoiceGenerateRes.setSubmitQuotContainerTypeBilling(jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_QUOT_CONT_TYPE_BILLING,new Object[]{row.get("quotation_no").toString()},String.class));

//				isTsJalAct = jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_TSJALACT,new Object[]{row.get("quotation_no").toString()},Boolean.class);
			}catch(Exception e){
				e.printStackTrace();
			}
			

			String Pyr = invoiceGenerateRes.getSubmitPayer();
			String payCenter = getPayerPaymentCenter(Pyr);
			String payCurrency = getPayerCurrency(Pyr);

			if("C0007".equals(payCenter) && !payCurrency.equalsIgnoreCase("USD")){
				
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
				for (Map<String, Object> row2 : rows2) {
					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
					invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

				}					
				
			}else{

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
			for (Map<String, Object> row2 : rows2) {
                String exRate = "";
				invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
				
				if(row2.get("round")!= null){
					exRate = row2.get("round").toString();
				}
//anandh
				if (Pyr.equals("P00275")) {
					invoiceGenerateRes.setSubmitex_rate("3.685");
				}else if (Pyr.equals("P00046")) {
					invoiceGenerateRes.setSubmitex_rate("3.67");
				}else if (Pyr.equals("P01753")) {
					invoiceGenerateRes.setSubmitex_rate("3.67");
				}else if (Pyr.equals("P00290")) {
					invoiceGenerateRes.setSubmitex_rate("3.68");
				}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
					//'CMA' - C00167
					//'CMACGMPKL' - P01695
					invoiceGenerateRes.setSubmitex_rate("4.00");
				}else if(Pyr.matches("P04085|P00694")){
					invoiceGenerateRes.setSubmitex_rate("3.674");
				}
				else {

					invoiceGenerateRes.setSubmitex_rate(exRate);

				}

			}
			}
			
			if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
				invoiceGenerateRes.setSubmitex_rate("1");	
			}
			
			invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
			
			int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
//			int	vesselskpcount=jdbcTemplate.queryForObject(InvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
			if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
				invoiceGenerateRes.setSubmitTranshipment("Yes");
			} else {
				invoiceGenerateRes.setSubmitTranshipment("No");
			}

			invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
			invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

			invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
			invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
			
			invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(InvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
			
			List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
			
			invoiceGenerateRes.setQuotPrmoc("");
			for (Map<String, Object> Prmoc : isPrmoc) {
				if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
					invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//					isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
				}else{
					invoiceGenerateRes.setQuotPrmoc("");
				}
				if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
					isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					invoiceGenerateRes.setTsJalAct(isTsJalAct);
				}
			}
			
			if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
				invoiceGenerateRes.setStackType((String) row.get("stackType"));
			} else {
				invoiceGenerateRes.setStackType("");
			}
			
//			System.out.println("Special------"+invoiceGenerateRes.getSpecial());

			if (row.get("QUOTATION_TYPE") != null) {
				invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
			} else {
				invoiceGenerateRes.setQuotType("");
			}
			
			if (row.get("QUOT_VOYAGE") != null) {
				invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
			} else {
				invoiceGenerateRes.setQuotVoyage("");
			}
			
			if (row.get("TERMS_OF_SHIPMENT") != null) {
				invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
			} else {
				invoiceGenerateRes.setQuotShip("");
			}
			
			if (row.get("SHIPMENT") != null) {
				invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
			} else {
				invoiceGenerateRes.setBookShip("");
			}
			
			
			
			String payerEmail = getPayerEmail(Pyr);
			String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
			
			if(payerEmail != null && !payerEmail.trim().isEmpty()){
				invoiceGenerateRes.setPayerEmail("Y");	
			}else{
				invoiceGenerateRes.setPayerEmail("N");
			}
			
			if(!slotCount.trim().equals("N") && slotCount != null){
				invoiceGenerateRes.setSlotAvail("Y");	
			}else{
				invoiceGenerateRes.setSlotAvail("N");
			}
			

			invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
			
			//BBO Invoice Loading Check
//			if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//					CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//					CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//					){
//				int count=jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//				if(count==0){
//					count= jdbcTemplate.queryForObject(InvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//				}
//
//			}
			invoiceGenerateRes.setBboLoading( "Y");
			//POT Change
			
			if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
				invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
			} else {
				invoiceGenerateRes.setFlsPod("");
			}
			
			if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
				invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
			} else {
				invoiceGenerateRes.setFlsPot("");
			}
			
			if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
				invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
			} else {
				invoiceGenerateRes.setQuotPot("");
			}

			
			invoiceGenerateRes.setBlSector(blSector);
			
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
			if( (rows5==null || rows5.size()==0) && isIsoBased){
				rows5 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
			}
				for (Map<String, Object> row3 : rows5) {

					if (row3.get("sector") != null) {
						invoiceGenerateRes.setSectorFlag(true);
					}
					if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
						invoiceGenerateRes.setService(row3.get("sector").toString());
						break;
					} else {
						invoiceGenerateRes.setService(null);
					}
				}
			if(rows5==null || rows5.size()==0){
				invoiceGenerateRes.setService(null);
			}

//			billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
//			invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
			//End


			showList.add(invoiceGenerateRes);
			// ///////////////////////////To be
			// checked////////////////////////////////////////////////
			String blSectorCompany = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

			String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
			if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) 
					&& (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equalsIgnoreCase("C0029")) ){
				msg = "pass";
			}
			/* Code added at 10.11.15 */
			
			String referCheck = "pass";
			
			if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
				
			referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
			
			}

			/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
			

			String oogCheck = "pass";
			String oogSurchargeCheck = "pass";
			String oogCheckLumpsum = "pass";
			String ricecargoCheck = "pass";
			String oogHalfHeight = "pass";
			String breakBulk = "pass";
			String lumpsum = "pass";
			String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
			Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
			
			if(blSectorCompany.equals("C0003")){
				
				 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
						
				
			}else{
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

				 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
			}
			
			if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
				oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equalsIgnoreCase("C0029")) ){
			breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equalsIgnoreCase("C0029")) ){
			lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
			ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag() );
			}
			
			if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
				oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
			}
				
			
			String oogThcCheck = "pass";
			String umqThcCheck = "pass";
			String umqIPACheck = "pass";
			String hmdThcCheck = "pass";
			String shangaiTHCCheck = "pass";
			String ningBoTHCCheck = "pass";
			String umqPhcCheck = "pass";
			String imcoThcCheck = "NoNeed";
			String mtContChargeCheck = "pass";
			String cntaoTHCCheck = "pass";
			String mesaieedTHCCheck = "pass";
			String vietnamSPITCThcCheck = "pass";
			String portsudanTHCCheck = "pass";
			String imco_OOGThcCheck = "pass";
			String imco_IGThcCheck = "pass";
			String flexiGeneral = "pass";
			String flexiAlkylBenzene = "pass";
			String flexiFurnaceOil = "pass";
			String flexiBitumen = "pass";
			String flexiBaseOil = "pass";
			String flexiWhiteSpirit = "pass";
			String tankSurchargeCheck = "pass";
			String entryexitSurchargeCheck = "pass";
			String emptyThcCheck = "pass";
			
			if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
				
			oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
					invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
			
			}
			
			if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//				&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//				(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//				(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
				hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
				
				}
			
			/////shangai THC Check///////////
			if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
					(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
					(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
				
				shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
				
				}
			
			//////////Ningbo(CNNGB) THC check/////////
			if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
					(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
					(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
				
				ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
				
				}
			
			//////////QINGDAO(CNTAO) THC check/////////
			if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
					(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
					(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
						cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
						
			}
			
			//////////MESAIEED THC check/////////
			if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
					(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
					(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
				mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
						
			}
			
			////////// Vietnam(VNITC) THC check/////////
			if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
							|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
							|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

				vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
						invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

			}
			//////////PORT SUDAN THC check/////////
			if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
					(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
					(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
				portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
						
			}
					
			if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
				
				imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
				
			}
			
			if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
				
				if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
				//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
				}
			}
			
			if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
				//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
				umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
			}
			
//			if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//				
//				umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//				
//			}
			
			if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
				///////PHC check only for UMQ south ports//////////////
				if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
					umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
					
				}
			}

			////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
			if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) ){
				
				mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
			
		//// checked - SDPZU
			if( invoiceGenerateRes.getSubmitPol().matches("SDPZU")  || invoiceGenerateRes.getSubmitPod().matches("SDPZU")  ){
				//Command based on Sujatha mail "PLS CLEAR -- SAFEEN PEARL 22301 (BALT)"
				/* emptyThcCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
				invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_EMPTY_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased); */
			}
			//////////IMCO+OOG special in FLS & rate check///////////
			if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
				imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
				imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
			}
			//FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE
			
			if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL")  || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
				flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
				flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
				flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
				flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
				flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
			}
			
			if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
				flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
			}

			//////////TANK SURCHARGE special in FLS & rate check///////////
			if(invoiceGenerateRes.getSpecial().equals("TANK SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("TANK SURCHARGE")){
				tankSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0077",isIsoBased);
			}

			//////////ENTRY EXIT SURCHARGE special in FLS & rate check///////////
			if(invoiceGenerateRes.getSpecial().equals("ENTRY AND EXIT SURCHARGE") || invoiceGenerateRes.getSubmitBillingTerms().equals("ENTRY AND EXIT SURCHARGE")){
				entryexitSurchargeCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0085",isIsoBased);
			}

			String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
			String slotCheck="";
			if (slotssfCheck.equals("BA1000")) {
				// String slotCheck =
				// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
				LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
				String remarks=jdbcTemplate.queryForObject(InvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
				if(remarks != null && remarks.toLowerCase().contains("bundle")){
					 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
						if(count >0){
						slotCheck="GREEN";
						}else{
							slotCheck="RED";
						}
					
				}else{
				 slotCheck = getSlotStatusView(loadingSummaryContainerBean);
				}
				String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
				String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//				String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//				String odoCheck = checkOdoRate(invoiceGenerateRes);
				String otfrCheck = "pass";
				if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
					otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				Boolean invgen = true;
				//anandh - 26-06-2017
				// Code added 10.11.15 for REFER check
				if (!"pass".equals(msg) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("Yes");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (!"pass".equals(referCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("REFER");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}/* else if (!"pass".equals(referImcoCheck)) {
					invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
					invoiceGenerateRes.setCheckalt(true);
				}*/  if (!"pass".equals(oogCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("OOG");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (!"pass".equals(ricecargoCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (!"pass".equals(oogHalfHeight) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}					
				 if (!"pass".equals(oogCheckLumpsum) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(oogThcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(umqThcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(umqIPACheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(hmdThcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(umqPhcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (!"GREEN".equals(slotCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode(slotCheck);
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (!"NoNeed".equals(imcoCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("IMCO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}
//				if (!"NoNeed".equals(odoCheck) && invgen) {
//					invoiceGenerateRes.setSubmitDisableMode("ODO");
//					invoiceGenerateRes.setCheckalt(true);
//					invgen = false;
//				}
				if( (!"pass".equals(oogSurchargeCheck)) && invgen){
					invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("OTFR");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if ((!"NoNeed".equals(imco51Check)) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("IMCO51");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} /*if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} */ if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (invgen && !"pass".equals(breakBulk)) {
					invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (invgen && !"pass".equals(lumpsum)) {
					invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if((!"pass".equals(mtContChargeCheck)) && invgen){
					invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if((!"pass".equals(emptyThcCheck)) && invgen){
					invoiceGenerateRes.setSubmitDisableMode("MTTHCCHARGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
					invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if( invgen && (!invoiceGenerateRes.getQuoteCurrency().equals("USD") && (invoiceGenerateRes.getQuoteCurrencyExRate()==null || invoiceGenerateRes.getQuoteCurrencyExRate().isEmpty()) ) ){
					invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
					invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
					invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
					invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
		        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
		        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } /* if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }*/  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } 
				/*
				 * if(invgen && ( ((invoiceGenerateRes.getSubmitBillingTerms().
				 * equalsIgnoreCase("Diff Ex.Vsls")) &&
				 * (!invoiceGenerateRes.getSubmitQuotContainerType().
				 * equalsIgnoreCase("Diff Ex.Vsls") &&
				 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
				 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
				 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
				 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
				 * if(invgen && ( (
				 * (!invoiceGenerateRes.getSubmitBillingTerms().
				 * equalsIgnoreCase("Diff Ex.Vsls")) &&
				 * (invoiceGenerateRes.getSubmitQuotContainerType().
				 * equalsIgnoreCase("Diff Ex.Vsls") ||
				 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
				 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
				 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
				 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
				 */
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } 
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        } 
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (!invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("JV TBL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("JV TBL"))  && (invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("JV TBL")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("JV TBL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("PALLET WIDE") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("PALLET WIDE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("PALLET WIDE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("QATALUM CARGO") && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("QATALUM CARGO")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("QATALUM CARGO");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER+OOG"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER+OOG")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("REEFEROOG");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER SPECIAL RATE")) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("REEFERSPECIALRATE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( (invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") && !invoiceGenerateRes.getTsJalAct()) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }  if(invgen && ( ( ( !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT") || invoiceGenerateRes.getTsJalAct()) ) ) ){
		        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		        }
		        
		        
		        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
		            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
		     //   }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
		        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
    
		            if(invoiceGenerateRes.getSubmitWoNo()==null){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
		            }
		            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
		            }
		            
		            Boolean sailingDatePOLISOCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAME_ISO_SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
		            
					Boolean sailingDateCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
					
					if (!sailingDatePOLISOCheck && !sailingDateCheck) {
		            	invoiceGenerateRes.setSubmitDisableMode("HAPSAILINGDATEMISMATCH");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
		        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
		        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
		        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
		        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
		        	
		            if(invoiceGenerateRes.getSubmitWoNo()==null){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
		            }
		            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
		            } 
		        }  if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
			        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            } 
			        }
//		        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//		        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//		        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//		        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//		        	
//		            if(invoiceGenerateRes.getSubmitWoNo()==null){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//		            }
//		            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//		            } 
//		        } 
		        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
		            
		            if(invoiceGenerateRes.getSubmitWoNo()==null){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
		            }
		            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//		            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
		            }
		        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
		        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
		        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
		        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
		        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
	                	////////to allow galex sectors/////////////////////////////////
	                } else {
		        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
		        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
		        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
		        				/////to allow direct quotation only for QAHMD ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
		        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
		        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
		                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
		                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
		                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
		                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
		                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for China to Germany and vice versa/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
			                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
			                } else {
		                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
		                    	invoiceGenerateRes.setCheckalt(true);
		                    	invgen = false;
		                    }
		        		}
		        	}
		        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
		            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
		                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
		                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
		                	   /////to allow direct quotation only for QAHMD ports with certain shipment terms
		                } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
	        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
	                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
	        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
	                    } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
		                	   /////to allow direct quotation only for VNSGN|VNITC ports with certain shipment terms
		                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
	        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
	                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
		                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
		                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
		                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
		                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
		                	/////to pick direct quotation for FPL subslot/////////////
		                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
		                	/////to pick direct quotation for China to Germany and vice versa/////////////
		                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
		                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
		                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
		                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
		                } else if((invoiceGenerateRes.getSpecial().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"))  
		                		&& invoiceGenerateRes.getSubmitQuotContainerType().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
		                	/////to pick direct quotation for T/S ON CUSTOMER ACCOUNT AND T/S CARGO special and quotation container type /////////////
		                } else {
		                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
		                    } else {
		                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
				        		invoiceGenerateRes.setCheckalt(true);
				        		invgen = false;
		                    }
		                }
		            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
		                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
		                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
	                        invgen = false;
		                }

		            }
		        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
		        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
		                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
	                        invgen = false;
		                } else {
		                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
		                    }
		                }

		            }
		        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
		        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
	                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
	                    } else {
	                    	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
	                    }
	                } else {
	                	invoiceGenerateRes.setCheckalt(true);
                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
                        invgen = false;
	                }
		        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
		        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
	        		invoiceGenerateRes.setCheckalt(true);
	        		invgen = false;
		        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(ningBoTHCCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(cntaoTHCCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(portsudanTHCCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(tankSurchargeCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("TANKSURCHARGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(entryexitSurchargeCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("ENTRYEXITSURCHARGE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(imco_IGThcCheck) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				}

				//Comment due to time delaying by Kishore
				/*
				if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
					Boolean checkHmmWOGrpInv = false;
					if(isIsoBased){
						checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
					}else{
						checkHmmWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
					}
					if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
						invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;							
					}else{
						List<Map<String, Object>> altrRows = jdbcTemplate
								.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
						for (Map row1 : altrRows) {
							if (row1.get("bl_no") != null) {
								InvoiceGenerationValue invGenVal= invoiceGenerateVal;
								invGenVal.setPol("");
								invGenVal.setPod("");
								InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
								if(rsBean != null && rsBean.getCheckalt()==true){
									invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
									invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
									invgen = false;	
									break;										
								}
							}
						}
					}
				}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HAP") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
					Boolean checkHapWOGrpInv = false;
					if(isIsoBased){
						checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
					}else{
						checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.HAP_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
					}
					if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
						invoiceGenerateRes.setSubmitDisableMode("HAPGROUPCHECK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;							
					}else{
						List<Map<String, Object>> altrRows = new ArrayList<>();
						if(invoiceGenerateRes.getBlSector().matches("SPM|STS")) {
							altrRows = jdbcTemplate
									.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
						}else {
							altrRows = jdbcTemplate
									.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));								
						}
						for (Map row1 : altrRows) {
							if (row1.get("bl_no") != null) {
								InvoiceGenerationValue invGenVal= invoiceGenerateVal;
								invGenVal.setPol("");
								invGenVal.setPod("");
								InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
								if(rsBean != null && rsBean.getCheckalt()==true){
									invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
									invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
									invgen = false;	
									break;										
								}
							}
						}
					}
				}
				if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") && invoiceGenerateRes.getSubmitWoNo()!=null && !invoiceGenerateRes.getSubmitWoNo().isEmpty() ) {
					Boolean checkHapWOGrpInv = false;
					if(isIsoBased){
						checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
					}else{
						checkHapWOGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getMlo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
					}
					if(checkHapWOGrpInv!=null && checkHapWOGrpInv==false){
						invoiceGenerateRes.setSubmitDisableMode("GSLINECHECK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;							
					} else {
						List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(invoiceGenerateVal.getVoyageId(),
								invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitMlo(), invoiceGenerateRes.getSubmitWoNo()));

						for (Map row1 : altrRows) {
							if (row1.get("bl_no") != null) {
								InvoiceGenerationValue invGenVal = invoiceGenerateVal;
								invGenVal.setPol("");
								invGenVal.setPod("");
								InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"), quotPayer);
								if (rsBean.getCheckalt() == true) {
									invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
									invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
									invgen = false;
									break;
								}
							}
						}
					}
				}
				*/
				//Comment due to time delaying by Kishore
				
				/*
				String blPolISO = jdbcTemplate.queryForObject(InvoiceGenerateQuery.get_port_iso,new Object[]{ invoiceGenerateRes.getSubmitPol() },String.class);
				if (invgen && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && (blPolISO.matches("AEJEA|INNSA|INMUN|SAJED")  ) ) {
					Boolean checkOneOffGrpInv = false;
					if(isIsoBased){
						checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
					}else{
						checkOneOffGrpInv = jdbcTemplate.queryForObject(InvoiceGenerateQuery.ONE_OFF_GROUP_INV_QUOT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno(),invoiceGenerateVal.getVoyageId() },Boolean.class);
					}
					if(checkOneOffGrpInv!=null && checkOneOffGrpInv==false){
						invoiceGenerateRes.setSubmitDisableMode("ONEOFFGROUPCHECK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;							
					}else {
						List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_ONEOFF(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno() ));
						for (Map row1 : altrRows) {
							if (row1.get("bl_no") != null) {
								InvoiceGenerationValue invGenVal= invoiceGenerateVal;
								invGenVal.setPol("");
								invGenVal.setPod("");
								InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
								if(rsBean != null && rsBean.getCheckalt()==true){
									invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
									invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
									invgen = false;	
									break;										
								}
							}
						}
					}
				}
				*/ 
				if (!"pass".equals(flexiWhiteSpirit) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(flexiBaseOil) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(flexiBitumen) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(flexiFurnaceOil) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (!"pass".equals(flexiGeneral) && invgen) {
					invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
					invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
					invoiceGenerateRes.setCheckalt(true);
					invgen = false;
				} if(invgen) {
					invoiceGenerateRes.setSubmitDisableMode("No");
					invoiceGenerateRes.setCheckalt(false);
				}

			}
		}
		}
		} 
			 

	} catch (Exception e) {
		e.printStackTrace();
	}
	return invoiceGenerateRes;
}


}
