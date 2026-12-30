package com.feedertech.reports.finance.payableAgewise;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;


@Service
public class PayableAgewiseServiceImpl implements PayableAgewiseService {

	@Autowired
	PayableAgewiseDao objPayableAgewiseDao;

	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<PayableAgewiseBean> getPayableAgewiseHdr(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		return objPayableAgewiseDao.getPayableAgewiseHdr(objPayableAgewiseBean);
	}

	@Override
	public List<PayableAgewiseBean> getApAgewiseDtl(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		return objPayableAgewiseDao.getPayableAgewiseDtl(objPayableAgewiseBean);
	}

	@Override
	public boolean exportAPAgewiseExcel(String sFilePath, PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		System.out.println("the exportexcel start date:" + dateTimeFormat.format(new Date()));
		
		List<PayableAgewiseBean> lPayableAgewiseList = objPayableAgewiseDao.getAccountPayableList(objPayableAgewiseBean);
		
		List<PayableAgewiseBean> lPayableAgewiseListdtl = objPayableAgewiseDao.getAccountPayableListDtl(objPayableAgewiseBean);

		// Without Zero: the header list is already filtered, so keep only the
		// breakup rows of suppliers that survived it (plus any TOTAL row)
		if (Boolean.FALSE.equals(objPayableAgewiseBean.getWithZero())) {
			java.util.Set<String> keptSuppliers = new java.util.HashSet<>();
			for (PayableAgewiseBean hdr : lPayableAgewiseList) {
				keptSuppliers.add(hdr.getSupplierCode());
			}
			List<PayableAgewiseBean> lFilteredDtl = new java.util.ArrayList<>();
			for (PayableAgewiseBean dtl : lPayableAgewiseListdtl) {
				if ("TOTAL".equalsIgnoreCase(dtl.getSupplierCode()) || keptSuppliers.contains(dtl.getSupplierCode())) {
					lFilteredDtl.add(dtl);
				}
			}
			lPayableAgewiseListdtl = lFilteredDtl;
		}

		String Formcode = "F0336";
		String Exporttype=".xls";
		String ExportName="AccountPayable";
		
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
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			
			// Create a blank sheet
	        HSSFSheet excelSheet = workbook.createSheet("Payable Agewise");
			
			HSSFSheet excelSheet1 = workbook.createSheet("Payable Agewise Break Up");

			boolean isAed = isAedReq(objPayableAgewiseBean);

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set main header -sheet 2
		    setExcelMainHeaderSheet2(excelSheet1, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1, isAed);

			// set header-sheet 2
			setExcelHeaderSheet2(excelSheet1, my_style1, isAed);

			// set Data
			setExcelRows(excelSheet, lPayableAgewiseList, my_style1, my_style2, my_style3,objPayableAgewiseBean);

			// set Data - sheet 2
			setExcelRowsSheet2(excelSheet1, lPayableAgewiseListdtl, my_style1, my_style2, my_style3,objPayableAgewiseBean);


			System.out.println("the exportexcel end date:" + dateTimeFormat.format(new Date()));


			for (int i = 0; i < 11; i++) {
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
			try {
				PayableAgewiseBean beanLog = new PayableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0336","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	
	@Override
	public boolean exportAPAgewiseExcelnew(String sFilePath, PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		List<PayableAgewiseBean> lPayableAgewiseList = objPayableAgewiseDao.getAccountPayableListnew(objPayableAgewiseBean);
		
		
		String Formcode = "F0336";
		String Exporttype=".xls";
		String ExportName="AccountPayable";
		
		try {
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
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
			XSSFCellStyle my_style1 = workbook.createCellStyle();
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
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			// Create a blank sheet
	        XSSFSheet excelSheet = workbook.createSheet("Unallocated_inv_Payable_Agewise");
			
			XSSFSheet excelSheet1 = workbook.createSheet("Unallocated_Payable_Agewise_Bk_Up");

			boolean isAed = isAedReq(objPayableAgewiseBean);

			// set main header
			setExcelMainHeadernew(excelSheet, my_style);

			// set main header -sheet 2
		    setExcelMainHeaderSheet2new(excelSheet1, my_style);

			// set header
			setExcelHeadernew(excelSheet, my_style1, isAed);

			// set header-sheet 2
			setExcelHeaderSheet2new(excelSheet1, my_style1, isAed);

			// set Data
			setExcelRowsnew(excelSheet, lPayableAgewiseList, my_style1, my_style2, my_style3, isAed);

			// set Data - sheet 2
			setExcelRowsSheet2new(excelSheet1, lPayableAgewiseList, my_style1, my_style2, my_style3,objPayableAgewiseBean);



			for (int i = 0; i < 11; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcelnew(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);	
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				PayableAgewiseBean beanLog = new PayableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0336","","Unallocated invoice Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Payable Agewise");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeadernew(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Unallocated Invoices Payable Agewise");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style) {
		Row row = excelSheet1.createRow((short) 0);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 11));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Payable Agewise");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderSheet2new(XSSFSheet excelSheet1, XSSFCellStyle my_style) {
		Row row = excelSheet1.createRow((short) 0);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 11));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Unallocated Invoices Payable Agewise");
		cell.setCellStyle(my_style);
	}


	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, boolean isAed) {
		try {
			String suffix = isAed ? " AED" : "";
			String[] headers = { "Sl #", "Supplier Code", "Supplier Name",
					"Below 15 Days" + suffix, "Below 30 Days" + suffix, "Below 45 Days" + suffix,
					"Below 60 Days" + suffix, "Below 90 Days" + suffix, "Below 180 Days" + suffix,
					"Above 180 Days" + suffix, "Balance" + suffix };

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			for (int i = 0; i < headers.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(my_style1);
				cell.setCellValue(headers[i]);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeadernew(XSSFSheet excelSheet, XSSFCellStyle my_style1, boolean isAed) {
		try {
			String suffix = isAed ? " AED" : "";
			String[] headers = { "Sl #", "Supplier", "Supplier Name",
					"Below 15 Days" + suffix, "Below 30 Days" + suffix, "Below 45 Days" + suffix,
					"Below 60 Days" + suffix, "Below 90 Days" + suffix, "Below 180 Days" + suffix,
					"Above 180 Days" + suffix, "Balance" + suffix };

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			for (int i = 0; i < headers.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(my_style1);
				cell.setCellValue(headers[i]);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public void setExcelHeaderSheet2(HSSFSheet excelSheet1, HSSFCellStyle my_style1, boolean isAed) {
		try {
			String suffix = isAed ? " AED" : "";
			String[] headers = { "Sl #", "Supplier", "Invoice No", "Invoice Dt",
					"Below 15 Days" + suffix, "Below 30 Days" + suffix, "Below 45 Days" + suffix,
					"Below 60 Days" + suffix, "Below 90 Days" + suffix, "Below 180 Days" + suffix,
					"Above 180 Days" + suffix, "Balance" + suffix };

			Row row = excelSheet1.createRow((short) 2);
			row.setHeight((short) 350);

			for (int i = 0; i < headers.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(my_style1);
				cell.setCellValue(headers[i]);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderSheet2new(XSSFSheet excelSheet1, XSSFCellStyle my_style1, boolean isAed) {
		try {
			String suffix = isAed ? " AED" : "";
			String[] headers = { "Sl #", "Supplier", "Invoice No", "Invoice Dt",
					"Below 15 Days" + suffix, "Below 30 Days" + suffix, "Below 45 Days" + suffix,
					"Below 60 Days" + suffix, "Below 90 Days" + suffix, "Below 180 Days" + suffix,
					"Above 180 Days" + suffix, "Balance" + suffix };

			Row row = excelSheet1.createRow((short) 2);
			row.setHeight((short) 350);

			for (int i = 0; i < headers.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(my_style1);
				cell.setCellValue(headers[i]);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void setExcelRows(HSSFSheet excelSheet, List<PayableAgewiseBean> lPayableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,PayableAgewiseBean objPayableAgewiseBean1) {
		int record = 3, sno = 1,rowNum=0;
		boolean checkTot = false;
		try {
			
			String companyCodes[] = objPayableAgewiseBean1.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

			boolean isAed = isAedReq(objPayableAgewiseBean1);

			for (PayableAgewiseBean objPayableAgewiseBean : lPayableAgewiseList) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);

				rowNum = record;

				boolean isTotal = "TOTAL".equalsIgnoreCase(objPayableAgewiseBean.getSupplierCode());

				if (isTotal) {

					// Only the "TOTAL" label is highlighted; the rest of the row stays
					// plain (matches the original export layout).
					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style1);
					cell1.setCellValue("TOTAL");

					excelSheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 2, 9));
					Cell cellBand = row.createCell(2);
					cellBand.setCellStyle(my_style2);
					checkTot = true;

				} else {

					Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(sno++);

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(objPayableAgewiseBean.getSupplierCode()));

					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(objPayableAgewiseBean.getSupplierName());

					double[] buckets = ageingBuckets(objPayableAgewiseBean, isAed);
					for (int i = 0; i < buckets.length; i++) {
						Cell cell = row.createCell(3 + i);
						cell.setCellStyle(my_style3);
						cell.setCellValue(buckets[i]);
					}

				}

				// Balance column (last) for every row — number-formatted (thousand separators)
				Cell balCell = row.createCell(10);
				balCell.setCellStyle(my_style3);
				balCell.setCellValue(balanceFor(objPayableAgewiseBean, isAed));

			}



			for (int i = 0; i < 11; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
			
			// ADDITIONAL CHANGES
			
			record = record + 2;
			
			Row row1 = excelSheet.createRow(record++);
			row1.setHeight((short) 350);

			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(objPayableAgewiseBean1.getFromDate().trim());

			Row row2 = excelSheet.createRow((short) record++);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(objPayableAgewiseBean1.getToDate().trim());

			Row row3 = excelSheet.createRow((short) record++);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");

			Cell cellSix = row3.createCell(3);
			cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(companyName.trim());
			
			
			Row row4 = excelSheet.createRow((short) record++);
			row4.setHeight((short) 350);

			Cell cellSeven = row4.createCell(2);
			cellSeven.setCellStyle(my_style1);
			cellSeven.setCellValue("DATE TAKEN");

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();

			Cell cellEight = row4.createCell(3);
			cellEight.setCellStyle(my_style1);
			cellEight.setCellValue(dtf.format(now));
					
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsnew(XSSFSheet excelSheet, List<PayableAgewiseBean> lPayableAgewiseList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, boolean isAed) {
		int record = 3, sno = 1,rowNum=0;
		boolean checkTot = false;
		try {

			for (PayableAgewiseBean objPayableAgewiseBean : lPayableAgewiseList) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 11; i++) {
					excelSheet.autoSizeColumn(i);
				}

				rowNum = record;

				boolean isTotal = "TOTAL".equalsIgnoreCase(objPayableAgewiseBean.getSupplierCode());

				if (isTotal) {

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style1);
					cell1.setCellValue("TOTAL");

					excelSheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 2, 9));
					Cell cellBand = row.createCell(2);
					cellBand.setCellStyle(my_style2);
					checkTot = true;

				} else {

					Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(sno++);

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(objPayableAgewiseBean.getSupplierCode()));

					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(objPayableAgewiseBean.getSupplierName());

					double[] buckets = ageingBuckets(objPayableAgewiseBean, isAed);
					for (int i = 0; i < buckets.length; i++) {
						Cell cell = row.createCell(3 + i);
						cell.setCellStyle(my_style3);
						cell.setCellValue(buckets[i]);
					}

				}

				Cell balCell = row.createCell(10);
				balCell.setCellStyle(my_style3);
				balCell.setCellValue(balanceFor(objPayableAgewiseBean, isAed));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setExcelRowsSheet2(HSSFSheet excelSheet1, List<PayableAgewiseBean> lPayableAgewiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3,PayableAgewiseBean objPayableAgewiseBean1) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0,rowNum = 0;
		boolean checkTot = false;
		try {
		
			String companyCodes[] = objPayableAgewiseBean1.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			boolean isAed = isAedReq(objPayableAgewiseBean1);
			double grandTotal = 0;
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

			for (PayableAgewiseBean objPayableAgewiseBean : lPayableAgewiseList) {
				Row row = excelSheet1.createRow(record++);

				rowNum = record;

				if (objPayableAgewiseBean.getSupplierCode().equalsIgnoreCase("TOTAL")) {

					Cell cellT = row.createCell(1);
					cellT.setCellStyle(my_style1);
					cellT.setCellValue("TOTAL");

					excelSheet1.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 2, 10));
					Cell cellTBand = row.createCell(2);
					cellTBand.setCellStyle(my_style2);

					Cell cellTBal = row.createCell(11);
					cellTBal.setCellStyle(my_style3);
					cellTBal.setCellValue(balanceFor(objPayableAgewiseBean, isAed));
					checkTot = true;
					continue;
				}

				String sCustomer = objPayableAgewiseBean.getSupplierCode() != null
						? objPayableAgewiseBean.getSupplierCode() + "-" + objPayableAgewiseBean.getSupplierName()
						: "";

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				cell0 = row.createCell(1);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(checkNullValue(sCustomer));

				cell0 = row.createCell(2);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(checkNullValue(objPayableAgewiseBean.getInvoiceNo()));

				cell0 = row.createCell(3);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(checkNullValue(objPayableAgewiseBean.getInvoiceDate()));

				double[] buckets = ageingBuckets(objPayableAgewiseBean, isAed);
				for (int i = 0; i < buckets.length; i++) {
					cell0 = row.createCell(4 + i);
					cell0.setCellStyle(my_style3);
					cell0.setCellValue(buckets[i]);
				}

				// Balance only for accountable ("+") rows, matching the original report
				cell0 = row.createCell(11);
				cell0.setCellStyle(my_style3);
				if (objPayableAgewiseBean.getAccountcheck() != null
						&& objPayableAgewiseBean.getAccountcheck().equalsIgnoreCase("+")) {
					double bal = balanceFor(objPayableAgewiseBean, isAed);
					cell0.setCellValue(bal);
					grandTotal = grandTotal + bal;
				} else {
					cell0.setCellValue("");
				}

			}

			Row row11 = excelSheet1.createRow(record++);
			rowNum = record;

			// Highlight only the "TOTAL" label; keep the band plain and the balance
			// number-formatted (thousand separators).
			Cell cell1 = row11.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL");

			excelSheet1.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 2, 10));
			Cell cellBand = row11.createCell(2);
			cellBand.setCellStyle(my_style2);

			cell1 = row11.createCell(11);
			cell1.setCellStyle(my_style3);
			cell1.setCellValue(grandTotal);


			for (int i = 0; i <= 11; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			
			
			
	// ADDITIONAL CHANGES
			
			record = record + 2;
			
			Row row1 = excelSheet1.createRow(record++);


			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(objPayableAgewiseBean1.getFromDate().trim());

			Row row2 = excelSheet1.createRow((short) record++);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(objPayableAgewiseBean1.getToDate().trim());

			Row row3 = excelSheet1.createRow((short) record++);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");

			Cell cellSix = row3.createCell(3);
			cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(companyName.trim());
			
			Row row4 = excelSheet1.createRow((short) record++);
			row4.setHeight((short) 350);

			Cell cellSeven = row4.createCell(2);
			cellSeven.setCellStyle(my_style1);
			cellSeven.setCellValue("DATE TAKEN");

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();

			Cell cellEight = row4.createCell(3);
			cellEight.setCellStyle(my_style1);
			cellEight.setCellValue(dtf.format(now));
			
					
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	
	public void setExcelRowsSheet2new(XSSFSheet excelSheet1, List<PayableAgewiseBean> lPayableAgewiseList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, PayableAgewiseBean objPayableAgewiseBean1) {
		int record = 3, sno = 1;
		//int firstRow = 0, firstSgRow = 0;
		int lastRow = 0,rowNum = 0;
		//boolean checkTot = false;
		try {
			
			String companyCodes[] = objPayableAgewiseBean1.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			//row.setHeightInPoints(350);
			boolean isAed = isAedReq(objPayableAgewiseBean1);
			for (int i = 0; i < 11; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			for (PayableAgewiseBean objPayableAgewiseBean : lPayableAgewiseList) {

			    Row row = excelSheet1.createRow(record++);
			    row.setHeight((short) 350);
			    rowNum = record;

			    boolean checkTot = false;

			    // ===== TOTAL SUPPLIER ROW =====
			    if ("TOTAL".equalsIgnoreCase(objPayableAgewiseBean.getSupplierCode())) {

			        Cell cell = row.createCell(1);
			        cell.setCellStyle(my_style1);
			        cell.setCellValue("TOTAL");

			        excelSheet1.addMergedRegion(
			            new CellRangeAddress(rowNum - 1, rowNum - 1, 2, 10)
			        );
			        Cell cellBand = row.createCell(2);
			        cellBand.setCellStyle(my_style2);
			        checkTot = true;

			    } else {

			        String supplier =
			            objPayableAgewiseBean.getSupplierCode() + " - " +
			            objPayableAgewiseBean.getSupplierName();

			        Cell cell0 = row.createCell(0);
			        cell0.setCellStyle(my_style2);
			        cell0.setCellValue(sno++);

			        Cell cell1 = row.createCell(1);
			        cell1.setCellStyle(my_style2);
			        cell1.setCellValue(supplier);

			        row.createCell(2).setCellStyle(my_style2);
			        row.createCell(3).setCellStyle(my_style2);
			    }

			    // ===== AGEING VALUES (SUPPLIER LEVEL) =====
			    double[] buckets = ageingBuckets(objPayableAgewiseBean, isAed);
			    for (int i = 0; i < buckets.length; i++) {
			        Cell c = row.createCell(4 + i);
			        c.setCellStyle(my_style3);
			        c.setCellValue(buckets[i]);
			    }

			    Cell balCell = row.createCell(11);
			    balCell.setCellStyle(my_style3);
			    balCell.setCellValue(balanceFor(objPayableAgewiseBean, isAed));
			    
			    // ===== INVOICE LEVEL DETAILS =====
			    if (objPayableAgewiseBean.getAlPayableAgewiseDtl() != null
			        && !objPayableAgewiseBean.getAlPayableAgewiseDtl().isEmpty()) {

			        int firstSgRow = record;

			        for (PayableAgewiseBean dtl : objPayableAgewiseBean.getAlPayableAgewiseDtl()) {

			            Row rowsg = excelSheet1.createRow(record++);
			            rowsg.setHeight((short) 350);

			            rowsg.createCell(0).setCellValue(sno++);
			            rowsg.createCell(2).setCellValue(dtl.getInvoiceNo());
			            rowsg.createCell(3).setCellValue(dtl.getInvoiceDate());

			            double[] dtlBuckets = ageingBuckets(dtl, isAed);
			            for (int i = 0; i < dtlBuckets.length; i++) {
			                Cell dc = rowsg.createCell(4 + i);
			                dc.setCellStyle(my_style3);
			                dc.setCellValue(dtlBuckets[i]);
			            }
			        }

			        excelSheet1.groupRow(firstSgRow, record - 1);
			        excelSheet1.setRowGroupCollapsed(firstSgRow, true);
			    }
			}

			
			
			// ADDITIONAL CHANGES
			
						record = record + 2;
						
						Row row1 = excelSheet1.createRow(record++);
						row1.setHeight((short) 350);

						Cell cellOne = row1.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");

						Cell cellTwo = row1.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objPayableAgewiseBean1.getFromDate().trim());

						Row row2 = excelSheet1.createRow((short) record++);
						row2.setHeight((short) 350);

						Cell cellThree = row2.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");

						Cell cellFour = row2.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objPayableAgewiseBean1.getToDate().trim());

						Row row3 = excelSheet1.createRow((short) record++);
						row3.setHeight((short) 350);

						Cell cellFive = row3.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");

						Cell cellSix = row3.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());
						
						
						Row row4 = excelSheet1.createRow((short) record++);
						row4.setHeight((short) 350);

						Cell cellSeven = row4.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DATE TAKEN");

						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
						LocalDateTime now = LocalDateTime.now();

						Cell cellEight = row4.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(dtf.format(now));
					
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/AccountPayable.xls";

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
			url = path + "/AccountPayable.xls";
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
	
	private String writeExcelnew(XSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/Unallocatedinv_AccountPayable.xlsx";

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
			url = path + "/Unallocatedinv_AccountPayable.xlsx";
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

	// ── Currency filter helpers (USD default / AED) ──────────────────────────
	// The report request carries the chosen currency in objPayableAgewiseBean.getCurrency().
	// When AED is selected the export emits the AED amounts, otherwise the USD amounts.
	private boolean isAedReq(PayableAgewiseBean b) {
		return b != null && "AED".equalsIgnoreCase(b.getCurrency());
	}

	// 7 ageing buckets in display order for the selected currency
	private double[] ageingBuckets(PayableAgewiseBean b, boolean isAed) {
		if (isAed) {
			return new double[] { b.getBelow15DaysAed(), b.getDays30Aed(), b.getDays45Aed(),
					b.getDays60Aed(), b.getDays90Aed(), b.getDays180Aed(), b.getAbove180daysAed() };
		}
		return new double[] { b.getBelow15Days(), b.getDays30(), b.getDays45(),
				b.getDays60(), b.getDays90(), b.getDays180(), b.getAbove180days() };
	}

	private double balanceFor(PayableAgewiseBean b, boolean isAed) {
		return isAed ? b.getTotalAed() : b.getTotal();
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

	// ════════════════════════════════════════════════════════════════════════
	// SUPPLIER SOA POPUP — view + export
	// ════════════════════════════════════════════════════════════════════════
	@Override
	public PayableAgewiseResultBean getSupplierSoaBreakup(PayableAgewiseBean bean) {
		return objPayableAgewiseDao.getSupplierSoaBreakup(bean);
	}

	@Override
	public boolean exportSupplierSoaBreakup(String sFilePath, PayableAgewiseBean bean) {
		try {
			PayableAgewiseResultBean result = objPayableAgewiseDao.getSupplierSoaBreakup(bean);
			List<PayableAgewiseBean> soaList    = result.getSupplierSoaList() != null ? result.getSupplierSoaList() : new java.util.ArrayList<>();
			List<PayableAgewiseBean> ageingList = result.getAgeingList()      != null ? result.getAgeingList()      : new java.util.ArrayList<>();

			// Vendor address details
			String vendorAddress = "", vendorAddress1 = "", vendorPhone = "", vendorFax = "";
			try {
				java.util.List<java.util.Map<String, Object>> vmRows = jdbcTemplate.queryForList(
					"SELECT COALESCE(vendor_address, '') vendor_address, " +
					"       COALESCE(vendor_address1, '') vendor_address1, " +
					"       COALESCE(vendor_off_tel_num, '') vendor_off_tel_num, " +
					"       COALESCE(vendor_fax_num, '') vendor_fax_num " +
					"FROM vendor_master WHERE acct_head_code = ?",
					new Object[]{ bean.getSupplierCode() }
				);
				if (!vmRows.isEmpty()) {
					java.util.Map<String, Object> vm = vmRows.get(0);
					vendorAddress  = vm.get("vendor_address")    != null ? vm.get("vendor_address").toString()    : "";
					vendorAddress1 = vm.get("vendor_address1")   != null ? vm.get("vendor_address1").toString()   : "";
					vendorPhone    = vm.get("vendor_off_tel_num") != null ? vm.get("vendor_off_tel_num").toString() : "";
					vendorFax      = vm.get("vendor_fax_num")    != null ? vm.get("vendor_fax_num").toString()    : "";
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}

			HSSFWorkbook wb = new HSSFWorkbook();

			// FONTS
			Font fTitle = wb.createFont();
			fTitle.setFontName("Arial"); fTitle.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fTitle.setColor(HSSFColor.WHITE.index); fTitle.setFontHeightInPoints((short) 14);

			Font fSec = wb.createFont();
			fSec.setFontName("Arial"); fSec.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fSec.setColor(HSSFColor.WHITE.index); fSec.setFontHeightInPoints((short) 10);

			Font fNameBold = wb.createFont();
			fNameBold.setFontName("Arial"); fNameBold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fNameBold.setFontHeightInPoints((short) 11);

			Font fBoldBlack = wb.createFont();
			fBoldBlack.setFontName("Arial"); fBoldBlack.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fBoldBlack.setFontHeightInPoints((short) 10);

			Font fPlain = wb.createFont();
			fPlain.setFontName("Arial"); fPlain.setFontHeightInPoints((short) 10);

			HSSFCellStyle stTitle = wb.createCellStyle();
			stTitle.setBorderLeft(HSSFCellStyle.BORDER_THICK); stTitle.setBorderRight(HSSFCellStyle.BORDER_THICK);
			stTitle.setBorderTop(HSSFCellStyle.BORDER_THICK);  stTitle.setBorderBottom(HSSFCellStyle.BORDER_THICK);
			stTitle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stTitle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stTitle.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
			stTitle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stTitle.setFont(fTitle);

			HSSFCellStyle stSecHdr = wb.createCellStyle();
			stSecHdr.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stSecHdr.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stSecHdr.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stSecHdr.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stSecHdr.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stSecHdr.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stSecHdr.setFillForegroundColor(HSSFColor.CORNFLOWER_BLUE.index);
			stSecHdr.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stSecHdr.setFont(fSec);

			HSSFCellStyle stNameSt = wb.createCellStyle();
			stNameSt.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stNameSt.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stNameSt.setBorderTop(HSSFCellStyle.BORDER_THIN);    stNameSt.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stNameSt.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stNameSt.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stNameSt.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stNameSt.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stNameSt.setFont(fNameBold);

			HSSFCellStyle stRightInfo = wb.createCellStyle();
			stRightInfo.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stRightInfo.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stRightInfo.setBorderTop(HSSFCellStyle.BORDER_THIN);    stRightInfo.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stRightInfo.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stRightInfo.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stRightInfo.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stRightInfo.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stRightInfo.setFont(fBoldBlack);

			HSSFCellStyle stAddr = wb.createCellStyle();
			stAddr.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stAddr.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stAddr.setBorderTop(HSSFCellStyle.BORDER_THIN);    stAddr.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stAddr.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stAddr.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			stAddr.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stAddr.setFont(fPlain);

			HSSFCellStyle stColHdr = wb.createCellStyle();
			stColHdr.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stColHdr.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stColHdr.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stColHdr.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stColHdr.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stColHdr.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stColHdr.setWrapText(true);
			stColHdr.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stColHdr.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stColHdr.setFont(fBoldBlack);

			HSSFCellStyle stData = wb.createCellStyle();
			stData.setBorderLeft(HSSFCellStyle.BORDER_THIN); stData.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stData.setBorderTop(HSSFCellStyle.BORDER_THIN);  stData.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stData.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stData.setFont(fPlain);

			HSSFCellStyle stDataNum = wb.createCellStyle();
			stDataNum.setBorderLeft(HSSFCellStyle.BORDER_THIN); stDataNum.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stDataNum.setBorderTop(HSSFCellStyle.BORDER_THIN);  stDataNum.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stDataNum.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stDataNum.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stDataNum.setFont(fPlain);

			HSSFCellStyle stDataPaid = wb.createCellStyle();
			stDataPaid.setBorderLeft(HSSFCellStyle.BORDER_THIN); stDataPaid.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stDataPaid.setBorderTop(HSSFCellStyle.BORDER_THIN);  stDataPaid.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stDataPaid.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			stDataPaid.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			stDataPaid.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stDataPaid.setFont(fPlain);

			HSSFCellStyle stDataPaidNum = wb.createCellStyle();
			stDataPaidNum.setBorderLeft(HSSFCellStyle.BORDER_THIN); stDataPaidNum.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stDataPaidNum.setBorderTop(HSSFCellStyle.BORDER_THIN);  stDataPaidNum.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stDataPaidNum.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stDataPaidNum.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			stDataPaidNum.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stDataPaidNum.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stDataPaidNum.setFont(fPlain);

			HSSFCellStyle stTotal = wb.createCellStyle();
			stTotal.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stTotal.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stTotal.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stTotal.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stTotal.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			stTotal.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
			stTotal.setFillForegroundColor(HSSFColor.GOLD.index);
			stTotal.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stTotal.setFont(fBoldBlack);

			HSSFCellStyle stTotalNum = wb.createCellStyle();
			stTotalNum.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM); stTotalNum.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			stTotalNum.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);  stTotalNum.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			stTotalNum.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stTotalNum.setFillForegroundColor(HSSFColor.GOLD.index);
			stTotalNum.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stTotalNum.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stTotalNum.setFont(fBoldBlack);

			HSSFCellStyle stAgeData = wb.createCellStyle();
			stAgeData.setBorderLeft(HSSFCellStyle.BORDER_THIN); stAgeData.setBorderRight(HSSFCellStyle.BORDER_THIN);
			stAgeData.setBorderTop(HSSFCellStyle.BORDER_THIN);  stAgeData.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			stAgeData.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			stAgeData.setFillForegroundColor(HSSFColor.LIGHT_CORNFLOWER_BLUE.index);
			stAgeData.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			stAgeData.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			stAgeData.setFont(fPlain);

			HSSFSheet sheet = wb.createSheet("Supplier SOA");
			sheet.setDefaultColumnWidth(18);
			int rowNum = 0;
			int LAST_COL = 12;

			Row r0 = sheet.createRow(rowNum++);
			r0.setHeight((short) 600);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, LAST_COL));
			Cell cTitle = r0.createCell(0); cTitle.setCellStyle(stTitle);
			cTitle.setCellValue("SUPPLIER STATEMENT OF ACCOUNT");

			sheet.createRow(rowNum++);

			Row rDetails = sheet.createRow(rowNum++);
			rDetails.setHeight((short) 450);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 8));
			Cell cSD = rDetails.createCell(0); cSD.setCellStyle(stSecHdr); cSD.setCellValue("SUPPLIER DETAILS");
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 9, LAST_COL));
			Cell cAO = rDetails.createCell(9); cAO.setCellStyle(stSecHdr);
			cAO.setCellValue("AS ON : " + checkNullValue2(bean.getToDate()));

			Row rName = sheet.createRow(rowNum++);
			rName.setHeight((short) 400);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 8));
			Cell cName = rName.createCell(0); cName.setCellStyle(stNameSt);
			cName.setCellValue(checkNullValue2(bean.getSupplierCode()) + "  -  " + checkNullValue2(bean.getSupplierName()));
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 9, LAST_COL));
			Cell cStmtDt = rName.createCell(9); cStmtDt.setCellStyle(stRightInfo);
			cStmtDt.setCellValue("Statement Date : " + checkNullValue2(bean.getToDate()));

			Row rAddr1 = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, LAST_COL));
			Cell cAddr1 = rAddr1.createCell(0); cAddr1.setCellStyle(stAddr); cAddr1.setCellValue(vendorAddress);

			Row rAddr2 = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, LAST_COL));
			Cell cAddr2 = rAddr2.createCell(0); cAddr2.setCellStyle(stAddr); cAddr2.setCellValue(vendorAddress1);

			Row rPhone = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, LAST_COL));
			Cell cPhone = rPhone.createCell(0); cPhone.setCellStyle(stAddr);
			cPhone.setCellValue("Phone : " + (vendorPhone.isEmpty() ? "--" : vendorPhone));

			Row rFax = sheet.createRow(rowNum++);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, LAST_COL));
			Cell cFax = rFax.createCell(0); cFax.setCellStyle(stAddr);
			cFax.setCellValue("Fax : " + (vendorFax.isEmpty() ? "--" : vendorFax));

			sheet.createRow(rowNum++);

			Row rSec2 = sheet.createRow(rowNum++);
			rSec2.setHeight((short) 450);
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 7));
			Cell cInv = rSec2.createCell(0); cInv.setCellStyle(stSecHdr); cInv.setCellValue("INVOICE");
			sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 8, LAST_COL));
			Cell cPay = rSec2.createCell(8); cPay.setCellStyle(stSecHdr); cPay.setCellValue("PAYMENT VOUCHER");

			Row rColHdr = sheet.createRow(rowNum++);
			rColHdr.setHeight((short) 500);
			String[] cols = {
				"Invoice No","Inv Date","Ageing\n(Days)","Party Inv No","Party Inv Date","Currency","Cr Amt","Paid Amt",
				"Pay Voucher No","Pay Date","Cheque No","Description","Balance"
			};
			for (int i = 0; i < cols.length; i++) {
				Cell c = rColHdr.createCell(i); c.setCellStyle(stColHdr); c.setCellValue(cols[i]);
			}

			double totalAmt = 0, totalPaid = 0, totalBal = 0;
			for (PayableAgewiseBean b : soaList) {
				Row r = sheet.createRow(rowNum++);
				r.setHeight((short) 380);

				boolean hasPay = b.getPayVoucherNo() != null && !b.getPayVoucherNo().trim().isEmpty();
				HSSFCellStyle txt = hasPay ? stDataPaid    : stData;
				HSSFCellStyle num = hasPay ? stDataPaidNum : stDataNum;

				// Same as list page: ageing = asOnDate − invoiceDate for ALL rows
				int ageingDays = computeAgeingDaysPayable(
					checkNullValue2(b.getInvoiceDate()),
					checkNullValue2(bean.getToDate()),
					"dd/MM/yyyy"
				);

				r.createCell(0).setCellValue(checkNullValue2(b.getInvoiceNo()));         r.getCell(0).setCellStyle(txt);
				r.createCell(1).setCellValue(checkNullValue2(b.getInvoiceDate()));        r.getCell(1).setCellStyle(txt);
				r.createCell(2).setCellValue(ageingDays > 0 ? (double) ageingDays : 0d);  r.getCell(2).setCellStyle(num);
				r.createCell(3).setCellValue(checkNullValue2(b.getPartyInvoiceNo()));     r.getCell(3).setCellStyle(txt);
				r.createCell(4).setCellValue(checkNullValue2(b.getPartyInvoiceDate()));    r.getCell(4).setCellStyle(txt);
				r.createCell(5).setCellValue(checkNullValue2(b.getCurrency()));            r.getCell(5).setCellStyle(txt);
				r.createCell(6).setCellValue(b.getAmount());                                    r.getCell(6).setCellStyle(num);
				r.createCell(7).setCellValue(b.getPaidAmount());                                r.getCell(7).setCellStyle(num);
				r.createCell(8).setCellValue(checkNullValue2(b.getPayVoucherNo()));        r.getCell(8).setCellStyle(txt);
				r.createCell(9).setCellValue(checkNullValue2(b.getPayDate()));             r.getCell(9).setCellStyle(txt);
				r.createCell(10).setCellValue(checkNullValue2(b.getChequeNo()));            r.getCell(10).setCellStyle(txt);
				r.createCell(11).setCellValue(checkNullValue2(b.getDescription()));        r.getCell(11).setCellStyle(txt);
				r.createCell(12).setCellValue(b.getBalanceField());                              r.getCell(12).setCellStyle(num);
				totalAmt  += b.getAmount();
				totalPaid += b.getPaidAmount();
				totalBal  += b.getBalanceField();
			}

			Row totRow = sheet.createRow(rowNum++);
			totRow.setHeight((short) 420);
			Cell lbl = totRow.createCell(0); lbl.setCellStyle(stTotal); lbl.setCellValue("Total");
			Cell tAmt = totRow.createCell(6);  tAmt.setCellStyle(stTotalNum); tAmt.setCellValue(totalAmt);
			Cell tPd  = totRow.createCell(7);  tPd.setCellStyle(stTotalNum);  tPd.setCellValue(totalPaid);
			Cell tBal = totRow.createCell(12); tBal.setCellStyle(stTotalNum); tBal.setCellValue(totalBal);

			sheet.createRow(rowNum++);

			Row rAgeHdr = sheet.createRow(rowNum++);
			rAgeHdr.setHeight((short) 400);
			String[] ageCols = {"0-7","8-15","16-30","31-60","61-90","91-120","121-150","151 & Above","Un Adjusted","Total Amt"};
			for (int i = 0; i < ageCols.length; i++) {
				Cell ac = rAgeHdr.createCell(i); ac.setCellStyle(stSecHdr); ac.setCellValue(ageCols[i]);
			}

			if (!ageingList.isEmpty()) {
				PayableAgewiseBean ag = ageingList.get(0);
				Row rAge = sheet.createRow(rowNum++);
				rAge.setHeight((short) 380);
				rAge.createCell(0).setCellValue(ag.getDays0to15());   rAge.getCell(0).setCellStyle(stAgeData);
				rAge.createCell(1).setCellValue(ag.getDays16to30());  rAge.getCell(1).setCellStyle(stAgeData);
				rAge.createCell(2).setCellValue(ag.getDays31to45());  rAge.getCell(2).setCellStyle(stAgeData);
				rAge.createCell(3).setCellValue(ag.getDays46to60());  rAge.getCell(3).setCellStyle(stAgeData);
				rAge.createCell(4).setCellValue(ag.getAbove60());     rAge.getCell(4).setCellStyle(stAgeData);
				rAge.createCell(5).setCellValue(ag.getAbove90());     rAge.getCell(5).setCellStyle(stAgeData);
				rAge.createCell(6).setCellValue(ag.getAbove100());    rAge.getCell(6).setCellStyle(stAgeData);
				rAge.createCell(7).setCellValue(ag.getAbove120());    rAge.getCell(7).setCellStyle(stAgeData);
				rAge.createCell(8).setCellValue(ag.getUnAdjusted());  rAge.getCell(8).setCellStyle(stAgeData);
				rAge.createCell(9).setCellValue(ag.getTotalAmount()); rAge.getCell(9).setCellStyle(stAgeData);

				Row rLed = sheet.createRow(rowNum++);
				rLed.setHeight((short) 400);
				sheet.addMergedRegion(new CellRangeAddress(rowNum-1, rowNum-1, 0, 8));
				Cell cL = rLed.createCell(0); cL.setCellStyle(stTotal);
				cL.setCellValue("Ledger Balance As on " + checkNullValue2(bean.getToDate()));
				Cell cV = rLed.createCell(9); cV.setCellStyle(stTotalNum);
				cV.setCellValue(ag.getTotalAmount());
			}

			for (int i = 0; i <= LAST_COL; i++) { sheet.autoSizeColumn(i); }

			File dir = new File(sFilePath);
			if (!dir.exists()) dir.mkdir();
			FileOutputStream fos = new FileOutputStream(sFilePath + "/SupplierSOA.xls");
			wb.write(fos);
			fos.close();

			ExportLogBean log = new ExportLogBean();
			log.setFormcode("F0336");
			log.setExporttype(".xls");
			log.setExportName("SupplierSOA");
			exportdao.InsertExportLog(log);

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	private String checkNullValue2(String v) {
		return v == null ? "" : v;
	}

	private int computeAgeingDaysPayable(String invoiceDate, String endDate, String endDateFmt) {
		try {
			// invoiceDate : DD-MM-YYYY ; endDate format passed in (DD-MM-YYYY for payDate, DD/MM/YYYY for asOnDate)
			java.text.SimpleDateFormat fmtInv = new java.text.SimpleDateFormat("dd-MM-yyyy");
			java.text.SimpleDateFormat fmtEnd = new java.text.SimpleDateFormat(endDateFmt);
			java.util.Date inv  = fmtInv.parse(invoiceDate);
			java.util.Date end  = fmtEnd.parse(endDate);
			long diff = end.getTime() - inv.getTime();
			int days  = (int)(diff / 86400000L);
			return days > 0 ? days : 0;
		} catch (Exception e) {
			return 0;
		}
	}

}
