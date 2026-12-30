package com.feedertech.master.ITSupport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Random;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;


@Service
public class ITSupportServiceImpl implements ITSupportService {

	@Autowired
	ITSupportDAO ITSupportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public ITSupportResultBean getEmployeeMasterList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getEmployeeMasterList();
	}

	@Override
	public ITSupportResultBean getSupportTeamUsersList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSupportTeamUsersList();
	}
	
	@Override
	public ITSupportResultBean save(ITSupportBean ITSupportBean) throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.save(ITSupportBean);
	}
	
	@Override
	public ITSupportResultBean getSupportTeamListNMUSer() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSupportTeamListNMUSer();
	}

	@Override
	public ITSupportResultBean getSupportTeamList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSupportTeamList();
	}

	@Override
	public ITSupportResultBean getRegionHeadList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getRegionHeadList();
	}

	@Override
	public ITSupportResultBean getSupportList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSupportList();
	}

	@Override
	public ITSupportTicketSummaryBean getMyTicketSummary(String userId, boolean allTickets, int limit) throws Exception {
		return ITSupportDAO.getMyTicketSummary(userId, allTickets, limit);
	}


	@Override
	public ITSupportResultBean getSupportListBasedUser() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSupportListBasedUser();
	}

	@Override
	public boolean deleteSupport(Integer supportId) {
		return ITSupportDAO.deleteSupport(supportId);
	}

	@Override
	public ITSupportResultBean getEdit(Integer supportId) {
		// TODO Auto-generated method stub
		return ITSupportDAO.getEdit(supportId);
	}

	@Override
	public ITSupportResultBean update(ITSupportBean ITSupportBean) throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.update(ITSupportBean);
	}

	@Override
	public ITSupportResultBean getRaisedByList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getRaisedByList();
	}

	@Override
	public ITSupportResultBean WaitUserConfirmCountList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.WaitUserConfirmCountList();
	}

	@Override
	public ITSupportResultBean getModulesList(boolean editflag) throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getModulesList(editflag);
	}

	@Override
	public ITSupportResultBean getModuleHeads(String moduleHead) throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getModuleHeads(moduleHead);
	}

	@Override
	public ITSupportResultBean getSearchList(ITSupportBean ITSupportBean) throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSearchList(ITSupportBean);
	}

	@Override
	public ITSupportResultBean getSearchListBasedUser(ITSupportBean ITSupportBean) throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getSearchListBasedUser(ITSupportBean);
	}

	@Override
	public ITSupportResultBean getCompletedList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getCompletedList();
	}

	@Override
	public ITSupportResultBean getPendingList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getPendingList();
	}

	@Override
	public ITSupportResultBean getAssginedList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getAssginedList();
	}

	@Override
	public ITSupportResultBean getAgendaList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getAgendaList();
	}

	@Override
	public ITSupportResultBean getClosedList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getClosedList();
	}

	@Override
	public List<ITSupportBean> getsuperUserList(String userId) {
		// TODO Auto-generated method stub
		return ITSupportDAO.getsuperUserList(userId);
	}

	@Override
	public ITSupportResultBean getsuperUserListount(String userId) {
		// TODO Auto-generated method stub
		return ITSupportDAO.getsuperUserListount(userId);
	}

	@Override
	public ITSupportResultBean getsuperUserId(ITSupportBean iTSupportBean) {
		// TODO Auto-generated method stub
		return ITSupportDAO.getsuperUserId(iTSupportBean);
	}

	@Override
	public ITSupportResultBean uploadfileItSupport(MultipartFile file) {
		// TODO Auto-generated method stub
		return ITSupportDAO.uploadfileItSupport(file);
	}

	@Override
	public ITSupportResultBean getAssignedToList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getAssignedToList();
	}

	@Override
	public ITSupportResultBean getdiscription(Integer supportId) {
		// TODO Auto-generated method stub
		return ITSupportDAO.getdiscription(supportId);
	}

	@Override
	public ITSupportResultBean exportExcel(ITSupportBean iTSupportBean, String method) {
		ITSupportResultBean rBean = new ITSupportResultBean();
		String Formcode = "F3698";
		String Exporttype=".xlsx";
		String ExportName="ITSupport";
		
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isAdmin = userDetails.getUserId().equalsIgnoreCase("M001");

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			my_style.setFillBackgroundColor(IndexedColors.LIGHT_GREEN.getIndex());
			my_style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontName("Consolas");
			font.setFontHeightInPoints((short) 12);
			my_style.setFont(font);
			
			XSSFCellStyle my_style2IT = workbook.createCellStyle();
			my_style2IT.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2IT.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style2IT.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			
			Font fontsIT = workbook.createFont();
			fontsIT.setFontName("Consolas");
			fontsIT.setFontHeight((short) 150);
			fontsIT.setColor(HSSFColor.BLACK.index);
			fontsIT.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontsIT.setFontHeightInPoints((short) 11);
			my_style2IT.setFont(fontsIT);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			Font fonts = workbook.createFont();
			fonts.setFontName("Consolas");
			fonts.setFontHeight((short) 150);
			fonts.setColor(HSSFColor.BLACK.index);
			fonts.setFontHeightInPoints((short) 11);
			my_style2.setFont(fonts);
			
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			Font fonts3 = workbook.createFont();
			fonts3.setFontName("Consolas");
			fonts3.setFontHeight((short) 150);
			fonts3.setColor(HSSFColor.BLACK.index);
			fonts3.setFontHeightInPoints((short) 11);
			my_style3.setFont(fonts3);
			
			XSSFSheet excelSheet = workbook.createSheet("IT Support");

			setExcelMainHeader(excelSheet, my_style, iTSupportBean, isAdmin);
			setExcelHeader(excelSheet, my_style2IT, isAdmin);
		    rBean = setExcelRows(workbook, excelSheet,my_style2, iTSupportBean,method,my_style3, isAdmin);
			
			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			String filename = writeExcel(workbook);
			rBean.setFileName(filename);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	private ITSupportResultBean setExcelRows(XSSFWorkbook workbook, XSSFSheet sheet1, XSSFCellStyle my_style2,
			ITSupportBean iTSupportBean, String method, XSSFCellStyle my_style3, boolean isAdmin) {
		ITSupportResultBean rBean = new ITSupportResultBean();
		try {
			if(method.equalsIgnoreCase("Admin")) {
				rBean = ITSupportDAO.getSearchList(iTSupportBean);
			}else {
				rBean = ITSupportDAO.getSearchListBasedUser(iTSupportBean);
			}
			
			List<ITSupportBean> list = rBean.getSupportList();
			int rowIndx = 3;
			
			for (ITSupportBean rowdb : list) {
				int colIndx = 0;
				Row row = sheet1.createRow(rowIndx);
				Cell cell;

				cell = row.createCell((short) colIndx++); cell.setCellValue(rowdb.getTicketNumber()); cell.setCellStyle(my_style3);
				cell = row.createCell((short) colIndx++); cell.setCellValue(rowdb.getTurnaroundTime()); cell.setCellStyle(my_style3);
				cell = row.createCell((short) colIndx++); cell.setCellValue(rowdb.getRequestDate()); cell.setCellStyle(my_style3);
				
				// Admin ku mattum Time Taken values fill aagum
				if (isAdmin) {
					cell = row.createCell((short) colIndx++);
					cell.setCellValue(String.valueOf(rowdb.getTimeTakenDays() != null ? rowdb.getTimeTakenDays() : 0));
					cell.setCellStyle(my_style3);

					cell = row.createCell((short) colIndx++);
					cell.setCellValue(String.valueOf(rowdb.getTimeTakenHours() != null ? rowdb.getTimeTakenHours() : 0.0));
					cell.setCellStyle(my_style3);
				}
				
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getIssueType())); cell.setCellStyle(my_style3);
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getSubject())); cell.setCellStyle(my_style3);				
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getDescription())); cell.setCellStyle(my_style3);
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getRaisedBy())); cell.setCellStyle(my_style3);
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getAssignedTo())); cell.setCellStyle(my_style2);
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getStatus())); cell.setCellStyle(my_style2);
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getRemarks())); cell.setCellStyle(my_style3);
				cell = row.createCell((short) colIndx++); cell.setCellValue(cleanExcelString(rowdb.getModuleName())); cell.setCellStyle(my_style2);				

				rowIndx++;
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style2IT, boolean isAdmin) {
		try {
			int count = 0;
			Row row0 = excelSheet.createRow((short) 2);
			row0.setHeight((short) 700);
			my_style2IT.setWrapText(true);

			Cell cell;
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("TICKET NUMBER");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("TURN AROUND TIME");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("REQUEST DATE");
			
			if (isAdmin) {
				cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("TIME TAKEN (DAYS)");
				cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("TIME TAKEN (HOURS)");
			}
			
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("ISSUE TYPE");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("SUBJECT");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("DESCRIPTION");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("RAISED BY");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("ASSIGNED TO");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("STATUS");		
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("REMARKS");
			cell = row0.createCell(count++); cell.setCellStyle(my_style2IT); cell.setCellValue("MODULE");			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void setExcelMainHeader(XSSFSheet sheet1, XSSFCellStyle my_style, ITSupportBean iTSupportBean, boolean isAdmin) {
		Row row = sheet1.createRow(0);
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(my_style);
		cell.setCellValue("IT Support Tickets (MARSALINER)");
		
		int mergeCount = isAdmin ? 12 : 10;
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, mergeCount));
	}

	private String writeExcel(XSSFWorkbook workbook) {
		// TODO Auto-generated method stub 
		Random r = new Random();
		String number = String.valueOf(r.nextInt()).substring(1, 3);
		String filename = "ITSupport_"+number+".xlsx";
		String l_str_file_out = ConfigurationProps.exportFilesPath + "/ITSupport_"+number+".xlsx";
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
		return filename;
	}

	@Override
	public ITSupportResultBean getAdditionalCCMailList() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getAdditionalCCMailList();
	}
	
	@Override
	public ITSupportResultBean getissueTypeDetails() throws Exception {
		// TODO Auto-generated method stub
		return ITSupportDAO.getissueTypeDetails();
	}
	private String cleanExcelString(String input) {
		if (input == null) return "";
		String str = input.replaceAll("(?i)<br\\s*/?>", "\n");
		str = str.replaceAll("<[^>]*>", "");
		str = str.replaceAll("[^\\x09\\x0A\\x0D\\x20-\\uD7FF\\uE000-\\uFFFD\\u10000-\\u10FFFF]", "");
		return str.trim();
	}
}
