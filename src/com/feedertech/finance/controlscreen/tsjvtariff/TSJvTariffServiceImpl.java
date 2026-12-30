package com.feedertech.finance.controlscreen.tsjvtariff;

import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryDAO;
import com.feedertech.operation.dpa.portnet.PortNetDAO;

@Transactional
@Service
public class TSJvTariffServiceImpl implements TSJvTariffService {

	@Autowired
	TSJvTariffDAO objJvTariffDAO;

	@Autowired
	PortNetDAO objPortNetDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	JvTariffCategoryDAO objJvTariffCategoryDAO;

	@Override
	public List<TSJvTariffBean> getJvTariffList(int limit, int offset) {
		return objJvTariffDAO.getJvTariffList(limit, offset);
	}

	 

	 

	@Override
	public List<TSJvTariffBean> saveJVTariffHeader(TSJvTariffBean lJvTariffBean) throws Exception {
		return objJvTariffDAO.saveJVTariffHeader(lJvTariffBean);

	}

	@Override
	public List<TSJvTariffBean> getJvSummary(String jvTariffNo) {
		return objJvTariffDAO.getJvSummary(jvTariffNo);
	}

	@Override
	public List<TSJvTariffBean> editJvSummary(String jvTariffNo) {
		return objJvTariffDAO.editJVHeader(jvTariffNo);
	}

	

	@Override
	public void deleteJvTariff(String jvTariffNo) {
		objJvTariffDAO.deleteJvTariff(jvTariffNo);

	}

	@Override
	public List<TSJvTariffBean> updateJvTariffHeader(TSJvTariffBean lJvTariffBean) throws Exception{
		return objJvTariffDAO.updateJvTariffHeader(lJvTariffBean);
	}
 
 

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	 
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	@Override
	public String jvTariffSubmitExpotExcel(TSJvTariffBean bean, String path) throws Exception {

		String Formcode = "F3540";
		String Exporttype=".xlsx";
		String ExportName="TSJvTariffRates";
		
		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("JV TARIFF");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Row row = sheet1.createRow((short) 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("JV TARIFF");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getJvTariffHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;

			List<Map<String, Object>> rows = objJvTariffDAO.generateExcelData(bean);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);

			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow((short) rowIndx);
			
				cell = Row.createCell((short)colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SLOT"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("JV_TYPE"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("RATE_TYPE"))));

			

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Customer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD45"))));
				/*cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM45"))));*/
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSM45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCDOHAD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCDOHAD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCDOHAD45"))));
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCQAHMDD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCQAHMDD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCQAHMDD45"))));
				

				//BAF
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle2);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafd20"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafd40"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafd45"))));
								
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle2);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafm20"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafm40"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafm45"))));
								
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle2);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssm20"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssm40"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssm45"))));
								
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle2);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssd20"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssd40"))));
								cell = Row.createCell((short) colIndx++);
								cell.setCellStyle(cellStyle1);
								cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssd45"))));
								
				
				CellStyle cellStyle = wb.createCellStyle();
				cellStyle.setBorderBottom((short) 1);
				cellStyle.setBorderTop((short) 1);
				cellStyle.setBorderRight((short) 1);
				cellStyle.setBorderLeft((short) 1);
				CreationHelper createHelper = wb.getCreationHelper();
				cellStyle.setDataFormat(
				    createHelper.createDataFormat().getFormat("d-mmm-yyyy"));
				 System.out.println(checkData(String.valueOf(rowdb.get("VALID_FROM"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle);
				if(!checkData(String.valueOf(rowdb.get("VALID_FROM"))).isEmpty()){
					cell.setCellValue(df.parse(checkData(String.valueOf(rowdb.get("VALID_FROM")))));
				}else{
					cell.setCellValue("");
				}
			

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle);				 
				if(!checkData(String.valueOf(rowdb.get("VALID_TILL"))).isEmpty()){
					cell.setCellValue(df.parse(checkData(String.valueOf(rowdb.get("VALID_TILL")))));
				}else{
					cell.setCellValue("");
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SECTOR"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("REMARKS"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Vessel"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Voyage"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("JV_TARIFF_NO"))));
				cell.setCellStyle(cellStyle1);
				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {

			throw e;
		}

		return "";
	}

	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		// font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		// cellStyle.setFillBackgroundColor(HSSFColor.YELLOW.index);
		// cellStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private void getJvTariffHeadings(Sheet sheet1, Workbook wb) {

		Row row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
int count=0;
		org.apache.poi.ss.usermodel.Cell
		
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SLOT");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("RATE TYPE");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("JV TYPE");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER/CUSTOMER CAT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR45");


		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD45");
//		cell = row1.createCell((short) count++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THCM20");
//		cell = row1.createCell((short) count++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THCM40");
//		cell = row1.createCell((short) count++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THCM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSM20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSM40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style6);
		cell.setCellValue("CRSM45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSD20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSD40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style6);
		cell.setCellValue("CRSD45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOHA D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOHA D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOHA D45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD D45");

		// BAF
		
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("BAF D20");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("BAF D40");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("BAF D45");
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("BAF M20");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("BAF M40");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("BAF M45");
		
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("LSS M20");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("LSS M40");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("LSS M45");
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("LSS D20");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("LSS D40");
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("LSS D45");
				
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");
		 cell = row1.createCell((short) count++);
			cell.setCellStyle(style5);
			cell.setCellValue("JV TARIFF");
	}

	@Override
	public List<TSJvTariffBean> search(TSJvTariffBean bean) {
		return objJvTariffDAO.search(bean);
	}
	@Override
	public List<TSJvTariffBean> selectTariff(TSJvTariffBean bean) {
		return objJvTariffDAO.selectTariff(bean);
	}
	@Override
	public List<TSJvTariffBean> getJvTariff(String jvno) {
		return objJvTariffDAO.getJvTariff(jvno);
	}

	@Override
	public String updateExtendTariff(TSJvTariffResultBean lJvTariffResultBean) {
		return objJvTariffDAO.updateExtendTariff(lJvTariffResultBean);
	}
	
	public double checkDoubleData(String value) {
		double t=0.0;
		try {
			t = value.trim() == null || value.trim().equals("null") ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return t;
		}

		return t;
	}


 
}
