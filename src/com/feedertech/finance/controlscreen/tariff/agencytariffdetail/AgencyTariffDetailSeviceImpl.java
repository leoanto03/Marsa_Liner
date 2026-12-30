package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFComment;
import org.apache.poi.xssf.usermodel.XSSFCreationHelper;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRichTextString;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

@Service
public class AgencyTariffDetailSeviceImpl implements AgencyTariffDetailService {
	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<AgencyTariffDetailBean> getVessel() {
		
		return agencyTariffDetailDAO.getVessel();
	}

	@Override
	public List<AgencyTariffDetailBean> getVoyage(String vessel) {
		
		return agencyTariffDetailDAO.getVoyage(vessel);
	}

	@Override
	public List<AgencyTariffDetailBean> getPort(String voyage) {
		
		return agencyTariffDetailDAO.getPort(voyage);
	}

	@Override
	public List<AgencyTariffDetailBean> getAgencyTariffDetail(AgencyTariffDetailBean agencyTariffDetailBean) {
		
		return agencyTariffDetailDAO.getAgencyTariffDetail(agencyTariffDetailBean);
	}

	@Override
	public AgencyTariffDetailResultBean getAgencyTariffDetailView(String agencyTariffCode) {
		
		return agencyTariffDetailDAO.getAgencyTariffDetailView(agencyTariffCode);
	}
	//
	@Override
	public AgencyTariffDetailResultBean getAgencyTariffviewBreakUp(String agencyTariffCode) {
		
		return agencyTariffDetailDAO.getAgencyTariffviewBreakUp(agencyTariffCode);
	}

	@Override
	public AgencyTariffDetailResultBean saveEstimate(AgencyTariffDetailBean agencyTariffBean) {
		
		return agencyTariffDetailDAO.saveEstimate(agencyTariffBean);
	}

	@Override
	public boolean refreshData(String voyage) throws Exception {
		String check =null;
		return agencyTariffDetailDAO.refreshData(voyage,check);
	}
	
	public double checkNullBoolean(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") || value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return Double.parseDouble("0");
		}

		return Double.parseDouble(value);
	}


	@Override
	public void agencyTariffExcelExport(String exportFilesPath, String voyage) {
		String Formcode = "F0199";
		String Exporttype=".xlsx";
		String ExportName="AgencyTariffDetails ";


		// Blank workbook
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_LEFT);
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

		XSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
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
 

		List<Map<String, Object>>  rows = agencyTariffDetailDAO.agencyTariffExcelExport(  voyage);
		
		// ADDED BY SUNDAR FOR EXCHANGE RATE APPLICABLE LIST

		List<String> exchangeRatePortList = new ArrayList<>();

		exchangeRatePortList = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_EXRATE_PORT_LIST, String.class);

		// END
		
		// ADDED BY SUNDAR FOR EXCHANGE RATE APPLICABLE LIST FOR MOROCCO

		List<String> exchangeRatePortListForMorocco = new ArrayList<>();

		exchangeRatePortListForMorocco = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_EXRATE_PORT_LIST_FOR_MOROCCO, String.class);

		// END
		
		// ADDED BY JAWAHIR FOR EXCHANGE RATE APPLICABLE LIST FOR LIBYA

		List<String> exchangeRatePortListForLibya = new ArrayList<>();

		exchangeRatePortListForLibya = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_EXRATE_PORT_LIST_FOR_LIBYA, String.class);
		
		// END
		
		// ADDED BY SUNDAR FOR SLOT KILL CALCULATION START (SLOT KILL COMMISSION UPDATION)
		
		List<String> slotKillApplicablePortList = new ArrayList<>();

		slotKillApplicablePortList = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_SLOT_KILL_APPLICABLE_PORTS, String.class);
		
		// END
		
		// ADDED BY GOKUL

		String comment = "";
		String headComment = "";
		String comment1 = "";

		Double ChTotal = 0.0;

		String slastComment = "";

		//ADDED BY GOKUL popup design
		 StringBuilder result = new StringBuilder();
	     StringBuilder result1 = new StringBuilder();
	     StringBuilder result2 = new StringBuilder();
	     StringBuilder result3 = new StringBuilder();
	     StringBuilder result4 = new StringBuilder();
	     StringBuilder result5 = new StringBuilder();
		  
	     headComment =result.append("***************************************************************************").toString();
	     String separateComment =result1.append("---------------------------------------------------------------------------------------------------------------").toString();
		//END
		
		// END
		
		for (Map<String, Object> values : rows) {
			
			String port = null;
			
			String arr[] = String.valueOf(values.get("port")).split("-");
			port = arr[1];
			
			if(String.valueOf(values.get("port")).contains("NLRTM") || String.valueOf(values.get("port")).contains("DEHAM")){
				XSSFSheet excelSheet = workbook.createSheet(String.valueOf(values.get("port")));
				excelSheet.setColumnWidth(0, 1000);
				excelSheet.setColumnWidth(1, 7500);
				excelSheet.setColumnWidth(2, 7500);
				excelSheet.setColumnWidth(3, 5500);
				excelSheet.setColumnWidth(4, 5500);
				excelSheet.setColumnWidth(5, 5500);
				excelSheet.setColumnWidth(6, 5500);
				Row row = excelSheet.createRow((short) 0);
				Row row1 = excelSheet.createRow((short) 2);
				Row row2 = excelSheet.createRow((short) 3);
				Row row3 = excelSheet.createRow((short) 5);
				
				// TRANSHIPMENT
				
				Row row63 = excelSheet.createRow((short) 6);
				Row row64 = excelSheet.createRow((short) 7);
				Row row65 = excelSheet.createRow((short) 8);
				Row row66 = excelSheet.createRow((short) 9);
				Row row67 = excelSheet.createRow((short) 10);
				Row row68 = excelSheet.createRow((short) 11);
				Row row4 = excelSheet.createRow((short) 12);
								Row row5 = excelSheet.createRow((short) 13);
								Row row6 = excelSheet.createRow((short) 14);
								Row row7 = excelSheet.createRow((short) 15);
								Row row8 = excelSheet.createRow((short) 16);
								Row row9 = excelSheet.createRow((short) 17);
								Row row10 = excelSheet.createRow((short) 18);
								Row row11 = excelSheet.createRow((short) 19);
								Row row12 = excelSheet.createRow((short) 20);
								Row row13 = excelSheet.createRow((short) 21);
								Row row14 = excelSheet.createRow((short) 22);
								Row row15 = excelSheet.createRow((short) 23);
								
								Row row50 = excelSheet.createRow((short) 24);
								Row row51 = excelSheet.createRow((short) 25);
								Row row52 = excelSheet.createRow((short) 26);
								Row row53 = excelSheet.createRow((short) 27);
								Row row54 = excelSheet.createRow((short) 28);
								Row row55 = excelSheet.createRow((short) 29);
								Row row56 = excelSheet.createRow((short) 31);
								Row row57 = excelSheet.createRow((short) 30);
								Row row58 = excelSheet.createRow((short) 32);
								Row row59 = excelSheet.createRow((short) 33);
								Row row60 = excelSheet.createRow((short) 34);
								Row row61 = excelSheet.createRow((short) 35);
								Row row62 = excelSheet.createRow((short) 36);
								
								
								
								Row row16 = excelSheet.createRow((short) 37);
								Row row17 = excelSheet.createRow((short) 38);
								Row row18 = excelSheet.createRow((short) 39);
								Row row19 = excelSheet.createRow((short) 40);
								Row row20 = excelSheet.createRow((short) 41);
								Row row21 = excelSheet.createRow((short) 42);
								Row row22 = excelSheet.createRow((short) 43);
								
								
								
								Row row23 = excelSheet.createRow((short) 44);
								Row row24 = excelSheet.createRow((short) 45);
								Row row25 = excelSheet.createRow((short) 46);
								Row row26 = excelSheet.createRow((short) 47);
								Row row27 = excelSheet.createRow((short) 48);
								Row row29 = excelSheet.createRow((short) 49);
								Row row30 = excelSheet.createRow((short) 50);
								Row row31 = excelSheet.createRow((short) 51);
								Row row32 = excelSheet.createRow((short) 52);
								Row row33 = excelSheet.createRow((short) 53);
								Row row34 = excelSheet.createRow((short) 54);
								Row row35 = excelSheet.createRow((short) 55);
								Row row36 = excelSheet.createRow((short) 56);
								Row row37 = excelSheet.createRow((short) 57);
								Row row38 = excelSheet.createRow((short) 58);
								Row row39 = excelSheet.createRow((short) 59);
								Row row40 = excelSheet.createRow((short) 60);
								Row row41 = excelSheet.createRow((short) 61);
								Row row42 = excelSheet.createRow((short) 62);
								Row row43 = excelSheet.createRow((short) 63);
								Row row44 = excelSheet.createRow((short) 65);
								Row row45 = excelSheet.createRow((short) 66);
								Row row46 = excelSheet.createRow((short) 67);
								Row row47 = excelSheet.createRow((short) 68);
								Row row48 = excelSheet.createRow((short) 69);
								Row row49 = excelSheet.createRow((short) 70);




				excelSheet.addMergedRegion(new CellRangeAddress(0, 	1, 	0, 9 ));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue(String.valueOf(values.get("port")));
				cell.setCellStyle(my_style);


				System.out.println(String.valueOf(values.get("port")));
				
				cell = row1.createCell((short) 2);
				cell.setCellStyle(my_style1);
				cell.setCellValue("VESSEL");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(my_style1);
				cell.setCellValue("VOYAGE");
				
				

				cell = row2.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(String.valueOf(values.get("vessel")));

				cell = row2.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(voyage);
				
				
				
				
				
				cell = row3.createCell((short) 2);
				cell.setCellStyle(my_style1);
				cell.setCellValue("CONTAINERS COUNT");
				cell = row3.createCell((short) 3);
				cell.setCellStyle(my_style1);
				cell.setCellValue("RATE PER BOX / TUES");
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row3.createCell((short) 4);
					cell.setCellStyle(my_style1);
					cell.setCellValue("MSK CONTAINERS COUNT");
					
					cell = row3.createCell((short) 5);
					cell.setCellStyle(my_style1);
					cell.setCellValue("RATE PER BOX / TUES");
					
					
					cell = row3.createCell((short) 6);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL ");
					
				}else{
				
				cell = row3.createCell((short) 4);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TOTAL ");
				
				}
				
				cell = row63.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("GLABVA LADEN EXPORT");	
				cell = row64.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row65.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row66.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("GLABVA EMPTY EXPORT");
				cell = row67.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row68.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				
				
				cell = row4.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("EMPTY IMPORT");
				cell = row5.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row6.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row7.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("EMPTY EXPORT");
				cell = row8.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row9.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row10.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("LADEN IMPORT");
				cell = row11.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row12.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row13.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("LADEN EXPORT");	
				cell = row14.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row15.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				
				
				// TRANSHIPMENT
				
				cell = row50.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_EMPTY IMPORT");
				cell = row51.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row52.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row53.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_EMPTY EXPORT");
				cell = row54.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row55.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row56.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_LADEN IMPORT");
				cell = row57.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row58.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row59.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_LADEN EXPORT");	
				cell = row60.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row61.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				
				//
				cell = row16.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("HUSBANDRY FEE");	
				// ENS MANUAL FILE
				cell = row62.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("ENS MANUAL FILING");	
				cell = row17.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("COMMUNICATION");	
				cell = row18.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("CONVEYANCE");	
				cell = row19.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("COURIER");	
				cell = row20.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("OTHER");
				cell = row21.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("SERVICE TAX");
				cell = row22.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TOTAL");
			 
				
				cell = row4.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row4.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row4.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row4.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row4.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					
				}
				
				// GLABVA 
				cell = row63.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row63.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row63.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				
				cell = row64.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvaExportLaden20"))));
				cell = row64.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(50);
				cell = row64.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvaatotalladexp20"))));
				
				
				cell = row65.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvaExportLaden40"))));
				cell = row65.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(50);
				cell = row65.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvatotalladexp40"))));
				
				
				cell = row66.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row66.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row66.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				
				cell = row67.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvaMtyExports20"))));
				cell = row67.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(25);
				cell = row67.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvatotalmtyexp20"))));
				
				
				cell = row68.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvaMtyExports40"))));
				cell = row68.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(25);
				cell = row68.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("glabvatotalmtyexp40"))));
				
				////////
				
				cell = row5.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports20"))));
				cell = row5.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));
				
				
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row5.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports20"))));
					cell = row5.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));	
					cell = row5.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp20")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyimp20"))));
					
				}else{
				cell = row5.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp20"))));
				}
				 
				
				
				cell = row6.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports40"))));
				cell = row6.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				
					
			    if("Term".equalsIgnoreCase(String.valueOf(values.get("import_empty_basics_payment")))){

				 double import40Rate = 	Double.parseDouble(String.valueOf(values.get("emptyImportRates")));
					cell.setCellValue(import40Rate * 2);

				}
				else{
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));
				 
				}
			    
			    
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row6.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports40"))));
					cell = row6.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));
					
				    cell = row6.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp40")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyimp40"))));
					
					
				}
				else{
					
				cell = row6.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp40"))));
				
				}
				
				
				
				cell = row7.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row7.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row7.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
	                 if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row7.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row7.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					
				}
				
				
				
				cell = row8.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports20"))));
				cell = row8.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));
				
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row8.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports20"))));
					cell = row8.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));
					cell = row8.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp20")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyexp20"))));
					
				}
				else{
					cell = row8.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp20"))));
					
				}
				
				 
				
				
				cell = row9.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports40"))));
				cell = row9.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				
				if("Term".equalsIgnoreCase(String.valueOf(values.get("export_empty_basics_payment")))){
					
					 double export40Rate = 	Double.parseDouble(String.valueOf(values.get("emptyExportRates")));
						cell.setCellValue(export40Rate * 2);

					}
					else{
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));
					 
			   }
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row9.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports40"))));
					cell = row9.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));
						 
					cell = row9.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp40")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyexp40"))));
					
					
					
				}else{
				cell = row9.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp40"))));
				}
				 
				
				cell = row10.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row10.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row10.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				  if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row10.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row10.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
					}
				
				
				
				cell = row11.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports20"))));
				cell = row11.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row11.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports20"))));
					cell = row11.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));
					
					cell = row11.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp20")))+Double.parseDouble(String.valueOf(values.get("spltotalladimp20"))));
					
				}else{
					
					cell = row11.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp20"))));
					
				}
				
				
				
				
				
				

				cell = row12.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports40"))));
				cell = row12.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				
				
					
					if("Term".equalsIgnoreCase(String.valueOf(values.get("import_laden_basics_payment")))){

					 double laednim40Rate = 	Double.parseDouble(String.valueOf(values.get("ladenImportRates")));
						cell.setCellValue(laednim40Rate * 2);

					}
					else{
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));
					 
			   }
				//cell.setCellValue(String.valueOf(values.get("ladenImportRates")));
					
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						cell = row12.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports40"))));
						cell = row12.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));
						
						cell = row12.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp40")))+Double.parseDouble(String.valueOf(values.get("spltotalladimp40"))));
						
						
					}else{
						cell = row12.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp40"))));
					}
				
				 
				 
				
				cell = row13.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row13.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row13.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				 if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row13.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row13.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
					}
				
				

				cell = row14.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden20"))));
				cell = row14.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				
				if(String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T"))
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("china20Rate"))));
				else
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportRates"))));
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row14.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden20"))));
					cell = row14.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));	
					
					cell = row14.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp20")))+Double.parseDouble(String.valueOf(values.get("spltotalladexp20"))));
					
					
				}else{
				
				cell = row14.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp20"))));
				}
				
				
				cell = row15.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden40"))));
				cell = row15.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
					if("Term".equalsIgnoreCase(String.valueOf(values.get("export_laden_basics_payment")))){

						if(String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T")){
							double laednex40Rate = 	Double.parseDouble(String.valueOf(values.get("china40Rate")));
							cell.setCellValue(laednex40Rate * 2);
						}
						else{
							double laednex40Rate = 	Double.parseDouble(String.valueOf(values.get("ladenExportRates")));
							cell.setCellValue(laednex40Rate * 2);
						}
					 

					}
					else{
						if(String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T"))
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("china40Rate"))));
						else
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportRates"))));
					 
			   }
			//	cell.setCellValue(String.valueOf(values.get("ladenExportRates")));
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row15.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden40"))));
						cell = row15.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));
							 
						 cell = row15.createCell((short) 6);
				         cell.setCellStyle(my_stylehead);
				         cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp40")))+Double.parseDouble(String.valueOf(values.get("spltotalladexp40"))));
						
						
					}else{
			         	 cell = row15.createCell((short) 4);
				         cell.setCellStyle(my_stylehead);
				         cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp40"))));
					}
					
					
					// TRANSHIPMENT
					
					
					cell = row50.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row50.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row50.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row50.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row50.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
					}
					
					
					cell = row51.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyImports20"))));
					cell = row51.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyImportRates"))));
					
					
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row51.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports20"))));
						cell = row51.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));	
						cell = row51.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp20")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyimp20"))));
						
					}else{
					cell = row51.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp20"))));
					}
					 
					
					
					cell = row52.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyImports40"))));
					cell = row52.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					
						
				    if("Term".equalsIgnoreCase(String.valueOf(values.get("ts_import_empty_basics_payment")))){

					 double import40Rate = 	Double.parseDouble(String.valueOf(values.get("tsemptyImportRates")));
						cell.setCellValue(import40Rate * 2);

					}
					else{
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyImportRates"))));
					 
					}
				    
				    
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row52.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports40"))));
						cell = row52.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));
						
					    cell = row52.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp40")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyimp40"))));
						
						
					}
					else{
						
					cell = row52.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp40"))));
					
					}
					
					
					
					cell = row53.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row53.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row53.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					
		                 if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row53.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row53.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
					}
					
					
					
					cell = row54.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyExports20"))));
					cell = row54.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyExportRates"))));
					
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row54.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports20"))));
						cell = row54.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));
						cell = row54.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp20")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyexp20"))));
						
					}
					else{
						cell = row54.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp20"))));
						
					}
					
					 
					
					
					cell = row55.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyExports40"))));
					cell = row55.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					
					if("Term".equalsIgnoreCase(String.valueOf(values.get("ts_export_empty_basics_payment")))){
						
						 double export40Rate = 	Double.parseDouble(String.valueOf(values.get("tsemptyExportRates")));
							cell.setCellValue(export40Rate * 2);

						}
						else{
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyExportRates"))));
						 
				   }
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row55.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports40"))));
						cell = row55.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));
							 
						cell = row55.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp40")))+Double.parseDouble(String.valueOf(values.get("spltotalmtyexp40"))));
						
						
						
					}else{
					cell = row55.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp40"))));
					}
					 
					
					cell = row56.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row56.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row56.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					
					  if(String.valueOf(values.get("port")).contains("JOAQJ")){
							
							cell = row56.createCell((short) 5);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue("");
							cell = row56.createCell((short) 6);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue("");
							
						}
					
					
					
					cell = row57.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImports20"))));
					cell = row57.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImportRates"))));
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row57.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports20"))));
						cell = row57.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));
						
						cell = row57.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp20")))+Double.parseDouble(String.valueOf(values.get("spltotalladimp20"))));
						
					}else{
						
						cell = row57.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp20"))));
						
					}
					
					
					
					
					
					

					cell = row58.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImports40"))));
					cell = row58.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					
					
						
						if("Term".equalsIgnoreCase(String.valueOf(values.get("ts_import_laden_basics_payment")))){

						 double laednim40Rate = 	Double.parseDouble(String.valueOf(values.get("tsladenImportRates")));
							cell.setCellValue(laednim40Rate * 2);

						}
						else{
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImportRates"))));
						 
				   }
					//cell.setCellValue(String.valueOf(values.get("ladenImportRates")));
						
						
						if(String.valueOf(values.get("port")).contains("JOAQJ")){
							cell = row58.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports40"))));
							cell = row58.createCell((short) 5);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));
							
							cell = row58.createCell((short) 6);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp40")))+Double.parseDouble(String.valueOf(values.get("spltotalladimp40"))));
							
							
						}else{
							cell = row58.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp40"))));
						}
					
					 
					 
					
					cell = row59.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row59.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row59.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					
					 if(String.valueOf(values.get("port")).contains("JOAQJ")){
							
							cell = row59.createCell((short) 5);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue("");
							cell = row59.createCell((short) 6);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue("");
							
						}
					
					

					cell = row60.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsexportLaden20"))));
					cell = row60.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					
					if(String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T"))
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tschina20Rate"))));
					else
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenExportRates"))));
					
					if(String.valueOf(values.get("port")).contains("JOAQJ")){
						
						cell = row60.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden20"))));
						cell = row60.createCell((short) 5);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));	
						
						cell = row60.createCell((short) 6);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp20")))+Double.parseDouble(String.valueOf(values.get("spltotalladexp20"))));
						
						
					}else{
					
					cell = row60.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp20"))));
					}
					
					
					cell = row61.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsexportLaden40"))));
					cell = row61.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
						if("Term".equalsIgnoreCase(String.valueOf(values.get("ts_export_laden_basics_payment")))){

							if(String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T")){
								double laednex40Rate = 	Double.parseDouble(String.valueOf(values.get("tschina40Rate")));
								cell.setCellValue(laednex40Rate * 2);
							}
							else{
								double laednex40Rate = 	Double.parseDouble(String.valueOf(values.get("tsladenExportRates")));
								cell.setCellValue(laednex40Rate * 2);
							}
						 

						}
						else{
							if(String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T"))
								cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tschina40Rate"))));
							else
								cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenExportRates"))));
						 
				   }
				//	cell.setCellValue(String.valueOf(values.get("ladenExportRates")));
						
						if(String.valueOf(values.get("port")).contains("JOAQJ")){
							
							cell = row61.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden40"))));
							cell = row61.createCell((short) 5);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));
								 
							 cell = row61.createCell((short) 6);
					         cell.setCellStyle(my_stylehead);
					         cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp40")))+Double.parseDouble(String.valueOf(values.get("spltotalladexp40"))));
							
							
						}else{
				         	 cell = row61.createCell((short) 4);
					         cell.setCellStyle(my_stylehead);
					         cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp40"))));
						}
					
					///////////////////////////////////////////////////////////////////////////////////////////////
				 
				 
				
				cell = row16.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row16.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				
				
				
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					
					cell = row16.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row16.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row16.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("husbandaryFee"))));	
					
					
				}else{
					
					
					cell = row16.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("husbandaryFee"))));	
					
					
				}
				
	if(String.valueOf(values.get("port")).contains("NLRTM") || String.valueOf(values.get("port")).contains("DEHAM")){
		cell = row62.createCell((short) 2);
		cell.setCellStyle(my_stylehead);
		cell.setCellValue(0);
		cell = row62.createCell((short) 3);
		cell.setCellStyle(my_stylehead);
		cell.setCellValue(0);
		cell = row62.createCell((short) 4);
		cell.setCellStyle(my_stylehead);
		cell.setCellValue(5);
				}else{
					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
				}

				
				cell = row17.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row17.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row17.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					
					cell = row17.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));
					
				}else{
					
					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));
					
				}
				
				
				
				
				cell = row18.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row18.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row18.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row18.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("conveyance"))));
					
				}else{
				
				cell = row18.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("conveyance"))));
				}
				
				cell = row19.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row19.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row19.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row19.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("courier"))));
					
				}else{
					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("courier"))));
					
				}
				
				
				
				
				cell = row20.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row20.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					
					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row20.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					
					cell = row20.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));
					
				}else{
					
					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));
					
				}
				
				
				
				cell = row21.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row21.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					
					cell = row21.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row21.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row21.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					
					
				}else{
					// ADDED BY SUG FOR IGNORING THE SERVICE TAX FOR THE SAID VOYAGES
					if(String.valueOf(values.get("port")).contains("BDCGP")){
					int count =	agencyTariffDetailDAO.ignoreServiceTax(voyage,String.valueOf(values.get("port")).split("-")[1]);
					
					if(count>0){
						cell = row21.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean("0"));
					}else{
						cell = row21.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					}
					
					
					} else if (String.valueOf(values.get("port")).contains("NSICT")) {
						
						cell = row21.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean("0"));
						
					} else{
						cell = row21.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					}
					
					
					
				}
				
				
				
				cell = row22.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row22.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if(String.valueOf(values.get("port")).contains("JOAQJ")){
					
					
					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row22.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row22.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("total"))));
				}else{
					
					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("total"))));	
					
				}
				
				
				
				
				if(!"".equalsIgnoreCase(String.valueOf(values.get("next_voy")))){
					
					List<Map<String, Object>>  rows1 = agencyTariffDetailDAO.agencyTariffRObDetal(  String.valueOf(values.get("next_voy")),String.valueOf(values.get("next_port")),String.valueOf(values.get("next_seq")));
					
					for (Map<String, Object> values1 : rows1) {
						
						excelSheet.addMergedRegion(new CellRangeAddress(26, 	26, 	0, 9 ));
						cell = row23.createCell((short) 0);
						cell.setCellValue("ROB CONTAINERS");
						cell.setCellStyle(my_style);
						
						
						cell = row24.createCell((short) 0);
						cell.setCellValue(String.valueOf(values.get("next_seq"))+"-"+String.valueOf(values.get("next_port")));
						excelSheet.addMergedRegion(new CellRangeAddress(28, 	29, 	0, 9 ));
						cell.setCellStyle(my_style);


						System.out.println(String.valueOf(values1.get("port")));
						
						cell = row25.createCell((short) 2);
						cell.setCellStyle(my_style1);
						cell.setCellValue("VESSEL");

						cell = row25.createCell((short) 4);
						cell.setCellStyle(my_style1);
						cell.setCellValue("VOYAGE");

						cell = row26.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(String.valueOf(values1.get("vessel")));

						cell = row27.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(String.valueOf(values.get("next_voy")));
						
						
						
						cell = row29.createCell((short) 2);
						cell.setCellStyle(my_style1);
						cell.setCellValue("CONTAINERS COUNT");
						cell = row29.createCell((short) 3);
						cell.setCellStyle(my_style1);
						cell.setCellValue("RATE PER BOX / TUES");
						cell = row29.createCell((short) 4);
						cell.setCellStyle(my_style1);
						cell.setCellValue("TOTAL ");
						cell = row30.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("EMPTY IMPORT");
						cell = row31.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row32.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row33.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("EMPTY EXPORT");
						cell = row34.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row35.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row36.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("LADEN IMPORT");
						cell = row37.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row38.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row39.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("LADEN EXPORT");	
						cell = row40.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row41.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row42.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("HUSBANDRY FEE");	
						cell = row43.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("COMMUNICATION");	
						cell = row44.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("CONVEYANCE");	
						cell = row45.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("COURIER");	
						cell = row46.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("OTHER");
						cell = row47.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("SERVICE TAX");
						cell = row48.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("TOTAL");
					 
						
						cell = row30.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row30.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row30.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						 
						

						cell = row31.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports20"))));
						cell = row31.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));
						cell = row31.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp20"))));
						
						
						
						cell = row32.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports40"))));
						cell = row32.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						
							
							if("Term".equalsIgnoreCase(String.valueOf(values.get("import_empty_basics_payment")))){

						 double import40Rate = 	Double.parseDouble(String.valueOf(values.get("emptyImportRates")));
							cell.setCellValue(import40Rate * 2);

						}
						else{
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));
						 
						}
						//cell.setCellValue(String.valueOf(values.get("emptyImportRates")));
						cell = row32.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp40"))));
						 
						
						
						
					    cell = row33.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row33.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row33.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
						

						cell = row34.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports20"))));
						cell = row34.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));
						cell = row34.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp20"))));
						 
						
						

						cell = row35.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports40"))));
						cell = row35.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						if("Term".equalsIgnoreCase(String.valueOf(values.get("export_empty_basics_payment")))){

							
							 double export40Rate = 	Double.parseDouble(String.valueOf(values.get("emptyExportRates")));
								cell.setCellValue(export40Rate * 2);

							}
							else{
								cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));
							 
					   }
						//cell.setCellValue(String.valueOf(values.get("emptyExportRates")));
						cell = row35.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp40"))));
						 
						
						
						cell = row36.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row36.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row36.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
						
						
						cell = row37.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports20"))));
						cell = row37.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));
						cell = row37.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp20"))));
						
						
						
						cell = row38.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports40"))));
						cell = row38.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						if("Term".equalsIgnoreCase(String.valueOf(values.get("import_laden_basics_payment")))){

							
							 double laednim40Rate = 	Double.parseDouble(String.valueOf(values.get("ladenImportRates	")));
								cell.setCellValue(laednim40Rate * 2);

							}
							else{
								cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));
							 
					   }
						//cell.setCellValue(String.valueOf(values.get("ladenImportRates")));
						cell = row38.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp40"))));
						
						
						cell = row39.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row39.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row39.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
						
						
						


						cell = row40.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden20"))));
						cell = row40.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportRates"))));
						cell = row40.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp20"))));
						
						
						cell = row41.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden40"))));
						cell = row41.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						
						
						if("Term".equalsIgnoreCase(String.valueOf(values.get("export_laden_basics_payment")))){
							
							 double laednex40Rate = 	Double.parseDouble(String.valueOf(values.get("ladenExportRates")));
								cell.setCellValue(laednex40Rate * 2);

							}
							else{
							 
					   }
						//cell.setCellValue(String.valueOf(values.get("ladenExportRates")));
						cell = row41.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp40"))));
						 
						 
						cell = row42.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row42.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row42.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("husbandaryFee"))));
						
						cell = row43.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row43.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row43.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("communication"))));
						
						cell = row44.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row44.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row44.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("conveyance"))));
						//jaya
						cell = row45.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row45.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row45.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("courier"))));
						
						cell = row46.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row46.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row46.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("other"))));
						
						cell = row47.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row47.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row47.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values1.get("serviceTax"))));
						
						cell = row48.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row48.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row48.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("total"))));
						
						cell = row49.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("GRAND TOTAL");
						
						cell = row49.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellFormula("round(SUM(E17+E36),2)");
						 
						
					}
					
				}
			 
	 
			}
			// OTHER PORTS
			else{
				XSSFSheet excelSheet = workbook.createSheet(String.valueOf(values.get("port")));
				excelSheet.setColumnWidth(0, 1000);
				excelSheet.setColumnWidth(1, 7500);
				excelSheet.setColumnWidth(2, 7500);
				excelSheet.setColumnWidth(3, 5500);
				excelSheet.setColumnWidth(4, 5500);
				excelSheet.setColumnWidth(5, 5500);
				excelSheet.setColumnWidth(6, 7500);
				Row row = excelSheet.createRow((short) 0);
				Row row1 = excelSheet.createRow((short) 2);
				Row row2 = excelSheet.createRow((short) 3);
				Row row3 = excelSheet.createRow((short) 5);
				
				// TRANSHIPMENT
				
				Row row4 = excelSheet.createRow((short) 6);
				Row row5 = excelSheet.createRow((short) 7);
				Row row6 = excelSheet.createRow((short) 8);
				Row row7 = excelSheet.createRow((short) 9);
				Row row8 = excelSheet.createRow((short) 10);
				Row row9 = excelSheet.createRow((short) 11);
				Row row10 = excelSheet.createRow((short) 12);
				Row row11 = excelSheet.createRow((short) 13);
				Row row12 = excelSheet.createRow((short) 14);
				Row row13 = excelSheet.createRow((short) 15);
				Row row14 = excelSheet.createRow((short) 16);
				Row row15 = excelSheet.createRow((short) 17);
				
				Row row50 = excelSheet.createRow((short) 18);
				Row row51 = excelSheet.createRow((short) 19);
				Row row52 = excelSheet.createRow((short) 20);
				Row row53 = excelSheet.createRow((short) 21);
				Row row54 = excelSheet.createRow((short) 22);
				Row row55 = excelSheet.createRow((short) 23);
				Row row56 = excelSheet.createRow((short) 24);
				Row row57 = excelSheet.createRow((short) 25);
				Row row58 = excelSheet.createRow((short) 26);
				Row row59 = excelSheet.createRow((short) 27);
				Row row60 = excelSheet.createRow((short) 28);
				Row row61 = excelSheet.createRow((short) 29);
				Row row62 = excelSheet.createRow((short) 31);
				
				
				
				Row row16 = excelSheet.createRow((short) 30);
				Row row17 = excelSheet.createRow((short) 32);
				Row row18 = excelSheet.createRow((short) 33);
				Row row19 = excelSheet.createRow((short) 34);
				Row row20 = excelSheet.createRow((short) 35);
				Row row21 = excelSheet.createRow((short) 36);
				Row row22 = excelSheet.createRow((short) 37);
				
				
				
				Row row23 = excelSheet.createRow((short) 38);
				Row row24 = excelSheet.createRow((short) 40);
				Row row25 = excelSheet.createRow((short) 41);
				Row row26 = excelSheet.createRow((short) 42);
				Row row27 = excelSheet.createRow((short) 43);
			//	Row row28 = excelSheet.createRow((short) 32);
				Row row29 = excelSheet.createRow((short) 44);
				Row row30 = excelSheet.createRow((short) 45);
				Row row31 = excelSheet.createRow((short) 46);
				Row row32 = excelSheet.createRow((short) 47);
				Row row33 = excelSheet.createRow((short) 48);
				Row row34 = excelSheet.createRow((short) 49);
				Row row35 = excelSheet.createRow((short) 50);
				Row row36 = excelSheet.createRow((short) 51);
				Row row37 = excelSheet.createRow((short) 52);
				Row row38 = excelSheet.createRow((short) 53);
				Row row39 = excelSheet.createRow((short) 54);
				Row row40 = excelSheet.createRow((short) 55);
				Row row41 = excelSheet.createRow((short) 56);
				Row row42 = excelSheet.createRow((short) 57);
				Row row43 = excelSheet.createRow((short) 58);
				Row row44 = excelSheet.createRow((short) 59);
				Row row45 = excelSheet.createRow((short) 60);
				Row row46 = excelSheet.createRow((short) 61);
				Row row47 = excelSheet.createRow((short) 62);
				Row row48 = excelSheet.createRow((short) 63);
				Row row49 = excelSheet.createRow((short) 65);
				Row row100 = excelSheet.createRow((short) 39); // NEWLY ADDED BY SUNDAR 




				excelSheet.addMergedRegion(new CellRangeAddress(0, 	1, 	0, 9 ));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue(String.valueOf(values.get("port")));
				cell.setCellStyle(my_style);


				System.out.println(String.valueOf(values.get("port")));
				
				cell = row1.createCell((short) 2);
				cell.setCellStyle(my_style1);
				cell.setCellValue("VESSEL");

				cell = row1.createCell((short) 4);
				cell.setCellStyle(my_style1);
				cell.setCellValue("VOYAGE");
				
				// ADDED BY SUNDAR -- TT2500039
				if(exchangeRatePortList.contains(port) || String.valueOf(values.get("port")).contains("CNTAO") || exchangeRatePortListForMorocco.contains(port) || exchangeRatePortListForLibya.contains(port)) {
					
					cell = row1.createCell((short) 6);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CURRENCY (" + String.valueOf(values.get("currency")) + ") - EXG RATE");
					
				}
				
				// ADDED BY SUGAND
//				if(String.valueOf(values.get("port")).contains("ESBCN") || String.valueOf(values.get("port")).contains("ESCSP") || String.valueOf(values.get("port")).contains("ESAPM")
//					|| String.valueOf(values.get("port")).contains("ESSAG") || String.valueOf(values.get("port")).contains("ESVLC")	
//					|| String.valueOf(values.get("port")).contains("AESHJ") || String.valueOf(values.get("port")).contains("PTLEI")
//					|| String.valueOf(values.get("port")).contains("PTLIS") || String.valueOf(values.get("port")).contains("ESALG")){
//					
//					cell = row1.createCell((short) 6);
//					cell.setCellStyle(my_style1);
//					cell.setCellValue("EXG RATE");
//					
//				}
				
				// ADDED BY SUNDAR FOR EXCHANGE RATE APPLICABLE LIST FOR MOROCCO
				
				if (exchangeRatePortListForMorocco.contains(port)) {
					
                    excelSheet.setColumnWidth(7, 11500);
					
					cell = row1.createCell((short) 7);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TRANSHIPMENT CURRENCY (" + String.valueOf(values.get("transCurrency")) + ") - EXG RATE");

				}
				
				// END

				cell = row2.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(String.valueOf(values.get("vessel")));

				cell = row2.createCell((short) 4);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(voyage);
				
				// ADDED BY SUNDAR -- TT2500039
				if(exchangeRatePortList.contains(port) || String.valueOf(values.get("port")).contains("CNTAO") || exchangeRatePortListForMorocco.contains(port) || exchangeRatePortListForLibya.contains(port)) {
					
					cell = row2.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(convertNullString(values.get("exgRate").toString()));
					
				}
				
				// ADDED BY SUNDAR FOR EXCHANGE RATE APPLICABLE LIST FOR MOROCCO

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row2.createCell((short) 7);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(convertNullString(values.get("transExgRate").toString()));

				}

				// END
				
				// ADDED BY SUGAND
//				if(String.valueOf(values.get("port")).contains("ESBCN") || String.valueOf(values.get("port")).contains("ESCSP") || String.valueOf(values.get("port")).contains("ESAPM")
//						|| String.valueOf(values.get("port")).contains("ESSAG") || String.valueOf(values.get("port")).contains("ESVLC")	
//						|| String.valueOf(values.get("port")).contains("AESHJ") || String.valueOf(values.get("port")).contains("PTLEI")
//						|| String.valueOf(values.get("port")).contains("PTLIS") || String.valueOf(values.get("port")).contains("ESALG")){
//					
//					cell = row2.createCell((short) 6);
//					cell.setCellStyle(my_stylehead);
//					cell.setCellValue(convertNullString(values.get("exgRate").toString()));
//					
//				}
				
				
				
				cell = row3.createCell((short) 2);
				cell.setCellStyle(my_style1);
				cell.setCellValue("CONTAINERS COUNT");
				cell = row3.createCell((short) 3);
				cell.setCellStyle(my_style1);
				cell.setCellValue("RATE PER BOX / TUES");
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row3.createCell((short) 4);
					cell.setCellStyle(my_style1);
					cell.setCellValue("MSK CONTAINERS COUNT");

					cell = row3.createCell((short) 5);
					cell.setCellStyle(my_style1);
					cell.setCellValue("RATE PER BOX / TUES");

					cell = row3.createCell((short) 6);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL ");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row3.createCell((short) 4);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CURRENCY");

					cell = row3.createCell((short) 5);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL ");

				} else {

					cell = row3.createCell((short) 4);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL ");

				}
				
				
				cell = row4.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("EMPTY IMPORT");
				cell = row5.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row6.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row7.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("EMPTY EXPORT");
				cell = row8.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row9.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row10.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("LADEN IMPORT");
				cell = row11.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row12.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row13.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("LADEN EXPORT");	
				cell = row14.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row15.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				
				
				// TRANSHIPMENT
				
				cell = row50.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_EMPTY IMPORT");
				cell = row51.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row52.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row53.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_EMPTY EXPORT");
				cell = row54.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row55.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row56.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_LADEN IMPORT");
				cell = row57.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row58.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				cell = row59.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("TS_LADEN EXPORT");	
				cell = row60.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("20'");
				cell = row61.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("40'");
				
				//
				cell = row16.createCell((short) 1);
				cell.setCellStyle(my_style1);
				cell.setCellValue("HUSBANDRY FEE");
				
				// NEWLY ADDED BY SUNDAR FOR TRKMX & TRDIL PORT
				
				if(String.valueOf(values.get("port")).contains("TRKMX")) {
					
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SUPERVISION FEE");
					// ENS MANUAL FILE
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TRANSPORTATION & SUNDRIES");
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("DARDANELLES IN");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("DARDANELLES OUT");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATIONS DARDANELLES IN");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATIONS DARDANELLES OUT");
					cell = row100.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");
					cell = row24.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");
					cell = row25.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row26.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row27.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				} else if(String.valueOf(values.get("port")).contains("TRDIL") || String.valueOf(values.get("port")).contains("TRALI") || String.valueOf(values.get("port")).contains("TRSOC")) { // TRIZM to TRALI
					
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SUPERVISION FEE");
					// ENS MANUAL FILE
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TRANSPORTATION & SUNDRIES");
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row100.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				} else if (String.valueOf(values.get("port")).contains("INCOK") || String.valueOf(values.get("port")).contains("INTUT")
						|| String.valueOf(values.get("port")).contains("ADANI") || String.valueOf(values.get("port")).contains("INHZA") 
						|| String.valueOf(values.get("port")).contains("INIXY") || String.valueOf(values.get("port")).contains("INPAV") 
						|| String.valueOf(values.get("port")).contains("IMICT") || String.valueOf(values.get("port")).contains("INCCU")
						|| String.valueOf(values.get("port")).contains("NSFT")) {
					
					// ENS MANUAL FILE
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");	
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");	
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");	
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");	
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("GST");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				} else if (String.valueOf(values.get("port")).contains("CNTAO")) {
					
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");	
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");	
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");	
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");	
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("INFORMATION SERVICE FEE");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				}  else if (String.valueOf(values.get("port")).contains("YEHOD") || String.valueOf(values.get("port")).contains("YEADE")) {
					
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");	
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");	
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");	
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");	
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("BERTHING FACILITATE FEE");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				} else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) {
					
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ADMINISTRATIVE");
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("STAMP DUTY & POST STAMPS");
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CORRESPONDENCE");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CUSTOMS CLEARANCE");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CAR_HIRE");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row100.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row24.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				} else if (slotKillApplicablePortList.contains(port)) {
					
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SLOT KILL IMPORT");	
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SLOT KILL EXPORT");	
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");	
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");	
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row23.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row100.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("GST");
					cell = row24.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				} else {
					
					// ENS MANUAL FILE
					cell = row62.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("ENS MANUAL FILING");	
					cell = row17.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COMMUNICATION");	
					cell = row18.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("CONVEYANCE");	
					cell = row19.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("COURIER");	
					cell = row20.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("OTHER");
					cell = row21.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("SERVICE TAX");
					cell = row22.createCell((short) 1);
					cell.setCellStyle(my_style1);
					cell.setCellValue("TOTAL");
					
				}
				
			    cell = row4.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row4.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row4.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row4.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row4.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row4.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row4.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row4.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}
				
				
				cell = row5.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports20"))));
				
				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row5.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportTwentyRates"))));

				} else {

					cell = row5.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row5.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports20"))));
					cell = row5.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));
					cell = row5.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyimp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row5.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));
					
					cell = row5.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalMtyImportTwenty"))));

				} else {
					
					cell = row5.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp20"))));
					
				}

				cell = row6.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports40"))));
				cell = row6.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("import_empty_basics_payment")))) {

						double import40Rate = Double.parseDouble(String.valueOf(values.get("emptyImportRates")));
						cell.setCellValue(import40Rate * 2);

					} else {
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));

					}

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row6.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports40"))));
					cell = row6.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));

					cell = row6.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyimp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row6.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row6.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalMtyImportFourty"))));

				} else {

					cell = row6.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp40"))));

				}

				cell = row7.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row7.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row7.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row7.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row7.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row7.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row7.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row7.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row8.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports20"))));

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row8.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportTwentyRates"))));

				} else {

					cell = row8.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row8.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports20"))));
					cell = row8.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));
					cell = row8.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyexp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row8.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row8.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalMtyExportTwenty"))));

				} else {
					cell = row8.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp20"))));

				}

				cell = row9.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports40"))));
				cell = row9.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("export_empty_basics_payment")))) {

						double export40Rate = Double.parseDouble(String.valueOf(values.get("emptyExportRates")));
						cell.setCellValue(export40Rate * 2);

					} else {
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));

					}

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row9.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports40"))));
					cell = row9.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));

					cell = row9.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyexp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row9.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row9.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalMtyExportFourty"))));

				} else {

					cell = row9.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp40"))));

				}

				cell = row10.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row10.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row10.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row10.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row10.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row10.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row10.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row10.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row11.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports20"))));

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row11.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportTwentyRates"))));

				} else {

					cell = row11.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row11.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports20"))));
					cell = row11.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));

					cell = row11.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalladimp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row11.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row11.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalLadenImportTwenty"))));

				} else {

					cell = row11.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp20"))));

				}

				cell = row12.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports40"))));
				cell = row12.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("import_laden_basics_payment")))) {

						double laednim40Rate = Double.parseDouble(String.valueOf(values.get("ladenImportRates")));
						cell.setCellValue(laednim40Rate * 2);

					} else {
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));

					}

				}

				// cell.setCellValue(String.valueOf(values.get("ladenImportRates")));

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {
					cell = row12.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports40"))));
					cell = row12.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));

					cell = row12.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalladimp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row12.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row12.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalLadenImportFourty"))));

				} else {

					cell = row12.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp40"))));

				}

				cell = row13.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row13.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row13.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row13.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row13.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row13.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row13.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row13.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row14.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden20"))));
				cell = row14.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T")) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("china20Rate"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportTwentyRates"))));

				} else {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row14.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden20"))));
					cell = row14.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));

					cell = row14.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalladexp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row14.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row14.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalLadenExportTwenty"))));

				} else {

					cell = row14.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp20"))));

				}

				cell = row15.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden40"))));
				cell = row15.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("export_laden_basics_payment")))) {

						if (String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T")) {
							double laednex40Rate = Double.parseDouble(String.valueOf(values.get("china40Rate")));
							cell.setCellValue(laednex40Rate * 2);
						} else {
							double laednex40Rate = Double.parseDouble(String.valueOf(values.get("ladenExportRates")));
							cell.setCellValue(laednex40Rate * 2);
						}

					} else {
						if (String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T"))
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("china40Rate"))));
						else
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportRates"))));

					}

				}

				// cell.setCellValue(String.valueOf(values.get("ladenExportRates")));

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row15.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden40"))));
					cell = row15.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));

					cell = row15.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalladexp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row15.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row15.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalLadenExportFourty"))));

				} else {

					cell = row15.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp40"))));

				}

				// TRANSHIPMENT

				cell = row50.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row50.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row50.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row50.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row50.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row50.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row50.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row50.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row51.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyImports20"))));

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row51.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transEmptyImportTwentyRates"))));

				} else {

					cell = row51.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyImportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row51.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports20"))));
					cell = row51.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));
					cell = row51.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyimp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row51.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row51.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransMtyImportTwenty"))));

				} else {

					cell = row51.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp20"))));

				}

				cell = row52.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyImports40"))));
				cell = row52.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transEmptyImportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("ts_import_empty_basics_payment")))) {

						double import40Rate = Double.parseDouble(String.valueOf(values.get("tsemptyImportRates")));
						cell.setCellValue(import40Rate * 2);

					} else {
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyImportRates"))));

					}

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row52.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyImports40"))));
					cell = row52.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyImportRates"))));

					cell = row52.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyimp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row52.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row52.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransMtyImportFourty"))));

				} else {

					cell = row52.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyimp40"))));

				}

				cell = row53.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row53.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row53.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row53.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row53.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row53.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row53.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row53.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row54.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyExports20"))));

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row54.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transEmptyExportTwentyRates"))));

				} else {

					cell = row54.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyExportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row54.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports20"))));
					cell = row54.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));
					cell = row54.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyexp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row54.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row54.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransMtyExportTwenty"))));

				} else {

					cell = row54.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp20"))));

				}

				cell = row55.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsmtyExports40"))));
				cell = row55.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transEmptyExportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("ts_export_empty_basics_payment")))) {

						double export40Rate = Double.parseDouble(String.valueOf(values.get("tsemptyExportRates")));
						cell.setCellValue(export40Rate * 2);

					} else {
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsemptyExportRates"))));

					}

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row55.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_mtyExports40"))));
					cell = row55.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_emptyExportRates"))));

					cell = row55.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalmtyexp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row55.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row55.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransMtyExportFourty"))));

				} else {

					cell = row55.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalmtyexp40"))));

				}

				cell = row56.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row56.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row56.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row56.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row56.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row56.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row56.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row56.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row57.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImports20"))));

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row57.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transLadenImportTwentyRates"))));

				} else {

					cell = row57.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row57.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports20"))));
					cell = row57.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));

					cell = row57.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalladimp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row57.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row57.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransLadenImportTwenty"))));

				} else {

					cell = row57.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp20"))));

				}

				cell = row58.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImports40"))));
				cell = row58.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transLadenImportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("ts_import_laden_basics_payment")))) {

						double laednim40Rate = Double.parseDouble(String.valueOf(values.get("tsladenImportRates")));
						cell.setCellValue(laednim40Rate * 2);

					} else {
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenImportRates"))));

					}

				}

				// cell.setCellValue(String.valueOf(values.get("ladenImportRates")));

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {
					cell = row58.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_ladenImports40"))));
					cell = row58.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenImportRates"))));

					cell = row58.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalladimp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row58.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row58.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransLadenImportFourty"))));

				} else {

					cell = row58.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladimp40"))));

				}

				cell = row59.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");
				cell = row59.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue("");

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row59.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row59.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row59.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row59.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");
					cell = row59.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				} else {

					cell = row59.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

				}

				cell = row60.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsexportLaden20"))));
				cell = row60.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T")) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tschina20Rate"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transLadenExportTwentyRates"))));

				} else {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenExportRates"))));

				}

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row60.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden20"))));
					cell = row60.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));

					cell = row60.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp20"))) + Double.parseDouble(String.valueOf(values.get("spltotalladexp20"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row60.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row60.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransLadenExportTwenty"))));

				} else {

					cell = row60.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp20"))));

				}

				cell = row61.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsexportLaden40"))));
				cell = row61.createCell((short) 3);
				cell.setCellStyle(my_stylehead);

				if (exchangeRatePortListForMorocco.contains(port)) {

					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transLadenExportFourtyRates"))));

				} else {

					if ("Term".equalsIgnoreCase(String.valueOf(values.get("ts_export_laden_basics_payment")))) {

						if (String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T")) {
							double laednex40Rate = Double.parseDouble(String.valueOf(values.get("tschina40Rate")));
							cell.setCellValue(laednex40Rate * 2);
						} else {
							double laednex40Rate = Double.parseDouble(String.valueOf(values.get("tsladenExportRates")));
							cell.setCellValue(laednex40Rate * 2);
						}

					} else {
						if (String.valueOf(values.get("chinaPort")).equalsIgnoreCase("T"))
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tschina40Rate"))));
						else
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tsladenExportRates"))));

					}

				}

				// cell.setCellValue(String.valueOf(values.get("ladenExportRates")));

				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row61.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spl_exportLaden40"))));
					cell = row61.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("spcl_ladenExportRates"))));

					cell = row61.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp40"))) + Double.parseDouble(String.valueOf(values.get("spltotalladexp40"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {
					
					cell = row61.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row61.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalTransLadenExportFourty"))));

				} else {

					cell = row61.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("tstotalladexp40"))));

				}
					
					///////////////////////////////////////////////////////////////////////////////////////////////
				 
				 
				
				cell = row16.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row16.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row16.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row16.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row16.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("husbandaryFee"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row16.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("transCurrency")));

					cell = row16.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("husbandaryFee"))));

				} else {

					cell = row16.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("husbandaryFee"))));

				}
				
				if (String.valueOf(values.get("port")).contains("NLRTM") || String.valueOf(values.get("port")).contains("DEHAM")) {

					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

				} else if (String.valueOf(values.get("port")).contains("TRKMX") || String.valueOf(values.get("port")).contains("TRDIL")
						|| String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC")
						) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI

					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("supervisionFees"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));
					cell = row62.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

				} else if (slotKillApplicablePortList.contains(port)) { // NEWLY ADDED BY SUNDAR
					
					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("slotKillImport"))));
					
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("slotKillImportRates"))));
					
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalSlotKillImport"))));
				
				} else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) {
					
					// ADMINISTRATIVE FEE
					
					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("administrativeFee"))));
					
				} else {

					cell = row62.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row62.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

				}

				if (!(slotKillApplicablePortList.contains(port))) {
					
					cell = row17.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row17.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
				}
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {
					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row17.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row17.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));

				} else if (String.valueOf(values.get("port")).contains("TRKMX") || String.valueOf(values.get("port")).contains("TRDIL")
						|| String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC")
						) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI
					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row17.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));

				} else if (slotKillApplicablePortList.contains(port)) { // NEWLY ADDED BY SUNDAR
					
					cell = row17.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("slotKillExport"))));
					
					cell = row17.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("slotKillExportRates"))));
					
					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalSlotKillExport"))));
				
				}  else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) { // NEWLY ADDED BY SUNDAR
					
					// STAMP DUTY POST STAMPS
					
					cell = row17.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row17.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("stampDutyPostStamps"))));
				
				} else {

					cell = row17.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));

				}
				
				
				
				
				cell = row18.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row18.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row18.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row18.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("conveyance"))));

				} else if (String.valueOf(values.get("port")).contains("TRKMX") || String.valueOf(values.get("port")).contains("TRDIL")
						|| String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC")
						) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI

					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row18.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("conveyance"))));

				} else if (slotKillApplicablePortList.contains(port)) {
					
					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
				
				} else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) {
					
					cell = row18.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row18.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));
				
				} else {

					cell = row18.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("conveyance"))));

				}
				
				cell = row19.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row19.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row19.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row19.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("courier"))));

				} else if (String.valueOf(values.get("port")).contains("TRKMX") || String.valueOf(values.get("port")).contains("TRDIL")
						|| String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC")
						) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI

					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("transportationSundriesFee"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row19.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("courier"))));

				} else if (slotKillApplicablePortList.contains(port)) {
					
					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communication"))));
				
				} else {

					cell = row19.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("courier"))));

				}
				
				
				
				
				cell = row20.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row20.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row20.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row20.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));

				} else if (String.valueOf(values.get("port")).contains("TRKMX")) { // NEWLY ADDED BY SUNDAR

					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("dardanellesIn"))));

				} else if (String.valueOf(values.get("port")).contains("TRDIL") || String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC") || slotKillApplicablePortList.contains(port)) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI

					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("conveyance"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row20.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));

				}  else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) { // NEWLY ADDED BY SUNDAR
					
					// CORRESPONDENCE
					
					cell = row20.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row20.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("correspondence"))));
				
				} else {

					cell = row20.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));

				}
				
				
				
				cell = row21.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row21.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row21.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row21.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row21.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));

				} else if (String.valueOf(values.get("port")).contains("TRKMX")) { // NEWLY ADDED BY SUNDAR

					cell = row21.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("dardanellesOut"))));

				} else if (String.valueOf(values.get("port")).contains("TRDIL") || String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC") || slotKillApplicablePortList.contains(port)) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI

					cell = row21.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("courier"))));

				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row21.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(String.valueOf(values.get("currency")));

					cell = row21.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));

				}  else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) { // NEWLY ADDED BY SUNDAR
					
					// STAMP DUTY POST STAMPS
					
					cell = row21.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row21.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row21.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("customsClearance"))));
				
				} else {
					// ADDED BY SUG FOR IGNORING THE SERVICE TAX FOR THE SAID VOYAGES
					if (String.valueOf(values.get("port")).contains("BDCGP")) {
						int count = agencyTariffDetailDAO.ignoreServiceTax(voyage, String.valueOf(values.get("port")).split("-")[1]);

						if (count > 0) {
							cell = row21.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(checkNullBoolean("0"));
						} else {
							cell = row21.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
						}

					} else if (String.valueOf(values.get("port")).contains("NSICT")) {
						
						cell = row21.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean("0"));
						
					} else {
						cell = row21.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					}

				}
				
				
				
				cell = row22.createCell((short) 2);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				cell = row22.createCell((short) 3);
				cell.setCellStyle(my_stylehead);
				cell.setCellValue(0);
				
				if (String.valueOf(values.get("port")).contains("JOAQJ")) {

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					cell = row22.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row22.createCell((short) 6);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("total"))));

				} else if (String.valueOf(values.get("port")).contains("TRKMX")) { // NEWLY ADDED BY SUNDAR

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("communicationsDardanellesIn"))));

				} else if (String.valueOf(values.get("port")).contains("TRDIL") || String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC") || slotKillApplicablePortList.contains(port)) { // NEWLY ADDED BY SUNDAR // TRIZM to TRALI

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));

				} else if (String.valueOf(values.get("port")).contains("INCOK") || String.valueOf(values.get("port")).contains("INTUT")
						|| String.valueOf(values.get("port")).contains("ADANI") || String.valueOf(values.get("port")).contains("NSFT")
						|| String.valueOf(values.get("port")).contains("INHZA") || String.valueOf(values.get("port")).contains("INIXY")
						|| String.valueOf(values.get("port")).contains("INPAV") || String.valueOf(values.get("port")).contains("IMICT") 
						|| String.valueOf(values.get("port")).contains("INCCU") || String.valueOf(values.get("port")).contains("NSICT")) { // NEWLY ADDED BY SUNDAR

					String sector = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_SECTOR,new Object[]{voyage}, String.class);
					
					if(sector.equalsIgnoreCase("IMS") && String.valueOf(values.get("port")).contains("NSFT")){
						
						cell = row22.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("gst"))));
						
					} else if (String.valueOf(values.get("port")).contains("NSICT")) { 
						
						cell = row22.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("serviceTax"))));
						
					}else {
						
						cell = row22.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("gst"))));
					}
					

				} else if (String.valueOf(values.get("port")).contains("CNTAO")) { // NEWLY ADDED BY SUNDAR

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("information_service_fees"))));
					
					// GOKUl
				     comment   = headComment + "\n "+  result2.append("| CNTAO") + "\n "+ headComment;
				     comment1 = "\n "+ result3.append(" INFORMATION SERVICE FEE RATE: " + Double.parseDouble(String.valueOf(values.get("information_service_fees_rate")))).append("  *  CONTAINER COUNTS: " + Double.parseDouble(String.valueOf(values.get("cntaocontainercount")))).append("  /  EXG RATE: " + Double.parseDouble(String.valueOf(values.get("exgRate")))) + "\n "+separateComment;
				     
				     ChTotal = (Double.parseDouble(String.valueOf(values.get("information_service_fees_rate"))) * Double.parseDouble(String.valueOf(values.get("cntaocontainercount"))) / Double.parseDouble(String.valueOf(values.get("exgRate").toString())));
					
				 	 slastComment ="\n "+"| Total: "+ChTotal+ "\n "+separateComment ;
				 	 // END
				 	 
				 	//popup design Gokul
				 	XSSFCreationHelper richTextFactory = workbook.getCreationHelper();
					XSSFDrawing drawing = excelSheet.createDrawingPatriarch();
					XSSFClientAnchor anchor =null;
					anchor = drawing.createAnchor(0, 0, 0, 0, 0, 10, 11, 25);
					XSSFComment comment01 = drawing.createCellComment(anchor);
					XSSFRichTextString rtf1 = richTextFactory.createRichTextString(comment+comment1+slastComment);
					comment01.setString(rtf1); 
					XSSFFont commentFormatter = workbook.createFont();
					commentFormatter.setFontHeightInPoints((short) 14);
					commentFormatter.setFontName("Vijaya");
					commentFormatter.setColor(IndexedColors.DARK_BLUE.getIndex());
					rtf1.applyFont(commentFormatter);
					comment01.setString(rtf1); 
					cell.setCellComment(comment01);
						//END
						

				}  else if (String.valueOf(values.get("port")).contains("YEHOD") || String.valueOf(values.get("port")).contains("YEADE")) { // NEWLY ADDED BY SUNDAR

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("berthing_facilitate_fees"))));
					
				} else if (exchangeRatePortListForMorocco.contains(port)) {

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue("");

					cell = row22.createCell((short) 5);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("total"))));

				}  else if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) { // NEWLY ADDED BY SUNDAR
					
					// CAR HIRE
					
					cell = row22.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row22.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("carHire"))));
				
				} else {

					cell = row22.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("total"))));

				}
				
				// NEWLY ADDED BY SUNDAR FOR TRKMX & TRDIL PORT
				
				if (String.valueOf(values.get("port")).contains("TRKMX")) {

					cell = row23.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row23.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row23.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("communicationsDardanellesOut"))));

					cell = row100.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row100.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row100.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("conveyance"))));
					
					cell = row24.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row24.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row24.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("courier"))));
					
					cell = row25.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row25.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row25.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("other"))));
					
					cell = row26.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row26.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row26.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					
					cell = row27.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row27.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);

					cell = row27.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("total"))));

				}
				
				if (String.valueOf(values.get("port")).contains("TRDIL") || String.valueOf(values.get("port")).contains("TRALI")
						|| String.valueOf(values.get("port")).contains("TRSOC") || slotKillApplicablePortList.contains(port)) { // TRIZM to TRALI
					
					cell = row23.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row23.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					if (String.valueOf(values.get("port")).contains("NSICT")) {
							
							cell = row23.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(checkNullBoolean("0"));
							
					} else {
					
						cell = row23.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					
					}
					
					if(String.valueOf(values.get("port")).contains("BMCT") || slotKillApplicablePortList.contains(port)) {
						
						cell = row100.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						
						cell = row100.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						
						if (String.valueOf(values.get("port")).contains("NSICT")) { 
								
							cell = row100.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("serviceTax"))));
								
						} else {
						
							cell = row100.createCell((short) 4);
							cell.setCellStyle(my_stylehead);
							cell.setCellValue(checkNullBoolean(String.valueOf(values.get("gst"))));
						
						}
						
						cell = row24.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						
						cell = row24.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						
						cell = row24.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values.get("total"))));
						
					} else {
						
						cell = row100.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						
						cell = row100.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						
						cell = row100.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values.get("total"))));
						
					}
					
				}
				
				if(String.valueOf(values.get("port")).contains("INCOK") || String.valueOf(values.get("port")).contains("INTUT")
						|| String.valueOf(values.get("port")).contains("ADANI") || String.valueOf(values.get("port")).contains("YEADE")
						|| String.valueOf(values.get("port")).contains("INHZA") || String.valueOf(values.get("port")).contains("INIXY")
						|| String.valueOf(values.get("port")).contains("INPAV") || String.valueOf(values.get("port")).contains("IMICT")
						|| String.valueOf(values.get("port")).contains("CNTAO") || String.valueOf(values.get("port")).contains("INCCU") 
						|| String.valueOf(values.get("port")).contains("NSFT") || String.valueOf(values.get("port")).contains("YEHOD")) {
					
					cell = row23.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row23.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row23.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("total"))));
					
				}
				
				if (String.valueOf(values.get("port")).contains("LYKHO") || String.valueOf(values.get("port")).contains("LYBEN") || String.valueOf(values.get("port")).contains("LYMRA")) { // NEWLY ADDED BY SUNDAR
											
					cell = row23.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row23.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row23.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(Double.parseDouble(String.valueOf(values.get("other"))));
					
					cell = row100.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row100.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row100.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("serviceTax"))));
					
					cell = row24.createCell((short) 2);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row24.createCell((short) 3);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(0);
					
					cell = row24.createCell((short) 4);
					cell.setCellStyle(my_stylehead);
					cell.setCellValue(checkNullBoolean(String.valueOf(values.get("total"))));
				
				}
				
				
				if(!"".equalsIgnoreCase(String.valueOf(values.get("next_voy")))){
					
					List<Map<String, Object>>  rows1 = agencyTariffDetailDAO.agencyTariffRObDetal(  String.valueOf(values.get("next_voy")),String.valueOf(values.get("next_port")),String.valueOf(values.get("next_seq")));
					
					for (Map<String, Object> values1 : rows1) {
						
						excelSheet.addMergedRegion(new CellRangeAddress(26, 	26, 	0, 9 ));
						cell = row23.createCell((short) 0);
						cell.setCellValue("ROB CONTAINERS");
						cell.setCellStyle(my_style);
						
						
						cell = row24.createCell((short) 0);
						cell.setCellValue(String.valueOf(values.get("next_seq"))+"-"+String.valueOf(values.get("next_port")));
						excelSheet.addMergedRegion(new CellRangeAddress(28, 	29, 	0, 9 ));
						cell.setCellStyle(my_style);


						System.out.println(String.valueOf(values1.get("port")));
						
						cell = row25.createCell((short) 2);
						cell.setCellStyle(my_style1);
						cell.setCellValue("VESSEL");

						cell = row25.createCell((short) 4);
						cell.setCellStyle(my_style1);
						cell.setCellValue("VOYAGE");

						cell = row26.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(String.valueOf(values1.get("vessel")));

						cell = row27.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(String.valueOf(values.get("next_voy")));
						
						
						
						cell = row29.createCell((short) 2);
						cell.setCellStyle(my_style1);
						cell.setCellValue("CONTAINERS COUNT");
						cell = row29.createCell((short) 3);
						cell.setCellStyle(my_style1);
						cell.setCellValue("RATE PER BOX / TUES");
						cell = row29.createCell((short) 4);
						cell.setCellStyle(my_style1);
						cell.setCellValue("TOTAL ");
						cell = row30.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("EMPTY IMPORT");
						cell = row31.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row32.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row33.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("EMPTY EXPORT");
						cell = row34.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row35.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row36.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("LADEN IMPORT");
						cell = row37.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row38.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row39.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("LADEN EXPORT");	
						cell = row40.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("20'");
						cell = row41.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("40'");
						cell = row42.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("HUSBANDRY FEE");	
						cell = row43.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("COMMUNICATION");	
						cell = row44.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("CONVEYANCE");	
						cell = row45.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("COURIER");	
						cell = row46.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("OTHER");
						cell = row47.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("SERVICE TAX");
						cell = row48.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("TOTAL");
					 
						
						cell = row30.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row30.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row30.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						 
						

						cell = row31.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports20"))));
						cell = row31.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));
						cell = row31.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp20"))));
						
						
						
						cell = row32.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyImports40"))));
						cell = row32.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						
							
							if("Term".equalsIgnoreCase(String.valueOf(values.get("import_empty_basics_payment")))){

						 double import40Rate = 	Double.parseDouble(String.valueOf(values.get("emptyImportRates")));
							cell.setCellValue(import40Rate * 2);

						}
						else{
							cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyImportRates"))));
						 
						}
						//cell.setCellValue(String.valueOf(values.get("emptyImportRates")));
						cell = row32.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyimp40"))));
						 
						
						
						
					    cell = row33.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row33.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row33.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
						

						cell = row34.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports20"))));
						cell = row34.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));
						cell = row34.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp20"))));
						 
						
						

						cell = row35.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("mtyExports40"))));
						cell = row35.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						if("Term".equalsIgnoreCase(String.valueOf(values.get("export_empty_basics_payment")))){

							
							 double export40Rate = 	Double.parseDouble(String.valueOf(values.get("emptyExportRates")));
								cell.setCellValue(export40Rate * 2);

							}
							else{
								cell.setCellValue(Double.parseDouble(String.valueOf(values.get("emptyExportRates"))));
							 
					   }
						//cell.setCellValue(String.valueOf(values.get("emptyExportRates")));
						cell = row35.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalmtyexp40"))));
						 
						
						
						cell = row36.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row36.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row36.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
						
						
						cell = row37.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports20"))));
						cell = row37.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));
						cell = row37.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp20"))));
						
						
						
						cell = row38.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImports40"))));
						cell = row38.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						if("Term".equalsIgnoreCase(String.valueOf(values.get("import_laden_basics_payment")))){

							
							 double laednim40Rate = 	Double.parseDouble(String.valueOf(values.get("ladenImportRates	")));
								cell.setCellValue(laednim40Rate * 2);

							}
							else{
								cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenImportRates"))));
							 
					   }
						//cell.setCellValue(String.valueOf(values.get("ladenImportRates")));
						cell = row38.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladimp40"))));
						
						
						cell = row39.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row39.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						cell = row39.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue("");
						
						
						
						


						cell = row40.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden20"))));
						cell = row40.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("ladenExportRates"))));
						cell = row40.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp20"))));
						
						
						cell = row41.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("exportLaden40"))));
						cell = row41.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						
						
						if("Term".equalsIgnoreCase(String.valueOf(values.get("export_laden_basics_payment")))){
							
							 double laednex40Rate = 	Double.parseDouble(String.valueOf(values.get("ladenExportRates")));
								cell.setCellValue(laednex40Rate * 2);

							}
							else{
							 
					   }
						//cell.setCellValue(String.valueOf(values.get("ladenExportRates")));
						cell = row41.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values.get("totalladexp40"))));
						 
						 
						cell = row42.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row42.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row42.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("husbandaryFee"))));
						
						cell = row43.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row43.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row43.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("communication"))));
						
						cell = row44.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row44.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row44.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("conveyance"))));
						//jaya
						cell = row45.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row45.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row45.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("courier"))));
						
						cell = row46.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row46.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row46.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("other"))));
						
						cell = row47.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row47.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row47.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(checkNullBoolean(String.valueOf(values1.get("serviceTax"))));
						
						cell = row48.createCell((short) 2);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row48.createCell((short) 3);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(0);
						cell = row48.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellValue(Double.parseDouble(String.valueOf(values1.get("total"))));
						
						cell = row49.createCell((short) 1);
						cell.setCellStyle(my_style1);
						cell.setCellValue("GRAND TOTAL");
						
						cell = row49.createCell((short) 4);
						cell.setCellStyle(my_stylehead);
						cell.setCellFormula("round(SUM(E17+E36),2)");
						 
						
					}
					
				}
			 
	 
			}
			
			
			
			
		}
		writeExcel(workbook, exportFilesPath,voyage);
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		auditLogDao.auditLogForInsertList(new Object(), "F0292", "", "EXPORT");
	}
	
	
	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath,String voyage) {
		String l_str_file_out = filePath + File.separator  +"AgencyTariffDetails-"+ voyage +".xlsx";
		 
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
	
	private String convertNullString(String value) {
		if (!value.equals("null") && value != null) {
			value = value.trim();
		} else {
			value = "0.0";
		}
		return value;
	}
	
	
	@Override
	public AgencyTariffDetailResultBean checkShiftBooking(AgencyTariffDetailBean agencyTariffDetailBean,String approveFrom) throws CustomException {
		
		return agencyTariffDetailDAO.checkShiftBooking(agencyTariffDetailBean,approveFrom);
	}

	@Override
	public boolean refreshDataForAutoApproval(String voyage) throws Exception {
		String check =null;
		return agencyTariffDetailDAO.refreshDataForAutoApproval(voyage,check);
	}
	
	@Override
	public void refreshPortData(String voyage, String port) {
		String check =null;
		agencyTariffDetailDAO.refreshPortData(voyage, port, check);
	}

}
