package com.feedertech.finance.controlscreen.vendormaster;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CustomMasterBean;

@Service
public class VendorMasterServiceImpl implements VendorMasterService {

	@Autowired
	private VendorMasterDAO objVenderMasterDAo;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List getVendorMaterList() throws Exception {

		return objVenderMasterDAo.getVendorMaterList();
	}

	@Override
	public List getCurrencyList() throws Exception {

		return objVenderMasterDAo.getCurrencyList();
	}

	@Override
	public List getCountryList() throws Exception {

		return objVenderMasterDAo.getCountryList();
	}
	
	@Override
	public List getCountryCodeList() throws Exception {
		// TODO Auto-generated method stub
		return objVenderMasterDAo.getCountryCodeList();
	}

	@Override
	public double getExchangerate(String currencyCode) throws Exception {

		return objVenderMasterDAo.getExchangerate(currencyCode);
	}

	@Override
	public boolean sInsertVendorMasterDetails(VendorMasterDTOBean objBean) throws Exception {

		return objVenderMasterDAo.sInsertVendorMasterDetails(objBean);
	}

	@Override
	public VendorMasterResultBean sUpdateVendorMasterDetails(VendorMasterDTOBean objBean) throws Exception {

		return objVenderMasterDAo.sUpdateVendorMasterDetails(objBean);
	}

	@Override
	public boolean sDeleteVendorMasterDetails(String vendorCode) throws Exception {

		return objVenderMasterDAo.sDeleteVendorMasterDetails(vendorCode);
	}

	@Override
	public VendorMasterDTOBean sgetEditVendorList(String vendorCode) throws Exception {

		return objVenderMasterDAo.sgetEditVendorList(vendorCode);
	}

	@Override
	public VendorMasterResultBean checkVesselOperatorExists(String vendorCode) throws Exception {

		return objVenderMasterDAo.checkVesselOperatorExists(vendorCode);
	}

	@Override
	public void excelExport(VendorMasterResultBean objWholeData, String filePath, String fileNme) {
		
		
		String Formcode = "F0165";
		String Exporttype=".xlsx";
		String ExportName="VendorMaster";
		
		try {
			// Create HSSFWork Book
						XSSFWorkbook workbook = new XSSFWorkbook();
							
						XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
						mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
						mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
						mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
						mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
						mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
						mainHeaderStyle.setFillForegroundColor(IndexedColors.YELLOW.index);
						mainHeaderStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

						Font font = workbook.createFont();

						font.setFontHeight((short) 200);
						font.setFontName("Arial");
						font.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font.setColor(HSSFColor.BLACK.index);
						font.setFontHeightInPoints((short) 18);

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
						
						subHeaderStyle.setFillForegroundColor(IndexedColors.BRIGHT_GREEN.index);
						subHeaderStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
						
						Font font1 = workbook.createFont();
						font1.setFontHeight((short) 200);
						font1.setFontName("Arial");
						font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font1.setColor(HSSFColor.BLACK.index);
						font1.setFontHeightInPoints((short) 10);
						subHeaderStyle.setFont(font1);
						
						// Create a blank sheet
						XSSFSheet excelsheet = workbook.createSheet("VendorMaster");
						setExcelMainHeader(excelsheet, mainHeaderStyle);
						setExcelSubHeader(excelsheet, subHeaderStyle);
						setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
						String fileName = null;
						if (fileNme != null) {
							fileName = fileNme;
							fileName = fileNme;
						} else {
							fileName = "VendorMaster";
						}
						writeExcel(workbook, filePath, fileName);
						
						ExportLogBean exportLogBean = new ExportLogBean();
						exportLogBean.setFormcode(Formcode);
						exportLogBean.setExporttype(Exporttype);
						exportLogBean.setExportName(ExportName);
						exportdao.InsertExportLog(exportLogBean);
						
						
						
						
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	

	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 6));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("VendorMaster");
	}
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
			row.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);
			
			Cell 
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vendor Code");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Account Head Code");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vendor Name");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vendor Short Name");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Country Name");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Terms");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Active");
			
		} catch (Exception e){
			e.printStackTrace();

		}
	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, VendorMasterResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<VendorMasterBean> lVendorMasterExcel = objWholeData.getlVendorMasterExcel();
		try {
			/**
			 * Content
			 */
			
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style1.setFont(font1);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setAlignment(HorizontalAlignment.CENTER);
			my_style1.setFillForegroundColor(IndexedColors.WHITE.index);
			my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			my_style1.setFont(font1);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setAlignment(HorizontalAlignment.CENTER);
			
			
			// 2
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HorizontalAlignment.CENTER);
			my_style2.setFillForegroundColor(IndexedColors.LIGHT_GREEN.index);
			my_style2.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HorizontalAlignment.CENTER);
			
			
			//3
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style3.setFont(font1);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HorizontalAlignment.CENTER);
			my_style3.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.index);
			my_style3.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			my_style3.setFont(font1);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HorizontalAlignment.CENTER);
			
			
			//4
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style4.setFont(font1);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HorizontalAlignment.CENTER);
			my_style4.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			my_style4.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			my_style4.setFont(font1);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HorizontalAlignment.CENTER);
			
			
			//5
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style5.setFont(font1);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(HorizontalAlignment.CENTER);
			my_style5.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.index);
			my_style5.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			my_style5.setFont(font1);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(HorizontalAlignment.CENTER);
			
			
			//6
			XSSFCellStyle my_style6 = workbook.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style6.setFont(font1);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HorizontalAlignment.CENTER);
			my_style6.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.index);
			my_style6.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			my_style6.setFont(font1);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HorizontalAlignment.CENTER);




			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);
			merge_style.setFillForegroundColor(IndexedColors.GOLD.index);
			merge_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			int rCount = 3;
			
			for (int i = 0; i < lVendorMasterExcel.size(); i++) {
				VendorMasterBean objbean = lVendorMasterExcel.get(i);
				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell 
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getVendorCode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getAccountHeadCode());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getVendorName());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getVendorShortName());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getCountryName());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getVendorCreditPeriod());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style1);
				cell.setCellValue(objbean.getVendorActive());

				
				rCount = rCount + 1;

			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		
		fileName = filePath + "/VendorMasterTable.xlsx";
		

		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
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

	@Override
	public void insertFiles(String vendorCode, String originalFilename, String filepath) {
		
		objVenderMasterDAo.insertFiles(vendorCode,originalFilename,filepath);
		
	}

	@Override
	public String getVendorCode(String vendorShortName) {
		// TODO Auto-generated method stub
		return objVenderMasterDAo.getVendorCode(vendorShortName);
	}

	@Override
	public boolean delete(VendorMasterDTOBean objvendor) {
		// TODO Auto-generated method stub
		return objVenderMasterDAo.delete(objvendor);
	}
	
	@Override
	public boolean checkVendorExist(VendorMasterBean vendorMasterBean) throws Exception {
		return objVenderMasterDAo.checkVendorExist(vendorMasterBean);
	}
	
	@Override
	public boolean checkVendorNameExist(VendorMasterBean vendorMasterBean) throws Exception {
		return objVenderMasterDAo.checkVendorNameExist(vendorMasterBean);
	}
}
