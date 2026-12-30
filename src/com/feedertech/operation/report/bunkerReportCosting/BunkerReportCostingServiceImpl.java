package com.feedertech.operation.report.bunkerReportCosting;

/*import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTable;
 import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumn;
 import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumns;
 import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleInfo;*/
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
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

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

@Service
public class BunkerReportCostingServiceImpl implements BunkerReportCostingService {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerReportCostingServiceImpl.class);

	@Autowired
	BunkerReportCostingDAO VoyageCostingDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public BunkerReportCostingResultBean getvessel(String formCode) {

		return VoyageCostingDAO.getvessel(formCode);
	}

	@Override
	public BunkerReportCostingResultBean getvoyage(String vesselId) {

		return VoyageCostingDAO.getvoyage(vesselId);
	}
	
	@Override
	public BunkerReportCostingResultBean getvoyageListNew(String vesselId) {

		return VoyageCostingDAO.getvoyageListNew(vesselId);
	}
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	
	DecimalFormat df = new DecimalFormat("#.000");
	
	@Override
	public String excelExport(String filePath, String imgPath, String vessel, String revenueParam, String vesselName) throws IOException, Exception {
		String fileName = "";
		try {

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("Voyage Costing - " + vessel);
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 2);

			// sheet.setMargin((short) 0, 0.20);
			// sheet.setMargin((short) 1, 0.20);
			// sheet.setMargin((short) 2, 0.20);
			// sheet.setMargin((short) 3, 0.20);
			PrintSetup pst = sheet.getPrintSetup();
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

			// creating rows
			Row r12 = sheet.createRow(12);
			Row r13 = sheet.createRow(13);
			Row r14 = sheet.createRow(14);
			Row r15 = sheet.createRow(15);
			Row r16 = sheet.createRow(16);
			Row r19 = sheet.createRow(19);
			Row r20 = sheet.createRow(20);
			Row r21 = sheet.createRow(21);
			Row r22 = sheet.createRow(22);
			Row r23 = sheet.createRow(23);
			
			// sheet1

			// for main headings
			SetExcelMainHeadings(wb, sheet, style2, style5, style1,style4,style6,style7,style15,filePath, imgPath,vessel,vesselName);

			// for values
			setStockValues(sheet, r12, r13, r14, r15, r16, r19, r20, r21, r22, r23, vessel,vesselName);

			for (int colIndex = 0; colIndex < 30; colIndex++) {
				if (colIndex != 2) {
					sheet.autoSizeColumn(colIndex);
					sheet.autoSizeColumn(colIndex);
				}
			}

			fileName = writeExcel(wb, filePath, vessel);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return fileName;
	}
	
	public void SetExcelMainHeadings(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style2, XSSFCellStyle style5, XSSFCellStyle style1, XSSFCellStyle style4, XSSFCellStyle style6, XSSFCellStyle style7, XSSFCellStyle style15,String path, String imgPath, String vessel, String vesselName) {
		try {

			Row row = sheet.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("VESSEL :"+ vesselName +"");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 1, 0, (short) 2));
			
			Cell cell0 = row.createCell((short) 3);
			cell0.setCellStyle(style2);
			cell0.setCellValue("STATEMENT OF CALCULATION OF BUNKERS-STOCK VALVATION/PURCHASE VALUATION/CONSUMPTION");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 1, 3, (short) 26));

			Row row1 = sheet.createRow((short) 2);
			
			Cell cell3 = row1.createCell((short) 0);
			cell3.setCellStyle(style15);
			cell3.setCellValue("");
			sheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 0, (short) 2));
			
			Cell cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(style2);
			cell1.setCellValue("FUEL OIL");
			sheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 3, (short) 14));
			
			
			Cell cell2 = row1.createCell((short) 15);
			cell2.setCellStyle(style4);
			cell2.setCellValue("GAS OIL");
			sheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 15, (short) 26));
			
			Row row2 = sheet.createRow((short) 4);
			
			Cell cell4 = row2.createCell((short) 0);
			cell4.setCellStyle(style15);
			cell4.setCellValue("");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 0, (short) 2));
			
			Cell cell5 = row2.createCell((short) 3);
			cell5.setCellStyle(style5);
			cell5.setCellValue("Opening Stock");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 3, (short) 5));
			
			Cell cell6 = row2.createCell((short) 6);
			cell6.setCellStyle(style6);
			cell6.setCellValue("Purchase");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 6, (short) 8));
			
			Cell cell7 = row2.createCell((short) 9);
			cell7.setCellStyle(style7);
			cell7.setCellValue("Consumption");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 9, (short) 11));
			
			Cell cell8 = row2.createCell((short) 12);
			cell8.setCellStyle(style1);
			cell8.setCellValue("Closing Stock");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 12, (short) 14));
			
			Cell cell9 = row2.createCell((short) 15);
			cell9.setCellStyle(style5);
			cell9.setCellValue("Opening Stock");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 15, (short) 17));
			
			Cell cell10 = row2.createCell((short) 18);
			cell10.setCellStyle(style6);
			cell10.setCellValue("Purchase");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 18, (short) 20));
			
			Cell cell11 = row2.createCell((short) 21);
			cell11.setCellStyle(style7);
			cell11.setCellValue("Consumption");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 21, (short) 23));
			
			Cell cell12 = row2.createCell((short) 24);
			cell12.setCellStyle(style1);
			cell12.setCellValue("Closing Stock");
			sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 24, (short) 26));
			
			Row row3 = sheet.createRow((short) 5);
			
			Cell cell13 = row3.createCell((short) 0);
			cell13.setCellStyle(style15);
			cell13.setCellValue("SECTOR");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 0, (short) 0));
			
			Cell cell14 = row3.createCell((short) 1);
			cell14.setCellStyle(style15);
			cell14.setCellValue("VESSEL");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 1, (short) 1));
			
			Cell cell15 = row3.createCell((short) 2);
			cell15.setCellStyle(style15);
			cell15.setCellValue("VOYAGE");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 2, (short) 2));
			
			Cell cell16 = row3.createCell((short) 3);
			cell16.setCellStyle(style15);
			cell16.setCellValue("FOS");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 3, (short) 3));
			
			Cell cell17 = row3.createCell((short) 4);
			cell17.setCellStyle(style15);
			cell17.setCellValue("FOV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 4, (short) 4));
			
			Cell cell18 = row3.createCell((short) 5);
			cell18.setCellStyle(style15);
			cell18.setCellValue("FOSA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 5, (short) 5));
			
			Cell cell19 = row3.createCell((short) 6);
			cell19.setCellStyle(style15);
			cell19.setCellValue("FP");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 6, (short) 6));
			
			Cell cell20 = row3.createCell((short) 7);
			cell20.setCellStyle(style15);
			cell20.setCellValue("FPV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 7, (short) 7));
			
			Cell cell21 = row3.createCell((short) 8);
			cell21.setCellStyle(style15);
			cell21.setCellValue("FPA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 8, (short) 8));
			
			Cell cell22 = row3.createCell((short) 9);
			cell22.setCellStyle(style15);
			cell22.setCellValue("FC");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 9, (short) 9));
			
			Cell cell23 = row3.createCell((short) 10);
			cell23.setCellStyle(style15);
			cell23.setCellValue("FCV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 10, (short) 10));
			
			Cell cell24 = row3.createCell((short) 11);
			cell24.setCellStyle(style15);
			cell24.setCellValue("FCA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 11, (short) 11));
			
			Cell cell25 = row3.createCell((short) 12);
			cell25.setCellStyle(style15);
			cell25.setCellValue("FCS");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 12, (short) 12));
			
			Cell cell26 = row3.createCell((short) 13);
			cell26.setCellStyle(style15);
			cell26.setCellValue("FCSV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 13, (short) 13));
			
			Cell cell27 = row3.createCell((short) 14);
			cell27.setCellStyle(style15);
			cell27.setCellValue("FCSA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 14, (short) 14));
			
			Cell cell28 = row3.createCell((short) 15);
			cell28.setCellStyle(style15);
			cell28.setCellValue("GO");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 15, (short) 15));
			
			Cell cell29 = row3.createCell((short) 16);
			cell29.setCellStyle(style15);
			cell29.setCellValue("GOSV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 16, (short) 16));
			
			Cell cell30 = row3.createCell((short) 17);
			cell30.setCellStyle(style15);
			cell30.setCellValue("GOSA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 17, (short) 17));
			
			Cell cell31 = row3.createCell((short) 18);
			cell31.setCellStyle(style15);
			cell31.setCellValue("GP");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 18, (short) 18));
			
			Cell cell32 = row3.createCell((short) 19);
			cell32.setCellStyle(style15);
			cell32.setCellValue("GPV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 19, (short) 19));
			
			Cell cell33 = row3.createCell((short) 20);
			cell33.setCellStyle(style15);
			cell33.setCellValue("GPA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 20, (short) 20));
			
			Cell cell34 = row3.createCell((short) 21);
			cell34.setCellStyle(style15);
			cell34.setCellValue("GC");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 21, (short) 21));
			
			Cell cell35 = row3.createCell((short) 22);
			cell35.setCellStyle(style15);
			cell35.setCellValue("GCV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 22, (short) 22));
			
			Cell cell36 = row3.createCell((short) 23);
			cell36.setCellStyle(style15);
			cell36.setCellValue("GCA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 23, (short) 23));
			
			Cell cell37 = row3.createCell((short) 24);
			cell37.setCellStyle(style15);
			cell37.setCellValue("GCS");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 24, (short) 24));
			
			Cell cell38 = row3.createCell((short) 25);
			cell38.setCellStyle(style15);
			cell38.setCellValue("GCSV");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 25, (short) 25));
			
			Cell cell39 = row3.createCell((short) 26);
			cell39.setCellStyle(style15);
			cell39.setCellValue("GCSA");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 26, (short) 26));
			
			Cell cell40 = row3.createCell((short) 27);
			cell40.setCellStyle(style15);
			cell40.setCellValue("CONS.AMT");
			sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 27, (short) 27));
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	String vessel = "";
	Double totalActualVoyageDays = 0.0;
	double totalproformaVoyDays = 0.0;
	String actualVoyDays = "";
	String voyage = "";
	String commenceDate = "";
	String completionDate = "";
	
	int bunkerCalcRowNoStart = 0;
	int bunkerCalcRowNoend = 0;
	
	double offhire_fo_rate=0.0;
	double offhire_do_rate=0.0;
	
	double DOCON = 0.0, DORATE = 0.0, FOCONS = 0.0, FORATE = 0.0, hFo_Opening_Stock = 0.0, hGo_Opening_Stock = 0.0, hFo_Closing_Stock = 0.0,
			hGo_Closing_Stock = 0.0, fo_supply = 0.0, go_supply = 0.0, temp = 0.0, temp1 = 0.0,go_Closing_Stock_rate=0.0,fo_closing_Stock_rate=0.0;
	String vesselReturned="";

	@SuppressWarnings("unchecked")
	public void setbunkerCostStockValues(String voyage) throws CustomException {
		FOCONS = 0.0;
		DOCON = 0.0;
		fo_closing_Stock_rate=0.0;
		go_Closing_Stock_rate=0.0;
		vesselReturned="";
		try {
			List<Map<String, Object>> lvoyageCosting = VoyageCostingDAO.getbunkerCostStockValues(voyage);

			for (Map<String, Object> values : lvoyageCosting) {

				// bunker cost values
				if("CMAR-0004".equalsIgnoreCase(voyage)){
					DOCON = Double.parseDouble("0");
					DORATE = Double.parseDouble(values.get("DORATE").toString());
					FOCONS = Double.parseDouble("298.805");
					FORATE = Double.parseDouble(values.get("FORATE").toString());
				}else{
					DOCON = Double.parseDouble(values.get("DOCON").toString());
					DORATE = Double.parseDouble(values.get("DORATE").toString());
					FOCONS = Double.parseDouble(values.get("FOCONS").toString());
					FORATE = Double.parseDouble(values.get("FORATE").toString());
				}
			 
				vesselReturned=checkNullString(String.valueOf(values.get("vesselreturned")));
				fo_closing_Stock_rate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("off_hire_fo_rate"))));
				go_Closing_Stock_rate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("off_hire_do_rate"))));

				fo_supply =Double.parseDouble(values.get("FOSUPLY").toString());
				go_supply = Double.parseDouble(values.get("GOSUPLY").toString());

				hFo_Opening_Stock = Double.parseDouble(values.get("OPEN_FO").toString());
				hGo_Opening_Stock = Double.parseDouble(values.get("OPEN_GO").toString());
				if("CMAR-0004".equalsIgnoreCase(voyage)){
					hFo_Closing_Stock = Double.parseDouble("216.31");
					hGo_Closing_Stock = Double.parseDouble("52.71");
					
				}else{
					hFo_Closing_Stock = Double.parseDouble(values.get("CLOSING_STOCK_FO").toString());
					hGo_Closing_Stock = Double.parseDouble(values.get("CLOSING_STOCK_GO").toString());
				}
				// bunker Stock values end

			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	
	
	@SuppressWarnings("unchecked")
	public void setStockValues(XSSFSheet sheet, Row r12, Row r13, Row r14, Row r15, Row r16, Row r19, Row r20, Row r21, Row r22, Row r23,
			String vessel, String vesselName) throws CustomException {
		int record = 6;
		String prevoyage = "";
		Double val = 0.0;
		boolean checkOnHire = false;
		try {
			List<Map<String, Object>> lvoyageCosting = VoyageCostingDAO.getVoyageWise(vessel);

			for (Map<String, Object> values : lvoyageCosting) {

				Row row = sheet.createRow(record++);
				row.setHeight( (short)  350);
				
				String Voyage = values.get("voyageNo").toString();
				
				setbunkerCostStockValues(Voyage);
				
				prevoyage = VoyageCostingDAO.getPreviousVoyage(Voyage);

				if (!"".equalsIgnoreCase(checkNullString(prevoyage))) {
					checkOnHire = VoyageCostingDAO.checkOnHire(Voyage);
				}

				calcFoOPeningStock(Voyage, prevoyage, checkOnHire);
				bunkerSupply(Voyage);
				bunkerConsumption(Voyage);
				bunkerCalculation(Voyage, prevoyage, checkOnHire);
				
				List<Map<String, Object>> lvoyageWiseCosting = VoyageCostingDAO.getbunkerCostStockValues(Voyage);

				for (Map<String, Object> rowvalue : lvoyageWiseCosting) {
					
					Cell cell3 = row.createCell(3);
					cell3.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("OPEN_FO").toString()))));
					
					Cell cell4 = row.createCell(4);
					cell4.setCellValue(Double.valueOf(df.format(hFoFinalOpeningStockRate)));
					
					Cell cell5 = row.createCell(5);
					cell5.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("OPEN_FO").toString()) * hFoFinalOpeningStockRate)));
					
					Cell cell6 = row.createCell(6);
					cell6.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("FOSUPLY").toString()))));
					
					Cell cell7 = row.createCell(7);
					cell7.setCellValue(Double.valueOf(df.format(fo_supplied_Rate)));
					
					Cell cell8 = row.createCell(8);
					cell8.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("FOSUPLY").toString()) * fo_supplied_Rate)));
					
					Cell cell9 = row.createCell(9);
					cell9.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("FOCONS").toString()))));
					
					Cell cell10 = row.createCell(10);
					cell10.setCellValue(Double.valueOf(df.format((fo1+fo2+fo3+fo4) / Double.parseDouble(rowvalue.get("FOCONS").toString()))));
					
					Cell cell11 = row.createCell(11);
					cell11.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("FOCONS").toString()) * ((fo1+fo2+fo3+fo4) / Double.parseDouble(rowvalue.get("FOCONS").toString())))));
					
					Cell cell12 = row.createCell(12);
					cell12.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("CLOSING_STOCK_FO").toString()))));
					
					Cell cell13 = row.createCell(13);
					if("Y".equalsIgnoreCase(vesselReturned)){
						cell13.setCellValue(Double.valueOf(df.format(fo_closing_Stock_rate)));
					}else{
						cell13.setCellValue(Double.valueOf(df.format(hfoClosingStockRate)));
					}
					
					Cell cell14 = row.createCell(14);
					if("Y".equalsIgnoreCase(vesselReturned)){
						cell14.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("CLOSING_STOCK_FO").toString()) * fo_closing_Stock_rate)));
					}else{
						cell14.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("CLOSING_STOCK_FO").toString()) * hfoClosingStockRate)));
					}
					
					Cell cell15 = row.createCell(15);
					cell15.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("OPEN_GO").toString()))));
					
					Cell cell16 = row.createCell(16);
					cell16.setCellValue(Double.valueOf(df.format(hGoFinalOpeningStockRate)));
					
					Cell cell17 = row.createCell(17);
					cell17.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("OPEN_GO").toString()) * hGoFinalOpeningStockRate)));
					
					Cell cell18 = row.createCell(18);
					cell18.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("GOSUPLY").toString()))));
					
					Cell cell19 = row.createCell(19);
					cell19.setCellValue(Double.valueOf(df.format(go_supplied_Rate)));
					
					Cell cell20 = row.createCell(20);
					cell20.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("GOSUPLY").toString()) * go_supplied_Rate)));
					
					Cell cell21 = row.createCell(21);
					cell21.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("DOCON").toString()))));
					
					Cell cell22 = row.createCell(22);
					if((go1+go2+go3+go4) > 0 && Double.parseDouble(rowvalue.get("DOCON").toString()) > 0)
						cell22.setCellValue(Double.valueOf(df.format((go1+go2+go3+go4) / Double.parseDouble(rowvalue.get("DOCON").toString()))));
					else
						cell22.setCellValue(0);
					
					Cell cell23 = row.createCell(23);
					if((go1+go2+go3+go4) > 0 && Double.parseDouble(rowvalue.get("DOCON").toString()) > 0)
						cell23.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("DOCON").toString()) * ((go1+go2+go3+go4) / Double.parseDouble(rowvalue.get("DOCON").toString())))));
					else
						cell23.setCellValue(0);
					
					Cell cell24 = row.createCell(24);
					cell24.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("CLOSING_STOCK_GO").toString()))));
					
					
					Cell cell25 = row.createCell(25);
					if("Y".equalsIgnoreCase(vesselReturned)){
						cell25.setCellValue(Double.valueOf(df.format(go_Closing_Stock_rate)));
					}else{
						cell25.setCellValue(Double.valueOf(df.format(hGo_CLosing_Stock_Rate)));
					}
					
					Cell cell26 = row.createCell(26);
					if("Y".equalsIgnoreCase(vesselReturned)){
						cell26.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("CLOSING_STOCK_GO").toString()) * go_Closing_Stock_rate)));
					}else{
						cell26.setCellValue(Double.valueOf(df.format(Double.parseDouble(rowvalue.get("CLOSING_STOCK_GO").toString()) * hGo_CLosing_Stock_Rate)));
					}
					
					if((go1+go2+go3+go4) > 0 && Double.parseDouble(rowvalue.get("DOCON").toString()) > 0)
						 val = Double.parseDouble(rowvalue.get("FOCONS").toString()) * ((fo1+fo2+fo3+fo4) / Double.parseDouble(rowvalue.get("FOCONS").toString()));
					else 
						val = 0.0;
					Double total = Double.valueOf(df.format((Double.parseDouble(rowvalue.get("FOCONS").toString()) * ((fo1+fo2+fo3+fo4) / Double.parseDouble(rowvalue.get("FOCONS").toString()))))) + 
							(Double.valueOf(df.format(val)));
					
					Cell cell27 = row.createCell(27);
					cell27.setCellValue(Double.valueOf(df.format(total)));
					
					
				}
				

				Cell cell1 = row.createCell(1);
				cell1.setCellValue(vesselName);
				
				Cell cell2 = row.createCell(2);
				cell2.setCellValue((values.get("voyageNo").toString()));
				

			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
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
	
	
	double hGoPreviousPreVoyRate = 0.0;
			
	double hFoPreviousVoyQty = 0.0, hFoPreviousVoyRate = 0.0, FoPreviousVoyQty = 0.0, FoPreviousVoyRate = 0.0, FoPreviousVoyQty1 = 0.0,
			FoPreviousVoyRate1 = 0.0, FoPreviousVoyQty2 = 0.0, FoPreviousVoyRate2 = 0.0, FoPreviousVoyQty3 = 0.0, FoPreviousVoyRate3 = 0.0,
			FoPreviousPreVoyQty = 0.0, FoPreviousPreVoyRate = 0.0, FoPreviousPreVoyQty1 = 0.0, FoPreviousPreVoyRate1 = 0.0,
			FoPreviousPreVoyQty2 = 0.0, FoPreviousPreVoyRate2 = 0.0, FoPreviousPreVoyQty3 = 0.0, FoPreviousPreVoyRate3 = 0.0,
			hFoFinalOpeningStockRate = 0.0, hFOpeningStock1Qty = 0.0, hFOpeningStock1Rate = 0.0, hFOpeningStock2Qty = 0.0, hFOpeningStock2Rate = 0.0,
			hFOpeningStock3Qty = 0.0, hFOpeningStock3Rate = 0.0, hFOpeningStock4Qty = 0.0, hFOpeningStock4Rate = 0.0, hFopeningCost1 = 0.0,
			hFopeningCost2 = 0.0, hFopeningCost3 = 0.0, hFopeningCost4 = 0.0, hFoFinalPreOpeningStockRate = 0.0;;

	String oldFOPreVoySlNo = "", fooldVoyageConsumption = "", oldFOPreviousPreVoySlNo = "", checkFoOpLessThanPreVoyQty = "", checkFoOpInElse = "",
			fooldpreviousVoyageConsumption = "",fooldOldpreviousVoyageConsumption="";

	public void calcFoOPeningStock(String voyage, String prevoyage, boolean checkOnHire) throws Exception {

		hFoPreviousVoyQty = 0.0;
		hFoPreviousVoyRate = 0.0;
		FoPreviousVoyQty = 0.0;
		FoPreviousVoyRate = 0.0;
		FoPreviousVoyQty1 = 0.0;
		FoPreviousVoyRate1 = 0.0;
		FoPreviousVoyQty2 = 0.0;
		FoPreviousVoyRate2 = 0.0;
		FoPreviousVoyQty3 = 0.0;
		FoPreviousVoyRate3 = 0.0;
		FoPreviousPreVoyQty = 0.0;
		FoPreviousPreVoyRate = 0.0;
		FoPreviousPreVoyQty1 = 0.0;
		FoPreviousPreVoyRate1 = 0.0;
		FoPreviousPreVoyQty2 = 0.0;
		FoPreviousPreVoyRate2 = 0.0;
		FoPreviousPreVoyQty3 = 0.0;
		FoPreviousPreVoyRate3 = 0.0;
		hFoFinalOpeningStockRate = 0.0;
		hFOpeningStock1Qty = 0.0;
		hFOpeningStock1Rate = 0.0;
		hFOpeningStock2Qty = 0.0;
		hFOpeningStock2Rate = 0.0;
		hFOpeningStock3Qty = 0.0;
		hFOpeningStock3Rate = 0.0;
		hFOpeningStock4Qty = 0.0;
		hFOpeningStock4Rate = 0.0;
		hFopeningCost1 = 0.0;
		hFopeningCost2 = 0.0;
		hFopeningCost3 = 0.0;
		hFopeningCost4 = 0.0;

		oldFOPreVoySlNo = "";
		fooldVoyageConsumption = "";
		oldFOPreviousPreVoySlNo = "";
		checkFoOpLessThanPreVoyQty = "";
		checkFoOpInElse = "";
		fooldpreviousVoyageConsumption = "";
		fooldOldpreviousVoyageConsumption = "";

		try {

			if ("".equalsIgnoreCase(checkNullString(prevoyage))) {

				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getonHireFoValuesvoyNull(voyage);
				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValues(voyage);
				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					oldFOPreVoySlNo = "FO-1";
				}

			} else if (checkOnHire == true) {

				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValues(voyage);

				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					oldFOPreVoySlNo = "FO-1";
				}

			} else {

				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getPreviousVoyFoValues(voyage);

				for (Map<String, Object> values : foPreviousVoyVal) {

					if ("FO-1".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if ("FO-2".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if ("FO-3".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if ("FO-4".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));
					}

					oldFOPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					fooldVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}

				// List<Map<String, Object>> foPrePreVal =
				// VoyageCostingDAO.getPreviousPreFoValues(voyage);
			 
				List<Map<String, Object>> foPrePreVal = VoyageCostingDAO.getPreviousVoyFoValues(fooldVoyageConsumption);

				for (Map<String, Object> values : foPrePreVal) {

					if ("FO-1".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if ("FO-2".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if ("FO-3".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if ("FO-4".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					}

					oldFOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					fooldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
				}
		 
			boolean flagFo = false;
			// for Final OPSTock rate
			if (hFo_Opening_Stock < hFoPreviousVoyQty) {

				hFoFinalOpeningStockRate = hFoPreviousVoyRate;
				
				if(hFo_Opening_Stock <=hFoPreviousVoyQty ){
					hFOpeningStock1Qty = hFo_Opening_Stock;
				}else{
					hFOpeningStock1Qty =  FoPreviousVoyQty;
				}
				
				hFOpeningStock1Rate = hFoPreviousVoyRate;
				checkFoOpLessThanPreVoyQty = "YES";

				if ("FO-4".equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate2;
				}
				if ("FO-3".equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate1;
				}
				if ("FO-2".equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate;
				}

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hFo_Opening_Stock = FoPreviousVoyQty;
					hFoFinalOpeningStockRate = hFoPreviousVoyRate;
					hFOpeningStock1Qty = FoPreviousVoyQty;
					hFOpeningStock1Rate = hFoPreviousVoyRate;

					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";
				}
			} 
				else if ("".equalsIgnoreCase(checkNullString(oldFOPreVoySlNo))){
				
				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValuesLatest(voyage);
				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValues(voyage);
				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));
					
					if(hFo_Opening_Stock <= hFoPreviousVoyQty ){
						FoPreviousVoyQty = hFo_Opening_Stock ;
					}

					oldFOPreVoySlNo = "FO-1";
				}
				
				hFo_Opening_Stock = FoPreviousVoyQty;
				hFoFinalOpeningStockRate = hFoPreviousVoyRate;
				hFOpeningStock1Qty = FoPreviousVoyQty;
				hFOpeningStock1Rate = hFoPreviousVoyRate;

				hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
				hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
				hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
				hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

				hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
				if (Double.isNaN(hFoFinalOpeningStockRate)) {
					hFoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
				System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
				System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
				System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
				checkFoOpInElse = "YES";
				
			}
			else {

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hFo_Opening_Stock = FoPreviousVoyQty;
					hFoFinalOpeningStockRate = hFoPreviousVoyRate;
					hFOpeningStock1Qty = FoPreviousVoyQty;
					hFOpeningStock1Rate = hFoPreviousVoyRate;

					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";
				} else {

					if ("FO-4".equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty3;
						hFOpeningStock1Rate = FoPreviousVoyRate3;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty2;
							hFOpeningStock2Rate = FoPreviousVoyRate2;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty3;
							hFOpeningStock2Rate = FoPreviousVoyRate2;

							flagFo = true;
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1)) > 0) {
								hFOpeningStock3Qty = FoPreviousVoyQty1;
								hFOpeningStock3Rate = FoPreviousVoyRate1;
							} else {
								hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2));
								hFOpeningStock3Rate = FoPreviousVoyRate1;

								flagFo = true;
							}
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock
									- (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty)) > 0) {
								hFOpeningStock4Qty = FoPreviousVoyQty;
								hFOpeningStock4Rate = FoPreviousVoyRate;
							} else {
								hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1));
								hFOpeningStock4Rate = FoPreviousVoyRate;

								flagFo = true;
							}
						}

					}
					if ("FO-3".equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty2;
						hFOpeningStock1Rate = FoPreviousVoyRate2;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty1;
							hFOpeningStock2Rate = FoPreviousVoyRate1;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty2;
							hFOpeningStock2Rate = FoPreviousVoyRate1;

							flagFo = true;
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty)) > 0) {
								hFOpeningStock3Qty = FoPreviousVoyQty;
								hFOpeningStock3Rate = FoPreviousVoyRate;
							} else {
								hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1));
								hFOpeningStock3Rate = FoPreviousVoyRate;

								flagFo = true;
							}
						}

						if ("FO-4".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty3;
									hFOpeningStock4Rate = FoPreviousPreVoyRate3;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate3;

									flagFo = true;
								}
							}
						} else if ("FO-3".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty2;
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

						} else if ("FO-2".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

						} else if ("FO-1".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}
						}

					} else if ("FO-2".equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty1;
						hFOpeningStock1Rate = FoPreviousVoyRate1;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousVoyQty1))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousVoyQty1)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty;
							hFOpeningStock2Rate = FoPreviousVoyRate;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty1;
							hFOpeningStock2Rate = FoPreviousVoyRate;
							
						
							flagFo = true;

						}

						if ("FO-4".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty3;
									hFOpeningStock3Rate = FoPreviousPreVoyRate3;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate3;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty2;
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3));
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

						} else if ("FO-3".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty2;
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}
						} else if ("FO-2".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty1;
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}
						} else if ("FO-1".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty;
									hFOpeningStock3Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}

						}

					} else if ("FO-1".equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty;
						hFOpeningStock1Rate = FoPreviousVoyRate;

						if ("FO-4".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {

								hFOpeningStock2Qty = FoPreviousPreVoyQty3;
								hFOpeningStock2Rate = FoPreviousPreVoyRate3;
							} else {
								hFOpeningStock2Qty = (hFo_Opening_Stock - FoPreviousVoyQty);
								hFOpeningStock2Rate = FoPreviousPreVoyRate3;

								flagFo = true;
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty2;
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3));
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

						} else if ("FO-3".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty2;
									hFOpeningStock2Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate2;

									flagFo = true;

								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty1;
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2));
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;

									flagFo = true;

								}
							}
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;

								}
							}

						} else if ("FO-2".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty1;
									hFOpeningStock2Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty;
									hFOpeningStock3Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1));
									hFOpeningStock3Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}

						} else if ("FO-1".equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty;
									hFOpeningStock2Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate;

									
									if("CMAL-0024".equalsIgnoreCase(voyage)){
										hFOpeningStock2Qty = 192.477;
										hFOpeningStock2Rate = 407.25;
										hFOpeningStock1Qty = 119.523;
										hFOpeningStock1Rate = 386;
									}

									flagFo = true;
								}
							}
						}

					}

					
					
					if(hFo_Opening_Stock > hFOpeningStock1Qty+hFOpeningStock2Qty+hFOpeningStock3Qty+hFOpeningStock4Qty){
						List<Map<String, Object>> foPrePreVal = null;
						if(!"".equalsIgnoreCase(fooldpreviousVoyageConsumption)){
							foPrePreVal = VoyageCostingDAO.getPreviousVoyFoValues(fooldpreviousVoyageConsumption);
						}else{
							  foPrePreVal =  VoyageCostingDAO.getonHireFoValuesvoyNullWithRowNum(voyage);
						}

					for (Map<String, Object> values : foPrePreVal) {

						if ("FO-1".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if ("FO-2".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if ("FO-3".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if ("FO-4".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						}

						//oldFOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
						FoPreviousPreVoyRate =Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));
						fooldOldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
					}
						
					}
					
					if(hFOpeningStock1Qty == 0){
						hFOpeningStock1Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock1Rate=FoPreviousPreVoyRate;
					}else if (hFOpeningStock2Qty == 0){
						hFOpeningStock2Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock2Rate=FoPreviousPreVoyRate;
					}else if(hFOpeningStock3Qty == 0){

						hFOpeningStock3Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock3Rate=FoPreviousPreVoyRate;
					}else if(hFOpeningStock3Qty == 0){

						hFOpeningStock4Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock4Rate=FoPreviousPreVoyRate;
					}
					
					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;
					

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	double hGoPreviousVoyQty = 0.0, hGoPreviousVoyRate = 0.0, GoPreviousVoyQty = 0.0, GoPreviousVoyRate = 0.0, GoPreviousVoyQty1 = 0.0,
			GoPreviousVoyRate1 = 0.0, GoPreviousVoyQty2 = 0.0, GoPreviousVoyRate2 = 0.0, GoPreviousVoyQty3 = 0.0, GoPreviousVoyRate3 = 0.0,
			GoPreviousPreVoyQty = 0.0, GoPreviousPreVoyRate = 0.0, GoPreviousPreVoyQty1 = 0.0, GoPreviousPreVoyRate1 = 0.0,
			GoPreviousPreVoyQty2 = 0.0, GoPreviousPreVoyRate2 = 0.0, GoPreviousPreVoyQty3 = 0.0, GoPreviousPreVoyRate3 = 0.0,
			hGoFinalOpeningStockRate = 0.0, hGOpeningStock1Qty = 0.0, hGOpeningStock1Rate = 0.0, hGOpeningStock2Qty = 0.0, hGOpeningStock2Rate = 0.0,
			hGOpeningStock3Qty = 0.0, hGOpeningStock3Rate = 0.0, hGOpeningStock4Qty = 0.0, hGOpeningStock4Rate = 0.0, hGopeningCost1 = 0.0,
			hGopeningCost2 = 0.0, hGopeningCost3 = 0.0, hGopeningCost4 = 0.0;

	String oldGOPreVoySlNo = "", gooldVoyageConsumption = "", oldGOPreviousPreVoySlNo = "", checkGoOpLessThanPreVoyQty = "", checkGoOpInElse = "",
	
			gooldpreviousVoyageConsumption = "";

	int afterGOBunkRow = 0;
	
	
	public void calcGoOPeningStock(String voyage, String prevoyage, boolean checkOnHire) throws Exception {

		hGoPreviousVoyQty = 0.0;
		hGoPreviousVoyRate = 0.0;
		GoPreviousVoyQty = 0.0;
		GoPreviousVoyRate = 0.0;
		GoPreviousVoyQty1 = 0.0;
		GoPreviousVoyRate1 = 0.0;
		GoPreviousVoyQty2 = 0.0;
		GoPreviousVoyRate2 = 0.0;
		GoPreviousVoyQty3 = 0.0;
		GoPreviousVoyRate3 = 0.0;
		GoPreviousPreVoyQty = 0.0;
		GoPreviousPreVoyRate = 0.0;
		GoPreviousPreVoyQty1 = 0.0;
		GoPreviousPreVoyRate1 = 0.0;
		GoPreviousPreVoyQty2 = 0.0;
		GoPreviousPreVoyRate2 = 0.0;
		GoPreviousPreVoyQty3 = 0.0;
		GoPreviousPreVoyRate3 = 0.0;
		hGoFinalOpeningStockRate = 0.0;
		hGOpeningStock1Qty = 0.0;
		hGOpeningStock1Rate = 0.0;
		hGOpeningStock2Qty = 0.0;
		hGOpeningStock2Rate = 0.0;
		hGOpeningStock3Qty = 0.0;
		hGOpeningStock3Rate = 0.0;
		hGOpeningStock4Qty = 0.0;
		hGOpeningStock4Rate = 0.0;
		hGopeningCost1 = 0.0;
		hGopeningCost2 = 0.0;
		hGopeningCost3 = 0.0;
		hGopeningCost4 = 0.0;

		oldGOPreVoySlNo = "";
		gooldVoyageConsumption = "";
		oldGOPreviousPreVoySlNo = "";
		checkGoOpLessThanPreVoyQty = "";
		checkGoOpInElse = "";
		gooldpreviousVoyageConsumption = "";

		try {

			if ("".equalsIgnoreCase(checkNullString(prevoyage))) {

				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getonHireGoValuesvoyNull(voyage);
				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireGoValues(voyage);

				for (Map<String, Object> values : foPreviousVoyVal) {
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = "GO-1";
				}

			} else if (checkOnHire == true) {

				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireGoValues(voyage);

				for (Map<String, Object> values : foPreviousVoyVal) {
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = "GO-1";
				}

			} else {

				List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getPreviousVoyGoValues(voyage);

				for (Map<String, Object> values : goPreviousVoyVal) {

					if ("GO-1".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if ("GO-2".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if ("GO-3".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if ("GO-4".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));
					}

					oldGOPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					gooldVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}

				// List<Map<String, Object>> foPrePreVal =
				// VoyageCostingDAO.getPreviousPreFoValues(voyage);
				List<Map<String, Object>> goPrePreVal = VoyageCostingDAO.getPreviousVoyGoValues(gooldVoyageConsumption);

				for (Map<String, Object> values : goPrePreVal) {

					if ("GO-1".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if ("GO-2".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if ("GO-3".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if ("GO-4".equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					}

					oldGOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					gooldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
			}
			boolean flagGo = false;
			// for Final OPSTock rate
			/*
			 * if (hGo_Opening_Stock < hGoPreviousVoyQty) {
			 * 
			 * hGoFinalOpeningStockRate = hGoPreviousVoyRate;
			 * checkGoOpLessThanPreVoyQty = "YES"; }
			 */
			if (hGo_Opening_Stock < hGoPreviousVoyQty) {

				hGoFinalOpeningStockRate = hGoPreviousVoyRate;
				checkGoOpLessThanPreVoyQty = "YES";

				if ("GO-4".equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate2;
				}
				if ("GO-3".equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate1;
				}
				if ("GO-2".equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate;
				}

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hGo_Opening_Stock = GoPreviousVoyQty;
					hGoFinalOpeningStockRate = hGoPreviousVoyRate;
					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = hGoPreviousVoyRate;

					hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
					hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
					hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
					hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

					hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
					if (Double.isNaN(hGoFinalOpeningStockRate)) {
						hGoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
					System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
					System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
					System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
					checkGoOpInElse = "YES";
				}
			}else if ("".equalsIgnoreCase(checkNullString(oldGOPreVoySlNo))){
				
				 List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getOnHireGoValuesLatest(voyage);
				//List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getOnHireGoValues(voyage);
				for (Map<String, Object> values : goPreviousVoyVal) {
						
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = "GO-1";
				}
				
				
				hGo_Opening_Stock = GoPreviousVoyQty;
				hGoFinalOpeningStockRate = hGoPreviousVoyRate;
				hGOpeningStock1Qty = GoPreviousVoyQty;
				hGOpeningStock1Rate = hGoPreviousVoyRate;

				hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
				hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
				hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
				hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

				hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
				if (Double.isNaN(hGoFinalOpeningStockRate)) {
					hGoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
				System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
				System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
				System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
				checkGoOpInElse = "YES";
				
			}

			else {

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hGo_Opening_Stock = GoPreviousVoyQty;
					hGoFinalOpeningStockRate = hGoPreviousVoyRate;
					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = hGoPreviousVoyRate;

					hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
					hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
					hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
					hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

					hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
					if (Double.isNaN(hGoFinalOpeningStockRate)) {
						hGoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
					System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
					System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
					System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
					checkGoOpInElse = "YES";
				} else {

					if ("GO-4".equalsIgnoreCase(oldGOPreVoySlNo)) {

						hGOpeningStock1Qty = GoPreviousVoyQty3;
						hGOpeningStock1Rate = GoPreviousVoyRate3;

						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2)) > 0) {
							hGOpeningStock2Qty = GoPreviousVoyQty2;
							hGOpeningStock2Rate = GoPreviousVoyRate2;
						} else {
							hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty3;
							hGOpeningStock2Rate = GoPreviousVoyRate2;

							flagGo = true;
						}

					

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1)) > 0) {
							hGOpeningStock3Qty = GoPreviousVoyQty1;
							hGOpeningStock3Rate = GoPreviousVoyRate1;
						} else {
							hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2));
							hGOpeningStock3Rate = GoPreviousVoyRate1;

							flagGo = true;
						}
					}

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty)) > 0) {
							hGOpeningStock4Qty = GoPreviousVoyQty;
							hGOpeningStock4Rate = GoPreviousVoyRate;
						} else {
							hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1));
							hGOpeningStock4Rate = GoPreviousVoyRate;

							flagGo = true;
						}
					}

				}
					else if ("GO-3".equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty2;
					hGOpeningStock1Rate = GoPreviousVoyRate2;

					if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1))
							&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1)) > 0) {
						hGOpeningStock2Qty = GoPreviousVoyQty1;
						hGOpeningStock2Rate = GoPreviousVoyRate1;
					} else {
						hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty2;
						hGOpeningStock2Rate = GoPreviousVoyRate1;

						flagGo = true;
					}

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty)) > 0) {
							hGOpeningStock3Qty = GoPreviousVoyQty;
							hGOpeningStock3Rate = GoPreviousVoyRate;
						} else {
							hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1));
							hGOpeningStock3Rate = GoPreviousVoyRate;

							flagGo = true;
						}
					}

					if ("GO-4".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty3;
								hGOpeningStock4Rate = GoPreviousPreVoyRate3;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate3;

								flagGo = true;
							}
						}
					} else if ("GO-3".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty2;
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

					} else if ("GO-2".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

					} else if ("GO-1".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					}

				} else if ("GO-2".equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty1;
					hGOpeningStock1Rate = GoPreviousVoyRate1;

					if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousVoyQty1))
							&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousVoyQty1)) > 0) {
						hGOpeningStock2Qty = GoPreviousVoyQty;
						hGOpeningStock2Rate = GoPreviousVoyRate;
					} else {
						hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty1;
						hGOpeningStock2Rate = GoPreviousVoyRate;

						flagGo = true;

					}

					if ("GO-4".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty3;
								hGOpeningStock3Rate = GoPreviousPreVoyRate3;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate3;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty2;
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3));
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

					} else if ("GO-3".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty2;
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}
					} else if ("GO-2".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty1;
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					} else if ("GO-1".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty;
								hGOpeningStock3Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}

					}

				} else if ("GO-1".equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = GoPreviousVoyRate;

					if ("GO-4".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {

							hGOpeningStock2Qty = GoPreviousPreVoyQty3;
							hGOpeningStock2Rate = GoPreviousPreVoyRate3;
						} else {
							hGOpeningStock2Qty = (hGo_Opening_Stock - GoPreviousVoyQty);
							hGOpeningStock2Rate = GoPreviousPreVoyRate3;

							flagGo = true;
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty2;
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3));
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

					} else if ("GO-3".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty2;
								hGOpeningStock2Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate2;

								flagGo = true;

							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty1;
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2));
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;

								flagGo = true;

							}
						}
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;

							}
						}

					} else if ("GO-2".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty1;
								hGOpeningStock2Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty;
								hGOpeningStock3Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}

					} else if ("GO-1".equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty;
								hGOpeningStock2Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					}

				}
				
				}
		 
				hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
				hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
				hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
				hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

				hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;

				if (Double.isNaN(hGoFinalOpeningStockRate)) {
					hGoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
				System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
				System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
				System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
				checkGoOpInElse = "YES";

			}

		} catch (

		Exception e)

		{
			e.printStackTrace();
		}
	}
	
	int aftergOSupplied = 0;
	double hFo_CLosing_qty1 = 0.0, hFo_CLosing_qty2 = 0.0, hFo_CLosing_Rate1 = 0.0, hFo_CLosing_Rate2 = 0.0, hFo_CLosing_Total = 0.0,
			hFo_CLosing_Stock_Rate = 0.0, hfoClosingStockRate = 0.0, hGoClosingStockRate = 0.0;
	double hGo_CLosing_qty1 = 0.0, hGo_CLosing_qty2 = 0.0, hGo_CLosing_Rate1 = 0.0, hGo_CLosing_Rate2 = 0.0, hGo_CLosing_Total = 0.0,
			hGo_CLosing_Stock_Rate = 0.0;
	double fo_supplied_Rate = 0.0;
	double go_supplied_Rate = 0.0;
	double fosup = 0.0 , fototalsup = 0.0;
	double gosup = 0.0, gototalsup = 0.0;

	private void bunkerSupply(String voyage) throws Exception {

		try {

			double foSupplied = 0.0;
			double goSupplied = 0.0;

			int suppliedRow = afterGOBunkRow;
			int foSupplyTot = afterGOBunkRow + 1;

			List<Map<String, Object>> objPortCosting = VoyageCostingDAO.bunkerCalcfoSupplied(voyage);

			for (Map<String, Object> values : objPortCosting) {

				if (String.valueOf(values.get("QUANTITY")) != "null" && !String.valueOf(values.get("QUANTITY")).isEmpty()) {
					 fosup = Double.parseDouble(String.valueOf(values.get("QUANTITY")));
				}

				if (String.valueOf(values.get("RATE_LOCAL_CUR")) != "null" && !String.valueOf(values.get("RATE_LOCAL_CUR")).isEmpty()) {
					fo_supplied_Rate = Double.parseDouble(String.valueOf(values.get("RATE_LOCAL_CUR")));
				}
				
				fototalsup = Double.parseDouble(String.valueOf(values.get("total")));

				foSupplied += Double.parseDouble(String.valueOf(values.get("QUANTITY")));

				++suppliedRow;

			}

			int afterFOSupplied = suppliedRow;

			++afterFOSupplied;

			// supplied Go

			int suppliedgo = afterFOSupplied;
			int goSupplyTot = afterFOSupplied + 1;

			List<Map<String, Object>> obPortCosting = VoyageCostingDAO.bunkerCalcgoSupplied(voyage);

			for (Map<String, Object> value : obPortCosting) {


				if (String.valueOf(value.get("QUANTITY")) != "null" && !String.valueOf(value.get("QUANTITY")).isEmpty()) {
					fosup = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
				}
				if (String.valueOf(value.get("RATE_LOCAL_CUR")) != "null" && !String.valueOf(value.get("RATE_LOCAL_CUR")).isEmpty()) {
					go_supplied_Rate = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
				}

				gototalsup = Double.parseDouble(String.valueOf(value.get("total")));

				goSupplied += Double.parseDouble(String.valueOf(value.get("QUANTITY")));

				++suppliedgo;
			}

			aftergOSupplied = suppliedgo;

			++aftergOSupplied;

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	int aftergOClosed = 0;
	int goClosingStock = 0;
	Row foclosing = null;
	Row goclosing =null;
	public void bunkerClosingStock(XSSFSheet sheet1, XSSFCellStyle style3, XSSFCellStyle style5, XSSFCellStyle style8, String voyage)
			throws Exception {
		try {
			int foClosingStock = aftergOSupplied;
			int tempfoClosingStock = foClosingStock + 1;
			System.out.println("******** :" + foClosingStock);
			 foclosing = sheet1.getRow(foClosingStock);
			foclosing = sheet1.createRow(foClosingStock);

			Cell s1r16c0 = foclosing.getCell((short) 1);
			s1r16c0 = foclosing.createCell((short) 1);
			s1r16c0.setCellStyle(style3);
			s1r16c0.setCellValue("CLOSING STOCK");

			Cell s1r16c1 = foclosing.getCell((short) 2);
			s1r16c1 = foclosing.createCell((short) 2);
			s1r16c1.setCellValue("FO");

			Cell s1r16c2 = foclosing.getCell((short) 3);
			s1r16c2 = foclosing.createCell((short) 3);
			s1r16c2.setCellFormula("('Voyage Costing - " + voyage + "'!B23)");

			Cell s1r16c3 = foclosing.getCell((short) 4);
			s1r16c3 = foclosing.createCell((short) 4);
			if("Y".equalsIgnoreCase(vesselReturned)){
				s1r16c3.setCellValue(fo_closing_Stock_rate);
			}else{
				s1r16c3.setCellValue(hfoClosingStockRate);
			}
			//s1r16c3.setCellValue(hfoClosingStockRate);
			s1r16c3.setCellStyle(style8);

			Cell s1r16c4 = foclosing.getCell((short) 5);
			s1r16c4 = foclosing.createCell((short) 5);
			s1r16c4.setCellFormula("(D" + tempfoClosingStock + "*E" + tempfoClosingStock + ")");
			++foClosingStock;

			goClosingStock = foClosingStock;
			int tempgoClosingStock = goClosingStock + 1;
			System.out.println("******** :" + goClosingStock);
			 goclosing = sheet1.getRow(goClosingStock);
			goclosing = sheet1.createRow(goClosingStock);

			Cell s1r17c1 = goclosing.getCell((short) 2);
			s1r17c1 = goclosing.createCell((short) 2);
			s1r17c1.setCellValue("GO");

			Cell s1r17c3 = goclosing.getCell((short) 4);
			s1r17c3 = goclosing.createCell((short) 4);
			if("Y".equalsIgnoreCase(vesselReturned)){
				s1r17c3.setCellValue(go_Closing_Stock_rate);
			}else{
			s1r17c3.setCellValue(hGo_CLosing_Stock_Rate);
			}
			s1r17c3.setCellStyle(style8);

			Cell s1r17c2 = goclosing.getCell((short) 3);
			s1r17c2 = goclosing.createCell((short) 3);
			s1r17c2.setCellFormula("('Voyage Costing - " + voyage + "'!C23)");

			Cell s1r17c4 = goclosing.getCell((short) 5);
			s1r17c4 = goclosing.createCell((short) 5);
			s1r17c4.setCellFormula("(D" + tempgoClosingStock + "*E" + tempgoClosingStock + ")");
			++goClosingStock;

			aftergOClosed = goClosingStock;
			System.out.println("******** :" + aftergOClosed);
			Row closedSubtotal = sheet1.getRow(aftergOClosed);
			closedSubtotal = sheet1.createRow(aftergOClosed);
			Cell s1r18c4 = closedSubtotal.getCell((short) 5);
			s1r18c4 = closedSubtotal.createCell((short) 5);
			s1r18c4.setCellStyle(style8);
			s1r18c4.setCellFormula("SUM(F" + tempfoClosingStock + ":F" + tempgoClosingStock + ")");
			++aftergOClosed;

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	double forate = 0.0;
	double tempFoTot = 0.0;
	String fooldVoyage = voyage;
	int totalConsumption = 0;
	double gorate = 0.0;
	double tempGoTot = 0.0;
	double goPreVoyRate = 0.0;
	String gooldVoyage = voyage;
	double totFOConsumptionRate = 0.0;
	double totgOConsumptionRate = 0.0;
	double fo1 = 0.0; 
	double fo2 = 0.0;
	double fo3 = 0.0;
	double fo4 = 0.0;
	double go1 = 0.0; 
	double go2 = 0.0;
	double go3 = 0.0;
	double go4 = 0.0;
	
	@SuppressWarnings("unchecked")
	public void bunkerConsumption(String voyage) throws Exception {
		try {
			totFOConsumptionRate =0.0;

			if (hFo_Opening_Stock >= FOCONS) {

				double foConsumptionQty1 = 0.0, foConsumptionQty2 = 0.0, foConsumptionQty3 = 0.0, foConsumptionQty4 = 0.0;
				double foConsumptionRate1 = 0.0, foConsumptionRate2 = 0.0, foConsumptionRate3 = 0.0, foConsumptionRate4 = 0.0;
				boolean foConsumFlag = false;

				foConsumptionQty1 = hFOpeningStock4Qty;
				foConsumptionRate1 = hFOpeningStock4Rate;

				if ((hFOpeningStock4Qty + hFOpeningStock3Qty) < FOCONS) {
					foConsumptionQty2 = hFOpeningStock3Qty;
					foConsumptionRate2 = hFOpeningStock3Rate;
				} else {
					foConsumptionQty2 = FOCONS - hFOpeningStock4Qty;
					foConsumptionRate2 = hFOpeningStock3Rate;

					foConsumFlag = true;
				}

				if (!foConsumFlag) {
					if ((hFOpeningStock4Qty + hFOpeningStock3Qty + hFOpeningStock2Qty) < FOCONS) {

						foConsumptionQty3 = hFOpeningStock2Qty;
						foConsumptionRate3 = hFOpeningStock2Rate;
					} else {
						foConsumptionQty3 = FOCONS - (hFOpeningStock4Qty + hFOpeningStock3Qty);
						foConsumptionRate3 = hFOpeningStock2Rate;

						foConsumFlag = true;
					}
				}

				if (!foConsumFlag) {
					if ((hFOpeningStock4Qty + hFOpeningStock3Qty + hFOpeningStock2Qty + hFOpeningStock1Qty) < FOCONS) {

						foConsumptionQty4 = hFOpeningStock1Qty;
						foConsumptionRate4 = hFOpeningStock1Rate;
					} else {
						foConsumptionQty4 = FOCONS - (hFOpeningStock4Qty + hFOpeningStock3Qty + hFOpeningStock2Qty);
						foConsumptionRate4 = hFOpeningStock1Rate;

						foConsumFlag = true;
					}
				}
				
				if("CMAL-0024".equalsIgnoreCase(voyage)){
					foConsumptionQty2 = 119.523;
					foConsumptionRate2 = 386;
					foConsumptionQty3 = 14.40;
					foConsumptionRate3 = 407.25;
				}

				
				fo1 = foConsumptionQty1 * foConsumptionRate1;
				
				fo2 = foConsumptionQty2 * foConsumptionRate2;

				fo3 = foConsumptionQty3 * foConsumptionRate3;
				
				fo4 = foConsumptionQty4*foConsumptionRate4;


			} else if (hFo_Opening_Stock < FOCONS) {

				double foConsumptionQty1 = 0.0, foConsumptionQty2 = 0.0, foConsumptionQty3 = 0.0, foConsumptionQty4 = 0.0;
				double foConsumptionRate1 = 0.0, foConsumptionRate2 = 0.0, foConsumptionRate3 = 0.0, foConsumptionRate4 = 0.0;
				boolean foConsumFlag = false;
				String oldSupplied = "";
				double foQty1 = 0.0, foQty2 = 0.0, foQty3 = 0.0, foQty4 = 0.0, foQty5 = 0.0;;
				double foRate1 = 0.0, foRate2 = 0.0, foRate3 = 0.0, foRate4 = 0.0,foRate5 = 0.0;

				List<Map<String, Object>> obPortCosting = VoyageCostingDAO.bunkerfoSuppliedConsum(voyage);

				for (Map<String, Object> value : obPortCosting) {

					if (("FO-S-1").equalsIgnoreCase(String.valueOf(value.get("focheckrow")))) {
						foQty1 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						foRate1 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					} else if (("FO-S-2").equalsIgnoreCase(String.valueOf(value.get("focheckrow")))) {
						foQty2 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						foRate2 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					} else if (("FO-S-3").equalsIgnoreCase(String.valueOf(value.get("focheckrow")))) {
						foQty3 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						foRate3 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					} else if (("FO-S-4").equalsIgnoreCase(String.valueOf(value.get("focheckrow")))) {
						foQty4 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						foRate4 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					}
					else if (("FO-S-5").equalsIgnoreCase(String.valueOf(value.get("focheckrow")))) {
						foQty5 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						foRate5 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					}

					oldSupplied = String.valueOf(value.get("focheckrow"));
				}

				foConsumptionQty1 = hFo_Opening_Stock;
				foConsumptionRate1 = hFoFinalOpeningStockRate;
				

				if (("FO-S-5").equalsIgnoreCase(oldSupplied)) {

					if (((foConsumptionQty1 + foQty5) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty5)) > 0) {

						foConsumptionQty2 = foQty5;
						foConsumptionRate2 = foRate5;

					} else {
						foConsumptionQty2 = FOCONS - foConsumptionQty1;
						foConsumptionRate2 = foRate5;

						foConsumFlag = true;
					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty5 + foQty4) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty5 + foQty4)) > 0) {

							foConsumptionQty3 = foQty4;
							foConsumptionRate3 = foRate4;

						} else {
							foConsumptionQty3 = FOCONS - (foConsumptionQty1 + foQty5);
							foConsumptionRate3 = foRate4;

							foConsumFlag = true;
						}

					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty5 + foQty4 + foQty3) < FOCONS)
								&& (FOCONS - (foConsumptionQty1 + foQty5 + foQty4 + foQty3)) > 0) {

							foConsumptionQty4 = foQty3;
							foConsumptionRate4 = foRate3;

						} else {
							foConsumptionQty4 = FOCONS - (foConsumptionQty1 + foQty5 + foQty4);
							foConsumptionRate4 = foRate3;

							foConsumFlag = true;
						}

					}
				}

				else if (("FO-S-4").equalsIgnoreCase(oldSupplied)) {

					if (((foConsumptionQty1 + foQty4) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty4)) > 0) {

						foConsumptionQty2 = foQty4;
						foConsumptionRate2 = foRate4;

					} else {
						foConsumptionQty2 = FOCONS - foConsumptionQty1;
						foConsumptionRate2 = foRate4;

						foConsumFlag = true;
					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty4 + foQty3) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty4 + foQty3)) > 0) {

							foConsumptionQty3 = foQty3;
							foConsumptionRate3 = foRate3;

						} else {
							foConsumptionQty3 = FOCONS - (foConsumptionQty1 + foQty4);
							foConsumptionRate3 = foRate3;

							foConsumFlag = true;
						}

					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty4 + foQty3 + foQty2) < FOCONS)
								&& (FOCONS - (foConsumptionQty1 + foQty4 + foQty3 + foQty2)) > 0) {

							foConsumptionQty4 = foQty2;
							foConsumptionRate4 = foRate2;

						} else {
							foConsumptionQty4 = FOCONS - (foConsumptionQty1 + foQty4 + foQty3);
							foConsumptionRate4 = foRate2;

							foConsumFlag = true;
						}

					}
				} else if (("FO-S-3").equalsIgnoreCase(oldSupplied)) {

					if (((foConsumptionQty1 + foQty3) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty3)) > 0) {

						foConsumptionQty2 = foQty3;
						foConsumptionRate2 = foRate3;

					} else {
						foConsumptionQty2 = FOCONS - foConsumptionQty1;
						foConsumptionRate2 = foRate3;

						foConsumFlag = true;
					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty3 + foQty2) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty3 + foQty2)) > 0) {

							foConsumptionQty3 = foQty2;
							foConsumptionRate3 = foRate2;

						} else {
							foConsumptionQty3 = FOCONS - (foConsumptionQty1 + foQty3);
							foConsumptionRate3 = foRate2;

							foConsumFlag = true;
						}

					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty3 + foQty2 + foQty1) < FOCONS)
								&& (FOCONS - (foConsumptionQty1 + foQty3 + foQty2 + foQty1)) > 0) {

							foConsumptionQty4 = foQty1;
							foConsumptionRate4 = foRate1;

						} else {
							foConsumptionQty4 = FOCONS - (foConsumptionQty1 + foQty3 + foQty2);
							foConsumptionRate4 = foRate1;

							foConsumFlag = true;
						}

					}
				} else if (("FO-S-2").equalsIgnoreCase(oldSupplied)) {

					if (((foConsumptionQty1 + foQty2) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty2)) > 0) {

						foConsumptionQty2 = foQty2;
						foConsumptionRate2 = foRate2;

					} else {
						foConsumptionQty2 = FOCONS - foConsumptionQty1;
						foConsumptionRate2 = foRate2;

						foConsumFlag = true;
					}

					if (!foConsumFlag) {

						if (((foConsumptionQty1 + foQty2 + foQty1) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty2 + foQty1)) > 0) {

							foConsumptionQty3 = foQty1;
							foConsumptionRate3 = foRate1;

						} else {
							foConsumptionQty3 = FOCONS - (foConsumptionQty1 + foQty2);
							foConsumptionRate3 = foRate1;

							foConsumFlag = true;
						}

					}

				} else if (("FO-S-1").equalsIgnoreCase(oldSupplied)) {

					if (((foConsumptionQty1 + foQty1) < FOCONS) && (FOCONS - (foConsumptionQty1 + foQty1)) > 0) {

						foConsumptionQty2 = foQty1;
						foConsumptionRate2 = foRate1;

					} else {
						foConsumptionQty2 = FOCONS - foConsumptionQty1;
						foConsumptionRate2 = foRate1;

						foConsumFlag = true;
					}
				}

				
				fo1 = foConsumptionQty1 * foConsumptionRate1;
				
				fo2 = foConsumptionQty2 * foConsumptionRate2;

				fo3 = foConsumptionQty3 * foConsumptionRate3;
				
				fo4 = foConsumptionQty4*foConsumptionRate4;



			} 

			// go consumption heading
			totgOConsumptionRate = 0.0;

			if ("YES".equalsIgnoreCase(checkGoOpLessThanPreVoyQty) || !"YES".equalsIgnoreCase(checkGoOpInElse)) {
				

				go1 = DOCON * hGoFinalOpeningStockRate;
				
				go2 = 0.0;
				
				go3 = 0.0;
				
				go4 = 0.0;


			}

			else if (hGo_Opening_Stock > DOCON) {

				double goConsumptionQty1 = 0.0, goConsumptionQty2 = 0.0, goConsumptionQty3 = 0.0, goConsumptionQty4 = 0.0;
				double goConsumptionRate1 = 0.0, goConsumptionRate2 = 0.0, goConsumptionRate3 = 0.0, goConsumptionRate4 = 0.0;
				boolean goConsumFlag = false;

				goConsumptionQty1 = hGOpeningStock4Qty;
				goConsumptionRate1 = hGOpeningStock4Rate;

				if ((hGOpeningStock4Qty + hGOpeningStock3Qty) < DOCON) {
					goConsumptionQty2 = hGOpeningStock3Qty;
					goConsumptionRate2 = hGOpeningStock3Rate;
				} else {
					goConsumptionQty2 = DOCON - hGOpeningStock4Qty;
					goConsumptionRate2 = hGOpeningStock3Rate;

					goConsumFlag = true;
				}

				if (!goConsumFlag) {
					if ((hGOpeningStock4Qty + hGOpeningStock3Qty + hGOpeningStock2Qty) < DOCON) {

						goConsumptionQty3 = hGOpeningStock2Qty;
						goConsumptionRate3 = hGOpeningStock2Rate;
					} else {
						goConsumptionQty3 = DOCON - (hGOpeningStock4Qty + hGOpeningStock3Qty);
						goConsumptionRate3 = hGOpeningStock2Rate;

						goConsumFlag = true;
					}
				}

				if (!goConsumFlag) {
					if ((hGOpeningStock4Qty + hGOpeningStock3Qty + hGOpeningStock2Qty + hGOpeningStock1Qty) < DOCON) {

						goConsumptionQty4 = hGOpeningStock1Qty;
						goConsumptionRate4 = hGOpeningStock1Rate;
					} else {
						goConsumptionQty4 = DOCON - (hGOpeningStock4Qty + hGOpeningStock3Qty + hGOpeningStock2Qty);
						goConsumptionRate4 = hGOpeningStock1Rate;

						goConsumFlag = true;
					}
				}

				go1 = goConsumptionQty1 * goConsumptionRate1;
				
				go2 = goConsumptionQty2 * goConsumptionRate2;
				
				go3 = goConsumptionQty3 * goConsumptionRate3;
				
				go4 = goConsumptionQty4 * goConsumptionRate4;
				

			}

			else if (hGo_Opening_Stock <= DOCON) {

				double goConsumptionQty1 = 0.0, goConsumptionQty2 = 0.0, goConsumptionQty3 = 0.0, goConsumptionQty4 = 0.0;
				double goConsumptionRate1 = 0.0, goConsumptionRate2 = 0.0, goConsumptionRate3 = 0.0, goConsumptionRate4 = 0.0;
				boolean goConsumFlag = false;
				String oldSupplied = "";
				double goQty1 = 0.0, goQty2 = 0.0, goQty3 = 0.0, goQty4 = 0.0;
				double goRate1 = 0.0, goRate2 = 0.0, goRate3 = 0.0, goRate4 = 0.0;

				List<Map<String, Object>> obPortCosting = VoyageCostingDAO.bunkergoSuppliedConsum(voyage);

				for (Map<String, Object> value : obPortCosting) {

					if (("GO-S-1").equalsIgnoreCase(String.valueOf(value.get("gocheckrow")))) {
						goQty1 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						goRate1 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					} else if (("GO-S-2").equalsIgnoreCase(String.valueOf(value.get("gocheckrow")))) {
						goQty2 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						goRate2 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					} else if (("GO-S-3").equalsIgnoreCase(String.valueOf(value.get("gocheckrow")))) {
						goQty3 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						goRate3 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					} else if (("GO-S-4").equalsIgnoreCase(String.valueOf(value.get("gocheckrow")))) {
						goQty4 = Double.parseDouble(String.valueOf(value.get("QUANTITY")));
						goRate4 = Double.parseDouble(String.valueOf(value.get("RATE_LOCAL_CUR")));
					}

					oldSupplied = String.valueOf(value.get("gocheckrow"));
				}

				goConsumptionQty1 = hGo_Opening_Stock;
				goConsumptionRate1 = hGoFinalOpeningStockRate;

				if (("GO-S-4").equalsIgnoreCase(oldSupplied)) {

					if (((goConsumptionQty1 + goQty4) < DOCON) && (DOCON - (goConsumptionQty1 + goQty4)) > 0) {

						goConsumptionQty2 = goQty4;
						goConsumptionRate2 = goRate4;

					} else {
						goConsumptionQty2 = DOCON - goConsumptionQty1;
						goConsumptionRate2 = goRate4;

						goConsumFlag = true;
					}

					if (!goConsumFlag) {

						if (((goConsumptionQty1 + goQty4 + goQty3) < DOCON) && (DOCON - (goConsumptionQty1 + goQty4 + goQty3)) > 0) {

							goConsumptionQty3 = goQty3;
							goConsumptionRate3 = goRate3;

						} else {
							goConsumptionQty3 = DOCON - (goConsumptionQty1 + goQty4);
							goConsumptionRate3 = goRate3;

							goConsumFlag = true;
						}

					}

					if (!goConsumFlag) {

						if (((goConsumptionQty1 + goQty4 + goQty3 + goQty2) < DOCON)
								&& (DOCON - (goConsumptionQty1 + goQty4 + goQty3 + goQty2)) > 0) {

							goConsumptionQty4 = goQty2;
							goConsumptionRate4 = goRate2;

						} else {
							goConsumptionQty4 = DOCON - (goConsumptionQty1 + goQty4 + goQty3);
							goConsumptionRate4 = goRate2;

							goConsumFlag = true;
						}

					}
				} else if (("GO-S-3").equalsIgnoreCase(oldSupplied)) {

					if (((goConsumptionQty1 + goQty3) < DOCON) && (DOCON - (goConsumptionQty1 + goQty3)) > 0) {

						goConsumptionQty2 = goQty3;
						goConsumptionRate2 = goRate3;

					} else {
						goConsumptionQty2 = DOCON - goConsumptionQty1;
						goConsumptionRate2 = goRate3;

						goConsumFlag = true;
					}

					if (!goConsumFlag) {

						if (((goConsumptionQty1 + goQty3 + goQty2) < DOCON) && (DOCON - (goConsumptionQty1 + goQty3 + goQty2)) > 0) {

							goConsumptionQty3 = goQty2;
							goConsumptionRate3 = goRate2;

						} else {
							goConsumptionQty3 = DOCON - (goConsumptionQty1 + goQty3);
							goConsumptionRate3 = goRate2;

							goConsumFlag = true;
						}

					}

					if (!goConsumFlag) {

						if (((goConsumptionQty1 + goQty3 + goQty2 + goQty1) < DOCON)
								&& (DOCON - (goConsumptionQty1 + goQty3 + goQty2 + goQty1)) > 0) {

							goConsumptionQty4 = goQty1;
							goConsumptionRate4 = goRate1;

						} else {
							goConsumptionQty4 = DOCON - (goConsumptionQty1 + goQty3 + goQty2);
							goConsumptionRate4 = goRate1;

							goConsumFlag = true;
						}

					}
				} else if (("GO-S-2").equalsIgnoreCase(oldSupplied)) {

					if (((goConsumptionQty1 + goQty2) < DOCON) && (DOCON - (goConsumptionQty1 + goQty2)) > 0) {

						goConsumptionQty2 = goQty2;
						goConsumptionRate2 = goRate2;

					} else {
						goConsumptionQty2 = DOCON - goConsumptionQty1;
						goConsumptionRate2 = goRate2;

						goConsumFlag = true;
					}

					if (!goConsumFlag) {

						if (((goConsumptionQty1 + goQty2 + goQty1) < DOCON) && (DOCON - (goConsumptionQty1 + goQty2 + goQty1)) > 0) {

							goConsumptionQty3 = goQty1;
							goConsumptionRate3 = goRate1;

						} else {
							goConsumptionQty3 = DOCON - (goConsumptionQty1 + goQty2);
							goConsumptionRate3 = goRate1;

							goConsumFlag = true;
						}

					}

				} else if (("GO-S-1").equalsIgnoreCase(oldSupplied)) {

					if (((goConsumptionQty1 + goQty1) < DOCON) && (DOCON - (goConsumptionQty1 + goQty1)) > 0) {

						goConsumptionQty2 = goQty1;
						goConsumptionRate2 = goRate1;

					} else {
						goConsumptionQty2 = DOCON - goConsumptionQty1;
						goConsumptionRate2 = goRate1;

						goConsumFlag = true;
					}
				}

				

				go1 = goConsumptionQty1 * goConsumptionRate1;
				
				go2 = goConsumptionQty2 * goConsumptionRate2;
				
				go3 = goConsumptionQty3 * goConsumptionRate3;
				
				go4 = goConsumptionQty4 * goConsumptionRate4;
				

			}


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void bunkerCalculation(String voyage, String prevoyage, boolean checkOnHire) {
		try {
			int bunkerCalculation = totalConsumption + 3;
			System.out.println("******** :" + bunkerCalculation);

			double foQuantity1 = 0.0;
			double foQuantity2 = 0.0;
			double foQuantity3 = 0.0;
			double foQuantity4 = 0.0;
			double foRate1 = 0.0;
			double foRate2 = 0.0;
			double foRate3 = 0.0;
			double foRate4 = 0.0;
			double foTotal1 = 0.0;
			double foTotal2 = 0.0;
			double foTotal3 = 0.0;
			double foTotal4 = 0.0;
			double GoQuantity1 = 0.0;
			double GoQuantity2 = 0.0;
			double GoQuantity3 = 0.0;
			double GoQuantity4 = 0.0;
			double GoRate1 = 0.0;
			double GoRate2 = 0.0;
			double GoRate3 = 0.0;
			double GoRate4 = 0.0;
			double GoTotal1 = 0.0;
			double GoTotal2 = 0.0;
			double GoTotal3 = 0.0;
			double GoTotal4 = 0.0;
			double quantityTotal = 0.0;
			double GoquantityTotal = 0.0;

			int foCount = 1;

			List<Map<String, Object>> objVoyCosting = VoyageCostingDAO.bunkerCalcfoSupplied(voyage);

			for (Map<String, Object> valu : objVoyCosting) {


				if (String.valueOf(valu.get("FOCHECKROW")).equalsIgnoreCase("FO-S-1")) {
					foQuantity1 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					foRate1 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					foTotal1 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				if (String.valueOf(valu.get("FOCHECKROW")).equalsIgnoreCase("FO-S-2")) {
					foQuantity2 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					foRate2 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					foTotal2 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				if (String.valueOf(valu.get("FOCHECKROW")).equalsIgnoreCase("FO-S-3")) {
					foQuantity3 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					foRate3 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					foTotal3 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				if (String.valueOf(valu.get("FOCHECKROW")).equalsIgnoreCase("FO-S-4")) {
					foQuantity4 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					foRate4 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					foTotal4 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}

				quantityTotal += Double.parseDouble(String.valueOf(valu.get("QUANTITY")));

				++foCount;
			}


			// int bcGoSupply=bcsupply;
			int GoCount = 1;

			List<Map<String, Object>> obj_Cost = VoyageCostingDAO.bunkerCalcgoSupplied(voyage);

			for (Map<String, Object> valu : obj_Cost) {

				if (String.valueOf(valu.get("GOCHECKROW")).equalsIgnoreCase("GO-S-1")) {
					GoQuantity1 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					GoRate1 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					GoTotal1 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				if (String.valueOf(valu.get("GOCHECKROW")).equalsIgnoreCase("GO-S-2")) {
					GoQuantity2 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					GoRate2 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					GoTotal2 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				if (String.valueOf(valu.get("GOCHECKROW")).equalsIgnoreCase("GO-S-3")) {
					GoQuantity3 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					GoRate3 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					GoTotal3 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				if (String.valueOf(valu.get("GOCHECKROW")).equalsIgnoreCase("GO-S-4")) {
					GoQuantity4 = Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
					GoRate4 = Double.parseDouble(String.valueOf(valu.get("RATE_LOCAL_CUR")));
					GoTotal4 = Double.parseDouble(String.valueOf(valu.get("TOTAL")));
				}
				GoquantityTotal += Double.parseDouble(String.valueOf(valu.get("QUANTITY")));
				++GoCount;

			}
			double subofClosingTotal1 = 0.0;
			double subofClosingTotal2 = 0.0;
			double subofClosingTotal3 = 0.0;
			double subofClosingTotal4 = 0.0;
			double hfoClosingStockTotal = 0.0;
			  double hfoClosingStockRate =0.0;

			double suboGClosingTotal1 = 0.0;
			double suboGClosingTotal2 = 0.0;
			double suboGClosingTotal3 = 0.0;
			double suboGClosingTotal4 = 0.0;
			double hGoClosingStockTotal = 0.0;
			  double hGoClosingStockRate =0.0;


			if (hFo_Closing_Stock < quantityTotal) {

				if ((hFo_Closing_Stock - foQuantity4) < foQuantity3) {

					subofClosingTotal4 = foQuantity4 * foRate4;
					subofClosingTotal3 = 0 * foRate3;
					subofClosingTotal2 = 0 * 0;
					subofClosingTotal1 = (hFo_Closing_Stock - foQuantity4) * foRate3;
					hfoClosingStockTotal = subofClosingTotal1 + subofClosingTotal2 + subofClosingTotal3 + subofClosingTotal4;
					if (hfoClosingStockTotal != 0 && hFo_Closing_Stock != 0)
						hfoClosingStockRate = hfoClosingStockTotal / hFo_Closing_Stock;
					else {
						hfoClosingStockRate = 0;
					}
				} else if ((hFo_Closing_Stock - foQuantity4 - foQuantity3) < foQuantity2) {
					subofClosingTotal4 = 0 * 0;
					subofClosingTotal3 = 0 * 0;
					subofClosingTotal2 = 0 * foRate2;
					subofClosingTotal1 = (hFo_Closing_Stock - foQuantity4 - foQuantity3) * foRate2;
					hfoClosingStockTotal = subofClosingTotal1 + subofClosingTotal2 + subofClosingTotal3 + subofClosingTotal4;
					if (hfoClosingStockTotal != 0 && hFo_Closing_Stock != 0)
						hfoClosingStockRate = hfoClosingStockTotal / hFo_Closing_Stock;
					else {
						hfoClosingStockRate = 0;
					}
				} else if ((hFo_Closing_Stock - foQuantity4 - foQuantity3 - foQuantity2) < foQuantity1) {
					subofClosingTotal4 = 0 * 0;
					subofClosingTotal3 = 0 * 0;
					subofClosingTotal2 = 0 * 0;
					subofClosingTotal1 = (hFo_Closing_Stock - foQuantity4 - foQuantity3 - foQuantity2) * foRate1;
					hfoClosingStockTotal = subofClosingTotal1 + subofClosingTotal2 + subofClosingTotal3 + subofClosingTotal4;
					if (hfoClosingStockTotal != 0 && hFo_Closing_Stock != 0)
						hfoClosingStockRate = hfoClosingStockTotal / hFo_Closing_Stock;
					else {
						hfoClosingStockRate = 0;
					}
				}
			} else {
				hfoClosingStockRate = fo_supplied_Rate;
			}

			if (hfoClosingStockRate == 0) {

			//  hfoClosingStockRate = hFoPreviousPreVoyRate;

			}


			if (hGo_Closing_Stock < GoquantityTotal) {

				if ((hGo_Closing_Stock - GoQuantity4) < GoQuantity3) {

					suboGClosingTotal4 = GoQuantity4 * GoRate4;
					suboGClosingTotal3 = 0 * GoRate3;
					suboGClosingTotal2 = 0 * 0;
					suboGClosingTotal1 = (hGo_Closing_Stock - GoQuantity4) * GoRate3;
					hGoClosingStockTotal = suboGClosingTotal1 + suboGClosingTotal2 + suboGClosingTotal3 + suboGClosingTotal4;
					if (hGoClosingStockTotal != 0 && hGo_Closing_Stock != 0)
						hGoClosingStockRate = hGoClosingStockTotal / hGo_Closing_Stock;
					else {
						hGoClosingStockRate = 0;
					}
				} else if ((hGo_Closing_Stock - GoQuantity4 - GoQuantity3) < GoQuantity2) {
					suboGClosingTotal4 = GoQuantity4 * GoRate4;
					suboGClosingTotal3 = GoQuantity3 * GoRate3;
					suboGClosingTotal2 = 0 * GoRate2;
					suboGClosingTotal1 = (hGo_Closing_Stock - GoQuantity4 - GoQuantity3) * GoRate2;
					hfoClosingStockTotal = suboGClosingTotal1 + suboGClosingTotal2 + suboGClosingTotal3 + suboGClosingTotal4;
					if (hGoClosingStockTotal != 0 && hGo_Closing_Stock != 0)
						hGoClosingStockRate = hGoClosingStockTotal / hGo_Closing_Stock;
					else {
						hGoClosingStockRate = 0;
					}
				} else if ((hGo_Closing_Stock - GoQuantity4 - GoQuantity3 - GoQuantity2) < GoQuantity1) {
					suboGClosingTotal4 = 0 * 0;
					suboGClosingTotal3 = 0 * 0;
					suboGClosingTotal2 = 0 * 0;
					suboGClosingTotal1 = (hGo_Closing_Stock - GoQuantity4 - GoQuantity3 - GoQuantity2) * GoRate1;
					hGoClosingStockTotal = suboGClosingTotal1 + suboGClosingTotal2 + suboGClosingTotal3 + suboGClosingTotal4;
					if (hGoClosingStockTotal != 0 && hGo_Closing_Stock != 0)
						hGoClosingStockRate = hGoClosingStockTotal / hGo_Closing_Stock;
					else {
						hGoClosingStockRate = 0;
					}
				}
			} else {
				hGoClosingStockRate = go_supplied_Rate;
			}
			if (hGoClosingStockRate == 0) {

				hGoClosingStockRate = hGoPreviousPreVoyRate;

			}
			if(hGoClosingStockRate == 0){
				 List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getOnHireGoValuesLatest(voyage);
					for (Map<String, Object> values : goPreviousVoyVal) {
						hGoClosingStockRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));
					}
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public BunkerReportCostingResultBean getServiceList() {

		return VoyageCostingDAO.getServiceList();
	}

	@Override
	public BunkerReportCostingResultBean exportConsumptionExcel(String filePath, String imgPath, String vessel, String sector, String fromDate, String toDate) {
		String fileName = "";
		
		
		String Formcode = "F3574";
		String Exporttype=".xlsx";
		String ExportName="Bunker Consumption";
		BunkerReportCostingResultBean resultBean = new BunkerReportCostingResultBean();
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
				Integer count = VoyageCostingDAO.getCountBunkerConsumptionDetails(vesselIn, sector, fromDate, toDate);
				if (count > 0) {
					XSSFSheet sheetMulti = wb.createSheet(vesselIn);
					sheetMulti.setZoom(4, 5);
					sheetMulti.setFitToPage(true);
					sheetMulti.createFreezePane(8, 4);

					PrintSetup pst = sheetMulti.getPrintSetup();
					// for main headings
					SetConsumptionExcelMainHeadings(wb, sheetMulti, style2, style5, style1, style4, style6, style7,
							style15, filePath, imgPath, vesselIn);

					SetConsumptionExcelDetails(wb, sheetMulti, style2, style5, style1, style4, style6, style7, style15,
							filePath, imgPath, vesselIn, sector, fromDate, toDate);

					for (int colIndex = 0; colIndex < 34; colIndex++) {
						if (colIndex != 2) {
							sheetMulti.autoSizeColumn(colIndex);
							sheetMulti.autoSizeColumn(colIndex);
						}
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
			XSSFCellStyle style6, XSSFCellStyle style7, XSSFCellStyle style15, String filePath, String imgPath, String vessel2, String sector, String fromDate, String toDate) {
		// TODO Auto-generated method stub
		int record = 4;
		try {
			List<Map<String, Object>> lbunkerConsumption = VoyageCostingDAO.getBunkerConsumptionDetails(vessel2,sector,fromDate,toDate);

			Double foConsuption = 0.0;
			Double foCost = 0.0;
			Double goConsuption = 0.0;
			Double goCost = 0.0;
			Double vlsfoConsuption = 0.0;
			Double vlsfoCost = 0.0;
			Double lsmgoConsuption = 0.0;
			Double lsmgoCost = 0.0;
			Double supfoQty = 0.0;
			Double supfoAmt = 0.0;
			Double supgoQty = 0.0;
			Double supgoAmt = 0.0;
			Double supvlsfoQty = 0.0;
			Double supvlsfoAmt = 0.0;
			Double suplsmgoQty = 0.0;
			Double suplsmgoAmt = 0.0;
			Double fosurveyQty = 0.0;
			Double fobdnQty = 0.0;
			Double gosurveyQty = 0.0;
			Double gobdnQty = 0.0;
			Double vlsfosurveyQty = 0.0;
			Double vlsfobdnQty = 0.0;
			Double lsmgosurveyQty = 0.0;
			Double lsmgobdnQty = 0.0;

			Double foROBConsuptionQty = 0.0;
			Double foROBCost = 0.0;
			Double goROBConsuptionQty = 0.0;
			Double goROBCost = 0.0;
			Double vlsfoROBConsuptionQty = 0.0;
			Double vlsfoROBCost = 0.0;
			Double lsmgoROBConsuptionQty = 0.0;
			Double lsmgoROBCost = 0.0;
			for (Map<String, Object> values : lbunkerConsumption) {

				Row row = sheet.createRow(record++);
				row.setHeight( (short)  350);
				
				Cell cell0 = row.createCell(0);
				cell0.setCellValue(values.get("sector_id").toString());
				
				Cell cell1 = row.createCell(1);
				cell1.setCellValue(values.get("vessel").toString());
				
				Cell cell2 = row.createCell(2);
				cell2.setCellValue(values.get("voyage").toString());
				
				Cell cell3 = row.createCell(3);
				cell3.setCellValue(values.get("nominal_teus").toString());
				
				Cell cell4 = row.createCell(4);
				cell4.setCellValue(values.get("average_speed").toString());
				
				Cell cell5 = row.createCell(5);
				cell5.setCellValue(values.get("commencement_month").toString());
				
				Cell cell6 = row.createCell(6);
				cell6.setCellValue(values.get("commencedate").toString());
				
				Cell cell7 = row.createCell(7);
				cell7.setCellValue(values.get("completiondate").toString());
				
				Cell cell8 = row.createCell(8);
				if(values.get("fo_consumption") != null) {
					cell8.setCellValue(roundToTwoDecimals(values.get("fo_consumption").toString()));
					foConsuption += roundToTwoDecimals(values.get("fo_consumption").toString());
				} else {
					cell8.setCellValue("");
					foConsuption += 0;
				}
				
				Cell cell9 = row.createCell(9);
				if(values.get("fo_cost") != null) {
					cell9.setCellValue(roundToTwoDecimals(values.get("fo_cost").toString()));
					foCost += roundToTwoDecimals(values.get("fo_cost").toString());
				} else {
					cell9.setCellValue("");
					foCost += 0;
				}
				
				Cell cell10 = row.createCell(10);
				if(values.get("go_consumption") != null) {
					cell10.setCellValue(roundToTwoDecimals(values.get("go_consumption").toString()));
					goConsuption += roundToTwoDecimals(values.get("go_consumption").toString());
				} else {
					cell10.setCellValue("");
					goConsuption += 0;
				}
				
				Cell cell11 = row.createCell(11);
				if(values.get("go_cost") != null) {
					cell11.setCellValue(roundToTwoDecimals(values.get("go_cost").toString()));
					goCost += roundToTwoDecimals(values.get("go_cost").toString());
				} else {
					cell11.setCellValue("");
					goCost += 0;
				}
				
				Cell cell12 = row.createCell(12);
				if(values.get("vlsfo_consumption") != null) {
					cell12.setCellValue(roundToTwoDecimals(values.get("vlsfo_consumption").toString()));
					vlsfoConsuption += roundToTwoDecimals(values.get("vlsfo_consumption").toString());
				} else {
					cell12.setCellValue("");
					vlsfoConsuption += 0;
				}
				
				Cell cell13 = row.createCell(13);
				if(values.get("vlsfo_cost") != null) {
					cell13.setCellValue(roundToTwoDecimals(values.get("vlsfo_cost").toString()));
					vlsfoCost += roundToTwoDecimals(values.get("vlsfo_cost").toString());
				} else {
					cell13.setCellValue("");
					vlsfoCost += 0;
				}
				
				Cell cell14 = row.createCell(14);
				if(values.get("lsmgo_consumption") != null) {
					cell14.setCellValue(roundToTwoDecimals(values.get("lsmgo_consumption").toString()));
					lsmgoConsuption += roundToTwoDecimals(values.get("lsmgo_consumption").toString());
				} else {
					cell14.setCellValue("");
					lsmgoConsuption += 0;
				}
				
				Cell cell15 = row.createCell(15);
				if(values.get("lsmgo_cost") != null) {
					cell15.setCellValue(roundToTwoDecimals(values.get("lsmgo_cost").toString()));
					lsmgoCost += roundToTwoDecimals(values.get("lsmgo_cost").toString());
				} else {
					cell15.setCellValue("");
					lsmgoCost += 0;
				}
				
				Cell cell16 = row.createCell(16);
				if(values.get("supplied_dt") != null)
					cell16.setCellValue(values.get("supplied_dt").toString());
				else
					cell16.setCellValue("");

				Cell cell17 = row.createCell(17);
				if(values.get("supplied_port") != null)
					cell17.setCellValue(values.get("supplied_port").toString());
				else
					cell17.setCellValue("");

				Cell cell18 = row.createCell(18);
				if(values.get("vendor_name") != null)
					cell18.setCellValue(values.get("vendor_name").toString());
				else
					cell18.setCellValue("");
				
				Cell cell19 = row.createCell(19);
				if(values.get("sup_fo_qty") != null) {
					cell19.setCellValue(roundToTwoDecimals(values.get("sup_fo_qty").toString()));
					supfoQty += roundToTwoDecimals(values.get("sup_fo_qty").toString());
				} else {
					cell19.setCellValue(0);
					supfoQty += 0;
				}

				Cell cell20 = row.createCell(20);
				if(values.get("fo_bdn_qty") != null) {
					cell20.setCellValue(roundToTwoDecimals(values.get("fo_bdn_qty").toString()));
					fobdnQty += roundToTwoDecimals(values.get("fo_bdn_qty").toString());
				} else {
					cell20.setCellValue(0);
					fobdnQty += 0;
				}
				
				Cell cell21 = row.createCell(21);
				if(values.get("fo_survey_qty") != null) {
					cell21.setCellValue(roundToTwoDecimals(values.get("fo_survey_qty").toString()));
					fosurveyQty += roundToTwoDecimals(values.get("fo_survey_qty").toString());
				} else {
					cell21.setCellValue(0);
					fosurveyQty += 0;
				}
				
				Cell cell22 = row.createCell(22);
				if(values.get("sup_fo_amt") != null) {
					cell22.setCellValue(roundToTwoDecimals(values.get("sup_fo_amt").toString()));
					supfoAmt += roundToTwoDecimals(values.get("sup_fo_amt").toString());
				} else {
					cell22.setCellValue(0);
					supfoAmt += 0;
				}
				
				Cell cell23 = row.createCell(23);
				if(values.get("sup_go_qty") != null) {
					cell23.setCellValue(roundToTwoDecimals(values.get("sup_go_qty").toString()));
					supgoQty += roundToTwoDecimals(values.get("sup_go_qty").toString());
				} else {
					cell23.setCellValue(0);
					supgoQty += 0;
				}

				Cell cell24 = row.createCell(24);
				if(values.get("go_bdn_qty") != null) {
					cell24.setCellValue(roundToTwoDecimals(values.get("go_bdn_qty").toString()));
					gobdnQty += roundToTwoDecimals(values.get("go_bdn_qty").toString());
				} else {
					cell24.setCellValue(0);
					gobdnQty += 0;
				}
				
				Cell cell25 = row.createCell(25);
				if(values.get("go_survey_qty") != null) {
					cell25.setCellValue(roundToTwoDecimals(values.get("go_survey_qty").toString()));
					gosurveyQty += roundToTwoDecimals(values.get("go_survey_qty").toString());
				} else {
					cell25.setCellValue(0);
					gosurveyQty += 0;
				}
				
				Cell cell26 = row.createCell(26);
				if(values.get("sup_go_amt") != null) {
					cell26.setCellValue(roundToTwoDecimals(values.get("sup_go_amt").toString()));
					supgoAmt += roundToTwoDecimals(values.get("sup_go_amt").toString());
				} else {
					cell26.setCellValue(0);
					supgoAmt += 0;
				}
				
				Cell cell27 = row.createCell(27);
				if(values.get("sup_vlsfo_qty") != null) {
					cell27.setCellValue(roundToTwoDecimals(values.get("sup_vlsfo_qty").toString()));
					supvlsfoQty += roundToTwoDecimals(values.get("sup_vlsfo_qty").toString());
				} else {
					cell27.setCellValue(0);
					supvlsfoQty += 0;
				}

				Cell cell28 = row.createCell(28);
				if(values.get("vlsfo_bdn_qty") != null) {
					cell28.setCellValue(roundToTwoDecimals(values.get("vlsfo_bdn_qty").toString()));
					vlsfobdnQty += roundToTwoDecimals(values.get("vlsfo_bdn_qty").toString());
				} else {
					cell28.setCellValue(0);
					vlsfobdnQty += 0;
				}
				
				Cell cell29 = row.createCell(29);
				if(values.get("vlsfo_survey_qty") != null) {
					cell29.setCellValue(roundToTwoDecimals(values.get("vlsfo_survey_qty").toString()));
					vlsfosurveyQty += roundToTwoDecimals(values.get("vlsfo_survey_qty").toString());
				} else {
					cell29.setCellValue(0);
					vlsfosurveyQty += 0;
				}
				
				Cell cell30 = row.createCell(30);
				if(values.get("sup_vlsfo_amnt") != null) {
					cell30.setCellValue(roundToTwoDecimals(values.get("sup_vlsfo_amnt").toString()));
					supvlsfoAmt += roundToTwoDecimals(values.get("sup_vlsfo_amnt").toString());
				} else {
					cell30.setCellValue(0);
					supvlsfoAmt += 0;
				}
				
				Cell cell31 = row.createCell(31);
				if(values.get("sup_lsmgo_qty") != null) {
					cell31.setCellValue(roundToTwoDecimals(values.get("sup_lsmgo_qty").toString()));
					suplsmgoQty += roundToTwoDecimals(values.get("sup_lsmgo_qty").toString());
				} else {
					cell31.setCellValue(0);
					suplsmgoQty += 0;
				}

				Cell cell32 = row.createCell(32);
				if(values.get("lsmgo_bdn_qty") != null) {
					cell32.setCellValue(roundToTwoDecimals(values.get("lsmgo_bdn_qty").toString()));
					lsmgobdnQty += roundToTwoDecimals(values.get("lsmgo_bdn_qty").toString());
				} else {
					cell32.setCellValue(0);
					lsmgobdnQty += 0;
				}
				
				Cell cell33 = row.createCell(33);
				if(values.get("lsmgo_survey_qty") != null) {
					cell33.setCellValue(roundToTwoDecimals(values.get("lsmgo_survey_qty").toString()));
					lsmgosurveyQty += roundToTwoDecimals(values.get("lsmgo_survey_qty").toString());
				} else {
					cell33.setCellValue(0);
					lsmgosurveyQty += 0;
				}
				
				Cell cell34 = row.createCell(34);
				if(values.get("sup_lsmgo_amnt") != null) {
					cell34.setCellValue(roundToTwoDecimals(values.get("sup_lsmgo_amnt").toString()));
					suplsmgoAmt += roundToTwoDecimals(values.get("sup_lsmgo_amnt").toString());
				} else {
					cell34.setCellValue(0);
					suplsmgoAmt += 0;
				}
				
			}

			Row rowLast = sheet.createRow(record++);
			Cell cell0 = rowLast.createCell(0);
			cell0.setCellStyle(style6);
			cell0.setCellValue("TOTAL");
			Cell cell1 = rowLast.createCell(1);
			cell1.setCellStyle(style6);
			cell1.setCellValue("");
			Cell cell2 = rowLast.createCell(2);
			cell2.setCellStyle(style6);
			cell2.setCellValue("");
			Cell cell3 = rowLast.createCell(3);
			cell3.setCellStyle(style6);
			cell3.setCellValue("");
			Cell cell4 = rowLast.createCell(4);
			cell4.setCellStyle(style6);
			cell4.setCellValue("");
			Cell cell5 = rowLast.createCell(5);
			cell5.setCellStyle(style6);
			cell5.setCellValue("");
			Cell cell6 = rowLast.createCell(6);
			cell6.setCellStyle(style6);
			cell6.setCellValue("");
			Cell cell7 = rowLast.createCell(7);
			cell7.setCellStyle(style6);
			cell7.setCellValue("");
			Cell cell8 = rowLast.createCell(8);
			cell8.setCellStyle(style6);
			cell8.setCellValue(foConsuption);
			Cell cell9 = rowLast.createCell(9);
			cell9.setCellStyle(style6);
			cell9.setCellValue(foCost);
			Cell cell10 = rowLast.createCell(10);
			cell10.setCellStyle(style6);
			cell10.setCellValue(goConsuption);
			Cell cell11 = rowLast.createCell(11);
			cell11.setCellStyle(style6);
			cell11.setCellValue(goCost);
			Cell cell12 = rowLast.createCell(12);
			cell12.setCellStyle(style6);
			cell12.setCellValue(vlsfoConsuption);
			Cell cell13 = rowLast.createCell(13);
			cell13.setCellStyle(style6);
			cell13.setCellValue(vlsfoCost);
			Cell cell14 = rowLast.createCell(14);
			cell14.setCellStyle(style6);
			cell14.setCellValue(lsmgoConsuption);
			Cell cell15 = rowLast.createCell(15);
			cell15.setCellStyle(style6);
			cell15.setCellValue(lsmgoCost);
			Cell cell16 = rowLast.createCell(16);
			cell16.setCellStyle(style6);
			cell16.setCellValue("");
			Cell cell17 = rowLast.createCell(17);
			cell17.setCellStyle(style6);
			cell17.setCellValue("");
			Cell cell18 = rowLast.createCell(18);
			cell18.setCellStyle(style6);
			cell18.setCellValue("");

			Cell cell19 = rowLast.createCell(19);
			cell19.setCellStyle(style6);
			cell19.setCellValue(supfoQty);
			Cell cell20 = rowLast.createCell(20);
			cell20.setCellStyle(style6);
			cell20.setCellValue(fobdnQty);
			Cell cell21 = rowLast.createCell(21);
			cell21.setCellStyle(style6);
			cell21.setCellValue(fosurveyQty);
			Cell cell22 = rowLast.createCell(22);
			cell22.setCellStyle(style6);
			cell22.setCellValue(supfoAmt);
			Cell cell23 = rowLast.createCell(23);
			cell23.setCellStyle(style6);
			cell23.setCellValue(supgoQty);
			Cell cell24 = rowLast.createCell(24);
			cell24.setCellStyle(style6);
			cell24.setCellValue(fobdnQty);
			Cell cell25 = rowLast.createCell(25);
			cell25.setCellStyle(style6);
			cell25.setCellValue(fosurveyQty);
			Cell cell26 = rowLast.createCell(26);
			cell26.setCellStyle(style6);
			cell26.setCellValue(supgoAmt);
			Cell cell27 = rowLast.createCell(27);
			cell27.setCellStyle(style6);
			cell27.setCellValue(supvlsfoQty);
			Cell cell28 = rowLast.createCell(28);
			cell28.setCellStyle(style6);
			cell28.setCellValue(fobdnQty);
			Cell cell29 = rowLast.createCell(29);
			cell29.setCellStyle(style6);
			cell29.setCellValue(fosurveyQty);
			Cell cell30 = rowLast.createCell(30);
			cell30.setCellStyle(style6);
			cell30.setCellValue(supvlsfoAmt);
			Cell cell31 = rowLast.createCell(31);
			cell31.setCellStyle(style6);
			cell31.setCellValue(suplsmgoQty);
			Cell cell32 = rowLast.createCell(32);
			cell32.setCellStyle(style6);
			cell32.setCellValue(fobdnQty);
			Cell cell33 = rowLast.createCell(33);
			cell33.setCellStyle(style6);
			cell33.setCellValue(fosurveyQty);
			Cell cell34 = rowLast.createCell(34);
			cell34.setCellStyle(style6);
			cell34.setCellValue(suplsmgoAmt);
			
			if (supfoQty != 0) {
				foROBConsuptionQty = roundToTwoDecimals(supfoQty - foConsuption);
			} else {
				foROBConsuptionQty = roundToTwoDecimals(foConsuption);
			}
			if (supgoQty != 0) {
				goROBConsuptionQty = roundToTwoDecimals(supgoQty - goConsuption);
			} else {
				goROBConsuptionQty = roundToTwoDecimals(goConsuption);
			}
			if (supvlsfoQty != 0) {
				vlsfoROBConsuptionQty = roundToTwoDecimals(supvlsfoQty - vlsfoConsuption);
			} else {
				vlsfoROBConsuptionQty = roundToTwoDecimals(vlsfoConsuption);
			}
			if (suplsmgoQty != 0) {
				lsmgoROBConsuptionQty = roundToTwoDecimals(suplsmgoQty - lsmgoConsuption);
			} else {
				lsmgoROBConsuptionQty = roundToTwoDecimals(lsmgoConsuption);
			}
			if (foROBConsuptionQty != 0) {
				foROBCost = getConsSuppAmount(foROBConsuptionQty, "FO" , lbunkerConsumption);
			} else {
				foROBCost = 0.0;
			}
			if (goROBConsuptionQty != 0) {
				goROBCost = getConsSuppAmount(goROBConsuptionQty, "GO" , lbunkerConsumption);
			} else {
				goROBCost = 0.0;
			}
			if (vlsfoROBConsuptionQty != 0) {
				vlsfoROBCost = getConsSuppAmount(vlsfoROBConsuptionQty, "VLSFO" , lbunkerConsumption);
			} else {
				vlsfoROBCost = 0.0;
			}
			if (lsmgoROBConsuptionQty != 0) {
				lsmgoROBCost = getConsSuppAmount(lsmgoROBConsuptionQty, "LSMGO" , lbunkerConsumption);
			} else {
				lsmgoROBCost = 0.0;
			}
			
			Row rowLastROB = sheet.createRow(record++);
			Cell cellRob0 = rowLastROB.createCell(0);
			cellRob0.setCellStyle(style7);
			cellRob0.setCellValue("TOTAL ROB");
			Cell cellRob1 = rowLastROB.createCell(1);
			cellRob1.setCellStyle(style7);
			cellRob1.setCellValue("");
			Cell cellRob2 = rowLastROB.createCell(2);
			cellRob2.setCellStyle(style7);
			cellRob2.setCellValue("");
			Cell cellRob3 = rowLastROB.createCell(3);
			cellRob3.setCellStyle(style7);
			cellRob3.setCellValue("");
			Cell cellRob4 = rowLastROB.createCell(4);
			cellRob4.setCellStyle(style7);
			cellRob4.setCellValue("");
			Cell cellRob5 = rowLastROB.createCell(5);
			cellRob5.setCellStyle(style7);
			cellRob5.setCellValue("");
			Cell cellRob6 = rowLastROB.createCell(6);
			cellRob6.setCellStyle(style7);
			cellRob6.setCellValue("");
			Cell cellRob7 = rowLastROB.createCell(7);
			cellRob7.setCellStyle(style7);
			cellRob7.setCellValue("");
			Cell cellRob8 = rowLastROB.createCell(8);
			cellRob8.setCellStyle(style7);
			cellRob8.setCellValue(foROBConsuptionQty);
			Cell cellRob9 = rowLastROB.createCell(9);
			cellRob9.setCellStyle(style7);
			cellRob9.setCellValue((foROBConsuptionQty) * foROBCost);
			Cell cellRob10 = rowLastROB.createCell(10);
			cellRob10.setCellStyle(style7);
			cellRob10.setCellValue(goROBConsuptionQty);
			Cell cellRob11 = rowLastROB.createCell(11);
			cellRob11.setCellStyle(style7);
			cellRob11.setCellValue((goROBConsuptionQty) * goROBCost);
			Cell cellRob12 = rowLastROB.createCell(12);
			cellRob12.setCellStyle(style7);
			cellRob12.setCellValue(vlsfoROBConsuptionQty);
			Cell cellRob13 = rowLastROB.createCell(13);
			cellRob13.setCellStyle(style7);
			cellRob13.setCellValue((vlsfoROBConsuptionQty) * vlsfoROBCost);
			Cell cellRob14 = rowLastROB.createCell(14);
			cellRob14.setCellStyle(style7);
			cellRob14.setCellValue(lsmgoROBConsuptionQty);
			Cell cellRob15 = rowLastROB.createCell(15);
			cellRob15.setCellStyle(style7);
			cellRob15.setCellValue((lsmgoROBConsuptionQty) * lsmgoROBCost);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	private double roundToTwoDecimals(Object value) {
	    if (value == null) return 0.0;
	    return Math.round(Double.parseDouble(value.toString()) * 100.0) / 100.0;
	}
	
	private double roundToTwoDecimals(double value) {
	    return Math.round(value * 100.0) / 100.0;
	}
	
	private String getQtyKey(String bunkerType) {
	    switch (bunkerType.toUpperCase()) {
	        case "FO":
	            return "sup_fo_qty";
	        case "GO":
	            return "sup_go_qty";
	        case "VLSFO":
	            return "sup_vlsfo_qty";
	        case "LSMGO":
	            return "sup_lsmgo_qty";
	        default:
	            return null;
	    }
	}
	
	private String getRateKey(String bunkerType) {
	    switch (bunkerType.toUpperCase()) {
	        case "FO":
	            return "sup_fo_rate";
	        case "GO":
	            return "sup_go_rate";
	        case "VLSFO":
	            return "sup_vlsfo_rate";
	        case "LSMGO":
	            return "sup_lsmgo_rate";
	        default:
	            return null;
	    }
	}
	
	private Double getConsSuppAmount(Double differenceQty, String bunkerType, List<Map<String, Object>> lbunkerConsumptionBean) {
	    Double totalQty = 0.0;
	    Double totalAmount = 0.0;
	    Double newdifferenceQty = Math.abs(differenceQty);
	    int index = 0;
	    try {
	        for (int i = lbunkerConsumptionBean.size() - 1; i >= 0; i--) { // Loop from last to first
	            Map<String, Object> values = lbunkerConsumptionBean.get(i);

	            String qtyKey = getQtyKey(bunkerType);
	            String rateKey = getRateKey(bunkerType);
	            if (qtyKey == null) {
	                throw new IllegalArgumentException("Invalid bunker type: " + bunkerType);
	            }

	            Object qtyValue = values.get(qtyKey);
	            Object rateValue = values.get(rateKey);
	            if (qtyValue != null && rateValue != null) {
	            	if (Double.parseDouble(qtyValue.toString()) != 0 && Double.parseDouble(rateValue.toString()) != 0) {
	            		index++;
		                totalQty += Double.parseDouble(qtyValue.toString());
		                totalAmount += Double.parseDouble(rateValue.toString());
		                if (totalQty >= newdifferenceQty) {
		                    return totalAmount = (totalAmount / index);
		                }
	            	}
	            }
	        }
	    } catch (Exception e) {
	        // Use proper logging instead of printStackTrace
	        e.printStackTrace();
	    }

	    return totalAmount; // Return the total amount accumulated (even if it doesn't reach differenceQty)
	}


	public void SetConsumptionExcelMainHeadings(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style2, XSSFCellStyle style5, XSSFCellStyle style1, XSSFCellStyle style4, XSSFCellStyle style6, XSSFCellStyle style7, XSSFCellStyle style15,String path, String imgPath, String vessel) {
		try {

			Row row = sheet.createRow((short) 0);
			
			Cell cell0 = row.createCell((short) 0);
			cell0.setCellStyle(style2);
			cell0.setCellValue("BUNKER CONSUMPTION REPORT");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 1, 0, (short) 34));

			Row row1 = sheet.createRow((short) 2);
			
			Cell cell3 = row1.createCell((short) 0);
			cell3.setCellStyle(style2);
			cell3.setCellValue("Sector");
			
			Cell cell4 = row1.createCell((short) 1);
			cell4.setCellStyle(style2);
			cell4.setCellValue("Vessel");
			
			Cell cell5 = row1.createCell((short) 2);
			cell5.setCellStyle(style2);
			cell5.setCellValue("Voyage");
			
			Cell cell6 = row1.createCell((short) 3);
			cell6.setCellStyle(style2);
			cell6.setCellValue("Vessel Capacity");
			
			Cell cell7 = row1.createCell((short) 4);
			cell7.setCellStyle(style2);
			cell7.setCellValue("Average Speed");
			
			Cell cell8 = row1.createCell((short) 5);
			cell8.setCellStyle(style2);
			cell8.setCellValue("Month");
			
			Cell cell9 = row1.createCell((short) 6);
			cell9.setCellStyle(style2);
			cell9.setCellValue("Commencement Date");
			
			Cell cell10 = row1.createCell((short) 7);
			cell10.setCellStyle(style2);
			cell10.setCellValue("Completion Date");
			
			Cell cell11 = row1.createCell((short) 8);
			cell11.setCellStyle(style2);
			cell11.setCellValue("Consumed");
			sheet.addMergedRegion(new CellRangeAddress(2, (short) 2, 8, (short) 15));
			
			
			Cell cell2 = row1.createCell((short) 16);
			cell2.setCellStyle(style4);
			cell2.setCellValue("Supplied");
			sheet.addMergedRegion(new CellRangeAddress(2, (short) 2, 16, (short) 34));
			
			Row row2 = sheet.createRow((short) 3);
			Cell cell2_1 = row2.createCell((short) 0);
			cell2_1.setCellStyle(style1);
			cell2_1.setCellValue("");
			sheet.addMergedRegion(new CellRangeAddress(3, (short) 3, 0, (short) 7));
			
			
			Cell cell28 = row2.createCell((short) 8);
			cell28.setCellStyle(style6);
			cell28.setCellValue("FO Qty");
			
			Cell cell29 = row2.createCell((short) 9);
			cell29.setCellStyle(style6);
			cell29.setCellValue("FO Cost");
			
			Cell cell210 = row2.createCell((short) 10);
			cell210.setCellStyle(style6);
			cell210.setCellValue("GO Qty");
			
			Cell cell211 = row2.createCell((short) 11);
			cell211.setCellStyle(style6);
			cell211.setCellValue("GO Cost");
			
			Cell cell212 = row2.createCell((short) 12);
			cell212.setCellStyle(style6);
			cell212.setCellValue("VLSFO Qty");
			
			Cell cell213 = row2.createCell((short) 13);
			cell213.setCellStyle(style6);
			cell213.setCellValue("VLSFO Cost");
			
			Cell cell214 = row2.createCell((short) 14);
			cell214.setCellStyle(style6);
			cell214.setCellValue("LSMGO Qty");
			
			Cell cell215 = row2.createCell((short) 15);
			cell215.setCellStyle(style6);
			cell215.setCellValue("LSMGO Cost");
			
			Cell cell216 = row2.createCell((short) 16);
			cell216.setCellStyle(style7);
			cell216.setCellValue("Supplied Date");
			
			Cell cell217 = row2.createCell((short) 17);
			cell217.setCellStyle(style7);
			cell217.setCellValue("Supplied Port");
			
			Cell cell218 = row2.createCell((short) 18);
			cell218.setCellStyle(style7);
			cell218.setCellValue("Supplier");
			
			Cell cell219 = row2.createCell((short) 19);
			cell219.setCellStyle(style7);
			cell219.setCellValue("FO Qty");
			
			Cell cell220 = row2.createCell((short) 20);
			cell220.setCellStyle(style7);
			cell220.setCellValue("FO Qty (As per BDN)");
			
			Cell cell221 = row2.createCell((short) 21);
			cell221.setCellStyle(style7);
			cell221.setCellValue("FO Qty (As per Survey)");
			
			Cell cell222 = row2.createCell((short) 22);
			cell222.setCellStyle(style7);
			cell222.setCellValue("FO Cost");
			
			Cell cell223 = row2.createCell((short) 23);
			cell223.setCellStyle(style7);
			cell223.setCellValue("GO Qty");
			
			Cell cell224 = row2.createCell((short) 24);
			cell224.setCellStyle(style7);
			cell224.setCellValue("GO Qty (As per BDN)");
			
			Cell cell225 = row2.createCell((short) 25);
			cell225.setCellStyle(style7);
			cell225.setCellValue("GO Qty (As per Survey)");
			
			Cell cell226 = row2.createCell((short) 26);
			cell226.setCellStyle(style7);
			cell226.setCellValue("GO Cost");
			
			Cell cell227 = row2.createCell((short) 27);
			cell227.setCellStyle(style7);
			cell227.setCellValue("VLSFO Qty");
			
			Cell cell228 = row2.createCell((short) 28);
			cell228.setCellStyle(style7);
			cell228.setCellValue("VLSFO Qty (As per BDN)");
			
			Cell cell229 = row2.createCell((short) 29);
			cell229.setCellStyle(style7);
			cell229.setCellValue("VLSFO Qty (As per Survey)");
			
			Cell cell230 = row2.createCell((short) 30);
			cell230.setCellStyle(style7);
			cell230.setCellValue("VLSFO Cost");
			
			Cell cell231 = row2.createCell((short) 31);
			cell231.setCellStyle(style7);
			cell231.setCellValue("LSMGO Qty");
			
			Cell cell232 = row2.createCell((short) 32);
			cell232.setCellStyle(style7);
			cell232.setCellValue("LSMGO Qty (As per BDN)");
			
			Cell cell233 = row2.createCell((short) 33);
			cell233.setCellStyle(style7);
			cell233.setCellValue("LSMGO Qty (As per Survey)");
			
			Cell cell234 = row2.createCell((short) 34);
			cell234.setCellStyle(style7);
			cell234.setCellValue("LSMGO Cost");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private static String writeExcelBC(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/BunkerConsumptionReport.xlsx";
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
		return "BunkerConsumptionReport.xlsx";
	}
	
	
}