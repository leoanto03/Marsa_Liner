package com.feedertech.master.quarterlyReport;

import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuarterlyReportServiceImpl implements QuarterlyReportService {

	@Autowired
	QuarterlyReportDao quarterlyReportDao;

	@Override
	public List<QuarterlyReportBean> getList(QuarterlyReportBean bean) {
		return quarterlyReportDao.getList(bean);
	}

	@Override
	public QuarterlyReportBean insert(QuarterlyReportBean bean) {
		return quarterlyReportDao.insert(bean);
	}

	@Override
	public QuarterlyReportBean getEdit(String qrId) {
		return quarterlyReportDao.getEdit(qrId);
	}

	@Override
	public QuarterlyReportBean update(QuarterlyReportBean bean) {
		return quarterlyReportDao.update(bean);
	}

	@Override
	public boolean delete(String qrId) {
		return quarterlyReportDao.delete(qrId);
	}

	@Override
	public boolean exportExcel(String sFilePath, QuarterlyReportBean bean) throws Exception {
		List<QuarterlyReportBean> list = quarterlyReportDao.getList(bean);
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			headerStyle.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			headerStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			Font hf = workbook.createFont();
			hf.setBoldweight(Font.BOLDWEIGHT_BOLD);
			hf.setColor(HSSFColor.WHITE.index);
			headerStyle.setFont(hf);

			XSSFCellStyle cellStyle = workbook.createCellStyle();
			cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);

			XSSFSheet sheet = workbook.createSheet("Quarterly Reports");
			String[] headers = { "Sl.No", "Date", "SR No", "Quarter", "Open", "Close", "Status" };
			Row headerRow = sheet.createRow(0);
			for (int i = 0; i < headers.length; i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
				cell.setCellStyle(headerStyle);
			}

			int record = 1, slno = 1;
			for (QuarterlyReportBean q : list) {
				Row row = sheet.createRow(record++);
				int col = 0;
				row.createCell(col++).setCellValue(slno++);
				row.createCell(col++).setCellValue(nz(q.getReportDate()));
				row.createCell(col++).setCellValue(nz(q.getSrNumber()));
				row.createCell(col++).setCellValue(nz(q.getQuarterCode()));
				row.createCell(col++).setCellValue(nz(q.getOpenDate()));
				row.createCell(col++).setCellValue(nz(q.getCloseDate()));
				row.createCell(col++).setCellValue(nz(q.getListstatus()));
				for (int j = 0; j < headers.length; j++) {
					if (row.getCell(j) != null) {
						row.getCell(j).setCellStyle(cellStyle);
					}
				}
			}
			for (int i = 0; i < headers.length; i++) {
				sheet.autoSizeColumn(i);
			}

			String outFile = sFilePath + "/QuarterlyReport.xlsx";
			try (FileOutputStream fileOut = new FileOutputStream(outFile)) {
				workbook.write(fileOut);
			}
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	private String nz(String val) {
		return val != null ? val : "";
	}
}
