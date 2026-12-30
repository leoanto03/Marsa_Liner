package com.feedertech.master.thcatuqr;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

@Service
public class ThcAtUqrServiceImpl implements ThcAtUqrService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ThcAtUqrServiceImpl.class);
	@Autowired
	ThcAtUqrDAO objThcAtUqrDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	final DecimalFormat dfNew = new DecimalFormat("0.00");
	
	@Override
	public ThcAtUqrResultBean getcheck(String voyage) {
		return objThcAtUqrDAO.getcheck(voyage);
	}
	@Override
	public ThcAtUqrResultBean getchecking(List<ThcAtUqrBean> bean) {
		return objThcAtUqrDAO.getchecking(bean);
	}
	@Override
	public ThcAtUqrResultBean getchecking1(List<ThcAtUqrBean> bean) {
		return objThcAtUqrDAO.getchecking1(bean);
	}
	@Override
	public ThcAtUqrResultBean getcheck2(String voyage) {
		return objThcAtUqrDAO.getcheck2(voyage);
	}
	@Override
	public ThcAtUqrResultBean getcheck1(String voyage) {
		return objThcAtUqrDAO.getcheck1(voyage);
	}
	@Override
	public List<ThcAtUqrBean> List(ThcAtUqrBean bean) throws Exception {
		// TODO Auto-generated method stub
		return objThcAtUqrDAO.List(bean);
	}

	@Override
	public List<ThcAtUqrBean> SearchList(ThcAtUqrBean bean) throws Exception {
		// TODO Auto-generated method stub
		return objThcAtUqrDAO.SearchList(bean);
	}
	@Override
	public List<ThcAtUqrBean> viewData(int limit, int offset) throws Exception {	 
		return objThcAtUqrDAO.viewData(limit, offset);
	}

	@Override
	public boolean save(ThcAtUqrBean bean, String userId) throws Exception {
		return objThcAtUqrDAO.add(bean, userId);
	}



	@Override
	public boolean update(ThcAtUqrBean bean, String userId) {	 
		return objThcAtUqrDAO.update(bean, userId);
	}

	@Override
	public boolean delete(String id) {
		return objThcAtUqrDAO.delete(id);
	}
	
	public void setExcelHeader(HSSFWorkbook workbook, HSSFSheet excelSheet, HSSFCellStyle my_style1, HSSFCellStyle my_style11, int record, String port, java.util.List<Map<String, Object>> listw) {
		try {

			Row row11 = excelSheet.createRow((short) record-1);
			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			
			/*if("PSA".equalsIgnoreCase(port) && listw.size() > 1){
				
				Cell cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style1);

				cell1.setCellValue("");

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("CONTAINER TYPE");

				cell1 = row11.createCell((short) 3);
				cell1.setCellValue("Regular");
				cell1.setCellStyle(my_style11);
				
				
				CellRangeAddress region1 = new CellRangeAddress(record-1, record-1, 3, 5);
				RegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
				RegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
				RegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
				excelSheet.addMergedRegion(region1);
				
				
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST");
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("EXPORT");
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("IMPORT");
				
				cell1 = row11.createCell((short) 6);
				cell1.setCellValue("Transhipment");
				cell1.setCellStyle(my_style1);
				
				CellRangeAddress region11 = new CellRangeAddress(record-1, record-1, 6, 8);
				RegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region11, excelSheet, workbook);
				RegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region11, excelSheet, workbook);
				RegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region11, excelSheet, workbook);
				excelSheet.addMergedRegion(region11);
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST");
				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("EXPORT");
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("IMPORT");
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Total NO: OF CONTAINERS");
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("LOCAL");

				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("USD");
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("SERVICE TAX");
				
			}else{*/
				
				Cell cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style1);

				cell1.setCellValue("");

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("CONTAINER TYPE");

				
				
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST(LOCAL)-DISCHARGE");
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST(USD)-DISCHARGE");
				
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("EXPORT");
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST(LOCAL)-LOAD");
				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST(USD)-LOAD");
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("IMPORT");
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Total NO: OF CONTAINERS");
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("LOCAL");

				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("USD");
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("SERVICE TAX");
			/*}*/
			
			

			 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	 
	public String checkNullVal(String value) {
		String val="0";
		try {
			val = value == null || value.equals("null") || value.isEmpty() ? "0" :value;
		} catch (Exception e) {

			return val;
		}

		return val;
	}
	
	@Override
	public void thcUQrExcelExport(String path, String voyage, String vessel,String name) throws CustomException {
		
try{


	

	String Formcode = "F0199";
	String Exporttype=".xls";
	String ExportName="THCUQRCOST";
	
	// Blank workbook
	HSSFWorkbook workbook = new HSSFWorkbook();
	HSSFCellStyle my_style = workbook.createCellStyle();
	my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style.setAlignment(my_style.ALIGN_CENTER);
	my_style.setFillForegroundColor(HSSFColor.MAROON.index);
	my_style.setFillPattern(my_style.SOLID_FOREGROUND);
	Font font = workbook.createFont();
	font.setFontHeight((short) 200);
	font.setFontName("Arial");
	font.setColor(HSSFColor.YELLOW.index);
	font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 15);
	my_style.setFont(font);
	
	HSSFCellStyle my_style1 = workbook.createCellStyle();
	my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style1.setAlignment(my_style.ALIGN_CENTER);
	my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
	my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
	my_style1.setWrapText(true);
	Font font1 = workbook.createFont();
	font1.setFontHeight((short) 200);
	font1.setFontName("Arial");
	font1.setColor(HSSFColor.BLACK.index);
	font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font1.setFontHeightInPoints((short) 10);
	my_style1.setFont(font1);
	
	HSSFCellStyle my_style11 = workbook.createCellStyle();
	my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style11.setAlignment(my_style.ALIGN_CENTER);
	my_style11.setFillForegroundColor(HSSFColor.AQUA.index);
	my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
	my_style11.setWrapText(true);
	Font font11 = workbook.createFont();
	font11.setFontHeight((short) 200);
	font11.setFontName("Arial");
	font11.setColor(HSSFColor.BLACK.index);
	font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font11.setFontHeightInPoints((short) 10);
	my_style11.setFont(font11);

	HSSFCellStyle my_stylehead = workbook.createCellStyle();
	my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_stylehead.setAlignment(my_style.ALIGN_CENTER);
	my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
	my_stylehead.setWrapText(true);
	Font fonthea = workbook.createFont();
	fonthea.setFontHeight((short) 200);
	fonthea.setFontName("Arial");
	fonthea.setColor(HSSFColor.BLACK.index);
	fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
	fonthea.setFontHeightInPoints((short) 10);
	my_style1.setFont(font1);

	HSSFCellStyle my_style2 = workbook.createCellStyle();
	my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	my_style2.setWrapText(true);

	HSSFCellStyle my_style3 = workbook.createCellStyle();
	my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	my_style3.setWrapText(true);

	HSSFCellStyle my_style4 = workbook.createCellStyle();
	my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style4.setAlignment(my_style.ALIGN_CENTER);
	my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
	my_style4.setWrapText(true);

	HSSFCellStyle my_style5 = workbook.createCellStyle();
	my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
	my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
	my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style5.setAlignment(my_style.ALIGN_CENTER);
	my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
	my_style5.setWrapText(true);
	
	

	

	List<Map<String, Object>> list = objThcAtUqrDAO.getvoyagePort(voyage);
	for (Map row1 : list) {
		
	 


		
 
		int record = 3, sno = 1;
		HSSFSheet excelSheet = workbook.createSheet(String.valueOf(row1.get("port_sequence")) + "-" +String.valueOf(row1.get("port")) );
		excelSheet.setColumnWidth(0, 1000);
		excelSheet.setColumnWidth(1, 7500);
		excelSheet.setColumnWidth(2, 7500);
		excelSheet.setColumnWidth(3, 5500);
		excelSheet.setColumnWidth(4, 5500);
		excelSheet.setColumnWidth(5, 5500);
		excelSheet.setColumnWidth(6, 5500);
		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(voyage   +" - " +String.valueOf(row1.get("port")));
		cell.setCellStyle(my_style);

		 

		record++;
		 int rowcount=record++;
		 int rowcount1=5;
		
		List<Map<String, Object>> listw = objThcAtUqrDAO.getThcCost(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));
		
		setExcelHeader(workbook , excelSheet, my_style1,my_style11, rowcount,String.valueOf(row1.get("port")), listw);
		
		
		/*if("PSA".equalsIgnoreCase(String.valueOf(row1.get("port"))) && listw.size() > 1){
			
			double M20=0,M40=0,M45=0,D20=0,D40=0,D45=0,R20=0,R40=0,OOG20=0,OOG40=0,RI20=0,RI40=0,MH40=0,DH40=0,RH40=0,DI20=0,DI40=0,IMCO20=0, IMCO40=0,FLEXI20=0,FLEXI40=0,MI20=0,MI40=0,OOGI20=0,OOGI40=0;
			
			double rM20=0,rM40=0,rM45=0,rD20=0,rD40=0,rD45=0,rR20=0,rR40=0,rOOG20=0,rOOG40=0,rRI20=0,rRI40=0,rMH40=0,rDH40=0,rRH40=0,rDI20=0,rDI40=0,rIMCO20=0,rIMCO40=0,rFLEXI20=0,rFLEXI40=0,rMI20=0,rMI40=0,rOOGI20=0,rOOGI40=0;
			
			double uM20=0,uM40=0,uM45=0,uD20=0,uD40=0,uD45=0,uR20=0,uR40=0,uOOG20=0,uOOG40=0,uRI20=0,uRI40=0,uMH40=0,uDH40=0,uRH40=0,uDI20=0,uDI40=0,uIMCO20=0,uIMCO40=0,uFLEXI20=0,uFLEXI40=0,uMI20=0,uMI40=0,uOOGI20=0,uOOGI40=0;
			
			double sM20=0,sM40=0,sM45=0,sD20=0,sD40=0,sD45=0,sR20=0,sR40=0,sOOG20=0,sOOG40=0,sRI20=0,sRI40=0,sMH40=0,sDH40=0,sRH40=0,sDI20=0,sDI40=0,sIMCO20=0,sIMCO40=0,sFLEXI20=0,sFLEXI40=0,sMI20=0,sMI40=0,sOOGI20=0,sOOGI40=0;
			
			
			for (Map row3 : listw) {
				
				if("regular".equalsIgnoreCase(checkNullVal(String.valueOf(row3.get("load_type"))))){

					
					
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;
					System.out.println("service_tax"+String.valueOf(row3.get("service_tax")));
				 
					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M20");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
					
					M20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20"))));
					
					rM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20"))));
					
					
					uM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))));
					
					
					sM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					
					
					sno = 1;
					 row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
					
					M40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40"))));
					
					rM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40"))));
					
					
					uM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))));
					 sM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M45");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
					
					M45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45"))));
					
					rM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45"))));
					
					
					 uM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))));
					
					sM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D20");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
					
					D20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20"))));
					
					 rD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20"))));
					
					
					uD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))));
					

					sD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
					
					 D40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40"))));
					
					rD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40"))));
					
					
					uD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))));
					
					sD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D45");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
					
					 D45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45"))));
					
					rD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45"))));
					
					
					
					
					uD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))));
					
					
					sD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("R20");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
					
					R20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20"))));
					
					rR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20"))));
					 
					uR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))));
					
					sR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("R40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
					
					R40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40"))));
					
					rR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40"))));
					 
					
					 uR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))));
					
					sR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("OOG20");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
					
					 OOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20"))));
					
					rOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20"))));
					 
					 
					uOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))));
					
					
					
					sOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("OOG40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
					
					OOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40"))));
					
					rOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40"))));
					 
					
					 uOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))));
					
													
					 sOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RI20");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
					
					RI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20"))));
					
					rRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20"))));
					 
					
					 uRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))));
					
					
					 sRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RI40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
					
					RI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40"))));
					
					rRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40"))));
					 
					
					 uRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))));
					
					 sRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					sno = 1;
					
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("MH40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
					
					MH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40"))));
					
					rMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40"))));
					 
					
					uMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40")))));
					
					sMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("DH40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
						
						DH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))));
						
						rDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))));
						 
						
						uDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						
						sDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RH40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
						
						RH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40"))));
						
						
						rRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40"))));
						 
						
						uRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40")))));
						
						
						sRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("DI20");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
							
							DI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20"))));
							
							rDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20"))));
							 
							
							uDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))));
							
							 sDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
							
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("DI40");

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
								
								DI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40"))));
								
								rDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40"))));
								 
								
								 uDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))));
								
								 sDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("IMCO5.1 / 5.2 20");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
									
									IMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20"))));
									
									rIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20"))));
									 
									
									
									uIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))));
									
									
									 sIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue(" IMCO 5.1 / 5.2 40");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
										
										IMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40"))));
										
										rIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40"))));
										 
										
										 uIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))));
										
										sIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
										
										//ADDED BY GOKUL FLEXI20 & FLEXI40 CONTAINER
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("FLEXI20");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20")))));
											
											FLEXI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20"))));
											
											rFLEXI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20"))));
											 
											
											uFLEXI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20"))));
											
											sFLEXI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("FLEXI40");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40")))));
												
												FLEXI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40"))));
												
												rFLEXI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40"))));
												 
												
												 uFLEXI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40"))));
												
												
												sFLEXI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
											
											//END
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("MI20");

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
								
								MI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20"))));
								
								rMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20"))));
								 
								
								uMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))));
								
								sMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("MI40");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
									
									MI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40"))));
									
									rMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40"))));
									 
									
									 uMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))));
									
									
									sMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("OOGI20");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
										
										OOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20"))));
										
										rOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20"))));
										
										uOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))));
										
										
										
										
										sOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
										
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("OOGI40");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
											
											OOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40"))));
											
											rOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40"))));
											 
											
											 uOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))));
											
											
											
											sOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
											
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("General Mertic");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										

										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("STEVEDORE");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
											
									 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("MUNTAJAT CARGO");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
												
										 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
										 
									 
				
					} else {
						
					Row row2 = excelSheet.getRow((short) rowcount1++);
					sno = 6;
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}
				 
					Cell cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(M20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					
					sno = 6;
					 row2 =excelSheet.getRow((short) rowcount1++);
					 if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(M40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 6;
					
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(M45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					 
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(D20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))));
					

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(D40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(D45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(R20 +Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(R40 +Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(OOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))));
					
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(OOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))));
					
													
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(RI20  + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(RI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 6;
					
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(MH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(rMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(uMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(sMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 6;
					row2 = excelSheet.getRow((short) rowcount1++);
					if(row2 == null){
						row2 = excelSheet.createRow((short) rowcount1++);
					}
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(DH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(RH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
						
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(DI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(rDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(uDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(sDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							
							sno = 6;
							row2 = excelSheet.getRow((short) rowcount1++);
							if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(DI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(rDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(uDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(sDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 6;
								row2 = excelSheet.getRow((short) rowcount1++);
								if(row2 == null){
									row2 = excelSheet.createRow((short) rowcount1++);
								}
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(IMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(rIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									 
									
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(uIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))));
									
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(sIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 6;
									row2 = excelSheet.getRow((short) rowcount1++);
									if(row2 == null){
										row2 = excelSheet.createRow((short) rowcount1++);
									}
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(IMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(rIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(uIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(sIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										//ADDED BY GOKUL FLEXI20 & FLEXI40 CONTAINER
										sno = 6;
										row2 = excelSheet.getRow((short) rowcount1++);
										if(row2 == null){
											row2 = excelSheet.createRow((short) rowcount1++);
										}
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(MI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(rMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(uMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(sMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											sno = 6;
											row2 = excelSheet.getRow((short) rowcount1++);
											if(row2 == null){
												row2 = excelSheet.createRow((short) rowcount1++);
											}
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40")))));
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(MI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))));
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(rMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))));
												 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(uMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40")))));
												
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(sMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
												
										//END		
							
							sno = 6;
							row2 = excelSheet.getRow((short) rowcount1++);
							if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(MI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(rMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(uMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(sMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 6;
								row2 = excelSheet.getRow((short) rowcount1++);
								if(row2 == null){
									row2 = excelSheet.createRow((short) rowcount1++);
								}
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(MI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(rMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(uMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))));
									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(sMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 6;
									row2 = excelSheet.getRow((short) rowcount1++);
									if(row2 == null){
										row2 = excelSheet.createRow((short) rowcount1++);
									}
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(OOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(rOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(uOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))));
										
										
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(sOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										
										sno = 6;
										row2 = excelSheet.getRow((short) rowcount1++);
										if(row2 == null){
											row2 = excelSheet.createRow((short) rowcount1++);
										}
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(OOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))));
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(rOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(uOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))));
											
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(sOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											
											sno = 6;
											row2 = excelSheet.getRow((short) rowcount1++);
											if(row2 == null){
												row2 = excelSheet.createRow((short) rowcount1++);
											}

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
												
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
												 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
												

												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
												
												sno = 6;
												row2 = excelSheet.getRow((short) rowcount1++);
												if(row2 == null){
													row2 = excelSheet.createRow((short) rowcount1++);
												}
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
													
											 
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
													* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
													
													
													sno = 6;
													row2 = excelSheet.getRow((short) rowcount1++);
													if(row2 == null){
														row2 = excelSheet.createRow((short) rowcount1++);
													}
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
														
												 
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
												 
										 
									 
				}
			}
		}else{*/
			for (Map row3 : listw) {
				
				Row row2 = excelSheet.createRow((short) record++);
				sno = 1;
				double usdRate = 0.0;
				System.out.println("service_tax"+String.valueOf(row3.get("service_tax")));
				
				Row rowNew = excelSheet.createRow((short) 2);
				
				Cell cellNew = rowNew.createCell((short) 2);
				cellNew.setCellStyle(my_style1);
				cellNew.setCellValue("Tariff Currency");
				
				cellNew = rowNew.createCell((short) 3);
				cellNew.setCellStyle(my_style3);
				cellNew.setCellValue(checkNullVal(String.valueOf(row3.get("currency"))));
				
				rowNew = excelSheet.createRow((short) 3);
				
				cellNew = rowNew.createCell((short) 2);
				cellNew.setCellStyle(my_style1);
				cellNew.setCellValue("Exchange Rate");
				
				cellNew = rowNew.createCell((short) 3);
				cellNew.setCellStyle(my_style3);
				cellNew.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate")))));
			 
				Cell cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("M20");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20d")))));
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20l")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))));*/
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				
				sno = 1;
				 row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("M40");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40l")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
					 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40"))))));
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				 
				sno = 1;
				
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("M45");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("D20");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20"))))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("D40");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("D45");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45"))))));
				
				
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				 
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("R20");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20"))))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("R40");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("OOG20");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20"))))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20"))))));
				
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("OOG40");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40"))))));
												
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("RI20");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("RI40");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				
				row2 = excelSheet.createRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("MH40");

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));*/
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40d")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40l")))));

				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
				 cell1.setCellValue(dfNew.format(usdRate));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))));*/
				 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40"))))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
				* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
				 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40"))))))
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
				
				sno = 1;
				row2 = excelSheet.createRow((short) record++);
				 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("DH40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));*/
					 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40d")))));

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
					 cell1.setCellValue(dfNew.format(usdRate));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40l")))));

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
					 cell1.setCellValue(dfNew.format(usdRate));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));*/
					 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40d"))))
								* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))))
								+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40"))))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))));*/
					 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40d"))))
								* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))))
								+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40"))))));
					 
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
					 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40d"))))
								* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))))
								+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40"))))))
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RH40");

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));*/
					 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40d")))));

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
					 cell1.setCellValue(dfNew.format(usdRate));
					 
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40l")))));

					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
					 cell1.setCellValue(dfNew.format(usdRate));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
					
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));*/
					 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40d"))))
								* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))))
								+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40"))))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))));*/
					 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40d"))))
								* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))))
								+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40"))))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
					 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40d"))))
								* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))))
								+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40"))))))
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("DI20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));*/
						 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20d")))));

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
						 cell1.setCellValue(dfNew.format(usdRate));
						 
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20l")))));

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
						 cell1.setCellValue(dfNew.format(usdRate));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));*/
						 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20"))))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))));*/
						 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("di20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("di20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20"))))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
						 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("di20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("di20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20"))))))
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("DI40");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));*/
							 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40d")))));

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
							 cell1.setCellValue(dfNew.format(usdRate));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40l")))));

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
							 cell1.setCellValue(dfNew.format(usdRate));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));*/
							 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40d"))))
										* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))))
										+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40"))))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))));*/
							 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("di40d"))))
										* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))))
										+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("di40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40"))))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
							 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("di40d"))))
										* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))))
										+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("di40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40"))))))
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("IMCO5.1 / 5.2 20");

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));*/
								 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20d")))));

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
								 cell1.setCellValue(dfNew.format(usdRate));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20l")))));

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
								 cell1.setCellValue(dfNew.format(usdRate));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));*/
								 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20d"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))))
											+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20"))))));
								
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))));*/
								 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20d"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))))
											+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20"))))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
								 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20d"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))))
											+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20"))))))
													* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue(" IMCO 5.1 / 5.2 40");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));*/
									 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40d")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
									 cell1.setCellValue(dfNew.format(usdRate));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40l")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
									 cell1.setCellValue(dfNew.format(usdRate));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));*/
									 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40d"))))
												* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))))
												+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40"))))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))));*/
									 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40d"))))
												* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))))
												+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40"))))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
									 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40d"))))
												* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))))
												+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40"))))))
														* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
									
									//ADDED BY GOKUL FLEXI20 & FLEXI40 CONTAINER
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("FLEXI20");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))));*/
										 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20d")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
										 cell1.setCellValue(dfNew.format(usdRate));
										 
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20l")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
										 cell1.setCellValue(dfNew.format(usdRate));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))));*/
										 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20d"))))
													* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))))
													+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20"))))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20")))));*/
										 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20d"))))
													* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))))
													+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20"))))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
										 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20d"))))
													* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))))
													+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20"))))))
															* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("FLEXI40");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))));*/
											 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40d")))));

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
											 cell1.setCellValue(dfNew.format(usdRate));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))));

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40l")))));

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
											 cell1.setCellValue(dfNew.format(usdRate));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))));*/
											 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40d"))))
														* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))))
														+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40"))))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40")))));*/
											 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40d"))))
														* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))))
														+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40"))))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
											 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40d"))))
														* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))))
														+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40"))))))
																* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
										
									//END
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("MI20");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));*/
							 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20d")))));

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
							 cell1.setCellValue(dfNew.format(usdRate));
							 
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20l")))));

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
							 cell1.setCellValue(dfNew.format(usdRate));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));*/
							 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20d"))))
										* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))))
										+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20"))))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))));*/
							 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20d"))))
										* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))))
										+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20"))))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
							 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20d"))))
										* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))))
										+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20"))))))
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("MI40");

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));*/
								 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40d")))));

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
								 cell1.setCellValue(dfNew.format(usdRate));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40l")))));

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
								 cell1.setCellValue(dfNew.format(usdRate));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));*/
								 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40d"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))))
											+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40"))))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))));*/
								 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40d"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))))
											+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40"))))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
								 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40d"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))))
											+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40"))))))
													* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
								 
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("OOGI20");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));*/
									 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20d")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
									 cell1.setCellValue(dfNew.format(usdRate));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20l")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
									 cell1.setCellValue(dfNew.format(usdRate));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));*/
									 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20d"))))
												* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))))
												+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20"))))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))));*/
									 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20d"))))
												* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))))
												+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20"))))));
									
									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
									 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20d"))))
												* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))))
												+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20"))))))
														* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("OOGI40");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));*/
										 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40d")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40d")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
										 cell1.setCellValue(dfNew.format(usdRate));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40l")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40l")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
										 cell1.setCellValue(dfNew.format(usdRate));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))));
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));*/
										 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40d"))))
													* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))))
													+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40"))))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))));*/
										 cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40d"))))
													* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))))
													+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40"))))));
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										/*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));*/
										 cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40d"))))
													* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))))
													+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40"))))))
															* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax")))) / 100));
										 
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("General Mertic");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
									 cell1.setCellValue(dfNew.format(usdRate));
									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue("");
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue("");
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue("");
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue("");
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("general_mertic")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
									

									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("STEVEDORE");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										 usdRate = Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))) / Double.parseDouble(checkNullVal(String.valueOf(row3.get("exchangerate"))));
										 cell1.setCellValue(dfNew.format(usdRate));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("stevedorecost")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
										
								 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("MUNTAJAT CARGO");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
											
									 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											
											
//ADDED BY SUG
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("TOTAL");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												 cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												// cell.setCellFormula("H"+(6)+"+:H"+(sno));
												
												  //cell.setCellFormula( "SUM("+"H"+(6)+":H"+(record-1) +")");
												 /*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));*/
												 
					cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40"))))))
							+ Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))
							+ Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))
							+ Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												// cell.setCellFormula("I"+(6)+"+H"+(sno));
												  //cell.setCellFormula( "SUM("+"I"+(6)+":I"+(record-1) +")");
												 /*cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) *  Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lflexi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcflexi40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))) +
														 Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));*/
												 
					cell1.setCellValue(((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20d"))))
							* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))))
							+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20l")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("di20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("di20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("di40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("di40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40d"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_flexi40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("flexi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_flexi40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20"))))))
							+ ((Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40d")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))))
									+ (Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40l"))))
											* Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40"))))))
							+ Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic"))))
									* Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))
							+ Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))
							+ Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost"))))); 

												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
											
											//
									 
								 
			}
		/*}*/
		/* int thc=sno;
		
		for (int i = 0; i < 13; i++) {
			excelSheet.autoSizeColumn(i);
		}
		
		if(String.valueOf(row1.get("port")).equalsIgnoreCase("QAHMD")) {
			sno = thc+1;
			record=rowcount;;
			Row row4 = excelSheet.createRow((short) record++);
			
			// COMMENTED BY SUGAND THIS IS THE OLD CODE
			 	
//			Cell cell1 = row4.createCell((short) sno++);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Export");
//			
//			cell1 = row4.createCell((short) sno++);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Import");
//			
//			cell1 = row4.createCell((short) sno++);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("MUNTAJAT CARGO CONTAINERS");
//			
//			cell1 = row4.createCell((short) sno++);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("COST");
//			
//			cell1 = row4.createCell((short) sno++);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("LOCAL");
//			 
//			
//			cell1 = row4.createCell((short) sno++);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("USD");
			
			
			// ADDED BY SUGAND 
			
			Cell cell1 = row4.createCell((short) 1);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("");

				cell1 = row4.createCell((short) 2);
				cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTAINER TYPE");

			
			
			cell1 = row4.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COST");
			
			cell1 = row4.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("EXPORT");
			
			cell1 = row4.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("IMPORT");
			
//			cell1 = row4.createCell((short) 6);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("MUNTAJAT CARGO CONTAINERS");
			
			cell1 = row4.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Total NO: OF CONTAINERS");
			
			
			
			cell1 = row4.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("LOCAL");

			
			cell1 = row4.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");
			
			cell1 = row4.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SERVICE TAX");
			
			// END
	 

//		List<Map<String, Object>> listp = objThcAtUqrDAO.getThcPortCost(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));
//		for (Map row5 : listp) {
//			
//			Row row2 = excelSheet.createRow((short) record++);
//			sno = thc;
//			System.out.println(thc);
//			System.out.println("rowcount"+rowcount);
//			  cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//			
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))));
//			 
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))))/3.63);
//			
//			
//		
//			
//			
//			sno = thc;
//			 row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//		
//
//			 
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m40")))));
//			
//	
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))))/3.63);
//			 
//			sno =thc;
//			
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//			
//
//			 
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m45")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m45")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))))/3.63);
//			
//			
//		
//			
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//			 
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))))/3.63);
//			
//			
//		 
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//		 
//
//			 
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))))/3.63);
//			
//			
//		 
//			
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//		 
//			 
//		 
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d45")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d45")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))))/3.63);
//			
//			
//			
//		
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//
//			 
//			
//		
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_r20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_r20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))))/3.63);
//			 
//			
//			
//			
//			sno =thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//		 
//
//			
//			
//		
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_r40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_r40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("r40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lcr40")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lcr40")))))/3.63);
//			 
//			 
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//		 
//			 
//		 
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oog20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oog20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))))/3.63);
//			 
//			 
//		 
//			
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//			 
//		
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oog40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oog40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))))/3.63);
//			 
//			
//			
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//		 
//
//			
//		 
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_ri20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_ri20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri20")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri20")))))/3.63);
//			 
//			 
//			sno =thc;
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//			 
//			 
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_ri40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_ri40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))))/3.63);
//			 
//			 
//			
//			sno = thc;
//			
//			row2 = excelSheet.createRow((short) record++);
//			 
//			 cell1 = row2.createCell((short) sno++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("");
//
//
//			 
//			
//		
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mh40")))));
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mh40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))));
//			
//			
//			 cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))));
//			
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))));
//			 
//			cell1 = row2.createCell((short) sno++);
//			 cell1.setCellStyle(my_style3);
//			 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//			cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))))/3.63);
//			 
//			
//			
//			
//			sno = thc;
//			row2 = excelSheet.createRow((short) record++);
//			 cell1 = row2.createCell((short) sno++);
//				cell1.setCellStyle(my_style2);
//				cell1.setCellValue("");
//
//
//				
//				 
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_dh40")))));
//				
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_dh40")))));
//				
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))));
//				
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))));
//				
//				cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))));
//				
//				cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))))/3.63);
//				 
//				
//			 
//				
//				sno = thc;
//				row2 = excelSheet.createRow((short) record++);
//				cell1 = row2.createCell((short) sno++);
//				cell1.setCellStyle(my_style2);
//				cell1.setCellValue("");
//
//		
//
//				 
//			 
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_rh40")))));
//				
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_rh40")))));
//				
//				cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))));
//				
//				 cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))));
//				
//				
//				cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))));
//				 
//				cell1 = row2.createCell((short) sno++);
//				 cell1.setCellStyle(my_style3);
//				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))))/3.63);
//				 
//				
//			 
//				sno = thc;
//				row2 = excelSheet.createRow((short) record++);
//				 cell1 = row2.createCell((short) sno++);
//					cell1.setCellStyle(my_style2);
//					cell1.setCellValue("");
//
//
//					 
//				 
//					cell1 = row2.createCell((short) sno++);
//					 cell1.setCellStyle(my_style3);
//					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_di20")))));
//					
//					 cell1 = row2.createCell((short) sno++);
//					 cell1.setCellStyle(my_style3);
//					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_di20")))));
//					
//					cell1 = row2.createCell((short) sno++);
//					 cell1.setCellStyle(my_style3);
//					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))));
//					
//					 cell1 = row2.createCell((short) sno++);
//					 cell1.setCellStyle(my_style3);
//					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))));
//					
//					cell1 = row2.createCell((short) sno++);
//					 cell1.setCellStyle(my_style3);
//					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))));
//					 
//					cell1 = row2.createCell((short) sno++);
//					 cell1.setCellStyle(my_style3);
//					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//					cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))))/3.63);
//					 
//					
//					 
//					
//					
//					sno = thc;
//					row2 = excelSheet.createRow((short) record++);
//					 cell1 = row2.createCell((short) sno++);
//						cell1.setCellStyle(my_style2);
//						cell1.setCellValue("");
//
//					 
//
//						
//						
//					 
//						cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_di40")))));
//						
//						 cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_di40")))));
//						
//						 cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))));
//						
//						 cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))));
//						
//						cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))));
//						 
//						cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))))/3.63);
//						 
//						
//						 
//						sno = thc;
//						row2 = excelSheet.createRow((short) record++);
//						 cell1 = row2.createCell((short) sno++);
//							cell1.setCellStyle(my_style2);
//							cell1.setCellValue("");
//
//						 
//							 
//							
//							 cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_imco20")))));
//							
//							 cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_imco20")))));
//							
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))));
//							
//							 cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))));
//							
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))));
//							 
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))))/3.63);
//							 
//							
//					
//							
//							sno = thc;
//							row2 = excelSheet.createRow((short) record++);
//							 cell1 = row2.createCell((short) sno++);
//								cell1.setCellStyle(my_style2);
//								cell1.setCellValue("");
//
//							 
//
//								 
//								
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_imco40")))));
//								
//								 cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_imco40")))));
//								
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))));
//								
//								 cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))));
//								
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))));
//						 
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))))/3.63);
//						 
//								
//					sno = thc;
//					row2 = excelSheet.createRow((short) record++);
//					 cell1 = row2.createCell((short) sno++);
//						cell1.setCellStyle(my_style2);
//						cell1.setCellValue("");
//
//				 
//
//						
//						
//						cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mi20")))));
//						
//						 cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mi20")))));
//						
//						 cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))));
//						
//						 cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))));
//						
//						cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))));
//						 
//						cell1 = row2.createCell((short) sno++);
//						 cell1.setCellStyle(my_style3);
//						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//						cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))))/3.63);
//						 
//						
//						
//						
//						sno = thc;
//						row2 = excelSheet.createRow((short) record++);
//						 cell1 = row2.createCell((short) sno++);
//							cell1.setCellStyle(my_style2);
//							cell1.setCellValue("");
//
//						 
//
//							 
//							
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mi40")))));
//							
//							 cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mi40")))));
//							
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))));
//							
//							 cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))));
//							
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))));
//							 
//							cell1 = row2.createCell((short) sno++);
//							 cell1.setCellStyle(my_style3);
//							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//							cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))))/3.63);
//							 
//						 
//						 
//							sno = thc;
//							row2 = excelSheet.createRow((short) record++);
//							 cell1 = row2.createCell((short) sno++);
//								cell1.setCellStyle(my_style2);
//								cell1.setCellValue("");
//
//
//								
//								
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oogi20")))));
//								
//								 cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oogi20")))));
//								
//								 cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))));
//								
//								 cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))));
//								
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))));
//							 
//								cell1 = row2.createCell((short) sno++);
//								 cell1.setCellStyle(my_style3);
//								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//								cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))))/3.63);
//							 
//								
//								
//								sno = thc;
//								row2 = excelSheet.createRow((short) record++);
//								 cell1 = row2.createCell((short) sno++);
//									cell1.setCellStyle(my_style2);
//									cell1.setCellValue("");
//
//
//									 
//								  
//									cell1 = row2.createCell((short) sno++);
//									 cell1.setCellStyle(my_style3);
//									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oogi40")))));
//									
//									 cell1 = row2.createCell((short) sno++);
//									 cell1.setCellStyle(my_style3);
//									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oogi40")))));
//									
//									cell1 = row2.createCell((short) sno++);
//									 cell1.setCellStyle(my_style3);
//									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))));
//									
//									 cell1 = row2.createCell((short) sno++);
//									 cell1.setCellStyle(my_style3);
//									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))));
//									
//									cell1 = row2.createCell((short) sno++);
//									 cell1.setCellStyle(my_style3);
//									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))));
//									 
//									cell1 = row2.createCell((short) sno++);
//									 cell1.setCellStyle(my_style3);
//									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
//									cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))))/3.63);
//									 
//									
//								 
//							 
//							 
//		    }
	    } */
		
 
	}
	
	
	writeExcel(workbook, path, voyage,name);
	ExportLogBean exportLogBean = new ExportLogBean();
	exportLogBean.setFormcode(Formcode);
	exportLogBean.setExporttype(Exporttype);
	exportLogBean.setExportName(ExportName);
	exportdao.InsertExportLog(exportLogBean);
	
	
		}catch(Exception e){
			e.printStackTrace();
			e.getStackTrace();
			e.getMessage();
		}
	
	}
	

	private static void writeExcel(HSSFWorkbook myWorkBook, String filePath, String voyage,String name) {
		//filePath="D:/Ubir";
		String l_str_file_out = filePath + "/"+name+".xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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
	public static String returnEmptyForNull(String inputString) {
		String s = "";
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = "";
		} else {
			s = inputString;
		}
		return s;
	}
	
	public static double returnEmptyForDouble(String inputString) {
		double s = 0.0;
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = 0.0;
		} else {
			s=Double.parseDouble(inputString);
		}
		return s;
	}
	@Override
	public EstimatesResultBean slotcostExcel(String path,String voyage,String filename) {
		EstimatesResultBean bean=new EstimatesResultBean();
		String Formcode = "F0199";
		String Exporttype=".xls";
		String ExportName="InvoiceReport";
		
		try{
			Workbook wb = new XSSFWorkbook();
		 

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			

			// sheet1.setAutobreaks(true);

		 

			Font font2 = wb.createFont();
			 
			
			CellStyle style2 = wb.createCellStyle();
			style2.setBorderBottom((short) 1);
			style2.setBorderTop((short) 1);
			style2.setBorderRight((short) 1);
			style2.setBorderLeft((short) 1);
		
			
			Sheet sheet1  =null;
			
			
			List<List<Map<String, Object>>> list= objThcAtUqrDAO.getSlotCost(voyage);
			for (int i = 0; i < list.size(); i++) {
				int rowIndx = 4;
				List<Map<String, Object>> rows = list.get(i);
				if (rows != null && rows.size() > 0) {

					System.out.println(
							String.valueOf(rows.get(0).get("pol")) + "-" + String.valueOf(rows.get(0).get("pod")));
					sheet1 = wb.createSheet(
							String.valueOf(rows.get(0).get("pol")) + "-" + String.valueOf(rows.get(0).get("pod")));
					sheet1.setFitToPage(true);
					sheet1.setMargin((short) 0, 0.20);
					sheet1.setMargin((short) 1, 0.20);
					sheet1.setMargin((short) 2, 0.20);
					sheet1.setMargin((short) 3, 0.20);

					PrintSetup ps = sheet1.getPrintSetup();
					Heading(sheet1, wb);
					for (Map<String, Object> data : rows) {
						int count = 0;
						Row row1 = sheet1.createRow(rowIndx++);

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("quotation_no"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("pol"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("pod"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("mlo_short_name"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("stack"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("slot"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M20"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M40"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M45"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D40"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D45"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R40"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG40"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI20"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI40"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI_20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI_40"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IMCO_20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IMCO_40"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI40"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI20"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI40"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG_SLOT_LOSS"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M40_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M45_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D40_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D45_RATE"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R40_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG40_RATE"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI20_RATE"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI40_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI40_RATE"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM40_RATE"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI40_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI20_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI40_RATE"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("oog_loss_rate"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M40_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M45_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D40_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D45_REV"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R40_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG40_REV"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI20_REV"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI40_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI4_REV0"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM40_REV"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI40_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI20_REV"))));
						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI40_REV"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("oog_loss_rev"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("rev"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("noofteus"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("rebate"))));

						cell = row1.createCell((short) count++);
						cell.setCellStyle(style2);
						cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("total"))));

					}
					sheet1.setDefaultColumnWidth(20);

//					XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
//
//					style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
//					style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
//					style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
//					style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
//					style5.setFillBackgroundColor(IndexedColors.YELLOW.getIndex());
//					style5.setAlignment(style5.ALIGN_CENTER);
//					style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
//					style5.setFillPattern(style5.SOLID_FOREGROUND);
					
					XSSFCellStyle style5 =  (XSSFCellStyle) wb.createCellStyle();
					style5.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					style5.setBorderRight(XSSFCellStyle.BORDER_THIN);
					style5.setBorderTop(XSSFCellStyle.BORDER_THIN);
					style5.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					style5.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
					style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
					style5.setFillForegroundColor(HSSFColor.YELLOW.index);
					style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 200);
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font1.setFontHeightInPoints((short) 10);
					style5.setFont(font1);

					int Rowrf = 4;
					rowIndx = rowIndx + 1;

					List<List<Map<String, Object>>> list1 = objThcAtUqrDAO.getwightOverTues(voyage);
					List<Map<String, Object>> rows1 = list1.get(i);

					for (Map<String, Object> data1 : rows1) {

						if (String.valueOf(rows.get(0).get("pol")).equalsIgnoreCase(String.valueOf(data1.get("pol")))
								&& String.valueOf(rows.get(0).get("pod"))
										.equalsIgnoreCase(String.valueOf(data1.get("pod")))) {
							Row row1 = sheet1.createRow(rowIndx);

							cell = row1.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("TOTAL");

							cell = row1.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellFormula("SUM(BS" + (Rowrf+1) + ":BS" + (rowIndx - 1) + ")");

							cell = row1.createCell((short) 71);
							cell.setCellStyle(style2);
							cell.setCellFormula("SUM(BT" + (Rowrf+1) + ":BT" + (rowIndx - 1) + ")");

							cell = row1.createCell((short) 72);
							cell.setCellStyle(style2);
							cell.setCellFormula("SUM(BU" + (Rowrf+1) + ":BU" + (rowIndx - 1) + ")");

							rowIndx = rowIndx + 1;

							Row row2 = sheet1.createRow(rowIndx);

							cell = row2.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("Total Weight");

							cell = row2.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("totalweight"))));

							rowIndx = rowIndx + 1;

							Row row3 = sheet1.createRow(rowIndx);

							cell = row3.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("Ton based TEUs");

							double tusValue = returnEmptyForDouble(String.valueOf(data1.get("tus")));

							cell = row3.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellFormula("ROUND(BS" + (rowIndx) + "/" + tusValue + ", 0)");

							rowIndx = rowIndx + 1;

							Row row4 = sheet1.createRow(rowIndx);

							cell = row4.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("Max TEUs");

							cell = row4.createCell((short) 70);
							cell.setCellStyle(style2);
							//cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("maxTeus"))));
							cell.setCellFormula("MAX(BS" + (rowIndx) + ",BS" + (rowIndx-2) + ")");

							rowIndx = rowIndx + 1;

							Row row5 = sheet1.createRow(rowIndx);

							cell = row5.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("REEFER Count");

							cell = row5.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("reefSurchargeCount"))));

							rowIndx = rowIndx + 1;

							Row row6 = sheet1.createRow(rowIndx);

							cell = row6.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("IMCO Count");

							cell = row6.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("imcoSurchargeCount"))));

							rowIndx = rowIndx + 1;

							Row row7 = sheet1.createRow(rowIndx);

							cell = row7.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("REEFER Surcharge Rate");

							cell = row7.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("reefSurchargeRate"))));

							rowIndx = rowIndx + 1;

							Row row8 = sheet1.createRow(rowIndx);

							cell = row8.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("IMCO Surcharge Rate");

							cell = row8.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("imcoSurchargeRate"))));

							rowIndx = rowIndx + 1;

							Row row9 = sheet1.createRow(rowIndx);

							cell = row9.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("TEUs Rate");

							cell = row9.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue(returnEmptyForDouble(String.valueOf(data1.get("tusRate"))));

							rowIndx = rowIndx + 2;

							Row row10 = sheet1.createRow(rowIndx);

							cell = row10.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("WeightOverTeu Slot Cost");

							cell = row10.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue("=(Max TEUs * TEUs Rate) + (REEFER Count * REEFER Surcharge Rate) + (IMCO Count * IMCO Surcharge Rate)");

							cell = row10.createCell((short) 71);
							cell.setCellStyle(style2);
							cell.setCellValue("");

							cell = row10.createCell((short) 72);
							cell.setCellStyle(style2);
							cell.setCellValue("");

							cell = row10.createCell((short) 73);
							cell.setCellStyle(style2);
							cell.setCellValue("");
							
							sheet1.addMergedRegion(new CellRangeAddress(rowIndx, rowIndx, 70, 73));

							rowIndx = rowIndx + 1;

							Row row11 = sheet1.createRow(rowIndx);

							cell = row11.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("WeightOverTeu Slot Cost");

							cell = row11.createCell((short) 70);
							cell.setCellStyle(style2);
							String formula =
								    "ROUND((" +
								    "BS" + (rowIndx - 7) + "*BS" + (rowIndx - 2) + ")+" +
								    "(" + "BS" + (rowIndx - 6) + "*BS" + (rowIndx - 4) + ")+" +
								    "(" + "BS" + (rowIndx - 5) + "*BS" + (rowIndx - 3) + ")" +
								    ", 0)";
							cell.setCellFormula(formula);

							rowIndx = rowIndx + 2;

							Row row12 = sheet1.createRow(rowIndx);

							cell = row12.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("Final Slot Cost");

							cell = row12.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellValue("=Max(Normal Slot Cost, WeightOverTeu Slot Cost)");

							cell = row12.createCell((short) 71);
							cell.setCellStyle(style2);
							cell.setCellValue("");

							sheet1.addMergedRegion(new CellRangeAddress(rowIndx, rowIndx, 70, 71));

							rowIndx = rowIndx + 1;

							Row row13 = sheet1.createRow(rowIndx);

							cell = row13.createCell((short) 69);
							cell.setCellStyle(style5);
							cell.setCellValue("Final Slot Cost");

							cell = row13.createCell((short) 70);
							cell.setCellStyle(style2);
							cell.setCellFormula("MAX(BU" + (rowIndx - 13) + ",BS" + (rowIndx - 2) + ")");

						}
					}
				}
			}
			FileOutputStream fileOut = new FileOutputStream(ConfigurationProps.exportFilesPath + "/" + filename + ".xlsx");

			wb.write(fileOut);
			fileOut.close();
		bean.setSuccess(true);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		// font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		// cellStyle.setFillBackgroundColor(HSSFColor.YELLOW.index);
		// cellStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private void Heading(Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		
		
		XSSFCellStyle style2 = (XSSFCellStyle) wb.createCellStyle();
		 
		headerFont.setBold(true);
		style2.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
		style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style2.setFont(headerFont);
		style2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		
		
		XSSFCellStyle style1 = (XSSFCellStyle) wb.createCellStyle();
		 
		headerFont.setBold(true);
		style1.setFillForegroundColor(IndexedColors.BLUE_GREY.getIndex());
		style1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style1.setFont(headerFont);
		style1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		
		XSSFCellStyle style3 = (XSSFCellStyle) wb.createCellStyle();
		 
		headerFont.setBold(true);
		style3.setFillForegroundColor(IndexedColors.CORAL.getIndex());
		style3.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style3.setFont(headerFont);
		style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
		
		CellStyle cellStyle1 = wb.createCellStyle();
		cellStyle1.setBorderBottom((short) 1);
		cellStyle1.setBorderTop((short) 1);
		cellStyle1.setBorderRight((short) 1);
		cellStyle1.setBorderLeft((short) 1);

		int count = 0;
		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("STACK");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SLOT");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style1);
		cell.setCellValue("LOADINGS");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 6, (short) 26));
		 
		cell = row1.createCell((short) 27);
		cell.setCellStyle(style2);
		cell.setCellValue("RATE");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 27, (short) 47));
		
		cell = row1.createCell((short) 48);
		cell.setCellStyle(style3);
		cell.setCellValue("SLOT FREGIHT");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 48, (short) 68));
		
		cell = row1.createCell((short) 69);
		cell.setCellStyle(style5);
		cell.setCellValue("TOTAL FRT");
		
		cell = row1.createCell((short) 70);
		cell.setCellStyle(style5);
		cell.setCellValue("TOTAL TEU");
		

		cell = row1.createCell((short) 71);
		cell.setCellStyle(style5);
		cell.setCellValue("TOTAL REBATE");
		
		cell = row1.createCell((short) 72);
		cell.setCellStyle(style5);
		cell.setCellValue("NET SLOT COST ");
		 

		
		row1 = sheet1.createRow(3);
 
		count=0;
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("M45");	
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("D45");
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("R20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("R40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("RI20");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("RI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("FLEXI 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("FLEXI 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue(" IMCO 5.1 / 5.2 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue(" IMCO 5.1 / 5.2 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("DI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("DI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("MI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("MI40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG SLOT LOSS");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("M45");	
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("D45");
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("R20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("R40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("OOG20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("OOG40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("RI20");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("RI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("FLEXI 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("FLEXI 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue(" IMCO 5.1 / 5.2 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue(" IMCO 5.1 / 5.2 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("DI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("DI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("MI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("MI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("OOG SLOT LOSS");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("M45");	
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("D45");
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("R20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("R40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("OOG20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("OOG40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("RI20");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("RI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("FLEXI 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("FLEXI 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue(" IMCO 5.1 / 5.2 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue(" IMCO 5.1 / 5.2 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("DI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("DI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("MI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("MI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("OOG SLOT LOSS");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
 
	}
	
	
	@Override
	public void excellExport(ThcAtUqrBean objLeaseAgreementReportBean ,
			String pdfFile) {
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style1.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style1.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			XSSFCellStyle my_style4a = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4a.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font2a = workbook.createFont();

			font2a.setFontName("Arial");
			font2a.setFontHeight((short) 200);
			font2a.setColor(HSSFColor.BLACK.index);
			font2a.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2a.setFontHeightInPoints((short) 10);
			my_style4a.setFont(font2a);
			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			XSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font9 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style9.setFont(font9);
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font10 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style10.setFont(font10);
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font11 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font11.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style11.setFont(font11);
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font12 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font12.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style12.setFont(font12);
			XSSFCellStyle subHeaderStyle1 = workbook.createCellStyle();
			subHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			subHeaderStyle1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
//			subHeaderStyle1.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle1.setFillForegroundColor(HSSFColor.WHITE.index);
			subHeaderStyle1.setFillPattern(my_style.SOLID_FOREGROUND);
             Font font101 = workbook.createFont();
			font11.setFontHeight((short) 200);
			font11.setFontName("Arial");
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setColor(HSSFColor.BLACK.index);
			font11.setFontHeightInPoints((short) 10);
			subHeaderStyle1.setFont(font101);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("THC");
			XSSFSheet excelSheet1 = workbook.createSheet("THC with Invoice Details");
			XSSFSheet excelSheet2 = workbook.createSheet("THC with Container Details");
			XSSFSheet excelSheet3 = workbook.createSheet("THC ContainerType wise Details");

			// set main header
			setExcelMainHeader(excelSheet, my_style, objLeaseAgreementReportBean, my_style4);
			setExcelMainHeader1(excelSheet1, my_style, objLeaseAgreementReportBean, my_style4);
			setExcelMainHeader2(excelSheet2, subHeaderStyle1, objLeaseAgreementReportBean);
			setExcelMainHeader3(excelSheet3, subHeaderStyle1, objLeaseAgreementReportBean);

			// set header
			setExcelHeader(excelSheet, my_style5);
			setExcelHeader1(excelSheet1, my_style5);
			setExcelHeader2(excelSheet2, my_style5);
			setExcelHeader3(excelSheet3, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, objLeaseAgreementReportBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8,my_style9, my_style10, my_style11);
	    	setExcelRows1(workbook, excelSheet1, objLeaseAgreementReportBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8,my_style9, my_style10, my_style11 );
	    	
	    	List<ThcAtUqrBean> list = new ArrayList<>();
			list= objThcAtUqrDAO.ListContainer(objLeaseAgreementReportBean);
		    setExcelRows2(workbook, excelSheet2, list, my_style2, my_style3, my_style4, my_style4a, my_style5, my_style6,
				my_style7, my_style8,my_style9, my_style10, my_style11 );

	    	List<ThcAtUqrBean> listnew = new ArrayList<>();
	    	listnew= objThcAtUqrDAO.ListContainerNew(objLeaseAgreementReportBean);
		    setExcelRows3(workbook, excelSheet3, listnew, my_style2, my_style3, my_style4, my_style4a, my_style5, my_style6,
				my_style7, my_style8,my_style9, my_style10, my_style11 );
			// export excell
			writeExcel(workbook, pdfFile);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, ThcAtUqrBean bean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		
		String Formcode = "F0199";
		String Exporttype=".xls";
		String ExportName="THCBREAKUP";
		try {

			for (ThcAtUqrBean objLeaseAgreementReportBean1 : SearchList(bean)) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getJvNo());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getJvDate());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getNarration());


				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getVesselId());
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getVoyageNo());
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getPort());
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getDebit());
				
	

		
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getCredit());
				
	

		
				

		
				
				/*
				 * for (int i = 0; i < 11; i++) { if (i == 4 || i == 7 || i == 9
				 * | i == 10) { excelSheet.autoSizeColumn(i); } }
				 */
			}
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelRows1(XSSFWorkbook workbook, XSSFSheet excelSheet1, ThcAtUqrBean bean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8,XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		try {

			for (ThcAtUqrBean objLeaseAgreementReportBean1 : List(bean)) {

				Row row1 = excelSheet1.createRow((short) record++);
				row1.setHeight((short) 350);

				
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getJournal_no());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getJournal_credit());

				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getJournal_creditusd());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getInvoice_no());
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getPort());
				
	
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM20rate());
				
			
				
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM20qty());
				
			
				
				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM20());
				
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM40rate());
				
			
				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM40qty());
				
		
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM40());
				
			
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM45rate());
				
			
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM45qty());
				
			
				
				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getM45());
				
				
			
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD20rate());
			
				
			
				
				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD20qty());
				
				
				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD20());
				
				
				
				
				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD40rate());
			
				
				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD40qty());
				
				
				cell1 = row1.createCell((short) 19);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD40());
				
				
				
				cell1 = row1.createCell((short) 20);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD45rate());
				
				
				cell1 = row1.createCell((short) 21);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD45qty());
				
				
				cell1 = row1.createCell((short) 22);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getD45());
				
				cell1 = row1.createCell((short) 23);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getR20rate());
				
				
				cell1 = row1.createCell((short) 24);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getR20qty());
				
				
				cell1 = row1.createCell((short) 25);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getR20());
				
				
				cell1 = row1.createCell((short) 26);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getR40rate());
			
				
				cell1 = row1.createCell((short) 27);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getR40qty());
				
					
				cell1 = row1.createCell((short) 28);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objLeaseAgreementReportBean1.getR40());
			/*	  for (int i = 0; i < 11; i++) { if (i == 4 || i == 7 || i == 9
				| i == 10) { excelSheet.autoSizeColumn(i); } }*/
				 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRows2(XSSFWorkbook workbook, XSSFSheet excelSheet1, List<ThcAtUqrBean> bean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle subHeaderStyle1, XSSFCellStyle my_style4a, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8,XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		try {
		
		

			for (ThcAtUqrBean objLeaseAgreementReportBean1 : bean) {

				Row row1 = excelSheet1.createRow((short) record++);
				row1.setHeight((short) 350);

				
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getPort());

				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getContainerNo());
				
				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getVesselId());
				
			    cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getVoyageNo());
		
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getContainerType());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getLoadDischarge());
			
		        cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getRate());
					 
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getGst());

				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getAmount());

				
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getExVoayge());
				
				cell1 = row1.createCell((short) 10);	
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue("");
			
			
				 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRows3(XSSFWorkbook workbook, XSSFSheet excelSheet1, List<ThcAtUqrBean> bean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle subHeaderStyle1, XSSFCellStyle my_style4a, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8,XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		try {
		
		

			for (ThcAtUqrBean objLeaseAgreementReportBean1 : bean) {

				Row row1 = excelSheet1.createRow((short) record++);
				row1.setHeight((short) 350);

				
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getPort());
				
				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getVesselId());
				
			    cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getVoyageNo());
		
				
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getContainerType());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getContainerCount());
			
		        cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getRate());
					 
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getGst());

				
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getAmount());

				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue(objLeaseAgreementReportBean1.getExVoayge());
				
				cell1 = row1.createCell((short) 9);	
				cell1.setCellStyle(subHeaderStyle1);
				cell1.setCellValue("");
			
			
				 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/THCBREAKUP.xls";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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

	public void setMergingStyle(Row row, XSSFCellStyle subHeaderStyle1, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(subHeaderStyle1);
		}

	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
        	cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("JV NO");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("JV DATE");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("NARRATION");
			excelSheet.setColumnWidth(8, (short) ((50 * 7) / ((double) 1 / 30)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("PORT");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("TC AMOUNT");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("BC AMOUNT");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelHeader1(XSSFSheet excelSheet1, XSSFCellStyle subHeaderStyle1) {
		try {

			Row row1 = excelSheet1.createRow((short) 1);
			excelSheet1.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
            cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("JV No");
			excelSheet1.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("JV TC AMOUNT");
			excelSheet1.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("JV BC AMOUNT");
			excelSheet1.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("INVOICE NO");
			excelSheet1.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("PORT");
			excelSheet1.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M20-RATE");
			excelSheet1.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M20-Qty");
			excelSheet1.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M20");
			excelSheet1.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M40-RATE");
			excelSheet1.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M40-Qty");
			excelSheet1.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M40");
			excelSheet1.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
		
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M45-RATE");
			excelSheet1.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M45-Qty");
			excelSheet1.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("M45");
			excelSheet1.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D20-RATE");
			excelSheet1.setColumnWidth(14, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D20-Qty");
			excelSheet1.setColumnWidth(15, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D20");
			excelSheet1.setColumnWidth(16, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D40-RATE");
			excelSheet1.setColumnWidth(17, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D40-Qty");
			excelSheet1.setColumnWidth(18, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D40");
			excelSheet1.setColumnWidth(19, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D45-RATE");
			excelSheet1.setColumnWidth(20, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D45-Qty");
			excelSheet1.setColumnWidth(21, (short) ((30 * 7) / ((double) 1 / 20)));
		
			
			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("D45");
			excelSheet1.setColumnWidth(22, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("R20-RATE");
			excelSheet1.setColumnWidth(23, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("R20-Qty");
			excelSheet1.setColumnWidth(24, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			
			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("R20");
			excelSheet1.setColumnWidth(25, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("R40-RATE");
			excelSheet1.setColumnWidth(26, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 27);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("R40-Qty");
			excelSheet1.setColumnWidth(27, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 28);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("R40");
			excelSheet1.setColumnWidth(28, (short) ((30 * 7) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelHeader2(XSSFSheet excelSheet1, XSSFCellStyle subHeaderStyle1) {
		try {

			Row row1 = excelSheet1.createRow((short) 1);
			excelSheet1.createFreezePane(0, 2);
			row1.setHeight((short) 350);
			//setMergingStyle(row1, subHeaderStyle1, 0, 10);

			Cell cell1 = row1.createCell((short) 0);
            cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("PORT");
			excelSheet1.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

            cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("CONTAINER NUMBER");
			excelSheet1.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
	         cell1 = row1.createCell((short) 2);
		     cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("VESSEL");
			 excelSheet1.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
		     cell1 = row1.createCell((short) 3);
			 cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("VOYAGE");
			 excelSheet1.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
			 cell1 = row1.createCell((short) 4);
			 cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("CONTAINER TYPE");
			 excelSheet1.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));

			 cell1 = row1.createCell((short) 5);
			 cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("DISCHARGE/LOAD DETAILS");
			 excelSheet1.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("RATE");
			excelSheet1.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			  
		    cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("GST");
			excelSheet1.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

            cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("AMOUNT");
			excelSheet1.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));

            cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("EX VOYAGE");
			excelSheet1.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("LOAD VESSEL");
			excelSheet1.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelHeader3(XSSFSheet excelSheet1, XSSFCellStyle subHeaderStyle1) {
		try {

			Row row1 = excelSheet1.createRow((short) 1);
			excelSheet1.createFreezePane(0, 2);
			row1.setHeight((short) 350);
			//setMergingStyle(row1, subHeaderStyle1, 0, 10);

			Cell cell1 = row1.createCell((short) 0);
            cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("PORT");
			excelSheet1.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
	         cell1 = row1.createCell((short) 1);
		     cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("VESSEL");
			 excelSheet1.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
		     cell1 = row1.createCell((short) 2);
			 cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("VOYAGE");
			 excelSheet1.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
			 cell1 = row1.createCell((short) 3);
			 cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("CONTAINER TYPE");
			 excelSheet1.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));

			 cell1 = row1.createCell((short) 4);
			 cell1.setCellStyle(subHeaderStyle1);
			 cell1.setCellValue("CONTAINER COUNT");
			 excelSheet1.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("RATE");
			excelSheet1.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			  
		    cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("GST");
			excelSheet1.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));

            cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("AMOUNT");
			excelSheet1.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

            cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("EX VOYAGE");
			excelSheet1.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(subHeaderStyle1);
			cell1.setCellValue("LOAD VESSEL");
			excelSheet1.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle1,
			ThcAtUqrBean objLeaseAgreementReportBean, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		Cell cell = row.createCell((short) 0);
		
		excelSheet.addMergedRegion(new CellRangeAddress(0, 0,0 , 7));
		setMergingStyle(row, subHeaderStyle1, 0, 7);	
		
		cell.setCellValue("THC JV details");
		cell.setCellStyle(subHeaderStyle1);
		setMergingStyle(row, subHeaderStyle1, 1, 1);
	}
	private void setExcelMainHeader1(XSSFSheet excelSheet1, XSSFCellStyle subHeaderStyle1,
			ThcAtUqrBean objLeaseAgreementReportBean, XSSFCellStyle my_style4) {
		Row row = excelSheet1.createRow((short) 0);
		Cell cell = row.createCell((short) 0);
		
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 0,0 , 28));
		setMergingStyle(row, subHeaderStyle1, 0, 28);	
		cell.setCellValue("THC with Invoice Details");
		cell.setCellStyle(subHeaderStyle1);
		setMergingStyle(row, subHeaderStyle1, 1, 1);
	}
	private void setExcelMainHeader2(XSSFSheet excelSheet1, XSSFCellStyle subHeaderStyle1,
			ThcAtUqrBean objLeaseAgreementReportBean) {

		Row row = excelSheet1.createRow((short) 0);
		Cell cell = row.createCell((short) 0);
		
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 0,0 , 10));
		setMergingStyle(row, subHeaderStyle1, 0, 10);	
		cell.setCellValue("THC with Container Details");
		cell.setCellStyle(subHeaderStyle1);
	setMergingStyle(row, subHeaderStyle1, 1, 1);
	}
	private void setExcelMainHeader3(XSSFSheet excelSheet1, XSSFCellStyle subHeaderStyle1,
			ThcAtUqrBean objLeaseAgreementReportBean) {

		Row row = excelSheet1.createRow((short) 0);
		Cell cell = row.createCell((short) 0);
		
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 0,0 , 10));
		setMergingStyle(row, subHeaderStyle1, 0, 9);	
		cell.setCellValue("THC ContainerType Details");
		cell.setCellStyle(subHeaderStyle1);
	setMergingStyle(row, subHeaderStyle1, 1, 1);
	}

	@Override
	public ThcAtUqrResultBean thcUQrExcelExportDA(String exportFilesPath, String voyage, String vessel, String filename, String port) {
		// TODO Auto-generated method stub


		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();

		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style6 = workbook.createCellStyle();
		my_style6.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style6.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style6.setAlignment(my_style6.ALIGN_CENTER);
		my_style6.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style6.setFillPattern(my_style6.SOLID_FOREGROUND);
		Font font0 = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style6.setFont(font0);
		
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		
		HSSFCellStyle my_style11 = workbook.createCellStyle();
		my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style11.setAlignment(my_style.ALIGN_CENTER);
		my_style11.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style11.setWrapText(true);
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 200);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font11.setFontHeightInPoints((short) 10);
		my_style11.setFont(font11);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		List<ThcAtUqrBean> list11 = objThcAtUqrDAO.getvoyagePort1(voyage);

		List<Map<String, Object>> list1 = objThcAtUqrDAO.getvoyagePort(voyage);

		List<Map<String, Object>> list = new ArrayList<>();
		
		for (Map row1 : list1) {
			String[] ports = port.split("-");
			
			if(ports[0].trim().equalsIgnoreCase(String.valueOf(row1.get("port_sequence")))){
				list.add(row1);
			}
		}
		for (Map row1 : list) {
			
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(String.valueOf(row1.get("port_sequence")) + "-" +String.valueOf(row1.get("port")) );
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 12));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(voyage   +" - " +String.valueOf(row1.get("port")));
			cell.setCellStyle(my_style);

			 
  
			record++;
			 int rowcount=record++;
			 int rowcount1=5;
			 List<ThcAtUqrBean>  listw1 = objThcAtUqrDAO.getThcCost1(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));

			List<Map<String, Object>> listw = objThcAtUqrDAO.getThcCost(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));
			
			setExcelHeader(workbook , excelSheet, my_style1,my_style11, rowcount,String.valueOf(row1.get("port")), listw);
			
			
			if("PSA".equalsIgnoreCase(String.valueOf(row1.get("port"))) && listw.size() > 1){
				
				double M20=0,M40=0,M45=0,D20=0,D40=0,D45=0,R20=0,R40=0,OOG20=0,OOG40=0,RI20=0,RI40=0,MH40=0,DH40=0,RH40=0,DI20=0,DI40=0,IMCO20=0, IMCO40=0,MI20=0,MI40=0,OOGI20=0,OOGI40=0;
				
				double rM20=0,rM40=0,rM45=0,rD20=0,rD40=0,rD45=0,rR20=0,rR40=0,rOOG20=0,rOOG40=0,rRI20=0,rRI40=0,rMH40=0,rDH40=0,rRH40=0,rDI20=0,rDI40=0,rIMCO20=0,rIMCO40=0,rMI20=0,rMI40=0,rOOGI20=0,rOOGI40=0;
				
				double uM20=0,uM40=0,uM45=0,uD20=0,uD40=0,uD45=0,uR20=0,uR40=0,uOOG20=0,uOOG40=0,uRI20=0,uRI40=0,uMH40=0,uDH40=0,uRH40=0,uDI20=0,uDI40=0,uIMCO20=0,uIMCO40=0,uMI20=0,uMI40=0,uOOGI20=0,uOOGI40=0;
				
				double sM20=0,sM40=0,sM45=0,sD20=0,sD40=0,sD45=0,sR20=0,sR40=0,sOOG20=0,sOOG40=0,sRI20=0,sRI40=0,sMH40=0,sDH40=0,sRH40=0,sDI20=0,sDI40=0,sIMCO20=0,sIMCO40=0,sMI20=0,sMI40=0,sOOGI20=0,sOOGI40=0;
				
				
				for (Map row3 : listw) {
					
					if("regular".equalsIgnoreCase(checkNullVal(String.valueOf(row3.get("load_type"))))){

						
						
						Row row2 = excelSheet.createRow((short) record++);
						sno = 1;
						System.out.println("service_tax"+String.valueOf(row3.get("service_tax")));
					 
						Cell cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("M20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
						
						M20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20"))));
						
						rM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20"))));
						
						
						uM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))));
						
						
						sM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						
						sno = 1;
						 row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("M40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
						
						M40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40"))));
						
						rM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40"))));
						
						
						uM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))));
						 sM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("M45");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
						
						M45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45"))));
						
						rM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45"))));
						
						
						 uM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))));
						
						sM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("D20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
						
						D20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20"))));
						
						 rD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20"))));
						
						
						uD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))));
						

						sD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("D40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
						
						 D40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40"))));
						
						rD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40"))));
						
						
						uD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))));
						
						sD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("D45");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
						
						 D45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45"))));
						
						rD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45"))));
						
						
						
						
						uD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))));
						
						
						sD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("R20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
						
						R20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20"))));
						
						rR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20"))));
						 
						uR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))));
						
						sR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("R40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
						
						R40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40"))));
						
						rR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40"))));
						 
						
						 uR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))));
						
						sR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("OOG20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
						
						 OOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20"))));
						
						rOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20"))));
						 
						 
						uOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))));
						
						
						
						sOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("OOG40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
						
						OOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40"))));
						
						rOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40"))));
						 
						
						 uOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))));
						
														
						 sOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RI20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
						
						RI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20"))));
						
						rRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20"))));
						 
						
						 uRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))));
						
						
						 sRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RI40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
						
						RI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40"))));
						
						rRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40"))));
						 
						
						 uRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))));
						
						 sRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("MH40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
						
						MH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40"))));
						
						rMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40"))));
						 
						
						uMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40")))));
						
						sMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("DH40");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
							
							DH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))));
							
							rDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))));
							 
							
							uDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
							
							sDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("RH40");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
							
							RH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40"))));
							
							
							rRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40"))));
							 
							
							uRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40")))));
							
							
							sRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
							
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("DI20");

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
								
								DI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20"))));
								
								rDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20"))));
								 
								
								uDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))));
								
								 sDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
								
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("DI40");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
									
									DI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40"))));
									
									rDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40"))));
									 
									
									 uDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))));
									
									 sDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("IMCO5.1 / 5.2 20");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
										
										IMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20"))));
										
										rIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20"))));
										 
										
										
										uIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))));
										
										
										 sIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue(" IMCO 5.1 / 5.2 40");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
											
											IMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40"))));
											
											rIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40"))));
											 
											
											 uIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))));
											
											sIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("MI20");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
									
									MI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20"))));
									
									rMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20"))));
									 
									
									uMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))));
									
									sMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("MI40");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
										
										MI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40"))));
										
										rMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40"))));
										 
										
										 uMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))));
										
										
										sMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("OOGI20");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
											
											OOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20"))));
											
											rOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20"))));
											
											uOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))));
											
											
											
											
											sOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
											
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("OOGI40");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
												
												OOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40"))));
												
												rOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40"))));
												 
												
												 uOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))));
												
												
												
												sOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
												
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("General Mertic");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
											

											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("STEVEDORE");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
												
										 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
												
												
												sno = 1;
												row2 = excelSheet.createRow((short) record++);
												 cell1 = row2.createCell((short) sno++);
													cell1.setCellStyle(my_style2);
													cell1.setCellValue("");

													 cell1 = row2.createCell((short) sno++);
													cell1.setCellStyle(my_style2);
													cell1.setCellValue("MUNTAJAT CARGO");

													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
													
											 
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
											 
										 
					
						} else {
							
						Row row2 = excelSheet.getRow((short) rowcount1++);
						sno = 6;
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
					 
						Cell cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(M20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						
						sno = 6;
						 row2 =excelSheet.getRow((short) rowcount1++);
						 if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(M40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(M45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						 
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(D20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))));
						
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(D40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(D45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
						
						
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(R20 +Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
						 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(R40 +Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(OOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
						 
						 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))));
						
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(OOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))));
						
														
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(RI20  + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(RI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(MH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(DH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(rDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(uDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(sDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							sno = 6;
							row2 = excelSheet.getRow((short) rowcount1++);
							if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(RH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
							
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(rRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(uRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))));
							
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(sRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							
							sno = 6;
							row2 = excelSheet.getRow((short) rowcount1++);
							if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(DI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(rDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(uDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(sDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								
								sno = 6;
								row2 = excelSheet.getRow((short) rowcount1++);
								if(row2 == null){
									row2 = excelSheet.createRow((short) rowcount1++);
								}
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(DI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(rDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(uDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(sDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 6;
									row2 = excelSheet.getRow((short) rowcount1++);
									if(row2 == null){
										row2 = excelSheet.createRow((short) rowcount1++);
									}
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(IMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(rIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
										 
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(uIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))));
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(sIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										sno = 6;
										row2 = excelSheet.getRow((short) rowcount1++);
										if(row2 == null){
											row2 = excelSheet.createRow((short) rowcount1++);
										}
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(IMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(rIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(uIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(sIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 6;
								row2 = excelSheet.getRow((short) rowcount1++);
								if(row2 == null){
									row2 = excelSheet.createRow((short) rowcount1++);
								}
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(MI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(rMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(uMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(sMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 6;
									row2 = excelSheet.getRow((short) rowcount1++);
									if(row2 == null){
										row2 = excelSheet.createRow((short) rowcount1++);
									}
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(MI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(rMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(uMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))));
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(sMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										sno = 6;
										row2 = excelSheet.getRow((short) rowcount1++);
										if(row2 == null){
											row2 = excelSheet.createRow((short) rowcount1++);
										}
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(OOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(rOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(uOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))));
											
											
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(sOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											
											sno = 6;
											row2 = excelSheet.getRow((short) rowcount1++);
											if(row2 == null){
												row2 = excelSheet.createRow((short) rowcount1++);
											}
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(OOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))));
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(rOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
												 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(uOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))));
												
												
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(sOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
												
												
												sno = 6;
												row2 = excelSheet.getRow((short) rowcount1++);
												if(row2 == null){
													row2 = excelSheet.createRow((short) rowcount1++);
												}

													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
													
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
													 
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
													

													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
													* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
													
													sno = 6;
													row2 = excelSheet.getRow((short) rowcount1++);
													if(row2 == null){
														row2 = excelSheet.createRow((short) rowcount1++);
													}
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
														
														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
														
												 
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
														* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
														
														
														sno = 6;
														row2 = excelSheet.getRow((short) rowcount1++);
														if(row2 == null){
															row2 = excelSheet.createRow((short) rowcount1++);
														}
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
															
													 
															
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

															cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
													 
											 
										 
					}
				}
			}else{
				for (Map row3 : listw) {
					
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;
					System.out.println("service_tax"+String.valueOf(row3.get("service_tax")));
				 
					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					
					sno = 1;
					 row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					sno = 1;
					
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M45");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))));
					
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D45");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("R20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("R40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("OOG20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))));
					
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("OOG40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))));
					
													
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RI20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RI40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("MH40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
	
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("DH40");
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
	
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RH40");
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
						
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");
	
							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("DI20");
	
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");
	
								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("DI40");
	
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");
	
									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("IMCO5.1 / 5.2 20");
	
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									 
									
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))));
									
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
	
										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue(" IMCO 5.1 / 5.2 40");
	
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");
	
								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("MI20");
	
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");
	
									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("MI40");
	
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))));
									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
	
										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("OOGI20");
	
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))));
										
										
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");
	
											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("OOGI40");
	
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))));
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))));
											
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
	
										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("General Mertic");
	
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										
	
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");
	
											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("STEVEDORE");
	
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
											
									 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
	
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");
	
												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("MUNTAJAT CARGO");
	
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
												
										 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));
	
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
										 
									 
				}
			}
			int thc=sno;
			
			
			if(String.valueOf(row1.get("port")).equalsIgnoreCase("QAHMD")) {
				sno = thc+1;
				record=rowcount;;
				Row row4 = excelSheet.getRow((short) record++);
				
				 	
				Cell cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Export");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Import");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("MUNTAJAT CARGO CONTAINERS");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("LOCAL");
				 
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("USD");
				
		 
			
			List<Map<String, Object>> listp = objThcAtUqrDAO.getThcPortCost(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));
			for (Map row5 : listp) {
				
				Row row2 = excelSheet.getRow((short) record++);
				sno = thc;
				System.out.println(thc);
				System.out.println("rowcount"+rowcount);
				  cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))));
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))))/3.63);
				
				
			
				
				
				sno = thc;
				 row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			

				 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m40")))));
				
		
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))))/3.63);
				 
				sno =thc;
				
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				

				 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))))/3.63);
				
				
			
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))))/3.63);
				
				
			 
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
			 

				 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))))/3.63);
				
				
			 
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 
				 
			 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))))/3.63);
				
				
				
			
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
 

				 
				
			
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_r20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_r20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))))/3.63);
				 
				
				
				
				sno =thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 

				
				
			
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_r40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_r40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("r40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lcr40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lcr40")))))/3.63);
				 
				 
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 
				 
			 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oog20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oog20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))))/3.63);
				 
				 
			 
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 
			
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oog40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oog40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))))/3.63);
				 
				
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 

				
			 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_ri20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_ri20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri20")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri20")))))/3.63);
				 
				 
				sno =thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
 
				 
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_ri40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_ri40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))))/3.63);
				 
				 
				
				sno = thc;
				
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
 

				 
				
			
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mh40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mh40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))));
				
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))))/3.63);
				 
				
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");


					
					 
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_dh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_dh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))))/3.63);
					 
					
				 
					
					sno = thc;
					row2 = excelSheet.getRow((short) record++);
					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

			

					 
				 
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_rh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_rh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))));
					
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))));
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))))/3.63);
					 
					
				 
					sno = thc;
					row2 = excelSheet.getRow((short) record++);
					 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");


						 
					 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_di20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_di20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))));
						 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))))/3.63);
						 
						
						 
						
						
						sno = thc;
						row2 = excelSheet.getRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

						 

							
							
						 
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_di40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_di40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))));
							 
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))))/3.63);
							 
							
							 
							sno = thc;
							row2 = excelSheet.getRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

							 
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_imco20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_imco20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))));
								 
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))))/3.63);
								 
								
						
								
								sno = thc;
								row2 = excelSheet.getRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

								 

									 
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_imco40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_imco40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))));
							 
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))))/3.63);
							 
									
						sno = thc;
						row2 = excelSheet.getRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

					 

							
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))));
							 
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))))/3.63);
							 
							
							
							
							sno = thc;
							row2 = excelSheet.getRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

							 

								 
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mi40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mi40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))));
								 
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))))/3.63);
								 
							 
							 
								sno = thc;
								row2 = excelSheet.getRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");
 

									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))));
								 
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))))/3.63);
								 
									
									
									sno = thc;
									row2 = excelSheet.getRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
 

										 
									  
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oogi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oogi40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))));
										 
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))))/3.63);
										 
										
									 
								 
								 
			    }
		    }
			List<ThcAtUqrBean>   listp1 = objThcAtUqrDAO.getThcPortCost1(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));

			resultbean.setlThcAtUqrBean(listw1);
            resultbean.setdThcAtUqrBean(listp1);
			resultbean.setVoyageList(list11);
}
		writeExcel(workbook, exportFilesPath, voyage,filename);

		
		return resultbean;

	
	
	}
	@Override
	public ThcAtUqrResultBean DA(String accountCode,String voyage, String vessel, String port,String portSeq) {
		return objThcAtUqrDAO.getDA(accountCode,voyage,vessel,port,portSeq);

	}
	@Override
	public void thcUQrExcelExportTWF(String path, String voyage, String vessel, String name) throws CustomException {
		// TODO Auto-generated method stub
		
		String Formcode = "F0199";
		String Exporttype=".xls";
		String ExportName="THCUQRCOST_TWF";


		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		
		HSSFCellStyle my_style11 = workbook.createCellStyle();
		my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style11.setAlignment(my_style.ALIGN_CENTER);
		my_style11.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style11.setWrapText(true);
		Font font11 = workbook.createFont();
		font11.setFontHeight((short) 200);
		font11.setFontName("Arial");
		font11.setColor(HSSFColor.BLACK.index);
		font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font11.setFontHeightInPoints((short) 10);
		my_style11.setFont(font11);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		
		

		

		List<Map<String, Object>> list = objThcAtUqrDAO.getvoyagePort(voyage);
		for (Map row1 : list) {
			
		 

	
			
	 
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(String.valueOf(row1.get("port_sequence")) + "-" +String.valueOf(row1.get("port")) );
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 12));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(voyage   +" - " +String.valueOf(row1.get("port")));
			cell.setCellStyle(my_style);

			 
  
			record++;
			 int rowcount=record++;
			 int rowcount1=5;
			
			List<Map<String, Object>> listw = objThcAtUqrDAO.getThcCostTWF(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));
			
			setExcelHeader(workbook , excelSheet, my_style1,my_style11, rowcount,String.valueOf(row1.get("port")), listw);
			
			
			if("PSA".equalsIgnoreCase(String.valueOf(row1.get("port"))) && listw.size() > 1){
				
				double M20=0,M40=0,M45=0,D20=0,D40=0,D45=0,R20=0,R40=0,OOG20=0,OOG40=0,RI20=0,RI40=0,MH40=0,DH40=0,RH40=0,DI20=0,DI40=0,IMCO20=0, IMCO40=0,MI20=0,MI40=0,OOGI20=0,OOGI40=0;
				
				double rM20=0,rM40=0,rM45=0,rD20=0,rD40=0,rD45=0,rR20=0,rR40=0,rOOG20=0,rOOG40=0,rRI20=0,rRI40=0,rMH40=0,rDH40=0,rRH40=0,rDI20=0,rDI40=0,rIMCO20=0,rIMCO40=0,rMI20=0,rMI40=0,rOOGI20=0,rOOGI40=0;
				
				double uM20=0,uM40=0,uM45=0,uD20=0,uD40=0,uD45=0,uR20=0,uR40=0,uOOG20=0,uOOG40=0,uRI20=0,uRI40=0,uMH40=0,uDH40=0,uRH40=0,uDI20=0,uDI40=0,uIMCO20=0,uIMCO40=0,uMI20=0,uMI40=0,uOOGI20=0,uOOGI40=0;
				
				double sM20=0,sM40=0,sM45=0,sD20=0,sD40=0,sD45=0,sR20=0,sR40=0,sOOG20=0,sOOG40=0,sRI20=0,sRI40=0,sMH40=0,sDH40=0,sRH40=0,sDI20=0,sDI40=0,sIMCO20=0,sIMCO40=0,sMI20=0,sMI40=0,sOOGI20=0,sOOGI40=0;
				
				
				for (Map row3 : listw) {
					
					if("regular".equalsIgnoreCase(checkNullVal(String.valueOf(row3.get("load_type"))))){

						
						
						Row row2 = excelSheet.createRow((short) record++);
						sno = 1;
						System.out.println("service_tax"+String.valueOf(row3.get("service_tax")));
					 
						Cell cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("M20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
						
						M20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20"))));
						
						rM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20"))));
						
						
						uM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))));
						
						
						sM20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						
						sno = 1;
						 row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("M40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
						
						M40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40"))));
						
						rM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40"))));
						
						
						uM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))));
						 sM40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("M45");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
						
						M45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45"))));
						
						rM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45"))));
						
						
						 uM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))));
						
						sM45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("D20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
						
						D20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20"))));
						
						 rD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20"))));
						
						
						uD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))));
						

						sD20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("D40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
						
						 D40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40"))));
						
						rD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40"))));
						
						
						uD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))));
						
						sD40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("D45");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
						
						 D45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45"))));
						
						rD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45"))));
						
						
						
						
						uD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))));
						
						
						sD45 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("R20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
						
						R20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20"))));
						
						rR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20"))));
						 
						uR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))));
						
						sR20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("R40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
						
						R40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40"))));
						
						rR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40"))));
						 
						
						 uR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))));
						
						sR40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("OOG20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
						
						 OOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20"))));
						
						rOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20"))));
						 
						 
						uOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))));
						
						
						
						sOOG20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("OOG40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
						
						OOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40"))));
						
						rOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40"))));
						 
						
						 uOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))));
						
														
						 sOOG40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RI20");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
						
						RI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20"))));
						
						rRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20"))));
						 
						
						 uRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))));
						
						
						 sRI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RI40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
						
						RI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40"))));
						
						rRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40"))));
						 
						
						 uRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))));
						
						 sRI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						sno = 1;
						
						row2 = excelSheet.createRow((short) record++);
						 
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");

						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("MH40");

						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
						
						MH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40"))));
						
						rMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40"))));
						 
						
						uMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40")))));
						
						sMH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("DH40");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
							
							DH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))));
							
							rDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))));
							 
							
							uDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
							
							sDH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("RH40");

							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
							
							RH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40"))));
							
							
							rRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40"))));
							 
							
							uRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40")))));
							
							
							sRH40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
							
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("DI20");

								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
								
								DI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20"))));
								
								rDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20"))));
								 
								
								uDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))));
								
								 sDI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
								
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("DI40");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
									
									DI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40"))));
									
									rDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40"))));
									 
									
									 uDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))));
									
									 sDI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("IMCO5.1 / 5.2 20");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
										
										IMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20"))));
										
										rIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20"))));
										 
										
										
										uIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))));
										
										
										 sIMCO20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue(" IMCO 5.1 / 5.2 40");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
											
											IMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40"))));
											
											rIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40"))));
											 
											
											 uIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))));
											
											sIMCO40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("MI20");

									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
									
									MI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20"))));
									
									rMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20"))));
									 
									
									uMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))));
									
									sMI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");

										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("MI40");

										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
										
										MI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40"))));
										
										rMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40"))));
										 
										
										 uMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))));
										
										
										sMI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("OOGI20");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
											
											OOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20"))));
											
											rOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20"))));
											
											uOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))));
											
											
											
											
											sOOGI20 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
											
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("OOGI40");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
												
												OOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40"))));
												
												rOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40"))));
												 
												
												 uOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))));
												
												
												
												sOOGI40 = Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100);
												
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");

											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("General Mertic");

											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
											

											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");

												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("STEVEDORE");

												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
												
										 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
												
												
												sno = 1;
												row2 = excelSheet.createRow((short) record++);
												 cell1 = row2.createCell((short) sno++);
													cell1.setCellStyle(my_style2);
													cell1.setCellValue("");

													 cell1 = row2.createCell((short) sno++);
													cell1.setCellStyle(my_style2);
													cell1.setCellValue("MUNTAJAT CARGO");

													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
													
											 
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
											 
										 
					
						} else {
							
						Row row2 = excelSheet.getRow((short) rowcount1++);
						sno = 6;
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
					 
						Cell cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(M20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sM20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						
						sno = 6;
						 row2 =excelSheet.getRow((short) rowcount1++);
						 if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(M40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sM40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(M45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sM45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						 
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(D20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))));
						
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sD20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(D40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sD40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(D45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
						
						
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sD45 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(R20 +Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
						 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sR20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(R40 +Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sR40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(OOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
						 
						 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))));
						
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sOOG20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(OOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))));
						
														
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sOOG40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(RI20  + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sRI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(RI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sRI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 6;
						
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(MH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(rMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(uMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(sMH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 6;
						row2 = excelSheet.getRow((short) rowcount1++);
						if(row2 == null){
							row2 = excelSheet.createRow((short) rowcount1++);
						}
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(DH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(rDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(uDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(sDH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							sno = 6;
							row2 = excelSheet.getRow((short) rowcount1++);
							if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(RH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
							
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(rRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(uRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))));
							
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(sRH40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							
							sno = 6;
							row2 = excelSheet.getRow((short) rowcount1++);
							if(row2 == null){
								row2 = excelSheet.createRow((short) rowcount1++);
							}
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(DI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(rDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(uDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(sDI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								
								sno = 6;
								row2 = excelSheet.getRow((short) rowcount1++);
								if(row2 == null){
									row2 = excelSheet.createRow((short) rowcount1++);
								}
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(DI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(rDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(uDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(sDI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 6;
									row2 = excelSheet.getRow((short) rowcount1++);
									if(row2 == null){
										row2 = excelSheet.createRow((short) rowcount1++);
									}
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(IMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(rIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
										 
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(uIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))));
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(sIMCO20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										sno = 6;
										row2 = excelSheet.getRow((short) rowcount1++);
										if(row2 == null){
											row2 = excelSheet.createRow((short) rowcount1++);
										}
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(IMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(rIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(uIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(sIMCO40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 6;
								row2 = excelSheet.getRow((short) rowcount1++);
								if(row2 == null){
									row2 = excelSheet.createRow((short) rowcount1++);
								}
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(MI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(rMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(uMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(sMI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 6;
									row2 = excelSheet.getRow((short) rowcount1++);
									if(row2 == null){
										row2 = excelSheet.createRow((short) rowcount1++);
									}
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(MI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(rMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(uMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))));
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(sMI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										sno = 6;
										row2 = excelSheet.getRow((short) rowcount1++);
										if(row2 == null){
											row2 = excelSheet.createRow((short) rowcount1++);
										}
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(OOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(rOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(uOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))));
											
											
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(sOOGI20 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											
											sno = 6;
											row2 = excelSheet.getRow((short) rowcount1++);
											if(row2 == null){
												row2 = excelSheet.createRow((short) rowcount1++);
											}
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(OOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))));
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(rOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
												 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(uOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))));
												
												
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(sOOGI40 + Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
												* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
												
												
												sno = 6;
												row2 = excelSheet.getRow((short) rowcount1++);
												if(row2 == null){
													row2 = excelSheet.createRow((short) rowcount1++);
												}

													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
													
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue("");
													
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
													 
													
													 cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
													

													cell1 = row2.createCell((short) sno++);
													 cell1.setCellStyle(my_style3);
													 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
													cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
													* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
													
													sno = 6;
													row2 = excelSheet.getRow((short) rowcount1++);
													if(row2 == null){
														row2 = excelSheet.createRow((short) rowcount1++);
													}
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
														
														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue("");
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
														
												 
														
														 cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));

														cell1 = row2.createCell((short) sno++);
														 cell1.setCellStyle(my_style3);
														 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
														cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
														* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
														
														
														sno = 6;
														row2 = excelSheet.getRow((short) rowcount1++);
														if(row2 == null){
															row2 = excelSheet.createRow((short) rowcount1++);
														}
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
															
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
															
													 
															
															 cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));

															cell1 = row2.createCell((short) sno++);
															 cell1.setCellStyle(my_style3);
															 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
															cell1.setCellValue("");
													 
											 
										 
					}
				}
			}else{
				for (Map row3 : listw) {
					
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;
					System.out.println("service_tax"+String.valueOf(row3.get("service_tax")));
				 
					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m20"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					
					sno = 1;
					 row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m40"))))
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					sno = 1;
					
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("M45");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_m45")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcm45")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("m45"))))
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20")))));
					
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd40")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("D45");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_d45")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_d45")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcd45")))));
					
					
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("d45"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("R20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr20")))));
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("R40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_r40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcr40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("r40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("OOG20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog20")))));
					 
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20")))));
					
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("OOG40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oog40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oog40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoog40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40")))));
					
													
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oog40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RI20");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri20")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri20")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri20")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20")))));
					
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri20"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("RI40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_ri40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcri40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ri40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					sno = 1;
					
					row2 = excelSheet.createRow((short) record++);
					 
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
	
					 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("MH40");
	
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mh40")))));
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmh40")))));
					 
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mh40"))))				
					* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
					
					
					sno = 1;
					row2 = excelSheet.createRow((short) record++);
					 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
	
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("DH40");
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_dh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcdh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("ldh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");
	
						 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RH40");
	
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))));
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_rh40")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
						
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))));
						 
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * (Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))));
						
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lrh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("rh40"))))				
						* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
						
						
						sno = 1;
						row2 = excelSheet.createRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");
	
							 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("DI20");
	
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI20")))));
							 
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI20"))))				
							* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");
	
								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("DI40");
	
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_di40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_di40")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcDI40")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("DI40"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");
	
									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("IMCO5.1 / 5.2 20");
	
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco20")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco20")))));
									 
									
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20")))));
									
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco20"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
	
										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue(" IMCO 5.1 / 5.2 40");
	
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_imco40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_imco40")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcimco40")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("imco40"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
							
							sno = 1;
							row2 = excelSheet.createRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");
	
								 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("MI20");
	
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi20")))));
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi20"))))				
								* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
								
								sno = 1;
								row2 = excelSheet.createRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");
	
									 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("MI40");
	
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_mi40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_mi40")))));
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcmi40")))));
									 
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40")))));
									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("mi40"))))				
									* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
	
										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("OOGI20");
	
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi20")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20")))));
										
										
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi20"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										
										
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");
	
											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("OOGI40");
	
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("export_oogi40")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("import_oogi40")))));
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))));
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("lcoogi40")))));
											 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40")))));
											
											
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("oogi40"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
									sno = 1;
									row2 = excelSheet.createRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
	
										 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("General Mertic");
	
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))));
										
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue("");
										
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										 
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight")))));
										
	
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("General_mertic")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("total_weight"))))				
										* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
										sno = 1;
										row2 = excelSheet.createRow((short) record++);
										 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("");
	
											 cell1 = row2.createCell((short) sno++);
											cell1.setCellStyle(my_style2);
											cell1.setCellValue("STEVEDORE");
	
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue("");
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))));
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
											
									 
											
											 cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE")))));
	
											cell1 = row2.createCell((short) sno++);
											 cell1.setCellStyle(my_style3);
											 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
											cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("noofcontainer")))) * Double.parseDouble(checkNullVal(String.valueOf(row3.get("STEVEDORE"))))				
											* (Double.parseDouble(checkNullVal(String.valueOf(row3.get("service_tax"))))/100));
											
											
											sno = 1;
											row2 = excelSheet.createRow((short) record++);
											 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("");
	
												 cell1 = row2.createCell((short) sno++);
												cell1.setCellStyle(my_style2);
												cell1.setCellValue("MUNTAJAT CARGO");
	
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost_tc")))));
												
										 
												
												 cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row3.get("qahmd_cost")))));
	
												cell1 = row2.createCell((short) sno++);
												 cell1.setCellStyle(my_style3);
												 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
												cell1.setCellValue("");
										 
									 
				}
			}
			int thc=sno;
			
			
			if(String.valueOf(row1.get("port")).equalsIgnoreCase("QAHMD")) {
				sno = thc+1;
				record=rowcount;;
				Row row4 = excelSheet.getRow((short) record++);
				
				 	
				Cell cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Export");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Import");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("MUNTAJAT CARGO CONTAINERS");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("COST");
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("LOCAL");
				 
				
				cell1 = row4.createCell((short) sno++);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("USD");
				
		 

			List<Map<String, Object>> listp = objThcAtUqrDAO.getThcPortCostTWF(String.valueOf(row1.get("port_sequence")),voyage,String.valueOf(row1.get("port")));
			for (Map row5 : listp) {
				
				Row row2 = excelSheet.getRow((short) record++);
				sno = thc;
				System.out.println(thc);
				System.out.println("rowcount"+rowcount);
				  cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				 cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))));
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m20")))))/3.63);
				
				
			
				
				
				sno = thc;
				 row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			

				 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m40")))));
				
		
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m40")))))/3.63);
				 
				sno =thc;
				
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				

				 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_m45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_m45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lm45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("m45")))))/3.63);
				
				
			
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d20")))))/3.63);
				
				
			 
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
			 

				 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d40")))))/3.63);
				
				
			 
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 
				 
			 
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_d45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_d45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("ld45")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("d45")))))/3.63);
				
				
				
			
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
 

				 
				
			
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_r20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_r20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("r20")))))/3.63);
				 
				
				
				
				sno =thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 

				
				
			
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_r40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_r40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("r40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lcr40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lr40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lcr40")))))/3.63);
				 
				 
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 
				 
			 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oog20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oog20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog20")))))/3.63);
				 
				 
			 
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

				 
			
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oog40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oog40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loog40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oog40")))))/3.63);
				 
				
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");

			 

				
			 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_ri20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_ri20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri20")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri20")))))/3.63);
				 
				 
				sno =thc;
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
 
				 
				 
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_ri40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_ri40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lri40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ri40")))))/3.63);
				 
				 
				
				sno = thc;
				
				row2 = excelSheet.getRow((short) record++);
				 
				 cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue("");
 

				 
				
			
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mh40")))));
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mh40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))));
				
				
				 cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))));
				
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))));
				 
				cell1 = row2.createCell((short) sno++);
				 cell1.setCellStyle(my_style3);
				 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mh40")))))/3.63);
				 
				
				
				
				sno = thc;
				row2 = excelSheet.getRow((short) record++);
				 cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");


					
					 
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_dh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_dh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("dh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("ldh40")))))/3.63);
					 
					
				 
					
					sno = thc;
					row2 = excelSheet.getRow((short) record++);
					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");

			

					 
				 
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_rh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_rh40")))));
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))));
					
					 cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))));
					
					
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))));
					 
					cell1 = row2.createCell((short) sno++);
					 cell1.setCellStyle(my_style3);
					 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("rh40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("lrh40")))))/3.63);
					 
					
				 
					sno = thc;
					row2 = excelSheet.getRow((short) record++);
					 cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("");


						 
					 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_di20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_di20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))));
						
						 cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))));
						
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))));
						 
						cell1 = row2.createCell((short) sno++);
						 cell1.setCellStyle(my_style3);
						 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI20")))))/3.63);
						 
						
						 
						
						
						sno = thc;
						row2 = excelSheet.getRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

						 

							
							
						 
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_di40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_di40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))));
							 
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lDI40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("DI40")))))/3.63);
							 
							
							 
							sno = thc;
							row2 = excelSheet.getRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

							 
								 
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_imco20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_imco20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))));
								 
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco20")))))/3.63);
								 
								
						
								
								sno = thc;
								row2 = excelSheet.getRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");

								 

									 
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_imco40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_imco40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))));
							 
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("limco40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("imco40")))))/3.63);
							 
									
						sno = thc;
						row2 = excelSheet.getRow((short) record++);
						 cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue("");

					 

							
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))));
							
							 cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))));
							
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))));
							 
							cell1 = row2.createCell((short) sno++);
							 cell1.setCellStyle(my_style3);
							 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi20")))))/3.63);
							 
							
							
							
							sno = thc;
							row2 = excelSheet.getRow((short) record++);
							 cell1 = row2.createCell((short) sno++);
								cell1.setCellStyle(my_style2);
								cell1.setCellValue("");

							 

								 
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_mi40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_mi40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))));
								
								 cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))));
								
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))));
								 
								cell1 = row2.createCell((short) sno++);
								 cell1.setCellStyle(my_style3);
								 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
								cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("lmi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("mi40")))))/3.63);
								 
							 
							 
								sno = thc;
								row2 = excelSheet.getRow((short) record++);
								 cell1 = row2.createCell((short) sno++);
									cell1.setCellStyle(my_style2);
									cell1.setCellValue("");
 

									
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))));
									
									 cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))));
									
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))));
								 
									cell1 = row2.createCell((short) sno++);
									 cell1.setCellStyle(my_style3);
									 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
									cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi20")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi20")))))/3.63);
								 
									
									
									sno = thc;
									row2 = excelSheet.getRow((short) record++);
									 cell1 = row2.createCell((short) sno++);
										cell1.setCellStyle(my_style2);
										cell1.setCellValue("");
 

										 
									  
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("export_oogi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("import_oogi40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))));
										
										 cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))));
										
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue(Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))));
										 
										cell1 = row2.createCell((short) sno++);
										 cell1.setCellStyle(my_style3);
										 cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
										cell1.setCellValue((Double.parseDouble(checkNullVal(String.valueOf(row5.get("loogi40")))) * Double.parseDouble(checkNullVal(String.valueOf(row5.get("oogi40")))))/3.63);
										 
										
									 
								 
								 
			    }
		    }
			
	 
		}
		writeExcel(workbook, path, voyage,name);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		
	}



}
