package com.feedertech.salesmktg.bksummary;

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
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryService;

@Controller
@RequestMapping(value = "booking/summary")
public class BookingSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BookingSummaryController.class);

	@Autowired
	private BookingSummaryService bookingSummaryService;

	@Autowired
	private LoadingSummaryService objLoadingSummaryService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	ServletContext context;

	@Value("${file.upload.serverPath}")
	private String uploadFileSrvPath;

	@Value("${file.upload.absolutePath}")
	private String uploadFileAbsPath;
	
	@RequestMapping("/getReport")
	public @ResponseBody BookingSummaryResultBean getBookingSummaryReport(@RequestBody BookingSummary bookingSummary) throws CustomException {

		BookingSummaryResultBean objbookingSummary = new BookingSummaryResultBean();
		try {
			objbookingSummary.setlBookingSummary(bookingSummaryService.getBookingSummaryReport(bookingSummary));
			objbookingSummary.setGrandReportList(bookingSummaryService.grandReportList(bookingSummary));
			objbookingSummary.setChecking(bookingSummaryService.getvoyagecheck(bookingSummary));
			objbookingSummary.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0144", "", "Get Summary");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objbookingSummary;

	}

	@RequestMapping("/slot")
	public @ResponseBody BookingSummaryResultBean getslot() throws CustomException {
		BookingSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = bookingSummaryService.getslot();
			objsummarybean.setSubSlotList( objLoadingSummaryService.getSubslotList());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/vessel")
	public @ResponseBody BookingSummaryResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		BookingSummaryResultBean objsummarybean = null;
		try {
			objsummarybean = bookingSummaryService.getvessel(formCode);
			objsummarybean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "bookingSummary.xml"));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody BookingSummaryResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		BookingSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = bookingSummaryService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/pol")
	public @ResponseBody BookingSummaryResultBean getpol(@RequestBody String voyageNo) throws CustomException {
		BookingSummaryResultBean objsummarybean = null;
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
	public @ResponseBody BookingSummaryResultBean getpod(@RequestBody String voyageNo) throws CustomException {
		BookingSummaryResultBean objsummarybean = null;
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
	public @ResponseBody BookingSummaryResultBean getPriorityLoadingAndSlot(@RequestBody HashMap<String, Object> dataObject) throws CustomException {
		List allocationList = new ArrayList();
		BookingSummaryResultBean objBean = new BookingSummaryResultBean();
		String vesselId = "", sectorId = "";
		try {
			for (Entry<String, Object> rows : dataObject.entrySet()) {
				if (rows != null) {
					if (rows.getValue() != null && rows.getKey() == "vesselId") {
						vesselId = rows.getValue().toString();
					} else if (rows.getValue() != null && rows.getKey() == "sectorId") {
						sectorId = rows.getValue().toString();
					}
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
	public @ResponseBody BookingSummaryResultBean getUtilizedTeus(@RequestBody BookingSummary bookingSummary) throws CustomException {
		List utilizedList = new ArrayList();
		BookingSummaryResultBean objBean = new BookingSummaryResultBean();
		utilizedList = bookingSummaryService.getUtilizedTeus(bookingSummary);
		objBean.setUtilizedList(utilizedList);

		return objBean;
	}

	// get allocation tues

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody BookingSummaryResultBean exportExcel(@RequestBody BookingSummaryResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BookingSummaryResultBean reportBuilderResultBean = new BookingSummaryResultBean();
		try {
			objWholeData.getHeaderDetails().setVesselName(bookingSummaryService.getVesselNameById(objWholeData.getHeaderDetails().getVesselId()));
			bookingSummaryService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null,"");
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0144", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/generateExcelWhl", method = RequestMethod.POST)
	public @ResponseBody BookingSummaryResultBean generateExcelWhl(@RequestBody BookingSummaryResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BookingSummaryResultBean reportBuilderResultBean = new BookingSummaryResultBean();
		try {
			objWholeData.getHeaderDetails().setVesselName(bookingSummaryService.getVesselNameById(objWholeData.getHeaderDetails().getVesselId()));
			bookingSummaryService.excellexportWHL(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0144", "", "WHL Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/generateExcelEVG", method = RequestMethod.POST)
	public @ResponseBody BookingSummaryResultBean generateExcelEVG(@RequestBody BookingSummaryResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BookingSummaryResultBean reportBuilderResultBean = new BookingSummaryResultBean();
		try {
			String fileName = "BookingSummaryEVG";
			objWholeData.getHeaderDetails().setVesselName(bookingSummaryService.getVesselNameById(objWholeData.getHeaderDetails().getVesselId()));
			bookingSummaryService.excellexportEVG(objWholeData, ConfigurationProps.exportFilesPath, fileName);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0144", "", "EVG Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/sendEmail", method = RequestMethod.POST)
	public @ResponseBody BookingSummaryResultBean sendEmail(@RequestBody BookingSummaryResultBean bookingSummaryResultBean,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		BookingSummaryResultBean reportBuilderResultBean = new BookingSummaryResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Email email = new Email();
		String userEmail = userDetail.getEmail();
		String[] ccEmailAddr = bookingSummaryResultBean.getEmail().split(",");
		email.setFromEmailAddress(userEmail);
		email.setToEmailAddress(ccEmailAddr);
		email.setCcEmailAddress(new String[] { userEmail });
		BookingSummary header = bookingSummaryResultBean.getHeaderDetails();

		String voyageNo = header.getVoyageNo();
		String sectorId = header.getSectorId();

		String vesselName = "";
		String pols = "";

		if (bookingSummaryResultBean.getlBookingSummary() != null
		        && bookingSummaryResultBean.getlBookingSummary().size() > 0) {

		    vesselName = bookingSummaryResultBean.getlBookingSummary().get(0).getVesselName();
		}

		if (header.getPolMultiSelectList() != null) {

		    for (int i = 0; i < header.getPolMultiSelectList().size(); i++) {

		        String pol = header.getPolMultiSelectList().get(i);

		        if (pol.contains("-")) {
		            pol = pol.substring(pol.indexOf("-") + 1);
		        }

		        if (i == 0) {
		            pols = pol;
		        } else {
		            pols = pols + ", " + pol;
		        }
		    }
		}

		String subject = "BOOKING SUMMARY - "
		        + vesselName + " "
		        + voyageNo
		        + " - "
		        + sectorId + " Service"
		        + "; POL - "
		        + pols;

		email.setSubject(subject);

		System.out.println("Subject : " + subject);
		email.setBodyText("This is Booking summary  ");
		System.out.println(userEmail);
		try {

			bookingSummaryService.excellexport(bookingSummaryResultBean, ConfigurationProps.exportFilesPath, bookingSummaryResultBean.getFilename(),"");

			String pathName = ConfigurationProps.exportFilesPath + "/" + bookingSummaryResultBean.getFilename() + ".xlsx";
			MailUtility.sendMail(email, pathName);

			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;

	}

	@RequestMapping("/stack")
	public @ResponseBody BookingSummaryResultBean getStack() throws CustomException {
		BookingSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = bookingSummaryService.getStack();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping(value = "/draftExcel", method = RequestMethod.POST)
	public @ResponseBody BookingSummaryResultBean exportDraftBookingExcel(@RequestBody BookingSummaryResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		BookingSummaryResultBean reportBuilderResultBean = new BookingSummaryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			BookingSummary bookingSummary=objWholeData.getHeaderDetails();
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
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0144", "", "Export Draft Booking Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/uploadfile")
	public @ResponseBody BookingSummaryResultBean uploadfile(MultipartFile file, @RequestParam("bookDtlId")  String bookDtlId) throws CustomException {
		BookingSummaryResultBean resultBean = new BookingSummaryResultBean();
		try {
			resultBean.setSuccess(false);
			if (!file.isEmpty()) {
				String uplFileName = FileUploadUtillity.uploadFileHandlerWithOutRandomNumber(file, uploadFileAbsPath, uploadFileSrvPath,
						bookDtlId + "_" + file.getOriginalFilename());
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				BookingSummary objSurveyorNotificationBean = new BookingSummary();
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
	
	@RequestMapping(value = "/provisionalAmountgenerateExcel", method = RequestMethod.POST)
	public @ResponseBody BookingSummaryResultBean provisionalAmountgenerateExcel(@RequestBody BookingSummary bookingSummary) throws CustomException {
		BookingSummaryResultBean objbookingSummary = new BookingSummaryResultBean();
		try {
			
			objbookingSummary.setlBookingSummary(bookingSummaryService.getBookingSummaryReportNew(bookingSummary));
			objbookingSummary.setGrandReportList(bookingSummaryService.grandReportListNew(bookingSummary));
			objbookingSummary.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "provisionalAmountSummary.xml"));
			bookingSummaryService.excellexportNew(objbookingSummary, ConfigurationProps.exportFilesPath, null,"",bookingSummary);
			objbookingSummary.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3817", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objbookingSummary;
	}
}
