package com.feedertech.master.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
  
@Service
public class ServiceMasterServiceImpl implements ServiceMasterService {

	@Autowired
	ServiceMasterDAO objServiceMasterDAO;

	@Override
	public List<ServiceMasterBean> getServiceMasterList() throws Exception {
		return objServiceMasterDAO.getServiceMasterList();
	}

	@Override
	public ServiceMasterResultBean getCompanyLocation() {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.getCompanyLocation();
	}

	@Override
	public ServiceMasterResultBean getportforEdit(String sectorCode) {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.getportforEdit(sectorCode);
	}

	@Override
	public ServiceMasterBean addServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.addServiceMaster(objServiceMasterResultBean,userId);
	}

	@Override
	public ServiceMasterResultBean editServiceMaster(String sectorCode) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.editServiceMaster(sectorCode);
	}

	@Override
	public ServiceMasterBean updateServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws Exception {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.updateServiceMaster(objServiceMasterResultBean,userId);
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
	public String uploadFile(MultipartFile file,String sector) {
		return objServiceMasterDAO.uploadFile(file,sector);

	}

	@Override
	public List<ServiceMasterBean> getproformaSchedule() {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.getproformaSchedule();
	}

	@Override
	public boolean deleteproformaSchedule(String id) {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.deleteproformaSchedule(id);
	}

	@Override
	public boolean exportExcel(String exportFilesPath, String id) {

		ServiceMasterResultBean resultBean = objServiceMasterDAO.search(id);
		
		boolean response = false;
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);

			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style_green = (XSSFCellStyle) workbook.createCellStyle();
			my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);

			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);

			XSSFCellStyle my_style_green_right_align = (XSSFCellStyle) workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
			my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);

			XSSFCellStyle my_style_red = (XSSFCellStyle) workbook.createCellStyle();
			my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_red.setAlignment(my_style.ALIGN_LEFT);

			Font font_red = workbook.createFont();
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red.setFont(font_red);

			XSSFCellStyle my_style_red_right_align = (XSSFCellStyle) workbook.createCellStyle();
			my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
			my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red_right_align.setFont(font_red);

			// Create a blank sheet
			// HSSFSheet excelSheet = workbook.createSheet("General Ledger");

			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("PRO");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in
														// memory,

			// set main header
			setExcelMainHeader(excelSheet, my_style, resultBean.getSearchList());

			// set header
			setExceSublHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(workbook, excelSheet, resultBean.getSearchList(), my_style1, my_style2, my_style3);

			for (int i = 0; i < 14; i++) {
				excelSheet.autoSizeColumn(i);
			}
			// export excell
			writeExcel(workbook, exportFilesPath);
			response = true;
		} catch (Exception e) {
				e.printStackTrace();
			}

		return response;
	}
	
	private String checkNullValue(String value) {
		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null") || value.trim() == "") {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value.trim();
	}
	
	private void setExcelMainHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style, List<ServiceMasterBean> list) {
		Row row = excelSheet.createRow(1);
		excelSheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 13));
		Cell cell = row.createCell( 0);
		cell.setCellValue(list.get(0).getSectorCode()+ " SERVICE");
		cell.setCellStyle(my_style);
	}

	private String writeExcel(SXSSFWorkbook workbook, String path) {

		String sOutFile = path + "/PROFORMA_SCHEDULE.xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url = path + "/PROFORMA_SCHEDULE.xlsx";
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

	private void setExcelRows(SXSSFWorkbook workbook, SXSSFSheet excelSheet, List<ServiceMasterBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3;

		try {
			ServiceMasterBean bean1 = objServiceMasterDAO.getCalculationValues(searchList.get(0).getId());
			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
			
			DateFormat dt2 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("ddd HH:mm"));
			
			for (ServiceMasterBean bean : searchList) {
				 
				Row row = excelSheet.createRow( record++);
				row.setHeight( (short)  350);
 		   
			     Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(bean.getPort()));
				
				Date arriDate = dt2.parse(bean.getArrivedDate());
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(dateCellStyle2);
				cell2.setCellValue(arriDate);
	
				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(Integer.parseInt(bean.getPilotInHrs()));
	
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(dateCellStyle2);
				cell4.setCellValue(dt2.parse(bean.getBerthed()) );
	
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(dateCellStyle2);
				cell5.setCellValue(dt2.parse(bean.getUnBerthed()) );

					 
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				if(bean.getPilotOutHrs().isEmpty())
				cell6.setCellValue(checkNullValue(bean.getPilotOutHrs()));
				else
				cell6.setCellValue(Integer.parseInt(checkNullValue(bean.getPilotOutHrs())));
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(dateCellStyle2);
				cell7.setCellValue(dt2.parse(bean.getETA_sailed()) );
	
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				if(bean.getBuffer().isEmpty()){
					cell8.setCellValue(checkNullValue(bean.getBuffer()));
				}else{
					cell8.setCellValue(Integer.parseInt(checkNullValue(bean.getBuffer())));
				}
				
				
				
				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style2);
				if(bean.getWindowHrs().isEmpty())
					cell9.setCellValue(checkNullValue(bean.getWindowHrs()));
				 else
				    cell9.setCellValue(Integer.parseInt(checkNullValue(bean.getWindowHrs())));
				
				
				
				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style2);
				if(bean.getPortStay().isEmpty())
					cell10.setCellValue(checkNullValue(bean.getPortStay()));
			    else
 				   cell10.setCellValue(Integer.parseInt(checkNullValue(bean.getPortStay())));
	
				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style2);
				if(bean.getDistance().isEmpty())
					cell11.setCellValue(checkNullValue(bean.getDistance()));
			    else
 			     	cell11.setCellValue(Integer.parseInt(checkNullValue(bean.getDistance())));
				
				
				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style2);
				if(bean.getSpeed().isEmpty() )
					cell12.setCellValue(checkNullValue(bean.getSpeed()));
			    else
 				 cell12.setCellValue(Integer.parseInt(checkNullValue(bean.getSpeed())));
	
				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style2);
				if(bean.getSteamingHrs().isEmpty())
					cell13.setCellValue(checkNullValue(bean.getSteamingHrs()));
			    else
 				  cell13.setCellValue(Integer.parseInt(bean.getSteamingHrs()));
				
				Cell cell14 = row.createCell(13);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(Integer.parseInt(checkNullValue(bean.getMoves())));
 				
			 
			}
			Row row2 = excelSheet.createRow(record+1);
			row2.setHeight( (short)  350);
			
			Cell cell1 = row2.createCell(0);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("");
			
			Cell cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("");

			Cell cell3 = row2.createCell(2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");

			Cell cell4 = row2.createCell(3);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");

			Cell cell5 = row2.createCell(4);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue("");

			Cell cell6 = row2.createCell(5);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue("");
			
			Cell cell7 = row2.createCell(6);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue("");
			
			Cell cell8 = row2.createCell(7);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue("");
			
			Cell cell9 = row2.createCell(8);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue("");
			
			Cell cell9f = row2.createCell(9);
			cell9f.setCellStyle(my_style2);
			cell9f.setCellValue("");
			
			Cell cell10 = row2.createCell(10);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue("");
			
			Cell cell11 = row2.createCell(11);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue("");
			
			Cell cell12 = row2.createCell(12);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue("");
			
			Cell cell13 = row2.createCell(13);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue("");
			
			
			
			Row row1 = excelSheet.createRow(record+1);
			row1.setHeight( (short)  350);
			
			CellRangeAddress mergedRegion5 = new CellRangeAddress(record+1, record+1, 0, 5); // (fromRow, toRow, fromCol, toCol)
			excelSheet.addMergedRegion(mergedRegion5);
			
			Cell cell1e = row1.createCell(0);
			cell1e.setCellStyle(my_style1);
			cell1e.setCellValue("TOT VOY IN DAYS");
			
			Cell cell2eg = row1.createCell(1);
			cell2eg.setCellStyle(my_style2);
			cell2eg.setCellValue("");

			Cell cell3eg = row1.createCell(2);
			cell3eg.setCellStyle(my_style2);
			cell3eg.setCellValue("");

			Cell cell4eg = row1.createCell(3);
			cell4eg.setCellStyle(my_style2);
			cell4eg.setCellValue("");

			Cell cell5eg = row1.createCell(4);
			cell5eg.setCellStyle(my_style2);
			cell5eg.setCellValue("");

			Cell cell6eg = row1.createCell(5);
			cell6eg.setCellStyle(my_style2);
			cell6eg.setCellValue("");
			  
			Cell cell2e = row1.createCell(6);
			cell2e.setCellStyle(my_style2);
			cell2e.setCellValue(bean1.getArrivedcal());

			Cell cell3e = row1.createCell(7);
			cell3e.setCellStyle(my_style2);
			cell3e.setCellValue("");

			Cell cell4e = row1.createCell(8);
			cell4e.setCellStyle(my_style2);
			cell4e.setCellValue(bean1.getWindowcal());

			Cell cell5e = row1.createCell(9);
			cell5e.setCellStyle(my_style2);
			cell5e.setCellValue(bean1.getPortcal());

			Cell cell6e = row1.createCell(10);
			cell6e.setCellStyle(my_style2);
			cell6e.setCellValue(bean1.getDistancecal());
			
			Cell cell7e = row1.createCell(11);
			cell7e.setCellStyle(my_style2);
			cell7e.setCellValue(bean1.getSpeedcal());
			
			Cell cellhe = row1.createCell(12);
			cellhe.setCellStyle(my_style2);
			cellhe.setCellValue(bean1.getSteamingHrcal());
			
			Cell cell8e = row1.createCell(13);
			cell8e.setCellStyle(my_style2);
			cell8e.setCellValue(bean1.getMovescal());


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExceSublHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow(2);
			row.setHeight( (short)  350);
			 
			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Arrived");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("PILOT IN (Hrs)");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Berthed");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("UNBERTHED");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("PILOT OUT (Hrs)");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("ETA/SAILED");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("BUFFER");
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("WINDOW HRS");
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("PORT STAY");

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("DISTANCE");

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("SPEED");

			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Steaming Hrs");
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("MOVES");
			 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String saveproformaSchedule(String id, String validfrom, String validtill, Integer versionNo) {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.saveproformaSchedule(id,validfrom,validtill,versionNo);
	}

	@Override
	public boolean uploadfileNew(ServiceMasterBean bean, String sector, String id) {
		// TODO Auto-generated method stub
		return objServiceMasterDAO.uploadfileNew(bean,sector,id);
	}

	@Override
	public void insertFiles(String id, String filename, String path) {
		objServiceMasterDAO.insertFiles(id,filename,path);
		
	}

	
}