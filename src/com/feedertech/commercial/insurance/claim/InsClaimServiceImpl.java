package com.feedertech.commercial.insurance.claim;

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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Service
public class InsClaimServiceImpl implements InsClaimService {

	@Autowired
	InsClaimDao insClaimDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<InsClaimBean> getInsClaimList(String finYear) {
		return insClaimDao.getInsClaimList(finYear);
	}

	@Override
	public InsClaimBean getInsClaim(Long insClaimRefId) {
		return insClaimDao.getInsClaim(insClaimRefId);
	}

	@Override
	public boolean insertInsClaim(InsClaimBean insClaimBean) {
		// TODO Auto-generated method stub
		return insClaimDao.insertInsClaim(insClaimBean);
	}

	@Override
	public boolean updateInsClaim(InsClaimBean insClaimBean) {
		// TODO Auto-generated method stub
		return insClaimDao.updateInsClaim(insClaimBean);
	}

	@Override
	public boolean deleteInsClaim(Long insClaimRefId) {
		return insClaimDao.deleteInsClaim(insClaimRefId);
	}

	@Override
	public List<SelectivityBean> getStatusCodes() {
		// TODO Auto-generated method stub
		return insClaimDao.getStatusCodes();
	}

	@Override
	public InsClaimResultBean getInsListForReport(InsClaimBean claimBean) {
		return insClaimDao.getInsListForReport(claimBean);
	}

	@Override
	public void exportExcel(InsClaimResultBean insClaimResultBean, String filePath) {
		
		
		String Formcode = "F0349";
		String Exporttype=".xls";
		String ExportName="insuranceClaimReport";
		
		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setFillForegroundColor(HSSFColor.DARK_BLUE.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.WHITE.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style3.setAlignment(my_style3.ALIGN_CENTER);
		my_style3.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style3.setFillPattern(my_style3.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 350);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.RED.index);
		font3.setFontHeightInPoints((short) 12);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		my_style3.setFont(font3);
		// Create a blank sheet

		// set header
		if (insClaimResultBean.getInsClaimList() != null && insClaimResultBean.getInsClaimList().size() > 0) {
			HSSFSheet HMExcelSheet = workbook.createSheet("Insurance Claim");
			setExcelHeader(HMExcelSheet, style);

			setExcelRows(HMExcelSheet, insClaimResultBean, my_style2, my_style3);

			setExcelMainHeader(HMExcelSheet, my_style, "Claims For The Year", 9);

			for (int i = 0; i < 20; i++) {
				HMExcelSheet.autoSizeColumn(i);
			}
		}

		System.out.println("No of Sheets" + workbook.getNumberOfSheets());
		if (workbook.getNumberOfSheets() == 0) {
			HSSFSheet excelSheet = workbook.createSheet("Insurance");
			setExcelMainHeader(excelSheet, my_style3, "No Record Found", 20);
		}
		writeExcel(workbook, filePath);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, String title, int columnCount) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				2, // last row (0-based)
				0, // first column (0-based)
				columnCount // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(title);
		cell.setCellStyle(my_style);
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/insuranceClaimReport.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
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

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Club");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Reference Number");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Vessel");

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Incident Date");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Claim/Description");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Total Loss");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Reimbursement");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Marsa Loss");

			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Status");

			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Remarks");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, InsClaimResultBean insClaimResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		int rowCount = 4;
		try {

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			List<InsClaimBean> insuranceClaimList = insClaimResultBean.getInsClaimList();
			for (InsClaimBean objDtlList : insuranceClaimList) {

				Row row1 = excelSheet.createRow((short) rowCount);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getClubName());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getInsClaimRefNo());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getClaimVessel());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getIncidentDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getClaimsDesc());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getTotalLoss());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getClubReimbursement());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getSimatechLoss());

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getStatusName());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objDtlList.getRemarks());

				rowCount++;
			}
			setExcelFodder(excelSheet, my_style2, my_style3, rowCount, insClaimResultBean);
			// setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelFodder(HSSFSheet excelSheet, HSSFCellStyle my_style1, HSSFCellStyle my_style, int lastRowNo,
			InsClaimResultBean claimResultBean) {
		lastRowNo += 1;
		Row row = excelSheet.createRow((short) lastRowNo);
		InsClaimBean claimCountBean = claimResultBean.getInsClaimCount();

		excelSheet.addMergedRegion(new CellRangeAddress(lastRowNo, // first row
				// (0-based)
				lastRowNo + 1, // last row (0-based)
				1, // first column (0-based)
				2 // last column (0-based)
				));
		Cell cell = row.createCell((short) 1);
		cell.setCellValue("Claims Summary");
		cell.setCellStyle(my_style);

		row = excelSheet.createRow((short) lastRowNo + 2);
		cell = row.createCell((short) 1);
		cell.setCellValue("Total Claims");
		cell.setCellStyle(my_style1);
		cell = row.createCell((short) 2);
		cell.setCellValue(claimCountBean.getTotalCount());
		cell.setCellStyle(my_style1);

		row = excelSheet.createRow((short) lastRowNo + 3);
		cell = row.createCell((short) 1);
		cell.setCellValue("Claims settled");
		cell.setCellStyle(my_style1);
		cell = row.createCell((short) 2);
		cell.setCellValue(claimCountBean.getCountSL());
		cell.setCellStyle(my_style1);

		row = excelSheet.createRow((short) lastRowNo + 4);
		cell = row.createCell((short) 1);
		cell.setCellValue("Claims under negotiation");
		cell.setCellStyle(my_style1);
		cell = row.createCell((short) 2);
		cell.setCellValue(claimCountBean.getCountUN());
		cell.setCellStyle(my_style1);

		row = excelSheet.createRow((short) lastRowNo + 5);
		cell = row.createCell((short) 1);
		cell.setCellValue("Claims amount rcvd but negotiating with club");
		cell.setCellStyle(my_style1);
		cell = row.createCell((short) 2);
		cell.setCellValue(claimCountBean.getCountARN());
		cell.setCellStyle(my_style1);

		row = excelSheet.createRow((short) lastRowNo + 6);
		cell = row.createCell((short) 1);
		cell.setCellValue("Claims amount not rcvd & holding with club");
		cell.setCellStyle(my_style1);
		cell = row.createCell((short) 2);
		cell.setCellValue(claimCountBean.getCountANRH());
		cell.setCellStyle(my_style1);

	}

	@Override
	public List<InsClaimReportBean> viewClaimReport(InsClaimReportBean objInsClaimReportBean) {
		return insClaimDao.viewClaimReport(objInsClaimReportBean);
	}

	@Override
	public boolean addClaimVessel(String claimVessel) {
		return insClaimDao.addClaimVessel(claimVessel);
	}

}
