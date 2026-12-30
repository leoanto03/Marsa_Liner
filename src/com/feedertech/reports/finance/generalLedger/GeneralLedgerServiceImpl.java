package com.feedertech.reports.finance.generalLedger;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceBean;
import com.feedertech.reports.finance.trialbalance.TrialBalanceDAO;

import jxl.write.WriteException;

@Service
public class GeneralLedgerServiceImpl implements GeneralLedgerService {

	@Autowired
	GeneralLedgerDao objGeneralLedgerDao;
	
	@Autowired
	TrialBalanceDAO objTrialBalanceDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<GeneralLedgerBean> getGeneralLedgerReport(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getGeneralLedgerReport(objGeneralLedgerBean);
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerReportCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getGeneralLedgerReportCurrBased(objGeneralLedgerBean);
	}

	@Override
	public List<GeneralLedgerBean> getGeneralLedgerAHLevel(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getGeneralLedgerAHLevel(objGeneralLedgerBean);
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerAHLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getGeneralLedgerAHLevelCurrBased(objGeneralLedgerBean);
	}

	@Override
	public List<GeneralLedgerBean> getGLTransactionLevel(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getGLTransactionLevel(objGeneralLedgerBean);
	}
	
	@Override
	public List<GeneralLedgerBean> getGLTransactionLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getGLTransactionLevelCurrBased(objGeneralLedgerBean);
	}

	@Override
	public List<SelectivityBean> getGroupHeadList() {
		return objGeneralLedgerDao.getGroupHeadList();
	}
	
	@Override
	public List<SelectivityBean> getActivitytype() {
		return objGeneralLedgerDao.getActivitytype();
	}
	
	@Override
	public List<SelectivityBean> getVoyageList(String activityCode) {
		return objGeneralLedgerDao.getVoyageList(activityCode);
	}
	
	@Override
	public List<SelectivityBean> getVesselList(String activityCode) {
		return objGeneralLedgerDao.getVesselList(activityCode);
	}
	
	@Override
	public List<SelectivityBean> getSectorList(String activityCode) {
		return objGeneralLedgerDao.getSectorList(activityCode);
	}
	
	//account head
	@Override
	public String exportGeneralLedgerExcel(String sFilePath, GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getConsolidatedGeneralLedgerList(objGeneralLedgerBean);
		
		String exportedFileName = "";
		
		String Formcode = "F0298";
		String Exporttype=".xls";
		String ExportName="GeneralLedger";
		
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			String activityname;
			String activitycode=objGeneralLedgerBean.getActivityCode();
			activityname=objGeneralLedgerDao.getactivityname(activitycode);
			objGeneralLedgerBean.setActivityname(activityname);
		}
		try {


			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			XSSFColor babyPinkColor = new XSSFColor(
			        new byte[]{(byte)244, (byte)194, (byte)194}
			);
			
			
			//HSSFWorkbook workbook = new HSSFWorkbook();
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(IndexedColors.BLACK.getIndex());
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			
			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			// Baby-pink background
			my_style1.setFillForegroundColor(babyPinkColor);
			my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			DataFormat dataFormat = workbook.createDataFormat();
			my_style1.setDataFormat(dataFormat.getFormat("#,##0.00"));
			
			// Black bold header text
			XSSFFont font1 = (XSSFFont) workbook.createFont();
			font1.setFontHeightInPoints((short) 10);
			font1.setFontName("Arial");
			font1.setColor(IndexedColors.BLACK.getIndex());
			font1.setBold(true);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
            DataFormat NumFormat = workbook.createDataFormat();
            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
            usdFormat.cloneStyleFrom(my_style2); // Copy existing style
            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
            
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
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
			
			SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
            excelSheet1.protectSheet("password");
            workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), XSSFWorkbook.SHEET_STATE_HIDDEN);
			
			
			//HSSFSheet excelSheet =  workbook.createSheet("General Ledger");

            String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

            
			// set main header
			setExcelMainHeaderByAccountHead(excelSheet, my_style,objGeneralLedgerBean,companyName);

			// set header
			setExcelHeaderByAccountHead(excelSheet, excelSheet1,my_style1,objGeneralLedgerBean);


			// Default column widths
			for (int i = 0; i < 27; i++) {
			    excelSheet.setColumnWidth(i, 6000);
			    excelSheet1.setColumnWidth(i, 6000);
			}

			// Freeze row 1–3
			excelSheet.createFreezePane(0, 3);

			// AutoFilter on Row 3 (index 2)
			Row headerRow = excelSheet.getRow(2);
			if (headerRow != null) {
			    int lastColumn = headerRow.getLastCellNum() - 1;
			    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
			}
			
			// set Data
			setExcelRowsByAccountHead(workbook,excelSheet,objGeneralLedgerBean,lGeneralLedgerList, my_style1, usdFormat, my_style3,cellDateStyle);

			excelSheet.setColumnWidth(15, 5000); // Adjust width for TC Debit
			excelSheet.setColumnWidth(16, 5000); // Adjust width for BC Debit
			excelSheet.setColumnWidth(17, 5000); // Adjust width for TC Credit
			excelSheet.setColumnWidth(18, 5000); 

			// export excell
			exportedFileName = writeExcel(workbook, sFilePath);
			
			/*if (lGeneralLedgerList.size() > 0) {
				String fName = "/GeneralLedger.xlsx";
				String fileName = sFilePath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Company","Company Name","Main Account code","Main Account name",
							"Sub Account code","Sub Account name","Transaction NO","Transaction Date","Party Inv No.","Narration","Currency",
							"Exchange Rate","TC Debit","BcDebit","TcCredit","BcCredit","Posted By","Vessel","Voyage","Status","Allocated to");
					Context context = new Context();
					context.putVar("subLedger", lGeneralLedgerList);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, lGeneralLedgerList, "companyCode,companyName,accountHeadCode,accountHeadName,"+
					"subAccountCode,subAccountName,transactionNo,transactionDateFormat,partyInvoiceNo,narration,currency,exchangeRate,"
					+ "tcDebit,bcDebit,tcCredit,bcCredit,createdBy,vesselCode,voyageCode,allocationStatus,allocatedTo", os);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}*/
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0298","","EXPORT BY ACCOUNT CODE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}catch (Exception e) {
			e.printStackTrace();
		}	
		return exportedFileName;
	}
	
	@Override
	public String exportGeneralLedgerExcelCurrBased(String sFilePath, GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getConsolidatedGeneralLedgerList(objGeneralLedgerBean);
		
		String exportedFileName = "";
		
		String Formcode = "F0298";
		String Exporttype=".xls";
		String ExportName="GeneralLedger";
		
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			String activityname;
			String activitycode=objGeneralLedgerBean.getActivityCode();
			activityname=objGeneralLedgerDao.getactivityname(activitycode);
			objGeneralLedgerBean.setActivityname(activityname);
		}
		try {


			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			XSSFColor babyPinkColor = new XSSFColor(
			        new byte[]{(byte)244, (byte)194, (byte)194}
			);
			
			
			//HSSFWorkbook workbook = new HSSFWorkbook();
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(IndexedColors.BLACK.getIndex());
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			
			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			// Baby-pink background
			my_style1.setFillForegroundColor(babyPinkColor);
			my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			DataFormat dataFormat = workbook.createDataFormat();
			my_style1.setDataFormat(dataFormat.getFormat("#,##0.00"));
			
			// Black bold header text
			XSSFFont font1 = (XSSFFont) workbook.createFont();
			font1.setFontHeightInPoints((short) 10);
			font1.setFontName("Arial");
			font1.setColor(IndexedColors.BLACK.getIndex());
			font1.setBold(true);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
            DataFormat NumFormat = workbook.createDataFormat();
            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
            usdFormat.cloneStyleFrom(my_style2); // Copy existing style
            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
            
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
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
			
			SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
            excelSheet1.protectSheet("password");
            workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), XSSFWorkbook.SHEET_STATE_HIDDEN);
			
			
			//HSSFSheet excelSheet =  workbook.createSheet("General Ledger");

            String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

            
			// set main header
			setExcelMainHeaderByAccountHeadCurrBased(excelSheet, my_style,objGeneralLedgerBean,companyName);

			// set header
			setExcelHeaderByAccountHeadCurrBased(excelSheet, excelSheet1,my_style1,objGeneralLedgerBean);


			// Default column widths
			for (int i = 0; i < 27; i++) {
			    excelSheet.setColumnWidth(i, 6000);
			    excelSheet1.setColumnWidth(i, 6000);
			}

			// Freeze row 1–3
			excelSheet.createFreezePane(0, 3);

			// AutoFilter on Row 3 (index 2)
			Row headerRow = excelSheet.getRow(2);
			if (headerRow != null) {
			    int lastColumn = headerRow.getLastCellNum() - 1;
			    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
			}
			
			// set Data
			setExcelRowsByAccountHeadCurrBased(workbook,excelSheet,objGeneralLedgerBean,lGeneralLedgerList, my_style1, usdFormat, my_style3,cellDateStyle);

			excelSheet.setColumnWidth(15, 5000); // Adjust width for TC Debit
			excelSheet.setColumnWidth(16, 5000); // Adjust width for BC Debit
			excelSheet.setColumnWidth(17, 5000); // Adjust width for TC Credit
			excelSheet.setColumnWidth(18, 5000); 

			// export excell
			exportedFileName = writeExcel(workbook, sFilePath);
			
			/*if (lGeneralLedgerList.size() > 0) {
				String fName = "/GeneralLedger.xlsx";
				String fileName = sFilePath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Company","Company Name","Main Account code","Main Account name",
							"Sub Account code","Sub Account name","Transaction NO","Transaction Date","Party Inv No.","Narration","Currency",
							"Exchange Rate","TC Debit","BcDebit","TcCredit","BcCredit","Posted By","Vessel","Voyage","Status","Allocated to");
					Context context = new Context();
					context.putVar("subLedger", lGeneralLedgerList);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, lGeneralLedgerList, "companyCode,companyName,accountHeadCode,accountHeadName,"+
					"subAccountCode,subAccountName,transactionNo,transactionDateFormat,partyInvoiceNo,narration,currency,exchangeRate,"
					+ "tcDebit,bcDebit,tcCredit,bcCredit,createdBy,vesselCode,voyageCode,allocationStatus,allocatedTo", os);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}*/
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0298","","EXPORT BY ACCOUNT CODE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}catch (Exception e) {
			e.printStackTrace();
		}	
		return exportedFileName;
	}

	public void setExcelMainHeaderByAccountHead(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean,String CompanyName) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 33));
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 33));
		}
		Cell cell = row.createCell(0);
		cell.setCellValue("General Ledger "+ CompanyName + " " +objGeneralLedgerBean.getFromDate().trim()+" - "+objGeneralLedgerBean.getToDate());
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderByAccountHeadCurrBased(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean,String CompanyName) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 31));
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 31));
		}
		Cell cell = row.createCell( 0);
		cell.setCellValue("General Ledger (Currency Based) " +objGeneralLedgerBean.getCurrencyType() +" "+ CompanyName + " " +objGeneralLedgerBean.getFromDate().trim()+" - "+objGeneralLedgerBean.getToDate());
		cell.setCellStyle(my_style);
	}
	
	public void setExcelHeaderByAccountHead(SXSSFSheet excelSheet, SXSSFSheet excelSheet1, XSSFCellStyle my_style1,GeneralLedgerBean objGeneralLedgerBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			Row row = excelSheet.createRow( 2);
			row.setHeight( (short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");
			
			

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ledger Number");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Company");
			
			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Company Name");
			
			Cell subGrp = row.createCell(4);
			subGrp.setCellStyle(my_style1);
			subGrp.setCellValue("Sub Group Code");
			
			Cell subGrpAcc = row.createCell(5);
			subGrpAcc.setCellStyle(my_style1);
			subGrpAcc.setCellValue("Sub Group Account Name");
			
			Cell cell4 = row.createCell(6);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Main Account code");

			Cell cell5 = row.createCell(7);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Main Account name");

			Cell cell6 = row.createCell(8);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Sub Account code");

			Cell cell7 = row.createCell(9);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Sub Account Name");

			Cell cell8 = row.createCell(10);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Transaction No");
			
			Cell cell76 = row.createCell(11);
			cell76.setCellStyle(my_style1);
			cell76.setCellValue("Intra Company Voucher No");

			Cell cell9 = row.createCell(12);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Transaction Dt");
			
			Cell cell10 = row.createCell(13);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Party Inv No");
			
			Cell cell11 = row.createCell(14);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Narration");

			Cell cell12 = row.createCell(15);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Currency");

			Cell cell13 = row.createCell(16);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Ex Rate");

			Cell cell14 = row.createCell(17);
			cell14.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell14.setCellValue("Debit(MYR)");
			}else{
			cell14.setCellValue("TC Debit");
			}
			
			Cell cell15 = row.createCell(18);
			cell15.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell15.setCellValue("Debit(USD)");
			}else{
				cell15.setCellValue("BC Debit");				
			}
			
			Cell cell16 = row.createCell(19);
			cell16.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell16.setCellValue("Credit(MYR)");
			}else{
			cell16.setCellValue("TC Credit");
			}
			
			Cell cell17 = row.createCell(20);
			cell17.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
			cell17.setCellValue("Credit(USD)");
			}else{
				cell17.setCellValue("BC Credit");	
			}
			
			Cell cell18 = row.createCell(21);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Vessel");

			Cell cell19 = row.createCell(22);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("Voyage");
			

			
			Cell cell20 = row.createCell(23);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("Service");
			
			Cell cell21 = row.createCell(24);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Status");
			
			
			Cell cell22 = row.createCell(25);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Allocated To");
			
			Cell cell2122 = row.createCell(26);
			cell2122.setCellStyle(my_style1);
			cell2122.setCellValue("Allocated To2");
			
			Cell lgDate = row.createCell(27);
			lgDate.setCellStyle(my_style1);
			lgDate.setCellValue("Ledger Date");
			
			Cell cell23 = row.createCell(28);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("Posted By");
			
			Cell supCode = row.createCell(29);
			supCode.setCellStyle(my_style1);
			supCode.setCellValue("Supplier Code");
			
			Cell supName = row.createCell(30);
			supName.setCellStyle(my_style1);
			supName.setCellValue("Supplier Name");
			
			Cell pol = row.createCell(31);
			pol.setCellStyle(my_style1);
			pol.setCellValue("POL");
			
			Cell pod = row.createCell(32);
			pod.setCellStyle(my_style1);
			pod.setCellValue("POD");
			
			Cell pot = row.createCell(33);
			pot.setCellStyle(my_style1);
			pot.setCellValue("POT");
			
			if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			Cell cell24 = row.createCell(35);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("Activity Type");
			
//			Cell cell25 = row.createCell(34);
//			cell25.setCellStyle(my_style1);
//			cell25.setCellValue("Nature");
			}
			
//			Cell cell24 = row.createCell(34);
//			cell24.setCellStyle(my_style1);
//			cell24.setCellValue("Nature");
			
			
			// Second Sheet
			
						Row row1 = excelSheet1.createRow((short) 2);
						row1.setHeight((short) 350);
						
						Cell cellOne = row1.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");
						
						Cell cellTwo = row1.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());
						
						Row row2 = excelSheet1.createRow((short) 3);
						row2.setHeight((short) 350);
						
						Cell cellThree = row2.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");
						
						Cell cellFour = row2.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());
						
						Row row3 = excelSheet1.createRow((short) 4);
						row3.setHeight((short) 350);
						
						Cell cellFive = row3.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");
						
						Cell cellSix = row3.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());
						
						Row row4 = excelSheet1.createRow((short) 5);
						row4.setHeight((short) 350);
						
						Cell cellSeven = row4.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DOWNLOADED USER");
						
						Cell cellEight = row4.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());
						
						Row row5 = excelSheet1.createRow((short) 6);
						row5.setHeight((short) 350);
						
						Cell cellNine = row5.createCell(2);
						cellNine.setCellStyle(my_style1);
						cellNine.setCellValue("EXPORTED TIME");
						
						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
						LocalDateTime now = LocalDateTime.now();
						
						Cell cellTen = row5.createCell(3);
						cellTen.setCellStyle(my_style1);
						cellTen.setCellValue(dtf.format(now));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderByAccountHeadCurrBased(SXSSFSheet excelSheet, SXSSFSheet excelSheet1,
	        XSSFCellStyle my_style1, GeneralLedgerBean objGeneralLedgerBean) {

	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {

	        String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        // Currency Type
	        String currencyType = objGeneralLedgerBean.getCurrencyType(); // USD / TC / AED / LOCAL

	        Row row = excelSheet.createRow(2);
	        row.setHeight((short) 350);

	        Cell cell0 = row.createCell(0);
	        cell0.setCellStyle(my_style1);
	        cell0.setCellValue("Sl #");

	        Cell cell1 = row.createCell(1);
	        cell1.setCellStyle(my_style1);
	        cell1.setCellValue("Ledger Number");

	        Cell cell2 = row.createCell(2);
	        cell2.setCellStyle(my_style1);
	        cell2.setCellValue("Company");

	        Cell cell3 = row.createCell(3);
	        cell3.setCellStyle(my_style1);
	        cell3.setCellValue("Company Name");

	        Cell subGrp = row.createCell(4);
	        subGrp.setCellStyle(my_style1);
	        subGrp.setCellValue("Sub Group Code");

	        Cell subGrpAcc = row.createCell(5);
	        subGrpAcc.setCellStyle(my_style1);
	        subGrpAcc.setCellValue("Sub Group Account Name");

	        Cell cell4 = row.createCell(6);
	        cell4.setCellStyle(my_style1);
	        cell4.setCellValue("Main Account code");

	        Cell cell5 = row.createCell(7);
	        cell5.setCellStyle(my_style1);
	        cell5.setCellValue("Main Account name");

	        Cell cell6 = row.createCell(8);
	        cell6.setCellStyle(my_style1);
	        cell6.setCellValue("Sub Account code");

	        Cell cell7 = row.createCell(9);
	        cell7.setCellStyle(my_style1);
	        cell7.setCellValue("Sub Account Name");

	        Cell cell8 = row.createCell(10);
	        cell8.setCellStyle(my_style1);
	        cell8.setCellValue("Transaction No");

	        Cell cell76 = row.createCell(11);
	        cell76.setCellStyle(my_style1);
	        cell76.setCellValue("Intra Company Voucher No");

	        Cell cell9 = row.createCell(12);
	        cell9.setCellStyle(my_style1);
	        cell9.setCellValue("Transaction Dt");

	        Cell cell10 = row.createCell(13);
	        cell10.setCellStyle(my_style1);
	        cell10.setCellValue("Party Inv No");

	        Cell cell11 = row.createCell(14);
	        cell11.setCellStyle(my_style1);
	        cell11.setCellValue("Narration");

	        Cell cell12 = row.createCell(15);
	        cell12.setCellStyle(my_style1);
	        cell12.setCellValue("Currency");

	        Cell cell13 = row.createCell(16);
	        cell13.setCellStyle(my_style1);
	        cell13.setCellValue("Ex Rate");

	        // ---------------- AMOUNT COLS (ONLY 2) ----------------
	        Cell debitCell = row.createCell(17);
	        debitCell.setCellStyle(my_style1);

	        Cell creditCell = row.createCell(18);
	        creditCell.setCellStyle(my_style1);

	        if ("USD".equalsIgnoreCase(currencyType)) {
	            debitCell.setCellValue("Debit USD");
	            creditCell.setCellValue("Credit USD");
	        } else if ("TC".equalsIgnoreCase(currencyType)) {
	            debitCell.setCellValue("Debit TC");
	            creditCell.setCellValue("Credit TC");
	        } else if ("AED".equalsIgnoreCase(currencyType)) {
	            debitCell.setCellValue("Debit AED");
	            creditCell.setCellValue("Credit AED");
	        } else {
	            debitCell.setCellValue("Debit");
	            creditCell.setCellValue("Credit");
	        }

	        // ---------------- SHIFTED COLUMNS ----------------
	        Cell cell18 = row.createCell(19);
	        cell18.setCellStyle(my_style1);
	        cell18.setCellValue("Vessel");

	        Cell cell19 = row.createCell(20);
	        cell19.setCellStyle(my_style1);
	        cell19.setCellValue("Voyage");

	        Cell cell20 = row.createCell(21);
	        cell20.setCellStyle(my_style1);
	        cell20.setCellValue("Service");

	        Cell cell21 = row.createCell(22);
	        cell21.setCellStyle(my_style1);
	        cell21.setCellValue("Status");

	        Cell cell22 = row.createCell(23);
	        cell22.setCellStyle(my_style1);
	        cell22.setCellValue("Allocated To");

	        Cell cell2122 = row.createCell(24);
	        cell2122.setCellStyle(my_style1);
	        cell2122.setCellValue("Allocated To2");

	        Cell lgDate = row.createCell(25);
	        lgDate.setCellStyle(my_style1);
	        lgDate.setCellValue("Ledger Date");

	        Cell cell23 = row.createCell(26);
	        cell23.setCellStyle(my_style1);
	        cell23.setCellValue("Posted By");

	        Cell supCode = row.createCell(27);
	        supCode.setCellStyle(my_style1);
	        supCode.setCellValue("Supplier Code");

	        Cell supName = row.createCell(28);
	        supName.setCellStyle(my_style1);
	        supName.setCellValue("Supplier Name");

	        Cell pol = row.createCell(29);
	        pol.setCellStyle(my_style1);
	        pol.setCellValue("POL");

	        Cell pod = row.createCell(30);
	        pod.setCellStyle(my_style1);
	        pod.setCellValue("POD");

	        Cell pot = row.createCell(31);
	        pot.setCellStyle(my_style1);
	        pot.setCellValue("POT");

//	        // Nature always
//	        Cell cellNature = row.createCell(32);
//	        cellNature.setCellStyle(my_style1);
//	        cellNature.setCellValue("Nature");

	        // Activity optional
	        if (objGeneralLedgerBean.getActivityCode() != null && !"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())) {
	            Cell cellActivity = row.createCell(33);
	            cellActivity.setCellStyle(my_style1);
	            cellActivity.setCellValue("Activity Type");
	        }

	        // ---------------- Second Sheet ----------------
	        Row row1 = excelSheet1.createRow((short) 2);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

	        Row row2 = excelSheet1.createRow((short) 3);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

	        Row row3 = excelSheet1.createRow((short) 4);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet1.createRow((short) 5);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DOWNLOADED USER");

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

	        Row row5 = excelSheet1.createRow((short) 6);
	        row5.setHeight((short) 350);

	        Cell cellNine = row5.createCell(2);
	        cellNine.setCellStyle(my_style1);
	        cellNine.setCellValue("EXPORTED TIME");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellTen = row5.createCell(3);
	        cellTen.setCellStyle(my_style1);
	        cellTen.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public void setExcelRowsByAccountHead(SXSSFWorkbook workbook,SXSSFSheet excelSheet,GeneralLedgerBean objbean, List<GeneralLedgerBean> lGeneralLedgerList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, CellStyle cellDateStyle) {
		int record = 3, sno = 1;

		double dTotalTCDebitAmt = 0.0, dTotalTCCreditAmt = 0.0;
		double dTotalBCDebitAmt = 0.0, dTotalBCCreditAmt = 0.0;
		try {
			String companyCodes[] = objbean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {
				Row row = excelSheet.createRow(record++);
				row.setHeight( (short)  350);
				

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell109 = row.createCell(1);
				cell109.setCellStyle(my_style2);
				cell109.setCellValue(objGeneralLedgerBean.getLedgerNo());
				
				
				
				Cell cell1 = row.createCell(2);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyCode()));
				
				Cell cell2 = row.createCell(3);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyName()));

				Cell subGrp = row.createCell(4);
				subGrp.setCellStyle(my_style2);
				subGrp.setCellValue(objGeneralLedgerBean.getSub_group_code());
				
				Cell subGrpAcc = row.createCell(5);
				subGrpAcc.setCellStyle(my_style2);
				subGrpAcc.setCellValue(objGeneralLedgerBean.getSub_group_acct_name());
				
				Cell cell3 = row.createCell(6);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadCode()));

				Cell cell4 = row.createCell(7);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadName()));

				Cell cell5 = row.createCell(8);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountCode()));

				Cell cell6 = row.createCell(9);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountName()));

				Cell cell7 = row.createCell(10);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionNo()));
				
				Cell cell74 = row.createCell(11);
				cell74.setCellStyle(my_style2);
				cell74.setCellValue(checkNullValue(objGeneralLedgerBean.getVoucherNo()));

				/*Cell cell8 = row.createCell(8);
				cell8.setCellStyle(cellDateStyle);
				DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
				Date date = format.parse(objGeneralLedgerBean.getTransactionDate());
				cell8.setCellValue(date);*/
				
				DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
				Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDate()));
				Cell cell8 = row.createCell(12);
				cell8.setCellStyle(dateCellStyle2);
				cell8.setCellValue(date);	
				
				Cell cell9 = row.createCell(13);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getPartyInvoiceNo()));
				
				Cell cell10 = row.createCell(14);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));
				
				Cell cell11 = row.createCell(15);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(checkNullValue(objGeneralLedgerBean.getCurrency()));
				
				Cell cell12 = row.createCell(16);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(objGeneralLedgerBean.getExchangeRate());
				
				
				Cell cell13 = row.createCell(17);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(objGeneralLedgerBean.getTcDebit());
			
				Cell cell14 = row.createCell(18);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(objGeneralLedgerBean.getBcDebit());
				
				Cell cell15 = row.createCell(19);
				cell15.setCellStyle(my_style2);
				cell15.setCellValue(objGeneralLedgerBean.getTcCredit());
				
				Cell cell16 = row.createCell(20);
				cell16.setCellStyle(my_style2);
				cell16.setCellValue(objGeneralLedgerBean.getBcCredit());
				
				Cell cell17 = row.createCell(21);
				cell17.setCellStyle(my_style2);
				cell17.setCellValue(objGeneralLedgerBean.getVesselCode());
				
				Cell cell18 = row.createCell(22);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(objGeneralLedgerBean.getVoyageCode());
				
				Cell cell19 = row.createCell(23);
				cell19.setCellStyle(my_style2);
				cell19.setCellValue(objGeneralLedgerBean.getSectorCode());
				
				Cell cell20 = row.createCell(24);
				cell20.setCellStyle(my_style2);
				cell20.setCellValue(objGeneralLedgerBean.getAllocationStatus());
				
				Cell cell21 = row.createCell(25);
				cell21.setCellStyle(my_style2);
				cell21.setCellValue(objGeneralLedgerBean.getAllocatedTo());
				
				
				Cell cell212 = row.createCell(26);
				cell212.setCellStyle(my_style2);
				cell212.setCellValue(objGeneralLedgerBean.getAllocatedTo2());
				
				Cell lgDate = row.createCell(27);
				lgDate.setCellStyle(my_style2);
				lgDate.setCellValue(objGeneralLedgerBean.getLedgerDate());

				Cell cell22 = row.createCell(28);
				cell22.setCellStyle(my_style2);
				cell22.setCellValue(objGeneralLedgerBean.getCreatedBy());
				
				Cell supCode = row.createCell(29);
				supCode.setCellStyle(my_style2);
				supCode.setCellValue(objGeneralLedgerBean.getSupplier_code());
				
				Cell supName = row.createCell(30);
				supName.setCellStyle(my_style2);
				supName.setCellValue(objGeneralLedgerBean.getSupplier_name());
				
				Cell pol = row.createCell(31);
				pol.setCellStyle(my_style2);
				pol.setCellValue(objGeneralLedgerBean.getPol());
				
				Cell pod = row.createCell(32);
				pod.setCellStyle(my_style2);
				pod.setCellValue(objGeneralLedgerBean.getPod());
				
				Cell pot = row.createCell(33);
				pot.setCellStyle(my_style2);
				pot.setCellValue(objGeneralLedgerBean.getPot());
				
				if(objbean.getActivityCode()!=null&&!"".equalsIgnoreCase(objbean.getActivityCode())){
					Cell cell24 = row.createCell(35);
					cell24.setCellStyle(my_style2);
					cell24.setCellValue(checkNullValue(objbean.getActivityname()));
					
//					Cell cell25 = row.createCell(34);
//					cell25.setCellStyle(my_style2);
//					cell25.setCellValue(objGeneralLedgerBean.getTradeflag());
					}
				
//				Cell cell24 = row.createCell(34);
//				cell24.setCellStyle(my_style2);
//				cell24.setCellValue(objGeneralLedgerBean.getTradeflag());
				

				dTotalBCCreditAmt = dTotalBCCreditAmt + objGeneralLedgerBean.getBcCredit();
				dTotalTCDebitAmt = dTotalTCDebitAmt + objGeneralLedgerBean.getTcDebit();
				dTotalBCDebitAmt = dTotalBCDebitAmt + objGeneralLedgerBean.getBcDebit();
				dTotalTCCreditAmt = dTotalTCCreditAmt + objGeneralLedgerBean.getTcCredit();
			}

			// Create total row
			Row rowTotal = excelSheet.createRow( record++);
			rowTotal.setHeight( (short)  350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);
			rowTotal.createCell(7).setCellStyle(my_style1);
			rowTotal.createCell(8).setCellStyle(my_style1);
			rowTotal.createCell(9).setCellStyle(my_style1);
			rowTotal.createCell(10).setCellStyle(my_style1);
			rowTotal.createCell(11).setCellStyle(my_style1);
			rowTotal.createCell(12).setCellStyle(my_style1);
			rowTotal.createCell(13).setCellStyle(my_style1);
			rowTotal.createCell(14).setCellStyle(my_style1);
			rowTotal.createCell(15).setCellStyle(my_style1);
			rowTotal.createCell(16).setCellStyle(my_style1);
			
			
			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellahTcdbt13 = rowTotal.createCell(17);
			cellahTcdbt13.setCellStyle(my_style1);
			cellahTcdbt13.setCellValue(dTotalTCDebitAmt);
			
			Cell cellahBcdbt14 = rowTotal.createCell(18);
			cellahBcdbt14.setCellStyle(my_style1);
			cellahBcdbt14.setCellValue(dTotalBCDebitAmt);

			Cell cellahTcCrdt15 = rowTotal.createCell(19);
			cellahTcCrdt15.setCellStyle(my_style1);
			cellahTcCrdt15.setCellValue(dTotalTCCreditAmt);
			
			Cell cellahBcCrdt16 = rowTotal.createCell(20);
			cellahBcCrdt16.setCellStyle(my_style1);
			cellahBcCrdt16.setCellValue(dTotalBCCreditAmt);
			
//			rowTotal.createCell(18).setCellStyle(my_style1);
			rowTotal.createCell(21).setCellStyle(my_style1);
			rowTotal.createCell(22).setCellStyle(my_style1);
			rowTotal.createCell(23).setCellStyle(my_style1);
			rowTotal.createCell(24).setCellStyle(my_style1);
			rowTotal.createCell(25).setCellStyle(my_style1);

			rowTotal.createCell(26).setCellStyle(my_style1);
			rowTotal.createCell(27).setCellStyle(my_style1);
			if(objbean.getActivityCode()!=null&&!"".equalsIgnoreCase(objbean.getActivityCode())){
			rowTotal.createCell(28).setCellStyle(my_style1);
			rowTotal.createCell(29).setCellStyle(my_style1);
			}
			rowTotal.createCell(28).setCellStyle(my_style1);
			rowTotal.createCell(29).setCellStyle(my_style1);
			rowTotal.createCell(30).setCellStyle(my_style1);
			rowTotal.createCell(31).setCellStyle(my_style1);
			rowTotal.createCell(32).setCellStyle(my_style1);
			rowTotal.createCell(33).setCellStyle(my_style1);
			//rowTotal.createCell(34).setCellStyle(my_style1);
			// ADDITIONAL CHANGES
			
						record = record + 2;
						
						Row row1 = excelSheet.createRow((short) record++);
						row1.setHeight((short) 350);

						Cell cellOne = row1.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");

						Cell cellTwo = row1.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objbean.getFromDate().trim());

						Row row2 = excelSheet.createRow((short) record++);
						row2.setHeight((short) 350);

						Cell cellThree = row2.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");

						Cell cellFour = row2.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objbean.getToDate().trim());

						Row row3 = excelSheet.createRow((short) record++);
						row3.setHeight((short) 350);

						Cell cellFive = row3.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");

						Cell cellSix = row3.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());
						
						Row row4 = excelSheet.createRow((short) record++);
						row4.setHeight((short) 350);

						Cell cellSeven = row4.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DATE TAKEN");

						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
						LocalDateTime now = LocalDateTime.now();

						Cell cellEight = row4.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(dtf.format(now));
						
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsByAccountHeadCurrBased(SXSSFWorkbook workbook, SXSSFSheet excelSheet,
	        GeneralLedgerBean objbean, List<GeneralLedgerBean> lGeneralLedgerList,
	        XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3, CellStyle cellDateStyle) {

	    int record = 3, sno = 1;

	    double dTotalDebitAmt = 0.0;
	    double dTotalCreditAmt = 0.0;

	    try {

	        String currencyType = objbean.getCurrencyType(); // USD / TC / AED / LOCAL

	        String companyCodes[] = objbean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        CreationHelper createHelper = workbook.getCreationHelper();
	        CellStyle dateCellStyle2 = workbook.createCellStyle();
	        dateCellStyle2.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
	        dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

	        for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {

	            Row row = excelSheet.createRow(record++);
	            row.setHeight((short) 350);

	            Cell cell0 = row.createCell(0);
	            cell0.setCellStyle(my_style2);
	            cell0.setCellValue(sno++);

	            Cell cell109 = row.createCell(1);
	            cell109.setCellStyle(my_style2);
	            cell109.setCellValue(objGeneralLedgerBean.getLedgerNo());

	            Cell cell1 = row.createCell(2);
	            cell1.setCellStyle(my_style2);
	            cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyCode()));

	            Cell cell2 = row.createCell(3);
	            cell2.setCellStyle(my_style2);
	            cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyName()));

	            Cell subGrp = row.createCell(4);
	            subGrp.setCellStyle(my_style2);
	            subGrp.setCellValue(objGeneralLedgerBean.getSub_group_code());

	            Cell subGrpAcc = row.createCell(5);
	            subGrpAcc.setCellStyle(my_style2);
	            subGrpAcc.setCellValue(objGeneralLedgerBean.getSub_group_acct_name());

	            Cell cell3 = row.createCell(6);
	            cell3.setCellStyle(my_style2);
	            cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadCode()));

	            Cell cell4 = row.createCell(7);
	            cell4.setCellStyle(my_style2);
	            cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadName()));

	            Cell cell5 = row.createCell(8);
	            cell5.setCellStyle(my_style2);
	            cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountCode()));

	            Cell cell6 = row.createCell(9);
	            cell6.setCellStyle(my_style2);
	            cell6.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountName()));

	            Cell cell7 = row.createCell(10);
	            cell7.setCellStyle(my_style2);
	            cell7.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionNo()));

	            Cell cell74 = row.createCell(11);
	            cell74.setCellStyle(my_style2);
	            cell74.setCellValue(checkNullValue(objGeneralLedgerBean.getVoucherNo()));

	            DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	            Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDate()));

	            Cell cell8 = row.createCell(12);
	            cell8.setCellStyle(dateCellStyle2);
	            cell8.setCellValue(date);

	            Cell cell9 = row.createCell(13);
	            cell9.setCellStyle(my_style2);
	            cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getPartyInvoiceNo()));

	            Cell cell10 = row.createCell(14);
	            cell10.setCellStyle(my_style2);
	            cell10.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));

	            Cell cell11 = row.createCell(15);
	            cell11.setCellStyle(my_style2);
	            cell11.setCellValue(checkNullValue(objGeneralLedgerBean.getCurrency()));

	            Cell cell12 = row.createCell(16);
	            cell12.setCellStyle(my_style2);
	            cell12.setCellValue(objGeneralLedgerBean.getExchangeRate());

	            // ---------------- AMOUNT COLS (ONLY 2) ----------------
	            Cell debitCell = row.createCell(17);
	            debitCell.setCellStyle(my_style2);

	            Cell creditCell = row.createCell(18);
	            creditCell.setCellStyle(my_style2);

	            double debitVal = 0.0;
	            double creditVal = 0.0;

	            if ("USD".equalsIgnoreCase(currencyType)) {
	                debitVal = objGeneralLedgerBean.getBcDebit();
	                creditVal = objGeneralLedgerBean.getBcCredit();
	            }
	            else if ("TC".equalsIgnoreCase(currencyType)) {
	                debitVal = objGeneralLedgerBean.getTcDebit();
	                creditVal = objGeneralLedgerBean.getTcCredit();
	            }
	            else if ("AED".equalsIgnoreCase(currencyType)) {
	                debitVal = objGeneralLedgerBean.getLocalDebit();
	                creditVal = objGeneralLedgerBean.getLocalCredit();
	            }
	            

	            debitCell.setCellValue(debitVal);
	            creditCell.setCellValue(creditVal);

	            // totals
	            dTotalDebitAmt += debitVal;
	            dTotalCreditAmt += creditVal;

	            // ---------------- SHIFTED COLUMNS ----------------
	            Cell cell17 = row.createCell(19);
	            cell17.setCellStyle(my_style2);
	            cell17.setCellValue(objGeneralLedgerBean.getVesselCode());

	            Cell cell18 = row.createCell(20);
	            cell18.setCellStyle(my_style2);
	            cell18.setCellValue(objGeneralLedgerBean.getVoyageCode());

	            Cell cell19 = row.createCell(21);
	            cell19.setCellStyle(my_style2);
	            cell19.setCellValue(objGeneralLedgerBean.getSectorCode());

	            Cell cell20 = row.createCell(22);
	            cell20.setCellStyle(my_style2);
	            cell20.setCellValue(objGeneralLedgerBean.getAllocationStatus());

	            Cell cell21 = row.createCell(23);
	            cell21.setCellStyle(my_style2);
	            cell21.setCellValue(objGeneralLedgerBean.getAllocatedTo());

	            Cell cell212 = row.createCell(24);
	            cell212.setCellStyle(my_style2);
	            cell212.setCellValue(objGeneralLedgerBean.getAllocatedTo2());

	            Cell lgDate = row.createCell(25);
	            lgDate.setCellStyle(my_style2);
	            lgDate.setCellValue(objGeneralLedgerBean.getLedgerDate());

	            Cell cell22 = row.createCell(26);
	            cell22.setCellStyle(my_style2);
	            cell22.setCellValue(objGeneralLedgerBean.getCreatedBy());

	            Cell supCode = row.createCell(27);
	            supCode.setCellStyle(my_style2);
	            supCode.setCellValue(objGeneralLedgerBean.getSupplier_code());

	            Cell supName = row.createCell(28);
	            supName.setCellStyle(my_style2);
	            supName.setCellValue(objGeneralLedgerBean.getSupplier_name());

	            Cell pol = row.createCell(29);
	            pol.setCellStyle(my_style2);
	            pol.setCellValue(objGeneralLedgerBean.getPol());

	            Cell pod = row.createCell(30);
	            pod.setCellStyle(my_style2);
	            pod.setCellValue(objGeneralLedgerBean.getPod());

	            Cell pot = row.createCell(31);
	            pot.setCellStyle(my_style2);
	            pot.setCellValue(objGeneralLedgerBean.getPot());

//	            Cell cellNature = row.createCell(32);
//	            cellNature.setCellStyle(my_style2);
//	            cellNature.setCellValue(objGeneralLedgerBean.getTradeflag());

	            if (objbean.getActivityCode() != null && !"".equalsIgnoreCase(objbean.getActivityCode())) {
	                Cell cellActivity = row.createCell(33);
	                cellActivity.setCellStyle(my_style2);
	                cellActivity.setCellValue(checkNullValue(objbean.getActivityname()));
	            }
	        }

	        // ---------------- TOTAL ROW ----------------
	        Row rowTotal = excelSheet.createRow(record++);
	        rowTotal.setHeight((short) 350);

	        // Fill all cells with style (0 to 33)
	        for (int i = 0; i <= 31; i++) {
	            Cell c = rowTotal.createCell(i);
	            c.setCellStyle(my_style1);
	        }

	        Cell cellah1 = rowTotal.getCell(1);
	        cellah1.setCellValue("Total");

	        Cell totalDebitCell = rowTotal.getCell(17);
	        totalDebitCell.setCellValue(dTotalDebitAmt);

	        Cell totalCreditCell = rowTotal.getCell(18);
	        totalCreditCell.setCellValue(dTotalCreditAmt);

	        // ---------------- ADDITIONAL CHANGES ----------------
	        record = record + 2;

	        Row row1 = excelSheet.createRow((short) record++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(objbean.getFromDate().trim());

	        Row row2 = excelSheet.createRow((short) record++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(objbean.getToDate().trim());

	        Row row3 = excelSheet.createRow((short) record++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet.createRow((short) record++);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public void setExcelMainHeader(HSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 14));
		Cell cell = row.createCell( 0);
		cell.setCellValue("General Ledger");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderSubLedgerGL(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean) {
	
		
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
		if(objGeneralLedgerBean.getActivityCode()!=null&&objGeneralLedgerBean.getActivityCode()!=""){
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));	
		}
		Cell cell = row.createCell( 0);
		cell.setCellValue("Sub Ledger ");
		cell.setCellStyle(my_style);
		//excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 28));
	
		
		
	}
	
	public void setExcelMainHeaderSubLedgerGLCurrBased(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean) {
	
		
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
		if(objGeneralLedgerBean.getActivityCode()!=null&&objGeneralLedgerBean.getActivityCode()!=""){
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));	
		}
		Cell cell = row.createCell( 0);
		cell.setCellValue("Sub Ledger (Currency Based) " + objGeneralLedgerBean.getCurrencyType());
		cell.setCellStyle(my_style);
		//excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 28));
	
		
		
	}
	public void setExcelMainHeaderSubLedger(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 28));
		Cell cell = row.createCell( 0);
		cell.setCellValue("SUB LEDGER"+"\n"+"Company - "+ objGeneralLedgerBean.getCompanyCode() + "  " 
		+"    From Date - "+ objGeneralLedgerBean.getFromDate()  + "  " 
		+"    To Date - "+ objGeneralLedgerBean.getToDate() + "  " 
		+"    Main Account - "+ objGeneralLedgerBean.getMainAccountCode() + "  " 
		+"    Sub Account - "+ objGeneralLedgerBean.getSubAccountCode()

		
				
				
				);
		cell.setCellStyle(my_style);
		//CellStyle cs = row.createCell(column)
		my_style.setWrapText(true);
		
		
	}

	public void setExcelHeader(HSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Company");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Main Account code");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Main Account name");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Sub Account code");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Sub Account name");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Transaction NO");

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Transaction Date");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Narration");
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Currency");
			
			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Exchange Rate");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("TC Debit");

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("BC Debit");

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("TC Credit");
			
			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("BC Credit");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(SXSSFWorkbook workbook,HSSFSheet excelSheet, List<GeneralLedgerBean> lGeneralLedgerList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3, sno = 1;

		double dTotalTCDebitAmt = 0.0, dTotalTCCreditAmt = 0.0;
		double dTotalBCDebitAmt = 0.0, dTotalBCCreditAmt = 0.0;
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

			for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {
				Row row = excelSheet.createRow( record++);
				row.setHeight( (short)  350);
				for (int i = 0; i < 14; i++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(sno++);

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyName()));
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadCode()));

				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadName()));

				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountCode()));

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountName()));

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionNo()));

				/*Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionDate()));*/
				
				
				DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
				Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDate()));
				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(dateCellStyle2);
				cell7.setCellValue(date);

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));
				
				Cell cell9 = row.createCell(9);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getCurrency()));
				
				Cell cell10 = row.createCell(10);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(objGeneralLedgerBean.getExchangeRate());
				
				Cell cell11 = row.createCell(11);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(objGeneralLedgerBean.getTcDebit());
				dTotalTCDebitAmt = dTotalTCDebitAmt + objGeneralLedgerBean.getTcDebit();
				
				Cell cell12 = row.createCell(12);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(objGeneralLedgerBean.getBcDebit());
				dTotalBCDebitAmt = dTotalBCDebitAmt + objGeneralLedgerBean.getBcDebit();

				Cell cell13 = row.createCell(13);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(objGeneralLedgerBean.getTcCredit());
				dTotalTCCreditAmt = dTotalTCCreditAmt + objGeneralLedgerBean.getTcCredit();
				
				Cell cell14 = row.createCell(14);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(objGeneralLedgerBean.getBcCredit());
				dTotalBCCreditAmt = dTotalBCCreditAmt + objGeneralLedgerBean.getBcCredit();

			}

			// Create total row
			Row rowTotal = excelSheet.createRow( record++);
			rowTotal.setHeight(  (short) 350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);
			rowTotal.createCell(7).setCellStyle(my_style1);
			rowTotal.createCell(8).setCellStyle(my_style1);
			rowTotal.createCell(9).setCellStyle(my_style1);
			rowTotal.createCell(10).setCellStyle(my_style1);
			rowTotal.createCell(11).setCellStyle(my_style1);
			rowTotal.createCell(12).setCellStyle(my_style1);
			rowTotal.createCell(13).setCellStyle(my_style1);
			rowTotal.createCell(14).setCellStyle(my_style1);
			
			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellahTcdbt12 = rowTotal.createCell(11);
			cellahTcdbt12.setCellStyle(my_style1);
			cellahTcdbt12.setCellValue(dTotalTCDebitAmt);
			
			Cell cellahBcdbt12 = rowTotal.createCell(12);
			cellahBcdbt12.setCellStyle(my_style1);
			cellahBcdbt12.setCellValue(dTotalBCDebitAmt);

			Cell cellahTcCrdt13 = rowTotal.createCell(13);
			cellahTcCrdt13.setCellStyle(my_style1);
			cellahTcCrdt13.setCellValue(dTotalTCCreditAmt);
			
			Cell cellahBcCrdt13 = rowTotal.createCell(14);
			cellahBcCrdt13.setCellStyle(my_style1);
			cellahBcCrdt13.setCellValue(dTotalBCCreditAmt);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean exportGeneralLedgerExcelSecondary(String sFilePath, GeneralLedgerBean objGeneralLedgerBean) {

		List<GeneralLedgerBean> lGeneralLegerList = objGeneralLedgerDao.getGeneralLedgerList(objGeneralLedgerBean);
		
		String Formcode = "F0298";
		String Exporttype=".xlsx";
		String ExportName="GeneralLedger";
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
			
			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
			SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
			excelSheet1.protectSheet("password");
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
			//HSSFSheet excelSheet =  workbook.createSheet("General Ledger");

			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			
			// set main header
			setExcelMainHeaderSecondary(excelSheet, my_style,objGeneralLedgerBean,companyName);

			// set header
			setExcelHeaderSecondary(excelSheet,excelSheet1, my_style1,objGeneralLedgerBean);

			// set Data
			setExcelRowsSecondary(workbook,excelSheet, lGeneralLegerList,objGeneralLedgerBean,my_style1, my_style2, my_style3,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align,my_style_narration);

			for (int i = 0; i < 9; i++) {
				excelSheet.autoSizeColumn(i);
			}
			for (int i = 0; i < 9; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeaderSecondary(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean,String companyName) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 25));
		if(objGeneralLedgerBean.getActivityCode()!=null&&objGeneralLedgerBean.getActivityCode()!=""){
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
		}
		Cell cell = row.createCell( 0);
		cell.setCellValue("General Ledger"+" "+companyName+ " " +objGeneralLedgerBean.getFromDate().trim()+" - "+objGeneralLedgerBean.getToDate());
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderSecondaryCurrBased(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean,String companyName) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
		if(objGeneralLedgerBean.getActivityCode()!=null&&objGeneralLedgerBean.getActivityCode()!=""){
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 27));
		}
		Cell cell = row.createCell( 0);
		cell.setCellValue("General Ledger (Currency Based) " +objGeneralLedgerBean.getCurrencyType() +" "+companyName+ " " +objGeneralLedgerBean.getFromDate().trim()+" - "+objGeneralLedgerBean.getToDate());
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderSecondary(SXSSFSheet excelSheet, SXSSFSheet excelSheet1, XSSFCellStyle my_style1,GeneralLedgerBean objGeneralLedgerBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);
			
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Ledger No");
			
//			Cell cell1 = row.createCell(1);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Ledger Sequence");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction No");
			
			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Intra Company Voucher No");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Transaction Dt");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Sub Account");
			
			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Currency");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Exchange Rate");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Narration");
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell9.setCellValue("Opening Balance(MYR)");
			}else{
				cell9.setCellValue("Opening Balance(USD)");
			}
			
			Cell cel24 = row.createCell(9);
			cel24.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cel24.setCellValue("Opening Balance(USD)");
			}else{
			cel24.setCellValue("Opening Balance(Local)");
			}
			
			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("TC Debit");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("TC Credit");

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("BC Debit");

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("BC Credit");
			
			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell14.setCellValue("Closing Balance(MYR)");
			}else{
				cell14.setCellValue("Closing Balance(USD)");
			}
			
			Cell cell25 = row.createCell(15);
			cell25.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell25.setCellValue("Closing Balance(USD)");
			}else{
			cell25.setCellValue("Closing Balance(Local)");
			}
			Cell cell15 = row.createCell(16);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Vessel");
			
			Cell cell16 = row.createCell(17);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("Voyage");
					
			
			Cell cell17 = row.createCell(18);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("Service");
			
			Cell cell18 = row.createCell(19);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("POL");
			
			Cell cell19 = row.createCell(20);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("POD");
			
			Cell cell20 = row.createCell(21);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("Posted By");
			
			Cell cell21 = row.createCell(22);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Party Inv No");

			Cell cell22 = row.createCell(23);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Status");
			
			Cell cell23 = row.createCell(24);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("Allocated To");
			
			if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
				Cell cell24 = row.createCell(25);
				cell24.setCellStyle(my_style1);
				cell24.setCellValue("Activity type");
			
//				Cell cell241 = row.createCell(26);
//				cell241.setCellStyle(my_style1);
//				cell241.setCellValue("Nature");
				
				Cell cell242 = row.createCell(26);
				cell242.setCellStyle(my_style1);
				cell242.setCellValue("Intercompany Jv");
			}
			
//			Cell cell24 = row.createCell(25);
//			cell24.setCellStyle(my_style1);
//			cell24.setCellValue("Nature");
			
			Cell cell244 = row.createCell(25);
			cell244.setCellStyle(my_style1);
			cell244.setCellValue("Intercompany Jv");

			// Second Sheet

			Row row1 = excelSheet1.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

			Row row2 = excelSheet1.createRow((short) 3);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

			Row row3 = excelSheet1.createRow((short) 4);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");

			Cell cellSix = row3.createCell(3);
			cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(companyName.trim());

			Row row4 = excelSheet1.createRow((short) 5);
			row4.setHeight((short) 350);

			Cell cellSeven = row4.createCell(2);
			cellSeven.setCellStyle(my_style1);
			cellSeven.setCellValue("DOWNLOADED USER");

			Cell cellEight = row4.createCell(3);
			cellEight.setCellStyle(my_style1);
			cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

			Row row5 = excelSheet1.createRow((short) 6);
			row5.setHeight((short) 350);

			Cell cellNine = row5.createCell(2);
			cellNine.setCellStyle(my_style1);
			cellNine.setCellValue("EXPORTED TIME");

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();

			Cell cellTen = row5.createCell(3);
			cellTen.setCellStyle(my_style1);
			cellTen.setCellValue(dtf.format(now));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	public void setExcelHeaderSecondaryCurrBased(SXSSFSheet excelSheet, SXSSFSheet excelSheet1,
	        XSSFCellStyle my_style1, GeneralLedgerBean objGeneralLedgerBean) {

	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {

	        String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
	        String compCode = "";

	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        Row row = excelSheet.createRow(2);
	        row.setHeight((short) 350);

	        // ------------------- FIXED COLUMNS -------------------
	        Cell cell0 = row.createCell(0);
	        cell0.setCellStyle(my_style1);
	        cell0.setCellValue("Ledger No");

	        Cell cell2 = row.createCell(1);
	        cell2.setCellStyle(my_style1);
	        cell2.setCellValue("Transaction No");

	        Cell cell3 = row.createCell(2);
	        cell3.setCellStyle(my_style1);
	        cell3.setCellValue("Intra Company Voucher No");

	        Cell cell4 = row.createCell(3);
	        cell4.setCellStyle(my_style1);
	        cell4.setCellValue("Transaction Dt");

	        Cell cell5 = row.createCell(4);
	        cell5.setCellStyle(my_style1);
	        cell5.setCellValue("Sub Account");

	        Cell cell6 = row.createCell(5);
	        cell6.setCellStyle(my_style1);
	        cell6.setCellValue("Currency");

	        Cell cell7 = row.createCell(6);
	        cell7.setCellStyle(my_style1);
	        cell7.setCellValue("Exchange Rate");

	        Cell cell8 = row.createCell(7);
	        cell8.setCellStyle(my_style1);
	        cell8.setCellValue("Narration");

	        // ------------------- DYNAMIC CURRENCY HEADERS -------------------
	     // ------------------- DYNAMIC CURRENCY HEADERS -------------------
	        String currencyType = objGeneralLedgerBean.getCurrencyType(); // USD / TC / AED

	        // Opening (SHIFTED ORDER)
	        Cell c8 = row.createCell(8);   // Opening Debit
	        c8.setCellStyle(my_style1);

	        Cell c9 = row.createCell(9);   // Opening Credit
	        c9.setCellStyle(my_style1);

	        Cell c10 = row.createCell(10); // Opening Main
	        c10.setCellStyle(my_style1);

	        // Movement
	        Cell c11 = row.createCell(11);
	        c11.setCellStyle(my_style1);

	        Cell c12 = row.createCell(12);
	        c12.setCellStyle(my_style1);

	        // Closing
	        Cell c13 = row.createCell(13);
	        c13.setCellStyle(my_style1);

	        Cell c14 = row.createCell(14);
	        c14.setCellStyle(my_style1);

	        Cell c15 = row.createCell(15);
	        c15.setCellStyle(my_style1);

	        if ("USD".equalsIgnoreCase(currencyType)) {
	            c8.setCellValue("Opening Balance Debit USD");
	            c9.setCellValue("Opening Balance Credit USD");
	            c10.setCellValue("Opening Balance (USD)");

	            c11.setCellValue("Debit USD");
	            c12.setCellValue("Credit USD");

	            c13.setCellValue("Closing Balance Debit USD");
	            c14.setCellValue("Closing Balance Credit USD");
	            c15.setCellValue("Closing Balance (USD)");
	        }
	        else if ("TC".equalsIgnoreCase(currencyType)) {
	            c8.setCellValue("Opening Balance Debit TC");
	            c9.setCellValue("Opening Balance Credit TC");
	            c10.setCellValue("Opening Balance (TC)");

	            c11.setCellValue("Debit TC");
	            c12.setCellValue("Credit TC");

	            c13.setCellValue("Closing Balance Debit TC");
	            c14.setCellValue("Closing Balance Credit TC");
	            c15.setCellValue("Closing Balance (TC)");
	        }
	        else if ("AED".equalsIgnoreCase(currencyType)) {
	            c8.setCellValue("Opening Balance Debit AED");
	            c9.setCellValue("Opening Balance Credit AED");
	            c10.setCellValue("Opening Balance (AED)");

	            c11.setCellValue("Debit AED");
	            c12.setCellValue("Credit AED");

	            c13.setCellValue("Closing Balance Debit AED");
	            c14.setCellValue("Closing Balance Credit AED");
	            c15.setCellValue("Closing Balance (AED)");
	        }
	        else {
	            c8.setCellValue("Opening Balance Debit");
	            c9.setCellValue("Opening Balance Credit");
	            c10.setCellValue("Opening Balance");

	            c11.setCellValue("Debit");
	            c12.setCellValue("Credit");

	            c13.setCellValue("Closing Balance Debit");
	            c14.setCellValue("Closing Balance Credit");
	            c15.setCellValue("Closing Balance");
	        }


	        // ------------------- REMAINING FIXED COLUMNS -------------------
	        Cell cell16 = row.createCell(16);
	        cell16.setCellStyle(my_style1);
	        cell16.setCellValue("Vessel");

	        Cell cell17 = row.createCell(17);
	        cell17.setCellStyle(my_style1);
	        cell17.setCellValue("Voyage");

	        Cell cell18 = row.createCell(18);
	        cell18.setCellStyle(my_style1);
	        cell18.setCellValue("Service");

	        Cell cell19 = row.createCell(19);
	        cell19.setCellStyle(my_style1);
	        cell19.setCellValue("POL");

	        Cell cell20 = row.createCell(20);
	        cell20.setCellStyle(my_style1);
	        cell20.setCellValue("POD");

	        Cell cell21 = row.createCell(21);
	        cell21.setCellStyle(my_style1);
	        cell21.setCellValue("Posted By");

	        Cell cell22 = row.createCell(22);
	        cell22.setCellStyle(my_style1);
	        cell22.setCellValue("Party Inv No");

	        Cell cell23 = row.createCell(23);
	        cell23.setCellStyle(my_style1);
	        cell23.setCellValue("Status");

	        Cell cell24 = row.createCell(24);
	        cell24.setCellStyle(my_style1);
	        cell24.setCellValue("Allocated To");

	        // Activity / Nature / Intercompany
	        if (objGeneralLedgerBean.getActivityCode() != null && !"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())) {

	            Cell cell25 = row.createCell(25);
	            cell25.setCellStyle(my_style1);
	            cell25.setCellValue("Activity type");

//	            Cell cell26 = row.createCell(26);
//	            cell26.setCellStyle(my_style1);
//	            cell26.setCellValue("Nature");

	            Cell cell27 = row.createCell(26);
	            cell27.setCellStyle(my_style1);
	            cell27.setCellValue("Intercompany Jv");
	        }
	        else {
//	            Cell cell25 = row.createCell(25);
//	            cell25.setCellStyle(my_style1);
//	            cell25.setCellValue("Nature");

	            Cell cell26 = row.createCell(25);
	            cell26.setCellStyle(my_style1);
	            cell26.setCellValue("Intercompany Jv");
	        }

	        // ------------------- SECOND SHEET (NO CHANGE) -------------------
	        Row row1 = excelSheet1.createRow((short) 2);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

	        Row row2 = excelSheet1.createRow((short) 3);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

	        Row row3 = excelSheet1.createRow((short) 4);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet1.createRow((short) 5);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DOWNLOADED USER");

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

	        Row row5 = excelSheet1.createRow((short) 6);
	        row5.setHeight((short) 350);

	        Cell cellNine = row5.createCell(2);
	        cellNine.setCellStyle(my_style1);
	        cellNine.setCellValue("EXPORTED TIME");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellTen = row5.createCell(3);
	        cellTen.setCellStyle(my_style1);
	        cellTen.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}





	public void setExcelRowsSecondary(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<GeneralLedgerBean> lGeneralLedgerList,GeneralLedgerBean objGeneralLedgerBean1, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style_green, XSSFCellStyle my_style_green_right_align, XSSFCellStyle my_style_red, XSSFCellStyle my_style_red_right_align, XSSFCellStyle my_style_narration) {
		int record = 3, sno = 1;
		try {

			
			String companyCodes[] = objGeneralLedgerBean1.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
			for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {
				Row rowah = excelSheet.createRow( record++);
				rowah.setHeight( (short)  350);
				
				String sOpening_Balance=objGeneralLedgerBean.getAccountHeadCode() +"-"+objGeneralLedgerBean.getAccountHeadName();
				
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 4));
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 6, 7));
				
				Cell cellop = rowah.createCell(0);
				cellop.setCellValue(sOpening_Balance);
				cellop.setCellStyle(my_style_green);
				
				Cell cellop1 = rowah.createCell(5);
				cellop1.setCellValue("Opening Balance(USD) ");
				cellop1.setCellStyle(my_style_green);
				
				//rowah.createCell(7).setCellStyle(my_style2);
				
				Cell cellop7 = rowah.createCell(8);
				
				if(objGeneralLedgerBean1.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellop7.setCellValue(objGeneralLedgerBean.getOpeningBalanceTC());
					cellop7.setCellStyle(my_style_green_right_align);
				}
				else{
					cellop7.setCellValue(objGeneralLedgerBean.getOpeningBalance());
					cellop7.setCellStyle(my_style_green_right_align);
				}
				
		
			   Cell cellop24 = rowah.createCell(9);
				if(objGeneralLedgerBean1.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellop24.setCellValue(objGeneralLedgerBean.getOpeningBalance());
					cellop24.setCellStyle(my_style_green_right_align);
				}
				else{
					cellop24.setCellValue(objGeneralLedgerBean.getOpeningBalanceTC());
					cellop24.setCellStyle(my_style_green_right_align);
				}
			
				
				//rowah.createCell(1).setCellStyle(my_style2);
				//rowah.createCell(2).setCellStyle(my_style2);
				//rowah.createCell(3).setCellStyle(my_style2);
				//rowah.createCell(4).setCellStyle(my_style2);
				//rowah.createCell(5).setCellStyle(my_style2);
				//rowah.createCell(6).setCellStyle(my_style2);
				//rowah.createCell(7).setCellStyle(my_style2);
				//rowah.createCell(8).setCellStyle(my_style2);
				//rowah.createCell(9).setCellStyle(my_style2);
				//rowah.createCell(10).setCellStyle(my_style2);
				rowah.createCell(11).setCellStyle(my_style2);
				rowah.createCell(12).setCellStyle(my_style2);
				rowah.createCell(13).setCellStyle(my_style2);
				rowah.createCell(14).setCellStyle(my_style2);
				rowah.createCell(15).setCellStyle(my_style2);
				rowah.createCell(16).setCellStyle(my_style2);
				rowah.createCell(17).setCellStyle(my_style2);
				rowah.createCell(18).setCellStyle(my_style2);
				rowah.createCell(19).setCellStyle(my_style2);
				rowah.createCell(20).setCellStyle(my_style2);
				rowah.createCell(21).setCellStyle(my_style2);
				rowah.createCell(22).setCellStyle(my_style2);
				rowah.createCell(23).setCellStyle(my_style2);
				rowah.createCell(24).setCellStyle(my_style2);
				if(objGeneralLedgerBean.getActivityCode()!=null&&objGeneralLedgerBean.getActivityCode()!=""){
					rowah.createCell(25).setCellStyle(my_style2);
					rowah.createCell(26).setCellStyle(my_style2);
					rowah.createCell(27).setCellStyle(my_style2);
				}
				rowah.createCell(25).setCellStyle(my_style2);
				rowah.createCell(26).setCellStyle(my_style2);
				/*Cell cell1 = rowah.createCell(1);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(objGeneralLedgerBean.getAccountHeadCode());
				
				Cell cell2 = rowah.createCell(2);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(objGeneralLedgerBean.getAccountHeadName());
				
				Cell cell3 = rowah.createCell(3);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue("Opening Balance");
				
				Cell cell4 = rowah.createCell(4);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(objGeneralLedgerBean.getOpeningBalance());*/
				
				
				if (objGeneralLedgerBean.getlTransactionList().size() > 0) {
					for (GeneralLedgerBean objGeneralLedgerTransBean : objGeneralLedgerBean.getlTransactionList()) {
						Row rowsg = excelSheet.createRow( record++);
						rowsg.setHeight( (short)  350);

						String sSubAccount = "";
						if(String.valueOf(objGeneralLedgerTransBean.getSubAccountCode()) == null || String.valueOf(objGeneralLedgerTransBean.getSubAccountCode()).equalsIgnoreCase("null") || String.valueOf(objGeneralLedgerTransBean.getSubAccountCode()).equalsIgnoreCase(""))
							sSubAccount = "";
						else
							sSubAccount = objGeneralLedgerTransBean.getSubAccountCode() + "-" + objGeneralLedgerTransBean.getSubAccountName();					

						Cell cellah0 = rowsg.createCell(0);
						cellah0.setCellStyle(my_style2);
						//cellah0.setCellValue(checkNullValue(objGeneralLedgerTransBean.getLedgerNo().toString()));
						if(String.valueOf(objGeneralLedgerTransBean.getLedgerNo()) == null || String.valueOf(objGeneralLedgerTransBean.getLedgerNo()).equalsIgnoreCase("null"))
							cellah0.setCellValue("");
						else
							cellah0.setCellValue(objGeneralLedgerTransBean.getLedgerNo().toString());
						
//						Cell cellah1 = rowsg.createCell(1);
//						cellah1.setCellStyle(my_style2);
//						if(String.valueOf(objGeneralLedgerTransBean.getLedgerSeq()) == null || String.valueOf(objGeneralLedgerTransBean.getLedgerSeq()).equalsIgnoreCase("null"))
//							cellah1.setCellValue("");
//						else
//							cellah1.setCellValue(objGeneralLedgerTransBean.getLedgerSeq().toString());
//						
						Cell cellah2 = rowsg.createCell(1);
						cellah2.setCellStyle(my_style2);
						cellah2.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionNo()));
						
						Cell cellah3 = rowsg.createCell(2);
						cellah3.setCellStyle(my_style2);
						cellah3.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoucherNo()));
						
						DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
						Date date = format.parse(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));
						Cell cellah4 = rowsg.createCell(3);
						cellah4.setCellStyle(dateCellStyle2);
						cellah4.setCellValue(date);
						
						Cell cellah5 = rowsg.createCell(4);
						cellah5.setCellStyle(my_style2);
						cellah5.setCellValue(checkNullValue(sSubAccount));
						
						Cell cellah6 = rowsg.createCell(5);
						cellah6.setCellStyle(my_style2);
						cellah6.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCurrency()));
						
						Cell cellah7 = rowsg.createCell(6);
						cellah7.setCellStyle(my_style3);
						cellah7.setCellValue(objGeneralLedgerTransBean.getExchangeRate());
						
						
						Cell cellah8 = rowsg.createCell(7);
						cellah8.setCellStyle(my_style_narration);
						cellah8.setCellValue(objGeneralLedgerTransBean.getNarration());
						
						Cell cellah9 = rowsg.createCell(8);
						cellah9.setCellStyle(my_style3);
						
						Cell cellah24 = rowsg.createCell(9);
						cellah24.setCellStyle(my_style3);
						
						Cell cellah10 = rowsg.createCell(10);
						cellah10.setCellStyle(my_style3);
						cellah10.setCellValue(objGeneralLedgerTransBean.getTcDebit());
						
						Cell cellah11 = rowsg.createCell(11);
						cellah11.setCellStyle(my_style3);
						cellah11.setCellValue(objGeneralLedgerTransBean.getTcCredit());

						Cell cellah12 = rowsg.createCell(12);
						cellah12.setCellStyle(my_style3);
						cellah12.setCellValue(objGeneralLedgerTransBean.getBcDebit());
						
						Cell cellah13 = rowsg.createCell(13);
						cellah13.setCellStyle(my_style3);
						cellah13.setCellValue(objGeneralLedgerTransBean.getBcCredit());

						Cell cellah14 = rowsg.createCell(14);
						cellah14.setCellStyle(my_style2);
						
						Cell cellah25 = rowsg.createCell(15);
						cellah25.setCellStyle(my_style2);
						
						Cell cellah15 = rowsg.createCell(16);
						cellah15.setCellStyle(my_style2);
						cellah15.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVesselCode()));
						
						Cell cellah16 = rowsg.createCell(17);
						cellah16.setCellStyle(my_style3);
						cellah16.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoyageCode()));
						
						Cell cellah17 = rowsg.createCell(18);
						cellah17.setCellStyle(my_style2);
						cellah17.setCellValue(checkNullValue(objGeneralLedgerTransBean.getSectorCode()));
						
						Cell cellah18 = rowsg.createCell(19);
						cellah18.setCellStyle(my_style2);
						if((objGeneralLedgerTransBean.getPol()) == null || String.valueOf(objGeneralLedgerTransBean.getPol()).equalsIgnoreCase("null"))
							cellah18.setCellValue("");
						else
							cellah18.setCellValue(objGeneralLedgerTransBean.getPol());
						
						Cell cellah19 = rowsg.createCell(20);
						cellah19.setCellStyle(my_style2);
						if((objGeneralLedgerTransBean.getPod()) == null || String.valueOf(objGeneralLedgerTransBean.getPod()).equalsIgnoreCase("null"))
							cellah19.setCellValue("");
						else
							cellah19.setCellValue(objGeneralLedgerTransBean.getPod());
						
						Cell cellah20 = rowsg.createCell(21);
						cellah20.setCellStyle(my_style2);
						cellah20.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCreatedBy()));
						
						Cell cellah21 = rowsg.createCell(22);
						cellah21.setCellStyle(my_style2);
						cellah21.setCellValue(checkNullValue(objGeneralLedgerTransBean.getPartyInvoiceNo()));
						
						Cell cellah22 = rowsg.createCell(23);
						cellah22.setCellStyle(my_style2);
						cellah22.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocationStatus()));
						
						Cell cellah23 = rowsg.createCell(24);
						cellah23.setCellStyle(my_style2);
						cellah23.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo()));
						
						if(objGeneralLedgerBean1.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean1.getActivityCode())){
							Cell cell24 = rowsg.createCell(25);
							cell24.setCellStyle(my_style2);
							cell24.setCellValue(checkNullValue(objGeneralLedgerBean1.getActivityname()));
							
//							Cell cell241 = rowsg.createCell(26);
//							cell241.setCellStyle(my_style2);
//							cell241.setCellValue(objGeneralLedgerBean1.getTradeflag());
							
							Cell cell243 = rowsg.createCell(26);
							cell243.setCellStyle(my_style2);
							cell243.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
							}
						
//						Cell cell24 = rowsg.createCell(25);
//						cell24.setCellStyle(my_style2);
//						cell24.setCellValue(objGeneralLedgerTransBean.getTradeflag());
						
						Cell cell244 = rowsg.createCell(25);
						cell244.setCellStyle(my_style2);
						cell244.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
						
					}

				}
				
				Row rowcb = excelSheet.createRow( record++);
				rowcb.setHeight( (short)  350);
				
				String sClosing_Balance=objGeneralLedgerBean.getAccountHeadCode() +"-"+objGeneralLedgerBean.getAccountHeadName();
				
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 5));
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 6, 8));
				
				Cell cellcb0 = rowcb.createCell(0);
				cellcb0.setCellStyle(my_style_red);
				cellcb0.setCellValue(sClosing_Balance);
				
				Cell cellcb1 = rowcb.createCell(5);
				cellcb1.setCellValue("Closing Balance (USD)");
				cellcb1.setCellStyle(my_style_red);
				
				//rowcb.createCell(1).setCellStyle(my_style2);
				//rowcb.createCell(2).setCellStyle(my_style2);
				//rowcb.createCell(3).setCellStyle(my_style2);
				//rowcb.createCell(4).setCellStyle(my_style2);
				//rowcb.createCell(5).setCellStyle(my_style2);
				//rowcb.createCell(6).setCellStyle(my_style2);
				//rowcb.createCell(7).setCellStyle(my_style2);
				//rowcb.createCell(8).setCellStyle(my_style2);
				rowcb.createCell(9).setCellStyle(my_style2);
				rowcb.createCell(10).setCellStyle(my_style2);
				rowcb.createCell(11).setCellStyle(my_style2);
				rowcb.createCell(12).setCellStyle(my_style2);
				rowcb.createCell(13).setCellStyle(my_style2);
				rowcb.createCell(14).setCellStyle(my_style2);
				
				Cell cellcb13 = rowcb.createCell(14);
				
				if(objGeneralLedgerBean1.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellcb13.setCellValue(objGeneralLedgerBean.getClosingBalanceTC());
					cellcb13.setCellStyle(my_style_green_right_align);
				}
				else{
					cellcb13.setCellValue(objGeneralLedgerBean.getClosingBalance());
					cellcb13.setCellStyle(my_style_red_right_align);
				}
				
		
				Cell cellcb24 = rowcb.createCell(15);
				if(objGeneralLedgerBean1.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellcb24.setCellValue(objGeneralLedgerBean.getClosingBalance());
					cellcb24.setCellStyle(my_style_green_right_align);
				}
				else{
					cellcb24.setCellValue(objGeneralLedgerBean.getClosingBalanceTC());
					cellcb24.setCellStyle(my_style_red_right_align);
				}
				
				
				
				
				
				//rowcb.createCell(13).setCellStyle(my_style2);
				//rowcb.createCell(14).setCellStyle(my_style2);
				//rowcb.createCell(15).setCellStyle(my_style2);
				//rowcb.createCell(16).setCellStyle(my_style2);
				rowcb.createCell(17).setCellStyle(my_style2);
				rowcb.createCell(18).setCellStyle(my_style2);
				rowcb.createCell(19).setCellStyle(my_style2);
				rowcb.createCell(20).setCellStyle(my_style2);
				rowcb.createCell(21).setCellStyle(my_style2);
				rowah.createCell(22).setCellStyle(my_style2);
				rowah.createCell(23).setCellStyle(my_style2);
				if(objGeneralLedgerBean.getActivityCode()!=null&&objGeneralLedgerBean.getActivityCode()!=""){
					rowah.createCell(25).setCellStyle(my_style2);
					rowah.createCell(26).setCellStyle(my_style2);
					//rowah.createCell(27).setCellStyle(my_style2);
				}
				rowah.createCell(25).setCellStyle(my_style2);
				//rowah.createCell(26).setCellStyle(my_style2);
				
				/*Cell cellcb1 = rowcb.createCell(1);
				cellcb1.setCellStyle(my_style2);
				cellcb1.setCellValue(objGeneralLedgerBean.getAccountHeadCode());
				
				Cell cellcb2 = rowcb.createCell(2);
				cellcb2.setCellStyle(my_style2);
				cellcb2.setCellValue(objGeneralLedgerBean.getAccountHeadName());
				
				Cell cellcb3 = rowcb.createCell(3);
				cellcb3.setCellStyle(my_style2);
				cellcb3.setCellValue("Closing Balance");
				
				Cell cellcb4 = rowcb.createCell(4);
				cellcb4.setCellStyle(my_style2);
				cellcb4.setCellValue(objGeneralLedgerBean.getClosingBalance());*/

			}

			// ADDITIONAL CHANGES
			
			record = record + 2;
			
			Row row1 = excelSheet.createRow(record++);
			row1.setHeight((short) 350);

			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(objGeneralLedgerBean1.getFromDate().trim());

			Row row2 = excelSheet.createRow((short) record++);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(objGeneralLedgerBean1.getToDate().trim());

			Row row3 = excelSheet.createRow((short) record++);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");

			Cell cellSix = row3.createCell(3);
			cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(companyName.trim());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void setExcelRowsSecondaryCurrBased(SXSSFWorkbook workbook, SXSSFSheet excelSheet,
	        List<GeneralLedgerBean> lGeneralLedgerList, GeneralLedgerBean objGeneralLedgerBean1,
	        XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle my_style3,
	        XSSFCellStyle my_style_green, XSSFCellStyle my_style_green_right_align,
	        XSSFCellStyle my_style_red, XSSFCellStyle my_style_red_right_align,
	        XSSFCellStyle my_style_narration) {

	    int record = 3;

	    try {
	        String companyCodes[] = objGeneralLedgerBean1.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        String currencyType = objGeneralLedgerBean1.getCurrencyType(); // USD / TC / AED

	        CreationHelper createHelper = workbook.getCreationHelper();
	        CellStyle dateCellStyle2 = workbook.createCellStyle();
	        dateCellStyle2.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
	        dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

	        for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {

	            // ========================= OPENING ROW =========================
	            Row rowah = excelSheet.createRow(record++);
	            rowah.setHeight((short) 350);

	            String sOpening_Balance = objGeneralLedgerBean.getAccountHeadCode() + "-" + objGeneralLedgerBean.getAccountHeadName();

	            excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 0, 4));
	            excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 6, 7));

	            Cell cellop = rowah.createCell(0);
	            cellop.setCellValue(sOpening_Balance);
	            cellop.setCellStyle(my_style_green);

	            Cell cellop1 = rowah.createCell(7);
	            cellop1.setCellValue("Opening Balance");
	            cellop1.setCellStyle(my_style_green);

	            // create styles for remaining cells
	            for (int i = 8; i <= 26; i++) {
	                Cell c = rowah.createCell(i);
	                c.setCellStyle(my_style2);
	            }

	            // ---- Opening values
	         // ---- Opening values
	            double opMain = 0;
	            double opDebit = 0;
	            double opCredit = 0;

	            if ("USD".equalsIgnoreCase(currencyType)) {
	                opDebit = objGeneralLedgerBean.getUsdOpeningBalDebit();
	                opCredit = objGeneralLedgerBean.getUsdOpeningBalCredit();
	                opMain = objGeneralLedgerBean.getOpeningBalance();
	            }
	            else if ("TC".equalsIgnoreCase(currencyType)) {
	                opDebit = objGeneralLedgerBean.getTcOpeningBalDebit();
	                opCredit = objGeneralLedgerBean.getTcOpeningBalCredit();
	                opMain = objGeneralLedgerBean.getOpeningBalanceTC();
	            }
	            else if ("AED".equalsIgnoreCase(currencyType)) {
	                opDebit = objGeneralLedgerBean.getAedOpeningBalDebit();
	                opCredit = objGeneralLedgerBean.getAedOpeningBalCredit();
	                opMain = objGeneralLedgerBean.getAedopeningbalance();
	            }

	            // SHIFTED OUTPUT
	            Cell op8 = rowah.getCell(8);   // Debit
	            op8.setCellStyle(my_style_green_right_align);
	            op8.setCellValue(opDebit);

	            Cell op9 = rowah.getCell(9);   // Credit
	            op9.setCellStyle(my_style_green_right_align);
	            op9.setCellValue(opCredit);

	            Cell op10 = rowah.getCell(10); // Main
	            op10.setCellStyle(my_style_green_right_align);
	            op10.setCellValue(opMain);


	            // ========================= TRANSACTION ROWS =========================
	            if (objGeneralLedgerBean.getlTransactionList() != null && objGeneralLedgerBean.getlTransactionList().size() > 0) {

	                for (GeneralLedgerBean objGeneralLedgerTransBean : objGeneralLedgerBean.getlTransactionList()) {

	                    Row rowsg = excelSheet.createRow(record++);
	                    rowsg.setHeight((short) 350);

	                    // --------- base columns 0-7 ----------
	                    Cell cellah0 = rowsg.createCell(0);
	                    cellah0.setCellStyle(my_style2);
	                    if (String.valueOf(objGeneralLedgerTransBean.getLedgerNo()) == null
	                            || String.valueOf(objGeneralLedgerTransBean.getLedgerNo()).equalsIgnoreCase("null")) {
	                        cellah0.setCellValue("");
	                    } else {
	                        cellah0.setCellValue(objGeneralLedgerTransBean.getLedgerNo().toString());
	                    }

	                    Cell cellah2 = rowsg.createCell(1);
	                    cellah2.setCellStyle(my_style2);
	                    cellah2.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionNo()));

	                    Cell cellah3 = rowsg.createCell(2);
	                    cellah3.setCellStyle(my_style2);
	                    cellah3.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoucherNo()));

	                    DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	                    Date date = format.parse(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));
	                    Cell cellah4 = rowsg.createCell(3);
	                    cellah4.setCellStyle(dateCellStyle2);
	                    cellah4.setCellValue(date);

	                    String sSubAccount = "";
	                    if (String.valueOf(objGeneralLedgerTransBean.getSubAccountCode()) == null
	                            || String.valueOf(objGeneralLedgerTransBean.getSubAccountCode()).equalsIgnoreCase("null")
	                            || String.valueOf(objGeneralLedgerTransBean.getSubAccountCode()).equalsIgnoreCase("")) {
	                        sSubAccount = "";
	                    } else {
	                        sSubAccount = objGeneralLedgerTransBean.getSubAccountCode() + "-" + objGeneralLedgerTransBean.getSubAccountName();
	                    }

	                    Cell cellah5 = rowsg.createCell(4);
	                    cellah5.setCellStyle(my_style2);
	                    cellah5.setCellValue(checkNullValue(sSubAccount));

	                    Cell cellah6 = rowsg.createCell(5);
	                    cellah6.setCellStyle(my_style2);
	                    cellah6.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCurrency()));

	                    Cell cellah7 = rowsg.createCell(6);
	                    cellah7.setCellStyle(my_style3);
	                    cellah7.setCellValue(objGeneralLedgerTransBean.getExchangeRate());

	                    Cell cellah8 = rowsg.createCell(7);
	                    cellah8.setCellStyle(my_style_narration);
	                    cellah8.setCellValue(objGeneralLedgerTransBean.getNarration());

	                    // --------- create currency cols 8-15 ----------
	                    for (int i = 8; i <= 15; i++) {
	                        Cell c = rowsg.createCell(i);
	                        c.setCellStyle(my_style3);
	                       // c.setCellValue(0);
	                    }

	                    // --------- OPENING Split values for transaction row ----------
	                    double transOpDebit = 0;
	                    double transOpCredit = 0;

	                    if ("USD".equalsIgnoreCase(currencyType)) {
	                        transOpDebit = objGeneralLedgerTransBean.getUsdOpeningBalDebit();
	                        transOpCredit = objGeneralLedgerTransBean.getUsdOpeningBalCredit();
	                    }
	                    else if ("TC".equalsIgnoreCase(currencyType)) {
	                        transOpDebit = objGeneralLedgerTransBean.getTcOpeningBalDebit();
	                        transOpCredit = objGeneralLedgerTransBean.getTcOpeningBalCredit();
	                    }
	                    else if ("AED".equalsIgnoreCase(currencyType)) {
	                        transOpDebit = objGeneralLedgerTransBean.getAedOpeningBalDebit();
	                        transOpCredit = objGeneralLedgerTransBean.getAedOpeningBalCredit();
	                    }

	                    // Opening Main must be ZERO
	                   //rowsg.getCell(8).setCellValue(0);

	                    // Opening Debit/Credit
	                   // rowsg.getCell(9).setCellValue(transOpDebit);
	                   // rowsg.getCell(10).setCellValue(transOpCredit);

	                    // --------- MOVEMENT values ----------
	                    double debit = 0;
	                    double credit = 0;

	                    if ("USD".equalsIgnoreCase(currencyType)) {
	                        debit = objGeneralLedgerTransBean.getBcDebit();
	                        credit = objGeneralLedgerTransBean.getBcCredit();
	                    }
	                    else if ("TC".equalsIgnoreCase(currencyType)) {
	                        debit = objGeneralLedgerTransBean.getTcDebit();
	                        credit = objGeneralLedgerTransBean.getTcCredit();
	                    }
	                    else if ("AED".equalsIgnoreCase(currencyType)) {
	                        debit = objGeneralLedgerTransBean.getAeddebit();
	                        credit = objGeneralLedgerTransBean.getAedcredit();
	                    }

	                    rowsg.getCell(11).setCellValue(debit);
	                    rowsg.getCell(12).setCellValue(credit);

	                    // Closing cols stay 0 (13,14,15) for transaction rows

	                    // --------- remaining columns ----------
	                    Cell cellah15 = rowsg.createCell(16);
	                    cellah15.setCellStyle(my_style2);
	                    cellah15.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVesselCode()));

	                    Cell cellah16 = rowsg.createCell(17);
	                    cellah16.setCellStyle(my_style3);
	                    cellah16.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoyageCode()));

	                    Cell cellah17 = rowsg.createCell(18);
	                    cellah17.setCellStyle(my_style2);
	                    cellah17.setCellValue(checkNullValue(objGeneralLedgerTransBean.getSectorCode()));

	                    Cell cellah18 = rowsg.createCell(19);
	                    cellah18.setCellStyle(my_style2);
	                    if ((objGeneralLedgerTransBean.getPol()) == null || String.valueOf(objGeneralLedgerTransBean.getPol()).equalsIgnoreCase("null"))
	                        cellah18.setCellValue("");
	                    else
	                        cellah18.setCellValue(objGeneralLedgerTransBean.getPol());

	                    Cell cellah19 = rowsg.createCell(20);
	                    cellah19.setCellStyle(my_style2);
	                    if ((objGeneralLedgerTransBean.getPod()) == null || String.valueOf(objGeneralLedgerTransBean.getPod()).equalsIgnoreCase("null"))
	                        cellah19.setCellValue("");
	                    else
	                        cellah19.setCellValue(objGeneralLedgerTransBean.getPod());

	                    Cell cellah20 = rowsg.createCell(21);
	                    cellah20.setCellStyle(my_style2);
	                    cellah20.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCreatedBy()));

	                    Cell cellah21 = rowsg.createCell(22);
	                    cellah21.setCellStyle(my_style2);
	                    cellah21.setCellValue(checkNullValue(objGeneralLedgerTransBean.getPartyInvoiceNo()));

	                    Cell cellah22 = rowsg.createCell(23);
	                    cellah22.setCellStyle(my_style2);
	                    cellah22.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocationStatus()));

	                    Cell cellah23 = rowsg.createCell(24);
	                    cellah23.setCellStyle(my_style2);
	                    cellah23.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo()));

	                    if (objGeneralLedgerBean1.getActivityCode() != null && !"".equalsIgnoreCase(objGeneralLedgerBean1.getActivityCode())) {

	                        Cell cell24 = rowsg.createCell(25);
	                        cell24.setCellStyle(my_style2);
	                        cell24.setCellValue(checkNullValue(objGeneralLedgerBean1.getActivityname()));

//	                        Cell cell241 = rowsg.createCell(26);
//	                        cell241.setCellStyle(my_style2);
//	                        cell241.setCellValue(objGeneralLedgerBean1.getTradeflag());

	                        Cell cell243 = rowsg.createCell(26);
	                        cell243.setCellStyle(my_style2);
	                        cell243.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
	                    }
	                    else {

//	                        Cell cell24 = rowsg.createCell(25);
//	                        cell24.setCellStyle(my_style2);
//	                        cell24.setCellValue(objGeneralLedgerTransBean.getTradeflag());

	                        Cell cell244 = rowsg.createCell(25);
	                        cell244.setCellStyle(my_style2);
	                        cell244.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
	                    }
	                }
	            }

	            // ========================= CLOSING ROW =========================
	            Row rowcb = excelSheet.createRow(record++);
	            rowcb.setHeight((short) 350);

	            String sClosing_Balance = objGeneralLedgerBean.getAccountHeadCode() + "-" + objGeneralLedgerBean.getAccountHeadName();

	            excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 0, 5));
	            excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 6, 8));

	            Cell cellcb0 = rowcb.createCell(0);
	            cellcb0.setCellStyle(my_style_red);
	            cellcb0.setCellValue(sClosing_Balance);

	            Cell cellcb1 = rowcb.createCell(5);
	            cellcb1.setCellValue("Closing Balance");
	            cellcb1.setCellStyle(my_style_red);

	            // create styles for remaining cells
	            for (int i = 8; i <= 26; i++) {
	                Cell c = rowcb.createCell(i);
	                c.setCellStyle(my_style2);
	            }

	            double clMain = 0; // MUST BE ZERO
	            double clDebit = 0;
	            double clCredit = 0;

	            if ("USD".equalsIgnoreCase(currencyType)) {
	                clDebit = objGeneralLedgerBean.getUsdClosingBalDebit();
	                clCredit = objGeneralLedgerBean.getUsdClosingBalCredit();
	                clMain = objGeneralLedgerBean.getClosingBalance();

	            }
	            else if ("TC".equalsIgnoreCase(currencyType)) {
	                clDebit = objGeneralLedgerBean.getTcClosingBalDebit();
	                clCredit = objGeneralLedgerBean.getTcClosingBalCredit();
	                clMain = objGeneralLedgerBean.getClosingBalanceTC();

	            }
	            else if ("AED".equalsIgnoreCase(currencyType)) {
	                clDebit = objGeneralLedgerBean.getAedClosingBalDebit();
	                clCredit = objGeneralLedgerBean.getAedClosingBalCredit();
	                clMain = objGeneralLedgerBean.getAedclosingbalance();

	            }

	            // Closing Debit/Credit
	            Cell cb13 = rowcb.getCell(13);
	            cb13.setCellStyle(my_style_red_right_align);
	            cb13.setCellValue(clDebit);

	            Cell cb14 = rowcb.getCell(14);
	            cb14.setCellStyle(my_style_red_right_align);
	            cb14.setCellValue(clCredit);

	            // Closing Main at 15 must be ZERO
	            Cell cb15 = rowcb.getCell(15);
	            cb15.setCellStyle(my_style_red_right_align);
	            cb15.setCellValue(clMain);

	        }

	        // footer info part - keep as your existing code
	        // (you can add FROM DATE, TO DATE, COMPANY like you already have)

	        record = record + 2;

	        Row row1 = excelSheet.createRow((short) record++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(objGeneralLedgerBean1.getFromDate().trim());

	        Row row2 = excelSheet.createRow((short) record++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(objGeneralLedgerBean1.getToDate().trim());

	        Row row3 = excelSheet.createRow((short) record++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet.createRow((short) record++);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}




	private String writeExcelSubLedger(SXSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/subLedger.xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
	//	System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/subLedger.xlsx";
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
	

	private String writeExcel(SXSSFWorkbook myWorkBook, String path) {

//		String sOutFile = path + "/GeneralLedger.xlsx";
		
		// timestamp
	    String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
	    String finalFileName = "GeneralLedger_" + timeStamp + ".xlsx";
	    
	    // full path to save file
	    String sOutFile = path + "/" + finalFileName;

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		//System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
//			url = path + "/GeneralLedger.xlsx";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return finalFileName;
	}
	
	private String writeExcelSub(SXSSFWorkbook myWorkBook, String path,GeneralLedgerBean objGeneralLedgerBean) {
//		String sOutFile="";
//		String filename="";
//		String finalFileName="";
		
		String baseName = "";
		
		 if((!objGeneralLedgerBean.getMainAccountCode().equalsIgnoreCase("") && objGeneralLedgerBean.getMainAccountCode()!=null) && (objGeneralLedgerBean.getSubAccountCode().equalsIgnoreCase(""))){
			 baseName = "GeneralLedger_"+objGeneralLedgerBean.getMainAccountCode()+"-"+objGeneralLedgerBean.getAccountHeadName();
		}else if(!objGeneralLedgerBean.getSubAccountCode().equalsIgnoreCase("") && objGeneralLedgerBean.getSubAccountCode()!=null){
			baseName = "GeneralLedger_"+objGeneralLedgerBean.getSubAccountCode()+"-"+objGeneralLedgerBean.getSubAccountName();
		}
		 else {
			 baseName = "GeneralLedger";
			}

		// Timestamp
		 String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
		// FINAL file name
		 String finalFileName = baseName + "_" + timeStamp + ".xlsx";
		
		// Full path (only for saving)
		 String sOutFile = path + "/" + finalFileName;
		 
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
//		String url = "";

//		FileOutputStream fileOut = null;
		//System.out.println("filepath" + sOutFile);
//		try {
//			fileOut = new FileOutputStream(sOutFile);
//			myWorkBook.write(fileOut);
//			 if((!objGeneralLedgerBean.getMainAccountCode().equalsIgnoreCase("") && objGeneralLedgerBean.getMainAccountCode()!=null) && (objGeneralLedgerBean.getSubAccountCode().equalsIgnoreCase(""))){
//					url = path + "/GeneralLedger"+objGeneralLedgerBean.getMainAccountCode()+"-"+objGeneralLedgerBean.getAccountHeadName()+".xlsx";
//					filename="GeneralLedger"+objGeneralLedgerBean.getMainAccountCode()+"-"+objGeneralLedgerBean.getAccountHeadName()+".xlsx";
//				}else if(!objGeneralLedgerBean.getSubAccountCode().equalsIgnoreCase("") && objGeneralLedgerBean.getSubAccountCode()!=null){
//					url = path + "/GeneralLedger"+objGeneralLedgerBean.getSubAccountCode()+"-"+objGeneralLedgerBean.getSubAccountName()+".xlsx";
//					filename="GeneralLedger"+objGeneralLedgerBean.getSubAccountCode()+"-"+objGeneralLedgerBean.getSubAccountName()+".xlsx";
//				}
//			 else{
//			url = path + "/GeneralLedger.xlsx";
//			filename="GeneralLedger.xlsx";
//			}
//			 finalFileName = filename+dateFormattedFileName;
//			objGeneralLedgerBean.setFilename(finalFileName);
//		} catch (IOException e) {
//			e.printStackTrace();
//		} finally {
//			try {
//				fileOut.close();
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//		}
		
		 try (FileOutputStream fileOut = new FileOutputStream(sOutFile)) {
		        myWorkBook.write(fileOut);
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		 
		 objGeneralLedgerBean.setFilename(finalFileName);
		 
		return finalFileName;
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
	public List<GeneralLedgerBean> getSubLedgerReport(GeneralLedgerBean objGeneralLedgerBean) {
		return objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
	}

	//through sub ledger
	@Override
	public GeneralLedgerResultBean exportSubLedgerExcel(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) throws IOException, WriteException {
		

		// TODO Auto-generated method stub
		GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
		List<GeneralLedgerBean> lGeneralLedgerList1 = new ArrayList<>();
		try {

			List<GeneralLedgerBean> objGeneralLedgerOPBean = new ArrayList<>();
			objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalanceSub(objGeneralLedgerBean);
			lGeneralLedgerList1 = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
			
			String Formcode = "F0366";
			String Exporttype=".xls";
			String ExportName="subLedger";
			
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
				font.setFontHeightInPoints((short) 11);
				//font.se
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
	            DataFormat numFormat = workbook.createDataFormat();
	            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
	            usdFormat.cloneStyleFrom(my_style); // Copy existing style
	            usdFormat.setDataFormat(numFormat.getFormat("#,##0.00"));
				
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
				
				XSSFCellStyle my_style12 = (XSSFCellStyle) workbook.createCellStyle();
				my_style12.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style12.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style12.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style12.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style12.setAlignment(my_style.ALIGN_CENTER);
				my_style12.setFillForegroundColor(HSSFColor.YELLOW.index);
				my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
				
				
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
				SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Sub Ledger");
				excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
				
				//HSSFSheet excelSheet = workbook.createSheet("Sub Ledger");

				// set main header
				setExcelMainHeaderSubLedger(excelSheet, my_style,objGeneralLedgerBean);
				
				//setExcelHeaderSubLedger1(excelSheet,my_style12,objGeneralLedgerBean);


				// set header
				setExcelHeaderSubLedger(excelSheet, my_style1,objGeneralLedgerBean);


				
				// set Data
				setExcelRowsSubLedgerWithMultiple(workbook,excelSheet,objGeneralLedgerOPBean, lGeneralLedgerList1,objGeneralLedgerBean, my_style1, my_style2, usdFormat,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align);

//				excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
//				excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
//				excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
//				excelSheet.setColumnWidth(14, 5000);
				for (int i = 0; i < 26; i++) {
					 try {
					        excelSheet.autoSizeColumn(i);
					    } catch (Exception e) {
					        excelSheet.setColumnWidth(i, 3000);
					    }
				}
				// export excell
				String sFileUrl = writeExcelSubLedger(workbook, exportFilesPath);
				objGeneralLedger.setSuccess(true);
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
				
			} catch (Exception e) {
				objGeneralLedger.setSuccess(false);
				e.printStackTrace();
			}
			
			/*if (lGeneralLedgerList.size() > 0) {
				String fName = "/subLedger.xls";
				String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Transaction No", "Transaction Date","Party Inv No","Account name",
							"SubAccountCode","SubAccountName","Narration","Currency","ExchangeRate","Tc Debit","BcDebit","TcCredit","BcCredit","Vessel","Voyage");
					Context context = new Context();
					context.putVar("subLedger", lGeneralLedgerList);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, lGeneralLedgerList, "transactionNo,transactionDate,partyInvoiceNo,accountHeadName,"+
					"subAccountCode,subAccountName,narration,currency,exchangeRate,tcDebit,bcDebit,tcCredit,bcCredit,vesselCode,voyageCode", os);
					objGeneralLedger.setSuccess(true);
				} catch (Exception e) {
					objGeneralLedger.setSuccess(false);
				}
			}*/
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	
		return objGeneralLedger;
	}

	
	public void setExcelHeaderSubLedger1(SXSSFSheet excelSheet, XSSFCellStyle my_style12,GeneralLedgerBean objGeneralLedgerBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			Row row1 = excelSheet.createRow(1);
			row1.setHeight( (short)  350);
			
			Cell comp = row1.createCell(1);
			comp.setCellStyle(my_style12);
			comp.setCellValue("Company");
			
			Cell comp1 = row1.createCell(2);
			comp1.setCellStyle(my_style12);
			comp1.setCellValue(objGeneralLedgerBean.getCompanyCode());
			
			
			Cell cell00 = row1.createCell(4);
			cell00.setCellStyle(my_style12);
			cell00.setCellValue("From Date");
			
			Cell cell0011 = row1.createCell(5);
			cell0011.setCellStyle(my_style12);
			cell0011.setCellValue(objGeneralLedgerBean.getFromDate());
			
			
			
		
			
			
			Cell cell01 = row1.createCell(7);
			cell01.setCellStyle(my_style12);
			cell01.setCellValue("To Date");
			
			Cell cell00113 = row1.createCell(8);
			cell00113.setCellStyle(my_style12);
			cell00113.setCellValue(objGeneralLedgerBean.getToDate());
			

			Cell actn = row1.createCell(10);
			actn.setCellStyle(my_style12);
			actn.setCellValue("Main Account");
			
			Cell actn1 = row1.createCell(11);
			actn1.setCellStyle(my_style12);
			actn1.setCellValue(objGeneralLedgerBean.getMainAccountCode());
			
			Cell subact = row1.createCell(13);
			subact.setCellStyle(my_style12);
			subact.setCellValue("Sub Account Code");
			
			Cell subact1 = row1.createCell(14);
			subact1.setCellStyle(my_style12);
			subact1.setCellValue(objGeneralLedgerBean.getSubAccountCode());
			
			
		
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	/** Position of a ledger column once Local (AED) sits between TC and BC, as on the screen. */
	private int ledgerColumn(boolean showAed, int column) {
		if (!showAed || column < 9) {
			return column;
		}
		// without AED, columns 9 to 16 are: opening BC, opening TC, TC Dr, BC Dr, TC Cr, BC Cr, closing BC, closing TC
		int[] moved = { 11, 9, 12, 14, 15, 17, 20, 18 };
		return column <= 16 ? moved[column - 9] : column + 4;
	}

	public void setExcelHeaderSubLedgerGL(SXSSFSheet excelSheet, SXSSFSheet excelSheet1, XSSFCellStyle my_style1,GeneralLedgerBean objGeneralLedgerBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
		  boolean showAed = objGeneralLedgerBean.isShowAedColumns();
			Row row = excelSheet.createRow(2);
			row.setHeight( (short)  350);
			
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Ledger No");
			
//			Cell cell1 = row.createCell(1);
//			cell1.setCellStyle(my_style1);
//			cell1.setCellValue("Ledger Sequence");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction No");
			
			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Intra Company Voucher No");
			

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Transaction Dt");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Party Inv No");
			
			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Account name");
			
			
			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Narration");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Currency");
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Ex Rate");

			Cell cell10 = row.createCell(ledgerColumn(showAed, 9));
			cell10.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell10.setCellValue("Opening Balance(MYR)");
			}else {
				cell10.setCellValue(showAed ? "Opening Balance BC(USD)" : "Opening Balance(USD)");
			}
			
			Cell cell26 = row.createCell(ledgerColumn(showAed, 10));
			cell26.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell26.setCellValue("Opening Balance(USD)");
			}else {
			cell26.setCellValue(showAed ? "Opening Balance TC" : "Opening Balance(Local)");
			}
			
			Cell cell11 = row.createCell(ledgerColumn(showAed, 11));
			cell11.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell11.setCellValue("Debit(MYR)");
			}else{
			cell11.setCellValue("TC Debit");
			}

			Cell cell12 = row.createCell(ledgerColumn(showAed, 12));
			cell12.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell12.setCellValue("Debit(USD)");
			}else{
			cell12.setCellValue(showAed ? "BC Debit(USD)" : "BC Debit");
			}

			Cell cell13 = row.createCell(ledgerColumn(showAed, 13));
			cell13.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell13.setCellValue("Credit(MYR)");
			}else{
			cell13.setCellValue("TC Credit");
			}
			
			Cell cell14 = row.createCell(ledgerColumn(showAed, 14));
			cell14.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell14.setCellValue("Credit(USD)");
			}else{
			cell14.setCellValue(showAed ? "BC Credit(USD)" : "BC Credit");
			}
			
			Cell cell15 = row.createCell(ledgerColumn(showAed, 15));
			cell15.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell15.setCellValue("Closing Balance(MYR)");
			}else{
				cell15.setCellValue(showAed ? "Closing Balance BC(USD)" : "Closing Balance(USD)");				
			}
			
			Cell cell27 = row.createCell(ledgerColumn(showAed, 16));
			cell27.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell27.setCellValue("Closing Balance(USD)");
			}else{
		
			cell27.setCellValue(showAed ? "Closing Balance TC" : "Closing Balance(Local)");
			}
			
			if (showAed) {
				String[] aedHeadings = { "Opening Balance Local(AED)", "Local Debit(AED)", "Local Credit(AED)", "Closing Balance Local(AED)" };
				for (int i = 0; i < aedHeadings.length; i++) {
					Cell aedHeading = row.createCell(10 + 3 * i);
					aedHeading.setCellStyle(my_style1);
					aedHeading.setCellValue(aedHeadings[i]);
				}

				// the screen's colours: TC blue, Local (AED) green, BC (USD) amber
				int[][] tones = { { 217, 237, 247 }, { 223, 240, 216 }, { 252, 248, 227 } };
				XSSFCellStyle[] toned = new XSSFCellStyle[tones.length];
				for (int i = 0; i < tones.length; i++) {
					toned[i] = (XSSFCellStyle) excelSheet.getWorkbook().createCellStyle();
					toned[i].cloneStyleFrom(my_style1);
					toned[i].setFillForegroundColor(new XSSFColor(new java.awt.Color(tones[i][0], tones[i][1], tones[i][2])));
				}
				// columns 9 to 20 run TC, Local, BC for each of opening, debit, credit and closing
				for (int column = 9; column <= 20; column++) {
					row.getCell(column).setCellStyle(toned[(column - 9) % 3]);
				}
			}

			Cell cell16 = row.createCell(ledgerColumn(showAed, 17));
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("Vessel");
			
			Cell cell17 = row.createCell(ledgerColumn(showAed, 18));
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("Voyage");
			
			Cell cell18 = row.createCell(ledgerColumn(showAed, 19));
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Service");
			
			Cell cell19 = row.createCell(ledgerColumn(showAed, 20));
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("POL");
			
			Cell cell20 = row.createCell(ledgerColumn(showAed, 21));
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("POD");
			
			Cell cell21 = row.createCell(ledgerColumn(showAed, 22));
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Posted By");

			Cell cell22 = row.createCell(ledgerColumn(showAed, 23));
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Status");
			
			Cell cell23 = row.createCell(ledgerColumn(showAed, 24));
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("Allocated To");
			
			Cell cell24 = row.createCell(ledgerColumn(showAed, 25));
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("Allocated To2");
			
			
			if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			Cell cell256 = row.createCell(ledgerColumn(showAed, 26));
			cell256.setCellStyle(my_style1);
			cell256.setCellValue("Activity type");
			
//			Cell cell257 = row.createCell(ledgerColumn(showAed, 27));
//			cell257.setCellStyle(my_style1);
//			cell257.setCellValue("Nature");
			
			Cell cell258 = row.createCell(ledgerColumn(showAed, 27));
			cell258.setCellStyle(my_style1);
			cell258.setCellValue("Intercompany JV");
			
			}
			
//			Cell cell256 = row.createCell(ledgerColumn(showAed, 26));
//			cell256.setCellStyle(my_style1);
//			cell256.setCellValue("Nature");
			
			Cell cell257 = row.createCell(ledgerColumn(showAed, 26));
			cell257.setCellStyle(my_style1);
			cell257.setCellValue("Intercompany JV");
			// Second Sheet

						Row row1 = excelSheet1.createRow((short) 2);
						row1.setHeight((short) 350);

						Cell cellOne = row1.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");

						Cell cellTwo = row1.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

						Row row2 = excelSheet1.createRow((short) 3);
						row2.setHeight((short) 350);

						Cell cellThree = row2.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");

						Cell cellFour = row2.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

						Row row3 = excelSheet1.createRow((short) 4);
						row3.setHeight((short) 350);

						Cell cellFive = row3.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");

						Cell cellSix = row3.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());

						Row row4 = excelSheet1.createRow((short) 5);
						row4.setHeight((short) 350);

						Cell cellSeven = row4.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DOWNLOADED USER");

						Cell cellEight = row4.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

						Row row5 = excelSheet1.createRow((short) 6);
						row5.setHeight((short) 350);

						Cell cellNine = row5.createCell(2);
						cellNine.setCellStyle(my_style1);
						cellNine.setCellValue("EXPORTED TIME");

						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
						LocalDateTime now = LocalDateTime.now();

						Cell cellTen = row5.createCell(3);
						cellTen.setCellStyle(my_style1);
						cellTen.setCellValue(dtf.format(now));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	public void setExcelHeaderSubLedgerGLCurrBased(SXSSFSheet excelSheet, SXSSFSheet excelSheet1,
	        XSSFCellStyle my_style1, GeneralLedgerBean objGeneralLedgerBean) {

	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {

	        // ===============================
	        // Currency Type Validation
	        // ===============================
	        String currencyType = objGeneralLedgerBean.getCurrencyType(); // USD / TC / AED
	        if (currencyType == null || "".equalsIgnoreCase(currencyType)) {
	            currencyType = "USD";
	        }

	        String curLabel = "USD";
	        if ("TC".equalsIgnoreCase(currencyType)) {
	            curLabel = "TC";
	        } else if ("AED".equalsIgnoreCase(currencyType)) {
	            curLabel = "AED";
	        }

	        // ===============================
	        // Company Name
	        // ===============================
	        String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        // ===============================
	        // Header Row
	        // ===============================
	        Row row = excelSheet.createRow(2);
	        row.setHeight((short) 350);

	        Cell cell0 = row.createCell(0);
	        cell0.setCellStyle(my_style1);
	        cell0.setCellValue("Ledger No");

	        Cell cell2 = row.createCell(1);
	        cell2.setCellStyle(my_style1);
	        cell2.setCellValue("Transaction No");

	        Cell cell3 = row.createCell(2);
	        cell3.setCellStyle(my_style1);
	        cell3.setCellValue("Intra Company Voucher No");

	        Cell cell4 = row.createCell(3);
	        cell4.setCellStyle(my_style1);
	        cell4.setCellValue("Transaction Dt");

	        Cell cell5 = row.createCell(4);
	        cell5.setCellStyle(my_style1);
	        cell5.setCellValue("Party Inv No");

	        Cell cell6 = row.createCell(5);
	        cell6.setCellStyle(my_style1);
	        cell6.setCellValue("Account name");

	        Cell cell7 = row.createCell(6);
	        cell7.setCellStyle(my_style1);
	        cell7.setCellValue("Narration");

	        Cell cell8 = row.createCell(7);
	        cell8.setCellStyle(my_style1);
	        cell8.setCellValue("Currency");

	        Cell cell9 = row.createCell(8);
	        cell9.setCellStyle(my_style1);
	        cell9.setCellValue("Ex Rate");

	        // ==================================================
	        // Currency Block (9 to 16) - Dynamic
	        // ==================================================

	     Cell c9 = row.createCell(9);
	     c9.setCellStyle(my_style1);
	     c9.setCellValue("Opening Debit (" + curLabel + ")");

	     Cell c10 = row.createCell(10);
	     c10.setCellStyle(my_style1);
	     c10.setCellValue("Opening Credit (" + curLabel + ")");

	     Cell c11 = row.createCell(11);
	     c11.setCellStyle(my_style1);
	     c11.setCellValue("Opening Balance (" + curLabel + ")");

	     // Movement
	     Cell c12 = row.createCell(12);
	     c12.setCellStyle(my_style1);
	     c12.setCellValue("Debit (" + curLabel + ")");

	     Cell c13 = row.createCell(13);
	     c13.setCellStyle(my_style1);
	     c13.setCellValue("Credit (" + curLabel + ")");

	     // Closing
	     Cell c14 = row.createCell(14);
	     c14.setCellStyle(my_style1);
	     c14.setCellValue("Closing Debit (" + curLabel + ")");

	     Cell c15 = row.createCell(15);
	     c15.setCellStyle(my_style1);
	     c15.setCellValue("Closing Credit (" + curLabel + ")");

	     Cell c16 = row.createCell(16);
	     c16.setCellStyle(my_style1);
	     c16.setCellValue("Closing Balance (" + curLabel + ")");


	        // ==================================================

	        Cell cell16 = row.createCell(17);
	        cell16.setCellStyle(my_style1);
	        cell16.setCellValue("Vessel");

	        Cell cell17 = row.createCell(18);
	        cell17.setCellStyle(my_style1);
	        cell17.setCellValue("Voyage");

	        Cell cell18 = row.createCell(19);
	        cell18.setCellStyle(my_style1);
	        cell18.setCellValue("Service");

	        Cell cell19 = row.createCell(20);
	        cell19.setCellStyle(my_style1);
	        cell19.setCellValue("POL");

	        Cell cell20 = row.createCell(21);
	        cell20.setCellStyle(my_style1);
	        cell20.setCellValue("POD");

	        Cell cell21 = row.createCell(22);
	        cell21.setCellStyle(my_style1);
	        cell21.setCellValue("Posted By");

	        Cell cell22 = row.createCell(23);
	        cell22.setCellStyle(my_style1);
	        cell22.setCellValue("Status");

	        Cell cell23 = row.createCell(24);
	        cell23.setCellStyle(my_style1);
	        cell23.setCellValue("Allocated To");

	        Cell cell24 = row.createCell(25);
	        cell24.setCellStyle(my_style1);
	        cell24.setCellValue("Allocated To2");

	        if (objGeneralLedgerBean.getActivityCode() != null && !"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())) {

	            Cell cell256 = row.createCell(26);
	            cell256.setCellStyle(my_style1);
	            cell256.setCellValue("Activity type");

//	            Cell cell257 = row.createCell(27);
//	            cell257.setCellStyle(my_style1);
//	            cell257.setCellValue("Nature");

	            Cell cell258 = row.createCell(27);
	            cell258.setCellStyle(my_style1);
	            cell258.setCellValue("Intercompany JV");
	        }

//	        Cell cell256 = row.createCell(26);
//	        cell256.setCellStyle(my_style1);
//	        cell256.setCellValue("Nature");

	        Cell cell257 = row.createCell(26);
	        cell257.setCellStyle(my_style1);
	        cell257.setCellValue("Intercompany JV");

	        // ===============================
	        // Second Sheet
	        // ===============================
	        Row row1 = excelSheet1.createRow((short) 2);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

	        Row row2 = excelSheet1.createRow((short) 3);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

	        Row row3 = excelSheet1.createRow((short) 4);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet1.createRow((short) 5);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DOWNLOADED USER");

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

	        Row row5 = excelSheet1.createRow((short) 6);
	        row5.setHeight((short) 350);

	        Cell cellNine = row5.createCell(2);
	        cellNine.setCellStyle(my_style1);
	        cellNine.setCellValue("EXPORTED TIME");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellTen = row5.createCell(3);
	        cellTen.setCellStyle(my_style1);
	        cellTen.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void setExcelHeaderSubLedger(SXSSFSheet excelSheet, XSSFCellStyle my_style1,GeneralLedgerBean objGeneralLedgerBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
		
		
			
			

			Row row = excelSheet.createRow(3);
			row.setHeight( (short)  350);
			
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Ledger No");
			
			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ledger Sequence");
			
			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Transaction No");
			
			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Intra Company Voucher No");
			

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Transaction Dt");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Party Inv No");
			
			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Account name");
			
			
			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Narration");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Currency");
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Ex Rate");

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell10.setCellValue("Opening Balance(MYR)");
			}else {
				cell10.setCellValue("Opening Balance(USD)");
			}
			
			Cell cell26 = row.createCell(11);
			cell26.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell26.setCellValue("Opening Balance(USD)");
			}else {
			cell26.setCellValue("Opening Balance(Local)");
			}
			
			Cell cell11 = row.createCell(12);
			cell11.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell11.setCellValue("Debit(MYR)");
			}else{
			cell11.setCellValue("TC Debit");
			}

			Cell cell12 = row.createCell(13);
			cell12.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell12.setCellValue("Debit(USD)");
			}else{
			cell12.setCellValue("BC Debit");
			}

			Cell cell13 = row.createCell(14);
			cell13.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell13.setCellValue("Credit(MYR)");
			}else{
			cell13.setCellValue("TC Credit");
			}
			
			Cell cell14 = row.createCell(15);
			cell14.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell14.setCellValue("Credit(USD)");
			}else{
			cell14.setCellValue("BC Credit");
			}
			
			Cell cell15 = row.createCell(16);
			cell15.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell15.setCellValue("Closing Balance(MYR)");
			}else{
				cell15.setCellValue("Closing Balance(USD)");				
			}
			
			Cell cell27 = row.createCell(17);
			cell27.setCellStyle(my_style1);
			if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell27.setCellValue("Closing Balance(USD)");
			}else{
		
			cell27.setCellValue("Closing Balance(Local)");
			}
			
			Cell cell16 = row.createCell(18);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("Vessel");
			
			Cell cell17 = row.createCell(19);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("Voyage");
			
			Cell cell18 = row.createCell(20);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Service");
			
			Cell cell19 = row.createCell(21);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("POL");
			
			Cell cell20 = row.createCell(22);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("POD");
			
			Cell cell21 = row.createCell(23);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Posted By");

			Cell cell22 = row.createCell(24);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Status");
			
			Cell cell23 = row.createCell(25);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("Allocated To");
			
			Cell cell24 = row.createCell(26);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("Allocated To2");
			
			Cell cell25 = row.createCell(27);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("Due Date");
			

			Cell cell255 = row.createCell(28);
			cell255.setCellStyle(my_style1);
			cell255.setCellValue("Alloted Status");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//sub ledger
	public void setExcelRowsSubLedgerWithMultiple(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<GeneralLedgerBean> objGeneralLedgerBeanOP,List<GeneralLedgerBean> lGeneralLedgerList1,GeneralLedgerBean objGeneralLedgerBean,XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style_green, XSSFCellStyle my_style_green_right_align, XSSFCellStyle my_style_red, XSSFCellStyle my_style_red_right_align) {
		int record = 4, sno = 1;
		double totalBcCredit =0.00;
		double totalBcDebit =0.00;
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
			
				/*Row rowah = excelSheet.createRow( record++);
				rowah.setHeight(  (short) 350);*/
				
				for(GeneralLedgerBean op : objGeneralLedgerBeanOP){
					Row rowah = excelSheet.createRow( record++);
					rowah.setHeight( (short)  350);
					if(op.getSubAccountCode().equalsIgnoreCase("") || op.getSubAccountCode().equalsIgnoreCase("-" ) || op.getSubAccountCode() == null ){
						objGeneralLedgerBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());
						 objGeneralLedgerBean.setSubAccountName(lGeneralLedgerList1.get(0).getSubAccountName());

					}
					else{
						objGeneralLedgerBean.setSubAccountCode(op.getSubAccountCode());
						objGeneralLedgerBean.setSubAccountName(op.getSubAccountName());

					}
				
					String sOpening_Balance=objGeneralLedgerBean.getSubAccountCode() +"-" +objGeneralLedgerBean.getSubAccountName();
					
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 7));
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 8, 9));
					
					Cell cellop = rowah.createCell( 0);
					cellop.setCellValue(sOpening_Balance);
					cellop.setCellStyle(my_style_green);
					
					Cell cellop6 = rowah.createCell( 8);
					cellop6.setCellValue("Opening Balance(USD) ");
					cellop6.setCellStyle(my_style_green);
					
					Cell cellop8 = rowah.createCell( 10);
					cellop8.setCellValue(op.getOpeningBalance());
					cellop8.setCellStyle(my_style_green_right_align);
					
					//rowah.createCell(9).setCellStyle(my_style2);
					//rowah.createCell(10).setCellStyle(my_style2);
					rowah.createCell(11).setCellStyle(my_style2);
					rowah.createCell(12).setCellStyle(my_style2);
					rowah.createCell(13).setCellStyle(my_style2);
					rowah.createCell(14).setCellStyle(my_style2);
					rowah.createCell(15).setCellStyle(my_style2);
					rowah.createCell(16).setCellStyle(my_style2);
					rowah.createCell(17).setCellStyle(my_style2);
					rowah.createCell(18).setCellStyle(my_style2);
					rowah.createCell(19).setCellStyle(my_style2);
					rowah.createCell(20).setCellStyle(my_style2);
					rowah.createCell(21).setCellStyle(my_style2);
					rowah.createCell(22).setCellStyle(my_style2);
					rowah.createCell(23).setCellStyle(my_style2);
					rowah.createCell(24).setCellStyle(my_style2);
					rowah.createCell(25).setCellStyle(my_style2);
					List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
					
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport1(objGeneralLedgerBean);

					//lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport1(objGeneralLedgerBean);
					if (lGeneralLedgerList.size() > 0) {
						for (GeneralLedgerBean objGeneralLedgerTransBean : lGeneralLedgerList) {
							Row rowsg = excelSheet.createRow( record++);
							rowsg.setHeight( (short)  350);
	
							Cell cellah0 = rowsg.createCell(0);
							cellah0.setCellStyle(my_style2);
							cellah0.setCellValue(objGeneralLedgerTransBean.getLedgerNo());
							
							Cell cellah1 = rowsg.createCell(1);
							cellah1.setCellStyle(my_style2);
							cellah1.setCellValue(objGeneralLedgerTransBean.getLedgerSeq());
	
							Cell cellah2 = rowsg.createCell(2);
							cellah2.setCellStyle(my_style2);
							cellah2.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionNo()));
							
							Cell cellah3 = rowsg.createCell(3);
							cellah3.setCellStyle(my_style2);
							cellah3.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoucherNo()));
							
							/*Cell cellah1 = rowsg.createCell(1);
							cellah1.setCellStyle(my_style2);
							cellah1.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));*/
							
							DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
							Date date = format.parse(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));
							Cell cellah4 = rowsg.createCell(4);
							cellah4.setCellStyle(dateCellStyle2);
							cellah4.setCellValue(date);
							
							Cell cellah5 = rowsg.createCell(5);
							cellah5.setCellStyle(my_style2);
							cellah5.setCellValue(checkNullValue(objGeneralLedgerTransBean.getPartyInvoiceNo()));
							
							Cell cellah6 = rowsg.createCell(6);
							cellah6.setCellStyle(my_style2);
							cellah6.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAccountHeadName()));
							
							Cell cellah7 = rowsg.createCell(7);
							cellah7.setCellStyle(my_style2);
							cellah7.setCellValue(checkNullValue(objGeneralLedgerTransBean.getNarration()));
							
							Cell cellah8 = rowsg.createCell(8);
							cellah8.setCellStyle(my_style2);
							cellah8.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCurrency()));
							
							Cell cellah9 = rowsg.createCell(9);
							cellah9.setCellStyle(my_style3);
							cellah9.setCellValue(objGeneralLedgerTransBean.getExchangeRate());
							
							Cell cellah10 = rowsg.createCell(10);
							cellah10.setCellStyle(my_style3);
							
							Cell cellah101 = rowsg.createCell(11);
							cellah101.setCellStyle(my_style3);
	
							Cell cellah11 = rowsg.createCell(12);
							cellah11.setCellStyle(my_style3);
							cellah11.setCellValue(objGeneralLedgerTransBean.getTcDebit());
							
							Cell cellah12 = rowsg.createCell(13);
							cellah12.setCellStyle(my_style3);
							cellah12.setCellValue(objGeneralLedgerTransBean.getBcDebit());
							totalBcDebit = totalBcDebit + objGeneralLedgerTransBean.getBcDebit();
							
							Cell cellah13 = rowsg.createCell(14);
							cellah13.setCellStyle(my_style3);
							cellah13.setCellValue(objGeneralLedgerTransBean.getTcCredit());
							
							Cell cellah14 = rowsg.createCell(15);
							cellah14.setCellStyle(my_style3);
							cellah14.setCellValue(objGeneralLedgerTransBean.getBcCredit());
							totalBcCredit = totalBcCredit + objGeneralLedgerTransBean.getBcCredit();
	
							Cell cellah15 = rowsg.createCell(16);
							cellah15.setCellStyle(my_style3);
							

							Cell cellah151 = rowsg.createCell(17);
							cellah151.setCellStyle(my_style3);
							
							Cell cellah16 = rowsg.createCell(18);
							cellah16.setCellStyle(my_style2);
							cellah16.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVesselCode()));
							
							Cell cellah17 = rowsg.createCell(19);
							cellah17.setCellStyle(my_style2);
							cellah17.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoyageCode()));
							
							Cell cellah18 = rowsg.createCell(20);
							cellah18.setCellStyle(my_style2);
							cellah18.setCellValue(checkNullValue(objGeneralLedgerTransBean.getSectorCode()));
							
							Cell cellah19 = rowsg.createCell(21);
							cellah19.setCellStyle(my_style2);
							if((objGeneralLedgerTransBean.getPol()) == null || String.valueOf(objGeneralLedgerTransBean.getPol()).equalsIgnoreCase("null"))
								cellah19.setCellValue("");
							else
								cellah19.setCellValue(objGeneralLedgerTransBean.getPol());
							
							Cell cellah20 = rowsg.createCell(22);
							cellah20.setCellStyle(my_style2);
							if((objGeneralLedgerTransBean.getPod()) == null || String.valueOf(objGeneralLedgerTransBean.getPod()).equalsIgnoreCase("null"))
								cellah20.setCellValue("");
							else
								cellah20.setCellValue(objGeneralLedgerTransBean.getPod());
							
							Cell cellah21 = rowsg.createCell(23);
							cellah21.setCellStyle(my_style2);
							cellah21.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCreatedBy()));
							
							Cell cellah22 = rowsg.createCell(24);
							cellah22.setCellStyle(my_style2);
							cellah22.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocationStatus()));
							
							Cell cellah23 = rowsg.createCell(25);
							cellah23.setCellStyle(my_style2);
							cellah23.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo()));
							
							Cell cellah24 = rowsg.createCell(26);
							cellah24.setCellStyle(my_style2);
							cellah24.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo2()));
							
							Cell cellah25 = rowsg.createCell(27);
							cellah25.setCellStyle(my_style2);
							if(objGeneralLedgerTransBean.getDueDate() != null && objGeneralLedgerTransBean.getDueDate() != ""){
								cellah25.setCellValue(objGeneralLedgerTransBean.getDueDate());
							}else
								cellah25.setCellValue(checkNullValue(null));
						
	
						Cell cellah26 = rowsg.createCell(28);
						cellah26.setCellStyle(my_style2);
							cellah26.setCellValue(objGeneralLedgerTransBean.getStatus());
					
                          
						
					}
					
					}
					
					Row rowcb = excelSheet.createRow( record++);
					rowcb.setHeight( (short)  350);
					 double closingbalance=0.00;
	                    closingbalance = op.getOpeningBalance() + totalBcDebit - totalBcCredit ;
					
					
					String sClosing_Balance=objGeneralLedgerBean.getSubAccountCode() +"-" +objGeneralLedgerBean.getSubAccountName();
					
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 7));
					excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 8, 9));
					
					Cell cellcp = rowcb.createCell( 0);
					cellcp.setCellValue(sClosing_Balance);
					cellcp.setCellStyle(my_style_red);
					
					
				
				
					Cell cellcp6 = rowcb.createCell( 8);
					cellcp6.setCellValue("Closing Balance(USD) ");
					cellcp6.setCellStyle(my_style_red);
					
					//rowcb.createCell(8).setCellStyle(my_style2);
					//rowcb.createCell(9).setCellStyle(my_style2);
					rowcb.createCell(10).setCellStyle(my_style2);
					rowcb.createCell(11).setCellStyle(my_style2);
					rowcb.createCell(12).setCellStyle(my_style2);
					rowcb.createCell(13).setCellStyle(my_style2);
					rowcb.createCell(14).setCellStyle(my_style2);
					rowcb.createCell(14).setCellStyle(my_style2);
					
					Cell cellcp13 = rowcb.createCell(16);
					cellcp13.setCellValue(closingbalance);
					cellcp13.setCellStyle(my_style_red_right_align);
//					  cellcp13.setCellValue(closingbalance);


	              if(lGeneralLedgerList.get(0).getStatus().equalsIgnoreCase("")){
						
	             	  cellcp13.setCellValue(op.getClosingBalance());

						
					}
	              else if(lGeneralLedgerList.size()>0 && lGeneralLedgerList.get(0).getStatus().equalsIgnoreCase("Allocated") || lGeneralLedgerList.get(0).getStatus().equalsIgnoreCase("Un Allocated")){
	            	  cellcp13.setCellValue(closingbalance);
	              }
					
					
					
					
					//rowcb.createCell(14).setCellStyle(my_style2);
					//rowcb.createCell(15).setCellStyle(my_style2);
				//	rowcb.createCell(16).setCellStyle(my_style2);
					rowcb.createCell(17).setCellStyle(my_style2);
					rowcb.createCell(18).setCellStyle(my_style2);
					rowcb.createCell(19).setCellStyle(my_style2);
					rowcb.createCell(20).setCellStyle(my_style2);
					rowcb.createCell(21).setCellStyle(my_style2);
					rowah.createCell(22).setCellStyle(my_style2);
					rowah.createCell(23).setCellStyle(my_style2);
					rowah.createCell(24).setCellStyle(my_style2);
					rowah.createCell(25).setCellStyle(my_style2);
			}
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsSubLedger(SXSSFWorkbook workbook,SXSSFSheet excelSheet, GeneralLedgerBean objGeneralLedgerBeanOP, GeneralLedgerBean objGeneralLedgerBean,List<GeneralLedgerBean> lGeneralLedgerList, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style_green, XSSFCellStyle my_style_green_right_align, XSSFCellStyle my_style_red, XSSFCellStyle my_style_red_right_align) {
		int record = 3, sno = 1;
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
				dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			
				boolean showAed = objGeneralLedgerBean.isShowAedColumns();
			Row rowah = excelSheet.createRow( record++);
				rowah.setHeight(  (short) 350);
				if(objGeneralLedgerBeanOP.getSubAccountCode().equalsIgnoreCase("") || objGeneralLedgerBeanOP.getSubAccountCode().equalsIgnoreCase("-" ) || objGeneralLedgerBeanOP.getSubAccountCode() == null ){
					objGeneralLedgerBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());
					 objGeneralLedgerBean.setSubAccountName(lGeneralLedgerList.get(0).getSubAccountName());
				}
				else{
					objGeneralLedgerBean.setSubAccountCode(objGeneralLedgerBeanOP.getSubAccountCode());
					objGeneralLedgerBean.setSubAccountName(objGeneralLedgerBeanOP.getSubAccountName());

				}
				
				String sOpening_Balance=objGeneralLedgerBean.getSubAccountCode() +"-"+objGeneralLedgerBean.getSubAccountName();
				
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 6));
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 7, 8));
				
				Cell cellop = rowah.createCell( 0);
				cellop.setCellValue(sOpening_Balance);
				cellop.setCellStyle(my_style_green);
				
				Cell cellop6 = rowah.createCell(7);
				cellop6.setCellValue(showAed ? "Opening Balance" : "Opening Balance(USD) ");
				cellop6.setCellStyle(my_style_green);
				
				Cell cellop8 = rowah.createCell(ledgerColumn(showAed, 9));
				
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellop8.setCellValue(objGeneralLedgerBeanOP.getOpeningBalanceTC());
					cellop8.setCellStyle(my_style_green_right_align);
				}
				else{
				cellop8.setCellValue(objGeneralLedgerBeanOP.getOpeningBalance());
				cellop8.setCellStyle(my_style_green_right_align);
				}
				
				Cell cellop25 = rowah.createCell(ledgerColumn(showAed, 10));
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellop25.setCellValue(objGeneralLedgerBeanOP.getOpeningBalance());
					cellop25.setCellStyle(my_style_green_right_align);
				}
				else{
				cellop25.setCellValue(objGeneralLedgerBeanOP.getOpeningBalanceTC());
				cellop25.setCellStyle(my_style_green_right_align);
				}
				
				//rowah.createCell(ledgerColumn(showAed, 9)).setCellStyle(my_style2);
				//rowah.createCell(ledgerColumn(showAed, 10)).setCellStyle(my_style2);
				if (showAed) {
				Cell aedOpening = rowah.createCell(10);
				aedOpening.setCellValue(objGeneralLedgerBeanOP.getAedopeningbalance());
				aedOpening.setCellStyle(my_style_green_right_align);
				rowah.createCell(13).setCellStyle(my_style2);
				rowah.createCell(16).setCellStyle(my_style2);
				rowah.createCell(19).setCellStyle(my_style2);
			}
			rowah.createCell(ledgerColumn(showAed, 11)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 12)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 13)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 14)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 15)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 16)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 17)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 18)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 19)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 20)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 21)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 22)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 23)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 24)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 25)).setCellStyle(my_style2);
				if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
					rowah.createCell(ledgerColumn(showAed, 26)).setCellStyle(my_style2);
					rowah.createCell(ledgerColumn(showAed, 27)).setCellStyle(my_style2);
					rowah.createCell(ledgerColumn(showAed, 28)).setCellStyle(my_style2);
				}
				rowah.createCell(ledgerColumn(showAed, 26)).setCellStyle(my_style2);
				if (lGeneralLedgerList.size() > 0) {
					for (GeneralLedgerBean objGeneralLedgerTransBean : lGeneralLedgerList) {
						Row rowsg = excelSheet.createRow( record++);
						rowsg.setHeight( (short)  350);

						Cell cellah0 = rowsg.createCell(0);
						cellah0.setCellStyle(my_style2);
						cellah0.setCellValue(objGeneralLedgerTransBean.getLedgerNo());
						
//						Cell cellah1 = rowsg.createCell(1);
//						cellah1.setCellStyle(my_style2);
//						cellah1.setCellValue(objGeneralLedgerTransBean.getLedgerSeq());

						Cell cellah2 = rowsg.createCell(1);
						cellah2.setCellStyle(my_style2);
						cellah2.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionNo()));
						
						Cell cellah3 = rowsg.createCell(2);
						cellah3.setCellStyle(my_style2);
						cellah3.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoucherNo()));
						
						/*Cell cellah1 = rowsg.createCell(1);
						cellah1.setCellStyle(my_style2);
						cellah1.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));*/
						
						DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
						Date date = format.parse(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));
						Cell cellah4 = rowsg.createCell(3);
						cellah4.setCellStyle(dateCellStyle2);
						cellah4.setCellValue(date);
						
						Cell cellah5 = rowsg.createCell(4);
						cellah5.setCellStyle(my_style2);
						cellah5.setCellValue(checkNullValue(objGeneralLedgerTransBean.getPartyInvoiceNo()));
						
						Cell cellah6 = rowsg.createCell(5);
						cellah6.setCellStyle(my_style2);
						cellah6.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAccountHeadName()));
						
						Cell cellah7 = rowsg.createCell(6);
						cellah7.setCellStyle(my_style2);
						cellah7.setCellValue(checkNullValue(objGeneralLedgerTransBean.getNarration()));
						
						Cell cellah8 = rowsg.createCell(7);
						cellah8.setCellStyle(my_style2);
						cellah8.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCurrency()));
						
						Cell cellah9 = rowsg.createCell(8);
						cellah9.setCellStyle(my_style3);
						cellah9.setCellValue(objGeneralLedgerTransBean.getExchangeRate());
						
						if (showAed) {
						Cell aedDebit = rowsg.createCell(13);
						aedDebit.setCellStyle(my_style3);
						aedDebit.setCellValue(objGeneralLedgerTransBean.getAeddebit());
						Cell aedCredit = rowsg.createCell(16);
						aedCredit.setCellStyle(my_style3);
						aedCredit.setCellValue(objGeneralLedgerTransBean.getAedcredit());
						rowsg.createCell(10).setCellStyle(my_style3);
						rowsg.createCell(19).setCellStyle(my_style3);
					}

					Cell cellah10 = rowsg.createCell(ledgerColumn(showAed, 9));
						cellah10.setCellStyle(my_style3);
						
					Cell cellah25 = rowsg.createCell(ledgerColumn(showAed, 10));
					cellah25.setCellStyle(my_style3);

						Cell cellah11 = rowsg.createCell(ledgerColumn(showAed, 11));
						cellah11.setCellStyle(my_style3);
						cellah11.setCellValue(objGeneralLedgerTransBean.getTcDebit());
						
						Cell cellah12 = rowsg.createCell(ledgerColumn(showAed, 12));
						cellah12.setCellStyle(my_style3);
						cellah12.setCellValue(objGeneralLedgerTransBean.getBcDebit());
						
						Cell cellah13 = rowsg.createCell(ledgerColumn(showAed, 13));
						cellah13.setCellStyle(my_style3);
						cellah13.setCellValue(objGeneralLedgerTransBean.getTcCredit());
						
						Cell cellah14 = rowsg.createCell(ledgerColumn(showAed, 14));
						cellah14.setCellStyle(my_style3);
						cellah14.setCellValue(objGeneralLedgerTransBean.getBcCredit());

						Cell cellah15 = rowsg.createCell(ledgerColumn(showAed, 15));
						cellah15.setCellStyle(my_style3);
						
						Cell cellah26 = rowsg.createCell(ledgerColumn(showAed, 16));
						cellah26.setCellStyle(my_style3);
						
						Cell cellah16 = rowsg.createCell(ledgerColumn(showAed, 17));
						cellah16.setCellStyle(my_style2);
						cellah16.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVesselCode()));
						
						Cell cellah17 = rowsg.createCell(ledgerColumn(showAed, 18));
						cellah17.setCellStyle(my_style2);
						cellah17.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoyageCode()));
						
						Cell cellah18 = rowsg.createCell(ledgerColumn(showAed, 19));
						cellah18.setCellStyle(my_style2);
						cellah18.setCellValue(checkNullValue(objGeneralLedgerTransBean.getSectorCode()));
						
						Cell cellah19 = rowsg.createCell(ledgerColumn(showAed, 20));
						cellah19.setCellStyle(my_style2);
						if((objGeneralLedgerTransBean.getPol()) == null || String.valueOf(objGeneralLedgerTransBean.getPol()).equalsIgnoreCase("null"))
							cellah19.setCellValue("");
						else
							cellah19.setCellValue(objGeneralLedgerTransBean.getPol());
						
						Cell cellah20 = rowsg.createCell(ledgerColumn(showAed, 21));
						cellah20.setCellStyle(my_style2);
						if((objGeneralLedgerTransBean.getPod()) == null || String.valueOf(objGeneralLedgerTransBean.getPod()).equalsIgnoreCase("null"))
							cellah20.setCellValue("");
						else
							cellah20.setCellValue(objGeneralLedgerTransBean.getPod());
						
						Cell cellah21 = rowsg.createCell(ledgerColumn(showAed, 22));
						cellah21.setCellStyle(my_style2);
						cellah21.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCreatedBy()));
						
						Cell cellah22 = rowsg.createCell(ledgerColumn(showAed, 23));
						cellah22.setCellStyle(my_style2);
						cellah22.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocationStatus()));
						
						Cell cellah23 = rowsg.createCell(ledgerColumn(showAed, 24));
						cellah23.setCellStyle(my_style2);
						cellah23.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo()));
						
						Cell cellah24 = rowsg.createCell(ledgerColumn(showAed, 25));
						cellah24.setCellStyle(my_style2);
						cellah24.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo2()));
						
						if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
						Cell cell24 = rowsg.createCell(ledgerColumn(showAed, 26));
						cell24.setCellStyle(my_style2);
						cell24.setCellValue(checkNullValue(objGeneralLedgerBean.getActivityname()));
						
//						Cell cell241 = rowsg.createCell(ledgerColumn(showAed, 27));
//						cell241.setCellStyle(my_style2);
//						cell241.setCellValue(objGeneralLedgerTransBean.getTradeflag());
						
						Cell cell242 = rowsg.createCell(ledgerColumn(showAed, 27));
						cell242.setCellStyle(my_style2);
						cell242.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
						}
						
//						Cell cell24 = rowsg.createCell(ledgerColumn(showAed, 26));
//						cell24.setCellStyle(my_style2);
//						cell24.setCellValue(objGeneralLedgerTransBean.getTradeflag());
						
						Cell cell242 = rowsg.createCell(ledgerColumn(showAed, 26));
						cell242.setCellStyle(my_style2);
						cell242.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
					}

				}
				
				
				
				Row rowcb = excelSheet.createRow( record++);
				rowcb.setHeight( (short)  350);
				
				String sClosing_Balance=objGeneralLedgerBeanOP.getSubAccountCode() +"-"+objGeneralLedgerBeanOP.getSubAccountName();
				
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 0, 6));
				excelSheet.addMergedRegion(new CellRangeAddress(record-1, record-1, 7, 8));
				
				Cell cellcp = rowcb.createCell(0);
				cellcp.setCellValue(sClosing_Balance);
				cellcp.setCellStyle(my_style_red);
				
				Cell cellcp6 = rowcb.createCell(7);
				cellcp6.setCellValue(showAed ? "Closing Balance" : "Closing Balance(USD) ");
				cellcp6.setCellStyle(my_style_red);
				
				//rowcb.createCell(8).setCellStyle(my_style2);
				//rowcb.createCell(ledgerColumn(showAed, 9)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 10)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 11)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 12)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 13)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 14)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 15)).setCellStyle(my_style2);
				
				Cell cellcp13 = rowcb.createCell(ledgerColumn(showAed, 15));
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellcp13.setCellValue(objGeneralLedgerBeanOP.getClosingBalanceTC());
					cellcp13.setCellStyle(my_style_red_right_align);
				}
				else{
				cellcp13.setCellValue(objGeneralLedgerBeanOP.getClosingBalance());
				cellcp13.setCellStyle(my_style_red_right_align);
				}
				
				Cell cellcp26 = rowcb.createCell(ledgerColumn(showAed, 16));
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cellcp26.setCellValue(objGeneralLedgerBeanOP.getClosingBalance());
					cellcp26.setCellStyle(my_style_red_right_align);
				}
				else{
				cellcp26.setCellValue(objGeneralLedgerBeanOP.getClosingBalanceTC());
				cellcp26.setCellStyle(my_style_red_right_align);
				}
				
				//rowcb.createCell(ledgerColumn(showAed, 14)).setCellStyle(my_style2);
				//rowcb.createCell(ledgerColumn(showAed, 15)).setCellStyle(my_style2);
				//rowcb.createCell(ledgerColumn(showAed, 16)).setCellStyle(my_style2);
				//rowcb.createCell(ledgerColumn(showAed, 17)).setCellStyle(my_style2);
				if (showAed) {
				Cell aedClosing = rowcb.createCell(19);
				aedClosing.setCellValue(objGeneralLedgerBeanOP.getAedclosingbalance());
				aedClosing.setCellStyle(my_style_red_right_align);
				rowcb.createCell(10).setCellStyle(my_style2);
				rowcb.createCell(13).setCellStyle(my_style2);
				rowcb.createCell(16).setCellStyle(my_style2);
			}
			rowcb.createCell(ledgerColumn(showAed, 18)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 19)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 20)).setCellStyle(my_style2);
				rowcb.createCell(ledgerColumn(showAed, 21)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 22)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 23)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 24)).setCellStyle(my_style2);
				rowah.createCell(ledgerColumn(showAed, 28)).setCellStyle(my_style2);
				// ADDITIONAL CHANGES
				
				record = record + 2;
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cellOne = row1.createCell(2);
				cellOne.setCellStyle(my_style1);
				cellOne.setCellValue("FROM DATE");

				Cell cellTwo = row1.createCell(3);
				cellTwo.setCellStyle(my_style1);
				cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

				Row row2 = excelSheet.createRow((short) record++);
				row2.setHeight((short) 350);

				Cell cellThree = row2.createCell(2);
				cellThree.setCellStyle(my_style1);
				cellThree.setCellValue("TO DATE");

				Cell cellFour = row2.createCell(3);
				cellFour.setCellStyle(my_style1);
				cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

				Row row3 = excelSheet.createRow((short) record++);
				row3.setHeight((short) 350);

				Cell cellFive = row3.createCell(2);
				cellFive.setCellStyle(my_style1);
				cellFive.setCellValue("COMPANY");

				Cell cellSix = row3.createCell(3);
				cellSix.setCellStyle(my_style1);
				cellSix.setCellValue(companyName.trim());
				
				Row row4 = excelSheet.createRow((short) record++);
				row4.setHeight((short) 350);

				Cell cellSeven = row4.createCell(2);
				cellSeven.setCellStyle(my_style1);
				cellSeven.setCellValue("DATE TAKEN");

				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				LocalDateTime now = LocalDateTime.now();

				Cell cellEight = row4.createCell(3);
				cellEight.setCellStyle(my_style1);
				cellEight.setCellValue(dtf.format(now));
				
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	public void setExcelRowsSubLedgerCurrBased(SXSSFWorkbook workbook, SXSSFSheet excelSheet,
	        GeneralLedgerBean objGeneralLedgerBeanOP,
	        GeneralLedgerBean objGeneralLedgerBean,
	        List<GeneralLedgerBean> lGeneralLedgerList,
	        XSSFCellStyle my_style1,
	        XSSFCellStyle my_style2,
	        XSSFCellStyle my_style3,
	        XSSFCellStyle my_style_green,
	        XSSFCellStyle my_style_green_right_align,
	        XSSFCellStyle my_style_red,
	        XSSFCellStyle my_style_red_right_align) {

	    int record = 3;

	    try {

	        // ===============================
	        // Currency Type Validation
	        // ===============================
	        String currencyType = objGeneralLedgerBean.getCurrencyType(); // USD / TC / AED
	        if (currencyType == null || "".equalsIgnoreCase(currencyType)) {
	            currencyType = "USD";
	        }

	        // ===============================
	        // Company Name
	        // ===============================
	        String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
	        String compCode = "";
	        if (companyCodes.length > 1) {
	            for (int i = 0; i < companyCodes.length; i++) {
	                if (compCode == "") {
	                    compCode = "'" + companyCodes[i] + "'";
	                } else {
	                    compCode += "," + "'" + companyCodes[i] + "'";
	                }
	            }
	        } else {
	            for (int i = 0; i < companyCodes.length; i++) {
	                compCode = "'" + companyCodes[i] + "'";
	            }
	        }

	        String companyName = jdbcTemplate.queryForObject(
	                "select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in ("
	                        + compCode.trim() + ") ",
	                String.class);

	        // ===============================
	        // Date Style
	        // ===============================
	        CreationHelper createHelper = workbook.getCreationHelper();
	        CellStyle dateCellStyle2 = workbook.createCellStyle();
	        dateCellStyle2.setDataFormat(createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
	        dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	        dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

	        // ============================================================
	        // OPENING ROW (GREEN)  -> values must come from OP BEAN
	        // ============================================================
	        Row rowah = excelSheet.createRow(record++);
	        rowah.setHeight((short) 350);

	        // Sub Account display fix
	        if (objGeneralLedgerBeanOP.getSubAccountCode() == null
	                || "".equalsIgnoreCase(objGeneralLedgerBeanOP.getSubAccountCode())
	                || "-".equalsIgnoreCase(objGeneralLedgerBeanOP.getSubAccountCode())) {

	            objGeneralLedgerBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());
	            objGeneralLedgerBean.setSubAccountName(lGeneralLedgerList.get(0).getSubAccountName());

	        } else {
	            objGeneralLedgerBean.setSubAccountCode(objGeneralLedgerBeanOP.getSubAccountCode());
	            objGeneralLedgerBean.setSubAccountName(objGeneralLedgerBeanOP.getSubAccountName());
	        }

	        String sOpening_Balance = objGeneralLedgerBean.getSubAccountCode() + "-" + objGeneralLedgerBean.getSubAccountName();

	        excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 0, 6));
	        excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 7, 8));

	        Cell cellop = rowah.createCell(0);
	        cellop.setCellValue(sOpening_Balance);
	        cellop.setCellStyle(my_style_green);

	        Cell cellop6 = rowah.createCell(7);
	        cellop6.setCellValue("Opening Balance");
	        cellop6.setCellStyle(my_style_green);

	        // ============ Opening Values (9 to 16) ============
	        double opMain = 0; // MAIN must be zero
	        double opDebit = 0;
	        double opCredit = 0;

	        double clMain = 0; // MAIN must be zero
	        double clDebit = 0;
	        double clCredit = 0;

	        // Pick split values based on currencyType
	        if ("USD".equalsIgnoreCase(currencyType)) {
	        	opMain = objGeneralLedgerBeanOP.getOpeningBalance();
	            opDebit = objGeneralLedgerBeanOP.getUsdOpeningBalDebit();
	            opCredit = objGeneralLedgerBeanOP.getUsdOpeningBalCredit();
	            clDebit = objGeneralLedgerBeanOP.getUsdClosingBalDebit();
	            clCredit = objGeneralLedgerBeanOP.getUsdClosingBalCredit();
	            clMain = objGeneralLedgerBeanOP.getClosingBalance();
	        } else if ("TC".equalsIgnoreCase(currencyType)) {
	        	opMain = objGeneralLedgerBeanOP.getOpeningBalanceTC();
	            opDebit = objGeneralLedgerBeanOP.getTcOpeningBalDebit();
	            opCredit = objGeneralLedgerBeanOP.getTcOpeningBalCredit();
	            clDebit = objGeneralLedgerBeanOP.getTcClosingBalDebit();
	            clCredit = objGeneralLedgerBeanOP.getTcClosingBalCredit();
	            clMain = objGeneralLedgerBeanOP.getClosingBalanceTC();
	        } else if ("AED".equalsIgnoreCase(currencyType)) {
	        	opMain = objGeneralLedgerBeanOP.getAedopeningbalance();
	            opDebit = objGeneralLedgerBeanOP.getAedOpeningBalDebit();
	            opCredit = objGeneralLedgerBeanOP.getAedOpeningBalCredit();
	            clDebit = objGeneralLedgerBeanOP.getAedClosingBalDebit();
	            clCredit = objGeneralLedgerBeanOP.getAedClosingBalCredit();
	            clMain = objGeneralLedgerBeanOP.getAedclosingbalance();
	        }

	     // Column 9: Opening Debit
	        Cell c9 = rowah.createCell(9);
	        c9.setCellStyle(my_style_green_right_align);
	        c9.setCellValue(opDebit);

	        // Column 10: Opening Credit
	        Cell c10 = rowah.createCell(10);
	        c10.setCellStyle(my_style_green_right_align);
	        c10.setCellValue(opCredit);

	        // Column 11: Opening Main
	        Cell c11 = rowah.createCell(11);
	        c11.setCellStyle(my_style_green_right_align);
	        c11.setCellValue(opMain);


	        // Column 12: Debit (movement) -> blank for opening row
	        Cell c12 = rowah.createCell(12);
	        c12.setCellStyle(my_style2);
	        c12.setCellValue("");

	        // Column 13: Credit (movement) -> blank for opening row
	        Cell c13 = rowah.createCell(13);
	        c13.setCellStyle(my_style2);
	        c13.setCellValue("");

	        // Column 14: Closing Debit -> blank for opening row
	        Cell c14 = rowah.createCell(14);
	        c14.setCellStyle(my_style2);
	        c14.setCellValue("");

	        // Column 15: Closing Credit -> blank for opening row
	        Cell c15 = rowah.createCell(15);
	        c15.setCellStyle(my_style2);
	        c15.setCellValue("");

	        // Column 16: Closing Main -> blank for opening row
	        Cell c16 = rowah.createCell(16);
	        c16.setCellStyle(my_style2);
	        c16.setCellValue("");

	        // style filler for rest columns
	        for (int i = 17; i <= 25; i++) {
	            rowah.createCell(i).setCellStyle(my_style2);
	        }
	        if (objGeneralLedgerBean.getActivityCode() != null && !"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())) {
	            rowah.createCell(26).setCellStyle(my_style2);
	            rowah.createCell(27).setCellStyle(my_style2);
	            rowah.createCell(28).setCellStyle(my_style2);
	        }
	        rowah.createCell(26).setCellStyle(my_style2);

	        // ============================================================
	        // TRANSACTION ROWS
	        // ============================================================
	        if (lGeneralLedgerList != null && lGeneralLedgerList.size() > 0) {

	            for (GeneralLedgerBean objGeneralLedgerTransBean : lGeneralLedgerList) {

	                Row rowsg = excelSheet.createRow(record++);
	                rowsg.setHeight((short) 350);

	                Cell cellah0 = rowsg.createCell(0);
	                cellah0.setCellStyle(my_style2);
	                cellah0.setCellValue(objGeneralLedgerTransBean.getLedgerNo());

	                Cell cellah2 = rowsg.createCell(1);
	                cellah2.setCellStyle(my_style2);
	                cellah2.setCellValue(checkNullValue(objGeneralLedgerTransBean.getTransactionNo()));

	                Cell cellah3 = rowsg.createCell(2);
	                cellah3.setCellStyle(my_style2);
	                cellah3.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoucherNo()));

	                DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
	                Date date = format.parse(checkNullValue(objGeneralLedgerTransBean.getTransactionDate()));
	                Cell cellah4 = rowsg.createCell(3);
	                cellah4.setCellStyle(dateCellStyle2);
	                cellah4.setCellValue(date);

	                Cell cellah5 = rowsg.createCell(4);
	                cellah5.setCellStyle(my_style2);
	                cellah5.setCellValue(checkNullValue(objGeneralLedgerTransBean.getPartyInvoiceNo()));

	                Cell cellah6 = rowsg.createCell(5);
	                cellah6.setCellStyle(my_style2);
	                cellah6.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAccountHeadName()));

	                Cell cellah7 = rowsg.createCell(6);
	                cellah7.setCellStyle(my_style2);
	                cellah7.setCellValue(checkNullValue(objGeneralLedgerTransBean.getNarration()));

	                Cell cellah8 = rowsg.createCell(7);
	                cellah8.setCellStyle(my_style2);
	                cellah8.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCurrency()));

	                Cell cellah9 = rowsg.createCell(8);
	                cellah9.setCellStyle(my_style3);
	                cellah9.setCellValue(objGeneralLedgerTransBean.getExchangeRate());

	                // ==================================================
	                // Columns 9 to 16
	                // ==================================================

	                // 9 Opening Main (blank)
	                Cell t9 = rowsg.createCell(9);
	                t9.setCellStyle(my_style3);
	                t9.setCellValue("");

	                // 10 Opening Debit (blank)
	                Cell t10 = rowsg.createCell(10);
	                t10.setCellStyle(my_style3);
	                t10.setCellValue("");

	                // 11 Opening Credit (blank)
	                Cell t11 = rowsg.createCell(11);
	                t11.setCellStyle(my_style3);
	                t11.setCellValue("");

	                // movement values
	                double debit = 0;
	                double credit = 0;

	                if ("USD".equalsIgnoreCase(currencyType)) {
	                    debit = objGeneralLedgerTransBean.getBcDebit();
	                    credit = objGeneralLedgerTransBean.getBcCredit();
	                } else if ("TC".equalsIgnoreCase(currencyType)) {
	                    debit = objGeneralLedgerTransBean.getTcDebit();
	                    credit = objGeneralLedgerTransBean.getTcCredit();
	                } else if ("AED".equalsIgnoreCase(currencyType)) {
	                    debit = objGeneralLedgerTransBean.getAeddebit();
	                    credit = objGeneralLedgerTransBean.getAedcredit();
	                }

	                // 12 Debit
	                Cell t12 = rowsg.createCell(12);
	                t12.setCellStyle(my_style3);
	                t12.setCellValue(debit);

	                // 13 Credit
	                Cell t13 = rowsg.createCell(13);
	                t13.setCellStyle(my_style3);
	                t13.setCellValue(credit);

	                // 14 Closing Debit (blank)
	                Cell t14 = rowsg.createCell(14);
	                t14.setCellStyle(my_style3);
	                t14.setCellValue("");

	                // 15 Closing Credit (blank)
	                Cell t15 = rowsg.createCell(15);
	                t15.setCellStyle(my_style3);
	                t15.setCellValue("");

	                // 16 Closing Main (blank)
	                Cell t16 = rowsg.createCell(16);
	                t16.setCellStyle(my_style3);
	                t16.setCellValue("");

	                // ==================================================
	                // Remaining columns
	                // ==================================================
	                Cell cellah16 = rowsg.createCell(17);
	                cellah16.setCellStyle(my_style2);
	                cellah16.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVesselCode()));

	                Cell cellah17 = rowsg.createCell(18);
	                cellah17.setCellStyle(my_style2);
	                cellah17.setCellValue(checkNullValue(objGeneralLedgerTransBean.getVoyageCode()));

	                Cell cellah18 = rowsg.createCell(19);
	                cellah18.setCellStyle(my_style2);
	                cellah18.setCellValue(checkNullValue(objGeneralLedgerTransBean.getSectorCode()));

	                Cell cellah19 = rowsg.createCell(20);
	                cellah19.setCellStyle(my_style2);
	                if ((objGeneralLedgerTransBean.getPol()) == null || String.valueOf(objGeneralLedgerTransBean.getPol()).equalsIgnoreCase("null"))
	                    cellah19.setCellValue("");
	                else
	                    cellah19.setCellValue(objGeneralLedgerTransBean.getPol());

	                Cell cellah20 = rowsg.createCell(21);
	                cellah20.setCellStyle(my_style2);
	                if ((objGeneralLedgerTransBean.getPod()) == null || String.valueOf(objGeneralLedgerTransBean.getPod()).equalsIgnoreCase("null"))
	                    cellah20.setCellValue("");
	                else
	                    cellah20.setCellValue(objGeneralLedgerTransBean.getPod());

	                Cell cellah21 = rowsg.createCell(22);
	                cellah21.setCellStyle(my_style2);
	                cellah21.setCellValue(checkNullValue(objGeneralLedgerTransBean.getCreatedBy()));

	                Cell cellah22 = rowsg.createCell(23);
	                cellah22.setCellStyle(my_style2);
	                cellah22.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocationStatus()));

	                Cell cellah23 = rowsg.createCell(24);
	                cellah23.setCellStyle(my_style2);
	                cellah23.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo()));

	                Cell cellah24 = rowsg.createCell(25);
	                cellah24.setCellStyle(my_style2);
	                cellah24.setCellValue(checkNullValue(objGeneralLedgerTransBean.getAllocatedTo2()));

	                if (objGeneralLedgerBean.getActivityCode() != null && !"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())) {

	                    Cell cell24 = rowsg.createCell(26);
	                    cell24.setCellStyle(my_style2);
	                    cell24.setCellValue(checkNullValue(objGeneralLedgerBean.getActivityname()));

//	                    Cell cell241 = rowsg.createCell(27);
//	                    cell241.setCellStyle(my_style2);
//	                    cell241.setCellValue(objGeneralLedgerTransBean.getTradeflag());

	                    Cell cell242 = rowsg.createCell(27);
	                    cell242.setCellStyle(my_style2);
	                    cell242.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
	                }

//	                Cell cell24 = rowsg.createCell(26);
//	                cell24.setCellStyle(my_style2);
//	                cell24.setCellValue(objGeneralLedgerTransBean.getTradeflag());

	                Cell cell242 = rowsg.createCell(26);
	                cell242.setCellStyle(my_style2);
	                cell242.setCellValue(objGeneralLedgerTransBean.getIntercompanyJv());
	            }
	        }

	        // ============================================================
	        // CLOSING ROW (RED) -> values must come from OP BEAN
	        // ============================================================
	        Row rowcb = excelSheet.createRow(record++);
	        rowcb.setHeight((short) 350);

	        String sClosing_Balance = objGeneralLedgerBeanOP.getSubAccountCode() + "-" + objGeneralLedgerBeanOP.getSubAccountName();

	        excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 0, 6));
	        excelSheet.addMergedRegion(new CellRangeAddress(record - 1, record - 1, 7, 8));

	        Cell cellcp = rowcb.createCell(0);
	        cellcp.setCellValue(sClosing_Balance);
	        cellcp.setCellStyle(my_style_red);

	        Cell cellcp6 = rowcb.createCell(7);
	        cellcp6.setCellValue("Closing Balance");
	        cellcp6.setCellStyle(my_style_red);

	        // Column 9 Opening Main (blank)
	        Cell cc9 = rowcb.createCell(9);
	        cc9.setCellStyle(my_style2);
	        cc9.setCellValue("");

	        // Column 10 Opening Debit (blank)
	        Cell cc10 = rowcb.createCell(10);
	        cc10.setCellStyle(my_style2);
	        cc10.setCellValue("");

	        // Column 11 Opening Credit (blank)
	        Cell cc11 = rowcb.createCell(11);
	        cc11.setCellStyle(my_style2);
	        cc11.setCellValue("");

	        // Column 12 Debit (blank)
	        Cell cc12 = rowcb.createCell(12);
	        cc12.setCellStyle(my_style2);
	        cc12.setCellValue("");

	        // Column 13 Credit (blank)
	        Cell cc13 = rowcb.createCell(13);
	        cc13.setCellStyle(my_style2);
	        cc13.setCellValue("");

	        // Column 14 Closing Debit
	        Cell cc14 = rowcb.createCell(14);
	        cc14.setCellStyle(my_style_red_right_align);
	        cc14.setCellValue(clDebit);

	        // Column 15 Closing Credit
	        Cell cc15 = rowcb.createCell(15);
	        cc15.setCellStyle(my_style_red_right_align);
	        cc15.setCellValue(clCredit);

	        // Column 16 Closing Main (0)
	        Cell cc16 = rowcb.createCell(16);
	        cc16.setCellStyle(my_style_red_right_align);
	        cc16.setCellValue(clMain);

	        // style filler
	        for (int i = 17; i <= 21; i++) {
	            rowcb.createCell(i).setCellStyle(my_style2);
	        }

	        // ===============================
	        // Footer Details
	        // ===============================
	        record = record + 2;

	        Row row1 = excelSheet.createRow((short) record++);
	        row1.setHeight((short) 350);

	        Cell cellOne = row1.createCell(2);
	        cellOne.setCellStyle(my_style1);
	        cellOne.setCellValue("FROM DATE");

	        Cell cellTwo = row1.createCell(3);
	        cellTwo.setCellStyle(my_style1);
	        cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

	        Row row2 = excelSheet.createRow((short) record++);
	        row2.setHeight((short) 350);

	        Cell cellThree = row2.createCell(2);
	        cellThree.setCellStyle(my_style1);
	        cellThree.setCellValue("TO DATE");

	        Cell cellFour = row2.createCell(3);
	        cellFour.setCellStyle(my_style1);
	        cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

	        Row row3 = excelSheet.createRow((short) record++);
	        row3.setHeight((short) 350);

	        Cell cellFive = row3.createCell(2);
	        cellFive.setCellStyle(my_style1);
	        cellFive.setCellValue("COMPANY");

	        Cell cellSix = row3.createCell(3);
	        cellSix.setCellStyle(my_style1);
	        cellSix.setCellValue(companyName.trim());

	        Row row4 = excelSheet.createRow((short) record++);
	        row4.setHeight((short) 350);

	        Cell cellSeven = row4.createCell(2);
	        cellSeven.setCellStyle(my_style1);
	        cellSeven.setCellValue("DATE TAKEN");

	        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        LocalDateTime now = LocalDateTime.now();

	        Cell cellEight = row4.createCell(3);
	        cellEight.setCellStyle(my_style1);
	        cellEight.setCellValue(dtf.format(now));

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	//Excel Export1
	/** Opening and closing balance of one account head, in the fields the ledger sheet reads. */
	private GeneralLedgerBean getAccountBalances(GeneralLedgerBean filter) {
		if (filter.getGroupCode() == null) {
			filter.setGroupCode("");
		}
		GeneralLedgerBean balances = new GeneralLedgerBean();
		balances.setSubAccountCode(filter.getMainAccountCode());
		balances.setSubAccountName("");
		for (GeneralLedgerBean account : objGeneralLedgerDao.getGeneralLedgerAHLevel(filter)) {
			balances.setSubAccountName(account.getAccountHeadName());
			balances.setOpeningBalance(account.getOpeningBalance());
			balances.setClosingBalance(account.getCurrentBalance());
			balances.setOpeningBalanceTC(account.getOpeningBalanceTC());
			balances.setClosingBalanceTC(account.getCurrentTCBalance());
			balances.setAedopeningbalance(account.getLocalopeningbalance());
			balances.setAedclosingbalance(account.getLocalcurrentbalance());
		}
		return balances;
	}

	@Override
	public GeneralLedgerResultBean exportGeneralLedgerExcelOP(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) {
		GeneralLedgerResultBean bean=new GeneralLedgerResultBean();
		// sub account is empty then we are exporting sub ledger report
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			String activityname;
			String activitycode=objGeneralLedgerBean.getActivityCode();
			activityname=objGeneralLedgerDao.getactivityname(activitycode);
			objGeneralLedgerBean.setActivityname(activityname);
		}
		if (objGeneralLedgerBean.getSubAccountCode() != "") {

			GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
			List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
			try {

				
				GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
				
				    //.first
				if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
					//second
				}else{
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
				}
				// The sub ledger function returns nothing when no sub account is chosen, which left the sheet
				// with headings only. An account's balances then come from the query the screen uses.
				if (objGeneralLedgerBean.getSubAccountCode() == null && objGeneralLedgerBean.getMainAccountCode() != null
						&& !objGeneralLedgerBean.getMainAccountCode().isEmpty()) {
					objGeneralLedgerOPBean = getAccountBalances(objGeneralLedgerBean);
				}
				String Formcode = "F0298";
				String Exporttype=".xls";
				String ExportName="GeneralLedger";
				
				try {
					// Blank workbook
					//HSSFWorkbook workbook = new HSSFWorkbook();
					SXSSFWorkbook workbook = new SXSSFWorkbook();
					workbook.setCompressTempFiles(true);
					
					XSSFColor babyPinkColor = new XSSFColor(new java.awt.Color(244, 194, 194));

					
					XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
					my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setAlignment(my_style.ALIGN_CENTER);
					// Grey background
					my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
					my_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
					
					// Black bold title text
					XSSFFont font = (XSSFFont) workbook.createFont();
					font.setFontHeightInPoints((short) 15);
					font.setBold(true);
					font.setColor(IndexedColors.BLACK.getIndex());
					font.setFontName("Arial");
					my_style.setFont(font);
					
					XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
					my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					
					// Baby pink background (XSSFColor)
					my_style1.setFillForegroundColor(babyPinkColor);
					my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
					
					XSSFFont font1 = (XSSFFont) workbook.createFont();
					font1.setFontHeightInPoints((short) 10);
					font1.setBold(true);
					font1.setColor(IndexedColors.BLACK.getIndex());
					font1.setFontName("Arial");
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
                    DataFormat format = workbook.createDataFormat();
		    // Clone my_style3 and add number formatting
		            XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
		            numberStyle.cloneStyleFrom(my_style2); // Copy existing style
		            numberStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		            numberStyle.setDataFormat(format.getFormat("#,##0.00"));
					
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

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
					excelSheet1.protectSheet("password");
					workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
					
					

					// set main header
					// Local (AED) columns; the MYR companies keep their MYR and USD layout
					String company = objGeneralLedgerBean.getCompanyCode();
					objGeneralLedgerBean.setShowAedColumns(!"C0029".equalsIgnoreCase(company) && !"C0033".equalsIgnoreCase(company));

					setExcelMainHeaderSubLedgerGL(excelSheet, my_style,objGeneralLedgerBean);
					
					//setExcelHeaderSubLedger1(excelSheet, my_style2,objGeneralLedgerBean);


					// set header
					setExcelHeaderSubLedgerGL(excelSheet,excelSheet1, my_style1,objGeneralLedgerBean);
					


					// Set default column widths (SXSSF safe)
					for (int i = 0; i < 32; i++) {
					    excelSheet.setColumnWidth(i, 6000);
					    excelSheet1.setColumnWidth(i, 6000);
					}

					// Freeze first two rows
					excelSheet.createFreezePane(0, 3);
				
					Row headerRow = excelSheet.getRow(2);
					
					if (headerRow != null) {
					    int lastColumn = headerRow.getLastCellNum() - 1; // Should be 26 for AA
					    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
					}
					
					// set Data
					setExcelRowsSubLedger(workbook,excelSheet,objGeneralLedgerOPBean, objGeneralLedgerBean,lGeneralLedgerList, my_style1, my_style2, numberStyle,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align);

					excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
					excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
					excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
					excelSheet.setColumnWidth(14, 5000); 
					// an account without sub accounts has no name on its lines, so the account's name stays
					if(lGeneralLedgerList.size()!=0 && lGeneralLedgerList.get(0).getSubAccountName()!=null){
						objGeneralLedgerBean.setSubAccountName(lGeneralLedgerList.get(0).getSubAccountName().replaceAll("[^a-zA-Z0-9 ]", "_"));
					}
					// keep characters a file name cannot hold out of it
					String fileLabel = objGeneralLedgerBean.getSubAccountName();
					objGeneralLedgerBean.setSubAccountName(fileLabel == null ? "" : fileLabel.replaceAll("[^a-zA-Z0-9 ()_-]", "_"));


					// export excell
					String sFileUrl = writeExcelSub(workbook, exportFilesPath,objGeneralLedgerBean);
					objGeneralLedger.setSuccess(true);
					bean.setSuccess(true);
					bean.setFilename(objGeneralLedgerBean.getFilename());
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
					try {
						GeneralLedgerBean beanLog = new GeneralLedgerBean();
						auditLogDao.auditLogForInsertList(beanLog,"F0298","","EXPORT");
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				} catch (Exception e) {
					objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (DataAccessException e) {
				e.printStackTrace();
			}
		
			
		}else{
			List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getGeneralLedgerListOP(objGeneralLedgerBean);
			
			try {
				GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
				// Blank workbook
				//HSSFWorkbook workbook = new HSSFWorkbook();
				SXSSFWorkbook workbook = new SXSSFWorkbook();
				workbook.setCompressTempFiles(true);
				
				XSSFColor babyPinkColor = new XSSFColor(new java.awt.Color(244, 194, 194));
				
				XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
				my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setAlignment(my_style.ALIGN_CENTER);
				// Grey background
				my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
				my_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

				XSSFFont font = (XSSFFont) workbook.createFont();
				font.setFontHeightInPoints((short) 15);
				font.setBold(true);
				font.setColor(IndexedColors.BLACK.getIndex());
				font.setFontName("Arial");
				my_style.setFont(font);
				
				XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
				my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setAlignment(XSSFCellStyle.ALIGN_CENTER);

				// Baby pink background (XSSFColor)
				my_style1.setFillForegroundColor(babyPinkColor);
				my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

				XSSFFont font1 = (XSSFFont) workbook.createFont();
				font1.setFontHeightInPoints((short) 10);
				font1.setBold(true);
				font1.setColor(IndexedColors.BLACK.getIndex());
				font1.setFontName("Arial");
				my_style1.setFont(font1);
				
				XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
				my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

				XSSFCellStyle my_style_narration = (XSSFCellStyle) workbook.createCellStyle();
				my_style_narration.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				my_style_narration.setWrapText(true);
				
				XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
				my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
                DataFormat format = workbook.createDataFormat();
	    // Clone my_style3 and add number formatting
	            XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
	            numberStyle.cloneStyleFrom(my_style3); // Copy existing style
	            numberStyle.setDataFormat(format.getFormat("#,##0.00"));
				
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

				SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
				excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
				
				SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
				excelSheet1.protectSheet("password");
				workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
				
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

				
				// set main header
				setExcelMainHeaderSecondary(excelSheet, my_style,objGeneralLedgerBean,companyName);

				// set header
				setExcelHeaderSecondary(excelSheet,excelSheet1, my_style1, objGeneralLedgerBean);
				// Set default column widths (SXSSF safe)
				for (int i = 0; i < 27; i++) {
				    excelSheet.setColumnWidth(i, 6000);
				    excelSheet1.setColumnWidth(i, 6000);
				}

				// Freeze first two rows
				excelSheet.createFreezePane(0, 3);
			
				Row headerRow = excelSheet.getRow(2);
				
				if (headerRow != null) {
				    int lastColumn = headerRow.getLastCellNum() - 1; // Should be 26 for AA
				    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
				}
				
				// set Data
				excelSheet.setColumnWidth(5, 5000);
				setExcelRowsSecondary(workbook,excelSheet, lGeneralLedgerList,objGeneralLedgerBean, my_style1, my_style2, numberStyle,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align,my_style_narration);
				excelSheet.setColumnWidth(10, 5000);
				excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
				excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
				excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
			if(objGeneralLedgerBean.getMainAccountCode()!=null && !objGeneralLedgerBean.getMainAccountCode().equalsIgnoreCase("")){
				if(lGeneralLedgerList.size()!=0){
			if(lGeneralLedgerList.get(0).getAccountHeadName()!=null){
				
				String modifiedAccountName = lGeneralLedgerList.get(0).getAccountHeadName().replaceAll("[^a-zA-Z0-9 ]", "_");

				objGeneralLedgerBean.setAccountHeadName(modifiedAccountName);
			}else{
				objGeneralLedgerBean.setAccountHeadName("");

			}
				}else{
					objGeneralLedgerBean.setAccountHeadName(objGeneralLedgerBean.getMainAccountCode());
				}
			}
				// export excell
				String sFileUrl = writeExcelSub(workbook, exportFilesPath,objGeneralLedgerBean);
				objGeneralLedger.setSuccess(true);
				bean.setSuccess(true);
				bean.setFilename(objGeneralLedgerBean.getFilename());
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					GeneralLedgerBean beanLog = new GeneralLedgerBean();
					auditLogDao.auditLogForInsertList(beanLog,"F0298","","EXPORT");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		

		return bean;
	}
	
	
	@Override
	public GeneralLedgerResultBean exportGeneralLedgerExcelOPCurrBased(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) {
		GeneralLedgerResultBean bean=new GeneralLedgerResultBean();
		// sub account is empty then we are exporting sub ledger report
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			String activityname;
			String activitycode=objGeneralLedgerBean.getActivityCode();
			activityname=objGeneralLedgerDao.getactivityname(activitycode);
			objGeneralLedgerBean.setActivityname(activityname);
		}
		if (objGeneralLedgerBean.getSubAccountCode() != "") {

			GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
			List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
			try {

				
				GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
				
				    //.first
				if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
					//second
				}else{
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
				}
				String Formcode = "F0298";
				String Exporttype=".xls";
				String ExportName="GeneralLedger";
				
				try {
					// Blank workbook
					//HSSFWorkbook workbook = new HSSFWorkbook();
					SXSSFWorkbook workbook = new SXSSFWorkbook();
					workbook.setCompressTempFiles(true);
					
					XSSFColor babyPinkColor = new XSSFColor(new java.awt.Color(244, 194, 194));

					
					XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
					my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setAlignment(my_style.ALIGN_CENTER);
					// Grey background
					my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
					my_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
					
					// Black bold title text
					XSSFFont font = (XSSFFont) workbook.createFont();
					font.setFontHeightInPoints((short) 15);
					font.setBold(true);
					font.setColor(IndexedColors.BLACK.getIndex());
					font.setFontName("Arial");
					my_style.setFont(font);
					
					XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
					my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					
					// Baby pink background (XSSFColor)
					my_style1.setFillForegroundColor(babyPinkColor);
					my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
					
					XSSFFont font1 = (XSSFFont) workbook.createFont();
					font1.setFontHeightInPoints((short) 10);
					font1.setBold(true);
					font1.setColor(IndexedColors.BLACK.getIndex());
					font1.setFontName("Arial");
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
                    DataFormat format = workbook.createDataFormat();
		    // Clone my_style3 and add number formatting
		            XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
		            numberStyle.cloneStyleFrom(my_style2); // Copy existing style
		            numberStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		            numberStyle.setDataFormat(format.getFormat("#,##0.00"));
					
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

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
					excelSheet1.protectSheet("password");
					workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
					
					

					// set main header
					setExcelMainHeaderSubLedgerGLCurrBased(excelSheet, my_style,objGeneralLedgerBean);
					
					//setExcelHeaderSubLedger1(excelSheet, my_style2,objGeneralLedgerBean);


					// set header
					setExcelHeaderSubLedgerGLCurrBased(excelSheet,excelSheet1, my_style1,objGeneralLedgerBean);
					


					// Set default column widths (SXSSF safe)
					for (int i = 0; i < 27; i++) {
					    excelSheet.setColumnWidth(i, 6000);
					    excelSheet1.setColumnWidth(i, 6000);
					}

					// Freeze first two rows
					excelSheet.createFreezePane(0, 3);
				
					Row headerRow = excelSheet.getRow(2);
					
					if (headerRow != null) {
					    int lastColumn = headerRow.getLastCellNum() - 1; // Should be 26 for AA
					    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
					}
					
					// set Data
					setExcelRowsSubLedgerCurrBased(workbook,excelSheet,objGeneralLedgerOPBean, objGeneralLedgerBean,lGeneralLedgerList, my_style1, my_style2, numberStyle,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align);

					excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
					excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
					excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
					excelSheet.setColumnWidth(14, 5000); 
					if(lGeneralLedgerList.size()!=0){
					if(objGeneralLedgerBean.getSubAccountName()!=null){
					String subaccountName = lGeneralLedgerList.get(0).getSubAccountName().replaceAll("[^a-zA-Z0-9 ]", "_");
					objGeneralLedgerBean.setSubAccountName(subaccountName);
					}else{
						objGeneralLedgerBean.setSubAccountName("");

					}
					}else{
						objGeneralLedgerBean.setSubAccountName(objGeneralLedgerBean.getSubAccountName());
					}

					// export excell
					String sFileUrl = writeExcelSub(workbook, exportFilesPath,objGeneralLedgerBean);
					objGeneralLedger.setSuccess(true);
					bean.setSuccess(true);
					bean.setFilename(objGeneralLedgerBean.getFilename());
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
					try {
						GeneralLedgerBean beanLog = new GeneralLedgerBean();
						auditLogDao.auditLogForInsertList(beanLog,"F0298","","EXPORT");
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				} catch (Exception e) {
					objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (DataAccessException e) {
				e.printStackTrace();
			}
		
			
		}else{
			List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getGeneralLedgerListOPCurrBased(objGeneralLedgerBean);
			
			try {
				GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
				// Blank workbook
				//HSSFWorkbook workbook = new HSSFWorkbook();
				SXSSFWorkbook workbook = new SXSSFWorkbook();
				workbook.setCompressTempFiles(true);
				
				XSSFColor babyPinkColor = new XSSFColor(new java.awt.Color(244, 194, 194));
				
				XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
				my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setAlignment(my_style.ALIGN_CENTER);
				// Grey background
				my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
				my_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

				XSSFFont font = (XSSFFont) workbook.createFont();
				font.setFontHeightInPoints((short) 15);
				font.setBold(true);
				font.setColor(IndexedColors.BLACK.getIndex());
				font.setFontName("Arial");
				my_style.setFont(font);
				
				XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
				my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setAlignment(XSSFCellStyle.ALIGN_CENTER);

				// Baby pink background (XSSFColor)
				my_style1.setFillForegroundColor(babyPinkColor);
				my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

				XSSFFont font1 = (XSSFFont) workbook.createFont();
				font1.setFontHeightInPoints((short) 10);
				font1.setBold(true);
				font1.setColor(IndexedColors.BLACK.getIndex());
				font1.setFontName("Arial");
				my_style1.setFont(font1);
				
				XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
				my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

				XSSFCellStyle my_style_narration = (XSSFCellStyle) workbook.createCellStyle();
				my_style_narration.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				my_style_narration.setWrapText(true);
				
				XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
				my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
                DataFormat format = workbook.createDataFormat();
	    // Clone my_style3 and add number formatting
	            XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
	            numberStyle.cloneStyleFrom(my_style3); // Copy existing style
	            numberStyle.setDataFormat(format.getFormat("#,##0.00"));
				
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

				SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
				excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
				
				SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
				excelSheet1.protectSheet("password");
				workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
				
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

				
				// set main header
				setExcelMainHeaderSecondaryCurrBased(excelSheet, my_style,objGeneralLedgerBean,companyName);

				// set header
				setExcelHeaderSecondaryCurrBased(excelSheet,excelSheet1, my_style1, objGeneralLedgerBean);
				// Set default column widths (SXSSF safe)
				for (int i = 0; i < 27; i++) {
				    excelSheet.setColumnWidth(i, 6000);
				    excelSheet1.setColumnWidth(i, 6000);
				}

				// Freeze first two rows
				excelSheet.createFreezePane(0, 3);
			
				Row headerRow = excelSheet.getRow(2);
				
				if (headerRow != null) {
				    int lastColumn = headerRow.getLastCellNum() - 1; // Should be 26 for AA
				    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
				}
				
				// set Data
				excelSheet.setColumnWidth(5, 5000);
				setExcelRowsSecondaryCurrBased(workbook,excelSheet, lGeneralLedgerList,objGeneralLedgerBean, my_style1, my_style2, numberStyle,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align,my_style_narration);
				excelSheet.setColumnWidth(10, 5000);
				excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
				excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
				excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
			if(objGeneralLedgerBean.getMainAccountCode()!=null && !objGeneralLedgerBean.getMainAccountCode().equalsIgnoreCase("")){
				if(lGeneralLedgerList.size()!=0){
			if(lGeneralLedgerList.get(0).getAccountHeadName()!=null){
				
				String modifiedAccountName = lGeneralLedgerList.get(0).getAccountHeadName().replaceAll("[^a-zA-Z0-9 ]", "_");

				objGeneralLedgerBean.setAccountHeadName(modifiedAccountName);
			}else{
				objGeneralLedgerBean.setAccountHeadName("");

			}
				}else{
					objGeneralLedgerBean.setAccountHeadName(objGeneralLedgerBean.getMainAccountCode());
				}
			}
				// export excell
				String sFileUrl = writeExcelSub(workbook, exportFilesPath,objGeneralLedgerBean);
				objGeneralLedger.setSuccess(true);
				bean.setSuccess(true);
				bean.setFilename(objGeneralLedgerBean.getFilename());
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					GeneralLedgerBean beanLog = new GeneralLedgerBean();
					auditLogDao.auditLogForInsertList(beanLog,"F0298","","EXPORT");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		

		return bean;
	}
	
	
	@Override
	public boolean exportGeneralLedgerExcelRP(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) {
		
		// sub account is empty then we are exporting sub ledger report
		if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
			String activityname;
			String activitycode=objGeneralLedgerBean.getActivityCode();
			activityname=objGeneralLedgerDao.getactivityname(activitycode);
			objGeneralLedgerBean.setActivityname(activityname);
		}
		if (objGeneralLedgerBean.getSubAccountCode() != "") {

			GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
			List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
			try {

				
				GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
				
				    //.first
				if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalanceRP(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReportRP(objGeneralLedgerBean);
					//second
				}else{
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalanceRP(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReportRP(objGeneralLedgerBean);
				}
				String Formcode = "F0298";
				String Exporttype=".xls";
				String ExportName="GeneralLedger";
				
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
		            DataFormat NumFormat = workbook.createDataFormat();
		            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
		            usdFormat.cloneStyleFrom(my_style3); // Copy existing style
		            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
					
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

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
					excelSheet1.protectSheet("password");
					workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
					
					

					// set main header
					setExcelMainHeaderSubLedgerGL(excelSheet, my_style,objGeneralLedgerBean);
					
					//setExcelHeaderSubLedger1(excelSheet, my_style2,objGeneralLedgerBean);


					// set header
					setExcelHeaderSubLedgerGL(excelSheet,excelSheet1, my_style1,objGeneralLedgerBean);
					


					// Default column widths (SXSSF safe)
					for (int i = 0; i < 27; i++) {
					    excelSheet.setColumnWidth(i, 6000);
					    excelSheet1.setColumnWidth(i, 6000);
					}

					// Freeze first 3 rows (Header1 + Header2 + ColumnNames)
					excelSheet.createFreezePane(0, 3);

					// Apply AutoFilter on Row 3 (index 2)
					Row headerRow = excelSheet.getRow(2); // Column labels row
					if (headerRow != null) {
					    int lastColumn = headerRow.getLastCellNum() - 1;  // should be AA
					    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
					}

					
					// set Data
					setExcelRowsSubLedger(workbook,excelSheet,objGeneralLedgerOPBean, objGeneralLedgerBean,lGeneralLedgerList, my_style1, my_style2, usdFormat,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align);

					excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
					excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
					excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
					excelSheet.setColumnWidth(14, 5000);

					// export excell
					String sFileUrl = writeExcel(workbook, exportFilesPath);
					objGeneralLedger.setSuccess(true);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
				} catch (Exception e) {
					objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		
			
		}else{
			List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getGeneralLedgerListOPRP(objGeneralLedgerBean);
			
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

				XSSFCellStyle my_style_narration = (XSSFCellStyle) workbook.createCellStyle();
				my_style_narration.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				my_style_narration.setWrapText(true);
				
				XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
				my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
	            DataFormat NumFormat = workbook.createDataFormat();
	            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
	            usdFormat.cloneStyleFrom(my_style3); // Copy existing style
	            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
				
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

				SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
				excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
				
				SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
				excelSheet1.protectSheet("password");
				workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
				
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
				
				// set main header
				setExcelMainHeaderSecondary(excelSheet, my_style,objGeneralLedgerBean,companyName);

				// set header
				setExcelHeaderSecondary(excelSheet,excelSheet1, my_style1, objGeneralLedgerBean);
				// Default column widths
				for (int i = 0; i < 27; i++) {
				    excelSheet.setColumnWidth(i, 6000);
				    excelSheet1.setColumnWidth(i, 6000);
				}

				// Freeze row 1–3
				excelSheet.createFreezePane(0, 3);

				// AutoFilter on Row 3 (index 2)
				Row headerRow = excelSheet.getRow(2);
				if (headerRow != null) {
				    int lastColumn = headerRow.getLastCellNum() - 1;
				    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
				}

				
				// set Data
				excelSheet.setColumnWidth(5, 5000);
				setExcelRowsSecondary(workbook,excelSheet, lGeneralLedgerList,objGeneralLedgerBean, my_style1, my_style2, usdFormat,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align,my_style_narration);
				excelSheet.setColumnWidth(10, 5000);
				excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
				excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
				excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
				

				// export excell
				String sFileUrl = writeExcel(workbook, exportFilesPath);

			} catch (Exception e) {
				e.printStackTrace();
			} finally {

			}
		}
		

		return true;
	}

	@Override
	public String exportTransactionLevelExcel(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) {

		String exportedFileName = "";
		
		TrialBalanceBean objTrialBalanceBean = new TrialBalanceBean();
		objTrialBalanceBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());
		objTrialBalanceBean.setSubGroupCode(objGeneralLedgerBean.getSubGroupCode());
		objTrialBalanceBean.setAcctHeadCode(objGeneralLedgerBean.getMainAccountCode());
		objTrialBalanceBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());
		objTrialBalanceBean.setFromDate(objGeneralLedgerBean.getFromDate());
		objTrialBalanceBean.setToDate(objGeneralLedgerBean.getToDate());
		
		List<TrialBalanceBean> lTrialBalanceList = objTrialBalanceDao.getTrialBalanceGLList(objTrialBalanceBean);
		String Formcode = "F0298";
		String Exporttype=".xls";
		String ExportName="General Ledger";
		
		
		try {
			// Blank workbook
			//HSSFWorkbook workbook = new HSSFWorkbook();
						
			XSSFColor babyPinkColor = new XSSFColor(
			        new byte[]{(byte)244, (byte)194, (byte)194}
			);

			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			my_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontName("Arial");
			font.setFontHeight((short) 200);
			font.setColor(IndexedColors.BLACK.getIndex());
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(babyPinkColor);
			my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			// black text
			XSSFFont font1 = (XSSFFont) workbook.createFont();
			font1.setFontName("Arial");
			font1.setFontHeightInPoints((short) 10);
			font1.setBold(true);
			font1.setColor(IndexedColors.BLACK.getIndex());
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
            DataFormat NumFormat = workbook.createDataFormat();
            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
            usdFormat.cloneStyleFrom(my_style3); // Copy existing style
            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
			
			SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
			excelSheet1.protectSheet("password");
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), SXSSFWorkbook.SHEET_STATE_HIDDEN);
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

			// set main header
			setExcelMainHeaderTB(excelSheet, my_style,objGeneralLedgerBean,companyName);

			// set header
			setExcelHeaderTB(excelSheet,excelSheet1, objGeneralLedgerBean, my_style1);

			// Default column widths
			for (int i = 0; i < 27; i++) {
			    excelSheet.setColumnWidth(i, 6000);
			    excelSheet1.setColumnWidth(i, 6000);
			}

			// Freeze row 1–3
			excelSheet.createFreezePane(0, 3);

			// AutoFilter on Row 3 (index 2)
			Row headerRow = excelSheet.getRow(2);
			if (headerRow != null) {
			    int lastColumn = headerRow.getLastCellNum() - 1;
			    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
			}
			
			// set Data
			setExcelRowsTB(excelSheet, lTrialBalanceList,objGeneralLedgerBean, my_style1, my_style2, usdFormat);

			excelSheet.setColumnWidth(6, 5000); // Adjust width for TC Debit
			excelSheet.setColumnWidth(7, 5000); // Adjust width for BC Debit
			excelSheet.setColumnWidth(8, 5000); // Adjust width for TC Credit
			excelSheet.setColumnWidth(9, 5000);

			// export excell
			exportedFileName = writeExcel(workbook, exportFilesPath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0298","","Export with Opening Balance");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return exportedFileName;
	}


	public void setExcelMainHeaderTB(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean,String companyName) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));
		Cell cell = row.createCell( 0);
		cell.setCellValue("General ledger"+" "+companyName+ " " +objGeneralLedgerBean.getFromDate().trim()+" - "+objGeneralLedgerBean.getToDate());
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderTB(SXSSFSheet excelSheet, SXSSFSheet excelSheet1, GeneralLedgerBean objGeneralLedgerBean, XSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			Row row = excelSheet.createRow( 2);
			row.setHeight(  (short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Main Account");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Sub Account");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Transaction No");
			
			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Transaction Date");
			
			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Narration");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				cell6.setCellValue("Opening Balance(MYR)");
			}else{
				cell6.setCellValue("Opening Balance");
			}
			
			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Debit");

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Credit");

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				cell9.setCellValue("Closing Balance(MYR)");
			}else{
				cell9.setCellValue("Closing Balance");	
			}

			// Second Sheet

						Row row1 = excelSheet1.createRow((short) 2);
						row1.setHeight((short) 350);

						Cell cellOne = row1.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");

						Cell cellTwo = row1.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

						Row row2 = excelSheet1.createRow((short) 3);
						row2.setHeight((short) 350);

						Cell cellThree = row2.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");

						Cell cellFour = row2.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

						Row row3 = excelSheet1.createRow((short) 4);
						row3.setHeight((short) 350);

						Cell cellFive = row3.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");

						Cell cellSix = row3.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());

						Row row4 = excelSheet1.createRow((short) 5);
						row4.setHeight((short) 350);

						Cell cellSeven = row4.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DOWNLOADED USER");

						Cell cellEight = row4.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

						Row row5 = excelSheet1.createRow((short) 6);
						row5.setHeight((short) 350);

						Cell cellNine = row5.createCell(2);
						cellNine.setCellStyle(my_style1);
						cellNine.setCellValue("EXPORTED TIME");

						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
						LocalDateTime now = LocalDateTime.now();

						Cell cellTen = row5.createCell(3);
						cellTen.setCellStyle(my_style1);
						cellTen.setCellValue(dtf.format(now));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsTB(SXSSFSheet excelSheet, List<TrialBalanceBean> lTrialBalanceList, GeneralLedgerBean objGeneralLedgerBean, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0, dOpeningBal = 0.0;
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			for (TrialBalanceBean objTrialBalanceBean : lTrialBalanceList) {
				Row row = excelSheet.createRow( record++);
				row.setHeight( (short)  350);
				for (int i = 0; i < 9; i++) {
					excelSheet.autoSizeColumn(i);
				}

				String sAccountHead = "";
				sAccountHead = objTrialBalanceBean.getAcctHeadCode() + "-" + objTrialBalanceBean.getAcctHeadName();
				

					Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(sno++);

					Cell cell1 = row.createCell(1);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(sAccountHead));
					row.createCell(2).setCellStyle(my_style2);
					row.createCell(3).setCellStyle(my_style2);
					row.createCell(4).setCellStyle(my_style2);
					row.createCell(5).setCellStyle(my_style2);

					Cell cell6 = row.createCell(6);
					cell6.setCellStyle(my_style3);
					cell6.setCellValue(objTrialBalanceBean.getOpeningBalance());
					dOpeningBal = dOpeningBal + objTrialBalanceBean.getOpeningBalance();
					
					Cell cell7 = row.createCell(7);
					cell7.setCellStyle(my_style3);
					cell7.setCellValue(objTrialBalanceBean.getDebitAmount());
					dTotalDebitAmt = dTotalDebitAmt + objTrialBalanceBean.getDebitAmount();

					Cell cell8 = row.createCell(8);
					cell8.setCellStyle(my_style3);
					cell8.setCellValue(objTrialBalanceBean.getCreditAmount());
					dTotalCreditAmt = dTotalCreditAmt + objTrialBalanceBean.getCreditAmount();

					Cell cell9 = row.createCell(9);
					cell9.setCellStyle(my_style3);
					cell9.setCellValue(objTrialBalanceBean.getCurrentBalance());
					firstRow = record;

					if (objTrialBalanceBean.getlTBTransactionList().size() > 0) {
						for (TrialBalanceBean objTrialBalanceSABean : objTrialBalanceBean.getlTBTransactionList()) {
							Row rowsg = excelSheet.createRow( record++);
							rowsg.setHeight( (short)  350);
							firstSgRow = record;
							Cell cellsg0 = rowsg.createCell(0);
							cellsg0.setCellStyle(my_style2);
							cellsg0.setCellValue(sno++);

							String sSubAccountCode = checkNullValue(objTrialBalanceSABean.getSubAccountCode()) + "-" + checkNullValue(objTrialBalanceSABean.getSubAccountName());
							Cell cellsg2 = rowsg.createCell(2);
							cellsg2.setCellStyle(my_style2);
							cellsg2.setCellValue(checkNullValue(sSubAccountCode));

							rowsg.createCell(1).setCellStyle(my_style2);
							rowsg.createCell(3).setCellStyle(my_style2);
							rowsg.createCell(4).setCellStyle(my_style2);
							rowsg.createCell(5).setCellStyle(my_style2);

							Cell cellsg6 = rowsg.createCell(6);
							cellsg6.setCellStyle(my_style3);
							cellsg6.setCellValue(objTrialBalanceSABean.getOpeningBalance());
							
							Cell cellsg7 = rowsg.createCell(7);
							cellsg7.setCellStyle(my_style3);
							cellsg7.setCellValue(objTrialBalanceSABean.getDebitAmount());

							Cell cellsg8 = rowsg.createCell(8);
							cellsg8.setCellStyle(my_style3);
							cellsg8.setCellValue(objTrialBalanceSABean.getCreditAmount());

							Cell cellsg9 = rowsg.createCell(9);
							cellsg9.setCellStyle(my_style3);
							cellsg9.setCellValue(objTrialBalanceSABean.getCurrentBalance());

							if (objTrialBalanceSABean.getlSATransactionLevelList().size() > 0) {
								for (TrialBalanceBean objTrialBalanceTransactionBean : objTrialBalanceSABean.getlSATransactionLevelList()) {
									Row rowah = excelSheet.createRow( record++);
									rowah.setHeight(  (short) 350);

									Cell cellah0 = rowah.createCell(0);
									cellah0.setCellStyle(my_style2);
									cellah0.setCellValue(sno++);

									String sTransactionNo = objTrialBalanceTransactionBean.getTransactionNo();
									Cell cellah3 = rowah.createCell(3);
									cellah3.setCellStyle(my_style2);
									cellah3.setCellValue(checkNullValue(sTransactionNo));

									rowah.createCell(1).setCellStyle(my_style2);
									rowah.createCell(2).setCellStyle(my_style2);
									
									String sTransactionDate = objTrialBalanceTransactionBean.getTransactionDate();
									Cell cellah4 = rowah.createCell(4);
									cellah4.setCellStyle(my_style3);
									cellah4.setCellValue(checkNullValue(sTransactionDate));
									
									String sNarration = objTrialBalanceTransactionBean.getNarration();
									Cell cellah5 = rowah.createCell(5);
									cellah5.setCellStyle(my_style3);
									cellah5.setCellValue(checkNullValue(sNarration));

									Cell cellah6 = rowah.createCell(6);
									cellah6.setCellStyle(my_style3);
									cellah6.setCellValue("");
									
									Cell cellah7 = rowah.createCell(7);
									cellah7.setCellStyle(my_style3);
									cellah7.setCellValue(objTrialBalanceTransactionBean.getDebitAmount());

									Cell cellah8 = rowah.createCell(8);
									cellah8.setCellStyle(my_style3);
									cellah8.setCellValue(objTrialBalanceTransactionBean.getCreditAmount());

									Cell cellah9 = rowah.createCell(9);
									cellah9.setCellStyle(my_style3);
									cellah9.setCellValue("");
									

								}
							}
							lastRow = record;
						//	excelSheet.groupRow(firstSgRow, lastRow);
							//excelSheet.setRowGroupCollapsed(firstSgRow, true);
						}

					}
					lastRow = record;
				//	excelSheet.groupRow(firstRow, lastRow);
				//	excelSheet.setRowGroupCollapsed(firstRow, true);

			}

			// Create total row
			Row rowTotal = excelSheet.createRow( record++);
			rowTotal.setHeight( (short)  350);

			rowTotal.createCell(0).setCellStyle(my_style1);
			rowTotal.createCell(1).setCellStyle(my_style1);
			rowTotal.createCell(2).setCellStyle(my_style1);
			rowTotal.createCell(3).setCellStyle(my_style1);
			rowTotal.createCell(4).setCellStyle(my_style1);
			rowTotal.createCell(5).setCellStyle(my_style1);
			rowTotal.createCell(6).setCellStyle(my_style1);

			Cell cellah1 = rowTotal.createCell(1);
			cellah1.setCellStyle(my_style1);
			cellah1.setCellValue("Total");

			Cell cellah6 = rowTotal.createCell(6);
			cellah6.setCellStyle(my_style1);
			cellah6.setCellValue(dOpeningBal);
			
			Cell cellah7 = rowTotal.createCell(7);
			cellah7.setCellStyle(my_style1);
			cellah7.setCellValue(dTotalDebitAmt);

			Cell cellah8 = rowTotal.createCell(8);
			cellah8.setCellStyle(my_style1);
			cellah8.setCellValue(dTotalCreditAmt);

			Cell cellah9 = rowTotal.createCell(9);
			cellah9.setCellStyle(my_style1);
			cellah9.setCellValue(dOpeningBal+(dTotalDebitAmt - dTotalCreditAmt));
			
			
			// ADDITIONAL CHANGES
			
						record = record + 2;
						
						Row row1 = excelSheet.createRow((short) record++);
						row1.setHeight((short) 350);

						Cell cellOne = row1.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");

						Cell cellTwo = row1.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());

						Row row2 = excelSheet.createRow((short) record++);
						row2.setHeight((short) 350);

						Cell cellThree = row2.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");

						Cell cellFour = row2.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());

						Row row3 = excelSheet.createRow((short) record++);
						row3.setHeight((short) 350);

						Cell cellFive = row3.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");

						Cell cellSix = row3.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());
						
						Row row4 = excelSheet.createRow((short) record++);
						row4.setHeight((short) 350);

						Cell cellSeven = row4.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DATE TAKEN");

						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
						LocalDateTime now = LocalDateTime.now();

						Cell cellEight = row4.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(dtf.format(now));
						
						
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public GeneralLedgerBean getOpeningBalanceValue(GeneralLedgerBean objGeneralLedgerBean) {
		// TODO Auto-generated method stub
		return objGeneralLedgerDao.getOpeningBalanceValue(objGeneralLedgerBean);
	}

	@Override
	public List<GeneralLedgerBean> getSubLedgerReport_only(GeneralLedgerBean objGeneralLedgerBean) {
		// TODO Auto-generated method stub
		return objGeneralLedgerDao.getSubLedgerReport_only(objGeneralLedgerBean);
	}

	
	@Override
	public GeneralLedgerResultBean getLedgerReportPrint(GeneralLedgerBean objStaffLedgerBean) {
		// TODO Auto-generated method stub
		return objGeneralLedgerDao.getLedgerReportPrint(objStaffLedgerBean);
		
	}

	
	//Excel Export1
	@Override
	public boolean exportGeneralLedgerExcelOPSubLedger(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) {
		
		String Formcode = "F0366";
		String Exporttype=".xlsx";
		String ExportName="subLedger";
		
		// sub account is empty then we are exporting sub ledger report
		if (objGeneralLedgerBean.getSubAccountCode() != "") {

			GeneralLedgerResultBean objGeneralLedger = new GeneralLedgerResultBean();
			List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
			try {

				
				GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
				
				    //.first
				if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
					//second
				}else{
					objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
					lGeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
				}
				
				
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
		            DataFormat NumFormat = workbook.createDataFormat();
		            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
		            usdFormat.cloneStyleFrom(my_style); // Copy existing style
		            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
		            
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

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					
					SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
					excelSheet1.protectSheet("password");
					workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
					// set main header
					setExcelMainHeaderSubLedgerGL(excelSheet, my_style,objGeneralLedgerBean);
					
					//setExcelHeaderSubLedger1(excelSheet, my_style2,objGeneralLedgerBean);


					// set header
					setExcelHeaderSubLedgerGL(excelSheet,excelSheet1, my_style1,objGeneralLedgerBean);
					


//					for (int i = 0; i < 14; i++) {
//						excelSheet.autoSizeColumn(i);
//					}
//					for (int i = 0; i < 14; i++) {
//						excelSheet1.autoSizeColumn(i);
//					}
					
					// set Data
					setExcelRowsSubLedger(workbook,excelSheet,objGeneralLedgerOPBean, objGeneralLedgerBean,lGeneralLedgerList, my_style1, my_style2, usdFormat,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align);
					excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
					excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
					excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
					excelSheet.setColumnWidth(14, 5000);
					for (int i = 0; i < 26; i++) {
						excelSheet.autoSizeColumn(i);
					}
					for (int i = 0; i < 26; i++) {
						excelSheet1.autoSizeColumn(i);
					}

					// export excell
					String sFileUrl = writeExcelSUBLEDGEREXCEL(workbook, exportFilesPath);
					objGeneralLedger.setSuccess(true);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
					try {
						GeneralLedgerBean beanLog = new GeneralLedgerBean();
						auditLogDao.auditLogForInsertList(beanLog,"F0366","","EXPORT");
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				} catch (Exception e) {
					objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (DataAccessException e) {
				e.printStackTrace();
			}
		
			
		}else{
			List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getGeneralLedgerListOP(objGeneralLedgerBean);
			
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

				XSSFCellStyle my_style_narration = (XSSFCellStyle) workbook.createCellStyle();
				my_style_narration.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style_narration.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				my_style_narration.setWrapText(true);
				
				XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
				my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
				my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
	            DataFormat NumFormat = workbook.createDataFormat();
	            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
	            usdFormat.cloneStyleFrom(my_style3); // Copy existing style
	            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
				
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

				SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("General Ledger");
				excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
				
				SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
				excelSheet1.protectSheet("password");
				workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), HSSFWorkbook.SHEET_STATE_HIDDEN);
				
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

				
				// set main header
				setExcelMainHeaderSecondary(excelSheet, my_style,objGeneralLedgerBean,companyName);

				// set header
				setExcelHeaderSecondary(excelSheet,excelSheet1, my_style1, objGeneralLedgerBean);

				
				// set Data
//				excelSheet.setColumnWidth(5, 5000);
				setExcelRowsSecondary(workbook,excelSheet, lGeneralLedgerList,objGeneralLedgerBean, my_style1, my_style2, usdFormat,my_style_green,my_style_green_right_align,my_style_red,my_style_red_right_align,my_style_narration);
				excelSheet.setColumnWidth(10, 5000);
				excelSheet.setColumnWidth(11, 5000); // Adjust width for TC Debit
				excelSheet.setColumnWidth(12, 5000); // Adjust width for BC Debit
				excelSheet.setColumnWidth(13, 5000); // Adjust width for TC Credit
				for (int i = 0; i < 26; i++) {
					excelSheet.autoSizeColumn(i);
				}
				for (int i = 0; i < 26; i++) {
					excelSheet1.autoSizeColumn(i);
				}

				// export excell
				String sFileUrl = writeExcelSUBLEDGEREXCEL(workbook, exportFilesPath);
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					GeneralLedgerBean beanLog = new GeneralLedgerBean();
					auditLogDao.auditLogForInsertList(beanLog,"F0366","","EXPORT");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		

		return true;
	}
	
	private String writeExcelSUBLEDGEREXCEL(SXSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/subLedger.xlsx";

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
			url = path + "/subLedger.xlsx";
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
	public GeneralLedgerBean getOpeningBalance(GeneralLedgerBean objGeneralLedgerBean) {
		// TODO Auto-generated method stub
		return objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
	}
	
	
	
	@Override
	public boolean auditReportExcel(String path, GeneralLedgerBean objGeneralLedgerBean) {
		String sFileUrl = "";
		String Formcode = "F3663";
		String Exporttype=".xlsx";
		String ExportName="AuditReport";
		
		
		
		try {
			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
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
			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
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
			
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
            DataFormat NumFormat = workbook.createDataFormat();
            XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
            usdFormat.cloneStyleFrom(my_style2); // Copy existing style
            usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
            
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
	//		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);
			my_style3.setFont(font4);
			
			XSSFCellStyle my_style4 = (XSSFCellStyle) workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);
			
			XSSFCellStyle my_style5 = (XSSFCellStyle) workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);
			
			XSSFCellStyle my_style6 = (XSSFCellStyle) workbook.createCellStyle();
			my_style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style6.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			
			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Audit Report");

			// set main header
			setExcelMainHeaderAudit(excelSheet, my_style);

			// set header
			setExcelHeaderAudit(excelSheet, my_style1);

			List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.auditReportList(objGeneralLedgerBean);
			// set Data
			setExcelRowsAudit(excelSheet, lGeneralLedgerList , usdFormat, my_style3, my_style4, my_style5,my_style6);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			sFileUrl = writeExcelAudit(workbook, path);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3663","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;

	}
	
	
	public void setExcelMainHeaderAudit(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				14 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Audit Report");
		cell.setCellStyle(my_style);
	}
	
	
	public void setExcelHeaderAudit(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Account Number");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Account Name");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Journal entry number");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Description of entry");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Journal entry type");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("BC Debit");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("BC Credit");
			
			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("TC Debit");
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("TC Credit");
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Posted by");

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Posted date");

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Effective date");

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Manual entry identification");

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Company code");

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Company name");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setExcelRowsAudit(SXSSFSheet excelSheet, List<GeneralLedgerBean> lGeneralLedgerList, XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4,
			 XSSFCellStyle my_style5, XSSFCellStyle my_style6) {

		long record = 3, sno = 1;
		
		try {

			for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {
				
				Row row = excelSheet.createRow((int) record++);
				row.setHeight((short) 350);
				
			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style2);
			cell0.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadCode()));

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadName()));

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getJournal_entry_number()));

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getDescription_of_entry()));

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style2);
			cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getJournal_entry_type()));

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style2);
			cell5.setCellValue(checkDoubleValue(objGeneralLedgerBean.getBcDebit()));

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style2);
			cell6.setCellValue(checkDoubleValue(objGeneralLedgerBean.getBcCredit()));

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style2);
			cell7.setCellValue(checkDoubleValue(objGeneralLedgerBean.getTcDebit()));
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style2);
			cell8.setCellValue(checkDoubleValue(objGeneralLedgerBean.getTcCredit()));
			
			//
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style2);
			cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getPosted_by()));

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style2);
			cell10.setCellValue(checkNullValue(objGeneralLedgerBean.getPosted_date()));

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style2);
			cell11.setCellValue(checkNullValue(objGeneralLedgerBean.getEffective_date()));

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(checkNullValue(objGeneralLedgerBean.getManual_entry_identification()));

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style2);
			cell13.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyCode()));

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style3);
			cell14.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyName()));

				
			
			
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	private String writeExcelAudit(SXSSFWorkbook myWorkBook, String path) {

		String l_str_file_out = path + "/AuditReport.xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		
		dirCreatory.deleteOnExit();
		
		String url = "";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);

			url = path + "/AuditReport.xlsx";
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
	public List<UserMasterBean> getCompanyList() {
		return objGeneralLedgerDao.getCompanyList();
	}
	
	private Integer checkIntegerValue(Integer value) {

		Integer t = 0;
		try {
			if (value == null || value.equals("null")) {
				value = 0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	private Double checkDoubleValue(Double value) {

		Double t = 0.0;
		try {
			if (value == null || value.equals("null")) {
				value = 0.0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	
	
	// GL ledger seq based excel start //
	@Override
		public String ledgerSeqExcel(String exportFilesPath, GeneralLedgerBean objGeneralLedgerBean) {
		
		String exportedFileName = "";
		
		List<GeneralLedgerBean> lGeneralLedgerList = objGeneralLedgerDao.getGLSequenceList(objGeneralLedgerBean);
			
			if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
				String activityname;
				String activitycode=objGeneralLedgerBean.getActivityCode();
				activityname=objGeneralLedgerDao.getactivityname(activitycode);
				objGeneralLedgerBean.setActivityname(activityname);
			}
			
			String Formcode = "F0298";
			String Exporttype=".xls";
			String ExportName="GeneralLedgerSeqBasedReport";
			
			try {


				// Blank workbook
				SXSSFWorkbook workbook = new SXSSFWorkbook();
				workbook.setCompressTempFiles(true);
				
				XSSFColor babyPinkColor = new XSSFColor(
				        new byte[]{(byte)244, (byte)194, (byte)194}
				);

				
				//HSSFWorkbook workbook = new HSSFWorkbook();
				XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
				my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
				my_style.setAlignment(my_style.ALIGN_CENTER);
				my_style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
				my_style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				
				Font font = workbook.createFont();
				font.setFontHeight((short) 200);
				font.setFontName("Arial");
				font.setColor(IndexedColors.BLACK.getIndex());
				font.setBoldweight(Font.BOLDWEIGHT_BOLD);
				font.setFontHeightInPoints((short) 15);
				my_style.setFont(font);
				XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
				my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
				my_style1.setAlignment(XSSFCellStyle.ALIGN_CENTER);
				my_style1.setFillForegroundColor(babyPinkColor);
				my_style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				
				XSSFFont font1 = (XSSFFont) workbook.createFont();
				font1.setFontName("Arial");
				font1.setFontHeightInPoints((short) 10);
				font1.setBold(true);
				font1.setColor(IndexedColors.BLACK.getIndex());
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
				DataFormat NumFormat = workbook.createDataFormat();
				XSSFCellStyle numberStyle = (XSSFCellStyle) workbook.createCellStyle();
				numberStyle.cloneStyleFrom(my_style3);
				numberStyle.setDataFormat(NumFormat.getFormat("#,##0.00"));

				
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
				SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("GeneralLedgerSeqBasedReport");
				excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
				
				//HSSFSheet excelSheet =  workbook.createSheet("General Ledger");
				SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Protected Sheet");
				excelSheet1.protectSheet("password");
				workbook.setSheetHidden(workbook.getSheetIndex(excelSheet1), XSSFWorkbook.SHEET_STATE_HIDDEN);
				
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);

				
				// set main header
				setExcelMainHeaderByLedgerSeq(excelSheet, my_style,objGeneralLedgerBean,companyName);

				// set header
				setExcelHeaderByLedgerSeq(excelSheet,excelSheet1, my_style1,objGeneralLedgerBean);

				// Default column widths
				for (int i = 0; i < 27; i++) {
				    excelSheet.setColumnWidth(i, 6000);
				    excelSheet1.setColumnWidth(i, 6000);
				}

				// Freeze row 1–3
				excelSheet.createFreezePane(0, 3);

				// AutoFilter on Row 3 (index 2)
				Row headerRow = excelSheet.getRow(2);
				if (headerRow != null) {
				    int lastColumn = headerRow.getLastCellNum() - 1;
				    excelSheet.setAutoFilter(new CellRangeAddress(2, 2, 0, lastColumn));
				}

				
				// set Data
				setExcelRowsByLedgerSeq(workbook,excelSheet,objGeneralLedgerBean,lGeneralLedgerList, my_style1, my_style2, numberStyle,cellDateStyle);

				

				// export excell
				exportedFileName = writeLedgerSeqExcel(workbook, exportFilesPath);
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
				
				try {
					GeneralLedgerBean beanLog = new GeneralLedgerBean();
					auditLogDao.auditLogForInsertList(beanLog,"F0298","","Export Excel By Ledger Seq No");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				}catch (Exception e) {
			}	
			return exportedFileName;
		}

		public void setExcelMainHeaderByLedgerSeq(SXSSFSheet excelSheet, XSSFCellStyle my_style,GeneralLedgerBean objGeneralLedgerBean,String companyName) {
			Row row = excelSheet.createRow( 0);
			excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 25));
			if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
				excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 26));
			}
			Cell cell = row.createCell( 0);
			cell.setCellValue("General Ledger Sequence Based Report"+" "+companyName+ " " +objGeneralLedgerBean.getFromDate().trim()+" - "+objGeneralLedgerBean.getToDate());
			cell.setCellStyle(my_style);
		}
		
		public void setExcelHeaderByLedgerSeq(SXSSFSheet excelSheet, SXSSFSheet excelSheet1, XSSFCellStyle my_style1,GeneralLedgerBean objGeneralLedgerBean) {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {

				
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
				Row row = excelSheet.createRow( 2);
				row.setHeight( (short) 350);

				Cell cell0 = row.createCell(0);
				cell0.setCellStyle(my_style1);
				cell0.setCellValue("Sl #");
				
				

				Cell cell1 = row.createCell(1);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Ledger Number");
				
				Cell cell2 = row.createCell(2);
				cell2.setCellStyle(my_style1);
				cell2.setCellValue("Company");
				
				Cell cell3 = row.createCell(3);
				cell3.setCellStyle(my_style1);
				cell3.setCellValue("Company Name");
				
				Cell cell4 = row.createCell(4);
				cell4.setCellStyle(my_style1);
				cell4.setCellValue("Main Account code");

				Cell cell5 = row.createCell(5);
				cell5.setCellStyle(my_style1);
				cell5.setCellValue("Main Account name");

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style1);
				cell6.setCellValue("Sub Account code");

				Cell cell7 = row.createCell(7);
				cell7.setCellStyle(my_style1);
				cell7.setCellValue("Sub Account Name");

				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style1);
				cell8.setCellValue("Transaction No");
				
				Cell cell76 = row.createCell(9);
				cell76.setCellStyle(my_style1);
				cell76.setCellValue("Intra Company Voucher No");

				Cell cell9 = row.createCell(10);
				cell9.setCellStyle(my_style1);
				cell9.setCellValue("Transaction Dt");
				
				Cell cell10 = row.createCell(11);
				cell10.setCellStyle(my_style1);
				cell10.setCellValue("Party Inv No");
				
				Cell cell11 = row.createCell(12);
				cell11.setCellStyle(my_style1);
				cell11.setCellValue("Narration");

				Cell cell12 = row.createCell(13);
				cell12.setCellStyle(my_style1);
				cell12.setCellValue("Currency");

				Cell cell13 = row.createCell(14);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Ex Rate");

				Cell cell14 = row.createCell(15);
				cell14.setCellStyle(my_style1);
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cell14.setCellValue("Debit(MYR)");
				}else{
				cell14.setCellValue("TC Debit");
				}
				
				Cell cell15 = row.createCell(16);
				cell15.setCellStyle(my_style1);
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cell15.setCellValue("Debit(USD)");
				}else{
					cell15.setCellValue("BC Debit");				
				}
				
				Cell cell16 = row.createCell(17);
				cell16.setCellStyle(my_style1);
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
					cell16.setCellValue("Credit(MYR)");
				}else{
				cell16.setCellValue("TC Credit");
				}
				
				Cell cell17 = row.createCell(18);
				cell17.setCellStyle(my_style1);
				if(objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0029") || objGeneralLedgerBean.getCompanyCode().equalsIgnoreCase("C0033")){
				cell17.setCellValue("Credit(USD)");
				}else{
					cell17.setCellValue("BC Credit");	
				}
				
				Cell cell18 = row.createCell(19);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("Vessel");

				Cell cell19 = row.createCell(20);
				cell19.setCellStyle(my_style1);
				cell19.setCellValue("Voyage");
				

				
				Cell cell20 = row.createCell(21);
				cell20.setCellStyle(my_style1);
				cell20.setCellValue("Service");
				
				Cell cell21 = row.createCell(22);
				cell21.setCellStyle(my_style1);
				cell21.setCellValue("Status");
				
				
				Cell cell22 = row.createCell(23);
				cell22.setCellStyle(my_style1);
				cell22.setCellValue("Allocated To");
				
				Cell cell2122 = row.createCell(24);
				cell2122.setCellStyle(my_style1);
				cell2122.setCellValue("Allocated To2");
				
				Cell cell23 = row.createCell(25);
				cell23.setCellStyle(my_style1);
				cell23.setCellValue("Posted By");
				
				if(objGeneralLedgerBean.getActivityCode()!=null&&!"".equalsIgnoreCase(objGeneralLedgerBean.getActivityCode())){
					Cell cell24 = row.createCell(26);
					cell24.setCellStyle(my_style1);
					cell24.setCellValue("Activity type");
				}
				
				
				// Second Sheet
				
				Row row1 = excelSheet1.createRow((short) 2);
				row1.setHeight((short) 350);
				
				Cell cellOne = row1.createCell(2);
				cellOne.setCellStyle(my_style1);
				cellOne.setCellValue("FROM DATE");
				
				Cell cellTwo = row1.createCell(3);
				cellTwo.setCellStyle(my_style1);
				cellTwo.setCellValue(objGeneralLedgerBean.getFromDate().trim());
				
				Row row2 = excelSheet1.createRow((short) 3);
				row2.setHeight((short) 350);
				
				Cell cellThree = row2.createCell(2);
				cellThree.setCellStyle(my_style1);
				cellThree.setCellValue("TO DATE");
				
				Cell cellFour = row2.createCell(3);
				cellFour.setCellStyle(my_style1);
				cellFour.setCellValue(objGeneralLedgerBean.getToDate().trim());
				
				Row row3 = excelSheet1.createRow((short) 4);
				row3.setHeight((short) 350);
				
				Cell cellFive = row3.createCell(2);
				cellFive.setCellStyle(my_style1);
				cellFive.setCellValue("COMPANY");
				
				Cell cellSix = row3.createCell(3);
				cellSix.setCellStyle(my_style1);
				cellSix.setCellValue(companyName.trim());
				
				Row row4 = excelSheet1.createRow((short) 5);
				row4.setHeight((short) 350);
				
				Cell cellSeven = row4.createCell(2);
				cellSeven.setCellStyle(my_style1);
				cellSeven.setCellValue("DOWNLOADED USER");
				
				Cell cellEight = row4.createCell(3);
				cellEight.setCellStyle(my_style1);
				cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());
				
				Row row5 = excelSheet1.createRow((short) 6);
				row5.setHeight((short) 350);
				
				Cell cellNine = row5.createCell(2);
				cellNine.setCellStyle(my_style1);
				cellNine.setCellValue("EXPORTED TIME");
				
				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
				LocalDateTime now = LocalDateTime.now();
				
				Cell cellTen = row5.createCell(3);
				cellTen.setCellStyle(my_style1);
				cellTen.setCellValue(dtf.format(now));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		public void setExcelRowsByLedgerSeq(SXSSFWorkbook workbook,SXSSFSheet excelSheet,GeneralLedgerBean objbean, List<GeneralLedgerBean> lGeneralLedgerList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
				XSSFCellStyle my_style3, CellStyle cellDateStyle) {
			int record = 3, sno = 1;

			double dTotalTCDebitAmt = 0.0, dTotalTCCreditAmt = 0.0;
			double dTotalBCDebitAmt = 0.0, dTotalBCCreditAmt = 0.0;
			try {
				String companyCodes[] = objbean.getCompanyCode().split(",");
				String compCode = "";
				if (companyCodes.length > 1) {
					for (int i = 0; i < companyCodes.length; i++) {
						if (compCode == "") {
							compCode = "'" + companyCodes[i] + "'";
						} else {
							compCode += "," + "'" + companyCodes[i] + "'";
						}
					}
				} else {
					for (int i = 0; i < companyCodes.length; i++) {
						compCode = "'" + companyCodes[i] + "'";
					}
				}
				
				String companyName = jdbcTemplate.queryForObject(
						"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(
					    createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
				dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
				dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				
				for (GeneralLedgerBean objGeneralLedgerBean : lGeneralLedgerList) {
					Row row = excelSheet.createRow(record++);
					row.setHeight( (short)  350);
					

					Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(sno++);

					Cell cell109 = row.createCell(1);
					cell109.setCellStyle(my_style2);
					cell109.setCellValue(objGeneralLedgerBean.getLedgerNo());
					
					
					
					Cell cell1 = row.createCell(2);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyCode()));
					
					Cell cell2 = row.createCell(3);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue(checkNullValue(objGeneralLedgerBean.getCompanyName()));

					Cell cell3 = row.createCell(4);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadCode()));

					Cell cell4 = row.createCell(5);
					cell4.setCellStyle(my_style2);
					cell4.setCellValue(checkNullValue(objGeneralLedgerBean.getAccountHeadName()));

					Cell cell5 = row.createCell(6);
					cell5.setCellStyle(my_style2);
					cell5.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountCode()));

					Cell cell6 = row.createCell(7);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(checkNullValue(objGeneralLedgerBean.getSubAccountName()));

					Cell cell7 = row.createCell(8);
					cell7.setCellStyle(my_style2);
					cell7.setCellValue(checkNullValue(objGeneralLedgerBean.getTransactionNo()));
					
					Cell cell74 = row.createCell(9);
					cell74.setCellStyle(my_style2);
					cell74.setCellValue(checkNullValue(objGeneralLedgerBean.getVoucherNo()));

					DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
					Date date = format.parse(checkNullValue(objGeneralLedgerBean.getTransactionDate()));
					Cell cell8 = row.createCell(10);
					cell8.setCellStyle(dateCellStyle2);
					cell8.setCellValue(date);	
					
					Cell cell9 = row.createCell(11);
					cell9.setCellStyle(my_style2);
					cell9.setCellValue(checkNullValue(objGeneralLedgerBean.getPartyInvoiceNo()));
					
					Cell cell10 = row.createCell(12);
					cell10.setCellStyle(my_style2);
					cell10.setCellValue(checkNullValue(objGeneralLedgerBean.getNarration()));
					
					Cell cell11 = row.createCell(13);
					cell11.setCellStyle(my_style2);
					cell11.setCellValue(checkNullValue(objGeneralLedgerBean.getCurrency()));
					
					Cell cell12 = row.createCell(14);
					cell12.setCellStyle(my_style2);
					cell12.setCellValue(objGeneralLedgerBean.getExchangeRate());
					
					
					Cell cell13 = row.createCell(15);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objGeneralLedgerBean.getTcDebit());
				
					Cell cell14 = row.createCell(16);
					cell14.setCellStyle(my_style2);
					cell14.setCellValue(objGeneralLedgerBean.getBcDebit());
					
					Cell cell15 = row.createCell(17);
					cell15.setCellStyle(my_style2);
					cell15.setCellValue(objGeneralLedgerBean.getTcCredit());
					
					Cell cell16 = row.createCell(18);
					cell16.setCellStyle(my_style2);
					cell16.setCellValue(objGeneralLedgerBean.getBcCredit());
					
					Cell cell17 = row.createCell(19);
					cell17.setCellStyle(my_style2);
					cell17.setCellValue(objGeneralLedgerBean.getVesselCode());
					
					Cell cell18 = row.createCell(20);
					cell18.setCellStyle(my_style2);
					cell18.setCellValue(objGeneralLedgerBean.getVoyageCode());
					
					Cell cell19 = row.createCell(21);
					cell19.setCellStyle(my_style2);
					cell19.setCellValue(objGeneralLedgerBean.getSectorCode());
					
					Cell cell20 = row.createCell(22);
					cell20.setCellStyle(my_style2);
					cell20.setCellValue(objGeneralLedgerBean.getAllocationStatus());
					
					Cell cell21 = row.createCell(23);
					cell21.setCellStyle(my_style2);
					cell21.setCellValue(objGeneralLedgerBean.getAllocatedTo());
					
					
					Cell cell212 = row.createCell(24);
					cell212.setCellStyle(my_style2);
					cell212.setCellValue(objGeneralLedgerBean.getAllocatedTo2());

					Cell cell22 = row.createCell(25);
					cell22.setCellStyle(my_style2);
					cell22.setCellValue(objGeneralLedgerBean.getCreatedBy());
					
					if(objbean.getActivityCode()!=null&&!"".equalsIgnoreCase(objbean.getActivityCode())){
					Cell cell23 = row.createCell(26);
					cell23.setCellStyle(my_style2);
					cell23.setCellValue(objbean.getActivityname());
					}

					dTotalBCCreditAmt = dTotalBCCreditAmt + objGeneralLedgerBean.getBcCredit();
					dTotalTCDebitAmt = dTotalTCDebitAmt + objGeneralLedgerBean.getTcDebit();
					dTotalBCDebitAmt = dTotalBCDebitAmt + objGeneralLedgerBean.getBcDebit();
					dTotalTCCreditAmt = dTotalTCCreditAmt + objGeneralLedgerBean.getTcCredit();
				}

				// Create total row
				Row rowTotal = excelSheet.createRow( record++);
				rowTotal.setHeight( (short)  350);

				rowTotal.createCell(0).setCellStyle(my_style1);
				rowTotal.createCell(1).setCellStyle(my_style1);
				rowTotal.createCell(2).setCellStyle(my_style1);
				rowTotal.createCell(3).setCellStyle(my_style1);
				rowTotal.createCell(4).setCellStyle(my_style1);
				rowTotal.createCell(5).setCellStyle(my_style1);
				rowTotal.createCell(6).setCellStyle(my_style1);
				rowTotal.createCell(7).setCellStyle(my_style1);
				rowTotal.createCell(8).setCellStyle(my_style1);
				rowTotal.createCell(9).setCellStyle(my_style1);
				rowTotal.createCell(10).setCellStyle(my_style1);
				rowTotal.createCell(11).setCellStyle(my_style1);
				rowTotal.createCell(12).setCellStyle(my_style1);
				rowTotal.createCell(13).setCellStyle(my_style1);
				rowTotal.createCell(14).setCellStyle(my_style1);

				
				
				Cell cellah1 = rowTotal.createCell(1);
				cellah1.setCellStyle(my_style1);
				cellah1.setCellValue("Total");

				Cell cellahTcdbt13 = rowTotal.createCell(15);
				cellahTcdbt13.setCellStyle(my_style1);
				cellahTcdbt13.setCellValue(dTotalTCDebitAmt);
				
				Cell cellahBcdbt14 = rowTotal.createCell(16);
				cellahBcdbt14.setCellStyle(my_style1);
				cellahBcdbt14.setCellValue(dTotalBCDebitAmt);

				Cell cellahTcCrdt15 = rowTotal.createCell(17);
				cellahTcCrdt15.setCellStyle(my_style1);
				cellahTcCrdt15.setCellValue(dTotalTCCreditAmt);
				
				Cell cellahBcCrdt16 = rowTotal.createCell(18);
				cellahBcCrdt16.setCellStyle(my_style1);
				cellahBcCrdt16.setCellValue(dTotalBCCreditAmt);
				
//				rowTotal.createCell(18).setCellStyle(my_style1);
				rowTotal.createCell(19).setCellStyle(my_style1);
				rowTotal.createCell(20).setCellStyle(my_style1);
				rowTotal.createCell(21).setCellStyle(my_style1);
				rowTotal.createCell(22).setCellStyle(my_style1);
				rowTotal.createCell(23).setCellStyle(my_style1);

				rowTotal.createCell(24).setCellStyle(my_style1);
				rowTotal.createCell(25).setCellStyle(my_style1);
				if(objbean.getActivityCode()!=null&&!"".equalsIgnoreCase(objbean.getActivityCode())){
				rowTotal.createCell(26).setCellStyle(my_style1);
				}
				// ADDITIONAL CHANGES
				
				record = record + 2;
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cellOne = row1.createCell(2);
				cellOne.setCellStyle(my_style1);
				cellOne.setCellValue("FROM DATE");

				Cell cellTwo = row1.createCell(3);
				cellTwo.setCellStyle(my_style1);
				cellTwo.setCellValue(objbean.getFromDate().trim());

				Row row2 = excelSheet.createRow((short) record++);
				row2.setHeight((short) 350);

				Cell cellThree = row2.createCell(2);
				cellThree.setCellStyle(my_style1);
				cellThree.setCellValue("TO DATE");

				Cell cellFour = row2.createCell(3);
				cellFour.setCellStyle(my_style1);
				cellFour.setCellValue(objbean.getToDate().trim());

				Row row3 = excelSheet.createRow((short) record++);
				row3.setHeight((short) 350);

				Cell cellFive = row3.createCell(2);
				cellFive.setCellStyle(my_style1);
				cellFive.setCellValue("COMPANY");

				Cell cellSix = row3.createCell(3);
				cellSix.setCellStyle(my_style1);
				cellSix.setCellValue(companyName.trim());
				
				Row row4 = excelSheet.createRow((short) record++);
				row4.setHeight((short) 350);

				Cell cellSeven = row4.createCell(2);
				cellSeven.setCellStyle(my_style1);
				cellSeven.setCellValue("DATE TAKEN");

				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				LocalDateTime now = LocalDateTime.now();

				Cell cellEight = row4.createCell(3);
				cellEight.setCellStyle(my_style1);
				cellEight.setCellValue(dtf.format(now));
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
		private String writeLedgerSeqExcel(SXSSFWorkbook myWorkBook, String path) {

//			String sOutFile = path + "/GLSequenceBasedReport.xlsx";

			 // timestamp
		    String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
		    String finalFileName = "GLSequenceBasedReport_" + timeStamp + ".xlsx";
		    
		 // full path to save file
		    String sOutFile = path + "/" + finalFileName;
		    
			File dirCreatory = new File(path);
			if (!dirCreatory.exists()) {
				dirCreatory.mkdir();
			}
			String url = "";

			FileOutputStream fileOut = null;
			//System.out.println("filepath" + sOutFile);
			try {
				fileOut = new FileOutputStream(sOutFile);
				myWorkBook.write(fileOut);
				url = path + "/GLSequenceBasedReport.xlsx";
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					fileOut.close();
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
			return finalFileName;
		}
		
		// GL ledger seq based excel end //
	
}

