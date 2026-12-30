package com.feedertech.operations.loading.tsslotMessage;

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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.SlotMessageBean;

@RestController
@RequestMapping(value = "app/tsSlotMessage")
public class TsSlotMessageController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TsSlotMessageController.class);
	@Autowired
	private TsSlotMessageService objtsSlotMessageService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/getList")
	public SlotMessageResultBean getSlotMessageList(@RequestParam("limit") int offset, @RequestParam("offset") int limit) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();

		// objSlotMessageResultBean.setSlotMessageList(objtsSlotMessageService.getSlotMessageList(limit,
		// offset));
		// objSlotMessageResultBean.setServiceList(objtsSlotMessageService.getServiceList());
		objSlotMessageResultBean.setMloList(objtsSlotMessageService.getmloList());

		objSlotMessageResultBean.setReportList(XmlDomParser.getReportHeader(context, "tsSlotMessage.xml"));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/getVesselList")
	public SlotMessageResultBean setVesselList() throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setVesselNameList(objtsSlotMessageService.getVesselList());
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/getVoyageList")
	public SlotMessageResultBean setVoyageList(@RequestParam("vessel_code") String vesselCode) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		objSlotMessageResultBean.setVoyageList(objtsSlotMessageService.getVoyageList(vesselCode));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/getPolList")
	public SlotMessageResultBean setPolList(@RequestParam("voyage_id") String voyageId) throws Exception {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		objSlotMessageResultBean.setPolList(objtsSlotMessageService.getPolList(voyageId, userDetails.isAgent(), userDetails.getUserPortStr()));
		objSlotMessageResultBean.setPodList(objtsSlotMessageService.getpodList(voyageId, userDetails.isAgent(), userDetails.getUserPortStr()));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;
	}

	@RequestMapping(value = "/viewSlotMessage")
	public TsSlotMessageResultBean getfilteredSlotMessageList(@RequestBody TsSlotMessageDtlBean slotMessageList) throws Exception {
		System.out.println("view ts slot msg");
		TsSlotMessageResultBean objSlotMessageResultBean = new TsSlotMessageResultBean();
		objSlotMessageResultBean.setSlotMessageList(objtsSlotMessageService.getFilteredSlotMessageList(slotMessageList));
		objSlotMessageResultBean.setSuccess(true);
		return objSlotMessageResultBean;

	}

	@RequestMapping("/bulkDelete")
	public @ResponseBody SlotMessageResultBean bulkDeleteSlotMessage(@RequestBody List<TsSlotMessageDtl> lSlotMessageBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SlotMessageResultBean resultBean = new SlotMessageResultBean();

		try {
			if (objtsSlotMessageService.bulkDeleteSlotMessage(userId, lSlotMessageBean).trim().equalsIgnoreCase("Success")) {
				resultBean.setMessage("TS Slot Message Deleted Successfully!");
				resultBean.setSuccess(true);
			} else {
				resultBean.setMessage("Error in bulk delete!");
				resultBean.setSuccess(false);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			resultBean.setSuccess(false);
			resultBean.setMessage("Error in bulk delete!");
			throw new CustomException();

		}
		return resultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody SlotMessageResultBean uploadFile(MultipartFile file) throws CustomException {
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = objtsSlotMessageService.uploadFile(file);

					if (message.contains("File uploaded successfully")) {
						slotMessageResultBean.setSuccess(true);
					} else {
						slotMessageResultBean.setSuccess(false);
					}

					slotMessageResultBean.setMessage(message);
				} else {
					slotMessageResultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					slotMessageResultBean.setMessage(message);
				}

			} else {
				slotMessageResultBean.setSuccess(false);
				slotMessageResultBean.setMessage("Unable to upload excel file");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotMessageResultBean;
	}

	@RequestMapping(value = "/excelExport")
	public @ResponseBody SlotMessageResultBean getExcelExportList(@RequestBody TsSlotMessageDtlBean slotMessageList, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		SlotMessageResultBean objSlotMessageResultBean = new SlotMessageResultBean();

		try {
			System.out.println("Slot Message excel");
			List<SlotMessageBean> slotMessageReportBean = new ArrayList<SlotMessageBean>();
			// SlotMessageBean slotMessageBeanObj = new SlotMessageBean();
			excellExport(objtsSlotMessageService.getExportExcelList(slotMessageList), ConfigurationProps.exportFilesPath);
			objSlotMessageResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSlotMessageResultBean;
	}

	private void excellExport(List<TsSlotMessageDtl> slotMessageReport, String pdfFile) {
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
			XSSFSheet excelSheet = workbook.createSheet("Ts-Slot Message");

			// set main header
			setExcelMainHeader(excelSheet, my_style, my_style4);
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

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<TsSlotMessageDtl> slotMessageReport, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5, XSSFCellStyle my_style6, XSSFCellStyle my_style7) {
		int record = 2, sno = 1;
		try {
			int cellIndx = 0;
			for (TsSlotMessageDtl slotMessageReportBeanObj : slotMessageReport) {
				cellIndx = 0;
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getVessel());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getVoyage_id());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getBillladingNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPartneringLine());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPartneringAgentCode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPortCodeOfOrgin());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPortCodeOfLoading());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPortCodeOfDischarge());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPortCodeOfDestination());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getDOL());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getManifestRegNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getTradecode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getTransMode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContainersize());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getBOLOwnerName());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getBOLOwnerAdd());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCargocode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCargoInd());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getStorageReqCode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContServiceType());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCountryOforgin());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgConsName());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgConsAddress());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgVesselName());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgVoyageNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgBolNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgShipperName());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getOrgShipperAdd());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getShipname());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getShippaddress());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getShippercountrycode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getConsigneecode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getConsigneename());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getConsigneeaddress());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify1Code());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify1Name());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify1Addrress());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify2Code());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify2Name());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify2Addr());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify3Code());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify3Name());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNotify3Addr());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getMarkNumber());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCommCode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCommDesc());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPackage());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPackagetype());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPackagetypecode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContainerNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCheckDigit());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCargoVolumeCube());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getTotalQnty());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getFrightTonne());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNoOfPallets());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSlacInd());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContCarriage());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getRemarks());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getContainernumber1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCheckDigit1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getTareWeightMT());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getSealNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getMarksNum1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCargoDesc1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNewIndicator());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCommtyCode());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCNEEPackage());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPackageType1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getPackageTypeCode1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getNoofPallets1());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCNEEWeightKg());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getCNEEVolumeCube());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getDangGoodsInd());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getIMOClassNo());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getUnDangGoodsInd());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getFlashPoint());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getTempUnit());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getStorageReqdangGoods());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getRefgreq());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getMinTempreq());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(slotMessageReportBeanObj.getMaxTempreq());

				cell1 = row1.createCell((short) cellIndx++);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue("");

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
		String l_str_file_out = filePath + "/Ts-SlotMessage.xlsx";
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
			int cellNo = 0;
			Cell cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SL.NO.");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 3) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BILL OF LADING NO");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BOX / PARTNERING LINE CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 15) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BOX / PARTNERING AGENT CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT OF ORIGIN");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 12) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT OF LOADING");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT OF DISCHARGE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PORT OF DESTINATION");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DATE OF LOADING");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MANIFEST REGISTRATION NUMBER");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TRADE CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TRANSSHIPMENT MODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTAINER SIZE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BILL OF LADING OWNER NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BILL OF LADING OWNER ADDR");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CARGO CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CARGO INDICATOR");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STORAGE REQUEST CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTAINER SERVICE TYPE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COUNTRY OF ORIGIN");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL CONSIGNEE NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL CONSIGNEE ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL VESSEL NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL VOYAGE NUMBER");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL BOL NUMBER");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL SHIPPER NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("ORIGINAL SHIPPER ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SHIPPER NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SHIPPER ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SHIPPER COUNTRY CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONSIGNEE CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONSIGNEE NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONSIGNEE ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY1 CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY1 NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY1 ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY2 CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY2 NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY2 ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY3 CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY3 NAME");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NOTIFY3 ADDRESS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MARKS & NUMBERS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COMMODITY CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COMMODITY DESCRIPTION");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PACKAGES");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PACKAGE TYPE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PACKAGE TYPE CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTAINER No.");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CHECK DIGIT");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CARGO VOLUME IN CUBIC METRE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL QTY");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FREIGHT TONNE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF PALLETS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SLAC INDICATOR");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTRACT CARRIAGE CONDITION");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REMARKS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONTAINER NO.");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CHECK DIGIT");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TARE WEIGHT IN MT");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SEAL NO");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MARKS & NUMBERS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CARGO DESCRIPTION");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USED OR NEW INDICATOR");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("COMMODITY CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONSIGNMENT PACKAGES");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PACKAGE TYPE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PACKAGE TYPE CODE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF PALLETS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONSIGNMENT WEIGHT IN KG");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("CONSIGNMENT VOLUME IN CUBIC METRES");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("DANGEROUS GOODS INDICATOR");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("IMO CLASS NUMBER");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("UN NUMBER OF DANGEROUS GOODS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FLASH POINT");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("UNIT OF TEMPERATURE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("STORAGE REQUESTED FOR DANGEROUS GOODS");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("REFRIGERATION REQUIRED");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MIN TEMPERATURE OF REFRIGERATION");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MAX TEMPERATURE OF REFRIGERATION");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) cellNo++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("UNIT OF TEMPERATURE");
			excelSheet.setColumnWidth(cellNo, (short) ((30 * 5) / ((double) 1 / 20)));

			for (int i = 3; i < 85; i++) {

				excelSheet.autoSizeColumn(i);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 700);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				0, // last row (0-based)
				0, // first column (0-based)
				81 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("TS-SLOT MESSAGE");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 17);
	}
	
	@RequestMapping("/uploadnewfile")
	public @ResponseBody SlotMessageResultBean uploadNewFormatFile(MultipartFile file) throws CustomException {
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = objtsSlotMessageService.uploadNewFormatFile(file);

					if (message.contains("File uploaded successfully")) {
						slotMessageResultBean.setSuccess(true);
					} else {
						slotMessageResultBean.setSuccess(false);
					}

					slotMessageResultBean.setMessage(message);
				} else {
					slotMessageResultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					slotMessageResultBean.setMessage(message);
				}

			} else {
				slotMessageResultBean.setSuccess(false);
				slotMessageResultBean.setMessage("Unable to upload excel file");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3439", "", "UPLOAD");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return slotMessageResultBean;
	}
}
