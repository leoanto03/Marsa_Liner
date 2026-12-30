package com.feedertech.commercial.captainmessage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Random;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class CaptainMessageServiceImpl implements CaptainMessageService {

	@Autowired
	CaptainMessageDAO captainMessageDAO;

	@Override
	public List<CaptainMessageBean> getCaptainMessageList(CaptainMessageBean captainMessageBean) throws CustomException {
		return captainMessageDAO.getCaptainMessageList(captainMessageBean);
	}

	@Override
	public void exportExcel(CaptainMessageBean captainMessageBean, String filePath) throws IOException, Exception {
		List<CaptainMessageBean> captainMessageBeanList = captainMessageDAO.getCaptainMessageList(captainMessageBean);
		GenerateCaptainMsgExportALL(captainMessageBeanList, filePath);
	}

	public void GenerateCaptainMsgExportALL(List<CaptainMessageBean> captainMessageBeanList, String filePath) throws Exception, IOException {
		String number = " ";

		HSSFWorkbook wb = new HSSFWorkbook();
		// Workbook wb = new XSSFWorkbook();
		Sheet sheet1 = wb.createSheet("CAPTAIN_MESSAGE_ALL");
		sheet1.setZoom(4, 5);
		CellStyle style = wb.createCellStyle();
		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Bell MT");
		style.setFont(font);
		style.setAlignment(CellStyle.ALIGN_CENTER);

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
		int rowNumber = 0;
		// heading row
		Row row1 = sheet1.createRow((short) rowNumber);
		org.apache.poi.ss.usermodel.Cell cell;
		setHeading(wb, style);
		cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Message ID");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("SCH_DATETIME");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("FROM_MAILID");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("TO_MAILID");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("MSG_CONTENT");
		sheet1.setColumnWidth((short) 0, (short) ((50 * 8) / ((double) 1 / 20)));

		for (int i = 0; i < captainMessageBeanList.size(); i++) {
			CaptainMessageBean captainMessageObj = captainMessageBeanList.get(i);
			rowNumber += 1;
			Row row = sheet1.createRow((short) rowNumber);
			cell = row.createCell((short) 0);
			cell.setCellValue(captainMessageObj.getMsgId());
			cell = row.createCell((short) 1);
			cell.setCellValue(captainMessageObj.getSchDateTime());
			cell = row.createCell((short) 2);
			cell.setCellValue(captainMessageObj.getFromMailId());
			cell = row.createCell((short) 3);
			cell.setCellValue(captainMessageObj.getToMailId());
			cell = row.createCell((short) 4);
			cell.setCellValue(captainMessageObj.getMsgContent());

		}
		for (int i = 0; i < 10; i++) {
			sheet1.autoSizeColumn(i);
		}
		Random r = new Random();
		number = String.valueOf(r.nextInt()).substring(1, 3);
		writeExcel(wb, filePath);
		// FileOutputStream fileOut = new FileOutputStream(path + "PNL\\" +
		// "Captain_Message_ALL" + number + ".xlsx");

	}

	private void setHeading(HSSFWorkbook wb, CellStyle cellStyle) {
		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Bell MT");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private void writeExcel(HSSFWorkbook wb, String filePath) {
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(filePath);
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

	private double convertToDouble(String strVal) {
		if (strVal != null && !strVal.trim().isEmpty()) {
			DecimalFormat df = new DecimalFormat("##.##");
			System.out.println("decimal=" + df.format(Double.parseDouble(strVal)));
			return Double.parseDouble(df.format(Double.parseDouble(strVal)));
		} else {
			return 0;
		}

	}

}
