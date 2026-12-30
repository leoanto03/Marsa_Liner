package com.feedertech.mis.balanceToLoadReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.salesmktg.reports.quotvsgenTariffReport.QuotVSGenTariffBean;

@Service
public class BalanceToLoadReportServiceImpl implements BalanceToLoadReportService {

	@Autowired
	BalanceToLoadReportDAO btlDAO;

	@Override
	public BalanceToLoadReportResultBean btlexport(String vessel, String voyage, String port, String filename, String slot) {
		// TODO Auto-generated method stub
		BalanceToLoadReportResultBean rBean = new BalanceToLoadReportResultBean();
		try {
			rBean = btlDAO.btlexport(vessel, voyage, port,slot);

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Consolas");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
//			my_style2.setFillBackgroundColor(IndexedColors.LEMON_CHIFFON.getIndex());
//			my_style2.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
//			my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			Font fonts = workbook.createFont();
			fonts.setFontName("Consolas");
			fonts.setFontHeight((short) 150);
			fonts.setColor(HSSFColor.BLACK.index);
			fonts.setFontHeightInPoints((short) 11);
			my_style2.setFont(fonts);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
//			my_style4.setFillBackgroundColor(IndexedColors.LEMON_CHIFFON.getIndex());
//			my_style4.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
//			my_style4.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			Font fonts1 = workbook.createFont();
			fonts1.setFontName("Consolas");
			fonts1.setFontHeight((short) 150);
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setFontHeightInPoints((short) 11);
			my_style4.setFont(fonts1);

			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style5.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
			my_style5.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			Font fonts2 = workbook.createFont();
			fonts2.setFontName("Consolas");
			fonts2.setFontHeight((short) 200);
			fonts2.setColor(HSSFColor.BLACK.index);
			fonts2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonts2.setFontHeightInPoints((short) 12);
			my_style5.setFont(fonts2);
			
			XSSFCellStyle my_style21 = workbook.createCellStyle();
			my_style21.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style21.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style21.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style21.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style21.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style21.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style21.setFillForegroundColor(HSSFColor.RED.index);
			my_style21.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			Font fonts21 = workbook.createFont();
			fonts21.setFontName("Consolas");
			fonts21.setFontHeight((short) 150);
			fonts21.setColor(HSSFColor.BLACK.index);
			fonts21.setFontHeightInPoints((short) 11);
			my_style21.setFont(fonts21);

			XSSFCellStyle my_style41 = workbook.createCellStyle();
			my_style41.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style41.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style41.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style41.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style41.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style41.setFillBackgroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			my_style41.setFillForegroundColor(HSSFColor.ROYAL_BLUE.index);
			my_style41.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			Font fonts41 = workbook.createFont();
			fonts41.setFontName("Consolas");
			fonts41.setFontHeight((short) 150);
			fonts41.setColor(HSSFColor.BLACK.index);
			fonts41.setFontHeightInPoints((short) 11);
			my_style41.setFont(fonts41);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Balance To Load");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, rBean, my_style2, my_style4,my_style21,my_style41);

			for (int i = 0; i < 29; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, ConfigurationProps.exportFilesPath, filename);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rBean;
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filename) {
		
		String l_str_file_out = filePath + "/" + filename;
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, BalanceToLoadReportResultBean rBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style4, XSSFCellStyle my_style21, XSSFCellStyle my_style41) {
		// TODO Auto-generated method stub
		int record = 2;
		try {

			for (BalanceToLoadReportBean objProformaBean : rBean.getBeanList()) {

				int colcount = 0;
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getVessel());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getSector());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getVoyage());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getPort_rotation());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getPol());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getPolseq());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getSlot());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getVslalloc());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getVslwgt());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getDftotteus());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getDftotweight());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getTotload());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getTotloadwgt());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getDftotload());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getDftotloadwgt());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getNondfload());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getNondfloadwgt());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getDfload());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getDfloadwgt());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getBaldfload());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getBaldfwgt());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getBalload());

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getBalwgt());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getTotal_reefer());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getTotal_imco());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getReefer());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getImco());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getBtlreefer());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objProformaBean.getBtlimco());
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objProformaBean.getLst_mdfy());
				
			}
			
			record = record + 3;
			
			Row row2 = excelSheet.createRow((short) record++);
			row2.setHeight((short) 350);

			Cell cell1 = row2.createCell(3);
			cell1.setCellStyle(my_style21);
			cell1.setCellValue("Notes**");
			
			row2 = excelSheet.createRow((short) record);
			
			cell1 = row2.createCell(3);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("NON DF ROB is Including NON DF Loadings");
			cell1 = row2.createCell(4);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(5);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(6);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(7);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(8);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(record, record,3,8));
			
			record++;

			row2 = excelSheet.createRow((short) record);

			cell1 = row2.createCell(3);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("DF ROB is including DF loadings");
			cell1 = row2.createCell(4);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(5);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(6);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(7);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row2.createCell(8);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(record, record, 3,8));
			
			record++;
			
			Row row3 = excelSheet.createRow((short) record);
			row3.setHeight((short) 350);

			cell1 = row3.createCell(3);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("BTL with DF = (Vsl. Allo - DF Alloc.) - Non DF ROB");
			cell1 = row3.createCell(4);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(5);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(6);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(7);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(8);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(record, record,3,8));
			
			record++;
			
			row3 = excelSheet.createRow((short) record);

			cell1 = row3.createCell(3);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("BTL Underutilized = Vsl. Allo - Non DF ROB - DF ROB");
			cell1 = row3.createCell(4);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(5);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(6);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(7);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			cell1 = row3.createCell(8);
			cell1.setCellStyle(my_style41);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(record, record,3,8));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style5) {
		// TODO Auto-generated method stub
		int colcount = 0;
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Vessel");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Sector");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Voyage");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Port Rotation");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("POL");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("POL Seq.");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Slot");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Vessel Allocation for TEUS");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Vessel allocation for Weight");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("DF Quot Allocation for TEUS");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("DF Quot Allocation for Weight");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Loaded NON DF TEUS ");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Loaded NON DF Weight");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Loaded DF TEUS ");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Loaded DF Weight");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Non DF TEUS");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Non DF Weight");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total DF TEUS");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total DF Weight");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("BTL with DF");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("BTL with DF Wgt");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("BTL Underutilized TEU");

			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("BTL Underutilized Wgt");
			
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Reefer Allocation");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Total Imco Allocation");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Reefer Loaded");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Imco Loaded");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("BTL Reefer");
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("BTL Imco");
			
			
			cell1 = row1.createCell(colcount++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("Last Modified");
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		// TODO Auto-generated method stub
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 400);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0,0,29));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Balance To Load Report");
		cell.setCellStyle(my_style);
	}

	@Override
	public BalanceToLoadReportResultBean viewReport(String vessel, String voyage, String port,String slot) {
		// TODO Auto-generated method stub
		return btlDAO.btlexport(vessel, voyage, port,slot);
	}

	@Override
	public List<SelectivityBean> getServiceVoyageList(String serviceId) {
		// TODO Auto-generated method stub
		return btlDAO.getServiceVoyageList(serviceId);
	}

	@Override
	public ChartBean getVoyageList(String vesselId, String serviceId) {
		// TODO Auto-generated method stub
		return btlDAO.getVoyageList(vesselId,serviceId);
	}

}
