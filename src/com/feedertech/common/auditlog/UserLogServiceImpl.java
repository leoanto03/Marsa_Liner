package com.feedertech.common.auditlog;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserMasterBean;
import com.feedertech.master.user.UserMasterDAO;

@Service
public class UserLogServiceImpl implements UserLogService {

	@Autowired
	UserLogDAO userLogDAO;

	@Autowired
	UserMasterDAO userMasterDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override 
	public List<UserLog> getUserLogList(UserLog userLog) throws CustomException {
		List<UserLog> lUserLog = userLogDAO.getUserLogList(userLog);
		Map<String, String> formCodeNameMap = userMasterDAO.getFormCodeNameMap();
		Map<String, String> empIdNameMap = userMasterDAO.getEmpIdNameMap();
		/*for (UserLog userLogItem : lUserLog) {
			userLogItem.setEmployeeName(empIdNameMap.get(userLogItem.getEmployeeId()));
			userLogItem.setFormName(formCodeNameMap.get(userLogItem.getFormCode()));
		}*/
		return lUserLog;
	}

//	@Override
//	public List<UserLog> getFormCodeList() throws Exception {
//		UserLog obj=null;
//		List<UserLog> alformlist = userLogDAO.getFormCodeList();
//		List<UserLog> FormList=new ArrayList<UserLog>();
//		Map<String, String> formCodeNameMap = userMasterDAO.getFormCodeNameMap();
//		for (UserLog val : alformlist) {
//				if(formCodeNameMap.get(val) != null){
//					obj=new UserLog();
//					obj.setFormCode(val.get);
//					obj.setId(val);
//					obj.setText(formCodeNameMap.get(val));
//					FormList.add(obj);	
//				}
//			}
//		}
//		return FormList;
//	}
	
	@Override
	public List<UserMasterBean> getFormCodeList() throws Exception {
		return userLogDAO.getFormCodeList();
	}
	
	//User IP Log List
	
		@Override
		public List<UserLog> getUserIPLogList(UserLog userLog) throws CustomException {
			return userLogDAO.getUserIPLogList(userLog);
		}

	@Override
	public List<UserLog> getTableNameList() throws Exception {
		return userLogDAO.getTableNameList();
	}

	@Override
	public UserLog userLogForInsert(Object newObject, String primaryId, String createdBy) {
		return userLogDAO.userLogForInsert(newObject, primaryId, createdBy);
	}

	@Override
	public UserLog userLogForUpdate(Object oldObject, Object newObject, String primaryId, String createdBy) {
		return userLogDAO.userLogForUpdate(oldObject, newObject, primaryId, createdBy);
	}

	@Override
	public UserLog userLogForDelete(Object oldObject, String primaryId, String createdBy) {
		return userLogDAO.userLogForDelete(oldObject, primaryId, createdBy);
	}

	@Override
	public UserLogResultBean getDropdownList() throws CustomException {
		
		return userLogDAO.getDropdownList();
	}
	
	
	@Override
	public void excelExport(UserLog userLog, String filepath, String fileNme) {
		String Formcode = "F0369";
		String Exporttype=".xlsx";
		String ExportName="UserLogReport";
		

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFFont font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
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
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("UserLogReport");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(userLog, excelsheet, workbook, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "UserLogReport";
			}
			System.out.println("UserLog Excel time ==============>"+CommonExcelUtils.getCurrentTimeStamp());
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
	
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("User Log Report");

	}
	
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOG DATE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FORM CODE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TABLE NAME");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTION TYPE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PRIMARY DETAIL ID");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "LOG DESCRIPTION");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EMPLOYEE ID");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IP ADDRESS");
			
			/*cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DATE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UNNO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TEMP");
		
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("LOAD ROTATION");
			
*/
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	private void setExcelRows(UserLog userLog, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		UserLog objBean = new UserLog();
		
		String dateFrom = userLog.getDateFrom();
		String dateTo = userLog.getDateTo();
		String employeeId = userLog.getEmployeeId();
		String formCode = userLog.getFormCode();
		String actionType = userLog.getActionType();
		
		try {
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			XSSFFont fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			XSSFFont font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			XSSFFont font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			XSSFFont font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			XSSFFont font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			
			

			List<UserLog> objrow = userLogDAO.generateExcelExport(dateFrom, dateTo, employeeId, formCode, actionType);
			for (UserLog rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				
				/*
				 * for(int i=0; i<14; i++){ excelsheet.autoSizeColumn(i); }
				 */
				
				int count = 0;
				
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.getLogdate())));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.getFormName()));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.getTableName()));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.getActionType()));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.getPrimaryDataId()));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.getLogDescription()));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.getEmployeeName()));
							
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.getIpAddres())));
				
				
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("UserLogReport")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/" + "UserLogReport.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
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
	
	public List<UserLog> getVslVoyUserLogList(UserLog userLog) throws CustomException  {
		List<UserLog> lUserLog = userLogDAO.getVslVoyUserLogList(userLog);
//		Map<String, String> formCodeNameMap = userMasterDAO.getFormCodeNameMap();
//		Map<String, String> empIdNameMap = userMasterDAO.getEmpIdNameMap();
        return lUserLog;
    }

}
