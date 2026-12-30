package com.feedertech.operations.vesselreport.terminaldepaturereport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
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

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryBean;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryDTO;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotIterateBean;

@Service
public class TerminalDepartureReportServiceImpl implements TerminalDepartureReportService {
	@Autowired
	TerminalDepartureReportDAO tdrDao;

	/**
	 * Getting Loading Summary Details
	 */

	@Override
	public FinalLoadingSummaryResultBean getViewLoadingSummary(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		try {
			objResultBean = getViewLoadingSummaryDetails(objFinalLoadingSummaryDTO);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	public FinalLoadingSummaryResultBean getViewLoadingSummaryDetails(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		FinalLoadingSummaryBean objFinalLoadingSummaryBean = new FinalLoadingSummaryBean();
		List<LoadingSummaryBean> alLoadingSummaryDetails = new ArrayList<>();
		List<LoadingSummaryContainerBean> alLoadingSummaryDetailsWithContainer = new ArrayList<>();
		List<LoadingSummarySlotBean> slotWiseTotalLoadingSummary = new ArrayList<>();
		List<LoadingSummarySlotBean> slotWithportandTotLoadingSummary = new ArrayList<>();
		List<LoadingSummaryBean> slotheaderList = new ArrayList<>();

		String vessel = "", voyage = "", pol = "", polName = "", podName = "", pod = "";
		int polSequence = 0;
		try {

			vessel = objFinalLoadingSummaryDTO.getVessel();
			voyage = objFinalLoadingSummaryDTO.getVoyage();
			pol = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getPol());
			pod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getPod());

			if (!pol.equals("")) {
				String pollist[] = getStringSplit(pol);
				polSequence = Integer.parseInt(pollist[0]);
				polName = pollist[1];
			}

			if (!pod.equals("")) {
				String podlist[] = getStringSplit(pod);
				podName = podlist[1];
			}
			if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flsSubmit")) {
				alLoadingSummaryDetailsWithContainer = tdrDao.getViewLoadingSummaryDetails(vessel, voyage, polName, polSequence, podName);
				slotheaderList = tdrDao.getSlotHeaderList(voyage, polName, polSequence, podName);
				slotWithportandTotLoadingSummary = tdrDao.getViewSlotwithPortList(voyage, polName, polSequence, podName);
				slotWiseTotalLoadingSummary = tdrDao.getSlotBasedTotalList(voyage, polName, polSequence, podName);
				objResultBean.setSlotHeaderList(slotheaderList);
				objResultBean.setSlotPortWiseLoadingSummary(slotWithportandTotLoadingSummary);
				objResultBean.setSlotTotalLoadingSummary(slotWiseTotalLoadingSummary);
			}

			objFinalLoadingSummaryBean.setVesselName(objFinalLoadingSummaryDTO.getVessel());
			objResultBean.setObjflsBean(objFinalLoadingSummaryBean);
			objResultBean.setGetLoadingSummaryDetailsWthCont(alLoadingSummaryDetailsWithContainer);
			objResultBean.setGetLoadingSummaryDetails(alLoadingSummaryDetails);

			if (objResultBean.getGetLoadingSummaryDetailsWthCont().size() > 0) {
				objResultBean.setSuccess(true);
			} else {
				objResultBean.setErrors("RecordsEmpty");
				objResultBean.setSuccess(false);
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return objResultBean;
	}

	/**
	 * Check For Agents based on Userid
	 * 
	 * @param podName
	 * @param polName
	 */

	public String[] getStringSplit(String text) {
		String[] str = text.split("-");
		return str;
	}

	/**
	 * Excel Export
	 */

	@Override
	public boolean exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName) {
		boolean isSuccess = false;
		List<LoadingSummaryContainerBean> loadingSummaryMasterDetails = null;
		List<LoadingSummarySlotIterateBean> slotEachRowPortList = null;

		List<LoadingSummarySlotBean> slotSubTotalDetails = null;
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		FinalLoadingSummaryDTO objflsdtobean = new FinalLoadingSummaryDTO();
		try {
//			System.out.println("voyage mani=" + obJLoadingSummaryDTOBean.getVoyage());
			objflsdtobean.setMethodName("flsSubmit");
			objflsdtobean.setVessel(obJLoadingSummaryDTOBean.getVessel());
//			System.out.println(objflsdtobean.getVessel());
			objflsdtobean.setVoyage(obJLoadingSummaryDTOBean.getVoyage());
			String pol = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getPol());

			/**
			 * Excel Export Passing Only vessel, voyage and pol
			 */
			objflsdtobean.setPol(pol);
			objflsdtobean.setPod(CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getPod()));
			objResultBean = getViewLoadingSummaryDetails(objflsdtobean);
			loadingSummaryMasterDetails = objResultBean.getGetLoadingSummaryDetailsWthCont();
			List slotHeaderList = objResultBean.getSlotHeaderList();
			slotEachRowPortList = obJLoadingSummaryDTOBean.getSlotIterateBeanExport();
			slotSubTotalDetails = obJLoadingSummaryDTOBean.getSlotSubTotalExport();
			String pol1 = "";
			String pod = "";
			int polSeq = 0;
			if (obJLoadingSummaryDTOBean.getPol() != null && !obJLoadingSummaryDTOBean.getPol().isEmpty()) {
				String polArr[] = obJLoadingSummaryDTOBean.getPol().trim().split("-");
				polSeq = Integer.parseInt(polArr[0]);
				pol1 = polArr[1];
//				System.out.println("Excel Export pol=" + pol);
			}
			if (obJLoadingSummaryDTOBean.getPod() != null && !obJLoadingSummaryDTOBean.getPod().isEmpty()) {
				String podlist[] = getStringSplit(obJLoadingSummaryDTOBean.getPod());
				pod = podlist[1];
			}

			TerminalDepartureBean tdrBean = tdrDao.vesselDetails(obJLoadingSummaryDTOBean.getVessel(), obJLoadingSummaryDTOBean.getVoyage(), pol1,
					polSeq, pod);
			excelExport(loadingSummaryMasterDetails, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, filepath, fileName, tdrBean);

//			System.out.println("Excel Completed");
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private void excelExport(List<LoadingSummaryContainerBean> loadingSummaryMasterDetails, List slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails, String filepath,
			String fileName, TerminalDepartureBean tdrBean) {
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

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

			XSSFCellStyle labelStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			labelStyle.setFont(font3);
			labelStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			labelStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			labelStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			labelStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			labelStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("TerminalDepartureReport");

			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, labelStyle, tdrBean);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			setExcelRows(excelsheet, loadingSummaryMasterDetails, workbook, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, subHeaderStyle,
					tdrBean);

			if (fileName.equalsIgnoreCase("")) {
				fileName = "TerminalDepartureReport";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 40));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Terminal Departure Report To Agents");
		setMergingStyle(row, mainHeaderstyle, 1, 40);

	}

	private void setFinalLoadingSummaryVoyageDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle labelStyle,
			TerminalDepartureBean tdrBean) {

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

		int rowCount = 2;
		Row row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Vessel Name");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getVesselName());
		setMergingStyle(row, my_style2, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Voyage");
		setMergingStyle(row, labelStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getVoyageNo());
		setMergingStyle(row, my_style2, 7, 7);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 8, 9));
		cell = row.createCell((short) 8);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Service");
		setMergingStyle(row, labelStyle, 9, 9);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 10, 11));
		cell = row.createCell((short) 10);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getSectorName());
		setMergingStyle(row, labelStyle, 11, 11);

		rowCount = 3;
		row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Port");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getPortCode());
		setMergingStyle(row, my_style2, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Date");
		setMergingStyle(row, labelStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getDate());
		setMergingStyle(row, my_style2, 7, 7);

		rowCount = 4;
		row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Vessel Arrival Time ");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getVesselArrivalTime());
		setMergingStyle(row, my_style2, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Vessel Berthed Time");
		setMergingStyle(row, labelStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getVesselBerthedTime());
		setMergingStyle(row, my_style2, 7, 7);

		rowCount = 5;
		row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Commenced Operation");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getCommencedOpr());
		setMergingStyle(row, my_style2, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Completed Operation");
		setMergingStyle(row, labelStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getCompletedOpr());
		setMergingStyle(row, my_style2, 7, 7);

		rowCount = 6;
		row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Sld Port");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 7));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getSldPort());
		setMergingStyle(row, my_style2, 3, 7);

		rowCount = 7;
		row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Next Port");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getNextPort());
		setMergingStyle(row, my_style2, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("ETA Next Port");
		setMergingStyle(row, labelStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getEtaNextPort());
		setMergingStyle(row, my_style2, 7, 7);

		rowCount = 8;
		row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell = row.createCell((short) 0);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Sailing Draft FWD");
		setMergingStyle(row, labelStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getSailingDraftFwd());
		setMergingStyle(row, my_style2, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(labelStyle);
		cell.setCellValue("Sailing Draft AFT");
		setMergingStyle(row, labelStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(tdrBean.getSailingDraftAft());
		setMergingStyle(row, my_style2, 7, 7);
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow((short) 10);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 40; i++) {
				excelsheet.autoSizeColumn(i);
			}
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM51-20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM51-40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SPECIAL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SHIPMENT");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLING TERMS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL REFER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL OOGSLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL MOVES");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, List<LoadingSummaryContainerBean> loadingSummaryMasterDetails, XSSFWorkbook workbook,
			List slotHeaderList, List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails,
			XSSFCellStyle subHeaderStyle, TerminalDepartureBean tdrBean) {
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

			int rCount = 11;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0,oogi20=0,oogi40=0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0,soogi20=0,toogi20=0,soogi40=0,toogi40=0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			for (int i = 0; i < loadingSummaryMasterDetails.size(); i++) {
				/* oldPod = objBean.getPod(); */

				if (i == 0) {

					Row row = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
					stm20 += loadingSummaryMasterDetails.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
					stm40 += loadingSummaryMasterDetails.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
					stm45 += loadingSummaryMasterDetails.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
					std20 += loadingSummaryMasterDetails.get(i).getD20();
					td20 += std20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
					std40 += loadingSummaryMasterDetails.get(i).getD40();
					td40 += std40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
					std45 += loadingSummaryMasterDetails.get(i).getD45();
					td45 += std45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
					str20 += loadingSummaryMasterDetails.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
					str40 += loadingSummaryMasterDetails.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
					stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
					stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
					stri20 += loadingSummaryMasterDetails.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
					stri40 += loadingSummaryMasterDetails.get(i).getrI40();
					tri40 += stri40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
					stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
					sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
					stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
					tTotal += stTotal;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
					stweight += loadingSummaryMasterDetails.get(i).getWeight();
					tWeight += stweight;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
					stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
					tMH40 += stMH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
					stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
					tDH40 += stDH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
					stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
					tRH40 += stRH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
					stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
					tDI20 += stDI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
					stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
					tDI40 += stDI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
					stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
					tMI20 += stMI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
					stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
					tMI40 += stMI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
					stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
					stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
					tFLEXI40 += stFLEXI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
					stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
					tIm51 += stIm51;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
					stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
					tIm40 += stIm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
					stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
					soogi20+= loadingSummaryMasterDetails.get(i).getOogi20();
					toogi20 += soogi20;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
					soogi40+= loadingSummaryMasterDetails.get(i).getOogi40();
					toogi40 += soogi40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
					stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
					tTotalempty += stTotalempty;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
					stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
					tTotalRefer += stTotalRefer;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
					stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
					tTotOOgslot += stTotOogslot;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
					stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
					tTEM += stTEM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
					stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
					tTLM += stTLM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
					stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
					tTotMoves += stTotMoves;

					rCount = rCount + 1;
				} else {

					if (loadingSummaryMasterDetails.get(i).getPod().equals(loadingSummaryMasterDetails.get(i - 1).getPod())) {

						Row row1 = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += loadingSummaryMasterDetails.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += loadingSummaryMasterDetails.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += loadingSummaryMasterDetails.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += loadingSummaryMasterDetails.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += loadingSummaryMasterDetails.get(i).getD40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += loadingSummaryMasterDetails.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += loadingSummaryMasterDetails.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += loadingSummaryMasterDetails.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += loadingSummaryMasterDetails.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += loadingSummaryMasterDetails.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += loadingSummaryMasterDetails.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += loadingSummaryMasterDetails.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += loadingSummaryMasterDetails.get(i).getTotalTues();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += loadingSummaryMasterDetails.get(i).getWeight();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += loadingSummaryMasterDetails.get(i).getmH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += loadingSummaryMasterDetails.get(i).getDH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += loadingSummaryMasterDetails.get(i).getrH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += loadingSummaryMasterDetails.get(i).getdI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += loadingSummaryMasterDetails.get(i).getdI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += loadingSummaryMasterDetails.get(i).getmI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += loadingSummaryMasterDetails.get(i).getmI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						soogi20+= loadingSummaryMasterDetails.get(i).getOogi20();
						toogi20+= loadingSummaryMasterDetails.get(i).getOogi20();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						soogi40+= loadingSummaryMasterDetails.get(i).getOogi40();
						toogi40+= loadingSummaryMasterDetails.get(i).getOogi40();
						
						
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getShipment());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();

						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i - 1).getPod());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI);
						stFLEXI = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm51);
						stIm51 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm40);
						stIm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;
						
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(soogi20);
						soogi20 = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(soogi40);
						soogi40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalempty);
						stTotalempty = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalRefer);
						stTotalRefer = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotOogslot);
						stTotOogslot = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTEM);
						stTEM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTLM);
						stTLM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotMoves);
						stTotMoves = 0;

						rCount = rCount + 1;

						Row row3 = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += stm20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += stm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += stm45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += std20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += std40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += std45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += str20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += str40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += stoog20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += stoog40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += stri20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += stri40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += stTotal20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += sTotal40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += stTotal;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += stweight;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += stMH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += stDH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += stRH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += stDI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += stDI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += stMI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += stMI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += stFLEXI;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += stFLEXI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += stoogslotLoss;
						
						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						soogi20 += loadingSummaryMasterDetails.get(i).getOogi20();
						toogi20 += soogi20;
						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						soogi40 += loadingSummaryMasterDetails.get(i).getOogi40();
						toogi40 += soogi40;
						

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getShipment());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += stTotalempty;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += stTotalRefer;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += stTotOogslot;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += stTEM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += stTLM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += stTotMoves;

						rCount = rCount + 1;
					}

				}

				if (i == loadingSummaryMasterDetails.size() - 1) {

					Row row4 = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i).getPod());

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI);
					stFLEXI = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm51);
					stIm51 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm40);
					stIm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(soogi20);
					soogi20 = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(soogi40);
					soogi40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalempty);
					stTotalempty = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalRefer);
					stTotalRefer = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotOogslot);
					stTotOogslot = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTEM);
					stTEM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTLM);
					stTLM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotMoves);
					stTotMoves = 0;

					rCount = rCount + 1;

					Row row5 = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm51);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogi20);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogi40);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalempty);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalRefer);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotOOgslot);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTEM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTLM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotMoves);

					globalGrandTotal = rCount + 2;
				}

			}
			setBunkerDetails(excelsheet, workbook, subHeaderStyle, tdrBean, globalGrandTotal);
			globalGrandTotal = globalGrandTotal + tdrBean.getBunkerQtyList().size() + 10;
			slotCalculationMethod(excelsheet, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, workbook, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setBunkerDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, TerminalDepartureBean tdrBeanObj,
			int rowCount) {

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
		System.out.println("bunker excel qtry row count::" + rowCount);
		rowCount = rowCount + 1;
		Row row = excelsheet.createRow((short) rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Bunker");
		setMergingStyle(row, subHeaderStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell(2);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Arrival(MT)");
		setMergingStyle(row, subHeaderStyle, 3, 3);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell(4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Departure(MT)");
		setMergingStyle(row, subHeaderStyle, 5, 5);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell(6);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Received(MT)");
		setMergingStyle(row, subHeaderStyle, 7, 7);

		for (int bunkerRow = 0; bunkerRow < tdrBeanObj.getBunkerQtyList().size(); bunkerRow++) {
			TerminalDepartureBean tdrBean = (TerminalDepartureBean) tdrBeanObj.getBunkerQtyList().get(bunkerRow);
			rowCount = rowCount + 1;
			Row row2 = excelsheet.createRow((short) rowCount);
			excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(totalStyle);
			cell2.setCellValue(tdrBean.getBunkerName());
			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style3);

			excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
			cell2 = row2.createCell(2);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellStyle(my_style3);
			cell2.setCellValue(tdrBean.getArrivalQty());

			cell2 = row2.createCell(3);
			cell2.setCellStyle(my_style3);

			excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
			cell2 = row2.createCell(4);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(tdrBean.getDepartureQty());
			cell2 = row2.createCell(5);
			cell2.setCellStyle(my_style3);

			excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
			cell2 = row2.createCell(6);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(tdrBean.getReceivedQty());
			cell2 = row2.createCell(7);
			cell2.setCellStyle(my_style3);

		}
		rowCount = rowCount + 2;
		Row row2 = excelsheet.createRow((short) rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		Cell cell2 = row2.createCell(0);
		cell2.setCellStyle(totalStyle);
		cell2.setCellValue("Remarks");
		setMergingStyle(row2, totalStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 7));
		cell2 = row2.createCell(2);
		cell2.setCellStyle(my_style2);
		cell2.setCellValue(tdrBeanObj.getRemarks());
		setMergingStyle(row2, my_style2, 3, 7);

		rowCount = rowCount + 1;
		row2 = excelsheet.createRow((short) rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell2 = row2.createCell(0);
		cell2.setCellStyle(totalStyle);
		cell2.setCellValue("Arrival Remarks");
		setMergingStyle(row2, totalStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 7));
		cell2 = row2.createCell(2);
		cell2.setCellStyle(my_style2);
		cell2.setCellValue(tdrBeanObj.getArrivalRemarks());
		setMergingStyle(row2, my_style2, 3, 7);

		rowCount = rowCount + 1;
		row2 = excelsheet.createRow((short) rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		cell2 = row2.createCell(0);
		cell2.setCellStyle(totalStyle);
		cell2.setCellValue("Departure Remarks");
		setMergingStyle(row2, totalStyle, 1, 1);

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 7));
		cell2 = row2.createCell(2);
		cell2.setCellStyle(my_style2);
		cell2.setCellValue(tdrBeanObj.getDepartureRemarks());
		setMergingStyle(row2, my_style2, 3, 7);

	}

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void slotCalculationMethod(XSSFSheet excelsheet, List<LoadingSummaryBean> slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails, XSSFWorkbook workbook,
			int globalGrandTotal, XSSFCellStyle subHeaderStyle) {
		int finaltotal20 = 0, finaltotal40 = 0, finaltotaltues = 0;
		double finalweight = 0.0, finalSlotLoss = 0.0;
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

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);

		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int slotHeadeIndex = 0; slotHeadeIndex < slotHeaderList.size(); slotHeadeIndex++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotHeaderList.get(slotHeadeIndex).getSlotName());
			excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 4));

			cell = row.createCell(slotPosition + 1);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 2);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 3);
			cell.setCellStyle(subHeaderStyle);
			cell = row.createCell(slotPosition + 4);
			cell.setCellStyle(subHeaderStyle);

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");

			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");

			cell1 = row1.createCell(slotPosition + 4);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Slot Loss");

			slotPosition += 4;
		}

		cell = row.createCell(++slotPosition);

		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 4));
		cell = row.createCell(slotPosition + 1);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 2);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 3);
		cell.setCellStyle(subHeaderStyle);
		cell = row.createCell(slotPosition + 4);
		cell.setCellStyle(subHeaderStyle);

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");

		cell1 = row1.createCell(slotPosition + 3);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");

		cell1 = row1.createCell(slotPosition + 4);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Slot Loss");

		globalGrandTotal = globalGrandTotal + 2;
		for (int slotRow = 0; slotRow < slotEachRowPortList.size(); slotRow++) {

			Row row2 = excelsheet.createRow((short) globalGrandTotal);
			int slotTotIndex = 2;
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getPol());

			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getPod());
			int length = slotEachRowPortList.get(slotRow).getSlotList().size();
			for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
				cell2 = row2.createCell(slotTotIndex);
				cell2.setCellStyle(my_style3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotal20());

				cell2 = row2.createCell(slotTotIndex + 1);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTota40());

				cell2 = row2.createCell(slotTotIndex + 2);
				cell2.setCellStyle(my_style3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotaltues());

				cell2 = row2.createCell(slotTotIndex + 3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalweight());

				cell2 = row2.createCell(slotTotIndex + 4);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalSlotLoss());

				slotTotIndex = slotTotIndex + 5;
			}

			cell2 = row2.createCell(slotTotIndex);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal20());
			finaltotal20 += slotEachRowPortList.get(slotRow).getFinaltotal20();

			cell2 = row2.createCell(slotTotIndex + 1);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal40());
			finaltotal40 += slotEachRowPortList.get(slotRow).getFinaltotal40();

			cell2 = row2.createCell(slotTotIndex + 2);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotaltues());
			finaltotaltues += slotEachRowPortList.get(slotRow).getFinaltotaltues();

			cell2 = row2.createCell(slotTotIndex + 3);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalweight());
			finalweight += slotEachRowPortList.get(slotRow).getFinaltotalweight();

			cell2 = row2.createCell(slotTotIndex + 4);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalSlotLoss());

			finalSlotLoss += slotEachRowPortList.get(slotRow).getFinaltotalSlotLoss();
			globalGrandTotal++;
		}

		int subTotalCellIndex = 2;
		Row row3 = excelsheet.createRow((short) globalGrandTotal);
		Cell cell3 = row3.createCell(0);
		cell3.setCellStyle(totalStyle);
		cell3.setCellValue("Sub Total For " + slotEachRowPortList.get(0).getPol());
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, (short) 1));

		for (int slotSubtotalindx = 0; slotSubtotalindx < slotSubTotalDetails.size(); slotSubtotalindx++) {
			cell3 = row3.createCell(subTotalCellIndex);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotal20());

			cell3 = row3.createCell(subTotalCellIndex + 1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTota40());

			cell3 = row3.createCell(subTotalCellIndex + 2);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotaltues());

			cell3 = row3.createCell(subTotalCellIndex + 3);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotalweight());

			cell3 = row3.createCell(subTotalCellIndex + 4);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotalSlotLoss());

			subTotalCellIndex = subTotalCellIndex + 5;
		}

		cell3 = row3.createCell(subTotalCellIndex);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finaltotal20);

		cell3 = row3.createCell(subTotalCellIndex + 1);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finaltotal40);

		cell3 = row3.createCell(subTotalCellIndex + 2);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finaltotaltues);

		cell3 = row3.createCell(subTotalCellIndex + 3);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finalweight);

		cell3 = row3.createCell(subTotalCellIndex + 4);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finalSlotLoss);

		int grandTotalCellIndex = 2;

		int grandTotalRow = globalGrandTotal + 1;

		Row row4 = excelsheet.createRow((short) grandTotalRow);
		Cell cell4 = row4.createCell(0);
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Grand Total");
		excelsheet.addMergedRegion(new CellRangeAddress((short) grandTotalRow, (short) grandTotalRow, 0, (short) 1));
		setMergingStyle(row4, totalStyle, 1, 1);

		for (int slotGrandtotalindx = 0; slotGrandtotalindx < slotSubTotalDetails.size(); slotGrandtotalindx++) {
			cell4 = row4.createCell(grandTotalCellIndex);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotal20());

			cell4 = row4.createCell(grandTotalCellIndex + 1);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTota40());

			cell4 = row4.createCell(grandTotalCellIndex + 2);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotaltues());

			cell4 = row4.createCell(grandTotalCellIndex + 3);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotalweight());

			cell4 = row4.createCell(grandTotalCellIndex + 4);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotalSlotLoss());

			grandTotalCellIndex = grandTotalCellIndex + 5;
		}

		cell4 = row4.createCell(grandTotalCellIndex);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finaltotal20);

		cell4 = row4.createCell(grandTotalCellIndex + 1);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finaltotal40);

		cell4 = row4.createCell(grandTotalCellIndex + 2);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finaltotaltues);

		cell4 = row4.createCell(grandTotalCellIndex + 3);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finalweight);

		cell4 = row4.createCell(grandTotalCellIndex + 4);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finalSlotLoss);

	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		//filePath="E:/Excel export";
		String fileName = filePath + "/" + filePathName + ".xlsx";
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
	public TerminalDepartureBean vesselDetails(String vesselId, String voyage, String polName, int polSequence, String podName) {
		return tdrDao.vesselDetails(vesselId, voyage, polName, polSequence, podName);
	}

}
