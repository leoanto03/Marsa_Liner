package com.feedertech.salesmktg.transhipmentsummary;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.salesmktg.bksummary.BookingSummary;

@Service
public class TranshipmentSummaryServiceImpl implements TranshipmentSummaryService {

	@Autowired
	TranshipmentSummaryDAO transhipmentSummaryDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<TranshipmentSummary> getTranshipmentSummaryReport(TranshipmentSummary transhipmentSummary) throws Exception {
		return transhipmentSummaryDAO.getTranshipmentSummaryReport(transhipmentSummary);
	}

	@Override
	public List<TranshipmentSummary> getTranshipmentCycleSummaryReport(TranshipmentSummary transhipmentSummary) throws Exception {
		return transhipmentSummaryDAO.getTranshipmentCycleSummaryReport(transhipmentSummary);
	}
	
	@Override
	public TranshipmentSummaryResultBean getvessel(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getvessel(formCode, userDetails.getUserId());
	}

	@Override
	public TranshipmentSummaryResultBean getslot() {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getslot();
	}

	@Override
	public TranshipmentSummaryResultBean getPot() {
		return transhipmentSummaryDAO.getPot();
	}

	@Override
	public TranshipmentSummaryResultBean getvoyage(String vesselId) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getvoyage(vesselId);
	}

	@Override
	public TranshipmentSummaryResultBean getport(String voyageNo) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getport(voyageNo);
	}

	@Override
	public List getservice(String voyageNo) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getservice(voyageNo);
	}

	@Override
	public TranshipmentSummaryResultBean grandReportList(TranshipmentSummary transhipmentSummary) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.grandReportList(transhipmentSummary);
	}
	
	@Override
	public TranshipmentSummaryResultBean grandCycleReportList(TranshipmentSummary transhipmentSummary) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.grandCycleReportList(transhipmentSummary);
	}

	@Override
	public void excellexport(TranshipmentSummaryResultBean objWholeData, String filepath) {
		
		
		String Formcode = "F0185";
		String Exporttype=".xlsx";
		String ExportName="TranshipmentSummary";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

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
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("TranshipmentSummary");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setLabelDetails(excelsheet, workbook, subHeaderStyle, objWholeData);
			setExcelSubHeader(excelsheet, subHeaderStyle, objWholeData);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);

			String fileName = "TranshipmentSummary";
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setLabelDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, TranshipmentSummaryResultBean objWholeData) {
		TranshipmentSummary objHeader = objWholeData.getHeaderDetails();
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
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
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		int rowCount = 2;

		Row row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Name");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(objHeader.getVesselName());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Voyage");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(objHeader.getVoyageNo());

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(" Transhipment Booking Summary Report");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, TranshipmentSummaryResultBean objWholeData) {
		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
			List<ReportHeaderBean> header = objWholeData.getPolPodSummaryHeaderList();
			for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(header.get(i).getTitle());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TranshipmentSummaryResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<TranshipmentSummary> lTranshipmentSummary = objWholeData.getlTranshipmentSummary();
		ArrayList<String> slotSet = objWholeData.getSlotSet();
		List<Map<String, Object>> resultlist = objWholeData.getResultList();
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI = 0, tFLEXI = 0, stoogslotLoss = 0, toogslotLoss = 0;
			double stweight = 0.0, tWeight = 0.0;
			int sim5120 = 0, sim5140 = 0, sflexi20 = 0, sflexi40 = 0, swo = 0, stotalempty = 0, stotalrefere = 0, soogslot = 0, semptymoves = 0, stotalladen = 0, stotalmoves = 0;
			int tim5120 = 0, tim5140 = 0, tflexi20 = 0, tflexi40 = 0, two = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot = 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
			int globalGrandTotal = 0;
			for (int i = 0; i < lTranshipmentSummary.size(); i++) {
				List<ReportHeaderBean> header = objWholeData.getPolPodSummaryHeaderList();

				if (i == 0) {
					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(0);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPol());
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot1());
					cell = row.createCell(2);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot2());
					cell = row.createCell(3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot3());

					cell = row.createCell(4);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot4());
					cell = row.createCell(5);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getFpod());

					cell = row.createCell(6);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getMloShortName());

					cell = row.createCell(7);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getSlotshortName());
					int incre = 7;
					for (int j = 0; j < header.size(); j++) {
						if (header.get(j).getId().equals("m20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getM20());
							stm20 += lTranshipmentSummary.get(i).getM20();
							tm20 += stm20;
						}
						if (header.get(j).getId().equals("m40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getM40());
							stm40 += lTranshipmentSummary.get(i).getM40();
							tm40 += lTranshipmentSummary.get(i).getM40();
						}
						if (header.get(j).getId().equals("m45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getM45());
							stm45 += lTranshipmentSummary.get(i).getM45();
							tm45 += lTranshipmentSummary.get(i).getM45();
						}
						if (header.get(j).getId().equals("d20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getD20());
							std20 += lTranshipmentSummary.get(i).getD20();
							td20 += lTranshipmentSummary.get(i).getD20();
							System.out.println("the value of d20 is+++++++++++++++++++++++++++" + td20);
						}
						if (header.get(j).getId().equals("d40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getD40());
							std40 += lTranshipmentSummary.get(i).getD40();
							td40 += lTranshipmentSummary.get(i).getD40();
							;
						}
						if (header.get(j).getId().equals("d45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getD45());
							std45 += lTranshipmentSummary.get(i).getD45();
							td45 += lTranshipmentSummary.get(i).getD45();
						}
						if (header.get(j).getId().equals("r20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getR20());
							str20 += lTranshipmentSummary.get(i).getR20();
							tr20 += lTranshipmentSummary.get(i).getR20();

						}
						if (header.get(j).getId().equals("r40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getR40());
							str40 += lTranshipmentSummary.get(i).getR40();
							tr40 += lTranshipmentSummary.get(i).getR40();
						}
						if (header.get(j).getId().equals("oog20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getOog20());
							stoog20 += lTranshipmentSummary.get(i).getOog20();
							toog20 += lTranshipmentSummary.get(i).getOog20();
						}
						if (header.get(j).getId().equals("oog40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getOog40());
							stoog40 += lTranshipmentSummary.get(i).getOog40();
							toog40 += lTranshipmentSummary.get(i).getOog40();
						}
						if (header.get(j).getId().equals("ri20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getRi20());
							stri20 += lTranshipmentSummary.get(i).getRi20();
							tri20 += lTranshipmentSummary.get(i).getRi20();
						}
						if (header.get(j).getId().equals("ri40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getRi40());

							stri40 += lTranshipmentSummary.get(i).getRi40();
							tri40 += stri40;
						}
						if (header.get(j).getId().equals("total20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotal20());

							stTotal20 += lTranshipmentSummary.get(i).getTotal20();
							tTotal20 += lTranshipmentSummary.get(i).getTotal20();

						}
						if (header.get(j).getId().equals("total40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotal40());

							sTotal40 += lTranshipmentSummary.get(i).getTotal40();
							tTotal40 += lTranshipmentSummary.get(i).getTotal40();

						}
						if (header.get(j).getId().equals("total_tues")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotal_tues());

							stTotal += lTranshipmentSummary.get(i).getTotal_tues();
							tTotal += lTranshipmentSummary.get(i).getTotal_tues();
						}
						if (header.get(j).getId().equals("weight")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getWeight());
							stweight += lTranshipmentSummary.get(i).getWeight();
							tWeight += lTranshipmentSummary.get(i).getWeight();
						}
						if (header.get(j).getId().equals("mh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getMh40());
							stMH40 += lTranshipmentSummary.get(i).getMh40();
							tMH40 += lTranshipmentSummary.get(i).getMh40();
						}
						if (header.get(j).getId().equals("dh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getDh40());
							stDH40 += lTranshipmentSummary.get(i).getDh40();
							tDH40 += lTranshipmentSummary.get(i).getDh40();
						}
						if (header.get(j).getId().equals("rh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getRh40());
							stRH40 += lTranshipmentSummary.get(i).getRh40();
							tRH40 += lTranshipmentSummary.get(i).getRh40();
						}
						if (header.get(j).getId().equals("di20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getDi20());
							stDI20 += lTranshipmentSummary.get(i).getDi40();
							tDI20 += lTranshipmentSummary.get(i).getDi40();
						}
						if (header.get(j).getId().equals("di40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getDi40());
							stDI40 += lTranshipmentSummary.get(i).getDi40();
							tDI40 += lTranshipmentSummary.get(i).getDi40();
						}
						if (header.get(j).getId().equals("mi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getMi20());
							stMI20 += lTranshipmentSummary.get(i).getMi20();
							tMI20 += lTranshipmentSummary.get(i).getMi20();
						}
						if (header.get(j).getId().equals("mi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getMi40());
							stMI40 += lTranshipmentSummary.get(i).getMi40();
							tMI40 += lTranshipmentSummary.get(i).getMi40();
						}
						if (header.get(j).getId().equals("flexi")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getFlexi());
							stFLEXI += lTranshipmentSummary.get(i).getFlexi();
							tFLEXI += lTranshipmentSummary.get(i).getFlexi();
						}
						if (header.get(j).getId().equals("oogsl")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getOogsl());
							stoogslotLoss += lTranshipmentSummary.get(i).getOogsl();
							toogslotLoss += lTranshipmentSummary.get(i).getOogsl();
						}
						if (header.get(j).getId().equals("remarks")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getRemarks());
						}
						if (header.get(j).getId().equals("wo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getWo());
							swo += lTranshipmentSummary.get(i).getWo();
							two += lTranshipmentSummary.get(i).getWo();
						}
						if (header.get(j).getId().equals("flexi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);
							sflexi20 += lTranshipmentSummary.get(i).getFlexi20();
							tflexi20 += lTranshipmentSummary.get(i).getFlexi20();

						}
						if (header.get(j).getId().equals("flexi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);
							sflexi40 += lTranshipmentSummary.get(i).getFlexi40();
							tflexi40 += lTranshipmentSummary.get(i).getFlexi40();

						}
						if (header.get(j).getId().equals("im5120")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);
							sim5120 += lTranshipmentSummary.get(i).getIm5120();
							tim5120 += lTranshipmentSummary.get(i).getIm5120();

						}
						if (header.get(j).getId().equals("im5140")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);
							sim5140 += lTranshipmentSummary.get(i).getIm5140();
							tim5140 += lTranshipmentSummary.get(i).getIm5140();

						}
						if (header.get(j).getId().equals("stack")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getStack());
						}
						if (header.get(j).getId().equals("imCharge")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getImCharge());
						}
						if (header.get(j).getId().equals("invoiceTo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getInvoiceTo());
						}
						if (header.get(j).getId().equals("shipment")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getShipment());
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */
						if (header.get(j).getId().equals("totalEmpty")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalEmpty());
							stotalempty += lTranshipmentSummary.get(i).getTotalEmpty();
							SEmptymoves += lTranshipmentSummary.get(i).getTotalEmpty();
						}
						if (header.get(j).getId().equals("totalRefer")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalRefer());
							stotalrefere += lTranshipmentSummary.get(i).getTotalRefer();
							Stotalrefere += lTranshipmentSummary.get(i).getTotalRefer();
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotaloogSlot());
							soogslot += lTranshipmentSummary.get(i).getTotaloogSlot();
							sToogslot += lTranshipmentSummary.get(i).getTotaloogSlot();
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalEmptyMoves());
							semptymoves += lTranshipmentSummary.get(i).getTotalEmptyMoves();
							tTotalempty += lTranshipmentSummary.get(i).getTotalEmptyMoves();
						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalLatentMoves());
							stotalladen += lTranshipmentSummary.get(i).getTotalLatentMoves();
							sTotalladen += lTranshipmentSummary.get(i).getTotalLatentMoves();
						}
						if (header.get(j).getId().equals("totalMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalMoves());
							stotalmoves += lTranshipmentSummary.get(i).getTotalMoves();
							Stotalmoves += lTranshipmentSummary.get(i).getTotalMoves();
						}
					}

					rCount = rCount + 1;
				} else {

					if (lTranshipmentSummary.get(i).getFpod().equals(lTranshipmentSummary.get(i - 1).getFpod())) {

						Row row1 = excelsheet.createRow((short) rCount);
						Cell cell1 = row1.createCell(0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getPol());
						cell1 = row1.createCell(1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getPot1());
						cell1 = row1.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getPot2());
						cell1 = row1.createCell(3);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getPot3());

						cell1 = row1.createCell(4);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getPot4());
						cell1 = row1.createCell(5);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getFpod());

						cell1 = row1.createCell(6);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getMloShortName());

						cell1 = row1.createCell(7);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lTranshipmentSummary.get(i).getSlotshortName());

						int incre = 8;
						for (int j = 0; j < header.size(); j++) {
							if (header.get(j).getId().equals("m20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getM20());
								stm20 += lTranshipmentSummary.get(i).getM20();
								tm20 += lTranshipmentSummary.get(i).getM20();
							}
							if (header.get(j).getId().equals("m40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getM40());
								stm40 += lTranshipmentSummary.get(i).getM40();
								tm40 += lTranshipmentSummary.get(i).getM40();
							}
							if (header.get(j).getId().equals("m45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getM45());
								stm45 += lTranshipmentSummary.get(i).getM45();
								tm45 += lTranshipmentSummary.get(i).getM45();
							}
							if (header.get(j).getId().equals("d20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getD20());
								std20 += lTranshipmentSummary.get(i).getD20();
								td20 += lTranshipmentSummary.get(i).getD20();

							}
							if (header.get(j).getId().equals("d40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getD40());
								std40 += lTranshipmentSummary.get(i).getD40();
								td40 += lTranshipmentSummary.get(i).getD40();
							}
							if (header.get(j).getId().equals("d45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getD45());
								std45 += lTranshipmentSummary.get(i).getD45();
								td45 += lTranshipmentSummary.get(i).getD45();
							}
							if (header.get(j).getId().equals("r20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getR20());
								str20 += lTranshipmentSummary.get(i).getR20();
								tr20 += lTranshipmentSummary.get(i).getR20();
							}
							if (header.get(j).getId().equals("r40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getR40());
								str40 += lTranshipmentSummary.get(i).getR40();
								tr40 += lTranshipmentSummary.get(i).getR40();
							}
							if (header.get(j).getId().equals("oog20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getOog20());
								stoog20 += lTranshipmentSummary.get(i).getOog20();
								toog20 += lTranshipmentSummary.get(i).getOog20();
							}
							if (header.get(j).getId().equals("oog40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getOog40());
								stoog40 += lTranshipmentSummary.get(i).getOog40();
								toog40 += lTranshipmentSummary.get(i).getOog40();
							}
							if (header.get(j).getId().equals("ri20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getRi20());

								stri20 += lTranshipmentSummary.get(i).getRi20();
								tri20 += lTranshipmentSummary.get(i).getRi20();
							}
							if (header.get(j).getId().equals("ri40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getRi40());

								stri40 += lTranshipmentSummary.get(i).getRi40();
								tri40 += lTranshipmentSummary.get(i).getRi40();
							}
							if (header.get(j).getId().equals("total20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotal20());
								stTotal20 += lTranshipmentSummary.get(i).getTotal20();
								tTotal20 += lTranshipmentSummary.get(i).getTotal20();

							}
							if (header.get(j).getId().equals("total40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotal40());
								sTotal40 += lTranshipmentSummary.get(i).getTotal40();
								tTotal40 += lTranshipmentSummary.get(i).getTotal40();

							}
							if (header.get(j).getId().equals("total_tues")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotal_tues());
								stTotal += lTranshipmentSummary.get(i).getTotal_tues();
								tTotal += lTranshipmentSummary.get(i).getTotal_tues();
							}

							if (header.get(j).getId().equals("mh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getMh40());
								stMH40 += lTranshipmentSummary.get(i).getMh40();
								tMH40 += lTranshipmentSummary.get(i).getMh40();
							}
							if (header.get(j).getId().equals("dh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getDh40());
								stDH40 += lTranshipmentSummary.get(i).getDh40();
								tDH40 += lTranshipmentSummary.get(i).getDh40();
							}
							if (header.get(j).getId().equals("rh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getRh40());
								stRH40 += lTranshipmentSummary.get(i).getRh40();
								tRH40 += lTranshipmentSummary.get(i).getRh40();
							}
							if (header.get(j).getId().equals("di20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getDi20());
								stDI20 += lTranshipmentSummary.get(i).getDi40();
								tDI20 += lTranshipmentSummary.get(i).getDi40();
							}
							if (header.get(j).getId().equals("di40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getDi40());
								stDI40 += lTranshipmentSummary.get(i).getDi40();
								tDI40 += lTranshipmentSummary.get(i).getDi40();
							}
							if (header.get(j).getId().equals("mi20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getMi20());
								stMI20 += lTranshipmentSummary.get(i).getMi20();
								tMI20 += lTranshipmentSummary.get(i).getMi20();
							}
							if (header.get(j).getId().equals("mi40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getMi40());
								stMI40 += lTranshipmentSummary.get(i).getMi40();
								tMI40 += lTranshipmentSummary.get(i).getMi40();
							}
							if (header.get(j).getId().equals("flexi")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getFlexi());
								stFLEXI += lTranshipmentSummary.get(i).getFlexi();
								tFLEXI += lTranshipmentSummary.get(i).getFlexi();
								;
							}

							if (header.get(j).getId().equals("weight")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getWeight());
								stweight += lTranshipmentSummary.get(i).getWeight();
								tWeight += lTranshipmentSummary.get(i).getWeight();
							}
							if (header.get(j).getId().equals("oogsl")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getOogsl());
								stoogslotLoss += lTranshipmentSummary.get(i).getOogsl();
								toogslotLoss += lTranshipmentSummary.get(i).getOogsl();
							}
							if (header.get(j).getId().equals("remarks")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getRemarks());
							}
							if (header.get(j).getId().equals("wo")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getWo());
								swo += lTranshipmentSummary.get(i).getWo();
								two += lTranshipmentSummary.get(i).getWo();

							}

							if (header.get(j).getId().equals("flexi20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(5);
								sflexi20 += lTranshipmentSummary.get(i).getFlexi20();
								tflexi20 += lTranshipmentSummary.get(i).getFlexi20();

							}
							if (header.get(j).getId().equals("flexi40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(5);
								sflexi40 += lTranshipmentSummary.get(i).getFlexi40();
								tflexi40 += lTranshipmentSummary.get(i).getFlexi40();

							}

							if (header.get(j).getId().equals("im5120")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(5);
								sim5120 += lTranshipmentSummary.get(i).getIm5120();
								tim5120 += lTranshipmentSummary.get(i).getIm5120();

							}
							if (header.get(j).getId().equals("im5140")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(5);
								sim5140 += lTranshipmentSummary.get(i).getIm5140();
								tim5140 += lTranshipmentSummary.get(i).getIm5140();

							}
							if (header.get(j).getId().equals("stack")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getStack());
							}
							if (header.get(j).getId().equals("imCharge")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getImCharge());
							}
							if (header.get(j).getId().equals("invoiceTo")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getInvoiceTo());
							}
							if (header.get(j).getId().equals("shipment")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getShipment());
							}

							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotalEmpty());
								stotalempty += lTranshipmentSummary.get(i).getTotalEmpty();
								SEmptymoves += lTranshipmentSummary.get(i).getTotalEmpty();
							}
							if (header.get(j).getId().equals("totalRefer")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotalRefer());
								stotalrefere += lTranshipmentSummary.get(i).getTotalRefer();
								Stotalrefere += lTranshipmentSummary.get(i).getTotalRefer();
							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotaloogSlot());
								soogslot += lTranshipmentSummary.get(i).getTotaloogSlot();
								sToogslot += lTranshipmentSummary.get(i).getTotaloogSlot();
							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotalEmptyMoves());
								semptymoves += lTranshipmentSummary.get(i).getTotalEmptyMoves();
								tTotalempty += lTranshipmentSummary.get(i).getTotalEmptyMoves();
							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotalLatentMoves());
								stotalladen += lTranshipmentSummary.get(i).getTotalLatentMoves();
								sTotalladen += lTranshipmentSummary.get(i).getTotalLatentMoves();
							}
							if (header.get(j).getId().equals("totalMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lTranshipmentSummary.get(i).getTotalMoves());
								stotalmoves += lTranshipmentSummary.get(i).getTotalMoves();
								Stotalmoves += lTranshipmentSummary.get(i).getTotalMoves();
							}
						}
						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow((short) rCount);
						Cell cell2 = row2.createCell(0);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 3));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(" Total For " + lTranshipmentSummary.get(i - 1).getPol() + "to" + "" + "" + ""
								+ lTranshipmentSummary.get(i - 1).getFpod());

						cell2 = row2.createCell(1);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(2);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(3);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(4);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(5);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(6);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(7);
						cell2.setCellStyle(totalStyle);
						// int incre1 = 3;
						for (int j = 8; j < header.size(); j++) {

							if (header.get(j).getId().equals("m20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stm20);
								stm20 = 0;

							}
							if (header.get(j).getId().equals("m40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stm40);
								stm40 = 0;

							}
							if (header.get(j).getId().equals("m45")) {
								cell2 = row2.createCell(j);

								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellValue(stm45);
								stm45 = 0;

							}
							if (header.get(j).getId().equals("d20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std20);
								std20 = 0;
							}
							if (header.get(j).getId().equals("d40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std40);

							}
							std40 = 0;
							if (header.get(j).getId().equals("d45")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std45);
								std45 = 0;

							}
							if (header.get(j).getId().equals("r20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(str20);
								str20 = 0;

							}
							if (header.get(j).getId().equals("r40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(str40);
								str40 = 0;

							}
							if (header.get(j).getId().equals("oog20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoog20);
								stoog20 = 0;

							}
							if (header.get(j).getId().equals("oog40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoog40);
								stoog40 = 0;

							}
							if (header.get(j).getId().equals("ri20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stri20);
								stri20 = 0;

							}
							if (header.get(j).getId().equals("ri40")) {

								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stri40);
								stri40 = 0;

							}
							if (header.get(j).getId().equals("total20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stTotal20);
								System.out.println("total " + stTotal20);
								stTotal20 = 0;

							}
							if (header.get(j).getId().equals("total40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sTotal40);
								System.out.println("total " + sTotal40);
								sTotal40 = 0;

							}
							if (header.get(j).getId().equals("total_tues")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stTotal);
								System.out.println("total " + stTotal);
								stTotal = 0;

							}

							if (header.get(j).getId().equals("mh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMH40);
								stMH40 = 0;

							}
							if (header.get(j).getId().equals("dh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDH40);
								stDH40 = 0;

							}
							if (header.get(j).getId().equals("rh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stRH40);
								stRH40 = 0;

							}
							if (header.get(j).getId().equals("di20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI20);
								stDI20 = 0;

							}
							if (header.get(j).getId().equals("di40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI40);
								stDI40 = 0;

							}
							if (header.get(j).getId().equals("mi20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMI20);
								stMI20 = 0;

							}
							if (header.get(j).getId().equals("mi40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMI40);
								stMI40 = 0;
							}
							if (header.get(j).getId().equals("flexi")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stFLEXI);
								stFLEXI = 0;

							}
							if (header.get(j).getId().equals("weight")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stweight);
								stweight = 0;

							}
							if (header.get(j).getId().equals("oogsl")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoogslotLoss);
								stoogslotLoss = 0;

							}

							if (header.get(j).getId().equals("remarks")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}

							if (header.get(j).getId().equals("wo")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellValue(swo);
								swo = 0;

							}

							if (header.get(j).getId().equals("flexi20")) {

								cell2 = row2.createCell(j);
								cell2.setCellStyle(my_style3);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sflexi20);
								sflexi20 = 0;

							}
							if (header.get(j).getId().equals("flexi40")) {

								cell2 = row2.createCell(j);
								cell2.setCellStyle(my_style3);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sflexi40);
								sflexi40 = 0;

							}
							if (header.get(j).getId().equals("im5120")) {

								cell2 = row2.createCell(j);
								cell2.setCellStyle(my_style3);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sim5120);
								sim5120 = 0;

							}
							if (header.get(j).getId().equals("im5140")) {

								cell2 = row2.createCell(j);
								cell2.setCellStyle(my_style3);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sim5140);
								sim5140 = 0;
							}

							if (header.get(j).getId().equals("stack")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							if (header.get(j).getId().equals("imCharge")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							if (header.get(j).getId().equals("invoicTo")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("shipment")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalempty);
								stotalempty = 0;

							}
							if (header.get(j).getId().equals("totalRefer")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalrefere);
								stotalrefere = 0;

							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(soogslot);
								soogslot = 0;

							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(semptymoves);
								semptymoves = 0;

							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalladen);
								stotalladen = 0;

							}
							if (header.get(j).getId().equals("totalMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalmoves);
								stotalmoves = 0;

							}

						}
						rCount = rCount + 1;

						Row row3 = excelsheet.createRow((short) rCount);

						Cell cell3 = row3.createCell(0);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getPol());
						cell3 = row3.createCell(1);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getPot1());
						cell3 = row3.createCell(2);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getPot2());
						cell3 = row3.createCell(3);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getPot3());
						cell3 = row3.createCell(4);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getPot4());
						cell3 = row3.createCell(5);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getFpod());

						cell3 = row3.createCell(6);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getMloShortName());

						cell3 = row3.createCell(7);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lTranshipmentSummary.get(i).getSlotshortName());
						// int incre2 = 3;
						for (int j = 8; j < header.size(); j++) {
							if (header.get(j).getId().equals("m20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getM20());
								stm20 += lTranshipmentSummary.get(i).getM20();
								tm20 += lTranshipmentSummary.get(i).getM20();

							}
							if (header.get(j).getId().equals("m40")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getM40());
								stm40 += lTranshipmentSummary.get(i).getM40();
								tm40 += lTranshipmentSummary.get(i).getM40();
							}
							if (header.get(j).getId().equals("m45")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getM45());
								stm45 += lTranshipmentSummary.get(i).getM45();
								tm45 += lTranshipmentSummary.get(i).getM45();
							}
							if (header.get(j).getId().equals("d20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getD20());
								std20 += lTranshipmentSummary.get(i).getD20();
								td20 += lTranshipmentSummary.get(i).getD20();
							}
							if (header.get(j).getId().equals("d40")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getD40());
								std40 += lTranshipmentSummary.get(i).getD40();
								td40 += lTranshipmentSummary.get(i).getD40();
							}
							if (header.get(j).getId().equals("d45")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getD45());
								std45 += lTranshipmentSummary.get(i).getD45();
								td45 += lTranshipmentSummary.get(i).getD45();
							}
							if (header.get(j).getId().equals("r20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getR20());
								str20 += lTranshipmentSummary.get(i).getR20();
								tr20 += lTranshipmentSummary.get(i).getR20();
							}
							if (header.get(j).getId().equals("r40")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getR40());
								str40 += lTranshipmentSummary.get(i).getR40();
								tr40 += lTranshipmentSummary.get(i).getR40();
							}
							if (header.get(j).getId().equals("oog20")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getOog20());
								stoog20 += lTranshipmentSummary.get(i).getOog20();
								toog20 += lTranshipmentSummary.get(i).getOog20();
							}
							if (header.get(j).getId().equals("oog40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getOog40());
								stoog40 += lTranshipmentSummary.get(i).getOog40();
								toog40 += lTranshipmentSummary.get(i).getOog40();
							}
							if (header.get(j).getId().equals("ri20")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getRi20());
								stri20 += lTranshipmentSummary.get(i).getRi20();
								tri20 += lTranshipmentSummary.get(i).getRi20();
							}
							if (header.get(j).getId().equals("ri40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getRi40());
								stri40 += lTranshipmentSummary.get(i).getRi40();
								tri40 += lTranshipmentSummary.get(i).getRi40();
							}
							if (header.get(j).getId().equals("total20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotal20());
								stTotal20 += lTranshipmentSummary.get(i).getTotal20();
								tTotal20 += lTranshipmentSummary.get(i).getTotal20();
							}
							if (header.get(j).getId().equals("total40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotal40());
								sTotal40 += lTranshipmentSummary.get(i).getTotal40();
								tTotal40 += lTranshipmentSummary.get(i).getTotal40();
							}
							if (header.get(j).getId().equals("total_tues")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotal_tues());
								stTotal += lTranshipmentSummary.get(i).getTotal_tues();
								tTotal += lTranshipmentSummary.get(i).getTotal_tues();
							}

							if (header.get(j).getId().equals("mh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getMh40());
								stMH40 += lTranshipmentSummary.get(i).getMh40();
								tMH40 += lTranshipmentSummary.get(i).getMh40();
							}
							if (header.get(j).getId().equals("dh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getDh40());
								stDH40 += lTranshipmentSummary.get(i).getDh40();
								tDH40 += lTranshipmentSummary.get(i).getDh40();
							}
							if (header.get(j).getId().equals("rh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getRh40());
								stRH40 += lTranshipmentSummary.get(i).getRh40();
								tRH40 += lTranshipmentSummary.get(i).getRh40();
							}
							if (header.get(j).getId().equals("di20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getDi20());
								stDI20 += lTranshipmentSummary.get(i).getDi20();
								tDI20 += lTranshipmentSummary.get(i).getDi20();
							}
							if (header.get(j).getId().equals("di40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getDi40());
								stDI40 += lTranshipmentSummary.get(i).getDi40();
								tDI40 += lTranshipmentSummary.get(i).getDi40();
							}
							if (header.get(j).getId().equals("mi20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getMi20());
								stMI20 += lTranshipmentSummary.get(i).getMi20();
								tMI20 += lTranshipmentSummary.get(i).getMi20();
							}
							if (header.get(j).getId().equals("mi40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getMi40());
								stMI40 += lTranshipmentSummary.get(i).getMi40();
								tMI40 += lTranshipmentSummary.get(i).getMi40();
							}

							if (header.get(j).getId().equals("weight")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getWeight());
								stweight += lTranshipmentSummary.get(i).getWeight();
								tWeight += lTranshipmentSummary.get(i).getWeight();
							}
							if (header.get(j).getId().equals("oogsl")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getOogsl());
								stoogslotLoss += lTranshipmentSummary.get(i).getOogsl();
								toogslotLoss += lTranshipmentSummary.get(i).getOogsl();
							}
							if (header.get(j).getId().equals("remarks")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getRemarks());
							}
							if (header.get(j).getId().equals("wo")) {
								cell3 = row3.createCell(j);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getWo());
								swo += lTranshipmentSummary.get(i).getWo();
								two += lTranshipmentSummary.get(i).getWo();
							}

							if (header.get(j).getId().equals("flexi20")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(5);
								sflexi20 += lTranshipmentSummary.get(i).getFlexi20();
								tflexi20 += lTranshipmentSummary.get(i).getFlexi20();

							}
							if (header.get(j).getId().equals("flexi40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(5);
								sflexi40 += lTranshipmentSummary.get(i).getFlexi40();
								tflexi40 += lTranshipmentSummary.get(i).getFlexi40();

							}

							if (header.get(j).getId().equals("im5120")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(5);
								sim5120 += lTranshipmentSummary.get(i).getIm5120();
								tim5120 += lTranshipmentSummary.get(i).getIm5120();

							}
							if (header.get(j).getId().equals("im5140")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(5);
								sim5140 += lTranshipmentSummary.get(i).getIm5140();
								tim5140 += lTranshipmentSummary.get(i).getIm5140();

							}
							if (header.get(j).getId().equals("stack")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getStack());
							}
							if (header.get(j).getId().equals("imCharge")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getImCharge());
							}
							if (header.get(j).getId().equals("invoiceTo")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getInvoiceTo());
							}
							if (header.get(j).getId().equals("shipment")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getShipment());
							}

							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotalEmpty());
								stotalempty += lTranshipmentSummary.get(i).getTotalEmpty();
								SEmptymoves += lTranshipmentSummary.get(i).getTotalEmpty();
							}
							if (header.get(j).getId().equals("totalRefer")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotalRefer());
								stotalrefere += lTranshipmentSummary.get(i).getTotalRefer();
								Stotalrefere += lTranshipmentSummary.get(i).getTotalRefer();
							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotaloogSlot());
								soogslot += lTranshipmentSummary.get(i).getTotaloogSlot();
								sToogslot += lTranshipmentSummary.get(i).getTotaloogSlot();
							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotalEmptyMoves());
								semptymoves += lTranshipmentSummary.get(i).getTotalEmptyMoves();
								tTotalempty += lTranshipmentSummary.get(i).getTotalEmptyMoves();
							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotalLatentMoves());
								stotalladen += lTranshipmentSummary.get(i).getTotalLatentMoves();
								sTotalladen += lTranshipmentSummary.get(i).getTotalLatentMoves();
							}
							if (header.get(j).getId().equals("totalMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lTranshipmentSummary.get(i).getTotalMoves());
								stotalmoves += lTranshipmentSummary.get(i).getTotalMoves();
								Stotalmoves += lTranshipmentSummary.get(i).getTotalMoves();
							}

						}
						rCount = rCount + 1;
					}

				}

				if (i == lTranshipmentSummary.size() - 1) {

					Row row4 = excelsheet.createRow((short) rCount);

					Cell cell4 = row4.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 3));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(" Total For " + lTranshipmentSummary.get(i).getPol() + " " + " " + "to" + " "
							+ lTranshipmentSummary.get(i).getFpod());

					cell4 = row4.createCell(1);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(2);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(3);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(4);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(5);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(6);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(7);
					cell4.setCellStyle(totalStyle);

					for (int j = 8; j < header.size(); j++) {
						if (header.get(j).getId().equals("m20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellValue(stm20);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						if (header.get(j).getId().equals("m40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stm40);

						}
						if (header.get(j).getId().equals("m45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stm45);

						}
						if (header.get(j).getId().equals("d20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std20);

						}
						if (header.get(j).getId().equals("d40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std40);

						}
						if (header.get(j).getId().equals("d45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std45);

						}
						if (header.get(j).getId().equals("r20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(str20);

						}
						if (header.get(j).getId().equals("r40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(str40);

						}
						if (header.get(j).getId().equals("oog20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoog20);

						}
						if (header.get(j).getId().equals("oog40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoog40);
						}
						if (header.get(j).getId().equals("ri20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stri20);

						}
						if (header.get(j).getId().equals("ri40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stri40);

						}
						if (header.get(j).getId().equals("total20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stTotal20);
						}
						if (header.get(j).getId().equals("total40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sTotal40);

						}
						if (header.get(j).getId().equals("total_tues")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stTotal);

						}

						if (header.get(j).getId().equals("mh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMH40);

						}
						if (header.get(j).getId().equals("dh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDH40);

						}
						if (header.get(j).getId().equals("rh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stRH40);

						}
						if (header.get(j).getId().equals("di20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI20);

						}
						if (header.get(j).getId().equals("di40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI40);

						}
						if (header.get(j).getId().equals("mi20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMI20);

						}
						if (header.get(j).getId().equals("mi40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMI40);

						}

						if (header.get(j).getId().equals("weight")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stweight);

						}

						if (header.get(j).getId().equals("oogsl")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoogslotLoss);

						}
						if (header.get(j).getId().equals("remarks")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);

						}

						if (header.get(j).getId().equals("wo")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(swo);

						}

						if (header.get(j).getId().equals("flexi20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(my_style3);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sflexi20);

						}
						if (header.get(j).getId().equals("flexi40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(my_style3);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sflexi40);

						}
						if (header.get(j).getId().equals("im5120")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(my_style3);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sim5120);

						}
						if (header.get(j).getId().equals("im5140")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(my_style3);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sim5140);

						}

						if (header.get(j).getId().equals("stack")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

						}
						if (header.get(j).getId().equals("imCharge")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

						}
						if (header.get(j).getId().equals("invoicTo")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

						}
						if (header.get(j).getId().equals("shipment")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

						}

						if (header.get(j).getId().equals("totalEmpty")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalempty);
							stotalempty = 0;

						}
						if (header.get(j).getId().equals("totalRefer")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalrefere);
							stotalrefere = 0;

						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(soogslot);
							soogslot = 0;

						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(semptymoves);
							semptymoves = 0;

						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalladen);
							stotalladen = 0;

						}
						if (header.get(j).getId().equals("totalMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalmoves);
							stotalmoves = 0;

						}

					}
					rCount = rCount + 1;
					Row row5 = excelsheet.createRow((short) rCount);
					Cell cell5 = row5.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 3));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(1);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(2);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(3);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(4);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(5);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(6);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(7);
					cell5.setCellStyle(totalStyle);

					for (int j = 8; j < header.size(); j++) {
						if (header.get(j).getId().equals("m20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm20);
						}
						if (header.get(j).getId().equals("m40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm40);
						}
						if (header.get(j).getId().equals("m45")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm45);
						}
						if (header.get(j).getId().equals("d20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td20);
							System.out.println("the grsnd value of td20" + td20);
						}
						if (header.get(j).getId().equals("d40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td40);
						}
						if (header.get(j).getId().equals("d45")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td45);
						}
						if (header.get(j).getId().equals("r20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tr20);
						}
						if (header.get(j).getId().equals("r40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tr40);
						}
						if (header.get(j).getId().equals("oog20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toog20);
						}
						if (header.get(j).getId().equals("oog40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toog40);
						}
						if (header.get(j).getId().equals("ri20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tri20);
						}
						if (header.get(j).getId().equals("ri40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tri40);
						}
						if (header.get(j).getId().equals("total20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal20);
						}
						if (header.get(j).getId().equals("total40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal40);
						}
						if (header.get(j).getId().equals("total_tues")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal);
						}

						if (header.get(j).getId().equals("mh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMH40);
						}
						if (header.get(j).getId().equals("dh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDH40);
						}
						if (header.get(j).getId().equals("rh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tRH40);
						}
						if (header.get(j).getId().equals("di20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI20);
						}
						if (header.get(j).getId().equals("di40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI40);
						}
						if (header.get(j).getId().equals("mi20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMI20);
						}
						if (header.get(j).getId().equals("mi40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMI40);
						}

						if (header.get(j).getId().equals("weight")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tWeight);
						}

						if (header.get(j).getId().equals("oogsl")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toogslotLoss);
						}
						if (header.get(j).getId().equals("remarks")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */

						if (header.get(j).getId().equals("wo")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(two);
						}

						if (header.get(j).getId().equals("flexi20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(my_style3);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tflexi20);

						}
						if (header.get(j).getId().equals("flexi40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(my_style3);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tflexi40);

						}
						if (header.get(j).getId().equals("im5120")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(my_style3);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tim5120);

						}
						if (header.get(j).getId().equals("im5140")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(my_style3);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tim5140);

						}

						if (header.get(j).getId().equals("stack")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("imCharge")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("invoiceTo")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("shipment")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("totalEmpty")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(SEmptymoves);
						}
						if (header.get(j).getId().equals("totalRefer")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(Stotalrefere);
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(sToogslot);
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotalempty);
						}

						if (header.get(j).getId().equals("totalLatentMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(sTotalladen);
						}

						if (header.get(j).getId().equals("totalMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(Stotalmoves);
						}

					}
					globalGrandTotal = rCount + 2;
				}

			}

			slotCalculationMethod(excelsheet, workbook, globalGrandTotal, slotSet, resultlist, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void slotCalculationMethod(XSSFSheet excelsheet, XSSFWorkbook workbook, int globalGrandTotal, ArrayList<String> slotSet,
			List<Map<String, Object>> resultlist, XSSFCellStyle subHeaderStyle) {

		/**
		 * Content
		 */
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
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
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		/**
		 * Number Aligned
		 */
		XSSFCellStyle my_style3 = workbook.createCellStyle();
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);

		my_style3.setFont(font2);
		my_style3.setWrapText(true);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		/**
		 * Sub Total and Grand Total
		 */

		XSSFCellStyle totalStyle = workbook.createCellStyle();
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		XSSFCellStyle totalStyle1 = workbook.createCellStyle();
		Font font4 = workbook.createFont();
		font4.setFontHeight((short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints((short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int i = 0; i < slotSet.size(); i++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotSet.get(i));
			excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");

			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			slotPosition += 3;
		}

		cell = row.createCell(++slotPosition);

		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");

		cell1 = row1.createCell(slotPosition + 3);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");
		globalGrandTotal = globalGrandTotal + 2;

		// first iterate the slotSet to get the headers
		// get one of the item.
		// iterate the resultlist and check whether it maps the given key
		// if it matches, get the object and print.
		slotSet.add("TOTAL");
		String polComp = "";
		Integer tsum20 = 0, tsum40 = 0, tTotal, tweight = 0;
		ArrayList<Map> grandTotalList = new ArrayList<>();
		Map<String, Map<String, Integer>> map = new HashMap<>();
		Map<String, Map<String, Integer>> gtmap = new HashMap<>();
		for (Map topheader : resultlist) {
			String pol = (String) topheader.get("POL");
			String pod = (String) topheader.get("POD");

			if (!polComp.equals(pol) && !polComp.isEmpty()) {
				int temp = 2;
				Row row3 = excelsheet.createRow((short) globalGrandTotal++);
				excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, 1));
				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(totalStyle);
				cell3.setCellValue("Sub Total For " + polComp);
				grandTotalList.add(map);

				for (String header : slotSet) {

					if (map.containsKey(header))
						tsum20 = map.get(header).get("sum20");
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum20);

					tsum40 = map.get(header).get("sum40");
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum40);

					tTotal = map.get(header).get("totaltues");
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tTotal);

					tweight = map.get(header).get("totlWeight");
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tweight);

				}
			}

			map = new HashMap<>();
			polComp = pol;
			int slotTotIndex = 2;
			Row row2 = excelsheet.createRow((short) globalGrandTotal++);
			excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, 1));
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pol);
			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pod);
			// for creation of sub total
			for (String header : slotSet) {
				Map obj = (Map) topheader.get(header);
				if (obj != null) {
					Integer sum20 = (Integer) obj.get("sum20");
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sum20);

					Integer sum40 = (Integer) obj.get("sum40");
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sum40);

					Integer totaltues = (Integer) obj.get("totaltues");
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(totaltues);

					Integer totlWeight = (Integer) obj.get("totlWeight");
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(totlWeight);

					// Slot, <summ20, 100>>
					// Insert or Update the
					if (map.containsKey(header)) {
						map.get(header).put("sum20", map.get(header).get("sum20") + sum20);
						map.get(header).put("sum40", map.get(header).get("sum40") + sum40);
						map.get(header).put("totaltues", map.get(header).get("totaltues") + totaltues);
						map.get(header).put("totlWeight", map.get(header).get("totlWeight") + totlWeight);
					} else {
						map.put(header, new HashMap<String, Integer>());
						map.get(header).put("sum20", sum20);
						map.get(header).put("sum40", sum40);
						map.get(header).put("totaltues", totaltues);
						map.get(header).put("totlWeight", totlWeight);

					}
					// grand

					if (gtmap.containsKey(header)) {
						gtmap.get(header).put("sum20", gtmap.get(header).get("sum20") + sum20);
						gtmap.get(header).put("sum40", gtmap.get(header).get("sum40") + sum40);
						gtmap.get(header).put("totaltues", gtmap.get(header).get("totaltues") + totaltues);
						gtmap.get(header).put("totlWeight", gtmap.get(header).get("totlWeight") + totlWeight);
					} else {
						gtmap.put(header, new HashMap<String, Integer>());
						gtmap.get(header).put("sum20", sum20);
						gtmap.get(header).put("sum40", sum40);
						gtmap.get(header).put("totaltues", totaltues);
						gtmap.get(header).put("totlWeight", totlWeight);

					}

				}

			}

			// for printing sub total

		}
		Row row4 = excelsheet.createRow((short) globalGrandTotal++);
		Cell cell4 = row4.createCell(0);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, 1));
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Sub Total For " + polComp);
		grandTotalList.add(map);
		int temp2 = 2;
		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (map.containsKey(header))
				tsum20 = map.get(header).get("sum20");
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum20);

			tsum40 = map.get(header).get("sum40");
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum40);

			tTotal = map.get(header).get("totaltues");
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tTotal);

			tweight = map.get(header).get("totlWeight");
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tweight);
			System.out.println(temp2);

		}

		Row row5 = excelsheet.createRow((short) globalGrandTotal++);
		Cell cell5 = row5.createCell(0);
		cell5.setCellStyle(totalStyle);
		cell5.setCellValue("Grand Total");
		int temp3 = 2;

		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (gtmap.containsKey(header))
				tsum20 = gtmap.get(header).get("sum20");
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum20);

			tsum40 = gtmap.get(header).get("sum40");
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum40);

			tTotal = gtmap.get(header).get("totaltues");
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tTotal);

			tweight = map.get(header).get("totlWeight");
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tweight);

		}

	}

	/*
	 * Iterator itResult = resultlist.iterator(); while (itResult.hasNext()) {
	 * TranshipmentSummaryDto objModuleDAOBean = (TranshipmentSummaryDto)
	 * itResult.next();
	 * 
	 * }
	 * 
	 * }
	 */

	private void writeExcel(XSSFWorkbook workbook, String filePath, String fileName) {
		fileName = filePath + "/"+fileName+".xlsx";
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
	public List<BookingSummary> getBookingSummaryReport(String transDtlId, String bookDtlId) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getBookingSummaryReport(transDtlId, bookDtlId);
	}
	
	@Override
	public List<BookingSummary> getBookingSummaryCycleReport(String transDtlId, String bookDtlId) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.getBookingSummaryCycleReport(transDtlId, bookDtlId);
	}

	@Override
	public List<BookingSummary> bookingsummaryFLS(String bookDtlId) {
		// TODO Auto-generated method stub
		return transhipmentSummaryDAO.bookingsummaryFLS(bookDtlId);
	}
	
	@Override
	public void generateExcelCycle(TranshipmentSummaryResultBean objWholeData, String filepath) {
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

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
			subHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Transhipment Summary Cycle");
			setExcelMainHeaderCycle(excelsheet, mainHeaderStyle);
			setLabelDetails(excelsheet, workbook, subHeaderStyle, objWholeData);
			setExcelSubHeader(excelsheet, subHeaderStyle, objWholeData);
			setExcelRowsCycle(excelsheet, workbook, objWholeData, subHeaderStyle);

			String fileName = "TranshipmentSummaryCycle";
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelMainHeaderCycle(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 50));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(" Transhipment Booking Summary Cycle");
	}

	private void setExcelRowsCycle(XSSFSheet excelsheet, XSSFWorkbook workbook, TranshipmentSummaryResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<TranshipmentSummary> lTranshipmentSummary = objWholeData.getlTranshipmentSummary();
		ArrayList<String> slotSet = objWholeData.getSlotSet();
		List<Map<String, Object>> resultlist = objWholeData.getResultList();
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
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
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			for (int i = 0; i < lTranshipmentSummary.size(); i++) {
				List<ReportHeaderBean> header = objWholeData.getPolPodSummaryHeaderList();

					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(0);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPol());
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot1());
					cell = row.createCell(2);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot2());
					cell = row.createCell(3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot3());

					cell = row.createCell(4);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getPot4());
					cell = row.createCell(5);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getFpod());

					cell = row.createCell(6);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getMloShortName());

					cell = row.createCell(7);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lTranshipmentSummary.get(i).getSlotshortName());
					int incre = 7;
					for (int j = 0; j < header.size(); j++) {
						if (header.get(j).getId().equals("m20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getM20());
						}
						if (header.get(j).getId().equals("m40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getM40());
						}
						if (header.get(j).getId().equals("m45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getM45());
						}
						if (header.get(j).getId().equals("d20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getD20());
						}
						if (header.get(j).getId().equals("d40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getD40());
						}
						if (header.get(j).getId().equals("d45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getD45());
						}
						if (header.get(j).getId().equals("r20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getR20());

						}
						if (header.get(j).getId().equals("r40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getR40());
						}
						if (header.get(j).getId().equals("oog20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getOog20());
						}
						if (header.get(j).getId().equals("oog40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getOog40());
						}
						if (header.get(j).getId().equals("ri20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getRi20());
						}
						if (header.get(j).getId().equals("ri40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getRi40());

						}
						if (header.get(j).getId().equals("total20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotal20());

						}
						if (header.get(j).getId().equals("total40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotal40());

						}
						if (header.get(j).getId().equals("total_tues")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotal_tues());

						}
						if (header.get(j).getId().equals("weight")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getWeight());
						}
						if (header.get(j).getId().equals("mh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getMh40());
						}
						if (header.get(j).getId().equals("dh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getDh40());
						}
						if (header.get(j).getId().equals("rh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getRh40());
						}
						if (header.get(j).getId().equals("di20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getDi20());
						}
						if (header.get(j).getId().equals("di40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getDi40());
						}
						if (header.get(j).getId().equals("mi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getMi20());
						}
						if (header.get(j).getId().equals("mi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getMi40());
						}
						if (header.get(j).getId().equals("flexi")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getFlexi());
						}
						if (header.get(j).getId().equals("oogsl")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getOogsl());
						}
						if (header.get(j).getId().equals("remarks")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getRemarks());
						}
						if (header.get(j).getId().equals("wo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getWo());
						}
						if (header.get(j).getId().equals("flexi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);

						}
						if (header.get(j).getId().equals("flexi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);

						}
						if (header.get(j).getId().equals("im5120")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);

						}
						if (header.get(j).getId().equals("im5140")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(5);

						}
						if (header.get(j).getId().equals("stack")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getStack());
						}
						if (header.get(j).getId().equals("imCharge")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getImCharge());
						}
						if (header.get(j).getId().equals("invoiceTo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getInvoiceTo());
						}
						if (header.get(j).getId().equals("shipment")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getShipment());
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */
						if (header.get(j).getId().equals("totalEmpty")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalEmpty());
						}
						if (header.get(j).getId().equals("totalRefer")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalRefer());
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotaloogSlot());
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalEmptyMoves());
						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalLatentMoves());
						}
						if (header.get(j).getId().equals("totalMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lTranshipmentSummary.get(i).getTotalMoves());
						}
					}
						//subheader method
						setExcelSubHeaderCycle(excelsheet, subHeaderStyle, objWholeData,rCount+1);
						List<BookingSummary> bookSyumm = transhipmentSummaryDAO.getBookingSummaryCycleReport(lTranshipmentSummary.get(i).getTrasdtlId(),"");
						//if sub size grater than 0
						if(bookSyumm!=null && bookSyumm.size()>0){
							///sub excel rows
							rCount = setExcelRowsCycleSub(excelsheet, workbook, objWholeData, bookSyumm, subHeaderStyle,rCount+1,my_style3);							
						}
					rCount = rCount + 1;

			}
			for (int i = 0; i < 50; i++) {
				excelsheet.autoSizeColumn(i);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public int setExcelSubHeaderCycle(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, TranshipmentSummaryResultBean objWholeData,int rCount) {
		try {

			Row row = excelsheet.createRow((short) rCount);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			XSSFCellStyle subHeaderStyleTmp = subHeaderStyle;
			subHeaderStyleTmp.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
			subHeaderStyleTmp.setFillPattern(subHeaderStyleTmp.SOLID_FOREGROUND);
			List<ReportHeaderBean> header = objWholeData.getBookingSummaryHeaderList();
			for (int i = 1; i <= header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyleTmp);
				cell.setCellValue(header.get(i-1).getTitle());
			}
			for (int i = 0; i < 50; i++) {
				excelsheet.autoSizeColumn(i);
			}
			rCount=rCount+1;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}
	
	public int setExcelRowsCycleSub(XSSFSheet excelsheet, XSSFWorkbook workbook, TranshipmentSummaryResultBean objWholeData,List<BookingSummary> bookSyumm, XSSFCellStyle subHeaderStyle,int rCount,XSSFCellStyle my_style3 ) {
		try {
			/**
			 * Content
			 */
			rCount = setExcelSubHeaderCycle( excelsheet,  subHeaderStyle,  objWholeData, rCount);
			for (int i = 0; i < bookSyumm.size(); i++) {
				XSSFCellStyle my_style3Tmp = my_style3;
				if(i==0){
					my_style3Tmp.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
					my_style3Tmp.setFillPattern(my_style3Tmp.SOLID_FOREGROUND);
				}else if(i==1){
					my_style3Tmp.setFillForegroundColor(HSSFColor.TURQUOISE.index);
					my_style3Tmp.setFillPattern(my_style3Tmp.SOLID_FOREGROUND);
				}else if(i==2){
					my_style3Tmp.setFillForegroundColor(HSSFColor.SKY_BLUE .index);
					my_style3Tmp.setFillPattern(my_style3Tmp.SOLID_FOREGROUND);
				}else if(i==3){
					my_style3Tmp.setFillForegroundColor(HSSFColor.TAN.index);
					my_style3Tmp.setFillPattern(my_style3Tmp.SOLID_FOREGROUND);
				}else if(i==4){
					my_style3Tmp.setFillForegroundColor(HSSFColor.PINK.index);
					my_style3Tmp.setFillPattern(my_style3Tmp.SOLID_FOREGROUND);
				}else if(i==5){
					my_style3Tmp.setFillForegroundColor(HSSFColor.TEAL.index);
					my_style3Tmp.setFillPattern(my_style3Tmp.SOLID_FOREGROUND);
				}
					int colcount = 1;
					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getVesselName());
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getVoyageNo());
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getPol() );
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getPod());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getFpod());
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getMloShortName());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getStack());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getSlotshortName());
					
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getSubslotShortName());
					
					
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getSailingDate());
					
					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getM20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getM40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getM45());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getD20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getD40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getD45());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getR20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getR40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getOog20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getOog40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getRi20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getRi40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotal20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotal40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotal_tues());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getMh40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getDh40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getRh40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getDi20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getDi40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getMi20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getMi40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getFlexi_20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getFlexi_40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getWeight());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getOogsl());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getRemarks());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getExvoyage());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getWo());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getIm51_20());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getIm51_40());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getImCharge());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getInvoiceTo());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getShipment());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotalEmpty());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotalRefer());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotaloogSlot());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotalEmptyMoves());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotalLatentMoves());

					cell = row.createCell(colcount++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(bookSyumm.get(i).getTotalMoves());
					
					/////
					rCount = rCount + 1;

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rCount;
	}


	// Df Report
	
	@Override
	public List<TranshipmentSummary> getDFReport(TranshipmentSummary sailingsReportBean) {
		return transhipmentSummaryDAO.exportDfReport(sailingsReportBean);
	}
	
	
	@Override
	public boolean exportDfReport(String path, TranshipmentSummary objGeneralLedgerBean) {
		String Formcode = "F3661";
		String Exporttype=".xls";
		String ExportName="DFReport";

		String sFileUrl = "";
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
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
	//		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style3.setFont(font4);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);
			
			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("DF Report");

			// set main header
			setExcelMainHeader1(excelSheet, my_style);

			// set header
			setExcelHeader1(excelSheet, my_style1);

			List<TranshipmentSummary> lGeneralLedgerList = transhipmentSummaryDAO.exportDfReport(objGeneralLedgerBean);
			// set Data
			setExcelRows(excelSheet, lGeneralLedgerList , my_style2, my_style3, my_style4, my_style5,my_style6);

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			sFileUrl = writeExcel(workbook, path);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}
	
	
	public void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				28 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("DF REPORT");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BL No");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Loading Id");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Sailing Date");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Voyage No");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Customer");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("POL");
			
			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("POT1");
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("POT2");
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("POT3");

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("POT4");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("POD");

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("FPOD");

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("POL Sequence");

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Slot");

			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Subslot");
			
			Cell cell16 = row.createCell(16);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("D20");
			
			Cell cell17 = row.createCell(17);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("D40");
			
			Cell cell18 = row.createCell(18);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("DI20");

			Cell cell19 = row.createCell(19);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("DI40");

			Cell cell20 = row.createCell(20);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("R20");

			Cell cell21 = row.createCell(21);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("R40");

			Cell cell22 = row.createCell(22);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("OOG20");

			Cell cell23 = row.createCell(23);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("OOG40");

			Cell cell24 = row.createCell(24);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("M20");
			
			Cell cell25 = row.createCell(25);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("M40");
			
			Cell cell26 = row.createCell(26);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue("RI20");
			
			Cell cell27 = row.createCell(27);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("RI40");

			Cell cell28 = row.createCell(28);
			cell28.setCellStyle(my_style1);
			cell28.setCellValue("IMCO20");
			
			Cell cell29 = row.createCell(29);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("IMCO40");

			Cell cell30 = row.createCell(30);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("FLEXI20");

			Cell cell31 = row.createCell(31);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("FLEXI40");

			Cell cell32 = row.createCell(32);
			cell32.setCellStyle(my_style1);
			cell32.setCellValue("Stack Type");

			Cell cell33 = row.createCell(33);
			cell33.setCellStyle(my_style1);
			cell33.setCellValue("Flag");

			Cell cell34 = row.createCell(34);
			cell34.setCellStyle(my_style1);
			cell34.setCellValue("Location");

			Cell cell35 = row.createCell(35);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("Special");
			
			Cell cell36 = row.createCell(36);
			cell36.setCellStyle(my_style1);
			cell36.setCellValue("Shipment");
			
			Cell cell37 = row.createCell(37);
			cell37.setCellStyle(my_style1);
			cell37.setCellValue("Terms of Shipment");
			
			Cell cell38 = row.createCell(38);
			cell38.setCellStyle(my_style1);
			cell38.setCellValue("Payer");

			Cell cell39 = row.createCell(39);
			cell39.setCellStyle(my_style1);
			cell39.setCellValue("Slot Status");

			Cell cell40 = row.createCell(40);
			cell40.setCellStyle(my_style1);
			cell40.setCellValue("VD20");

			Cell cell41 = row.createCell(41);
			cell41.setCellStyle(my_style1);
			cell41.setCellValue("VD40");

			Cell cell42 = row.createCell(42);
			cell42.setCellStyle(my_style1);
			cell42.setCellValue("VDI20");

			Cell cell43 = row.createCell(43);
			cell43.setCellStyle(my_style1);
			cell43.setCellValue("VDI40");

			Cell cell44 = row.createCell(44);
			cell44.setCellStyle(my_style1);
			cell44.setCellValue("VR20");
			
			Cell cell45 = row.createCell(45);
			cell45.setCellStyle(my_style1);
			cell45.setCellValue("VR40");
			
			Cell cell46 = row.createCell(46);
			cell46.setCellStyle(my_style1);
			cell46.setCellValue("VOOG20");
			
			Cell cell47 = row.createCell(47);
			cell47.setCellStyle(my_style1);
			cell47.setCellValue("VOOG40");

			Cell cell48 = row.createCell(48);
			cell48.setCellStyle(my_style1);
			cell48.setCellValue("VM20");

			Cell cell49 = row.createCell(49);
			cell49.setCellStyle(my_style1);
			cell49.setCellValue("VM40");

			Cell cell50 = row.createCell(50);
			cell50.setCellStyle(my_style1);
			cell50.setCellValue("Twentys");

			Cell cell51 = row.createCell(51);
			cell51.setCellStyle(my_style1);
			cell51.setCellValue("Fourtys");

			Cell cell52 = row.createCell(52);
			cell52.setCellStyle(my_style1);
			cell52.setCellValue("Quotation No");

			Cell cell53 = row.createCell(53);
			cell53.setCellStyle(my_style1);
			cell53.setCellValue("Qpp Id	");
			
			Cell cell54 = row.createCell(54);
			cell54.setCellStyle(my_style1);
			cell54.setCellValue("Missing SC");
			
			Cell cell55 = row.createCell(55);
			cell55.setCellStyle(my_style1);
			cell55.setCellValue("Vessel Name");
			
			Cell cell56 = row.createCell(56);
			cell56.setCellStyle(my_style1);
			cell56.setCellValue("Sector Id");

			Cell cell57 = row.createCell(57);
			cell57.setCellStyle(my_style1);
			cell57.setCellValue("Approved by");
			
			
			Cell cell58 = row.createCell(58);
			cell58.setCellStyle(my_style1);
			cell58.setCellValue("Approved Date");

			Cell cell59 = row.createCell(59);
			cell59.setCellStyle(my_style1);
			cell59.setCellValue("OOG Slot Loss");

			Cell cell60 = row.createCell(60);
			cell60.setCellStyle(my_style1);
			cell60.setCellValue("Np of Teus");

			Cell cell61 = row.createCell(61);
			cell61.setCellStyle(my_style1);
			cell61.setCellValue("Remarks");

			Cell cell62 = row.createCell(62);
			cell62.setCellStyle(my_style1);
			cell62.setCellValue("MI20");

			Cell cell63 = row.createCell(63);
			cell63.setCellStyle(my_style1);
			cell63.setCellValue("MI40");

			Cell cell64 = row.createCell(64);
			cell64.setCellStyle(my_style1);
			cell64.setCellValue("RH40");
			
			Cell cell65 = row.createCell(65);
			cell65.setCellStyle(my_style1);
			cell65.setCellValue("DH40");
			
			Cell cell66 = row.createCell(66);
			cell66.setCellStyle(my_style1);
			cell66.setCellValue("MH40");
			
			Cell cell67 = row.createCell(67);
			cell67.setCellStyle(my_style1);
			cell67.setCellValue("D45");

			Cell cell68 = row.createCell(68);
			cell68.setCellStyle(my_style1);
			cell68.setCellValue("M45");

			Cell cell69 = row.createCell(69);
			cell69.setCellStyle(my_style1);
			cell69.setCellValue("Vessel Id");

			Cell cell70 = row.createCell(70);
			cell70.setCellStyle(my_style1);
			cell70.setCellValue("POD Sequence");

			Cell cell71 = row.createCell(71);
			cell71.setCellStyle(my_style1);
			cell71.setCellValue("Company");

			Cell cell72 = row.createCell(72);
			cell72.setCellStyle(my_style1);
			cell72.setCellValue("No of Days Delayed");

			Cell cell73 = row.createCell(73);
			cell73.setCellStyle(my_style1);
			cell73.setCellValue("Person in charge");
			
			Cell cell74 = row.createCell(74);
			cell74.setCellStyle(my_style1);
			cell74.setCellValue("Invoice No");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRows(XSSFSheet excelSheet, List<TranshipmentSummary> lGeneralLedgerList, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4,
			 XSSFCellStyle my_style5, XSSFCellStyle my_style6) {

		long record = 3, sno = 1;
		long firstRow = 0, firstSgRow = 0;
		long lastRow = 0;
		try {

			for (TranshipmentSummary objGeneralLedgerBean : lGeneralLedgerList) {
				
				Row row = excelSheet.createRow((int) record++);
				row.setHeight((short) 350);
				
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue((sno++));

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getBlNO()));

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getLoadingId()));

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getSailingDate()));

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getVoyageNo()));

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getCustomer()));

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(checkNullValue(objGeneralLedgerBean.getPol()));

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue(checkNullValue(objGeneralLedgerBean.getPot1()));
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue(checkNullValue(objGeneralLedgerBean.getPot2()));
			
			//
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getPot3()));

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue(checkNullValue(objGeneralLedgerBean.getPot4()));

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue(checkNullValue(objGeneralLedgerBean.getPod()));

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(checkNullValue(objGeneralLedgerBean.getFpod()));

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue(checkNullValue(objGeneralLedgerBean.getPolWithSeq()));

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style3);
			cell14.setCellValue(checkNullValue(objGeneralLedgerBean.getSlot()));

			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style3);
			cell15.setCellValue(checkNullValue(objGeneralLedgerBean.getSubslot()));
			
			Cell cell16 = row.createCell(16);
			cell16.setCellStyle(my_style3);
			cell16.setCellValue(checkIntegerValue(objGeneralLedgerBean.getD20()));
			
			//
			Cell cell17 = row.createCell(17);
			cell17.setCellStyle(my_style3);
			cell17.setCellValue(checkIntegerValue(objGeneralLedgerBean.getD40()));

			Cell cell18 = row.createCell(18);
			cell18.setCellStyle(my_style3);
			cell18.setCellValue(checkIntegerValue(objGeneralLedgerBean.getDi20()));

			Cell cell19 = row.createCell(19);
			cell19.setCellStyle(my_style3);
			cell19.setCellValue(checkIntegerValue(objGeneralLedgerBean.getDi40()));

			Cell cell20 = row.createCell(20);
			cell20.setCellStyle(my_style3);
			cell20.setCellValue(checkIntegerValue(objGeneralLedgerBean.getR20()));

			Cell cell21 = row.createCell(21);
			cell21.setCellStyle(my_style2);
			cell21.setCellValue(checkIntegerValue(objGeneralLedgerBean.getR40()));

			Cell cell22 = row.createCell(22);
			cell22.setCellStyle(my_style2);
			cell22.setCellValue(checkIntegerValue(objGeneralLedgerBean.getOog20()));

			Cell cell23 = row.createCell(23);
			cell23.setCellStyle(my_style2);
			cell23.setCellValue(checkIntegerValue(objGeneralLedgerBean.getOog40()));
			
			Cell cell24 = row.createCell(24);
			cell24.setCellStyle(my_style2);
			cell24.setCellValue(checkIntegerValue(objGeneralLedgerBean.getM20()));
			
			Cell cell25 = row.createCell(25);
			cell25.setCellStyle(my_style2);
			cell25.setCellValue(checkIntegerValue(objGeneralLedgerBean.getM40()));

			Cell cell26 = row.createCell(26);
			cell26.setCellStyle(my_style2);
			cell26.setCellValue(checkIntegerValue(objGeneralLedgerBean.getRi20()));

			Cell cell27 = row.createCell(27);
			cell27.setCellStyle(my_style2);
			cell27.setCellValue(checkIntegerValue(objGeneralLedgerBean.getRi40()));
			
			Cell cell28 = row.createCell(28);
			cell28.setCellStyle(my_style2);
			cell28.setCellValue(checkIntegerValue(objGeneralLedgerBean.getImco_20()));
			
			
			Cell cell29 = row.createCell(29);
			cell29.setCellStyle(my_style3);
			cell29.setCellValue(checkIntegerValue(objGeneralLedgerBean.getImco_40()));

			Cell cell30 = row.createCell(30);
			cell30.setCellStyle(my_style3);
			cell30.setCellValue(checkIntegerValue(objGeneralLedgerBean.getFlexi_20()));

			Cell cell31 = row.createCell(31);
			cell31.setCellStyle(my_style3);
			cell31.setCellValue(checkIntegerValue(objGeneralLedgerBean.getFlexi_40()));

			Cell cell32 = row.createCell(32);
			cell32.setCellStyle(my_style3);
			cell32.setCellValue(checkNullValue(objGeneralLedgerBean.getStack_type()));

			Cell cell33 = row.createCell(33);
			cell33.setCellStyle(my_style2);
			cell33.setCellValue(checkNullValue(objGeneralLedgerBean.getFlag()));

			Cell cell34 = row.createCell(34);
			cell34.setCellStyle(my_style2);
			cell34.setCellValue(checkNullValue(objGeneralLedgerBean.getLocation()));

			Cell cell35 = row.createCell(35);
			cell35.setCellStyle(my_style2);
			cell35.setCellValue(checkNullValue(objGeneralLedgerBean.getSpecial()));
			
			Cell cell36 = row.createCell(36);
			cell36.setCellStyle(my_style2);
			cell36.setCellValue(checkNullValue(objGeneralLedgerBean.getShipment()));
			
			Cell cell37 = row.createCell(37);
			cell37.setCellStyle(my_style2);
			cell37.setCellValue(checkNullValue(objGeneralLedgerBean.getTerms_of_shipment()));

			Cell cell38 = row.createCell(38);
			cell38.setCellStyle(my_style2);
			cell38.setCellValue(checkNullValue(objGeneralLedgerBean.getPayer()));

			Cell cell39 = row.createCell(39);
			cell39.setCellStyle(my_style2);
			cell39.setCellValue(checkNullValue(objGeneralLedgerBean.getSlot_status()));
			
			Cell cell40 = row.createCell(40);
			cell40.setCellStyle(my_style2);
			cell40.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_d20()));
			
			Cell cell41 = row.createCell(41);
			cell41.setCellStyle(my_style3);
			cell41.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_d40()));

			Cell cell42 = row.createCell(42);
			cell42.setCellStyle(my_style3);
			cell42.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_di20()));

			Cell cell43 = row.createCell(43);
			cell43.setCellStyle(my_style3);
			cell43.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_di40()));

			Cell cell44 = row.createCell(44);
			cell44.setCellStyle(my_style3);
			cell44.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_r20()));

			Cell cell45 = row.createCell(45);
			cell45.setCellStyle(my_style2);
			cell45.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_r40()));

			Cell cell46 = row.createCell(46);
			cell46.setCellStyle(my_style2);
			cell46.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_oog20()));

			Cell cell47 = row.createCell(47);
			cell47.setCellStyle(my_style2);
			cell47.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_oog40()));
			
			Cell cell48 = row.createCell(48);
			cell48.setCellStyle(my_style2);
			cell48.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_m20()));
			
			Cell cell49 = row.createCell(49);
			cell49.setCellStyle(my_style2);
			cell49.setCellValue(checkIntegerValue(objGeneralLedgerBean.getV_m40()));

			Cell cell50 = row.createCell(50);
			cell50.setCellStyle(my_style2);
			cell50.setCellValue(checkIntegerValue(objGeneralLedgerBean.getTwntys()));

			Cell cell51 = row.createCell(51);
			cell51.setCellStyle(my_style2);
			cell51.setCellValue(checkIntegerValue(objGeneralLedgerBean.getFortys()));
			
			Cell cell52 = row.createCell(52);
			cell52.setCellStyle(my_style2);
			cell52.setCellValue(checkNullValue(objGeneralLedgerBean.getQuotation_no()));
			
			Cell cell53 = row.createCell(53);
			cell53.setCellStyle(my_style3);
			cell53.setCellValue(checkIntegerValue(objGeneralLedgerBean.getQpp_id()));

			Cell cell54 = row.createCell(54);
			cell54.setCellStyle(my_style3);
			cell54.setCellValue(checkNullValue(objGeneralLedgerBean.getMissing_sc()));

			Cell cell55 = row.createCell(55);
			cell55.setCellStyle(my_style3);
			cell55.setCellValue(checkNullValue(objGeneralLedgerBean.getVesselName()));

			Cell cell56 = row.createCell(56);
			cell56.setCellStyle(my_style3);
			cell56.setCellValue(checkNullValue(objGeneralLedgerBean.getSectorId()));

			Cell cell57 = row.createCell(57);
			cell57.setCellStyle(my_style2);
			cell57.setCellValue(checkNullValue(objGeneralLedgerBean.getApproved_by()));

			Cell cell58 = row.createCell(58);
			cell58.setCellStyle(my_style2);
			cell58.setCellValue(checkNullValue(objGeneralLedgerBean.getApproved_dt()));

			Cell cell59 = row.createCell(59);
			cell59.setCellStyle(my_style2);
			cell59.setCellValue(checkIntegerValue(objGeneralLedgerBean.getOog_slot_loss()));
			
			Cell cell60 = row.createCell(60);
			cell60.setCellStyle(my_style2);
			cell60.setCellValue(checkIntegerValue(objGeneralLedgerBean.getNo_of_teus()));
			
			Cell cell61 = row.createCell(61);
			cell61.setCellStyle(my_style2);
			cell61.setCellValue(checkNullValue(objGeneralLedgerBean.getRemarks()));

			Cell cell62 = row.createCell(62);
			cell62.setCellStyle(my_style2);
			cell62.setCellValue(checkIntegerValue(objGeneralLedgerBean.getMi20()));

			Cell cell63 = row.createCell(63);
			cell63.setCellStyle(my_style2);
			cell63.setCellValue(checkIntegerValue(objGeneralLedgerBean.getMi40()));
			
			Cell cell64 = row.createCell(64);
			cell64.setCellStyle(my_style2);
			cell64.setCellValue(checkIntegerValue(objGeneralLedgerBean.getRh40()));
			
			Cell cell65 = row.createCell(65);
			cell65.setCellStyle(my_style2);
			cell65.setCellValue(checkIntegerValue(objGeneralLedgerBean.getDh40()));
			
			Cell cell66 = row.createCell(66);
			cell66.setCellStyle(my_style2);
			cell66.setCellValue(checkIntegerValue(objGeneralLedgerBean.getMh40()));
			
			Cell cell67 = row.createCell(67);
			cell67.setCellStyle(my_style2);
			cell67.setCellValue(checkIntegerValue(objGeneralLedgerBean.getD45()));

			Cell cell68 = row.createCell(68);
			cell68.setCellStyle(my_style2);
			cell68.setCellValue(checkIntegerValue(objGeneralLedgerBean.getM45()));

			Cell cell69 = row.createCell(69);
			cell69.setCellStyle(my_style2);
			cell69.setCellValue(checkNullValue(objGeneralLedgerBean.getVesselId()));
			
			Cell cell70 = row.createCell(70);
			cell70.setCellStyle(my_style2);
			cell70.setCellValue(checkNullValue(objGeneralLedgerBean.getPod_seq()));
			
			//
			Cell cell71 = row.createCell(71);
			cell71.setCellStyle(my_style2);
			cell71.setCellValue(checkNullValue(objGeneralLedgerBean.getCompany()));
			
			Cell cell72 = row.createCell(72);
			cell72.setCellStyle(my_style2);
			cell72.setCellValue(checkIntegerValue(objGeneralLedgerBean.getNo_of_days_delayed()));
			
			Cell cell73 = row.createCell(73);
			cell73.setCellStyle(my_style2);
			cell73.setCellValue(checkNullValue(objGeneralLedgerBean.getPerson_in_charge()));

			Cell cell74 = row.createCell(74);
			cell74.setCellStyle(my_style2);
			cell74.setCellValue(checkNullValue(objGeneralLedgerBean.getInvoiceNo()));

			
			
			
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private String writeExcel(XSSFWorkbook myWorkBook, String path) {

		String l_str_file_out = path + "/DFReport.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		
		dirCreatory.deleteOnExit();
		
		String url = "";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);

			url = path + "/DFReport.xls";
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
	
	private Integer checkIntegerValue(Integer value) {

		Integer t = 0;
		try {
			if (value == null || value.equals("null")) {
				value = 0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	private Double checkDoubleValue(Double value) {

		Double t = 0.0;
		try {
			if (value == null || value.equals("null")) {
				value = 0.0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
}
