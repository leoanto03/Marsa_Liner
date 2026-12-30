package com.feedertech.salesmktg.dfProformaInvoice;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;



@Controller
@RequestMapping(value = "app/dfProformainvoice")
public class DFProformaInvoiceController {
	
	@Autowired
	DFProformaInvoiceService dfProformaService;
	
	@RequestMapping("/list")
	public @ResponseBody DFProformaInvoiceResultBean getDfProformaInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		DFProformaInvoiceResultBean objDfProformaInvoiceResultBean = new DFProformaInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		objDfProformaInvoiceResultBean.setlGeneralInvoiceList(dfProformaService.getDfProformaInvoiceList(limit, offset, userId));
		
		objDfProformaInvoiceResultBean.setSuccess(true);
		return objDfProformaInvoiceResultBean;
	}
	
	@RequestMapping("/getDfProformaInvoiceView")
	public @ResponseBody DFProformaInvoiceBean getDfProformaInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {

		DFProformaInvoiceBean objGeneralInvoiceBean = new DFProformaInvoiceBean();

		objGeneralInvoiceBean = dfProformaService.getDfProformaInvoiceView(invoiceNo);
		return objGeneralInvoiceBean;

	}
	
	@RequestMapping("/vatAccount")
	public @ResponseBody DFProformaInvoiceResultBean getVatAccountGeneralInvoice(@RequestBody DFProformaInvoiceBean objGeneralInvoiceBean) throws CustomException {
		
		DFProformaInvoiceResultBean resultBean=new DFProformaInvoiceResultBean();
		try {
			resultBean = dfProformaService.getVatAccountGeneralInvoice(objGeneralInvoiceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	
	@RequestMapping("/getBookingID")
	public @ResponseBody List<DFProformaInvoiceBean> getBookingID() throws CustomException {
		List<DFProformaInvoiceBean> blLists = new ArrayList<>();
		try {
			blLists = dfProformaService.getBookingID();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return blLists;
	}
	
	@RequestMapping("/getBookingIDValue")
	public @ResponseBody List<DFProformaInvoiceBean> getBookingIDValue(@RequestParam("bookReqId") String bookReqId) throws CustomException {
		List<DFProformaInvoiceBean> bookingIdValue = new ArrayList<>();
		try {
			bookingIdValue = dfProformaService.getBookingIDValue(bookReqId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return bookingIdValue;
	}
	
	
	@RequestMapping("/getBookingIDValueQuotation")
	public @ResponseBody Double getBookingIDValueQuotation(@RequestParam("quotationNumber") String quotationNumber) throws CustomException {
		Double bookingIdValue = 0.0;
		try {
			bookingIdValue = dfProformaService.getBookingIDValueQuotation(quotationNumber);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return bookingIdValue;
	}
	@RequestMapping("/getCurrency")
	public @ResponseBody List<DFProformaInvoiceBean> getCurrency() throws CustomException {
		List<DFProformaInvoiceBean> currencyLists = new ArrayList<>();
		try {
			currencyLists = dfProformaService.getCurrency();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return currencyLists;
	}
	
	@RequestMapping("/getQuotation")
	public @ResponseBody List<DFProformaInvoiceBean> getQuotation(@RequestParam("sector") String sector, @RequestParam("voyage") String voyage, @RequestParam("customer") String customer) throws CustomException {
		List<DFProformaInvoiceBean> quotationLists = new ArrayList<>();
		try {
			quotationLists = dfProformaService.getQuotation(sector, voyage, customer);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return quotationLists;
	}
	
	@RequestMapping("/getExchangeRate")
	public @ResponseBody List<DFProformaInvoiceBean> getExchangeRates(@RequestParam("currencyCode") String currencyCode) throws CustomException {
		List<DFProformaInvoiceBean> exchangeLists = new ArrayList<>();
		try {
			exchangeLists = dfProformaService.getExchangeRates(currencyCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return exchangeLists;
	}
	
	@RequestMapping("/getMloList")
	public @ResponseBody List<DFProformaInvoiceBean> getMloMaster(@RequestParam("customer") String customer,@RequestParam("pol") String sPol) throws CustomException {
		List<DFProformaInvoiceBean> lMLOList = new ArrayList<>();

		try {
			lMLOList = dfProformaService.getMloMaster(customer,sPol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		
		return lMLOList;
	}
	
	@RequestMapping("/save")
	public @ResponseBody DFProformaInvoiceResultBean saveProformaInvoice(@RequestBody DFProformaInvoiceBean objProformaInvoiceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();  
		DFProformaInvoiceResultBean resultBean=new DFProformaInvoiceResultBean();
		try {
			resultBean = dfProformaService.saveProformaInvoice(objProformaInvoiceBean, userDetails.getUserId(),"M");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value = "/searchInvoiceDtl", method = RequestMethod.POST)
	public @ResponseBody DFProformaInvoiceResultBean searchInvoiceDtl(@RequestBody DFProformaInvoiceBean invoiceBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		DFProformaInvoiceResultBean invoiceResultBean = new DFProformaInvoiceResultBean();
		invoiceResultBean.setlProformaInvoiceList(dfProformaService.searchInvoiceDtl(invoiceBean,userId));
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	
	@RequestMapping(value = "/generateExcelNew", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcelNew(@RequestBody DFProformaInvoiceBean invoiceBean, HttpServletRequest request, HttpServletResponse response) {
		DFProformaInvoiceResultBean invoiceResultBean = new DFProformaInvoiceResultBean();

		boolean isSuccess = false;
		try {
			List<DFProformaInvoiceBean> generalInvoiceBeanList = new ArrayList<>();
			isSuccess=	excellexportNew(ConfigurationProps.exportFilesPath, invoiceBean);
			invoiceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return isSuccess;
	}
	
	public boolean excellexportNew(String sFilePath, 	DFProformaInvoiceBean invoiceBean) {
		try {
			List<DFProformaInvoiceBean> generalInvoiceBeanList = dfProformaService.getInvoiceReport(invoiceBean);

			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);

			// HSSFWorkbook workbook = new HSSFWorkbook();
			XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
			my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			XSSFCellStyle my_style4 = (XSSFCellStyle) workbook.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(my_style.ALIGN_RIGHT);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("DF PROFORMA INVOICE");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in
														// memory,

			// HSSFSheet excelSheet = workbook.createSheet("General Ledger");

			// set main header
			setExcelMainHeadergi(excelSheet, my_style);

			// set header
			setExcelHeaderBygi(excelSheet, my_style1);

			/*for (int i = 0; i < 21; i++) {
				excelSheet.autoSizeColumn(i);
			}*/

			// set Data
			setExcelRowsBygi(workbook, excelSheet, generalInvoiceBeanList, my_style1, my_style2, my_style3, my_style4);
			String fileName = null;

			fileName = "GeneralInvoice";

			writeExcelNew(workbook, sFilePath, fileName);

			// export excell
			// String sFileUrl = writeExcelNew(workbook, sFilePath);

		} catch (Exception e) {
		}
		return true;
	}
	
	public void setExcelMainHeadergi(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
		Cell cell = row.createCell(0);
		cell.setCellValue("DF PROFORMA INVOICE");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderBygi(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow(2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("INVOICE NUMBER");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("INVOICE DATE");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("CUSTOMER");
			excelSheet.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));

			
			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("PAYER");
			excelSheet.setColumnWidth(3, (short) ((30 * 15) / ((double) 1 / 20)));

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("NARRATION");
			excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("VESSEL");
			excelSheet.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));

			

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(6, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("POL");
			excelSheet.setColumnWidth(7, (short) ((30 * 5) / ((double) 1 / 20)));

			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("POD");
			excelSheet.setColumnWidth(8, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell11 = row.createCell(9);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("QUOTATION NUMBER");
			excelSheet.setColumnWidth(9, (short) ((30 * 5) / ((double) 1 / 20)));
			
			Cell cell12 = row.createCell(10);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("CURRENCY");
			excelSheet.setColumnWidth(10, (short) ((30 * 5) / ((double) 1 / 20)));
			
			Cell cell13 = row.createCell(11);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("EXCHANGE RATE");
			excelSheet.setColumnWidth(11, (short) ((30 * 5) / ((double) 1 / 20)));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsBygi(SXSSFWorkbook workbook, SXSSFSheet excelSheet, List<DFProformaInvoiceBean> dfProformaInvoicesList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3, XSSFCellStyle my_style4) {
		int record = 3, sno = 1;
		try {

			for (DFProformaInvoiceBean generalInvoiceBean : dfProformaInvoicesList) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue((generalInvoiceBean.getInvoiceNo()));

				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue((generalInvoiceBean.getInvoiceDate()));

				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(generalInvoiceBean.getCustomer());

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(generalInvoiceBean.getCustomer());

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(generalInvoiceBean.getSubject());

				Cell cell7 = row.createCell(5);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(generalInvoiceBean.getVessel());

				Cell cell8 = row.createCell(6);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(generalInvoiceBean.getVoyage());
				
				Cell cell9 = row.createCell(7);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(generalInvoiceBean.getPol());
				
				Cell cell10 = row.createCell(8);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(generalInvoiceBean.getPod());

				Cell cell12 = row.createCell(9);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(generalInvoiceBean.getQuotation());
				
				Cell cell13 = row.createCell(10);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(generalInvoiceBean.getCurrencycode());
				
				Cell cell14 = row.createCell(11);
				cell14.setCellStyle(my_style4);
				cell14.setCellValue(generalInvoiceBean.getExchangerate());
							
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcelNew(SXSSFWorkbook myWorkBook, String path, String filePathName) {
		String fileName = null;

		if (!filePathName.equals("GeneralInvoice")) {
			fileName = path + "/" + "GeneralInvoice.xlsx";
		} else {
			fileName = path + "/GeneralInvoice.xlsx";
		} 

		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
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
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody DFProformaInvoiceResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("invoiceNo") String invoiceNo, HttpServletRequest request) throws CustomException {
		DFProformaInvoiceResultBean objQuotationResultBean= new DFProformaInvoiceResultBean();
		String filepath = "";
		try {
									
				filepath = ConfigurationProps.quotationFilesPath+"/"+invoiceNo;
							
			// END
			
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			dfProformaService.insertFiles(invoiceNo, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/print")

	public ModelAndView printGeneralInvoice(@RequestParam("invoiceNo") String invoiceNo, @RequestParam("chkvoyage") boolean chkvoyage) throws Exception {
		ModelAndView obj = null;
		boolean ccgService = false;
		try {
		
				obj = new ModelAndView("finance/transaction/print/printDfProformaInvoice");
				String payerForIndiaBankDetails = dfProformaService.checkPayerForIndiaBankDetails(invoiceNo);
				DFProformaInvoiceBean objDfInvoiceBean = new DFProformaInvoiceBean();
				BillOfLaddingBean newbean = new BillOfLaddingBean();

				objDfInvoiceBean = dfProformaService.getDFInvoiceForView(invoiceNo);
				ccgService = dfProformaService.checkCCGService(invoiceNo);

				newbean.setChkvoyage(chkvoyage);

				obj.addObject("setEditData", newbean);
				obj.addObject("ccgServiceCheck", ccgService);
				obj.addObject("generalInvoiceList", objDfInvoiceBean);
				obj.addObject("payerIndia", payerForIndiaBankDetails);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return obj;
	}
			
}
