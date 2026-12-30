package com.feedertech.common.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.dao.QuantityRateReportDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.QuantityRateReportBean;
import com.feedertech.master.user.UserDetail;

@Service
public class QuantityRateReportServiceImpl implements QuantityRateReportService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(QuantityRateReportServiceImpl.class);
	@Autowired
	QuantityRateReportDAO quantityRateReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<QuantityRateReportBean> getQuatityRateList(QuantityRateReportBean bean) {
		return quantityRateReportDAO.getQuatityRateList(bean);
	}

	@Override
	public List getQuotation() {
		return quantityRateReportDAO.getQuotation();
	}

	private double checkNullDouble(Double value) {
		double data = 0.0;
		try {
		//	if (value != null && !value.trim().equals("null")) {
				data =value;
		//	}
		} catch (Exception e) {
			return data;
		}
		return data;
	}
	@Override
	public void excellexport(List<QuantityRateReportBean> quantityRateReportBean, String path, String filename) {
		
		
		String Formcode = "F0205";
		String Exporttype=".xlsx";
		String ExportName="QtyVSRate";
	
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String companyCode = userDetails.getCompanyCode();
			if(quantityRateReportBean.size() == 0){
				QuantityRateReportBean bean=new QuantityRateReportBean();				 
				quantityRateReportBean.add(bean);
			}
			if (quantityRateReportBean.size() > 0) {
				String fName = "/"+filename+".xls";
				String fileName = path + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("QtyVSRate", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					
					List<String> headers = Arrays.asList("CUSTOMER","Shipment","Quotation","POL","POD",
							"Valid From","Valid To","D20 Rate","D20 Qty","D40 Rate","D40 Qty","M20 Rate",
							"M20 Qty","M40 Rate","M40 Qty","R20 Rate","R20 Qty","R40 Rate","R40 Qty","OOG20 Rate","OOG20 Qty","OOG40 Rate","OOG40 Qty","Quotation Type","Sailing Date");
					
					Context context = new Context();
					context.putVar("subLedger", quantityRateReportBean);
					SimpleExporter exporter = new SimpleExporter();
					if(!companyCode.equals("C0001")){
						 headers = Arrays.asList("CUSTOMER","Shipment","Quotation","POL","POD",
								"Valid From","Valid To","D20 Rate","THC D20 Rate","D20 Qty","D40 Rate","THC D40 Rate","D40 Qty","M20 Rate","THC M20 Rate",
								"M20 Qty","M40 Rate","THC M40 Rate","M40 Qty","R20 Rate","R20 Qty","R40 Rate","R40 Qty","OOG20 Rate","OOG20 Qty","OOG40 Rate","OOG40 Qty","Quotation Type","Sailing Date");
						 
						 exporter.gridExport(headers, quantityRateReportBean, "mloshortname,shipment,quotationNo,pol,pod,"+
									"validfrom,validto,rateD20,thcd20,quatityD20,rateD40,thcd40,quatityD40,rateM20,thcm20,quatityM20,rateM40,thcm40,quatityM40,"
									+ "rateR20,quatityR20,rateR40,quatityR40,rateOOG20,quatityOOG20,rateOOG40,quatityOOG40,quotationType,sailingdt", os);
						
					} else{
						exporter.gridExport(headers, quantityRateReportBean, "mloshortname,shipment,quotationNo,pol,pod,"+
								"validfrom,validto,rateD20,quatityD20,rateD40,quatityD40,rateM20,quatityM20,rateM40,quatityM40,"
								+ "rateR20,quatityR20,rateR40,quatityR40,rateOOG20,quatityOOG20,rateOOG40,quatityOOG40,quotationType,sailingdt", os);
					}
					
					
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
					
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	
	public void excellexportold(List<QuantityRateReportBean> quantityRateReportBean, String path, String filename) {
		FileInputStream fileInputStream = null;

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
			HSSFSheet excelSheet = workbook.createSheet("QtyVSRate");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, quantityRateReportBean, my_style2, my_style3);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, path, filename);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				23 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Qty VS Rate");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Sl #");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CUSTOMER");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quotation");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Valid From");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Valid To");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D20 Rate");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D20 Qty");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D40 Rate");

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("D40 Qty");

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M20 Rate");

			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M20 Qty");

			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M40 Rate");

			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("M40 Qty");

			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R20 Rate");

			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R20 Qty");

			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R40 Rate");

			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("R40 Qty");

			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG20 Rate");

			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG20 Qty");

			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG40 Rate");

			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("OOG40 Qty");

			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Quotation Type");
			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sailing Date");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<QuantityRateReportBean> quantityRateReportBean, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3) {

		int record = 3, sno = 1;
		try {

			String acctHeadCode;
			String acctHeadName;

			double creditAmount;
			double debitAmount;

			double balanceAmount;

			for (QuantityRateReportBean bean : quantityRateReportBean) {
				// for (int j = 0; j < 5; j++) {
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				for (int i = 0; i < 16; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);

				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getMloshortname());

				cell1 = row1.createCell((short) 2);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getQuotationNo());

				cell1 = row1.createCell((short) 3);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPol());

				cell1 = row1.createCell((short) 4);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getPod());

				cell1 = row1.createCell((short) 5);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getValidfrom());

				cell1 = row1.createCell((short) 6);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getValidto());

				cell1 = row1.createCell((short) 7);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateD20()));

				cell1 = row1.createCell((short) 8);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityD20()));
				cell1 = row1.createCell((short) 9);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateD40()));

				cell1 = row1.createCell((short) 10);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityD40()));

				cell1 = row1.createCell((short) 11);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateM20()));

				cell1 = row1.createCell((short) 12);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityM20()));
				cell1 = row1.createCell((short) 13);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateM40()));

				cell1 = row1.createCell((short) 14);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityM40()));
				cell1 = row1.createCell((short) 15);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateR20()));

				cell1 = row1.createCell((short) 16);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityR20()));
				cell1 = row1.createCell((short) 17);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateR40()));

				cell1 = row1.createCell((short) 18);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityR40()));

				cell1 = row1.createCell((short) 19);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateOOG20()));

				cell1 = row1.createCell((short) 20);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityOOG20()));

				cell1 = row1.createCell((short) 21);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getRateOOG40()));

				cell1 = row1.createCell((short) 22);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(checkNullDouble(bean.getQuatityOOG40()));

				cell1 = row1.createCell((short) 23);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getQuotationType());
				cell1 = row1.createCell((short) 24);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getSailingdt());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path, String filepath) {
		String l_str_file_out = path + "/" + filepath + ".xls";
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
}
