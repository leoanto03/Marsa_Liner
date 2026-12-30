package com.feedertech.master.serviceProfile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFPicture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class ServiceProfileServiceImpl implements ServiceProfileService {

	@Autowired
	ServiceProfileDAO objServiceMasterDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<ServiceProfileBean> getServiceMasterList(int limit, int offset) throws Exception {
		return objServiceMasterDAO.getServiceMasterList(limit, offset);
	}

	@Override
	public ServiceProfileResultBean getCompanyLocation() {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.getCompanyLocation();
	}

	@Override
	public ServiceProfileResultBean getportforEdit(String sectorCode) {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.getportforEdit(sectorCode);
	}

	@Override
	public ServiceProfileBean addServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.addServiceMaster(objServiceMasterResultBean,userId);
	}

	@Override
	public ServiceProfileBean addServiceDetail(ServiceProfileResultBean objServiceMasterResultBean) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.addServiceDetail(objServiceMasterResultBean);
	}
	
	@Override
	public ServiceProfileResultBean editServiceMaster(String sectorCode) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.editServiceMaster(sectorCode);
	}

	@Override
	public ServiceProfileBean updateServiceMaster(ServiceProfileResultBean objServiceMasterResultBean,String userId) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.updateServiceMaster(objServiceMasterResultBean,userId);
	}

	@Override
	public ServiceProfileBean updateServiceMasterDetail(ServiceProfileResultBean objServiceMasterResultBean ) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.addServiceDetail(objServiceMasterResultBean);
	}
	
	@Override
	public boolean deleteServiceMaster(String sectorCode) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.deleteServiceMaster(sectorCode);
	}

	@Override
	public List getService() throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.getService();
	}
	
	@Override
	public void excelExportSecProf(String filepath, String fileName, String imgPath ) {
		
		String Formcode = "F3669";
		String Exporttype=".xlsx";
		String ExportName="Service_profile";
		
		try {
			// Create HSSFWork Book
			//XSSFWorkbook workbook = new XSSFWorkbook();
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			//mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			//mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			//mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			//mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight( (short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints( (short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SUB Header
			 */
			
			XSSFCellStyle subMainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			//subMainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			//subMainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			//subMainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			//subMainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subMainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font subfont = workbook.createFont();

			subfont.setFontHeight( (short) 200);
			subfont.setFontName("Arial");
			subfont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			subfont.setColor(HSSFColor.BLACK.index);
			subfont.setFontHeightInPoints( (short) 10);

			subMainHeaderStyle.setFont(subfont);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			Font font9 = workbook.createFont();
			font9.setFontHeight( (short) 200);
			font9.setFontName("Arial");
			font9.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font9.setColor(HSSFColor.BLACK.index);
			font9.setFontHeightInPoints( (short) 10);
			subHeaderStyle.setFont(font9);
			
			
			XSSFCellStyle my_style =(XSSFCellStyle)  workbook.createCellStyle();
			my_style.setWrapText(true);
			my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			// font.setColor(HSSFColor.BLUE.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style.setFont(font3);

			XSSFCellStyle my_style1 =(XSSFCellStyle)  workbook.createCellStyle();
			my_style1.setWrapText(true);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style1.setFont(font4);

			// Create a blank sheet
			SXSSFSheet excelsheet = (SXSSFSheet) workbook.createSheet("Service Profile");
			excelsheet.setRandomAccessWindowSize(100);
			// set main header
						setExcelMainHeader(excelsheet, workbook, imgPath, my_style, my_style1);
						 
 
			setExcelMainHeader(excelsheet, mainHeaderStyle,subMainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			List <ServiceProfileDetail> reportList= objServiceMasterDAO.getServicePortReportList(); 
			setExcelRows(excelsheet, reportList, workbook, subHeaderStyle);
			for (int i = 0; i < 10; i++) {
				excelsheet.autoSizeColumn(i);
			  }
			if (fileName.equalsIgnoreCase("")) {
				fileName = "ServiceProfile";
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
	private void setExcelMainHeader(SXSSFSheet excelSheet, SXSSFWorkbook wb, String imgPath, XSSFCellStyle my_style, XSSFCellStyle my_style1) throws IOException {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);

	//	excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

		Cell cell = row.createCell((short) 0);
		// cell.setCellValue("Row 1");
		//cell.setCellStyle(my_style1);
		// setMergingStyle(row, my_style1, 0, 5);
		// Cell cell = row.createCell((short) 2);
		// cell.setCellValue("Disbursement Accounting");

		//setMergingStyle(row, my_style1, 0, 5);
		// for image inserting in excel
		InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "favicon.png");
		byte[] bytes = IOUtils.toByteArray(my_banner_image);
		int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
		my_banner_image.close();
		XSSFDrawing drawing = (XSSFDrawing) excelSheet.createDrawingPatriarch();
		XSSFClientAnchor my_anchor = new XSSFClientAnchor();
		double scale = 0.3;
		my_anchor.setAnchorType(0);
		my_anchor.setRow1(0);
		my_anchor.setCol1(1);
		my_anchor.setRow2(0);
		my_anchor.setCol2(0);
		// my_anchor.setDx1(2);

		XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
		my_picture.resize(scale);
		my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

	}
	private void setExcelMainHeader(SXSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle,XSSFCellStyle subMainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 0, 3, 9));
		Cell cell = row.createCell(3);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("SERVICE PROFILE");
		
		  row = excelsheet.createRow(1);
		excelsheet.addMergedRegion(new CellRangeAddress(1, 1, 3, 9));
		  cell = row.createCell(3);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Marsa Liner Shipping LLC");
		
		  row = excelsheet.createRow(2);
		excelsheet.addMergedRegion(new CellRangeAddress(2, 2, 3, 9));
		  cell = row.createCell(3);
		cell.setCellStyle(subMainHeaderStyle);
		cell.setCellValue("PO Box: 23174, Dubai, UAE");
		
		  row = excelsheet.createRow(3);
			excelsheet.addMergedRegion(new CellRangeAddress(3, 3, 3, 9));
			  cell = row.createCell(3);
			cell.setCellStyle(subMainHeaderStyle);
			cell.setCellValue("Tel: 04-2105105, Fax: 04-2105106");

	}
	
	private void setExcelRows(SXSSFSheet excelsheet,List <ServiceProfileDetail> reportList, SXSSFWorkbook workbook,
			XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints( (short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight( (short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints( (short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight( (short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints( (short) 10);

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

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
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
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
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
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);

			int rCount = 5;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			int servicemergeStart =rCount;
			String sector = "";
			for (int i = 0; i < reportList .size(); i++) {
					Row row = excelsheet.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(rCount-4);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getSectorCode() );
					
					if(!sector.isEmpty() && !sector.equals(reportList.get(i).getSectorCode()) ){
						sector = reportList.get(i).getSectorCode();
						excelsheet.addMergedRegion(new CellRangeAddress(servicemergeStart, (short) rCount-1, count-1, (short) count-1));
						servicemergeStart = rCount;
					}else if(!sector.isEmpty() && sector.equals(reportList.get(i).getSectorCode()) ){
						sector = reportList.get(i).getSectorCode();
						excelsheet.addMergedRegion(new CellRangeAddress(servicemergeStart, (short) rCount, count-1, (short) count-1));
//						servicemergeStart = rCount;
					}else{
						sector = reportList.get(i).getSectorCode();
					}
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getFrequency()  );

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getOwnJv() );
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getVesselOpt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getVesselCount() );


					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getVessel() );

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getNominalCapacity() );

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getEffectiveCapacity());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(reportList.get(i).getPortRotation() );

					rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void setExcelSubHeader(SXSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sl No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Frequency");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MARSALINER own Service or JV with");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("No. of Vessels");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessels");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Nominal Capacity (TEU)");
 

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Effective Capacity @ 14 tons (TEU)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Rotation");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void writeExcel(SXSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = filePath + "/" + filePathName + ".xlsx";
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
	
}