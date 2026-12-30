package com.feedertech.operation.report.longTermScheduleReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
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
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Service
public class LongTermScheduleReportServiceImpl implements LongTermScheduleReportService{

	// Export button downloads these; mail writes its own per-user copy so it never picks up someone else's export
	private static final String DEFAULT_LTS_FILE = "LongTermScheduleReport.xlsx";
	private static final String DEFAULT_VP_FILE = "VesselPositionReport.xlsx";

	@Autowired
	LongTermScheduleReportDAO ObjLongTermScheduleReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<LongTermScheduleReportBean> getList(LongTermScheduleReportBean list) throws CustomException {
		// TODO Auto-generated method stub
		return ObjLongTermScheduleReportDAO.getList(list);
	}
	
	@Override
	public List<LongTermScheduleReportBean> searchportDtl(LongTermScheduleReportBean objVesselReportBean) throws Exception {
		
		return ObjLongTermScheduleReportDAO.searchportDtl(objVesselReportBean);
	}



	@Override
	public LongTermScheduleReportResultBean exportExcel(String exportPath,LongTermScheduleReportBean objVesselReportBean) {
		return exportExcel(exportPath, objVesselReportBean, DEFAULT_LTS_FILE);
	}

	LongTermScheduleReportResultBean exportExcel(String exportPath,LongTermScheduleReportBean objVesselReportBean, String fileName) {
		LongTermScheduleReportResultBean res = new LongTermScheduleReportResultBean();
		res.setSuccess(false);
		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		boolean check=false;
		
		
		String Formcode = "F3662";
		String Exporttype=".xlsx";
		String ExportName="LongTermScheduleReport";
		
		try{
			
			
			LongTermScheduleReportBean beanNew = new LongTermScheduleReportBean();
			beanNew.setSector(objVesselReportBean.getSector());
			beanNew.setFromDate(objVesselReportBean.getFromDate());
			beanNew.setToDate(objVesselReportBean.getToDate());

	        String path=ConfigurationProps.exportFilesPath;
	        
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
			Font fontBlue = workbook.createFont();
			fontBlue.setFontHeight((short) 200);
			fontBlue.setFontName("Calibri");
			fontBlue.setColor(HSSFColor.BLUE.index);
			fontBlue.setFontHeightInPoints((short) 11);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);

			
			XSSFCellStyle my_styleYellow = workbook.createCellStyle();
			my_styleYellow.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellow.setAlignment(my_styleYellow.ALIGN_LEFT);		
			HSSFWorkbook hwbYellow = new HSSFWorkbook();
			HSSFPalette paletteYellow = hwbYellow.getCustomPalette();
			HSSFColor myColorYellow = paletteYellow.findSimilarColor(255, 255, 0);
			short palIndexYellow = myColorYellow.getIndex();
			my_styleYellow.setFillForegroundColor(palIndexYellow);		
			my_styleYellow.setFillPattern(my_styleYellow.SOLID_FOREGROUND);

			XSSFCellStyle my_styleYellowBlue = workbook.createCellStyle();
			my_styleYellowBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellowBlue.setAlignment(my_styleYellowBlue.ALIGN_LEFT);		
			my_styleYellowBlue.setFillForegroundColor(palIndexYellow);		
			my_styleYellowBlue.setFillPattern(my_styleYellowBlue.SOLID_FOREGROUND);
			my_styleYellowBlue.setFont(fontBlue);
			
			XSSFCellStyle my_styleBlue = workbook.createCellStyle();
			my_styleBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleBlue.setAlignment(my_styleBlue.ALIGN_LEFT);		
			HSSFWorkbook hwbBlue = new HSSFWorkbook();
			HSSFPalette paletteBlue = hwbBlue.getCustomPalette();
			HSSFColor myColorBlue = paletteBlue.findSimilarColor(0, 128, 255);
			short palIndexBlue = myColorBlue.getIndex();
			my_styleBlue.setFillForegroundColor(palIndexBlue);		
			my_styleBlue.setFillPattern(my_styleBlue.SOLID_FOREGROUND);
			
			XSSFCellStyle my_styleFontBlue = workbook.createCellStyle();
			my_styleFontBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleFontBlue.setAlignment(my_styleFontBlue.ALIGN_LEFT);		
			my_styleFontBlue.setFillForegroundColor(palIndexYellow);		
			my_styleFontBlue.setFillPattern(my_styleFontBlue.SOLID_FOREGROUND);
			my_styleFontBlue.setFont(fontBlue);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnLftBlue = workbook.createCellStyle();
			styAlgnLftBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setAlignment(styAlgnLftBlue.ALIGN_LEFT);
			styAlgnLftBlue.setFont(fontBlue);

			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			String sectorsss[] = objVesselReportBean.getSector().split(",");
			
			for (String sec : sectorsss) {
				String sector = sec.replaceAll("'", "");
				objVesselReportBean.setSector(sector);
			List<Map<String, Object>> row = ObjLongTermScheduleReportDAO.longTermScheduleRpt(objVesselReportBean);
			if(row!=null&&!row.isEmpty()){
			XSSFSheet excelSheet1 = workbook.createSheet(sector);
			int gstHeaderSize=10;			
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			
			int h=0;
			for (Map<String, Object> map : row) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    h++;
                }
                break;
            }
			h = h+1;
			
			setExcelMainHeader1(excelSheet1, my_style,h,"Long Term Schedule Report");

			setExcelHeader1(excelSheet1, my_style, beanNew,sector);
			
			setExcelHeader2(excelSheet1, my_style13, beanNew, row);
			setListValues(excelSheet1, styAlgnLft,styAlgnLftBlue,my_styleYellow,my_styleYellowBlue,my_styleBlue,my_styleFontBlue,my_style11,my_style12,styAlgnRht, row,my_style_sub,subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1,beanNew);
			check=true;
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			}
			}
			if(check){
		 System.out.println("path"+path);
			String sFileUrl = writeExcel1(workbook, path, fileName);
			res.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			}else{
			res.setSuccess(false);
			res.setMessage("No Records Found");
		}
			}catch(Exception e){
				e.printStackTrace();
				res.setSuccess(false);
			}
			return res;
		}
	

	
	private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style,Integer size,String header) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, size));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	}
	

	private void setExcelHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style1, LongTermScheduleReportBean reportHeader,String sector) {
		try {
			Row row = excelSheet.createRow((short) 5);
			row.setHeight((short) 350);
			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}
			int j=0;
			int week=0;
			int date=0;
                    Cell cell = row.createCell(0);
					cell.setCellStyle(my_style1);
					cell.setCellValue("Sector");
					excelSheet.autoSizeColumn(0);	
                    Cell cell1 = row.createCell(1);
                    cell1.setCellStyle(my_style1);
                    cell1.setCellValue(sector.toUpperCase());
					excelSheet.autoSizeColumn(1);
					

                    Cell cell2 = row.createCell(3);
                    cell2.setCellStyle(my_style1);
                    cell2.setCellValue("From Date : ");
					excelSheet.autoSizeColumn(3);
                    Cell cell3 = row.createCell(4);
                    cell3.setCellStyle(my_style1);
                    cell3.setCellValue(reportHeader.getFromDate());
					excelSheet.autoSizeColumn(4);

                    Cell cell4 = row.createCell(6);
                    cell4.setCellStyle(my_style1);
                    cell4.setCellValue("To Date : ");
					excelSheet.autoSizeColumn(6);
                    Cell cell5 = row.createCell(7);
                    cell5.setCellStyle(my_style1);
                    cell5.setCellValue(reportHeader.getToDate());
					excelSheet.autoSizeColumn(7);
					
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeader2(XSSFSheet excelSheet, XSSFCellStyle my_style1, LongTermScheduleReportBean innerBean,
			List<Map<String, Object>>  reportHeader) {
		try {
			Row row = excelSheet.createRow((short) 7);
			Row rowVslOper = excelSheet.createRow((short) 8);
			row.setHeight((short) 350);
			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}
			int j=0;
			int week=0;
			int date=0;
			for (Map<String, Object> map : reportHeader) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                	String header = entry.getKey().toUpperCase();
                	if (header.contains("000")) {
                		header = header.replace("000", ".");
                	}
                	if (header.contains("111")) {
                		header = header.replace("111", "1");
                	}
                	if (header.contains("222")) {
                		header = header.replace("222", "-");
                	}
                	if (header.contains("333")) {
                		header = header.replace("333", "(");
                	}
                	if (header.contains("444")) {
                		header = header.replace("444", ")");
                	}
                	if (header.contains("999")) {
                		header = header.replace("999", " ");
                	}
                    Cell cell = row.createCell(j);
					cell.setCellStyle(my_style1);
					cell.setCellValue(header);
					excelSheet.autoSizeColumn(j);
					
					if (j > 1) {
						Cell cellvslOper = rowVslOper.createCell(j);
						cellvslOper.setCellStyle(my_style1);
						cellvslOper.setCellValue(ObjLongTermScheduleReportDAO.getVesselOperator(innerBean, header));
					} else {
            			Cell cellvslOper = rowVslOper.createCell(j);
            			cellvslOper.setCellStyle(my_style1);
            			cellvslOper.setCellValue("Vessel Operator");
					}
                    j++;
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                	if (date <= 1) {
                		if (entry.getKey().toUpperCase().equalsIgnoreCase("DD")) {
                			Cell cell = row.createCell(j);
                			cell.setCellStyle(my_style1);
                			cell.setCellValue(entry.getKey().toUpperCase());
                			
                			Cell cellvslOper = rowVslOper.createCell(j);
                			cellvslOper.setCellStyle(my_style1);
                			cellvslOper.setCellValue("Vessel Operator");
                			excelSheet.autoSizeColumn(j);
                			j++;
                			date++;
                    	}
                	}
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                	if (week == 0) {
                		if (entry.getKey().toUpperCase().equalsIgnoreCase("WEEK_NO")) {
                			Cell cell = row.createCell(j);
                			cell.setCellStyle(my_style1);
                			cell.setCellValue(entry.getKey().toUpperCase());

                			Cell cellvslOper = rowVslOper.createCell(j);
                			cellvslOper.setCellStyle(my_style1);
                			cellvslOper.setCellValue("Vessel Operator");
                			excelSheet.autoSizeColumn(j);
                			j++;
                		week++;
                    	}
                	}
                }
                break;
            }
			excelSheet.addMergedRegion(new CellRangeAddress(8, 8, 0, 1));
			excelSheet.addMergedRegion(new CellRangeAddress(8, 8, j-2, j-1));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setListValues(XSSFSheet excelSheet, XSSFCellStyle alignLeft,XSSFCellStyle alignLeftBlue,XSSFCellStyle my_styleYellow,XSSFCellStyle my_styleYellowBlue,XSSFCellStyle my_styleBlue,XSSFCellStyle my_styleFontBlue, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
List<Map<String, Object>> reportHeader,XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1,LongTermScheduleReportBean freightManifestBean) {
		
	try {
		int record = 9;
		String pod = "";
		int j = 0;
		HashMap<String,String> tmpMap = new HashMap();
		HashMap<String,String> finalMap = new HashMap();
		Map<String, Object> mapfin = new HashMap<>(); 
		for (Map<String, Object> map : reportHeader) {
			mapfin = map;
			Row row = excelSheet.createRow((short) record);
			j = 0;
			boolean color1 = false;
			boolean color2 = false;
			int week = 0;
			int date = 0;
			for (Map.Entry<String, Object> entry : map.entrySet()) {
				if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
					Cell cell = row.createCell(j);
					if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
						if(entry.getValue().toString().contains("zzz999")){
							cell.setCellStyle(my_styleYellowBlue);
						}else{
							cell.setCellStyle(my_styleYellow);							
						}
					} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
						if(entry.getValue().toString().contains("zzz999")){
							cell.setCellStyle(my_styleFontBlue);
						}else{
							cell.setCellStyle(my_styleBlue);							
						}
					} else {
						if(entry.getValue().toString().contains("zzz999")){
							cell.setCellStyle(alignLeftBlue);
						}else{
							cell.setCellStyle(alignLeft);							
						}
					}
					cell.setCellValue(entry.getValue().toString().replace("zzz999", ""));
					if(CommonExcelUtils.isNumeric(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Double.parseDouble(tmpMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()) )+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}else if(CommonExcelUtils.isInteger(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Integer.parseInt(tmpMap.get(entry.getKey()).toString() ) + Integer.parseInt(entry.getValue().toString()))+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}
					excelSheet.autoSizeColumn(j);
					j++;

				} else {
					Cell cell = row.createCell(j);
					if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
						cell.setCellStyle(my_style11);
					} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
						cell.setCellStyle(my_style12);
					} else {
						cell.setCellStyle(alignLeft);
					}
					cell.setCellValue("-");
					excelSheet.autoSizeColumn(j);
					j++;
				}
			}
			
			for (Map.Entry<String, Object> entry : map.entrySet()) {
				if (date <= 1 && entry.getKey().toString().toUpperCase().equalsIgnoreCase("DD")) {
				if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
					Cell cell = row.createCell(j);
					if (color1) {
						cell.setCellStyle(my_style11);
					} else if (color2) {
						cell.setCellStyle(my_style12);
					} else {
						cell.setCellStyle(alignLeft);
					}
					cell.setCellValue(entry.getValue().toString());
					if(CommonExcelUtils.isNumeric(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Double.parseDouble(tmpMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()) )+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}else if(CommonExcelUtils.isInteger(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Integer.parseInt(tmpMap.get(entry.getKey()).toString() ) + Integer.parseInt(entry.getValue().toString()))+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}
					excelSheet.autoSizeColumn(j);
					j++;

				} else {
					Cell cell = row.createCell(j);
					if (color1) {
						cell.setCellStyle(my_style11);
					} else if (color2) {
						cell.setCellStyle(my_style12);
					} else {
						cell.setCellStyle(alignLeft);
					}
					cell.setCellValue("-");
					excelSheet.autoSizeColumn(j);
					j++;
				}
				date++;
			}
			}

			for (Map.Entry<String, Object> entry : map.entrySet()) {
				if (week == 0 && entry.getKey().toString().toUpperCase().equalsIgnoreCase("WEEK_NO")) {
				if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
					Cell cell = row.createCell(j);
					if (color1) {
						cell.setCellStyle(my_style11);
					} else if (color2) {
						cell.setCellStyle(my_style12);
					} else {
						cell.setCellStyle(alignLeft);
					}
					cell.setCellValue(entry.getValue().toString());
					if(CommonExcelUtils.isNumeric(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Double.parseDouble(tmpMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()) )+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}else if(CommonExcelUtils.isInteger(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Integer.parseInt(tmpMap.get(entry.getKey()).toString() ) + Integer.parseInt(entry.getValue().toString()))+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}
					excelSheet.autoSizeColumn(j);
					j++;

				} else {
					Cell cell = row.createCell(j);
					if (color1) {
						cell.setCellStyle(my_style11);
					} else if (color2) {
						cell.setCellStyle(my_style12);
					} else {
						cell.setCellStyle(alignLeft);
					}
					cell.setCellValue("-");
					excelSheet.autoSizeColumn(j);
					j++;
				}
				week++;
			}
			}
			
			
			record = record + 1;
		}
		
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}
	


	private void setHorizListValues(XSSFSheet excelSheet, LongTermScheduleReportBean objVesselReportBean, XSSFCellStyle alignLeft,XSSFCellStyle alignLeftBlue,XSSFCellStyle my_styleYellow,XSSFCellStyle my_styleYellowBlue,XSSFCellStyle my_styleBlue,XSSFCellStyle my_styleFontBlue, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
			XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style1,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1,LongTermScheduleReportBean freightManifestBean) {

	try {
		// Parse the timestamp string into a Date object
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        
		// Format the date using SimpleDateFormat
        SimpleDateFormat outputFormat = new SimpleDateFormat("EEE dd/MM/yyyy");

		int record = 8;
		String pod = "";
		int j = 0;
		HashMap<String,String> tmpMap = new HashMap();
		HashMap<String,String> finalMap = new HashMap();
		Map<String, Object> mapfin = new HashMap<>();
		List<String> voyageWiseBean = ObjLongTermScheduleReportDAO.longTermScheduleRptHorizVoyDtl(objVesselReportBean);
		for (String voyageNo : voyageWiseBean) {

			List<Map<String, Object>> voyageETABean = ObjLongTermScheduleReportDAO.longTermScheduleRptHorizVoyETADtl(objVesselReportBean, voyageNo);

			for (int i = 0; i <= 4; i++) {
				Row row = excelSheet.createRow((short) record);
				j = 0;
				for (Map<String, Object> map : voyageETABean) {
					if (i == 0) {
						String portNameCode = "";
						XSSFCellStyle cellStyleLeg = null;
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							Cell cell = row.createCell(j);
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
				                	String header = entry.getValue().toString();
										cell = row.createCell(j);
										cell.setCellStyle(my_style1);
										cell.setCellValue(header);
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("portcode")) {
								if (j != 0) {
									portNameCode = entry.getValue().toString();
								}
							} else if (entry.getKey().equalsIgnoreCase("port")) {
								if (j != 0) {
									portNameCode = entry.getValue().toString() + " ("+portNameCode;
								}
							} else if (entry.getKey().equalsIgnoreCase("legStatus")) {
								if (j != 0) {
									if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
									if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
										if(entry.getValue().toString().contains("zzz999")){
											cellStyleLeg = my_styleYellowBlue;
										}else{
											cellStyleLeg = my_styleYellow;							
										}
									} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
										if(entry.getValue().toString().contains("zzz999")){
											cellStyleLeg = my_styleFontBlue;
										}else{
											cellStyleLeg = my_styleBlue;							
										}
									} else {
										if(entry.getValue().toString().contains("zzz999")){
											cellStyleLeg = my_style1;
										}else{
											cellStyleLeg = my_style1;							
										}
									}
									} else {
										if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
											cellStyleLeg = my_styleYellow;
										} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
											cellStyleLeg = my_styleBlue;
										} else {
											cellStyleLeg = my_style1;
										}
									}
								}
							} else if (entry.getKey().equalsIgnoreCase("leg_dec")) {
								if (j != 0) {
									cell = row.createCell(j);
									if (entry.getValue() != null && !entry.getValue().toString().isEmpty() && !entry.getValue().toString().equals("0")) {
										cell.setCellStyle(cellStyleLeg);
										cell.setCellValue(portNameCode + " - " +entry.getValue().toString()+ ")");
										excelSheet.autoSizeColumn(j);
										j++;	
									} else {
										cell.setCellStyle(cellStyleLeg);
										cell.setCellValue(portNameCode + ")");
										excelSheet.autoSizeColumn(j);
										j++;	
									}	
								}
							}
						}
					} else if (i == 1) {
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
										Cell cell = row.createCell(j);
										cell.setCellStyle(my_style11);
										cell.setCellValue("ETA");
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("eta")) {
								if (j != 0) {
							        Date date = inputFormat.parse(entry.getValue().toString());
						            String formattedDate = outputFormat.format(date);
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style2);
									cell.setCellValue(formattedDate);
									excelSheet.autoSizeColumn(j);
									j++;	
								}
							}
						}
					} else if (i == 2) {
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
										Cell cell = row.createCell(j);
										cell.setCellStyle(my_style11);
										cell.setCellValue("ETB");
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("etb")) {
								if (j != 0) {
							        Date date = inputFormat.parse(entry.getValue().toString());
						            String formattedDate = outputFormat.format(date);
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style2);
									cell.setCellValue(formattedDate);
									excelSheet.autoSizeColumn(j);
									j++;	
								}
							}
						}
					} else if (i == 3) {
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
										Cell cell = row.createCell(j);
										cell.setCellStyle(my_style11);
										cell.setCellValue("ETD");
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("etd")) {
								if (j != 0) {
							        Date date = inputFormat.parse(entry.getValue().toString());
						            String formattedDate = outputFormat.format(date);
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style2);
									cell.setCellValue(formattedDate);
									excelSheet.autoSizeColumn(j);
									j++;	
								}
							}
						}
					}
				}
				record = record + 1;
			}
	}
		
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}
	
	private void setHorizListConsValues(XSSFSheet excelSheet, LongTermScheduleReportBean objVesselReportBean, XSSFCellStyle alignLeft,XSSFCellStyle alignLeftBlue,XSSFCellStyle my_styleYellow,XSSFCellStyle my_styleYellowBlue,XSSFCellStyle my_styleBlue,XSSFCellStyle my_styleFontBlue, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
			XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style1,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1,LongTermScheduleReportBean freightManifestBean, List<String> availableSectors) {

	try {
		// Parse the timestamp string into a Date object
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        
		// Format the date using SimpleDateFormat
        SimpleDateFormat outputFormat = new SimpleDateFormat("EEE dd/MM/yyyy");

		int record = 8;
		String pod = "";
		int j = 0;
		HashMap<String,String> tmpMap = new HashMap();
		HashMap<String,String> finalMap = new HashMap();
		Map<String, Object> mapfin = new HashMap<>();
		for (String sec : availableSectors) {
			objVesselReportBean.setSector(sec);
			int index = availableSectors.indexOf(sec);
		List<String> voyageWiseBean = ObjLongTermScheduleReportDAO.longTermScheduleRptHorizVoyDtl(objVesselReportBean);
		for (String voyageNo : voyageWiseBean) {

			List<Map<String, Object>> voyageETABean = ObjLongTermScheduleReportDAO.longTermScheduleRptHorizVoyETADtl(objVesselReportBean, voyageNo);

			for (int i = 0; i <= 4; i++) {
				Row row = excelSheet.createRow((short) record);
				j = 0;
				for (Map<String, Object> map : voyageETABean) {
					if (i == 0) {
						String portNameCode = "";
						XSSFCellStyle cellStyleLeg = null;
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							Cell cell = row.createCell(j);
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
				                	String header = entry.getValue().toString();
										cell = row.createCell(j);
										cell.setCellStyle(my_style1);
										cell.setCellValue(header + " - " + sec);
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("portcode")) {
								if (j != 0) {
									portNameCode = entry.getValue().toString();
								}
							} else if (entry.getKey().equalsIgnoreCase("port")) {
								if (j != 0) {
									portNameCode = entry.getValue().toString() + " ("+portNameCode;
								}
							} else if (entry.getKey().equalsIgnoreCase("legStatus")) {
								if (j != 0) {
									if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
									if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
										if(entry.getValue().toString().contains("zzz999")){
											cellStyleLeg = my_styleYellowBlue;
										}else{
											cellStyleLeg = my_styleYellow;							
										}
									} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
										if(entry.getValue().toString().contains("zzz999")){
											cellStyleLeg = my_styleFontBlue;
										}else{
											cellStyleLeg = my_styleBlue;							
										}
									} else {
										if(entry.getValue().toString().contains("zzz999")){
											cellStyleLeg = my_style1;
										}else{
											cellStyleLeg = my_style1;							
										}
									}
									} else {
										if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
											cellStyleLeg = my_style11;
										} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
											cellStyleLeg = my_style12;
										} else {
											cellStyleLeg = my_style1;
										}
									}
								}
							} else if (entry.getKey().equalsIgnoreCase("leg_dec")) {
								if (j != 0) {
									cell = row.createCell(j);
									if (entry.getValue() != null && !entry.getValue().toString().isEmpty() && !entry.getValue().toString().equals("0")) {
										cell.setCellStyle(cellStyleLeg);
										cell.setCellValue(portNameCode + " - " +entry.getValue().toString()+ ")");
										excelSheet.autoSizeColumn(j);
										j++;	
									} else {
										cell.setCellStyle(cellStyleLeg);
										cell.setCellValue(portNameCode + ")");
										excelSheet.autoSizeColumn(j);
										j++;	
									}	
								}
							}
						}
					} else if (i == 1) {
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
										Cell cell = row.createCell(j);
										cell.setCellStyle(my_style11);
										cell.setCellValue("ETA");
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("eta")) {
								if (j != 0) {
							        Date date = inputFormat.parse(entry.getValue().toString());
						            String formattedDate = outputFormat.format(date);
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style2);
									cell.setCellValue(formattedDate);
									excelSheet.autoSizeColumn(j);
									j++;	
								}
							}
						}
					} else if (i == 2) {
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
										Cell cell = row.createCell(j);
										cell.setCellStyle(my_style11);
										cell.setCellValue("ETB");
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("etb")) {
								if (j != 0) {
							        Date date = inputFormat.parse(entry.getValue().toString());
						            String formattedDate = outputFormat.format(date);
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style2);
									cell.setCellValue(formattedDate);
									excelSheet.autoSizeColumn(j);
									j++;	
								}
							}
						}
					} else if (i == 3) {
						for (Map.Entry<String, Object> entry : map.entrySet()) {
							if (entry.getKey().equalsIgnoreCase("voyage")) {
								if (j == 0) {
										Cell cell = row.createCell(j);
										cell.setCellStyle(my_style11);
										cell.setCellValue("ETD");
										excelSheet.autoSizeColumn(j);
										j++;	
								}
							} else if (entry.getKey().equalsIgnoreCase("etd")) {
								if (j != 0) {
							        Date date = inputFormat.parse(entry.getValue().toString());
						            String formattedDate = outputFormat.format(date);
									Cell cell = row.createCell(j);
									cell.setCellStyle(my_style2);
									cell.setCellValue(formattedDate);
									excelSheet.autoSizeColumn(j);
									j++;	
								}
							}
						}
					}
				}
				record = record + 1;
			}
	}
		
	}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}
	
	private String writeExcel1(XSSFWorkbook myWorkBook, String path,String fileName) {

        Date currentDate = new Date();
        
    	String sOutFile = path +"/"+ fileName;
		//String sOutFile = path + "Query.xls";
		
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url =sOutFile;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
				System.out.println(new Date());
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		System.out.println(url);
		return url;
	}

	@Override
	public void excellExport(LongTermScheduleReportResultBean objVesselReportResultBean , LongTermScheduleReportBean objVesselReportBean,
			String pdfFile) {
		
		String Formcode = "F3662";
		String Exporttype=".xls";
		String ExportName="VesselReport";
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
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("LONG TERM SCHEDULE REPORT");

			// set main header
			setExcelMainHeader(excelSheet, my_style, objVesselReportBean, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, objVesselReportResultBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			

		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, LongTermScheduleReportResultBean objVesselReportResultBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		try {

			for (LongTermScheduleReportBean objVesselReportBean : objVesselReportResultBean.getSearchList()) {

				

				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(
				createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
				
				DateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

				
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVoyage_id());


				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel());


				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTo_port());
				
		
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getPort_sequence());
				
				
				Date today = dt1.parse(objVesselReportBean.getVessel_arrived_harbour());
				Cell dateCell = row1.createCell((short) 4);
				dateCell.setCellStyle(dateCellStyle2);
				dateCell.setCellValue(today);
				
		
				Date today1 = dt1.parse(objVesselReportBean.getVessel_pilot_station());
				Cell dateCell1 = row1.createCell((short) 5);
				dateCell1.setCellStyle(dateCellStyle2);
				dateCell1.setCellValue(today1);
				
		
				Date today2 = dt1.parse(objVesselReportBean.getAnchored());
				Cell dateCell2 = row1.createCell((short) 6);
				dateCell2.setCellStyle(dateCellStyle2);
				dateCell2.setCellValue(today2);
				
					
				Date today3 = dt1.parse(objVesselReportBean.getPilot_on_board());
				Cell dateCell3 = row1.createCell((short) 7);
				dateCell3.setCellStyle(dateCellStyle2);
				dateCell3.setCellValue(today3);
				
		
				Date today4 = dt1.parse(objVesselReportBean.getBerthed());
				Cell dateCell4 = row1.createCell((short) 8);
				dateCell4.setCellStyle(dateCellStyle2);
				dateCell4.setCellValue(today4);
				
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getBerth_no());
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getNo_of_tugs());
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDraff_fwd());
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDraff_aft());

				
				Date today5 = dt1.parse(objVesselReportBean.getBerthed());
				Cell dateCell5 = row1.createCell((short) 13);
				dateCell5.setCellStyle(dateCellStyle2);
				dateCell5.setCellValue(today5);
				
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getSailing_delay_hrs());
				
				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getSailing_delay_min());
				
				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getSailing_delay_sec());
				
				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel_related_delay_hrs());
				
				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel_related_delay_min());
				
				cell1 = row1.createCell((short) 19);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getVessel_related_delay_sec());
				
				cell1 = row1.createCell((short) 20);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTdr_remarks());
				
				cell1 = row1.createCell((short) 21);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getPortcall_remarks());
				
				
				cell1 = row1.createCell((short) 22);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getComments());
				
				
				cell1 = row1.createCell((short) 23);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_berthing_hrs());
				
				

				Date today6 = dt1.parse(objVesselReportBean.getAnchored_away());
				Cell dateCell6 = row1.createCell((short) 24);
				dateCell6.setCellStyle(dateCellStyle2);
				dateCell6.setCellValue(today6);
				
				
				
				cell1 = row1.createCell((short) 25);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_1_hour());
				
				
				cell1 = row1.createCell((short) 26);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_1_min());
				
				
				
				cell1 = row1.createCell((short) 27);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_2_hour());
				
				
				cell1 = row1.createCell((short) 28);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_2_min());
				
				
				cell1 = row1.createCell((short) 29);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_3_hour());
				
				
				cell1 = row1.createCell((short) 30);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_3_min());
				
				
				
				cell1 = row1.createCell((short) 31);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_4_hour());
				
				
				cell1 = row1.createCell((short) 32);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getTug_4_min());

				cell1 = row1.createCell((short) 33);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getLt20());

				cell1 = row1.createCell((short) 34);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getLt40());

				cell1 = row1.createCell((short) 35);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDt20());

				cell1 = row1.createCell((short) 36);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objVesselReportBean.getDt40());
				
			/*	Date today7 = dt1.parse(objVesselReportBean.getPilot_away());
				Cell dateCell7 = row1.createCell((short) 33);
				dateCell7.setCellStyle(dateCellStyle2);
				dateCell7.setCellValue(today7);
				
				*/
				
				
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/VesselReport.xls";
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

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);


			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ARRIVED PORT");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT SEQUENCE");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL ARRIVED HARBOUR");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL PILOT SITUATION");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ANCHORED");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PILOT ON BOARD");
			excelSheet.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BERTHED");
			excelSheet.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BERTH NO");
			excelSheet.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF TUGS");
			excelSheet.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DRAFF FWD");
			excelSheet.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DRAFF AFT");
			excelSheet.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ETD");
			excelSheet.setColumnWidth(14, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SAILING DELAY HOURS");
			excelSheet.setColumnWidth(15, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SALING DELAY MIN");
			excelSheet.setColumnWidth(16, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SAILING DELAY SEC");
			excelSheet.setColumnWidth(17, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL RELATED DELAY HOURS");
			excelSheet.setColumnWidth(18, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL RELATED DELAY MIN");
			excelSheet.setColumnWidth(19, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL RELATED DELAY SEC");
			excelSheet.setColumnWidth(20, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TDR REMARKS");
			excelSheet.setColumnWidth(21, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORTCALL REMARKS");
			excelSheet.setColumnWidth(22, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COMMENTS");
			excelSheet.setColumnWidth(23, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG BERTHING HOURS");
			excelSheet.setColumnWidth(24, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ANCHORED AWAY");
			excelSheet.setColumnWidth(25, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 1 HOUR");
			excelSheet.setColumnWidth(26, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 1 MINS");
			excelSheet.setColumnWidth(27, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 27);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 2 HOUR");
			excelSheet.setColumnWidth(28, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 28);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 2 MINS");
			excelSheet.setColumnWidth(29, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 29);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 3 HOUR");
			excelSheet.setColumnWidth(30, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 30);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 3 MINS");
			excelSheet.setColumnWidth(31, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 31);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 4 HOUR");
			excelSheet.setColumnWidth(32, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 32);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TUG 4 MINS");
			excelSheet.setColumnWidth(33, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 33);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("LOAD 20");
			excelSheet.setColumnWidth(34, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 34);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("LOAD 40");
			excelSheet.setColumnWidth(35, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 35);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DISCHARGE 20");
			excelSheet.setColumnWidth(36, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 36);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DISCHARGE 40");
			excelSheet.setColumnWidth(37, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			/*cell1 = row1.createCell((short) 33);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PILOT AWAY");
			excelSheet.setColumnWidth(34, (short) ((30 * 7) / ((double) 1 / 20)));
			
			*/
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,
			LongTermScheduleReportBean objVesselReportBean, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Vessel Report");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 6);
	}
	

	@Override
	public LongTermScheduleReportResultBean exportExcelConsolidated(String exportPath,LongTermScheduleReportBean objVesselReportBean) {
		return exportExcelConsolidated(exportPath, objVesselReportBean, DEFAULT_LTS_FILE);
	}

	LongTermScheduleReportResultBean exportExcelConsolidated(String exportPath,LongTermScheduleReportBean objVesselReportBean, String fileName) {
		LongTermScheduleReportResultBean res = new LongTermScheduleReportResultBean();
		res.setSuccess(false);
		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		boolean check=false;
		
		String Formcode = "F3662";
		String Exporttype=".xlsx";
		String ExportName="Long Term Schedule Consolidated Report";
		
		try{
			
			
			LongTermScheduleReportBean beanNew = new LongTermScheduleReportBean();
			beanNew.setSector(objVesselReportBean.getSector());
			beanNew.setFromDate(objVesselReportBean.getFromDate());
			beanNew.setToDate(objVesselReportBean.getToDate());

	        String path=ConfigurationProps.exportFilesPath;
	        
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
			Font fontBlue = workbook.createFont();
			fontBlue.setFontHeight((short) 200);
			fontBlue.setFontName("Calibri");
			fontBlue.setColor(HSSFColor.BLUE.index);
			fontBlue.setFontHeightInPoints((short) 11);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
	        my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	        my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	        my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	        my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);

			
			XSSFCellStyle my_styleYellow = workbook.createCellStyle();
			my_styleYellow.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellow.setAlignment(my_styleYellow.ALIGN_LEFT);		
			HSSFWorkbook hwbYellow = new HSSFWorkbook();
			HSSFPalette paletteYellow = hwbYellow.getCustomPalette();
			HSSFColor myColorYellow = paletteYellow.findSimilarColor(255, 255, 0);
			short palIndexYellow = myColorYellow.getIndex();
			my_styleYellow.setFillForegroundColor(palIndexYellow);		
			my_styleYellow.setFillPattern(my_styleYellow.SOLID_FOREGROUND);

			XSSFCellStyle my_styleYellowBlue = workbook.createCellStyle();
			my_styleYellowBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellowBlue.setAlignment(my_styleYellowBlue.ALIGN_LEFT);		
			my_styleYellowBlue.setFillForegroundColor(palIndexYellow);		
			my_styleYellowBlue.setFillPattern(my_styleYellowBlue.SOLID_FOREGROUND);
			my_styleYellowBlue.setFont(fontBlue);
			
			XSSFCellStyle my_styleBlue = workbook.createCellStyle();
			my_styleBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleBlue.setAlignment(my_styleBlue.ALIGN_LEFT);		
			HSSFWorkbook hwbBlue = new HSSFWorkbook();
			HSSFPalette paletteBlue = hwbBlue.getCustomPalette();
			HSSFColor myColorBlue = paletteBlue.findSimilarColor(0, 128, 255);
			short palIndexBlue = myColorBlue.getIndex();
			my_styleBlue.setFillForegroundColor(palIndexBlue);		
			my_styleBlue.setFillPattern(my_styleBlue.SOLID_FOREGROUND);
			
			XSSFCellStyle my_styleFontBlue = workbook.createCellStyle();
			my_styleFontBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleFontBlue.setAlignment(my_styleFontBlue.ALIGN_LEFT);		
			my_styleFontBlue.setFillForegroundColor(palIndexYellow);		
			my_styleFontBlue.setFillPattern(my_styleFontBlue.SOLID_FOREGROUND);
			my_styleFontBlue.setFont(fontBlue);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnLftBlue = workbook.createCellStyle();
			styAlgnLftBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setAlignment(styAlgnLftBlue.ALIGN_LEFT);
			styAlgnLftBlue.setFont(fontBlue);

			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style1.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style1.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style11.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style11.setFillPattern(my_style11.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style12.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style12.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style_sub.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style_sub.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style10.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style22.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			List<String> availableSectors = new ArrayList<>();
			String sectorsss[] = objVesselReportBean.getSector().split(",");
			int h = 0;
			for (String sec : sectorsss) {
				String sector = sec.replaceAll("'", "");
				beanNew.setSector(sector);
			LongTermScheduleReportResultBean innerBean = ObjLongTermScheduleReportDAO.longTermScheduleRptCons(beanNew);
			if(innerBean.getResultBean() !=null && !innerBean.getResultBean().isEmpty()){
				check = true;
				for (Map<String, Object> map : innerBean.getResultBean()) {
					availableSectors.add(innerBean.getSector());
					for (Map.Entry<String, Object> entry : map.entrySet()) {
						h++;
					}
					break;
				}
			}
			}
			if (availableSectors.size() > 1) {
				h = h - ((availableSectors.size() * 2) - 2);
			} else {
				h = h - (availableSectors.size());
			}
			XSSFSheet excelSheet1 = workbook.createSheet("Long Term Schedule Consolidated Report");
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1Cons(excelSheet1, my_style,h,"Long Term Schedule Consolidated Report");

			setExcelHeader1Cons(excelSheet1, my_style, beanNew,objVesselReportBean.getSector());
			
			setExcelHeader2Cons(excelSheet1, my_style, my_style13, objVesselReportBean, availableSectors);
			setListValuesCons(excelSheet1, styAlgnLft,styAlgnLftBlue,my_styleYellow,my_styleYellowBlue,my_styleBlue,my_styleFontBlue,my_style11,my_style12,
					styAlgnRht, objVesselReportBean,my_style_sub,subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1, beanNew, availableSectors);
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			if(check){
		 System.out.println("path"+path);
			String sFileUrl = writeExcel1(workbook, path, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			res.setSuccess(true);
			}else{
			res.setSuccess(false);
			res.setMessage("No Records Found");
		}
			}catch(Exception e){
				e.printStackTrace();
				res.setSuccess(false);
			}
			return res;
		}
	
	
private void setExcelMainHeader1Cons(XSSFSheet excelSheet, XSSFCellStyle my_style,Integer size,String header) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, size));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	}
	

	private void setExcelHeader1Cons(XSSFSheet excelSheet, XSSFCellStyle my_style1, LongTermScheduleReportBean reportHeader,String sector) {
		try {
			Row row = excelSheet.createRow((short) 5);
			row.setHeight((short) 350);
			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}
			/*
			 * Cell cell = row.createCell(0); cell.setCellStyle(my_style1);
			 * cell.setCellValue("Sector"); excelSheet.autoSizeColumn(0); Cell
			 * cell1 = row.createCell(1); cell1.setCellStyle(my_style1);
			 * cell1.setCellValue(""); excelSheet.autoSizeColumn(1);
			 */
					

                    Cell cell2 = row.createCell(0);
                    cell2.setCellStyle(my_style1);
                    cell2.setCellValue("From Date : ");
					excelSheet.autoSizeColumn(0);
                    Cell cell3 = row.createCell(1);
                    cell3.setCellStyle(my_style1);
                    cell3.setCellValue(reportHeader.getFromDate());
					excelSheet.autoSizeColumn(1);

                    Cell cell4 = row.createCell(3);
                    cell4.setCellStyle(my_style1);
                    cell4.setCellValue("To Date : ");
					excelSheet.autoSizeColumn(3);
                    Cell cell5 = row.createCell(4);
                    cell5.setCellStyle(my_style1);
                    cell5.setCellValue(reportHeader.getToDate());
					excelSheet.autoSizeColumn(4);
					
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeader2Cons(XSSFSheet excelSheet, XSSFCellStyle my_style3, XSSFCellStyle my_style1,
			LongTermScheduleReportBean reportHeader, List<String> availableSectors) {
		try {
			Row rowSector = excelSheet.createRow((short) 6);
			rowSector.setHeight((short) 350);
			Row row = excelSheet.createRow((short) 7);
			row.setHeight((short) 350);
			Row rowVslOper = excelSheet.createRow((short) 8);
			rowVslOper.setHeight((short) 350);
			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}
			int j=0;

			String sectorsss[] = reportHeader.getSector().split(",");
			LongTermScheduleReportBean innerBean = new LongTermScheduleReportBean();
			innerBean.setFromDate(reportHeader.getFromDate());
			innerBean.setToDate(reportHeader.getToDate());

			int sectorStartInd = 2;
			int sectorEndInd = 2;
			for (String sec : availableSectors) {
				innerBean.setSector(sec);
			List<Map<String, Object>> rowCons = ObjLongTermScheduleReportDAO.longTermScheduleRpt(innerBean);
			if(rowCons!=null&&!rowCons.isEmpty()){

			for (Map<String, Object> map : rowCons) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                	String header = entry.getKey().toUpperCase();
                	if (header.contains("000")) {
                		header = header.replace("000", ".");
                	}
                	if (header.contains("111")) {
                		header = header.replace("111", "1");
                	}
                	if (header.contains("222")) {
                		header = header.replace("222", "-");
                	}
                	if (header.contains("333")) {
                		header = header.replace("333", "(");
                	}
                	if (header.contains("444")) {
                		header = header.replace("444", ")");
                	}
                	if (header.contains("999")) {
                		header = header.replace("999", " ");
                	}
					if ((j == 0 || j == 1) && (header.toLowerCase().contains("dd".toLowerCase()) || header.toLowerCase().contains("week".toLowerCase()))) {
						Cell cell = row.createCell(j);
						cell.setCellStyle(my_style1);
						cell.setCellValue(header);
						excelSheet.autoSizeColumn(j);

						Cell cellSector = rowSector.createCell(j);
						cellSector.setCellStyle(my_style3);
						cellSector.setCellValue("Sector");
						excelSheet.autoSizeColumn(j);

	                    Cell cellvslOper = rowVslOper.createCell(j);
	                    cellvslOper.setCellStyle(my_style1);
	                    cellvslOper.setCellValue("Vessel Operator");
						excelSheet.autoSizeColumn(j);
	                    j++;
					} else if (j != 0 && j != 1 && !header.toLowerCase().contains("dd".toLowerCase()) && !header.toLowerCase().contains("week".toLowerCase())) {
						Cell cell = row.createCell(j);
						cell.setCellStyle(my_style1);
						cell.setCellValue(header);
						excelSheet.autoSizeColumn(j);

						Cell cellSector = rowSector.createCell(j);
						cellSector.setCellStyle(my_style3);
						cellSector.setCellValue(sec);
						excelSheet.autoSizeColumn(j);

	                    Cell cellvslOper = rowVslOper.createCell(j);
	                    cellvslOper.setCellStyle(my_style1);
	                    cellvslOper.setCellValue(ObjLongTermScheduleReportDAO.getVesselOperator(innerBean, header));
						excelSheet.autoSizeColumn(j);
	                    j++;
					}
                }
    			int index = availableSectors.indexOf(sec);
                if (index == 0 && sectorEndInd == 2) {
    				sectorEndInd = sectorEndInd + (map.entrySet().size() - 3);
                } else {
    				sectorEndInd = sectorEndInd + (map.entrySet().size() - 2);
                }
        		excelSheet.addMergedRegion(new CellRangeAddress(6, 6, sectorStartInd, sectorEndInd));
        		sectorStartInd = sectorStartInd + (map.entrySet().size() - 2);
                break;
            }
    		excelSheet.addMergedRegion(new CellRangeAddress(6, 6, 0, 1));
			}
			}
    		excelSheet.addMergedRegion(new CellRangeAddress(8, 8, 0, 1));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setListValuesCons(XSSFSheet excelSheet, XSSFCellStyle alignLeft,XSSFCellStyle alignLeftBlue,XSSFCellStyle my_styleYellow,XSSFCellStyle my_styleYellowBlue,XSSFCellStyle my_styleBlue,XSSFCellStyle my_styleFontBlue, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
			LongTermScheduleReportBean reportHeader,XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1,LongTermScheduleReportBean freightManifestBean, List<String> availableSectors) {
		
	try {
		String pod = "";
		int j = 0;
		HashMap<String,String> tmpMap = new HashMap();
		HashMap<String,String> finalMap = new HashMap();
		Map<String, Object> mapfin = new HashMap<>(); 


		String sectorsss[] = reportHeader.getSector().split(",");
		int columnInd = 0;
		LongTermScheduleReportBean innerBean = new LongTermScheduleReportBean();
		innerBean.setFromDate(reportHeader.getFromDate());
		innerBean.setToDate(reportHeader.getToDate());

		int record = 9;
		Row row = excelSheet.createRow(record);
		Cell cell = row.createCell(j);
		
		for (String sec : availableSectors) {
			innerBean.setSector(sec);
			int index = availableSectors.indexOf(sec);
		List<Map<String, Object>> rowCons = ObjLongTermScheduleReportDAO.longTermScheduleRpt(innerBean);
		if(rowCons!=null&&!rowCons.isEmpty()){
			record = 9;
		for (Map<String, Object> map : rowCons) {
			j = columnInd;
			mapfin = map;
			row = excelSheet.getRow(record);
			for (Map.Entry<String, Object> entry : map.entrySet()) {
				cell = row.createCell(j);
				if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
					if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
						if(entry.getValue().toString().contains("zzz999")){
							cell.setCellStyle(my_styleYellowBlue);
						}else{
							cell.setCellStyle(my_styleYellow);							
						}
					} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
						if(entry.getValue().toString().contains("zzz999")){
							cell.setCellStyle(my_styleFontBlue);
						}else{
							cell.setCellStyle(my_styleBlue);							
						}
					} else {
						if(entry.getValue().toString().contains("zzz999")){
							cell.setCellStyle(alignLeftBlue);
						}else{
							cell.setCellStyle(alignLeft);							
						}
					}
					

					
					
					if(CommonExcelUtils.isNumeric(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Double.parseDouble(tmpMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()) )+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}else if(CommonExcelUtils.isInteger(entry.getValue().toString())){
						if(tmpMap.containsKey(entry.getKey())){
							tmpMap.put(entry.getKey(),(Integer.parseInt(tmpMap.get(entry.getKey()).toString() ) + Integer.parseInt(entry.getValue().toString()))+"" );
						}else{
							tmpMap.put(entry.getKey(),entry.getValue().toString());
						}
						
						if(finalMap.containsKey(entry.getKey())){
							finalMap.put(entry.getKey(),(Double.parseDouble(finalMap.get(entry.getKey()).toString() ) + Double.parseDouble(entry.getValue().toString()))+"" );
						}else{
							finalMap.put(entry.getKey(),entry.getValue().toString());
						}
					}
					if ((j == 0 || j == 1) && (entry.getKey().toString().toLowerCase().contains("dd".toLowerCase()) || entry.getKey().toString().toLowerCase().contains("week".toLowerCase()))) {
						cell.setCellValue(entry.getValue().toString().replace("zzz999", ""));
						excelSheet.autoSizeColumn(j);
	                    j++;
					} else if (j != 0 && j != 1 && !entry.getKey().toString().toLowerCase().contains("dd".toLowerCase()) && !entry.getKey().toString().toLowerCase().contains("week".toLowerCase())) {
						cell.setCellValue(entry.getValue().toString().replace("zzz999", ""));
						excelSheet.autoSizeColumn(j);
	                    j++;
					}
				} else {
					if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("W")) {
						cell.setCellStyle(my_style11);
					} else if (entry.getValue().toString().contains("-") && entry.getValue().toString().contains("E")) {
						cell.setCellStyle(my_style12);
					} else {
						cell.setCellStyle(alignLeft);
					}
					if ((j == 0 || j == 1) && (entry.getValue().toString().toLowerCase().contains("dd".toLowerCase()) || entry.getValue().toString().toLowerCase().contains("week".toLowerCase()))) {
						cell.setCellValue("-");
						excelSheet.autoSizeColumn(j);
						j++;
					} else if (j != 0 && j != 1 && !entry.getValue().toString().toLowerCase().contains("dd".toLowerCase()) && !entry.getValue().toString().toLowerCase().contains("week".toLowerCase())) {
						cell.setCellValue("-");
						excelSheet.autoSizeColumn(j);
						j++;
					}
				}
			}
			record = record + 1;
			if (index == 0) {
				row = excelSheet.createRow(record);
			}
		}
		if (index == 0) {
			columnInd = columnInd + rowCons.get(0).entrySet().size();
		} else {
			columnInd = columnInd + (rowCons.get(0).entrySet().size() -2);
		}
		j = j + columnInd;
	}
	}
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}
}


	@Override
	public LongTermScheduleReportResultBean exportExcelHorizontal(String exportPath,LongTermScheduleReportBean objVesselReportBean) {
		return exportExcelHorizontal(exportPath, objVesselReportBean, DEFAULT_LTS_FILE);
	}

	LongTermScheduleReportResultBean exportExcelHorizontal(String exportPath,LongTermScheduleReportBean objVesselReportBean, String fileName) {
		LongTermScheduleReportResultBean res = new LongTermScheduleReportResultBean();
		res.setSuccess(false);
		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		boolean check=false;
		
		String Formcode = "F3662";
		String Exporttype=".xlsx";
		String ExportName="LongTermScheduleReport";
		try{
			
			
			LongTermScheduleReportBean beanNew = new LongTermScheduleReportBean();
			beanNew.setSector(objVesselReportBean.getSector());
			beanNew.setFromDate(objVesselReportBean.getFromDate());
			beanNew.setToDate(objVesselReportBean.getToDate());

	        String path=ConfigurationProps.exportFilesPath;
	        
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
			Font fontBlue = workbook.createFont();
			fontBlue.setFontHeight((short) 200);
			fontBlue.setFontName("Calibri");
			fontBlue.setColor(HSSFColor.BLUE.index);
			fontBlue.setFontHeightInPoints((short) 11);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);

			
			XSSFCellStyle my_styleYellow = workbook.createCellStyle();
			my_styleYellow.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellow.setAlignment(my_styleYellow.ALIGN_CENTER);		
			HSSFWorkbook hwbYellow = new HSSFWorkbook();
			HSSFPalette paletteYellow = hwbYellow.getCustomPalette();
			HSSFColor myColorYellow = paletteYellow.findSimilarColor(255, 255, 0);
			short palIndexYellow = myColorYellow.getIndex();
			my_styleYellow.setFillForegroundColor(palIndexYellow);		
			my_styleYellow.setFillPattern(my_styleYellow.SOLID_FOREGROUND);
			my_styleYellow.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleYellow.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleYellow.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleYellow.setBorderBottom(HSSFCellStyle.BORDER_THIN);

			XSSFCellStyle my_styleYellowBlue = workbook.createCellStyle();
			my_styleYellowBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellowBlue.setAlignment(my_styleYellowBlue.ALIGN_CENTER);		
			my_styleYellowBlue.setFillForegroundColor(palIndexYellow);		
			my_styleYellowBlue.setFillPattern(my_styleYellowBlue.SOLID_FOREGROUND);
			my_styleYellowBlue.setFont(fontBlue);
			my_styleYellowBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleYellowBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleYellowBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleYellowBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle my_styleBlue = workbook.createCellStyle();
			my_styleBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleBlue.setAlignment(my_styleBlue.ALIGN_CENTER);		
			HSSFWorkbook hwbBlue = new HSSFWorkbook();
			HSSFPalette paletteBlue = hwbBlue.getCustomPalette();
			HSSFColor myColorBlue = paletteBlue.findSimilarColor(0, 128, 255);
			short palIndexBlue = myColorBlue.getIndex();
			my_styleBlue.setFillForegroundColor(palIndexBlue);		
			my_styleBlue.setFillPattern(my_styleBlue.SOLID_FOREGROUND);
			my_styleBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle my_styleFontBlue = workbook.createCellStyle();
			my_styleFontBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleFontBlue.setAlignment(my_styleFontBlue.ALIGN_CENTER);		
			my_styleFontBlue.setFillForegroundColor(palIndexYellow);		
			my_styleFontBlue.setFillPattern(my_styleFontBlue.SOLID_FOREGROUND);
			my_styleFontBlue.setFont(fontBlue);
			my_styleFontBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleFontBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleFontBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleFontBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnLftBlue = workbook.createCellStyle();
			styAlgnLftBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setAlignment(styAlgnLftBlue.ALIGN_LEFT);
			styAlgnLftBlue.setFont(fontBlue);

			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style1.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style1.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style11.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			my_style11.setFillPattern(my_style11.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style12.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style12.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style_sub.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style_sub.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style10.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style22.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			String sectorsss[] = objVesselReportBean.getSector().split(",");
			
			for (String sec : sectorsss) {
				String sector = sec.replaceAll("'", "");
				objVesselReportBean.setSector(sector);
			List<Map<String, Object>> row = ObjLongTermScheduleReportDAO.longTermScheduleRpt(objVesselReportBean);
			if(row!=null&&!row.isEmpty()){
			XSSFSheet excelSheet1 = workbook.createSheet(sector);
			int gstHeaderSize=10;			
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			my_styleYellowBlue.setFont(font);
			my_styleYellow.setFont(font);
			my_styleFontBlue.setFont(font);
			my_styleBlue.setFont(font);
			styAlgnLftBlue.setFont(font);
			styAlgnLft.setFont(font);
			my_style11.setFont(font);
			my_style12.setFont(font);

			Font fontBean = workbook.createFont();
			fontBean.setFontHeight((short) 200);
			fontBean.setFontName("Arial");
			fontBean.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontBean.setColor(HSSFColor.BLACK.index);
			fontBean.setFontHeightInPoints((short) 12);
			my_style2.setFont(fontBean);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			
			int h= 	ObjLongTermScheduleReportDAO.longTermScheduleRptHeaderCount(objVesselReportBean);
			
			setExcelMainHeader1(excelSheet1, my_style,h,"Long Term Schedule Report");

			setExcelHeader1(excelSheet1, my_style, beanNew,sector);

			setHorizListValues(excelSheet1, objVesselReportBean, styAlgnLft,styAlgnLftBlue,my_styleYellow,my_styleYellowBlue,my_styleBlue,my_styleFontBlue,my_style11,my_style12,styAlgnRht, my_style_sub,subHeaderStyle, my_style, my_style2, my_style3, totalStyle, totalStyle1,beanNew);
			check=true;
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			}
			}
			if(check){
		 System.out.println("path"+path);
			String sFileUrl = writeExcel1(workbook, path, fileName);
			res.setSuccess(true);
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			}else{
			res.setSuccess(false);
			res.setMessage("No Records Found");
		}
			}catch(Exception e){
				e.printStackTrace();
				res.setSuccess(false);
			}
			return res;
		}
	

	@Override
	public LongTermScheduleReportResultBean exportExcelHorizontalConsolidated(String exportPath,LongTermScheduleReportBean objVesselReportBean) {
		return exportExcelHorizontalConsolidated(exportPath, objVesselReportBean, DEFAULT_LTS_FILE);
	}

	LongTermScheduleReportResultBean exportExcelHorizontalConsolidated(String exportPath,LongTermScheduleReportBean objVesselReportBean, String fileName) {
		LongTermScheduleReportResultBean res = new LongTermScheduleReportResultBean();
		res.setSuccess(false);
		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		boolean check=false;
		
		String Formcode = "F3662";
		String Exporttype=".xlsx";
		String ExportName="LongTermScheduleReport";
		try{
			
			
			LongTermScheduleReportBean beanNew = new LongTermScheduleReportBean();
			beanNew.setSector(objVesselReportBean.getSector());
			beanNew.setFromDate(objVesselReportBean.getFromDate());
			beanNew.setToDate(objVesselReportBean.getToDate());

	        String path=ConfigurationProps.exportFilesPath;
	        
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
			Font fontBlue = workbook.createFont();
			fontBlue.setFontHeight((short) 200);
			fontBlue.setFontName("Calibri");
			fontBlue.setColor(HSSFColor.BLUE.index);
			fontBlue.setFontHeightInPoints((short) 11);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);

			
			XSSFCellStyle my_styleYellow = workbook.createCellStyle();
			my_styleYellow.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellow.setAlignment(my_styleYellow.ALIGN_CENTER);		
			HSSFWorkbook hwbYellow = new HSSFWorkbook();
			HSSFPalette paletteYellow = hwbYellow.getCustomPalette();
			HSSFColor myColorYellow = paletteYellow.findSimilarColor(255, 255, 0);
			short palIndexYellow = myColorYellow.getIndex();
			my_styleYellow.setFillForegroundColor(palIndexYellow);		
			my_styleYellow.setFillPattern(my_styleYellow.SOLID_FOREGROUND);
			my_styleYellow.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleYellow.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleYellow.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleYellow.setBorderBottom(HSSFCellStyle.BORDER_THIN);

			XSSFCellStyle my_styleYellowBlue = workbook.createCellStyle();
			my_styleYellowBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleYellowBlue.setAlignment(my_styleYellowBlue.ALIGN_CENTER);		
			my_styleYellowBlue.setFillForegroundColor(palIndexYellow);		
			my_styleYellowBlue.setFillPattern(my_styleYellowBlue.SOLID_FOREGROUND);
			my_styleYellowBlue.setFont(fontBlue);
			my_styleYellowBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleYellowBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleYellowBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleYellowBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle my_styleBlue = workbook.createCellStyle();
			my_styleBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleBlue.setAlignment(my_styleBlue.ALIGN_CENTER);		
			HSSFWorkbook hwbBlue = new HSSFWorkbook();
			HSSFPalette paletteBlue = hwbBlue.getCustomPalette();
			HSSFColor myColorBlue = paletteBlue.findSimilarColor(0, 128, 255);
			short palIndexBlue = myColorBlue.getIndex();
			my_styleBlue.setFillForegroundColor(palIndexBlue);		
			my_styleBlue.setFillPattern(my_styleBlue.SOLID_FOREGROUND);
			my_styleBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle my_styleFontBlue = workbook.createCellStyle();
			my_styleFontBlue.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleFontBlue.setAlignment(my_styleFontBlue.ALIGN_CENTER);		
			my_styleFontBlue.setFillForegroundColor(palIndexYellow);		
			my_styleFontBlue.setFillPattern(my_styleFontBlue.SOLID_FOREGROUND);
			my_styleFontBlue.setFont(fontBlue);
			my_styleFontBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styleFontBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styleFontBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styleFontBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnLftBlue = workbook.createCellStyle();
			styAlgnLftBlue.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLftBlue.setAlignment(styAlgnLftBlue.ALIGN_LEFT);
			styAlgnLftBlue.setFont(fontBlue);

			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style1.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style1.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style11.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			my_style11.setFillPattern(my_style11.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style12.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style12.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style_sub.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style_sub.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style10.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style22.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			List<String> availableSectors = new ArrayList<>();
			String sectorsss[] = objVesselReportBean.getSector().split(",");
			int h = 0;
			for (String sec : sectorsss) {
				String sector = sec.replaceAll("'", "");
				beanNew.setSector(sector);
			LongTermScheduleReportResultBean innerBean = ObjLongTermScheduleReportDAO.longTermScheduleRptCons(beanNew);
			if(innerBean.getResultBean() !=null && !innerBean.getResultBean().isEmpty()){
				check = true;
				for (Map<String, Object> map : innerBean.getResultBean()) {
					availableSectors.add(innerBean.getSector());
					for (Map.Entry<String, Object> entry : map.entrySet()) {
						h++;
					}
					break;
				}
			}
			}
			if (availableSectors.size() > 1) {
				h = h - ((availableSectors.size() * 2) - 2);
			} else {
				h = h - (availableSectors.size());
			}
			XSSFSheet excelSheet1 = workbook.createSheet("Long Term Schedule Consolidated Report");
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			my_styleYellowBlue.setFont(font);
			my_styleYellow.setFont(font);
			my_styleFontBlue.setFont(font);
			my_styleBlue.setFont(font);
			styAlgnLftBlue.setFont(font);
			styAlgnLft.setFont(font);
			my_style11.setFont(font);
			my_style12.setFont(font);

			Font fontBean = workbook.createFont();
			fontBean.setFontHeight((short) 200);
			fontBean.setFontName("Arial");
			fontBean.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontBean.setColor(HSSFColor.BLACK.index);
			fontBean.setFontHeightInPoints((short) 12);
			my_style2.setFont(fontBean);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1Cons(excelSheet1, my_style,h,"Long Term Schedule Consolidated Report");

			setExcelHeader1Cons(excelSheet1, my_style, beanNew,objVesselReportBean.getSector());
			
			setHorizListConsValues(excelSheet1, objVesselReportBean, styAlgnLft,styAlgnLftBlue,my_styleYellow,my_styleYellowBlue,my_styleBlue,my_styleFontBlue,my_style11,my_style12,styAlgnRht, my_style_sub,subHeaderStyle, my_style, my_style2, my_style3, totalStyle, totalStyle1,beanNew, availableSectors);
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			if(check){
		 System.out.println("path"+path);
			String sFileUrl = writeExcel1(workbook, path, fileName);
			res.setSuccess(true);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			}else{
			res.setSuccess(false);
			res.setMessage("No Records Found");
		}
			}catch(Exception e){
				e.printStackTrace();
				res.setSuccess(false);
			}
			return res;
		}

	/**
	 * Vessel Position Report: one 4-row block per own vessel showing where it is now (at sea / at
	 * anchorage / at berth), the port it is at or last left, and the next port with its schedule.
	 * ETC has no source before the vessel sails, so it is left blank; the port just left shows the
	 * actual completion (ATC) from the departure report instead.
	 */
	@Override
	public LongTermScheduleReportResultBean exportVesselPosition(String exportPath, LongTermScheduleReportBean objVesselReportBean) {
		return exportVesselPosition(exportPath, objVesselReportBean, new Date(), DEFAULT_VP_FILE);
	}

	LongTermScheduleReportResultBean exportVesselPosition(String exportPath, LongTermScheduleReportBean objVesselReportBean, Date asOn,
			String fileName) {
		LongTermScheduleReportResultBean res = new LongTermScheduleReportResultBean();
		res.setSuccess(false);
		try {
			List<String> services = new ArrayList<>();
			if (objVesselReportBean.getSector() != null) {
				for (String sec : objVesselReportBean.getSector().split(",")) {
					String service = sec.replaceAll("'", "").trim();
					if (!service.isEmpty()) {
						services.add(service);
					}
				}
			}

			List<Map<String, Object>> rows = ObjLongTermScheduleReportDAO.getVesselPositionList(asOn, services);
			if (rows == null || rows.isEmpty()) {
				res.setMessage("No Records Found");
				return res;
			}

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("Vessel Position");
			XSSFCellStyle titleStyle = vpStyle(workbook, true, (short) 14, CellStyle.ALIGN_LEFT, false);
			XSSFCellStyle infoStyle = vpStyle(workbook, false, (short) 10, CellStyle.ALIGN_LEFT, false);
			XSSFCellStyle headerStyle = vpStyle(workbook, true, (short) 10, CellStyle.ALIGN_CENTER, true);
			XSSFCellStyle textStyle = vpStyle(workbook, false, (short) 10, CellStyle.ALIGN_CENTER, true);
			XSSFCellStyle boldStyle = vpStyle(workbook, true, (short) 10, CellStyle.ALIGN_CENTER, true);
			XSSFCellStyle remarksStyle = vpStyle(workbook, false, (short) 10, CellStyle.ALIGN_LEFT, true);

			int[] widths = { 26, 14, 7, 36, 26, 11, 7, 36, 18, 60 };
			for (int c = 0; c < widths.length; c++) {
				sheet.setColumnWidth(c, widths[c] * 256);
			}

			Row titleRow = sheet.createRow(0);
			titleRow.setHeightInPoints(22);
			vpCell(titleRow, 0, "VESSEL POSITION REPORT", titleStyle);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 9));

			Row infoRow = sheet.createRow(1);
			vpCell(infoRow, 0, "As on : " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(asOn) + " hrs      Service : "
					+ (services.isEmpty() ? "ALL" : String.join(", ", services)), infoStyle);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 9));

			int headerRowNo = 3;
			Row header = sheet.createRow(headerRowNo);
			header.setHeightInPoints(30);
			String[] headers = { "Vessel / Voyage", "PORT / ANCHORAGE", "SCHEDULE", "", "Current Location", "Next Port",
					"SCHEDULE", "", "Planned Activity", "Special Remarks / Observations" };
			for (int c = 0; c < headers.length; c++) {
				vpCell(header, c, headers[c], headerStyle);
			}
			sheet.addMergedRegion(new CellRangeAddress(headerRowNo, headerRowNo, 2, 3));
			sheet.addMergedRegion(new CellRangeAddress(headerRowNo, headerRowNo, 6, 7));
			sheet.createFreezePane(0, headerRowNo + 1);

			int r = headerRowNo + 1;
			for (Map<String, Object> row : rows) {
				String position = vpText(row.get("position"));
				boolean atSea = "SEA".equals(position);
				boolean atBerth = "BERTH".equals(position);
				String port = vpText(row.get("port_iso"));
				String nextPort = vpText(row.get("next_port_iso"));

				String voyageId = vpText(row.get("voyage_id"));
				int dash = voyageId.indexOf('-');
				String vesselVoyage = vpText(row.get("vessel_name")) + " V-" + (dash >= 0 ? voyageId.substring(dash + 1) : voyageId);

				String location;
				if (atSea) {
					location = "AT SEA";
				} else if (atBerth) {
					location = "AT BERTH - (" + port + ")";
				} else {
					location = "AT ANCHORAGE - (" + port + ")";
				}

				boolean discharge = Boolean.TRUE.equals(row.get("has_disch"));
				boolean load = Boolean.TRUE.equals(row.get("has_load"));
				String activity = discharge && load ? "Discharge & Load" : discharge ? "Discharge" : load ? "Load" : "-";

				// label / value pairs for the port the vessel is at (or last left) ...
				String[][] current;
				if (atSea) {
					current = new String[][] { { "", "" }, { "", "" },
							{ "ATC", vpDate(row.get("atc"), false) },
							{ "ATD", vpDate(row.get("atd"), false) } };
				} else {
					current = new String[][] { { "ATA", vpDate(row.get("ata"), false) },
							{ atBerth ? "ATB" : "ETB", vpDate(row.get("berth_time"), !atBerth) },
							{ "ETC", "" },
							{ "ETD", vpDate(row.get("etd"), true) } };
				}
				// ... and for the next port
				String[][] next = { { "ETA", vpDate(row.get("next_eta"), true) },
						{ "ETB", vpDate(row.get("next_etb"), true) },
						{ "ETC", "" },
						{ "ETD", vpDate(row.get("next_etd"), true) } };

				for (int i = 0; i < 4; i++) {
					Row xr = sheet.createRow(r + i);
					xr.setHeightInPoints(18);
					vpCell(xr, 0, i == 0 ? vesselVoyage : "", textStyle);
					vpCell(xr, 1, i == 0 ? port : "", textStyle);
					vpCell(xr, 2, current[i][0], textStyle);
					vpCell(xr, 3, current[i][1], textStyle);
					vpCell(xr, 4, i == 0 ? location : "", textStyle);
					vpCell(xr, 5, i == 0 ? (nextPort.isEmpty() ? "TBA" : nextPort) : "", boldStyle);
					vpCell(xr, 6, next[i][0], textStyle);
					vpCell(xr, 7, next[i][1], textStyle);
					vpCell(xr, 8, i == 0 ? activity : "", textStyle);
					vpCell(xr, 9, "", remarksStyle);
				}
				for (int c : new int[] { 0, 1, 4, 5, 8, 9 }) {
					sheet.addMergedRegion(new CellRangeAddress(r, r + 3, c, c));
				}
				r += 4;
			}

			sheet.setFitToPage(true);
			sheet.getPrintSetup().setLandscape(true);
			sheet.getPrintSetup().setFitWidth((short) 1);
			sheet.getPrintSetup().setFitHeight((short) 0);

			writeExcel1(workbook, exportPath, fileName);
			res.setSuccess(true);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode("F3662");
			exportLogBean.setExporttype(".xlsx");
			exportLogBean.setExportName("VesselPositionReport");
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
			res.setSuccess(false);
			res.setMessage("Error while exporting the Vessel Position Report");
		}
		return res;
	}

	/**
	 * View Report: the same data as Export Excel, returned to the screen. Reads only - no file, no export log.
	 */
	@Override
	public Map<String, Object> viewReport(LongTermScheduleReportBean bean) {
		Map<String, Object> res = new LinkedHashMap<>();
		res.put("success", false);
		try {
			List<String> services = new ArrayList<>();
			if (bean.getSector() != null) {
				for (String sec : bean.getSector().split(",")) {
					String service = sec.replaceAll("'", "").trim();
					if (!service.isEmpty()) {
						services.add(service);
					}
				}
			}
			String option = bean.getReportOption();
			boolean consolidated = "N".equals(bean.getReportType());
			List<?> data;
			if ("VP".equals(option)) {
				data = viewVesselPosition(services);
			} else if ("V".equals(option)) {
				data = viewVertical(bean, services, consolidated);
			} else {
				data = viewHorizontal(bean, services, consolidated);
			}
			res.put("reportOption", option);
			res.put("data", data);
			res.put("success", !data.isEmpty());
			if (data.isEmpty()) {
				res.put("message", "No Records Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
			res.put("message", "Error while loading the report");
		}
		return res;
	}

	private LongTermScheduleReportBean viewCriteria(LongTermScheduleReportBean bean, String sector) {
		LongTermScheduleReportBean criteria = new LongTermScheduleReportBean();
		criteria.setSector(sector);
		criteria.setFromDate(bean.getFromDate());
		criteria.setToDate(bean.getToDate());
		return criteria;
	}

	// Same decoding of the dynamic column names as the Excel header
	private String viewColumnLabel(String key) {
		return key.toUpperCase().replace("000", ".").replace("111", "1").replace("222", "-").replace("333", "(")
				.replace("444", ")").replace("999", " ");
	}

	private Map<String, Object> viewColumn(String service, String label, String operator) {
		Map<String, Object> column = new LinkedHashMap<>();
		column.put("service", service);
		column.put("label", label);
		column.put("operator", operator);
		return column;
	}

	/**
	 * Vertical: one table per service, or a single table with the services side by side, matched on the date.
	 */
	private List<Map<String, Object>> viewVertical(LongTermScheduleReportBean bean, List<String> services, boolean consolidated) {
		List<Map<String, Object>> tables = new ArrayList<>();
		List<Map<String, Object>> columns = new ArrayList<>();
		Map<String, List<String>> rowsByDate = new LinkedHashMap<>();
		for (String service : services) {
			LongTermScheduleReportBean criteria = viewCriteria(bean, service);
			List<Map<String, Object>> rows = ObjLongTermScheduleReportDAO.longTermScheduleRpt(criteria);
			if (rows == null || rows.isEmpty()) {
				continue;
			}
			if (!consolidated) {
				columns = new ArrayList<>();
				rowsByDate = new LinkedHashMap<>();
			}
			List<String> keys = new ArrayList<>();
			for (String key : rows.get(0).keySet()) {
				boolean fixed = key.equalsIgnoreCase("week_no") || key.equalsIgnoreCase("dd");
				if (fixed && !columns.isEmpty()) {
					continue;
				}
				keys.add(key);
			}
			int start = columns.size();
			for (String key : keys) {
				String label = viewColumnLabel(key);
				boolean fixed = key.equalsIgnoreCase("week_no") || key.equalsIgnoreCase("dd");
				columns.add(viewColumn(fixed ? "" : service, label,
						fixed ? "" : ObjLongTermScheduleReportDAO.getVesselOperator(criteria, label)));
			}
			for (Map<String, Object> row : rows) {
				String date = String.valueOf(row.get("dd"));
				List<String> values = rowsByDate.get(date);
				if (values == null) {
					values = new ArrayList<>();
					rowsByDate.put(date, values);
				}
				while (values.size() < start) {
					values.add("-");
				}
				for (String key : keys) {
					Object value = row.get(key);
					values.add(value == null || value.toString().isEmpty() ? "-" : value.toString());
				}
			}
			if (!consolidated) {
				tables.add(viewTable(service, columns, rowsByDate));
			}
		}
		if (consolidated && !columns.isEmpty()) {
			tables.add(viewTable("Consolidated", columns, rowsByDate));
		}
		return tables;
	}

	private Map<String, Object> viewTable(String title, List<Map<String, Object>> columns, Map<String, List<String>> rowsByDate) {
		for (List<String> values : rowsByDate.values()) {
			while (values.size() < columns.size()) {
				values.add("-");
			}
		}
		Map<String, Object> table = new LinkedHashMap<>();
		table.put("title", title);
		table.put("columns", columns);
		table.put("rows", new ArrayList<>(rowsByDate.values()));
		return table;
	}

	/**
	 * Horizontal: a block per voyage with its port calls, grouped per service or in one list.
	 */
	private List<Map<String, Object>> viewHorizontal(LongTermScheduleReportBean bean, List<String> services, boolean consolidated) {
		List<Map<String, Object>> groups = new ArrayList<>();
		List<Map<String, Object>> voyages = new ArrayList<>();
		SimpleDateFormat dayFormat = new SimpleDateFormat("EEE dd/MM/yyyy");
		for (String service : services) {
			LongTermScheduleReportBean criteria = viewCriteria(bean, service);
			if (!consolidated) {
				voyages = new ArrayList<>();
			}
			for (String voyageNo : ObjLongTermScheduleReportDAO.longTermScheduleRptHorizVoyDtl(criteria)) {
				List<Map<String, Object>> calls = new ArrayList<>();
				for (Map<String, Object> row : ObjLongTermScheduleReportDAO.longTermScheduleRptHorizVoyETADtl(criteria, voyageNo)) {
					String leg = vpText(row.get("leg_dec"));
					Map<String, Object> call = new LinkedHashMap<>();
					call.put("port", vpText(row.get("port")) + " (" + vpText(row.get("portCode"))
							+ (leg.isEmpty() || "0".equals(leg) ? "" : " - " + leg) + ")");
					call.put("legStatus", vpText(row.get("legStatus")));
					for (String key : new String[] { "eta", "etb", "etd" }) {
						Object value = row.get(key);
						call.put(key, value instanceof Date ? dayFormat.format((Date) value) : vpText(value));
					}
					calls.add(call);
				}
				Map<String, Object> voyage = new LinkedHashMap<>();
				voyage.put("voyage", voyageNo);
				voyage.put("calls", calls);
				voyages.add(voyage);
			}
			if (!consolidated && !voyages.isEmpty()) {
				groups.add(viewGroup(service, voyages));
			}
		}
		if (consolidated && !voyages.isEmpty()) {
			groups.add(viewGroup("Consolidated", voyages));
		}
		return groups;
	}

	private Map<String, Object> viewGroup(String title, List<Map<String, Object>> voyages) {
		Map<String, Object> group = new LinkedHashMap<>();
		group.put("title", title);
		group.put("voyages", voyages);
		return group;
	}

	/** Vessel Position: the same four lines per vessel as exportVesselPosition. */
	private List<Map<String, Object>> viewVesselPosition(List<String> services) throws CustomException {
		List<Map<String, Object>> vessels = new ArrayList<>();
		for (Map<String, Object> row : ObjLongTermScheduleReportDAO.getVesselPositionList(new Date(), services)) {
			String position = vpText(row.get("position"));
			boolean atSea = "SEA".equals(position);
			boolean atBerth = "BERTH".equals(position);
			String port = vpText(row.get("port_iso"));
			String nextPort = vpText(row.get("next_port_iso"));
			String voyageId = vpText(row.get("voyage_id"));
			int dash = voyageId.indexOf('-');
			boolean discharge = Boolean.TRUE.equals(row.get("has_disch"));
			boolean load = Boolean.TRUE.equals(row.get("has_load"));

			String[][] current;
			if (atSea) {
				current = new String[][] { { "", "" }, { "", "" }, { "ATC", vpDate(row.get("atc"), false) },
						{ "ATD", vpDate(row.get("atd"), false) } };
			} else {
				current = new String[][] { { "ATA", vpDate(row.get("ata"), false) },
						{ atBerth ? "ATB" : "ETB", vpDate(row.get("berth_time"), !atBerth) }, { "ETC", "" },
						{ "ETD", vpDate(row.get("etd"), true) } };
			}
			String[][] next = { { "ETA", vpDate(row.get("next_eta"), true) }, { "ETB", vpDate(row.get("next_etb"), true) },
					{ "ETC", "" }, { "ETD", vpDate(row.get("next_etd"), true) } };
			List<Map<String, Object>> lines = new ArrayList<>();
			for (int i = 0; i < 4; i++) {
				Map<String, Object> line = new LinkedHashMap<>();
				line.put("label", current[i][0]);
				line.put("value", current[i][1]);
				line.put("nextLabel", next[i][0]);
				line.put("nextValue", next[i][1]);
				lines.add(line);
			}

			Map<String, Object> vessel = new LinkedHashMap<>();
			vessel.put("vessel", vpText(row.get("vessel_name")) + " V-" + (dash >= 0 ? voyageId.substring(dash + 1) : voyageId));
			vessel.put("port", port);
			vessel.put("location", atSea ? "AT SEA" : (atBerth ? "AT BERTH" : "AT ANCHORAGE") + " - (" + port + ")");
			vessel.put("nextPort", nextPort.isEmpty() ? "TBA" : nextPort);
			vessel.put("activity", discharge && load ? "Discharge & Load" : discharge ? "Discharge" : load ? "Load" : "-");
			vessel.put("lines", lines);
			vessels.add(vessel);
		}
		return vessels;
	}

	/**
	 * Publish & Send Mail: builds the chosen report afresh into a per-user file and mails it.
	 * reportOption V / H = Long Term Schedule vertical / horizontal, VP = Vessel Position;
	 * reportType Y = separate (sheet per service), N = consolidated.
	 */
	@Override
	public LongTermScheduleReportResultBean sendReportMail(String exportPath, LongTermScheduleReportBean objVesselReportBean, String userId) {
		LongTermScheduleReportResultBean res = new LongTermScheduleReportResultBean();
		res.setSuccess(false);
		try {
			List<String> mailIds = new ArrayList<>();
			if (objVesselReportBean.getMailIds() != null) {
				for (String mailId : objVesselReportBean.getMailIds()) {
					if (mailId != null && !mailId.trim().isEmpty() && !mailIds.contains(mailId.trim())) {
						mailIds.add(mailId.trim());
					}
				}
			}
			if (mailIds.isEmpty()) {
				res.setMessage("Please select at least one email id");
				return res;
			}

			String option = objVesselReportBean.getReportOption() == null ? "H" : objVesselReportBean.getReportOption();
			boolean separate = !"N".equals(objVesselReportBean.getReportType());
			String user = userId == null ? "" : userId.replaceAll("[^A-Za-z0-9]", "");
			String fileName;
			String subject;
			LongTermScheduleReportResultBean report;
			if ("VP".equals(option)) {
				Date asOn = new Date();
				fileName = "VesselPositionReport_" + user + ".xlsx";
				report = exportVesselPosition(exportPath, objVesselReportBean, asOn, fileName);
				subject = "Vessel Position Report - " + new SimpleDateFormat("dd/MM/yyyy").format(asOn);
			} else {
				fileName = "LongTermScheduleReport_" + user + ".xlsx";
				if ("V".equals(option)) {
					report = separate ? exportExcel(exportPath, objVesselReportBean, fileName)
							: exportExcelConsolidated(exportPath, objVesselReportBean, fileName);
				} else {
					report = separate ? exportExcelHorizontal(exportPath, objVesselReportBean, fileName)
							: exportExcelHorizontalConsolidated(exportPath, objVesselReportBean, fileName);
				}
				subject = "LongTerm ScheduleReport";
			}
			if (report == null || !Boolean.TRUE.equals(report.getSuccess())) {
				res.setMessage(report != null && report.getMessage() != null ? report.getMessage() : "No Records Found");
				return res;
			}

			Email email = new Email();
			email.setToEmailAddress(mailIds.toArray(new String[0]));
			email.setSubject(subject);
			email.setBodyHtml("<span style='font-size: 11pt;color: red;'>DO NOT REPLY TO THIS EMAIL ID. THIS IS A NO-REPLY EMAIL ADDRESS</span><br>\n "
					+ "This is a system-generated mail.Please Do NOT reply to this mail ID.");
			String imageName = "/schedular" + new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date());
			MailUtility.sendMailimage(email, exportPath + "/" + fileName, exportPath + imageName + ".png");

			res.setSuccess(true);
			res.setMessage("Mail sent to " + mailIds.size() + " email id(s)");
		} catch (Exception e) {
			e.printStackTrace();
			res.setSuccess(false);
			res.setMessage("Mail not sent. Please try again.");
		}
		return res;
	}

	private XSSFCellStyle vpStyle(XSSFWorkbook workbook, boolean bold, short fontSize, short align, boolean bordered) {
		Font font = workbook.createFont();
		font.setFontName("Calibri");
		font.setFontHeightInPoints(fontSize);
		font.setBoldweight(bold ? Font.BOLDWEIGHT_BOLD : Font.BOLDWEIGHT_NORMAL);

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(font);
		style.setAlignment(align);
		style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
		if (bordered) {
			style.setWrapText(true);
			style.setBorderTop(CellStyle.BORDER_THIN);
			style.setBorderBottom(CellStyle.BORDER_THIN);
			style.setBorderLeft(CellStyle.BORDER_THIN);
			style.setBorderRight(CellStyle.BORDER_THIN);
		}
		return style;
	}

	private void vpCell(Row row, int col, String value, CellStyle style) {
		Cell cell = row.createCell(col);
		cell.setCellValue(value);
		cell.setCellStyle(style);
	}

	private String vpText(Object value) {
		return value == null ? "" : value.toString().trim();
	}

	private String vpDate(Object value, boolean tentative) {
		if (!(value instanceof Date)) {
			return "";
		}
		String text = new SimpleDateFormat("dd/MM/yyyy '@' HHmm 'hrs Lt'").format((Date) value);
		return tentative ? text + " (tentative)" : text;
	}

}
