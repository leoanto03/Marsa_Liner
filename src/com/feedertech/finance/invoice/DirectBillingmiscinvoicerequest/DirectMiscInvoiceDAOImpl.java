package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;



import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.miscinvoicerequest.MiscInvoiceRequestQueryUtil;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;
@Repository
public class DirectMiscInvoiceDAOImpl implements DirectMiscInvoiceDAO {
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	
	@Override
	public List<DirectMiscInvoiceBean> getCountryList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<DirectMiscInvoiceBean> lCountryBean = jdbcTemplate.query
					(DirectMiscInvoiceQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(
							DirectMiscInvoiceBean.class));
			return lCountryBean;
		} catch (DataAccessException e) {
		e.printStackTrace();
		throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}

	}
	

	@Override
	public List<DirectMiscInvoiceBean> getActivityTypeList() {
		List<DirectMiscInvoiceBean> activityTypeList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			activityTypeList = jdbcTemplate.query(DirectMiscInvoiceQueryUtil.GET_ACTIVITY_TYPE_LIST,
					new BeanPropertyRowMapper<>(DirectMiscInvoiceBean.class));

		} catch (DataAccessException e) {
			////LOGGER.error("Error in get Acct Head", e);
		}
		return activityTypeList;
	}
	
	
	@Override
	public String getContainer(String containerNo, String disrotation) {
		
		String chk ="";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			
			chk = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.get_Container_Validation, new Object[]{containerNo, disrotation},String.class);
			
		}catch(Exception e)
		{
		//	e.printStackTrace();
		}
		
		return chk;
	}
	
	@Override
	public DirectMiscInvoiceBean checkFile(String refernceNo, String filename) {
		DirectMiscInvoiceBean MiscInvoiceRequestBean = new DirectMiscInvoiceBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String filePath = ConfigurationProps.exportFilesPath;                                  
		try {
			int count = 0;
			
			count = jdbcTemplate.queryForInt(DirectMiscInvoiceQueryUtil.Check_valid_file_name, refernceNo, filename); 

			if(count > 0){
				MiscInvoiceRequestBean.setSuccess(true);
				MiscInvoiceRequestBean.setFileName(filePath);
			}else{
				MiscInvoiceRequestBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return MiscInvoiceRequestBean;
	}
	
	
	

	@Override
	public boolean updateList(List<DirectMiscInvoiceBean> lbean1, String mloshtname, String activityType) 
	{
		boolean result=true;
		String path = ConfigurationProps.exportFilesPath;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");  
		Date date = new Date(); 
		String Date = formatter.format(date);
		
		 try{
			 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				
				String referenceNo="";
				referenceNo = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.GENERATE_CODE,String.class);
				
				String customerName = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.GET_CUSTOMER_NAME, new Object[] {mloshtname}, String.class);
				
				for(DirectMiscInvoiceBean lbean:lbean1){
					
					lbean.setCustomer(customerName);
				
					jdbcTemplate.update(DirectMiscInvoiceQueryUtil.save, new Object[]{
					 referenceNo, lbean.getSize(),lbean.getContainerNo(),lbean.getCustomerCode(),lbean.getPol(),
					 lbean.getDisc_rotation().substring(0,6),
					lbean.getImco(),lbean.getUnno(),lbean.getOog(),lbean.getTemp(),activityType,lbean.getCustomer()});
					
					

					
				}
				
				String filename = createExceltomail(lbean1, Date, path, referenceNo, activityType,mloshtname);
				
				Email email = new Email();
			 	String refNo = referenceNo;
				
				if (!refNo.isEmpty()) {
					//String[] approveEmailId = {""};
				//String[] approveEmailId = {"docs@iwsline.com","docs1@iwsline.com","opsm@iwsline.com","support@iwsline.com","sgopes@gmail.com","arockiaraj@paragondynamics.in"};
					String from = "appsupport@marsaocean.com";
					String[] approveEmailId = {"appsupport@marsaocean.com","support@paragondynamics.in","sgopes@gmail.com"};
					

					System.out.println("approveEmailId::::::::::::::VALIDATE_EMAIL::"+approveEmailId);
					String[] toMailAddress =(approveEmailId );
		
					email = new Email();
					email.setFromEmailAddress(from);
					email.setToEmailAddress(toMailAddress);

				}
				
				StringBuffer sb = new StringBuffer();
				

				sb.append("Dear Team,\n\n\n\n\n");
				
				sb.append("\n\n\n\n" + "Please find the attached Direct Billing Misc Invoice Output Report" + "\n\n");
				
				//sb.append("Regards" + "\n\n Paphos\n\n");

			
				email.setBodyHtml(sb.toString());
				email.setSubject( refNo + "- DIRECT MISC INVOICE -" + Date);


				MailUtility.sendMail(email, path + filename);
			
				result=true;
		 }catch(Exception e){
			 e.printStackTrace();
			 result=false;
			 return result;
		 }
		
		return result;
	}
	
	
	

	public String createExceltomail(List<DirectMiscInvoiceBean> lbean1, String Date, String path, String referenceNo, String activityType ,String mloshtname)
			throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("Direct MiscInvoiceRequest");
		sheet1.setZoom(4, 5);
		HSSFRow header = sheet1.createRow((short) 0);
		//sheet1.setDefaultRowHeight((short) 5);
		//sheet1.setDefaultColumnWidth((short) 10);
		
		
		
		HSSFCellStyle styleHeading = wb.createCellStyle();
				
		styleHeading.setAlignment(styleHeading.ALIGN_CENTER);
		styleHeading.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleHeading.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		styleHeading.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		styleHeading.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		styleHeading.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		styleHeading.setFillForegroundColor(HSSFColor.YELLOW.index);
		styleHeading.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		styleHeading.setFillPattern(styleHeading.SOLID_FOREGROUND);
		
		HSSFFont font = wb.createFont();
		styleHeading.setFont(font);
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 10);
				
		HSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(styleHeading);
		cell.setCellValue(referenceNo + "_DIRECT_MISC INVOICE OUTPUT REPORT");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 11));

		sheet1.setFitToPage(true);
		
		HSSFPrintSetup ps = sheet1.getPrintSetup();
	
		getheadings(sheet1, wb);
		HSSFRow hssfRow = null;

		HSSFCellStyle dateCellStyle = wb.createCellStyle();
		
		dateCellStyle.setAlignment(dateCellStyle.ALIGN_CENTER);
		dateCellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		dateCellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		dateCellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		dateCellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		dateCellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		//dateCellStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		//dateCellStyle.setFillPattern(dateCellStyle.SOLID_FOREGROUND);
		
		HSSFFont font1 = wb.createFont();
		dateCellStyle.setFont(font1);
		font1.setFontHeight((short) 100);
		font1.setFontName("Arial");
		//font1.setColor(HSSFColor.BLACK.index);
		//font1.setBoldweight(font1.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		
		HSSFCellStyle colorCellStyle = wb.createCellStyle();
		HSSFCellStyle colorCellStyle1 = wb.createCellStyle();


		HSSFFont redFont = wb.createFont();
		redFont.setColor(HSSFColor.RED.index);

		HSSFFont greenFont = wb.createFont();
		greenFont.setColor(HSSFColor.BLUE.index);

		colorCellStyle.setFont(redFont);
		colorCellStyle1.setFont(greenFont);
		
		String customerName = "";
		
												
		int p1 = 5;
			for(DirectMiscInvoiceBean bean : lbean1){
				
						hssfRow = sheet1.createRow((short) p1);
						
						String activityName = "";
						
						activityName = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.GET_ACTIVITY_NAME, 
								new Object[]{activityType},String.class);
						
						
					  HSSFCell cell1 = hssfRow.createCell((short) 0);
					  cell1.setCellValue(activityName);
					  cell1.setCellStyle(dateCellStyle);
																	
						cell1 = hssfRow.createCell((short) 1);
						cell1.setCellValue(mloshtname);
						cell1.setCellStyle(dateCellStyle);
						
						customerName = jdbcTemplate.queryForObject(MiscInvoiceRequestQueryUtil.GET_CUSTOMER_NAME, new Object[] {mloshtname}, String.class);
						
						System.out.println(mloshtname);
						cell1 = hssfRow.createCell((short) 2);
						cell1.setCellValue(customerName);
						cell1.setCellStyle(dateCellStyle);

						cell1 = hssfRow.createCell((short) 3);
						cell1.setCellValue(bean.getContainerNo());
						cell1.setCellStyle(dateCellStyle);

					
						
						String disrotation = bean.getDisc_rotation().substring(0,6);
						
						cell1 = hssfRow.createCell((short) 4);
						cell1.setCellValue(disrotation);
						cell1.setCellStyle(dateCellStyle);
						
					
						
						/*cell1 = hssfRow.createCell((short) 12);
						cell1.setCellValue(bean.getActivity_type());
						cell1.setCellStyle(dateCellStyle);*/
						
						p1++;
												
			}
			for (int i = 0; i < 20; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			int twentyType = 0;
			int fourtyType = 0;
			
			for(DirectMiscInvoiceBean obj : lbean1){
			
				
				int p2 = 2;
				//int typelength = 10;
				//int i=0;
				
			//while(i<typelength){
				
							
			hssfRow = sheet1.createRow((short) p2);
			
			/*String Activity_Type[]= {"ITT REQUEST", "DATA AMMENDMENT", "OUT OF LIST", "POD CHANGE", "STACK CHANGE",  
					"MISC SERVICE REQUEST", "LOAD/DISH DELETION","BULK TRANSFER","MECCRC REPAIR", "REFER REPAIRS"};
			*/
			
			/*	String sizeType=obj.getSize();
				String sizeOne = sizeType.substring(0,1);
				int sizeValue = Integer.parseInt(sizeOne);
				
				if(sizeValue==2){
				 twentyType = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.CHECK_ACTIVITYTYPE_COUNT_20, 
						new Object[]{referenceNo, activityType },Integer.class);
				}else{
				
				fourtyType = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.CHECK_ACTIVITYTYPE_COUNT_40, 
						new Object[]{referenceNo, activityType},Integer.class);
				}
				*/
			/*	String activityName = "";
				
				activityName = jdbcTemplate.queryForObject(DirectMiscInvoiceQueryUtil.GET_ACTIVITY_NAME, 
						new Object[]{activityType},String.class);
				
				
			HSSFCell cell2 = hssfRow.createCell((short) 0);
			cell2.setCellValue(activityName);
			cell2.setCellStyle(dateCellStyle);
			
			cell2 = hssfRow.createCell((short) 1);
			cell2.setCellValue("");
			cell2.setCellStyle(dateCellStyle);
			

			if(twentyType > 0){
				
			cell2 = hssfRow.createCell((short) 2);
			cell2.setCellValue(Integer.valueOf(twentyType));
			cell2.setCellStyle(dateCellStyle);
			
			}else{
				cell2 = hssfRow.createCell((short) 2);
				cell2.setCellValue("");
				cell2.setCellStyle(dateCellStyle);
			}

			if(fourtyType > 0){
				
			cell2 = hssfRow.createCell((short) 3);
			cell2.setCellValue(Integer.valueOf(fourtyType));
			cell2.setCellStyle(dateCellStyle);
			
			}else{
				cell2 = hssfRow.createCell((short) 3);
				cell2.setCellValue("");
				cell2.setCellStyle(dateCellStyle);
			}
			
			int total = twentyType+fourtyType;
			
			if(total > 0){
				
			cell2 = hssfRow.createCell((short) 4);
			cell2.setCellValue(total);
			cell2.setCellStyle(dateCellStyle);
			
			}else{
				cell2 = hssfRow.createCell((short) 4);
				cell2.setCellValue("");
				cell2.setCellStyle(dateCellStyle);
			}*/
			
			p2++;
			//i++;					
			//}
	}
	
			
		System.out.println( "Excel Created on: " +Date);											
		FileOutputStream fileOut = new FileOutputStream(path + "DirectMiscInvoice.xls");
		wb.write(fileOut);
		fileOut.close();
		return "DirectMiscInvoice.xls";
	}
	
	

	
	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

				HSSFRow row1 = sheet1.createRow((short) 4);
				row1.setHeight((short) 300); 
				HSSFCellStyle style = wb.createCellStyle();
								
				setHeading(wb, style);
				setHeadingborder(wb, style);

				
				HSSFCell cell = row1.createCell((short) 0);
				cell.setCellStyle(style);
				cell.setCellValue("ACTIVITY TYPE");
				
				cell = row1.createCell((short) 1);
				cell.setCellStyle(style);
				cell.setCellValue("CUSTOMER");
				
				cell = row1.createCell((short) 2);
				cell.setCellStyle(style);
				cell.setCellValue("CUSTOMER NAME");

				cell = row1.createCell((short) 3);
				cell.setCellStyle(style);
				cell.setCellValue("CONTAINER NO");
				
				cell = row1.createCell((short) 4);
				cell.setCellStyle(style);
				cell.setCellValue("DISCH ROTATION");


	}



	private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 10);
		//font.setFontHeight((short) 10);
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
		font.setFontHeightInPoints((short) 10);
		//font.setFontHeight((short) 10);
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

	
	
	@Override
	public List<DirectMiscInvoiceBean> getReferenceNoList() {
		List<DirectMiscInvoiceBean> referenceList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			referenceList = jdbcTemplate.query(DirectMiscInvoiceQueryUtil.GET_REFERENCE_NO_LIST,
					new BeanPropertyRowMapper<>(DirectMiscInvoiceBean.class));

		} catch (DataAccessException e) {
			////LOGGER.error("Error in get Acct Head", e);
		}
		return referenceList;
	}
	

	
	
	@Override
	public void insertFiles(String referenceNo, String filename, String path) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DirectMiscInvoiceQueryUtil.deletefileupload, new Object[] { referenceNo });

			jdbcTemplate.update(DirectMiscInvoiceQueryUtil.INSERT_FILES, new Object[] { referenceNo, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}


}