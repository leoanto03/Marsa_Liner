package com.feedertech.operations.loading.flsSlotVariance;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;

@Service
public class FlsSlotVarianceServiceImpl implements FlsSlotVarianceService {

	@Autowired
	private FlsSlotVarianceDAO objFlsSlotVarianceDAO;
	
	@Autowired
	private AuditLogDAO auditLogDao;
	
	@Override
	public boolean flsSlotVarianceRefresh() {
		boolean isSuccess = false;
		try {
			isSuccess = objFlsSlotVarianceDAO.flsSlotVarianceRefresh();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	

	
	public String[] getStringSplit(String text) {
		String[] str = text.split(",");
		return str;
	}

	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}


	@Override
	public FlsSlotVarianceResultBean getViewSlotVarianceDetails(FlsSlotVarianceDTOBean viewobjloadingSummaryData) {
		FlsSlotVarianceResultBean objFlsSlotVarianceResultBean = new FlsSlotVarianceResultBean();
		List<FlsSlotVarianceSlotBean> slotFlsSlotVarianceBean = new ArrayList<>();
		String voyage = "",pol = "", pod = "", slotAc = "", polName = "", podName = "", mlo = "";
		int polSequence = 0;

		try {
			voyage = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getVoyage());
			pol = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getPol());
			pod = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getPod());
			slotAc=CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getSlot());
			mlo=CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getMlo());
			if (!pol.equals("")) {
				String[] pollist = pol.split(",");
				pol="";
				for (int i = 0; i < pollist.length; i++) {
					pol += "'" + pollist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
				
			}
			
			/*
			 * if (!pol.equals("")) { String pollist[] = getStringSplit1(pol);
			 * polSequence = Integer.parseInt(pollist[0]); polName = pollist[1];
			 * }
			 */

			if (!pod.equals("")) {
				String podlist[] = getStringSplit1(pod);
				podName = podlist[1];
			}
			boolean isCheck= true;
					//objFlsSlotVarianceDAO.checkTaskExcuting();
			if(isCheck){
				slotFlsSlotVarianceBean = objFlsSlotVarianceDAO.getViewSlotVarianceSummary(voyage, pol, polSequence, podName, slotAc,
						mlo);
				System.out.println("Service returns list count :  "+slotFlsSlotVarianceBean.size());
				objFlsSlotVarianceResultBean.setSlotLoadingSummary(slotFlsSlotVarianceBean);
				objFlsSlotVarianceResultBean.setVoyage(voyage);
				objFlsSlotVarianceResultBean.setVessel(objFlsSlotVarianceDAO.getVesselName(voyage));
				objFlsSlotVarianceResultBean.setLastUserDtls(objFlsSlotVarianceDAO.getLastRefreshed());
				objFlsSlotVarianceResultBean.setSuccess(true);
			}else{
				objFlsSlotVarianceResultBean.setErrors("Please Wait For Sometime,Refresh Process is Going!");
				objFlsSlotVarianceResultBean.setSuccess(false);
			}
			
			try {
				
				auditLogDao.auditLogForInsertList("","F0089","","Search");
				} catch (Exception e) {
				e.printStackTrace();
				}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFlsSlotVarianceResultBean;
	}

	@Override
	public FlsSlotVarianceResultBean getViewLsBookVarianceDetails(FlsSlotVarianceDTOBean viewobjloadingSummaryData) {
		FlsSlotVarianceResultBean objFlsSlotVarianceResultBean = new FlsSlotVarianceResultBean();
		List<FlsSlotVarianceSlotBean> slotFlsSlotVarianceBean = new ArrayList<>();
		String voyage = "",pol = "", pod = "", slotAc = "", polName = "", podName = "", mlo = "";
		int polSequence = 0;

		try {
			voyage = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getVoyage());
			pol = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getPol());
			pod = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getPod());
			slotAc=CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getSlot());
			mlo=CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getMlo());
			if (!pol.equals("")) {
				String[] pollist = pol.split(",");
				pol="";
				for (int i = 0; i < pollist.length; i++) {
					pol += "'" + pollist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
				
			}
			 
			if (!pod.equals("")) {
				String[] podlist = pod.split(",");
				pod="";
				for (int i = 0; i < podlist.length; i++) {
					pod += "'" + podlist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pod);
				pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
			}
			boolean isCheck= true;
					//objFlsSlotVarianceDAO.checkTaskExcuting();
			if(isCheck){
				slotFlsSlotVarianceBean = objFlsSlotVarianceDAO.getViewLsBookVarianceDetails(voyage, pol , pod , slotAc,
						mlo);
				System.out.println("Service returns list count :  "+slotFlsSlotVarianceBean.size());
				objFlsSlotVarianceResultBean.setSlotLoadingSummary(slotFlsSlotVarianceBean);
				objFlsSlotVarianceResultBean.setVoyage(voyage);
				objFlsSlotVarianceResultBean.setVessel(objFlsSlotVarianceDAO.getVesselName(voyage));
//				objFlsSlotVarianceResultBean.setLastUserDtls(objFlsSlotVarianceDAO.getLastRefreshed());
				objFlsSlotVarianceResultBean.setSuccess(true);
			}else{
				objFlsSlotVarianceResultBean.setErrors("Please Wait For Sometime,Refresh Process is Going!");
				objFlsSlotVarianceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objFlsSlotVarianceResultBean;
	}
	
	@Override
	public String getLastRefreshed() {
		return objFlsSlotVarianceDAO.getLastRefreshed();
	}



	@Override
	public List<CommonUtilityBean> getMLO() {
		// TODO Auto-generated method stub
		return objFlsSlotVarianceDAO.getMLO();
	}
	
	@Override
	public void excelExportPvesslAndVoyage(FlsSlotVarianceResultBean loadingSummaryMasterDetails, String filepath, String fileName ) {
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
			XSSFSheet excelsheet = workbook.createSheet("Loading vs Booking");

			setExcelMainHeader(excelsheet, mainHeaderStyle);
//			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			setExcelRowsPvesslAndVoyage(excelsheet, loadingSummaryMasterDetails, workbook , subHeaderStyle );

			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		
		private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
			Row row = excelsheet.createRow(0);
			excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 41));
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(mainHeaderstyle);
			cell.setCellValue("Loading vs Booking");

		}

		
		private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
			try {
				
				
				Row row1 = excelsheet.createRow((short) 3);
				Row row = excelsheet.createRow((short) 4);
				row.setHeight((short) 700);
				subHeaderStyle.setWrapText(true);
//				for (int i = 0; i < 42; i++) {
//					excelsheet.autoSizeColumn(i);
//				}
				int count = 0;
				Cell cell = row1.createCell((short) count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("Voyage");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("POL");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("POD");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("FPOD");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("SLOT");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("SUB SLOT");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				cell.setCellValue("BL No.");
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MLO");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 3, count, (short) count+20));
				cell.setCellValue("LOADING");
				
				cell = row.createCell(count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("M20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("M40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("D20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("D40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("R20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("R40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OOG20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OOG40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("RI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("RI40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DI420");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MI40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("IMCO20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("IMCO40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("FLX20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("FLX40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("WEIGHT");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("L-TOTAL");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 3, count, (short) count+1));

				cell = row.createCell(count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("20's");
//				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("40's");
//				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("BOOKING");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 3, count, (short) count+20));
				
				cell = row.createCell(count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("M20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("M40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("D20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("D40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("R20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("R40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OOG20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OOG40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("RI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("RI40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DI420");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MI40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("IMCO20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("IMCO40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("FLX20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("FLX40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("WEIGHT");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("B-TOTAL");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 3, count, (short) count+1));

				cell = row.createCell(count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("20's");
//				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("40's");
//				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row1.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DIFFERENCE");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 3, count, (short) count+20));
				
				cell = row.createCell(count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("M20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("M40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("D20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("D40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("R20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("R40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OOG20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("OOG40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("RI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("RI40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("DI420");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MI20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("MI40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("IMCO20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("IMCO40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("FLX20");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("FLX40");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("WEIGHT");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("B-TOTAL");
				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 3, count, (short) count+1));

				cell = row.createCell(count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("20's");
//				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));
				
				cell = row.createCell(++count);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("40's");
//				excelsheet.addMergedRegion(new CellRangeAddress(3, (short) 4, count, (short) count));

				
				count = 0;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		private void setExcelRowsPvesslAndVoyage(XSSFSheet excelsheet, FlsSlotVarianceResultBean loadingSummaryMasterDetails,
				XSSFWorkbook workbook,  XSSFCellStyle subHeaderStyle ) {
			try {

				/**
				 * Sub Total and Grand Total
				 */
				List<FlsSlotVarianceSlotBean> flsList = loadingSummaryMasterDetails.getSlotLoadingSummary();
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
				int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stDI45 = 0, tDI45 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0,stODO20 = 0, tODO20 = 0,stODO40 = 0, tODO40 = 0,stOOGI20 = 0, tOOGI20 = 0,stOOGI40 = 0, tOOGI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
				double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
				double stweight = 0.0, tWeight = 0.0;
				int globalGrandTotal = 0;
				subHeaderStyle.setWrapText(true);
				int count = 0;
				for (int i = 0; i < flsList.size(); i++) {
					
					XSSFCellStyle my_style2 = workbook.createCellStyle();
					XSSFCellStyle my_style3 = workbook.createCellStyle();
					
//					if(flsList.get(i).getFlag() == 1){
//						my_style2=dynamicSetCellStyle(workbook,new java.awt.Color(152, 251, 152),0);
//						my_style3=dynamicSetCellStyle(workbook,new java.awt.Color(152, 251, 152),1);
//					}else if(flsList.get(i).getFlag() == 2){
//						my_style2=dynamicSetCellStyle(workbook,new java.awt.Color(51, 204, 204),0);
//						my_style3=dynamicSetCellStyle(workbook,new java.awt.Color(51, 204, 204),1);
//					}else if(flsList.get(i).getFlag() == 3){
//						my_style2=dynamicSetCellStyle(workbook,new java.awt.Color(255, 165, 0),0);
//						my_style3=dynamicSetCellStyle(workbook,new java.awt.Color(255, 165, 0),1);
//					}else{
						my_style2=dynamicSetCellStyle(workbook,Color.WHITE,0);
						my_style3=dynamicSetCellStyle(workbook,Color.WHITE,1);
//					}
					
					
					
					
					/* oldPod = objBean.getPod(); */


						Row row = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(loadingSummaryMasterDetails.getVoyage());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getPol());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getPod());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getFpod());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getSlot());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getSubSlot());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getBlNo());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getCust());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getLm20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getLm40());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getLd20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLd40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLr20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLr40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLo20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLo40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLri20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLri40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLdi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLdi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLmi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLmi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLim5120());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLim5140());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLflexi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLflexi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLweight());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLt20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getLt40());

						/////Booking
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getSm20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getSm40());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getSd20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSd40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSr20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSr40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSo20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSo40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSri20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSri40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSdi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSdi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSmi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSmi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSim5120());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSim5140());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSflexi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSflexi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSweight());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSt20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getSt40());

						/////Variance
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getVm20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getVm40());
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(flsList.get(i).getVd20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVd40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVr20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVr40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVo20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVo40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVri20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVri40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVdi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVdi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVmi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVmi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVim5120());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVim5140());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVflexi20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVflexi40());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVweight());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVt20());

						cell = row.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(flsList.get(i).getVt40());

						
						
						rCount = rCount + 1;

				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		}

		private XSSFCellStyle dynamicSetCellStyle(XSSFWorkbook workbook,Color color,int id){
			
			
			
			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFColor my_color_flag = new XSSFColor(color);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);
			
			if(id == 0){
				my_style.setFont(font1);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				my_style.setFillPattern(CellStyle.SOLID_FOREGROUND);
				my_style.setFillForegroundColor(my_color_flag);	
			}else if(id == 1){
				my_style.setFont(font1);
				my_style.setWrapText(true);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
				my_style.setFillPattern(CellStyle.SOLID_FOREGROUND);
				my_style.setFillForegroundColor(my_color_flag);	
			}
			return my_style;
		}
		
		private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
			String fileName = filePath + "/" + filePathName + ".xlsx";
			FileOutputStream fileOut = null;
			try {
				fileOut = new FileOutputStream(fileName);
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
		
//		private void setFinalLoadingSummaryVoyageDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle ) {
//
//			XSSFCellStyle my_style2 = workbook.createCellStyle();
//			Font font1 = workbook.createFont();
//			font1.setFontHeight((short) 200);
//			font1.setFontName("Arial");
//			font1.setColor(HSSFColor.BLACK.index);
//			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
//			font1.setFontHeightInPoints((short) 10);
//
//			my_style2.setFont(font1);
//			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
//			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
//			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
//
//			int rowCount = 2;
//
//			Row row = excelsheet.createRow(rowCount);
//			for (int i = 0; i <= 1; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(subHeaderStyle);
//				cell.setCellValue("Vessel Name");
//			}
//
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 0, 1));
//			for (int i = 2; i <= 3; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(my_style2);
//				cell.setCellValue(fetchingactivityseries.getVesselName());
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 2, 3));
//			for (int i = 4; i <= 5; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(subHeaderStyle);
//				cell.setCellValue("Voyage");
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 4, 5));
//			for (int i = 6; i <= 7; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(my_style2);
//				cell.setCellValue(fetchingactivityseries.getVoyage());
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 6, 7));
//			for (int i = 8; i <= 9; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(subHeaderStyle);
//				cell.setCellValue("Service");
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 8, 9));
//			for (int i = 10; i <= 11; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(my_style2);
//				cell.setCellValue(fetchingactivityseries.getService());
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 10, 11));
//			for (int i = 12; i <= 13; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(subHeaderStyle);
//				cell.setCellValue("Activity");
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 12, 13));
//			for (int i = 14; i <= 15; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(my_style2);
//				cell.setCellValue(fetchingactivityseries.getActivity());
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 14, 15));
//			for (int i = 16; i <= 17; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(subHeaderStyle);
//				cell.setCellValue("Vessel Operator");
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 16, 17));
//			for (int i = 18; i <= 19; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(my_style2);
//				cell.setCellValue(fetchingactivityseries.getVesselOperator());
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 18, 19));
//			for (int i = 20; i <= 21; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(subHeaderStyle);
//				cell.setCellValue("Company Location");
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 20, 21));
//			for (int i = 22; i <= 23; i++) {
//				Cell cell = row.createCell(i);
//				cell.setCellStyle(my_style2);
//				cell.setCellValue(fetchingactivityseries.getCompanyLocation());
//			}
//			excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 22, 23));
//
//		}
}
