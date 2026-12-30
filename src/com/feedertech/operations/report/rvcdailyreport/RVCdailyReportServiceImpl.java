package com.feedertech.operations.report.rvcdailyreport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;


@Service
public class RVCdailyReportServiceImpl implements RVCdailyReportService {
	
	@Autowired
	RVCdailyReportDAO RVCdailyReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<RVCdailyReportBean> getCompanyList() throws CustomException {
		return RVCdailyReportDAO.getCompanyList();
	}
	
	@Override
	public List<SelectivityBean> getYearList() throws CustomException {
		return RVCdailyReportDAO.getYearList();
	}
	
	@Override
	public RVCdailyReportBean getWeek(RVCdailyReportBean objRequestBean) throws CustomException {
		return RVCdailyReportDAO.getWeek(objRequestBean);
	}
	
	@Override
	public RVCdailyReportResultBean getRVCVoyageList(RVCdailyReportBean objRequestBean) throws CustomException {
		return RVCdailyReportDAO.getRVCVoyageList(objRequestBean);
	}
	
	@Override
	public String ExcelRVCReport(RVCdailyReportBean objRequestBean,List<RVCdailyReportBean> ob, String path) throws IOException {
		// TODO Auto-generated method stub
	    String fileName = "";
	    
		
		String Formcode = "F3752";
		String Exporttype=".xlsx";
		String ExportName="RVC_Daily_Report";
	    
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			//Sheet sheet1 = wb.createSheet("RVC DAILY REPORT");
			XSSFSheet excelsheet = wb.createSheet("WK");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet,subHeaderStyle);
			setExcelRows(excelsheet,wb, objRequestBean,ob, subHeaderStyle);
			
			
			for (int i = 0; i < 16; i++) {
				excelsheet.autoSizeColumn(i);
			}
			
			writeExcel(wb, path);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("WK");

	}
	
	private void setExcelSubHeader(Sheet excelsheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
				try {
					
					int rowNumber = 0;			
					Row row0 = excelsheet.createRow((short)1);
					row0.setHeight((short) 700);
					subHeaderStyle.setWrapText(true);

				    Cell cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("SERVICE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("VESSEL NAME");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("COMPLETION");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("COMPLETED PORT");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("PIC");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("RVC SUBMITTED FOR REVIEW");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("HOD");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("VOY. CLOSED");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("FINAL REVIEW");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("CIRCULATED");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("DELAY");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("REMARKS/REASON FOR DELAY");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("RV-PROFORMA");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("RV-ACTUAL");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("ADDL. RV DAYS");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("REASON FOR ADDL. RV DAYS");
						
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}
	
	private void setExcelRows(Sheet excelsheet, XSSFWorkbook wb, RVCdailyReportBean objRequestBean,List<RVCdailyReportBean> ob, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				List<RVCdailyReportBean> bean=new ArrayList<>();
				bean=RVCdailyReportDAO.ExcelRVCdailyReport(objRequestBean,ob);
				
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			
			XSSFCellStyle dateCellStyle1 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 50);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);

			
			dateCellStyle1.setFont(font3);
			//my_style2.setWrapText(true);
			dateCellStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			CreationHelper createHelper = wb.getCreationHelper();
			dateCellStyle1.setDataFormat(createHelper.createDataFormat().getFormat("dd-MMM-yy"));
		    
			DateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
	
			DecimalFormat d = new DecimalFormat("#.00");
			
			int rowNumberCount = 2;
			   for (RVCdailyReportBean values : bean) {
					
				int count = 0;
				Row row0 = excelsheet.createRow(rowNumberCount++);

			
				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getService());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselname());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCompletion());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCompletedPort());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPic());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getReview());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getHod());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageclosed());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getFinalreview());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCirculated());

				if(values.getDelay() == null) {
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");	
				}else {
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(values.getDelay() + " Days");
				}
				

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getReasodelay());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(d.format(values.getRvproforma()) + " Days");

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(d.format(values.getRvactual()) + " Days");

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(d.format(values.getRvproforma() - values.getRvactual()) + " Days");
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getReasonrvdays());

			   }

		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
			
	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/RVC_Daily_Report.xlsx";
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
	
	
	// Service for RVC Piechart

	@Override
	public RVCdailyReportResultBean getDgPieforAprRejStats(String sector, String fromDate, String toDate, String range, String vslType, DGstatisticsBean objRequestBean) {
		// TODO Auto-generated method stub
		return RVCdailyReportDAO.getDgPieforAprRejStats(sector, fromDate, toDate, range, vslType, objRequestBean);
	}

}
