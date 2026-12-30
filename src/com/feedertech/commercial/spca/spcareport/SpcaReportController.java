package com.feedertech.commercial.spca.spcareport;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/spcareport")
public class SpcaReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SpcaReportController.class);

	@Autowired
	private SpcaReportService spcaReportService;

	@RequestMapping("/getVessel")
	public @ResponseBody List<SpcaReportBean> getVesselList() throws CustomException {
		List<SpcaReportBean> vesselList = new ArrayList<SpcaReportBean>();

		try {
			vesselList = spcaReportService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/getInActiveVessel")
	public @ResponseBody List<SpcaReportBean> getInActiveVesselList() throws CustomException {
		List<SpcaReportBean> vesselList = new ArrayList<SpcaReportBean>();

		try {
			vesselList = spcaReportService.getInActiveVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/getVoyage")
	public @ResponseBody List<SpcaReportBean> getVoyageList(@RequestBody String vesselCode) throws CustomException {
		List<SpcaReportBean> vesselList = new ArrayList<SpcaReportBean>();

		try {
			vesselList = spcaReportService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}
	
	@RequestMapping("/getVoyageByVessel")
	public @ResponseBody SpcaReportResultBean getVoyageByVessel(@RequestBody String vesselCode) throws CustomException {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		try {
			spcaReportResultBean = spcaReportService.getVoyageByVessel(vesselCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return spcaReportResultBean;
	}

	@RequestMapping(value = "/exportExcelSPCAReport")
	public @ResponseBody SpcaReportResultBean exportExcel(@RequestBody SpcaReportBean spcaReportBean, HttpServletRequest request, HttpServletRequest response) throws CustomException {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		try {
			System.out.println("report=");
			String pdfFile = ConfigurationProps.exportFilesPath + "/SPCAReprt.xls";
			List<SpcaReportBeanDtl> spcaReportData = spcaReportService.getSPCAReportData(spcaReportBean);
			excellexport(spcaReportData, pdfFile);
			spcaReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return spcaReportResultBean;

	}

	@RequestMapping(value = "/exportExcelSPCAAverageReport")
	public @ResponseBody SpcaReportResultBean exportExcelAverage(@RequestBody SpcaReportBean spcaReportBean, HttpServletRequest request, HttpServletRequest response) throws CustomException {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		try {
			System.out.println("report=");
			String pdfFile = ConfigurationProps.exportFilesPath + "/SPCAReprtAvg.xls";
			List<SpcaReportBeanDtl> spcaReportData = spcaReportService.getAverageSPCAReportData(spcaReportBean);
			excellexportAvg(spcaReportData, pdfFile);
			spcaReportResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return spcaReportResultBean;

	}

	@RequestMapping(value = "/exportExcelNoonReport")
	public @ResponseBody SpcaReportResultBean exportExcelNoonReport(@RequestBody SpcaReportBean spcaReportBean, HttpServletRequest request, HttpServletRequest response) throws CustomException {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		try {
			System.out.println("report=");
			String pdfFile = ConfigurationProps.exportFilesPath;
			spcaReportService.excellexportNoon(spcaReportBean, pdfFile);
			spcaReportResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return spcaReportResultBean;

	}
	
	public void excellexport(List<SpcaReportBeanDtl> spcaReportBeanDtl, String filePath) {
		FileInputStream fileInputStream = null;

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle header_style = workbook.createCellStyle();
			header_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			header_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			header_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			header_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			header_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			header_style.setAlignment(header_style.ALIGN_CENTER);
			header_style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			header_style.setFillPattern(header_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 10);
			header_style.setFont(font);

			HSSFCellStyle footer_style = workbook.createCellStyle();
			footer_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			footer_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			footer_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			footer_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			footer_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			footer_style.setAlignment(footer_style.ALIGN_RIGHT);
			footer_style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			footer_style.setFillPattern(footer_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 10);
			footer_style.setFont(font1);

			HSSFCellStyle left_align_cell_style = workbook.createCellStyle();
			left_align_cell_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			left_align_cell_style.setAlignment(left_align_cell_style.ALIGN_LEFT);
			left_align_cell_style.setFillForegroundColor(HSSFColor.WHITE.index);
			left_align_cell_style.setFillPattern(left_align_cell_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);
			left_align_cell_style.setFont(font2);

			HSSFCellStyle right_align_cell_style = workbook.createCellStyle();
			right_align_cell_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			right_align_cell_style.setAlignment(right_align_cell_style.ALIGN_RIGHT);
			right_align_cell_style.setFillForegroundColor(HSSFColor.WHITE.index);
			right_align_cell_style.setFillPattern(right_align_cell_style.SOLID_FOREGROUND);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font5.setFontHeightInPoints((short) 10);
			right_align_cell_style.setFont(font5);

			HSSFPalette palette = workbook.getCustomPalette();
			HSSFColor myColor = palette.findSimilarColor(153, 255, 255);
			HSSFCellStyle lightBlue = workbook.createCellStyle();
			lightBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightBlue.setFillForegroundColor(myColor.getIndex());
			lightBlue.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor yellowColor = palette.findSimilarColor(255, 255, 153);
			HSSFCellStyle lightYellowBg = workbook.createCellStyle();
			lightYellowBg.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setFillForegroundColor(yellowColor.getIndex());
			lightYellowBg.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor roseColor = palette.findSimilarColor(255, 155, 204);
			HSSFCellStyle lightRose = workbook.createCellStyle();
			lightRose.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightRose.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightRose.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightRose.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightRose.setFillForegroundColor(roseColor.getIndex());
			lightRose.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor redColor = palette.findSimilarColor(255, 204, 204);
			HSSFCellStyle lightred = workbook.createCellStyle();
			lightred.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightred.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightred.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightred.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightred.setFillForegroundColor(redColor.getIndex());
			lightred.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor greenColor = palette.findSimilarColor(102, 255, 181);
			HSSFCellStyle lightGreen = workbook.createCellStyle();
			lightGreen.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightGreen.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightGreen.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightGreen.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightGreen.setFillForegroundColor(greenColor.getIndex());
			lightGreen.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor voiletColor = palette.findSimilarColor(204, 204, 255);
			HSSFCellStyle lightVoilet = workbook.createCellStyle();
			lightVoilet.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightVoilet.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightVoilet.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightVoilet.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightVoilet.setFillForegroundColor(voiletColor.getIndex());
			lightVoilet.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("SPCA Report");

			// set main header
			// setExcelMainHeader(excelSheet, header_style);

			// set header
			setExcelHeader(excelSheet, header_style);

			// set Data
			setExcelRows(excelSheet, spcaReportBeanDtl, header_style, footer_style, left_align_cell_style, right_align_cell_style, lightBlue, lightYellowBg, lightred, lightGreen, lightVoilet);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void excellexportAvg(List<SpcaReportBeanDtl> spcaReportBeanDtl, String filePath) {
		FileInputStream fileInputStream = null;

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle header_style = workbook.createCellStyle();
			header_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			header_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			header_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			header_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			header_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			header_style.setAlignment(header_style.ALIGN_CENTER);
			header_style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			header_style.setFillPattern(header_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 10);
			header_style.setFont(font);

			HSSFCellStyle footer_style = workbook.createCellStyle();
			footer_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			footer_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			footer_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			footer_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			footer_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			footer_style.setAlignment(footer_style.ALIGN_RIGHT);
			footer_style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			footer_style.setFillPattern(footer_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 10);
			footer_style.setFont(font1);

			HSSFCellStyle left_align_cell_style = workbook.createCellStyle();
			left_align_cell_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			left_align_cell_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			left_align_cell_style.setAlignment(left_align_cell_style.ALIGN_LEFT);
			left_align_cell_style.setFillForegroundColor(HSSFColor.WHITE.index);
			left_align_cell_style.setFillPattern(left_align_cell_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);
			left_align_cell_style.setFont(font2);

			HSSFCellStyle right_align_cell_style = workbook.createCellStyle();
			right_align_cell_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			right_align_cell_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			right_align_cell_style.setAlignment(right_align_cell_style.ALIGN_RIGHT);
			right_align_cell_style.setFillForegroundColor(HSSFColor.WHITE.index);
			right_align_cell_style.setFillPattern(right_align_cell_style.SOLID_FOREGROUND);
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font5.setFontHeightInPoints((short) 10);
			right_align_cell_style.setFont(font5);

			HSSFPalette palette = workbook.getCustomPalette();
			HSSFColor myColor = palette.findSimilarColor(153, 255, 255);
			HSSFCellStyle lightBlue = workbook.createCellStyle();
			lightBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightBlue.setFillForegroundColor(myColor.getIndex());
			lightBlue.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor yellowColor = palette.findSimilarColor(255, 255, 153);
			HSSFCellStyle lightYellowBg = workbook.createCellStyle();
			lightYellowBg.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightYellowBg.setFillForegroundColor(yellowColor.getIndex());
			lightYellowBg.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			HSSFColor roseColor = palette.findSimilarColor(255, 155, 204);
			HSSFCellStyle lightRose = workbook.createCellStyle();
			lightRose.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			lightRose.setBorderRight(HSSFCellStyle.BORDER_THIN);
			lightRose.setBorderTop(HSSFCellStyle.BORDER_THIN);
			lightRose.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			lightRose.setFillForegroundColor(roseColor.getIndex());
			lightRose.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("SPCA Report");

			// set main header
			// setExcelMainHeader(excelSheet, header_style);

			// set header
			setExcelHeaderAvg(excelSheet, header_style, lightYellowBg, lightBlue, lightRose);

			// set Data
			setExcelRowsAvg(excelSheet, spcaReportBeanDtl, header_style, footer_style, left_align_cell_style, right_align_cell_style, lightBlue);

			writeExcel(workbook, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		try {

			Row row = excelSheet.createRow((short) 0);

			for (int i = 0; i < 7; i++) {
				Cell cell = row.createCell((short) i);
				cell.setCellValue("");
				cell.setCellStyle(my_style);
			}
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 7, 10));
			Cell cell = row.createCell((short) 7);
			cell.setCellValue("TIME");
			cell.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 11, 13));
			Cell cell1 = row.createCell((short) 11);
			cell1.setCellValue("FUEL OIL");
			cell1.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 14, 16));
			Cell cell2 = row.createCell((short) 14);
			cell2.setCellValue("GAS OIL");
			cell2.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 17, 23));
			Cell cell3 = row.createCell((short) 17);
			cell3.setCellValue("SEA STATE");
			cell3.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 23, 24));
			Cell cell4 = row.createCell((short) 23);
			cell4.setCellValue("Bunker OIL");
			cell4.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 25, 27));
			Cell cell5 = row.createCell((short) 25);
			cell5.setCellValue("FUEL OIL");
			cell5.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 28, 30));
			Cell cell6 = row.createCell((short) 28);
			cell6.setCellValue("GAS OIL");
			cell6.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 31, 34));
			Cell cell7 = row.createCell((short) 31);
			cell7.setCellValue("REEFERS");
			cell7.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 35, 39));
			Cell cell8 = row.createCell((short) 35);
			cell8.setCellValue("CARGO WEIGHT");
			cell8.setCellStyle(my_style);

			Cell cell9 = row.createCell((short) 40);
			cell9.setCellValue("");
			cell9.setCellStyle(my_style);
			for (int i = 7; i < 17; i++) {
				excelSheet.autoSizeColumn(i);
			}
			String headerArr[] = { "ARRIVAL DATE/TIME", "PORT", "COUNTRY", "DIST COVER", "SPEED", "Per day", "TCP SPEED", "GMT", "ACT (Hrs)", "ACT (Days)", "TCP", "ROB", "ACT", "TCP", "ROB", "ACT", "TCP", "NW/ NE/SW", "SEA", "DEPATURE DATE/TIME", "GMT", "NO.OF HRS", "NO.OF DAYs", "PER DAY (FO)", "FO", "GO", "ROB", "ACT", "TCP", "ROB", "ACT", "TCP", "A", "D", "L", "T", "A", "D", "L", "T", "UNDESC CARGO" };
			Row row1 = excelSheet.createRow((short) 1);

			for (int i = 0; i < headerArr.length; i++) {
				Cell cellHdr = row1.createCell((short) i);
				cellHdr.setCellValue(headerArr[i]);
				cellHdr.setCellStyle(my_style);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderAvg(HSSFSheet excelSheet, HSSFCellStyle my_style, HSSFCellStyle lightYellowBg, HSSFCellStyle lightBlue, HSSFCellStyle lightRose) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));
			Cell cell0 = row1.createCell((short) 0);
			cell0.setCellValue("");
			cell0.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 7, 16));
			Cell cell01 = row1.createCell((short) 7);
			cell01.setCellValue("BUNKER CONSUMPTION");
			cell01.setCellStyle(lightYellowBg);

			Row row = excelSheet.createRow((short) 2);

			for (int i = 0; i < 2; i++) {
				Cell cell = row.createCell((short) i);
				cell.setCellValue("");
				cell.setCellStyle(my_style);
			}

			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 2, 3));
			Cell cell = row.createCell((short) 2);
			cell.setCellValue("TIME [in hours]");
			cell.setCellStyle(my_style);
			for (int i = 3; i < 7; i++) {
				Cell cell2 = row.createCell((short) i);
				cell2.setCellValue("");
				cell2.setCellStyle(my_style);
			}
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 7, 8));
			Cell cell1 = row.createCell((short) 7);
			cell1.setCellValue("TOTAL");
			cell1.setCellStyle(my_style);
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 9, 10));
			Cell cell2 = row.createCell((short) 9);
			cell2.setCellValue("TOTAL Steaming Cons");
			cell2.setCellStyle(lightBlue);
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 11, 12));
			Cell cell3 = row.createCell((short) 11);
			cell3.setCellValue("TOTAL Port Cons");
			cell3.setCellStyle(lightRose);
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 13, 14));
			Cell cell4 = row.createCell((short) 13);
			cell4.setCellValue("AVERAGE Steaming Cons/day");
			cell4.setCellStyle(lightBlue);
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 15, 16));
			Cell cell5 = row.createCell((short) 15);
			cell5.setCellValue("AVERAGE Port Cons/day");
			cell5.setCellStyle(lightRose);

			String headerArr[] = { "SECTOR", "VOY-NO.", "STEAMING", "PORT", "TOTAL NO.OF DAYS", "DISTANCE (NM) ", "AVG SPEED (Knts)", "FO", "DO", "FO", "DO", "FO", "DO", "FO", "DO", "STEAMING", "PORT" };
			Row row2 = excelSheet.createRow((short) 3);

			for (int i = 0; i < headerArr.length; i++) {
				Cell cellHdr = row2.createCell((short) i);
				cellHdr.setCellValue(headerArr[i]);
				if (i == 9 || i == 10 || i == 13 || i == 14) {
					cellHdr.setCellStyle(lightBlue);
				} else if (i == 11 || i == 12 || i == 15 || i == 16) {
					cellHdr.setCellStyle(lightRose);
				} else {
					cellHdr.setCellStyle(my_style);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsAvg(HSSFSheet excelSheet, List<SpcaReportBeanDtl> spcaReportBeanDtlList, HSSFCellStyle header_style, HSSFCellStyle footer_style, HSSFCellStyle left_align_cell_style, HSSFCellStyle right_align_cell_style, HSSFCellStyle greenBackgroundStyle) {

		int record = 4, sno = 1;
		try {

			double avgTotalPort = 0.0;
			double avgTotalPortSteaming = 0.0;
			double avgSteamingDO = 0.0;
			double avgSteamingFO = 0.0;
			double avgSpeed = 0.0;

			DecimalFormat df = new DecimalFormat("##.##");
			for (SpcaReportBeanDtl spcaReportBeanDtl : spcaReportBeanDtlList) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(left_align_cell_style);
				cell1.setCellValue(spcaReportBeanDtl.getSectorId());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(left_align_cell_style);
				cell1.setCellValue(spcaReportBeanDtl.getVoyageNo());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getTimeACTHrs()));

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getSeaStateHrs()));

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(right_align_cell_style);

				cell1.setCellValue(df.format(convertToDouble(spcaReportBeanDtl.getTimeACTHrs()) / 24));

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getDistanceCover()));

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(right_align_cell_style);
				if (convertToDouble(spcaReportBeanDtl.getTimeACTHrs()) > 0) {
					avgSpeed = convertToDouble(spcaReportBeanDtl.getDistanceCover()) / convertToDouble(spcaReportBeanDtl.getTimeACTHrs());
				} else {
					avgSpeed = 0;
				}
				cell1.setCellValue(df.format(avgSpeed));
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilACT()) + convertToDouble(spcaReportBeanDtl.getFuelOilACT1()));

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilACT()) + convertToDouble(spcaReportBeanDtl.getGasOilACT1()));

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilACT()));

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilACT()));

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilACT1()));

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilACT1()));

				if (convertToDouble(spcaReportBeanDtl.getTimeACTHrs()) > 0) {
					avgSteamingFO = convertToDouble(spcaReportBeanDtl.getFuelOilACT()) / (convertToDouble(spcaReportBeanDtl.getTimeACTHrs()) / 24);
				} else {
					avgSteamingFO = 0;
				}
				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(df.format(avgSteamingFO));

				if (convertToDouble(spcaReportBeanDtl.getTimeACTHrs()) > 0) {
					avgSteamingDO = convertToDouble(spcaReportBeanDtl.getGasOilACT()) / (convertToDouble(spcaReportBeanDtl.getTimeACTHrs()) / 24);
				} else {
					avgSteamingDO = 0;
				}
				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(df.format(avgSteamingDO));

				if (convertToDouble(spcaReportBeanDtl.getSeaStateHrs()) > 0) {
					avgTotalPortSteaming = convertToDouble(spcaReportBeanDtl.getFuelOilACT1()) / (convertToDouble(spcaReportBeanDtl.getSeaStateHrs()) / 24);
				} else {
					avgTotalPortSteaming = 0;
				}
				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(df.format(avgTotalPortSteaming));

				if (convertToDouble(spcaReportBeanDtl.getSeaStateHrs()) > 0) {
					avgTotalPort = convertToDouble(spcaReportBeanDtl.getGasOilACT1()) / (convertToDouble(spcaReportBeanDtl.getSeaStateHrs()) / 24);
				} else {
					avgTotalPort = 0;
				}
				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(df.format(avgTotalPort));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<SpcaReportBeanDtl> spcaReportBeanDtlList, HSSFCellStyle header_style, HSSFCellStyle footer_style, HSSFCellStyle left_align_cell_style, HSSFCellStyle right_align_cell_style, HSSFCellStyle lightBlue, HSSFCellStyle lightYellowBg, HSSFCellStyle redColor, HSSFCellStyle lightGreen, HSSFCellStyle lightVoilet) {

		int record = 2, sno = 1;
		try {
			double totalDistCover = 0.0;
			double totalSpeed = 0.0;
			double totalTimeACTHrs = 0.0;
			double totalTimeACTDays = 0.0;
			double totalTimeTCP = 0.0;
			double totalFuelOilACT = 0.0;
			double totalFuelOilTCP = 0.0;
			double totalGassOilACT = 0.0;
			double totalGassOilTCP = 0.0;
			double totalSeaNoOfHrs = 0.0;
			double totalSeaNoOfDays = 0.0;
			double total1BunkerFO = 0.0;
			double total1BunkerGO = 0.0;
			double totalFuelOilTCP1 = 0.0;
			double totalFuelOilACT1 = 0.0;
			double totalGassOilACT1 = 0.0;
			double totalGassOilTCP1 = 0.0;
			double total1ReeferT = 0.0;
			double totalCargoWeightT = 0.0;
			double divided = 0.0;
			double totalUnDescCargo = 0.0;

			for (SpcaReportBeanDtl spcaReportBeanDtl : spcaReportBeanDtlList) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(left_align_cell_style);
				cell1.setCellValue(spcaReportBeanDtl.getArrivalDate());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(left_align_cell_style);
				cell1.setCellValue(spcaReportBeanDtl.getArrivalPort());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(left_align_cell_style);
				cell1.setCellValue(spcaReportBeanDtl.getCountry());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(right_align_cell_style);
				totalDistCover = totalDistCover + convertToDouble(spcaReportBeanDtl.getDistanceCover());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getDistanceCover()));

				cell1 = row1.createCell((short) 4);
				// cell1.setCellStyle(right_align_cell_style);
				cell1.setCellStyle(lightBlue);
				totalSpeed = totalSpeed + convertToDouble(spcaReportBeanDtl.getSpeed());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getSpeed()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 5);
				// cell1.setCellStyle(right_align_cell_style);
				cell1.setCellStyle(lightVoilet);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getPerDayFO()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 6);
				// cell1.setCellStyle(right_align_cell_style);
				cell1.setCellStyle(lightYellowBg);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getTcpSpeed()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 7);
				// cell1.setCellStyle(left_align_cell_style);
				cell1.setCellStyle(lightGreen);
				cell1.setCellValue(spcaReportBeanDtl.getTimeGMT());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(lightBlue);
				totalTimeACTHrs = totalTimeACTHrs + convertToDouble(spcaReportBeanDtl.getTimeACTHrs());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getTimeACTHrs()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(lightVoilet);
				totalTimeACTDays = totalTimeACTDays + convertToDouble(spcaReportBeanDtl.getTimeACTDays());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getTimeACTDays()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(lightYellowBg);
				totalTimeTCP = totalTimeTCP + convertToDouble(spcaReportBeanDtl.getTimeTCP());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getTimeTCP()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(lightGreen);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilROB()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(right_align_cell_style);
				totalFuelOilACT = totalFuelOilACT + convertToDouble(spcaReportBeanDtl.getFuelOilACT());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilACT()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(lightBlue);
				totalFuelOilTCP = totalFuelOilTCP + convertToDouble(spcaReportBeanDtl.getFuelOilTCP());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilTCP()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(lightVoilet);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilROB()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(lightYellowBg);
				totalGassOilACT = totalGassOilACT + convertToDouble(spcaReportBeanDtl.getGasOilACT());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilACT()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(lightGreen);
				totalGassOilTCP = totalGassOilTCP + convertToDouble(spcaReportBeanDtl.getGasOilTCP());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilTCP()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getSeaStateDirection()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(lightBlue);
				// cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getSeaStateSEA()));
				cell1.setCellValue(spcaReportBeanDtl.getSeaStateSEA());
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 19);
				cell1.setCellStyle(lightVoilet);
				cell1.setCellValue(spcaReportBeanDtl.getSeaStateDepatureDt());

				cell1 = row1.createCell((short) 20);
				cell1.setCellStyle(lightYellowBg);
				cell1.setCellValue(spcaReportBeanDtl.getSeaStateGMT());
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 21);
				cell1.setCellStyle(lightGreen);
				totalSeaNoOfHrs = totalSeaNoOfHrs + convertToDouble(spcaReportBeanDtl.getSeaStateHrs());
				cell1.setCellValue(spcaReportBeanDtl.getSeaStateHrs());
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 22);
				cell1.setCellStyle(right_align_cell_style);
				totalSeaNoOfDays = totalSeaNoOfDays + convertToDouble(spcaReportBeanDtl.getSeaStateDays());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getSeaStateDays()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 23);
				cell1.setCellStyle(lightBlue);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getSeaStatePerDayFO()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 24);
				cell1.setCellStyle(lightVoilet);
				total1BunkerFO = total1BunkerFO + convertToDouble(spcaReportBeanDtl.getBunkerFO());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getBunkerFO()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 25);
				cell1.setCellStyle(lightYellowBg);
				total1BunkerGO = total1BunkerGO + convertToDouble(spcaReportBeanDtl.getBunkerGO());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getBunkerGO()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 26);
				cell1.setCellStyle(lightGreen);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilROB1()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 27);
				cell1.setCellStyle(right_align_cell_style);
				totalFuelOilACT1 = totalFuelOilACT1 + convertToDouble(spcaReportBeanDtl.getFuelOilACT1());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilACT1()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 28);
				cell1.setCellStyle(lightBlue);
				totalFuelOilTCP1 = totalFuelOilTCP1 + convertToDouble(spcaReportBeanDtl.getFuelOilTCP1());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getFuelOilTCP1()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 29);
				cell1.setCellStyle(lightVoilet);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilROB1()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 30);
				cell1.setCellStyle(lightYellowBg);
				totalGassOilACT1 = totalGassOilACT1 + convertToDouble(spcaReportBeanDtl.getGasOilACT1());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilACT1()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 31);
				cell1.setCellStyle(lightGreen);
				totalGassOilTCP1 = totalGassOilTCP1 + convertToDouble(spcaReportBeanDtl.getGasOilTCP1());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getGasOilTCP1()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 32);
				cell1.setCellStyle(right_align_cell_style);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getReeferA()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 33);
				cell1.setCellStyle(lightBlue);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getReeferD()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 34);
				cell1.setCellStyle(lightVoilet);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getReeferL()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 35);
				cell1.setCellStyle(lightYellowBg);
				total1ReeferT = total1ReeferT + convertToDouble(spcaReportBeanDtl.getReeferT());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getReeferT()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 36);
				cell1.setCellStyle(lightGreen);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getCargoWeightA()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 37);
				cell1.setCellStyle(lightBlue);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getCargoWeightD()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 38);
				cell1.setCellStyle(lightVoilet);
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getCargoWeightL()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 39);
				cell1.setCellStyle(lightYellowBg);
				totalCargoWeightT = totalCargoWeightT + convertToDouble(spcaReportBeanDtl.getCargoWeightT());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getCargoWeightT()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

				cell1 = row1.createCell((short) 40);
				cell1.setCellStyle(lightGreen);
				totalUnDescCargo = totalUnDescCargo + convertToDouble(spcaReportBeanDtl.getUndescCargo());
				cell1.setCellValue(convertToDouble(spcaReportBeanDtl.getUndescCargo()));
				// cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

			}
			DecimalFormat df = new DecimalFormat("##.##");
			// for (int j = 0; j < 5; j++) {
			Row row1 = excelSheet.createRow((short) record++);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalDistCover));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format((totalDistCover / totalTimeACTHrs)));

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalTimeACTHrs));

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalTimeACTDays));

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalTimeTCP));

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalFuelOilACT));

			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalFuelOilTCP));

			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalGassOilACT));

			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalGassOilTCP));

			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalSeaNoOfHrs));

			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalSeaNoOfDays));

			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(total1BunkerFO));

			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(total1BunkerGO));

			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 27);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalFuelOilACT1));

			cell1 = row1.createCell((short) 28);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalFuelOilTCP1));

			cell1 = row1.createCell((short) 29);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 30);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalGassOilACT1));

			cell1 = row1.createCell((short) 31);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalGassOilTCP1));

			cell1 = row1.createCell((short) 32);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 33);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 34);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 35);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(total1ReeferT));

			cell1 = row1.createCell((short) 36);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 37);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 38);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue("");
			cell1 = row1.createCell((short) 39);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalCargoWeightT));

			cell1 = row1.createCell((short) 40);
			cell1.setCellStyle(footer_style);
			cell1.setCellValue(df.format(totalUnDescCargo));

			String summaryHdrArr[] = { "Average Speed per day", "Average Consumption of FO per day while steaming", "Average Consumption of DO per day while steaming", "Average consumption of FO per day while in port", "Average Consumption of DO per day while in Port and Manouvering", "No. of Days (voyage)", "Total FO Consumed", "Total GO Consumed" };
			double summaryValArr[] = { (totalDistCover / totalTimeACTHrs), (totalFuelOilACT / (totalTimeACTHrs / 24)), (totalGassOilACT / (totalTimeACTHrs / 24)), (totalFuelOilACT1 / (totalSeaNoOfHrs / 24)), (totalGassOilACT1 / (totalSeaNoOfHrs / 24)), (totalTimeACTDays + totalSeaNoOfDays), (totalFuelOilACT + totalFuelOilACT1), (totalGassOilACT + totalGassOilACT1) };
			int rowCount = record + 5;
			System.out.println("row count=" + rowCount);
			for (int i = rowCount, c = 0; i < (rowCount + summaryHdrArr.length); i++, c++) {
				excelSheet.addMergedRegion(new CellRangeAddress(i, i, 1, 5));
				Row row2 = excelSheet.createRow((short) i);
				row2.setHeight((short) 350);
				Cell cell2 = row2.createCell((short) 1);
				cell2.setCellStyle(left_align_cell_style);
				cell2.setCellValue(summaryHdrArr[c]);
				cell2 = row2.createCell((short) 6);
				cell2.setCellStyle(right_align_cell_style);
				cell2.setCellValue(df.format(summaryValArr[c]));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath;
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

	private double convertToDouble(String strVal) {
		if (strVal != null && !strVal.trim().isEmpty()) {
			DecimalFormat df = new DecimalFormat("##.##");
			return Double.parseDouble(df.format(Double.parseDouble(strVal)));
		} else {
			return 0;
		}

	}
	


	@RequestMapping(value = "/exportSPCA")
	public @ResponseBody SpcaReportResultBean exportSPCA(@RequestBody SpcaReportBean spcaReportBean, HttpServletRequest request, HttpServletRequest response) throws CustomException {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		try {
			String pdfFile = ConfigurationProps.exportFilesPath + "/SPCA.xlsx";
			List<SpcaReportBeanDtl> spcaReportData = spcaReportService.exportSPCA(spcaReportBean);
			excellexportSPCA(spcaReportData, pdfFile);
			spcaReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return spcaReportResultBean;

	}

	private void excellexportSPCA(List<SpcaReportBeanDtl> spcaReportData, String filePath) {

try{
	XSSFWorkbook workbook = new XSSFWorkbook();
	
	XSSFCellStyle header_style = workbook.createCellStyle();
	header_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	header_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
	header_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
	header_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	header_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	Font font = workbook.createFont();
	font.setFontHeight((short) 200);
	font.setFontName("Arial");
	font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 10);
	header_style.setFont(font);
	
	XSSFSheet  sheet = workbook.createSheet("SPCA");

	// set header
	setExcelHeader(sheet, header_style,spcaReportData);

	 

	for (int i = 0; i < 33; i++) {
		sheet.autoSizeColumn(i);
	}

	// export excell
	writeExcelSPCA(workbook, filePath);

	
}catch(DataAccessException e){
	e.printStackTrace();
}
		
	}

	private void setExcelHeader(XSSFSheet sheet, XSSFCellStyle style,List<SpcaReportBeanDtl> spcaReportData) {
		Row row = sheet.createRow((short) 0);

		Cell cell1 = row.createCell((short) 0);
		cell1.setCellStyle(style);
		cell1.setCellValue("Report");

		cell1 = row.createCell((short) 1);
		cell1.setCellStyle(style);
		cell1.setCellValue("Date/Time");

		cell1 = row.createCell((short) 2);
		cell1.setCellStyle(style);
		cell1.setCellValue("GMT");

		cell1 = row.createCell((short) 3);
		cell1.setCellStyle(style);
		cell1.setCellValue("A/D Draft");

		cell1 = row.createCell((short) 4);
		cell1.setCellStyle(style);
		cell1.setCellValue("Port");

		cell1 = row.createCell((short) 5);
		cell1.setCellStyle(style);
		cell1.setCellValue("Country");

		cell1 = row.createCell((short) 6);
		cell1.setCellStyle(style);
		cell1.setCellValue("Dist (N/M)");

		cell1 = row.createCell((short) 7);
		cell1.setCellStyle(style);
		cell1.setCellValue("Speed (ACT)");

		cell1 = row.createCell((short) 8);
		cell1.setCellStyle(style);
		cell1.setCellValue("Speed (TCP)");

		cell1 = row.createCell((short) 9);
		cell1.setCellStyle(style);
		cell1.setCellValue("Per Day Cons");

		cell1 = row.createCell((short) 10);
		cell1.setCellStyle(style);
		cell1.setCellValue("ACT");

		cell1 = row.createCell((short) 11);
		cell1.setCellStyle(style);
		cell1.setCellValue("TCP");

		cell1 = row.createCell((short) 12);
		cell1.setCellStyle(style);
		cell1.setCellValue("No.of Hours");

		cell1 = row.createCell((short) 13);
		cell1.setCellStyle(style);
		cell1.setCellValue("No.of Days");

		cell1 = row.createCell((short) 14);
		cell1.setCellStyle(style);
		cell1.setCellValue("FO Supply");

		cell1 = row.createCell((short) 15);
		cell1.setCellStyle(style);
		cell1.setCellValue("FO ROB");

		cell1 = row.createCell((short) 16);
		cell1.setCellStyle(style);
		cell1.setCellValue("FO (ACT)");

		cell1 = row.createCell((short) 17);
		cell1.setCellStyle(style);
		cell1.setCellValue("FO (TCP)");

		cell1 = row.createCell((short) 18);
		cell1.setCellStyle(style);
		cell1.setCellValue("GO Supply");

		cell1 = row.createCell((short) 19);
		cell1.setCellStyle(style);
		cell1.setCellValue("GO ROB");

		cell1 = row.createCell((short) 20);
		cell1.setCellStyle(style);
		cell1.setCellValue("GO (ACT)");

		cell1 = row.createCell((short) 21);
		cell1.setCellStyle(style);
		cell1.setCellValue("GO TCP");

		cell1 = row.createCell((short) 22);
		cell1.setCellStyle(style);
		cell1.setCellValue("NW/NE/SW");

		cell1 = row.createCell((short) 23);
		cell1.setCellStyle(style);
		cell1.setCellValue("Sea");

		cell1 = row.createCell((short) 24);
		cell1.setCellStyle(style);
		cell1.setCellValue("REEFERS A");

		cell1 = row.createCell((short) 25);
		cell1.setCellStyle(style);
		cell1.setCellValue("REEFERS D");

		cell1 = row.createCell((short) 26);
		cell1.setCellStyle(style);
		cell1.setCellValue("REEFERS L");

		cell1 = row.createCell((short) 27);
		cell1.setCellStyle(style);
		cell1.setCellValue("REEFERS T");

		cell1 = row.createCell((short) 28);
		cell1.setCellStyle(style);
		cell1.setCellValue("Cargo A");

		cell1 = row.createCell((short) 29);
		cell1.setCellStyle(style);
		cell1.setCellValue("Cargo D");

		cell1 = row.createCell((short) 30);
		cell1.setCellStyle(style);
		cell1.setCellValue("Cargo L");

		cell1 = row.createCell((short) 31);
		cell1.setCellStyle(style);
		cell1.setCellValue("Cargo T");

		cell1 = row.createCell((short) 32);
		cell1.setCellStyle(style);
		cell1.setCellValue("Undeclared");

		 
		
		if (spcaReportData.size() > 0) {

			int record = 1;
			try {

				for (SpcaReportBeanDtl objspcaReportData : spcaReportData) {
					Row r1 = sheet.createRow((short) record);
					r1.setHeight((short) 350);
					
					 cell1  = r1.createCell((short) 0);
					cell1.setCellValue(objspcaReportData.getReportType());

					cell1 = r1.createCell((short) 1);
					cell1.setCellValue(objspcaReportData.getEospDeptDatetime());

					cell1 = r1.createCell((short) 2);
					cell1.setCellValue(objspcaReportData.getGmt());

					cell1 = r1.createCell((short) 3);
					cell1.setCellValue(objspcaReportData.getAdDraft());

					cell1 = r1.createCell((short) 4);
					cell1.setCellValue(objspcaReportData.getArrivalPort());

					cell1 = r1.createCell((short) 5);
					cell1.setCellValue(objspcaReportData.getCountry());

					cell1 = r1.createCell((short) 6);
					cell1.setCellValue(objspcaReportData.getDistanceCover());
					
					cell1 = r1.createCell((short) 7);
					cell1.setCellValue(objspcaReportData.getSpeed());

					cell1 = r1.createCell((short) 8);
					cell1.setCellValue(objspcaReportData.getTcpSpeed());

					cell1 = r1.createCell((short) 9);
					cell1.setCellValue(objspcaReportData.getPerDayFO());

					cell1 = r1.createCell((short) 10);
					cell1.setCellValue(objspcaReportData.getAct());

					cell1 = r1.createCell((short) 11);
					cell1.setCellValue(objspcaReportData.getTcp());

					cell1 = r1.createCell((short) 12);
					cell1.setCellValue(objspcaReportData.getTimeACTDays());

					cell1 = r1.createCell((short) 13);
					cell1.setCellValue(objspcaReportData.getTimeACTHrs());

					cell1 = r1.createCell((short) 14);
					cell1.setCellValue(objspcaReportData.getBunkerFO());

					cell1 = r1.createCell((short) 15);
					cell1.setCellValue(objspcaReportData.getEospFoDeptRob());

					cell1 = r1.createCell((short) 16);
					cell1.setCellValue(objspcaReportData.getFuelOilACT());

					cell1 = r1.createCell((short) 17);
					cell1.setCellValue(objspcaReportData.getFuelOilTCP());

					cell1 = r1.createCell((short) 18);
					cell1.setCellValue(objspcaReportData.getBunkerGO());

					cell1 = r1.createCell((short) 19);
					cell1.setCellValue(objspcaReportData.getEospGoDeptRob());

					cell1 = r1.createCell((short) 20);
					cell1.setCellValue(objspcaReportData.getGasOilACT());

					cell1 = r1.createCell((short) 21);
					cell1.setCellValue(objspcaReportData.getGasOilTCP());

					cell1 = r1.createCell((short) 22);
					cell1.setCellValue(objspcaReportData.getWindForce());

					cell1 = r1.createCell((short) 23);
					cell1.setCellValue(objspcaReportData.getSeaCondition());

					cell1 = r1.createCell((short) 24);
					cell1.setCellValue(objspcaReportData.getReeferA());

					cell1 = r1.createCell((short) 25);
					cell1.setCellValue(objspcaReportData.getReeferD());

					cell1 = r1.createCell((short) 26);
					cell1.setCellValue(objspcaReportData.getReeferL());

					cell1 = r1.createCell((short) 27);
					cell1.setCellValue(objspcaReportData.getReeferT());

					cell1 = r1.createCell((short) 28);
					cell1.setCellValue(objspcaReportData.getCargoWeightA());

					cell1 = r1.createCell((short) 29);
					cell1.setCellValue(objspcaReportData.getCargoWeightL());

					cell1 = r1.createCell((short) 30);
					cell1.setCellValue(objspcaReportData.getCargoWeightD());

					cell1 = r1.createCell((short) 31);
					cell1.setCellValue(objspcaReportData.getCargoWeightT());

					cell1 = r1.createCell((short) 32);
					cell1.setCellValue(objspcaReportData.getUndescCargo());

					++record;
				}
			}catch (Exception e) {
					e.printStackTrace();
				} 
		
		}else {
			Row r1 = sheet.createRow((short) 2);
			r1.setHeight((short) 350);

			Cell cell = r1.createCell((short) 0);
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 14));
			cell.setCellValue("NO RECORDS FOUND");
		}
		
	}
	private static void writeExcelSPCA (XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath;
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
	

	@RequestMapping("/search")
	public @ResponseBody SpcaReportResultBean doSearch(@RequestBody String voyage) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {
			List<SpcaReportBeanDtl> spcaReportData = spcaReportService.doSearch(voyage);
			bSpcaReportResultBean.setlSpcaReportBeanDtl(spcaReportData);
			bSpcaReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String code) throws CustomException {
		boolean delete = false;
		try {
			spcaReportService.delete(code);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}
	
	@RequestMapping("/editDetails")
	public @ResponseBody SpcaReportResultBean editDetails(@RequestBody String id) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {
			List<SpcaReportBeanDtl> spcaReportData = spcaReportService.editDetails(id);
			bSpcaReportResultBean.setlSpcaReportBeanDtl(spcaReportData);
			bSpcaReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	
	@RequestMapping("/update")
	public @ResponseBody SpcaReportResultBean update(@RequestBody SpcaReportBeanDtl bean) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {

			bSpcaReportResultBean.setSuccess(spcaReportService.update(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	

	@RequestMapping("/saveDept")
	public @ResponseBody SpcaReportResultBean saveDept(@RequestBody SpcaReportBeanDtl bean) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {

			bSpcaReportResultBean.setSuccess(spcaReportService.saveDept(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	
	
	@RequestMapping("/saveArr")
	public @ResponseBody SpcaReportResultBean saveArr(@RequestBody SpcaReportBeanDtl bean) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {

			bSpcaReportResultBean.setSuccess(spcaReportService.saveArr(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	
	@RequestMapping("/editArrOrDep")
	public @ResponseBody SpcaReportBeanDtl editArrOrDep(@RequestParam("Id") Integer id, @RequestParam("type") String type) throws CustomException {
		SpcaReportBeanDtl SpcaReportBeanDtl = new SpcaReportBeanDtl();
		try {

			SpcaReportBeanDtl = spcaReportService.editArrOrDep(id,type);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return SpcaReportBeanDtl;
	}
	
	@RequestMapping("/updateArr")
	public @ResponseBody SpcaReportResultBean updateArr(@RequestBody SpcaReportBeanDtl bean) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {

			bSpcaReportResultBean.setSuccess(spcaReportService.updateArr(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	
	@RequestMapping("/updateDept")
	public @ResponseBody SpcaReportResultBean updateDept(@RequestBody SpcaReportBeanDtl bean) throws CustomException {
		SpcaReportResultBean bSpcaReportResultBean = new SpcaReportResultBean();
		try {

			bSpcaReportResultBean.setSuccess(spcaReportService.updateDept(bean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bSpcaReportResultBean;
	}
	
	@RequestMapping("/searchForError")
	public @ResponseBody SpcaReportResultBean searchForError(@RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage
			 ) throws CustomException
	 {
		SpcaReportResultBean spcaReportResultBean = new SpcaReportResultBean();
		try {
			List<SpcaReportBeanDtl> spcaErrorReportData = spcaReportService.searchForError(vessel, voyage);
			spcaReportResultBean.setlSpcaReportBeanDtl(spcaErrorReportData);
			spcaReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return spcaReportResultBean;
	}
	
	@RequestMapping("/editArrOrDepForInvalid")
	public @ResponseBody SpcaReportBeanDtl editArrOrDepForInvalid(@RequestParam("Id") Integer id, @RequestParam("type") String type) throws CustomException {
		SpcaReportBeanDtl SpcaReportBeanDtl = new SpcaReportBeanDtl();
		try {

			SpcaReportBeanDtl = spcaReportService.editArrOrDepForInvalid(id,type);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return SpcaReportBeanDtl;
	}
	
}
