package com.feedertech.operations.opsreports.offhire;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFClientAnchor;
import org.apache.poi.hssf.usermodel.HSSFComment;
import org.apache.poi.hssf.usermodel.HSSFCreationHelper;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPatriarch;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.HisFileUploadUtillity;

@Service
public class OffHireServiceImpl implements OffHireService {

	@Autowired
	private OffHireDao objOffHireDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;

	@Value("${files.tempfiles.absolutePath}")
	private String getFilePropertyUrl;

	@Value("${files.tempfiles.serverPath}")
	private String getFileServerPath;

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		return objOffHireDao.getVesselList();
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception {
		return objOffHireDao.getVoyageList(vesselCode);
	}

	@Override
	public List<SelectivityBean> getStreamFromPort(String voyageCode) throws Exception {
		// TODO Auto-generated method stub
		return objOffHireDao.getStreamFromPort(voyageCode);
	}

	@Override
	public List<SelectivityBean> getStreamToPort(String voyageCode) throws Exception {
		return objOffHireDao.getStreamToPort(voyageCode);
	}

	@Override
	public OffHireBean editOffHire(String offHireId) throws Exception {
		return objOffHireDao.editOffHire(offHireId);
	}

	@Override
	public boolean deleteOffHire(String hireId) throws Exception {
		// TODO Auto-generated method stub
		return objOffHireDao.deleteOffHire(hireId);
	}

	@Override
	public OffHireResultBean saveOffHire(OffHireBean offHireBean) throws Exception {
		return objOffHireDao.saveOffHire(offHireBean);
	}

	@Override
	public boolean updateOffHire(OffHireBean offHireBean) throws Exception {
		return objOffHireDao.updateOffHire(offHireBean);
	}

	@Override
	public List<OffHireBean> offHireList() throws Exception {
		return objOffHireDao.offHireList();
	}

	@Override
	public List<SelectivityBean> getPortOfCall() throws Exception {
		return objOffHireDao.getPortOfCall();
	}

	@Override
	public OffHireBean viewDetailOffHireBean(String offHireId) throws Exception {
		// TODO Auto-generated method stub
		return objOffHireDao.viewOffHire(offHireId);
	}

	//upload
	
		@Override
		public OffHireResultBean uploadFile(MultipartFile file, String fileName) {

			OffHireResultBean obj = new OffHireResultBean();
			System.out.println("file++++++++++++++++++++++++++++" + file);
			String filePath = "";

			try {
			if ((!file.isEmpty() && !(file == null)))
			{
				System.out.println("fileName++++++++++++++++++++++++++++" + fileName);
				filePath = HisFileUploadUtillity.uploadFileHandlerWithOutRandom(file, getFilePropertyUrl, getFileServerPath, fileName);
						System.out.println("filePath++++++++++++++++++++++++++++" + filePath);;
				obj.setImgPath(filePath);
				Object[] params = new Object[]{ filePath,fileName};
				 jdbcTemplate.update(OffHireQueryUtil.UPDATE_FILE_NAME, params);
				// obj.setDocFileName(filePath);

			}
			}
			catch (NullPointerException e) {

				
			
			}

			return obj;
	}


		//upload offhire files		
			@Override
			public OffHireResultBean uploadOffhireFile(MultipartFile file, String fileName, String offHireID) {
				OffHireResultBean obj = new OffHireResultBean();
				System.out.println("file++++++++++++++++++++++++++++" + file);
				String filePath = "";
				try {
					if ((!file.isEmpty() && !(file == null))) {
						System.out.println("fileName++++++++++++++++++++++++++++" + fileName);
						filePath = HisFileUploadUtillity.uploadFileHandlerWithOutRandom(file, getFilePropertyUrl, getFileServerPath, fileName);
						System.out.println("filePath++++++++++++++++++++++++++++" + filePath);;
						obj.setImgPath(filePath);
						Object[] params = new Object[]{ filePath,offHireID};
						jdbcTemplate.update(OffHireQueryUtil.UPDATE_OFFHIRE_FILE_NAME, params);
						// obj.setDocFileName(filePath);
					}
				} catch (NullPointerException e) {
					e.printStackTrace();
				}
				return obj;
			}
			


			@Override
			public void insertFiles(String offHireNumber, String filename, String path) {
				objOffHireDao.insertFiles(offHireNumber,filename,path);
				
			}

			@Override
			public OffHireResultBean getOffhireList() throws CustomException {
				return objOffHireDao.getOffhireList();
			}

	@Override
	public String exportOffhireExcel(List<OffHireBean> ob, String path) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F0097";
		String Exporttype=".xls";
		String ExportName="OffhireExportedList";

		try {
			HSSFWorkbook wb = new HSSFWorkbook();
			HSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			HSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setAlignment(subHeaderStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.ROYAL_BLUE.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);

			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			HSSFSheet excelsheet = wb.createSheet("OFFHIRE");
			setExcelHeaderRow(excelsheet, subHeaderStyle);
			setExcelRow(excelsheet, wb, ob, subHeaderStyle);

			for (int i = 0; i < 16; i++) {
				excelsheet.autoSizeColumn(i);
			}

			writeExcelSheet(wb, path);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}

	private void writeExcelSheet(HSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/OffhireExportedList.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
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

	private void setExcelRow(HSSFSheet excelsheet, HSSFWorkbook wb, List<OffHireBean> ob, HSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		try {

			HSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 50);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle dateCellStyle1 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 50);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);

			dateCellStyle1.setFont(font3);
			// my_style2.setWrapText(true);
			dateCellStyle1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle dateCellStyle11 = wb.createCellStyle();
			Font font31 = wb.createFont();
			font31.setFontHeight((short) 50);
			font31.setFontName("Arial");
			font31.setColor(HSSFColor.BLACK.index);
			font31.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font31.setFontHeightInPoints((short) 10);

			dateCellStyle11.setFont(font31);
			// my_style2.setWrapText(true);
			dateCellStyle11.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			dateCellStyle11.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			dateCellStyle11.setBorderRight(HSSFCellStyle.BORDER_THIN);
			dateCellStyle11.setBorderTop(HSSFCellStyle.BORDER_THIN);
			dateCellStyle11.setAlignment(HSSFCellStyle.ALIGN_CENTER);

			int rowNumberCount = 1;
			for (OffHireBean values : ob) {

				OffHireBean offHireBean = objOffHireDao.viewOffHire(values.getOffHireId());

				String headComment = "******************************************";
				String separateComment = "---------------------------------------------------------------";
				Double TotalBunkerConsumFoHS = 0.0, TotalBunkerConsumGoHS = 0.0, TotalBunkerConsumFoLS = 0.0, TotalBunkerConsumGoLS = 0.0;
				Double BunkerConsumFoHS = 0.0, BunkerConsumGoHS = 0.0, BunkerConsumFoLS = 0.0, BunkerConsumGoLS = 0.0;

				StringBuilder result = new StringBuilder();
				StringBuilder result1 = new StringBuilder();

				int count = 0;
				Row row0 = excelsheet.createRow(rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSlno());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageId());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSectorName());

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle11);
				cell.setCellValue(values.getVesselreturned());

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle11);
				cell.setCellValue(values.getVoyagereturned());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getOffHireFrom());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getOffHireTo());

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getCharter_hire_amount());

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getFullcharter_hire_amt());

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getBunkerConAmtForate());

				if (values.getBunkerConAmtForate() > 0) {

					StringBuilder result2 = new StringBuilder();
					StringBuilder result3 = new StringBuilder();
					StringBuilder result4 = new StringBuilder();

					String comment = "", comment1 = "", comment2 = "", comment3 = "", comment4 = "", comment5 = "", slastComment = "", slastComment1 = "", slastComment2 = "";

					comment = headComment + "\n " + "| Bunkers (Upon offhire)" + "\n " + separateComment;
					comment1 = "\n " + result2.append(" Quantity: " + offHireBean.getBunkerOffHireFromFo()).append("  Rate: " + offHireBean.getBunkerOffHireFromFoRate()) + "\n ";
					comment2 = headComment + "\n " + "| Bunkers Recd (Upon offhire)" + "\n " + separateComment;
					comment3 = "\n " + result3.append(" Quantity: " + offHireBean.getBunkerRecordFromFo()).append("  Rate: " + offHireBean.getBunkerRecordFromFoRate()) + "\n ";
					comment4 = headComment + "\n " + "| Bunkers (Upon onhire)" + "\n " + separateComment;
					comment5 = "\n " + result4.append(" Quantity: " + offHireBean.getBunkerOnHireFromFo()).append("  Rate: " + offHireBean.getBunkerOnHireFromFoRate()) + "\n "
							+ separateComment;
					TotalBunkerConsumFoHS = (((offHireBean.getBunkerRecordFromFo() * 1) + (offHireBean.getBunkerOffHireFromFo() * 1)) - (offHireBean.getBunkerOnHireFromFo() * 1))
							* 1;
					slastComment = "\n " + "| Total Bunker Consumption: " + TotalBunkerConsumFoHS + "\n " + separateComment;
					slastComment1 = "\n " + "| Bunker Rate: " + offHireBean.getBunkerOnHireFromFoRate() + "\n " + separateComment;
					BunkerConsumFoHS = (((offHireBean.getBunkerRecordFromFo() * 1 + offHireBean.getBunkerOffHireFromFo() * 1) - (offHireBean.getBunkerOnHireFromFo() * 1)) * 1
							* (offHireBean.getBunkerOnHireFromFoRate() * 1) * 1);
					slastComment2 = "\n " + "| Bunker Consumption Amount: " + BunkerConsumFoHS + "\n " + separateComment;

					HSSFCreationHelper richTextFactory = wb.getCreationHelper();
					HSSFPatriarch drawing = excelsheet.createDrawingPatriarch();
					HSSFClientAnchor anchor = null;
					anchor = drawing.createAnchor(0, 0, 0, 0, 0, 10, 11, 25);
					HSSFComment comment01 = drawing.createCellComment(anchor);
					HSSFRichTextString rtf1 = richTextFactory
							.createRichTextString(comment + comment1 + comment2 + comment3 + comment4 + comment5 + slastComment + slastComment1 + slastComment2);
					comment01.setString(rtf1);
					HSSFFont commentFormatter = wb.createFont();
					commentFormatter.setFontHeightInPoints((short) 14);
					commentFormatter.setFontName("Sundar");
					commentFormatter.setColor(IndexedColors.DARK_BLUE.getIndex());
					rtf1.applyFont(commentFormatter);
					comment01.setString(rtf1);
					cell.setCellComment(comment01);

				}

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getBunkerConAmtDorate());

				if (values.getBunkerConAmtDorate() > 0) {

					StringBuilder result2 = new StringBuilder();
					StringBuilder result3 = new StringBuilder();
					StringBuilder result4 = new StringBuilder();

					String comment = "", comment1 = "", comment2 = "", comment3 = "", comment4 = "", comment5 = "", slastComment = "", slastComment1 = "", slastComment2 = "";

					comment = headComment + "\n " + "| Bunkers (Upon offhire)" + "\n " + separateComment;
					comment1 = "\n " + result2.append(" Quantity: " + offHireBean.getBunkerOffHireFromDo()).append("  Rate: " + offHireBean.getBunkerOffHireFromDoRate()) + "\n ";
					comment2 = headComment + "\n " + "| Bunkers Recd (Upon offhire)" + "\n " + separateComment;
					comment3 = "\n " + result3.append(" Quantity: " + offHireBean.getBunkerRecordFromDo()).append("  Rate: " + offHireBean.getBunkerRecordFromDoRate()) + "\n ";
					comment4 = headComment + "\n " + "| Bunkers (Upon onhire)" + "\n " + separateComment;
					comment5 = "\n " + result4.append(" Quantity: " + offHireBean.getBunkerOnHireFromDo()).append("  Rate: " + offHireBean.getBunkerOnHireFromDoRate()) + "\n "
							+ separateComment;
					TotalBunkerConsumGoHS = (((offHireBean.getBunkerRecordFromDo() * 1) + (offHireBean.getBunkerOffHireFromDo() * 1)) - (offHireBean.getBunkerOnHireFromDo() * 1))
							* 1;
					slastComment = "\n " + "| Total Bunker Consumption: " + TotalBunkerConsumGoHS + "\n " + separateComment;
					slastComment1 = "\n " + "| Bunker Rate: " + offHireBean.getBunkerOnHireFromDoRate() + "\n " + separateComment;
					BunkerConsumGoHS = (((offHireBean.getBunkerRecordFromDo() * 1 + offHireBean.getBunkerOffHireFromDo() * 1) - (offHireBean.getBunkerOnHireFromDo() * 1)) * 1
							* (offHireBean.getBunkerOnHireFromDoRate() * 1) * 1);
					slastComment2 = "\n " + "| Bunker Consumption Amount: " + BunkerConsumGoHS + "\n " + separateComment;

					HSSFCreationHelper richTextFactory = wb.getCreationHelper();
					HSSFPatriarch drawing = excelsheet.createDrawingPatriarch();
					HSSFClientAnchor anchor = null;
					anchor = drawing.createAnchor(0, 0, 0, 0, 0, 10, 11, 25);
					HSSFComment comment01 = drawing.createCellComment(anchor);
					HSSFRichTextString rtf1 = richTextFactory
							.createRichTextString(comment + comment1 + comment2 + comment3 + comment4 + comment5 + slastComment + slastComment1 + slastComment2);
					comment01.setString(rtf1);
					HSSFFont commentFormatter = wb.createFont();
					commentFormatter.setFontHeightInPoints((short) 14);
					commentFormatter.setFontName("Sundar");
					commentFormatter.setColor(IndexedColors.DARK_BLUE.getIndex());
					rtf1.applyFont(commentFormatter);
					comment01.setString(rtf1);
					cell.setCellComment(comment01);

				}

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getBunkerConAmtVLSFOrate());

				if (values.getBunkerConAmtVLSFOrate() > 0) {

					StringBuilder result2 = new StringBuilder();
					StringBuilder result3 = new StringBuilder();
					StringBuilder result4 = new StringBuilder();

					String comment = "", comment1 = "", comment2 = "", comment3 = "", comment4 = "", comment5 = "", slastComment = "", slastComment1 = "", slastComment2 = "";

					comment = headComment + "\n " + "| Bunkers (Upon offhire): " + "\n " + separateComment;
					comment1 = "\n " + result2.append(" Quantity: " + offHireBean.getBunkerOffHireFromVlsfo()).append("  Rate: " + offHireBean.getBunkerOffHireFromVlsfoRate())
							+ "\n ";
					comment2 = headComment + "\n " + "| Bunkers Recd (Upon offhire)" + "\n " + separateComment;
					comment3 = "\n " + result3.append(" Quantity: " + offHireBean.getBunkerRecordFromVlsfo()).append("  Rate: " + offHireBean.getBunkerRecordFromVlsfoRate())
							+ "\n ";
					comment4 = headComment + "\n " + "| Bunkers (Upon onhire)" + "\n " + separateComment;
					comment5 = "\n " + result4.append(" Quantity: " + offHireBean.getBunkerOnHireFromVlsfo()).append("  Rate: " + offHireBean.getBunkerOnHireFromVlsfoRate())
							+ "\n " + separateComment;
					TotalBunkerConsumFoLS = (((offHireBean.getBunkerRecordFromVlsfo() * 1) + (offHireBean.getBunkerOffHireFromVlsfo() * 1))
							- (offHireBean.getBunkerOnHireFromVlsfo() * 1)) * 1;
					slastComment = "\n " + "| Total Bunker Consumption: " + TotalBunkerConsumFoLS + "\n " + separateComment;
					slastComment1 = "\n " + "| Bunker Rate: " + offHireBean.getBunkerOnHireFromVlsfoRate() + "\n " + separateComment;
					BunkerConsumFoLS = (((offHireBean.getBunkerRecordFromVlsfo() * 1 + offHireBean.getBunkerOffHireFromVlsfo() * 1) - (offHireBean.getBunkerOnHireFromVlsfo() * 1))
							* 1 * (offHireBean.getBunkerOnHireFromVlsfoRate() * 1) * 1);
					slastComment2 = "\n " + "| Bunker Consumption Amount: " + BunkerConsumFoLS + "\n " + separateComment;

					HSSFCreationHelper richTextFactory = wb.getCreationHelper();
					HSSFPatriarch drawing = excelsheet.createDrawingPatriarch();
					HSSFClientAnchor anchor = null;
					anchor = drawing.createAnchor(0, 0, 0, 0, 0, 10, 11, 25);
					HSSFComment comment01 = drawing.createCellComment(anchor);
					HSSFRichTextString rtf1 = richTextFactory
							.createRichTextString(comment + comment1 + comment2 + comment3 + comment4 + comment5 + slastComment + slastComment1 + slastComment2);
					comment01.setString(rtf1);
					HSSFFont commentFormatter = wb.createFont();
					commentFormatter.setFontHeightInPoints((short) 14);
					commentFormatter.setFontName("Sundar");
					commentFormatter.setColor(IndexedColors.DARK_BLUE.getIndex());
					rtf1.applyFont(commentFormatter);
					comment01.setString(rtf1);
					cell.setCellComment(comment01);

				}

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getBunkerConAmtLSMGOrate());

				if (values.getBunkerConAmtLSMGOrate() > 0) {

					StringBuilder result2 = new StringBuilder();
					StringBuilder result3 = new StringBuilder();
					StringBuilder result4 = new StringBuilder();

					String comment = "", comment1 = "", comment2 = "", comment3 = "", comment4 = "", comment5 = "", slastComment = "", slastComment1 = "", slastComment2 = "";

					comment = headComment + "\n " + "| Bunkers (Upon offhire)" + "\n " + separateComment;
					comment1 = "\n " + result2.append(" Quantity: " + offHireBean.getBunkerOffHireFromLsmgo()).append("  Rate: " + offHireBean.getBunkerOffHireFromLsmgoRate())
							+ "\n ";
					comment2 = headComment + "\n " + "| Bunkers Recd (Upon offhire)" + "\n " + separateComment;
					comment3 = "\n " + result3.append(" Quantity: " + offHireBean.getBunkerRecordFromLsmgo()).append("  Rate: " + offHireBean.getBunkerRecordFromLsmgoRate())
							+ "\n " + separateComment;
					comment4 = headComment + "\n " + "| Bunkers (Upon onhire)" + "\n " + separateComment;
					comment5 = "\n " + result4.append(" Quantity: " + offHireBean.getBunkerOnHireFromLsmgo()).append("  Rate: " + offHireBean.getBunkerOnHireFromLsmgoRate())
							+ "\n " + separateComment;
					TotalBunkerConsumGoLS = (((offHireBean.getBunkerRecordFromLsmgo() * 1) + (offHireBean.getBunkerOffHireFromLsmgo() * 1))
							- (offHireBean.getBunkerOnHireFromLsmgo() * 1)) * 1;
					slastComment = "\n " + "| Total Bunker Consumption: " + TotalBunkerConsumGoLS + "\n " + separateComment;
					slastComment1 = "\n " + "| Bunker Rate: " + offHireBean.getBunkerOnHireFromLsmgoRate() + "\n " + separateComment;
					BunkerConsumGoLS = (((offHireBean.getBunkerRecordFromLsmgo() * 1 + offHireBean.getBunkerOffHireFromLsmgo() * 1) - (offHireBean.getBunkerOnHireFromLsmgo() * 1))
							* 1 * (offHireBean.getBunkerOnHireFromLsmgoRate() * 1) * 1);
					slastComment2 = "\n " + "| Bunker Consumption Amount: " + BunkerConsumGoLS + "\n " + separateComment;

					HSSFCreationHelper richTextFactory = wb.getCreationHelper();
					HSSFPatriarch drawing = excelsheet.createDrawingPatriarch();
					HSSFClientAnchor anchor = null;
					anchor = drawing.createAnchor(0, 0, 0, 0, 0, 10, 11, 25);
					HSSFComment comment01 = drawing.createCellComment(anchor);
					HSSFRichTextString rtf1 = richTextFactory
							.createRichTextString(comment + comment1 + comment2 + comment3 + comment4 + comment5 + slastComment + slastComment1 + slastComment2);
					comment01.setString(rtf1);
					HSSFFont commentFormatter = wb.createFont();
					commentFormatter.setFontHeightInPoints((short) 14);
					commentFormatter.setFontName("Sundar");
					commentFormatter.setColor(IndexedColors.DARK_BLUE.getIndex());
					rtf1.applyFont(commentFormatter);
					comment01.setString(rtf1);
					cell.setCellComment(comment01);

				}

				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(values.getTotalOffHireAmount());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getReasonOffHire());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelHeaderRow(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		try {

			int rowNumber = 0;
			Row row0 = excelsheet.createRow((short) 0);
			row0.setHeight((short) 300);
			subHeaderStyle.setWrapText(true);

			Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SL.NO");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE ID");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SERVICE CHANGE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE RETURNED");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFF HIRE FROM DATE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFF HIRE TO DATE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CHARTER HIRE RATE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OFF HIRE AMOUNT");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BUNKER CON. AMOUNT FO(HS)");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BUNKER CON. AMOUNT GO(HS)");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BUNKER CON. AMOUNT FO(LS)");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BUNKER CON. AMOUNT GO(LS)");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL OFF HIRE AMOUNT");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REASON FOR OFF HIRE DETAILS");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<OffHireBean> getOffHireExcelReportList(OffHireBean offHireBean) {
		return objOffHireDao.getOffHireExcelReportList(offHireBean);
	}
			
			
}
