package com.feedertech.commercial.bunkerReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

@Service
public class BunkerReportServiceImpl implements BunkerReportService {

	@Autowired
	BunkerReportDao bunkerReportDao;

	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<BunkerReportBean> getBunkerCostList(List<ReportHeaderBean> reportHeaderList,String year) {
		String Formcode = "F0355";
		String Exporttype=".xls";
		String ExportName="supplierName";
		
		String selectQuery = null;
		String groupByQuery = null;
		String orderByQuery = null;
		String totalSelect = null;
		String totalGroupBy = null;
		String totalOuterSelect = null;
		String pivotQuery = null;

		// Set Columns to be Selected
		List<String> buildSelectValue = new ArrayList<>();
		List<String> buildGroupBy = new ArrayList<>();
		List<String> buildOrderGroup = new ArrayList<>();
		List<String> buildTotalSelect = new ArrayList<>();
		List<String> buildTotalGroupBy = new ArrayList<>();
		List<String> buildTotalOuterSelect = new ArrayList<>();
		List<String> buildPivot = new ArrayList<>();
		
		List<ReportHeaderBean> reportHeaderDuplicateRemovedList= new ArrayList<>();
		
		for (ReportHeaderBean header : reportHeaderList) {
			if (StringUtils.equalsIgnoreCase(header.getId(), "supplierName") && header.isVisible()) {
				buildSelectValue.add(BunkerReportConstants.SUPPLIERNAME.displayName());
				buildGroupBy.add(BunkerReportConstants.GROUPBYSUPPLIER.displayName());
				buildOrderGroup.add(BunkerReportConstants.ORDERBYSUPPLIER.displayName());
				buildTotalSelect.add(BunkerReportConstants.TOTALSUPPLIER.displayName());
				buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALSUPPLIER.displayName());
				buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERSUPPLIER.displayName());
				buildPivot.add(header.getId() +" character varying");
			} else if(StringUtils.equalsIgnoreCase(header.getId(), "vesselName") && header.isVisible()) {
				boolean isexit = false;
				for (ReportHeaderBean duplicateRemovedheaderList : reportHeaderDuplicateRemovedList) {
					if (StringUtils.equalsIgnoreCase(duplicateRemovedheaderList.getId(), "vesselName") && duplicateRemovedheaderList.isVisible()) {
						isexit = true;
					}
				}
				if(!isexit) {
					buildSelectValue.add(BunkerReportConstants.VESSELNAME.displayName());
					buildGroupBy.add(BunkerReportConstants.GROUPBYVESSEL.displayName());
	 				buildOrderGroup.add(BunkerReportConstants.ORDERBYVESSEL.displayName());
					buildTotalSelect.add(BunkerReportConstants.TOTALVESSEL.displayName());
					buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALVESSEL.displayName());
					buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERVESSEL.displayName());
					buildPivot.add(header.getId() +" character varying");
					reportHeaderDuplicateRemovedList.add(header);
				}
			}
		}
		
		
		buildSelectValue.add(BunkerReportConstants.MONTHNAME.displayName());
		buildGroupBy.add(BunkerReportConstants.GROUPBYMONTH.displayName());
		buildTotalSelect.add(BunkerReportConstants.TOTALMONTH.displayName());
		buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALMONTH.displayName());
		buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERMONTH.displayName());

		buildSelectValue.add(BunkerReportConstants.AMNT.displayName());
		buildTotalSelect.add(BunkerReportConstants.TOTALAMOUNT.displayName());
		buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERAMOUNT.displayName());

	

		// Create Select Query
		selectQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildSelectValue);
		groupByQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildGroupBy);
		orderByQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildOrderGroup);
		totalSelect = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildTotalSelect);
		totalGroupBy = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildTotalGroupBy);
		totalOuterSelect = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildTotalOuterSelect);
		pivotQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildPivot);


		System.out.println("selectQuery =" + selectQuery );
		System.out.println("groupByQuery ="+ groupByQuery);
		System.out.println("orderByQuery ="+ orderByQuery);
		System.out.println("totalSelect =" + totalSelect);
		System.out.println("totalGroupBy =" +totalGroupBy);
		System.out.println("totalOuterSelect =" +totalOuterSelect);
		System.out.println("pivotQuery =" +pivotQuery);
		// get Bunker List For Selected Columns

		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		try {
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bunkerReportDao.getBunkerCostList(selectQuery, groupByQuery, orderByQuery, totalSelect, totalGroupBy, totalOuterSelect, pivotQuery,year);

	}

	@Override
	public List<BunkerReportBean> getBunkerQtyList(List<ReportHeaderBean> reportHeaderList,String year) {
		
		String Formcode = "F0355";
		String Exporttype=".xls";
		String ExportName="bunkerQty";
		
		String selectQuery = null;
		String pivotQuery = null;
		String groupByQuery = null;
		String orderByQuery = null;
		//String whereQuery = BunkerReportConstants.WHERECONDITION.displayName();
		String whereQuery ="where 1=1 and to_char(NOMINATED_DATE,''YYYY'') = ''"+year+"'' ";
		String totalSelect = null;
		String totalGroupBy = null;
		String totalOuterSelect = null;
		String whereCreateQuery = " ";

		// Set Columns to be Selected
		List<String> buildSelectValue = new ArrayList<>();
		List<String> buildGroupBy = new ArrayList<>();
		List<String> buildOrderGroup = new ArrayList<>();
		List<String> buildTotalSelect = new ArrayList<>();
		List<String> buildTotalGroupBy = new ArrayList<>();
		List<String> buildTotalOuterSelect = new ArrayList<>();
		List<String> buildPivot = new ArrayList<>();

		boolean isSelected = false;
		for (ReportHeaderBean header : reportHeaderList) {
			if (StringUtils.equalsIgnoreCase(header.getId(), "supplierName") && header.isVisible()) {
				buildSelectValue.add(BunkerReportConstants.SUPPLIERNAME.displayName());
				buildGroupBy.add(BunkerReportConstants.GROUPBYSUPPLIER.displayName());
				buildOrderGroup.add(BunkerReportConstants.ORDERBYSUPPLIER.displayName());
				buildTotalSelect.add(BunkerReportConstants.TOTALSUPPLIER.displayName());
				buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALSUPPLIER.displayName());
				buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERSUPPLIER.displayName());
				buildPivot.add(header.getId() +" character varying");
			} else if ((StringUtils.equalsIgnoreCase(header.getTitle(), "Owned Vessel") && header.isVisible())
					|| (StringUtils.equalsIgnoreCase(header.getTitle(), "Charter Vessel") && header.isVisible())) {
				if (!isSelected) {
					if (StringUtils.equalsIgnoreCase(header.getTitle(), "Charter Vessel") && header.isVisible()) {
						whereCreateQuery = BunkerReportConstants.CHARTERVESSEL.displayName();
					} else if (StringUtils.equalsIgnoreCase(header.getTitle(), "Owned Vessel") && header.isVisible()) {
						whereCreateQuery = BunkerReportConstants.OWNERVESSEL.displayName();
					}
					buildSelectValue.add(BunkerReportConstants.VESSELNAME.displayName());
					buildGroupBy.add(BunkerReportConstants.GROUPBYVESSEL.displayName());
					buildOrderGroup.add(BunkerReportConstants.ORDERBYVESSEL.displayName());
					buildTotalSelect.add(BunkerReportConstants.TOTALVESSEL.displayName());
					buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALVESSEL.displayName());
					buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERVESSEL.displayName());
					buildPivot.add(header.getId() +" character varying");
					isSelected = true;
				} else {
					whereCreateQuery = "";
				}
			} else if (StringUtils.equalsIgnoreCase(header.getId(), "port") && header.isVisible()) {
				buildSelectValue.add(BunkerReportConstants.PORT.displayName());
				buildGroupBy.add(BunkerReportConstants.GROUPBYPORT.displayName());
				buildOrderGroup.add(BunkerReportConstants.ORDERBYPORT.displayName());
				buildTotalSelect.add(BunkerReportConstants.TOTALPORT.displayName());
				buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALPORT.displayName());
				buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERPORT.displayName());
				buildPivot.add(header.getId() +" character varying");
			}
			 
		}
		buildSelectValue.add(BunkerReportConstants.MONTHNAME.displayName());
		buildGroupBy.add(BunkerReportConstants.GROUPBYMONTH.displayName());
		buildTotalSelect.add(BunkerReportConstants.TOTALMONTH.displayName());
		buildTotalGroupBy.add(BunkerReportConstants.GROUPBYTOTALMONTH.displayName());
		buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERMONTH.displayName());

		buildSelectValue.add(BunkerReportConstants.QUANTITY.displayName());
		buildTotalSelect.add(BunkerReportConstants.TOTALQUANTITY.displayName());
		buildTotalOuterSelect.add(BunkerReportConstants.TOTALOUTERQUANTITY.displayName());

	

		// Set Group Selected Columns
		selectQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildSelectValue);
		groupByQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildGroupBy);
		orderByQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildOrderGroup);
		totalSelect = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildTotalSelect);
		totalGroupBy = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildTotalGroupBy);
		totalOuterSelect = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildTotalOuterSelect);
		pivotQuery = org.springframework.util.StringUtils.collectionToCommaDelimitedString(buildPivot);
		whereQuery += whereCreateQuery;

		System.out.println(selectQuery);
		System.out.println(groupByQuery);
		System.out.println(orderByQuery);
		System.out.println(whereQuery);
		System.out.println(totalSelect);
		System.out.println(totalGroupBy);
		System.out.println(totalOuterSelect);
		System.out.println(pivotQuery);
		// get Bunker List For Selected Columns
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		try {
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bunkerReportDao
				.getBunkerQuantityList(selectQuery, groupByQuery, orderByQuery, whereQuery, totalSelect, totalGroupBy, totalOuterSelect,pivotQuery ,year);
	}

	@Override
	public List<BunkerReportBean> getBunkerPlattsRateValues(String year, String port) {
		return bunkerReportDao.getBunkerPlattsRateValues(year,port);
	}
	
	@Override
	public List<BunkerReportBean> getBunkerRegionReportValues(String year, String bunkerType) {
		return bunkerReportDao.getBunkerRegionReportValues(year, bunkerType);
	}
	
	@Override
	public List<BunkerReportBean> getBunkerRegionReportRateValues(String year, String bunkerType) {
		return bunkerReportDao.getBunkerRegionReportRateValues(year, bunkerType);
	}
	
	@Override
	public ChartBean getFoBunkerRptValues(String year, String bunkerType) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.getFoBunkerRptValues(year, bunkerType);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}
	
	@Override
	public ChartBean getBunkerRateGarphValues( String year,String port,String portIsoCode, String bunkerType) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.getBunkerRateGarphValues(  year,port,portIsoCode,bunkerType);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}
	
	@Override
	public ChartBean getBunkerRateSupplierWise(String year, String bunkerType) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.getBunkerRateSupplierWise(year, bunkerType);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}
	
	@Override
	public ChartBean getBunkerQtySupplierWise(String year, String bunkerType) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.getBunkerQtySupplierWise(year, bunkerType);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}

	@Override
	public ChartBean bunkerVesselReportGraphVal(BunkerReportBean bunkerReportBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.bunkerVesselReportGraphVal(  bunkerReportBean );
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}
	
	@Override
	public ChartBean bunkerVesselFoRateGraph(BunkerReportBean bunkerReportBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.bunkerVesselFoRateGraph(  bunkerReportBean );
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}
	
	@Override
	public ChartBean bunkerVesselRateGraph(BunkerReportBean bunkerReportBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = bunkerReportDao.bunkerVesselRateGraph(  bunkerReportBean );
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}

	//Excel Export
		@Override
		public boolean exportRegionWiseBunkerForQty(String exportFilesPath, String year, String bunkerType) {

			List<BunkerReportBean> bunkerList = bunkerReportDao.getBunkerRegionReportValues(year, bunkerType);
				try {
					String Formcode = "F3473";
					String Exporttype=".xls";
					String ExportName="RegionWiseBunker-Qty";
					
					try {
						// Blank workbook
						//HSSFWorkbook workbook = new HSSFWorkbook();
						SXSSFWorkbook workbook = new SXSSFWorkbook();
						workbook.setCompressTempFiles(true);
						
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
						
						// Create a blank sheet
						//HSSFSheet excelSheet = workbook.createSheet("General Ledger");

						SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Region Wise Bunker Report - QTY");
						excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
						

						// set main header
						setExcelMainHeaderForQty(excelSheet, my_style,year);

						// set header
						setExcelHeaderForQty(excelSheet, my_style1);

						for (int i = 0; i < 14; i++) {
							excelSheet.autoSizeColumn(i);
						}
						
						// set Data
						setExcelRowsForQty(workbook,excelSheet, bunkerList, my_style1, my_style2, my_style3);

						

						// export excell
						String sFileUrl = writeExcelForQty(workbook, exportFilesPath);
						//objGeneralLedger.setSuccess(true);

						ExportLogBean exportLogBean = new ExportLogBean();
						exportLogBean.setFormcode(Formcode);
						exportLogBean.setExporttype(Exporttype);
						exportLogBean.setExportName(ExportName);
						exportdao.InsertExportLog(exportLogBean);

					} catch (Exception e) {
						//objGeneralLedger.setSuccess(false);
						e.printStackTrace();
					}
					
					
				} catch (DataAccessException e) {
					e.printStackTrace();
				}

			return true;
		}
		
		@Override
		public boolean exportRegionWiseBunkerForUSD(String exportFilesPath, String year, String bunkerType) {

			List<BunkerReportBean> bunkerList = bunkerReportDao.getBunkerRegionReportRateValues(year, bunkerType);
				try {
					String Formcode = "F3473";
					String Exporttype=".xls";
					String ExportName="RegionWiseBunker-Amt";
					
					try {
						// Blank workbook
						//HSSFWorkbook workbook = new HSSFWorkbook();
						SXSSFWorkbook workbook = new SXSSFWorkbook();
						workbook.setCompressTempFiles(true);
						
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
						
						// Create a blank sheet
						//HSSFSheet excelSheet = workbook.createSheet("General Ledger");

						SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Region Wise Bunker Report - AMOUNT (USD)");
						excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
						

						// set main header
						setExcelMainHeaderForUSD(excelSheet, my_style,year);

						// set header
						setExcelHeaderForQty(excelSheet, my_style1);

						for (int i = 0; i < 14; i++) {
							excelSheet.autoSizeColumn(i);
						}
						
						// set Data
						setExcelRowsForQty(workbook,excelSheet, bunkerList, my_style1, my_style2, my_style3);

						

						// export excell
						String sFileUrl = writeExcelForAmt(workbook, exportFilesPath);
						//objGeneralLedger.setSuccess(true);
						
						ExportLogBean exportLogBean = new ExportLogBean();
						exportLogBean.setFormcode(Formcode);
						exportLogBean.setExporttype(Exporttype);
						exportLogBean.setExportName(ExportName);
						exportdao.InsertExportLog(exportLogBean);

					} catch (Exception e) {
						//objGeneralLedger.setSuccess(false);
						e.printStackTrace();
					}
					
					
				} catch (DataAccessException e) {
					e.printStackTrace();
				}

			return true;
		}
	
		public void setExcelMainHeaderForQty(SXSSFSheet excelSheet, XSSFCellStyle my_style,String year) {
			Row row = excelSheet.createRow( 0);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
			Cell cell = row.createCell( 0);
			cell.setCellValue("Region Wise Bunker Report - QTY - "+ year);
			cell.setCellStyle(my_style);
		}
		
		public void setExcelMainHeaderForUSD(SXSSFSheet excelSheet, XSSFCellStyle my_style,String year) {
			Row row = excelSheet.createRow( 0);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
			Cell cell = row.createCell( 0);
			cell.setCellValue("Region Wise Bunker Report - AMOUNT (USD) - "+ year);
			cell.setCellStyle(my_style);
		}
	
		public void setExcelHeaderForQty(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
			try {

				Row row = excelSheet.createRow( 2);
				row.setHeight( (short)  350);

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Region");
				
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("JAN");

				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("FEB");

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("MAR");

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("APR");

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("MAY");

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("JUN");

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("JUL");
				
				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("AUG");
				
				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("SEP");

				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("OCT");

				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("NOV");

				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("DEC");
				
				Cell cell14 = row.createCell(13);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("TOTAL");


			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		public void setExcelRowsForQty(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<BunkerReportBean> bunkerList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
				XSSFCellStyle my_style3) {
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

				for (BunkerReportBean bunkerReportBean : bunkerList) {
					Row row = excelSheet.createRow( record++);
					row.setHeight( (short)  350);
					for (int i = 0; i < 14; i++) {
						excelSheet.autoSizeColumn(i);
					}

					Cell cell1 = row.createCell(0);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(bunkerReportBean.getCompany()));
					
					Cell cell2 = row.createCell(1);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(checkNullValue(bunkerReportBean.getJan()));

					Cell cell3 = row.createCell(2);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(checkNullValue(bunkerReportBean.getFeb()));

					Cell cell4 = row.createCell(3);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(checkNullValue(bunkerReportBean.getMar()));

					Cell cell5 = row.createCell(4);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(checkNullValue(bunkerReportBean.getApr()));

					Cell cell6 = row.createCell(5);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(checkNullValue(bunkerReportBean.getMay()));
			
					Cell cell7 = row.createCell(6);
					cell7.setCellStyle(dateCellStyle2);
					cell7.setCellValue(checkNullValue(bunkerReportBean.getJun()));

					Cell cell8 = row.createCell(7);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue(checkNullValue(bunkerReportBean.getJul()));
					
					Cell cell9 = row.createCell(8);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue(checkNullValue(bunkerReportBean.getAug()));
					
					Cell cell10 = row.createCell(9);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue(checkNullValue(bunkerReportBean.getSep()));
					
					Cell cell11 = row.createCell(10);
					cell11.setCellStyle(my_style2);
					cell11.setCellValue(checkNullValue(bunkerReportBean.getOct()));
					
					Cell cell12 = row.createCell(11);
					cell12.setCellStyle(my_style2);
					cell12.setCellValue(checkNullValue(bunkerReportBean.getNov()));

					Cell cell13 = row.createCell(12);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(checkNullValue(bunkerReportBean.getDec()));
					
					Cell cell14 = row.createCell(13);
					cell14.setCellStyle(my_style2);
					cell14.setCellValue(checkNullValue(bunkerReportBean.getTotal()));

				}


			} catch (Exception e) {
				e.printStackTrace();
			}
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
		
		private String writeExcelForQty(SXSSFWorkbook myWorkBook, String path) {

			String sOutFile = path + "/RegionWiseBunker-Qty.xlsx";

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
				url = path + "/RegionWiseBunker-Qty.xlsx";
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
		
		private String writeExcelForAmt(SXSSFWorkbook myWorkBook, String path) {

			String sOutFile = path + "/RegionWiseBunker-Amt.xlsx";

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
				url = path + "/RegionWiseBunker-Amt.xlsx";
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

		@Override
		public BunkerReportResultBean getvessel(String formCode) {
			return bunkerReportDao.getvessel(formCode);
		}
		
		@Override
		public ChartBean bunkerConsumptionValues( BunkerReportBean bunkerReportBean ) {
			ChartBean chartBean = new ChartBean();
			try {
				chartBean = bunkerReportDao.bunkerConsumptionValues(  bunkerReportBean );
			} catch (Exception e) {
				e.printStackTrace();
			}
			return chartBean;
		}
		
		
		
}
