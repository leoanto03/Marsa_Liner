package com.feedertech.finance.reports.receivable;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/accountSettledInvoiceController")
public class AccountSettledInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AccountSettledInvoiceController.class);

	@Autowired
	private AccountSettledInvoiceService accountSettledInvoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping(value = "/getCompanyList")
	public @ResponseBody List<SelectivityBean> getCompanyList() throws CustomException {
		List<SelectivityBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}

	@RequestMapping(value = "/getInvoiceList")
	public @ResponseBody List<AccountSettledInvoiceReportBean> getInvoiceList(@RequestParam String jvcode) throws CustomException {
		List<AccountSettledInvoiceReportBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getInvoiceList(jvcode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}
	
	@RequestMapping(value = "/getPurchaseInvoiceList")
	public @ResponseBody List<AccountSettledInvoiceReportBean> getPurchaseInvoiceList() throws CustomException {
		List<AccountSettledInvoiceReportBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getPurchaseInvoiceList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}

	@RequestMapping(value = "/getInvoiceListForMlo")
	public @ResponseBody List<AccountSettledInvoiceReportBean> getInvoiceListForMlo(@RequestParam("mloCode") String mloCode) throws CustomException {
		List<AccountSettledInvoiceReportBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getInvoiceListForMlo(mloCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}
	@RequestMapping(value = "/getInvoiceListForVendor")
	public @ResponseBody List<AccountSettledInvoiceReportBean> getInvoiceListForVendor(@RequestParam("vendorCode") String vendorCode) throws CustomException {
		List<AccountSettledInvoiceReportBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getInvoiceListForVendor(vendorCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}
	@RequestMapping(value = "/getMloList")
	public @ResponseBody List<SelectivityBean> getMloList() throws CustomException {
		List<SelectivityBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getMloList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}
	@RequestMapping(value = "/getVendorList")
	public @ResponseBody List<SelectivityBean> getVendorList() throws CustomException {
		List<SelectivityBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getVendorList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}
	
	@RequestMapping(value = "/getUserList")
	public @ResponseBody List<SelectivityBean> getUserList() throws CustomException {
		List<SelectivityBean> lList = new ArrayList<>();

		try {
			lList = accountSettledInvoiceService.getUserList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lList;
	}
	
	
	@RequestMapping(value = "/getAccountSettledInvoiceReport", method = RequestMethod.POST)
	public @ResponseBody AccountSettledInvoiceResultBean getAccountSettledInvoiceReport(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean) {
		List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList = new ArrayList<>();
		AccountSettledInvoiceResultBean objAccountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();
		try {
			try {
				AccountSettledInvoiceReportBeanList = accountSettledInvoiceService.getAccountSettledInvoiceReport(AccountSettledInvoiceReportBean);
				objAccountSettledInvoiceResultBean.setAccountSettledInvoiceList(AccountSettledInvoiceReportBeanList);
				objAccountSettledInvoiceResultBean.setSuccess(true);
			} catch (Exception e) {
				objAccountSettledInvoiceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objAccountSettledInvoiceResultBean;
	}

	@RequestMapping(value = "/getAccountPayableSettledInvoiceReport", method = RequestMethod.POST)
	public @ResponseBody AccountSettledInvoiceResultBean getAccountPayableSettledInvoiceReport(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean) {
		List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList = new ArrayList<>();
		AccountSettledInvoiceResultBean objAccountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();
		try {
			try {
				AccountSettledInvoiceReportBeanList = accountSettledInvoiceService.getAccountPayableSettledInvoiceReport(AccountSettledInvoiceReportBean);
				objAccountSettledInvoiceResultBean.setAccountSettledInvoiceList(AccountSettledInvoiceReportBeanList);
				objAccountSettledInvoiceResultBean.setSuccess(true);
			} catch (Exception e) {
				objAccountSettledInvoiceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objAccountSettledInvoiceResultBean;
	}

	@RequestMapping(value = "/excelExport")
	public @ResponseBody AccountSettledInvoiceResultBean getExcelExportList(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, HttpServletRequest request, HttpServletResponse response)
					throws CustomException {
		AccountSettledInvoiceResultBean accountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();

		try {
			System.out.println("Account Settled Invoice - report excel");
			String companyCode=AccountSettledInvoiceReportBean.getCompanyCode();
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj = new AccountSettledInvoiceReportBean();
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");

			excellExport(accountSettledInvoiceService.getAccountSettledInvoiceReport(AccountSettledInvoiceReportBean),
					AccountSettledInvoiceReportBeanObj, ConfigurationProps.exportFilesPath, imgPath,companyCode);
			accountSettledInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return accountSettledInvoiceResultBean;
	}

	@RequestMapping(value = "/excelExportag")
	public @ResponseBody AccountSettledInvoiceResultBean getExcelExportListag(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, HttpServletRequest request, HttpServletResponse response)
					throws CustomException {
		AccountSettledInvoiceResultBean accountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();

		try {
			System.out.println("Agent Collection - report excel");
			String companyCode=AccountSettledInvoiceReportBean.getCompanyCode();
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj = new AccountSettledInvoiceReportBean();
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");

			excellExportAg(accountSettledInvoiceService.getAccountSettledInvoiceReportag(AccountSettledInvoiceReportBean),
					AccountSettledInvoiceReportBeanObj, ConfigurationProps.exportFilesPath, imgPath,companyCode);
			accountSettledInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return accountSettledInvoiceResultBean;
	}
	@RequestMapping(value = "/payableAcctExcelExport")
	public @ResponseBody AccountSettledInvoiceResultBean getPayableAcctExcelExportList(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, HttpServletRequest request, HttpServletResponse response)
					throws CustomException {
		AccountSettledInvoiceResultBean accountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();

		try {
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj = new AccountSettledInvoiceReportBean();
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");

			acctPayableExcellExport(accountSettledInvoiceService.getAccountPayableSettledInvoiceReport(AccountSettledInvoiceReportBean),
					AccountSettledInvoiceReportBeanObj, ConfigurationProps.exportFilesPath, imgPath);
			accountSettledInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return accountSettledInvoiceResultBean;
	}
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	public void excellExport(List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList,
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, String filePath, String imgPath, String companyCode) {

		try {

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("Account Settled Invoices");
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 3);

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");

			Font font1 = wb.createFont();
			XSSFCellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font1).setColor(color_red);
			font1.setUnderline(XSSFFont.U_SINGLE);
			style1.setWrapText(true);
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style2 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setWrapText(true);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style3 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial Black");
			font3.setUnderline(XSSFFont.U_SINGLE);
			((XSSFFont) font3).setColor(color_red);
			style3.setFont(font3);
			style3.setWrapText(true);
			style3.setAlignment(CellStyle.ALIGN_CENTER);
			
			List<Map<String, Object>> lvaues = accountSettledInvoiceService.getCompanyFullName(companyCode);
			Row row = sheet.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			for (Map<String, Object> values : lvaues) {
				cell.setCellValue(values.get("company_name").toString());
			}
			//cell.setCellValue("SIMATECH SHIPPING AND FORWARDING LLC");
			//cell.setCellValue("SIMATECH SHIPPING AND FORWARDING LLC");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));

			// set main header
			setExcelMainHeader(wb, sheet, style1, style2, style3, imgPath);

			// set Data
			setExcelRows(wb, sheet, AccountSettledInvoiceReportBeanList);

			for (int colIndex = 0; colIndex < 30; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}
			// export excell
			writeExcel(wb, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0297","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

	public void setExcelMainHeader(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style1, XSSFCellStyle style2, XSSFCellStyle style3, String imgPath)
			throws IOException {
		try {

			Row row1 = sheet.createRow((short) 1);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style2);
			cell1.setCellValue("Account Receivables - Settled Invoice List");
			sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) 15));

			Row row2 = sheet.createRow((short) 2);

			Cell cell3 = row2.createCell((short) 0);
			cell3.setCellStyle(style3);
			cell3.setCellValue("SL NO");

			cell3 = row2.createCell((short) 1);
			cell3.setCellStyle(style3);
			cell3.setCellValue("PAYER");

			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(style3);
			cell1.setCellValue("TRANSACION NO");

			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(style3);
			cell1.setCellValue("TRANSACTION DATE");

			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(style3);
			cell1.setCellValue("RECEIPT NUMBER");

			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(style3);
			cell1.setCellValue("RECEIPT DATE");

			cell1 = row2.createCell((short) 6);
			cell1.setCellStyle(style3);
			cell1.setCellValue("CHEQUE NUMBER");

			cell1 = row2.createCell((short) 7);
			cell1.setCellStyle(style3);
			cell1.setCellValue("CHEQUE DATE");

			cell1 = row2.createCell((short) 8);
			cell1.setCellStyle(style3);
			cell1.setCellValue("TC AMOUNT");

			cell1 = row2.createCell((short) 9);
			cell1.setCellStyle(style3);
			cell1.setCellValue("BC AMOUNT");
			
			cell1 = row2.createCell((short) 10);
			cell1.setCellStyle(style3);
			cell1.setCellValue("POL");
			
			cell1 = row2.createCell((short) 11);
			cell1.setCellStyle(style3);
			cell1.setCellValue("POD");
			
			cell1 = row2.createCell((short) 12);
			cell1.setCellStyle(style3);
			cell1.setCellValue("VOYAGE");
			
			cell1 = row2.createCell((short) 13);
			cell1.setCellStyle(style3);
			cell1.setCellValue("SAILING DT");
			
			cell1 = row2.createCell((short) 14);
			cell1.setCellStyle(style3);
			cell1.setCellValue("POSTED BY");

			// for image inserting in excel

			InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = sheet.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			//XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			//my_picture.resize();
			//my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);
			// for image inserting in excel end

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet sheet, List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList) {
		int record = 3, sno = 1;
		try {

			for (AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj : AccountSettledInvoiceReportBeanList) {

				Row row1 = sheet.createRow(record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getMloCode());

				cell1 = row1.createCell((short) 2);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getDocNo());

				cell1 = row1.createCell((short) 3);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getDocDate());

				cell1 = row1.createCell((short) 4);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getRecNo());

				cell1 = row1.createCell((short) 5);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getRecDt());

				cell1 = row1.createCell((short) 6);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getChqNo());

				cell1 = row1.createCell((short) 7);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getChqDt());

				cell1 = row1.createCell((short) 8);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getLocalAmt().toString()));

				cell1 = row1.createCell((short) 9);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getUsdAmt().toString()));
				
				cell1 = row1.createCell((short) 10);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPol());
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPod());
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getVoyage());
				
				cell1 = row1.createCell((short) 13);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getSailingDate());
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPostedName());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/AccountSettledInvoices.xlsx";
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
	
	/**
	 * acctPayableExcellExport
	 * 
	 * @param AccountSettledInvoiceReportBeanList
	 * @param AccountSettledInvoiceReportBean
	 * @param filePath
	 * @param imgPath
	 */
	public void acctPayableExcellExport(List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList,
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, String filePath, String imgPath) {

		try {

			// Blank workbook
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("Account Payable Settled Invoices");
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 3);

			PrintSetup pst = sheet.getPrintSetup();

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");
			XSSFColor light_red = getXSSFColor("FA5858");

			Font font1 = wb.createFont();
			XSSFCellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font1).setColor(color_red);
			font1.setUnderline(XSSFFont.U_SINGLE);
			style1.setWrapText(true);
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style2 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setWrapText(true);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style3 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial Black");
			font3.setUnderline(XSSFFont.U_SINGLE);
			((XSSFFont) font3).setColor(color_red);
			style3.setFont(font3);
			style3.setWrapText(true);
			style3.setAlignment(CellStyle.ALIGN_CENTER);

			// set main header
			setAcctPayableExcelMainHeader(wb, sheet, style1, style2, style3, imgPath);

			// set Data
			setAcctPayableExcelRows(wb, sheet, AccountSettledInvoiceReportBeanList);

			for (int colIndex = 0; colIndex < 30; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}
			// export excell
			acctPayableWriteExcel(wb, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0396","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}
	/**
	 * setAcctPayable ExcelMainHeader
	 * 
	 * @param wb
	 * @param sheet
	 * @param style1
	 * @param style2
	 * @param style3
	 * @param imgPath
	 * @throws IOException
	 */
	public void setAcctPayableExcelMainHeader(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style1, XSSFCellStyle style2, XSSFCellStyle style3, String imgPath)
			throws IOException {
		try {
			Row row = sheet.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			cell.setCellValue("MARSALINER OCEAN SHIPPING LLC");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 14));

			Row row1 = sheet.createRow((short) 1);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style2);
			cell1.setCellValue("Account Payables - Settled Invoice List");
			sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) 14));

			Row row2 = sheet.createRow((short) 2);

			Cell cell3 = row2.createCell((short) 0);
			cell3.setCellStyle(style3);
			cell3.setCellValue("SL NO");

			cell3 = row2.createCell((short) 1);
			cell3.setCellStyle(style3);
			cell3.setCellValue("VENDOR");

			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PIN NO");

			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PIN DATE");

			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PIN BC Amount");

			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PIN TC Amount");
			
			cell1 = row2.createCell((short) 6);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PAYMENT NUMBER");

			cell1 = row2.createCell((short) 7);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PAYMENT DATE");

			cell1 = row2.createCell((short) 8);
			cell1.setCellStyle(style3);
			cell1.setCellValue("CHEQUE NUMBER");

			cell1 = row2.createCell((short) 9);
			cell1.setCellStyle(style3);
			cell1.setCellValue("CHEQUE DATE");

			cell1 = row2.createCell((short) 10);
			cell1.setCellStyle(style3);
			cell1.setCellValue("RECEIVED TC AMOUNT");

			cell1 = row2.createCell((short) 11);
			cell1.setCellStyle(style3);
			cell1.setCellValue("RECEIVED BC AMOUNT");
			
			cell1 = row2.createCell((short) 12);
			cell1.setCellStyle(style3);
			cell1.setCellValue("LPO NO");
			
			cell1 = row2.createCell((short) 13);
			cell1.setCellStyle(style3);
			cell1.setCellValue("LPO TC AMOUNT");

			cell1 = row2.createCell((short) 14);
			cell1.setCellStyle(style3);
			cell1.setCellValue("LPO BC AMOUNT");

			// for image inserting in excel

			InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = sheet.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			//XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			//my_picture.resize();
			//my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);
			// for image inserting in excel end

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * AcctPayable  ExcelRows 
	 * 
	 * @param workbook
	 * @param sheet
	 * @param AccountSettledInvoiceReportBeanList
	 */
	private void setAcctPayableExcelRows(XSSFWorkbook workbook, XSSFSheet sheet, List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList) {
		int record = 3, sno = 1;
		try {

			for (AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj : AccountSettledInvoiceReportBeanList) {

				Row row1 = sheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getVendorCode());

				cell1 = row1.createCell((short) 2);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getDocNo());

				cell1 = row1.createCell((short) 3);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getDocDate());
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPinBCAmount());

				cell1 = row1.createCell((short) 5);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPinTCAmount());

				cell1 = row1.createCell((short) 6);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getRecNo());

				cell1 = row1.createCell((short) 7);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getRecDt());

				cell1 = row1.createCell((short) 8);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getChqNo());

				cell1 = row1.createCell((short) 9);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getChqDt());

				cell1 = row1.createCell((short) 10);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getLocalAmt().toString()));

				cell1 = row1.createCell((short) 11);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getUsdAmt().toString()));
				
				cell1 = row1.createCell((short) 12);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getLpoNo());

				cell1 = row1.createCell((short) 13);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getLpoTCAmount());
				
				cell1 = row1.createCell((short) 14);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getLpoBCAmount());
				

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private static void acctPayableWriteExcel(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/AccountPayableSettledInvoices.xlsx";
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
	
	@RequestMapping(value = "/getAccountSettledInvoiceReportag", method = RequestMethod.POST)
	public @ResponseBody AccountSettledInvoiceResultBean getAccountSettledInvoiceReportag(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean) {
		List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList = new ArrayList<>();
		AccountSettledInvoiceResultBean objAccountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();
		try {
			try {
				AccountSettledInvoiceReportBeanList = accountSettledInvoiceService.getAccountSettledInvoiceReportag(AccountSettledInvoiceReportBean);
				objAccountSettledInvoiceResultBean.setAccountSettledInvoiceListAg(AccountSettledInvoiceReportBeanList);
				objAccountSettledInvoiceResultBean.setSuccess(true);
			} catch (Exception e) {
				objAccountSettledInvoiceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objAccountSettledInvoiceResultBean;
	}
	
	///////////////////// Agent Collection Report - Added /////////////////

	public void excellExportAg(List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList,
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, String filePath, String imgPath, String companyCode) {

		try {

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("AGENT COLLECTION REPORT");
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 3);

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");

			Font font1 = wb.createFont();
			XSSFCellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font1).setColor(color_red);
			font1.setUnderline(XSSFFont.U_SINGLE);
			style1.setWrapText(true);
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style2 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setWrapText(true);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style3 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial Black");
			font3.setUnderline(XSSFFont.U_SINGLE);
			((XSSFFont) font3).setColor(color_red);
			style3.setFont(font3);
			style3.setWrapText(true);
			style3.setAlignment(CellStyle.ALIGN_CENTER);
			
			List<Map<String, Object>> lvaues = accountSettledInvoiceService.getCompanyFullName(companyCode);
			Row row = sheet.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			for (Map<String, Object> values : lvaues) {
				cell.setCellValue(values.get("company_name").toString());
			}
			//cell.setCellValue("SIMATECH SHIPPING AND FORWARDING LLC");
			//cell.setCellValue("SIMATECH SHIPPING AND FORWARDING LLC");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 15));

			// set main header
			setExcelMainHeaderAg(wb, sheet, style1, style2, style3, imgPath);

			// set Data
			setExcelRowsAg(wb, sheet, AccountSettledInvoiceReportBeanList);

			for (int colIndex = 0; colIndex < 30; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}
			// export excell
			writeExcelAg(wb, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0297","","AGENT COLLECTION - EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}
	public void setExcelMainHeaderAg(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style1, XSSFCellStyle style2, XSSFCellStyle style3, String imgPath)
			throws IOException {
		try {

			Row row1 = sheet.createRow((short) 1);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style2);
			cell1.setCellValue("Agent Collection - Receipt List");
			sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) 15));

			Row row2 = sheet.createRow((short) 2);

			Cell cell3 = row2.createCell((short) 0);
			cell3.setCellStyle(style3);
			cell3.setCellValue("SL NO");

			cell3 = row2.createCell((short) 1);
			cell3.setCellStyle(style3);
			cell3.setCellValue("AGENT");

//			cell1 = row2.createCell((short) 2);
//			cell1.setCellStyle(style3);
//			cell1.setCellValue("TRANSACION NO");
//
//			cell1 = row2.createCell((short) 3);
//			cell1.setCellStyle(style3);
//			cell1.setCellValue("TRANSACTION DATE");

			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(style3);
			cell1.setCellValue("RECEIPT NUMBER");

			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(style3);
			cell1.setCellValue("RECEIPT DATE");

			cell1 = row2.createCell((short) 4);
			cell1.setCellStyle(style3);
			cell1.setCellValue("CHEQUE NUMBER");

			cell1 = row2.createCell((short) 5);
			cell1.setCellStyle(style3);
			cell1.setCellValue("CHEQUE DATE");

			cell1 = row2.createCell((short) 6);
			cell1.setCellStyle(style3);
			cell1.setCellValue("TC AMOUNT");

			cell1 = row2.createCell((short) 7);
			cell1.setCellStyle(style3);
			cell1.setCellValue("BC AMOUNT");
			
//			cell1 = row2.createCell((short) 10);
//			cell1.setCellStyle(style3);
//			cell1.setCellValue("POL");
//			
//			cell1 = row2.createCell((short) 11);
//			cell1.setCellStyle(style3);
//			cell1.setCellValue("POD");
//			
//			cell1 = row2.createCell((short) 12);
//			cell1.setCellStyle(style3);
//			cell1.setCellValue("VOYAGE");
//			
//			cell1 = row2.createCell((short) 13);
//			cell1.setCellStyle(style3);
//			cell1.setCellValue("SAILING DT");
			
			cell1 = row2.createCell((short) 8);
			cell1.setCellStyle(style3);
			cell1.setCellValue("POSTED BY");

			// for image inserting in excel

			InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = sheet.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			//XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			//my_picture.resize();
			//my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);
			// for image inserting in excel end

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsAg(XSSFWorkbook workbook, XSSFSheet sheet, List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList) {
		int record = 3, sno = 1;
		try {

			for (AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj : AccountSettledInvoiceReportBeanList) {

				Row row1 = sheet.createRow(record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getMloCode());
//
//				cell1 = row1.createCell((short) 2);
//				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getDocNo());
//
//				cell1 = row1.createCell((short) 3);
//				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getDocDate());

				cell1 = row1.createCell((short) 2);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getRecNo());

				cell1 = row1.createCell((short) 3);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getRecDt());

				cell1 = row1.createCell((short) 4);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getChqNo());

				cell1 = row1.createCell((short) 5);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getChqDt());

				cell1 = row1.createCell((short) 6);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getLocalAmt().toString()));

				cell1 = row1.createCell((short) 7);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getUsdAmt().toString()));
				
//				cell1 = row1.createCell((short) 10);
//				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPol());
//				
//				cell1 = row1.createCell((short) 11);
//				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPod());
//				
//				cell1 = row1.createCell((short) 12);
//				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getVoyage());
//				
//				cell1 = row1.createCell((short) 13);
//				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getSailingDate());
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPostedName());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcelAg(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/AgentCollection.xlsx";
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

	
	
	
	@RequestMapping(value = "/getAccountSettledPayerReport", method = RequestMethod.POST)
	public @ResponseBody AccountSettledInvoiceResultBean getAccountSettledInvoiceReport1(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean1) {
		List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList = new ArrayList<>();
		AccountSettledInvoiceResultBean objAccountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();
		try {
			try {
				AccountSettledInvoiceReportBeanList = accountSettledInvoiceService.getAccountSettledInvoiceReport1(AccountSettledInvoiceReportBean1);
				objAccountSettledInvoiceResultBean.setAccountSettledInvoiceList(AccountSettledInvoiceReportBeanList);
				objAccountSettledInvoiceResultBean.setSuccess(true);
			} catch (Exception e) {
				objAccountSettledInvoiceResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objAccountSettledInvoiceResultBean;
	}
	
	
	
	
	@RequestMapping(value = "/excelExport1")
	public @ResponseBody AccountSettledInvoiceResultBean getExcelExportList1(
			@RequestBody AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean1, HttpServletRequest request1, HttpServletResponse response1)
					throws CustomException {
		AccountSettledInvoiceResultBean accountSettledInvoiceResultBean = new AccountSettledInvoiceResultBean();

		try {
			System.out.println("Account Settled Invoice Payer Wise - report excel");
			String companyCode=AccountSettledInvoiceReportBean1.getCompanyCode();
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj = new AccountSettledInvoiceReportBean();
			String imgPath = request1.getServletContext().getRealPath("/MARSALINER/img");

			excellExportPayer(accountSettledInvoiceService.getAccountSettledInvoiceReport1(AccountSettledInvoiceReportBean1),
					AccountSettledInvoiceReportBeanObj, ConfigurationProps.exportFilesPath, imgPath,companyCode);
			accountSettledInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return accountSettledInvoiceResultBean;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	public void excellExportPayer(List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList,
			AccountSettledInvoiceReportBean AccountSettledInvoiceReportBean, String filePath, String imgPath, String companyCode) {

		try {

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFSheet sheet = wb.createSheet("Account Settled Invoices PayerWise");
			sheet.setZoom(4, 5);
			sheet.setFitToPage(true);
			sheet.createFreezePane(0, 3);

			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");

			Font font1 = wb.createFont();
			XSSFCellStyle style1 = wb.createCellStyle();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial Black");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font1).setColor(color_red);
			font1.setUnderline(XSSFFont.U_SINGLE);
			style1.setWrapText(true);
			style1.setFont(font1);
			style1.setAlignment(CellStyle.ALIGN_CENTER);

			XSSFCellStyle style2 = wb.createCellStyle();
			style2.setAlignment(CellStyle.ALIGN_RIGHT);
			style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			XSSFCellStyle style3 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial Black");
			font3.setUnderline(XSSFFont.U_SINGLE);
			((XSSFFont) font3).setColor(color_red);
			style3.setFont(font3);
			style3.setWrapText(true);
			style3.setAlignment(CellStyle.ALIGN_CENTER);
			
			List<Map<String, Object>> lvaues = accountSettledInvoiceService.getCompanyFullName(companyCode);
			Row row = sheet.createRow((short) 0);
			Cell cell = row.createCell((short) 0);
			cell.setCellStyle(style1);
			for (Map<String, Object> values : lvaues) {
				cell.setCellValue(values.get("company_name").toString());
			}
			//cell.setCellValue("SIMATECH SHIPPING AND FORWARDING LLC");
			//cell.setCellValue("SIMATECH SHIPPING AND FORWARDING LLC");
			sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 5));

			// set main header
			setExcelMainHeader1(wb, sheet, style1, style2, style3, imgPath);

			// set Data
			setExcelRows1(wb, sheet, AccountSettledInvoiceReportBeanList,style2);

			for (int colIndex = 0; colIndex < 30; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}
			// export excell
			writeExcel1(wb, filePath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				AccountSettledInvoiceReportBean beanLog = new AccountSettledInvoiceReportBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0297","","PAYER WISE - EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}

	public void setExcelMainHeader1(XSSFWorkbook wb, XSSFSheet sheet, XSSFCellStyle style1, XSSFCellStyle style2, XSSFCellStyle style3, String imgPath)
			throws IOException {
		try {

			Row row1 = sheet.createRow((short) 1);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(style2);
			cell1.setCellValue("Account Receivables - Settled Invoice Payer Wise List");
			sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 0, (short) 5));

			Row row2 = sheet.createRow((short) 2);

			Cell cell3 = row2.createCell((short) 0);
			cell3.setCellStyle(style3);
			cell3.setCellValue("SL NO");

			cell3 = row2.createCell((short) 1);
			cell3.setCellStyle(style3);
			cell3.setCellValue("PAYER CODE");

			cell1 = row2.createCell((short) 2);
			cell1.setCellStyle(style3);
			cell1.setCellValue("PAYER NAME");

			
			cell1 = row2.createCell((short) 3);
			cell1.setCellStyle(style3);
			cell1.setCellValue("BC AMOUNT");

			

			// for image inserting in excel

			InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = sheet.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			//XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			//my_picture.resize();
			//my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);
			// for image inserting in excel end

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows1(XSSFWorkbook workbook, XSSFSheet sheet, List<AccountSettledInvoiceReportBean> AccountSettledInvoiceReportBeanList, XSSFCellStyle style2) {
		int record = 3, sno = 1;
		try {

			for (AccountSettledInvoiceReportBean AccountSettledInvoiceReportBeanObj : AccountSettledInvoiceReportBeanList) {

				Row row1 = sheet.createRow(record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue(sno++);

				cell1 = row1.createCell((short) 1);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getPayerCode());

				cell1 = row1.createCell((short) 2);
				cell1.setCellValue(AccountSettledInvoiceReportBeanObj.getMloName());


				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(style2);
				cell1.setCellValue(Double.parseDouble(AccountSettledInvoiceReportBeanObj.getUsdAmt().toString()));


			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel1(XSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/AccountSettledPayerWise.xlsx";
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
	
	
	
	
	
	
	
	
	
}