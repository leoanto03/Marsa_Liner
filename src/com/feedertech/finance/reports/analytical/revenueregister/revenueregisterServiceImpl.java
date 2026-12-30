package com.feedertech.finance.reports.analytical.revenueregister;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestReportBean;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

@Service
public class revenueregisterServiceImpl implements revenueregisterService {

	@Autowired
	revenueregisterDAO operationBudgetDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	

	@Override
	public List<revenueregister> getRevenueReport(revenueregister objrevenueregister) throws CustomException {
		// TODO Auto-generated method stub
		return operationBudgetDAO.geRevenueRegisterList(objrevenueregister);
	}

	@Override
	public void generateExcelByVoyCompletdt(revenueregister objWholeData, String filepath, String fileNme) {

		
		String Formcode = "F3437";
		String Exporttype=".xlsx";
		String ExportName="RevenueRegisterByVoyCompletionDt";
		try {
			
			ArrayList loadingList = new ArrayList();
			FreightManifestResultBean freightManifestReportBean = new FreightManifestResultBean();
			// Create HSSFWork Book
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			SXSSFSheet excelsheet =  (SXSSFSheet) workbook.createSheet("RevenueRegisterByVoyCompletionDt");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader1(excelsheet, subHeaderStyle);
			setExcelRows1(excelsheet, workbook, objWholeData, subHeaderStyle);
			
			
			loadingList = operationBudgetDAO.getContainerList(objWholeData);
			freightManifestReportBean.setDynamicConList(loadingList);
			
			SXSSFSheet excelsheet1 = (SXSSFSheet) workbook.createSheet("FreightManifestByVoyCompletionDt");
			excelsheet1.setRandomAccessWindowSize(100);
			setExcelMainHeaderFreight(excelsheet1, mainHeaderStyle);
			setFinalLoadingSummaryVoyageDetailsFreight(excelsheet1, workbook, subHeaderStyle );
			setExcelSubHeaderFreight(excelsheet1, subHeaderStyle);

			 setExcelRowsFreight(excelsheet1, freightManifestReportBean, workbook, subHeaderStyle);
			 
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "RevenueRegisterByVoyCompletionDt";
			}
			writeExcel1(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3435","","Export Revenue based on Voyage Completion Date");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}
	
	private void setExcelRowsFreight(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean, SXSSFWorkbook workbook,
			XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints( (short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			short df = workbook.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = (XSSFCellStyle) workbook.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = workbook.createFont();
			fontdt.setFontHeight( (short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints( (short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight( (short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints( (short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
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
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);

			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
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
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
			double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			System.out.println("FM Excel List Size="+freightManifestReportBean.getDynamicConList().size());
			List<FreightManifestReportBean> freightManifestList = freightManifestReportBean.getDynamicConList();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {
				/* oldPod = objBean.getPodId(); */

				if (i == 0) {

					Row row = excelsheet.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVesselName());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPolId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPodId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBlNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceDt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getGiNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPhcNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();

					// System.out.println("sub tot" + std40 + "::gt=" + td40);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG20());
					stoog20 += freightManifestList.get(i).getOOG20();
					toog20 += freightManifestList.get(i).getOOG20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG40());
					stoog40 += freightManifestList.get(i).getOOG40();
					toog40 += freightManifestList.get(i).getOOG40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
					stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
					tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
					stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
					tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
					stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
					tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getFlexi40()); stFLEXI40 +=
					 * freightManifestList.get(i).getFlexi40(); tFLEXI40 +=
					 * stFLEXI40;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue(freightManifestList.get(i).getIm20());
					 * stIm51 += freightManifestList.get(i).getIm20(); tIm51 +=
					 * stIm51;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue(freightManifestList.get(i).getIm40());
					 * stIm40 += freightManifestList.get(i).getIm40(); tIm40 +=
					 * stIm40;
					 */

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
					stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
					tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
					stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
					stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
					tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
					stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
					tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
					stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
					stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
							Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
							Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;

					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getThcrev());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getJeacost()); 
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getCmbcost());
					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					tTsFt += freightManifestList.get(i).getFreightinvoi();
					 
					
				/*	cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFirstleg());
					*/
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSecleg());
					
					/*stFstLeg += freightManifestList.get(i).getFirstleg();
					tFstLeg += freightManifestList.get(i).getFirstleg();*/
					stSectLeg += freightManifestList.get(i).getSecleg();
					tSectLeg += freightManifestList.get(i).getSecleg();
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style_dt);
					cell.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTsFlag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOD());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).gettInvoiceNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());

					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getUnbilledInvoiceAmount());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDischargedate());
					
					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getExvoyage());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style2);
					 * cell.setCellValue(freightManifestList
					 * .get(i).getSpecial());
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalEmpty());
					 * stTotalempty +=
					 * freightManifestList.get(i).getTotalEmpty(); tTotalempty
					 * += stTotalempty;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalRefer());
					 * stTotalRefer +=
					 * freightManifestList.get(i).getTotalRefer(); tTotalRefer
					 * += stTotalRefer;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotaloogSlot());
					 * stTotOogslot +=
					 * freightManifestList.get(i).getTotaloogSlot(); tTotOOgslot
					 * += stTotOogslot;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalEmptyMoves()); stTEM
					 * += freightManifestList.get(i).getTotalEmptyMoves(); tTEM
					 * += stTEM;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalLadenMoves()); stTLM
					 * += freightManifestList.get(i).getTotalLadenMoves(); tTLM
					 * += stTLM;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getTotalMoves()); stTotMoves
					 * += freightManifestList.get(i).getTotalMoves(); tTotMoves
					 * += stTotMoves;
					 */

					rCount = rCount + 1;

				} else {

					if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
							&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

						Row row1 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVesselName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSectorName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPolId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPodId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBlNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceDt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getGiNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPhcNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMlo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getShipment());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();

						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell1.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getThcrev());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getJeacost());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getCmbcost());
						
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						tTsFt += freightManifestList.get(i).getFreightinvoi();
						
					/*	cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFirstleg());
						*/
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSecleg());
						
					/*	stFstLeg += freightManifestList.get(i).getFirstleg();
						tFstLeg += freightManifestList.get(i).getFirstleg();*/
						stSectLeg += freightManifestList.get(i).getSecleg();
						tSectLeg += freightManifestList.get(i).getSecleg();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style_dt);
						cell1.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));
						
				
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTsFlag());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).gettInvoiceNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBillingTerms());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getRemarks());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getUnbilledInvoiceAmount());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDischargedate());
						
						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + freightManifestList.get(i - 1).getPodId());
						for (int c = count; c <= 19; c++) {
							cell2 = row2.createCell(c);
							cell2.setCellStyle(totalStyle);
							count++;
						}
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI20);
						stFLEXI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco20);
						stImco20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco40);
						stImco40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOf);
						stOf = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIamt);
						stIamt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stGIamt);
						stGIamt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stPhcAmt);
						stPhcAmt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDbtAmt);
						stDbtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCrtAmt);
						stCrtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalAmt);
						stTotalAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stThcrev);
						stThcrev = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stJeacost);
						stJeacost = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCmbcost);
						stCmbcost = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTsFt);
						stTsFt = 0;
						/*cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFstLeg);
						stFstLeg = 0;*/
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stSectLeg);
						stSectLeg = 0;
						
					
						
					
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");


						rCount = rCount + 1;

						Row row3 = excelsheet.createRow(rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVesselName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSectorName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPolId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPodId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBlNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceDt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getGiNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPhcNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMlo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getShipment());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();
						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG20());
						stoog20 += freightManifestList.get(i).getOOG20();
						toog20 += freightManifestList.get(i).getOOG20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG40());
						stoog40 += freightManifestList.get(i).getOOG40();
						toog40 += freightManifestList.get(i).getOOG40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getMh40()));
						stMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());
						tMH40 += Integer.parseInt(freightManifestList.get(i).getMh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getDh40()));
						stDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());
						tDH40 += Integer.parseInt(freightManifestList.get(i).getDh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getRh40()));
						stRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());
						tRH40 += Integer.parseInt(freightManifestList.get(i).getRh40());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell3.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getThcrev());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getJeacost());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getCmbcost());

						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						 tTsFt += freightManifestList.get(i).getFreightinvoi();
						
							/*cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getFirstleg());
							*/
							
							cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getSecleg());
							
						/*	stFstLeg += freightManifestList.get(i).getFirstleg();
							tFstLeg += freightManifestList.get(i).getFirstleg();*/
							stSectLeg += freightManifestList.get(i).getSecleg();
							tSectLeg += freightManifestList.get(i).getSecleg();
							
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style_dt);
						cell3.setCellValue(formatter.parse(freightManifestList.get(i).getSailing_dt()));

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTsFlag());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).gettInvoiceNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getRemarks());

						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getUnbilledInvoiceAmount());
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getUnbilledQuotatioNo());
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDischargedate());
						
						
						
						rCount = rCount + 1;
					}

				}

				if (i == freightManifestList.size() - 1) {

					Row row4 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + freightManifestList.get(i).getPodId());
					for (int c = count; c <= 19; c++) {
						cell4 = row4.createCell(c);
						cell4.setCellStyle(totalStyle);
						count++;
					}
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI20);
					stFLEXI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco20);
					stImco20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco40);
					stImco40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOf);
					stOf = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIamt);
					stIamt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stGIamt);
					stGIamt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stPhcAmt);
					stPhcAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDbtAmt);
					stDbtAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCrtAmt);
					stCrtAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalAmt);
					stTotalAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stThcrev);
					stThcrev = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stJeacost);
					stJeacost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCmbcost);
					stCmbcost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTsFt);
					stTsFt = 0;
					
				/*	cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFstLeg);
					stFstLeg = 0;*/
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stSectLeg);
					stSectLeg = 0;				
					
					
									
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					rCount = rCount + 1;

					Row row5 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");
					for (int c = count; c <= 19; c++) {
						cell5 = row5.createCell(c);
						cell5.setCellStyle(totalStyle);
						count++;
					}

				

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);
					System.out.println("gt=" + td40);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOf);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIamt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tGIamt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tPhcAmt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDbtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCrtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalAmt);

					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tThcrev);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tJeacost);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCmbcost);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTsFt);
					
					/*cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFstLeg);*/
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tSectLeg);
					

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					rCount = rCount + 1;
					
				List<CommonUtilityBean> lbean=	freightManifestReportBean.getLgeneralinvoiceDetail();
				  
				if(lbean!=null && lbean.size()>0){
					for(int g=0;g<lbean.size();g++){
						CommonUtilityBean bean=lbean.get(g);
				
					Row row6 = excelsheet.createRow(rCount);
					count = 0;
					if(g==0){
						Cell cell6 = row6.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 8));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("General Invoice Details ");
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						for(int r=10;r<14;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(14);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						for(int r=15;r<49;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						
						
					}else{
						Cell cell6 = row6.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 8));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("");
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						for(int r=10;r<14;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(14);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						for(int r=15;r<49;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
					}
					System.out.println("bean.getId()"+bean.getId());
					count = 49;
					Cell cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(Double.parseDouble(bean.getText()));

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getSubject());
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					rCount=rCount+1;
					
					}
					
				}
				 
							Row  row6 = excelsheet.createRow(rCount);
					count = 0;
					Cell cell6 = row6.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 48));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("General Invoice Amount ");
					count = 49;
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount());

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(freightManifestReportBean.getGeneralInvAmount()+tTotalAmt);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tThcrev);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tJeacost);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tCmbcost);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
				
					
					globalGrandTotal = rCount + 2;
				}

			}

			//slotCalculationMethodVesselandVoyage(excelsheet, freightManifestReportBean, workbook, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void slotCalculationMethodVesselandVoyage(SXSSFSheet excelsheet, FreightManifestResultBean freightManifestReportBean,
			SXSSFWorkbook workbook, int globalGrandTotal, XSSFCellStyle subHeaderStyle) {
		int finaltotal20 = 0, finaltotal40 = 0, finaltotaltues = 0;
		double finalweight = 0.0, finalSlotLoss = 0.0;
		/**
		 * Content
		 */
		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight( (short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints( (short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		/**
		 * Number Aligned
		 */
		XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
		Font font2 = workbook.createFont();
		font2.setFontHeight( (short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints( (short) 10);

		my_style3.setFont(font2);
		my_style3.setWrapText(true);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		/**
		 * Sub Total and Grand Total
		 */

		XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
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

		XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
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

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow(globalGrandTotal);
		Row row1 = excelsheet.createRow(globalGrandTotal + 1);
		String portSeq = "";
		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");
		
		Cell cell11 = row1.createCell(0);
		cell11.setCellStyle(subHeaderStyle);
		cell11 = row1.createCell(1);
		cell11.setCellStyle(subHeaderStyle);
		
		ArrayList slotHeaderList = freightManifestReportBean.getSlotList();
		for (int slotHeadeIndex = 0; slotHeadeIndex < slotHeaderList.size(); slotHeadeIndex++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			
			cell.setCellValue(slotHeaderList.get(slotHeadeIndex).toString());
			excelsheet.addMergedRegion(new CellRangeAddress( frstRowOfSlot,  frstRowOfSlot, slotPosition,  slotPosition + 2));

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");

			slotPosition += 2;
		}

		cell = row.createCell(++slotPosition);

		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");
		excelsheet.addMergedRegion(new CellRangeAddress( frstRowOfSlot,  frstRowOfSlot, slotPosition,  slotPosition + 2));

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");

		globalGrandTotal = globalGrandTotal + 2;
		// setSlotTotal
		int length = 0;
		ArrayList grandTotalList = new ArrayList();
		for (int slotRow = 0; slotRow < freightManifestReportBean.getPortList().size(); slotRow++) {
			FreightManifestReportBean obj = (FreightManifestReportBean) freightManifestReportBean.getPortList().get(slotRow);
			Row row2 = excelsheet.createRow(globalGrandTotal);
			int slotTotIndex = 2;
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(totalStyle);
			cell2.setCellValue(obj.getPol());

			cell2 = row2.createCell(1);
			cell2.setCellStyle(totalStyle);
			cell2.setCellValue(obj.getPod());
			int grandTot = 0;
			length = obj.getSlotTotal().size();
			for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
				cell2 = row2.createCell(slotTotIndex);
				cell2.setCellStyle(my_style3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				grandTot = Integer.parseInt(obj.getSlotTotal().get(slotRowWthTotal).toString());
				cell2.setCellValue(grandTot);
				if (grandTotalList.size() >= length) {
					// System.out.println("iff=" + grandTot + "  List val==" +
					// Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
					grandTotalList.set(slotRowWthTotal, grandTot + Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
				} else {
					// System.out.println("else=" + grandTot);
					grandTotalList.add(grandTot);
				}
				slotTotIndex = slotTotIndex + 1;
			}

			globalGrandTotal++;

		}
		Row row3 = excelsheet.createRow(globalGrandTotal);

		Cell cell3 = row3.createCell(0);
		cell3.setCellStyle(totalStyle);
		cell3.setCellValue("Grand  Total ");
		excelsheet.addMergedRegion(new CellRangeAddress( globalGrandTotal,  globalGrandTotal, 0, 1));
		cell3 = row3.createCell(1);
		cell3.setCellStyle(my_style2);
		int slotTotIndex = 2;
		for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
			cell3 = row3.createCell(slotTotIndex);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(Integer.parseInt(grandTotalList.get(slotRowWthTotal).toString()));
			slotTotIndex = slotTotIndex + 1;
		}

	}
	
	private void setExcelMainHeaderFreight(SXSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 50));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Freight Manifest");

	}

	private void setFinalLoadingSummaryVoyageDetailsFreight(SXSSFSheet excelsheet, SXSSFWorkbook workbook, XSSFCellStyle subHeaderStyle ) {

		XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight( (short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints( (short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		int rowCount = 2;

	}

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelSubHeaderFreight(SXSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = excelsheet.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Dt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("GInv. No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Inv NO.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Inv NO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Inv NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI-20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI-40");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IM51-20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IM51-40");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ocean Freight(USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
 			cell.setCellValue("GInv Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Amt(USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC REV");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JEA COST");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CMB COST");
			
/*			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S FREIGHT TRANSFER");
			*/
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("1 Leg T/S FREIGHT TRANSFER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("2 Leg T/S FREIGHT INCOME");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Billing Terms");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UnBilled Invoice Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Unbilled Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Discharge Date");

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	 
 
	
	
	///////////////

	private void setExcelSubHeader1(SXSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int i = 0;
			Cell cell ;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			 
			cell = row.createCell(0);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voucher No");

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voucher Dt");

			cell = row.createCell(2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Completion Date");

			cell = row.createCell(3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Year");
			
			cell = row.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Month");

			cell = row.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Week");

			cell = row.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Payer code");

			cell = row.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Short Name");

			cell = row.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Name");

			cell = row.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Customer code");

			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Short Name");

			cell = row.createCell(11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Customer Name");

			cell = row.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Currency Code");

			cell = row.createCell(13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Conversion Rate");

			cell = row.createCell(14);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Bc Amount");
			
			cell = row.createCell(15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Tc Amount");

			cell = row.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Acct Head Code");

			cell = row.createCell(17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Acct Head Name");

			cell = row.createCell(18);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Group Code");

			cell = row.createCell(19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Group Acct Name");

			cell = row.createCell(20);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Narration");

			cell = row.createCell(21);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(22);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(23);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");
			
			cell = row.createCell(24);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL");
			
			cell = row.createCell(25);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pol");
			
			cell = row.createCell(26);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("pod");
			
			cell = row.createCell(27);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("fpod");

			cell = row.createCell(28);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER CATEGORY");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows1(SXSSFSheet excelsheet, SXSSFWorkbook workbook, revenueregister objWholeData, XSSFCellStyle subHeaderStyle) {
		List<revenueregister> lrevenuebean = operationBudgetDAO.generateExcelByVoyCompletdt(objWholeData);
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = (XSSFCellStyle) workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle cellStyle2 = (XSSFCellStyle) workbook.createCellStyle();
			cellStyle2.setWrapText(true);
			cellStyle2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			cellStyle2.setVerticalAlignment(HSSFCellStyle.VERTICAL_BOTTOM);

			int rCount = 5;

			for (int i = 0; i < lrevenuebean.size(); i++) {
				Row row = excelsheet.createRow(rCount);

				Cell cell;

				cell = row.createCell(0);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getParticulars());

				DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
				Date date = format.parse(lrevenuebean.get(i).getLedgerdt());
				cell = row.createCell(1);
				cell.setCellStyle(cellDateStyle);
				cell.setCellValue(date);

				Date date1 = format.parse(lrevenuebean.get(i).getCompletiondate());
				cell = row.createCell(2);
				cell.setCellStyle(cellDateStyle);
				cell.setCellValue(date1);

				cell = row.createCell(3);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getYear());
				
				cell = row.createCell(4);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getVmonth());

				cell = row.createCell(5);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getWeek());

				cell = row.createCell(6);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getPayercode());

				cell = row.createCell(7);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getPayershortname());

				cell = row.createCell(8);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getPayername());

				cell = row.createCell(9);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getMlocode());

				cell = row.createCell(10);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getMloshortname());

				cell = row.createCell(11);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getMloname());

				cell = row.createCell(12);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getCurrency_code());

				cell = row.createCell(13);
				cell.setCellStyle(my_style2);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lrevenuebean.get(i).getExrate());
				cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);

				cell = row.createCell(14);
				cell.setCellStyle(my_style2);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lrevenuebean.get(i).getBcamount());
				cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);

				cell = row.createCell(15);
				cell.setCellStyle(my_style2);
				cell.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell.setCellValue(lrevenuebean.get(i).getTcamount());
				cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);

				cell = row.createCell(16);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getAcctheadcode());

				cell = row.createCell(17);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getAcctheadname());

				cell = row.createCell(18);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getSubgroupcode());

				cell = row.createCell(19);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getSubgroupacctname());

				cell = row.createCell(20);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getNarration());

				cell = row.createCell(21);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getVessel());

				cell = row.createCell(22);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getVoyage());

				cell = row.createCell(23);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getSector());
				
				cell = row.createCell(24);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getBlno());
				
				cell = row.createCell(25);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getPol());
				
				cell = row.createCell(26);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getPod());
				
				cell = row.createCell(27);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getFpod());
				
				cell = row.createCell(28);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lrevenuebean.get(i).getMloCategory());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel1(SXSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		//filePath="F:\\uploads";
		if (!filePathName.equals("RevenueRegisterByVoyCompletionDt")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/RevenueRegisterByVoyCompletionDt.xlsx";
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
	
	@Override
	public void excellexport(revenueregisterResultBean objWholeData, String filepath, String fileNme) {

		String Formcode = "F3437";
		String Exporttype=".xlsx";
		String ExportName="RevenueRegister";
		
		try {
			// Create HSSFWork Book
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			SXSSFSheet excelsheet = (SXSSFSheet) workbook.createSheet("RevenueRegister");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle, objWholeData);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "RevenueRegister";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3437","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	private void setExcelRows(SXSSFSheet excelsheet, SXSSFWorkbook workbook, revenueregisterResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<revenueregister> lrevenuebean = objWholeData.getLrevenueregisterlist();
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = (XSSFCellStyle) workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = (XSSFCellStyle) workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = (XSSFCellStyle) workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			CellStyle cellDateStyle = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			cellDateStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd-mm-yyyy"));
			cellDateStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			cellDateStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			XSSFCellStyle cellStyle2 = (XSSFCellStyle) workbook.createCellStyle();
	        cellStyle2.setWrapText(true);
	        cellStyle2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	        cellStyle2.setVerticalAlignment(HSSFCellStyle.VERTICAL_BOTTOM);
	        
	        DateFormat dt1 = new SimpleDateFormat("dd MMM yyyy");
			DateFormat dt2 = new SimpleDateFormat("MMM-yyyy");
			
			CreationHelper createHelper1 = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
					createHelper1.createDataFormat().getFormat("dd-mmm-yy"));
			
			CellStyle dateCellStyle3 = workbook.createCellStyle();
			dateCellStyle3.setDataFormat(
					createHelper1.createDataFormat().getFormat("MMM-YY"));
			
			int rCount = 5;

			for (int i = 0; i < lrevenuebean.size(); i++) {
				Row row = excelsheet.createRow( rCount);
				List<ReportHeaderBean> header = objWholeData.getLrevenueheaderlist();

				for (int j = 0; j < header.size(); j++) {

					Cell cell;
					
					if (header.get(j).getId().equals("mloshortname")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getMloshortname());
					}
					if (header.get(j).getId().equals("mloname")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getMloname());
					}
					if (header.get(j).getId().equals("companyName")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getCompanyName());

					}
					if (header.get(j).getId().equals("payershortname")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getPayershortname());

					}
					if (header.get(j).getId().equals("payername")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getPayername());

					}
					if (header.get(j).getId().equals("paymentCenter")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getPaymentCenter());

					}
					if (header.get(j).getId().equals("countryName")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getCountryName());

					}
					if (header.get(j).getId().equals("accountname")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getAccountname());

					}
					if (header.get(j).getId().equals("invoiceNo")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getInvoiceNo());
						System.out.println(lrevenuebean.get(i).getInvoiceNo());
					}
					if (header.get(j).getId().equals("quotationNo")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getQuotationNo());

					}
					if (header.get(j).getId().equals("invoiceDt")) {

						/*cell = row.createCell(j);
						cell.setCellStyle(my_style2);					
						DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
						Date date = format.parse(lrevenuebean.get(i).getInvoiceDt());	
						System.out.println("date INVO9ICE ++++++++++++++" + date);
						cell.setCellValue(date);*/
						cell = row.createCell(j);
						Date date = dt1.parse(lrevenuebean.get(i).getInvoiceDt());
						System.out.println("invoice dt" +date );
						cell.setCellStyle(dateCellStyle2);
						cell.setCellValue(date);
					}
					if (header.get(j).getId().equals("invoiceMonth")) {
						
						cell = row.createCell(j);
						Date date = dt2.parse(lrevenuebean.get(i).getInvoiceMonth());
						System.out.println("invoiceMonth" +date );
						cell.setCellStyle(dateCellStyle3);
						cell.setCellValue(date);
//						String example = lrevenuebean.get(i).getInvoiceMonth().toString();
//						example = example.replaceAll("\\s","");
//						System.out.println("Without space string: "+ example.replaceAll("\\s",""));
//						cell = row.createCell(j);
//						cell.setCellStyle(my_style2);
//						cell.setCellValue(example);
//						System.out.println("invoice month " +example);
					}
						
						
					if (header.get(j).getId().equals("pol")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);

						cell.setCellValue(lrevenuebean.get(i).getPol());
						System.out.println(lrevenuebean.get(i).getPol());
					}
					if (header.get(j).getId().equals("pod")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getPod());
						System.out.println(lrevenuebean.get(i).getPod());
					}
					if (header.get(j).getId().equals("fpod")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getFpod());
						System.out.println(lrevenuebean.get(i).getFpod());
					}
					if (header.get(j).getId().equals("mlocode")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getMlocode());
					}
					if (header.get(j).getId().equals("vesselId")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVesselId());
						System.out.println(lrevenuebean.get(i).getVesselId());
					}
					if (header.get(j).getId().equals("voyage")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getVoyage());
						System.out.println(lrevenuebean.get(i).getVoyage());
					}
					if (header.get(j).getId().equals("sectorId")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getSectorId());
						System.out.println(lrevenuebean.get(i).getSectorId());
					}
					if (header.get(j).getId().equals("sailingDate")) {

						cell = row.createCell(j);
						DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
						if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(lrevenuebean.get(i).getSailingDate()))){
						Date date = format.parse(lrevenuebean.get(i).getSailingDate());
						System.out.println("SAILING dt" +date );
						cell.setCellStyle(cellDateStyle);
						cell.setCellValue(date);
						}else{
							cell.setCellValue("-");
						}
					}
					if (header.get(j).getId().equals("Month")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getMonth());
					}
					if (header.get(j).getId().equals("activityShortName")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getActivityShortName());
						System.out.println(lrevenuebean.get(i).getActivityShortName());
					}
					if (header.get(j).getId().equals("createdBy")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getCreatedBy());
						System.out.println(lrevenuebean.get(i).getCreatedBy());
					}
					if (header.get(j).getId().equals("creditCategory")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getCreditCategory());
						System.out.println(lrevenuebean.get(i).getCreditCategory());
					}

					if (header.get(j).getId().equals("customerType")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getCustomerType());
					}

					if (header.get(j).getId().equals("category")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getCategory());
						System.out.println(lrevenuebean.get(i).getCategory());
					}
					if (header.get(j).getId().equalsIgnoreCase("mloCategory")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getMloCategory());
						System.out.println(lrevenuebean.get(i).getMloCategory());
					}

					if (header.get(j).getId().equals("accountHeadName")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getAccountHeadName());
						System.out.println(lrevenuebean.get(i).getAccountHeadName());
					}
					if (header.get(j).getId().equals("of_usd")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getOf_usd()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
						System.out.println(lrevenuebean.get(i).getOf_usd());
					}
					if (header.get(j).getId().equals("imco_usd")) {
						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getImco_usd()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
						System.out.println(lrevenuebean.get(i).getImco_usd());
					}
					if (header.get(j).getId().equals("oog_usd")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getOog_usd()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
						System.out.println(lrevenuebean.get(i).getOog_usd());
					}
					if (header.get(j).getId().equals("cbr_usd")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getCbr_usd()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
						System.out.println(lrevenuebean.get(i).getCbr_usd());
					}
					if (header.get(j).getId().equals("rcr")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getRcr()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
						System.out.println(lrevenuebean.get(i).getRcr());
					}
					if (header.get(j).getId().equals("others_usd")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getOthers_usd()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
						System.out.println(lrevenuebean.get(i).getOthers_usd());
					}
					
					
					//BL no...........................................................................
					if (header.get(j).getId().equals("bl_no")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(lrevenuebean.get(i).getBl_no());
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					if (header.get(j).getId().equals("teus")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(lrevenuebean.get(i).getTeus());
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					if (header.get(j).getId().equals("special")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(lrevenuebean.get(i).getSpecial());
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					if (header.get(j).getId().equals("currency")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(lrevenuebean.get(i).getCurrency());
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					if (header.get(j).getId().equals("exchangerate")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble((lrevenuebean.get(i).getExchangerate())));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					if (header.get(j).getId().equals("tc_amount")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble((lrevenuebean.get(i).getTc_amount())));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					if (header.get(j).getId().equals("bc_amount")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(Double.parseDouble(lrevenuebean.get(i).getBc_amount()));
						cellStyle2.setAlignment(CellStyle.ALIGN_RIGHT);
					}
					
					if (header.get(j).getId().equals("ref_no")) {

						cell = row.createCell(j);
						cell.setCellStyle(my_style2);
						cell.setCellValue(lrevenuebean.get(i).getRef_no());
						System.out.println(lrevenuebean.get(i).getRef_no());
					}

				}
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(SXSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 39));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("RevenueRegister Report");
		
	}

	private void setExcelSubHeader(SXSSFSheet excelsheet, XSSFCellStyle subHeaderStyle, revenueregisterResultBean objWholeData) {
		try {

			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 20; i++) {
				excelsheet.autoSizeColumn(i);
			}
			List<ReportHeaderBean> header = objWholeData.getLrevenueheaderlist();
			for (int i = 0; i < header.size(); i++) {
				Cell cell = row.createCell(i);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(header.get(i).getTitle());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle
	 * subHeaderStyle) { try { int count = 0; Row row =
	 * excelsheet.createRow((short) 4); row.setHeight((short) 700);
	 * subHeaderStyle.setWrapText(true);
	 * 
	 * Cell cell = row.createCell(count); // excelsheet.addMergedRegion(new
	 * CellRangeAddress(4, 4, 0, 1)); cell.setCellValue("MLO SHORT NAME");
	 * cell.setCellStyle(subHeaderStyle);
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("COMPANY NAME");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("PAYER NAME");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("INVOICE NO");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("QUOTATION NO");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("INVOICE DATE");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("POL");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("POD");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("FPOD");
	 * 
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("VESSEL NAME"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("VOYAGE"); cell =
	 * row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("SERVICE"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("SAILING DATE");
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("MONTH"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("ACTIVITY SHORT");
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("CREATED BY"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("CUSTOMER TYPE");
	 * cell = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("CUSTOMER CATEGORY"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("CATEGORY"); cell =
	 * row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("OF_USD"); cell = row.createCell(count++);setExcelRows
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IMCO_USD"); cell =
	 * row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("OOG_USD"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("CBR_USD"); cell =
	 * row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("RCR_USD"); cell = row.createCell(count++);
	 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("OTHERS_USD"); cell
	 * = row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("AMOUNT_USD(TC_AMOUNT)"); cell =
	 * row.createCell(count++); cell.setCellStyle(subHeaderStyle);
	 * cell.setCellValue("AMOUNT(BC_AMOUNT)");
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } }
	 */

	private void writeExcel(SXSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("RevenueRegister")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/RevenueRegister.xlsx";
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

	@Override
	public List<revenueregister> getportIsoCode() {
		// TODO Auto-generated method stub
		return operationBudgetDAO.getportIsoCode();
	}

	@Override
	public List<revenueregister> getpayer() {
		// TODO Auto-generated method stub
		return operationBudgetDAO.getpayer();
	}

	@Override
	public List<revenueregister> getCustomer() {
		// TODO Auto-generated method stub
		return operationBudgetDAO.getCustomer();
	}
	
}
