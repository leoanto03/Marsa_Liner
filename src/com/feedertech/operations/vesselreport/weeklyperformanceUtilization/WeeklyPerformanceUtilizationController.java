package com.feedertech.operations.vesselreport.weeklyperformanceUtilization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/weekReportUtilization")
public class WeeklyPerformanceUtilizationController {
	
	@Autowired
	WeeklyPerformanceUtilizationService weeklyperformanceutilizationservice;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/viewExcel")
	public @ResponseBody WeeklyPerformanceUtilizationResultBean getExcelExportListUtil(@RequestBody WeeklyPerformanceUtilizationBean weeklyperformutilizationbean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		WeeklyPerformanceUtilizationResultBean objWeeklyPerformanceUtil = new WeeklyPerformanceUtilizationResultBean();
		WeeklyPerformanceUtilizationBean objWeeklyPerformancesUtil = new WeeklyPerformanceUtilizationBean();
		WeeklyPerformanceUtilizationResultBean tmpResBeanUtil = new WeeklyPerformanceUtilizationResultBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		
		String Formcode = "F3719";
		String Exporttype=".xls";
		String ExportName="WeeklyPerformanceUtilization";
		try {

			System.out.println("weekly performance utilization excel");
			if (!userDetails.getCompanyCode().equals("C0028") && weeklyperformutilizationbean.getWeek() != null && !weeklyperformutilizationbean.getWeek().isEmpty()) {
				tmpResBeanUtil = weeklyperformanceutilizationservice.getCheckReviewed(weeklyperformutilizationbean.getYear(), weeklyperformutilizationbean.getWeek());
				objWeeklyPerformanceUtil.setIsDatewise(false);
			} else {
				tmpResBeanUtil.setIsReviewed(false);
				objWeeklyPerformanceUtil.setIsDatewise(true);
			}
			List<WeeklyPerformanceUtilizationBean> ob = new ArrayList<>();
			objWeeklyPerformancesUtil = weeklyperformanceutilizationservice.getWeek(weeklyperformutilizationbean);
			weeklyperformutilizationbean.setFromDate(objWeeklyPerformancesUtil.getFromDate());
			weeklyperformutilizationbean.setToDate(objWeeklyPerformancesUtil.getToDate());
			WeeklyPerformanceUtilizationResultBean wprResultBean = new WeeklyPerformanceUtilizationResultBean();
			if (weeklyperformutilizationbean.getWeek() != null && !weeklyperformutilizationbean.getWeek().trim().isEmpty() && weeklyperformutilizationbean.getYear() != null
					&& !weeklyperformutilizationbean.getYear().trim().isEmpty()) {
				weeklyperformutilizationbean.setFromDate(objWeeklyPerformancesUtil.getFromDate());
				weeklyperformutilizationbean.setToDate(objWeeklyPerformancesUtil.getToDate());
			}

			String fileName = "WeeklyPerformanceUtilization-" + weeklyperformutilizationbean.getWeek() + ".xls";
			if (objWeeklyPerformanceUtil.getIsDatewise() != null && objWeeklyPerformanceUtil.getIsDatewise() == false && tmpResBeanUtil.getIsReviewed() == true
					&& (tmpResBeanUtil.getTpFlag().equals(weeklyperformutilizationbean.getTpFlag()))) {
				weeklyperformutilizationbean.setTpFlag(tmpResBeanUtil.getTpFlag());
				wprResultBean = weeklyperformanceutilizationservice.getWeeklyPerformanceReviewedList(weeklyperformutilizationbean);
				ob=wprResultBean.getlWeeklyPerformanceUtilizationBean();
				excellExportUtil(ob, ConfigurationProps.exportFilesPath, objWeeklyPerformancesUtil,
						weeklyperformutilizationbean.getCompanyCode(), weeklyperformutilizationbean, fileName, wprResultBean.getVoyageList());
			} else {
				tmpResBeanUtil.setIsReviewed(false);
				wprResultBean = weeklyperformanceutilizationservice.getWeeklyPerformanceList(weeklyperformutilizationbean, 0);
				ob=wprResultBean.getlWeeklyPerformanceUtilizationBean();
				excellExportUtil(ob, ConfigurationProps.exportFilesPath, objWeeklyPerformancesUtil,
						weeklyperformutilizationbean.getCompanyCode(), weeklyperformutilizationbean, fileName, wprResultBean.getVoyageList());
			}
			objWeeklyPerformanceUtil.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3719","","VoyageClosed");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objWeeklyPerformanceUtil;
	}

	private void excellExportUtil(List<WeeklyPerformanceUtilizationBean> ob, String filePath, WeeklyPerformanceUtilizationBean objWeeklyPerformancesUtil, String companyCode,
			WeeklyPerformanceUtilizationBean weeklyperformutilizationbean, String fileName, String voyageList) {

		try {

			String obVoyList = "";
			String allVoyList = "";

			for (int i = 0; i < ob.size(); i++) {
				allVoyList = allVoyList.isEmpty() ? ob.get(i).getVOYAGE_ID() : allVoyList + "," + ob.get(i).getVOYAGE_ID();
				obVoyList = obVoyList.isEmpty() ? ob.get(i).getVOYAGE_ID() : obVoyList + "," + ob.get(i).getVOYAGE_ID();
			}

			List<Map<String, Object>> utilzBreakupDtl = weeklyperformanceutilizationservice.getutilizationBreakup(obVoyList);

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();

			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style1.setFillForegroundColor(new XSSFColor(new java.awt.Color(64, 249, 249)));
			my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			my_style1.setVerticalAlignment(VerticalAlignment.CENTER);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLACK.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet

			XSSFSheet excelSheet = workbook.createSheet("Utilization_Allocation details");

			// set main header
			setExcelMainHeaderUtilizeDetails(excelSheet, my_style, weeklyperformutilizationbean, my_style1);

			// set header
			setExcelHeaderUtilizeDetails(excelSheet, my_style1);

			// set Data
			setExcelRowsUtilizeDetails(workbook, excelSheet, utilzBreakupDtl, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);

			writeExcel(workbook, filePath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

	}

	private void setExcelMainHeaderUtilizeDetails(XSSFSheet excelSheet, XSSFCellStyle my_style, WeeklyPerformanceUtilizationBean weeklyperformutilizationbean,
			XSSFCellStyle my_style1) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				26 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Utilization/Allocation Details For Week #" + weeklyperformutilizationbean.getWeek());
		cell.setCellStyle(my_style);
		Row row1 = excelSheet.createRow((short) 2);
		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
				2, // last row
				0, // first column
				26 // last column
		));
		for (int i=0; i<27;i++){
		Cell cel2 = row1.createCell((short) i);
		if (i==0) {
		cel2.setCellValue("Voyages Completed between " + weeklyperformutilizationbean.getFromDate() + " to " + weeklyperformutilizationbean.getToDate());
		}
		else {
			cel2.setCellValue("");	
		}
		cel2.setCellStyle(my_style1);
		}
	}

	private void setExcelRowsUtilizeDetails(XSSFWorkbook workbook, XSSFSheet excelSheet, List<Map<String, Object>> utilzBreakupDtl, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		// TODO Auto-generated method stub
		int record = 6, sno = 1;

		try {
			// my_style7.setDataFormat(df1.getFormat("$#,#0"));
			// excelSheet.addMergedRegion(new CellRangeAddress(record, (short)
			// record, 0, (short) 5));
			// Row row3 = excelSheet.createRow((short) record++);
			// Cell cell2 = row3.createCell((short) 0);
			// cell2.setCellStyle(my_style3);
			// cell2.setCellValue("");
			for (Map prvDtl : utilzBreakupDtl) {
				my_style4.setWrapText(true);
				Row row2 = excelSheet.createRow((short) record++);

				Cell cell1 = row2.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(sno++);

				cell1 = row2.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("voyage_id").toString());

				cell1 = row2.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("sector_id").toString());

				cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("t_eb").toString());

				cell1 = row2.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("w_eb").toString());

				cell1 = row2.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("t_wb").toString());

				cell1 = row2.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("w_wb").toString());

				cell1 = row2.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("t_nb").toString());

				cell1 = row2.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("w_nb").toString());

				cell1 = row2.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("t_sb").toString());

				cell1 = row2.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("w_sb").toString());

				cell1 = row2.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("eb_allocation").toString());

				cell1 = row2.createCell((short) 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("eb_wgt_allocation").toString());

				cell1 = row2.createCell((short) 13);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("wb_allocation").toString());

				cell1 = row2.createCell((short) 14);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("wb_wgt_allocation").toString());

				cell1 = row2.createCell((short) 15);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("nb_allocation").toString());

				cell1 = row2.createCell((short) 16);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("nb_wgt_allocation").toString());

				cell1 = row2.createCell((short) 17);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("sb_allocation").toString());

				cell1 = row2.createCell((short) 18);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("sb_wgt_allocation").toString());

				cell1 = row2.createCell((short) 19);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("eb_utilization_per").toString());

				cell1 = row2.createCell((short) 20);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("eb_wgt_utilization_per").toString());

				cell1 = row2.createCell((short) 21);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("wb_utilization_per").toString());

				cell1 = row2.createCell((short) 22);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("wb_wgt_utilization_per").toString());

				cell1 = row2.createCell((short) 23);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("nb_utilization_per").toString());

				cell1 = row2.createCell((short) 24);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("nb_wgt_utilization_per").toString());

				cell1 = row2.createCell((short) 25);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("sb_utilization_per").toString());

				cell1 = row2.createCell((short) 26);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(prvDtl.get("sb_wgt_utilization_per").toString());

				row2.setHeight((short) -1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelHeaderUtilizeDetails(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		// TODO Auto-generated method stub
		try {

			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 5);
			row3.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sl #");
			
			cell1 = row2.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");
			
			cell1 = row2.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sector");
			
			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row3.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(2, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 5, 2, (short) 2));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Loadings");
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 3, (short) 10));

			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 3, (short) 4));

			cell1 = row3.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 5, (short) 6));

			cell1 = row3.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 7, (short) 8));

			cell1 = row3.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 9, (short) 10));

			cell1 = row3.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Allocation");
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 11, (short) 18));

			cell1 = row2.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 11, (short) 12));

			cell1 = row3.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 13, (short) 14));

			cell1 = row3.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 15, (short) 16));

			cell1 = row3.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 17, (short) 18));

			cell1 = row3.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Utilization");
			
			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 19, (short) 26));

			cell1 = row2.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 19, (short) 20));

			cell1 = row3.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WB ");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 21, (short) 22));

			cell1 = row3.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NB");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 23, (short) 24));

			cell1 = row3.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row2.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SB");
			
			cell1 = row2.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 25, (short) 26));

			cell1 = row3.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TEU");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row3.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WGT");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {
		String l_str_file_out = filePath + "/" + fileName;
		FileOutputStream fileOut = null;
		System.out.println("filepath =" + l_str_file_out);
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
