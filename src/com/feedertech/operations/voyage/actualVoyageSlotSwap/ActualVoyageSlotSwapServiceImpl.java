package com.feedertech.operations.voyage.actualVoyageSlotSwap;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class ActualVoyageSlotSwapServiceImpl implements ActualVoyageSlotSwapService {

	@Value("${file.upload.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${file.upload.serverPath}")
	private String getFileServerPath;
	@Autowired
	private ActualVoyageSlotSwapDAO actualVoyageDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList(String voyageId) throws Exception {
		return actualVoyageDAO.getActualVoyageList(voyageId);
	}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDF(String voyageId) throws Exception {
		return actualVoyageDAO.getActualVoyageListDF(voyageId);
	}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDFP(String voyageId) throws Exception {
		return actualVoyageDAO.getActualVoyageListDFP(voyageId);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListJV(String voyageId) throws Exception {
		return actualVoyageDAO.getActualVoyageListJV(voyageId);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.getActualVoyageList(objActualVoyageHdrBean);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDF(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.getActualVoyageListDF(objActualVoyageHdrBean);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDFP(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.getActualVoyageListDFP(objActualVoyageHdrBean);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListJV(ActualVoyageSlotSwapHdrBean objActualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.getActualVoyageListJV(objActualVoyageHdrBean);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getVoyageList() throws Exception {
		return actualVoyageDAO.getVoyageList();
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListDF() throws Exception {
		return actualVoyageDAO.getVoyageListDF();
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListDFP() throws Exception {
		return actualVoyageDAO.getVoyageListDFP();
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListJV() throws Exception {
		return actualVoyageDAO.getVoyageListJV();
	}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageHdrList(String voyageId) throws Exception {
		return actualVoyageDAO.getActualVoyageHdrList(voyageId);
	}

	@Override
	public List<ActualVoyageSlotSwapDtlBean> getActualVoyageDtlList(ActualVoyageSlotSwapHdrBean voyageBean) throws Exception {
		return actualVoyageDAO.getActualVoyageDtlList(voyageBean);
	}

	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDate(String voyageId) throws Exception {
		return actualVoyageDAO.getCompletionDate(voyageId);
	}
	
	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDateDF(String voyageId) throws Exception {
		return actualVoyageDAO.getCompletionDateDF(voyageId);
	}
	
	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDateDFP(String voyageId) throws Exception {
		return actualVoyageDAO.getCompletionDateDFP(voyageId);
	}
	
	@Override
	public ActualVoyageSlotSwapHdrBean getCompletionDateJV(String voyageId) throws Exception {
		return actualVoyageDAO.getCompletionDateJV(voyageId);
	}


	@Override
	public boolean closeVoyage(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.closeVoyage(actualVoyageHdrBean);
	}
	
	@Override
	public boolean closeVoyageDF(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.closeVoyageDF(actualVoyageHdrBean);
	}
	
	@Override
	public boolean closeVoyageDFP(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.closeVoyageDFP(actualVoyageHdrBean);
	}
	
	@Override
	public boolean closeVoyageJV(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		return actualVoyageDAO.closeVoyageJV(actualVoyageHdrBean);
	}
	
	@Override
	public ActualVoyageSlotSwapHdrBean getQuantity(String voyageId) {
		// TODO Auto-generated method stub
		return actualVoyageDAO.getQuantity(voyageId);
	}

	@SuppressWarnings("deprecation")
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				15 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("ActualVoyage-Slot Swap Operations");
		cell.setCellStyle(my_style);
	}

	@SuppressWarnings("deprecation")
	public void setExcelMainHeaderDFP(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				15 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Actual Voyage - Dead Freight Purchase");
		cell.setCellStyle(my_style);
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public void excellexport(ActualVoyageSlotSwapResultBean objWholeData, String filepath) {
		FileInputStream fileInputStream = null;
		
		
		String Formcode = "F3579";
		String Exporttype=".xls";
		String ExportName="ActualVoyageSlotSwap";

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			Font fontSide = workbook.createFont();
			fontSide.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle heading_style = workbook.createCellStyle();
			heading_style.setFont(fontSide);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("ActualVoyageSlotSwap");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, objWholeData, my_style2, my_style3, heading_style);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, filepath);
			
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
	

	@Override
	public void excellexportDFP(ActualVoyageSlotSwapResultBean objWholeData, String filepath) {
		FileInputStream fileInputStream = null;
		
		
		String Formcode = "F3791";
		String Exporttype=".xls";
		String ExportName="Actual Voyage Dead Freight Purchase";

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			Font fontSide = workbook.createFont();
			fontSide.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle heading_style = workbook.createCellStyle();
			heading_style.setFont(fontSide);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Actual Voyage Dead Freight Purchase");

			// set main header
			setExcelMainHeaderDFP(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, objWholeData, my_style2, my_style3, heading_style);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcelDFP(workbook, filepath);
			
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

	public void setExcelRows(HSSFSheet excelSheet, ActualVoyageSlotSwapResultBean objWholeData, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle heading_style) {
		int record = 0;
		int sno = 0;
		int totalLength = 0;
		try {
			List<ActualVoyageSlotSwapDtlBean> actualvoyageDtlList = objWholeData.getActualVoyageDtlList();
			ActualVoyageSlotSwapHdrBean headerBean = objWholeData.getActualVoyageHdrBean();
			ActualVoyageSlotSwapHdrBean completionDateBean = objWholeData.getCompletionDateBean();
			// header first row
			int rowCount = 2;
			record = 3;
			sno = 1;
			Row row;
			Cell cell;
			row = excelSheet.createRow(rowCount);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
			cell = row.createCell((short) 0);
			cell.setCellStyle(heading_style);
			cell.setCellValue("Vessel Name");
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 3, 3));
			cell = row.createCell((short) 2);
			cell.setCellValue(headerBean.getVesselName());
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 4));
			cell = row.createCell((short) 4);
			cell.setCellValue("Voyage");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 5, 6));
			cell = row.createCell((short) 5);
			cell.setCellValue(headerBean.getVoyageId());
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 7, 7));
			cell = row.createCell((short) 7);
			cell.setCellValue("Actual Start Date");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 8, 9));
			cell = row.createCell((short) 8);
			cell.setCellValue(headerBean.getScheduleStartDate());
			// header second row
			record = 4;
			rowCount = 3;
			sno = 1;

			row = excelSheet.createRow(rowCount);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
			cell = row.createCell((short) 0);
			cell.setCellValue("Actual End Date");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 3, 3));
			cell = row.createCell((short) 2);
			cell.setCellValue(headerBean.getScheduleEndDate());
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 4));
			cell = row.createCell((short) 4);
			cell.setCellValue("Service");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 5, 6));
			cell = row.createCell((short) 5);
			cell.setCellValue(headerBean.getSectorName());
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 7, 7));
			cell = row.createCell((short) 7);
			cell.setCellValue("Activity Type");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 8, 9));
			cell = row.createCell((short) 8);
			cell.setCellValue(headerBean.getActivityType());

			// detail list
			record = 6;
			sno = 1;

			int length = actualvoyageDtlList.size();

			for (ActualVoyageSlotSwapDtlBean bean : actualvoyageDtlList) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);

				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPortSequence());

				cell1 = row1.createCell((short) 2);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getFromPort());

				cell1 = row1.createCell((short) 3);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getEta());

				cell1 = row1.createCell((short) 4);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getBerth());

				cell1 = row1.createCell((short) 5);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPortStayHour());

				cell1 = row1.createCell((short) 6);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getPortStayMin()) && bean.getPortStayMin() != null) {
					cell1.setCellValue(bean.getPortStayContHour());
				}

				cell1 = row1.createCell((short) 7);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getPortStayContHour()) && bean.getPortStayContHour() != null) {
					cell1.setCellValue(bean.getPortStayContHour());
				}

				cell1 = row1.createCell((short) 8);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getEtd()) && bean.getEtd() != null) {
					cell1.setCellValue(bean.getEtd());
				}
				cell1 = row1.createCell((short) 9);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getToPort()) && bean.getToPort() != null) {
					cell1.setCellValue(bean.getToPort());
				}

				cell1 = row1.createCell((short) 10);

				cell1.setCellStyle(my_style2);
				if(bean.getDistance() == null){
					bean.setDistance(0);
					cell1.setCellValue(bean.getDistance());
				}
				else 
					cell1.setCellValue(bean.getDistance());
				
				

				cell1 = row1.createCell((short) 11);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getSpeed())) {
					cell1.setCellValue(bean.getSpeed());
				}

				cell1 = row1.createCell((short) 12);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getSteamingHour()) && bean.getSteamingHour() != null) {
					cell1.setCellValue(bean.getSteamingHour());
				}

				cell1 = row1.createCell((short) 13);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getSteamingMin()) && bean.getSteamingMin() != null) {
					cell1.setCellValue(bean.getSteamingMin());
				}

				cell1 = row1.createCell((short) 14);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getSteamingContHour()) && bean.getSteamingContHour() != null) {
					cell1.setCellValue(bean.getSteamingContHour());
				}

				cell1 = row1.createCell((short) 15);

				cell1.setCellStyle(my_style2);
				if (!"".equals(bean.getRotationNo()) && bean.getRotationNo() != null) {
					cell1.setCellValue(bean.getToPort());
				}
				cell1 = row1.createCell((short) 16);

				// some code delete

			}
			totalLength = 7 + length;
			record = totalLength;
			row = excelSheet.createRow((short) record);
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 0, 2));
			cell = row.createCell((short) 0);
			cell.setCellValue("Total Port Stay(Hrs)");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 3, 3));
			cell = row.createCell((short) 3);
			cell.setCellValue(headerBean.getTotalPortTime());
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 5, 6));
			cell = row.createCell((short) 5);
			cell.setCellValue("Total Voyage Time");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 7, 8));
			cell = row.createCell((short) 7);
			cell.setCellValue(headerBean.getTotalVoyageTime());
			record = totalLength + 1;
			row = excelSheet.createRow(record);
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 0, 2));
			cell = row.createCell((short) 0);
			cell.setCellValue("Total Sea Time(Hrs)");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 3, 3));
			cell = row.createCell((short) 3);
			cell.setCellValue(headerBean.getTotalSteamingTime());
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 5, 6));
			cell = row.createCell((short) 5);
			cell.setCellValue("Total Plan Voyage Time");
			cell.setCellStyle(heading_style);
			excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 7, 8));
			cell = row.createCell((short) 7);
			cell.setCellValue(headerBean.getTotalVoyageTime());
			
			// Added 
			String delayReason = headerBean.getVoyageClosingDelayReason();
			if (delayReason != null) {
				record += 2;
				row = excelSheet.createRow(record);
				excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 0, 2));
				cell = row.createCell((short) 0);
				cell.setCellValue("Voyage Closing Delay Reason");
				cell.setCellStyle(heading_style);

				excelSheet.addMergedRegion(new CellRangeAddress((short) record, (short) record, 3, 13));
				cell = row.createCell((short) 3);
				cell.setCellValue(delayReason);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String l_str_file_out = path + "/ActualVoyageSlotSwap.xls";

		File dirCreatory = new File(getFilePropertyUrl);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
			url = getFileServerPath + "/ActualVoyageSlotSwap.xls";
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

	private String writeExcelDFP(HSSFWorkbook myWorkBook, String path) {

		String l_str_file_out = path + "/ActualVoyageDeadFreightPur.xls";

		File dirCreatory = new File(getFilePropertyUrl);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
			url = getFileServerPath + "/ActualVoyageDeadFreightPur.xls";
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

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 5);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Sl #");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sequence");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("From Port");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Actual Arrival");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Actual Berthing");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Stay Hrs");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Stay Min");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PortStay Cont Hour");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Actual Depature");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("To Port");

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Distance");

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Speed");

			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Steaming Hrs");

			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Steaming Min");

			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Steaming Cont Hrs");

			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rotation No");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getAverageSpeed(ActualVoyageSlotSwapHdrBean voyageBean) {
		
		return actualVoyageDAO.getAverageSpeed(voyageBean);
	}

	@Override
	public ActualVoyageSlotSwapHdrBean checkVoyage(String voyageId) {
		
		return actualVoyageDAO.checkVoyage(voyageId);
	}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListfordash(String voyageId) throws Exception {
	
		return actualVoyageDAO.getActualVoyageListfordash(voyageId);
	}

	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyagecopyList() throws Exception {
		
		return actualVoyageDAO.getActualVoyagecopyList();
	}

	@Override
	public ActualVoyageSlotSwapResultBean save(ActualVoyageSlotSwapHdrBean save) throws Exception {
	
		return actualVoyageDAO.save(save);
	}
	
	@Override
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageDashBoard() throws Exception {
		
		return actualVoyageDAO.getActualVoyageDashBoard();
	}
	
	
	@Override
	public String getvesselFromVoyage(String voyageId) {
		
		return actualVoyageDAO.getvesselFromVoyage(voyageId);
	}

	@Override
	public String getvesselstatusVoyage(String voyageId) {
		// TODO Auto-generated method stub
		return actualVoyageDAO.getvesselstatusVoyage(voyageId);
	}
	

@Override
	public List<ActualVoyageSlotSwapHdrBean> getPortList(ActualVoyageSlotSwapHdrBean VoyageBean) throws Exception {
		return actualVoyageDAO.getPortList(VoyageBean);
	} 

	@Override
	public String getStartCompDate(String voyageId) {
		return actualVoyageDAO.getStartCompDate(voyageId);
	}
	
	@Override
	public ActualVoyageSlotSwapResultBean checkVoyageNextPrtSelected(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		// TODO Auto-generated method stub
		return actualVoyageDAO.checkVoyageNextPrtSelected(actualVoyageHdrBean);
	}
	
}
