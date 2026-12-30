package com.feedertech.mis.boundWiseUtilization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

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

@Service
public class BoundWiseUtilServiceImpl implements BoundWiseUtilService {

	@Autowired
	BoundWiseUtilDAO bWiseDao;

	@Override
	public String generateExcelReport(BoundWiseUtilBean bean, String exportFilesPath, String number) throws Exception {
		// TODO Auto-generated method stub		
		String fileName = "";

		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.PLUM.index);
			font.setFontHeightInPoints((short) 15);
			mainHeaderStyle.setFont(font);
			
			XSSFCellStyle headerStyle = wb.createCellStyle();
			headerStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			headerStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			headerStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			headerStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			headerStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			headerStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			headerStyle.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
			headerStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 12);
			headerStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LIME.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 30);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.DARK_RED.index);
			font1.setFontHeightInPoints((short) 8);
			subHeaderStyle.setFont(font1);

			
			String sheetNames[] = { "EastBound", "WestBound", "EastBoundAverage", "WestBoundAverage" };

			for (int i = 0; i < sheetNames.length; i++) {
				XSSFSheet excelSheet = wb.createSheet(sheetNames[i]);
				String Sheetname = sheetNames[i];
				
				
				// set main header
				setExcelMainHeader(excelSheet, mainHeaderStyle, Sheetname);
				// set Excel rows
				setExcelRows(excelSheet, wb, bean, subHeaderStyle, Sheetname, mainHeaderStyle, headerStyle);
				}
			
			writeExcel(wb, exportFilesPath, number);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderStyle, String sheetname) {
		// TODO Auto-generated method stub

		Row row = excelSheet.createRow(0);		
		Cell cell = row.createCell(0);
		cell.setCellStyle(mainHeaderStyle);
		if (sheetname.equals("EastBound")) {
			cell.setCellValue("East Bound Utilization");
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 12));
		} else if (sheetname.equals("WestBound")) {
			cell.setCellValue("West Bound Utilization");
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 12));
		} else if (sheetname.equals("EastBoundAverage")) {
			cell.setCellValue("East Bound Average");
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 13));
		} else if (sheetname.equals("WestBoundAverage")) {
			cell.setCellValue("West Bound Average");
			excelSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 13));
		}
	}

	private void setExcelRows(XSSFSheet excelSheet, XSSFWorkbook wb, BoundWiseUtilBean bean, XSSFCellStyle subHeaderStyle, String sheetname, XSSFCellStyle mainHeaderStyle, XSSFCellStyle headerStyle) {
		// TODO Auto-generated method stub		
	 String sec = "";
		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 10);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 8);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 10);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 8);

			my_style4.setFont(font3);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			double TotalTues = 0;
			double TotalWgt = 0;
			double teusKHL = 0;
			double weightKHL = 0;
			double teusJEA = 0;
			double weightJEA = 0;
			double teusSOH = 0;
			double weightSOH = 0;

			// For Average Count
			int n = 0;
			int m = 0;
			int khlT = 0;
			int jeaT = 0;
			int sohT = 0;
			int khlWT = 0;
			int jeaWT = 0;
			int sohWT = 0;
			int munT = 0;
			int hazT = 0;
			int nsaT = 0;
			int munWT = 0;
			int hazWT = 0;
			int nsaWT = 0;
			
			int rowNumberCount = 1;
			
			String sector[] = bean.getSectorId().split(",");
			for(int i=0;i<sector.length;i++) {
				if(sec == "") {
					sec = sector[i];					
				}else {
					sec += ","+sector[i];
				}
			}
			
			sec = sec.replaceAll("'", "");
					

				TotalTues = 0;
				TotalWgt = 0;
				teusKHL = 0;
				weightKHL = 0;
				teusJEA = 0;
				weightJEA = 0;
				teusSOH = 0;
				weightSOH = 0;

				// For Average Count
				n = 0;
				m = 0;
				khlT = 0;
				jeaT = 0;
				sohT = 0;
				khlWT = 0;
				jeaWT = 0;
				sohWT = 0;
				munT = 0;
				hazT = 0;
				nsaT = 0;
				munWT = 0;
				hazWT = 0;
				nsaWT = 0;
					
			if (sheetname.equals("EastBound")) {
				
				List<Map<String, Object>> EastList = bWiseDao.getEastList(bean,sec);
				
				if(!EastList.isEmpty()) {

				String voyageEb = EastList.get(0).get("voyage").toString();
				
				// Sub-Header Insert
				setExcelSubHeader(excelSheet, rowNumberCount, subHeaderStyle, sheetname,voyageEb,sec,headerStyle);	
				rowNumberCount = rowNumberCount + 3;

				for (Map<String, Object> values : EastList) {

					double tuesTotal = 0;
					double wgtTotal = 0;
					int count = 0;

					if (values.get("voyage").toString().equals(voyageEb)) {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("slotcode").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Integer.parseInt(values.get("teusalloc").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("teusalloc").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Integer.parseInt(values.get("weightalloc").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("weightalloc").toString()));

						if (values.get("aekhl") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("aekhl").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("aekhl").toString()));
							teusKHL = teusKHL + (Integer.parseInt(values.get("aekhl").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusKHL = teusKHL + 0;
						}

						if (values.get("aekhlwgt") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("aekhlwgt").toString());
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("aekhlwgt").toString()));
						weightKHL = weightKHL + (Integer.parseInt(values.get("aekhlwgt").toString())); 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightKHL = weightKHL + 0;
						}
						
						if (values.get("aejea") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("aejea").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("aejea").toString()));
							teusJEA = teusJEA + (Integer.parseInt(values.get("aejea").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusJEA = teusJEA + 0;
						}

						if (values.get("aejeawgt") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("aejeawgt").toString());
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("aejeawgt").toString())); 
						weightJEA = weightJEA + (Integer.parseInt(values.get("aejeawgt").toString())); 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightJEA = weightJEA + 0;
						}

						if (values.get("omsoh") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("omsoh").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("omsoh").toString()));
							teusSOH = teusSOH + (Integer.parseInt(values.get("omsoh").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusSOH = teusSOH + 0;
						}

						if (values.get("omsohwgt") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("omsohwgt").toString());
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("omsohwgt").toString())); 
						weightSOH = weightSOH + (Integer.parseInt(values.get("omsohwgt").toString())); 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightSOH = weightSOH + 0;
						}

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(tuesTotal);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(wgtTotal);

						if (!values.get("teusalloc").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("teusalloc").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

						if (!values.get("weightalloc").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("weightalloc").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

					} else {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue("TOTAL");

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalTues);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalWgt);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusKHL);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightKHL);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusJEA);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightJEA);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusSOH);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightSOH);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusKHL + teusJEA + teusSOH);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightKHL + weightJEA + weightSOH);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

						int co = 6;
						rowNumberCount++;
						Row row1 = excelSheet.createRow((short) rowNumberCount++);
						Cell cell1 = row1.createCell(co++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("Light By");
						excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount-1, (short) rowNumberCount-1, 6, (short) 8));

						cell1 = row1.createCell(co + 2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(((teusKHL + teusJEA + teusSOH) - TotalTues));

						cell1 = row1.createCell(co + 3);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((weightKHL + weightJEA + weightSOH) - TotalWgt);

						rowNumberCount = rowNumberCount + 2;

						TotalTues = 0;
						TotalWgt = 0;
						tuesTotal = 0;
						wgtTotal = 0;
						teusKHL = 0;
						weightKHL = 0;
						teusJEA = 0;
						weightJEA = 0;
						teusSOH = 0;
						weightSOH = 0;

						voyageEb = values.get("voyage").toString();
						// Sub-Header Insert
						setExcelSubHeader(excelSheet, rowNumberCount, subHeaderStyle, sheetname, voyageEb,sec,headerStyle);

						count = 0;
						rowNumberCount = rowNumberCount + 3;
						Row row2 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("slotcode").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(Integer.parseInt(values.get("teusalloc").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("teusalloc").toString()));

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(Integer.parseInt(values.get("weightalloc").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("weightalloc").toString()));

						if (values.get("aekhl") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("aekhl").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("aekhl").toString()));
							teusKHL = teusKHL + (Integer.parseInt(values.get("aekhl").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusKHL = teusKHL + 0;
						}

						if (values.get("aekhlwgt") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("aekhlwgt").toString());
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("aekhlwgt").toString()));
						weightKHL = weightKHL + (Integer.parseInt(values.get("aekhlwgt").toString())); 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightKHL = weightKHL + 0;
						}
						
						if (values.get("aejea") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("aejea").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("aejea").toString()));
							teusJEA = teusJEA + (Integer.parseInt(values.get("aejea").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusJEA = teusJEA + 0;
						}

						if (values.get("aejeawgt") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("aejeawgt").toString());
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("aejeawgt").toString())); 
						weightJEA = weightJEA + (Integer.parseInt(values.get("aejeawgt").toString())); 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightJEA = weightJEA + 0;
						}

						if (values.get("omsoh") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("omsoh").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("omsoh").toString()));
							teusSOH = teusSOH + (Integer.parseInt(values.get("omsoh").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusSOH = teusSOH + 0;
						}

						if (values.get("omsohwgt") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("omsohwgt").toString());
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("omsohwgt").toString())); 
						weightSOH = weightSOH + (Integer.parseInt(values.get("omsohwgt").toString())); 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightSOH = weightSOH + 0;
						}

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(tuesTotal);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(wgtTotal);

						if (!values.get("teusalloc").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("teusalloc").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						if (!values.get("weightalloc").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("weightalloc").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}
					

					}
				}
				int count = 0;
				Row row0 = excelSheet.createRow((short) rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue("TOTAL");

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalTues);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalWgt);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusKHL);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightKHL);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusJEA);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightJEA);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusSOH);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightSOH);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusKHL + teusJEA + teusSOH);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightKHL + weightJEA + weightSOH);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

				int co = 6;
				rowNumberCount++;
				Row row1 = excelSheet.createRow((short) rowNumberCount++);
				Cell cell1 = row1.createCell(co++);
				cell1.setCellStyle(subHeaderStyle);
				cell1.setCellValue("Light By");
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount-1, (short) rowNumberCount-1, 6, (short) 8));

				cell1 = row1.createCell(co + 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(((teusKHL + teusJEA + teusSOH) - TotalTues));

				cell1 = row1.createCell(co + 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue((weightKHL + weightJEA + weightSOH) - TotalWgt);
				
				}

			} else if (sheetname.equals("WestBound")) {

				
				List<Map<String, Object>> WestList = bWiseDao.getWestList(bean,sec);

				if(!WestList.isEmpty()) {
				
				String voyageWb = WestList.get(0).get("voyage").toString();
				
				// Sub-Header Insert
				setExcelSubHeader(excelSheet, rowNumberCount, subHeaderStyle, sheetname,voyageWb,sec,headerStyle);
				rowNumberCount = rowNumberCount + 3;
				
				double teusMUN = 0;
				double weightMUN = 0;
				double teusHAZ = 0;
				double weightHAZ = 0;
				double teusNSA = 0;
				double weightNSA = 0;

				for (Map<String, Object> values : WestList) {

					double tuesTotal = 0;
					double wgtTotal = 0;
					int count = 0;

					if (values.get("voyage").toString().equals(voyageWb)) {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("slotcode").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Integer.parseInt(values.get("teusalloc").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("teusalloc").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Integer.parseInt(values.get("weightalloc").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("weightalloc").toString()));

						if (values.get("inmun") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("inmun").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("inmun").toString()));
							teusMUN = teusMUN + (Integer.parseInt(values.get("inmun").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusMUN = teusMUN + 0;
						}

						if (values.get("inmunwgt") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("inmunwgt").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("inmunwgt").toString()));
						weightMUN = weightMUN + (Integer.parseInt(values.get("inmunwgt").toString())); 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightMUN = weightMUN + 0;
						}

						if (values.get("inhza") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("inhza").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("inhza").toString()));
							teusHAZ = teusHAZ + (Integer.parseInt(values.get("inhza").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusHAZ = teusHAZ + 0;
						}

						if (values.get("inhzawgt") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("inhzawgt").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("inhzawgt").toString()));
						weightHAZ = weightHAZ + (Integer.parseInt(values.get("inhzawgt").toString())); 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightHAZ = weightHAZ + 0;
						}

						if (values.get("innsa") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("innsa").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("innsa").toString()));
							teusNSA = teusNSA + (Integer.parseInt(values.get("innsa").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusNSA = teusNSA + 0;
						}

						if (values.get("innsawgt") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("innsawgt").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("innsawgt").toString())); 
						weightNSA = weightNSA + (Integer.parseInt(values.get("innsawgt").toString()));
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightNSA = weightNSA + 0;
						}

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(tuesTotal);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(wgtTotal);

						if (!values.get("teusalloc").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("teusalloc").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

						if (!values.get("weightalloc").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("weightalloc").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

					} else {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue("TOTAL");

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalTues);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalWgt);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusMUN);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightMUN);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusHAZ);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightHAZ);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusNSA);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightNSA);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusMUN + teusHAZ + teusNSA);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightMUN + weightHAZ + weightNSA);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Math.round(((teusMUN + teusHAZ + teusNSA) / TotalTues) * 100) + "%");

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Math.round(((weightMUN + weightHAZ + weightNSA) / TotalWgt) * 100) + "%");

						int co = 6;
						rowNumberCount++;
						Row row1 = excelSheet.createRow((short) rowNumberCount++);
						Cell cell1 = row1.createCell(co++);
						cell1.setCellStyle(subHeaderStyle);
						cell1.setCellValue("Light By");
						excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount-1, (short) rowNumberCount-1, 6, (short) 8));

						cell1 = row1.createCell(co + 2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(((teusMUN + teusHAZ + teusNSA) - TotalTues));

						cell1 = row1.createCell(co + 3);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((weightMUN + weightHAZ + weightNSA) - TotalWgt);

						rowNumberCount = rowNumberCount + 2;

						TotalTues = 0;
						TotalWgt = 0;
						tuesTotal = 0;
						wgtTotal = 0;
						teusMUN = 0;
						weightMUN = 0;
						teusHAZ = 0;
						weightHAZ = 0;
						teusNSA = 0;
						weightNSA = 0;

						voyageWb = values.get("voyage").toString();
						// Sub-Header Insert
						setExcelSubHeader(excelSheet, rowNumberCount, subHeaderStyle, sheetname, voyageWb,sec,headerStyle);

						count = 0;
						rowNumberCount = rowNumberCount + 3;
						Row row2 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("slotcode").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(Integer.parseInt(values.get("teusalloc").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("teusalloc").toString()));

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(Integer.parseInt(values.get("weightalloc").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("weightalloc").toString()));

						if (values.get("inmun") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("inmun").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("inmun").toString()));
							teusMUN = teusMUN + (Integer.parseInt(values.get("inmun").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusMUN = teusMUN + 0;
						}

						if (values.get("inmunwgt") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("inmunwgt").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("inmunwgt").toString()));
						weightMUN = weightMUN + (Integer.parseInt(values.get("inmunwgt").toString())); 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightMUN = weightMUN + 0;
						}

						if (values.get("inhza") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("inhza").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("inhza").toString()));
							teusHAZ = teusHAZ + (Integer.parseInt(values.get("inhza").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusHAZ = teusHAZ + 0;
						}

						if (values.get("inhzawgt") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("inhzawgt").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("inhzawgt").toString()));
						weightHAZ = weightHAZ + (Integer.parseInt(values.get("inhzawgt").toString())); 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightHAZ = weightHAZ + 0;
						}

						if (values.get("innsa") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("innsa").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("innsa").toString()));
							teusNSA = teusNSA + (Integer.parseInt(values.get("innsa").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusNSA = teusNSA + 0;
						}

						if (values.get("innsawgt") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("innsawgt").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("innsawgt").toString())); 
						weightNSA = weightNSA + (Integer.parseInt(values.get("innsawgt").toString()));
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightNSA = weightNSA + 0;
						}

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(tuesTotal);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(wgtTotal);

						if (!values.get("teusalloc").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("teusalloc").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						if (!values.get("weightalloc").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("weightalloc").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

					}
				}
				int count = 0;
				Row row0 = excelSheet.createRow((short) rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue("TOTAL");

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalTues);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalWgt);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusMUN);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightMUN);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusHAZ);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightHAZ);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusNSA);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightNSA);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusMUN + teusHAZ + teusNSA);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightMUN + weightHAZ + weightNSA);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(Math.round(((teusMUN + teusHAZ + teusNSA) / TotalTues) * 100) + "%");

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(Math.round(((weightMUN + weightHAZ + weightNSA) / TotalWgt) * 100) + "%");

				int co = 6;
				rowNumberCount++;
				Row row1 = excelSheet.createRow((short) rowNumberCount++);
				Cell cell1 = row1.createCell(co++);
				cell1.setCellStyle(subHeaderStyle);
				cell1.setCellValue("Light By");
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount-1, (short) rowNumberCount-1, 6, (short) 8));

				cell1 = row1.createCell(co + 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(((teusMUN + teusHAZ + teusNSA) - TotalTues));

				cell1 = row1.createCell(co + 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue((weightMUN + weightHAZ + weightNSA) - TotalWgt);
				
				}

			} else if (sheetname.equals("EastBoundAverage")) {			
				
				List<Map<String, Object>> EastAVG =  bWiseDao.getEastAvgList(bean,sec);

				if(!EastAVG.isEmpty()) {
				String monthEb = EastAVG.get(0).get("compmonth").toString();
				String service = EastAVG.get(0).get("sector").toString();
				// Sub-Header Insert
				setExcelSubHeaderAVG(excelSheet, rowNumberCount, subHeaderStyle, sheetname, monthEb,service,headerStyle);
				rowNumberCount = rowNumberCount + 3;
				
				for (Map<String, Object> values : EastAVG) {

					double tuesTotal = 0;
					double wgtTotal = 0;
					int count = 0;
					
					if(values.get("sector").toString().equals(service)) {

					if (values.get("compmonth").toString().equals(monthEb)) {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(values.get("compweek").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("voyage").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Integer.parseInt(values.get("totalTues").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("totalTues").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Integer.parseInt(values.get("totalWeight").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("totalWeight").toString()));

						if (values.get("teusKHL") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("teusKHL").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusKHL").toString()));
							teusKHL = teusKHL + (Integer.parseInt(values.get("teusKHL").toString()));
							khlT = khlT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusKHL = teusKHL + 0;
							khlT = khlT + 0;
						}

						if (values.get("wgtKHL") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("wgtKHL").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtKHL").toString())); 
						weightKHL = weightKHL + (Integer.parseInt(values.get("wgtKHL").toString())); 
						khlWT = khlWT + 1; 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightKHL = weightKHL + 0;
							khlWT = khlWT + 0;
						}

						if (values.get("teusJEA") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("teusJEA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusJEA").toString()));
							teusJEA = teusJEA + (Integer.parseInt(values.get("teusJEA").toString()));
							jeaT = jeaT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusJEA = teusJEA + 0;
							jeaT = jeaT + 0;
						}

						if (values.get("wgtJEA") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("wgtJEA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtJEA").toString())); 
						weightJEA = weightJEA + (Integer.parseInt(values.get("wgtJEA").toString())); 
						jeaWT = jeaWT + 1; 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightJEA = weightJEA + 0;
							jeaWT = jeaWT + 0;
						}

						if (values.get("teusSOH") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("teusSOH").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusSOH").toString()));
							teusSOH = teusSOH + (Integer.parseInt(values.get("teusSOH").toString()));
							sohT = sohT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusSOH = teusSOH + 0;
							sohT = sohT + 0;
						}

						if (values.get("wgtSOH") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("wgtSOH").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtSOH").toString())); 
						weightSOH = weightSOH + (Integer.parseInt(values.get("wgtSOH").toString())); 
						sohWT = sohWT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightSOH = weightSOH + 0;
							sohWT = sohWT + 0;
						}

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(tuesTotal);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(wgtTotal);

						if (!values.get("totalTues").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("totalTues").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

						if (!values.get("totalWeight").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("totalWeight").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

						n = n + 1;

					} else {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count);
						cell.setCellStyle(my_style4);
						cell.setCellValue("");

						cell = row0.createCell(count + 1);
						cell.setCellStyle(my_style4);
						cell.setCellValue("TOTAL");

						cell = row0.createCell(count + 2);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalTues);

						cell = row0.createCell(count + 3);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalWgt);

						cell = row0.createCell(count + 4);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusKHL);

						cell = row0.createCell(count + 5);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightKHL);

						cell = row0.createCell(count + 6);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusJEA);

						cell = row0.createCell(count + 7);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightJEA);

						cell = row0.createCell(count + 8);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusSOH);

						cell = row0.createCell(count + 9);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightSOH);

						cell = row0.createCell(count + 10);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusKHL + teusJEA + teusSOH);

						cell = row0.createCell(count + 11);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightKHL + weightJEA + weightSOH);

						cell = row0.createCell(count + 12);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

						cell = row0.createCell(count + 13);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

						int co = 0;
						Row row1 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell1 = row1.createCell(co);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("");

						cell1 = row1.createCell(co + 1);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("AVERAGE");

						if(TotalTues != 0) {
						cell1 = row1.createCell(co + 2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(TotalTues / n);
						}else {
							cell1 = row1.createCell(co + 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(TotalWgt != 0) {
						cell1 = row1.createCell(co + 3);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(TotalWgt / n);
						}else {
							cell1 = row1.createCell(co + 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(teusKHL != 0) {
						cell1 = row1.createCell(co + 4);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusKHL / khlT);
						}else {
							cell1 = row1.createCell(co + 4);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(weightKHL != 0) {
						cell1 = row1.createCell(co + 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightKHL / khlWT);
						}else {
							cell1 = row1.createCell(co + 5);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(teusJEA != 0) {
						cell1 = row1.createCell(co + 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusJEA / jeaT);
						}else {
							cell1 = row1.createCell(co + 6);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(weightJEA != 0) {
						cell1 = row1.createCell(co + 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightJEA / jeaWT);
						}else {
							cell1 = row1.createCell(co + 7);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(teusSOH != 0) {
						cell1 = row1.createCell(co + 8);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusSOH / sohT);
						}else {
							cell1 = row1.createCell(co + 8);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if(weightSOH != 0) {
						cell1 = row1.createCell(co + 9);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightSOH / sohWT);
						}else {
							cell1 = row1.createCell(co + 9);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

//						if(teusKHL != 0 && teusJEA != 0 && teusSOH != 0) {
						cell1 = row1.createCell(co + 10);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((teusKHL + teusJEA + teusSOH) / n);
//						}else {
//							cell1 = row1.createCell(co + 10);
//							cell1.setCellStyle(my_style4);
//							cell1.setCellValue(0);
//						}

//						if(weightKHL != 0 && weightJEA != 0 && weightSOH != 0) {
						cell1 = row1.createCell(co + 11);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((weightKHL + weightJEA + weightSOH) / n);
//						}else {
//							cell1 = row1.createCell(co + 11);
//							cell1.setCellStyle(my_style4);
//							cell1.setCellValue(0);
//						}

						cell1 = row1.createCell(co + 12);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

						cell1 = row1.createCell(co + 13);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

						rowNumberCount = rowNumberCount + 3;

						TotalTues = 0;
						TotalWgt = 0;
						tuesTotal = 0;
						wgtTotal = 0;
						teusKHL = 0;
						weightKHL = 0;
						teusJEA = 0;
						weightJEA = 0;
						teusSOH = 0;
						weightSOH = 0;

						// For Average Count
						n = 0;
						khlT = 0;
						jeaT = 0;
						sohT = 0;
						khlWT = 0;
						jeaWT = 0;
						sohWT = 0;
						munT = 0;
						hazT = 0;
						nsaT = 0;
						munWT = 0;
						hazWT = 0;
						nsaWT = 0;

						monthEb = values.get("compmonth").toString();
						// Sub-Header Insert
						setExcelSubHeaderAVG(excelSheet, rowNumberCount, subHeaderStyle, sheetname, monthEb,service,headerStyle);

						count = 0;
						rowNumberCount = rowNumberCount + 3;
						Row row2 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(values.get("compweek").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("voyage").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Integer.parseInt(values.get("totalTues").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("totalTues").toString()));

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Integer.parseInt(values.get("totalWeight").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("totalWeight").toString()));

						if (values.get("teusKHL") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusKHL").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusKHL").toString()));
							teusKHL = teusKHL + (Integer.parseInt(values.get("teusKHL").toString()));
							khlT = khlT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusKHL = teusKHL + 0;
							khlT = khlT + 0;
						}

						if (values.get("wgtKHL") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtKHL").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtKHL").toString())); 
						weightKHL = weightKHL + (Integer.parseInt(values.get("wgtKHL").toString())); 
						khlWT = khlWT + 1; 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightKHL = weightKHL + 0;
							khlWT = khlWT + 0;
						}

						if (values.get("teusJEA") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusJEA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusJEA").toString()));
							teusJEA = teusJEA + (Integer.parseInt(values.get("teusJEA").toString()));
							jeaT = jeaT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusJEA = teusJEA + 0;
							jeaT = jeaT + 0;
						}

						if (values.get("wgtJEA") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtJEA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtJEA").toString())); 
						weightJEA = weightJEA + (Integer.parseInt(values.get("wgtJEA").toString())); 
						jeaWT = jeaWT + 1; 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightJEA = weightJEA + 0;
							jeaWT = jeaWT + 0;
						}

						if (values.get("teusSOH") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusSOH").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusSOH").toString()));
							teusSOH = teusSOH + (Integer.parseInt(values.get("teusSOH").toString()));
							sohT = sohT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusSOH = teusSOH + 0;
							sohT = sohT + 0;
						}

						if (values.get("wgtSOH") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtSOH").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtSOH").toString())); 
						weightSOH = weightSOH + (Integer.parseInt(values.get("wgtSOH").toString())); 
						sohWT = sohWT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightSOH = weightSOH + 0;
							sohWT = sohWT + 0;
						}

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(tuesTotal);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(wgtTotal);

						if (!values.get("totalTues").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("totalTues").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						if (!values.get("totalWeight").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("totalWeight").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						n = n + 1;
						
					}
					
				}else {
					
					Row row0 = excelSheet.createRow((short) rowNumberCount++);

					Cell cell = row0.createCell(count);
					cell.setCellStyle(my_style4);
					cell.setCellValue("");

					cell = row0.createCell(count + 1);
					cell.setCellStyle(my_style4);
					cell.setCellValue("TOTAL");

					cell = row0.createCell(count + 2);
					cell.setCellStyle(my_style4);
					cell.setCellValue(TotalTues);

					cell = row0.createCell(count + 3);
					cell.setCellStyle(my_style4);
					cell.setCellValue(TotalWgt);

					cell = row0.createCell(count + 4);
					cell.setCellStyle(my_style4);
					cell.setCellValue(teusKHL);

					cell = row0.createCell(count + 5);
					cell.setCellStyle(my_style4);
					cell.setCellValue(weightKHL);

					cell = row0.createCell(count + 6);
					cell.setCellStyle(my_style4);
					cell.setCellValue(teusJEA);

					cell = row0.createCell(count + 7);
					cell.setCellStyle(my_style4);
					cell.setCellValue(weightJEA);

					cell = row0.createCell(count + 8);
					cell.setCellStyle(my_style4);
					cell.setCellValue(teusSOH);

					cell = row0.createCell(count + 9);
					cell.setCellStyle(my_style4);
					cell.setCellValue(weightSOH);

					cell = row0.createCell(count + 10);
					cell.setCellStyle(my_style4);
					cell.setCellValue(teusKHL + teusJEA + teusSOH);

					cell = row0.createCell(count + 11);
					cell.setCellStyle(my_style4);
					cell.setCellValue(weightKHL + weightJEA + weightSOH);

					cell = row0.createCell(count + 12);
					cell.setCellStyle(my_style4);
					cell.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

					cell = row0.createCell(count + 13);
					cell.setCellStyle(my_style4);
					cell.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

					int co = 0;
					Row row1 = excelSheet.createRow((short) rowNumberCount++);

					Cell cell1 = row1.createCell(co);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("");

					cell1 = row1.createCell(co + 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("AVERAGE");

					if(TotalTues != 0) {
					cell1 = row1.createCell(co + 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(TotalTues / n);
					}else {
						cell1 = row1.createCell(co + 2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(TotalWgt != 0) {
					cell1 = row1.createCell(co + 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(TotalWgt / n);
					}else {
						cell1 = row1.createCell(co + 3);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(teusKHL != 0) {
					cell1 = row1.createCell(co + 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(teusKHL / khlT);
					}else {
						cell1 = row1.createCell(co + 4);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(weightKHL != 0) {
					cell1 = row1.createCell(co + 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(weightKHL / khlWT);
					}else {
						cell1 = row1.createCell(co + 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(teusJEA != 0) {
					cell1 = row1.createCell(co + 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(teusJEA / jeaT);
					}else {
						cell1 = row1.createCell(co + 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(weightJEA != 0) {
					cell1 = row1.createCell(co + 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(weightJEA / jeaWT);
					}else {
						cell1 = row1.createCell(co + 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(teusSOH != 0) {
					cell1 = row1.createCell(co + 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(teusSOH / sohT);
					}else {
						cell1 = row1.createCell(co + 8);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

					if(weightSOH != 0) {
					cell1 = row1.createCell(co + 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(weightSOH / sohWT);
					}else {
						cell1 = row1.createCell(co + 9);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(0);
					}

//					if(teusKHL != 0 && teusJEA != 0 && teusSOH != 0) {
					cell1 = row1.createCell(co + 10);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue((teusKHL + teusJEA + teusSOH) / n);
//					}else {
//						cell1 = row1.createCell(co + 10);
//						cell1.setCellStyle(my_style4);
//						cell1.setCellValue(0);
//					}

//					if(weightKHL != 0 && weightJEA != 0 && weightSOH != 0) {
					cell1 = row1.createCell(co + 11);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue((weightKHL + weightJEA + weightSOH) / n);
//					}else {
//						cell1 = row1.createCell(co + 11);
//						cell1.setCellStyle(my_style4);
//						cell1.setCellValue(0);
//					}

					cell1 = row1.createCell(co + 12);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

					cell1 = row1.createCell(co + 13);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

					rowNumberCount = rowNumberCount + 3;

					TotalTues = 0;
					TotalWgt = 0;
					tuesTotal = 0;
					wgtTotal = 0;
					teusKHL = 0;
					weightKHL = 0;
					teusJEA = 0;
					weightJEA = 0;
					teusSOH = 0;
					weightSOH = 0;

					// For Average Count
					n = 0;
					khlT = 0;
					jeaT = 0;
					sohT = 0;
					khlWT = 0;
					jeaWT = 0;
					sohWT = 0;
					munT = 0;
					hazT = 0;
					nsaT = 0;
					munWT = 0;
					hazWT = 0;
					nsaWT = 0;

					monthEb = values.get("compmonth").toString();
					service =  values.get("sector").toString();
					
					// Sub-Header Insert
					setExcelSubHeaderAVG(excelSheet, rowNumberCount, subHeaderStyle, sheetname, monthEb,service,headerStyle);

					count = 0;
					rowNumberCount = rowNumberCount + 3;
					Row row2 = excelSheet.createRow((short) rowNumberCount++);

					Cell cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style4);
					cell2.setCellValue(values.get("compweek").toString());

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(values.get("voyage").toString());

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(Integer.parseInt(values.get("totalTues").toString()));
					TotalTues = TotalTues + (Integer.parseInt(values.get("totalTues").toString()));

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(Integer.parseInt(values.get("totalWeight").toString()));
					TotalWgt = TotalWgt + (Integer.parseInt(values.get("totalWeight").toString()));

					if (values.get("teusKHL") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("teusKHL").toString()));
						tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusKHL").toString()));
						teusKHL = teusKHL + (Integer.parseInt(values.get("teusKHL").toString()));
						khlT = khlT + 1;
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0);
						tuesTotal = tuesTotal + 0;
						teusKHL = teusKHL + 0;
						khlT = khlT + 0;
					}

					if (values.get("wgtKHL") != null) {
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue((values.get("wgtKHL").toString()));
					wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtKHL").toString())); 
					weightKHL = weightKHL + (Integer.parseInt(values.get("wgtKHL").toString())); 
					khlWT = khlWT + 1; 
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0);
						wgtTotal = wgtTotal + 0;
						weightKHL = weightKHL + 0;
						khlWT = khlWT + 0;
					}

					if (values.get("teusJEA") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("teusJEA").toString()));
						tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusJEA").toString()));
						teusJEA = teusJEA + (Integer.parseInt(values.get("teusJEA").toString()));
						jeaT = jeaT + 1;
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0);
						tuesTotal = tuesTotal + 0;
						teusJEA = teusJEA + 0;
						jeaT = jeaT + 0;
					}

					if (values.get("wgtJEA") != null) {
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue((values.get("wgtJEA").toString()));
					wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtJEA").toString())); 
					weightJEA = weightJEA + (Integer.parseInt(values.get("wgtJEA").toString())); 
					jeaWT = jeaWT + 1; 
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0);
						wgtTotal = wgtTotal + 0;
						weightJEA = weightJEA + 0;
						jeaWT = jeaWT + 0;
					}

					if (values.get("teusSOH") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("teusSOH").toString()));
						tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusSOH").toString()));
						teusSOH = teusSOH + (Integer.parseInt(values.get("teusSOH").toString()));
						sohT = sohT + 1;
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0);
						tuesTotal = tuesTotal + 0;
						teusSOH = teusSOH + 0;
						sohT = sohT + 0;
					}

					if (values.get("wgtSOH") != null) {
					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue((values.get("wgtSOH").toString()));
					wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtSOH").toString())); 
					weightSOH = weightSOH + (Integer.parseInt(values.get("wgtSOH").toString())); 
					sohWT = sohWT + 1;
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0);
						wgtTotal = wgtTotal + 0;
						weightSOH = weightSOH + 0;
						sohWT = sohWT + 0;
					}

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(tuesTotal);

					cell2 = row2.createCell(count++);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(wgtTotal);

					if (!values.get("totalTues").toString().equals("0")) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("totalTues").toString()))) * 100)) + "%");
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0 + "%");
					}

					if (!values.get("totalWeight").toString().equals("0")) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("totalWeight").toString()))) * 100)) + "%");
					} else {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(0 + "%");
					}

					n = n + 1;
					
				}
				}
				int count = 0;
				Row row0 = excelSheet.createRow((short) rowNumberCount++);

				Cell cell = row0.createCell(count);
				cell.setCellStyle(my_style4);
				cell.setCellValue("");

				cell = row0.createCell(count + 1);
				cell.setCellStyle(my_style4);
				cell.setCellValue("TOTAL");

				cell = row0.createCell(count + 2);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalTues);

				cell = row0.createCell(count + 3);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalWgt);

				cell = row0.createCell(count + 4);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusKHL);

				cell = row0.createCell(count + 5);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightKHL);

				cell = row0.createCell(count + 6);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusJEA);

				cell = row0.createCell(count + 7);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightJEA);

				cell = row0.createCell(count + 8);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusSOH);

				cell = row0.createCell(count + 9);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightSOH);

				cell = row0.createCell(count + 10);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusKHL + teusJEA + teusSOH);

				cell = row0.createCell(count + 11);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightKHL + weightJEA + weightSOH);

				cell = row0.createCell(count + 12);
				cell.setCellStyle(my_style4);
				cell.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

				cell = row0.createCell(count + 13);
				cell.setCellStyle(my_style4);
				cell.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");

				int co = 0;
				Row row1 = excelSheet.createRow((short) rowNumberCount++);
				Cell cell1 = row1.createCell(co);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue("");
				
				cell1 = row1.createCell(co + 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue("AVERAGE");

				if (TotalTues != 0) {
					cell1 = row1.createCell(co + 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(TotalTues / n);
				} else {
					cell1 = row1.createCell(co + 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (TotalWgt != 0) {
					cell1 = row1.createCell(co + 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(TotalWgt / n);
				} else {
					cell1 = row1.createCell(co + 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (teusKHL != 0) {
					cell1 = row1.createCell(co + 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(teusKHL / khlT);
				} else {
					cell1 = row1.createCell(co + 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (weightKHL != 0) {
					cell1 = row1.createCell(co + 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(weightKHL / khlWT);
				} else {
					cell1 = row1.createCell(co + 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (teusJEA != 0) {
					cell1 = row1.createCell(co + 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(teusJEA / jeaT);
				} else {
					cell1 = row1.createCell(co + 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (weightJEA != 0) {
					cell1 = row1.createCell(co + 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(weightJEA / jeaWT);
				} else {
					cell1 = row1.createCell(co + 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (teusSOH != 0) {
					cell1 = row1.createCell(co + 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(teusSOH / sohT);
				} else {
					cell1 = row1.createCell(co + 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (weightSOH != 0) {
					cell1 = row1.createCell(co + 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(weightSOH / sohWT);
				} else {
					cell1 = row1.createCell(co + 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

//				if (teusKHL != 0 && teusJEA != 0 && teusSOH != 0) {
					cell1 = row1.createCell(co + 10);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue((teusKHL + teusJEA + teusSOH) / n);
//				} else {
//					cell1 = row1.createCell(co + 10);
//					cell1.setCellStyle(my_style4);
//					cell1.setCellValue(0);
//				}
//
//				if (weightKHL != 0 && weightJEA != 0 && weightSOH != 0) {
					cell1 = row1.createCell(co + 11);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue((weightKHL + weightJEA + weightSOH) / n);
//				} else {
//					cell1 = row1.createCell(co + 11);
//					cell1.setCellStyle(my_style4);
//					cell1.setCellValue(0);
//				}

				cell1 = row1.createCell(co + 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(Math.round(((teusKHL + teusJEA + teusSOH) / TotalTues) * 100) + "%");

				cell1 = row1.createCell(co + 13);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(Math.round(((weightKHL + weightJEA + weightSOH) / TotalWgt) * 100) + "%");
				
				
				}
				

			} else if (sheetname.equals("WestBoundAverage")) {
				
				List<Map<String, Object>> WestAVG = bWiseDao.getWestAvgList(bean,sec);

				double teusMUN = 0;
				double weightMUN = 0;
				double teusHAZ = 0;
				double weightHAZ = 0;
				double teusNSA = 0;
				double weightNSA = 0;
				
				if(!WestAVG.isEmpty()) {
				String monthWb = WestAVG.get(0).get("compmonth").toString();
				String service = WestAVG.get(0).get("sector").toString();
				
				setExcelSubHeaderAVG(excelSheet, rowNumberCount, subHeaderStyle, sheetname, monthWb,service,headerStyle);
				rowNumberCount = rowNumberCount + 3;
				
				for (Map<String, Object> values : WestAVG) {

					double tuesTotal = 0;
					double wgtTotal = 0;
					int count = 0;

					if(values.get("sector").toString().equals(service)) {
						
					if (values.get("compmonth").toString().equals(monthWb)) {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style4);
						cell.setCellValue(values.get("compweek").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(values.get("voyage").toString());

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Integer.parseInt(values.get("totalTues").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("totalTues").toString()));

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(Integer.parseInt(values.get("totalWeight").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("totalWeight").toString()));

						if (values.get("teusHZA") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("teusHZA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusHZA").toString()));
							teusHAZ = teusHAZ + (Integer.parseInt(values.get("teusHZA").toString()));
							hazT = hazT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusHAZ = teusHAZ + 0;
							hazT = hazT + 0;
						}

						if (values.get("wgtHZA") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("wgtHZA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtHZA").toString())); 
						weightHAZ = weightHAZ + (Integer.parseInt(values.get("wgtHZA").toString())); 
						hazWT = hazWT + 1; 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightHAZ = weightHAZ + 0;
							hazWT = hazWT + 0;
						}

						if (values.get("teusMUN") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("teusMUN").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusMUN").toString()));
							teusMUN = teusMUN + (Integer.parseInt(values.get("teusMUN").toString()));
							munT = munT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusMUN = teusMUN + 0;
							munT = munT + 0;
						}

						if (values.get("wgtMUN") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("wgtMUN").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtMUN").toString())); 
						weightMUN = weightMUN + (Integer.parseInt(values.get("wgtMUN").toString())); 
						munWT = munWT + 1; 
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightMUN = weightMUN + 0;
							munWT = munWT + 0;
						}

						if (values.get("teusNSA") != null) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue((values.get("teusNSA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusNSA").toString()));
							teusNSA = teusNSA + (Integer.parseInt(values.get("teusNSA").toString()));
							nsaT = nsaT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusNSA = teusNSA + 0;
							nsaT = nsaT + 0;
						}

						if (values.get("wgtNSA") != null) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((values.get("wgtNSA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtNSA").toString())); 
						weightNSA = weightNSA + (Integer.parseInt(values.get("wgtNSA").toString())); 
						nsaWT = nsaWT + 1;
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightNSA = weightNSA + 0;
							nsaWT = nsaWT + 0;
						}

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(tuesTotal);

						cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(wgtTotal);

						if (!values.get("totalTues").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("totalTues").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

						if (!values.get("totalWeight").toString().equals("0")) {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("totalWeight").toString()))) * 100)) + "%");
						} else {
							cell = row0.createCell(count++);
							cell.setCellStyle(my_style2);
							cell.setCellValue(0 + "%");
						}

						m = m + 1;

					} else {

						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count);
						cell.setCellStyle(my_style4);
						cell.setCellValue("");

						cell = row0.createCell(count + 1);
						cell.setCellStyle(my_style4);
						cell.setCellValue("TOTAL");

						cell = row0.createCell(count + 2);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalTues);

						cell = row0.createCell(count + 3);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalWgt);

						cell = row0.createCell(count + 4);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusHAZ);

						cell = row0.createCell(count + 5);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightHAZ);

						cell = row0.createCell(count + 6);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusMUN);

						cell = row0.createCell(count + 7);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightMUN);

						cell = row0.createCell(count + 8);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusNSA);

						cell = row0.createCell(count + 9);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightNSA);

						cell = row0.createCell(count + 10);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusHAZ + teusMUN + teusNSA);

						cell = row0.createCell(count + 11);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightHAZ + weightMUN + weightNSA);

						cell = row0.createCell(count + 12);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Math.round(((teusHAZ + teusMUN + teusNSA) / TotalTues) * 100) + "%");

						cell = row0.createCell(count + 13);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Math.round(((weightHAZ + weightMUN + weightNSA) / TotalWgt) * 100) + "%");

						int co = 0;
						Row row1 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell1 = row1.createCell(co);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("");

						cell1 = row1.createCell(co + 1);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("AVERAGE");

						if (TotalTues != 0) {
							cell1 = row1.createCell(co + 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(TotalTues / m);
						} else {
							cell1 = row1.createCell(co + 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (TotalWgt != 0) {
							cell1 = row1.createCell(co + 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(TotalWgt / m);
						} else {
							cell1 = row1.createCell(co + 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (teusHAZ != 0) {
						cell1 = row1.createCell(co + 4);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusHAZ / hazT);
						} else {
							cell1 = row1.createCell(co + 4);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (weightHAZ != 0) {
						cell1 = row1.createCell(co + 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightHAZ / hazWT);
						} else {
							cell1 = row1.createCell(co + 5);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (teusMUN != 0) {
						cell1 = row1.createCell(co + 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusMUN / munT);
						} else {
							cell1 = row1.createCell(co + 6);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (weightMUN != 0) {
						cell1 = row1.createCell(co + 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightMUN / munWT);
						} else {
							cell1 = row1.createCell(co + 7);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (teusNSA != 0) {
						cell1 = row1.createCell(co + 8);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusNSA / nsaT);
						} else {
							cell1 = row1.createCell(co + 8);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (weightNSA != 0) {
						cell1 = row1.createCell(co + 9);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightNSA / nsaWT);
						} else {
							cell1 = row1.createCell(co + 9);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						//if (teusHAZ != 0 && teusMUN != 0 && teusNSA != 0) {
						cell1 = row1.createCell(co + 10);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((teusHAZ + teusMUN + teusNSA) / m);
//						} else {
//							cell1 = row1.createCell(co + 10);
//							cell1.setCellStyle(my_style4);
//							cell1.setCellValue(0);
//						}
//
//						if (weightHAZ != 0 && weightMUN != 0 && weightNSA != 0) {
						cell1 = row1.createCell(co + 11);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((weightHAZ + weightMUN + weightNSA) / m);
//						} else {
//							cell1 = row1.createCell(co + 11);
//							cell1.setCellStyle(my_style4);
//							cell1.setCellValue(0);
//						}

						cell1 = row1.createCell(co + 12);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(Math.round(((teusHAZ + teusMUN + teusNSA) / TotalTues) * 100) + "%");

						cell1 = row1.createCell(co + 13);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(Math.round(((weightHAZ + weightMUN + weightNSA) / TotalWgt) * 100) + "%");

						rowNumberCount = rowNumberCount + 3;

						TotalTues = 0;
						TotalWgt = 0;
						tuesTotal = 0;
						wgtTotal = 0;
						teusMUN = 0;
						 weightMUN = 0;
						 teusHAZ = 0;
						 weightHAZ = 0;
						 teusNSA = 0;
						 weightNSA = 0;

						// For Average Count
						m = 0;
						munT = 0;
						hazT = 0;
						nsaT = 0;
						munWT = 0;
						hazWT = 0;
						nsaWT = 0;
						
						monthWb = values.get("compmonth").toString();
						// Sub-Header Insert
						setExcelSubHeaderAVG(excelSheet, rowNumberCount, subHeaderStyle, sheetname, monthWb,service,headerStyle);

						count = 0;
						rowNumberCount = rowNumberCount + 3;
						Row row2 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(values.get("compweek").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("voyage").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Integer.parseInt(values.get("totalTues").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("totalTues").toString()));

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Integer.parseInt(values.get("totalWeight").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("totalWeight").toString()));

						if (values.get("teusHZA") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusHZA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusHZA").toString()));
							teusHAZ = teusHAZ + (Integer.parseInt(values.get("teusHZA").toString()));
							hazT = hazT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusHAZ = teusHAZ + 0;
							hazT = hazT + 0;
						}

						if (values.get("wgtHZA") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtHZA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtHZA").toString())); 
						weightHAZ = weightHAZ + (Integer.parseInt(values.get("wgtHZA").toString())); 
						hazWT = hazWT + 1; 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightHAZ = weightHAZ + 0;
							hazWT = hazWT + 0;
						}

						if (values.get("teusMUN") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusMUN").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusMUN").toString()));
							teusMUN = teusMUN + (Integer.parseInt(values.get("teusMUN").toString()));
							munT = munT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusMUN = teusMUN + 0;
							munT = munT + 0;
						}

						if (values.get("wgtMUN") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtMUN").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtMUN").toString())); 
						weightMUN = weightMUN + (Integer.parseInt(values.get("wgtMUN").toString())); 
						munWT = munWT + 1; 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightMUN = weightMUN + 0;
							munWT = munWT + 0;
						}

						if (values.get("teusNSA") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusNSA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusNSA").toString()));
							teusNSA = teusNSA + (Integer.parseInt(values.get("teusNSA").toString()));
							nsaT = nsaT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusNSA = teusNSA + 0;
							nsaT = nsaT + 0;
						}

						if (values.get("wgtNSA") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtNSA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtNSA").toString())); 
						weightNSA = weightNSA + (Integer.parseInt(values.get("wgtNSA").toString())); 
						nsaWT = nsaWT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightNSA = weightNSA + 0;
							nsaWT = nsaWT + 0;
						}

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(tuesTotal);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(wgtTotal);

						if (!values.get("totalTues").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("totalTues").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						if (!values.get("totalWeight").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("totalWeight").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						m = m + 1;						

					}
					}else {
						
						Row row0 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell = row0.createCell(count);
						cell.setCellStyle(my_style4);
						cell.setCellValue("");

						cell = row0.createCell(count + 1);
						cell.setCellStyle(my_style4);
						cell.setCellValue("TOTAL");

						cell = row0.createCell(count + 2);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalTues);

						cell = row0.createCell(count + 3);
						cell.setCellStyle(my_style4);
						cell.setCellValue(TotalWgt);

						cell = row0.createCell(count + 4);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusHAZ);

						cell = row0.createCell(count + 5);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightHAZ);

						cell = row0.createCell(count + 6);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusMUN);

						cell = row0.createCell(count + 7);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightMUN);

						cell = row0.createCell(count + 8);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusNSA);

						cell = row0.createCell(count + 9);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightNSA);

						cell = row0.createCell(count + 10);
						cell.setCellStyle(my_style4);
						cell.setCellValue(teusHAZ + teusMUN + teusNSA);

						cell = row0.createCell(count + 11);
						cell.setCellStyle(my_style4);
						cell.setCellValue(weightHAZ + weightMUN + weightNSA);

						cell = row0.createCell(count + 12);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Math.round(((teusHAZ + teusMUN + teusNSA) / TotalTues) * 100) + "%");

						cell = row0.createCell(count + 13);
						cell.setCellStyle(my_style4);
						cell.setCellValue(Math.round(((weightHAZ + weightMUN + weightNSA) / TotalWgt) * 100) + "%");

						int co = 0;
						Row row1 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell1 = row1.createCell(co);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("");

						cell1 = row1.createCell(co + 1);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("AVERAGE");

						if (TotalTues != 0) {
							cell1 = row1.createCell(co + 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(TotalTues / m);
						} else {
							cell1 = row1.createCell(co + 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (TotalWgt != 0) {
							cell1 = row1.createCell(co + 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(TotalWgt / m);
						} else {
							cell1 = row1.createCell(co + 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (teusHAZ != 0) {
						cell1 = row1.createCell(co + 4);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusHAZ / hazT);
						} else {
							cell1 = row1.createCell(co + 4);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (weightHAZ != 0) {
						cell1 = row1.createCell(co + 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightHAZ / hazWT);
						} else {
							cell1 = row1.createCell(co + 5);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (teusMUN != 0) {
						cell1 = row1.createCell(co + 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusMUN / munT);
						} else {
							cell1 = row1.createCell(co + 6);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (weightMUN != 0) {
						cell1 = row1.createCell(co + 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightMUN / munWT);
						} else {
							cell1 = row1.createCell(co + 7);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (teusNSA != 0) {
						cell1 = row1.createCell(co + 8);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(teusNSA / nsaT);
						} else {
							cell1 = row1.createCell(co + 8);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

						if (weightNSA != 0) {
						cell1 = row1.createCell(co + 9);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(weightNSA / nsaWT);
						} else {
							cell1 = row1.createCell(co + 9);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(0);
						}

//						if (teusHAZ != 0 && teusMUN != 0 && teusNSA != 0) {
						cell1 = row1.createCell(co + 10);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((teusHAZ + teusMUN + teusNSA) / m);
//						} else {
//							cell1 = row1.createCell(co + 10);
//							cell1.setCellStyle(my_style4);
//							cell1.setCellValue(0);
//						}
//
//						if (weightHAZ != 0 && weightMUN != 0 && weightNSA != 0) {
						cell1 = row1.createCell(co + 11);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue((weightHAZ + weightMUN + weightNSA) / m);
//						} else {
//							cell1 = row1.createCell(co + 11);
//							cell1.setCellStyle(my_style4);
//							cell1.setCellValue(0);
//						}

						cell1 = row1.createCell(co + 12);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(Math.round(((teusHAZ + teusMUN + teusNSA) / TotalTues) * 100) + "%");

						cell1 = row1.createCell(co + 13);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(Math.round(((weightHAZ + weightMUN + weightNSA) / TotalWgt) * 100) + "%");

						rowNumberCount = rowNumberCount + 3;

						TotalTues = 0;
						TotalWgt = 0;
						tuesTotal = 0;
						wgtTotal = 0;
						teusMUN = 0;
						 weightMUN = 0;
						 teusHAZ = 0;
						 weightHAZ = 0;
						 teusNSA = 0;
						 weightNSA = 0;

						// For Average Count
						m = 0;
						munT = 0;
						hazT = 0;
						nsaT = 0;
						munWT = 0;
						hazWT = 0;
						nsaWT = 0;
						
						monthWb = values.get("compmonth").toString();
						service =  values.get("sector").toString();
						// Sub-Header Insert
						setExcelSubHeaderAVG(excelSheet, rowNumberCount, subHeaderStyle, sheetname, monthWb,service,headerStyle);

						count = 0;
						rowNumberCount = rowNumberCount + 3;
						Row row2 = excelSheet.createRow((short) rowNumberCount++);

						Cell cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style4);
						cell2.setCellValue(values.get("compweek").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(values.get("voyage").toString());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Integer.parseInt(values.get("totalTues").toString()));
						TotalTues = TotalTues + (Integer.parseInt(values.get("totalTues").toString()));

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(Integer.parseInt(values.get("totalWeight").toString()));
						TotalWgt = TotalWgt + (Integer.parseInt(values.get("totalWeight").toString()));

						if (values.get("teusHZA") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusHZA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusHZA").toString()));
							teusHAZ = teusHAZ + (Integer.parseInt(values.get("teusHZA").toString()));
							hazT = hazT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusHAZ = teusHAZ + 0;
							hazT = hazT + 0;
						}

						if (values.get("wgtHZA") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtHZA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtHZA").toString())); 
						weightHAZ = weightHAZ + (Integer.parseInt(values.get("wgtHZA").toString())); 
						hazWT = hazWT + 1; 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightHAZ = weightHAZ + 0;
							hazWT = hazWT + 0;
						}

						if (values.get("teusMUN") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusMUN").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusMUN").toString()));
							teusMUN = teusMUN + (Integer.parseInt(values.get("teusMUN").toString()));
							munT = munT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusMUN = teusMUN + 0;
							munT = munT + 0;
						}

						if (values.get("wgtMUN") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtMUN").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtMUN").toString())); 
						weightMUN = weightMUN + (Integer.parseInt(values.get("wgtMUN").toString())); 
						munWT = munWT + 1; 
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightMUN = weightMUN + 0;
							munWT = munWT + 0;
						}

						if (values.get("teusNSA") != null) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue((values.get("teusNSA").toString()));
							tuesTotal = tuesTotal + (Integer.parseInt(values.get("teusNSA").toString()));
							teusNSA = teusNSA + (Integer.parseInt(values.get("teusNSA").toString()));
							nsaT = nsaT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							tuesTotal = tuesTotal + 0;
							teusNSA = teusNSA + 0;
							nsaT = nsaT + 0;
						}

						if (values.get("wgtNSA") != null) {
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue((values.get("wgtNSA").toString()));
						wgtTotal = wgtTotal + (Integer.parseInt(values.get("wgtNSA").toString())); 
						weightNSA = weightNSA + (Integer.parseInt(values.get("wgtNSA").toString())); 
						nsaWT = nsaWT + 1;
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0);
							wgtTotal = wgtTotal + 0;
							weightNSA = weightNSA + 0;
							nsaWT = nsaWT + 0;
						}

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(tuesTotal);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(my_style2);
						cell2.setCellValue(wgtTotal);

						if (!values.get("totalTues").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((tuesTotal / (Integer.parseInt(values.get("totalTues").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						if (!values.get("totalWeight").toString().equals("0")) {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(Math.round(((wgtTotal / (Integer.parseInt(values.get("totalWeight").toString()))) * 100)) + "%");
						} else {
							cell2 = row2.createCell(count++);
							cell2.setCellStyle(my_style2);
							cell2.setCellValue(0 + "%");
						}

						m = m + 1;		
						
					}
				}
				int count = 0;
				Row row0 = excelSheet.createRow((short) rowNumberCount++);

				Cell cell = row0.createCell(count);
				cell.setCellStyle(my_style4);
				cell.setCellValue("");

				cell = row0.createCell(count + 1);
				cell.setCellStyle(my_style4);
				cell.setCellValue("TOTAL");

				cell = row0.createCell(count + 2);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalTues);

				cell = row0.createCell(count + 3);
				cell.setCellStyle(my_style4);
				cell.setCellValue(TotalWgt);

				cell = row0.createCell(count + 4);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusHAZ);

				cell = row0.createCell(count + 5);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightHAZ);

				cell = row0.createCell(count + 6);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusMUN);

				cell = row0.createCell(count + 7);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightMUN);

				cell = row0.createCell(count + 8);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusNSA);

				cell = row0.createCell(count + 9);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightNSA);

				cell = row0.createCell(count + 10);
				cell.setCellStyle(my_style4);
				cell.setCellValue(teusHAZ + teusMUN + teusNSA);

				cell = row0.createCell(count + 11);
				cell.setCellStyle(my_style4);
				cell.setCellValue(weightHAZ + weightMUN + weightNSA);

				cell = row0.createCell(count + 12);
				cell.setCellStyle(my_style4);
				cell.setCellValue(Math.round(((teusHAZ + teusMUN + teusNSA) / TotalTues) * 100) + "%");

				cell = row0.createCell(count + 13);
				cell.setCellStyle(my_style4);
				cell.setCellValue(Math.round(((weightHAZ + weightMUN + weightNSA) / TotalWgt) * 100) + "%");

				int co = 0;
				Row row1 = excelSheet.createRow((short) rowNumberCount++);

				Cell cell1 = row1.createCell(co);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue("");

				cell1 = row1.createCell(co + 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue("AVERAGE");

				if (TotalTues != 0) {
					cell1 = row1.createCell(co + 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(TotalTues / m);
				} else {
					cell1 = row1.createCell(co + 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (TotalWgt != 0) {
					cell1 = row1.createCell(co + 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(TotalWgt / m);
				} else {
					cell1 = row1.createCell(co + 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (teusHAZ != 0) {
				cell1 = row1.createCell(co + 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(teusHAZ / hazT);
				} else {
					cell1 = row1.createCell(co + 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (weightHAZ != 0) {
				cell1 = row1.createCell(co + 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(weightHAZ / hazWT);
				} else {
					cell1 = row1.createCell(co + 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (teusMUN != 0) {
				cell1 = row1.createCell(co + 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(teusMUN / munT);
				} else {
					cell1 = row1.createCell(co + 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (weightMUN != 0) {
				cell1 = row1.createCell(co + 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(weightMUN / munWT);
				} else {
					cell1 = row1.createCell(co + 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (teusNSA != 0) {
				cell1 = row1.createCell(co + 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(teusNSA / nsaT);
				} else {
					cell1 = row1.createCell(co + 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

				if (weightNSA != 0) {
				cell1 = row1.createCell(co + 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(weightNSA / nsaWT);
				} else {
					cell1 = row1.createCell(co + 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(0);
				}

//				if (teusHAZ != 0 && teusMUN != 0 && teusNSA != 0) {
				cell1 = row1.createCell(co + 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue((teusHAZ + teusMUN + teusNSA) / m);
//				} else {
//					cell1 = row1.createCell(co + 10);
//					cell1.setCellStyle(my_style4);
//					cell1.setCellValue(0);
//				}
//
//				if (weightHAZ != 0 && weightMUN != 0 && weightNSA != 0) {
				cell1 = row1.createCell(co + 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue((weightHAZ + weightMUN + weightNSA) / m);
//				} else {
//					cell1 = row1.createCell(co + 11);
//					cell1.setCellStyle(my_style4);
//					cell1.setCellValue(0);
//				}

				cell1 = row1.createCell(co + 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(Math.round(((teusHAZ + teusMUN + teusNSA) / TotalTues) * 100) + "%");

				cell1 = row1.createCell(co + 13);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(Math.round(((weightHAZ + weightMUN + weightNSA) / TotalWgt) * 100) + "%");
				
				}
			
			}
			rowNumberCount = rowNumberCount + 3;
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeaderAVG(XSSFSheet excelSheet, int rowNumberCount, XSSFCellStyle subHeaderStyle, String sheetname, String monthWb, String service,
			XSSFCellStyle headerStyle) {
		// TODO Auto-generated method stub
		
		int rowNumber = 0;			
		Row row0 = excelSheet.createRow((short) rowNumberCount);
		row0.setHeight((short) 400);
		subHeaderStyle.setWrapText(true);
		
		if (sheetname.equals("EastBoundAverage") || sheetname.equals("WestBoundAverage")) {

			if (sheetname.equals("EastBoundAverage")) {
				Cell cell = row0.createCell((short) rowNumber);
				cell.setCellStyle(headerStyle);
				cell.setCellValue(service + " - E/B  FINAL UTILIZATION  MONTH OF " + monthWb);
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, 0, (short) 13));
			} else {
				Cell cell = row0.createCell((short) rowNumber);
				cell.setCellStyle(headerStyle);
				cell.setCellValue(service + " - W/B  FINAL UTILIZATION  MONTH OF " + monthWb);
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, 0, (short) 13));
			}

			rowNumberCount = rowNumberCount + 1;

			Row row1 = excelSheet.createRow((short) rowNumberCount);
			row1.setHeight((short) 400);
			subHeaderStyle.setWrapText(true);

			Cell cell1 = row1.createCell((short) rowNumber);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Week");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount + 1, 0, (short) 0));

			cell1 = row1.createCell((short) rowNumber + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Voyage");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount + 1, 1, (short) 1));

			Cell cell2 = row1.createCell((short) rowNumber + 2);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("VSL ALLOCATION");
			// excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1
			// /
			// 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 2, (short) rowNumber + 3));

			if (sheetname.equals("EastBoundAverage")) {

				Cell cell3 = row1.createCell((short) rowNumber + 4);
				cell3.setCellStyle(subHeaderStyle);
				cell3.setCellValue("EX-KHL");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
				// ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 4, (short) rowNumber + 5));

				Cell cell4 = row1.createCell((short) rowNumber + 6);
				cell4.setCellStyle(subHeaderStyle);
				cell4.setCellValue("EX-JEA");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
				// ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 6, (short) rowNumber + 7));

				Cell cell5 = row1.createCell((short) rowNumber + 8);
				cell5.setCellStyle(subHeaderStyle);
				cell5.setCellValue("EX-SOH");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
				// ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 8, (short) rowNumber + 9));

			} else if (sheetname.equals("WestBoundAverage")) {

				Cell cell3 = row1.createCell((short) rowNumber + 4);
				cell3.setCellStyle(subHeaderStyle);
				cell3.setCellValue("EX-MUN");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
				// ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 4, (short) rowNumber + 5));

				Cell cell4 = row1.createCell((short) rowNumber + 6);
				cell4.setCellStyle(subHeaderStyle);
				cell4.setCellValue("EX-HAZ");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
				// ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 6, (short) rowNumber + 7));

				Cell cell5 = row1.createCell((short) rowNumber + 8);
				cell5.setCellStyle(subHeaderStyle);
				cell5.setCellValue("EX-NSA");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
				// ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 8, (short) rowNumber + 9));

			}

			Cell cell6 = row1.createCell((short) rowNumber + 10);
			cell6.setCellStyle(subHeaderStyle);
			cell6.setCellValue("TOTAL");
			// excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1
			// /
			// 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 10, (short) rowNumber + 11));

			Cell cell7 = row1.createCell((short) rowNumber + 12);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("UTILIZATION");
			// excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1
			// /
			// 20)));
			excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 12, (short) rowNumber + 13));

			rowNumberCount = rowNumberCount + 1;

			int colCount = 2;
			Row row2 = excelSheet.createRow((short) rowNumberCount);
			row2.setHeight((short) 400);
			subHeaderStyle.setWrapText(true);

			Cell cell8 = row2.createCell((short) colCount);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TEUS");

			cell8 = row2.createCell((short) colCount + 1);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TONS");

			cell8 = row2.createCell((short) colCount + 2);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TEUS");

			cell8 = row2.createCell((short) colCount + 3);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TONS");

			cell8 = row2.createCell((short) colCount + 4);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TEUS");

			cell8 = row2.createCell((short) colCount + 5);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TONS");

			cell8 = row2.createCell((short) colCount + 6);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TEUS");

			cell8 = row2.createCell((short) colCount + 7);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TONS");

			cell8 = row2.createCell((short) colCount + 8);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TEUS");

			cell8 = row2.createCell((short) colCount + 9);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TONS");

			cell8 = row2.createCell((short) colCount + 10);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TEUS");

			cell8 = row2.createCell((short) colCount + 11);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("TONS");

		}
	}

	private void setExcelSubHeader(XSSFSheet excelSheet, int rowNumberCount, XSSFCellStyle subHeaderStyle, String sheetname, String voyageHeader, String sec, XSSFCellStyle headerStyle) {
		// TODO Auto-generated method stub
		try {

			int rowNumber = 0;			
			Row row0 = excelSheet.createRow((short) rowNumberCount);
			row0.setHeight((short) 400);
			subHeaderStyle.setWrapText(true);

			if (sheetname.equals("EastBound") || sheetname.equals("WestBound")) {
				
				if(sheetname.equals("EastBound")) {
				Cell cell = row0.createCell((short) rowNumber);
				cell.setCellStyle(headerStyle);
				cell.setCellValue(voyageHeader + " - E/Bound Utilization");
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, 0, (short) 12));
				}else {
					Cell cell = row0.createCell((short) rowNumber);
					cell.setCellStyle(headerStyle);
					cell.setCellValue(voyageHeader + " - W/Bound Utilization");
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, 0, (short) 12));
				}
				
				rowNumberCount = rowNumberCount + 1;

				Row row1 = excelSheet.createRow((short) rowNumberCount);
				row1.setHeight((short) 400);
				subHeaderStyle.setWrapText(true);
				
				Cell cell1 = row1.createCell((short) rowNumber);
				cell1.setCellStyle(subHeaderStyle);
				cell1.setCellValue("OPR ");
				excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount + 1, 0, (short) 0));

				Cell cell2 = row1.createCell((short) rowNumber + 1);
				cell2.setCellStyle(subHeaderStyle);
				cell2.setCellValue("VSL ALLOCATION");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 1, (short) rowNumber + 2));

				if (sheetname.equals("EastBound")) {

					Cell cell3 = row1.createCell((short) rowNumber + 3);
					cell3.setCellStyle(subHeaderStyle);
					cell3.setCellValue("EX-KHL");
					// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
					// ((double) 1
					// /
					// 20)));
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 3, (short) rowNumber + 4));

					Cell cell4 = row1.createCell((short) rowNumber + 5);
					cell4.setCellStyle(subHeaderStyle);
					cell4.setCellValue("EX-JEA");
					// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
					// ((double) 1
					// /
					// 20)));
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 5, (short) rowNumber + 6));

					Cell cell5 = row1.createCell((short) rowNumber + 7);
					cell5.setCellStyle(subHeaderStyle);
					cell5.setCellValue("EX-SOH");
					// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
					// ((double) 1
					// /
					// 20)));
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 7, (short) rowNumber + 8));

				} else if (sheetname.equals("WestBound")) {

					Cell cell3 = row1.createCell((short) rowNumber + 3);
					cell3.setCellStyle(subHeaderStyle);
					cell3.setCellValue("EX-MUN");
					// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
					// ((double) 1
					// /
					// 20)));
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 3, (short) rowNumber + 4));

					Cell cell4 = row1.createCell((short) rowNumber + 5);
					cell4.setCellStyle(subHeaderStyle);
					cell4.setCellValue("EX-HAZ");
					// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
					// ((double) 1
					// /
					// 20)));
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 5, (short) rowNumber + 6));

					Cell cell5 = row1.createCell((short) rowNumber + 7);
					cell5.setCellStyle(subHeaderStyle);
					cell5.setCellValue("EX-NSA");
					// excelSheet.setColumnWidth(2, (short) ((30 * 25) /
					// ((double) 1
					// /
					// 20)));
					excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 7, (short) rowNumber + 8));

				}

				Cell cell6 = row1.createCell((short) rowNumber + 9);
				cell6.setCellStyle(subHeaderStyle);
				cell6.setCellValue("TOTAL TEUS");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 9, (short) rowNumber + 10));

				Cell cell7 = row1.createCell((short) rowNumber + 11);
				cell7.setCellStyle(subHeaderStyle);
				cell7.setCellValue("UTLSN");
				// excelSheet.setColumnWidth(2, (short) ((30 * 25) / ((double) 1
				// /
				// 20)));
				excelSheet.addMergedRegion(new CellRangeAddress(rowNumberCount, (short) rowNumberCount, rowNumber + 11, (short) rowNumber + 12));

				rowNumberCount = rowNumberCount + 1;

				int colCount = 1;
				Row row2 = excelSheet.createRow((short) rowNumberCount);
				row2.setHeight((short) 400);
				subHeaderStyle.setWrapText(true);

				Cell cell8 = row2.createCell((short) colCount);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TEUS");

				cell8 = row2.createCell((short) colCount + 1);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TONS");

				cell8 = row2.createCell((short) colCount + 2);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TEUS");

				cell8 = row2.createCell((short) colCount + 3);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TONS");

				cell8 = row2.createCell((short) colCount + 4);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TEUS");

				cell8 = row2.createCell((short) colCount + 5);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TONS");

				cell8 = row2.createCell((short) colCount + 6);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TEUS");

				cell8 = row2.createCell((short) colCount + 7);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TONS");

				cell8 = row2.createCell((short) colCount + 8);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TEUS");

				cell8 = row2.createCell((short) colCount + 9);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TONS");

				cell8 = row2.createCell((short) colCount + 10);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TEUS");

				cell8 = row2.createCell((short) colCount + 11);
				cell8.setCellStyle(subHeaderStyle);
				cell8.setCellValue("TONS");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void writeExcel(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/BoundWise_Utilization_Report" + number + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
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
	

}
