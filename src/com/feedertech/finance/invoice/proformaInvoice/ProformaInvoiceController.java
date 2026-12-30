package com.feedertech.finance.invoice.proformaInvoice;

import java.io.BufferedWriter;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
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
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.proformainvoicerequest.ProformaBookingSummaryService;

@RestController
@RequestMapping(value = "/app/proformainvoice")
public class ProformaInvoiceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaInvoiceController.class);

	@Autowired
	private ProformaInvoiceService invoiceService;
	
	@Autowired
	private ProformaBookingSummaryService bookingSummaryService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;
	
	@RequestMapping("/defaultlist")
	public @ResponseBody ProformaInvoiceResultBean getdefaultlist() throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.defaultlist());
	
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	
	@RequestMapping("/deactivatedlist")
	public @ResponseBody ProformaInvoiceResultBean getdeactivatedlist() throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.deactivatedlist());
		invoiceResultBean.setVesselList(invoiceService.getVesselList());
		invoiceResultBean.setCustomerList(invoiceService.getCustomerList());
		invoiceResultBean.setPayerList(invoiceService.getpayerList());
	
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	@RequestMapping("/deletedlist")
	public @ResponseBody ProformaInvoiceResultBean getdeletedlist() throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.deletedlist());
		invoiceResultBean.setVesselList(invoiceService.getVesselList());
		invoiceResultBean.setCustomerList(invoiceService.getCustomerList());
		invoiceResultBean.setPayerList(invoiceService.getpayerList());
	
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	@RequestMapping("/list")
	public @ResponseBody ProformaInvoiceResultBean getInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.getInvoiceList(limit, offset, userId));
		invoiceResultBean.setVesselList(invoiceService.getVesselList());
		invoiceResultBean.setCustomerList(invoiceService.getCustomerList());
		invoiceResultBean.setPayerList(invoiceService.getpayerList());
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3588", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;
	}
	
	@RequestMapping("/InvoiceGeneratelist")
	public @ResponseBody ProformaInvoiceResultBean InvoiceGeneratelist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoiceGenerateList(invoiceService.getInvoiceGenerateList(limit, offset, userId));
		
		invoiceResultBean.setSuccess(true);
		
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3587", "", "LIST");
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
			obj = new ModelAndView("finance/invoice/proformaInvoice/printProformaInvoice");
		} else if (selectedDropDown.equals("usd")) {
			obj = new ModelAndView("finance/invoice/proformaInvoice/printProformaInvoiceUsd");
		} else if (selectedDropDown.equals("local")) {
			obj = new ModelAndView("finance/invoice/proformaInvoice/printProformaInvoiceLocal");
		} else if (selectedDropDown.equals("bothAED")) {
			obj = new ModelAndView("finance/invoice/proformaInvoice/printProformaInvoiceVAT");
		}
		
        String usercompcode = userDetails.getCompanyCode();
		String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetails(invoice);
		System.out.println("payerForIndiaBankDetails");
		System.out.println(payerForIndiaBankDetails);
		String compLoc = userDetails.getCompanyCode();
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));
		//invoiceResultBean.setBillOfLading(invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
		//invoiceResultBean.setPrintBLList(invoiceService.printBL(invoiceResultBean.getInvoice(), "BL"));
		invoiceResultBean.setSlotmessageList(invoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
		invoiceResultBean.setSuccess(true);
		obj.addObject("masterList", invoiceResultBean.getInvoice());
		obj.addObject("middleList", invoiceResultBean.getSearchList());
		obj.addObject("containerList", invoiceResultBean.getSlotmessageList());
		obj.addObject("billoflading", invoiceResultBean.getBillOfLading());
		obj.addObject("printBLList", invoiceResultBean.getPrintBLList());
		obj.addObject("payerIndia", payerForIndiaBankDetails);
		obj.addObject("userCompany", usercompcode);
		obj.addObject("agent", userDetails.isAgent());
		obj.addObject("issuerProfile", invoiceService.getProformaIssuerProfile(invoice));
		obj.addObject("creatorEmail", invoiceService.getInvoiceCreatorEmail(invoice));
		return obj;
	}

	@RequestMapping("/getCompany")
	public @ResponseBody ProformaInvoiceBean getCompany() throws CustomException {
		ProformaInvoiceBean inCompany = null;
		try {
			inCompany = invoiceService.getCompany();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return inCompany;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody ProformaInvoiceBean getVessel() throws CustomException {
		// List invessel = new ArrayList();
		ProformaInvoiceBean invessel = null;
		try {
			invessel = invoiceService.getVessel();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invessel;
	}

	@RequestMapping(value = "/getVoyage", method = RequestMethod.POST)
	public @ResponseBody ProformaInvoiceBean getVoyage(@RequestBody String vesselid) throws CustomException {
		ProformaInvoiceBean voyageBean = null;
		try {
			voyageBean = invoiceService.getVoyage(vesselid);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageBean;
	}

	@RequestMapping("/getVoyageService")
	public @ResponseBody ProformaInvoiceBean getVoyageService(@RequestBody String voyageNo) throws CustomException {
		ProformaInvoiceBean serviceList = null;

		try {
			serviceList = invoiceService.getVoyageService(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return serviceList;
	}

	@RequestMapping("/getPort")
	public @ResponseBody ProformaInvoiceBean getPort(@RequestBody String voyageNo) throws CustomException {
		ProformaInvoiceBean portList = null;
		try {
			portList = invoiceService.getPort(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/getSlot")
	public @ResponseBody ProformaInvoiceBean getSlot(@RequestParam("voyageNo") String voyageNo, @RequestParam("port") String port) throws CustomException {
		ProformaInvoiceBean slotList = null;
		try {
			slotList = invoiceService.getSlot(voyageNo, port);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return slotList;
	}

	@RequestMapping("/getMlo")
	public @ResponseBody ProformaInvoiceBean getMlo(@RequestParam("voyageNo") String voyageNo, @RequestParam("port") String port,
			@RequestParam("slot") String slot) throws CustomException {
		ProformaInvoiceBean mloList = null;
		try {
			mloList = invoiceService.getMlo(voyageNo, port, slot);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return mloList;
	}

	@RequestMapping("/getBlno")
	public @ResponseBody ProformaInvoiceBean getBlno(@RequestParam("voyageNo") String voyageNo, @RequestParam("port") String port,
			@RequestParam("slot") String slot, @RequestParam("mlo") String mlo) throws CustomException {
		ProformaInvoiceBean blnoList = null;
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
	public @ResponseBody ProformaInvoiceBean changeBlNogetPort(@RequestBody String blNo) throws CustomException {

		ProformaInvoiceBean chgBlNo = null;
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
	public @ResponseBody ProformaInvoiceResultBean getTableHeading() throws CustomException {
		ProformaInvoiceResultBean serviceList = null;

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
	public @ResponseBody ProformaInvoiceResultBean saveInvoice(@RequestBody ProformaInvoiceBean objInvoiceBean) throws CustomException {
		ProformaInvoiceResultBean objSavInvcBean = new ProformaInvoiceResultBean();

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
				ProformaInvoiceBean invoiceList = (ProformaInvoiceBean) ite.next();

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
					ProformaInvoiceBean invoiceList = (ProformaInvoiceBean) it.next();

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
	public @ResponseBody ProformaInvoiceResultBean searchInvoiceDtl(@RequestBody ProformaInvoiceBean invoiceBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		invoiceBean.setUserId(userId);
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoiceBean(invoiceService.searchInvoiceDtl(invoiceBean));
		invoiceResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3588", "", "SEARCH");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	

	@RequestMapping("/sendMail")
	public @ResponseBody ProformaInvoiceResultBean sendMail(@RequestParam("invoiceno") String invoice,
			@RequestParam("selectedDropDown") String selectedDropDown, HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String[] emailIds = null;
		String attach_file_format;

		String compLoc = userDetails.getCompanyCode();

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setSuccess(false);
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc,selectedDropDown));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice,selectedDropDown));

		String paymentCenter = invoiceService.checkPayerForIndiaBankDetails(invoice);
		String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");
		String customerId = invoiceResultBean.getInvoice().getCustomerId();
		File fc = null;
		String path = ConfigurationProps.exportFilesPath;
       // String path = "/home/paragon/";

       
		Email email = null;
		attach_file_format = invoiceService.getattachedformat(invoice);
		// fc = new File(path);

		BufferedWriter fileOut = null;

		String userMailId = invoiceService.getUserMailId(userDetails.getUserId(), "user");
		
		System.out.println("Payer Id = " + invoiceResultBean.getInvoice().getPayerId());
		
		String PayerId = invoiceResultBean.getInvoice().getPayerId();
		
		String payerMailId = "appsupport@marsaocean.com"; 
		
		payerMailId = payerMailId + "," + invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer") + "," + invoiceService.getUserMailId(invoice, "requestedUser") ;
		
		String payerFinanceMailId = getPayerFinanceMailId(PayerId);

		if (payerFinanceMailId != null && !payerFinanceMailId.trim().isEmpty()) {
			payerMailId = payerMailId + "," + payerFinanceMailId;
		}
		
		//invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");
        //String payerMailId = "md.abbasworld@gmail.com,ilsmuthu@gmail.com";//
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
			
			payerMailId = payerMailId + "," + userMailId;
			
			
			String id = new String(userMailId);

			int index = id.indexOf('@');

			String ext = id.substring(index + 1);

			System.out.println(ext);

			 
 				userMailId = "appsupport@marsaocean.com";
			 
			if(invoiceResultBean.getInvoice().getPayerCountryId().equals("C0003")){
				payerMailId = payerMailId+",appsupport@marsaocean.com" ;
			}
			
			emailIds = payerMailId.split(",");
			email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(emailIds);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
	        }

		StringBuffer sb = new StringBuffer(); 
		sb.append("Dear Customer,<br><br>");
		//email.setBodyText("Dear Customer,\n\n");
		
		if ("EDI".equals(attach_file_format)) {

			email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());

			sb.append("Please find the attached file <br><br>");
			sb.append("Invoice NO: " + invoice + "<br><br> Mode of payment :- Cheque / Online Transfer only");
			//email.setBodyText("Please find the attached file\n");
			//email.setBodyText("Invoice NO: " + invoice + "\n");
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				sb.append(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
				//email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
		} else {
            
			 if(refNo !=null && !refNo.isEmpty()){
				 email.setSubject("Invoice NO: " + refNo + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
					sb.append("Please find the attached file <br><br> Mode of payment :- Cheque / Online Transfer only");
					//email.setBodyText("Please find the attached file "); 
			 }
			 else{
				 email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
					sb.append("Please find the attached file <br><br> Mode of payment :- Cheque / Online Transfer only");
					//email.setBodyText("Please find the attached file "); 
			 }
			
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				sb.append("Please find the attached file <br><br> Mode of payment :- Cheque / Online Transfer only<br><br>");
				sb.append(" Invoice NO: " + invoice + "<br> Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "<br> Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "<br> Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
				//email.setBodyText("Please find the attached file \n"); 
				//email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
			if("CGOO0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				sb.append("Please find the attached file <br><br> Mode of payment :- Cheque / Online Transfer only <br> Payer Name : " +invoiceResultBean.getInvoice().getAgent());

				//email.setBodyText("Please find the attached file\n\n Payee Name : " +invoiceResultBean.getInvoice().getAgent()  );
			}
			
			//email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage() + " - Resending");
			//email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
		}
		email.setBodyHtml(sb.toString());
		
System.out.println(customerId+"---"+payerNameId+"----"+attach_file_format);
		if (!"".equals(userMailId) && !"".equals(emailIds)) {

			if ("HTML".equals(attach_file_format)) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown, email, seq);
				//invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown, email, seq,request,response);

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
			} else if ("EDI".equals(attach_file_format) && !payerNameId.equals("WHL")) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				path = invoiceService.GeneratedinvoiceEDIformat(invoice);

				invoiceService.sendmail(email, seq, path);
				invoiceResultBean.setSuccess(true);

			} else if ("PDF".equals(attach_file_format)) {
				int seq = invoiceService.insertMailSentDetails(invoice, userDetails.getUserId(), attach_file_format + selectedDropDown, userMailId,
						payerMailId);
				invoiceService.sendMailPDF(invoice, compLoc, selectedDropDown, email, seq);
				invoiceResultBean.setSuccess(true);
				
				if(customerId.equals("CHYU0001") && !invoice.substring(0,3).equals("SIN")){
					
				}
				
				}


		}

		return invoiceResultBean;

	}
	
	
	public String getPayerFinanceMailId(String payerCode) {
		
		String financeMailId = "";

		try {

			String sql = "select payer_finance_email from payer_master where payer_code = ?";

			financeMailId = jdbcTemplate.queryForObject(sql, new Object[] { payerCode }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return financeMailId;
	}

	@RequestMapping("/singleInvoiceView")
	public @ResponseBody ProformaInvoiceResultBean viewInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoice(invoiceNo, compLoc,""));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoiceNo,""));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}

	@RequestMapping("/proformaInvoiceView")
	public @ResponseBody ProformaInvoiceResultBean proformaInvoiceView(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		invoiceResultBean.setInvoice(invoiceService.printInvoiceNew(invoiceNo, compLoc));
		invoiceResultBean.setSearchList(invoiceService.printInvoiceListNew(invoiceNo));

		invoiceResultBean.setSuccess(true);

		return invoiceResultBean;

	}

	@RequestMapping("/delete")
	public @ResponseBody ProformaInvoiceResultBean deleteInvoice(@RequestBody ProformaInvoiceBean objBean) throws Exception {

		String invoiceNo = objBean.getInvoiceNo();
		String remarks = objBean.getRemarks();
		String bookDtlId = objBean.getBlno();
		
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		
		invoiceResultBean.setInvoice(invoiceService.delete(objBean));
		bookingSummaryService.cancelProformaInvoiceRequest(bookDtlId);
		invoiceResultBean.setSuccess(true);
		return invoiceResultBean;

	}
	
	@RequestMapping("/reverse")
	public @ResponseBody ProformaInvoiceResultBean reverseInvoice(@RequestParam("invoiceNo") String invoiceNo) throws Exception {

		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		boolean flag = invoiceService.reverse(invoiceNo);
		invoiceResultBean.setSuccess(flag);
		return invoiceResultBean;

	}
	
	@RequestMapping("/invoiceReverseView")
	public @ResponseBody ProformaInvoiceResultBean invoiceReverseView(@RequestParam("invoiceNo") String invoiceNo) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String compLoc = userDetails.getCompanyCode();
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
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
		System.out.println("invoiceNo::Multi:::::;"+invoice);
		String[] arrInvoiceNo = invoice.split(",");
		ProformaInvoiceResultBean invoiceResultBean =  null;
		String usercompcode =userDetails.getCompanyCode();
		List<ProformaInvoiceResultBean> alInvResultBean = new ArrayList<>();
		ProformaPrintInvoiceBean printResultBean = new ProformaPrintInvoiceBean();
		for(String invNo :arrInvoiceNo){
			invoiceResultBean =  new ProformaInvoiceResultBean();
			String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetails(invNo);			
			String compLoc = userDetails.getCompanyCode();
			
			invoiceResultBean.setInvoice(invoiceService.printInvoice(invNo, compLoc,selectedDropDown));
			invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invNo,selectedDropDown));
			invoiceResultBean.setBillOfLading(invoiceService.viewBL(invoiceResultBean.getInvoice(), "BL"));
			invoiceResultBean.setPrintBLList(invoiceService.printBL(invoiceResultBean.getInvoice(), "BL"));
			invoiceResultBean.setSlotmessageList(invoiceService.slotmessageList(invoiceResultBean.getInvoice(), invoiceResultBean.getSearchList()));
			invoiceResultBean.setPayerForIndiaBankDetails(payerForIndiaBankDetails);
			invoiceResultBean.setIssuerProfile(invoiceService.getProformaIssuerProfile(invNo));
			obj.addObject("userCompany", usercompcode);

			invoiceResultBean.setSuccess(true);
			
			alInvResultBean.add(invoiceResultBean);
		}
		
		printResultBean.setlBulkInvBean(alInvResultBean);
		obj.addObject("printBulkInvoiceList",printResultBean);
		return obj;
	}
	
	@RequestMapping(value = "/invoiceHMMEDI", method = RequestMethod.GET)
	public ProformaInvoiceResultBean getScheduleVoyageList(@RequestParam("invoiceNo") String invoiceNo, HttpServletRequest request) throws Exception {
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
		//String filePath = request.getServletContext().getRealPath("/assets/edi");
		try {
			if(!invoiceNo.substring(0,3).equals("SIN")){
				invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoiceNo));
				String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, ediFileUploadPath);
				invoiceResultBean.setFullPath(fullPath);
				invoiceResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceResultBean;
	}
	
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportTBExcel(@RequestBody ProformaInvoiceBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = invoiceService.exportExcel(ConfigurationProps.exportFilesPath, trialBalanceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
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
		
        String usercompcode = userDetails.getCompanyCode();
		String payerForIndiaBankDetails = invoiceService.checkPayerForIndiaBankDetailsPreview(invoice);
		System.out.println("payerForIndiaBankDetailsPreview");
		System.out.println(payerForIndiaBankDetails);
		String compLoc = userDetails.getCompanyCode();
		ProformaInvoiceResultBean invoiceResultBean = new ProformaInvoiceResultBean();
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
		obj.addObject("userCompany", usercompcode);
		return obj;
	}
}
