package com.feedertech.Schedulers;

import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.salesmktg.transRevRpt.InvoiceApprovalBean;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportBean;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportDAO;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportQueryUtil;

@Component("PIARev")
public class PIARev extends MailUtility{

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	TransRevenueReportDAO resn;

	private static String scheduleId;
	@Value("${scheduler.PIARev}")
	public void setScheduleId(String val) {
		PIARev.scheduleId = val;
	}
	
	public void runScheduleJob() throws Exception {
		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;

		try {
			System.out.println("PIA_REV  ####START####");
			//conn = jdbcTemplate.getDataSource().getConnection();

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db,user,password);
			ResultSet rs = null;
			PreparedStatement pst = null;
			Statement stq = null;
			Statement stq1 = null;
			

			String query1 = "set datestyle to DMY";
			stq1 = conn.createStatement();
			stq1.executeUpdate(query1);
			stq1.close();
			
			String piaquery = "with tdl as ( select distinct roNum ,string_agg(shipmentterm,',') shipmentterm,string_agg(dischargedt,',') dischargedt, string_agg(vessel,',') vessel,string_agg(voyage,',') voyage from( "
							+ "	select distinct trim(rotation_number) as roNum,shipmentterm,dischargedt,vessel,voyage  from (select rotation_number , "
							+ "	created_dt,shipment_term as shipmentterm,exp_arrive_date as dischargedt,curr_vessel as vessel,curr_voyage as voyage "
							+ "	 from trans_discharge_load "
							+ "	where null_or_empty(rotation_number)=false and line_code='MARSALINER' and created_dt >= '2019-01-01' and rotation_number<>'-' and rotation_number<>'.' "
							+ "	and reversed is null "
							+ "	union all  select curr_rotation , created_dt,shipment_term as shipmentterm,exp_arrive_date as dischargedt,curr_vessel as vessel,curr_voyage as voyage from trans_discharge_load where null_or_empty(curr_rotation)=false and line_code='MARSALINER' "
							+ "	 and created_dt >= '2019-01-01' and curr_rotation<>'-' and curr_rotation<>'.'  and reversed is null ) as a order by 1 )t1 group by roNum), "
							+ "	pia as (select LTRIM(description, 'System Invoice Approval ') as roNumber from voyage_provi_alloc where description like 'System Invoice Approval%' ), "
							+ "	ro as (select NULLIF(regexp_replace(roNum, '[^0-9.]*','','g'), '') as roNum,shipmentterm,dischargedt,vessel,voyage from tdl where roNum not in (select roNumber from pia)) "
							+ "	select roNum,shipmentterm,dischargedt,vessel,voyage from ro where  roNum<>'' order by roNum";
			
			pst = conn.prepareStatement(piaquery);
			List<CommonUtilityBean> pialist = new ArrayList<>();
			rs = pst.executeQuery();
		//	List list=new ArrayList();
			jdbcTemplate.update(TransRevenueReportQueryUtil.DELETE_PIA_SCHEDULER_REASON);
			while (rs.next()) {
				 CommonUtilityBean pia = new  CommonUtilityBean();
				 String rotation = rs.getString("roNum");
				 
				 String shipmentterm = rs.getString("shipmentterm");
                 String dischargedt = rs.getString("dischargedt");
                 String vessel = rs.getString("vessel");
                 String voyage = rs.getString("voyage");
                // String revenue = "";


				TransRevenueReportBean bean= new TransRevenueReportBean();
					List<InvoiceApprovalBean> invoiceBean=null;
					bean.setRotation(rotation);
					bean.setLinecode("MARSALINER");
					bean.setVessel(vessel);
					bean.setVoyage(voyage);
					
					String checkrotation = "";
					//String query = TransRevenueReportQueryUtil.GET_PIA_REV;
					String revenue = jdbcTemplate.queryForObject(TransRevenueReportQueryUtil.GET_PIA_REV, new Object[] { rotation }, String.class);
					//invoiceBean=resn.invoiceApproval(bean);
					
					//if(invoiceBean.size()>0) {
						//if(invoiceBean.get(0).getReason() != null || "".equals(invoiceBean.get(0).getReason())){
							//String status=invoiceBean.get(0).getReason().replaceAll("<li>","");
							//status=status.replaceAll("</li>","\n");
							//if(!"".equalsIgnoreCase(status) && status != null){
								 pia = new  CommonUtilityBean();
								// String voyage = invoiceBean.get(0).getVoyage_id();
								// String vessel = voyage.substring(0, 4);
								 pia.setRotation(rotation);
								 pia.setReason(revenue);
								 pia.setVessel(vessel);
								 pia.setVoyage(voyage);
								 pia.setShipmentterm(shipmentterm);
                                 pia.setDischargedt(dischargedt);
								 pialist.add(pia);
								 System.out.println(revenue);
								 System.out.println(vessel);
								 System.out.println(voyage);
								 System.out.println(shipmentterm);
								 System.out.println(dischargedt);

								 
								 
								 //jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_PIA_SCHEDULER_REASON, new Object[] { rotation, "MARSALINER", status});
								 int seq = 0, value = 0;
								 List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransRevenueReportQueryUtil.GET_PIA_SCHEDULER_REASON_SEQ);
										for (Map<String, Object> row : rows) {
											seq = Integer.parseInt(row.get("SEQ_NO").toString());
										}

										value = jdbcTemplate.update(TransRevenueReportQueryUtil.INSERT_PIA_SCHEDULER_PIA, new Object[] { seq,rotation, "MARSALINER", revenue ,vessel,voyage,shipmentterm,dischargedt});
										if (value > 0)
											value = seq;
										//}
//							}else{
//							pia = new  CommonUtilityBean();
//							 pia.setRotation(rotation);
//							 pia.setVessel(vessel);
//							 pia.setVoyage(voyage);
//							 pia.setShipmentterm(shipmentterm);
//                             pia.setDischargedt(dischargedt);
//							 pia.setReason("Ready to generate the PIA");
//							 pialist.add(pia);
//						}
						
						
						
					//}
			}
				
			pst.close();
			rs.close();
			System.out.println("PIA_REV####COMPLETED####");
		} catch (Exception e) {
			System.out.println("PIA_REV ####ERROR####");
			e.printStackTrace();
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

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 4));

		// HSSFFooter footer = sheet1.getFooter();
		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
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



		
		for( CommonUtilityBean list1 : list){
			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(list1.getRotation());

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue("MARSALINER");
			
			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(list1.getVessel());
			
			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(list1.getVoyage());
			
			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(list1.getShipmentterm());
			
			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(list1.getDischargedt());

			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(list1.getReason());
			p1++;
		}

	
		FileOutputStream fileOut = new FileOutputStream(path
				+ " PIA_PendingToBeApproved_GFS_" + date + ".xls");
		wb.write(fileOut);
		fileOut.close();
		return "PIA_PendingToBeApproved_GFS_" + date + ".xls";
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
		cell.setCellValue("ROTATION NO");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("LINECODE");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("VESSEL");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("VOAYGE");
		
		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("SHIPMENT TERM");
		
		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("DISCHARGE DATE");
		
		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("REASON");
	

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