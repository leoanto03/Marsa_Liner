package com.feedertech.salesmktg.averagerate;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.master.user.UserDetail;

@Service
public class AverageRateServiceImpl implements AverageRateService {

	@Autowired
	AverageRateDAO objAverageRateDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<AverageRateBean> getAverageRateList(int limit, int offset) throws Exception {

		return objAverageRateDAO.getAverageRateList(limit, offset);
	}
	
	@Override
	public List<AverageRateBean> AverageRateNewList(AverageRateBean objWholeData)  {
		return objAverageRateDAO.AverageRateNewList(objWholeData);
	}

	@Override
	public List getPol() {
		// TODO Auto-generated method stub
		return objAverageRateDAO.getPol();
	}

	@Override
	public List getPod() {
		// TODO Auto-generated method stub
		return objAverageRateDAO.getPod();
	}

	@Override
	public boolean addAverageRate(AverageRate objWholeData) throws Exception {

		return objAverageRateDAO.addAverageRate(objWholeData);
	}

	@Override
	public boolean deleteAverageRate(String averagecode) throws Exception {
		// TODO Auto-generated method stub
		return objAverageRateDAO.deleteAverageRate(averagecode);
	}

	@Override
	public AverageRateBean editAverageRate(String averagecode) throws Exception {
		// TODO Auto-generated method stub
		return objAverageRateDAO.editAverageRate(averagecode);
	}

	@Override
	public boolean updateAverageRate(AverageRate objWholeData) throws Exception {

		return objAverageRateDAO.updateAverageRate(objWholeData);
	}
	
	@Override
	public void excelExport(String filePath, List<AverageRateBean> getlAverageRateBean, String filename) {
		
		
		String Formcode = "F0187";
		String Exporttype=".xlsx";
		String ExportName="Average Rate Report";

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
			font.setColor(HSSFColor.YELLOW.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Average Rate Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, getlAverageRateBean, my_style1, my_style2, my_style3);

			for (int i = 0; i < 10; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, filePath,filename);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

	}

	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 11));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Average Rate Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell = row.createCell(0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Sector");

			cell = row.createCell(1);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Pol");

			cell = row.createCell(2);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Pod");

			cell = row.createCell(3);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Teus");

			cell = row.createCell(4);
			cell.setCellStyle(my_style1);
			cell.setCellValue("OF REVENUE");

			cell = row.createCell(5);
			cell.setCellStyle(my_style1);
			cell.setCellValue("TOTAL REVENUE");

			cell = row.createCell(6);
			cell.setCellStyle(my_style1);
			cell.setCellValue("CN");

			cell = row.createCell(7);
			cell.setCellStyle(my_style1);
			cell.setCellValue("DN");

			cell = row.createCell(8);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PER TEU OF");

			cell = row.createCell(9);
			cell.setCellStyle(my_style1);
			cell.setCellValue("PER TEU REVENUE ( AFTER CN AND DN )");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(XSSFSheet excelSheet, List<AverageRateBean> getlAverageRateBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0;
		try {

			for (AverageRateBean objAverageRateBean : getlAverageRateBean) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(checkNullValue(objAverageRateBean.getSector()));

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objAverageRateBean.getPol()));

				Cell cell111 = row.createCell(2);
				cell111.setCellStyle(my_style2);
				cell111.setCellValue(checkNullValue(objAverageRateBean.getPod()));

				Cell cell2 = row.createCell(3);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue( objAverageRateBean.getTeus() );

				Cell cell3 = row.createCell(4);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue( objAverageRateBean.getOfrev() );

				Cell cell4 = row.createCell(5);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(objAverageRateBean.getTotalrev());

				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(objAverageRateBean.getCn());

				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(objAverageRateBean.getDn());

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objAverageRateBean.getPerteuof());

				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(objAverageRateBean.getPerteurev());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(XSSFWorkbook myWorkBook, String path,String filename) {
		//path="F:\\uploads";
		String sOutFile = path + "/"+filename+".xlsx";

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
			url = path + "/"+filename+".xlsx";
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

}
