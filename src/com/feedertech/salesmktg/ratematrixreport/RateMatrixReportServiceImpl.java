package com.feedertech.salesmktg.ratematrixreport;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Service
public class RateMatrixReportServiceImpl implements RateMatrixReportService {
	@Autowired
	RateMatrixReportDAO objRateMatrixReportDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<RateMatrixReportBean> search(RateMatrixReportBean bean) {
		return objRateMatrixReportDAO.search(bean);
	}

	@Override
	public List<RateMatrixReportBean> rateCompareList(RateMatrixReportBean bean) {
		return objRateMatrixReportDAO.rateCompareList(bean);
	}

	@Override
	public String createExceltomail(List<RateMatrixReportBean> rateList, String path) throws Exception {
		String Formcode = "F3436";
		String Exporttype=".xlsx";
		String ExportName="Raterpt";
		
		try {
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Rate Report");
			sheet1.setZoom(4, 5);
			Row header = sheet1.createRow((short) 0);
			CellStyle style = wb.createCellStyle();
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			Cell cell = header.createCell((short) 0);
			cell.setCellStyle(style);
			cell.setCellValue("Valid Rate (Quot's) Report");

			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 7));

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			// iSheet.setMargin(Sheet.LeftMargin, 0);
			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 75);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);
			getheadings(sheet1, wb);
			Row Row = null;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location=userDetails.getCompanyCode();
			int p1 = 2;
			Iterator itu = rateList.iterator();
			
			while (itu.hasNext()) {
				int count=0;
				RateMatrixReportBean ratematrix = (RateMatrixReportBean) itu.next();
				Row = sheet1.createRow((short) p1);

				cell = Row.createCell((short) count++);

				cell.setCellValue(ratematrix.getCOMPANY_NAME());

				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getPAYER());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getPol());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getPod());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOFM20());
				if(!location.equalsIgnoreCase("C0001")){
					cell = Row.createCell((short)  count++);
					cell.setCellValue(ratematrix.getThcM20());					 
				}
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOFM40());
				if(!location.equalsIgnoreCase("C0001")){
					cell = Row.createCell((short)  count++);
					cell.setCellValue(ratematrix.getThcM40());
				}
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOFD20());
				if(!location.equalsIgnoreCase("C0001")){
					cell = Row.createCell((short)  count++);
					cell.setCellValue(ratematrix.getThcD20());
				}
				
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOFD40());
				if(!location.equalsIgnoreCase("C0001")){
					cell = Row.createCell((short)  count++);
					cell.setCellValue(ratematrix.getThcD40());
				}
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOFR20());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOFR40());

				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getIMCOD20());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getIMCOD40());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getCBRD20());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getCBRD40());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOOGLDN20());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getOOGLDN40());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getEWRILDN20());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getEWRILDN40());

				System.out.println(ratematrix.getQUOTATION_NO() + "quotno");
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getQUOTATION_NO());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getCUSTOMERTYPE());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getCREDIT_CATEGORY());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getCategory());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getVALID_FROM());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getVALID_TILL());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getRemarks());
				cell = Row.createCell((short)  count++);
				cell.setCellValue(ratematrix.getTermsofshipment());

				p1++;
			}

			// path = "/root/MARSA1/MARSA1/MARSALINER/tempfile/";
			File fc = new File(path);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}
			path = path + "/Raterpt.xlsx";
			System.out.println(path);
			// String fname=path + "Raterpt.xls";
			FileOutputStream fileOut = new FileOutputStream(path);
			// BufferedOutputStream buffout = new BufferedOutputStream(new
			// FileOutputStream(path + "Raterpt.xls"));
			wb.write(fileOut);
			fileOut.close();

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		// return fname;
		return path;
	}

	private void setHeading(Workbook wb, CellStyle cellStyle) {
		Font font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);

	}

	private void getheadings(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location=userDetails.getCompanyCode();
		
		int count=0;
		int count1=0;
		Cell cell = row1.createCell((short) count++);

		sheet1.setColumnWidth((short) count1++, (short) ((80 * 8) / ((double) 1 / 20)));
		// cell = row1.createCell((short) 0);

		cell.setCellStyle(style);
		cell.setCellValue("CUSTOMER");
		// sheet1.addMergedRegion(new Region(1, (short) 1, 1, (short) 5));
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((80 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("PAYER");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("POL");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("POD");

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OFM20");
		
		if(!location.equals("C0001")){
			cell = row1.createCell((short) count++);
			sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
			cell.setCellStyle(style);
			cell.setCellValue("THCM20");
		}

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OFM40");
		
		if(!location.equals("C0001")){
			cell = row1.createCell((short) count++);
			sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
			cell.setCellStyle(style);
			cell.setCellValue("THCM40");
		}

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OFD20");


		if(!location.equals("C0001")){
			cell = row1.createCell((short) count++);
			sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
			cell.setCellStyle(style);
			cell.setCellValue("THCD20");
		}
		
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OFD40");
		
		if(!location.equals("C0001")){
			cell = row1.createCell((short) count++);
			sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
			cell.setCellStyle(style);
			cell.setCellValue("THCD40");
		}

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OFR20");

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OFR40");

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("IMCOD20");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("IMCOD40");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("CBRD20");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("CBRD40");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OOGD20");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("OOGD40");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("EWRID20");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("EWRID40");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);

		cell.setCellValue("QUOT#");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("CUSTOMER TYPE");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);

		cell.setCellValue("CREDIT CATEGORY");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("CATEGORY");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("VALID FROM");
		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("VALID TILL");

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("REMARKS");

		cell = row1.createCell((short) count++);
		sheet1.setColumnWidth((short) count1++, (short) ((20 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("SHIPMENT");
		

	}

	@Override
	public boolean sendMail(List<RateMatrixReportBean> list, String path) {
		boolean result = false;
		try {
			Email email = new Email();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String toAdd = "support@paragondynamics.in"; 
			String[] to = new String[1];
			to[0] = toAdd;
			path = createExceltomail(list, path);

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setBodyText("Please find attached the Valid Rate(Quot's) Matrix Report .");
			email.setSubject("Rate Matrix Report ");

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, path);
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

}
