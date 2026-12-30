package com.feedertech.master.territorySales;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.master.user.UserDetail;



@Service
public class TerritorySalesSeriviceImp implements TerritorySalesService {

	@Autowired
	TerritorySalesDAO TerritorySalesDAO;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public TerritorySalesResultBean getList(TerritorySalesBean bean) {

		return TerritorySalesDAO.getList(bean);
	}

	@Override
	public TerritorySalesBean insert(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.insert(bean);
	}

	@Override
	public boolean ExportExcel(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {

		TerritorySalesBean result = new TerritorySalesBean();
		List<TerritorySalesBean> list = new ArrayList<>();
		list.add(result);
		TerritorySalesResultBean territorySalesResultBean = new TerritorySalesResultBean();
		territorySalesResultBean.setChartList(list);

		inputBean.setRegion(inputBean.getRegion());
		inputBean.setCountry(inputBean.getCountry());
		inputBean.setTerritoryCode(inputBean.getTerritoryCode());
		String type = inputBean.getType();

		territorySalesResultBean = TerritorySalesDAO.getExcelDetails(inputBean);
		territorySalesResultBean.setChartList(list);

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
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			// Create a blank sheet

			XSSFSheet excelSheet = workbook.createSheet("SalesTerritory");

			// Header
			setHeader(excelSheet, excelSheet, my_style, territorySalesResultBean, my_style2);

			// Columns Names
			setTerritorySalesExcelHeader(excelSheet, inputBean, territorySalesResultBean, my_style1, my_style3);

			// Row values
//			 setTerritorySalesExcelRows(excelSheet,
//			 territorySalesResultBean,inputBean, my_style1, my_style2,
//			 my_style3);

			// export excell
			String sFileUrl = writeExcel(workbook, exportFilesPath);
               //System.out.println(sFileUrl);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;
	}

	private void setHeader(XSSFSheet excelSheet, XSSFSheet excelSheet2, XSSFCellStyle my_style,
			TerritorySalesResultBean territorySalesResultBean, XSSFCellStyle my_style2) {

		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 9));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Territory Outlook");
		cell.setCellStyle(my_style);

	}

	private void setTerritorySalesExcelHeader(XSSFSheet excelSheet, TerritorySalesBean inputBean,
			TerritorySalesResultBean territorySalesResultBean, XSSFCellStyle my_style1, XSSFCellStyle my_style3) {

		try {

			Row territoryRow = excelSheet.createRow((short) 1);

			Cell cell0 = territoryRow.createCell(0);
			cell0.setCellValue("Territory Code: " + inputBean.getTerritoryCode());
			excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 3));

			Row salesPersonRow = excelSheet.createRow((short) 2);
			Cell cell0001 = salesPersonRow.createCell(0);
			cell0001.setCellValue("Sales Person Name: " + territorySalesResultBean.getCustomer());
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 3));

			Row yearAndMonthRow = excelSheet.createRow((short) 3);
			Cell cell002 = yearAndMonthRow.createCell(0);
			cell002.setCellValue("Month & Year: " + inputBean.getYear() + "&" + inputBean.getMonth());
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 3));

			Row typeRow = excelSheet.createRow((short) 4);
			Cell cell01 = typeRow.createCell(0);
			cell01.setCellValue("Type: " + inputBean.getType());
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 3));

			// Dynamic Port and customer list details

			if (territorySalesResultBean.getExcelDataList().size() > 0) {
				int portDetailRow = 5;
				for (int customerAndPortList = 0; customerAndPortList < territorySalesResultBean.getExcelDataList()
						.size(); customerAndPortList++) {

					Row row = excelSheet.createRow((short) portDetailRow++);
					row.setHeight((short) 700);

					 
					int podColumnCount = 0;

					Cell cell00 = row.createCell(podColumnCount++);
					cell00.setCellValue(inputBean.getRegion() + "-" + inputBean.getToRegion());
					cell00.setCellStyle(my_style3);

					Cell cell001 = row.createCell(podColumnCount++);
					cell001.setCellValue(" ");
					cell001.setCellStyle(my_style3);

					int cellRageAddress = 2;

					for (TerritorySalesBean obj : territorySalesResultBean.getExcelDataList().get(customerAndPortList)
							.get("podList")) {

						Cell cell3 = row.createCell((short) podColumnCount++);
						Cell cell010 = row.createCell((short) cellRageAddress + 1);
						cell010.setCellStyle(my_style3);
						cell3.setCellValue(obj.getPod());
						excelSheet.addMergedRegion(new CellRangeAddress(4, 4, cellRageAddress, cellRageAddress + 1));
						cell3.setCellStyle(my_style3);
						cellRageAddress = cellRageAddress + 2;
						podColumnCount++;

					}

					// 2ND Column
					Row row1 = excelSheet.createRow((short) portDetailRow++);
					row1.setHeight((short) 350);
					int count = 0;

					Cell cell = row1.createCell(count++);
					cell.setCellValue("CUSTOMER");
					cell.setCellStyle(my_style3);

					cell = row1.createCell(count++);
					cell.setCellValue("CAP");
					cell.setCellStyle(my_style3);

					for (int podCnt = 0; podCnt < territorySalesResultBean.getExcelDataList().get(customerAndPortList)
							.get("podList").size(); podCnt++) {

						cell = row1.createCell(count++);
						cell.setCellValue("REE TEUS");
						cell.setCellStyle(my_style3);

						cell = row1.createCell(count++);
						cell.setCellValue("DRY TEUS");
						cell.setCellStyle(my_style3);

					}

					// Customer list

					for (TerritorySalesBean obj : territorySalesResultBean.getExcelDataList().get(customerAndPortList)
							.get("editList")) {

						for (LocalDtlBean localDtl : obj.getLocalDtl()) {
							int localDtlCount = 0;
							Row localDtlRow = excelSheet.createRow((short) portDetailRow++);
							row1.setHeight((short) 350);

							Cell cell1 = localDtlRow.createCell(localDtlCount++);
							cell1.setCellValue(localDtl.getCustomer());
							cell1.setCellStyle(my_style3);

							Cell cell12 = localDtlRow.createCell(localDtlCount++);
							cell12.setCellValue("");
							cell12.setCellStyle(my_style3);

							for (int podCnt = 0; podCnt < territorySalesResultBean.getExcelDataList()
									.get(customerAndPortList).get("podList").size(); podCnt++) {

								Cell cell13 = localDtlRow.createCell(localDtlCount++);
								cell13.setCellValue(localDtl.getRatings().get(podCnt).getTeus() != null
										? localDtl.getRatings().get(podCnt).getTeus() : 0);
								cell13.setCellStyle(my_style3);

								Cell cell14 = localDtlRow.createCell(localDtlCount++);
								cell14.setCellValue(localDtl.getRatings().get(podCnt).getRev() != null
										? localDtl.getRatings().get(podCnt).getRev() : 0);
								cell14.setCellStyle(my_style3);
							}

						}
					}

					portDetailRow++;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setTerritorySalesExcelRows(XSSFSheet excelSheet, TerritorySalesResultBean rBean,
			TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 8;

		int si = 1;

		try {

			int totalCount = 0;
			List<Integer> totalList = new ArrayList<>();
			for (int teusCont = 0; teusCont < rBean.getCustomerAndTeus().size(); teusCont++) {

				Map<String, Object> mapStr = new HashMap<>();

				mapStr = (Map<String, Object>) rBean.getCustomerAndTeus().get(teusCont);
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;
				String[] teusArray = new String[] { " ", " " };
				String[] teusAndRevArray = new String[] { " ", " " };
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(mapStr.get("name").toString());

				cell = row.createCell(count++);

				cell.setCellStyle(my_style2);
				cell.setCellValue(mapStr.get("customer").toString());
 
				for (TerritorySalesBean beanObj : rBean.getPodList()) {

					if (mapStr.get(beanObj.getPod()) != null) {
						teusArray = mapStr.get(beanObj.getPod()).toString().split("###");

						if (inputBean.getType().equals("DRY")) {
							teusAndRevArray = teusArray[0].split("-");
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[0]));

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[1]));
						} else if (inputBean.getType().equals("REEFER")) {
							teusAndRevArray = teusArray[1].split("-");
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[0]));

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[1]));
						} else if (inputBean.getType().equals("ALL")) {

							String[] allStrArray1 = teusArray[0].split("-");
							String[] allStrArray2 = teusArray[1].split("-");
							Integer teusRevenue1 = (Integer.parseInt(allStrArray1[0])
									+ Integer.parseInt(allStrArray2[0]));
							Integer teusRevenue2 = (Integer.parseInt(allStrArray1[1])
									+ Integer.parseInt(allStrArray2[1]));

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(teusRevenue1);

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(teusRevenue2);
						} else {
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
						}
					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(0);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(0);
					}

				}

				totalCount++;

			}
			Row row = excelSheet.createRow(record++);
			Cell cell = row.createCell(0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("Total");

			cell = row.createCell(1);
			cell.setCellStyle(my_style2);
			cell.setCellValue(" ");
			int count = 2;
			char letterC = 'C';
			for (int teusCont = 0; teusCont < (totalCount + totalCount); teusCont++) {
				DecimalFormat d = new DecimalFormat("#.00");
				cell = row.createCell((short) count++);
				cell.setCellFormula("SUM(" + letterC + "7:" + letterC + "10)");
				cell.setCellValue(d.format(cell.getNumericCellValue()));
				cell.setCellStyle(my_style2);
				letterC++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	private void setTerritorySalesExcelRowsBk(XSSFSheet excelSheet, TerritorySalesResultBean rBean,
			TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 8;

		int si = 1;

		try {

			int totalCount = 0;
			List<Integer> totalList = new ArrayList<>();
			for (int teusCont = 0; teusCont < rBean.getCustomerAndTeus().size(); teusCont++) {

				Map<String, Object> mapStr = new HashMap<>();

				mapStr = (Map<String, Object>) rBean.getCustomerAndTeus().get(teusCont);
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;
				String[] teusArray = new String[] { " ", " " };
				String[] teusAndRevArray = new String[] { " ", " " };
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(mapStr.get("name").toString());

				cell = row.createCell(count++);

				cell.setCellStyle(my_style2);
				cell.setCellValue(mapStr.get("customer").toString());
 
				for (TerritorySalesBean beanObj : rBean.getPodList()) {

					if (mapStr.get(beanObj.getPod()) != null) {
						teusArray = mapStr.get(beanObj.getPod()).toString().split("###");

						if (inputBean.getType().equals("DRY")) {
							teusAndRevArray = teusArray[0].split("-");
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[0]));

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[1]));
						} else if (inputBean.getType().equals("REEFER")) {
							teusAndRevArray = teusArray[1].split("-");
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[0]));

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Integer.parseInt(teusAndRevArray[1]));
						} else if (inputBean.getType().equals("ALL")) {

							String[] allStrArray1 = teusArray[0].split("-");
							String[] allStrArray2 = teusArray[1].split("-");
							Integer teusRevenue1 = (Integer.parseInt(allStrArray1[0])
									+ Integer.parseInt(allStrArray2[0]));
							Integer teusRevenue2 = (Integer.parseInt(allStrArray1[1])
									+ Integer.parseInt(allStrArray2[1]));

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(teusRevenue1);

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(teusRevenue2);
						} else {
							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);

							cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
						}
					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(0);

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(0);
					}

				}

				totalCount++;

			}
			Row row = excelSheet.createRow(record++);
			Cell cell = row.createCell(0);
			cell.setCellStyle(my_style2);
			cell.setCellValue("Total");

			cell = row.createCell(1);
			cell.setCellStyle(my_style2);
			cell.setCellValue(" ");
			int count = 2;
			char letterC = 'C';
			for (int teusCont = 0; teusCont < (totalCount + totalCount); teusCont++) {
				DecimalFormat d = new DecimalFormat("#.00");
				cell = row.createCell((short) count++);
				cell.setCellFormula("SUM(" + letterC + "7:" + letterC + "10)");
				cell.setCellValue(d.format(cell.getNumericCellValue()));
				cell.setCellStyle(my_style2);
				letterC++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}

	private String writeExcel(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Territory_Summary_sheet.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Territory_Summary_sheet.xlsx";
	}

	@Override
	public TerritorySalesBean edit(String blNo) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.edit(blNo);
	}

	@Override
	public TerritorySalesBean update(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.update(bean);
	}

	@Override
	public TerritorySalesBean delete(String blNo) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.delete(blNo);
	}

	@Override
	public List<SelectivityBean> territoryList(String region) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.territoryList(region);
	}

	@Override
	public HashMap getTerritoryPortCodePair(TerritorySalesBean tsbean) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryPortCodePair(tsbean);
	}

	@Override
	public List getTerritoryPortCode(String no) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryPortCode(no);
	}

	@Override
	public TerritorySalesResultBean getSummaryList(TerritorySalesBean bean) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getSummaryList(bean);
	}

	@Override

	public List<TerritorySummaryReport> getTerritorSummaryReport(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getTerritorSummaryReport(bean);
	}

	@Override

	public List<TerritorySummaryReport> getLocationSummaryReport(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getLocationSummaryReport(bean);
	}

	@Override

	public List<TerritorySummaryReport> getCountryTerritorySummaryReport(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getCountryTerritorySummaryReport(bean);
	}

	@Override

	public List<TerritorySummaryReport> getCountryToRegionSummaryReport(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getCountryToRegionSummaryReport(bean);
	}

	@Override

	public List<TerritorySummaryReport> getRegionToRegionSummaryReport(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getRegionToRegionSummaryReport(bean);
	}
	
	
	
	// Territory_summary_Export_Excel
	
		@Override
		public List<TerritorySummaryReport> TerritorySummaryexportExcel(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
			
			List<TerritorySummaryReport> olvsact = TerritorySalesDAO.TerritorySummaryexportExcel(inputBean);
			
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
							font.setFontName("Century Gothic");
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
							font1.setFontName("Century Gothic");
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
							
							XSSFCellStyle wrapStyle = workbook.createCellStyle();
							wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
							wrapStyle.setWrapText(true);
							
							
							XSSFCellStyle my_style3 = workbook.createCellStyle();
							my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
							my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
							my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
							my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
							my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
							
							
							
						
							
				// Create a blank sheet
				XSSFSheet excelSheet = workbook.createSheet("Territory_Summary");

				// create main header
				setExcelMainHeaderTerritorySummary(excelSheet,my_style);
	            
				setExcelHeaderTerritorySummary(excelSheet,inputBean,my_style1,workbook);
				
				setExcelRowsBudgettabTerritorySummary(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
				// export excell
				String sFileUrl = SummarywriteExcel(workbook, exportFilesPath);
	 
			} catch (Exception e) {
				e.printStackTrace();
			}

			return olvsact;
		}
		
		
	private XSSFCellStyle dynamicSetCellStyle1(XSSFWorkbook workbook,Color color,int id){
			
			
		    XSSFCellStyle projStyle = (XSSFCellStyle) workbook.createCellStyle();
			XSSFColor my_color_flag = new XSSFColor(color);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Century Gothic");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			
	 			projStyle.setFont(font1);
				projStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				projStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				projStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
				projStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
				projStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
				projStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
				projStyle.setFillForegroundColor(my_color_flag);	
			 
			return projStyle;
		}
		
		
		
		private String SummarywriteExcel(XSSFWorkbook workbook, String exportFilesPath) {

			String l_str_file_out = exportFilesPath + "/Territory_Sales_sheet.xlsx";
			FileOutputStream fileOut = null;
			//System.out.println("filepath" + l_str_file_out);
			try {
				File file = new File(l_str_file_out);

				if (file.delete()) {
					//System.out.println(file.getName() + " is deleted");
				} else {
					//System.out.println("delete failed");
				}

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
			return "Territory_Sales_sheet.xlsx";
	}
		
		public void setExcelMainHeaderTerritorySummary(XSSFSheet excelSheet, XSSFCellStyle my_style) {
			Row row = excelSheet.createRow((short) 0);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 65));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue("Territory Summary List");
			cell.setCellStyle(my_style);
		}
	    
		private void setExcelHeaderTerritorySummary(XSSFSheet excelSheet, TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {

			try {

				Row rowhead = excelSheet.createRow((short) 2);
				
				rowhead.setHeight((short) 350);
				
				
				
				Cell cell0s = rowhead.createCell(0);
				cell0s.setCellStyle(my_style1);
				cell0s.setCellValue("REGION");
				
				Cell cell0s1 = rowhead.createCell(1);
				cell0s1.setCellStyle(my_style1);
				cell0s1.setCellValue(inputBean.getRegion());
				
				Cell celles = rowhead.createCell(2);
				celles.setCellStyle(my_style1);
				celles.setCellValue("COUNTRY");
				
				Cell celles1 = rowhead.createCell(3);
				celles1.setCellStyle(my_style1);
				celles1.setCellValue(inputBean.getCountry());
				
				Cell cellds = rowhead.createCell(4);
				cellds.setCellStyle(my_style1);
				cellds.setCellValue("POL");
				
				Cell cellqs1 = rowhead.createCell(5);
				cellqs1.setCellStyle(my_style1);
				cellqs1.setCellValue(inputBean.getPolregion());
				
				
				Cell cellas = rowhead.createCell(6);
				cellas.setCellStyle(my_style1);
				cellas.setCellValue("TERR CODE");
				
				Cell cellas1 = rowhead.createCell(7);
				cellas1.setCellStyle(my_style1);
				cellas1.setCellValue(inputBean.getTerritoryCode());
				
				Cell cellts = rowhead.createCell(8);
				cellts.setCellStyle(my_style1);
				cellts.setCellValue("MONTH");
				
				Cell cellts1 = rowhead.createCell(9);
				cellts1.setCellStyle(my_style1);
				cellts1.setCellValue(inputBean.getMonthName());
				
				Cell cellt0s = rowhead.createCell(10);
				cellt0s.setCellStyle(my_style1);
				cellt0s.setCellValue("YEAR");
				
				Cell cellh0s1 = rowhead.createCell(11);
				cellh0s1.setCellStyle(my_style1);
				cellh0s1.setCellValue(inputBean.getYear());
				
				
	           Row row = excelSheet.createRow((short) 4);
				
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellValue("SUMMARY");
				cell0.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
				
				Cell cell01 = row.createCell(1);
				cell01.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell01.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
				
				Cell cell2 = row.createCell(2);
				cell2.setCellValue("Far East");
				cell2.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell200 = row.createCell(3);
				cell200.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell200.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell201 = row.createCell(4);
				cell201.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell201.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell202 = row.createCell(5);
				cell202.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell202.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell203 = row.createCell(6);
				cell203.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell203.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell204 = row.createCell(7);
				cell204.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell204.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell205 = row.createCell(8);
				cell205.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell205.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));
				
				Cell cell206 = row.createCell(9);
				cell206.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell206.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));

				Cell cell3 = row.createCell(10);
				cell3.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell3.setCellValue("SOUTH EAST ASIA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 10, 17));
				
				
				Cell cell4 = row.createCell(18);
				cell4.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell4.setCellValue("SOUTH ASIA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 18, 25));
				
				Cell cell5 = row.createCell(26);
				cell5.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell5.setCellValue("MIDDLE EAST");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 26, 33));
				
				Cell cell6 = row.createCell(34);
				cell6.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell6.setCellValue("REDSEA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 34, 41));
				
				Cell cell7 = row.createCell(42);
				cell7.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell7.setCellValue("EAST AFRICA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 42, 49));
				
				Cell cellm8 = row.createCell(50);
				cellm8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm8.setCellValue("MEDITERRANEAN");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 50, 57));
				
				Cell cell8 = row.createCell(58);
				cell8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell8.setCellValue("TOTAL LOADING");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 58, 65));
				
				
				Row row1 = excelSheet.createRow((short) 5);
				row1.setHeight((short) 350);
				
				Cell cell9 = row1.createCell(0);
				cell9.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
				cell9.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
				
				Cell cell10 = row1.createCell(2);
				cell10.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell10.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 2, 5));
				
				Cell cell11 = row1.createCell(6);
				cell11.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell11.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 6, 9));
				
				Cell cell12 = row1.createCell(10);
				cell12.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell12.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 10, 13));
				
				Cell cell13 = row1.createCell(14);
				cell13.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell13.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 14, 17));
				
				Cell cell14 = row1.createCell(18);
				cell14.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell14.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 18, 21));
				
				Cell cell15 = row1.createCell(22);
				cell15.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell15.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 22, 25));
				
				Cell cell16 = row1.createCell(26);
				cell16.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell16.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 26, 29));
				
				Cell cell17 = row1.createCell(30);
				cell17.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell17.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 30, 33));
				
				//
				Cell cell18 = row1.createCell(34);
				cell18.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell18.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 34, 37));
				
				Cell cell19 = row1.createCell(38);
				cell19.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell19.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 38, 41));
				
				Cell cell20 = row1.createCell(42);
				cell20.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell20.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 42, 45));
				
				Cell cell21 = row1.createCell(46);
				cell21.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell21.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 46, 49));
				
				Cell cellm22 = row1.createCell(50);
				cellm22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm22.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 50, 53));
				
				Cell cellm23 = row1.createCell(54);
				cellm23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm23.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 54, 57));
				
				Cell cell22 = row1.createCell(58);
				cell22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell22.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 58, 61));
				
				Cell cell23 = row1.createCell(62);
				cell23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell23.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 62, 65));
				
				Row row2 = excelSheet.createRow((short) 6);
				row2.setHeight((short) 350);
				
//				Cell cell24 = row2.createCell(0);
//				cell24.setCellStyle(my_style1);
//				cell24.setCellValue("");

				Cell cell25 = row2.createCell(0);
				cell25.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell25.setCellValue("Customer");
				excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));

				Cell cell26 = row2.createCell(2);
				cell26.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell26.setCellValue("D20");

				Cell cell27 = row2.createCell(3);
				cell27.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell27.setCellValue("D40H");

				Cell cell28 = row2.createCell(4);
				cell28.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell28.setCellValue("R40H");
				
				Cell cell29 = row2.createCell(5);
				cell29.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell29.setCellValue("TEUS");
				
				Cell cell30 = row2.createCell(6);
				cell30.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell30.setCellValue("D20");

				Cell cell31 = row2.createCell(7);
				cell31.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell31.setCellValue("D40H");

				Cell cell32 = row2.createCell(8);
				cell32.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell32.setCellValue("R40H");
				
				Cell cell33 = row2.createCell(9);
				cell33.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell33.setCellValue("USD");
				
				Cell cell34 = row2.createCell(10);
				cell34.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell34.setCellValue("D20");

				Cell cell35 = row2.createCell(11);
				cell35.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell35.setCellValue("D40H");

				Cell cell36 = row2.createCell(12);
				cell36.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell36.setCellValue("R40H");
				
				Cell cell37 = row2.createCell(13);
				cell37.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell37.setCellValue("TEUS");
				
				Cell cell38 = row2.createCell(14);
				cell38.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell38.setCellValue("D20");

				Cell cell39 = row2.createCell(15);
				cell39.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell39.setCellValue("D40H");

				Cell cell40 = row2.createCell(16);
				cell40.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell40.setCellValue("R40H");
				
				Cell cell41 = row2.createCell(17);
				cell41.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell41.setCellValue("USD");
				
				Cell cell42 = row2.createCell(18);
				cell42.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell42.setCellValue("D20");

				Cell cell43 = row2.createCell(19);
				cell43.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell43.setCellValue("D40H");

				Cell cell44 = row2.createCell(20);
				cell44.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell44.setCellValue("R40H");
				
				Cell cell45 = row2.createCell(21);
				cell45.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell45.setCellValue("TEUS");
				
				
				Cell cell46 = row2.createCell(22);
				cell46.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell46.setCellValue("D20");

				Cell cell47 = row2.createCell(23);
				cell47.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell47.setCellValue("D40H");

				Cell cell48 = row2.createCell(24);
				cell48.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell48.setCellValue("R40H");
				
				Cell cell49 = row2.createCell(25);
				cell49.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell49.setCellValue("USD");
				
				Cell cell50 = row2.createCell(26);
				cell50.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell50.setCellValue("D20");

				Cell cell51 = row2.createCell(27);
				cell51.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell51.setCellValue("D40H");

				Cell cell52 = row2.createCell(28);
				cell52.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell52.setCellValue("R40H");
				
				Cell cell53 = row2.createCell(29);
				cell53.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell53.setCellValue("TEUS");
				
				
				Cell cell54 = row2.createCell(30);
				cell54.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell54.setCellValue("D20");

				Cell cell55 = row2.createCell(31);
				cell55.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell55.setCellValue("D40H");

				Cell cell56 = row2.createCell(32);
				cell56.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell56.setCellValue("R40H");
				
				Cell cell57 = row2.createCell(33);
				cell57.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell57.setCellValue("USD");
				
				
				Cell cell58 = row2.createCell(34);
				cell58.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell58.setCellValue("D20");

				Cell cell59 = row2.createCell(35);
				cell59.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell59.setCellValue("D40H");

				Cell cell60 = row2.createCell(36);
				cell60.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell60.setCellValue("R40H");
				
				Cell cell61 = row2.createCell(37);
				cell61.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell61.setCellValue("TEUS");
				
				
				Cell cell62 = row2.createCell(38);
				cell62.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell62.setCellValue("D20");

				Cell cell63 = row2.createCell(39);
				cell63.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell63.setCellValue("D40H");

				Cell cell64 = row2.createCell(40);
				cell64.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell64.setCellValue("R40H");
				
				Cell cell65 = row2.createCell(41);
				cell65.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell65.setCellValue("USD");
				
				
				Cell cell66 = row2.createCell(42);
				cell66.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell66.setCellValue("D20");

				Cell cell67 = row2.createCell(43);
				cell67.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell67.setCellValue("D40H");

				Cell cell68 = row2.createCell(44);
				cell68.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell68.setCellValue("R40H");
				
				Cell cell69 = row2.createCell(45);
				cell69.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell69.setCellValue("TEUS");
				
				
				Cell cell70 = row2.createCell(46);
				cell70.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell70.setCellValue("D20");

				Cell cell71 = row2.createCell(47);
				cell71.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell71.setCellValue("D40H");

				Cell cell72 = row2.createCell(48);
				cell72.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell72.setCellValue("R40H");
				
				Cell cell73 = row2.createCell(49);
				cell73.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell73.setCellValue("USD");
				
				
				Cell cellm74 = row2.createCell(50);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("D20");

				Cell cellm75 = row2.createCell(51);
				cellm75.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm75.setCellValue("D40H");

				Cell cellm76 = row2.createCell(52);
				cellm76.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm76.setCellValue("R40H");
				
				Cell cellm77 = row2.createCell(53);
				cellm77.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm77.setCellValue("TEUS");
				
				Cell cellm78 = row2.createCell(54);
				cellm78.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm78.setCellValue("D20");

				Cell cellm79 = row2.createCell(55);
				cellm79.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm79.setCellValue("D40H");

				Cell cellm80 = row2.createCell(56);
				cellm80.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm80.setCellValue("R40H");
				
				Cell cellm81 = row2.createCell(57);
				cellm81.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm81.setCellValue("USD");
				
				Cell cell74 = row2.createCell(58);
				cell74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell74.setCellValue("D20");

				Cell cell75 = row2.createCell(59);
				cell75.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell75.setCellValue("D40H");

				Cell cell76 = row2.createCell(60);
				cell76.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell76.setCellValue("R40H");
				
				Cell cell77 = row2.createCell(61);
				cell77.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell77.setCellValue("TEUS");
				
				Cell cell78 = row2.createCell(62);
				cell78.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell78.setCellValue("D20");

				Cell cell79 = row2.createCell(63);
				cell79.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell79.setCellValue("D40H");

				Cell cell80 = row2.createCell(64);
				cell80.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell80.setCellValue("R40H");
				
				Cell cell81 = row2.createCell(65);
				cell81.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell81.setCellValue("USD");
				
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	 		
		public void setExcelRowsBudgettabTerritorySummary(XSSFSheet excelSheet, List<TerritorySummaryReport> olvsact,
				XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
			int record = 7 ;
			
			try {
				
				double NA20 = 0.0;
				double NAd40 = 0.0;
				double NAr40 = 0.0;
				double NAo = 0.0;
				
				double NA201 = 0.0;
				double NAd401 = 0.0;
				double NAr401= 0.0;
				double NAo1 = 0.0;
				
				double NA202 = 0.0;
				double NAd402 = 0.0;
				double NAr402= 0.0;
				double NAo2 = 0.0;
				
				double NA203 = 0.0;
				double NAd403 = 0.0;
				double NAr403= 0.0;
				double NAo3 = 0.0;
				
				double NA204 = 0.0;
				double NAd404 = 0.0;
				double NAr404= 0.0;
				double NAo4 = 0.0;
				
				double NA205 = 0.0;
				double NAd405 = 0.0;
				double NAr405= 0.0;
				double NAo5 = 0.0;
				
				double NA206 = 0.0;
				double NAd406 = 0.0;
				double NAr406= 0.0;
				double NAo6 = 0.0;
				
				double NA207 = 0.0;
				double NAd407 = 0.0;
				double NAr407= 0.0;
				double NAo7 = 0.0;
				
				double NA208 = 0.0;
				double NAd408 = 0.0;
				double NAr408= 0.0;
				double NAo8 = 0.0;
				
				double NA209 = 0.0;
				double NAd409 = 0.0;
				double NAr409= 0.0;
				double NAo9 = 0.0;
				
				double NA2010 = 0.0;
				double NAd4010 = 0.0;
				double NAr4010= 0.0;
				double NAo10 = 0.0;
				
				double NA2011 = 0.0;
				double NAd4011 = 0.0;
				double NAr4011= 0.0;
				double NAo11 = 0.0;
				
				double NA2012 = 0.0;
				double NAd4012 = 0.0;
				double NAr4012= 0.0;
				double NAo12 = 0.0;
				
				double NA2013 = 0.0;
				double NAd4013 = 0.0;
				double NAr4013= 0.0;
				double NAo13 = 0.0;
				
				double NA2014 = 0.0;
				double NAd4014 = 0.0;
				double NAr4014= 0.0;
				double NAo14 = 0.0;
				
				double NA2015 = 0.0;
				double NAd4015 = 0.0;
				double NAr4015= 0.0;
				double NAo15 = 0.0;

				for (TerritorySummaryReport blList : olvsact) {
					Row row = excelSheet.createRow(record++);
					row.setHeight((short) 350);
					int count = 0;
						
					Cell cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(blList.getCustcode());
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
					
					Cell cellP0 = row.createCell(count++);
					cellP0.setCellStyle(my_style2);
				    cellP0.setCellValue("");
					excelSheet.addMergedRegion(new CellRangeAddress(record-1,record-1,0,1));
					
					//North Asia
					Cell cellP6 = row.createCell(count++);
					cellP6.setCellStyle(my_style2);
					cellP6.setCellValue(Integer.parseInt(blList.getNAod20()));
					NA20 = NA20 + Integer.parseInt(blList.getNAod20());
					
					
					Cell cellP7 = row.createCell(count++);
					cellP7.setCellStyle(my_style2);
					cellP7.setCellValue(Integer.parseInt(blList.getNAod40h()));
					NAd40 = NAd40 + Integer.parseInt(blList.getNAod40h());
					
					Cell cellP8 = row.createCell(count++);
					cellP8.setCellStyle(my_style2);
					cellP8.setCellValue(Integer.parseInt(blList.getNAor40h()));
					NAr40 = NAr40 + Integer.parseInt(blList.getNAor40h());

					Cell cellP9 = row.createCell(count++);
					cellP9.setCellStyle(my_style2);
					cellP9.setCellValue(Integer.parseInt(blList.getNAotues()));
					NAo = NAo + Integer.parseInt(blList.getNAotues());

					Cell cellP10 = row.createCell(count++);
					cellP10.setCellStyle(my_style2);
					cellP10.setCellValue(Double.parseDouble(blList.getNArd20()));
					NA201 = NA201 + Double.parseDouble(blList.getNArd20());

					Cell cellP11 = row.createCell(count++);
					cellP11.setCellStyle(my_style2);
					cellP11.setCellValue(Double.parseDouble(blList.getNArd40h()));
					NAd401 = NAd401 + Double.parseDouble(blList.getNArd40h());
					
					Cell cellP12 = row.createCell(count++);
					cellP12.setCellStyle(my_style2);
					cellP12.setCellValue(Double.parseDouble(blList.getNArr40h()));
					NAr401 = NAr401 + Double.parseDouble(blList.getNArr40h());
					
					
					Cell cellP13 = row.createCell(count++);
					cellP13.setCellStyle(my_style2);
					cellP13.setCellValue(Double.parseDouble(blList.getNArusd()));
					NAo1 = NAo1 + Double.parseDouble(blList.getNArusd());
					
					//// SOUTH EAST ASIA OUTLOOK
					Cell cellP14 = row.createCell(count++);
					cellP14.setCellStyle(my_style2);
					cellP14.setCellValue(Integer.parseInt(blList.getSEAod20()));
					NA202 = NA202 + Integer.parseInt(blList.getSEAod20());
					
					Cell cellP15 = row.createCell(count++);
					cellP15.setCellStyle(my_style2);
					cellP15.setCellValue(Integer.parseInt(blList.getSEAod40h()));
					NAd402 = NAd402 + Integer.parseInt(blList.getSEAod40h());
					
					Cell cellP16 = row.createCell(count++);
					cellP16.setCellStyle(my_style2);
					cellP16.setCellValue(Integer.parseInt(blList.getSEAor40h()));
					NAr402 = NAr402 + Integer.parseInt(blList.getSEAor40h());
					
					Cell cellP17 = row.createCell(count++);
					cellP17.setCellStyle(my_style2);
					cellP17.setCellValue(Integer.parseInt(blList.getSEAotues()));
					NAo2 = NAo2 + Integer.parseInt(blList.getSEAotues());
					
					//South East Asia REVENUE(USD)Cell cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(blList.getCustcode());
					Cell cellP18 = row.createCell(count++);
					cellP18.setCellStyle(my_style2);
					cellP18.setCellValue(Double.parseDouble(blList.getSEArd20()));
					NA203 = NA203 + Double.parseDouble(blList.getSEArd20());
					
					Cell cellP19 = row.createCell(count++);
					cellP19.setCellStyle(my_style2);
					cellP19.setCellValue(Double.parseDouble(blList.getSEArd40h()));
					NAd403 = NAd403 + Double.parseDouble(blList.getSEArd40h());

					Cell cellP20 = row.createCell(count++);
					cellP20.setCellStyle(my_style2);
					cellP20.setCellValue(Double.parseDouble(blList.getSEArr40h()));
					NAr403 = NAr403 + Double.parseDouble(blList.getSEArr40h());

					Cell cellP21 = row.createCell(count++);
					cellP21.setCellStyle(my_style2);
					cellP21.setCellValue(Double.parseDouble(blList.getSEArusd()));
					NAo3 = NAo3 + Double.parseDouble(blList.getSEArusd());
	                
					///    SOUTH ASIA  OUTLOOK
					Cell cellP22 = row.createCell(count++);
					cellP22.setCellStyle(my_style2);
					cellP22.setCellValue(Integer.parseInt(blList.getSAod20()));
					NA204 = NA204 + Integer.parseInt(blList.getSAod20());

					Cell cellP23 = row.createCell(count++);
					cellP23.setCellStyle(my_style2);
					cellP23.setCellValue(Integer.parseInt(blList.getSAod40h()));
					NAd404 = NAd404 + Integer.parseInt(blList.getSAod40h());
					
					Cell cellP24 = row.createCell(count++);
					cellP24.setCellStyle(my_style2);
					cellP24.setCellValue(Integer.parseInt(blList.getSAor40h()));
					NAr404 = NAr404 + Integer.parseInt(blList.getSAor40h());
					
					
					Cell cellP25 = row.createCell(count++);
					cellP25.setCellStyle(my_style2);
					cellP25.setCellValue(Integer.parseInt(blList.getSAotues()));
					NAo4 = NAo4 + Integer.parseInt(blList.getSAotues());
					
					//// SOUTH ASIA  REVENUE(USD)
					Cell cellP26 = row.createCell(count++);
					cellP26.setCellStyle(my_style2);
					cellP26.setCellValue(Double.parseDouble(blList.getSArd20()));
					NA205 = NA205 + Double.parseDouble(blList.getSArd20());
					
					Cell cellP27 = row.createCell(count++);
					cellP27.setCellStyle(my_style2);
					cellP27.setCellValue(Double.parseDouble(blList.getSArd40h()));
					NAd405= NAd405 + Double.parseDouble(blList.getSArd40h());
					
					Cell cellP28 = row.createCell(count++);
					cellP28.setCellStyle(my_style2);
					cellP28.setCellValue(Double.parseDouble(blList.getSArr40h()));
					NAr405 = NAr405 + Double.parseDouble(blList.getSArr40h());
					
					Cell cellP29 = row.createCell(count++);
					cellP29.setCellStyle(my_style2);
					cellP29.setCellValue(Double.parseDouble(blList.getSArusd()));
					NAo5 = NAo5 + Double.parseDouble(blList.getSArusd());
					
					//   MIDDLE EAST OUTLOOK
					Cell cellP30 = row.createCell(count++);
					cellP30.setCellStyle(my_style2);
					cellP30.setCellValue(Integer.parseInt(blList.getMEod20()));
					NA206 = NA206 + Integer.parseInt(blList.getMEod20());
					
					Cell cellP31 = row.createCell(count++);
					cellP31.setCellStyle(my_style2);
					cellP31.setCellValue(Integer.parseInt(blList.getMEod40h()));
					NAd406 = NAd406 + Integer.parseInt(blList.getMEod40h());

					Cell cellP32 = row.createCell(count++);
					cellP32.setCellStyle(my_style2);
					cellP32.setCellValue(Integer.parseInt(blList.getMEor40h()));
					NAr406 = NAr406 + Integer.parseInt(blList.getMEor40h());

					Cell cellP33 = row.createCell(count++);
					cellP33.setCellStyle(my_style2);
					cellP33.setCellValue(Integer.parseInt(blList.getMEotues()));
					NAo6 = NAo6 + Integer.parseInt(blList.getMEotues());
					
					// MIDDLE EAST REVENUE(USD)
					Cell cellP34 = row.createCell(count++);
					cellP34.setCellStyle(my_style2);
					cellP34.setCellValue(Double.parseDouble(blList.getMErd20()));
					NA207 = NA207 + Double.parseDouble(blList.getMErd20());

					Cell cellP35 = row.createCell(count++);
					cellP35.setCellStyle(my_style2);
					cellP35.setCellValue(Double.parseDouble(blList.getMErd40h()));
					NAd407 = NAd407 + Double.parseDouble(blList.getMErd40h());
					
					Cell cellP36 = row.createCell(count++);
					cellP36.setCellStyle(my_style2);
					cellP36.setCellValue(Double.parseDouble(blList.getMErr40h()));
					NAr407 = NAr407 + Double.parseDouble(blList.getMErr40h());
					
					Cell cellP37 = row.createCell(count++);
					cellP37.setCellStyle(my_style2);
					cellP37.setCellValue(Double.parseDouble(blList.getMErusd()));
					NAo7 = NAo7 + Double.parseDouble(blList.getMErusd());
					
					// REDSEA OUTLOOK 
					Cell cellP38 = row.createCell(count++);
					cellP38.setCellStyle(my_style2);
					cellP38.setCellValue(Integer.parseInt(blList.getRSod20()));
					NA208 = NA208 + Integer.parseInt(blList.getRSod20());
					
					Cell cellP39 = row.createCell(count++);
					cellP39.setCellStyle(my_style2);
					cellP39.setCellValue(Integer.parseInt(blList.getRSod40h()));
					NAd408 = NAd408 + Integer.parseInt(blList.getRSod40h());
					
					Cell cellP40 = row.createCell(count++);
					cellP40.setCellStyle(my_style2);
					cellP40.setCellValue(Integer.parseInt(blList.getRSor40h()));
					NAr408 = NAr408 + Integer.parseInt(blList.getRSor40h());
					
					Cell cellP41 = row.createCell(count++);
					cellP41.setCellStyle(my_style2);
					cellP41.setCellValue(Integer.parseInt(blList.getRSotues()));
					NAo8 = NAo8 + Integer.parseInt(blList.getRSotues());
					
					// REDSEA REVENUE(USD)
					Cell cellP42 = row.createCell(count++);
					cellP42.setCellStyle(my_style2);
					cellP42.setCellValue(Double.parseDouble(blList.getRSrd20()));
					NA209 = NA209 + Double.parseDouble(blList.getRSrd20());
					
					Cell cellP43 = row.createCell(count++);
					cellP43.setCellStyle(my_style2);
					cellP43.setCellValue(Double.parseDouble(blList.getRSrd40h()));
					NAd409 = NAd409 + Double.parseDouble(blList.getRSrd40h());

					Cell cellP44 = row.createCell(count++);
					cellP44.setCellStyle(my_style2);
					cellP44.setCellValue(Double.parseDouble(blList.getRSrr40h()));
					NAr409 = NAr409 + Double.parseDouble(blList.getRSrr40h());

					Cell cellP45 = row.createCell(count++);
					cellP45.setCellStyle(my_style2);
					cellP45.setCellValue(Double.parseDouble(blList.getRSrusd()));
					NAo9 = NAo9 + Double.parseDouble(blList.getRSrusd());
					
					/// EAST AFRICA OUTLOOK

					Cell cellP46 = row.createCell(count++);
					cellP46.setCellStyle(my_style2);
					cellP46.setCellValue(Integer.parseInt(blList.getEAod20()));
					NA2010 = NA2010 + Integer.parseInt(blList.getEAod20());

					Cell cellP47 = row.createCell(count++);
					cellP47.setCellStyle(my_style2);
					cellP47.setCellValue(Integer.parseInt(blList.getEAod40h()));
					NAd4010 = NAd4010 + Integer.parseInt(blList.getEAod40h());
					
					Cell cellP48 = row.createCell(count++);
					cellP48.setCellStyle(my_style2);
					cellP48.setCellValue(Integer.parseInt(blList.getEAor40h()));
					NAr4010 = NAr4010 + Integer.parseInt(blList.getEAor40h());
					
					
					Cell cellP49 = row.createCell(count++);
					cellP49.setCellStyle(my_style2);
					cellP49.setCellValue(Integer.parseInt(blList.getEAotues()));
					NAo10 = NAo10 + Integer.parseInt(blList.getEAotues());
					
					/// EAST AFRICA REVENUE(USD)
					Cell cellP50 = row.createCell(count++);
					cellP50.setCellStyle(my_style2);
					cellP50.setCellValue(Double.parseDouble(blList.getEArd20()));
					NA2011 = NA2011 + Double.parseDouble(blList.getEArd20());
					
					Cell cellP51 = row.createCell(count++);
					cellP51.setCellStyle(my_style2);
					cellP51.setCellValue(Double.parseDouble(blList.getEArd40h()));
					NAd4011 = NAd4011 + Double.parseDouble(blList.getEArd40h());
					
					Cell cellP52 = row.createCell(count++);
					cellP52.setCellStyle(my_style2);
					cellP52.setCellValue(Double.parseDouble(blList.getEArr40h()));
					NAr4011 = NAr4011 + Double.parseDouble(blList.getEArr40h());
					
					Cell cellP53 = row.createCell(count++);
					cellP53.setCellStyle(my_style2);
					cellP53.setCellValue(Double.parseDouble(blList.getEArusd()));
					NAo11 = NAo11 + Double.parseDouble(blList.getEArusd());
					
					/// MEDITERRANEAN OUTLOOK

					Cell cellPm46 = row.createCell(count++);
					cellPm46.setCellStyle(my_style2);
					cellPm46.setCellValue(Integer.parseInt(blList.getMEDod20()));
					NA2012 = NA2012 + Integer.parseInt(blList.getMEDod20());

					Cell cellPm47 = row.createCell(count++);
					cellPm47.setCellStyle(my_style2);
					cellPm47.setCellValue(Integer.parseInt(blList.getMEDod40h()));
					NAd4012 = NAd4012 + Integer.parseInt(blList.getMEDod40h());
					
					Cell cellPm48 = row.createCell(count++);
					cellPm48.setCellStyle(my_style2);
					cellPm48.setCellValue(Integer.parseInt(blList.getMEDor40h()));
					NAr4012 = NAr4012 + Integer.parseInt(blList.getMEDor40h());
					
					
					Cell cellPm49 = row.createCell(count++);
					cellPm49.setCellStyle(my_style2);
					cellPm49.setCellValue(Integer.parseInt(blList.getMEDotues()));
					NAo12 = NAo12 + Integer.parseInt(blList.getMEDotues());
					
					/// MEDITERRANEAN REVENUE(USD)
					Cell cellPm50 = row.createCell(count++);
					cellPm50.setCellStyle(my_style2);
					cellPm50.setCellValue(Double.parseDouble(blList.getMEDrd20()));
					NA2013 = NA2013 + Double.parseDouble(blList.getMEDrd20());
					
					Cell cellPm51 = row.createCell(count++);
					cellPm51.setCellStyle(my_style2);
					cellPm51.setCellValue(Double.parseDouble(blList.getMEDrd40h()));
					NAd4013 = NAd4013 + Double.parseDouble(blList.getMEDrd40h());
					
					Cell cellPm52 = row.createCell(count++);
					cellPm52.setCellStyle(my_style2);
					cellPm52.setCellValue(Double.parseDouble(blList.getMEDrr40h()));
					NAr4013 = NAr4013 + Double.parseDouble(blList.getMEDrr40h());
					
					Cell cellPm53 = row.createCell(count++);
					cellPm53.setCellStyle(my_style2);
					cellPm53.setCellValue(Double.parseDouble(blList.getMEDrusd()));
					NAo13 = NAo13 + Double.parseDouble(blList.getMEDrusd());
					
					//   TOTAL LOADING OUTLOOK
					Cell cellP54 = row.createCell(count++);
					cellP54.setCellStyle(my_style2);
					cellP54.setCellValue(Integer.parseInt(blList.getTOTLod20()));
					NA2014 = NA2014 + Integer.parseInt(blList.getTOTLod20());
					
					Cell cellP55 = row.createCell(count++);
					cellP55.setCellStyle(my_style2);
					cellP55.setCellValue(Integer.parseInt(blList.getTOTLod40h()));
					NAd4014 = NAd4014 + Integer.parseInt(blList.getTOTLod40h());

					Cell cellP56 = row.createCell(count++);
					cellP56.setCellStyle(my_style2);
					cellP56.setCellValue(Integer.parseInt(blList.getTOTLor40h()));
					NAr4014 = NAr4014 + Integer.parseInt(blList.getTOTLor40h());

					Cell cellP57 = row.createCell(count++);
					cellP57.setCellStyle(my_style2);
					cellP57.setCellValue(Integer.parseInt(blList.getTOTLotues()));
					NAo14 = NAo14 + Integer.parseInt(blList.getTOTLotues());
	                
				    //   TOTAL LOADING REVENUE(USD)
					
					Cell cellP58 = row.createCell(count++);
					cellP58.setCellStyle(my_style2);
					cellP58.setCellValue(Double.parseDouble(blList.getTOTLrd20()));
					NA2015 = NA2015 + Double.parseDouble(blList.getTOTLrd20());

					Cell cellP59 = row.createCell(count++);
					cellP59.setCellStyle(my_style2);
					cellP59.setCellValue(Double.parseDouble(blList.getTOTLrd40h()));
					NAd4015 = NAd4015 + Double.parseDouble(blList.getTOTLrd40h());
					
					Cell cellP60 = row.createCell(count++);
					cellP60.setCellStyle(my_style2);
					cellP60.setCellValue(Double.parseDouble(blList.getTOTLrr40h()));
					NAr4015 = NAr4015 + Double.parseDouble(blList.getTOTLrr40h());
					
					Cell cellP61 = row.createCell(count++);
					cellP61.setCellStyle(my_style2);
					cellP61.setCellValue(Double.parseDouble(blList.getTOTLrusd()));
					NAo15 = NAo15 + Double.parseDouble(blList.getTOTLrusd());
					
					
					
				}

				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
	            excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
				
				int count = 2;
				
				Cell cellP1 = row.createCell(0);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue("TOTAL");
				
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA20);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd40);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr40);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA201);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd401);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr401);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo1);
				
				//// SOUTH EAST ASIA OUTLOOK 1
				
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA202);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd402);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr402);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo2);
				
			//// SOUTH EAST ASIA OUTLOOK 2
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA203);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd403);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr403);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo3);
				
			//// SOUTH ASIA  REVENUE(USD) 1
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA204);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd404);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr404);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo4);
				
			//// SOUTH ASIA  REVENUE(USD) 2
				
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA205);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd405);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr405);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo5);
						
						//   MIDDLE EAST OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA206);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd406);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr406);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo6);
						
					//   MIDDLE EAST OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA207);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd407);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr407);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo7);	
						
						// REDSEA OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA208);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd408);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr408);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo8);
						
					/// REDSEA OUTLOOK  2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA209);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd409);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr409);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo9);		
						
						
						/// EAST AFRICA OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2010);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4010);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4010);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo10);
						
						/// EAST AFRICA OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2011);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4011);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4011);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo11);	
						
						/// MEDITERRANEAN OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2012);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4012);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4012);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo12);
						
						/// MEDITERRANEAN OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2013);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4013);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4013);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo13);	
						
						
					//   TOTAL LOADING OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2014);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4014);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4014);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo14);
						
						/// MEDITERRANEAN OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2015);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4015);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4015);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo15);	
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	

		///// Location Summary Export Excel
		
		@Override
		public List<TerritorySummaryReport> LocationExportExcel(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
			
			List<TerritorySummaryReport> olvsact = TerritorySalesDAO.LocationSummaryExportExcel(inputBean);
			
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
							font.setFontName("Century Gothic");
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
							font1.setFontName("Century Gothic");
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
							
							XSSFCellStyle wrapStyle = workbook.createCellStyle();
							wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
							wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
							wrapStyle.setWrapText(true);
							
							
							XSSFCellStyle my_style3 = workbook.createCellStyle();
							my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
							my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
							my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
							my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
							my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
							
				// Create a blank sheet
				XSSFSheet excelSheet = workbook.createSheet("LocationSummary");
				
				// create main header
				setExcelMainHeaderLocationSummary(excelSheet,my_style);
	            
				setExcelHeaderLocationSummary(excelSheet,inputBean,my_style1,workbook);
				
				setExcelRowsBudgettabLocationSummary(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
				
				// export excell
				String sFileUrl = LocationSummarywriteExcel(workbook, exportFilesPath);
	 
			} catch (Exception e) {
				e.printStackTrace();
			}

			return olvsact;
		}
		

		private String LocationSummarywriteExcel(XSSFWorkbook workbook, String exportFilesPath) {

			String l_str_file_out = exportFilesPath + "/Location_Summary_sheet.xlsx";
			FileOutputStream fileOut = null;
			//System.out.println("filepath" + l_str_file_out);
			try {
				File file = new File(l_str_file_out);

				if (file.delete()) {
					//System.out.println(file.getName() + " is deleted");
				} else {
					//System.out.println("delete failed");
				}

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
			return "Location_Summary_sheet.xlsx";
	}

		public void setExcelMainHeaderLocationSummary(XSSFSheet excelSheet, XSSFCellStyle my_style) {
			Row row = excelSheet.createRow((short) 0);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 65));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue("Location Summary List");
			cell.setCellStyle(my_style);
		}
	    
		private void setExcelHeaderLocationSummary(XSSFSheet excelSheet, TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {

			try {
				
	          Row rowhead = excelSheet.createRow((short) 2);
				
				rowhead.setHeight((short) 350);
				
				
				
				Cell cell0s = rowhead.createCell(0);
				cell0s.setCellStyle(my_style1);
				cell0s.setCellValue("REGION");
				
				Cell cell0s1 = rowhead.createCell(1);
				cell0s1.setCellStyle(my_style1);
				cell0s1.setCellValue(inputBean.getRegion());
				
				Cell celles = rowhead.createCell(2);
				celles.setCellStyle(my_style1);
				celles.setCellValue("COUNTRY");
				
				Cell celles1 = rowhead.createCell(3);
				celles1.setCellStyle(my_style1);
				celles1.setCellValue(inputBean.getCountry());
				
				Cell cellds = rowhead.createCell(4);
				cellds.setCellStyle(my_style1);
				cellds.setCellValue("POL");
				
				Cell cellqs1 = rowhead.createCell(5);
				cellqs1.setCellStyle(my_style1);
				cellqs1.setCellValue(inputBean.getPolregion());
				
				Cell cellts = rowhead.createCell(6);
				cellts.setCellStyle(my_style1);
				cellts.setCellValue("MONTH");
				
				Cell cellts1 = rowhead.createCell(7);
				cellts1.setCellStyle(my_style1);
				cellts1.setCellValue(inputBean.getMonthName());
				
				Cell cellt0s = rowhead.createCell(8);
				cellt0s.setCellStyle(my_style1);
				cellt0s.setCellValue("YEAR");
				
				Cell cellh0s1 = rowhead.createCell(9);
				cellh0s1.setCellStyle(my_style1);
				cellh0s1.setCellValue(inputBean.getYear());
				

				Row row = excelSheet.createRow((short) 4);
				
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				//cell0.setCellValue("SUMMARY");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell2.setCellValue("Far East");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));


				Cell cell3 = row.createCell(10);
				cell3.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell3.setCellValue("SOUTH EAST ASIA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 10, 17));


				Cell cell4 = row.createCell(18);
				cell4.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell4.setCellValue("SOUTH ASIA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 18, 25));
				
				Cell cell5 = row.createCell(26);
				cell5.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell5.setCellValue("MIDDLE EAST");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 26, 33));
				
				Cell cell6 = row.createCell(34);
				cell6.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell6.setCellValue("REDSEA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 34, 41));
				
				Cell cell7 = row.createCell(42);
				cell7.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell7.setCellValue("EAST AFRICA");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 42, 49));
				
				Cell cellm8 = row.createCell(50);
				cellm8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm8.setCellValue("MEDITERRANEAN");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 50, 57));
				
				Cell cell8 = row.createCell(58);
				cell8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell8.setCellValue("TOTAL LOADING");
				excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 58, 65));
				
				
				Row row1 = excelSheet.createRow((short) 5);
				row1.setHeight((short) 350);
				
				Cell cell9 = row1.createCell(0);
				cell9.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
				cell9.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
				
				Cell cell10 = row1.createCell(2);
				cell10.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell10.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 2, 5));
				
				Cell cell11 = row1.createCell(6);
				cell11.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell11.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 6, 9));
				
				Cell cell12 = row1.createCell(10);
				cell12.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell12.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 10, 13));
				
				Cell cell13 = row1.createCell(14);
				cell13.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell13.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 14, 17));
				
				Cell cell14 = row1.createCell(18);
				cell14.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell14.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 18, 21));
				
				Cell cell15 = row1.createCell(22);
				cell15.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell15.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 22, 25));
				
				Cell cell16 = row1.createCell(26);
				cell16.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell16.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 26, 29));
				
				Cell cell17 = row1.createCell(30);
				cell17.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell17.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 30, 33));
				
				//
				Cell cell18 = row1.createCell(34);
				cell18.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell18.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 34, 37));
				
				Cell cell19 = row1.createCell(38);
				cell19.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell19.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 38, 41));
				
				Cell cell20 = row1.createCell(42);
				cell20.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell20.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 42, 45));
				
				Cell cell21 = row1.createCell(46);
				cell21.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell21.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 46, 49));
				
				Cell cellm22 = row1.createCell(50);
				cellm22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm22.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 50, 53));
				
				Cell cellm23 = row1.createCell(54);
				cellm23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm23.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 54, 57));
				
				Cell cell22 = row1.createCell(58);
				cell22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell22.setCellValue("OUTLOOK");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 58, 61));
				
				Cell cell23 = row1.createCell(62);
				cell23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell23.setCellValue("REVENUE(USD)");
				excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 62, 65));
				
				Row row2 = excelSheet.createRow((short) 6);
				row2.setHeight((short) 350);
				
				Cell cell25 = row2.createCell(0);
				cell25.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell25.setCellValue("TERRITORY");
				excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));

				Cell cell26 = row2.createCell(2);
				cell26.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell26.setCellValue("D20");

				Cell cell27 = row2.createCell(3);
				cell27.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell27.setCellValue("D40H");

				Cell cell28 = row2.createCell(4);
				cell28.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell28.setCellValue("R40H");
				
				Cell cell29 = row2.createCell(5);
				cell29.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell29.setCellValue("TEUS");
				
				Cell cell30 = row2.createCell(6);
				cell30.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell30.setCellValue("D20");

				Cell cell31 = row2.createCell(7);
				cell31.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell31.setCellValue("D40H");

				Cell cell32 = row2.createCell(8);
				cell32.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell32.setCellValue("R40H");
				
				Cell cell33 = row2.createCell(9);
				cell33.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell33.setCellValue("USD");
				
				Cell cell34 = row2.createCell(10);
				cell34.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell34.setCellValue("D20");

				Cell cell35 = row2.createCell(11);
				cell35.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell35.setCellValue("D40H");

				Cell cell36 = row2.createCell(12);
				cell36.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell36.setCellValue("R40H");
				
				Cell cell37 = row2.createCell(13);
				cell37.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell37.setCellValue("TEUS");
				
				Cell cell38 = row2.createCell(14);
				cell38.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell38.setCellValue("D20");

				Cell cell39 = row2.createCell(15);
				cell39.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell39.setCellValue("D40H");

				Cell cell40 = row2.createCell(16);
				cell40.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell40.setCellValue("R40H");
				
				Cell cell41 = row2.createCell(17);
				cell41.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
				cell41.setCellValue("USD");
				
				Cell cell42 = row2.createCell(18);
				cell42.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell42.setCellValue("D20");

				Cell cell43 = row2.createCell(19);
				cell43.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell43.setCellValue("D40H");

				Cell cell44 = row2.createCell(20);
				cell44.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell44.setCellValue("R40H");
				
				Cell cell45 = row2.createCell(21);
				cell45.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell45.setCellValue("TEUS");
				
				
				Cell cell46 = row2.createCell(22);
				cell46.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell46.setCellValue("D20");

				Cell cell47 = row2.createCell(23);
				cell47.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell47.setCellValue("D40H");

				Cell cell48 = row2.createCell(24);
				cell48.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell48.setCellValue("R40H");
				
				Cell cell49 = row2.createCell(25);
				cell49.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
				cell49.setCellValue("USD");
				
				Cell cell50 = row2.createCell(26);
				cell50.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell50.setCellValue("D20");

				Cell cell51 = row2.createCell(27);
				cell51.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell51.setCellValue("D40H");

				Cell cell52 = row2.createCell(28);
				cell52.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell52.setCellValue("R40H");
				
				Cell cell53 = row2.createCell(29);
				cell53.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell53.setCellValue("TEUS");
				
				
				Cell cell54 = row2.createCell(30);
				cell54.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell54.setCellValue("D20");

				Cell cell55 = row2.createCell(31);
				cell55.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell55.setCellValue("D40H");

				Cell cell56 = row2.createCell(32);
				cell56.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell56.setCellValue("R40H");
				
				Cell cell57 = row2.createCell(33);
				cell57.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
				cell57.setCellValue("USD");
				
				
				Cell cell58 = row2.createCell(34);
				cell58.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell58.setCellValue("D20");

				Cell cell59 = row2.createCell(35);
				cell59.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell59.setCellValue("D40H");

				Cell cell60 = row2.createCell(36);
				cell60.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell60.setCellValue("R40H");
				
				Cell cell61 = row2.createCell(37);
				cell61.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell61.setCellValue("TEUS");
				
				
				Cell cell62 = row2.createCell(38);
				cell62.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell62.setCellValue("D20");

				Cell cell63 = row2.createCell(39);
				cell63.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell63.setCellValue("D40H");

				Cell cell64 = row2.createCell(40);
				cell64.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell64.setCellValue("R40H");
				
				Cell cell65 = row2.createCell(41);
				cell65.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
				cell65.setCellValue("USD");
				
				
				Cell cell66 = row2.createCell(42);
				cell66.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell66.setCellValue("D20");

				Cell cell67 = row2.createCell(43);
				cell67.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell67.setCellValue("D40H");

				Cell cell68 = row2.createCell(44);
				cell68.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell68.setCellValue("R40H");
				
				Cell cell69 = row2.createCell(45);
				cell69.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell69.setCellValue("TEUS");
				
				
				Cell cell70 = row2.createCell(46);
				cell70.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell70.setCellValue("D20");

				Cell cell71 = row2.createCell(47);
				cell71.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell71.setCellValue("D40H");

				Cell cell72 = row2.createCell(48);
				cell72.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell72.setCellValue("R40H");
				
				Cell cell73 = row2.createCell(49);
				cell73.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
				cell73.setCellValue("USD");
				
				
				Cell cellm74 = row2.createCell(50);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("D20");

				cellm74 = row2.createCell(51);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("D40H");

			    cellm74 = row2.createCell(52);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("R40H");
				
				cellm74 = row2.createCell(53);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("TEUS");
				
				cellm74 = row2.createCell(54);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("D20");

				cellm74 = row2.createCell(55);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("D40H");

				cellm74 = row2.createCell(56);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("R40H");
				
				cellm74 = row2.createCell(57);
				cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
				cellm74.setCellValue("USD");
				
				Cell cell74 = row2.createCell(58);
				cell74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell74.setCellValue("D20");

				Cell cell75 = row2.createCell(59);
				cell75.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell75.setCellValue("D40H");

				Cell cell76 = row2.createCell(60);
				cell76.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell76.setCellValue("R40H");
				
				Cell cell77 = row2.createCell(61);
				cell77.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell77.setCellValue("TEUS");
				
				Cell cell78 = row2.createCell(62);
				cell78.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell78.setCellValue("D20");

				Cell cell79 = row2.createCell(63);
				cell79.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell79.setCellValue("D40H");

				Cell cell80 = row2.createCell(64);
				cell80.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell80.setCellValue("R40H");
				
				Cell cell81 = row2.createCell(65);
				cell81.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
				cell81.setCellValue("USD");
				
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

		public void setExcelRowsBudgettabLocationSummary(XSSFSheet excelSheet, List<TerritorySummaryReport> olvsact,
				XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
			int record = 7;
			
			try {
				double NA20 = 0.0;
				double NAd40 = 0.0;
				double NAr40 = 0.0;
				double NAo = 0.0;
				
				double NA201 = 0.0;
				double NAd401 = 0.0;
				double NAr401= 0.0;
				double NAo1 = 0.0;
				
				double NA202 = 0.0;
				double NAd402 = 0.0;
				double NAr402= 0.0;
				double NAo2 = 0.0;
				
				double NA203 = 0.0;
				double NAd403 = 0.0;
				double NAr403= 0.0;
				double NAo3 = 0.0;
				
				double NA204 = 0.0;
				double NAd404 = 0.0;
				double NAr404= 0.0;
				double NAo4 = 0.0;
				
				double NA205 = 0.0;
				double NAd405 = 0.0;
				double NAr405= 0.0;
				double NAo5 = 0.0;
				
				double NA206 = 0.0;
				double NAd406 = 0.0;
				double NAr406= 0.0;
				double NAo6 = 0.0;
				
				double NA207 = 0.0;
				double NAd407 = 0.0;
				double NAr407= 0.0;
				double NAo7 = 0.0;
				
				double NA208 = 0.0;
				double NAd408 = 0.0;
				double NAr408= 0.0;
				double NAo8 = 0.0;
				
				double NA209 = 0.0;
				double NAd409 = 0.0;
				double NAr409= 0.0;
				double NAo9 = 0.0;
				
				double NA2010 = 0.0;
				double NAd4010 = 0.0;
				double NAr4010= 0.0;
				double NAo10 = 0.0;
				
				double NA2011 = 0.0;
				double NAd4011 = 0.0;
				double NAr4011= 0.0;
				double NAo11 = 0.0;
				
				double NA2012 = 0.0;
				double NAd4012 = 0.0;
				double NAr4012= 0.0;
				double NAo12 = 0.0;
				
				double NA2013 = 0.0;
				double NAd4013 = 0.0;
				double NAr4013= 0.0;
				double NAo13 = 0.0;
				
				double NA2014 = 0.0;
				double NAd4014 = 0.0;
				double NAr4014= 0.0;
				double NAo14 = 0.0;
				
				double NA2015 = 0.0;
				double NAd4015 = 0.0;
				double NAr4015= 0.0;
				double NAo15 = 0.0;

				for (TerritorySummaryReport blList : olvsact) {
					Row row = excelSheet.createRow(record++);
					row.setHeight((short) 350);
					int count = 0;

					
					Cell cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(blList.getCustcode());
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1));
					
					Cell cellP0 = row.createCell(count++);
					cellP0.setCellStyle(my_style2);
	     		    cellP0.setCellValue("");
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
					
					//North Asia
					Cell cellP6 = row.createCell(count++);
					cellP6.setCellStyle(my_style2);
					cellP6.setCellValue(Integer.parseInt(blList.getNAod20()));
					NA20 = NA20 + Integer.parseInt(blList.getNAod20());
					
					
					Cell cellP7 = row.createCell(count++);
					cellP7.setCellStyle(my_style2);
					cellP7.setCellValue(Integer.parseInt(blList.getNAod40h()));
					NAd40 = NAd40 + Integer.parseInt(blList.getNAod40h());
					
					Cell cellP8 = row.createCell(count++);
					cellP8.setCellStyle(my_style2);
					cellP8.setCellValue(Integer.parseInt(blList.getNAor40h()));
					NAr40 = NAr40 + Integer.parseInt(blList.getNAor40h());

					Cell cellP9 = row.createCell(count++);
					cellP9.setCellStyle(my_style2);
					cellP9.setCellValue(Integer.parseInt(blList.getNAotues()));
					NAo = NAo + Integer.parseInt(blList.getNAotues());

					Cell cellP10 = row.createCell(count++);
					cellP10.setCellStyle(my_style2);
					cellP10.setCellValue(Double.parseDouble(blList.getNArd20()));
					NA201 = NA201 + Double.parseDouble(blList.getNArd20());

					Cell cellP11 = row.createCell(count++);
					cellP11.setCellStyle(my_style2);
					cellP11.setCellValue(Double.parseDouble(blList.getNArd40h()));
					NAd401 = NAd401 + Double.parseDouble(blList.getNArd40h());
					
					Cell cellP12 = row.createCell(count++);
					cellP12.setCellStyle(my_style2);
					cellP12.setCellValue(Double.parseDouble(blList.getNArr40h()));
					NAr401 = NAr401 + Double.parseDouble(blList.getNArr40h());
					
					
					Cell cellP13 = row.createCell(count++);
					cellP13.setCellStyle(my_style2);
					cellP13.setCellValue(Double.parseDouble(blList.getNArusd()));
					NAo1 = NAo1 + Double.parseDouble(blList.getNArusd());
					
					//// SOUTH EAST ASIA OUTLOOK
					Cell cellP14 = row.createCell(count++);
					cellP14.setCellStyle(my_style2);
					cellP14.setCellValue(Integer.parseInt(blList.getSEAod20()));
					NA202 = NA202 + Integer.parseInt(blList.getSEAod20());
					
					Cell cellP15 = row.createCell(count++);
					cellP15.setCellStyle(my_style2);
					cellP15.setCellValue(Integer.parseInt(blList.getSEAod40h()));
					NAd402 = NAd402 + Integer.parseInt(blList.getSEAod40h());
					
					Cell cellP16 = row.createCell(count++);
					cellP16.setCellStyle(my_style2);
					cellP16.setCellValue(Integer.parseInt(blList.getSEAor40h()));
					NAr402 = NAr402 + Integer.parseInt(blList.getSEAor40h());
					
					Cell cellP17 = row.createCell(count++);
					cellP17.setCellStyle(my_style2);
					cellP17.setCellValue(Integer.parseInt(blList.getSEAotues()));
					NAo2 = NAo2 + Integer.parseInt(blList.getSEAotues());
					
					//South East Asia REVENUE(USD)Cell cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(blList.getCustcode());
					Cell cellP18 = row.createCell(count++);
					cellP18.setCellStyle(my_style2);
					cellP18.setCellValue(Double.parseDouble(blList.getSEArd20()));
					NA203 = NA203 + Double.parseDouble(blList.getSEArd20());
					
					Cell cellP19 = row.createCell(count++);
					cellP19.setCellStyle(my_style2);
					cellP19.setCellValue(Double.parseDouble(blList.getSEArd40h()));
					NAd403 = NAd403 + Double.parseDouble(blList.getSEArd40h());

					Cell cellP20 = row.createCell(count++);
					cellP20.setCellStyle(my_style2);
					cellP20.setCellValue(Double.parseDouble(blList.getSEArr40h()));
					NAr403 = NAr403 + Double.parseDouble(blList.getSEArr40h());

					Cell cellP21 = row.createCell(count++);
					cellP21.setCellStyle(my_style2);
					cellP21.setCellValue(Double.parseDouble(blList.getSEArusd()));
					NAo3 = NAo3 + Double.parseDouble(blList.getSEArusd());
	                
					///    SOUTH ASIA  OUTLOOK
					Cell cellP22 = row.createCell(count++);
					cellP22.setCellStyle(my_style2);
					cellP22.setCellValue(Integer.parseInt(blList.getSAod20()));
					NA204 = NA204 + Integer.parseInt(blList.getSAod20());

					Cell cellP23 = row.createCell(count++);
					cellP23.setCellStyle(my_style2);
					cellP23.setCellValue(Integer.parseInt(blList.getSAod40h()));
					NAd404 = NAd404 + Integer.parseInt(blList.getSAod40h());
					
					Cell cellP24 = row.createCell(count++);
					cellP24.setCellStyle(my_style2);
					cellP24.setCellValue(Integer.parseInt(blList.getSAor40h()));
					NAr404 = NAr404 + Integer.parseInt(blList.getSAor40h());
					
					
					Cell cellP25 = row.createCell(count++);
					cellP25.setCellStyle(my_style2);
					cellP25.setCellValue(Integer.parseInt(blList.getSAotues()));
					NAo4 = NAo4 + Integer.parseInt(blList.getSAotues());
					
					//// SOUTH ASIA  REVENUE(USD)
					Cell cellP26 = row.createCell(count++);
					cellP26.setCellStyle(my_style2);
					cellP26.setCellValue(Double.parseDouble(blList.getSArd20()));
					NA205 = NA205 + Double.parseDouble(blList.getSArd20());
					
					Cell cellP27 = row.createCell(count++);
					cellP27.setCellStyle(my_style2);
					cellP27.setCellValue(Double.parseDouble(blList.getSArd40h()));
					NAd405= NAd405 + Double.parseDouble(blList.getSArd40h());
					
					Cell cellP28 = row.createCell(count++);
					cellP28.setCellStyle(my_style2);
					cellP28.setCellValue(Double.parseDouble(blList.getSArr40h()));
					NAr405 = NAr405 + Double.parseDouble(blList.getSArr40h());
					
					Cell cellP29 = row.createCell(count++);
					cellP29.setCellStyle(my_style2);
					cellP29.setCellValue(Double.parseDouble(blList.getSArusd()));
					NAo5 = NAo5 + Double.parseDouble(blList.getSArusd());
					
					//   MIDDLE EAST OUTLOOK
					Cell cellP30 = row.createCell(count++);
					cellP30.setCellStyle(my_style2);
					cellP30.setCellValue(Integer.parseInt(blList.getMEod20()));
					NA206 = NA206 + Integer.parseInt(blList.getMEod20());
					
					Cell cellP31 = row.createCell(count++);
					cellP31.setCellStyle(my_style2);
					cellP31.setCellValue(Integer.parseInt(blList.getMEod40h()));
					NAd406 = NAd406 + Integer.parseInt(blList.getMEod40h());

					Cell cellP32 = row.createCell(count++);
					cellP32.setCellStyle(my_style2);
					cellP32.setCellValue(Integer.parseInt(blList.getMEor40h()));
					NAr406 = NAr406 + Integer.parseInt(blList.getMEor40h());

					Cell cellP33 = row.createCell(count++);
					cellP33.setCellStyle(my_style2);
					cellP33.setCellValue(Integer.parseInt(blList.getMEotues()));
					NAo6 = NAo6 + Integer.parseInt(blList.getMEotues());
					
					// MIDDLE EAST REVENUE(USD)
					Cell cellP34 = row.createCell(count++);
					cellP34.setCellStyle(my_style2);
					cellP34.setCellValue(Double.parseDouble(blList.getMErd20()));
					NA207 = NA207 + Double.parseDouble(blList.getMErd20());

					Cell cellP35 = row.createCell(count++);
					cellP35.setCellStyle(my_style2);
					cellP35.setCellValue(Double.parseDouble(blList.getMErd40h()));
					NAd407 = NAd407 + Double.parseDouble(blList.getMErd40h());
					
					Cell cellP36 = row.createCell(count++);
					cellP36.setCellStyle(my_style2);
					cellP36.setCellValue(Double.parseDouble(blList.getMErr40h()));
					NAr407 = NAr407 + Double.parseDouble(blList.getMErr40h());
					
					Cell cellP37 = row.createCell(count++);
					cellP37.setCellStyle(my_style2);
					cellP37.setCellValue(Double.parseDouble(blList.getMErusd()));
					NAo7 = NAo7 + Double.parseDouble(blList.getMErusd());
					
					// REDSEA OUTLOOK 
					Cell cellP38 = row.createCell(count++);
					cellP38.setCellStyle(my_style2);
					cellP38.setCellValue(Integer.parseInt(blList.getRSod20()));
					NA208 = NA208 + Integer.parseInt(blList.getRSod20());
					
					Cell cellP39 = row.createCell(count++);
					cellP39.setCellStyle(my_style2);
					cellP39.setCellValue(Integer.parseInt(blList.getRSod40h()));
					NAd408 = NAd408 + Integer.parseInt(blList.getRSod40h());
					
					Cell cellP40 = row.createCell(count++);
					cellP40.setCellStyle(my_style2);
					cellP40.setCellValue(Integer.parseInt(blList.getRSor40h()));
					NAr408 = NAr408 + Integer.parseInt(blList.getRSor40h());
					
					Cell cellP41 = row.createCell(count++);
					cellP41.setCellStyle(my_style2);
					cellP41.setCellValue(Integer.parseInt(blList.getRSotues()));
					NAo8 = NAo8 + Integer.parseInt(blList.getRSotues());
					
					// REDSEA REVENUE(USD)
					Cell cellP42 = row.createCell(count++);
					cellP42.setCellStyle(my_style2);
					cellP42.setCellValue(Double.parseDouble(blList.getRSrd20()));
					NA209 = NA209 + Double.parseDouble(blList.getRSrd20());
					
					Cell cellP43 = row.createCell(count++);
					cellP43.setCellStyle(my_style2);
					cellP43.setCellValue(Double.parseDouble(blList.getRSrd40h()));
					NAd409 = NAd409 + Double.parseDouble(blList.getRSrd40h());

					Cell cellP44 = row.createCell(count++);
					cellP44.setCellStyle(my_style2);
					cellP44.setCellValue(Double.parseDouble(blList.getRSrr40h()));
					NAr409 = NAr409 + Double.parseDouble(blList.getRSrr40h());

					Cell cellP45 = row.createCell(count++);
					cellP45.setCellStyle(my_style2);
					cellP45.setCellValue(Double.parseDouble(blList.getRSrusd()));
					NAo9 = NAo9 + Double.parseDouble(blList.getRSrusd());
					
					/// EAST AFRICA OUTLOOK

					Cell cellP46 = row.createCell(count++);
					cellP46.setCellStyle(my_style2);
					cellP46.setCellValue(Integer.parseInt(blList.getEAod20()));
					NA2010 = NA2010 + Integer.parseInt(blList.getEAod20());

					Cell cellP47 = row.createCell(count++);
					cellP47.setCellStyle(my_style2);
					cellP47.setCellValue(Integer.parseInt(blList.getEAod40h()));
					NAd4010 = NAd4010 + Integer.parseInt(blList.getEAod40h());
					
					Cell cellP48 = row.createCell(count++);
					cellP48.setCellStyle(my_style2);
					cellP48.setCellValue(Integer.parseInt(blList.getEAor40h()));
					NAr4010 = NAr4010 + Integer.parseInt(blList.getEAor40h());
					
					
					Cell cellP49 = row.createCell(count++);
					cellP49.setCellStyle(my_style2);
					cellP49.setCellValue(Integer.parseInt(blList.getEAotues()));
					NAo10 = NAo10 + Integer.parseInt(blList.getEAotues());
					
					/// EAST AFRICA REVENUE(USD)
					Cell cellP50 = row.createCell(count++);
					cellP50.setCellStyle(my_style2);
					cellP50.setCellValue(Double.parseDouble(blList.getEArd20()));
					NA2011 = NA2011 + Double.parseDouble(blList.getEArd20());
					
					Cell cellP51 = row.createCell(count++);
					cellP51.setCellStyle(my_style2);
					cellP51.setCellValue(Double.parseDouble(blList.getEArd40h()));
					NAd4011 = NAd4011 + Double.parseDouble(blList.getEArd40h());
					
					Cell cellP52 = row.createCell(count++);
					cellP52.setCellStyle(my_style2);
					cellP52.setCellValue(Double.parseDouble(blList.getEArr40h()));
					NAr4011 = NAr4011 + Double.parseDouble(blList.getEArr40h());
					
					Cell cellP53 = row.createCell(count++);
					cellP53.setCellStyle(my_style2);
					cellP53.setCellValue(Double.parseDouble(blList.getEArusd()));
					NAo11 = NAo11 + Double.parseDouble(blList.getEArusd());
					
					/// MEDITERRANEAN OUTLOOK

					Cell cellPm46 = row.createCell(count++);
					cellPm46.setCellStyle(my_style2);
					cellPm46.setCellValue(Integer.parseInt(blList.getMEDod20()));
					NA2012 = NA2012 + Integer.parseInt(blList.getMEDod20());

					Cell cellPm47 = row.createCell(count++);
					cellPm47.setCellStyle(my_style2);
					cellPm47.setCellValue(Integer.parseInt(blList.getMEDod40h()));
					NAd4012 = NAd4012 + Integer.parseInt(blList.getMEDod40h());
					
					Cell cellPm48 = row.createCell(count++);
					cellPm48.setCellStyle(my_style2);
					cellPm48.setCellValue(Integer.parseInt(blList.getMEDor40h()));
					NAr4012 = NAr4012 + Integer.parseInt(blList.getMEDor40h());
					
					
					Cell cellPm49 = row.createCell(count++);
					cellPm49.setCellStyle(my_style2);
					cellPm49.setCellValue(Integer.parseInt(blList.getMEDotues()));
					NAo12 = NAo12 + Integer.parseInt(blList.getMEDotues());
					
					/// MEDITERRANEAN REVENUE(USD)
					Cell cellPm50 = row.createCell(count++);
					cellPm50.setCellStyle(my_style2);
					cellPm50.setCellValue( Double.parseDouble(blList.getMEDrd20()));
					NA2013 = NA2013 + Double.parseDouble(blList.getMEDrd20());
					
					Cell cellPm51 = row.createCell(count++);
					cellPm51.setCellStyle(my_style2);
					cellPm51.setCellValue( Double.parseDouble(blList.getMEDrd40h()));
					NAd4013 = NAd4013 + Double.parseDouble(blList.getMEDrd40h());
					
					Cell cellPm52 = row.createCell(count++);
					cellPm52.setCellStyle(my_style2);
					cellPm52.setCellValue(Double.parseDouble(blList.getMEDrr40h()));
					NAr4013 = NAr4013 + Double.parseDouble(blList.getMEDrr40h());
					
					Cell cellPm53 = row.createCell(count++);
					cellPm53.setCellStyle(my_style2);
					cellPm53.setCellValue(Double.parseDouble(blList.getMEDrusd()));
					NAo13 = NAo13 + Double.parseDouble(blList.getMEDrusd());
					
					//   TOTAL LOADING OUTLOOK
					Cell cellP54 = row.createCell(count++);
					cellP54.setCellStyle(my_style2);
					cellP54.setCellValue(Integer.parseInt(blList.getTOTLod20()));
					NA2014 = NA2014 + Integer.parseInt(blList.getTOTLod20());
					
					Cell cellP55 = row.createCell(count++);
					cellP55.setCellStyle(my_style2);
					cellP55.setCellValue(Integer.parseInt(blList.getTOTLod40h()));
					NAd4014 = NAd4014 + Integer.parseInt(blList.getTOTLod40h());

					Cell cellP56 = row.createCell(count++);
					cellP56.setCellStyle(my_style2);
					cellP56.setCellValue(Integer.parseInt(blList.getTOTLor40h()));
					NAr4014 = NAr4014 + Integer.parseInt(blList.getTOTLor40h());

					Cell cellP57 = row.createCell(count++);
					cellP57.setCellStyle(my_style2);
					cellP57.setCellValue(Integer.parseInt(blList.getTOTLotues()));
					NAo14 = NAo14 + Integer.parseInt(blList.getTOTLotues());
	                
				    //   TOTAL LOADING REVENUE(USD)
					
					Cell cellP58 = row.createCell(count++);
					cellP58.setCellStyle(my_style2);
					cellP58.setCellValue(Double.parseDouble(blList.getTOTLrd20()));
					NA2015 = NA2015 + Double.parseDouble(blList.getTOTLrd20());

					Cell cellP59 = row.createCell(count++);
					cellP59.setCellStyle(my_style2);
					cellP59.setCellValue(Double.parseDouble(blList.getTOTLrd40h()));
					NAd4015 = NAd4015 + Double.parseDouble(blList.getTOTLrd40h());
					
					Cell cellP60 = row.createCell(count++);
					cellP60.setCellStyle(my_style2);
					cellP60.setCellValue(Double.parseDouble(blList.getTOTLrr40h()));
					NAr4015 = NAr4015 + Double.parseDouble(blList.getTOTLrr40h());
					
					Cell cellP61 = row.createCell(count++);
					cellP61.setCellStyle(my_style2);
					cellP61.setCellValue(Double.parseDouble(blList.getTOTLrusd()));
					NAo15 = NAo15 + Double.parseDouble(blList.getTOTLrusd());
					
					
					
				}
				
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
				
				int count = 2;
				
				Cell cellP1 = row.createCell(0);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue("TOTAL");
				
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA20);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd40);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr40);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA201);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd401);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr401);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo1);
				
				//// SOUTH EAST ASIA OUTLOOK 1
				
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA202);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd402);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr402);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo2);
				
			//// SOUTH EAST ASIA OUTLOOK 2
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA203);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd403);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr403);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo3);
				
			//// SOUTH ASIA  REVENUE(USD) 1
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NA204);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAd404);
				
				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAr404);

				cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(NAo4);
				
			//// SOUTH ASIA  REVENUE(USD) 2
				
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA205);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd405);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr405);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo5);
						
						//   MIDDLE EAST OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA206);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd406);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr406);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo6);
						
					//   MIDDLE EAST OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA207);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd407);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr407);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo7);	
						
						// REDSEA OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA208);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd408);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr408);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo8);
						
					/// REDSEA OUTLOOK  2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA209);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd409);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr409);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo9);		
						
						
						/// EAST AFRICA OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2010);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4010);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4010);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo10);
						
						/// EAST AFRICA OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2011);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4011);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4011);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo11);	
						
						/// MEDITERRANEAN OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2012);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4012);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4012);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo12);
						
						/// MEDITERRANEAN OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2013);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4013);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4013);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo13);	
						
						
					//   TOTAL LOADING OUTLOOK 1
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2014);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4014);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4014);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo14);
						
						/// MEDITERRANEAN OUTLOOK 2
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NA2015);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAd4015);
						
						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAr4015);

						cellP1 = row.createCell(count++);
						cellP1.setCellStyle(my_style2); 
						cellP1.setCellValue(NAo15);	
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		
		
	
	
	//////////// Country Territory Summary ExportExcel
	
	@Override
	public List<TerritorySummaryReport> CountryTerritorySummaryExportExcel(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
		
		List<TerritorySummaryReport> olvsact = TerritorySalesDAO.CountryTerritorySummaryexportExcel(inputBean);
		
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("CountryTerritorySummary");
			
			// create main header
			setExcelMainHeaderCountrySummary(excelSheet,my_style);
            
			setExcelHeaderCountrySummary(excelSheet,my_style1);
			
			setExcelRowsBudgettabCountrySummary(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
			
			// export excell
			String sFileUrl = setCountryTerritorySummaryexportExcel(workbook, exportFilesPath);
 
		} catch (Exception e) {
			e.printStackTrace();
		}

		return olvsact;
	}
	
	
	private String setCountryTerritorySummaryexportExcel(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Country_Territory_sheet.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Country_Territory_sheet.xlsx";
}

	public void setExcelMainHeaderCountrySummary(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 65));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Country Territory Summary List");
		cell.setCellStyle(my_style);
	}
    
	private void setExcelHeaderCountrySummary(XSSFSheet excelSheet, XSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow((short) 2);
			
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			//cell0.setCellValue("SUMMARY");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 1));
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Far East");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 2, 9));


			Cell cell3 = row.createCell(10);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("SOUTH EAST ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 10, 17));


			Cell cell4 = row.createCell(18);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("SOUTH ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 18, 25));
			
			Cell cell5 = row.createCell(26);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("MIDDLE EAST");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 26, 33));
			
			Cell cell6 = row.createCell(34);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("REDSEA");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 34, 41));
			
			Cell cell7 = row.createCell(42);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("EAST AFRICA");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 42, 49));
			
			Cell cellm8 = row.createCell(50);
			cellm8.setCellStyle(my_style1);
			cellm8.setCellValue("MEDITERRANEAN");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 50, 57));
			
			Cell cell8 = row.createCell(58);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("TOTAL LOADING");
			excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 58, 65));
			
			
			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			
			Cell cell9 = row1.createCell(0);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 1));
			
			Cell cell10 = row1.createCell(2);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 2, 5));
			
			Cell cell11 = row1.createCell(6);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 6, 9));
			
			Cell cell12 = row1.createCell(10);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 10, 13));
			
			Cell cell13 = row1.createCell(14);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 14, 17));
			
			Cell cell14 = row1.createCell(18);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 18, 21));
			
			Cell cell15 = row1.createCell(22);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 22, 25));
			
			Cell cell16 = row1.createCell(26);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 26, 29));
			
			Cell cell17 = row1.createCell(30);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 30, 33));
			
			//
			Cell cell18 = row1.createCell(34);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 34, 37));
			
			Cell cell19 = row1.createCell(38);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 38, 41));
			
			Cell cell20 = row1.createCell(42);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 42, 45));
			
			Cell cell21 = row1.createCell(46);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 46, 49));
			
			Cell cellm22 = row1.createCell(50);
			cellm22.setCellStyle(my_style1);
			cellm22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 50, 53));
			
			Cell cellm23 = row1.createCell(54);
			cellm23.setCellStyle(my_style1);
			cellm23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 54, 57));
			
			Cell cell22 = row1.createCell(58);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 58, 61));
			
			Cell cell23 = row1.createCell(62);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 62, 65));
			
			Row row2 = excelSheet.createRow((short) 4);
			row2.setHeight((short) 350);
			
			Cell cell25 = row2.createCell(0);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("COUNTRY"); 
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));

			Cell cell26 = row2.createCell(2);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue("D20");

			Cell cell27 = row2.createCell(3);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("D40H");

			Cell cell28 = row2.createCell(4);
			cell28.setCellStyle(my_style1);
			cell28.setCellValue("R40H");
			
			Cell cell29 = row2.createCell(5);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("TEUS");
			
			Cell cell30 = row2.createCell(6);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("D20");

			Cell cell31 = row2.createCell(7);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("D40H");

			Cell cell32 = row2.createCell(8);
			cell32.setCellStyle(my_style1);
			cell32.setCellValue("R40H");
			
			Cell cell33 = row2.createCell(9);
			cell33.setCellStyle(my_style1);
			cell33.setCellValue("USD");
			
			Cell cell34 = row2.createCell(10);
			cell34.setCellStyle(my_style1);
			cell34.setCellValue("D20");

			Cell cell35 = row2.createCell(11);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("D40H");

			Cell cell36 = row2.createCell(12);
			cell36.setCellStyle(my_style1);
			cell36.setCellValue("R40H");
			
			Cell cell37 = row2.createCell(13);
			cell37.setCellStyle(my_style1);
			cell37.setCellValue("TEUS");
			
			Cell cell38 = row2.createCell(14);
			cell38.setCellStyle(my_style1);
			cell38.setCellValue("D20");

			Cell cell39 = row2.createCell(15);
			cell39.setCellStyle(my_style1);
			cell39.setCellValue("D40H");

			Cell cell40 = row2.createCell(16);
			cell40.setCellStyle(my_style1);
			cell40.setCellValue("R40H");
			
			Cell cell41 = row2.createCell(17);
			cell41.setCellStyle(my_style1);
			cell41.setCellValue("USD");
			
			Cell cell42 = row2.createCell(18);
			cell42.setCellStyle(my_style1);
			cell42.setCellValue("D20");

			Cell cell43 = row2.createCell(19);
			cell43.setCellStyle(my_style1);
			cell43.setCellValue("D40H");

			Cell cell44 = row2.createCell(20);
			cell44.setCellStyle(my_style1);
			cell44.setCellValue("R40H");
			
			Cell cell45 = row2.createCell(21);
			cell45.setCellStyle(my_style1);
			cell45.setCellValue("TEUS");
			
			
			Cell cell46 = row2.createCell(22);
			cell46.setCellStyle(my_style1);
			cell46.setCellValue("D20");

			Cell cell47 = row2.createCell(23);
			cell47.setCellStyle(my_style1);
			cell47.setCellValue("D40H");

			Cell cell48 = row2.createCell(24);
			cell48.setCellStyle(my_style1);
			cell48.setCellValue("R40H");
			
			Cell cell49 = row2.createCell(25);
			cell49.setCellStyle(my_style1);
			cell49.setCellValue("USD");
			
			Cell cell50 = row2.createCell(26);
			cell50.setCellStyle(my_style1);
			cell50.setCellValue("D20");

			Cell cell51 = row2.createCell(27);
			cell51.setCellStyle(my_style1);
			cell51.setCellValue("D40H");

			Cell cell52 = row2.createCell(28);
			cell52.setCellStyle(my_style1);
			cell52.setCellValue("R40H");
			
			Cell cell53 = row2.createCell(29);
			cell53.setCellStyle(my_style1);
			cell53.setCellValue("TEUS");
			
			
			Cell cell54 = row2.createCell(30);
			cell54.setCellStyle(my_style1);
			cell54.setCellValue("D20");

			Cell cell55 = row2.createCell(31);
			cell55.setCellStyle(my_style1);
			cell55.setCellValue("D40H");

			Cell cell56 = row2.createCell(32);
			cell56.setCellStyle(my_style1);
			cell56.setCellValue("R40H");
			
			Cell cell57 = row2.createCell(33);
			cell57.setCellStyle(my_style1);
			cell57.setCellValue("USD");
			
			
			Cell cell58 = row2.createCell(34);
			cell58.setCellStyle(my_style1);
			cell58.setCellValue("D20");

			Cell cell59 = row2.createCell(35);
			cell59.setCellStyle(my_style1);
			cell59.setCellValue("D40H");

			Cell cell60 = row2.createCell(36);
			cell60.setCellStyle(my_style1);
			cell60.setCellValue("R40H");
			
			Cell cell61 = row2.createCell(37);
			cell61.setCellStyle(my_style1);
			cell61.setCellValue("TEUS");
			
			
			Cell cell62 = row2.createCell(38);
			cell62.setCellStyle(my_style1);
			cell62.setCellValue("D20");

			Cell cell63 = row2.createCell(39);
			cell63.setCellStyle(my_style1);
			cell63.setCellValue("D40H");

			Cell cell64 = row2.createCell(40);
			cell64.setCellStyle(my_style1);
			cell64.setCellValue("R40H");
			
			Cell cell65 = row2.createCell(41);
			cell65.setCellStyle(my_style1);
			cell65.setCellValue("USD");
			
			
			Cell cell66 = row2.createCell(42);
			cell66.setCellStyle(my_style1);
			cell66.setCellValue("D20");

			Cell cell67 = row2.createCell(43);
			cell67.setCellStyle(my_style1);
			cell67.setCellValue("D40H");

			Cell cell68 = row2.createCell(44);
			cell68.setCellStyle(my_style1);
			cell68.setCellValue("R40H");
			
			Cell cell69 = row2.createCell(45);
			cell69.setCellStyle(my_style1);
			cell69.setCellValue("TEUS");
			
			
			Cell cell70 = row2.createCell(46);
			cell70.setCellStyle(my_style1);
			cell70.setCellValue("D20");

			Cell cell71 = row2.createCell(47);
			cell71.setCellStyle(my_style1);
			cell71.setCellValue("D40H");

			Cell cell72 = row2.createCell(48);
			cell72.setCellStyle(my_style1);
			cell72.setCellValue("R40H");
			
			Cell cell73 = row2.createCell(49);
			cell73.setCellStyle(my_style1);
			cell73.setCellValue("USD");
			
			
			Cell cellm74 = row2.createCell(50);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(51);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("D40H");

		    cellm74 = row2.createCell(52);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(53);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("TEUS");
			
			cellm74 = row2.createCell(54);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(55);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("D40H");

			cellm74 = row2.createCell(56);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(57);
			cellm74.setCellStyle(my_style1);
			cellm74.setCellValue("USD");
			
			Cell cell74 = row2.createCell(58);
			cell74.setCellStyle(my_style1);
			cell74.setCellValue("D20");

			Cell cell75 = row2.createCell(59);
			cell75.setCellStyle(my_style1);
			cell75.setCellValue("D40H");

			Cell cell76 = row2.createCell(60);
			cell76.setCellStyle(my_style1);
			cell76.setCellValue("R40H");
			
			Cell cell77 = row2.createCell(61);
			cell77.setCellStyle(my_style1);
			cell77.setCellValue("TEUS");
			
			Cell cell78 = row2.createCell(62);
			cell78.setCellStyle(my_style1);
			cell78.setCellValue("D20");

			Cell cell79 = row2.createCell(63);
			cell79.setCellStyle(my_style1);
			cell79.setCellValue("D40H");

			Cell cell80 = row2.createCell(64);
			cell80.setCellStyle(my_style1);
			cell80.setCellValue("R40H");
			
			Cell cell81 = row2.createCell(65);
			cell81.setCellStyle(my_style1);
			cell81.setCellValue("USD");
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelRowsBudgettabCountrySummary(XSSFSheet excelSheet, List<TerritorySummaryReport> olvsact,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 5 , sno = 1;
		
		try {
			
			double NA20 = 0.0;
			double NAd40 = 0.0;
			double NAr40 = 0.0;
			double NAo = 0.0;
			
			double NA201 = 0.0;
			double NAd401 = 0.0;
			double NAr401= 0.0;
			double NAo1 = 0.0;
			
			double NA202 = 0.0;
			double NAd402 = 0.0;
			double NAr402= 0.0;
			double NAo2 = 0.0;
			
			double NA203 = 0.0;
			double NAd403 = 0.0;
			double NAr403= 0.0;
			double NAo3 = 0.0;
			
			double NA204 = 0.0;
			double NAd404 = 0.0;
			double NAr404= 0.0;
			double NAo4 = 0.0;
			
			double NA205 = 0.0;
			double NAd405 = 0.0;
			double NAr405= 0.0;
			double NAo5 = 0.0;
			
			double NA206 = 0.0;
			double NAd406 = 0.0;
			double NAr406= 0.0;
			double NAo6 = 0.0;
			
			double NA207 = 0.0;
			double NAd407 = 0.0;
			double NAr407= 0.0;
			double NAo7 = 0.0;
			
			double NA208 = 0.0;
			double NAd408 = 0.0;
			double NAr408= 0.0;
			double NAo8 = 0.0;
			
			double NA209 = 0.0;
			double NAd409 = 0.0;
			double NAr409= 0.0;
			double NAo9 = 0.0;
			
			double NA2010 = 0.0;
			double NAd4010 = 0.0;
			double NAr4010= 0.0;
			double NAo10 = 0.0;
			
			double NA2011 = 0.0;
			double NAd4011 = 0.0;
			double NAr4011= 0.0;
			double NAo11 = 0.0;
			
			double NA2012 = 0.0;
			double NAd4012 = 0.0;
			double NAr4012= 0.0;
			double NAo12 = 0.0;
			
			double NA2013 = 0.0;
			double NAd4013 = 0.0;
			double NAr4013= 0.0;
			double NAo13 = 0.0;
			
			double NA2014 = 0.0;
			double NAd4014 = 0.0;
			double NAr4014= 0.0;
			double NAo14 = 0.0;
			
			double NA2015 = 0.0;
			double NAd4015 = 0.0;
			double NAr4015= 0.0;
			double NAo15 = 0.0;
			

			for (TerritorySummaryReport blList : olvsact) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;
					
				
				
				Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				Cell cellP0 = row.createCell(count++);
				cellP0.setCellStyle(my_style2);
			    cellP0.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				//North Asia
				Cell cellP6 = row.createCell(count++);
				cellP6.setCellStyle(my_style2);
				cellP6.setCellValue(blList.getNAod20());
				NA20 = NA20 + Double.parseDouble(blList.getNAod20());
				
				
				Cell cellP7 = row.createCell(count++);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(blList.getNAod40h());
				NAd40 = NAd40 + Double.parseDouble(blList.getNAod40h());
				
				Cell cellP8 = row.createCell(count++);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(blList.getNAor40h());
				NAr40 = NAr40 + Double.parseDouble(blList.getNAor40h());

				Cell cellP9 = row.createCell(count++);
				cellP9.setCellStyle(my_style2);
				cellP9.setCellValue(blList.getNAotues());
				NAo = NAo + Double.parseDouble(blList.getNAotues());

				Cell cellP10 = row.createCell(count++);
				cellP10.setCellStyle(my_style2);
				cellP10.setCellValue(blList.getNArd20());
				NA201 = NA201 + Double.parseDouble(blList.getNArd20());

				Cell cellP11 = row.createCell(count++);
				cellP11.setCellStyle(my_style2);
				cellP11.setCellValue(blList.getNArd40h());
				NAd401 = NAd401 + Double.parseDouble(blList.getNArd40h());
				
				Cell cellP12 = row.createCell(count++);
				cellP12.setCellStyle(my_style2);
				cellP12.setCellValue(blList.getNArr40h());
				NAr401 = NAr401 + Double.parseDouble(blList.getNArr40h());
				
				
				Cell cellP13 = row.createCell(count++);
				cellP13.setCellStyle(my_style2);
				cellP13.setCellValue(blList.getNArusd());
				NAo1 = NAo1 + Double.parseDouble(blList.getNArusd());
				
				//// SOUTH EAST ASIA OUTLOOK
				Cell cellP14 = row.createCell(count++);
				cellP14.setCellStyle(my_style2);
				cellP14.setCellValue(blList.getSEAod20());
				NA202 = NA202 + Double.parseDouble(blList.getSEAod20());
				
				Cell cellP15 = row.createCell(count++);
				cellP15.setCellStyle(my_style2);
				cellP15.setCellValue(blList.getSEAod40h());
				NAd402 = NAd402 + Double.parseDouble(blList.getSEAod40h());
				
				Cell cellP16 = row.createCell(count++);
				cellP16.setCellStyle(my_style2);
				cellP16.setCellValue(blList.getSEAor40h());
				NAr402 = NAr402 + Double.parseDouble(blList.getSEAor40h());
				
				Cell cellP17 = row.createCell(count++);
				cellP17.setCellStyle(my_style2);
				cellP17.setCellValue(blList.getSEAotues());
				NAo2 = NAo2 + Double.parseDouble(blList.getSEAotues());
				
				//South East Asia REVENUE(USD)Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				Cell cellP18 = row.createCell(count++);
				cellP18.setCellStyle(my_style2);
				cellP18.setCellValue(blList.getSEArd20());
				NA203 = NA203 + Double.parseDouble(blList.getSEArd20());
				
				Cell cellP19 = row.createCell(count++);
				cellP19.setCellStyle(my_style2);
				cellP19.setCellValue(blList.getSEArd40h());
				NAd403 = NAd403 + Double.parseDouble(blList.getSEArd40h());

				Cell cellP20 = row.createCell(count++);
				cellP20.setCellStyle(my_style2);
				cellP20.setCellValue(blList.getSEArr40h());
				NAr403 = NAr403 + Double.parseDouble(blList.getSEArr40h());

				Cell cellP21 = row.createCell(count++);
				cellP21.setCellStyle(my_style2);
				cellP21.setCellValue(blList.getSEArusd());
				NAo3 = NAo3 + Double.parseDouble(blList.getSEArusd());
                
				///    SOUTH ASIA  OUTLOOK
				Cell cellP22 = row.createCell(count++);
				cellP22.setCellStyle(my_style2);
				cellP22.setCellValue(blList.getSAod20());
				NA204 = NA204 + Double.parseDouble(blList.getSAod20());

				Cell cellP23 = row.createCell(count++);
				cellP23.setCellStyle(my_style2);
				cellP23.setCellValue(blList.getSAod40h());
				NAd404 = NAd404 + Double.parseDouble(blList.getSAod40h());
				
				Cell cellP24 = row.createCell(count++);
				cellP24.setCellStyle(my_style2);
				cellP24.setCellValue(blList.getSAor40h());
				NAr404 = NAr404 + Double.parseDouble(blList.getSAor40h());
				
				
				Cell cellP25 = row.createCell(count++);
				cellP25.setCellStyle(my_style2);
				cellP25.setCellValue(blList.getSAotues());
				NAo4 = NAo4 + Double.parseDouble(blList.getSAotues());
				
				//// SOUTH ASIA  REVENUE(USD)
				Cell cellP26 = row.createCell(count++);
				cellP26.setCellStyle(my_style2);
				cellP26.setCellValue(blList.getSArd20());
				NA205 = NA205 + Double.parseDouble(blList.getSArd20());
				
				Cell cellP27 = row.createCell(count++);
				cellP27.setCellStyle(my_style2);
				cellP27.setCellValue(blList.getSArd40h());
				NAd405= NAd405 + Double.parseDouble(blList.getSArd40h());
				
				Cell cellP28 = row.createCell(count++);
				cellP28.setCellStyle(my_style2);
				cellP28.setCellValue(blList.getSArr40h());
				NAr405 = NAr405 + Double.parseDouble(blList.getSArr40h());
				
				Cell cellP29 = row.createCell(count++);
				cellP29.setCellStyle(my_style2);
				cellP29.setCellValue(blList.getSArusd());
				NAo5 = NAo5 + Double.parseDouble(blList.getSEArusd());
				
				//   MIDDLE EAST OUTLOOK
				Cell cellP30 = row.createCell(count++);
				cellP30.setCellStyle(my_style2);
				cellP30.setCellValue(blList.getMEod20());
				NA206 = NA206 + Double.parseDouble(blList.getMEod20());
				
				Cell cellP31 = row.createCell(count++);
				cellP31.setCellStyle(my_style2);
				cellP31.setCellValue(blList.getMEod40h());
				NAd406 = NAd406 + Double.parseDouble(blList.getMEod40h());

				Cell cellP32 = row.createCell(count++);
				cellP32.setCellStyle(my_style2);
				cellP32.setCellValue(blList.getMEor40h());
				NAr406 = NAr406 + Double.parseDouble(blList.getMEor40h());

				Cell cellP33 = row.createCell(count++);
				cellP33.setCellStyle(my_style2);
				cellP33.setCellValue(blList.getMEotues());
				NAo6 = NAo6 + Double.parseDouble(blList.getMEotues());
				
				// MIDDLE EAST REVENUE(USD)
				Cell cellP34 = row.createCell(count++);
				cellP34.setCellStyle(my_style2);
				cellP34.setCellValue(blList.getMErd20());
				NA207 = NA207 + Double.parseDouble(blList.getMErd20());

				Cell cellP35 = row.createCell(count++);
				cellP35.setCellStyle(my_style2);
				cellP35.setCellValue(blList.getMErd40h());
				NAd407 = NAd407 + Double.parseDouble(blList.getMErd40h());
				
				Cell cellP36 = row.createCell(count++);
				cellP36.setCellStyle(my_style2);
				cellP36.setCellValue(blList.getMErr40h());
				NAr407 = NAr407 + Double.parseDouble(blList.getMErr40h());
				
				Cell cellP37 = row.createCell(count++);
				cellP37.setCellStyle(my_style2);
				cellP37.setCellValue(blList.getMErusd());
				NAo7 = NAo7 + Double.parseDouble(blList.getMErusd());
				
				// REDSEA OUTLOOK 
				Cell cellP38 = row.createCell(count++);
				cellP38.setCellStyle(my_style2);
				cellP38.setCellValue(blList.getRSod20());
				NA208 = NA208 + Double.parseDouble(blList.getRSod20());
				
				Cell cellP39 = row.createCell(count++);
				cellP39.setCellStyle(my_style2);
				cellP39.setCellValue(blList.getRSod40h());
				NAd408 = NAd408 + Double.parseDouble(blList.getRSod40h());
				
				Cell cellP40 = row.createCell(count++);
				cellP40.setCellStyle(my_style2);
				cellP40.setCellValue(blList.getRSor40h());
				NAr408 = NAr408 + Double.parseDouble(blList.getRSor40h());
				
				Cell cellP41 = row.createCell(count++);
				cellP41.setCellStyle(my_style2);
				cellP41.setCellValue(blList.getRSotues());
				NAo8 = NAo8 + Double.parseDouble(blList.getRSotues());
				
				// REDSEA REVENUE(USD)
				Cell cellP42 = row.createCell(count++);
				cellP42.setCellStyle(my_style2);
				cellP42.setCellValue(blList.getRSrd20());
				NA209 = NA209 + Double.parseDouble(blList.getRSrd20());
				
				Cell cellP43 = row.createCell(count++);
				cellP43.setCellStyle(my_style2);
				cellP43.setCellValue(blList.getRSrd40h());
				NAd409 = NAd409 + Double.parseDouble(blList.getRSrd40h());

				Cell cellP44 = row.createCell(count++);
				cellP44.setCellStyle(my_style2);
				cellP44.setCellValue(blList.getRSrr40h());
				NAr409 = NAr409 + Double.parseDouble(blList.getRSrr40h());

				Cell cellP45 = row.createCell(count++);
				cellP45.setCellStyle(my_style2);
				cellP45.setCellValue(blList.getRSrusd());
				NAo9 = NAo9 + Double.parseDouble(blList.getRSrusd());
				
				/// EAST AFRICA OUTLOOK

				Cell cellP46 = row.createCell(count++);
				cellP46.setCellStyle(my_style2);
				cellP46.setCellValue(blList.getEAod20());
				NA2010 = NA2010 + Double.parseDouble(blList.getEAod20());

				Cell cellP47 = row.createCell(count++);
				cellP47.setCellStyle(my_style2);
				cellP47.setCellValue(blList.getEAod40h());
				NAd4010 = NAd4010 + Double.parseDouble(blList.getEAod40h());
				
				Cell cellP48 = row.createCell(count++);
				cellP48.setCellStyle(my_style2);
				cellP48.setCellValue(blList.getEAor40h());
				NAr4010 = NAr4010 + Double.parseDouble(blList.getEAor40h());
				
				
				Cell cellP49 = row.createCell(count++);
				cellP49.setCellStyle(my_style2);
				cellP49.setCellValue(blList.getEAotues());
				NAo10 = NAo10 + Double.parseDouble(blList.getEAotues());
				
				/// EAST AFRICA REVENUE(USD)
				Cell cellP50 = row.createCell(count++);
				cellP50.setCellStyle(my_style2);
				cellP50.setCellValue(blList.getEArd20());
				NA2011 = NA2011 + Double.parseDouble(blList.getEArd20());
				
				Cell cellP51 = row.createCell(count++);
				cellP51.setCellStyle(my_style2);
				cellP51.setCellValue(blList.getEArd40h());
				NAd4011 = NAd4011 + Double.parseDouble(blList.getEArd40h());
				
				Cell cellP52 = row.createCell(count++);
				cellP52.setCellStyle(my_style2);
				cellP52.setCellValue(blList.getEArr40h());
				NAr4011 = NAr4011 + Double.parseDouble(blList.getEArr40h());
				
				Cell cellP53 = row.createCell(count++);
				cellP53.setCellStyle(my_style2);
				cellP53.setCellValue(blList.getEArusd());
				NAo11 = NAo11 + Double.parseDouble(blList.getEArusd());
				
				/// MEDITERRANEAN OUTLOOK

				Cell cellPm46 = row.createCell(count++);
				cellPm46.setCellStyle(my_style2);
				cellPm46.setCellValue(blList.getMEDod20());
				NA2012 = NA2012 + Double.parseDouble(blList.getMEDod20());

				Cell cellPm47 = row.createCell(count++);
				cellPm47.setCellStyle(my_style2);
				cellPm47.setCellValue(blList.getMEDod40h());
				NAd4012 = NAd4012 + Double.parseDouble(blList.getMEDod40h());
				
				Cell cellPm48 = row.createCell(count++);
				cellPm48.setCellStyle(my_style2);
				cellPm48.setCellValue(blList.getMEDor40h());
				NAr4012 = NAr4012 + Double.parseDouble(blList.getMEDor40h());
				
				
				Cell cellPm49 = row.createCell(count++);
				cellPm49.setCellStyle(my_style2);
				cellPm49.setCellValue(blList.getMEDotues());
				NAo12 = NAo12 + Double.parseDouble(blList.getMEDotues());
				
				/// MEDITERRANEAN REVENUE(USD)
				Cell cellPm50 = row.createCell(count++);
				cellPm50.setCellStyle(my_style2);
				cellPm50.setCellValue(blList.getMEDrd20());
				NA2013 = NA2013 + Double.parseDouble(blList.getMEDrd20());
				
				Cell cellPm51 = row.createCell(count++);
				cellPm51.setCellStyle(my_style2);
				cellPm51.setCellValue(blList.getMEDrd40h());
				NAd4013 = NAd4013 + Double.parseDouble(blList.getMEDrd40h());
				
				Cell cellPm52 = row.createCell(count++);
				cellPm52.setCellStyle(my_style2);
				cellPm52.setCellValue(blList.getMEDrr40h());
				NAr4013 = NAr4013 + Double.parseDouble(blList.getMEDrr40h());
				
				Cell cellPm53 = row.createCell(count++);
				cellPm53.setCellStyle(my_style2);
				cellPm53.setCellValue(blList.getMEDrusd());
				NAo13 = NAo13 + Double.parseDouble(blList.getMEDrusd());
				
				//   TOTAL LOADING OUTLOOK
				Cell cellP54 = row.createCell(count++);
				cellP54.setCellStyle(my_style2);
				cellP54.setCellValue(blList.getTOTLod20());
				NA2014 = NA2014 + Double.parseDouble(blList.getTOTLod20());
				
				Cell cellP55 = row.createCell(count++);
				cellP55.setCellStyle(my_style2);
				cellP55.setCellValue(blList.getTOTLod40h());
				NAd4014 = NAd4014 + Double.parseDouble(blList.getTOTLod40h());

				Cell cellP56 = row.createCell(count++);
				cellP56.setCellStyle(my_style2);
				cellP56.setCellValue(blList.getTOTLor40h());
				NAr4014 = NAr4014 + Double.parseDouble(blList.getTOTLor40h());

				Cell cellP57 = row.createCell(count++);
				cellP57.setCellStyle(my_style2);
				cellP57.setCellValue(blList.getTOTLotues());
				NAo14 = NAo14 + Double.parseDouble(blList.getTOTLotues());
                
			    //   TOTAL LOADING REVENUE(USD)
				
				Cell cellP58 = row.createCell(count++);
				cellP58.setCellStyle(my_style2);
				cellP58.setCellValue(blList.getTOTLrd20());
				NA2015 = NA2015 + Double.parseDouble(blList.getTOTLrd20());

				Cell cellP59 = row.createCell(count++);
				cellP59.setCellStyle(my_style2);
				cellP59.setCellValue(blList.getTOTLrd40h());
				NAd4015 = NAd4015 + Double.parseDouble(blList.getTOTLrd40h());
				
				Cell cellP60 = row.createCell(count++);
				cellP60.setCellStyle(my_style2);
				cellP60.setCellValue(blList.getTOTLrr40h());
				NAr4015 = NAr4015 + Double.parseDouble(blList.getTOTLrr40h());
				
				Cell cellP61 = row.createCell(count++);
				cellP61.setCellStyle(my_style2);
				cellP61.setCellValue(blList.getTOTLrusd());
				NAo15 = NAo15 + Double.parseDouble(blList.getTOTLrusd());
				
				
				
				
			}
			
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);
            excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
			
			int count = 2;
			
			Cell cellP1 = row.createCell(0);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue("TOTAL");
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA20);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd40);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr40);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA201);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd401);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr401);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo1);
			
			//// SOUTH EAST ASIA OUTLOOK 1
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA202);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd402);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr402);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo2);
			
		//// SOUTH EAST ASIA OUTLOOK 2
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA203);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd403);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr403);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo3);
			
		//// SOUTH ASIA  REVENUE(USD) 1
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA204);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd404);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr404);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo4);
			
		//// SOUTH ASIA  REVENUE(USD) 2
			
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA205);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd405);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr405);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo5);
					
					//   MIDDLE EAST OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA206);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd406);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr406);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo6);
					
				//   MIDDLE EAST OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA207);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd407);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr407);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo7);	
					
					// REDSEA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA208);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd408);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr408);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo8);
					
				/// REDSEA OUTLOOK  2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA209);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd409);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr409);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo9);		
					
					
					/// EAST AFRICA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4010);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo10);
					
					/// EAST AFRICA OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4011);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo11);	
					
					/// MEDITERRANEAN OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4012);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo12);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4013);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo13);	
					
					
				//   TOTAL LOADING OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4014);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo14);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4015);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo15);	
			

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
    
////Country To Region Summary
	
	@Override
	public List<TerritorySummaryReport> CountryToRegionSummaryexportExcel(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
		
		List<TerritorySummaryReport> olvsact = TerritorySalesDAO.CountryToRegionSummaryexportExcel(inputBean);
		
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
						font.setFontName("Century Gothic");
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
						font1.setFontName("Century Gothic");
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("CountryToRegionSummary");
			
			// create main header
			setExcelMainHeaderCountryToRegionSummary(excelSheet,my_style);
           
			setExcelHeaderCountryToRegionSummary(excelSheet,inputBean,my_style1,workbook);
			
			setExcelRowsBudgettabCountryToRegionSummary(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
			
			// export excell
			String sFileUrl = setCountryToRegionSummaryexportExcel(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return olvsact;
	}
	
	
	private String setCountryToRegionSummaryexportExcel(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Country_To_Region_sheet.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Country_To_Region_sheet.xlsx";
}
	
	public void setExcelMainHeaderCountryToRegionSummary(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 65));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Country To Region Summary List");
		cell.setCellStyle(my_style);
	}
	
	private void setExcelHeaderCountryToRegionSummary(XSSFSheet excelSheet, TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {    

		try {
			
          Row rowhead = excelSheet.createRow((short) 2);
			
			rowhead.setHeight((short) 350);
			
			
			
			Cell cell0s = rowhead.createCell(0);
			cell0s.setCellStyle(my_style1);
			cell0s.setCellValue("REGION");
			
			Cell cell0s1 = rowhead.createCell(1);
			cell0s1.setCellStyle(my_style1);
			cell0s1.setCellValue(inputBean.getRegion());
			
			Cell celles = rowhead.createCell(2);
			celles.setCellStyle(my_style1);
			celles.setCellValue("COUNTRY");
			
			Cell celles1 = rowhead.createCell(3);
			celles1.setCellStyle(my_style1);
			celles1.setCellValue(inputBean.getCountry());
			
			
			Cell cellts = rowhead.createCell(4);
			cellts.setCellStyle(my_style1);
			cellts.setCellValue("MONTH");
			
			Cell cellts1 = rowhead.createCell(5);
			cellts1.setCellStyle(my_style1);
			cellts1.setCellValue(inputBean.getMonthName());
			
			Cell cellt0s = rowhead.createCell(6);
			cellt0s.setCellStyle(my_style1);
			cellt0s.setCellValue("YEAR");
			
			Cell cellh0s1 = rowhead.createCell(7);
			cellh0s1.setCellStyle(my_style1);
			cellh0s1.setCellValue(inputBean.getYear());
			

			Row row = excelSheet.createRow((short) 4);
			
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			//cell0.setCellValue("SUMMARY");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell2.setCellValue("Far East");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));


			Cell cell3 = row.createCell(10);
			cell3.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell3.setCellValue("SOUTH EAST ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 10, 17));


			Cell cell4 = row.createCell(18);
			cell4.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell4.setCellValue("SOUTH ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 18, 25));
			
			Cell cell5 = row.createCell(26);
			cell5.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell5.setCellValue("MIDDLE EAST");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 26, 33));
			
			Cell cell6 = row.createCell(34);
			cell6.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell6.setCellValue("REDSEA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 34, 41));
			
			Cell cell7 = row.createCell(42);
			cell7.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell7.setCellValue("EAST AFRICA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 42, 49));
			
			Cell cellm8 = row.createCell(50);
			cellm8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm8.setCellValue("MEDITERRANEAN");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 50, 57));
			
			Cell cell8 = row.createCell(58);
			cell8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell8.setCellValue("TOTAL LOADING");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 58, 65));
			
			
			Row row1 = excelSheet.createRow((short) 5);
			row1.setHeight((short) 350);
			
			Cell cell9 = row1.createCell(0);
			cell9.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
			cell9.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			
			Cell cell10 = row1.createCell(2);
			cell10.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell10.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 2, 5));
			
			Cell cell11 = row1.createCell(6);
			cell11.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell11.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 6, 9));
			
			Cell cell12 = row1.createCell(10);
			cell12.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell12.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 10, 13));
			
			Cell cell13 = row1.createCell(14);
			cell13.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell13.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 14, 17));
			
			Cell cell14 = row1.createCell(18);
			cell14.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell14.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 18, 21));
			
			Cell cell15 = row1.createCell(22);
			cell15.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell15.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 22, 25));
			
			Cell cell16 = row1.createCell(26);
			cell16.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell16.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 26, 29));
			
			Cell cell17 = row1.createCell(30);
			cell17.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell17.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 30, 33));
			
			//
			Cell cell18 = row1.createCell(34);
			cell18.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell18.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 34, 37));
			
			Cell cell19 = row1.createCell(38);
			cell19.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell19.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 38, 41));
			
			Cell cell20 = row1.createCell(42);
			cell20.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell20.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 42, 45));
			
			Cell cell21 = row1.createCell(46);
			cell21.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell21.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 46, 49));
			
			Cell cellm22 = row1.createCell(50);
			cellm22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 50, 53));
			
			Cell cellm23 = row1.createCell(54);
			cellm23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 54, 57));
			
			Cell cell22 = row1.createCell(58);
			cell22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 58, 61));
			
			Cell cell23 = row1.createCell(62);
			cell23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 62, 65));
			
			Row row2 = excelSheet.createRow((short) 6);
			row2.setHeight((short) 350);
			
			Cell cell25 = row2.createCell(0);
			cell25.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell25.setCellValue("SUMMARY"); 
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));

			Cell cell26 = row2.createCell(2);
			cell26.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell26.setCellValue("D20");

			Cell cell27 = row2.createCell(3);
			cell27.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell27.setCellValue("D40H");

			Cell cell28 = row2.createCell(4);
			cell28.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell28.setCellValue("R40H");
			
			Cell cell29 = row2.createCell(5);
			cell29.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell29.setCellValue("TEUS");
			
			Cell cell30 = row2.createCell(6);
			cell30.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell30.setCellValue("D20");

			Cell cell31 = row2.createCell(7);
			cell31.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell31.setCellValue("D40H");

			Cell cell32 = row2.createCell(8);
			cell32.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell32.setCellValue("R40H");
			
			Cell cell33 = row2.createCell(9);
			cell33.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell33.setCellValue("USD");
			
			Cell cell34 = row2.createCell(10);
			cell34.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell34.setCellValue("D20");

			Cell cell35 = row2.createCell(11);
			cell35.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell35.setCellValue("D40H");

			Cell cell36 = row2.createCell(12);
			cell36.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell36.setCellValue("R40H");
			
			Cell cell37 = row2.createCell(13);
			cell37.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell37.setCellValue("TEUS");
			
			Cell cell38 = row2.createCell(14);
			cell38.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell38.setCellValue("D20");

			Cell cell39 = row2.createCell(15);
			cell39.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell39.setCellValue("D40H");

			Cell cell40 = row2.createCell(16);
			cell40.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell40.setCellValue("R40H");
			
			Cell cell41 = row2.createCell(17);
			cell41.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell41.setCellValue("USD");
			
			Cell cell42 = row2.createCell(18);
			cell42.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell42.setCellValue("D20");

			Cell cell43 = row2.createCell(19);
			cell43.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell43.setCellValue("D40H");

			Cell cell44 = row2.createCell(20);
			cell44.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell44.setCellValue("R40H");
			
			Cell cell45 = row2.createCell(21);
			cell45.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell45.setCellValue("TEUS");
			
			
			Cell cell46 = row2.createCell(22);
			cell46.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell46.setCellValue("D20");

			Cell cell47 = row2.createCell(23);
			cell47.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell47.setCellValue("D40H");

			Cell cell48 = row2.createCell(24);
			cell48.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell48.setCellValue("R40H");
			
			Cell cell49 = row2.createCell(25);
			cell49.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell49.setCellValue("USD");
			
			Cell cell50 = row2.createCell(26);
			cell50.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell50.setCellValue("D20");

			Cell cell51 = row2.createCell(27);
			cell51.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell51.setCellValue("D40H");

			Cell cell52 = row2.createCell(28);
			cell52.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell52.setCellValue("R40H");
			
			Cell cell53 = row2.createCell(29);
			cell53.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell53.setCellValue("TEUS");
			
			
			Cell cell54 = row2.createCell(30);
			cell54.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell54.setCellValue("D20");

			Cell cell55 = row2.createCell(31);
			cell55.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell55.setCellValue("D40H");

			Cell cell56 = row2.createCell(32);
			cell56.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell56.setCellValue("R40H");
			
			Cell cell57 = row2.createCell(33);
			cell57.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell57.setCellValue("USD");
			
			
			Cell cell58 = row2.createCell(34);
			cell58.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell58.setCellValue("D20");

			Cell cell59 = row2.createCell(35);
			cell59.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell59.setCellValue("D40H");

			Cell cell60 = row2.createCell(36);
			cell60.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell60.setCellValue("R40H");
			
			Cell cell61 = row2.createCell(37);
			cell61.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell61.setCellValue("TEUS");
			
			
			Cell cell62 = row2.createCell(38);
			cell62.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell62.setCellValue("D20");

			Cell cell63 = row2.createCell(39);
			cell63.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell63.setCellValue("D40H");

			Cell cell64 = row2.createCell(40);
			cell64.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell64.setCellValue("R40H");
			
			Cell cell65 = row2.createCell(41);
			cell65.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell65.setCellValue("USD");
			
			
			Cell cell66 = row2.createCell(42);
			cell66.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell66.setCellValue("D20");

			Cell cell67 = row2.createCell(43);
			cell67.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell67.setCellValue("D40H");

			Cell cell68 = row2.createCell(44);
			cell68.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell68.setCellValue("R40H");
			
			Cell cell69 = row2.createCell(45);
			cell69.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell69.setCellValue("TEUS");
			
			
			Cell cell70 = row2.createCell(46);
			cell70.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell70.setCellValue("D20");

			Cell cell71 = row2.createCell(47);
			cell71.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell71.setCellValue("D40H");

			Cell cell72 = row2.createCell(48);
			cell72.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell72.setCellValue("R40H");
			
			Cell cell73 = row2.createCell(49);
			cell73.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell73.setCellValue("USD");
			
			
			Cell cellm74 = row2.createCell(50);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(51);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D40H");

		    cellm74 = row2.createCell(52);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(53);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("TEUS");
			
			cellm74 = row2.createCell(54);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(55);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D40H");

			cellm74 = row2.createCell(56);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(57);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("USD");
			
			Cell cell74 = row2.createCell(58);
			cell74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell74.setCellValue("D20");

			Cell cell75 = row2.createCell(59);
			cell75.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell75.setCellValue("D40H");

			Cell cell76 = row2.createCell(60);
			cell76.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell76.setCellValue("R40H");
			
			Cell cell77 = row2.createCell(61);
			cell77.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell77.setCellValue("TEUS");
			
			Cell cell78 = row2.createCell(62);
			cell78.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell78.setCellValue("D20");

			Cell cell79 = row2.createCell(63);
			cell79.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell79.setCellValue("D40H");

			Cell cell80 = row2.createCell(64);
			cell80.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell80.setCellValue("R40H");
			
			Cell cell81 = row2.createCell(65);
			cell81.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell81.setCellValue("USD");
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelRowsBudgettabCountryToRegionSummary(XSSFSheet excelSheet, List<TerritorySummaryReport> olvsact,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 7 , sno = 1;
		
		try {
			
			double NA20 = 0.0;
			double NAd40 = 0.0;
			double NAr40 = 0.0;
			double NAo = 0.0;
			
			double NA201 = 0.0;
			double NAd401 = 0.0;
			double NAr401= 0.0;
			double NAo1 = 0.0;
			
			double NA202 = 0.0;
			double NAd402 = 0.0;
			double NAr402= 0.0;
			double NAo2 = 0.0;
			
			double NA203 = 0.0;
			double NAd403 = 0.0;
			double NAr403= 0.0;
			double NAo3 = 0.0;
			
			double NA204 = 0.0;
			double NAd404 = 0.0;
			double NAr404= 0.0;
			double NAo4 = 0.0;
			
			double NA205 = 0.0;
			double NAd405 = 0.0;
			double NAr405= 0.0;
			double NAo5 = 0.0;
			
			double NA206 = 0.0;
			double NAd406 = 0.0;
			double NAr406= 0.0;
			double NAo6 = 0.0;
			
			double NA207 = 0.0;
			double NAd407 = 0.0;
			double NAr407= 0.0;
			double NAo7 = 0.0;
			
			double NA208 = 0.0;
			double NAd408 = 0.0;
			double NAr408= 0.0;
			double NAo8 = 0.0;
			
			double NA209 = 0.0;
			double NAd409 = 0.0;
			double NAr409= 0.0;
			double NAo9 = 0.0;
			
			double NA2010 = 0.0;
			double NAd4010 = 0.0;
			double NAr4010= 0.0;
			double NAo10 = 0.0;
			
			double NA2011 = 0.0;
			double NAd4011 = 0.0;
			double NAr4011= 0.0;
			double NAo11 = 0.0;
			
			double NA2012 = 0.0;
			double NAd4012 = 0.0;
			double NAr4012= 0.0;
			double NAo12 = 0.0;
			
			double NA2013 = 0.0;
			double NAd4013 = 0.0;
			double NAr4013= 0.0;
			double NAo13 = 0.0;
			
			double NA2014 = 0.0;
			double NAd4014 = 0.0;
			double NAr4014= 0.0;
			double NAo14 = 0.0;
			
			double NA2015 = 0.0;
			double NAd4015 = 0.0;
			double NAr4015= 0.0;
			double NAo15 = 0.0;


			for (TerritorySummaryReport blList : olvsact) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;
				
				Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				Cell cellP0 = row.createCell(count++);
				cellP0.setCellStyle(my_style2);
			    cellP0.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));

				//North Asia
				Cell cellP6 = row.createCell(count++);
				cellP6.setCellStyle(my_style2);
				cellP6.setCellValue(Integer.parseInt(blList.getNAod20()));
				NA20 = NA20 + Integer.parseInt(blList.getNAod20());
				
				
				Cell cellP7 = row.createCell(count++);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(Integer.parseInt(blList.getNAod40h()));
				NAd40 = NAd40 + Integer.parseInt(blList.getNAod40h());
				
				Cell cellP8 = row.createCell(count++);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(Integer.parseInt(blList.getNAor40h()));
				NAr40 = NAr40 + Integer.parseInt(blList.getNAor40h());

				Cell cellP9 = row.createCell(count++);
				cellP9.setCellStyle(my_style2);
				cellP9.setCellValue(Integer.parseInt(blList.getNAotues()));
				NAo = NAo + Integer.parseInt(blList.getNAotues());

				Cell cellP10 = row.createCell(count++);
				cellP10.setCellStyle(my_style2);
				cellP10.setCellValue(Double.parseDouble(blList.getNArd20()));
				NA201 = NA201 + Double.parseDouble(blList.getNArd20());

				Cell cellP11 = row.createCell(count++);
				cellP11.setCellStyle(my_style2);
				cellP11.setCellValue(Double.parseDouble(blList.getNArd40h()));
				NAd401 = NAd401 + Double.parseDouble(blList.getNArd40h());
				
				Cell cellP12 = row.createCell(count++);
				cellP12.setCellStyle(my_style2);
				cellP12.setCellValue(Double.parseDouble(blList.getNArr40h()));
				NAr401 = NAr401 + Double.parseDouble(blList.getNArr40h());
				
				
				Cell cellP13 = row.createCell(count++);
				cellP13.setCellStyle(my_style2);
				cellP13.setCellValue(Double.parseDouble(blList.getNArusd()));
				NAo1 = NAo1 + Double.parseDouble(blList.getNArusd());
				
				//// SOUTH EAST ASIA OUTLOOK
				Cell cellP14 = row.createCell(count++);
				cellP14.setCellStyle(my_style2);
				cellP14.setCellValue(Integer.parseInt(blList.getSEAod20()));
				NA202 = NA202 + Integer.parseInt(blList.getSEAod20());
				
				Cell cellP15 = row.createCell(count++);
				cellP15.setCellStyle(my_style2);
				cellP15.setCellValue(Integer.parseInt(blList.getSEAod40h()));
				NAd402 = NAd402 + Integer.parseInt(blList.getSEAod40h());
				
				Cell cellP16 = row.createCell(count++);
				cellP16.setCellStyle(my_style2);
				cellP16.setCellValue(Integer.parseInt(blList.getSEAor40h()));
				NAr402 = NAr402 + Integer.parseInt(blList.getSEAor40h());
				
				Cell cellP17 = row.createCell(count++);
				cellP17.setCellStyle(my_style2);
				cellP17.setCellValue(Integer.parseInt(blList.getSEAotues()));
				NAo2 = NAo2 + Integer.parseInt(blList.getSEAotues());
				
				//South East Asia REVENUE(USD)Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				
				Cell cellP18 = row.createCell(count++);
				cellP18.setCellStyle(my_style2);
				cellP18.setCellValue(Double.parseDouble(blList.getSEArd20()));
				NA203 = NA203 + Double.parseDouble(blList.getSEArd20());
				
				Cell cellP19 = row.createCell(count++);
				cellP19.setCellStyle(my_style2);
				cellP19.setCellValue(Double.parseDouble(blList.getSEArd40h()));
				NAd403 = NAd403 + Double.parseDouble(blList.getSEArd40h());

				Cell cellP20 = row.createCell(count++);
				cellP20.setCellStyle(my_style2);
				cellP20.setCellValue(Double.parseDouble(blList.getSEArr40h()));
				NAr403 = NAr403 + Double.parseDouble(blList.getSEArr40h());

				Cell cellP21 = row.createCell(count++);
				cellP21.setCellStyle(my_style2);
				cellP21.setCellValue(Double.parseDouble(blList.getSEArusd()));
				NAo3 = NAo3 + Double.parseDouble(blList.getSEArusd());
               
				///    SOUTH ASIA  OUTLOOK
				Cell cellP22 = row.createCell(count++);
				cellP22.setCellStyle(my_style2);
				cellP22.setCellValue(Integer.parseInt(blList.getSAod20()));
				NA204 = NA204 + Integer.parseInt(blList.getSAod20());

				Cell cellP23 = row.createCell(count++);
				cellP23.setCellStyle(my_style2);
				cellP23.setCellValue(Integer.parseInt(blList.getSAod40h()));
				NAd404 = NAd404 + Integer.parseInt(blList.getSAod40h());
				
				Cell cellP24 = row.createCell(count++);
				cellP24.setCellStyle(my_style2);
				cellP24.setCellValue(Integer.parseInt(blList.getSAor40h()));
				NAr404 = NAr404 + Integer.parseInt(blList.getSAor40h());
				
				
				Cell cellP25 = row.createCell(count++);
				cellP25.setCellStyle(my_style2);
				cellP25.setCellValue(Integer.parseInt(blList.getSAotues()));
				NAo4 = NAo4 + Integer.parseInt(blList.getSAotues());
				
				//// SOUTH ASIA  REVENUE(USD)
				Cell cellP26 = row.createCell(count++);
				cellP26.setCellStyle(my_style2);
				cellP26.setCellValue(Double.parseDouble(blList.getSArd20()));
				NA205 = NA205 + Double.parseDouble(blList.getSArd20());
				
				Cell cellP27 = row.createCell(count++);
				cellP27.setCellStyle(my_style2);
				cellP27.setCellValue(Double.parseDouble(blList.getSArd40h()));
				NAd405= NAd405 + Double.parseDouble(blList.getSArd40h());
				
				Cell cellP28 = row.createCell(count++);
				cellP28.setCellStyle(my_style2);
				cellP28.setCellValue(Double.parseDouble(blList.getSArr40h()));
				NAr405 = NAr405 + Double.parseDouble(blList.getSArr40h());
				
				Cell cellP29 = row.createCell(count++);
				cellP29.setCellStyle(my_style2);
				cellP29.setCellValue(Double.parseDouble(blList.getSArusd()));
				NAo5 = NAo5 + Double.parseDouble(blList.getSEArusd());
				
				//   MIDDLE EAST OUTLOOK
				Cell cellP30 = row.createCell(count++);
				cellP30.setCellStyle(my_style2);
				cellP30.setCellValue(Integer.parseInt(blList.getMEod20()));
				NA206 = NA206 + Integer.parseInt(blList.getMEod20());
				
				Cell cellP31 = row.createCell(count++);
				cellP31.setCellStyle(my_style2);
				cellP31.setCellValue(Integer.parseInt(blList.getMEod40h()));
				NAd406 = NAd406 + Integer.parseInt(blList.getMEod40h());

				Cell cellP32 = row.createCell(count++);
				cellP32.setCellStyle(my_style2);
				cellP32.setCellValue(Integer.parseInt(blList.getMEor40h()));
				NAr406 = NAr406 + Integer.parseInt(blList.getMEor40h());

				Cell cellP33 = row.createCell(count++);
				cellP33.setCellStyle(my_style2);
				cellP33.setCellValue(Integer.parseInt(blList.getMEotues()));
				NAo6 = NAo6 + Integer.parseInt(blList.getMEotues());
				
				// MIDDLE EAST REVENUE(USD)
				Cell cellP34 = row.createCell(count++);
				cellP34.setCellStyle(my_style2);
				cellP34.setCellValue(Double.parseDouble(blList.getMErd20()));
				NA207 = NA207 + Double.parseDouble(blList.getMErd20());

				Cell cellP35 = row.createCell(count++);
				cellP35.setCellStyle(my_style2);
				cellP35.setCellValue(Double.parseDouble(blList.getMErd40h()));
				NAd407 = NAd407 + Double.parseDouble(blList.getMErd40h());
				
				Cell cellP36 = row.createCell(count++);
				cellP36.setCellStyle(my_style2);
				cellP36.setCellValue(Double.parseDouble(blList.getMErr40h()));
				NAr407 = NAr407 + Double.parseDouble(blList.getMErr40h());
				
				Cell cellP37 = row.createCell(count++);
				cellP37.setCellStyle(my_style2);
				cellP37.setCellValue(Double.parseDouble(blList.getMErusd()));
				NAo7 = NAo7 + Double.parseDouble(blList.getMErusd());
				
				// REDSEA OUTLOOK 
				Cell cellP38 = row.createCell(count++);
				cellP38.setCellStyle(my_style2);
				cellP38.setCellValue(Integer.parseInt(blList.getRSod20()));
				NA208 = NA208 + Integer.parseInt(blList.getRSod20());
				
				Cell cellP39 = row.createCell(count++);
				cellP39.setCellStyle(my_style2);
				cellP39.setCellValue(Integer.parseInt(blList.getRSod40h()));
				NAd408 = NAd408 + Integer.parseInt(blList.getRSod40h());
				
				Cell cellP40 = row.createCell(count++);
				cellP40.setCellStyle(my_style2);
				cellP40.setCellValue(Integer.parseInt(blList.getRSor40h()));
				NAr408 = NAr408 + Integer.parseInt(blList.getRSor40h());
				
				Cell cellP41 = row.createCell(count++);
				cellP41.setCellStyle(my_style2);
				cellP41.setCellValue(Integer.parseInt(blList.getRSotues()));
				NAo8 = NAo8 + Integer.parseInt(blList.getRSotues());
				
				// REDSEA REVENUE(USD)
				Cell cellP42 = row.createCell(count++);
				cellP42.setCellStyle(my_style2);
				cellP42.setCellValue(Double.parseDouble(blList.getRSrd20()));
				NA209 = NA209 + Double.parseDouble(blList.getRSrd20());
				
				Cell cellP43 = row.createCell(count++);
				cellP43.setCellStyle(my_style2);
				cellP43.setCellValue(Double.parseDouble(blList.getRSrd40h()));
				NAd409 = NAd409 + Double.parseDouble(blList.getRSrd40h());

				Cell cellP44 = row.createCell(count++);
				cellP44.setCellStyle(my_style2);
				cellP44.setCellValue(Double.parseDouble(blList.getRSrr40h()));
				NAr409 = NAr409 + Double.parseDouble(blList.getRSrr40h());

				Cell cellP45 = row.createCell(count++);
				cellP45.setCellStyle(my_style2);
				cellP45.setCellValue(Double.parseDouble(blList.getRSrusd()));
				NAo9 = NAo9 + Double.parseDouble(blList.getRSrusd());
				
				/// EAST AFRICA OUTLOOK

				Cell cellP46 = row.createCell(count++);
				cellP46.setCellStyle(my_style2);
				cellP46.setCellValue(Integer.parseInt(blList.getEAod20()));
				NA2010 = NA2010 + Integer.parseInt(blList.getEAod20());

				Cell cellP47 = row.createCell(count++);
				cellP47.setCellStyle(my_style2);
				cellP47.setCellValue(Integer.parseInt(blList.getEAod40h()));
				NAd4010 = NAd4010 +  Integer.parseInt(blList.getEAod40h());
				
				Cell cellP48 = row.createCell(count++);
				cellP48.setCellStyle(my_style2);
				cellP48.setCellValue(Integer.parseInt(blList.getEAor40h()));
				NAr4010 = NAr4010 + Integer.parseInt(blList.getEAor40h());
				
				
				Cell cellP49 = row.createCell(count++);
				cellP49.setCellStyle(my_style2);
				cellP49.setCellValue(Integer.parseInt(blList.getEAotues()));
				NAo10 = NAo10 + Integer.parseInt(blList.getEAotues());
				
				/// EAST AFRICA REVENUE(USD)
				Cell cellP50 = row.createCell(count++);
				cellP50.setCellStyle(my_style2);
				cellP50.setCellValue(Double.parseDouble(blList.getEArd20()));
				NA2011 = NA2011 + Double.parseDouble(blList.getEArd20());
				
				Cell cellP51 = row.createCell(count++);
				cellP51.setCellStyle(my_style2);
				cellP51.setCellValue(Double.parseDouble(blList.getEArd40h()));
				NAd4011 = NAd4011 + Double.parseDouble(blList.getEArd40h());
				
				Cell cellP52 = row.createCell(count++);
				cellP52.setCellStyle(my_style2);
				cellP52.setCellValue(Double.parseDouble(blList.getEArr40h()));
				NAr4011 = NAr4011 + Double.parseDouble(blList.getEArr40h());
				
				Cell cellP53 = row.createCell(count++);
				cellP53.setCellStyle(my_style2);
				cellP53.setCellValue(Double.parseDouble(blList.getEArusd()));
				NAo11 = NAo11 + Double.parseDouble(blList.getEArusd());
				
				/// MEDITERRANEAN OUTLOOK

				Cell cellPm46 = row.createCell(count++);
				cellPm46.setCellStyle(my_style2);
				cellPm46.setCellValue(Integer.parseInt(blList.getMEDod20()));
				NA2012 = NA2012 + Integer.parseInt(blList.getMEDod20());

				Cell cellPm47 = row.createCell(count++);
				cellPm47.setCellStyle(my_style2);
				cellPm47.setCellValue(Integer.parseInt(blList.getMEDod40h()));
				NAd4012 = NAd4012 + Integer.parseInt(blList.getMEDod40h());
				
				Cell cellPm48 = row.createCell(count++);
				cellPm48.setCellStyle(my_style2);
				cellPm48.setCellValue(Integer.parseInt(blList.getMEDor40h()));
				NAr4012 = NAr4012 + Integer.parseInt(blList.getMEDor40h());
				
				
				Cell cellPm49 = row.createCell(count++);
				cellPm49.setCellStyle(my_style2);
				cellPm49.setCellValue(Integer.parseInt(blList.getMEDotues()));
				NAo12 = NAo12 + Integer.parseInt(blList.getMEDotues());
				
				/// MEDITERRANEAN REVENUE(USD)
				Cell cellPm50 = row.createCell(count++);
				cellPm50.setCellStyle(my_style2);
				cellPm50.setCellValue(Double.parseDouble(blList.getMEDrd20()));
				NA2013 = NA2013 + Double.parseDouble(blList.getMEDrd20());
				
				Cell cellPm51 = row.createCell(count++);
				cellPm51.setCellStyle(my_style2);
				cellPm51.setCellValue(Double.parseDouble(blList.getMEDrd40h()));
				NAd4013 = NAd4013 + Double.parseDouble(blList.getMEDrd40h());
				
				Cell cellPm52 = row.createCell(count++);
				cellPm52.setCellStyle(my_style2);
				cellPm52.setCellValue(Double.parseDouble(blList.getMEDrr40h()));
				NAr4013 = NAr4013 + Double.parseDouble(blList.getMEDrr40h());
				
				Cell cellPm53 = row.createCell(count++);
				cellPm53.setCellStyle(my_style2);
				cellPm53.setCellValue(Double.parseDouble(blList.getMEDrusd()));
				NAo13 = NAo13 + Double.parseDouble(blList.getMEDrusd());
				
				//   TOTAL LOADING OUTLOOK
				Cell cellP54 = row.createCell(count++);
				cellP54.setCellStyle(my_style2);
				cellP54.setCellValue(Integer.parseInt(blList.getTOTLod20()));
				NA2014 = NA2014 + Integer.parseInt(blList.getTOTLod20());
				
				Cell cellP55 = row.createCell(count++);
				cellP55.setCellStyle(my_style2);
				cellP55.setCellValue(Integer.parseInt(blList.getTOTLod40h()));
				NAd4014 = NAd4014 + Integer.parseInt(blList.getTOTLod40h());

				Cell cellP56 = row.createCell(count++);
				cellP56.setCellStyle(my_style2);
				cellP56.setCellValue(Integer.parseInt(blList.getTOTLor40h()));
				NAr4014 = NAr4014 + Integer.parseInt(blList.getTOTLor40h());

				Cell cellP57 = row.createCell(count++);
				cellP57.setCellStyle(my_style2);
				cellP57.setCellValue(Integer.parseInt(blList.getTOTLotues()));
				NAo14 = NAo14 + Integer.parseInt(blList.getTOTLotues());
               
			    //   TOTAL LOADING REVENUE(USD)
				
				Cell cellP58 = row.createCell(count++);
				cellP58.setCellStyle(my_style2);
				cellP58.setCellValue(Double.parseDouble(blList.getTOTLrd20()));
				NA2015 = NA2015 + Double.parseDouble(blList.getTOTLrd20());

				Cell cellP59 = row.createCell(count++);
				cellP59.setCellStyle(my_style2);
				cellP59.setCellValue(Double.parseDouble(blList.getTOTLrd40h()));
				NAd4015 = NAd4015 + Double.parseDouble(blList.getTOTLrd40h());
				
				Cell cellP60 = row.createCell(count++);
				cellP60.setCellStyle(my_style2);
				cellP60.setCellValue(Double.parseDouble(blList.getTOTLrr40h()));
				NAr4015 = NAr4015 + Double.parseDouble(blList.getTOTLrr40h());
				
				Cell cellP61 = row.createCell(count++);
				cellP61.setCellStyle(my_style2);
				cellP61.setCellValue(Double.parseDouble(blList.getTOTLrusd()));
				NAo15 = NAo15 + Double.parseDouble(blList.getTOTLrusd());
				
				
				
			}
			
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);
           excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
			
			int count = 2;
			
			Cell cellP1 = row.createCell(0);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue("TOTAL");
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA20);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd40);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr40);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA201);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd401);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr401);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo1);
			
			//// SOUTH EAST ASIA OUTLOOK 1
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA202);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd402);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr402);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo2);
			
		//// SOUTH EAST ASIA OUTLOOK 2
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA203);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd403);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr403);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo3);
			
		//// SOUTH ASIA  REVENUE(USD) 1
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA204);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd404);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr404);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo4);
			
		//// SOUTH ASIA  REVENUE(USD) 2
			
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA205);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd405);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr405);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo5);
					
					//   MIDDLE EAST OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA206);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd406);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr406);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo6);
					
				//   MIDDLE EAST OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA207);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd407);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr407);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo7);	
					
					// REDSEA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA208);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd408);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr408);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo8);
					
				/// REDSEA OUTLOOK  2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA209);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd409);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr409);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo9);		
					
					
					/// EAST AFRICA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4010);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo10);
					
					/// EAST AFRICA OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4011);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo11);	
					
					/// MEDITERRANEAN OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4012);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo12);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4013);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo13);	
					
					
				//   TOTAL LOADING OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4014);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo14);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4015);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo15);	
			

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

       //// Region To Region Summary
	@Override
	public List<TerritorySummaryReport> RegionToRegionexportExcelService(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
		
		List<TerritorySummaryReport> olvsact = TerritorySalesDAO.RegionToRegionexportExcelDAO(inputBean);
		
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
						font.setFontName("Century Gothic");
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
						font1.setFontName("Century Gothic");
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("RegionToRegionSummary");
			
			// create main header
			setExcelMainHeaderRegionToRegionSummary(excelSheet,my_style);
           
			setExcelHeaderRegionToRegionSummary(excelSheet,inputBean,my_style1,workbook);
			
			setExcelRowsBudgettabRegionToRegionSummary(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
			
			// export excell
			String sFileUrl = setRegionToRegionSummaryexportExcel(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return olvsact;
	}

	private String setRegionToRegionSummaryexportExcel(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Region_To_Regione_sheet.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Region_To_Regione_sheet.xlsx";
}
	@Override

	public HashMap getTerritorSummaryReport1(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getTerritorSummaryReport1(bean);
	}
	public void setExcelMainHeaderRegionToRegionSummary(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 65));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Region To Region Summary List");
		cell.setCellStyle(my_style);
	}
	
	private void setExcelHeaderRegionToRegionSummary(XSSFSheet excelSheet, TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {

		try {

			
           Row rowhead = excelSheet.createRow((short) 2);
			
			rowhead.setHeight((short) 350);
			
			
			
			Cell cell0s = rowhead.createCell(0);
			cell0s.setCellStyle(my_style1);
			cell0s.setCellValue("REGION");
			
			Cell cell0s1 = rowhead.createCell(1);
			cell0s1.setCellStyle(my_style1);
			cell0s1.setCellValue(inputBean.getRegion());
			
			Cell cellts = rowhead.createCell(2);
			cellts.setCellStyle(my_style1);
			cellts.setCellValue("MONTH");
			
			Cell cellts1 = rowhead.createCell(3);
			cellts1.setCellStyle(my_style1);
			cellts1.setCellValue(inputBean.getMonthName());
			
			Cell cellt0s = rowhead.createCell(4);
			cellt0s.setCellStyle(my_style1);
			cellt0s.setCellValue("YEAR");
			
			Cell cellh0s1 = rowhead.createCell(5);
			cellh0s1.setCellStyle(my_style1);
			cellh0s1.setCellValue(inputBean.getYear());
			
			
			
			Row row = excelSheet.createRow((short) 4);
			
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			//cell0.setCellValue("SUMMARY");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
			
			Cell cell00 = row.createCell(1);
			cell00.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
			//cell0.setCellValue("SUMMARY");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell2.setCellValue("Far East");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));


			Cell cell3 = row.createCell(10);
			cell3.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell3.setCellValue("SOUTH EAST ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 10, 17));


			Cell cell4 = row.createCell(18);
			cell4.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell4.setCellValue("SOUTH ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 18, 25));
			
			Cell cell5 = row.createCell(26);
			cell5.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell5.setCellValue("MIDDLE EAST");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 26, 33));
			
			Cell cell6 = row.createCell(34);
			cell6.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell6.setCellValue("REDSEA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 34, 41));
			
			Cell cell7 = row.createCell(42);
			cell7.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell7.setCellValue("EAST AFRICA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 42, 49));
			
			Cell cellm8 = row.createCell(50);
			cellm8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm8.setCellValue("MEDITERRANEAN");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 50, 57));
			
			Cell cell8 = row.createCell(58);
			cell8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell8.setCellValue("TOTAL LOADING");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 58, 65));
			
			
			Row row1 = excelSheet.createRow((short) 5);
			row1.setHeight((short) 350);
			
			Cell cell9 = row1.createCell(0);
			cell9.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
			cell9.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			
			Cell cell10 = row1.createCell(2);
			cell10.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell10.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 2, 5));
			
			Cell cell11 = row1.createCell(6);
			cell11.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell11.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 6, 9));
			
			Cell cell12 = row1.createCell(10);
			cell12.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell12.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 10, 13));
			
			Cell cell13 = row1.createCell(14);
			cell13.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell13.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 14, 17));
			
			Cell cell14 = row1.createCell(18);
			cell14.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell14.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 18, 21));
			
			Cell cell15 = row1.createCell(22);
			cell15.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell15.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 22, 25));
			
			Cell cell16 = row1.createCell(26);
			cell16.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell16.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 26, 29));
			
			Cell cell17 = row1.createCell(30);
			cell17.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell17.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 30, 33));
			
			//
			Cell cell18 = row1.createCell(34);
			cell18.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell18.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 34, 37));
			
			Cell cell19 = row1.createCell(38);
			cell19.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell19.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 38, 41));
			
			Cell cell20 = row1.createCell(42);
			cell20.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell20.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 42, 45));
			
			Cell cell21 = row1.createCell(46);
			cell21.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell21.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 46, 49));
			
			Cell cellm22 = row1.createCell(50);
			cellm22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 50, 53));
			
			Cell cellm23 = row1.createCell(54);
			cellm23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 54, 57));
			
			Cell cell22 = row1.createCell(58);
			cell22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 58, 61));
			
			Cell cell23 = row1.createCell(62);
			cell23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 62, 65));
			
			Row row2 = excelSheet.createRow((short) 6);
			row2.setHeight((short) 350);
			
			Cell cell25 = row2.createCell(0);
			cell25.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell25.setCellValue("SUMMARY"); 
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));

			Cell cell26 = row2.createCell(2);
			cell26.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell26.setCellValue("D20");

			Cell cell27 = row2.createCell(3);
			cell27.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell27.setCellValue("D40H");

			Cell cell28 = row2.createCell(4);
			cell28.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell28.setCellValue("R40H");
			
			Cell cell29 = row2.createCell(5);
			cell29.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell29.setCellValue("TEUS");
			
			Cell cell30 = row2.createCell(6);
			cell30.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell30.setCellValue("D20");

			Cell cell31 = row2.createCell(7);
			cell31.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell31.setCellValue("D40H");

			Cell cell32 = row2.createCell(8);
			cell32.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell32.setCellValue("R40H");
			
			Cell cell33 = row2.createCell(9);
			cell33.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell33.setCellValue("USD");
			
			Cell cell34 = row2.createCell(10);
			cell34.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell34.setCellValue("D20");

			Cell cell35 = row2.createCell(11);
			cell35.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell35.setCellValue("D40H");

			Cell cell36 = row2.createCell(12);
			cell36.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell36.setCellValue("R40H");
			
			Cell cell37 = row2.createCell(13);
			cell37.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell37.setCellValue("TEUS");
			
			Cell cell38 = row2.createCell(14);
			cell38.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell38.setCellValue("D20");

			Cell cell39 = row2.createCell(15);
			cell39.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell39.setCellValue("D40H");

			Cell cell40 = row2.createCell(16);
			cell40.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell40.setCellValue("R40H");
			
			Cell cell41 = row2.createCell(17);
			cell41.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell41.setCellValue("USD");
			
			Cell cell42 = row2.createCell(18);
			cell42.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell42.setCellValue("D20");

			Cell cell43 = row2.createCell(19);
			cell43.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell43.setCellValue("D40H");

			Cell cell44 = row2.createCell(20);
			cell44.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell44.setCellValue("R40H");
			
			Cell cell45 = row2.createCell(21);
			cell45.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell45.setCellValue("TEUS");
			
			
			Cell cell46 = row2.createCell(22);
			cell46.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell46.setCellValue("D20");

			Cell cell47 = row2.createCell(23);
			cell47.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell47.setCellValue("D40H");

			Cell cell48 = row2.createCell(24);
			cell48.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell48.setCellValue("R40H");
			
			Cell cell49 = row2.createCell(25);
			cell49.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell49.setCellValue("USD");
			
			Cell cell50 = row2.createCell(26);
			cell50.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell50.setCellValue("D20");

			Cell cell51 = row2.createCell(27);
			cell51.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell51.setCellValue("D40H");

			Cell cell52 = row2.createCell(28);
			cell52.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell52.setCellValue("R40H");
			
			Cell cell53 = row2.createCell(29);
			cell53.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell53.setCellValue("TEUS");
			
			
			Cell cell54 = row2.createCell(30);
			cell54.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell54.setCellValue("D20");

			Cell cell55 = row2.createCell(31);
			cell55.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell55.setCellValue("D40H");

			Cell cell56 = row2.createCell(32);
			cell56.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell56.setCellValue("R40H");
			
			Cell cell57 = row2.createCell(33);
			cell57.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell57.setCellValue("USD");
			
			
			Cell cell58 = row2.createCell(34);
			cell58.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell58.setCellValue("D20");

			Cell cell59 = row2.createCell(35);
			cell59.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell59.setCellValue("D40H");

			Cell cell60 = row2.createCell(36);
			cell60.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell60.setCellValue("R40H");
			
			Cell cell61 = row2.createCell(37);
			cell61.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell61.setCellValue("TEUS");
			
			
			Cell cell62 = row2.createCell(38);
			cell62.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell62.setCellValue("D20");

			Cell cell63 = row2.createCell(39);
			cell63.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell63.setCellValue("D40H");

			Cell cell64 = row2.createCell(40);
			cell64.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell64.setCellValue("R40H");
			
			Cell cell65 = row2.createCell(41);
			cell65.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell65.setCellValue("USD");
			
			
			Cell cell66 = row2.createCell(42);
			cell66.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell66.setCellValue("D20");

			Cell cell67 = row2.createCell(43);
			cell67.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell67.setCellValue("D40H");

			Cell cell68 = row2.createCell(44);
			cell68.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell68.setCellValue("R40H");
			
			Cell cell69 = row2.createCell(45);
			cell69.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell69.setCellValue("TEUS");
			
			
			Cell cell70 = row2.createCell(46);
			cell70.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell70.setCellValue("D20");

			Cell cell71 = row2.createCell(47);
			cell71.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell71.setCellValue("D40H");

			Cell cell72 = row2.createCell(48);
			cell72.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell72.setCellValue("R40H");
			
			Cell cell73 = row2.createCell(49);
			cell73.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell73.setCellValue("USD");
			
			
			Cell cellm74 = row2.createCell(50);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(51);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D40H");

		    cellm74 = row2.createCell(52);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(53);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("TEUS");
			
			cellm74 = row2.createCell(54);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(55);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D40H");

			cellm74 = row2.createCell(56);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(57);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("USD");
			
			Cell cell74 = row2.createCell(58);
			cell74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell74.setCellValue("D20");

			Cell cell75 = row2.createCell(59);
			cell75.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell75.setCellValue("D40H");

			Cell cell76 = row2.createCell(60);
			cell76.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell76.setCellValue("R40H");
			
			Cell cell77 = row2.createCell(61);
			cell77.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell77.setCellValue("TEUS");
			
			Cell cell78 = row2.createCell(62);
			cell78.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell78.setCellValue("D20");

			Cell cell79 = row2.createCell(63);
			cell79.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell79.setCellValue("D40H");

			Cell cell80 = row2.createCell(64);
			cell80.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell80.setCellValue("R40H");
			
			Cell cell81 = row2.createCell(65);
			cell81.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell81.setCellValue("USD");
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelRowsBudgettabRegionToRegionSummary(XSSFSheet excelSheet, List<TerritorySummaryReport> olvsact,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 7 , sno = 1;
		
		try {
			double NA20 = 0.0;
			double NAd40 = 0.0;
			double NAr40 = 0.0;
			double NAo = 0.0;
			
			double NA201 = 0.0;
			double NAd401 = 0.0;
			double NAr401= 0.0;
			double NAo1 = 0.0;
			
			double NA202 = 0.0;
			double NAd402 = 0.0;
			double NAr402= 0.0;
			double NAo2 = 0.0;
			
			double NA203 = 0.0;
			double NAd403 = 0.0;
			double NAr403= 0.0;
			double NAo3 = 0.0;
			
			double NA204 = 0.0;
			double NAd404 = 0.0;
			double NAr404= 0.0;
			double NAo4 = 0.0;
			
			double NA205 = 0.0;
			double NAd405 = 0.0;
			double NAr405= 0.0;
			double NAo5 = 0.0;
			
			double NA206 = 0.0;
			double NAd406 = 0.0;
			double NAr406= 0.0;
			double NAo6 = 0.0;
			
			double NA207 = 0.0;
			double NAd407 = 0.0;
			double NAr407= 0.0;
			double NAo7 = 0.0;
			
			double NA208 = 0.0;
			double NAd408 = 0.0;
			double NAr408= 0.0;
			double NAo8 = 0.0;
			
			double NA209 = 0.0;
			double NAd409 = 0.0;
			double NAr409= 0.0;
			double NAo9 = 0.0;
			
			double NA2010 = 0.0;
			double NAd4010 = 0.0;
			double NAr4010= 0.0;
			double NAo10 = 0.0;
			
			double NA2011 = 0.0;
			double NAd4011 = 0.0;
			double NAr4011= 0.0;
			double NAo11 = 0.0;
			
			double NA2012 = 0.0;
			double NAd4012 = 0.0;
			double NAr4012= 0.0;
			double NAo12 = 0.0;
			
			double NA2013 = 0.0;
			double NAd4013 = 0.0;
			double NAr4013= 0.0;
			double NAo13 = 0.0;
			
			double NA2014 = 0.0;
			double NAd4014 = 0.0;
			double NAr4014= 0.0;
			double NAo14 = 0.0;
			
			double NA2015 = 0.0;
			double NAd4015 = 0.0;
			double NAr4015= 0.0;
			double NAo15 = 0.0;

			
			for (TerritorySummaryReport blList : olvsact) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;
				
				
				Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				Cell cellP0 = row.createCell(count++);
				cellP0.setCellStyle(my_style2);
     		    cellP0.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				//North Asia
				Cell cellP6 = row.createCell(count++);
				cellP6.setCellStyle(my_style2);
				cellP6.setCellValue(Integer.parseInt(blList.getNAod20()));
				NA20 = NA20 + Integer.parseInt(blList.getNAod20());
				
				
				Cell cellP7 = row.createCell(count++);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(Integer.parseInt(blList.getNAod40h()));
				NAd40 = NAd40 + Integer.parseInt(blList.getNAod40h());
				
				Cell cellP8 = row.createCell(count++);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(Integer.parseInt(blList.getNAor40h()));
				NAr40 = NAr40 + Integer.parseInt(blList.getNAor40h());

				Cell cellP9 = row.createCell(count++);
				cellP9.setCellStyle(my_style2);
				cellP9.setCellValue(Integer.parseInt(blList.getNAotues()));
				NAo = NAo + Integer.parseInt(blList.getNAotues());

				Cell cellP10 = row.createCell(count++);
				cellP10.setCellStyle(my_style2);
				cellP10.setCellValue(Double.parseDouble(blList.getNArd20()));
				NA201 = NA201 + Double.parseDouble(blList.getNArd20());

				Cell cellP11 = row.createCell(count++);
				cellP11.setCellStyle(my_style2);
				cellP11.setCellValue(Double.parseDouble(blList.getNArd40h()));
				NAd401 = NAd401 + Double.parseDouble(blList.getNArd40h());
				
				Cell cellP12 = row.createCell(count++);
				cellP12.setCellStyle(my_style2);
				cellP12.setCellValue(Double.parseDouble(blList.getNArr40h()));
				NAr401 = NAr401 + Double.parseDouble(blList.getNArr40h());
				
				
				Cell cellP13 = row.createCell(count++);
				cellP13.setCellStyle(my_style2);
				cellP13.setCellValue(Double.parseDouble(blList.getNArusd()));
				NAo1 = NAo1 + Double.parseDouble(blList.getNArusd());
				
				//// SOUTH EAST ASIA OUTLOOK
				Cell cellP14 = row.createCell(count++);
				cellP14.setCellStyle(my_style2);
				cellP14.setCellValue(Integer.parseInt(blList.getSEAod20()));
				NA202 = NA202 + Integer.parseInt(blList.getSEAod20());
				
				Cell cellP15 = row.createCell(count++);
				cellP15.setCellStyle(my_style2);
				cellP15.setCellValue(Integer.parseInt(blList.getSEAod40h()));
				NAd402 = NAd402 + Integer.parseInt(blList.getSEAod40h());
				
				Cell cellP16 = row.createCell(count++);
				cellP16.setCellStyle(my_style2);
				cellP16.setCellValue(Integer.parseInt(blList.getSEAor40h()));
				NAr402 = NAr402 + Integer.parseInt(blList.getSEAor40h());
				
				Cell cellP17 = row.createCell(count++);
				cellP17.setCellStyle(my_style2);
				cellP17.setCellValue(Integer.parseInt(blList.getSEAotues()));
				NAo2 = NAo2 + Integer.parseInt(blList.getSEAotues());
				
				//South East Asia REVENUE(USD)Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				Cell cellP18 = row.createCell(count++);
				cellP18.setCellStyle(my_style2);
				cellP18.setCellValue(Double.parseDouble(blList.getSEArd20()));
				NA203 = NA203 + Double.parseDouble(blList.getSEArd20());
				
				Cell cellP19 = row.createCell(count++);
				cellP19.setCellStyle(my_style2);
				cellP19.setCellValue(Double.parseDouble(blList.getSEArd40h()));
				NAd403 = NAd403 + Double.parseDouble(blList.getSEArd40h());

				Cell cellP20 = row.createCell(count++);
				cellP20.setCellStyle(my_style2);
				cellP20.setCellValue(Double.parseDouble(blList.getSEArr40h()));
				NAr403 = NAr403 + Double.parseDouble(blList.getSEArr40h());

				Cell cellP21 = row.createCell(count++);
				cellP21.setCellStyle(my_style2);
				cellP21.setCellValue(Double.parseDouble(blList.getSEArusd()));
				NAo3 = NAo3 + Double.parseDouble(blList.getSEArusd());
                
				///    SOUTH ASIA  OUTLOOK
				Cell cellP22 = row.createCell(count++);
				cellP22.setCellStyle(my_style2);
				cellP22.setCellValue(Integer.parseInt(blList.getSAod20()));
				NA204 = NA204 + Integer.parseInt(blList.getSAod20());

				Cell cellP23 = row.createCell(count++);
				cellP23.setCellStyle(my_style2);
				cellP23.setCellValue(Integer.parseInt(blList.getSAod40h()));
				NAd404 = NAd404 + Integer.parseInt(blList.getSAod40h());
				
				Cell cellP24 = row.createCell(count++);
				cellP24.setCellStyle(my_style2);
				cellP24.setCellValue(Integer.parseInt(blList.getSAor40h()));
				NAr404 = NAr404 + Integer.parseInt(blList.getSAor40h());
				
				
				Cell cellP25 = row.createCell(count++);
				cellP25.setCellStyle(my_style2);
				cellP25.setCellValue(Integer.parseInt(blList.getSAotues()));
				NAo4 = NAo4 + Integer.parseInt(blList.getSAotues());
				
				//// SOUTH ASIA  REVENUE(USD)
				Cell cellP26 = row.createCell(count++);
				cellP26.setCellStyle(my_style2);
				cellP26.setCellValue( Double.parseDouble(blList.getSArd20()));
				NA205 = NA205 + Double.parseDouble(blList.getSArd20());
				
				Cell cellP27 = row.createCell(count++);
				cellP27.setCellStyle(my_style2);
				cellP27.setCellValue( Double.parseDouble(blList.getSArd40h()));
				NAd405= NAd405 + Double.parseDouble(blList.getSArd40h());
				
				Cell cellP28 = row.createCell(count++);
				cellP28.setCellStyle(my_style2);
				cellP28.setCellValue( Double.parseDouble(blList.getSArr40h()));
				NAr405 = NAr405 + Double.parseDouble(blList.getSArr40h());
				
				Cell cellP29 = row.createCell(count++);
				cellP29.setCellStyle(my_style2);
				cellP29.setCellValue( Double.parseDouble(blList.getSArusd()));
				NAo5 = NAo5 + Double.parseDouble(blList.getSEArusd());
				
				//   MIDDLE EAST OUTLOOK
				Cell cellP30 = row.createCell(count++);
				cellP30.setCellStyle(my_style2);
				cellP30.setCellValue(Integer.parseInt(blList.getMEod20()));
				NA206 = NA206 + Integer.parseInt(blList.getMEod20());
				
				Cell cellP31 = row.createCell(count++);
				cellP31.setCellStyle(my_style2);
				cellP31.setCellValue(Integer.parseInt(blList.getMEod40h()));
				NAd406 = NAd406 + Integer.parseInt(blList.getMEod40h());

				Cell cellP32 = row.createCell(count++);
				cellP32.setCellStyle(my_style2);
				cellP32.setCellValue(Integer.parseInt(blList.getMEor40h()));
				NAr406 = NAr406 + Integer.parseInt(blList.getMEor40h());

				Cell cellP33 = row.createCell(count++);
				cellP33.setCellStyle(my_style2);
				cellP33.setCellValue(Integer.parseInt(blList.getMEotues()));
				NAo6 = NAo6 + Integer.parseInt(blList.getMEotues());
				
				// MIDDLE EAST REVENUE(USD)
				Cell cellP34 = row.createCell(count++);
				cellP34.setCellStyle(my_style2);
				cellP34.setCellValue(Double.parseDouble(blList.getMErd20()));
				NA207 = NA207 + Double.parseDouble(blList.getMErd20());

				Cell cellP35 = row.createCell(count++);
				cellP35.setCellStyle(my_style2);
				cellP35.setCellValue(Double.parseDouble(blList.getMErd40h()));
				NAd407 = NAd407 + Double.parseDouble(blList.getMErd40h());
				
				Cell cellP36 = row.createCell(count++);
				cellP36.setCellStyle(my_style2);
				cellP36.setCellValue(Double.parseDouble(blList.getMErr40h()));
				NAr407 = NAr407 + Double.parseDouble(blList.getMErr40h());
				
				Cell cellP37 = row.createCell(count++);
				cellP37.setCellStyle(my_style2);
				cellP37.setCellValue(Double.parseDouble(blList.getMErusd()));
				NAo7 = NAo7 + Double.parseDouble(blList.getMErusd());
				
				// REDSEA OUTLOOK 
				Cell cellP38 = row.createCell(count++);
				cellP38.setCellStyle(my_style2);
				cellP38.setCellValue(Integer.parseInt(blList.getRSod20()));
				NA208 = NA208 + Integer.parseInt(blList.getRSod20());
				
				Cell cellP39 = row.createCell(count++);
				cellP39.setCellStyle(my_style2);
				cellP39.setCellValue(Integer.parseInt(blList.getRSod40h()));
				NAd408 = NAd408 + Integer.parseInt(blList.getRSod40h());
				
				Cell cellP40 = row.createCell(count++);
				cellP40.setCellStyle(my_style2);
				cellP40.setCellValue(Integer.parseInt(blList.getRSor40h()));
				NAr408 = NAr408 + Integer.parseInt(blList.getRSor40h());
				
				Cell cellP41 = row.createCell(count++);
				cellP41.setCellStyle(my_style2);
				cellP41.setCellValue(Integer.parseInt(blList.getRSotues()));
				NAo8 = NAo8 + Integer.parseInt(blList.getRSotues());
				
				// REDSEA REVENUE(USD)
				Cell cellP42 = row.createCell(count++);
				cellP42.setCellStyle(my_style2);
				cellP42.setCellValue(Double.parseDouble(blList.getRSrd20()));
				NA209 = NA209 + Double.parseDouble(blList.getRSrd20());
				
				Cell cellP43 = row.createCell(count++);
				cellP43.setCellStyle(my_style2);
				cellP43.setCellValue(Double.parseDouble(blList.getRSrd40h()));
				NAd409 = NAd409 + Double.parseDouble(blList.getRSrd40h());

				Cell cellP44 = row.createCell(count++);
				cellP44.setCellStyle(my_style2);
				cellP44.setCellValue(Double.parseDouble(blList.getRSrr40h()));
				NAr409 = NAr409 + Double.parseDouble(blList.getRSrr40h());

				Cell cellP45 = row.createCell(count++);
				cellP45.setCellStyle(my_style2);
				cellP45.setCellValue(Double.parseDouble(blList.getRSrusd()));
				NAo9 = NAo9 + Double.parseDouble(blList.getRSrusd());
				
				/// EAST AFRICA OUTLOOK

				Cell cellP46 = row.createCell(count++);
				cellP46.setCellStyle(my_style2);
				cellP46.setCellValue(Integer.parseInt(blList.getEAod20()));
				NA2010 = NA2010 + Integer.parseInt(blList.getEAod20());

				Cell cellP47 = row.createCell(count++);
				cellP47.setCellStyle(my_style2);
				cellP47.setCellValue(Integer.parseInt(blList.getEAod40h()));
				NAd4010 = NAd4010 + Integer.parseInt(blList.getEAod40h());
				
				Cell cellP48 = row.createCell(count++);
				cellP48.setCellStyle(my_style2);
				cellP48.setCellValue(Integer.parseInt(blList.getEAor40h()));
				NAr4010 = NAr4010 + Integer.parseInt(blList.getEAor40h());
				
				
				Cell cellP49 = row.createCell(count++);
				cellP49.setCellStyle(my_style2);
				cellP49.setCellValue(Integer.parseInt(blList.getEAotues()));
				NAo10 = NAo10 + Integer.parseInt(blList.getEAotues());
				
				/// EAST AFRICA REVENUE(USD)
				Cell cellP50 = row.createCell(count++);
				cellP50.setCellStyle(my_style2);
				cellP50.setCellValue(Double.parseDouble(blList.getEArd20()));
				NA2011 = NA2011 + Double.parseDouble(blList.getEArd20());
				
				Cell cellP51 = row.createCell(count++);
				cellP51.setCellStyle(my_style2);
				cellP51.setCellValue(Double.parseDouble(blList.getEArd40h()));
				NAd4011 = NAd4011 + Double.parseDouble(blList.getEArd40h());
				
				Cell cellP52 = row.createCell(count++);
				cellP52.setCellStyle(my_style2);
				cellP52.setCellValue(Double.parseDouble(blList.getEArr40h()));
				NAr4011 = NAr4011 + Double.parseDouble(blList.getEArr40h());
				
				Cell cellP53 = row.createCell(count++);
				cellP53.setCellStyle(my_style2);
				cellP53.setCellValue(Double.parseDouble(blList.getEArusd()));
				NAo11 = NAo11 + Double.parseDouble(blList.getEArusd());
				
				/// MEDITERRANEAN OUTLOOK

				Cell cellPm46 = row.createCell(count++);
				cellPm46.setCellStyle(my_style2);
				cellPm46.setCellValue(Integer.parseInt(blList.getMEDod20()));
				NA2012 = NA2012 + Integer.parseInt(blList.getMEDod20());

				Cell cellPm47 = row.createCell(count++);
				cellPm47.setCellStyle(my_style2);
				cellPm47.setCellValue(Integer.parseInt(blList.getMEDod40h()));
				NAd4012 = NAd4012 +Integer.parseInt(blList.getMEDod40h());
				
				Cell cellPm48 = row.createCell(count++);
				cellPm48.setCellStyle(my_style2);
				cellPm48.setCellValue(Integer.parseInt(blList.getMEDor40h()));
				NAr4012 = NAr4012 + Integer.parseInt(blList.getMEDor40h());
				
				
				Cell cellPm49 = row.createCell(count++);
				cellPm49.setCellStyle(my_style2);
				cellPm49.setCellValue(Integer.parseInt(blList.getMEDotues()));
				NAo12 = NAo12 + Integer.parseInt(blList.getMEDotues());
				
				/// MEDITERRANEAN REVENUE(USD)
				Cell cellPm50 = row.createCell(count++);
				cellPm50.setCellStyle(my_style2);
				cellPm50.setCellValue(Double.parseDouble(blList.getMEDrd20()));
				NA2013 = NA2013 + Double.parseDouble(blList.getMEDrd20());
				
				Cell cellPm51 = row.createCell(count++);
				cellPm51.setCellStyle(my_style2);
				cellPm51.setCellValue(Double.parseDouble(blList.getMEDrd40h()));
				NAd4013 = NAd4013 + Double.parseDouble(blList.getMEDrd40h());
				
				Cell cellPm52 = row.createCell(count++);
				cellPm52.setCellStyle(my_style2);
				cellPm52.setCellValue(Double.parseDouble(blList.getMEDrr40h()));
				NAr4013 = NAr4013 + Double.parseDouble(blList.getMEDrr40h());
				
				Cell cellPm53 = row.createCell(count++);
				cellPm53.setCellStyle(my_style2);
				cellPm53.setCellValue(Double.parseDouble(blList.getMEDrusd()));
				NAo13 = NAo13 + Double.parseDouble(blList.getMEDrusd());
				
				//   TOTAL LOADING OUTLOOK
				Cell cellP54 = row.createCell(count++);
				cellP54.setCellStyle(my_style2);
				cellP54.setCellValue(Integer.parseInt(blList.getTOTLod20()));
				NA2014 = NA2014 + Integer.parseInt(blList.getTOTLod20());
				
				Cell cellP55 = row.createCell(count++);
				cellP55.setCellStyle(my_style2);
				cellP55.setCellValue(Integer.parseInt(blList.getTOTLod40h()));
				NAd4014 = NAd4014 + Integer.parseInt(blList.getTOTLod40h());

				Cell cellP56 = row.createCell(count++);
				cellP56.setCellStyle(my_style2);
				cellP56.setCellValue(Integer.parseInt(blList.getTOTLor40h()));
				NAr4014 = NAr4014 + Integer.parseInt(blList.getTOTLor40h());

				Cell cellP57 = row.createCell(count++);
				cellP57.setCellStyle(my_style2);
				cellP57.setCellValue(Integer.parseInt(blList.getTOTLotues()));
				NAo14 = NAo14 + Integer.parseInt(blList.getTOTLotues());
                
			    //   TOTAL LOADING REVENUE(USD)
				
				Cell cellP58 = row.createCell(count++);
				cellP58.setCellStyle(my_style2);
				cellP58.setCellValue(Double.parseDouble(blList.getTOTLrd20()));
				NA2015 = NA2015 + Double.parseDouble(blList.getTOTLrd20());

				Cell cellP59 = row.createCell(count++);
				cellP59.setCellStyle(my_style2);
				cellP59.setCellValue(Double.parseDouble(blList.getTOTLrd40h()));
				NAd4015 = NAd4015 + Double.parseDouble(blList.getTOTLrd40h());
				
				Cell cellP60 = row.createCell(count++);
				cellP60.setCellStyle(my_style2);
				cellP60.setCellValue(Double.parseDouble(blList.getTOTLrr40h()));
				NAr4015 = NAr4015 + Double.parseDouble(blList.getTOTLrr40h());
				
				Cell cellP61 = row.createCell(count++);
				cellP61.setCellStyle(my_style2);
				cellP61.setCellValue(Double.parseDouble(blList.getTOTLrusd()));
				NAo15 = NAo15 + Double.parseDouble(blList.getTOTLrusd());
				
			}
			
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);
            excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
			
			int count = 2;
			
			Cell cellP1 = row.createCell(0);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue("TOTAL");
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA20);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd40);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr40);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA201);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd401);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr401);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo1);
			
			//// SOUTH EAST ASIA OUTLOOK 1
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA202);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd402);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr402);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo2);
			
		//// SOUTH EAST ASIA OUTLOOK 2
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA203);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd403);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr403);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo3);
			
		//// SOUTH ASIA  REVENUE(USD) 1
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA204);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd404);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr404);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo4);
			
		//// SOUTH ASIA  REVENUE(USD) 2
			
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA205);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd405);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr405);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo5);
					
					//   MIDDLE EAST OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA206);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd406);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr406);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo6);
					
				//   MIDDLE EAST OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA207);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd407);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr407);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo7);	
					
					// REDSEA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA208);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd408);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr408);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo8);
					
				/// REDSEA OUTLOOK  2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA209);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd409);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr409);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo9);		
					
					
					/// EAST AFRICA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4010);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo10);
					
					/// EAST AFRICA OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4011);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo11);	
					
					/// MEDITERRANEAN OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4012);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo12);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4013);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo13);	
					
					
				//   TOTAL LOADING OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4014);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo14);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4015);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo15);	

			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Override
	public TerritorySalesResultBean uploadFile(MultipartFile file,String fromDate,String toDate) {
		
		List<String> errorList = new ArrayList<>();
		TerritorySalesResultBean memberCreationResultBean = new TerritorySalesResultBean();
		List<TerritoryRevenueBean> membersList = new ArrayList<TerritoryRevenueBean>();
		
		TerritoryRevenueBean bean = new TerritoryRevenueBean();

		UserDetail userDtl = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<String> chargeList = new ArrayList<>();
		List<String> podlist = new ArrayList<>();
		List<String> D40chargeList = new ArrayList<>();
		List<String> R20chargeList = new ArrayList<>();
		List<BasicResultBean> errorListAll = new ArrayList<BasicResultBean>();
		boolean isSuccess = false;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		Workbook workbook = null;
	
		int i = 0;
		int sheetCount = 0;
		boolean errorFlag = false;
		String pol ="";
		String polfinal ="";
		 Integer polcounctcheck=0;
		 
		 String error = "";
		 
		 Integer salesPersonPolcount =0;
		 
		 
		try {
		org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
		org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
		
		//XSSFSheet sheet1= null,sheet2 = null,sheet3= null,sheet4= null,sheet5= null,sheet6= null,sheet7= null;
		Sheet sheet = null;
		if (fileName.endsWith("xls")|| fileName.endsWith("XLS")) {
		workbook = new HSSFWorkbook(file.getInputStream());
		HSSFSheet sheet1 = (HSSFSheet) workbook.getSheetAt(0);
		rowIterator = sheet1.rowIterator();
		HSSFSheet sheet2 = (HSSFSheet) workbook.getSheetAt(1);
		rowIterator = sheet2.rowIterator();
		HSSFSheet sheet3 = (HSSFSheet) workbook.getSheetAt(2);
		rowIterator = sheet3.rowIterator();
		HSSFSheet sheet4 = (HSSFSheet) workbook.getSheetAt(3);
		rowIterator = sheet4.rowIterator();
		HSSFSheet sheet5 = (HSSFSheet) workbook.getSheetAt(4);
		rowIterator = sheet5.rowIterator();
		HSSFSheet sheet6 = (HSSFSheet) workbook.getSheetAt(5);
		rowIterator = sheet6.rowIterator();
		HSSFSheet  sheet7 = (HSSFSheet) workbook.getSheetAt(6);
		rowIterator = sheet7.rowIterator();
		
		/// ***** UPLOAD STARTS ******///
		

		
		DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

		//System.out.println("Territory Revenue uploading process Started .................." + dateTimeFormat.format(new Date()));
		TerritoryRevenueBean memberCreationBean1=null;
			ArrayList<Integer> monthsList = new ArrayList();
			int k=1;
			///XSSFSheet sheet1 = (XSSFSheet) workbook.getSheetAt(0);
			rowIterator = sheet1.rowIterator();
			int rowCnt=0;	
		while (rowIterator.hasNext()) {
			monthsList = new ArrayList();
		
		Row row = rowIterator.next();
		Cell code = row.getCell(0);

		
		rowCnt += 1;
		
		if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
		if (rowCnt  >= 2) {
			 error = "";
			
			  pol = row.getCell(2)+"";
			  polfinal = row.getCell(2)+"";
			  
			  salesPersonPolcount = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_SALESPERSON_LOCATION, new Object[] {userDtl.getUserId(),pol}, Integer.class);
			  polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
		
			if(salesPersonPolcount == 0 && (!userDtl.getUserId().equalsIgnoreCase("SFS0021") && !userDtl.getUserId().equalsIgnoreCase("SFS0001") && !userDtl.getUserId().equalsIgnoreCase("SFS0632"))) {  
				
				
					
					BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("The Origin/POL provided in the excel uploaded ('" + pol +"') does not match with your location.");
					errorbean.setExcelRowNo(rowCnt);
					errorbean.setExcelSheetName("Sheet 1: NA ");
					
					errorListAll.add(errorbean);
				
				
			} else  if(polcounctcheck==0) {
				 
				 BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("NOT A VALID POL!!");
					errorbean.setExcelRowNo(rowCnt);
					errorbean.setExcelSheetName("Sheet 1: NA ");
				    errorListAll.add(errorbean);
			 }
			 
			 
		//	 Integer count =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT, new Object[] {pol}, Integer.class);
			 //commented to check file upload issue 24/2
//			 if(count>0) {
//				BasicResultBean errorbean = new BasicResultBean();
//				errorbean.setFalg(true);
//				errorbean.setExcelError("Already Upload the file for this pol");
//			    errorListAll.add(errorbean);	 
//			 }
			 
			 else {
			 
			TerritoryRevenueBean memberCreationBean = new TerritoryRevenueBean();
			   Cell region = row.getCell(0);
				if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
					
					//error = error + "\n" + "Row" + rowCnt + " Origin Region  should not be empty.";
					BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError(" Origin Region  should not be empty.");
					errorbean.setExcelRowNo(rowCnt);
					errorbean.setExcelSheetName("Sheet 1: NA ");
					
					errorListAll.add(errorbean);
					
				} else {	    	  
				    			memberCreationBean.setOrgRegion(region.getStringCellValue());
						}
				
				 Cell country = row.getCell(1);
					if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error = error + "\n" + "Row" + rowCnt + " Origin Country  should not be empty.";
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Country  should not be empty.");
						errorbean.setExcelRowNo(rowCnt);
						errorbean.setExcelSheetName("Sheet 1: NA ");
						
						errorListAll.add(errorbean);
						
					} else {
					   memberCreationBean.setOrgCountry(country.getStringCellValue());

					}
											
							 Cell a3 = row.getCell(2);
								if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
									//error = error + "\n" + "Row" + rowCnt + " POL  should not be empty.";
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" POL  should not be empty.");
									errorbean.setExcelRowNo(rowCnt);
									errorbean.setExcelSheetName("Sheet 1: NA ");
								
									errorListAll.add(errorbean);
									
								} else {
									
								   memberCreationBean.setPol(a3.getStringCellValue());

								}
								 Cell a4 = row.getCell(3);
									if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error = error + "\n" + "Row" + rowCnt + " POD  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POD  should not be empty.");
										errorbean.setExcelRowNo(rowCnt);
										errorbean.setExcelSheetName("Sheet 1: NA ");
										
										errorListAll.add(errorbean);
									} else {

									   memberCreationBean.setPod(a4.getStringCellValue());

									} 
									
									Cell a5 = row.getCell(4);
									if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error = error + "\n" + " Sheet 1: NA - " + "Row" + rowCnt + " OF D20  should  be NumerIC.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D20  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt);
										errorbean.setExcelSheetName("Sheet 1: NA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean.setOfd20(a5.getNumericCellValue());
									}
									
									Cell a6 = row.getCell(5);
									if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error = error + "\n" + " Sheet 1: NA - " + "Row" + rowCnt + " OF D40  should  be Numeric.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt);
										errorbean.setExcelSheetName("Sheet 1: NA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean.setOfd40(a6.getNumericCellValue());
									}
									
									Cell a7 = row.getCell(6);
									if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error = error + "\n" + " Sheet 1: NA - " + "Row" + rowCnt + " OF R40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF R40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt);
										errorbean.setExcelSheetName("Sheet 1: NA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean.setOfr40(a7.getNumericCellValue());
									}
									
								
					//Origin Region		
					if(memberCreationBean.getOrgRegion().contains("Far East")) {
						memberCreationBean.setOrgRegion("FA");
					}else if(memberCreationBean.getOrgRegion().contains("Red Sea")) {
						memberCreationBean.setOrgRegion("RS");
					}else if (memberCreationBean.getOrgRegion().contains("Middle East")) {
						memberCreationBean.setOrgRegion("ME");
						
						
					}else if(memberCreationBean.getOrgRegion().contains("South East Asia")){
						memberCreationBean.setOrgRegion("SEA");
					}else if(memberCreationBean.getOrgRegion().contains("South Asia")) {
						memberCreationBean.setOrgRegion("SA");
					}else if(memberCreationBean.getOrgRegion().contains("East Africa")) {
						memberCreationBean.setOrgRegion("EA");
					}else if(memberCreationBean.getOrgRegion().contains("Mediterranean")) {
			             memberCreationBean.setOrgRegion("MED");
		            }
					
					
				   
				memberCreationBean.setDestRegion("FA");
				membersList.add(memberCreationBean);
				
		/*if (!error.equalsIgnoreCase("")) {
			
		}*/
		}
		
		}
		}
		}

		if(errorListAll.size()>0) {
			isSuccess= false;
			errorFlag = false;

			List<String> answer = new ArrayList<>();

		/*	for (String str : errorList)
			for (String s : str.split("\n"))
			{
				if(!s.isEmpty())
				{
					answer.add(s);	
				}
				
			}*/

			memberCreationResultBean.setSuccess(false);
			//memberCreationResultBean.setErrorList(answer);
			memberCreationResultBean.setErrorListall(errorListAll);;
			

		}else {
			bean.setLocalDtl(membersList);
			bean.setFromDate(fromDate);
			bean.setToDate(toDate);
			//bean.setMonthslist(rows1);
			
			
			
			bean=TerritorySalesDAO.insertRev1(bean);
		isSuccess= true;
		}
	
//Second sheet start//
		
		
		String error10 = "";
	 	int no10=0;	 	
	
		//System.out.println("Sheet 2 ------ -");

		TerritoryRevenueBean memberCreationBean10=null;
			ArrayList<Integer> monthsList10 = new ArrayList();
			membersList = new ArrayList<TerritoryRevenueBean>();
			int k8=1;
			
			rowIterator = sheet2.rowIterator();
			int rowCnt99=0;	
		while (rowIterator.hasNext()) {
			monthsList10 = new ArrayList();
		
		Row row10 = rowIterator.next();
		Cell code = row10.getCell(0);
		
		rowCnt99 += 1;
		
		if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
		if (rowCnt99  >= 2) {
			
			error10 = "";
			
			
			pol = row10.getCell(2)+"";
			 
			 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
			 
			 if(polcounctcheck==0) {
				 
				 BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("NOT A VALID POL!!");
					errorbean.setExcelRowNo(rowCnt99);
					errorbean.setExcelSheetName("Sheet 2: SEA ");
				    errorListAll.add(errorbean);
			 }
			else{
				
				if(pol.equalsIgnoreCase(polfinal)) {
					
				
			 memberCreationBean10 = new TerritoryRevenueBean();
			
			 Cell region = row10.getCell(0);
				if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
					//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Region  should not be empty.";
					
				    BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError(" Origin Region  should not be empty.");
					errorbean.setExcelRowNo(rowCnt99);
					errorbean.setExcelSheetName("Sheet 2: SEA ");
					
					errorListAll.add(errorbean);
					
				} else {	    	  
					memberCreationBean10.setOrgRegion(region.getStringCellValue());
						}
				
				 Cell country = row10.getCell(1);
					if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Country  should not be empty.";
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Country  should not be empty.");
						errorbean.setExcelRowNo(rowCnt99);
						errorbean.setExcelSheetName("Sheet 2: SEA ");
						
						errorListAll.add(errorbean);
					} else {
						memberCreationBean10.setOrgCountry(country.getStringCellValue());

					}
					
							 Cell a3 = row10.getCell(2);
								if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
									//error10 = error10 + "\n" + "Row" + rowCnt99 + " POL  should not be empty.";
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" POL should not be empty.");
									errorbean.setExcelRowNo(rowCnt99);
									errorbean.setExcelSheetName("Sheet 2: SEA ");
									
									errorListAll.add(errorbean);
								} else {
									memberCreationBean10.setPol(a3.getStringCellValue());

								}
								 Cell a4 = row10.getCell(3);
									if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error10 = error10 + "\n" + "Row" + rowCnt99 + " POD  should not be empty.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POD should not be empty.");
										errorbean.setExcelRowNo(rowCnt99);
										errorbean.setExcelSheetName("Sheet 2: SEA ");
										
										errorListAll.add(errorbean);
									} else {
//										String custCode=DepotDespatchDAO.getCustCode(customerCode.getStringCellValue());
										memberCreationBean10.setPod(a4.getStringCellValue());

									} 
									//of charges
									Cell a5 = row10.getCell(4);
									if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D20  should  be Numeric.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError("OF D20  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt99);
										errorbean.setExcelSheetName("Sheet 2: SEA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean10.setOfd20(a5.getNumericCellValue());
									}
									
									Cell a6 = row10.getCell(5);
									if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D40  should  be Numeric.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError("OF D40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt99);
										errorbean.setExcelSheetName("Sheet 2: SEA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean10.setOfd40(a6.getNumericCellValue());
									}
									
									Cell a7 = row10.getCell(6);
									if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF R40  should  be Numeric.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError("OF R40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt99);
										errorbean.setExcelSheetName("Sheet 2: SEA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean10.setOfr40(a7.getNumericCellValue());
									}
									
									
							
					//Origin Region		
					if(memberCreationBean10.getOrgRegion().contains("Far East")) {
						memberCreationBean10.setOrgRegion("FA");
					}else if(memberCreationBean10.getOrgRegion().contains("Red Sea")) {
						memberCreationBean10.setOrgRegion("RS");
					}else if (memberCreationBean10.getOrgRegion().contains("Middle East")) {
						memberCreationBean10.setOrgRegion("ME");
						
						
					}else if(memberCreationBean10.getOrgRegion().contains("South East Asia")){
						memberCreationBean10.setOrgRegion("SEA");
					}else if(memberCreationBean10.getOrgRegion().contains("South Asia")) {
						memberCreationBean10.setOrgRegion("SA");
					}else if(memberCreationBean10.getOrgRegion().contains("East Africa")) {
						memberCreationBean10.setOrgRegion("EA");
					}else if(memberCreationBean10.getOrgRegion().contains("Mediterranean")) {
			             memberCreationBean10.setOrgRegion("MED");
		            }
					
				memberCreationBean10.setDestRegion("SEA");	
				membersList.add(memberCreationBean10);
			
		/*if (!error10.equalsIgnoreCase("")) {
		errorList.add(error10);
		}
		*/
		}else {
					
			
			 BasicResultBean errorbean = new BasicResultBean();
				errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
				errorbean.setExcelRowNo(rowCnt99);
				errorbean.setExcelSheetName("Sheet 2: SEA ");
			    errorListAll.add(errorbean);
		}
		 }
		}
		}
		}


		
		if(errorListAll.size()>0) {
			isSuccess= false;
			errorFlag = false;

			List<String> answer = new ArrayList<>();

			/*for (String str : errorList)
			for (String s : str.split("\n"))
			{
				if(!s.isEmpty())
				{
					answer.add(s);	
				}
				
			}*/

			memberCreationResultBean.setSuccess(false);
			memberCreationResultBean.setErrorListall(errorListAll);

		}else {
			bean.setLocalDtl(membersList);
			bean.setFromDate(fromDate);
			bean.setToDate(toDate);
			bean=TerritorySalesDAO.insertRev2(bean);
		isSuccess= true;
		}

		
//Second sheet end//
		
		
//Third sheet start//		
		

		String error8 = "";
	 	int no8=0;
	
		//System.out.println("Sheet 3 --------");

			TerritoryRevenueBean memberCreationBean8=null;
			ArrayList<Integer> monthsList8 = new ArrayList();
			membersList = new ArrayList<TerritoryRevenueBean>();
			int k11=1;
			rowIterator = sheet3.rowIterator();
			int rowCnt98=0;	
		while (rowIterator.hasNext()) {
			monthsList8 = new ArrayList();
		
		Row row8 = rowIterator.next();
		
		Cell code = row8.getCell(0);
		
		
		rowCnt98 += 1;
		if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
		if (rowCnt98  >= 2) {
			error8 = "";
			
			pol = row8.getCell(2)+"";
			 
			 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
			 
			 if(polcounctcheck==0) {
				 
				 BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("NOT A VALID POL!!");
					errorbean.setExcelRowNo(rowCnt98);
					errorbean.setExcelSheetName("Sheet 3: SA ");
				    errorListAll.add(errorbean);
			 }
			 else {
				 if(pol.equalsIgnoreCase(polfinal)) {
			
			 memberCreationBean8 = new TerritoryRevenueBean();
			
			 Cell region = row8.getCell(0);
				if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
					//error8 = error8 + "\n" + "Row" + rowCnt98 + " Origin Region  should not be empty.";
					
					BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError(" Origin Region  should not be empty.");
					errorbean.setExcelRowNo(rowCnt98);
					errorbean.setExcelSheetName("Sheet 3: SA ");
					
					errorListAll.add(errorbean);
					
				} else {	    	  
					memberCreationBean8.setOrgRegion(region.getStringCellValue());
						}
				
				 Cell country = row8.getCell(1);
					if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error8 = error8 + "\n" + "Row" + rowCnt98 + " Origin Country  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Country  should not be empty.");
						errorbean.setExcelRowNo(rowCnt98);
						errorbean.setExcelSheetName("Sheet 3: SA ");
						
						errorListAll.add(errorbean);
					} else {
						memberCreationBean8.setOrgCountry(country.getStringCellValue());

					}
					
							 Cell a3 = row8.getCell(2);
								if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
									//error8 = error8 + "\n" + "Row" + rowCnt98 + " POL  should not be empty.";
									
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" POL  should not be empty.");
									errorbean.setExcelRowNo(rowCnt98);
									errorbean.setExcelSheetName("Sheet 3: SA ");
									
									errorListAll.add(errorbean);
									
								} else {
									memberCreationBean8.setPol(a3.getStringCellValue());

								}
								 Cell a4 = row8.getCell(3);
									if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error8 = error8 + "\n" + "Row" + rowCnt98 + " POD  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POD  should not be empty.");
										errorbean.setExcelRowNo(rowCnt98);
										errorbean.setExcelSheetName("Sheet 3: SA ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean8.setPod(a4.getStringCellValue());

									} 
									//of charges
									Cell a5 = row8.getCell(4);
									if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error8 = error8 + "\n" + " Sheet 3: SA - " + "Row" + rowCnt98 + " OF D20  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D20  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt98);
										errorbean.setExcelSheetName("Sheet 3: SA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean8.setOfd20(a5.getNumericCellValue());
									}
									
									Cell a6 = row8.getCell(5);
									if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error8 = error8 + "\n" + " Sheet 3: SA - " + "Row" + rowCnt98 + " OF D40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt98);
										errorbean.setExcelSheetName("Sheet 3: SA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean8.setOfd40(a6.getNumericCellValue());
									}
									
									Cell a7 = row8.getCell(6);
									if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error8 = error8 + "\n" + " Sheet 3: SA - " + "Row" + rowCnt98 + " OF R40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF R40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt98);
										errorbean.setExcelSheetName("Sheet 3: SA ");
										
										errorListAll.add(errorbean);
										
									}else {
										memberCreationBean8.setOfr40(a7.getNumericCellValue());
									}
									
									
							
					//Origin Region		
					if(memberCreationBean8.getOrgRegion().contains("Far East")) {
						memberCreationBean8.setOrgRegion("FA");
					}else if(memberCreationBean8.getOrgRegion().contains("Red Sea")) {
						memberCreationBean8.setOrgRegion("RS");
					}else if (memberCreationBean8.getOrgRegion().contains("Middle East")) {
						memberCreationBean8.setOrgRegion("ME");
						
						
					}else if(memberCreationBean8.getOrgRegion().contains("South East Asia")){
						memberCreationBean8.setOrgRegion("SEA");
					}else if(memberCreationBean8.getOrgRegion().contains("South Asia")) {
						memberCreationBean8.setOrgRegion("SA");
					}else if(memberCreationBean8.getOrgRegion().contains("East Africa")) {
						memberCreationBean8.setOrgRegion("EA");
					}else if(memberCreationBean8.getOrgRegion().contains("Mediterranean")) {
			             memberCreationBean8.setOrgRegion("MED");
		            }
					
					memberCreationBean8.setDestRegion("SA");	
				membersList.add(memberCreationBean8);
				

		/*if (!error8.equalsIgnoreCase("")) {
		errorList.add(error8);
		}*/
		}else {
			
			BasicResultBean errorbean = new BasicResultBean();
			errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
			errorbean.setExcelRowNo(rowCnt98);
			errorbean.setExcelSheetName("Sheet 3: SA ");
		    errorListAll.add(errorbean);
		}
			 }
		}
		}
		}

		if(errorListAll.size()>0) {
			isSuccess= false;
			errorFlag = false;

			List<String> answer = new ArrayList<>();

			/*for (String str : errorList)
			for (String s : str.split("\n"))
			{
				if(!s.isEmpty())
				{
					answer.add(s);	
				}
				
			}*/

			memberCreationResultBean.setSuccess(false);
			memberCreationResultBean.setErrorListall(errorListAll);

		}else {
			bean.setLocalDtl(membersList);
			bean.setFromDate(fromDate);
			bean.setToDate(toDate);
			//bean.setMonthslist(rows1);
			
			
			bean=TerritorySalesDAO.insertRev3(bean);
		isSuccess= true;
		}

		
		
		
//Third sheet end//
		
		

//Fourth sheet start//
		

		String error3 = "";
	 	int no3=0;
	 	
	
	 	//System.out.println("Sheet 4------------");
			TerritoryRevenueBean memberCreationBean3=null;
			ArrayList<Integer> monthsList3 = new ArrayList();
			membersList = new ArrayList<TerritoryRevenueBean>();
			int k3=1;
			//sheet4 = (XSSFSheet) workbook.getSheetAt(no);
			rowIterator = sheet4.rowIterator();
			int rowCnt4=0;	
		while (rowIterator.hasNext()) {
			monthsList3 = new ArrayList();
		
		Row row3 = rowIterator.next();
		
		Cell code = row3.getCell(0);
		
		rowCnt4 += 1;
		if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
		if (rowCnt4  >= 2) {
			
			error3 = "";
			
			pol = row3.getCell(2)+"";
			 
			 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
			 
			 if(polcounctcheck==0) {
				 
				 BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("NOT A VALID POL!!");
					errorbean.setExcelRowNo(rowCnt4);
					errorbean.setExcelSheetName("Sheet 4: ME ");
				    errorListAll.add(errorbean);
			 }
			 else {
				
				 if(pol.equalsIgnoreCase(polfinal)) {
			
			memberCreationBean3 = new TerritoryRevenueBean();
			 Cell region = row3.getCell(0);
				if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
					//error3 = error3 + "\n" + "Row" + rowCnt + " Origin Region  should not be empty.";
					
					BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError(" Origin Region  should not be empty.");
					errorbean.setExcelRowNo(rowCnt4);
					errorbean.setExcelSheetName("Sheet 4: ME ");
					
					errorListAll.add(errorbean);
				} else {	    	  
					memberCreationBean3.setOrgRegion(region.getStringCellValue());
						}
				
				 Cell country = row3.getCell(1);
					if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
						///error3 = error3 + "\n" + "Row" + rowCnt4 + " Origin Country  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Country  should not be empty.");
						errorbean.setExcelRowNo(rowCnt4);
						errorbean.setExcelSheetName("Sheet 4: ME ");
						
						errorListAll.add(errorbean);
					} else {
						memberCreationBean3.setOrgCountry(country.getStringCellValue());

					}
					
							 Cell a3 = row3.getCell(2);
								if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
									//error3 = error3 + "\n" + "Row" + rowCnt4 + " POL  should not be empty.";
									
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" POL  should not be empty.");
									errorbean.setExcelRowNo(rowCnt4);
									errorbean.setExcelSheetName("Sheet 4: ME ");
									
									errorListAll.add(errorbean);
								} else {
									memberCreationBean3.setPol(a3.getStringCellValue());

								}
								 Cell a4 = row3.getCell(3);
									if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error3 = error3 + "\n" + "Row" + rowCnt4 + " POD  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POD  should not be empty.");
										errorbean.setExcelRowNo(rowCnt4);
										errorbean.setExcelSheetName("Sheet 4: ME ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean3.setPod(a4.getStringCellValue());

									} 
									//of charges
									Cell a5 = row3.getCell(4);
									if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error3 = error3 + "\n" + " Sheet 4: ME - " + "Row" + rowCnt4 + " OF D20  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D20  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt4);
										errorbean.setExcelSheetName("Sheet 4: ME ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean3.setOfd20(a5.getNumericCellValue());
									}
									
									Cell a6 = row3.getCell(5);
									if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error3 = error3 + "\n" + " Sheet 4: ME - " + "Row" + rowCnt4 + " OF D40  should  be Numeric.";
										
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt4);
										errorbean.setExcelSheetName("Sheet 4: ME ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean3.setOfd40(a6.getNumericCellValue());
									}
									
									Cell a7 = row3.getCell(6);
									if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
									//.a3error3 = error3 + "\n" + " Sheet 4: ME - " + "Row" + rowCnt4 + " OF R40  should  be Numeric.";
										
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF R40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt4);
										errorbean.setExcelSheetName("Sheet 4: ME ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean3.setOfr40(a7.getNumericCellValue());
									}
									
									
							
					//Origin Region		
					if(memberCreationBean3.getOrgRegion().contains("Far East")) {
						memberCreationBean3.setOrgRegion("FA");
					}else if(memberCreationBean3.getOrgRegion().contains("Red Sea")) {
						memberCreationBean3.setOrgRegion("RS");
					}else if (memberCreationBean3.getOrgRegion().contains("Middle East")) {
						memberCreationBean3.setOrgRegion("ME");
						
						
					}else if(memberCreationBean3.getOrgRegion().contains("South East Asia")){
						memberCreationBean3.setOrgRegion("SEA");
					}else if(memberCreationBean3.getOrgRegion().contains("South Asia")) {
						memberCreationBean3.setOrgRegion("SA");
					}else if(memberCreationBean3.getOrgRegion().contains("East Africa")) {
						memberCreationBean3.setOrgRegion("EA");
					}else if(memberCreationBean3.getOrgRegion().contains("Mediterranean")) {
                       memberCreationBean3.setOrgRegion("MED");
                    }
					
					memberCreationBean3.setDestRegion("ME");	
					membersList.add(memberCreationBean3);
				
			
	/*		
		if (!error3.equalsIgnoreCase("")) {
		errorList.add(error3);
		}
		*/
		}else {
			
			 BasicResultBean errorbean = new BasicResultBean();
				errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
				errorbean.setExcelRowNo(rowCnt4);
				errorbean.setExcelSheetName("Sheet 4: ME ");
			    errorListAll.add(errorbean);
					 
				 }
		}
		}
		}
		}
		
		
		
		if(errorListAll.size()>0) {
			isSuccess= false;
			errorFlag = false;

			List<String> answer = new ArrayList<>();

			/*for (String str : errorList)
			for (String s : str.split("\n"))
			{
				if(!s.isEmpty())
				{
					answer.add(s);	
				}
				
			}*/

			memberCreationResultBean.setSuccess(false);
			memberCreationResultBean.setErrorListall(errorListAll);

		}else {
			bean.setLocalDtl(membersList);
			bean.setFromDate(fromDate);
			bean.setToDate(toDate);
			bean=TerritorySalesDAO.insertRev4(bean);
		isSuccess= true;
		}

			
		
//Fourth sheet end//
		
//Fifth sheet start//
		
		
		String error4 = "";
	 	int no4=0;	 	
	
		//System.out.println("Sheet 5 ------");

			TerritoryRevenueBean memberCreationBean4=null;
			ArrayList<Integer> monthsList4 = new ArrayList();
			membersList = new ArrayList<TerritoryRevenueBean>();
			int k4=1;
			
			rowIterator = sheet5.rowIterator();
			int rowCnt5=0;	
		while (rowIterator.hasNext()) {
			monthsList4 = new ArrayList();
		
		Row row4 = rowIterator.next();
		Cell code = row4.getCell(0);
        
		rowCnt5 += 1;
		if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
		if (rowCnt5  >= 2) {
			
			error4 = "";
			
			pol = row4.getCell(2)+"";
			 
			 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
			 
			 if(polcounctcheck==0) {
				 
				 BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("NOT A VALID POL!!");
					errorbean.setExcelRowNo(rowCnt5);
					errorbean.setExcelSheetName("Sheet 5: RS ");
				    errorListAll.add(errorbean);
			 }
			 else {
				 
				 if(pol.equalsIgnoreCase(polfinal)) {
	
			memberCreationBean4 = new TerritoryRevenueBean();
			 Cell region = row4.getCell(0);
				if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
					//error4 = error4 + "\n" + "Row" + rowCnt5 + " Origin Region  should not be empty.";
					
					
					BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError(" Origin Region  should not be empty.");
					errorbean.setExcelRowNo(rowCnt5);
					errorbean.setExcelSheetName("Sheet 5: RS ");
					
					errorListAll.add(errorbean);
					
				} else {	    	  
					memberCreationBean4.setOrgRegion(region.getStringCellValue());
						}
				
				 Cell country = row4.getCell(1);
					if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error4 = error4 + "\n" + "Row" + rowCnt5 + " Origin Country  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Country  should not be empty.");
						errorbean.setExcelRowNo(rowCnt5);
						errorbean.setExcelSheetName("Sheet 5: RS ");
						
						errorListAll.add(errorbean);
						
					} else {
						memberCreationBean4.setOrgCountry(country.getStringCellValue());

					}
					
							 Cell a3 = row4.getCell(2);
								if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
									//error4 = error4 + "\n" + "Row" + rowCnt5 + " POL  should not be empty.";
									
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" POL  should not be empty.");
									errorbean.setExcelRowNo(rowCnt5);
									errorbean.setExcelSheetName("Sheet 5: RS ");
									
									errorListAll.add(errorbean);
								} else {
									memberCreationBean4.setPol(a3.getStringCellValue());

								}
								 Cell a4 = row4.getCell(3);
									if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error4 = error4 + "\n" + "Row" + rowCnt5 + " POD  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POD  should not be empty.");
										errorbean.setExcelRowNo(rowCnt5);
										errorbean.setExcelSheetName("Sheet 5: RS ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean4.setPod(a4.getStringCellValue());

									} 
									//of charges
									Cell a5 = row4.getCell(4);
									if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error4 = error4 + "\n" + " Sheet 5: RS - " + "Row" + rowCnt5 + " OF D20  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D20  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt5);
										errorbean.setExcelSheetName("Sheet 5: RS ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean4.setOfd20(a5.getNumericCellValue());
									}
									
									Cell a6 = row4.getCell(5);
									if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error4 = error4 + "\n" + " Sheet 5: RS - " + "Row" + rowCnt5 + " OF D40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF D40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt5);
										errorbean.setExcelSheetName("Sheet 5: RS ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean4.setOfd40(a6.getNumericCellValue());
									}
									
									Cell a7 = row4.getCell(6);
									if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error4 = error4 + "\n" + " Sheet 5: RS - " + "Row" + rowCnt5 + " OF R40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" OF R40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt5);
										errorbean.setExcelSheetName("Sheet 5: RS ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean4.setOfr40(a7.getNumericCellValue());
									}
									
									
					//Origin Region		
					if(memberCreationBean4.getOrgRegion().contains("Far East")) {
						memberCreationBean4.setOrgRegion("FA");
					}else if(memberCreationBean4.getOrgRegion().contains("Red Sea")) {
						memberCreationBean4.setOrgRegion("RS");
					}else if (memberCreationBean4.getOrgRegion().contains("Middle East")) {
						memberCreationBean4.setOrgRegion("ME");
						
						
					}else if(memberCreationBean4.getOrgRegion().contains("South East Asia")){
						memberCreationBean4.setOrgRegion("SEA");
					}else if(memberCreationBean4.getOrgRegion().contains("South Asia")) {
						memberCreationBean4.setOrgRegion("SA");
					}else if(memberCreationBean4.getOrgRegion().contains("East Africa")) {
						memberCreationBean4.setOrgRegion("EA");
					}else if(memberCreationBean4.getOrgRegion().contains("Mediterranean")) {
                         memberCreationBean4.setOrgRegion("MED");
                    }
					
					memberCreationBean4.setDestRegion("RS");	
					membersList.add(memberCreationBean4);
				
			
			
		/*if (!error4.equalsIgnoreCase("")) {
		errorList.add(error4);
		}	
			*/
					
				 }else {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
						errorbean.setExcelRowNo(rowCnt5);
						errorbean.setExcelSheetName("Sheet 5: RS ");
					    errorListAll.add(errorbean);
				 }
		}
		}
		}
		}
		
		if(errorListAll.size()>0) {
			isSuccess= false;
			errorFlag = false;

			List<String> answer = new ArrayList<>();

			/*for (String str : errorList)
			for (String s : str.split("\n"))
			{
				if(!s.isEmpty())
				{
					answer.add(s);	
				}
				
			}*/

			memberCreationResultBean.setSuccess(false);
			memberCreationResultBean.setErrorListall(errorListAll);

		}else {
			bean.setLocalDtl(membersList);
			bean.setFromDate(fromDate);
			bean.setToDate(toDate);
			bean=TerritorySalesDAO.insertRev5(bean);
		isSuccess= true;
		}

			
		
//Fifth sheet end//	
		
		

//Sixth sheet start//
	
		String error5 = "";
	 	int no5=0;
	 	
		//System.out.println("Sheet 6 ----------");

			TerritoryRevenueBean memberCreationBean5=null;
			ArrayList<Integer> monthsList6 = new ArrayList();
			membersList = new ArrayList<TerritoryRevenueBean>();
			int k6=1;
			//sheet6 = (XSSFSheet) workbook.getSheetAt(no);
			rowIterator = sheet6.rowIterator();
			int rowCnt6=0;	
		while (rowIterator.hasNext()) {
			monthsList6 = new ArrayList();
		
		Row row5 = rowIterator.next();
		Cell code = row5.getCell(0);


		rowCnt6 += 1;
		if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
		if (rowCnt6  >= 2) {
			error5 = "";
			
			pol = row5.getCell(2)+"";
			 
			 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
			 
			 if(polcounctcheck==0) {
				 
				 BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError("NOT A VALID POL!!");
					errorbean.setExcelRowNo(rowCnt6);
					errorbean.setExcelSheetName("Sheet 6: EA ");
				    errorListAll.add(errorbean);
			 }
			 else {
				 
				 if(pol.equalsIgnoreCase(polfinal)) {
			
			memberCreationBean5 = new TerritoryRevenueBean();
			 Cell region = row5.getCell(0);
				if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
					//error5 = error5 + "\n" + "Row" + rowCnt6 + " Origin Region  should not be empty.";
					
					BasicResultBean errorbean = new BasicResultBean();
					errorbean.setExcelError(" Origin Region  should not be empty.");
					errorbean.setExcelRowNo(rowCnt6);
					errorbean.setExcelSheetName("Sheet 6: EA ");
					
					errorListAll.add(errorbean);
					
				} else {	    	  
					memberCreationBean5.setOrgRegion(region.getStringCellValue());
						}
				
				 Cell country = row5.getCell(1);
					if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error5 = error5 + "\n" + "Row" + rowCnt6 + " Origin Country  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Country  should not be empty.");
						errorbean.setExcelRowNo(rowCnt6);
						errorbean.setExcelSheetName("Sheet 6: EA ");
						
						errorListAll.add(errorbean);
					} else {
						memberCreationBean5.setOrgCountry(country.getStringCellValue());

					}
					
							 Cell a3 = row5.getCell(2);
								if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
									///error5 = error5 + "\n" + "Row" + rowCnt6 + " POL  should not be empty.";
									
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" POL  should not be empty.");
									errorbean.setExcelRowNo(rowCnt6);
									errorbean.setExcelSheetName("Sheet 6: EA ");
									
									errorListAll.add(errorbean);
								} else {
									memberCreationBean5.setPol(a3.getStringCellValue());

								}
								 Cell a4 = row5.getCell(3);
									if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error5 = error5 + "\n" + "Row" + rowCnt6 + " POD  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POD  should not be empty.");
										errorbean.setExcelRowNo(rowCnt6);
										errorbean.setExcelSheetName("Sheet 6: EA ");
										
										errorListAll.add(errorbean);
										
									} else {
										memberCreationBean5.setPod(a4.getStringCellValue());

									} 
									//of charges
									Cell a5 = row5.getCell(4);
									if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error5 = error5 + "\n" + " Sheet 6: EA - " + "Row" + rowCnt6 + " OF D20  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError("  OF D20  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt6);
										errorbean.setExcelSheetName("Sheet 6: EA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean5.setOfd20(a5.getNumericCellValue());
									}
									
									Cell a6 = row5.getCell(5);
									if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//error5 = error5 + "\n" + " Sheet 6: EA - " + "Row" + rowCnt6 + " OF D40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError("  OF D40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt6);
										errorbean.setExcelSheetName("Sheet 6: EA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean5.setOfd40(a6.getNumericCellValue());
									}
									
									Cell a7 = row5.getCell(6);
									if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										///error5 = error5 + "\n" + " Sheet 6: EA - " + "Row" + rowCnt6 + " OF R40  should  be Numeric.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError("  OF R40  should  be Numeric.");
										errorbean.setExcelRowNo(rowCnt6);
										errorbean.setExcelSheetName("Sheet 6: EA ");
										
										errorListAll.add(errorbean);
									}else {
										memberCreationBean5.setOfr40(a7.getNumericCellValue());
									}
									
									
							
					//Origin Region		
					if(memberCreationBean5.getOrgRegion().contains("Far East")) {
						memberCreationBean5.setOrgRegion("FA");
					}else if(memberCreationBean5.getOrgRegion().contains("Red Sea")) {
						memberCreationBean5.setOrgRegion("RS");
					}else if (memberCreationBean5.getOrgRegion().contains("Middle East")) {
						memberCreationBean5.setOrgRegion("ME");
						
						
					}else if(memberCreationBean5.getOrgRegion().contains("South East Asia")){
						memberCreationBean5.setOrgRegion("SEA");
					}else if(memberCreationBean5.getOrgRegion().contains("South Asia")) {
						memberCreationBean5.setOrgRegion("SA");
					}else if(memberCreationBean5.getOrgRegion().contains("East Africa")) {
						memberCreationBean5.setOrgRegion("EA");
					}else if(memberCreationBean5.getOrgRegion().contains("Mediterranean")) {
                          memberCreationBean5.setOrgRegion("MED");
                    }
					memberCreationBean5.setDestRegion("EA");	
					membersList.add(memberCreationBean5);
				
			
		/*if (!error5.equalsIgnoreCase("")) {
		errorList.add(error5);
		}*/
				 }
				 else {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
						errorbean.setExcelRowNo(rowCnt6);
						errorbean.setExcelSheetName("Sheet 6: EA ");
					    errorListAll.add(errorbean); 
				 }
		}			

		}
		}
		}
		
	
		if(errorListAll.size()>0) {
			isSuccess= false;
			errorFlag = false;

			List<String> answer = new ArrayList<>();

			/*for (String str : errorList)
			for (String s : str.split("\n"))
			{
				if(!s.isEmpty())
				{
					answer.add(s);	
				}
				
			}
*/
			memberCreationResultBean.setSuccess(false);
			memberCreationResultBean.setErrorListall(errorListAll);

		}else {
			bean.setLocalDtl(membersList);
			//bean.setMonthslist(rows1);
			bean.setFromDate(fromDate);
			bean.setToDate(toDate);
		
			bean=TerritorySalesDAO.insertRev6(bean);
		isSuccess= true;
		}

	
//Sixth sheet end//
		
		
    //Seventh sheet start//
		
		
				String error7 = "";
			 	int no7=0;	 	
			
				//System.out.println("Sheet 7 ------ -");

				TerritoryRevenueBean memberCreationBean7=null;
					ArrayList<Integer> monthsList7 = new ArrayList();
					membersList = new ArrayList<TerritoryRevenueBean>();
					int k7=1;
					
					rowIterator = sheet7.rowIterator();
					int rowCnt7=0;	
				while (rowIterator.hasNext()) {
					monthsList7 = new ArrayList();
				
				Row row7 = rowIterator.next();
				Cell code = row7.getCell(0);
				
				rowCnt7 += 1;
				
				if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
				if (rowCnt7  >= 2) {
					
					error7 = "";
					
					pol = row7.getCell(2)+"";
					 
					 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
					 
					 if(polcounctcheck==0) {
						 
						 BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError("NOT A VALID POL!!");
							errorbean.setExcelRowNo(rowCnt7);
							errorbean.setExcelSheetName("Sheet 7: MED ");
						    errorListAll.add(errorbean);
					 }
					 else {
						 
						 
						 if(pol.equalsIgnoreCase(polfinal)) {
			
					 memberCreationBean7 = new TerritoryRevenueBean();
					
					 Cell region = row7.getCell(0);
						if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
							//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Region  should not be empty.";
							
						    BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Region  should not be empty.");
							errorbean.setExcelRowNo(rowCnt7);
							errorbean.setExcelSheetName("Sheet 7: MED ");
							
							errorListAll.add(errorbean);
							
						} else {	    	  
							memberCreationBean7.setOrgRegion(region.getStringCellValue());
								}
						
						 Cell country = row7.getCell(1);
							if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
								//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Country  should not be empty.";
								BasicResultBean errorbean = new BasicResultBean();
								errorbean.setExcelError(" Origin Country  should not be empty.");
								errorbean.setExcelRowNo(rowCnt7);
								errorbean.setExcelSheetName("Sheet 7: MED ");
								
								errorListAll.add(errorbean);
							} else {
								memberCreationBean7.setOrgCountry(country.getStringCellValue());

							}
							
									 Cell a3 = row7.getCell(2);
										if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error10 = error10 + "\n" + "Row" + rowCnt99 + " POL  should not be empty.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POL should not be empty.");
											errorbean.setExcelRowNo(rowCnt7);
											errorbean.setExcelSheetName("Sheet 7: MED ");
											
											errorListAll.add(errorbean);
										} else {
											memberCreationBean7.setPol(a3.getStringCellValue());

										}
										 Cell a4 = row7.getCell(3);
											if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
												//error10 = error10 + "\n" + "Row" + rowCnt99 + " POD  should not be empty.";
												BasicResultBean errorbean = new BasicResultBean();
												errorbean.setExcelError(" POD should not be empty.");
												errorbean.setExcelRowNo(rowCnt7);
												errorbean.setExcelSheetName("Sheet 7: MED ");
												
												errorListAll.add(errorbean);
											} else {
//												String custCode=DepotDespatchDAO.getCustCode(customerCode.getStringCellValue());
												memberCreationBean7.setPod(a4.getStringCellValue());

											} 
											//of charges
											Cell a5 = row7.getCell(4);
											if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
												//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D20  should  be Numeric.";
												BasicResultBean errorbean = new BasicResultBean();
												errorbean.setExcelError("OF D20  should  be Numeric.");
												errorbean.setExcelRowNo(rowCnt7);
												errorbean.setExcelSheetName("Sheet 7: MED ");
												
												errorListAll.add(errorbean);
											}else {
												memberCreationBean7.setOfd20(a5.getNumericCellValue());
											}
											
											Cell a6 = row7.getCell(5);
											if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
												//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D40  should  be Numeric.";
												BasicResultBean errorbean = new BasicResultBean();
												errorbean.setExcelError("OF D40  should  be Numeric.");
												errorbean.setExcelRowNo(rowCnt7);
												errorbean.setExcelSheetName("Sheet 7: MED ");
												
												errorListAll.add(errorbean);
											}else {
												memberCreationBean7.setOfd40(a6.getNumericCellValue());
											}
											
											Cell a7 = row7.getCell(6);
											if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
												//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF R40  should  be Numeric.";
												BasicResultBean errorbean = new BasicResultBean();
												errorbean.setExcelError("OF R40  should  be Numeric.");
												errorbean.setExcelRowNo(rowCnt7);
												errorbean.setExcelSheetName("Sheet 7: MED ");
												
												errorListAll.add(errorbean);
											}else {
												memberCreationBean7.setOfr40(a7.getNumericCellValue());
											}
											
											
									
							//Origin Region		
							if(memberCreationBean7.getOrgRegion().contains("Far East")) {
								memberCreationBean7.setOrgRegion("FA");
							}else if(memberCreationBean7.getOrgRegion().contains("Red Sea")) {
								memberCreationBean7.setOrgRegion("RS");
							}else if (memberCreationBean7.getOrgRegion().contains("Middle East")) {
								memberCreationBean7.setOrgRegion("ME");
								
								
							}else if(memberCreationBean7.getOrgRegion().contains("South East Asia")){
								memberCreationBean7.setOrgRegion("SEA");
							}else if(memberCreationBean7.getOrgRegion().contains("South Asia")) {
								memberCreationBean7.setOrgRegion("SA");
							}else if(memberCreationBean7.getOrgRegion().contains("East Africa")) {
								memberCreationBean7.setOrgRegion("EA");
							}else if(memberCreationBean7.getOrgRegion().contains("Mediterranean")) {
					             memberCreationBean7.setOrgRegion("MED");
				            }
							
						memberCreationBean7.setDestRegion("MED");	
						membersList.add(memberCreationBean7);
					
				/*if (!error10.equalsIgnoreCase("")) {
				errorList.add(error10);
				}
				*/
						 }else {
							 
							 BasicResultBean errorbean = new BasicResultBean();
								errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
								errorbean.setExcelRowNo(rowCnt7);
								errorbean.setExcelSheetName("Sheet 7: MED ");
							    errorListAll.add(errorbean); 
						 }
				}
				}
				}
				}


				
				if(errorListAll.size()>0) {
					isSuccess= false;
					errorFlag = false;

					List<String> answer = new ArrayList<>();

					

					memberCreationResultBean.setSuccess(false);
					memberCreationResultBean.setErrorListall(errorListAll);

				}else {
					bean.setLocalDtl(membersList);
					bean.setFromDate(fromDate);
					bean.setToDate(toDate);
					bean=TerritorySalesDAO.insertRev7(bean);
					
					//System.out.println("Territory Revenue uploading process Completed .................." + dateTimeFormat.format(new Date()));

				    isSuccess= true;
				}

				
		//Seventh sheet end//
				
		
		} else if (fileName.endsWith("xlsx")|| fileName.endsWith("XLSX")) {
			workbook = new XSSFWorkbook(file.getInputStream());
			XSSFSheet sheet1 = (XSSFSheet) workbook.getSheetAt(0);
			rowIterator = sheet1.rowIterator();
			XSSFSheet sheet2 = (XSSFSheet) workbook.getSheetAt(1);
			rowIterator = sheet2.rowIterator();
			XSSFSheet sheet3 = (XSSFSheet) workbook.getSheetAt(2);
			rowIterator = sheet3.rowIterator();
			XSSFSheet sheet4 = (XSSFSheet) workbook.getSheetAt(3);
			rowIterator = sheet4.rowIterator();
			XSSFSheet sheet5 = (XSSFSheet) workbook.getSheetAt(4);
			rowIterator = sheet5.rowIterator();
			XSSFSheet sheet6 = (XSSFSheet) workbook.getSheetAt(5);
			rowIterator = sheet6.rowIterator();
			XSSFSheet sheet7 = (XSSFSheet) workbook.getSheetAt(6);
			rowIterator = sheet7.rowIterator();
			
			
			
			////*************/////
			

			
			DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");

			//System.out.println("Territory Revenue uploading process Started .................." + dateTimeFormat.format(new Date()));
			TerritoryRevenueBean memberCreationBean1=null;
				ArrayList<Integer> monthsList = new ArrayList();
				int k=1;
				///XSSFSheet sheet1 = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet1.rowIterator();
				int rowCnt=0;	
			while (rowIterator.hasNext()) {
				monthsList = new ArrayList();
			
			Row row = rowIterator.next();
			Cell code = row.getCell(0);

			
			rowCnt += 1;
			
			if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
			if (rowCnt  >= 2) {
				 error = "";
				
				  pol = row.getCell(2)+"";
				  polfinal = row.getCell(2)+"";
				  
				  salesPersonPolcount = jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_SALESPERSON_LOCATION, new Object[] {userDtl.getUserId(),pol}, Integer.class);
				  polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
			
				if(salesPersonPolcount== 0 && (!userDtl.getUserId().equalsIgnoreCase("SFS0021") && !userDtl.getUserId().equalsIgnoreCase("SFS0001") && !userDtl.getUserId().equalsIgnoreCase("SFS0632") )) {  
					
					
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("The Origin/POL provided in the excel uploaded ('"+ pol +"') does not match with your location.");
						errorbean.setExcelRowNo(rowCnt);
						errorbean.setExcelSheetName("Sheet 1: NA ");
						
						errorListAll.add(errorbean);
					
					
				} else if(polcounctcheck==0) {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("NOT A VALID POL!!");
						errorbean.setExcelRowNo(rowCnt);
						errorbean.setExcelSheetName("Sheet 1: NA ");
					    errorListAll.add(errorbean);
				 }
				 
				 
			//	 Integer count =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT, new Object[] {pol}, Integer.class);
				 //commented to check file upload issue 24/2
//				 if(count>0) {
//					BasicResultBean errorbean = new BasicResultBean();
//					errorbean.setFalg(true);
//					errorbean.setExcelError("Already Upload the file for this pol");
//				    errorListAll.add(errorbean);	 
//				 }
				 
				 else {
					 
					 
				 
				TerritoryRevenueBean memberCreationBean = new TerritoryRevenueBean();
				   Cell region = row.getCell(0);
					if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
						
						//error = error + "\n" + "Row" + rowCnt + " Origin Region  should not be empty.";
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Region  should not be empty.");
						errorbean.setExcelRowNo(rowCnt);
						errorbean.setExcelSheetName("Sheet 1: NA ");
						
						errorListAll.add(errorbean);
						
					} else {	    	  
					    			memberCreationBean.setOrgRegion(region.getStringCellValue());
							}
					
					 Cell country = row.getCell(1);
						if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
							//error = error + "\n" + "Row" + rowCnt + " Origin Country  should not be empty.";
							BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Country  should not be empty.");
							errorbean.setExcelRowNo(rowCnt);
							errorbean.setExcelSheetName("Sheet 1: NA ");
							
							errorListAll.add(errorbean);
							
						} else {
						   memberCreationBean.setOrgCountry(country.getStringCellValue());

						}
												
								 Cell a3 = row.getCell(2);
									if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error = error + "\n" + "Row" + rowCnt + " POL  should not be empty.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POL  should not be empty.");
										errorbean.setExcelRowNo(rowCnt);
										errorbean.setExcelSheetName("Sheet 1: NA ");
									
										errorListAll.add(errorbean);
										
									} else {
										
									   memberCreationBean.setPol(a3.getStringCellValue());

									}
									 Cell a4 = row.getCell(3);
										if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error = error + "\n" + "Row" + rowCnt + " POD  should not be empty.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POD  should not be empty.");
											errorbean.setExcelRowNo(rowCnt);
											errorbean.setExcelSheetName("Sheet 1: NA ");
											
											errorListAll.add(errorbean);
										} else {

										   memberCreationBean.setPod(a4.getStringCellValue());

										} 
										
										Cell a5 = row.getCell(4);
										if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error = error + "\n" + " Sheet 1: NA - " + "Row" + rowCnt + " OF D20  should  be NumerIC.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D20  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt);
											errorbean.setExcelSheetName("Sheet 1: NA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean.setOfd20(a5.getNumericCellValue());
										}
										
										Cell a6 = row.getCell(5);
										if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error = error + "\n" + " Sheet 1: NA - " + "Row" + rowCnt + " OF D40  should  be Numeric.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt);
											errorbean.setExcelSheetName("Sheet 1: NA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean.setOfd40(a6.getNumericCellValue());
										}
										
										Cell a7 = row.getCell(6);
										if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error = error + "\n" + " Sheet 1: NA - " + "Row" + rowCnt + " OF R40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF R40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt);
											errorbean.setExcelSheetName("Sheet 1: NA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean.setOfr40(a7.getNumericCellValue());
										}
										
									
						//Origin Region		
						if(memberCreationBean.getOrgRegion().contains("Far East")) {
							memberCreationBean.setOrgRegion("FA");
						}else if(memberCreationBean.getOrgRegion().contains("Red Sea")) {
							memberCreationBean.setOrgRegion("RS");
						}else if (memberCreationBean.getOrgRegion().contains("Middle East")) {
							memberCreationBean.setOrgRegion("ME");
							
							
						}else if(memberCreationBean.getOrgRegion().contains("South East Asia")){
							memberCreationBean.setOrgRegion("SEA");
						}else if(memberCreationBean.getOrgRegion().contains("South Asia")) {
							memberCreationBean.setOrgRegion("SA");
						}else if(memberCreationBean.getOrgRegion().contains("East Africa")) {
							memberCreationBean.setOrgRegion("EA");
						}else if(memberCreationBean.getOrgRegion().contains("Mediterranean")) {
				             memberCreationBean.setOrgRegion("MED");
			            }
						
						
					   
					memberCreationBean.setDestRegion("FA");
					membersList.add(memberCreationBean);
					
			/*if (!error.equalsIgnoreCase("")) {
				
			}*/
					 
			}
			
			}
			}
			}

			if(errorListAll.size()>0) {
				isSuccess= false;
				errorFlag = false;

				List<String> answer = new ArrayList<>();

			/*	for (String str : errorList)
				for (String s : str.split("\n"))
				{
					if(!s.isEmpty())
					{
						answer.add(s);	
					}
					
				}*/

				memberCreationResultBean.setSuccess(false);
				//memberCreationResultBean.setErrorList(answer);
				memberCreationResultBean.setErrorListall(errorListAll);;
				

			}else {
				bean.setLocalDtl(membersList);
				bean.setFromDate(fromDate);
				bean.setToDate(toDate);
				//bean.setMonthslist(rows1);
				
				bean=TerritorySalesDAO.insertRev1(bean);
			isSuccess= true;
			}
		
	//Second sheet start//
			
			
			String error10 = "";
		 	int no10=0;	 	
		
			//System.out.println("Sheet 2 ------ -");

			TerritoryRevenueBean memberCreationBean10=null;
				ArrayList<Integer> monthsList10 = new ArrayList();
				membersList = new ArrayList<TerritoryRevenueBean>();
				int k8=1;
				
				rowIterator = sheet2.rowIterator();
				int rowCnt99=0;	
			while (rowIterator.hasNext()) {
				monthsList10 = new ArrayList();
			
			Row row10 = rowIterator.next();
			Cell code = row10.getCell(0);
			
			rowCnt99 += 1;
			
			if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
			if (rowCnt99  >= 2) {
				
				error10 = "";
				
				
				pol = row10.getCell(2)+"";
				 
				 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
				 
				 if(polcounctcheck==0) {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("NOT A VALID POL!!");
						errorbean.setExcelRowNo(rowCnt99);
						errorbean.setExcelSheetName("Sheet 2: SEA ");
					    errorListAll.add(errorbean);
				 }
				else{
					
					if(pol.equalsIgnoreCase(polfinal)) {
				 memberCreationBean10 = new TerritoryRevenueBean();
				
				 Cell region = row10.getCell(0);
					if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Region  should not be empty.";
						
					    BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Region  should not be empty.");
						errorbean.setExcelRowNo(rowCnt99);
						errorbean.setExcelSheetName("Sheet 2: SEA ");
						
						errorListAll.add(errorbean);
						
					} else {	    	  
						memberCreationBean10.setOrgRegion(region.getStringCellValue());
							}
					
					 Cell country = row10.getCell(1);
						if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
							//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Country  should not be empty.";
							BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Country  should not be empty.");
							errorbean.setExcelRowNo(rowCnt99);
							errorbean.setExcelSheetName("Sheet 2: SEA ");
							
							errorListAll.add(errorbean);
						} else {
							memberCreationBean10.setOrgCountry(country.getStringCellValue());

						}
						
								 Cell a3 = row10.getCell(2);
									if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error10 = error10 + "\n" + "Row" + rowCnt99 + " POL  should not be empty.";
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POL should not be empty.");
										errorbean.setExcelRowNo(rowCnt99);
										errorbean.setExcelSheetName("Sheet 2: SEA ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean10.setPol(a3.getStringCellValue());

									}
									 Cell a4 = row10.getCell(3);
										if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error10 = error10 + "\n" + "Row" + rowCnt99 + " POD  should not be empty.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POD should not be empty.");
											errorbean.setExcelRowNo(rowCnt99);
											errorbean.setExcelSheetName("Sheet 2: SEA ");
											
											errorListAll.add(errorbean);
										} else {
//											String custCode=DepotDespatchDAO.getCustCode(customerCode.getStringCellValue());
											memberCreationBean10.setPod(a4.getStringCellValue());

										} 
										//of charges
										Cell a5 = row10.getCell(4);
										if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D20  should  be Numeric.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError("OF D20  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt99);
											errorbean.setExcelSheetName("Sheet 2: SEA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean10.setOfd20(a5.getNumericCellValue());
										}
										
										Cell a6 = row10.getCell(5);
										if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D40  should  be Numeric.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError("OF D40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt99);
											errorbean.setExcelSheetName("Sheet 2: SEA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean10.setOfd40(a6.getNumericCellValue());
										}
										
										Cell a7 = row10.getCell(6);
										if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF R40  should  be Numeric.";
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError("OF R40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt99);
											errorbean.setExcelSheetName("Sheet 2: SEA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean10.setOfr40(a7.getNumericCellValue());
										}
										
										
								
						//Origin Region		
						if(memberCreationBean10.getOrgRegion().contains("Far East")) {
							memberCreationBean10.setOrgRegion("FA");
						}else if(memberCreationBean10.getOrgRegion().contains("Red Sea")) {
							memberCreationBean10.setOrgRegion("RS");
						}else if (memberCreationBean10.getOrgRegion().contains("Middle East")) {
							memberCreationBean10.setOrgRegion("ME");
							
							
						}else if(memberCreationBean10.getOrgRegion().contains("South East Asia")){
							memberCreationBean10.setOrgRegion("SEA");
						}else if(memberCreationBean10.getOrgRegion().contains("South Asia")) {
							memberCreationBean10.setOrgRegion("SA");
						}else if(memberCreationBean10.getOrgRegion().contains("East Africa")) {
							memberCreationBean10.setOrgRegion("EA");
						}else if(memberCreationBean10.getOrgRegion().contains("Mediterranean")) {
				             memberCreationBean10.setOrgRegion("MED");
			            }
						
					memberCreationBean10.setDestRegion("SEA");	
					membersList.add(memberCreationBean10);
				
			/*if (!error10.equalsIgnoreCase("")) {
			errorList.add(error10);
			}
			*/
				}else {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
						errorbean.setExcelRowNo(rowCnt99);
						errorbean.setExcelSheetName("Sheet 2: SEA ");
					    errorListAll.add(errorbean);
				 }
			}
			}
			}
			}


			
			if(errorListAll.size()>0) {
				isSuccess= false;
				errorFlag = false;

				List<String> answer = new ArrayList<>();

				/*for (String str : errorList)
				for (String s : str.split("\n"))
				{
					if(!s.isEmpty())
					{
						answer.add(s);	
					}
					
				}*/

				memberCreationResultBean.setSuccess(false);
				memberCreationResultBean.setErrorListall(errorListAll);

			}else {
				bean.setLocalDtl(membersList);
				bean.setFromDate(fromDate);
				bean.setToDate(toDate);
				bean=TerritorySalesDAO.insertRev2(bean);
			isSuccess= true;
			}

			
	//Second sheet end//
			
			
	//Third sheet start//		
			

			String error8 = "";
		 	int no8=0;
		
			//System.out.println("Sheet 3 --------");

				TerritoryRevenueBean memberCreationBean8=null;
				ArrayList<Integer> monthsList8 = new ArrayList();
				membersList = new ArrayList<TerritoryRevenueBean>();
				int k11=1;
				rowIterator = sheet3.rowIterator();
				int rowCnt98=0;	
			while (rowIterator.hasNext()) {
				monthsList8 = new ArrayList();
			
			Row row8 = rowIterator.next();
			
			Cell code = row8.getCell(0);
			
			
			rowCnt98 += 1;
			if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
			if (rowCnt98  >= 2) {
				error8 = "";
				
                  pol = row8.getCell(2)+"";
				 
				 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
				 
				 if(polcounctcheck==0) {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("NOT A VALID POL!!");
						errorbean.setExcelRowNo(rowCnt98);
						errorbean.setExcelSheetName("Sheet 3: SA ");
					    errorListAll.add(errorbean);
				 }
				 else {
					 
					 if(pol.equalsIgnoreCase(polfinal)) {
				
				 memberCreationBean8 = new TerritoryRevenueBean();
				
				 Cell region = row8.getCell(0);
					if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error8 = error8 + "\n" + "Row" + rowCnt98 + " Origin Region  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Region  should not be empty.");
						errorbean.setExcelRowNo(rowCnt98);
						errorbean.setExcelSheetName("Sheet 3: SA ");
						
						errorListAll.add(errorbean);
						
					} else {	    	  
						memberCreationBean8.setOrgRegion(region.getStringCellValue());
							}
					
					 Cell country = row8.getCell(1);
						if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
							//error8 = error8 + "\n" + "Row" + rowCnt98 + " Origin Country  should not be empty.";
							
							BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Country  should not be empty.");
							errorbean.setExcelRowNo(rowCnt98);
							errorbean.setExcelSheetName("Sheet 3: SA ");
							
							errorListAll.add(errorbean);
						} else {
							memberCreationBean8.setOrgCountry(country.getStringCellValue());

						}
						
								 Cell a3 = row8.getCell(2);
									if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error8 = error8 + "\n" + "Row" + rowCnt98 + " POL  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POL  should not be empty.");
										errorbean.setExcelRowNo(rowCnt98);
										errorbean.setExcelSheetName("Sheet 3: SA ");
										
										errorListAll.add(errorbean);
										
									} else {
										memberCreationBean8.setPol(a3.getStringCellValue());

									}
									 Cell a4 = row8.getCell(3);
										if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error8 = error8 + "\n" + "Row" + rowCnt98 + " POD  should not be empty.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POD  should not be empty.");
											errorbean.setExcelRowNo(rowCnt98);
											errorbean.setExcelSheetName("Sheet 3: SA ");
											
											errorListAll.add(errorbean);
										} else {
											memberCreationBean8.setPod(a4.getStringCellValue());

										} 
										//of charges
										Cell a5 = row8.getCell(4);
										if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error8 = error8 + "\n" + " Sheet 3: SA - " + "Row" + rowCnt98 + " OF D20  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D20  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt98);
											errorbean.setExcelSheetName("Sheet 3: SA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean8.setOfd20(a5.getNumericCellValue());
										}
										
										Cell a6 = row8.getCell(5);
										if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error8 = error8 + "\n" + " Sheet 3: SA - " + "Row" + rowCnt98 + " OF D40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt98);
											errorbean.setExcelSheetName("Sheet 3: SA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean8.setOfd40(a6.getNumericCellValue());
										}
										
										Cell a7 = row8.getCell(6);
										if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error8 = error8 + "\n" + " Sheet 3: SA - " + "Row" + rowCnt98 + " OF R40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF R40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt98);
											errorbean.setExcelSheetName("Sheet 3: SA ");
											
											errorListAll.add(errorbean);
											
										}else {
											memberCreationBean8.setOfr40(a7.getNumericCellValue());
										}
										
										
								
						//Origin Region		
						if(memberCreationBean8.getOrgRegion().contains("Far East")) {
							memberCreationBean8.setOrgRegion("FA");
						}else if(memberCreationBean8.getOrgRegion().contains("Red Sea")) {
							memberCreationBean8.setOrgRegion("RS");
						}else if (memberCreationBean8.getOrgRegion().contains("Middle East")) {
							memberCreationBean8.setOrgRegion("ME");
							
							
						}else if(memberCreationBean8.getOrgRegion().contains("South East Asia")){
							memberCreationBean8.setOrgRegion("SEA");
						}else if(memberCreationBean8.getOrgRegion().contains("South Asia")) {
							memberCreationBean8.setOrgRegion("SA");
						}else if(memberCreationBean8.getOrgRegion().contains("East Africa")) {
							memberCreationBean8.setOrgRegion("EA");
						}else if(memberCreationBean8.getOrgRegion().contains("Mediterranean")) {
				             memberCreationBean8.setOrgRegion("MED");
			            }
						
						memberCreationBean8.setDestRegion("SA");	
					membersList.add(memberCreationBean8);
					

			/*if (!error8.equalsIgnoreCase("")) {
			errorList.add(error8);
			}*/
					
					 }else {
						 
						 BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
							errorbean.setExcelRowNo(rowCnt98);
							errorbean.setExcelSheetName("Sheet 3: SA ");
						    errorListAll.add(errorbean);
					 }
		 }
			}
			}
			}

			if(errorListAll.size()>0) {
				isSuccess= false;
				errorFlag = false;

				List<String> answer = new ArrayList<>();

				/*for (String str : errorList)
				for (String s : str.split("\n"))
				{
					if(!s.isEmpty())
					{
						answer.add(s);	
					}
					
				}*/

				memberCreationResultBean.setSuccess(false);
				memberCreationResultBean.setErrorListall(errorListAll);

			}else {
				bean.setLocalDtl(membersList);
				bean.setFromDate(fromDate);
				bean.setToDate(toDate);
				//bean.setMonthslist(rows1);
				
				
				bean=TerritorySalesDAO.insertRev3(bean);
			isSuccess= true;
			}

			
			
			
	//Third sheet end//
			
			

	//Fourth sheet start//
			

			String error3 = "";
		 	int no3=0;
		 	
		
		 	//System.out.println("Sheet 4------------");
				TerritoryRevenueBean memberCreationBean3=null;
				ArrayList<Integer> monthsList3 = new ArrayList();
				membersList = new ArrayList<TerritoryRevenueBean>();
				int k3=1;
				//sheet4 = (XSSFSheet) workbook.getSheetAt(no);
				rowIterator = sheet4.rowIterator();
				int rowCnt4=0;	
			while (rowIterator.hasNext()) {
				monthsList3 = new ArrayList();
			
			Row row3 = rowIterator.next();
			
			Cell code = row3.getCell(0);
			
			rowCnt4 += 1;
			if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
			if (rowCnt4  >= 2) {
				
				error3 = "";
				
                pol = row3.getCell(2)+"";
				 
				 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
				 
				 if(polcounctcheck==0) {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("NOT A VALID POL!!");
						errorbean.setExcelRowNo(rowCnt4);
						errorbean.setExcelSheetName("Sheet 4: ME ");
					    errorListAll.add(errorbean);
				 }
				 
				 else {
					 
					 if(pol.equalsIgnoreCase(polfinal)) {
				memberCreationBean3 = new TerritoryRevenueBean();
				 Cell region = row3.getCell(0);
					if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error3 = error3 + "\n" + "Row" + rowCnt + " Origin Region  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Region  should not be empty.");
						errorbean.setExcelRowNo(rowCnt4);
						errorbean.setExcelSheetName("Sheet 4: ME ");
						
						errorListAll.add(errorbean);
					} else {	    	  
						memberCreationBean3.setOrgRegion(region.getStringCellValue());
							}
					
					 Cell country = row3.getCell(1);
						if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
							///error3 = error3 + "\n" + "Row" + rowCnt4 + " Origin Country  should not be empty.";
							
							BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Country  should not be empty.");
							errorbean.setExcelRowNo(rowCnt4);
							errorbean.setExcelSheetName("Sheet 4: ME ");
							
							errorListAll.add(errorbean);
						} else {
							memberCreationBean3.setOrgCountry(country.getStringCellValue());

						}
						
								 Cell a3 = row3.getCell(2);
									if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error3 = error3 + "\n" + "Row" + rowCnt4 + " POL  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POL  should not be empty.");
										errorbean.setExcelRowNo(rowCnt4);
										errorbean.setExcelSheetName("Sheet 4: ME ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean3.setPol(a3.getStringCellValue());

									}
									 Cell a4 = row3.getCell(3);
										if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error3 = error3 + "\n" + "Row" + rowCnt4 + " POD  should not be empty.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POD  should not be empty.");
											errorbean.setExcelRowNo(rowCnt4);
											errorbean.setExcelSheetName("Sheet 4: ME ");
											
											errorListAll.add(errorbean);
										} else {
											memberCreationBean3.setPod(a4.getStringCellValue());

										} 
										//of charges
										Cell a5 = row3.getCell(4);
										if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error3 = error3 + "\n" + " Sheet 4: ME - " + "Row" + rowCnt4 + " OF D20  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D20  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt4);
											errorbean.setExcelSheetName("Sheet 4: ME ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean3.setOfd20(a5.getNumericCellValue());
										}
										
										Cell a6 = row3.getCell(5);
										if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error3 = error3 + "\n" + " Sheet 4: ME - " + "Row" + rowCnt4 + " OF D40  should  be Numeric.";
											
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt4);
											errorbean.setExcelSheetName("Sheet 4: ME ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean3.setOfd40(a6.getNumericCellValue());
										}
										
										Cell a7 = row3.getCell(6);
										if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
										//.a3error3 = error3 + "\n" + " Sheet 4: ME - " + "Row" + rowCnt4 + " OF R40  should  be Numeric.";
											
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF R40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt4);
											errorbean.setExcelSheetName("Sheet 4: ME ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean3.setOfr40(a7.getNumericCellValue());
										}
										
										
								
						//Origin Region		
						if(memberCreationBean3.getOrgRegion().contains("Far East")) {
							memberCreationBean3.setOrgRegion("FA");
						}else if(memberCreationBean3.getOrgRegion().contains("Red Sea")) {
							memberCreationBean3.setOrgRegion("RS");
						}else if (memberCreationBean3.getOrgRegion().contains("Middle East")) {
							memberCreationBean3.setOrgRegion("ME");
							
							
						}else if(memberCreationBean3.getOrgRegion().contains("South East Asia")){
							memberCreationBean3.setOrgRegion("SEA");
						}else if(memberCreationBean3.getOrgRegion().contains("South Asia")) {
							memberCreationBean3.setOrgRegion("SA");
						}else if(memberCreationBean3.getOrgRegion().contains("East Africa")) {
							memberCreationBean3.setOrgRegion("EA");
						}else if(memberCreationBean3.getOrgRegion().contains("Mediterranean")) {
	                       memberCreationBean3.setOrgRegion("MED");
	                    }
						
						memberCreationBean3.setDestRegion("ME");	
						membersList.add(memberCreationBean3);
					
				
		/*		
			if (!error3.equalsIgnoreCase("")) {
			errorList.add(error3);
			}
			*/
					 }else {
						 
						 BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
							errorbean.setExcelRowNo(rowCnt4);
							errorbean.setExcelSheetName("Sheet 4: ME ");
						    errorListAll.add(errorbean);
					 }
		}
			}
			}
			}
			
			
			
			if(errorListAll.size()>0) {
				isSuccess= false;
				errorFlag = false;

				List<String> answer = new ArrayList<>();

				/*for (String str : errorList)
				for (String s : str.split("\n"))
				{
					if(!s.isEmpty())
					{
						answer.add(s);	
					}
					
				}*/

				memberCreationResultBean.setSuccess(false);
				memberCreationResultBean.setErrorListall(errorListAll);

			}else {
				bean.setLocalDtl(membersList);
				bean.setFromDate(fromDate);
				bean.setToDate(toDate);
				bean=TerritorySalesDAO.insertRev4(bean);
			isSuccess= true;
			}

				
			
	//Fourth sheet end//
			
	//Fifth sheet start//
			
			
			String error4 = "";
		 	int no4=0;	 	
		
			//System.out.println("Sheet 5 ------");

				TerritoryRevenueBean memberCreationBean4=null;
				ArrayList<Integer> monthsList4 = new ArrayList();
				membersList = new ArrayList<TerritoryRevenueBean>();
				int k4=1;
				
				rowIterator = sheet5.rowIterator();
				int rowCnt5=0;	
			while (rowIterator.hasNext()) {
				monthsList4 = new ArrayList();
			
			Row row4 = rowIterator.next();
			Cell code = row4.getCell(0);
	        
			rowCnt5 += 1;
			if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
			if (rowCnt5  >= 2) {
				
				error4 = "";
				
                  pol = row4.getCell(2)+"";
				 
				 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
				 
				 if(polcounctcheck==0) {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("NOT A VALID POL!!");
						errorbean.setExcelRowNo(rowCnt5);
						errorbean.setExcelSheetName("Sheet 5: RS ");
					    errorListAll.add(errorbean);
				 }
				 else {
					 
					 if(pol.equalsIgnoreCase(polfinal)) {
		
				memberCreationBean4 = new TerritoryRevenueBean();
				 Cell region = row4.getCell(0);
					if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error4 = error4 + "\n" + "Row" + rowCnt5 + " Origin Region  should not be empty.";
						
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Region  should not be empty.");
						errorbean.setExcelRowNo(rowCnt5);
						errorbean.setExcelSheetName("Sheet 5: RS ");
						
						errorListAll.add(errorbean);
						
					} else {	    	  
						memberCreationBean4.setOrgRegion(region.getStringCellValue());
							}
					
					 Cell country = row4.getCell(1);
						if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
							//error4 = error4 + "\n" + "Row" + rowCnt5 + " Origin Country  should not be empty.";
							
							BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Country  should not be empty.");
							errorbean.setExcelRowNo(rowCnt5);
							errorbean.setExcelSheetName("Sheet 5: RS ");
							
							errorListAll.add(errorbean);
							
						} else {
							memberCreationBean4.setOrgCountry(country.getStringCellValue());

						}
						
								 Cell a3 = row4.getCell(2);
									if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
										//error4 = error4 + "\n" + "Row" + rowCnt5 + " POL  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POL  should not be empty.");
										errorbean.setExcelRowNo(rowCnt5);
										errorbean.setExcelSheetName("Sheet 5: RS ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean4.setPol(a3.getStringCellValue());

									}
									 Cell a4 = row4.getCell(3);
										if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error4 = error4 + "\n" + "Row" + rowCnt5 + " POD  should not be empty.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POD  should not be empty.");
											errorbean.setExcelRowNo(rowCnt5);
											errorbean.setExcelSheetName("Sheet 5: RS ");
											
											errorListAll.add(errorbean);
										} else {
											memberCreationBean4.setPod(a4.getStringCellValue());

										} 
										//of charges
										Cell a5 = row4.getCell(4);
										if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error4 = error4 + "\n" + " Sheet 5: RS - " + "Row" + rowCnt5 + " OF D20  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D20  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt5);
											errorbean.setExcelSheetName("Sheet 5: RS ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean4.setOfd20(a5.getNumericCellValue());
										}
										
										Cell a6 = row4.getCell(5);
										if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error4 = error4 + "\n" + " Sheet 5: RS - " + "Row" + rowCnt5 + " OF D40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF D40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt5);
											errorbean.setExcelSheetName("Sheet 5: RS ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean4.setOfd40(a6.getNumericCellValue());
										}
										
										Cell a7 = row4.getCell(6);
										if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error4 = error4 + "\n" + " Sheet 5: RS - " + "Row" + rowCnt5 + " OF R40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" OF R40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt5);
											errorbean.setExcelSheetName("Sheet 5: RS ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean4.setOfr40(a7.getNumericCellValue());
										}
										
										
						//Origin Region		
						if(memberCreationBean4.getOrgRegion().contains("Far East")) {
							memberCreationBean4.setOrgRegion("FA");
						}else if(memberCreationBean4.getOrgRegion().contains("Red Sea")) {
							memberCreationBean4.setOrgRegion("RS");
						}else if (memberCreationBean4.getOrgRegion().contains("Middle East")) {
							memberCreationBean4.setOrgRegion("ME");
							
							
						}else if(memberCreationBean4.getOrgRegion().contains("South East Asia")){
							memberCreationBean4.setOrgRegion("SEA");
						}else if(memberCreationBean4.getOrgRegion().contains("South Asia")) {
							memberCreationBean4.setOrgRegion("SA");
						}else if(memberCreationBean4.getOrgRegion().contains("East Africa")) {
							memberCreationBean4.setOrgRegion("EA");
						}else if(memberCreationBean4.getOrgRegion().contains("Mediterranean")) {
	                         memberCreationBean4.setOrgRegion("MED");
	                    }
						
						memberCreationBean4.setDestRegion("RS");	
						membersList.add(memberCreationBean4);
					
				
				
			/*if (!error4.equalsIgnoreCase("")) {
			errorList.add(error4);
			}	
				*/
					 }else {
						 
						 BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
							errorbean.setExcelRowNo(rowCnt5);
							errorbean.setExcelSheetName("Sheet 5: RS ");
						    errorListAll.add(errorbean);
					 }
					 
		    }
			}
			}
			}
			
			if(errorListAll.size()>0) {
				isSuccess= false;
				errorFlag = false;

				List<String> answer = new ArrayList<>();

				/*for (String str : errorList)
				for (String s : str.split("\n"))
				{
					if(!s.isEmpty())
					{
						answer.add(s);	
					}
					
				}*/

				memberCreationResultBean.setSuccess(false);
				memberCreationResultBean.setErrorListall(errorListAll);

			}else {
				bean.setLocalDtl(membersList);
				bean.setFromDate(fromDate);
				bean.setToDate(toDate);
				bean=TerritorySalesDAO.insertRev5(bean);
			isSuccess= true;
			}

				
			
	//Fifth sheet end//	
			
			

	//Sixth sheet start//
		
			String error5 = "";
		 	int no5=0;
		 	
			//System.out.println("Sheet 6 ----------");

				TerritoryRevenueBean memberCreationBean5=null;
				ArrayList<Integer> monthsList6 = new ArrayList();
				membersList = new ArrayList<TerritoryRevenueBean>();
				int k6=1;
				//sheet6 = (XSSFSheet) workbook.getSheetAt(no);
				rowIterator = sheet6.rowIterator();
				int rowCnt6=0;	
			while (rowIterator.hasNext()) {
				monthsList6 = new ArrayList();
			
			Row row5 = rowIterator.next();
			Cell code = row5.getCell(0);


			rowCnt6 += 1;
			if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
			if (rowCnt6  >= 2) {
				error5 = "";
				
                  pol = row5.getCell(2)+"";
				 
				 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
				 
				 if(polcounctcheck==0) {
					 
					 BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError("NOT A VALID POL!!");
						errorbean.setExcelRowNo(rowCnt6);
						errorbean.setExcelSheetName("Sheet 6: EA ");
					    errorListAll.add(errorbean);
				 }
				 else {
					 
					 if(pol.equalsIgnoreCase(polfinal)) {
				 
				
				memberCreationBean5 = new TerritoryRevenueBean();
				 Cell region = row5.getCell(0);
					if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
						//error5 = error5 + "\n" + "Row" + rowCnt6 + " Origin Region  should not be empty.";
						
						BasicResultBean errorbean = new BasicResultBean();
						errorbean.setExcelError(" Origin Region  should not be empty.");
						errorbean.setExcelRowNo(rowCnt6);
						errorbean.setExcelSheetName("Sheet 6: EA ");
						
						errorListAll.add(errorbean);
						
					} else {	    	  
						memberCreationBean5.setOrgRegion(region.getStringCellValue());
							}
					
					 Cell country = row5.getCell(1);
						if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
							//error5 = error5 + "\n" + "Row" + rowCnt6 + " Origin Country  should not be empty.";
							
							BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError(" Origin Country  should not be empty.");
							errorbean.setExcelRowNo(rowCnt6);
							errorbean.setExcelSheetName("Sheet 6: EA ");
							
							errorListAll.add(errorbean);
						} else {
							memberCreationBean5.setOrgCountry(country.getStringCellValue());

						}
						
								 Cell a3 = row5.getCell(2);
									if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
										///error5 = error5 + "\n" + "Row" + rowCnt6 + " POL  should not be empty.";
										
										BasicResultBean errorbean = new BasicResultBean();
										errorbean.setExcelError(" POL  should not be empty.");
										errorbean.setExcelRowNo(rowCnt6);
										errorbean.setExcelSheetName("Sheet 6: EA ");
										
										errorListAll.add(errorbean);
									} else {
										memberCreationBean5.setPol(a3.getStringCellValue());

									}
									 Cell a4 = row5.getCell(3);
										if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
											//error5 = error5 + "\n" + "Row" + rowCnt6 + " POD  should not be empty.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError(" POD  should not be empty.");
											errorbean.setExcelRowNo(rowCnt6);
											errorbean.setExcelSheetName("Sheet 6: EA ");
											
											errorListAll.add(errorbean);
											
										} else {
											memberCreationBean5.setPod(a4.getStringCellValue());

										} 
										//of charges
										Cell a5 = row5.getCell(4);
										if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error5 = error5 + "\n" + " Sheet 6: EA - " + "Row" + rowCnt6 + " OF D20  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError("  OF D20  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt6);
											errorbean.setExcelSheetName("Sheet 6: EA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean5.setOfd20(a5.getNumericCellValue());
										}
										
										Cell a6 = row5.getCell(5);
										if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											//error5 = error5 + "\n" + " Sheet 6: EA - " + "Row" + rowCnt6 + " OF D40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError("  OF D40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt6);
											errorbean.setExcelSheetName("Sheet 6: EA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean5.setOfd40(a6.getNumericCellValue());
										}
										
										Cell a7 = row5.getCell(6);
										if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
											///error5 = error5 + "\n" + " Sheet 6: EA - " + "Row" + rowCnt6 + " OF R40  should  be Numeric.";
											
											BasicResultBean errorbean = new BasicResultBean();
											errorbean.setExcelError("  OF R40  should  be Numeric.");
											errorbean.setExcelRowNo(rowCnt6);
											errorbean.setExcelSheetName("Sheet 6: EA ");
											
											errorListAll.add(errorbean);
										}else {
											memberCreationBean5.setOfr40(a7.getNumericCellValue());
										}
										
										
								
						//Origin Region		
						if(memberCreationBean5.getOrgRegion().contains("Far East")) {
							memberCreationBean5.setOrgRegion("FA");
						}else if(memberCreationBean5.getOrgRegion().contains("Red Sea")) {
							memberCreationBean5.setOrgRegion("RS");
						}else if (memberCreationBean5.getOrgRegion().contains("Middle East")) {
							memberCreationBean5.setOrgRegion("ME");
							
							
						}else if(memberCreationBean5.getOrgRegion().contains("South East Asia")){
							memberCreationBean5.setOrgRegion("SEA");
						}else if(memberCreationBean5.getOrgRegion().contains("South Asia")) {
							memberCreationBean5.setOrgRegion("SA");
						}else if(memberCreationBean5.getOrgRegion().contains("East Africa")) {
							memberCreationBean5.setOrgRegion("EA");
						}else if(memberCreationBean5.getOrgRegion().contains("Mediterranean")) {
	                          memberCreationBean5.setOrgRegion("MED");
	                    }
						memberCreationBean5.setDestRegion("EA");	
						membersList.add(memberCreationBean5);
					
				
			/*if (!error5.equalsIgnoreCase("")) {
			errorList.add(error5);
			}*/
			
					 }else {
						 
						 BasicResultBean errorbean = new BasicResultBean();
							errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
							errorbean.setExcelRowNo(rowCnt6);
							errorbean.setExcelSheetName("Sheet 6: EA ");
						    errorListAll.add(errorbean);
					 }
		}
			}
			}
			}
			
		
			if(errorListAll.size()>0) {
				isSuccess= false;
				errorFlag = false;

				List<String> answer = new ArrayList<>();

				/*for (String str : errorList)
				for (String s : str.split("\n"))
				{
					if(!s.isEmpty())
					{
						answer.add(s);	
					}
					
				}
	*/
				memberCreationResultBean.setSuccess(false);
				memberCreationResultBean.setErrorListall(errorListAll);

			}else {
				bean.setLocalDtl(membersList);
				//bean.setMonthslist(rows1);
				bean.setFromDate(fromDate);
				bean.setToDate(toDate);
			
				bean=TerritorySalesDAO.insertRev6(bean);
			isSuccess= true;
			}

		
	//Sixth sheet end//
			
			
	    //Seventh sheet start//
			
			
					String error7 = "";
				 	int no7=0;	 	
				
					//System.out.println("Sheet 7 ------ -");

					TerritoryRevenueBean memberCreationBean7=null;
						ArrayList<Integer> monthsList7 = new ArrayList();
						membersList = new ArrayList<TerritoryRevenueBean>();
						int k7=1;
						
						rowIterator = sheet7.rowIterator();
						int rowCnt7=0;	
					while (rowIterator.hasNext()) {
						monthsList7 = new ArrayList();
					
					Row row7 = rowIterator.next();
					Cell code = row7.getCell(0);
					
					rowCnt7 += 1;
					
					if (code != null && code.getCellType() != Cell.CELL_TYPE_BLANK) {
					if (rowCnt7  >= 2) {
						
						error7 = "";
						
						 pol = row7.getCell(2)+"";
						 
						 polcounctcheck =jdbcTemplate.queryForObject(TerritorySalesQueryUtil.GET_POl_COUNT_CHECK, new Object[] {pol}, Integer.class);
						 
						 if(polcounctcheck==0) {
							 
							 BasicResultBean errorbean = new BasicResultBean();
								errorbean.setExcelError("NOT A VALID POL!!");
								errorbean.setExcelRowNo(rowCnt7);
								errorbean.setExcelSheetName("Sheet 7: MED ");
							    errorListAll.add(errorbean);
						 }
						 else {
							 
							 if(pol.equalsIgnoreCase(polfinal)) {
				
						 memberCreationBean7 = new TerritoryRevenueBean();
						
						 Cell region = row7.getCell(0);
							if (region == null || region.getCellType() == Cell.CELL_TYPE_BLANK) {
								//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Region  should not be empty.";
								
							    BasicResultBean errorbean = new BasicResultBean();
								errorbean.setExcelError(" Origin Region  should not be empty.");
								errorbean.setExcelRowNo(rowCnt7);
								errorbean.setExcelSheetName("Sheet 7: MED ");
								
								errorListAll.add(errorbean);
								
							} else {	    	  
								memberCreationBean7.setOrgRegion(region.getStringCellValue());
									}
							
							 Cell country = row7.getCell(1);
								if (country == null || country.getCellType() == Cell.CELL_TYPE_BLANK) {
									//error10 = error10 + "\n" + "Row" + rowCnt99 + " Origin Country  should not be empty.";
									BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError(" Origin Country  should not be empty.");
									errorbean.setExcelRowNo(rowCnt7);
									errorbean.setExcelSheetName("Sheet 7: MED ");
									
									errorListAll.add(errorbean);
								} else {
									memberCreationBean7.setOrgCountry(country.getStringCellValue());

								}
								
										 Cell a3 = row7.getCell(2);
											if (a3 == null || a3.getCellType() == Cell.CELL_TYPE_BLANK) {
												//error10 = error10 + "\n" + "Row" + rowCnt99 + " POL  should not be empty.";
												BasicResultBean errorbean = new BasicResultBean();
												errorbean.setExcelError(" POL should not be empty.");
												errorbean.setExcelRowNo(rowCnt7);
												errorbean.setExcelSheetName("Sheet 7: MED ");
												
												errorListAll.add(errorbean);
											} else {
												memberCreationBean7.setPol(a3.getStringCellValue());

											}
											 Cell a4 = row7.getCell(3);
												if (a4 == null || a4.getCellType() == Cell.CELL_TYPE_BLANK) {
													//error10 = error10 + "\n" + "Row" + rowCnt99 + " POD  should not be empty.";
													BasicResultBean errorbean = new BasicResultBean();
													errorbean.setExcelError(" POD should not be empty.");
													errorbean.setExcelRowNo(rowCnt7);
													errorbean.setExcelSheetName("Sheet 7: MED ");
													
													errorListAll.add(errorbean);
												} else {
//													String custCode=DepotDespatchDAO.getCustCode(customerCode.getStringCellValue());
													memberCreationBean7.setPod(a4.getStringCellValue());

												} 
												//of charges
												Cell a5 = row7.getCell(4);
												if (a5 == null || a5.getCellType() != Cell.CELL_TYPE_NUMERIC) {
													//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D20  should  be Numeric.";
													BasicResultBean errorbean = new BasicResultBean();
													errorbean.setExcelError("OF D20  should  be Numeric.");
													errorbean.setExcelRowNo(rowCnt7);
													errorbean.setExcelSheetName("Sheet 7: MED ");
													
													errorListAll.add(errorbean);
												}else {
													memberCreationBean7.setOfd20(a5.getNumericCellValue());
												}
												
												Cell a6 = row7.getCell(5);
												if (a6 == null || a6.getCellType() != Cell.CELL_TYPE_NUMERIC) {
													//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF D40  should  be Numeric.";
													BasicResultBean errorbean = new BasicResultBean();
													errorbean.setExcelError("OF D40  should  be Numeric.");
													errorbean.setExcelRowNo(rowCnt7);
													errorbean.setExcelSheetName("Sheet 7: MED ");
													
													errorListAll.add(errorbean);
												}else {
													memberCreationBean7.setOfd40(a6.getNumericCellValue());
												}
												
												Cell a7 = row7.getCell(6);
												if (a7 == null || a7.getCellType() != Cell.CELL_TYPE_NUMERIC) {
													//error10 = error10 + "\n" + " Sheet 2: SEA - " + "Row" + rowCnt99 + " OF R40  should  be Numeric.";
													BasicResultBean errorbean = new BasicResultBean();
													errorbean.setExcelError("OF R40  should  be Numeric.");
													errorbean.setExcelRowNo(rowCnt7);
													errorbean.setExcelSheetName("Sheet 7: MED ");
													
													errorListAll.add(errorbean);
												}else {
													memberCreationBean7.setOfr40(a7.getNumericCellValue());
												}
												
												
										
								//Origin Region		
								if(memberCreationBean7.getOrgRegion().contains("Far East")) {
									memberCreationBean7.setOrgRegion("FA");
								}else if(memberCreationBean7.getOrgRegion().contains("Red Sea")) {
									memberCreationBean7.setOrgRegion("RS");
								}else if (memberCreationBean7.getOrgRegion().contains("Middle East")) {
									memberCreationBean7.setOrgRegion("ME");
									
									
								}else if(memberCreationBean7.getOrgRegion().contains("South East Asia")){
									memberCreationBean7.setOrgRegion("SEA");
								}else if(memberCreationBean7.getOrgRegion().contains("South Asia")) {
									memberCreationBean7.setOrgRegion("SA");
								}else if(memberCreationBean7.getOrgRegion().contains("East Africa")) {
									memberCreationBean7.setOrgRegion("EA");
								}else if(memberCreationBean7.getOrgRegion().contains("Mediterranean")) {
						             memberCreationBean7.setOrgRegion("MED");
					            }
								
							memberCreationBean7.setDestRegion("MED");	
							membersList.add(memberCreationBean7);
						
					/*if (!error10.equalsIgnoreCase("")) {
					errorList.add(error10);
					}
					*/
							 }else {
								 
								 BasicResultBean errorbean = new BasicResultBean();
									errorbean.setExcelError("POL is different from Sheet 1. Please provide the same POL in all Sheets!!");
									errorbean.setExcelRowNo(rowCnt7);
									errorbean.setExcelSheetName("Sheet 7: MED ");
								    errorListAll.add(errorbean);
							 }
						 }
					}
					}
					}


					
					if(errorListAll.size()>0) {
						isSuccess= false;
						errorFlag = false;

						List<String> answer = new ArrayList<>();

						

						memberCreationResultBean.setSuccess(false);
						memberCreationResultBean.setErrorListall(errorListAll);

					}else {
						bean.setLocalDtl(membersList);
						bean.setFromDate(fromDate);
						bean.setToDate(toDate);
						bean=TerritorySalesDAO.insertRev7(bean);
						
						//System.out.println("Territory Revenue uploading process Completed .................." + dateTimeFormat.format(new Date()));

					    isSuccess= true;
					}

					
			//Seventh sheet end//
					
			
			

    	} 
		
			else {
		////System.out.println("Not a valid file format");
		}
		
		
	    
	
		 
	 	
		
		}
		catch (Exception e) {
		e.printStackTrace();
		isSuccess = false;
		}

	
		if (errorList.size() == 0 && i <= 1)
	
			if(isSuccess==false)
			{
				memberCreationResultBean.setSuccess(false);
			}else{
				memberCreationResultBean.setSuccess(true);
				memberCreationResultBean.setTerritoryRevenueBean(bean);
			}
		

		
		return memberCreationResultBean;
	}

	@Override
	public TerritoryRevenueBean getTerritoryOutlookRevView(TerritoryRevenueBean bean) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryOutlookRevView(bean);
	}

	@Override
	public TerritoryRevenueBean updateRevOutlook(TerritoryRevenueBean bean) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.updateRevOutlook(bean);
	}

	@Override
	public TerritoryRevenueBean insertFiles(String code, String originalFilename, String filepath,String pol,String seq,String fromDate,String toDate, String revMonth) {
		// TODO Auto-generated method stub
		 return TerritorySalesDAO.insertFiles(code, originalFilename, filepath, pol, seq,fromDate,toDate, revMonth);
	}

	@Override
	public List<TerritoryRevenueBean> getFileList() throws Exception {
		
		return TerritorySalesDAO.getFileList();
	}
	
	@Override
	public List<TerritoryRevenueBean> getFileList1(TerritoryRevenueBean bean) throws Exception {
		
		return TerritorySalesDAO.getFileList1(bean);
	}
	
/***********************ALLOCATION*******************************/
	@Override
	public TerritorySalesResultBean getTerritoryAllocationList(TerritorySalesBean bean) {

		return TerritorySalesDAO.getTerritoryAllocationList(bean);
	}
	
	@Override
	public TerritorySalesResultBean getTerritorycodePair(TerritorySalesBean bean) {

		return TerritorySalesDAO.getTerritorycodePair(bean);
	}
	
	@Override
	public TerritorySalesBean viewOutlook(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.viewOutlook(bean);
	}
	
	@Override
	public TerritorySalesBean getCount(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getCount(bean);
	}
	
	@Override
	public TerritorySalesBean getterritoryActList(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getterritoryActList(bean);
	}
	
	
	@Override
	public TerritorySalesBean saveTerritory(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.saveTerritory(bean);
	}
	
	@Override
	public TerritorySalesBean updatepreplanTerritory(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.updatepreplanTerritory(bean);
	}
	
	@Override
	public List<LocalDtlBean> territoryList1(String pol) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.territoryList1(pol);
	}

	@Override
	public List<LocalDtlBean> territoryListCountry(String counrty) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.territoryListCountry(counrty);
	}
	
	@Override
	public TerritorySalesBean editAllocation(String taCode) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.editAllocation(taCode);
	}
	
	@Override
	public TerritorySalesBean getTerritoryDetails(String taCode,String Territory_code) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryDetails(taCode,Territory_code);
	}
	
	@Override
	public TerritorySalesBean preplanviewTerritoryDetails(String taCode,String Territory_code) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.preplanviewTerritoryDetails(taCode,Territory_code);
	}
	
	@Override
	public TerritorySalesBean getTerritory_Allocation_code(String territoryCode) throws Exception {
		return TerritorySalesDAO.getTerritory_Allocation_code(territoryCode);

	    
	}

	
	
	
	@Override
	public TerritorySalesBean viewAllocation(String taCode) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.viewAllocation(taCode);
	}

	@Override
	public TerritorySalesBean updateAllocation(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.updateAllocation(bean);
	}
	
	@Override

	public List<TerritorySalesBean> getTerritoryAllocationReport(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getTerritoryAllocationReport(bean);
	}
	
	@Override
	public TerritorySalesBean getTerritoryAllocationAllReport(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryAllocationAllReport(bean);
	}
	
	@Override
	public List<TerritorySalesBean> territory(String pol,String terrcode) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.territory(pol,terrcode);
	}
	
	@Override
	public TerritorySalesBean getTerritoryWiseReport(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryWiseReport(bean);
	}
	

	@Override
	public TerritorySalesBean getTerritoryWiseReport1(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getTerritoryWiseReport1(bean);
	}
	
	private String checkNullValue(String value) {
		try {

			if (value == null || value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	@Override
	public List<TerritorySalesBean> getTerritoryExportExcel(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
		
		List<TerritorySalesBean> olvsact = TerritorySalesDAO.getTerritoryAllocationReport(inputBean);
		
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
			            // Create a blank sheet
			            XSSFSheet excelSheet = workbook.createSheet("Territory Comparison");
			
			           // create main header
			           setExcelMainHeaderTerritoryComparison(excelSheet,my_style,inputBean);
            
			           setExcelHeaderTerritoryComparison(excelSheet,inputBean,my_style1,workbook);
			
			           setExcelRowsBudgettabTerritoryComparison(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
			
			           // export excell
			          String sFileUrl = TerritorywriteExcel2(workbook, exportFilesPath);
 
		} catch (Exception e) {
			e.printStackTrace();
		}

		return olvsact;
	}
	
	public void setExcelMainHeaderTerritoryComparison(XSSFSheet excelSheet, XSSFCellStyle my_style,TerritorySalesBean inputBean) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 13));
		
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("TERRITORY COMPARISON");
		cell.setCellStyle(my_style);
		
		
		
	 }
	
	private void setExcelHeaderTerritoryComparison(XSSFSheet excelSheet, TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {

		try {
			
			
			
	          Row rowhead = excelSheet.createRow((short) 3);
				
				rowhead.setHeight((short) 350);
				
				Cell cell01 = rowhead.createCell(0);
				cell01.setCellStyle(my_style1);
				cell01.setCellValue("REGION");
				
				Cell cell02 = rowhead.createCell(1);
				cell02.setCellStyle(my_style1);
				cell02.setCellValue(inputBean.getRegion());
				
				Cell cell03 = rowhead.createCell(2);
				cell03.setCellStyle(my_style1);
				cell03.setCellValue("COUNTRY");
				
				Cell cell04= rowhead.createCell(3);
				cell04.setCellStyle(my_style1);
				cell04.setCellValue(inputBean.getCountry());
				
				
				Cell cell05 = rowhead.createCell(4);
				cell05.setCellStyle(my_style1);
				cell05.setCellValue("POL");
				
				Cell cell06 = rowhead.createCell(5);
				cell06.setCellStyle(my_style1);
				cell06.setCellValue(inputBean.getPolregion());
				
				
				
				Row rowhead2 = excelSheet.createRow((short) 4);
					
				  rowhead2.setHeight((short) 350);
				  
				    Cell cell07 = rowhead.createCell(0);
				    cell07.setCellStyle(my_style1);
				    cell07.setCellValue("TERRITORY");
				    excelSheet.setColumnWidth(0,5000);
					
					Cell cell08 = rowhead.createCell(1);
					cell08.setCellStyle(my_style1);
					cell08.setCellValue(inputBean.getTerritorycode());
					
					Cell cell09 = rowhead.createCell(2);
					cell09.setCellStyle(my_style1);
					cell09.setCellValue("YEAR");
					
					Cell cell010 = rowhead.createCell(3);
					cell010.setCellStyle(my_style1);
					cell010.setCellValue(inputBean.getYear());
					
					
					Cell cell011 = rowhead.createCell(4);
					cell011.setCellStyle(my_style1);
					cell011.setCellValue("MONTH");
					
					Cell cell012 = rowhead.createCell(5);
					cell012.setCellStyle(my_style1);
					cell012.setCellValue(inputBean.getMonth());
					
					
           Row row1 = excelSheet.createRow((short) 5);
		    row1.setHeight((short) 350);
			
			Cell cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
			cell1.setCellValue("");
			//excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			
			Cell cell2 = row1.createCell(1);
			cell2.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
			cell2.setCellValue("");
			//excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			
			Cell cell3 = row1.createCell(2);
			cell3.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell3.setCellValue("LINER OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 2, 5));
			
			Cell cell4 = row1.createCell(3);
			cell4.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell4.setCellValue("");
			
			Cell cell5 = row1.createCell(4);
			cell5.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell5.setCellValue("");
			
			Cell cell6 = row1.createCell(5);
			cell6.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell6.setCellValue("");
			
			Cell cell7 = row1.createCell(6);
			cell7.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell7.setCellValue("SALES ALLOCATION");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 6, 9));
			
			Cell cell8 = row1.createCell(7);
			cell8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell8.setCellValue("");
			
			Cell cell9 = row1.createCell(8);
			cell9.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell9.setCellValue("");
			
			Cell cell10 = row1.createCell(9);
			cell10.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell10.setCellValue("");
			
			Cell cell11 = row1.createCell(10);
			cell11.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell11.setCellValue("SALES OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 10, 13));
			
			Cell cell12 = row1.createCell(11);
			cell12.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell12.setCellValue("");
			
			Cell cell13 = row1.createCell(12);
			cell13.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell13.setCellValue("");
			
			Cell cell14 = row1.createCell(13);
			cell14.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell14.setCellValue("");
			
			
			
			Row row2 = excelSheet.createRow((short) 6);
			row2.setHeight((short) 350);
			
			Cell cell15 = row2.createCell(0);
			cell15.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell15.setCellValue("POL");
			//excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));
			
			Cell cell16 = row2.createCell(1);
			cell16.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell16.setCellValue("POD");
			//excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));

			Cell cell17 = row2.createCell(2);
			cell17.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell17.setCellValue("D20");

			Cell cell18 = row2.createCell(3);
			cell18.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell18.setCellValue("D40H");

			Cell cell19 = row2.createCell(4);
			cell19.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell19.setCellValue("R40H");
			
			Cell cell20 = row2.createCell(5);
			cell20.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell20.setCellValue("TEUS");
			
			Cell cell21 = row2.createCell(6);
			cell21.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell21.setCellValue("D20");

			Cell cell23 = row2.createCell(7);
			cell23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell23.setCellValue("D40H");

			Cell cell24 = row2.createCell(8);
			cell24.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell24.setCellValue("R40H");
			
			Cell cell25 = row2.createCell(9);
			cell25.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell25.setCellValue("TEUS");
			
			Cell cell26 = row2.createCell(10);
			cell26.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell26.setCellValue("D20");

			Cell cell27 = row2.createCell(11);
			cell27.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell27.setCellValue("D40H");

			Cell cell28 = row2.createCell(12);
			cell28.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell28.setCellValue("R40H");
			
			Cell cell29 = row2.createCell(13);
			cell29.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell29.setCellValue("TEUS");
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelRowsBudgettabTerritoryComparison(XSSFSheet excelSheet, List<TerritorySalesBean> olvsact,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 7;
		
		try {
			double NA20 = 0.0;
			double NAd40 = 0.0;
			double NAr40 = 0.0;
			double NAo = 0.0;
			
			double NA201 = 0.0;
			double NAd401 = 0.0;
			double NAr401= 0.0;
			double NAo1 = 0.0;
			
			double NA202 = 0.0;
			double NAd402 = 0.0;
			double NAr402= 0.0;
			double NAo2 = 0.0;
			
			
           for (TerritorySalesBean list : olvsact) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;

				
				Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(list.getPolcode());
				//excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1));
				
				Cell cellP0 = row.createCell(count++);
				cellP0.setCellStyle(my_style2);
				cellP0.setCellValue(list.getPodcode());
                //excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				//North Asia
				Cell cellP6 = row.createCell(count++);
				cellP6.setCellStyle(my_style2);
				cellP6.setCellValue(list.getDry20outlook());
				NA20 = NA20 + list.getDry20outlook();
				
				
				Cell cellP7 = row.createCell(count++);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(list.getDry40outlook());
				NAd40 = NAd40 + list.getDry40outlook();
				
				Cell cellP8 = row.createCell(count++);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(list.getReeferoutlook());
				NAr40 = NAr40 + list.getReeferoutlook();

				Cell cellP9 = row.createCell(count++);
				cellP9.setCellStyle(my_style2);
				cellP9.setCellValue(list.getTeusoutlook());
				NAo = NAo + list.getTeusoutlook();

				Cell cellP10 = row.createCell(count++);
				cellP10.setCellStyle(my_style2);
				cellP10.setCellValue(list.getD20teus());
				NA201 = NA201 + list.getD20teus();

				Cell cellP11 = row.createCell(count++);
				cellP11.setCellStyle(my_style2);
				cellP11.setCellValue(list.getD40teus());
				NAd401 = NAd401 + list.getD40teus();
				
				Cell cellP12 = row.createCell(count++);
				cellP12.setCellStyle(my_style2);
				cellP12.setCellValue(list.getR40teus());
				NAr401 = NAr401 + list.getR40teus();
				
				
				Cell cellP13 = row.createCell(count++);
				cellP13.setCellStyle(my_style2);
				cellP13.setCellValue(list.getTotalTeus());
				NAo1 = NAo1 + list.getTotalTeus();
				
				//// SOUTH EAST ASIA OUTLOOK
				Cell cellP14 = row.createCell(count++);
				cellP14.setCellStyle(my_style2);
				cellP14.setCellValue(list.getActd20());
				NA202 = NA202 + list.getActd20();
				
				Cell cellP15 = row.createCell(count++);
				cellP15.setCellStyle(my_style2);
				cellP15.setCellValue(list.getActd40h());
				NAd402 = NAd402 + list.getActd40h();
				
				Cell cellP16 = row.createCell(count++);
				cellP16.setCellStyle(my_style2);
				cellP16.setCellValue(list.getActr40h());
				NAr402 = NAr402 + list.getActr40h();
				
				Cell cellP17 = row.createCell(count++);
				cellP17.setCellStyle(my_style2);
				cellP17.setCellValue(list.getActteus());
				NAo2 = NAo2 + list.getActteus();
				
				
				
			}
			
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);
			//excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
			
			int count = 2;
			
			Cell cellP1 = row.createCell(0);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue("TOTAL");
			excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1));
			//excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NA20);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAd40);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAr40);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAo);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NA201);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAd401);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAr401);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAo1);
			
			//// SOUTH EAST ASIA OUTLOOK 1
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NA202);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAd402);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAr402);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style1); 
			cellP1.setCellValue(NAo2);
			
		
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private String TerritorywriteExcel2(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Territory_Comparison.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Territory_Comparison.xlsx";
}
	


	
	
	/******************************************************/	
	@Override

	public List<TerritorySummaryReport> getLocationSummaryReport2(TerritorySalesBean bean) {
		// //System.out.println("inside");
		return TerritorySalesDAO.getLocationSummaryReport2(bean);
	}
	
	

///location summary 2 excel
	@Override
	public List<TerritorySummaryReport> LocationExportExcel2(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
		
		List<TerritorySummaryReport> olvsact = TerritorySalesDAO.LocationSummaryExportExcel2(inputBean);
		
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Location Summary - II");
			
			// create main header
			setExcelMainHeaderLocationSummary2(excelSheet,my_style);
            
			setExcelHeaderLocationSummary2(excelSheet,inputBean,my_style1,workbook);
			
			setExcelRowsBudgettabLocationSummary2(excelSheet,olvsact,my_style1,my_style2,my_style3,my_style);
			
			// export excell
			String sFileUrl = LocationSummarywriteExcel2(workbook, exportFilesPath);
 
		} catch (Exception e) {
			e.printStackTrace();
		}

		return olvsact;
	}
	
	
	

	private String LocationSummarywriteExcel2(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Location_Summary2_sheet.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Location_Summary2_sheet.xlsx";
}

	public void setExcelMainHeaderLocationSummary2(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 65));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Location Summary List");
		cell.setCellStyle(my_style);
	}
    
	private void setExcelHeaderLocationSummary2(XSSFSheet excelSheet, TerritorySalesBean inputBean, XSSFCellStyle my_style1, XSSFWorkbook workbook) {

		try {
			
			
			
	          Row rowhead = excelSheet.createRow((short) 2);
				
				rowhead.setHeight((short) 350);
				
				
				
				Cell cell0s = rowhead.createCell(0);
				cell0s.setCellStyle(my_style1);
				cell0s.setCellValue("REGION");
				
				Cell cell0s1 = rowhead.createCell(1);
				cell0s1.setCellStyle(my_style1);
				cell0s1.setCellValue(inputBean.getRegion());
				
				Cell celles = rowhead.createCell(2);
				celles.setCellStyle(my_style1);
				celles.setCellValue("COUNTRY");
				
				Cell celles1 = rowhead.createCell(3);
				celles1.setCellStyle(my_style1);
				celles1.setCellValue(inputBean.getCountry());
				
				
				Cell cellts = rowhead.createCell(4);
				cellts.setCellStyle(my_style1);
				cellts.setCellValue("MONTH");
				
				Cell cellts1 = rowhead.createCell(5);
				cellts1.setCellStyle(my_style1);
				cellts1.setCellValue(inputBean.getMonthName());
				
				Cell cellt0s = rowhead.createCell(6);
				cellt0s.setCellStyle(my_style1);
				cellt0s.setCellValue("YEAR");
				
				Cell cellh0s1 = rowhead.createCell(7);
				cellh0s1.setCellStyle(my_style1);
				cellh0s1.setCellValue(inputBean.getYear());

			Row row = excelSheet.createRow((short) 4);
			
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			//cell0.setCellValue("SUMMARY");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 0, 1));
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell2.setCellValue("Far East");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 2, 9));


			Cell cell3 = row.createCell(10);
			cell3.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell3.setCellValue("SOUTH EAST ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 10, 17));


			Cell cell4 = row.createCell(18);
			cell4.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell4.setCellValue("SOUTH ASIA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 18, 25));
			
			Cell cell5 = row.createCell(26);
			cell5.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell5.setCellValue("MIDDLE EAST");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 26, 33));
			
			Cell cell6 = row.createCell(34);
			cell6.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell6.setCellValue("REDSEA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 34, 41));
			
			Cell cell7 = row.createCell(42);
			cell7.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell7.setCellValue("EAST AFRICA");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 42, 49));
			
			Cell cellm8 = row.createCell(50);
			cellm8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm8.setCellValue("MEDITERRANEAN");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 50, 57));
			
			Cell cell8 = row.createCell(58);
			cell8.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell8.setCellValue("TOTAL LOADING");
			excelSheet.addMergedRegion(new CellRangeAddress(4, 4, 58, 65));
			
			
			Row row1 = excelSheet.createRow((short) 5);
			row1.setHeight((short) 350);
			
			Cell cell9 = row1.createCell(0);
			cell9.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 218, 101),0));
			cell9.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 0, 1));
			
			Cell cell10 = row1.createCell(2);
			cell10.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell10.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 2, 5));
			
			Cell cell11 = row1.createCell(6);
			cell11.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell11.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 6, 9));
			
			Cell cell12 = row1.createCell(10);
			cell12.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell12.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 10, 13));
			
			Cell cell13 = row1.createCell(14);
			cell13.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell13.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 14, 17));
			
			Cell cell14 = row1.createCell(18);
			cell14.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell14.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 18, 21));
			
			Cell cell15 = row1.createCell(22);
			cell15.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell15.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 22, 25));
			
			Cell cell16 = row1.createCell(26);
			cell16.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell16.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 26, 29));
			
			Cell cell17 = row1.createCell(30);
			cell17.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell17.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 30, 33));
			
			//
			Cell cell18 = row1.createCell(34);
			cell18.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell18.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 34, 37));
			
			Cell cell19 = row1.createCell(38);
			cell19.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell19.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 38, 41));
			
			Cell cell20 = row1.createCell(42);
			cell20.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell20.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 42, 45));
			
			Cell cell21 = row1.createCell(46);
			cell21.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell21.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 46, 49));
			
			Cell cellm22 = row1.createCell(50);
			cellm22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 50, 53));
			
			Cell cellm23 = row1.createCell(54);
			cellm23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 54, 57));
			
			Cell cell22 = row1.createCell(58);
			cell22.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell22.setCellValue("OUTLOOK");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 58, 61));
			
			Cell cell23 = row1.createCell(62);
			cell23.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell23.setCellValue("REVENUE(USD)");
			excelSheet.addMergedRegion(new CellRangeAddress(5, 5, 62, 65));
			
			Row row2 = excelSheet.createRow((short) 6);
			row2.setHeight((short) 350);
			
			Cell cell25 = row2.createCell(0);
			cell25.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell25.setCellValue("POL");
			excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));

			Cell cell26 = row2.createCell(2);
			cell26.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell26.setCellValue("D20");

			Cell cell27 = row2.createCell(3);
			cell27.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell27.setCellValue("D40H");

			Cell cell28 = row2.createCell(4);
			cell28.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell28.setCellValue("R40H");
			
			Cell cell29 = row2.createCell(5);
			cell29.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell29.setCellValue("TEUS");
			
			Cell cell30 = row2.createCell(6);
			cell30.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell30.setCellValue("D20");

			Cell cell31 = row2.createCell(7);
			cell31.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell31.setCellValue("D40H");

			Cell cell32 = row2.createCell(8);
			cell32.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell32.setCellValue("R40H");
			
			Cell cell33 = row2.createCell(9);
			cell33.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell33.setCellValue("USD");
			
			Cell cell34 = row2.createCell(10);
			cell34.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell34.setCellValue("D20");

			Cell cell35 = row2.createCell(11);
			cell35.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell35.setCellValue("D40H");

			Cell cell36 = row2.createCell(12);
			cell36.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell36.setCellValue("R40H");
			
			Cell cell37 = row2.createCell(13);
			cell37.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell37.setCellValue("TEUS");
			
			Cell cell38 = row2.createCell(14);
			cell38.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell38.setCellValue("D20");

			Cell cell39 = row2.createCell(15);
			cell39.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell39.setCellValue("D40H");

			Cell cell40 = row2.createCell(16);
			cell40.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell40.setCellValue("R40H");
			
			Cell cell41 = row2.createCell(17);
			cell41.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(251, 228, 213),0));
			cell41.setCellValue("USD");
			
			Cell cell42 = row2.createCell(18);
			cell42.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell42.setCellValue("D20");

			Cell cell43 = row2.createCell(19);
			cell43.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell43.setCellValue("D40H");

			Cell cell44 = row2.createCell(20);
			cell44.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell44.setCellValue("R40H");
			
			Cell cell45 = row2.createCell(21);
			cell45.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell45.setCellValue("TEUS");
			
			
			Cell cell46 = row2.createCell(22);
			cell46.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell46.setCellValue("D20");

			Cell cell47 = row2.createCell(23);
			cell47.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell47.setCellValue("D40H");

			Cell cell48 = row2.createCell(24);
			cell48.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell48.setCellValue("R40H");
			
			Cell cell49 = row2.createCell(25);
			cell49.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(217, 226, 243),0));
			cell49.setCellValue("USD");
			
			Cell cell50 = row2.createCell(26);
			cell50.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell50.setCellValue("D20");

			Cell cell51 = row2.createCell(27);
			cell51.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell51.setCellValue("D40H");

			Cell cell52 = row2.createCell(28);
			cell52.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell52.setCellValue("R40H");
			
			Cell cell53 = row2.createCell(29);
			cell53.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell53.setCellValue("TEUS");
			
			
			Cell cell54 = row2.createCell(30);
			cell54.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell54.setCellValue("D20");

			Cell cell55 = row2.createCell(31);
			cell55.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell55.setCellValue("D40H");

			Cell cell56 = row2.createCell(32);
			cell56.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell56.setCellValue("R40H");
			
			Cell cell57 = row2.createCell(33);
			cell57.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(226, 239, 217),0));
			cell57.setCellValue("USD");
			
			
			Cell cell58 = row2.createCell(34);
			cell58.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell58.setCellValue("D20");

			Cell cell59 = row2.createCell(35);
			cell59.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell59.setCellValue("D40H");

			Cell cell60 = row2.createCell(36);
			cell60.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell60.setCellValue("R40H");
			
			Cell cell61 = row2.createCell(37);
			cell61.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell61.setCellValue("TEUS");
			
			
			Cell cell62 = row2.createCell(38);
			cell62.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell62.setCellValue("D20");

			Cell cell63 = row2.createCell(39);
			cell63.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell63.setCellValue("D40H");

			Cell cell64 = row2.createCell(40);
			cell64.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell64.setCellValue("R40H");
			
			Cell cell65 = row2.createCell(41);
			cell65.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 243, 203),0));
			cell65.setCellValue("USD");
			
			
			Cell cell66 = row2.createCell(42);
			cell66.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell66.setCellValue("D20");

			Cell cell67 = row2.createCell(43);
			cell67.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell67.setCellValue("D40H");

			Cell cell68 = row2.createCell(44);
			cell68.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell68.setCellValue("R40H");
			
			Cell cell69 = row2.createCell(45);
			cell69.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell69.setCellValue("TEUS");
			
			
			Cell cell70 = row2.createCell(46);
			cell70.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell70.setCellValue("D20");

			Cell cell71 = row2.createCell(47);
			cell71.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell71.setCellValue("D40H");

			Cell cell72 = row2.createCell(48);
			cell72.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell72.setCellValue("R40H");
			
			Cell cell73 = row2.createCell(49);
			cell73.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(216, 216, 216),0));
			cell73.setCellValue("USD");
			
			
			Cell cellm74 = row2.createCell(50);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(51);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D40H");

		    cellm74 = row2.createCell(52);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(53);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("TEUS");
			
			cellm74 = row2.createCell(54);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D20");

			cellm74 = row2.createCell(55);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("D40H");

			cellm74 = row2.createCell(56);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("R40H");
			
			cellm74 = row2.createCell(57);
			cellm74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(197, 224, 178),0));
			cellm74.setCellValue("USD");
			
			Cell cell74 = row2.createCell(58);
			cell74.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell74.setCellValue("D20");

			Cell cell75 = row2.createCell(59);
			cell75.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell75.setCellValue("D40H");

			Cell cell76 = row2.createCell(60);
			cell76.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell76.setCellValue("R40H");
			
			Cell cell77 = row2.createCell(61);
			cell77.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell77.setCellValue("TEUS");
			
			Cell cell78 = row2.createCell(62);
			cell78.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell78.setCellValue("D20");

			Cell cell79 = row2.createCell(63);
			cell79.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell79.setCellValue("D40H");

			Cell cell80 = row2.createCell(64);
			cell80.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell80.setCellValue("R40H");
			
			Cell cell81 = row2.createCell(65);
			cell81.setCellStyle(my_style1 = dynamicSetCellStyle1(workbook,new java.awt.Color(255, 231, 153),0));
			cell81.setCellValue("USD");
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelRowsBudgettabLocationSummary2(XSSFSheet excelSheet, List<TerritorySummaryReport> olvsact,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle wrapStyle) {
		int record = 7;
		
		try {
			double NA20 = 0.0;
			double NAd40 = 0.0;
			double NAr40 = 0.0;
			double NAo = 0.0;
			
			double NA201 = 0.0;
			double NAd401 = 0.0;
			double NAr401= 0.0;
			double NAo1 = 0.0;
			
			double NA202 = 0.0;
			double NAd402 = 0.0;
			double NAr402= 0.0;
			double NAo2 = 0.0;
			
			double NA203 = 0.0;
			double NAd403 = 0.0;
			double NAr403= 0.0;
			double NAo3 = 0.0;
			
			double NA204 = 0.0;
			double NAd404 = 0.0;
			double NAr404= 0.0;
			double NAo4 = 0.0;
			
			double NA205 = 0.0;
			double NAd405 = 0.0;
			double NAr405= 0.0;
			double NAo5 = 0.0;
			
			double NA206 = 0.0;
			double NAd406 = 0.0;
			double NAr406= 0.0;
			double NAo6 = 0.0;
			
			double NA207 = 0.0;
			double NAd407 = 0.0;
			double NAr407= 0.0;
			double NAo7 = 0.0;
			
			double NA208 = 0.0;
			double NAd408 = 0.0;
			double NAr408= 0.0;
			double NAo8 = 0.0;
			
			double NA209 = 0.0;
			double NAd409 = 0.0;
			double NAr409= 0.0;
			double NAo9 = 0.0;
			
			double NA2010 = 0.0;
			double NAd4010 = 0.0;
			double NAr4010= 0.0;
			double NAo10 = 0.0;
			
			double NA2011 = 0.0;
			double NAd4011 = 0.0;
			double NAr4011= 0.0;
			double NAo11 = 0.0;
			
			double NA2012 = 0.0;
			double NAd4012 = 0.0;
			double NAr4012= 0.0;
			double NAo12 = 0.0;
			
			double NA2013 = 0.0;
			double NAd4013 = 0.0;
			double NAr4013= 0.0;
			double NAo13 = 0.0;
			
			double NA2014 = 0.0;
			double NAd4014 = 0.0;
			double NAr4014= 0.0;
			double NAo14 = 0.0;
			
			double NA2015 = 0.0;
			double NAd4015 = 0.0;
			double NAr4015= 0.0;
			double NAo15 = 0.0;

			for (TerritorySummaryReport blList : olvsact) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				int count = 0;

				
				Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1));
				
				Cell cellP0 = row.createCell(count++);
				cellP0.setCellStyle(my_style2);
     		    cellP0.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1,0,1));
				
				//North Asia
				Cell cellP6 = row.createCell(count++);
				cellP6.setCellStyle(my_style2);
				cellP6.setCellValue(Integer.parseInt(blList.getNAod20()));
				NA20 = NA20 + Integer.parseInt(blList.getNAod20());
				
				
				Cell cellP7 = row.createCell(count++);
				cellP7.setCellStyle(my_style2);
				cellP7.setCellValue(Integer.parseInt(blList.getNAod40h()));
				NAd40 = NAd40 + Integer.parseInt(blList.getNAod40h());
				
				Cell cellP8 = row.createCell(count++);
				cellP8.setCellStyle(my_style2);
				cellP8.setCellValue(Integer.parseInt(blList.getNAor40h()));
				NAr40 = NAr40 + Integer.parseInt(blList.getNAor40h());

				Cell cellP9 = row.createCell(count++);
				cellP9.setCellStyle(my_style2);
				cellP9.setCellValue(Integer.parseInt(blList.getNAotues()));
				NAo = NAo + Integer.parseInt(blList.getNAotues());

				Cell cellP10 = row.createCell(count++);
				cellP10.setCellStyle(my_style2);
				cellP10.setCellValue(Double.parseDouble(blList.getNArd20()));
				NA201 = NA201 + Double.parseDouble(blList.getNArd20());

				Cell cellP11 = row.createCell(count++);
				cellP11.setCellStyle(my_style2);
				cellP11.setCellValue(Double.parseDouble(blList.getNArd40h()));
				NAd401 = NAd401 + Double.parseDouble(blList.getNArd40h());
				
				Cell cellP12 = row.createCell(count++);
				cellP12.setCellStyle(my_style2);
				cellP12.setCellValue(Double.parseDouble(blList.getNArr40h()));
				NAr401 = NAr401 + Double.parseDouble(blList.getNArr40h());
				
				
				Cell cellP13 = row.createCell(count++);
				cellP13.setCellStyle(my_style2);
				cellP13.setCellValue(Double.parseDouble(blList.getNArusd()));
				NAo1 = NAo1 + Double.parseDouble(blList.getNArusd());
				
				//// SOUTH EAST ASIA OUTLOOK
				Cell cellP14 = row.createCell(count++);
				cellP14.setCellStyle(my_style2);
				cellP14.setCellValue(Integer.parseInt(blList.getSEAod20()));
				NA202 = NA202 + Integer.parseInt(blList.getSEAod20());
				
				Cell cellP15 = row.createCell(count++);
				cellP15.setCellStyle(my_style2);
				cellP15.setCellValue(Integer.parseInt(blList.getSEAod40h()));
				NAd402 = NAd402 + Integer.parseInt(blList.getSEAod40h());
				
				Cell cellP16 = row.createCell(count++);
				cellP16.setCellStyle(my_style2);
				cellP16.setCellValue(Integer.parseInt(blList.getSEAor40h()));
				NAr402 = NAr402 + Integer.parseInt(blList.getSEAor40h());
				
				Cell cellP17 = row.createCell(count++);
				cellP17.setCellStyle(my_style2);
				cellP17.setCellValue(Integer.parseInt(blList.getSEAotues()));
				NAo2 = NAo2 + Integer.parseInt(blList.getSEAotues());
				
				//South East Asia REVENUE(USD)Cell cellP1 = row.createCell(count++);
				cellP1.setCellStyle(my_style2); 
				cellP1.setCellValue(blList.getCustcode());
				
				
				Cell cellP18 = row.createCell(count++);
				cellP18.setCellStyle(my_style2);
				cellP18.setCellValue(Double.parseDouble(blList.getSEArd20()));
				NA203 = NA203 + Double.parseDouble(blList.getSEArd20());
				
				Cell cellP19 = row.createCell(count++);
				cellP19.setCellStyle(my_style2);
				cellP19.setCellValue(Double.parseDouble(blList.getSEArd40h()));
				NAd403 = NAd403 + Double.parseDouble(blList.getSEArd40h());

				Cell cellP20 = row.createCell(count++);
				cellP20.setCellStyle(my_style2);
				cellP20.setCellValue(Double.parseDouble(blList.getSEArr40h()));
				NAr403 = NAr403 + Double.parseDouble(blList.getSEArr40h());

				Cell cellP21 = row.createCell(count++);
				cellP21.setCellStyle(my_style2);
				cellP21.setCellValue(Double.parseDouble(blList.getSEArusd()));
				NAo3 = NAo3 + Double.parseDouble(blList.getSEArusd());
                
				///    SOUTH ASIA  OUTLOOK
				Cell cellP22 = row.createCell(count++);
				cellP22.setCellStyle(my_style2);
				cellP22.setCellValue(Integer.parseInt(blList.getSAod20()));
				NA204 = NA204 + Integer.parseInt(blList.getSAod20());

				Cell cellP23 = row.createCell(count++);
				cellP23.setCellStyle(my_style2);
				cellP23.setCellValue(Integer.parseInt(blList.getSAod40h()));
				NAd404 = NAd404 + Integer.parseInt(blList.getSAod40h());
				
				Cell cellP24 = row.createCell(count++);
				cellP24.setCellStyle(my_style2);
				cellP24.setCellValue(Integer.parseInt(blList.getSAor40h()));
				NAr404 = NAr404 + Integer.parseInt(blList.getSAor40h());
				
				
				Cell cellP25 = row.createCell(count++);
				cellP25.setCellStyle(my_style2);
				cellP25.setCellValue(Integer.parseInt(blList.getSAotues()));
				NAo4 = NAo4 + Integer.parseInt(blList.getSAotues());
				
				//// SOUTH ASIA  REVENUE(USD)
				Cell cellP26 = row.createCell(count++);
				cellP26.setCellStyle(my_style2);
				cellP26.setCellValue(Double.parseDouble(blList.getSArd20()));
				NA205 = NA205 + Double.parseDouble(blList.getSArd20());
				
				Cell cellP27 = row.createCell(count++);
				cellP27.setCellStyle(my_style2);
				cellP27.setCellValue(Double.parseDouble(blList.getSArd40h()));
				NAd405= NAd405 + Double.parseDouble(blList.getSArd40h());
				
				Cell cellP28 = row.createCell(count++);
				cellP28.setCellStyle(my_style2);
				cellP28.setCellValue(Double.parseDouble(blList.getSArr40h()));
				NAr405 = NAr405 + Double.parseDouble(blList.getSArr40h());
				
				Cell cellP29 = row.createCell(count++);
				cellP29.setCellStyle(my_style2);
				cellP29.setCellValue(Double.parseDouble(blList.getSArusd()));
				NAo5 = NAo5 + Double.parseDouble(blList.getSEArusd());
				
				//   MIDDLE EAST OUTLOOK
				Cell cellP30 = row.createCell(count++);
				cellP30.setCellStyle(my_style2);
				cellP30.setCellValue(Integer.parseInt(blList.getMEod20()));
				NA206 = NA206 + Integer.parseInt(blList.getMEod20());
				
				Cell cellP31 = row.createCell(count++);
				cellP31.setCellStyle(my_style2);
				cellP31.setCellValue(Integer.parseInt(blList.getMEod40h()));
				NAd406 = NAd406 + Integer.parseInt(blList.getMEod40h());

				Cell cellP32 = row.createCell(count++);
				cellP32.setCellStyle(my_style2);
				cellP32.setCellValue(Integer.parseInt(blList.getMEor40h()));
				NAr406 = NAr406 + Integer.parseInt(blList.getMEor40h());

				Cell cellP33 = row.createCell(count++);
				cellP33.setCellStyle(my_style2);
				cellP33.setCellValue(Integer.parseInt(blList.getMEotues()));
				NAo6 = NAo6 + Integer.parseInt(blList.getMEotues());
				
				// MIDDLE EAST REVENUE(USD)
				Cell cellP34 = row.createCell(count++);
				cellP34.setCellStyle(my_style2);
				cellP34.setCellValue(Double.parseDouble(blList.getMErd20()));
				NA207 = NA207 + Double.parseDouble(blList.getMErd20());

				Cell cellP35 = row.createCell(count++);
				cellP35.setCellStyle(my_style2);
				cellP35.setCellValue(Double.parseDouble(blList.getMErd40h()));
				NAd407 = NAd407 + Double.parseDouble(blList.getMErd40h());
				
				Cell cellP36 = row.createCell(count++);
				cellP36.setCellStyle(my_style2);
				cellP36.setCellValue(Double.parseDouble(blList.getMErr40h()));
				NAr407 = NAr407 + Double.parseDouble(blList.getMErr40h());
				
				Cell cellP37 = row.createCell(count++);
				cellP37.setCellStyle(my_style2);
				cellP37.setCellValue(Double.parseDouble(blList.getMErusd()));
				NAo7 = NAo7 + Double.parseDouble(blList.getMErusd());
				
				// REDSEA OUTLOOK 
				Cell cellP38 = row.createCell(count++);
				cellP38.setCellStyle(my_style2);
				cellP38.setCellValue(Integer.parseInt(blList.getRSod20()));
				NA208 = NA208 + Integer.parseInt(blList.getRSod20());
				
				Cell cellP39 = row.createCell(count++);
				cellP39.setCellStyle(my_style2);
				cellP39.setCellValue(Integer.parseInt(blList.getRSod40h()));
				NAd408 = NAd408 + Integer.parseInt(blList.getRSod40h());
				
				Cell cellP40 = row.createCell(count++);
				cellP40.setCellStyle(my_style2);
				cellP40.setCellValue(Integer.parseInt(blList.getRSor40h()));
				NAr408 = NAr408 + Integer.parseInt(blList.getRSor40h());
				
				Cell cellP41 = row.createCell(count++);
				cellP41.setCellStyle(my_style2);
				cellP41.setCellValue(Integer.parseInt(blList.getRSotues()));
				NAo8 = NAo8 + Integer.parseInt(blList.getRSotues());
				
				// REDSEA REVENUE(USD)
				Cell cellP42 = row.createCell(count++);
				cellP42.setCellStyle(my_style2);
				cellP42.setCellValue(Double.parseDouble(blList.getRSrd20()));
				NA209 = NA209 + Double.parseDouble(blList.getRSrd20());
				
				Cell cellP43 = row.createCell(count++);
				cellP43.setCellStyle(my_style2);
				cellP43.setCellValue(Double.parseDouble(blList.getRSrd40h()));
				NAd409 = NAd409 + Double.parseDouble(blList.getRSrd40h());

				Cell cellP44 = row.createCell(count++);
				cellP44.setCellStyle(my_style2);
				cellP44.setCellValue(Double.parseDouble(blList.getRSrr40h()));
				NAr409 = NAr409 + Double.parseDouble(blList.getRSrr40h());

				Cell cellP45 = row.createCell(count++);
				cellP45.setCellStyle(my_style2);
				cellP45.setCellValue(Double.parseDouble(blList.getRSrusd()));
				NAo9 = NAo9 + Double.parseDouble(blList.getRSrusd());
				
				/// EAST AFRICA OUTLOOK

				Cell cellP46 = row.createCell(count++);
				cellP46.setCellStyle(my_style2);
				cellP46.setCellValue(Integer.parseInt(blList.getEAod20()));
				NA2010 = NA2010 + Integer.parseInt(blList.getEAod20());

				Cell cellP47 = row.createCell(count++);
				cellP47.setCellStyle(my_style2);
				cellP47.setCellValue(Integer.parseInt(blList.getEAod40h()));
				NAd4010 = NAd4010 + Integer.parseInt(blList.getEAod40h());
				
				Cell cellP48 = row.createCell(count++);
				cellP48.setCellStyle(my_style2);
				cellP48.setCellValue(Integer.parseInt(blList.getEAor40h()));
				NAr4010 = NAr4010 + Integer.parseInt(blList.getEAor40h());
				
				
				Cell cellP49 = row.createCell(count++);
				cellP49.setCellStyle(my_style2);
				cellP49.setCellValue(Integer.parseInt(blList.getEAotues()));
				NAo10 = NAo10 + Integer.parseInt(blList.getEAotues());
				
				/// EAST AFRICA REVENUE(USD)
				Cell cellP50 = row.createCell(count++);
				cellP50.setCellStyle(my_style2);
				cellP50.setCellValue(Double.parseDouble(blList.getEArd20()));
				NA2011 = NA2011 + Double.parseDouble(blList.getEArd20());
				
				Cell cellP51 = row.createCell(count++);
				cellP51.setCellStyle(my_style2);
				cellP51.setCellValue(Double.parseDouble(blList.getEArd40h()));
				NAd4011 = NAd4011 + Double.parseDouble(blList.getEArd40h());
				
				Cell cellP52 = row.createCell(count++);
				cellP52.setCellStyle(my_style2);
				cellP52.setCellValue(Double.parseDouble(blList.getEArr40h()));
				NAr4011 = NAr4011 + Double.parseDouble(blList.getEArr40h());
				
				Cell cellP53 = row.createCell(count++);
				cellP53.setCellStyle(my_style2);
				cellP53.setCellValue(Double.parseDouble(blList.getEArusd()));
				NAo11 = NAo11 + Double.parseDouble(blList.getEArusd());
				
				/// MEDITERRANEAN OUTLOOK

				Cell cellPm46 = row.createCell(count++);
				cellPm46.setCellStyle(my_style2);
				cellPm46.setCellValue(Integer.parseInt(blList.getMEDod20()));
				NA2012 = NA2012 + Integer.parseInt(blList.getMEDod20());

				Cell cellPm47 = row.createCell(count++);
				cellPm47.setCellStyle(my_style2);
				cellPm47.setCellValue(Integer.parseInt(blList.getMEDod40h()));
				NAd4012 = NAd4012 + Integer.parseInt(blList.getMEDod40h());
				
				Cell cellPm48 = row.createCell(count++);
				cellPm48.setCellStyle(my_style2);
				cellPm48.setCellValue(Integer.parseInt(blList.getMEDor40h()));
				NAr4012 = NAr4012 + Integer.parseInt(blList.getMEDor40h());
				
				
				Cell cellPm49 = row.createCell(count++);
				cellPm49.setCellStyle(my_style2);
				cellPm49.setCellValue(Integer.parseInt(blList.getMEDotues()));
				NAo12 = NAo12 + Integer.parseInt(blList.getMEDotues());
				
				/// MEDITERRANEAN REVENUE(USD)
				Cell cellPm50 = row.createCell(count++);
				cellPm50.setCellStyle(my_style2);
				cellPm50.setCellValue(Double.parseDouble(blList.getMEDrd20()));
				NA2013 = NA2013 + Double.parseDouble(blList.getMEDrd20());
				
				Cell cellPm51 = row.createCell(count++);
				cellPm51.setCellStyle(my_style2);
				cellPm51.setCellValue(Double.parseDouble(blList.getMEDrd40h()));
				NAd4013 = NAd4013 + Double.parseDouble(blList.getMEDrd40h());
				
				Cell cellPm52 = row.createCell(count++);
				cellPm52.setCellStyle(my_style2);
				cellPm52.setCellValue(Double.parseDouble(blList.getMEDrr40h()));
				NAr4013 = NAr4013 + Double.parseDouble(blList.getMEDrr40h());
				
				Cell cellPm53 = row.createCell(count++);
				cellPm53.setCellStyle(my_style2);
				cellPm53.setCellValue(Double.parseDouble(blList.getMEDrusd()));
				NAo13 = NAo13 + Double.parseDouble(blList.getMEDrusd());
				
				//   TOTAL LOADING OUTLOOK
				Cell cellP54 = row.createCell(count++);
				cellP54.setCellStyle(my_style2);
				cellP54.setCellValue(Integer.parseInt(blList.getTOTLod20()));
				NA2014 = NA2014 + Integer.parseInt(blList.getTOTLod20());
				
				Cell cellP55 = row.createCell(count++);
				cellP55.setCellStyle(my_style2);
				cellP55.setCellValue(Integer.parseInt(blList.getTOTLod40h()));
				NAd4014 = NAd4014 + Integer.parseInt(blList.getTOTLod40h());

				Cell cellP56 = row.createCell(count++);
				cellP56.setCellStyle(my_style2);
				cellP56.setCellValue(Integer.parseInt(blList.getTOTLor40h()));
				NAr4014 = NAr4014 + Integer.parseInt(blList.getTOTLor40h());

				Cell cellP57 = row.createCell(count++);
				cellP57.setCellStyle(my_style2);
				cellP57.setCellValue(Integer.parseInt(blList.getTOTLotues()));
				NAo14 = NAo14 + Integer.parseInt(blList.getTOTLotues());
                
			    //   TOTAL LOADING REVENUE(USD)
				
				Cell cellP58 = row.createCell(count++);
				cellP58.setCellStyle(my_style2);
				cellP58.setCellValue(Double.parseDouble(blList.getTOTLrd20()));
				NA2015 = NA2015 + Double.parseDouble(blList.getTOTLrd20());

				Cell cellP59 = row.createCell(count++);
				cellP59.setCellStyle(my_style2);
				cellP59.setCellValue(Double.parseDouble(blList.getTOTLrd40h()));
				NAd4015 = NAd4015 + Double.parseDouble(blList.getTOTLrd40h());
				
				Cell cellP60 = row.createCell(count++);
				cellP60.setCellStyle(my_style2);
				cellP60.setCellValue(Double.parseDouble(blList.getTOTLrr40h()));
				NAr4015 = NAr4015 + Double.parseDouble(blList.getTOTLrr40h());
				
				Cell cellP61 = row.createCell(count++);
				cellP61.setCellStyle(my_style2);
				cellP61.setCellValue(Double.parseDouble(blList.getTOTLrusd()));
				NAo15 = NAo15 + Double.parseDouble(blList.getTOTLrusd());
				
				
				
			}
			
			Row row = excelSheet.createRow(record++);
			row.setHeight((short) 350);
			excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 1)); 
			
			int count = 2;
			
			Cell cellP1 = row.createCell(0);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue("TOTAL");
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA20);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd40);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr40);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA201);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd401);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr401);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo1);
			
			//// SOUTH EAST ASIA OUTLOOK 1
			
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA202);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd402);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr402);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo2);
			
		//// SOUTH EAST ASIA OUTLOOK 2
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA203);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd403);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr403);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo3);
			
		//// SOUTH ASIA  REVENUE(USD) 1
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NA204);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAd404);
			
			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAr404);

			cellP1 = row.createCell(count++);
			cellP1.setCellStyle(my_style2); 
			cellP1.setCellValue(NAo4);
			
		//// SOUTH ASIA  REVENUE(USD) 2
			
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA205);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd405);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr405);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo5);
					
					//   MIDDLE EAST OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA206);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd406);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr406);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo6);
					
				//   MIDDLE EAST OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA207);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd407);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr407);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo7);	
					
					// REDSEA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA208);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd408);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr408);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo8);
					
				/// REDSEA OUTLOOK  2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA209);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd409);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr409);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo9);		
					
					
					/// EAST AFRICA OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4010);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4010);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo10);
					
					/// EAST AFRICA OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4011);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4011);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo11);	
					
					/// MEDITERRANEAN OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4012);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4012);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo12);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4013);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4013);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo13);	
					
					
				//   TOTAL LOADING OUTLOOK 1
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4014);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4014);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo14);
					
					/// MEDITERRANEAN OUTLOOK 2
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NA2015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAd4015);
					
					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAr4015);

					cellP1 = row.createCell(count++);
					cellP1.setCellStyle(my_style2); 
					cellP1.setCellValue(NAo15);	
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int getFileUploadCount(String fromDate, String toDate, String pol) {
		// TODO Auto-generated method stub
		
		return TerritorySalesDAO.getFileUploadCount(fromDate, toDate, pol);
	}

	@Override
	public TerritoryRevenueBean insertFilesNew(String code, String filename, String filepath, String pol, String seq, String fromDate, String toDate, String month) {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.insertFilesNew(code, filename, filepath, pol, seq, fromDate, toDate, month);
	}

	@Override
	public TerritorySalesBean deleteTerritory(String taCode) {
		return TerritorySalesDAO.deleteTerritory(taCode);
	}
	
	
	
	/// Territory Summary - I excel 
	
		
	@Override
	public TerritorySalesResultBean getTerritorySummaryexportExcelNew(TerritorySalesBean inputBean, String exportFilesPath) throws Exception {
		
		TerritorySalesResultBean territorySalesResultBean = new TerritorySalesResultBean();
		
		LinkedHashMap<String, Map<String, List<LocalDtlBean>>> mapnew = TerritorySalesDAO.getTerritorSummaryReport1(inputBean);
		
		TerritorySalesResultBean podListExcel = TerritorySalesDAO.getPODListForExcel(inputBean);

         
		try {
			  // Blank workbook
						XSSFWorkbook workbook = new XSSFWorkbook();
						XSSFCellStyle my_style = workbook.createCellStyle();
						my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
						my_style.setAlignment(my_style.ALIGN_CENTER);
						my_style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
						my_style.setFillPattern(my_style.SOLID_FOREGROUND);
						Font font = workbook.createFont();
						font.setFontHeight((short) 200);
						font.setFontName("Century Gothic");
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
						font1.setFontName("Century Gothic");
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
						
						XSSFCellStyle color2 = workbook.createCellStyle();
						color2.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
						color2.setFillPattern(my_style.SOLID_FOREGROUND);
						color2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						//color2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
						Font font4 = workbook.createFont();
						font4.setFontHeight((short) 200);
						font4.setFontName("Century Gothic");
						//font4.setColor(HSSFColor.YELLOW.index);
						font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font4.setFontHeightInPoints((short) 10);
						color2.setFont(font4);
						
						XSSFCellStyle color3= workbook.createCellStyle();
						color3.setFillForegroundColor(IndexedColors.TAN.getIndex());
						color3.setFillPattern(my_style.SOLID_FOREGROUND);
						color3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
						color3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
						Font font5 = workbook.createFont();
						font5.setFontHeight((short) 200);
						font5.setFontName("Century Gothic");
						//font4.setColor(HSSFColor.YELLOW.index);
						font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font5.setFontHeightInPoints((short) 10);
						color3.setFont(font5);
						  
						
						
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Territory_Summary_I");
			//int cnt = podListExcel.getPodListForExcel().size()*4;

			// create main header
			setExcelMainHeaderTerrSummaryI(excelSheet,my_style);
            
			setExcelHeaderTerrSummaryI(excelSheet,podListExcel,my_style1,workbook,color2,color3, mapnew,my_style2);
			
			
			 
			
		//	setExcelRowsTerrSummaryI(excelSheet,mapnew,my_style1,my_style2,my_style3,my_style);
			// export excell
			String sFileUrl = TerrSummaryIwriteExcel(workbook, exportFilesPath);
 
		} catch (Exception e) {
			e.printStackTrace();
		}

		return territorySalesResultBean;
	}
	
	

	
	


	private String TerrSummaryIwriteExcel(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Territory_Summary_sheet_I.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Territory_Summary_sheet_I.xlsx";
}
	
	public void setExcelMainHeaderTerrSummaryI(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 130));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Territory Summary List -I");
		cell.setCellStyle(my_style);
	}
	
private XSSFCellStyle dynamicSetCellStyle(XSSFWorkbook workbook,Color color,int id){
		
		
		
		XSSFCellStyle projStyle = workbook.createCellStyle();
		XSSFColor my_color_flag = new XSSFColor(color);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Century Gothic");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);
		
 			projStyle.setFont(font1);
			projStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			projStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			projStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			projStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			projStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			projStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			projStyle.setFillForegroundColor(my_color_flag);	
		 
		return projStyle;
	}
    
	private void setExcelHeaderTerrSummaryI(XSSFSheet excelSheet, TerritorySalesResultBean resbean, XSSFCellStyle my_style1, XSSFWorkbook workbook,XSSFCellStyle color2,XSSFCellStyle color3, LinkedHashMap<String, Map<String, List<LocalDtlBean>>> mapnew, XSSFCellStyle my_style2 ) {

		try {
			
			
			
			
			int rowCnt = 2;
			int colCnt = 1;
			int firstrow, lastrow=0;
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4 = dynamicSetCellStyle(workbook,new java.awt.Color(178, 188, 198),0);
			
			for(int i=0;i<resbean.getPodListForExcel().size();i++) {
				
				colCnt = rowCnt++;
				////System.out.println("ROW "+colCnt);
				int portcnt = resbean.getPodListForExcel().get(i).getlTerritorySalesBean().size();

				Row row = excelSheet.createRow((short) colCnt);
				row.setHeight((short) 350);
				
				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(color2);
				cell0.setCellValue(resbean.getPodListForExcel().get(i).getRegion());
				excelSheet.addMergedRegion(new CellRangeAddress(colCnt,colCnt, 0, portcnt*8)); 
				
				firstrow=colCnt+1;
				
				String podregion =  resbean.getPodListForExcel().get(i).getRegCode();
				
				for(int o = 0; o>=portcnt;o++) {
					
					cell0 = row.createCell(o);
					cell0.setCellStyle(color2);
					cell0.setCellValue("");
					
				}
				  
 
				colCnt = rowCnt++;
				////System.out.println("ROW 1"+colCnt);

				Row row1 = excelSheet.createRow((short) colCnt);
 				row1.setHeight((short) 350);
				
				Cell cell1 = row1.createCell(0);
				cell1.setCellStyle(color3);
				cell1.setCellValue("CUSTOMER");
				excelSheet.addMergedRegion(new CellRangeAddress(colCnt,colCnt+1, 0, 0)); 
				excelSheet.createFreezePane(1, 2);

				//excelSheet.setColumnWidth(0, (int) ((120 * 7) / ((double) 1 / 20)));
				
				int colcount = 1;
				int colcount1 = 1;
				
 				
				//colCnt++;
				
				////System.out.println("ROW 2"+colCnt);

				Row row2 = excelSheet.createRow((short) colCnt+1);
	 			row2.setHeight((short) 350);	
	 			int colcountnew = 1;
	 			int checkrow = colCnt;
				
			for(int j=0; j<resbean.getPodListForExcel().get(i).getlTerritorySalesBean().size(); j++) {
			 	 
 				 colcount1 = colcount++; 
 				 
				int colcount2 = colcount1 + 7; 
				
				
				Cell cell2 = row1.createCell(colcount1);
				cell2.setCellStyle(color3);
				cell2.setCellValue(resbean.getPodListForExcel().get(i).getlTerritorySalesBean().get(j).getPod());
				excelSheet.addMergedRegion(new CellRangeAddress(checkrow,checkrow, colcount1, colcount2)); 	
				
				////System.out.println("POD Merge"+checkrow+"----"+checkrow+"---"+colcount1+"---"+colcount2);
 				
			//	int dtlcnt = colcount2;
				


				Cell cell3 = row2.createCell(colcountnew++);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("D20 Teus");
				
				
				Cell cell4 = row2.createCell(colcountnew++);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("D40 Teus");
				
		 
				
				Cell cell5 = row2.createCell(colcountnew++);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("R40 Teus");
		 
				Cell cell6 = row2.createCell(colcountnew++);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Total Teus");
				
				Cell cell7 = row2.createCell(colcountnew++);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("D20 Rev");
			 
				
				Cell cell8 = row2.createCell(colcountnew++);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("D40 Rev");				
				  
				
				Cell cell9 = row2.createCell(colcountnew++);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("R40 Rev");
				
			
				Cell cell10 = row2.createCell(colcountnew++);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("Total Revenue");
				
				////System.out.println("type Merge"+colcountnew);

				
				colcountnew = colcount2;
				
				colcountnew++;
 				
				
				colCnt = rowCnt;
					
				colcount = colcount2;
				colcount++; 
				
 			   
			
			}
			
			int datarow = colCnt + 1;
			int datarownew = datarow;
			
			
			 for (Map.Entry<String, Map<String, List<LocalDtlBean>>> parentmap : mapnew.entrySet()) {
				  for (Map.Entry<String, List<LocalDtlBean>> childmap : parentmap.getValue().entrySet()) {
					  
					  if (podregion.equalsIgnoreCase(childmap.getValue().get(0).getRegionCode()))
					  {
						  
					 
					  datarownew = datarow;
					  Row row5 = excelSheet.createRow((short) datarownew);
					  row5.setHeight((short) 350);	
			 			int count = 0;
			 			
			 			String cusname = childmap.getKey();
			 			
			 			
						  Cell cell10 = row5.createCell(count++);
						  cell10.setCellStyle(my_style2);
						  cell10.setCellValue(cusname);					 			
						 
						
					 
						 for (int k=0; k<childmap.getValue().size(); k++ ) {
							 
						
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getD20teus());
				 			
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getD40teus());
				 			
				 			
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getR40teus());
				 			
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getTotteus());
				 			
				 		   if (cusname.equalsIgnoreCase("Total")) {
				 			     cell10 = row5.createCell(count++);
							     cell10.setCellStyle(my_style4);
							     cell10.setCellType(1);
					 			 cell10.setCellValue("FA");
				 		   }else {
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getD20());
				 		   }
				 		   
				 		   if (cusname.equalsIgnoreCase("Total")) {
				 			     cell10 = row5.createCell(count++);
							     cell10.setCellStyle(my_style4);
							     cell10.setCellType(1);
					 			 cell10.setCellValue("FA");
				 		   }else {				 			
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getD40());
				 		   }
				 			
				 		   if (cusname.equalsIgnoreCase("Total")) {
				 			     cell10 = row5.createCell(count++);
							     cell10.setCellStyle(my_style4);
							     cell10.setCellType(1);
					 			 cell10.setCellValue("FA");
				 		   }else {
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getR40());
				 		   }
				 		   
				 		    cell10 = row5.createCell(count++);
				 		    cell10.setCellStyle(my_style2);
				 		    cell10.setCellValue(childmap.getValue().get(k).getTotrev());
				 		    
							 							 
					 }
						 
						
						 datarow++;
				  }
				 
				  }
				
			 }
			
			  lastrow=datarow;
			  excelSheet.groupRow(firstrow, lastrow);
			  excelSheet.setRowGroupCollapsed(firstrow, true);
			  
			  
			 ////System.out.println(podregion +"<----REGION COUNT CHCEK ---->" +datarownew);
			 
			rowCnt=datarow+5;
		 
			 
	 
			
			
			
     } 
		}catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	
 		

	private void setExcelRowsTerrSummaryI(XSSFSheet excelSheet, HashMap<String, Map<String, List<LocalDtlBean>>> mapnew,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style) {
		
		try {
			
			int colcnt = 5;
			int colcntnew = 0;
		
			 for (Map.Entry<String, Map<String, List<LocalDtlBean>>> parentmap : mapnew.entrySet()) {
				  for (Map.Entry<String, List<LocalDtlBean>> childmap : parentmap.getValue().entrySet()) {
					  colcntnew = colcnt;
					  Row row = excelSheet.createRow((short) colcntnew);
			 			row.setHeight((short) 350);	
			 			int count = 0;
			 			
			 			String cusname = childmap.getKey();
			 			
			 			
						  Cell cell1 = row.createCell(count++);
				 			 cell1.setCellStyle(my_style2);
				 			 cell1.setCellValue(cusname);					 			
						 
						
					 
						 for (int i=0; i<childmap.getValue().size(); i++ ) {
							 
						
				 			Cell cell2 = row.createCell(count++);
				 			cell2.setCellStyle(my_style2);
				 			cell2.setCellValue(childmap.getValue().get(i).getD20teus());
				 			
				 			Cell cell3 = row.createCell(count++);
				 			cell3.setCellStyle(my_style2);
				 			cell3.setCellValue(childmap.getValue().get(i).getD40teus());
				 			
				 			
				 			Cell cell4 = row.createCell(count++);
				 			cell4.setCellStyle(my_style2);
				 			cell4.setCellValue(childmap.getValue().get(i).getR40teus());
				 			
				 			Cell cell5 = row.createCell(count++);
				 			cell5.setCellStyle(my_style2);
				 			cell5.setCellValue(childmap.getValue().get(i).getTotteus());
				 			
				 			
				 			Cell cell6 = row.createCell(count++);
				 			cell6.setCellStyle(my_style2);
				 			cell6.setCellValue(childmap.getValue().get(i).getD20());
				 			
				 			Cell cell7 = row.createCell(count++);
				 			cell7.setCellStyle(my_style2);
				 			cell7.setCellValue(childmap.getValue().get(i).getD40());
				 			
				 			Cell cell8 = row.createCell(count++);
				 			cell8.setCellStyle(my_style2);
				 			cell8.setCellValue(childmap.getValue().get(i).getR40());
				 			
				 			Cell cell9 = row.createCell(count++);
				 			cell9.setCellStyle(my_style2);
				 			cell9.setCellValue(childmap.getValue().get(i).getTotrev());
							 							 
					 }
						 colcnt++;
				  }
			 }
	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public TerritorySalesResultBean getPODListForExcel(TerritorySalesBean bean) {
		return TerritorySalesDAO.getPODListForExcel(bean);
		
	}

	

	@Override
	public TerritorySalesBean getTerritoryAllExportExcel(TerritorySalesBean bean, String exportFilesPath)
			throws Exception {
		TerritorySalesBean salesBean = new TerritorySalesBean();
		TerritorySalesBean podListExcel =TerritorySalesDAO.getTerritoryAllocationAllReport(bean);
		List<Map<String, Object>> mapnew=  podListExcel.getTerritorycodeList();
		Map<String, List<TerritorySalesBean>> datarow=  podListExcel.getTerrAllocationAllReport();
		Map<String, List<TerritorySalesBean>> total=  podListExcel.getTerrAllocationAllTotalReport();
		
		
		try {
			  // Blank workbook
						XSSFWorkbook workbook = new XSSFWorkbook();
						XSSFCellStyle my_style = workbook.createCellStyle();
						my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
						my_style.setAlignment(my_style.ALIGN_CENTER);
						my_style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
						my_style.setFillPattern(my_style.SOLID_FOREGROUND);
						Font font = workbook.createFont();
						font.setFontHeight((short) 200);
						font.setFontName("Century Gothic");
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
						font1.setFontName("Century Gothic");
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
						
						XSSFCellStyle color2 = workbook.createCellStyle();
						color2.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
						color2.setFillPattern(my_style.SOLID_FOREGROUND);
						color2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						//color2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
						Font font4 = workbook.createFont();
						font4.setFontHeight((short) 200);
						font4.setFontName("Century Gothic");
						//font4.setColor(HSSFColor.YELLOW.index);
						font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font4.setFontHeightInPoints((short) 10);
						color2.setFont(font4);
						
						XSSFCellStyle color3= workbook.createCellStyle();
						color3.setFillForegroundColor(IndexedColors.TAN.getIndex());
						color3.setFillPattern(my_style.SOLID_FOREGROUND);
						color3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
						color3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
						Font font5 = workbook.createFont();
						font5.setFontHeight((short) 200);
						font5.setFontName("Century Gothic");
						//font4.setColor(HSSFColor.YELLOW.index);
						font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font5.setFontHeightInPoints((short) 10);
						color3.setFont(font5);
						
						
						
				
						// Create a blank sheet
						XSSFSheet excelSheet = workbook.createSheet("All_Territory_Allocation");
						//int cnt = podListExcel.getPodListForExcel().size()*4;

						// create main header
						setExcelMainHeaderAllocation1(excelSheet,my_style);
			            
						setExcelHeaderAllocation(excelSheet,podListExcel,my_style1,workbook,color2,color3, mapnew,my_style2);
												
						 
						setExcelRowsallocation(excelSheet,datarow,my_style1,my_style2,my_style3,my_style);
						//setExcelRowsallocationTotal(excelSheet,total,my_style1,my_style2,my_style3,my_style);
						// export excell
						String sFileUrl = TerrSummaryIwriteExcel1(workbook, exportFilesPath);		
						  
						
		}catch (Exception e) {
			// TODO: handle exception
		}
		
		return salesBean;
	}
	
	

	

	private String TerrSummaryIwriteExcel1(XSSFWorkbook workbook, String path) {
		String sOutFile = path + "/All_Territory_Allocation.xlsx";
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url = path + "/All_Territory_Allocation.xlsx";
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
	
	public void setExcelMainHeaderAllocation1(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 80));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("All Territory Allocation");
		cell.setCellStyle(my_style);
	}
	
	
	
	private void setExcelHeaderAllocation(XSSFSheet excelSheet, TerritorySalesBean resbean, XSSFCellStyle my_style1, XSSFWorkbook workbook,XSSFCellStyle color2,XSSFCellStyle color3, List<Map<String, Object>> mapnew, XSSFCellStyle my_style2 ) {

		try {
			int colCnt = 3;
			
			Row row1 = excelSheet.createRow((short) colCnt);
				row1.setHeight((short) 350);
			
			
				  

				int colcount = 3;
				int colcount1 = 1;
				
 				
				//colCnt++;
				
				//System.out.println("ROW 2"+colCnt);

				Row row2 = excelSheet.createRow((short) colCnt+1);
	 			row2.setHeight((short) 350);	
	 			int colcountnew = 3;
	 			int checkrow = colCnt;
	 			
	 			  Cell cell1 = row1.createCell(0);
					cell1.setCellStyle(color3);
					cell1.setCellValue("Territory");
					excelSheet.addMergedRegion(new CellRangeAddress(checkrow,checkrow, 0, 2));
					
					Cell cell20 = row2.createCell(0);
					cell20.setCellStyle(my_style1);
					cell20.setCellValue("SNO");
					
					Cell cell21 = row2.createCell(1);
					cell21.setCellStyle(my_style1);
					cell21.setCellValue("POL");
					
					
					Cell cell22 = row2.createCell(2);
					cell22.setCellStyle(my_style1);
					cell22.setCellValue("POD");
					
					
 			
 			for (Map<String, Object> map :mapnew) {
			    for (Map.Entry<String, Object> entry : map.entrySet()) {
			    	if(entry.getKey().contains("salesperson")) {
			    	String name=(String) entry.getValue();
			    	
			    	colcount1 = colcount++; 
	 				 
					int colcount2 = colcount1 + 3; 
					
			    	
			    Cell cell2 = row1.createCell(colcount1);
				cell2.setCellStyle(color3);
				cell2.setCellValue(name);
				excelSheet.addMergedRegion(new CellRangeAddress(checkrow,checkrow, colcount1, colcount2)); 	
               //  colcountnew = colcount2;
				
			//	colcountnew++;
 				
				
				
					
				colcount = colcount2;
				colcount++; 
			    	}
			}
		 	 		
			
				
			
			//System.out.println("POD Merge"+checkrow+"----"+checkrow+"---"+colcount1+"---"+colcount2);
				
		//	int dtlcnt = colcount2;
			


			Cell cell3 = row2.createCell(colcountnew++);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("D20 Teus");
			
			
			Cell cell4 = row2.createCell(colcountnew++);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("D40 Teus");
			
	 
			
			Cell cell5 = row2.createCell(colcountnew++);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("R40 Teus");
	 
			Cell cell6 = row2.createCell(colcountnew++);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Total Teus");
			
			
			//System.out.println("type Merge"+colcountnew);

			
			
			
			   
		
		}
			
			
			
			
			int rowCnt = 2;
			
			int firstrow, lastrow=0;
			int count =3;
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4 = dynamicSetCellStyle(workbook,new java.awt.Color(178, 188, 198),0);
			
			
			

		
			
		}catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	//int colcntnew1 = 5;
	private void setExcelRowsallocation(XSSFSheet excelSheet, Map<String, List<TerritorySalesBean>> datarow,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style) {
		
		try {
			
			int colcnt = 5;
			int colcntnew = 5;
	
			 
			  int asnl=0;

           for (Entry<String, List<TerritorySalesBean>> parentmap1 : datarow.entrySet()) {

				   Row row = excelSheet.createRow((short) colcntnew);
		 			row.setHeight((short) 350);	
		 			int count = 3;
		 			 asnl++;
				  for (TerritorySalesBean childmap1 :parentmap1.getValue() ) {
					   
					
						 Cell cellss2 = row.createCell(0);
						 cellss2.setCellStyle(my_style2);
						 cellss2.setCellValue(asnl);
						 System.out.println(asnl);
						 
						 Cell cellsss2 = row.createCell(1);
						 cellsss2.setCellStyle(my_style2);
						 cellsss2.setCellValue(childmap1.getPolcode());
					 	
						 Cell cellbss2 = row.createCell(2);
						 cellbss2.setCellStyle(my_style2);
						 cellbss2.setCellValue(childmap1.getPodcode());
					 	
					 	
					 		 Cell cell2 = row.createCell(count++);
				 			cell2.setCellStyle(my_style2);
				 			cell2.setCellValue(childmap1.getD20teus());
				 			
				 			Cell cell3 = row.createCell(count++);
				 			cell3.setCellStyle(my_style2);
				 			cell3.setCellValue(childmap1.getD40teus());
				 			
				 			
				 			Cell cell4 = row.createCell(count++);
				 			cell4.setCellStyle(my_style2);
				 			cell4.setCellValue(childmap1.getR40teus());
				 			
				 			Cell cell5 = row.createCell(count++);
				 			cell5.setCellStyle(my_style2);
				 			cell5.setCellValue(childmap1.getTotalTeus());
					 	 
							 							 
					 
						 colcnt++;
					 		
							
					
					 int h=	parentmap1.getValue().size(); //9
					 	int n=datarow.size(); //65
						
				 			
				  }
				  colcntnew++;
			 }
 
 
 //total
         

		
	
 
 
 
	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	@Override
	public TerritorySalesBean getTerritoryWiseExportExcel(TerritorySalesBean bean, String exportFilesPath)
			throws Exception {
		TerritorySalesBean territorySalesResultBean = new TerritorySalesBean();
		List<TerritorySalesBean> podListExcel = TerritorySalesDAO.territory(bean.getPolregion(),bean.getTerritorycode());
		//TerritorySalesBean  mapnew= TerritorySalesDAO.getTerritoryWiseReportex(bean,podListExcel);
		
		
		
		try {
			  // Blank workbook
						XSSFWorkbook workbook = new XSSFWorkbook();
						XSSFCellStyle my_style = workbook.createCellStyle();
						my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM_DASH_DOT_DOT);
						my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
						my_style.setAlignment(my_style.ALIGN_CENTER);
						my_style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
						my_style.setFillPattern(my_style.SOLID_FOREGROUND);
						Font font = workbook.createFont();
						font.setFontHeight((short) 200);
						font.setFontName("Century Gothic");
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
						font1.setFontName("Century Gothic");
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
						
						XSSFCellStyle wrapStyle = workbook.createCellStyle();
						wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						wrapStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						wrapStyle.setWrapText(true);
						
						
						XSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
						
						
						XSSFCellStyle color2 = workbook.createCellStyle();
						color2.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
						color2.setFillPattern(my_style.SOLID_FOREGROUND);
						color2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						//color2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						//color2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
						Font font4 = workbook.createFont();
						font4.setFontHeight((short) 200);
						font4.setFontName("Century Gothic");
						//font4.setColor(HSSFColor.YELLOW.index);
						font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font4.setFontHeightInPoints((short) 10);
						color2.setFont(font4);
						
						XSSFCellStyle color3= workbook.createCellStyle();
						color3.setFillForegroundColor(IndexedColors.TAN.getIndex());
						color3.setFillPattern(my_style.SOLID_FOREGROUND);
						color3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
						color3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						color3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
						Font font5 = workbook.createFont();
						font5.setFontHeight((short) 200);
						font5.setFontName("Century Gothic");
						//font4.setColor(HSSFColor.YELLOW.index);
						font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
						font5.setFontHeightInPoints((short) 10);
						color3.setFont(font5);
						  
						
						
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Territory Wise Comparison");
			//int cnt = podListExcel.getPodListForExcel().size()*4;

			// create main header
			setExcelMainHeaderTerrWisehead(excelSheet,my_style);
          
			setExcelHeaderTerrWisehead(excelSheet,podListExcel,my_style1,workbook,color2,color3, bean,my_style2);
			
			
			 
			
		//	setExcelRowsTerrSummaryI(excelSheet,mapnew,my_style1,my_style2,my_style3,my_style);
			// export excell
			String sFileUrl = TerrWiseheadsheet(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return territorySalesResultBean;
	}
	
	
	private String TerrWiseheadsheet(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Territory_wise_sheet.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				System.out.println(file.getName() + " is deleted");
			} else {
				System.out.println("delete failed");
			}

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
		return "Territory_wise_sheet.xlsx";
}
	
	public void setExcelMainHeaderTerrWisehead(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Territory Wise Comparison");
		cell.setCellStyle(my_style);
	}
	
private XSSFCellStyle dynamicSetCellStyle11(XSSFWorkbook workbook,Color color,int id){
		
		
		
		XSSFCellStyle projStyle = workbook.createCellStyle();
		XSSFColor my_color_flag = new XSSFColor(color);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Century Gothic");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);
		
 			projStyle.setFont(font1);
			projStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			projStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			projStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			projStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			projStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			projStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
			projStyle.setFillForegroundColor(my_color_flag);	
		 
		return projStyle;
	}
    

	
	
	private void setExcelHeaderTerrWisehead(XSSFSheet excelSheet, List<TerritorySalesBean> podListExcel, XSSFCellStyle my_style1, XSSFWorkbook workbook,XSSFCellStyle color2,XSSFCellStyle color3, TerritorySalesBean mapnew, XSSFCellStyle my_style2 ) {

try {
			
	 
			
			int rowCnt = 2;
			int colCnt = 1;
			int firstrow = 0, lastrow=0;
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4 = dynamicSetCellStyle(workbook,new java.awt.Color(178, 188, 198),0);
			int portcnt=podListExcel.size();
			for(int i=0;i<podListExcel.size();i++) {
				
				String teryName=podListExcel.get(i).getTerritorycode();
				int s=podListExcel.size();
				colCnt = rowCnt++;
			

				Row row = excelSheet.createRow((short) colCnt);
				row.setHeight((short) 350);
				
				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(color2);
				cell0.setCellValue(podListExcel.get(i).getTerritoryName());
				excelSheet.addMergedRegion(new CellRangeAddress(colCnt,colCnt, 0, 10)); 
			
				
				 colCnt = rowCnt++;
				 firstrow=colCnt;
				Row row1 = excelSheet.createRow((short) colCnt);
 				row1.setHeight((short) 350);
				
				 Cell cella1 = row1.createCell(0);
					cella1.setCellStyle(color3);
					cella1.setCellValue("Territory");
					excelSheet.addMergedRegion(new CellRangeAddress(colCnt,colCnt, 0, 2)); 

				 Cell cella2 = row1.createCell(3);
					cella2.setCellStyle(color3);
					cella2.setCellValue("Sales Allocation");
					excelSheet.addMergedRegion(new CellRangeAddress(colCnt,colCnt, 3, 6)); 
					
					 Cell cella3 = row1.createCell(7);
						cella3.setCellStyle(color3);
						cella3.setCellValue("Sales OutLook");
						excelSheet.addMergedRegion(new CellRangeAddress(colCnt,colCnt, 7, 10)); 
						
						int sp1=0;
						 colCnt = rowCnt++;

						Row row2 = excelSheet.createRow((short) colCnt);
		 				row1.setHeight((short) 350);
		 				
		 				Cell cell10 = row2.createCell(sp1++);
		 				cell10.setCellStyle(my_style1);
		 				cell10.setCellValue("SNO");
		 				
		 				Cell cell3a = row2.createCell(sp1++);
		 				cell3a.setCellStyle(my_style1);
		 				cell3a.setCellValue("POL");
		 				
		 				
		 				Cell cell4a = row2.createCell(sp1++);
		 				cell4a.setCellStyle(my_style1);
		 				cell4a.setCellValue("POD");
		 				
		 		 
		 				
		 				Cell cell5a = row2.createCell(sp1++);
		 				cell5a.setCellStyle(my_style1);
		 				cell5a.setCellValue("D20");
		 				
		 				Cell cell3 = row2.createCell(sp1++);
		 				cell3.setCellStyle(my_style1);
		 				cell3.setCellValue("D40H");
		 				
		 				
		 				Cell cell4 = row2.createCell(sp1++);
		 				cell4.setCellStyle(my_style1);
		 				cell4.setCellValue("R40H");
		 				
		 		 
		 				
		 				Cell cell5 = row2.createCell(sp1++);
		 				cell5.setCellStyle(my_style1);
		 				cell5.setCellValue("TEUS");
		 		 
		 				Cell cell6 = row2.createCell(sp1++);
		 				cell6.setCellStyle(my_style1);
		 				cell6.setCellValue("D20");
		 				
		 				Cell cell7 = row2.createCell(sp1++);
		 				cell7.setCellStyle(my_style1);
		 				cell7.setCellValue("D40H");
		 				
		 				
		 				Cell cell8 = row2.createCell(sp1++);
		 				cell8.setCellStyle(my_style1);
		 				cell8.setCellValue("R40H");
		 				
		 		 
		 				
		 				Cell cell9 = row2.createCell(sp1++);
		 				cell9.setCellStyle(my_style1);
		 				cell9.setCellValue("TEUS");
		 				
		 				
		 				//mapnew.getTerritoryWiseReport();
		 				
		 				int snum=1;
		 				int colCnt1=colCnt+1;
		 				
		 				
		 				Integer getD20teus=0,getD40teu=0,getR40teu=0,getTotalTeus=0
		 						,getDry20outlook=0,getDry40outlook=0,getReeferoutlook=0,getTeusoutlook=0;
		 				
		 				TerritorySalesBean  bean= TerritorySalesDAO.getTerritoryWiseReportex(mapnew,podListExcel.get(i).getTerritorycode());

		 				for ( TerritorySalesBean datacell : bean.getTerritoryWiseReport()) {
		 					
		 					//if (teryName.equals(datacell.getTerritorycode())) {
								
							
							
						int  dcel=0;
		 					
		 					Row row3 = excelSheet.createRow((short) colCnt1++);
			 				row3.setHeight((short) 350);
			 				
			 				Cell celld0 = row3.createCell(dcel++);
				 			celld0.setCellStyle(my_style2);
				 			celld0.setCellValue(snum++);
				 			
			 				Cell cellds1 = row3.createCell(dcel++);
				 			cellds1.setCellStyle(my_style2);
				 			cellds1.setCellValue(datacell.getPolcode());
				 			
				 			Cell cellds2 = row3.createCell(dcel++);
				 			cellds2.setCellStyle(my_style2);
				 			cellds2.setCellValue(datacell.getPodcode());
				 			//PTotalLinerVold20 = PTotalLinerVold20 + blList.getLolvold20_g();
			 				
			 				Cell celld1 = row3.createCell(dcel++);
				 			celld1.setCellStyle(my_style2);
				 			celld1.setCellValue(datacell.getD20teus());
				 			getD20teus=getD20teus+datacell.getD20teus();
				 			
				 			Cell celld2 = row3.createCell(dcel++);
				 			celld2.setCellStyle(my_style2);
				 			celld2.setCellValue(datacell.getD40teus());
				 			getD40teu=getD40teu+datacell.getD40teus();
				 			
				 			
				 			Cell celld3 = row3.createCell(dcel++);
				 			celld3.setCellStyle(my_style2);
				 			celld3.setCellValue(datacell.getR40teus());
				 			getR40teu=getR40teu+datacell.getR40teus();
				 			
				 			Cell celld4 = row3.createCell(dcel++);
				 			celld4.setCellStyle(my_style2);
				 			celld4.setCellValue(datacell.getTotalTeus());
				 			getTotalTeus=getTotalTeus+datacell.getTotalTeus();
				 			
				 			
				 			Cell celld5 = row3.createCell(dcel++);
				 			celld5.setCellStyle(my_style2);
				 			celld5.setCellValue(datacell.getDry20outlook());
				 			getDry20outlook=getDry20outlook+datacell.getDry20outlook();
				 			
				 			Cell celld6 = row3.createCell(dcel++);
				 			celld6.setCellStyle(my_style2);
				 			celld6.setCellValue(datacell.getDry40outlook());
				 			getDry40outlook=getDry40outlook+datacell.getDry40outlook();
				 			
				 			
				 			Cell celld7 = row3.createCell(dcel++);
				 			celld7.setCellStyle(my_style2);
				 			celld7.setCellValue(datacell.getReeferoutlook());
				 			getReeferoutlook=getReeferoutlook+datacell.getReeferoutlook();
				 			
				 			Cell celld8 = row3.createCell(dcel++);
				 			celld8.setCellStyle(my_style2);
				 			celld8.setCellValue(datacell.getTeusoutlook());
				 			getTeusoutlook=getTeusoutlook+datacell.getTeusoutlook();
			 				
		 					//}
							
						}
		 				Row row4 = excelSheet.createRow((short) colCnt1++);
		 				row4.setHeight((short) 350);
		 				int tolcel=0;
		 				Cell celld0a = row4.createCell(tolcel++);
			 			celld0a.setCellStyle(my_style2);
			 			celld0a.setCellValue("");
			 			
		 				Cell cellds1a = row4.createCell(tolcel++);
			 			cellds1a.setCellStyle(my_style2);
			 			cellds1a.setCellValue("");
			 			
			 			Cell cellds2a = row4.createCell(tolcel++);
			 			cellds2a.setCellStyle(my_style2);
			 			cellds2a.setCellValue("TOTAL");
			 		
		 				
		 				Cell celld1a = row4.createCell(tolcel++);
			 			celld1a.setCellStyle(my_style2);
			 			celld1a.setCellValue(getD20teus);
			 		
			 			
			 			Cell celld2a = row4.createCell(tolcel++);
			 			celld2a.setCellStyle(my_style2);
			 			celld2a.setCellValue(getD40teu);
			 			
			 			
			 			
			 			Cell celld3a = row4.createCell(tolcel++);
			 			celld3a.setCellStyle(my_style2);
			 			celld3a.setCellValue(getR40teu);
			 		
			 			
			 			Cell celld4a = row4.createCell(tolcel++);
			 			celld4a.setCellStyle(my_style2);
			 			celld4a.setCellValue(getTotalTeus);
			 	
			 			
			 			
			 			Cell celld5a = row4.createCell(tolcel++);
			 			celld5a.setCellStyle(my_style2);
			 			celld5a.setCellValue(getDry20outlook);
			 	
			 			
			 			Cell celld6a = row4.createCell(tolcel++);
			 			celld6a.setCellStyle(my_style2);
			 			celld6a.setCellValue(getDry40outlook);
			 		
			 			
			 			
			 			Cell celld7a = row4.createCell(tolcel++);
			 			celld7a.setCellStyle(my_style2);
			 			celld7a.setCellValue(getReeferoutlook);
			 			
			 			
			 			Cell celld8a = row4.createCell(tolcel++);
			 			celld8a.setCellStyle(my_style2);
			 			celld8a.setCellValue(getTeusoutlook);
			 			
		 				
		 				
		 				
		 				rowCnt=colCnt1;
		 				
		 				lastrow=colCnt1;
		 				  excelSheet.groupRow(firstrow, lastrow);
		 				  excelSheet.setRowGroupCollapsed(firstrow, true);
		 				  
		 				 rowCnt=colCnt1+3;
		 				
		 				
			
     } 
		}catch (Exception e) {
			e.printStackTrace();
		}

	}
		
	
	//Added 28/11/2023
	
	@Override
	public TerritorySalesBean requestSave(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.requestSave(bean);
	}
	
	@Override
	public TerritorySalesBean getRequestVerify(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getRequestVerify(bean);
	}
	
	@Override
	public TerritorySalesBean getRequestDetails(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.getRequestDetails(bean);
	}
	
	@Override
	public TerritorySalesBean approve(TerritorySalesBean bean) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.approve(bean);
	}
	
	@Override
	public TerritorySalesBean editCheck(String tsCode) throws Exception {
		// TODO Auto-generated method stub
		return TerritorySalesDAO.editCheck(tsCode);
	}

	
	
	@Override
	public boolean getImportExcel(TerritorySalesBean bean, String exportFilesPath) {
		
		TerritorySalesBean beanList = new TerritorySalesBean();	
		HashMap map = new HashMap<>();
	try
		{		
		beanList =TerritorySalesDAO.getterritoryActList(bean);
		map =TerritorySalesDAO.getTerritoryPortCodePair(bean);
			
	// Blank workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle my_style = workbook.createCellStyle();
	my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style.setAlignment(my_style.ALIGN_CENTER);
	my_style.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
	my_style.setFillPattern(my_style.SOLID_FOREGROUND);
	XSSFFont font = workbook.createFont();
	font.setFontHeight((short) 200);
	font.setFontName("Cambria");
	font.setColor(HSSFColor.WHITE.index);
	// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 15);
	my_style.setFont(font);
	XSSFCellStyle my_style1 = workbook.createCellStyle();
	my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style1.setAlignment(my_style.ALIGN_CENTER);
	my_style1.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
	my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
	XSSFFont font1 = workbook.createFont();
	font1.setFontHeight((short) 200);
	font1.setFontName("Cambria");
	font1.setColor(HSSFColor.BLACK.index);
	font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font1.setFontHeightInPoints((short) 10);
	my_style1.setFont(font1);
	
	
	XSSFCellStyle my_stylem = workbook.createCellStyle();
	my_stylem.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_stylem.setAlignment(my_style.ALIGN_CENTER);
	my_stylem.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
	my_stylem.setFillPattern(my_style.SOLID_FOREGROUND);
	my_stylem.setFont(font1);
	
	
	XSSFCellStyle my_style2 = workbook.createCellStyle();
	my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	

	XSSFCellStyle my_style2l = workbook.createCellStyle();
	my_style2l.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2l.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2l.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2l.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2l.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	
	XSSFColor mycolor = new XSSFColor(new java.awt.Color(222,235, 246));



	XSSFCellStyle my_style2Rev = workbook.createCellStyle();
	my_style2Rev.setFillForegroundColor(mycolor);
	my_style2Rev.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	
	
	XSSFCellStyle my_style2TEUS = workbook.createCellStyle();
	my_style2TEUS.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
	my_style2TEUS.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	
	XSSFCellStyle my_styleHRev = workbook.createCellStyle();
	my_styleHRev.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_styleHRev.setAlignment(my_style.ALIGN_CENTER);
	my_styleHRev.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
	my_styleHRev.setFillPattern(my_style.SOLID_FOREGROUND);
	
	//my_styleHRev.setFont(font1);
	
	
	XSSFCellStyle my_styleHTues = workbook.createCellStyle();
	my_styleHTues.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_styleHTues.setAlignment(my_style.ALIGN_CENTER);
	my_styleHTues.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
	my_styleHTues.setFillPattern(my_style.SOLID_FOREGROUND);
	
	//my_styleHTues.setFont(font1);
	
	
	XSSFCellStyle my_styleRed = workbook.createCellStyle();
	my_styleRed.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setFillBackgroundColor(IndexedColors.RED.getIndex());
	my_styleRed.setAlignment(my_styleRed.ALIGN_CENTER);
	//my_styleRed.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
	my_styleRed.setFillPattern(my_styleRed.SOLID_FOREGROUND);
	
	
	XSSFFont fontRed = workbook.createFont();
	fontRed.setFontHeight((short) 200);
	//fontRed.setFontName("Cambria");
	fontRed.setColor(HSSFColor.RED.index);
	fontRed.setBoldweight(Font.BOLDWEIGHT_BOLD);
	fontRed.setFontHeightInPoints((short) 10);
	my_styleRed.setFont(fontRed);
	
	XSSFCellStyle my_style3 = workbook.createCellStyle();
	my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style3.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	XSSFFont font2 = workbook.createFont();
	font2.setFontHeight((short) 200);
	font2.setFontName("Cambria");
	font2.setColor(HSSFColor.WHITE.index);
	font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font2.setFontHeightInPoints((short) 10);
	my_style3.setFont(font2);
	// Create a blank sheet
	XSSFSheet excelSheet = workbook.createSheet("IMPORT SALES DETAILS");

	
	excelSheet.createFreezePane( 0,  6);
	// set main header
	setExcelMainHeaderser(excelSheet, my_style,my_style2,bean);

	// set header
	setExcelHeaderser(excelSheet, my_style1,my_style2,my_style3,bean,my_stylem,my_style3,my_style3,workbook,my_styleHRev,my_styleRed);

	// set Data
	setExcelRowsser(excelSheet, bean,my_style1, my_style2, my_style2l, my_style3, my_style3, my_style3, my_style3, my_style3,workbook, map,my_styleHRev,my_styleHTues);

 
	// export excell
	String sFileUrl = writeExcelser(workbook, exportFilesPath);

	}
	catch (Exception e) {
		e.printStackTrace();
		}
		
		return true;
	}

	private String writeExcelser(XSSFWorkbook workbook, String exportFilesPath) {
		String l_str_file_out = exportFilesPath + "/Territory_Sales_Import.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Territory_Sales_Import.xlsx";
	}

	private void setExcelRowsser(XSSFSheet excelSheet, TerritorySalesBean beanList, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style2l, XSSFCellStyle my_style32, XSSFCellStyle my_style33,
			XSSFCellStyle my_style34, XSSFCellStyle my_style35, XSSFCellStyle my_style36, XSSFWorkbook workbook,HashMap map,XSSFCellStyle my_style2Rev,XSSFCellStyle teusStyle) {
		
		
		
		
		try {
			
			int colcnt = 4;
			int colcntnew = 6;
	
			 
			  int asnl=0;

			  Map<String, List<LocalDtlBean>> outLookMapForTerritory = beanList.getOutLookMapForTerritory();
			  
		        TreeMap<String, List<LocalDtlBean>> sortedMap = new TreeMap<>(Comparator.comparing(String::valueOf));

		        sortedMap.putAll(outLookMapForTerritory);

		        
           /*for (Entry<String, List<LocalDtlBean>> parentmap1 : sortedMap.entrySet()) {

				   Row row = excelSheet.createRow((short) colcntnew);
		 			row.setHeight((short) 350);	
		 			int count = 4;
				  for (LocalDtlBean childmap1 :parentmap1.getValue() ) {
					   
						 
					  
					     Cell cellsss2v = row.createCell(0);
						 cellsss2v.setCellStyle(my_style2l);
						 
						 cellsss2v.setCellValue(childmap1.getCustomer());
						 
						 
						 Cell cellsss2 = row.createCell(1);
						 cellsss2.setCellStyle(my_style2l);
						 cellsss2.setCellValue(childmap1.getCustomerName());
						excelSheet.addMergedRegion(new CellRangeAddress(colcntnew,colcntnew, 1, 3));

	
					 	
					 	
					 		 Cell cell2 = row.createCell(count++);
				 			cell2.setCellStyle(my_style2);
				 			cell2.setCellValue(0);
				 			
				 			Cell cell3 = row.createCell(count++);
				 			cell3.setCellStyle(my_style2);
				 			cell3.setCellValue(0);
				 			
				 			
				 			Cell cell4 = row.createCell(count++);
				 			cell4.setCellStyle(my_style2);
				 			cell4.setCellValue(0);
				 			
				 			Cell cell5 = row.createCell(count++);
				 			cell5.setCellStyle(my_style2);
				 			cell5.setCellValue(0);
				 			
				 			
				 			Cell cell2s = row.createCell(count++);
				 			cell2s.setCellStyle(my_style2);
				 			cell2s.setCellValue(checkDoubleValue(childmap1.getD20()));
				 			
				 			Cell cell3s = row.createCell(count++);
				 			cell3s.setCellStyle(my_style2);
				 			cell3s.setCellValue(checkDoubleValue(childmap1.getD40()));
				 			
				 			
				 			Cell cell4s = row.createCell(count++);
				 			cell4s.setCellStyle(my_style2);
				 			cell4s.setCellValue(checkDoubleValue(childmap1.getR40()));
				 			
				 			Cell cell5s = row.createCell(count++);
				 			cell5s.setCellStyle(my_style2);
				 			cell5s.setCellValue(checkDoubleValue(childmap1.getTotrev()));
					 	 
							 							 
					 
						 colcnt++;
				 			
				  }
				  colcntnew++;
			 }*/
	
		        FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
                
		        
		        
		        for (Entry<String, List<LocalDtlBean>> parentmap1 : sortedMap.entrySet()) {
		            Row row = excelSheet.createRow((short) colcntnew);
		            row.setHeight((short) 350);
		            int count = 4;
		            
		            for (LocalDtlBean childmap1 : parentmap1.getValue()) {
		            	
		            	if(!childmap1.getCustomerName().equalsIgnoreCase("Total")) {
		            		
		            		if(!childmap1.getPod().equalsIgnoreCase("TOTAL LOADING")) {
		            			
		            			Cell cellsss2v = row.createCell(0);
				                cellsss2v.setCellStyle(my_style2l);
				                cellsss2v.setCellValue(childmap1.getCustomer());

				                Cell cellsss2 = row.createCell(1);
				                cellsss2.setCellStyle(my_style2l);
				                cellsss2.setCellValue(childmap1.getCustomerName());
				                excelSheet.addMergedRegion(new CellRangeAddress(colcntnew, colcntnew, 1, 3));
				                
				                
				                cellsss2 = row.createCell(2);
				                cellsss2.setCellStyle(my_style2l);
				                cellsss2.setCellValue("");
				                
				                cellsss2 = row.createCell(3);
				                cellsss2.setCellStyle(my_style2l);
				                cellsss2.setCellValue("");
				                
				                

				               // for (int i = 0; i < 3; i++) { 
				                    Cell cellx = row.createCell(count++);
				                    cellx.setCellStyle(my_style2);
				                    cellx.setCellValue(checkIntegerValue((childmap1.getD20teus())));
				                    
				                    Cell cellv = row.createCell(count++);
				                    cellv.setCellStyle(my_style2);
				                    cellv.setCellValue(checkIntegerValue(childmap1.getD40teus()));
				                    
				                    Cell cellg = row.createCell(count++);
				                    cellg.setCellStyle(my_style2);
				                    cellg.setCellValue(checkIntegerValue(childmap1.getR40teus()));
				               // }
				                int formulacolumn=count;
				                Cell formulaCell = row.createCell(count++);
				                formulaCell.setCellStyle(my_style2Rev);
				                
				                String excelHeader = getColumnHeader(formulacolumn,"OUT");
				                
				                String formula = "";
				                for (int i = 0; i < 3; i++) { 
				                	
				                	// char columnLetter = excelHeader.charAt(excelHeader.length()-1);
				                	 if(i==0) {
				                		  formula += "INDIRECT(\"" + incrementHeader(excelHeader,i) + "\" & ROW())"; 
				                	 }else{ 
				                		 
				                		 formula += "INDIRECT(\"" +incrementHeader(excelHeader,i) + "\" & ROW()) * 2"; 
				                	 }
				                	 
				                    if (i < 2) {
				                        formula += " + ";
				                    }
				                    
				                    
				                }
				                formulaCell.setCellFormula(formula);
				               // System.out.println(formula);
				               

				               
				                evaluator.evaluateFormulaCell(formulaCell);
				                
				                Cell cellx1 = row.createCell(count++);
			                    cellx1.setCellStyle(my_style2);
			                    cellx1.setCellValue(checkIntegerValue((childmap1.getCostd20())));
			                    
			                    Cell cellv1 = row.createCell(count++);
			                    cellv1.setCellStyle(my_style2);
			                    cellv1.setCellValue(checkIntegerValue(childmap1.getCostd40()));
			                    
			                    Cell cellg1 = row.createCell(count++);
			                    cellg1.setCellStyle(my_style2);
			                    cellg1.setCellValue(checkIntegerValue(childmap1.getCostr40()));
			                    
//			                    Cell cellg11 = row.createCell(count++);
//			                    cellg11.setCellStyle(my_style2Rev);
//			                    cellg11.setCellValue(checkIntegerValue(childmap1.getR40teus()));
			               // }
			                    int formulacolumn1=count;
				                Cell formulaCell1 = row.createCell(count++);
				                formulaCell1.setCellStyle(my_style2Rev);
				                
				                String excelHeader1 = getColumnHeader(formulacolumn1,"COST");
				                
				                String formula1 = "";
				                for (int i = 0; i < 3; i++) { 
				                	
				                	// char columnLetter = excelHeader.charAt(excelHeader.length()-1);
				                	 if(i==0) {
				                		  formula1 += "INDIRECT(\"" + incrementHeader1(excelHeader1,i) + "\" & ROW())"; 
				                	 }else{ 
				                		 
				                		 formula1 += "INDIRECT(\"" +incrementHeader1(excelHeader1,i) + "\" & ROW()) * 1"; 
				                	 }
				                	 
				                    if (i < 2) {
				                        formula1 += " + ";
				                    }
				                    
				                    
				                }
				                
				                
			                    
				                
				                formulaCell1.setCellFormula(formula1);
				               // System.out.println(formula);
				               

				               
				                evaluator.evaluateFormulaCell(formulaCell1);

				      
				                    Cell cell = row.createCell(count++);
				                    cell.setCellStyle(my_style2Rev);
				                    cell.setCellValue(checkDoubleValue(childmap1.getD20())); 
				                    
				                    Cell cell3s = row.createCell(count++);
						 			cell3s.setCellStyle(my_style2Rev);
						 			cell3s.setCellValue(checkDoubleValue(childmap1.getD40()));
						 			
						 			
						 			Cell cell4s = row.createCell(count++);
						 			cell4s.setCellStyle(my_style2Rev);
						 			cell4s.setCellValue(checkDoubleValue(childmap1.getR40()));
						 			
						 			/*Cell cell5s = row.createCell(count++);
						 			cell5s.setCellStyle(my_style2);
						 			cell5s.setCellValue(checkDoubleValue(childmap1.getTotrev()));*/
						 			
						 			
						 			
						 			  int formulacolumnREV=count;
						                Cell formulaCellRev = row.createCell(count++);
						                formulaCellRev.setCellStyle(my_style2Rev);
						                
						                String excelHeaderRev = getColumnHeader(formulacolumnREV,"OUT");
						                
						                String excelHeaderOut = getColumnHeader(formulacolumnREV,"REVNEW");
						                
						                String formulaRev = "";
						                for (int i = 0; i < 3; i++) { 
						                	
						                	// char columnLetter = excelHeader.charAt(excelHeader.length()-1);
						                		 
						                		 formulaRev += "INDIRECT(\"" +incrementHeader(excelHeaderRev,i) + "\" & ROW()) * "+"INDIRECT(\"" +incrementHeader(excelHeaderOut,i) + "\" & ROW()) "; 
						                	 
						                	 
						                    if (i < 2) {
						                    	formulaRev += " + ";
						                    }
						                    
						                    
						                }
						                formulaCellRev.setCellFormula(formulaRev);
						                //System.out.println(formulaRev);
						                evaluator.evaluateFormulaCell(formulaCellRev);
		            		
		            		
		            		}else {
		            			//TOTAL LOADING
		            			
		            			
		            			Cell cellsss2v = row.createCell(0);
				                cellsss2v.setCellStyle(my_style2l);
				                cellsss2v.setCellValue(childmap1.getCustomer());

				                Cell cellsss2 = row.createCell(1);
				                cellsss2.setCellStyle(my_style2l);
				                cellsss2.setCellValue(childmap1.getCustomerName());
				                excelSheet.addMergedRegion(new CellRangeAddress(colcntnew, colcntnew, 1, 3));
				                
				                
				                cellsss2 = row.createCell(2);
				                cellsss2.setCellStyle(my_style2l);
				                cellsss2.setCellValue("");
				                
				                cellsss2 = row.createCell(3);
				                cellsss2.setCellStyle(my_style2l);
				                cellsss2.setCellValue("");
				                
				                

				              
				                    Cell cellGTotalD20 = row.createCell(count++);
				                    cellGTotalD20.setCellStyle(my_style2Rev);
				                   
				                   String t20TotalFormula = getTotalLoadingFormula(count-1,4);
				                   
				                    cellGTotalD20.setCellFormula(t20TotalFormula);
					                evaluator.evaluateFormulaCell(cellGTotalD20);
				                    
				                    
				                    Cell cellGTotalD40 = row.createCell(count++);
				                    cellGTotalD40.setCellStyle(my_style2Rev);
				                    
				                    String t40TotalFormula = getTotalLoadingFormula(count-1,5);
					                   
				                    cellGTotalD40.setCellFormula(t40TotalFormula);
					                evaluator.evaluateFormulaCell(cellGTotalD40);
				                    
				                
				                    Cell cellGTotalR40 = row.createCell(count++);
				                    cellGTotalR40.setCellStyle(my_style2Rev);
				                    String r40TotalFormula = getTotalLoadingFormula(count-1,6);
					                   
				                    cellGTotalR40.setCellFormula(r40TotalFormula);
					                evaluator.evaluateFormulaCell(cellGTotalR40);
				                    
				                    
				               
					                Cell cellGTotaltottues = row.createCell(count++);
					                cellGTotaltottues.setCellStyle(my_style2Rev);
				                    String totaltottues = getTotalLoadingFormula(count-1,7);
					                   
				                    cellGTotaltottues.setCellFormula(totaltottues);
					                evaluator.evaluateFormulaCell(cellGTotaltottues);
					                
					                
//					                --cost--
				                    Cell cellGTotalcD20 = row.createCell(count++);
				                    cellGTotalcD20.setCellStyle(my_style2Rev);
				                   
				                   String ct20TotalFormula = getTotalLoadingFormula(count-1,8);
				                   
				                    cellGTotalcD20.setCellFormula(ct20TotalFormula);
					                evaluator.evaluateFormulaCell(cellGTotalcD20);
				                    
				                    
				                    Cell cellGTotalcD40 = row.createCell(count++);
				                    cellGTotalcD40.setCellStyle(my_style2Rev);
				                    
				                    String ct40TotalFormula = getTotalLoadingFormula(count-1,9);
					                   
				                    cellGTotalcD40.setCellFormula(ct40TotalFormula);
					                evaluator.evaluateFormulaCell(cellGTotalcD40);
				                    
				                
				                    Cell cellGTotalcR40 = row.createCell(count++);
				                    cellGTotalcR40.setCellStyle(my_style2Rev);
				                    String cr40TotalFormula = getTotalLoadingFormula(count-1,10);
					                   
				                    cellGTotalcR40.setCellFormula(cr40TotalFormula);
					                evaluator.evaluateFormulaCell(cellGTotalcR40);
				                    
				                    
				               
					                Cell cellGTotalctot = row.createCell(count++);
					                cellGTotalctot.setCellStyle(my_style2Rev);
				                    String ctotaltot = getTotalLoadingFormula(count-1,11);
					                   
				                    cellGTotalctot.setCellFormula(ctotaltot);
					                evaluator.evaluateFormulaCell(cellGTotalctot);
//					                --

				      
					                Cell cellD20Rev = row.createCell(count++);
					                cellD20Rev.setCellStyle(my_style2Rev);
				                    String forcellD20Rev = getTotalLoadingFormula(count-1,12);
					                   
				                    cellD20Rev.setCellFormula(forcellD20Rev);
					                evaluator.evaluateFormulaCell(cellD20Rev); 
				                    
					                Cell cellD40Rev = row.createCell(count++);
					                cellD40Rev.setCellStyle(my_style2Rev);
				                    String forcellD40Rev = getTotalLoadingFormula(count-1,13);
					                   
				                    cellD40Rev.setCellFormula(forcellD40Rev);
					                evaluator.evaluateFormulaCell(cellD40Rev);
						 			
						 			
					                Cell cellR40Rev = row.createCell(count++);
					                cellR40Rev.setCellStyle(my_style2Rev);
				                    String forcellR40Rev = getTotalLoadingFormula(count-1,14);
					                   
				                    cellR40Rev.setCellFormula(forcellR40Rev);
					                evaluator.evaluateFormulaCell(cellR40Rev);
						 			
						 			
					                Cell celltotRev = row.createCell(count++);
					                celltotRev.setCellStyle(my_style2Rev);
				                    String forcelltotRev = getTotalLoadingFormula(count-1,15);
					                   
				                    celltotRev.setCellFormula(forcelltotRev);
					                evaluator.evaluateFormulaCell(celltotRev);
						 			
		            			
		            		}
		            		
		            		
		            		 
		            	
		            	}
		            	 else{
		            		 
		            		 //ONLY TOTAL
		            		
		            		    Cell cellsss2v = row.createCell(0);
				                cellsss2v.setCellStyle(teusStyle);
				                cellsss2v.setCellValue(childmap1.getCustomer());

				                Cell cellsss2 = row.createCell(1);
				                cellsss2.setCellStyle(teusStyle);
				                cellsss2.setCellValue(childmap1.getCustomerName());
				                excelSheet.addMergedRegion(new CellRangeAddress(colcntnew, colcntnew, 1, 3));
				                
				                
				                cellsss2 = row.createCell(2);
				                cellsss2.setCellStyle(teusStyle);
				                cellsss2.setCellValue("");
				                
				                cellsss2 = row.createCell(3);
				                cellsss2.setCellStyle(teusStyle);
				                cellsss2.setCellValue("");
				                
				                

				               
				                    Cell cellts1 = row.createCell(count++);
				                    cellts1.setCellStyle(teusStyle);
				                    cellts1.setCellFormula(calculateColumnTotal(excelSheet,count));
				                    evaluator.evaluateFormulaCell(cellts1);
				                    
				                    Cell cellts2 = row.createCell(count++);
				                    cellts2.setCellStyle(teusStyle);
				                    cellts2.setCellFormula(calculateColumnTotal(excelSheet,count));
				                    evaluator.evaluateFormulaCell(cellts2);
				                    
				                    Cell cellts3 = row.createCell(count++);
				                    cellts3.setCellStyle(teusStyle);
				                    cellts3.setCellFormula(calculateColumnTotal(excelSheet,count));
				                    evaluator.evaluateFormulaCell(cellts3);
				                    
				                    
				                
				              
				                Cell formulaCell = row.createCell(count++);
				                formulaCell.setCellStyle(teusStyle);
				                formulaCell.setCellFormula(calculateColumnTotal(excelSheet,count));
				               
				                evaluator.evaluateFormulaCell(formulaCell);
				                
				                
//			                	cost
			                
			                Cell cellts11 = row.createCell(count++);
		                    cellts11.setCellStyle(teusStyle);
		                    cellts11.setCellFormula(calculateColumnTotal(excelSheet,count));
		                    evaluator.evaluateFormulaCell(cellts11);
		                    
		                    Cell cellts21 = row.createCell(count++);
		                    cellts21.setCellStyle(teusStyle);
		                    cellts21.setCellFormula(calculateColumnTotal(excelSheet,count));
		                    evaluator.evaluateFormulaCell(cellts21);
		                    
		                    Cell cellts31 = row.createCell(count++);
		                    cellts31.setCellStyle(teusStyle);
		                    cellts31.setCellFormula(calculateColumnTotal(excelSheet,count));
		                    evaluator.evaluateFormulaCell(cellts31);
		                    
		                    
		                
		              
		                Cell formulaCell1 = row.createCell(count++);
		                formulaCell1.setCellStyle(teusStyle);
		                formulaCell1.setCellFormula(calculateColumnTotal(excelSheet,count));
		               
		                evaluator.evaluateFormulaCell(formulaCell1);
		                
//		                ---

				      
				                    Cell cell = row.createCell(count++);
				                    cell.setCellStyle(teusStyle);
				                    cell.setCellFormula(calculateColumnTotal(excelSheet,count));
				                    evaluator.evaluateFormulaCell(cell);
				                    
				                    Cell cell3s = row.createCell(count++);
						 			cell3s.setCellStyle(teusStyle);
						 			cell3s.setCellFormula(calculateColumnTotal(excelSheet,count));
				                    evaluator.evaluateFormulaCell(cell3s);
						 			
						 			
						 			Cell cell4s = row.createCell(count++);
						 			cell4s.setCellStyle(teusStyle);
						 			cell4s.setCellFormula(calculateColumnTotal(excelSheet,count));
				                    evaluator.evaluateFormulaCell(cell4s);
						 			
						 			/*Cell cell5s = row.createCell(count++);
						 			cell5s.setCellStyle(my_style2);
						 			cell5s.setCellValue(checkDoubleValue(childmap1.getTotrev()));*/
						 			
						 			
						 			
						 			  int formulacolumnREV=count;
						                Cell formulaCellRev = row.createCell(count++);
						                formulaCellRev.setCellStyle(teusStyle);
						                formulaCellRev.setCellFormula(calculateColumnTotal(excelSheet,count));
						                evaluator.evaluateFormulaCell(formulaCellRev);
						               

						               
		            	}
		               
		                

		                colcnt++;
		            }
		            colcntnew++;
		        }

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	
	 private String getTotalLoadingFormula(int end, int start) {
		 
		 String formula = "";
		 //end-=4;
		 int t=0;
		    
		    for (int i = start; i < end; i += 12) {
		        formula += "INDIRECT(\"" + getColumnHeader(i, "") + "\" & ROW())";
		        if (i + 12 < end) {
		            formula += " + ";
		        }
		    }

		   // System.out.println(formula);
		    return formula;
	}

	public  String calculateColumnTotal(Sheet sheet, int columnIndex) {
		 columnIndex -=1;
	      
	        String formula="";
	        try {
	        	int lastRow=sheet.getLastRowNum();
	        	//lastRow-=1;
	        	
	        	    formula = "SUM(" + getColumnHeader(columnIndex,"") + "7:" + getColumnHeader(columnIndex,"") + lastRow + ")";
	        
	        
	        }catch (Exception e) {
				e.printStackTrace();
			}
	        return formula;
	    }
	
	 public  String incrementHeader(String header, int incrementCount) {
	        if (header == null || header.isEmpty() ) {
	            throw new IllegalArgumentException("Invalid input");
	        }

	        char[] headerChars = header.toCharArray();
	        int lastIndex = headerChars.length - 1;
	        int charValue = headerChars[lastIndex] + incrementCount;

	        while (charValue > 'Z') {
	            headerChars[lastIndex] = (char) ('A' + (charValue - 'Z' - 1));
	            charValue = 'A';
	            if (lastIndex == 0) {
	                // Need to prepend another character if we're at the beginning of the header
	                char[] newHeaderChars = new char[headerChars.length + 1];
	                newHeaderChars[0] = 'A';
	                System.arraycopy(headerChars, 0, newHeaderChars, 1, headerChars.length);
	                headerChars = newHeaderChars;
	                break;
	            }
	            lastIndex--;
	            charValue = headerChars[lastIndex] + 1; // Increment the previous character
	        }

	        headerChars[lastIndex] = (char) charValue;
	        return new String(headerChars);
	    }
	 
	 public  String incrementHeader1(String header, int incrementCount) {
	        if (header == null || header.isEmpty() ) {
	            throw new IllegalArgumentException("Invalid input");
	        }

	        char[] headerChars = header.toCharArray();
	        int lastIndex = headerChars.length - 1;
	        int charValue = headerChars[lastIndex] + incrementCount;

	        while (charValue > 'Z') {
	            headerChars[lastIndex] = (char) ('A' + (charValue - 'Z' - 1));
	            charValue = 'A';
	            if (lastIndex == 0) {
	                // Need to prepend another character if we're at the beginning of the header
	                char[] newHeaderChars = new char[headerChars.length + 1];
	                newHeaderChars[0] = 'A';
	                System.arraycopy(headerChars, 0, newHeaderChars, 1, headerChars.length);
	                headerChars = newHeaderChars;
	                break;
	            }
	            lastIndex--;
	            charValue = headerChars[lastIndex] + 1; // Increment the previous character
	        }

	        headerChars[lastIndex] = (char) charValue;
	        return new String(headerChars);
	    }

	
	public String getColumnHeader(int column,String val) {
		if(val.equals("OUT")) {
			
			column -= 3;
		}else if(val.equals("COST")){
			column -= 3;
		}
		else if(val.equals("REV")){
			column -= 7;
		}
		else if(val.equals("REVNEW")){
			column -= 11;
		}
		 
	    StringBuilder header = new StringBuilder();
	    while (column >= 0) {
	        header.insert(0, (char) ('A' + column % 26));
	        column = column / 26 - 1;
	    }
	   // System.out.println(header.toString());
	    return header.toString();
	}

	private void setExcelHeaderser(XSSFSheet excelSheet, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, TerritorySalesBean bean, XSSFCellStyle my_stylem, XSSFCellStyle my_style33,
			XSSFCellStyle my_style34, XSSFWorkbook workbook,XSSFCellStyle revStyle, XSSFCellStyle redStyle) {

		
		Row rowRed = excelSheet.createRow((short) 1);
		rowRed.setHeight((short) 350);
		
		 Cell cellRed = rowRed.createCell(3);
		 cellRed.setCellStyle(redStyle);
		 cellRed.setCellValue("Kindly no need to enter Total and Total Loading.");
			excelSheet.addMergedRegion(new CellRangeAddress(1,1, 3, 7));
			
			cellRed = rowRed.createCell(4);
			 cellRed.setCellStyle(redStyle);
			 cellRed.setCellValue("");
			 
			 cellRed = rowRed.createCell(5);
			 cellRed.setCellStyle(redStyle);
			 cellRed.setCellValue("");
			 cellRed = rowRed.createCell(6);
			 cellRed.setCellStyle(redStyle);
			 cellRed.setCellValue("");
			 
			 cellRed = rowRed.createCell(7);
			 cellRed.setCellStyle(redStyle);
			 cellRed.setCellValue("");
		
		Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			
			Row row12 = excelSheet.createRow((short) 2);
			row12.setHeight((short) 350);
			
 			int colcountnew = 4;
 			int collen = 15;
 			int addone=11;
 			  Cell cell1 = row1.createCell(0);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Customer");
				excelSheet.addMergedRegion(new CellRangeAddress(3,3, 0, 3));
				
				cell1 = row1.createCell(1);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				cell1 = row1.createCell(2);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				cell1 = row1.createCell(3);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("");
				
				 Cell cell12 = row12.createCell(0);
					cell12.setCellStyle(my_style1);
					cell12.setCellValue("Customer");
					excelSheet.addMergedRegion(new CellRangeAddress(2,2, 0, 3));
					
					cell12 = row12.createCell(1);
					cell12.setCellStyle(my_style1);
					cell12.setCellValue("");
					cell12 = row12.createCell(2);
					cell12.setCellStyle(my_style1);
					cell12.setCellValue("");
					cell12 = row12.createCell(3);
					cell12.setCellStyle(my_style1);
					cell12.setCellValue("");
		
			for (LocalDtlBean map :bean.getPodList1()) {


		Cell cell3 = row12.createCell(colcountnew);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue(map.getPod());
		excelSheet.addMergedRegion(new CellRangeAddress(2,2, colcountnew, collen));
   
		collen++;
		colcountnew=collen;
		collen=collen+addone;
	}
			colcountnew=5;
			
			for (LocalDtlBean map :bean.getPodList1()) {
				
				

				Cell cell1l2jkg = row12.createCell(colcountnew++);
				cell1l2jkg.setCellStyle(my_style1);
				cell1l2jkg.setCellValue("");
				
				Cell cell1l3jkg = row12.createCell(colcountnew++);
				cell1l3jkg.setCellStyle(my_style1);
				cell1l3jkg.setCellValue("");

				Cell cell1l4jkg = row12.createCell(colcountnew++);
				cell1l4jkg.setCellStyle(my_style1);
				cell1l4jkg.setCellValue("");
				
				Cell cell1l51jkg = row12.createCell(colcountnew++);
				cell1l51jkg.setCellStyle(my_style1);
				cell1l51jkg.setCellValue("");

				Cell cell1l61jkg = row12.createCell(colcountnew++);
				cell1l61jkg.setCellStyle(my_style1);
				cell1l61jkg.setCellValue("");
				
				Cell cell1l71jkg = row12.createCell(colcountnew++);
				cell1l71jkg.setCellStyle(my_style1);
				cell1l71jkg.setCellValue("");

				Cell cell1l81jkg = row12.createCell(colcountnew++);
				cell1l81jkg.setCellStyle(my_style1);
				cell1l81jkg.setCellValue("");
				
				
				Cell cell1l5jkg = row12.createCell(colcountnew++);
				cell1l5jkg.setCellStyle(my_style1);
				cell1l5jkg.setCellValue("");

				Cell cell1l6jkg = row12.createCell(colcountnew++);
				cell1l6jkg.setCellStyle(my_style1);
				cell1l6jkg.setCellValue("");
				
				Cell cell1l7jkg = row12.createCell(colcountnew++);
				cell1l7jkg.setCellStyle(my_style1);
				cell1l7jkg.setCellValue("");

				Cell cell1l8jkg = row12.createCell(colcountnew++);
				cell1l8jkg.setCellStyle(my_style1);
				cell1l8jkg.setCellValue("");
				
				colcountnew++;

			}
			
			
			//Outlook  -- Revenue

			Row rowm = excelSheet.createRow((short) 4);
			rowm.setHeight((short) 350);
			
			Cell cell1m = rowm.createCell(0);
			cell1m.setCellStyle(my_style1);
			cell1m.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(4,4, 0, 3));
			
			cell1m = rowm.createCell(1);
			cell1m.setCellStyle(my_style1);
			cell1m.setCellValue("");
			cell1m = rowm.createCell(2);
			cell1m.setCellStyle(my_style1);
			cell1m.setCellValue("");
			cell1m = rowm.createCell(3);
			cell1m.setCellStyle(my_style1);
			cell1m.setCellValue("");
			
			colcountnew=4;
			int collen1 = 7;
			int collen3 = 11;
			int collen2 = 15;
			int addone1=3;
		for (int i = 0; i < bean.getPodList1().size(); i++) {
			
			Cell cell1m1 = rowm.createCell(colcountnew);
			cell1m1.setCellStyle(my_style1);
			cell1m1.setCellValue("Outlook");
			excelSheet.addMergedRegion(new CellRangeAddress(4,4, colcountnew, collen1));
			
			collen1++;
			collen3=collen1+addone1;
			Cell cell1m5 = rowm.createCell(collen1);
			cell1m5.setCellStyle(my_style1);
			cell1m5.setCellValue("Cost");
			excelSheet.addMergedRegion(new CellRangeAddress(4,4, collen1, collen3));
			
			
			collen3++;
			collen2=collen3+addone1;
			Cell cell1m2 = rowm.createCell(collen3);
			cell1m2.setCellStyle(my_style1);
			cell1m2.setCellValue("Revenue");
			excelSheet.addMergedRegion(new CellRangeAddress(4,4, collen3, collen2));
			
			collen2++;
			colcountnew=collen2;
			collen1=colcountnew+addone1;
		}

		
		
		colcountnew=4;
		
		Row rowl = excelSheet.createRow((short) 5);
		rowl.setHeight((short) 350);
		
		Cell cell10 = rowl.createCell(0);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("");
		excelSheet.addMergedRegion(new CellRangeAddress(5,5, 0, 3));
		
		cell10 = rowl.createCell(1);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("");
		cell10 = rowl.createCell(2);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("");
		cell10 = rowl.createCell(3);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("");
		/*Row rowlt = excelSheet.createRow((short) 2);
		rowlt.setHeight((short) 350);*/

		for (LocalDtlBean map :bean.getPodList1()) {
		
		Cell cell1l1jk = row1.createCell(colcountnew++);
		cell1l1jk.setCellStyle(my_style1);
		cell1l1jk.setCellValue(map.getPod());

		Cell cell1l2jk = row1.createCell(colcountnew++);
		cell1l2jk.setCellStyle(my_style1);
		cell1l2jk.setCellValue(map.getPod());
		
		Cell cell1l3jk = row1.createCell(colcountnew++);
		cell1l3jk.setCellStyle(my_style1);
		cell1l3jk.setCellValue(map.getPod());

		Cell cell1l4jk = row1.createCell(colcountnew++);
		cell1l4jk.setCellStyle(my_style1);
		cell1l4jk.setCellValue(map.getPod());
		
		
		Cell cell1l5jk = row1.createCell(colcountnew++);
		cell1l5jk.setCellStyle(my_style1);
		cell1l5jk.setCellValue(map.getPod());

		Cell cell1l6jk = row1.createCell(colcountnew++);
		cell1l6jk.setCellStyle(my_style1);
		cell1l6jk.setCellValue(map.getPod());
		
		Cell cell1l7jk = row1.createCell(colcountnew++);
		cell1l7jk.setCellStyle(my_style1);
		cell1l7jk.setCellValue(map.getPod());

		Cell cell1l8jk = row1.createCell(colcountnew++);
		cell1l8jk.setCellStyle(my_style1);
		cell1l8jk.setCellValue(map.getPod());
		
		Cell cell1l51jk = row1.createCell(colcountnew++);
		cell1l51jk.setCellStyle(my_style1);
		cell1l51jk.setCellValue(map.getPod());

		Cell cell1l61jk = row1.createCell(colcountnew++);
		cell1l61jk.setCellStyle(my_style1);
		cell1l61jk.setCellValue(map.getPod());
		
		Cell cell1l71jk = row1.createCell(colcountnew++);
		cell1l71jk.setCellStyle(my_style1);
		cell1l71jk.setCellValue(map.getPod());

		Cell cell1l81jk = row1.createCell(colcountnew++);
		cell1l81jk.setCellStyle(my_style1);
		cell1l81jk.setCellValue(map.getPod());

	}
	
		colcountnew=4;
	
for (int i = 0; i < bean.getPodList1().size(); i++) {
		
		Cell cell1l1 = rowl.createCell(colcountnew++);
		cell1l1.setCellStyle(my_style1);
		cell1l1.setCellValue("D20");

		Cell cell1l2 = rowl.createCell(colcountnew++);
		cell1l2.setCellStyle(my_style1);
		cell1l2.setCellValue("D40H");
		
		Cell cell1l3 = rowl.createCell(colcountnew++);
		cell1l3.setCellStyle(my_style1);
		cell1l3.setCellValue("R40H");

		Cell cell1l4 = rowl.createCell(colcountnew++);
		cell1l4.setCellStyle(my_style1);
		cell1l4.setCellValue("TUES");
		
		Cell cell1l11 = rowl.createCell(colcountnew++);
		cell1l11.setCellStyle(my_style1);
		cell1l11.setCellValue("D20");

		Cell cell1l22 = rowl.createCell(colcountnew++);
		cell1l22.setCellStyle(my_style1);
		cell1l22.setCellValue("D40H");
		
		Cell cell1l33 = rowl.createCell(colcountnew++);
		cell1l33.setCellStyle(my_style1);
		cell1l33.setCellValue("R40H");

		Cell cell1l44 = rowl.createCell(colcountnew++);
		cell1l44.setCellStyle(my_style1);
		cell1l44.setCellValue("TOTAL");
		
		
		Cell cell1l5 = rowl.createCell(colcountnew++);
		cell1l5.setCellStyle(my_style1);
		cell1l5.setCellValue("D20");

		Cell cell1l6 = rowl.createCell(colcountnew++);
		cell1l6.setCellStyle(my_style1);
		cell1l6.setCellValue("D40H");
		
		Cell cell1l7 = rowl.createCell(colcountnew++);
		cell1l7.setCellStyle(my_style1);
		cell1l7.setCellValue("R40H");

		Cell cell1l8 = rowl.createCell(colcountnew++);
		cell1l8.setCellStyle(my_style1);
		cell1l8.setCellValue("USD");

	}
       row1.setZeroHeight(true);	
       
       
       
       
		
	}

	private void setExcelMainHeaderser(XSSFSheet excelSheet, XSSFCellStyle my_style, XSSFCellStyle my_style2,
			TerritorySalesBean bean) {
		
		
	}
	
	
		
	 public static double checkDoubleValue(Double value) {
		 
	        return (value != null) ? value : 0.0;
	    }

	 
	 public static Integer checkIntegerValue(Integer value) {
		    return (value != null) ? value : 0;
		}

	 
	@Override
	public CommonUtilityResultBean uploadFileNew(MultipartFile file) {

		
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		HashMap<String, Object> map = new HashMap();
		List<String> errorList = new ArrayList<>();
		List<LocalDtlBean> membersList = new ArrayList<>();
		ArrayList<Object> rowval = new ArrayList<>();
			boolean isSuccess = false;
			String fileName = file.getOriginalFilename();
			Iterator<Row> rowIterator = null;
			Workbook workbook = null;
			XSSFSheet sheet2=null;
			int memberType = 0;
			String userFlag = "e";
			int i = 0;
			boolean errorFlag = false;
			int totlen=0;
			try {
				
				org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
				org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
				int j = 0;
				Sheet sheet = null;
				if (fileName.endsWith("xls")) {
					
					  workbook = new HSSFWorkbook(file.getInputStream());
					  
					  HSSFSheet sheet1 = (HSSFSheet) workbook.getSheetAt(0);
					 

					POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
					wb_hssf = new HSSFWorkbook(fs);
					sheet = wb_hssf.getSheetAt(0);
					rowIterator = sheet.rowIterator();
					 totlen=sheet.getLastRowNum();
					j = 1;
				} else if (fileName.endsWith("xlsx")) {

					workbook = new XSSFWorkbook(file.getInputStream());
					 sheet2 = (XSSFSheet) workbook.getSheetAt(0);
					rowIterator = sheet2.rowIterator();
					
					 totlen=sheet2.getRow(7).getLastCellNum();
					//totlen=130;
					j = 1;

				} else {
					System.out.println("Not a valid file format");
				}
				int rowCnt = 0;
				int x =0;
				int startingRow = 7;
			

			Row hedPod=	sheet2.getRow(3);
				
				Map<String, List<LocalDtlBean>> outLookMap = new HashMap<>();

				while (rowIterator.hasNext()) {
				    Row row = rowIterator.next();
				    rowCnt += 1;

				    if (rowCnt < startingRow) {
				        continue;
				    }

				    Cell testCell = row.getCell(0);
				    
				    if(testCell!=null) {
				    List<LocalDtlBean> portList = new ArrayList<>();
				    
				    for (int b = 4; b < totlen; b++) {
				    	
				    	Cell cusCode = row.getCell(0);
				        Cell cusname = row.getCell(1);


				        if (cusname.getCellType() != Cell.CELL_TYPE_BLANK) {
				            LocalDtlBean dtlBean = new LocalDtlBean();
				            dtlBean.setCustomer(cusCode.getStringCellValue());
				            dtlBean.setCustomerName(cusname.getStringCellValue());
				            
				            int hd=b;
				            Cell d20_teus = row.getCell(b++);

				            if (b != 1 && b != 0 && d20_teus != null && d20_teus.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (d20_teus.getCellType() == Cell.CELL_TYPE_NUMERIC ||d20_teus.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                    dtlBean.setD20teus((int) d20_teus.getNumericCellValue());
				                    
				                    if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                  
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setD20teus(null);
				            }
				            
				            hd=b;
				            Cell d40_teus = row.getCell(b++);

				            if (b != 1 && b != 0 && d40_teus != null && d40_teus.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (d40_teus.getCellType() == Cell.CELL_TYPE_NUMERIC ||d40_teus.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                    dtlBean.setD40teus((int) d40_teus.getNumericCellValue());
				                    
				                    if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setD40teus(null);
				            }
				            
				            hd=b;
				            Cell r40_teus = row.getCell(b++);

				            if (b != 1 && b != 0 && r40_teus != null && r40_teus.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (r40_teus.getCellType() == Cell.CELL_TYPE_NUMERIC ||r40_teus.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setR40teus((int) r40_teus.getNumericCellValue());
				                	
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setR40teus(null);
				            }
				            
				            hd=b;
				            Cell tot_teus = row.getCell(b++);

				            if (b != 1 && b != 0 && tot_teus != null && tot_teus.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (tot_teus.getCellType() == Cell.CELL_TYPE_FORMULA ||tot_teus.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setTotteus((int) tot_teus.getNumericCellValue());
				                	
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                	//dtlBean.setTotteus(0);
				                }
				            }else {
				            	dtlBean.setTotteus(null);
				            }
				            
				            
//				            cost
				            
				             hd=b;
				            Cell costd20 = row.getCell(b++);

				            if (b != 1 && b != 0 && costd20 != null && costd20.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (costd20.getCellType() == Cell.CELL_TYPE_NUMERIC ||costd20.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                    dtlBean.setCostd20((int) costd20.getNumericCellValue());
				                    
				                    if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                  
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setCostd20(null);
				            }
				            
				            hd=b;
				            Cell costd40 = row.getCell(b++);

				            if (b != 1 && b != 0 && costd40 != null && costd40.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (costd40.getCellType() == Cell.CELL_TYPE_NUMERIC ||costd40.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                    dtlBean.setCostd40((int) costd40.getNumericCellValue());
				                    
				                    if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setCostd40(null);
				            }
				            
				            hd=b;
				            Cell costr40 = row.getCell(b++);

				            if (b != 1 && b != 0 && costr40 != null && costr40.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (costr40.getCellType() == Cell.CELL_TYPE_NUMERIC ||costr40.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setCostr40((int) costr40.getNumericCellValue());
				                	
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setCostr40(null);
				            }
				            
				            hd=b;
				            Cell costtotal = row.getCell(b++);

				            if (b != 1 && b != 0 && costtotal != null && costtotal.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (costtotal.getCellType() == Cell.CELL_TYPE_FORMULA ||costtotal.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setCosttotrev((int) costtotal.getNumericCellValue());
				                	
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                	//dtlBean.setTotteus(0);
				                }
				            }else {
				            	dtlBean.setCosttotrev(null);
				            	
				            }
				            
				            
				            
				            
				            //REV
				            hd=b;
				            Cell d20_rev = row.getCell(b++);

				            if (b != 1 && b != 0 && d20_rev != null && d20_rev.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (d20_rev.getCellType() == Cell.CELL_TYPE_NUMERIC ||d20_rev.getCellType()== Cell.CELL_TYPE_FORMULA ) {
				                	dtlBean.setD20( d20_rev.getNumericCellValue());
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setD20(null);
				            }
				            
				            hd=b;
				            Cell d40_rev = row.getCell(b++);

				            if (b != 1 && b != 0 && d40_rev != null && d40_rev.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (d40_rev.getCellType() == Cell.CELL_TYPE_NUMERIC ||d40_rev.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setD40( d40_rev.getNumericCellValue());
				                	
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setD40(null);
				            }
				            
				            hd=b;
				            Cell r40_rev = row.getCell(b++);

				            if (b != 1 && b != 0 && r40_rev != null && r40_rev.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (r40_rev.getCellType() == Cell.CELL_TYPE_NUMERIC ||r40_rev.getCellType()== Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setR40(r40_rev.getNumericCellValue());
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                    // Handle error for non-numeric totalCost
				                }
				            }else {
				            	dtlBean.setR40(null);
				            }
				            
				            hd=b;
				            Cell tot_rev = row.getCell(b);

				            if (b != 1 && b != 0 && tot_rev != null && tot_rev.getCellType() != Cell.CELL_TYPE_BLANK) {
				                if (tot_rev.getCellType() == Cell.CELL_TYPE_NUMERIC || tot_rev.getCellType() == Cell.CELL_TYPE_FORMULA) {
				                	dtlBean.setTotrev(tot_rev.getNumericCellValue());
				                	if(hedPod!=null) {
				                    	 Cell podd20 = hedPod.getCell(hd);
				                    	 dtlBean.setPod(podd20.getStringCellValue());
				                    }
				                } else {
				                	//dtlBean.setTotrev(999.0);
				                }
				            }else {
				            	dtlBean.setTotrev(null);
				            }

				            portList.add(dtlBean);
				        }
				    }

				    if (!portList.isEmpty()) {
				        outLookMap.put(portList.get(0).getCustomer(), portList);
				    }
				    }
				    
				}
				 map.put("outLookMap", outLookMap);
				commonUtilityResultBean.setResMap(map);
				commonUtilityResultBean.setSuccess(true);

			} catch (Exception e) {
				e.printStackTrace();
				isSuccess = false;
				errorList.add("Error in Upload " + e);
				commonUtilityResultBean.setSuccess(true);
			}

			return commonUtilityResultBean;
		
		}

	@Override
	public boolean editImportExcel(TerritorySalesBean bean, String exportFilesPath) {
		TerritorySalesBean beanList = new TerritorySalesBean();	
		HashMap map = new HashMap<>();
	try
		{		
			
			
	// Blank workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle my_style = workbook.createCellStyle();
	my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style.setAlignment(my_style.ALIGN_CENTER);
	my_style.setFillForegroundColor(HSSFColor.DARK_TEAL.index);
	my_style.setFillPattern(my_style.SOLID_FOREGROUND);
	XSSFFont font = workbook.createFont();
	font.setFontHeight((short) 200);
	font.setFontName("Cambria");
	font.setColor(HSSFColor.WHITE.index);
	// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 15);
	my_style.setFont(font);
	XSSFCellStyle my_style1 = workbook.createCellStyle();
	my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style1.setAlignment(my_style.ALIGN_CENTER);
	my_style1.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
	my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
	XSSFFont font1 = workbook.createFont();
	font1.setFontHeight((short) 200);
	font1.setFontName("Cambria");
	font1.setColor(HSSFColor.BLACK.index);
	font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font1.setFontHeightInPoints((short) 10);
	my_style1.setFont(font1);
	
	
	XSSFCellStyle my_stylem = workbook.createCellStyle();
	my_stylem.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_stylem.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_stylem.setAlignment(my_style.ALIGN_CENTER);
	my_stylem.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
	my_stylem.setFillPattern(my_style.SOLID_FOREGROUND);
	my_stylem.setFont(font1);
	
	
	XSSFCellStyle my_style2 = workbook.createCellStyle();
	my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	

	XSSFCellStyle my_style2l = workbook.createCellStyle();
	my_style2l.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2l.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2l.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2l.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2l.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	
	XSSFColor mycolor = new XSSFColor(new java.awt.Color(222,235, 246));



	XSSFCellStyle my_style2Rev = workbook.createCellStyle();
	my_style2Rev.setFillForegroundColor(mycolor);
	my_style2Rev.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2Rev.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	
	
	XSSFCellStyle my_style2TEUS = workbook.createCellStyle();
	my_style2TEUS.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
	my_style2TEUS.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2TEUS.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	
	XSSFCellStyle my_styleHRev = workbook.createCellStyle();
	my_styleHRev.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHRev.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_styleHRev.setAlignment(my_style.ALIGN_CENTER);
	my_styleHRev.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
	my_styleHRev.setFillPattern(my_style.SOLID_FOREGROUND);
	
	//my_styleHRev.setFont(font1);
	
	
	XSSFCellStyle my_styleHTues = workbook.createCellStyle();
	my_styleHTues.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_styleHTues.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_styleHTues.setAlignment(my_style.ALIGN_CENTER);
	my_styleHTues.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
	my_styleHTues.setFillPattern(my_style.SOLID_FOREGROUND);
	
	//my_styleHTues.setFont(font1);
	
	
	XSSFCellStyle my_styleRed = workbook.createCellStyle();
	my_styleRed.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_styleRed.setFillBackgroundColor(IndexedColors.RED.getIndex());
	my_styleRed.setAlignment(my_styleRed.ALIGN_CENTER);
	//my_styleRed.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
	my_styleRed.setFillPattern(my_styleRed.SOLID_FOREGROUND);
	
	
	XSSFFont fontRed = workbook.createFont();
	fontRed.setFontHeight((short) 200);
	//fontRed.setFontName("Cambria");
	fontRed.setColor(HSSFColor.RED.index);
	fontRed.setBoldweight(Font.BOLDWEIGHT_BOLD);
	fontRed.setFontHeightInPoints((short) 10);
	my_styleRed.setFont(fontRed);
	
	XSSFCellStyle my_style3 = workbook.createCellStyle();
	my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style3.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	XSSFFont font2 = workbook.createFont();
	font2.setFontHeight((short) 200);
	font2.setFontName("Cambria");
	font2.setColor(HSSFColor.WHITE.index);
	font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font2.setFontHeightInPoints((short) 10);
	my_style3.setFont(font2);
	// Create a blank sheet
	XSSFSheet excelSheet = workbook.createSheet("IMPORT EDIT DETAILS");

	excelSheet.createFreezePane( 0,  6);
	// set main header
	setExcelMainHeaderser(excelSheet, my_style,my_style2,bean);

	// set header
	setExcelHeaderser(excelSheet, my_style1,my_style2,my_style3,bean,my_stylem,my_style3,my_style3,workbook,my_styleHRev,my_styleRed);

	// set Data
	setExcelRowsser(excelSheet, bean,my_style1, my_style2, my_style2l, my_style3, my_style3, my_style3, my_style3, my_style3,workbook, map,my_styleHRev,my_styleHTues);

 
	// export excell
	String sFileUrl = writeExcelEditImp(workbook, exportFilesPath);

	}
	catch (Exception e) {
		e.printStackTrace();
		}
		
		return true;
		
	}

	private String writeExcelEditImp(XSSFWorkbook workbook, String exportFilesPath) {


		String l_str_file_out = exportFilesPath + "/Territory_Sales_Edit.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Territory_Sales_Edit.xlsx";
	}

	
	
	 
	 
}

