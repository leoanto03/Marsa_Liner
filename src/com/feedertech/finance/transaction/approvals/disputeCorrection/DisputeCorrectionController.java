package com.feedertech.finance.transaction.approvals.disputeCorrection;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@RestController
@RequestMapping(value = "app/dispute")
public class DisputeCorrectionController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageClosingController.class);

	@Autowired
	private DisputeCorrectionService objSoaCustomerService;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getlist")
	public DisputeCorrectionResultBean getSoaCustomerList() throws Exception {
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		objSoaCustomerResultBean.setSoaCustomerList(objSoaCustomerService.getList());
		objSoaCustomerResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3538", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/sendMail", method = RequestMethod.POST)
	public @ResponseBody DisputeCorrectionResultBean sendSOA(@RequestBody DisputeCorrectionBean objChequeDepositCollectionBean,HttpServletRequest request, HttpServletResponse response) {
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = objSoaCustomerService.bulkMailcheck(objChequeDepositCollectionBean,request,response);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/replyMail", method = RequestMethod.POST)
	public @ResponseBody DisputeCorrectionResultBean replyMail(@RequestBody DisputeCorrectionBean objChequeDepositCollectionBean) {
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = objSoaCustomerService.replyMail(objChequeDepositCollectionBean);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody DisputeCorrectionResultBean save(@RequestBody DisputeCorrectionBean objChequeDepositCollectionBean) {
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		boolean isSuccess = false;
		try {

			objSoaCustomerResultBean = objSoaCustomerService.save(objChequeDepositCollectionBean);
		//	objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody DisputeCorrectionResultBean update(@RequestBody DisputeCorrectionBean objChequeDepositCollectionBean) {
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = objSoaCustomerService.update(objChequeDepositCollectionBean);
			objSoaCustomerResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSoaCustomerResultBean;
	}

	@RequestMapping("/searchByFilter")
	public @ResponseBody DisputeCorrectionResultBean searchByFilter(@RequestBody DisputeCorrectionBean objPaymentInformationBean) throws CustomException, InterruptedException {
		DisputeCorrectionResultBean res = new DisputeCorrectionResultBean();
		try {
			res.setLsearchList(objSoaCustomerService.searchByFilter(objPaymentInformationBean));
			res.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3538", "", "SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return res;
	}

	@RequestMapping("/edit")
	public @ResponseBody DisputeCorrectionBean editAccountHeadValues(@RequestBody String disputeId) throws CustomException {
		DisputeCorrectionBean objAccountHeadMasterBean = new DisputeCorrectionBean();
		try {
			objAccountHeadMasterBean = objSoaCustomerService.getAccountHeadValues(disputeId);
			objAccountHeadMasterBean.setEdit(true);
		} catch (Exception e) {
			objAccountHeadMasterBean.setEdit(false);
			throw new CustomException();
		}
		return objAccountHeadMasterBean;
	}

	@RequestMapping("/cnrequest")
	public @ResponseBody DisputeCorrectionBean cnrequest(@RequestBody String disputeId) throws CustomException {
		DisputeCorrectionBean objAccountHeadMasterBean = new DisputeCorrectionBean();
		try {
			objAccountHeadMasterBean = objSoaCustomerService.cnrequest(disputeId);
		} catch (Exception e) {
			objAccountHeadMasterBean.setEdit(false);
			throw new CustomException();
		}
		return objAccountHeadMasterBean;
	}

	@RequestMapping("/getCompanyList")
	public List<SelectivityBean> getCompanyList() throws Exception {

		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = objSoaCustomerService.getCompanyList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lCompanyList;
	}

	@RequestMapping("/getPaymentCentreList")
	public List<SelectivityBean> getPaymentCentreList() throws Exception {

		List<SelectivityBean> lPaymentCentreList = new ArrayList<>();
		try {
			lPaymentCentreList = objSoaCustomerService.getPaymentCentreList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPaymentCentreList;
	}

	@RequestMapping(value = "/exportSOACustomerReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOACustomerReport(@RequestBody DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOACustomerReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	// Export Consolidated Excel if company wise
	@RequestMapping(value = "/exportSOAconsolidatedReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReport(@RequestBody DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReport(ConfigurationProps.exportFilesPath, objSOACustomerBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	/*
	 * @RequestMapping(value = "/getSOACustomerDtlReport", method =
	 * RequestMethod.POST) public @ResponseBody DisputeCorrectionResultBean
	 * getSOACustomerDtlReport(@RequestBody DisputeCorrectionBean
	 * objSOACustomerBean) { List<SelectivityBean> lsoaCustomerDtlList = new
	 * ArrayList<DisputeCorrectionBean>(); DisputeCorrectionResultBean
	 * objSoaCustomerResultBean = new DisputeCorrectionResultBean(); try { try {
	 * lsoaCustomerDtlList =
	 * objSoaCustomerService.getSOACustomerDtlReport(objSOACustomerBean);
	 * objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
	 * objSoaCustomerResultBean.setSuccess(true); } catch (Exception e) {
	 * objSoaCustomerResultBean.setSuccess(false); throw new CustomException();
	 * }
	 * 
	 * } catch (Exception e) { }
	 * 
	 * return objSoaCustomerResultBean; }
	 */

	// Consolidated if company wise with invoice amount
	@RequestMapping(value = "/getSOAConsolidatedReport", method = RequestMethod.GET)
	public @ResponseBody List<SelectivityBean> getSOAConsolidatedReport(@RequestParam String vocuherType,@RequestParam String invNo) {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReport(vocuherType,invNo);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}

	@RequestMapping(value = "/departmentList")
	public @ResponseBody List<SelectivityBean> departmentList() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.departmentList();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}

	@RequestMapping(value = "/departmentListforCNReq")
	public @ResponseBody List<SelectivityBean> departmentListforCNReq() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.departmentListforCNReq();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}

	@RequestMapping(value = "/createdByList")
	public @ResponseBody List<SelectivityBean> createdByList() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.createdByList();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}

	@RequestMapping(value = "/assigneeList")
	public @ResponseBody List<SelectivityBean> assigneeList() {
		List<SelectivityBean> lsoaCustomerDtlList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.assigneeList();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lsoaCustomerDtlList;
	}
	
	@RequestMapping(value = "/caNumList")
	public @ResponseBody List<SelectivityBean> caNumList() {
		List<SelectivityBean> CanumList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				CanumList = objSoaCustomerService.caNumList();
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return CanumList;
	}
	

	@RequestMapping(value = "/getDisputedList")
	public @ResponseBody DisputeCorrectionResultBean getSOAConsolidatedReportPaymentCentre(@RequestParam String invoiceNumber, String invoiceType) {
		List<DisputeCorrectionBean> lsoaCustomerDtlList = new ArrayList<>();
		DisputeCorrectionResultBean objSoaCustomerResultBean = new DisputeCorrectionResultBean();
		try {
			try {
				lsoaCustomerDtlList = objSoaCustomerService.getSOAConsolidatedReportPaymentCentre(invoiceNumber, invoiceType);
				objSoaCustomerResultBean.setlCustomerReportList(lsoaCustomerDtlList);
				objSoaCustomerResultBean.setSuccess(true);
			} catch (Exception e) {
				objSoaCustomerResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objSoaCustomerResultBean;
	}

	/*
	 * @RequestMapping(value = "/getSOAConsolidatedReportIws", method =
	 * RequestMethod.POST) public @ResponseBody DisputeCorrectionResultBean
	 * getSOAConsolidatedReportIws(@RequestBody DisputeCorrectionBean
	 * objSOACustomerBean) { List<DisputeCorrectionBean> lsoaCustomerDtlList =
	 * new ArrayList<DisputeCorrectionBean>(); DisputeCorrectionResultBean
	 * objSoaCustomerResultBean = new DisputeCorrectionResultBean(); try { try {
	 * lsoaCustomerDtlList =
	 * objSoaCustomerService.getSOAConsolidatedReportIws(objSOACustomerBean);
	 * objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
	 * objSoaCustomerResultBean.setSuccess(true); } catch (Exception e) {
	 * objSoaCustomerResultBean.setSuccess(false); throw new CustomException();
	 * }
	 * 
	 * } catch (Exception e) { }
	 * 
	 * return objSoaCustomerResultBean; }
	 */

	/*
	 * @RequestMapping(value = "/getSOAConsolidatedReportPaymentCentreIws",
	 * method = RequestMethod.POST) public @ResponseBody
	 * DisputeCorrectionResultBean
	 * getSOAConsolidatedReportPaymentCentreIws(@RequestBody
	 * DisputeCorrectionBean objSOACustomerBean) { List<DisputeCorrectionBean>
	 * lsoaCustomerDtlList = new ArrayList<DisputeCorrectionBean>();
	 * DisputeCorrectionResultBean objSoaCustomerResultBean = new
	 * DisputeCorrectionResultBean(); try { try { lsoaCustomerDtlList =
	 * objSoaCustomerService
	 * .getSOAConsolidatedReportPaymentCentreIws(objSOACustomerBean);
	 * objSoaCustomerResultBean.setlCustomerDtlReportList(lsoaCustomerDtlList);
	 * objSoaCustomerResultBean.setSuccess(true); } catch (Exception e) {
	 * objSoaCustomerResultBean.setSuccess(false); throw new CustomException();
	 * }
	 * 
	 * } catch (Exception e) { }
	 * 
	 * return objSoaCustomerResultBean; }
	 */
	// Export Consolidated Excel if payment center
	@RequestMapping(value = "/exportSOAconsolidatedReportPaymentCentre", method = RequestMethod.POST)
	public @ResponseBody boolean exportSOAconsolidatedReportPaymentCentre(@RequestBody DisputeCorrectionBean objSOACustomerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = objSoaCustomerService.exportSOAconsolidatedReportPaymentCentre(ConfigurationProps.exportFilesPath, objSOACustomerBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/generateExcelNew")
	public @ResponseBody boolean exportExcelNew(@RequestParam String status, @RequestParam String department, String createdBy) {
		DisputeCorrectionResultBean disputeCorrectionResultBean = new DisputeCorrectionResultBean();

		boolean isSuccess = false;
		try {
			List<DisputeCorrectionBean> objSoaCustomerList = new ArrayList<>();

			isSuccess = excellexportNew(ConfigurationProps.exportFilesPath, status, department, createdBy);
			// isSuccess =
			// excellexportNew(objGeneralInvoiceService.getInvoiceReport(invoiceBean),
			// ConfigurationProps.exportFilesPath);
			disputeCorrectionResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3538", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}

	public boolean excellexportNew(String sFilePath, String status, String department, String createdBy) {
		
		String Formcode = "F3538";
		String Exporttype=".xlsx";
		String ExportName="DisputeTracker";
		try {
			DisputeCorrectionResultBean res = new DisputeCorrectionResultBean();

			List<DisputeCorrectionBean> LsearchList = objSoaCustomerService.searchByFilter1(status, department, createdBy);

			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			workbook.setCompressTempFiles(true);
			DataFormat format = workbook.createDataFormat();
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
			// my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00")); 
			my_style2.setDataFormat(format.getFormat("#,##0.00;(#,###,###,##0.00);\"-\""));
			

			XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			// my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("VOYAGE CLOSING");
			excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in
														// memory,

			// HSSFSheet excelSheet = workbook.createSheet("General Ledger");

			// set main header
			setExcelMainHeadergi(excelSheet, my_style);

			// set header
			setExcelHeaderBygi(excelSheet, my_style1);

			/*
			 * for (int i = 0; i < 21; i++) { excelSheet.autoSizeColumn(i); }
			 */

			// set Data
			setExcelRowsBygi(workbook, excelSheet, LsearchList, my_style1, my_style2, my_style3);
			String fileName = null;

			fileName = "DisputeTracker";

			writeExcelNew(workbook, sFilePath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			// export excell
			// String sFileUrl = writeExcelNew(workbook, sFilePath);

		} catch (Exception e) {
		}
		return true;
	}

	public void setExcelMainHeadergi(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow(0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell(0);
		cell.setCellValue("Dispute Tracker");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderBygi(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow(2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Dispute Id");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");
			excelSheet.setColumnWidth(1, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Payer");
			excelSheet.setColumnWidth(2, (short) ((30 * 15) / ((double) 1 / 20)));

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Transaction No.");
			excelSheet.setColumnWidth(3, (short) ((30 * 15) / ((double) 1 / 20)));

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Transaction Date");
			excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Total(USD)");
			excelSheet.setColumnWidth(4, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Voyage");
			excelSheet.setColumnWidth(5, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Pol");
			excelSheet.setColumnWidth(6, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Pod");
			excelSheet.setColumnWidth(7, (short) ((30 * 10) / ((double) 1 / 20)));

			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Sailing Date");
			excelSheet.setColumnWidth(8, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell10 = row.createCell(10);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Ageing Days");
			excelSheet.setColumnWidth(9, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell11 = row.createCell(11);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Department");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell12 = row.createCell(12);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Created By");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell13 = row.createCell(13);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Status");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell14 = row.createCell(14);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("Query");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

			Cell cell15 = row.createCell(15);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Remarks");
			excelSheet.setColumnWidth(0, (short) ((30 * 5) / ((double) 1 / 20)));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRowsBygi(SXSSFWorkbook workbook, SXSSFSheet excelSheet, List<DisputeCorrectionBean> LsearchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		try {

			for (DisputeCorrectionBean disputeCorrectionBean : LsearchList) {
				Row row = excelSheet.createRow(record++);
				row.setHeight((short) 350);

				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue((disputeCorrectionBean.getDisputeId()));

				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue((disputeCorrectionBean.getCustomer()));

				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(disputeCorrectionBean.getPayer());

				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(disputeCorrectionBean.getTransactionNo());

				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(disputeCorrectionBean.getTransactionDate());

				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(Double.valueOf(CommonExcelUtils.checkEmptyStringToZero(disputeCorrectionBean.getBcAmount())));

				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(disputeCorrectionBean.getVoyageCode());

				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(disputeCorrectionBean.getPol());

				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(disputeCorrectionBean.getPod());

				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(disputeCorrectionBean.getSailingDate());

				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(disputeCorrectionBean.getAgeInDays());

				if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP016")) {
					disputeCorrectionBean.setDepartment("Billing");
				}

				else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP003")) {
					disputeCorrectionBean.setDepartment("CSR");
				} else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP013")) {
					disputeCorrectionBean.setDepartment("Pricing");
				}

				else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP002")) {
					disputeCorrectionBean.setDepartment("Operation");
				}else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP021")) {
					disputeCorrectionBean.setDepartment("TDR Team");
				}else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP015")) {
					disputeCorrectionBean.setDepartment("Trade Team");
				}else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP022")) {
					disputeCorrectionBean.setDepartment("Tender Team");
				}
				else if (CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()).equalsIgnoreCase("DP023")) {
					disputeCorrectionBean.setDepartment("RED SEA Team");
				}

				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(CommonExcelUtils.checkEmptyString(disputeCorrectionBean.getDepartment()));

				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(disputeCorrectionBean.getCreatedBy());

				if (disputeCorrectionBean.getStatus().equalsIgnoreCase("P")) {
					disputeCorrectionBean.setStatus("Pending");
				}

				else if (disputeCorrectionBean.getStatus().equalsIgnoreCase("c")) {
					disputeCorrectionBean.setStatus("Closed");
				} else {
					disputeCorrectionBean.setStatus("Pending");
				}

				Cell cell14 = row.createCell(13);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(disputeCorrectionBean.getStatus());

				Cell cell15 = row.createCell(14);
				cell15.setCellStyle(my_style2);
				cell15.setCellValue(disputeCorrectionBean.getQuery());

				List<DisputeCorrectionBean> lChqDepoList = new ArrayList<>();

				lChqDepoList = objSoaCustomerService.getViewData(disputeCorrectionBean.getTransactionNo());
				String Remarks ="";
				for (int i = 0; i < lChqDepoList.size(); i++) {
					
					String tempRemarks = "Updated By :"+" "+ lChqDepoList.get(i).getModifiedBy() +" "+lChqDepoList.get(i).getRemarks();
					Remarks+= "\n"+tempRemarks;
				}

				Cell cell16 = row.createCell(15);
				cell16.setCellStyle(my_style2);
				cell16.setCellValue(Remarks);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcelNew(SXSSFWorkbook myWorkBook, String path, String filePathName) {
		String fileName = null;

		if (!filePathName.equals("DisputeTracker")) {
			fileName = path + "/" + "DisputeTracker.xlsx";
		} else {
			fileName = path + "/DisputeTracker.xlsx";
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

	@RequestMapping(value = "/getViewData")
	public @ResponseBody DisputeCorrectionResultBean getViewData(@RequestParam("department") String department) {
		List<DisputeCorrectionBean> lChqDepoList = new ArrayList<>();
		DisputeCorrectionResultBean res = new DisputeCorrectionResultBean();
		try {
			try {
				lChqDepoList = objSoaCustomerService.getViewData(department);
				res.setDepartmentDetailList(lChqDepoList);
				res.setSuccess(true);
			} catch (Exception e) {
				res.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return res;
	}

	@RequestMapping("/saveuploadfile")
	public @ResponseBody QuotationResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("disputeId") String disputeId, HttpServletRequest request) throws CustomException {
		QuotationResultBean objQuotationResultBean= new QuotationResultBean();
		try {
			 
//			String path = ConfigurationProps.exportFilesPath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
//			String filepath = ConfigurationProps.quotationFilesPath+"/"+disbursementId;
			
			

			String filepath = ConfigurationProps.exportFilesPath+"/"+disputeId;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			objSoaCustomerService.insertFiles(disputeId, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
			/*
			String filepath = ConfigurationProps.exportFilesPath;
			String path = filepath+"/"+FileNameUtil.sanitize(file.getOriginalFilename());
			

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			objSoaCustomerService.insertFiles(disputeId, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);*/
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
}
