package com.feedertech.salesmktg.bksummary;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

@Service
public class BookingSummaryServiceImpl implements BookingSummaryService {

	@Autowired
	BookingSummaryDAO bookingSummaryDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<BookingSummary> getBookingSummaryReport(BookingSummary bookingSummary) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return bookingSummaryDAO.getBookingSummaryReport(bookingSummary, userDetails.isAgent(), userDetails.getUserPortStr());
	}
	
	@Override
	public List<BookingSummary> getBookingSummaryReportNew(BookingSummary bookingSummary) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return bookingSummaryDAO.getBookingSummaryReportNew(bookingSummary, userDetails.isAgent(), userDetails.getUserPortStr());
	}
	
	@Override
	public List<BookingSummary> getBookingSummaryReportSchedule(BookingSummary bookingSummary) {
		return bookingSummaryDAO.getBookingSummaryReport(bookingSummary, false, "");
	}

	@Override
	public BookingSummaryResultBean getvessel(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return bookingSummaryDAO.getvessel(formCode, userDetails.getUserId());
	}
	
	@Override
	public boolean getvoyagecheck(BookingSummary bookingSummary) throws Exception {
		return bookingSummaryDAO.getvoyagecheck(bookingSummary);
	}

	@Override
	public BookingSummaryResultBean getslot() {
		// TODO Auto-generated method stub
		return bookingSummaryDAO.getslot();
	}

	@Override
	public BookingSummaryResultBean getvoyage(String vesselId) {
		// TODO Auto-generated method stub
		return bookingSummaryDAO.getvoyage(vesselId);
	}

	@Override
	public BookingSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList) {
		// TODO Auto-generated method stub
		return bookingSummaryDAO.getpol(voyageNo, isAgent, portList);
	}

	@Override
	public List getservice(String voyageNo) {
		// TODO Auto-generated method stub
		return bookingSummaryDAO.getservice(voyageNo);
	}

	@Override
	public BookingSummaryResultBean grandReportList(BookingSummary bookingSummary) {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return bookingSummaryDAO.grandReportList(bookingSummary,userDetails.isAgent(),userDetails.getUserPortStr());
	}
	
	@Override
	public BookingSummaryResultBean grandReportListNew(BookingSummary bookingSummary) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return bookingSummaryDAO.grandReportListNew(bookingSummary,userDetails.isAgent(),userDetails.getUserPortStr());
	}
	
	@Override
	public BookingSummaryResultBean grandReportListSchedule(BookingSummary bookingSummary) {
		// TODO Auto-generated method stub
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return bookingSummaryDAO.grandReportListSchedule(bookingSummary,false,"");
	}

	@Override
	public BookingSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList) {
		// TODO Auto-generated method stub
		return bookingSummaryDAO.getpod(voyageNo, isAgent, portList);
	}

	@Override
	public List getAllocationTeus(String vesselId, String sectorId) {
		return bookingSummaryDAO.getAllocationTeus(vesselId, sectorId);
	}

	@Override
	public List getUtilizedList(BookingSummary bookingSummary) {
		return bookingSummaryDAO.getUtilizedTeus(bookingSummary);
	}

	@Override
	public void excellexport(BookingSummaryResultBean objWholeData, String filepath, String fileNme,String method) {
		
		
		String Formcode = "F0144";
		String Exporttype=".xlsx";
		String ExportName="BookingSummary";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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
			XSSFSheet excelsheet = workbook.createSheet("Booking Summary");
			setExcelMainHeader(excelsheet, mainHeaderStyle,"Booking Summary");
			setLabelDetails(excelsheet, workbook, subHeaderStyle, objWholeData);
			setExcelSubHeader(excelsheet, subHeaderStyle, objWholeData);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle,0,method);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "BookingSummary";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void excellexportWHL(BookingSummaryResultBean objWholeData, String filepath, String fileNme) {
		
		
		String Formcode = "F0144";
		String Exporttype=".xlsx";
		String ExportName="BookingSummaryWHL";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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
			XSSFSheet excelsheet = workbook.createSheet("Outbound Summary WHL");
			setExcelMainHeader(excelsheet, mainHeaderStyle,objWholeData.getHeaderDetails().getVoyageNo());
			List<SelectivityBean> polList = bookingSummaryDAO.getPolByVoyage(objWholeData.getHeaderDetails().getVoyageNo() );
			List<SelectivityBean> podList = bookingSummaryDAO.getPodByVoyage(objWholeData.getHeaderDetails().getVoyageNo() );
			setExcelSubHeaderWHL(excelsheet, subHeaderStyle,podList ,4);
			generatePortHeadings(excelsheet, subHeaderStyle,4,polList.get(0).getText(),podList);
			setExcelSubHeaderWHLheadings(excelsheet, subHeaderStyle,podList );
			setExcelRowsWHL(excelsheet, workbook,  subHeaderStyle,polList,podList,objWholeData);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "BookingSummaryWHL";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	@Override
	public FinalLoadingSummaryResultBean excellexportEVG(BookingSummaryResultBean obJLoadingSummaryDTOBean, String filepath, String fileName) {
		// TODO Auto-generated method stub
		return bookingSummaryDAO.excellexportEVG(obJLoadingSummaryDTOBean, filepath, fileName);
	}
	
	private void setLabelDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, BookingSummaryResultBean objWholeData) {
		BookingSummary objHeader = objWholeData.getHeaderDetails();
		int rowCount = 2;
		Row row = excelsheet.createRow(rowCount);

		for (int i = 0; i <= 1; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Name");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 0, 1));
		for (int i = 2; i <= 3; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);

			cell.setCellValue(objHeader.getVesselName());
		}

		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 2, 3));
		for (int i = 4; i <= 5; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 4, 5));
		for (int i = 6; i <= 7; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(objHeader.getVoyageNo());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 6, 7));
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,String title) {
			Row row = excelsheet.createRow(0);
			if(title.contains("Booking Summary")){
				excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));				
			}else{
				excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
			}
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(mainHeaderstyle);
			cell.setCellValue(title);			
	}
	
	private void setExcelMainHeaderNew(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle, String title) {
		Row row = excelsheet.createRow(0);
		if (title.contains("Booking Summary")) {
			excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));
		} else {
			excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		}
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(title);
	}
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, BookingSummaryResultBean objWholeData) {
		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
			List<ReportHeaderBean> header = objWholeData.getPolPodSummaryHeaderList();
			for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(header.get(i).getTitle());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, BookingSummaryResultBean objWholeData, XSSFCellStyle subHeaderStyle,int methodType, String method) {
		List<BookingSummary> lBookingSummary = objWholeData.getlBookingSummary();
		ArrayList<String> slotSet = objWholeData.getSlotSet();
		List<Map<String, Object>> resultlist = objWholeData.getResultList();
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
//			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0,stDI45 = 0, tDI45 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, 
					stODO20 = 0, tODO20 = 0, stODO40 = 0, tODO40 = 0,stOOGI20 = 0, tOOGI20 = 0, stOOGI40 = 0, tOOGI40 = 0,stFLEXI_20 = 0, stFLEXI_40 = 0, tFLEXI_20 = 0, tFLEXI_40 = 0, stoogslotLoss = 0, toogslotLoss = 0;
			double stweight = 0.0, tWeight = 0.0;
			int simco5_20 = 0, simco5_40 = 0, swo = 0, stotalempty = 0, stotalrefere = 0, soogslot = 0, semptymoves = 0, stotalladen = 0, stotalmoves = 0,simcoTotal = 0,unbilledamount=0,totalunbilledamount=0;
			int timco5_20 = 0, timco5_40 = 0, two = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot = 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0,timcoTotal = 0;
			int globalGrandTotal = 0;
			int index = 0;
			int topIndex = 0;
			for (int i = 0; i < lBookingSummary.size(); i++) {
				List<ReportHeaderBean> header = objWholeData.getPolPodSummaryHeaderList();

				if (i == 0) {

					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(0);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPol());

					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPod());

					cell = row.createCell(2);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getFpod());

					cell = row.createCell(3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPolIsoCode());

					cell = row.createCell(4);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPodIsoCode());

					cell = row.createCell(5);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getFpodIsoCode());

					cell = row.createCell(6);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getMloShortName());

					cell = row.createCell(7);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getStack());

					cell = row.createCell(8);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getSlotshortName());

					cell = row.createCell(9);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getSubslotShortName());
					
					
					cell = row.createCell(10);
					cell.setCellStyle(my_style2);
					if (lBookingSummary.get(i).getBookDtlId() != null && lBookingSummary.get(i).getBookDtlId() != "" && !lBookingSummary.get(i).getBookDtlId().isEmpty()) {
						cell.setCellValue(lBookingSummary.get(i).getBookDtlId());
					} else {
						cell.setCellValue("-");
					}
					
					int incre = 10;
					for (int j = 0; j < header.size(); j++) {
						cell.setCellStyle(my_style3);
						if (header.get(j).getId().equals("m20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getM20());
							stm20 += lBookingSummary.get(i).getM20();
							tm20 += stm20;
						}
						if (header.get(j).getId().equals("m40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getM40());
							stm40 += lBookingSummary.get(i).getM40();
							tm40 += lBookingSummary.get(i).getM40();
						}
						if (header.get(j).getId().equals("m45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getM45());
							stm45 += lBookingSummary.get(i).getM45();
							tm45 += lBookingSummary.get(i).getM45();
						}
						if (header.get(j).getId().equals("d20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getD20());
							std20 += lBookingSummary.get(i).getD20();
							td20 += lBookingSummary.get(i).getD20();

						}
						if (header.get(j).getId().equals("d40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getD40());
							std40 += lBookingSummary.get(i).getD40();
							td40 += lBookingSummary.get(i).getD40();
							;
						}
						if (header.get(j).getId().equals("d45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getD45());
							std45 += lBookingSummary.get(i).getD45();
							td45 += lBookingSummary.get(i).getD45();
						}
						if (header.get(j).getId().equals("r20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getR20());
							str20 += lBookingSummary.get(i).getR20();
							tr20 += lBookingSummary.get(i).getR20();

						}
						if (header.get(j).getId().equals("r40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getR40());
							str40 += lBookingSummary.get(i).getR40();
							tr40 += lBookingSummary.get(i).getR40();
						}
						if (header.get(j).getId().equals("oog20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOog20());
							stoog20 += lBookingSummary.get(i).getOog20();
							toog20 += lBookingSummary.get(i).getOog20();
						}
						if (header.get(j).getId().equals("oog40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOog40());
							stoog40 += lBookingSummary.get(i).getOog40();
							toog40 += lBookingSummary.get(i).getOog40();
						}
						if (header.get(j).getId().equals("ri20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getRi20());
							stri20 += lBookingSummary.get(i).getRi20();
							tri20 += lBookingSummary.get(i).getRi20();
						}
						if (header.get(j).getId().equals("ri40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getRi40());

							stri40 += lBookingSummary.get(i).getRi40();
							tri40 += stri40;
						}
						if (header.get(j).getId().equals("total20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotal20());

							stTotal20 += lBookingSummary.get(i).getTotal20();
							tTotal20 += lBookingSummary.get(i).getTotal20();

						}
						if (header.get(j).getId().equals("total40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotal40());

							sTotal40 += lBookingSummary.get(i).getTotal40();
							tTotal40 += lBookingSummary.get(i).getTotal40();

						}
						if (header.get(j).getId().equals("total_tues")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotal_tues());

							stTotal += lBookingSummary.get(i).getTotal_tues();
							tTotal += lBookingSummary.get(i).getTotal_tues();
						}
						if (header.get(j).getId().equals("mh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getMh40());
							stMH40 += lBookingSummary.get(i).getMh40();
							tMH40 += lBookingSummary.get(i).getMh40();
						}
						if (header.get(j).getId().equals("dh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDh40());
							stDH40 += lBookingSummary.get(i).getDh40();
							tDH40 += lBookingSummary.get(i).getDh40();
						}
						if (header.get(j).getId().equals("rh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getRh40());
							stRH40 += lBookingSummary.get(i).getRh40();
							tRH40 += lBookingSummary.get(i).getRh40();
						}
						if (header.get(j).getId().equals("di20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDi20());
							stDI20 += lBookingSummary.get(i).getDi20();
							tDI20 += lBookingSummary.get(i).getDi20();
						}
						if (header.get(j).getId().equals("di40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDi40());
							stDI40 += lBookingSummary.get(i).getDi40();
							tDI40 += lBookingSummary.get(i).getDi40();
						}
						
						if (header.get(j).getId().equals("di45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDi45());
							stDI45 += lBookingSummary.get(i).getDi45();
							tDI45 += lBookingSummary.get(i).getDi45();
						}
						
						if (header.get(j).getId().equals("mi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getMi20());
							stMI20 += lBookingSummary.get(i).getMi20();
							tMI20 += lBookingSummary.get(i).getMi20();
						}
						if (header.get(j).getId().equals("mi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getMi40());
							stMI40 += lBookingSummary.get(i).getMi40();
							tMI40 += lBookingSummary.get(i).getMi40();
						}
						
						
						if (header.get(j).getId().equals("odo20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOdo20());
							stODO20 += lBookingSummary.get(i).getOdo20();
							tODO20 += lBookingSummary.get(i).getOdo20();
						}
						
						if (header.get(j).getId().equals("odo40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOdo40());
							stODO40 += lBookingSummary.get(i).getOdo40();
							tODO40 += lBookingSummary.get(i).getOdo40();
						}
						
						
						if (header.get(j).getId().equals("oogi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOdo20());
							stOOGI20 += lBookingSummary.get(i).getOogi20();
							tOOGI20 += lBookingSummary.get(i).getOogi20();
						}
						
						if (header.get(j).getId().equals("oogi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOogi40());
							stOOGI40 += lBookingSummary.get(i).getOogi40();
							tOOGI40 += lBookingSummary.get(i).getOogi40();
						}						
						
						
						
						if (header.get(j).getId().equals("flexi_20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getFlexi_20());
							stFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
							tFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
						}
						if (header.get(j).getId().equals("flexi_40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getFlexi_40());
							stFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
							tFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
						}
						if (header.get(j).getId().equals("weight")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getWeight());
							stweight += lBookingSummary.get(i).getWeight();
							tWeight += lBookingSummary.get(i).getWeight();
						}
						if (header.get(j).getId().equals("oogsl")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOogsl());
							stoogslotLoss += lBookingSummary.get(i).getOogsl();
							toogslotLoss += lBookingSummary.get(i).getOogsl();
						}
						if (header.get(j).getId().equals("remarks")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getRemarks());
						}

						if (header.get(j).getId().equals("exvoyage")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getExvoyage());
						}
						if (header.get(j).getId().equals("wo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getWo());
					/*		swo += lBookingSummary.get(i).getWo();
							two += lBookingSummary.get(i).getWo();*/
						}

						if (header.get(j).getId().equals("im51_20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getIm51_20());
							simco5_20 += lBookingSummary.get(i).getIm51_20();
							timco5_20 += simco5_20;

						}
						if (header.get(j).getId().equals("im51_40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getIm51_40());
							simco5_40 += lBookingSummary.get(i).getIm51_40();
							timco5_40 += simco5_40;

						}
						/*
						 * if (header.get(j).getId().equals("stack")) { incre =
						 * incre + 1; cell = row.createCell(incre);
						 * cell.setCellStyle(my_style3);
						 * cell.setCellValue(lBookingSummary.get(i).getStack());
						 * }
						 */
						if (header.get(j).getId().equals("imCharge")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getImCharge());
						}
						if (header.get(j).getId().equals("invoiceTo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getInvoiceTo());
						}
						if (header.get(j).getId().equals("shipment")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getShipment());
						}
						if (header.get(j).getId().equals("special")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getSpecial());
						}
						if (header.get(j).getId().equals("billingTerms")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getBillingTerms());
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */
						if (header.get(j).getId().equals("totalEmpty")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalEmpty());
							stotalempty += lBookingSummary.get(i).getTotalEmpty();
							SEmptymoves += lBookingSummary.get(i).getTotalEmpty();
						}
						if (header.get(j).getId().equals("totalRefer")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalRefer());
							stotalrefere += lBookingSummary.get(i).getTotalRefer();
							Stotalrefere += lBookingSummary.get(i).getTotalRefer();
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getTotaloogSlot());
							soogslot += lBookingSummary.get(i).getTotaloogSlot();
							sToogslot += lBookingSummary.get(i).getTotaloogSlot();
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalEmptyMoves());
							semptymoves += lBookingSummary.get(i).getTotalEmptyMoves();
							tTotalempty += lBookingSummary.get(i).getTotalEmptyMoves();
						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalLatentMoves());
							stotalladen += lBookingSummary.get(i).getTotalLatentMoves();
							sTotalladen += lBookingSummary.get(i).getTotalLatentMoves();
						}
						if (header.get(j).getId().equals("totalMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalMoves());
							stotalmoves += lBookingSummary.get(i).getTotalMoves();
							Stotalmoves += lBookingSummary.get(i).getTotalMoves();
						}
						if (header.get(j).getId().equals("totalImco")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalImco());
							simcoTotal += lBookingSummary.get(i).getTotalImco();
							timcoTotal += lBookingSummary.get(i).getTotalImco();
						}
						if (header.get(j).getId().equals("provamount")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getProvamount());
							unbilledamount += lBookingSummary.get(i).getProvamount();
							totalunbilledamount += lBookingSummary.get(i).getProvamount();
							
						}
					}

					rCount = rCount + 1;
				} else {
					if (lBookingSummary.get(i).getPod().equals(lBookingSummary.get(i - 1).getPod())
							&& lBookingSummary.get(i).getPol().equals(lBookingSummary.get(i - 1).getPol())) {
						if (index == 0) {
							topIndex = rCount - 1;
						}

						System.out.println("seceinf if loop ");
						Cell cell1;
						Row row1 = excelsheet.createRow((short) rCount);
						cell1 = row1.createCell(0);
						cell1.setCellStyle(my_style2);
						// cell1.setCellStyle(merge_style);
						cell1.setCellValue(lBookingSummary.get(i).getPol());
						cell1 = row1.createCell(1);
						cell1.setCellStyle(my_style2);
						// cell1.setCellStyle(merge_style);
						cell1.setCellValue(lBookingSummary.get(i).getPod());
						// excelsheet.addMergedRegion(new
						// CellRangeAddress(topIndex, rCount, 0, 0));
						// excelsheet.addMergedRegion(new
						// CellRangeAddress(topIndex, rCount, 1, 1));
						index++;

						cell1 = row1.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getFpod());

						cell1 = row1.createCell(3);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getPolIsoCode());

						cell1 = row1.createCell(4);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getPodIsoCode());

						cell1 = row1.createCell(5);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getFpodIsoCode());

						cell1 = row1.createCell(6);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getMloShortName());

						cell1 = row1.createCell(7);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getStack());

						cell1 = row1.createCell(8);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getSlotshortName());

						cell1 = row1.createCell(9);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getSubslotShortName());

						cell1 = row1.createCell(10);
						cell1.setCellStyle(my_style2);
						if (lBookingSummary.get(i).getBookDtlId() != null && lBookingSummary.get(i).getBookDtlId() != "" && !lBookingSummary.get(i).getBookDtlId().isEmpty()) {
							cell1.setCellValue(lBookingSummary.get(i).getBookDtlId());
						} else {
							cell1.setCellValue("-");
						}
						
						int incre = 10;
						for (int j = 0; j < header.size(); j++) {
							cell1.setCellStyle(my_style3);
							if (header.get(j).getId().equals("m20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getM20());
								stm20 += lBookingSummary.get(i).getM20();
								tm20 += lBookingSummary.get(i).getM20();
							}
							if (header.get(j).getId().equals("m40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getM40());
								stm40 += lBookingSummary.get(i).getM40();
								tm40 += lBookingSummary.get(i).getM40();
							}
							if (header.get(j).getId().equals("m45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getM45());
								stm45 += lBookingSummary.get(i).getM45();
								tm45 += lBookingSummary.get(i).getM45();
							}
							if (header.get(j).getId().equals("d20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getD20());
								std20 += lBookingSummary.get(i).getD20();
								td20 += lBookingSummary.get(i).getD20();

							}
							if (header.get(j).getId().equals("d40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getD40());
								std40 += lBookingSummary.get(i).getD40();
								td40 += lBookingSummary.get(i).getD40();
							}
							if (header.get(j).getId().equals("d45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getD45());
								std45 += lBookingSummary.get(i).getD45();
								td45 += lBookingSummary.get(i).getD45();
							}
							if (header.get(j).getId().equals("r20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getR20());
								str20 += lBookingSummary.get(i).getR20();
								tr20 += lBookingSummary.get(i).getR20();
							}
							if (header.get(j).getId().equals("r40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getR40());
								str40 += lBookingSummary.get(i).getR40();
								tr40 += lBookingSummary.get(i).getR40();
							}
							if (header.get(j).getId().equals("oog20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOog20());
								stoog20 += lBookingSummary.get(i).getOog20();
								toog20 += lBookingSummary.get(i).getOog20();
							}
							if (header.get(j).getId().equals("oog40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOog40());
								stoog40 += lBookingSummary.get(i).getOog40();
								toog40 += lBookingSummary.get(i).getOog40();
							}
							if (header.get(j).getId().equals("ri20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getRi20());

								stri20 += lBookingSummary.get(i).getRi20();
								tri20 += lBookingSummary.get(i).getRi20();
							}
							if (header.get(j).getId().equals("ri40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getRi40());

								stri40 += lBookingSummary.get(i).getRi40();
								tri40 += lBookingSummary.get(i).getRi40();
							}
							if (header.get(j).getId().equals("total20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotal20());
								stTotal20 += lBookingSummary.get(i).getTotal20();
								tTotal20 += lBookingSummary.get(i).getTotal20();

							}
							if (header.get(j).getId().equals("total40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotal40());
								sTotal40 += lBookingSummary.get(i).getTotal40();
								tTotal40 += lBookingSummary.get(i).getTotal40();

							}
							if (header.get(j).getId().equals("total_tues")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotal_tues());
								stTotal += lBookingSummary.get(i).getTotal_tues();
								tTotal += lBookingSummary.get(i).getTotal_tues();
							}

							if (header.get(j).getId().equals("mh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getMh40());
								stMH40 += lBookingSummary.get(i).getMh40();
								tMH40 += lBookingSummary.get(i).getMh40();
							}
							if (header.get(j).getId().equals("dh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDh40());
								stDH40 += lBookingSummary.get(i).getDh40();
								tDH40 += lBookingSummary.get(i).getDh40();
							}
							if (header.get(j).getId().equals("rh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getRh40());
								stRH40 += lBookingSummary.get(i).getRh40();
								tRH40 += lBookingSummary.get(i).getRh40();
							}
							if (header.get(j).getId().equals("di20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDi20());
								stDI20 += lBookingSummary.get(i).getDi20();
								tDI20 += lBookingSummary.get(i).getDi20();
							}
							
							
							if (header.get(j).getId().equals("di40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDi40());
								stDI40 += lBookingSummary.get(i).getDi40();
								tDI40 += lBookingSummary.get(i).getDi40();
							}
							
							if (header.get(j).getId().equals("di45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDi45());
								stDI45 += lBookingSummary.get(i).getDi45();
								tDI45 += lBookingSummary.get(i).getDi45();
							}
							
							if (header.get(j).getId().equals("mi20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getMi20());
								stMI20 += lBookingSummary.get(i).getMi20();
								tMI20 += lBookingSummary.get(i).getMi20();
							}
							if (header.get(j).getId().equals("mi40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getMi40());
								stMI40 += lBookingSummary.get(i).getMi40();
								tMI40 += lBookingSummary.get(i).getMi40();
							}
							
							if (header.get(j).getId().equals("odo20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOdo20());
								stODO20 += lBookingSummary.get(i).getOdo20();
								tODO20 += lBookingSummary.get(i).getOdo20();
							}
							
							if (header.get(j).getId().equals("odo40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOdo40());
								stODO40 += lBookingSummary.get(i).getOdo40();
								tODO40 += lBookingSummary.get(i).getOdo40();
							}
							
							
							if (header.get(j).getId().equals("oogi20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOdo20());
								stOOGI20 += lBookingSummary.get(i).getOogi20();
								tOOGI20 += lBookingSummary.get(i).getOogi20();
							}
							
							if (header.get(j).getId().equals("oogi40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOogi40());
								stOOGI40 += lBookingSummary.get(i).getOogi40();
								tOOGI40 += lBookingSummary.get(i).getOogi40();
							}	
							
							
							if (header.get(j).getId().equals("flexi_20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getFlexi_20());
								stFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
								tFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
							}
							if (header.get(j).getId().equals("flexi_40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getFlexi_40());
								stFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
								tFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
							}

							if (header.get(j).getId().equals("weight")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getWeight());
								stweight += lBookingSummary.get(i).getWeight();
								tWeight += lBookingSummary.get(i).getWeight();
							}
							if (header.get(j).getId().equals("oogsl")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOogsl());
								stoogslotLoss += lBookingSummary.get(i).getOogsl();
								toogslotLoss += lBookingSummary.get(i).getOogsl();
							}
							if (header.get(j).getId().equals("remarks")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getRemarks());
							}

							if (header.get(j).getId().equals("exvoyage")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getExvoyage());
							}
							if (header.get(j).getId().equals("wo")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getWo());
							/*	swo += lBookingSummary.get(i).getWo();
								two += lBookingSummary.get(i).getWo();*/
							}

							if (header.get(j).getId().equals("im51_20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getIm51_20());
								simco5_20 += lBookingSummary.get(i).getIm51_20();
								timco5_20 += lBookingSummary.get(i).getIm51_20();

							}
							if (header.get(j).getId().equals("im51_40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getIm51_40());
								simco5_40 += lBookingSummary.get(i).getIm51_40();
								timco5_40 += lBookingSummary.get(i).getIm51_40();

							}
							if (header.get(j).getId().equals("imCharge")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getImCharge());
							}
							if (header.get(j).getId().equals("invoiceTo")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getInvoiceTo());
							}
							if (header.get(j).getId().equals("shipment")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getShipment());
							}
							if (header.get(j).getId().equals("special")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getSpecial());
							}
							if (header.get(j).getId().equals("billingTerms")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getBillingTerms());
							}
							/*
							 * if (header.get(j).getId().equals("stack")) {
							 * incre = incre + 1; cell1 =
							 * row1.createCell(incre);
							 * cell1.setCellStyle(my_style3);
							 * cell1.setCellValue(
							 * lBookingSummary.get(i).getStack()); }
							 */
							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalEmpty());
								stotalempty += lBookingSummary.get(i).getTotalEmpty();
								SEmptymoves += lBookingSummary.get(i).getTotalEmpty();
							}
							if (header.get(j).getId().equals("totalRefer")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalRefer());
								stotalrefere += lBookingSummary.get(i).getTotalRefer();
								Stotalrefere += lBookingSummary.get(i).getTotalRefer();
							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getTotaloogSlot());
								soogslot += lBookingSummary.get(i).getTotaloogSlot();
								sToogslot += lBookingSummary.get(i).getTotaloogSlot();
							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalEmptyMoves());
								semptymoves += lBookingSummary.get(i).getTotalEmptyMoves();
								tTotalempty += lBookingSummary.get(i).getTotalEmptyMoves();
							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalLatentMoves());
								stotalladen += lBookingSummary.get(i).getTotalLatentMoves();
								sTotalladen += lBookingSummary.get(i).getTotalLatentMoves();
							}
							if (header.get(j).getId().equals("totalMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalMoves());
								stotalmoves += lBookingSummary.get(i).getTotalMoves();
								Stotalmoves += lBookingSummary.get(i).getTotalMoves();
							}
							if (header.get(j).getId().equals("totalImco")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalImco());
								simcoTotal += lBookingSummary.get(i).getTotalImco();
								timcoTotal += lBookingSummary.get(i).getTotalImco();
							}
							if (header.get(j).getId().equals("provamount")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getProvamount());
								unbilledamount += lBookingSummary.get(i).getProvamount();
								totalunbilledamount += lBookingSummary.get(i).getProvamount();
								
								
							}
						}
						rCount = rCount + 1;
					} else {
						index = 0;
						topIndex = 0;
						Row row2 = excelsheet.createRow((short) rCount);
						Cell cell2 = row2.createCell(0);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 9));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(" Total For " + lBookingSummary.get(i - 1).getPol() + " to " + lBookingSummary.get(i - 1).getPod());

						cell2 = row2.createCell(1);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(2);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(3);
						cell2.setCellStyle(totalStyle);
						// int incre1 = 3;
						for (int j = 4; j < header.size(); j++) {
							cell2.setCellStyle(totalStyle1);
							if (header.get(j).getId().equals("m20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stm20);
								stm20 = 0;

							}
							if (header.get(j).getId().equals("m40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stm40);
								stm40 = 0;

							}
							if (header.get(j).getId().equals("m45")) {
								cell2 = row2.createCell(j);

								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellValue(stm45);
								stm45 = 0;

							}
							if (header.get(j).getId().equals("d20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std20);
								std20 = 0;
							}
							if (header.get(j).getId().equals("d40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std40);
								std40 = 0;
							}
							if (header.get(j).getId().equals("d45")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std45);
								std45 = 0;

							}
							if (header.get(j).getId().equals("r20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(str20);
								str20 = 0;

							}
							if (header.get(j).getId().equals("r40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(str40);
								str40 = 0;

							}
							if (header.get(j).getId().equals("oog20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoog20);
								stoog20 = 0;

							}
							if (header.get(j).getId().equals("oog40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoog40);
								stoog40 = 0;

							}
							if (header.get(j).getId().equals("ri20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stri20);
								stri20 = 0;

							}
							if (header.get(j).getId().equals("ri40")) {

								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stri40);
								stri40 = 0;

							}
							if (header.get(j).getId().equals("total20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stTotal20);
								System.out.println("total " + stTotal20);
								stTotal20 = 0;

							}
							if (header.get(j).getId().equals("total40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sTotal40);
								System.out.println("total " + sTotal40);
								sTotal40 = 0;

							}
							if (header.get(j).getId().equals("total_tues")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stTotal);
								System.out.println("total " + stTotal);
								stTotal = 0;

							}

							if (header.get(j).getId().equals("mh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMH40);
								stMH40 = 0;

							}
							if (header.get(j).getId().equals("dh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDH40);
								stDH40 = 0;

							}
							if (header.get(j).getId().equals("rh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stRH40);
								stRH40 = 0;

							}
							if (header.get(j).getId().equals("di20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI20);
								stDI20 = 0;

							}
							
							if (header.get(j).getId().equals("di40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI40);
								stDI40 = 0;

							}
							
							if (header.get(j).getId().equals("di45")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI45);
								stDI45 = 0;

							}
							
							
							if (header.get(j).getId().equals("mi20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMI20);
								stMI20 = 0;

							}
							if (header.get(j).getId().equals("mi40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMI40);
								stMI40 = 0;
							}
							
							
							if (header.get(j).getId().equals("odo20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stODO20);
								stODO20 = 0;

							}
							if (header.get(j).getId().equals("odo40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stODO40);
								stODO40 = 0;
							}
							
							
							if (header.get(j).getId().equals("oogi20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stOOGI20);
								stOOGI20 = 0;

							}
							if (header.get(j).getId().equals("oogi40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stOOGI40);
								stOOGI40 = 0;
							}
							
							
							
							if (header.get(j).getId().equals("flexi_20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stFLEXI_20);
								stFLEXI_20 = 0;

							}
							if (header.get(j).getId().equals("flexi_40")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stFLEXI_40);
								stFLEXI_40 = 0;

							}
							if (header.get(j).getId().equals("weight")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellValue(stweight);
								stweight = 0;

							}
							if (header.get(j).getId().equals("oogsl")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoogslotLoss);
								stoogslotLoss = 0;

							}

							if (header.get(j).getId().equals("remarks")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}

							if (header.get(j).getId().equals("exvoyage")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("special")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("billingTerms")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("im51_20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(lBookingSummary.get(i).getIm51_20());
								simco5_20 = lBookingSummary.get(i).getIm51_20();

							}
							if (header.get(j).getId().equals("im51_40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(lBookingSummary.get(i).getIm51_40());
								simco5_40 = lBookingSummary.get(i).getIm51_40();

							}
							if (header.get(j).getId().equals("stack")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							if (header.get(j).getId().equals("imCharge")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							if (header.get(j).getId().equals("invoicTo")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("shipment")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalempty);
								stotalempty = 0;

							}
							if (header.get(j).getId().equals("totalRefer")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalrefere);
								stotalrefere = 0;

							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(soogslot);
								soogslot = 0;

							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(semptymoves);
								semptymoves = 0;

							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalladen);
								stotalladen = 0;

							}
							if (header.get(j).getId().equals("totalMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalmoves);
								stotalmoves = 0;

							}
							if (header.get(j).getId().equals("totalImco")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(simcoTotal);
								simcoTotal = 0;
							}
							if (header.get(j).getId().equals("provamount")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(unbilledamount);
								unbilledamount=0;
								
							}
							

						}
						rCount = rCount + 1;

						Row row3 = excelsheet.createRow((short) rCount);

						Cell cell3 = row3.createCell(0);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPol());

						cell3 = row3.createCell(1);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPod());

						cell3 = row3.createCell(2);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getFpod());

						cell3 = row3.createCell(3);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPolIsoCode());

						cell3 = row3.createCell(4);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPodIsoCode());

						cell3 = row3.createCell(5);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getFpodIsoCode());

						cell3 = row3.createCell(6);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getMloShortName());

						cell3 = row3.createCell(7);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getStack());

						cell3 = row3.createCell(8);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getSlotshortName());

						cell3 = row3.createCell(9);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getSubslotShortName());
						
						
						cell3 = row3.createCell(10);
						cell3.setCellStyle(my_style2);
						if (lBookingSummary.get(i).getBookDtlId() != null && lBookingSummary.get(i).getBookDtlId() != "" && !lBookingSummary.get(i).getBookDtlId().isEmpty()) {
							cell3.setCellValue(lBookingSummary.get(i).getBookDtlId());
						} else {
							cell3.setCellValue("-");
						}
						// int incre2 = 3;
						for (int j = 10; j < header.size(); j++) {
							cell3.setCellStyle(my_style3);
							if (header.get(j).getId().equals("m20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getM20());
								stm20 += lBookingSummary.get(i).getM20();
								tm20 += lBookingSummary.get(i).getM20();
								;

							}
							if (header.get(j).getId().equals("m40")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getM40());
								stm40 += lBookingSummary.get(i).getM40();
								tm40 += lBookingSummary.get(i).getM40();
							}
							if (header.get(j).getId().equals("m45")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getM45());
								stm45 += lBookingSummary.get(i).getM45();
								tm45 += lBookingSummary.get(i).getM45();
							}
							if (header.get(j).getId().equals("d20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getD20());
								std20 += lBookingSummary.get(i).getD20();
								td20 += lBookingSummary.get(i).getD20();
							}
							if (header.get(j).getId().equals("d40")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getD40());
								std40 += lBookingSummary.get(i).getD40();
								td40 += lBookingSummary.get(i).getD40();
							}
							if (header.get(j).getId().equals("d45")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getD45());
								std45 += lBookingSummary.get(i).getD45();
								td45 += lBookingSummary.get(i).getD45();
							}
							if (header.get(j).getId().equals("r20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getR20());
								str20 += lBookingSummary.get(i).getR20();
								tr20 += lBookingSummary.get(i).getR20();
							}
							if (header.get(j).getId().equals("r40")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getR40());
								str40 += lBookingSummary.get(i).getR40();
								tr40 += lBookingSummary.get(i).getR40();
							}
							if (header.get(j).getId().equals("oog20")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOog20());
								stoog20 += lBookingSummary.get(i).getOog20();
								toog20 += lBookingSummary.get(i).getOog20();
							}
							if (header.get(j).getId().equals("oog40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOog40());
								stoog40 += lBookingSummary.get(i).getOog40();
								toog40 += lBookingSummary.get(i).getOog40();
							}
							if (header.get(j).getId().equals("ri20")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getRi20());
								stri20 += lBookingSummary.get(i).getRi20();
								tri20 += lBookingSummary.get(i).getRi20();
							}
							if (header.get(j).getId().equals("ri40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getRi40());
								stri40 += lBookingSummary.get(i).getRi40();
								tri40 += lBookingSummary.get(i).getRi40();
							}
							if (header.get(j).getId().equals("total20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotal20());
								stTotal20 += lBookingSummary.get(i).getTotal20();
								tTotal20 += lBookingSummary.get(i).getTotal20();
							}
							if (header.get(j).getId().equals("total40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotal40());
								sTotal40 += lBookingSummary.get(i).getTotal40();
								tTotal40 += lBookingSummary.get(i).getTotal40();
							}
							if (header.get(j).getId().equals("total_tues")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotal_tues());
								stTotal += lBookingSummary.get(i).getTotal_tues();
								tTotal += lBookingSummary.get(i).getTotal_tues();
							}

							if (header.get(j).getId().equals("mh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getMh40());
								stMH40 += lBookingSummary.get(i).getMh40();
								tMH40 += lBookingSummary.get(i).getMh40();
							}
							if (header.get(j).getId().equals("dh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDh40());
								stDH40 += lBookingSummary.get(i).getDh40();
								tDH40 += lBookingSummary.get(i).getDh40();
							}
							if (header.get(j).getId().equals("rh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getRh40());
								stRH40 += lBookingSummary.get(i).getRh40();
								tRH40 += lBookingSummary.get(i).getRh40();
							}
							if (header.get(j).getId().equals("di20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDi20());
								stDI20 += lBookingSummary.get(i).getDi20();
								tDI20 += lBookingSummary.get(i).getDi20();
							}
							if (header.get(j).getId().equals("di40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDi40());
								stDI40 += lBookingSummary.get(i).getDi40();
								tDI40 += lBookingSummary.get(i).getDi40();
							}
							
							if (header.get(j).getId().equals("di45")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDi45());
								stDI45 += lBookingSummary.get(i).getDi45();
								tDI45 += lBookingSummary.get(i).getDi45();
							}
							
							if (header.get(j).getId().equals("mi20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getMi20());
								stMI20 += lBookingSummary.get(i).getMi20();
								tMI20 += lBookingSummary.get(i).getMi20();
							}
							if (header.get(j).getId().equals("mi40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getMi40());
								stMI40 += lBookingSummary.get(i).getMi40();
								tMI40 += lBookingSummary.get(i).getMi40();
							}
							
							
							
		                    if (header.get(j).getId().equals("odo20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOdo20());
								stODO20 += lBookingSummary.get(i).getOdo20();
								tODO20 += lBookingSummary.get(i).getOdo20();
							}
							if (header.get(j).getId().equals("odo40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOdo40());
								stODO40 += lBookingSummary.get(i).getOdo40();
								tODO40 += lBookingSummary.get(i).getOdo40();
							}
							
							if (header.get(j).getId().equals("oogi20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOogi20());
								stOOGI20 += lBookingSummary.get(i).getOogi20();
								tOOGI20 += lBookingSummary.get(i).getOogi20();
							}
							if (header.get(j).getId().equals("oogi40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOogi40());
								stOOGI40 += lBookingSummary.get(i).getOogi40();
								tOOGI40 += lBookingSummary.get(i).getOogi40();
							}
							
							
							
							if (header.get(j).getId().equals("flexi_20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getFlexi_20());
								stFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
								tFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
							}
							if (header.get(j).getId().equals("flexi_40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getFlexi_40());
								stFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
								tFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
							}

							if (header.get(j).getId().equals("weight")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getWeight());
								stweight += lBookingSummary.get(i).getWeight();
								tWeight += lBookingSummary.get(i).getWeight();
							}
							if (header.get(j).getId().equals("oogsl")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOogsl());
								stoogslotLoss += lBookingSummary.get(i).getOogsl();
								toogslotLoss += lBookingSummary.get(i).getOogsl();
							}
							if (header.get(j).getId().equals("remarks")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getRemarks());
							}

							if (header.get(j).getId().equals("exvoyage")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getExvoyage());
							}
							if (header.get(j).getId().equals("wo")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getWo());
						/*		swo += lBookingSummary.get(i).getWo();
								two += lBookingSummary.get(i).getWo();*/
							}

							if (header.get(j).getId().equals("im51_20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getIm51_20());
								simco5_20 += lBookingSummary.get(i).getIm51_20();
								timco5_20 += simco5_20;

							}
							if (header.get(j).getId().equals("im51_40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getIm51_40());
								simco5_40 += lBookingSummary.get(i).getIm51_40();
								timco5_40 += lBookingSummary.get(i).getIm51_40();

							}

							if (header.get(j).getId().equals("stack")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getStack());
							}
							if (header.get(j).getId().equals("imCharge")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getImCharge());
							}
							if (header.get(j).getId().equals("invoiceTo")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getInvoiceTo());
							}
							if (header.get(j).getId().equals("shipment")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getShipment());
							}
							if (header.get(j).getId().equals("special")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getSpecial());
							}
							if (header.get(j).getId().equals("billingTerms")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getBillingTerms());
							}

							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalEmpty());
								stotalempty += lBookingSummary.get(i).getTotalEmpty();
								SEmptymoves += lBookingSummary.get(i).getTotalEmpty();
							}
							if (header.get(j).getId().equals("totalRefer")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalRefer());
								stotalrefere += lBookingSummary.get(i).getTotalRefer();
								Stotalrefere += lBookingSummary.get(i).getTotalRefer();
							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getTotaloogSlot());
								soogslot += lBookingSummary.get(i).getTotaloogSlot();
								sToogslot += lBookingSummary.get(i).getTotaloogSlot();
							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalEmptyMoves());
								semptymoves += lBookingSummary.get(i).getTotalEmptyMoves();
								tTotalempty += lBookingSummary.get(i).getTotalEmptyMoves();
							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalLatentMoves());
								stotalladen += lBookingSummary.get(i).getTotalLatentMoves();
								sTotalladen += lBookingSummary.get(i).getTotalLatentMoves();
							}
							if (header.get(j).getId().equals("totalMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalMoves());
								stotalmoves += lBookingSummary.get(i).getTotalMoves();
								Stotalmoves += lBookingSummary.get(i).getTotalMoves();
							}
							if (header.get(j).getId().equals("totalImco")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalImco());
								simcoTotal += lBookingSummary.get(i).getTotalImco();
								timcoTotal += lBookingSummary.get(i).getTotalImco();
							}
							if (header.get(j).getId().equals("provamount")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getProvamount());
								unbilledamount += lBookingSummary.get(i).getProvamount();
								totalunbilledamount += lBookingSummary.get(i).getProvamount();
								
							}
							

						}
						rCount = rCount + 1;
					}

				}

				if (i == lBookingSummary.size() - 1) {
					System.out.println("third if loop ");
					Row row4 = excelsheet.createRow((short) rCount);
					Cell cell4 = row4.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 9));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(" Total For " + lBookingSummary.get(i).getPol() + "" + "" + " to " + "" + lBookingSummary.get(i).getPod());

					cell4 = row4.createCell(1);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(2);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(3);
					cell4.setCellStyle(totalStyle);
					for (int j = 4; j < header.size(); j++) {
						cell4.setCellStyle(totalStyle1);
						if (header.get(j).getId().equals("m20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellValue(stm20);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						if (header.get(j).getId().equals("m40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stm40);

						}
						if (header.get(j).getId().equals("m45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stm45);

						}
						if (header.get(j).getId().equals("d20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std20);

						}
						if (header.get(j).getId().equals("d40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std40);

						}
						if (header.get(j).getId().equals("d45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std45);

						}
						if (header.get(j).getId().equals("r20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(str20);

						}
						if (header.get(j).getId().equals("r40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(str40);

						}
						if (header.get(j).getId().equals("oog20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoog20);

						}
						if (header.get(j).getId().equals("oog40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoog40);
						}
						if (header.get(j).getId().equals("ri20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stri20);

						}
						if (header.get(j).getId().equals("ri40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stri40);

						}
						if (header.get(j).getId().equals("total20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stTotal20);
						}
						if (header.get(j).getId().equals("total40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sTotal40);

						}
						if (header.get(j).getId().equals("total_tues")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stTotal);

						}

						if (header.get(j).getId().equals("mh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMH40);

						}
						if (header.get(j).getId().equals("dh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDH40);

						}
						if (header.get(j).getId().equals("rh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stRH40);

						}
						if (header.get(j).getId().equals("di20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI20);

						}
						if (header.get(j).getId().equals("di40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI40);

						}
						
						if (header.get(j).getId().equals("di45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI45);

						}
						
						if (header.get(j).getId().equals("mi20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMI20);

						}
						if (header.get(j).getId().equals("mi40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMI40);

						}
						
						
						if (header.get(j).getId().equals("odo20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stODO20);

						}
						if (header.get(j).getId().equals("odo40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stODO40);

						}
						
						if (header.get(j).getId().equals("oogi20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stOOGI20);

						}
						if (header.get(j).getId().equals("oogi40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stOOGI40);

						}						
						
						
						if (header.get(j).getId().equals("flexi_20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stFLEXI_20);

						}
						if (header.get(j).getId().equals("flexi_40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stFLEXI_40);

						}

						if (header.get(j).getId().equals("weight")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellValue(stweight);

						}
						if (header.get(j).getId().equals("oogsl")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoogslotLoss);

						}

						if (header.get(j).getId().equals("remarks")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);

						}

						if (header.get(j).getId().equals("exvoyage")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);

						}
						if (header.get(j).getId().equals("wo")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
		

						}

						if (header.get(j).getId().equals("im51_20")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(simco5_20);

						}
						if (header.get(j).getId().equals("im51_40")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(simco5_40);

						}

						/*
						 * if (header.get(j).getId().equals("stack")) { cell4 =
						 * row4.createCell(j);
						 * 
						 * cell4.setCellStyle(totalStyle1);
						 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * 
						 * }
						 */
						if (header.get(j).getId().equals("imCharge")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
	

						}
						if (header.get(j).getId().equals("invoicTo")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
			

						}
						if (header.get(j).getId().equals("billingTerms")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
				

						}
						if (header.get(j).getId().equals("special")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
			

						}
						if (header.get(j).getId().equals("shipment")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

						}

						if (header.get(j).getId().equals("totalEmpty")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalempty);
							stotalempty = 0;

						}
						if (header.get(j).getId().equals("totalRefer")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalrefere);
							stotalrefere = 0;

						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(soogslot);
							soogslot = 0;

						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(semptymoves);
							semptymoves = 0;

						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalladen);
							stotalladen = 0;

						}
						if (header.get(j).getId().equals("totalMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalmoves);
							stotalmoves = 0;

						}
						if (header.get(j).getId().equals("totalImco")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(simcoTotal);
							simcoTotal = 0;
						}
						if (header.get(j).getId().equals("provamount")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(unbilledamount);
							unbilledamount=0;
						}
						

					}
					rCount = rCount + 1;
					Row row5 = excelsheet.createRow((short) rCount);
					Cell cell5 = row5.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 9));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(1);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(2);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(3);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(4);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(5);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(6);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(7);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(8);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(9);
					cell5.setCellStyle(totalStyle);

					for (int j = 10; j < header.size(); j++) {
						cell5.setCellStyle(totalStyle1);
						if (header.get(j).getId().equals("m20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm20);
						}
						if (header.get(j).getId().equals("m40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm40);
						}
						if (header.get(j).getId().equals("m45")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm45);
						}
						if (header.get(j).getId().equals("d20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td20);

						}
						if (header.get(j).getId().equals("d40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td40);
						}
						if (header.get(j).getId().equals("d45")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td45);
						}
						if (header.get(j).getId().equals("r20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tr20);
						}
						if (header.get(j).getId().equals("r40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tr40);
						}
						if (header.get(j).getId().equals("oog20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toog20);
						}
						if (header.get(j).getId().equals("oog40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toog40);
						}
						if (header.get(j).getId().equals("ri20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tri20);
						}
						if (header.get(j).getId().equals("ri40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tri40);
						}
						if (header.get(j).getId().equals("total20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal20);
						}
						if (header.get(j).getId().equals("total40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal40);
						}
						if (header.get(j).getId().equals("total_tues")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal);
						}

						if (header.get(j).getId().equals("mh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMH40);
						}
						if (header.get(j).getId().equals("dh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDH40);
						}
						if (header.get(j).getId().equals("rh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tRH40);
						}
						if (header.get(j).getId().equals("di20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI20);
						}
						if (header.get(j).getId().equals("di40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI40);
						}
						
						if (header.get(j).getId().equals("di45")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI45);
						}
												
						
						if (header.get(j).getId().equals("mi20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMI20);
						}
						if (header.get(j).getId().equals("mi40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMI40);
						}
						
						if (header.get(j).getId().equals("odo20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tODO20);
						}
						if (header.get(j).getId().equals("odo40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tODO40);
						}
						
						if (header.get(j).getId().equals("oogi20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tOOGI20);
						}
						if (header.get(j).getId().equals("oogi40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tOOGI40);
						}
						
						
						
						
						if (header.get(j).getId().equals("flexi_20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tFLEXI_20);
						}
						if (header.get(j).getId().equals("flexi_40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tFLEXI_40);
						}

						if (header.get(j).getId().equals("weight")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellValue(Math.round(tWeight));
						}

						if (header.get(j).getId().equals("oogsl")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toogslotLoss);
						}
						if (header.get(j).getId().equals("remarks")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}

						if (header.get(j).getId().equals("exvoyage")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("special")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("billingTerms")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */

						if (header.get(j).getId().equals("wo")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(two);
						}
						if (header.get(j).getId().equals("im51_20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(timco5_20);
						}
						if (header.get(j).getId().equals("im51_40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(timco5_40);
						}
						/*
						 * if (header.get(j).getId().equals("stack")) { cell5 =
						 * row5.createCell(j); cell5.setCellStyle(totalStyle1);
						 * }
						 */
						/*
						 * if (header.get(j).getId().equals("imCharge")) { cell5
						 * = row5.createCell(j);
						 * cell5.setCellStyle(totalStyle1); }
						 */
						if (header.get(j).getId().equals("invoiceTo")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("shipment")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("totalEmpty")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(SEmptymoves);
						}
						if (header.get(j).getId().equals("totalRefer")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(Stotalrefere);
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(sToogslot);
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotalempty);
						}

						if (header.get(j).getId().equals("totalLatentMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(sTotalladen);
						}

						if (header.get(j).getId().equals("totalMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(Stotalmoves);
						}
						if (header.get(j).getId().equals("imCharge")) {
							cell5 = row5.createCell(j);

							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);

						}
						if (header.get(j).getId().equals("totalImco")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(timcoTotal);
						}
						if (header.get(j).getId().equals("provamount")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(totalunbilledamount);
						}
						

					}
					globalGrandTotal = rCount + 2;
				}

			}

			if(methodType == 0){
				if(!method.equalsIgnoreCase("Schedule")) {
				slotCalculationMethod(excelsheet, workbook, globalGrandTotal, slotSet, resultlist, subHeaderStyle,objWholeData);
				}else {
					slotCalculationMethodschedule(excelsheet, workbook, globalGrandTotal, slotSet, resultlist, subHeaderStyle,objWholeData);
				}
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@SuppressWarnings("unchecked")
	private void slotCalculationMethodschedule(XSSFSheet excelsheet, XSSFWorkbook workbook, int globalGrandTotal, ArrayList<String> slotSet, List<Map<String, Object>> resultlist,
			XSSFCellStyle subHeaderStyle, BookingSummaryResultBean objWholeData) {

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
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int i = 0; i < slotSet.size(); i++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotSet.get(i));

			cell = row.createCell(slotPosition + 1);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 2);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 3);
			cell.setCellStyle(subHeaderStyle);
			excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition+1, (short) slotPosition + 4));
//			cell = row.createCell(slotPosition + 4);
//			cell.setCellStyle(subHeaderStyle);
//			cell = row.createCell(slotPosition + 5);
//			cell.setCellStyle(subHeaderStyle);

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");
			
//			cell1 = row1.createCell(slotPosition + 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("Flexi 20");
//
//			cell1 = row1.createCell(slotPosition + 4);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("Flexi 40");
			
			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			slotPosition += 3;
		}

		cell = row.createCell(++slotPosition);
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition+1, (short) slotPosition + 4));
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");

		cell = row.createCell(slotPosition + 1);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 2);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 3);
		cell.setCellStyle(subHeaderStyle);
//		cell = row.createCell(slotPosition + 4);
//		cell.setCellStyle(subHeaderStyle);
//		cell = row.createCell(slotPosition + 5);
//		cell.setCellStyle(subHeaderStyle);

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");
		
//		cell1 = row1.createCell(slotPosition + 3);
//		cell1.setCellStyle(subHeaderStyle);
//		cell1.setCellValue("Flexi 20");
//		
//		cell1 = row1.createCell(slotPosition + 4);
//		cell1.setCellStyle(subHeaderStyle);
//		cell1.setCellValue("Flexi 40");

		cell1 = row1.createCell(slotPosition + 3);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");
		globalGrandTotal = globalGrandTotal + 2;

		// first iterate the slotSet to get the headers
		// get one of the item.
		// iterate the resultlist and check whether it maps the given key
		// if it matches, get the object and print.
		slotSet.add("TOTAL");
		String polComp = "";
		String podComp = "";
		int tsum20 = 0;
		int tsum40 = 0, tTotal,tfl20,tfl40;
		double tweight = 0;
		ArrayList<Map> grandTotalList = new ArrayList<>();
		Map<String, Map<String, Double>> map = new HashMap<>();
		Map<String, Map<String, Double>> gtmap = new HashMap<>();
		for (Map topheader : resultlist) {
			String pol = (String) topheader.get("POL");
			String pod = (String) topheader.get("POD");

			if ((!polComp.equals(pol) && !polComp.isEmpty()) || (!podComp.isEmpty() && !podComp.equals(pod))) {
				int temp = 2;
				Row row3 = excelsheet.createRow((short) globalGrandTotal++);
				excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(totalStyle);
				cell3.setCellValue("Sub Total For " + polComp);
				grandTotalList.add(map);

				for (String header : slotSet) {

					if (map.containsKey(header))
						tsum20 = map.get(header).get("sum20").intValue();
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum20);

					tsum40 = map.get(header).get("sum40").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum40);

					tTotal = map.get(header).get("totaltues").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tTotal);
					
//					tfl20 = map.get(header).get("flexii20").intValue();
//					;
//					cell3 = row3.createCell(temp++);
//					cell3.setCellStyle(totalStyle);
//					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell3.setCellValue(tfl20);
//					
//					tfl40 = map.get(header).get("flexii40").intValue();
//					;
//					cell3 = row3.createCell(temp++);
//					cell3.setCellStyle(totalStyle);
//					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell3.setCellValue(tfl40);

					tweight = map.get(header).get("totlWeight").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellValue(tweight);

				}
			}

			map = new HashMap<>();
			polComp = pol;
			podComp = pod;
			int slotTotIndex = 2;
			Row row2 = excelsheet.createRow((short) globalGrandTotal++);
			// excelsheet.addMergedRegion(new CellRangeAddress((short)
			// globalGrandTotal, (short) globalGrandTotal, 0, 1));
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pol);
			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pod);
			// for creation of sub total
			for (String header : slotSet) {
				BookingSummaryDto obj = (BookingSummaryDto) topheader.get(header);

//			    if (obj instanceof Map) {
//			        Map<String, Object> mapObj = (Map<String, Object>) obj;
//
//			        try {
			            if (obj != null) {
			                Double sum20 = parseDouble(obj.getSum20());
			                Double sum40 = parseDouble(obj.getSum40());
			                Double totaltues = parseDouble(obj.getTotaltues());
//			                Double totalFl20 = parseDouble(obj.getFlexii20());
//			                Double totalFl40 = parseDouble(obj.getFlexii40());
			                Double totalFl20 = 0.0;
			                Double totalFl40 = 0.0;
			                Double totlWeight = parseDouble(obj.getTotlWeight());

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			                cell2.setCellValue(sum20);

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			                cell2.setCellValue(sum40);

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			                cell2.setCellValue(totaltues);

//			                cell2 = row2.createCell(slotTotIndex++);
//			                cell2.setCellStyle(my_style3);
//			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
//			                cell2.setCellValue(totalFl20);
//
//			                cell2 = row2.createCell(slotTotIndex++);
//			                cell2.setCellStyle(my_style3);
//			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
//			                cell2.setCellValue(totalFl40);

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellValue(totlWeight);

			                // Slot, <summ20, 100>>
			                // Insert or Update the
			                updateMap(map, header, sum20, sum40, totaltues, totalFl20, totalFl40, totlWeight);

			                // grand
			                updateMap(gtmap, header, sum20, sum40, totaltues, totalFl20, totalFl40, totlWeight);
			            }
//			        } catch (NumberFormatException e) {
//			            System.out.println("Error parsing number for header: " + header + " - " + e.getMessage());
//			        }
//			    } else {
//			        System.out.println("The object for header " + header + " is not of type Map. It is of type: " + (obj != null ? obj.getClass().getName() : "null"));
//			    }
			}

			// for printing sub total

		}
		Row row4 = excelsheet.createRow((short) globalGrandTotal++);
		Cell cell4 = row4.createCell(0);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Sub Total For " + polComp);
		grandTotalList.add(map);
		int temp2 = 2;
		System.out.println("temp2");
		System.out.println(temp2);
		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (map.containsKey(header))
				tsum20 = (map.get(header).get("sum20")).intValue();
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum20);

			if (map.get(header).get("sum40") != null) {
				tsum40 = (map.get(header).get("sum40")).intValue();
			} else {
				tsum40 = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum40);

			if (map.get(header).get("totaltues") != null) {
				tTotal = (map.get(header).get("totaltues")).intValue();
			} else {
				tTotal = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tTotal);

//			if (map.get(header).get("flexii20") != null) {
//				tfl20 = (map.get(header).get("flexii20")).intValue();
//			} else {
//				tfl20 = 0;
//			}			
//			cell4 = row4.createCell(temp2++);
//			cell4.setCellStyle(totalStyle);
//			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell4.setCellValue(tfl20);
//
//			if (map.get(header).get("flexii40") != null) {
//				tfl40 = (map.get(header).get("flexii40")).intValue();
//			} else {
//				tfl40 = 0;
//			}	
//			cell4 = row4.createCell(temp2++);
//			cell4.setCellStyle(totalStyle);
//			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell4.setCellValue(tfl40);

			if (map.get(header).get("totlWeight") != null) {
				tweight = map.get(header).get("totlWeight").intValue();
			} else {
				tweight = 0;
			}	
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellValue(tweight);
			System.out.println(temp2);

		}

		Row row5 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell5 = row5.createCell(0);
		cell5.setCellStyle(totalStyle);
		cell5.setCellValue("Grand Total");

		cell5 = row5.createCell(1);
		cell5.setCellStyle(totalStyle);
		int temp3 = 2;

		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (gtmap.containsKey(header))
				tsum20 = gtmap.get(header).get("sum20").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum20);

			tsum40 = gtmap.get(header).get("sum40").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum40);

			tTotal = gtmap.get(header).get("totaltues").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tTotal);
			
//			tfl20 = gtmap.get(header).get("flexii20").intValue();
//			cell5 = row5.createCell(temp3++);
//			cell5.setCellStyle(totalStyle);
//			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell5.setCellValue(tfl20);
//			
//			tfl40 = gtmap.get(header).get("flexii40").intValue();
//			cell5 = row5.createCell(temp3++);
//			cell5.setCellStyle(totalStyle);
//			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell5.setCellValue(tfl40);

			tweight = Math.round(gtmap.get(header).get("totlWeight"));
			;
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellValue(tweight);

		}
		
		
		List<BookingSummary> allocationList = new ArrayList<>();
		String sector = bookingSummaryDAO.getsectorCode(objWholeData.getHeaderDetails().getVoyageNo());
		allocationList = bookingSummaryDAO.getAllocationTeus(objWholeData.getHeaderDetails().getVesselId(),sector);
		
		 BigDecimal slotAllocateUs1 = allocationList.get(0).getSlotallocteus();
	        BigDecimal slotAllocaweight1 = allocationList.get(0).getSlotallocweight();
		
		Row row6 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell6 = row6.createCell(0);
		cell6.setCellStyle(totalStyle);
		cell6.setCellValue("BTL");

		cell6 = row6.createCell(1);
		cell6.setCellStyle(totalStyle);
		int temp4 = 2;
		

		for (String header : slotSet) {

		    tTotal = 0;
		    tweight = 0;

		    cell6 = row6.createCell(temp4++);
		    cell6.setCellStyle(totalStyle);
		    cell6.setCellType(Cell.CELL_TYPE_NUMERIC); 
		    cell6.setCellValue("");  

		    cell6 = row6.createCell(temp4++);
		    cell6.setCellStyle(totalStyle);
		    cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		    cell6.setCellValue("");   

		    
		    if (header.equalsIgnoreCase("TOTAL")) {

		      
		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue(slotAllocateUs1.doubleValue());

		        tweight = Math.round(gtmap.get(header).get("totlWeight"));
		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue(slotAllocaweight1.doubleValue());

		    } else {
		       
		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue("");

		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue("");
		    }
		}
		
		
		Row row7 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell7 = row7.createCell(0);
		cell7.setCellStyle(totalStyle);
		cell7.setCellValue("Balance Space Available");

		cell7 = row7.createCell(1);
		cell7.setCellStyle(totalStyle);
		int temp5 = 2;

		for (String header : slotSet) {

		    tTotal = 0;
		    tweight = 0;

		    cell7 = row7.createCell(temp5++);
		    cell7.setCellStyle(totalStyle);
		    cell7.setCellType(Cell.CELL_TYPE_NUMERIC); 
		    cell7.setCellValue("");  

		    cell7 = row7.createCell(temp5++);
		    cell7.setCellStyle(totalStyle);
		    cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		    cell7.setCellValue("");   

		  
		    if (header.equalsIgnoreCase("TOTAL")) {

		        tTotal = gtmap.get(header).get("totaltues").intValue();
		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue(slotAllocateUs1.doubleValue() - tTotal);

		       tweight = Math.round(gtmap.get(header).get("totlWeight"));
		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue(slotAllocaweight1.doubleValue() - tweight);

		    } else {
		        // For other headers show blank
		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue("");

		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue("");
		    }
		}
		
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		Row rowalloc1 = excelsheet.createRow((short) globalGrandTotal);
		cell = rowalloc1.createCell(slotPosition++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Allocation");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal, globalGrandTotal, slotPosition-1, slotPosition + 6));

//		for(int i=slotPosition;i<8;i++) {
//		cell = row.createCell(i);
//		cell.setCellStyle(subHeaderStyle);
//		cell.setCellValue("");
//		}
		
		slotPosition = 0;

		Row rowa = excelsheet.createRow((short) globalGrandTotal+1);
		Row rowaa = excelsheet.createRow((short) globalGrandTotal+2);
		
		cell1 = rowa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("JV Share");
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Slot");
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Allocation");
		
		cell1 = rowa.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowaa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Loadings");
		
		cell1 = rowa.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowaa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
				
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Utilization");
		
		cell1 = rowa.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowaa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		//List<BookingSummary> allocationList = new ArrayList<>();
		List<BookingSummary> utilizationList = new ArrayList<>();
		
		utilizationList = bookingSummaryDAO.getUtilizedTeus(objWholeData.getHeaderDetails());
		//String sector = bookingSummaryDAO.getsectorCode(objWholeData.getHeaderDetails().getVoyageNo());
		//allocationList = bookingSummaryDAO.getAllocationTeus(objWholeData.getHeaderDetails().getVesselName(),sector);
		
		for(int al=0;al<allocationList.size();al++) {
			
			String aSlot = allocationList.get(al).getSlotName();
            allocationList.get(al).setUtilizedTues("0");
            allocationList.get(al).setUtilizedWeight("0");
            allocationList.get(al).setSlotutilpercentage((BigDecimal.valueOf(0.0)));
            allocationList.get(al).setSlotweightpercentage((BigDecimal.valueOf(0.0)));
            
			for(int ut=0;ut<utilizationList.size();ut++) {

				String  uSlot = utilizationList.get(ut).getSlot();
				int uTeus = Integer.parseInt(utilizationList.get(ut).getUtilizedTues());
				double uWeight = Double.parseDouble(utilizationList.get(ut).getUtilizedWeight());
				
				if (aSlot.equalsIgnoreCase(uSlot)) {

					allocationList.get(al).setUtilizedTues(String.valueOf(Integer.parseInt(allocationList.get(al).getUtilizedTues())+uTeus));
                    allocationList.get(al).setUtilizedWeight(String.valueOf(Double.parseDouble(allocationList.get(al).getUtilizedWeight())+uWeight));
//                    console.log("util total for each slot");
//                    console.log(uSlot);
//                    console.log($scope.allocationList[key].utilizedTues);
                    BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
                    BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();

                    //total percentage
                    double totalPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedTues()) / slotAllocateUs.doubleValue()) * 100;
                    double newnumber = Math.round(totalPercentage* 100.0) / 100.0;
                    if (newnumber > 0) {
                    	allocationList.get(al).setSlotutilpercentagestr(String.valueOf(newnumber) + "%");
                    } else {
                    	allocationList.get(al).setSlotutilpercentagestr("0");
                    }
                    System.out.print("util - "+allocationList.get(al).getSlotutilpercentagestr());

                    //weight percentage
                    double totalweightPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedWeight()) / slotAllocaweight.doubleValue()) * 100;
                    double newnumber1 = Math.round(totalweightPercentage * 100.0) / 100.0;
                    if (newnumber1 > 0) {

                    	allocationList.get(al).setSlotweightpercentagestr(String.valueOf(newnumber1) + "%");
                    } else {
                    	allocationList.get(al).setSlotweightpercentagestr("0");
                    }
                    System.out.print("weight - "+allocationList.get(al).getSlotweightpercentagestr());
                    
                } else {

                }
				
			}
			
			allocationList.get(al).setUtilizedTues(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedTues()))));
			allocationList.get(al).setUtilizedWeight(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedWeight()))));	
			
		}
		
		for(int al=0;al<allocationList.size();al++) {
		
        Row rowall = excelsheet.createRow((short) globalGrandTotal);
        
        BigDecimal slotallocpercent = allocationList.get(al).getSlotallocpercentage();
        BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
        BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();
		
		cell1 = rowall.createCell(slotPosition);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotallocpercent.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+1);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotName());
		
		cell1 = rowall.createCell(slotPosition+2);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocateUs.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+3);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocaweight.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+4);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedTues()));
		
		cell1 = rowall.createCell(slotPosition+5);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedWeight()));
		
		cell1 = rowall.createCell(slotPosition+6);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotutilpercentagestr());
		
		cell1 = rowall.createCell(slotPosition+7);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotweightpercentagestr());
		
		}
		
		
		

	}
	
	private Double parseDouble(Object value) {
	    if (value == null) {
	        return 0.0;
	    }
	    try {
	        return Double.parseDouble(value.toString());
	    } catch (NumberFormatException e) {
	        System.out.println("Error parsing value: " + value + " - " + e.getMessage());
	        return 0.0;
	    }
	}

	private void updateMap(Map<String, Map<String, Double>> map, String header, Double sum20, Double sum40, Double totaltues, Double totalFl20, Double totalFl40, Double totlWeight) {
	    if (map.containsKey(header)) {
	        map.get(header).put("sum20", map.get(header).get("sum20") + sum20);
	        map.get(header).put("sum40", map.get(header).get("sum40") + sum40);
	        map.get(header).put("totaltues", map.get(header).get("totaltues") + totaltues);
//	        map.get(header).put("flexii20", map.get(header).get("flexii20") + totalFl20);
//	        map.get(header).put("flexii40", map.get(header).get("flexii40") + totalFl40);
	        map.get(header).put("totlWeight", map.get(header).get("totlWeight") + totlWeight);
	    } else {
	        Map<String, Double> newMap = new HashMap<>();
	        newMap.put("sum20", sum20);
	        newMap.put("sum40", sum40);
	        newMap.put("totaltues", totaltues);
//	        newMap.put("flexii20", totalFl20);
//	        newMap.put("flexii40", totalFl40);
	        newMap.put("totlWeight", totlWeight);
	        map.put(header, newMap);
	    }
	}

	@SuppressWarnings("unchecked")
	private void slotCalculationMethod(XSSFSheet excelsheet, XSSFWorkbook workbook, int globalGrandTotal, ArrayList<String> slotSet,
			List<Map<String, Object>> resultlist, XSSFCellStyle subHeaderStyle, BookingSummaryResultBean objWholeData) {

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
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int i = 0; i < slotSet.size(); i++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotSet.get(i));

			cell = row.createCell(slotPosition + 1);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 2);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 3);
			cell.setCellStyle(subHeaderStyle);
			excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));
//			cell = row.createCell(slotPosition + 4);
//			cell.setCellStyle(subHeaderStyle);
//			cell = row.createCell(slotPosition + 5);
//			cell.setCellStyle(subHeaderStyle);

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");
			
//			cell1 = row1.createCell(slotPosition + 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("Flexi 20");
//
//			cell1 = row1.createCell(slotPosition + 4);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("Flexi 40");
			
			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			slotPosition += 3;
		}

		cell = row.createCell(++slotPosition);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");

		cell = row.createCell(slotPosition + 1);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 2);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 3);
		cell.setCellStyle(subHeaderStyle);
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));
//		cell = row.createCell(slotPosition + 4);
//		cell.setCellStyle(subHeaderStyle);
//		cell = row.createCell(slotPosition + 5);
//		cell.setCellStyle(subHeaderStyle);

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");
		
		cell1 = row1.createCell(slotPosition + 3);
//		cell1.setCellStyle(subHeaderStyle);
//		cell1.setCellValue("Flexi 20");
//		
//		cell1 = row1.createCell(slotPosition + 4);
//		cell1.setCellStyle(subHeaderStyle);
//		cell1.setCellValue("Flexi 40");
//
//		cell1 = row1.createCell(slotPosition + 5);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");
		globalGrandTotal = globalGrandTotal + 2;

		// first iterate the slotSet to get the headers
		// get one of the item.
		// iterate the resultlist and check whether it maps the given key
		// if it matches, get the object and print.
		slotSet.add("TOTAL");
		String polComp = "";
		String podComp = "";
		int tsum20 = 0;
		int tsum40 = 0, tTotal,tfl20,tfl40;
		double tweight = 0;
		ArrayList<Map> grandTotalList = new ArrayList<>();
		Map<String, Map<String, Double>> map = new HashMap<>();
		Map<String, Map<String, Double>> gtmap = new HashMap<>();
		for (Map topheader : resultlist) {
			String pol = (String) topheader.get("POL");
			String pod = (String) topheader.get("POD");

			if ((!polComp.equals(pol) && !polComp.isEmpty()) || (!podComp.isEmpty() && !podComp.equals(pod))) {
				int temp = 2;
				Row row3 = excelsheet.createRow((short) globalGrandTotal++);
				excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(totalStyle);
				cell3.setCellValue("Sub Total For " + polComp);
				grandTotalList.add(map);

				for (String header : slotSet) {

					if (map.containsKey(header))
						tsum20 = map.get(header).get("sum20").intValue();
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum20);

					tsum40 = map.get(header).get("sum40").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum40);

					tTotal = map.get(header).get("totaltues").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tTotal);
					
//					tfl20 = map.get(header).get("flexii20").intValue();
//					;
//					cell3 = row3.createCell(temp++);
//					cell3.setCellStyle(totalStyle);
//					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell3.setCellValue(tfl20);
//					
//					tfl40 = map.get(header).get("flexii40").intValue();
//					;
//					cell3 = row3.createCell(temp++);
//					cell3.setCellStyle(totalStyle);
//					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell3.setCellValue(tfl40);

					tweight = map.get(header).get("totlWeight").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellValue(tweight);

				}
			}

			map = new HashMap<>();
			polComp = pol;
			podComp = pod;
			int slotTotIndex = 2;
			Row row2 = excelsheet.createRow((short) globalGrandTotal++);
			// excelsheet.addMergedRegion(new CellRangeAddress((short)
			// globalGrandTotal, (short) globalGrandTotal, 0, 1));
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pol);
			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pod);
			// for creation of sub total
			for (String header : slotSet) {
				Map obj = (Map) topheader.get(header);
				if (obj != null) {
					Double sum20 = Double.parseDouble(obj.get("sum20").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sum20);

					Double sum40 = Double.parseDouble(obj.get("sum40").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sum40);

					Double totaltues = Double.parseDouble(obj.get("totaltues").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(totaltues);
					
//					Double totalFl20 = Double.parseDouble(obj.get("flexii20").toString());
//					cell2 = row2.createCell(slotTotIndex++);
//					cell2.setCellStyle(my_style3);
//					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell2.setCellValue(totalFl20);
//					
//					Double totalFl40 = Double.parseDouble(obj.get("flexii40").toString());
//					cell2 = row2.createCell(slotTotIndex++);
//					cell2.setCellStyle(my_style3);
//					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell2.setCellValue(totalFl40);

					Double totlWeight = Double.parseDouble(obj.get("totlWeight").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellValue(totlWeight);

					// Slot, <summ20, 100>>
					// Insert or Update the
					if (map.containsKey(header)) {
						map.get(header).put("sum20", map.get(header).get("sum20").doubleValue() + sum20);
						map.get(header).put("sum40", map.get(header).get("sum40").doubleValue() + sum40);
						map.get(header).put("totaltues", map.get(header).get("totaltues").doubleValue() + totaltues);
//						map.get(header).put("flexii20", map.get(header).get("flexii20").doubleValue() + totalFl20);
//						map.get(header).put("flexii40", map.get(header).get("flexii40").doubleValue() + totalFl40);
						map.get(header).put("totlWeight", map.get(header).get("totlWeight") + totlWeight);
					} else {
						map.put(header, new HashMap<String, Double>());
						map.get(header).put("sum20", sum20);
						map.get(header).put("sum40", sum40);
						map.get(header).put("totaltues", totaltues);
//						map.get(header).put("flexii20", totalFl20);
//						map.get(header).put("flexii40", totalFl40);
						map.get(header).put("totlWeight", totlWeight);

					}
					// grand

					if (gtmap.containsKey(header)) {
						gtmap.get(header).put("sum20", gtmap.get(header).get("sum20") + sum20);
						gtmap.get(header).put("sum40", gtmap.get(header).get("sum40") + sum40);
						gtmap.get(header).put("totaltues", gtmap.get(header).get("totaltues") + totaltues);
//						gtmap.get(header).put("flexii20", gtmap.get(header).get("flexii20") + totalFl20);
//						gtmap.get(header).put("flexii40", gtmap.get(header).get("flexii40") + totalFl40);
						gtmap.get(header).put("totlWeight", gtmap.get(header).get("totlWeight") + totlWeight);
					} else {
						gtmap.put(header, new HashMap<String, Double>());
						gtmap.get(header).put("sum20", sum20);
						gtmap.get(header).put("sum40", sum40);
						gtmap.get(header).put("totaltues", totaltues);
//						gtmap.get(header).put("flexii20", totalFl20);
//						gtmap.get(header).put("flexii40", totalFl40);
						gtmap.get(header).put("totlWeight", totlWeight);

					}
					// grand

				}

			}

			// for printing sub total

		}
		Row row4 = excelsheet.createRow((short) globalGrandTotal++);
		Cell cell4 = row4.createCell(0);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Sub Total For " + polComp);
		grandTotalList.add(map);
		int temp2 = 2;
		System.out.println("temp2");
		System.out.println(temp2);
		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (map.containsKey(header))
				tsum20 = (map.get(header).get("sum20")).intValue();
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum20);

			if (map.get(header).get("sum40") != null) {
				tsum40 = (map.get(header).get("sum40")).intValue();
			} else {
				tsum40 = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum40);

			if (map.get(header).get("totaltues") != null) {
				tTotal = (map.get(header).get("totaltues")).intValue();
			} else {
				tTotal = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tTotal);

//			if (map.get(header).get("flexii20") != null) {
//				tfl20 = (map.get(header).get("flexii20")).intValue();
//			} else {
//				tfl20 = 0;
//			}			
//			cell4 = row4.createCell(temp2++);
//			cell4.setCellStyle(totalStyle);
//			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell4.setCellValue(tfl20);
//
//			if (map.get(header).get("flexii40") != null) {
//				tfl40 = (map.get(header).get("flexii40")).intValue();
//			} else {
//				tfl40 = 0;
//			}	
//			cell4 = row4.createCell(temp2++);
//			cell4.setCellStyle(totalStyle);
//			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell4.setCellValue(tfl40);

			if (map.get(header).get("totlWeight") != null) {
				tweight = map.get(header).get("totlWeight").intValue();
			} else {
				tweight = 0;
			}	
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellValue(tweight);
			System.out.println(temp2);

		}

		Row row5 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell5 = row5.createCell(0);
		cell5.setCellStyle(totalStyle);
		cell5.setCellValue("Grand Total");

		cell5 = row5.createCell(1);
		cell5.setCellStyle(totalStyle);
		int temp3 = 2;

		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (gtmap.containsKey(header))
				tsum20 = gtmap.get(header).get("sum20").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum20);

			tsum40 = gtmap.get(header).get("sum40").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum40);

			tTotal = gtmap.get(header).get("totaltues").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tTotal);
			
//			tfl20 = gtmap.get(header).get("flexii20").intValue();
//			cell5 = row5.createCell(temp3++);
//			cell5.setCellStyle(totalStyle);
//			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell5.setCellValue(tfl20);
//			
//			tfl40 = gtmap.get(header).get("flexii40").intValue();
//			cell5 = row5.createCell(temp3++);
//			cell5.setCellStyle(totalStyle);
//			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell5.setCellValue(tfl40);

			tweight = Math.round(gtmap.get(header).get("totlWeight"));
			;
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellValue(tweight);

		}
		
		List<BookingSummary> allocationList = new ArrayList<>();
		String sector = bookingSummaryDAO.getsectorCode(objWholeData.getHeaderDetails().getVoyageNo());
		allocationList = bookingSummaryDAO.getAllocationTeus(objWholeData.getHeaderDetails().getVesselId(),sector);
		
		 BigDecimal slotAllocateUs1 = allocationList.get(0).getSlotallocteus();
	        BigDecimal slotAllocaweight1 = allocationList.get(0).getSlotallocweight();
		
		Row row6 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell6 = row6.createCell(0);
		cell6.setCellStyle(totalStyle);
		cell6.setCellValue("BTL");

		cell6 = row6.createCell(1);
		cell6.setCellStyle(totalStyle);
		int temp4 = 2;
		

		for (String header : slotSet) {

		    tTotal = 0;
		    tweight = 0;

		    cell6 = row6.createCell(temp4++);
		    cell6.setCellStyle(totalStyle);
		    cell6.setCellType(Cell.CELL_TYPE_NUMERIC); 
		    cell6.setCellValue("");  

		    cell6 = row6.createCell(temp4++);
		    cell6.setCellStyle(totalStyle);
		    cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		    cell6.setCellValue("");   

		    
		    if (header.equalsIgnoreCase("TOTAL")) {

		      
		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue(slotAllocateUs1.doubleValue());

		        tweight = Math.round(gtmap.get(header).get("totlWeight"));
		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue(slotAllocaweight1.doubleValue());

		    } else {
		       
		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue("");

		        cell6 = row6.createCell(temp4++);
		        cell6.setCellStyle(totalStyle);
		        cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell6.setCellValue("");
		    }
		}
		
		
		Row row7 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell7 = row7.createCell(0);
		cell7.setCellStyle(totalStyle);
		cell7.setCellValue("Balance Space Available");

		cell7 = row7.createCell(1);
		cell7.setCellStyle(totalStyle);
		int temp5 = 2;

		for (String header : slotSet) {

		    tTotal = 0;
		    tweight = 0;

		    cell7 = row7.createCell(temp5++);
		    cell7.setCellStyle(totalStyle);
		    cell7.setCellType(Cell.CELL_TYPE_NUMERIC); 
		    cell7.setCellValue("");  

		    cell7 = row7.createCell(temp5++);
		    cell7.setCellStyle(totalStyle);
		    cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		    cell7.setCellValue("");   

		  
		    if (header.equalsIgnoreCase("TOTAL")) {

		        tTotal = gtmap.get(header).get("totaltues").intValue();
		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue(slotAllocateUs1.doubleValue() - tTotal);

		       tweight = Math.round(gtmap.get(header).get("totlWeight"));
		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue(slotAllocaweight1.doubleValue() - tweight);

		    } else {
		        // For other headers show blank
		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue("");

		        cell7 = row7.createCell(temp5++);
		        cell7.setCellStyle(totalStyle);
		        cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		        cell7.setCellValue("");
		    }
		}
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		Row rowalloc = excelsheet.createRow((short) globalGrandTotal);
		cell = rowalloc.createCell(slotPosition++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Allocation");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal, globalGrandTotal, slotPosition-1, slotPosition + 6));

//		for(int i=slotPosition;i<8;i++) {
//		cell = row.createCell(i);
//		cell.setCellStyle(subHeaderStyle);
//		cell.setCellValue("");
//		}
		
		slotPosition = 0;

		Row rowa1 = excelsheet.createRow((short) globalGrandTotal+1);
		Row rowa2 = excelsheet.createRow((short) globalGrandTotal+2);
		
		cell1 = rowa1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("JV Share");
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Slot");
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Allocation");
		
		cell1 = rowa1.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowa2.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Loadings");
		
		cell1 = rowa1.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowa2.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
				
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Utilization");
		
		cell1 = rowa1.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowa2.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		//List<BookingSummary> allocationList = new ArrayList<>();
		List<BookingSummary> utilizationList = new ArrayList<>();
		
		utilizationList = bookingSummaryDAO.getUtilizedTeus(objWholeData.getHeaderDetails());
		//String sector = bookingSummaryDAO.getsectorCode(objWholeData.getHeaderDetails().getVoyageNo());
	//	allocationList = bookingSummaryDAO.getAllocationTeus(objWholeData.getHeaderDetails().getVesselId(),sector);
		
		for(int al=0;al<allocationList.size();al++) {
			
			String aSlot = allocationList.get(al).getSlotName();
            allocationList.get(al).setUtilizedTues("0");
            allocationList.get(al).setUtilizedWeight("0");
            allocationList.get(al).setSlotutilpercentage((BigDecimal.valueOf(0.0)));
            allocationList.get(al).setSlotweightpercentage((BigDecimal.valueOf(0.0)));
            
			for(int ut=0;ut<utilizationList.size();ut++) {

				String  uSlot = utilizationList.get(ut).getSlot();
				int uTeus = Integer.parseInt(utilizationList.get(ut).getUtilizedTues());
				double uWeight = Double.parseDouble(utilizationList.get(ut).getUtilizedWeight());
				
				if (aSlot.equalsIgnoreCase(uSlot)) {

					allocationList.get(al).setUtilizedTues(String.valueOf(Integer.parseInt(allocationList.get(al).getUtilizedTues())+uTeus));
                    allocationList.get(al).setUtilizedWeight(String.valueOf(Double.parseDouble(allocationList.get(al).getUtilizedWeight())+uWeight));
//                    console.log("util total for each slot");
//                    console.log(uSlot);
//                    console.log($scope.allocationList[key].utilizedTues);
                    BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
                    BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();

                    //total percentage
                    double totalPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedTues()) / slotAllocateUs.doubleValue()) * 100;
                    double newnumber = Math.round(totalPercentage * 100.0) / 100.0;
                    if (newnumber > 0) {
                    	allocationList.get(al).setSlotutilpercentagestr(String.valueOf(newnumber) + "%");
                    } else {
                    	allocationList.get(al).setSlotutilpercentagestr("0");
                    }
                    System.out.print("util - "+allocationList.get(al).getSlotutilpercentagestr());

                    //weight percentage
                    double totalweightPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedWeight()) / slotAllocaweight.doubleValue()) * 100;
                    double newnumber1 = Math.round(totalweightPercentage * 100.0) / 100.0;
                    if (newnumber1 > 0) {

                    	allocationList.get(al).setSlotweightpercentagestr(String.valueOf(newnumber1) + "%");
                    } else {
                    	allocationList.get(al).setSlotweightpercentagestr("0");
                    }
                    System.out.print("weight - "+allocationList.get(al).getSlotweightpercentagestr());
                    
                } else {

                }
				
			}
			
			allocationList.get(al).setUtilizedTues(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedTues()))));
			allocationList.get(al).setUtilizedWeight(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedWeight()))));	
			
		}
		
		for(int al=0;al<allocationList.size();al++) {
		
        Row rowall = excelsheet.createRow((short) globalGrandTotal);
        
        BigDecimal slotallocpercent = allocationList.get(al).getSlotallocpercentage();
        BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
        BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();
		
		cell1 = rowall.createCell(slotPosition);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotallocpercent.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+1);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotName());
		
		cell1 = rowall.createCell(slotPosition+2);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocateUs.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+3);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocaweight.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+4);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedTues()));
		
		cell1 = rowall.createCell(slotPosition+5);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedWeight()));
		
		cell1 = rowall.createCell(slotPosition+6);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotutilpercentagestr());
		
		cell1 = rowall.createCell(slotPosition+7);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotweightpercentagestr());
		
		}

	}

	/*
	 * Iterator itResult = resultlist.iterator(); while (itResult.hasNext()) {
	 * BookingSummaryDto objModuleDAOBean = (BookingSummaryDto) itResult.next();
	 * 
	 * }
	 * 
	 * }
	 */

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("BookingSummary")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/BookingSummary.xlsx";
		}

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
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
	
	private void writeExcelNew(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("ProvisionalAmountSummary")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/ProvisionalAmountSummary.xlsx";
		}

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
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
	private void writeExcelDraft(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("DraftBookingSummary")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/DraftBookingSummary.xlsx";
		}

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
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
	public List getUtilizedTeus(BookingSummary bookingSummary) {
		return bookingSummaryDAO.getUtilizedTeus(bookingSummary);
	}

	@Override
	public String getVesselNameById(String vesselCode) {
		return bookingSummaryDAO.getVesselNameById(vesselCode);
	}

	@Override
	public BookingSummaryResultBean getStack() {
		return bookingSummaryDAO.getStack();
	}

	@Override
	public List<BookingSummary> getProvBookingSummaryReport(BookingSummary bookingSummary,boolean isAgent, String userPort) throws Exception {
		return bookingSummaryDAO.getProvBookingSummaryReport(bookingSummary, isAgent, userPort);
	}

	@Override
	public void excelDraftexport(BookingSummaryResultBean reportBuilderResultBean, String filepath) {
		
		
		String Formcode = "F0144";
		String Exporttype=".xlsx";
		String ExportName="DraftBookingSummary";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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
			XSSFSheet excelsheet = workbook.createSheet("Draft Booking Summary");
			setExcelDraftMainHeader(excelsheet, mainHeaderStyle);
			setLabelDetails(excelsheet, workbook, subHeaderStyle, reportBuilderResultBean);
			setExcelSubHeader(excelsheet, subHeaderStyle, reportBuilderResultBean);
			setExcelRows(excelsheet, workbook, reportBuilderResultBean, subHeaderStyle,1,"");

			
			writeExcelDraft(workbook, filepath, "DraftBookingSummary");
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	private void setExcelDraftMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 29));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Draft Booking Summary ");

	}

	@Override
	public Boolean uploadfile(BookingSummary bookingSummary,String bookDtlId) {
		return bookingSummaryDAO.uploadfile(bookingSummary,bookDtlId);
	}
	
	private void setExcelSubHeaderWHL(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, List<SelectivityBean> podList,int rowNo) {
		try {

			Row row = excelsheet.createRow((short) rowNo);
			row.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
			int col = 1;
			for (int i = 0; i < podList.size(); i++) {
				Cell cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(podList.get(i).getText());
				col=col+3;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeaderWHLheadings(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle,List<SelectivityBean> podList){
		try {

			Row row = excelsheet.createRow((short) 5);
			row.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);
			int col = 1;
			for (int i = 0; i < podList.size(); i++) {
				Cell cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("ttl 20");
				
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("ttl 40(less hc)");
				
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("ttl hc");
				
				col=col+3;
			}
			Cell cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ttl 20");
			
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ttl 40(less hc)");
			
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ttl hc");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void generateEmptyRow(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle,int rowno,String pol,List<SelectivityBean> podList){
		try {

			Row row = excelsheet.createRow((short) rowno);
			row.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);
			int col = 0;
			Cell cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");
			col++;
			for (int i = 0; i < podList.size(); i++) {
				cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowno, rowno, col,col+2));

				col=col+3;
			}
			
				cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowno, rowno, col,col+2));
				col=col+3;
				
				cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void generatePortHeadings(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle,int rowno,String pol,List<SelectivityBean> podList){
		try {

			Row row = excelsheet.createRow((short) rowno);
			row.setHeight((short) 500);
			subHeaderStyle.setWrapText(true);
			int col = 0;
			Cell cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(pol);
			col++;
			for (int i = 0; i < podList.size(); i++) {
				cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(podList.get(i).getText());
				
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowno, rowno, col,col+2));

				col=col+3;
			}
			
			if(rowno==4){
				cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Total");
				
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowno, rowno, col,col+2));
				col=col+3;
				
				cell = row.createCell(col);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Teus");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsWHL(XSSFSheet excelsheet, XSSFWorkbook workbook,   XSSFCellStyle subHeaderStyle,List<SelectivityBean> polList,List<SelectivityBean> podList,BookingSummaryResultBean wholeData ) {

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
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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
		char cellCharacter = 'A';
		int rowCount = 6;
		for(int i =0;i<polList.size();i++){
			if(i!=0){
				generateEmptyRow(excelsheet, subHeaderStyle,rowCount,polList.get(i).getText(),podList);
				rowCount++;
				generatePortHeadings(excelsheet, subHeaderStyle,rowCount,polList.get(i).getText(),podList);
				rowCount++;	
			}
			
			Row row = excelsheet.createRow((short) rowCount);
			
			int col = 0;
			Cell cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LDN");
			cellCharacter = 'A';
			for(int j =0;j<podList.size();j++){
				
				////ttl20
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("LDN","20",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				////ttl40 without hc
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("LDN","40",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				////ttl hc
				cell = row.createCell(col+3);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("LDN","40HC",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				col=col+3;
			}
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=col+1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			///Teus total
			cell = row.createCell(col+4);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellFormula("SUM((" +  (char)(cellCharacter-3) + ""+(rowCount+1)+" )+(" + (char)(cellCharacter-2) +""+(rowCount+1)+"*2 )+(" + (char)(cellCharacter-1) +(rowCount+1)+"*2))");
			
			
			rowCount++;
			row = excelsheet.createRow((short) rowCount);
			col = 0;
			cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Weight(Less Empty)");
			
			
			cellCharacter = 'B';
			for(int j =0;j<podList.size();j++){
				
				////ttl20
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellFormula("SUM(" + cellCharacter + (rowCount+5)+"-" + cellCharacter +(rowCount+3)+ ")");
				////ttl40 without hc
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				////ttl hc
				cell = row.createCell(col+3);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, col+1, col+3));
				col=col+3;
				cellCharacter+=3;
			}
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
//			cellCharacter+=col+1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellValue("");
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellValue("");
			///Teus total
			cell = row.createCell(col+4);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellValue("");
			
			rowCount++;
			
			row = excelsheet.createRow((short) rowCount);
			col = 0;
			cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MTY");
			for(int j =0;j<podList.size();j++){
				
				////ttl20
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("MTY","20",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				////ttl40 without hc
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("MTY","40",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				////ttl hc
				cell = row.createCell(col+3);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("MTY","40HC",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				
				col=col+3;
			}
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter-=3;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			///Teus total
			cell = row.createCell(col+4);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellFormula("SUM((" +  (char)(cellCharacter-3) + ""+(rowCount+1)+" )+(" + (char)(cellCharacter-2) +""+(rowCount+1)+"*2 )+(" + (char)(cellCharacter-1) +(rowCount+1)+"*2))");
			
			rowCount++;
			row = excelsheet.createRow((short) rowCount);
			col = 0;
			cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WT (2.2/20', 4.4/40'");
			cellCharacter = 'B';
			for(int j =0;j<podList.size();j++){
				
				////ttl20
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellFormula("SUM((" +  (cellCharacter) + ""+(rowCount)+"*2.5 )+(" + (char)(cellCharacter+1) +""+(rowCount)+"*4.4 )+(" + (char)(cellCharacter+2) +(rowCount)+"*4.4 ))");
				////ttl40 without hc
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				////ttl hc
				cell = row.createCell(col+3);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, col+1, col+3));
				col=col+3;
				cellCharacter+=3;
			}
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
//			cellCharacter+=col+1;
			cell.setCellFormula(generateFormulaRow(cellCharacter,3,rowCount,col+1));
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellValue("");
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellValue("");
			///Teus total
			cell = row.createCell(col+4);
			cell.setCellStyle(subHeaderStyle);
			cellCharacter+=1;
			cell.setCellValue("");
			
			rowCount++;
			row = excelsheet.createRow((short) rowCount);
			col = 0;
			cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MARSALINER TTL TEU");
			cellCharacter = 'B';
			for(int j =0;j<podList.size();j++){
				
				////ttl20
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellFormula("SUM(" + cellCharacter + (rowCount-3)+"+" + cellCharacter +(rowCount-1)+ ")");
				////ttl40 without hc
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellFormula("SUM(" + (char)(cellCharacter+1) + (rowCount-3)+"+" +  (char)(cellCharacter+1) +(rowCount-1)+ ")");
				////ttl hc
				cell = row.createCell(col+3);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellFormula("SUM(" +  (char)(cellCharacter+2) + (rowCount-3)+"+" + (char) (cellCharacter+2) +(rowCount-1)+ ")");
				
				col=col+3;
				cellCharacter+=3;
			}
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" + cellCharacter + (rowCount-3)+"+" + cellCharacter +(rowCount-1)+ ")");
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" + (char)(cellCharacter+1) + (rowCount-3)+"+" +  (char)(cellCharacter+1) +(rowCount-1)+ ")");
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" +  (char)(cellCharacter+2) + (rowCount-3)+"+" + (char) (cellCharacter+2) +(rowCount-1)+ ")");
			
			cell = row.createCell(col+4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" +  (char)(cellCharacter+2) + (rowCount-3)+"+" + (char) (cellCharacter+2) +(rowCount-1)+ ")");
			
			
			rowCount++;
			row = excelsheet.createRow((short) rowCount);
			col = 0;
			cell = row.createCell(col);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MARSALINER TTL WT");
			for(int j =0;j<podList.size();j++){
				
				////ttl20
				cell = row.createCell(col+1);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(bookingSummaryDAO.getCntrWght("WEIGHT","40",wholeData.getHeaderDetails().getVoyageNo(),polList.get(i).getText(),podList.get(j).getText()) );
				////ttl40 without hc
				cell = row.createCell(col+2);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				////ttl hc
				cell = row.createCell(col+3);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("");
				excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, col+1, col+3));
				col=col+3;
			}
			
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" + cellCharacter + (rowCount-3)+"+" + cellCharacter +(rowCount-1)+ ")");
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");
			
			
			rowCount++;
			
			
		}
		generateEmptyRow(excelsheet, subHeaderStyle,rowCount,"",podList);
		////////Final summary part///
		rowCount++;
		Row row = excelsheet.createRow((short) rowCount);
		int col = 0;
		cellCharacter = 'B';
		Cell cell = row.createCell(col);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Ship's ttl ldn");
		for(int j =0;j<podList.size();j++){
			
			////ttl20
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
			cellCharacter+=1;
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
			cellCharacter+=1;
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
			cellCharacter+=1;
			col=col+3;
		}
		cell = row.createCell(col+1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
		cellCharacter+=1;
		////ttl40 without hc
		cell = row.createCell(col+2);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
		cellCharacter+=1;
		////ttl hc
		cell = row.createCell(col+3);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
		cellCharacter+=1;
		
		cell = row.createCell(col+4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,7,8,rowCount));
		cellCharacter+=1;
//		col=col+3;
		
		rowCount++;
		row = excelsheet.createRow((short) rowCount);
		col = 0;
		cellCharacter = 'B';
		cell = row.createCell(col);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Ships ttl mty");
		for(int j =0;j<podList.size();j++){
			
			////ttl20
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
			cellCharacter+=1;
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
			cellCharacter+=1;
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
			cellCharacter+=1;
			col=col+3;
		}
		cell = row.createCell(col+1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
		cellCharacter+=1;
		////ttl40 without hc
		cell = row.createCell(col+2);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
		cellCharacter+=1;
		////ttl hc
		cell = row.createCell(col+3);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
		cellCharacter+=1;
		
		cell = row.createCell(col+4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,9,8,rowCount));
		cellCharacter+=1;
//		col=col+3;
		
		rowCount++;
		row = excelsheet.createRow((short) rowCount);
		col = 0;
		cellCharacter = 'B';
		cell = row.createCell(col);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Ship's ttl ldg");
		for(int j =0;j<podList.size();j++){
			
			////ttl20
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
			cellCharacter+=1;
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
			cellCharacter+=1;
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
			cellCharacter+=1;
			col=col+3;
		}
		cell = row.createCell(col+1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
		cellCharacter+=1;
		////ttl40 without hc
		cell = row.createCell(col+2);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
		cellCharacter+=1;
		////ttl hc
		cell = row.createCell(col+3);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
		cellCharacter+=1;
		
		cell = row.createCell(col+4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula("SUM(" +  (cellCharacter) + (rowCount)+"+" + (cellCharacter) +(rowCount-1)+ ")");
		cellCharacter+=1;
//		col=col+3;
		
		rowCount++;
		row = excelsheet.createRow((short) rowCount);
		col = 0;
		cellCharacter = 'B';
		cell = row.createCell(col);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Ship's ttl wt");
		for(int j =0;j<podList.size();j++){
			
			////ttl20
			cell = row.createCell(col+1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellFormula(generateFormulaCol(cellCharacter,12,8,rowCount));
			cellCharacter+=1;
			////ttl40 without hc
			cell = row.createCell(col+2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");
			cellCharacter+=1;
			////ttl hc
			cell = row.createCell(col+3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("");
			cellCharacter+=1;
			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, col+1, col+3));
			col=col+3;
		}
		cell = row.createCell(col+1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellFormula(generateFormulaCol(cellCharacter,12,8,rowCount));
		cellCharacter+=1;
		////ttl40 without hc
		cell = row.createCell(col+2);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("");
		cellCharacter+=1;
		////ttl hc
		cell = row.createCell(col+3);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("");
		cellCharacter+=1;
		col=col+3;
		excelsheet.autoSizeColumn(0);
	}
	
	public String generateFormulaRow(char cellChar,int differnce,int rowno,int currentCol){
		StringBuffer sb = new StringBuffer();
		sb.append("SUM(");
		try{
			char initialCellChar = cellChar;
			for(int i=currentCol;i>=differnce;i=i-differnce){
				if(i==currentCol){
					sb.append((char)(cellChar-differnce)+((rowno+1)+"") );
				}else{
					sb.append("+"+(char)(cellChar-differnce)+((rowno+1)+"") );					
				}
				cellChar-=differnce;
			}
			cellChar = initialCellChar;
			sb.append(")");
		}catch(Exception e){
			e.printStackTrace();
		}
		return sb.toString();
	}
	
	public String generateFormulaCol(char cellChar,int startRowCount,int differnce,int rowno){
		StringBuffer sb = new StringBuffer();
		sb.append("SUM(");
		try{
//			char initialCellChar = cellChar;
			for(int i=startRowCount;i<=rowno;i=i+differnce){
				if(i==startRowCount){
					sb.append((cellChar)+((i)+"") );
				}else{
					sb.append("+"+(cellChar)+((i)+"") );					
				}
//				startRowCount+=differnce;
			}
//			cellChar = initialCellChar;
			sb.append(")");
		}catch(Exception e){
			e.printStackTrace();
		}
		return sb.toString();
	}

	@Override
	public void excellexportNew(BookingSummaryResultBean objbookingSummary, String filepath, String fileNme,String method,BookingSummary bookingSummary) {
		
		
		String Formcode = "F3817";
		String Exporttype=".xlsx";
		String ExportName="ProvisionalAmountSummary";
		
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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
			XSSFSheet excelsheet = workbook.createSheet("ProvisionalAmountSummary");
			setExcelMainHeaderNew(excelsheet, mainHeaderStyle,"ProvisionalAmountSummary");
			setLabelDetailsNew(excelsheet, workbook, subHeaderStyle, objbookingSummary);
			setExcelSubHeaderNew(excelsheet, subHeaderStyle, objbookingSummary);
			setExcelRowsNew(excelsheet, workbook, objbookingSummary, subHeaderStyle,0,method,bookingSummary);

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "ProvisionalAmountSummary";
			}
			writeExcelNew(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	

	private void setExcelSubHeaderNew(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle,BookingSummaryResultBean objbookingSummary) {

		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
			List<ReportHeaderBean> header = objbookingSummary.getPolPodSummaryHeaderList();
			for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(header.get(i).getTitle());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setLabelDetailsNew(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,BookingSummaryResultBean objbookingSummary) {
		List<BookingSummary> bookingSummaries = objbookingSummary.getlBookingSummary();
		if (bookingSummaries != null && !bookingSummaries.isEmpty()) {
			BookingSummary objHeader = bookingSummaries.get(0);

			int rowCount = 2;
			Row row = excelsheet.createRow(rowCount);

			for (int i = 0; i <= 1; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Vessel Name");
			}
			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 0, 1));
			for (int i = 2; i <= 3; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);

				cell.setCellValue(objHeader.getVesselName());
			}

			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 2, 3));
			for (int i = 4; i <= 5; i++) {

				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Voyage");
			}
			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 4, 5));
			for (int i = 6; i <= 7; i++) {

				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(objHeader.getVoyageNo());
			}
			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 6, 7));
		}
	}
	
	private void setExcelRowsNew(XSSFSheet excelsheet, XSSFWorkbook workbook, BookingSummaryResultBean objWholeData, XSSFCellStyle subHeaderStyle,int methodType, String method,BookingSummary bookingSummary) {
		List<BookingSummary> lBookingSummary = objWholeData.getlBookingSummary();
		ArrayList<String> slotSet = objWholeData.getGrandReportList().getSlotSet();
		List<Map<String, Object>> resultlist = objWholeData.getGrandReportList().getResultList();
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
//			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0,stDI45 = 0, tDI45 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, 
					stODO20 = 0, tODO20 = 0, stODO40 = 0, tODO40 = 0,stOOGI20 = 0, tOOGI20 = 0, stOOGI40 = 0, tOOGI40 = 0,stFLEXI_20 = 0, stFLEXI_40 = 0, tFLEXI_20 = 0, tFLEXI_40 = 0, stoogslotLoss = 0, toogslotLoss = 0;
			double stweight = 0.0, tWeight = 0.0;
			int simco5_20 = 0, simco5_40 = 0, swo = 0, stotalempty = 0, stotalrefere = 0, soogslot = 0, semptymoves = 0, stotalladen = 0, stotalmoves = 0,simcoTotal = 0,unbilledamount=0,totalunbilledamount=0;
			int timco5_20 = 0, timco5_40 = 0, two = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot = 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0,timcoTotal = 0;
			int globalGrandTotal = 0;
			int index = 0;
			int topIndex = 0;
			for (int i = 0; i < lBookingSummary.size(); i++) {
				List<ReportHeaderBean> header = objWholeData.getPolPodSummaryHeaderList();

				if (i == 0) {

					Row row = excelsheet.createRow((short) rCount);
					Cell cell = row.createCell(0);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPol());

					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPod());

					cell = row.createCell(2);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getFpod());

					cell = row.createCell(3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPolIsoCode());

					cell = row.createCell(4);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getPodIsoCode());

					cell = row.createCell(5);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getFpodIsoCode());

					cell = row.createCell(6);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getMloShortName());

					cell = row.createCell(7);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getStack());

					cell = row.createCell(8);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getSlotshortName());

					cell = row.createCell(9);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lBookingSummary.get(i).getSubslotShortName());
					
					
					cell = row.createCell(10);
					cell.setCellStyle(my_style2);
					if (lBookingSummary.get(i).getBookDtlId() != null && lBookingSummary.get(i).getBookDtlId() != "" && !lBookingSummary.get(i).getBookDtlId().isEmpty()) {
						cell.setCellValue(lBookingSummary.get(i).getBookDtlId());
					} else {
						cell.setCellValue("-");
					}
					
					int incre = 10;
					for (int j = 0; j < header.size(); j++) {
						cell.setCellStyle(my_style3);
						if (header.get(j).getId().equals("m20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getM20());
							stm20 += lBookingSummary.get(i).getM20();
							tm20 += stm20;
						}
						if (header.get(j).getId().equals("m40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getM40());
							stm40 += lBookingSummary.get(i).getM40();
							tm40 += lBookingSummary.get(i).getM40();
						}
						if (header.get(j).getId().equals("m45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getM45());
							stm45 += lBookingSummary.get(i).getM45();
							tm45 += lBookingSummary.get(i).getM45();
						}
						if (header.get(j).getId().equals("d20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getD20());
							std20 += lBookingSummary.get(i).getD20();
							td20 += lBookingSummary.get(i).getD20();

						}
						if (header.get(j).getId().equals("d40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getD40());
							std40 += lBookingSummary.get(i).getD40();
							td40 += lBookingSummary.get(i).getD40();
							;
						}
						if (header.get(j).getId().equals("d45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getD45());
							std45 += lBookingSummary.get(i).getD45();
							td45 += lBookingSummary.get(i).getD45();
						}
						if (header.get(j).getId().equals("r20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getR20());
							str20 += lBookingSummary.get(i).getR20();
							tr20 += lBookingSummary.get(i).getR20();

						}
						if (header.get(j).getId().equals("r40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getR40());
							str40 += lBookingSummary.get(i).getR40();
							tr40 += lBookingSummary.get(i).getR40();
						}
						if (header.get(j).getId().equals("oog20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOog20());
							stoog20 += lBookingSummary.get(i).getOog20();
							toog20 += lBookingSummary.get(i).getOog20();
						}
						if (header.get(j).getId().equals("oog40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOog40());
							stoog40 += lBookingSummary.get(i).getOog40();
							toog40 += lBookingSummary.get(i).getOog40();
						}
						if (header.get(j).getId().equals("ri20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getRi20());
							stri20 += lBookingSummary.get(i).getRi20();
							tri20 += lBookingSummary.get(i).getRi20();
						}
						if (header.get(j).getId().equals("ri40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getRi40());

							stri40 += lBookingSummary.get(i).getRi40();
							tri40 += stri40;
						}
						if (header.get(j).getId().equals("total20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotal20());

							stTotal20 += lBookingSummary.get(i).getTotal20();
							tTotal20 += lBookingSummary.get(i).getTotal20();

						}
						if (header.get(j).getId().equals("total40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotal40());

							sTotal40 += lBookingSummary.get(i).getTotal40();
							tTotal40 += lBookingSummary.get(i).getTotal40();

						}
						if (header.get(j).getId().equals("total_tues")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotal_tues());

							stTotal += lBookingSummary.get(i).getTotal_tues();
							tTotal += lBookingSummary.get(i).getTotal_tues();
						}
						if (header.get(j).getId().equals("mh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getMh40());
							stMH40 += lBookingSummary.get(i).getMh40();
							tMH40 += lBookingSummary.get(i).getMh40();
						}
						if (header.get(j).getId().equals("dh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDh40());
							stDH40 += lBookingSummary.get(i).getDh40();
							tDH40 += lBookingSummary.get(i).getDh40();
						}
						if (header.get(j).getId().equals("rh40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getRh40());
							stRH40 += lBookingSummary.get(i).getRh40();
							tRH40 += lBookingSummary.get(i).getRh40();
						}
						if (header.get(j).getId().equals("di20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDi20());
							stDI20 += lBookingSummary.get(i).getDi20();
							tDI20 += lBookingSummary.get(i).getDi20();
						}
						if (header.get(j).getId().equals("di40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDi40());
							stDI40 += lBookingSummary.get(i).getDi40();
							tDI40 += lBookingSummary.get(i).getDi40();
						}
						
						if (header.get(j).getId().equals("di45")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getDi45());
							stDI45 += lBookingSummary.get(i).getDi45();
							tDI45 += lBookingSummary.get(i).getDi45();
						}
						
						if (header.get(j).getId().equals("mi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getMi20());
							stMI20 += lBookingSummary.get(i).getMi20();
							tMI20 += lBookingSummary.get(i).getMi20();
						}
						if (header.get(j).getId().equals("mi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getMi40());
							stMI40 += lBookingSummary.get(i).getMi40();
							tMI40 += lBookingSummary.get(i).getMi40();
						}
						
						
						if (header.get(j).getId().equals("odo20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOdo20());
							stODO20 += lBookingSummary.get(i).getOdo20();
							tODO20 += lBookingSummary.get(i).getOdo20();
						}
						
						if (header.get(j).getId().equals("odo40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOdo40());
							stODO40 += lBookingSummary.get(i).getOdo40();
							tODO40 += lBookingSummary.get(i).getOdo40();
						}
						
						
						if (header.get(j).getId().equals("oogi20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOdo20());
							stOOGI20 += lBookingSummary.get(i).getOogi20();
							tOOGI20 += lBookingSummary.get(i).getOogi20();
						}
						
						if (header.get(j).getId().equals("oogi40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOogi40());
							stOOGI40 += lBookingSummary.get(i).getOogi40();
							tOOGI40 += lBookingSummary.get(i).getOogi40();
						}						
						
						
						
						if (header.get(j).getId().equals("flexi_20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getFlexi_20());
							stFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
							tFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
						}
						if (header.get(j).getId().equals("flexi_40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getFlexi_40());
							stFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
							tFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
						}
						if (header.get(j).getId().equals("weight")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getWeight());
							stweight += lBookingSummary.get(i).getWeight();
							tWeight += lBookingSummary.get(i).getWeight();
						}
						if (header.get(j).getId().equals("oogsl")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getOogsl());
							stoogslotLoss += lBookingSummary.get(i).getOogsl();
							toogslotLoss += lBookingSummary.get(i).getOogsl();
						}
						if (header.get(j).getId().equals("remarks")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getRemarks());
						}

						if (header.get(j).getId().equals("exvoyage")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getExvoyage());
						}
						if (header.get(j).getId().equals("wo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getWo());
					/*		swo += lBookingSummary.get(i).getWo();
							two += lBookingSummary.get(i).getWo();*/
						}

						if (header.get(j).getId().equals("im51_20")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getIm51_20());
							simco5_20 += lBookingSummary.get(i).getIm51_20();
							timco5_20 += simco5_20;

						}
						if (header.get(j).getId().equals("im51_40")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getIm51_40());
							simco5_40 += lBookingSummary.get(i).getIm51_40();
							timco5_40 += simco5_40;

						}
						/*
						 * if (header.get(j).getId().equals("stack")) { incre =
						 * incre + 1; cell = row.createCell(incre);
						 * cell.setCellStyle(my_style3);
						 * cell.setCellValue(lBookingSummary.get(i).getStack());
						 * }
						 */
						if (header.get(j).getId().equals("imCharge")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getImCharge());
						}
						if (header.get(j).getId().equals("invoiceTo")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getInvoiceTo());
						}
						if (header.get(j).getId().equals("shipment")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getShipment());
						}
						if (header.get(j).getId().equals("special")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getSpecial());
						}
						if (header.get(j).getId().equals("billingTerms")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getBillingTerms());
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */
						if (header.get(j).getId().equals("totalEmpty")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalEmpty());
							stotalempty += lBookingSummary.get(i).getTotalEmpty();
							SEmptymoves += lBookingSummary.get(i).getTotalEmpty();
						}
						if (header.get(j).getId().equals("totalRefer")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalRefer());
							stotalrefere += lBookingSummary.get(i).getTotalRefer();
							Stotalrefere += lBookingSummary.get(i).getTotalRefer();
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellValue(lBookingSummary.get(i).getTotaloogSlot());
							soogslot += lBookingSummary.get(i).getTotaloogSlot();
							sToogslot += lBookingSummary.get(i).getTotaloogSlot();
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalEmptyMoves());
							semptymoves += lBookingSummary.get(i).getTotalEmptyMoves();
							tTotalempty += lBookingSummary.get(i).getTotalEmptyMoves();
						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalLatentMoves());
							stotalladen += lBookingSummary.get(i).getTotalLatentMoves();
							sTotalladen += lBookingSummary.get(i).getTotalLatentMoves();
						}
						if (header.get(j).getId().equals("totalMoves")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalMoves());
							stotalmoves += lBookingSummary.get(i).getTotalMoves();
							Stotalmoves += lBookingSummary.get(i).getTotalMoves();
						}
						if (header.get(j).getId().equals("totalImco")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getTotalImco());
							simcoTotal += lBookingSummary.get(i).getTotalImco();
							timcoTotal += lBookingSummary.get(i).getTotalImco();
						}
						if (header.get(j).getId().equals("provamount")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style3);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getProvamount());
							unbilledamount += lBookingSummary.get(i).getProvamount();
							totalunbilledamount += lBookingSummary.get(i).getProvamount();
							
						}
						if (header.get(j).getId().equals("quotation")) {
							incre = incre + 1;
							cell = row.createCell(incre);
							cell.setCellStyle(my_style2);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(lBookingSummary.get(i).getProquotno());
							
						}
					}

					rCount = rCount + 1;
				} else {
					if (lBookingSummary.get(i).getPod().equals(lBookingSummary.get(i - 1).getPod())
							&& lBookingSummary.get(i).getPol().equals(lBookingSummary.get(i - 1).getPol())) {
						if (index == 0) {
							topIndex = rCount - 1;
						}

						System.out.println("seceinf if loop ");
						Cell cell1;
						Row row1 = excelsheet.createRow((short) rCount);
						cell1 = row1.createCell(0);
						cell1.setCellStyle(my_style2);
						// cell1.setCellStyle(merge_style);
						cell1.setCellValue(lBookingSummary.get(i).getPol());
						cell1 = row1.createCell(1);
						cell1.setCellStyle(my_style2);
						// cell1.setCellStyle(merge_style);
						cell1.setCellValue(lBookingSummary.get(i).getPod());
						// excelsheet.addMergedRegion(new
						// CellRangeAddress(topIndex, rCount, 0, 0));
						// excelsheet.addMergedRegion(new
						// CellRangeAddress(topIndex, rCount, 1, 1));
						index++;

						cell1 = row1.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getFpod());

						cell1 = row1.createCell(3);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getPolIsoCode());

						cell1 = row1.createCell(4);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getPodIsoCode());

						cell1 = row1.createCell(5);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getFpodIsoCode());

						cell1 = row1.createCell(6);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getMloShortName());

						cell1 = row1.createCell(7);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getStack());

						cell1 = row1.createCell(8);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getSlotshortName());

						cell1 = row1.createCell(9);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(lBookingSummary.get(i).getSubslotShortName());

						cell1 = row1.createCell(10);
						cell1.setCellStyle(my_style2);
						if (lBookingSummary.get(i).getBookDtlId() != null && lBookingSummary.get(i).getBookDtlId() != "" && !lBookingSummary.get(i).getBookDtlId().isEmpty()) {
							cell1.setCellValue(lBookingSummary.get(i).getBookDtlId());
						} else {
							cell1.setCellValue("-");
						}
						
						int incre = 10;
						for (int j = 0; j < header.size(); j++) {
							cell1.setCellStyle(my_style3);
							if (header.get(j).getId().equals("m20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getM20());
								stm20 += lBookingSummary.get(i).getM20();
								tm20 += lBookingSummary.get(i).getM20();
							}
							if (header.get(j).getId().equals("m40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getM40());
								stm40 += lBookingSummary.get(i).getM40();
								tm40 += lBookingSummary.get(i).getM40();
							}
							if (header.get(j).getId().equals("m45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getM45());
								stm45 += lBookingSummary.get(i).getM45();
								tm45 += lBookingSummary.get(i).getM45();
							}
							if (header.get(j).getId().equals("d20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getD20());
								std20 += lBookingSummary.get(i).getD20();
								td20 += lBookingSummary.get(i).getD20();

							}
							if (header.get(j).getId().equals("d40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getD40());
								std40 += lBookingSummary.get(i).getD40();
								td40 += lBookingSummary.get(i).getD40();
							}
							if (header.get(j).getId().equals("d45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getD45());
								std45 += lBookingSummary.get(i).getD45();
								td45 += lBookingSummary.get(i).getD45();
							}
							if (header.get(j).getId().equals("r20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getR20());
								str20 += lBookingSummary.get(i).getR20();
								tr20 += lBookingSummary.get(i).getR20();
							}
							if (header.get(j).getId().equals("r40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getR40());
								str40 += lBookingSummary.get(i).getR40();
								tr40 += lBookingSummary.get(i).getR40();
							}
							if (header.get(j).getId().equals("oog20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOog20());
								stoog20 += lBookingSummary.get(i).getOog20();
								toog20 += lBookingSummary.get(i).getOog20();
							}
							if (header.get(j).getId().equals("oog40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOog40());
								stoog40 += lBookingSummary.get(i).getOog40();
								toog40 += lBookingSummary.get(i).getOog40();
							}
							if (header.get(j).getId().equals("ri20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getRi20());

								stri20 += lBookingSummary.get(i).getRi20();
								tri20 += lBookingSummary.get(i).getRi20();
							}
							if (header.get(j).getId().equals("ri40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getRi40());

								stri40 += lBookingSummary.get(i).getRi40();
								tri40 += lBookingSummary.get(i).getRi40();
							}
							if (header.get(j).getId().equals("total20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotal20());
								stTotal20 += lBookingSummary.get(i).getTotal20();
								tTotal20 += lBookingSummary.get(i).getTotal20();

							}
							if (header.get(j).getId().equals("total40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotal40());
								sTotal40 += lBookingSummary.get(i).getTotal40();
								tTotal40 += lBookingSummary.get(i).getTotal40();

							}
							if (header.get(j).getId().equals("total_tues")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotal_tues());
								stTotal += lBookingSummary.get(i).getTotal_tues();
								tTotal += lBookingSummary.get(i).getTotal_tues();
							}

							if (header.get(j).getId().equals("mh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getMh40());
								stMH40 += lBookingSummary.get(i).getMh40();
								tMH40 += lBookingSummary.get(i).getMh40();
							}
							if (header.get(j).getId().equals("dh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDh40());
								stDH40 += lBookingSummary.get(i).getDh40();
								tDH40 += lBookingSummary.get(i).getDh40();
							}
							if (header.get(j).getId().equals("rh40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getRh40());
								stRH40 += lBookingSummary.get(i).getRh40();
								tRH40 += lBookingSummary.get(i).getRh40();
							}
							if (header.get(j).getId().equals("di20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDi20());
								stDI20 += lBookingSummary.get(i).getDi20();
								tDI20 += lBookingSummary.get(i).getDi20();
							}
							
							
							if (header.get(j).getId().equals("di40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDi40());
								stDI40 += lBookingSummary.get(i).getDi40();
								tDI40 += lBookingSummary.get(i).getDi40();
							}
							
							if (header.get(j).getId().equals("di45")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getDi45());
								stDI45 += lBookingSummary.get(i).getDi45();
								tDI45 += lBookingSummary.get(i).getDi45();
							}
							
							if (header.get(j).getId().equals("mi20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getMi20());
								stMI20 += lBookingSummary.get(i).getMi20();
								tMI20 += lBookingSummary.get(i).getMi20();
							}
							if (header.get(j).getId().equals("mi40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getMi40());
								stMI40 += lBookingSummary.get(i).getMi40();
								tMI40 += lBookingSummary.get(i).getMi40();
							}
							
							if (header.get(j).getId().equals("odo20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOdo20());
								stODO20 += lBookingSummary.get(i).getOdo20();
								tODO20 += lBookingSummary.get(i).getOdo20();
							}
							
							if (header.get(j).getId().equals("odo40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOdo40());
								stODO40 += lBookingSummary.get(i).getOdo40();
								tODO40 += lBookingSummary.get(i).getOdo40();
							}
							
							
							if (header.get(j).getId().equals("oogi20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOdo20());
								stOOGI20 += lBookingSummary.get(i).getOogi20();
								tOOGI20 += lBookingSummary.get(i).getOogi20();
							}
							
							if (header.get(j).getId().equals("oogi40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOogi40());
								stOOGI40 += lBookingSummary.get(i).getOogi40();
								tOOGI40 += lBookingSummary.get(i).getOogi40();
							}	
							
							
							if (header.get(j).getId().equals("flexi_20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getFlexi_20());
								stFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
								tFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
							}
							if (header.get(j).getId().equals("flexi_40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getFlexi_40());
								stFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
								tFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
							}

							if (header.get(j).getId().equals("weight")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getWeight());
								stweight += lBookingSummary.get(i).getWeight();
								tWeight += lBookingSummary.get(i).getWeight();
							}
							if (header.get(j).getId().equals("oogsl")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getOogsl());
								stoogslotLoss += lBookingSummary.get(i).getOogsl();
								toogslotLoss += lBookingSummary.get(i).getOogsl();
							}
							if (header.get(j).getId().equals("remarks")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getRemarks());
							}

							if (header.get(j).getId().equals("exvoyage")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getExvoyage());
							}
							if (header.get(j).getId().equals("wo")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getWo());
							/*	swo += lBookingSummary.get(i).getWo();
								two += lBookingSummary.get(i).getWo();*/
							}

							if (header.get(j).getId().equals("im51_20")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getIm51_20());
								simco5_20 += lBookingSummary.get(i).getIm51_20();
								timco5_20 += lBookingSummary.get(i).getIm51_20();

							}
							if (header.get(j).getId().equals("im51_40")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getIm51_40());
								simco5_40 += lBookingSummary.get(i).getIm51_40();
								timco5_40 += lBookingSummary.get(i).getIm51_40();

							}
							if (header.get(j).getId().equals("imCharge")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getImCharge());
							}
							if (header.get(j).getId().equals("invoiceTo")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getInvoiceTo());
							}
							if (header.get(j).getId().equals("shipment")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getShipment());
							}
							if (header.get(j).getId().equals("special")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getSpecial());
							}
							if (header.get(j).getId().equals("billingTerms")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getBillingTerms());
							}
							/*
							 * if (header.get(j).getId().equals("stack")) {
							 * incre = incre + 1; cell1 =
							 * row1.createCell(incre);
							 * cell1.setCellStyle(my_style3);
							 * cell1.setCellValue(
							 * lBookingSummary.get(i).getStack()); }
							 */
							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalEmpty());
								stotalempty += lBookingSummary.get(i).getTotalEmpty();
								SEmptymoves += lBookingSummary.get(i).getTotalEmpty();
							}
							if (header.get(j).getId().equals("totalRefer")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalRefer());
								stotalrefere += lBookingSummary.get(i).getTotalRefer();
								Stotalrefere += lBookingSummary.get(i).getTotalRefer();
							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellValue(lBookingSummary.get(i).getTotaloogSlot());
								soogslot += lBookingSummary.get(i).getTotaloogSlot();
								sToogslot += lBookingSummary.get(i).getTotaloogSlot();
							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalEmptyMoves());
								semptymoves += lBookingSummary.get(i).getTotalEmptyMoves();
								tTotalempty += lBookingSummary.get(i).getTotalEmptyMoves();
							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalLatentMoves());
								stotalladen += lBookingSummary.get(i).getTotalLatentMoves();
								sTotalladen += lBookingSummary.get(i).getTotalLatentMoves();
							}
							if (header.get(j).getId().equals("totalMoves")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalMoves());
								stotalmoves += lBookingSummary.get(i).getTotalMoves();
								Stotalmoves += lBookingSummary.get(i).getTotalMoves();
							}
							if (header.get(j).getId().equals("totalImco")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getTotalImco());
								simcoTotal += lBookingSummary.get(i).getTotalImco();
								timcoTotal += lBookingSummary.get(i).getTotalImco();
							}
							if (header.get(j).getId().equals("provamount")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style3);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getProvamount());
								unbilledamount += lBookingSummary.get(i).getProvamount();
								totalunbilledamount += lBookingSummary.get(i).getProvamount();
								
								
							}
							if (header.get(j).getId().equals("quotation")) {
								incre = incre + 1;
								cell1 = row1.createCell(incre);
								cell1.setCellStyle(my_style2);
								cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(lBookingSummary.get(i).getProquotno());
								
							}
						}
						rCount = rCount + 1;
					} else {
						index = 0;
						topIndex = 0;
						Row row2 = excelsheet.createRow((short) rCount);
						Cell cell2 = row2.createCell(0);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 9));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue(" Total For " + lBookingSummary.get(i - 1).getPol() + " to " + lBookingSummary.get(i - 1).getPod());

						cell2 = row2.createCell(1);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(2);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(3);
						cell2.setCellStyle(totalStyle);
						// int incre1 = 3;
						for (int j = 4; j < header.size(); j++) {
							cell2.setCellStyle(totalStyle1);
							if (header.get(j).getId().equals("m20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stm20);
								stm20 = 0;

							}
							if (header.get(j).getId().equals("m40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stm40);
								stm40 = 0;

							}
							if (header.get(j).getId().equals("m45")) {
								cell2 = row2.createCell(j);

								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellValue(stm45);
								stm45 = 0;

							}
							if (header.get(j).getId().equals("d20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std20);
								std20 = 0;
							}
							if (header.get(j).getId().equals("d40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std40);
								std40 = 0;
							}
							if (header.get(j).getId().equals("d45")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(std45);
								std45 = 0;

							}
							if (header.get(j).getId().equals("r20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(str20);
								str20 = 0;

							}
							if (header.get(j).getId().equals("r40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(str40);
								str40 = 0;

							}
							if (header.get(j).getId().equals("oog20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoog20);
								stoog20 = 0;

							}
							if (header.get(j).getId().equals("oog40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoog40);
								stoog40 = 0;

							}
							if (header.get(j).getId().equals("ri20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stri20);
								stri20 = 0;

							}
							if (header.get(j).getId().equals("ri40")) {

								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stri40);
								stri40 = 0;

							}
							if (header.get(j).getId().equals("total20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stTotal20);
								System.out.println("total " + stTotal20);
								stTotal20 = 0;

							}
							if (header.get(j).getId().equals("total40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(sTotal40);
								System.out.println("total " + sTotal40);
								sTotal40 = 0;

							}
							if (header.get(j).getId().equals("total_tues")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stTotal);
								System.out.println("total " + stTotal);
								stTotal = 0;

							}

							if (header.get(j).getId().equals("mh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMH40);
								stMH40 = 0;

							}
							if (header.get(j).getId().equals("dh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDH40);
								stDH40 = 0;

							}
							if (header.get(j).getId().equals("rh40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stRH40);
								stRH40 = 0;

							}
							if (header.get(j).getId().equals("di20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI20);
								stDI20 = 0;

							}
							
							if (header.get(j).getId().equals("di40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI40);
								stDI40 = 0;

							}
							
							if (header.get(j).getId().equals("di45")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stDI45);
								stDI45 = 0;

							}
							
							
							if (header.get(j).getId().equals("mi20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMI20);
								stMI20 = 0;

							}
							if (header.get(j).getId().equals("mi40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stMI40);
								stMI40 = 0;
							}
							
							
							if (header.get(j).getId().equals("odo20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stODO20);
								stODO20 = 0;

							}
							if (header.get(j).getId().equals("odo40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stODO40);
								stODO40 = 0;
							}
							
							
							if (header.get(j).getId().equals("oogi20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stOOGI20);
								stOOGI20 = 0;

							}
							if (header.get(j).getId().equals("oogi40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stOOGI40);
								stOOGI40 = 0;
							}
							
							
							
							if (header.get(j).getId().equals("flexi_20")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stFLEXI_20);
								stFLEXI_20 = 0;

							}
							if (header.get(j).getId().equals("flexi_40")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stFLEXI_40);
								stFLEXI_40 = 0;

							}
							if (header.get(j).getId().equals("weight")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellValue(stweight);
								stweight = 0;

							}
							if (header.get(j).getId().equals("oogsl")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stoogslotLoss);
								stoogslotLoss = 0;

							}

							if (header.get(j).getId().equals("remarks")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}

							if (header.get(j).getId().equals("exvoyage")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("special")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("billingTerms")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("im51_20")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(lBookingSummary.get(i).getIm51_20());
								simco5_20 = lBookingSummary.get(i).getIm51_20();

							}
							if (header.get(j).getId().equals("im51_40")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(lBookingSummary.get(i).getIm51_40());
								simco5_40 = lBookingSummary.get(i).getIm51_40();

							}
							if (header.get(j).getId().equals("stack")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							if (header.get(j).getId().equals("imCharge")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							if (header.get(j).getId().equals("invoicTo")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);

							}
							if (header.get(j).getId().equals("shipment")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);

							}
							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalempty);
								stotalempty = 0;

							}
							if (header.get(j).getId().equals("totalRefer")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalrefere);
								stotalrefere = 0;

							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(soogslot);
								soogslot = 0;

							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(semptymoves);
								semptymoves = 0;

							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalladen);
								stotalladen = 0;

							}
							if (header.get(j).getId().equals("totalMoves")) {
								cell2 = row2.createCell(j);

								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(stotalmoves);
								stotalmoves = 0;

							}
							if (header.get(j).getId().equals("totalImco")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(simcoTotal);
								simcoTotal = 0;
							}
							if (header.get(j).getId().equals("provamount")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(totalStyle1);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue(unbilledamount);
								unbilledamount=0;
								
							}
							if (header.get(j).getId().equals("quotation")) {
								cell2 = row2.createCell(j);
								cell2.setCellStyle(my_style2);
								cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell2.setCellValue("");
							}
							
							

						}
						rCount = rCount + 1;

						Row row3 = excelsheet.createRow((short) rCount);

						Cell cell3 = row3.createCell(0);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPol());

						cell3 = row3.createCell(1);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPod());

						cell3 = row3.createCell(2);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getFpod());

						cell3 = row3.createCell(3);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPolIsoCode());

						cell3 = row3.createCell(4);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getPodIsoCode());

						cell3 = row3.createCell(5);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getFpodIsoCode());

						cell3 = row3.createCell(6);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getMloShortName());

						cell3 = row3.createCell(7);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getStack());

						cell3 = row3.createCell(8);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getSlotshortName());

						cell3 = row3.createCell(9);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(lBookingSummary.get(i).getSubslotShortName());
						
						
						cell3 = row3.createCell(10);
						cell3.setCellStyle(my_style2);
						if (lBookingSummary.get(i).getBookDtlId() != null && lBookingSummary.get(i).getBookDtlId() != "" && !lBookingSummary.get(i).getBookDtlId().isEmpty()) {
							cell3.setCellValue(lBookingSummary.get(i).getBookDtlId());
						} else {
							cell3.setCellValue("-");
						}
						// int incre2 = 3;
						for (int j = 10; j < header.size(); j++) {
							cell3.setCellStyle(my_style3);
							if (header.get(j).getId().equals("m20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getM20());
								stm20 += lBookingSummary.get(i).getM20();
								tm20 += lBookingSummary.get(i).getM20();
								;

							}
							if (header.get(j).getId().equals("m40")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getM40());
								stm40 += lBookingSummary.get(i).getM40();
								tm40 += lBookingSummary.get(i).getM40();
							}
							if (header.get(j).getId().equals("m45")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getM45());
								stm45 += lBookingSummary.get(i).getM45();
								tm45 += lBookingSummary.get(i).getM45();
							}
							if (header.get(j).getId().equals("d20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getD20());
								std20 += lBookingSummary.get(i).getD20();
								td20 += lBookingSummary.get(i).getD20();
							}
							if (header.get(j).getId().equals("d40")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getD40());
								std40 += lBookingSummary.get(i).getD40();
								td40 += lBookingSummary.get(i).getD40();
							}
							if (header.get(j).getId().equals("d45")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getD45());
								std45 += lBookingSummary.get(i).getD45();
								td45 += lBookingSummary.get(i).getD45();
							}
							if (header.get(j).getId().equals("r20")) {
								// incre2 = incre2 + 1;
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getR20());
								str20 += lBookingSummary.get(i).getR20();
								tr20 += lBookingSummary.get(i).getR20();
							}
							if (header.get(j).getId().equals("r40")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getR40());
								str40 += lBookingSummary.get(i).getR40();
								tr40 += lBookingSummary.get(i).getR40();
							}
							if (header.get(j).getId().equals("oog20")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOog20());
								stoog20 += lBookingSummary.get(i).getOog20();
								toog20 += lBookingSummary.get(i).getOog20();
							}
							if (header.get(j).getId().equals("oog40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOog40());
								stoog40 += lBookingSummary.get(i).getOog40();
								toog40 += lBookingSummary.get(i).getOog40();
							}
							if (header.get(j).getId().equals("ri20")) {
								cell3 = row3.createCell(j);
								// cell3 = row3.createCell(4);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getRi20());
								stri20 += lBookingSummary.get(i).getRi20();
								tri20 += lBookingSummary.get(i).getRi20();
							}
							if (header.get(j).getId().equals("ri40")) {

								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getRi40());
								stri40 += lBookingSummary.get(i).getRi40();
								tri40 += lBookingSummary.get(i).getRi40();
							}
							if (header.get(j).getId().equals("total20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotal20());
								stTotal20 += lBookingSummary.get(i).getTotal20();
								tTotal20 += lBookingSummary.get(i).getTotal20();
							}
							if (header.get(j).getId().equals("total40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotal40());
								sTotal40 += lBookingSummary.get(i).getTotal40();
								tTotal40 += lBookingSummary.get(i).getTotal40();
							}
							if (header.get(j).getId().equals("total_tues")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotal_tues());
								stTotal += lBookingSummary.get(i).getTotal_tues();
								tTotal += lBookingSummary.get(i).getTotal_tues();
							}

							if (header.get(j).getId().equals("mh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getMh40());
								stMH40 += lBookingSummary.get(i).getMh40();
								tMH40 += lBookingSummary.get(i).getMh40();
							}
							if (header.get(j).getId().equals("dh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDh40());
								stDH40 += lBookingSummary.get(i).getDh40();
								tDH40 += lBookingSummary.get(i).getDh40();
							}
							if (header.get(j).getId().equals("rh40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getRh40());
								stRH40 += lBookingSummary.get(i).getRh40();
								tRH40 += lBookingSummary.get(i).getRh40();
							}
							if (header.get(j).getId().equals("di20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDi20());
								stDI20 += lBookingSummary.get(i).getDi20();
								tDI20 += lBookingSummary.get(i).getDi20();
							}
							if (header.get(j).getId().equals("di40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDi40());
								stDI40 += lBookingSummary.get(i).getDi40();
								tDI40 += lBookingSummary.get(i).getDi40();
							}
							
							if (header.get(j).getId().equals("di45")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getDi45());
								stDI45 += lBookingSummary.get(i).getDi45();
								tDI45 += lBookingSummary.get(i).getDi45();
							}
							
							if (header.get(j).getId().equals("mi20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getMi20());
								stMI20 += lBookingSummary.get(i).getMi20();
								tMI20 += lBookingSummary.get(i).getMi20();
							}
							if (header.get(j).getId().equals("mi40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getMi40());
								stMI40 += lBookingSummary.get(i).getMi40();
								tMI40 += lBookingSummary.get(i).getMi40();
							}
							
							
							
		                    if (header.get(j).getId().equals("odo20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOdo20());
								stODO20 += lBookingSummary.get(i).getOdo20();
								tODO20 += lBookingSummary.get(i).getOdo20();
							}
							if (header.get(j).getId().equals("odo40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOdo40());
								stODO40 += lBookingSummary.get(i).getOdo40();
								tODO40 += lBookingSummary.get(i).getOdo40();
							}
							
							if (header.get(j).getId().equals("oogi20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOogi20());
								stOOGI20 += lBookingSummary.get(i).getOogi20();
								tOOGI20 += lBookingSummary.get(i).getOogi20();
							}
							if (header.get(j).getId().equals("oogi40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOogi40());
								stOOGI40 += lBookingSummary.get(i).getOogi40();
								tOOGI40 += lBookingSummary.get(i).getOogi40();
							}
							
							
							
							if (header.get(j).getId().equals("flexi_20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getFlexi_20());
								stFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
								tFLEXI_20 += lBookingSummary.get(i).getFlexi_20();
							}
							if (header.get(j).getId().equals("flexi_40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getFlexi_40());
								stFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
								tFLEXI_40 += lBookingSummary.get(i).getFlexi_40();
							}

							if (header.get(j).getId().equals("weight")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getWeight());
								stweight += lBookingSummary.get(i).getWeight();
								tWeight += lBookingSummary.get(i).getWeight();
							}
							if (header.get(j).getId().equals("oogsl")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getOogsl());
								stoogslotLoss += lBookingSummary.get(i).getOogsl();
								toogslotLoss += lBookingSummary.get(i).getOogsl();
							}
							if (header.get(j).getId().equals("remarks")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getRemarks());
							}

							if (header.get(j).getId().equals("exvoyage")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getExvoyage());
							}
							if (header.get(j).getId().equals("wo")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getWo());
						/*		swo += lBookingSummary.get(i).getWo();
								two += lBookingSummary.get(i).getWo();*/
							}

							if (header.get(j).getId().equals("im51_20")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getIm51_20());
								simco5_20 += lBookingSummary.get(i).getIm51_20();
								timco5_20 += simco5_20;

							}
							if (header.get(j).getId().equals("im51_40")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getIm51_40());
								simco5_40 += lBookingSummary.get(i).getIm51_40();
								timco5_40 += lBookingSummary.get(i).getIm51_40();

							}

							if (header.get(j).getId().equals("stack")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getStack());
							}
							if (header.get(j).getId().equals("imCharge")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getImCharge());
							}
							if (header.get(j).getId().equals("invoiceTo")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getInvoiceTo());
							}
							if (header.get(j).getId().equals("shipment")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getShipment());
							}
							if (header.get(j).getId().equals("special")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getSpecial());
							}
							if (header.get(j).getId().equals("billingTerms")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getBillingTerms());
							}

							/*
							 * int simco5 = 0, swo = 0, stotalempty = 0,
							 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
							 * stotalladen = 0, stotalmoves = 0; int timco5 = 0,
							 * two = 0, tTotalempty = 0, Stotalrefere = 0,
							 * sToogslot = 0, SEmptymoves = 0, sTotalladen = 0,
							 * Stotalmoves = 0;
							 */
							if (header.get(j).getId().equals("totalEmpty")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalEmpty());
								stotalempty += lBookingSummary.get(i).getTotalEmpty();
								SEmptymoves += lBookingSummary.get(i).getTotalEmpty();
							}
							if (header.get(j).getId().equals("totalRefer")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalRefer());
								stotalrefere += lBookingSummary.get(i).getTotalRefer();
								Stotalrefere += lBookingSummary.get(i).getTotalRefer();
							}
							if (header.get(j).getId().equals("totaloogSlot")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellValue(lBookingSummary.get(i).getTotaloogSlot());
								soogslot += lBookingSummary.get(i).getTotaloogSlot();
								sToogslot += lBookingSummary.get(i).getTotaloogSlot();
							}
							if (header.get(j).getId().equals("totalEmptyMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalEmptyMoves());
								semptymoves += lBookingSummary.get(i).getTotalEmptyMoves();
								tTotalempty += lBookingSummary.get(i).getTotalEmptyMoves();
							}
							if (header.get(j).getId().equals("totalLatentMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalLatentMoves());
								stotalladen += lBookingSummary.get(i).getTotalLatentMoves();
								sTotalladen += lBookingSummary.get(i).getTotalLatentMoves();
							}
							if (header.get(j).getId().equals("totalMoves")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalMoves());
								stotalmoves += lBookingSummary.get(i).getTotalMoves();
								Stotalmoves += lBookingSummary.get(i).getTotalMoves();
							}
							if (header.get(j).getId().equals("totalImco")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getTotalImco());
								simcoTotal += lBookingSummary.get(i).getTotalImco();
								timcoTotal += lBookingSummary.get(i).getTotalImco();
							}
							if (header.get(j).getId().equals("provamount")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style3);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getProvamount());
								unbilledamount += lBookingSummary.get(i).getProvamount();
								totalunbilledamount += lBookingSummary.get(i).getProvamount();
								
							}
							if (header.get(j).getId().equals("quotation")) {
								cell3 = row3.createCell(j);
								cell3.setCellStyle(my_style2);
								cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell3.setCellValue(lBookingSummary.get(i).getProquotno());
								
							}
							
						}
						rCount = rCount + 1;
					}

				}

				if (i == lBookingSummary.size() - 1) {
					System.out.println("third if loop ");
					Row row4 = excelsheet.createRow((short) rCount);
					Cell cell4 = row4.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 9));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue(" Total For " + lBookingSummary.get(i).getPol() + "" + "" + " to " + "" + lBookingSummary.get(i).getPod());

					cell4 = row4.createCell(1);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(2);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(3);
					cell4.setCellStyle(totalStyle);
					for (int j = 4; j < header.size(); j++) {
						cell4.setCellStyle(totalStyle1);
						if (header.get(j).getId().equals("m20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellValue(stm20);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						if (header.get(j).getId().equals("m40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stm40);

						}
						if (header.get(j).getId().equals("m45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stm45);

						}
						if (header.get(j).getId().equals("d20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std20);

						}
						if (header.get(j).getId().equals("d40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std40);

						}
						if (header.get(j).getId().equals("d45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(std45);

						}
						if (header.get(j).getId().equals("r20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(str20);

						}
						if (header.get(j).getId().equals("r40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(str40);

						}
						if (header.get(j).getId().equals("oog20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoog20);

						}
						if (header.get(j).getId().equals("oog40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoog40);
						}
						if (header.get(j).getId().equals("ri20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stri20);

						}
						if (header.get(j).getId().equals("ri40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stri40);

						}
						if (header.get(j).getId().equals("total20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stTotal20);
						}
						if (header.get(j).getId().equals("total40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(sTotal40);

						}
						if (header.get(j).getId().equals("total_tues")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stTotal);

						}

						if (header.get(j).getId().equals("mh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMH40);

						}
						if (header.get(j).getId().equals("dh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDH40);

						}
						if (header.get(j).getId().equals("rh40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stRH40);

						}
						if (header.get(j).getId().equals("di20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI20);

						}
						if (header.get(j).getId().equals("di40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI40);

						}
						
						if (header.get(j).getId().equals("di45")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stDI45);

						}
						
						if (header.get(j).getId().equals("mi20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMI20);

						}
						if (header.get(j).getId().equals("mi40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stMI40);

						}
						
						
						if (header.get(j).getId().equals("odo20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stODO20);

						}
						if (header.get(j).getId().equals("odo40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stODO40);

						}
						
						if (header.get(j).getId().equals("oogi20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stOOGI20);

						}
						if (header.get(j).getId().equals("oogi40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stOOGI40);

						}						
						
						
						if (header.get(j).getId().equals("flexi_20")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stFLEXI_20);

						}
						if (header.get(j).getId().equals("flexi_40")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stFLEXI_40);

						}

						if (header.get(j).getId().equals("weight")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellValue(stweight);

						}
						if (header.get(j).getId().equals("oogsl")) {

							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stoogslotLoss);

						}

						if (header.get(j).getId().equals("remarks")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);

						}

						if (header.get(j).getId().equals("exvoyage")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);

						}
						if (header.get(j).getId().equals("wo")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
		

						}

						if (header.get(j).getId().equals("im51_20")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(simco5_20);

						}
						if (header.get(j).getId().equals("im51_40")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(simco5_40);

						}

						/*
						 * if (header.get(j).getId().equals("stack")) { cell4 =
						 * row4.createCell(j);
						 * 
						 * cell4.setCellStyle(totalStyle1);
						 * cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
						 * 
						 * }
						 */
						if (header.get(j).getId().equals("imCharge")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
	

						}
						if (header.get(j).getId().equals("invoicTo")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
			

						}
						if (header.get(j).getId().equals("billingTerms")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
				

						}
						if (header.get(j).getId().equals("special")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
			

						}
						if (header.get(j).getId().equals("shipment")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

						}

						if (header.get(j).getId().equals("totalEmpty")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalempty);
							stotalempty = 0;

						}
						if (header.get(j).getId().equals("totalRefer")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalrefere);
							stotalrefere = 0;

						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(soogslot);
							soogslot = 0;

						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(semptymoves);
							semptymoves = 0;

						}
						if (header.get(j).getId().equals("totalLatentMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalladen);
							stotalladen = 0;

						}
						if (header.get(j).getId().equals("totalMoves")) {
							cell4 = row4.createCell(j);

							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(stotalmoves);
							stotalmoves = 0;

						}
						if (header.get(j).getId().equals("totalImco")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(simcoTotal);
							simcoTotal = 0;
						}
						if (header.get(j).getId().equals("provamount")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(unbilledamount);
							unbilledamount=0;
						}
						if (header.get(j).getId().equals("quotation")) {
							cell4 = row4.createCell(j);
							cell4.setCellStyle(my_style2);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue("");
							
						}
						
						

					}
					rCount = rCount + 1;
					Row row5 = excelsheet.createRow((short) rCount);
					Cell cell5 = row5.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 9));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(1);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(2);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(3);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(4);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(5);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(6);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(7);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(8);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(9);
					cell5.setCellStyle(totalStyle);

					for (int j = 10; j < header.size(); j++) {
						cell5.setCellStyle(totalStyle1);
						if (header.get(j).getId().equals("m20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm20);
						}
						if (header.get(j).getId().equals("m40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm40);
						}
						if (header.get(j).getId().equals("m45")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tm45);
						}
						if (header.get(j).getId().equals("d20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td20);

						}
						if (header.get(j).getId().equals("d40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td40);
						}
						if (header.get(j).getId().equals("d45")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(td45);
						}
						if (header.get(j).getId().equals("r20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tr20);
						}
						if (header.get(j).getId().equals("r40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tr40);
						}
						if (header.get(j).getId().equals("oog20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toog20);
						}
						if (header.get(j).getId().equals("oog40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toog40);
						}
						if (header.get(j).getId().equals("ri20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tri20);
						}
						if (header.get(j).getId().equals("ri40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tri40);
						}
						if (header.get(j).getId().equals("total20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal20);
						}
						if (header.get(j).getId().equals("total40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal40);
						}
						if (header.get(j).getId().equals("total_tues")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotal);
						}

						if (header.get(j).getId().equals("mh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMH40);
						}
						if (header.get(j).getId().equals("dh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDH40);
						}
						if (header.get(j).getId().equals("rh40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tRH40);
						}
						if (header.get(j).getId().equals("di20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI20);
						}
						if (header.get(j).getId().equals("di40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI40);
						}
						
						if (header.get(j).getId().equals("di45")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tDI45);
						}
												
						
						if (header.get(j).getId().equals("mi20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMI20);
						}
						if (header.get(j).getId().equals("mi40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tMI40);
						}
						
						if (header.get(j).getId().equals("odo20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tODO20);
						}
						if (header.get(j).getId().equals("odo40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tODO40);
						}
						
						if (header.get(j).getId().equals("oogi20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tOOGI20);
						}
						if (header.get(j).getId().equals("oogi40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tOOGI40);
						}
						
						
						
						
						if (header.get(j).getId().equals("flexi_20")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tFLEXI_20);
						}
						if (header.get(j).getId().equals("flexi_40")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tFLEXI_40);
						}

						if (header.get(j).getId().equals("weight")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellValue(Math.round(tWeight));
						}

						if (header.get(j).getId().equals("oogsl")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(toogslotLoss);
						}
						if (header.get(j).getId().equals("remarks")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}

						if (header.get(j).getId().equals("exvoyage")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("special")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("billingTerms")) {

							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}

						/*
						 * int simco5 = 0, swo = 0, stotalempty = 0,
						 * stotalrefere = 0, soogslot = 0, semptymoves = 0,
						 * stotalladen = 0, stotalmoves = 0; int timco5 = 0, two
						 * = 0, tTotalempty = 0, Stotalrefere = 0, sToogslot =
						 * 0, SEmptymoves = 0, sTotalladen = 0, Stotalmoves = 0;
						 */

						if (header.get(j).getId().equals("wo")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(two);
						}
						if (header.get(j).getId().equals("im51_20")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(timco5_20);
						}
						if (header.get(j).getId().equals("im51_40")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(timco5_40);
						}
						/*
						 * if (header.get(j).getId().equals("stack")) { cell5 =
						 * row5.createCell(j); cell5.setCellStyle(totalStyle1);
						 * }
						 */
						/*
						 * if (header.get(j).getId().equals("imCharge")) { cell5
						 * = row5.createCell(j);
						 * cell5.setCellStyle(totalStyle1); }
						 */
						if (header.get(j).getId().equals("invoiceTo")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("shipment")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
						}
						if (header.get(j).getId().equals("totalEmpty")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(SEmptymoves);
						}
						if (header.get(j).getId().equals("totalRefer")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(Stotalrefere);
						}
						if (header.get(j).getId().equals("totaloogSlot")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(sToogslot);
						}
						if (header.get(j).getId().equals("totalEmptyMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(tTotalempty);
						}

						if (header.get(j).getId().equals("totalLatentMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(sTotalladen);
						}

						if (header.get(j).getId().equals("totalMoves")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(Stotalmoves);
						}
						if (header.get(j).getId().equals("imCharge")) {
							cell5 = row5.createCell(j);

							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);

						}
						if (header.get(j).getId().equals("totalImco")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(timcoTotal);
						}
						if (header.get(j).getId().equals("provamount")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(totalStyle1);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue(totalunbilledamount);
						}
						if (header.get(j).getId().equals("quotation")) {
							cell5 = row5.createCell(j);
							cell5.setCellStyle(my_style2);
							cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell5.setCellValue("");
						}
					}
					globalGrandTotal = rCount + 2;
				}

			}

			if(methodType == 0){
				if(!method.equalsIgnoreCase("Schedule")) {
					slotCalculationMethodNew(excelsheet, workbook, globalGrandTotal, slotSet, resultlist, subHeaderStyle,objWholeData,bookingSummary);
				}else {
					slotCalculationMethodscheduleNew(excelsheet, workbook, globalGrandTotal, slotSet, resultlist, subHeaderStyle,objWholeData,bookingSummary);
				}
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	@SuppressWarnings("unchecked")
	private void slotCalculationMethodNew(XSSFSheet excelsheet, XSSFWorkbook workbook, int globalGrandTotal, ArrayList<String> slotSet,
			List<Map<String, Object>> resultlist, XSSFCellStyle subHeaderStyle, BookingSummaryResultBean objWholeData,BookingSummary bookingSummary) {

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
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int i = 0; i < slotSet.size(); i++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotSet.get(i));

			cell = row.createCell(slotPosition + 1);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 2);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 3);
			cell.setCellStyle(subHeaderStyle);
			excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));


			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");
			

			
			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			slotPosition += 3;
		}

		cell = row.createCell(++slotPosition);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");

		cell = row.createCell(slotPosition + 1);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 2);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 3);
		cell.setCellStyle(subHeaderStyle);
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));


		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");
		
		cell1 = row1.createCell(slotPosition + 3);

		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");
		globalGrandTotal = globalGrandTotal + 2;

		// first iterate the slotSet to get the headers
		// get one of the item.
		// iterate the resultlist and check whether it maps the given key
		// if it matches, get the object and print.
		slotSet.add("TOTAL");
		String polComp = "";
		String podComp = "";
		int tsum20 = 0;
		int tsum40 = 0, tTotal,tfl20,tfl40;
		double tweight = 0;
		ArrayList<Map> grandTotalList = new ArrayList<>();
		Map<String, Map<String, Double>> map = new HashMap<>();
		Map<String, Map<String, Double>> gtmap = new HashMap<>();
		for (Map topheader : resultlist) {
			String pol = (String) topheader.get("POL");
			String pod = (String) topheader.get("POD");

			if ((!polComp.equals(pol) && !polComp.isEmpty()) || (!podComp.isEmpty() && !podComp.equals(pod))) {
				int temp = 2;
				Row row3 = excelsheet.createRow((short) globalGrandTotal++);
				excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(totalStyle);
				cell3.setCellValue("Sub Total For " + polComp);
				grandTotalList.add(map);

				for (String header : slotSet) {

					if (map.containsKey(header))
						tsum20 = map.get(header).get("sum20").intValue();
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum20);

					tsum40 = map.get(header).get("sum40").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum40);

					tTotal = map.get(header).get("totaltues").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tTotal);
					


					tweight = map.get(header).get("totlWeight").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellValue(tweight);

				}
			}

			map = new HashMap<>();
			polComp = pol;
			podComp = pod;
			int slotTotIndex = 2;
			Row row2 = excelsheet.createRow((short) globalGrandTotal++);
			
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pol);
			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pod);
			// for creation of sub total
			for (String header : slotSet) {
				Map obj = (Map) topheader.get(header);
				//BookingSummaryDto obj = (BookingSummaryDto) topheader.get(header); 
				if (obj != null) {
					Double sum20 = Double.parseDouble(obj.get("sum20").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sum20);

					Double sum40 = Double.parseDouble(obj.get("sum40").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(sum40);

					Double totaltues = Double.parseDouble(obj.get("totaltues").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell2.setCellValue(totaltues);
					


					Double totlWeight = Double.parseDouble(obj.get("totlWeight").toString());
					cell2 = row2.createCell(slotTotIndex++);
					cell2.setCellStyle(my_style3);
					cell2.setCellValue(totlWeight);

					// Slot, <summ20, 100>>
					// Insert or Update the
					if (map.containsKey(header)) {
						map.get(header).put("sum20", map.get(header).get("sum20").doubleValue() + sum20);
						map.get(header).put("sum40", map.get(header).get("sum40").doubleValue() + sum40);
						map.get(header).put("totaltues", map.get(header).get("totaltues").doubleValue() + totaltues);
//						map.get(header).put("flexii20", map.get(header).get("flexii20").doubleValue() + totalFl20);
//						map.get(header).put("flexii40", map.get(header).get("flexii40").doubleValue() + totalFl40);
						map.get(header).put("totlWeight", map.get(header).get("totlWeight") + totlWeight);
					} else {
						map.put(header, new HashMap<String, Double>());
						map.get(header).put("sum20", sum20);
						map.get(header).put("sum40", sum40);
						map.get(header).put("totaltues", totaltues);
//						map.get(header).put("flexii20", totalFl20);
//						map.get(header).put("flexii40", totalFl40);
						map.get(header).put("totlWeight", totlWeight);

					}
					// grand

					if (gtmap.containsKey(header)) {
						gtmap.get(header).put("sum20", gtmap.get(header).get("sum20") + sum20);
						gtmap.get(header).put("sum40", gtmap.get(header).get("sum40") + sum40);
						gtmap.get(header).put("totaltues", gtmap.get(header).get("totaltues") + totaltues);
//						gtmap.get(header).put("flexii20", gtmap.get(header).get("flexii20") + totalFl20);
//						gtmap.get(header).put("flexii40", gtmap.get(header).get("flexii40") + totalFl40);
						gtmap.get(header).put("totlWeight", gtmap.get(header).get("totlWeight") + totlWeight);
					} else {
						gtmap.put(header, new HashMap<String, Double>());
						gtmap.get(header).put("sum20", sum20);
						gtmap.get(header).put("sum40", sum40);
						gtmap.get(header).put("totaltues", totaltues);
//						gtmap.get(header).put("flexii20", totalFl20);
//						gtmap.get(header).put("flexii40", totalFl40);
						gtmap.get(header).put("totlWeight", totlWeight);

					}
					// grand

				}

			}

			// for printing sub total

		}
		Row row4 = excelsheet.createRow((short) globalGrandTotal++);
		Cell cell4 = row4.createCell(0);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Sub Total For " + polComp);
		grandTotalList.add(map);
		int temp2 = 2;
		System.out.println("temp2");
		System.out.println(temp2);
		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (map.containsKey(header))
				tsum20 = (map.get(header).get("sum20")).intValue();
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum20);

			if (map.get(header).get("sum40") != null) {
				tsum40 = (map.get(header).get("sum40")).intValue();
			} else {
				tsum40 = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum40);

			if (map.get(header).get("totaltues") != null) {
				tTotal = (map.get(header).get("totaltues")).intValue();
			} else {
				tTotal = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tTotal);

			if (map.get(header).get("totlWeight") != null) {
				tweight = map.get(header).get("totlWeight").intValue();
			} else {
				tweight = 0;
			}	
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellValue(tweight);
			System.out.println(temp2);

		}

		Row row5 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell5 = row5.createCell(0);
		cell5.setCellStyle(totalStyle);
		cell5.setCellValue("Grand Total");

		cell5 = row5.createCell(1);
		cell5.setCellStyle(totalStyle);
		int temp3 = 2;

		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (gtmap.containsKey(header))
				tsum20 = gtmap.get(header).get("sum20").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum20);

			tsum40 = gtmap.get(header).get("sum40").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum40);

			tTotal = gtmap.get(header).get("totaltues").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tTotal);
			


			tweight = Math.round(gtmap.get(header).get("totlWeight"));
			;
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellValue(tweight);

		}
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		Row rowalloc = excelsheet.createRow((short) globalGrandTotal);
		cell = rowalloc.createCell(slotPosition++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Allocation");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal, globalGrandTotal, slotPosition-1, slotPosition + 6));


		
		slotPosition = 0;

		Row rowa1 = excelsheet.createRow((short) globalGrandTotal+1);
		Row rowa2 = excelsheet.createRow((short) globalGrandTotal+2);
		
		cell1 = rowa1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("JV Share");
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Slot");
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Allocation");
		
		cell1 = rowa1.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowa2.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Loadings");
		
		cell1 = rowa1.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowa2.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
				
		cell1 = rowa1.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Utilization");
		
		cell1 = rowa1.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowa2.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowa2.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		List<BookingSummary> allocationList = new ArrayList<>();
		List<BookingSummary> utilizationList = new ArrayList<>();
		
		utilizationList = bookingSummaryDAO.getUtilizedTeus(bookingSummary);
		String sector = bookingSummaryDAO.getsectorCode(bookingSummary.getVoyageNo());
		allocationList = bookingSummaryDAO.getAllocationTeus(bookingSummary.getVesselId(),sector);
		
		for(int al=0;al<allocationList.size();al++) {
			
			String aSlot = allocationList.get(al).getSlotName();
            allocationList.get(al).setUtilizedTues("0");
            allocationList.get(al).setUtilizedWeight("0");
            allocationList.get(al).setSlotutilpercentage((BigDecimal.valueOf(0.0)));
            allocationList.get(al).setSlotweightpercentage((BigDecimal.valueOf(0.0)));
            
			for(int ut=0;ut<utilizationList.size();ut++) {

				String  uSlot = utilizationList.get(ut).getSlot();
				int uTeus = Integer.parseInt(utilizationList.get(ut).getUtilizedTues());
				double uWeight = Double.parseDouble(utilizationList.get(ut).getUtilizedWeight());
				
				if (aSlot.equalsIgnoreCase(uSlot)) {

					allocationList.get(al).setUtilizedTues(String.valueOf(Integer.parseInt(allocationList.get(al).getUtilizedTues())+uTeus));
                    allocationList.get(al).setUtilizedWeight(String.valueOf(Double.parseDouble(allocationList.get(al).getUtilizedWeight())+uWeight));
//                    console.log("util total for each slot");
//                    console.log(uSlot);
//                    console.log($scope.allocationList[key].utilizedTues);
                    BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
                    BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();

                    //total percentage
                    double totalPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedTues()) / slotAllocateUs.doubleValue()) * 100;
                    double newnumber = Math.round(totalPercentage * 100.0) / 100.0;
                    if (newnumber > 0) {
                    	allocationList.get(al).setSlotutilpercentagestr(String.valueOf(newnumber) + "%");
                    } else {
                    	allocationList.get(al).setSlotutilpercentagestr("0");
                    }
                    System.out.print("util - "+allocationList.get(al).getSlotutilpercentagestr());

                    //weight percentage
                    double totalweightPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedWeight()) / slotAllocaweight.doubleValue()) * 100;
                    double newnumber1 = Math.round(totalweightPercentage * 100.0) / 100.0;
                    if (newnumber1 > 0) {

                    	allocationList.get(al).setSlotweightpercentagestr(String.valueOf(newnumber1) + "%");
                    } else {
                    	allocationList.get(al).setSlotweightpercentagestr("0");
                    }
                    System.out.print("weight - "+allocationList.get(al).getSlotweightpercentagestr());
                    
                } else {

                }
				
			}
			
			allocationList.get(al).setUtilizedTues(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedTues()))));
			allocationList.get(al).setUtilizedWeight(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedWeight()))));	
			
		}
		
		for(int al=0;al<allocationList.size();al++) {
		
        Row rowall = excelsheet.createRow((short) globalGrandTotal);
        
        BigDecimal slotallocpercent = allocationList.get(al).getSlotallocpercentage();
        BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
        BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();
		
		cell1 = rowall.createCell(slotPosition);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotallocpercent.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+1);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotName());
		
		cell1 = rowall.createCell(slotPosition+2);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocateUs.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+3);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocaweight.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+4);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedTues()));
		
		cell1 = rowall.createCell(slotPosition+5);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedWeight()));
		
		cell1 = rowall.createCell(slotPosition+6);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotutilpercentagestr());
		
		cell1 = rowall.createCell(slotPosition+7);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotweightpercentagestr());
		
		}

	}
	
	@SuppressWarnings("unchecked")
	private void slotCalculationMethodscheduleNew(XSSFSheet excelsheet, XSSFWorkbook workbook, int globalGrandTotal, ArrayList<String> slotSet, List<Map<String, Object>> resultlist,
			XSSFCellStyle subHeaderStyle, BookingSummaryResultBean objWholeData,BookingSummary bookingSummary) {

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
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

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

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int i = 0; i < slotSet.size(); i++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotSet.get(i));

			cell = row.createCell(slotPosition + 1);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 2);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 3);
			cell.setCellStyle(subHeaderStyle);
			excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition+1, (short) slotPosition + 4));
			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");
			
			
			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			slotPosition += 3;
		}

		cell = row.createCell(++slotPosition);
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition+1, (short) slotPosition + 4));
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");

		cell = row.createCell(slotPosition + 1);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 2);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 3);
		cell.setCellStyle(subHeaderStyle);

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");
		

		cell1 = row1.createCell(slotPosition + 3);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");
		globalGrandTotal = globalGrandTotal + 2;

		// first iterate the slotSet to get the headers
		// get one of the item.
		// iterate the resultlist and check whether it maps the given key
		// if it matches, get the object and print.
		slotSet.add("TOTAL");
		String polComp = "";
		String podComp = "";
		int tsum20 = 0;
		int tsum40 = 0, tTotal,tfl20,tfl40;
		double tweight = 0;
		ArrayList<Map> grandTotalList = new ArrayList<>();
		Map<String, Map<String, Double>> map = new HashMap<>();
		Map<String, Map<String, Double>> gtmap = new HashMap<>();
		for (Map topheader : resultlist) {
			String pol = (String) topheader.get("POL");
			String pod = (String) topheader.get("POD");

			if ((!polComp.equals(pol) && !polComp.isEmpty()) || (!podComp.isEmpty() && !podComp.equals(pod))) {
				int temp = 2;
				Row row3 = excelsheet.createRow((short) globalGrandTotal++);
				excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
				Cell cell3 = row3.createCell(0);
				cell3.setCellStyle(totalStyle);
				cell3.setCellValue("Sub Total For " + polComp);
				grandTotalList.add(map);

				for (String header : slotSet) {

					if (map.containsKey(header))
						tsum20 = map.get(header).get("sum20").intValue();
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum20);

					tsum40 = map.get(header).get("sum40").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tsum40);

					tTotal = map.get(header).get("totaltues").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(tTotal);
					


					tweight = map.get(header).get("totlWeight").intValue();
					;
					cell3 = row3.createCell(temp++);
					cell3.setCellStyle(totalStyle);
					cell3.setCellValue(tweight);

				}
			}

			map = new HashMap<>();
			polComp = pol;
			podComp = pod;
			int slotTotIndex = 2;
			Row row2 = excelsheet.createRow((short) globalGrandTotal++);
			// excelsheet.addMergedRegion(new CellRangeAddress((short)
			// globalGrandTotal, (short) globalGrandTotal, 0, 1));
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pol);
			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(pod);
			// for creation of sub total
			for (String header : slotSet) {
				BookingSummaryDto obj = (BookingSummaryDto) topheader.get(header);


			            if (obj != null) {
			                Double sum20 = parseDouble(obj.getSum20());
			                Double sum40 = parseDouble(obj.getSum40());
			                Double totaltues = parseDouble(obj.getTotaltues());
//			                Double totalFl20 = parseDouble(obj.getFlexii20());
//			                Double totalFl40 = parseDouble(obj.getFlexii40());
			                Double totalFl20 = 0.0;
			                Double totalFl40 = 0.0;
			                Double totlWeight = parseDouble(obj.getTotlWeight());

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			                cell2.setCellValue(sum20);

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			                cell2.setCellValue(sum40);

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			                cell2.setCellValue(totaltues);
;

			                cell2 = row2.createCell(slotTotIndex++);
			                cell2.setCellStyle(my_style3);
			                cell2.setCellValue(totlWeight);

			                // Slot, <summ20, 100>>
			                // Insert or Update the
			                updateMap(map, header, sum20, sum40, totaltues, totalFl20, totalFl40, totlWeight);

			                // grand
			                updateMap(gtmap, header, sum20, sum40, totaltues, totalFl20, totalFl40, totlWeight);
			            }

			}

			// for printing sub total

		}
		Row row4 = excelsheet.createRow((short) globalGrandTotal++);
		Cell cell4 = row4.createCell(0);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Sub Total For " + polComp);
		grandTotalList.add(map);
		int temp2 = 2;
		System.out.println("temp2");
		System.out.println(temp2);
		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (map.containsKey(header))
				tsum20 = (map.get(header).get("sum20")).intValue();
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum20);

			if (map.get(header).get("sum40") != null) {
				tsum40 = (map.get(header).get("sum40")).intValue();
			} else {
				tsum40 = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tsum40);

			if (map.get(header).get("totaltues") != null) {
				tTotal = (map.get(header).get("totaltues")).intValue();
			} else {
				tTotal = 0;
			}
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(tTotal);


			if (map.get(header).get("totlWeight") != null) {
				tweight = map.get(header).get("totlWeight").intValue();
			} else {
				tweight = 0;
			}	
			cell4 = row4.createCell(temp2++);
			cell4.setCellStyle(totalStyle);
			cell4.setCellValue(tweight);
			System.out.println(temp2);

		}

		Row row5 = excelsheet.createRow((short) globalGrandTotal++);
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal - 1, (short) globalGrandTotal - 1, 0, 1));
		Cell cell5 = row5.createCell(0);
		cell5.setCellStyle(totalStyle);
		cell5.setCellValue("Grand Total");

		cell5 = row5.createCell(1);
		cell5.setCellStyle(totalStyle);
		int temp3 = 2;

		for (String header : slotSet) {
			tsum20 = 0;
			tsum40 = 0;
			tTotal = 0;
			tweight = 0;
			if (gtmap.containsKey(header))
				tsum20 = gtmap.get(header).get("sum20").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum20);

			tsum40 = gtmap.get(header).get("sum40").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tsum40);

			tTotal = gtmap.get(header).get("totaltues").intValue();
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell5.setCellValue(tTotal);
			
			tweight = Math.round(gtmap.get(header).get("totlWeight"));
			;
			cell5 = row5.createCell(temp3++);
			cell5.setCellStyle(totalStyle);
			cell5.setCellValue(tweight);

		}
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		Row rowalloc1 = excelsheet.createRow((short) globalGrandTotal);
		cell = rowalloc1.createCell(slotPosition++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Allocation");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal, globalGrandTotal, slotPosition-1, slotPosition + 6));

		slotPosition = 0;

		Row rowa = excelsheet.createRow((short) globalGrandTotal+1);
		Row rowaa = excelsheet.createRow((short) globalGrandTotal+2);
		
		cell1 = rowa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("JV Share");
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Slot");
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+2, slotPosition, slotPosition));
		
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Allocation");
		
		cell1 = rowa.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowaa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Loadings");
		
		cell1 = rowa.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowaa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
				
		cell1 = rowa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Utilization");
		
		cell1 = rowa.createCell(slotPosition+1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("");
		excelsheet.addMergedRegion(new CellRangeAddress(globalGrandTotal+1, globalGrandTotal+1, slotPosition, slotPosition+1));
		
		cell1 = rowaa.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Teus");
		
		cell1 = rowaa.createCell(++slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Tons");
		
		globalGrandTotal = globalGrandTotal + 3;
		slotPosition = 0;
		
		List<BookingSummary> allocationList = new ArrayList<>();
		List<BookingSummary> utilizationList = new ArrayList<>();
		
		utilizationList = bookingSummaryDAO.getUtilizedTeus(objWholeData.getHeaderDetails());
		String sector = bookingSummaryDAO.getsectorCode(objWholeData.getHeaderDetails().getVoyageNo());
		allocationList = bookingSummaryDAO.getAllocationTeus(objWholeData.getHeaderDetails().getVesselName(),sector);
		
		for(int al=0;al<allocationList.size();al++) {
			
			String aSlot = allocationList.get(al).getSlotName();
            allocationList.get(al).setUtilizedTues("0");
            allocationList.get(al).setUtilizedWeight("0");
            allocationList.get(al).setSlotutilpercentage((BigDecimal.valueOf(0.0)));
            allocationList.get(al).setSlotweightpercentage((BigDecimal.valueOf(0.0)));
            
			for(int ut=0;ut<utilizationList.size();ut++) {

				String  uSlot = utilizationList.get(ut).getSlot();
				int uTeus = Integer.parseInt(utilizationList.get(ut).getUtilizedTues());
				double uWeight = Double.parseDouble(utilizationList.get(ut).getUtilizedWeight());
				
				if (aSlot.equalsIgnoreCase(uSlot)) {

					allocationList.get(al).setUtilizedTues(String.valueOf(Integer.parseInt(allocationList.get(al).getUtilizedTues())+uTeus));
                    allocationList.get(al).setUtilizedWeight(String.valueOf(Double.parseDouble(allocationList.get(al).getUtilizedWeight())+uWeight));
//                    console.log("util total for each slot");
//                    console.log(uSlot);
//                    console.log($scope.allocationList[key].utilizedTues);
                    BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
                    BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();

                    //total percentage
                    double totalPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedTues()) / slotAllocateUs.doubleValue()) * 100;
                    double newnumber = Math.round(totalPercentage* 100.0) / 100.0;
                    if (newnumber > 0) {
                    	allocationList.get(al).setSlotutilpercentagestr(String.valueOf(newnumber) + "%");
                    } else {
                    	allocationList.get(al).setSlotutilpercentagestr("0");
                    }
                    System.out.print("util - "+allocationList.get(al).getSlotutilpercentagestr());

                    //weight percentage
                    double totalweightPercentage = (Double.parseDouble(allocationList.get(al).getUtilizedWeight()) / slotAllocaweight.doubleValue()) * 100;
                    double newnumber1 = Math.round(totalweightPercentage * 100.0) / 100.0;
                    if (newnumber1 > 0) {

                    	allocationList.get(al).setSlotweightpercentagestr(String.valueOf(newnumber1) + "%");
                    } else {
                    	allocationList.get(al).setSlotweightpercentagestr("0");
                    }
                    System.out.print("weight - "+allocationList.get(al).getSlotweightpercentagestr());
                    
                } else {

                }
				
			}
			
			allocationList.get(al).setUtilizedTues(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedTues()))));
			allocationList.get(al).setUtilizedWeight(String.valueOf(Math.round(Double.valueOf(allocationList.get(al).getUtilizedWeight()))));	
			
		}
		
		for(int al=0;al<allocationList.size();al++) {
		
        Row rowall = excelsheet.createRow((short) globalGrandTotal);
        
        BigDecimal slotallocpercent = allocationList.get(al).getSlotallocpercentage();
        BigDecimal slotAllocateUs = allocationList.get(al).getSlotallocteus();
        BigDecimal slotAllocaweight = allocationList.get(al).getSlotallocweight();
		
		cell1 = rowall.createCell(slotPosition);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotallocpercent.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+1);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotName());
		
		cell1 = rowall.createCell(slotPosition+2);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocateUs.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+3);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(slotAllocaweight.doubleValue());
		
		cell1 = rowall.createCell(slotPosition+4);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedTues()));
		
		cell1 = rowall.createCell(slotPosition+5);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(Double.parseDouble(allocationList.get(al).getUtilizedWeight()));
		
		cell1 = rowall.createCell(slotPosition+6);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotutilpercentagestr());
		
		cell1 = rowall.createCell(slotPosition+7);
		cell1.setCellStyle(my_style3);
		cell1.setCellValue(allocationList.get(al).getSlotweightpercentagestr());
		
		}
		
		
		

	}
	
	
}
