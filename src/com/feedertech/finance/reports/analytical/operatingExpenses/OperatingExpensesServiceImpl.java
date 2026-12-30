package com.feedertech.finance.reports.analytical.operatingExpenses;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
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

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;

@Service
public class OperatingExpensesServiceImpl implements OperatingExpensesService {

	@Autowired
	OperatingExpensesDAO operatingExpensesDAO;
	
	@Autowired
	ExportLogService exportLogService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getVesselList(OperatingExpensesBean expensesBean) {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getVesselList(expensesBean);
	}

	@Override
	public List<SelectivityBean> getVoyageList(OperatingExpensesBean expensesBean) {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getVoyageList(expensesBean);
	}
	
	@Override
	public List<SelectivityBean> getThirdVoyageList() {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getThirdVoyageList();
	}

	@Override
	public List<SelectivityBean> getServiceList(OperatingExpensesBean expensesBean) {
		return operatingExpensesDAO.getServiceList(expensesBean);
	}

	@Override
	public List<SelectivityBean> getAccoundHeadList(OperatingExpensesBean expensesBean) {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getAccoundHeadList(expensesBean);
	}

	@Override
	public List<OperatingExpensesBean> getMainReport(OperatingExpensesBean expensesBean) {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getMainReport(expensesBean);
	}

	@Override
	public List<OperatingExpensesBean> getSubReport(OperatingExpensesBean expensesBean) {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getSubReport(expensesBean);
	}

	@Override
	public List<SelectivityBean> getCompanyList(OperatingExpensesBean expensesBean) {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getCompanyList(expensesBean);
	}
	@Override	
	public boolean monthlyPerformanceExcel(String sFilePath, OperatingExpensesBean expensesBean) {	
		
		String Formcode = "F3435";
		String Exporttype=".xlsx";
		String ExportName="VESSELOPERATINGREPORT";
		
		try{
			DecimalFormat df = new DecimalFormat("#.##");
		 
			XSSFWorkbook  workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_LEFT);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle subaccounthead = workbook.createCellStyle();
			subaccounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subaccounthead.setAlignment(my_style.ALIGN_LEFT);
			subaccounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			subaccounthead.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			subaccounthead.setFont(font2);
			subaccounthead.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle subamounthead = workbook.createCellStyle();
			subamounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subamounthead.setAlignment(my_style.ALIGN_RIGHT);
			subamounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			subamounthead.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			subamounthead.setFont(font3);
			subamounthead.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);		
			HashMap map =new HashMap();
			map = operatingExpensesDAO.getMonthlyPerFormance(expensesBean); 
			vesselsummaryreport(map, workbook,expensesBean);
			XSSFSheet excelSheet = workbook.createSheet("VESSEL OPERATING REPORT");
			nonvesselopearting(map,workbook,expensesBean);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			List<Map<String, Object>> rows = (List<Map<String, Object>>) map.get("voyageList");
			List<Map<String, Object>> acctrows = (List<Map<String, Object>>) map.get("accountList");
 			
			Row row01 = excelSheet.createRow((short) 1);
			Row row02 = excelSheet.createRow((short) 2);
			Row row03 = excelSheet.createRow((short) 3);
			Row row04 = excelSheet.createRow((short) 4);
			Row row05 = excelSheet.createRow((short) 5); 
			
			
			Cell cell10 = row01.createCell(0);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("REPORT NAME: VESSELS OPERATING INCOME AND EXPENSES - BY_SERVICE_BY_VOYAGES");

			Cell cell11 = row02.createCell(0);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("DATE GENERATED:");

			Cell cell12 = row03.createCell(0);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("IN USD");

			Cell cell13 = row04.createCell(0);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("ACCOUNTING PERIOD FROM :");
			
			Cell cell14 = row05.createCell(0);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("ACCOUNTING PERIOD TO:");
			
			
	     	Row row7 = excelSheet.createRow((short) 7);
			Row row8 = excelSheet.createRow((short) 8);
			Row row9 = excelSheet.createRow((short) 9);
			Row row10 = excelSheet.createRow((short) 10);
			Row row11 = excelSheet.createRow((short) 11); 
			Row row012 = excelSheet.createRow((short) 12); 
			Row row013 = excelSheet.createRow((short) 13); 
			Row row014 = excelSheet.createRow((short) 14); 
			
			row7.setHeight((short) 350);
			row8.setHeight((short) 350);
			row9.setHeight((short) 350);
			row10.setHeight((short) 350);
			row11.setHeight((short) 350);
			row012.setHeight((short) 350);
			row013.setHeight((short) 350);
			row014.setHeight((short) 350);
			
			Cell cell0 = row7.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("SERVICE:");

			Cell cell1 = row8.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL NAME:");

			Cell cell2 = row9.createCell(0);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("VOYAGE NUMBER:");

			Cell cell3 = row10.createCell(0);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("VOYAGE COMMENCEMENT DATE:");
			
			Cell cell4 = row11.createCell(0);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("VOYAGE ENDING DATE:");
			
			
			  cell2 = row012.createCell(0);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("EMPTY TEUS:");

			  cell3 = row013.createCell(0);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("LADEN TEUS:");
			 
			cell4 = row014.createCell(0);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("TOTAL:");
			
			
			HashMap<String,HashMap<String, String>> data=  (HashMap<String, HashMap<String, String>>) map.get("resultdata");
			HashMap<String,HashMap<String, String>> emptyvoyage=  (HashMap<String, HashMap<String, String>>) map.get("emptyvoyage");
			HashMap<String,String> voyagewiseacc= new HashMap<>();
		    HashMap<String,String> voyagewisesubacc= new HashMap<>();
		    HashMap<String,String> voyagewiseprofitloss= new HashMap<>();
		    HashMap<String,String> vesselExpenses= new HashMap<>();
		    HashMap<String,String> emptyacc= new HashMap<>();
		    HashMap<String,String> emptysubacc= new HashMap<>();
		    HashMap<String,String> emptyprofitloss= new HashMap<>();
		    HashMap<String,String> emptyvesselExpenses= new HashMap<>();
		   
			
            int column=1;
			for (int i=0;i<rows.size();i++) {
				Map<String, Object> row1   =rows.get(i);
				Map<String, Object> row2   = null;
				if(i!=0){
					 row2   =rows.get(i-1);	
				}				
				if(!CommonUtil.checkEmptyString(String.valueOf(row1.get("sector_id"))).isEmpty()){				
					if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){
						
						cell0 = row7.createCell(column);
						cell0.setCellStyle(my_style2);
						cell0.setCellValue("");

						cell1 = row8.createCell(column);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						cell2 = row9.createCell(column);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue("");

						cell3 = row10.createCell(column);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue("");
						
						cell4 = row012.createCell(column);
						cell4.setCellStyle(my_style2);
						cell4.setCellValue("");
						
						cell4 = row013.createCell(column);
						cell4.setCellStyle(my_style2);
						cell4.setCellValue("");
						
						cell4 = row014.createCell(column);
						cell4.setCellStyle(my_style2);
						cell4.setCellValue("SERVICE TOTAL");
						
						cell4 = row11.createCell(column);
						cell4.setCellStyle(my_style2);
						cell4.setCellValue("");
						column++;
						
					}			
					
					
					cell0 = row7.createCell(column);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("sector_id"))));

					cell1 = row8.createCell(column);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("vessel"))));

					cell2 = row9.createCell(column);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("voyage_no"))));

					cell3 = row10.createCell(column);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("commencedate"))));
					
					cell4 = row11.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("completion_date"))));
					
					
					cell4 = row012.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("emptyteus"))));
					
					cell4 = row013.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("ladenteus"))));
					
					cell4 = row014.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("totalteus"))));
					 
			 	
				}
				column++;
			}

			cell0 = row7.createCell(column);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue("");

			cell1 = row8.createCell(column);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("");

			cell2 = row9.createCell(column);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("");

			cell3 = row10.createCell(column);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell4 = row012.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
			
			cell4 = row013.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
			
			cell4 = row014.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("SERVICE TOTAL");
			
			cell4 = row11.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
			
			column++;
			if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
					
			cell0 = row7.createCell(column);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue("");

			cell1 = row8.createCell(column);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("");

			cell2 = row9.createCell(column);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("");

			cell3 = row10.createCell(column);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell4 = row012.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
			
			cell4 = row013.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
					
			cell4 = row014.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("TRANSACTION WITHOUT VOYAGE");
			column++;
			 }
				
				cell0 = row7.createCell(column);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue("");

				cell1 = row8.createCell(column);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				cell2 = row9.createCell(column);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue("");

				cell3 = row10.createCell(column);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue("");
				
				cell4 = row012.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue("");
				
				cell4 = row013.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue("");
						
				cell4 = row014.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue("Total");
				 
			cell4 = row11.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
			int rowcount=15; 			 	
			
			 voyagewiseacc=data.get("voyagewiseacc");
			  emptyacc=emptyvoyage.get("emptyacc"); 
			 
			     
			      column=1;
			      double subtotalaccountheadamt=0; 
			      double grandtotal=0;
			for (int a=0;a<acctrows.size();a++) {
				double servicetotal=0;
				Map<String, Object> acctrows1   =acctrows.get(a);
				Map<String, Object> acctrows2 =a!=0?acctrows.get(a-1):null;
				
				if(a==0){
				Row row13 = excelSheet.createRow(rowcount++);
				cell0 = row13.createCell(0);
		    	cell0.setCellStyle(subaccounthead);
				cell0.setCellValue(String.valueOf(acctrows1.get("sub_group_acct_name")));				
				}
				if(acctrows2!=null && !CommonUtil.checkEmptyString(String.valueOf(acctrows2.get("sg"))).equals(CommonUtil.checkEmptyString(String.valueOf(acctrows1.get("sg"))))){
					rowcount++;
					Row row13 = excelSheet.createRow(rowcount++);
					cell0 = row13.createCell(0);
			    	cell0.setCellStyle(subamounthead);
					cell0.setCellValue("");	
					column=1;
					for (int i=0;i<rows.size();i++) {
						Map<String, Object> row1   =rows.get(i);
						Map<String, Object> row2   = null;
						if(i!=0){
							 row2   =rows.get(i-1);	
						}
						if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
							  cell0 = row13.createCell(column);
							  cell0.setCellStyle(subamounthead);
							  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
							  servicetotal=0;
							  column++;
						}	
					    cell0 = row13.createCell(column);
					    cell0.setCellStyle(subamounthead);
						cell0.setCellValue(checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg")))));	
						servicetotal=servicetotal+checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))));	
						
						
						
						if(String.valueOf(acctrows2.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
							voyagewiseprofitloss.put(String.valueOf(row1.get("voyage_no"))+"-profitloss", 
									String.valueOf(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+
									checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))))));
						}else{
							vesselExpenses.put(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses", 
									String.valueOf(checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses"))+
									checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))))));
						}
						column++;
					}
					
					
					  
						
						
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
					  servicetotal=0;
					  column++;					  
					  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
						  cell0 = row13.createCell(column);
						  cell0.setCellStyle(subamounthead);
						  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(emptysubacc.get(String.valueOf(acctrows2.get("sg")))))));	
						 
						  if(String.valueOf(acctrows2.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
							  emptyprofitloss.put("empty-profitloss", 
										String.valueOf(checkDoubleData(emptyprofitloss.get("empty-profitloss"))+
										checkDoubleData(emptysubacc.get(String.valueOf(acctrows2.get("sg"))))));
							   
							}else{
								 emptyvesselExpenses.put("empty-vesselExpenses", 
											String.valueOf(checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses"))+
											checkDoubleData(emptysubacc.get(String.valueOf(acctrows2.get("sg"))))));
							}
						  
						  column++;
					  }
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(checkDoubleData(df.format(subtotalaccountheadamt)));	
					  subtotalaccountheadamt=0;
					  
				 
					  
					  rowcount++;
					  
					    row13 = excelSheet.createRow(rowcount++);
						cell0 = row13.createCell(0);
				    	cell0.setCellStyle(subaccounthead);
						cell0.setCellValue(String.valueOf(acctrows1.get("sub_group_acct_name")));	
						
						
						
				}
				

				Row row13 = excelSheet.createRow(rowcount++);	
				cell0 = row13.createCell(0);
		    	cell0.setCellStyle(my_style2);
				cell0.setCellValue(String.valueOf(acctrows1.get("ah")) +"-"+String.valueOf(acctrows1.get("acct_head_name")));	
				column=1;
				double totalaccountheadamt=0; 
				for (int i=0;i<rows.size();i++) {
					Map<String, Object> row1   =rows.get(i);
					Map<String, Object> row2   = null;
					if(i!=0){
						 row2   =rows.get(i-1);	
					}
					if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
						  cell0 = row13.createCell(column);
						  cell0.setCellStyle(my_style3);
						  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
						  servicetotal=0;
						  column++;
					}	
				    cell0 = row13.createCell(column);
				    cell0.setCellStyle(my_style3);
					cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah")))))));	
					servicetotal=servicetotal+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));	
					totalaccountheadamt=totalaccountheadamt+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));
					subtotalaccountheadamt=subtotalaccountheadamt+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));
					grandtotal=grandtotal+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));
					
					voyagewisesubacc.put(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg")),
							String.valueOf(checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))+
							checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))))));

					column++;
					
				}
				
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
				  servicetotal=0;
				  column++;					  
				  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah")))))));	
					  totalaccountheadamt=totalaccountheadamt+checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))));
					  subtotalaccountheadamt=subtotalaccountheadamt+checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))));
					  grandtotal=grandtotal+checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))));
					  
					  emptysubacc.put(String.valueOf(acctrows1.get("sg")), String.valueOf(checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))))+
								checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));
					  
					  column++;
				  }
				  
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(totalaccountheadamt);
				  
				
				  
				  totalaccountheadamt=0;
				  
				  
				  if(a==acctrows.size()-1){
					  rowcount++;
					    row13 = excelSheet.createRow(rowcount++);
						cell0 = row13.createCell(0);
				    	cell0.setCellStyle(subamounthead);
						cell0.setCellValue("");	
						column=1;
						for (int i=0;i<rows.size();i++) {
							Map<String, Object> row1   =rows.get(i);
							Map<String, Object> row2   = null;
							if(i!=0){
								 row2   =rows.get(i-1);	
							}
							if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
								  cell0 = row13.createCell(column);
								  cell0.setCellStyle(subamounthead);
								  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
								  servicetotal=0;
								  column++;
							}	
						    cell0 = row13.createCell(column);
						    cell0.setCellStyle(subamounthead);
							cell0.setCellValue(checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg")))));	
							servicetotal=servicetotal+checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))));
							
							
							if(String.valueOf(acctrows1.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
								voyagewiseprofitloss.put(String.valueOf(row1.get("voyage_no"))+"-profitloss", 
										String.valueOf(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+
										checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))));
							}else{
								vesselExpenses.put(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses", 
										String.valueOf(checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses"))+
										checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))));
							}
							column++;
						}
						
						  cell0 = row13.createCell(column);
						  cell0.setCellStyle(subamounthead);
						  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
						  servicetotal=0;
						  column++;					  
						  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
							  cell0 = row13.createCell(column);
							  cell0.setCellStyle(subamounthead);
							  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg")))))));	
								  if(String.valueOf(acctrows1.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
								  emptyprofitloss.put("empty-profitloss", 
											String.valueOf(checkDoubleData(emptyprofitloss.get("empty-profitloss"))+
											checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));
								   
								}else{
									  emptyvesselExpenses.put("empty-vesselExpenses", 
												String.valueOf(checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses"))+
												checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));
								
								}
							  
							  column++;
						  }
						  cell0 = row13.createCell(column);
						  cell0.setCellStyle(subamounthead);
						  cell0.setCellValue(checkDoubleData(df.format(subtotalaccountheadamt)));	
						
						  subtotalaccountheadamt=0;
						  
						  rowcount++;						
					
				  }
		 	  
					
				
			  
			}
			
			 // TOTAL VESSEL EXPENSES
			double  servicetotal=0;
			  Row row13 = excelSheet.createRow(rowcount++);
			  cell0 = row13.createCell(0);
	    	cell0.setCellStyle(subamounthead);
			cell0.setCellValue(" TOTAL VESSEL EXPENSES");	
			column=1;
			for (int i=0;i<rows.size();i++) {
				Map<String, Object> row1   =rows.get(i);
				Map<String, Object> row2   = null;
				if(i!=0){
					 row2   =rows.get(i-1);	
				}
				if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
					  servicetotal=0;
					  column++;
				}	
			    cell0 = row13.createCell(column);
			    cell0.setCellStyle(subamounthead);
				cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses")))));	
				servicetotal=servicetotal+checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses"));
				subtotalaccountheadamt=subtotalaccountheadamt+checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses"));
				column++;
			}
			System.out.println("vesselExpenses"+subtotalaccountheadamt);
			
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(subamounthead);
			  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
			  servicetotal=0;
			  column++;			
			  System.out.println(expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty());
			  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses")))));	
					subtotalaccountheadamt=subtotalaccountheadamt+checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses"));
				  column++;
			  }
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(subamounthead);
			  cell0.setCellValue(checkDoubleData(df.format(subtotalaccountheadamt)));	
			  subtotalaccountheadamt=0;				  
			  
		  rowcount++;	
			 // VESSEL OPERATING (PROFIT)/LOSS
			 servicetotal=0;
		    row13 = excelSheet.createRow(rowcount++);
			  cell0 = row13.createCell(0);
	    	cell0.setCellStyle(subamounthead);
			cell0.setCellValue("VESSEL OPERATING (PROFIT)/LOSS");	
			column=1;
			for (int i=0;i<rows.size();i++) {
				Map<String, Object> row1   =rows.get(i);
				Map<String, Object> row2   = null;
				if(i!=0){
					 row2   =rows.get(i-1);	
				}
				if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
					  servicetotal=0;
					  column++;
				}	
			    cell0 = row13.createCell(column);
			    cell0.setCellStyle(subamounthead);
				cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses")))));	
				servicetotal=servicetotal+(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses")));
				subtotalaccountheadamt=subtotalaccountheadamt+(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses")));
				column++;
			}
			
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(subamounthead);
			  cell0.setCellValue(checkDoubleData(df.format(servicetotal)));	
			  servicetotal=0;
			  column++;					  
			  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(emptyprofitloss.get("empty-profitloss"))+checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses")))));	
				subtotalaccountheadamt=subtotalaccountheadamt+(checkDoubleData(emptyprofitloss.get("empty-profitloss"))+checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses")));;
				  column++;
			  }
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(subamounthead);
			  cell0.setCellValue(subtotalaccountheadamt);	
			  subtotalaccountheadamt=0;
			  rowcount++;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			 
			  if(userDetails.getUserId().equals("M001")){
			
			  row13 = excelSheet.createRow(rowcount++);
			  cell0 = row13.createCell(0);
	    	cell0.setCellStyle(subamounthead);
			cell0.setCellValue("GRAND TOTAL");
			
			
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(subamounthead);
			  cell0.setCellValue(checkDoubleData(df.format(grandtotal)));	
			  subtotalaccountheadamt=0;		
			  
			  }
			
			for (int i=0; i<5000; i++){
				excelSheet.autoSizeColumn(i);
				}
			
			
			
			String sFileUrl = writeExcel(workbook, sFilePath,expensesBean.getFilename());

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			 
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3435","","MONTHLY PERFORMANCE RPT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return true;		
	
	}
	
	public boolean vesselsummaryreport(HashMap map,XSSFWorkbook  workbook, OperatingExpensesBean expensesBean){
	
		
		try{
			DecimalFormat df = new DecimalFormat("#.##");
		  
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_LEFT);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			
			XSSFCellStyle subaccounthead = workbook.createCellStyle();
			subaccounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			subaccounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subaccounthead.setAlignment(my_style.ALIGN_LEFT);
			subaccounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			subaccounthead.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			subaccounthead.setFont(font2);
			
			
			XSSFCellStyle subamounthead = workbook.createCellStyle();
			subamounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			subamounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subamounthead.setAlignment(my_style.ALIGN_RIGHT);
			subamounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
			subamounthead.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			subamounthead.setFont(font3);
			
			
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);		
			 	 
			XSSFSheet excelSheet = workbook.createSheet("VESSEL OPERATING SUMMARY");			 
			 
			List<Map<String, Object>> rows = (List<Map<String, Object>>) map.get("voyageList");
			List<Map<String, Object>> acctrows = (List<Map<String, Object>>) map.get("accountList");
 			
			Row row01 = excelSheet.createRow((short) 1);
			Row row02 = excelSheet.createRow((short) 2); 
			
			
			Cell cell10 = row01.createCell(0);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("VESSEL VOYAGE OPERATING SUMMARY REPORT");

			Cell cell11 = row02.createCell(0);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("IN USD"); 
			int column=0;
			Row row3 = excelSheet.createRow((short) 3); 
			
			Cell cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("VESSEL NAME");

			cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("VOYAGE NUMBER");

			cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("REVENUE");

			cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("EXPENSES");
			
			cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("PROFIT/(LOSS)");
			
			cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("VOYAGE COMMENCEMENT DATE");
			
			 
			cell0 = row3.createCell(column++);
			cell0.setCellStyle(subaccounthead);
			cell0.setCellValue("VOYAGE ENDING DATE");
			
			 
			
			
			
			HashMap<String,HashMap<String, String>> data=  (HashMap<String, HashMap<String, String>>) map.get("resultdata");
			HashMap<String,HashMap<String, String>> emptyvoyage=  (HashMap<String, HashMap<String, String>>) map.get("emptyvoyage");
			HashMap<String,String> voyagewiseacc= new HashMap<>();
		    HashMap<String,String> revenue= new HashMap<>();
		    HashMap<String,String> expences= new HashMap<>();
		    HashMap<String,String>  emptyacc= new HashMap<>();
		    column++;
		 
			int rowcount=4; 			 	
			
			 voyagewiseacc=data.get("voyagewiseacc");
			 emptyacc=emptyvoyage.get("emptyacc"); 
			     
			      column=1;
			     
			      for (int a=0;a<acctrows.size();a++) {
			    	  Map<String, Object> acctrows1   =acctrows.get(a);
			    		for (int i=0;i<rows.size();i++) {
			    			Map<String, Object> row1   =rows.get(i);		
			    			if(String.valueOf(acctrows1.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
			    			revenue.put(String.valueOf(row1.get("voyage_no")),
									String.valueOf(checkDoubleData(revenue.get(String.valueOf(row1.get("voyage_no"))))+
									checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))))));
			    			}else{
			    				
			    				expences.put(String.valueOf(row1.get("voyage_no")),
										String.valueOf(checkDoubleData(expences.get(String.valueOf(row1.get("voyage_no"))))+
										checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))))));
			    				 
				    			
			    			}
			    		}
			      }
			      
			      if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
			    	  for (int a=0;a<acctrows.size();a++) {
			    		  Map<String, Object> acctrows1   =acctrows.get(a);
			    			if(String.valueOf(acctrows1.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
				    			revenue.put("Empty",
										String.valueOf(checkDoubleData(revenue.get("Empty"))+
										checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))))));
				    			}else{
				    				
				    				expences.put("Empty",
											String.valueOf(checkDoubleData(expences.get("Empty"))+
											checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))))));
				    				 
					    			
				    			}
			    	  }
			      }
			      double grandrevtotal=0;
			      double grandexptotal=0;
			      double revtotal=0;
			      double exptotal=0;
			      for (int i=0;i<rows.size();i++) {
						Map<String, Object> row1   =rows.get(i);
						Map<String, Object> row2   = null;
						column=0;
						if(i!=0){
							 row2   =rows.get(i-1);	
						}
						Row row13 =null;
						if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){	
						    rowcount++;
							column=0;
							row13 = excelSheet.createRow((short) rowcount++); 
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(subaccounthead);
							  cell0.setCellValue("");	
							  
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(subaccounthead);
							  cell0.setCellValue(String.valueOf(row2.get("sector_id")) +" TOTAL");
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue(checkDoubleData(df.format(revtotal)));	
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue(checkDoubleData(df.format(exptotal)));	
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue(checkDoubleData(df.format(exptotal+revtotal)));	
							 			  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue("");	
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue("");	
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue("");	
							  
							  revtotal=0;
							  exptotal=0;
							  rowcount++;
							  column=0;
							  row13 = excelSheet.createRow((short) rowcount++); 
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(subaccounthead);
							  cell0.setCellValue("Service");	
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(subaccounthead);
							  cell0.setCellValue(String.valueOf(row1.get("sector_id")));
							  rowcount++;
						 } else if (i==0){
							 column=0;
							  row13 = excelSheet.createRow((short) rowcount++); 
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue("Service");	
							  
							  cell0 = row13.createCell(column++);
							  cell0.setCellStyle(my_style3);
							  cell0.setCellValue(String.valueOf(row1.get("sector_id")));	
						 }
							
						column=0;
						  row13 = excelSheet.createRow((short) rowcount++); 
					 
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style2);
						  cell0.setCellValue(String.valueOf(row1.get("vessel")));	
						  
						  
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style2);
						  cell0.setCellValue(String.valueOf(row1.get("voyage_no")));	
						  System.out.println(revenue);
						  
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style3);
						  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(revenue.get(String.valueOf(row1.get("voyage_no"))))))));	
						  
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style3);
						  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(expences.get(String.valueOf(row1.get("voyage_no"))))))));	
						  
						  
						  revtotal=revtotal+checkDoubleData(String.valueOf(revenue.get(String.valueOf(row1.get("voyage_no")))));
						  exptotal=exptotal+checkDoubleData(String.valueOf(expences.get(String.valueOf(row1.get("voyage_no")))));
						  
						  
							grandrevtotal=grandrevtotal+checkDoubleData(String.valueOf(revenue.get(String.valueOf(row1.get("voyage_no")))));
						    grandexptotal=grandexptotal+checkDoubleData(String.valueOf(expences.get(String.valueOf(row1.get("voyage_no")))));
						    
						    
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style3);
						  cell0.setCellValue(checkDoubleData(String.valueOf(expences.get(String.valueOf(row1.get("voyage_no")))))
								  +checkDoubleData(String.valueOf(revenue.get(String.valueOf(row1.get("voyage_no"))))));
						  
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style3);
						  cell0.setCellValue(CommonUtil.returnEmptyForNull(String.valueOf(row1.get("commencedate"))));	
						  
						  cell0 = row13.createCell(column++);
						  cell0.setCellStyle(my_style3);
						  cell0.setCellValue(CommonUtil.returnEmptyForNull(String.valueOf(row1.get("completion_date"))));	

						 
							if(i==rows.size()-1){	
							
							    rowcount++;
								column=0;
								row13 = excelSheet.createRow((short) rowcount++); 
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(subaccounthead);
								  cell0.setCellValue("");	
								  
								  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(subaccounthead);
								  cell0.setCellValue(String.valueOf(row1.get("sector_id")) +" TOTAL");
								  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(my_style3);
								  cell0.setCellValue(checkDoubleData(df.format(revtotal)));	
								  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(my_style3);
								  cell0.setCellValue(checkDoubleData(df.format(exptotal)));	
								  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(my_style3);
								  cell0.setCellValue(checkDoubleData(df.format(exptotal+revtotal)));	
								 			  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(my_style3);
								  cell0.setCellValue("");	
								  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(my_style3);
								  cell0.setCellValue("");	
								  
								  cell0 = row13.createCell(column++);
								  cell0.setCellStyle(my_style3);
								  cell0.setCellValue("");	
								  
								  revtotal=0;
								  exptotal=0;
								 
								  
								 
							 }
						
					}
			      
			  	
					
				    rowcount++;
					column=0;
					Row row13 = excelSheet.createRow((short) rowcount++); 
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(subaccounthead);
					  cell0.setCellValue("");	
					  
					  
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(subaccounthead);
					  cell0.setCellValue(" TRANSACTION WITHOUT VOYAGE");
					  
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(revenue.get("Empty"))))));	
					  
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(expences.get("Empty"))))));
						 
					  revtotal=revtotal+checkDoubleData(df.format(checkDoubleData(String.valueOf(revenue.get("Empty")))));
					  exptotal=exptotal+checkDoubleData(df.format(checkDoubleData(String.valueOf(expences.get("Empty")))));
					  
					  
						grandrevtotal=grandrevtotal+checkDoubleData(df.format(checkDoubleData(String.valueOf(revenue.get("Empty")))));
					    grandexptotal=grandexptotal+checkDoubleData(df.format(checkDoubleData(String.valueOf(expences.get("Empty")))));
					    
					   
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue(checkDoubleData(df.format(exptotal+revtotal)));	
					 			  
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue("");	
					  
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue("");	
					  
					  cell0 = row13.createCell(column++);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue("");	
					  
					  revtotal=0;
					  exptotal=0;
					 
					  
					 
				 
					  
			      rowcount++;
			      column=0;
			       row13 = excelSheet.createRow((short) rowcount++); 
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue("");	
				  
				  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue("GRAND TOTAL");
				  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue(checkDoubleData(df.format(grandrevtotal)));	
				  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue(checkDoubleData(df.format(grandexptotal)));	
				  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue(checkDoubleData(df.format(grandrevtotal+grandexptotal)));	
				 			  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue("");	
				  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue("");	
				  
				  cell0 = row13.createCell(column++);
				  cell0.setCellStyle(my_style3);
				  cell0.setCellValue("");	
				  
			 	
			  
			 
			for (int i=0; i<5000; i++){
				excelSheet.autoSizeColumn(i);
				}
			
			
		 
			
			 
		}catch(Exception e){
			e.printStackTrace();
		} 
		return true;		
	
	
	}
	public boolean nonvesselopeartingold(HashMap map,XSSFWorkbook  workbook, OperatingExpensesBean expensesBean) {

		DecimalFormat df = new DecimalFormat("#.##");
		List<Map<String, Object>> rows = (List<Map<String, Object>>) map.get("voyageList"); 
		List<Map<String, Object>> acctrows = (List<Map<String, Object>>) map.get("nonvesaccountList");
		 
		 
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_LEFT);
		my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		
		
		XSSFCellStyle subaccounthead = workbook.createCellStyle();
		subaccounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		subaccounthead.setAlignment(my_style.ALIGN_LEFT);
		subaccounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
		subaccounthead.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font2.setFontHeightInPoints((short) 10);
		subaccounthead.setFont(font2);
		
		
		XSSFCellStyle subamounthead = workbook.createCellStyle();
		subamounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		subamounthead.setAlignment(my_style.ALIGN_RIGHT);
		subamounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
		subamounthead.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);
		subamounthead.setFont(font3);
		
		
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);		
	  		 
		XSSFSheet excelSheet = workbook.createSheet("NON-OPERATING INCOME_EXP REPORT");
		
		
		Row row01 = excelSheet.createRow((short) 1);
		Row row02 = excelSheet.createRow((short) 2);
		Row row03 = excelSheet.createRow((short) 3);
		Row row04 = excelSheet.createRow((short) 4);
		Row row05 = excelSheet.createRow((short) 5); 		
		
	 
		
     	Row row7 = excelSheet.createRow((short) 7);
		Row row8 = excelSheet.createRow((short) 8);
		Row row9 = excelSheet.createRow((short) 9);
		Row row10 = excelSheet.createRow((short) 10);
		Row row11 = excelSheet.createRow((short) 11); 
		Row row012 = excelSheet.createRow((short) 12); 
		Row row013 = excelSheet.createRow((short) 13); 
		Row row014 = excelSheet.createRow((short) 14); 
		
		row7.setHeight((short) 350);
		row8.setHeight((short) 350);
		row9.setHeight((short) 350);
		row10.setHeight((short) 350);
		row11.setHeight((short) 350);
		row012.setHeight((short) 350);
		row013.setHeight((short) 350);
		row014.setHeight((short) 350);
		
		Cell cell0 = row7.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("SERVICE:");

		Cell cell1 = row8.createCell(0);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("VESSEL NAME:");

		Cell cell2 = row9.createCell(0);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("VOYAGE NUMBER:");

		Cell cell3 = row10.createCell(0);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("VOYAGE COMMENCEMENT DATE:");
		
		Cell cell4 = row11.createCell(0);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("VOYAGE ENDING DATE:");
		
		
		  cell2 = row012.createCell(0);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("EMPTY TEUS:");

		  cell3 = row013.createCell(0);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("LADEN TEUS:");
		 
		cell4 = row014.createCell(0);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("TOTAL:");
		
		
		HashMap<String,HashMap<String, String>> data=  (HashMap<String, HashMap<String, String>>) map.get("resultdata");
		HashMap<String,HashMap<String, String>> emptyvoyage=  (HashMap<String, HashMap<String, String>>) map.get("emptyvoyage");
		HashMap<String,String> voyagewiseacc= new HashMap<>();
	    HashMap<String,String> voyagewisesubacc= new HashMap<>();
	    HashMap<String,String> voyagewiseprofitloss= new HashMap<>();
	    HashMap<String,String> vesselExpenses= new HashMap<>();
	    HashMap<String,String> emptyacc= new HashMap<>();
	    HashMap<String,String> emptysubacc= new HashMap<>();
	    HashMap<String,String> emptyprofitloss= new HashMap<>();
	    HashMap<String,String> emptyvesselExpenses= new HashMap<>();
	   
		
        int column=1;
		for (int i=0;i<rows.size();i++) {
			Map<String, Object> row1   =rows.get(i);
			Map<String, Object> row2   = null;
			if(i!=0){
				 row2   =rows.get(i-1);	
			}				
			if(!CommonUtil.checkEmptyString(String.valueOf(row1.get("sector_id"))).isEmpty()){				
				if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){
					
					cell0 = row7.createCell(column);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue("");

					cell1 = row8.createCell(column);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					cell2 = row9.createCell(column);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue("");

					cell3 = row10.createCell(column);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue("");
					
					cell4 = row012.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue("");
					
					cell4 = row013.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue("");
					
					cell4 = row014.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue("SERVICE TOTAL");
					
					cell4 = row11.createCell(column);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue("");
					column++;
					
				}			
				
				
				cell0 = row7.createCell(column);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("sector_id"))));

				cell1 = row8.createCell(column);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("vessel"))));

				cell2 = row9.createCell(column);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("voyage_no"))));

				cell3 = row10.createCell(column);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("commencedate"))));
				
				cell4 = row11.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("completion_date"))));
				
				
				cell4 = row012.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("emptyteus"))));
				
				cell4 = row013.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("ladenteus"))));
				
				cell4 = row014.createCell(column);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row1.get("totalteus"))));
				 
		 	
			}
			column++;
		}

		cell0 = row7.createCell(column);
		cell0.setCellStyle(my_style2);
		cell0.setCellValue("");

		cell1 = row8.createCell(column);
		cell1.setCellStyle(my_style2);
		cell1.setCellValue("");

		cell2 = row9.createCell(column);
		cell2.setCellStyle(my_style2);
		cell2.setCellValue("");

		cell3 = row10.createCell(column);
		cell3.setCellStyle(my_style2);
		cell3.setCellValue("");
		
		cell4 = row012.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("");
		
		cell4 = row013.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("");
		
		cell4 = row014.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("SERVICE TOTAL");
		
		cell4 = row11.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("");
		
		column++;
		if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
				
		cell0 = row7.createCell(column);
		cell0.setCellStyle(my_style2);
		cell0.setCellValue("");

		cell1 = row8.createCell(column);
		cell1.setCellStyle(my_style2);
		cell1.setCellValue("");

		cell2 = row9.createCell(column);
		cell2.setCellStyle(my_style2);
		cell2.setCellValue("");

		cell3 = row10.createCell(column);
		cell3.setCellStyle(my_style2);
		cell3.setCellValue("");
		
		cell4 = row012.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("");
		
		cell4 = row013.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("");
				
		cell4 = row014.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("TRANSACTION WITHOUT VOYAGE");
		column++;
		 }
			
			cell0 = row7.createCell(column);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue("");

			cell1 = row8.createCell(column);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("");

			cell2 = row9.createCell(column);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("");

			cell3 = row10.createCell(column);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			
			cell4 = row012.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
			
			cell4 = row013.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("");
					
			cell4 = row014.createCell(column);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue("Total");
			 
		cell4 = row11.createCell(column);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue("");
		int rowcount=15; 			 	
		
		 voyagewiseacc=data.get("voyagewiseacc");
		  emptyacc=emptyvoyage.get("emptyacc"); 
		 
		     
		      column=1;
		      double subtotalaccountheadamt=0; 
		      double grandtotal=0;
		for (int a=0;a<acctrows.size();a++) {
			double servicetotal=0;
			Map<String, Object> acctrows1   =acctrows.get(a);
			Map<String, Object> acctrows2 =a!=0?acctrows.get(a-1):null;
			
			if(a==0){
			Row row13 = excelSheet.createRow(rowcount++);
			cell0 = row13.createCell(0);
	    	cell0.setCellStyle(subaccounthead);
			cell0.setCellValue(String.valueOf(acctrows1.get("sub_group_acct_name")));				
			}
			if(acctrows2!=null && !CommonUtil.checkEmptyString(String.valueOf(acctrows2.get("sg"))).equals(CommonUtil.checkEmptyString(String.valueOf(acctrows1.get("sg"))))){
				rowcount++;
				Row row13 = excelSheet.createRow(rowcount++);
				cell0 = row13.createCell(0);
		    	cell0.setCellStyle(subamounthead);
				cell0.setCellValue("");	
				column=1;
				for (int i=0;i<rows.size();i++) {
					Map<String, Object> row1   =rows.get(i);
					Map<String, Object> row2   = null;
					if(i!=0){
						 row2   =rows.get(i-1);	
					}
					if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
						  cell0 = row13.createCell(column);
						  cell0.setCellStyle(subamounthead);
						  cell0.setCellValue(df.format(servicetotal));	
						  servicetotal=0;
						  column++;
					}	
				    cell0 = row13.createCell(column);
				    cell0.setCellStyle(subamounthead);
					cell0.setCellValue(df.format(checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))))));	
					servicetotal=servicetotal+checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))));	
					vesselExpenses.put(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses", 
							String.valueOf(checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses"))+
							checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))))));
					
					
					if(String.valueOf(acctrows2.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
						voyagewiseprofitloss.put(String.valueOf(row1.get("voyage_no"))+"-profitloss", 
								String.valueOf(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+
								checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows2.get("sg"))))));
					}
					column++;
				}
				
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(df.format(servicetotal));	
				  servicetotal=0;
				  column++;					  
				  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(df.format(checkDoubleData(emptysubacc.get(String.valueOf(acctrows2.get("sg"))))));	
					  emptyvesselExpenses.put("empty-vesselExpenses", 
								String.valueOf(checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses"))+
								checkDoubleData(emptysubacc.get(String.valueOf(acctrows2.get("sg"))))));
					  if(String.valueOf(acctrows2.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
						  emptyprofitloss.put("empty-profitloss", 
									String.valueOf(checkDoubleData(emptyprofitloss.get("empty-profitloss"))+
									checkDoubleData(emptysubacc.get(String.valueOf(acctrows2.get("sg"))))));
						   
						}
					  
					  column++;
				  }
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(subtotalaccountheadamt);	
				  subtotalaccountheadamt=0;
				  
				  rowcount++;
				  
				    row13 = excelSheet.createRow(rowcount++);
					cell0 = row13.createCell(0);
			    	cell0.setCellStyle(subaccounthead);
					cell0.setCellValue(String.valueOf(acctrows1.get("sub_group_acct_name")));	
			}
			

			Row row13 = excelSheet.createRow(rowcount++);	
			cell0 = row13.createCell(0);
	    	cell0.setCellStyle(my_style2);
			cell0.setCellValue(String.valueOf(acctrows1.get("ah")) +"-"+String.valueOf(acctrows1.get("acct_head_name")));	
			column=1;
			double totalaccountheadamt=0; 
			for (int i=0;i<rows.size();i++) {
				Map<String, Object> row1   =rows.get(i);
				Map<String, Object> row2   = null;
				if(i!=0){
					 row2   =rows.get(i-1);	
				}
				if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(my_style3);
					  cell0.setCellValue(df.format(servicetotal));	
					  servicetotal=0;
					  column++;
				}	
			    cell0 = row13.createCell(column);
			    cell0.setCellStyle(my_style3);
				cell0.setCellValue(df.format(checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))))));	
				servicetotal=servicetotal+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));	
				totalaccountheadamt=totalaccountheadamt+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));
				subtotalaccountheadamt=subtotalaccountheadamt+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));
				grandtotal=grandtotal+checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))));
				
				voyagewisesubacc.put(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg")),
						String.valueOf(checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))+
						checkDoubleData(voyagewiseacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("ah"))))));

				column++;
				
			}
			
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(my_style3);
			  cell0.setCellValue(servicetotal);	
			  servicetotal=0;
			  column++;					  
			  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(df.format(checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))))));	
				  totalaccountheadamt=totalaccountheadamt+checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))));
				  subtotalaccountheadamt=subtotalaccountheadamt+checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))));
				  grandtotal=grandtotal+checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))));
				  
				  emptysubacc.put(String.valueOf(acctrows1.get("sg")), String.valueOf(checkDoubleData(emptyacc.get(String.valueOf(acctrows1.get("ah"))))+
							checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));
				  
				  column++;
			  }
			  
			  cell0 = row13.createCell(column);
			  cell0.setCellStyle(subamounthead);
			  cell0.setCellValue(totalaccountheadamt);
			  totalaccountheadamt=0;
			  
			  
			  if(a==acctrows.size()-1){
				  rowcount++;
				    row13 = excelSheet.createRow(rowcount++);
					cell0 = row13.createCell(0);
			    	cell0.setCellStyle(subamounthead);
					cell0.setCellValue("");	
					column=1;
					for (int i=0;i<rows.size();i++) {
						Map<String, Object> row1   =rows.get(i);
						Map<String, Object> row2   = null;
						if(i!=0){
							 row2   =rows.get(i-1);	
						}
						if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){								
							  cell0 = row13.createCell(column);
							  cell0.setCellStyle(subamounthead);
							  cell0.setCellValue(df.format(servicetotal));	
							  servicetotal=0;
							  column++;
						}	
					    cell0 = row13.createCell(column);
					    cell0.setCellStyle(subamounthead);
						cell0.setCellValue(df.format(checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))));	
						servicetotal=servicetotal+checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))));
						vesselExpenses.put(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses", 
								String.valueOf(checkDoubleData(vesselExpenses.get(String.valueOf(row1.get("voyage_no"))+"-vesselExpenses"))+
								checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))));
						
						if(String.valueOf(acctrows1.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
							voyagewiseprofitloss.put(String.valueOf(row1.get("voyage_no"))+"-profitloss", 
									String.valueOf(checkDoubleData(voyagewiseprofitloss.get(String.valueOf(row1.get("voyage_no"))+"-profitloss"))+
									checkDoubleData(voyagewisesubacc.get(String.valueOf(row1.get("voyage_no"))+"-"+String.valueOf(acctrows1.get("sg"))))));
						}
						column++;
					}
					
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(df.format(servicetotal));	
					  servicetotal=0;
					  column++;					  
					  if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {						  
						  cell0 = row13.createCell(column);
						  cell0.setCellStyle(subamounthead);
						  cell0.setCellValue(df.format(checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));	
						  emptyvesselExpenses.put("empty-vesselExpenses", 
									String.valueOf(checkDoubleData(emptyvesselExpenses.get("empty-vesselExpenses"))+
									checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));
						  if(String.valueOf(acctrows1.get("sg")).startsWith("VESSEL OPERATING REVENUE")){
							  emptyprofitloss.put("empty-profitloss", 
										String.valueOf(checkDoubleData(emptyprofitloss.get("empty-profitloss"))+
										checkDoubleData(emptysubacc.get(String.valueOf(acctrows1.get("sg"))))));
							   
							}
						  
						  column++;
					  }
					  cell0 = row13.createCell(column);
					  cell0.setCellStyle(subamounthead);
					  cell0.setCellValue(subtotalaccountheadamt);	
					  subtotalaccountheadamt=0;
					  
					  rowcount++;						
				
			  }
	 	  
				
			
		  
		}
	 
		  
	   Row  row13 = excelSheet.createRow(rowcount++);
		  cell0 = row13.createCell(0);
    	cell0.setCellStyle(subamounthead);
		cell0.setCellValue("GRAND TOTAL");
		
		
		  cell0 = row13.createCell(column);
		  cell0.setCellStyle(subamounthead);
		  cell0.setCellValue(df.format(grandtotal));	
		  subtotalaccountheadamt=0;		
		
		
		for (int i=0; i<5000000; i++){
			excelSheet.autoSizeColumn(i);
			}
	return true;
		 
	
	}

	public boolean nonvesselopearting(HashMap map,XSSFWorkbook  workbook, OperatingExpensesBean expensesBean) {
		DecimalFormat df = new DecimalFormat("#.##");
		  map = operatingExpensesDAO.getNonVesselMonthlyPerFormance(expensesBean); 

		List<String> dateList = (List<String>) map.get("dateList"); 
		List<Map<String, Object>> acctrows = (List<Map<String, Object>>) map.get("nonvesaccountList");
		 
		 
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_LEFT);
		my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		
		
		XSSFCellStyle subaccounthead = workbook.createCellStyle();
		subaccounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		subaccounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		subaccounthead.setAlignment(my_style.ALIGN_LEFT);
		subaccounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
		subaccounthead.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font2.setFontHeightInPoints((short) 10);
		subaccounthead.setFont(font2);
		
		
		XSSFCellStyle subamounthead = workbook.createCellStyle();
		subamounthead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		subamounthead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		subamounthead.setAlignment(my_style.ALIGN_RIGHT);
		subamounthead.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
		subamounthead.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);
		subamounthead.setFont(font3);
		
		
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);		
	  		 
		XSSFSheet excelSheet = workbook.createSheet("NON-OPERATING INCOME_EXP REPORT");
		
		

		Row row01 = excelSheet.createRow((short) 1);
		Row row02 = excelSheet.createRow((short) 2);
		Row row03 = excelSheet.createRow((short) 3);
		Row row04 = excelSheet.createRow((short) 4);
		Row row05 = excelSheet.createRow((short) 5); 
		
		
		Cell cell10 = row01.createCell(0);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("Marsa Liner Shipping LLC");

		Cell cell11 = row02.createCell(0);
		cell11.setCellStyle(my_style1);
		cell11.setCellValue("NON-OPERATING INCOME & EXPENSES REPORT");

		Cell cell12 = row03.createCell(0);
		cell12.setCellStyle(my_style1);
		cell12.setCellValue("IN USD");

		Cell cell13 = row04.createCell(0);
		cell13.setCellStyle(my_style1);
		cell13.setCellValue("REPORTED GENERATED DATE:");
		
		Cell cell14 = row05.createCell(0);
		cell14.setCellStyle(my_style1);
		cell14.setCellValue("FROM DATE:");
		 
		
     	Row row7 = excelSheet.createRow((short) 7);
		Row row8 = excelSheet.createRow((short) 8);
		Row row9 = excelSheet.createRow((short) 9);
		Row row10 = excelSheet.createRow((short) 10);
		Row row11 = excelSheet.createRow((short) 11); 
		Row row012 = excelSheet.createRow((short) 12); 
		Row row013 = excelSheet.createRow((short) 13); 
		Row row014 = excelSheet.createRow((short) 14); 
		
		row7.setHeight((short) 350);
		row8.setHeight((short) 350);
		row9.setHeight((short) 350);
		row10.setHeight((short) 350);
		
		
		Cell cell0 = row7.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("FROM DATE:");

		Cell cell1 = row8.createCell(0);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("TO DATE:");

		Cell cell2 = row9.createCell(0);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("YEAR/PERIOD:");

		Cell cell3 = row10.createCell(0);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("DESCRIPTIONS:");
		 
		
        int column=1;
   	 if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {
			
		for (int i=0;i<dateList.size();i++) {
			String date   =dateList.get(i);			 
		 			
		 
				
				cell0 = row7.createCell(column);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue("");

				cell1 = row8.createCell(column);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				cell2 = row9.createCell(column);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(CommonUtil.checkEmptyString(String.valueOf(date)));

				cell3 = row10.createCell(column);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue("");
				
				column++;		 
		 	
			}
   	 }else{

			cell0 = row7.createCell(column);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue("");

			cell1 = row8.createCell(column);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("");

			cell2 = row9.createCell(column);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("");

			cell3 = row10.createCell(column);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("");
			column++;	
   	 }
			
		 

	 
	
			
			cell0 = row7.createCell(column);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue("");

			cell1 = row8.createCell(column);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("");

			cell2 = row9.createCell(column);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("");

			cell3 = row10.createCell(column);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("Total");			
			 
		int rowcount=15; 			 	
		HashMap<String,String> data=  (HashMap<String, String>) map.get("resultdata");
		HashMap<String,String> voyagewisesubacc=new HashMap<>();
		      
		      column=1;
		      double subtotalaccountheadamt=0; 
		      double grandtotal=0;
		for (int a=0;a<acctrows.size();a++) {
			double servicetotal=0;
			Map<String, Object> acctrows1   =acctrows.get(a);
			Map<String, Object> acctrows2 =a!=0?acctrows.get(a-1):null;
			
			if(a==0){
			Row row13 = excelSheet.createRow(rowcount++);
			cell0 = row13.createCell(0);
	    	cell0.setCellStyle(subaccounthead);
			cell0.setCellValue(String.valueOf(acctrows1.get("sub_group_acct_name")));				
			}
			double totalaccountheadamt=0; 
			if(acctrows2!=null && !CommonUtil.checkEmptyString(String.valueOf(acctrows2.get("sg"))).equals(CommonUtil.checkEmptyString(String.valueOf(acctrows1.get("sg"))))){
				rowcount++;
				Row row13 = excelSheet.createRow(rowcount++);
				cell0 = row13.createCell(0);
		    	cell0.setCellStyle(subamounthead);
				cell0.setCellValue("");	
				column=1;
				
				 if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {
				for (int i=0;i<dateList.size();i++) {
			 
				    cell0 = row13.createCell(column);
				    cell0.setCellStyle(subamounthead);
					cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(voyagewisesubacc.get(dateList.get(i)+"-"+String.valueOf(acctrows2.get("sg")))))));
					totalaccountheadamt=totalaccountheadamt+checkDoubleData(df.format(checkDoubleData(voyagewisesubacc.get(dateList.get(i)+"-"+String.valueOf(acctrows2.get("sg"))))));			
				   column++;
				}
				 }else{
					 cell0 = row13.createCell(column);
					    cell0.setCellStyle(subamounthead);
						cell0.setCellValue(df.format(checkDoubleData(String.valueOf(voyagewisesubacc.get(acctrows2.get("sg"))))));
						totalaccountheadamt=totalaccountheadamt+checkDoubleData(df.format(checkDoubleData(String.valueOf(voyagewisesubacc.get(acctrows2.get("sg"))))));
					   column++;
				 }
			   
				 cell0 = row13.createCell(column);
				    cell0.setCellStyle(subamounthead);
					cell0.setCellValue(checkDoubleData(df.format(totalaccountheadamt)));
					totalaccountheadamt=0;
				  
					
				  rowcount++;				  
				    row13 = excelSheet.createRow(rowcount++);
					cell0 = row13.createCell(0);
			    	cell0.setCellStyle(subaccounthead);
					cell0.setCellValue(String.valueOf(acctrows1.get("sub_group_acct_name")));	
			}
			

			Row row13 = excelSheet.createRow(rowcount++);	
			cell0 = row13.createCell(0);
	    	cell0.setCellStyle(my_style2);
			cell0.setCellValue(String.valueOf(acctrows1.get("ah")) +"-"+String.valueOf(acctrows1.get("acct_head_name")));	
			column=1;
		
			 if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {
					for (int i=0;i<dateList.size();i++) {			 
						
						  cell0 = row13.createCell(column);
						    cell0.setCellStyle(my_style3);
							cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(data.get(String.valueOf(dateList.get(i))+"-"+String.valueOf(acctrows1.get("ah"))))))));
							voyagewisesubacc.put(String.valueOf(dateList.get(i)+"-"+acctrows1.get("sg")), String.valueOf(checkDoubleData(String.valueOf(data.get(dateList.get(i)+"-"+acctrows1.get("ah"))))+
									 checkDoubleData(String.valueOf(voyagewisesubacc.get(dateList.get(i)+"-"+acctrows1.get("sg"))))));
							grandtotal=grandtotal+checkDoubleData(String.valueOf(data.get(String.valueOf(dateList.get(i))+"-"+String.valueOf(acctrows1.get("ah")))));
							totalaccountheadamt=totalaccountheadamt+checkDoubleData(String.valueOf(data.get(String.valueOf(dateList.get(i))+"-"+String.valueOf(acctrows1.get("ah")))));
					   column++;
					}
					}else{
						 cell0 = row13.createCell(column);
						    cell0.setCellStyle(my_style3);
							cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(data.get(acctrows1.get("ah")))))));
							voyagewisesubacc.put(String.valueOf(acctrows1.get("sg")), String.valueOf(checkDoubleData(String.valueOf(data.get(acctrows1.get("ah"))))+
									 checkDoubleData(String.valueOf(voyagewisesubacc.get(acctrows1.get("sg"))))));
							grandtotal=grandtotal+checkDoubleData(String.valueOf(data.get(acctrows1.get("ah"))));
							totalaccountheadamt=totalaccountheadamt+checkDoubleData(String.valueOf(data.get(acctrows1.get("ah"))));
					   column++;
					}
					
					
			 cell0 = row13.createCell(column);
			    cell0.setCellStyle(subamounthead);
				cell0.setCellValue(checkDoubleData(df.format(totalaccountheadamt)));
				totalaccountheadamt=0;
			  
			  if(a==acctrows.size()-1){
				  
				  rowcount++;
					  row13 = excelSheet.createRow(rowcount++);
					cell0 = row13.createCell(0);
			    	cell0.setCellStyle(subamounthead);
					cell0.setCellValue("");	
					column=1;
					 if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {
					for (int i=0;i<dateList.size();i++) {
				 
					    cell0 = row13.createCell(column);
					    cell0.setCellStyle(subamounthead);
						cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(voyagewisesubacc.get(dateList.get(i)+"-"+String.valueOf(acctrows1.get("sg")))))));
						totalaccountheadamt=totalaccountheadamt+	checkDoubleData(df.format(checkDoubleData(voyagewisesubacc.get(dateList.get(i)+"-"+String.valueOf(acctrows1.get("sg"))))));	
					   column++;
					}
					 }else{
						 cell0 = row13.createCell(column);
						    cell0.setCellStyle(subamounthead);
							cell0.setCellValue(checkDoubleData(df.format(checkDoubleData(String.valueOf(voyagewisesubacc.get(acctrows1.get("sg")))))));
							totalaccountheadamt=totalaccountheadamt+checkDoubleData(df.format(checkDoubleData(String.valueOf(voyagewisesubacc.get(acctrows1.get("sg"))))));
										
						   column++;
					 }
				   
					  cell0 = row13.createCell(column);
					    cell0.setCellStyle(subamounthead);
						cell0.setCellValue(checkDoubleData(df.format(totalaccountheadamt)));
						totalaccountheadamt=0;
					  }
			
	             	}
				 
					  rowcount++;						
			 
					  UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

						 
					//  if(userDetails.getUserId().equals("M001")){
					
		  
	   Row  row13 = excelSheet.createRow(rowcount++);
		  cell0 = row13.createCell(0);
    	cell0.setCellStyle(subamounthead);
		cell0.setCellValue("GRAND TOTAL");
		
		
		  cell0 = row13.createCell(column);
		  cell0.setCellStyle(subamounthead);
		  cell0.setCellValue(checkDoubleData(df.format(grandtotal)));	
		  subtotalaccountheadamt=0;		
		
					//  }
		for (int i=0; i<50000; i++){
			excelSheet.autoSizeColumn(i);
			}
	return true;
		 
	}
	public int calculateProfitloss(String text,XSSFSheet excelSheet,int rowcount,XSSFCellStyle subamounthead,List<Map<String, Object>> rows,Map<String,String> totalaccountpost,Map<String,String> profitloss){
		double servicetotal=0;		
		int column=1;
		Row row13 = excelSheet.createRow(rowcount++);	
		Cell cell0 = row13.createCell(0);
		  cell0.setCellStyle(subamounthead);
		  cell0.setCellValue(text);	
		for (int i=0;i<rows.size();i++) {
			Map<String, Object> row1   =rows.get(i);
			Map<String, Object> row2   = null;
			if(i!=0){
				 row2   =rows.get(i-1);	
			}
			if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){	
				
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(servicetotal);	
				servicetotal=0;
				column++;
			}
				
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(checkDoubleData(totalaccountpost.get(String.valueOf(row1.get("voyage_no"))))-checkDoubleData(profitloss.get(String.valueOf(row1.get("voyage_no")))));	
				servicetotal=servicetotal+(checkDoubleData(totalaccountpost.get(String.valueOf(row1.get("voyage_no"))))-checkDoubleData(profitloss.get(String.valueOf(row1.get("voyage_no"))))); 
			 
			
			 
			
			column++;
		}
		  cell0 = row13.createCell(column);
		cell0.setCellStyle(subamounthead);
		cell0.setCellValue(servicetotal);		
		servicetotal=0;
	
		return rowcount;
	}
	public int calculateSubTotal(String text,XSSFSheet excelSheet,int rowcount,XSSFCellStyle subamounthead,List<Map<String, Object>> rows,Map<String,String> accountpost,Map<String,String> totalaccountpost,String voyagetran){
		double servicetotal=0;		
		int column=1;
		Row row13 = excelSheet.createRow(rowcount++);	
		Cell cell0 = row13.createCell(0);
		  cell0.setCellStyle(subamounthead);
		  cell0.setCellValue(text);	
		for (int i=0;i<rows.size();i++) {
			Map<String, Object> row1   =rows.get(i);
			Map<String, Object> row2   = null;
			if(i!=0){
				 row2   =rows.get(i-1);	
			}
			 if(i!=0 && !String.valueOf(row2.get("sector_id")).equals(String.valueOf(row1.get("sector_id")))){	
					
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(servicetotal);	
				servicetotal=0;
				column++;
			}	
				  cell0 = row13.createCell(column);
				  cell0.setCellStyle(subamounthead);
				  cell0.setCellValue(checkDoubleData(accountpost.get(String.valueOf(row1.get("voyage_no")))));	
				servicetotal=servicetotal+checkDoubleData(accountpost.get(String.valueOf(row1.get("voyage_no"))));			 
				totalaccountpost.put(String.valueOf(row1.get("voyage_no")), String.valueOf(checkDoubleData(totalaccountpost.get(String.valueOf(row1.get("voyage_no"))))
						+checkDoubleData(accountpost.get(String.valueOf(row1.get("voyage_no"))))))	;
				
			
			 
			
			column++;
		}
		  cell0 = row13.createCell(column);
		cell0.setCellStyle(subamounthead);
		cell0.setCellValue(servicetotal);		
		servicetotal=0;
		column++;
		  cell0 = row13.createCell(column);
			cell0.setCellStyle(subamounthead);
			cell0.setCellValue(checkDoubleData(accountpost.get("emptyvoyage"+voyagetran)));		
	
		
		column++;
		  cell0 = row13.createCell(column);
			cell0.setCellStyle(subamounthead);
			cell0.setCellValue(checkDoubleData(accountpost.get(voyagetran)));		
	
		return rowcount;
	}
	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 :Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}
	@Override
	public boolean exportExcel(String sFilePath, OperatingExpensesBean expensesBean) {

		String accountNo = "";
		List<OperatingExpensesBean> mainList = operatingExpensesDAO.getMainReport(expensesBean);
		for (OperatingExpensesBean bean : mainList) {
			if (mainList.size() > 1) {
				accountNo += "'" + bean.getAccountNo() + "',";
			} else {
				accountNo = bean.getAccountNo();
			}
		}
		if (mainList.size() > 1)
			accountNo = accountNo.substring(0, accountNo.length() - 1);
		expensesBean.setAccountNo(accountNo);
		List<OperatingExpensesBean> subList = operatingExpensesDAO.getSubReport(expensesBean);
		
		String Formcode = "F3435";
		String Exporttype=".xlsx";
		String ExportName="OperatingExpenses";
		
		try {
			// Blank workbook
			XSSFWorkbook  workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			my_style.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			my_style1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			Font font2 = workbook.createFont();
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style3.setFont(font2);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Operating Expenses");
			//HSSFSheet excelSheet = workbook.createSheet("Operating Expenses");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, mainList, subList, my_style1, my_style2, my_style3);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3435","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}

	public void setExcelMainHeader(XSSFSheet excelSheet,XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Operating Income/Expenses");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {
			int count = 0;

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(count++);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(count++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Voucher Date");

			Cell cell2 = row.createCell(count++);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Voucher No");

			Cell cell3 = row.createCell(count++);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Account Head");
			
			Cell cell4 = row.createCell(count++);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Payer Name");

			Cell cell5 = row.createCell(count++);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Voyage");

			Cell cell6 = row.createCell(count++);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Vessel");
			
			Cell cell67 = row.createCell(count++);
			cell67.setCellStyle(my_style1);
			cell67.setCellValue("Pol");
			
			Cell cell68 = row.createCell(count++);
			cell68.setCellStyle(my_style1);
			cell68.setCellValue("Pod");

			Cell cell7 = row.createCell(count++);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("USD Debit");
			
			Cell cell8 = row.createCell(count++);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("USD Credit");
			
			Cell cell9 = row.createCell(count++);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Balance");
			
			Cell cellDrAed = row.createCell(count++);
			cellDrAed.setCellStyle(my_style1);
			cellDrAed.setCellValue("AED Debit");
			
			Cell cell8CrAed = row.createCell(count++);
			cell8CrAed.setCellStyle(my_style1);
			cell8CrAed.setCellValue("AED Credit");

			Cell cell9Bal = row.createCell(count++);
			cell9Bal.setCellStyle(my_style1);
			cell9Bal.setCellValue("Balance AED");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(XSSFSheet excelSheet, List<OperatingExpensesBean> mainList, List<OperatingExpensesBean> subList,
			XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0, dTotalDebitAmtAed = 0.0, dTotalCreditAmtAed = 0.0;
		try {

			for (OperatingExpensesBean objMain : mainList) {
				Row row = excelSheet.createRow(record++);
				for (int i = 0; i < 15; i++) {
					excelSheet.autoSizeColumn(i);
				}

				int colIndex = 0;
				
				// Sl #
				Cell cell0 = row.createCell(colIndex++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);
				
				// Voucher Date (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);
				
				// Voucher No (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);
				
				// Account Head
				Cell cell1 = row.createCell(colIndex++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objMain.getAccountName()));
				
				// Payer Name (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);
				
				// Voyage (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);
				
				// Vessel (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);
				
				// Pol (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);
				
				// Pod (empty for main row)
				row.createCell(colIndex++).setCellStyle(my_style2);

				// USD Debit
				Cell cell4 = row.createCell(colIndex++);
				cell4.setCellStyle(my_style3);
				cell4.setCellValue(objMain.getUsdDebit());
				dTotalDebitAmt = dTotalDebitAmt + objMain.getUsdDebit();

				// USD Credit
				Cell cell5 = row.createCell(colIndex++);
				cell5.setCellStyle(my_style3);
				cell5.setCellValue(objMain.getUsdCredit());
				dTotalCreditAmt = dTotalCreditAmt + objMain.getUsdCredit();
				
				// Balance
				Cell cell8 = row.createCell(colIndex++);
				cell8.setCellStyle(my_style3);
				cell8.setCellValue(objMain.getBalance());
				
				// AED Debit
				Cell cell4DrAed = row.createCell(colIndex++);
				cell4DrAed.setCellStyle(my_style3);
				cell4DrAed.setCellValue(objMain.getdebitAed());
				dTotalDebitAmtAed = dTotalDebitAmtAed + objMain.getdebitAed();

				// AED Credit
				Cell cell5CrAed = row.createCell(colIndex++);
				cell5CrAed.setCellStyle(my_style3);
				cell5CrAed.setCellValue(objMain.getcreditAed());
				dTotalCreditAmtAed = dTotalCreditAmtAed + objMain.getcreditAed();
				
				// Balance AED
				Cell cell8balAed = row.createCell(colIndex++);
				cell8balAed.setCellStyle(my_style3);
				cell8balAed.setCellValue(objMain.getBalanceAed());
				 
				firstRow = record;

				if (subList.size() > 0) {
					for (OperatingExpensesBean objSub : subList) {
						if (objMain.getAccountNo().equalsIgnoreCase(objSub.getAccountNo())) {
							Row rowsg = excelSheet.createRow(record++);
							
							int subColIndex = 0;
							
							// Sl #
							Cell cellsg0 = rowsg.createCell(subColIndex++);
							cellsg0.setCellStyle(my_style2);
							cellsg0.setCellValue(sno++);

							// Voucher Date
							Cell cellsg1 = rowsg.createCell(subColIndex++);
							cellsg1.setCellStyle(my_style2);
							cellsg1.setCellValue(checkNullValue(objSub.getVoucherDate()));

							// Voucher No
							Cell cellsg2 = rowsg.createCell(subColIndex++);
							cellsg2.setCellStyle(my_style2);
							cellsg2.setCellValue(checkNullValue(objSub.getVoucherNo()));
							
							// Account Head (Description)
							Cell cellsg3 = rowsg.createCell(subColIndex++);
							cellsg3.setCellStyle(my_style2);
							cellsg3.setCellValue(checkNullValue(objSub.getDescription()));
							
							// Payer Name
							Cell cellsg4 = rowsg.createCell(subColIndex++);
							cellsg4.setCellStyle(my_style2);
							cellsg4.setCellValue(checkNullValue(objSub.getPayerName()));

							// Voyage
							Cell cellsg5 = rowsg.createCell(subColIndex++);
							cellsg5.setCellStyle(my_style2);
							cellsg5.setCellValue(objSub.getVoyageId());

							// Vessel
							Cell cellsg6 = rowsg.createCell(subColIndex++);
							cellsg6.setCellStyle(my_style2);
							cellsg6.setCellValue(objSub.getVesselCode());
							
							// Pol
							Cell cellsg67 = rowsg.createCell(subColIndex++);
							cellsg67.setCellStyle(my_style2);
							cellsg67.setCellValue(objSub.getPol());
							
							// Pod
							Cell cellsg69 = rowsg.createCell(subColIndex++);
							cellsg69.setCellStyle(my_style2);
							cellsg69.setCellValue(objSub.getPod());

							// USD Debit
							Cell cellsg7 = rowsg.createCell(subColIndex++);
							cellsg7.setCellStyle(my_style2);
							cellsg7.setCellValue(objSub.getUsdDebit());
							
							// USD Credit
							Cell cellsg8 = rowsg.createCell(subColIndex++);
							cellsg8.setCellStyle(my_style2);
							cellsg8.setCellValue(objSub.getUsdCredit());
							
							// Balance (empty for sub rows)
							rowsg.createCell(subColIndex++).setCellStyle(my_style2);
							
							// AED Debit
							Cell cellsg7DrAed = rowsg.createCell(subColIndex++);
							cellsg7DrAed.setCellStyle(my_style2);
							cellsg7DrAed.setCellValue(objSub.getdebitAed());
							
							// AED Credit
							Cell cellsg8CrAed = rowsg.createCell(subColIndex++);
							cellsg8CrAed.setCellStyle(my_style2);
							cellsg8CrAed.setCellValue(objSub.getcreditAed());
							
							// Balance AED (empty for sub rows)
							rowsg.createCell(subColIndex++).setCellStyle(my_style2);
						}
					}
				}
				
				lastRow = record;
				excelSheet.groupRow(firstRow, lastRow);
				excelSheet.setRowGroupCollapsed(firstRow, true);
			}

			// Create total row
			Row rowTotal = excelSheet.createRow(record++);
			
			int totalColIndex = 0;
			
			// Sl # (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			// Voucher Date (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			// Voucher No (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			
			// Account Head - "Total"
			Cell cellah1 = rowTotal.createCell(totalColIndex++);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");
			
			// Payer Name (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			// Voyage (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			// Vessel (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			// Pol (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			// Pod (empty)
			rowTotal.createCell(totalColIndex++).setCellStyle(my_style1);
			
			// USD Debit Total
			Cell cellah7 = rowTotal.createCell(totalColIndex++);
			cellah7.setCellStyle(my_style1);
			cellah7.setCellValue(dTotalDebitAmt);
			
			// USD Credit Total
			Cell cellah8 = rowTotal.createCell(totalColIndex++);
			cellah8.setCellStyle(my_style1);
			cellah8.setCellValue(dTotalCreditAmt);
			
			// Balance Total
			Cell cellah9 = rowTotal.createCell(totalColIndex++);
			cellah9.setCellStyle(my_style1);
			cellah9.setCellValue(dTotalDebitAmt - dTotalCreditAmt);
			
			// AED Debit Total
			Cell cellah7DrAed = rowTotal.createCell(totalColIndex++);
			cellah7DrAed.setCellStyle(my_style1);
			cellah7DrAed.setCellValue(dTotalDebitAmtAed);
			
			// AED Credit Total
			Cell cellah8CrAed = rowTotal.createCell(totalColIndex++);
			cellah8CrAed.setCellStyle(my_style1);
			cellah8CrAed.setCellValue(dTotalCreditAmtAed);
			
			// Balance AED Total
			Cell cellah9balAed = rowTotal.createCell(totalColIndex++);
			cellah9balAed.setCellStyle(my_style1);
			cellah9balAed.setCellValue(dTotalDebitAmtAed - dTotalCreditAmtAed);
			  
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcel(XSSFWorkbook myWorkBook, String path) {
		//path = "/home/paragon-anandan/Downloads/Anandh/2017/billofladding";
		String sOutFile = "C:/Users/SJK/Desktop/home" + "/operatingExpenses.xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			url = path + "/operatingExpenses.xlsx";
			fileOut = new FileOutputStream(url);
			myWorkBook.write(fileOut);
			System.out.println("path"+ path);
			url = path + "/operatingExpenses.xlsx";
			System.out.println(url);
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
	private String writeExcel(XSSFWorkbook myWorkBook, String path,String filename) {
		//path = "/home/paragon-anandan/Downloads/Anandh/2017/billofladding";
		String sOutFile = "C:/Users/SJK/Desktop/home" + "/"+filename+".xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			url = path + "/"+filename+".xlsx";
			fileOut = new FileOutputStream(url);
			myWorkBook.write(fileOut);
			System.out.println("path"+ path);
			url = path + "/"+filename+".xlsx";
			System.out.println(url);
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

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public List<SelectivityBean> getGroupHeadList() {
		// TODO Auto-generated method stub
		return operatingExpensesDAO.getGroupHeadList();
	}

}
