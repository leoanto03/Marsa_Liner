package com.feedertech.operations.loading.slotMessage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SlotMessageDTO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "app/slotMessage")
public class SlotMessageController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SlotMessageController.class);
	@Autowired
	private SlotMessageService objSlotMessageService;

	@Autowired
	ServletContext context;

	@RequestMapping(value = "/messageList")
	public SlotMessageResultBean getSlotMessageList(@RequestParam("limit") int offset, @RequestParam("offset") int limit) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setSlotMessageList(objSlotMessageService.getSlotMessageList(limit, offset));
		objSlotMessageResultBean.setServiceList(objSlotMessageService.getServiceList());
		objSlotMessageResultBean.setMloList(objSlotMessageService.getmloList());
		objSlotMessageResultBean.setReportList(XmlDomParser.getReportHeader(context, "slotMessage.xml"));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}
	@RequestMapping("/reportDesign")
	public @ResponseBody SlotMessageResultBean reportDesign() throws CustomException {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();

		try {
			objSlotMessageResultBean.setReportList(XmlDomParser.getReportHeader(context, "slotMessage.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/getVesselList")
	public SlotMessageResultBean setVesselList() throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setVesselNameList(objSlotMessageService.getVesselList());
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/getVoyageList")
	public SlotMessageResultBean setVoyageList(@RequestParam("vessel_code") String vesselCode) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setVoyageList(objSlotMessageService.getVoyageList(vesselCode));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/getPolList")
	public SlotMessageResultBean setPolList(@RequestParam("voyage_id") String voyageId) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		objSlotMessageResultBean.setPolList(objSlotMessageService.getPolList(voyageId, userDetails.isAgent(), userDetails.getUserPortStr()));
		objSlotMessageResultBean.setPodList(objSlotMessageService.getpodList(voyageId, userDetails.isAgent(), userDetails.getUserPortStr()));
		System.out.println("Report header: "+objSlotMessageResultBean.getReportList());
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	/*
	 * @RequestMapping(value = "/getPolSeqList") public SlotMessageResultBean
	 * setPodList(@RequestParam("voyage_id") String voyageId) throws Exception {
	 * SlotMessageResultBean objSlotMessageResultBean = new
	 * SlotMessageResultBean();
	 * objSlotMessageResultBean.setPodList(objSlotMessageService
	 * .getpodList(voyageId)); objSlotMessageResultBean.setSuccess(true); return
	 * objSlotMessageResultBean; }
	 */

	@RequestMapping(value = "/viewSlotMessage")
	public SlotMessageResultBean getfilteredSlotMessageList(@RequestBody SlotMessageBean slotMessageList) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setSlotMessageList(objSlotMessageService.getFilteredSlotMessageList(slotMessageList));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;

	}

	@RequestMapping(value = "/viewNotMappedSlotMessage")
	public SlotMessageResultBean getNotMappedCustomerSlotList(@RequestBody SlotMessageBean slotMessageList) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setSlotMessageList(objSlotMessageService.getNotMappedCustomerSlotList(slotMessageList));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;

	}

	@RequestMapping(value = "/excelExport")
	public @ResponseBody SlotMessageResultBean getExcelExportList(@RequestBody SlotMessageBean slotMessageList, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();

		try {
			System.out.println("Slot Message excel");
			List<SlotMessageBean> slotMessageReportBean = new ArrayList<>();
			SlotMessageBean slotMessageBeanObj = new SlotMessageBean();
			excellExport(objSlotMessageService.getSlotMessageReport(slotMessageList), slotMessageBeanObj, ConfigurationProps.exportFilesPath);
			objSlotMessageResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSlotMessageResultBean;
	}

	private void excellExport(List<SlotMessageDTO> slotMessageReport, SlotMessageBean slotMessageBeanObj, String pdfFile) {
		FileInputStream fileInputStream = null;

		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("Slot Message");

			// set main header
			setExcelMainHeader(excelSheet, my_style, slotMessageBeanObj, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5);

			// set Data
			setExcelRows(workbook, excelSheet, slotMessageReport, my_style2, my_style3, my_style4, my_style5, my_style6, my_style7);

			// export excell
			writeExcel(workbook, pdfFile);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<SlotMessageDTO> slotMessageReport, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		int record = 2, sno = 1;
		try {

			for (SlotMessageDTO slotMessageReportBeanObj : slotMessageReport) {

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sno++);
				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSlotMessageDetailId());
				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getVesselName());

				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getVoyageCode());

				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getMloName());

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getMloIsoCode());

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPol());

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPolSeqNumber());
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSailingSlotDt());

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPod());

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getFpod());

				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getWeight());

				cell1 = row1.createCell((short) 12);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSlotSize());

				cell1 = row1.createCell((short) 13);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContainerType());
				cell1 = row1.createCell((short) 14);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContainerNumber());
				cell1 = row1.createCell((short) 15);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSlot());
				cell1 = row1.createCell((short) 16);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSubSlot());
				cell1 = row1.createCell((short) 17);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getStack());
				cell1 = row1.createCell((short) 18);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getStowage());

				cell1 = row1.createCell((short) 19);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getClas());

				cell1 = row1.createCell((short) 20);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSetting());

				cell1 = row1.createCell((short) 21);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSlotLoss());

				cell1 = row1.createCell((short) 22);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getRemarks());
				
				cell1 = row1.createCell((short) 23);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getVgm());
				
				cell1 = row1.createCell((short) 24);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSigningParty());
				
				cell1 = row1.createCell((short) 25);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getWeightMethod());
				
				cell1 = row1.createCell((short) 26);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getRefNumber());
				
				cell1 = row1.createCell((short) 27);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getShipmentTerm());
				
				cell1 = row1.createCell((short) 28);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getUnNo());
				
				cell1 = row1.createCell((short) 29);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPodAgent());

			}
			/*
			 * for (int i = 0; i < 11; i++) { if (i == 4 || i == 7 || i == 9 | i
			 * == 10) { excelSheet.autoSizeColumn(i); } }
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/SlotMessage.xlsx";
		FileOutputStream fileOut = null;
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

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SL.NO.");
			excelSheet.setColumnWidth(0, (short) ((30 * 3) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SLOT MSG ID");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(3, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO");
			excelSheet.setColumnWidth(4, (short) ((30 * 12) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO ISO Code");
			excelSheet.setColumnWidth(5, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			excelSheet.setColumnWidth(6, (short) ((30 * 5) / ((double) 1 / 20)));
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL Seq.");
			excelSheet.setColumnWidth(7, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Sailing Dt.");
			excelSheet.setColumnWidth(8, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			excelSheet.setColumnWidth(9, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FPOD");
			excelSheet.setColumnWidth(10, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("WEIGHT");
			excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SIZE");
			excelSheet.setColumnWidth(12, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TYPE");
			excelSheet.setColumnWidth(13, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTAINER NO");
			excelSheet.setColumnWidth(14, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SLOT");
			excelSheet.setColumnWidth(15, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SUB SLOT");
			excelSheet.setColumnWidth(16, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 17);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STACK");
			excelSheet.setColumnWidth(17, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 18);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STOWAGE");
			excelSheet.setColumnWidth(18, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 19);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CLASS");
			excelSheet.setColumnWidth(19, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 20);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SET TEMP");
			excelSheet.setColumnWidth(20, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 21);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SLOT LOSS");
			excelSheet.setColumnWidth(21, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 22);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REMARKS");
			excelSheet.setColumnWidth(22, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 23);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VGM");
			excelSheet.setColumnWidth(23, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 24);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Signing Party ");
			excelSheet.setColumnWidth(24, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 25);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Weight Method");
			excelSheet.setColumnWidth(25, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 26);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ref Number");
			excelSheet.setColumnWidth(26, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 27);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Shipment Term");
			excelSheet.setColumnWidth(27, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 28);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("UN No");
			excelSheet.setColumnWidth(28, (short) ((30 * 5) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 29);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD AGENT");
			excelSheet.setColumnWidth(29, (short) ((30 * 10) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, SlotMessageBean slotMessageBeanObj, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				0, // last row (0-based)
				0, // first column (0-based)
				26 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("SLOT MESSAGE");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 29);
	}

	@RequestMapping(value = "/excelExport1", method = RequestMethod.POST)
	public void excelExport(HttpServletResponse response, HttpServletRequest request) {
		try {
			String filepath = request.getServletContext().getRealPath("/assets/excelDocument");
			objSlotMessageService.excelExport(filepath);

		} catch (Exception e1) {
			e1.printStackTrace();
		}

	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public boolean deleteSlotMessageRow(@RequestBody String slotMessageDetailId) {
		boolean result = false;
		try {
			result = objSlotMessageService.deleteSlotMessageRow(slotMessageDetailId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

//	@RequestMapping("/uploadfile")
//	public @ResponseBody SlotMessageResultBean uploadFile(MultipartFile file) throws CustomException {
//		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
//		String message = "";
//		try {
//			if (!file.isEmpty()) {
//				String fileName = file.getOriginalFilename();
//				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
//					message = objSlotMessageService.uploadFile(file);
//
//					if (message.contains("uploaded successfully!")) {
//						slotMessageResultBean.setSuccess(true);
//					} else {
//						slotMessageResultBean.setSuccess(false);
//					}
//
//					slotMessageResultBean.setMessage(message);
//				} else {
//					slotMessageResultBean.setSuccess(false);
//					message = "Not a valid file format";
//					slotMessageResultBean.setMessage(message);
//				}
//
//			} else {
//				slotMessageResultBean.setMessage("Not a valid file Content");
//				slotMessageResultBean.setSuccess(false);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			slotMessageResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
//		}
//		return slotMessageResultBean;
//	}
	
	@RequestMapping("/uploadfile")
	public @ResponseBody SlotMessageResultBean uploadFile(MultipartFile file) throws CustomException {
	    SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
	    try {
	        if (!file.isEmpty()) {
	            String fileName = file.getOriginalFilename();
	            if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
	                
	                // Call the service. Ensure your service method is updated to return SlotMessageResultBean
	                slotMessageResultBean = objSlotMessageService.uploadFile(file);

	            } else {
	                slotMessageResultBean.setSuccess(false);
	                slotMessageResultBean.setMessage("Not a valid file format");
	            }
	        } else {
	            slotMessageResultBean.setMessage("Not a valid file Content");
	            slotMessageResultBean.setSuccess(false);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        slotMessageResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
	        slotMessageResultBean.setSuccess(false);
	    }
	    return slotMessageResultBean;
	}
	
	
	@RequestMapping("/updateSlotMessage")
	public @ResponseBody SlotMessageResultBean updateSlotMessage(@RequestBody List<SlotMessageFileUploadBean> SlotMessageFileUploadBean) throws CustomException {
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
		String message = "";
		try {

					message = objSlotMessageService.updateSlotMessage(SlotMessageFileUploadBean);

					slotMessageResultBean.setMessage(message);

		} catch (Exception e) {
			e.printStackTrace();
			slotMessageResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return slotMessageResultBean;
	}

	@RequestMapping("/bulkDelete")
	public @ResponseBody SlotMessageResultBean bulkDeleteSlotMessage(@RequestBody List<SlotMessageDTO> lSlotMessageBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SlotMessageResultBean resultBean = new SlotMessageResultBean();

		try {
			resultBean.setMessage(objSlotMessageService.bulkDeleteSlotMessage(userId, lSlotMessageBean));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return resultBean;
	}

	@RequestMapping("/updateCustomerSlot")
	public @ResponseBody SlotMessageResultBean updateCustomerSlotMessage(@RequestBody List<SlotMessageDTO> lSlotMessageBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SlotMessageResultBean resultBean = new SlotMessageResultBean();

		try {
			resultBean.setMessage(objSlotMessageService.updateCustomerSlotMessage(userId, lSlotMessageBean));
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return resultBean;
	}

	@RequestMapping("/agentOruser")
	public @ResponseBody boolean checkAgentsOrUser()  {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return userDetails.isAgent() ? true :false;
	}
}
