package com.feedertech.master.salescall;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalesCallServiceImpl implements SalesCallService {

	@Autowired
	SalesCallDAO salesCallDao;

	//List
	@Override
	public List<SalesCallBean> getSalesCallList(SalesCallBean bean) {
		return salesCallDao.getSalesCallList(bean);
	}

	@Override
	public Integer getCallNumber() {
		return salesCallDao.getCallNumber();
	}
	
	//Add
	@Override
	public SalesCallResultBean insert(SalesCallResultBean sales) throws Exception {
		// TODO Auto-generated method stub
		return salesCallDao.insert(sales);
	}

	//Edit
	@Override
	public SalesCallBean getSalesCallEdit(String salescallAutoId)  {
		// TODO Auto-generated method stub
		return salesCallDao.getSalesCallEdit(salescallAutoId);
	}

	//Mail
	@Override
	public SalesCallResultBean SendMail(SalesCallBean bean)  {
		// TODO Auto-generated method stub
		return salesCallDao.SendMail(bean);
	}
	
	@Override
	public SalesCallResultBean update(SalesCallResultBean sales) throws Exception {
		// TODO Auto-generated method stub
		return salesCallDao.update(sales);
	}

	//Delete
	@Override
	public SalesCallBean delete(String salescallAutoId) {
		// TODO Auto-generated method stub
		return salesCallDao.delete(salescallAutoId);
	}
	//Drop Down
	@Override
	public List<SalesCallBean> getexecutive() {
		// TODO Auto-generated method stub
		return salesCallDao.getexecutive();
	}
	@Override
	public List<SalesCallBean> getpol() {
		// TODO Auto-generated method stub
		return salesCallDao.getpol();
	}
	@Override
	public List<SalesCallBean> getpod() {
		// TODO Auto-generated method stub
		return salesCallDao.getpod();
	}
	
	@Override
	public List<SalesCallBean> getcontainer() {
		
		// TODO Auto-generated method stub
		return salesCallDao.getcontainer();
	}
	
	@Override
	public List<SalesCallBean> getcustomer() {
		// TODO Auto-generated method stub
		return salesCallDao.getcustomer();
	}
	
	@Override
	public List<SalesCallBean> getsalesPlanEntryCustomer() {
		// TODO Auto-generated method stub
		return salesCallDao.getsalesPlanEntryCustomer();
	}

	
	@Override
	public List getAssignToList(String  Location) throws Exception {
		// TODO Auto-generated method stub
		return salesCallDao.getAssignToList(Location); 
		
	}
	
	@Override
	public boolean exportExcel(String exportFilesPath, List<SalesCallBean> salesList) {
		// TODO Auto-generated method stub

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
			my_style.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.WHITE.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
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
			HSSFSheet excelSheet = workbook.createSheet("Sales Meet");
			//

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			//InputStream inputStream = new FileInputStream(ConfigurationProps.exportFilesPath);
	
			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, salesList, my_style1, my_style2, my_style3);

			// image insert


			// export excell
			String filename = writeExcel(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return true;

	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 23));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SALES MEET");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {

		try {

			Row row = excelSheet.createRow((short) 4);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sales Call Number");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Customer Type");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Assigned To");
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Type of Call");
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Mode of Contact");
			
			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Person Met");
			
			Cell cell61 = row.createCell(7);
			cell61.setCellStyle(my_style1);
			cell61.setCellValue("Visit Date");
			
			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Designation");
			
			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Email ID");
			
			Cell cell9 = row.createCell(10);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Objective");
			
			Cell cell10 = row.createCell(11);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Commodity");
			
			Cell cell11 = row.createCell(12);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Date");
			
			Cell cell12 = row.createCell(13);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Next Call Date");

			Cell cell13 = row.createCell(14);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Status");
			
			Cell cell14 = row.createCell(15);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Conditions For Support");
			
			Cell cell15 = row.createCell(16);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Reason For Support");
			
			Cell cell16 = row.createCell(17);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("Reason For Not Supporting");
			
			Cell cell17 = row.createCell(18);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("Remarks");
			
			Cell cell18 = row.createCell(19);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("POL");
			
			Cell cell19 = row.createCell(20);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("POD");
			
			Cell cell20 = row.createCell(21);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("Container Type");
			
			Cell cell21 = row.createCell(22);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Boxes");
			
			Cell cell22 = row.createCell(23);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Expected On");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(HSSFSheet excelSheet, List<SalesCallBean> salesList,
			HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int record = 5, sno = 1;
		String code = "null";
		String vessel = "null";
		int i = 2;
		int j = 2;
		int k = 3;
		int oldcount = 5;
		try {

			int serial = 1;
			for (SalesCallBean Bean : salesList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(Bean.getSalescallAutoId());

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(Bean.getCustomer());
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(Bean.getCustomerType());
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(Bean.getExecutive());
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(Bean.getTypeOfCall());
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(Bean.getModeOfContact());
				
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(Bean.getPersonMet());
				
				Cell cell61 = row.createCell(7);
				cell61.setCellStyle(my_style2);
				cell61.setCellValue(Bean.getVisitDate());
				
				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(Bean.getDesignation());
				
				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(Bean.getEmailId());
				
				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(Bean.getObjective());
				
				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(Bean.getCommodity());
				
				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(Bean.getCreatedOn());
				
				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(Bean.getNextCallDate());
				
				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(Bean.getStatus());
				
				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(Bean.getConditions());
				
				Cell cell15 = row.createCell(16);
				cell15.setCellStyle(my_style2);
				cell15.setCellValue(Bean.getSupport());
				
				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style2);
				cell16.setCellValue(Bean.getNotSupport());
				
				Cell cell17 = row.createCell(18);
				cell17.setCellStyle(my_style2);
				cell17.setCellValue(Bean.getObjRemarks());
				
				Cell cell18 = row.createCell(19);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(Bean.getPol());
				
				Cell cell19 = row.createCell(20);
				cell19.setCellStyle(my_style2);
				cell19.setCellValue(Bean.getPod());
				
				Cell cell20 = row.createCell(21);
				cell20.setCellStyle(my_style2);
				cell20.setCellValue(Bean.getContainerType());
				
				Cell cell21 = row.createCell(22);
				cell21.setCellStyle(my_style2);
				cell21.setCellValue(Bean.getBoxes());
				
				Cell cell22 = row.createCell(23);
				cell22.setCellStyle(my_style2);
				cell22.setCellValue(Bean.getExpectedOn());

				

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook workbook, String pdfFile) {

		String l_str_file_out = pdfFile + "/" + "Sales Meet.xls";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

			fileOut = new FileOutputStream(l_str_file_out);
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
		return "Sales Meet.xls";
	}
	
	//List
		@Override
		public List<SalesCallBean> getSalesCallListMob(SalesCallBean bean) {
			return salesCallDao.getSalesCallListMob(bean);
		}

}
