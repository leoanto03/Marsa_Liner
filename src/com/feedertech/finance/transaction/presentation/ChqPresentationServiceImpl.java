package com.feedertech.finance.transaction.presentation;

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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Transactional
@Service
public class ChqPresentationServiceImpl implements ChqPresentationService {

	@Autowired
	ChqPresentationDAO objChqPresentationDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<ChqPresentationBean> getPresentationHdrList(int limit, int offset, String formCode, String userId) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.getPresentationHdrList(limit, offset, formCode, userId);
	}

	@Override
	public ChqPresentationResultBean savePresentation(ChqPresentationBean chqPresentationBean) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.savePresentation(chqPresentationBean);
	}

	@Override
	public List<ChqPresentationBean> getRealisationList(int limit, int offset) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.getRealisationList(limit, offset);
	}

	@Override
	public List<ChqPresentationBean> getPresentationList() {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.getPresentationList();
	}

	@Override
	public boolean saveRealisation(ChqPresentationBean chqPresentationBean) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.saveRealisation(chqPresentationBean);
	}

	@Override
	public ChqPresentationBean getCreditNoteForEdit(String prCode) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.getCreditNoteForEdit(prCode);
	}

	@Override
	public ChqPresentationResultBean updatePresentation(ChqPresentationBean chqPresentationBean) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.updatePresentation(chqPresentationBean);
	}

	@Override
	public boolean deletePresentation(String prCode) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.deletePresentation(prCode);
	}
	

	@Override
	public boolean updatePresentationOld(ChqPresentationBean chqPresentationBean) {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.updatePresentationOld(chqPresentationBean);
	}

	@Override
	public List<ChqPresentationBean> getPresentationListEdit() {
		// TODO Auto-generated method stub
		return objChqPresentationDAO.getPresentationListEdit();
	}
	
	

	

	@Override
	public void excelExportChq(String filepath,String userId) {
		
		
		String Formcode = "F0252";
		String Exporttype=".xls";
		String ExportName="Cheque Presentation";
		List<ChqPresentationBean> listobj = objChqPresentationDAO.getPresentationHdrListEx(userId);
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
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
	        HSSFSheet excelSheet = workbook.createSheet("Cheque Presentation");
			
		
			// set main header
			setExcelMainHeader1(excelSheet, my_style);
			
			// set header
			setExcelHeader1(excelSheet, my_style1);

            setExcelRows1(excelSheet, listobj, my_style1, my_style2, my_style3);
			
			
			for (int i = 0; i < 8; i++) {
				excelSheet.autoSizeColumn(i);
			}
			writeExcel(workbook, filepath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

		

	}

	public void setExcelMainHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Cheque Presentation");
		cell.setCellStyle(my_style);
	}
	public void setExcelHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");
			
			

//			Cell cell1 = row.createCell(1);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Company");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Customer");

			Cell cell4 = row.createCell(2);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Cheque No");

//			Cell cell5 = row.createCell(4);
//			cell5.setCellStyle(my_style1);
//			cell5.setCellValue("Cheque Date");

			Cell cell6 = row.createCell(3);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Cheque Amount (USD)");
			
			Cell cell76 = row.createCell(4);
			cell76.setCellStyle(my_style1);
			cell76.setCellValue("Cheque Amount (AED)");

			Cell cell7 = row.createCell(5);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Cheque Received Date");

//			Cell cell8 = row.createCell(5);
//			cell8.setCellStyle(my_style1);
//			cell8.setCellValue("Presentation Date");

			Cell cell9 = row.createCell(6);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Drawn Bank");
			
//			Cell cell10 = row.createCell(7);
//			cell10.setCellStyle(my_style1);
//			cell10.setCellValue("Deposit Bank");
			
			Cell cell11 = row.createCell(7);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Pr Code");
			
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows1(HSSFSheet excelSheet,List<ChqPresentationBean> listobj , HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		try {

			for (ChqPresentationBean objEx : listobj) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				
				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);
			
//				Cell cell1 = row.createCell(1);
//				cell1.setCellStyle(my_style2);
//				cell1.setCellValue(objEx.getCompanyName());
//			
				
				Cell cell178 = row.createCell(1);
				cell178.setCellStyle(my_style2);
				cell178.setCellValue(objEx.getCustomerName());

				Cell cell4 = row.createCell(2);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objEx.getChqNo());
//
//				Cell cell5 = row.createCell(4);
//				cell5.setCellStyle(my_style3);
//				cell5.setCellValue(objEx.getChqDate());

				Cell cell6 = row.createCell(3);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objEx.getChqAmnt());
				
				Cell cell46 = row.createCell(4);
				cell46.setCellStyle(my_style3);
				cell46.setCellValue(objEx.getUsd());

				Cell cell7 = row.createCell(5);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objEx.getChqRcvdDate());

//				Cell cell8 = row.createCell(5);
//				cell8.setCellStyle(my_style3);
//				cell8.setCellValue(objEx.getPresentDate());

				Cell cell9 = row.createCell(6);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objEx.getDrwnBank());
				
//				Cell cell10 = row.createCell(7);
//				cell10.setCellStyle(my_style3);
//				cell10.setCellValue(objEx.getDepositBank());
//				
				
				Cell cell11 = row.createCell(7);
				cell11.setCellStyle(my_style3);
				cell11.setCellValue(objEx.getPrCode());
			

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static void writeExcel(HSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath+ "/Cheque_Presentation.xls";
		FileOutputStream fileOut = null;
		// System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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

	

	@Override
	public boolean excelExport(ChqPresentationBean chqPresentationBean, String filePath) throws Exception {
		// TODO Auto-generated method stub
		return false;
	}


}
