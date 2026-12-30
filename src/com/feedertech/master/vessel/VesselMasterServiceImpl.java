package com.feedertech.master.vessel;

import java.io.FileOutputStream;
import java.io.IOException;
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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Service
public class VesselMasterServiceImpl implements VesselMasterService {

	@Autowired
	VesselMasterDAO objVesselMasterDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public boolean addVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws Exception {
		return objVesselMasterDAO.addVesselMaster(objVesselMasterBean, userId);
	}

	@Override
	public List<VesselMasterBean> getVesselMasterList(int limit, int offset, String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objVesselMasterDAO.getVesselMasterList(limit, offset, formCode, userDetails.getUserId());
	}

	@Override
	public List<SelectivityBean> getOwner() throws Exception {
		return objVesselMasterDAO.getOwner();
	}

	@Override
	public VesselMasterBean editVesselMaster(String vesselCode) throws Exception {
		return objVesselMasterDAO.editVesselMaster(vesselCode);
	}

	@Override
	public VesselMasterBean editVesselMasterDraft(String vesAppId) throws Exception {
		return objVesselMasterDAO.editVesselMasterDraft(vesAppId);
	}

	@Override
	public VesselMasterResultBean updateVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws Exception {
		return objVesselMasterDAO.updateVesselMaster(objVesselMasterBean, userId);
	}

	@Override
	public VesselMasterResultBean deleteVesselMaster(String vesselCode, int vesAppId) throws Exception {
		return objVesselMasterDAO.deleteVesselMaster(vesselCode, vesAppId);
	}

	@Override
	public List getVessel() throws Exception {
		return objVesselMasterDAO.getVessel();
	}

	@Override
	public void excellexport(VesselMasterResultBean objWholeData, String filepath, String fileNme) {
		
		
		String Formcode = "F0046";
		String Exporttype=".xlsx";
		String ExportName="VesselMaster";

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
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
			XSSFSheet excelsheet = workbook.createSheet("VesselMaster");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "VesselMaster";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, VesselMasterResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<VesselMasterBean> lvesselBean = objWholeData.getlVesselMasterBeanExcel();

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

			XSSFCellStyle merge_style = workbook.createCellStyle();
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

			for (int i = 0; i < lvesselBean.size(); i++) {

				VesselMasterBean objbean = lvesselBean.get(i);
				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);

				cell.setCellValue(objbean.getVesselCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);

				cell.setCellValue(objbean.getVesselName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				String isFlage = objbean.getIsFlag();

				if (isFlage.equals("S")) {

					cell.setCellValue("Owned - MARSALINER");
				} else if (isFlage.equals("O")) {
					cell.setCellValue("Owned - Chartered out");
				} else if (isFlage.equals("C")) {
					cell.setCellValue("Chartered - MARSALINER");
				} else if (isFlage.equals("J")) {
					cell.setCellValue("Chartered - JV");
				} else if (isFlage.equals("T")) {
					cell.setCellValue("Third Party");
				}
//				System.out.println("objbean.getIsFlag()++++++++++++++++++++++++++++++=" + objbean.getIsFlag());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);

				cell.setCellValue(objbean.getFromDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getToDate());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getImoNumber());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getYearPlace());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getGrossReg());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);

				if (objbean.getNoOfCrew() != null) {
					cell.setCellValue(objbean.getNoOfCrew());
				} else {
					cell.setCellValue("0");
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFuelOilType());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (objbean.getGasOilCapacity() != null) {
					cell.setCellValue(objbean.getGasOilCapacity());
				} else {
					cell.setCellValue("0");
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
//				System.out.println("objbean.getVesselCapacity()+++++++++++" + objbean.getVesselCapacity());
				cell.setCellValue(objbean.getVesselCapacity());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (objbean.getCraneCapacity() != null) {
					cell.setCellValue(objbean.getCraneCapacity());
				} else {
					cell.setCellValue("0");

				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
//				Long refPoint= objbean.getNoRefPoints();
				if (objbean.getNoRefPoints()== null) {
					cell.setCellValue(objbean.getNoRefPoints());
				} else {
					cell.setCellValue("0");
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getIsActive());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getDwt());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getRegistry());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getNominalTeus());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getSatcNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPerAuxConsSea());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFlagOfficialNumber());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getLoaLBP());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getNetRegdTonnage());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (objbean.getNoRefPoints() != null) {
					cell.setCellValue(objbean.getFreshWaterCapacity());
				} else {
					cell.setCellValue("0");
				}

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPortFoConsumSpeed());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPortGasOilConsumDay());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getSteamFoConsum());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getSteamGasOilConsumDay());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getGear());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getClassCode());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFomeCons12Kts());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFomeCons13Kts());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFomeCons15Kts());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFomeCons16Kts());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getFomeCons17Kts());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getDeck());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getOwner());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getCallSign());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getBeam());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getSummerDwtDraft());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getSummerDraft());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (objbean.getFoCapacity() != null) {
					cell.setCellValue(objbean.getFoCapacity());
				} else {
					cell.setCellValue("0");
				}
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getGasOilType());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getVesselSpeed());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getHighCubeLoad());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (objbean.getFoCapacity() != null) {
					cell.setCellValue(objbean.getSwlOfCranes());
				} else {
					cell.setCellValue("0");
				}
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				if (objbean.getFoCapacity() != null) {
					cell.setCellValue(objbean.getNoOfCranes());
				} else {
					cell.setCellValue("0");
				}
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPortConsWithCranes());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPortConsWithoutCranes());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPerReeferConsSea());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getPerReeferConsPort());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getMobNo());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getEmpName());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getModifiedDate());
				cell.setCellStyle(my_style2);
				cell.setCellValue(objbean.getComCategory());
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 40));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("VesselMaster");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type Of Operation");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("From Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("To Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMO Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Year/Place");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Gross Registered Tonnage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("No Of Crew ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fuel Oil Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Gas Oil Capacity(MT) ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Capacity@14 Tons(Teus)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Crane Capacity");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("No of Refer Points");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Active");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DWT");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Registry");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Nominal Teus");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SATC NO");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Per Aux Cons @ Sea");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Flag / Official Number");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOA / LBP (M)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Net Registered Tonnage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fresh Water Capacity (MT)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("In port F.O Consum(MT) / Speed(KT)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("In port Gas Oil Consumption Per Day");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Steaming F.O Consum (MT) / Speed(KT)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Steaming Gas Oil Consumption Per Day");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Geared/Non Geared");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Class");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FO ME Cons @ 12 kts");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FO ME Cons @ 13 kts");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FO ME Cons @ 15 kts");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FO ME Cons @ 16 kts");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FO ME Cons @ 17 kts");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);

			cell.setCellValue("Deck");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Owners");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Call Sign ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Beam (M)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Summer DWT");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Summer Draft");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("F.O Capacity (MT) ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Gas Oil Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Speed ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("High Cube Load ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SWL of Capacity");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("No Of Cranes");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Cons With Cranes");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Cons Without Cranes");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Per Reefer Cons @ Sea");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Per Reefer Cons @ Port");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mobile Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Modified By");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Modified Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commercial Category");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("VesselMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/VesselMaster.xlsx";
		}

//		System.out.println("file name");
//		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
//			System.out.println(fileName);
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
	public List<VesselMasterBean> getVesselMasterExcelList(int limit, int offset, String formCode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objVesselMasterDAO.getVesselMasterListExcel(limit, offset, formCode, userDetails.getUserId());
	}
	
	@Override
	public VesselMasterResultBean checkCodeName(VesselMasterBean objVesselMasterBean) throws Exception {
		return objVesselMasterDAO.checkCodeName(objVesselMasterBean);
	}
	
	@Override
	public VesselMasterResultBean checkTypeofOperation(VesselMasterBean objVesselMasterBean) throws Exception {
		return objVesselMasterDAO.checkTypeofOperation(objVesselMasterBean);
	}

	@Override
	public List<SelectivityBean> getTypeList(String vesselCode) throws Exception {
		return objVesselMasterDAO.getTypeList(vesselCode);
	}

	@Override
	public List<VesselMasterBean> getVesseldeplist() throws Exception {

		return objVesselMasterDAO.getVesseldeplist();
	}

	@Override
	public VesselMasterResultBean getTypeHistory(String vesselCode) {
		// TODO Auto-generated method stub
		return objVesselMasterDAO.getTypeHistory(vesselCode);
	}
	
	
	
}
