package com.feedertech.salesmktg.reports.loadingavgreport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;

@Service
public class LoadingAvgReportServiceImpl implements LoadingAvgReportService {

	@Autowired
	LoadingAvgReportDAO loadingAvgReportDAO;

	@Autowired
	ExportLogService exportLogService;
	
	@Override
	public LoadingAvgReportResultBean getLoadingsAvgReportList(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException {
		weeklyPerformanceBeanObj = detailsSplitUp(weeklyPerformanceBeanObj);
		return loadingAvgReportDAO.getLoadingsAvgReportList(weeklyPerformanceBeanObj);
	}

	@Override
	public LoadingAvgReportBean getWeek(LoadingAvgReportBean weeklyPerformanceBeanObj) throws CustomException {
		return loadingAvgReportDAO.getWeek(weeklyPerformanceBeanObj);
	}

	@Override
	public List<SelectivityBean> getYearList() throws CustomException {
		return loadingAvgReportDAO.getYearList();
	}

	@Override
	public LoadingAvgReportResultBean getLoadingsAvgWeeklyReportList(LoadingAvgReportBean loadingAvgReportBean) throws CustomException {
		loadingAvgReportBean = detailsSplitUp(loadingAvgReportBean);
		return loadingAvgReportDAO.getLoadingsAvgWeeklyReportList(loadingAvgReportBean);
	}

	@Override
	public String loadingAvgMonthlyExcelExport(LoadingAvgReportBean loadingAvgReportBean, String exportFilesPath, String reportType) {

		String flag = "";
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();

			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();

			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();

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

			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();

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

			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			String sheetName = "", headingStr = "", fileName;
			int hdrCol = 0;

			LoadingAvgReportResultBean loadingAvgMonResult = new LoadingAvgReportResultBean();

			if (reportType.equalsIgnoreCase("month")) {
				String Formcode = "F3493";
				String Exporttype=".xlsx";
				String ExportName="Loading_AVG_Monthly_Report";
				
				loadingAvgReportBean = detailsSplitUp(loadingAvgReportBean);
				
				loadingAvgMonResult = loadingAvgReportDAO.getLoadingsAvgReportList(loadingAvgReportBean);
				sheetName = "6 MONTH";
				headingStr = "6 Months Average Report";
				fileName = "/Loading_AVG_Monthly_Report.xlsx";
				hdrCol = 11;
				loadingAvgReportBean.setSlotText(loadingAvgMonResult.getSlotText());
				XSSFSheet excelSheet = workbook.createSheet(sheetName);

				// set main header
				setExcelMainHeader(excelSheet, headingStr, my_style, my_style4, reportType, loadingAvgReportBean, loadingAvgMonResult, hdrCol);
				// set header
				setExcelHeader(excelSheet, my_style5, loadingAvgMonResult.getMonthList());

				// set Data
				setExcelRows(workbook, excelSheet, loadingAvgMonResult.getLoadingAvgList(), my_style5, my_style4, my_style7, reportType);

				// export excell
				writeExcel(workbook, exportFilesPath, fileName);

				flag = "Yes";
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportLogService.InsertExportLog(exportLogBean);
			} else if (reportType.equalsIgnoreCase("week")) {
				String Formcode = "F3493";
				String Exporttype=".xlsx";
				String ExportName="Loading_AVG_Weekly_Report";

				loadingAvgReportBean = detailsSplitUp(loadingAvgReportBean);
				
				loadingAvgMonResult = loadingAvgReportDAO.getLoadingsAvgWeeklyReportList(loadingAvgReportBean);
				sheetName = "WEEKLY RPT";
				headingStr = "Weekly Average Report";
				fileName = "/Loading_AVG_Weekly_Report.xlsx";
				hdrCol = 13;
				loadingAvgReportBean.setSlotText(loadingAvgMonResult.getSlotText());
				XSSFSheet excelSheet = workbook.createSheet(sheetName);

				// set main header
				setExcelMainHeader(excelSheet, headingStr, my_style, my_style4, reportType, loadingAvgReportBean, loadingAvgMonResult, hdrCol);
				// set header
				setExcelHeader(excelSheet, my_style5, loadingAvgMonResult.getMonthList());

				// set Data
				setExcelRows(workbook, excelSheet, loadingAvgMonResult.getLoadingAvgList(), my_style5, my_style4, my_style7, reportType);

				// export excell
				writeExcel(workbook, exportFilesPath, fileName);

				flag = "Yes";
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportLogService.InsertExportLog(exportLogBean);
			} else {
				String Formcode = "F3493";
				String Exporttype=".xlsx";
				String ExportName="Loading_AVG_Weekly_Split_Up_Report";
				List<String> isoList = new ArrayList<>();
				List<String> isoList1 = new ArrayList<>();
				List<String> list = new ArrayList<>();
				List<String> list1 = new ArrayList<>();

				headingStr = "Weekly Average Report";
				fileName = "/Loading_AVG_Weekly_Split_Up_Report.xlsx";
				hdrCol = 11;
				
				if(loadingAvgReportBean.getPolISO()!=null && loadingAvgReportBean.getPodISO()!=null && loadingAvgReportBean.getPolISO().length()>1 && loadingAvgReportBean.getPodISO().length()>1 ) {
					String polIsoooo[] = loadingAvgReportBean.getPolISO().split(",");
					String podIsoooo[] = loadingAvgReportBean.getPodISO().split(",");
					String slots[] = loadingAvgReportBean.getSlot().split(",");
					String sectorsss[] = loadingAvgReportBean.getSectorId().split(",");
					
					for (String sec : sectorsss) {
						String sector = sec.replaceAll("'", "");
						for (String poliso : polIsoooo) {
							String polSplit = poliso.replaceAll("'", "");
							String pol = String.join(",",loadingAvgReportDAO.getPortByIso(polSplit));
							for (String podiso : podIsoooo) {
								String podSplit = podiso.replaceAll("'", "");
								String pod = String.join(",",loadingAvgReportDAO.getPortByIso(podSplit));

									LoadingAvgReportBean bean = new LoadingAvgReportBean();
									bean.setPol(pol);
									bean.setPod(pod);
									bean.setSlot(loadingAvgReportBean.getSlot());
									bean.setSectorId(sector);
									bean.setFpod("");
									bean.setFromDate(loadingAvgReportBean.getFromDate());
									bean.setToDate(loadingAvgReportBean.getToDate());
									loadingAvgMonResult = loadingAvgReportDAO.getLoadingsAvgWeeklyReportList(bean);
									///// returned slot text from above service to
									///// get slot name in dynamic manner///
									bean.setSlotText(loadingAvgMonResult.getSlotText());

									sheetName = sector + "-" + pol + "-" + pod + "-" + loadingAvgReportBean.getSlot().replaceAll("'", "");;
									System.out.println(sheetName);
									XSSFSheet excelSheet = workbook.createSheet(sheetName);

									// set main header
									setExcelMainHeader(excelSheet, headingStr, my_style, my_style4, reportType, bean, loadingAvgMonResult, hdrCol);

									// set header
									setExcelHeader(excelSheet, my_style5, loadingAvgMonResult.getMonthList());

									// set Data
									setExcelRows(workbook, excelSheet, loadingAvgMonResult.getLoadingAvgList(), my_style5, my_style4, my_style7, reportType);

									flag = "Yes";
									// }
							}
						}
					}

				}else {
					String polIsoooo[] = loadingAvgReportBean.getPolISO().split(",");
					String podIsoooo[] = loadingAvgReportBean.getPodISO().split(",");
					String slots[] = loadingAvgReportBean.getSlot().split(",");
					String sectorsss[] = loadingAvgReportBean.getSectorId().split(",");
					if (!loadingAvgReportBean.getPolISO().isEmpty()) {
						for (String portIso : polIsoooo) {
							String iso = portIso.replaceAll("'", "");
							isoList = loadingAvgReportDAO.getPortByIso(iso);
							list.addAll(isoList);
						}
					}
					if (loadingAvgReportBean.getPol() != "") {
						list.add(loadingAvgReportBean.getPol().replaceAll("'", ""));
					}
					list = list.stream().distinct().collect(Collectors.toList());
					String[] isopol = list.toArray(new String[list.size()]);

					if (!loadingAvgReportBean.getPodISO().isEmpty()) {
						for (String pIso : podIsoooo) {
							String iso1 = pIso.replaceAll("'", "");
							isoList1 = loadingAvgReportDAO.getPortByIso(iso1);
							list1.addAll(isoList1);
						}
					}
					if (loadingAvgReportBean.getPod() != "") {
						list1.add(loadingAvgReportBean.getPod().replaceAll("'", ""));
					}
					list1 = list1.stream().distinct().collect(Collectors.toList());
					String isop[] = list1.toArray(new String[list1.size()]);

					headingStr = "Weekly Average Report";
					fileName = "/Loading_AVG_Weekly_Split_Up_Report.xlsx";
					hdrCol = 11;

					for (String sec : sectorsss) {
						String sector = sec.replaceAll("'", "");
						for (String pol : isopol) {
							pol = pol.replaceAll("'", "");
							for (String pod : isop) {
								pod = pod.replaceAll("'", "");
								for (String slot : slots) {
									// if
									// (loadingAvgReportBean.getSlot().equals(slot))
									// {

									LoadingAvgReportBean bean = new LoadingAvgReportBean();
									bean.setPol(pol);
									bean.setPod(pod);
									bean.setSlot(slot);
									bean.setSectorId(sector);
									bean.setFpod("");
									bean.setFromDate(loadingAvgReportBean.getFromDate());
									bean.setToDate(loadingAvgReportBean.getToDate());
									loadingAvgMonResult = loadingAvgReportDAO.getLoadingsAvgWeeklyReportList(bean);
									///// returned slot text from above service to
									///// get slot name in dynamic manner///
									bean.setSlotText(loadingAvgMonResult.getSlotText());

									sheetName = sector + "-" + pol + "-" + pod + "-" + slot.replaceAll("'", "");;
									System.out.println(sheetName);
									XSSFSheet excelSheet = workbook.createSheet(sheetName);

									// set main header
									setExcelMainHeader(excelSheet, headingStr, my_style, my_style4, reportType, bean, loadingAvgMonResult, hdrCol);

									// set header
									setExcelHeader(excelSheet, my_style5, loadingAvgMonResult.getMonthList());

									// set Data
									setExcelRows(workbook, excelSheet, loadingAvgMonResult.getLoadingAvgList(), my_style5, my_style4, my_style7, reportType);

									flag = "Yes";
									// }
								}
							}
						}
					}
				}
				
				writeExcel(workbook, exportFilesPath, fileName);
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportLogService.InsertExportLog(exportLogBean);
			}

		} catch (Exception e) {
			flag = "No";
			e.printStackTrace();
		} finally {

		}
		return flag;
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<LoadingAvgReportMonthBean> list, XSSFCellStyle my_style5, XSSFCellStyle my_style4,
			XSSFCellStyle my_style7, String reportType) {
		int record = 8, sno = 1;
		try {
			DecimalFormat df = new DecimalFormat("##.00");
			DecimalFormat df1 = new DecimalFormat("##.000");
			/*
			 * for (String key: list.keySet()) {
			 * 
			 * Row row1 = excelSheet.createRow((short) record++);
			 * row1.setHeight((short) 350);
			 * 
			 * Cell cell1 = row1.createCell((short) 0);
			 * cell1.setCellStyle(my_style4); cell1.setCellValue(key); int c=1;
			 * for (Double value: list.get(key)) { cell1 = row1.createCell(c);
			 * cell1.setCellStyle(my_style7); if(c==8){
			 * cell1.setCellValue(df.format(value)); }else{
			 * cell1.setCellValue(value.intValue()); } c++; }
			 * 
			 * }
			 */

			double mon1total = 0.00;
			double mon2total = 0.00;
			double mon3total = 0.00;
			double mon4total = 0.00;
			double mon5total = 0.00;
			double mon6total = 0.00;
			double mon7total = 0.00;
			double mon8total = 0.00;
			double totalteus = 0.00;
			double totalweight = 0.00;
			double avgteus = 0.00;
			double avgweight = 0.00;
			double wgtPerTeu = 0.00;
			if (reportType.equalsIgnoreCase("month")) {
				for (LoadingAvgReportMonthBean loadAvgObj : list) {
					int c = 1;

					Row row1 = excelSheet.createRow((short) record++);
					row1.setHeight((short) 350);

					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(loadAvgObj.getCustomerName());

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getMon1());
					mon1total = mon1total + loadAvgObj.getMon1();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getMon2());
					mon2total = mon2total + loadAvgObj.getMon2();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getMon3());
					mon3total = mon3total + loadAvgObj.getMon3();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getMon4());
					mon4total = mon4total + loadAvgObj.getMon4();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getMon5());
					mon5total = mon5total + loadAvgObj.getMon5();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getMon6());
					mon6total = mon6total + loadAvgObj.getMon6();

					/*
					 * if (!reportType.equalsIgnoreCase("month")) { cell1 =
					 * row1.createCell(c++); cell1.setCellStyle(my_style7);
					 * cell1.setCellValue(loadAvgObj.getMon7()); mon7total =
					 * mon7total + loadAvgObj.getMon7();
					 * 
					 * cell1 = row1.createCell(c++);
					 * cell1.setCellStyle(my_style7);
					 * cell1.setCellValue(loadAvgObj.getMon8()); mon8total =
					 * mon8total + loadAvgObj.getMon8(); }
					 */
					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getTotalTeus());
					totalteus = totalteus + loadAvgObj.getTotalTeus();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(loadAvgObj.getTotWeight());
					totalweight = totalweight + loadAvgObj.getTotWeight();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(df.format(loadAvgObj.getTotalWeight()));
					avgteus = avgteus + loadAvgObj.getTotalWeight();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(df1.format(loadAvgObj.getAvgWeight()));
					avgweight = avgweight + loadAvgObj.getAvgWeight();

					cell1 = row1.createCell(c++);
					cell1.setCellStyle(my_style7);
					cell1.setCellValue(df1.format(loadAvgObj.getWgtPerTeu()));
					wgtPerTeu = wgtPerTeu + loadAvgObj.getWgtPerTeu();

				}

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("TOTAL");

				Cell cell13 = row1.createCell((short) 1);
				cell13.setCellStyle(my_style7);
				cell13.setCellValue(mon1total);

				Cell cell12 = row1.createCell((short) 2);
				cell12.setCellStyle(my_style7);
				cell12.setCellValue(mon2total);

				Cell cell135 = row1.createCell((short) 3);
				cell135.setCellStyle(my_style7);
				cell135.setCellValue(mon3total);

				Cell cell14 = row1.createCell((short) 4);
				cell14.setCellStyle(my_style7);
				cell14.setCellValue(mon4total);

				Cell cell15 = row1.createCell((short) 5);
				cell15.setCellStyle(my_style7);
				cell15.setCellValue(mon5total);

				Cell cell16 = row1.createCell((short) 6);
				cell16.setCellStyle(my_style7);
				cell16.setCellValue(mon6total);

				/*
				 * Cell cell17 = row1.createCell((short) 7);
				 * cell17.setCellStyle(my_style7);
				 * cell17.setCellValue(mon7total);
				 * 
				 * Cell cell18 = row1.createCell((short) 8);
				 * cell18.setCellStyle(my_style7);
				 * cell18.setCellValue(mon8total);
				 */

				Cell cell151 = row1.createCell((short) 7);
				cell151.setCellStyle(my_style7);
				cell151.setCellValue(totalteus);

				Cell cell161 = row1.createCell((short) 8);
				cell161.setCellStyle(my_style7);
				cell161.setCellValue(totalweight);

				Cell cell171 = row1.createCell((short) 9);
				cell171.setCellStyle(my_style7);
				cell171.setCellValue(avgteus);

				Cell cell181 = row1.createCell((short) 10);
				cell181.setCellStyle(my_style7);
				cell181.setCellValue(avgweight);

				Cell cell191 = row1.createCell((short) 11);
				cell191.setCellStyle(my_style7);
				cell191.setCellValue(wgtPerTeu);

			} else if (reportType.equalsIgnoreCase("week")) {

				// double total14 = 0;
				Map<Integer, Double> hmp = new HashMap<>();
				for (int i = 0; i < list.size(); i++) {
					LoadingAvgReportMonthBean loadAvgObj = list.get(i);
					for (int j = 0; j < loadAvgObj.weeklist.size(); j++) {
						if (hmp.containsKey(j)) {
							hmp.put(j, (hmp.get(j) + loadAvgObj.weeklist.get(j)));
						} else {
							hmp.put(j, loadAvgObj.weeklist.get(j));
						}
					}
				}

				for (LoadingAvgReportMonthBean loadAvgObj : list) {
					int c = 1;

					Row row1 = excelSheet.createRow((short) record++);
					row1.setHeight((short) 350);

					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(loadAvgObj.getCustomerName());

					for (Double valObj : loadAvgObj.getWeeklist()) {
						cell1 = row1.createCell(c++);
						cell1.setCellStyle(my_style7);
						cell1.setCellValue(valObj);

					}

				}

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("TOTAL");

				for (int i = 0; i < hmp.size(); i++) {
					// search for value
					Cell cell11 = row1.createCell(i + 1);
					cell11.setCellStyle(my_style5);
					cell11.setCellValue(hmp.get(i));

				}

			} else {

				Map<Integer, Double> hmp = new HashMap<>();
				for (int i = 0; i < list.size(); i++) {
					LoadingAvgReportMonthBean loadAvgObj = list.get(i);
					for (int j = 0; j < loadAvgObj.weeklist.size(); j++) {
						if (hmp.containsKey(j)) {
							hmp.put(j, (hmp.get(j) + loadAvgObj.weeklist.get(j)));
						} else {
							hmp.put(j, loadAvgObj.weeklist.get(j));
						}
					}
				}

				for (LoadingAvgReportMonthBean loadAvgObj : list) {
					int c = 1;

					Row row1 = excelSheet.createRow((short) record++);
					row1.setHeight((short) 350);

					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(loadAvgObj.getCustomerName());

					for (Double valObj : loadAvgObj.getWeeklist()) {
						cell1 = row1.createCell(c++);
						cell1.setCellStyle(my_style7);
						cell1.setCellValue(valObj);

					}

				}

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("TOTAL");

				for (int i = 0; i < hmp.size(); i++) {
					// search for value
					Cell cell11 = row1.createCell(i + 1);
					cell11.setCellStyle(my_style5);
					cell11.setCellValue(hmp.get(i));

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String fileName) {

		String l_str_file_out = filePath + fileName;
		System.out.println(l_str_file_out);
		FileOutputStream fileOut = null;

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

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1, List<String> headerList) {
		try {

			Row row1 = excelSheet.createRow((short) 7);
			/*
			 * excelSheet.createFreezePane(0, 2); row1.setHeight((short) 350);
			 */
			Cell cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CUSTOMER");
			excelSheet.setColumnWidth(0, (short) ((48 * 5) / ((double) 1 / 20)));
			int c = 1;
			for (String columnName : headerList) {
				Cell cell = row1.createCell(c);
				cell.setCellStyle(my_style1);
				cell.setCellValue(columnName.toUpperCase());
				excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));
				c++;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, String headingStr, XSSFCellStyle my_style, XSSFCellStyle my_style4, String reportType,
			LoadingAvgReportBean loadingAvgReportBean, LoadingAvgReportResultBean loadingAvgMonResult, int titleSz) {
		String pol = "", pod = "", slot = "";

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);
		if (reportType.equalsIgnoreCase("month")) {
			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					0, // last row (0-based)
					0, // first column (0-based)
					titleSz // last column (0-based)
			));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(headingStr);
			cell.setCellStyle(my_style);
			setMergingStyle(row, my_style, 1, titleSz);

		} else {
			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
					// (0-based)
					0, // last row (0-based)
					0, // first column (0-based)
					titleSz // last column (0-based)
			));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(headingStr);
			cell.setCellStyle(my_style);
			setMergingStyle(row, my_style, 1, titleSz);
		}

		Row row1 = excelSheet.createRow((short) 1);

		excelSheet.addMergedRegion(new CellRangeAddress(1, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				2// last column (0-based)
		));
		Cell cell1 = row1.createCell((short) 0);

		if (loadingAvgReportBean.getPol() == "") {
			if (loadingAvgReportBean.getPolISO() != "") {
				cell1.setCellValue("POL ISO : " + loadingAvgReportBean.getPolISO().replaceAll("'", ""));
				cell1.setCellStyle(my_style4);
			} else {
				cell1.setCellValue("POL : ALL");
				cell1.setCellStyle(my_style4);
			}
		} else {
			cell1.setCellValue("POL : " + loadingAvgReportBean.getPol().replaceAll("'", ""));
			cell1.setCellStyle(my_style4);
		}

		Row row2 = excelSheet.createRow((short) 2);

		excelSheet.addMergedRegion(new CellRangeAddress(2, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				2// last column (0-based)
		));
		Cell cell2 = row2.createCell((short) 0);

		if (loadingAvgReportBean.getPod() == "") {
			if (loadingAvgReportBean.getPodISO() != "") {
				cell2.setCellValue("POD ISO : " + loadingAvgReportBean.getPodISO().replaceAll("'", ""));
				cell2.setCellStyle(my_style4);
			} else {
				cell2.setCellValue("POD : ALL");
				cell2.setCellStyle(my_style4);
			}
		} else {
			cell2.setCellValue("POD : " + loadingAvgReportBean.getPod().replaceAll("'", ""));
			cell2.setCellStyle(my_style4);
		}

		Row row3 = excelSheet.createRow((short) 3);

		excelSheet.addMergedRegion(new CellRangeAddress(3, // first row
															// (0-based)
				3, // last row (0-based)
				0, // first column (0-based)
				2// last column (0-based)
		));
		Cell cell3 = row3.createCell((short) 0);

		if (loadingAvgReportBean.getFpod() == null || loadingAvgReportBean.getFpod() == "") {
			if (loadingAvgReportBean.getFpodISO() != "" && loadingAvgReportBean.getFpodISO() != null) {
				cell3.setCellValue("FPOD ISO : " + loadingAvgReportBean.getFpodISOText().replaceAll("'", ""));
				cell3.setCellStyle(my_style4);
			} else {
				cell3.setCellValue("FPOD : ALL");
				cell3.setCellStyle(my_style4);
			}
		} else {
			cell3.setCellValue("FPOD : " + loadingAvgReportBean.getFpod().replaceAll("'", ""));
			cell3.setCellStyle(my_style4);
		}

		Row row4 = excelSheet.createRow((short) 4);

		excelSheet.addMergedRegion(new CellRangeAddress(4, // first row
															// (0-based)
				4, // last row (0-based)
				0, // first column (0-based)
				2// last column (0-based)
		));
		Cell cell4 = row4.createCell((short) 0);

		if (loadingAvgReportBean.getSlot() == "") {
			cell4.setCellValue("SLOT : ALL");
			cell4.setCellStyle(my_style4);
		} else {
			cell4.setCellValue("SLOT : " + loadingAvgReportBean.getSlotText());
			cell4.setCellStyle(my_style4);
		}

		Row row5 = excelSheet.createRow((short) 5);

		excelSheet.addMergedRegion(new CellRangeAddress(5, // first row
															// (0-based)
				5, // last row (0-based)
				0, // first column (0-based)
				2// last column (0-based)
		));
		Cell cell5 = row5.createCell((short) 0);

		if (loadingAvgReportBean.getSubSlot() == "") {
			cell5.setCellValue("SUB SLOT : ALL");
			cell5.setCellStyle(my_style4);
		} else {
			cell5.setCellValue("SUB SLOT : " + loadingAvgReportBean.getSubSlotText());
			cell5.setCellStyle(my_style4);
		}

		Row row6 = excelSheet.createRow((short) 6);

		excelSheet.addMergedRegion(new CellRangeAddress(6, // first row
															// (0-based)
				6, // last row (0-based)
				0, // first column (0-based)
				2// last column (0-based)
		));
		Cell cell6 = row6.createCell((short) 0);

		if (loadingAvgReportBean.getSectorId() == "") {
			cell6.setCellValue("SERVICE : ALL");
			cell6.setCellStyle(my_style4);
		} else {
			cell6.setCellValue("SERVICE : " + loadingAvgReportBean.getServiceText());
			cell6.setCellStyle(my_style4);
		}

	}

	@Override
	public List<AverageRevBean> averageRevenue(LoadingAvgReportBean loadingAvgReportBean) {
		// TODO Auto-generated method stub
		return loadingAvgReportDAO.averageRevenue(loadingAvgReportBean);
	}

	@Override
	public void averageRevenueExcel(LoadingAvgReportBean loadingAvgReportBean, String filepath) {

		try {
			List<AverageRevBean> list = loadingAvgReportDAO.averageRevenue(loadingAvgReportBean);
			String fName = "/" + loadingAvgReportBean.getFilename() + ".xlsx";
			String fileName = filepath + fName;	

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("Average Revenue Report");
			sheet1.setZoom(10, 11);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.BLACK.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);
			
			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.BLACK.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			Row row3 = sheet1.createRow(3);
			org.apache.poi.ss.usermodel.Cell cell;
			//setHeading(wb, my_style2);

			
			cell = row0.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Voyage No");
			
			cell = row0.createCell((short) 1);
			cell.setCellValue(loadingAvgReportBean.getVoyage().toString());
			
			cell = row0.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");
			
			cell = row0.createCell((short) 3);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getPol()));
			
			cell = row0.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POD");
			
			cell = row0.createCell((short) 5);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getPod()));
			
			cell = row0.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FPOD");
			
			cell = row0.createCell((short) 7);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getFpod()));
			
			cell = row1.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Slot");
			
			cell = row1.createCell((short) 1);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getSlot()));
			
			cell = row1.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("From Date");
			
			cell = row1.createCell((short) 3);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getValidFrom()));
			
			cell = row1.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("To Date");
			
			cell = row1.createCell((short) 5);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getValidTo()));
			
			cell = row3.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("VOYAGE");

			cell = row3.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");

			cell = row3.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POD");

			cell = row3.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("FPOD");

			cell = row3.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("TEUS");

			cell = row3.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("TONNAGE");

			cell = row3.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("REVENUE");

			cell = row3.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("AVG FRT");
			
			cell = row3.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Bound");
			
			cell = row3.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SECTOR");



				for (AverageRevBean averaggenratereportBean  : list) {
					rowNumber += 1;
					Row row = sheet1.createRow((short) rowNumber);

					cell = row.createCell((short) 0);
					cell.setCellValue(averaggenratereportBean.getVoyage().toString());
					
					cell = row.createCell((short) 1);
					cell.setCellValue(averaggenratereportBean.getPol().toString());
					
					cell = row.createCell((short) 2);
					cell.setCellValue(averaggenratereportBean.getPod().toString());
					
					cell = row.createCell((short) 3);
					cell.setCellValue(averaggenratereportBean.getFpod().toString());
					
					cell = row.createCell((short) 4);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getTeus()));
					
					cell = row.createCell((short) 5);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getTonnage()));
					
					cell = row.createCell((short) 6);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getRevenue()));
					
					cell = row.createCell((short) 7);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getAvgfrt()));
					
					cell = row.createCell((short) 8);
					cell.setCellValue( averaggenratereportBean.getBound().toString() );
					
					cell = row.createCell((short) 9);
					cell.setCellValue(averaggenratereportBean.getSector().toString());


				}
			for (int i = 0; i < 8; i++) {
					sheet1.autoSizeColumn(i);
			}
			sheet1.setZoom(10, 11);

			writeExcel(wb, filepath, fName);

		
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<AverageRevBean> averageRate(LoadingAvgReportBean loadingAvgReportBean) {
		// TODO Auto-generated method stub
		return loadingAvgReportDAO.averageRate(loadingAvgReportBean);
	}

	@Override
	public void averageRateExcel(LoadingAvgReportBean loadingAvgReportBean, String filepath) {
		try {
			List<AverageRevBean> list = loadingAvgReportDAO.averageRate(loadingAvgReportBean);
			String fName = "/" + loadingAvgReportBean.getFilename() + ".xlsx";
			String fileName = filepath + fName;
			
			
			
			
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet1 = wb.createSheet("Average Rate Report");
			sheet1.setZoom(10, 11);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bell MT");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setLocked(true);
			my_style2.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			my_style2.setFillPattern(my_style2.SOLID_FOREGROUND);
			Font innerFont = wb.createFont();
			innerFont.setFontHeight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontName("Gill Sans MT");
			innerFont.setColor(IndexedColors.BLACK.index);
			innerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			innerFont.setFontHeightInPoints((short) 10);
			my_style2.setFont(innerFont);
			
			XSSFCellStyle styleHead = wb.createCellStyle();
			styleHead.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderRight(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderTop(XSSFCellStyle.BORDER_THIN);
			styleHead.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			styleHead.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			styleHead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			styleHead.setAlignment(styleHead.ALIGN_CENTER);
			styleHead.setLocked(true);
			styleHead.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
			styleHead.setFillPattern(styleHead.SOLID_FOREGROUND);
			Font fontHead = wb.createFont();
			fontHead.setFontHeight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontName("Gill Sans MT");
			fontHead.setColor(IndexedColors.BLACK.index);
			fontHead.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontHead.setFontHeightInPoints((short) 10);
			styleHead.setFont(fontHead);

			Font font1 = wb.createFont();
			CellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			style1.setFont(font1);
			style1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style1.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			style1.setAlignment(styleHead.ALIGN_CENTER);

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			int rowNumber = 3;
			// heading row

			Row row0 = sheet1.createRow((short) 0);
			Row row1 = sheet1.createRow(1);
			Row row2 = sheet1.createRow(2);
			Row row3 = sheet1.createRow(3);
			org.apache.poi.ss.usermodel.Cell cell;
			//setHeading(wb, my_style2);

			
			cell = row0.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");
			
			cell = row0.createCell((short) 1);
			cell.setCellValue(loadingAvgReportBean.getPol().toString());
			
			cell = row0.createCell((short) 2);
			cell.setCellValue("");
			
			cell = row0.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POD");
			
			cell = row0.createCell((short) 4);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getPod()));
			
			cell = row1.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Valid From");
			
			cell = row1.createCell((short) 1);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getValidFrom()));
			
			cell = row1.createCell((short) 2);
			cell.setCellValue("");
			
			cell = row1.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Valid To");
			
			cell = row1.createCell((short) 4);
			cell.setCellValue(CommonUtil.returnEmptyForNull(loadingAvgReportBean.getValidFrom()));
			
			cell = row3.createCell((short) 0);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POL");

			cell = row3.createCell((short) 1);
			cell.setCellStyle(styleHead);
			cell.setCellValue("POD");

			cell = row3.createCell((short) 2);
			cell.setCellStyle(styleHead);
			cell.setCellValue("M20");

			cell = row3.createCell((short) 3);
			cell.setCellStyle(styleHead);
			cell.setCellValue("M40");

			cell = row3.createCell((short) 4);
			cell.setCellStyle(styleHead);
			cell.setCellValue("M45");

			cell = row3.createCell((short) 5);
			cell.setCellStyle(styleHead);
			cell.setCellValue("D20");

			cell = row3.createCell((short) 6);
			cell.setCellStyle(styleHead);
			cell.setCellValue("D40");

			cell = row3.createCell((short) 7);
			cell.setCellStyle(styleHead);
			cell.setCellValue("D45");
			
			cell = row3.createCell((short) 8);
			cell.setCellStyle(styleHead);
			cell.setCellValue("Bound");
			
			cell = row3.createCell((short) 9);
			cell.setCellStyle(styleHead);
			cell.setCellValue("SECTOR");



				for (AverageRevBean averaggenratereportBean  : list) {
					rowNumber += 1;
					Row row = sheet1.createRow((short) rowNumber);

					cell = row.createCell((short) 0);
					cell.setCellValue(averaggenratereportBean.getPol().toString());
					
					cell = row.createCell((short) 1);
					cell.setCellValue(averaggenratereportBean.getPod().toString());
					
					cell = row.createCell((short) 2);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getM20()));
					
					cell = row.createCell((short) 3);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getM40()));
					
					cell = row.createCell((short) 4);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getM45()));
					
					cell = row.createCell((short) 5);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getD20()));
					
					cell = row.createCell((short) 6);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getD40()));
					
					cell = row.createCell((short) 7);
					cell.setCellValue(Double.valueOf(averaggenratereportBean.getD45()));
					
					cell = row.createCell((short) 8);
					cell.setCellValue(averaggenratereportBean.getBound().toString());
					
					cell = row.createCell((short) 9);
					cell.setCellValue(averaggenratereportBean.getSector().toString());


				}
			for (int i = 0; i < 8; i++) {
					sheet1.autoSizeColumn(i);
			}
			sheet1.setZoom(10, 11);

			writeExcel(wb, filepath, fName);
		} catch (Exception e) {
			e.printStackTrace();
		} 
	}

	public LoadingAvgReportBean detailsSplitUp(LoadingAvgReportBean loadingAvgReportBean) {
		List<String> isoList = new ArrayList<>();
		List<String> isoList1 = new ArrayList<>();
		List<String> list = new ArrayList<>();
		List<String> list1 = new ArrayList<>();
		List<String> list2 = new ArrayList<>();
		String polIsoooo[] = loadingAvgReportBean.getPolISO().split(",");
		String podIsoooo[] = loadingAvgReportBean.getPodISO().split(",");
		String fpodIsoooo[] = loadingAvgReportBean.getFpodISO().split(",");
		
		if (!loadingAvgReportBean.getPolISO().isEmpty()) {
			for (String portIso : polIsoooo) {
				String iso = portIso.replaceAll("'", "");
				isoList = loadingAvgReportDAO.getPortByIso(iso);
				list.addAll(isoList);
			}
		}
		if (loadingAvgReportBean.getPol() != "") {
			list.add(loadingAvgReportBean.getPol().replaceAll("'", ""));
		}
		list = list.stream().distinct().collect(Collectors.toList());
		loadingAvgReportBean.setPol(String.join(",", list));
		
		if (!loadingAvgReportBean.getPodISO().isEmpty()) {
			for (String pIso : podIsoooo) {
				String iso1 = pIso.replaceAll("'", "");
				isoList1 = loadingAvgReportDAO.getPortByIso(iso1);
				list1.addAll(isoList1);
			}
		}
		if (loadingAvgReportBean.getPod() != "") {
			list1.add(loadingAvgReportBean.getPod().replaceAll("'", ""));
		}
		list1 = list1.stream().distinct().collect(Collectors.toList());
		loadingAvgReportBean.setPod(String.join(",", list1));
		
		if (!loadingAvgReportBean.getFpodISO().isEmpty()) {
			for (String fpIso : fpodIsoooo) {
				String iso1 = fpIso.replaceAll("'", "");
				isoList1 = loadingAvgReportDAO.getPortByIso(iso1);
				list2.addAll(isoList1);
			}
		}
		if (loadingAvgReportBean.getFpod() != "") {
			list2.add(loadingAvgReportBean.getFpod().replaceAll("'", ""));
		}
		list2 = list2.stream().distinct().collect(Collectors.toList());
		loadingAvgReportBean.setFpod(String.join(",", list2));
		return loadingAvgReportBean;
	}

	@Override
	public List<LoadingAvgReportBean> getVoyageList(String service) {
		// TODO Auto-generated method stub
		return loadingAvgReportDAO.getVoyageService(service);
	}
	
}
