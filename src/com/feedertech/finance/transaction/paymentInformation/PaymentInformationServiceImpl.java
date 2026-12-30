package com.feedertech.finance.transaction.paymentInformation;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CommonUtil;

@Transactional
@Service
public class PaymentInformationServiceImpl implements PaymentInformationService {

	@Autowired
	PaymentInformationDao objPaymentInformationDAO;
	private PaymentInformationBean reffbean;
	

	@Override
	public List<PaymentInformationBean> getCompanyList() throws Exception {

		return objPaymentInformationDAO.getCompanyList();
	}
	
	@Override
	public List<PaymentInformationBean> getPaymentInformationList(int limit, int offset) throws Exception {

		return objPaymentInformationDAO.getPaymentInformationList();
	}
	
	@Override
	public List<PaymentInformationBean> searchByFilter(PaymentInformationBean objPaymentInformationBean) throws Exception {

		return objPaymentInformationDAO.searchByFilter(objPaymentInformationBean);
	}

	@Override
	public List<PaymentInformationBean> getSupplierList() {

		return objPaymentInformationDAO.getSupplierList();
	}

	@Override
	public List<PaymentInformationBean> showPendingPaymentInformationList(PaymentInformationBean objPaymentInformationBean) {

		return objPaymentInformationDAO.showPendingPaymentInformationList(objPaymentInformationBean);
	}
	
	@Override
	public List<PaymentInformationBean> showPendingPaymentSetOff(PaymentInformationBean objPaymentInformationBean) {

		return objPaymentInformationDAO.showPendingPaymentSetOff(objPaymentInformationBean);
	}

	@Override
	public boolean savePaymentInformation(List<PaymentInformationBean> alPaymentInformationList) {

		return objPaymentInformationDAO.savePaymentInformation(alPaymentInformationList);
	}

	@Override
	public PaymentInformationBean getPaymentOrderDetail(String sPaymentNo) {

		return objPaymentInformationDAO.getPaymentOrderDetail(sPaymentNo);
	}

	@Override
	public boolean deletePaymentInformation(String sPaymentNo) {

		return objPaymentInformationDAO.deletePaymentInformation(sPaymentNo);
	}

	@Override
	public boolean updatePaymentInformation(PaymentInformationBean objPaymentInformationBean) {

		return objPaymentInformationDAO.updatePaymentInformation(objPaymentInformationBean);
	}

	@Override
	public boolean approvePaymentOrder(List<String> alApprovedList) {

		return objPaymentInformationDAO.approvePaymentOrder(alApprovedList);
	}
	
	@Override
	public boolean rejectPaymentInformation(List<String> alApprovedList) {

		return objPaymentInformationDAO.rejectPaymentInformation(alApprovedList);
	}

	@Override
	public void excellexport(PaymentInformationBean objPaymentInformationBean, String exportFilesPath, String fileNme) {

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
			XSSFSheet excelsheet = workbook.createSheet("PayementInformation");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			
			setLabelDetails(excelsheet, workbook, subHeaderStyle, objPaymentInformationBean);
			setExcelRows(excelsheet, workbook, objPaymentInformationBean, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "PayementInformation";
			}
			writeExcel(workbook, exportFilesPath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 11));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Payment Information  Details");

	}

	private void setLabelDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, PaymentInformationBean objWholeData) {
		int rowCount = 2;
		Row row = excelsheet.createRow(rowCount);

		for (int i = 0; i <= 1; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payment Order No");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 0, 1));
		
		for (int i = 2; i < 3; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);

			cell.setCellValue(objWholeData.getPaymentInformationNo());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 2, 3));
		
		for (int i = 4; i <= 5; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payment Order Date");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 4, 5));
		
		for (int i = 6; i < 7; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(objWholeData.getPaymentInformationDate());
		
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 6, 7));
		
		
		for (int i = 8; i <= 9; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Supplier");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 8,9));
		
		for (int i = 10; i < 11; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(objWholeData.getSupplierName());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 10, 11));
		
		for (int i = 12; i <= 13; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Status");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 12, 13));
		
		for (int i = 14; i <= 15; i++) {

			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			if (objWholeData.getRejectedBy() != null && !objWholeData.getRejectedBy().isEmpty()) 
			{
			cell.setCellValue("Rejected");
			}
			else if (objWholeData.getApprovedBy() != null && !objWholeData.getApprovedBy().isEmpty()) 
			{
			cell.setCellValue("Approved");
			}
			else
				cell.setCellValue("Pending");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 14, 15));
		}
		
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellValue("Due Date");
			cell.setCellStyle(subHeaderStyle);
			
			
			cell = row.createCell(count++);			
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Party Invoice No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Party Invoice Dt");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Currency");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Rate");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice TC Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice BC Amount");
			
//			cell = row.createCell(count++);
//			cell.setCellStyle(subHeaderStyle);
//			cell.setCellValue("Payable Amount");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pay TC Amount");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pay BC Amount");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, PaymentInformationBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<PaymentInformationBean> lpayInfoBean = objWholeData.getlDetaillist();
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
            int totalrCount ;
			for (int i = 0; i < lpayInfoBean.size(); i++) {
				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell( count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getDueDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getPartyInvoiceNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getPartyInvoiceDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getInvoiceNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getInvoiceDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getCurrency());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getExchangeRate());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getTcAmount());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getBcAmount());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getPendingAmount());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getPayTCAmount());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lpayInfoBean.get(i).getPayAmount());

				rCount = rCount + 1;
			}
			
			totalrCount = rCount +1;
			
			
			System.out.println("row total count is ++++++++++++++++++++++++++" +totalrCount);

				
				Row row1 = excelsheet.createRow((short) totalrCount);
				
					Cell cell = row1.createCell(6);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("Total TC Amount");
					excelsheet.addMergedRegion(new CellRangeAddress(totalrCount, totalrCount, 6,7));
				
				     cell = row1.createCell(8);
				     cell.setCellStyle(my_style2);
				     cell.setCellValue(objWholeData.getsPayTCAmount());

					 cell = row1.createCell(9);
					 cell.setCellStyle(subHeaderStyle);
					 cell.setCellValue("Total BC Amount");
					 
					  excelsheet.addMergedRegion(new CellRangeAddress(totalrCount, totalrCount, 9,10));
				    cell = row1.createCell(11);
				   cell.setCellStyle(my_style2);
				   cell.setCellValue(objWholeData.getsPayAmount());

			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PayementInformation")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/PayementInformation.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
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
	public PaymentInformationBean getOutStanding(String supplierCode,String company) {

		return objPaymentInformationDAO.getOutStanding(supplierCode,company);
	}

	@Override
	public void paymentExportExcel(PaymentInformationResultBean objPaymentInformationResultBean,PaymentInformationBean objPaymentInformationBean, String exportFilesPath,String filename) {
		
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
			XSSFSheet excelsheet = workbook.createSheet("PayementInformation");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			
			setLabelDetails1(excelsheet, workbook, subHeaderStyle,objPaymentInformationBean,objPaymentInformationResultBean );
			setExcelRows(excelsheet, workbook, objPaymentInformationResultBean, subHeaderStyle);
			String file = null;
			if (filename != null) {
				filename = filename;
			} else {
				filename = "PayementInformation";
			}
			writeExcel1(workbook, exportFilesPath, filename);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
		
	



private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
	Row row = excelsheet.createRow(0);
	excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
	Cell cell = row.createCell((short) 0);
	cell.setCellStyle(mainHeaderstyle);
	cell.setCellValue("Payment Information  Details");

}

private void setLabelDetails1(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, PaymentInformationBean reffbean,PaymentInformationResultBean resultbean) {
	int rowCount = 2;
	Row row = excelsheet.createRow(rowCount);
	
	PaymentInformationBean bean=resultbean.getBean();
	
	for (int i = 0; i <= 1; i++) {
		Cell cell = row.createCell(i);
		
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Company");
	}
	excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 0, 1));
	
for (int i = 2; i < 3; i++) {
		Cell cell = row.createCell(2);
		cell.setCellStyle(subHeaderStyle);

		cell.setCellValue(bean.getCompanyName());
	}
	//excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 2, 3));
	
	

for (int i = 4; i <= 5; i++) {

	Cell cell = row.createCell(i);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Supplier");
}
excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 4, 5));

for (int i = 6; i < 7; i++) {

	Cell cell = row.createCell(6);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue(bean.getSupplierName());

}
excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 6, 7));

}

private void setExcelSubHeader1(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
	try {
		int count = 0;
		Row row = excelsheet.createRow((short) 4);
		row.setHeight((short) 700);
		subHeaderStyle.setWrapText(true);

		Cell cell = row.createCell(count++);
		cell.setCellValue("Due Date");
		cell.setCellStyle(subHeaderStyle);
		
		
		cell = row.createCell(count++);			
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Party Invoice No");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Party Invoice Dt");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Invoice No");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Invoice Date");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Currency");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Ex-Rate");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Invoice TC Amount");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Invoice BC Amount");
		
	
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Pay TC Amount");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Pay BC Amount");
		

	} catch (Exception e) {
		e.printStackTrace();
	}
}


private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, PaymentInformationResultBean objPaymentInformationBean, XSSFCellStyle subHeaderStyle) {
	
	List<PaymentInformationBean> lpayInfoBean = objPaymentInformationBean.getlPaymentInformationList();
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
        int totalrCount ;
        double tcAmount=0;
        double bcAmount=0;
        BigDecimal roundedWithScale;
        double tcAmountdummy=0;
        double totalBCAmount=0;
        
      double totalTcAmount=0;
        
		for (int i = 0; i < lpayInfoBean.size(); i++) {
			
		
			
			Row row = excelsheet.createRow((short) rCount);
			int count = 0;
			
			Cell cell = row.createCell( count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getDueDate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getPartyInvoiceNo());
			//cell.setCellValue(Integer.parseInt(lpayInfoBean.get(i).getPartyInvoiceNo()));
	
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getPartyInvoiceDate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getInvoiceNo());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getInvoiceDate());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getCurrency());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getExchangeRate());
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getTcAmount());
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getBcAmount());
			
			if(lpayInfoBean.get(i).getPendingAmount().equals(lpayInfoBean.get(i).getBcAmount())) {
				 tcAmountdummy =lpayInfoBean.get(i).getTcAmount();
			 }
			 else{
				 tcAmountdummy=lpayInfoBean.get(i).getPendingAmount()* lpayInfoBean.get(i).getExchangeRate(); 
				 tcAmountdummy=CommonUtil.roundOffValue(tcAmountdummy,3).doubleValue();

			 }
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
	
			cell.setCellValue(tcAmountdummy);
				
			cell = row.createCell(count++);	
			cell.setCellStyle(my_style2);
			cell.setCellValue(lpayInfoBean.get(i).getPendingAmount());
			
			
			
			rCount = rCount + 1; 
		
		   
	        totalTcAmount +=tcAmountdummy;
	    
			bcAmount+=lpayInfoBean.get(i).getPendingAmount().doubleValue();
			
			
			
			
		}
		
		totalrCount = rCount +1;
		totalBCAmount = CommonUtil.roundOffValue(bcAmount,3).doubleValue(); 
		
		System.out.println("row total count is ++++++++++++++++++++++++++" +totalrCount);

			
			Row row1 = excelsheet.createRow((short) totalrCount);
			
				Cell cell = row1.createCell(6);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Total Payable TC Amount");
				//excelsheet.addMergedRegion(new CellRangeAddress(totalrCount, totalrCount, 5,6));
			
		   cell = row1.createCell(7);
			     cell.setCellStyle(my_style2);
			     cell.setCellValue(totalTcAmount);
			     
			     
			     
				 cell = row1.createCell(8);
				 cell.setCellStyle(subHeaderStyle);
				 cell.setCellValue("Total Payable BC Amount");
				 
			//excelsheet.addMergedRegion(new CellRangeAddress(totalrCount, totalrCount, 8,9));
			    cell = row1.createCell(9);
			   cell.setCellStyle(my_style2);
			   cell.setCellValue(totalBCAmount);

		
		

	} catch (Exception e) {
		e.printStackTrace();
	}
}


private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
	String fileName = null;
	if (!filePathName.equals("PayementInformation")) {
		fileName = filePath + "/" + filePathName + ".xlsx";
	} else {
		fileName = filePath + "/PayementInformation.xlsx";
	}

	System.out.println("file name");
	System.out.println(fileName);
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
public PaymentInformationBean bean(PaymentInformationBean objPaymentInformationBean) {
	// TODO Auto-generated method stub
	return objPaymentInformationDAO.bean(objPaymentInformationBean);
}

@Override
public List<PaymentInformationBean> showPendingPORs(PaymentInformationBean objPaymentInformationBean) {
	// TODO Auto-generated method stub
	return objPaymentInformationDAO.showPendingPORs(objPaymentInformationBean);
}


}
