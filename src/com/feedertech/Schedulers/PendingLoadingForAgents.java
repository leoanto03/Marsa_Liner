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
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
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



@Component("PendingLoadingForAgents")
public class PendingLoadingForAgents extends MailUtility {


	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.PendingLoading.ForAgents}")
	public void setScheduleId(String val) {
		PendingLoadingForAgents.scheduleId = val;
	}
	
	

	public void runScheduleJob() throws Exception {
		Connection conn = null;
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;

		try {
			System.out.println("PendingLoadingForAgents ####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();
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
			psl.setString(2, "Pending Loading For Agents scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			// boolean flag = false;
			String date = null;
			String path = ConfigurationProps.exportFilesPath;
			PreparedStatement ps2 = conn
					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

		 	String query = "delete from temp_pending_agents";
			Statement stq = conn.createStatement();
			stq.executeUpdate(query);
			stq.close();

			String loadquery = " insert into temp_pending_agents select vessel,VOYAGE_ID,sector_id sector,LOADING_ID,BL_NO, pol,POT,POT2,POT3,POT4,pod,FPOD,POL_SEQ,customer,PAYER,slot,sub_slot,  "
					+ "    SAILING_DT, approved_dt,    "
					+ "   M20,M40,M45,D20,D40	,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI_20,FLEXI_40	,IMco_20,IMco_40 ,   "
					+ "  OOG_SLOT_LOSS,no_of_teus TEUS,REMARKS,STACK_TYPE,SPECIAL,fls_shipment_terms SHIPMENT,quotation_shipment_terms,FLAG,TWNTYS,FORTYS,QUOTATION_NO,MISSING_SC,SLOT_STATUS,   "
					+ " V_D20,V_D40,V_DI20,V_DI40,V_R20,V_R40,V_OOG20,V_OOG40,V_M20,V_M40,LOCATION,approved_by,PERSON_IN_CHARGE,no_of_days_delayed from vw_pbl_agents()   "
					+ "  where LOCATION = 'SINGAPORE' and  approved_dt ::date <= now()::date-1 ";
			
			Statement stq1 = conn.createStatement();
			stq1.executeUpdate(loadquery);
			stq1.close();


			PreparedStatement psEmail = null;
			ResultSet rsEmail = null;

			psEmail = conn.prepareStatement("select distinct pol,LOCATION from temp_pending_agents order by pol,LOCATION");
			rsEmail = psEmail.executeQuery();

			while (rsEmail.next()) {

				String finalquery =" select vessel,VOYAGE_ID,sector  ,LOADING_ID,BL_NO, pol,POT,POT2,POT3,POT4,pod,FPOD,POL_SEQ,customer,PAYER,slot,sub_slot, " +
						  " to_char(SAILING_DT,'dd/mm/yyyy') SAILING_DT,to_char(approved_dt,'dd/mm/yyyy') approved_dt, "+
						  "  M20,M40,M45,D20,D40	,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI_20,FLEXI_40	,IMco_20,IMco_40 ,   "+
						  " OOG_SLOT_LOSS,  TEUS,REMARKS,STACK_TYPE,SPECIAL,  SHIPMENT,quotation_shipment_terms,FLAG,TWNTYS,FORTYS,QUOTATION_NO,MISSING_SC,SLOT_STATUS,    "+
						  " V_D20,V_D40,V_DI20,V_DI40,V_R20,V_R40,V_OOG20,V_OOG40,V_M20,V_M40,LOCATION,approved_by,PERSON_IN_CHARGE,no_of_days_delayed from temp_pending_agents where pol= ? and LOCATION =?  order by no_of_days_delayed desc ";
				PreparedStatement pst3 = conn.prepareStatement(finalquery);
				pst3.setString(1, rsEmail.getString(1));
				pst3.setString(2, rsEmail.getString(2));

				ResultSet rs3 = pst3.executeQuery();
				createExceltomail(rs3, date,conn, path);
			}
			
			 psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Pending Loading For Agents scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
				
			System.out.println("PendingLoadingForAgents####COMPLETED####");
		} catch (Exception e) {
			System.out.println("PendingLoadingForAgents####ERROR####");
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;

		}finally{
			conn.close();
		}
	}

	private static String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}


	public static void  createExceltomail(ResultSet rs, String date, Connection conn, String path)
			throws Exception {

		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet1 = wb.createSheet("Pending BL");
		sheet1.setZoom(4, 5);
		XSSFRow header = sheet1.createRow((short) 0);
		XSSFCellStyle style = wb.createCellStyle();
		XSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		XSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Pending BL");

		sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 30));

		// HSSFFooter footer = sheet1.getFooter();
		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
		// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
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

		XSSFCellStyle dateCellStyle = wb.createCellStyle();

		XSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

				String pol="";
				String location="";

			 while(rs.next()){

						hssfRow = sheet1.createRow((short) p1);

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
						pol = rs.getString("POL");

						cell = hssfRow.createCell((short) 6);
						cell.setCellValue(rs.getString("POT"));

						cell = hssfRow.createCell((short) 7);
						cell.setCellValue(rs.getString("POT2"));

						cell = hssfRow.createCell((short) 8);
						cell.setCellValue(rs.getString("POT3"));

						cell = hssfRow.createCell((short) 9);
						cell.setCellValue(rs.getString("POT4"));

						cell = hssfRow.createCell((short) 10);
						cell.setCellValue(rs.getString("POD"));

						cell = hssfRow.createCell((short) 11);
						cell.setCellValue(rs.getString("FPOD"));

						cell = hssfRow.createCell((short) 12);
						cell.setCellValue(rs.getInt("POL_SEQ"));

						cell = hssfRow.createCell((short) 13);
						cell.setCellValue(rs.getString("customer"));

						cell = hssfRow.createCell((short) 14);
						cell.setCellValue(rs.getString("PAYER"));

						cell = hssfRow.createCell((short) 15);
						cell.setCellValue(rs.getString("SLOT"));

						cell = hssfRow.createCell((short) 16);
						cell.setCellValue(rs.getString("SUB_SLOT"));


						System.out.println("Sail Dt="+rs.getString("SAILING_DT"));
						Date today = dt1.parse(rs.getString("SAILING_DT"));


						cell = hssfRow.createCell((short) 17);
						cell.setCellValue(today);
						cell.setCellStyle(dateCellStyle);

						Date today1 = dt1.parse(rs.getString("APPROVED_DT"));

						cell = hssfRow.createCell((short) 18);
						cell.setCellValue(today1);
						cell.setCellStyle(dateCellStyle);

						cell = hssfRow.createCell((short) 19);
						cell.setCellValue(rs.getString("no_of_days_delayed"));

						cell = hssfRow.createCell((short) 20);
						cell.setCellValue(rs.getString("QUOTATION_NO"));

						cell = hssfRow.createCell((short) 21);
						cell.setCellValue(rs.getString("MISSING_SC"));

						cell = hssfRow.createCell((short) 22);
						cell.setCellValue(rs.getString("PERSON_IN_CHARGE"));


						cell = hssfRow.createCell((short) 23);
						cell.setCellValue(rs.getString("SLOT_STATUS"));


						cell = hssfRow.createCell((short) 24);
						cell.setCellValue(rs.getInt("M20"));

						cell = hssfRow.createCell((short) 25);
						cell.setCellValue(rs.getInt("M40"));

						cell = hssfRow.createCell((short) 26);
						cell.setCellValue(rs.getInt("M45"));

						cell = hssfRow.createCell((short) 27);
						cell.setCellValue(rs.getInt("D20"));

						cell = hssfRow.createCell((short) 28);
						cell.setCellValue(rs.getInt("D40"));

						cell = hssfRow.createCell((short) 29);
						cell.setCellValue(rs.getInt("D45"));

						cell = hssfRow.createCell((short) 30);
						cell.setCellValue(rs.getInt("R20") );

						cell = hssfRow.createCell((short) 31);
						cell.setCellValue(rs.getInt("R40"));

						cell = hssfRow.createCell((short) 32);
						cell.setCellValue(rs.getInt("OOG20"));

						cell = hssfRow.createCell((short) 33);
						cell.setCellValue(rs.getInt("OOG40"));

						cell = hssfRow.createCell((short) 34);
						cell.setCellValue(rs.getInt("RI20"));

						cell = hssfRow.createCell((short) 35);
						cell.setCellValue(rs.getInt("RI40"));

						cell = hssfRow.createCell((short) 36);
						cell.setCellValue(rs.getInt("MH40"));

						cell = hssfRow.createCell((short) 37);
						cell.setCellValue(rs.getInt("DH40"));

						cell = hssfRow.createCell((short) 38);
						cell.setCellValue(rs.getInt("RH40"));

						cell = hssfRow.createCell((short) 39);
						cell.setCellValue(rs.getInt("DI20"));

						cell = hssfRow.createCell((short) 40);
						cell.setCellValue(rs.getInt("DI40"));

						cell = hssfRow.createCell((short) 41);
						cell.setCellValue(rs.getInt("MI20"));

						cell = hssfRow.createCell((short) 42);
						cell.setCellValue(rs.getInt("MI40"));

						cell = hssfRow.createCell((short) 43);
						cell.setCellValue(rs.getInt("FLEXI_20"));

						cell = hssfRow.createCell((short) 44);
						cell.setCellValue(rs.getInt("FLEXI_40"));

						cell = hssfRow.createCell((short) 45);
						cell.setCellValue(rs.getInt("IMCO_20"));

						cell = hssfRow.createCell((short) 46);
						cell.setCellValue(rs.getInt("IMCO_40"));

						cell = hssfRow.createCell((short) 47);
						cell.setCellValue(rs.getInt("OOG_SLOT_LOSS"));

						cell = hssfRow.createCell((short) 48);
						cell.setCellValue(rs.getInt("TEUS"));

						cell = hssfRow.createCell((short) 49);
						cell.setCellValue(rs.getString("REMARKS"));

						cell = hssfRow.createCell((short) 50);
						cell.setCellValue(rs.getString("STACK_TYPE"));

						cell = hssfRow.createCell((short) 51);
						cell.setCellValue(rs.getString("SPECIAL"));

						cell = hssfRow.createCell((short) 52);
						cell.setCellValue(rs.getString("SHIPMENT"));

						cell = hssfRow.createCell((short) 53);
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
						cell = hssfRow.createCell((short) 54);
						cell.setCellValue("");
			            }else{
						cell = hssfRow.createCell((short) 54);
						cell.setCellValue(shiptermMsg);
			            }

						//

						cell = hssfRow.createCell((short) 55);
						cell.setCellValue(rs.getInt("FLAG"));

						cell = hssfRow.createCell((short) 56);
						cell.setCellValue(rs.getInt("TWNTYS"));

						cell = hssfRow.createCell((short) 57);
						cell.setCellValue(rs.getInt("FORTYS"));



						cell = hssfRow.createCell((short) 58);
						cell.setCellValue(rs.getInt("V_M20"));

						cell = hssfRow.createCell((short) 59);
						cell.setCellValue(rs.getInt("V_M40"));

						cell = hssfRow.createCell((short) 60);
						cell.setCellValue(rs.getInt("V_D20"));

						cell = hssfRow.createCell((short) 61);
						cell.setCellValue(rs.getInt("V_D40"));

						cell = hssfRow.createCell((short) 62);
						cell.setCellValue(rs.getInt("V_R20"));

						cell = hssfRow.createCell((short) 63);
						cell.setCellValue(rs.getInt("V_R40"));

						cell = hssfRow.createCell((short) 64);
						cell.setCellValue(rs.getInt("V_OOG20") );

						cell = hssfRow.createCell((short) 65);
						cell.setCellValue(rs.getInt("V_OOG40"));

						cell = hssfRow.createCell((short) 66);
						cell.setCellValue(rs.getInt("V_DI20"));

						cell = hssfRow.createCell((short) 67);
						cell.setCellValue(rs.getInt("V_DI40"));

						cell = hssfRow.createCell((short) 68);
						cell.setCellValue(rs.getString("LOCATION"));
						location=rs.getString("LOCATION");

						cell = hssfRow.createCell((short) 69);
						cell.setCellValue(rs.getString("approved_by"));
					p1++;
	 	}


		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		
		FileOutputStream fileOut = new FileOutputStream(path
				+ "Pending BL-"+location+"-"+pol+"-" + date + ".xlsx");
		wb.write(fileOut);
		fileOut.close();



		String toEmail="";
		String getemailquery = " select email from email_bank_service inner join port_master on port_code=sector_code where port_code= '"+pol+"'  " ;
		PreparedStatement psEmail1 =  conn.prepareStatement(getemailquery);
		ResultSet rsEmail1 = psEmail1.executeQuery();
		
		

		if("".equalsIgnoreCase(toEmail)){
			
			toEmail ="appsupport@marsaocean.com";
		}

		String[] toMailAddress =  getMailIdSeparate(toEmail) ;




				System.out.println(path);

				Email email = new Email();

				String from = "appsupport@marsaocean.com";

				/*if("SINGAPORE".equalsIgnoreCase(location)){
				String toCCMailIds = "pricing@feedertech.sg,sales@feedertech.sg,support@feedertech.sg";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				email.setCcEmailAddress(ccEmailAddress);
				}else{
				String toCCMailIds = "support@feedertech.sg";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
					email.setCcEmailAddress(ccEmailAddress);
				}*/

				email.setFromEmailAddress(from);
				email.setToEmailAddress(toMailAddress);

				StringBuffer st = new StringBuffer();

				st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
				st.append("\n\n\n Thanks,\n Team - marsashipping");

				email.setBodyText(st.toString());
				email.setSubject("Pending to be Invoiced "+location+"-"+pol);
				String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com" };
				email.setBccEmailAddress(bccMail);
				sendMail(email, path + "Pending BL-"+location+"-"+pol+"-" + date + ".xlsx");
				
				String finalstring="";
				for (int i = 0; i<toMailAddress.length; i++) {
					finalstring += toMailAddress[i]+",";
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

	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {

				XSSFRow row1 = sheet1.createRow((short) 1);
				// Or do it on one line.
				XSSFCellStyle style = wb.createCellStyle();
				setHeading(wb, style);

				XSSFCell cell = row1.createCell((short) 0);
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

				cell = row1.createCell((short) 6);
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
				cell.setCellValue("POT4");

				cell = row1.createCell((short) 10);
				cell.setCellStyle(style);
				cell.setCellValue("POD");

				cell = row1.createCell((short) 11);
				cell.setCellStyle(style);
				cell.setCellValue("FPOD");

				cell = row1.createCell((short) 12);
				cell.setCellStyle(style);
				cell.setCellValue("POL_SEQ");

				cell = row1.createCell((short) 13);
				cell.setCellStyle(style);
				cell.setCellValue("CUSTOMER");

				cell = row1.createCell((short) 14);
				cell.setCellStyle(style);
				cell.setCellValue("PAYER");

				cell = row1.createCell((short) 15);
				cell.setCellStyle(style);
				cell.setCellValue("SLOT");

				cell = row1.createCell((short) 16);
				cell.setCellStyle(style);
				cell.setCellValue("SUB SLOT");

				cell = row1.createCell((short) 17);
				cell.setCellStyle(style);
				cell.setCellValue("SAILING DT");

				cell = row1.createCell((short) 18);
				cell.setCellStyle(style);
				cell.setCellValue("APPROVED DT");

				cell = row1.createCell((short) 19);
				cell.setCellStyle(style);
				cell.setCellValue("NO OF DAYS DELAYED");

				cell = row1.createCell((short) 20);
				cell.setCellStyle(style);
				cell.setCellValue("QUOTATION_NO");

				cell = row1.createCell((short) 21);
				cell.setCellStyle(style);
				cell.setCellValue("MISSING_SC");

				cell = row1.createCell((short) 22);
				cell.setCellStyle(style);
				cell.setCellValue("PERSON IN CHARGE");

				cell = row1.createCell((short) 23);
				cell.setCellStyle(style);
				cell.setCellValue("SLOT STATUS");

				cell = row1.createCell((short) 24);
				cell.setCellStyle(style);
				cell.setCellValue("M20");

				cell = row1.createCell((short) 25);
				cell.setCellStyle(style);
				cell.setCellValue("M40");

				cell = row1.createCell((short) 26);
				cell.setCellStyle(style);
				cell.setCellValue("M45");

				cell = row1.createCell((short) 27);
				cell.setCellStyle(style);
				cell.setCellValue("D20");

				cell = row1.createCell((short) 28);
				cell.setCellStyle(style);
				cell.setCellValue("D40");

				cell = row1.createCell((short) 29);
				cell.setCellStyle(style);
				cell.setCellValue("D45");

				cell = row1.createCell((short) 30);
				cell.setCellStyle(style);
				cell.setCellValue("R20");

				cell = row1.createCell((short) 31);
				cell.setCellStyle(style);
				cell.setCellValue("R40");

				cell = row1.createCell((short) 32);
				cell.setCellStyle(style);
				cell.setCellValue("OOG20");

				cell = row1.createCell((short) 33);
				cell.setCellStyle(style);
				cell.setCellValue("OOG40");

				cell = row1.createCell((short) 34);
				cell.setCellStyle(style);
				cell.setCellValue("RI20");

				cell = row1.createCell((short) 35);
				cell.setCellStyle(style);
				cell.setCellValue("RI40");

				cell = row1.createCell((short) 36);
				cell.setCellStyle(style);
				cell.setCellValue("MH40");

				cell = row1.createCell((short) 37);
				cell.setCellStyle(style);
				cell.setCellValue("DH40");

				cell = row1.createCell((short) 38);
				cell.setCellStyle(style);
				cell.setCellValue("RH40");

				cell = row1.createCell((short) 39);
				cell.setCellStyle(style);
				cell.setCellValue("DI20");

				cell = row1.createCell((short) 40);
				cell.setCellStyle(style);
				cell.setCellValue("DI40");

				cell = row1.createCell((short) 41);
				cell.setCellStyle(style);
				cell.setCellValue("MI20");

				cell = row1.createCell((short) 42);
				cell.setCellStyle(style);
				cell.setCellValue("MI40");

				cell = row1.createCell((short) 43);
				cell.setCellStyle(style);
				cell.setCellValue("FLEXI 20");

				cell = row1.createCell((short) 44);
				cell.setCellStyle(style);
				cell.setCellValue("FLEXI 40");

				cell = row1.createCell((short) 45);
				cell.setCellStyle(style);
				cell.setCellValue("IM51 20");

				cell = row1.createCell((short) 46);
				cell.setCellStyle(style);
				cell.setCellValue("IM51 40");

				cell = row1.createCell((short) 47);
				cell.setCellStyle(style);
				cell.setCellValue("OOG SL");

				cell = row1.createCell((short) 48);
				cell.setCellStyle(style);
				cell.setCellValue("TOT TEUS");

				cell = row1.createCell((short) 49);
				cell.setCellStyle(style);
				cell.setCellValue("REMARKS");

			    cell = row1.createCell((short) 50);
				cell.setCellStyle(style);
				cell.setCellValue("STACK");

				cell = row1.createCell((short) 51);
				cell.setCellStyle(style);
				cell.setCellValue("SPECIAL");

				cell = row1.createCell((short) 52);
				cell.setCellStyle(style);
				cell.setCellValue("SHIP. TERM FLS");

				cell = row1.createCell((short) 53);
				cell.setCellStyle(style);
				cell.setCellValue("SHIP. TERM QUOT");

				cell = row1.createCell((short) 54);
				cell.setCellStyle(style);
				cell.setCellValue("SHIP. TERM MSG");

				cell = row1.createCell((short) 55);
				cell.setCellStyle(style);
				cell.setCellValue("FLAG");

				cell = row1.createCell((short) 56);
				cell.setCellStyle(style);
				cell.setCellValue("TWENTY'S");

				cell = row1.createCell((short) 57);
				cell.setCellStyle(style);
				cell.setCellValue("FORTY'S");

				cell = row1.createCell((short) 58);
				cell.setCellStyle(style);
				cell.setCellValue("VAR M20");

				cell = row1.createCell((short) 59);
				cell.setCellStyle(style);
				cell.setCellValue("VAR M40");

				cell = row1.createCell((short) 60);
				cell.setCellStyle(style);
				cell.setCellValue("VAR D20");

				cell = row1.createCell((short) 61);
				cell.setCellStyle(style);
				cell.setCellValue("VAR D40");

				cell = row1.createCell((short) 62);
				cell.setCellStyle(style);
				cell.setCellValue("VAR R20");

				cell = row1.createCell((short) 63);
				cell.setCellStyle(style);
				cell.setCellValue("VAR R40");

				cell = row1.createCell((short) 64);
				cell.setCellStyle(style);
				cell.setCellValue("VAR OOG20");

				cell = row1.createCell((short) 65);
				cell.setCellStyle(style);
				cell.setCellValue("VAR OOG40");

				cell = row1.createCell((short) 66);
				cell.setCellStyle(style);
				cell.setCellValue("VAR DI20");

				cell = row1.createCell((short) 67);
				cell.setCellStyle(style);
				cell.setCellValue("VAR DI40");

				cell = row1.createCell((short) 68);
				cell.setCellStyle(style);
				cell.setCellValue("LOCATION");

				cell = row1.createCell((short) 69);
				cell.setCellStyle(style);
				cell.setCellValue("APPROVED BY");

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
