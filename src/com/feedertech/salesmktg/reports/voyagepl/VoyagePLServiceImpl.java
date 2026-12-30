package com.feedertech.salesmktg.reports.voyagepl;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.ShapeTypes;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFPicture;
import org.apache.poi.xssf.usermodel.XSSFPrintSetup;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFSimpleShape;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

@Service
public class VoyagePLServiceImpl implements VoyagePLService {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyagePLServiceImpl.class);

	@Autowired
	VoyagePLDao voyagePLDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public VoyagePLResultBean getvessel() {

		return voyagePLDAO.getvessel();
	}

	@Override
	public VoyagePLResultBean getvoyage(String vesselId) {

		return voyagePLDAO.getvoyage(vesselId);
	}

	@Override
	public List<VoyagePL> excelExport(String path, String imgPath, String voyage) throws CustomException {
		
		
		String Formcode = "F0255";
		String Exporttype=".xls";
		String ExportName="VoyagePL";

		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("Voyage P & L - " + voyage);
			sheet.setZoom(5, 6);
			sheet.setFitToPage(true);

			XSSFCellStyle style = wb.createCellStyle();
			XSSFCellStyle style1 = wb.createCellStyle();
			XSSFCellStyle style2 = wb.createCellStyle();
			XSSFCellStyle style3 = wb.createCellStyle();
			XSSFCellStyle style4 = wb.createCellStyle();

			XSSFFont font = wb.createFont();
			XSSFFont font1 = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial Black");
			font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);

			font1.setFontHeight((short) 180);
			font1.setFontName("Arial Black");
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);

			style.setFont(font);
			style.setWrapText(true);
			style.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			// HSSFFooter footer = sheet1.getFooter();
			sheet.setFitToPage(true);
			sheet.setMargin((short) 0, 0.20);
			sheet.setMargin((short) 1, 0.20);
			sheet.setMargin((short) 2, 0.20);
			sheet.setMargin((short) 3, 0.20);
			// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
			XSSFPrintSetup ps = sheet.getPrintSetup();

			style1.setFont(font1);
			style1.setWrapText(true);

			style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style2.setWrapText(true);
			style2.setFont(font1);

			style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			style3.setWrapText(true);

			style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			style4.setWrapText(true);

			XSSFCellStyle style5 = wb.createCellStyle();
			Font font5 = wb.createFont();
			font5.setColor(IndexedColors.RED.getIndex());
			// ((XSSFFont) font5).setColor(color_red);
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial Black");
			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font5.setUnderline(XSSFFont.U_SINGLE);
			style5.setWrapText(true);
			style5.setFont(font5);
			style5.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style6 = wb.createCellStyle();
			Font font6 = wb.createFont();
			font6.setColor(IndexedColors.BLUE.getIndex());
			// ((XSSFFont) font6).setColor(color_blue);
			font6.setFontHeight((short) 200);
			font6.setFontName("Arial Black");
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font6.setUnderline(XSSFFont.U_SINGLE);
			style6.setWrapText(true);
			style6.setFont(font6);
			style6.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFRow r4 = sheet.createRow((short) 4);
			XSSFRow r5 = sheet.createRow((short) 5);
			XSSFRow r6 = sheet.createRow((short) 6);
			XSSFRow r7 = sheet.createRow((short) 7);
			XSSFRow r8 = sheet.createRow((short) 8);
			XSSFRow r9 = sheet.createRow((short) 9);
			XSSFRow r11 = sheet.createRow((short) 11);
			XSSFRow r14 = sheet.createRow((short) 14);
			XSSFRow r16 = sheet.createRow((short) 16);
			XSSFRow r17 = sheet.createRow((short) 17);
			XSSFRow r18 = sheet.createRow((short) 18);
			XSSFRow r19 = sheet.createRow((short) 19);
			XSSFRow r22 = sheet.createRow((short) 22);
			XSSFRow r23 = sheet.createRow((short) 23);
			XSSFRow r24 = sheet.createRow((short) 24);
			XSSFRow r25 = sheet.createRow((short) 25);
			XSSFRow r27 = sheet.createRow((short) 27);
			XSSFRow r28 = sheet.createRow((short) 28);
			XSSFRow r31 = sheet.createRow((short) 31);
			XSSFRow r32 = sheet.createRow((short) 32);

			headings1(wb, sheet, imgPath, style, style1, style2, style3, style4, style5, style6, r4, r5, r6, r7, r8, r9, r11, r14, r16, r17, r18, r19, r22, r23, r24, r25, r27, r28, r31, r32);
			setvalues(wb, sheet, style, style1, style2, style3, style4, style5, style6, r4, r5, r6, r7, r8, r9, r11, r14, r16, r17, r18, r19, r22, r23, r24, r25, r27, r28, r31, r32, voyage);

			for (int colIndex = 0; colIndex < 30; colIndex++) {
				if (colIndex != 2) {
					sheet.autoSizeColumn(colIndex);
				}
			}

			writeExcel(wb, path, voyage);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	private void setvalues(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style, XSSFCellStyle style1, XSSFCellStyle style2, XSSFCellStyle style3, XSSFCellStyle style4, XSSFCellStyle style5, XSSFCellStyle style6, XSSFRow r4, XSSFRow r5, XSSFRow r6, XSSFRow r7, XSSFRow r8, XSSFRow r9, XSSFRow r11, XSSFRow r14, XSSFRow r16, XSSFRow r17, XSSFRow r18, XSSFRow r19, XSSFRow r22, XSSFRow r23, XSSFRow r24, XSSFRow r25, XSSFRow r27, XSSFRow r28, XSSFRow r31, XSSFRow r32, String voyage) {
		try {
			Cell cell = null;
			double liabityusd = 0.0;
			double awrpusd = 0.0;
			double totVoyDays = 0.0;
			double charterTot = 0.0;
			double bunkerTot = 0.0;
			List<Map<String, Object>> lvoyagePLVal = voyagePLDAO.getVoyagePLVal(voyage);

			for (Map<String, Object> values : lvoyagePLVal) {

				liabityusd = Double.parseDouble(checkDouble(String.valueOf(values.get("LIABLTY_USD"))));
				awrpusd = Double.parseDouble(checkDouble(String.valueOf(values.get("AWRP_USD"))));
				totVoyDays = Double.parseDouble(checkDouble(String.valueOf(values.get("NOOFDAYS"))));

				cell = r4.createCell((short) 1);
				cell.setCellValue(String.valueOf(values.get("SECTOR_NAME")));

				cell = r5.createCell((short) 1);
				cell.setCellValue(String.valueOf(values.get("VESSEL_NAME")));

				cell = r6.createCell((short) 1);
				cell.setCellValue(String.valueOf(values.get("VOYAGE_ID")));

				cell = r7.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(values.get("COMM"))));

				cell = r8.createCell((short) 1);
				cell.setCellValue(checkData(String.valueOf(values.get("COMP"))));

				cell = r9.createCell((short) 1);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("NOOFDAYS")))));

				cell = r6.createCell((short) 7);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("OPEN_FO")))));

				cell = r6.createCell((short) 8);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("OPEN_GO")))));

				cell = r7.createCell((short) 7);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("FOSUPLY")))));

				cell = r7.createCell((short) 8);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("GOSUPLY")))));

				cell = r8.createCell((short) 7);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("CLOSING_STOCK_FO")))));

				cell = r8.createCell((short) 8);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("CLOSING_STOCK_GO")))));

				cell = r9.createCell((short) 7);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("FOCONS")))));

				cell = r9.createCell((short) 8);
				cell.setCellStyle(style3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("DOCON")))));

				cell = r17.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("HIRE_CHARGE")))));

				cell = r17.createCell((short) 7);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("NOOFDAYS")))));

				cell = r17.createCell((short) 11);
				cell.setCellFormula("D18*H18");

				cell = r18.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("CHARGE_USD")))));

				cell = r18.createCell((short) 7);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("OFFDAYS")))));

				cell = r18.createCell((short) 11);
				cell.setCellFormula("D19*H19");

				cell = r19.createCell((short) 11);
				cell.setCellFormula("sum(L18+L19)");
				charterTot = (Double.parseDouble(checkDouble(String.valueOf(values.get("HIRE_CHARGE")))) * Double.parseDouble(checkDouble(String.valueOf(values.get("NOOFDAYS"))))) + (Double.parseDouble(checkDouble(String.valueOf(values.get("CHARGE_USD")))) * Double.parseDouble(checkDouble(String.valueOf(values.get("OFFDAYS")))));

				cell = r24.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("FOCONS")))));

				cell = r24.createCell((short) 7);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("FORATE")))));

				cell = r24.createCell((short) 11);
				cell.setCellFormula("D25*H25");

				cell = r25.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("DOCON")))));

				cell = r25.createCell((short) 7);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("DORATE")))));

				cell = r25.createCell((short) 11);
				cell.setCellFormula("D26*H26");

				cell = r27.createCell((short) 11);
				cell.setCellValue(0);

				cell = r28.createCell((short) 11);
				cell.setCellFormula("sum(L25+L26+L28)");
				bunkerTot = (Double.parseDouble(checkDouble(String.valueOf(values.get("FOCONS")))) * Double.parseDouble(checkDouble(String.valueOf(values.get("FORATE"))))) + (Double.parseDouble(checkDouble(String.valueOf(values.get("DOCON")))) * Double.parseDouble(checkDouble(String.valueOf(values.get("DOCON")))));

			}

			List<Map<String, Object>> lFromPort = voyagePLDAO.getFromPort(voyage);
			int countPortRotationlist = 1;

			for (Map<String, Object> values : lFromPort) {

				cell = r11.createCell((short) countPortRotationlist);
				cell.setCellValue(checkData(String.valueOf(values.get("FROM_PORT_ID"))));
				countPortRotationlist = countPortRotationlist + 1;

			}

			List<Map<String, Object>> lPortExpenses = voyagePLDAO.getPortExpenses(voyage);
			int rowCount = 33;
			XSSFRow row = null;
			double totalPortExpense = 0.0;
			for (Map<String, Object> values : lPortExpenses) {

				row = sheet.createRow((short) rowCount);

				cell = row.createCell((short) 0);
				cell.setCellValue(checkData(String.valueOf(values.get("FROM_PORT_ID"))));

				cell = row.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("PORT_TARIFF")))));

				cell = row.createCell((short) 6);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("AGENCY_TARIFF")))));

				cell = row.createCell((short) 9);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("MIS_COST")))));

				cell = row.createCell((short) 11);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("final_tot")))));

				totalPortExpense += Double.parseDouble(checkDouble(String.valueOf(values.get("final_tot"))));
				rowCount = rowCount + 1;

			}
			rowCount = rowCount + 1;

			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Total Port Cost");

			cell = row.createCell((short) 11);
			cell.setCellValue(totalPortExpense);

			rowCount = rowCount + 1;
			XSSFDrawing patriarch1 = sheet.createDrawingPatriarch();
			XSSFClientAnchor regionr1 = patriarch1.createAnchor(0, 0, 0, 0, (short) 0, rowCount, (short) 0, rowCount);
			XSSFSimpleShape region1Shapevr1 = patriarch1.createSimpleShape(regionr1);
			region1Shapevr1.setShapeType(ShapeTypes.LINE);

			row = sheet.createRow((short) ++rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Insurance & AWRP Cost");

			row = sheet.createRow((short) ++rowCount);

			cell = row.createCell((short) 3);
			cell.setCellStyle(style1);
			cell.setCellValue("Hire / Day in USD");

			cell = row.createCell((short) 7);
			cell.setCellStyle(style1);
			cell.setCellValue("No.Of Days");

			cell = row.createCell((short) 11);
			cell.setCellStyle(style1);
			cell.setCellValue("Total");

			row = sheet.createRow((short) ++rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Charterers Liability Cover");

			cell = row.createCell((short) 3);
			cell.setCellValue(liabityusd);

			cell = row.createCell((short) 7);
			cell.setCellValue(totVoyDays);

			cell = row.createCell((short) 11);
			cell.setCellValue(liabityusd * totVoyDays);

			row = sheet.createRow((short) ++rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("AWRP Cost");

			cell = row.createCell((short) 3);
			cell.setCellValue(awrpusd);

			cell = row.createCell((short) 7);
			cell.setCellValue(totVoyDays);

			cell = row.createCell((short) 11);
			cell.setCellValue(awrpusd * totVoyDays);

			rowCount = rowCount + 2;
			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Total Insurance / AWRP Cost");

			cell = row.createCell((short) 11);
			cell.setCellValue((awrpusd * totVoyDays) + (totVoyDays * liabityusd));

			rowCount = rowCount + 1;

			regionr1 = patriarch1.createAnchor(0, 0, 0, 0, (short) 0, rowCount, (short) 13, rowCount);
			region1Shapevr1 = patriarch1.createSimpleShape(regionr1);
			region1Shapevr1.setShapeType(ShapeTypes.LINE);

			rowCount = rowCount + 1;
			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Total Operating Cost");

			double totoptCost = (awrpusd * totVoyDays) + (totVoyDays * liabityusd) + charterTot + bunkerTot;

			cell = row.createCell((short) 11);
			cell.setCellValue(totoptCost);

			rowCount = rowCount + 1;

			regionr1 = patriarch1.createAnchor(0, 0, 0, 0, (short) 0, rowCount, (short) 13, rowCount);
			region1Shapevr1 = patriarch1.createSimpleShape(regionr1);
			region1Shapevr1.setShapeType(ShapeTypes.LINE);

			rowCount = rowCount + 4;
			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Vessel Utilisation");

			cell = row.createCell((short) 5);
			cell.setCellStyle(style1);
			cell.setCellValue("TOTAL TEUS");

			List<Map<String, Object>> lpoLpodTues = voyagePLDAO.getPolPodTeus(voyage);
			double totalTeus = 0.0;
			double slotLoss = 0.0;
			rowCount = rowCount + 1;
			for (Map<String, Object> values : lpoLpodTues) {

				row = sheet.createRow((short) rowCount);

				cell = row.createCell((short) 0);
				cell.setCellValue(String.valueOf(values.get("POL")) + "-" + String.valueOf(values.get("POD")));

				cell = row.createCell((short) 5);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("TEUS")))));

				totalTeus += Double.parseDouble(checkDouble(String.valueOf(values.get("TEUS"))));
				slotLoss += Double.parseDouble(checkDouble(String.valueOf(values.get("SLOT_LOSS"))));
				rowCount = rowCount + 1;
			}

			rowCount = rowCount + 1;
			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("TOTAL Revenue Load - Out");

			cell = row.createCell((short) 5);
			cell.setCellValue(totalTeus);

			rowCount = rowCount + 2;
			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Slot Cost / TEU(USD)");

			cell = row.createCell((short) 5);
			cell.setCellValue(slotLoss);

			rowCount = rowCount + 2;
			row = sheet.createRow((short) rowCount);

			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("PORT_SEQUENCE");

			cell = row.createCell((short) 1);
			cell.setCellStyle(style1);
			cell.setCellValue("PORT_ID");

			cell = row.createCell((short) 2);
			cell.setCellStyle(style1);
			cell.setCellValue("REMARKS");

			rowCount = rowCount + 1;
			List<Map<String, Object>> lRemarks = voyagePLDAO.getRemarks(voyage);
			for (Map<String, Object> values : lRemarks) {

				row = sheet.createRow((short) rowCount);

				cell = row.createCell((short) 0);
				cell.setCellValue(Integer.parseInt(String.valueOf(values.get("PORT_SEQUENCE")).trim()));

				cell = row.createCell((short) 1);
				cell.setCellValue(String.valueOf(values.get("PORT_ID")));

				cell = row.createCell((short) 2);
				if(values.get("REMARKS")!=null){
					cell.setCellValue(String.valueOf(values.get("REMARKS")));
				}else{
					cell.setCellValue("");
				}
				rowCount = rowCount + 1;
			}

			rowCount = rowCount + 1;
			row = sheet.createRow((short) rowCount);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Total Voyage Revenue : ");

			List<Map<String, Object>> ltotSales = voyagePLDAO.getTotalSales(voyage);
			double totalSales = 0.0;
			for (Map<String, Object> values : ltotSales) {
				cell = row.createCell((short) 3);
				cell.setCellValue(Double.parseDouble(checkDouble(String.valueOf(values.get("Total_Sales")))));
				totalSales = Double.parseDouble(checkDouble(String.valueOf(values.get("Total_Sales"))));
			}

			rowCount = rowCount + 1;
			row = sheet.createRow((short) rowCount);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Profit / Loss : ");

			cell = row.createCell((short) 3);
			cell.setCellValue(totalSales - totoptCost);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void headings1(XSSFWorkbook wb, XSSFSheet sheet, String imgPath, XSSFCellStyle style, XSSFCellStyle style1, XSSFCellStyle style2, XSSFCellStyle style3, XSSFCellStyle style4, XSSFCellStyle style5, XSSFCellStyle style6, XSSFRow r4, XSSFRow r5, XSSFRow r6, XSSFRow r7, XSSFRow r8, XSSFRow r9, XSSFRow r11, XSSFRow r14, XSSFRow r16, XSSFRow r17, XSSFRow r18, XSSFRow r19, XSSFRow r22, XSSFRow r23, XSSFRow r24, XSSFRow r25, XSSFRow r27, XSSFRow r28, XSSFRow r31, XSSFRow r32) {

		try {

			XSSFRow header = sheet.createRow((short) 0);
			XSSFRow header1 = sheet.createRow((short) 1);

			XSSFCell cell = header.createCell((short) 0);
			cell.setCellStyle(style5);
			cell.setCellValue("Marsa Liner Shipping LLC");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 14));

			cell = header1.createCell((short) 0);
			cell.setCellStyle(style6);
			cell.setCellValue("VOYAGE P & L");
			sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) 14));

			cell = r4.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Sector");

			cell = r5.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Vessel");

			cell = r6.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Voyage");

			cell = r7.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Commencement");

			cell = r8.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Completion");

			cell = r9.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Total Voyage Days");

			cell = r11.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Port Rotation");

			cell = r5.createCell((short) 6);
			cell.setCellStyle(style2);
			cell.setCellValue("BUNKER ROB");

			cell = r5.createCell((short) 7);
			cell.setCellStyle(style2);
			cell.setCellValue("FO");

			cell = r5.createCell((short) 8);
			cell.setCellStyle(style2);
			cell.setCellValue("GO");

			cell = r6.createCell((short) 6);
			cell.setCellStyle(style2);
			cell.setCellValue("Opening Stock");

			cell = r7.createCell((short) 6);
			cell.setCellStyle(style2);
			cell.setCellValue("Supplied");

			cell = r8.createCell((short) 6);
			cell.setCellStyle(style2);
			cell.setCellValue("Closing Stock");

			cell = r9.createCell((short) 6);
			cell.setCellStyle(style2);
			cell.setCellValue("Consumption");

			cell = r14.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Charter Hire Cost");

			cell = r16.createCell((short) 3);
			cell.setCellStyle(style1);
			cell.setCellValue("Hire / Day in USD");

			cell = r16.createCell((short) 7);
			cell.setCellStyle(style1);
			cell.setCellValue("No.Of Days");

			cell = r16.createCell((short) 11);
			cell.setCellStyle(style1);
			cell.setCellValue("Total");

			cell = r17.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Charter Hire");

			cell = r18.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Off Hire Deductions");

			cell = r19.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Net Charter Hire Cost");

			cell = r22.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Bunker Cost");

			cell = r23.createCell((short) 3);
			cell.setCellStyle(style1);
			cell.setCellValue("Bunker Consumption");

			cell = r23.createCell((short) 7);
			cell.setCellStyle(style1);
			cell.setCellValue("Rate (USD)");

			cell = r23.createCell((short) 11);
			cell.setCellStyle(style1);
			cell.setCellValue("Total");

			cell = r24.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("FO");

			cell = r25.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("DO");

			cell = r27.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Off Hire Deduction");

			cell = r28.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Net Bunker Cost");

			cell = r31.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Port Expenses");

			cell = r32.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("Ports");

			cell = r32.createCell((short) 3);
			cell.setCellStyle(style1);
			cell.setCellValue("Port Cost In USD");

			cell = r32.createCell((short) 6);
			cell.setCellStyle(style1);
			cell.setCellValue("Agency Cost");

			cell = r32.createCell((short) 9);
			cell.setCellStyle(style1);
			cell.setCellValue("Miscellaneous Cost");

			cell = r32.createCell((short) 11);
			cell.setCellStyle(style1);
			cell.setCellValue("Total");

			XSSFDrawing patriarch = sheet.createDrawingPatriarch();
			XSSFClientAnchor regionr = patriarch.createAnchor(0, 0, 0, 0, (short) 0, 13, (short) 13, 13);
			XSSFSimpleShape region1Shapevr = patriarch.createSimpleShape(regionr);
			region1Shapevr.setShapeType(ShapeTypes.LINE);

			regionr = patriarch.createAnchor(0, 0, 0, 0, (short) 0, 21, (short) 13, 21);
			region1Shapevr = patriarch.createSimpleShape(regionr);
			region1Shapevr.setShapeType(ShapeTypes.LINE);

			regionr = patriarch.createAnchor(0, 0, 0, 0, (short) 0, 30, (short) 13, 30);
			region1Shapevr = patriarch.createSimpleShape(regionr);
			region1Shapevr.setShapeType(ShapeTypes.LINE);

			// for image inserting in excel
			InputStream my_banner_image = new FileInputStream(imgPath + "\\voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = sheet.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			my_picture.resize();
			my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);
			// for image inserting in excel end

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String voyage) {
		String l_str_file_out = filePath + "/VoyagePL.xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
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

	public String checkData(String value) {
		value = value == null || value == "null" || value.isEmpty() ? " " : value;
		return value;
	}

	public String checkDouble(String value) {
		value = value == null || value == "null" || value.isEmpty() ? "0" : value;
		return value;
	}

}
