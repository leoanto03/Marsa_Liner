package com.feedertech.finance.invoice;

import java.io.BufferedWriter;
import java.io.CharArrayWriter;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.expresssync.ExpressAutoSync;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "/app/invoice")
public class InvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceController.class);

	@Autowired
	private InvoiceService invoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	private ExpressAutoSync expressAutoSync;
	

	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@RequestMapping("/list")
	public @ResponseBody InvoiceResultBean getInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.getInvoiceList(limit, offset, userId));
		invoiceResultBean.setVesselList(invoiceService.getVesselList());
		invoiceResultBean.setCustomerList(invoiceService.getCustomerList());
		invoiceResultBean.setPayerList(invoiceService.getpayerList());
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F0011", "", "LIST");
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
		boolean ssi = false;
		if (selectedDropDown.equals("both")) {
			obj = new ModelAndView("finance/invoice/printInvoice");
		} else if (selectedDropDown.equals("usd")) {
			obj = new ModelAndView("finance/invoice/printInvoiceUsd");
		} else if (selectedDropDown.equals("local")) {
			obj = new ModelAndView("finance/invoice/printInvoiceLocal");
		} else if (selectedDropDown.equals("bothAED")) {
			obj = new ModelAndView("finance/invoice/printInvoiceVAT");
		}
		
		String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetails(invoice);
//		System.out.println("payerForIndiaBankDetails");
//		System.out.println(payerForIndiaBankDetails);
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));
		invoiceResultBean.setBillOfLading(invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setPrintBLListDyn(invoiceService.printBL(invoiceResultBean.getInvoice(), "BL"));
		ssi = invoiceService.ssiinvoice(invoice);
		invoiceResultBean.setSlotmessageList(invoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
		invoiceResultBean.setSuccess(true);
		boolean polagent = false;

		InvoiceIssuerProfile issuerProfile = addInvoiceIssuerProfile(obj, invoice);
		if (("NSICT".equals(invoiceResultBean.getInvoice().getPol())|| "INMUN".equals(invoiceResultBean.getBillOfLading().getPol()))
			     && issuerProfile.isAgentProfile()) {
			
			polagent = true;

			}

		obj.addObject("masterList", invoiceResultBean.getInvoice());
		obj.addObject("middleList", invoiceResultBean.getSearchList());
		obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
		obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
		obj.addObject("printBLList", invoiceResultBean.getPrintBLListDyn());
		obj.addObject("ssiinvoice", ssi);
		obj.addObject("payerIndia", payerForIndiaBankDetails);
		obj.addObject("polagent", polagent);
		obj.addObject("creatorEmail", invoiceService.getInvoiceCreatorEmail(invoice));
		return obj;
	}
	
	// Test endpoint: render the print JSP to a PDF via headless Chrome and stream it inline.
	// Same template the on-screen print uses, so the layout is maintained in one place.
	// No mail impact. Try: /app/invoice/printPdf?invoiceno=MOS2600586&selectedDropDown=both
	/* Reverted 2026-06-27 with the invoice mail-PDF feature (openhtmltopdf). See memory: invoice-mail-pdf-revert-notes.
	@RequestMapping("/printPdf")
	public void printInvoicePdf(@RequestParam("invoiceno") String invoice,
		@RequestParam("selectedDropDown") String selectedDropDown,
		HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String html = InvoicePrintPdfRenderer.captureInvoicePrintHtml(request, response, invoiceService, invoice, selectedDropDown, userDetails);
		byte[] pdf = InvoicePrintPdfRenderer.htmlToPdf(html);
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "inline; filename=Invoice_" + invoice + "_" + selectedDropDown + ".pdf");
		response.setContentLength(pdf.length);
		response.getOutputStream().write(pdf);
		response.getOutputStream().flush();
	}
	*/

	@RequestMapping("/download")
	public ModelAndView downloadInvoice( @RequestParam("invoiceno") String invoice,@RequestParam("selectedDropDown") String selectedDropDown, HttpServletResponse response) throws Exception {

	    // 🔴 FORCE FILE DOWNLOAD
	    response.setContentType("text/html; charset=UTF-8");
	    response.setHeader(
	            "Content-Disposition",
	            "attachment; filename=Invoice_" + invoice +"_" + selectedDropDown + ".html"
	    );

	    UserDetail userDetails =
	            (UserDetail) SecurityContextHolder.getContext()
	                    .getAuthentication().getPrincipal();
	    ModelAndView obj = null;
	    boolean ssi = false;

	    // JSP selection remains based on the selected invoice format.
	    switch (selectedDropDown) {
	        case "both":
	            obj = new ModelAndView("finance/invoice/printInvoice");
	            break;
	        case "usd":
	            obj = new ModelAndView("finance/invoice/printInvoiceUsd");
	            break;
	        case "local":
	            obj = new ModelAndView("finance/invoice/printInvoiceLocal");
	            break;
	        case "bothAED":
	            obj = new ModelAndView("finance/invoice/printInvoiceVAT");
	            break;
	        default:
	            throw new IllegalArgumentException("Invalid dropdown value");
	    }

	    String payerForIndiaBankDetails =
	            invoiceService.checkPayerForIndiaBankDetails(invoice);

	    String compLoc = userDetails.getCompanyCode();

	    InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
	    invoiceResultBean.setInvoice(
	            invoiceService.printInvoice(invoice, compLoc, selectedDropDown));
	    invoiceResultBean.setSearchList(
	            invoiceService.printInvoiceList(invoice, selectedDropDown));
	    invoiceResultBean.setBillOfLading(
	            invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
	    invoiceResultBean.setPrintBLListDyn(
	            invoiceService.printBL(invoiceResultBean.getInvoice(), "BL"));

	    ssi = invoiceService.ssiinvoice(invoice);

	    invoiceResultBean.setSlotmessageList(
	            invoiceService.slotmessageList(
	                    invoiceResultBean.getInvoice(),
	                    invoiceResultBean.getSearchList()));

	    invoiceResultBean.setSuccess(true);

	    // 🔹 MODEL DATA
	    obj.addObject("masterList", invoiceResultBean.getInvoice());
	    obj.addObject("middleList", invoiceResultBean.getSearchList());
	    obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
	    obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
	    obj.addObject("printBLList", invoiceResultBean.getPrintBLListDyn());
	    obj.addObject("ssiinvoice", ssi);
	    obj.addObject("payerIndia", payerForIndiaBankDetails);
	    addInvoiceIssuerProfile(obj, invoice);

	    return obj;
	}
		

	@RequestMapping("/printwithReference")
	public ModelAndView printInvoicewithReference(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		boolean ssi = false;
		if (selectedDropDown.equals("both")) {
			obj = new ModelAndView("finance/invoice/printInvoiceReferenceNo");
		} else if (selectedDropDown.equals("usd")) {
			obj = new ModelAndView("finance/invoice/printInvoiceUsdReferenceNo");
		} else if (selectedDropDown.equals("local")) {
			obj = new ModelAndView("finance/invoice/printInvoiceLocalReferenceNo");
		} else if (selectedDropDown.equals("bothAED")) {
			obj = new ModelAndView("finance/invoice/printInvoiceVATReferenceNo");
		}
		
        String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetails(invoice);
//		System.out.println("payerForIndiaBankDetails");
//		System.out.println(payerForIndiaBankDetails);
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));
		invoiceResultBean.setBillOfLading(invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
		ssi = invoiceService.ssiinvoice(invoice);
		invoiceResultBean.setPrintBLListDyn(invoiceService.printBL(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setSlotmessageList(invoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
		invoiceResultBean.setSuccess(true);
		obj.addObject("masterList", invoiceResultBean.getInvoice());
		obj.addObject("middleList", invoiceResultBean.getSearchList());
		obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
		obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
		obj.addObject("printBLList", invoiceResultBean.getPrintBLListDyn());
		obj.addObject("ssiinvoice", ssi);
		obj.addObject("payerIndia", payerForIndiaBankDetails);
		addInvoiceIssuerProfile(obj, invoice);
		return obj;
	}

	@RequestMapping("/getCompany")
	public @ResponseBody InvoiceBean getCompany() throws CustomException {
		InvoiceBean inCompany = null;
		try {
			inCompany = invoiceService.getCompany();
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
			invessel = invoiceService.getVessel();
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
			voyageBean = invoiceService.getVoyage(vesselid);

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
			serviceList = invoiceService.getVoyageService(voyageNo);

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
			portList = invoiceService.getPort(voyageNo);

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
			slotList = invoiceService.getSlot(voyageNo, port);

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
			mloList = invoiceService.getMlo(voyageNo, port, slot);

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
			blnoList = invoiceService.getBlno(voyageNo, port, slot, mlo);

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
			chgBl = invoiceService.changeBlgetPort(blNo);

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
			chgBlNo = invoiceService.changeBlNogetPort(blNo);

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
			chgQuoNo = invoiceService.changeQuoNo(quotationNo, blno, slot);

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
			serviceList = invoiceService.getTableHeading();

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
			chgQuoNo = invoiceService.getTableValue(quotationNo, blno, pol, pod);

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
			String invoice = invoiceService.invoiceNo(objInvoiceBean.getCompanyName(), objInvoiceBean.getYear());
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

			flagBl = invoiceService.checkBL(objInvoiceBean.getBlno());
			if (grandTotal > 0 && !flag && !flagBl) {
				invoiceService.saveInvoice(objInvoiceBean, grandTotal, userId);

				Iterator it = addList.iterator();

				while (it.hasNext()) {
					InvoiceBean invoiceList = (InvoiceBean) it.next();

					if ("true".equals(invoiceList.getSelect())) {
						invoiceList.setActive(true);
						invoiceList.setSlNo(slNo);
						total = invoiceList.getTotal();
						if (total > 0) {
							invoiceService.saveInvoice1(invoiceList, objInvoiceBean);
							slNo++;
						}

					} else {
						invoiceList.setActive(false);
					}
				}
				// invoiceService.insertSlotMsg(objInvoiceBean);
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
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		invoiceBean.setUserId(userId);
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.searchInvoiceDtl(invoiceBean));
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F0011", "", "SEARCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	

	@RequestMapping("/sendMail")
	public @ResponseBody InvoiceResultBean sendMail(@RequestParam("invoiceno") String invoice,
			@RequestParam("selectedDropDown") String selectedDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String[] emailIds = null;
		String attach_file_format;

		String compLoc = userDetails.getCompanyCode();

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setSuccess(false);
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));

		String paymentCenter = invoiceService.checkPayerForIndiaBankDetails(invoice);
		String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");
		String customerId = invoiceResultBean.getInvoice().getCustomerId();

		String path = ConfigurationProps.exportFilesPath;
       // String path = "/home/paragon/";

       
		Email email = null;
		attach_file_format = invoiceService.getattachedformat(invoice);

		BufferedWriter fileOut = null;

		String userMailId = invoiceService.getUserMailId(userDetails.getUserId(), "user");
		String fromEmail = userMailId;
		String payerMailId = invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");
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
		String refNo =invoiceResultBean.getInvoice().getReferenceNo();
		if (!payerMailId.isEmpty()) {
			if(refNo !=null && !refNo.isEmpty() && refNo.contains("GSIN")){
				payerMailId = payerMailId+","+"appsupport@marsaocean.com" + "," + userMailId;
			}else if(refNo !=null && !refNo.isEmpty() && refNo.contains("GMIN")){
				payerMailId = payerMailId+","+"appsupport@marsaocean.com"+"," + userMailId;
			}else{
				payerMailId = payerMailId + "," + userMailId;
			}
			
			if(invoiceResultBean.getInvoice().getPayerCountryId().equals("C0002")){
				payerMailId = payerMailId;
			}
			if(invoiceResultBean.getSearchList().get(0).getPol().matches("CNCWN|CNYTN|CNSHK|CNDLC|CNLYG|CNYNT|CNHUA|CNXGG|CNXGA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA")){
				payerMailId = payerMailId+",appsupport@marsaocean.com" ;
			}
			if(invoiceResultBean.getSearchList().get(0).getPol().matches("SOBBO")){
				payerMailId = payerMailId+",accts-bbo@simamarineafrica.com" ;
			}
			if(invoiceResultBean.getInvoice().getPayerCountryId().equals("C0014")){
				payerMailId = payerMailId+",appsupport@marsaocean.com" ;
			}
			 
			String id = new String(userMailId);

			int index = id.indexOf('@');

			String ext = id.substring(index + 1); 
			 
				userMailId = "appsupport@marsaocean.com";
			  
			emailIds = payerMailId.split(",");
			email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(emailIds);
			
 			String toCCMailIds = "";
			if(invoice.contains("MIN")|| invoice.contains("SSI") || invoice.contains("MOS")){
				toCCMailIds =  "appsupport@marsaocean.com";
			}else{
				toCCMailIds =  "appsupport@marsaocean.com";
			}
			if(paymentCenter.equals("C0002")){
				toCCMailIds = toCCMailIds + "," + "appsupport@marsaocean.com";	
			}
			//IDJKT PORTS CC MAILS
			if(invoiceResultBean.getSearchList().get(0).getPol().matches("IDJKT")){
				toCCMailIds = toCCMailIds+",appsupport@marsaocean.com" ;
			}
			
			
			String[] ccEmailAddress = toCCMailIds.split(",");
//			System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
			email.setCcEmailAddress(ccEmailAddress);

		}
		 
		
		if ("EDI".equals(attach_file_format)) {

			email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+invoiceResultBean.getInvoice().getSchLeg() +" Customer :" +invoiceResultBean.getInvoice().getCustomer() );

			email.setBodyText("Invoice NO: " + invoice + "\nInvoice details :");
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+invoiceResultBean.getInvoice().getSchLeg()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
		} else {
            
			 if(refNo !=null && !refNo.isEmpty()){
				 email.setSubject("Invoice NO: " + refNo + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+invoiceResultBean.getInvoice().getSchLeg()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());
					email.setBodyText("Invoice details :"); 
			 }
			 else{
				 email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+invoiceResultBean.getInvoice().getSchLeg()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());
					email.setBodyText("Invoice details :"); 
			 }
			
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+invoiceResultBean.getInvoice().getSchLeg()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
			if("CGOO0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText("Invoice details :\n\n Payee Name : " +invoiceResultBean.getInvoice().getAgent()  );
			}
			
 		}
 		if (!"".equals(userMailId) && !"".equals(emailIds)) {

			if ("HTML".equals(attach_file_format)) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown, email, seq);
 
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && payerNameId.equals("WHL")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.GeneratedEDIformat(invoice, path);
				path = path + "/" + invoice + ".edi";

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("TRIDENT") || payerNameId.equals("HMM-DUBAI")) && paymentCenter.equals("C0001") ) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
				String fullPath = invoiceService.generateInvoicDINEdiTextDocument(invoiceResultBean, path);
				path = path + "/" +fullPath;

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("HMM") || payerNameId.equals("HMM-SIN"))) {
				if(!invoice.substring(0,3).equals("SIN")){
					int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
							payerMailId);
					invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
					String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, path);
					path = path + "/" +fullPath;

					invoiceService.sendmail(email, seq, path);
				}
				invoiceResultBean.setSuccess(true);
			} else if ("EDI".equals(attach_file_format) && payerNameId.equals("LOTTE-SIN")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
				String fullPath = invoiceService.generateInvoicEdiTextDocumentDyn(invoiceResultBean, path,payerNameId);
				path = path + "/" +fullPath;
				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			} else if ("EDI".equals(attach_file_format) && !payerNameId.equals("WHL")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				path = invoiceService.GeneratedinvoiceEDIformat(invoice);

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			} else if ("PDF".equals(attach_file_format)) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				// Reverted 2026-06-27: invoice mail-PDF rolled back to the old iText sendMailPDF path
				// (same call Generate/Proforma use). New openhtmltopdf wiring commented below.
				// See memory: invoice-mail-pdf-revert-notes.
				/*
				String printPdfPath = null;
				try {
					String printHtml = InvoicePrintPdfRenderer.captureInvoicePrintHtml(request, response, invoiceService, invoice, selectedDropDown, userDetails);
					printPdfPath = invoiceService.writePrintInvoicePdf(invoice, compLoc, selectedDropDown, printHtml);
				} catch (Exception printEx) {
					printEx.printStackTrace();
				}
				if (printPdfPath != null) {
					invoiceService.sendmail(email, seq, printPdfPath);
					invoiceResultBean.setSuccess(true);
				} else {
					invoiceResultBean.setSuccess(false);
				}
				*/
				invoiceService.sendMailPDF(invoice, compLoc, selectedDropDown, email, seq);
				invoiceResultBean.setSuccess(true);
				
				if(customerId.equals("CHYU0001") && !invoice.substring(0,3).equals("SIN")){
					
				}
				
				}
			


		}

		return invoiceResultBean;

	}

	@RequestMapping("/singleInvoiceView")
	public @ResponseBody InvoiceResultBean viewInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoiceNo, compLoc,""));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoiceNo,""));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}

	@RequestMapping("/singleInvoiceViewNew")
	public @ResponseBody InvoiceResultBean viewInvoiceNew(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoiceNew(invoiceNo, compLoc));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceListNew(invoiceNo));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}

	@RequestMapping("/delete")
	public @ResponseBody InvoiceResultBean deleteInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean=invoiceService.delete(invoiceNo);
		return invoiceResultBean;

	}
	
	
	@RequestMapping("/reverse")
	public @ResponseBody InvoiceResultBean reverseInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {

		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		boolean flag = invoiceService.reverse(invoiceNo);
		invoiceResultBean.setSuccess(flag);
		return invoiceResultBean;

	}
	
	@RequestMapping("/invoiceReverseView")
	public @ResponseBody InvoiceResultBean invoiceReverseView(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.viewReverseInvoice(invoiceNo, compLoc));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceReverse(invoiceNo));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}
	
	
	@RequestMapping("/bulkPrint")
	public ModelAndView bulkPrintInvoice(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		if (selectedDropDown.equals("both")) {
			obj = new ModelAndView("finance/invoice/bulkPrintInvoice");
		}
//		System.out.println("invoiceNo::Multi:::::;"+invoice);
		String[] arrInvoiceNo = invoice.split(",");
		InvoiceResultBean invoiceResultBean =  null;
		String usercompcode =userDetails.getCompanyCode();
		List<InvoiceResultBean> alInvResultBean = new ArrayList<>();
		printInvoiceBean printResultBean = new printInvoiceBean();
		for(String invNo :arrInvoiceNo){
			invoiceResultBean =  new InvoiceResultBean();
			String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetails(invNo);			
			String compLoc = userDetails.getCompanyCode();
			
			invoiceResultBean.setInvoice(invoiceService.printInvoice(invNo, compLoc,selectedDropDown));
			invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invNo,selectedDropDown));
			invoiceResultBean.setBillOfLading(invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
			invoiceResultBean.setPrintBLListDyn(invoiceService.printBL(invoiceResultBean.getInvoice(), "BL"));
			invoiceResultBean.setSlotmessageList(invoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
			invoiceResultBean.setPayerForIndiaBankDetails(payerForIndiaBankDetails);
			invoiceResultBean.setIssuerProfile(invoiceService.getInvoiceIssuerProfile(invNo));
			obj.addObject("userCompany", usercompcode);

			invoiceResultBean.setSuccess(true);
			
			alInvResultBean.add(invoiceResultBean);
		}
		
		printResultBean.setlBulkInvBean(alInvResultBean);
		obj.addObject("printBulkInvoiceList",printResultBean);
		return obj;
	}
	
	@RequestMapping(value = "/invoiceHMMEDI", method = RequestMethod.GET)
	public InvoiceResultBean getScheduleVoyageList(@RequestParam("invoiceNo") String invoiceNo, HttpServletRequest request) throws Exception {
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		//String filePath = request.getServletContext().getRealPath("/assets/edi");
		try {
			if(!invoiceNo.substring(0,3).equals("SIN")){
				invoiceResultBean.setInvoice(invoiceService.printInvoice(invoiceNo, "C0001","Both"));
				invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoiceNo));
				String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");
				if(payerNameId.equals("LOTTE-SIN")) {
					invoiceResultBean.setFullPath(invoiceService.generateInvoicEdiTextDocumentDyn(invoiceResultBean, ediFileUploadPath,payerNameId));
				} else {
					invoiceResultBean.setFullPath(invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, ediFileUploadPath));
				}
				invoiceResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportTBExcel(@RequestBody InvoiceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = invoiceService.exportExcel(ConfigurationProps.exportFilesPath, trialBalanceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0011", "", "EXPORTEXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportExcel685", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel685(@RequestBody InvoiceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = invoiceService.exportExcel685(ConfigurationProps.exportFilesPath, trialBalanceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0011", "", "EXPORTNEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	@RequestMapping("/printPreview")
	public ModelAndView printInvoicePreview(@RequestParam("invoiceno") String invoice, @RequestParam("selectedDropDown") String selectedDropDown)
			throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ModelAndView obj = null;
		if (selectedDropDown.equals("both")) {
			obj = new ModelAndView("finance/invoice/printPreviewInvoice");
		} 
		
		String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetailsPreview(invoice);
//		System.out.println("payerForIndiaBankDetailsPreview");
//		System.out.println(payerForIndiaBankDetails);
		String compLoc = userDetails.getCompanyCode();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoicePreview(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceListPreview(invoice,selectedDropDown));
		invoiceResultBean.setBillOfLading(invoiceService.viewBLPreview(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setPrintBLList(invoiceService.printBLPreview(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setSlotmessageList(invoiceService.slotmessageListPreview(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
		invoiceResultBean.setSuccess(true);
		obj.addObject("masterList", invoiceResultBean.getInvoice());
		obj.addObject("middleList", invoiceResultBean.getSearchList());
		obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
		obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
		obj.addObject("printBLList", invoiceResultBean.getPrintBLList());
		obj.addObject("payerIndia", payerForIndiaBankDetails);
		// preview runs on the draft (singleinvoice_hdr_draft), which has no row in singleinvoice_hdr yet
		addInvoiceIssuerProfile(obj, invoice, invoiceService.getDraftInvoiceIssuerProfile(invoice));
		return obj;
	}

	@RequestMapping(value = "/costalservice", method = RequestMethod.GET)
	public CostalInvoicelBean getCostalLinkService() throws Exception {
		CostalInvoicelBean invoiceResultBean = new CostalInvoicelBean();

		try {
			invoiceResultBean = invoiceService.costalwebservice();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceResultBean;
	}

	@RequestMapping(value = "/getcostalCustomer", method = RequestMethod.GET)
	public List<CostalInvoicelBean> getCostalLinkCustomer() throws Exception {
		List<CostalInvoicelBean> invoiceResultBean = new ArrayList<>();

		try {
			invoiceResultBean = invoiceService.getCostalLinkCustomer();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceResultBean;
	}

	private InvoiceIssuerProfile addInvoiceIssuerProfile(ModelAndView modelAndView, String invoiceNo) throws Exception {
		return addInvoiceIssuerProfile(modelAndView, invoiceNo, invoiceService.getInvoiceIssuerProfile(invoiceNo));
	}

	private InvoiceIssuerProfile addInvoiceIssuerProfile(ModelAndView modelAndView, String invoiceNo, InvoiceIssuerProfile issuerProfile) throws Exception {
		String singleBankDetailsView = "N";
		if (invoiceService.isInvoiceCreatorSpecialBankUser(invoiceNo)) {
			singleBankDetailsView = invoiceService.getPaymentCountry(invoiceNo);
		}
		modelAndView.addObject("issuerProfile", issuerProfile);
		modelAndView.addObject("agent", issuerProfile.isAgentProfile());
		modelAndView.addObject("userCompany", issuerProfile.getDisplayCompanyCode());
		modelAndView.addObject("singBankDetailsView", singleBankDetailsView);
		modelAndView.addObject("Email", issuerProfile.getFooterEmail());
		return issuerProfile;
	}
}
