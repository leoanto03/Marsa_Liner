package com.feedertech.salesmktg.deadFreightProvision;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.deadFreightQuotation.DeadFreightQuotationBean;

@Transactional
@Service
public class DeadFreightProvisionServiceImpl implements DeadFreightProvisionService {

	@Autowired
	DeadFreightProvisionDAO provisionDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Value("${file.upload.dfabsolutePath}")
	private String dfPath;

	@Override
	public List<DeadFreightProvisionBean> getQuotationList(int limit, int offset) {

		return provisionDAO.getQuotationList(limit, offset);
	}

	@Override
	public DeadFreightProvisionResultBean saveQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception {

		return provisionDAO.saveQuotationHeader(quotationBean);
	}

	@Override
	public DeadFreightProvisionResultBean updateQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception {

		return provisionDAO.updateQuotationHeader(quotationBean);
	}

	@Override
	public List<DeadFreightProvisionBean> editQuotationSummary(String quotationNo) throws Exception {

		return provisionDAO.editQuotationSummary(quotationNo);
	}

	@Override
	public List<DeadFreightProvisionBean> getQuotation(String quotation) throws Exception {

		return provisionDAO.getQuotation(quotation);
	}

	@Override
	public List<DeadFreightProvisionBean> searchQuoation(DeadFreightProvisionBean quotationBean) throws Exception {

		return provisionDAO.searchQuoation(quotationBean);
	}

	@Override
	public void deleteQuotation(String quotation) {
		provisionDAO.deleteQuotation(quotation);

	}

	@Override
	public DeadFreightProvisionResultBean approveJvorDFquote(DeadFreightProvisionBean quotationBean) {
		// TODO Auto-generated method stub
		return provisionDAO.approveJvorDFquote(quotationBean);

	}

	@Override
	public List getServicePortwithSeq(String voyage) {
		// TODO Auto-generated method stub
		return provisionDAO.getServicePortwithSeq(voyage);
	}

	@Override
	public List<CommonUtilityBean> getPortList() {
		// TODO Auto-generated method stub
		return provisionDAO.getPortList();
	}

	@Override
	public void excessExport(DeadFreightProvisionBean objBean, String exportFilesPath, String number) {
		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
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
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 8);
			subHeaderStyle.setFont(font1);

			XSSFCellStyle wrapTextStyle = wb.createCellStyle();
			wrapTextStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			wrapTextStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			wrapTextStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			wrapTextStyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			wrapTextStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			wrapTextStyle.setFont(font1);
			wrapTextStyle.setWrapText(true);

			XSSFCellStyle wrapTextStyle1 = wb.createCellStyle();
			wrapTextStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			wrapTextStyle1.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			wrapTextStyle1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			wrapTextStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			wrapTextStyle1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			wrapTextStyle1.setFont(font1);
			wrapTextStyle1.setWrapText(true);

			XSSFCellStyle reeferstyle = wb.createCellStyle();
			reeferstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			reeferstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			reeferstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			reeferstyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			reeferstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 100);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 8);
			reeferstyle.setFont(font3);

			XSSFCellStyle excessCalStyle = wb.createCellStyle();
			excessCalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			excessCalStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			excessCalStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			excessCalStyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			excessCalStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontex = wb.createFont();
			fontex.setFontHeight((short) 100);
			fontex.setFontName("Arial");
			fontex.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontex.setColor(HSSFColor.BLACK.index);
			fontex.setFontHeightInPoints((short) 8);
			excessCalStyle.setFont(fontex);

			XSSFCellStyle totalStyle = wb.createCellStyle();
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			totalStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			totalStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fonttot = wb.createFont();
			fonttot.setFontHeight((short) 100);
			fonttot.setFontName("Calibri");
			fonttot.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonttot.setColor(HSSFColor.BLACK.index);
			fonttot.setFontHeightInPoints((short) 10);
			totalStyle.setFont(fonttot);

			XSSFCellStyle ONBstyle = wb.createCellStyle();
			ONBstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			ONBstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			ONBstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			ONBstyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			ONBstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontONB = wb.createFont();
			fontONB.setFontHeight((short) 100);
			fontONB.setFontName("Arial");
			fontONB.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontONB.setColor(HSSFColor.BLACK.index);
			fontONB.setFontHeightInPoints((short) 10);
			ONBstyle.setFont(fontONB);

			XSSFCellStyle excessStyle = wb.createCellStyle();
			excessStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excessStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excessStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excessStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excessStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			excessStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			Font fontExcess = wb.createFont();
			fontExcess.setFontHeight((short) 100);
			fontExcess.setFontName("Arial");
			fontExcess.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontExcess.setColor(HSSFColor.RED.index);
			fontExcess.setFontHeightInPoints((short) 8);
			excessStyle.setFont(fontExcess);

			XSSFCellStyle totalExcStyle = wb.createCellStyle();
			Font fonttotExc = wb.createFont();
			// font1.setFontHeight((short) 50);
			fonttotExc.setFontName("Calibri");
			fonttotExc.setColor(HSSFColor.BLACK.index);
			fonttotExc.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonttotExc.setFontHeightInPoints((short) 11);

			totalExcStyle.setFont(fonttotExc);
			totalExcStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			totalExcStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalExcStyle.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
			totalExcStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalGraStyle = wb.createCellStyle();
			Font fonttotGra = wb.createFont();
			// font1.setFontHeight((short) 50);
			fonttotGra.setFontName("Calibri");
			fonttotGra.setColor(HSSFColor.BLACK.index);
			fonttotGra.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonttotGra.setFontHeightInPoints((short) 11);

			totalGraStyle.setFont(fonttotGra);
			totalGraStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			totalGraStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalGraStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			totalGraStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			XSSFSheet excelResultSheet = wb.createSheet(objBean.getVoyage());
			List<Map<String, Object>> pol = provisionDAO.excessExport(objBean);
			List<Map<String, Object>> pod = provisionDAO.excesspod(objBean);

			setExcelMainHeader(excelResultSheet, pol, pod, mainHeaderResultStyle, objBean, excessStyle);

			setExcelRows(excelResultSheet, wb, pol, pod, mainHeaderResultStyle, subHeaderStyle, wrapTextStyle, objBean, reeferstyle, totalStyle, excessStyle, excessCalStyle,
					ONBstyle, wrapTextStyle1, totalExcStyle, totalGraStyle);

			writeExcel1(wb, exportFilesPath, number);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return;
	}

	private void writeExcel1(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/Provision_Report.xlsx";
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

	private void setExcelRows(XSSFSheet excelResultSheet, XSSFWorkbook wb, List<Map<String, Object>> pol, List<Map<String, Object>> pod, XSSFCellStyle mainHeaderResultStyle,
			XSSFCellStyle subHeaderStyle, XSSFCellStyle wrapTextStyle, DeadFreightProvisionBean objBean, XSSFCellStyle reeferstyle, XSSFCellStyle totalStyle,
			XSSFCellStyle excessStyle, XSSFCellStyle excessCalStyle, XSSFCellStyle oNBstyle, XSSFCellStyle wrapTextStyle1, XSSFCellStyle totalExcStyle,
			XSSFCellStyle totalGraStyle) {
		String cycle = "";
		// String pol = "";
		int rowCount = 11;
		double totaltues = 0;
		double totalweight = 0;
		double grandtotaltues = 0;
		double totalload = 0;
		double totalWeight = 0;
		double grandtotalweight = 0;
		int imcoresult = 0;
		String[] pollist = null;

		try {
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			// font1.setFontHeight((short) 50);
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 11);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			// font1.setFontHeight((short) 50);
			font2.setFontName("Calibri");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 11);

			my_style3.setFont(font2);
			// my_style2.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			List<Map<String, Object>> loadlist = provisionDAO.excessloadinglist(objBean);
			List<Map<String, Object>> tueslist = provisionDAO.excessTueslist(objBean);
			List<Map<String, Object>> aatotallist = provisionDAO.excessAAtotalList(objBean);
			List<Map<String, Object>> imcolist = provisionDAO.excessImcoList(objBean);
			List<Map<String, Object>> totalList = provisionDAO.excessTotalList(objBean);
			List<Map<String, Object>> allocationlist = provisionDAO.excessallocationlist(objBean);

			List<Integer> templist = new ArrayList<>();

			int rowcount = 3;
			int count = 1;
			Row row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			Cell cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("VESSEL/VOYAGE");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("POD");

			for (Map row : loadlist) {

				cell = row4.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(row.get("pol").toString());

				cell = row4.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");
				excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count - 2, count - 1));

			}

			Cell cellTotalLoaded = row4.createCell(count++);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("TOTAL LOADED");

			int mergedRegionStart = cellTotalLoaded.getColumnIndex();
			int mergedRegionEnd = mergedRegionStart + 1;
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count - 2, count - 1));

			cellTotalLoaded = row4.createCell(count++);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("ON BOPARD TEUS");

			int mergedRegionStart1 = cellTotalLoaded.getColumnIndex();
			int mergedRegionEnd1 = mergedRegionStart + 2;
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count - 2, count - 1));

			rowcount = rowcount + 1;
			count = 1;
			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			Cell cell1 = row4.createCell(count++);
			cell1.setCellStyle(my_style3);
			cell1.setCellValue("");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("POL");

			for (Map row : loadlist) {
				cell = row4.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue("TUES");

				cell = row4.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue("WEIGHT");
			}
			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("TUES");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("WEIGHT");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("TUES");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("WEIGHT");

			rowcount = rowcount + 1;
			count = 1;
			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			Cell cell11 = row4.createCell(count++);
			cell11.setCellStyle(my_style3);
			cell11.setCellValue("");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("ROB");

			for (Map row : loadlist) {

				rowcount = rowcount + 1;
				count = 2;
				row4 = excelResultSheet.createRow((short) rowcount);
				row4.setHeight((short) 350);

				cell = row4.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(row.get("pol").toString());

				for (int i = 0; i < pol.size(); i++) {

					cell = row4.createCell(count++);
					cell.setCellStyle(my_style3);
					String cellValue = row.get(pol.get(i).get("pol")) != null ? row.get(pol.get(i).get("pol")).toString() : "-";
					cell.setCellValue(cellValue);

					count = count + 1;
					if (!"-".equals(cellValue)) {
						totaltues += Double.parseDouble(cellValue);
					}
				}
				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue(totaltues);

				totalload += totaltues;

				count = count + 2;
				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue(totalload);
				totaltues = 0;
				totalload = 0;

			}
			System.out.print(totaltues);
			int rcount = 6;

			for (Map row : tueslist) {

				count = 4;
				row4 = excelResultSheet.getRow((short) rcount);

				for (int i = 0; i < pol.size(); i++) {

					cell = row4.createCell(count++);
					cell.setCellStyle(my_style3);
					String cellValue = row.get(pol.get(i).get("pol")) != null ? row.get(pol.get(i).get("pol")).toString() : "-";
					cell.setCellValue(cellValue);

					count = count + 1;
					if (!"-".equals(cellValue)) {
						totalweight += Double.parseDouble(cellValue);
					}
				}
				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue(totalweight);

				totalWeight += totalweight;
				count = count + 2;
				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue(totalWeight);
				rcount++;
				totalweight = 0;
				totalWeight = 0;
			}

			rowcount = rowcount + 1;
			count = 1;
			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("Total");

			// cell = row4.createCell(count + 12);
			// cell.setCellStyle(my_style3);// Assuming each map in totalList
			// has the keys "teus" and "weight"
			// Object teusValue = totalList.get(0).get("teus");
			// cell.setCellValue(teusValue != null ? String.valueOf(teusValue) :
			// ""); // Convert to String or handle null appropriately
			//
			// cell = row4.createCell(count + 13);
			// cell.setCellStyle(my_style3);
			// Object totweightValue = totalList.get(0).get("weight");
			// cell.setCellValue(totweightValue != null ?
			// String.valueOf(totweightValue) : "");
			//

			rowcount = rowcount + 2;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("EXCESS PURCHASE");

			rowcount = rowcount + 1;
			count = 1;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("AA");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("POL");

			cellTotalLoaded = row4.createCell(count);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("TOTAL ON BOARD");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));
			count += 2;

			cellTotalLoaded = row4.createCell(count);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("Allocation");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));
			count += 2;

			cellTotalLoaded = row4.createCell(count);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("Excess Teu / Wgt");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));
			count += 2;

			cellTotalLoaded = row4.createCell(count);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("MT excess");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));
			count += 2;

			cellTotalLoaded = row4.createCell(count);
			cellTotalLoaded.setCellStyle(my_style3);
			cellTotalLoaded.setCellValue("EXCESS RATES(USD)");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));

			rowcount = rowcount + 1;
			count = 3;
			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("TUES");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("WEIGHT");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("TUES");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("WEIGHT");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("MT Teus");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("MT Rate");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("Rate");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("Amount");

			for (int i = 0; i < aatotallist.size(); i++) {

				rowcount = rowcount + 1;
				count = 2;
				String tuesValue = "";

				if (i >= 0) {
					row4 = excelResultSheet.createRow((short) rowcount);
					row4.setHeight((short) 350);

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					String polValue = String.valueOf(aatotallist.get(i).get("pol"));
					cell.setCellValue(polValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					tuesValue = String.valueOf(aatotallist.get(i).get("tues"));
					cell.setCellValue(tuesValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					String weightValue = String.valueOf(aatotallist.get(i).get("weight"));
					cell.setCellValue(weightValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					Object value = allocationlist.get(0).get("df_teus");
					double doubleValue = Double.parseDouble((String) value);
					cell.setCellValue(doubleValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					Object value1 = allocationlist.get(0).get("dfweight");
					double doubleValue1 = Double.parseDouble((String) value1);
					cell.setCellValue(doubleValue1);
					count++;

					cell.setCellStyle(my_style3);

					Object tuesObject1 = aatotallist.get(i).get("tues");
					Object tuesObject11 = allocationlist.get(0).get("df_teus");

					double tuesValue1 = 0.0;
					double tuesValue11 = 0.0;
					if (tuesObject1 instanceof Number) {
						tuesValue1 = ((Number) tuesObject1).doubleValue();
					}
					if (tuesObject11 instanceof Number) {
						tuesValue11 = ((Number) tuesObject11).doubleValue();
					}
					double tottues = (tuesValue1 - tuesValue11) < 0 ? 0 : (tuesValue1 - tuesValue11);
					cell.setCellValue(tottues);
					count++;

					// cell = row4.createCell(count);
					// cell.setCellStyle(my_style3);
					// cell.setCellValue("-");
					// count++;

					Object tuesObject2 = aatotallist.get(i).get("tues");
					Object tuesObject21 = allocationlist.get(0).get("df_teus");

					double tuesValue2 = 0.0;
					double tuesValue21 = 0.0;
					if (tuesObject1 instanceof Number) {
						tuesValue2 = ((Number) tuesObject2).doubleValue();
					}
					if (tuesObject11 instanceof Number) {
						tuesValue21 = ((Number) tuesObject21).doubleValue();
					}
					double totweight = (tuesValue2 - tuesValue21) < 0 ? 0 : (tuesValue2 - tuesValue21);
					cell.setCellValue(totweight);
					count++;

					// cell = row4.createCell(count);
					// cell.setCellStyle(my_style3);
					// double weightval = ((Number)
					// aatotallist.get(i).get("weight")).doubleValue();
					// double waeghtval2 = ((Number)
					// allocationlist.get(0).get("dfweight")).doubleValue();
					// double totweight = (weightval - waeghtval2) < 0 ? 0 :
					// (weightval - waeghtval2);
					// cell.setCellValue(totweight);
					// count++;
					// cell = row4.createCell(count);
					// cell.setCellStyle(my_style3);
					// cell.setCellValue("-");
					// count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;
				} else {

					row4 = excelResultSheet.createRow((short) rowcount);
					row4.setHeight((short) 350);

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					String polValue = String.valueOf(aatotallist.get(i).get("pol"));
					cell.setCellValue(polValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					String newvalue = String.valueOf(aatotallist.get(i).get("tues"));
					tuesValue += newvalue;
					cell.setCellValue(tuesValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					String weightValue = String.valueOf(aatotallist.get(i).get("weight"));
					cell.setCellValue(weightValue);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					Object value = allocationlist.get(0).get("df_teus");
					double doubleValue1 = Double.parseDouble((String) value);
					cell.setCellValue(doubleValue1);
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					Object value1 = allocationlist.get(0).get("dfweight");
					double doubleValue = Double.parseDouble((String) value1);
					cell.setCellValue(doubleValue);
					count++;

					Object tuesObject1 = aatotallist.get(i).get("tues");
					Object tuesObject11 = allocationlist.get(0).get("df_teus");

					double tuesValue1 = 0.0;
					double tuesValue11 = 0.0;
					if (tuesObject1 instanceof Number) {
						tuesValue1 = ((Number) tuesObject1).doubleValue();
					}
					if (tuesObject11 instanceof Number) {
						tuesValue11 = ((Number) tuesObject11).doubleValue();
					}
					double tottues = (tuesValue1 - tuesValue11) < 0 ? 0 : (tuesValue1 - tuesValue11);
					cell.setCellValue(tottues);
					count++;

					// cell = row4.createCell(count);
					// cell.setCellStyle(my_style3);
					// cell.setCellValue("-");
					// count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					double weightval = ((Number) aatotallist.get(i).get("weight")).doubleValue();
					double waeghtval2 = ((Number) allocationlist.get(0).get("dfweight")).doubleValue();
					double totweight = (weightval - waeghtval2) < 0 ? 0 : (weightval - waeghtval2);
					cell.setCellValue(totweight);
					count++;
					// cell = row4.createCell(count);
					// cell.setCellStyle(my_style3);
					// cell.setCellValue("-");
					// count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;

					cell = row4.createCell(count);
					cell.setCellStyle(my_style3);
					cell.setCellValue("-");
					count++;
				}

			}

			rowcount = rowcount + 1;
			count = 1;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("AB");

			cell = row4.createCell(count + 5);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			cell = row4.createCell(count + 6);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			cell = row4.createCell(count + 7);
			cell.setCellStyle(my_style3);
			cell.setCellValue("Excess Total");
			rowcount = rowcount + 2;
			count = 2;

			cell = row4.createCell(count + 8);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");
			rowcount = rowcount + 2;
			count = 2;

			cell = row4.createCell(count + 9);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");
			rowcount = rowcount + 2;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("REEFER LOADING AND SURCHARGES");

			rowcount = rowcount + 1;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("POL");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("RFR UNITS");

			rowcount = rowcount + 1;
			count = 5;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("RATE/ PLUG(USD)");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("AMOUNT(USD)");

			for (int i = 0; i < aatotallist.size(); i++) {
				rowcount = rowcount + 1;
				count = 2;

				row4 = excelResultSheet.createRow((short) rowcount);
				row4.setHeight((short) 350);
				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				String polValue = String.valueOf(aatotallist.get(i).get("pol"));
				cell.setCellValue(polValue);
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue("200");
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue("0");
				count++;
			}

			rowcount = rowcount + 1;
			count = 1;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("AC");

			cell = row4.createCell(count + 2);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			cell = row4.createCell(count + 3);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			cell = row4.createCell(count + 4);
			cell.setCellStyle(my_style3);
			cell.setCellValue("");

			rowcount = rowcount + 2;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("IMCO LOADING AND SURCHARGES");

			rowcount = rowcount + 2;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("POL");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("POD");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("IMCO TEUS");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("IMCO5.1 TEUS");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("RATE");

			rowcount = rowcount + 1;
			count = 6;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("IMCO/ Teu");

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("IMCO 5.1/ TEU");

			for (int i = 0; i < imcolist.size(); i++) {
				rowcount = rowcount + 1;
				count = 2;

				row4 = excelResultSheet.createRow((short) rowcount);
				row4.setHeight((short) 350);

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				String polValue = String.valueOf(imcolist.get(i).get("pol"));
				cell.setCellValue(polValue);
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				String podValue = String.valueOf(imcolist.get(i).get("pod"));
				cell.setCellValue(podValue);
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				String di20 = String.valueOf(imcolist.get(i).get("di20"));
				cell.setCellValue(di20);
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				String imco20 = String.valueOf(imcolist.get(i).get("imco20"));
				cell.setCellValue(imco20);
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue("75");
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				cell.setCellValue("75");
				count++;

				cell = row4.createCell(count);
				cell.setCellStyle(my_style3);
				imcoresult = Integer.parseInt(di20) * 75 + Integer.parseInt(imco20) * 75;
				cell.setCellValue(imcoresult);
				count++;

			}

			rowcount = rowcount + 1;
			count = 1;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("AD");

			cell = row4.createCell(count + 7);
			cell.setCellStyle(my_style3);
			cell.setCellValue(imcoresult);

			rowcount = rowcount + 3;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("Reefer  and IMCO  Surcharges");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));

			cell = row4.createCell(count + 7);
			cell.setCellStyle(my_style3);
			cell.setCellValue(imcoresult);

			cell = row4.createCell(count + 8);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("USD");

			rowcount = rowcount + 2;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("Excess ");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));

			cell = row4.createCell(count + 7);
			cell.setCellStyle(my_style3);
			cell.setCellValue("-");

			cell = row4.createCell(count + 8);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("USD");

			rowcount = rowcount + 2;
			count = 2;

			row4 = excelResultSheet.createRow((short) rowcount);
			row4.setHeight((short) 350);

			cell = row4.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue("DEAD FREIGHT AMOUNT ");
			excelResultSheet.addMergedRegion(new CellRangeAddress(rowcount, rowcount, count, count + 1));

			cell = row4.createCell(count + 7);
			cell.setCellStyle(my_style3);
			cell.setCellValue("-");

			cell = row4.createCell(count + 8);
			// cell.setCellStyle(my_style3);
			cell.setCellValue("USD");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelSheet, List<Map<String, Object>> beanList, List<Map<String, Object>> pod, XSSFCellStyle mainHeaderResultStyle,
			DeadFreightProvisionBean objBean, XSSFCellStyle excessStyle) {

		try {
			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("");

			cell0 = row.createCell(1);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue(objBean.getVoyage());

			cell0 = row.createCell(2);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 2));

			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cell01 = row1.createCell(0);
			cell01.setCellStyle(mainHeaderResultStyle);
			cell01.setCellValue("");

			cell01 = row1.createCell(1);
			cell01.setCellStyle(mainHeaderResultStyle);
			cell01.setCellValue("ONE DF/EXCESS REPORT STS");

			cell01 = row1.createCell(2);
			cell01.setCellStyle(mainHeaderResultStyle);
			cell01.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 1, 15));

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public String excessNewExport(DeadFreightProvisionReportBean objBean, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String error = "";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Calibri");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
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
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Calibri");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 9);
			subHeaderStyle.setFont(font1);

			XSSFCellStyle wrapTextStyle = wb.createCellStyle();
			wrapTextStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			wrapTextStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			wrapTextStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			wrapTextStyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			wrapTextStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			wrapTextStyle.setFont(font1);
			wrapTextStyle.setWrapText(true);

			XSSFCellStyle wrapTextStyle1 = wb.createCellStyle();
			wrapTextStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			wrapTextStyle1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			wrapTextStyle1.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			wrapTextStyle1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			wrapTextStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			wrapTextStyle1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			wrapTextStyle1.setFont(font1);
			wrapTextStyle1.setWrapText(true);

			XSSFCellStyle reeferstyle = wb.createCellStyle();
			reeferstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			reeferstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			reeferstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			reeferstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			reeferstyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			reeferstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 100);
			font3.setFontName("Calibri");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 8);
			reeferstyle.setFont(font3);

			XSSFCellStyle excessCalStyle = wb.createCellStyle();
			excessCalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excessCalStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			excessCalStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			excessCalStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			excessCalStyle.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			excessCalStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontex = wb.createFont();
			fontex.setFontHeight((short) 100);
			fontex.setFontName("Calibri");
			fontex.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontex.setColor(HSSFColor.BLACK.index);
			fontex.setFontHeightInPoints((short) 8);
			excessCalStyle.setFont(fontex);

			XSSFCellStyle totalStyle = wb.createCellStyle();
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			totalStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalStyle.setFillForegroundColor(HSSFColor.AQUA.index);
			totalStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fonttot = wb.createFont();
			fonttot.setFontHeight((short) 100);
			fonttot.setFontName("Calibri");
			fonttot.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonttot.setColor(HSSFColor.BLACK.index);
			fonttot.setFontHeightInPoints((short) 10);
			totalStyle.setFont(fonttot);

			XSSFCellStyle totalStyleT = wb.createCellStyle();
			totalStyleT.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyleT.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyleT.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyleT.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyleT.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyleT.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalStyleT.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			totalStyleT.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalStyleT.setFillForegroundColor(HSSFColor.AQUA.index);
			totalStyleT.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fonttotT = wb.createFont();
			fonttotT.setFontHeight((short) 100);
			fonttotT.setFontName("Calibri");
			fonttotT.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonttotT.setColor(HSSFColor.BLACK.index);
			fonttotT.setFontHeightInPoints((short) 10);
			totalStyle.setFont(fonttotT);

			XSSFCellStyle totalWordStyle = wb.createCellStyle();
			totalWordStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalWordStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalWordStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalWordStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalWordStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			totalWordStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalWordStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalWordStyle.setFillForegroundColor(HSSFColor.AQUA.index);
			totalWordStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontWORDtot = wb.createFont();
			fontWORDtot.setFontHeight((short) 100);
			fontWORDtot.setFontName("Calibri");
			fontWORDtot.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontWORDtot.setColor(HSSFColor.BLACK.index);
			fontWORDtot.setFontHeightInPoints((short) 10);
			totalWordStyle.setFont(fontWORDtot);

			XSSFCellStyle ONBstyle = wb.createCellStyle();
			ONBstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			ONBstyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			ONBstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			ONBstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			ONBstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			ONBstyle.setFillForegroundColor(HSSFColor.ORANGE.index);
			ONBstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontONB = wb.createFont();
			fontONB.setFontHeight((short) 100);
			fontONB.setFontName("Calibri");
			fontONB.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontONB.setColor(HSSFColor.BLACK.index);
			fontONB.setFontHeightInPoints((short) 10);
			ONBstyle.setFont(fontONB);

			XSSFCellStyle ONBTstyle = wb.createCellStyle();
			ONBTstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			ONBTstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			ONBTstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			ONBTstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			ONBTstyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			ONBTstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			ONBTstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			ONBTstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			ONBTstyle.setFillForegroundColor(HSSFColor.ORANGE.index);
			ONBTstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontONBT = wb.createFont();
			fontONBT.setFontHeight((short) 100);
			fontONBT.setFontName("Calibri");
			fontONBT.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontONBT.setColor(HSSFColor.BLACK.index);
			fontONBT.setFontHeightInPoints((short) 10);
			ONBstyle.setFont(fontONBT);

			XSSFCellStyle ONBWordstyle = wb.createCellStyle();
			ONBWordstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			ONBWordstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			ONBWordstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			ONBWordstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			ONBWordstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			ONBWordstyle.setVerticalAlignment(XSSFCellStyle.ALIGN_CENTER);
			ONBWordstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			ONBWordstyle.setFillForegroundColor(HSSFColor.ORANGE.index);
			ONBWordstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontWordONB = wb.createFont();
			fontWordONB.setFontHeight((short) 100);
			fontWordONB.setFontName("Calibri");
			fontWordONB.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontWordONB.setColor(HSSFColor.BLACK.index);
			fontWordONB.setFontHeightInPoints((short) 10);
			ONBWordstyle.setFont(fontWordONB);

			XSSFCellStyle excessStyle = wb.createCellStyle();
			excessStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			excessStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			excessStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			excessStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			excessStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			excessStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			Font fontExcess = wb.createFont();
			fontExcess.setFontHeight((short) 100);
			fontExcess.setFontName("Calibri");
			fontExcess.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontExcess.setColor(HSSFColor.RED.index);
			fontExcess.setFontHeightInPoints((short) 11);
			excessStyle.setFont(fontExcess);

			XSSFCellStyle totalExcStyle = wb.createCellStyle();
			Font fonttotExc = wb.createFont();
			// font1.setFontHeight((short) 50);
			fonttotExc.setFontName("Calibri");
			fonttotExc.setColor(HSSFColor.BLACK.index);
			fonttotExc.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonttotExc.setFontHeightInPoints((short) 11);

			totalExcStyle.setFont(fonttotExc);
			totalExcStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalExcStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalExcStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalExcStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			totalExcStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalExcStyle.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
			totalExcStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalGraStyle = wb.createCellStyle();
			Font fonttotGra = wb.createFont();
			// font1.setFontHeight((short) 50);
			fonttotGra.setFontName("Calibri");
			fonttotGra.setColor(HSSFColor.BLACK.index);
			fonttotGra.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonttotGra.setFontHeightInPoints((short) 11);

			totalGraStyle.setFont(fonttotGra);
			totalGraStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalGraStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalGraStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalGraStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			totalGraStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalGraStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			totalGraStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalExcWORDStyle = wb.createCellStyle();
			Font fonttotWORDExc = wb.createFont();
			fonttotWORDExc.setFontName("Calibri");
			fonttotWORDExc.setColor(HSSFColor.BLACK.index);
			fonttotWORDExc.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonttotWORDExc.setFontHeightInPoints((short) 11);

			totalExcWORDStyle.setFont(fonttotWORDExc);
			totalExcWORDStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalExcWORDStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalExcWORDStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalExcWORDStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalExcWORDStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalExcWORDStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalExcWORDStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalExcWORDStyle.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
			totalExcWORDStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalGraWORDStyle = wb.createCellStyle();
			Font fonttotWORDGra = wb.createFont();
			// font1.setFontHeight((short) 50);
			fonttotWORDGra.setFontName("Calibri");
			fonttotWORDGra.setColor(HSSFColor.BLACK.index);
			fonttotWORDGra.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fonttotWORDGra.setFontHeightInPoints((short) 11);

			totalGraWORDStyle.setFont(fonttotWORDGra);
			totalGraWORDStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalGraWORDStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalGraWORDStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalGraWORDStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalGraWORDStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalGraWORDStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			totalGraWORDStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			totalGraWORDStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			totalGraWORDStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

			// Discharge Set

			XSSFCellStyle DiSstyle = wb.createCellStyle();
			DiSstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			DiSstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			DiSstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			DiSstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			DiSstyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			DiSstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			DiSstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			DiSstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			DiSstyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			DiSstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontDiS = wb.createFont();
			fontDiS.setFontHeight((short) 100);
			fontDiS.setFontName("Calibri");
			fontDiS.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontDiS.setColor(HSSFColor.BLACK.index);
			fontDiS.setFontHeightInPoints((short) 10);
			DiSstyle.setFont(fontDiS);

			XSSFCellStyle DiSTstyle = wb.createCellStyle();
			DiSTstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			DiSTstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			DiSTstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			DiSTstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			DiSTstyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			DiSTstyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			DiSTstyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			DiSTstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			DiSTstyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			DiSTstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontDiST = wb.createFont();
			fontDiST.setFontHeight((short) 100);
			fontDiST.setFontName("Calibri");
			fontDiST.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontDiST.setColor(HSSFColor.BLACK.index);
			fontDiST.setFontHeightInPoints((short) 10);
			DiSTstyle.setFont(fontDiST);

			XSSFCellStyle DiSWordstyle = wb.createCellStyle();
			DiSWordstyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			DiSWordstyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			DiSWordstyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			DiSWordstyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			DiSWordstyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			DiSWordstyle.setVerticalAlignment(XSSFCellStyle.ALIGN_CENTER);
			DiSWordstyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			DiSWordstyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			DiSWordstyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font fontWordDiS = wb.createFont();
			fontWordDiS.setFontHeight((short) 100);
			fontWordDiS.setFontName("Calibri");
			fontWordDiS.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontWordDiS.setColor(HSSFColor.BLACK.index);
			fontWordDiS.setFontHeightInPoints((short) 10);
			DiSWordstyle.setFont(fontWordDiS);
			
			if (!objBean.getSubslot().equalsIgnoreCase("BOX")) {

				List<Map<String, Object>> BeanList = provisionDAO.excessExportNew(objBean);

				error = setExcelRows(wb, BeanList, mainHeaderResultStyle, subHeaderStyle, wrapTextStyle, objBean, reeferstyle, totalStyle, excessStyle, excessCalStyle, ONBstyle,
						wrapTextStyle1, totalExcStyle, totalGraStyle, totalWordStyle, ONBWordstyle, totalExcWORDStyle, totalGraWORDStyle, totalStyleT, ONBTstyle, DiSstyle,
						DiSTstyle, DiSWordstyle);

			} else {
				
				//String[] staticPorts = { "INCOK", "INIXE" };

				XSSFSheet excelResultSheet = null;

//				for (int i = 0; i < staticPorts.length; i++) {

					List<Map<String, Object>> BeanList = provisionDAO.excessExportNew(objBean);

					excelResultSheet = wb.createSheet(objBean.getVoyage() + " - " + objBean.getPortlist().get(0).toString() + " - " + objBean.getPortlist().get(1).toString());
					excelResultSheet.setDisplayGridlines(false);
					excelResultSheet.createFreezePane(0, 8);

					error = setExcelRowsBOX(wb, BeanList, mainHeaderResultStyle, subHeaderStyle, wrapTextStyle, objBean, reeferstyle, totalStyle, excessStyle, excessCalStyle,
							ONBstyle, wrapTextStyle1, totalExcStyle, totalGraStyle, totalWordStyle, ONBWordstyle, totalExcWORDStyle, totalGraWORDStyle, totalStyleT, ONBTstyle,
							DiSstyle, DiSTstyle, DiSWordstyle, excelResultSheet);

//				}
			}

			writeExcel(wb, exportFilesPath, number);
			writeExcelForAttach(wb, objBean);
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3774", "", "Excel");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private void writeExcelForAttach(XSSFWorkbook wb, DeadFreightProvisionReportBean objBean) {
		// TODO Auto-generated method stub
		try {
			String filepath = dfPath + "/" + objBean.getVoyage() + "/DF_Excess_Report_" + objBean.getVoyage() + ".xlsx";
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {
					} else {
						fileEntry.delete();
					}
				}
			}

			provisionDAO.deleteFiles(objBean.getVoyage(), "DF_Excess_Report_" + objBean.getVoyage() + ".xlsx");

		} catch (Exception e) {
			e.printStackTrace();
		}

		String filePathGI = dfPath + "/" + objBean.getVoyage();
		String pathGI = filePathGI + "/DF_Excess_Report_" + objBean.getVoyage() + ".xlsx";
		File checkfileGI = new File(filePathGI);
		if (!checkfileGI.exists())
			checkfileGI.mkdir();
		File convFileGI = new File(pathGI);
		FileOutputStream fosGI = null;
		try {
			fosGI = new FileOutputStream(convFileGI);
			wb.write(fosGI);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		provisionDAO.insertFiles(objBean.getVoyage(), "DF_Excess_Report_" + objBean.getVoyage() + ".xlsx", pathGI);

	}

	private String setExcelRows(XSSFWorkbook wb, List<Map<String, Object>> beanList, XSSFCellStyle mainHeaderResultStyle, XSSFCellStyle subHeaderStyle, XSSFCellStyle wrapTextStyle,
			DeadFreightProvisionReportBean objBean, XSSFCellStyle reeferstyle, XSSFCellStyle totalStyle, XSSFCellStyle excessStyle, XSSFCellStyle excessCalStyle,
			XSSFCellStyle ONBstyle, XSSFCellStyle wrapTextStyle1, XSSFCellStyle totalExcStyle, XSSFCellStyle totalGraStyle, XSSFCellStyle totalWordStyle,
			XSSFCellStyle oNBWordstyle, XSSFCellStyle totalExcWORDStyle, XSSFCellStyle totalGraWORDStyle, XSSFCellStyle totalStyleT, XSSFCellStyle ONBTstyle,
			XSSFCellStyle diSstyle, XSSFCellStyle diSTstyle, XSSFCellStyle diSWordstyle) {
		// TODO Auto-generated method stub
		String voyagecheck = "";
		String cust = "";
		String pol = "";
		String polsq = "";
		String pol1 = "";
		int rowCount = 8;
		String[] pollist = null;
		String error = "";
		double billExcess = 0;
		double totamt = 0;
		double totBillExcess = 0;
		String flag = "";
		boolean Totalflag = false;
		double TeusAmt = 0;
		double TonAmt = 0;
		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 11);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));

			XSSFCellStyle my_style2T = wb.createCellStyle();
			Font font1T = wb.createFont();
			font1T.setFontName("Calibri");
			font1T.setColor(HSSFColor.BLACK.index);
			font1T.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1T.setFontHeightInPoints((short) 11);

			my_style2T.setFont(font1);
			my_style2T.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2T.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style2T.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			// font1.setFontHeight((short) 50);
			font2.setFontName("Calibri");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 11);

			my_style3.setFont(font2);
			// my_style2.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);

			XSSFSheet excelResultSheet = null;
			double m20 = 0;
			double m40 = 0;
			double m45 = 0;
			double d20 = 0;
			double r20 = 0;
			double imco20 = 0;
			double imco40 = 0;
			double imco51 = 0;
			double imco5140 = 0;
			double flexi = 0;
			double flexi4 = 0;
			double d40 = 0;
			double r40 = 0;
			double d45 = 0;
			double oog = 0;
			double loadTeus = 0;
			double loadTons = 0;
			double allocTeus = 0;
			double allocTon = 0;
			double allocRate = 0;
			double laden20 = 0;
			double laden40 = 0;
			double empty20 = 0;
			double empty40 = 0;
			double reefer20 = 0;
			double reefer40 = 0;
			double imco20tot = 0;
			double imco40tot = 0;
			double imco5120tot = 0;
			double imco5140tot = 0;
			double flexi20 = 0;
			double flexi40 = 0;
			double surcharge = 0;
			double ExcessAmt = 0;
			int refId = 0;
			double onbm20 = 0;
			double onbm40 = 0;
			double onbm45 = 0;
			double onbd20 = 0;
			double onbr20 = 0;
			double onbimco20 = 0;
			double onbimco40 = 0;
			double onbimco51 = 0;
			double onbimco5140 = 0;
			double onbflexi20 = 0;
			double onbflexi40 = 0;
			double onbd40 = 0;
			double onbr40 = 0;
			double onbd45 = 0;
			double onbloadTeus = 0;
			double onbloadTons = 0;
			double onbslot = 0;
			int polid = 0;
			double excSur = 0;
			double tempm20 = 0;
			double tempm40 = 0;
			double tempm45 = 0;
			String saildate = "";
			DeadFreightProvisionReportBean newBean = new DeadFreightProvisionReportBean();
			List<DeadFreightProvisionReportBean> newList = new ArrayList<>();

			if (!beanList.isEmpty()) {
				for (Map row : beanList) {

					if (!row.get("voyage").toString().equalsIgnoreCase("-")) {
						
						if(polid != (Integer.parseInt(row.get("pol_seq").toString()))){
							polid = (Integer.parseInt(row.get("pol_seq").toString())) - 1;
						}

						if (voyagecheck == "") {

							if (!row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString())) {
								excelResultSheet = wb.createSheet(row.get("voyage").toString());
								excelResultSheet.setDisplayGridlines(false);
								excelResultSheet.createFreezePane(0, 8);

								setExcelMainHeader(excelResultSheet, mainHeaderResultStyle, objBean, row, excessStyle, my_style3);

								setExcelSubHeader(excelResultSheet, subHeaderStyle, wrapTextStyle, row, reeferstyle, excessCalStyle, wrapTextStyle1, objBean);

								voyagecheck = row.get("voyage").toString();
								cust = row.get("customercode").toString();
								pol = row.get("pol").toString();
								polsq = row.get("pol_seq").toString();
								String lpol = "";

								lpol = provisionDAO.getPolList(objBean, row.get("voyage").toString(), row.get("customercode").toString(), row.get("sector").toString());
								pollist = lpol.split(",");

								Row rowONB = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowONB.createCell(2);
								cellTot.setCellStyle(oNBWordstyle);
								cellTot.setCellValue("ROB");

								cellTot = rowONB.createCell(3);
								cellTot.setCellStyle(ONBstyle);
								if (onbd20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd20);
									d20 = d20 + onbd20;
								}

								cellTot = rowONB.createCell(4);
								cellTot.setCellStyle(ONBstyle);
								if (onbr20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr20);
									r20 = r20 + onbr20;
								}

								cellTot = rowONB.createCell(5);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco20);
									imco20 = imco20 + onbimco20;
								}

								cellTot = rowONB.createCell(6);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco51 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco51);
									imco51 = imco51 + onbimco51;
								}

								cellTot = rowONB.createCell(7);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi20);
									flexi = flexi + onbflexi20;
								}

								cellTot = rowONB.createCell(8);
								cellTot.setCellStyle(ONBstyle);
								if (onbd40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd40);
									d40 = d40 + onbd40;
								}

								cellTot = rowONB.createCell(9);
								cellTot.setCellStyle(ONBstyle);
								if (onbr40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr40);
									r40 = r40 + onbr40;
								}

								cellTot = rowONB.createCell(10);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco40);
									imco40 = imco40 + onbimco40;
								}

								cellTot = rowONB.createCell(11);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco5140 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco5140);
									imco5140 = imco5140 + onbimco5140;
								}

								cellTot = rowONB.createCell(12);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi40);
									flexi4 = flexi4 + onbflexi40;
								}

								cellTot = rowONB.createCell(13);
								cellTot.setCellStyle(ONBstyle);
								if (onbd45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd45);
									d45 = d45 + onbd45;
								}

								cellTot = rowONB.createCell(14);
								cellTot.setCellStyle(ONBstyle);
								if (onbm20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm20);
									m20 = m20 + onbm20;
									tempm20 = onbm20;
								}

								cellTot = rowONB.createCell(15);
								cellTot.setCellStyle(ONBstyle);
								if (onbm40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm40);
									m40 = m40 + onbm40;
									tempm40 = onbm40;
								}

								cellTot = rowONB.createCell(16);
								cellTot.setCellStyle(ONBstyle);
								if (onbm45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm45);
									m45 = m45 + onbm45;
									tempm45 = onbm45;
								}

								cellTot = rowONB.createCell(17);
								cellTot.setCellStyle(ONBstyle);
								if (onbslot == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbslot);
									oog = oog + onbslot;
								}

								cellTot = rowONB.createCell(18);
								cellTot.setCellStyle(ONBstyle);
								if (onbloadTeus == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTeus);
									loadTeus = loadTeus + onbloadTeus;
								}

								cellTot = rowONB.createCell(19);
								cellTot.setCellStyle(ONBTstyle);
								if (onbloadTons == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTons);
									loadTons = loadTons + onbloadTons;
								}

								rowCount = rowCount + 1;
								refId = 0;
								onbm20 = 0;
								onbm40 = 0;
								onbm45 = 0;
								onbd20 = 0;
								onbr20 = 0;
								onbimco20 = 0;
								onbimco51 = 0;
								onbflexi20 = 0;
								onbimco40 = 0;
								onbimco5140 = 0;
								onbflexi40 = 0;
								onbd40 = 0;
								onbr40 = 0;
								onbd45 = 0;
								onbloadTeus = 0;
								onbloadTons = 0;
								onbslot = 0;
							} else {

								excelResultSheet = wb.createSheet(row.get("voyage").toString());
								excelResultSheet.setDisplayGridlines(false);
								excelResultSheet.createFreezePane(0, 8);

								setExcelMainHeader(excelResultSheet, mainHeaderResultStyle, objBean, row, excessStyle, my_style3);

								setExcelSubHeader(excelResultSheet, subHeaderStyle, wrapTextStyle, row, reeferstyle, excessCalStyle, wrapTextStyle1, objBean);

								voyagecheck = row.get("voyage").toString();
								cust = row.get("customercode").toString();
								pol = row.get("pol").toString();
								polsq = row.get("pol_seq").toString();
								String lpol = "";

								lpol = provisionDAO.getPolList(objBean, row.get("voyage").toString(), row.get("customercode").toString(), row.get("sector").toString());
								pollist = lpol.split(",");

								int countDis = 1;

								Row rowONB = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowONB.createCell(countDis++);
								cellTot.setCellStyle(diSWordstyle);
								cellTot.setCellValue(row.get("pol").toString());

								cellTot = rowONB.createCell(countDis++);
								cellTot.setCellStyle(diSWordstyle);
								cellTot.setCellValue("Discharge");

								cellTot = rowONB.createCell(countDis++);
								if (row.get("d20").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("d20").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("r20").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("r20").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("imco_20").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("imco51_20").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("flexi_20").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("d40").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("d40").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("r40").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("r40").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("imco_40").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("imco51_40").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("flexi_40").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("d45").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("d45").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("m20").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("m20").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("m40").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("m40").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("m45").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("m45").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								if (row.get("slotloss").toString().equals("0")) {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellStyle(diSstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
								}

								cellTot = rowONB.createCell(countDis++);
								cellTot.setCellStyle(diSTstyle);
								cellTot.setCellValue(Double.parseDouble(row.get("loadteus").toString()));

								cellTot = rowONB.createCell(countDis++);
								cellTot.setCellStyle(diSTstyle);
								cellTot.setCellValue(Double.parseDouble(row.get("loadtons").toString()));

								onbm20 = 0;
								onbm40 = 0;
								onbm45 = 0;
								onbd20 = 0;
								onbr20 = 0;
								onbimco20 = 0;
								onbimco51 = 0;
								onbflexi20 = 0;
								onbimco40 = 0;
								onbimco5140 = 0;
								onbflexi40 = 0;
								onbd40 = 0;
								onbr40 = 0;
								onbd45 = 0;
								onbloadTeus = 0;
								onbloadTons = 0;
								onbslot = 0;

								for (int x = 0; x < newList.size();) {
									if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
										newList.remove(x);
									} else {
										onbd20 = onbd20 + newList.get(x).getD20();
										onbr20 = onbr20 + newList.get(x).getR20();
										onbimco20 = onbimco20 + newList.get(x).getImco20();
										onbimco51 = onbimco51 + newList.get(x).getImco5120();
										onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
										onbd40 = onbd40 + newList.get(x).getD40();
										onbr40 = onbr40 + newList.get(x).getR40();
										onbimco40 = onbimco40 + newList.get(x).getImco40();
										onbimco5140 = onbimco5140 + newList.get(x).getImco514();
										onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
										onbd45 = onbd45 + newList.get(x).getD45();
										onbm20 = onbm20 + newList.get(x).getM20();
										onbm40 = onbm40 + newList.get(x).getM40();
										onbm45 = onbm45 + newList.get(x).getM45();
										onbslot = onbslot + newList.get(x).getSlotloss();
										onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
										onbloadTons = onbloadTons + newList.get(x).getLoadtons();

										x++;
									}

								}
								polid++;

								rowCount = rowCount + 1;

								rowONB = excelResultSheet.createRow((short) rowCount);

								cellTot = rowONB.createCell(2);
								cellTot.setCellStyle(oNBWordstyle);
								cellTot.setCellValue("ROB");

								cellTot = rowONB.createCell(3);
								cellTot.setCellStyle(ONBstyle);
								if (onbd20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd20);
									d20 = d20 + onbd20;
								}

								cellTot = rowONB.createCell(4);
								cellTot.setCellStyle(ONBstyle);
								if (onbr20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr20);
									r20 = r20 + onbr20;
								}

								cellTot = rowONB.createCell(5);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco20);
									imco20 = imco20 + onbimco20;
								}

								cellTot = rowONB.createCell(6);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco51 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco51);
									imco51 = imco51 + onbimco51;
								}

								cellTot = rowONB.createCell(7);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi20);
									flexi = flexi + onbflexi20;
								}

								cellTot = rowONB.createCell(8);
								cellTot.setCellStyle(ONBstyle);
								if (onbd40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd40);
									d40 = d40 + onbd40;
								}

								cellTot = rowONB.createCell(9);
								cellTot.setCellStyle(ONBstyle);
								if (onbr40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr40);
									r40 = r40 + onbr40;
								}

								cellTot = rowONB.createCell(10);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco40);
									imco40 = imco40 + onbimco40;
								}

								cellTot = rowONB.createCell(11);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco5140 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco5140);
									imco5140 = imco5140 + onbimco5140;
								}

								cellTot = rowONB.createCell(12);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi40);
									flexi4 = flexi4 + onbflexi40;
								}

								cellTot = rowONB.createCell(13);
								cellTot.setCellStyle(ONBstyle);
								if (onbd45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd45);
									d45 = d45 + onbd45;
								}

								cellTot = rowONB.createCell(14);
								cellTot.setCellStyle(ONBstyle);
								if (onbm20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm20);
									m20 = m20 + onbm20;
									tempm20 = onbm20;
								}

								cellTot = rowONB.createCell(15);
								cellTot.setCellStyle(ONBstyle);
								if (onbm40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm40);
									m40 = m40 + onbm40;
									tempm40 = onbm40;
								}

								cellTot = rowONB.createCell(16);
								cellTot.setCellStyle(ONBstyle);
								if (onbm45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm45);
									m45 = m45 + onbm45;
									tempm45 = onbm45;
								}

								cellTot = rowONB.createCell(17);
								cellTot.setCellStyle(ONBstyle);
								if (onbslot == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbslot);
									oog = oog + onbslot;
								}

								cellTot = rowONB.createCell(18);
								cellTot.setCellStyle(ONBstyle);
								if (onbloadTeus == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTeus);
									loadTeus = loadTeus + onbloadTeus;
								}

								cellTot = rowONB.createCell(19);
								cellTot.setCellStyle(ONBTstyle);
								if (onbloadTons == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTons);
									loadTons = loadTons + onbloadTons;
								}

								rowCount = rowCount + 1;
								refId = 0;
								onbm20 = 0;
								onbm40 = 0;
								onbm45 = 0;
								onbd20 = 0;
								onbr20 = 0;
								onbimco20 = 0;
								onbimco51 = 0;
								onbflexi20 = 0;
								onbimco40 = 0;
								onbimco5140 = 0;
								onbflexi40 = 0;
								onbd40 = 0;
								onbr40 = 0;
								onbd45 = 0;
								onbloadTeus = 0;
								onbloadTons = 0;
								onbslot = 0;
								// First port discharge, next index has it
								// loading either with values or zeros, so
								// handled with continue in order to escape from
								// the current row print.
								continue;
							}
						}

						int count = 0;

						if (pol.equalsIgnoreCase(row.get("pol").toString()) && polsq.equalsIgnoreCase(row.get("pol_seq").toString())
								&& !row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString())) {

							newBean = new DeadFreightProvisionReportBean();

							Row row0 = excelResultSheet.createRow((short) rowCount);
							if (refId == 0) {
								refId = rowCount;
							}
							Cell cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue(row.get("sailingdt").toString());
							saildate = row.get("sailingdt").toString();

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue(row.get("pol").toString());

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue(row.get("pod").toString());
							newBean.setPod(Integer.parseInt(row.get("pod_seq").toString()) + "-" + row.get("pod").toString());

							cell = row0.createCell(count++);
							if (row.get("d20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("d20").toString()));
								d20 = d20 + Double.parseDouble(row.get("d20").toString());
								newBean.setD20(Double.parseDouble(row.get("d20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbd20 = onbd20 +
								// Double.parseDouble(row.get("d20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("r20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("r20").toString()));
								r20 = r20 + Double.parseDouble(row.get("r20").toString());
								newBean.setR20(Double.parseDouble(row.get("r20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbr20 = onbr20 +
								// Double.parseDouble(row.get("r20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("imco_20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
								imco20 = imco20 + Double.parseDouble(row.get("imco_20").toString());
								newBean.setImco20(Double.parseDouble(row.get("imco_20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbimco20 = onbimco20 +
								// Double.parseDouble(row.get("imco_20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("imco51_20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
								imco51 = imco51 + Double.parseDouble(row.get("imco51_20").toString());
								newBean.setImco5120(Double.parseDouble(row.get("imco51_20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbimco51 = onbimco51 +
								// Double.parseDouble(row.get("imco51_20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("flexi_20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
								flexi = flexi + Double.parseDouble(row.get("flexi_20").toString());
								newBean.setFlexi20(Double.parseDouble(row.get("flexi_20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbflexi20 = onbflexi20 +
								// Double.parseDouble(row.get("flexi_20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("d40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("d40").toString()));
								d40 = d40 + Double.parseDouble(row.get("d40").toString());
								newBean.setD40(Double.parseDouble(row.get("d40").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbd40 = onbd40 +
								// Double.parseDouble(row.get("d40").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("r40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("r40").toString()));
								r40 = r40 + Double.parseDouble(row.get("r40").toString());
								newBean.setR40(Double.parseDouble(row.get("r40").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbr40 = onbr40 +
								// Double.parseDouble(row.get("r40").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("imco_40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
								imco40 = imco40 + Double.parseDouble(row.get("imco_40").toString());
								newBean.setImco40(Double.parseDouble(row.get("imco_40").toString()));
							}

							cell = row0.createCell(count++);
							if (row.get("imco51_40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
								imco5140 = imco5140 + Double.parseDouble(row.get("imco51_40").toString());
								newBean.setImco514(Double.parseDouble(row.get("imco51_40").toString()));
							}

							cell = row0.createCell(count++);
							if (row.get("flexi_40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
								flexi4 = flexi4 + Double.parseDouble(row.get("flexi_40").toString());
								newBean.setFlexi40(Double.parseDouble(row.get("flexi_40").toString()));
							}

							cell = row0.createCell(count++);
							if (row.get("d45").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("d45").toString()));
								d45 = d45 + Double.parseDouble(row.get("d45").toString());
								newBean.setD45(Double.parseDouble(row.get("d45").toString()));
							}

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("totladen").toString()));
							// ladenTotal = ladenTotal +
							// Double.parseDouble(row.get("totladen").toString());
							// newBean.setTotladen(Double.parseDouble(row.get("totladen").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbladenTotal = onbladenTotal +
							// Double.parseDouble(row.get("totladen").toString());
							// }

							cell = row0.createCell(count++);
							if (row.get("m20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("m20").toString()));
								m20 = m20 + Double.parseDouble(row.get("m20").toString());
								newBean.setM20(Double.parseDouble(row.get("m20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbm20 = onbm20 +
								// Double.parseDouble(row.get("m20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("m40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("m40").toString()));
								m40 = m40 + Double.parseDouble(row.get("m40").toString());
								newBean.setM40(Double.parseDouble(row.get("m40").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbm40 = onbm40 +
								// Double.parseDouble(row.get("m40").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("m45").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("m45").toString()));
								m45 = m45 + Double.parseDouble(row.get("m45").toString());
								newBean.setM45(Double.parseDouble(row.get("m45").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbm45 = onbm45 +
								// Double.parseDouble(row.get("m45").toString());
								// }
							}

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("totempty").toString()));
							// emptTotal = emptTotal +
							// Double.parseDouble(row.get("totempty").toString());
							// newBean.setEmpttot(Double.parseDouble(row.get("totempty").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbemptTotal = onbemptTotal +
							// Double.parseDouble(row.get("totempty").toString());
							// }

							cell = row0.createCell(count++);
							if (row.get("slotloss").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
								oog = oog + (Double.parseDouble(row.get("slotloss").toString()));
								newBean.setSlotloss(Double.parseDouble(row.get("slotloss").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbslot = onbslot +
								// Double.parseDouble(row.get("slotloss").toString());
								// }
							}

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Double.parseDouble(row.get("loadteus").toString()));
							loadTeus = loadTeus + Double.parseDouble(row.get("loadteus").toString());
							newBean.setLoadteus(Double.parseDouble(row.get("loadteus").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbloadTeus = onbloadTeus +
							// Double.parseDouble(row.get("loadteus").toString());
							// }

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2T);
							cell.setCellValue(Double.parseDouble(row.get("loadtons").toString()));
							loadTons = loadTons + Double.parseDouble(row.get("loadtons").toString());
							newBean.setLoadtons(Double.parseDouble(row.get("loadtons").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbloadTons = onbloadTons +
							// Double.parseDouble(row.get("loadtons").toString());
							// }

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("df_teus").toString()));
							//
							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							//// double dfTeus =
							// Double.parseDouble(row.get("df_teus").toString());
							//// double dfRate =
							// Double.parseDouble(row.get("dfrate").toString());
							// cell.setCellValue(Double.parseDouble(row.get("dfweight").toString()));
							// cell.setCellValue(dfTeus * dfRate);

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("dfrate").toString()));

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// laden 20
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// laden 40
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// Empty 20
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// Empty 40
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// Reefer 20
							cell = row0.createCell(count++);
							if (row.get("reefer20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("reefer20").toString()));
								reefer20 = reefer20 + Double.parseDouble(row.get("reefer20").toString());
							}

							// Reefer 40
							cell = row0.createCell(count++);
							if (row.get("reefer40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("reefer40").toString()));
								reefer40 = reefer40 + Double.parseDouble(row.get("reefer40").toString());
							}

							// Imco 20
							cell = row0.createCell(count++);
							if (row.get("imco20") != null) {
								if (row.get("imco20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
									imco20tot = imco20tot + Double.parseDouble(row.get("imco20").toString());
								}
							} else {
								cell.setCellValue("0");
							}

							// cell = row0.createCell(count++);
							// if(row.get("imco20").toString().equals("0")) {
							// cell.setCellStyle(my_style3);
							// cell.setCellValue("-");
							// }else {
							// cell.setCellStyle(my_style2T);
							// cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
							// imco20tot = imco20tot +
							// Double.parseDouble(row.get("imco20").toString());
							// }

							// Imco 40
							cell = row0.createCell(count++);
							if (row.get("imco40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("imco40").toString()));
								imco40tot = imco40tot + Double.parseDouble(row.get("imco40").toString());
							}

							// Imco5.1 20
							cell = row0.createCell(count++);
							if (row.get("imco5120").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("imco5120").toString()));
								imco5120tot = imco5120tot + Double.parseDouble(row.get("imco5120").toString());
							}

							// Imco5.1 40
							cell = row0.createCell(count++);
							if (row.get("imco5140").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("imco5140").toString()));
								imco5140tot = imco5140tot + Double.parseDouble(row.get("imco5140").toString());
							}

							// Flexi 20
							cell = row0.createCell(count++);
							if (row.get("flexi20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("flexi20").toString()));
								flexi20 = flexi20 + Double.parseDouble(row.get("flexi20").toString());
							}

							// Flexi 40
							cell = row0.createCell(count++);
							if (row.get("flexi40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("flexi40").toString()));
								flexi40 = flexi40 + Double.parseDouble(row.get("flexi40").toString());
							}

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2T);
							cell.setCellValue(((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
									+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
									+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
									+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
									+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
									+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
									+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
									+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString()))));

							excSur = excSur + ((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
									+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
									+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
									+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
									+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
									+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
									+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
									+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString())));

							rowCount = rowCount + 1;

							// if(objBean.getBasedOn().equalsIgnoreCase("MARSALINER"))
							// {
							// allocTeus =
							// Double.parseDouble(row.get("gfs_teus").toString());
							// }else {
							// allocTeus =
							// Double.parseDouble(row.get("partners_teus").toString());
							// }
							allocTeus = Double.parseDouble(row.get("df_teus").toString());
							allocTon = Double.parseDouble(row.get("dfweight").toString());
							if (!row.get("ptr_teus").toString().equalsIgnoreCase("0")) {
								allocRate = Double.parseDouble(row.get("ptr_teus").toString());
							}
							laden20 = Double.parseDouble(row.get("d20rate").toString());
							laden40 = Double.parseDouble(row.get("d40rate").toString());
							empty20 = Double.parseDouble(row.get("m20rate").toString());
							empty40 = Double.parseDouble(row.get("m40rate").toString());

							newList.add(newBean);

						} else {
							// Total set
							count = 2;

							if (flag.isEmpty() && Integer.parseInt(row.get("pol_seq").toString()) != 1) {

								if (refId == rowCount - 1) {

								} else {
									excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 0, 0));
									excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 1, 1));
								}

								Row rowTotal = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalWordStyle);
								cellTot.setCellValue("Total");

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(d20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(r20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco51);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(flexi);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(d40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(r40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco5140);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(flexi4);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(d45);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(m20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(m40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(m45);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(oog);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(loadTeus);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellValue(loadTons);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(allocTeus);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellValue(allocRate);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellFormula("U" + (rowCount + 1) + "*" + "V" + (rowCount + 1));

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellFormula("IF((S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")<=0,0," + "S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")");

								// Get the formula evaluator
								FormulaEvaluator evaluatorT = wb.getCreationHelper().createFormulaEvaluator();
								CellValue cellValueT = evaluatorT.evaluate(cellTot);
								TeusAmt = cellValueT.getNumberValue();

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellFormula("IF((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")<=0,0,ROUND((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1)
										+ ")/" + allocRate + ",0))");

								// Get the formula evaluator
								FormulaEvaluator evaluatorTO = wb.getCreationHelper().createFormulaEvaluator();
								CellValue cellValueTO = evaluatorTO.evaluate(cellTot);
								TonAmt = cellValueTO.getNumberValue();

								// cellTot = rowTotal.createCell(count++);
								// cellTot.setCellStyle(totalStyle);
								// cellTot.setCellValue(allocRate);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellFormula("MAX(X" + (rowCount + 1) + ":Y" + (rowCount + 1) + ")");

								// Get the formula evaluator
								FormulaEvaluator evaluatortot = wb.getCreationHelper().createFormulaEvaluator();
								CellValue cellValuetot = evaluatortot.evaluate(cellTot);
								billExcess = billExcess + cellValuetot.getNumberValue();

								// laden 20
								Cell cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(laden20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// laden 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(laden40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Empty 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(empty20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Empty 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(empty40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Reefer 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(reefer20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Reefer 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(reefer40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco20tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco40tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco5.1 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco5120tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco5.1 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco5140tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Flexi 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(flexi20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Flexi 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(flexi40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								if (TonAmt > TeusAmt) {
									cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
								} else {
									if (((tempm20 == m20 && m20 != 0) || (tempm40 == m40 && m40 != 0) || (tempm45 == m45 && m45 != 0)) || (m20 != 0 || m40 != 0 || m45 != 0)) {
//										if (billExcess < m20 && (m40 == 0 && m45 == 0)) {
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//										} else if (billExcess < m40 && (m20 == 0)) {
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//										} else if (TonAmt==0 && TeusAmt > 0 ){
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//										}else {
//											cellTot.setCellFormula("IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O" + (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2"
//													+ " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1) + "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+((("
//													+ "P" + (rowCount + 1) + ")+(" + "Q" + (rowCount + 1) + "))*" + "AD" + (rowCount + 1) + ")),0)");
											
											cellTot.setCellFormula("IF((O" + (rowCount + 1) + "+(P" + (rowCount + 1) + "*2) + (Q" + (rowCount + 1) + "*2) > Z" + (rowCount + 1) + "),Z"
													+ (rowCount + 1) + " * AC" + (rowCount + 1) + ",IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O"
													+ (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2" + " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1)
													+ "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+(((" + "P" + (rowCount + 1) + "*2)+(" + "Q" + (rowCount + 1) + "*2))*"
													+ "AD" + (rowCount + 1) + ")),0))");
//										}
									} else {
										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
									}
								}

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellValue(excSur);
								surcharge = surcharge + excSur;

							}

							if (row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString()) || row.get("pod").toString().equalsIgnoreCase("-")) {

								if (row.get("flag").toString().equalsIgnoreCase("dish1")) {

									rowCount = rowCount + 2;

									m20 = 0;
									m40 = 0;
									m45 = 0;
									d20 = 0;
									r20 = 0;
									imco20 = 0;
									imco40 = 0;
									imco51 = 0;
									imco5140 = 0;
									flexi = 0;
									flexi4 = 0;
									d40 = 0;
									r40 = 0;
									d45 = 0;
									oog = 0;
									loadTeus = 0;
									loadTons = 0;
									allocTeus = 0;
									allocTon = 0;
									laden20 = 0;
									laden40 = 0;
									empty20 = 0;
									empty40 = 0;
									reefer20 = 0;
									reefer40 = 0;
									imco20tot = 0;
									imco40tot = 0;
									imco5120tot = 0;
									imco5140tot = 0;
									flexi20 = 0;
									flexi40 = 0;
									excSur = 0;
									tempm20 = 0;
									tempm40 = 0;
									tempm45 = 0;
									TeusAmt = 0;
									TonAmt = 0;

									onbm20 = 0;
									onbm40 = 0;
									onbm45 = 0;
									onbd20 = 0;
									onbr20 = 0;
									onbimco20 = 0;
									onbimco51 = 0;
									onbflexi20 = 0;
									onbimco40 = 0;
									onbimco5140 = 0;
									onbflexi40 = 0;
									onbd40 = 0;
									onbr40 = 0;
									onbd45 = 0;
									onbloadTeus = 0;
									onbloadTons = 0;
									onbslot = 0;

									if (!pol1.equalsIgnoreCase(row.get("pol").toString())) {

										for (int x = 0; x < newList.size();) {
											if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
												newList.remove(x);
											} else {
												onbd20 = onbd20 + newList.get(x).getD20();
												onbr20 = onbr20 + newList.get(x).getR20();
												onbimco20 = onbimco20 + newList.get(x).getImco20();
												onbimco51 = onbimco51 + newList.get(x).getImco5120();
												onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
												onbd40 = onbd40 + newList.get(x).getD40();
												onbr40 = onbr40 + newList.get(x).getR40();
												onbimco40 = onbimco40 + newList.get(x).getImco40();
												onbimco5140 = onbimco5140 + newList.get(x).getImco514();
												onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
												onbd45 = onbd45 + newList.get(x).getD45();
												onbm20 = onbm20 + newList.get(x).getM20();
												onbm40 = onbm40 + newList.get(x).getM40();
												onbm45 = onbm45 + newList.get(x).getM45();
												onbslot = onbslot + newList.get(x).getSlotloss();
												onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
												onbloadTons = onbloadTons + newList.get(x).getLoadtons();

												x++;
											}

										}

										polid++;

									} else {

										for (int x = 0; x < newList.size();) {
											
											if(!pollist[polid-1].equalsIgnoreCase((Integer.parseInt(row.get("pol_seq").toString()))+"-"+row.get("pol").toString())){

											if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
												newList.remove(x);
											} else {
												onbd20 = onbd20 + newList.get(x).getD20();
												onbr20 = onbr20 + newList.get(x).getR20();
												onbimco20 = onbimco20 + newList.get(x).getImco20();
												onbimco51 = onbimco51 + newList.get(x).getImco5120();
												onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
												onbd40 = onbd40 + newList.get(x).getD40();
												onbr40 = onbr40 + newList.get(x).getR40();
												onbimco40 = onbimco40 + newList.get(x).getImco40();
												onbimco5140 = onbimco5140 + newList.get(x).getImco514();
												onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
												onbd45 = onbd45 + newList.get(x).getD45();
												onbm20 = onbm20 + newList.get(x).getM20();
												onbm40 = onbm40 + newList.get(x).getM40();
												onbm45 = onbm45 + newList.get(x).getM45();
												onbslot = onbslot + newList.get(x).getSlotloss();
												onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
												onbloadTons = onbloadTons + newList.get(x).getLoadtons();

												x++;
											}
											}else {
												onbd20 = onbd20 + newList.get(x).getD20();
												onbr20 = onbr20 + newList.get(x).getR20();
												onbimco20 = onbimco20 + newList.get(x).getImco20();
												onbimco51 = onbimco51 + newList.get(x).getImco5120();
												onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
												onbd40 = onbd40 + newList.get(x).getD40();
												onbr40 = onbr40 + newList.get(x).getR40();
												onbimco40 = onbimco40 + newList.get(x).getImco40();
												onbimco5140 = onbimco5140 + newList.get(x).getImco514();
												onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
												onbd45 = onbd45 + newList.get(x).getD45();
												onbm20 = onbm20 + newList.get(x).getM20();
												onbm40 = onbm40 + newList.get(x).getM40();
												onbm45 = onbm45 + newList.get(x).getM45();
												onbslot = onbslot + newList.get(x).getSlotloss();
												onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
												onbloadTons = onbloadTons + newList.get(x).getLoadtons();

												x++;
											}

										}
									}

									Row rowONB = excelResultSheet.createRow((short) rowCount);

									Cell cellTot = rowONB.createCell(2);
									cellTot.setCellStyle(oNBWordstyle);
									cellTot.setCellValue("ROB");

									cellTot = rowONB.createCell(3);
									cellTot.setCellStyle(ONBstyle);
									if (onbd20 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbd20);
										d20 = d20 + onbd20;
									}

									cellTot = rowONB.createCell(4);
									cellTot.setCellStyle(ONBstyle);
									if (onbr20 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbr20);
										r20 = r20 + onbr20;
									}

									cellTot = rowONB.createCell(5);
									cellTot.setCellStyle(ONBstyle);
									if (onbimco20 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbimco20);
										imco20 = imco20 + onbimco20;
									}

									cellTot = rowONB.createCell(6);
									cellTot.setCellStyle(ONBstyle);
									if (onbimco51 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbimco51);
										imco51 = imco51 + onbimco51;
									}

									cellTot = rowONB.createCell(7);
									cellTot.setCellStyle(ONBstyle);
									if (onbflexi20 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbflexi20);
										flexi = flexi + onbflexi20;
									}

									cellTot = rowONB.createCell(8);
									cellTot.setCellStyle(ONBstyle);
									if (onbd40 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbd40);
										d40 = d40 + onbd40;
									}

									cellTot = rowONB.createCell(9);
									cellTot.setCellStyle(ONBstyle);
									if (onbr40 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbr40);
										r40 = r40 + onbr40;
									}

									cellTot = rowONB.createCell(10);
									cellTot.setCellStyle(ONBstyle);
									if (onbimco40 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbimco40);
										imco40 = imco40 + onbimco40;
									}

									cellTot = rowONB.createCell(11);
									cellTot.setCellStyle(ONBstyle);
									if (onbimco5140 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbimco5140);
										imco5140 = imco5140 + onbimco5140;
									}

									cellTot = rowONB.createCell(12);
									cellTot.setCellStyle(ONBstyle);
									if (onbflexi40 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbflexi40);
										flexi4 = flexi4 + onbflexi40;
									}

									cellTot = rowONB.createCell(13);
									cellTot.setCellStyle(ONBstyle);
									if (onbd45 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbd45);
										d45 = d45 + onbd45;
									}

									cellTot = rowONB.createCell(14);
									cellTot.setCellStyle(ONBstyle);
									if (onbm20 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbm20);
										m20 = m20 + onbm20;
										tempm20 = onbm20;
									}

									cellTot = rowONB.createCell(15);
									cellTot.setCellStyle(ONBstyle);
									if (onbm40 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbm40);
										m40 = m40 + onbm40;
										tempm40 = onbm40;
									}

									cellTot = rowONB.createCell(16);
									cellTot.setCellStyle(ONBstyle);
									if (onbm45 == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbm45);
										m45 = m45 + onbm45;
										tempm45 = onbm45;
									}

									cellTot = rowONB.createCell(17);
									cellTot.setCellStyle(ONBstyle);
									if (onbslot == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbslot);
										oog = oog + onbslot;
									}

									cellTot = rowONB.createCell(18);
									cellTot.setCellStyle(ONBstyle);
									if (onbloadTeus == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbloadTeus);
										loadTeus = loadTeus + onbloadTeus;
									}

									cellTot = rowONB.createCell(19);
									cellTot.setCellStyle(ONBTstyle);
									if (onbloadTons == 0) {
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellValue(onbloadTons);
										loadTons = loadTons + onbloadTons;
									}

									count = 0;
									rowCount = rowCount + 1;
									refId = 0;
									onbm20 = 0;
									onbm40 = 0;
									onbm45 = 0;
									onbd20 = 0;
									onbr20 = 0;
									onbimco20 = 0;
									onbimco51 = 0;
									onbflexi20 = 0;
									onbimco40 = 0;
									onbimco5140 = 0;
									onbflexi40 = 0;
									onbd40 = 0;
									onbr40 = 0;
									onbd45 = 0;
									onbloadTeus = 0;
									onbloadTons = 0;
									onbslot = 0;

									newBean = new DeadFreightProvisionReportBean();
									Row row0 = excelResultSheet.createRow((short) rowCount);
									if (refId == 0) {
										refId = rowCount;
									}

									Cell cell = row0.createCell(count++);
									cell.setCellStyle(my_style3);
									cell.setCellValue(row.get("sailingdt").toString());
									saildate = row.get("sailingdt").toString();

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style3);
									cell.setCellValue(row.get("pol").toString());

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style3);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									// laden 20
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									// laden 40
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									// Empty 20
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									// Empty 40
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									// Reefer 20
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Reefer 40
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Imco 20
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Imco 40
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Imco5.1 20
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Imco5.1 40
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Flexi 20
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									// Flexi 40
									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue("");

									cell = row0.createCell(count++);
									cell.setCellStyle(my_style2);
									cell.setCellValue(0);

									excSur = excSur + ((Double.parseDouble(row.get("r20").toString()) * Double.parseDouble(row.get("reefer20").toString()))
											+ (Double.parseDouble(row.get("r20").toString()) * Double.parseDouble(row.get("reefer40").toString()))
											+ (Double.parseDouble(row.get("imco_20").toString()) * Double.parseDouble(row.get("imco20").toString()))
											+ (Double.parseDouble(row.get("imco_40").toString()) * Double.parseDouble(row.get("imco40").toString()))
											+ (Double.parseDouble(row.get("imco51_20").toString()) * Double.parseDouble(row.get("imco5120").toString()))
											+ (Double.parseDouble(row.get("imco51_40").toString()) * Double.parseDouble(row.get("imco5140").toString()))
											+ (Double.parseDouble(row.get("flexi_20").toString()) * Double.parseDouble(row.get("flexi20").toString()))
											+ (Double.parseDouble(row.get("flexi_40").toString()) * Double.parseDouble(row.get("flexi40").toString())));

									rowCount = rowCount + 1;

									allocTeus = Double.parseDouble(row.get("df_teus").toString());
									allocTon = Double.parseDouble(row.get("dfweight").toString());

									if (!row.get("ptr_teus").toString().equalsIgnoreCase("0")) {
										allocRate = Double.parseDouble(row.get("ptr_teus").toString());
									}

									laden20 = Double.parseDouble(row.get("d20rate").toString());
									laden40 = Double.parseDouble(row.get("d40rate").toString());
									empty20 = Double.parseDouble(row.get("m20rate").toString());
									empty40 = Double.parseDouble(row.get("m40rate").toString());
									flexi40 = Double.parseDouble(row.get("flexi40").toString());
									flexi20 = Double.parseDouble(row.get("flexi20").toString());
									imco5140tot = Double.parseDouble(row.get("imco5140").toString());
									imco5120tot = Double.parseDouble(row.get("imco5120").toString());
									imco40tot = Double.parseDouble(row.get("imco40").toString());
									imco20tot = Double.parseDouble(row.get("imco20").toString());
									reefer40 = Double.parseDouble(row.get("reefer40").toString());
									reefer20 = Double.parseDouble(row.get("reefer20").toString());

									if (refId == rowCount - 1) {

									} else {
										excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 0, 0));
										excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 1, 1));
									}

									count = 2;

									Row rowTotal = excelResultSheet.createRow((short) rowCount);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalWordStyle);
									cellTot.setCellValue("Total");

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(d20);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(r20);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(imco20);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(imco51);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(flexi);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(d40);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(r40);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(imco40);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(imco5140);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(flexi4);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(d45);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(m20);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(m40);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(m45);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(oog);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(loadTeus);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									cellTot.setCellValue(loadTons);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellValue(allocTeus);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									cellTot.setCellValue(allocRate);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									cellTot.setCellFormula("U" + (rowCount + 1) + "*" + "V" + (rowCount + 1));

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyle);
									cellTot.setCellFormula(
											"IF((S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")<=0,0," + "S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")");

									// Get the formula evaluator
									FormulaEvaluator evaluatorT = wb.getCreationHelper().createFormulaEvaluator();
									CellValue cellValueT = evaluatorT.evaluate(cellTot);
									TeusAmt = cellValueT.getNumberValue();

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									cellTot.setCellFormula("IF((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")<=0,0,ROUND((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1)
											+ ")/" + allocRate + ",0))");

									// Get the formula evaluator
									FormulaEvaluator evaluatorTO = wb.getCreationHelper().createFormulaEvaluator();
									CellValue cellValueTO = evaluatorTO.evaluate(cellTot);
									TonAmt = cellValueTO.getNumberValue();

									// cellTot = rowTotal.createCell(count++);
									// cellTot.setCellStyle(totalStyle);
									// cellTot.setCellValue(allocRate);

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									cellTot.setCellFormula("MAX(X" + (rowCount + 1) + ":Y" + (rowCount + 1) + ")");

									// Get the formula evaluator
									FormulaEvaluator evaluatortot = wb.getCreationHelper().createFormulaEvaluator();
									CellValue cellValuetot = evaluatortot.evaluate(cellTot);
									billExcess = billExcess + cellValuetot.getNumberValue();

									// laden 20
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(laden20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// laden 40
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(laden40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Empty 20
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(empty20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Empty 40
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(empty40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Reefer 20
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(reefer20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Reefer 40
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(reefer40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Imco 20
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(imco20tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Imco 40
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(imco40tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Imco5.1 20
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(imco5120tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Imco5.1 40
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(imco5140tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Flexi 20
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(flexi20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									// Flexi 40
									cell = rowTotal.createCell(count++);
									cell.setCellStyle(totalStyleT);
									cell.setCellValue(flexi40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									if (TonAmt > TeusAmt) {
										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
									} else {
										if (((tempm20 == m20 && m20 != 0) || (tempm40 == m40 && m40 != 0) || (tempm45 == m45 && m45 != 0)) || (m20 != 0 || m40 != 0 || m45 != 0)) {
//											if (billExcess < m20 && (m40 == 0 && m45 == 0)) {
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//										} else if (billExcess < m40 && (m20 == 0)) {
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//										} else if (TonAmt==0 && TeusAmt > 0 ){
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//										}else {
//											cellTot.setCellFormula("IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O" + (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2"
//													+ " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1) + "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+((("
//													+ "P" + (rowCount + 1) + ")+(" + "Q" + (rowCount + 1) + "))*" + "AD" + (rowCount + 1) + ")),0)");
											
											cellTot.setCellFormula("IF((O" + (rowCount + 1) + "+(P" + (rowCount + 1) + "*2) + (Q" + (rowCount + 1) + "*2) > Z" + (rowCount + 1) + "),Z"
													+ (rowCount + 1) + " * AC" + (rowCount + 1) + ",IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O"
													+ (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2" + " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1)
													+ "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+(((" + "P" + (rowCount + 1) + "*2)+(" + "Q" + (rowCount + 1) + "*2))*"
													+ "AD" + (rowCount + 1) + ")),0))");
//										}
										} else {
											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
										}
									}

									cellTot = rowTotal.createCell(count++);
									cellTot.setCellStyle(totalStyleT);
									cellTot.setCellValue(excSur);
									surcharge = surcharge + excSur;

									flag = "N";
									Totalflag = true;
									saildate = row.get("sailingdt").toString();

								} else {

									// Current voyage Discharge Set
									if (Integer.parseInt(row.get("pol_seq").toString()) != 1) {
										rowCount = rowCount + 1;
										flag = "N";
										saildate = row.get("sailingdt").toString();
									}

									int countDis = 1;

									Row rowONB = excelResultSheet.createRow((short) rowCount);

									Cell cellTot = rowONB.createCell(countDis++);
									cellTot.setCellStyle(diSWordstyle);
									cellTot.setCellValue(row.get("pol").toString());

									cellTot = rowONB.createCell(countDis++);
									cellTot.setCellStyle(diSWordstyle);
									cellTot.setCellValue("Discharge");

									cellTot = rowONB.createCell(countDis++);
									if (row.get("d20").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("d20").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("r20").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("r20").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("imco_20").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("imco51_20").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("flexi_20").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("d40").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("d40").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("r40").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("r40").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("imco_40").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("imco51_40").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("flexi_40").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("d45").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("d45").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("m20").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("m20").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("m40").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("m40").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("m45").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("m45").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									if (row.get("slotloss").toString().equals("0")) {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue("-");
									} else {
										cellTot.setCellStyle(diSstyle);
										cellTot.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
									}

									cellTot = rowONB.createCell(countDis++);
									cellTot.setCellStyle(diSTstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("loadteus").toString()));

									cellTot = rowONB.createCell(countDis++);
									cellTot.setCellStyle(diSTstyle);
									cellTot.setCellValue(Double.parseDouble(row.get("loadtons").toString()));

									if (Integer.parseInt(row.get("pol_seq").toString()) == 1) {
										rowCount = rowCount + 1;

										m20 = 0;
										m40 = 0;
										m45 = 0;
										d20 = 0;
										r20 = 0;
										imco20 = 0;
										imco40 = 0;
										imco51 = 0;
										imco5140 = 0;
										flexi = 0;
										flexi4 = 0;
										d40 = 0;
										r40 = 0;
										d45 = 0;
										oog = 0;
										loadTeus = 0;
										loadTons = 0;
										allocTeus = 0;
										allocTon = 0;
										laden20 = 0;
										laden40 = 0;
										empty20 = 0;
										empty40 = 0;
										reefer20 = 0;
										reefer40 = 0;
										imco20tot = 0;
										imco40tot = 0;
										imco5120tot = 0;
										imco5140tot = 0;
										flexi20 = 0;
										flexi40 = 0;
										excSur = 0;
										tempm20 = 0;
										tempm40 = 0;
										tempm45 = 0;
										TeusAmt = 0;
										TonAmt = 0;

									}

									for (int x = 0; x < newList.size();) {
										if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
											newList.remove(x);
										} else {
											x++;
										}
									}

									polid++;
									pol1 = row.get("pol").toString();

								}

							} else {

								rowCount = rowCount + 2;

								m20 = 0;
								m40 = 0;
								m45 = 0;
								d20 = 0;
								r20 = 0;
								imco20 = 0;
								imco40 = 0;
								imco51 = 0;
								imco5140 = 0;
								flexi = 0;
								flexi4 = 0;
								d40 = 0;
								r40 = 0;
								d45 = 0;
								oog = 0;
								loadTeus = 0;
								loadTons = 0;
								allocTeus = 0;
								allocTon = 0;
								laden20 = 0;
								laden40 = 0;
								empty20 = 0;
								empty40 = 0;
								reefer20 = 0;
								reefer40 = 0;
								imco20tot = 0;
								imco40tot = 0;
								imco5120tot = 0;
								imco5140tot = 0;
								flexi20 = 0;
								flexi40 = 0;
								excSur = 0;
								tempm20 = 0;
								tempm40 = 0;
								tempm45 = 0;
								TeusAmt = 0;
								TonAmt = 0;

								if (!pol1.equalsIgnoreCase(row.get("pol").toString())) {
									
								for (int x = 0; x < newList.size();) {
									if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
										newList.remove(x);
									} else {
										onbd20 = onbd20 + newList.get(x).getD20();
										onbr20 = onbr20 + newList.get(x).getR20();
										onbimco20 = onbimco20 + newList.get(x).getImco20();
										onbimco51 = onbimco51 + newList.get(x).getImco5120();
										onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
										onbd40 = onbd40 + newList.get(x).getD40();
										onbr40 = onbr40 + newList.get(x).getR40();
										onbimco40 = onbimco40 + newList.get(x).getImco40();
										onbimco5140 = onbimco5140 + newList.get(x).getImco514();
										onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
										onbd45 = onbd45 + newList.get(x).getD45();
										onbm20 = onbm20 + newList.get(x).getM20();
										onbm40 = onbm40 + newList.get(x).getM40();
										onbm45 = onbm45 + newList.get(x).getM45();
										onbslot = onbslot + newList.get(x).getSlotloss();
										onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
										onbloadTons = onbloadTons + newList.get(x).getLoadtons();

										x++;
									}

								}
								
									polid++;
								} else {
									
									for (int x = 0; x < newList.size();) {
										
										if(!pollist[polid-1].equalsIgnoreCase((Integer.parseInt(row.get("pol_seq").toString()))+"-"+row.get("pol").toString())){

										if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
											newList.remove(x);
										} else {
											onbd20 = onbd20 + newList.get(x).getD20();
											onbr20 = onbr20 + newList.get(x).getR20();
											onbimco20 = onbimco20 + newList.get(x).getImco20();
											onbimco51 = onbimco51 + newList.get(x).getImco5120();
											onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
											onbd40 = onbd40 + newList.get(x).getD40();
											onbr40 = onbr40 + newList.get(x).getR40();
											onbimco40 = onbimco40 + newList.get(x).getImco40();
											onbimco5140 = onbimco5140 + newList.get(x).getImco514();
											onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
											onbd45 = onbd45 + newList.get(x).getD45();
											onbm20 = onbm20 + newList.get(x).getM20();
											onbm40 = onbm40 + newList.get(x).getM40();
											onbm45 = onbm45 + newList.get(x).getM45();
											onbslot = onbslot + newList.get(x).getSlotloss();
											onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
											onbloadTons = onbloadTons + newList.get(x).getLoadtons();

											x++;
										}
										}else {
											onbd20 = onbd20 + newList.get(x).getD20();
											onbr20 = onbr20 + newList.get(x).getR20();
											onbimco20 = onbimco20 + newList.get(x).getImco20();
											onbimco51 = onbimco51 + newList.get(x).getImco5120();
											onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
											onbd40 = onbd40 + newList.get(x).getD40();
											onbr40 = onbr40 + newList.get(x).getR40();
											onbimco40 = onbimco40 + newList.get(x).getImco40();
											onbimco5140 = onbimco5140 + newList.get(x).getImco514();
											onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
											onbd45 = onbd45 + newList.get(x).getD45();
											onbm20 = onbm20 + newList.get(x).getM20();
											onbm40 = onbm40 + newList.get(x).getM40();
											onbm45 = onbm45 + newList.get(x).getM45();
											onbslot = onbslot + newList.get(x).getSlotloss();
											onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
											onbloadTons = onbloadTons + newList.get(x).getLoadtons();

											x++;
										}

									}
									
								}

								Row rowONB = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowONB.createCell(2);
								cellTot.setCellStyle(oNBWordstyle);
								cellTot.setCellValue("ROB");

								cellTot = rowONB.createCell(3);
								cellTot.setCellStyle(ONBstyle);
								if (onbd20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd20);
									d20 = d20 + onbd20;
								}

								cellTot = rowONB.createCell(4);
								cellTot.setCellStyle(ONBstyle);
								if (onbr20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr20);
									r20 = r20 + onbr20;
								}

								cellTot = rowONB.createCell(5);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco20);
									imco20 = imco20 + onbimco20;
								}

								cellTot = rowONB.createCell(6);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco51 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco51);
									imco51 = imco51 + onbimco51;
								}

								cellTot = rowONB.createCell(7);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi20);
									flexi = flexi + onbflexi20;
								}

								cellTot = rowONB.createCell(8);
								cellTot.setCellStyle(ONBstyle);
								if (onbd40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd40);
									d40 = d40 + onbd40;
								}

								cellTot = rowONB.createCell(9);
								cellTot.setCellStyle(ONBstyle);
								if (onbr40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr40);
									r40 = r40 + onbr40;
								}

								cellTot = rowONB.createCell(10);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco40);
									imco40 = imco40 + onbimco40;
								}

								cellTot = rowONB.createCell(11);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco5140 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco5140);
									imco5140 = imco5140 + onbimco5140;
								}

								cellTot = rowONB.createCell(12);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi40);
									flexi4 = flexi4 + onbflexi40;
								}

								cellTot = rowONB.createCell(13);
								cellTot.setCellStyle(ONBstyle);
								if (onbd45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd45);
									d45 = d45 + onbd45;
								}

								cellTot = rowONB.createCell(14);
								cellTot.setCellStyle(ONBstyle);
								if (onbm20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm20);
									m20 = m20 + onbm20;
									tempm20 = onbm20;
								}

								cellTot = rowONB.createCell(15);
								cellTot.setCellStyle(ONBstyle);
								if (onbm40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm40);
									m40 = m40 + onbm40;
									tempm40 = onbm40;
								}

								cellTot = rowONB.createCell(16);
								cellTot.setCellStyle(ONBstyle);
								if (onbm45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm45);
									m45 = m45 + onbm45;
									tempm45 = onbm45;
								}

								cellTot = rowONB.createCell(17);
								cellTot.setCellStyle(ONBstyle);
								if (onbslot == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbslot);
									oog = oog + onbslot;
								}

								cellTot = rowONB.createCell(18);
								cellTot.setCellStyle(ONBstyle);
								if (onbloadTeus == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTeus);
									loadTeus = loadTeus + onbloadTeus;
								}

								cellTot = rowONB.createCell(19);
								cellTot.setCellStyle(ONBTstyle);
								if (onbloadTons == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTons);
									loadTons = loadTons + onbloadTons;
								}

								count = 0;
								rowCount = rowCount + 1;
								refId = 0;
								onbm20 = 0;
								onbm40 = 0;
								onbm45 = 0;
								onbd20 = 0;
								onbr20 = 0;
								onbimco20 = 0;
								onbimco51 = 0;
								onbflexi20 = 0;
								onbimco40 = 0;
								onbimco5140 = 0;
								onbflexi40 = 0;
								onbd40 = 0;
								onbr40 = 0;
								onbd45 = 0;
								onbloadTeus = 0;
								onbloadTons = 0;
								onbslot = 0;

								newBean = new DeadFreightProvisionReportBean();
								Row row0 = excelResultSheet.createRow((short) rowCount);
								if (refId == 0) {
									refId = rowCount;
								}

								Cell cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue(row.get("sailingdt").toString());
								saildate = row.get("sailingdt").toString();

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue(row.get("pol").toString());

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue(row.get("pod").toString());
								newBean.setPod(Integer.parseInt(row.get("pod_seq").toString()) + "-" + row.get("pod").toString());

								cell = row0.createCell(count++);
								if (row.get("d20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("d20").toString()));
									d20 = d20 + Double.parseDouble(row.get("d20").toString());
									newBean.setD20(Double.parseDouble(row.get("d20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbd20 = onbd20 +
									// Double.parseDouble(row.get("d20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("r20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("r20").toString()));
									r20 = r20 + Double.parseDouble(row.get("r20").toString());
									newBean.setR20(Double.parseDouble(row.get("r20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbr20 = onbr20 +
									// Double.parseDouble(row.get("r20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("imco_20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
									imco20 = imco20 + Double.parseDouble(row.get("imco_20").toString());
									newBean.setImco20(Double.parseDouble(row.get("imco_20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbimco20 = onbimco20 +
									// Double.parseDouble(row.get("imco_20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("imco51_20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
									imco51 = imco51 + Double.parseDouble(row.get("imco51_20").toString());
									newBean.setImco5120(Double.parseDouble(row.get("imco51_20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbimco51 = onbimco51 +
									// Double.parseDouble(row.get("imco51_20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("flexi_20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
									flexi = flexi + Double.parseDouble(row.get("flexi_20").toString());
									newBean.setFlexi20(Double.parseDouble(row.get("flexi_20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbflexi20 = onbflexi20 +
									// Double.parseDouble(row.get("flexi_20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("d40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("d40").toString()));
									d40 = d40 + Double.parseDouble(row.get("d40").toString());
									newBean.setD40(Double.parseDouble(row.get("d40").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbd40 = onbd40 +
									// Double.parseDouble(row.get("d40").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("r40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("r40").toString()));
									r40 = r40 + Double.parseDouble(row.get("r40").toString());
									newBean.setR40(Double.parseDouble(row.get("r40").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbr40 = onbr40 +
									// Double.parseDouble(row.get("r40").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("imco_40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
									imco40 = imco40 + Double.parseDouble(row.get("imco_40").toString());
									newBean.setImco40(Double.parseDouble(row.get("imco_40").toString()));
								}

								cell = row0.createCell(count++);
								if (row.get("imco51_40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
									imco5140 = imco5140 + Double.parseDouble(row.get("imco51_40").toString());
									newBean.setImco514(Double.parseDouble(row.get("imco51_40").toString()));
								}

								cell = row0.createCell(count++);
								if (row.get("flexi_40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
									flexi4 = flexi4 + Double.parseDouble(row.get("flexi_40").toString());
									newBean.setFlexi40(Double.parseDouble(row.get("flexi_40").toString()));
								}

								cell = row0.createCell(count++);
								if (row.get("d45").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("d45").toString()));
									d45 = d45 + Double.parseDouble(row.get("d45").toString());
									newBean.setD45(Double.parseDouble(row.get("d45").toString()));
								}

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("totladen").toString()));
								// ladenTotal = ladenTotal +
								// Double.parseDouble(row.get("totladen").toString());
								// newBean.setTotladen(Double.parseDouble(row.get("totladen").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbladenTotal = onbladenTotal +
								// Double.parseDouble(row.get("totladen").toString());
								// }

								cell = row0.createCell(count++);
								if (row.get("m20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("m20").toString()));
									m20 = m20 + Double.parseDouble(row.get("m20").toString());
									newBean.setM20(Double.parseDouble(row.get("m20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbm20 = onbm20 +
									// Double.parseDouble(row.get("m20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("m40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("m40").toString()));
									m40 = m40 + Double.parseDouble(row.get("m40").toString());
									newBean.setM40(Double.parseDouble(row.get("m40").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbm40 = onbm40 +
									// Double.parseDouble(row.get("m40").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("m45").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("m45").toString()));
									m45 = m45 + Double.parseDouble(row.get("m45").toString());
									newBean.setM45(Double.parseDouble(row.get("m45").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbm45 = onbm45 +
									// Double.parseDouble(row.get("m45").toString());
									// }
								}

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("totempty").toString()));
								// emptTotal = emptTotal +
								// Double.parseDouble(row.get("totempty").toString());
								// newBean.setEmpttot(Double.parseDouble(row.get("totempty").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbemptTotal = onbemptTotal +
								// Double.parseDouble(row.get("totempty").toString());
								// }

								cell = row0.createCell(count++);
								if (row.get("slotloss").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
									oog = oog + (Double.parseDouble(row.get("slotloss").toString()));
									newBean.setSlotloss(Double.parseDouble(row.get("slotloss").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbslot = onbslot +
									// Double.parseDouble(row.get("slotloss").toString());
									// }
								}

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("loadteus").toString()));
								loadTeus = loadTeus + Double.parseDouble(row.get("loadteus").toString());
								newBean.setLoadteus(Double.parseDouble(row.get("loadteus").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbloadTeus = onbloadTeus +
								// Double.parseDouble(row.get("loadteus").toString());
								// }

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("loadtons").toString()));
								loadTons = loadTons + Double.parseDouble(row.get("loadtons").toString());
								newBean.setLoadtons(Double.parseDouble(row.get("loadtons").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbloadTons = onbloadTons +
								// Double.parseDouble(row.get("loadtons").toString());
								// }

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("df_teus").toString()));
								//
								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								//// double dfTeus =
								// Double.parseDouble(row.get("df_teus").toString());
								//// double dfRate =
								// Double.parseDouble(row.get("dfrate").toString());
								// cell.setCellValue(Double.parseDouble(row.get("dfweight").toString()));

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("dfrate").toString()));

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// laden 20
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// laden 40
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// Empty 20
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// Empty 40
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// Reefer 20
								cell = row0.createCell(count++);
								if (row.get("reefer20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("reefer20").toString()));
									reefer20 = reefer20 + Double.parseDouble(row.get("reefer20").toString());
								}

								// Reefer 40
								cell = row0.createCell(count++);
								if (row.get("reefer40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("reefer40").toString()));
									reefer40 = reefer40 + Double.parseDouble(row.get("reefer40").toString());
								}

								// Imco 20
								cell = row0.createCell(count++);
								if (row.get("imco20") != null) {
									if (row.get("imco20").toString().equals("0")) {
										cell.setCellStyle(my_style3);
										cell.setCellValue("-");
									} else {
										cell.setCellStyle(my_style2T);
										cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
										imco20tot = imco20tot + Double.parseDouble(row.get("imco20").toString());
									}
								} else {
									cell.setCellValue("0");
								}
								// cell = row0.createCell(count++);
								// if(row.get("imco20").toString().equals("0"))
								// {
								// cell.setCellStyle(my_style3);
								// cell.setCellValue("-");
								// }else {
								// cell.setCellStyle(my_style2T);
								// cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
								// imco20tot = imco20tot +
								// Double.parseDouble(row.get("imco20").toString());
								// }

								// Imco 40
								cell = row0.createCell(count++);
								if (row.get("imco40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco40").toString()));
									imco40tot = imco40tot + Double.parseDouble(row.get("imco40").toString());
								}

								// Imco5.1 20
								cell = row0.createCell(count++);
								if (row.get("imco5120").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco5120").toString()));
									imco5120tot = imco5120tot + Double.parseDouble(row.get("imco5120").toString());
								}

								// Imco5.1 40
								cell = row0.createCell(count++);
								if (row.get("imco5140").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco5140").toString()));
									imco5140tot = imco5140tot + Double.parseDouble(row.get("imco5140").toString());
								}

								// Flexi 20
								cell = row0.createCell(count++);
								if (row.get("flexi20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("flexi20").toString()));
									flexi20 = flexi20 + Double.parseDouble(row.get("flexi20").toString());
								}

								// Flexi 40
								cell = row0.createCell(count++);
								if (row.get("flexi40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("flexi40").toString()));
									flexi40 = flexi40 + Double.parseDouble(row.get("flexi40").toString());
								}

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2T);
								cell.setCellValue(((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
										+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
										+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
										+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
										+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
										+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
										+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
										+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString()))));

								excSur = excSur + ((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
										+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
										+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
										+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
										+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
										+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
										+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
										+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString())));

								rowCount = rowCount + 1;

								// if(objBean.getBasedOn().equalsIgnoreCase("MARSALINER"))
								// {
								// allocTeus =
								// Double.parseDouble(row.get("gfs_teus").toString());
								// }else {
								// allocTeus =
								// Double.parseDouble(row.get("partners_teus").toString());
								// }
								allocTeus = Double.parseDouble(row.get("df_teus").toString());
								allocTon = Double.parseDouble(row.get("dfweight").toString());
								if (!row.get("ptr_teus").toString().equalsIgnoreCase("0")) {
									allocRate = Double.parseDouble(row.get("ptr_teus").toString());
								}
								laden20 = Double.parseDouble(row.get("d20rate").toString());
								laden40 = Double.parseDouble(row.get("d40rate").toString());
								empty20 = Double.parseDouble(row.get("m20rate").toString());
								empty40 = Double.parseDouble(row.get("m40rate").toString());

								pol = row.get("pol").toString();
								polsq = row.get("pol_seq").toString();
								newList.add(newBean);
								flag = "";
							}
						}

					} else if (row.get("voyage").toString().equals("-") || row.get("sailingdt").toString().equals("-")) {

						if (!row.get("sailingdt").toString().equals("-")) {

							onbd20 = onbd20 + Double.parseDouble(row.get("d20").toString());
							onbr20 = onbr20 + Double.parseDouble(row.get("r20").toString());
							onbimco20 = onbimco20 + Double.parseDouble(row.get("imco_20").toString());
							onbimco51 = onbimco51 + Double.parseDouble(row.get("imco51_20").toString());
							onbflexi20 = onbflexi20 + Double.parseDouble(row.get("flexi_20").toString());
							onbd40 = onbd40 + Double.parseDouble(row.get("d40").toString());
							onbr40 = onbr40 + Double.parseDouble(row.get("r40").toString());
							onbimco40 = onbimco40 + Double.parseDouble(row.get("imco_40").toString());
							onbimco5140 = onbimco5140 + Double.parseDouble(row.get("imco51_40").toString());
							onbflexi40 = onbflexi40 + Double.parseDouble(row.get("flexi_40").toString());
							onbd45 = onbd45 + Double.parseDouble(row.get("d45").toString());
							onbm20 = onbm20 + Double.parseDouble(row.get("m20").toString());
							onbm40 = onbm40 + Double.parseDouble(row.get("m40").toString());
							onbm45 = onbm45 + Double.parseDouble(row.get("m45").toString());
							onbslot = onbslot + Double.parseDouble(row.get("slotloss").toString());
							onbloadTeus = onbloadTeus + Double.parseDouble(row.get("loadteus").toString());
							onbloadTons = onbloadTons + Double.parseDouble(row.get("loadtons").toString());

							newBean = new DeadFreightProvisionReportBean();

							newBean.setPod(Integer.parseInt(row.get("pod_seq").toString()) + "-" + row.get("pod").toString());
							newBean.setD20(Double.parseDouble(row.get("d20").toString()));
							newBean.setR20(Double.parseDouble(row.get("r20").toString()));
							newBean.setImco20(Double.parseDouble(row.get("imco_20").toString()));
							newBean.setImco5120(Double.parseDouble(row.get("imco51_20").toString()));
							newBean.setFlexi20(Double.parseDouble(row.get("flexi_20").toString()));
							newBean.setD40(Double.parseDouble(row.get("d40").toString()));
							newBean.setR40(Double.parseDouble(row.get("r40").toString()));
							newBean.setImco40(Double.parseDouble(row.get("imco_40").toString()));
							newBean.setImco514(Double.parseDouble(row.get("imco51_40").toString()));
							newBean.setFlexi40(Double.parseDouble(row.get("flexi_40").toString()));
							newBean.setD45(Double.parseDouble(row.get("d45").toString()));
							newBean.setM20(Double.parseDouble(row.get("m20").toString()));
							newBean.setM40(Double.parseDouble(row.get("m40").toString()));
							newBean.setM45(Double.parseDouble(row.get("m45").toString()));
							newBean.setSlotloss(Double.parseDouble(row.get("slotloss").toString()));
							newBean.setLoadteus(Double.parseDouble(row.get("loadteus").toString()));
							newBean.setLoadtons(Double.parseDouble(row.get("loadtons").toString()));

							newList.add(newBean);
						} else {
							if (row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString())) {

								for (int x = 0; x < newList.size(); x++) {

									if (row.get("pod").toString().equalsIgnoreCase(newList.get(x).getPod())) {
										newList.remove(x);
									}

								}
							}
							continue;
						}
					}

				}

				// Total set
				int count = 2;

				if (refId == rowCount - 1) {

				} else {
					excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 0, 0));
					excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 1, 1));
				}

				Row rowTotal = excelResultSheet.createRow((short) rowCount);

				Cell cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalWordStyle);
				cellTot.setCellValue("Total");

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(d20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(r20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco51);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(flexi);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(d40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(r40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco5140);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(flexi4);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(d45);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(m20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(m40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(m45);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(oog);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(loadTeus);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellValue(loadTons);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(allocTeus);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellValue(allocRate);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellFormula("U" + (rowCount + 1) + "*" + "V" + (rowCount + 1));

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellFormula("IF((S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")<=0,0," + "S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluatorT = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValueT = evaluatorT.evaluate(cellTot);
				TeusAmt = cellValueT.getNumberValue();

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellFormula(
						"IF((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")<=0,0,ROUND((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")/" + allocRate + ",0))");

				// Get the formula evaluator
				FormulaEvaluator evaluatorTO = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValueTO = evaluatorTO.evaluate(cellTot);
				TonAmt = cellValueTO.getNumberValue();

				// cellTot = rowTotal.createCell(count++);
				// cellTot.setCellStyle(totalStyle);
				// cellTot.setCellValue(allocRate);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellFormula("MAX(X" + (rowCount + 1) + ":Y" + (rowCount + 1) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluatortot = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValuetot = evaluatortot.evaluate(cellTot);
				billExcess = billExcess + cellValuetot.getNumberValue();

				// laden 20
				Cell cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(laden20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// laden 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(laden40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Empty 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(empty20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Empty 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(empty40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Reefer 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(reefer20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Reefer 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(reefer40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco20tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco40tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco5.1 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco5120tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco5.1 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco5140tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Flexi 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(flexi20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Flexi 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(flexi40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				if (TonAmt > TeusAmt) {
					cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
				} else {
					if (((tempm20 == m20 && m20 != 0) || (tempm40 == m40 && m40 != 0) || (tempm45 == m45 && m45 != 0)) || (m20 != 0 || m40 != 0 || m45 != 0)) {
//						if (billExcess < m20 && (m40 == 0 && m45 == 0)) {
//						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//					} else if (billExcess < m40 && (m20 == 0)) {
//						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//					} else if (TonAmt==0 && TeusAmt > 0 ){
//						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//					}else {
//						cellTot.setCellFormula("IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O" + (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2"
//								+ " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1) + "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+((("
//								+ "P" + (rowCount + 1) + ")+(" + "Q" + (rowCount + 1) + "))*" + "AD" + (rowCount + 1) + ")),0)");
						
						cellTot.setCellFormula("IF((O" + (rowCount + 1) + "+(P" + (rowCount + 1) + "*2) + (Q" + (rowCount + 1) + "*2) > Z" + (rowCount + 1) + "),Z"
								+ (rowCount + 1) + " * AC" + (rowCount + 1) + ",IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O"
								+ (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2" + " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1)
								+ "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+(((" + "P" + (rowCount + 1) + "*2)+(" + "Q" + (rowCount + 1) + "*2))*"
								+ "AD" + (rowCount + 1) + ")),0))");
//					}
					} else {
						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
					}
				}

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellValue(excSur);

				if (!saildate.equals("-")) {
					surcharge = surcharge + excSur;
				}

				rowCount = rowCount + 1;

				Row rowGTotal = excelResultSheet.createRow((short) rowCount);
				cell = rowGTotal.createCell(37);
				cell.setCellStyle(totalExcWORDStyle);
				cell.setCellValue("Total");

				cell = rowGTotal.createCell(38);
				cell.setCellStyle(totalExcStyle);
				cell.setCellFormula("SUM(AM8:AM" + (rowCount) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValue = evaluator.evaluate(cell);
				totamt = totamt + cellValue.getNumberValue();

				cell = rowGTotal.createCell(39);
				cell.setCellStyle(totalExcStyle);
				cell.setCellValue(surcharge);

				rowCount = rowCount + 1;

				rowGTotal = excelResultSheet.createRow((short) rowCount);

				cell = rowGTotal.createCell(37);
				cell.setCellStyle(totalGraWORDStyle);
				cell.setCellValue("Grand Total");

				cell = rowGTotal.createCell(38);
				cell.setCellStyle(totalGraStyle);
				cell.setCellFormula("SUM(AM" + (rowCount) + ":AN" + (rowCount) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluatort = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValuet = evaluatort.evaluate(cell);
				totBillExcess = totBillExcess + cellValuet.getNumberValue();

				cell = rowGTotal.createCell(39);
				cell.setCellStyle(totalGraStyle);
				cell.setCellValue("");
				excelResultSheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 38, 39));

				DeadFreightProvisionResultBean exRBean = new DeadFreightProvisionResultBean();
				exRBean = provisionDAO.getexcessDFInsertCount(objBean.getCustomer(), objBean.getVoyage(), objBean.getQuotNo());
				System.out.print("MARSALINER : " + exRBean.isSuccess());
				if (exRBean.isSuccess()) {
					provisionDAO.updtaeForDFInv(billExcess, totamt, surcharge, totBillExcess, objBean.getExcQuot(), objBean.getCustomer(), objBean.getVoyage(),
							objBean.getQuotNo());
				} else {
					provisionDAO.insertForDFInv(objBean.getCustomer(), objBean.getVoyage(), objBean.getQuotNo(), billExcess, totamt, surcharge, totBillExcess,
							objBean.getExcQuot());
				}

				for (int i = 0; i < 40; i++) {
					excelResultSheet.autoSizeColumn(i);
				}
			} else {
				error = "There is No loading available in the system for the voyage mapped in the DF";
				System.out.print(error);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderResultStyle, DeadFreightProvisionReportBean objBean, Map row7, XSSFCellStyle excessStyle,
			XSSFCellStyle my_style3) {
		// TODO Auto-generated method stub
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("Billing Statement");

			cell0 = row.createCell(1);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("");

			cell0 = row.createCell(2);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 2));

			Row row6 = excelSheet.createRow((short) 1);
			row6.setHeight((short) 350);

			Cell cell5 = row6.createCell(0);
			cell5.setCellStyle(mainHeaderResultStyle);
			cell5.setCellValue("Voyage");

			cell5 = row6.createCell(1);
			cell5.setCellStyle(mainHeaderResultStyle);
			cell5.setCellValue(row7.get("voyage").toString());

			cell5 = row6.createCell(2);
			cell5.setCellStyle(my_style3);
			cell5.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 2));

			Row row4 = excelSheet.createRow((short) 2);
			row4.setHeight((short) 350);

			Cell cell3 = row4.createCell(0);
			cell3.setCellStyle(excessStyle);
			cell3.setCellValue("MARSALINER's Service");

			cell3 = row4.createCell(1);
			cell3.setCellStyle(excessStyle);
			if (row7 != null && row7.get("sector") != null) {
				cell3.setCellValue(row7.get("sector").toString());
			} else {
				cell3.setCellValue("-");
			}

			// Cell cell3 = row4.createCell(1);
			// cell3.setCellStyle(mainHeaderResultStyle);
			// String cellValue = row7.get("sector").toString() != null ?
			// row7.get("sector").toString() : "-";
			// cell3.setCellValue(cellValue);

			// Cell cell3 = row4.createCell(1);
			// cell3.setCellStyle(mainHeaderResultStyle);
			//
			// if (row7 != null && row7.get("sector") != null) {
			// cell3.setCellValue(row7.get("sector").toString());
			// } else {
			// cell3.setCellValue("-");
			// }

			cell3 = row4.createCell(2);
			cell3.setCellStyle(mainHeaderResultStyle);
			cell3.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 1, 2));

			Row row5 = excelSheet.createRow((short) 3);
			row5.setHeight((short) 350);

			Cell cell4 = row5.createCell(0);
			cell4.setCellStyle(mainHeaderResultStyle);
			cell4.setCellValue("Billing To");

			// if(objBean.getBasedOn().equalsIgnoreCase("MARSALINER")) {
			// cell4 = row5.createCell(1);
			// cell4.setCellStyle(mainHeaderResultStyle);
			// cell4.setCellValue(row7.get("mlo").toString());
			// } else {
			// cell4 = row5.createCell(1);
			// cell4.setCellStyle(mainHeaderResultStyle);
			// cell4.setCellValue("MARSALINER");
			// }
			// cell4 = row5.createCell(1);
			// cell4.setCellStyle(mainHeaderResultStyle);
			// cell4.setCellValue(row7.get("mlo").toString());

			Cell cell41 = row5.createCell(1);
			cell41.setCellStyle(mainHeaderResultStyle);

			if (row7 != null && row7.get("mlo") != null) {
				cell41.setCellValue(row7.get("mlo").toString());
			} else {
				cell41.setCellValue("-");
			}

			cell4 = row5.createCell(2);
			cell4.setCellStyle(mainHeaderResultStyle);
			cell4.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 1, 2));

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelSubHeader(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle, XSSFCellStyle wrapTextStyle, Map row4, XSSFCellStyle reeferstyle,
			XSSFCellStyle excessCalStyle, XSSFCellStyle wrapTextStyle1, DeadFreightProvisionReportBean objBean) {
		// TODO Auto-generated method stub
		try {
			Row row = excelSheet.createRow((short) 4);
			row.setHeight((short) 350);

			Row row1 = excelSheet.createRow((short) 5);
			row1.setHeight((short) 350);

			Row row2 = excelSheet.createRow((short) 6);
			row2.setHeight((short) 350);

			Row row3 = excelSheet.createRow((short) 7);
			row3.setHeight((short) 350);

			// sailing date set
			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Sailing Date");

			cell1 = row1.createCell(0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row2.createCell(0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 7, 0, 0));

			// POL set
			Cell cell0 = row.createCell(1);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("POL");

			cell0 = row1.createCell(1);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("");

			cell0 = row2.createCell(1);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("");

			cell0 = row3.createCell(1);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 7, 1, 1));

			// POD set
			cell1 = row.createCell(2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("POD");

			cell1 = row1.createCell(2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row2.createCell(2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 7, 2, 2));

			// LADEN set
			Cell cell2 = row.createCell(3);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("Laden");

			cell2 = row.createCell(4);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(5);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(6);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(7);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(8);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(9);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(10);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(11);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(12);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");

			cell2 = row.createCell(13);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 3, 13));

			// LADEN Column set
			Cell cell9 = row1.createCell(3);
			cell9.setCellStyle(subHeaderStyle);
			cell9.setCellValue("20 DRY");

			cell1 = row2.createCell(3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 3, 3));

			Cell cell10 = row1.createCell(4);
			cell10.setCellStyle(reeferstyle);
			cell10.setCellValue("20 RF");

			cell1 = row2.createCell(4);
			cell1.setCellStyle(reeferstyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(4);
			cell1.setCellStyle(reeferstyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 4, 4));

			Cell cell11 = row1.createCell(5);
			cell11.setCellStyle(subHeaderStyle);
			cell11.setCellValue("20 IMCO");

			cell1 = row2.createCell(5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 5, 5));

			Cell cell12 = row1.createCell(6);
			cell12.setCellStyle(subHeaderStyle);
			cell12.setCellValue("20 IMCO 5.1");

			cell1 = row2.createCell(6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 6, 6));

			Cell cell13 = row1.createCell(7);
			cell13.setCellStyle(subHeaderStyle);
			cell13.setCellValue("20 FLEXI");

			cell1 = row2.createCell(7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 7, 7));

			Cell cell14 = row1.createCell(8);
			cell14.setCellStyle(subHeaderStyle);
			cell14.setCellValue("40 DRY");

			cell1 = row2.createCell(8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 8, 8));

			Cell cell141 = row1.createCell(9);
			cell141.setCellStyle(reeferstyle);
			cell141.setCellValue("40 RF");

			cell1 = row2.createCell(9);
			cell1.setCellStyle(reeferstyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(9);
			cell1.setCellStyle(reeferstyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 9, 9));

			cell141 = row1.createCell(10);
			cell141.setCellStyle(subHeaderStyle);
			cell141.setCellValue("40 Imco");

			cell1 = row2.createCell(10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 10, 10));

			cell141 = row1.createCell(11);
			cell141.setCellStyle(subHeaderStyle);
			cell141.setCellValue("40 Imco 5.1");

			cell1 = row2.createCell(11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 11, 11));

			cell141 = row1.createCell(12);
			cell141.setCellStyle(subHeaderStyle);
			cell141.setCellValue("Flexi 40");

			cell1 = row2.createCell(12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 12, 12));

			Cell cell1411 = row1.createCell(13);
			cell1411.setCellStyle(subHeaderStyle);
			cell1411.setCellValue("45 Dry");

			cell1 = row2.createCell(13);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(13);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 13, 13));

			// Empty set
			Cell cell3 = row.createCell(14);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Empty");

			cell3 = row.createCell(15);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("");

			cell3 = row.createCell(16);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("");

			cell3 = row.createCell(17);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 14, 16));

			// EMPTY column set
			Cell cell9E = row1.createCell(14);
			cell9E.setCellStyle(subHeaderStyle);
			cell9E.setCellValue("20'");

			cell1 = row2.createCell(14);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(14);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 14, 14));

			Cell cell11E = row1.createCell(15);
			cell11E.setCellStyle(subHeaderStyle);
			cell11E.setCellValue("40'");

			cell1 = row2.createCell(15);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(15);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 15, 15));

			Cell cell14E = row1.createCell(16);
			cell14E.setCellStyle(subHeaderStyle);
			cell14E.setCellValue("45'");

			cell1 = row2.createCell(16);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(16);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 16, 16));

			// OOG set
			Cell cell4 = row.createCell(17);
			cell4.setCellStyle(subHeaderStyle);
			cell4.setCellValue("Slot Killed");

			Cell cell155 = row1.createCell(17);
			cell155.setCellStyle(subHeaderStyle);
			cell155.setCellValue("OOG");

			cell1 = row2.createCell(17);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(17);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 17, 17));

			// Total Teus and Tonnage set
			Cell cell5 = row.createCell(18);
			cell5.setCellStyle(subHeaderStyle);
			cell5.setCellValue("Total");

			cell5 = row.createCell(19);
			cell5.setCellStyle(subHeaderStyle);
			cell5.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 18, 19));

			Cell cell15T = row1.createCell(18);
			cell15T.setCellStyle(subHeaderStyle);
			cell15T.setCellValue("Teus");

			cell1 = row2.createCell(18);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(18);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 18, 18));

			Cell cell15TT = row1.createCell(19);
			cell15TT.setCellStyle(subHeaderStyle);
			cell15TT.setCellValue("Tonnage");

			cell1 = row2.createCell(19);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(19);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 19, 19));

			// Allocation Teus and Tonnage set
			Cell cell5A = row.createCell(20);
			cell5A.setCellStyle(subHeaderStyle);
			cell5A.setCellValue("Allocation");

			cell5 = row.createCell(21);
			cell5.setCellStyle(subHeaderStyle);
			cell5.setCellValue("");

			cell5 = row.createCell(22);
			cell5.setCellStyle(subHeaderStyle);
			cell5.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 20, 22));

			Cell cell15TA = row1.createCell(20);
			cell15TA.setCellStyle(subHeaderStyle);
			cell15TA.setCellValue("Teus");

			cell1 = row2.createCell(20);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(20);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 20, 20));

			Cell cell15TTA = row1.createCell(21);
			cell15TTA.setCellStyle(subHeaderStyle);
			cell15TTA.setCellValue("Weight Per TEU");

			cell1 = row2.createCell(21);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(21);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 21, 21));

			cell15TTA = row1.createCell(22);
			cell15TTA.setCellStyle(subHeaderStyle);
			cell15TTA.setCellValue("Tonnage");

			cell1 = row2.createCell(21);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(21);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 22, 22));

			// Excess Calculation set
			Cell cell6 = row.createCell(23);
			cell6.setCellStyle(excessCalStyle);
			cell6.setCellValue("Excess Calculation");

			cell6 = row.createCell(24);
			cell6.setCellStyle(excessCalStyle);
			cell6.setCellValue("");

			cell6 = row.createCell(25);
			cell6.setCellStyle(excessCalStyle);
			cell6.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 23, 25));

			// Excess Calculation Column set
			Cell cell6E = row1.createCell(23);
			cell6E.setCellStyle(excessCalStyle);
			cell6E.setCellValue("Teus");

			cell1 = row2.createCell(23);
			cell1.setCellStyle(excessCalStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(23);
			cell1.setCellStyle(excessCalStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 23, 23));

			cell6E = row1.createCell(24);
			cell6E.setCellStyle(excessCalStyle);
			cell6E.setCellValue("Ton/Teu");

			cell1 = row2.createCell(24);
			cell1.setCellStyle(excessCalStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(24);
			cell1.setCellStyle(excessCalStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 24, 24));

			// Per Teu value set

			// if (objBean.getBasedOn().equalsIgnoreCase("MARSALINER")) {
			// Cell cell6E10 = row3.createCell(23);
			// cell6E10.setCellStyle(excessCalStyle);
			// cell6E10.setCellValue(row4.get("gfs_ton_per_teu").toString());
			// } else {
			// Cell cell6E10 = row3.createCell(23);
			// cell6E10.setCellStyle(excessCalStyle);
			// cell6E10.setCellValue(row4.get("non_gfs_ton_per_teu").toString());
			// }

			cell6E = row1.createCell(25);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("Billable Excess");

			cell1 = row2.createCell(25);
			cell1.setCellStyle(wrapTextStyle);
			cell1.setCellValue("");

			cell1 = row3.createCell(25);
			cell1.setCellStyle(wrapTextStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 7, 25, 25));

			// Excess Rate set
			Cell cell7 = row.createCell(26);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("Excess Rate (Per Tue)");

			cell7 = row.createCell(27);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(28);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(29);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(30);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(31);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(32);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(33);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(34);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(35);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(36);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell7 = row.createCell(37);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("");

			cell6E = row1.createCell(26);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(27);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(28);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(29);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(30);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(31);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(32);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(33);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(34);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(35);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(36);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");

			cell6E = row1.createCell(37);
			cell6E.setCellStyle(wrapTextStyle);
			cell6E.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 5, 26, 37));

			cell6E = row2.createCell(26);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("Laden");

			cell1 = row2.createCell(27);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 26, 27));

			cell1 = row3.createCell(26);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20");

			cell6E = row3.createCell(27);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("40");

			cell6E = row2.createCell(28);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("Empty");

			cell1 = row2.createCell(29);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 28, 29));

			cell6E = row3.createCell(28);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("20");

			cell1 = row3.createCell(29);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40");

			cell6E = row2.createCell(30);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("Reefer");

			cell1 = row2.createCell(31);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 30, 31));

			cell6E = row3.createCell(30);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("20");

			cell1 = row3.createCell(31);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40");

			cell6E = row2.createCell(32);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("Imco");

			cell1 = row2.createCell(33);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 32, 33));

			cell6E = row3.createCell(32);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("20");

			cell1 = row3.createCell(33);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40");

			cell6E = row2.createCell(34);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("Imco5.1");

			cell1 = row2.createCell(35);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 34, 35));

			cell6E = row3.createCell(34);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("20");

			cell1 = row3.createCell(35);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40");

			cell6E = row2.createCell(36);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("Flexi");

			cell1 = row2.createCell(37);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 36, 37));

			cell6E = row3.createCell(36);
			cell6E.setCellStyle(subHeaderStyle);
			cell6E.setCellValue("20");

			cell1 = row3.createCell(37);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40");

			Cell cell8 = row.createCell(38);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("Amount to bill (in USD)");

			cell8 = row.createCell(39);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("");

			cell8 = row1.createCell(38);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("");

			cell8 = row1.createCell(39);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 5, 38, 39));

			cell8 = row2.createCell(38);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("Excess");

			cell8 = row3.createCell(38);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 7, 38, 38));

			cell8 = row2.createCell(39);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("Surcharge");

			cell8 = row3.createCell(39);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 7, 39, 39));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/Provision_Report" + number + ".xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
			System.out.print(fileOut);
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
	public List getportByService(String service) {
		// TODO Auto-generated method stub
		return provisionDAO.getportByService(service);
	}

	@Override
	public List<DeadFreightQuotationBean> inActive(DeadFreightProvisionBean quotationBean) {
		// TODO Auto-generated method stub
		return provisionDAO.inActive(quotationBean);
	}

	@Override
	public List getCustomerList() {
		// TODO Auto-generated method stub
		return provisionDAO.getCustomerList();
	}

	@Override
	public List getSector() {
		// TODO Auto-generated method stub
		return provisionDAO.getSector();
	}

	@Override
	public List getSupplierList() {
		// TODO Auto-generated method stub
		return provisionDAO.getSupplierList();
	}

	@Override
	public List<DeadFreightProvisionBean> getGenVoyInfo(DeadFreightProvisionBean quotationBean) {
		// TODO Auto-generated method stub
		return provisionDAO.getGenVoyInfo(quotationBean);
	}

	private String setExcelRowsBOX(XSSFWorkbook wb, List<Map<String, Object>> beanList, XSSFCellStyle mainHeaderResultStyle, XSSFCellStyle subHeaderStyle,
			XSSFCellStyle wrapTextStyle, DeadFreightProvisionReportBean objBean, XSSFCellStyle reeferstyle, XSSFCellStyle totalStyle, XSSFCellStyle excessStyle,
			XSSFCellStyle excessCalStyle, XSSFCellStyle ONBstyle, XSSFCellStyle wrapTextStyle1, XSSFCellStyle totalExcStyle, XSSFCellStyle totalGraStyle,
			XSSFCellStyle totalWordStyle, XSSFCellStyle oNBWordstyle, XSSFCellStyle totalExcWORDStyle, XSSFCellStyle totalGraWORDStyle, XSSFCellStyle totalStyleT,
			XSSFCellStyle ONBTstyle, XSSFCellStyle diSstyle, XSSFCellStyle diSTstyle, XSSFCellStyle diSWordstyle, XSSFSheet excelResultSheet) {
		// TODO Auto-generated method stub
		String voyagecheck = "";
		String cust = "";
		String pol = "";
		String polsq = "";
		String pol1 = "";
		int rowCount = 8;
		String[] pollist = null;
		String error = "";
		double billExcess = 0;
		double totamt = 0;
		double totBillExcess = 0;
		String flag = "";
		boolean Totalflag = false;
		double TeusAmt = 0;
		double TonAmt = 0;
		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 11);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));

			XSSFCellStyle my_style2T = wb.createCellStyle();
			Font font1T = wb.createFont();
			font1T.setFontName("Calibri");
			font1T.setColor(HSSFColor.BLACK.index);
			font1T.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1T.setFontHeightInPoints((short) 11);

			my_style2T.setFont(font1);
			my_style2T.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2T.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2T.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style2T.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			// font1.setFontHeight((short) 50);
			font2.setFontName("Calibri");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 11);

			my_style3.setFont(font2);
			// my_style2.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);

			double m20 = 0;
			double m40 = 0;
			double m45 = 0;
			double d20 = 0;
			double r20 = 0;
			double imco20 = 0;
			double imco40 = 0;
			double imco51 = 0;
			double imco5140 = 0;
			double flexi = 0;
			double flexi4 = 0;
			double d40 = 0;
			double r40 = 0;
			double d45 = 0;
			double oog = 0;
			double loadTeus = 0;
			double loadTons = 0;
			double allocTeus = 0;
			double allocTon = 0;
			double allocRate = 0;
			double laden20 = 0;
			double laden40 = 0;
			double empty20 = 0;
			double empty40 = 0;
			double reefer20 = 0;
			double reefer40 = 0;
			double imco20tot = 0;
			double imco40tot = 0;
			double imco5120tot = 0;
			double imco5140tot = 0;
			double flexi20 = 0;
			double flexi40 = 0;
			double surcharge = 0;
			double ExcessAmt = 0;
			int refId = 0;
			double onbm20 = 0;
			double onbm40 = 0;
			double onbm45 = 0;
			double onbd20 = 0;
			double onbr20 = 0;
			double onbimco20 = 0;
			double onbimco40 = 0;
			double onbimco51 = 0;
			double onbimco5140 = 0;
			double onbflexi20 = 0;
			double onbflexi40 = 0;
			double onbd40 = 0;
			double onbr40 = 0;
			double onbd45 = 0;
			double onbloadTeus = 0;
			double onbloadTons = 0;
			double onbslot = 0;
			int polid = 1;
			double excSur = 0;
			double tempm20 = 0;
			double tempm40 = 0;
			double tempm45 = 0;
			String saildate = "";
			DeadFreightProvisionReportBean newBean = new DeadFreightProvisionReportBean();
			List<DeadFreightProvisionReportBean> newList = new ArrayList<>();

			if (!beanList.isEmpty()) {
				for (Map row : beanList) {

					if (!row.get("voyage").toString().equalsIgnoreCase("-")) {

						if (voyagecheck == "") {

							if (!row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString())) {
								
								setExcelMainHeader(excelResultSheet, mainHeaderResultStyle, objBean, row, excessStyle, my_style3);

								setExcelSubHeader(excelResultSheet, subHeaderStyle, wrapTextStyle, row, reeferstyle, excessCalStyle, wrapTextStyle1, objBean);

								voyagecheck = row.get("voyage").toString();
								cust = row.get("customercode").toString();
								pol = row.get("pol").toString();
								polsq = row.get("pol_seq").toString();
								String lpol = "";

								lpol = provisionDAO.getPolList(objBean, row.get("voyage").toString(), row.get("customercode").toString(), row.get("sector").toString());
								pollist = lpol.split(",");

								Row rowONB = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowONB.createCell(2);
								cellTot.setCellStyle(oNBWordstyle);
								cellTot.setCellValue("ROB");

								cellTot = rowONB.createCell(3);
								cellTot.setCellStyle(ONBstyle);
								if (onbd20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd20);
									d20 = d20 + onbd20;
								}

								cellTot = rowONB.createCell(4);
								cellTot.setCellStyle(ONBstyle);
								if (onbr20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr20);
									r20 = r20 + onbr20;
								}

								cellTot = rowONB.createCell(5);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco20);
									imco20 = imco20 + onbimco20;
								}

								cellTot = rowONB.createCell(6);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco51 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco51);
									imco51 = imco51 + onbimco51;
								}

								cellTot = rowONB.createCell(7);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi20);
									flexi = flexi + onbflexi20;
								}

								cellTot = rowONB.createCell(8);
								cellTot.setCellStyle(ONBstyle);
								if (onbd40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd40);
									d40 = d40 + onbd40;
								}

								cellTot = rowONB.createCell(9);
								cellTot.setCellStyle(ONBstyle);
								if (onbr40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr40);
									r40 = r40 + onbr40;
								}

								cellTot = rowONB.createCell(10);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco40);
									imco40 = imco40 + onbimco40;
								}

								cellTot = rowONB.createCell(11);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco5140 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco5140);
									imco5140 = imco5140 + onbimco5140;
								}

								cellTot = rowONB.createCell(12);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi40);
									flexi4 = flexi4 + onbflexi40;
								}

								cellTot = rowONB.createCell(13);
								cellTot.setCellStyle(ONBstyle);
								if (onbd45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd45);
									d45 = d45 + onbd45;
								}

								cellTot = rowONB.createCell(14);
								cellTot.setCellStyle(ONBstyle);
								if (onbm20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm20);
									m20 = m20 + onbm20;
									tempm20 = onbm20;
								}

								cellTot = rowONB.createCell(15);
								cellTot.setCellStyle(ONBstyle);
								if (onbm40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm40);
									m40 = m40 + onbm40;
									tempm40 = onbm40;
								}

								cellTot = rowONB.createCell(16);
								cellTot.setCellStyle(ONBstyle);
								if (onbm45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm45);
									m45 = m45 + onbm45;
									tempm45 = onbm45;
								}

								cellTot = rowONB.createCell(17);
								cellTot.setCellStyle(ONBstyle);
								if (onbslot == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbslot);
									oog = oog + onbslot;
								}

								cellTot = rowONB.createCell(18);
								cellTot.setCellStyle(ONBstyle);
								if (onbloadTeus == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTeus);
									loadTeus = loadTeus + onbloadTeus;
								}

								cellTot = rowONB.createCell(19);
								cellTot.setCellStyle(ONBTstyle);
								if (onbloadTons == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTons);
									loadTons = loadTons + onbloadTons;
								}

								rowCount = rowCount + 1;
								refId = 0;
								onbm20 = 0;
								onbm40 = 0;
								onbm45 = 0;
								onbd20 = 0;
								onbr20 = 0;
								onbimco20 = 0;
								onbimco51 = 0;
								onbflexi20 = 0;
								onbimco40 = 0;
								onbimco5140 = 0;
								onbflexi40 = 0;
								onbd40 = 0;
								onbr40 = 0;
								onbd45 = 0;
								onbloadTeus = 0;
								onbloadTons = 0;
								onbslot = 0;
							} else {

//								excelResultSheet = wb.createSheet(row.get("voyage").toString());
//								excelResultSheet.setDisplayGridlines(false);
//								excelResultSheet.createFreezePane(0, 8);

//								setExcelMainHeader(excelResultSheet, mainHeaderResultStyle, objBean, row, excessStyle, my_style3);
//
//								setExcelSubHeader(excelResultSheet, subHeaderStyle, wrapTextStyle, row, reeferstyle, excessCalStyle, wrapTextStyle1, objBean);
//
//								voyagecheck = row.get("voyage").toString();
//								cust = row.get("customercode").toString();
//								pol = row.get("pol").toString();
//								polsq = row.get("pol_seq").toString();
//								String lpol = "";
//
//								lpol = provisionDAO.getPolList(objBean, row.get("voyage").toString(), row.get("customercode").toString(), row.get("sector").toString(),staticPorts);
//								pollist = lpol.split(",");
//
//								int countDis = 1;
//
//								Row rowONB = excelResultSheet.createRow((short) rowCount);
//
//								Cell cellTot = rowONB.createCell(countDis++);
//								cellTot.setCellStyle(diSWordstyle);
//								cellTot.setCellValue(row.get("pol").toString());
//
//								cellTot = rowONB.createCell(countDis++);
//								cellTot.setCellStyle(diSWordstyle);
//								cellTot.setCellValue("Discharge");
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("d20").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("d20").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("r20").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("r20").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("imco_20").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("imco51_20").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("flexi_20").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("d40").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("d40").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("r40").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("r40").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("imco_40").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("imco51_40").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("flexi_40").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("d45").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("d45").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("m20").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("m20").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("m40").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("m40").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("m45").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("m45").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								if (row.get("slotloss").toString().equals("0")) {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellStyle(diSstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
//								}
//
//								cellTot = rowONB.createCell(countDis++);
//								cellTot.setCellStyle(diSTstyle);
//								cellTot.setCellValue(Double.parseDouble(row.get("loadteus").toString()));
//
//								cellTot = rowONB.createCell(countDis++);
//								cellTot.setCellStyle(diSTstyle);
//								cellTot.setCellValue(Double.parseDouble(row.get("loadtons").toString()));
//
//								onbm20 = 0;
//								onbm40 = 0;
//								onbm45 = 0;
//								onbd20 = 0;
//								onbr20 = 0;
//								onbimco20 = 0;
//								onbimco51 = 0;
//								onbflexi20 = 0;
//								onbimco40 = 0;
//								onbimco5140 = 0;
//								onbflexi40 = 0;
//								onbd40 = 0;
//								onbr40 = 0;
//								onbd45 = 0;
//								onbloadTeus = 0;
//								onbloadTons = 0;
//								onbslot = 0;
//
//								for (int x = 0; x < newList.size();) {
//									if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
//										newList.remove(x);
//									} else {
//										onbd20 = onbd20 + newList.get(x).getD20();
//										onbr20 = onbr20 + newList.get(x).getR20();
//										onbimco20 = onbimco20 + newList.get(x).getImco20();
//										onbimco51 = onbimco51 + newList.get(x).getImco5120();
//										onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
//										onbd40 = onbd40 + newList.get(x).getD40();
//										onbr40 = onbr40 + newList.get(x).getR40();
//										onbimco40 = onbimco40 + newList.get(x).getImco40();
//										onbimco5140 = onbimco5140 + newList.get(x).getImco514();
//										onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
//										onbd45 = onbd45 + newList.get(x).getD45();
//										onbm20 = onbm20 + newList.get(x).getM20();
//										onbm40 = onbm40 + newList.get(x).getM40();
//										onbm45 = onbm45 + newList.get(x).getM45();
//										onbslot = onbslot + newList.get(x).getSlotloss();
//										onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
//										onbloadTons = onbloadTons + newList.get(x).getLoadtons();
//
//										x++;
//									}
//
//								}
//								polid++;
//
//								rowCount = rowCount + 1;
//
//								rowONB = excelResultSheet.createRow((short) rowCount);
//
//								cellTot = rowONB.createCell(2);
//								cellTot.setCellStyle(oNBWordstyle);
//								cellTot.setCellValue("ROB");
//
//								cellTot = rowONB.createCell(3);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbd20 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbd20);
//									d20 = d20 + onbd20;
//								}
//
//								cellTot = rowONB.createCell(4);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbr20 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbr20);
//									r20 = r20 + onbr20;
//								}
//
//								cellTot = rowONB.createCell(5);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbimco20 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbimco20);
//									imco20 = imco20 + onbimco20;
//								}
//
//								cellTot = rowONB.createCell(6);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbimco51 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbimco51);
//									imco51 = imco51 + onbimco51;
//								}
//
//								cellTot = rowONB.createCell(7);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbflexi20 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbflexi20);
//									flexi = flexi + onbflexi20;
//								}
//
//								cellTot = rowONB.createCell(8);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbd40 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbd40);
//									d40 = d40 + onbd40;
//								}
//
//								cellTot = rowONB.createCell(9);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbr40 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbr40);
//									r40 = r40 + onbr40;
//								}
//
//								cellTot = rowONB.createCell(10);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbimco40 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbimco40);
//									imco40 = imco40 + onbimco40;
//								}
//
//								cellTot = rowONB.createCell(11);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbimco5140 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbimco5140);
//									imco5140 = imco5140 + onbimco5140;
//								}
//
//								cellTot = rowONB.createCell(12);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbflexi40 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbflexi40);
//									flexi4 = flexi4 + onbflexi40;
//								}
//
//								cellTot = rowONB.createCell(13);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbd45 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbd45);
//									d45 = d45 + onbd45;
//								}
//
//								cellTot = rowONB.createCell(14);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbm20 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbm20);
//									m20 = m20 + onbm20;
//									tempm20 = onbm20;
//								}
//
//								cellTot = rowONB.createCell(15);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbm40 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbm40);
//									m40 = m40 + onbm40;
//									tempm40 = onbm40;
//								}
//
//								cellTot = rowONB.createCell(16);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbm45 == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbm45);
//									m45 = m45 + onbm45;
//									tempm45 = onbm45;
//								}
//
//								cellTot = rowONB.createCell(17);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbslot == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbslot);
//									oog = oog + onbslot;
//								}
//
//								cellTot = rowONB.createCell(18);
//								cellTot.setCellStyle(ONBstyle);
//								if (onbloadTeus == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbloadTeus);
//									loadTeus = loadTeus + onbloadTeus;
//								}
//
//								cellTot = rowONB.createCell(19);
//								cellTot.setCellStyle(ONBTstyle);
//								if (onbloadTons == 0) {
//									cellTot.setCellValue("-");
//								} else {
//									cellTot.setCellValue(onbloadTons);
//									loadTons = loadTons + onbloadTons;
//								}
//
//								rowCount = rowCount + 1;
//								refId = 0;
//								onbm20 = 0;
//								onbm40 = 0;
//								onbm45 = 0;
//								onbd20 = 0;
//								onbr20 = 0;
//								onbimco20 = 0;
//								onbimco51 = 0;
//								onbflexi20 = 0;
//								onbimco40 = 0;
//								onbimco5140 = 0;
//								onbflexi40 = 0;
//								onbd40 = 0;
//								onbr40 = 0;
//								onbd45 = 0;
//								onbloadTeus = 0;
//								onbloadTons = 0;
//								onbslot = 0;
//								// First port discharge, next index has it
//								// loading either with values or zeros, so
//								// handled with continue in order to escape from
//								// the current row print.
								continue;
							}
						}

						int count = 0;

						if (pol.equalsIgnoreCase(row.get("pol").toString()) && polsq.equalsIgnoreCase(row.get("pol_seq").toString())
								&& !row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString())) {

							newBean = new DeadFreightProvisionReportBean();

							Row row0 = excelResultSheet.createRow((short) rowCount);
							if (refId == 0) {
								refId = rowCount;
							}
							Cell cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue(row.get("sailingdt").toString());
							saildate = row.get("sailingdt").toString();

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue(row.get("pol").toString());

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style3);
							cell.setCellValue(row.get("pod").toString());
							newBean.setPod(row.get("pod").toString());

							cell = row0.createCell(count++);
							if (row.get("d20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("d20").toString()));
								d20 = d20 + Double.parseDouble(row.get("d20").toString());
								newBean.setD20(Double.parseDouble(row.get("d20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbd20 = onbd20 +
								// Double.parseDouble(row.get("d20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("r20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("r20").toString()));
								r20 = r20 + Double.parseDouble(row.get("r20").toString());
								newBean.setR20(Double.parseDouble(row.get("r20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbr20 = onbr20 +
								// Double.parseDouble(row.get("r20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("imco_20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
								imco20 = imco20 + Double.parseDouble(row.get("imco_20").toString());
								newBean.setImco20(Double.parseDouble(row.get("imco_20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbimco20 = onbimco20 +
								// Double.parseDouble(row.get("imco_20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("imco51_20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
								imco51 = imco51 + Double.parseDouble(row.get("imco51_20").toString());
								newBean.setImco5120(Double.parseDouble(row.get("imco51_20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbimco51 = onbimco51 +
								// Double.parseDouble(row.get("imco51_20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("flexi_20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
								flexi = flexi + Double.parseDouble(row.get("flexi_20").toString());
								newBean.setFlexi20(Double.parseDouble(row.get("flexi_20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbflexi20 = onbflexi20 +
								// Double.parseDouble(row.get("flexi_20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("d40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("d40").toString()));
								d40 = d40 + Double.parseDouble(row.get("d40").toString());
								newBean.setD40(Double.parseDouble(row.get("d40").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbd40 = onbd40 +
								// Double.parseDouble(row.get("d40").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("r40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("r40").toString()));
								r40 = r40 + Double.parseDouble(row.get("r40").toString());
								newBean.setR40(Double.parseDouble(row.get("r40").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbr40 = onbr40 +
								// Double.parseDouble(row.get("r40").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("imco_40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
								imco40 = imco40 + Double.parseDouble(row.get("imco_40").toString());
								newBean.setImco40(Double.parseDouble(row.get("imco_40").toString()));
							}

							cell = row0.createCell(count++);
							if (row.get("imco51_40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
								imco5140 = imco5140 + Double.parseDouble(row.get("imco51_40").toString());
								newBean.setImco514(Double.parseDouble(row.get("imco51_40").toString()));
							}

							cell = row0.createCell(count++);
							if (row.get("flexi_40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
								flexi4 = flexi4 + Double.parseDouble(row.get("flexi_40").toString());
								newBean.setFlexi40(Double.parseDouble(row.get("flexi_40").toString()));
							}

							cell = row0.createCell(count++);
							if (row.get("d45").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("d45").toString()));
								d45 = d45 + Double.parseDouble(row.get("d45").toString());
								newBean.setD45(Double.parseDouble(row.get("d45").toString()));
							}

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("totladen").toString()));
							// ladenTotal = ladenTotal +
							// Double.parseDouble(row.get("totladen").toString());
							// newBean.setTotladen(Double.parseDouble(row.get("totladen").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbladenTotal = onbladenTotal +
							// Double.parseDouble(row.get("totladen").toString());
							// }

							cell = row0.createCell(count++);
							if (row.get("m20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("m20").toString()));
								m20 = m20 + Double.parseDouble(row.get("m20").toString());
								newBean.setM20(Double.parseDouble(row.get("m20").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbm20 = onbm20 +
								// Double.parseDouble(row.get("m20").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("m40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("m40").toString()));
								m40 = m40 + Double.parseDouble(row.get("m40").toString());
								newBean.setM40(Double.parseDouble(row.get("m40").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbm40 = onbm40 +
								// Double.parseDouble(row.get("m40").toString());
								// }
							}

							cell = row0.createCell(count++);
							if (row.get("m45").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("m45").toString()));
								m45 = m45 + Double.parseDouble(row.get("m45").toString());
								newBean.setM45(Double.parseDouble(row.get("m45").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbm45 = onbm45 +
								// Double.parseDouble(row.get("m45").toString());
								// }
							}

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("totempty").toString()));
							// emptTotal = emptTotal +
							// Double.parseDouble(row.get("totempty").toString());
							// newBean.setEmpttot(Double.parseDouble(row.get("totempty").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbemptTotal = onbemptTotal +
							// Double.parseDouble(row.get("totempty").toString());
							// }

							cell = row0.createCell(count++);
							if (row.get("slotloss").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
								oog = oog + (Double.parseDouble(row.get("slotloss").toString()));
								newBean.setSlotloss(Double.parseDouble(row.get("slotloss").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbslot = onbslot +
								// Double.parseDouble(row.get("slotloss").toString());
								// }
							}

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Double.parseDouble(row.get("loadteus").toString()));
							loadTeus = loadTeus + Double.parseDouble(row.get("loadteus").toString());
							newBean.setLoadteus(Double.parseDouble(row.get("loadteus").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbloadTeus = onbloadTeus +
							// Double.parseDouble(row.get("loadteus").toString());
							// }

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2T);
							cell.setCellValue(Double.parseDouble(row.get("loadtons").toString()));
							loadTons = loadTons + Double.parseDouble(row.get("loadtons").toString());
							newBean.setLoadtons(Double.parseDouble(row.get("loadtons").toString()));
							// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
							// {
							// onbloadTons = onbloadTons +
							// Double.parseDouble(row.get("loadtons").toString());
							// }

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("df_teus").toString()));
							//
							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							//// double dfTeus =
							// Double.parseDouble(row.get("df_teus").toString());
							//// double dfRate =
							// Double.parseDouble(row.get("dfrate").toString());
							// cell.setCellValue(Double.parseDouble(row.get("dfweight").toString()));
							// cell.setCellValue(dfTeus * dfRate);

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// cell = row0.createCell(count++);
							// cell.setCellStyle(my_style2);
							// cell.setCellValue(Double.parseDouble(row.get("dfrate").toString()));

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// laden 20
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// laden 40
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// Empty 20
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// Empty 40
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							// Reefer 20
							cell = row0.createCell(count++);
							if (row.get("reefer20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("reefer20").toString()));
								reefer20 = reefer20 + Double.parseDouble(row.get("reefer20").toString());
							}

							// Reefer 40
							cell = row0.createCell(count++);
							if (row.get("reefer40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("reefer40").toString()));
								reefer40 = reefer40 + Double.parseDouble(row.get("reefer40").toString());
							}

							// Imco 20
							cell = row0.createCell(count++);
							if (row.get("imco20") != null) {
								if (row.get("imco20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
									imco20tot = imco20tot + Double.parseDouble(row.get("imco20").toString());
								}
							} else {
								cell.setCellValue("0");
							}

							// cell = row0.createCell(count++);
							// if(row.get("imco20").toString().equals("0")) {
							// cell.setCellStyle(my_style3);
							// cell.setCellValue("-");
							// }else {
							// cell.setCellStyle(my_style2T);
							// cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
							// imco20tot = imco20tot +
							// Double.parseDouble(row.get("imco20").toString());
							// }

							// Imco 40
							cell = row0.createCell(count++);
							if (row.get("imco40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("imco40").toString()));
								imco40tot = imco40tot + Double.parseDouble(row.get("imco40").toString());
							}

							// Imco5.1 20
							cell = row0.createCell(count++);
							if (row.get("imco5120").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("imco5120").toString()));
								imco5120tot = imco5120tot + Double.parseDouble(row.get("imco5120").toString());
							}

							// Imco5.1 40
							cell = row0.createCell(count++);
							if (row.get("imco5140").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("imco5140").toString()));
								imco5140tot = imco5140tot + Double.parseDouble(row.get("imco5140").toString());
							}

							// Flexi 20
							cell = row0.createCell(count++);
							if (row.get("flexi20").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("flexi20").toString()));
								flexi20 = flexi20 + Double.parseDouble(row.get("flexi20").toString());
							}

							// Flexi 40
							cell = row0.createCell(count++);
							if (row.get("flexi40").toString().equals("0")) {
								cell.setCellStyle(my_style3);
								cell.setCellValue("-");
							} else {
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("flexi40").toString()));
								flexi40 = flexi40 + Double.parseDouble(row.get("flexi40").toString());
							}

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue("");

							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2T);
							cell.setCellValue(((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
									+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
									+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
									+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
									+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
									+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
									+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
									+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString()))));

							excSur = excSur + ((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
									+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
									+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
									+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
									+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
									+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
									+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
									+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString())));

							rowCount = rowCount + 1;

							// if(objBean.getBasedOn().equalsIgnoreCase("MARSALINER"))
							// {
							// allocTeus =
							// Double.parseDouble(row.get("gfs_teus").toString());
							// }else {
							// allocTeus =
							// Double.parseDouble(row.get("partners_teus").toString());
							// }
							allocTeus = Double.parseDouble(row.get("df_teus").toString());
							allocTon = Double.parseDouble(row.get("dfweight").toString());
							if (!row.get("ptr_teus").toString().equalsIgnoreCase("0")) {
								allocRate = Double.parseDouble(row.get("ptr_teus").toString());
							}
							laden20 = Double.parseDouble(row.get("d20rate").toString());
							laden40 = Double.parseDouble(row.get("d40rate").toString());
							empty20 = Double.parseDouble(row.get("m20rate").toString());
							empty40 = Double.parseDouble(row.get("m40rate").toString());

							newList.add(newBean);

						} else {
							// Total set
							count = 2;

							if (flag.isEmpty() && Integer.parseInt(row.get("pol_seq").toString()) != 1) {

								if (refId == rowCount - 1) {

								} else {
									excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 0, 0));
									excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 1, 1));
								}

								Row rowTotal = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalWordStyle);
								cellTot.setCellValue("Total");

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(d20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(r20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco51);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(flexi);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(d40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(r40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(imco5140);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(flexi4);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(d45);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(m20);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(m40);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(m45);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(oog);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(loadTeus);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellValue(loadTons);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellValue(allocTeus);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellValue(allocRate);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellFormula("U" + (rowCount + 1) + "*" + "V" + (rowCount + 1));

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyle);
								cellTot.setCellFormula("IF((S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")<=0,0," + "S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")");

								// Get the formula evaluator
								FormulaEvaluator evaluatorT = wb.getCreationHelper().createFormulaEvaluator();
								CellValue cellValueT = evaluatorT.evaluate(cellTot);
								TeusAmt = cellValueT.getNumberValue();

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellFormula("IF((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")<=0,0,ROUND((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1)
										+ ")/" + allocRate + ",0))");

								// Get the formula evaluator
								FormulaEvaluator evaluatorTO = wb.getCreationHelper().createFormulaEvaluator();
								CellValue cellValueTO = evaluatorTO.evaluate(cellTot);
								TonAmt = cellValueTO.getNumberValue();

								// cellTot = rowTotal.createCell(count++);
								// cellTot.setCellStyle(totalStyle);
								// cellTot.setCellValue(allocRate);

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellFormula("MAX(X" + (rowCount + 1) + ":Y" + (rowCount + 1) + ")");

								// Get the formula evaluator
								FormulaEvaluator evaluatortot = wb.getCreationHelper().createFormulaEvaluator();
								CellValue cellValuetot = evaluatortot.evaluate(cellTot);
								billExcess = billExcess + cellValuetot.getNumberValue();

								// laden 20
								Cell cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(laden20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// laden 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(laden40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Empty 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(empty20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Empty 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(empty40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Reefer 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(reefer20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Reefer 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(reefer40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco20tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco40tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco5.1 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco5120tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Imco5.1 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(imco5140tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Flexi 20
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(flexi20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								// Flexi 40
								cell = rowTotal.createCell(count++);
								cell.setCellStyle(totalStyleT);
								cell.setCellValue(flexi40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								if (TonAmt > TeusAmt) {
									cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
								} else {
									if (((tempm20 == m20 && m20 != 0) || (tempm40 == m40 && m40 != 0) || (tempm45 == m45 && m45 != 0)) || (m20 != 0 || m40 != 0 || m45 != 0)) {
//										if (billExcess < m20 && (m40 == 0 && m45 == 0)) {
//										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//									} else if (billExcess < m40 && (m20 == 0)) {
//										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//									} else if (TonAmt==0 && TeusAmt > 0 ){
//										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//									}else {
//										cellTot.setCellFormula("IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O" + (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2"
//												+ " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1) + "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+((("
//												+ "P" + (rowCount + 1) + ")+(" + "Q" + (rowCount + 1) + "))*" + "AD" + (rowCount + 1) + ")),0)");
										
										cellTot.setCellFormula("IF((O" + (rowCount + 1) + "+(P" + (rowCount + 1) + "*2) + (Q" + (rowCount + 1) + "*2) > Z" + (rowCount + 1) + "),Z"
												+ (rowCount + 1) + " * AC" + (rowCount + 1) + ",IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O"
												+ (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2" + " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1)
												+ "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+(((" + "P" + (rowCount + 1) + "*2)+(" + "Q" + (rowCount + 1) + "*2))*"
												+ "AD" + (rowCount + 1) + ")),0))");
//									}
									} else {
										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
									}
								}

								cellTot = rowTotal.createCell(count++);
								cellTot.setCellStyle(totalStyleT);
								cellTot.setCellValue(excSur);
								surcharge = surcharge + excSur;

							}

//							if (row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString()) || row.get("pod").toString().equalsIgnoreCase("-")) {

//								if (row.get("flag").toString().equalsIgnoreCase("dish")) {
//									
//									// Current voyage Discharge Set
//									if (Integer.parseInt(row.get("pol_seq").toString()) != 1) {
//										rowCount = rowCount + 1;
//										flag = "N";
//										saildate = row.get("sailingdt").toString();
//									}
//
//									int countDis = 1;
//
//									Row rowONB = excelResultSheet.createRow((short) rowCount);
//
//									Cell cellTot = rowONB.createCell(countDis++);
//									cellTot.setCellStyle(diSWordstyle);
//									cellTot.setCellValue(row.get("pol").toString());
//
//									cellTot = rowONB.createCell(countDis++);
//									cellTot.setCellStyle(diSWordstyle);
//									cellTot.setCellValue("Discharge");
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("d20").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("d20").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("r20").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("r20").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("imco_20").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("imco51_20").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("flexi_20").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("d40").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("d40").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("r40").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("r40").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("imco_40").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("imco51_40").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("flexi_40").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("d45").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("d45").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("m20").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("m20").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("m40").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("m40").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("m45").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("m45").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									if (row.get("slotloss").toString().equals("0")) {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellStyle(diSstyle);
//										cellTot.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
//									}
//
//									cellTot = rowONB.createCell(countDis++);
//									cellTot.setCellStyle(diSTstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("loadteus").toString()));
//
//									cellTot = rowONB.createCell(countDis++);
//									cellTot.setCellStyle(diSTstyle);
//									cellTot.setCellValue(Double.parseDouble(row.get("loadtons").toString()));
//
//								    rowCount = rowCount + 2;
//
//									m20 = 0;
//									m40 = 0;
//									m45 = 0;
//									d20 = 0;
//									r20 = 0;
//									imco20 = 0;
//									imco40 = 0;
//									imco51 = 0;
//									imco5140 = 0;
//									flexi = 0;
//									flexi4 = 0;
//									d40 = 0;
//									r40 = 0;
//									d45 = 0;
//									oog = 0;
//									loadTeus = 0;
//									loadTons = 0;
//									allocTeus = 0;
//									allocTon = 0;
//									laden20 = 0;
//									laden40 = 0;
//									empty20 = 0;
//									empty40 = 0;
//									reefer20 = 0;
//									reefer40 = 0;
//									imco20tot = 0;
//									imco40tot = 0;
//									imco5120tot = 0;
//									imco5140tot = 0;
//									flexi20 = 0;
//									flexi40 = 0;
									excSur = 0;
//									tempm20 = 0;
//									tempm40 = 0;
//									tempm45 = 0;
//									TeusAmt = 0;
//									TonAmt = 0;
//
//									onbm20 = 0;
//									onbm40 = 0;
//									onbm45 = 0;
//									onbd20 = 0;
//									onbr20 = 0;
//									onbimco20 = 0;
//									onbimco51 = 0;
//									onbflexi20 = 0;
//									onbimco40 = 0;
//									onbimco5140 = 0;
//									onbflexi40 = 0;
//									onbd40 = 0;
//									onbr40 = 0;
//									onbd45 = 0;
//									onbloadTeus = 0;
//									onbloadTons = 0;
//									onbslot = 0;
//
//									if (!pol1.equalsIgnoreCase(row.get("pol").toString())) {
//
//										for (int x = 0; x < newList.size();) {
//											if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
//												newList.remove(x);
//											} else {
//												onbd20 = onbd20 + newList.get(x).getD20();
//												onbr20 = onbr20 + newList.get(x).getR20();
//												onbimco20 = onbimco20 + newList.get(x).getImco20();
//												onbimco51 = onbimco51 + newList.get(x).getImco5120();
//												onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
//												onbd40 = onbd40 + newList.get(x).getD40();
//												onbr40 = onbr40 + newList.get(x).getR40();
//												onbimco40 = onbimco40 + newList.get(x).getImco40();
//												onbimco5140 = onbimco5140 + newList.get(x).getImco514();
//												onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
//												onbd45 = onbd45 + newList.get(x).getD45();
//												onbm20 = onbm20 + newList.get(x).getM20();
//												onbm40 = onbm40 + newList.get(x).getM40();
//												onbm45 = onbm45 + newList.get(x).getM45();
//												onbslot = onbslot + newList.get(x).getSlotloss();
//												onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
//												onbloadTons = onbloadTons + newList.get(x).getLoadtons();
//
//												x++;
//											}
//
//										}
//
//										polid++;
//
//									} else {
//
//										for (int x = 0; x < newList.size();) {
//											
//											if(!pollist[polid-1].equalsIgnoreCase((Integer.parseInt(row.get("pol_seq").toString()))+"-"+row.get("pol").toString())){
//
//											if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
//												newList.remove(x);
//											} else {
//												onbd20 = onbd20 + newList.get(x).getD20();
//												onbr20 = onbr20 + newList.get(x).getR20();
//												onbimco20 = onbimco20 + newList.get(x).getImco20();
//												onbimco51 = onbimco51 + newList.get(x).getImco5120();
//												onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
//												onbd40 = onbd40 + newList.get(x).getD40();
//												onbr40 = onbr40 + newList.get(x).getR40();
//												onbimco40 = onbimco40 + newList.get(x).getImco40();
//												onbimco5140 = onbimco5140 + newList.get(x).getImco514();
//												onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
//												onbd45 = onbd45 + newList.get(x).getD45();
//												onbm20 = onbm20 + newList.get(x).getM20();
//												onbm40 = onbm40 + newList.get(x).getM40();
//												onbm45 = onbm45 + newList.get(x).getM45();
//												onbslot = onbslot + newList.get(x).getSlotloss();
//												onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
//												onbloadTons = onbloadTons + newList.get(x).getLoadtons();
//
//												x++;
//											}
//											}else {
//												onbd20 = onbd20 + newList.get(x).getD20();
//												onbr20 = onbr20 + newList.get(x).getR20();
//												onbimco20 = onbimco20 + newList.get(x).getImco20();
//												onbimco51 = onbimco51 + newList.get(x).getImco5120();
//												onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
//												onbd40 = onbd40 + newList.get(x).getD40();
//												onbr40 = onbr40 + newList.get(x).getR40();
//												onbimco40 = onbimco40 + newList.get(x).getImco40();
//												onbimco5140 = onbimco5140 + newList.get(x).getImco514();
//												onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
//												onbd45 = onbd45 + newList.get(x).getD45();
//												onbm20 = onbm20 + newList.get(x).getM20();
//												onbm40 = onbm40 + newList.get(x).getM40();
//												onbm45 = onbm45 + newList.get(x).getM45();
//												onbslot = onbslot + newList.get(x).getSlotloss();
//												onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
//												onbloadTons = onbloadTons + newList.get(x).getLoadtons();
//
//												x++;
//											}
//
//										}
//									}
//
//									rowONB = excelResultSheet.createRow((short) rowCount);
//
//									cellTot = rowONB.createCell(2);
//									cellTot.setCellStyle(oNBWordstyle);
//									cellTot.setCellValue("ROB");
//
//									cellTot = rowONB.createCell(3);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbd20 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbd20);
//										d20 = d20 + onbd20;
//									}
//
//									cellTot = rowONB.createCell(4);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbr20 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbr20);
//										r20 = r20 + onbr20;
//									}
//
//									cellTot = rowONB.createCell(5);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbimco20 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbimco20);
//										imco20 = imco20 + onbimco20;
//									}
//
//									cellTot = rowONB.createCell(6);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbimco51 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbimco51);
//										imco51 = imco51 + onbimco51;
//									}
//
//									cellTot = rowONB.createCell(7);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbflexi20 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbflexi20);
//										flexi = flexi + onbflexi20;
//									}
//
//									cellTot = rowONB.createCell(8);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbd40 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbd40);
//										d40 = d40 + onbd40;
//									}
//
//									cellTot = rowONB.createCell(9);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbr40 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbr40);
//										r40 = r40 + onbr40;
//									}
//
//									cellTot = rowONB.createCell(10);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbimco40 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbimco40);
//										imco40 = imco40 + onbimco40;
//									}
//
//									cellTot = rowONB.createCell(11);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbimco5140 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbimco5140);
//										imco5140 = imco5140 + onbimco5140;
//									}
//
//									cellTot = rowONB.createCell(12);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbflexi40 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbflexi40);
//										flexi4 = flexi4 + onbflexi40;
//									}
//
//									cellTot = rowONB.createCell(13);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbd45 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbd45);
//										d45 = d45 + onbd45;
//									}
//
//									cellTot = rowONB.createCell(14);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbm20 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbm20);
//										m20 = m20 + onbm20;
//										tempm20 = onbm20;
//									}
//
//									cellTot = rowONB.createCell(15);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbm40 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbm40);
//										m40 = m40 + onbm40;
//										tempm40 = onbm40;
//									}
//
//									cellTot = rowONB.createCell(16);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbm45 == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbm45);
//										m45 = m45 + onbm45;
//										tempm45 = onbm45;
//									}
//
//									cellTot = rowONB.createCell(17);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbslot == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbslot);
//										oog = oog + onbslot;
//									}
//
//									cellTot = rowONB.createCell(18);
//									cellTot.setCellStyle(ONBstyle);
//									if (onbloadTeus == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbloadTeus);
//										loadTeus = loadTeus + onbloadTeus;
//									}
//
//									cellTot = rowONB.createCell(19);
//									cellTot.setCellStyle(ONBTstyle);
//									if (onbloadTons == 0) {
//										cellTot.setCellValue("-");
//									} else {
//										cellTot.setCellValue(onbloadTons);
//										loadTons = loadTons + onbloadTons;
//									}
//
//									count = 0;
//									rowCount = rowCount + 1;
//									refId = 0;
//									onbm20 = 0;
//									onbm40 = 0;
//									onbm45 = 0;
//									onbd20 = 0;
//									onbr20 = 0;
//									onbimco20 = 0;
//									onbimco51 = 0;
//									onbflexi20 = 0;
//									onbimco40 = 0;
//									onbimco5140 = 0;
//									onbflexi40 = 0;
//									onbd40 = 0;
//									onbr40 = 0;
//									onbd45 = 0;
//									onbloadTeus = 0;
//									onbloadTons = 0;
//									onbslot = 0;
//
//									newBean = new DeadFreightProvisionReportBean();
//									Row row0 = excelResultSheet.createRow((short) rowCount);
//									if (refId == 0) {
//										refId = rowCount;
//									}
//
//									Cell cell = row0.createCell(count++);
//									cell.setCellStyle(my_style3);
//									cell.setCellValue(row.get("sailingdt").toString());
//									saildate = row.get("sailingdt").toString();
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style3);
//									cell.setCellValue(row.get("pol").toString());
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style3);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									// laden 20
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									// laden 40
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									// Empty 20
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									// Empty 40
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									// Reefer 20
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Reefer 40
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Imco 20
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Imco 40
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Imco5.1 20
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Imco5.1 40
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Flexi 20
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									// Flexi 40
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue("");
//
//									cell = row0.createCell(count++);
//									cell.setCellStyle(my_style2);
//									cell.setCellValue(0);
//
//									excSur = excSur + ((Double.parseDouble(row.get("r20").toString()) * Double.parseDouble(row.get("reefer20").toString()))
//											+ (Double.parseDouble(row.get("r20").toString()) * Double.parseDouble(row.get("reefer40").toString()))
//											+ (Double.parseDouble(row.get("imco_20").toString()) * Double.parseDouble(row.get("imco20").toString()))
//											+ (Double.parseDouble(row.get("imco_40").toString()) * Double.parseDouble(row.get("imco40").toString()))
//											+ (Double.parseDouble(row.get("imco51_20").toString()) * Double.parseDouble(row.get("imco5120").toString()))
//											+ (Double.parseDouble(row.get("imco51_40").toString()) * Double.parseDouble(row.get("imco5140").toString()))
//											+ (Double.parseDouble(row.get("flexi_20").toString()) * Double.parseDouble(row.get("flexi20").toString()))
//											+ (Double.parseDouble(row.get("flexi_40").toString()) * Double.parseDouble(row.get("flexi40").toString())));
//
//									rowCount = rowCount + 1;
//
//									allocTeus = Double.parseDouble(row.get("df_teus").toString());
//									allocTon = Double.parseDouble(row.get("dfweight").toString());
//
//									if (!row.get("ptr_teus").toString().equalsIgnoreCase("0")) {
//										allocRate = Double.parseDouble(row.get("ptr_teus").toString());
//									}
//
//									laden20 = Double.parseDouble(row.get("d20rate").toString());
//									laden40 = Double.parseDouble(row.get("d40rate").toString());
//									empty20 = Double.parseDouble(row.get("m20rate").toString());
//									empty40 = Double.parseDouble(row.get("m40rate").toString());
//									flexi40 = Double.parseDouble(row.get("flexi40").toString());
//									flexi20 = Double.parseDouble(row.get("flexi20").toString());
//									imco5140tot = Double.parseDouble(row.get("imco5140").toString());
//									imco5120tot = Double.parseDouble(row.get("imco5120").toString());
//									imco40tot = Double.parseDouble(row.get("imco40").toString());
//									imco20tot = Double.parseDouble(row.get("imco20").toString());
//									reefer40 = Double.parseDouble(row.get("reefer40").toString());
//									reefer20 = Double.parseDouble(row.get("reefer20").toString());
//
//									if (refId == rowCount - 1) {
//
//									} else {
//										excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 0, 0));
//										excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 1, 1));
//									}
//
//									count = 2;
//
//									Row rowTotal = excelResultSheet.createRow((short) rowCount);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalWordStyle);
//									cellTot.setCellValue("Total");
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(d20);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(r20);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(imco20);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(imco51);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(flexi);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(d40);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(r40);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(imco40);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(imco5140);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(flexi4);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(d45);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(m20);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(m40);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(m45);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(oog);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(loadTeus);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									cellTot.setCellValue(loadTons);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellValue(allocTeus);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									cellTot.setCellValue(allocRate);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									cellTot.setCellFormula("U" + (rowCount + 1) + "*" + "V" + (rowCount + 1));
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyle);
//									cellTot.setCellFormula(
//											"IF((S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")<=0,0," + "S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")");
//
//									// Get the formula evaluator
//									FormulaEvaluator evaluatorT = wb.getCreationHelper().createFormulaEvaluator();
//									CellValue cellValueT = evaluatorT.evaluate(cellTot);
//									TeusAmt = cellValueT.getNumberValue();
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									cellTot.setCellFormula("IF((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")<=0,0,ROUND((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1)
//											+ ")/" + allocRate + ",0))");
//
//									// Get the formula evaluator
//									FormulaEvaluator evaluatorTO = wb.getCreationHelper().createFormulaEvaluator();
//									CellValue cellValueTO = evaluatorTO.evaluate(cellTot);
//									TonAmt = cellValueTO.getNumberValue();
//
//									// cellTot = rowTotal.createCell(count++);
//									// cellTot.setCellStyle(totalStyle);
//									// cellTot.setCellValue(allocRate);
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									cellTot.setCellFormula("MAX(X" + (rowCount + 1) + ":Y" + (rowCount + 1) + ")");
//
//									// Get the formula evaluator
//									FormulaEvaluator evaluatortot = wb.getCreationHelper().createFormulaEvaluator();
//									CellValue cellValuetot = evaluatortot.evaluate(cellTot);
//									billExcess = billExcess + cellValuetot.getNumberValue();
//
//									// laden 20
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(laden20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// laden 40
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(laden40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Empty 20
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(empty20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Empty 40
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(empty40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Reefer 20
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(reefer20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Reefer 40
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(reefer40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Imco 20
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(imco20tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Imco 40
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(imco40tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Imco5.1 20
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(imco5120tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Imco5.1 40
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(imco5140tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Flexi 20
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(flexi20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									// Flexi 40
//									cell = rowTotal.createCell(count++);
//									cell.setCellStyle(totalStyleT);
//									cell.setCellValue(flexi40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									if (TonAmt > TeusAmt) {
//										cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//									} else {
//										if (((tempm20 == m20 && m20 != 0) || (tempm40 == m40 && m40 != 0) || (tempm45 == m45 && m45 != 0)) || (m20 != 0 || m40 != 0 || m45 != 0)) {
//											if (billExcess < m20 && (m40 == 0 && m45 == 0)) {
//												cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//											} else if (billExcess < m40 && (m20 == 0)) {
//												cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//											} else if (TonAmt==0 && TeusAmt > 0 ){
//												cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//											}else {
//												cellTot.setCellFormula("IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O" + (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2"
//														+ " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1) + "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+((("
//														+ "P" + (rowCount + 1) + ")+(" + "Q" + (rowCount + 1) + "))*" + "AD" + (rowCount + 1) + ")),0)");
//											}
//										} else {
//											cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//										}
//									}
//
//									cellTot = rowTotal.createCell(count++);
//									cellTot.setCellStyle(totalStyleT);
//									cellTot.setCellValue(excSur);
//									surcharge = surcharge + excSur;
//
//									flag = "N";
//									Totalflag = true;
//									saildate = row.get("sailingdt").toString();
//
//								
//
//								}

//							} else {

								rowCount = rowCount + 2;

								m20 = 0;
								m40 = 0;
								m45 = 0;
								d20 = 0;
								r20 = 0;
								imco20 = 0;
								imco40 = 0;
								imco51 = 0;
								imco5140 = 0;
								flexi = 0;
								flexi4 = 0;
								d40 = 0;
								r40 = 0;
								d45 = 0;
								oog = 0;
								loadTeus = 0;
								loadTons = 0;
								allocTeus = 0;
								allocTon = 0;
								laden20 = 0;
								laden40 = 0;
								empty20 = 0;
								empty40 = 0;
								reefer20 = 0;
								reefer40 = 0;
								imco20tot = 0;
								imco40tot = 0;
								imco5120tot = 0;
								imco5140tot = 0;
								flexi20 = 0;
								flexi40 = 0;
								excSur = 0;
								tempm20 = 0;
								tempm40 = 0;
								tempm45 = 0;
								TeusAmt = 0;
								TonAmt = 0;

//								if (!pol1.equalsIgnoreCase(row.get("pol").toString())) {
									
								for (int x = 0; x < newList.size();) {
									if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
										newList.remove(x);
									} else {
										onbd20 = onbd20 + newList.get(x).getD20();
										onbr20 = onbr20 + newList.get(x).getR20();
										onbimco20 = onbimco20 + newList.get(x).getImco20();
										onbimco51 = onbimco51 + newList.get(x).getImco5120();
										onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
										onbd40 = onbd40 + newList.get(x).getD40();
										onbr40 = onbr40 + newList.get(x).getR40();
										onbimco40 = onbimco40 + newList.get(x).getImco40();
										onbimco5140 = onbimco5140 + newList.get(x).getImco514();
										onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
										onbd45 = onbd45 + newList.get(x).getD45();
										onbm20 = onbm20 + newList.get(x).getM20();
										onbm40 = onbm40 + newList.get(x).getM40();
										onbm45 = onbm45 + newList.get(x).getM45();
										onbslot = onbslot + newList.get(x).getSlotloss();
										onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
										onbloadTons = onbloadTons + newList.get(x).getLoadtons();

										x++;
									}

								}
								
									polid++;
//								} else {
//									
//									for (int x = 0; x < newList.size();) {
//										
//										if(!pollist[polid-1].equalsIgnoreCase((Integer.parseInt(row.get("pol_seq").toString()))+"-"+row.get("pol").toString())){
//
//										if (pollist[polid].equalsIgnoreCase(newList.get(x).getPod())) {
//											newList.remove(x);
//										} else {
//											onbd20 = onbd20 + newList.get(x).getD20();
//											onbr20 = onbr20 + newList.get(x).getR20();
//											onbimco20 = onbimco20 + newList.get(x).getImco20();
//											onbimco51 = onbimco51 + newList.get(x).getImco5120();
//											onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
//											onbd40 = onbd40 + newList.get(x).getD40();
//											onbr40 = onbr40 + newList.get(x).getR40();
//											onbimco40 = onbimco40 + newList.get(x).getImco40();
//											onbimco5140 = onbimco5140 + newList.get(x).getImco514();
//											onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
//											onbd45 = onbd45 + newList.get(x).getD45();
//											onbm20 = onbm20 + newList.get(x).getM20();
//											onbm40 = onbm40 + newList.get(x).getM40();
//											onbm45 = onbm45 + newList.get(x).getM45();
//											onbslot = onbslot + newList.get(x).getSlotloss();
//											onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
//											onbloadTons = onbloadTons + newList.get(x).getLoadtons();
//
//											x++;
//										}
//										}else {
//											onbd20 = onbd20 + newList.get(x).getD20();
//											onbr20 = onbr20 + newList.get(x).getR20();
//											onbimco20 = onbimco20 + newList.get(x).getImco20();
//											onbimco51 = onbimco51 + newList.get(x).getImco5120();
//											onbflexi20 = onbflexi20 + newList.get(x).getFlexi20();
//											onbd40 = onbd40 + newList.get(x).getD40();
//											onbr40 = onbr40 + newList.get(x).getR40();
//											onbimco40 = onbimco40 + newList.get(x).getImco40();
//											onbimco5140 = onbimco5140 + newList.get(x).getImco514();
//											onbflexi40 = onbflexi40 + newList.get(x).getFlexi40();
//											onbd45 = onbd45 + newList.get(x).getD45();
//											onbm20 = onbm20 + newList.get(x).getM20();
//											onbm40 = onbm40 + newList.get(x).getM40();
//											onbm45 = onbm45 + newList.get(x).getM45();
//											onbslot = onbslot + newList.get(x).getSlotloss();
//											onbloadTeus = onbloadTeus + newList.get(x).getLoadteus();
//											onbloadTons = onbloadTons + newList.get(x).getLoadtons();
//
//											x++;
//										}
//
//									}
//									
//								}

								Row rowONB = excelResultSheet.createRow((short) rowCount);

								Cell cellTot = rowONB.createCell(2);
								cellTot.setCellStyle(oNBWordstyle);
								cellTot.setCellValue("ROB");

								cellTot = rowONB.createCell(3);
								cellTot.setCellStyle(ONBstyle);
								if (onbd20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd20);
									d20 = d20 + onbd20;
								}

								cellTot = rowONB.createCell(4);
								cellTot.setCellStyle(ONBstyle);
								if (onbr20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr20);
									r20 = r20 + onbr20;
								}

								cellTot = rowONB.createCell(5);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco20);
									imco20 = imco20 + onbimco20;
								}

								cellTot = rowONB.createCell(6);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco51 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco51);
									imco51 = imco51 + onbimco51;
								}

								cellTot = rowONB.createCell(7);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi20);
									flexi = flexi + onbflexi20;
								}

								cellTot = rowONB.createCell(8);
								cellTot.setCellStyle(ONBstyle);
								if (onbd40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd40);
									d40 = d40 + onbd40;
								}

								cellTot = rowONB.createCell(9);
								cellTot.setCellStyle(ONBstyle);
								if (onbr40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbr40);
									r40 = r40 + onbr40;
								}

								cellTot = rowONB.createCell(10);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco40);
									imco40 = imco40 + onbimco40;
								}

								cellTot = rowONB.createCell(11);
								cellTot.setCellStyle(ONBstyle);
								if (onbimco5140 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbimco5140);
									imco5140 = imco5140 + onbimco5140;
								}

								cellTot = rowONB.createCell(12);
								cellTot.setCellStyle(ONBstyle);
								if (onbflexi40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbflexi40);
									flexi4 = flexi4 + onbflexi40;
								}

								cellTot = rowONB.createCell(13);
								cellTot.setCellStyle(ONBstyle);
								if (onbd45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbd45);
									d45 = d45 + onbd45;
								}

								cellTot = rowONB.createCell(14);
								cellTot.setCellStyle(ONBstyle);
								if (onbm20 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm20);
									m20 = m20 + onbm20;
									tempm20 = onbm20;
								}

								cellTot = rowONB.createCell(15);
								cellTot.setCellStyle(ONBstyle);
								if (onbm40 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm40);
									m40 = m40 + onbm40;
									tempm40 = onbm40;
								}

								cellTot = rowONB.createCell(16);
								cellTot.setCellStyle(ONBstyle);
								if (onbm45 == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbm45);
									m45 = m45 + onbm45;
									tempm45 = onbm45;
								}

								cellTot = rowONB.createCell(17);
								cellTot.setCellStyle(ONBstyle);
								if (onbslot == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbslot);
									oog = oog + onbslot;
								}

								cellTot = rowONB.createCell(18);
								cellTot.setCellStyle(ONBstyle);
								if (onbloadTeus == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTeus);
									loadTeus = loadTeus + onbloadTeus;
								}

								cellTot = rowONB.createCell(19);
								cellTot.setCellStyle(ONBTstyle);
								if (onbloadTons == 0) {
									cellTot.setCellValue("-");
								} else {
									cellTot.setCellValue(onbloadTons);
									loadTons = loadTons + onbloadTons;
								}

								count = 0;
								rowCount = rowCount + 1;
								refId = 0;
								onbm20 = 0;
								onbm40 = 0;
								onbm45 = 0;
								onbd20 = 0;
								onbr20 = 0;
								onbimco20 = 0;
								onbimco51 = 0;
								onbflexi20 = 0;
								onbimco40 = 0;
								onbimco5140 = 0;
								onbflexi40 = 0;
								onbd40 = 0;
								onbr40 = 0;
								onbd45 = 0;
								onbloadTeus = 0;
								onbloadTons = 0;
								onbslot = 0;

								newBean = new DeadFreightProvisionReportBean();
								Row row0 = excelResultSheet.createRow((short) rowCount);
								if (refId == 0) {
									refId = rowCount;
								}

								Cell cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue(row.get("sailingdt").toString());
								saildate = row.get("sailingdt").toString();

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue(row.get("pol").toString());

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style3);
								cell.setCellValue(row.get("pod").toString());
								newBean.setPod(row.get("pod").toString());

								cell = row0.createCell(count++);
								if (row.get("d20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("d20").toString()));
									d20 = d20 + Double.parseDouble(row.get("d20").toString());
									newBean.setD20(Double.parseDouble(row.get("d20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbd20 = onbd20 +
									// Double.parseDouble(row.get("d20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("r20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("r20").toString()));
									r20 = r20 + Double.parseDouble(row.get("r20").toString());
									newBean.setR20(Double.parseDouble(row.get("r20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbr20 = onbr20 +
									// Double.parseDouble(row.get("r20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("imco_20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco_20").toString()));
									imco20 = imco20 + Double.parseDouble(row.get("imco_20").toString());
									newBean.setImco20(Double.parseDouble(row.get("imco_20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbimco20 = onbimco20 +
									// Double.parseDouble(row.get("imco_20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("imco51_20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco51_20").toString()));
									imco51 = imco51 + Double.parseDouble(row.get("imco51_20").toString());
									newBean.setImco5120(Double.parseDouble(row.get("imco51_20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbimco51 = onbimco51 +
									// Double.parseDouble(row.get("imco51_20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("flexi_20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("flexi_20").toString()));
									flexi = flexi + Double.parseDouble(row.get("flexi_20").toString());
									newBean.setFlexi20(Double.parseDouble(row.get("flexi_20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbflexi20 = onbflexi20 +
									// Double.parseDouble(row.get("flexi_20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("d40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("d40").toString()));
									d40 = d40 + Double.parseDouble(row.get("d40").toString());
									newBean.setD40(Double.parseDouble(row.get("d40").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbd40 = onbd40 +
									// Double.parseDouble(row.get("d40").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("r40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("r40").toString()));
									r40 = r40 + Double.parseDouble(row.get("r40").toString());
									newBean.setR40(Double.parseDouble(row.get("r40").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbr40 = onbr40 +
									// Double.parseDouble(row.get("r40").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("imco_40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco_40").toString()));
									imco40 = imco40 + Double.parseDouble(row.get("imco_40").toString());
									newBean.setImco40(Double.parseDouble(row.get("imco_40").toString()));
								}

								cell = row0.createCell(count++);
								if (row.get("imco51_40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("imco51_40").toString()));
									imco5140 = imco5140 + Double.parseDouble(row.get("imco51_40").toString());
									newBean.setImco514(Double.parseDouble(row.get("imco51_40").toString()));
								}

								cell = row0.createCell(count++);
								if (row.get("flexi_40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("flexi_40").toString()));
									flexi4 = flexi4 + Double.parseDouble(row.get("flexi_40").toString());
									newBean.setFlexi40(Double.parseDouble(row.get("flexi_40").toString()));
								}

								cell = row0.createCell(count++);
								if (row.get("d45").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("d45").toString()));
									d45 = d45 + Double.parseDouble(row.get("d45").toString());
									newBean.setD45(Double.parseDouble(row.get("d45").toString()));
								}

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("totladen").toString()));
								// ladenTotal = ladenTotal +
								// Double.parseDouble(row.get("totladen").toString());
								// newBean.setTotladen(Double.parseDouble(row.get("totladen").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbladenTotal = onbladenTotal +
								// Double.parseDouble(row.get("totladen").toString());
								// }

								cell = row0.createCell(count++);
								if (row.get("m20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("m20").toString()));
									m20 = m20 + Double.parseDouble(row.get("m20").toString());
									newBean.setM20(Double.parseDouble(row.get("m20").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbm20 = onbm20 +
									// Double.parseDouble(row.get("m20").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("m40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("m40").toString()));
									m40 = m40 + Double.parseDouble(row.get("m40").toString());
									newBean.setM40(Double.parseDouble(row.get("m40").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbm40 = onbm40 +
									// Double.parseDouble(row.get("m40").toString());
									// }
								}

								cell = row0.createCell(count++);
								if (row.get("m45").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("m45").toString()));
									m45 = m45 + Double.parseDouble(row.get("m45").toString());
									newBean.setM45(Double.parseDouble(row.get("m45").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbm45 = onbm45 +
									// Double.parseDouble(row.get("m45").toString());
									// }
								}

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("totempty").toString()));
								// emptTotal = emptTotal +
								// Double.parseDouble(row.get("totempty").toString());
								// newBean.setEmpttot(Double.parseDouble(row.get("totempty").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbemptTotal = onbemptTotal +
								// Double.parseDouble(row.get("totempty").toString());
								// }

								cell = row0.createCell(count++);
								if (row.get("slotloss").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2);
									cell.setCellValue(Double.parseDouble(row.get("slotloss").toString()));
									oog = oog + (Double.parseDouble(row.get("slotloss").toString()));
									newBean.setSlotloss(Double.parseDouble(row.get("slotloss").toString()));
									// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
									// {
									// onbslot = onbslot +
									// Double.parseDouble(row.get("slotloss").toString());
									// }
								}

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue(Double.parseDouble(row.get("loadteus").toString()));
								loadTeus = loadTeus + Double.parseDouble(row.get("loadteus").toString());
								newBean.setLoadteus(Double.parseDouble(row.get("loadteus").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbloadTeus = onbloadTeus +
								// Double.parseDouble(row.get("loadteus").toString());
								// }

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2T);
								cell.setCellValue(Double.parseDouble(row.get("loadtons").toString()));
								loadTons = loadTons + Double.parseDouble(row.get("loadtons").toString());
								newBean.setLoadtons(Double.parseDouble(row.get("loadtons").toString()));
								// if(!pollist[polid].equalsIgnoreCase(row.get("pod").toString()))
								// {
								// onbloadTons = onbloadTons +
								// Double.parseDouble(row.get("loadtons").toString());
								// }

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("df_teus").toString()));
								//
								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								//// double dfTeus =
								// Double.parseDouble(row.get("df_teus").toString());
								//// double dfRate =
								// Double.parseDouble(row.get("dfrate").toString());
								// cell.setCellValue(Double.parseDouble(row.get("dfweight").toString()));

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// cell = row0.createCell(count++);
								// cell.setCellStyle(my_style2);
								// cell.setCellValue(Double.parseDouble(row.get("dfrate").toString()));

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// laden 20
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// laden 40
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// Empty 20
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// Empty 40
								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								// Reefer 20
								cell = row0.createCell(count++);
								if (row.get("reefer20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("reefer20").toString()));
									reefer20 = reefer20 + Double.parseDouble(row.get("reefer20").toString());
								}

								// Reefer 40
								cell = row0.createCell(count++);
								if (row.get("reefer40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("reefer40").toString()));
									reefer40 = reefer40 + Double.parseDouble(row.get("reefer40").toString());
								}

								// Imco 20
								cell = row0.createCell(count++);
								if (row.get("imco20") != null) {
									if (row.get("imco20").toString().equals("0")) {
										cell.setCellStyle(my_style3);
										cell.setCellValue("-");
									} else {
										cell.setCellStyle(my_style2T);
										cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
										imco20tot = imco20tot + Double.parseDouble(row.get("imco20").toString());
									}
								} else {
									cell.setCellValue("0");
								}
								// cell = row0.createCell(count++);
								// if(row.get("imco20").toString().equals("0"))
								// {
								// cell.setCellStyle(my_style3);
								// cell.setCellValue("-");
								// }else {
								// cell.setCellStyle(my_style2T);
								// cell.setCellValue(Double.parseDouble(row.get("imco20").toString()));
								// imco20tot = imco20tot +
								// Double.parseDouble(row.get("imco20").toString());
								// }

								// Imco 40
								cell = row0.createCell(count++);
								if (row.get("imco40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco40").toString()));
									imco40tot = imco40tot + Double.parseDouble(row.get("imco40").toString());
								}

								// Imco5.1 20
								cell = row0.createCell(count++);
								if (row.get("imco5120").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco5120").toString()));
									imco5120tot = imco5120tot + Double.parseDouble(row.get("imco5120").toString());
								}

								// Imco5.1 40
								cell = row0.createCell(count++);
								if (row.get("imco5140").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("imco5140").toString()));
									imco5140tot = imco5140tot + Double.parseDouble(row.get("imco5140").toString());
								}

								// Flexi 20
								cell = row0.createCell(count++);
								if (row.get("flexi20").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("flexi20").toString()));
									flexi20 = flexi20 + Double.parseDouble(row.get("flexi20").toString());
								}

								// Flexi 40
								cell = row0.createCell(count++);
								if (row.get("flexi40").toString().equals("0")) {
									cell.setCellStyle(my_style3);
									cell.setCellValue("-");
								} else {
									cell.setCellStyle(my_style2T);
									cell.setCellValue(Double.parseDouble(row.get("flexi40").toString()));
									flexi40 = flexi40 + Double.parseDouble(row.get("flexi40").toString());
								}

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2);
								cell.setCellValue("");

								cell = row0.createCell(count++);
								cell.setCellStyle(my_style2T);
								cell.setCellValue(((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
										+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
										+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
										+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
										+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
										+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
										+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
										+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString()))));

								excSur = excSur + ((newBean.getR20() * Double.parseDouble(row.get("reefer20").toString()))
										+ ((newBean.getR40()) * Double.parseDouble(row.get("reefer40").toString()))
										+ (newBean.getImco20() * Double.parseDouble(row.get("imco20").toString()))
										+ ((newBean.getImco40()) * Double.parseDouble(row.get("imco40").toString()))
										+ (newBean.getImco5120() * Double.parseDouble(row.get("imco5120").toString()))
										+ ((newBean.getImco514()) * Double.parseDouble(row.get("imco5140").toString()))
										+ (newBean.getFlexi20() * Double.parseDouble(row.get("flexi20").toString()))
										+ ((newBean.getFlexi40()) * Double.parseDouble(row.get("flexi40").toString())));

								rowCount = rowCount + 1;

								// if(objBean.getBasedOn().equalsIgnoreCase("MARSALINER"))
								// {
								// allocTeus =
								// Double.parseDouble(row.get("gfs_teus").toString());
								// }else {
								// allocTeus =
								// Double.parseDouble(row.get("partners_teus").toString());
								// }
								allocTeus = Double.parseDouble(row.get("df_teus").toString());
								allocTon = Double.parseDouble(row.get("dfweight").toString());
								if (!row.get("ptr_teus").toString().equalsIgnoreCase("0")) {
									allocRate = Double.parseDouble(row.get("ptr_teus").toString());
								}
								laden20 = Double.parseDouble(row.get("d20rate").toString());
								laden40 = Double.parseDouble(row.get("d40rate").toString());
								empty20 = Double.parseDouble(row.get("m20rate").toString());
								empty40 = Double.parseDouble(row.get("m40rate").toString());

								pol = row.get("pol").toString();
								polsq = row.get("pol_seq").toString();
								newList.add(newBean);
								flag = "";
//							}
						}

					} else if (row.get("voyage").toString().equals("-") || row.get("sailingdt").toString().equals("-")) {

						if (!row.get("sailingdt").toString().equals("-")) {

							onbd20 = onbd20 + Double.parseDouble(row.get("d20").toString());
							onbr20 = onbr20 + Double.parseDouble(row.get("r20").toString());
							onbimco20 = onbimco20 + Double.parseDouble(row.get("imco_20").toString());
							onbimco51 = onbimco51 + Double.parseDouble(row.get("imco51_20").toString());
							onbflexi20 = onbflexi20 + Double.parseDouble(row.get("flexi_20").toString());
							onbd40 = onbd40 + Double.parseDouble(row.get("d40").toString());
							onbr40 = onbr40 + Double.parseDouble(row.get("r40").toString());
							onbimco40 = onbimco40 + Double.parseDouble(row.get("imco_40").toString());
							onbimco5140 = onbimco5140 + Double.parseDouble(row.get("imco51_40").toString());
							onbflexi40 = onbflexi40 + Double.parseDouble(row.get("flexi_40").toString());
							onbd45 = onbd45 + Double.parseDouble(row.get("d45").toString());
							onbm20 = onbm20 + Double.parseDouble(row.get("m20").toString());
							onbm40 = onbm40 + Double.parseDouble(row.get("m40").toString());
							onbm45 = onbm45 + Double.parseDouble(row.get("m45").toString());
							onbslot = onbslot + Double.parseDouble(row.get("slotloss").toString());
							onbloadTeus = onbloadTeus + Double.parseDouble(row.get("loadteus").toString());
							onbloadTons = onbloadTons + Double.parseDouble(row.get("loadtons").toString());

							newBean = new DeadFreightProvisionReportBean();

							newBean.setPod(row.get("pod").toString());
							newBean.setD20(Double.parseDouble(row.get("d20").toString()));
							newBean.setR20(Double.parseDouble(row.get("r20").toString()));
							newBean.setImco20(Double.parseDouble(row.get("imco_20").toString()));
							newBean.setImco5120(Double.parseDouble(row.get("imco51_20").toString()));
							newBean.setFlexi20(Double.parseDouble(row.get("flexi_20").toString()));
							newBean.setD40(Double.parseDouble(row.get("d40").toString()));
							newBean.setR40(Double.parseDouble(row.get("r40").toString()));
							newBean.setImco40(Double.parseDouble(row.get("imco_40").toString()));
							newBean.setImco514(Double.parseDouble(row.get("imco51_40").toString()));
							newBean.setFlexi40(Double.parseDouble(row.get("flexi_40").toString()));
							newBean.setD45(Double.parseDouble(row.get("d45").toString()));
							newBean.setM20(Double.parseDouble(row.get("m20").toString()));
							newBean.setM40(Double.parseDouble(row.get("m40").toString()));
							newBean.setM45(Double.parseDouble(row.get("m45").toString()));
							newBean.setSlotloss(Double.parseDouble(row.get("slotloss").toString()));
							newBean.setLoadteus(Double.parseDouble(row.get("loadteus").toString()));
							newBean.setLoadtons(Double.parseDouble(row.get("loadtons").toString()));

							newList.add(newBean);
						} else {
							if (row.get("pol").toString().equalsIgnoreCase(row.get("pod").toString())) {

								for (int x = 0; x < newList.size(); x++) {

									if (row.get("pod").toString().equalsIgnoreCase(newList.get(x).getPod())) {
										newList.remove(x);
									}

								}
							}
							continue;
						}
					}

				}

				// Total set
				int count = 2;

				if (refId == rowCount - 1) {

				} else {
					excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 0, 0));
					excelResultSheet.addMergedRegion(new CellRangeAddress(refId, rowCount - 1, 1, 1));
				}

				Row rowTotal = excelResultSheet.createRow((short) rowCount);

				Cell cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalWordStyle);
				cellTot.setCellValue("Total");

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(d20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(r20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco51);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(flexi);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(d40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(r40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(imco5140);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(flexi4);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(d45);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(m20);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(m40);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(m45);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(oog);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(loadTeus);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellValue(loadTons);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellValue(allocTeus);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellValue(allocRate);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellFormula("U" + (rowCount + 1) + "*" + "V" + (rowCount + 1));

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyle);
				cellTot.setCellFormula("IF((S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")<=0,0," + "S" + (rowCount + 1) + "-" + "U" + (rowCount + 1) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluatorT = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValueT = evaluatorT.evaluate(cellTot);
				TeusAmt = cellValueT.getNumberValue();

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellFormula(
						"IF((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")<=0,0,ROUND((T" + (rowCount + 1) + "-" + "W" + (rowCount + 1) + ")/" + allocRate + ",0))");

				// Get the formula evaluator
				FormulaEvaluator evaluatorTO = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValueTO = evaluatorTO.evaluate(cellTot);
				TonAmt = cellValueTO.getNumberValue();

				// cellTot = rowTotal.createCell(count++);
				// cellTot.setCellStyle(totalStyle);
				// cellTot.setCellValue(allocRate);

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellFormula("MAX(X" + (rowCount + 1) + ":Y" + (rowCount + 1) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluatortot = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValuetot = evaluatortot.evaluate(cellTot);
				billExcess = billExcess + cellValuetot.getNumberValue();

				// laden 20
				Cell cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(laden20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// laden 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(laden40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Empty 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(empty20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Empty 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(empty40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Reefer 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(reefer20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Reefer 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(reefer40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco20tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco40tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco5.1 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco5120tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Imco5.1 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(imco5140tot);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Flexi 20
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(flexi20);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				// Flexi 40
				cell = rowTotal.createCell(count++);
				cell.setCellStyle(totalStyleT);
				cell.setCellValue(flexi40);// cell.setCellValue(Double.parseDouble(row.get("reefersur").toString()));

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				if (TonAmt > TeusAmt) {
					cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
				} else {
					if (((tempm20 == m20 && m20 != 0) || (tempm40 == m40 && m40 != 0) || (tempm45 == m45 && m45 != 0)) || (m20 != 0 || m40 != 0 || m45 != 0)) {
//						if (billExcess < m20 && (m40 == 0 && m45 == 0)) {
//						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//					} else if (billExcess < m40 && (m20 == 0)) {
//						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
//					} else if (TonAmt==0 && TeusAmt > 0 ){
//						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + "");
//					}else {
//						cellTot.setCellFormula("IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O" + (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2"
//								+ " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1) + "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+((("
//								+ "P" + (rowCount + 1) + ")+(" + "Q" + (rowCount + 1) + "))*" + "AD" + (rowCount + 1) + ")),0)");
						
						cellTot.setCellFormula("IF((O" + (rowCount + 1) + "+(P" + (rowCount + 1) + "*2) + (Q" + (rowCount + 1) + "*2) > Z" + (rowCount + 1) + "),Z"
								+ (rowCount + 1) + " * AC" + (rowCount + 1) + ",IF(Z" + (rowCount + 1) + "> 0,(" + "Z" + (rowCount + 1) + "- (" + "O"
								+ (rowCount + 1) + "+ (" + "P" + (rowCount + 1) + "* 2" + " + (" + "Q" + (rowCount + 1) + "* 2)))) *" + "AA" + (rowCount + 1)
								+ "+((" + "O" + (rowCount + 1) + "*" + "AC" + (rowCount + 1) + ")+(((" + "P" + (rowCount + 1) + "*2)+(" + "Q" + (rowCount + 1) + "*2))*"
								+ "AD" + (rowCount + 1) + ")),0))");
//					}
					} else {
						cellTot.setCellFormula("Z" + (rowCount + 1) + "*" + "AA" + (rowCount + 1) + "");
					}
				}

				cellTot = rowTotal.createCell(count++);
				cellTot.setCellStyle(totalStyleT);
				cellTot.setCellValue(excSur);

				if (!saildate.equals("-")) {
					surcharge = surcharge + excSur;
				}

				rowCount = rowCount + 1;

				Row rowGTotal = excelResultSheet.createRow((short) rowCount);
				cell = rowGTotal.createCell(37);
				cell.setCellStyle(totalExcWORDStyle);
				cell.setCellValue("Total");

				cell = rowGTotal.createCell(38);
				cell.setCellStyle(totalExcStyle);
				cell.setCellFormula("SUM(AM8:AM" + (rowCount) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValue = evaluator.evaluate(cell);
				totamt = totamt + cellValue.getNumberValue();

				cell = rowGTotal.createCell(39);
				cell.setCellStyle(totalExcStyle);
				cell.setCellValue(surcharge);

				rowCount = rowCount + 1;

				rowGTotal = excelResultSheet.createRow((short) rowCount);

				cell = rowGTotal.createCell(37);
				cell.setCellStyle(totalGraWORDStyle);
				cell.setCellValue("Grand Total");

				cell = rowGTotal.createCell(38);
				cell.setCellStyle(totalGraStyle);
				cell.setCellFormula("SUM(AM" + (rowCount) + ":AN" + (rowCount) + ")");

				// Get the formula evaluator
				FormulaEvaluator evaluatort = wb.getCreationHelper().createFormulaEvaluator();
				CellValue cellValuet = evaluatort.evaluate(cell);
				totBillExcess = totBillExcess + cellValuet.getNumberValue();

				cell = rowGTotal.createCell(39);
				cell.setCellStyle(totalGraStyle);
				cell.setCellValue("");
				excelResultSheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 38, 39));

				DeadFreightProvisionResultBean exRBean = new DeadFreightProvisionResultBean();
				exRBean = provisionDAO.getexcessDFInsertCount(objBean.getSubslot(), objBean.getVoyage(), objBean.getQuotNo());
				System.out.print("MARSALINER : " + exRBean.isSuccess());
				if (exRBean.isSuccess()) {
					provisionDAO.updtaeForDFInv(billExcess, totamt, surcharge, totBillExcess, objBean.getExcQuot(), objBean.getSubslot(), objBean.getVoyage(),
							objBean.getQuotNo());
				} else {
					provisionDAO.insertForDFInv(objBean.getSubslot(), objBean.getVoyage(), objBean.getQuotNo(), billExcess, totamt, surcharge, totBillExcess,
							objBean.getExcQuot());
				}

				for (int i = 0; i < 40; i++) {
					excelResultSheet.autoSizeColumn(i);
				}
			} else {
				error = "There is No loading available in the system for the voyage mapped in the DF";
				System.out.print(error);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

}
