package com.feedertech.salesmktg.bkgrequest;

import java.io.BufferedWriter;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceResultBean;
import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingService;

@Controller
@RequestMapping(value = "booking/request")
public class BookingRequestController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BookingRequestController.class);

	@Autowired
	private BookingRequestService bookingRequestService;

	@Autowired
	private TranshipmentBookingService transBookingService;
	
	@Autowired
	private ProformaInvoiceService invoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody BookingRequestResultBean getBookingRequestList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			bookingRequestResultBean.setlBookingRequest(bookingRequestService.getBookingRequestList(limit, offset, formCode, userId));
			bookingRequestResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0140", "", "Booking Request");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return bookingRequestResultBean;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody BookingRequestResultBean addBookingReqInfo(@RequestBody BookingRequestDTO bookingRequestData) {
		// BookingRequestDTO objBookingRequestDTO = new BookingRequestDTO();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bookingRequestData.setUserId(userDetail.getUserId());
			bookingRequestResultBean = bookingRequestService.addBookingRequest(bookingRequestData);

			if (bookingRequestResultBean.isSuccess()) {
				String vesselId = null, sectorId = null;
				if (bookingRequestResultBean.getBookingRequestHeader() != null) {
					if (bookingRequestResultBean.getBookingRequestHeader().getVesselId() != null && !bookingRequestResultBean.getBookingRequestHeader().getVesselId().isEmpty()) {
						vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
					}
					if (bookingRequestResultBean.getBookingRequestHeader().getSectorId() != null && !bookingRequestResultBean.getBookingRequestHeader().getSectorId().isEmpty()) {
						sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
					}
				}
				if (vesselId != null && sectorId != null) {
					bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
				}

				// Proforma Amount Insertion
				try {
					if (!bookingRequestResultBean.getDetailIdList().isEmpty()) {
						bookingRequestService.insert_Proforma_Amount(bookingRequestResultBean,"add");
					}
				} catch (Exception ae) {
					ae.printStackTrace();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			// throw new CustomException();
		}
		return bookingRequestResultBean;
	}
	
	@RequestMapping(value = "/editbookingRequest")
	public @ResponseBody BookingRequestResultBean editBookingReqInfo(@RequestParam("bookingRequestId") String bookingRequestId) throws Exception {
		// BookingRequestDTO objBookingRequestDTO = new BookingRequestDTO();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {

			bookingRequestResultBean = bookingRequestService.editBookingRequest(bookingRequestId);
			String vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
			String sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
			bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			return bookingRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/updatebookingRequest")
	public @ResponseBody BookingRequestResultBean updatebookingRequest(@RequestBody BookingRequestDTO bookingRequestData) throws Exception {
		boolean isUpdated = false;
		try {
			BookingRequestResultBean obRequestResultBean = new BookingRequestResultBean();
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bookingRequestData.setUserId(userDetail.getUserId());
			obRequestResultBean = bookingRequestService.updateBookingRequest(bookingRequestData);
			
			if(obRequestResultBean.isSuccess()){
				List<BookingRequest> bookingRequest = bookingRequestData.getBookingRequest();
				for (int i = 0; i < bookingRequest.size(); i++) {
					String bookingDtlId = (bookingRequest.get(i)).getBookingDetailId();
					System.out.println("Book Dtl = "+bookingDtlId);
					String invoiceNo = "";
					invoiceNo = bookingRequestService.getRegenProformaInvoice(bookingDtlId);
					if(invoiceNo != null && !invoiceNo.equals("")){
						proformaSendMail(invoiceNo);
						
					}
					
					}
				
				// Proforma Amount Insertion
				try {
					if (!obRequestResultBean.getDetailIdList().isEmpty()) {
						bookingRequestService.insert_Proforma_Amount(obRequestResultBean,"add");
					}
				} catch (Exception ae) {
					ae.printStackTrace();
				}
			}
			
			
			return obRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}
	
	
	public void proformaSendMail(String invoice) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String selectedDropDown = "both";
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
		
		String payerMailId = "appsupport@marsaocean.com"; 
		
		payerMailId = payerMailId + "," + invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer") + "," + invoiceService.getUserMailId(invoice, "requestedUser") ;
		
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
			 
			
			emailIds = payerMailId.split(",");
			email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(emailIds);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
	        }
		 
		
		if ("EDI".equals(attach_file_format)) {

			email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());

			email.setBodyText("Proforma Invoice NO: " + invoice + "\n Re-Generated Proforma Invoice details :");
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText(" Proforma Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
		} else {
            
			 if(refNo !=null && !refNo.isEmpty()){
				 email.setSubject("Proforma Invoice NO: " + refNo + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
					email.setBodyText("Re-Generated Proforma Invoice details"); 
			 }
			 else{
				 email.setSubject("Proforma Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage());
					email.setBodyText("Re-Generated Proforma Invoice details"); 
			 }
			
			if("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText(" Proforma Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel()+ "\n Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
			}
			if("CGOO0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())){
				email.setBodyText("Re-Generated Proforma Invoice details\n\n Payee Name : " +invoiceResultBean.getInvoice().getAgent()  );
			}
			
			//email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage() + " - Resending");
			//email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
		}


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
		
		if(invoiceResultBean.isSuccess()){
			bookingRequestService.updateProformaMailSentStatus(invoice);	
		}


	}

	// delete
	@RequestMapping("/deleteBookingRequest")
	public @ResponseBody boolean deleteBookingRequest(@RequestBody BookingRequestResultBean bookingRequestResultBean) throws Exception {
		boolean isDeleted = false;
		isDeleted = bookingRequestService.deleteBookingRequest(bookingRequestResultBean.getBookingDetailId(),
				bookingRequestResultBean.getBookingReqId());
		return isDeleted;
	}

	@RequestMapping("/vessel")
	public @ResponseBody BookingRequestResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		BookingRequestResultBean objsummarybean = null;

		try {
			objsummarybean = bookingRequestService.getvessel(formCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody BookingRequestResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		BookingRequestResultBean objsummarybean = null;

		try {
			objsummarybean = bookingRequestService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/fetchpayerCode")
	public @ResponseBody List fetchpayerCode(@RequestParam("ml") String mloshort) throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = bookingRequestService.fetchpayer(mloshort);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}
	
	@RequestMapping("/getPayer")
	public @ResponseBody List getPayer() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = bookingRequestService.getPayer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}
	
	@RequestMapping("/fetchpayerCodePOD")
	public @ResponseBody List fetchpayerCodePOD(@RequestParam("pol") String pol,@RequestParam("pod") String pod, @RequestParam("mlo") String mloshort, @RequestParam("bookDtlID") String bookDtlID) throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = bookingRequestService.fetchpayerCodePOD(pol, pod, mloshort, bookDtlID);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	/*
	 * @RequestMapping("/voyagedirect") public @ResponseBody
	 * BookingRequestResultBean getVoyage() throws CustomException {
	 * BookingRequestResultBean objsummarybean = null;
	 * 
	 * try { objsummarybean = bookingRequestService.getVoyage();
	 * 
	 * } catch (Exception e) { //LOGGER.error("Error", e); throw new
	 * CustomException(); }
	 * 
	 * return objsummarybean; }
	 */

	@RequestMapping("/service")
	public @ResponseBody BookingRequestResultBean getservice(@RequestBody String voyageId) throws CustomException {
		BookingRequestResultBean objsummarybean = null;

		try {
			objsummarybean = bookingRequestService.getservice(voyageId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/getMoves")
	public @ResponseBody BookingRequestResultBean getMoves(@RequestBody MovesBean movesObj) throws CustomException {
		BookingRequestResultBean objsummarybean = null;
		try {

			objsummarybean = bookingRequestService.getMoves(movesObj);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/mlo")
	public @ResponseBody List getmlo() throws CustomException {
		List mloList = new ArrayList();

		try {
			mloList = bookingRequestService.getmlo();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping("/stack")
	public @ResponseBody List getstack() throws CustomException {
		List stackList = new ArrayList();

		try {
			stackList = bookingRequestService.getstack();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return stackList;
	}

	@RequestMapping("/slot")
	public @ResponseBody BookingRequestResultBean getslot() throws CustomException {
		BookingRequestResultBean resultBean = new BookingRequestResultBean();

		try {
			resultBean.setSlotList(bookingRequestService.getslot());
			resultBean.setSubSlotList(bookingRequestService.getSubSlotList());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	@RequestMapping("/subslot")
	public @ResponseBody BookingRequestResultBean getsubslot() throws CustomException {
		BookingRequestResultBean resultBean = new BookingRequestResultBean();

		try {
			resultBean.setSubSlotList(bookingRequestService.getSubSlotList());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}

	@RequestMapping("/checkAvailVoyage")
	public @ResponseBody BookingRequestResultBean checkAvailVoyage(@RequestParam String vesselId, @RequestParam String voyageId)
			throws CustomException {
		BookingRequestResultBean objsummarybean = null;

		try {
			objsummarybean = bookingRequestService.checkAvailVoyage(vesselId, voyageId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/port")
	public @ResponseBody List getpol(@RequestBody String voyageNo) throws CustomException {
		List portList = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			portList = bookingRequestService.getpol(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/pod")
	public @ResponseBody List getpod(@RequestBody String voyageNo) throws CustomException {
		List podlist = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			podlist = bookingRequestService.getpod(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return podlist;
	}

	@RequestMapping("/vesselcapacity")
	public @ResponseBody String getvesselcapacity(@RequestParam("vessel") String vessel, @RequestParam("sector") String sector)
			throws CustomException {
		String vesselCapacity;

		try {
			vesselCapacity = bookingRequestService.getvesselcapacity(vessel, sector);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselCapacity;
	}

	@RequestMapping("/weight")
	public @ResponseBody String getweight(@RequestParam("vessel") String vessel, @RequestParam("sector") String sector) throws CustomException {
		String weight;

		try {
			weight = bookingRequestService.getweight(vessel, sector);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return weight;
	}

	@RequestMapping("/getVesselVoyage")
	public @ResponseBody List getVesselVoyage(@RequestBody String vessel) throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = bookingRequestService.getVesselVoyage(vessel);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}
	
	@RequestMapping("/getPayerDetails")
	
	public @ResponseBody BookingRequestResultBean getPayerDetails(@RequestParam("payerCode") String payerCode) {

	    try {
	        return bookingRequestService.getPayerDetails(payerCode);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return new BookingRequestResultBean();
	    }
	}

	@RequestMapping("/priorityloadingandallocation")
	public @ResponseBody BookingRequestResultBean getPriorityLoadingAndSlot(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List priorityList = new ArrayList();
		List allocationList = new ArrayList();
		BookingRequestResultBean objBean = new BookingRequestResultBean();
		String vesselId = "", bookingDate = "", sectorId = "",voyage="";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = String.valueOf(rows.getValue());
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				} else if (rows.getKey() == "voyage") {
					voyage = rows.getValue().toString();
				}else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}

			}
			String tableName="BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL";
			priorityList = bookingRequestService.getPriorityLoading(vesselId,voyage, sectorId, bookingDate,tableName);
			allocationList = bookingRequestService.getAllocationTeus(vesselId, voyage,sectorId, bookingDate,tableName);
			objBean.setAllocationList(allocationList);
			objBean.setListBookingRequestBean(priorityList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/fetchvesselcapacity", method = RequestMethod.POST)
	public @ResponseBody String fetchVesselCapacity(@RequestParam("pol") String pol, @RequestParam("pod") String pod,
			@RequestParam("voyageId") String voyageId) throws CustomException {
		String vesselCapacity;

		try {
			vesselCapacity = bookingRequestService.fetchvesselcapacity(pol, pod, voyageId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselCapacity;
	}

	// UPLOAD FILE
	@RequestMapping("/uploadfile")
	public @ResponseBody BookingRequestResultBean uploadFile(@RequestParam MultipartFile file, @RequestParam String actionFlag)
			throws CustomException {
		BookingRequestResultBean bookingRequest = new BookingRequestResultBean();
		String errorMessage = "";
		System.out.println(actionFlag);
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")|| fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {
					errorMessage = bookingRequestService.uploadFile(file, actionFlag);
					if (errorMessage.isEmpty() || errorMessage == null || errorMessage.equalsIgnoreCase("null")) {
						bookingRequest.setSuccess(true);
						try {
							bookingRequestService.insert_Proforma_Amount(new BookingRequestResultBean(),"upload");
						}catch (Exception e) {
							e.printStackTrace();
						}
						
					} else {
						if (errorMessage.contains("credit customer")) {
							bookingRequest.setMessage(errorMessage);
							bookingRequest.setSuccess(true);							
						}else{
							bookingRequest.setMessage(errorMessage);
							bookingRequest.setSuccess(false);							
						}
					}
				} else {
					bookingRequest.setSuccess(false);
					bookingRequest.setMessage("Not a valid file format");
					System.out.println("Not a valid file format");
				}

			} else {
				bookingRequest.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bookingRequest;
	}

	@RequestMapping(value = "/robList")
	public @ResponseBody BookingRequestResultBean robList(@RequestBody BookingRequestHeader bookingRequestHeader) throws Exception {
		// BookingRequestDTO objBookingRequestDTO = new BookingRequestDTO();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {
			bookingRequestResultBean = bookingRequestService.getRobList(bookingRequestHeader);
			return bookingRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping("/checkTranshipmentBookingExsists")
	public @ResponseBody boolean checkTranshipmentBookingExsists(@RequestParam("bookingReqDtlId") String bookingReqDtlId) {
		return bookingRequestService.checkTranshipmentBookingExsists(bookingReqDtlId);
	}

	@RequestMapping("/deleteAllBookingRequest")
	public @ResponseBody BookingRequestResultBean deleteAllBookingRequest(@RequestBody BookingRequestResultBean beRequestResultBean) {

		return bookingRequestService.deleteAllBookingRequest(beRequestResultBean);
	}

	@RequestMapping("/deleteAllBooking")
	public @ResponseBody BookingRequestResultBean deleteAllBooking(@RequestBody BookingRequestResultBean beRequestResultBean) {

		return bookingRequestService.deleteAllBooking(beRequestResultBean);
	}

	@RequestMapping("/dropdownLists")
	public @ResponseBody BookingRequestResultBean getDropDownLists(@RequestParam("formCode") String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		bookingRequestResultBean.setSlotList(bookingRequestService.getslot());
		bookingRequestResultBean.setSubSlotList(bookingRequestService.getSubSlotList());
		bookingRequestResultBean.setMloList(bookingRequestService.fetchMlopayerCode());
		if(!userDetails.getCompanyCode().equals("C0001")){
			bookingRequestResultBean.setFpod(bookingRequestService.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()).getFpodList());
		}else{
			bookingRequestResultBean.setFpod(transBookingService.getfpod(userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()).getFpodList());	
		}
		
		bookingRequestResultBean.setStackList(bookingRequestService.getstack());
		bookingRequestResultBean.setVesselList(bookingRequestService.getvessel(formCode).getVesselList());
		bookingRequestResultBean.setAgent(userDetails.isAgent());
		// bookingRequestResultBean.setVoyageDirectList(bookingRequestService.getVoyage(formCode).getVoyageDirectList());
		return bookingRequestResultBean;

	}

	@RequestMapping("/voyageBasedList")
	public @ResponseBody BookingRequestResultBean getvoyageBasedList(@RequestParam String vesselId, @RequestParam String voyageId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		bookingRequestHeader.setVoyageNo(voyageId);
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		// bookingRequestResultBean =
		// bookingRequestService.checkAvailVoyage(vesselId, voyageId);
		bookingRequestResultBean.setRobListView(bookingRequestService.getRobList(bookingRequestHeader));
		bookingRequestResultBean.setPortList(bookingRequestService.getpol(voyageId, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()));
		bookingRequestResultBean.setPodList(bookingRequestService.getpod(voyageId, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()));
		return bookingRequestResultBean;

	}

	@SuppressWarnings("rawtypes")
	@RequestMapping("/sectorBasedList")
	public @ResponseBody BookingRequestResultBean getsectorBasedList(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List priorityList = new ArrayList();
		List allocationList = new ArrayList();
		BookingRequestResultBean objBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		
		String vesselId = "", bookingDate = "", sectorId = "",voyage="";
		String tableName="BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = rows.getValue().toString();
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				} else if (rows.getKey() == "voyage") {
					voyage = rows.getValue().toString();
				} else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}

			}
			bookingRequestHeader.setVoyageNo(voyage);
			objBean.setVesselCapacity(bookingRequestService.getvesselcapacity(vesselId, sectorId));
			objBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			priorityList = bookingRequestService.getPriorityLoading(vesselId,voyage, sectorId, bookingDate,tableName);
			allocationList = bookingRequestService.getAllocationTeus(vesselId,voyage, sectorId, bookingDate,tableName);
			objBean.setRobListView(bookingRequestService.getRobList(bookingRequestHeader));
			objBean.setPortList(bookingRequestService.getpol(voyage, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()));
			objBean.setPodList(bookingRequestService.getpod(voyage, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()));
			objBean.setAllocationList(allocationList);
			objBean.setListBookingRequestBean(priorityList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@SuppressWarnings("rawtypes")
	@RequestMapping("/getportiso")
	public @ResponseBody BookingRequestResultBean getportiso(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		BookingRequestResultBean objBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		
		String vesselId = "", bookingDate = "", sectorId = "",voyage="";
		String tableName="BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = rows.getValue().toString();
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				} else if (rows.getKey() == "voyage") {
					voyage = rows.getValue().toString();
				} else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}

			}
			bookingRequestHeader.setVoyageNo(voyage);
			objBean.setPortisoList(bookingRequestService.getIsoMaster(voyage));
		} catch (Exception e) {
		e.printStackTrace();
		}

		return objBean;
	}

	@SuppressWarnings("rawtypes")
	@RequestMapping("/getportisomaster")
	public @ResponseBody BookingRequestResultBean getportisomaster() throws CustomException {
		BookingRequestResultBean objBean = new BookingRequestResultBean();
		try {
			objBean.setPortisoList(bookingRequestService.getPortIsoMaster());
			objBean.setPortList(bookingRequestService.getPortIsoMap());
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objBean;
	}
	
	
	@SuppressWarnings("rawtypes")
	@RequestMapping("/getportbasedISO")
	public @ResponseBody BookingRequestResultBean getportbasedISO(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		BookingRequestResultBean objBean = new BookingRequestResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestHeader bookingRequestHeader = new BookingRequestHeader();
		
		String vesselId = "", bookingDate = "", sectorId = "",voyage="", portiso="";
		String tableName="BOOKING_REQUEST_HEADER,BOOKING_REQUEST_DETAIL";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = rows.getValue().toString();
				} else if (rows.getKey() == "bookingDate") {
					bookingDate = rows.getValue().toString();
				} else if (rows.getKey() == "voyage") {
					voyage = rows.getValue().toString();
				} else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}
				 else if (rows.getKey() == "portiso") {
					 portiso = rows.getValue().toString();
					}

			}
			bookingRequestHeader.setVoyageNo(voyage);
			objBean.setPortList(bookingRequestService.getpolbasedISO(voyage, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode(),portiso));
		} catch (Exception e) {
		e.printStackTrace();
		}

		return objBean;
	}
	

	@RequestMapping(value = "/polBasedVoyage", method = RequestMethod.POST)
	public @ResponseBody BookingRequestResultBean getBookingBasedPol(@RequestBody BookingFilterBean bookingFilter) {
		return bookingRequestService.getBookingBasedPol(bookingFilter);

	}
	@RequestMapping(value = "/poldraftBasedVoyage", method = RequestMethod.POST)
	public @ResponseBody BookingRequestResultBean getBookingDraftBasedPol(@RequestBody BookingFilterBean bookingFilter) {
		return bookingRequestService.getBookingDraftBasedPol(bookingFilter);

	}


	@RequestMapping(value = "/editbookingRequestPol")
	public @ResponseBody BookingRequestResultBean editBookingReqPol(@RequestParam("bookingRequestId") String bookingRequestId,
			@RequestParam("pol") List<String> pol,@RequestParam("pod") List<String> pod,@RequestParam("slot") String slot) throws Exception {
		// BookingRequestDTO objBookingRequestDTO = new BookingRequestDTO();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {

			bookingRequestResultBean = bookingRequestService.editBookingRequestPol(bookingRequestId, pol,pod,slot);
			String vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
			String sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
			bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			return bookingRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/getVslVoy")
	public @ResponseBody BookingRequestResultBean getVslVoy(@RequestParam("bookReqId") String bookReqId) {
		return bookingRequestService.getVslVoy(bookReqId);

	}
	@RequestMapping(value = "/addDraftBooking")
	public @ResponseBody BookingRequestResultBean addBookingReqDraftInfo(@RequestBody BookingRequestDTO bookingRequestData) {
		// BookingRequestDTO objBookingRequestDTO = new BookingRequestDTO();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			bookingRequestData.setUserId(userDetail.getUserId());
			bookingRequestResultBean = bookingRequestService.addBookingRequestDraft(bookingRequestData);

			if (bookingRequestResultBean.isSuccess()) {
				String vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
				String sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
				bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			// throw new CustomException();
		}
		return bookingRequestResultBean;
	}
	
	@RequestMapping(value = "/editbookingRequestDraftPol")
	public @ResponseBody BookingRequestResultBean editBookingReqDraftPol(@RequestParam("bookingRequestId") String bookingRequestId,
			@RequestParam("pol") List<String> pol) throws Exception {
		// BookingRequestDTO objBookingRequestDTO = new BookingRequestDTO();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {

			bookingRequestResultBean = bookingRequestService.editBookingReqDraftPol(bookingRequestId, pol);
			String vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
			String sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
			bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			return bookingRequestResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}

	}
	
	@RequestMapping("/email")
	public @ResponseBody BookingRequestResultBean email(@RequestBody BookingRequestResultBean objBooking) throws Exception {
		BookingRequestResultBean objresultBean = null;
		objresultBean =   bookingRequestService.email(objBooking);
		System.out.println("result" + objresultBean);
		return objresultBean;

	}
	
	@RequestMapping("/getPodListFORNILLoading")
	public @ResponseBody BookingRequestResultBean getPodListFORNILLoading(@RequestBody String voyageId) throws Exception {
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		
		bookingRequestResultBean.setPodList(bookingRequestService.getpod(voyageId, userDetails.isAgent(), userDetails.getUserPortStr(),userDetails.getCompanyCode()));
		
		return bookingRequestResultBean;

	}
	
	@RequestMapping(value = "/getQuotationList", method = RequestMethod.GET)
    public @ResponseBody BookingRequestResultBean getQuotationList(
            @RequestParam("pol") String pol,
            @RequestParam("vessel") String vessel,
            @RequestParam("voyage") String voyage) {
        
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
        try {
        	bookingRequestResultBean = bookingRequestService.getQuotationList(pol, vessel, voyage);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookingRequestResultBean;
    }
	
	@RequestMapping(value = "/getQuotationDetails", method = RequestMethod.GET)
	public @ResponseBody BookingRequestResultBean getQuotationDetails(@RequestParam("quotNo") String quotationNo,@RequestParam("voyage") String voyageNo ) {
	    
	    BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
	    try {
	        // Fetches pod, mlo, quotation type, and payer (shipper_id)
	        bookingRequestResultBean = bookingRequestService.getQuotationDetails(quotationNo,voyageNo);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return bookingRequestResultBean;
	}
	
	@RequestMapping(value = "/getCustomerSpecificBooking")
	public @ResponseBody BookingRequestResultBean getCustomerSpecificBooking(
			@RequestParam("bookingRequestId") String bookingRequestId,
			@RequestParam(value = "mloCode", required = false) String mloCode) throws Exception {
		
		BookingRequestResultBean bookingRequestResultBean = new BookingRequestResultBean();
		try {
			// Forward the optional mloCode filter into your service layer
			bookingRequestResultBean = bookingRequestService.getCustomerSpecificBooking(bookingRequestId, mloCode);
			
			String vesselId = bookingRequestResultBean.getBookingRequestHeader().getVesselId();
			String sectorId = bookingRequestResultBean.getBookingRequestHeader().getSectorId();
			bookingRequestResultBean.setWeight(bookingRequestService.getweight(vesselId, sectorId));
			return bookingRequestResultBean;
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}
	
	
}
