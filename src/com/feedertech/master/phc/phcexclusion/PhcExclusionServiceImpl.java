package com.feedertech.master.phc.phcexclusion;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.BasicResultBean;

@Service
public class PhcExclusionServiceImpl implements PhcExclusionService{

	@Autowired
	PhcExclusionDao objphcExclusionDao;
	
	@Autowired
	ExportLogDAO exportdao;

	

	@Override
	public List<PhcExclusionBean> getList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objphcExclusionDao.getList(limit, offset);
	}

	@Override
	public BasicResultBean addphc(PhcExclusionBean objAccountHeadMasterBean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objphcExclusionDao.addphc(objAccountHeadMasterBean, userId);
	}

	@Override
	public PhcExclusionBean getAccountHeadValues(int id) throws Exception {
		// TODO Auto-generated method stub
		return objphcExclusionDao.getAccountHeadValues(id);
	}


	@Override
	public boolean deletephc(int id) throws Exception {
		// TODO Auto-generated method stub
		return objphcExclusionDao.deletephc(id);
	}

	@Override
	public PhcExclusionResultBean updatephc(PhcExclusionBean objBean) throws Exception {
		// TODO Auto-generated method stub
		return objphcExclusionDao.updatephc(objBean);
	}

	@Override
	public PhcExclusionResultBean portSeqList(String mlo) throws Exception {
		// TODO Auto-generated method stub
		return objphcExclusionDao.portSeqList(mlo);
	}
	
	@Override
	public void excelexport(List<PhcExclusionBean> getlRphcExclusionBean, String exportFilesPath, String filename) {
		
		
		String Formcode = "F3524";
		String Exporttype=".xls";
		String ExportName="PHC- Exclusion";
		

try{

		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.GREEN.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style3.setAlignment(my_style3.ALIGN_CENTER);
		my_style3.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
		my_style3.setFillPattern(my_style3.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 350);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.RED.index);
		font3.setFontHeightInPoints((short) 12);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style3.setFont(font3);
		// Create a blank sheet
		HSSFSheet excelSheet = workbook.createSheet("PHC");

		// set header
		setExcelHeader(excelSheet, style);

		setExcelRows(excelSheet, getlRphcExclusionBean, my_style2, my_style3);

		setExcelMainHeader(excelSheet, my_style,"PHC- Exclusion");

		for (int i = 0; i < 20; i++) {
			excelSheet.autoSizeColumn(i);
		}

		writeExcel(workbook, exportFilesPath,filename);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
		
	
	}
	private static void writeExcel(HSSFWorkbook myWorkBook, String path,String filename) {
		String filePath = path + "/"+filename+".xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
			myWorkBook.write(fileOut);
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
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style,String mainhead) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(mainhead);
		cell.setCellStyle(my_style);
	}

	public void setExcelRows(HSSFSheet excelSheet, List<PhcExclusionBean> getlRphcExclusionBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		int prevRowCount = 4;
		String voyageId = "";
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			for (PhcExclusionBean objDtlList : getlRphcExclusionBean) {

				Row row1 = excelSheet.createRow((short) rowCount);
				 

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getSectorName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getMloshtname());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getFromDate());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getToDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getVoyages());

				 
				rowCount++;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Sector");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Customer Name");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Start Date");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("End Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Included Voyages");

			 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
