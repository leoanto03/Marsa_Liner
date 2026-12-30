package com.feedertech.salesmktg.proformainvoicerequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
import com.feedertech.common.util.FileUploadUtillity;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateResultBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationValue;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "proformabooking/summary")
public class ProformaBookingSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProformaBookingSummaryController.class);

	@Autowired
	private ProformaBookingSummaryService bookingSummaryService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Value("${file.upload.serverPath}")
	private String uploadFileSrvPath;

	@Value("${file.upload.absolutePath}")
	private String uploadFileAbsPath;
	
	@RequestMapping("/getReport")
	public @ResponseBody ProformaBookingSummaryResultBean getBookingSummaryReport(@RequestBody ProformaBookingSummary bookingSummary) throws CustomException {

		ProformaBookingSummaryResultBean objbookingSummary = new ProformaBookingSummaryResultBean();
		try {
			objbookingSummary.setlBookingSummary(bookingSummaryService.getBookingSummaryReport(bookingSummary));
			objbookingSummary.setGrandReportList(bookingSummaryService.grandReportList(bookingSummary));

			objbookingSummary.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3586", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objbookingSummary;

	}

	@RequestMapping("/slot")
	public @ResponseBody ProformaBookingSummaryResultBean getslot() throws CustomException {
		ProformaBookingSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = bookingSummaryService.getslot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/vessel")
	public @ResponseBody ProformaBookingSummaryResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		ProformaBookingSummaryResultBean objsummarybean = null;
		try {
			objsummarybean = bookingSummaryService.getvessel(formCode);
			objsummarybean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "proformaBookingSummary.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody ProformaBookingSummaryResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		ProformaBookingSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = bookingSummaryService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/pol")
	public @ResponseBody ProformaBookingSummaryResultBean getpol(@RequestBody String voyageNo) throws CustomException {
		ProformaBookingSummaryResultBean objsummarybean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objsummarybean = bookingSummaryService.getpol(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objsummarybean;
	}

	@RequestMapping("/pod")
	public @ResponseBody ProformaBookingSummaryResultBean getpod(@RequestBody String voyageNo) throws CustomException {
		ProformaBookingSummaryResultBean objsummarybean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objsummarybean = bookingSummaryService.getpod(voyageNo, userDetails.isAgent(), userDetails.getUserPortStr());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objsummarybean;
	}

	@RequestMapping("/service")
	public @ResponseBody List getservice(@RequestBody String voyageNo) throws CustomException {
		List portList = new ArrayList();

		try {
			portList = bookingSummaryService.getservice(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	// get alloaction tues

	@RequestMapping("/getAllocationTeus")
	public @ResponseBody ProformaBookingSummaryResultBean getPriorityLoadingAndSlot(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List allocationList = new ArrayList();
		ProformaBookingSummaryResultBean objBean = new ProformaBookingSummaryResultBean();
		String vesselId = "", sectorId = "";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows.getKey() == "vesselId") {
					vesselId = rows.getValue().toString();
				} else if (rows.getKey() == "sectorId") {
					sectorId = rows.getValue().toString();
				}

			}
			allocationList = bookingSummaryService.getAllocationTeus(vesselId, sectorId);
			objBean.setAllocationList(allocationList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	// get alloaction tues

	@RequestMapping("/getUtilizedTeus")
	public @ResponseBody ProformaBookingSummaryResultBean getUtilizedTeus(@RequestBody ProformaBookingSummary bookingSummary) throws CustomException {
		List utilizedList = new ArrayList();
		ProformaBookingSummaryResultBean objBean = new ProformaBookingSummaryResultBean();
		utilizedList = bookingSummaryService.getUtilizedTeus(bookingSummary);
		objBean.setUtilizedList(utilizedList);

		return objBean;
	}

	// get allocation tues

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ProformaBookingSummaryResultBean exportExcel(@RequestBody ProformaBookingSummaryResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ProformaBookingSummaryResultBean reportBuilderResultBean = new ProformaBookingSummaryResultBean();
		try {
			objWholeData.getHeaderDetails().setVesselName(bookingSummaryService.getVesselNameById(objWholeData.getHeaderDetails().getVesselId()));
			bookingSummaryService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/generateExcelPending", method = RequestMethod.POST)
	public @ResponseBody ProformaBookingSummaryResultBean exportExcelPending(@RequestBody ProformaBookingSummary bookingSummary, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ProformaBookingSummaryResultBean reportBuilderResultBean = new ProformaBookingSummaryResultBean();
		try {
			bookingSummaryService.excellexportPending(bookingSummary, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/sendEmail", method = RequestMethod.POST)
	public @ResponseBody ProformaBookingSummaryResultBean sendEmail(@RequestBody ProformaBookingSummaryResultBean bookingSummaryResultBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		ProformaBookingSummaryResultBean reportBuilderResultBean = new ProformaBookingSummaryResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		String userEmail = userDetail.getEmail();
		String[] ccEmailAddr = bookingSummaryResultBean.getEmail().split(",");
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(new String[] { userEmail });
		email.setCcEmailAddress(ccEmailAddr);
		email.setSubject("Booking summary ");
		email.setBodyText("This is Booking summary  ");
		System.out.println(userEmail);
		try {

			bookingSummaryService.excellexport(bookingSummaryResultBean, ConfigurationProps.exportFilesPath, bookingSummaryResultBean.getFilename());

			String pathName = ConfigurationProps.exportFilesPath + "/" + bookingSummaryResultBean.getFilename() + ".xlsx";
			//TempMailUtility.sendMail(email, pathName);
			MailUtility.sendMail(email, pathName);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;

	}

	@RequestMapping(value = "/sendEmailProforma", method = RequestMethod.POST)
	public @ResponseBody ProformaBookingSummaryResultBean sendEmailProforma(@RequestBody ProformaBookingSummaryResultBean bookingSummaryResultBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		ProformaBookingSummaryResultBean reportBuilderResultBean = new ProformaBookingSummaryResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		String userEmail = userDetail.getEmail();
		String[] ccEmailAddr = bookingSummaryResultBean.getEmail().split(",");
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(new String[] { userEmail });
		email.setCcEmailAddress(ccEmailAddr);
		email.setSubject("Proforma Invoice Request Summary");
		email.setBodyText("This is Proforma Invoice Request Summary");
		System.out.println(userEmail);
		try {

			bookingSummaryService.excellexportProforma(bookingSummaryResultBean, ConfigurationProps.exportFilesPath, bookingSummaryResultBean.getFilename());

			String pathName = ConfigurationProps.exportFilesPath + "/" + bookingSummaryResultBean.getFilename() + ".xlsx";
			//TempMailUtility.sendMail(email, pathName);
			MailUtility.sendMail(email, pathName);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;

	}

	@RequestMapping("/stack")
	public @ResponseBody ProformaBookingSummaryResultBean getStack() throws CustomException {
		ProformaBookingSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = bookingSummaryService.getStack();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping(value = "/draftExcel", method = RequestMethod.POST)
	public @ResponseBody ProformaBookingSummaryResultBean exportDraftBookingExcel(@RequestBody ProformaBookingSummaryResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ProformaBookingSummaryResultBean reportBuilderResultBean = new ProformaBookingSummaryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			ProformaBookingSummary bookingSummary=objWholeData.getHeaderDetails();
			objWholeData.setlBookingSummary(bookingSummaryService.getProvBookingSummaryReport(bookingSummary,userDetails.isAgent(), userDetails.getUserPortStr()));
			if(objWholeData.getlBookingSummary().size() > 0){
				String vesselName=bookingSummaryService.getVesselNameById(objWholeData.getHeaderDetails().getVesselId());
				objWholeData.getHeaderDetails().setVesselName(vesselName);
				bookingSummaryService.excelDraftexport(objWholeData, ConfigurationProps.exportFilesPath);
				reportBuilderResultBean.setSuccess(true);
			}else{
				reportBuilderResultBean.setSuccess(false);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/uploadfile")
	public @ResponseBody ProformaBookingSummaryResultBean uploadfile(MultipartFile file, @RequestParam("bookDtlId")  String bookDtlId) throws CustomException {
		ProformaBookingSummaryResultBean resultBean = new ProformaBookingSummaryResultBean();
		try {
			resultBean.setSuccess(false);
			if (!file.isEmpty()) {
				String uplFileName = FileUploadUtillity.uploadFileHandlerWithOutRandomNumber(file, uploadFileAbsPath, uploadFileSrvPath,
						bookDtlId + "_" + file.getOriginalFilename());
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				ProformaBookingSummary objSurveyorNotificationBean = new ProformaBookingSummary();
				objSurveyorNotificationBean.setDocFile(uplFileName);
				resultBean.setHeaderDetails(objSurveyorNotificationBean);
				if (bookingSummaryService.uploadfile(objSurveyorNotificationBean,bookDtlId)) {
					resultBean.setSuccess(true);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping("/sendProformaInvoiceRequest")
	public @ResponseBody ProformaBookingSummaryResultBean sendProformaInvoiceRequest(@RequestParam("bookDtlId") String bookDtlId, HttpServletRequest request, HttpServletResponse response) throws Exception {
		ProformaBookingSummaryResultBean resultBean = new ProformaBookingSummaryResultBean();
		try {
			resultBean = bookingSummaryService.updateProformaInvoiceRequest(bookDtlId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;

	}	
	
	
	@RequestMapping("/cancelProformaInvoiceRequest")
	public @ResponseBody ProformaBookingSummaryResultBean cancelProformaInvoiceRequest(@RequestParam("bookDtlId") String bookDtlId, HttpServletRequest request, HttpServletResponse response) throws Exception {
		ProformaBookingSummaryResultBean resultBean = new ProformaBookingSummaryResultBean();

		try {
			
			resultBean.setSuccess(bookingSummaryService.cancelProformaInvoiceRequest(bookDtlId));
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		 
		return resultBean;

	}	
	

	@RequestMapping(value = "/ViewList")
	public @ResponseBody ProformaInvoiceGenerateResultBean getViewList(@RequestBody ProformaInvoiceGenerationValue viewlist) throws CustomException {

		ProformaInvoiceGenerationValue invoiceGenerationValue = new ProformaInvoiceGenerationValue();
		ProformaInvoiceGenerateResultBean invoiceGenerateResultBean = new ProformaInvoiceGenerateResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			invoiceGenerateResultBean.setSubmitVesselName(bookingSummaryService.getVesselName(viewlist.getVesselCode()));

			invoiceGenerateResultBean.setSubmitVoyageId(viewlist.getVoyageId());

			invoiceGenerationValue.setCompany_code(userDetails.getCompanyCode());
			invoiceGenerateResultBean.setCountryPayment(viewlist.getCompany_code());

			String comanycode = bookingSummaryService.getcompcodebysector(invoiceGenerateResultBean.getSubmitVoyageId());
			invoiceGenerateResultBean.setCompany(comanycode);

			List countryForInvoicePaymentList = bookingSummaryService.getcountryListForPaymentTermsService();
			invoiceGenerateResultBean.setlCountryCodeForInvoice(countryForInvoicePaymentList);

			invoiceGenerateResultBean.setTaxStatus(bookingSummaryService.getTaxStatuse(viewlist.getVoyageId()));

			ArrayList invoiceList = bookingSummaryService.showInvoiceList(viewlist,"M");

			if (invoiceList.isEmpty()) {
				invoiceGenerateResultBean.setSubmitInvoceGenerateList(new ArrayList());
			} else {

				invoiceGenerateResultBean.setSubmitInvoceGenerateList(invoiceList);
			}
			invoiceGenerateResultBean.setlInvoiceGenarateShowList((ArrayList) invoiceList.get(0));
			invoiceGenerateResultBean.setMessages(invoiceList.get(1).toString());
			invoiceGenerateResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return invoiceGenerateResultBean;
	}
	
	
}
