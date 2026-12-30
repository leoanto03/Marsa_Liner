package com.feedertech.mis.salesreportWithAvg;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.operations.proformacostandactualvoyagecostcomparison.ProformaBean;

@Service
public class salesRptWithAvgServiceImpl implements salesRptWithAvgService{
	
	@Autowired
	salesRptWithAvgDAO srpwithAvg;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<SelectivityBean> getVoyageService(String service) {
		// TODO Auto-generated method stub
		return srpwithAvg.getVoyageService(service);
	}

	@Override
	public List<SelectivityBean> getService() {
		// TODO Auto-generated method stub
		return srpwithAvg.getService();
	}

	@Override
	public List<SelectivityBean> getVoyage() {
		// TODO Auto-generated method stub
		return srpwithAvg.getVoyage();
	}

	@Override
	public String excessExport(String service, String voyage, String exportFilesPath, String number, String slot, String subslot, String fromDate, String toDate) {
		// TODO Auto-generated method stub
		String error = "" ;
		
		
		String Formcode = "F0008";
		String Exporttype=".xls";
		String ExportName="Avg_sales_report_";
		
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BRIGHT_GREEN.index);
			my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Consolas");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 12);
			my_style.setFont(font);
			
			XSSFCellStyle my_style2IT = workbook.createCellStyle();
			my_style2IT.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2IT.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			
			Font fontsIT = workbook.createFont();
			fontsIT.setFontName("Consolas");
			fontsIT.setFontHeight((short) 150);
			fontsIT.setColor(HSSFColor.BLACK.index);
			fontsIT.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontsIT.setItalic(true);
			fontsIT.setFontHeightInPoints((short) 11);
			my_style2IT.setFont(fontsIT);
			
			XSSFCellStyle my_style2WR = workbook.createCellStyle();
			my_style2WR.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2WR.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2WR.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2WR.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2WR.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2WR.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			my_style2WR.setWrapText(true);
			
			Font fontsWR = workbook.createFont();
			fontsWR.setFontName("Consolas");
			fontsWR.setFontHeight((short) 150);
			fontsWR.setColor(HSSFColor.BLACK.index);
			fontsWR.setFontHeightInPoints((short) 11);
			my_style2WR.setFont(fontsWR);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			Font fonts = workbook.createFont();
			fonts.setFontName("Consolas");
			fonts.setFontHeight((short) 150);
			fonts.setColor(HSSFColor.BLACK.index);
			fonts.setFontHeightInPoints((short) 11);
			my_style2.setFont(fonts);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			Font fonts1 = workbook.createFont();
			fonts1.setFontName("Consolas");
			fonts1.setFontHeight((short) 150);
			fonts1.setColor(HSSFColor.BLACK.index);
			fonts1.setFontHeightInPoints((short) 11);
			my_style4.setFont(fonts1);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style5.setFillBackgroundColor(IndexedColors.GOLD.getIndex());
			my_style5.setFillForegroundColor(HSSFColor.GOLD.index);
			my_style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font fonts2 = workbook.createFont();
			fonts2.setFontName("Consolas");
			fonts2.setFontHeight((short) 200);
			fonts2.setColor(HSSFColor.BLACK.index);
			fonts2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonts2.setFontHeightInPoints((short) 12);
			my_style5.setFont(fonts2);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();
			font6.setFontName("Consolas");
			font6.setFontHeight((short) 150);
			font6.setColor(HSSFColor.DARK_RED.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setFontHeightInPoints((short) 11);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			my_style7.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style7.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();
			font7.setFontName("Consolas");
			font7.setFontHeight((short) 150);
			font7.setColor(HSSFColor.GREEN.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font7.setFontHeightInPoints((short) 11);
			my_style7.setFont(font7);


			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Voyages with avg TEUS");

			// set main header
//			setExcelMainHeader(excelSheet, my_style, objProformaBean);

			// set header
//			setExcelHeader(excelSheet, my_style5);

			// set Data for Sheet 1
			error = setExcelRows(workbook, excelSheet, service,voyage,my_style2, my_style4, my_style6,my_style7,my_style5,slot,subslot,my_style2IT,my_style, fromDate, toDate,my_style2WR);
			
			for (int i = 0; i < 21; i++) {
				excelSheet.autoSizeColumn(i);
			}

			writeExcel(workbook, exportFilesPath,number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private String setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, String service, String voyage,
			XSSFCellStyle my_style2, XSSFCellStyle my_style4, XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style5, String slot, String subslot, XSSFCellStyle my_style2IT, XSSFCellStyle my_style, String fromDate, String toDate, XSSFCellStyle my_style2WR) {
		// TODO Auto-generated method stub
		String error = "",tempol = "";
		int record = 5,temrow = 5,tempolrow = 5;
		String [] voylist = voyage.replace("'","").split(",");
		boolean flag = false;
		try {
			
			// Sector 			
			Row rowMH1 = excelSheet.createRow((short) 0);
			rowMH1.setHeight((short) 350);
		
			Cell cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Sector");
			
			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(service.replace("'", ""));
			
			// Slot 
			rowMH1 = excelSheet.createRow((short) 1);
			rowMH1.setHeight((short) 350);
			
			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Slot");
			
			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(srpwithAvg.getShortName(slot));
			
			//Sub Slot
			rowMH1 = excelSheet.createRow((short) 2);
			rowMH1.setHeight((short) 350);
			
			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Sub Slot");
			
			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(srpwithAvg.getShortName(subslot));
			
			//Rotation
			rowMH1 = excelSheet.createRow((short) 3);
			rowMH1.setHeight((short) 350);
			
			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Rotation");
			
			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue(srpwithAvg.getSectorRotation(service));
			
			cellMH1 = rowMH1.createCell((short) 2);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			
			cellMH1 = rowMH1.createCell((short) 3);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			
			cellMH1 = rowMH1.createCell((short) 4);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			
			cellMH1 = rowMH1.createCell((short) 5);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			
			cellMH1 = rowMH1.createCell((short) 6);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			
			cellMH1 = rowMH1.createCell((short) 7);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			
			cellMH1 = rowMH1.createCell((short) 8);
			cellMH1.setCellStyle(my_style2WR);
			cellMH1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(3,3,1,8));
			
			// Vessel Allocation Details
			rowMH1 = excelSheet.createRow((short) record++);
			rowMH1.setHeight((short) 350);
			
			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("BSA");
			
			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("TEU");
			
			cellMH1 = rowMH1.createCell((short) 2);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("WGT");
			
			List<Map<String, Object>> vesselAlloc = srpwithAvg.getVesselAllocation(service,voyage,slot);
			
			for(Map rowAlloc : vesselAlloc) {
				
			rowMH1 = excelSheet.createRow((short) record++);
			rowMH1.setHeight((short) 350);
			
			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(rowAlloc.get("vessel").toString());
			
			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(Integer.parseInt(rowAlloc.get("teus").toString()));
			
			cellMH1 = rowMH1.createCell((short) 2);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(Integer.parseInt(rowAlloc.get("weight").toString()));
			
			}
			

			record = record + 2;
			
			Row rowH1 = excelSheet.createRow((short) record++);
			rowH1.setHeight((short) 350);
			
			Row rowH2 = excelSheet.createRow((short) record++);
			rowH2.setHeight((short) 350);
			
			Cell cell1 = rowH1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("POL");
			
			cell1 = rowH2.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,0,0));
			temrow = record-2;
			
			cell1 = rowH1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("POD");
			
			cell1 = rowH2.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("");
			excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,1,1));
			
			
			List<Map<String, Object>> rowslist = srpwithAvg.excessExport(service,voyage,slot,subslot,fromDate,toDate);
			tempolrow = record;
			
			//////////////<<<<<<<<< SHEET 1 - with AVG >>>>>>>>>>>////////////////
			
			for (Map objProformaBean : rowslist) {
				
				int teusavg = 0, wgtavg = 0;
				Double totteus = 0.0, totwgt = 0.0, totwgtperteu = 0.0;

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);
				
				String [] portsplit = objProformaBean.get("port").toString().split("~");
				
				if(!tempol.isEmpty() && !tempol.equalsIgnoreCase(portsplit[0])) {
					if(!flag) {
					excelSheet.addMergedRegion(new CellRangeAddress(tempolrow, record-2,0,0));
					tempolrow = record;
					flag = true;
					} else {
						excelSheet.addMergedRegion(new CellRangeAddress(tempolrow-1, record-2,0,0));
						tempolrow = record;
					}
				}

				cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2IT);
				cell1.setCellValue(portsplit[0]);
				tempol = portsplit[0];

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2IT);
				cell1.setCellValue(portsplit[1]);
				
				int colcount = 2;
				
				for(int i=0;i<voylist.length;i++) {
					
					cell1 = rowH1.createCell((short) colcount);
					cell1.setCellStyle(my_style);
					cell1.setCellValue(voylist[i].toString());
					
					cell1 = rowH1.createCell((short) colcount+1);
					cell1.setCellStyle(my_style);
					cell1.setCellValue("");
					
					cell1 = rowH1.createCell((short) colcount+2);
					cell1.setCellStyle(my_style);
					cell1.setCellValue("");
					excelSheet.addMergedRegion(new CellRangeAddress(temrow, temrow,colcount,colcount+2));
					
					cell1 = rowH2.createCell((short) colcount);
					cell1.setCellStyle(my_style);
					cell1.setCellValue("TEUS");

					cell1 = row1.createCell((short) colcount++);
					cell1.setCellStyle(my_style4);
					if(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus") == null) {
						cell1.setCellValue(0);
						totteus = totteus + 0;
					}else {
					cell1.setCellValue(Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus").toString()));
					totteus = totteus + Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus").toString());
					teusavg++;
					}
					
					cell1 = rowH2.createCell((short) colcount);
					cell1.setCellStyle(my_style);
					cell1.setCellValue("WGT");

					cell1 = row1.createCell((short) colcount++);
					cell1.setCellStyle(my_style4);
					if(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_weight") == null) {
						cell1.setCellValue(0);
						totwgt = totwgt + 0;
					}else {
					cell1.setCellValue(Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_weight").toString()));
					totwgt = totwgt + Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_weight").toString());
					wgtavg++;
					}
					
					cell1 = rowH2.createCell((short) colcount);
					cell1.setCellStyle(my_style);
					cell1.setCellValue("WGT Per TEU");
					
					cell1 = row1.createCell((short) colcount++);
					cell1.setCellStyle(my_style4);
					if(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus") == null || Integer.parseInt(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus").toString()) == 0) {
						cell1.setCellValue(0);
						totwgtperteu = totwgtperteu + 0;
					}else {
					cell1.setCellValue(Math.round((Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_weight").toString())) / (Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus").toString()))));
					totwgtperteu = totwgtperteu + ((Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_weight").toString())) / (Double.parseDouble(objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_")+"_teus").toString())));
					}
					
				}
				
				cell1 = rowH1.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("AVERAGE");
				
				cell1 = rowH1.createCell((short) colcount+1);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("");
				
				cell1 = rowH1.createCell((short) colcount+2);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("");
				excelSheet.addMergedRegion(new CellRangeAddress(temrow, temrow,colcount,colcount+2));
				
				cell1 = rowH2.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("TEUS");

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				if(totteus > 0) {
				cell1.setCellValue(Math.round((totteus/teusavg)));
				} else {
					cell1.setCellValue(0);
				}
				
				cell1 = rowH2.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("WGT");

				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				if(totwgt > 0) {
				cell1.setCellValue(Math.round((totwgt/wgtavg)));
				} else {
					cell1.setCellValue(0);
				}
				
				cell1 = rowH2.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("WGT Per TEU");
				
				cell1 = row1.createCell(colcount++);
				cell1.setCellStyle(my_style4);
				if(totteus > 0) {
				cell1.setCellValue(Math.round(totwgt/totteus));
				} else {
					cell1.setCellValue(0);
				}

			}
			
			excelSheet.addMergedRegion(new CellRangeAddress(tempolrow-1, record-1,0,0));
			
        //////////////<<<<<<<<< SHEET 2 - without AVG >>>>>>>>>>>////////////////
			
			// Create a blank sheet
			XSSFSheet excelSheet1 = workbook.createSheet("TEUS and Weights");
			
			tempol = "";
            record = 10;
            temrow = 10;
			flag = false;
            
			// Sector
			rowMH1 = excelSheet1.createRow((short) 2);
			rowMH1.setHeight((short) 350);

			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Sector");

			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(service.replace("'", ""));

			// Slot
			rowMH1 = excelSheet1.createRow((short) 3);
			rowMH1.setHeight((short) 350);

			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Slot");

			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(srpwithAvg.getShortName(slot));

			// Sub Slot
			rowMH1 = excelSheet1.createRow((short) 4);
			rowMH1.setHeight((short) 350);

			cellMH1 = rowMH1.createCell((short) 0);
			cellMH1.setCellStyle(my_style5);
			cellMH1.setCellValue("Sub Slot");

			cellMH1 = rowMH1.createCell((short) 1);
			cellMH1.setCellStyle(my_style2);
			cellMH1.setCellValue(srpwithAvg.getShortName(subslot));
            
            rowH1 = excelSheet1.createRow((short) 8);
			rowH1.setHeight((short) 350);
			
			rowH2 = excelSheet1.createRow((short) 9);
			rowH2.setHeight((short) 350);
			
			cell1 = rowH1.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("POL");
			
			cell1 = rowH2.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("");
			excelSheet1.addMergedRegion(new CellRangeAddress(8,9,0,0));
			
			cell1 = rowH1.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("POD");
			
			cell1 = rowH2.createCell((short) 1);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("");
			excelSheet1.addMergedRegion(new CellRangeAddress(8,9,1,1));
			

            temrow = record;
			
		for (Map objProformaBean : rowslist) {

			Row row1 = excelSheet1.createRow((short) record++);
			row1.setHeight((short) 350);

			String[] portsplit = objProformaBean.get("port").toString().split("~");

			if (!tempol.isEmpty() && !tempol.equalsIgnoreCase(portsplit[0])) {
				if (!flag) {
					excelSheet1.addMergedRegion(new CellRangeAddress(temrow, record - 2, 0, 0));
					temrow = record;
					flag = true;
				} else {
					excelSheet1.addMergedRegion(new CellRangeAddress(temrow - 1, record - 2, 0, 0));
					temrow = record;
				}
			}

			cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style2IT);
			cell1.setCellValue(portsplit[0]);
			tempol = portsplit[0];

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style2IT);
			cell1.setCellValue(portsplit[1]);

			int colcount = 2;

			for (int i = 0; i < voylist.length; i++) {

				cell1 = rowH1.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue(voylist[i].toString());

				cell1 = rowH1.createCell((short) colcount + 1);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("");
				excelSheet1.addMergedRegion(new CellRangeAddress(8, 8, colcount, colcount + 1));

				cell1 = rowH2.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("TEUS");

				cell1 = row1.createCell((short) colcount++);
				cell1.setCellStyle(my_style4);
				if (objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_") + "_teus") == null) {
					cell1.setCellValue(0);
				} else {
					cell1.setCellValue(Double.parseDouble(
							objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_") + "_teus").toString()));
				}

				cell1 = rowH2.createCell((short) colcount);
				cell1.setCellStyle(my_style);
				cell1.setCellValue("WGT");

				cell1 = row1.createCell((short) colcount++);
				cell1.setCellStyle(my_style4);
				if (objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_") + "_weight") == null) {
					cell1.setCellValue(0);
				} else {
					cell1.setCellValue(Double.parseDouble(
							objProformaBean.get(voylist[i].toLowerCase().replace("-", "_").replace(" ", "_") + "_weight").toString()));
				}

			}

		}
			
		excelSheet1.addMergedRegion(new CellRangeAddress(temrow-1, record-1,0,0));
			
			
		} catch (Exception e) {
			e.printStackTrace();
			error = e.toString();
		}
		return error;
	}

	private void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
		// TODO Auto-generated method stub
		String l_str_file_out = filePath + "/Avg_sales_report_" + number + ".xlsx";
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
	
	

}
