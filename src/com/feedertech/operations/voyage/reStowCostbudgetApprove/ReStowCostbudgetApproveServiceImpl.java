package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCostingOptimized.BunkerConsumptionBean;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingResultBeanOptmzd;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;
import com.feedertech.operations.dangerousGoods.DangerousGoodsResultBean;

@Service
public class ReStowCostbudgetApproveServiceImpl implements ReStowCostbudgetApproveService {

	@Autowired
	ReStowCostbudgetApproveDAO objReStowCostbudgetApproveDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<ReStowCostbudgetApproveBean> getreStowCosttariffrate(
			ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean) {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.getreStowCosttariffrate(objReStowCostbudgetApproveBean);
	}

	@Override
	public ReStowCostbudgetApproveResultBean savereStowCostbudgetApprove(
			ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws Exception {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.savereStowCostbudgetApprove(objReStowCostbudgetApproveBean, request);
	}

	@Override
	public void insertFiles(String quotation, String originalFilename, String filepath) {
		objReStowCostbudgetApproveDAO.insertFiles(quotation, originalFilename, filepath);

	}

	@Override
	public ReStowCostbudgetApproveBean getReStowCostView(String reStowCostNo) {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.getReStowCostView(reStowCostNo);
	}

	@Override
	public ReStowCostbudgetApproveResultBean approveFirstLevel(
			ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request)
			throws CustomException {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.approveFirstLevel(objReStowCostbudgetApproveBean, request);
	}

	@Override
	public ReStowCostbudgetApproveResultBean rejectFirstLevel(ReStowCostbudgetApproveBean bean,
			HttpServletRequest request) throws CustomException {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.rejectFirstLevel(bean, request);
	}

	@Override
	public List<ReStowCostbudgetApproveBean> getReStowCostbudgetApproveList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.getReStowCostbudgetApproveList(limit, offset);
	}

	@Override
	public List<ReStowCostbudgetApproveBean> getAllocatedInfo(ReStowCostbudgetApproveBean reStowCostbudgetApproveBean) {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.getAllocatedInfo(reStowCostbudgetApproveBean);
	}

	private ReStowCostbudgetApproveResultBean reStowCostbudgetApprovelist(ReStowCostbudgetApproveBean reStowCostbudgetApproveBean) {
		return objReStowCostbudgetApproveDAO.reStowCostbudgetApprovelist(reStowCostbudgetApproveBean);
	}

	@Override
	public void reStowCostbudgetApproveExportExcel(String rstcFilesPath, ReStowCostbudgetApproveBean reStowCostbudgetApproveBean) {

		try {
			ReStowCostbudgetApproveResultBean resultBean = new ReStowCostbudgetApproveResultBean();

			ReStowCostbudgetApproveResultBean ObjReStowCostbudgetApproveResultBean = reStowCostbudgetApprovelist(reStowCostbudgetApproveBean);

			List<ReStowCostbudgetApproveBean> ReStowCostbudgetApprove_dlt = ObjReStowCostbudgetApproveResultBean.getlReStowCostbudgetApproveBean();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();

			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Bookman Old Style");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			mainHeaderStyle.setFont(font);

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			subHeaderStyle.setWrapText(true);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Bookman Old Style");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2.setWrapText(true);
			
			DataFormat format = workbook.createDataFormat();
			my_style2.setDataFormat(format.getFormat("0.00"));
			Font font4 = workbook.createFont();

			font4.setFontName("Calibri");
			font4.setColor(HSSFColor.GREEN.index);
			font4.setFontHeightInPoints((short) 10);
			my_style2.setFont(font4);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setWrapText(true);
			
			DataFormat format1 = workbook.createDataFormat();
			my_style3.setDataFormat(format1.getFormat("0.00"));
			Font font3 = workbook.createFont();

			font3.setFontName("Calibri");
			font3.setColor(HSSFColor.RED.index);
			font3.setFontHeightInPoints((short) 10);
			my_style3.setFont(font3);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setWrapText(true);
			
			DataFormat format11 = workbook.createDataFormat();
			my_style4.setDataFormat(format11.getFormat("0.00"));
			Font font2 = workbook.createFont();

			font2.setFontName("Calibri");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			
			   // Separate the list into two based on 'portvalidlnen'
//	        List<ReStowCostbudgetApproveBean> ReStowCostbudgetApprove_dlt_trueList = ReStowCostbudgetApprove_dlt.stream()
//	                .filter(bean -> Boolean.TRUE.equals(bean.isPortvalidLnEn())) // Explicitly checking for Boolean.TRUE
//	                .collect(Collectors.toList());
//
//	        List<ReStowCostbudgetApproveBean> ReStowCostbudgetApprove_dlt_falseList = ReStowCostbudgetApprove_dlt.stream()
//	                .filter(bean -> Boolean.FALSE.equals(bean.isPortvalidLnEn())) // Explicitly checking for Boolean.FALSE
//	                .collect(Collectors.toList());

	        		
			// Create a blank sheet ReStowCostbudgetApprove_dlt_falseList
			XSSFSheet excelSheet = workbook.createSheet("RE-STOW COST(BUDGETED) DETAILS");

			// set main header
			setExcelMainHeaderReStowCostbudget(excelSheet, mainHeaderStyle, subHeaderStyle);

			// set sub header
			setExcelHeaderReStowCostbudget(excelSheet, subHeaderStyle);

			// set Data
			setExcelRowsReStowCostbudget(workbook, excelSheet, ReStowCostbudgetApprove_dlt, my_style2, my_style3,my_style4);
			
//			for (int i = 0; i < 13; i++) {
//				excelSheet.autoSizeColumn(i);
//			}
			
//			// Create a blank sheet ReStowCostbudgetApprove_dlt_trueList
//			XSSFSheet excelSheet1 = workbook.createSheet("RE-STOW COST(BUDGETED) DETAILS - LADEN/EMPTY");
//
//			// set main header
//			setExcelMainHeaderReStowCostbudget_Laden_Empty(excelSheet1, mainHeaderStyle, subHeaderStyle);
//
//			// set sub header
//			setExcelHeaderReStowCostbudget_Laden_Empty(excelSheet1, subHeaderStyle);
//
//			// set Data
//			setExcelRowsReStowCostbudget_Laden_Empty(workbook, excelSheet1, ReStowCostbudgetApprove_dlt_trueList, my_style2,my_style3, my_style4);
//			
//			for (int i = 0; i < 12; i++) {
//				excelSheet1.autoSizeColumn(i);
//			}

			writeExcelReStowCostbudget(workbook, rstcFilesPath);
			
			auditLogDao.auditLogForInsertList(new Object(), "F3830", "", "EXPORT");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	private void setExcelRowsReStowCostbudget_Laden_Empty(XSSFWorkbook workbook, XSSFSheet excelSheet1,
			List<ReStowCostbudgetApproveBean> reStowCostbudgetApprove_dlt_trueList, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4) {
		// TODO Auto-generated method stub
		try {

			int i = 0, rCount = 5;

			for (i = 0; i < reStowCostbudgetApprove_dlt_trueList.size(); i++) {

				Row row5 = excelSheet1.createRow((short) rCount);
				Cell cell3 = row5.createCell((short) 0);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(String.valueOf(reStowCostbudgetApprove_dlt_trueList.get(i).getVesselCode()));

				cell3 = row5.createCell((short) 1);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(String.valueOf(reStowCostbudgetApprove_dlt_trueList.get(i).getVoyageCode()));

				cell3 = row5.createCell((short) 2);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(String.valueOf(reStowCostbudgetApprove_dlt_trueList.get(i).getPortCode()));

				cell3 = row5.createCell((short) 3);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(String.valueOf(reStowCostbudgetApprove_dlt_trueList.get(i).getExpenseCode()));

				cell3 = row5.createCell((short) 4);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getBcAmount());

				String chargeTypeString = String.join(",", reStowCostbudgetApprove_dlt_trueList.get(i).getChargeType());

				cell3 = row5.createCell((short) 5);
				cell3.setCellStyle(my_style4);
				cell3.setCellValue(String.valueOf(chargeTypeString));

				List<String> chargeTypes = Arrays.asList(chargeTypeString.split(","));
				if (chargeTypes.contains("Via Quay")) {

					cell3 = row5.createCell((short) 6);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay20ExamountLaden());

					cell3 = row5.createCell((short) 7);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay20rateLaden());

					cell3 = row5.createCell((short) 8);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay20ExamountEmpty());

					cell3 = row5.createCell((short) 9);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay20rateEmpty());

					cell3 = row5.createCell((short) 10);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay40ExamountLaden());

					cell3 = row5.createCell((short) 11);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay40rateLaden());
					
					cell3 = row5.createCell((short) 12);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay40ExamountEmpty());

					cell3 = row5.createCell((short) 13);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay40rateEmpty());

					cell3 = row5.createCell((short) 14);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay45ExamountLaden());

					cell3 = row5.createCell((short) 15);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay45rateLaden());

					cell3 = row5.createCell((short) 16);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay45ExamountEmpty());

					cell3 = row5.createCell((short) 17);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getViaQuay45rateEmpty());

				} else {

					cell3 = row5.createCell((short) 6);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 7);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 8);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 9);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 10);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 11);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
					
					cell3 = row5.createCell((short) 12);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 13);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 14);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 15);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 16);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 17);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

				}

				if (chargeTypes.contains("OOG")) {
					cell3 = row5.createCell((short) 18);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog20ExamountLaden());

					cell3 = row5.createCell((short) 19);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog20rateLaden());

					cell3 = row5.createCell((short) 20);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog20ExamountEmpty());

					cell3 = row5.createCell((short) 21);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog20rateEmpty());

					cell3 = row5.createCell((short) 22);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog40ExamountLaden());

					cell3 = row5.createCell((short) 23);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog40rateLaden());
					

					cell3 = row5.createCell((short) 24);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog40ExamountEmpty());

					cell3 = row5.createCell((short) 25);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog40rateEmpty());

					cell3 = row5.createCell((short) 26);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog45ExamountLaden());

					cell3 = row5.createCell((short) 27);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog45rateLaden());

					cell3 = row5.createCell((short) 28);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog45ExamountEmpty());

					cell3 = row5.createCell((short) 29);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOog45rateEmpty());
				
				} else {
					
					cell3 = row5.createCell((short) 18);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 19);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 20);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 21);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 22);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 23);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
					

					cell3 = row5.createCell((short) 24);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 25);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 26);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 27);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 28);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 29);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
				
				}

				if (chargeTypes.contains("On-Board")) {
					cell3 = row5.createCell((short) 30);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard20ExamountLaden());

					cell3 = row5.createCell((short) 31);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard20rateLaden());

					cell3 = row5.createCell((short) 32);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard20ExamountEmpty());

					cell3 = row5.createCell((short) 33);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard20rateEmpty());

					cell3 = row5.createCell((short) 34);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard40ExamountLaden());

					cell3 = row5.createCell((short) 35);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard40rateLaden());
					
					cell3 = row5.createCell((short) 36);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard40ExamountEmpty());

					cell3 = row5.createCell((short) 37);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard40rateEmpty());

					cell3 = row5.createCell((short) 38);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard45ExamountLaden());

					cell3 = row5.createCell((short) 39);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard45rateLaden());

					cell3 = row5.createCell((short) 40);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard45ExamountEmpty());

					cell3 = row5.createCell((short) 41);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getOnBoard45rateEmpty());
				} else {
					cell3 = row5.createCell((short) 30);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 31);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 32);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 33);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 34);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 35);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
					
					cell3 = row5.createCell((short) 36);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 37);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 38);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 39);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 40);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 41);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
				}
				
				if (chargeTypes.contains("Reefer Plug in charges")) {
					
					cell3 = row5.createCell((short) 42);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getReeferPluginExamount());

					cell3 = row5.createCell((short) 43);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getReeferPluginrate());
					
				} else {
					cell3 = row5.createCell((short) 42);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 43);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
				}
				
				if (reStowCostbudgetApprove_dlt_trueList.get(i).isGstcheckflag()) {

					cell3 = row5.createCell((short) 44);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getGstPercentage());

					cell3 = row5.createCell((short) 45);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getGstPercentageExamount());

				} else {
					cell3 = row5.createCell((short) 44);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));

					cell3 = row5.createCell((short) 45);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(String.valueOf("-"));
				}

				cell3 = row5.createCell((short) 46);
				cell3.setCellStyle(my_style4);
				// cell3.setCellValue("");
				cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getFirstLevelStatus());

				cell3 = row5.createCell((short) 47);
				cell3.setCellStyle(my_style4);
				// cell3.setCellValue("");
				cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getFirstLevelRejectStatus());

				cell3 = row5.createCell((short) 48);
				cell3.setCellStyle(my_style4);
				// cell3.setCellValue("");
				cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getFirstLevelReview());
				
				if (reStowCostbudgetApprove_dlt_trueList.get(i).isComOptcheckflag()) {
					cell3 = row5.createCell((short) 49);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getComOptremarks());
				} else {
					cell3 = row5.createCell((short) 49);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf("-"));
				}

				if (reStowCostbudgetApprove_dlt_trueList.get(i).isStabReqcheckflag()) {
					cell3 = row5.createCell((short) 50);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getStabReqremarks());
				} else {
					cell3 = row5.createCell((short) 50);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf("-"));
				}

				if (reStowCostbudgetApprove_dlt_trueList.get(i).isPlanMischeckflag()) {
					cell3 = row5.createCell((short) 51);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(reStowCostbudgetApprove_dlt_trueList.get(i).getPlanMisremarks());
				} else {
					cell3 = row5.createCell((short) 51);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf("-"));
				}

				rCount++;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeaderReStowCostbudget(XSSFSheet excelSheet, XSSFCellStyle mainHeaderStyle,
			XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				12 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("RE-STOW COST(BUDGETED) DETAILS");
		cell.setCellStyle(mainHeaderStyle);
		Row row1 = excelSheet.createRow((short) 2);

	}


private void setExcelHeaderReStowCostbudget(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		try {
			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
//			Row row2 = excelSheet.createRow((short) 3);
//			row2.setHeight((short) 350);
//			Row row3 = excelSheet.createRow((short) 4);
//			row3.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Vessel Name");

//			cell1 = row2.createCell((short) 0);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 0);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Voyage Code");

//			cell1 = row2.createCell((short) 1);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 1);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Port Code");

//			cell1 = row2.createCell((short) 2);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 2);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 2, (short) 2));

//			cell1 = row1.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("Expense Code");
//
//			cell1 = row2.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 3, (short) 3));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Approved BC Amount");

//			cell1 = row2.createCell((short) 4);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 4);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 4, (short) 4));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Re-Stow Charges Type");

//			cell1 = row2.createCell((short) 5);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 5);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 5, (short) 5));

//			cell1 = row1.createCell((short) 6);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (Via Quay)");
//
//			cell1 = row2.createCell((short) 6);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 7);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 7);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 8);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 8);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 9);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 9);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 10);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 10);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 11);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 11);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 6, (short) 11));
//
//			Cell cell2 = row3.createCell((short) 6);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(Via Quay) 20's");
//
//			cell2 = row3.createCell((short) 7);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (Via Quay) 20's");
//
//			cell2 = row3.createCell((short) 8);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(Via Quay) 40's");
//
//			cell2 = row3.createCell((short) 9);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (Via Quay) 40's");
//
//			cell2 = row3.createCell((short) 10);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(Via Quay) 45's");
//
//			cell2 = row3.createCell((short) 11);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (Via Quay) 45's");
//
//			cell1 = row1.createCell((short) 12);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (OOG)");
//
//			cell1 = row2.createCell((short) 12);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 13);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 13);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 14);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 14);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 15);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 15);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 16);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 16);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 17);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 17);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 12, (short) 17));
//
//			cell2 = row3.createCell((short) 12);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(OOG) 20's");
//
//			cell2 = row3.createCell((short) 13);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (OOG) 20's");
//
//			cell2 = row3.createCell((short) 14);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(OOG) 40's");
//
//			cell2 = row3.createCell((short) 15);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (OOG) 40's");
//
//			cell2 = row3.createCell((short) 16);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(OOG) 45's");
//
//			cell2 = row3.createCell((short) 17);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (OOG) 45's");
//
//			cell1 = row1.createCell((short) 12);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (OOG)");
//
//			cell1 = row2.createCell((short) 12);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 13);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 13);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 14);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 14);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 15);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 15);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 16);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 16);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 17);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 17);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 12, (short) 17));
//
//			cell2 = row3.createCell((short) 12);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(OOG) 20's");
//
//			cell2 = row3.createCell((short) 13);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (OOG) 20's");
//
//			cell2 = row3.createCell((short) 14);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(OOG) 40's");
//
//			cell2 = row3.createCell((short) 15);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (OOG) 40's");
//
//			cell2 = row3.createCell((short) 16);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(OOG) 45's");
//
//			cell2 = row3.createCell((short) 17);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (OOG) 45's");
//
//			cell1 = row1.createCell((short) 18);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (On-Board)");
//
//			cell1 = row2.createCell((short) 18);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 19);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 19);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 20);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 20);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 21);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 21);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 22);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 22);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 23);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 23);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 18, (short) 23));
//
//			cell2 = row3.createCell((short) 18);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(On-Board) 20's");
//
//			cell2 = row3.createCell((short) 19);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (On-Board) 20's");
//
//			cell2 = row3.createCell((short) 20);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(On-Board) 40's");
//
//			cell2 = row3.createCell((short) 21);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (On-Board) 40's");
//
//			cell2 = row3.createCell((short) 22);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Expense Amount(On-Board) 45's");
//
//			cell2 = row3.createCell((short) 23);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (On-Board) 45's");
//
//			cell1 = row1.createCell((short) 24);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("REEFER PLUG IN CHARGES");
//
//			cell1 = row2.createCell((short) 24);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 25);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 25);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 24, (short) 25));
//			
//			cell2 = row3.createCell((short) 24);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Amount (Reefer Plug in charges)");
//			
//			cell2 = row3.createCell((short) 25);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (Reefer Plug in charges)");
//			
//			cell1 = row1.createCell((short) 26);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("GST");
//
//			cell1 = row2.createCell((short) 26);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 26, (short) 27));
//			
//			cell2 = row3.createCell((short) 26);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("GST Percentage");
//			
//			cell2 = row3.createCell((short) 27);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("GST Amount");
			
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Created By");
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Approved / Rejected By");
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("HOD STATUS");

//			cell1 = row2.createCell((short) 28);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 28);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 28, (short) 28));

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("HOD REJECTED SATATUS");

//			cell1 = row2.createCell((short) 29);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 29);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 29, (short) 29));

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("HOD REVIEW");

//			cell1 = row2.createCell((short) 30);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 30);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 30, (short) 30));

//			cell1 = row2.createCell((short) 30);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 30);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 30, (short) 30));
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Commercial Optimization Remarks");

//			cell1 = row2.createCell((short) 31);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 31);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 31, (short) 31));
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Stability requirement Remarks");

//			cell1 = row2.createCell((short) 32);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 32);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 32, (short) 32));
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Planner mistake / Others Remarks");

//			cell1 = row2.createCell((short) 33);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 33);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 33, (short) 33));

//			cell1 = row1.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("HOD COMMAND");
//
//			cell1 = row2.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 27, (short) 27));

			for (int i = 0; i < 13; i++) {
				excelSheet.autoSizeColumn(i);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcelReStowCostbudget(XSSFWorkbook workbook, String rstcFilesPath) {
		String l_str_file_out = rstcFilesPath + File.separator + "reStowCostbudget_Details.xlsx";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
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

	private void setExcelRowsReStowCostbudget(XSSFWorkbook workbook, XSSFSheet excelSheet,
			List<ReStowCostbudgetApproveBean> ReStowCostbudgetApprove_dlt, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4) {
		// TODO Auto-generated method stub
		try {

			int i = 0, rCount = 3;

			for (i = 0; i < ReStowCostbudgetApprove_dlt.size(); i++) {

				if (ReStowCostbudgetApprove_dlt.get(i).getColor_flag().equals("Green")) {

					Row row5 = excelSheet.createRow((short) rCount);
					Cell cell3 = row5.createCell((short) 0);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getVesselCode()));

					cell3 = row5.createCell((short) 1);
					cell3.setCellStyle(my_style2 );
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getVoyageCode()));

					cell3 = row5.createCell((short) 2);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getPortCode()));

					cell3 = row5.createCell((short) 3);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getBcAmount());

					String chargeTypeString = String.join(",", ReStowCostbudgetApprove_dlt.get(i).getChargeType());

					cell3 = row5.createCell((short) 4);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(String.valueOf(chargeTypeString));

					cell3 = row5.createCell((short) 5);
					cell3.setCellStyle(my_style2);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getCreatedBy());

					cell3 = row5.createCell((short) 6);
					cell3.setCellStyle(my_style2);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getApprove_by_reject_by());

					cell3 = row5.createCell((short) 7);
					cell3.setCellStyle(my_style2);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelStatus());

					cell3 = row5.createCell((short) 8);
					cell3.setCellStyle(my_style2);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelRejectStatus());

					cell3 = row5.createCell((short) 9);
					cell3.setCellStyle(my_style2);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelReview());

					if (ReStowCostbudgetApprove_dlt.get(i).isComOptcheckflag()) {
						cell3 = row5.createCell((short) 10);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getComOptremarks());
					} else {
						cell3 = row5.createCell((short) 10);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(String.valueOf("-"));
					}

					if (ReStowCostbudgetApprove_dlt.get(i).isStabReqcheckflag()) {
						cell3 = row5.createCell((short) 11);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getStabReqremarks());
					} else {
						cell3 = row5.createCell((short) 11);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(String.valueOf("-"));
					}

					if (ReStowCostbudgetApprove_dlt.get(i).isPlanMischeckflag()) {
						cell3 = row5.createCell((short) 12);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getPlanMisremarks());
					} else {
						cell3 = row5.createCell((short) 12);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(String.valueOf("-"));
					}

				} else if (ReStowCostbudgetApprove_dlt.get(i).getColor_flag().equals("Red")) {

					Row row5 = excelSheet.createRow((short) rCount);
					Cell cell3 = row5.createCell((short) 0);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getVesselCode()));

					cell3 = row5.createCell((short) 1);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getVoyageCode()));

					cell3 = row5.createCell((short) 2);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getPortCode()));

					cell3 = row5.createCell((short) 3);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getBcAmount());

					String chargeTypeString = String.join(",", ReStowCostbudgetApprove_dlt.get(i).getChargeType());

					cell3 = row5.createCell((short) 4);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue(String.valueOf(chargeTypeString));

					cell3 = row5.createCell((short) 5);
					cell3.setCellStyle(my_style3);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getCreatedBy());

					cell3 = row5.createCell((short) 6);
					cell3.setCellStyle(my_style3);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getApprove_by_reject_by());

					cell3 = row5.createCell((short) 7);
					cell3.setCellStyle(my_style3);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelStatus());

					cell3 = row5.createCell((short) 8);
					cell3.setCellStyle(my_style3);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelRejectStatus());

					cell3 = row5.createCell((short) 9);
					cell3.setCellStyle(my_style3);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelReview());

					if (ReStowCostbudgetApprove_dlt.get(i).isComOptcheckflag()) {
						cell3 = row5.createCell((short) 10);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getComOptremarks());
					} else {
						cell3 = row5.createCell((short) 10);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(String.valueOf("-"));
					}

					if (ReStowCostbudgetApprove_dlt.get(i).isStabReqcheckflag()) {
						cell3 = row5.createCell((short) 11);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getStabReqremarks());
					} else {
						cell3 = row5.createCell((short) 11);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(String.valueOf("-"));
					}

					if (ReStowCostbudgetApprove_dlt.get(i).isPlanMischeckflag()) {
						cell3 = row5.createCell((short) 12);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getPlanMisremarks());
					} else {
						cell3 = row5.createCell((short) 12);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(String.valueOf("-"));
					}

				} else {

					Row row5 = excelSheet.createRow((short) rCount);
					Cell cell3 = row5.createCell((short) 0);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getVesselCode()));

					cell3 = row5.createCell((short) 1);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getVoyageCode()));

					cell3 = row5.createCell((short) 2);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt.get(i).getPortCode()));

//					cell3 = row5.createCell((short) 3);
//					cell3.setCellStyle(my_style4);
//					cell3.setCellValue(String.valueOf(ReStowCostbudgetApprove_dlt_falseList.get(i).getExpenseCode()));

					cell3 = row5.createCell((short) 3);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getBcAmount());

					String chargeTypeString = String.join(",", ReStowCostbudgetApprove_dlt.get(i).getChargeType());

					cell3 = row5.createCell((short) 4);
					cell3.setCellStyle(my_style4);
					cell3.setCellValue(String.valueOf(chargeTypeString));

//					List<String> chargeTypes = Arrays.asList(chargeTypeString.split(","));
//					if (chargeTypes.contains("Via Quay")) {
					//
//						cell3 = row5.createCell((short) 6);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getViaQuay20Examount());
					//
//						cell3 = row5.createCell((short) 7);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getViaQuay20rate());
					//
//						cell3 = row5.createCell((short) 8);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getViaQuay40Examount());
					//
//						cell3 = row5.createCell((short) 9);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getViaQuay40rate());
					//
//						cell3 = row5.createCell((short) 10);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getViaQuay45Examount());
					//
//						cell3 = row5.createCell((short) 11);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getViaQuay45rate());
					//
//					} else {
					//
//						cell3 = row5.createCell((short) 6);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 7);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 8);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 9);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 10);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 11);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//					}
					//
//					if (chargeTypes.contains("OOG")) {
//						cell3 = row5.createCell((short) 12);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOog20Examount());
					//
//						cell3 = row5.createCell((short) 13);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOog20rate());
					//
//						cell3 = row5.createCell((short) 14);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOog40Examount());
					//
//						cell3 = row5.createCell((short) 15);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOog40rate());
					//
//						cell3 = row5.createCell((short) 16);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOog45Examount());
					//
//						cell3 = row5.createCell((short) 17);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOog45rate());
//					} else {
//						cell3 = row5.createCell((short) 12);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 13);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 14);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 15);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 16);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 17);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
//					}
					//
//					if (chargeTypes.contains("On-Board")) {
//						cell3 = row5.createCell((short) 18);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOnBoard20Examount());
					//
//						cell3 = row5.createCell((short) 19);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOnBoard20rate());
					//
//						cell3 = row5.createCell((short) 20);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOnBoard40Examount());
					//
//						cell3 = row5.createCell((short) 21);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOnBoard40rate());
					//
//						cell3 = row5.createCell((short) 22);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOnBoard45Examount());
					//
//						cell3 = row5.createCell((short) 23);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getOnBoard45rate());
//					} else {
//						cell3 = row5.createCell((short) 18);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 19);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 20);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 21);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 22);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 23);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
//					}
					//
//					if (chargeTypes.contains("Reefer Plug in charges")) {
					//
//						cell3 = row5.createCell((short) 24);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getReeferPluginExamount());
					//
//						cell3 = row5.createCell((short) 25);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getReeferPluginrate());
					//
//					} else {
//						cell3 = row5.createCell((short) 24);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 25);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
//					}
					//
//					if (ReStowCostbudgetApprove_dlt_falseList.get(i).isGstcheckflag()) {
					//
//						cell3 = row5.createCell((short) 26);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getGstPercentage());
					//
//						cell3 = row5.createCell((short) 27);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(ReStowCostbudgetApprove_dlt_falseList.get(i).getGstPercentageExamount());
					//
//					} else {
//						cell3 = row5.createCell((short) 26);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
					//
//						cell3 = row5.createCell((short) 27);
//						cell3.setCellStyle(my_style4);
//						// cell3.setCellValue("");
//						cell3.setCellValue(String.valueOf("-"));
//					}

					cell3 = row5.createCell((short) 5);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getCreatedBy());

					cell3 = row5.createCell((short) 6);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getApprove_by_reject_by());

					cell3 = row5.createCell((short) 7);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelStatus());

					cell3 = row5.createCell((short) 8);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelRejectStatus());

					cell3 = row5.createCell((short) 9);
					cell3.setCellStyle(my_style4);
					// cell3.setCellValue("");
					cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getFirstLevelReview());

					if (ReStowCostbudgetApprove_dlt.get(i).isComOptcheckflag()) {
						cell3 = row5.createCell((short) 10);
						cell3.setCellStyle(my_style4);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getComOptremarks());
					} else {
						cell3 = row5.createCell((short) 10);
						cell3.setCellStyle(my_style4);
						cell3.setCellValue(String.valueOf("-"));
					}

					if (ReStowCostbudgetApprove_dlt.get(i).isStabReqcheckflag()) {
						cell3 = row5.createCell((short) 11);
						cell3.setCellStyle(my_style4);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getStabReqremarks());
					} else {
						cell3 = row5.createCell((short) 11);
						cell3.setCellStyle(my_style4);
						cell3.setCellValue(String.valueOf("-"));
					}

					if (ReStowCostbudgetApprove_dlt.get(i).isPlanMischeckflag()) {
						cell3 = row5.createCell((short) 12);
						cell3.setCellStyle(my_style4);
						cell3.setCellValue(ReStowCostbudgetApprove_dlt.get(i).getPlanMisremarks());
					} else {
						cell3 = row5.createCell((short) 12);
						cell3.setCellStyle(my_style4);
						cell3.setCellValue(String.valueOf("-"));
					}

				}

				rCount++;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeaderReStowCostbudget_Laden_Empty(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		try {
			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
			Row row2 = excelSheet.createRow((short) 3);
			row2.setHeight((short) 350);
			Row row3 = excelSheet.createRow((short) 4);
			row3.setHeight((short) 350);
			
			Cell cell2;

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Vessel Name");

//			cell1 = row2.createCell((short) 0);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 0);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 0, (short) 0));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Voyage Code");

//			cell1 = row2.createCell((short) 1);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 1);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 1, (short) 1));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Port Code");

//			cell1 = row2.createCell((short) 2);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 2);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 2, (short) 2));

//			cell1 = row1.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("Expense Code");
//
//			cell1 = row2.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 3, (short) 3));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Approved BC Amount");

//			cell1 = row2.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 3);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 3, (short) 3));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Re-Stow Charges Type");

//			cell1 = row2.createCell((short) 4);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 4);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 4, (short) 4));

//			cell1 = row1.createCell((short) 6);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (Via Quay)");
//
//			// Loop to create empty cells for rows 1 and 2 across columns 7 to 17
//			for (int col = 7; col <= 17; col++) {
//			    cell1 = row1.createCell(col);
//			    cell1.setCellStyle(subHeaderStyle);
//			    cell1.setCellValue(""); // Empty cell
//
//			    cell1 = row2.createCell(col);
//			    cell1.setCellStyle(subHeaderStyle);
//			    cell1.setCellValue(""); // Empty cell
//			}
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 6, (short) 17));
//			
//			// List of column headers
//			List<String> headersViaQuay = Arrays.asList(
//			    "Expense Amount(Via Quay - Laden) 20's", "Rate (Via Quay - Laden) 20's",
//			    "Expense Amount(Via Quay - Empty) 20's", "Rate (Via Quay - Empty) 20's",
//			    "Expense Amount(Via Quay - Laden) 40's", "Rate (Via Quay - Laden) 40's",
//			    "Expense Amount(Via Quay - Empty) 40's", "Rate (Via Quay - Empty) 40's",
//			    "Expense Amount(Via Quay - Laden) 45's", "Rate (Via Quay - Laden) 45's",
//			    "Expense Amount(Via Quay - Empty) 45's", "Rate (Via Quay - Empty) 45's"
//			);
//
//			// Start from column index 6
//			int columnIndexViaQuay = 6;
//
//			// Loop through the list and set values in row3, ensuring column stays within 6 to 17
//			for (String header : headersViaQuay) {
//			    if (columnIndexViaQuay > 17) {  // Ensure it does not exceed column 17
//			        break;
//			    }
//			    cell2 = row3.createCell(columnIndexViaQuay);
//			    cell2.setCellStyle(subHeaderStyle);
//			    cell2.setCellValue(header);
//			    columnIndexViaQuay++;
//			}
//			
//			cell1 = row1.createCell((short) 18);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (OOG)");
//
//			// Loop to create empty cells for rows 1 and 2 across columns 19 to 29
//			for (int col = 19; col <= 29; col++) {
//			    cell1 = row1.createCell(col);
//			    cell1.setCellStyle(subHeaderStyle);
//			    cell1.setCellValue(""); // Empty cell
//
//			    cell1 = row2.createCell(col);
//			    cell1.setCellStyle(subHeaderStyle);
//			    cell1.setCellValue(""); // Empty cell
//			}
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 18, (short) 29));
//			
//			// List of column headers
//			List<String> headersOOG = Arrays.asList(
//			    "Expense Amount(OOG - Laden) 20's", "Rate (OOG - Laden) 20's",
//			    "Expense Amount(OOG - Empty) 20's", "Rate (OOG - Empty) 20's",
//			    "Expense Amount(OOG - Laden) 40's", "Rate (OOG - Laden) 40's",
//			    "Expense Amount(OOG - Empty) 40's", "Rate (OOG - Empty) 40's",
//			    "Expense Amount(OOG - Laden) 45's", "Rate (OOG - Laden) 45's",
//			    "Expense Amount(OOG - Empty) 45's", "Rate (OOG - Empty) 45's"
//			);
//
//			// Start from column index 18
//			int columnIndexOOG = 18;
//
//			// Loop through the list and set values in row3, ensuring column stays within 18 to 29
//			for (String header : headersOOG) {
//			    if (columnIndexOOG > 29) {  // Ensure it does not exceed column 29
//			        break;
//			    }
//			    cell2 = row3.createCell(columnIndexOOG);
//			    cell2.setCellStyle(subHeaderStyle);
//			    cell2.setCellValue(header);
//			    columnIndexOOG++;
//			}
//			
//			cell1 = row1.createCell((short) 30);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("RESTOW CHARGES (On-Board)");
//
//			// Loop to create empty cells for rows 1 and 2 across columns 31 to 41
//			for (int col = 31; col <= 41; col++) {
//			    cell1 = row1.createCell(col);
//			    cell1.setCellStyle(subHeaderStyle);
//			    cell1.setCellValue(""); // Empty cell
//
//			    cell1 = row2.createCell(col);
//			    cell1.setCellStyle(subHeaderStyle);
//			    cell1.setCellValue(""); // Empty cell
//			}
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 30, (short) 41));
//			
//			// List of column headers
//			List<String> headersOnBoard = Arrays.asList(
//			    "Expense Amount(On-Board - Laden) 20's", "Rate (On-Board - Laden) 20's",
//			    "Expense Amount(On-Board - Empty) 20's", "Rate (On-Board - Empty) 20's",
//			    "Expense Amount(On-Board - Laden) 40's", "Rate (On-Board - Laden) 40's",
//			    "Expense Amount(On-Board - Empty) 40's", "Rate (On-Board - Empty) 40's",
//			    "Expense Amount(On-Board - Laden) 45's", "Rate (On-Board - Laden) 45's",
//			    "Expense Amount(On-Board - Empty) 45's", "Rate (On-Board - Empty) 45's"
//			);
//
//			// Start from column index 18
//			int columnIndexOnBoard = 30;
//
//			// Loop through the list and set values in row3, ensuring column stays within 30 to 41
//			for (String header : headersOnBoard) {
//			    if (columnIndexOnBoard > 41) {  // Ensure it does not exceed column 41
//			        break;
//			    }
//			    cell2 = row3.createCell(columnIndexOnBoard);
//			    cell2.setCellStyle(subHeaderStyle);
//			    cell2.setCellValue(header);
//			    columnIndexOnBoard++;
//			}
//
//			cell1 = row1.createCell((short) 42);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("REEFER PLUG IN CHARGES");
//
//			cell1 = row2.createCell((short) 42);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 43);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 43);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 42, (short) 43));
//			
//			cell2 = row3.createCell((short) 42);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Amount (Reefer Plug in charges)");
//			
//			cell2 = row3.createCell((short) 43);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("Rate (Reefer Plug in charges)");
//			
//			cell1 = row1.createCell((short) 44);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("GST");
//
//			cell1 = row2.createCell((short) 44);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row1.createCell((short) 45);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row2.createCell((short) 45);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 3, 44, (short) 45));
//			
//			cell2 = row3.createCell((short) 44);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("GST Percentage");
//			
//			cell2 = row3.createCell((short) 45);
//			cell2.setCellStyle(subHeaderStyle);
//			cell2.setCellValue("GST Amount");
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Created By");

//			cell1 = row2.createCell((short) 5);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 5);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 5, (short) 5));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Approved / Rejected By");

//			cell1 = row2.createCell((short) 6);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 6);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 6, (short) 6));
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("HOD STATUS");

//			cell1 = row2.createCell((short) 7);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 7);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//			
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 7, (short) 7));

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("HOD REJECTED SATATUS");

//			cell1 = row2.createCell((short) 8);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 8);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 8, (short) 8));

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("HOD REVIEW");

//			cell1 = row2.createCell((short) 9);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 9);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 9, (short) 9));
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Commercial Optimization Remarks");

//			cell1 = row2.createCell((short) 10);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 10);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 10, (short) 10));
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Stability requirement Remarks");

//			cell1 = row2.createCell((short) 11);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 11);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 11, (short) 11));
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Planner mistake / Others Remarks");

//			cell1 = row2.createCell((short) 12);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 12);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 12, (short) 12));

//			cell1 = row1.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("HOD COMMAND");
//
//			cell1 = row2.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			cell1 = row3.createCell((short) 27);
//			cell1.setCellStyle(subHeaderStyle);
//			cell1.setCellValue("");
//
//			excelSheet.addMergedRegion(new CellRangeAddress(2, (short) 4, 27, (short) 27));

//			for (int i = 0; i < 48; i++) {
//				excelSheet.autoSizeColumn(i);
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeaderReStowCostbudget_Laden_Empty(XSSFSheet excelSheet, XSSFCellStyle mainHeaderStyle,
			XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				51 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("RE-STOW COST(BUDGETED) DETAILS - LADEN/EMPTY");
		cell.setCellStyle(mainHeaderStyle);
		Row row1 = excelSheet.createRow((short) 2);

	}

	@Override
	public ReStowCostbudgetApproveResultBean getValidPortList() {
		return objReStowCostbudgetApproveDAO.getValidPortList();
		}
	
	@Override
	public reStowStatisticsBean reStowStatscnt(reStowStatisticsBean objRequestBean) {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.reStowStatscnt(objRequestBean);
	}
	
	
	@Override
	public ReStowCostbudgetApproveResultBean getreStowforAprRejStats(reStowStatisticsBean objRequestBean) {
		// TODO Auto-generated method stub
		return objReStowCostbudgetApproveDAO.getreStowforAprRejStats(objRequestBean);
	}
	
}
