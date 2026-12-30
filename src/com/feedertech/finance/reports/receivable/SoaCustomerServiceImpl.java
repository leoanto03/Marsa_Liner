package com.feedertech.finance.reports.receivable;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import org.apache.poi.ss.usermodel.DataFormat;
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
import com.feedertech.master.user.UserDetail;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseDao;

@Service
public class SoaCustomerServiceImpl implements SoaCustomerService {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	private SoaCustomerDAO objSoaCustomerDAO;

	@Autowired
	ReceivableAgewiseDao objReceivableAgewiseDao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	ExportLogService exportLogService;

	@Override
	public List<Object> getSoaCustomerList() {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getSoaCustomerList();
	}

	@Override
	public List<SoaCustomerDTO> getCustomerDetail(SoaCustomerDTO objSoaCustomerDTO) {
		return objSoaCustomerDAO.getCustomerDetail(objSoaCustomerDTO);
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		return objSoaCustomerDAO.getCompanyList();
	}

	@Override
	public List<SOACustomerBean> getSOACustomerReport(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerReport(objSOACustomerBean);
	}

	@Override
	public List<SOACustomerBean> getSOACustomerDtlReport(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerDtlReport(objSOACustomerBean);
	}

	// Export Excel
	@Override
	public boolean exportSOACustomerReport(String sFilePath, SOACustomerBean objSOACustomerBean) {

		List<SOACustomerBean> lSOAList = objSoaCustomerDAO.getSOACustomerExcelReport(objSOACustomerBean);
		applyAedIfNeeded(lSOAList, objSOACustomerBean);
		
		String Formcode = "F0024";
		String Exporttype=".xls";
		String ExportName="SOA Customer";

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
			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()))
				setExcelMainHeader1(excelSheet, my_style);
			else
				setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1, objSOACustomerBean);

			// set Data
			setExcelRows(excelSheet, lSOAList, my_style1, my_style2, my_style3, objSOACustomerBean);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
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
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0024","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SOA Customer");
		cell.setCellStyle(my_style);
	}

	public void setExcelMainHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 17));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SOA Customer");
		cell.setCellStyle(my_style);
	}

	// Fixed USD->AED peg for currency-aware Excel exports.
	private static final double AED_RATE = 3.6725;
	
	// When AED is selected, convert USD-denominated amounts in place so the existing Excel
	// writers emit AED. Transaction-currency (tcAmount) is left unchanged.
	private void applyAedIfNeeded(List<SOACustomerBean> list, SOACustomerBean filter) {
	    if (list == null || filter == null || !"AED".equalsIgnoreCase(filter.getCurrency()))
	        return;
	    for (SOACustomerBean b : list) {
	        b.setBalanceAmount(b.getBalanceAmount() * AED_RATE);
	        b.setTransactionAmount(b.getTransactionAmount() * AED_RATE);
	        b.setReceivedAmount(b.getReceivedAmount() * AED_RATE);
	        if (b.getlDetailList() != null) {
	            for (SOACustomerBean d : b.getlDetailList()) {
	                d.setBalanceAmount(d.getBalanceAmount() * AED_RATE);
	                d.setTransactionAmount(d.getTransactionAmount() * AED_RATE);
	                d.setReceivedAmount(d.getReceivedAmount() * AED_RATE);
	            }
	        }
	    }
	}
	
		// AED conversion for the consolidated ageing lists (balance + all ageing buckets).
	private void applyAedAgewiseIfNeeded(List<ReceivableAgewiseBean> list, SOACustomerBean filter) {
	    if (list == null || filter == null || !"AED".equalsIgnoreCase(filter.getCurrency()))
	        return;
	    for (ReceivableAgewiseBean b : list) {
	        b.setBalanceAmount(b.getBalanceAmount() * AED_RATE);
        b.setCollectedamount(b.getCollectedamount() * AED_RATE);
        b.setDays0to30(b.getDays0to30() * AED_RATE);
        b.setDays30to45(b.getDays30to45() * AED_RATE);
        b.setDays45to60(b.getDays45to60() * AED_RATE);
        b.setDays60andabove(b.getDays60andabove() * AED_RATE);
        b.setDays100andabove(b.getDays100andabove() * AED_RATE);
        b.setDays0to15(b.getDays0to15() * AED_RATE);
        b.setDays16to30(b.getDays16to30() * AED_RATE);
        b.setDays31to60(b.getDays31to60() * AED_RATE);
        b.setDays61to90(b.getDays61to90() * AED_RATE);
        b.setDays91to120(b.getDays91to120() * AED_RATE);
        b.setDays121to150(b.getDays121to150() * AED_RATE);
        b.setDays151to180(b.getDays151to180() * AED_RATE);
        b.setDays181to270(b.getDays181to270() * AED_RATE);
        b.setDays271to365(b.getDays271to365() * AED_RATE);
        b.setDays365above(b.getDays365above() * AED_RATE);
        b.setAdays0to30(b.getAdays0to30() * AED_RATE);
	    }
	}
	
		public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean objSOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");
			String ccy = "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency()) ? " (AED)" : "";

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");
			// //System.out.println("NO 3 condition");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())) {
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
				cell5.setCellValue("Transaction Amt" + ccy);

				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Received Amt" + ccy);

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Balance Amt" + ccy);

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
				cell15.setCellValue("Balance" + ccy);

				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Agent");
			} else {

				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Transaction No");

				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction Dt");

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Amt" + ccy);

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Received Amt" + ccy);

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Balance Amt" + ccy);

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
				cell15.setCellValue("Balance" + ccy);

				Cell cell16 = row.createCell(14);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Payment Center");
				Cell cell15a = row.createCell(15);
				cell15a.setCellStyle(my_style1);
				cell15a.setCellValue("Agent");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			SOACustomerBean sOACustomerBean) {
		int record = 3, sno = 1;
		int lastRow = 0;
		double dTotalBalance = 0.0;
		try {

			for (SOACustomerBean objSOACustomerBean : lSOAList) {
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
				cell1.setCellValue(checkNullValue(objSOACustomerBean.getCustomerCode()));
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objSOACustomerBean.getCustomerCode()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(checkNullValue(objSOACustomerBean.getCustomerCode()));

					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(checkNullValue(objSOACustomerBean.getCustomerName()));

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
					cell12.setCellValue(objSOACustomerBean.getBalanceAmount());

					Cell cell13 = row.createCell(16);
					cell13.setCellStyle(my_style3);
					cell13.setCellValue(objSOACustomerBean.getPaymentcentername());
						row.createCell(17).setCellStyle(my_style2);
				} else {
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
					cell12.setCellValue(objSOACustomerBean.getBalanceAmount());

					Cell cell13 = row.createCell(14);
					cell13.setCellStyle(my_style3);
					cell13.setCellValue(objSOACustomerBean.getPaymentcentername());
						row.createCell(15).setCellStyle(my_style2);
				}

				dTotalBalance += objSOACustomerBean.getBalanceAmount();

				if (objSOACustomerBean.getlDetailList().size() > 0) {
					for (SOACustomerBean objSOACustomerDtlBean : objSOACustomerBean.getlDetailList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						Cell cellsg0 = rowsg.createCell(0);
						cellsg0.setCellStyle(my_style2);
						cellsg0.setCellValue(sno++);

						rowsg.createCell(1).setCellStyle(my_style2);
						rowsg.createCell(2).setCellStyle(my_style2);

						if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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
							Cell cellsg17 = rowsg.createCell(17);
							cellsg17.setCellStyle(my_style2);
							cellsg17.setCellValue(checkNullValue(objSOACustomerDtlBean.getAgentName()));
						} else {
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
							Cell cellsg15 = rowsg.createCell(15);
							cellsg15.setCellStyle(my_style2);
							cellsg15.setCellValue(checkNullValue(objSOACustomerDtlBean.getAgentName()));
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
			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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
					rowTotal.createCell(17).setCellStyle(my_style1);
			} else {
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
					rowTotal.createCell(15).setCellStyle(my_style1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/SOACustomer.xls";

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
			url = path + "/SOACustomer.xls";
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
	
	private String writeExcelTrade(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/TradeDebitorAgeingReport.xls";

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
			url = path + "/TradeDebitorAgeingReport.xls";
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
	public List<SOACustomerBean> getSOAConsolidatedReport(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReport(objSOACustomerBean);
	}

	@Override
	public List<SOACustomerBean> getSOAConsolidatedReportIws(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportIws(objSOACustomerBean);
	}

	@Override
	public List<SOACustomerBean> getSOAConsolidatedReportPaymentCentreIws(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentreIws(objSOACustomerBean);
	}

	// Export Consolidated Excel if company wise
	@Override
	public boolean exportSOAconsolidatedReport(String sFilePath, SOACustomerBean objSOACustomerBean) {
		List<ReceivableAgewiseBean> customerAgewiseListFinal = new ArrayList<>();
		List<ReceivableAgewiseBean> payerGroupAgewiseListFinal = new ArrayList<>();
		List<SOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReport(objSOACustomerBean);
		applyAedIfNeeded(lSOAList, objSOACustomerBean);
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

		if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

		if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");

		objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
		objReceivableAgewiseBean.setPayergroupcode(objSOACustomerBean.getPayergroupcode());
		if (objSOACustomerBean.getExpFlag() == null)
			objSOACustomerBean.setExpFlag("G");

		objReceivableAgewiseBean.setExpFlag(objSOACustomerBean.getExpFlag());

		objReceivableAgewiseBean.setFormatCheck(objReceivableAgewiseDao.getCheckAgentCountry());
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayer(objReceivableAgewiseBean);
		applyAedAgewiseIfNeeded(lReceivableAgewiseHdrList, objSOACustomerBean);
		List<ReceivableAgewiseBean> lReceivableAgewiseUMQ_NONUMQList = objReceivableAgewiseDao.getReceivableAgewiseUMQOtherServiceHdrPayer(objReceivableAgewiseBean);
		applyAedAgewiseIfNeeded(lReceivableAgewiseUMQ_NONUMQList, objSOACustomerBean);

		if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()) && "G".equalsIgnoreCase(objSOACustomerBean.getExpFlag())) {
			/*
			 * UserDetail userDetails = (UserDetail)
			 * SecurityContextHolder.getContext
			 * ().getAuthentication().getPrincipal(); if
			 * (!userDetails.isAgent()) { // List<ReceivableAgewiseBean>
			 * getPayerGroupList = //
			 * objReceivableAgewiseDao.getPayerGroupList();
			 * payerGroupAgewiseListFinal =
			 * objReceivableAgewiseDao.getConsolidatedPayerGroupAgewiseList
			 * (objReceivableAgewiseBean); for (ReceivableAgewiseBean
			 * objlFIlterPayerGroupAgewiseBean : payerGroupAgewiseListFinal) {
			 * List<SOACustomerBean> lFIlterPayerGroupList =
			 * objSoaCustomerDAO.getSOAConsolidatedReportNew(objSOACustomerBean,
			 * objlFIlterPayerGroupAgewiseBean.getPayergroupcode());
			 * objlFIlterPayerGroupAgewiseBean
			 * .setlFIlterPayerGroupList(lFIlterPayerGroupList); } }
			 */

			List<ReceivableAgewiseBean> getCustomerAgewiseList = objReceivableAgewiseDao.getConsolidatedCustomerAgewiseList(objReceivableAgewiseBean);
		applyAedAgewiseIfNeeded(getCustomerAgewiseList, objSOACustomerBean);

			for (ReceivableAgewiseBean objjjReceivableAgewiseBean : getCustomerAgewiseList) {
				SOACustomerBean objjjSOACustomerBean = new SOACustomerBean();
				objjjSOACustomerBean.setCompanyCode(objReceivableAgewiseBean.getCompanyCode());
				objjjSOACustomerBean.setCustomerCode(objjjReceivableAgewiseBean.getCustomerCode());
				objjjSOACustomerBean.setPayerCode(objReceivableAgewiseBean.getPayerCode());
				objjjSOACustomerBean.setFromDate(objReceivableAgewiseBean.getFromDate());
				objjjSOACustomerBean.setToDate(objReceivableAgewiseBean.getToDate());
				List<SOACustomerBean> lFIlterList = new ArrayList<>();
				SOACustomerBean lFIlterobj = new SOACustomerBean();
				for (SOACustomerBean objSOACustomerBeanLoop : lSOAList) {
					lFIlterobj = new SOACustomerBean();
					if (objjjSOACustomerBean.getCustomerCode().equalsIgnoreCase(objSOACustomerBeanLoop.getCustomerCode())) {

						lFIlterobj.setPayerCode(objSOACustomerBeanLoop.getPayerCode());
						lFIlterobj.setPayerName(objSOACustomerBeanLoop.getPayerName());
						lFIlterobj.setTransactionNo(objSOACustomerBeanLoop.getTransactionNo());
						lFIlterobj.setTransactionDate(objSOACustomerBeanLoop.getTransactionDate());
						lFIlterobj.setBalanceAmount(objSOACustomerBeanLoop.getBalanceAmount());
						lFIlterobj.setTcAmount(objSOACustomerBeanLoop.getTcAmount());
						lFIlterobj.setVoyage(objSOACustomerBeanLoop.getVoyage());
						lFIlterobj.setPol(objSOACustomerBeanLoop.getPol());
						lFIlterobj.setPod(objSOACustomerBeanLoop.getPod());
						lFIlterobj.setSailingDate(objSOACustomerBeanLoop.getSailingDate());
						lFIlterobj.setAgeInDays(objSOACustomerBeanLoop.getAgeInDays());
						lFIlterobj.setService(objSOACustomerBeanLoop.getService());
						lFIlterobj.setLocation(objSOACustomerBeanLoop.getLocation());
						lFIlterobj.setPaymentcentername(objSOACustomerBeanLoop.getPaymentcentername());
						lFIlterList.add(lFIlterobj);
					}
				}
				// lFIlterList =
				// objSoaCustomerDAO.getSOAConsolidatedReport(objjjSOACustomerBean);
				objjjReceivableAgewiseBean.setlFIlterList(lFIlterList);
				customerAgewiseListFinal.add(objjjReceivableAgewiseBean);
			}

		}
		String Formcode = "F0024";
		String Exporttype=".xls";
		String ExportName="SOA Customer";
		
		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			DataFormat format = workbook.createDataFormat();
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
			my_style1.setDataFormat(format.getFormat("#,###,###,##0"));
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
			my_style2.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));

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

			HSSFSheet excelSheet2 = workbook.createSheet("GL-Balance");
			HSSFSheet excelSheet3 = null;
			HSSFSheet excelSheet4 = workbook.createSheet("FRIA");
			HSSFSheet excelSheet5 = workbook.createSheet("Age wise (UMQ - Other Services)");
			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()) && "G".equalsIgnoreCase(objSOACustomerBean.getExpFlag())) {
				excelSheet3 = workbook.createSheet("Age wise Customer");
				excelSheet3.setZoom(4, 5);
				excelSheet3.setFitToPage(true);
				excelSheet3.createFreezePane(0, 1);

				excelSheet4 = workbook.createSheet("Age wise Payer Group");
				excelSheet4.setZoom(4, 5);
				excelSheet4.setFitToPage(true);
				excelSheet4.createFreezePane(0, 1);
			}
			HSSFSheet excelSheet6 = workbook.createSheet("Agewise Monthly Report");

			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsInvoiceAmount())) {

				if ("C0003".equals(objSOACustomerBean.getCompanyCode())) {
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");

					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
				} else {
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");
					// System.out.println("second*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
				}
				
				Row row = excelSheet6.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style);
				cell.setCellValue("AGEWISE MONTHLY REPORT");
				excelSheet6.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 11));

				// set header
				setExcelConsolidatedHeader(excelSheet, my_style1, objSOACustomerBean);

				// set excel agewise header
				setAgewiseExcelHeader(excelSheet1, my_style1);

				// Added for Sedu Request
				setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);
				
				setExcelConsolidatedHeaderFRIASeparate(excelSheet4, my_style1,objSOACustomerBean);

				// Added for Joel Fernandes Request
				setAgewiseUMQOtherServicesExcelHeader(excelSheet5, my_style1);
				
				//Pivot sheet
				setAgewiseExcelHeaderPivot(excelSheet6, my_style1);


				// set Data
				setExcelConsolidatedRows(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle, objSOACustomerBean);

				setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);

				setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);

				if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()) && "G".equalsIgnoreCase(objSOACustomerBean.getExpFlag())) {
					setExcelAgewiseRowsCustomer(excelSheet3, customerAgewiseListFinal, my_style1, my_style2, my_style3, my_style4, cellDateStyle);
					// setExcelAgewiseRowsPayerGroup(excelSheet4,
					// payerGroupAgewiseListFinal, my_style1, my_style2,
					// my_style3,my_style4,cellDateStyle);
				}
				setExcelConsolidatedRowsFRIA(workbook, excelSheet4, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);

				setExcelAgewiseUMQOtherServicesRows(excelSheet5, lReceivableAgewiseUMQ_NONUMQList, my_style1, my_style2, my_style3, my_style4);
				
				setExcelAgewiseUMQOtherServicesRows(excelSheet5, lReceivableAgewiseUMQ_NONUMQList, my_style1, my_style2, my_style3, my_style4);
				
				setExcelAgewiseRowsPivot(excelSheet6, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);


				
				for (int i = 0; i < 23; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 23; i++) {
					excelSheet1.autoSizeColumn(i);
				}

				for (int i = 0; i < 23; i++) {
					excelSheet2.autoSizeColumn(i);
				}
				
				for (int i = 0; i < 23; i++) {
					excelSheet6.autoSizeColumn(i);
				}

				
			} else {

				if ("C0003".equals(objSOACustomerBean.getCompanyCode())) {
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("MARSALINER SHIPPING PTE LTD");
					// System.out.println("third*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
				} else {
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("Marsa Liner Shipping LLC");
					// System.out.println("fourth*************"
					// +objSOACustomerBean.getCompanyCode());
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
				}
				
				Row row = excelSheet6.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style);
				cell.setCellValue("AGEWISE MONTHLY REPORT");
				excelSheet6.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 12));

				// set header
				setExcelConsolidatedHeaderWithoutInvAmt(excelSheet, my_style1, objSOACustomerBean, "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency()));

				// Added for Sedu Request
				setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);
				
				setExcelConsolidatedHeaderFRIASeparate(excelSheet4, my_style1,objSOACustomerBean);

				// set Data
				setExcelConsolidatedRowsWithoutInvAmt(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle, objSOACustomerBean);

				// Added for Joel Fernandes Request
				setAgewiseUMQOtherServicesExcelHeader(excelSheet5, my_style1);

				// set excel agewise header
				if(objReceivableAgewiseBean.isFormatCheck()) {
					setAgewiseExcelHeaderNew(excelSheet1, my_style1);
					setExcelAgewiseRowsNew(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);
				}else {
				setAgewiseExcelHeader(excelSheet1, my_style1);
				setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);
				}
				setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);
				
				//Pivot sheet
				setAgewiseExcelHeaderPivot(excelSheet6, my_style1);


				if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()) && "G".equalsIgnoreCase(objSOACustomerBean.getExpFlag())) {
					setExcelAgewiseRowsCustomer(excelSheet3, customerAgewiseListFinal, my_style1, my_style2, my_style3, my_style4, cellDateStyle);
					// setExcelAgewiseRowsPayerGroup(excelSheet4,
					// payerGroupAgewiseListFinal, my_style1, my_style2,
					// my_style3,my_style4,cellDateStyle);
				}
				setExcelConsolidatedRowsFRIA(workbook, excelSheet4, lSOAList, my_style1, my_style2, my_style3, cellDateStyle,objSOACustomerBean);

				setExcelAgewiseUMQOtherServicesRows(excelSheet5, lReceivableAgewiseUMQ_NONUMQList, my_style1, my_style2, my_style3, my_style4);
				
				setExcelAgewiseRowsPivot(excelSheet6, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);
				
				for (int i = 0; i < 20; i++) {
					excelSheet.autoSizeColumn(i);
				}

				for (int i = 0; i < 20; i++) {
					excelSheet1.autoSizeColumn(i);
				}

				for (int i = 0; i < 23; i++) {
					excelSheet2.autoSizeColumn(i);
				}
				
				for (int i = 0; i < 23; i++) {
					excelSheet6.autoSizeColumn(i);
				}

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
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0024","","EXPORT CONSOLIDATED");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	 
		@Override
		public boolean exportCustomerAgeWiseExcel(String sFilePath, SOACustomerBean objSOACustomerBean) {
			List<ReceivableAgewiseBean> customerAgewiseListFinal = new ArrayList<>();
			List<SOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReport(objSOACustomerBean);
			applyAedIfNeeded(lSOAList, objSOACustomerBean);
			ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

			if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
				objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
			else
				objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

			if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
				objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
			else
				objReceivableAgewiseBean.setFromDate("");

			objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
			objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
			objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());

			if (objSOACustomerBean.getExpFlag() == null)
				objSOACustomerBean.setExpFlag("G");

			objReceivableAgewiseBean.setExpFlag(objSOACustomerBean.getExpFlag());

		//	if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer()) && "G".equalsIgnoreCase(objSOACustomerBean.getExpFlag())) {
				 

				List<ReceivableAgewiseBean> getCustomerAgewiseList = objReceivableAgewiseDao.getConsolidatedCustomerAgewiseList(objReceivableAgewiseBean);
				applyAedAgewiseIfNeeded(getCustomerAgewiseList, objSOACustomerBean);
				System.out.println("Looping Starts..!");
				for (ReceivableAgewiseBean objjjReceivableAgewiseBean : getCustomerAgewiseList) {
					SOACustomerBean objjjSOACustomerBean = new SOACustomerBean();
					objjjSOACustomerBean.setCompanyCode(objReceivableAgewiseBean.getCompanyCode());
					objjjSOACustomerBean.setCustomerCode(objjjReceivableAgewiseBean.getCustomerCode());
					objjjSOACustomerBean.setPayerCode(objReceivableAgewiseBean.getPayerCode());
					objjjSOACustomerBean.setFromDate(objReceivableAgewiseBean.getFromDate());
					objjjSOACustomerBean.setToDate(objReceivableAgewiseBean.getToDate());
					List<SOACustomerBean> lFIlterList = new ArrayList<>();
					SOACustomerBean lFIlterobj = new SOACustomerBean();
					for (SOACustomerBean objSOACustomerBeanLoop : lSOAList) {
						lFIlterobj = new SOACustomerBean();
						if (objjjSOACustomerBean.getCustomerCode().equalsIgnoreCase(objSOACustomerBeanLoop.getCustomerCode())) {

							lFIlterobj.setPayerCode(objSOACustomerBeanLoop.getPayerCode());
							lFIlterobj.setPayerName(objSOACustomerBeanLoop.getPayerName());
							lFIlterobj.setTransactionNo(objSOACustomerBeanLoop.getTransactionNo());
							lFIlterobj.setTransactionDate(objSOACustomerBeanLoop.getTransactionDate());
							lFIlterobj.setBalanceAmount(objSOACustomerBeanLoop.getBalanceAmount());
							lFIlterobj.setTcAmount(objSOACustomerBeanLoop.getTcAmount());
							lFIlterobj.setVoyage(objSOACustomerBeanLoop.getVoyage());
							lFIlterobj.setPol(objSOACustomerBeanLoop.getPol());
							lFIlterobj.setPod(objSOACustomerBeanLoop.getPod());
							lFIlterobj.setSailingDate(objSOACustomerBeanLoop.getSailingDate());
							lFIlterobj.setAgeInDays(objSOACustomerBeanLoop.getAgeInDays());
							lFIlterobj.setService(objSOACustomerBeanLoop.getService());
							lFIlterobj.setLocation(objSOACustomerBeanLoop.getLocation());
							lFIlterobj.setPaymentcentername(objSOACustomerBeanLoop.getPaymentcentername());
							lFIlterList.add(lFIlterobj);
						}
					}
					// lFIlterList =
					// objSoaCustomerDAO.getSOAConsolidatedReport(objjjSOACustomerBean);
					objjjReceivableAgewiseBean.setlFIlterList(lFIlterList);
					customerAgewiseListFinal.add(objjjReceivableAgewiseBean);
				}
System.out.println("Looping Finished..!");


				String Formcode = "F3645";
				String Exporttype=".xls";
				String ExportName="SOACustomer";
			//}
			try {
				// Blank workbook
				HSSFWorkbook workbook = new HSSFWorkbook();
				DataFormat format = workbook.createDataFormat();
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
				my_style1.setDataFormat(format.getFormat("#,###,###,##0"));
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
				my_style2.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));

				HSSFCellStyle my_style3 = workbook.createCellStyle();
				my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
				my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
				my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				my_style3.setDataFormat(format.getFormat("#,##0;(#,###,###,##0);\"-\""));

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

				HSSFSheet excelSheet3 = workbook.createSheet("Age wise Customer");
					excelSheet3.setZoom(4, 5);
					excelSheet3.setFitToPage(true);
					excelSheet3.createFreezePane(0, 1);
 
				//}

				// set main header
				// setExcelMainConsolidatedHeader(excelSheet, my_style);
					objSOACustomerBean.setIsCustomer("true");

					if ("C0003".equals(objSOACustomerBean.getCompanyCode())) {
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("MARSALINER SHIPPING PTE LTD");
						// System.out.println("third*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					} else {
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("Marsa Liner Shipping LLC");
						// System.out.println("fourth*************"
						// +objSOACustomerBean.getCompanyCode());
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					}

					// set header
					setExcelConsolidatedHeaderWithoutInvAmt(excelSheet, my_style1, objSOACustomerBean, "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency()));
 
					// set Data
					setExcelConsolidatedRowsWithoutInvAmt(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle, objSOACustomerBean);
 
						setExcelAgewiseRowsCustomerNew(excelSheet3, getCustomerAgewiseList, my_style1, my_style2, my_style3, my_style4, cellDateStyle);
						 
					for (int i = 0; i < 20; i++) {
						excelSheet.autoSizeColumn(i);
					}

					for (int i = 0; i < 20; i++) {
						excelSheet3.autoSizeColumn(i);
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
					SOACustomerBean beanLog = new SOACustomerBean();
					auditLogDao.auditLogForInsertList(beanLog,"F0024","","EXPORT CUSTOME AGE WISE EXCEL");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}

			return true;
		}

	@Override
	public boolean exportSOAPayerGroupReport(String sFilePath, SOACustomerBean objSOACustomerBean) {
		List<ReceivableAgewiseBean> customerAgewiseListFinal = new ArrayList<>();
		List<ReceivableAgewiseBean> payerGroupAgewiseListFinal = new ArrayList<>();
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

		if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

		if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");

		objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());

		if (objSOACustomerBean.getExpFlag() == null)
			objSOACustomerBean.setExpFlag("G");

		objReceivableAgewiseBean.setExpFlag(objSOACustomerBean.getExpFlag());
		try {
			List<SOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportPayerGroup(objSOACustomerBean);
			
			
			String Formcode = "F3645";
			String Exporttype=".xls";
			String ExportName="SOACustomer";

			payerGroupAgewiseListFinal = objReceivableAgewiseDao.getConsolidatedPayerGroupAgewiseList(objReceivableAgewiseBean);
			for (ReceivableAgewiseBean objlFIlterPayerGroupAgewiseBean : payerGroupAgewiseListFinal) {
				List<SOACustomerBean> lFIlterList = new ArrayList<>();
				SOACustomerBean lFIlterobj = new SOACustomerBean();
				for (SOACustomerBean objSOACustomerBeanLoop : lSOAList) {
					lFIlterobj = new SOACustomerBean();
					if (objlFIlterPayerGroupAgewiseBean.getPayergroupcode().equalsIgnoreCase(objSOACustomerBeanLoop.getPayergroupcode())) {

						lFIlterobj.setPayerCode(objSOACustomerBeanLoop.getPayerCode());
						lFIlterobj.setPayerName(objSOACustomerBeanLoop.getPayerName());
						lFIlterobj.setCustomerCode(objSOACustomerBeanLoop.getCustomerCode());
						lFIlterobj.setCustomerName(objSOACustomerBeanLoop.getCustomerName());
						lFIlterobj.setTransactionNo(objSOACustomerBeanLoop.getTransactionNo());
						lFIlterobj.setTransactionDate(objSOACustomerBeanLoop.getTransactionDate());
						lFIlterobj.setBalanceAmount(objSOACustomerBeanLoop.getBalanceAmount());
						lFIlterobj.setTcAmount(objSOACustomerBeanLoop.getTcAmount());
						lFIlterobj.setVoyage(objSOACustomerBeanLoop.getVoyage());
						lFIlterobj.setPol(objSOACustomerBeanLoop.getPol());
						lFIlterobj.setPod(objSOACustomerBeanLoop.getPod());
						lFIlterobj.setSailingDate(objSOACustomerBeanLoop.getSailingDate());
						lFIlterobj.setAgeInDays(objSOACustomerBeanLoop.getAgeInDays());
						lFIlterobj.setService(objSOACustomerBeanLoop.getService());
						lFIlterobj.setLocation(objSOACustomerBeanLoop.getLocation());
						lFIlterobj.setPaymentcentername(objSOACustomerBeanLoop.getPaymentcentername());
						lFIlterList.add(lFIlterobj);
					}
				}
				objlFIlterPayerGroupAgewiseBean.setlFIlterPayerGroupList(lFIlterList);
				customerAgewiseListFinal.add(objlFIlterPayerGroupAgewiseBean);
			}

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

			HSSFSheet excelSheet4 = null;
			excelSheet4 = workbook.createSheet("Age wise Payer Group");
			excelSheet4.setZoom(4, 5);
			excelSheet4.setFitToPage(true);
			excelSheet4.createFreezePane(0, 1);

			setExcelAgewiseRowsPayerGroup(excelSheet4, customerAgewiseListFinal, my_style1, my_style2, my_style3, my_style4, cellDateStyle);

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
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0024","","EXPORT PAYER GROUP SOA");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}

	public void setExcelAgewiseRowsPayerGroup(HSSFSheet excelSheet, List<ReceivableAgewiseBean> payerGroupAgewiseListFinal, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, CellStyle cellDateStyle) {
		int record = 1, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Group Name");

			cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Name");

			cell1 = row.createCell(3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer Code");

			cell1 = row.createCell(4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer Name");

			cell1 = row.createCell(5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");

			cell1 = row.createCell(6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction Dt");

			cell1 = row.createCell(7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL(USD)");

			cell1 = row.createCell(8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TC TOTAL");

			cell1 = row.createCell(9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");

			cell1 = row.createCell(10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row.createCell(11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");

			cell1 = row.createCell(12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sailing Dt");

			cell1 = row.createCell(13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ageing days");

			cell1 = row.createCell(14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sector");

			cell1 = row.createCell(15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Country");

			cell1 = row.createCell(16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payment Center");

			cell1 = row.createCell(17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Balance Amount");

			cell1 = row.createCell(18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("0 - 30 days");

			cell1 = row.createCell(19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("30 - 45 days");

			cell1 = row.createCell(20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("45 - 60 days");

			cell1 = row.createCell(21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("60 - 99 days");

			cell1 = row.createCell(22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("100+ days");

			// System.out.println(df1.format(1234567));
			for (int i = 0; i < 22; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (ReceivableAgewiseBean objReceivableAgewiseBean : payerGroupAgewiseListFinal) {
				row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);

				firstSgRow = record;

				cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getPayergroupname());

				Cell cell3 = row.createCell(17);
				cell3.setCellStyle(my_style3);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(18);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				Cell cell5 = row.createCell(19);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(20);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();

				Cell cell7 = row.createCell(21);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();

				Cell cell8 = row.createCell(22);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				if (objReceivableAgewiseBean.getlFIlterPayerGroupList().size() > 0) {
					for (SOACustomerBean objSOACustomerBean : objReceivableAgewiseBean.getlFIlterPayerGroupList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						String sCustomer = "";
						if (objSOACustomerBean.getCustomerCode() != null)
							sCustomer = objSOACustomerBean.getCustomerName();
						else
							sCustomer = objSOACustomerBean.getCustomerCode();

						cell1 = rowsg.createCell(1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(objSOACustomerBean.getPayerCode());

						cell1 = rowsg.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(objSOACustomerBean.getPayerName());

						cell1 = rowsg.createCell(3);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(objSOACustomerBean.getCustomerCode());

						Cell cell2 = rowsg.createCell(4);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(checkNullValue(sCustomer));

						Cell cellsg4 = rowsg.createCell(5);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

						DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
						Date date = format.parse(objSOACustomerBean.getTransactionDate());
						Cell cellsg5 = rowsg.createCell(6);
						cellsg5.setCellStyle(cellDateStyle);
						cellsg5.setCellValue(date);

						Cell cellsg6 = rowsg.createCell(7);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());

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
						if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
						cellsg15.setCellValue(objSOACustomerBean.getPaymentcentername());
					}
				}
				lastRow = record;
				excelSheet.groupRow(firstSgRow, lastRow);
				excelSheet.setRowGroupCollapsed(firstSgRow, true);

			}
			// code for total
			row = excelSheet.createRow((short) record++);

			cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			Cell cell2 = row.createCell(17);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(18);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(19);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell cell6 = row.createCell(20);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell cell7 = row.createCell(21);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);

			Cell cell8 = row.createCell(22);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays100Above);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelAgewiseRowsCustomerNew(HSSFSheet excelSheet, List<ReceivableAgewiseBean> customerAgewiseListFinal, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, CellStyle cellDateStyle) {
		int record = 1, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer Code");

			cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer Name");

		/*	cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			cell1 = row.createCell(3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Name");

			cell1 = row.createCell(4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");

			cell1 = row.createCell(5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction Dt");

			cell1 = row.createCell(6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL(USD)");

			cell1 = row.createCell(7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TC TOTAL");

			cell1 = row.createCell(8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");

			cell1 = row.createCell(9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row.createCell(10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");

			cell1 = row.createCell(11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sailing Dt");

			cell1 = row.createCell(12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ageing days");

			cell1 = row.createCell(13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sector");

			cell1 = row.createCell(14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Country");

			cell1 = row.createCell(15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payment Center");
*/
			cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Balance Amount");

			cell1 = row.createCell(3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("0 - 30 days");

			cell1 = row.createCell(4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("30 - 45 days");

			cell1 = row.createCell(5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("45 - 60 days");

			cell1 = row.createCell(6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("60 - 99 days");

			cell1 = row.createCell(7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("100+ days");

			// System.out.println(df1.format(1234567));

			for (ReceivableAgewiseBean objReceivableAgewiseBean : customerAgewiseListFinal) {
				row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 22; i++) {
					excelSheet.autoSizeColumn(i);
				}

				firstSgRow = record;

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerCode();

				/*
				 * Cell cell0 = row.createCell(0);
				 * cell0.setCellStyle(my_style2); cell0.setCellValue(sno++);
				 */

				cell1 = row.createCell(0);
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

				/*if (objReceivableAgewiseBean.getlFIlterList().size() > 0) {
					for (SOACustomerBean objSOACustomerBean : objReceivableAgewiseBean.getlFIlterList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						Cell cellsg2 = rowsg.createCell(2);
						cellsg2.setCellStyle(my_style2);
						cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

						Cell cellsg3 = rowsg.createCell(3);
						cellsg3.setCellStyle(my_style2);
						cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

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
						if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
						cellsg15.setCellValue(objSOACustomerBean.getPaymentcentername());
					}
				}
				lastRow = record;
				excelSheet.groupRow(firstSgRow, lastRow);
				excelSheet.setRowGroupCollapsed(firstSgRow, true);
*/
			}
			// code for total
			row = excelSheet.createRow((short) record++);

			cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell  cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell  cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell  cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);

			Cell  cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays100Above);

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style4);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelAgewiseRowsCustomer(HSSFSheet excelSheet, List<ReceivableAgewiseBean> customerAgewiseListFinal, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, CellStyle cellDateStyle) {
		int record = 1, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer Code");

			cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer Name");

			cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			cell1 = row.createCell(3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Name");

			cell1 = row.createCell(4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction No");

			cell1 = row.createCell(5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Transaction Dt");

			cell1 = row.createCell(6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL(USD)");

			cell1 = row.createCell(7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TC TOTAL");

			cell1 = row.createCell(8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");

			cell1 = row.createCell(9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row.createCell(10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");

			cell1 = row.createCell(11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sailing Dt");

			cell1 = row.createCell(12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ageing days");

			cell1 = row.createCell(13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sector");

			cell1 = row.createCell(14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Country");

			cell1 = row.createCell(15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payment Center");

			cell1 = row.createCell(16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Balance Amount");

			cell1 = row.createCell(17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("0 - 30 days");

			cell1 = row.createCell(18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("30 - 45 days");

			cell1 = row.createCell(19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("45 - 60 days");

			cell1 = row.createCell(20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("60 - 99 days");

			cell1 = row.createCell(21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("100+ days");

			// System.out.println(df1.format(1234567));

			for (ReceivableAgewiseBean objReceivableAgewiseBean : customerAgewiseListFinal) {
				row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 22; i++) {
					excelSheet.autoSizeColumn(i);
				}

				firstSgRow = record;

				String sCustomer = "";
				if (objReceivableAgewiseBean.getCustomerCode() != null)
					sCustomer = objReceivableAgewiseBean.getCustomerName();
				else
					sCustomer = objReceivableAgewiseBean.getCustomerCode();

				/*
				 * Cell cell0 = row.createCell(0);
				 * cell0.setCellStyle(my_style2); cell0.setCellValue(sno++);
				 */

				cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getCustomerCode());

				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(sCustomer));

				Cell cell3 = row.createCell(16);
				cell3.setCellStyle(my_style3);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(17);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				Cell cell5 = row.createCell(18);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(19);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();

				Cell cell7 = row.createCell(20);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();

				Cell cell8 = row.createCell(21);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				if (objReceivableAgewiseBean.getlFIlterList().size() > 0) {
					for (SOACustomerBean objSOACustomerBean : objReceivableAgewiseBean.getlFIlterList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						Cell cellsg2 = rowsg.createCell(2);
						cellsg2.setCellStyle(my_style2);
						cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

						Cell cellsg3 = rowsg.createCell(3);
						cellsg3.setCellStyle(my_style2);
						cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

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
						if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
						cellsg15.setCellValue(objSOACustomerBean.getPaymentcentername());
					}
				}
				lastRow = record;
				excelSheet.groupRow(firstSgRow, lastRow);
				excelSheet.setRowGroupCollapsed(firstSgRow, true);

			}
			// code for total
			row = excelSheet.createRow((short) record++);

			cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			Cell cell2 = row.createCell(16);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell4 = row.createCell(17);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(18);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays30to45);

			Cell cell6 = row.createCell(19);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays45to60);

			Cell cell7 = row.createCell(20);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays60Above);

			Cell cell8 = row.createCell(21);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays100Above);

			Cell cell9 = row.createCell(22);
			cell9.setCellStyle(my_style4);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelMainConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SOA Customer");
		cell.setCellStyle(my_style);
	}

	public void setExcelConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean objSOACustomerBean) {
		boolean aed = "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency());
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

			// System.out.println("No 2 with invoice condition");

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("MLO");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO CATEGORY");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Type");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Company Type");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Payer Code");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Payer Name");

			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())) {
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Customer Code");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Customer Name");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("Transaction No");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Transaction Dt");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("TC TOTAL");

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Voyage");

				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("POL");

				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("POD");

				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Sailing Dt");

				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");

				Cell cell18 = row.createCell(18);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Sector");

				Cell cell19 = row.createCell(19);
				cell19.setCellStyle(my_style1);
				cell19.setCellValue("Country");

				Cell cell20 = row.createCell(20);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue("Payment Center");
				Cell cellAgentH = row.createCell(21);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			} else {
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Transaction No");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Transaction Dt");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("TC TOTAL");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("Voyage");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("POL");

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("POD");

				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sailing Dt");

				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Ageing days");

				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Sector");

				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Country");

				Cell cell18 = row.createCell(18);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Payment Center");
				Cell cellAgentH = row.createCell(19);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedHeaderWithREF_PC(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean objSOACustomerBean) {
		boolean aed = "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency());
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

			// System.out.println("No 2 with invoice condition");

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

			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())) {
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
				cell6.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell7 = row.createCell(10);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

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
				Cell cellAgentH = row.createCell(20);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			} else {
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
				cell6.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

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
				Cell cellAgentH = row.createCell(18);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedHeaderWithREFPCOTHERS(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean objSOACustomerBean) {
		boolean aed = "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency());
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

			// System.out.println("No 2 with invoice condition");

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

			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())) {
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
				// Cell cell411 = row.createCell(7);
				// cell411.setCellStyle(my_style1);
				// cell411.setCellValue("Reference No");

				Cell cell5 = row.createCell(7);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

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
				Cell cellAgentH = row.createCell(19);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			} else {
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Transaction No");

				// Cell cell477 = row.createCell(5);
				// cell477.setCellStyle(my_style1);
				// cell477.setCellValue("Reference No");

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Transaction Dt");

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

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
				Cell cellAgentH = row.createCell(17);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedHeaderWithoutInvAmt(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean sOACustomerBean, boolean aedHeader) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);
			// System.out.println(" Condition 3 without invoice amt");
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("MLO");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO CATEGORY");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Type");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Company Type");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Payer Code");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Payer Name");

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Customer Code");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Customer Name");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("Transaction No");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Transaction Dt");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue(aedHeader ? "TOTAL(AED)" : "TOTAL(USD)");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("TC TOTAL");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Voyage");

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("POL");

				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("POD");

				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Sailing Dt");

				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Ageing days");

				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Sector");

				Cell cell18 = row.createCell(18);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Country");

				Cell cell19 = row.createCell(19);
				cell19.setCellStyle(my_style1);
				cell19.setCellValue("Payment Center");
				Cell cellAgentH = row.createCell(20);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			} else {
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Transaction No");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Transaction Dt");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue(aedHeader ? "TOTAL(AED)" : "TOTAL(USD)");

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("TC TOTAL");

				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("Voyage");

				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POL");

				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("POD");

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Sailing Dt");

				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Ageing days");

				Cell cell15 = row.createCell(15);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Sector");

				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("Country");

				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("Payment Center");
				Cell cellAgentH = row.createCell(18);
				cellAgentH.setCellStyle(my_style1);
				cellAgentH.setCellValue("Agent");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedHeaderFRIASeparate(HSSFSheet excelSheet, HSSFCellStyle my_style1,SOACustomerBean objSOACustomerBean) {
		boolean aed = "AED".equalsIgnoreCase(objSOACustomerBean.getCurrency());
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");*/
			
			//System.out.println("No 2 with invoice condition");		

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
				cell6.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

				Cell cell8 = row.createCell(10);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");
				
			    cell7 = row.createCell(11);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "FRIA TOTAL(AED)" : "FRIA TOTAL(USD)");

			    cell8 = row.createCell(12);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("FRIA TC TOTAL");

				Cell cell9 = row.createCell(13);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Voyage");

				Cell cell10 = row.createCell(14);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("POL");

				Cell cell11 = row.createCell(15);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("POD");

				Cell cell12 = row.createCell(16);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Sailing Dt");

				Cell cell13 = row.createCell(17);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ageing days");
				
				Cell cell14 = row.createCell(18);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("Sector");
				
				Cell cell15 = row.createCell(19);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("Country");
				
				Cell cell16 = row.createCell(20);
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
				cell6.setCellValue(aed ? "Invoice Amt(AED)" : "Invoice Amt(USD)");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "TOTAL(AED)" : "TOTAL(USD)");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("TC TOTAL");
				
				cell7 = row.createCell(9);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue(aed ? "FRIA TOTAL(AED)" : "FRIA TOTAL(USD)");

			    cell8 = row.createCell(10);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("FRIA TC TOTAL");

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
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	public void setExcelConsolidatedRowsFRIA(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0,dfriausd=0.0;String transactionno="";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);
 
				transactionno="";
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer != null && !payer.isEmpty()) {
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
				} else {
					cellsg0.setCellValue("");	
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
					
					
					if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){
					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));
					transactionno=checkNullValue(objSOACustomerBean.getTransactionNo());
					}
					else{
						Cell cellsg4 = rowsg.createCell(6);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));
						transactionno=checkNullValue(objSOACustomerBean.getReferenceNo());
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					if(transactionno.contains("BR") || transactionno.contains("AR")  || transactionno.contains("CR")) {
					
						Cell cellsg6 = rowsg.createCell(8);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(objSOACustomerBean.getTransactionAmount());
						
						Cell cellsg7 = rowsg.createCell(9);
						cellsg7.setCellStyle(my_style2);
						cellsg7.setCellValue(0);				
						
						Cell cellsg8 = rowsg.createCell(10);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(0);
						
						Cell cellsg81 = rowsg.createCell(11);
						cellsg81.setCellStyle(my_style2);
						cellsg81.setCellValue(objSOACustomerBean.getBalanceAmount());
						dfriausd =dfriausd+objSOACustomerBean.getBalanceAmount();
						
						Cell cellsg82 = rowsg.createCell(12);
						cellsg82.setCellStyle(my_style2);
						cellsg82.setCellValue(objSOACustomerBean.getTcAmount());
						
					}else {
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
						
						Cell cellsg81 = rowsg.createCell(11);
						cellsg81.setCellStyle(my_style2);
						cellsg81.setCellValue(0);
						
						Cell cellsg82 = rowsg.createCell(12);
						cellsg82.setCellStyle(my_style2);
						cellsg82.setCellValue(0);
					}

					Cell cellsg9 = rowsg.createCell(13);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(14);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(15);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(16);
						cellsg12.setCellStyle(cellDateStyle);
						cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg12 = rowsg.createCell(16);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}


					Cell cellsg13 = rowsg.createCell(17);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(18);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getService());
					
					Cell cellsg15 = rowsg.createCell(19);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getLocation());
					
					Cell cellsg16 = rowsg.createCell(20);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());
				}else{
					
					if(userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")){

					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));
					transactionno=checkNullValue(objSOACustomerBean.getTransactionNo());
					}
					else{
						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));
						transactionno=checkNullValue(objSOACustomerBean.getReferenceNo());
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					if(transactionno.contains("BR") || transactionno.contains("AR")) {
						
						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(objSOACustomerBean.getTransactionAmount());
						
						Cell cellsg7 = rowsg.createCell(7);
						cellsg7.setCellStyle(my_style2);
						cellsg7.setCellValue(0);				
						
						Cell cellsg8 = rowsg.createCell(8);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(0);
						
						Cell  cellsg18 = rowsg.createCell(9);
						cellsg18.setCellStyle(my_style2);
						cellsg18.setCellValue(objSOACustomerBean.getBalanceAmount());
						dfriausd =dfriausd+objSOACustomerBean.getBalanceAmount();
						
						Cell  cellsg28 = rowsg.createCell(10);
						cellsg28.setCellStyle(my_style2);
						cellsg28.setCellValue(objSOACustomerBean.getTcAmount());
						
					}else {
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
						
						Cell  cellsg18 = rowsg.createCell(9);
						cellsg18.setCellStyle(my_style2);
						cellsg18.setCellValue(0);
						
						Cell  cellsg82 = rowsg.createCell(10);
						cellsg82.setCellStyle(my_style2);
						cellsg82.setCellValue(0);
					}
					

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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());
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
				cell11.setCellValue(dfriausd);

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
				cell9.setCellValue(dfriausd);
				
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
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelConsolidatedRows(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, CellStyle cellDateStyle, SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd = 0.0;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*
				 * Cell cellsg0 = rowsg.createCell(0);
				 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
				 */

				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getCustomerName()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCustomerCategory()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer.equals("P")) {
					cellsg2.setCellValue("Prior Loading");
				}

				else if (payer.equals("D")) {
					cellsg2.setCellValue("Deposit Cheque");

				} else if (payer.equals("C")) {
					cellsg2.setCellValue("Credit");
				}
				// cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getPayerType()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg4 = rowsg.createCell(4);
				cellsg4.setCellStyle(my_style2);
				cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg5 = rowsg.createCell(5);
				cellsg5.setCellStyle(my_style2);
				cellsg5.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style3);
					cellsg6.setCellValue(objSOACustomerBean.getCustomerCode());

					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style3);
					cellsg7.setCellValue(objSOACustomerBean.getCustomerName());

					if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
						Cell cellsg8 = rowsg.createCell(8);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));
					} else {
						Cell cellsg8 = rowsg.createCell(8);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(cellDateStyle);
					cellsg9.setCellValue(date);

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getTransactionAmount());

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style2);
					cellsg11.setCellValue(objSOACustomerBean.getBalanceAmount());
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();

					Cell cellsg12 = rowsg.createCell(12);
					cellsg12.setCellStyle(my_style2);
					cellsg12.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style2);
					cellsg13.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style2);
					cellsg14.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg16 = rowsg.createCell(16);
						cellsg16.setCellStyle(cellDateStyle);
						cellsg16.setCellValue(saildate);
					} else {
						Cell cellsg16 = rowsg.createCell(16);
						cellsg16.setCellStyle(my_style3);
						cellsg16.setCellValue("");
					}

					Cell cellsg17 = rowsg.createCell(17);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg18 = rowsg.createCell(18);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getService());

					Cell cellsg19 = rowsg.createCell(19);
					cellsg19.setCellStyle(my_style3);
					cellsg19.setCellValue(objSOACustomerBean.getLocation());

					Cell cellsg20 = rowsg.createCell(20);
					cellsg20.setCellStyle(my_style3);
					cellsg20.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(21);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				} else {

					if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {

						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));
					} else {
						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(cellDateStyle);
					cellsg7.setCellValue(date);

					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getTransactionAmount());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getBalanceAmount());
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style2);
					cellsg11.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg12 = rowsg.createCell(12);
					cellsg12.setCellStyle(my_style2);
					cellsg12.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg14 = rowsg.createCell(14);
						cellsg12.setCellStyle(cellDateStyle);
						cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg14 = rowsg.createCell(14);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}

					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg16 = rowsg.createCell(16);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getService());

					Cell cellsg17 = rowsg.createCell(17);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getLocation());

					Cell cellsg18 = rowsg.createCell(18);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(19);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}

			// code added for total row

			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 */

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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

				Cell cell19 = row.createCell(19);
				cell19.setCellStyle(my_style1);

				Cell cell20 = row.createCell(20);
				cell20.setCellStyle(my_style1);

			} else {
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				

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
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedRowsWithoutInvAmt(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle, SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd = 0.0;
			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				/*
				 * Cell cellsg0 = rowsg.createCell(0);
				 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
				 */
				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getCustomerName()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCustomerCategory()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				String payer = checkNullValue(objSOACustomerBean.getPayerType());
				// System.out.println("payer  null chcek" );
				// System.out.println(payer );

				if (payer.equals("P")) {
					cellsg2.setCellValue("Prior Loading");
				}

				else if (payer.equals("D")) {
					cellsg2.setCellValue("Deposit Cheque");

				} else if (payer.equals("C")) {
					cellsg2.setCellValue("Credit");
				}

				// System.out.println("Comp Type" +
				// objSOACustomerBean.getCompanytype()) ;
				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg4 = rowsg.createCell(4);
				cellsg4.setCellStyle(my_style2);
				cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg5 = rowsg.createCell(5);
				cellsg5.setCellStyle(my_style2);
				cellsg5.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style3);
					cellsg6.setCellValue(objSOACustomerBean.getCustomerCode());

					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style3);
					cellsg7.setCellValue(objSOACustomerBean.getCustomerName());

					if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
						Cell cellsg8 = rowsg.createCell(8);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));
					} else {
						Cell cellsg8 = rowsg.createCell(8);
						cellsg8.setCellStyle(my_style2);
						cellsg8.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(cellDateStyle);
					cellsg9.setCellValue(date);

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getBalanceAmount());

					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style2);
					cellsg11.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg12 = rowsg.createCell(12);
					cellsg12.setCellStyle(my_style2);
					cellsg12.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style2);
					cellsg13.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg15 = rowsg.createCell(15);
						cellsg15.setCellStyle(cellDateStyle);
						cellsg15.setCellValue(saildate);
					} else {
						Cell cellsg15 = rowsg.createCell(15);
						cellsg15.setCellStyle(my_style3);
						cellsg15.setCellValue("");
					}

					Cell cellsg16 = rowsg.createCell(16);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg17 = rowsg.createCell(17);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getService());

					Cell cellsg18 = rowsg.createCell(18);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getLocation());

					Cell cellsg19 = rowsg.createCell(19);
					cellsg19.setCellStyle(my_style3);
					cellsg19.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(20);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				} else {

					if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {

						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));
					} else {
						Cell cellsg6 = rowsg.createCell(6);
						cellsg6.setCellStyle(my_style2);
						cellsg6.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));
					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(cellDateStyle);
					cellsg7.setCellValue(date);

					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
					cellsg8.setCellValue(objSOACustomerBean.getBalanceAmount());

					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style2);
					cellsg11.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg12 = rowsg.createCell(12);
					cellsg12.setCellStyle(my_style3);
					cellsg12.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
						Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg13 = rowsg.createCell(13);
						cellsg13.setCellStyle(cellDateStyle);
						cellsg13.setCellValue(saildate);
					} else {
						Cell cellsg13 = rowsg.createCell(13);
						cellsg13.setCellStyle(my_style3);
						cellsg13.setCellValue("");
					}

					Cell cellsg14 = rowsg.createCell(14);
					cellsg14.setCellStyle(my_style3);
					cellsg14.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getService());

					Cell cellsg16 = rowsg.createCell(16);
					cellsg16.setCellStyle(my_style3);
					cellsg16.setCellValue(objSOACustomerBean.getLocation());

					Cell cellsg17 = rowsg.createCell(17);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(18);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}

			// code added for total row

			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 */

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

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);

				Cell cell20 = row.createCell(10);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue(dTotalUsd);

				Cell cell16 = row.createCell(16);
				cell16.setCellStyle(my_style1);

				Cell cell17 = row.createCell(17);
				cell17.setCellStyle(my_style1);
			} else {
				Cell cell6 = row.createCell(8);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(dTotalUsd);

				Cell cell20 = row.createCell(6);
				cell20.setCellStyle(my_style1);
			}

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			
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

			Cell cell17 = row.createCell(17);
			cell17.setCellStyle(my_style1);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setAgewiseExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("MLO");
			 * 
			 * Cell cell1 = row.createCell(1); cell1.setCellStyle(my_style1);
			 * cell1.setCellValue("MLO CATEGORY");
			 */

			Cell cell2 = row.createCell(0);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Code");

			Cell cell3 = row.createCell(1);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Payer Name");

			Cell cell4 = row.createCell(2);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Total");

			Cell cell5 = row.createCell(3);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("0 - 30 days");

			Cell cell6 = row.createCell(4);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("30 - 45 days");

			Cell cell7 = row.createCell(5);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("45 - 60 days");

			Cell cell8 = row.createCell(6);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("60 - 99 days");

			Cell cell9 = row.createCell(7);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("100+ days");

			Cell cell10 = row.createCell(8);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Country");
			
			Cell cell11 = row.createCell(9);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Last Week Remittance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setAgewiseExcelHeaderPivot(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			Cell cell3 = row.createCell(0);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Customer Code");

			Cell cell31 = row.createCell(1);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("Customer Name");
			
			Cell cell4 = row.createCell(2);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Not past due");

			Cell cell5 = row.createCell(3);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("0 - 30 days");

			Cell cell6 = row.createCell(4);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("31 - 60 days");

			Cell cell7 = row.createCell(5);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("61 - 90 days");

			Cell cell8 = row.createCell(6);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("91 - 120 days");

			Cell cell9 = row.createCell(7);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("121-150 days");
			

			Cell cell91 = row.createCell(8);
			cell91.setCellStyle(my_style1);
			cell91.setCellValue("151-180 days");
			

			Cell cell20 = row.createCell(9);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("181-270 days");

			Cell cell21 = row.createCell(10);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("271-365 days");
			
			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Above 365 days");
			
			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Total");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setAgewiseUMQOtherServicesExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Team Name");*/

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sector");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Total");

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
			
			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Last Week Remittance");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setAgewiseExcelHeaderNew(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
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
			cell3.setCellValue("Total");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 15 days");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("16 - 30 days");
			
			cell5 = row.createCell(5);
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
			
			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Last Week Remittance");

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

	public void setExcelAgewiseRows(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0,collectedamount=0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));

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


				/*
				 * Cell cell0 = row.createCell(0);
				 * cell0.setCellStyle(my_style2);
				 * cell0.setCellValue(objReceivableAgewiseBean.
				 * getCustomerNameNew());
				 * 
				 * Cell cell1 = row.createCell(1);
				 * cell1.setCellStyle(my_style2);
				 * cell1.setCellValue(objReceivableAgewiseBean.
				 * getCustomerCategory());
				 */

				Cell cell2 = row.createCell(0);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objReceivableAgewiseBean.getCustomerCode());

				Cell cell3 = row.createCell(1);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(sCustomer));

				Cell cell4 = row.createCell(2);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell5 = row.createCell(3);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				Cell cell6 = row.createCell(4);				
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell7 = row.createCell(5);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();
				

				Cell cell8 = row.createCell(6);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();

				Cell cell9 = row.createCell(7);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				Cell cell10 = row.createCell(8);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(objReceivableAgewiseBean.getLocation());
				
				Cell cell11 = row.createCell(9);
				cell11.setCellStyle(my_style3);
				cell11.setCellValue(objReceivableAgewiseBean.getCollectedamount());
				collectedamount = collectedamount + objReceivableAgewiseBean.getCollectedamount();

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
			 * cell0.setCellValue(sno++);
			 */
			
			Cell cell16 = row.createCell(0);
			cell16.setCellStyle(my_style1);
			
			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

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
			
			Cell cell11 = row.createCell(9);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue(collectedamount);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelAgewiseRowsPivot(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 2, sno = 1;

		double not_past_due=0.0,dDays0to30 = 0.0, dDays31to60 = 0.0, dDays61to90 = 0.0, dDays91to120 = 0.0, dDays120to150 = 0.0, dDays151to180 = 0.0,dDays181to270=0.0,dDays271to365=0.0,dDaysabove365=0.0,dTotalBalance=0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));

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



				Cell cell3 = row.createCell(0);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objReceivableAgewiseBean.getCustomerCode())); 

				Cell cell31 = row.createCell(1);
				cell31.setCellStyle(my_style2);
				cell31.setCellValue(checkNullValue(sCustomer));

				
				Cell cell5 = row.createCell(2);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getNot_past_due());
				not_past_due = not_past_due + objReceivableAgewiseBean.getNot_past_due();
				
				Cell cell51 = row.createCell(3);
				cell51.setCellStyle(my_style3);
				cell51.setCellValue(objReceivableAgewiseBean.getAdays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getAdays0to30();

				Cell cell6 = row.createCell(4);				
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays31to60());
				dDays31to60 = dDays31to60 + objReceivableAgewiseBean.getDays31to60();

				Cell cell7 = row.createCell(5);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays61to90());
				dDays61to90 = dDays61to90 + objReceivableAgewiseBean.getDays61to90();
				

				Cell cell8 = row.createCell(6);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays91to120());
				dDays91to120 = dDays91to120 + objReceivableAgewiseBean.getDays91to120();

				Cell cell9 = row.createCell(7);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objReceivableAgewiseBean.getDays121to150());
				dDays120to150 = dDays120to150 + objReceivableAgewiseBean.getDays121to150();

				Cell cell10 = row.createCell(8);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(objReceivableAgewiseBean.getDays151to180());
				dDays151to180=dDays151to180+ objReceivableAgewiseBean.getDays151to180();
				
				Cell cell11 = row.createCell(9);
				cell11.setCellStyle(my_style3);
				cell11.setCellValue(objReceivableAgewiseBean.getDays181to270());
				dDays181to270 = dDays181to270 + objReceivableAgewiseBean.getDays181to270();
				
				Cell cell12 = row.createCell(10);
				cell12.setCellStyle(my_style3);
				cell12.setCellValue(objReceivableAgewiseBean.getDays271to365());
				dDays271to365 = dDays271to365 + objReceivableAgewiseBean.getDays271to365();
				
				Cell cell13 = row.createCell(11);
				cell13.setCellStyle(my_style3);
				cell13.setCellValue(objReceivableAgewiseBean.getDays365above());
				dDaysabove365 = dDaysabove365 + objReceivableAgewiseBean.getDays365above();
				
				
				Cell cell4 = row.createCell(12);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getNot_past_due()+objReceivableAgewiseBean.getAdays0to30()+objReceivableAgewiseBean.getDays31to60()+objReceivableAgewiseBean.getDays61to90()+objReceivableAgewiseBean.getDays91to120()+objReceivableAgewiseBean.getDays121to150()+objReceivableAgewiseBean.getDays151to180()+objReceivableAgewiseBean.getDays181to270()+objReceivableAgewiseBean.getDays271to365()+objReceivableAgewiseBean.getDays365above());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
			 * cell0.setCellValue(sno++);
			 */
			
	
			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));
			
			Cell cell121 = row.createCell(1);
			cell121.setCellStyle(my_style1);
			cell121.setCellValue("");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(not_past_due);

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays0to30);

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue(dDays31to60);

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue(dDays61to90);

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue(dDays91to120);

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue(dDays120to150);


			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style4);
			cell9.setCellValue(dDays151to180);
			
			Cell cell11 = row.createCell(9);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue(dDays181to270);
			
			
			Cell cell12 = row.createCell(10);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue(dDays271to365);
			
			
			
			Cell cell13 = row.createCell(11);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue(dDaysabove365);
			
			
			Cell cell14 = row.createCell(12);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue(not_past_due+dDays0to30+dDays31to60+dDays61to90+dDays91to120+dDays120to150+dDays151to180+dDays181to270+dDays271to365+dDaysabove365);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	public void setExcelAgewiseUMQOtherServicesRows(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0,collectedamount=0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));
			int index = 0;
			for (ReceivableAgewiseBean objReceivableAgewiseBean : lReceivableAgewiseList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 11; i++) {
					excelSheet.autoSizeColumn(i);
				}

				/*Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objReceivableAgewiseBean.getTeam());*/

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objReceivableAgewiseBean.getServiceName());
				
				if (index > 0) {
					if (lReceivableAgewiseList.get(index).getPayerCode().equals(lReceivableAgewiseList.get(index-1).getPayerCode())) {
						excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,2,2));
					}
				}
				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getPayerCode());

//				if (index > 0) {
//					if (lReceivableAgewiseList.get(index).getPayerCode().equals(lReceivableAgewiseList.get(index-1).getPayerCode()) && lReceivableAgewiseList.get(index).getPayerName().equals(lReceivableAgewiseList.get(index-1).getPayerName())) {
//						excelSheet.addMergedRegion(new CellRangeAddress(record-2,record-1,3,3));
//					}
//				}
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objReceivableAgewiseBean.getPayerName());

				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style3);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

				Cell cell5 = row.createCell(5);				
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();
				

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(objReceivableAgewiseBean.getLocation());
				
				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style3);
				cell10.setCellValue(objReceivableAgewiseBean.getCollectedamount());
				collectedamount = collectedamount + objReceivableAgewiseBean.getCollectedamount();

				index++;
			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
			 * cell0.setCellValue(sno++);
			 */

			/*Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);*/

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell11 = row.createCell(1);
			cell11.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(checkNullValue("Total"));

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue(dTotalBalance);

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
			
			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue(collectedamount);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelAgewiseRowsNew(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to15 = 0.0, dDays15to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0,collectedamount=0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));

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
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell41 = row.createCell(3);
				cell41.setCellStyle(my_style3);
				cell41.setCellValue(objReceivableAgewiseBean.getDays0to15());
				dDays0to15 = dDays0to15 + objReceivableAgewiseBean.getDays0to15();
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getDays16to30());
				dDays15to30 = dDays15to30 + objReceivableAgewiseBean.getDays16to30();

				Cell cell5 = row.createCell(5);
				
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objReceivableAgewiseBean.getDays30to45());
				dDays30to45 = dDays30to45 + objReceivableAgewiseBean.getDays30to45();

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style3);
				cell6.setCellValue(objReceivableAgewiseBean.getDays45to60());
				dDays45to60 = dDays45to60 + objReceivableAgewiseBean.getDays45to60();
				

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style3);
				cell7.setCellValue(objReceivableAgewiseBean.getDays60andabove());
				dDays60Above = dDays60Above + objReceivableAgewiseBean.getDays60andabove();

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objReceivableAgewiseBean.getDays100andabove());
				dDays100Above = dDays100Above + objReceivableAgewiseBean.getDays100andabove();

				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(objReceivableAgewiseBean.getLocation());
				
				Cell cell10 = row.createCell(10);
					cell10.setCellStyle(my_style3);
				cell10.setCellValue(objReceivableAgewiseBean.getCollectedamount());
				collectedamount = collectedamount + objReceivableAgewiseBean.getCollectedamount();

			}

			// code for total
			Row row = excelSheet.createRow((short) record++);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
			 * cell0.setCellValue(sno++);
			 */

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);

			Cell cell41 = row.createCell(3);
			cell41.setCellStyle(my_style1);
			cell41.setCellValue(dDays0to15);
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue(dDays15to30);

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
			
			cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue(collectedamount);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<SelectivityBean> getPaymentCentreList() {
		return objSoaCustomerDAO.getPaymentCentreList();
	}

	@Override
	public List<SOACustomerBean> getSOAConsolidatedReportPaymentCentre(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(objSOACustomerBean);
	}

	// Export Consolidated Excel if payment center
	@Override
	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, SOACustomerBean objSOACustomerBean) {

		List<SOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(objSOACustomerBean);
		applyAedIfNeeded(lSOAList, objSOACustomerBean);

		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

		if (objSOACustomerBean.getToDate() != "" && objSOACustomerBean.getToDate() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

		if (objSOACustomerBean.getFromDate() != null && objSOACustomerBean.getFromDate() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");

		objReceivableAgewiseBean.setPaymentCenter(objSOACustomerBean.getPaymentCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayer(objReceivableAgewiseBean);
		applyAedAgewiseIfNeeded(lReceivableAgewiseHdrList, objSOACustomerBean);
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
			HSSFSheet excelSheet = workbook.createSheet("SOA Customer");

			HSSFSheet excelSheet1 = workbook.createSheet("Age wise");

			HSSFSheet excelSheet2 = workbook.createSheet("GL-Balance");

			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			if ("C0003".equals(objSOACustomerBean.getCompanyCode())) {
				Row row = excelSheet.createRow((short) 0);
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(my_style);
				cell.setCellValue("Marsa Liner Shipping LLC");
				// System.out.println("first*************");
				excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
			} else {
				if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())) {
					if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {

						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("SOA CUSTOMER - Marsa Liner Shipping LLC");
						// System.out.println("second*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 18));
					} else {
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("SOA CUSTOMER - Marsa Liner Shipping LLC");
						// System.out.println("second*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 17));
					}
				} else {
					if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {

						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("SOA CUSTOMER - Marsa Liner Shipping LLC");
						// System.out.println("second*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 16));
					} else {
						Row row = excelSheet.createRow((short) 0);
						Cell cell = row.createCell((short) 0);
						cell.setCellStyle(my_style);
						cell.setCellValue("SOA CUSTOMER - Marsa Liner Shipping LLC");
						// System.out.println("second*************");
						excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
					}
				}
			}

			// set main header
			// setExcelMainConsolidatedHeader(excelSheet, my_style);

			// set header -Ref No included
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {
				setExcelConsolidatedHeaderWithREF_PC(excelSheet, my_style1, objSOACustomerBean);
			} else {
				setExcelConsolidatedHeaderWithREFPCOTHERS(excelSheet, my_style1, objSOACustomerBean);
			}

			// set excel agewise header
			setAgewiseExcelHeader(excelSheet1, my_style1);

			// set Data
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0001") || userDetails.getCompanyCode().equalsIgnoreCase("C0002")) {

				setExcelConsolidatedRowsREFPCWISE(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle, objSOACustomerBean);
			} else {
				setExcelConsolidatedRowsREFPCWISEOthers(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle, objSOACustomerBean);

			}

			setExcelAgewiseRows(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);

			// Added for Sedu Request
			setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);

			setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);

			for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			for (int i = 0; i < 20; i++) {
				excelSheet2.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelConsolidatedRowsREFPCWISE(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, CellStyle cellDateStyle, SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd = 0.0;
			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*
				 * Cell cellsg0 = rowsg.createCell(0);
				 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
				 */

				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer.equals("P")) {
					cellsg0.setCellValue("Prior Loading");
				}

				else if (payer.equals("D")) {
					cellsg0.setCellValue("Deposit Cheque");

				} else if (payer.equals("C")) {
					cellsg0.setCellValue("Credit");
				}
				// cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getCustomerCode());

					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getCustomerName());

					if (objSOACustomerBean.getReferenceNo().contains("GMIN") || objSOACustomerBean.getReferenceNo().contains("GSIN")) {

						Cell cellsg4 = rowsg.createCell(6);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));

						Cell cellsg41 = rowsg.createCell(7);
						cellsg41.setCellStyle(my_style2);
						cellsg41.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					} else {

						Cell cellsg4 = rowsg.createCell(6);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

						Cell cellsg41 = rowsg.createCell(7);
						cellsg41.setCellStyle(my_style2);
						cellsg41.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(8);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(20);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				} else {

					if (objSOACustomerBean.getReferenceNo().contains("GMIN") || objSOACustomerBean.getReferenceNo().contains("GSIN")) {

						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));

						Cell cellsg331 = rowsg.createCell(5);
						cellsg331.setCellStyle(my_style2);
						cellsg331.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					} else {

						Cell cellsg4 = rowsg.createCell(4);
						cellsg4.setCellStyle(my_style2);
						cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

						Cell cellsg331 = rowsg.createCell(5);
						cellsg331.setCellStyle(my_style2);
						cellsg331.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					}

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(6);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(18);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}

			// code added for total row

			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 */

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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

			} else {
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
	public boolean bulkMail(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		return objSoaCustomerDAO.bulkMail(objSOACustomerBean, request, response);
	}

	@Override
	public boolean bulkMail2(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		return objSoaCustomerDAO.bulkMail2(objSOACustomerBean, request, response);
	}

	@Override
	public boolean sendSOA(SOACustomerBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		return objSoaCustomerDAO.sendSOA(objSOACustomerBean, request, response);
	}

	@Override
	public List<SOACustomerBean> exportreceivable(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.exportreceivable(objSOACustomerBean);
	}

	@Override
	public List<SOACustomerBean> exportreceivablesheet2(SOACustomerBean objSOACustomerBean) {
		return objSoaCustomerDAO.exportreceivablesheet2(objSOACustomerBean);
	}

	@Override
	public boolean exportreceivableReport(String sFilePath, SOACustomerBean objSOACustomerBean) {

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
			setExcelHeaderRecEx(excelSheet, my_style1, my_style2, objSOACustomerBean);

			setExcelHeaderRecExSheet2(excelSheet1, my_style1, my_style2, objSOACustomerBean);

			// set Data
			setExcelRowsRecEx(excelSheet, my_style1, my_style2, my_style3, objSOACustomerBean);

			setExcelRowsRecExSheet2(excelSheet1, my_style1, my_style2, my_style3, objSOACustomerBean);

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
			try {
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0024","","RECEIVABLE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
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

	public void setExcelRowsRecEx(HSSFSheet excelSheet, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, SOACustomerBean sOACustomerBean) {
		int record = 5, sno = 1;
		try {
			List<SOACustomerBean> lSOAList = objSoaCustomerDAO.exportreceivable(sOACustomerBean);

			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}

				// Cell cell0 = row.createCell(0);
				// cell0.setCellStyle(my_style2);
				// cell0.setCellValue(sno++);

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

	public void setExcelHeaderRecEx(HSSFSheet excelSheet, HSSFCellStyle my_style1, HSSFCellStyle my_style2, SOACustomerBean objSOACustomerBean) {
		try {

			String sToDate = "";

			if (objSOACustomerBean.getToDate() != null && objSOACustomerBean.getToDate() != "") {
				sToDate = objSOACustomerBean.getToDate();
			} else {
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

			// Cell cell0 = row.createCell(0);
			// cell0.setCellStyle(my_style1);
			// cell0.setCellValue("Sl #");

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

	public void setExcelHeaderRecExSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style1, HSSFCellStyle my_style2, SOACustomerBean objSOACustomerBean) {
		try {

			String sToDate = "";

			if (objSOACustomerBean.getToDate() != null && objSOACustomerBean.getToDate() != "") {
				sToDate = objSOACustomerBean.getToDate();
			} else {
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				sToDate = sdf.format(new Date());
			}

			Row row1st = excelSheet1.createRow((short) 2); // Row 3//
			row1st.setHeight((short) 350);
			Cell cell1st = row1st.createCell((short) 0);
			cell1st.setCellStyle(my_style2);
			cell1st.setCellValue("Seller");

			Cell cell1st1 = row1st.createCell((short) 1);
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

			// Cell cell0 = row.createCell(0);
			// cell0.setCellStyle(my_style1);
			// cell0.setCellValue("Sl #");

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

	public void setExcelRowsRecExSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, SOACustomerBean sOACustomerBean) {
		int record = 5, sno = 1;

		try {
			List<SOACustomerBean> lSOAListsheet2 = objSoaCustomerDAO.exportreceivablesheet2(sOACustomerBean);
			for (SOACustomerBean objSOACustomerBean : lSOAListsheet2) {
				Row row = excelSheet1.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 8; i++) {
					excelSheet1.autoSizeColumn(i);
				}

				// Cell cell0 = row.createCell(0);
				// cell0.setCellStyle(my_style2);
				// cell0.setCellValue(sno++);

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
		// System.out.println("filepath" + sOutFile);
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

	// ///////////////////////

	public void setAgewiseExcelHeaderAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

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
	
	public void setAgewiseExcelHeaderTradesub(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			
			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Balance Amount");
			
			Cell cell31 = row.createCell(3);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("Credit Days");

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

			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void setAgewiseExcelHeaderTrade(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer Name");

			

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Balance Amount");
			
			Cell cell31 = row.createCell(3);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("Credit Days");

			Cell cell35 = row.createCell(4);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("Not Due");

			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("0 - 90 days");

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("91 - 180 days");

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("181 - 270 days");

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("271 - 365 days");

			Cell cell90 = row.createCell(9);
			cell90.setCellStyle(my_style1);
			cell90.setCellValue("Above 365 days");

		

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedHeaderAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean objSOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 * cell0.setCellValue("Sl #");
			 */

			// System.out.println("No 2 with invoice condition");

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

			if ("true".equalsIgnoreCase(objSOACustomerBean.getIsCustomer())) {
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
			} else {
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

	public void setExcelConsolidatedHeaderWithoutInvAmtAdrian(HSSFSheet excelSheet, HSSFCellStyle my_style1, SOACustomerBean sOACustomerBean) {
		try {

			Row row = excelSheet.createRow((short) 1);
			row.setHeight((short) 350);
			// System.out.println(" Condition 3 without invoice amt");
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

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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

				// Cell cell8 = row.createCell(10);
				// cell8.setCellStyle(my_style1);
				// cell8.setCellValue("TC TOTAL");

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

			} else {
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

				// Cell cell8 = row.createCell(8);
				// cell8.setCellStyle(my_style1);
				// cell8.setCellValue("TC TOTAL");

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

	public void setExcelConsolidatedRowsAdrian(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, CellStyle cellDateStyle, SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd = 0.0;
			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*
				 * Cell cellsg0 = rowsg.createCell(0);
				 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
				 */

				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer.equals("P")) {
					cellsg0.setCellValue("Prior Loading");
				}

				else if (payer.equals("D")) {
					cellsg0.setCellValue("Deposit Cheque");

				} else if (payer.equals("C")) {
					cellsg0.setCellValue("Credit");
				}
				// cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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
					Cell cellsg5 = rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					//
					// DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
					// Date date1 =
					// cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55 = rowsg.createCell(8);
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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());

					Cell cellrsg16 = rowsg.createCell(20);
					cellrsg16.setCellStyle(my_style3);
					cellrsg16.setCellValue(objSOACustomerBean.getAddress());
				} else {

					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					// DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
					// Date date1 =
					// cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55 = rowsg.createCell(6);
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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());

					Cell cellsg166 = rowsg.createCell(18);
					cellsg166.setCellStyle(my_style3);
					cellsg166.setCellValue(objSOACustomerBean.getAddress());
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}

			// code added for total row

			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 */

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

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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

			} else {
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

	public void setExcelAgewiseRowsAdrian(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays1to30 = 0.0, dDays31to60 = 0.0, dDays61to90 = 0.0, dDays91to120 = 0.0, dDays121to150 = 0.0, dDays151to180 = 0.0, dDays180Above = 0.0, dTotalBalance = 0.0, dTotalNotDue = 0.00;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));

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

				String payerGroup = "";
				String payerCode = "";
				if (objReceivableAgewiseBean.getPayerCode() != null) {
					payerCode = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Code, new Object[] { objReceivableAgewiseBean.getPayerCode() }, String.class);
					payerGroup = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Group, new Object[] { payerCode, objReceivableAgewiseBean.getPayerCode() }, String.class);
				}

				/*
				 * Cell cell0 = row.createCell(0);
				 * cell0.setCellStyle(my_style2); cell0.setCellValue(sno++);
				 */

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

				/*
				 * DecimalFormat df2 = new DecimalFormat( "#,###,###,##0.00" );
				 * double dd = 100.2397; double dd2dec = new
				 * Double(df1.format(objReceivableAgewiseBean.getDays30to45()));
				 */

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

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
			 * cell0.setCellValue(sno++);
			 */

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			Cell cell510 = row.createCell(2);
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
	
	
	public void setExcelAgewiseRowsTrade(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 2, sno = 1;

		double dDays1to30 = 0.0, dDays31to60 = 0.0, dDays61to90 = 0.0, dDays91to120 = 0.0, dDays121to150 = 0.0, dDays151to180 = 0.0, dDays180Above = 0.0, dTotalBalance = 0.0, dTotalNotDue = 0.00;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");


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

				String payerGroup = "";
				String payerCode = "";
				if (objReceivableAgewiseBean.getPayerCode() != null) {
					payerCode = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Code, new Object[] { objReceivableAgewiseBean.getPayerCode() }, String.class);
					payerGroup = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Group, new Object[] { payerCode, objReceivableAgewiseBean.getPayerCode() }, String.class);
				}

				

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getPayerCode());

				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objReceivableAgewiseBean.getPayerName());

				

				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();
				
				Cell cell31 = row.createCell(3);
				cell31.setCellStyle(my_style2);
				cell31.setCellValue(objReceivableAgewiseBean.getCreditdays());

				Cell cell53 = row.createCell(4);
				cell53.setCellStyle(my_style2);
				cell53.setCellValue(objReceivableAgewiseBean.getNotdue());
				dTotalNotDue = dTotalNotDue + objReceivableAgewiseBean.getNotdue();

				Cell cell45 = row.createCell(5);
				cell45.setCellStyle(my_style2);
				cell45.setCellValue(objReceivableAgewiseBean.getDays0to90());
				dDays1to30 = dDays1to30 + objReceivableAgewiseBean.getDays0to90();

		

				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(objReceivableAgewiseBean.getDays91to180());
				dDays31to60 = dDays31to60 + objReceivableAgewiseBean.getDays91to180();

				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(objReceivableAgewiseBean.getDays181to270());
				dDays61to90 = dDays61to90 + objReceivableAgewiseBean.getDays181to270();

				Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(objReceivableAgewiseBean.getDays271to365());
				dDays91to120 = dDays91to120 + objReceivableAgewiseBean.getDays271to365();

				Cell cell8 = row.createCell(9);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(objReceivableAgewiseBean.getDays365above());
				dDays180Above = dDays180Above + objReceivableAgewiseBean.getDays365above();

				

			}

			
			// code for total
			Row row = excelSheet.createRow(record++);

		

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);
			
			Cell cell21 = row.createCell(3);
			cell21.setCellStyle(my_style1);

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

		

			Cell cell89 = row.createCell(9);
			cell89.setCellStyle(my_style1);
			cell89.setCellValue(dDays180Above);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setExcelAgewiseRowsTradesub(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 2, sno = 1;

		double dDays1to30 = 0.0, dDays31to60 = 0.0, dDays61to90 = 0.0, dDays91to120 = 0.0, dDays121to150 = 0.0, dDays151to180 = 0.0, dDays180Above = 0.0, dTotalBalance = 0.0, dTotalNotDue = 0.00;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));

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

				String payerGroup = "";
				String payerCode = "";
				if (objReceivableAgewiseBean.getPayerCode() != null) {
					payerCode = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Code, new Object[] { objReceivableAgewiseBean.getPayerCode() }, String.class);
					payerGroup = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Group, new Object[] { payerCode, objReceivableAgewiseBean.getPayerCode() }, String.class);
				}

				/*
				 * Cell cell0 = row.createCell(0);
				 * cell0.setCellStyle(my_style2); cell0.setCellValue(sno++);
				 */

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getPayerCode());

				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objReceivableAgewiseBean.getPayerName());

				

				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();
				
				Cell cell31 = row.createCell(3);
				cell31.setCellStyle(my_style2);
				cell31.setCellValue(objReceivableAgewiseBean.getCreditdays());

				Cell cell53 = row.createCell(4);
				cell53.setCellStyle(my_style2);
				cell53.setCellValue(objReceivableAgewiseBean.getNotdue());
				dTotalNotDue = dTotalNotDue + objReceivableAgewiseBean.getNotdue();

				
				
				Cell cell45 = row.createCell(5);
				cell45.setCellStyle(my_style2);
				cell45.setCellValue(objReceivableAgewiseBean.getDays1to30());
				dDays1to30 = dDays1to30 + objReceivableAgewiseBean.getDays1to30();

				/*
				 * DecimalFormat df2 = new DecimalFormat( "#,###,###,##0.00" );
				 * double dd = 100.2397; double dd2dec = new
				 * Double(df1.format(objReceivableAgewiseBean.getDays30to45()));
				 */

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

				

			}

			// code for total
			
			Row row = excelSheet.createRow(record++);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style2);
			 * cell0.setCellValue(sno++);
			 */

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
			cell10.setCellStyle(my_style1);

			

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue(dTotalBalance);
			
			Cell cell211 = row.createCell(3);
			cell211.setCellStyle(my_style1);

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

			Cell cell78 = row.createCell(9);
			cell78.setCellStyle(my_style1);
			cell78.setCellValue(dDays121to150);

			Cell cell79 = row.createCell(10);
			cell79.setCellStyle(my_style1);
			cell79.setCellValue(dDays151to180);


			Cell cell89 = row.createCell(11);
			cell89.setCellStyle(my_style1);
			cell89.setCellValue(dDays180Above);

		

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelConsolidatedRowsWithoutInvAmtAdrian(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle, SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd = 0.0;
			for (SOACustomerBean objSOACustomerBean : lSOAList) {

				String payerGroup = "";
				String payerCode = "";
				if (objSOACustomerBean.getPayerCode() != null) {
					payerCode = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Code, new Object[] { objSOACustomerBean.getPayerCode() }, String.class);
					payerGroup = jdbcTemplate.queryForObject(SoaCustomerQueryUtil.Payer_Group, new Object[] { payerCode, objSOACustomerBean.getPayerCode() }, String.class);
				}

				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*
				 * Cell cellsg0 = rowsg.createCell(0);
				 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
				 */

				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = checkNullValue(objSOACustomerBean.getPayerType());
				// System.out.println("payer  null chcek" );
				// System.out.println(payer );

				if (payer.equals("P")) {
					cellsg0.setCellValue("Prior Loading");
				}

				else if (payer.equals("D")) {
					cellsg0.setCellValue("Deposit Cheque");

				} else if (payer.equals("C")) {
					cellsg0.setCellValue("Credit");
				}

				// System.out.println("Comp Type" +
				// objSOACustomerBean.getCompanytype()) ;
				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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

					// DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
					// Date date1 =
					// cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55 = rowsg.createCell(8);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objSOACustomerBean.getDuedate());

					Cell cellsg6 = rowsg.createCell(9);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());

					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();

					// Cell cellsg7 = rowsg.createCell(10);
					// cellsg7.setCellStyle(my_style2);
					// cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg14.setCellValue(objSOACustomerBean.getPaymentcentercountry());

					Cell cellsg15 = rowsg.createCell(17);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPaymentcentername());

					Cell cellsg156 = rowsg.createCell(18);
					cellsg156.setCellStyle(my_style2);
					cellsg156.setCellValue(objSOACustomerBean.getAddress());

				} else {
					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getTransactionNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
					cellsg5.setCellValue(date);

					// DateFormat cellsg55 = new SimpleDateFormat("dd-MM-yyyy");
					// Date date1 =
					// cellsg55.parse(objSOACustomerBean.getDuedate());
					Cell cell3sg55 = rowsg.createCell(6);
					cell3sg55.setCellStyle(cellDateStyle);
					cell3sg55.setCellValue(objSOACustomerBean.getDuedate());

					Cell cellsg6 = rowsg.createCell(7);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());

					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();

					// Cell cellsg7 = rowsg.createCell(8);
					// cellsg7.setCellStyle(my_style2);
					// cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg14.setCellValue(objSOACustomerBean.getPaymentcentercountry());

					Cell cellsg15 = rowsg.createCell(15);
					cellsg15.setCellStyle(my_style3);
					cellsg15.setCellValue(objSOACustomerBean.getPaymentcentername());

					Cell cellsg152 = rowsg.createCell(16);
					cellsg152.setCellStyle(my_style2);
					cellsg152.setCellValue(objSOACustomerBean.getAddress());

					Cell cellsg1575 = rowsg.createCell(17);
					cellsg1575.setCellStyle(my_style2);
					cellsg1575.setCellValue(objSOACustomerBean.getCustomerCode());

					Cell cellsg1595 = rowsg.createCell(18);
					cellsg1595.setCellStyle(my_style2);
					cellsg1595.setCellValue(objSOACustomerBean.getCustomerName());

					Cell cellsg1596 = rowsg.createCell(19);
					cellsg1596.setCellStyle(my_style2);
					cellsg1596.setCellValue(payerGroup);
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}

			// code added for total row

			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 */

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

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);

				Cell cell20 = row.createCell(9);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue(dTotalUsd);

				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style1);

				Cell cell17 = row.createCell(18);
				cell17.setCellStyle(my_style1);

			} else {
				Cell cell6 = row.createCell(7);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue(dTotalUsd);

				Cell cell20 = row.createCell(9);
				cell20.setCellStyle(my_style1);
			}

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			
			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);

			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);

			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);

			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);

			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style1);

			Cell cell15 = row.createCell(14);
			cell15.setCellStyle(my_style1);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Export Consolidated Excel if company wise
	@Override
	public boolean exportSOAconsolidatedReportAdrian(String sFilePath, SOACustomerBean objSOACustomerBean) {

		List<SOACustomerBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReportAdrian(objSOACustomerBean);
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

		if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

		if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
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

			HSSFSheet excelSheet2 = workbook.createSheet("GL-Balance");

			Row row = excelSheet.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(my_style);
			cell.setCellValue("Marsa Liner Shipping LLC");
			// System.out.println("fourth*************"
			// +objSOACustomerBean.getCompanyCode());
			excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 19));

			// set header
			setExcelConsolidatedHeaderWithoutInvAmtAdrian(excelSheet, my_style1, objSOACustomerBean);

			// set excel agewise header
			setAgewiseExcelHeaderAdrian(excelSheet1, my_style1);

			// set Data
			setExcelConsolidatedRowsWithoutInvAmtAdrian(workbook, excelSheet, lSOAList, my_style1, my_style2, my_style3, cellDateStyle, objSOACustomerBean);

			setExcelAgewiseRowsAdrian(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);
			// Added for Sedu Request
			setAgewiseHeaderGLbalanceSedu(excelSheet2, my_style1);

			setExcelAgewiseGLBalSedu(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);

			for (int i = 0; i < 19; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 19; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			for (int i = 0; i < 19; i++) {
				excelSheet2.autoSizeColumn(i);
			}
			// export excell
			String sFileUrl = writeExcelAdrian(workbook, sFilePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0024","","RECEIVABLE SOA");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	@Override
	public boolean exportCustomertrade1AgeWiseExcel(String sFilePath, SOACustomerBean objSOACustomerBean) {

		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

		if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

		if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");

		objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = objReceivableAgewiseDao.getReceivableAgewiseHdrPayertrade(objReceivableAgewiseBean);
		
		String Formcode = "F3645";
		String Exporttype=".xls";
		String ExportName="SOACustomer";
		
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


			HSSFSheet excelSheet1 = workbook.createSheet("Ageing report1");
			
			HSSFSheet excelSheet2 = workbook.createSheet("Ageing report2");

		
			Row row = excelSheet1.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(my_style);
			cell.setCellValue("Marsa Liner Shipping LLC DEBTORS AGEING REPORT AS OF "+objReceivableAgewiseBean.getToDate());
			// System.out.println("fourth*************"
			// +objSOACustomerBean.getCompanyCode());
			excelSheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 9));
			
			Row row11 = excelSheet2.createRow((short) 0);
			Cell cell1 = row11.createCell((short) 0);
			cell1.setCellStyle(my_style);
			cell1.setCellValue("Marsa Liner Shipping LLC DEBTORS AGEING REPORT AS OF "+objReceivableAgewiseBean.getToDate());
			// System.out.println("fourth*************"
			// +objSOACustomerBean.getCompanyCode());
			excelSheet2.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 11));
			
			// set excel agewise header
			setAgewiseExcelHeaderTrade(excelSheet1, my_style1);
			setAgewiseExcelHeaderTradesub(excelSheet2, my_style1);

			// set Data

			setExcelAgewiseRowsTrade(excelSheet1, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);
			setExcelAgewiseRowsTradesub(excelSheet2, lReceivableAgewiseHdrList, my_style1, my_style2, my_style3, my_style4);

			// Added for Sedu Request
			

			

			/*for (int i = 0; i < 8; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 10; i++) {
				excelSheet2.autoSizeColumn(i);
			}*/

			
			// export excell
			String sFileUrl = writeExcelTrade(workbook, sFilePath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				SOACustomerBean beanLog = new SOACustomerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0024","","EXPORT TRADE DEBT AGEWISE EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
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
		// System.out.println("filepath" + sOutFile);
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

	public void setExcelConsolidatedRowsREFPCWISEOthers(HSSFWorkbook workbook, HSSFSheet excelSheet, List<SOACustomerBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle, SOACustomerBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd = 0.0;
			for (SOACustomerBean objSOACustomerBean : lSOAList) {
				Row rowsg = excelSheet.createRow((short) record++);
				rowsg.setHeight((short) 350);

				/*
				 * Cell cellsg0 = rowsg.createCell(0);
				 * cellsg0.setCellStyle(my_style2); cellsg0.setCellValue(sno++);
				 */

				Cell cellsg0 = rowsg.createCell(0);
				cellsg0.setCellStyle(my_style2);
				String payer = objSOACustomerBean.getPayerType();
				if (payer.equals("P")) {
					cellsg0.setCellValue("Prior Loading");
				}

				else if (payer.equals("D")) {
					cellsg0.setCellValue("Deposit Cheque");

				} else if (payer.equals("C")) {
					cellsg0.setCellValue("Credit");
				}
				// cellsg0.setCellValue(checkNullValue(objSOACustomerBean.getPayerType()));

				Cell cellsg1 = rowsg.createCell(1);
				cellsg1.setCellStyle(my_style2);
				cellsg1.setCellValue(checkNullValue(objSOACustomerBean.getCompanytype()));

				Cell cellsg2 = rowsg.createCell(2);
				cellsg2.setCellStyle(my_style2);
				cellsg2.setCellValue(checkNullValue(objSOACustomerBean.getPayerCode()));

				Cell cellsg3 = rowsg.createCell(3);
				cellsg3.setCellStyle(my_style2);
				cellsg3.setCellValue(checkNullValue(objSOACustomerBean.getPayerName()));

				if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
					Cell cellsg17 = rowsg.createCell(4);
					cellsg17.setCellStyle(my_style3);
					cellsg17.setCellValue(objSOACustomerBean.getCustomerCode());

					Cell cellsg18 = rowsg.createCell(5);
					cellsg18.setCellStyle(my_style3);
					cellsg18.setCellValue(objSOACustomerBean.getCustomerName());

					Cell cellsg4 = rowsg.createCell(6);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(7);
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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(19);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				} else {

					Cell cellsg4 = rowsg.createCell(4);
					cellsg4.setCellStyle(my_style2);
					cellsg4.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));

					// Cell cellsg331= rowsg.createCell(5);
					// cellsg331.setCellStyle(my_style2);
					// cellsg331.setCellValue(checkNullValue(objSOACustomerBean.getReferenceNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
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
					if (objSOACustomerBean.getSailingDate() != null && !"".equals(objSOACustomerBean.getSailingDate())) {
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
					cellsg16.setCellValue(objSOACustomerBean.getPaymentcentername());
					Cell cellAgent = rowsg.createCell(17);
					cellAgent.setCellStyle(my_style3);
					cellAgent.setCellValue(checkNullValue(objSOACustomerBean.getAgentName()));
				}

				// excelSheet.setRowGroupCollapsed(firstSgRow, true);
			}

			// code added for total row

			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);

			/*
			 * Cell cell0 = row.createCell(0); cell0.setCellStyle(my_style1);
			 */

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);

			if ("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())) {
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

			} else {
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
				
				Cell cell17 = row.createCell(18);
				cell17.setCellStyle(my_style1);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelAgewiseGLBalSedu(HSSFSheet excelSheet, List<ReceivableAgewiseBean> lReceivableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4) {
		int record = 1, sno = 1;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0;
		double dgrossTotal = 0.0, dnetTotal = 0.0, dfriaTotal = 0.0;

		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			// System.out.println(df1.format(1234567));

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

			Cell cell10 = row.createCell(1);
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
	public synchronized List<ReceivableAgewiseBean> getCustomerOutstandingRpt(ReceivableAgewiseBean objReceivableAgewiseBean) {
		return objReceivableAgewiseDao.getConsolidatedCustomerOutstandAgewiseList(objReceivableAgewiseBean);
	}
	
	@Override
	public synchronized boolean exportCustomerOutstandingRpt(String sFilePath, SOACustomerBean objSOACustomerBean) {
		List<ReceivableAgewiseBean> payerGroupAgewiseListFinal = new ArrayList<>();
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();

		if (objSOACustomerBean.getToDate().trim() != "" && objSOACustomerBean.getToDate().trim() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));

		if (objSOACustomerBean.getFromDate().trim() != null && objSOACustomerBean.getFromDate().trim() != "")
			objReceivableAgewiseBean.setFromDate(objSOACustomerBean.getFromDate());
		else
			objReceivableAgewiseBean.setFromDate("");

		objReceivableAgewiseBean.setCompanyCode(objSOACustomerBean.getCompanyCode());
		objReceivableAgewiseBean.setCustomerCode(objSOACustomerBean.getCustomerCode());
		objReceivableAgewiseBean.setPayerCode(objSOACustomerBean.getPayerCode());
		objReceivableAgewiseBean.setCountryCode(objSOACustomerBean.getCountryCode());
		objReceivableAgewiseBean.setLimit(objSOACustomerBean.getLimit());

		if (objSOACustomerBean.getExpFlag() == null)
			objSOACustomerBean.setExpFlag("G");

		objReceivableAgewiseBean.setExpFlag(objSOACustomerBean.getExpFlag());
		
		String Formcode = "F3645";
		String Exporttype=".xls";
		String ExportName="SOACustomer";
		
		
		try {
			
			payerGroupAgewiseListFinal = objReceivableAgewiseDao.getConsolidatedCustomerOutstandAgewiseList(objReceivableAgewiseBean);
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			DataFormat format = workbook.createDataFormat();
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
			my_style1.setDataFormat(format.getFormat("#,###,###,##0"));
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
			my_style2.setDataFormat(format.getFormat("#,###,###,##0"));

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(format.getFormat("#,###,###,##0"));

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

			HSSFSheet excelSheet4 = null;
			excelSheet4 = workbook.createSheet("Age wise Payer Group");
			excelSheet4.setZoom(4, 5);
			excelSheet4.setFitToPage(true);
			excelSheet4.createFreezePane(0, 1);

			setExcelAgewiseCustomerOutStanding(excelSheet4, payerGroupAgewiseListFinal, my_style1, my_style2, my_style3, my_style4, cellDateStyle);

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
				ReceivableAgewiseBean beanLog = new ReceivableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3645","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	
	public void setExcelAgewiseCustomerOutStanding(HSSFSheet excelSheet,  List<ReceivableAgewiseBean> payerGroupAgewiseListFinal, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, HSSFCellStyle my_style4, CellStyle cellDateStyle) {
		int record = 1, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;

		double dDays0to30 = 0.0, dDays30to45 = 0.0, dDays45to60 = 0.0, dDays60Above = 0.0, dDays100Above = 0.0, dTotalBalance = 0.0,dcollectedAmt=0.0;
		try {

			DecimalFormat df1 = new DecimalFormat("#,###,###,##0");

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Code");
			
			cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Name");
			 
			cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Balance Amount");

			cell1 = row.createCell(3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("0 - 30 days");

			cell1 = row.createCell(4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("30 - 45 days");

			cell1 = row.createCell(5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("45 - 60 days");

			cell1 = row.createCell(6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("60 - 99 days");

			cell1 = row.createCell(7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("100+ days");
			
			cell1 = row.createCell(8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Collected Amount");
			
			cell1 = row.createCell(9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Payer Country");
			
			cell1 = row.createCell(10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("company");

			// System.out.println(df1.format(1234567));
			for (int i = 0; i < 22; i++) {
				excelSheet.autoSizeColumn(i);
			}
			for (ReceivableAgewiseBean objReceivableAgewiseBean : payerGroupAgewiseListFinal) {
				row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				
				cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getPayergroupcode());
				
				cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objReceivableAgewiseBean.getPayergroupname());
				
				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style3);
				cell3.setCellValue(objReceivableAgewiseBean.getBalanceAmount());
				dTotalBalance = dTotalBalance + objReceivableAgewiseBean.getBalanceAmount();

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objReceivableAgewiseBean.getDays0to30());
				dDays0to30 = dDays0to30 + objReceivableAgewiseBean.getDays0to30();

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
				
				Cell cell9= row.createCell(8);
				cell9.setCellStyle(my_style3);
				cell9.setCellValue(objReceivableAgewiseBean.getCollectedamount());
				dcollectedAmt=dcollectedAmt+objReceivableAgewiseBean.getCollectedamount();
				
				Cell cell10= row.createCell(9);
				cell10.setCellStyle(my_style3);
				cell10.setCellValue(objReceivableAgewiseBean.getCountryname());
				
				Cell cell11= row.createCell(10);
				cell11.setCellStyle(my_style3);
				cell11.setCellValue(objReceivableAgewiseBean.getCompany());
				
				
			}
			// code for total
			row = excelSheet.createRow((short) record++);

			cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue(checkNullValue("Total"));

			Cell cell10 = row.createCell(1);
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
			cell9.setCellStyle(my_style1);
			cell9.setCellValue(dcollectedAmt);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
