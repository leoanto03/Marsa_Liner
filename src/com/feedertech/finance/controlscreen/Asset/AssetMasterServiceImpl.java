package com.feedertech.finance.controlscreen.Asset;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.master.user.UserDetail;

@Service
public class AssetMasterServiceImpl implements AssetMasterService {

	@Autowired
	AssetMasterDAO objAssetMasterDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	

	@Override
	public List<AssetMasterBean> getAssetCategory() {
		return objAssetMasterDAO.getAssetCategory();
	}

	@Override
	public String getAssetNo() {
		return objAssetMasterDAO.getAssetNo();
	}

	@Override
	public boolean saveAsset(AssetMasterBean objAssetMasterBean) {
		return objAssetMasterDAO.saveAsset(objAssetMasterBean);
	}

	@Override
	public boolean UpdateAsset(AssetMasterBean objAssetMasterBean) {
		return objAssetMasterDAO.UpdateAsset(objAssetMasterBean);
	}

	@Override
	public AssetMasterBean editAsset(String assetno) {
		return objAssetMasterDAO.editAsset(assetno);
	}

	@Override
	public List<AssetMasterBean> getAssetMasterList() {
		return objAssetMasterDAO.getAssetMasterList();
	}

	@Override
	public List<AssetMasterBean> getAssetNoList() {
		return objAssetMasterDAO.getAssetNoList();
	}

	@Override
	public List<AssetMasterBean> getAssetNameList() throws Exception {
		return objAssetMasterDAO.getAssetNameList();
	}

	@Override
	public List<AssetMasterBean> getSupplierList() throws Exception {
		return objAssetMasterDAO.getSupplierList();
	}

	@Override
	public List<AssetMasterBean> getPurchaseFromList() throws Exception {
		return objAssetMasterDAO.getPurchaseFromList();
	}

	@Override
	public List<AssetMasterBean> getPurchaseToList() throws Exception {
		return objAssetMasterDAO.getPurchaseToList();
	}

	@Override
	public List<AssetMasterBean> getCompanyList() throws Exception {
		return objAssetMasterDAO.getCompanyList();
	}

	@Override
	public List<AssetMasterBean> searchAssetDtl(AssetMasterBean assetMasterBean) throws Exception {
		return objAssetMasterDAO.searchAssetDtl(assetMasterBean);
	}

	@Override
	public boolean exportExcel(String sFilePath, AssetMasterBean trialBalanceBean) throws Exception {

		List<AssetMasterBean> lTrialBalanceList = objAssetMasterDAO.searchAssetDtl(trialBalanceBean);
		String Formcode = "F3403";
		String Exporttype=".xls";
		String ExportName="AssetReport";
		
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
			my_style.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.LIGHT_ORANGE.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style3.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			my_style3.setFillPattern(my_style.SOLID_FOREGROUND);
			HSSFFont bldFont = workbook.createFont();
			bldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style3.setFont(bldFont);

			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			HSSFFont boldFont = workbook.createFont();
			boldFont.setUnderline(HSSFFont.U_SINGLE);
			boldFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			my_style4.setFont(boldFont);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Asset Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style3,my_style2);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3, my_style4);

			for (int i = 0; i < 8; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	/*
	 * public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle
	 * my_style) { Row row = excelSheet.createRow((short) 2);
	 * excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 1, 14)); Cell cell
	 * = row.createCell((short) 1);
	 * cell.setCellValue("DETAILS OF FIXED ASSETS");
	 * cell.setCellStyle(my_style); }
	 */

	@SuppressWarnings("deprecation")
	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style3,HSSFCellStyle my_style2) throws ParseException {

		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		String strDate = sdf.format(date);
		System.out.println("formatted date in mm/dd/yy : " + strDate);

		/*
		 * sdf = new SimpleDateFormat("dd/MM/yyyy"); strDate = sdf.format(date);
		 * System.out.println("formatted date in dd/MM/yyyy : " + strDate);
		 */

		Row row = excelSheet.createRow((short) 1);
		excelSheet.addMergedRegion(new CellRangeAddress(1, 2, 1, 15));
		Cell cell = row.createCell(1);
		cell.setCellValue("DETAILS OF FIXED ASSETS" + " " + strDate);
		cell.setCellStyle(my_style3);
		
		
		Row row1 = excelSheet.createRow((short) 4);
		excelSheet.addMergedRegion(new CellRangeAddress(1, 2, 1, 15));
		Cell cell1 = row1.createCell(5);
		cell1.setCellValue("WDV Calculation Date" + " " + strDate);
		cell1.setCellStyle(my_style2);
		
		
		
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 6);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SL. No.");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("DATE OF PURCHASE");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("DEPRN START DATE");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("DEPRN END DATE");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("PARTICULARS");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("PURCHASE FROM");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("INV NO");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("UNIT OF COST");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("UNITS");

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("TOTAL COST");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("WDV DATE");

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("DEPRN %");

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("# OF DAYS");

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("DEPRECIATION");

			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("WDV");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@SuppressWarnings("deprecation")
	public void setExcelRows(HSSFSheet excelSheet, List<AssetMasterBean> lTrialBalanceList, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,
			HSSFCellStyle my_style4) {

		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		String strDate = sdf.format(date);
		System.out.println("formatted date in mm/dd/yy : " + strDate);

		int recordd = 8, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0;
		double TotalAmount = 0.00;
		double UnitAmount = 0.00;
		try {
			String CName = "";

			int icount = 0, rcount = 0;
			int rw = 7;
			int rcd = 7;

			DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter.parse(formatter.format(date));

			double amt;
			double qty = 0;
			double UnitCost = 0.00;
			double TotalCost = 0.00;
			double TotalAmnt = 0.00;
			double UnitAmnt = 0.00;
			double lastamt = 0.00;
			double lastamnt = 0.00;
			double lastamount = 0.00;
			double deprctn = 0.00;
			double depreciatn = 0.00;
			double depreciation = 0.00;
			double wda = 0.00;
			double WDV = 0.00;
			double WDAmount = 0.00;
			double duplicateTotalAmnt =0.00;
			double duplicateDeprctn =0.00;
			double duplicateWda =0.00;
			double lastDeprctn=0.00;
			double lastdeprn =0.00;
			double lastwda=0.00;
			double lastWrk =0.00;

			for (AssetMasterBean objTrialBalanceBean : lTrialBalanceList) {

				if (CName.equalsIgnoreCase("") || CName.equalsIgnoreCase(objTrialBalanceBean.getCategoryName()) || rcount == 1) {
					amt = objTrialBalanceBean.getAmount();
					qty = objTrialBalanceBean.getQuantity();

					UnitCost = amt / qty;
					TotalCost = amt * qty;

					UnitAmnt = UnitCost + UnitAmount;
					UnitAmount = UnitAmnt;

					TotalAmnt = TotalCost + TotalAmount;
					TotalAmount = TotalAmnt;

					String sDate1 = objTrialBalanceBean.getPurchaseDate();
					Date date21 = new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
					System.out.println(sDate1 + "\t" + date1);

					long difference = date.getTime() - date21.getTime();
					float daysBetween = (difference / (1000 * 60 * 60 * 24));

					double totandper = TotalCost * 20;
					double totper = totandper / 100;
					double yeartot = totper / 365;

					depreciation = yeartot * daysBetween;
					WDV = TotalCost - depreciation;

					deprctn = depreciation + depreciatn;
					depreciatn = deprctn;

					wda = WDV + WDAmount;
					WDAmount = wda;

				}

				

				if (!CName.equalsIgnoreCase(objTrialBalanceBean.getCategoryName())) {

					
					
					if (!CName.equalsIgnoreCase("")) {
						
						
						
						Row row = excelSheet.createRow((short) rcd);
						row.setHeight((short) 350);

						Cell cell1 = row.createCell(1);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue("");

						Cell cell2 = row.createCell(2);
						cell2.setCellStyle(my_style3);
						cell2.setCellValue("");

						Cell cell3 = row.createCell(3);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue("");

						Cell cell4 = row.createCell(4);
						cell4.setCellStyle(my_style3);
						cell4.setCellValue("");

						Cell cell5 = row.createCell(5);
						cell5.setCellStyle(my_style3);
						cell5.setCellValue("TOTAL - " + " " + CName);

						Cell cell6 = row.createCell(6);
						cell6.setCellStyle(my_style3);
						cell6.setCellValue("");

						Cell cell7 = row.createCell(7);
						cell7.setCellStyle(my_style3);
						cell7.setCellValue("");

						Cell cell8 = row.createCell(8);
						cell8.setCellStyle(my_style3);
						cell8.setCellValue(UnitAmnt);

						Cell cell9 = row.createCell(9);
						cell9.setCellStyle(my_style3);
						cell9.setCellValue("");

						Cell cell10 = row.createCell(10);
						cell10.setCellStyle(my_style3);
						cell10.setCellValue(TotalAmnt);

						Cell cell11 = row.createCell(11);
						cell11.setCellStyle(my_style3);
						cell11.setCellValue("");

						Cell cell12 = row.createCell(12);
						cell12.setCellStyle(my_style3);
						cell12.setCellValue("");

						Cell cell13 = row.createCell(13);
						cell13.setCellStyle(my_style3);
						cell13.setCellValue("");

						Cell cell14 = row.createCell(14);
						cell14.setCellStyle(my_style3);
						cell14.setCellValue(deprctn);

						Cell cell15 = row.createCell(15);
						cell15.setCellStyle(my_style3);
						cell15.setCellValue(wda);

						rw++;

						rcd += 2;

						
						 duplicateTotalAmnt = TotalAmnt;
						 duplicateDeprctn = deprctn;
						 duplicateWda= wda;
						 
						UnitAmnt = 0.00;
						TotalAmnt = 0.00;
						TotalAmount = 0.00;
						UnitAmount = 0.00;
						deprctn = 0.00;
						depreciatn = 0.00;
						rcount = 1;
						WDAmount = 0.00;
						wda = 0.00;
						
						lastamnt = duplicateTotalAmnt + lastamt;

						lastamt = lastamnt;
						
						lastDeprctn =  duplicateDeprctn + lastdeprn;
						
						lastdeprn = lastDeprctn;
						
						
						 lastwda= duplicateWda + lastWrk;
						 lastWrk =lastwda;

					}
					
					

					// System.out.println(rcd +
					// objTrialBalanceBean.getCategoryName());
					Row row1 = excelSheet.createRow((short) rcd);
					row1.setHeight((short) 350);

					// System.out.println(CName);
					checkNullValue(CName);
					if (CName != "") {
						amt = objTrialBalanceBean.getAmount();
						qty = objTrialBalanceBean.getQuantity();

						UnitCost = amt / qty;
						TotalCost = amt * qty;

						UnitAmnt = UnitCost + UnitAmount;
						UnitAmount = UnitAmnt;

						TotalAmnt = TotalCost + TotalAmount;
						TotalAmount = TotalAmnt;

						String sDate1 = objTrialBalanceBean.getPurchaseDate();
						Date date21 = new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
						System.out.println(sDate1 + "\t" + date1);

						long difference = date.getTime() - date21.getTime();
						float daysBetween = (difference / (1000 * 60 * 60 * 24));

						double totandper = TotalCost * 20;
						double totper = totandper / 100;
						double yeartot = totper / 365;

						depreciation = yeartot * daysBetween;
						WDV = TotalCost - depreciation;

						deprctn = depreciation + depreciatn;
						depreciatn = deprctn;

						wda = WDV + WDAmount;
						WDAmount = wda;

					}
					Cell cell = row1.createCell((short) 5);
					cell.setCellValue(objTrialBalanceBean.getCategoryName());
					cell.setCellStyle(my_style4);
					// rcount = 0;

					rcd = rcd + 1;

					String sDate1 = objTrialBalanceBean.getPurchaseDate();
					Date date21 = new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
					System.out.println(sDate1 + "\t" + date1);

					long difference = date.getTime() - date21.getTime();
					float daysBetween = (difference / (1000 * 60 * 60 * 24));

					double totandper = TotalCost * 20;
					double totper = totandper / 100;
					double yeartot = totper / 365;
					depreciation = yeartot * daysBetween;
					WDV = TotalCost - depreciation;

					// System.out.println(rcd +
					// objTrialBalanceBean.getCategoryName());
					Row row = excelSheet.createRow((short) rcd);
					row.setHeight((short) 350);

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(objTrialBalanceBean.getSlNo()));

					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(checkNullValue(objTrialBalanceBean.getPurchaseDate()));

					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(checkNullValue(objTrialBalanceBean.getDepStartDate()));

					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(checkNullValue(objTrialBalanceBean.getDepEndDate()));

					Cell cell5 = row.createCell(5);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(checkNullValue(objTrialBalanceBean.getAssetName()));

					Cell cell6 = row.createCell(6);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(checkNullValue(objTrialBalanceBean.getSupplierName()));

					Cell cell7 = row.createCell(7);
					cell7.setCellStyle(my_style2);
					cell7.setCellValue(checkNullValue(objTrialBalanceBean.getPartyInvoiceNo()));

					Cell cell8 = row.createCell(8);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue((UnitCost));

					Cell cell9 = row.createCell(9);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue((qty));

					Cell cell10 = row.createCell(10);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue((TotalCost));

					Cell cell11 = row.createCell(11);
					cell11.setCellStyle(my_style2);
					cell11.setCellValue((strDate));

					Cell cell12 = row.createCell(12);
					cell12.setCellStyle(my_style2);
					cell12.setCellValue((objTrialBalanceBean.getDepern()));

					Cell cell13 = row.createCell(13);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(daysBetween);

					Cell cell14 = row.createCell(14);
					cell14.setCellStyle(my_style2);
					cell14.setCellValue(depreciation);

					Cell cell15 = row.createCell(15);
					cell15.setCellStyle(my_style2);
					cell15.setCellValue(WDV);

					rcd++;

				}

				else {

					String sDate1 = objTrialBalanceBean.getPurchaseDate();
					Date date21 = new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
					System.out.println(sDate1 + "\t" + date1);

					long difference = date.getTime() - date21.getTime();
					float daysBetween = (difference / (1000 * 60 * 60 * 24));

					double totandper = TotalCost * 20;
					double totper = totandper / 100;
					double yeartot = totper / 365;
					depreciation = yeartot * daysBetween;
					WDV = TotalCost - depreciation;

					/*
					 * int rcrdd = 0 ; if(icount>0){
					 * 
					 * rcrdd = rw + icount + 2; }else{ rcrdd = rw + icount + 1;
					 * }
					 */

					// System.out.println(rcd +
					// objTrialBalanceBean.getCategoryName());
					// int record = 7 + rcount;
					Row row = excelSheet.createRow((short) rcd++);
					row.setHeight((short) 350);
					for (int i = 0; i < 7; i++) {
						excelSheet.autoSizeColumn(i);
					}

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(objTrialBalanceBean.getSlNo()));

					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(checkNullValue(objTrialBalanceBean.getPurchaseDate()));

					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(checkNullValue(objTrialBalanceBean.getDepStartDate()));

					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(checkNullValue(objTrialBalanceBean.getDepEndDate()));

					Cell cell5 = row.createCell(5);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(checkNullValue(objTrialBalanceBean.getAssetName()));

					Cell cell6 = row.createCell(6);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(checkNullValue(objTrialBalanceBean.getSupplierName()));

					Cell cell7 = row.createCell(7);
					cell7.setCellStyle(my_style2);
					cell7.setCellValue(checkNullValue(objTrialBalanceBean.getPartyInvoiceNo()));

					Cell cell8 = row.createCell(8);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue((UnitCost));

					Cell cell9 = row.createCell(9);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue((qty));

					Cell cell10 = row.createCell(10);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue((TotalCost));

					Cell cell11 = row.createCell(11);
					cell11.setCellStyle(my_style2);
					cell11.setCellValue((strDate));

					Cell cell12 = row.createCell(12);
					cell12.setCellStyle(my_style2);
					cell12.setCellValue((objTrialBalanceBean.getDepern()));

					Cell cell13 = row.createCell(13);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(daysBetween);

					Cell cell14 = row.createCell(14);
					cell14.setCellStyle(my_style2);
					cell14.setCellValue(depreciation);

					Cell cell15 = row.createCell(15);
					cell15.setCellStyle(my_style2);
					cell15.setCellValue(WDV);
				}
				icount++;
				rcount++;
				if (rcount == 0) {
					CName = "";
				} else {
					CName = objTrialBalanceBean.getCategoryName();
				}

				double AllTotalAmount = lastamnt;
				double Alldeprn = lastDeprctn;
				double AllWda = lastwda;
			
				if (icount == lTrialBalanceList.size()) {

					String sDate1 = objTrialBalanceBean.getPurchaseDate();
					Date date21 = new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
					System.out.println(sDate1 + "\t" + date1);

					Row row = excelSheet.createRow((short) rcd);
					row.setHeight((short) 350);

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue("");

					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(my_style3);
					cell2.setCellValue("");

					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style3);
					cell3.setCellValue("");

					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_style3);
					cell4.setCellValue("");

					Cell cell5 = row.createCell(5);
					cell5.setCellStyle(my_style3);
					cell5.setCellValue("TOTAL - " + " " + CName);

					Cell cell6 = row.createCell(6);
					cell6.setCellStyle(my_style3);
					cell6.setCellValue("");

					Cell cell7 = row.createCell(7);
					cell7.setCellStyle(my_style3);
					cell7.setCellValue("");

					Cell cell8 = row.createCell(8);
					cell8.setCellStyle(my_style3);
					cell8.setCellValue(UnitAmnt);

					Cell cell9 = row.createCell(9);
					cell9.setCellStyle(my_style3);
					cell9.setCellValue("");

					Cell cell10 = row.createCell(10);
					cell10.setCellStyle(my_style3);
					cell10.setCellValue(TotalAmnt);

					Cell celll = row.createCell(11);
					celll.setCellStyle(my_style3);
					celll.setCellValue((""));

					Cell celll12 = row.createCell(12);
					celll12.setCellStyle(my_style3);
					celll12.setCellValue("");

					Cell celll13 = row.createCell(13);
					celll13.setCellStyle(my_style3);
					celll13.setCellValue("");

					Cell celll14 = row.createCell(14);
					celll14.setCellStyle(my_style3);
					celll14.setCellValue(deprctn);

					Cell celll15 = row.createCell(15);
					celll15.setCellStyle(my_style3);
					celll15.setCellValue(wda);

					lastamount = AllTotalAmount + TotalAmnt;

					lastamt = lastamount;

					
					double lastDepreciation =Alldeprn + deprctn;
					double lastAllWda =  AllWda + wda;
					
					
					rw++;

					rcd += 2;

					int TotalRow = rcd + 2;
					Row row2 = excelSheet.createRow((short) TotalRow);
					row2.setHeight((short) 350);

					Cell cell11 = row2.createCell(1);
					cell11.setCellStyle(my_style3);
					cell11.setCellValue("");

					Cell cell12 = row2.createCell(2);
					cell12.setCellStyle(my_style3);
					cell12.setCellValue("");

					Cell cell13 = row2.createCell(3);
					cell13.setCellStyle(my_style3);
					cell13.setCellValue("");

					Cell cell14 = row2.createCell(4);
					cell14.setCellStyle(my_style3);
					cell14.setCellValue("");

					Cell cell15 = row2.createCell(5);
					cell15.setCellValue("TOTAL COST");
					cell15.setCellStyle(my_style3);

					Cell cell16 = row2.createCell(6);
					cell16.setCellStyle(my_style3);

					Cell cell17 = row2.createCell(7);
					cell17.setCellStyle(my_style3);
					cell17.setCellValue("");

					Cell cell18 = row2.createCell(8);
					cell18.setCellStyle(my_style3);
					cell18.setCellValue(strDate);

					Cell cell19 = row2.createCell(9);
					cell19.setCellStyle(my_style3);
					cell19.setCellValue("");

					Cell cell20 = row2.createCell(10);
					cell20.setCellValue(lastamount);
					cell20.setCellStyle(my_style3);
					
					Cell celll16 = row2.createCell(11);
					celll16.setCellStyle(my_style3);
					celll16.setCellValue("");
					
					Cell celll17 = row2.createCell(12);
					celll17.setCellStyle(my_style3);
					celll17.setCellValue("");

					Cell celll18 = row2.createCell(13);
					celll18.setCellStyle(my_style3);
					celll18.setCellValue("");

					Cell celll19 = row2.createCell(14);
					celll19.setCellStyle(my_style3);
					celll19.setCellValue(lastDepreciation);

					Cell celll20 = row2.createCell(15);
					celll20.setCellValue(lastAllWda);
					celll20.setCellStyle(my_style3);
					
					

					int LastRow = TotalRow + 3;
					Row row3 = excelSheet.createRow((short) LastRow);
					row3.setHeight((short) 350);

					excelSheet.addMergedRegion(new CellRangeAddress(LastRow, LastRow, 10, 15));
					Cell cell = row3.createCell(10);
					cell.setCellValue("TOTAL COST AND ACCUMULATED DEPRECIATION DETAILS");
					cell.setCellStyle(my_style3);

					int LastRowDet = LastRow + 2;
					Row row4 = excelSheet.createRow((short) LastRowDet);
					row4.setHeight((short) 350);

					Cell cell21 = row4.createCell(10);
					cell21.setCellValue("Total Cost");
					cell21.setCellStyle(my_style3);

					Cell cell22 = row4.createCell(11);
					cell22.setCellValue("");
					cell22.setCellStyle(my_style3);

					Cell cell23 = row4.createCell(12);
					cell23.setCellValue("");
					cell23.setCellStyle(my_style3);

					Cell cell24 = row4.createCell(13);
					cell24.setCellValue("");
					cell24.setCellStyle(my_style3);

					Cell cell25 = row4.createCell(14);
					cell25.setCellValue("Depreciation"+""+strDate);
					cell25.setCellStyle(my_style3);

					Cell cell26 = row4.createCell(15);
					cell26.setCellValue("WDV");
					cell26.setCellStyle(my_style3);

					int LastRowDetail = LastRowDet + 1;
					Row row5 = excelSheet.createRow((short) LastRowDetail);
					row5.setHeight((short) 350);

					Cell cell27 = row5.createCell(10);
					cell27.setCellValue(lastamount);
					cell27.setCellStyle(my_style2);

					Cell cell28 = row5.createCell(11);
					cell28.setCellValue("");
					cell28.setCellStyle(my_style2);

					Cell cell29 = row5.createCell(12);
					cell29.setCellValue("");
					cell29.setCellStyle(my_style2);

					Cell cell30 = row5.createCell(13);
					cell30.setCellValue("");
					cell30.setCellStyle(my_style2);

					Cell cell31 = row5.createCell(14);
					cell31.setCellValue(lastDepreciation);
					cell31.setCellStyle(my_style2);

					Cell cell32 = row5.createCell(15);
					cell32.setCellValue(lastAllWda);
					cell32.setCellStyle(my_style2);

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/AssetReport.xls";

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
			url = path + "/AssetReport.xls";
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

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

}
