package com.feedertech.commercial.platsPrice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Chart;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.charts.AxisCrosses;
import org.apache.poi.ss.usermodel.charts.AxisPosition;
import org.apache.poi.ss.usermodel.charts.ChartAxis;
import org.apache.poi.ss.usermodel.charts.ChartDataSource;
import org.apache.poi.ss.usermodel.charts.ChartLegend;
import org.apache.poi.ss.usermodel.charts.DataSources;
import org.apache.poi.ss.usermodel.charts.LegendPosition;
import org.apache.poi.ss.usermodel.charts.LineChartData;
import org.apache.poi.ss.usermodel.charts.LineChartSerie;
import org.apache.poi.ss.usermodel.charts.ValueAxis;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFChart;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLineSer;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class PlattsPriceServiceImpl implements PlattsPriceService {

	@Autowired
	PlattsPriceDao plattsPriceDao;

	@Override
	public boolean addport(String port) {
		return plattsPriceDao.addport(port);
	}
	
	@Override
	public List<SelectivityBean> getPlatsPortList() {
		return plattsPriceDao.getPlatsPortList();
	}
	
	@Override
	public boolean insertPlattsPrice(PlattsPriceBean plattsPriceBean) {
		return plattsPriceDao.insertPlattsPrice(plattsPriceBean);
	}
	
	@Override
	public List<PlattsPriceBean> getPlattsPriceList(String finYear) {
		return plattsPriceDao.getPlattsPriceList(finYear);
	}
	
	@Override
	public PlattsPriceBean getPlattsPrice(String plattsPriceRefId) {
		return plattsPriceDao.getPlattsPrice(plattsPriceRefId);
	}
	
	@Override
	public boolean updateplattsPrice(PlattsPriceBean plattsPriceBean) {
		return plattsPriceDao.updateplattsPrice(plattsPriceBean);
	}

	@Override
	public boolean deleteplattsPrice(String plattsPriceRefId) {
		return plattsPriceDao.deleteplattsPrice(plattsPriceRefId);
	}
	
	@Override
	public PlattsPriceResultBean sendMail(PlattsPriceBean plattsPriceBean,String path) {
		return plattsPriceDao.sendMail(plattsPriceBean,path);
	}

	@Override
	public List<PlattsPriceBean> search(PlattsPriceBean plattsPriceBean) {
		return plattsPriceDao.search(plattsPriceBean);
	}
	
	
	
	@Override
	public String excelExport(String sFilePath, PlattsPriceBean plattsPriceBean) {
		List<PlattsPriceBean> lplattsPriceBean = plattsPriceDao.search(plattsPriceBean);
		String fileName="";
		try {

			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			
			//HSSFWorkbook workbook = new HSSFWorkbook();
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			XSSFCellStyle my_style_green = (XSSFCellStyle) workbook.createCellStyle();
			my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);
			
			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);
			
			
			XSSFCellStyle my_style_green_right_align = (XSSFCellStyle) workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
			my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);
			
			XSSFCellStyle my_style_red = (XSSFCellStyle) workbook.createCellStyle();
			my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_red.setAlignment(my_style.ALIGN_LEFT);
		
			Font font_red = workbook.createFont();
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red.setFont(font_red);
			
			
			XSSFCellStyle my_style_red_right_align = (XSSFCellStyle) workbook.createCellStyle();
			my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
			my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red_right_align.setFont(font_red);
			
			XSSFCellStyle my_style_narration = (XSSFCellStyle) workbook.createCellStyle();
			my_style_narration.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_narration.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_narration.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_narration.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_narration.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style_narration.setWrapText(true);
			
			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Platts Price");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
			
			 
			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style);
			
			setExcelRows(workbook,excelSheet,cellDateStyle,lplattsPriceBean);

			for (int i = 0; i < 8; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
			 
 
			  fileName = writeExcel(workbook, sFilePath);
	 
		}catch (Exception e) {
		}	
		return fileName;
	}
	
	private String writeExcel(SXSSFWorkbook myWorkBook, String path) {
		//path="E:\\Excel export\\GeneratedFiles";
		String sOutFile = path + "/PlattsPrice.xlsx";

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
			url = path + "/PlattsPrice.xlsx";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return "PlattsPrice.xlsx";
	}

	public void setExcelMainHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 8));
		Cell cell = row.createCell( 0);
		cell.setCellValue("Platts Price");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT");
			
			 cell1 = row.createCell(2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PLatts Date");
			
			Cell cell2 = row.createCell(3);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("LOW IFO 380 CST");
			
			Cell cell3 = row.createCell(4);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("HIGH IFO 380 CST");

			Cell cell4 = row.createCell(5);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("MEAN IFO 380 CST");

			Cell cell5 = row.createCell(6);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("LOW MGO");

			Cell cell6 = row.createCell(7);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("HIGH MGO");

			Cell cell7 = row.createCell(8);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("MEAN MGO");

			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRows(SXSSFWorkbook workbook,SXSSFSheet excelSheet, CellStyle cellDateStyle, List<PlattsPriceBean> lplattsPriceBean ) {
		int record = 3, sno = 1;
 
		try {

			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
				String PrePort="";
				List dataList =new ArrayList();
				PlattsPriceBean obj = new PlattsPriceBean();
				final int NUM_OF_ROWS = lplattsPriceBean.size();
		        final int NUM_OF_COLUMNS = 1;
		        Row row=null;
			for (PlattsPriceBean objlplattsPriceBean : lplattsPriceBean) {
				 row = excelSheet.createRow(record++);
				row.setHeight( (short)  350);
				
				Cell cell0 = row.createCell(0);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellValue(objlplattsPriceBean.getPort());
				
				/*DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
				Date date = format.parse(objlplattsPriceBean.getPlatsDate());
				Cell cell8 = row.createCell(2);
				cell8.setCellStyle(dateCellStyle2);
				cell8.setCellValue(date);	*/
				 
				Cell cell8 = row.createCell(2);
				cell8.setCellValue(objlplattsPriceBean.getPlatsDate());
				
				Cell cell3 = row.createCell(3);
				cell3.setCellValue(Double.parseDouble(objlplattsPriceBean.getLowIfo()));

				Cell cell4 = row.createCell(4);
				cell4.setCellValue(Double.parseDouble(objlplattsPriceBean.getHighIfo()));

				Cell cell5 = row.createCell(5);
				cell5.setCellValue(Double.parseDouble(objlplattsPriceBean.getMeanIfo()));

				Cell cell6 = row.createCell(6);
				cell6.setCellValue(Double.parseDouble(objlplattsPriceBean.getLowMgo()));

				Cell cell7 = row.createCell(7);
				cell7.setCellValue(Double.parseDouble(objlplattsPriceBean.getHighMgo()));
				
				Cell cell9 = row.createCell(8);
				cell9.setCellValue(Double.parseDouble(objlplattsPriceBean.getMeanMgo()));
				
				if("".equalsIgnoreCase(PrePort)){
					obj.setPort(objlplattsPriceBean.getPort());
					obj.setStartpoint(3);
				}
				if(!objlplattsPriceBean.getPort().equalsIgnoreCase(PrePort) && !"".equalsIgnoreCase(PrePort)){
					int num = row.getRowNum();
					obj.setEndpoint(num-1);
					dataList.add(obj);
					obj = new PlattsPriceBean();
					obj.setPort(objlplattsPriceBean.getPort());
					obj.setStartpoint(num);
				}
				
				PrePort =objlplattsPriceBean.getPort();
			 
			}
			
			if(NUM_OF_ROWS==lplattsPriceBean.size()){
				int num = row.getRowNum();
				obj.setEndpoint(num);
				dataList.add(obj);
			}
			
			if(lplattsPriceBean.size() > 0){
			
			Drawing drawing = excelSheet.createDrawingPatriarch();
	        ClientAnchor anchor = drawing.createAnchor(0, 0, 0, 0,  0, NUM_OF_ROWS + 6,   10, NUM_OF_ROWS +20);

	        Chart chart = drawing.createChart(anchor);
	        ChartLegend legend = chart.getOrCreateLegend();
	        legend.setPosition(LegendPosition.RIGHT);

	        LineChartData data = chart.getChartDataFactory().createLineChartData();

	        ChartAxis bottomAxis = chart.getChartAxisFactory().createCategoryAxis(AxisPosition.BOTTOM);
	        ValueAxis leftAxis = chart.getChartAxisFactory().createValueAxis(AxisPosition.LEFT);
	        leftAxis.setCrosses(AxisCrosses.AUTO_ZERO);

	       
	       
	        int i =0;
	        if(dataList.size() == 1){	 
	        	Iterator it=dataList.iterator();
	        	while (it.hasNext()){
	        		PlattsPriceBean objj = (PlattsPriceBean)it.next();
	    	ChartDataSource<Number> xs = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
	        ChartDataSource<Number> ys1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 4, 4)); 
	        LineChartSerie series1 = data.addSerie(xs, ys1);
	        series1.setTitle(objj.getPort());
	        	  } 
	        }
				if (dataList.size() == 2) {
						Iterator it = dataList.iterator();
						while (it.hasNext()) {
							PlattsPriceBean objj = (PlattsPriceBean) it.next();
							
							if (i == 0) {
								ChartDataSource<Number> xs1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series1 = data.addSerie(xs1, ys1);
								series1.setTitle(objj.getPort());
							}
							
							if (i == 1) {
								ChartDataSource<Number> xs2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series2 = data.addSerie(xs2, ys2);
								series2.setTitle(objj.getPort());
							}
							i++;
					}
				}
				if (dataList.size() == 3) {
						Iterator it = dataList.iterator();
						while (it.hasNext()) {
							PlattsPriceBean objj = (PlattsPriceBean) it.next();
							
							if (i == 0) {
								ChartDataSource<Number> xs1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series1 = data.addSerie(xs1, ys1);
								series1.setTitle(objj.getPort());
							}
							
							if (i == 1) {
								ChartDataSource<Number> xs2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series2 = data.addSerie(xs2, ys2);
								series2.setTitle(objj.getPort());
							}
							if (i == 2) {
								ChartDataSource<Number> xs3 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys3 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series3 = data.addSerie(xs3, ys3);
								series3.setTitle(objj.getPort());
							}
							i++;
					}
				}
				if (dataList.size() == 4) {
						Iterator it = dataList.iterator();
						while (it.hasNext()) {
							PlattsPriceBean objj = (PlattsPriceBean) it.next();

							if (i == 0) {
								ChartDataSource<Number> xs1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series1 = data.addSerie(xs1, ys1);
								series1.setTitle(objj.getPort());
							}
							if (i == 1) {
								ChartDataSource<Number> xs2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series2 = data.addSerie(xs2, ys2);
								series2.setTitle(objj.getPort());
							}
							
							if (i == 2) {
								ChartDataSource<Number> xs3 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys3 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series3 = data.addSerie(xs3, ys3);
								series3.setTitle(objj.getPort());
							}
							if (i == 3) {
								ChartDataSource<Number> xs4 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
								ChartDataSource<Number> ys4 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
								LineChartSerie series4 = data.addSerie(xs4, ys4);
								series4.setTitle(objj.getPort());
							}
							i++;
					}
				}
				if (dataList.size() == 5) {
					Iterator it = dataList.iterator();
					while (it.hasNext()) {
						PlattsPriceBean objj = (PlattsPriceBean) it.next();

						if (i == 0) {
							ChartDataSource<Number> xs1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
							ChartDataSource<Number> ys1 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
							LineChartSerie series1 = data.addSerie(xs1, ys1);
							series1.setTitle(objj.getPort());
						}
						if (i == 1) {
							ChartDataSource<Number> xs2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
							ChartDataSource<Number> ys2 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
							LineChartSerie series2 = data.addSerie(xs2, ys2);
							series2.setTitle(objj.getPort());
						}
						
						if (i == 2) {
							ChartDataSource<Number> xs3 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
							ChartDataSource<Number> ys3 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
							LineChartSerie series3 = data.addSerie(xs3, ys3);
							series3.setTitle(objj.getPort());
						}
						if (i == 3) {
							ChartDataSource<Number> xs4 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
							ChartDataSource<Number> ys4 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
							LineChartSerie series4 = data.addSerie(xs4, ys4);
							series4.setTitle(objj.getPort());
						}
						if (i == 4) {
							ChartDataSource<Number> xs5 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint() , 2, 2));
							ChartDataSource<Number> ys5 = DataSources.fromNumericCellRange(excelSheet, new CellRangeAddress(objj.getStartpoint(), objj.getEndpoint(), 4, 4));
							LineChartSerie series5 = data.addSerie(xs5, ys5);
							series5.setTitle(objj.getPort());
						}
						i++;
				}
			}
	        chart.plot(data, bottomAxis, leftAxis);

	        XSSFChart xssfChart = (XSSFChart) chart;
	        CTPlotArea plotArea = xssfChart.getCTChart().getPlotArea();
	        plotArea.getLineChartArray()[0].getSmooth();
	        CTBoolean ctBool = CTBoolean.Factory.newInstance();
	        ctBool.setVal(true);
	        plotArea.getLineChartArray()[0].setSmooth(ctBool);
	        for (CTLineSer ser : plotArea.getLineChartArray()[0].getSerArray()) {
	            ser.setSmooth(ctBool);
	        }
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/PlattsRate_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/PlattsRate_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException ioe) {
					ioe.printStackTrace();
				}
			}
		}

		return fileName;
	}
	
 
	 private String checkNullValue(String value) {
			try {

				if (value  == null || value.equalsIgnoreCase("null")) {
					value = "";
				}
			} catch (Exception e) {
				value = "";
				return value;

			}
			return value;
		}
	
 
	@Override
	public String uploadFile(MultipartFile file) {
		String alertMsg ="",quantityAlert="";
		List<PlattsPriceBean> plattslist = new ArrayList<PlattsPriceBean>();
		try{
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			String filePath = "PlattsRate_"+file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			
			
			for (int rowCount = 2 ; rowCount <= sheet.getLastRowNum(); rowCount++) {
				PlattsPriceBean bean = new PlattsPriceBean();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell port = row.getCell(0);
					
					if (port == null) {
						alertMsg = "port is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (port.getCellType() == 1) {
						bean.setPort(checkNullValue(port.getStringCellValue()).trim());
					}else {
						alertMsg = "port Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}
					
						Cell plattsDate = row.getCell(1);
					
					if (plattsDate == null) {
						alertMsg = "platts Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (DateUtil.isCellDateFormatted(plattsDate)) {//dueDate.getDateCellValue().toString() != null
							String dueDated = "";
							String dateStr = plattsDate.getDateCellValue().toString();
						 	
						 	DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
							Date date = formatter.parse(dateStr);
							System.out.println(date);        

							Calendar cal = Calendar.getInstance();
							cal.setTime(date);
							dueDated = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" +cal.get(Calendar.YEAR);
						 	
						bean.setPlatsDate(dueDated);
						System.out.println(dueDated);
					}else {
						alertMsg = "platts Dat Format is Wrong or empty . Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell mean380 = row.getCell(2);
					
					if (mean380 == null) {
						alertMsg = "mean 380 is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (mean380.getCellType() == 1) {
						 bean.setMeanIfo(mean380.getStringCellValue());
					}else if (mean380.getCellType() == 0) {
						bean.setMeanIfo(String.valueOf(mean380.getNumericCellValue()));
					}else {
						alertMsg = "mean 380 Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell low380 = row.getCell(3);
					
					if (low380 == null) {
						alertMsg = "low 380 is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (low380.getCellType() == 1) {
						 bean.setLowIfo(low380.getStringCellValue());
					}else if (low380.getCellType() == 0) {
						bean.setLowIfo(String.valueOf(low380.getNumericCellValue()));
					}else {
						alertMsg = "low 380 Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell high380 = row.getCell(4);
					
					if (high380 == null) {
						alertMsg = "high 380 is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (high380.getCellType() == 1) {
						 bean.setHighIfo(high380.getStringCellValue());
					}else if (high380.getCellType() == 0) {
						bean.setHighIfo(String.valueOf(high380.getNumericCellValue()));
					}else {
						alertMsg = "high 380 Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell meanMgo = row.getCell(5);
					if (meanMgo == null) {
						alertMsg = "Mean Mgo is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (meanMgo.getCellType() == 1) {
						 bean.setMeanMgo(meanMgo.getStringCellValue().trim());
					}else if (meanMgo.getCellType() == 0) {
						bean.setMeanMgo(String.valueOf(meanMgo.getNumericCellValue()).trim());
					}else {
						alertMsg = "Mean Mgo Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell lowMgo = row.getCell(6);
					if (lowMgo == null) {
						alertMsg = "Low Mgo is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (lowMgo.getCellType() == 1) {
						 bean.setLowMgo(lowMgo.getStringCellValue());
					}else if (lowMgo.getCellType() == 0) {
						bean.setLowMgo(String.valueOf(lowMgo.getNumericCellValue()));
					}else {
						alertMsg = "Low Mgo Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell highMgo = row.getCell(7);
					if (highMgo == null) {
						alertMsg = "high Mgo is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (highMgo.getCellType() == 1) {
						 bean.setHighMgo(highMgo.getStringCellValue());
					}else if (highMgo.getCellType() == 0) {
						bean.setHighMgo(String.valueOf(highMgo.getNumericCellValue()));
					}else {
						alertMsg = "high Mgo  Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					plattslist.add(bean);
				} 
			}
			  fileWrite(file, filePath, fileExtn);
			if (alertMsg == null || "".equals(alertMsg)) {
				 quantityAlert=plattsPriceDao.insertUploadData(plattslist);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}
			
			 
		}catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert =error[0] + "-" + error[1];
		}
		
		return quantityAlert;
	}
	

}
