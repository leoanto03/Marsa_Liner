package com.feedertech.salesmktg.swappurchaseExcessReport;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfPendingPurchaseInvoice.DfPendingPurchaseGIBean;


@Service
public class SwapPurchaseExcessReportServiceImpl implements SwapPurchaseExcessReportService {

	@Autowired
	SwapPurchaseExcessReportDAO swapPurchaseExcess;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public SwapPurchaseExcessReportResultBean getexcessSwapInvList() {
		// TODO Auto-generated method stub
		return swapPurchaseExcess.getexcessSwapInvList();
	}
	
	@Override
	public SwapPurchaseExcessReportResultBean getSearchList(SwapPurchaseExcessReportBean objBean) {
		// TODO Auto-generated method stub
		return swapPurchaseExcess.getSearchList(objBean);
	}

	@Override
	public DfPendingPurchaseGIBean getdfviewList(String seaId, String swapId, String cyc) {
		// TODO Auto-generated method stub
		return swapPurchaseExcess.getdfviewList(seaId,swapId,cyc);
	}

	@Override
	public List<ProvisionalAllocationBean> getAllocateCharges(String seaId, String swapId, String cyc,String voyage) {
		// TODO Auto-generated method stub
		return swapPurchaseExcess.getAllocateCharges(seaId,swapId,cyc,voyage);
	}

	@Override
	public SwapPurchaseExcessReportResultBean updatePiano(DfPendingPurchaseGIBean objBean) {
		// TODO Auto-generated method stub
		return swapPurchaseExcess.updatePiano(objBean);
	}

	@Override
	public List<SelectivityBean> getPartnersList() {
		// TODO Auto-generated method stub
		return swapPurchaseExcess.getPartnersList();
	}

	@Override
	public String excessExport(SwapPurchaseExcessReportBean objBean, String exportFilesPath, String number) {
		
		
		String Formcode = "F3808";
		String Exporttype=".xlsx";
		String ExportName="Swap Excess Purchase";
		// TODO Auto-generated method stub
		String error = "";
		SwapPurchaseExcessReportResultBean rBean = new SwapPurchaseExcessReportResultBean();
		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			XSSFCellStyle mainHeaderResultStyle = wb.createCellStyle();
			mainHeaderResultStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderResultStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderResultStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderResultStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderResultStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = wb.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Calibri");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderResultStyle.setFont(font2);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Calibri");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 9);
			subHeaderStyle.setFont(font1);

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font12 = wb.createFont();
			font12.setFontName("Calibri");
			font12.setColor(HSSFColor.BLACK.index);
			font12.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font12.setFontHeightInPoints((short) 11);

			my_style2.setFont(font12);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			rBean = swapPurchaseExcess.excessExport(objBean);
			
			XSSFSheet exsheet = wb.createSheet("Swap Excess Purchase");
			
			setMainHeader(wb,mainHeaderResultStyle,objBean,exsheet);
			setSubHeader(wb,subHeaderStyle, objBean,exsheet);
			
			error = setExcelRows(wb, rBean, mainHeaderResultStyle, subHeaderStyle, objBean, my_style2,exsheet);
			
			for (int i = 0; i < 10; i++) {
				exsheet.autoSizeColumn(i);
			}

			writeExcel(wb, exportFilesPath, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private void setSubHeader(XSSFWorkbook wb, XSSFCellStyle subHeaderStyle, SwapPurchaseExcessReportBean objBean, XSSFSheet exsheet) {
		// TODO Auto-generated method stub
		
		int count = 0;
		
		try {

			Row row = exsheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("JV No.");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("SWAP Dec");
			
			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("CYCLE");
			
			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Voyage");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("SWAP Partner");
			
			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Excess Amt");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Surcharge Amt");
			
			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Total Excess Amt.");

			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("PIA No.");
			
			cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("PIA Status");
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setMainHeader(XSSFWorkbook wb, XSSFCellStyle mainHeaderResultStyle, SwapPurchaseExcessReportBean objBean, XSSFSheet exsheet) {
		// TODO Auto-generated method stub
		try {

			Row row = exsheet.createRow((short) 0);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("SWAP EXCESS PURCHASE SUMMARY");

			cell0 = row.createCell(1);
			cell0.setCellStyle(mainHeaderResultStyle);
			cell0.setCellValue("");
			exsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private String setExcelRows(XSSFWorkbook wb, SwapPurchaseExcessReportResultBean rBean, XSSFCellStyle mainHeaderResultStyle, XSSFCellStyle subHeaderStyle, SwapPurchaseExcessReportBean objBean, XSSFCellStyle my_style2, XSSFSheet exsheet) {
		// TODO Auto-generated method stub
		String error = "";
		int rowCount = 3;
		try {
			
			for(SwapPurchaseExcessReportBean bean : rBean.getExcessList()) {
				
				int count = 0;
				
				Row row = exsheet.createRow(rowCount);
				
				Cell cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getJvno());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getSwapDec());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getCycles());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getVoyage());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getSupplier());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getExcAmt());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getSurAmt());
				
				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getTotAmt());

				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getInvoiceNo());

				cell0 = row.createCell(count++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getStatus());
				
				rowCount += 1;				
				
			}
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	private void writeExcel(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String l_str_file_out = exportFilesPath + "/Swap_Purchase_Excess_" + number + ".xlsx";
		FileOutputStream fileOut = null;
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
