package com.feedertech.mis.utilization;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.dashboardscreen.AdministratorBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

@Service
public class UtilizationServiceImpl implements UtilizationService {

	@Autowired
	UtilizationDao utilizationDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@SuppressWarnings("unchecked")
	@Override
	public List<SelectivityBean> getLoadingVesselList() {
		// TODO Auto-generated method stub
		return utilizationDao.getLoadingVesselList();
	}

	@Override
	public ChartBean getVesselPerformance(String vesselId, String slotId) {
		return utilizationDao.getVesselPerformance(vesselId, slotId);
	}

	@Override
	public ChartBean getVoyageList(String vesselId, String serviceId) {
		return utilizationDao.getVoyageList_new(vesselId, serviceId);
	}

	@Override
	public ChartBean getPortWiseReportDetails(String voyageId, String port, int portSeq) {
		// TODO Auto-generated method stub
		return utilizationDao.getPortWiseReportDetails(voyageId, port, portSeq);
	}

	@Override
	public boolean exportExcel(String sFilePath, List<AdministratorBean> utilizedReportlist, String vessel) {
		
		
		String Formcode = "F3507";
		String Exporttype=".xls";
		String ExportName="_utillizationReport";
		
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
			my_style2.setFillForegroundColor(HSSFColor.GREY_50_PERCENT.index);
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

			Font font2 = workbook.createFont();
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style3.setFont(font2);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Utilization Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style,vessel);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, utilizedReportlist, my_style1, my_style2, my_style3);

			for (int i = 0; i < 12; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, sFilePath, vessel);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, String vessel) {
		
		vessel = vessel.replace("'", "");
				
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 11));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(vessel + " - Utilization Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voyage");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Vessel Capacity");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Vessel Weight");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Utillized(TEUs)");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Utillized(Weight)");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("TEUs (%)");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Weight (%)");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Allocated Capacity");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Allocated Weight");

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Utilized (Alloc. TEUs) (%)");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Utilized (Alloc. Weight) (%)");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(HSSFSheet excelSheet, List<AdministratorBean> voyageWiseList, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		// TODO Auto-generated method stub
		int record = 3, sno = 1, firstRow = 0, lastRow = 0;
		try {

			for (AdministratorBean objAdministratorBean : voyageWiseList) {

				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 11; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				cell0 = row.createCell(1);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getVoyage());

				cell0 = row.createCell(2);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getVesselCapacity());

				cell0 = row.createCell(3);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getVesselWeight());

				cell0 = row.createCell(4);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getTeus());

				cell0 = row.createCell(5);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getWeight() == null ? 0 : objAdministratorBean.getWeight());

				cell0 = row.createCell(6);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getPercentage() == null ? 0 : objAdministratorBean.getPercentage());

				cell0 = row.createCell(7);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getWeightPercentage() == null ? 0 : objAdministratorBean.getWeightPercentage());

				cell0 = row.createCell(8);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getAllocatedVesselCapacity() == null ? 0 : objAdministratorBean.getAllocatedVesselCapacity());

				cell0 = row.createCell(9);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getAllocatedVesselWeight() == null ? 0 : objAdministratorBean.getAllocatedVesselWeight());

				cell0 = row.createCell(10);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getAllocatedVesselCapacityPerc() == null ? 0 : objAdministratorBean.getAllocatedVesselCapacityPerc());

				cell0 = row.createCell(11);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(objAdministratorBean.getAllocatedVesselWeightPerc() == null ? 0 : objAdministratorBean.getAllocatedVesselWeightPerc());

				firstRow = record;

				if (objAdministratorBean.getPortList().size() > 0) {
					for (int rw = 0; rw < objAdministratorBean.getPortList().size(); rw++) {
						AdministratorBean objVoyageWisePortList = objAdministratorBean.getPortList().get(rw);
						if (rw == 0) {

							Row rowsg = excelSheet.createRow((short) record++);
							// excelsheet.addMergedRegion(new
							// CellRangeAddress(subfirstRow, subfirstRow , 0,
							// 2));
							// subHederrow.setHeight((short) 350);
							// int count1 =3;

							Cell subRowCell = rowsg.createCell(0);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("");

							subRowCell = rowsg.createCell(1);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Port");

							subRowCell = rowsg.createCell(2);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Port Sequence");

							// excelsheet.addMergedRegion(new
							// CellRangeAddress(subfirstRow, subfirstRow
							// ,count1,count1 + 3 ));
							subRowCell = rowsg.createCell(3);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("TEUs");

							subRowCell = rowsg.createCell(4);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Weight");

							subRowCell = rowsg.createCell(5);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("TEUs (%)");

							subRowCell = rowsg.createCell(6);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Weight (%)");

							subRowCell = rowsg.createCell(7);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Allocated TEUs(%)");

							subRowCell = rowsg.createCell(8);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Allocated Weight (%)");

							subRowCell = rowsg.createCell(9);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Port Loaded");

							subRowCell = rowsg.createCell(10);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Port Efficiency");

							subRowCell = rowsg.createCell(11);
							subRowCell.setCellStyle(my_style1);
							subRowCell.setCellValue("Port Contribution");

							// subfirstRow =subfirstRow+1;

						}
						Row rowsg = excelSheet.createRow((short) record++);
						rowsg.setHeight((short) 350);
						// firstSgRow = record;
						Cell cell1 = rowsg.createCell(0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sno++);

						cell1 = rowsg.createCell(1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(objVoyageWisePortList.getPol());

						cell1 = rowsg.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(objVoyageWisePortList.getPortSequence());

						cell1 = rowsg.createCell(3);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getTeus() == null ? 0 : objVoyageWisePortList.getTeus());

						cell1 = rowsg.createCell(4);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getWeight() == null ? 0 : objVoyageWisePortList.getWeight());

						cell1 = rowsg.createCell(5);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getPercentage() == null ? 0 : objVoyageWisePortList.getPercentage());

						cell1 = rowsg.createCell(6);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getWeightPercentage() == null ? 0 : objVoyageWisePortList.getWeightPercentage());

						cell1 = rowsg.createCell(7);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getAllocatedVesselCapacityPerc() == null ? 0 : objVoyageWisePortList.getAllocatedVesselCapacityPerc());

						cell1 = rowsg.createCell(8);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getAllocatedVesselWeightPerc() == null ? 0 : objVoyageWisePortList.getAllocatedVesselWeightPerc());

						cell1 = rowsg.createCell(9);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getPortLoaded());

						cell1 = rowsg.createCell(10);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getPortEfficiency() == null ? 0 : objVoyageWisePortList.getPortEfficiency());

						cell1 = rowsg.createCell(11);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(objVoyageWisePortList.getPortContribution() == null ? 0 : objVoyageWisePortList.getPortContribution());

					}

				}
				lastRow = record;
				excelSheet.groupRow(firstRow, lastRow);
				excelSheet.setRowGroupCollapsed(firstRow, true);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(HSSFWorkbook myWorkBook, String path, String vessel) {
		
		if(vessel.contains(",")) {
			vessel = "MultiVessel";
		}else {
			vessel = vessel.replace("'", "");
		}
		
		
		String sOutFile = path + vessel + "_utillizationReport.xls";
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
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

	@Override
	public List<SelectivityBean> getslotList() {
		// TODO Auto-generated method stub
		return utilizationDao.getslotList();
	}

	@Override
	public boolean utilizationExportExcel(String exportFilesPath, String vesselId, String voyageId, String slotId, String filename) {

		
		
		String Formcode = "F3507";
		String Exporttype=".xlsx";
		String ExportName="utilization_rob";
		
		try {

			try {
				// Blank workbook
				XSSFWorkbook workbook = new XSSFWorkbook();

				XSSFCellStyle my_style = workbook.createCellStyle();
				my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style.setAlignment(my_style.ALIGN_LEFT);
				my_style.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
				// my_style.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font = workbook.createFont();
				font.setFontHeight((short) 200);
				font.setFontName("Calibri");
				font.setColor(HSSFColor.BLACK.index);
				font.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font.setItalic(true);
				font.setFontHeightInPoints((short) 11);
				my_style.setFont(font);
				
				XSSFCellStyle my_styleNew = workbook.createCellStyle();
				my_styleNew.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_styleNew.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_styleNew.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_styleNew.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_styleNew.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_styleNew.setAlignment(my_styleNew.ALIGN_CENTER);
				my_styleNew.setVerticalAlignment(VerticalAlignment.CENTER);
				my_styleNew.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
				// my_style.setFillPattern(my_style.SOLID_FOREGROUND);
				Font fontNew = workbook.createFont();
				fontNew.setFontHeight((short) 200);
				fontNew.setFontName("Calibri");
				fontNew.setColor(HSSFColor.BLACK.index);
				fontNew.setBoldweight(Font.BOLDWEIGHT_BOLD);
				fontNew.setItalic(true);
				fontNew.setFontHeightInPoints((short) 11);
				my_styleNew.setFont(fontNew);

				XSSFCellStyle my_style1 = workbook.createCellStyle();
				my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style1.setAlignment(my_style.ALIGN_CENTER);
				my_style1.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font1 = workbook.createFont();
				font1.setFontHeight((short) 200);
				font1.setFontName("Calibri");
				font1.setColor(HSSFColor.RED.index);
				font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font1.setFontHeightInPoints((short) 11);
				my_style1.setFont(font1);

				XSSFCellStyle my_style2 = workbook.createCellStyle();
				my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style2.setAlignment(my_style.ALIGN_CENTER);
				my_style2.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font2 = workbook.createFont();
				font2.setFontHeight((short) 200);
				font2.setFontName("Calibri");
				font2.setColor(HSSFColor.BLUE.index);
				font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font2.setFontHeightInPoints((short) 11);
				my_style2.setFont(font2);

				XSSFCellStyle my_style3 = workbook.createCellStyle();
				my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style3.setAlignment(my_style.ALIGN_CENTER);
				my_style3.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style3.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font3 = workbook.createFont();
				font3.setFontHeight((short) 200);
				font3.setFontName("Calibri");
				font3.setColor(HSSFColor.BLACK.index);
				font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font3.setFontHeightInPoints((short) 11);
				my_style3.setFont(font3);

				XSSFCellStyle my_style4 = workbook.createCellStyle();
				my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style4.setAlignment(my_style.ALIGN_CENTER);
				my_style4.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font4 = workbook.createFont();
				font4.setFontHeight((short) 200);
				font4.setFontName("Calibri");
				font4.setColor(HSSFColor.BROWN.index);
				font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font4.setFontHeightInPoints((short) 11);
				my_style4.setFont(font4);

				XSSFCellStyle my_style5 = workbook.createCellStyle();
				my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style5.setAlignment(my_style.ALIGN_CENTER);
				Font font5 = workbook.createFont();
				font5.setFontHeight((short) 200);
				font5.setFontName("Calibri");
				font5.setColor(HSSFColor.BLACK.index);
				font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font5.setFontHeightInPoints((short) 11);
				my_style5.setFont(font5);

				XSSFCellStyle my_style6 = workbook.createCellStyle();
				my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style6.setAlignment(my_style.ALIGN_CENTER);
				my_style6.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style6.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style6.setFillForegroundColor(HSSFColor.RED.index);
				my_style6.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font6 = workbook.createFont();
				font6.setFontHeight((short) 200);
				font6.setFontName("Calibri");
				font6.setColor(HSSFColor.YELLOW.index);
				font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font6.setFontHeightInPoints((short) 11);
				my_style6.setFont(font6);

				XSSFCellStyle my_style_green = workbook.createCellStyle();
				my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_green.setAlignment(my_style.ALIGN_LEFT);

				Font font_green = workbook.createFont();
				font_green.setColor(HSSFColor.GREEN.index);
				font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_green.setFont(font_green);

				XSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
				my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
				my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
				font_green.setColor(HSSFColor.GREEN.index);
				font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_green_right_align.setFont(font_green);

				XSSFCellStyle my_style_red = workbook.createCellStyle();
				my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_red.setAlignment(my_style.ALIGN_LEFT);

				Font font_red = workbook.createFont();
				font_red.setColor(HSSFColor.RED.index);
				font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_red.setFont(font_red);

				XSSFCellStyle my_style_red_right_align = workbook.createCellStyle();
				my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
				my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
				font_red.setColor(HSSFColor.RED.index);
				font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_red_right_align.setFont(font_red);

				List<Map<String, Object>> voyageList = utilizationDao.getVoyageList(vesselId, voyageId);

				XSSFSheet excelSheet = workbook.createSheet("Report");

				Map<String, String> summaryMap = new HashMap<>();

				generateReport(voyageList, excelSheet, slotId, my_style, my_style1, my_style2, my_style3, my_style4, my_style5, my_style6, summaryMap);
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					excelSheet.setColumnWidth(i, 3000);
				}

				XSSFSheet summaryExcelSheet = workbook.createSheet("Summary");

				generateSummaryReport(voyageList, summaryExcelSheet, slotId, my_style, my_style1, my_style2, my_style3, my_style4, my_style5, my_style6, summaryMap,my_styleNew);
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					summaryExcelSheet.setColumnWidth(i, 3000);
				}
				for (Map<String, Object> voyage : voyageList) {
					

					generateVoyageWiseReport(voyage, workbook, vesselId, voyageId, slotId, my_style, my_style1, my_style2, my_style3, my_style4, my_style5, my_style6,
							summaryMap,my_styleNew);

				
				}
				int numMerged = excelSheet.getNumMergedRegions();
				for (int i = 0; i < numMerged; i++) {
					CellRangeAddress mergedRegions = excelSheet.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);

				}

				int summarynumMerged = summaryExcelSheet.getNumMergedRegions();
				for (int i = 0; i < summarynumMerged; i++) {
					CellRangeAddress mergedRegions = summaryExcelSheet.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, summaryExcelSheet, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, summaryExcelSheet, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, summaryExcelSheet, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, summaryExcelSheet, workbook);

				}

				// export excell
				String sFileUrl = writeExcel(workbook, exportFilesPath, filename);
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
				// objGeneralLedger.setSuccess(true);
			} catch (Exception e) {
				// objGeneralLedger.setSuccess(false);
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return true;

	}

	private String writeExcel(XSSFWorkbook myWorkBook, String path, String filename) {

		String sOutFile = path + "/" + filename;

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
			url = path + "/" + filename;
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

	public double checkDoubleData(String value) {
		double val = 0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Math.round(Double.parseDouble(value));
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public void generateReport(List<Map<String, Object>> voyageList, XSSFSheet excelSheet, String slotId, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, Map<String, String> summaryMap) {
		int rowNum = 0;
		for (Map<String, Object> voyageObj : voyageList) {

			VesselArrivalReportBean voyageDetails = new VesselArrivalReportBean();
			voyageDetails.setVesselId(String.valueOf(voyageObj.get("VESSEL_ID")));
			voyageDetails.setVoyageId(String.valueOf(voyageObj.get("VOYAGE_ID")));
			List<Map<String, Object>> voyagePortList = utilizationDao.getVoyagePortList(voyageDetails);

			Map<String, Object> loadingDetails = utilizationDao.getLoadingDetails(voyageDetails.getVesselId(), voyageDetails.getVoyageId(), slotId,voyagePortList);
			Map<String, String> robDetails = utilizationDao.getROBDetails(voyageDetails.getVesselId(), voyageDetails.getVoyageId(), slotId);
			int podseq = utilizationDao.getPODSEQ(voyageDetails);
			
			List<Map<String, Object>> voyageAllocationList = utilizationDao.getVesselAllocationDetails(voyageDetails.getVoyageId(),slotId);
			double voyageAllocationTeus =0,voyageAllocationWeight=0;
			for (Map<String, Object> voyageAllocation : voyageAllocationList) {
			  voyageAllocationTeus=checkDoubleData(String.valueOf(voyageAllocation.get("TOTAL_TUES")));
			 voyageAllocationWeight= checkDoubleData(String.valueOf(voyageAllocation.get("Weight")));
			}

			Row row = excelSheet.createRow(rowNum);
			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, ((voyagePortList.size() + 5) * 2)));
			Cell cell = row.createCell(0);
			cell.setCellValue(String.valueOf(voyageObj.get("VESSEL_NAME")) + " " + String.valueOf(voyageObj.get("VOYAGE_ID")) + " -Voyage Start Date : "
					+ String.valueOf(voyageObj.get("SCH_START_DATE")) + " / Voyage Completion Date : " + String.valueOf(voyageObj.get("SCH_END_DATE")));
			cell.setCellStyle(my_style);
			rowNum = rowNum + 1;
			
			row = excelSheet.createRow(rowNum);
			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, ((voyagePortList.size() + 5) * 2)));
			cell = row.createCell(0);
			cell.setCellValue("Slot : "+utilizationDao.getSlotShortName(slotId));
			cell.setCellStyle(my_style);
			rowNum = rowNum + 1;

			row = excelSheet.createRow(rowNum);
			rowNum = commonExcelDesign(rowNum, 0, loadingDetails, robDetails, row, voyagePortList, excelSheet, my_style, my_style1, my_style2, my_style3, my_style4, my_style5, my_style6,
					summaryMap, voyageDetails.getVoyageId(),voyageAllocationTeus,voyageAllocationWeight,podseq);

		}
	}

	public void generateVoyageWiseReport(Map<String, Object> voyageObj, XSSFWorkbook workbook, String vesselId, String voyageId, String slotId, XSSFCellStyle my_style,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6,
			Map<String, String> summaryMap, XSSFCellStyle my_styleNew) {

		XSSFSheet voyageExcelSheet = workbook.createSheet(String.valueOf(voyageObj.get("VOYAGE_ID")));
		List<Map<String, Object>> slotList = utilizationDao.getSlotDetails(vesselId, voyageId, slotId);
		int rowNum = 0;
		for (Map<String, Object> slotObj : slotList) {
			VesselArrivalReportBean voyageDetails = new VesselArrivalReportBean();
			voyageDetails.setVesselId(String.valueOf(voyageObj.get("VESSEL_ID")));
			voyageDetails.setVoyageId(String.valueOf(voyageObj.get("VOYAGE_ID")));
			List<Map<String, Object>> voyagePortList = utilizationDao.getVoyagePortList(voyageDetails);
			int podseq = utilizationDao.getPODSEQ(voyageDetails);

			Map<String, Object> loadingDetails = utilizationDao.getLoadingDetails(voyageDetails.getVesselId(), voyageDetails.getVoyageId(),
					String.valueOf(slotObj.get("SLOT_CODE")),voyagePortList);
			Map<String, String> robDetails = utilizationDao.getROBDetails(voyageDetails.getVesselId(), voyageDetails.getVoyageId(), String.valueOf(slotObj.get("SLOT_CODE")));
			List<Map<String, Object>> voyageAllocationList = utilizationDao.getVesselAllocationDetails(voyageDetails.getVoyageId(),String.valueOf(slotObj.get("SLOT_CODE")));
			double voyageAllocationTeus =0,voyageAllocationWeight=0;
			for (Map<String, Object> voyageAllocation : voyageAllocationList) {
			  voyageAllocationTeus=checkDoubleData(String.valueOf(voyageAllocation.get("TOTAL_TUES")));
			 voyageAllocationWeight= checkDoubleData(String.valueOf(voyageAllocation.get("Weight")));
			}
			int countpol = 0;

			for (Map<String, Object> voyagePortObj : voyagePortList) {
				if (!String.valueOf(voyagePortObj.get("is_next_voyage")).equals("Y")) {
					countpol = countpol + 1;
				}
			}

			Row row = voyageExcelSheet.createRow(rowNum);
			voyageExcelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 1 + ((voyagePortList.size() + 5) * 2)));
			Cell cell = row.createCell(0);
			cell.setCellValue(String.valueOf(voyageObj.get("VESSEL_NAME")) + " " + String.valueOf(voyageObj.get("VOYAGE_ID")) + " -Voyage Start Date : "
					+ String.valueOf(voyageObj.get("SCH_START_DATE")) + " / Voyage Completion Date : " + String.valueOf(voyageObj.get("SCH_END_DATE")));
			cell.setCellStyle(my_style);
			rowNum = rowNum + 1;

			int colNum = 0;
			row = voyageExcelSheet.createRow(rowNum);
			voyageExcelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + countpol + 3, colNum, colNum));
			cell = row.createCell(colNum);
			cell.setCellValue(String.valueOf(slotObj.get("slot_name")));
			cell.setCellStyle(my_styleNew);
			// colNum = colNum + 1;

			rowNum = commonExcelDesign(rowNum, 1, loadingDetails, robDetails, row, voyagePortList, voyageExcelSheet, my_style, my_style1, my_style2, my_style3, my_style4, my_style5, my_style6,
					summaryMap, voyageDetails.getVoyageId(),voyageAllocationTeus,voyageAllocationWeight,podseq);
		}
		
		for (int i = 0; i < 100; i++) {
			// excelSheet.autoSizeColumn(i);
			voyageExcelSheet.setColumnWidth(i, 3000);
		}
		int numMerged = voyageExcelSheet.getNumMergedRegions();
		for (int i = 0; i < numMerged; i++) {
			CellRangeAddress mergedRegions = voyageExcelSheet.getMergedRegion(i);
			RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, voyageExcelSheet, workbook);
			RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, voyageExcelSheet, workbook);
			RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, voyageExcelSheet, workbook);
			RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, voyageExcelSheet, workbook);

		}

	}

	public int commonExcelDesign(int rowNum, int startColNum, Map<String, Object> loadingDetails, Map<String, String> robDetails, Row row,
			List<Map<String, Object>> voyagePortList, XSSFSheet excelSheet, XSSFCellStyle my_style, XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3,
			XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, Map<String, String> summaryMap, String voyage,
			double	voyageAllocationTeus,double voyageAllocationWeight,int podseq) {

		int colNum = startColNum;
		Cell cell = row.createCell(colNum);
		cell.setCellValue("POD");
		cell.setCellStyle(my_style1);
		colNum = colNum + 1;
		for (Map<String, Object> voyagePortObj : voyagePortList) {
			if (Integer.parseInt(voyagePortObj.get("PORT_SEQUENCE").toString())>podseq) {
				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue(String.valueOf(voyagePortObj.get("FROM_PORT_ID")));
				cell.setCellStyle(my_style1);
				colNum = colNum + 2;
			}
		}
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("TOTAL LOADING");
		cell.setCellStyle(my_style1);
		colNum = colNum + 2;
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("TOTAL ONBOARD");
		cell.setCellStyle(my_style2);
		colNum = colNum + 2;

		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("ALLOCATION");
		cell.setCellStyle(my_style4);
		colNum = colNum + 2;

		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("UTILIZATION");
		cell.setCellStyle(my_style4);
		colNum = colNum + 2;

		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("EXCESS");
		cell.setCellStyle(my_style4);
		colNum = colNum + 2;

		cell = row.createCell(colNum);
		cell.setCellValue("REEFER PLUGS");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + 1, colNum, colNum));
		cell = row.createCell(colNum);
		cell.setCellValue("REMARKS");
		cell.setCellStyle(my_style4);

		rowNum = rowNum + 1;

		colNum = startColNum;
		row = excelSheet.createRow(rowNum);
		cell = row.createCell(colNum);
		cell.setCellValue("POL");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		for (Map<String, Object> voyagePortObj : voyagePortList) {
			if (Integer.parseInt(voyagePortObj.get("PORT_SEQUENCE").toString())>podseq) {
				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style3);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("WGT");
				cell.setCellStyle(my_style3);
				colNum = colNum + 1;
			}
		}
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style3);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("WGT");
		cell.setCellStyle(my_style3);
		colNum = colNum + 1;
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("WGT");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("WGT");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("WGT");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("WGT");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style4);
		colNum = colNum + 1;

		rowNum = rowNum + 1;
		Map<String, String> totalmap = new HashMap<>();
		colNum = startColNum;
		row = excelSheet.createRow(rowNum);
		cell = row.createCell(colNum);
		cell.setCellValue("ROB");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		double totalteus = 0, totalwt = 0, totalrefer = 0;
		double robteus = 0, robWgt = 0;
		double onloadingteus = 0.0, onloadingwt = 0.0;
		for (Map<String, Object> voyagePortObj : voyagePortList) {
			if (Integer.parseInt(voyagePortObj.get("PORT_SEQUENCE").toString())>podseq) {
				robteus = checkDoubleData(robDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")) + "Teus"));
				robWgt = checkDoubleData(robDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")) + "WGT"));

				if (robteus != 0) {

					cell = row.createCell(colNum);
					cell.setCellValue(robteus);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;
					cell = row.createCell(colNum);
					cell.setCellValue(robWgt);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;
				} else {
					cell = row.createCell(colNum);
					cell.setCellValue("");
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;
					cell = row.createCell(colNum);
					cell.setCellValue("");
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;
				}

			}
		}
		totalteus = checkDoubleData(robDetails.get("ROB_TOTAL_TEUS"));
		totalwt = checkDoubleData(robDetails.get("ROB_TOTAL_WGT"));

		summaryMap.put("ROBLOADINGTEUS", String.valueOf(totalteus));
		summaryMap.put("ROBLOADINGWGT", String.valueOf(totalwt));
		summaryMap.put("ROBONBOARDINGTEUS", String.valueOf(totalteus));
		summaryMap.put("ROBONBOARDINGWGT", String.valueOf(totalwt));

		cell = row.createCell(colNum);
		cell.setCellValue(totalteus);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalwt);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		onloadingteus = onloadingteus + totalteus;
		onloadingwt = onloadingwt + totalwt;
		cell = row.createCell(colNum);
		cell.setCellValue(totalteus);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalwt);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(voyageAllocationTeus);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(voyageAllocationWeight);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue((Math.round(((totalteus)/voyageAllocationTeus)*100))+"%");
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue((Math.round(((totalwt)/voyageAllocationWeight)*100))+"%");
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalteus - voyageAllocationTeus);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalwt - voyageAllocationWeight);
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		if (totalrefer > 0) {
			cell = row.createCell(colNum);
			cell.setCellValue(totalrefer);
			cell.setCellStyle(my_style5);
		} else {
			cell = row.createCell(colNum);
			cell.setCellValue("");
			cell.setCellStyle(my_style5);
		}
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style5);
		colNum = colNum + 1;

		rowNum = rowNum + 1;

		for (Map<String, Object> voyagePortObj : voyagePortList) {
			if (!String.valueOf(voyagePortObj.get("is_next_voyage")).equals("Y")) {
				colNum = startColNum;
				row = excelSheet.createRow(rowNum);
				cell = row.createCell(colNum);
				cell.setCellValue(String.valueOf(voyagePortObj
						.get("FROM_PORT_ID")));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				totalteus = 0;
				totalwt = 0;
				totalrefer = 0;
				for (Map<String, Object> voyagePortObj2 : voyagePortList) {
					if (Integer.parseInt(voyagePortObj2.get("PORT_SEQUENCE").toString())>podseq) {
						double loadTeus = checkDoubleData(
								String.valueOf(loadingDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE"))
										+ String.valueOf(voyagePortObj2.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj2.get("PORT_SEQUENCE")) + "Teus")));

						double loadWGT = checkDoubleData(
								String.valueOf(loadingDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE"))
										+ String.valueOf(voyagePortObj2.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj2.get("PORT_SEQUENCE")) + "WGT")));
						if (loadTeus != 0.0) {

							cell = row.createCell(colNum);
							cell.setCellValue(loadTeus);
							cell.setCellStyle(my_style5);
							colNum = colNum + 1;
							cell = row.createCell(colNum);
							cell.setCellValue(loadWGT);
							cell.setCellStyle(my_style5);
							colNum = colNum + 1;

						} else {
							cell = row.createCell(colNum);
							cell.setCellValue("");
							cell.setCellStyle(my_style5);
							colNum = colNum + 1;
							cell = row.createCell(colNum);
							cell.setCellValue("");
							cell.setCellStyle(my_style5);
							colNum = colNum + 1;
						}
					}

				}
				totalteus = checkDoubleData(String.valueOf(
						loadingDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "TOTAL_TEUS")));
				totalwt = checkDoubleData(String.valueOf(
						loadingDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "TOTAL_WGT")));
				totalrefer = checkDoubleData(String.valueOf(
						loadingDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "TOTAL_REFFER")));

				cell = row.createCell(colNum);
				cell.setCellValue(totalteus);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue(totalwt);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;
				
				if (Integer.parseInt(voyagePortObj.get("PORT_SEQUENCE").toString())>podseq) {
					
					onloadingteus = (onloadingteus + totalteus)
							- checkDoubleData(robDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")) + "Teus"))
							- (checkDoubleData(String.valueOf(loadingDetails.get(
									String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "POD_TOTAL_TEUS"))));
					onloadingwt = (onloadingwt + totalwt)
							- checkDoubleData(robDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")) + "WGT"))
							- (checkDoubleData(String.valueOf(loadingDetails
									.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "POD_TOTAL_WGT"))));
				} else {
					onloadingteus = (onloadingteus + totalteus);
					onloadingwt = (onloadingwt + totalwt);
				}
				summaryMap.put(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim()
						+ "LOADINGTEUS", String.valueOf(totalteus));
				summaryMap.put(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim()
						+ "LOADINGWGT", String.valueOf(totalwt));
				summaryMap.put(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim()
						+ "ONBOARDINGTEUS", String.valueOf(robteus + onloadingteus));
				summaryMap.put(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim()
						+ "ONBOARDINGWGT", String.valueOf(robWgt + onloadingwt));

				summaryMap.put(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim()
						+ "REFFER", String.valueOf(totalrefer));
				cell = row.createCell(colNum);
				cell.setCellValue(robteus + onloadingteus);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue(robWgt + onloadingwt);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				totalmap.put("TOTALTEUS", String.valueOf(checkDoubleData(totalmap.get("TOTALTEUS")) + totalteus));

				totalmap.put("TOTALWEIGHT", String.valueOf(checkDoubleData(totalmap.get("TOTALWEIGHT")) + totalwt));
				totalmap.put("TOTALREFFER", String.valueOf(checkDoubleData(totalmap.get("TOTALREFFER")) + totalrefer));

				cell = row.createCell(colNum);
				cell.setCellValue(voyageAllocationTeus);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue(voyageAllocationWeight);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue((Math.round(((robteus + onloadingteus)/voyageAllocationTeus)*100))+"%");
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue((Math.round(((robWgt + onloadingwt)/voyageAllocationWeight)*100))+"%");
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue((robteus + onloadingteus)-voyageAllocationTeus);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue((robWgt + onloadingwt)-voyageAllocationWeight);
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				if (totalrefer > 0) {
					cell = row.createCell(colNum);
					cell.setCellValue(totalrefer);
					cell.setCellStyle(my_style5);
				} else {
					cell = row.createCell(colNum);
					cell.setCellValue("");
					cell.setCellStyle(my_style5);
				}
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("");
				cell.setCellStyle(my_style5);
				colNum = colNum + 1;

				rowNum = rowNum + 1;
			}
		}

		colNum = startColNum;
		row = excelSheet.createRow(rowNum);
		cell = row.createCell(colNum);
		cell.setCellValue("TOTAL");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;
		for (Map<String, Object> voyagePortObj : voyagePortList) {
			if (Integer.parseInt(voyagePortObj.get("PORT_SEQUENCE").toString())>podseq) {

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(loadingDetails
						.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "POD_TOTAL_TEUS")))
						+ checkDoubleData(robDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")) + "Teus")));
				cell.setCellStyle(my_style6);
				colNum = colNum + 1;
				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(
						loadingDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim() + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "POD_TOTAL_WGT")))
						+ checkDoubleData(robDetails.get(String.valueOf(voyagePortObj.get("FROM_PORT_ID")) + String.valueOf(voyagePortObj.get("PORT_SEQUENCE")) + "WGT")));
				cell.setCellStyle(my_style6);
				colNum = colNum + 1;

			}

		}
		double dtotalteus = checkDoubleData(totalmap.get("TOTALTEUS"));
		double dtotalwgt = checkDoubleData(totalmap.get("TOTALWEIGHT"));

		summaryMap.put(voyage + "TOTALLOADINGTEUS", String.valueOf(dtotalteus));
		summaryMap.put(voyage + "TOTALLOADINGWGT", String.valueOf(dtotalwgt));

		cell = row.createCell(colNum);
		cell.setCellValue(dtotalteus);
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(dtotalwgt);
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("-");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		double totalreffer = checkDoubleData(totalmap.get("TOTALREFFER"));

		if (totalreffer > 0) {
			cell = row.createCell(colNum);
			cell.setCellValue(totalreffer);
			cell.setCellStyle(my_style6);
		} else {
			cell = row.createCell(colNum);
			cell.setCellValue("");
			cell.setCellStyle(my_style6);
		}
		summaryMap.put(voyage + "TOTALREFFER", String.valueOf(totalreffer));
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style6);
		colNum = colNum + 1;

		rowNum = rowNum + 3;
		
		return rowNum;

	}

	public void generateSummaryReport(List<Map<String, Object>> voyageList, XSSFSheet excelSheet, String slotId, XSSFCellStyle my_style, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, Map<String, String> summaryMap, XSSFCellStyle my_styleNew) {

		int rowNum = 1;
		for (Map<String, Object> voyageObj : voyageList) {

			VesselArrivalReportBean voyageDetails = new VesselArrivalReportBean();
			voyageDetails.setVesselId(String.valueOf(voyageObj.get("VESSEL_ID")));
			voyageDetails.setVoyageId(String.valueOf(voyageObj.get("VOYAGE_ID")));
			List<Map<String, Object>> voyagePortList = utilizationDao.getVoyagePortList(voyageDetails);
			List<Map<String, Object>> voyageAllocationList = utilizationDao.getVesselAllocationDetails(voyageDetails.getVoyageId(),slotId);
			double voyageAllocationTeus =0,voyageAllocationWeight=0;
			for (Map<String, Object> voyageAllocation : voyageAllocationList) {
			  voyageAllocationTeus=checkDoubleData(String.valueOf(voyageAllocation.get("TOTAL_TUES")));
			 voyageAllocationWeight= checkDoubleData(String.valueOf(voyageAllocation.get("Weight")));
			}
			
			int countpol = 0;
			for (Map<String, Object> voyagePortObj : voyagePortList) {
				if (!String.valueOf(voyagePortObj.get("is_next_voyage")).equals("Y")) {
					countpol = countpol + 1;
				}
			}
			
			my_style.setWrapText(true);
			Row row = excelSheet.createRow(rowNum);
			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + countpol + 3, 0, 0));
			Cell cell = row.createCell(0);
			cell.setCellValue(String.valueOf(voyageObj.get("VESSEL_NAME")) + " " + String.valueOf(voyageObj.get("VOYAGE_ID")) + " -Voyage Start Date : "
					+ String.valueOf(voyageObj.get("SCH_START_DATE")) + " / Voyage Completion Date : " + String.valueOf(voyageObj.get("SCH_END_DATE")));
			cell.setCellStyle(my_style);
			
			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum , 1, 11));
			cell = row.createCell(1);
			cell.setCellValue("Slot : "+utilizationDao.getSlotShortName(slotId));
			cell.setCellStyle(my_styleNew);
			rowNum = rowNum + 1;

			int colNum = 1;
			row = excelSheet.createRow(rowNum);
			cell = row.createCell(colNum);
			cell.setCellValue("POD");
			cell.setCellStyle(my_style1);
			colNum = colNum + 1;

			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
			cell = row.createCell(colNum);
			cell.setCellValue("TOTAL LOADING");
			cell.setCellStyle(my_style1);
			colNum = colNum + 2;
			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
			cell = row.createCell(colNum);
			cell.setCellValue("TOTAL ONBOARD");
			cell.setCellStyle(my_style2);
			colNum = colNum + 2;

			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
			cell = row.createCell(colNum);
			cell.setCellValue("ALLOCATION");
			cell.setCellStyle(my_style4);
			colNum = colNum + 2;

			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
			cell = row.createCell(colNum);
			cell.setCellValue("UTILIZATION");
			cell.setCellStyle(my_style4);
			colNum = colNum + 2;

			excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
			cell = row.createCell(colNum);
			cell.setCellValue("SHORT /EXCESS");
			cell.setCellStyle(my_style4);
			colNum = colNum + 2;

			rowNum = rowNum + 1;

			colNum = 1;
			row = excelSheet.createRow(rowNum);
			cell = row.createCell(colNum);
			cell.setCellValue("POL");
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("TEUS");
			cell.setCellStyle(my_style3);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("WGT");
			cell.setCellStyle(my_style3);
			colNum = colNum + 1;
			cell = row.createCell(colNum);
			cell.setCellValue("TEUS");
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("WGT");
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("TEUS");
			cell.setCellStyle(my_style4);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("WGT");
			cell.setCellStyle(my_style4);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("TEUS");
			cell.setCellStyle(my_style4);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("WGT");
			cell.setCellStyle(my_style4);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("TEUS");
			cell.setCellStyle(my_style4);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("WGT");
			cell.setCellStyle(my_style4);
			colNum = colNum + 1;
			
			rowNum = rowNum +1;

			double robteus = checkDoubleData(summaryMap.get("ROBLOADINGTEUS"));
			double robwgt = checkDoubleData(summaryMap.get("ROBLOADINGWGT"));
			double robboadingteus = checkDoubleData(summaryMap.get("ROBONBOARDINGTEUS"));
			double robboadingwgt = checkDoubleData(summaryMap.get("ROBONBOARDINGWGT"));

			colNum = 1;
			row = excelSheet.createRow(rowNum);
			cell = row.createCell(colNum);
			cell.setCellValue("ROB");
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(robteus);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(robwgt);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(robboadingteus);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(robboadingwgt);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(voyageAllocationTeus);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(voyageAllocationWeight);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue((Math.round(((robboadingteus)/voyageAllocationTeus)*100))+"%");
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue((Math.round(((robboadingwgt)/voyageAllocationWeight)*100))+"%");
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(robboadingteus-voyageAllocationTeus);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(robboadingwgt-voyageAllocationWeight);
			cell.setCellStyle(my_style5);
			colNum = colNum + 1;

			rowNum = rowNum + 1;

			for (Map<String, Object> voyagePortObj : voyagePortList) {
				if (!String.valueOf(voyagePortObj.get("is_next_voyage")).equals("Y")) {
					colNum = 1;
					row = excelSheet.createRow(rowNum);
					cell = row.createCell(colNum);
					cell.setCellValue(String.valueOf(voyagePortObj.get("FROM_PORT_ID")));
					cell.setCellStyle(my_style2);
					colNum = colNum + 1;

					double loadingtues = checkDoubleData(summaryMap.get(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim()
							+ String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "LOADINGTEUS"));
					double loadingwgt = checkDoubleData(summaryMap.get(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim()
							+ String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "LOADINGWGT"));
					double boardingtues = checkDoubleData(summaryMap.get(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim()
							+ String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "ONBOARDINGTEUS"));
					double boardingwgt = checkDoubleData(summaryMap.get(voyagePortObj.get("VOYAGE_ID") + String.valueOf(voyagePortObj.get("FROM_PORT_ID")).trim()
							+ String.valueOf(voyagePortObj.get("PORT_SEQUENCE")).trim() + "ONBOARDINGWGT"));
					
					cell = row.createCell(colNum);
					cell.setCellValue(loadingtues);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue(loadingwgt);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue(boardingtues);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue(boardingwgt);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue(voyageAllocationTeus);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue(voyageAllocationWeight);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue((Math.round(((boardingtues)/voyageAllocationTeus)*100))+"%");
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					cell = row.createCell(colNum);
					cell.setCellValue((Math.round(((boardingwgt)/voyageAllocationWeight)*100))+"%");
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;
					 
						cell = row.createCell(colNum);
						cell.setCellValue((boardingtues)-voyageAllocationTeus);
						cell.setCellStyle(my_style5);
						colNum = colNum + 1;
					

					cell = row.createCell(colNum);
					cell.setCellValue((boardingwgt)-voyageAllocationWeight);
					cell.setCellStyle(my_style5);
					colNum = colNum + 1;

					rowNum = rowNum + 1;
				}
			}

			colNum = 1;
			row = excelSheet.createRow(rowNum);
			cell = row.createCell(colNum);
			cell.setCellValue("TOTAL");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(summaryMap.get(voyageObj.get("VOYAGE_ID") + "TOTALLOADINGTEUS")));
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(summaryMap.get(voyageObj.get("VOYAGE_ID") + "TOTALLOADINGWGT")));
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			
				cell = row.createCell(colNum);
				cell.setCellValue("-");
				cell.setCellStyle(my_style6);
				colNum = colNum + 1;
			

			cell = row.createCell(colNum);
			cell.setCellValue("-");
			cell.setCellStyle(my_style6);
			colNum = colNum + 1;

			rowNum = rowNum + 3;

		}

	}

	@Override
	public boolean performaExportExcel(String exportFilesPath, String serviceId, String vesselId, String voyageId, String slotId, String filename) {
		
		
		String Formcode = "F3507";
		String Exporttype=".xlsx";
		String ExportName="proforma_rvc";

		try {

			try {
				// Blank workbook
				XSSFWorkbook workbook = new XSSFWorkbook();

				XSSFCellStyle my_style = workbook.createCellStyle();
				my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style.setAlignment(my_style.ALIGN_LEFT);
				my_style.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
				// my_style.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font = workbook.createFont();
				font.setFontHeight((short) 200);
				font.setFontName("Calibri");
				font.setColor(HSSFColor.BLACK.index);
				font.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font.setItalic(true);
				font.setFontHeightInPoints((short) 11);
				my_style.setFont(font);

				XSSFCellStyle my_style1 = workbook.createCellStyle();
				my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style1.setAlignment(my_style.ALIGN_CENTER);
				my_style1.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font1 = workbook.createFont();
				font1.setFontHeight((short) 200);
				font1.setFontName("Calibri");
				font1.setColor(HSSFColor.RED.index);
				font1.setBoldweight(Font.COLOR_RED);
				font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font1.setFontHeightInPoints((short) 11);
				my_style1.setFont(font1);

				XSSFCellStyle my_style2 = workbook.createCellStyle();
				my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style2.setAlignment(my_style.ALIGN_CENTER);
				my_style2.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				//my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font2 = workbook.createFont();
				font2.setFontHeight((short) 200);
				font2.setFontName("Calibri");
				font2.setColor(HSSFColor.BLACK.index);
				font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font2.setFontHeightInPoints((short) 11);
				my_style2.setFont(font2);

				XSSFCellStyle my_style3 = workbook.createCellStyle();
				my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style3.setAlignment(my_style.ALIGN_CENTER);
				my_style3.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style3.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font3 = workbook.createFont();
				font3.setFontHeight((short) 200);
				font3.setFontName("Calibri");
				font3.setColor(HSSFColor.BLACK.index);
				font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font3.setFontHeightInPoints((short) 11);
				my_style3.setFont(font3);

				XSSFCellStyle my_style4 = workbook.createCellStyle();
				my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style4.setAlignment(my_style.ALIGN_CENTER);
				my_style4.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font4 = workbook.createFont();
				font4.setFontHeight((short) 200);
				font4.setFontName("Calibri");
				font4.setColor(HSSFColor.BROWN.index);
				font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font4.setFontHeightInPoints((short) 11);
				my_style4.setFont(font4);

				XSSFCellStyle my_style5 = workbook.createCellStyle();
				my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style5.setAlignment(my_style.ALIGN_CENTER);
				Font font5 = workbook.createFont();
				font5.setFontHeight((short) 200);
				font5.setFontName("Calibri");
				font5.setColor(HSSFColor.BLACK.index);
				font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font5.setFontHeightInPoints((short) 11);
				my_style5.setFont(font5);

				XSSFCellStyle my_style6 = workbook.createCellStyle();
				my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style6.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style6.setAlignment(my_style.ALIGN_CENTER);
				my_style6.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style6.setVerticalAlignment(VerticalAlignment.CENTER);
				my_style6.setFillForegroundColor(HSSFColor.RED.index);
				my_style6.setFillPattern(my_style.SOLID_FOREGROUND);
				Font font6 = workbook.createFont();
				font6.setFontHeight((short) 200);
				font6.setFontName("Calibri");
				font6.setColor(HSSFColor.YELLOW.index);
				font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font6.setFontHeightInPoints((short) 11);
				my_style6.setFont(font6);

				XSSFCellStyle my_style_green = workbook.createCellStyle();
				my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_green.setAlignment(my_style.ALIGN_LEFT);

				Font font_green = workbook.createFont();
				font_green.setColor(HSSFColor.GREEN.index);
				font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_green.setFont(font_green);

				XSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
				my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
				my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
				font_green.setColor(HSSFColor.GREEN.index);
				font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_green_right_align.setFont(font_green);

				XSSFCellStyle my_style_red = workbook.createCellStyle();
				my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_red.setAlignment(my_style.ALIGN_LEFT);

				Font font_red = workbook.createFont();
				font_red.setColor(HSSFColor.RED.index);
				font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_red.setFont(font_red);

				XSSFCellStyle my_style_red_right_align = workbook.createCellStyle();
				my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
				my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
				font_red.setColor(HSSFColor.RED.index);
				font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
				my_style_red_right_align.setFont(font_red);

				
				List<VoyageBean> voyageList =  utilizationDao.getAllVoyageList(serviceId,vesselId,voyageId);				
				XSSFSheet excelSheet = workbook.createSheet("EBOUND");
				XSSFSheet excelSheet1 = workbook.createSheet("WBOUND");
				XSSFSheet excelSheet2 = workbook.createSheet("EBOUND AVERAGE");
				XSSFSheet excelSheet3 = workbook.createSheet("WBOUND AVERAGE");
				XSSFSheet excelSheet5 = workbook.createSheet("JEA - SOH");
				
				
				int rowNum =1;
				for(VoyageBean bean :voyageList) {
					System.out.println(bean.getVoyageId());
				

				List<Map<String, Object>> voyageDesc = utilizationDao.getVoyageDesc(bean.getVoyageId());
				List<Map<String, Object>> eBound = utilizationDao.getLoadingPorts(bean.getVoyageId(),"POL");				
				Map<String, Object> eloadingteus = utilizationDao.getLoadingTeus(bean.getVoyageId(), "POL");
				List<Map<String, Object>> slotlist = utilizationDao.getLoadingSlot(bean.getVoyageId()) ;
				Map<String, Object>  vesselallocation = utilizationDao.getVesselAllocationSlotWiseDetails(bean.getVoyageId()) ;
				Map<String, Object> eNhsloadingteus = utilizationDao.getNhsLoadingTeus(bean.getVoyageId(), "POL");
				Map<String, Object>  serviceallocation = utilizationDao.getServiceAllocationSlotWiseDetails(bean.getVoyageId());

				
				rowNum =generateEWBoundSheet(excelSheet,workbook,voyageDesc,eBound,
						my_style1,my_style2,"E",eloadingteus,slotlist,vesselallocation,eNhsloadingteus,serviceallocation,rowNum);
				rowNum = rowNum +3;				 
				}
				rowNum =1;
				for(VoyageBean bean :voyageList) {
					
					List<Map<String, Object>> voyageDesc = utilizationDao.getVoyageDesc(bean.getVoyageId());
					List<Map<String, Object>> wBound = utilizationDao.getLoadingPorts(bean.getVoyageId(),"POD");
					Map<String, Object> wloadingteus = utilizationDao.getLoadingTeus(bean.getVoyageId(), "POD");
					List<Map<String, Object>> slotlist = utilizationDao.getLoadingSlot(bean.getVoyageId()) ;
					Map<String, Object>  vesselallocation = utilizationDao.getVesselAllocationSlotWiseDetails(bean.getVoyageId()) ;
					Map<String, Object> wNhsloadingteus = utilizationDao.getNhsLoadingTeus(bean.getVoyageId(), "POD");
					Map<String, Object>  serviceallocation = utilizationDao.getServiceAllocationSlotWiseDetails(bean.getVoyageId());
					
					

			      rowNum =	generateEWBoundSheet(excelSheet1,workbook,voyageDesc,wBound,
						my_style1,my_style2,"W",wloadingteus,slotlist,vesselallocation,wNhsloadingteus,serviceallocation,rowNum);
			      rowNum = rowNum +3;
				}
				int numMerged = excelSheet.getNumMergedRegions();
				for (int i = 0; i < numMerged; i++) {
					CellRangeAddress mergedRegions = excelSheet.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet, workbook);

				}
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					excelSheet.setColumnWidth(i, 3000);
				}

				
				 numMerged = excelSheet1.getNumMergedRegions();
				for (int i = 0; i < numMerged; i++) {
					CellRangeAddress mergedRegions = excelSheet1.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet1, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet1, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet1, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet1, workbook);

				}
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					excelSheet1.setColumnWidth(i, 3000);
				}

				
				generateJEASOHSheet(excelSheet5,workbook,my_style1,my_style2,
						serviceId,vesselId,voyageId);
				numMerged = excelSheet5.getNumMergedRegions();
				for (int i = 0; i < numMerged; i++) {
					CellRangeAddress mergedRegions = excelSheet5.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet5, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet5, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet5, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet5, workbook);

				}
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					excelSheet5.setColumnWidth(i, 3000);
				}
				
				
				generatEWAverageSheet(excelSheet2,workbook,
						 my_style1, my_style2,"E", voyageId, serviceId, vesselId);
				numMerged = excelSheet2.getNumMergedRegions();
				for (int i = 0; i < numMerged; i++) {
					CellRangeAddress mergedRegions = excelSheet2.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet2, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet2, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet2, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet2, workbook);

				}
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					excelSheet2.setColumnWidth(i, 3000);
				}
				

				generatEWAverageSheet(excelSheet3,workbook,
						 my_style1, my_style2,"W", voyageId, serviceId, vesselId);
				
				numMerged = excelSheet3.getNumMergedRegions();
				for (int i = 0; i < numMerged; i++) {
					CellRangeAddress mergedRegions = excelSheet3.getMergedRegion(i);
					RegionUtil.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet3, workbook);
					RegionUtil.setBorderRight(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet3, workbook);
					RegionUtil.setBorderTop(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet3, workbook);
					RegionUtil.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM, mergedRegions, excelSheet3, workbook);

				}
				for (int i = 0; i < 100; i++) {
					// excelSheet.autoSizeColumn(i);
					excelSheet3.setColumnWidth(i, 3000);
				}
				



				// export excell
				String sFileUrl = writeExcel(workbook, exportFilesPath, filename);
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
				// objGeneralLedger.setSuccess(true);
			} catch (Exception e) {
				// objGeneralLedger.setSuccess(false);
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return true;

	}

	private int generateJEASOHSheet(XSSFSheet excelSheet,XSSFWorkbook workbook,XSSFCellStyle my_style1,XSSFCellStyle my_style2,
			String serviceId,String vesselId,String voyageId) {
		
		List<VoyageBean> jeaSohVoyageList =  utilizationDao.getJeaSohVoyageList(serviceId,vesselId,voyageId);	
		int rowNum = 1;
		int colNum = 1;
		Row row = excelSheet.createRow(rowNum); 
		Cell cell = row.createCell(colNum);
		cell.setCellValue("WEEK");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("VESSEL");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum+1));
		cell = row.createCell(colNum);
		cell.setCellValue("MARSALINER");
		cell.setCellStyle(my_style1);
		colNum = colNum+2;
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum+1));
		cell = row.createCell(colNum);
		cell.setCellValue("MILAHA");
		cell.setCellStyle(my_style1);
		colNum = colNum+2;
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum+1));
		cell = row.createCell(colNum);
		cell.setCellValue("TWF");
		cell.setCellStyle(my_style1);
		colNum = colNum+2;
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum+1));
		cell = row.createCell(colNum);
		cell.setCellValue("XPF");
		cell.setCellStyle(my_style1);
		colNum = colNum+2;
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum+1, colNum, colNum));
		cell = row.createCell(colNum);
		cell.setCellValue("TUES");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum+1, colNum, colNum));
		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		rowNum = rowNum + 1;

		colNum = 1;
		row = excelSheet.createRow(rowNum); 
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style1);
		colNum = colNum+1;
		rowNum = rowNum +1;
		double totalGFSTeus=0,totalGFSWgt =0,totalMilahaTeus=0,totalMilahaWgt=0,totalTwfTeus=0,totalTwfWgt =0,totalXpfTeus=0,totalXpfWgt=0;
		
		for(VoyageBean bean :jeaSohVoyageList) {
			Map<String, Object> details = utilizationDao.getJEASOHLoadingTeus(bean.getVoyageId());
			
			colNum = 1;
			row = excelSheet.createRow(rowNum); 
			cell = row.createCell(colNum);
			cell.setCellValue(String.valueOf(details.get("WEEK")));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(String.valueOf(bean.getVoyageId()));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue("JEA- SOH");
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("GFSTEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("GFSWGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("MILAHATEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("MILAHAWGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("TWFTEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("TWFWGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("XPFTEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("XPFWGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("TOTALTEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(details.get("TOTALWGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum+1;
			rowNum = rowNum+1;
			totalGFSTeus = totalGFSTeus+checkDoubleData(String.valueOf(details.get("GFSTEUS")));
			totalGFSWgt  = totalGFSWgt+checkDoubleData(String.valueOf(details.get("GFSWGT")));
			totalMilahaTeus  = totalMilahaTeus+checkDoubleData(String.valueOf(details.get("MILAHATEUS")));
			totalMilahaWgt  = totalMilahaWgt+checkDoubleData(String.valueOf(details.get("MILAHAWGT")));
			totalTwfTeus  = totalTwfTeus+checkDoubleData(String.valueOf(details.get("TWFTEUS")));
			totalTwfWgt  = totalTwfWgt+checkDoubleData(String.valueOf(details.get("TWFWGT")));
			totalXpfTeus  = totalXpfTeus+checkDoubleData(String.valueOf(details.get("XPFTEUS")));
			totalXpfWgt  = totalXpfWgt+checkDoubleData(String.valueOf(details.get("XPFWGT")));
					
		}
		
		colNum = 1;
		row = excelSheet.createRow(rowNum); 
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("TOTAL");
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalGFSTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalGFSWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalMilahaTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalMilahaWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalTwfTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalTwfWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalXpfTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalXpfWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalGFSTeus+totalMilahaTeus+totalTwfTeus+totalXpfTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(totalGFSWgt+totalMilahaWgt+totalTwfWgt+totalXpfWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		rowNum = rowNum+1;		
		
		colNum = 1;
		row = excelSheet.createRow(rowNum); 
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("");
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue("AVERAGE");
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalGFSTeus/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalGFSWgt/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalMilahaTeus/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalMilahaWgt/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalTwfTeus/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalTwfWgt/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalXpfTeus/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalXpfWgt/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round((totalGFSTeus+totalMilahaTeus+totalTwfTeus+totalXpfTeus)/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round((totalGFSWgt+totalMilahaWgt+totalTwfWgt+totalXpfWgt)/jeaSohVoyageList.size()));
		cell.setCellStyle(my_style2);
		colNum = colNum+1;
		rowNum = rowNum+1;		
	
		return rowNum;
		
	
		
	}
	
	private void generatEWAverageSheet(XSSFSheet excelSheet,XSSFWorkbook workbook,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, String type, String voyageId, String sectorId, String vesselId) {
		int rowNum = 1;

		List<Map<String, Object>> list = null; utilizationDao.getEWAverage(sectorId, vesselId, voyageId, "POL");
		if(type.equals("E")) {
			list = utilizationDao.getEWAverage(sectorId, vesselId, voyageId, "POL");
		}else {
			list = utilizationDao.getEWAverage(sectorId, vesselId, voyageId, "POD");
		}
		double vslAllTeus = 0, vslAllWgt = 0, khlTeus = 0, khlWgt = 0, jeaTeus = 0, jeaWgt = 0, sohTeus = 0, sohWgt = 0, dtotalTeus = 0, dtotalWgt = 0, utill = 0, alloc = 0,
				shortexcess = 0, utilTeus = 0, utilWgt = 0;
		int count = 0;
		String previousmonth = "";
		Row row = null;
		Cell cell = null;
		for (Map<String, Object> obj : list) {
			int colNum = 1;
			if (!previousmonth.equals(String.valueOf(obj.get("MM")))) {
				if(rowNum!=1) { 
					generateEWTotal(excelSheet, rowNum, vslAllTeus, vslAllWgt, khlTeus, khlWgt, jeaTeus, jeaWgt, sohTeus, sohWgt, dtotalTeus, dtotalWgt, utill, alloc, shortexcess, utilTeus, utilWgt, count, my_style1);;
					vslAllTeus = 0; vslAllWgt = 0; khlTeus = 0; khlWgt = 0; jeaTeus = 0; jeaWgt = 0; sohTeus = 0; sohWgt = 0; dtotalTeus = 0; dtotalWgt = 0;
					utill = 0; alloc = 0;shortexcess = 0; utilTeus = 0; utilWgt = 0;count = 0;
					
					rowNum = rowNum + 3;
				}
				
				

				row = excelSheet.createRow(rowNum);
				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + 2, colNum, colNum));
				cell = row.createCell(colNum);
				cell.setCellValue("WEEK");
				cell.setCellStyle(my_style1);
				colNum = colNum + 1;

				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 12));
				cell = row.createCell(colNum);
				cell.setCellValue(obj.get("sector_id") + " " + type + "/B FINAL UTILIZATION - " + String.valueOf(obj.get("MM")));
				cell.setCellStyle(my_style1);

				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + 1, colNum + 13, colNum + 16));
				cell = row.createCell(colNum + 13);
				cell.setCellValue("NHS IMPORT MOVES - BASIS 1400 MOVES");
				cell.setCellStyle(my_style1);
				colNum = colNum + 1;
				rowNum = rowNum + 1;

				colNum = 2;

				row = excelSheet.createRow(rowNum);
				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum + 1, colNum, colNum));
				cell = row.createCell(colNum);
				cell.setCellValue("VSL & VOY");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue("VSL ALLOCATION");
				cell.setCellStyle(my_style2);
				colNum = colNum + 2;
				if(type.equals("E")) {
				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue("EX. KHL");
				cell.setCellStyle(my_style2);
				colNum = colNum + 2;

				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue("EX. JEA");
				cell.setCellStyle(my_style2);
				colNum = colNum + 2;

				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue("EX. SOH");
				cell.setCellStyle(my_style2);
				colNum = colNum + 2;
				}else {										

					excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
					cell = row.createCell(colNum);
					cell.setCellValue("EX- NHS");
					cell.setCellStyle(my_style2);
					colNum = colNum + 2;

					excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
					cell = row.createCell(colNum);
					cell.setCellValue("EX-MUN");
					cell.setCellStyle(my_style2);
					colNum = colNum + 2;

					excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
					cell = row.createCell(colNum);
					cell.setCellValue("EX-HZR");
					cell.setCellStyle(my_style2);
					colNum = colNum + 2;
					
				}
				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue("TOTAL TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 2;

				excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
				cell = row.createCell(colNum);
				cell.setCellValue("UTILIZATION %");
				cell.setCellStyle(my_style2);
				colNum = colNum + 2;
				rowNum = rowNum + 1;

				colNum = 3;
				row = excelSheet.createRow(rowNum);
				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TONS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TONS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TONS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TONS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TONS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TEUS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("TONS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("ALLOC");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("UTILIZ.");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				cell = row.createCell(colNum);
				cell.setCellValue("SHORT/EXCESS");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				rowNum = rowNum + 1;

			}
			double totalteus = 0,totalWgt=0;
			List<Map<String, Object>> allocationList = utilizationDao.getVesselAllocationDetails(String.valueOf(obj.get("voyage_id")), "'BA1000','C01225','C01224','C00991'");
			List<Map<String, Object>> serviceList = utilizationDao.getServiceAllocationDetails(String.valueOf(obj.get("voyage_id")));
			Map<String, Object> nhsobj = null;
			if(type.equals("E")) {
				nhsobj = utilizationDao.getNhsLoadingWithoutTeus(String.valueOf(obj.get("voyage_id")), "POL");
			}else {
				nhsobj = utilizationDao.getNhsLoadingWithoutTeus(String.valueOf(obj.get("voyage_id")), "POD");
			}

			colNum = 1;
			row = excelSheet.createRow(rowNum);
			cell = row.createCell(colNum);
			cell.setCellValue(String.valueOf(obj.get("week")));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			cell = row.createCell(colNum);
			cell.setCellValue(String.valueOf(obj.get("voyage_id")));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			for (Map<String, Object> allobj : allocationList) {
				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(allobj.get("TOTAL_TUES"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				vslAllTeus = vslAllTeus + checkDoubleData(String.valueOf(allobj.get("TOTAL_TUES")));
				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(allobj.get("Weight"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				vslAllWgt = vslAllWgt + checkDoubleData(String.valueOf(allobj.get("Weight")));
			}
			if(type.equals("E")) {
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(obj.get("KHL_teus"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			khlTeus = khlTeus + checkDoubleData(String.valueOf(obj.get("KHL_teus")));

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(obj.get("KHL_total_weight"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			khlWgt = khlWgt + checkDoubleData(String.valueOf(obj.get("KHL_total_weight")));

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(obj.get("JEA_teus"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			jeaTeus = jeaTeus + checkDoubleData(String.valueOf(obj.get("JEA_teus")));

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(obj.get("JEA_total_weight"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			jeaWgt = jeaWgt + checkDoubleData(String.valueOf(obj.get("JEA_total_weight")));

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(obj.get("SOH_teus"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			sohTeus = sohTeus + checkDoubleData(String.valueOf(obj.get("SOH_teus")));

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(obj.get("SOH_total_weight"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			sohWgt = sohWgt + checkDoubleData(String.valueOf(obj.get("SOH_total_weight")));
			
			totalteus = checkDoubleData(String.valueOf(obj.get("KHL_teus"))) + checkDoubleData(String.valueOf(obj.get("JEA_teus")))
					+ checkDoubleData(String.valueOf(obj.get("SOH_teus")));
			totalWgt = checkDoubleData(String.valueOf(obj.get("KHL_total_weight"))) + checkDoubleData(String.valueOf(obj.get("JEA_total_weight")))
					+ checkDoubleData(String.valueOf(obj.get("SOH_total_weight")));

			dtotalTeus = dtotalTeus + totalteus;
			dtotalWgt = dtotalWgt + totalWgt;
			}else {

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(obj.get("NHS_teus"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				khlTeus = khlTeus + checkDoubleData(String.valueOf(obj.get("NHS_teus")));

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(obj.get("NHS_total_weight"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				khlWgt = khlWgt + checkDoubleData(String.valueOf(obj.get("NHS_total_weight")));

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(obj.get("MUN_teus"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				jeaTeus = jeaTeus + checkDoubleData(String.valueOf(obj.get("MUN_teus")));

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(obj.get("MUN_total_weight"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				jeaWgt = jeaWgt + checkDoubleData(String.valueOf(obj.get("MUN_total_weight")));

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(obj.get("HZR_teus"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				sohTeus = sohTeus + checkDoubleData(String.valueOf(obj.get("HZR_teus")));

				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(obj.get("HZR_total_weight"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				sohWgt = sohWgt + checkDoubleData(String.valueOf(obj.get("HZR_total_weight")));
				
				totalteus = checkDoubleData(String.valueOf(obj.get("MUN_teus"))) + checkDoubleData(String.valueOf(obj.get("NHS_teus")))
						+ checkDoubleData(String.valueOf(obj.get("HZR_teus")));
				totalWgt = checkDoubleData(String.valueOf(obj.get("MUN_total_weight"))) + checkDoubleData(String.valueOf(obj.get("NHS_total_weight")))
						+ checkDoubleData(String.valueOf(obj.get("HZR_total_weight")));

				dtotalTeus = dtotalTeus + totalteus;
				dtotalWgt = dtotalWgt + totalWgt;
				
			}
			cell = row.createCell(colNum);
			cell.setCellValue(totalteus);
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(totalWgt);
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			for (Map<String, Object> allobj : allocationList) {
				cell = row.createCell(colNum);
				cell.setCellValue(Math.round((totalteus / checkDoubleData(String.valueOf(allobj.get("TOTAL_TUES")))) * 100) + "%");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;

				utilTeus = utilTeus + ((totalteus / checkDoubleData(String.valueOf(allobj.get("TOTAL_TUES")))) * 100);

				cell = row.createCell(colNum);
				cell.setCellValue(Math.round(((totalWgt / checkDoubleData(String.valueOf(allobj.get("Weight")))) * 100)) + "%");
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				utilWgt = utilWgt + (totalWgt / checkDoubleData(String.valueOf(allobj.get("Weight")))) * 100;
			}
			for (Map<String, Object> allobj : serviceList) {
				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(allobj.get("TOTAL_NHS_MOVES"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				utill = utill + checkDoubleData(String.valueOf(allobj.get("TOTAL_NHS_MOVES")));
			}

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(nhsobj.get("TEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			alloc = alloc + checkDoubleData(String.valueOf(nhsobj.get("TEUS")));
			for (Map<String, Object> allobj : serviceList) {
				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(nhsobj.get("TEUS"))) - checkDoubleData(String.valueOf(allobj.get("TOTAL_NHS_MOVES"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				shortexcess = shortexcess + checkDoubleData(String.valueOf(allobj.get("TOTAL_NHS_MOVES")));
			}
			rowNum = rowNum + 1;
			previousmonth = String.valueOf(obj.get("MM"));
			count = count + 1;
		}
		generateEWTotal(excelSheet, rowNum, vslAllTeus, vslAllWgt, khlTeus, khlWgt, jeaTeus, jeaWgt, sohTeus, sohWgt, dtotalTeus, dtotalWgt, utill, alloc, shortexcess, utilTeus, utilWgt, count, my_style1);;
	}
	private void generateEWTotal(XSSFSheet excelSheet,int rowNum,double vslAllTeus, double vslAllWgt, double khlTeus, double khlWgt,double jeaTeus, double jeaWgt, double sohTeus,
			double sohWgt, double totalTeus, double totalWgt, double utill, double alloc, double shortexcess, double utilTeus, double utilWgt, int count, XSSFCellStyle my_style2) {

		int colNum = 2;
		Row row = excelSheet.createRow(rowNum);
		Cell cell = row.createCell(colNum);
		cell.setCellValue("TOTAL");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(vslAllTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(vslAllWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(khlTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(khlWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(jeaTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(jeaWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(sohTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(sohWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalWgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round((totalTeus / vslAllTeus) * 100) + "%");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round((totalWgt / vslAllWgt) * 100) + "%");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(utill);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(alloc);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(shortexcess);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		rowNum = rowNum + 1;

		colNum = 2;
		row = excelSheet.createRow(rowNum);
		cell = row.createCell(colNum);
		cell.setCellValue("AVERAGE");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(vslAllTeus/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(vslAllWgt/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(khlTeus/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(khlWgt/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(jeaTeus/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(jeaWgt/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(sohTeus/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(sohWgt/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalTeus/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(totalWgt/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(((totalTeus / vslAllTeus) * 100)/count) + "%");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(((totalWgt / vslAllWgt) * 100)/count) + "%");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(utill/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(alloc/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round(shortexcess/count));
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

	
	}
	private int generateEWBoundSheet(XSSFSheet excelSheet,XSSFWorkbook workbook,List<Map<String, Object>> voyageDesc,List<Map<String, Object>> ewBound,
			XSSFCellStyle my_style1,XSSFCellStyle my_style2,String type,Map<String, Object> ewloadingteus,List<Map<String, Object>> slotlist,
			Map<String, Object>  vesselallocation,Map<String, Object> ewNhsloadingteus,Map<String, Object>  ewServiceAllocation,int rowNum) {
		
		int colNum = 1;
		Row row = excelSheet.createRow(rowNum);
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum +6+(ewBound.size()*2)));
		Cell cell = row.createCell(colNum);
		cell.setCellValue("");
		for (Map<String, Object> obj : voyageDesc) {
		cell.setCellValue(String.valueOf(obj.get("desc"))+" -"+type+"/B FINAL UTILIZATION");
		}
		cell.setCellStyle(my_style1);
		 
		
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum+1, colNum +7+(ewBound.size()*2), colNum +9+(ewBound.size()*2)));
		cell = row.createCell(colNum +7+(ewBound.size()*2));
		cell.setCellValue("NHS IMPORT MOVES - BASIS 1400 MOVES");
		cell.setCellStyle(my_style1);
		colNum = colNum + 1;
		rowNum = rowNum + 1;

		colNum = 1;
		row = excelSheet.createRow(rowNum);
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum+1, colNum, colNum));
		cell = row.createCell(colNum);
		cell.setCellValue("OPR");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("VSL ALLOCATION");
		cell.setCellStyle(my_style2);
		colNum = colNum + 2;
		
		for (Map<String, Object> obj : ewBound) {
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("EX- "+String.valueOf(obj.get("last_3_port")) +" - "+String.valueOf(obj.get("sail_dt")));
		cell.setCellStyle(my_style2);
		colNum = colNum + 2;
		}
		 				
		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("TOTAL TEUS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 2;

		excelSheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, colNum, colNum + 1));
		cell = row.createCell(colNum);
		cell.setCellValue("UTILIZATION %");
		cell.setCellStyle(my_style2);
		colNum = colNum + 2;
	    rowNum = rowNum + 1;

		colNum = 2;
		row = excelSheet.createRow(rowNum);
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		  
		for (Map<String, Object> obj : ewBound) {
			cell = row.createCell(colNum);
			cell.setCellValue("TEUS");
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue("TONS");
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
		}
		 
		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TEUS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("TONS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		
		cell = row.createCell(colNum);
		cell.setCellValue("ALLOC");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("UTILIZ.");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue("SHORT/EXCESS");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		rowNum = rowNum + 1;
		
	double totalallocationTeus=0,totalallocationwgt=0,totalTeus=0,totalWgt =0,totalnhsAll =0,totalnhsutill=0;
		for (Map<String, Object> obj : slotlist) {
			
			colNum = 1;
			row = excelSheet.createRow(rowNum);
			cell = row.createCell(colNum);
			cell.setCellValue(String.valueOf(obj.get("SLOT_NAME")));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1; 
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(vesselallocation.get(String.valueOf(obj.get("SLOT_CODE"))+"TEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;


			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(vesselallocation.get(String.valueOf(obj.get("SLOT_CODE"))+"WGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			double totalteus =0,totalwgt=0;
			for (Map<String, Object> bobj : ewBound) {
				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+String.valueOf(obj.get("SLOT_CODE"))+"TEUS"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;


				cell = row.createCell(colNum);
				cell.setCellValue(checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+String.valueOf(obj.get("SLOT_CODE"))+"WGT"))));
				cell.setCellStyle(my_style2);
				colNum = colNum + 1;
				
				totalteus = totalteus +checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+String.valueOf(obj.get("SLOT_CODE"))+"TEUS")));
				totalwgt = totalwgt +checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+String.valueOf(obj.get("SLOT_CODE"))+"WGT")));
			}
			cell = row.createCell(colNum);
			cell.setCellValue(totalteus);
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(totalwgt);
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			
			cell = row.createCell(colNum);
			cell.setCellValue(Math.round((totalteus/checkDoubleData(String.valueOf(vesselallocation.get(String.valueOf(obj.get("SLOT_CODE"))+"TEUS"))))*100)+"%");
			cell.setCellStyle(my_style2); 
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(Math.round((totalwgt/checkDoubleData(String.valueOf(vesselallocation.get(String.valueOf(obj.get("SLOT_CODE"))+"WGT"))))*100)+"%"); 
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(ewServiceAllocation.get(String.valueOf(obj.get("SLOT_CODE"))+"NHSMOVES"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(ewNhsloadingteus.get(String.valueOf(obj.get("SLOT_CODE"))+"TEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;

			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(ewNhsloadingteus.get(String.valueOf(obj.get("SLOT_CODE"))+"TEUS")))-checkDoubleData(String.valueOf(ewServiceAllocation.get(String.valueOf(obj.get("SLOT_CODE"))+"NHSMOVES"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			rowNum = rowNum + 1;
			
			totalnhsAll  = totalnhsAll  +checkDoubleData(String.valueOf(ewServiceAllocation.get(String.valueOf(obj.get("SLOT_CODE"))+"NHSMOVES")));
			totalnhsutill  = totalnhsutill  +checkDoubleData(String.valueOf(ewNhsloadingteus.get(String.valueOf(obj.get("SLOT_CODE"))+"TEUS")));
			totalTeus = totalTeus +totalteus;
			totalWgt = totalWgt +totalwgt;

			totalallocationwgt = totalallocationwgt +checkDoubleData(String.valueOf(vesselallocation.get(String.valueOf(obj.get("SLOT_CODE"))+"WGT")));
			totalallocationTeus = totalallocationTeus +checkDoubleData(String.valueOf(vesselallocation.get(String.valueOf(obj.get("SLOT_CODE"))+"TEUS")));
	 
			
		}
		

		
		colNum = 1;
		row = excelSheet.createRow(rowNum);
		cell = row.createCell(colNum);
		cell.setCellValue("Total");
		cell.setCellStyle(my_style2);
		colNum = colNum + 1; 
		cell = row.createCell(colNum);
		cell.setCellValue(totalallocationTeus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;


		cell = row.createCell(colNum);
		cell.setCellValue(totalallocationwgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		double totalteus =0,totalwgt=0;
		for (Map<String, Object> bobj : ewBound) {
			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+"TOTALTEUS"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;


			cell = row.createCell(colNum);
			cell.setCellValue(checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+"TOTALWGT"))));
			cell.setCellStyle(my_style2);
			colNum = colNum + 1;
			
			totalteus = totalteus +checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+"TOTALTEUS")));
			totalwgt = totalwgt +checkDoubleData(String.valueOf(ewloadingteus.get(String.valueOf(bobj.get("port"))+"TOTALWGT")));
		}
		cell = row.createCell(colNum);
		cell.setCellValue(totalteus);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalwgt);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		
		cell = row.createCell(colNum);
		cell.setCellValue(Math.round((totalteus/totalallocationTeus)*100)+"%");
		cell.setCellStyle(my_style2); 
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(Math.round((totalWgt/totalallocationwgt)*100)+"%"); 
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		
		cell = row.createCell(colNum);
		cell.setCellValue(totalnhsAll);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalnhsutill);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;

		cell = row.createCell(colNum);
		cell.setCellValue(totalnhsutill-totalnhsAll);
		cell.setCellStyle(my_style2);
		colNum = colNum + 1;
		
		
		return rowNum;
		
	}

	@Override
	public List<SelectivityBean> getServiceVoyageList(String serviceId) {
		// TODO Auto-generated method stub
		return utilizationDao.getServiceVoyageList(serviceId);
	}
}
