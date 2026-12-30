package com.feedertech.operations.loading.finalloadingsummary;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDAO;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotIterateBean;

@Service
public class FinalLoadingSummaryServiceImpl implements FinalLoadingSummaryService {

	@Autowired
	FinalLoadingSummaryDAO objFinalLoadingSummaryDAO;

	@Autowired
	LoadingSummaryDAO objLoadingSummaryDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;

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

	/**
	 * Passing Vessel and voyage Including Either POL,POD,SLOTAND STACK Details
	 * 
	 * @param objFinalLoadingSummaryDTO
	 * @return
	 */

	public FinalLoadingSummaryResultBean getViewLoadingSummaryDetails(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		FinalLoadingSummaryBean objFinalLoadingSummaryBean = new FinalLoadingSummaryBean();
		List<LoadingSummaryBean> alLoadingSummaryDetails = new ArrayList<>();
		List<LoadingSummaryContainerBean> alLoadingSummaryDetailsWithContainer = new ArrayList<>();
		List<LoadingSummarySlotBean> slotWiseTotalLoadingSummary = new ArrayList<>();
		List<LoadingSummarySlotBean> slotWithportandTotLoadingSummary = new ArrayList<>();
		List<LoadingSummaryBean> slotheaderList = new ArrayList<>();
		String vessel = "", voyage = "", pol = "", pod = "", slotAc = "", stack = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			vessel = objFinalLoadingSummaryDTO.getVessel();
			voyage = objFinalLoadingSummaryDTO.getVoyage();
			boolean agentId = userDetails.isAgent();
			pol = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(objFinalLoadingSummaryDTO.getPolList()));
			pod = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(objFinalLoadingSummaryDTO.getPodList()));
			slotAc = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSlot());
			stack = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getStack());
			String sid=CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSid());
			
			if(userDetails.isAgent() && pol.equals("") && pod.equals("")){
				pol=objFinalLoadingSummaryDAO.getPolForAgent(voyage,userDetails.getUserPortStr());
				if(pol.equals("") && pod.equals("")){
					pod=objFinalLoadingSummaryDAO.getPolForAgent(voyage,null);
				}
			}
			if(userDetails.getUserId().equalsIgnoreCase("E668") && pol.equals("") && pod.equals("")){
				pol=objFinalLoadingSummaryDAO.getPolForAgent(voyage,"'AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH'");
			}
						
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
			
			if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flsSubmit")) {
					alLoadingSummaryDetailsWithContainer = objFinalLoadingSummaryDAO.getViewLoadingSummaryDetails(vessel, voyage, pol,
							pod,  slotAc, 0, stack,sid,objFinalLoadingSummaryDTO);
					slotheaderList = objFinalLoadingSummaryDAO.getSlotHeaderList(voyage, pol, pod,  slotAc, stack, objFinalLoadingSummaryDTO);
					slotWithportandTotLoadingSummary = objFinalLoadingSummaryDAO.getViewSlotwithPortList(voyage, pol,
							pod, slotAc, stack, objFinalLoadingSummaryDTO);
					slotWiseTotalLoadingSummary = objFinalLoadingSummaryDAO.getSlotBasedTotalList(voyage, pol,  pod,
							slotAc, stack, objFinalLoadingSummaryDTO);
					objResultBean.setSlotHeaderList(slotheaderList);
					objResultBean.setSlotPortWiseLoadingSummary(slotWithportandTotLoadingSummary);
					objResultBean.setSlotTotalLoadingSummary(slotWiseTotalLoadingSummary);
					objResultBean.setGetLoadingSummaryDetailsWthCont(alLoadingSummaryDetailsWithContainer);
				} else if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flshistory")) {
					alLoadingSummaryDetails = objFinalLoadingSummaryDAO.getViewLoadingSummaryDetailswithAudit(voyage, pol, pod,
							slotAc, stack, objFinalLoadingSummaryDTO);
					objResultBean.setGetLoadingSummaryDetails(alLoadingSummaryDetails);
				} else if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("containerMap")) {
					alLoadingSummaryDetailsWithContainer = objFinalLoadingSummaryDAO.getViewLoadingSummaryDetails(vessel, voyage, pol,
							pod,  slotAc, 1, stack,"0", objFinalLoadingSummaryDTO);
					objResultBean.setGetLoadingSummaryDetailsWthCont(alLoadingSummaryDetailsWithContainer);
					HashSet<Integer> uniquevalues=new HashSet<>();
					for(int i=0;i<alLoadingSummaryDetailsWithContainer.size();i++){
						uniquevalues.add(alLoadingSummaryDetailsWithContainer.get(i).getContainerPairID());
					}
					objResultBean.setUniqueContainerpair(uniquevalues);
				}else if(objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("tscontainerMap")){
					alLoadingSummaryDetailsWithContainer = objFinalLoadingSummaryDAO.getViewLoadingSummaryDetails(vessel, voyage, pol,
							pod,  slotAc, 2, stack,"0", objFinalLoadingSummaryDTO);
					objResultBean.setGetLoadingSummaryDetailsWthCont(alLoadingSummaryDetailsWithContainer);
					HashSet<Integer> uniquevalues=new HashSet<>();
					for(int i=0;i<alLoadingSummaryDetailsWithContainer.size();i++){
						uniquevalues.add(alLoadingSummaryDetailsWithContainer.get(i).getContainerPairID());
					}
					objResultBean.setUniqueContainerpair(uniquevalues);
				} else if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flsSubmitDF")) {

					alLoadingSummaryDetailsWithContainer = objFinalLoadingSummaryDAO.getViewLoadingSummaryDetails(vessel, voyage, pol,
							pod,  slotAc, 3, stack,sid,objFinalLoadingSummaryDTO);
					slotheaderList = objFinalLoadingSummaryDAO.getSlotHeaderListDF(voyage, pol, pod,  slotAc, stack, objFinalLoadingSummaryDTO);
					slotWithportandTotLoadingSummary = objFinalLoadingSummaryDAO.getViewSlotwithPortListDF(voyage, pol,
							pod, slotAc, stack, objFinalLoadingSummaryDTO);
					slotWiseTotalLoadingSummary = objFinalLoadingSummaryDAO.getSlotBasedTotalListDF(voyage, pol,  pod,
							slotAc, stack, objFinalLoadingSummaryDTO);
					objResultBean.setSlotHeaderList(slotheaderList);
					objResultBean.setSlotPortWiseLoadingSummary(slotWithportandTotLoadingSummary);
					objResultBean.setSlotTotalLoadingSummary(slotWiseTotalLoadingSummary);
					objResultBean.setGetLoadingSummaryDetailsWthCont(alLoadingSummaryDetailsWithContainer);
				
				}

				objFinalLoadingSummaryBean = objFinalLoadingSummaryDAO.fetchingActivityService(voyage);

				objResultBean.setObjflsBean(objFinalLoadingSummaryBean);

				if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flsSubmit") || objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flsSubmitDF")
						|| objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("containerMap") || objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("tscontainerMap")) {

					if (objResultBean.getGetLoadingSummaryDetailsWthCont().size() > 0) {
						objResultBean.setSuccess(true);
					} else if (objResultBean.getGetLoadingSummaryDetailsWthCont().size() == 0
							&& objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flsSubmit")) {
						List<Map<String, Object>> checkUnlock = objFinalLoadingSummaryDAO.checkUnlockDataOrNot(vessel, voyage, pol,
								pod, slotAc, stack, objFinalLoadingSummaryDTO);
						if (checkUnlock.size() > 0) {
							String ErrorMsg = "";
							for (Map<String, Object> rows : checkUnlock) {
								ErrorMsg = (String) rows.get("EMP_NAME") + " at " + (String) rows.get("unlockDt");
							}
							ErrorMsg = "Loadings unlocked for this Voyage -" + voyage + " , "
									+ dynamicErrorMessage(pol,pod) + " by " + ErrorMsg;
							System.out.println(ErrorMsg);

							objResultBean.setErrors(ErrorMsg);
							objResultBean.setSuccess(false);
						} else {
							objResultBean.setErrors("RecordsEmpty");
							objResultBean.setSuccess(false);
						}
					} else {
						objResultBean.setErrors("RecordsEmpty");
						objResultBean.setSuccess(false);
					}
				} else if (objFinalLoadingSummaryDTO.getMethodName().equalsIgnoreCase("flshistory")) {
					if (alLoadingSummaryDetails.size() > 0) {
						objResultBean.setSuccess(true);
					} else {
						objResultBean.setErrors("RecordsEmpty");
						objResultBean.setSuccess(false);
					}
				}
				
				
				try {
					auditLogDao.auditLogForInsertList("", "F0076", "", "Search");
				} catch (Exception e) {
					e.printStackTrace();
				}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return objResultBean;
	}

	private String dynamicErrorMessage(String polName, String podName) {
		String errorMsg = "";
		if (!polName.equals("")) {
			errorMsg += " POL : " + polName + "";
		}
		if (!podName.equals("")) {
			if (errorMsg.equals(""))
				errorMsg += " POD : "+ podName + "";
			else
				errorMsg += ",POD : "+ podName + "";
		}

		return errorMsg;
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
	public FinalLoadingSummaryResultBean exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName) {
		FinalLoadingSummaryResultBean objexBean = new FinalLoadingSummaryResultBean();
		List<LoadingSummaryContainerBean> loadingSummaryMasterDetails = null;
		List<LoadingSummarySlotIterateBean> slotEachRowPortList = null;
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		FinalLoadingSummaryDTO objflsdtobean = new FinalLoadingSummaryDTO();
		try {
			objflsdtobean.setMethodName("flsSubmit");
			objflsdtobean.setVessel(obJLoadingSummaryDTOBean.getVessel());
			objflsdtobean.setVoyage(obJLoadingSummaryDTOBean.getVoyage());
			String slot = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getSlot());
			String stack = CommonExcelUtils.checkEmptyString(obJLoadingSummaryDTOBean.getStack());
			/**
			 * Excel Export Passing Only vessel and voyage
			 */
			objflsdtobean.setPolList(obJLoadingSummaryDTOBean.getPolList());
			objflsdtobean.setPodList(obJLoadingSummaryDTOBean.getPodList());
			objflsdtobean.setSlot(slot);
			objflsdtobean.setStack(stack);
			objflsdtobean.setSid("1");
			objflsdtobean.setMloshtname(obJLoadingSummaryDTOBean.getCompanyCode());
			objResultBean = getViewLoadingSummaryDetails(objflsdtobean);
			loadingSummaryMasterDetails = objResultBean.getGetLoadingSummaryDetailsWthCont();
			List slotHeaderList = objResultBean.getSlotHeaderList();
			slotEachRowPortList = obJLoadingSummaryDTOBean.getSlotIterateBeanExport();
			List<LoadingSummarySlotIterateBean> slotSubTotal = obJLoadingSummaryDTOBean.getSlotIterateBeanExportSubTotal();
			FinalLoadingSummaryBean fetchingactivityseries = objResultBean.getObjflsBean();
			
			
			excelExportPvesslAndVoyage(loadingSummaryMasterDetails, slotHeaderList, slotEachRowPortList, slotSubTotal, filepath,
					fetchingactivityseries, fileName, obJLoadingSummaryDTOBean.getSlotFinalTotalExport());
			objexBean.setCode(fileName);
			objexBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objexBean;
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 41));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Final Loading Summary Report");

	}

	private void setFinalLoadingSummaryVoyageDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,
			FinalLoadingSummaryBean fetchingactivityseries) {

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
		for (int i = 0; i <= 1; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Name");
		}

		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 0, 1));
		for (int i = 2; i <= 3; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(my_style2);
			cell.setCellValue(fetchingactivityseries.getVesselName());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 2, 3));
		for (int i = 4; i <= 5; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 4, 5));
		for (int i = 6; i <= 7; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(my_style2);
			cell.setCellValue(fetchingactivityseries.getVoyage());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 6, 7));
		for (int i = 8; i <= 9; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 8, 9));
		for (int i = 10; i <= 11; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(my_style2);
			cell.setCellValue(fetchingactivityseries.getService());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 10, 11));
		for (int i = 12; i <= 13; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Activity");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 12, 13));
		for (int i = 14; i <= 15; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(my_style2);
			cell.setCellValue(fetchingactivityseries.getActivity());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 14, 15));
		for (int i = 16; i <= 17; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 16, 17));
		for (int i = 18; i <= 19; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(my_style2);
			cell.setCellValue(fetchingactivityseries.getVesselOperator());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 18, 19));
		for (int i = 20; i <= 21; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Company Location");
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 20, 21));
		for (int i = 22; i <= 23; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(my_style2);
			cell.setCellValue(fetchingactivityseries.getCompanyLocation());
		}
		excelsheet.addMergedRegion(new CellRangeAddress(rowCount, rowCount, 22, 23));

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 42; i++) {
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
			cell.setCellValue("POL ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD ISO CODE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STACK");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL NO");
			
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
			cell.setCellValue("DI45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI40");
			
			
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
			cell.setCellValue("W0 NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE TO");
			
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

	private void excelExportPvesslAndVoyage(List<LoadingSummaryContainerBean> loadingSummaryMasterDetails, List slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotIterateBean> slotSubTotalDetails, String filepath,
			FinalLoadingSummaryBean fetchingactivityseries, String fileName, LoadingSummarySlotIterateBean objLoadingSummarySlotIterateBean) {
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
			XSSFSheet excelsheet = workbook.createSheet("FinalLoadingSummary");

			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, fetchingactivityseries);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			setExcelRowsPvesslAndVoyage(excelsheet, loadingSummaryMasterDetails, workbook, slotHeaderList, slotEachRowPortList, slotSubTotalDetails,
					subHeaderStyle, objLoadingSummarySlotIterateBean);

			writeExcel(workbook, filepath, fileName);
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
	
	
	
	private void setExcelRowsPvesslAndVoyage(XSSFSheet excelsheet, List<LoadingSummaryContainerBean> loadingSummaryMasterDetails,
			XSSFWorkbook workbook, List slotHeaderList, List<LoadingSummarySlotIterateBean> slotEachRowPortList,
			List<LoadingSummarySlotIterateBean> slotSubTotalDetails, XSSFCellStyle subHeaderStyle,
			LoadingSummarySlotIterateBean objLoadingSummarySlotIterateBean) {
		try {
			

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
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stDI45 = 0, tDI45 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0,stODO20 = 0, tODO20 = 0,stODO40 = 0, tODO40 = 0,stOOGI20 = 0, tOOGI20 = 0,stOOGI40 = 0, tOOGI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			for (int i = 0; i < loadingSummaryMasterDetails.size(); i++) {
				
				XSSFCellStyle my_style2 = workbook.createCellStyle();
				XSSFCellStyle my_style3 = workbook.createCellStyle();
				
				if(loadingSummaryMasterDetails.get(i).getFlag() == 1){
					my_style2=dynamicSetCellStyle(workbook,new java.awt.Color(152, 251, 152),0);
					my_style3=dynamicSetCellStyle(workbook,new java.awt.Color(152, 251, 152),1);
				}else if(loadingSummaryMasterDetails.get(i).getFlag() == 2){
					my_style2=dynamicSetCellStyle(workbook,new java.awt.Color(51, 204, 204),0);
					my_style3=dynamicSetCellStyle(workbook,new java.awt.Color(51, 204, 204),1);
				}else if(loadingSummaryMasterDetails.get(i).getFlag() == 3){
					my_style2=dynamicSetCellStyle(workbook,new java.awt.Color(255, 165, 0),0);
					my_style3=dynamicSetCellStyle(workbook,new java.awt.Color(255, 165, 0),1);
				}else{
					my_style2=dynamicSetCellStyle(workbook,Color.WHITE,0);
					my_style3=dynamicSetCellStyle(workbook,Color.WHITE,1);
				}
				
				
				
				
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
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPolIsoCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPodIsoCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFpodIsoCode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getStack());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getBlNo());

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
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
					stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
					tDI45 += stDI45;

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
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
					stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
					tODO20 += stODO20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
					stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
					tODO40 += stODO40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
					stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
					tOOGI20 += stOOGI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
					stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
					tOOGI40 += stOOGI40;
					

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
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getWoNumber());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getInvoiceTo());

					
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
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPolIsoCode());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPodIsoCode());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFpodIsoCode());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getStack());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getBlNo());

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
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
						stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						tDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						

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
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
						stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
						tODO20 += loadingSummaryMasterDetails.get(i).getOdo20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
						stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						tODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
						tOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						tOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();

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
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getWoNumber());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getInvoiceTo());

						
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

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 8));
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
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2=row2.createCell(count++);
						cell2.setCellStyle(totalStyle);
						
						cell2=row2.createCell(count++);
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
						cell2.setCellValue(stDI45);
						stDI45 = 0;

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
						cell2.setCellValue(stODO20);
						stODO20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stODO40);
						stODO40 = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOOGI20);
						stOOGI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOOGI40);
						stOOGI40 = 0;
								
								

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
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPolIsoCode());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPodIsoCode());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFpodIsoCode());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getStack());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getBlNo());
						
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
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
						stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						tDI45 += stDI45;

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
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
						stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
						tODO20 += stODO20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
						stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						tODO40 += stODO40;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
						tOOGI20 += stOOGI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						tOOGI40 += stOOGI40;
						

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
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getWoNumber());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getInvoiceTo());
						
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
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 8));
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
					cell4.setCellValue(stDI45);
					stDI45 = 0;
					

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
					cell4.setCellValue(stODO20);
					stODO20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stODO40);
					stODO40 = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOOGI20);
					stOOGI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOOGI40);
					stOOGI40 = 0;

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
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 8));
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
					cell5.setCellValue(tDI45);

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
					cell5.setCellValue(tODO20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tODO40);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOOGI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOOGI40);
					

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
					subHeaderStyle, objLoadingSummarySlotIterateBean);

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
	public boolean exportLaodingSummaryHistory(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath) {
		boolean isSuccess = false;
		List<LoadingSummaryBean> loadingSummaryMasterDetails = null;
		List<LoadingSummarySlotIterateBean> slotEachRowPortList = null;
		List<LoadingSummarySlotBean> slotSubTotalDetails = null;
		FinalLoadingSummaryResultBean objResultBean = new FinalLoadingSummaryResultBean();
		FinalLoadingSummaryDTO objflsdtobean = new FinalLoadingSummaryDTO();
		try {
			objflsdtobean.setMethodName("flshistory");
			objflsdtobean.setVoyage(obJLoadingSummaryDTOBean.getVoyage());
			objflsdtobean.setPol(obJLoadingSummaryDTOBean.getPol());
			objResultBean = getViewLoadingSummaryDetails(objflsdtobean);
			loadingSummaryMasterDetails = objResultBean.getGetLoadingSummaryDetails();
			List slotHeaderList = objResultBean.getSlotHeaderList();
			slotEachRowPortList = obJLoadingSummaryDTOBean.getSlotIterateBeanExport();
			slotSubTotalDetails = obJLoadingSummaryDTOBean.getSlotSubTotalExport();
			FinalLoadingSummaryBean fetchingactivityseries = objResultBean.getObjflsBean();
			excelExport1(loadingSummaryMasterDetails, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, filepath, fetchingactivityseries);
			System.out.println("Excel Completed");
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	private void excelExport1(List<LoadingSummaryBean> loadingSummaryMasterDetails, List slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails, String filepath,
			FinalLoadingSummaryBean fetchingactivityseries) {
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
			XSSFSheet excelsheet = workbook.createSheet("FinalLoadingSummaryHistory");

			setExcelMainHeader1(excelsheet, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetails1(excelsheet, workbook, subHeaderStyle, fetchingactivityseries);
			setExcelSubHeader1(excelsheet, subHeaderStyle);

			setExcelRows1(excelsheet, loadingSummaryMasterDetails, workbook, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, subHeaderStyle);

			String fileName = "FinalLoadingSummaryHistory";
			writeExcel1(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 33));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("FinalLoadingSummary History");

	}

	private void setFinalLoadingSummaryVoyageDetails1(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,
			FinalLoadingSummaryBean fetchingactivityseries) {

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

	private void setExcelSubHeader1(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
			Cell cell = row.createCell(0);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");
			cell = row.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(14);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");
			cell = row.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");
			cell = row.createCell(17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(18);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");
			cell = row.createCell(19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");
			cell = row.createCell(20);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");
			cell = row.createCell(21);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");
			cell = row.createCell(22);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");
			
			cell = row.createCell(23);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");
			
			cell = row.createCell(24);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");
			
			cell = row.createCell(25);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(26);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-20");

			cell = row.createCell(27);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-40");

			cell = row.createCell(28);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM51-20");

			cell = row.createCell(29);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM51-40");

			cell = row.createCell(30);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SLOT LOSS");

			cell = row.createCell(31);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(32);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MODIFIED BY");
			cell = row.createCell(33);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("APPROVED BY");
			cell = row.createCell(34);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UNLOCK BY");
			cell = row.createCell(35);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOADING ID");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows1(XSSFSheet excelsheet, List<LoadingSummaryBean> loadingSummaryMasterDetails, XSSFWorkbook workbook,
			List slotHeaderList, List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails,
			XSSFCellStyle subHeaderStyle) {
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
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stDI45 = 0, tDI45 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0,stODO20 = 0, tODO20 = 0,stODO40 = 0, tODO40 = 0,stOOGI20 = 0, tOOGI20 = 0,stOOGI40 = 0, tOOGI40 = 0, stFLEXI = 0, tFLEXI = 0, stoogslotLoss = 0, toogslotLoss = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;

			int count = 0;
			for (int i = 0; i < loadingSummaryMasterDetails.size(); i++) {

				/* oldPod = objBean.getPod(); */

				if (i == 0) {
					Row row = excelsheet.createRow((short) rCount);

					Cell cell = row.createCell(0);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

					cell = row.createCell(2);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

					cell = row.createCell(3);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

					cell = row.createCell(4);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
					stm20 += loadingSummaryMasterDetails.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(5);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
					stm40 += loadingSummaryMasterDetails.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(6);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
					stm45 += loadingSummaryMasterDetails.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(7);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
					std20 += loadingSummaryMasterDetails.get(i).getD20();
					td20 += std20;

					cell = row.createCell(8);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
					std40 += loadingSummaryMasterDetails.get(i).getD40();
					td40 += std40;

					cell = row.createCell(9);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
					std45 += loadingSummaryMasterDetails.get(i).getD45();
					td45 += std45;

					cell = row.createCell(10);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
					str20 += loadingSummaryMasterDetails.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(11);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
					str40 += loadingSummaryMasterDetails.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(12);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
					stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(13);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
					stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(14);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
					stri20 += loadingSummaryMasterDetails.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(15);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
					stri40 += loadingSummaryMasterDetails.get(i).getrI40();
					tri40 += stri40;

					cell = row.createCell(16);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
					stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(17);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
					sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(18);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
					stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
					tTotal += stTotal;

					cell = row.createCell(19);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
					stweight += loadingSummaryMasterDetails.get(i).getWeight();
					tWeight += stweight;

					cell = row.createCell(20);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
					stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
					tMH40 += stMH40;

					cell = row.createCell(21);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
					stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
					tDH40 += stDH40;

					cell = row.createCell(22);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
					stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
					tRH40 += stRH40;

					cell = row.createCell(23);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
					stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
					tDI20 += stDI20;

					cell = row.createCell(24);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
					stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
					tDI40 += stDI40;
					
					cell = row.createCell(25);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
					stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
					tDI45 += stDI45;

					cell = row.createCell(26);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
					stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
					tMI20 += stMI20;

					cell = row.createCell(27);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
					stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
					tMI40 += stMI40;
					
					cell = row.createCell(28);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
					stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
					tODO20 += stODO20;

					cell = row.createCell(29);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
					stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
					tODO40 += stODO40;
					
					cell = row.createCell(30);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
					stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
					tOOGI20 += stOOGI20;

					cell = row.createCell(31);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
					stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
					tOOGI40 += stOOGI40;

					cell = row.createCell(32);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
					stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(33);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
					stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;

					cell = row.createCell(34);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

					cell = row.createCell(35);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getModifiedBy());

					cell = row.createCell(36);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getApprovedBy());

					cell = row.createCell(37);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getUnlockBy());

					cell = row.createCell(38);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getLoadingId());

					rCount = rCount + 1;
				} else {

					if (loadingSummaryMasterDetails.get(i).getPod().equals(loadingSummaryMasterDetails.get(i - 1).getPod())) {

						Row row1 = excelsheet.createRow((short) rCount);

						Cell cell1 = row1.createCell(0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell1 = row1.createCell(1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell1 = row1.createCell(2);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell1 = row1.createCell(3);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell1 = row1.createCell(4);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += stm20;

						cell1 = row1.createCell(5);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += stm40;

						cell1 = row1.createCell(6);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += stm45;

						cell1 = row1.createCell(7);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += std20;

						cell1 = row1.createCell(8);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += std40;

						cell1 = row1.createCell(9);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += std45;

						cell1 = row1.createCell(10);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += str20;

						cell1 = row1.createCell(11);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += str40;

						cell1 = row1.createCell(12);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += stoog20;

						cell1 = row1.createCell(13);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += stoog40;

						cell1 = row1.createCell(14);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += stri20;

						cell1 = row1.createCell(15);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += stri40;

						cell1 = row1.createCell(16);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += stTotal20;

						cell1 = row1.createCell(17);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += sTotal40;

						cell1 = row1.createCell(18);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += stTotal;

						cell1 = row1.createCell(19);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += stweight;

						cell1 = row1.createCell(20);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += stMH40;

						cell1 = row1.createCell(21);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += stDH40;

						cell1 = row1.createCell(22);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += stRH40;

						cell1 = row1.createCell(23);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += stDI20;

						cell1 = row1.createCell(24);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += stDI40;
						
						cell1 = row1.createCell(25);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
						stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						tDI45 += stDI45;

						cell1 = row1.createCell(26);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += stMI20;

						cell1 = row1.createCell(27);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += stMI40;
						
						cell1 = row1.createCell(28);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
						stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
						tODO20 += stODO20;

						cell1 = row1.createCell(29);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
						stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						tODO40 += stODO40;
						
						cell1 = row1.createCell(30);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
						tOOGI20 += stOOGI20;

						cell1 = row1.createCell(31);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						tOOGI40 += stOOGI40;

						cell1 = row1.createCell(32);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += stFLEXI;

						cell1 = row1.createCell(33);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += stoogslotLoss;

						cell1 = row1.createCell(34);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell1 = row1.createCell(35);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getModifiedBy());

						cell1 = row1.createCell(36);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getApprovedBy());

						cell1 = row1.createCell(37);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getUnlockBy());

						cell1 = row1.createCell(38);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getLoadingId());

						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow((short) rCount);

						Cell cell2 = row2.createCell(0);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 3));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i - 1).getPod());

						cell2 = row2.createCell(1);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(2);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(3);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(4);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);

						stm20 = 0;

						cell2 = row2.createCell(5);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(6);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(7);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(8);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(9);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(10);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(11);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(12);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(13);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(14);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(15);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(16);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(17);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(18);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(19);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(20);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(21);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(22);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(23);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(24);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;
						
						cell2 = row2.createCell(25);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI45);
						stDI45 = 0;

						cell2 = row2.createCell(26);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(27);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;
						
						cell2 = row2.createCell(28);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stODO20);
						stODO20 = 0;

						cell2 = row2.createCell(29);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stODO40);
						stODO40 = 0;
						
						cell2 = row2.createCell(30);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOOGI20);
						stOOGI20 = 0;

						cell2 = row2.createCell(31);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOOGI40);
						stOOGI40 = 0;

						cell2 = row2.createCell(32);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI);
						stFLEXI = 0;

						cell2 = row2.createCell(33);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(34);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(35);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(36);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(37);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(38);
						cell2.setCellStyle(totalStyle1);

						rCount = rCount + 1;
						Row row3 = excelsheet.createRow((short) rCount);

						Cell cell3 = row3.createCell(0);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell3 = row3.createCell(1);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell3 = row3.createCell(2);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell3 = row3.createCell(3);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell3 = row3.createCell(4);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += stm20;

						cell3 = row3.createCell(5);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += stm40;

						cell3 = row3.createCell(6);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += stm45;

						cell3 = row3.createCell(7);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += std20;

						cell3 = row3.createCell(8);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += std40;

						cell3 = row3.createCell(9);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += std45;

						cell3 = row3.createCell(10);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += str20;

						cell3 = row3.createCell(11);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += str40;

						cell3 = row3.createCell(12);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += stoog20;

						cell3 = row3.createCell(13);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += stoog40;

						cell3 = row3.createCell(14);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += stri20;

						cell3 = row3.createCell(15);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += stri40;

						cell3 = row3.createCell(16);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += stTotal20;

						cell3 = row3.createCell(17);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += sTotal40;

						cell3 = row3.createCell(18);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += stTotal;

						cell3 = row3.createCell(19);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += stweight;

						cell3 = row3.createCell(20);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += stMH40;

						cell3 = row3.createCell(21);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += stDH40;

						cell3 = row3.createCell(22);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += stRH40;

						cell3 = row3.createCell(23);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += stDI20;

						cell3 = row3.createCell(24);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += stDI40;
						
						cell3 = row3.createCell(25);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
						stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						tDI45 += stDI45;

						cell3 = row3.createCell(26);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += stMI20;

						cell3 = row3.createCell(27);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += stMI40;
						
						cell3 = row3.createCell(28);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
						stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
						tODO20 += stODO20;

						cell3 = row3.createCell(29);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
						stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						tODO40 += stODO40;
						
						cell3 = row3.createCell(30);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
						tOOGI20 += stOOGI20;

						cell3 = row3.createCell(31);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						tOOGI40 += stOOGI40;

						cell3 = row3.createCell(32);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += stFLEXI;

						cell3 = row3.createCell(33);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += stoogslotLoss;

						cell3 = row3.createCell(34);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell3 = row3.createCell(35);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getModifiedBy());

						cell3 = row3.createCell(36);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getApprovedBy());

						cell3 = row3.createCell(37);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getUnlockBy());

						cell3 = row3.createCell(38);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getLoadingId());

						rCount = rCount + 1;
					}

				}

				if (i == loadingSummaryMasterDetails.size() - 1) {

					Row row4 = excelsheet.createRow((short) rCount);

					Cell cell4 = row4.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 3));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i).getPod());

					cell4 = row4.createCell(1);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(2);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(3);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(4);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm20);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);

					cell4 = row4.createCell(5);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);

					cell4 = row4.createCell(6);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm45);

					cell4 = row4.createCell(7);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);

					cell4 = row4.createCell(8);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);

					cell4 = row4.createCell(9);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);

					cell4 = row4.createCell(10);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);

					cell4 = row4.createCell(11);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);

					cell4 = row4.createCell(12);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);

					cell4 = row4.createCell(13);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);

					cell4 = row4.createCell(14);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);

					cell4 = row4.createCell(15);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);

					cell4 = row4.createCell(16);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);

					cell4 = row4.createCell(17);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);

					cell4 = row4.createCell(18);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);

					cell4 = row4.createCell(19);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);

					cell4 = row4.createCell(20);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);

					cell4 = row4.createCell(21);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);

					cell4 = row4.createCell(22);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);

					cell4 = row4.createCell(23);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);

					cell4 = row4.createCell(24);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					
					cell4 = row4.createCell(25);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI45);

					cell4 = row4.createCell(26);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);

					cell4 = row4.createCell(27);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					
					cell4 = row4.createCell(28);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stODO20);

					cell4 = row4.createCell(29);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stODO40);
					
					cell4 = row4.createCell(30);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOOGI20);

					cell4 = row4.createCell(31);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOOGI40);

					cell4 = row4.createCell(32);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI);

					cell4 = row4.createCell(33);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);

					cell4 = row4.createCell(34);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(35);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(36);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(37);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(38);
					cell4.setCellStyle(totalStyle1);
					rCount = rCount + 1;

					Row row5 = excelsheet.createRow((short) rCount);
					Cell cell5 = row5.createCell(0);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 3));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(1);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(2);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(3);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(4);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(5);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(6);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(7);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(8);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);

					cell5 = row5.createCell(9);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(10);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(11);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(12);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(13);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(14);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(15);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(16);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(17);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(18);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(19);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(20);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(21);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(22);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(23);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(24);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);
					
					cell5 = row5.createCell(25);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI45);

					cell5 = row5.createCell(26);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(27);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);
					
					cell5 = row5.createCell(28);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tODO20);

					cell5 = row5.createCell(29);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tODO40);
					
					cell5 = row5.createCell(30);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOOGI20);

					cell5 = row5.createCell(31);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOOGI40);

					cell5 = row5.createCell(32);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI);

					cell5 = row5.createCell(33);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(34);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(35);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(36);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(37);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(38);
					cell5.setCellStyle(totalStyle1);
					globalGrandTotal = rCount + 2;
				}

			}

			slotCalculationMethod1(excelsheet, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, workbook, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void slotCalculationMethod1(XSSFSheet excelsheet, List<LoadingSummaryBean> slotHeaderList,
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

	private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = filePath + "/FinalLoadingSummaryHistory.xlsx";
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
	public FinalLoadingSummaryBean getFecthingActivityService(String voyageCode) {
		// TODO Auto-generated method stub
		return objFinalLoadingSummaryDAO.fetchingActivityService(voyageCode);

	}

	@Override
	public FinalLoadingSummaryResultBean getcontainerMapValues(FinalLoadingSummaryBean objBean) {
		// TODO Auto-generated method stub
		return objFinalLoadingSummaryDAO.getcontainerMapValues(objBean);
	}

	@Override
	public FinalLoadingSummaryResultBean sUpdateContainerMapDetails(FinalLoadingSummaryDTO objBean) {
		FinalLoadingSummaryResultBean bean = new FinalLoadingSummaryResultBean();
		String slotmsgDtlId = "";
		String containerNo = "";
		boolean isSuccess = false;
		bean.setSuccess(isSuccess);
		try {
			for (LoadingSummaryContainerBean objContainerBean : objBean.getLoadingsummCont()) {

				if (objContainerBean.isDefaultcheckBoxId()) {

					if (objContainerBean.getFinalloadingSummarContBean().size() > 0) {
						for (FinalLoadingSummaryContainerBean oblflsContainerBean : objContainerBean.getFinalloadingSummarContBean()) {

							if (oblflsContainerBean.isContainerMap()) {
								if (slotmsgDtlId.equals("")) {
									slotmsgDtlId += "'" + oblflsContainerBean.getSlotMsgDtlId() + "'";
								} else if (!slotmsgDtlId.equals("")) {
									slotmsgDtlId += ",'" + oblflsContainerBean.getSlotMsgDtlId() + "'";
								}
								if (containerNo.equals("")) {
									containerNo += "'" + oblflsContainerBean.getContainerno() + "'";
								} else if (!containerNo.equals("")) {
									containerNo += ",'" + oblflsContainerBean.getContainerno() + "'";
								}
							}
						}
						boolean tsContainerVal = false;
						System.out.println(objContainerBean.getBlNo());
						System.out.println(slotmsgDtlId);
						System.out.println(objContainerBean.getBookDetailId());
						if(objBean.getMethodId() == 0){
							isSuccess = objFinalLoadingSummaryDAO.UpdateContainerInSlotMsgDtlTabl(objContainerBean.getBlNo(), slotmsgDtlId);
						}else if(objBean.getMethodId()  == 1){
							tsContainerVal = objFinalLoadingSummaryDAO.checkTSContainer(objContainerBean.getVoyage(), objContainerBean.getBookDetailId(), containerNo);
							if (!tsContainerVal) {
								isSuccess = objFinalLoadingSummaryDAO.UpdateContainerDtlsTsSlotMsgDtl(objContainerBean.getBookDetailId(),slotmsgDtlId);
							} else if (tsContainerVal) {
								bean.setMessage("Existing T/S containers are mismatching for the loading - " +objContainerBean.getLoadingId());
								break;
							}
						}
						slotmsgDtlId = "";
												
					}

				}

			}
			bean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<LoadingSummaryContainerBean> getUtilizedTeus(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO) {
		List<LoadingSummaryContainerBean> alresult = new ArrayList<>();
		String vessel = "", voyage = "", pol = "", polName = "", podName = "", pod = "", slotAc = "", stack = "";
		int polSequence = 0;
		try {
			vessel = objFinalLoadingSummaryDTO.getVessel();
			voyage = objFinalLoadingSummaryDTO.getVoyage();
			pol = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getPol());
			pod = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getPod());
			slotAc = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getSlot());
			stack = CommonExcelUtils.checkEmptyString(objFinalLoadingSummaryDTO.getStack());
			if (!pol.equals("")) {
				String pollist[] = getStringSplit(pol);
				polSequence = Integer.parseInt(pollist[0]);
				polName = pollist[1];
			}

			if (!pod.equals("")) {
				String podlist[] = getStringSplit(pod);
				podName = podlist[1];
			}

			if (objFinalLoadingSummaryDTO.getPolList().size() > 0) {
				String polcommaValues = StringUtils.collectionToCommaDelimitedString(objFinalLoadingSummaryDTO.getPolList());
				pol = "";
				String[] polseqComma = polcommaValues.split(",");
				for (int i = 0; i < polseqComma.length; i++) {
					pol += "'" + polseqComma[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
				polName = pol;
			}
			
			if (objFinalLoadingSummaryDTO.getPodList().size() > 0) {
				String podcommaValues = StringUtils.collectionToCommaDelimitedString(objFinalLoadingSummaryDTO.getPodList());
				pod = "";
				String[] polseqComma = podcommaValues.split(",");
				for (int i = 0; i < polseqComma.length; i++) {
					pod += "'" + polseqComma[i] + "',";
				}
				StringBuilder str = new StringBuilder(pod);
				pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();	
				podName = pod;
				
			}
			

			alresult = objFinalLoadingSummaryDAO.getUtilizedTeus(voyage, polName, polSequence, podName, slotAc, stack);

		} catch (Exception e) {

		}
		return alresult;
	}

	@Override
	public FinalLoadingSummaryAuditBean getRowAuditTrail(String loadingId) throws CustomException {
		return objFinalLoadingSummaryDAO.getRowAuditTrail(loadingId);
	}
}