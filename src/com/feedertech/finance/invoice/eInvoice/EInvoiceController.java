package com.feedertech.finance.invoice.eInvoice;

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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterDTOBean;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterResultBean;
import com.feedertech.finance.controlscreen.vendormaster.VendorMasterService;
import com.feedertech.finance.creditnote.CreditNoteResultBean;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Controller
@RequestMapping(value = "app/einvoice")
public class EInvoiceController {

	@Autowired
	private EInvoiceService lEInvoiceService;

	@RequestMapping("/vendorlist")
	public @ResponseBody List getVendorlist() {
		List alresult = new ArrayList();
		try {
			alresult = lEInvoiceService.getVendorlist();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alresult;
	}

	@RequestMapping("/payerlist")
	public @ResponseBody List getPayerlist() {
		List alresult = new ArrayList();
		try {
			alresult = lEInvoiceService.getPayerlist();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alresult;
	}

	@RequestMapping("/dropDownList")
	public @ResponseBody VendorMasterResultBean getDropDownList() throws CustomException {
		List lCountryCodeList = new ArrayList();
		VendorMasterResultBean ojVendorMasterResultBean = new VendorMasterResultBean();
		try {
			lCountryCodeList = lEInvoiceService.getCountryCodeList();

			ojVendorMasterResultBean.setListCountryCodeList(lCountryCodeList);

		} catch (Exception e) {
			e.printStackTrace();

		}

		return ojVendorMasterResultBean;
	}

	@RequestMapping(value = "/EditList")
	public @ResponseBody EInvoiceResultBean getEditValues(@RequestParam("vendorCode") String vendorCode)
			throws CustomException {
		EInvoiceResultBean ojVendorMasterResultBean = new EInvoiceResultBean();

		try {
			ojVendorMasterResultBean.setObjEInvoiceBean(lEInvoiceService.sgetEditVendorList(vendorCode));
		} catch (Exception e) {
			e.printStackTrace();

		}

		return ojVendorMasterResultBean;
	}

	@RequestMapping("/updateVendor")
	public @ResponseBody EInvoiceResultBean updateVendor(@RequestBody EInvoiceBean iEInvoiceBean) {
		EInvoiceResultBean rsltBean = new EInvoiceResultBean();
		boolean isSuccess = false;
		rsltBean.setSuccess(false);
		try {
			rsltBean = lEInvoiceService.updateVendor(iEInvoiceBean);
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return rsltBean;
	}
	
	@RequestMapping(value = "/EditPayerList")
	public @ResponseBody EInvoiceResultBean getEditPayerValues(@RequestParam("customerCode") String payer)
			throws CustomException {
		EInvoiceResultBean ojVendorMasterResultBean = new EInvoiceResultBean();

		try {
			ojVendorMasterResultBean.setObjEInvoiceBean(lEInvoiceService.getEditPayerValues(payer));
		} catch (Exception e) {
			e.printStackTrace();

		}

		return ojVendorMasterResultBean;
	}
	

	@RequestMapping("/updatePayer")
	public @ResponseBody EInvoiceResultBean updatePayer(@RequestBody EInvoiceBean iEInvoiceBean) {
		EInvoiceResultBean rsltBean = new EInvoiceResultBean();
		boolean isSuccess = false;
		rsltBean.setSuccess(false);
		try {
			rsltBean = lEInvoiceService.updatePayer(iEInvoiceBean);
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return rsltBean;
	}
	
	@RequestMapping("/getDocumentDetailsAPIService")
	public @ResponseBody EInvoiceResultBean getDocumentDetailsAPIService() throws CustomException {
		EInvoiceResultBean bean = new EInvoiceResultBean();
		try {
			bean = lEInvoiceService.getDocumentDetailsAPIService();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
}