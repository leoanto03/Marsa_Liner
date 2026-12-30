package com.feedertech.finance.controlscreen.jvreport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Transactional
@Service
public class JvReportServiceImpl implements JvReportService {

	@Autowired
	JvReportDAO objJvReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;


	@Override
	public List<JvReportBean> getJvReport(JvReportBean ibean) {
		return objJvReportDAO.getJvReport(ibean);
	}

	@Override
	public List<JvReportBean> getVoyage() {
		return objJvReportDAO.getVoyage();
	}
	@Override
	public JvReportResultBean exportExcelRev(JvReportBean objWholeData, String exportFilesPath, String fileNme) {
		String Formcode = "F3618";
		String Exporttype= ".xlsx";
		String ExportName= fileNme;
		JvReportResultBean rBean = new JvReportResultBean();
		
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
			XSSFSheet excelsheet = workbook.createSheet("PQ Report");
			setExcelMainHeader(excelsheet, mainHeaderStyle,fileNme);
			setExcelSubHeaderRev(excelsheet, subHeaderStyle,fileNme);
			rBean = setExcelRowsRev(excelsheet, workbook, objWholeData, subHeaderStyle,fileNme);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "JVReport";
			}
			writeExcel(workbook, exportFilesPath, fileName);
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rBean;
	
	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, JvReportBean objWholeData, XSSFCellStyle subHeaderStyle) {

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

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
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
			int rrCount = 5;
			String voyage = objWholeData.getVoyage();

			String[] arr = voyage.split(",");

			for (int i = 0; i < arr.length; i++) {
				objWholeData.setVoyage(arr[i]);
				String rateavail = "";
				List<Map<String, Object>> objrow = objJvReportDAO.generateExcelExport(objWholeData);
				for (Map rows : objrow) {

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("JV_TYPE_NAME"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("sector_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("POL"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("fpod"))));

					/*cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));*/
					DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
					CreationHelper createHelper = workbook.getCreationHelper();
					my_style2.setDataFormat(
					    createHelper.createDataFormat().getFormat("d-mmm-yyyy"));
 					 cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));
					if(!checkNullValue(String.valueOf(rows.get("sailing_dt"))).isEmpty()){
						cell.setCellValue(df.parse(checkNullValue(String.valueOf(rows.get("sailing_dt")))));
					}else{
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("mlo_short_name"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("slotname"))));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("subslotname"))));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCO_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCO_40"))));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("FLEXI_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("FLEXI_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("MI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("MI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

					if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));
					}
					if (checkNullValue(String.valueOf(rows.get("M45qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M45qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M45qty"))));
					}
					
					if (checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));
					}
					if (checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));
					}
					if (checkNullValue(String.valueOf(rows.get("D45qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D45qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D45qty"))));
					}
					if (checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("R40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("IMCOD20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("IMCOD40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("IMCOD40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("imco51D20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("imco51D40qty"))));
					
				 
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));
					

					 
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));
				
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCM40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCD40qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSM40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSD40qty"))));
					
					
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRM20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRM40qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD40qty"))));
//					
//					
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM40qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOTHCD20qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOTHCD40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RFTHCD20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RFTHCD40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOGTHCD20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOGTHCD40qty")))); 
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSM40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSM45qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSD40qty"))));
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSD45qty"))));
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM40qty"))));
					
			cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM45qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID40qty"))));
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID45qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFM20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFM40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFM45qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFD20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFD40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFD45qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFR20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFR40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFOOG20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFOOG40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFRI20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFRI40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("flexid20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("flexid40qty"))));

					if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("RI20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("RI40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")

					) {
						cell = row.createCell(count++);

						cell.setCellStyle(my_style4);

						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

						rateavail = "Rate not available for all loadings";

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));

					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("special"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("quoteremarks"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("MLO_CATEGORY"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("JV_TARIFF_NO"))));
					 

					rCount = rCount + 1;

				}
if(!objWholeData.getVoyage().equalsIgnoreCase("")){
				XSSFSheet excelsheet1 = workbook.createSheet(objWholeData.getVoyage());
				
				if (!checkNullValue(rateavail).isEmpty()) {

					Row row1 = excelsheet1.createRow((short) 2);
					Cell cells = row1.createCell((short) 3);
					cells.setCellStyle(my_style4);
					cells.setCellValue(rateavail);
					excelsheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 3, (short) 7));

				}

				Row rowc = excelsheet1.createRow((short) 4);
				int count2 = 2;

				Cell cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue("TOTAL");

				cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("SECTOR");

				cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("SLOT");

				cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue("SLOT SHARE");

				cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue("JV SHARE");

				cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue("SLOT REV");

				cell1 = rowc.createCell(count2++);
				cell1.setCellStyle(my_style3);
				cell1.setCellValue("DIFF");
				rrCount = 5;

				List<Map<String, String>> objrows = objJvReportDAO.generateJvPosting(objWholeData);
				for (Map rowss : objrows) {

					Row rowcou = excelsheet1.createRow((short) rrCount);
					count2 = 2;

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(checkDoubleData(String.valueOf(rowss.get("Total"))));

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(String.valueOf(rowss.get("sector_id"))));

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(String.valueOf(rowss.get("slotname"))));
					double share=checkDoubleData(String.valueOf(rowss.get("JV_SHARE")));
					if(share==33){
						share=33.33333333333333;
					}

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(share);

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellFormula("C" + (rrCount + 1) + "*" + "F" + (rrCount + 1) + "%");

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(checkDoubleData(String.valueOf(rowss.get("sum"))));

					cell1 = rowcou.createCell(count2++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellFormula("H" + (rrCount + 1) + "-" + "G" + (rrCount + 1));

					rrCount = rrCount + 1;

				}
				
}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void excellexport(JvReportBean objWholeData, String exportFilesPath, String fileNme) {
		String Formcode = "F0360";
		String Exporttype=".xls";
		String ExportName="JVReport";
		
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
			XSSFSheet excelsheet = workbook.createSheet("JV Report");
			setExcelMainHeader(excelsheet, mainHeaderStyle,null);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "JVReport";
			}
			writeExcel(workbook, exportFilesPath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	private void setExcelSubHeaderRev(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle,String filename) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			
			Cell cell = row.createCell(count);
			
			if(filename.toLowerCase().contains("jv")){
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Type");
			}
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VSL/VYG");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLNG DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB SLOT");
			
			if(filename.toLowerCase().contains("jv")){
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("JV TARIFF NO");
			}else{
				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("PQ NO");
			}

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" TOTAL REVENUE ");
			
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
			cell.setCellValue("IMCO 5.1 / 5.2 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 5.1 / 5.2 40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI 40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 5.1 / 5.2 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 5.1 / 5.2 40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");			 

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS D40");
			
//			Shakthi added -- Imco THC and Reefer THC
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER D45");			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D45");
			
//			---oct 3 -ECRS
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS D45");			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI M45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI D40");			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI D45");
			
//			
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR M20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR M40");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR D20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR D40");
//			
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI M20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI M40");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI D20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI D40");

			//BAF
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF R20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF R40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF OOG20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF OOG40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF RI20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF RI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Special Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quote Remarks");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Cust Cate");
			
		 	cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLED REVENUE (CORRESPONDING LEG)");
						
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTN NUMBER"); 
			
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
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VSL/VYG");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLNG DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB SLOT");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" IMCO 5.1 / 5.2 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" IMCO 5.1 / 5.2 40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI 40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN 40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFM45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFD45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");
			 

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO 40");
			
						
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" IMCO 5.1 / 5.2 20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" IMCO 5.1 / 5.2 40");			 
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			 

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CRS D40");
			
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR M20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR M40");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR D20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("CBR D40");
//			
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI M20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI M40");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI D20");
//
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("EWRI D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REEFER THC D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG THC D40");
			
//			---shakthi added - oct 3 - ECRS
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS D40");
			
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ECRS D45");
			
		
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI D40");
			
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EWRI D45");

			//BAF
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF M45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF D45");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF R20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF R40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF OOG20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF OOG40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF RI20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BAF RI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(" TOTAL REVENUE ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Special Remarks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quote Remarks");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Cust Cate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JV TARIFF NO");
			
		  
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsSecondSheet(XSSFSheet excelsheet, XSSFWorkbook workbook, JvReportBean objWholeData, XSSFCellStyle subHeaderStyle) {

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

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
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

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private JvReportResultBean setExcelRowsRev(XSSFSheet excelsheet, XSSFWorkbook workbook, JvReportBean objWholeData, XSSFCellStyle subHeaderStyle,String flename) {
		
		JvReportResultBean rbean = new JvReportResultBean();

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

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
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
			int rrCount = 5;
			String voyage = objWholeData.getVoyage();

			String[] arr = voyage.split(",");
			Boolean reportTypeJv = true;
			if(flename.toLowerCase().contains("jv")){
				reportTypeJv = true;
			}else{
				reportTypeJv = false;
			}
//			for (int i = 0; i < arr.length; i++) {
//				objWholeData.setVoyage(arr[i]);
//				String rateavail = "";
				List<Map<String, Object>> objrow = new ArrayList<>();
				if(reportTypeJv){
					objrow = objJvReportDAO.generateExcelExport(objWholeData);	
				}else{
					objrow = objJvReportDAO.generateExcelExportPq(objWholeData);
					
					if(!objrow.isEmpty()) {
						rbean.setSuccess(true);
					} else {
						rbean.setSuccess(false);
					}
				}
				for (Map rows : objrow) {

					Row row = excelsheet.createRow((short) rCount);
					int count = 0;
					Cell cell = row.createCell(count);
					if(reportTypeJv){
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("JV_TYPE_NAME"))));
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("sector_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("voyage_id"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("POL"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("pod"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("fpod"))));

					/*cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));*/
					DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
					CreationHelper createHelper = workbook.getCreationHelper();
					my_style2.setDataFormat(
					    createHelper.createDataFormat().getFormat("d-mmm-yyyy"));
 					 cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("sailing_dt"))));
					if(!checkNullValue(String.valueOf(rows.get("sailing_dt"))).isEmpty()){
						cell.setCellValue(df.parse(checkNullValue(String.valueOf(rows.get("sailing_dt")))));
					}else{
						cell.setCellValue("");
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("mlo_short_name"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("slotname"))));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("subslotname"))));
					

					
					if(reportTypeJv){
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("JV_TARIFF_NO"))));
					}else{
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("bl_pqno"))));
					}
					

					

					if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("RI20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("RI40qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")
							|| checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")

					) {
						cell = row.createCell(count++);

						cell.setCellStyle(my_style4);

						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

						 

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("REV"))));

					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("m20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("m40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("m45"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("d20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("d40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("d45"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCO_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCO_40"))));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("FLEXI_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("FLEXI_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("DI40"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("MI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("MI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RI40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_EMPTY_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_20"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTAL_LADEN_40"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("TOTALTEUS"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG_SLOT_LOSS"))));

					if (checkNullValue(String.valueOf(rows.get("M20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("M40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("M40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("M40qty"))));
					}

					
					if (checkNullValue(String.valueOf(rows.get("D20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D20qty"))));
					}
					if (checkNullValue(String.valueOf(rows.get("D40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("D40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("D40qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("R20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("R20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("R40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("R40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("R40qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("IMCOD20qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("IMCOD20qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD20qty"))));
					}

					if (checkNullValue(String.valueOf(rows.get("IMCOD40qty"))).trim().equals("NIL")) {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(checkNullValue(String.valueOf(rows.get("IMCOD40qty"))));

					} else {
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOD40qty"))));
					}

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("imco51D20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("imco51D40qty"))));
					
				 
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG20qty"))));
					

					 
						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(checkDoubleData(String.valueOf(rows.get("OOG40qty"))));
				
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCM40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("THCD40qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSM40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CRSD40qty"))));
					
					
//					Shakthi added - IMCO and Refer THC
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RFTHCD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RFTHCD40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("RFTHCD45qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOTHCD20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOTHCD40qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("IMCOTHCD45qty"))));
					
//					oct 3 [- shakthi added - ECRS]
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSM40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSM45qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSD20qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSD40qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("ECRSD45qty"))));
					
					
					
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM20qty"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM45qty"))));
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID20qty"))));
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID40qty"))));
					
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID45qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFM20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFM40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFM45qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFD20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFD40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFD45qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFR20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFR40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFOOG20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFOOG40qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFRI20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("BAFRI40qty"))));
				
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("flexid20qty"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("flexid40qty"))));
//					
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRM20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRM40qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("CBRD40qty"))));
//					
//					
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRIM40qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID20qty"))));
//
//					cell = row.createCell(count++);
//					cell.setCellStyle(my_style3);
//					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("EWRID40qty"))));
//					
//					
//					 

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("remarks"))));

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("special"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("quoteremarks"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("MLO_CATEGORY"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(checkDoubleData(String.valueOf(rows.get("quotrev"))));
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2); 
					cell.setCellValue(checkNullValue(String.valueOf(rows.get("quotation_no"))));

					rCount = rCount + 1;

				}

				 
 
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rbean;
	}

	public double checkDoubleData(String value) {
		double result = 0.0;
		try {

			result = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return Double.parseDouble("0.0");
		}

		return result;
	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,String fileNme) {
		Row row = excelsheet.createRow(0);
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		if(fileNme==null || fileNme.toLowerCase().contains("jv")){
			cell.setCellValue("JV Report");	
            excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 36));
		}else{
			cell.setCellValue(fileNme);
			excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 93));
		}
		

	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("JVReport")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/JVReport.xlsx";
		}

		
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
	public JvReportResultBean InsertJournerVouchar(JvReportBean ibean) {
		// TODO Auto-generated method stub
		return objJvReportDAO.InsertJournerVouchar(ibean);
	}

	@Override
	public JvReportResultBean showJournerVouchar(JvReportBean ibean) {
		return objJvReportDAO.showJournerVouchar(ibean);
	}

	@Override
	public JvReportResultBean insertjv(JvReportResultBean bean) {
		return objJvReportDAO.insertjv(bean);
	}
}
