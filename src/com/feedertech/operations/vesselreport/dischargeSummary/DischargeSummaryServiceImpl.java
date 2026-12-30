package com.feedertech.operations.vesselreport.dischargeSummary;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDAO;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotIterateBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageDAO;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

@Service
public class DischargeSummaryServiceImpl implements DischargeSummaryService {

	@Autowired
	DischargeSummaryDAO objDischargeSummaryDAO;

	@Autowired
	LoadingSummaryDAO objLoadingSummaryDAO;

	@Autowired
	SlotMessageDAO objSlotMessageDAO;

	/**
	 * Getting Loading Summary Details
	 */
	@Override
	public DischargeSummaryResultBean getViewLoadingSummary(DischargeSummaryDTO objDischargeSummaryDTO) {
		DischargeSummaryResultBean objResultBean = new DischargeSummaryResultBean();
		try {
			objResultBean = getViewLoadingSummaryDtls(objDischargeSummaryDTO);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	public DischargeSummaryResultBean getViewLoadingSummaryDtls(DischargeSummaryDTO objDischargeSummaryDTO) {
		DischargeSummaryResultBean objResultBean = new DischargeSummaryResultBean();
		DischargeSummaryBean objDischargeSummaryBean = new DischargeSummaryBean();
		List<LoadingSummaryBean> alLoadingSummaryDetails = new ArrayList<>();
		List<LoadingSummarySlotBean> slotWiseTotalLoadingSummary = new ArrayList<>();
		List<LoadingSummarySlotBean> slotWithportandTotLoadingSummary = new ArrayList<>();
		List<LoadingSummaryBean> slotheaderList = new ArrayList<>();

		String voyage = "", pol = "", polName = "", podName = "", pod = "", slotAc = "", stack = "";
		int polSequence = 0, podSequence = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			voyage = objDischargeSummaryDTO.getVoyage();
			pol = CommonExcelUtils.checkEmptyString(objDischargeSummaryDTO.getPol());
			pod = CommonExcelUtils.checkEmptyString(objDischargeSummaryDTO.getPod());
			slotAc = CommonExcelUtils.checkEmptyString(objDischargeSummaryDTO.getSlot());
			stack = CommonExcelUtils.checkEmptyString(objDischargeSummaryDTO.getStack());
			if (!pol.equals("")) {
				String pollist[] = getStringSplit(pol);
				polSequence = Integer.parseInt(pollist[0]);
				polName = pollist[1];
			}

			if (!pod.equals("")) {
				String podlist[] = getStringSplit(pod);
				podName = podlist[1];
				podSequence = Integer.valueOf(podlist[0]);
			}
			String userid = userDetails.getUserId();
		

				alLoadingSummaryDetails = objDischargeSummaryDAO.getViewLoadingSummaryDetails(voyage, polName, polSequence, podName, podSequence,
						slotAc, stack);
				slotheaderList = objDischargeSummaryDAO.getSlotHeaderList(voyage, polName, polSequence, podName, podSequence, slotAc, stack);
				slotWithportandTotLoadingSummary = objDischargeSummaryDAO.getViewSlotwithPortList(voyage, polName, polSequence, podName, podSequence,
						slotAc, stack);
				slotWiseTotalLoadingSummary = objDischargeSummaryDAO.getSlotBasedTotalList(voyage, polName, polSequence, podName, podSequence,
						slotAc, stack);
				objDischargeSummaryBean = objDischargeSummaryDAO.fetchingActivityService(voyage);
				objResultBean.setSlotHeaderList(slotheaderList);
				objResultBean.setObjflsBean(objDischargeSummaryBean);
				objResultBean.setSlotPortWiseLoadingSummary(slotWithportandTotLoadingSummary);
				objResultBean.setSlotTotalLoadingSummary(slotWiseTotalLoadingSummary);

				if (alLoadingSummaryDetails.size() > 0) {
					objResultBean.setGetLoadingSummaryDetails(alLoadingSummaryDetails);
					objResultBean.setSuccess(true);
				} else {
					objResultBean.setSuccess(false);
					objResultBean.setErrors("RecordsEmpty");
				}

			

		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return objResultBean;
	}



	public String[] getStringSplit(String text) {
		String[] str = text.split("-");
		return str;
	}

	public String[] getStringSplit1(String text) {
		String[] str = text.split(",");
		return str;
	}

	/**
	 * Excel Export
	 */

	@Override
	public boolean exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName) {
		boolean isSuccess = false;
		List<LoadingSummaryBean> loadingSummaryMasterDetails = null;
		List<LoadingSummarySlotIterateBean> slotEachRowPortList = null;

		List<LoadingSummarySlotBean> slotSubTotalDetails = null;
		DischargeSummaryResultBean objResultBean = new DischargeSummaryResultBean();
		DischargeSummaryDTO objflsdtobean = new DischargeSummaryDTO();
		try {
			objflsdtobean.setMethodName("flsSubmit");
			objflsdtobean.setVessel(obJLoadingSummaryDTOBean.getVessel());
			objflsdtobean.setVoyage(obJLoadingSummaryDTOBean.getVoyage());
			String pol = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getPol());
			String pod = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getPod());
			String slot = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getSlot());
			String stack = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getStack());

			/**
			 * Excel Export Passing Only vessel and voyage
			 */
			objflsdtobean.setPol(pol);
			objflsdtobean.setPod(pod);
			objflsdtobean.setSlot(slot);
			objflsdtobean.setStack(stack);
			objResultBean = getViewLoadingSummaryDtls(objflsdtobean);
			loadingSummaryMasterDetails = objResultBean.getGetLoadingSummaryDetails();
			List slotHeaderList = objResultBean.getSlotHeaderList();
			slotEachRowPortList = obJLoadingSummaryDTOBean.getSlotIterateBeanExport();
			List<LoadingSummarySlotIterateBean> slotSubTotal = obJLoadingSummaryDTOBean.getSlotIterateBeanExportSubTotal();
			DischargeSummaryBean fetchingactivityseries = objResultBean.getObjflsBean();
			excelExportPvesslAndVoyage(loadingSummaryMasterDetails, slotHeaderList, slotEachRowPortList, slotSubTotal, filepath,
					fetchingactivityseries, fileName, obJLoadingSummaryDTOBean.getSlotFinalTotalExport());

			System.out.println("Excel Completed");
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 31));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Discharge Summary Report");

	}

	private void setFinalLoadingSummaryVoyageDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,
			DischargeSummaryBean fetchingactivityseries) {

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
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Name");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(fetchingactivityseries.getVesselName());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Voyage");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(fetchingactivityseries.getVoyage());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 8, 9));
		cell = row.createCell((short) 8);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Service");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 10, 11));
		cell = row.createCell((short) 10);
		cell.setCellStyle(my_style2);
		cell.setCellValue(fetchingactivityseries.getService());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 12, 13));
		cell = row.createCell((short) 12);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Activity");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 14, 15));
		cell = row.createCell((short) 14);
		cell.setCellStyle(my_style2);
		cell.setCellValue(fetchingactivityseries.getActivity());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 16, 17));
		cell = row.createCell((short) 16);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Operator");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 18, 19));
		cell = row.createCell((short) 18);
		cell.setCellStyle(my_style2);
		cell.setCellValue(fetchingactivityseries.getVesselOperator());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 20, 21));
		cell = row.createCell((short) 20);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Company Location");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 22, 23));
		cell = row.createCell((short) 22);
		cell.setCellStyle(my_style2);
		cell.setCellValue(fetchingactivityseries.getCompanyLocation());

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow((short) 4);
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
			cell.setCellValue("OOG SLOT LOSS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SPECIAL");
			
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

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT STATUS");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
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

	private void excelExportPvesslAndVoyage(List<LoadingSummaryBean> loadingSummaryMasterDetails, List slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotIterateBean> slotSubTotalDetails, String filepath,
			DischargeSummaryBean fetchingactivityseries, String fileName, LoadingSummarySlotIterateBean loadingSummarySlotIterateBean) {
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

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("DischargeSummary");

			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, fetchingactivityseries);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			setExcelRowsPvesslAndVoyage(excelsheet, loadingSummaryMasterDetails, workbook, slotHeaderList, slotEachRowPortList, slotSubTotalDetails,
					subHeaderStyle, loadingSummarySlotIterateBean);

			if (fileName.equalsIgnoreCase("")) {
				fileName = "DischargeSummary";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRowsPvesslAndVoyage(XSSFSheet excelsheet, List<LoadingSummaryBean> loadingSummaryMasterDetails, XSSFWorkbook workbook,
			List slotHeaderList, List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotIterateBean> slotSubTotalDetails,
			XSSFCellStyle subHeaderStyle, LoadingSummarySlotIterateBean loadingSummarySlotIterateBean) {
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

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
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
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
					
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

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue("");

					rCount = rCount + 1;

				} else {

					if (loadingSummaryMasterDetails.get(i).getPod().equals(loadingSummaryMasterDetails.get(i - 1).getPod())
							&& loadingSummaryMasterDetails.get(i).getPol().equals(loadingSummaryMasterDetails.get(i - 1).getPol())) {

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
						tIm51 += loadingSummaryMasterDetails.get(i).getIm20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());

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

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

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

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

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
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());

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

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue("");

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

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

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

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					globalGrandTotal = rCount + 2;
				}

			}
			slotCalculationMethodVesselandVoyage(excelsheet, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, workbook, globalGrandTotal,
					subHeaderStyle, loadingSummarySlotIterateBean);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void slotCalculationMethodVesselandVoyage(XSSFSheet excelsheet, List<LoadingSummaryBean> slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotIterateBean> slotSubTotalDetails, XSSFWorkbook workbook,
			int globalGrandTotal, XSSFCellStyle subHeaderStyle, LoadingSummarySlotIterateBean objLoadingSummarySlotIterateBean) {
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
		String portSeq = "";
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

		globalGrandTotal = globalGrandTotal + 2;
		for (int slotRow = 0; slotRow < slotEachRowPortList.size(); slotRow++) {

			if (slotRow == 0) {
				portSeq = slotEachRowPortList.get(slotRow).getPortSequence();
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
			} else if (slotRow < slotEachRowPortList.size()) {
				if (slotEachRowPortList.get(slotRow).getPol().equalsIgnoreCase(slotEachRowPortList.get(slotRow - 1).getPol())
						&& slotEachRowPortList.get(slotRow).getPortSequence()
								.equalsIgnoreCase(slotEachRowPortList.get(slotRow - 1).getPortSequence())) {
					portSeq = slotEachRowPortList.get(slotRow).getPortSequence();
					Row row3 = excelsheet.createRow((short) globalGrandTotal);
					int slotTotIndex = 2;
					Cell cell3 = row3.createCell(0);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getPol());

					cell3 = row3.createCell(1);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getPod());
					int length = slotEachRowPortList.get(slotRow).getSlotList().size();
					for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
						cell3 = row3.createCell(slotTotIndex);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotal20());

						cell3 = row3.createCell(slotTotIndex + 1);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTota40());

						cell3 = row3.createCell(slotTotIndex + 2);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotaltues());

						cell3 = row3.createCell(slotTotIndex + 3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalweight());

						cell3 = row3.createCell(slotTotIndex + 4);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalSlotLoss());

						slotTotIndex = slotTotIndex + 5;
					}

					cell3 = row3.createCell(slotTotIndex);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal20());
					finaltotal20 += slotEachRowPortList.get(slotRow).getFinaltotal20();

					cell3 = row3.createCell(slotTotIndex + 1);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal40());
					finaltotal40 += slotEachRowPortList.get(slotRow).getFinaltotal40();

					cell3 = row3.createCell(slotTotIndex + 2);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotaltues());
					finaltotaltues += slotEachRowPortList.get(slotRow).getFinaltotaltues();

					cell3 = row3.createCell(slotTotIndex + 3);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalweight());
					finalweight += slotEachRowPortList.get(slotRow).getFinaltotalweight();

					cell3 = row3.createCell(slotTotIndex + 4);
					cell3.setCellStyle(my_style3);
					cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell3.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalSlotLoss());

					finalSlotLoss += slotEachRowPortList.get(slotRow).getFinaltotalSlotLoss();
					globalGrandTotal++;
				} else {

					for (int subTotal = 0; subTotal < slotSubTotalDetails.size(); subTotal++) {
						if (portSeq.equals(slotSubTotalDetails.get(subTotal).getPortSequence())) {
							int subTotalCellIndex = 2;
							Row row4 = excelsheet.createRow((short) globalGrandTotal);
							Cell cell4 = row4.createCell(0);
							cell4.setCellStyle(totalStyle);
							cell4.setCellValue("Sub Total For " + slotSubTotalDetails.get(subTotal).getPol());
							excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, (short) 1));
							int lengths = slotSubTotalDetails.get(subTotal).getSlotSubTotalList().size();
							for (int slotSubtotalindx = 0; slotSubtotalindx < lengths; slotSubtotalindx++) {
								cell4 = row4.createCell(subTotalCellIndex);
								cell4.setCellStyle(totalStyle1);
								cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell4.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotal20());

								cell4 = row4.createCell(subTotalCellIndex + 1);
								cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell4.setCellStyle(totalStyle1);
								cell4.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTota40());

								cell4 = row4.createCell(subTotalCellIndex + 2);
								cell4.setCellStyle(totalStyle1);
								cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell4.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotaltues());

								cell4 = row4.createCell(subTotalCellIndex + 3);
								cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell4.setCellStyle(totalStyle1);
								cell4.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotalweight());

								cell4 = row4.createCell(subTotalCellIndex + 4);
								cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell4.setCellStyle(totalStyle1);
								cell4.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotalSlotLoss());

								subTotalCellIndex = subTotalCellIndex + 5;
							}

							cell4 = row4.createCell(subTotalCellIndex);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotal20());

							cell4 = row4.createCell(subTotalCellIndex + 1);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotal40());

							cell4 = row4.createCell(subTotalCellIndex + 2);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotaltues());

							cell4 = row4.createCell(subTotalCellIndex + 3);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotalweight());

							cell4 = row4.createCell(subTotalCellIndex + 4);
							cell4.setCellStyle(totalStyle1);
							cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell4.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotalSlotLoss());

							globalGrandTotal++;
						}
					}
					portSeq = slotEachRowPortList.get(slotRow).getPortSequence();
					Row row6 = excelsheet.createRow((short) globalGrandTotal);
					int slotTotIndex = 2;
					Cell cell6 = row6.createCell(0);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getPol());

					cell6 = row6.createCell(1);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getPod());
					int length = slotEachRowPortList.get(slotRow).getSlotList().size();
					for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
						cell6 = row6.createCell(slotTotIndex);
						cell6.setCellStyle(my_style3);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotal20());

						cell6 = row6.createCell(slotTotIndex + 1);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellStyle(my_style3);
						cell6.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTota40());

						cell6 = row6.createCell(slotTotIndex + 2);
						cell6.setCellStyle(my_style3);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotaltues());

						cell6 = row6.createCell(slotTotIndex + 3);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellStyle(my_style3);
						cell6.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalweight());

						cell6 = row6.createCell(slotTotIndex + 4);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellStyle(my_style3);
						cell6.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalSlotLoss());

						slotTotIndex = slotTotIndex + 5;
					}

					cell6 = row6.createCell(slotTotIndex);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal20());
					finaltotal20 += slotEachRowPortList.get(slotRow).getFinaltotal20();

					cell6 = row6.createCell(slotTotIndex + 1);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal40());
					finaltotal40 += slotEachRowPortList.get(slotRow).getFinaltotal40();

					cell6 = row6.createCell(slotTotIndex + 2);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotaltues());
					finaltotaltues += slotEachRowPortList.get(slotRow).getFinaltotaltues();

					cell6 = row6.createCell(slotTotIndex + 3);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalweight());
					finalweight += slotEachRowPortList.get(slotRow).getFinaltotalweight();

					cell6 = row6.createCell(slotTotIndex + 4);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalSlotLoss());

					finalSlotLoss += slotEachRowPortList.get(slotRow).getFinaltotalSlotLoss();
					globalGrandTotal++;
				}

			}

			if (slotRow == (slotEachRowPortList.size() - 1)) {
				for (int subTotal = 0; subTotal < slotSubTotalDetails.size(); subTotal++) {
					if (portSeq.equals(slotSubTotalDetails.get(subTotal).getPortSequence())) {
						int subTotalCellIndex = 2;
						Row row6 = excelsheet.createRow((short) globalGrandTotal);
						Cell cell6 = row6.createCell(0);
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("Sub Total For " + slotSubTotalDetails.get(subTotal).getPol());
						excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, (short) 1));
						int lengths = slotSubTotalDetails.get(subTotal).getSlotSubTotalList().size();
						for (int slotSubtotalindx = 0; slotSubtotalindx < lengths; slotSubtotalindx++) {
							cell6 = row6.createCell(subTotalCellIndex);
							cell6.setCellStyle(totalStyle1);
							cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell6.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotal20());

							cell6 = row6.createCell(subTotalCellIndex + 1);
							cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell6.setCellStyle(totalStyle1);
							cell6.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTota40());

							cell6 = row6.createCell(subTotalCellIndex + 2);
							cell6.setCellStyle(totalStyle1);
							cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell6.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotaltues());

							cell6 = row6.createCell(subTotalCellIndex + 3);
							cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell6.setCellStyle(totalStyle1);
							cell6.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotalweight());

							cell6 = row6.createCell(subTotalCellIndex + 4);
							cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell6.setCellStyle(totalStyle1);
							cell6.setCellValue(slotSubTotalDetails.get(subTotal).getSlotSubTotalList().get(slotSubtotalindx).getTotalSlotLoss());

							subTotalCellIndex = subTotalCellIndex + 5;
						}

						cell6 = row6.createCell(subTotalCellIndex);
						cell6.setCellStyle(totalStyle1);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotal20());

						cell6 = row6.createCell(subTotalCellIndex + 1);
						cell6.setCellStyle(totalStyle1);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotal40());

						cell6 = row6.createCell(subTotalCellIndex + 2);
						cell6.setCellStyle(totalStyle1);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotaltues());

						cell6 = row6.createCell(subTotalCellIndex + 3);
						cell6.setCellStyle(totalStyle1);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotalweight());

						cell6 = row6.createCell(subTotalCellIndex + 4);
						cell6.setCellStyle(totalStyle1);
						cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell6.setCellValue(slotSubTotalDetails.get(subTotal).getFinaltotalSlotLoss());
					}
				}
			}

		}
		int grandTotalCellIndex = 2;
		int grandTotalRow = globalGrandTotal + 1;
		Row row7 = excelsheet.createRow((short) grandTotalRow);
		Cell cell7 = row7.createCell(0);
		cell7.setCellStyle(totalStyle);
		cell7.setCellValue("Grand Total");
		excelsheet.addMergedRegion(new CellRangeAddress((short) grandTotalRow, (short) grandTotalRow, 0, (short) 1));

		for (int slotGrandtotalindx = 0; slotGrandtotalindx < objLoadingSummarySlotIterateBean.getSlot().size(); slotGrandtotalindx++) {
			cell7 = row7.createCell(grandTotalCellIndex);
			cell7.setCellStyle(totalStyle1);
			cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell7.setCellValue(objLoadingSummarySlotIterateBean.getSlot().get(slotGrandtotalindx).getTotal20());

			cell7 = row7.createCell(grandTotalCellIndex + 1);
			cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell7.setCellStyle(totalStyle1);
			cell7.setCellValue(objLoadingSummarySlotIterateBean.getSlot().get(slotGrandtotalindx).getTota40());

			cell7 = row7.createCell(grandTotalCellIndex + 2);
			cell7.setCellStyle(totalStyle1);
			cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell7.setCellValue(objLoadingSummarySlotIterateBean.getSlot().get(slotGrandtotalindx).getTotaltues());

			cell7 = row7.createCell(grandTotalCellIndex + 3);
			cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell7.setCellStyle(totalStyle1);
			cell7.setCellValue(objLoadingSummarySlotIterateBean.getSlot().get(slotGrandtotalindx).getTotalweight());

			cell7 = row7.createCell(grandTotalCellIndex + 4);
			cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell7.setCellStyle(totalStyle1);
			cell7.setCellValue(objLoadingSummarySlotIterateBean.getSlot().get(slotGrandtotalindx).getTotalSlotLoss());

			grandTotalCellIndex = grandTotalCellIndex + 5;
		}

		cell7 = row7.createCell(grandTotalCellIndex);
		cell7.setCellStyle(totalStyle1);
		cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell7.setCellValue(objLoadingSummarySlotIterateBean.getFinaltotal20());

		cell7 = row7.createCell(grandTotalCellIndex + 1);
		cell7.setCellStyle(totalStyle1);
		cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell7.setCellValue(objLoadingSummarySlotIterateBean.getFinaltotal40());

		cell7 = row7.createCell(grandTotalCellIndex + 2);
		cell7.setCellStyle(totalStyle1);
		cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell7.setCellValue(objLoadingSummarySlotIterateBean.getFinaltotaltues());

		cell7 = row7.createCell(grandTotalCellIndex + 3);
		cell7.setCellStyle(totalStyle1);
		cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell7.setCellValue(objLoadingSummarySlotIterateBean.getFinaltotalweight());

		cell7 = row7.createCell(grandTotalCellIndex + 4);
		cell7.setCellStyle(totalStyle1);
		cell7.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell7.setCellValue(objLoadingSummarySlotIterateBean.getFinaltotalSlotLoss());

	}

	@Override
	public DischargeSummaryBean getFecthingActivityService(String voyageCode) {
		// TODO Auto-generated method stub
		return objDischargeSummaryDAO.fetchingActivityService(voyageCode);

	}

	@Override
	public DischargeSummaryResultBean insertConfrimTotDetails(DischargeSummaryBean objBean) {
		// TODO Auto-generated method stub
		return objDischargeSummaryDAO.insertConfrimTotDetails(objBean);
	}

	@Override
	public DischargeSummaryResultBean checkDetailexist(DischargeSummaryDTO objDischargeSummaryDTO) {
		// TODO Auto-generated method stub
		return objDischargeSummaryDAO.checkDetailexist(objDischargeSummaryDTO);
	}

	@Override
	public String uploadFile(MultipartFile file, String vessel, String voyage, String pod) throws IOException, Exception {
		// TODO Auto-generated method stub
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), vessel, voyage, pod);
	}

	public String redExcelData(InputStream fileobj, String fileName, String vessel1, String voyage1, String pod1) throws Exception {

		ArrayList<SlotMessageFileUploadBean> slotList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		SlotMessageFileUploadBean objFileUploadBean = new SlotMessageFileUploadBean();
		boolean check = true;
		String sContainersCount = null;

		try {

			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			Row row = sheet.getRow(0);

			if (row == null) {
				quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
				check = false;

			} else {

				Cell vessel = row.getCell((short) 1);
				if (vessel == null) {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;
				} else {
					if (objSlotMessageDAO.checkVessel(vessel.getStringCellValue().trim()) == 0) {
						quantityAlert += vessel.getStringCellValue() + " : Vessel is not available or wrong";
						check = false;
					} else {
						objFileUploadBean.setVessel(vessel.getStringCellValue().trim());
					}

				}
				if (objFileUploadBean.getVessel() == "") {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;
				}

				if (!objFileUploadBean.getVessel().equalsIgnoreCase(vessel1)) {
					quantityAlert = "Vessel is wrong";
					check = false;
				}
			}

			if (check) {
				Row row1 = sheet.getRow(1);
				if (row1 == null) {
					quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell voyage = row1.getCell((short) 1);
					if (voyage == null) {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						check = false;

					} else {
						if (objSlotMessageDAO.checkVoyage(voyage.getStringCellValue().trim()) == 0) {
							quantityAlert += voyage.getStringCellValue() + " : Voyage is not available or wrong ";
							check = false;
						} else {
							objFileUploadBean.setVoyage(voyage.getStringCellValue().trim());
						}

					}
					if (objFileUploadBean.getVoyage() == "") {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						check = false;
					}

					if (!objFileUploadBean.getVoyage().equalsIgnoreCase(voyage1)) {
						quantityAlert = "Voyage is wrong";
						check = false;
					}
				}
			}

			List<SlotMessageBean> mloPortSlotList = new ArrayList<>();
			mloPortSlotList = objSlotMessageDAO.getMloPortSlotList();

			if (check) {
				Row row2 = sheet.getRow(2);
				if (row2 == null) {
					quantityAlert = "Port name is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell port = row2.getCell((short) 1);
					if (port == null) {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else {

						if (objSlotMessageDAO.checkPort(port.getStringCellValue().trim()) == 0) {
							quantityAlert += port.getStringCellValue() + " : Port code are not available or wrong ";
							check = false;
						} else {
							objFileUploadBean.setPort(port.getStringCellValue().trim());
						}
					}
					if (objFileUploadBean.getPort() == "") {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					}
				}
			}

			if (check) {
				boolean flag = true;
				int i = 5;
				loop1: while (flag) {

					Row rowNext = sheet.getRow(i);
					System.out.println("containerNo=");
					if (rowNext == null) {
						flag = false;
						// System.out.println("containerNo111=");
					} else if ((rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == 3)
							&& (rowNext.getCell((short) 3) == null || rowNext.getCell((short) 3).getCellType() == 3)
							&& (rowNext.getCell((short) 4) == null || rowNext.getCell((short) 4).getCellType() == 3)
							&& (rowNext.getCell((short) 6) == null || rowNext.getCell((short) 6).getCellType() == 3)
							&& (rowNext.getCell((short) 14) == null || rowNext.getCell((short) 14).getCellType() == 3)) {
						System.out.println("row is empty");
						break loop1;

					} else {
						SlotMessageFileUploadBean objFileUploadBean2 = new SlotMessageFileUploadBean();

						Cell stowage = rowNext.getCell((short) 0); // 2cell

						if (stowage == null || stowage.getCellType() == 3) {
							objFileUploadBean2.setStowage(0);
						} else if (stowage.getCellType() == 0) {
							objFileUploadBean2.setStowage((long) stowage.getNumericCellValue());

						} else if (stowage.getCellType() == 4 || stowage.getCellType() == 5) {
							objFileUploadBean2.setStowage(0);

						} else {
							quantityAlert = "Total Stowage should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell containerNo = rowNext.getCell((short) 1);
						System.out.println("containerNo=" + containerNo);

						if (containerNo == null) {
							objFileUploadBean2.setContainerNo("");
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (containerNo.getCellType() == 0) {
							objFileUploadBean2.setContainerNo(String.valueOf(containerNo.getNumericCellValue()));

						} else if (containerNo.getCellType() == 3 || containerNo.getCellType() == 4 || containerNo.getCellType() == 5) {
							objFileUploadBean2.setContainerNo("0");
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (containerNo.getCellType() == 1) {
							objFileUploadBean2.setContainerNo(containerNo.getStringCellValue().trim());

						} else if (objFileUploadBean2.getContainerNo().equalsIgnoreCase("")) {
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Container No should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell size = rowNext.getCell((short) 2);
						if (size == null)
							objFileUploadBean2.setSize("0");
						else if (size.getCellType() == 0) {
							objFileUploadBean2.setSize(String.valueOf((int) (size.getNumericCellValue())));

							if (!("20".equals(objFileUploadBean2.getSize())) && !("40".equals(objFileUploadBean2.getSize()))
									&& !("45".equals(objFileUploadBean2.getSize()))) {
								quantityAlert = "Size should be in  20/40/45. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (size.getCellType() == 1) {
							objFileUploadBean2.setSize((size.getStringCellValue().trim()));

							if (!("20".equals(objFileUploadBean2.getSize())) && !("40".equals(objFileUploadBean2.getSize()))
									&& !("45".equals(objFileUploadBean2.getSize()))) {
								quantityAlert = "Size should be in  20/40/45. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (size.getCellType() == 3 || size.getCellType() == 4 || size.getCellType() == 5) {
							objFileUploadBean2.setSize("0");

						} else if (objFileUploadBean2.getSize().equalsIgnoreCase("")) {
							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Size should be in  numeric." + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell pol = rowNext.getCell((short) 3);
						if (pol == null) {
							objFileUploadBean2.setPol("");
							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (pol.getCellType() == 1) {
							if (objSlotMessageDAO.checkPort(pol.getStringCellValue().trim()) == 0) {
								quantityAlert = pol.getStringCellValue() + " : POL Port code are not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setPol(pol.getStringCellValue().trim());
							}
						} else if (pol.getCellType() == 3 || pol.getCellType() == 4 || pol.getCellType() == 5) {
							objFileUploadBean2.setPod("");
							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (objFileUploadBean2.getPol().equalsIgnoreCase("")) {
							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "POL should be in  Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell pod = rowNext.getCell((short) 4);
						if (pod == null) {
							objFileUploadBean2.setPod("");
							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (pod.getCellType() == 1) {

							if (objSlotMessageDAO.checkPort(pod.getStringCellValue().trim()) == 0) {
								quantityAlert = pod.getStringCellValue() + " : POD Port code are not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setPod(pod.getStringCellValue().trim());
							}
						} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
							objFileUploadBean2.setPod("");
							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (objFileUploadBean2.getPod().equalsIgnoreCase("")) {
							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "POD should be in  Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell weight = rowNext.getCell((short) 5);
						if (weight == null) {
							objFileUploadBean2.setWeight(0);

						} else if (weight.getCellType() == 0) {

							objFileUploadBean2.setWeight(weight.getNumericCellValue());

						} else if (weight.getCellType() == 3 || weight.getCellType() == 4 || weight.getCellType() == 5) {
							objFileUploadBean2.setWeight(0);

						} else if (weight.getCellType() == 1) {
							System.out.println("weight.getCellType()=" + weight.getCellType());
							objFileUploadBean2.setWeight(Double.parseDouble(weight.getStringCellValue()));

						} else {
							quantityAlert = "Total weight should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell mlo = rowNext.getCell((short) 6);
						if (mlo == null) {
							objFileUploadBean2.setMlo("");
							quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (mlo.getCellType() == 1) {
							objFileUploadBean2.setMlo(mlo.getStringCellValue().trim());
						} else if (mlo.getCellType() == 3 || mlo.getCellType() == 4 || mlo.getCellType() == 5) {
							quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getMlo().equalsIgnoreCase("")) {
							quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "MLO should be in Alpha code. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell contr_type = rowNext.getCell((short) 7);
						if (contr_type == null)
							objFileUploadBean2.setContainerType("");
						else if (contr_type.getCellType() == 0) {
							objFileUploadBean2.setContainerType(String.valueOf(contr_type.getNumericCellValue()));

						} else if (contr_type.getCellType() == 1) {
							objFileUploadBean2.setContainerType(contr_type.getStringCellValue().trim());
						} else if (contr_type.getCellType() == 3 || contr_type.getCellType() == 4 || contr_type.getCellType() == 5) {
							objFileUploadBean2.setContainerType("");
							quantityAlert = "Container type is empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getContainerType().equalsIgnoreCase("")) {
							quantityAlert = "Container Type should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "ContainerType should be in Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell clas = rowNext.getCell((short) 8);
						if (clas == null)
							objFileUploadBean2.setClas("");
						else if (clas.getCellType() == 0) {
							objFileUploadBean2.setClas(String.valueOf(clas.getNumericCellValue()));

						} else if (clas.getCellType() == 1) {
							objFileUploadBean2.setClas(clas.getStringCellValue().trim());
						} else if (clas.getCellType() == 3 || clas.getCellType() == 4 || clas.getCellType() == 5) {
							objFileUploadBean2.setClas("");

						} else {
							quantityAlert = "Class should be in Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell setting = rowNext.getCell((short) 9);
						if (setting == null)
							objFileUploadBean2.setSetting("");
						else if (setting.getCellType() == 0) {
							objFileUploadBean2.setSetting(String.valueOf(setting.getNumericCellValue()));

						} else if (setting.getCellType() == 1) {
							objFileUploadBean2.setSetting(setting.getStringCellValue().trim());
						} else if (setting.getCellType() == 3 || setting.getCellType() == 4 || setting.getCellType() == 5) {
							objFileUploadBean2.setSetting("");

						} else {
							quantityAlert = "Set Temp should be in Alpha Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell slotloss = rowNext.getCell((short) 10);
						if (slotloss == null)
							objFileUploadBean2.setSlotloss("");
						else if (slotloss.getCellType() == 0) {
							objFileUploadBean2.setSlotloss(String.valueOf(slotloss.getNumericCellValue()));

						} else if (slotloss.getCellType() == 1) {
							objFileUploadBean2.setSlotloss(slotloss.getStringCellValue().trim());
						} else if (slotloss.getCellType() == 3 || slotloss.getCellType() == 4 || slotloss.getCellType() == 5) {
							objFileUploadBean2.setSlotloss("");

						} else {
							quantityAlert = "SlotLoss should be in Alpha Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell fpod = rowNext.getCell((short) 11);
						if (fpod == null) {
							objFileUploadBean2.setFpod("");
							quantityAlert = "FPOD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (fpod.getCellType() == 1) {

							if (objSlotMessageDAO.checkPort(fpod.getStringCellValue().trim()) == 0) {
								quantityAlert = fpod.getStringCellValue() + " : FPOD Port code are not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setFpod(fpod.getStringCellValue().trim());
							}
						} else if (fpod.getCellType() == 3 || fpod.getCellType() == 4 || fpod.getCellType() == 5) {
							objFileUploadBean2.setFpod("");
							quantityAlert = "FPOD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (objFileUploadBean2.getFpod().trim().equalsIgnoreCase("")) {
							quantityAlert = "FPOD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "FPOD should be in  Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell remarks = rowNext.getCell((short) 12);

						if (remarks == null || remarks.getCellType() == 3)
							objFileUploadBean2.setRemarks("-");
						else if (remarks.getCellType() == 0) {
							objFileUploadBean2.setRemarks(String.valueOf(remarks.getNumericCellValue()));

						} else if (remarks.getCellType() == 1) {
							objFileUploadBean2.setRemarks(remarks.getStringCellValue().trim());
						} else {
							quantityAlert = "Remarks should be in Alpha Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell Polseq = rowNext.getCell((short) 13);
						if (Polseq == null || Polseq.getCellType() == 3) {
							quantityAlert = "Pol seq should not be empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (Polseq.getCellType() == 0) {
							objFileUploadBean2.setPolSeqNo(String.valueOf((int) Polseq.getNumericCellValue()));
						} else if (objFileUploadBean2.getPolSeqNo().equalsIgnoreCase("")) {
							quantityAlert = "Pol Seq should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Pol seq should be Numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell slot = rowNext.getCell((short) 14);
						if (slot == null || slot.getCellType() == 3) {
							// objFileUploadBean2.setSlot("");
							quantityAlert = "Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (slot.getCellType() == 1) {

							if (objSlotMessageDAO.checkSlot(slot.getStringCellValue().trim()) == 0) {
								quantityAlert = slot.getStringCellValue() + " : Slot is not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setSlot(slot.getStringCellValue().trim());
							}

						} else if (slot.getCellType() == 4 || slot.getCellType() == 5) {
							quantityAlert = "Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getSlot().trim().equalsIgnoreCase("")) {
							quantityAlert = "Slot should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Slot should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell subSlot = rowNext.getCell((short) 15);
						if (subSlot == null || subSlot.getCellType() == 3) {
							objFileUploadBean2.setSubSlot("");

						} else if (subSlot.getCellType() == 1) {
							if (objSlotMessageDAO.checkSubSlot(subSlot.getStringCellValue().trim()) == 0) {
								quantityAlert = subSlot.getStringCellValue() + " : Sub Slot is not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setSubSlot(subSlot.getStringCellValue().trim());
							}

						} else if (objFileUploadBean2.getSubSlot().equalsIgnoreCase("")) {
							objFileUploadBean2.setSubSlot("");
						} else {
							quantityAlert = "Sub Slot should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell stack = rowNext.getCell((short) 16);
						if (stack == null || stack.getCellType() == 3) {

							if (pol.getStringCellValue().trim().matches("AEJEA|AEJEB|AEJA3")) {
								quantityAlert = "Stack Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							} else {
								objFileUploadBean2.setStack("");
							}
						} else if (stack.getCellType() == 1) {
							objFileUploadBean2.setStack((stack.getStringCellValue()).trim().toUpperCase());
						} else {
							quantityAlert = "Stack should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						/*
						 * boolean isCustomerSlotExist = false; for
						 * (SlotMessageBean objSlotMessageBean :
						 * mloPortSlotList) { if (!isCustomerSlotExist) { if
						 * (objSlotMessageBean
						 * .getMloIsoCode().equals(objFileUploadBean2.getMlo()))
						 * { if (objSlotMessageBean.getPortIsoCode().equals(
						 * objFileUploadBean2.getPol())) { if
						 * (objSlotMessageBean
						 * .getSlot().equals(objFileUploadBean2.getSlot())) {
						 * isCustomerSlotExist = true;
						 * 
						 * } } } }
						 * 
						 * } if (isCustomerSlotExist) {
						 * slotList.add(objFileUploadBean2); } else {
						 * quantityAlert =
						 * "Customer Slot mapping not present in system for " +
						 * objFileUploadBean2.getMlo() + " - " +
						 * objFileUploadBean2.getPol() + " - " +
						 * objFileUploadBean2.getSlot() +
						 * " .Excel cannot be Uploaded"; break loop1; }
						 */

						slotList.add(objFileUploadBean2);
					}
					i++;
					sContainersCount = Integer.toString(i - 5);
				}
				if (quantityAlert == null || "".equals(quantityAlert)) {
					alertMsg = objDischargeSummaryDAO.uploadFile(slotList, objFileUploadBean, vessel1, voyage1, pod1);
					if (alertMsg.contains("uploaded successfully!")) {
						alertMsg = alertMsg;
					} else {
						alertMsg = quantityAlert;
					}
				} else {
					alertMsg = quantityAlert;
				}
			} else {
				alertMsg = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return alertMsg;
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

}
