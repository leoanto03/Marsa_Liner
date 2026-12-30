package com.feedertech.salesmktg.reports.loadingUnitReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFCreationHelper;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.ExcelUtils.ExcelUtils;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary.GFSVesselCargoIncidentSummaryBean;

@Service
public class LoadingUnitReportServiceImpl implements LoadingUnitReportService {

	@Autowired
	LoadingUnitReportDAO loadingUnitReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	
	DecimalFormat df = new DecimalFormat("#.000");
		
	public String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	public String checkNullBoolean(String value) {
		try {
			value = value == null || value.equals("null")  || value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	private static String writeExcel(XSSFWorkbook myWorkBook, String filePath, String voyage) {
		 // String l_str_file_out = "E://Excel export" + "/VoyageCosting-" + voyage + ".xlsx";
		String l_str_file_out = filePath + "/BunkerReportCosting.xlsx";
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
		return "BunkerReportCosting.xlsx";
	}
	
	@Override
	public LoadingUnitReportResultBean exportConsumptionExcel(String filePath, String imgPath, String vessel, String voyage, String fromDate, String toDate) {
		String fileName = "";
		
		
		String Formcode = "F3854";
		String Exporttype=".xlsx";
		String ExportName="Loading Unit Export";
		LoadingUnitReportResultBean resultBean = new LoadingUnitReportResultBean();
		try {

			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");

			Font font = wb.createFont();
			XSSFCellStyle style = wb.createCellStyle();
			font.setFontHeight((short) 200);
			font.setFontName("Arial Black");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setUnderline(XSSFFont.U_SINGLE);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			XSSFCellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style1.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style1.setFont(font1);
			style1.setWrapText(true);
			style1.setAlignment(CellStyle.ALIGN_CENTER);
			

			Font font2 = wb.createFont();
			XSSFCellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style2.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
			style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style2.setFont(font2);
			style2.setWrapText(true);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Font font3 = wb.createFont();
			XSSFCellStyle style3 = wb.createCellStyle();
			font3.setFontHeight((short) 200);
			font3.setFontName("Oregon LDO");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style3.setFont(font3);
			style3.setWrapText(true);
			style3.setAlignment(CellStyle.ALIGN_CENTER);
			style3.setDataFormat(wb.createDataFormat().getFormat("0.00"));

			Font font4 = wb.createFont();
			XSSFCellStyle style4 = wb.createCellStyle();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial Black");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style4.setFillForegroundColor(IndexedColors.ROSE.getIndex());
			style4.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style4.setFont(font4);
			style4.setWrapText(true);
			style4.setAlignment(CellStyle.ALIGN_CENTER);
			
			Font font5 = wb.createFont();
			XSSFCellStyle style5 = wb.createCellStyle();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial Black");
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style5.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
			style5.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style5.setFont(font5);
			style5.setWrapText(true);
			style5.setAlignment(CellStyle.ALIGN_CENTER);
			
			Font font6 = wb.createFont();
			XSSFCellStyle style6 = wb.createCellStyle();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial Black");
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style6.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			style6.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style6.setFont(font6);
			style6.setWrapText(true);
			style6.setAlignment(CellStyle.ALIGN_CENTER);
			
			
			Font font7 = wb.createFont();
			XSSFCellStyle style7 = wb.createCellStyle();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial Black");
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style7.setFillForegroundColor(IndexedColors.TAN.getIndex());
			style7.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style7.setFont(font7);
			style7.setWrapText(true);
			style7.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle style15 = wb.createCellStyle();
			Font font15 = wb.createFont();
			font15.setFontHeight((short) 200);
			font15.setFontName("Arial Black");
			font15.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font15).setColor(color_blue);
			font5.setUnderline(XSSFFont.U_SINGLE);
			style15.setFont(font15);
			style15.setWrapText(true);
			style15.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCreationHelper createHelper = wb.getCreationHelper();
			XSSFCellStyle style9 = wb.createCellStyle();
			style9.setWrapText(true);
			style9.setDataFormat(createHelper.createDataFormat().getFormat("dd/mm/yyyy hh24:mi:ss"));

			XSSFCellStyle style10 = wb.createCellStyle();
			style10.setFillBackgroundColor(IndexedColors.DARK_GREEN.getIndex());
			style10.setFillPattern(CellStyle.ALIGN_FILL);
			style10.setDataFormat(wb.createDataFormat().getFormat("0.00"));
			Font font10 = wb.createFont();
			font10.setColor(IndexedColors.WHITE.getIndex());
			style10.setFont(font10);

			XSSFCellStyle style11 = wb.createCellStyle();
			Font font11 = wb.createFont();
			font11.setColor(IndexedColors.WHITE.getIndex());
			style11.setFont(font11);

			// finished styles

			
			// sheet1
			boolean reportRecordStatus = false;
			String vessels[] = vessel.split(",");
			for (String vesselIn : vessels) {
				//Integer count = loadingUnitReportDAO.getCountBunkerConsumptionDetails(vesselIn, voyage, fromDate, toDate);
				List<Map<String, Object>> lbunkerConsumption = loadingUnitReportDAO.getBunkerConsumptionDetails(vesselIn,voyage,fromDate,toDate);
				if (!lbunkerConsumption.isEmpty() && lbunkerConsumption.size() > 0) {
					XSSFSheet sheetMulti = wb.createSheet(vesselIn);
					sheetMulti.setZoom(4, 5);
					sheetMulti.setFitToPage(true);
					sheetMulti.createFreezePane(5, 2);

					PrintSetup pst = sheetMulti.getPrintSetup();
					// for main headings
					SetConsumptionExcelMainHeadings(wb, sheetMulti, style2, style5, style1, style4, style6, style7,
							style15, filePath, imgPath, vesselIn);

					SetConsumptionExcelDetails(wb, sheetMulti, style2, style5, style1, style4, style6, style7, style15,
							filePath, imgPath, vesselIn, voyage, fromDate, toDate, lbunkerConsumption);

					for (int colIndex = 0; colIndex < 15; colIndex++) {
						sheetMulti.autoSizeColumn(colIndex);
					}
					reportRecordStatus = true;
				}
			}

			if (reportRecordStatus) {
				fileName = writeExcelBC(wb, filePath);
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
				resultBean.setMessage("Downloaded successfully");
				resultBean.setSuccess(reportRecordStatus);
			} else {
				resultBean.setMessage("No records found!");
				resultBean.setSuccess(reportRecordStatus);
			}
			resultBean.setFileName(fileName);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("Error in download");
			resultBean.setSuccess(false);
		} finally {

		}
		return resultBean;
	}
	
	
	private void SetConsumptionExcelDetails(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style2, XSSFCellStyle style5, XSSFCellStyle style1, XSSFCellStyle style4,
			XSSFCellStyle style6, XSSFCellStyle style7, XSSFCellStyle style15, String filePath, String imgPath, String vessel2, String voyage, String fromDate, String toDate, List<Map<String, Object>> lbunkerConsumption) {
		// TODO Auto-generated method stub
		int record = 2;
		try {
			//List<Map<String, Object>> lbunkerConsumption = loadingUnitReportDAO.getBunkerConsumptionDetails(vessel2,voyage,fromDate,toDate);

			for (Map<String, Object> values : lbunkerConsumption) {

				Row row = sheet.createRow(record++);
				row.setHeight( (short)  350);
				
				Cell cell0 = row.createCell(0);
				cell0.setCellValue(values.get("r_voyage").toString());
				
				Cell cell1 = row.createCell(1);
				cell1.setCellValue(values.get("r_pol").toString());
				
				Cell cell2 = row.createCell(2);
				cell2.setCellValue(values.get("r_pod").toString());
				
				Cell cell3 = row.createCell(3);
				cell3.setCellValue(values.get("r_fpod").toString());
				
				Cell cell4 = row.createCell(4);
				cell4.setCellValue(values.get("r_mlo").toString());
				
				Cell cell5 = row.createCell(5);
				cell5.setCellValue(values.get("d20").toString());
				
				Cell cell6 = row.createCell(6);
				cell6.setCellValue(values.get("d40").toString());
				
				Cell cell7 = row.createCell(7);
				cell7.setCellValue(values.get("dh40").toString());
				
				Cell cell8 = row.createCell(8);
				cell8.setCellValue(values.get("d45").toString());
				
				Cell cell9 = row.createCell(9);
				cell9.setCellValue(values.get("tot").toString());
				
				Cell cell10 = row.createCell(10);
				cell10.setCellValue(values.get("weight").toString());
				
				Cell cell11 = row.createCell(11);
				cell11.setCellValue(values.get("of20").toString());
				
				Cell cell12 = row.createCell(12);
				cell12.setCellValue(values.get("imco20").toString());
				
				Cell cell13 = row.createCell(13);
				cell13.setCellValue(values.get("r20").toString());
				
				Cell cell14 = row.createCell(14);
				cell14.setCellValue(values.get("lss20").toString());
				
				Cell cell15 = row.createCell(15);
				cell15.setCellValue(values.get("ewri20").toString());
				
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	


	public void SetConsumptionExcelMainHeadings(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style2, XSSFCellStyle style5, XSSFCellStyle style1, XSSFCellStyle style4, XSSFCellStyle style6, XSSFCellStyle style7, XSSFCellStyle style15,String path, String imgPath, String vessel) {
		try {

			Row row = sheet.createRow((short) 0);
			
			Cell cell01 = row.createCell((short) 0);
			cell01.setCellStyle(style4);
			cell01.setCellValue("Loading Unit Report");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));

			Row row1 = sheet.createRow((short) 1);
			
			Cell cell0 = row1.createCell((short) 0);
			cell0.setCellStyle(style4);
			cell0.setCellValue("VOYAGE");
			
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(style4);
			cell1.setCellValue("POL");
			
			Cell cell2 = row1.createCell((short) 2);
			cell2.setCellStyle(style4);
			cell2.setCellValue("POD");
			
			Cell cell3 = row1.createCell((short) 3);
			cell3.setCellStyle(style4);
			cell3.setCellValue("FPOD");
			
			Cell cell4 = row1.createCell((short) 4);
			cell4.setCellStyle(style4);
			cell4.setCellValue("MLO");
			
			Cell cell5 = row1.createCell((short) 5);
			cell5.setCellStyle(style4);
			cell5.setCellValue("20GP");
			
			Cell cell6 = row1.createCell((short) 6);
			cell6.setCellStyle(style4);
			cell6.setCellValue("40GP");
			
			Cell cell7 = row1.createCell((short) 7);
			cell7.setCellStyle(style4);
			cell7.setCellValue("40HC");
			
			Cell cell8 = row1.createCell((short) 8);
			cell8.setCellStyle(style4);
			cell8.setCellValue("45FT");
			
			Cell cell9 = row1.createCell((short) 9);
			cell9.setCellStyle(style4);
			cell9.setCellValue("Tues");
			
			Cell cell10 = row1.createCell((short) 10);
			cell10.setCellStyle(style4);
			cell10.setCellValue("GW (Weight)");
			
			Cell cell11 = row1.createCell((short) 11);
			cell11.setCellStyle(style4);
			cell11.setCellValue("OF Unit");
			
			Cell cell12 = row1.createCell((short) 12);
			cell12.setCellStyle(style4);
			cell12.setCellValue("DG Surcharge");
			
			Cell cell13 = row1.createCell((short) 13);
			cell13.setCellStyle(style4);
			cell13.setCellValue("RF Surcharge");
			
			Cell cell14 = row1.createCell((short) 14);
			cell14.setCellStyle(style4);
			cell14.setCellValue("LSS Surcharge");
			
			Cell cell15 = row1.createCell((short) 15);
			cell15.setCellStyle(style4);
			cell15.setCellValue("EWRI Surcharge");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static String writeExcelBC(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/LoadingUnitReport.xlsx";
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
		return "LoadingUnitReport.xlsx";
	}
	
	private static String writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/BookingvsRateRequest.xlsx";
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
		return "BookingvsRateRequest.xlsx";
	}

	@Override
	public LoadingUnitReportResultBean getSearchList(LoadingUnitReportBean objBean) {
		// TODO Auto-generated method stub
		return loadingUnitReportDAO.getSearchList(objBean);
	}

	@Override
	public LoadingUnitReportResultBean exportBookingvsRateRequest(String exportFilesPath,
			LoadingUnitReportBean objBean) {
		
		String fileName = "";
		String Formcode = "F3858";
		String Exporttype=".xlsx";
		String ExportName="BookingvsRateRequest";
		LoadingUnitReportResultBean resultBean = new LoadingUnitReportResultBean();
		
		try {

			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");

			Font font = wb.createFont();
			XSSFCellStyle style = wb.createCellStyle();
			font.setFontHeight((short) 200);
			font.setFontName("Arial Black");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setUnderline(XSSFFont.U_SINGLE);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			Font font1 = wb.createFont();
			XSSFCellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style1.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style1.setFont(font1);
			style1.setWrapText(true);
			style1.setAlignment(CellStyle.ALIGN_CENTER);
			

			Font font2 = wb.createFont();
			XSSFCellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style2.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
			style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style2.setFont(font2);
			style2.setWrapText(true);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Font font3 = wb.createFont();
			XSSFCellStyle style3 = wb.createCellStyle();
			font3.setFontHeight((short) 200);
			font3.setFontName("Oregon LDO");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style3.setFont(font3);
			style3.setWrapText(true);
			style3.setAlignment(CellStyle.ALIGN_CENTER);
			style3.setDataFormat(wb.createDataFormat().getFormat("0.00"));

			Font font4 = wb.createFont();
			XSSFCellStyle style4 = wb.createCellStyle();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial Black");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style4.setFillForegroundColor(IndexedColors.ROSE.getIndex());
			style4.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style4.setFont(font4);
			style4.setWrapText(true);
			style4.setAlignment(CellStyle.ALIGN_CENTER);
			
			Font font5 = wb.createFont();
			XSSFCellStyle style5 = wb.createCellStyle();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial Black");
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style5.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
			style5.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style5.setFont(font5);
			style5.setWrapText(true);
			style5.setAlignment(CellStyle.ALIGN_CENTER);
			
			Font font6 = wb.createFont();
			XSSFCellStyle style6 = wb.createCellStyle();
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial Black");
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style6.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
			style6.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style6.setFont(font6);
			style6.setWrapText(true);
			style6.setAlignment(CellStyle.ALIGN_CENTER);
			
			
			Font font7 = wb.createFont();
			XSSFCellStyle style7 = wb.createCellStyle();
			font7.setFontHeight((short) 200);
			font7.setFontName("Arial Black");
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style7.setFillForegroundColor(IndexedColors.TAN.getIndex());
			style7.setFillPattern(CellStyle.SOLID_FOREGROUND);
			style7.setFont(font7);
			style7.setWrapText(true);
			style7.setAlignment(CellStyle.ALIGN_CENTER);
			

			XSSFCellStyle style15 = wb.createCellStyle();
			Font font15 = wb.createFont();
			font15.setFontHeight((short) 200);
			font15.setFontName("Arial Black");
			font15.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font15).setColor(color_blue);
			font5.setUnderline(XSSFFont.U_SINGLE);
			style15.setFont(font15);
			style15.setWrapText(true);
			style15.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCreationHelper createHelper = wb.getCreationHelper();
			XSSFCellStyle style9 = wb.createCellStyle();
			style9.setWrapText(true);
			style9.setDataFormat(createHelper.createDataFormat().getFormat("dd/mm/yyyy hh24:mi:ss"));

			XSSFCellStyle style10 = wb.createCellStyle();
			style10.setFillBackgroundColor(IndexedColors.DARK_GREEN.getIndex());
			style10.setFillPattern(CellStyle.ALIGN_FILL);
			style10.setDataFormat(wb.createDataFormat().getFormat("0.00"));
			Font font10 = wb.createFont();
			font10.setColor(IndexedColors.WHITE.getIndex());
			style10.setFont(font10);

			XSSFCellStyle style11 = wb.createCellStyle();
			Font font11 = wb.createFont();
			font11.setColor(IndexedColors.WHITE.getIndex());
			style11.setFont(font11);

			// finished styles

			
			// sheet1
			boolean reportRecordStatus = false;
			
			resultBean = loadingUnitReportDAO.getSearchList(objBean);
				
				if (!resultBean.getRowList().isEmpty() && resultBean.getRowList().size() > 0) {
					
					XSSFSheet sheetMulti = wb.createSheet(objBean.getVoyageNo().split("-")[0]);
					sheetMulti.setZoom(4, 5);
					sheetMulti.setFitToPage(true);
					sheetMulti.createFreezePane(5, 2);

					PrintSetup pst = sheetMulti.getPrintSetup();
					
					// for main headings
					setBookingvsRateReqHeader(wb, sheetMulti, style4);

					SetBookingvsRateReqDetails(wb, sheetMulti, resultBean.getRowList());

					for (int colIndex = 0; colIndex < 26; colIndex++) {
						sheetMulti.autoSizeColumn(colIndex);
					}
					reportRecordStatus = true;
				}

			if (reportRecordStatus) {
				fileName = writeExcel(wb, exportFilesPath);
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
				resultBean.setMessage("Downloaded successfully");
				resultBean.setSuccess(reportRecordStatus);
			} else {
				resultBean.setMessage("No records found!");
				resultBean.setSuccess(reportRecordStatus);
			}
			resultBean.setFileName(fileName);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("Error in download");
			resultBean.setSuccess(false);
		} finally {

		}
		return resultBean;
	}
	

	private void SetBookingvsRateReqDetails(XSSFWorkbook wb, XSSFSheet sheet, List<LoadingUnitReportBean> rowList) {
		// TODO Auto-generated method stub
		int record = 2;
		try {
			
			for (LoadingUnitReportBean values : rowList) {
				
				int colcount = 0;

				Row row = sheet.createRow(record++);
				row.setHeight( (short)  350);
				
				Cell cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getVoyageNo());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getPol());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getPod());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getFpod());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getMlo());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getBookdtlid());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getBookingdate());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getRaterequestno());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getM20());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getM40());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getM45());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getD20());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getD40());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getD45());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getR20());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getR40());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getTeus());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getWeight());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getOfmtwenty());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getOfmforty());
				
//				cell0 = row.createCell(colcount++);
//				cell0.setCellValue(values.getOfmfortyfive());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getOfdtwenty());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getOfdforty());

//				cell0 = row.createCell(colcount++);
//				cell0.setCellValue(values.getOfdfortyfive());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getCreatedby());

				cell0 = row.createCell(colcount++);
				cell0.setCellValue(values.getRemarks());
				
				cell0 = row.createCell(colcount++);
				cell0.setCellValue("");
				
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	public void setBookingvsRateReqHeader(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style4) {
		
		try {

			Row row = sheet.createRow(0);
			
			Cell cell01 = row.createCell(0);
			cell01.setCellStyle(style4);
			cell01.setCellValue("Booking V/s Rate Request");
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 25));

			Row row1 = sheet.createRow(1);
			int colcount = 0;
			
			Cell cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("VOYAGE");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("POL");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("POD");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("FPOD");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("MLO");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("Booking Id");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("Booking Date");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("Rate Request No.");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("M20");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("M40");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("M45");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("D20");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("D40");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("D45");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("R20");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("R40");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("Tues");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("GW (Weight)");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("OF M20");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("OF M40");
			
//			cell0 = row1.createCell(colcount++);
//			cell0.setCellStyle(style4);
//			cell0.setCellValue("OF M45");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("OF D20");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("OF D40");
			
//			cell0 = row1.createCell(colcount++);
//			cell0.setCellStyle(style4);
//			cell0.setCellValue("OF D45");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("RR Created By");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("Remarks");
			
			cell0 = row1.createCell(colcount++);
			cell0.setCellStyle(style4);
			cell0.setCellValue("Status");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public LoadingUnitReportResultBean approveRR(String rrno) {
		// TODO Auto-generated method stub
		return loadingUnitReportDAO.approveRR(rrno);
	}
	
	@Override
	public LoadingUnitReportResultBean rejectRR(String rrno) {
		// TODO Auto-generated method stub
		return loadingUnitReportDAO.rejectRR(rrno);
	}
	
	@Override
	public String uploadFile(MultipartFile file) throws Exception {
		// TODO Auto-generated method stub
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}

	private String redExcelData(InputStream fileobj, String fileName, MultipartFile file) {
		// TODO Auto-generated method stub
		ArrayList<LoadingUnitReportBean> summaryList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		boolean check = true;
		LoadingUnitReportResultBean rBean = new LoadingUnitReportResultBean();
		try {
			String filePath = "";
			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			StringBuffer sb = new StringBuffer();

			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {

				Row row = sheet.getRow(rowCount);

				if (row.getCell(0) == null) {
					
					break;
					
				} else {

					LoadingUnitReportBean bean = new LoadingUnitReportBean();

					Cell voyage = row.getCell(0);
					bean.setVoyageNo(voyage.getStringCellValue().trim());
					
					Cell pol = row.getCell(1);
					bean.setPol(pol.getStringCellValue().trim());
					
					Cell pod = row.getCell(2);
					bean.setPod(pod.getStringCellValue().trim());
					
					Cell fpod = row.getCell(3);
					bean.setFpod(fpod.getStringCellValue().trim());
					
					Cell mlo = row.getCell(4);
					bean.setMlo(mlo.getStringCellValue().trim());
					
					Cell booking = row.getCell(5);
					bean.setBookdtlid(booking.getStringCellValue().trim());
					
					Cell rateReqNo = row.getCell(7); // Rate Request No Celllllllllllllllllllllllllllllllll //
					
					Cell m20 = row.getCell(8);
					bean.setM20(Integer.parseInt(ExcelUtils.getCellValueAsString(m20)));
					
					Cell m40 = row.getCell(9);
					bean.setM40(Integer.parseInt(ExcelUtils.getCellValueAsString(m40)));
					
					Cell m45 = row.getCell(10);
					bean.setM45(Integer.parseInt(ExcelUtils.getCellValueAsString(m45)));
					
					Cell d20 = row.getCell(11);
					bean.setD20(Integer.parseInt(ExcelUtils.getCellValueAsString(d20)));
					
					Cell d40 = row.getCell(12);
					bean.setD40(Integer.parseInt(ExcelUtils.getCellValueAsString(d40)));
					
					Cell d45 = row.getCell(13);
					bean.setD45(Integer.parseInt(ExcelUtils.getCellValueAsString(d45)));
					
					Cell r20 = row.getCell(14);
					bean.setR20(Integer.parseInt(ExcelUtils.getCellValueAsString(r20)));
					
					Cell r40 = row.getCell(15);
					bean.setR40(Integer.parseInt(ExcelUtils.getCellValueAsString(r20)));
					
					Cell teus = row.getCell(16);
					bean.setTeus(Integer.parseInt(ExcelUtils.getCellValueAsString(teus)));
					
					Cell weight = row.getCell(17);
					bean.setWeight(Double.parseDouble(ExcelUtils.getCellValueAsString(weight)));
					
					Cell ofm20 = row.getCell(18);
					bean.setOfmtwenty(Double.parseDouble(ExcelUtils.getCellValueAsString(ofm20)));
					
					Cell ofm40 = row.getCell(19);
					bean.setOfmforty(Double.parseDouble(ExcelUtils.getCellValueAsString(ofm40)));
					
					Cell ofd20 = row.getCell(20);
					bean.setOfdtwenty(Double.parseDouble(ExcelUtils.getCellValueAsString(ofd20)));
					
					Cell ofd40 = row.getCell(21);
					bean.setOfdforty(Double.parseDouble(ExcelUtils.getCellValueAsString(ofd40)));
					
					Cell remarks = row.getCell(23);
					bean.setRemarks(remarks.getStringCellValue().trim());
					
					Cell status = row.getCell(24);
					bean.setStatus(status.getStringCellValue().trim());
					
					
					if (rateReqNo == null) {
						
						sb.append(" row -" + (rowCount + 1) + " : Rate Request No is not available");
						sb.append("\r\n");
						continue;
						
					} else if (rateReqNo.getStringCellValue().equalsIgnoreCase("-")){

						sb.append(" row -" + (rowCount + 1) + " : Rate Request No is not available");
						sb.append("\r\n");
						continue;

					} else {
						bean.setRaterequestno(rateReqNo.getStringCellValue().trim());						
					}
					
					summaryList.add(bean);

				}
			}

			if (summaryList.size() > 0) {

				alertMsg = loadingUnitReportDAO.uploadFile(summaryList,sb);

				if (alertMsg.contains("uploaded successfully!")) {
				} else {
					alertMsg = alertMsg + sb.toString();
				}
			} else {
				alertMsg = sb.toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertMsg;

	}

	protected String GetFileExtension(String fname2) {
		// TODO Auto-generated method stub
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	
	
}