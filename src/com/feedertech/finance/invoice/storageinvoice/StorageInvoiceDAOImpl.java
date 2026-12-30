package com.feedertech.finance.invoice.storageinvoice;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.country.CommonMsgUtil;
import com.feedertech.master.user.UserDetail;
@Repository
public class StorageInvoiceDAOImpl implements StorageInvoiceDAO {
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Override
	public boolean delete(String subGrpAcctCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		int valueFile = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//AccountHeadMasterBean objAccountHeadMasterBean = getAccountHeadValue(subGrpAcctCode);
			value = jdbcTemplate.update(StorageInvoiceQueryUtil.Delete, subGrpAcctCode);
			valueFile = jdbcTemplate.update(StorageInvoiceQueryUtil.Delete_file, subGrpAcctCode);
			
		} catch (DataAccessException e) {
		//	//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return issucces;
	}
	@Override
	public List<StorageInvoiceBean> getCountryList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<StorageInvoiceBean> lCountryBean = jdbcTemplate.query
					(StorageInvoiceQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(
					StorageInvoiceBean.class));
			return lCountryBean;
		} catch (DataAccessException e) {
		e.printStackTrace();
		throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}

	}

	@Override
	public boolean updateList(List<StorageInvoiceBean> lbean1, String pic,String mloshtname, String activityType) 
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
				referenceNo = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GENERATE_CODE,String.class);
				
				String customerName = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GET_CUSTOMER_NAME, new Object[] {mloshtname}, String.class);
				
				for(StorageInvoiceBean lbean:lbean1){
					
					lbean.setCustomer(customerName);
				
					jdbcTemplate.update(StorageInvoiceQueryUtil.save, new Object[]{
					 referenceNo, lbean.getSize(),lbean.getContainerNo(),lbean.getCustomerCode(),lbean.getPol(),
					lbean.getPod(),lbean.getPot(),lbean.getLoad_rotation().substring(0,6),lbean.getDisc_rotation().substring(0,6),
					lbean.getImco(),lbean.getUnno(),lbean.getOog(),lbean.getTemp(),activityType,pic,lbean.getCustomer()});
					
					lbean.setRefernceNo(referenceNo);
		 			 							  		 
				}
				
				String filename = createExceltomail(lbean1, Date, path, referenceNo, activityType);
				
				Email email = new Email();
			 	String refNo = referenceNo;
				
				if (!refNo.isEmpty()) {
					//String[] approveEmailId = {""};
					String[] approveEmailId = {"support@paragondynamics.in"};
					System.out.println("approveEmailId::::::::::::::VALIDATE_EMAIL::"+approveEmailId);
					String[] toMailAddress =(approveEmailId );
					email = new Email();
					//email.setFromEmailAddress(approveEmailId);
					email.setToEmailAddress(toMailAddress);
				}
				
				StringBuffer sb = new StringBuffer();
				

				sb.append("Dear Team,\n\n\n\n\n");
				
				sb.append("\n\n\n\n" + "Please find the attached Misc Invoice Output Report" + "\n\n");
				
				//sb.append("Regards" + "\n\n Paphos\n\n");

			
				email.setBodyHtml(sb.toString());
				email.setSubject( refNo + "- MISC INVOICE REQUEST -" + Date);


				MailUtility.sendMail(email, path + filename);
			
				result=true;
		 }catch(Exception e){
			 e.printStackTrace();
			 result=false;
			 return result;
		 }
		
		return result;
	}
	
	@Override
	public String getDuplicateContainer(String containerNo, String discrotation, String cust1) {
		
		String chk ="";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			
			chk = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.get_Container_Duplication, new Object[]{containerNo, discrotation, cust1 },String.class);
			
		}catch(Exception e)
		{
		//	e.printStackTrace();
		}
		
		return chk;
	}
	
	@Override
	public String getContainer(String containerNo, String disrotation) {
		
		String chk ="";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try{
			
			chk = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.get_Container_Validation, new Object[]{containerNo, disrotation},String.class);
			
		}catch(Exception e)
		{
		//	e.printStackTrace();
		}
		
		return chk;
	}
	
	
	public String createExceltomail(List<StorageInvoiceBean> lbean1, String Date, String path, String referenceNo, String activityType)
			throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("StorageInvoice");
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
		cell.setCellValue(referenceNo + "_MISC INVOICE OUTPUT REPORT");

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
			for(StorageInvoiceBean bean : lbean1){
				
						hssfRow = sheet1.createRow((short) p1);
																	
						HSSFCell cell1 = hssfRow.createCell((short) 0);
						cell1.setCellValue(bean.getCustomerCode());
						cell1.setCellStyle(dateCellStyle);
						
						customerName = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GET_CUSTOMER_NAME, new Object[] {bean.getCustomerCode()}, String.class);
						
						
						cell1 = hssfRow.createCell((short) 1);
						cell1.setCellValue(customerName);
						cell1.setCellStyle(dateCellStyle);

						cell1 = hssfRow.createCell((short) 2);
						cell1.setCellValue(bean.getContainerNo());
						cell1.setCellStyle(dateCellStyle);

						cell1 = hssfRow.createCell((short) 3);
						cell1.setCellValue(bean.getSize());
						cell1.setCellStyle(dateCellStyle);

						cell1 = hssfRow.createCell((short) 4);
						cell1.setCellValue(bean.getPol());
						cell1.setCellStyle(dateCellStyle);

						cell1 = hssfRow.createCell((short) 5);
						cell1.setCellValue(bean.getPot());
						cell1.setCellStyle(dateCellStyle);
						
						cell1 = hssfRow.createCell((short) 6);
						cell1.setCellValue(bean.getPod());
						cell1.setCellStyle(dateCellStyle);
						
						String disrotation = bean.getDisc_rotation().substring(0,6);
						
						cell1 = hssfRow.createCell((short) 7);
						cell1.setCellValue(disrotation);
						cell1.setCellStyle(dateCellStyle);
						
						String loadrotation = bean.getLoad_rotation().substring(0,6); 
						
						cell1 = hssfRow.createCell((short) 8);
						cell1.setCellValue(loadrotation);
						cell1.setCellStyle(dateCellStyle);
						
						cell1 = hssfRow.createCell((short) 9);
						cell1.setCellValue(bean.getImco());
						cell1.setCellStyle(dateCellStyle);
						
						cell1 = hssfRow.createCell((short) 10);
						cell1.setCellValue(bean.getUnno());
						cell1.setCellStyle(dateCellStyle);
						
						cell1 = hssfRow.createCell((short) 11);
						cell1.setCellValue(bean.getOog());
						cell1.setCellStyle(dateCellStyle);
						
						cell1 = hssfRow.createCell((short) 12);
						cell1.setCellValue(bean.getTemp());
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
			
			for(StorageInvoiceBean obj : lbean1){
			
				
				int p2 = 2;
				//int typelength = 10;
				//int i=0;
				
			//while(i<typelength){
				
							
			hssfRow = sheet1.createRow((short) p2);
			
			/*String Activity_Type[]= {"ITT REQUEST", "DATA AMMENDMENT", "OUT OF LIST", "POD CHANGE", "STACK CHANGE",  
					"MISC SERVICE REQUEST", "LOAD/DISH DELETION","BULK TRANSFER","MECCRC REPAIR", "REFER REPAIRS"};
			*/
			
				String sizeType=obj.getSize();
				String sizeOne = sizeType.substring(0,1);
				int sizeValue = Integer.parseInt(sizeOne);
				
				if(sizeValue==2){
				 twentyType = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.CHECK_ACTIVITYTYPE_COUNT_20, 
						new Object[]{referenceNo, activityType,obj.getSize() },Integer.class);
				}else{
				
				fourtyType = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.CHECK_ACTIVITYTYPE_COUNT_40, 
						new Object[]{referenceNo, activityType,obj.getSize()},Integer.class);
				}
				
				String activityName = "";
				
				activityName = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GET_ACTIVITY_NAME, 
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
			}
			
			p2++;
			//i++;					
			//}
	}
	
			
		System.out.println( "Excel Created on: " +Date);											
		FileOutputStream fileOut = new FileOutputStream(path + "storagediscrepancycheck.xlsx");
		wb.write(fileOut);
		fileOut.close();
		return "storagediscrepancycheck.xlsx";
	}

	
	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

				HSSFRow row1 = sheet1.createRow((short) 4);
				row1.setHeight((short) 300); 
				HSSFCellStyle style = wb.createCellStyle();
								
				setHeading(wb, style);
				setHeadingborder(wb, style);

				HSSFCell cell = row1.createCell((short) 0);
				cell.setCellStyle(style);
				cell.setCellValue("CUSTOMER");
				
				cell = row1.createCell((short) 1);
				cell.setCellStyle(style);
				cell.setCellValue("CUSTOMER NAME");

				cell = row1.createCell((short) 2);
				cell.setCellStyle(style);
				cell.setCellValue("CONTAINER NO");

				cell = row1.createCell((short) 3);
				cell.setCellStyle(style);
				cell.setCellValue("SIZE");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(style);
				cell.setCellValue("POL");

				cell = row1.createCell((short) 5);
				cell.setCellStyle(style);
				cell.setCellValue("POT");

				cell = row1.createCell((short) 6);
				cell.setCellStyle(style);
				cell.setCellValue("POD");
				
				cell = row1.createCell((short) 7);
				cell.setCellStyle(style);
				cell.setCellValue("DISCH ROTATION");
				
				cell = row1.createCell((short) 8);
				cell.setCellStyle(style);
				cell.setCellValue("LOAD ROTATION");
				
				cell = row1.createCell((short) 9);
				cell.setCellStyle(style);
				cell.setCellValue("IMCO");
				
				cell = row1.createCell((short) 10);
				cell.setCellStyle(style);
				cell.setCellValue("UNNO");
				
				cell = row1.createCell((short) 11);
				cell.setCellStyle(style);
				cell.setCellValue("OOG");
				
				cell = row1.createCell((short) 12);
				cell.setCellStyle(style);
				cell.setCellValue("TEMP");
				
				/*cell = row1.createCell((short) 12);
				cell.setCellStyle(style);
				cell.setCellValue("ACTIVITY TYPE");*/
				
				HSSFRow row2 = sheet1.createRow((short) 1);
				row2.setHeight( (short) 350);
				
				HSSFCell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(style);
				cell1.setCellValue("ACTIVITY TYPE");
				
				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(style);
				cell1.setCellValue("");

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(style);
				cell1.setCellValue("20'");

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(style);
				cell1.setCellValue("40'");
				
				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(style);
				cell1.setCellValue("TOTAL UNITS");
												
				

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
		public void insertFiles(String referenceNo, String filename, String path) {
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				jdbcTemplate.update(StorageInvoiceQueryUtil.deletefileupload, new Object[] { referenceNo });

				jdbcTemplate.update(StorageInvoiceQueryUtil.INSERT_FILES, new Object[] { referenceNo, filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
		
		@Override
		public List<StorageInvoiceBean> getReferenceNoList() {
			List<StorageInvoiceBean> referenceList = new ArrayList<>();
			try {
				jdbcTemplate = new JdbcTemplate(dataSource);

				referenceList = jdbcTemplate.query(StorageInvoiceQueryUtil.GET_REFERENCE_NO_LIST,
						new BeanPropertyRowMapper<>(StorageInvoiceBean.class));

			} catch (DataAccessException e) {
				////LOGGER.error("Error in get Acct Head", e);
			}
			return referenceList;
		}
		
		@Override
		public List<StorageInvoiceBean> getActivityTypeList() {
			List<StorageInvoiceBean> activityTypeList = new ArrayList<>();
			try {
				jdbcTemplate = new JdbcTemplate(dataSource);

				activityTypeList = jdbcTemplate.query(StorageInvoiceQueryUtil.GET_ACTIVITY_TYPE_LIST,
						new BeanPropertyRowMapper<>(StorageInvoiceBean.class));

			} catch (DataAccessException e) {
				////LOGGER.error("Error in get Acct Head", e);
			}
			return activityTypeList;
		}
		
		
		@Override
		public StorageInvoiceBean checkFile(String refernceNo, String filename) {
			StorageInvoiceBean StorageInvoiceBean = new StorageInvoiceBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String filePath = ConfigurationProps.exportFilesPath;                                  
			try {
				int count = 0;
				
				count = jdbcTemplate.queryForInt(StorageInvoiceQueryUtil.Check_valid_file_name, refernceNo, filename); 

				if(count > 0){
					StorageInvoiceBean.setSuccess(true);
					StorageInvoiceBean.setFileName(filePath);
				}else{
					StorageInvoiceBean.setSuccess(false);
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return StorageInvoiceBean;
		}
		
		
		@Override
		public List<StorageInvoiceBean> generateExcelExport(String fromdate, String todate, String customer) {
			List<StorageInvoiceBean> miscList = new ArrayList<>();
			try{
				
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String whereCondition = "";
				String whereCondition1 = "";

				if(fromdate != null && !fromdate.isEmpty() && todate != null && !todate.isEmpty()){
					
					whereCondition = "created_dt between to_date('" + fromdate + "','dd/mm/yyyy') and to_date('" + todate + "','dd/mm/yyyy')" ;
				
				}
				if(customer != null && !customer.isEmpty()){
					
					whereCondition1 = " cust_code = '" + customer + "' ";
				}
				String orderBy = "order by reference_no, container_no, created_dt ";
				
				miscList = jdbcTemplate.query(StorageInvoiceQueryUtil.EXCEL_LIST + whereCondition + whereCondition1 + orderBy,new BeanPropertyRowMapper<> (StorageInvoiceBean.class));
				//+ "where created_dt between to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy') and cust_code = ?  order by reference_no, container_no, created_dt ";

			}catch (Exception e){
				e.printStackTrace();
			}
			return miscList;
		}
		
		@Override
		public List<StorageInvoiceBean> excelOutboundCarrier(String fromdate, String todate, String customer) {
			List<StorageInvoiceBean> miscList = new ArrayList<>();
			try{
				
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				
				if(fromdate !=null && !fromdate.isEmpty() && todate !=null && !todate.isEmpty() && customer !=null && !customer.isEmpty()){
					String mlo_code = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GET_MLO_CODE,  new Object[] {customer},String.class);

				miscList = jdbcTemplate.query(StorageInvoiceQueryUtil.EXCEL_OUTBOUND_CARRIER_LIST_ALL,new BeanPropertyRowMapper<>
				(StorageInvoiceBean.class), new Object[] {fromdate, todate, mlo_code});
				}
				if(fromdate !=null && !fromdate.isEmpty() && todate !=null && !todate.isEmpty() && customer ==null || customer.isEmpty()){
				
					miscList = jdbcTemplate.query(StorageInvoiceQueryUtil.EXCEL_OUTBOUND_CARRIER_LIST_DATE,new BeanPropertyRowMapper<>
				  (StorageInvoiceBean.class), new Object[] {fromdate, todate});
				}
				
				if(customer !=null && !customer.isEmpty() && fromdate ==null || fromdate.isEmpty() && todate ==null || todate.isEmpty()){
					
					String mlo_code = jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GET_MLO_CODE,  new Object[] {customer},String.class);

					miscList = jdbcTemplate.query(StorageInvoiceQueryUtil.EXCEL_OUTBOUND_CARRIER_LIST_CUSTOMER,new BeanPropertyRowMapper<>
				  (StorageInvoiceBean.class), new Object[] {mlo_code});
				}
			}catch (Exception e){
				e.printStackTrace();
			}
			return miscList;
		}
		
		
		
		
		// insert via pdf
		@Override    
		public StorageInvoiceBean InsertPdf(List<StorageInvoiceBean> headerDataList) {        
			boolean isSuccess = false;  
			StorageInvoiceBean StorageInvoiceBean = new StorageInvoiceBean();
			
			try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			for (StorageInvoiceBean bean : headerDataList) { 
				int count = 0;
				count =  jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.GET_DUPLICATE_INVOICE, new Object[] { bean.getInvoice(), bean.getRotation(), bean.getContainer_no(), bean.getLinecode()}, Integer.class);
				
				    if(count == 0){						
					jdbcTemplate.update(StorageInvoiceQueryUtil.INSERT_PDF_FILE, new Object[] { bean.getInvoice(), bean.getRotation(), bean.getLinecode(), bean.getFull_container(), 
							bean.getContainer_no(), bean.getCheck_digit(), bean.getCharge_no(), bean.getContainer_type(), bean.getCon_category(), bean.getCon_status(),
							bean.getQty(), bean.getRate(), bean.getNet_amount(), bean.getTotal_amount(), bean.getCondetail(), bean.getDays(), bean.getFromDate(), bean.getToDate(),userId });
					isSuccess= true;
					StorageInvoiceBean.setSuccess(isSuccess);
					
				    }else{
				    	isSuccess= false;
				    	StorageInvoiceBean.setSuccess(isSuccess);
				    	StorageInvoiceBean.setInvoice(bean.getInvoice());
				    	
				    }
				    }
				
				
				
			} catch (Exception e) {  
					e.printStackTrace();  
				}  
			  
			return StorageInvoiceBean;  
		}
		
		

		//STORAGEINVOICE start//
		
		@Override
		public StorageInvoiceBean storagediscr() {
			StorageInvoiceBean rsBean = new StorageInvoiceBean();
			rsBean.setSuccess(false);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {
				/*rsBean.setMessage(jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.AUTO_APPROVAL, new Object[] {}, String.class));
				if (rsBean.getMessage() != null || !rsBean.getMessage().isEmpty()) {
					String rmks = "";
					rsBean.setSuccess(false);
					String[] test = rsBean.getMessage().split(",");
					for (String a : test) {
						rmks = rmks + "\n" + jdbcTemplate.queryForObject(StorageInvoiceQueryUtil.REASON_NOT_APPROVAL_str, new Object[] { a, a }, String.class);
					}
					writeExcel(rmks, ConfigurationProps.exportFilesPath + "storagediscrepancycheck.txt");
				} else {*/
					writeExcel(null, ConfigurationProps.exportFilesPath + "storagediscrepancycheck.txt");
					rsBean.setSuccess(true);
			//}

				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}

		
		/*@Override
		public List<Map<String, Object>> getTgxTdlCntMoves() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_TGX_TDL_STK_CM, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}*/

		/*@Override
		public List<Map<String, Object>> getTgxTdlCntMovesSummary() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_TGX_TDL_STK_CM_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}*/

		@Override
		public List<Map<String, Object>> getStorageInvoiceOnlyList() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_STORAGE_INVOICE_ONLY_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}
		
		@Override
		public List<Map<String, Object>> getStorageInvoicematchDetail() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_STORAGE_INVOICE_MATCH_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}

		/*@Override
		public List<Map<String, Object>> getStorageInvoiceCMOnlyDetail() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_STORAGE_INVOICE_CM_ONLY_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}*/

		/*@Override
		public List<Map<String, Object>> getTgxVslMisMatchList() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_TGX_VSL_MMTCH_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}*/

		/*@Override
		public List<Map<String, Object>> getTgxCntrTypMisMatchList() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_TGX_CNTTYP_MMTCH_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}*/

		/*@Override
		public List<Map<String, Object>> getTgxWghtMisMatchList() {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_TGX_WGHT_MMTCH_detail, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}*/

		@Override
		public List<Map<String,Object>> getTgxTdlCntMovesSummary(){
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.getStorageInvoiceCntMovesSummary, new Object[] {});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}
		
		//STORAGEINVOICE end//

		
		private void writeExcel(String alert, String l_str_file_out) {

			FileOutputStream fileOut = null;

			try {
				File file = new File(l_str_file_out);

				// if file doesnt exists, then create it
				if (!file.exists()) {
					file.createNewFile();
				}

				FileWriter fw = new FileWriter(file.getAbsoluteFile());
				BufferedWriter bw = new BufferedWriter(fw);
				bw.write(alert);
				bw.close();

			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					// fileOut.close();
				} catch (Exception e) {
					e.printStackTrace();
				}

			}

		}
		
		
		@Override
		public List<CommonUtilityBean> getrotation() {
			List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();

			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				lCommonUtilityBean = jdbcTemplate.query(StorageInvoiceQueryUtil.GET_ROTATION, new Object[] {}, new BeanPropertyRowMapper<>(
						CommonUtilityBean.class));
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lCommonUtilityBean;
		}
		
		
		//STORAGEINVOICE separate inv discrepancy start//
		
		@Override
		public StorageInvoiceBean sepDiscReport() {
			StorageInvoiceBean rsBean = new StorageInvoiceBean();
			rsBean.setSuccess(false);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {
				writeExcel(null, ConfigurationProps.exportFilesPath + "sep_inv_storage_discrepancy_check.txt");
					rsBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}

		
		@Override
		public List<Map<String, Object>> getStorageInvoiceOnlyListSepInv(String invoice,String line, String rotation ) {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_STORAGE_INVOICE_ONLY_detailSepInv, new Object[] {invoice, line, rotation});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}
		
		@Override
		public List<Map<String, Object>> getStorageInvoicematchDetailSepInv(String invoice,String line, String rotation ) {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.GET_STORAGE_INVOICE_MATCH_detailSepInv, new Object[] {invoice, line, rotation });
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}


		@Override
		public List<Map<String,Object>> getSITdlCntMovesSummarySepInv(String invoice,String line, String rotation ) {
			List<Map<String, Object>> tdlcntList = null;
			try {
				tdlcntList = jdbcTemplate.queryForList(StorageInvoiceQueryUtil.getStorageInvoiceCntMovesSummarySepInv, new Object[] {invoice, line, rotation});
			} catch (Exception m) {
				m.printStackTrace();
			}
			return tdlcntList;
		}
		
		//STORAGEINVOICE separate inv discrepancy end//
}
