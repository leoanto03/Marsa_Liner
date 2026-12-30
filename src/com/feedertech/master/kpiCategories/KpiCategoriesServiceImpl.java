package com.feedertech.master.kpiCategories;

import org.springframework.stereotype.Service;

import com.feedertech.master.user.UserDetail;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
@Service
public class KpiCategoriesServiceImpl implements KpiCategoriesService{
	
	@Autowired
	private KpiCategoriesDAO kpdao;
	
	@Override
	public List<KpiCategoriesBean> getList(){
		return kpdao.getList();
		
	}

	

	@Override
	public KpiCategoriesBean getEdit(String id) {
		// TODO Auto-generated method stub
		return kpdao.getEdit(id);
	}



	@Override
	public KpiCategoriesBean insert(KpiCategoriesBean bean) {
		// TODO Auto-generated method stub
		return kpdao.insert(bean);
	}



	@Override
	public KpiCategoriesBean update(KpiCategoriesBean bean) {
		// TODO Auto-generated method stub
		return kpdao.update(bean);
	}



	@Override
	public boolean delete(String id) {
		// TODO Auto-generated method stub
		return kpdao.delete(id);
	}

	@SuppressWarnings({ "static-access", "deprecation" })
	@Override
	public boolean ExportExcel(String KPICategories, KpiCategoriesBean kpBean) throws Exception {

		List<KpiCategoriesBean> kpilist = kpdao.getList();

		try {
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.WHITE.index);
			font.setBold(true);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLUE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font.setBold(true);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			XSSFCellStyle wrapStyle = workbook.createCellStyle();
			wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			wrapStyle.setWrapText(true);
			
			
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("KPI Report");

		//	 set main header
		setExcelMainHeaderISR(excelSheet, my_style);

			// set header
			int colCount = setExcelHeaderISR(excelSheet, my_style1);
			for(int i=0; i<colCount; i++)
			{
				excelSheet.autoSizeColumn(i);
			}
//			 set Data
			setExcelRowsBudgetISR(excelSheet, kpilist, my_style1, my_style2, my_style3, wrapStyle);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));


		 
			
			// export excel
			String sFileUrl = writeExcelISR(workbook,KPICategories);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}
	public void setExcelMainHeaderISR(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("KPI Categories");
		cell.setCellStyle(my_style);
	}
	public int setExcelHeaderISR(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int totalCol = 0;
		try {

			
			//NEW ROW
			
			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cell22 = row1.createCell(0);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("KPI Code");

			Cell cell23 = row1.createCell(1);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("KPI Name");

			Cell cell24 = row1.createCell(2);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("KPI Short Name");

			Cell cell25 = row1.createCell(3);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("Description");

			Cell cell26 = row1.createCell(4);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue("Status");
			
			Cell cell27 = row1.createCell(5);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("Created by");
			
			Cell cell28 = row1.createCell(6);
			cell28.setCellStyle(my_style1);
			cell28.setCellValue("Created Date");
			
			Cell cell29 = row1.createCell(7);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("Modified by");
			
			Cell cell30 = row1.createCell(8);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("Modified date");
			
		
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return totalCol;
	}
	
	public void setExcelRowsBudgetISR(XSSFSheet excelSheet, List<KpiCategoriesBean> kpBean,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 3, sno = 1;
		int firstRegionRow = 0, firstCountyRow = 0, firstPortRow = 0;
		int lastRow = 0; int slno = 1;

		
		try {

			for (KpiCategoriesBean kpiList : kpBean) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;
				
				Cell cellP0 = row.createCell(count++);
				cellP0.setCellStyle(my_style2);
				cellP0.setCellValue(kpiList.getCatcode());

				Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2);
				cellP1.setCellValue(kpiList.getCatname());

				Cell cellP2 = row.createCell(count++);
				cellP2.setCellStyle(my_style2);
				cellP2.setCellValue(kpiList.getCatshortname());

				Cell cellP3 = row.createCell(count++);
				cellP3.setCellStyle(my_style2);
				cellP3.setCellValue(kpiList.getDescription());
				
				Cell cellP4 = row.createCell(count++);
				cellP4.setCellStyle(wrapStyle);
				cellP4.setCellValue(kpiList.getListstatus());
				
				Cell cellP5 = row.createCell(count++);
				cellP5.setCellStyle(wrapStyle);
				cellP5.setCellValue(kpiList.getCreatedby());
				
				Cell cellP6 = row.createCell(count++);
				cellP6.setCellStyle(wrapStyle);
				cellP6.setCellValue(kpiList.getCreateddate());
				
				Cell cellP7 = row.createCell(count++);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(kpiList.getModifiedby());

				Cell cellP8 = row.createCell(count++);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(kpiList.getModifieddate());
				
			
			}

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private String writeExcelISR(XSSFWorkbook workbook, String path) {
		String sOutFile = path + "/KPICategories.xlsx";
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url = path + "/KPICategories.xlsx";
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


}
