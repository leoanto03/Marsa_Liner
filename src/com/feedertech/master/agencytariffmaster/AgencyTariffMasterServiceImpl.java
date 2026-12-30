package com.feedertech.master.agencytariffmaster;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AgencyTariffMasterServiceImpl implements AgencyTariffMasterService {
	
	@Autowired
	AgencyTariffMasterDAO agencyTariffMasterDAO;

	@Override
	public AgencyTariffMasterBean add(AgencyTariffMasterBean agencytariffData) {
		return agencyTariffMasterDAO.add(agencytariffData);
	}

	@Override
	public List<AgencyTariffMasterBean> getList(int limit, int offset) {
		return agencyTariffMasterDAO.getList(limit, offset);
	}

	@Override
	public AgencyTariffMasterBean getRateControlEditList(String atmidcode) {
		return agencyTariffMasterDAO.getRateControlEditList(atmidcode);
	}

	@Override
	public AgencyTariffMasterBean update(AgencyTariffMasterBean agencytariffData) {
		return agencyTariffMasterDAO.update(agencytariffData);
	}

	@Override
	public boolean delete(String atmidcode) {
		// TODO Auto-generated method stub
		return agencyTariffMasterDAO.delete(atmidcode);
	}

	@Override
	public AgencyTariffMasterBean portTariffExcelExport(String filepath, String port, String fromdate, String todate) {
	    AgencyTariffMasterBean bean = new AgencyTariffMasterBean();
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
	        setExcelMainHeader(excelsheet, mainHeaderStyle, port, fromdate, todate);
	        setExcelSubHeader(excelsheet, subHeaderStyle);
	        List<AgencyTariffMasterBean> AgencyTariffBean = agencyTariffMasterDAO.getTariffNew(port, fromdate, todate);

	        if (AgencyTariffBean.size() > 0) {
	            setExcelRows(excelsheet, workbook, AgencyTariffBean, port, fromdate, todate, subHeaderStyle);

	            // column widths to make them wider
	            for (int i = 0; i < 21; i++) {
	                excelsheet.setColumnWidth(i, 10000);
	            }

	            // row heights to make them taller
	            for (int i = 0; i < excelsheet.getLastRowNum() + 1; i++) {
	                Row row = excelsheet.getRow(i);
	                if (row != null) {
	                    row.setHeightInPoints(16);
	                }
	            }

	            writeExcel(workbook, filepath, port, fromdate, todate);
	            bean.setMessage("Report Exported successfully!");
	            bean.setSuccess(true);
	        } else {
	            bean.setMessage("No Record Found");
	            bean.setSuccess(false);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return bean;
	}

	private void writeExcel(HSSFWorkbook workbook, String filepath, String port, String fromdate, String todate) {
	    String l_str_file_out = filepath + "/ActiveAgencyTariffExport.xls";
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

	private void setExcelRows(HSSFSheet excelsheet, HSSFWorkbook workbook, List<AgencyTariffMasterBean> AgencyTariffBean, String port, String fromdate, String todate, HSSFCellStyle subHeaderStyle) {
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

	        HSSFCellStyle subHeader = workbook.createCellStyle();
	        subHeader.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	        subHeader.setBorderRight(XSSFCellStyle.BORDER_THIN);
	        subHeader.setBorderTop(XSSFCellStyle.BORDER_THIN);
	        subHeader.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	        subHeader.setAlignment(subHeader.ALIGN_CENTER);
	        subHeader.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	        subHeader.setFillForegroundColor(HSSFColor.YELLOW.index);
	        subHeader.setFillPattern(subHeader.SOLID_FOREGROUND);
	        Font font5 = workbook.createFont();
	        font5.setFontHeight((short) 200);
	        font5.setFontName("Arial");
	        font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
	        font5.setColor(HSSFColor.BLACK.index);
	        font5.setFontHeightInPoints((short) 10);
	        subHeader.setFont(font5);

	        String[] ports = port.split(",");

	        int record = 2;
	        int count = 0;
	        for (String port1 : ports) {
//	            Row row = excelsheet.createRow((short) record);
//	            excelsheet.addMergedRegion(new CellRangeAddress(record, record, 0, 3));
//	            Cell cell = row.createCell((short) 0);
//	            cell.setCellStyle(subHeader);
//	            cell.setCellValue(port1);

	        	Row row = excelsheet.createRow((short) record);
	        	CellRangeAddress mergedRegion = new CellRangeAddress(record, record, 0, 3);
	        	excelsheet.addMergedRegion(mergedRegion);
	        	Cell cell = row.createCell((short) 0);
	            cell.setCellStyle(subHeader);
	            cell.setCellValue(port1);
	        	
	            record = record + 1;
	          
	            for (int i = 0; i < AgencyTariffBean.size(); i++) {
	                if (port1.equals(AgencyTariffBean.get(i).getPort())) {
	                    row = excelsheet.createRow((short) record);

	                    cell = row.createCell((short) 0);
	                    cell.setCellStyle(my_style2);
	                    cell.setCellValue(AgencyTariffBean.get(i).getAgencychargetype());

	                    cell = row.createCell((short) 1);
	                    cell.setCellStyle(my_style3);
	                    cell.setCellValue(AgencyTariffBean.get(i).getGfs());

	                    cell = row.createCell((short) 2);
	                    cell.setCellStyle(my_style3);
	                    cell.setCellValue(AgencyTariffBean.get(i).getNongfs());

	                    cell = row.createCell((short) 3);
	                    cell.setCellStyle(my_style2);
	                    cell.setCellValue(AgencyTariffBean.get(i).getType());

	                    record = record + 1;
	                }
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private void setExcelSubHeader(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
	    try {
	        Row row = excelsheet.createRow((short) 1);

	        Cell cell = row.createCell((short) 0);
	        cell.setCellStyle(subHeaderStyle);
	        cell.setCellValue("AGENCY_CHARGE_TYPE");

	        cell = row.createCell((short) 1);
	        cell.setCellStyle(subHeaderStyle);
	        cell.setCellValue("MARSALINER");

	        cell = row.createCell((short) 2);
	        cell.setCellStyle(subHeaderStyle);
	        cell.setCellValue("Non-MARSALINER");

	        cell = row.createCell((short) 3);
	        cell.setCellStyle(subHeaderStyle);
	        cell.setCellValue("TYPE");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private void setExcelMainHeader(HSSFSheet excelsheet, HSSFCellStyle mainHeaderStyle, String port, String fromdate, String todate) {
	    Row row = excelsheet.createRow((short) 0);
	    excelsheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 3));
	    Cell cell = row.createCell((short) 0);
	    cell.setCellStyle(mainHeaderStyle);
	    cell.setCellValue("Active_Agency_tariff_Only - " + port);
	}



}
