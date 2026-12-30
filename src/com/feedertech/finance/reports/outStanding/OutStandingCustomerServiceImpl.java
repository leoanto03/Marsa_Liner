package com.feedertech.finance.reports.outStanding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseDao;

@Service
public class OutStandingCustomerServiceImpl implements OutStandingCustomerService {

	@Autowired
	private OutStandingCustomerDAO objSoaCustomerDAO;

	@Autowired
	ReceivableAgewiseDao objReceivableAgewiseDao;

	@Override
	public List<Object> getSoaCustomerList() {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getSoaCustomerList();
	}

	@Override
	public List<OutStandingCustomerDTO> getCustomerDetail(OutStandingCustomerDTO objSoaCustomerDTO) {
		return objSoaCustomerDAO.getCustomerDetail(objSoaCustomerDTO);
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		return objSoaCustomerDAO.getCompanyList();
	}

	@Override
	public List<OutStandingCustomerBean> getSOACustomerReport(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerReport(objSOACustomerBean);
	}

	@Override
	public List<OutStandingCustomerBean> getSOACustomerDtlReport(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerDtlReport(objSOACustomerBean);
	}

	//Export Excel
	@Override
	public boolean exportSOACustomerReport(String sFilePath, OutStandingCustomerBean objSOACustomerBean) {

		List<OutStandingCustomerBean> lSOAList = objSoaCustomerDAO.getSOACustomerExcelReport(objSOACustomerBean);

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
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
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
			HSSFSheet excelSheet = workbook.createSheet("SOA Customer");

			// set main header
			if("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()))
				setExcelMainHeader1(excelSheet, my_style);
			else
				setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1,objSOACustomerBean);

			// set Data
			setExcelRows(excelSheet, lSOAList, my_style1, my_style2, my_style3,objSOACustomerBean);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 4));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Oustanding Customer Report");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 4));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Oustanding Customer Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1,OutStandingCustomerBean objSOACustomerBean) {
		try {


			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");
			System.out.println("NO 3 condition");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");
			
			if("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())){
				
				
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Balance");
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Payment Center");
				
		
				
			}else{
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Balance");
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Payment Center");
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<OutStandingCustomerBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,OutStandingCustomerBean sOACustomerBean) {
		int record = 3, sno = 1;
		int lastRow = 0;
		double dTotalBalance =0.0;
		try {

			for (OutStandingCustomerBean objSOACustomerBean : lSOAList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 14; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				
					
					
					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(objSOACustomerBean.getBalanceAmount());
	
					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style3);
					cell4.setCellValue(objSOACustomerBean.getPaymentCenterName());
					
				
					
				}else{
					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(objSOACustomerBean.getBalanceAmount());
	
					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style3);
					cell4.setCellValue(objSOACustomerBean.getPaymentCenterName());
					
		
				}
				
				dTotalBalance += objSOACustomerBean.getBalanceAmount();

				if (objSOACustomerBean.getlDetailList().size() > 0) {
					for (OutStandingCustomerBean objSOACustomerDtlBean : objSOACustomerBean.getlDetailList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						Cell cellsg0 = rowsg.createCell(0);
						cellsg0.setCellStyle(my_style2);
						cellsg0.setCellValue(sno++);

						rowsg.createCell(1).setCellStyle(my_style2);
						rowsg.createCell(2).setCellStyle(my_style2);
						
						if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
							Cell cell3 = row.createCell(3);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(objSOACustomerBean.getBalanceAmount());
			
							Cell cell4 = row.createCell(4);
							cell4.setCellStyle(my_style3);
							cell4.setCellValue(objSOACustomerBean.getPaymentCenterName());
						}else{
							Cell cell3 = row.createCell(3);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(objSOACustomerBean.getBalanceAmount());
			
							Cell cell4 = row.createCell(4);
							cell4.setCellStyle(my_style3);
							cell4.setCellValue(objSOACustomerBean.getPaymentCenterName());
						}
						lastRow = record;

						// excelSheet.setRowGroupCollapsed(firstSgRow, true);
					}

				}
				if (lSOAList.size() != sno) {
					lastRow = record;
					// excelSheet.setRowGroupCollapsed(firstRow, true);
				}

			}

			// Create total row
			Row rowTotal = excelSheet.createRow((short) record++);
			rowTotal.setHeight((short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			
			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				
				Cell cellah2 = rowTotal.createCell(2);
				cellah2.setCellStyle(my_style1);
				cellah2.setCellValue("Total");
	
				Cell cellah3 = rowTotal.createCell(3);
				cellah3.setCellStyle(my_style1);
				cellah3.setCellValue(dTotalBalance);
				
				rowTotal.createCell(4).setCellStyle(my_style1);
				
				
			}else{
				
				Cell cellah2 = rowTotal.createCell(2);
				cellah2.setCellStyle(my_style1);
				cellah2.setCellValue("Total");
	
				Cell cellah3 = rowTotal.createCell(3);
				cellah3.setCellStyle(my_style1);
				cellah3.setCellValue(dTotalBalance);
				
				rowTotal.createCell(4).setCellStyle(my_style1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/OutStandingReport.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/OutStandingReport.xls";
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
	public List<OutStandingCustomerBean> getSOAConsolidatedReport(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReport(objSOACustomerBean);
	}

	@Override
	public List<OutStandingCustomerBean> getSOAConsolidatedReportIws(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportIws(objSOACustomerBean);
	}

	@Override
	public List<OutStandingCustomerBean> getSOAConsolidatedReportPaymentCentreIws(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentreIws(objSOACustomerBean);
	}
	
	//Export Consolidated Excel if company wise
	@Override
	public boolean exportSOAconsolidatedReport(String sFilePath, OutStandingCustomerBean objSOACustomerBean) {

		List<OutStandingCustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReport(objSOACustomerBean);
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();
		
		if(objSOACustomerBean.getToDate().trim() !="" && objSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());			
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
		
		if(objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");
		
		objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayer(objReceivableAgewiseBean);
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
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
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
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style4.setFont(font1);

			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("SOA Customer");

			HSSFSheet excelSheet1 = workbook.createSheet("Age wise");
			
			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			if("true".equalsIgnoreCase(objSOACustomerBean.getIsInvoiceAmount())){
				
				if("C0003".equals(objSOACustomerBean.getCompanyCode()))
				{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");
					System.out.println("first*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				else{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");
					System.out.println("second*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				
				// set header
					setExcelConsolidatedHeader(excelSheet, my_style1,objSOACustomerBean);

				// set excel agewise header
				setAgewiseExcelHeader(excelSheet1, my_style1);

				// set Data
				setExcelConsolidatedRows(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);

				setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

				for (int i = 0; i < 14; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 14; i++) {
					excelSheet1.autoSizeColumn(i);
				}
			}else{
				
				if("C0003".equals(objSOACustomerBean.getCompanyCode()))
				{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");
					System.out.println("third*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				else{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");
					System.out.println("fourth*************" +objSOACustomerBean.getCompanyCode());
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				
				// set header
				setExcelConsolidatedHeaderWithoutInvAmt(excelSheet, my_style1,objSOACustomerBean);

				// set excel agewise header
				setAgewiseExcelHeader(excelSheet1, my_style1);

				// set Data
				setExcelConsolidatedRowsWithoutInvAmt(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);

				setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

				for (int i = 0; i < 13; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 14; i++) {
					excelSheet1.autoSizeColumn(i);
				}
			
			}
			

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Outstanding Customer Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1,OutStandingCustomerBean objSOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/
			
			System.out.println("No 2 with invoice condition");		

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Payer Type");			

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Company Type");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Code");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Payer Name");
			
			if("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())){
				Cell cell17 = row.createCell(4);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Customer Code");
				
				Cell cell18 = row.createCell(5);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Customer Name");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Invoice Amt(USD))");

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(10);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(11);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(12);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(13);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(14);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(15);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(16);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(17);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(18);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}else{
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Invoice Amt(USD))");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedHeaderWithoutInvAmt(HSSFSheet excelSheet, HSSFCellStyle my_style1,OutStandingCustomerBean sOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);
		System.out.println(" Condition 3 without invoice amt");
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Payer Type");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Company Type");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Code");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Payer Name");

			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				Cell cell17 = row.createCell(4);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Customer Code");
				
				Cell cell18 = row.createCell(5);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Customer Name");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(16);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}else{
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(13);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(14);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(15);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRows(HSSFWorkbook workbook, HSSFSheet excelSheet, List<OutStandingCustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,OutStandingCustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (OutStandingCustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
				
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer.equals("P"))
				{
					cellsg0.setCellValue("Prior Loading");	
				}
			
				else if (payer.equals("D"))
				{
					cellsg0.setCellValue("Deposit Cheque");	
					
				}
				else if (payer.equals("C"))
				{
					cellsg0.setCellValue("Credit");	
				}
				//cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getCustomerCode());
					
					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getCustomerName());
					
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					Cell cellsg6 = rowsg.createCell(8);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(9);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(10);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(11);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(13);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(14);
						cellsg12.setCellStyle(cellDateStyle);
						cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg12 = rowsg.createCell(14);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}


					Cell cellsg13 = rowsg.createCell(15);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(16);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(17);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(18);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}else{
					
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(12);
						cellsg12.setCellStyle(cellDateStyle);
						cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg12 = rowsg.createCell(12);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}


					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(16);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}
			
			// code added for total row
			
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);*/

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			
			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				
				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				
				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue(dTotalUsd);
				
				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				
				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				
				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				
				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				
				Cell cell18 = row.createCell(18);
				cell18.setCellStyle(my_style1);
				
			}else{
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				
				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(dTotalUsd);
				
				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				
				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				
				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				
				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				
				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRowsWithoutInvAmt(HSSFWorkbook workbook, HSSFSheet excelSheet, List<OutStandingCustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,OutStandingCustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (OutStandingCustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
								
			    Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);	
				String payer = checkNullValue(objSOACustomerBean.getPayerType());
				System.out.println("payer  null chcek" );
				System.out.println(payer );
		
				if (payer.equals("P"))
				{
					cellsg0.setCellValue("Prior Loading");	
				}
			
				else if (payer.equals("D"))
				{
					cellsg0.setCellValue("Deposit Cheque");	
					
				}
				else if (payer.equals("C"))
				{
					cellsg0.setCellValue("Credit");	
				}
				
				System.out.println("Comp Type" + objSOACustomerBean.getCompanytype()) ;
				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));
			
				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));
				
				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
					Cell cellsg16 = rowsg.createCell(4);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getCustomerCode());
					
					Cell cellsg17 = rowsg.createCell(5);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getCustomerName());
					
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
					Cell cellsg6 = rowsg.createCell(8);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(9);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(10);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(11);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg11 = rowsg.createCell(13);
						cellsg11.setCellStyle(cellDateStyle);
						cellsg11.setCellValue(saildate);
					} else {
						Cell cellsg11 = rowsg.createCell(13);
						cellsg11.setCellStyle(my_style3);
						cellsg11.setCellValue("");
					}

					Cell cellsg12 = rowsg.createCell(14);
					cellsg12.setCellStyle(my_style3);
					cellsg12.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(15);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(16);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg15 = rowsg.createCell(17);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}else{
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg11 = rowsg.createCell(11);
						cellsg11.setCellStyle(cellDateStyle);
						cellsg11.setCellValue(saildate);
					} else {
						Cell cellsg11 = rowsg.createCell(11);
						cellsg11.setCellStyle(my_style3);
						cellsg11.setCellValue("");
					}

					Cell cellsg12 = rowsg.createCell(12);
					cellsg12.setCellStyle(my_style3);
					cellsg12.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}
			
			// code added for total row
			
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);*/

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);

			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				
				Cell cell20 = row.createCell(8);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue(dTotalUsd);
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				
				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
			}else{
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(dTotalUsd);
				
				Cell cell20 = row.createCell(8);
				cell20.setCellStyle(my_style1);
			}

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			
			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			
			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			
			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style1);
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setAgewiseExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/
			
			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Balance Amount");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 30 days");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("30 - 45 days");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("45 - 60 days");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("60 - 99 days");
			
			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("100+ days");

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Country");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelAgewiseRows(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");
			 
            System.out.println(df1.format(1234567));
			
			for (ReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerCode();

				/*Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);*/

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getCustomerCode());
				
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(sCustomer));

				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				
				/*DecimalFormat df2 = new DecimalFormat( "#,###,###,##0.00" );
				double dd = 100.2397;
				double dd2dec = new Double(df1.format(objReceivableAgewiseBean.getDays30to45()));*/
				
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objReceivableAgewiseBean.getLocation());

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue(sno++);*/

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 =row.createCell(1);
			cell10.setCellStyle(my_style1);
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);
			
			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays100Above);
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style4);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SelectivityBean> getPaymentCentreList() {
		return objSoaCustomerDAO.getPaymentCentreList();
	}

	@Override
	public List<OutStandingCustomerBean> getSOAConsolidatedReportPaymentCentre(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(objSOACustomerBean);
	}

	//Export Consolidated Excel if payment center
	@Override
	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, OutStandingCustomerBean objSOACustomerBean) {

		List<OutStandingCustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(objSOACustomerBean);
		
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();
		
		if(objSOACustomerBean.getToDate() !="" && objSOACustomerBean.getToDate() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());			
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
		
		if(objSOACustomerBean.getFromDate() != null && objSOACustomerBean.getFromDate() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");
						
		objReceivableAgewiseBean.setPaymentCenter(objSOACustomerBean.getPaymentCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayer(objReceivableAgewiseBean);
		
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
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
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
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style4.setFont(font1);

			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("SOA Customer");

			HSSFSheet excelSheet1 = workbook.createSheet("Age wise");

			if("C0003".equals(objSOACustomerBean.getCompanyCode()))
			{
				Row row = excelSheet.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style1);
				cell.setCellValue("Marsa Liner Shipping LLC");
				System.out.println("fifth*************");
				excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 13));
			}
			else{
				Row row = excelSheet.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style1);
				cell.setCellValue("Marsa Liner Shipping LLC");
				System.out.println("sexth*************");
				excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 14));
			}
			
			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			// set header
			setExcelConsolidatedHeader(excelSheet, my_style1,objSOACustomerBean);
			
			//set excel agewise header
			setAgewiseExcelHeader(excelSheet1, my_style1);

			// set Data
			setExcelConsolidatedRows(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);
			
			setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

			for (int i = 0; i < 13; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 13; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	@Override
	public boolean bulkMail(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.bulkMail(objSOACustomerBean,request,response);
	}
	
	@Override
	public boolean bulkMail2(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.bulkMail2(objSOACustomerBean,request,response);
	}

	@Override
	public boolean sendSOA(OutStandingCustomerBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.sendSOA(objSOACustomerBean,request,response);
	}
	
	@Override
	public List<OutStandingCustomerBean> exportreceivable(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.exportreceivable(objSOACustomerBean);
	}

	@Override
	public List<OutStandingCustomerBean> exportreceivablesheet2(OutStandingCustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.exportreceivablesheet2(objSOACustomerBean);
	}

	@Override
	public boolean exportreceivableReport(String sFilePath, OutStandingCustomerBean objSOACustomerBean) {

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
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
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
			HSSFSheet excelSheet = workbook.createSheet("List of open items");
			
			HSSFSheet excelSheet1 = workbook.createSheet("Debtors List");
			
			// set main header

			setExcelMainHeaderRecEx(excelSheet, my_style);
			
			setExcelMainHeaderRecExSheet2(excelSheet1, my_style);
			
			// set header
			setExcelHeaderRecEx(excelSheet, my_style1,my_style2,objSOACustomerBean);
			
			setExcelHeaderRecExSheet2(excelSheet1,my_style1, my_style2,objSOACustomerBean);

						
            // set Data
			setExcelRowsRecEx(excelSheet, my_style1, my_style2, my_style3,objSOACustomerBean);
			
			setExcelRowsRecExSheet2(excelSheet1,my_style1, my_style2, my_style3,objSOACustomerBean);


			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 8; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			// export excell
			String sFileUrl = writeExcelRec(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	
	}
	public void setExcelMainHeaderRecEx(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 6));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Receivable-SOA");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderRecExSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style) {
		Row row = excelSheet1.createRow((short) 0);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Receivable-SOA");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelRowsRecEx(HSSFSheet excelSheet, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,OutStandingCustomerBean sOACustomerBean) {
		int record = 5, sno = 1;
		try {
			List<OutStandingCustomerBean> lSOAList = objSoaCustomerDAO.exportreceivable(sOACustomerBean);

for (OutStandingCustomerBean objSOACustomerBean : lSOAList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}

//				Cell cell0 = row.createCell(0);
//				cell0.setCellStyle(my_style2);
//				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objSOACustomerBean.getSellersId()));
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objSOACustomerBean.getDebtorsId()));
				
			
			    Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objSOACustomerBean.getInvoiceNo()));
					
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objSOACustomerBean.getInvoiceDt()));
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objSOACustomerBean.getDuedate()));
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objSOACustomerBean.getCurrency()));
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objSOACustomerBean.getTransactionAmount());
					

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderRecEx(HSSFSheet excelSheet, HSSFCellStyle my_style1,HSSFCellStyle my_style2,OutStandingCustomerBean objSOACustomerBean) {
		try {
			
String sToDate="";
			
			if(objSOACustomerBean.getToDate() !=null && objSOACustomerBean.getToDate() != ""){
				sToDate=objSOACustomerBean.getToDate();
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				sToDate = sdf.format(new Date());
			}
			Row row1st = excelSheet.createRow((short) 2); // Row 3//
			row1st.setHeight((short) 350);
			Cell cell1st = row1st.createCell((short) 0);
			cell1st.setCellStyle(my_style2);
			cell1st.setCellValue("Seller");
			
			Cell cell1st1 = row1st.createCell((short) 1);
			cell1st1.setCellStyle(my_style2);
			cell1st1.setCellValue("MARSALINER");
			
			Cell cell1st2 = row1st.createCell((short) 5);
			cell1st2.setCellStyle(my_style2);
			cell1st2.setCellValue("Name");
			
			Cell cell1st12 = row1st.createCell((short) 6);
			cell1st12.setCellStyle(my_style2);
			cell1st12.setCellValue("MARSALINER");
			
			
			Row row2nd = excelSheet.createRow((short) 3); // Row 3//
			row2nd.setHeight((short) 350);
            Cell cell2nd = row2nd.createCell((short) 0);
			cell2nd.setCellStyle(my_style2);
			cell2nd.setCellValue("Date");
			
			Cell cell2nd1 = row2nd.createCell((short) 1);
			cell2nd1.setCellStyle(my_style2);
			cell2nd1.setCellValue(sToDate);
			
			 Cell cell2nd3 = row2nd.createCell((short) 5);
			 cell2nd3.setCellStyle(my_style2);
			 cell2nd3.setCellValue("Date");
				
				Cell cell2nd13 = row2nd.createCell((short) 6);
				cell2nd13.setCellStyle(my_style2);
				cell2nd13.setCellValue(sToDate);

			Row row = excelSheet.createRow((short) 4);
			row.setHeight((short) 350);

//			Cell cell0 = row.createCell(0);
//			cell0.setCellStyle(my_style1);
//			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sellers Id-No.");
			

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Debtor's No.");
		
			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Invoice No.");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Invoice Date");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Due Date");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Currency");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Amount in Currency");

				

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderRecExSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style1, HSSFCellStyle my_style2,OutStandingCustomerBean objSOACustomerBean) {
		try {
			
String sToDate="";
			
			if(objSOACustomerBean.getToDate() !=null && objSOACustomerBean.getToDate() != ""){
				sToDate=objSOACustomerBean.getToDate();
			}else{
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				sToDate = sdf.format(new Date());
			}

			Row row1st = excelSheet1.createRow((short) 2); // Row 3//
			row1st.setHeight((short) 350);
			Cell cell1st = row1st.createCell((short) 0);
			cell1st.setCellStyle(my_style2);
			cell1st.setCellValue("Seller");
			
			Cell cell1st1= row1st.createCell((short) 1);
			cell1st1.setCellStyle(my_style2);
			cell1st1.setCellValue("MARSALINER");
			
			
			Cell cell1st2 = row1st.createCell((short) 6);
			cell1st2.setCellStyle(my_style2);
			cell1st2.setCellValue("Name");
			
			Cell cell1st12 = row1st.createCell((short) 7);
			cell1st12.setCellStyle(my_style2);
			cell1st12.setCellValue("MARSALINER");
			
			
			Row row2nd = excelSheet1.createRow((short) 3); // Row 3//
			row2nd.setHeight((short) 350);
            Cell cell2nd = row2nd.createCell((short) 0);
			cell2nd.setCellStyle(my_style2);
			cell2nd.setCellValue("Date");
			
	
			
			Cell cell2nd1 = row2nd.createCell((short) 1);
			cell2nd1.setCellStyle(my_style2);
			cell2nd1.setCellValue(sToDate);
			

			 Cell cell2nd3 = row2nd.createCell((short) 6);
			 cell2nd3.setCellStyle(my_style2);
			 cell2nd3.setCellValue("Date");
				
				Cell cell2nd13 = row2nd.createCell((short) 7);
				cell2nd13.setCellStyle(my_style2);
				cell2nd13.setCellValue(sToDate);

			Row row = excelSheet1.createRow((short) 4);
			row.setHeight((short) 350);
			

//			Cell cell0 = row.createCell(0);
//			cell0.setCellStyle(my_style1);
//			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Debtor's No.");
			

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Debtor Name");
		
				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Address");

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Country");

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("ZIP Code");

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Place");

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Required Limit");
				

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("Insurance Limit Granted");
				

				

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public void setExcelRowsRecExSheet2(HSSFSheet excelSheet1,HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,OutStandingCustomerBean sOACustomerBean) {
		int record = 5, sno = 1;
		
		try {
			List<OutStandingCustomerBean> lSOAListsheet2 = objSoaCustomerDAO.exportreceivablesheet2(sOACustomerBean);
			for (OutStandingCustomerBean objSOACustomerBean : lSOAListsheet2) {
				Row row = excelSheet1.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 8; i++) {
					excelSheet1.autoSizeColumn(i);
				}

//				Cell cell0 = row.createCell(0);
//				cell0.setCellStyle(my_style2);
//				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objSOACustomerBean.getDebtorsId()));
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objSOACustomerBean.getDebtorsName()));
				
			
			    Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objSOACustomerBean.getAddress()));
					
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objSOACustomerBean.getCountryname()));
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objSOACustomerBean.getZipcode()));
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objSOACustomerBean.getPlace()));
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objSOACustomerBean.getTransactionAmount());
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objSOACustomerBean.getZipcode()));
					

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcelRec(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/Receivables.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/Receivables.xls";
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
	
	
	/////////////////////////
	
	public void setAgewiseExcelHeaderAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/
			
			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");
			
			Cell cell25 = row.createCell(2);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("Payer Address");


			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Balance Amount");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 30 days");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("30 - 45 days");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("45 - 60 days");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("60 - 99 days");
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("100+ days");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Country");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setExcelConsolidatedHeaderAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1,OutStandingCustomerBean objSOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/
			
			System.out.println("No 2 with invoice condition");		

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Payer Type");			

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Company Type");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Code");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Payer Name");
			
			if("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())){
				Cell cell17 = row.createCell(4);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Customer Code");
				
				Cell cell18 = row.createCell(5);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Customer Name");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

				Cell cell55 = row.createCell(8);
				cell55.setCellStyle(my_style1);
				cell55.setCellValue("DUE DATE");
				
				
				Cell cell6 = row.createCell(9);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Invoice Amt(USD))");

				Cell cell7 = row.createCell(10);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(11);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(12);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(13);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(14);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(15);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(16);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(17);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(18);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(19);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}else{
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");
				
				Cell cell65 = row.createCell(6);
				cell65.setCellStyle(my_style1);
				cell65.setCellValue("DUE DATE");

				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Invoice Amt(USD))");

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(16);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedHeaderWithoutInvAmtAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1,OutStandingCustomerBean sOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);
		System.out.println(" Condition 3 without invoice amt");
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Payer Type");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Company Type");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Code");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Payer Name");

			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				Cell cell17 = row.createCell(4);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Customer Code");
				
				Cell cell18 = row.createCell(5);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Customer Name");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");
				
				Cell cell55 = row.createCell(8);
				cell55.setCellStyle(my_style1);
				cell55.setCellValue("DUE DATE");

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(10);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(11);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(12);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(13);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(14);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(15);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(16);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(17);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(18);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}else{
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");
				
				Cell celcre = row.createCell(6);
				celcre.setCellStyle(my_style1);
				celcre.setCellValue("DUE DATE");
				
				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("TOTAL(USD");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRowsAdrian(HSSFWorkbook workbook, HSSFSheet excelSheet, List<OutStandingCustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,OutStandingCustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (OutStandingCustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
				
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer.equals("P"))
				{
					cellsg0.setCellValue("Prior Loading");	
				}
			
				else if (payer.equals("D"))
				{
					cellsg0.setCellValue("Deposit Cheque");	
					
				}
				else if (payer.equals("C"))
				{
					cellsg0.setCellValue("Credit");	
				}
				//cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getCustomerCode());
					
					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getCustomerName());
					
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(8);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objSOACustomerBean.getDuedate());

					Cell cellsg6 = rowsg.createCell(9);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(10);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(11);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(12);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(13);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(14);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(15);
						cellsg12.setCellStyle(cellDateStyle);
						cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg12 = rowsg.createCell(15);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}


					Cell cellsg13 = rowsg.createCell(16);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(17);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(18);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(19);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}else{
					
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(6);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objSOACustomerBean.getDuedate());

					Cell cellsg6 = rowsg.createCell(7);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(8);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(9);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(10);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(11);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(12);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(13);
						cellsg12.setCellStyle(cellDateStyle);
						cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg12 = rowsg.createCell(13);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}


					Cell cellsg13 = rowsg.createCell(14);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(15);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(16);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(17);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}
			
			// code added for total row
			
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);*/

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			
			Cell cell36 = row.createCell(4);
			cell36.setCellStyle(my_style1);
			
			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				Cell cell4 = row.createCell(5);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				
				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				
				Cell cell68 = row.createCell(9);
				cell68.setCellStyle(my_style1);
				
				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue(dTotalUsd);
				
				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style1);

				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style1);

				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style1);

				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style1);
				
				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style1);
		
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				
				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				
				Cell cell18 = row.createCell(18);
				cell18.setCellStyle(my_style1);
				
			}else{
				Cell cell4 = row.createCell(5);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				
				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(dTotalUsd);
				
				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style1);
				
				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style1);
				
				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style1);

				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style1);

				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style1);

				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style1);
				
				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style1);
				
				Cell cell15 = row.createCell(16);
				cell15.setCellStyle(my_style1);
				
				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelAgewiseRowsAdrian(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");
			 
            System.out.println(df1.format(1234567));
			
			for (ReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerCode();

				/*Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);*/

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getCustomerCode());
				
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(sCustomer));
				
				Cell cell24 = row.createCell(2);
				cell24.setCellStyle(my_style2);
				cell24.setCellValue(objReceivableAgewiseBean.getAddress());

				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				
				/*DecimalFormat df2 = new DecimalFormat( "#,###,###,##0.00" );
				double dd = 100.2397;
				double dd2dec = new Double(df1.format(objReceivableAgewiseBean.getDays30to45()));*/
				
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();
				
				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objReceivableAgewiseBean.getLocation());

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue(sno++);*/

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 =row.createCell(1);
			cell10.setCellStyle(my_style1);
			
			Cell cell510 =row.createCell(2);
			cell510.setCellStyle(my_style1);
			
			Cell cell2 = row.createCell(3);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays100Above);
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style4);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRowsWithoutInvAmtAdrian(HSSFWorkbook workbook, HSSFSheet excelSheet, List<OutStandingCustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,OutStandingCustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (OutStandingCustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
								
			    Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);	
				String payer = checkNullValue(objSOACustomerBean.getPayerType());
				System.out.println("payer  null chcek" );
				System.out.println(payer );
		
				if (payer.equals("P"))
				{
					cellsg0.setCellValue("Prior Loading");	
				}
			
				else if (payer.equals("D"))
				{
					cellsg0.setCellValue("Deposit Cheque");	
					
				}
				else if (payer.equals("C"))
				{
					cellsg0.setCellValue("Credit");	
				}
				
				System.out.println("Comp Type" + objSOACustomerBean.getCompanytype()) ;
				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));
			
				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));
				
				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
					Cell cellsg16 = rowsg.createCell(4);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getCustomerCode());
					
					Cell cellsg17 = rowsg.createCell(5);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getCustomerName());
					
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(8);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objSOACustomerBean.getDuedate());
					
					Cell cellsg6 = rowsg.createCell(9);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(10);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(11);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(12);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(13);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg11 = rowsg.createCell(14);
						cellsg11.setCellStyle(cellDateStyle);
						cellsg11.setCellValue(saildate);
					} else {
						Cell cellsg11 = rowsg.createCell(14);
						cellsg11.setCellStyle(my_style3);
						cellsg11.setCellValue("");
					}

					Cell cellsg12 = rowsg.createCell(15);
					cellsg12.setCellStyle(my_style3);
					cellsg12.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(16);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(17);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg15 = rowsg.createCell(18);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}else{
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(6);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objSOACustomerBean.getDuedate());
					
					Cell cellsg6 = rowsg.createCell(7);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(8);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(9);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(10);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(11);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg11 = rowsg.createCell(12);
						cellsg11.setCellStyle(cellDateStyle);
						cellsg11.setCellValue(saildate);
					} else {
						Cell cellsg11 = rowsg.createCell(12);
						cellsg11.setCellStyle(my_style3);
						cellsg11.setCellValue("");
					}

					Cell cellsg12 = rowsg.createCell(13);
					cellsg12.setCellStyle(my_style3);
					cellsg12.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(14);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(15);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg15 = rowsg.createCell(16);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}
			
			// code added for total row
			
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);*/

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			

			Cell cell45 = row.createCell(6);
			cell45.setCellStyle(my_style1);

			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				
				Cell cell20 = row.createCell(9);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue(dTotalUsd);
				
				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style1);
				
				Cell cell17 = row.createCell(18);
				cell17.setCellStyle(my_style1);
			}else{
				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(dTotalUsd);
				
				Cell cell20 = row.createCell(9);
				cell20.setCellStyle(my_style1);
			}

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			
			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			
			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			
			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style1);
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	//Export Consolidated Excel if company wise
		@Override
		public boolean exportSOAconsolidatedReportAdrian(String sFilePath, OutStandingCustomerBean objSOACustomerBean) {

			List<OutStandingCustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportAdrian(objSOACustomerBean);
			ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();
			
			if(objSOACustomerBean.getToDate().trim() !="" && objSOACustomerBean.getToDate().trim() != null)
				objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());			
			else
				objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
			
			if(objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
				objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
			else
				objReceivableAgewiseBean.setFromDate("");
			
			objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
			objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
			objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
			List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayerAdrian(objReceivableAgewiseBean);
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
				font.setFontHeight((short) 200);
				font.setFontName("Arial");
				font.setColor(HSSFColor.YELLOW.index);
				font.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font.setFontHeightInPoints((short) 15);
				my_style.setFont(font);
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
				
				HSSFCellStyle my_style4 = workbook.createCellStyle();
				my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
				my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
				my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				my_style4.setFillForegroundColor(HSSFColor.YELLOW.index);
				my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
				my_style4.setFont(font1);

				CellStyle cellDateStyle = workbook.createCellStyle();
				CreationHelper createHelper = workbook.getCreationHelper();
				cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
				cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

				// Create a blank sheet
				HSSFSheet excelSheet = workbook.createSheet("SOA Customer");

				HSSFSheet excelSheet1 = workbook.createSheet("Age wise");
				
				// set main header
				// setExcelMainConsolidatedHeader(excelSheet, my_style);

				if("true".equalsIgnoreCase(objSOACustomerBean.getIsInvoiceAmount())){
					
					if("C0003".equals(objSOACustomerBean.getCompanyCode()))
					{
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("Marsa Liner Shipping LLC");
						System.out.println("first*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					}
					else{
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("Marsa Liner Shipping LLC");
						System.out.println("second*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					}
					
					// set header
						setExcelConsolidatedHeaderAdrian(excelSheet, my_style1,objSOACustomerBean);

					// set excel agewise header
					setAgewiseExcelHeaderAdrian(excelSheet1, my_style1);

					// set Data
					setExcelConsolidatedRowsAdrian(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);

					setExcelAgewiseRowsAdrian(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

					for (int i = 0; i < 14; i++) {
						excelSheet.autoSizeColumn(i);
					}

					for (int i = 0; i < 14; i++) {
						excelSheet1.autoSizeColumn(i);
					}
				}else{
					
					if("C0003".equals(objSOACustomerBean.getCompanyCode()))
					{
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("Marsa Liner Shipping LLC");
						System.out.println("third*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					}
					else{
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("Marsa Liner Shipping LLC");
						System.out.println("fourth*************" +objSOACustomerBean.getCompanyCode());
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					}
					
					// set header
					setExcelConsolidatedHeaderWithoutInvAmtAdrian(excelSheet, my_style1,objSOACustomerBean);

					// set excel agewise header
					setAgewiseExcelHeaderAdrian(excelSheet1, my_style1);

					// set Data
					setExcelConsolidatedRowsWithoutInvAmtAdrian(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);

					setExcelAgewiseRowsAdrian(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

					for (int i = 0; i < 13; i++) {
						excelSheet.autoSizeColumn(i);
					}

					for (int i = 0; i < 14; i++) {
						excelSheet1.autoSizeColumn(i);
					}
				
				}
				

				// export excell
				String sFileUrl = writeExcelAdrian(workbook, sFilePath);

			} catch (Exception e) {
				e.printStackTrace();
			} finally {

			}

			return true;
		}
		
		private String writeExcelAdrian(HSSFWorkbook myWorkBook, String path) {

			String sOutFile = path + "/Receivable_SOA.xls";

			File dirCreatory = new File(path);
			if (!dirCreatory.exists()) {
				dirCreatory.mkdir();
			}
			String url = "";

			FileOutputStream fileOut = null;
			System.out.println("filepath" + sOutFile);
			try {
				fileOut = new FileOutputStream(sOutFile);
				myWorkBook.write(fileOut);
				url = path + "/Receivable_SOA.xls";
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


}
