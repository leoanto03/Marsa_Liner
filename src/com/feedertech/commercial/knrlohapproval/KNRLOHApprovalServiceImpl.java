package com.feedertech.commercial.knrlohapproval;


import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class KNRLOHApprovalServiceImpl implements KNRLOHApprovalService {
	@Autowired
	KNRLOHApprovalDAO awrApprovalDAO;
	
	@Override
	public KNRLOHApprovalResultBean getAWRPApprovalList(String selYear) {
		return awrApprovalDAO.getAWRPApprovalList(selYear);
	}

	@Override
	public KNRLOHApprovalResultBean getAWRPVslApprovalList(String selYear, String vslName, String voyage) {
		return awrApprovalDAO.getAWRPVslApprovalList(selYear, vslName, voyage);
	}
	
	@Override
	public KNRLOHApprovalResultBean getAWRPVoyApprovalList(String selYear, String vslName) {
		return awrApprovalDAO.getAWRPVoyApprovalList(selYear, vslName);
	}
	
	@Override
	public KNRLOHApprovalResultBean getAWRPDtlList(String selYear, String vslName,String voyage, String port) {
		return awrApprovalDAO.getAWRPDtlList(selYear, vslName,voyage,port);
	}

	@Override
	public KNRLOHApprovalResultBean saveAWRPDetail(KNRLOHApprovalBean awrApprovalBean) {
		return awrApprovalDAO.saveAWRPDetail(awrApprovalBean);
	}
	
	@Override
	public KNRLOHApprovalResultBean updateAWRPDetail(KNRLOHApprovalBean awrApprovalBean) {
		return awrApprovalDAO.updateAWRPDetail(awrApprovalBean);
	}
	
	@Override
	public KNRLOHApprovalResultBean approveAWRPDetail(KNRLOHApprovalBean awrApprovalBean) {
		return awrApprovalDAO.approveAWRPDetail(awrApprovalBean);
	}
	
	@Override
	public KNRLOHApprovalResultBean exportAWRP(KNRLOHApprovalBean awrApprovalBean) {
		KNRLOHApprovalResultBean rbean =new KNRLOHApprovalResultBean();
		try {
			
			
			 
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Sheet1");
			sheet1.setZoom(4, 5);

			CellStyle style1 = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();
			
			XSSFCellStyle my_style = (XSSFCellStyle) wb.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontms = wb.createFont();
			fontms.setFontHeight((short) 200);
			fontms.setFontName("Arial");
			fontms.setColor(HSSFColor.BLACK.index);
			fontms.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontms.setFontHeightInPoints((short) 12);
			my_style.setFont(fontms);
			
			XSSFColor myColor = new XSSFColor(java.awt.Color.gray);
			XSSFCellStyle my_style2 = (XSSFCellStyle) wb.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setBottomBorderColor(myColor);
			my_style2.setTopBorderColor(myColor);
			my_style2.setRightBorderColor(myColor);
			my_style2.setLeftBorderColor(myColor);			
			my_style2.setAlignment(my_style.ALIGN_CENTER);
			my_style2.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
			my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontp = wb.createFont();
			fontp.setFontHeight((short) 200);
			fontp.setFontName("Arial");
			fontp.setColor(HSSFColor.BLACK.index);
			/*fontp.setBoldweight(Font.BOLDWEIGHT_BOLD);*/
			fontp.setFontHeightInPoints((short) 10);
			my_style2.setFont(fontp);			
			
			XSSFCellStyle my_style3 = (XSSFCellStyle) wb.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setBottomBorderColor(myColor);
			my_style3.setTopBorderColor(myColor);
			my_style3.setRightBorderColor(myColor);
			my_style3.setLeftBorderColor(myColor);
			my_style3.setAlignment(my_style.ALIGN_CENTER);
			my_style3.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style3.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontp2 = wb.createFont();
			fontp2.setFontHeight((short) 200);
			fontp2.setFontName("Arial");
			fontp2.setColor(HSSFColor.BLACK.index);
			/*fontp.setBoldweight(Font.BOLDWEIGHT_BOLD);*/
			fontp2.setFontHeightInPoints((short) 10);
			my_style3.setFont(fontp2);
			
			
			XSSFCellStyle my_style4 = (XSSFCellStyle) wb.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setBottomBorderColor(myColor);
			my_style4.setTopBorderColor(myColor);
			my_style4.setRightBorderColor(myColor);
			my_style4.setLeftBorderColor(myColor);
			my_style4.setAlignment(my_style.ALIGN_CENTER);
			my_style4.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontp3 = wb.createFont();
			fontp3.setFontHeight((short) 200);
			fontp3.setFontName("Arial");
			fontp3.setColor(HSSFColor.BLACK.index);
			/*fontp.setBoldweight(Font.BOLDWEIGHT_BOLD);*/
			fontp3.setFontHeightInPoints((short) 10);
			my_style4.setFont(fontp3);

			font.setFontHeight((short) 200);
			font.setFontName("Arial Black");
			style1.setFont(font);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell1;

			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();
			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			getheadings(sheet1, wb);
			
			Row row1 = sheet1.createRow((short) 0);
			CellStyle style = wb.createCellStyle();
			setHeading(wb, style);
			org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
			sheet1.setColumnWidth(0, 3000);
			cell.setCellStyle(my_style);
			cell.setCellValue("NO");

			cell = row1.createCell((short) 1);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(1, 5000);
			cell.setCellValue("PARTICULARS");

			cell = row1.createCell((short) 2);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(2, 5000);
			cell.setCellValue("PERIOD");
			//sheet1.setColumnWidth((short) 3, (short) ((20 * 8) / ((double) 1 / 20)));
			cell = row1.createCell((short) 3);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(3, 10000);
			cell.setCellValue("CALCULATION/AMOUNT");
			cell = row1.createCell((short) 4);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(4, 10000);
			cell.setCellValue("UNDER-WRITER");

			cell = row1.createCell((short) 5);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(5, 10000);
			cell.setCellValue("OTHER REMARKS");

			cell = row1.createCell((short) 6);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(6, 5000);
			cell.setCellValue("PORT");

			cell = row1.createCell((short) 7);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(7, 5000);
			sheet1.addMergedRegion(new CellRangeAddress(0,0,7,8));
			cell.setCellValue("PERIOD");
			//sheet1.setColumnWidth((short) 8, (short) ((30 * 8) / ((double) 1 / 20)));
			cell = row1.createCell((short) 9);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(8, 5000);
			cell.setCellValue("VOYAGE NO");

			cell = row1.createCell((short) 10);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(9, 5000);
			cell.setCellValue("ROTATION NO");

			cell = row1.createCell((short) 11);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(10, 5000);
			cell.setCellValue("AMOUNT");
			sheet1.setColumnWidth((short) 11, (short) ((20 * 8) / ((double) 1 / 20)));
			cell = row1.createCell((short) 12);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(11, 5000);
			cell.setCellValue("TOTAL AMOUNT (As MARSALINER calculation)");

			cell = row1.createCell((short) 13);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(12, 5000);
			cell.setCellValue("INVOICE AMOUNT (As per Insurer)");

			cell = row1.createCell((short) 14);
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(13, 5000);
			cell.setCellValue("INVOICE NO");

			cell = row1.createCell((short) 15);
			//sheet1.setColumnWidth((short) 14, (short) ((30 * 8) / ((double) 1 / 20)));
			cell.setCellStyle(my_style);
			sheet1.setColumnWidth(14, 5000);
			cell.setCellValue("REMARKS");
			List<Map<String, Object>> bean=awrApprovalDAO.exportAWRP(awrApprovalBean);
			int rowcount=2;
			for (Map row : bean) {
				row1 = sheet1.createRow((short) rowcount++);
				
				setHeading(wb, style);
				 cell = row1.createCell((short) 0);
				cell.setCellStyle(my_style3);
				cell.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row.get("broker_name"))));

				cell = row1.createCell((short) 1);
				cell.setCellStyle(my_style3);
				cell.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row.get("port"))));

				cell = row1.createCell((short) 2);
				cell.setCellStyle(my_style3);
				cell.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row.get("period"))));
				sheet1.setColumnWidth((short) 3, (short) ((20 * 8) / ((double) 1 / 20)));
				cell = row1.createCell((short) 3);
				cell.setCellStyle(my_style3);
				cell.setCellValue(CommonUtil.checkEmptyString(String.valueOf(row.get("premium"))));//REMARKS_WITH_CALC
				cell = row1.createCell((short) 4);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");

				cell = row1.createCell((short) 5);
				cell.setCellStyle(my_style3);
				cell.setCellValue("");

				
				List<Map<String, Object>> rows = awrApprovalDAO.exportAWRPDtl(row);
				for (Map dtl : rows) {
					//port,quarter,voyage_id,actual_amount,cal_premium_amount,invoice_no,remarks
					
					
					List<Map<String, Object>> portSeq = awrApprovalDAO.exportAWRPGetPort(dtl);
					for (Map port : portSeq) {
						cell = row1.createCell((short) 6);
						cell.setCellStyle(my_style3);
						cell.setCellValue(String.valueOf(port.get("pol")));
		
						cell = row1.createCell((short) 7);
						style.setFillBackgroundColor((short) 200);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(port.get("stdate")));
						sheet1.setColumnWidth((short) 8, (short) ((30 * 8) / ((double) 1 / 20)));
						cell = row1.createCell((short) 8);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(port.get("endate")));
						
						row1 = sheet1.createRow((short) rowcount++);
					}
					
					
					row1=sheet1.getRow(rowcount-4);
					cell = row1.createCell((short) 9);
					cell.setCellStyle(my_style3);
					cell.setCellValue(String.valueOf(dtl.get("voyage_id")));
	
					cell = row1.createCell((short) 11);
					cell.setCellStyle(my_style4);
					cell.setCellValue(String.valueOf(dtl.get("actual_amount")));
					sheet1.setColumnWidth((short) 11, (short) ((20 * 8) / ((double) 1 / 20)));
					cell = row1.createCell((short) 12);
					cell.setCellStyle(my_style4);
					cell.setCellValue(String.valueOf(dtl.get("actual_amount")));
	
					cell = row1.createCell((short) 13);
					cell.setCellStyle(my_style4);
					cell.setCellValue(String.valueOf(dtl.get("cal_premium_amount")));
	
					cell = row1.createCell((short) 14);
					cell.setCellStyle(my_style3);
					cell.setCellValue(String.valueOf(dtl.get("invoice_no")));
	
					cell = row1.createCell((short) 15);
					sheet1.setColumnWidth((short) 14, (short) ((30 * 8) / ((double) 1 / 20)));
					cell.setCellStyle(my_style3);
					cell.setCellValue(String.valueOf(dtl.get("remarks")));
					row1 = sheet1.createRow((short) rowcount++);
				}
				rowcount++;
			}
		  
            String path=ConfigurationProps.exportFilesPath;
            //path="/home/paragon-anandan/Downloads/Anandh/Folder";
			FileOutputStream fileOut = new FileOutputStream(path + "/" + awrApprovalBean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();
			rbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			rbean.setSuccess(false);
		}
			
		return rbean;
	}
		
		private void getheadings(Sheet sheet1, Workbook wb) {




		}
		
		private void setHeading(Workbook wb, CellStyle style) {
			// TODO Auto-generated method stub

		}

}
