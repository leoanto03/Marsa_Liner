package com.feedertech.master.portform;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.mrg.MrgBean;
import com.feedertech.master.user.UserDetail;




@Service
public class PortServiceImpl implements PortService {

	@Autowired
	PortDAO portDAO;


	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<PortBean> getPortformList() {

		return portDAO.getPortformList();
	}
	
	@Override
	public List<PortBean> getdepotptilist() {

		return portDAO.getdepotptilist();
	}

	@Override
	public PortBean insert(PortBean portform) throws Exception {
		// TODO Auto-generated method stub
		return portDAO.insert(portform);
	}

	@Override
	public PortFreeDaysBean queryMasterInfo(PortBean bean, String userId) {
	
		return portDAO.queryMasterInfo(bean, userId);
	}
	
	@Override
	public PortBean update(PortBean portform) throws Exception {
		// TODO Auto-generated method stub
		return portDAO.update(portform);
	}
	
	@Override
	public PortBean approve(PortBean portform) throws Exception {
		// TODO Auto-generated method stub
		return portDAO.approve(portform);
	}

	
	@Override
	public PortBean deactivate(PortBean portform) throws Exception {
		// TODO Auto-generated method stub
		return portDAO.deactivate(portform);
	}


	@Override
	public boolean delete(String portcode) {
		return portDAO.delete(portcode);
	}
	
	@Override
	public PortBean getEdit(String portcode) {		
		// TODO Auto-generated method stub
		return portDAO.getEdit(portcode);
	}
	@Override
	public List<SelectivityBean> getDropdown() {

		return portDAO.getDropdown();
	}
	
	@Override
	public boolean exportExcel(String filePath, PortBean objPortBean,String formCode){

		List<PortBean> lTrialBalanceList = portDAO.portList(objPortBean,formCode);
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Port Master");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3);
 

			// export excell
			String sFileUrl = writeExcel(workbook, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Port Master");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("PortCode");
			
			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SFS PortCode");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Port Name");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Port Type");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Port Iso Code");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Country");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Region Name");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Email");
			

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("IsActive");
	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<PortBean> PmasterList, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0;
		try {

			for (PortBean objPortMasterBean : PmasterList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
			 

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(checkNullValue(objPortMasterBean.getPortcode()));
				
				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objPortMasterBean.getCslPortCode()));

				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objPortMasterBean.getPortname()));
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objPortMasterBean.getPorttype()));
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objPortMasterBean.getPortisocode()));
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objPortMasterBean.getCountry()));

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objPortMasterBean.getRegion()));

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue((objPortMasterBean.getEmail()));
				
				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue((objPortMasterBean.getIsactiveView()));
				
				
			}} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/Portmaster.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		//System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/Portmaster.xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}
	
	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	@Override
	public PortFreeDaysBean exportQueryEditor(String exportFilesPath, PortBean objWholeData) {

		PortFreeDaysBean res = new PortFreeDaysBean();

		HSSFWorkbook workbook = new HSSFWorkbook();
		UserDetail userDetails = (UserDetail) SecurityContextHolder
				.getContext().getAuthentication().getPrincipal();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate localDate = LocalDate.now();
		//System.out.println(dtf.format(localDate));

		try{
			List<Map<String, Object>> row = portDAO.list(objWholeData);
			
	        String path=ConfigurationProps.exportFilesPath;
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			HSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
			
			HSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			HSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			
			

			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			
			
			HSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			HSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			HSSFSheet excelSheet1 = workbook.createSheet("Query");
		int gstHeaderSize=10;
		
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1(excelSheet1, my_style,gstHeaderSize,"Query Runner");
			
			setExcelHeader2(excelSheet1, my_style13, row);
			setListValues(excelSheet1, styAlgnLft,styAlgnRht, row);
			
			
			
		 
			
			
			HSSFCellStyle new_sheet_space = workbook.createCellStyle();
			HSSFCellStyle old_sheet_space = workbook.createCellStyle();
			Cell newcell;
			
			
			HSSFFont fonts = workbook.createFont();
			fonts.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			
			
			//System.out.println("path"+path);
			
			String sFileUrl = writeExcel1(workbook, path,"Query");
			res.setSuccess(true);
		
			}catch(Exception e){
				e.printStackTrace();
			}
			return res;
		
		
	}

	private String writeExcel1(HSSFWorkbook workbook, String path, String fileName) {



        Date currentDate = new Date();
        
    	String sOutFile = path + "/Query.xls";
		//String sOutFile = path + "Query.xls";
		
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url =sOutFile;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		//System.out.println(url);
		return url;
	
	}

	private void setListValues(HSSFSheet excelSheet1, HSSFCellStyle styAlgnLft, HSSFCellStyle styAlgnRht, List<Map<String, Object>> reportHeader) {

		try {
			int record=6;
			
			
			int j;
for (Map<String, Object> map : reportHeader) {
	Row row = excelSheet1.createRow((short) record);
	j=0;
            	
                for (Map.Entry<String, Object> entry : map.entrySet()) {
            
                	Optional<Object> value=Optional.ofNullable(entry.getValue());
                	////System.out.println("is present" +value.isPresent());

                    if(value.isPresent()){
                    	Cell cell = row.createCell(j);
                    	cell.setCellStyle(styAlgnLft);
                    	cell.setCellValue(entry.getValue().toString());
                     	j++;

                    }
                    else{
                    	Cell cell = row.createCell(j);
                    	cell.setCellStyle(styAlgnLft);
                    	cell.setCellValue("-");
                     	
						
						j++;

                    }
					
                    
                    
                    
                }
                
                record = record + 1;
                
            }
			
	
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		
	}

	private void setExcelHeader2(HSSFSheet excelSheet1, HSSFCellStyle my_style13, List<Map<String, Object>> reportHeader) {

		try {

			Row row = excelSheet1.createRow((short) 5);
			row.setHeight((short) 350);

			 

			
			int j=0;
			for (Map<String, Object> map : reportHeader) {
            	
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                
                    
                    Cell cell = row.createCell(j);
					cell.setCellStyle(my_style13);
					if(entry.getKey() != null || entry.getKey()!="") {
						cell.setCellValue(entry.getKey());
					}
					
					else {
						cell.setCellValue("-");
					}
					
                     
                    j++;
                    
                }
                
                break;
                
            }

		} catch (Exception e) {
			e.printStackTrace();
		}
	
		
	}

	private void setExcelMainHeader1(HSSFSheet excelSheet1, HSSFCellStyle my_style, int gstHeaderSize, String header) {

		
		Row row = excelSheet1.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 2, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	
		
	}

	@Override
	public PortBean uploadFile(MultipartFile file) {

		PortBean resultbean = new PortBean();

		List<String> errorList = new ArrayList<>();
		PortBean resultBean = null;
		List<PortBean> ThirdPartyVoyageResultBean = new ArrayList<>();
		PortBean HeaderBean = null;
		List<PortBean> detailBeanList = null;
		List<PortBean> detailFreedaysBeanList = null;

		List<PortBean> HeaderBeanList = new ArrayList<>();
		UserDetail userDtl = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		boolean isSuccess = false;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
		int memberType = 0;
		String userFlag = "e";
		int i = 0;
		int k =0;
		boolean errorFlag = false;
		String error = "The file you are trying to import is not in the given format. Download the sample file and make sure that you are filling the data in same format ";
		try {
			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
			int j = 0;
			int sheetCount = 0;
			Sheet sheet = null;
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				/*
				 * workbook = new HSSFWorkbook(file.getInputStream()); HSSFSheet sheet1 =
				 * (HSSFSheet) workbook.getSheetAt(0);
				 */

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheetCount = wb_hssf.getNumberOfSheets();
				//System.out.println("Sheetcount :" + sheetCount);
				sheet = wb_hssf.getSheetAt(0);
				rowIterator = sheet.rowIterator();
				j = 2;
			} else if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX") ) {

				workbook = new XSSFWorkbook(file.getInputStream());
				sheetCount = workbook.getNumberOfSheets();
				//System.out.println("Sheetcount :" + sheetCount);

				j = 2;

			} else {
				//System.out.println("Not a valid file format");
			}
			DataFormatter dataFormatter = new DataFormatter();
			int no = 0;

//			for (no = 0; no < sheetCount; no++) {

				List<String> D20chargeList = new ArrayList<>();
				List<String> D40chargeList = new ArrayList<>();
				List<String> R20chargeList = new ArrayList<>();

				XSSFSheet sheet1 = (XSSFSheet) workbook.getSheetAt(no);
				rowIterator = sheet1.rowIterator();
				int rowCnt = 0;
				detailBeanList = new ArrayList<>();
				detailFreedaysBeanList = new ArrayList<>();
				resultBean = new PortBean();
				HeaderBean = new PortBean();
				while (rowIterator.hasNext()) {
					error = "";
					Row row = rowIterator.next();
					rowCnt += 1;
					
					
					
					if (rowCnt > 1) {
						HeaderBean = new PortBean();
						boolean customFlag = false;
						Iterator<Cell> cellIterator = row.cellIterator();
						MrgBean detailBean = new MrgBean();
						MrgBean detailFreeBean = new MrgBean();
						detailBeanList = new ArrayList<>();
						detailFreedaysBeanList = new ArrayList<>();


						Cell portCode = row.getCell(0);
						if (portCode == null || portCode.getCellType() == Cell.CELL_TYPE_BLANK) {
							error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
									+ " portCode should not be empty";
							//System.out.println(error);
							resultbean.setMessage(error);
							throw new Exception(error);

						} else {
//							boolean success = getPOLCount(origin.getStringCellValue());
//							if (success == true) {
								HeaderBean.setPortcode(portCode.getStringCellValue());

//							} else {
////								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
////										+ " ORIGIN should Enter be Correctly";
////								//System.out.println(error);
////								resultbean.setMessage(error);
////								throw new Exception(error);
//
//							}

						}
						
						
							Cell cslportCode = row.getCell(1);
							if (cslportCode == null || cslportCode.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " cslportCode should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
//								boolean success = getPOLCount(pol.getStringCellValue());
//								if (success == true) {
									HeaderBean.setCslPortCode(cslportCode.getStringCellValue());

//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " POL Code should be Enter Correctly";
//									//System.out.println(error);
//									resultbean.setMessage(error);
//									throw new Exception(error);
//
//								}

							}

							Cell porttype = row.getCell(2);
							boolean success1 = false;
							if (porttype == null || porttype.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " LocationType Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
//								boolean success = getPOLCount(pod.getStringCellValue());
//								if (success == true) {
									
//									 success1 = getPORTpairCountcheck(HeaderBean.getPol(),pod.getStringCellValue());
//									if (success1 == true) {
									HeaderBean.setPorttype(porttype.getStringCellValue());
//									}else {
//										error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//												+ " Port Pair already availabe !";
//										//System.out.println(error);
//										resultbean.setMessage(error);
////										throw new Exception(error);
//
//									}
//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " POD should be Enter Correctly";
//									//System.out.println(error);
//									resultbean.setMessage(error);
//									throw new Exception(error);
//
//								}

							}

							Cell portName = row.getCell(3);
							if (portName == null || portName.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " portName should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {
//								boolean success = getPOLCount(portName.getStringCellValue());
//								if (success == true) {
									HeaderBean.setPortname(portName.getStringCellValue());

//								} else {
//									error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//											+ " Destination should be Enter Correctly";
//									//System.out.println(error);
//									resultbean.setMessage(error);
//									throw new Exception(error);
//
//								}

							}
//						}
							Cell portisocode = row.getCell(4);
							if (portisocode == null || portisocode.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " Port Code should not be empty";
								//System.out.println(error);
								resultbean.setMessage(error);
								throw new Exception(error);

							} else {

								HeaderBean.setPortisocode(portisocode.getStringCellValue());
							}

							Cell mailId = row.getCell(5);
							if (mailId == null || mailId.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Port Code should not be empty";
//								//System.out.println(error);
//								resultbean.setMessage(error);
//								throw new Exception(error);

							} else {

								HeaderBean.setEmail(mailId.getStringCellValue());
							}
							
							 
							  Cell ctrlBranch = row.getCell(6);
							if (ctrlBranch == null || ctrlBranch.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " Controlling Branch should not be empty";
								//System.out.println(error);
								throw new Exception(error);

							} else {

								String[] ctrlBranchsplit = ctrlBranch.getStringCellValue().split("-");
								String ctrlBranch1 = getBranchCode(ctrlBranchsplit[0]);
								
								HeaderBean.setCtrlBranch(ctrlBranch1);
								}

							  Cell blFreeDays = row.getCell(7);
							if (blFreeDays == null || blFreeDays.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								if(blFreeDays.getCellType() == Cell.CELL_TYPE_NUMERIC)
								HeaderBean.setBlfreeDays(blFreeDays.getNumericCellValue());
								else 
									if(blFreeDays.getCellType() == Cell.CELL_TYPE_STRING)
										HeaderBean.setBlfreeDays(Double.parseDouble(blFreeDays.getStringCellValue()));
								
								}

							
							Cell loadDry = row.getCell(8);
							if (loadDry == null || loadDry.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								HeaderBean.setLoadDewll(loadDry.getNumericCellValue());

								if(loadDry.getCellType() == Cell.CELL_TYPE_NUMERIC)
									HeaderBean.setLoadDewll(loadDry.getNumericCellValue());
								else 
									if(loadDry.getCellType() == Cell.CELL_TYPE_STRING)
										HeaderBean.setLoadDewll(Double.parseDouble(loadDry.getStringCellValue()));
								}

							Cell loadRFR = row.getCell(9);
							if (loadRFR == null || loadRFR.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Charge Value should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								HeaderBean.setBlfreeDays(loadRFR.getNumericCellValue());

								if(loadRFR.getCellType() == Cell.CELL_TYPE_NUMERIC)
									HeaderBean.setReefer(loadRFR.getNumericCellValue());
								else 
									if(loadRFR.getCellType() == Cell.CELL_TYPE_STRING)
										HeaderBean.setReefer(Double.parseDouble(loadRFR.getStringCellValue()));
								
							}

							Cell Region = row.getCell(10);
							if (Region == null || Region.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " Region should not be empty";
								//System.out.println(error);
								throw new Exception(error);

							} else {
								
								String[] reg = Region.getStringCellValue().split("-");
								String reg1 = reg[0];
								HeaderBean.setRegion(reg1);
							}

							Cell country = row.getCell(11);
							if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " Country should not be empty";
								//System.out.println(error);
								throw new Exception(error);

							} else {
								
								String[] country1 = country.getStringCellValue().split("-");
								String country2 = country1[0];
								HeaderBean.setCountry(country2);
							}
							

							Cell agentName = row.getCell(12);
							if (agentName == null || agentName.getCellType() == Cell.CELL_TYPE_BLANK) {
								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
										+ " Port Agent Name should not be empty";
								//System.out.println(error);
								throw new Exception(error);

							} else {
								
								String[] agentSplit = agentName.getStringCellValue().split("-");
								String agentCode = getAgentCode(agentSplit[0]);
								
								HeaderBean.setAgentname(agentCode);
							}


							Cell descagentName = row.getCell(13);
							if (descagentName == null || descagentName.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Port Agent Name should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								
								String[] agentSplit = descagentName.getStringCellValue().split("-");
								String agentCode = getAgentCode(agentSplit[0]);
								
								HeaderBean.setDepotagentname(agentCode);
							}

							  Cell DemDet = row.getCell(14);
							if (DemDet == null || DemDet.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								HeaderBean.setDemDet(DemDet.getStringCellValue());
								}

							Cell Isactive = row.getCell(15);
							if (Isactive == null || Isactive.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								boolean actv = false;
								String str = Isactive.getStringCellValue();
								if(str.equalsIgnoreCase("Yes")) {
									actv = true;
									HeaderBean.setIsactive(actv);

								}else {
									actv = false;
								HeaderBean.setIsactive(actv);
								}
								}

							Cell transHub = row.getCell(16);
							if (transHub == null || transHub.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
								String hub = transHub.getStringCellValue();
							
								HeaderBean.setThub(hub);
								}


							Cell discDry = row.getCell(17);
							if (discDry == null || discDry.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								Double dry = discDry.getNumericCellValue();
							
//								HeaderBean.setDry(dry);

								if(discDry.getCellType() == Cell.CELL_TYPE_NUMERIC)
									HeaderBean.setDry(discDry.getNumericCellValue());
								else 
									if(discDry.getCellType() == Cell.CELL_TYPE_STRING)
										HeaderBean.setDry(Double.parseDouble(discDry.getStringCellValue()));
								
								}
							Cell discrfr = row.getCell(18);
							if (discrfr == null || discrfr.getCellType() == Cell.CELL_TYPE_BLANK) {
//								error = error + "\n" + "Sheet No " + (no + 1) + " " + "Row" + (rowCnt +2)
//										+ " Controlling Branch should not be empty";
//								//System.out.println(error);
//								throw new Exception(error);

							} else {
//								Double rfr = discrfr.getNumericCellValue();
							
//								HeaderBean.setDischargeDwell(rfr);
								if(discrfr.getCellType() == Cell.CELL_TYPE_NUMERIC)
									HeaderBean.setDischargeDwell(discrfr.getNumericCellValue());
								else 
									if(discrfr.getCellType() == Cell.CELL_TYPE_STRING)
										HeaderBean.setDischargeDwell(Double.parseDouble(discrfr.getStringCellValue()));
								
								}

							HeaderBeanList.add(HeaderBean);
					}
			if(HeaderBeanList.size()>0) {
			resultbean = portDAO.insertImport(HeaderBeanList);
			if(resultbean.getIsSuccess()) {
				if(resultbean.getTotalImportCount() > 0) {
//			resultbean.setTotalImportCount(resultbean.getTotalImportCount());
			resultbean.setSuccess(true);
				} 
				else if(resultbean.getTotalUpdateCount() > 0) {
//					resultbean.setTotalUpdateCount(resultbean.getTotalUpdateCount());
					resultbean.setSuccess(true);
						}					
				
				else {
					resultbean.setSuccess(false);
					error = "Error in Save !";
					resultbean.setMessage(resultbean.getMessage());

				}
			}else {
				resultbean.setSuccess(false);
//				error = "Uploaded Port Pairs Already Available ! Please Recheck....";
				resultbean.setMessage(resultbean.getMessage());

			}
			}
			else {
				resultbean.setSuccess(false);
				error = "Uploaded File is empty ! Please Recheck....";
				resultbean.setMessage(error);

			}
			
					}
//				}
//			}
					} catch (Exception e) {
			resultbean.setMessage(error);
			resultbean.setSuccess(false);
			e.printStackTrace();

//			isSuccess = false;
		}

		return resultbean;

	}

	private String getAgentCode(String string) {
		String agentcod = "";
		String query = "select count(*) from agent_master where agent_shrt_name = '"+string.trim()+"' ";
		String query1 = "select agent_code from agent_master where agent_shrt_name = '"+string.trim()+"' ";

		int count = jdbcTemplate.queryForObject(query, Integer.class);
		if(count>0)
		agentcod = jdbcTemplate.queryForObject(query1, String.class);
		 
		return agentcod;
		
		
	}
	private String getBranchCode(String string) {
		String agentcod = "";
		String query = "select count(*) from branch where branch_short_name = '"+string.trim()+"' ";
		String query1 = "select branch_code from branch where branch_short_name = '"+string.trim()+"' ";

		int count = jdbcTemplate.queryForObject(query, Integer.class);
		if(count>0)
		agentcod = jdbcTemplate.queryForObject(query1, String.class);
		 
		return agentcod;
		
		
	}


	@Override
	public PortBean insertImport(List<PortBean> portList) throws Exception {
		// TODO Auto-generated method stub
		return portDAO.insertImport(portList);
	}

	@Override
	public List<SelectivityBean> getCountry(String region) {
		// TODO Auto-generated method stub
		return portDAO.getCountry(region);
	}

	@Override
	public List<SelectivityBean> getPortcodeList() {
		// TODO Auto-generated method stub
		return portDAO.getPortcodeList();
	}

	@Override
	public List<SelectivityBean> getPortcslDepot() {
		// TODO Auto-generated method stub
		return portDAO.getPortcslDepot();
	}









	
}