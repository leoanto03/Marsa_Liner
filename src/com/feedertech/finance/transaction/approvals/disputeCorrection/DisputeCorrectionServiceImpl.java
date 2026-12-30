package com.feedertech.finance.transaction.approvals.disputeCorrection;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.reports.receivable.SOACustomerBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseDao;

@Service
public class DisputeCorrectionServiceImpl implements DisputeCorrectionService {

	@Autowired
	private DisputeCorrectionDAO objSoaCustomerDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	ReceivableAgewiseDao objReceivableAgewiseDao;

	@Override
	public List<DisputeCorrectionBean> getList() {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getList();
	}

	@Override
	public List<DisputeCorrectionDTO> getCustomerDetail(DisputeCorrectionDTO objSoaCustomerDTO) {
		return objSoaCustomerDAO.getCustomerDetail(objSoaCustomerDTO);
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		return objSoaCustomerDAO.getCompanyList();
	}

	
	@Override
	public List<DisputeCorrectionBean> getSOACustomerDtlReport(DisputeCorrectionBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOACustomerDtlReport(objSOACustomerBean);
	}

	//Export Excel
	@Override
	public boolean exportSOACustomerReport(String sFilePath, DisputeCorrectionBean objSOACustomerBean) {
		
		
		String Formcode = "F3538";
		String Exporttype=".xls";
		String ExportName="SOA Customer";

		List<DisputeCorrectionBean> lSOAList = objSoaCustomerDAO.getSOACustomerDtlReport(objSOACustomerBean);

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
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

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
		cell.setCellValue("SOA Customer");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeader1(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 16));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SOA Customer");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1,DisputeCorrectionBean objSOACustomerBean) {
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

	public void setExcelRows(HSSFSheet excelSheet, List<DisputeCorrectionBean> lSOAList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,DisputeCorrectionBean sOACustomerBean) {
		int record = 3, sno = 1;
		int lastRow = 0;
		double dTotalBalance =0.0;
		try {

			for (DisputeCorrectionBean objSOACustomerBean : lSOAList) {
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
					cell13.setCellValue(objSOACustomerBean.getPaymentCenterName());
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
					cell12.setCellValue(objSOACustomerBean.getBalanceAmount());
	
					Cell cell13 = row.createCell(14);
					cell13.setCellStyle(my_style3);
					cell13.setCellValue(objSOACustomerBean.getPaymentCenterName());
				}
				
				dTotalBalance += objSOACustomerBean.getBalanceAmount();

				if (objSOACustomerBean.getlDetailList().size() > 0) {
					for (DisputeCorrectionBean objSOACustomerDtlBean : objSOACustomerBean.getlDetailList()) {
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);

						Cell cellsg0 = rowsg.createCell(0);
						cellsg0.setCellStyle(my_style2);
						cellsg0.setCellValue(sno++);

						rowsg.createCell(1).setCellStyle(my_style2);
						rowsg.createCell(2).setCellStyle(my_style2);
						
						if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
							rowsg.createCell(3).setCellStyle(my_style2);
							rowsg.createCell(4).setCellStyle(my_style2);
							
							Cell cellsg3 = rowsg.createCell(5);
							cellsg3.setCellStyle(my_style2);
							cellsg3.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionNo()));

							Cell cellsg4 = rowsg.createCell(6);
							cellsg4.setCellStyle(my_style2);
					//		cellsg4.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionDate()));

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
						//	cellsg10.setCellValue(objSOACustomerDtlBean.getVoyage());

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
							//cellsg4.setCellValue(checkNullValue(objSOACustomerDtlBean.getTransactionDate()));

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
						//	cellsg10.setCellValue(objSOACustomerDtlBean.getVoyage());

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
			if("true".equalsIgnoreCase(sOACustomerBean.getIsCustomer())){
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
	public List<SelectivityBean> getSOAConsolidatedReport(String type,String invoNo) {
		return objSoaCustomerDAO.getSOAConsolidatedReport(type,invoNo);
	}

	@Override
	public List<DisputeCorrectionBean> getSOAConsolidatedReportIws(DisputeCorrectionBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportIws(objSOACustomerBean);
	}

	@Override
	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentreIws(DisputeCorrectionBean objSOACustomerBean) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentreIws(objSOACustomerBean);
	}
	
	
	
	@Override
	public List<SelectivityBean> departmentList() {
		return objSoaCustomerDAO.departmentList();
	}
	
	@Override
	public List<SelectivityBean> departmentListforCNReq() {
		return objSoaCustomerDAO.departmentListforCNReq();
	}
	
	@Override
	public List<SelectivityBean> createdByList() {
		return objSoaCustomerDAO.createdByList();
	}
	
	@Override
	public List<SelectivityBean> assigneeList() {
		return objSoaCustomerDAO.assigneeList();
	}

	//Export Consolidated Excel if company wise
	@Override
	public boolean exportSOAconsolidatedReport(String sFilePath, DisputeCorrectionBean objSOACustomerBean) {
		return false;/*

		List<DisputeCorrectionBean> lSOAList = objSoaCustomerDAO.getSOAConsolidatedReport(objSOACustomerBean);
		ReceivableAgewiseBean objReceivableAgewiseBean = new ReceivableAgewiseBean();
		
		if(objSOACustomerBean.getToDate() !="" && objSOACustomerBean.getToDate() != null)
			objReceivableAgewiseBean.setToDate(objSOACustomerBean.getToDate());			
		else
			objReceivableAgewiseBean.setToDate(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
		
		if(objSOACustomerBean.getFromDate() != null && objSOACustomerBean.getFromDate() != "")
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
					cell.setCellValue("MARSALINER SHIPPING PTE LTD");
					System.out.println("first*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				else{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("MARSALINER OCEAN SHIPPING LLC");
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
					cell.setCellValue("MARSALINER SHIPPING PTE LTD");
					System.out.println("third*************");
					excelSheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));
				}
				else{
					Row row = excelSheet.createRow((short) 0);
					Cell cell = row.createCell((short) 0);
					cell.setCellStyle(my_style);
					cell.setCellValue("MARSALINER OCEAN SHIPPING LLC");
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
	*/}

	public void setExcelMainConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SOA Customer");
		cell.setCellStyle(my_style);
	}

	public void setExcelConsolidatedHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1,DisputeCorrectionBean objSOACustomerBean) {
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

	public void setExcelConsolidatedHeaderWithoutInvAmt(HSSFSheet excelSheet, HSSFCellStyle my_style1,DisputeCorrectionBean sOACustomerBean) {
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
	
	public void setExcelConsolidatedRows(HSSFWorkbook workbook, HSSFSheet excelSheet, List<DisputeCorrectionBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,DisputeCorrectionBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (DisputeCorrectionBean objSOACustomerBean : lSOAList) {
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
				//	Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
				//	cellsg5.setCellValue(date);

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
				//	cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(13);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
				//		Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(14);
						cellsg12.setCellStyle(cellDateStyle);
					//	cellsg12.setCellValue(saildate);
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
				//	Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5= rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
				//	cellsg5.setCellValue(date);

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
				//	cellsg9.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style2);
					cellsg10.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg11 = rowsg.createCell(11);
					cellsg11.setCellStyle(my_style3);
					cellsg11.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
					//	Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg12 = rowsg.createCell(12);
						cellsg12.setCellStyle(cellDateStyle);
				//		cellsg12.setCellValue(saildate);
					} else {
						Cell cellsg12 = rowsg.createCell(12);
						cellsg12.setCellStyle(my_style3);
						cellsg12.setCellValue("");
					}


					Cell cellsg13 = rowsg.createCell(13);
					cellsg13.setCellStyle(my_style3);
					cellsg13.setCellValue(objSOACustomerBean.getAgeInDays());

					Cell cellsg14 = rowsg.createCell(4);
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
	
	public void setExcelConsolidatedRowsWithoutInvAmt(HSSFWorkbook workbook, HSSFSheet excelSheet, List<DisputeCorrectionBean> lSOAList, HSSFCellStyle my_style1,
			HSSFCellStyle my_style2, HSSFCellStyle my_style3, CellStyle cellDateStyle,DisputeCorrectionBean sOACustomerBean) {
		int record = 2, sno = 1;
		try {
			double dTotalUsd=0.0;
			for (DisputeCorrectionBean objSOACustomerBean : lSOAList) {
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
				//	Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(7);
					cellsg5.setCellStyle(cellDateStyle);
				//	cellsg5.setCellValue(date);
					
					Cell cellsg6 = rowsg.createCell(8);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(9);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(10);
					cellsg8.setCellStyle(my_style2);
			//		cellsg8.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(11);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(12);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
				//		Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg11 = rowsg.createCell(13);
						cellsg11.setCellStyle(cellDateStyle);
					//	cellsg11.setCellValue(saildate);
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
		//			Date date = format.parse(objSOACustomerBean.getTransactionDate());
					Cell cellsg5 = rowsg.createCell(5);
					cellsg5.setCellStyle(cellDateStyle);
				//	cellsg5.setCellValue(date);
					
					Cell cellsg6 = rowsg.createCell(6);
					cellsg6.setCellStyle(my_style2);
					cellsg6.setCellValue(objSOACustomerBean.getBalanceAmount());
					
					dTotalUsd = dTotalUsd + objSOACustomerBean.getBalanceAmount();
				
					Cell cellsg7 = rowsg.createCell(7);
					cellsg7.setCellStyle(my_style2);
					cellsg7.setCellValue(objSOACustomerBean.getTcAmount());

					Cell cellsg8 = rowsg.createCell(8);
					cellsg8.setCellStyle(my_style2);
				//	cellsg8.setCellValue(objSOACustomerBean.getVoyage());

					Cell cellsg9 = rowsg.createCell(9);
					cellsg9.setCellStyle(my_style2);
					cellsg9.setCellValue(objSOACustomerBean.getPol());

					Cell cellsg10 = rowsg.createCell(10);
					cellsg10.setCellStyle(my_style3);
					cellsg10.setCellValue(objSOACustomerBean.getPod());

					DateFormat sailingformat = new SimpleDateFormat("dd-MM-yyyy");
					if (objSOACustomerBean.getSailingDate() != null && ! "".equals(objSOACustomerBean.getSailingDate())) {
					//	Date saildate = sailingformat.parse(objSOACustomerBean.getSailingDate());
						Cell cellsg11 = rowsg.createCell(11);
						cellsg11.setCellStyle(cellDateStyle);
					//	cellsg11.setCellValue(saildate);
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
	public List<DisputeCorrectionBean> getSOAConsolidatedReportPaymentCentre( String invoiceNumber,String invoiceType) {
		return objSoaCustomerDAO.getSOAConsolidatedReportPaymentCentre(invoiceNumber,invoiceType);
	}

	
	
	@Override
	public boolean sendSOA(DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request,HttpServletResponse response) {
		return objSoaCustomerDAO.sendSOA(objSOACustomerBean,request,response);
	}

	
	@Override
	public boolean exportSOAconsolidatedReportPaymentCentre(String sFilePath, DisputeCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void exportSOAconsolidatedReport(String path, SOACustomerBean objSOA) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public boolean bulkMailcheck(DisputeCorrectionBean objSOACustomerBean,HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.bulkMailCheck(objSOACustomerBean,request,response);
	}
	@Override
	public boolean replyMail(DisputeCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.replyMail(objSOACustomerBean);
	}

	@Override
	public DisputeCorrectionResultBean save(DisputeCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.save(objSOACustomerBean);
	}

	

	@Override
	public DisputeCorrectionBean getAccountHeadValues(String disputeId) throws Exception {
		return objSoaCustomerDAO.getAccountHeadValues(disputeId);
	}
	
	@Override
	public DisputeCorrectionBean cnrequest(String disputeId) throws Exception {
		return objSoaCustomerDAO.cnrequest(disputeId);
	}


	@Override
	public boolean update(DisputeCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.update(objSOACustomerBean);
	}

	@Override
	public List<DisputeCorrectionBean> getSOACustomerReport(DisputeCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<DisputeCorrectionBean> searchByFilter(DisputeCorrectionBean res) throws Exception {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.searchByFilter(res);
	}

	
	@Override
	public List<DisputeCorrectionBean> searchByFilter1(String status,String department,String createdBy) throws Exception {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.searchByFilter1( status,department,createdBy);
	}
	
	@Override
	public List<DisputeCorrectionBean> getViewData(String department) throws Exception {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getViewData(department);
	}
	

	@Override
	public void insertFiles(String disputeId, String originalFilename, String filepath) {
		// TODO Auto-generated method stub
		objSoaCustomerDAO.insertFiles(disputeId, originalFilename, filepath);
	}

	@Override
	public List<SelectivityBean> caNumList() {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.caNumList();
	}

	
	}
