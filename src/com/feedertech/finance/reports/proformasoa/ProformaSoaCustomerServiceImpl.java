package com.feedertech.finance.reports.proformasoa;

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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.reports.receivable.SoaCustomerQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.finance.proformasoa.ProformaReceivableAgewiseBean;
import com.feedertech.reports.finance.proformasoa.ProformaReceivableAgewiseDao;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;

@Service
public class ProformaSoaCustomerServiceImpl implements ProformaSoaCustomerService {

	

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ExportLogService exportLogService;
	
	@Autowired
	private ProformaSoaCustomerDAO objSoaCustomerDAO;

	@Autowired
	ProformaReceivableAgewiseDao objReceivableAgewiseDao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<Object> getSoaCustomerList() {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getSoaCustomerList();
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		return objSoaCustomerDAO.getCompanyList();
	}

	@Override
	public List<ProformaSOACustomerBean> getSOACustomerReport(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerReport(objProformaSOACustomerBean);
	}

	@Override
	public List<ProformaSOACustomerBean> getSOACustomerReportProforma(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerReportProforma(objProformaSOACustomerBean);
	}
	
	@Override
	public List<ProformaSOACustomerBean> getSOACustomerDtlReport(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerDtlReport(objProformaSOACustomerBean);
	}

	//Export Excel
	@Override
	public boolean exportSOACustomerReport(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean) {

		List<ProformaSOACustomerBean> lSOAList = objSoaCustomerDAO.getSOACustomerExcelReport(objProformaSOACustomerBean);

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
			HSSFSheet excelSheet = workbook.createSheet("PROFORMA SOA");

			// set main header
			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer()))
				setExcelMainHeader1(excelSheet, my_style);
			else
				setExcelMainHeader(excelSheet, my_style);

		
			// set header
			setExcelHeader(excelSheet, my_style1,objProformaSOACustomerBean);

			// set Data
			setExcelRows(excelSheet, lSOAList, my_style1, my_style2, my_style3,objProformaSOACustomerBean);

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
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("PROFORMA SOA");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 16));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("PROFORMA SOA");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean objProformaSOACustomerBean) {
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
			
			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer())){
				Cell cell13 = row.createCell(3);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Customer Code");
				
				Cell cell14 = row.createCell(4);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Customer Name");
				
				Cell cell3 = row.createCell(5);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Transaction No");

				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction Dt");

				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Amt");

				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Received Amt");

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Balance Amt");

				Cell cell8 = row.createCell(10);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("Age in days");

				Cell cell9 = row.createCell(11);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Vessel");

				Cell cell10 = row.createCell(12);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("Voyage");

				Cell cell11 = row.createCell(13);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("Pol");

				Cell cell12 = row.createCell(14);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("pod");
				
				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Balance");
				
				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}else{
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Transaction No");

				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction Dt");

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Amt");

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Received Amt");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Balance Amt");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("Age in days");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Vessel");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("Voyage");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("Pol");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("pod");
				
				Cell cell15 = row.createCell(13);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Balance");
				
				Cell cell16 = row.createCell(14);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 3, sno = 1;
		int lastRow = 0;
		double dTotalBalance =0.0;
		try {

			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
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
				cell1.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(checkNullValue(objProformaSOACustomerBean.getCustomerCode()));
					
					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(checkNullValue(objProformaSOACustomerBean.getCustomerName()));
					
					row.createCell(5).setCellStyle(my_style2);
					row.createCell(6).setCellStyle(my_style2);
					row.createCell(7).setCellStyle(my_style2);
					row.createCell(8).setCellStyle(my_style2);
					row.createCell(9).setCellStyle(my_style2);
					row.createCell(10).setCellStyle(my_style2);
					row.createCell(11).setCellStyle(my_style2);
					row.createCell(12).setCellStyle(my_style2);
					row.createCell(13).setCellStyle(my_style2);
					row.createCell(14).setCellStyle(my_style2);
					Cell cell12 = row.createCell(15);
					cell12.setCellStyle(my_style3);
					cell12.setCellValue(objProformaSOACustomerBean.getBalanceAmount());
	
					Cell cell13 = row.createCell(16);
					cell13.setCellStyle(my_style3);
					cell13.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
				}else{
					row.createCell(3).setCellStyle(my_style2);
					row.createCell(4).setCellStyle(my_style2);
					row.createCell(5).setCellStyle(my_style2);
					row.createCell(6).setCellStyle(my_style2);
					row.createCell(7).setCellStyle(my_style2);
					row.createCell(8).setCellStyle(my_style2);
					row.createCell(9).setCellStyle(my_style2);
					row.createCell(10).setCellStyle(my_style2);
					row.createCell(11).setCellStyle(my_style2);
					row.createCell(12).setCellStyle(my_style2);
					
					Cell cell12 = row.createCell(13);
					cell12.setCellStyle(my_style3);
					cell12.setCellValue(objProformaSOACustomerBean.getBalanceAmount());
	
					Cell cell13 = row.createCell(14);
					cell13.setCellStyle(my_style3);
					cell13.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
				}
				
				dTotalBalance += objProformaSOACustomerBean.getBalanceAmount();

				if (objProformaSOACustomerBean.getlDetailList().size() > 0) {
					for (ProformaSOACustomerBean objSOACustomerDtlBean : objProformaSOACustomerBean.getlDetailList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						Cell cellsg0 = rowsg.createCell(0);
						cellsg0.setCellStyle(my_style2);
						cellsg0.setCellValue(sno++);

						rowsg.createCell(1).setCellStyle(my_style2);
						rowsg.createCell(2).setCellStyle(my_style2);
						
						if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
							rowsg.createCell(3).setCellStyle(my_style2);
							rowsg.createCell(4).setCellStyle(my_style2);
							
							Cell cellsg3 = rowsg.createCell(5);
							cellsg3.setCellStyle(my_style2);
							cellsg3.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionNo()));

							Cell cellsg4 = rowsg.createCell(6);
							cellsg4.setCellStyle(my_style2);
							cellsg4.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionDate()));

							Cell cellsg5 = rowsg.createCell(7);
							cellsg5.setCellStyle(my_style2);
							cellsg5.setCellValue(objSOACustomerDtlBean.getTransactionAmount());

							Cell cellsg6 = rowsg.createCell(8);
							cellsg6.setCellStyle(my_style2);
							cellsg6.setCellValue(objSOACustomerDtlBean.getReceivedAmount());

							Cell cellsg7 = rowsg.createCell(9);
							cellsg7.setCellStyle(my_style2);
							cellsg7.setCellValue(objSOACustomerDtlBean.getBalanceAmount());

							Cell cellsg8 = rowsg.createCell(10);
							cellsg8.setCellStyle(my_style3);
							cellsg8.setCellValue(objSOACustomerDtlBean.getAgeInDays());

							Cell cellsg9 = rowsg.createCell(11);
							cellsg9.setCellStyle(my_style3);
							cellsg9.setCellValue(objSOACustomerDtlBean.getVessel());

							Cell cellsg10 = rowsg.createCell(12);
							cellsg10.setCellStyle(my_style3);
							cellsg10.setCellValue(objSOACustomerDtlBean.getVoyage());

							Cell cellsg11 = rowsg.createCell(13);
							cellsg11.setCellStyle(my_style3);
							cellsg11.setCellValue(objSOACustomerDtlBean.getPol());

							Cell cellsg12 = rowsg.createCell(14);
							cellsg12.setCellStyle(my_style3);
							cellsg12.setCellValue(objSOACustomerDtlBean.getPod());
							
							rowsg.createCell(15).setCellStyle(my_style2);
							rowsg.createCell(16).setCellStyle(my_style2);
						}else{
							Cell cellsg3 = rowsg.createCell(3);
							cellsg3.setCellStyle(my_style2);
							cellsg3.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionNo()));

							Cell cellsg4 = rowsg.createCell(4);
							cellsg4.setCellStyle(my_style2);
							cellsg4.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionDate()));

							Cell cellsg5 = rowsg.createCell(5);
							cellsg5.setCellStyle(my_style2);
							cellsg5.setCellValue(objSOACustomerDtlBean.getTransactionAmount());

							Cell cellsg6 = rowsg.createCell(6);
							cellsg6.setCellStyle(my_style2);
							cellsg6.setCellValue(objSOACustomerDtlBean.getReceivedAmount());

							Cell cellsg7 = rowsg.createCell(7);
							cellsg7.setCellStyle(my_style2);
							cellsg7.setCellValue(objSOACustomerDtlBean.getBalanceAmount());

							Cell cellsg8 = rowsg.createCell(8);
							cellsg8.setCellStyle(my_style3);
							cellsg8.setCellValue(objSOACustomerDtlBean.getAgeInDays());

							Cell cellsg9 = rowsg.createCell(9);
							cellsg9.setCellStyle(my_style3);
							cellsg9.setCellValue(objSOACustomerDtlBean.getVessel());

							Cell cellsg10 = rowsg.createCell(10);
							cellsg10.setCellStyle(my_style3);
							cellsg10.setCellValue(objSOACustomerDtlBean.getVoyage());

							Cell cellsg11 = rowsg.createCell(11);
							cellsg11.setCellStyle(my_style3);
							cellsg11.setCellValue(objSOACustomerDtlBean.getPol());

							Cell cellsg12 = rowsg.createCell(12);
							cellsg12.setCellStyle(my_style3);
							cellsg12.setCellValue(objSOACustomerDtlBean.getPod());
							
							rowsg.createCell(13).setCellStyle(my_style2);
							rowsg.createCell(14).setCellStyle(my_style2);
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
			rowTotal.createCell(2).setCellStyle(my_style1);
			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
				rowTotal.createCell(3).setCellStyle(my_style1);
				rowTotal.createCell(4).setCellStyle(my_style1);
				rowTotal.createCell(5).setCellStyle(my_style1);
				rowTotal.createCell(6).setCellStyle(my_style1);
				rowTotal.createCell(7).setCellStyle(my_style1);
				rowTotal.createCell(8).setCellStyle(my_style1);
				rowTotal.createCell(9).setCellStyle(my_style1);
				rowTotal.createCell(10).setCellStyle(my_style1);
				rowTotal.createCell(11).setCellStyle(my_style1);
				rowTotal.createCell(12).setCellStyle(my_style1);
				rowTotal.createCell(13).setCellStyle(my_style1);
				Cell cellah1 = rowTotal.createCell(14);
				cellah1.setCellStyle(my_style1);
				cellah1.setCellValue("Total");
	
				Cell cellah13 = rowTotal.createCell(15);
				cellah13.setCellStyle(my_style1);
				cellah13.setCellValue(dTotalBalance);
				
				rowTotal.createCell(16).setCellStyle(my_style1);
			}else{
				rowTotal.createCell(3).setCellStyle(my_style1);
				rowTotal.createCell(4).setCellStyle(my_style1);
				rowTotal.createCell(5).setCellStyle(my_style1);
				rowTotal.createCell(6).setCellStyle(my_style1);
				rowTotal.createCell(7).setCellStyle(my_style1);
				rowTotal.createCell(8).setCellStyle(my_style1);
				rowTotal.createCell(9).setCellStyle(my_style1);
				rowTotal.createCell(10).setCellStyle(my_style1);
				rowTotal.createCell(11).setCellStyle(my_style1);
				Cell cellah1 = rowTotal.createCell(12);
				cellah1.setCellStyle(my_style1);
				cellah1.setCellValue("Total");
	
				Cell cellah13 = rowTotal.createCell(13);
				cellah13.setCellStyle(my_style1);
				cellah13.setCellValue(dTotalBalance);
				
				rowTotal.createCell(14).setCellStyle(my_style1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/ProformaSOA.xls";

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
			url = path + "/ProformaSOA.xls";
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
	public List<ProformaSOACustomerBean> getSOAConsolidatedReport(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReport(objProformaSOACustomerBean);
	}
	
	@Override
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportProforma(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportProforma(objProformaSOACustomerBean);
	}
	
	

	@Override
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportIws(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportIws(objProformaSOACustomerBean);
	}

	@Override
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportPaymentCentreIws(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentreIws(objProformaSOACustomerBean);
	}
	
	//Export Consolidated Excel if company wise
	@Override
	public boolean exportSOAconsolidatedReport(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean) {

		List<ProformaSOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReport(objProformaSOACustomerBean);
		ProformaReceivableAgewiseBean objReceivableAgewiseBean = new ProformaReceivableAgewiseBean();
		
		if(objProformaSOACustomerBean.getToDate().trim() !="" && objProformaSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objProformaSOACustomerBean.getToDate());			
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
		
		if(objProformaSOACustomerBean.getFromDate().trim() != null && objProformaSOACustomerBean.getFromDate().trim() != "")
			objReceivableAgewiseBean.setFromDate(objProformaSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");
		
		objReceivableAgewiseBean.setCompanyCode(objProformaSOACustomerBean.getCompanyCode());
		objReceivableAgewiseBean.setCustomerCode(objProformaSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objProformaSOACustomerBean.getPayerCode());
		
		if(objProformaSOACustomerBean.getExpFlag() == null)
			objProformaSOACustomerBean.setExpFlag("G");
		
		objReceivableAgewiseBean.setExpFlag(objProformaSOACustomerBean.getExpFlag());
			
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayer(objReceivableAgewiseBean);
		
		String Formcode = "F3594";
		String Exporttype=".xls";
		String ExportName="PROFORMASOA";
		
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
			HSSFSheet excelSheet = workbook.createSheet("PROFORMA SOA");

			HSSFSheet excelSheet1 = workbook.createSheet("Age wise");
			
			//HSSFSheet excelSheet2 = workbook.createSheet("GL-Balance");

			
			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsInvoiceAmount())){
				
				if("C0003".equals(objProformaSOACustomerBean.getCompanyCode()))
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
					cell.setCellValue("PROFORMA SOA - Marsa Liner Shipping LLC");
					System.out.println("second*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				
				// set header
					setExcelConsolidatedHeader(excelSheet, my_style1,objProformaSOACustomerBean);

				// set excel agewise header
				setAgewiseExcelHeader(excelSheet1, my_style1);
				
				//Added for Sedu Request
			//	setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);
				

				// set Data
				setExcelConsolidatedRows(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objProformaSOACustomerBean);

				setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);
				
				//setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

				for (int i = 0; i < 23; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 23; i++) {
					excelSheet1.autoSizeColumn(i);
				}
				
			//	for (int i = 0; i < 23; i++) {
			//		excelSheet2.autoSizeColumn(i);
			//	}
			}else{
				
				if("C0003".equals(objProformaSOACustomerBean.getCompanyCode()))
				{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("MARSALINER SHIPPING PTE LTD");
					System.out.println("third*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				else{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("PROFORMA SOA - Marsa Liner Shipping LLC");
					System.out.println("fourth*************" +objProformaSOACustomerBean.getCompanyCode());
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				
				// set header
				setExcelConsolidatedHeaderWithoutInvAmt(excelSheet, my_style1,objProformaSOACustomerBean);

				// set excel agewise header
				setAgewiseExcelHeader(excelSheet1, my_style1);
				
				//Added for Sedu Request
				//setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);
				

				// set Data
				setExcelConsolidatedRowsWithoutInvAmt(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objProformaSOACustomerBean);

				setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

			//	setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

				for (int i = 0; i < 20; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 20; i++) {
					excelSheet1.autoSizeColumn(i);
				}
				
			//	for (int i = 0; i < 23; i++) {
			//		excelSheet2.autoSizeColumn(i);
			//	}
			
			}
			
			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				ProformaSOACustomerBean beanLog = new ProformaSOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3594","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}

	public void setExcelMainConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("PROFORMA SOA");
		cell.setCellStyle(my_style);
	}

	public void setExcelConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean objProformaSOACustomerBean) {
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
			
			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer())){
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
	
	public void setExcelConsolidatedHeaderWithREF_PC(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean objProformaSOACustomerBean) {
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
			
			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer())){
				Cell cell17 = row.createCell(4);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Customer Code");
				
				Cell cell18 = row.createCell(5);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Customer Name");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
				
				Cell cell411 = row.createCell(7);
				cell411.setCellStyle(my_style1);
				cell411.setCellValue("Reference No");
				
				Cell cell5 = row.createCell(8);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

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
				
				Cell cell477 = row.createCell(5);
				cell477.setCellStyle(my_style1);
				cell477.setCellValue("Reference No");
				
				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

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
	
	public void setExcelConsolidatedHeaderWithREFPCOTHERS(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean objProformaSOACustomerBean) {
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
			
			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer())){
				Cell cell17 = row.createCell(4);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Customer Code");
				
				Cell cell18 = row.createCell(5);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Customer Name");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");
//				
//				Cell cell411 = row.createCell(7);
//				cell411.setCellStyle(my_style1);
//				cell411.setCellValue("Reference No");
				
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
				
//				Cell cell477 = row.createCell(5);
//				cell477.setCellStyle(my_style1);
//				cell477.setCellValue("Reference No");
				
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


	public void setExcelConsolidatedHeaderWithoutInvAmt(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean ProformaSOACustomerBean) {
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

			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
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
	
	public void setExcelConsolidatedRows(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
				
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objProformaSOACustomerBean.getPayerType();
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
				//cellsg0.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objProformaSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objProformaSOACustomerBean.getCustomerCode());
					
					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objProformaSOACustomerBean.getCustomerName());
					
					if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
					}
					else{
						Cell cellsg4 = rowsg.createCell(6);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					Cell cellsg6 = rowsg.createCell(8);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(9);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(10);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(11);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(13);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(16);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(17);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(18);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
				}else{
					
					if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){

					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
					}
					else{
						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(16);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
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
			
			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				
				Cell cell61 = row.createCell(7);
				cell61.setCellStyle(my_style1);
				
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
	
	public void setExcelConsolidatedRowsWithoutInvAmt(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
								
			    Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);	
				String payer = checkNullValue(objProformaSOACustomerBean.getPayerType());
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
				
				System.out.println("Comp Type" + objProformaSOACustomerBean.getCompanytype()) ;
				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objProformaSOACustomerBean.getCompanytype()));
			
				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));
				
				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cellsg16 = rowsg.createCell(4);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getCustomerCode());
					
					Cell cellsg17 = rowsg.createCell(5);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objProformaSOACustomerBean.getCustomerName());
					
					
					if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){
                     Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
					}
					else{
						 Cell cellsg4 = rowsg.createCell(6);
							cellsg4.setCellStyle(my_style2);
							cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
					Cell cellsg6 = rowsg.createCell(8);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(9);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(10);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(11);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg12.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(15);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objProformaSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(16);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg15 = rowsg.createCell(17);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
				}else{
					
					if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){

					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
					}
					else{
						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
					
					
					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg12.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objProformaSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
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

			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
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
	
	
	public void setAgewiseHeaderGLbalanceSedu(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			
			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Net Amount");
			
			Cell cell34 = row.createCell(3);
			cell34.setCellStyle(my_style1);
			cell34.setCellValue("Freight Received in Advance");
			
			
			Cell cell35 = row.createCell(4);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("Gross Amount");
			
			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 30 days");

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("30 - 45 days");

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("45 - 60 days");

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("60 - 99 days");
			
			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("100+ days");

			Cell cell9 = row.createCell(10);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Country");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelAgewiseRows(HSSFSheet excelSheet, List<ProformaReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");
			 
            System.out.println(df1.format(1234567));
			
			for (ProformaReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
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
				cell3.setCellStyle(my_style3);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				
				/*DecimalFormat df2 = new DecimalFormat( "#,###,###,##0.00" );
				double dd = 100.2397;
				double dd2dec = new Double(df1.format(objReceivableAgewiseBean.getDays30to45()));*/
				
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style2);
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
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportPaymentCentre(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(objProformaSOACustomerBean);
	}
	
	@Override
	public List<ProformaSOACustomerBean> getSOAConsolidatedReportPaymentCentreProforma(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentreProforma(objProformaSOACustomerBean);
	}
	

	//Export Consolidated Excel if payment center
	@Override
	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean) {

		List<ProformaSOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(objProformaSOACustomerBean);
		
		ProformaReceivableAgewiseBean objReceivableAgewiseBean = new ProformaReceivableAgewiseBean();
		
		if(objProformaSOACustomerBean.getToDate() !="" && objProformaSOACustomerBean.getToDate() != null)
			objReceivableAgewiseBean.setToDate(objProformaSOACustomerBean.getToDate());			
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
		
		if(objProformaSOACustomerBean.getFromDate() != null && objProformaSOACustomerBean.getFromDate() != "")
			objReceivableAgewiseBean.setFromDate(objProformaSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");
						
		objReceivableAgewiseBean.setPaymentCenter(objProformaSOACustomerBean.getPaymentCode());
		objReceivableAgewiseBean.setCustomerCode(objProformaSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objProformaSOACustomerBean.getPayerCode());
		List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayer(objReceivableAgewiseBean);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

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
			HSSFSheet excelSheet = workbook.createSheet("PROFORMA SOA");

			HSSFSheet excelSheet1 = workbook.createSheet("Age wise");
			
			//HSSFSheet excelSheet2 = workbook.createSheet("GL-Balance");
			
			// set main header
						// setExcelMainConsolidatedHeader(excelSheet, my_style);

							
							if("C0003".equals(objProformaSOACustomerBean.getCompanyCode()))
							{
								Row row = excelSheet.createRow((short) 0);
								Cell cell = row.createCell((short) 0);
								cell.setCellStyle(my_style);
								cell.setCellValue("Marsa Liner Shipping LLC");
								System.out.println("first*************");
								excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
							}
							else{ 
								if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer())){
									if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){

								Row row = excelSheet.createRow((short) 0);
								Cell cell = row.createCell((short) 0);
								cell.setCellStyle(my_style);
								cell.setCellValue("PROFORMA SOA- Marsa Liner Shipping LLC");
								System.out.println("second*************");
								excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 18));
									}
									else{
										Row row = excelSheet.createRow((short) 0);
										Cell cell = row.createCell((short) 0);
										cell.setCellStyle(my_style);
										cell.setCellValue("PROFORMA SOA - Marsa Liner Shipping LLC");
										System.out.println("second*************");
										excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
									}
								}
								else{
									if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){

									Row row = excelSheet.createRow((short) 0);
									Cell cell = row.createCell((short) 0);
									cell.setCellStyle(my_style);
									cell.setCellValue("PROFORMA SOA - Marsa Liner Shipping LLC");
									System.out.println("second*************");
									excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 16));
									}
									else{
										Row row = excelSheet.createRow((short) 0);
										Cell cell = row.createCell((short) 0);
										cell.setCellStyle(my_style);
										cell.setCellValue("PROFORMA SOA - Marsa Liner Shipping LLC");
										System.out.println("second*************");
										excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
									}
								}
							}
							
							
							

			
			// set main header
			//setExcelMainConsolidatedHeader(excelSheet, my_style);

			// set header -Ref No included
		if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){
            setExcelConsolidatedHeaderWithREF_PC(excelSheet, my_style1,objProformaSOACustomerBean);
		}
		else{
			setExcelConsolidatedHeaderWithREFPCOTHERS(excelSheet, my_style1,objProformaSOACustomerBean);
		}
			
			//set excel agewise header
			setAgewiseExcelHeader(excelSheet1, my_style1);

			// set Data
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){

			setExcelConsolidatedRowsREFPCWISE(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objProformaSOACustomerBean);
			}
			else {
				setExcelConsolidatedRowsREFPCWISEOthers(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objProformaSOACustomerBean);

			}
			
			setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);
			
			
			//Added for Sedu Request
			//setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);
			
		//	setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);


			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			
		//	for (int i = 0; i < 20; i++) {
		//		excelSheet2.autoSizeColumn(i);
		//	}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelConsolidatedRowsREFPCWISE(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
				
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objProformaSOACustomerBean.getPayerType();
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
				//cellsg0.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objProformaSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objProformaSOACustomerBean.getCustomerCode());
					
					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objProformaSOACustomerBean.getCustomerName());
					
					if(objProformaSOACustomerBean.getReferenceNo().contains("GMIN") || objProformaSOACustomerBean.getReferenceNo().contains("GSIN"))
					{
						
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
					
					Cell cellsg41 = rowsg.createCell(7);
					cellsg41.setCellStyle(my_style2);
					cellsg41.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));

					
					}
					else{
						
						Cell cellsg4 = rowsg.createCell(6);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
						
						Cell cellsg41 = rowsg.createCell(7);
						cellsg41.setCellStyle(my_style2);
						cellsg41.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
					
					
					}
					
					
					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(8);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					Cell cellsg6 = rowsg.createCell(9);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(10);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(11);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(12);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(13);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(14);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(17);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(18);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(19);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
				}else{
					
					if(objProformaSOACustomerBean.getReferenceNo().contains("GMIN") || objProformaSOACustomerBean.getReferenceNo().contains("GSIN"))
					{
						
						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
						
						Cell cellsg331= rowsg.createCell(5);
						cellsg331.setCellStyle(my_style2);
						cellsg331.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
			

					
					}
					else{
						
						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
						
						Cell cellsg331= rowsg.createCell(5);
						cellsg331.setCellStyle(my_style2);
						cellsg331.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));
			
						
					
					
					}
					
					
				

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(6);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					Cell cellsg6 = rowsg.createCell(7);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(8);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(9);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(10);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(11);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(12);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(15);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(16);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(17);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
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
			
			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style1);
				
				
				Cell cell18 = row.createCell(8);
				cell18.setCellStyle(my_style1);
				
				
				
				Cell cell91 = row.createCell(9);
				cell91.setCellStyle(my_style1);
				
				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue(dTotalUsd);
			
				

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
				

				Cell cell171 = row.createCell(18);
				cell171.setCellStyle(my_style1);
				

				Cell cell175 = row.createCell(19);
				cell175.setCellStyle(my_style1);
				
				

				
			}else{
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				
				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
			
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				
				Cell cell61 = row.createCell(7);
				cell61.setCellStyle(my_style1);
				

				
				
				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(dTotalUsd);

				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style1);
				
				
				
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
				

				Cell cell161 = row.createCell(17);
				cell161.setCellStyle(my_style1);
				

			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public boolean bulkMail(ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.bulkMail(objProformaSOACustomerBean,request,response);
	}
	
	@Override
	public boolean bulkMail2(ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.bulkMail2(objProformaSOACustomerBean,request,response);
	}

	@Override
	public boolean sendSOA(ProformaSOACustomerBean objProformaSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.sendSOA(objProformaSOACustomerBean,request,response);
	}
	
	@Override
	public List<ProformaSOACustomerBean> exportreceivable(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.exportreceivable(objProformaSOACustomerBean);
	}

	@Override
	public List<ProformaSOACustomerBean> exportreceivablesheet2(ProformaSOACustomerBean objProformaSOACustomerBean) {
		return objSoaCustomerDAO.exportreceivablesheet2(objProformaSOACustomerBean);
	}

	@Override
	public boolean exportreceivableReport(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean) {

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
			setExcelHeaderRecEx(excelSheet, my_style1,my_style2,objProformaSOACustomerBean);
			
			setExcelHeaderRecExSheet2(excelSheet1,my_style1, my_style2,objProformaSOACustomerBean);

						
            // set Data
			setExcelRowsRecEx(excelSheet, my_style1, my_style2, my_style3,objProformaSOACustomerBean);
			
			setExcelRowsRecExSheet2(excelSheet1,my_style1, my_style2, my_style3,objProformaSOACustomerBean);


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
			HSSFCellStyle my_style3,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 5, sno = 1;
		try {
			List<ProformaSOACustomerBean> lSOAList = objSoaCustomerDAO.exportreceivable(ProformaSOACustomerBean);

for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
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
				cell1.setCellValue(checkNullValue(objProformaSOACustomerBean.getSellersId()));
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objProformaSOACustomerBean.getDebtorsId()));
				
			
			    Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objProformaSOACustomerBean.getInvoiceNo()));
					
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objProformaSOACustomerBean.getInvoiceDt()));
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objProformaSOACustomerBean.getDuedate()));
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objProformaSOACustomerBean.getCurrency()));
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelHeaderRecEx(HSSFSheet excelSheet, HSSFCellStyle my_style1,HSSFCellStyle my_style2,ProformaSOACustomerBean objProformaSOACustomerBean) {
		try {
			
String sToDate="";
			
			if(objProformaSOACustomerBean.getToDate() !=null && objProformaSOACustomerBean.getToDate() != ""){
				sToDate=objProformaSOACustomerBean.getToDate();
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
	
	public void setExcelHeaderRecExSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style1, HSSFCellStyle my_style2,ProformaSOACustomerBean objProformaSOACustomerBean) {
		try {
			
String sToDate="";
			
			if(objProformaSOACustomerBean.getToDate() !=null && objProformaSOACustomerBean.getToDate() != ""){
				sToDate=objProformaSOACustomerBean.getToDate();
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
			HSSFCellStyle my_style3,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 5, sno = 1;
		
		try {
			List<ProformaSOACustomerBean> lSOAListsheet2 = objSoaCustomerDAO.exportreceivablesheet2(ProformaSOACustomerBean);
			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAListsheet2) {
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
				cell1.setCellValue(checkNullValue(objProformaSOACustomerBean.getDebtorsId()));
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objProformaSOACustomerBean.getDebtorsName()));
				
			
			    Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objProformaSOACustomerBean.getAddress()));
					
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objProformaSOACustomerBean.getCountryname()));
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objProformaSOACustomerBean.getZipcode()));
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objProformaSOACustomerBean.getPlace()));
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objProformaSOACustomerBean.getZipcode()));
					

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
			
			Cell cell35 = row.createCell(4);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("Not Due");

			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("1 - 30 days");

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("31 - 60 days");

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("61 - 90 days");

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("91 - 120 days");
			
			
			
			Cell cell85 = row.createCell(9);
			cell85.setCellStyle(my_style1);
			cell85.setCellValue("121 - 150 days");

			
			Cell cell80 = row.createCell(10);
			cell80.setCellStyle(my_style1);
			cell80.setCellValue("151 - 180 days");

			Cell cell90 = row.createCell(11);
			cell90.setCellStyle(my_style1);
			cell90.setCellValue("Above 180 days");

            Cell cell9 = row.createCell(12);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Payment Center");
			
			Cell cell62 = row.createCell(13);
			cell62.setCellStyle(my_style1);
			cell62.setCellValue("Customer Code");
			
			Cell cel8l25 = row.createCell(14);
			cel8l25.setCellStyle(my_style1);
			cel8l25.setCellValue("Customer Short Name");

			
			Cell cell1670 = row.createCell(15);
			cell1670.setCellStyle(my_style1);
			cell1670.setCellValue("Payer Group");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setExcelConsolidatedHeaderAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean objProformaSOACustomerBean) {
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
			
			if("true".equalsIgnoreCase(objProformaSOACustomerBean.getIsCustomer())){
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
	
	public void setExcelConsolidatedHeaderWithoutInvAmtAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1,ProformaSOACustomerBean ProformaSOACustomerBean) {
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

			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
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

//				Cell cell8 = row.createCell(10);
//				cell8.setCellStyle(my_style1);
//				cell8.setCellValue("TC TOTAL");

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
				
				Cell cell166 = row.createCell(18);
				cell166.setCellStyle(my_style1);
				cell166.setCellValue("Payer Address");
				
				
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

//				Cell cell8 = row.createCell(8);
//				cell8.setCellStyle(my_style1);
//				cell8.setCellValue("TC TOTAL");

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
				
				
				Cell cell1626 = row.createCell(16);
				cell1626.setCellStyle(my_style1);
				cell1626.setCellValue("Payer Address");
				
				Cell cell1667 = row.createCell(17);
				cell1667.setCellStyle(my_style1);
				cell1667.setCellValue("Customer Code");
				
				Cell cell1669 = row.createCell(18);
				cell1669.setCellStyle(my_style1);
				cell1669.setCellValue("Customer Name");
				
				Cell cell1670 = row.createCell(19);
				cell1670.setCellStyle(my_style1);
				cell1670.setCellValue("Payer Group");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRowsAdrian(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
				
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objProformaSOACustomerBean.getPayerType();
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
				//cellsg0.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objProformaSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objProformaSOACustomerBean.getCustomerCode());
					
					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objProformaSOACustomerBean.getCustomerName());
					
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objProformaSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(8);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objProformaSOACustomerBean.getDuedate());

					Cell cellsg6 = rowsg.createCell(9);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(10);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(11);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(12);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(13);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(14);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(17);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(18);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(19);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
					
					Cell cellrsg16 = rowsg.createCell(20);
					cellrsg16.setCellStyle(my_style3);
					cellrsg16.setCellValue(objProformaSOACustomerBean.getAddress());
				}else{
					
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objProformaSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(6);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objProformaSOACustomerBean.getDuedate());

					Cell cellsg6 = rowsg.createCell(7);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
					
					Cell cellsg7 = rowsg.createCell(8);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
					
					Cell cellsg8 = rowsg.createCell(9);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg9 = rowsg.createCell(10);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(11);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(12);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(15);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(16);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(17);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
					
					Cell cellsg166 = rowsg.createCell(18);
					cellsg166.setCellStyle(my_style3);
					cellsg166.setCellValue(objProformaSOACustomerBean.getAddress());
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
			
			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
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
				
				Cell cell184 = row.createCell(19);
				cell184.setCellStyle(my_style1);
				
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
				
				Cell cell163 = row.createCell(18);
				cell163.setCellStyle(my_style1);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelAgewiseRowsAdrian(HSSFSheet excelSheet, List<ProformaReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays1to30 = 0.0, dDays31to60 = 0.0, dDays61to90 = 0.0,dDays91to120 = 0.0,dDays121to150 = 0.0, 
				dDays151to180 = 0.0,dDays180Above = 0.0, dTotalBalance = 0.0,
		dTotalNotDue =0.00;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");
			 
            System.out.println(df1.format(1234567));
			
			for (ProformaReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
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

				
				String payerGroup = "";
				String payerCode = "";
				if(objReceivableAgewiseBean.getPayerCode() != null){
					payerCode =  jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Code, new Object[] {objReceivableAgewiseBean.getPayerCode()},String.class);
					 payerGroup =  jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Group, new Object[] {payerCode,objReceivableAgewiseBean.getPayerCode()},String.class);
				}
				
				
				
				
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
				
				
				Cell cell53 = row.createCell(4);
				cell53.setCellStyle(my_style2);
				cell53.setCellValue(objReceivableAgewiseBean.getNotdue());
				dTotalNotDue = dTotalNotDue + objReceivableAgewiseBean.getNotdue();
				
				
				Cell cell45 = row.createCell(5);
				cell45.setCellStyle(my_style2);
				cell45.setCellValue(objReceivableAgewiseBean.getDays1to30());
				dDays1to30 = dDays1to30 + objReceivableAgewiseBean.getDays1to30();

				
				
				/*DecimalFormat df2 = new DecimalFormat( "#,###,###,##0.00" );
				double dd = 100.2397;
				double dd2dec = new Double(df1.format(objReceivableAgewiseBean.getDays30to45()));*/
				
				
				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(objReceivableAgewiseBean.getDays31to60());
				dDays31to60 = dDays31to60 + objReceivableAgewiseBean.getDays31to60();

				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(objReceivableAgewiseBean.getDays61to90());
				dDays61to90 = dDays61to90 + objReceivableAgewiseBean.getDays61to90();

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objReceivableAgewiseBean.getDays91to120());
				dDays91to120 = dDays91to120 + objReceivableAgewiseBean.getDays91to120();
				
				Cell cell75 = row.createCell(9);
				cell75.setCellStyle(my_style2);
				cell75.setCellValue(objReceivableAgewiseBean.getDays121to150());
				dDays121to150 = dDays121to150 + objReceivableAgewiseBean.getDays121to150();
				
				Cell cell758 = row.createCell(10);
				cell758.setCellStyle(my_style2);
				cell758.setCellValue(objReceivableAgewiseBean.getDays151to180());
				dDays151to180 = dDays151to180 + objReceivableAgewiseBean.getDays151to180();
				
				Cell cell8 = row.createCell(11);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(objReceivableAgewiseBean.getDays180above());
				dDays180Above = dDays180Above + objReceivableAgewiseBean.getDays180above();

				Cell cell9 = row.createCell(12);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objReceivableAgewiseBean.getPaymentcentername());
				
				Cell cel6l9 = row.createCell(13);
				cel6l9.setCellStyle(my_style2);
				cel6l9.setCellValue(objReceivableAgewiseBean.getSubaccountcode());
				
				Cell cell99 = row.createCell(14);
				cell99.setCellStyle(my_style2);
				cell99.setCellValue(objReceivableAgewiseBean.getCustomershortname());

				Cell cell499 = row.createCell(15);
				cell499.setCellStyle(my_style2);
				cell499.setCellValue(payerGroup);

				
				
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
			
			Cell cell26 = row.createCell(4);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue(dTotalNotDue);

			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays1to30);

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays31to60);

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays61to90);

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays91to120);
			
			Cell cell8 = row.createCell(9);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays121to150);
			
			Cell cell87 = row.createCell(10);
			cell87.setCellStyle(my_style1);
			cell87.setCellValue(dDays151to180);
			
			Cell cell89 = row.createCell(11);
			cell89.setCellStyle(my_style1);
			cell89.setCellValue(dDays180Above);
			
			Cell cell9 = row.createCell(12);
			cell9.setCellStyle(my_style4);
			Cell cell94 = row.createCell(13);
			cell94.setCellStyle(my_style4);
			
			Cell cell69 = row.createCell(14);
			cell69.setCellStyle(my_style4);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRowsWithoutInvAmtAdrian(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,ProformaSOACustomerBean ProformaSOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
				
				String payerGroup = "";
				String payerCode = "";
				if(objProformaSOACustomerBean.getPayerCode() != null){
					 payerCode =  jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Code, new Object[] {objProformaSOACustomerBean.getPayerCode()},String.class);
					 payerGroup =  jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Group, new Object[] {payerCode,objProformaSOACustomerBean.getPayerCode()},String.class);
				}
				
				
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				
				/*Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(sno++);*/
								
			    Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);	
				String payer = checkNullValue(objProformaSOACustomerBean.getPayerType());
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
				
				System.out.println("Comp Type" + objProformaSOACustomerBean.getCompanytype()) ;
				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objProformaSOACustomerBean.getCompanytype()));
			
				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));
				
				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cellsg16 = rowsg.createCell(4);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objProformaSOACustomerBean.getCustomerCode());
					
					Cell cellsg17 = rowsg.createCell(5);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objProformaSOACustomerBean.getCustomerName());
					
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objProformaSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(8);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objProformaSOACustomerBean.getDuedate());
					
					Cell cellsg6 = rowsg.createCell(9);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
				
//					Cell cellsg7 = rowsg.createCell(10);
//					cellsg7.setCellStyle(my_style2);
//					cellsg7.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(10);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(11);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg12.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(15);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objProformaSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(16);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getPaymentcentercountry());
					
					Cell cellsg15 = rowsg.createCell(17);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
					
					Cell cellsg156 = rowsg.createCell(18);
					cellsg156.setCellStyle(my_style2);
					cellsg156.setCellValue(objProformaSOACustomerBean.getAddress());
					
					
					
				}else{
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);
					
//					DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
//					Date date1 = cellsg55.parse(objProformaSOACustomerBean.getDuedate());
					Cell cell3sg55= rowsg.createCell(6);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objProformaSOACustomerBean.getDuedate());
					
					Cell cellsg6 = rowsg.createCell(7);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objProformaSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
				
//					Cell cellsg7 = rowsg.createCell(8);
//					cellsg7.setCellStyle(my_style2);
//					cellsg7.setCellValue(objProformaSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objProformaSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objProformaSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objProformaSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
					cellsg12.setCellValue(objProformaSOACustomerBean.getAgeInDays());

					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objProformaSOACustomerBean.getService());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objProformaSOACustomerBean.getPaymentcentercountry());
					
					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
					
					
					
					Cell cellsg152 = rowsg.createCell(16);
					cellsg152.setCellStyle(my_style2);
					cellsg152.setCellValue(objProformaSOACustomerBean.getAddress());
					
					Cell cellsg1575 = rowsg.createCell(17);
					cellsg1575.setCellStyle(my_style2);
					cellsg1575.setCellValue(objProformaSOACustomerBean.getCustomerCode());
					
					
					Cell cellsg1595 = rowsg.createCell(18);
					cellsg1595.setCellStyle(my_style2);
					cellsg1595.setCellValue(objProformaSOACustomerBean.getCustomerName());
					
					Cell cellsg1596 = rowsg.createCell(19);
					cellsg1596.setCellStyle(my_style2);
					cellsg1596.setCellValue(payerGroup);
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

			if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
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
		public boolean exportSOAconsolidatedReportAdrian(String sFilePath, ProformaSOACustomerBean objProformaSOACustomerBean) {

			List<ProformaSOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportAdrian(objProformaSOACustomerBean);
			ProformaReceivableAgewiseBean objReceivableAgewiseBean = new ProformaReceivableAgewiseBean();
			
			if(objProformaSOACustomerBean.getToDate().trim() !="" && objProformaSOACustomerBean.getToDate().trim() != null)
				objReceivableAgewiseBean.setToDate(objProformaSOACustomerBean.getToDate());			
			else
				objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
			
			if(objProformaSOACustomerBean.getFromDate().trim() != null && objProformaSOACustomerBean.getFromDate().trim() != "")
				objReceivableAgewiseBean.setFromDate(objProformaSOACustomerBean.getFromDate());
			else
				objReceivableAgewiseBean.setFromDate("");
			
			objReceivableAgewiseBean.setCompanyCode(objProformaSOACustomerBean.getCompanyCode());
			objReceivableAgewiseBean.setCustomerCode(objProformaSOACustomerBean.getCustomerCode());
			objReceivableAgewiseBean.setPayerCode(objProformaSOACustomerBean.getPayerCode());
			List<ProformaReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayerAdrian(objReceivableAgewiseBean);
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
				HSSFSheet excelSheet = workbook.createSheet("PROFORMA SOA");

				HSSFSheet excelSheet1 = workbook.createSheet("Age wise");
				
				//HSSFSheet excelSheet2 = workbook.createSheet("GL-Balance");

			
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("Marsa Liner Shipping LLC");
						System.out.println("fourth*************" +objProformaSOACustomerBean.getCompanyCode());
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 19));

					
					// set header
					setExcelConsolidatedHeaderWithoutInvAmtAdrian(excelSheet, my_style1,objProformaSOACustomerBean);

					// set excel agewise header
					setAgewiseExcelHeaderAdrian(excelSheet1, my_style1);

					// set Data
					setExcelConsolidatedRowsWithoutInvAmtAdrian(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objProformaSOACustomerBean);

					setExcelAgewiseRowsAdrian(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);
					//Added for Sedu Request
					//setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);
					
				//	setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3,my_style4);

					for (int i = 0; i < 19; i++) {
						excelSheet.autoSizeColumn(i);
					}

					for (int i = 0; i < 19; i++) {
						excelSheet1.autoSizeColumn(i);
					}
                   
				//	for (int i = 0; i < 19; i++) {
				//		excelSheet2.autoSizeColumn(i);
				//	}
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

		public void setExcelConsolidatedRowsREFPCWISEOthers(HSSFWorkbook workbook, HSSFSheet excelSheet, List<ProformaSOACustomerBean> lSOAList, HSSFCellStyle my_style1,
				HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,ProformaSOACustomerBean ProformaSOACustomerBean) {
			int record = 2, sno = 1;
			try {
				double dTotalUsd=0.0;
				for (ProformaSOACustomerBean objProformaSOACustomerBean : lSOAList) {
					Row rowsg = excelSheet.createRow((short) record++);
					rowsg.setHeight((short) 350);

					/*Cell cellsg0 = rowsg.createCell(0);
					cellsg0.setCellStyle(my_style2);
					cellsg0.setCellValue(sno++);*/
					
					Cell cellsg0 = rowsg.createCell(0);
					cellsg0.setCellStyle(my_style2);
					String payer = objProformaSOACustomerBean.getPayerType();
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
					//cellsg0.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerType()));

					Cell cellsg1 = rowsg.createCell(1);
					cellsg1.setCellStyle(my_style2);
					cellsg1.setCellValue(checkNullValue(objProformaSOACustomerBean.getCompanytype()));

					Cell cellsg2 = rowsg.createCell(2);
					cellsg2.setCellStyle(my_style2);
					cellsg2.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerCode()));

					Cell cellsg3 = rowsg.createCell(3);
					cellsg3.setCellStyle(my_style2);
					cellsg3.setCellValue(checkNullValue(objProformaSOACustomerBean.getPayerName()));
					
					if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
						Cell cellsg17 = rowsg.createCell(4);
						cellsg17.setCellStyle(my_style3);
						cellsg17.setCellValue(objProformaSOACustomerBean.getCustomerCode());
						
						Cell cellsg18 = rowsg.createCell(5);
						cellsg18.setCellStyle(my_style3);
						cellsg18.setCellValue(objProformaSOACustomerBean.getCustomerName());
						
						Cell cellsg4 = rowsg.createCell(6);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));

						
						DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
						Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
						Cell cellsg5= rowsg.createCell(7);
						cellsg5.setCellStyle(cellDateStyle);
						cellsg5.setCellValue(date);

						Cell cellsg6 = rowsg.createCell(8);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
						
						Cell cellsg7 = rowsg.createCell(9);
						cellsg7.setCellStyle(my_style2);
						cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
						dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
						
						Cell cellsg8 = rowsg.createCell(10);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

						Cell cellsg9 = rowsg.createCell(11);
						cellsg9.setCellStyle(my_style2);
						cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

						Cell cellsg10 = rowsg.createCell(12);
						cellsg10.setCellStyle(my_style2);
						cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

						Cell cellsg11 = rowsg.createCell(13);
						cellsg11.setCellStyle(my_style3);
						cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

						DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
						if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
							Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
						cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

						Cell cellsg14 = rowsg.createCell(16);
						cellsg14.setCellStyle(my_style3);
						cellsg14.setCellValue(objProformaSOACustomerBean.getService());
						
						Cell cellsg15 = rowsg.createCell(17);
						cellsg15.setCellStyle(my_style3);
						cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
						
						Cell cellsg16 = rowsg.createCell(18);
						cellsg16.setCellStyle(my_style3);
						cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
					}else{
						
						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));
						
//						Cell cellsg331= rowsg.createCell(5);
//						cellsg331.setCellStyle(my_style2);
//						cellsg331.setCellValue(checkNullValue(objProformaSOACustomerBean.getReferenceNo()));

						DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
						Date date = format.parse(objProformaSOACustomerBean.getTransactionDate());
						Cell cellsg5= rowsg.createCell(5);
						cellsg5.setCellStyle(cellDateStyle);
						cellsg5.setCellValue(date);

						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(objProformaSOACustomerBean.getTransactionAmount());
						
						Cell cellsg7 = rowsg.createCell(7);
						cellsg7.setCellStyle(my_style2);
						cellsg7.setCellValue(objProformaSOACustomerBean.getBalanceAmount());				
						dTotalUsd = dTotalUsd + objProformaSOACustomerBean.getBalanceAmount();
						
						Cell cellsg8 = rowsg.createCell(8);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(objProformaSOACustomerBean.getTcAmount());

						Cell cellsg9 = rowsg.createCell(9);
						cellsg9.setCellStyle(my_style2);
						cellsg9.setCellValue(objProformaSOACustomerBean.getVoyage());

						Cell cellsg10 = rowsg.createCell(10);
						cellsg10.setCellStyle(my_style2);
						cellsg10.setCellValue(objProformaSOACustomerBean.getPol());

						Cell cellsg11 = rowsg.createCell(11);
						cellsg11.setCellStyle(my_style3);
						cellsg11.setCellValue(objProformaSOACustomerBean.getPod());

						DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
						if (objProformaSOACustomerBean.getSailingDate() != null && ! "".equals(objProformaSOACustomerBean.getSailingDate())) {
							Date saildate = sailingformat.parse(objProformaSOACustomerBean.getSailingDate());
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
						cellsg13.setCellValue(objProformaSOACustomerBean.getAgeInDays());

						Cell cellsg14 = rowsg.createCell(14);
						cellsg14.setCellStyle(my_style3);
						cellsg14.setCellValue(objProformaSOACustomerBean.getService());
						
						Cell cellsg15 = rowsg.createCell(15);
						cellsg15.setCellStyle(my_style3);
						cellsg15.setCellValue(objProformaSOACustomerBean.getLocation());
						
						Cell cellsg16 = rowsg.createCell(16);
						cellsg16.setCellStyle(my_style3);
						cellsg16.setCellValue(objProformaSOACustomerBean.getPaymentcentername());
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
				
				if("true".equalsIgnoreCase(ProformaSOACustomerBean.getIsCustomer())){
					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style1);
					
					Cell cell5 = row.createCell(5);
					cell5.setCellStyle(my_style1);
				
					Cell cell6 = row.createCell(6);
					cell6.setCellStyle(my_style1);

					Cell cell8 = row.createCell(7);
					cell8.setCellStyle(my_style1);
					
					
					Cell cell18 = row.createCell(8);
					cell18.setCellStyle(my_style1);
					
					
					
					
					Cell cell9 = row.createCell(9);
					cell9.setCellStyle(my_style1);
					cell9.setCellValue(dTotalUsd);
				

					Cell cell91 = row.createCell(10);
					cell91.setCellStyle(my_style1);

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
					

					Cell cell171 = row.createCell(18);
					cell171.setCellStyle(my_style1);
					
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
					
					Cell cell61 = row.createCell(8);
					cell61.setCellStyle(my_style1);

					Cell cell8 = row.createCell(9);
					cell8.setCellStyle(my_style1);
					
					
					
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
		
		

		public void setExcelAgewiseGLBalSedu(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1,
				HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4) {
			int record = 1, sno = 1;

			double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0,dDays100Above = 0.0, dTotalBalance = 0.0;
			double dgrossTotal=0.0,dnetTotal=0.0,dfriaTotal=0.0;
			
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


					Cell cell1 = row.createCell(0);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(objReceivableAgewiseBean.getCustomerCode());
					
					Cell cell2 = row.createCell(1);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(checkNullValue(sCustomer));

					Cell cell3 = row.createCell(2);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(objReceivableAgewiseBean.getNetamount());
					dnetTotal = dnetTotal + objReceivableAgewiseBean.getNetamount();
					
					Cell cell33 = row.createCell(3);
					cell33.setCellStyle(my_style3);
					cell33.setCellValue(objReceivableAgewiseBean.getFriamount());
					dfriaTotal = dfriaTotal + objReceivableAgewiseBean.getFriamount();
					
					
					Cell cell34 = row.createCell(4);
					cell34.setCellStyle(my_style3);
					cell34.setCellValue(objReceivableAgewiseBean.getGrossamount());
					dgrossTotal = dgrossTotal + objReceivableAgewiseBean.getGrossamount();

					Cell cell4 = row.createCell(5);
					cell4.setCellStyle(my_style3);
					cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
					dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

					
					
					Cell cell5 = row.createCell(6);
					cell5.setCellStyle(my_style3);
					cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
					dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

					Cell cell6 = row.createCell(7);
					cell6.setCellStyle(my_style3);
					cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
					dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();

					Cell cell7 = row.createCell(8);
					cell7.setCellStyle(my_style3);
					cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
					dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();
					
					Cell cell8 = row.createCell(9);
					cell8.setCellStyle(my_style3);
					cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
					dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

					Cell cell9 = row.createCell(10);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue(objReceivableAgewiseBean.getLocation());

				}

				// code for total
				Row row = excelSheet.createRow((short) record++);

				
				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue(checkNullValue("Total"));

				Cell cell10 =row.createCell(1);
				cell10.setCellStyle(my_style1);
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue(dnetTotal);
				
				Cell cell22 = row.createCell(3);
				cell22.setCellStyle(my_style1);
				cell22.setCellValue(dfriaTotal);
				
				Cell cell23 = row.createCell(4);
				cell23.setCellStyle(my_style1);
				cell23.setCellValue(dgrossTotal);

				Cell cell4 = row.createCell(5);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue(dDays0to30);

				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue(dDays30to45);

				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(dDays45to60);

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(dDays60Above);
				
				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue(dDays100Above);
				
				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style4);

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		@Override
		public List<ProformaSoaCustomerDTO> getCustomerDetail(ProformaSoaCustomerDTO objSoaCustomerDTO) {
			// TODO Auto-generated method stub
			return objSoaCustomerDAO.getCustomerDetail(objSoaCustomerDTO);
		}
}
