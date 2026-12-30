package com.feedertech.finance.offinvoice;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.expresssync.ExpressAutoSync;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/offinvoice")
public class OffInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(OffInvoiceController.class);

	@Autowired
	private OffInvoiceService offInvoiceService;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	private ExpressAutoSync expressAutoSync;
	
	@RequestMapping("/list")
	public @ResponseBody InvoiceResultBean getInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoiceBean(offInvoiceService.getInvoiceList(limit, offset));
		invoiceResultBean.setVesselList(offInvoiceService.getVesselList());
		invoiceResultBean.setCustomerList(offInvoiceService.getCustomerList());
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3428", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}

	@RequestMapping("/print")
	public ModelAndView printInvoice(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		if (selectedDropDown.equals("both")) {
			obj = new ModelAndView("finance/invoice/printInvoice");
		} else if (selectedDropDown.equals("usd")) {
			obj = new ModelAndView("finance/invoice/printInvoiceUsd");
		} else if (selectedDropDown.equals("local")) {
			obj = new ModelAndView("finance/invoice/printInvoiceLocal");
		}

		String payerForIndiaBankDetails = offInvoiceService.checkPayerForIndiaBankDetails(invoice);
		System.out.println("payerForIndiaBankDetails");
		System.out.println(payerForIndiaBankDetails);
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(offInvoiceService.printInvoice(invoice, compLoc));
		invoiceResultBean.setSearchList(offInvoiceService.printInvoiceList(invoice));
		invoiceResultBean.setBillOfLading(offInvoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setSlotmessageList(offInvoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
		invoiceResultBean.setSuccess(true);
		obj.addObject("masterList", invoiceResultBean.getInvoice());
		obj.addObject("middleList", invoiceResultBean.getSearchList());
		obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
		obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
		obj.addObject("payerIndia", payerForIndiaBankDetails);
		return obj;
	}

	@RequestMapping("/getCompany")
	public @ResponseBody InvoiceBean getCompany() throws CustomException {
		InvoiceBean inCompany = null;
		try {
			inCompany = offInvoiceService.getCompany();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return inCompany;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody InvoiceBean getVessel() throws CustomException {
		// List invessel = new ArrayList();
		InvoiceBean invessel = null;
		try {
			invessel = offInvoiceService.getVessel();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invessel;
	}

	@RequestMapping(value = "/getVoyage", method = RequestMethod.POST)
	public @ResponseBody InvoiceBean getVoyage(@RequestBody String vesselid) throws CustomException {
		InvoiceBean voyageBean = null;
		try {
			voyageBean = offInvoiceService.getVoyage(vesselid);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageBean;
	}

	@RequestMapping("/getVoyageService")
	public @ResponseBody InvoiceBean getVoyageService(@RequestBody String voyageNo) throws CustomException {
		InvoiceBean serviceList = null;

		try {
			serviceList = offInvoiceService.getVoyageService(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return serviceList;
	}

	@RequestMapping("/getPort")
	public @ResponseBody InvoiceBean getPort(@RequestBody String voyageNo) throws CustomException {
		InvoiceBean portList = null;
		try {
			portList = offInvoiceService.getPort(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/getSlot")
	public @ResponseBody InvoiceBean getSlot(@RequestParam("voyageNo") String voyageNo, @RequestParam("port") String port) throws CustomException {
		InvoiceBean slotList = null;
		try {
			slotList = offInvoiceService.getSlot(voyageNo, port);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return slotList;
	}

	@RequestMapping("/getMlo")
	public @ResponseBody InvoiceBean getMlo(@RequestParam("voyageNo") String voyageNo, @RequestParam("port") String port,
			@RequestParam("slot") String slot) throws CustomException {
		InvoiceBean mloList = null;
		try {
			mloList = offInvoiceService.getMlo(voyageNo, port, slot);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return mloList;
	}

	@RequestMapping("/getBlno")
	public @ResponseBody InvoiceBean getBlno(@RequestParam("voyageNo") String voyageNo, @RequestParam("port") String port,
			@RequestParam("slot") String slot, @RequestParam("mlo") String mlo) throws CustomException {
		InvoiceBean blnoList = null;
		try {
			blnoList = offInvoiceService.getBlno(voyageNo, port, slot, mlo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return blnoList;
	}

	@RequestMapping("/changeBlgetPort")
	public @ResponseBody List changeBlgetPort(@RequestBody String blNo) throws CustomException {
		List chgBl = new ArrayList();
		try {
			chgBl = offInvoiceService.changeBlgetPort(blNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return chgBl;
	}

	@RequestMapping("/changeBlNogetPort")
	public @ResponseBody InvoiceBean changeBlNogetPort(@RequestBody String blNo) throws CustomException {

		InvoiceBean chgBlNo = null;
		try {
			chgBlNo = offInvoiceService.changeBlNogetPort(blNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return chgBlNo;
	}

	@RequestMapping("/changeQuoNo")
	public @ResponseBody List changeQuoNo(@RequestParam("quotation") String quotationNo, @RequestParam("blno") String blno,
			@RequestParam("slot") String slot) throws CustomException {
		List chgQuoNo = new ArrayList();
		try {
			chgQuoNo = offInvoiceService.changeQuoNo(quotationNo, blno, slot);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return chgQuoNo;
	}

	@RequestMapping("/getTableHeading")
	public @ResponseBody InvoiceResultBean getTableHeading() throws CustomException {
		InvoiceResultBean serviceList = null;

		try {
			serviceList = offInvoiceService.getTableHeading();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return serviceList;
	}

	@RequestMapping("/getTableValue")
	public @ResponseBody List getTableValue(@RequestParam("quotation") String quotationNo, @RequestParam("blno") String blno,
			@RequestParam("pol") String pol, @RequestParam("pod") String pod) throws CustomException {
		List chgQuoNo = new ArrayList();
		try {
			chgQuoNo = offInvoiceService.getTableValue(quotationNo, blno, pol, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return chgQuoNo;
	}

	@RequestMapping("/saveInvoice")
	public @ResponseBody InvoiceResultBean saveInvoice(@RequestBody InvoiceBean objInvoiceBean) throws CustomException {
		InvoiceResultBean objSavInvcBean = new InvoiceResultBean();

		String altMsg = "";
		int count = 0;
		double total = 0;
		double grandTotal = 0;
		int slNo = 1;
		boolean flag = false;
		boolean flagBl = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String invoice = offInvoiceService.invoiceNo(objInvoiceBean.getCompanyName(), objInvoiceBean.getYear());
			objInvoiceBean.setInvoiceNo(invoice);

			List addList = getTableValue(objInvoiceBean.getQuotationNo(), objInvoiceBean.getBlno(), objInvoiceBean.getPol(), objInvoiceBean.getPod());
			Iterator ite = addList.iterator();
			while (ite.hasNext()) {
				InvoiceBean invoiceList = (InvoiceBean) ite.next();

				if ("SC0001".equals(invoiceList.getSurChrgId())) {
					ArrayList ratelist = (ArrayList) invoiceList.getRateList();
					int size = ratelist.size();
					for (int i = 0; i < size; i++) {
						int qty = Integer.parseInt(ratelist.get(i).toString());
						float rate = Float.parseFloat(ratelist.get(++i).toString());
						if (qty > 0) {
							if (rate == 0) {
								flag = true;
								break;
							}
						}
					}
				}
				if ("true".equals(invoiceList.getSelect())) {

					total = invoiceList.getTotal();
					grandTotal = grandTotal + total;

				}

				count++;
			}

			flagBl = offInvoiceService.checkBL(objInvoiceBean.getBlno());
			if (grandTotal > 0 && !flag && !flagBl) {
				offInvoiceService.saveInvoice(objInvoiceBean, grandTotal, userId);

				Iterator it = addList.iterator();

				while (it.hasNext()) {
					InvoiceBean invoiceList = (InvoiceBean) it.next();

					if ("true".equals(invoiceList.getSelect())) {
						invoiceList.setActive(true);
						invoiceList.setSlNo(slNo);
						total = invoiceList.getTotal();
						if (total > 0) {
							offInvoiceService.saveInvoice1(invoiceList, objInvoiceBean);
							slNo++;
						}

					} else {
						invoiceList.setActive(false);
					}
				}
				// offInvoiceService.insertSlotMsg(objInvoiceBean);
				altMsg = "Record saved successfully";
				objSavInvcBean.setMessage(altMsg);
				objSavInvcBean.setSuccess(true);
				// Marsa Express: the saved invoice, lines included, is sent by itself (ExpressAutoSync)
				expressAutoSync.invoiceSaved(invoice, userId);

			} else {
				if (flag) {
					altMsg = "Please check if Ocean freight is defined " + "in Quotation for the containers";
				} else if (flagBl) {
					altMsg = "Invoice generated already for this Bill No!";
				} else {
					altMsg = "Grand total should be greater than zero. " + "Record cannot be saved.";
				}
				objSavInvcBean.setMessage(altMsg);
				objSavInvcBean.setSuccess(false);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSavInvcBean;
	}

	@RequestMapping(value = "/searchInvoiceDtl", method = RequestMethod.POST)
	public @ResponseBody InvoiceResultBean searchInvoiceDtl(@RequestBody InvoiceBean invoiceBean) throws Exception {
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoiceBean(offInvoiceService.searchInvoiceDtl(invoiceBean));
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3428", "", "SEARCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}

	@RequestMapping("/sendMail")
	public ModelAndView sendMail(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String[] emailIds = null;
		String attach_file_format;

		String compLoc = userDetails.getCompanyCode();

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(offInvoiceService.printInvoice(invoice, compLoc));
		invoiceResultBean.setSearchList(offInvoiceService.printInvoiceList(invoice));

		invoiceResultBean.setSuccess(true);

		File fc = null;
		String path = ConfigurationProps.exportFilesPath;
		Email email = null;
		attach_file_format = "EDI";

		if ("HTML".equals(attach_file_format)) {

			path = path + "\\" + invoiceResultBean.getInvoice().getVoyage() + "\\" + invoiceResultBean.getInvoice().getVoyageIdwithhdr() + "\\"
					+ invoice + "Both.html";
		} else if ("EDI".equals(attach_file_format)) {

			path = path + "\\" + invoiceResultBean.getInvoice().getVoyage() + "\\" + invoiceResultBean.getInvoice().getCustomer().trim();
		} else if ("PDF".equals(attach_file_format)) {

			if (selectedDropDown.equals("both")) {
				path = path + "\\" + invoiceResultBean.getInvoice().getVoyage() + "\\" + invoiceResultBean.getInvoice().getCustomer().trim() + "\\"
						+ invoice + "Both.pdf";
			} else if (selectedDropDown.equals("usd")) {
				path = path + "\\" + invoiceResultBean.getInvoice().getVoyage() + "\\" + invoiceResultBean.getInvoice().getCustomer().trim() + "\\"
						+ invoice + "USD.pdf";
			} else if (selectedDropDown.equals("local")) {
				path = path + "\\" + invoiceResultBean.getInvoice().getVoyage() + "\\" + invoiceResultBean.getInvoice().getCustomer().trim() + "\\"
						+ invoice + "Local.pdf";
			}
		}

		fc = new File(path);
		BufferedWriter fileOut = null;

		if ("HTML".equals(attach_file_format)) {
			offInvoiceService.GeneratedHTMLFormat(invoice, compLoc);

			fileOut = new BufferedWriter(new FileWriter(path, false));

			fileOut.close();

		} else if ("EDI".equals(attach_file_format)) {
			offInvoiceService.GeneratedEDIformat(invoice, path);
			path = path + "/" + invoice + ".edi";
			// fileOut = new BufferedWriter(new FileWriter(path, false));

			// fileOut.close();

		} else if ("PDF".equals(attach_file_format)) {

			offInvoiceService.sendMailPDF(invoice, compLoc, selectedDropDown);

		}

		// String userMailId
		// =offInvoiceService.getUserMailId(userDetails.getUserId(), "user");
		String userMailId = "support@paragondynamics.in";

		// String payerMailId =
		// offInvoiceService.getUserMailId(invoiceResultBean.getInvoice().getCustomer(),"payer");
		String payerMailId = "ilsmuthu@gmail.com";
		Calendar calendar = Calendar.getInstance();
		String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		String year = String.valueOf(calendar.get(Calendar.YEAR));
		String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
		if (Integer.parseInt(month) < 9) {
			month = "0" + month;
		}
		if (Integer.parseInt(day) < 9) {
			day = "0" + day;
		}

		String currentdate = year + "" + month + "" + day;

		if (!payerMailId.isEmpty()) {

			payerMailId = payerMailId + "," + userMailId;

			emailIds = payerMailId.split(",");
			email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(emailIds);

		}

		if ("EDI".equals(attach_file_format)) {

			email.setSubject("AESIM-" + currentdate + "Voyage :" + invoiceResultBean.getInvoice().getVoyage());

			email.setBodyText("Invoice NO:" + invoice + "\nInvoice details :");
		} else {

			email.setSubject("Invoice NO:" + invoice + "Voyage :" + invoiceResultBean.getInvoice().getVoyage());
			email.setBodyText("Invoice details :");
			
			//email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage() + " - Resending");
			//email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
		}

		if (!"".equals(userMailId) && !"".equals(emailIds)) {
			try {

				offInvoiceService.mailSend(email, path);
			} catch (MailAuthenticationException e) {

				e.printStackTrace();

			}

		}

		return null;

	}

	@RequestMapping("/singleInvoiceView")
	public @ResponseBody InvoiceResultBean viewInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(offInvoiceService.printInvoice(invoiceNo, compLoc));
		invoiceResultBean.setSearchList(offInvoiceService.printInvoiceList(invoiceNo));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}

	@RequestMapping("/singleInvoiceViewNew")
	public @ResponseBody InvoiceResultBean viewInvoiceNew(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(offInvoiceService.printInvoiceNew(invoiceNo, compLoc));
		invoiceResultBean.setSearchList(offInvoiceService.printInvoiceListNew(invoiceNo));
		invoiceResultBean.setMissingContainerList(offInvoiceService.getMissingContainerList(invoiceNo));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}

	@RequestMapping("/delete")
	public @ResponseBody InvoiceResultBean deleteInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(offInvoiceService.delete(invoiceNo));
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;

	}

}
