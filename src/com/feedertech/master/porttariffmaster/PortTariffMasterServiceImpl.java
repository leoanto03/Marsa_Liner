package com.feedertech.master.porttariffmaster;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PortTariffMasterServiceImpl implements PortTariffMasterService {
	
	@Autowired
	PortTariffMasterDAO portTariffMasterDAO;

	@Override
	public PortTariffMasterBean add(PortTariffMasterBean porttariffData) {
		return portTariffMasterDAO.add(porttariffData);
	}

	@Override
	public List<PortTariffMasterBean> getList(int limit, int offset) {
		return portTariffMasterDAO.getList(limit, offset);
	}

	@Override
	public PortTariffMasterBean getRateControlEditList(String ptmidcode) {
		return portTariffMasterDAO.getRateControlEditList(ptmidcode);
	}

	@Override
	public PortTariffMasterBean update(PortTariffMasterBean porttariffData) {
		return portTariffMasterDAO.update(porttariffData);
	}

	@Override
	public boolean delete(String ptmidcode) {
		// TODO Auto-generated method stub
		return portTariffMasterDAO.delete(ptmidcode);
	}

	@Override
	public void portTariffExcelExport(String filepath, String port) {

		try {
			
			// Create HSSFWork Book
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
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

			HSSFCellStyle subHeaderStyle = workbook.createCellStyle();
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
			HSSFSheet excelsheet = workbook.createSheet("Active_Tariffs");
			setExcelMainHeader(excelsheet, mainHeaderStyle,port);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, port, subHeaderStyle);
			for (int i = 0; i < 21; i++) {
				excelsheet.autoSizeColumn(i);
				}
			
			writeExcel(workbook,filepath,port);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void writeExcel(HSSFWorkbook workbook, String filepath, String port) {
		String l_str_file_out = filepath + "/ActiveTariffExport.xls";
		FileOutputStream fileOut = null;
		 
		try {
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

	}

	private void setExcelRows(HSSFSheet excelsheet, HSSFWorkbook workbook, String port, HSSFCellStyle subHeaderStyle) {
		
		List<PortTariffBean> PortTariffBean=portTariffMasterDAO.getTariffNew(port);
		
		try {
			
			HSSFCellStyle my_style2 = workbook.createCellStyle();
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

			HSSFCellStyle merge_style = workbook.createCellStyle();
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
			HSSFCellStyle my_style3 = workbook.createCellStyle();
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

			HSSFCellStyle totalStyle = workbook.createCellStyle();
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

			HSSFCellStyle totalStyle1 = workbook.createCellStyle();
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
			
			int record = 3;
			
			for (int i = 0; i < PortTariffBean.size(); i++) {
				
				int count = 0;
				Row row = excelsheet.createRow((short) record);
				
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getChargeType());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getValidFrom());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getCurrency());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getServiceTax());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getRebate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_slabon1());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_range());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_chargePerUnit());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_operation1());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_slabon2());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_operation2());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getSlab_minimumvalue());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getFlatcalc());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_slabon1());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_range());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_chargePerUnit());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_operation1());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_slabon2());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_operation2());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(PortTariffBean.get(i).getIncreamental_minimumvalue());
				
				record = record + 1;
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private void setExcelSubHeader(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
		try {
		
			Row row = excelsheet.createRow((short) 1);
			
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PORT_CHARGE_TYPE");
			
			cell = row.createCell((short) 1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VALID_FROM");
			
			cell = row.createCell((short) 2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CURRENCY_CODE");
			
			cell = row.createCell((short) 3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SERVICE_TAX_CALC");
			
			cell = row.createCell((short) 4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REBATE");
			
			//slab calculation
			cell = row.createCell((short) 5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLAB_CALCULATION");
			excelsheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 5, (short) 11));
			
			Row row1 = excelsheet.createRow((short) 2);
			
			Cell cell3 = row1.createCell((short) 0);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("");
			excelsheet.addMergedRegion(new CellRangeAddress(2, (short) 2, 0, (short) 5));
			
			cell3 = row1.createCell((short) 5);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Slabon1");
			
			cell3 = row1.createCell((short) 6);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Range");
			
			cell3 = row1.createCell((short) 7);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("ChargePerUnit");
			
			cell3 = row1.createCell((short) 8);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Operation1");
			
			cell3 = row1.createCell((short) 9);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Slabon2");
			
			cell3 = row1.createCell((short) 10);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Operation2");
			
			cell3 = row1.createCell((short) 11);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("MinimumValue");
			
			cell3 = row1.createCell((short) 12);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("");
			
			//flat calculation
			cell = row.createCell((short) 12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLAT_CALCULATION");
			
			//incremental calculation
			cell = row.createCell((short) 13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INCREAMENTAL_CALCULATION");
			excelsheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 13, (short) 19));
			
			cell3 = row1.createCell((short) 13);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Slabon1");
			
			cell3 = row1.createCell((short) 14);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Range");
			
			cell3 = row1.createCell((short) 15);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("ChargePerUnit");
			
			cell3 = row1.createCell((short) 16);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Operation1");
			
			cell3 = row1.createCell((short) 17);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Slabon2");
			
			cell3 = row1.createCell((short) 18);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Operation2");
			
			cell3 = row1.createCell((short) 19);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("MinimumValue");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(HSSFSheet excelsheet, HSSFCellStyle mainHeaderStyle, String port) {
		Row row = excelsheet.createRow((short) 0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 19));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("Active_Tariffs_Only -" +port);

	}

}
