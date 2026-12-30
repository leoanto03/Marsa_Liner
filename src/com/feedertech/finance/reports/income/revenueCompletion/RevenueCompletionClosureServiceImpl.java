package com.feedertech.finance.reports.income.revenueCompletion;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RevenueCompletionClosureServiceImpl implements RevenueCompletionClosureService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(RevenueCompletionClosureServiceImpl.class);

	@Autowired
	RevenueCompletionClosureDAO objReportBuilderDAO;

	@Override
	public List<RevenueCompletionClosureBean> getVesselData() {
		return objReportBuilderDAO.getVesselData();
	}

	@Override
	public List<RevenueCompletionClosureBean> getVoyageData(String vessel) {
		return objReportBuilderDAO.getVoyageData(vessel);
	}

	@Override
	public List<RevenueCompletionClosureBean> getPortData(String voyage) {
		return objReportBuilderDAO.getPortData(voyage);
	}

	@Override
	public List<RevenueCompletionClosureBean> getServiceData() {
		return objReportBuilderDAO.getServiceData();
	}

	@Override
	public List<RevenueCompletionClosureBean> getSlotData() {
		return objReportBuilderDAO.getSlotData();
	}

	@Override
	public List<RevenueCompletionClosureBean> getAddData(RevenueCompletionClosureBean ibean) {
		return objReportBuilderDAO.getAddData(ibean);
	}

	@Override
	public boolean insertData(List<RevenueCompletionClosureBean> bean) {
		return objReportBuilderDAO.insertData(bean);
	}

	@Override
	public List<RevenueCompletionClosureBean> getEditData(RevenueCompletionClosureBean ibean) {
		return objReportBuilderDAO.getEditData(ibean);
	}

	@Override
	public List<RevenueCompletionClosureBean> getViewData(RevenueCompletionClosureBean ibean) {
		return objReportBuilderDAO.getViewData(ibean);
	}

	@Override
	public void excellexport(RevenueCompletionClosureResultBean objWholeData, String filepath, String fileNme) {
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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
			XSSFSheet excelsheet = workbook.createSheet("RevenueCompletionClosure");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "RevenueCompletionClosure";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, RevenueCompletionClosureResultBean objWholeData,
			XSSFCellStyle subHeaderStyle) {
		List<RevenueCompletionClosureBean> lRevenueCompletion = objWholeData.getlRevenueCompletionClosureBean();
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

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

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
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI_20 = 0, stFLEXI_40 = 0, tFLEXI_20 = 0, tFLEXI_40 = 0, stoogslotLoss = 0, toogslotLoss = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;
			int index = 0;
			int topIndex = 0;
			for (int i = 0; i < lRevenueCompletion.size(); i++) {

				if (i == 0) {

					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(0);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getVessel());

					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getVoyage());

					cell = row.createCell(2);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getPol());

					cell = row.createCell(3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getPod());

					cell = row.createCell(4);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getMlo());

					cell = row.createCell(5);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getSlotAc());

					cell = row.createCell(6);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getSailingDate());

					cell = row.createCell(7);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getM20());
					stm20 += lRevenueCompletion.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(8);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getM40());
					stm40 += lRevenueCompletion.get(i).getM40();
					tm40 += lRevenueCompletion.get(i).getM40();

					cell = row.createCell(9);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getM45());
					stm45 += lRevenueCompletion.get(i).getM45();
					tm45 += lRevenueCompletion.get(i).getM45();

					cell = row.createCell(10);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getD20());
					std20 += lRevenueCompletion.get(i).getD20();
					td20 += lRevenueCompletion.get(i).getD20();

					cell = row.createCell(11);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getD40());
					std40 += lRevenueCompletion.get(i).getD40();
					td40 += lRevenueCompletion.get(i).getD40();
					;

					cell = row.createCell(12);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getD45());
					stm45 += lRevenueCompletion.get(i).getM45();
					tm45 += lRevenueCompletion.get(i).getM45();

					cell = row.createCell(13);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getR20());
					str20 += lRevenueCompletion.get(i).getR20();
					tr20 += lRevenueCompletion.get(i).getR20();

					cell = row.createCell(14);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getR40());
					str40 += lRevenueCompletion.get(i).getR40();
					tr40 += lRevenueCompletion.get(i).getR40();

					cell = row.createCell(15);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getOog20());
					stoog20 += lRevenueCompletion.get(i).getOog20();
					toog20 += lRevenueCompletion.get(i).getOog20();
					cell = row.createCell(16);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getOog40());
					stoog40 += lRevenueCompletion.get(i).getOog40();
					toog40 += lRevenueCompletion.get(i).getOog40();
					cell = row.createCell(17);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getRi20());
					stri20 += lRevenueCompletion.get(i).getRi20();
					tri20 += lRevenueCompletion.get(i).getRi20();

					cell = row.createCell(18);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getRi40());
					stri40 += lRevenueCompletion.get(i).getRi40();
					tri40 += stri40;
					cell = row.createCell(19);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getTwenty());
					stTotal20 += lRevenueCompletion.get(i).getTwenty();
					tTotal20 += lRevenueCompletion.get(i).getTwenty();
					cell = row.createCell(20);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getForty());
					sTotal40 += lRevenueCompletion.get(i).getForty();
					tTotal40 += lRevenueCompletion.get(i).getForty();
					cell = row.createCell(21);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getTotalTeus());
					stTotal += lRevenueCompletion.get(i).getTotalTeus();
					tTotal += lRevenueCompletion.get(i).getTotalTeus();
					cell = row.createCell(22);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getWeight());

					stweight += Double.parseDouble(lRevenueCompletion.get(i).getWeight());
					tWeight += Double.parseDouble(lRevenueCompletion.get(i).getWeight());

					cell = row.createCell(23);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getBlno());
					cell = row.createCell(24);
					cell.setCellStyle(my_style2);
					cell.setCellValue(convertNullString(lRevenueCompletion.get(i).getRemarks()));
					cell = row.createCell(25);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getInvoiceType());
					cell = row.createCell(26);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getBilRemarks());

					cell = row.createCell(27);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getSpecial());

					cell = row.createCell(27);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lRevenueCompletion.get(i).getShipment());
					rCount = rCount + 1;

				} else {

					if (lRevenueCompletion.get(i).getPod().equals(lRevenueCompletion.get(i - 1).getPod())
							&& lRevenueCompletion.get(i).getPol().equals(lRevenueCompletion.get(i - 1).getPol())) {
						if (index == 0) {
							topIndex = rCount - 1;
						}
						Cell cell1;
						Row row1 = excelsheet.createRow((short) rCount);
						cell1 = row1.createCell(0);
						cell1.setCellStyle(my_style2);
						cell1.setCellStyle(merge_style);
						cell1.setCellValue(lRevenueCompletion.get(i).getVessel());
						cell1 = row1.createCell(1);
						cell1.setCellStyle(my_style2);
						cell1.setCellStyle(merge_style);
						cell1.setCellValue(lRevenueCompletion.get(i).getVoyage());
						excelsheet.addMergedRegion(new CellRangeAddress(topIndex, rCount, 0, 0));
						excelsheet.addMergedRegion(new CellRangeAddress(topIndex, rCount, 1, 1));
						index++;
						// Row row1 = excelsheet.createRow((short) rCount);
						/*
						 * cell1 = row1.createCell(0);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(lRevenueCompletion
						 * .get(i).getVessel());
						 * 
						 * cell1 = row1.createCell(1);
						 * cell1.setCellStyle(my_style2);
						 * cell1.setCellValue(lRevenueCompletion
						 * .get(i).getVoyage());
						 */

						cell1 = row1.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getPol());

						cell1 = row1.createCell(3);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getPod());

						cell1 = row1.createCell(4);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getMlo());

						cell1 = row1.createCell(5);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getSlotAc());

						cell1 = row1.createCell(6);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getSailingDate());

						cell1 = row1.createCell(7);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getM20());
						stm20 += lRevenueCompletion.get(i).getM20();
						tm20 += lRevenueCompletion.get(i).getM20();

						cell1 = row1.createCell(8);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getM40());
						stm40 += lRevenueCompletion.get(i).getM40();
						tm40 += lRevenueCompletion.get(i).getM40();

						cell1 = row1.createCell(9);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getM45());
						stm45 += lRevenueCompletion.get(i).getM45();
						tm45 += lRevenueCompletion.get(i).getM45();
						cell1 = row1.createCell(10);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getD20());
						std20 += lRevenueCompletion.get(i).getD20();
						td20 += lRevenueCompletion.get(i).getD20();
						cell1 = row1.createCell(11);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getD40());
						std40 += lRevenueCompletion.get(i).getD40();
						td40 += lRevenueCompletion.get(i).getD40();
						cell1 = row1.createCell(12);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getD45());
						std45 += lRevenueCompletion.get(i).getD45();
						td45 += lRevenueCompletion.get(i).getD45();
						cell1 = row1.createCell(13);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getR20());
						str20 += lRevenueCompletion.get(i).getR20();
						tr20 += lRevenueCompletion.get(i).getR20();
						cell1 = row1.createCell(14);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getR40());
						str40 += lRevenueCompletion.get(i).getR40();
						tr40 += lRevenueCompletion.get(i).getR40();
						cell1 = row1.createCell(15);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getOog20());
						stoog20 += lRevenueCompletion.get(i).getOog20();
						toog20 += lRevenueCompletion.get(i).getOog20();
						cell1 = row1.createCell(16);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getOog40());
						stoog40 += lRevenueCompletion.get(i).getOog40();
						toog40 += lRevenueCompletion.get(i).getOog40();
						cell1 = row1.createCell(17);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getRi20());
						stri20 += lRevenueCompletion.get(i).getRi20();
						tri20 += lRevenueCompletion.get(i).getRi20();
						cell1 = row1.createCell(18);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getRi40());
						stri40 += lRevenueCompletion.get(i).getRi40();
						tri40 += lRevenueCompletion.get(i).getRi40();
						cell1 = row1.createCell(19);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getTwenty());
						stTotal20 += lRevenueCompletion.get(i).getTwenty();
						tTotal20 += lRevenueCompletion.get(i).getTwenty();
						cell1 = row1.createCell(20);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getForty());
						sTotal40 += lRevenueCompletion.get(i).getForty();
						tTotal40 += lRevenueCompletion.get(i).getForty();
						cell1 = row1.createCell(21);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getTotalTeus());
						stTotal += lRevenueCompletion.get(i).getTotalTeus();
						tTotal += lRevenueCompletion.get(i).getTotalTeus();
						cell1 = row1.createCell(22);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getWeight());
						stweight += Double.parseDouble(lRevenueCompletion.get(i).getWeight());
						tWeight += Double.parseDouble(lRevenueCompletion.get(i).getWeight());
						cell1 = row1.createCell(23);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getBlno());
						cell1 = row1.createCell(24);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(convertNullString(lRevenueCompletion.get(i).getRemarks()));
						cell1 = row1.createCell(25);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getInvoiceType());
						cell1 = row1.createCell(26);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lRevenueCompletion.get(i).getBilRemarks());
						rCount = rCount + 1;
					} else {
						index = 0;
						topIndex = 0;
						Row row2 = excelsheet.createRow((short) rCount);
						Cell cell2 = row2.createCell(0);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 6));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("  Total For " + lRevenueCompletion.get(i - 1).getPol() + " to " + lRevenueCompletion.get(i - 1).getPod());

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
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(8);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(9);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stm45);
						stm45 = 0;
						cell2 = row2.createCell(10);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(std20);
						std20 = 0;
						cell2 = row2.createCell(11);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(std40);
						std40 = 0;
						cell2 = row2.createCell(12);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(std45);
						std45 = 0;
						cell2 = row2.createCell(13);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(str20);
						str20 = 0;
						cell2 = row2.createCell(14);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(str40);
						str40 = 0;
						cell2 = row2.createCell(15);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stoog20);
						stoog20 = 0;
						cell2 = row2.createCell(16);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stoog40);
						stoog40 = 0;
						cell2 = row2.createCell(17);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stri20);
						stri20 = 0;
						cell2 = row2.createCell(18);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stri40);
						stri40 = 0;
						cell2 = row2.createCell(19);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stTotal20);
						System.out.println("total " + stTotal20);
						stTotal20 = 0;
						cell2 = row2.createCell(20);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(sTotal40);
						System.out.println("total " + sTotal40);
						sTotal40 = 0;
						cell2 = row2.createCell(21);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(stTotal);
						System.out.println("total " + stTotal);
						stTotal = 0;
						cell2 = row2.createCell(22);
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(lRevenueCompletion.get(i).getWeight());
						cell2 = row2.createCell(23);
						cell2.setCellStyle(totalStyle);
						cell2 = row2.createCell(24);
						cell2.setCellStyle(totalStyle);
						cell2 = row2.createCell(25);
						cell2.setCellStyle(totalStyle);
						cell2 = row2.createCell(26);
						cell2.setCellStyle(totalStyle);
						// int incre1 = 3;

						rCount = rCount + 1;

						Row row3 = excelsheet.createRow((short) rCount);
						Cell cell3 = row3.createCell(0);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getVessel());

						cell3 = row3.createCell(1);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getVoyage());

						cell3 = row3.createCell(2);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getPol());

						cell3 = row3.createCell(3);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getPod());

						cell3 = row3.createCell(4);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getMlo());

						cell3 = row3.createCell(5);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getSlotAc());

						cell3 = row3.createCell(6);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getSailingDate());

						cell3 = row3.createCell(7);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getM20());
						stm20 += lRevenueCompletion.get(i).getM20();
						tm20 += lRevenueCompletion.get(i).getM20();

						cell3 = row3.createCell(8);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getM40());
						stm40 += lRevenueCompletion.get(i).getM40();
						tm40 += lRevenueCompletion.get(i).getM40();

						cell3 = row3.createCell(9);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getM45());
						stm45 += lRevenueCompletion.get(i).getM45();
						tm45 += lRevenueCompletion.get(i).getM45();

						cell3 = row3.createCell(10);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getD20());
						std20 += lRevenueCompletion.get(i).getD20();
						td20 += lRevenueCompletion.get(i).getD20();
						cell3 = row3.createCell(11);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getD40());
						std40 += lRevenueCompletion.get(i).getD40();
						td40 += lRevenueCompletion.get(i).getD40();
						cell3 = row3.createCell(12);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getD45());
						std45 += lRevenueCompletion.get(i).getD45();
						td45 += lRevenueCompletion.get(i).getD45();
						cell3 = row3.createCell(13);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getR20());
						str20 += lRevenueCompletion.get(i).getR20();
						tr20 += lRevenueCompletion.get(i).getR20();
						cell3 = row3.createCell(14);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getR40());
						str40 += lRevenueCompletion.get(i).getR40();
						tr40 += lRevenueCompletion.get(i).getR40();
						cell3 = row3.createCell(15);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getOog20());
						stoog20 += lRevenueCompletion.get(i).getOog20();
						toog20 += lRevenueCompletion.get(i).getOog20();
						cell3 = row3.createCell(16);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getOog40());
						stoog40 += lRevenueCompletion.get(i).getOog40();
						toog40 += lRevenueCompletion.get(i).getOog40();
						cell3 = row3.createCell(17);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getRi20());
						stri20 += lRevenueCompletion.get(i).getRi20();
						tri20 += lRevenueCompletion.get(i).getRi20();
						cell3 = row3.createCell(18);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getRi40());
						stri40 += lRevenueCompletion.get(i).getRi40();
						tri40 += lRevenueCompletion.get(i).getRi40();
						cell3 = row3.createCell(19);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getTwenty());
						stTotal20 += lRevenueCompletion.get(i).getTwenty();
						tTotal20 += lRevenueCompletion.get(i).getTwenty();
						cell3 = row3.createCell(20);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getForty());
						sTotal40 += lRevenueCompletion.get(i).getForty();
						tTotal40 += lRevenueCompletion.get(i).getForty();
						cell3 = row3.createCell(21);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lRevenueCompletion.get(i).getTotalTeus());
						stTotal += lRevenueCompletion.get(i).getTotalTeus();
						tTotal += lRevenueCompletion.get(i).getTotalTeus();
						cell3 = row3.createCell(22);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(stweight);
						stweight = 0;
						cell3 = row3.createCell(23);
						cell3.setCellStyle(my_style2);
						cell3 = row3.createCell(24);
						cell3.setCellStyle(my_style2);
						cell3 = row3.createCell(25);
						cell3.setCellStyle(my_style2);
						cell3 = row3.createCell(26);
						cell3.setCellStyle(my_style2);
						rCount = rCount + 1;
					}

				}

				if (i == lRevenueCompletion.size() - 1) {

					Row row4 = excelsheet.createRow((short) rCount);
					Cell cell4 = row4.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 6));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(" Total For " + lRevenueCompletion.get(i).getPol() + "" + "" + " to " + ""
							+ lRevenueCompletion.get(i).getPod());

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
					cell4.setCellValue(stm20);

					cell4 = row4.createCell(8);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stm40);

					cell4 = row4.createCell(9);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stm45);
					cell4 = row4.createCell(10);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(std20);

					cell4 = row4.createCell(11);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(std40);
					cell4 = row4.createCell(12);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(std45);
					cell4 = row4.createCell(13);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(str20);
					cell4 = row4.createCell(14);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(str40);
					cell4 = row4.createCell(15);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stoog20);
					cell4 = row4.createCell(16);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stoog40);
					cell4 = row4.createCell(17);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stri20);
					cell4 = row4.createCell(18);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stri40);
					cell4 = row4.createCell(19);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stTotal20);
					cell4 = row4.createCell(20);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(sTotal40);
					cell4 = row4.createCell(21);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stTotal);
					cell4 = row4.createCell(22);
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(stweight);
					cell4 = row4.createCell(23);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(24);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(25);
					cell4.setCellStyle(totalStyle);
					cell4 = row4.createCell(26);
					cell4.setCellStyle(totalStyle);

					rCount = rCount + 1;
					Row row5 = excelsheet.createRow((short) rCount);
					Cell cell5 = row5.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 6));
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
					cell5.setCellValue(tm20);
					cell5 = row5.createCell(8);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(9);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tm45);
					cell5 = row5.createCell(10);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(td20);
					cell5 = row5.createCell(11);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(td40);
					cell5 = row5.createCell(12);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(td45);
					cell5 = row5.createCell(13);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tr20);
					cell5 = row5.createCell(14);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tr40);
					cell5 = row5.createCell(15);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(toog20);
					cell5 = row5.createCell(16);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(toog40);
					cell5 = row5.createCell(17);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tri20);
					cell5 = row5.createCell(18);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tri40);
					cell5 = row5.createCell(19);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tTotal20);
					cell5 = row5.createCell(20);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tTotal40);
					cell5 = row5.createCell(21);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tTotal);
					cell5 = row5.createCell(22);
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue(tWeight);
					cell5 = row5.createCell(23);
					cell5.setCellStyle(totalStyle);
					cell5 = row5.createCell(24);
					cell5.setCellStyle(totalStyle);
					cell5 = row5.createCell(25);
					cell5.setCellStyle(totalStyle);
					cell5 = row5.createCell(26);
					cell5.setCellStyle(totalStyle);

					globalGrandTotal = rCount + 2;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 41; i++) {
				excelsheet.autoSizeColumn(i);
			}

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SAILING DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL 20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL 40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("B/L NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMEARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE STATUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLING REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SPECIAL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHIPMENT");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("RevenueCompletionClosure")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/RevenueCompletionClosure.xlsx";
		}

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

	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value.trim() != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
			value = "";

		}

		return value;
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("RevenueCompletion And Closure ");
	}

}
