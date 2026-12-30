package com.feedertech.master.territory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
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
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;





@Service
public class TerritorySeriviceImp implements TerritoryService {

	@Autowired
	TerritoryDAO TerritoryDAO;

	@Override
	public TerritoryResultBean insertTerritory(TerritoryBean bean) {
		
		return TerritoryDAO.insertTerritory(bean);
	}

	@Override
	public TerritoryResultBean getList(TerritoryBean bean) {
		
		return TerritoryDAO.getList(bean);
	}

	@Override
	public TerritoryResultBean edit(String territoryCode) {
		
		return TerritoryDAO.edit(territoryCode);
	}

	@Override
	public TerritoryResultBean delete(String territoryCode) {
		
		return TerritoryDAO.delete(territoryCode);
	}
	
	@Override
	public TerritoryResultBean delete1(String territoryPerson, String territoryCode) {
		
		return TerritoryDAO.delete1(territoryPerson, territoryCode);
	}

	@Override
	public TerritoryResultBean update(TerritoryBean bean) {
		
		return TerritoryDAO.update(bean);
	}

	@Override
	public TerritoryResultBean changesalesperson(TerritoryBean bean) {
		
		return TerritoryDAO.changesalesperson(bean);
	}

	@Override
	public List<TerritoryBean> getTerritoryList(String territoryHead) {
		
		return TerritoryDAO.getTerritoryList(territoryHead);
	}

	@Override
	public List<TerritoryBean> getTerritoryHead(String region) {
		
		return TerritoryDAO.getTerritoryHead(region);
	}

	@Override
	public List<TerritoryBean> getTerritorySales(String territoryCode) {
		
		return TerritoryDAO.getTerritorySales(territoryCode);
	}

	@Override
	public List<TerritoryBean> getSalesPerson(String salesPerson,String year,String month,String territoryCode,String type,String location) {
		
		return TerritoryDAO.getSalesPerson(salesPerson,year,month,territoryCode,  type,location);
	}

	@Override
	public List<TerritoryBean> getSalesPersonInactiveCust(String salesPerson,String year,String month,String territoryCode,String type) {
		
		return TerritoryDAO.getSalesPersonInactiveCust(salesPerson,year,month,territoryCode,  type);
	}
	
	@Override
	public List<SelectivityBean> countryList(String region) {
		
		return TerritoryDAO.countryList(region);

	}

	@Override
	public List<SelectivityBean> territoryList(String country) {
		
		return TerritoryDAO.territoryList(country);
	}

	@Override
	public TerritoryResultBean meetingDetails(String customerCode) {
		
		return TerritoryDAO.meetingDetails(customerCode);
	}
	
	@Override
	public TerritoryResultBean getTerritoryCode(String location) {
		
		return TerritoryDAO.getTerritoryCode(location);
	}
	
	@Override
	public TerritoryResultBean getLocationCategory(String location) {
		
		return TerritoryDAO.getLocationCategory(location);
	}

	@Override
	public TerritoryResultBean salesPersonlist() {
		
		return TerritoryDAO.salesPersonlist();
	}

	@Override
	public List<SelectivityBean> portList(String country) {
		
		return TerritoryDAO.portList(country);
	}

	@Override
	public List<SelectivityBean> containercountryList(String region) {
		
		return TerritoryDAO.containercountryList(region);
	}
	
	@Override
	public List<SelectivityBean> budgetComparisonCountry(String region) {
		
		return TerritoryDAO.budgetComparisonCountry(region);
	}

	@Override
	public List<TerritoryBean> getTerritoryHeadCoun(String country ,String region) {
 		return TerritoryDAO.getTerritoryHeadCoun(country,region);
	}

	@Override
	public List<TerritoryBean> getTerritoryCodeHead(String terriCode) {
		
		return TerritoryDAO.getTerritoryCodeHead(terriCode);
	}

	@Override
	public List<TerritoryBean> custListSalesPers(String salesPerson) {
		
		return TerritoryDAO.custListSalesPers(salesPerson);
	}
	
	

	@Override
	public boolean ExportExcel(TerritoryBean bean, String exportFilesPath) throws Exception {
		
		TerritoryBean result =  new TerritoryBean();
		
		result = TerritoryDAO.getExcelDetails (bean);
		
		
		try {
			// Blank workbook
			XSSFWorkbook workbook = new XSSFWorkbook();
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
		// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		
		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style6 = workbook.createCellStyle();
		my_style6.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style6.setAlignment(my_style.ALIGN_CENTER);
		my_style6.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style6.setFillPattern(my_style.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style7 = workbook.createCellStyle();
		my_style7.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style7.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style7.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style7.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style7.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style7.setAlignment(my_style.ALIGN_CENTER);
		my_style7.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style7.setFillPattern(my_style.SOLID_FOREGROUND);
		
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		my_style5.setFont(font1);
		my_style6.setFont(font1);
		my_style7.setFont(font1);
		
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
		// Create a blank sheet
		
	 
		XSSFSheet excelSheet = workbook.createSheet(result.getSheetName());
		XSSFSheet excelSheetOutlook = workbook.createSheet(result.getSheetNameOutlook());
		XSSFSheet excelSheet1 = workbook.createSheet(result.getSheetNameInactiveCust());

		// set main header
		setExcelMainHeader(excelSheet, my_style,result,my_style2);
		setExcelMainHeaderOutlook(excelSheetOutlook, my_style,result,my_style2);
		setExcelMainHeaderInactiveCust(excelSheet1, my_style,result,my_style2);
		
		// set header
		setExcelHeader(excelSheet, my_style1, bean);
		setExcelHeaderOutlook(excelSheetOutlook, my_style1, my_style5, my_style6, my_style7,  bean);
		setExcelHeaderInactiveCust(excelSheet1, my_style1, bean);
		
		// set Data
		setExcelRows(excelSheet, result, my_style1, my_style2, my_style3,bean);
		setExcelRowsOutlook(excelSheetOutlook, result, my_style1, my_style2, my_style3,bean);
		setExcelRowsInactiveCust(excelSheet1, result, my_style1, my_style2, my_style3);
		
		 

		// export excell
		String sFileUrl = writeExcel(workbook, exportFilesPath);

}catch (Exception e) {
	e.printStackTrace();		
  		}
		
		return true;
	}

	private String writeExcel(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/Territory_Backsheet.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "Territory_Backsheet.xlsx";
}

	private void setExcelRows(XSSFSheet excelSheet, TerritoryBean result, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3,TerritoryBean bean) {
		int record = 3;
 		
		try {
			
			 if(bean.getSizeType().equalsIgnoreCase("Dry")) {
				 
			    for (TerritoryBean obj : result.getExcelDetails()) {
				
				
				
				  if(obj.getDry20() >0 || obj.getDry40() >0) {
					  
					  Row row = excelSheet.createRow( record++);
					  int count = 0;
					  
						Cell cell22 = row.createCell(count++);
						cell22.setCellStyle(my_style2);
						cell22.setCellValue(obj.getSerialno());
								
						Cell cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(obj.getCustomerName());	
						
						Cell cell2 = row.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(obj.getDry20());
							
						Cell cell55 = row.createCell(count++);
						cell55.setCellStyle(my_style2);
						cell55.setCellValue(obj.getDry40());
						
						
						
						Cell cell4 = row.createCell(count++);
						cell4.setCellStyle(my_style2);
						cell4.setCellValue(obj.getTeus());
						
						
						Cell cell5 = row.createCell(count++);
						cell5.setCellStyle(my_style2);
						cell5.setCellValue(obj.getBlcount());
						
						if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
							Cell cell53 = row.createCell(count++);
							cell53.setCellStyle(my_style2);
							cell53.setCellValue( obj.getSalesName());
							
							Cell cell54 = row.createCell(count++);
							cell54.setCellStyle(my_style2);
							cell54.setCellValue( obj.getLocationCode());
							
							Cell cell56 = row.createCell(count++);
							cell56.setCellStyle(my_style2);
							cell56.setCellValue( obj.getTerritoryCode());
							excelSheet.setColumnWidth(13, (int) ((100 * 7) / ((double) 1 / 20)));
							
						}else {
							 Cell cell53 = row.createCell(count++);
							 cell53.setCellStyle(my_style2);
							 cell53.setCellValue("");
									
							 Cell cell54 = row.createCell(count++);
							 cell54.setCellStyle(my_style2);
							 cell54.setCellValue("");
									
							 Cell cell56 = row.createCell(count++);
							 cell56.setCellStyle(my_style2);
							 cell56.setCellValue("");
						}
					 }
			        }
				 }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
					 
				  for (TerritoryBean obj : result.getExcelDetails()) {
					  
					 if(obj.getReefer()>0) {
						 
						 Row row = excelSheet.createRow( record++);
						 int count = 0;
							
							Cell cell22 = row.createCell(count++);
							cell22.setCellStyle(my_style2);
							cell22.setCellValue(obj.getSerialno());
									
							Cell cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(obj.getCustomerName());	
							
							Cell cell3 = row.createCell(count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellValue(obj.getReefer());
							
							Cell cell4 = row.createCell(count++);
							cell4.setCellStyle(my_style2);
							cell4.setCellValue(obj.getTeus());
							
							
							Cell cell5 = row.createCell(count++);
							cell5.setCellStyle(my_style2);
							cell5.setCellValue(obj.getBlcount());
							
							if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
								Cell cell53 = row.createCell(count++);
								cell53.setCellStyle(my_style2);
								cell53.setCellValue( obj.getSalesName());
								
								Cell cell54 = row.createCell(count++);
								cell54.setCellStyle(my_style2);
								cell54.setCellValue( obj.getLocationCode());
								
								Cell cell56 = row.createCell(count++);
								cell56.setCellStyle(my_style2);
								cell56.setCellValue( obj.getTerritoryCode());
								excelSheet.setColumnWidth(13, (int) ((100 * 7) / ((double) 1 / 20)));
								
							}else {
								 Cell cell53 = row.createCell(count++);
								 cell53.setCellStyle(my_style2);
								 cell53.setCellValue("");
										
								 Cell cell54 = row.createCell(count++);
								 cell54.setCellStyle(my_style2);
								 cell54.setCellValue("");
										
								 Cell cell56 = row.createCell(count++);
								 cell56.setCellStyle(my_style2);
								 cell56.setCellValue("");
							}
						 }
				     }
				  }else {
					  
					  for (TerritoryBean obj : result.getExcelDetails()) {
						  
						  Row row = excelSheet.createRow( record++);
							int count = 0;
							
							Cell cell22 = row.createCell(count++);
							cell22.setCellStyle(my_style2);
							cell22.setCellValue(obj.getSerialno());
									
							Cell cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(obj.getCustomerName());	
							
							Cell cell2 = row.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(obj.getDry20());
								
							Cell cell55 = row.createCell(count++);
							cell55.setCellStyle(my_style2);
							cell55.setCellValue(obj.getDry40());
							
							Cell cell3 = row.createCell(count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellValue(obj.getReefer());
							
							Cell cell4 = row.createCell(count++);
							cell4.setCellStyle(my_style2);
							cell4.setCellValue(obj.getTeus());
							
							
							Cell cell5 = row.createCell(count++);
							cell5.setCellStyle(my_style2);
							cell5.setCellValue(obj.getBlcount());
							
							if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
								Cell cell53 = row.createCell(count++);
								cell53.setCellStyle(my_style2);
								cell53.setCellValue( obj.getSalesName());
								
								Cell cell54 = row.createCell(count++);
								cell54.setCellStyle(my_style2);
								cell54.setCellValue( obj.getLocationCode());
								
								Cell cell56 = row.createCell(count++);
								cell56.setCellStyle(my_style2);
								cell56.setCellValue( obj.getTerritoryCode());
								excelSheet.setColumnWidth(13, (int) ((100 * 7) / ((double) 1 / 20)));
								
							}else {
								 Cell cell53 = row.createCell(count++);
								 cell53.setCellStyle(my_style2);
								 cell53.setCellValue("");
										
								 Cell cell54 = row.createCell(count++);
								 cell54.setCellStyle(my_style2);
								 cell54.setCellValue("");
										
								 Cell cell56 = row.createCell(count++);
								 cell56.setCellStyle(my_style2);
								 cell56.setCellValue("");
							}
						  
				     }
				  }
				
				
				
				/*if(result.getTerriFlag().equalsIgnoreCase("true")){
					Cell cell1 = row.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(obj.getCustomerCode());
				}
				*/
				
				/*if(result.getCountryFlag().equalsIgnoreCase("true") || result.getRegionFlag().equalsIgnoreCase("true") ){
					Cell cell1 = row.createCell(count++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(obj.getTerritoryCode());
				}
				*/
				
			
				
			
				
				
				
			/*	if(result.getType().equalsIgnoreCase("Export")){
					Cell cell5 = row.createCell(count++);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(obj.getBlcount());
				}	*/
					
				
			
		
		// Grand Total	
			int dry20 = 0;
			int dry40 = 0;
			int reefer = 0;
			int teus = 0;
			int blCount = 0;
			for (TerritoryBean obj : result.getExcelDetails()) {
				if(obj.getCustomerName().equals("Total")) {
					dry20 += obj.getDry20();
					dry40 +=obj.getDry40();
					reefer +=obj.getReefer();
					teus += obj.getTeus();
					blCount +=obj.getBlcount();
				}
				
			}
			int count = 0;
			Row row = excelSheet.createRow( record++);
			Cell cell22 = row.createCell(count++);
			cell22.setCellStyle(my_style2);
			
			cell22.setCellValue("");
			
			Cell cell53 = row.createCell(count++);
			cell53.setCellStyle(my_style2);
			cell53.setCellValue( "GRAND TOTAL");
			
		if(bean.getSizeType().equalsIgnoreCase("Dry")) {
			Cell cell2 = row.createCell(count++);
			cell2.setCellStyle(my_style2);
			
			cell2.setCellValue(dry20);
			
			Cell cell55 = row.createCell(count++);
			cell55.setCellStyle(my_style2);
			
			cell55.setCellValue(dry40);
			
		}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {	
			
			Cell cell3 = row.createCell(count++);
			cell3.setCellStyle(my_style2);
			
			cell3.setCellValue(reefer);
		}else {
			Cell cell2 = row.createCell(count++);
			cell2.setCellStyle(my_style2);
			
			cell2.setCellValue(dry20);
			
			Cell cell55 = row.createCell(count++);
			cell55.setCellStyle(my_style2);
			
			cell55.setCellValue(dry40);
			
			Cell cell3 = row.createCell(count++);
			cell3.setCellStyle(my_style2);
			
			cell3.setCellValue(reefer);
		}
			Cell cell4 = row.createCell(count++);
			cell4.setCellStyle(my_style2);
			
			cell4.setCellValue(teus);
			
			Cell cell5 = row.createCell(count++);
			cell5.setCellStyle(my_style2);
			
			cell5.setCellValue(blCount);
		
			Cell cell6 = row.createCell(count++);
			cell6.setCellStyle(my_style2);
				
			cell6.setCellValue("");
			
			Cell cell7 = row.createCell(count++);
			cell7.setCellStyle(my_style2);
			
			cell7.setCellValue("");
			
			Cell cell8 = row.createCell(count++);
			cell8.setCellStyle(my_style2);
			
			cell8.setCellValue("");
					
		}catch (Exception e) {
         e.printStackTrace();
            }
 		
	}
	
	
	private void setExcelRowsInactiveCust(XSSFSheet excelSheet1, TerritoryBean result, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 3;
 		
		try {
			
			    for (TerritoryBean obj : result.getExcelDetailsInactiveCust()) {
						  
						  Row row = excelSheet1.createRow( record++);
							int count = 0;
							
							Cell cell22 = row.createCell(count++);
							cell22.setCellStyle(my_style2);
							cell22.setCellValue(obj.getSerialno());
									
							Cell cell = row.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(obj.getCustomerName());	
							
							Cell cell2 = row.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(obj.getDry20());
								
							Cell cell55 = row.createCell(count++);
							cell55.setCellStyle(my_style2);
							cell55.setCellValue(obj.getDry40());
							
							Cell cell3 = row.createCell(count++);
							cell3.setCellStyle(my_style2);
							cell3.setCellValue(obj.getReefer());
							
							Cell cell4 = row.createCell(count++);
							cell4.setCellStyle(my_style2);
							cell4.setCellValue(obj.getTeus());
							
							
							Cell cell5 = row.createCell(count++);
							cell5.setCellStyle(my_style2);
							cell5.setCellValue(obj.getBlcount());
							
							if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
								Cell cell53 = row.createCell(count++);
								cell53.setCellStyle(my_style2);
								cell53.setCellValue( obj.getSalesName());
								
								Cell cell54 = row.createCell(count++);
								cell54.setCellStyle(my_style2);
								cell54.setCellValue( obj.getLocationCode());
								
								Cell cell56 = row.createCell(count++);
								cell56.setCellStyle(my_style2);
								cell56.setCellValue( obj.getTerritoryCode());
								excelSheet1.setColumnWidth(13, (int) ((100 * 7) / ((double) 1 / 20)));
								
							}else {
								 Cell cell53 = row.createCell(count++);
								 cell53.setCellStyle(my_style2);
								 cell53.setCellValue("");
										
								 Cell cell54 = row.createCell(count++);
								 cell54.setCellStyle(my_style2);
								 cell54.setCellValue("");
										
								 Cell cell56 = row.createCell(count++);
								 cell56.setCellStyle(my_style2);
								 cell56.setCellValue("");
							}
						  
				     }
				  
		// Grand Total	
			int dry20 = 0;
			int dry40 = 0;
			int reefer = 0;
			int teus = 0;
			int blCount = 0;
			for (TerritoryBean obj : result.getExcelDetailsInactiveCust()) {
				if(obj.getCustomerName().equals("Total")) {
					dry20 += obj.getDry20();
					dry40 +=obj.getDry40();
					reefer +=obj.getReefer();
					teus += obj.getTeus();
					blCount +=obj.getBlcount();
				}
				
			}
			int count = 0;
			Row row = excelSheet1.createRow( record++);
			Cell cell22 = row.createCell(count++);
			cell22.setCellStyle(my_style2);
			
			cell22.setCellValue("");
			
			Cell cell53 = row.createCell(count++);
			cell53.setCellStyle(my_style2);
			cell53.setCellValue( "GRAND TOTAL");
			
		
			Cell cell2 = row.createCell(count++);
			cell2.setCellStyle(my_style2);
			
			cell2.setCellValue(dry20);
			
			Cell cell55 = row.createCell(count++);
			cell55.setCellStyle(my_style2);
			
			cell55.setCellValue(dry40);
			
			Cell cell3 = row.createCell(count++);
			cell3.setCellStyle(my_style2);
			
			cell3.setCellValue(reefer);
		
			Cell cell4 = row.createCell(count++);
			cell4.setCellStyle(my_style2);
			
			cell4.setCellValue(teus);
			
			Cell cell5 = row.createCell(count++);
			cell5.setCellStyle(my_style2);
			
			cell5.setCellValue(blCount);
		
			Cell cell6 = row.createCell(count++);
			cell6.setCellStyle(my_style2);
				
			cell6.setCellValue("");
			
			Cell cell7 = row.createCell(count++);
			cell7.setCellStyle(my_style2);
			
			cell7.setCellValue("");
			
			Cell cell8 = row.createCell(count++);
			cell8.setCellStyle(my_style2);
			
			cell8.setCellValue("");
					
		}catch (Exception e) {
         e.printStackTrace();
            }
 		
	}
	
	
	private void setExcelRowsOutlook(XSSFSheet excelSheet, TerritoryBean result, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3,TerritoryBean bean) {
		int record = 4;
 		
		try {
			
			
			if(bean.getSizeType().equalsIgnoreCase("Dry")) {
				
				for (TerritoryBean obj : result.getExcelDetails()) {
					
				if(obj.getDry20() >0 || obj.getDry40()>0) {
					
					Row row = excelSheet.createRow( record++);
					int count = 0;
					
					
					Cell cell22 = row.createCell(count++);
					cell22.setCellStyle(my_style2);
					cell22.setCellValue(obj.getSerialno());
							
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(obj.getCustomerName());
				
					Cell cell2 = row.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(obj.getDry20());
					
					Cell cell55 = row.createCell(count++);
					cell55.setCellStyle(my_style2);
					cell55.setCellValue(obj.getDry40());
					
					Cell cell4 = row.createCell(count++);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(obj.getTeus());
					
					
					/*Cell cell5 = row.createCell(count++);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(obj.getBlcount());
					*/
					Cell cell6 = row.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(obj.getDry20out());
					
					Cell cell7 = row.createCell(count++);
					cell7.setCellStyle(my_style2);
					cell7.setCellValue(obj.getDry40out());
					
					
					Cell cell9 = row.createCell(count++);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue(obj.getTeusout());
					
					Cell cell10 = row.createCell(count++);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue(obj.getVarteus());
				
					if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
					Cell cell53 = row.createCell(count++);
					cell53.setCellStyle(my_style2);
					cell53.setCellValue( obj.getSalesName());
					
					Cell cell54 = row.createCell(count++);
					cell54.setCellStyle(my_style2);
					cell54.setCellValue( obj.getLocationCode());
					
					Cell cell56 = row.createCell(count++);
					cell56.setCellStyle(my_style2);
					cell56.setCellValue( obj.getTerritoryCode());
					
						}else {
							Cell cell53 = row.createCell(count++);
							cell53.setCellStyle(my_style2);
							cell53.setCellValue("");
							
							Cell cell54 = row.createCell(count++);
							cell54.setCellStyle(my_style2);
							cell54.setCellValue("");
							
							Cell cell56 = row.createCell(count++);
							cell56.setCellStyle(my_style2);
							cell56.setCellValue("");
						}
				}
			  }
			}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
				
				for (TerritoryBean obj : result.getExcelDetails()) {
					
				if(obj.getReefer() >0) {
					
					Row row = excelSheet.createRow( record++);
					int count = 0;
					
					
					Cell cell22 = row.createCell(count++);
					cell22.setCellStyle(my_style2);
					cell22.setCellValue(obj.getSerialno());
							
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(obj.getCustomerName());
				
					
					
					Cell cell3 = row.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(obj.getReefer());
					
					Cell cell4 = row.createCell(count++);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(obj.getTeus());
					
					
					/*Cell cell5 = row.createCell(count++);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(obj.getBlcount());
					*/
					
					
					Cell cell8 = row.createCell(count++);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue(obj.getReeferout());
					
					Cell cell9 = row.createCell(count++);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue(obj.getTeusout());
					
					Cell cell10 = row.createCell(count++);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue(obj.getVarteus());
				
					if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
					Cell cell53 = row.createCell(count++);
					cell53.setCellStyle(my_style2);
					cell53.setCellValue( obj.getSalesName());
					
					Cell cell54 = row.createCell(count++);
					cell54.setCellStyle(my_style2);
					cell54.setCellValue( obj.getLocationCode());
					
					Cell cell56 = row.createCell(count++);
					cell56.setCellStyle(my_style2);
					cell56.setCellValue( obj.getTerritoryCode());
					
						}else {
							Cell cell53 = row.createCell(count++);
							cell53.setCellStyle(my_style2);
							cell53.setCellValue("");
							
							Cell cell54 = row.createCell(count++);
							cell54.setCellStyle(my_style2);
							cell54.setCellValue("");
							
							Cell cell56 = row.createCell(count++);
							cell56.setCellStyle(my_style2);
							cell56.setCellValue("");
						}
				}
			 }
				
			}else {
				for (TerritoryBean obj : result.getExcelDetails()) {
					
					Row row = excelSheet.createRow( record++);
					int count = 0;
					
					
					Cell cell22 = row.createCell(count++);
					cell22.setCellStyle(my_style2);
					cell22.setCellValue(obj.getSerialno());
							
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(obj.getCustomerName());
				
					Cell cell2 = row.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(obj.getDry20());
					
					Cell cell55 = row.createCell(count++);
					cell55.setCellStyle(my_style2);
					cell55.setCellValue(obj.getDry40());
					
					Cell cell3 = row.createCell(count++);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(obj.getReefer());
					
					Cell cell4 = row.createCell(count++);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(obj.getTeus());
					
					
					/*Cell cell5 = row.createCell(count++);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(obj.getBlcount());
					*/
					Cell cell6 = row.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(obj.getDry20out());
					
					Cell cell7 = row.createCell(count++);
					cell7.setCellStyle(my_style2);
					cell7.setCellValue(obj.getDry40out());
					
					Cell cell8 = row.createCell(count++);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue(obj.getReeferout());
					
					Cell cell9 = row.createCell(count++);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue(obj.getTeusout());
					
					Cell cell10 = row.createCell(count++);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue(obj.getVarteus());
				
					if(!obj.getCustomerName().equalsIgnoreCase("Total")) {
					Cell cell53 = row.createCell(count++);
					cell53.setCellStyle(my_style2);
					cell53.setCellValue( obj.getSalesName());
					
					Cell cell54 = row.createCell(count++);
					cell54.setCellStyle(my_style2);
					cell54.setCellValue( obj.getLocationCode());
					
					Cell cell56 = row.createCell(count++);
					cell56.setCellStyle(my_style2);
					cell56.setCellValue( obj.getTerritoryCode());
					
						}else {
							Cell cell53 = row.createCell(count++);
							cell53.setCellStyle(my_style2);
							cell53.setCellValue("");
							
							Cell cell54 = row.createCell(count++);
							cell54.setCellStyle(my_style2);
							cell54.setCellValue("");
							
							Cell cell56 = row.createCell(count++);
							cell56.setCellStyle(my_style2);
							cell56.setCellValue("");
						}
				}	
			}
			
			
		
		// Grand Total	
			int dry20 = 0;
			int dry40 = 0;
			int reefer = 0;
			int teus = 0;
			
			int dry20out = 0;
			int dry40out = 0;
			int reeferout = 0;
			int teusout = 0;
			int varteus = 0;
			
			int blCount = 0;
			for (TerritoryBean obj : result.getExcelDetails()) {
				if(obj.getCustomerName().equals("Total")) {
					dry20 += obj.getDry20();
					dry40 += obj.getDry40();
					reefer += obj.getReefer();
					teus += obj.getTeus();
					//blCount += obj.getBlcount();
					
					dry20out += obj.getDry20out();
					dry40out += obj.getDry40out();
					reeferout += obj.getReeferout();
					teusout += obj.getTeusout();
					varteus += obj.getVarteus();
				}
				
			}
			int count = 0;
			Row row = excelSheet.createRow( record++);
			Cell cell22 = row.createCell(count++);
			cell22.setCellStyle(my_style2);			
			cell22.setCellValue("");
			
			Cell cell53 = row.createCell(count++);
			cell53.setCellStyle(my_style2);
			cell53.setCellValue( "GRAND TOTAL");
			
			if(bean.getSizeType().equalsIgnoreCase("Dry")) {
				
				Cell cell2 = row.createCell(count++);
				cell2.setCellStyle(my_style2);			
				cell2.setCellValue(dry20);
				
				Cell cell55 = row.createCell(count++);
				cell55.setCellStyle(my_style2);			
				cell55.setCellValue(dry40);
				
			}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
				
				Cell cell3 = row.createCell(count++);
				cell3.setCellStyle(my_style2);			
				cell3.setCellValue(reefer);
			}else {
				Cell cell2 = row.createCell(count++);
				cell2.setCellStyle(my_style2);			
				cell2.setCellValue(dry20);
				
				Cell cell55 = row.createCell(count++);
				cell55.setCellStyle(my_style2);			
				cell55.setCellValue(dry40);
				
				Cell cell3 = row.createCell(count++);
				cell3.setCellStyle(my_style2);			
				cell3.setCellValue(reefer);
			}
			
			Cell cell4 = row.createCell(count++);
			cell4.setCellStyle(my_style2);			
			cell4.setCellValue(teus);
			
			/*Cell cell5 = row.createCell(count++);
			cell5.setCellStyle(my_style2);			
			cell5.setCellValue(blCount);*/
			
		if(bean.getSizeType().equalsIgnoreCase("Dry")) {
			Cell cell11 = row.createCell(count++);
			cell11.setCellStyle(my_style2);			
			cell11.setCellValue(dry20out);
			
			Cell cell12 = row.createCell(count++);
			cell12.setCellStyle(my_style2);			
			cell12.setCellValue(dry40out);
		}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {	
			Cell cell13 = row.createCell(count++);
			cell13.setCellStyle(my_style2);			
			cell13.setCellValue(reeferout);
		}else {
			Cell cell11 = row.createCell(count++);
			cell11.setCellStyle(my_style2);			
			cell11.setCellValue(dry20out);
			
			Cell cell12 = row.createCell(count++);
			cell12.setCellStyle(my_style2);			
			cell12.setCellValue(dry40out);
			
			Cell cell13 = row.createCell(count++);
			cell13.setCellStyle(my_style2);			
			cell13.setCellValue(reeferout);
		}
			Cell cell14 = row.createCell(count++);
			cell14.setCellStyle(my_style2);			
			cell14.setCellValue(teusout);
			
			Cell cell15 = row.createCell(count++);
			cell15.setCellStyle(my_style2);			
			cell15.setCellValue(varteus);
		
			Cell cell6 = row.createCell(count++);
			cell6.setCellStyle(my_style2);				
			cell6.setCellValue("");
			
			Cell cell7 = row.createCell(count++);
			cell7.setCellStyle(my_style2);			
			cell7.setCellValue("");
			
			Cell cell8 = row.createCell(count++);
			cell8.setCellStyle(my_style2);			
			cell8.setCellValue("");
					
		}catch (Exception e) {
         e.printStackTrace();
            }
 		
	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1,TerritoryBean bean) {
		
		try {
			
			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
			
			if (bean.getRegionFlag().equalsIgnoreCase("true")){
				String [] header = null;
				
				if(bean.getSizeType().equalsIgnoreCase("Dry")) {
					header = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
                }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
				    header = new String[] { "S.NO","CUSTOMER NAME","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
	            }else {
				  header = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
	            }
				
				int size = header.length;
				int r3 = 0;
				
				for(int l=0; l<size; l++){
					
					
					Cell cell01 = row1.createCell((short) r3);
					cell01.setCellValue(header[l]);
					cell01.setCellStyle(my_style1);
					excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
					
					r3++;
				}
			}
			if (bean.getCountryFlag().equalsIgnoreCase("true")){
				String [] header1 = null;
				
				if(bean.getSizeType().equalsIgnoreCase("Dry")) {
					 header1 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
                }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
    				 header1 = new String[] { "S.NO","CUSTOMER NAME","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
	            }else {
					 header1 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
	            }
				
				
				int size = header1.length;
				int r3 = 0;
				
				for(int l=0; l<size; l++){
					
					
					Cell cell01 = row1.createCell((short) r3);
					cell01.setCellValue(header1[l]);
					cell01.setCellStyle(my_style1);
					excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
					
					r3++;
				}
			}
			if (bean.getLocFlag().equalsIgnoreCase("true")){
				String [] header3 = null;
				
				if(bean.getSizeType().equalsIgnoreCase("Dry")) {
					header3 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
                }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
                	header3 = new String[] { "S.NO","CUSTOMER NAME", "RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
	            }else {
	            	header3 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
	            }
				
				int size = header3.length;
				int r3 = 0;
				
				for(int l=0; l<size; l++){
					
					
					Cell cell01 = row1.createCell((short) r3);
					cell01.setCellValue(header3[l]);
					cell01.setCellStyle(my_style1);
					excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
					
					r3++;
				}
			}
			if (bean.getTerriFlag().equalsIgnoreCase("true")){
				
				if(bean.getType().equalsIgnoreCase("Import")){
					String [] header2 = null;
					
					if(bean.getSizeType().equalsIgnoreCase("Dry")) {
						header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","TEUS","DO COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  };
	                }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
	                	header2 = new String[] { "S.NO","CUSTOMER NAME", "RF40","TEUS","DO COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
		            }else {
		            	header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","DO COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
		            }
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				else if(bean.getType().equalsIgnoreCase("Export")){
					
                    String [] header2 = null;
					
					if(bean.getSizeType().equalsIgnoreCase("Dry")) {
						header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  };
	                }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
	                	header2 = new String[] { "S.NO","CUSTOMER NAME", "RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
		            }else {
		            	header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
		            }
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}else{
					
					    String [] header2 = null;
						
						if(bean.getSizeType().equalsIgnoreCase("Dry")) {
							header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  };
		                }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
		                	header2 = new String[] { "S.NO","CUSTOMER NAME", "RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
			            }else {
			            	header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
			            }
						
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				
				
			}
			
			
      if (bean.getTerriCusWeek().equalsIgnoreCase("true")){
				
				if(bean.getType().equalsIgnoreCase("Import")){
					String header2 [] = { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","DO COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				else if(bean.getType().equalsIgnoreCase("Export")){
					String header2 [] = { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  };
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}else{
					String header2 [] = { "S.NO","CUSTOMER NAME","DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				
				
			}
					
	
		}catch (Exception e) {
			e.printStackTrace();
 		}
		
		
 		
	}
	
	
private void setExcelHeaderInactiveCust(XSSFSheet excelSheet1, XSSFCellStyle my_style1,TerritoryBean bean) {
		
		try {
			
			Row row1 = excelSheet1.createRow((short) 2);
			row1.setHeight((short) 350);
			
			if (bean.getRegionFlag().equalsIgnoreCase("true")){
				
				
				String [] header = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
	           
				
				int size = header.length;
				int r3 = 0;
				
				for(int l=0; l<size; l++){
					
					
					Cell cell01 = row1.createCell((short) r3);
					cell01.setCellValue(header[l]);
					cell01.setCellStyle(my_style1);
					excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
					
					r3++;
				}
			}
			if (bean.getCountryFlag().equalsIgnoreCase("true")){
				
			   String [] header1 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE" } ;
	           
				
				
				int size = header1.length;
				int r3 = 0;
				
				for(int l=0; l<size; l++){
					
					
					Cell cell01 = row1.createCell((short) r3);
					cell01.setCellValue(header1[l]);
					cell01.setCellStyle(my_style1);
					excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
					
					r3++;
				}
			}
			if (bean.getLocFlag().equalsIgnoreCase("true")){
				
				String [] header3 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
	           
				
				int size = header3.length;
				int r3 = 0;
				
				for(int l=0; l<size; l++){
					
					
					Cell cell01 = row1.createCell((short) r3);
					cell01.setCellValue(header3[l]);
					cell01.setCellStyle(my_style1);
					excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
					
					r3++;
				}
			}
			if (bean.getTerriFlag().equalsIgnoreCase("true")){
				
				if(bean.getType().equalsIgnoreCase("Import")){
					
					String [] header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","DO COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
		            
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				else if(bean.getType().equalsIgnoreCase("Export")){
					
                    
		            String [] header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
		           
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}else{
					
					String [] header2 = new String[] { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  }  ;
			            
						
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				
				
			}
			
			
      if (bean.getTerriCusWeek().equalsIgnoreCase("true")){
				
				if(bean.getType().equalsIgnoreCase("Import")){
					String header2 [] = { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","DO COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				else if(bean.getType().equalsIgnoreCase("Export")){
					String header2 [] = { "S.NO","CUSTOMER NAME", "DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  };
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}else{
					String header2 [] = { "S.NO","CUSTOMER NAME","DRY20","DRY40","RF40","TEUS","BL COUNT","SALESPERSON","LOCATION","TERRITORY CODE"  } ;
					
					int size = header2.length;
					int r3 = 0;
					
					for(int l=0; l<size; l++){
						
						
						Cell cell01 = row1.createCell((short) r3);
						cell01.setCellValue(header2[l]);
						cell01.setCellStyle(my_style1);
						excelSheet1.setColumnWidth(2, (short) ((30 * 9) / ((double) 1 / 20)));
						
						r3++;
					}
				}
				
				
			}
					
	
		}catch (Exception e) {
			e.printStackTrace();
 		}
		
		
 		
	}
	/*private void setExcelSubHeaderOutlook(XSSFSheet excelSheet, XSSFCellStyle my_style1,TerritoryBean bean) {
		
		Row row1 = excelSheet.createRow((short) 2);
		row1.setHeight((short) 350);
		
		String header [] = { "","", "ACTUALS","OUTLOOK","OUTLOOK VS ACTUALS","","","" } ;
		
		int size = header.length;
		int r3 = 0;
		
		for(int l=0; l<size; l++){
			
			
			Cell cell01 = row1.createCell((short) r3);
			cell01.setCellValue(header[l]);
			cell01.setCellStyle(my_style1);
			excelSheet.setColumnWidth(2, (short) ((30 * 13) / ((double) 1 / 20)));
			
			r3++;
		}
		excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 2, 5));
		excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 6, 9));
	}*/
	
	private void setExcelHeaderOutlook(XSSFSheet excelSheet, XSSFCellStyle my_style1, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7, TerritoryBean bean) {
		
		try {
			
			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			//cell0.setCellStyle(my_style1);
			cell0.setCellValue("");
			
			Cell cell1 = row.createCell(1);
			//cell1.setCellStyle(my_style1);
			cell1.setCellValue("");
			
		 if(bean.getSizeType().equalsIgnoreCase("Dry")) {
			 
			    Cell cell2 = row.createCell(2);
				excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 2, 4));
				cell2.setCellStyle(my_style5);
				cell2.setCellValue("ACTUALS");
				
				Cell cell21 = row.createCell(3);
				cell21.setCellStyle(my_style1);
				cell21.setCellValue("");
				
				Cell cell22 = row.createCell(4);
				cell22.setCellStyle(my_style1);
				cell22.setCellValue("");
				
				Cell cell3 = row.createCell(5);
				excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 5, 7));
				cell3.setCellStyle(my_style6);
				cell3.setCellValue("OUTLOOK");
				
				Cell cell31 = row.createCell(6);
				cell31.setCellStyle(my_style1);
				cell31.setCellValue("");
				
				Cell cell32 = row.createCell(7);
				cell32.setCellStyle(my_style1);
				cell32.setCellValue("");
				
				Cell cell4 = row.createCell(8);
				cell4.setCellStyle(my_style7);
				cell4.setCellValue("VARIANCE");
				
				Cell cell5 = row.createCell(9);
				//cell5.setCellStyle(my_style1);
				cell5.setCellValue("");
				
				Cell cell6 = row.createCell(10);
				//cell6.setCellStyle(my_style1);
				cell6.setCellValue("");
				
				Cell cell7 = row.createCell(11);
				//cell7.setCellStyle(my_style1);
				cell7.setCellValue("");
				
		 }else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
			 
			    Cell cell2 = row.createCell(2);
				excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 2, 3));
				cell2.setCellStyle(my_style5);
				cell2.setCellValue("ACTUALS");
				
				Cell cell21 = row.createCell(3);
				cell21.setCellStyle(my_style1);
				cell21.setCellValue("");
				
				Cell cell3 = row.createCell(4);
				excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 4, 5));
				cell3.setCellStyle(my_style6);
				cell3.setCellValue("OUTLOOK");
				
				Cell cell31 = row.createCell(5);
				cell31.setCellStyle(my_style1);
				cell31.setCellValue("");
				
				Cell cell4 = row.createCell(6);
				cell4.setCellStyle(my_style7);
				cell4.setCellValue("VARIANCE");
				
				Cell cell5 = row.createCell(7);
				//cell5.setCellStyle(my_style1);
				cell5.setCellValue("");
				
				Cell cell6 = row.createCell(8);
				//cell6.setCellStyle(my_style1);
				cell6.setCellValue("");
				
				Cell cell7 = row.createCell(9);
				//cell7.setCellStyle(my_style1);
				cell7.setCellValue(""); 
		 }else {
			 Cell cell2 = row.createCell(2);
				excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 2, 5));
				cell2.setCellStyle(my_style5);
				cell2.setCellValue("ACTUALS");
				
				Cell cell21 = row.createCell(3);
				cell21.setCellStyle(my_style1);
				cell21.setCellValue("");
				
				Cell cell22 = row.createCell(4);
				cell22.setCellStyle(my_style1);
				cell22.setCellValue("");
				
				Cell cell23 = row.createCell(5);
				cell23.setCellStyle(my_style1);
				cell23.setCellValue("");
				
				
				Cell cell3 = row.createCell(6);
				excelSheet.addMergedRegion(new CellRangeAddress(2, 2, 6, 9));
				cell3.setCellStyle(my_style6);
				cell3.setCellValue("OUTLOOK");
				
				Cell cell31 = row.createCell(7);
				cell31.setCellStyle(my_style1);
				cell31.setCellValue("");
				
				Cell cell32 = row.createCell(8);
				cell32.setCellStyle(my_style1);
				cell32.setCellValue("");
				
				Cell cell33 = row.createCell(9);
				cell33.setCellStyle(my_style1);
				cell33.setCellValue("");
				
				
				Cell cell4 = row.createCell(10);
				cell4.setCellStyle(my_style7);
				cell4.setCellValue("VARIANCE");
				
				Cell cell5 = row.createCell(11);
				//cell5.setCellStyle(my_style1);
				cell5.setCellValue("");
				
				Cell cell6 = row.createCell(12);
				//cell6.setCellStyle(my_style1);
				cell6.setCellValue("");
				
				Cell cell7 = row.createCell(13);
				//cell7.setCellStyle(my_style1);
				cell7.setCellValue(""); 
		 }
			
			
			Row row1 = excelSheet.createRow((short) 3);
			row1.setHeight((short) 350);
			
			Cell cell8 = row1.createCell(0);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("S.NO");
			
			Cell cell9 = row1.createCell(1);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("CUSTOMER NAME");
		  
		if(bean.getSizeType().equalsIgnoreCase("Dry")) {
				
			Cell cell10 = row1.createCell(2);
			cell10.setCellStyle(my_style5);
			cell10.setCellValue("DRY20");
				
			Cell cell11 = row1.createCell(3);
			cell11.setCellStyle(my_style5);
			cell11.setCellValue("DRY40");
				
			Cell cell12 = row1.createCell(4);
			cell12.setCellStyle(my_style5);
			cell12.setCellValue("TEUS");
				
			Cell cell13 = row1.createCell(5);
			cell13.setCellStyle(my_style6);
			cell13.setCellValue("DRY20");
				
			Cell cell14 = row1.createCell(6);
			cell14.setCellStyle(my_style6);
			cell14.setCellValue("DRY40");
				
			Cell cell15 = row1.createCell(7);
			cell15.setCellStyle(my_style6);
			cell15.setCellValue("TEUS");
				
			Cell cell16 = row1.createCell(8);
			cell16.setCellStyle(my_style7);
			cell16.setCellValue("TEUS");
				
			Cell cell17 = row1.createCell(9);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("SALESPERSON");
				
			Cell cell18 = row1.createCell(10);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("LOCATION");
				
			Cell cell19 = row1.createCell(11);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("TERRITORY CODE");
				
			}else if(bean.getSizeType().equalsIgnoreCase("Reefer")) {
				
				Cell cell10 = row1.createCell(2);
				cell10.setCellStyle(my_style5);
				cell10.setCellValue("RF40");
				
				Cell cell11 = row1.createCell(3);
				cell11.setCellStyle(my_style5);
				cell11.setCellValue("TEUS");
				
				Cell cell12 = row1.createCell(4);
				cell12.setCellStyle(my_style6);
				cell12.setCellValue("RF40");
				
				Cell cell13 = row1.createCell(5);
				cell13.setCellStyle(my_style6);
				cell13.setCellValue("TEUS");
				
				Cell cell14 = row1.createCell(6);
				cell14.setCellStyle(my_style7);
				cell14.setCellValue("TEUS");
				
				Cell cell15 = row1.createCell(7);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("SALESPERSON");
				
				Cell cell16 = row1.createCell(8);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("LOCATION");
				
				Cell cell17 = row1.createCell(9);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("TERRITORY CODE");
			}else {
				
				Cell cell10 = row1.createCell(2);
				cell10.setCellStyle(my_style5);
				cell10.setCellValue("DRY20");
				
				Cell cell11 = row1.createCell(3);
				cell11.setCellStyle(my_style5);
				cell11.setCellValue("DRY40");
				
				Cell cell12 = row1.createCell(4);
				cell12.setCellStyle(my_style5);
				cell12.setCellValue("RF40");
				
				Cell cell13 = row1.createCell(5);
				cell13.setCellStyle(my_style5);
				cell13.setCellValue("TEUS");
				
				Cell cell14 = row1.createCell(6);
				cell14.setCellStyle(my_style6);
				cell14.setCellValue("DRY20");
				
				Cell cell15 = row1.createCell(7);
				cell15.setCellStyle(my_style6);
				cell15.setCellValue("DRY40");
				
				Cell cell16 = row1.createCell(8);
				cell16.setCellStyle(my_style6);
				cell16.setCellValue("RF40");
				
				Cell cell17 = row1.createCell(9);
				cell17.setCellStyle(my_style6);
				cell17.setCellValue("TEUS");
				
				Cell cell18 = row1.createCell(10);
				cell18.setCellStyle(my_style7);
				cell18.setCellValue("TEUS");
				
				Cell cell19 = row1.createCell(11);
				cell19.setCellStyle(my_style1);
				cell19.setCellValue("SALESPERSON");
				
				Cell cell20 = row1.createCell(12);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue("LOCATION");
				
				Cell cell21 = row1.createCell(13);
				cell21.setCellStyle(my_style1);
				cell21.setCellValue("TERRITORY CODE");
				
			}
			
			
			excelSheet.setColumnWidth(13, (int) ((100 * 2.5) / ((double) 1 / 20)));
			
		}catch (Exception e) {
			e.printStackTrace();
 		}
		
		
 		
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, TerritoryBean result,
			XSSFCellStyle my_style2) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 350);
		
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(result.getSheetName().toUpperCase());
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));

 		
	}
	
	private void setExcelMainHeaderOutlook(XSSFSheet excelSheet, XSSFCellStyle my_style, TerritoryBean result,
			XSSFCellStyle my_style2) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 350);
		
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(result.getSheetNameOutlook().toUpperCase());
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));

 		
	}
	
	private void setExcelMainHeaderInactiveCust(XSSFSheet excelSheet1, XSSFCellStyle my_style, TerritoryBean result,
			XSSFCellStyle my_style2) {
		
		Row row = excelSheet1.createRow((short) 0);
		row.setHeight((short) 350);
		
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(result.getSheetNameInactiveCust().toUpperCase());
		cell.setCellStyle(my_style);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));

 		
	}

	@Override
	public List<TerritoryBean> getSalesPersonCoun(String salesPerson, String year, String month, String type,
			String country) {
 		return TerritoryDAO.getSalesPersonCoun(salesPerson,year,month,type,country);
	}

	@Override
	public List<TerritoryBean> getSalesPersonReg(String salesPerson, String year, String month, String type,
			String region) {
 		return  TerritoryDAO.getSalesPersonReg(salesPerson,year,month,type,region);
	}

	@Override
	public List<TerritoryBean> getSalesPersonCounInactiveCust(String salesPerson, String year, String month, String type,
			String country) {
 		return TerritoryDAO.getSalesPersonCounInactiveCust(salesPerson,year,month,type,country);
	}

	@Override
	public List<TerritoryBean> getSalesPersonRegInactiveCust(String salesPerson, String year, String month, String type,
			String region) {
 		return  TerritoryDAO.getSalesPersonRegInactiveCust(salesPerson,year,month,type,region);
	}
	
	@Override
	public TerritoryResultBean salesPersonTerritorylist(String country) {
		// TODO Auto-generated method stub
		return TerritoryDAO.salesPersonTerritorylist(country);
	}

	@Override
	public TerritoryResultBean salesPersonLocationlist(String location, String country) {
		// TODO Auto-generated method stub
		return TerritoryDAO.salesPersonLocationlist(location, country);
	}

	@Override
	public TerritoryResultBean salesPersonHeadTerritorylist(String country) {
		// TODO Auto-generated method stub
		return TerritoryDAO.salesPersonHeadTerritorylist(country);
	}

	@Override
	public TerritoryResultBean getportList(String region, String country) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getportList(region, country);
	}
	
	@Override
	public TerritoryResultBean getportListNew(String region, String country) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getportListNew(region, country);
	}
	
	@Override
	public TerritoryResultBean getportListRRR(String region) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getportListRRR(region);
	}

	@Override
	public List<TerritoryBean> getTerritoryCodeBaseLoc(String locationcode, String propCode) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getTerritoryCodeBaseLoc(locationcode,propCode);
	}

	
	@Override
	public List<SelectivityBean> territoryLocation(String location) {
		
		return TerritoryDAO.territoryLocation(location);
	}
	
	@Override
	public List<SelectivityBean> customerBasedOnTerri(String territoryCode) {
		
		return TerritoryDAO.customerBasedOnTerri(territoryCode);
	}
	
	@Override
	public List<SelectivityBean> customer(String customerName) {
		
		return TerritoryDAO.customer(customerName);
	}

	@Override
	public List<TerritoryBean> getlocationTerrHead(String territoryHead, String propCode) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getlocationTerrHead(territoryHead,propCode);
	}

	@Override
	public List<TerritoryBean> getSalesPersonOutlook(String salesPerson, String year, String month) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getSalesPersonOutlook(salesPerson,year,month);
	}
	
	
	@Override
	public List<SelectivityBean> territoryListNew(String polregion) {
		
		return TerritoryDAO.territoryListNew(polregion);
	}
	@Override
	public String getExportExcel(TerritoryBean bean, String exportFilesPath) {
		
		String fileName = "";
		List<TerritoryBean> list = new ArrayList<TerritoryBean>();

		TerritoryResultBean rbean = new TerritoryResultBean();
		try 
		{
			
			rbean = TerritoryDAO.getList(bean);;
			
			// Blank workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.GREEN.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLUE.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.ROSE.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLUE.index);
		 font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style2.setFillBackgroundColor(IndexedColors.BLUE.getIndex());
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLUE.index);
		font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font2.setFontHeightInPoints((short) 10);
		my_style2.setFont(font2);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		
		// Create a blank sheet
		XSSFSheet excelSheet = workbook.createSheet("TERRITORY LIST");
		//XSSFSheet excelSheet2 = workbook.createSheet("FINAL TDR LIST");

		

		// set header
		setExcelHeaderAdv(excelSheet ,my_style1, my_style3);

		// set Data
		setExcelRowsAdv(excelSheet , list, rbean,  my_style1, my_style2, my_style3);
		
		
  
		
		// export excel
		String sFileUrl = writeExcel1(workbook, exportFilesPath);
		
		fileName=sFileUrl;
		
		
	
		}
		
		catch (Exception e) {
		e.printStackTrace();	
		}
		
		return fileName;
	
	
	}

	private String writeExcel1(XSSFWorkbook workbook, String exportFilesPath) {

		String l_str_file_out = exportFilesPath + "/TERRITORY_LIST.xlsx";
		FileOutputStream fileOut = null;
		//System.out.println("filepath" + l_str_file_out);
		try {
			File file = new File(l_str_file_out);

			if (file.delete()) {
				//System.out.println(file.getName() + " is deleted");
			} else {
				//System.out.println("delete failed");
			}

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
		return "TERRITORY_LIST.xlsx";
}

	private void setExcelRowsAdv(XSSFSheet excelSheet, List<TerritoryBean> list,
			TerritoryResultBean rbean, XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 1;
		int record1 = 1;
		int serial = 1;
		try {
			
		
		for (TerritoryBean objdetails : rbean.getList())
		{
			Row row = excelSheet.createRow((short) record++);
			row.setHeight((short) 350);
			
			Cell cell0 = row.createCell((short) 0);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(objdetails.getTerritoryCode());
			
			
			cell0 = row.createCell((short) 1);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(objdetails.getRegion());
			
			cell0 = row.createCell((short) 2);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(objdetails.getCountry());
			
			cell0 = row.createCell((short) 3);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(objdetails.getLocation());
			
			cell0 = row.createCell((short) 4);
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(objdetails.getLocationCategory());
			
			
		    cell0 = row.createCell((short) 5);
		    cell0.setCellStyle(my_style3);
		    cell0.setCellValue(objdetails.getTerritoryPerson());
		
		    cell0 = row.createCell((short) 6);
		    cell0.setCellStyle(my_style3);
		    cell0.setCellValue(objdetails.getCustcount());
			
		    
		    cell0 = row.createCell((short) 7);
		    cell0.setCellStyle(my_style3);
		    cell0.setCellValue(objdetails.getBookcust());
			
			cell0 = row.createCell((short) 8); 
			cell0.setCellStyle(my_style3);
			cell0.setCellValue(objdetails.getTerritoryHead());
			
			
			
		}
		
		
		
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private void setExcelHeaderAdv(XSSFSheet excelSheet, XSSFCellStyle my_style1 ,XSSFCellStyle my_style2     ) {
		try {

			Row row = excelSheet.createRow((short) 0);
			row.setHeight((short) 350);

		
		 
			
			String manifest[] = {"Territory Code","Region","Country","Location", "Location Category", "Territory Sales Person","No. Of Clients", "Active Customers(over 8 weeks)", "Territory Sales Head"};
			
			
			

			int size = manifest.length;
			int r1 = 0;
			
			for(int k=0; k<size; k++){
				Cell cell = row.createCell((short) r1);
				cell.setCellValue(manifest[k]);
				cell.setCellStyle(my_style1);
				r1++;
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
	@Override
	public TerritoryResultBean getListTerritoryUsers(TerritoryBean bean) {
		
		return TerritoryDAO.getListTerritoryUsers(bean);
	}
	
	@Override
	public TerritoryResultBean countryListProperty(TerritoryBean bean) {
		
		return TerritoryDAO.countryListProperty(bean);
	}
	
	
	@Override
	public TerritoryResultBean getAgentLocList(TerritoryBean bean) {
		
		return TerritoryDAO.getAgentLocList(bean);
	}
	
	@Override
	public List<TerritoryBean> getTerritoryHeadCounProperty(String country ,String region, String userId) {
 		return TerritoryDAO.getTerritoryHeadCounProperty(country,region,userId);
	}
	
	@Override
	public TerritoryResultBean regList(TerritoryBean bean) {
		
		return TerritoryDAO.regList(bean);
	}
	
	@Override
	public List<TerritoryBean> getTerritoryHeadCounNew(String country ,String region) {
 		return TerritoryDAO.getTerritoryHeadCounNew(country,region);
	}

	@Override
	public List<TerritoryBean> getSalesPersonACTcus(String salesPerson, String year, String month, String territoryCode,
			String type) {
		// TODO Auto-generated method stub
		return TerritoryDAO.getSalesPersonACTcus(salesPerson,year,month,territoryCode,  type);
	}
	
	
	@Override
	public TerritoryResultBean getListTerritoryUsersMob(TerritoryBean bean) {
		
		return TerritoryDAO.getListTerritoryUsersMob(bean);
	}
	
	@Override
	public TerritoryResultBean regListMob(TerritoryBean bean) {
		
		return TerritoryDAO.regListMob(bean);
	}

	@Override
	public List<SelectivityBean> allCountryList(String region) {
		// TODO Auto-generated method stub
		return TerritoryDAO.allCountryList(region); 
	}

}
