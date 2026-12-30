package com.feedertech.finance.transaction.cashflowledger;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;

@Service
public class CashflowServiceImpl implements CashflowService{
	
	@Autowired
	CashflowDao  CashflowDAO;

	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<CashflowBean> getList(){
		// TODO Auto-generated method stub
		return CashflowDAO.getList();
	}
	
	

	@Override
	public List<CashflowBean> getListSearch(String fdate, String todate,
			String vendorCode) {
		// TODO Auto-generated method stub
		return CashflowDAO.getListSearch(fdate, todate, vendorCode);
	}



	@Override
	public CashflowBean edit(int rowid) throws Exception {
		// TODO Auto-generated method stub
		return CashflowDAO.edit(rowid);
	}

	@Override
	public boolean update(CashflowBean update) throws Exception {
		// TODO Auto-generated method stub
		return CashflowDAO.update(update);
	}

	@Override
	public boolean delete(int rowid) throws Exception {
		// TODO Auto-generated method stub
		return CashflowDAO.delete(rowid);
	}

	@Override
	public Object save(CashflowBean bean) throws Exception {
		// TODO Auto-generated method stub
		return CashflowDAO.save(bean);
	}

	@Override
	public CashflowResultBean selectivity() throws Exception {
		// TODO Auto-generated method stub
		return CashflowDAO.selectivity();
	}



	@Override
	public CashflowBean exportCashflowBean(String exportFilesPath,
			String fdate, String todate, String vendorCode) {
		
		CashflowBean Bean = new CashflowBean();
		
		List<CashflowBean> searchbean;
		
		if(fdate == "" && todate == "" && vendorCode == ""){
			
			searchbean = CashflowDAO.getList();
			
		}else{
			
			searchbean = CashflowDAO.getListSearch(fdate, todate, vendorCode);
			
		}
		
		if(!searchbean.isEmpty()){
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_LEFT);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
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
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			HSSFCellStyle my_stylet1 = workbook.createCellStyle();
			my_stylet1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_stylet1.setAlignment(my_style.ALIGN_RIGHT);
			my_stylet1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_stylet1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontt = workbook.createFont();
			fontt.setFontHeight((short) 200);
			fontt.setFontName("Arial");
			fontt.setColor(HSSFColor.BLACK.index);
			fontt.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontt.setFontHeightInPoints((short) 10);
			my_stylet1.setFont(fontt);
			
			HSSFCellStyle my_stylet2 = workbook.createCellStyle();
			my_stylet2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_stylet2.setAlignment(my_style.ALIGN_RIGHT);
			my_stylet2.setFillForegroundColor(HSSFColor.WHITE.index);
			my_stylet2.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontt2 = workbook.createFont();
			fontt2.setFontHeight((short) 200);
			fontt2.setFontName("Arial");
			fontt2.setColor(HSSFColor.BLACK.index);			
			fontt2.setFontHeightInPoints((short) 10);
			my_stylet2.setFont(fontt2);
			
			HSSFCellStyle my_style_green = workbook.createCellStyle();
			my_style_green.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);
			
			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);
			
			
			HSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_CENTER);
			my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);
			
			HSSFCellStyle my_style_red = workbook.createCellStyle();
			my_style_red.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red.setAlignment(my_style.ALIGN_LEFT);
		
			Font font_red = workbook.createFont();
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red.setFont(font_red);
			
			
			HSSFCellStyle my_style_red_right_align = workbook.createCellStyle();
			my_style_red_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setAlignment(my_style.ALIGN_CENTER);
			my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red_right_align.setFont(font_red);
			
			DataFormat fmt = workbook.createDataFormat(); 
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat( fmt.getFormat("@")); 
			
			HSSFCellStyle my_styled = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			my_styled.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styled.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styled.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styled.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styled.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_styled.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy")); 



			
		
			
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Cash Flow Ledger");
			
			// set main header
			setExcelMainHeader(excelSheet, my_style);
			
			// set header
			setExcelHeader(excelSheet, my_style);
			
			// set Data
			setExcelRows(excelSheet, searchbean, Bean,
					my_style1, my_style2, my_style3, my_style_green,
					my_style_red, my_style_green_right_align,
					my_style_red_right_align,my_stylet1,my_stylet2,my_styled);
			
			for (int i = 0; i < 43; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
			// export excell
			String sFileUrl = writeExcel(workbook, exportFilesPath);
			
			Bean.setFilePath(sFileUrl);
		}
		
		
		
		return Bean;
	}
	
		private void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {	
				
				Row row = excelSheet.createRow((short) 0);
				excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 4));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue("                                     CASH FLOW LEDGER");
				cell.setCellStyle(my_style);
				
			}
		
		private void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
			try {

				Row row = excelSheet.createRow((short) 2);
				row.setHeight((short) 350);

				for (int i = 0; i < 20; i++) {
					excelSheet.autoSizeColumn(i);
				}

				List<String> header = Arrays.asList("LEDGER DATE", "SUPPLIER NAME", "EXPENSE TYPE","MODE OF PAYMENT","AMOUNT USD");
				for (int i = 0; i < header.size(); i++) {
					Cell cell = row.createCell(i);
					cell.setCellStyle(my_style1);
					cell.setCellValue(header.get(i));
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		private String writeExcel(HSSFWorkbook myWorkBook, String path) {


	        Date currentDate = new Date();
			String sOutFile = path + "/" + "cashflowledgerReport" + currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds() + ".xls";
			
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


		private void setExcelRows(HSSFSheet excelSheet, List<CashflowBean> beanList,CashflowBean bean, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, HSSFCellStyle my_style_green, HSSFCellStyle my_style_red, HSSFCellStyle my_style_green_right_align, HSSFCellStyle my_style_red_right_align,HSSFCellStyle my_stylet1,HSSFCellStyle my_stylet2,HSSFCellStyle my_styled) {

			int record = 3, sno = 1;
			String Formcode = "F3582";
			String Exporttype=".xls";
			String ExportName="cashflowledgerReport";
			
			try {
				double total= 0.0;
				
				for (int i = 0; i < beanList.size(); i++) {
					Row row = excelSheet.createRow((short) record);					
					List<String> header = Arrays.asList("LEDGER DATE", "SUPPLIER NAME", "EXPENSE TYPE","MODE OF PAYMENT","AMOUNT USD");
					for (int j = 0; j < header.size(); j++) {

						Cell cell;

					
						if (header.get(j).equals("LEDGER DATE")) {
							
							cell = row.createCell(j);
							cell.setCellStyle(my_styled);
						    SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy"); 
						    Date date1=formatter1.parse(beanList.get(i).getLegderDate()); 
							cell.setCellValue(date1);
						}
						if (header.get(j).equals("SUPPLIER NAME")) {

							cell = row.createCell(j);
							cell.setCellStyle(my_style2);
							cell.setCellValue(beanList.get(i).getVendorName());

						}
						if (header.get(j).equals("EXPENSE TYPE")) {

							cell = row.createCell(j);
							cell.setCellStyle(my_style2);
							cell.setCellValue(beanList.get(i).getExpenseCode());

						}
						
						if (header.get(j).equals("MODE OF PAYMENT")) {
							
							if(beanList.get(i).getPaymode().equalsIgnoreCase("0")){
								cell = row.createCell(j);
								cell.setCellStyle(my_style2);
								cell.setCellValue("BANK");
								
							}else if(beanList.get(i).getPaymode().equalsIgnoreCase("1")){
								cell = row.createCell(j);
								cell.setCellStyle(my_style2);
								cell.setCellValue("CASH");
								
							}else if(beanList.get(i).getPaymode().equalsIgnoreCase("2")){
								
								cell = row.createCell(j);
								cell.setCellStyle(my_style2);
								cell.setCellValue("CHEQUE");
								
							}

							

						}
						
						if (header.get(j).equals("AMOUNT USD")) {

							cell = row.createCell(j);
							cell.setCellStyle(my_stylet2);
							cell.setCellValue(beanList.get(i).getAmountUsd());
							
							total = total + beanList.get(i).getAmountUsd();

						}
						
					}
					record = record + 1;
				}
				System.out.println(total);
				
				int totalCount = record;
				
				Row row = excelSheet.createRow((short) totalCount);
				
					Cell cell1 = row.createCell(0);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue("");
				
					Cell cell = row.createCell(1);
					cell.setCellStyle(my_stylet1);
					cell.setCellValue("TOTAL");
					
					Cell cell2 = row.createCell(2);
					cell2.setCellStyle(my_style2);
					cell2.setCellValue("");
					
					Cell cell3 = row.createCell(3);
					cell3.setCellStyle(my_style2);
					cell3.setCellValue("");
					
					Cell cell4 = row.createCell(4);
					cell4.setCellStyle(my_stylet1);
					cell4.setCellValue(total);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}



		@Override
		public CashflowResultBean selectivity1() throws Exception {
			
			return CashflowDAO.selectivity1();
		}
		
		
		
		@Override
		public CashflowResultBean paymentList() throws Exception {
			
			return CashflowDAO.paymentList();
		}



		
		
		@Override
		public List<CashflowBean> getPaymentDtls(String supplierCode) throws CustomException {
			// TODO Auto-generated method stub
			return CashflowDAO.getPaymentDtls(supplierCode);
		}
		
		@Override
		public List<CashflowBean> getPaymentDtlsSupplier(String supplierCode,String voucherNo) throws CustomException {
			// TODO Auto-generated method stub
			return CashflowDAO.getPaymentDtlsSupplier(supplierCode,voucherNo);
		}

}
