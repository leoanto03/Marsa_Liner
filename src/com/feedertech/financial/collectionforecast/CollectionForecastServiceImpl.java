package com.feedertech.financial.collectionforecast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseResultBean;

 
@Service
public class CollectionForecastServiceImpl implements CollectionForecastService {

@Autowired
private CollectionForecastDao collectionForeCastDao;

@Override
public CollectionForecastResultBean getcollectionForecastList(
		CollectionForecastResultBean List) {
	// TODO Auto-generated method stub
	return collectionForeCastDao.getcollectionForecastList(List);
}

@Override
public CorgCustomerWiseResultBean getMLOList(Integer sortBy) {

	return collectionForeCastDao.getMLOList(sortBy);
}

@Override
public CollectionForecastResultBean getPopupDtls(String custName,String date) {

	return collectionForeCastDao.getPopupDtls(custName,date);
}

@Override
public List<CollectionForecastBean> getCustomer() {
	// TODO Auto-generated method stub
	return collectionForeCastDao.getCustomer();
}

@Override
public String collectionforecastExcel(String sFilePath, CollectionForecastResultBean List) throws IOException {
	CollectionForecastResultBean bean =new CollectionForecastResultBean();
	bean = collectionForeCastDao.getcollectionForecastList(List);
	
	
	String fileName = "";
	try {


		// Blank workbook
		SXSSFWorkbook workbook = new SXSSFWorkbook();
		workbook.setCompressTempFiles(true);
		
		//HSSFWorkbook workbook = new HSSFWorkbook();
		XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
		my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		
		XSSFCellStyle my_style_green = (XSSFCellStyle) workbook.createCellStyle();
		my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style_green.setAlignment(my_style.ALIGN_LEFT);
		
		Font font_green = workbook.createFont();
		font_green.setColor(HSSFColor.GREEN.index);
		font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style_green.setFont(font_green);
		
		
		XSSFCellStyle my_style_green_right_align = (XSSFCellStyle) workbook.createCellStyle();
		my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
		my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		font_green.setColor(HSSFColor.GREEN.index);
		font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style_green_right_align.setFont(font_green);
		
		XSSFCellStyle my_style_red = (XSSFCellStyle) workbook.createCellStyle();
		my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style_red.setAlignment(my_style.ALIGN_LEFT);
	
		Font font_red = workbook.createFont();
		font_red.setColor(HSSFColor.RED.index);
		font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style_red.setFont(font_red);
		
		
		XSSFCellStyle my_style_red_right_align = (XSSFCellStyle) workbook.createCellStyle();
		my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
		my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		font_red.setColor(HSSFColor.RED.index);
		font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style_red_right_align.setFont(font_red);
		
		XSSFCellStyle my_style_narration = (XSSFCellStyle) workbook.createCellStyle();
		my_style_narration.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style_narration.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style_narration.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style_narration.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style_narration.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		my_style_narration.setWrapText(true);
		
		CellStyle cellDateStyle = workbook.createCellStyle();
		CreationHelper createHelper = workbook.getCreationHelper();
		cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
		cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		
		// Create a blank sheet
		SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Collection Forecast");
		excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
		
		//HSSFSheet excelSheet =  workbook.createSheet("General Ledger");

		// set main header
		setExcelMainHeaderBycollectionforecast(excelSheet, my_style);

		// set header
		setExcelHeaderBycollectionforecast(excelSheet,bean, my_style1);

		
		
		// set Data
		setExcelRowsBycollectionforecast1(workbook,excelSheet, bean, my_style1, my_style2, my_style3,cellDateStyle);

		for (int i = 0; i < 4; i++) {
			excelSheet.autoSizeColumn(i);
		}

		// export excell
		String sFileUrl = writeExcel(workbook, sFilePath);
		
		
	}catch (Exception e) {
	}	
	return fileName;
}
private String writeExcel(SXSSFWorkbook myWorkBook, String path) {

	String sOutFile = path + "/Collectionforecast_GFS.xlsx";

	File dirCreatory = new File(path);
	if (!dirCreatory.exists()) {
		dirCreatory.mkdir();
	}
	String url = "";

	FileOutputStream fileOut = null;
	System.out.println("filepath" + sOutFile);
	try {
		fileOut = new FileOutputStream(sOutFile);
		myWorkBook.write(fileOut);
		url = path + "/Collectionforecast_GFS.xlsx";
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

	private void setExcelRowsBycollectionforecast1(SXSSFWorkbook workbook,
		SXSSFSheet excelSheet, CollectionForecastResultBean bean,
		XSSFCellStyle my_style1, XSSFCellStyle my_style2,
		XSSFCellStyle my_style3, CellStyle cellDateStyle) {
		
		List<Map<String, Double>> dataList1=bean.getList();
		Map<String, Double> totalAmt=bean.getTotalAmt();
		
		int record = 3, sno = 1;

		
		try {

			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			         int rowtotalcount=4;
			         char temp1='D';
             for(CollectionForecastBean obj1: bean.getSingleCustList()){
            	 int count=3;
            	 
            	 char temp ='D';double totalamount=0;
            	
            	 Row row = excelSheet.createRow(record++);
 				row.setHeight( (short)  350);
 				Cell cell0 = row.createCell(0);
 				cell0.setCellStyle(my_style2);
 				cell0.setCellValue(sno++);

 				Cell cell1 = row.createCell(1);
 				cell1.setCellStyle(my_style2);
 				cell1.setCellValue(obj1.getFromDate());
 				
 				
 				
			for (CollectionForecastBean obj: bean.getAmtList()) {
				
                 if(obj1.getFromDate()==obj.getFromDate()){
                	 totalamount=totalamount+obj.getAmount();
                		Cell cell3 = row.createCell(count);
         				cell3.setCellStyle(my_style2);
         				cell3.setCellValue(obj.getAmount());
         				count++;
         				temp++;
                 }


 			
			}
		 
		//	String strFormula= "SUM("+temp1+""+rowtotalcount+":"+temp+""+rowtotalcount+")";
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(totalamount);
			rowtotalcount++;
             }
			
			 
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	// TODO Auto-generated method stub
	
}

	public void setExcelMainHeaderBycollectionforecast(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		
	Row row = excelSheet.createRow( 0);
	excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
	Cell cell = row.createCell( 0);
	cell.setCellValue("Collection Forecast");
	cell.setCellStyle(my_style);
}
	public void setExcelHeaderBycollectionforecast(SXSSFSheet excelSheet,CollectionForecastResultBean bean, XSSFCellStyle my_style1) {
	try {
		
		Row row = excelSheet.createRow( 2);
		row.setHeight( (short) 350);
		Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("Sl #");

		Cell cell1 = row.createCell(1);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("Date");
		
		Cell cell2 = row.createCell(2);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("Total");
		int count=3;
		for(CollectionForecastBean cust:bean.getCustomerNameList())
		{
			

			Cell cell3 = row.createCell(count);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue(cust.getCustomer());
			count++;
		}
		
		
		

		
	} catch (Exception e) {
		e.printStackTrace();
	}
}

	
}
