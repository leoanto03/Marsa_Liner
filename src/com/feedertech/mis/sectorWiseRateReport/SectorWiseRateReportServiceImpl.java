package com.feedertech.mis.sectorWiseRateReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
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

@Service
public class SectorWiseRateReportServiceImpl implements SectorWiseRateReportService {

	@Autowired
	SectorWiseRateReportDAO swrDAO;

	@Autowired
	ExportLogDAO exportdao;

	@Override
	public SectorWiseRateReportResultBean generateExcel(String exportFilesPath, SectorWiseRateReportBean objBean) {
		// TODO Auto-generated method stub

		String Formcode = "F3853";
		String Exporttype = ".xlsx";
		String ExportName = "SectorWiseRateReport";
		boolean success = false;
		SectorWiseRateReportResultBean rBean = new SectorWiseRateReportResultBean();

		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.LEMON_CHIFFON.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.WHITE.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderResultStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 8);
			subHeaderStyle.setFont(font1);

			XSSFSheet excelSheet = wb.createSheet("Sector Wise Rate");

			setExcelMainHeader(excelSheet, mainHeaderStyle, mainHeaderResultStyle, objBean, wb);

			setExcelSubHeader(excelSheet, subHeaderStyle, wb);

			rBean = setExcelRows(excelSheet, wb, objBean, subHeaderStyle);

			if (rBean.isSuccess()) {
				for (int i = 0; i < 14; i++) {
					excelSheet.autoSizeColumn(i);
				}
				writeExcel(wb, exportFilesPath);
			}

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;

	}

	private void writeExcel(XSSFWorkbook wb, String exportFilesPath) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/SectorWiseRateReport.xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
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

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {
			e.printStackTrace();

			return "";
		}

		return value;
	}

	public String checkdata(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {
			e.printStackTrace();
			return "0/0";
		}

		return value;
	}

	private SectorWiseRateReportResultBean setExcelRows(XSSFSheet excelSheet, XSSFWorkbook wb,
			SectorWiseRateReportBean objBean, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		SectorWiseRateReportResultBean rBean = new SectorWiseRateReportResultBean();
		CellStyle cellStyle1 = wb.createCellStyle();
		cellStyle1.setBorderBottom((short) 1);
		cellStyle1.setBorderTop((short) 1);
		cellStyle1.setBorderRight((short) 1);
		cellStyle1.setBorderLeft((short) 1);
		Row Row = null;
		int rowIndx = 4;

		try {

			List<Map<String, Object>> ResultList = swrDAO.generateExcel(objBean);

			if (ResultList.size() > 0) {

				for (Map rowdb : ResultList) {
					int colIndx = 0;

					Row = excelSheet.createRow(rowIndx);

					Cell cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("mloshortname"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(Double.parseDouble(checkdata(String.valueOf(rowdb.get("m20")))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(Double.parseDouble(checkdata(String.valueOf(rowdb.get("d20")))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(Double.parseDouble(checkdata(String.valueOf(rowdb.get("bafm20")))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(Double.parseDouble(checkdata(String.valueOf(rowdb.get("bafd20")))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(Double.parseDouble(checkdata(String.valueOf(rowdb.get("r20")))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("validFrom"))));
					cell.setCellStyle(cellStyle1);

					cell = Row.createCell((short) colIndx++);
					cell.setCellValue(checkData(String.valueOf(rowdb.get("validTill"))));
					cell.setCellStyle(cellStyle1);

					rowIndx++;
				}

				rBean.setSuccess(true);

			} else {
				rBean.setSuccess(false);
				rBean.setMessage("No Records Found..!");
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
			rBean.setMessage(e.toString());
		}
		return rBean;
	}

	private void setExcelSubHeader(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle, XSSFWorkbook wb) {
		// TODO Auto-generated method stub
		try {

			int count = 0;
			Row row0 = excelSheet.createRow((short) 3);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pol");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pod");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M20");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D20");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Valid From");

			cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Valid To");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderStyle,
			XSSFCellStyle mainHeaderResultStyle, SectorWiseRateReportBean objBean, XSSFWorkbook wb) {
		// TODO Auto-generated method stub

		String header = "";

		if (objBean.getSector() != null && !objBean.getSector().isEmpty()) {
			header += " Sector :- " + objBean.getSector();
		}
		if (objBean.getVesselId() != null && !objBean.getVesselId().isEmpty()) {
			header += " / Vessel :- " + objBean.getVesselId();
		}
		if (objBean.getVoyageNo() != null && !objBean.getVoyageNo().isEmpty()) {
			header += " / Voyage :- " + objBean.getVoyageNo();
		}
		if (objBean.getMloName() != null && !objBean.getMloName().isEmpty()) {
			header += " / Customer :- " + objBean.getMloName();
		}
		if (objBean.getPol() != null && !objBean.getPol().isEmpty()) {
			header += " / POL :- " + objBean.getPol();
		}
		if (objBean.getPod() != null && !objBean.getPod().isEmpty()) {
			header += " / POD :- " + objBean.getPod();
		}
		if (objBean.getFromDate() != null && !objBean.getFromDate().isEmpty()) {
			header += " / From Date :- " + objBean.getFromDate();
		}
		if (objBean.getToDate() != null && !objBean.getToDate().isEmpty()) {
			header += " / To Date :- " + objBean.getToDate();
		}

		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("Sector Wise Rate Report");

		row = excelSheet.createRow(2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 12));
		cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderResultStyle);
		cell.setCellValue(header);

	}

}
