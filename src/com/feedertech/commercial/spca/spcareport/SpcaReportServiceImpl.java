package com.feedertech.commercial.spca.spcareport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;


@Service
public class SpcaReportServiceImpl implements SpcaReportService {

	@Autowired
	SpcaReportDAO spcaReportDAO;

	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<SpcaReportBean> getVesselList() {
		return spcaReportDAO.getVesselList();
	}

	@Override
	public List<SpcaReportBean> getVoyageList(String vesselCode) {
		return spcaReportDAO.getVoyageList(vesselCode);
	}
	
	@Override
	public SpcaReportResultBean getVoyageByVessel(String vesselCode) {
		return spcaReportDAO.getVoyageByVessel(vesselCode);
	}

	@Override
	public List<SpcaReportBeanDtl> getSPCAReportData(SpcaReportBean spcaReportBean) {
		return spcaReportDAO.getSPCAReportData(spcaReportBean);
	}

	@Override
	public List<SpcaReportBean> getVoyageListEOSP(String vesselCode) {
		return spcaReportDAO.getVoyageListEOSP(vesselCode);
	}

	@Override
	public List<SpcaReportBeanDtl> getAverageSPCAReportData(SpcaReportBean spcaReportBean) {
		return spcaReportDAO.getAverageSPCAReportData(spcaReportBean);
	}

	@Override
	public List<SpcaReportBean> getInActiveVesselList() {
		return spcaReportDAO.getInActiveVesselList();
	}
	
	@Override
	public List<SpcaReportBeanDtl> exportSPCA(SpcaReportBean spcaReportBean) {
		String Formcode = "F0228";
		String Exporttype=".xlsx";
		String ExportName="SPCA";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		}catch (Exception e) {
			// TODO: handle exception
		}
		return spcaReportDAO.doSearch(spcaReportBean.getVoyageNo());
	}
	
	@Override
	public List<SpcaReportBeanDtl> doSearch(String voyage) {
		return spcaReportDAO.doSearch(voyage);
	}

	@Override
	public void delete(String code) {
		spcaReportDAO.delete(code);
	}

	@Override
	public List<SpcaReportBeanDtl> editDetails(String id) {
		return spcaReportDAO.editDetails(id);
	}

	@Override
	public boolean update(SpcaReportBeanDtl bean) {
		return spcaReportDAO.update(bean);
	}

	@Override
	public boolean saveDept(SpcaReportBeanDtl bean) {
		return spcaReportDAO.saveDept(bean);
	}
	
	@Override
	public boolean saveArr(SpcaReportBeanDtl bean) {
		return spcaReportDAO.saveArr(bean);
	}
	
	@Override
	public SpcaReportBeanDtl editArrOrDep(Integer Id,String type) {
		return spcaReportDAO.editArrOrDep(Id,type);
	}

	@Override
	public boolean updateArr(SpcaReportBeanDtl bean) {
		return spcaReportDAO.updateArr(bean);
	}
	
	@Override
	public boolean updateDept(SpcaReportBeanDtl bean) {
		return spcaReportDAO.updateDept(bean);
	}

	@Override
	public List<SpcaReportBeanDtl> searchForError(String vessel,String voyage) {
		return spcaReportDAO.searchForError(vessel,voyage);
	}
	
	@Override
	public SpcaReportBeanDtl editArrOrDepForInvalid(Integer Id,String type) {
		return spcaReportDAO.editArrOrDepForInvalid(Id,type);
	}
	
	@Override
	public void excellexportNoon(SpcaReportBean spcaReportBean, String filePath) {
		XSSFWorkbook workbook = new XSSFWorkbook();
	System.out.println(new Date());
	
	String Formcode = "F0228";
	String Exporttype=".xlsx";
	String ExportName="NoonReport";
	try{
		List<Map<String, Object>> row = spcaReportDAO.noonReport(spcaReportBean);
			/*	List<Map<String, Object>> row = GeneralLedgerEntryDao.list(reffbean);*/
			
        String path=filePath;
        
        Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setColor(HSSFColor.WHITE.index);
		font1.setFontHeightInPoints((short) 10);
		
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Comic Sans MS");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setFontHeightInPoints((short) 10);
		
        XSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style13 = workbook.createCellStyle();
		my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style13.setAlignment(my_style13.ALIGN_CENTER);		
		HSSFWorkbook hwb = new HSSFWorkbook();
		HSSFPalette palette = hwb.getCustomPalette();

		HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

		short palIndex = myColor.getIndex();

		my_style13.setFillForegroundColor(palIndex);		
		my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
		
		XSSFCellStyle styAlgnLft = workbook.createCellStyle();
		styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
		
		XSSFCellStyle styAlgnRht = workbook.createCellStyle();
		styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
		styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
		styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
		
		/////////
		
		XSSFCellStyle totalStyle = workbook.createCellStyle();
		Font font3 = workbook.createFont();
		font3.setFontHeight( (short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints( (short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle totalStyle1 = workbook.createCellStyle();
		Font font4 = workbook.createFont();
		font4.setFontHeight( (short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints( (short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		
		/////////
		

		XSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setFont(font1);
		
		XSSFCellStyle my_style11 = workbook.createCellStyle();
		my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style11.setAlignment(my_style.ALIGN_CENTER);
		my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
	
		XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
		subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
		subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
		subHeaderStyle.setFont(font3);
		
		XSSFCellStyle my_style12 = workbook.createCellStyle();
		my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style12.setAlignment(my_style.ALIGN_CENTER);
		my_style12.setFillForegroundColor(HSSFColor.TAN.index);
		my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
	
		XSSFCellStyle my_style_sub = workbook.createCellStyle();
		my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style_sub.setAlignment(my_style.ALIGN_LEFT);
		my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
		my_style_sub.setFillPattern(my_style.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style10 = workbook.createCellStyle();
		my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
		my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		

		XSSFCellStyle my_style22 = workbook.createCellStyle();
		my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
		my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
		
		XSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style5.setFont(font2);
		
		XSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		XSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		int record1=0;
		
		XSSFSheet excelSheet1 = workbook.createSheet("Report");
	int gstHeaderSize=10;
		/*List<ReportHeaderBean> reportHeader = objWholeData.getLdeliveryOrderReportheaderlist();
		List<DeliveryOrderReport> reportList = objWholeData.getLsalesWiseReportlist();*/
		/*if(reportHeader!=null&&reportHeader.size()>0){
			gstHeaderSize=reportHeader.size();
		}*/
		
		
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		 
		Row rowSGST = excelSheet1.createRow(record1++);
		rowSGST.setHeight((short) 350);
		setExcelMainHeader1(excelSheet1, my_style,gstHeaderSize,"Noon Report");
		
		setListValues(excelSheet1, styAlgnLft,my_style1,my_style11,my_style12,styAlgnRht, row,my_style_sub,subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1);
		
		
		
		for (int i = 0; i < 20; i++) {
			excelSheet1.autoSizeColumn(i);
		}
		
		System.out.println("path"+path);
		
		String sFileUrl = writeExcel1(workbook, path,"NoonReport.xlsx");
	
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
		
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style,Integer size,String header) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	}
	
	private void setListValues(XSSFSheet excelSheet, XSSFCellStyle alignLeft,XSSFCellStyle my_style1, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
			 List<Map<String, Object>> reportHeader,XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1) {
						
					try {
						int rowCount = 6;
						String pod = "";
						int sl = 1;
						HashMap<String,String> tmpMap = new HashMap();
						HashMap<String,String> finalMap = new HashMap();
						Map<String, Object> mapfin = new HashMap<>(); 
						
						Row row1 = excelSheet.createRow((short) rowCount++);
						row1.setHeight((short) 350);
						
						row1 = excelSheet.createRow((short) rowCount++);
						Cell cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Vessel");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Voyage No.");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Direction");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Date");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Latitude");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Longitude");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Hours of Sea passage since last report");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Present speed (kts)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Average speed since last report (kts)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Distance covered since last noon (nm)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Total distance To Go (nm)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("HFO consumption (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("HFO ROB (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("MGO consumption (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("MGO ROB (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("LSMGO consumption (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("LSMGO ROB (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("True Wind direction");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Sea state");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Current direction (true)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Current speed (kts)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("ETA");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Next port");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("FW consumption (mt)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("FW Production (mt) ");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("FW ROB (mt) ");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Scavenge Press");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Scavenge Temp");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Fuel Index ECR");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Power ECR");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("CPP Pitch");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Slip");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("RPM");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Aux engine 1 running hours – cons – load (KW)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Aux engine 2 running hours – cons – load (KW)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Aux engine 3 running hours – cons – load (KW)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Aux engine 4 running hours – cons – load (KW)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Live Reefer (no.s)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Ballast (MT)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Cargo (MT)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Displacement (MT)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Draft Fwd  (m)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Draft  Aft (m)");
						
						row1 = excelSheet.createRow((short) rowCount++);
						cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(sl++);
						
						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue("Presently running AE at noon");
						
						int col = 2;
						for (Map<String, Object> map : reportHeader) {
							
							rowCount=7;
							if(excelSheet.getRow(rowCount) != null){
								row1 = excelSheet.getRow((short) rowCount++);
							}else{
								row1 = excelSheet.getRow((short) rowCount);	
							}
							row1.setHeight((short) 350);

							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("vessel").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("voyage").toString());

							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("direction").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("report_date").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("latitude").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("longitude").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("hrs_sea_pass_last_noon").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("present_speed").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("average_speed").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("distance_covered").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("distance_remaining").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("fo_consumption_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("fo_rob_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("mgo_consumption_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("mgo_rob_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("lsmgo_consumption_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("lsmgo_rob_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("wind_direction").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("sea_condition").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("current_direction").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("current_speed").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("eta_datetime").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("eta_next_port").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("fw_consumption_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("fw_production").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("fw_rob_in_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("scavenge_press_temp").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("scavenge_temp").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("fuel_index_ecr").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("power_ecr").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("cpp_pitch").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("slip").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("rpm").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("no_of_aux_engine_hrs_first").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("no_of_aux_engine_hrs_second").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("no_of_aux_engine_hrs_third").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("no_of_aux_engine_hrs_fourth").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("live_reefer").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("ballast_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("cargo_mt").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("displacement").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("draft_fwd").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("draft_aft").toString());
							
							row1 = excelSheet.getRow((short) rowCount++);
							cell1 = row1.createCell((short) col);
							cell1.setCellStyle(my_style2);
							cell1.setCellValue(map.get("running_ae").toString()); 

							col++;
						}
						
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
	
	private String writeExcel1(XSSFWorkbook myWorkBook, String path,String fileName) {

    	String sOutFile = path +"/"+ fileName;
		//String sOutFile = path + "Query.xls";
		
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url =sOutFile;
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
}
