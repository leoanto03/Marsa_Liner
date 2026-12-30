package com.feedertech.operations.report.portCosting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "portCosting")
public class PortCostingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PortCostingController.class);

	@Autowired
	private portCostingService portCostingService;

	@RequestMapping("/vessel")
	public @ResponseBody PortCostingResultBean getVessel(@RequestBody String formCode) throws CustomException {
		PortCostingResultBean objBean = new PortCostingResultBean();

		try {
			objBean = portCostingService.getvessel(formCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody PortCostingResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		PortCostingResultBean objBean = new PortCostingResultBean();

		try {
			objBean = portCostingService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody PortCostingResultBean exportExcel(@RequestParam("voyage") String voyage, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		PortCostingResultBean objPortCostingResultBean = new PortCostingResultBean();
		try {
			List<PortCosting> ob = new ArrayList<>();
			ob = portCostingService.excelExport(voyage);
			excelExport(ob, ConfigurationProps.exportFilesPath, voyage);
			objPortCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPortCostingResultBean;
	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	public void excelExport(List<PortCosting> ob, String filePath, String voyage) {
		FileInputStream fileInputStream = null;

		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("PortCosting - " + voyage);
			sheet.setZoom(4, 5);
			PrintSetup ps = sheet.getPrintSetup();

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");

			Font font = workbook.createFont();
			XSSFCellStyle style = workbook.createCellStyle();
			font.setFontHeight((short) 200);
			font.setFontName("Arial Black");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setUnderline(XSSFFont.U_SINGLE);
			((XSSFFont) font).setColor(color_red);
			style.setWrapText(true);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style1 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setUnderline(XSSFFont.U_SINGLE);
			((XSSFFont) font1).setColor(color_blue);
			style1.setWrapText(true);
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style2 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setColor(IndexedColors.BLACK.getIndex());
			style2.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
			style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style2.setWrapText(true);
			style2.setFont(font2);

			Row header = sheet.createRow((short) 0);
			Cell cell = header.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("Marsa Liner Shipping LLC");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 14));

			Row row = sheet.createRow((short) 1);
			Cell cel = row.createCell((short) 0);
			cel.setCellStyle(style1);
			cel.setCellValue("Port Costing - " + voyage);
			sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) 14));

			Row row1 = sheet.createRow((short) 2);
			// set header
			setExcelHeader(sheet, style2, row1);

			// set Data
			setExcelRows(sheet, ob, row1);

			writeExcel(workbook, filePath, voyage);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelHeader(XSSFSheet Sheet, XSSFCellStyle style2, Row row1) {
		try {

			// Row row1 = Sheet.createRow((short) 2);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style2);
			cell1.setCellValue("VESSEL");

			Row row2 = Sheet.createRow((short) 3);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellStyle(style2);
			cell2.setCellValue("PORT");

			cell2 = row2.createCell((short) 1);
			cell2.setCellStyle(style2);
			cell2.setCellValue("VESSEL_ARRIVED_HARBOUR");

			cell2 = row2.createCell((short) 2);
			cell2.setCellStyle(style2);
			cell2.setCellValue("BERTHED");

			cell2 = row2.createCell((short) 3);
			cell2.setCellStyle(style2);
			cell2.setCellValue("DEPARTURE_DT");

			cell2 = row2.createCell((short) 4);
			cell2.setCellStyle(style2);
			cell2.setCellValue("HATCH_COVER_MOVES");

			cell2 = row2.createCell((short) 5);
			cell2.setCellStyle(style2);
			cell2.setCellValue("GEAR_BOX");

			cell2 = row2.createCell((short) 6);
			cell2.setCellStyle(style2);
			cell2.setCellValue("NO_OF_TUGS");

			cell2 = row2.createCell((short) 7);
			cell2.setCellStyle(style2);
			cell2.setCellValue("TUGS_FOR_SAILING");

			cell2 = row2.createCell((short) 8);
			cell2.setCellStyle(style2);
			cell2.setCellValue("LOAD_TONS");

			cell2 = row2.createCell((short) 9);
			cell2.setCellStyle(style2);
			cell2.setCellValue("DISCHARGE_TONS");

			cell2 = row2.createCell((short) 10);
			cell2.setCellStyle(style2);
			cell2.setCellValue("AMT_USD");

			cell2 = row2.createCell((short) 11);
			cell2.setCellStyle(style2);
			cell2.setCellValue("EX_RATE");

			cell2 = row2.createCell((short) 12);
			cell2.setCellStyle(style2);
			cell2.setCellValue("LIGHT_DUES");

			cell2 = row2.createCell((short) 13);
			cell2.setCellStyle(style2);
			cell2.setCellValue("LIGHT_DUES_CARGO");

			cell2 = row2.createCell((short) 14);
			cell2.setCellStyle(style2);
			cell2.setCellValue("OTHER_INFO");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet sheet, List<PortCosting> objPortCosting, Row row) {
		// TODO Auto-generated method stub
		int record = 4, sno = 0;
		double total = 0.0;
		try {

			for (PortCosting portCosting : objPortCosting) {
				Row row1 = sheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell = row.createCell((short) 1);
				cell.setCellValue(portCosting.getVessel());

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(portCosting.getPort());

				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(portCosting.getVessel_arrived_harbour());

				cell1 = row1.createCell((short) 2);
				cell1.setCellValue(portCosting.getBerthed());

				cell1 = row1.createCell((short) 3);
				cell1.setCellValue(portCosting.getDEPARTURE_DT());

				cell1 = row1.createCell((short) 4);
				cell1.setCellValue(portCosting.getHatch_cover_moves());

				cell1 = row1.createCell((short) 5);
				cell1.setCellValue(portCosting.getGEAR_BOX());

				cell1 = row1.createCell((short) 6);
				cell1.setCellValue(portCosting.getNo_of_tugs());

				cell1 = row1.createCell((short) 7);
				cell1.setCellValue(portCosting.getTugs_For_Sailing());

				cell1 = row1.createCell((short) 8);
				cell1.setCellValue(portCosting.getLOAD_TONS());

				cell1 = row1.createCell((short) 9);
				cell1.setCellValue(portCosting.getDISCHARGE_TONS());

				cell1 = row1.createCell((short) 10);
				cell1.setCellValue(portCosting.getAMT_USD());

				cell1 = row1.createCell((short) 11);
				cell1.setCellValue(portCosting.getEXG_RATE());

				cell1 = row1.createCell((short) 12);
				cell1.setCellValue(portCosting.getLIGHT_DUES());

				cell1 = row1.createCell((short) 13);
				cell1.setCellValue(portCosting.getLIGHT_DUES_CARGO());

				cell1 = row1.createCell((short) 14);
				cell1.setCellValue(portCosting.getOHTER_INFO());

				total = +portCosting.getAMT_USD();

			}

			int rowno = record;

			Row row2 = sheet.createRow((short) rowno);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellValue("TOTAL");

			cell2 = row2.createCell((short) 10);
			cell2.setCellValue(total);

			rowno = ++record;

			Row remarksrow = sheet.createRow((short) rowno);
			Cell remarkscell = remarksrow.createCell((short) 1);
			remarkscell.setCellValue("REMARKS");

			for (PortCosting portCostingRemarks : objPortCosting) {
				Row remarksvalrow = sheet.createRow((short) rowno++);
				remarksvalrow.setHeight((short) 350);

				Cell remarksvalcell = remarksvalrow.createCell((short) 1);
				remarksvalcell.setCellValue(portCostingRemarks.getPort());

				remarksvalcell = remarksvalrow.createCell((short) 2);
				remarksvalcell.setCellValue(portCostingRemarks.getREMARKS());

			}

			sheet.setDefaultColumnWidth(25);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String voyage) {
		String l_str_file_out = filePath + "/PortCosting.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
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

}
