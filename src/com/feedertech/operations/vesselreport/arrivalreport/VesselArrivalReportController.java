package com.feedertech.operations.vesselreport.arrivalreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationResultBean;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationService;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingService;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/operations/arrivalreport")
public class VesselArrivalReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportController.class);

	@Autowired
	IVesselArrivalReportService vesselArrivalReportService;
	@Autowired
	private VoyageCostingService VoyageCostingService;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
 
	@Autowired
	private EstimatesService estimatesService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	CommonUtilityService commService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@Autowired
	private GFSVoyageIntegrationService gfsvoyageintegrationservice;
	
	/*@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;*/
	
	
	
	@RequestMapping("/vesselList")
	public @ResponseBody VesselArrivalReportResultBean getVesselList(boolean isAgent, String userPort) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getVesselList(isAgent, userPort);
			arrivalReportResultBean.setVslOptrList(commService.getVslOptrList());
		} catch (Exception e) {
			 e.printStackTrace();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody VesselArrivalReportResultBean getVoyageList(@RequestBody VesselArrivalReportBean arrivalReport, boolean isAgent,
			String userPort) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getVoyageList(arrivalReport.getVesselCode(), isAgent, userPort);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	
	@RequestMapping("/voyageListbyTimeframe")
	public @ResponseBody VesselArrivalReportResultBean voyageListbyTimeframe(@RequestBody VesselArrivalReportBean arrivalReport, boolean isAgent,
			String userPort) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.voyageListbyTimeframe(arrivalReport.getVesselCode(),
					arrivalReport.getFromDate(), arrivalReport.getToDate());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	

	@RequestMapping("/portList")
	public @ResponseBody VesselArrivalReportResultBean getPortList(@RequestBody VesselArrivalReportBean arrivalReport) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {

			arrivalReportResultBean = vesselArrivalReportService.getPortList(arrivalReport.getVoyageId(), userDetails.isAgent(),
					userDetails.getUserPortStr());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/arrivalReportList")
	public @ResponseBody VesselArrivalReportResultBean getArrivalReportList(@RequestBody VesselArrivalReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			arrivalReportResultBean = vesselArrivalReportService.getArrivalReportList(arrivalReport, userDetails.isAgent(),
					userDetails.getUserPortStr());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0117", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/checkAlreadyExist")
	public @ResponseBody VesselArrivalReportResultBean checkAlreadyExist(@RequestBody VesselArrivalReportBean arrivalReport) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = new VesselArrivalReportResultBean();
		try {
			arrivalReportResultBean.setSuccess(true);
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			int prevPortSeq = Integer.parseInt(arrivalReport.getPortSeq()) - 1;
		//	String prevPortCode = vesselArrivalReportService.portCode(arrivalReport.getVoyageId(), prevPortSeq);
		//	String displaymsg = vesselArrivalReportService.checkVesselArrivalExists(arrivalReport);
			String previousVoyageId = vesselArrivalReportService.getPreviousVoyage( arrivalReport.getVoyageId());
			boolean previousVoyageCompleted = vesselArrivalReportService.isPreviousVoyageCompleted(arrivalReport.getVoyageId());
			String message = "";
			
			if (!previousVoyageCompleted) {
			    message = "Previous Voyage : "  + previousVoyageId + " is not completed. "
			            + "Please complete Arrival & departure for last port " + "before creating arrival for Voyage : "
			            + arrivalReport.getVoyageId();

			    arrivalReportResultBean.setSuccess(false);
			}
			else {

			    String prevPortCode =
			            vesselArrivalReportService
			                    .portCode(
			                            arrivalReport.getVoyageId(),
			                            prevPortSeq);

			    String displaymsg =
			            vesselArrivalReportService
			                    .checkVesselArrivalExists(
			                            arrivalReport);
			
			if (displaymsg.equals("arrivalmsg")) {
				message = "Arrival Report for the previous Port : " + prevPortCode + ",  Sequence : " + prevPortSeq + ", Voyage : "
						+ arrivalReport.getVoyageId() + " has not been entered.";
				arrivalReportResultBean.setSuccess(false);
				// this condition the vessel previous port is departure or not
			} else if (displaymsg.equals("departuremsg")) {
				message = "The Departure Report for the previous Port : " + prevPortCode + ", Voyage : " + arrivalReport.getVoyageId()
						+ ",  Sequence : " + prevPortSeq + " has not been entered.";
				arrivalReportResultBean.setSuccess(false);
				// the vessel report already exsits
			} else if (displaymsg.equals("arrivalexists")) {
				message = "Arrival Details Already Exists";
				arrivalReportResultBean.setSuccess(false);
			}else if(displaymsg.equals("nextvoyage")) {
				message = "Next Voyage port not allowed!";
				arrivalReportResultBean.setSuccess(false);
			}
			
	}		
			arrivalReportResultBean.setMessage(message);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody VesselArrivalReportResultBean getList(@RequestBody VesselArrivalReportBean arrivalReport) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = new VesselArrivalReportResultBean();
		try {
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			
			String onhiredt = vesselArrivalReportService.checkOnHire(arrivalReport.getVoyageId());
			
			arrivalReport = vesselArrivalReportService.getAddDetails(arrivalReport);
			List<Integer> containerList = vesselArrivalReportService.getContainerList(arrivalReport);
			List<BunkerTypeBean> bunkerTypeList = vesselArrivalReportService.getBunkerTypeList();
			double prevDeptQuantity = vesselArrivalReportService.getBunkerDeptFuelQuantity(arrivalReport);
			arrivalReport.setPrevDeptQuantity(prevDeptQuantity);
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			List<String> berthNumberList = CommonUtil.getBerthNumberList();
			arrivalReportResultBean.setContainerList(containerList);
			arrivalReportResultBean.setBunkerTypeList(bunkerTypeList);
			arrivalReportResultBean.setArrivalReportBean(arrivalReport);
			arrivalReportResultBean.setHoursList(hourList);
			arrivalReportResultBean.setMinuteList(minuteList);
			arrivalReportResultBean.setBerthNumberList(berthNumberList);
			arrivalReportResultBean.setOnHire(onhiredt);
			arrivalReportResultBean.setSuccess(true);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/getbunkerROBValues")
	public @ResponseBody double getBunkerROBDeptFuelQuantity(@RequestBody VesselArrivalReportBean arrivalReport, @RequestParam("bunkerTypeID") String bunkerTypeID) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = new VesselArrivalReportResultBean();
		double prevDeptQuantity = 0;
		try {
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			prevDeptQuantity = vesselArrivalReportService.getBunkerROBDeptFuelQuantity(arrivalReport, bunkerTypeID);
			arrivalReportResultBean.setSuccess(true);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return prevDeptQuantity;
	}

	@RequestMapping("/save")
	public @ResponseBody VesselArrivalReportResultBean insertVesselArrivalReport(@RequestBody VesselArrivalReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			arrivalReport.setCreatedBy(userDetails.getUserId());
			arrivalReportResultBean = vesselArrivalReportService.insertVesslArrivalReport(arrivalReport);
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(arrivalReport.getVoyageId(),"VesselArrivalReportController.insertVesselArrivalReport");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/savecr")
	public @ResponseBody VesselArrivalReportResultBean insertVesselArrivalReportCr(@RequestBody VesselArrivalReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			arrivalReport.setCreatedBy(userDetails.getUserId());
			arrivalReportResultBean = vesselArrivalReportService.insertVesslArrivalReportCr(arrivalReport);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody VesselArrivalReportResultBean editVesselArrivalReport(@RequestBody String arrivalReportId) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = new VesselArrivalReportResultBean();
		try {
			VesselArrivalReportBean arrivalReport = vesselArrivalReportService.getVesselArrivalReport(arrivalReportId);
			arrivalReportResultBean.setArrivalReportBean(arrivalReport);
			List<Integer> containerList = vesselArrivalReportService.getContainerList(arrivalReport);
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			List<String> berthNumberList = CommonUtil.getBerthNumberList();
			arrivalReportResultBean.setContainerList(containerList);
			arrivalReportResultBean.setHoursList(hourList);
			arrivalReportResultBean.setMinuteList(minuteList);
			arrivalReportResultBean.setBerthNumberList(berthNumberList);
			arrivalReportResultBean.setSuccess(true);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody VesselArrivalReportResultBean updateVesselArrivalReport(@RequestBody VesselArrivalReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			arrivalReport.setCreatedBy(userDetails.getUserId());
			arrivalReportResultBean = vesselArrivalReportService.updateVesselArrivalReport(arrivalReport);
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(arrivalReport.getVoyageId(),"VesselArrivalReportController.update");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody VesselArrivalReportResultBean deleteVesselArrivalReport(@RequestBody String arrivalReportId) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			arrivalReportResultBean = vesselArrivalReportService.deleteVesselarrival(arrivalReportId, userDetails.getUserId());
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody VesselArrivalReportResultBean uploadFile(MultipartFile file) throws CustomException {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		String message = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					message = vesselArrivalReportService.uploadFile(file, userDetails.getUserId());

					if (message.equalsIgnoreCase("Excel file uploaded successfully")) {
						resultBean.setSuccess(true);
					} else {
						resultBean.setSuccess(false);
					}

					resultBean.setMessage(message);
				} else {
					resultBean.setSuccess(false);
					message = "Not a valid file format";
					System.out.println("Not a valid file format");
					resultBean.setMessage(message);
				}

			} else {
				resultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping("/search")
	public @ResponseBody VesselArrivalReportResultBean getVoyageList(@RequestBody VesselArrivalReportBean vesselPerf) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.search(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3521","","SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/chartSearch")
	public @ResponseBody VesselArrivalReportResultBean getchartSearch(@RequestBody VesselArrivalReportBean vesselPerf) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getchartSearch(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3521","","LINE CHART");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/compiledChartSearch")
	public @ResponseBody VesselArrivalReportResultBean getCompiledChartSearch(@RequestBody VesselArrivalReportBean vesselPerf) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getCompiledChartSearch(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3521","","COMPILED LINE CHART");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return arrivalReportResultBean;
	}
	
	
	@RequestMapping("/worstPerformerChart")
	public @ResponseBody VesselArrivalReportResultBean getWorstPerformerChart(@RequestBody VesselArrivalReportBean vesselPerf) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getWorstPerformerChart(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestBody VesselArrivalReportBean vesselPerf, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = vesselArrivalReportService.exportExcel(ConfigurationProps.exportFilesPath, vesselPerf);
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3521","","EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportExcelForRef", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcelForRef(@RequestBody VesselArrivalReportBean vesselPerf, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = vesselArrivalReportService.exportExcelForRef(ConfigurationProps.exportFilesPath, vesselPerf);
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3521","","EXPORT EXCEL WITH CALLS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	@RequestMapping("/checkEstimateApproved")
	public @ResponseBody VesselArrivalReportResultBean checkEstimateApproved(@RequestBody String arrivalReportId) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = new VesselArrivalReportResultBean();
		try {
			String arrivalReport = vesselArrivalReportService.checkEstimateApproved(arrivalReportId);
			arrivalReportResultBean.setEstatus(arrivalReport);
			arrivalReportResultBean.setSuccess(true);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping("/checkArrival")
	public @ResponseBody VesselArrivalReportResultBean checkArrival(@RequestBody VesselArrivalReportBean bean) {
		VesselArrivalReportResultBean arrReportResultBean = new VesselArrivalReportResultBean();
		try {
			arrReportResultBean = vesselArrivalReportService.checkDeparture(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return arrReportResultBean;
	}
	
	@RequestMapping(value = "/sendMail")
	public @ResponseBody VesselArrivalReportResultBean sendMail(@RequestBody VesselArrivalReportResultBean arrivalReport,HttpServletRequest request) {
		VesselArrivalReportResultBean arrReportResultBean1 = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		try {
			System.out.println("sendMail cntrl");
			arrReportResultBean1 = vesselArrivalReportService.sendMail(arrivalReport,request);
			arrReportResultBean1.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arrReportResultBean1;
	}
	
	@RequestMapping(value = "/resendMail")
	public @ResponseBody VesselArrivalReportResultBean resendMail(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselArrivalReportResultBean arrReportResultBean1 = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		try {
			System.out.println("resendMail cntrl");
			arrReportResultBean1 = vesselArrivalReportService.resendMail(crreqid,request);
			arrReportResultBean1.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arrReportResultBean1;
	}
	
	
	
	@RequestMapping(value = "/approveLevel1")
	public ModelAndView  approveLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {
			System.out.println("approveLevel1 cntrl");
			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel1(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
			if(vesselArrivalReportResultBean.getErrorMessage() == null){
				
				//obj = new ModelAndView("finance/approvals/vesseldepartureApprove");
				//obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
				
			}
			else{
				
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			}
			approveLevel2(crreqid,request);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/approveLevelManual")
	public @ResponseBody VesselArrivalReportResultBean  approveLevel1(@RequestBody VesselArrivalReportBean bean, HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		ModelAndView obj = null;

		try {
			System.out.println("approveLevelManual cntrl");

			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevelManual(bean,request);
			approveLevel2(bean,request);
			//added
			//approveLevel2(bean,request);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	
	
	@RequestMapping(value = "/rejectLevel1")
	public ModelAndView rejectLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {
			System.out.println("rejectLevel1 cntrl");
			vesselArrivalReportResultBean = vesselArrivalReportService.rejectLevel1(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
			
			if(vesselArrivalReportResultBean.getErrorMessage() == null){
				
				
			//obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
			//obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			}
			else{
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			}
			rejectLevel2(crreqid,request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/rejectLevelManual")
	public @ResponseBody VesselArrivalReportResultBean rejectLevelManual(@RequestBody VesselArrivalReportBean bean,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {
			System.out.println("rejectLevelManual cntrl");
			vesselArrivalReportResultBean = vesselArrivalReportService.rejectLevelManual(bean,request);
			//vesselArrivalReportResultBean.setSuccess(true);
			
			rejectLevel2Manual(bean,request);
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	
	@RequestMapping(value = "/approveLevel2")
	public ModelAndView  approveLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportResultBean vesselArrivalReportResultBean1 = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();

		try {
			//approveLevel1(crreqid,request);
			System.out.println("approveLevel2 cntrl");
			vesselArrivalReportResultBean1 = vesselArrivalReportService.approveLevel1(crreqid,request);
			
			
			
			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel2(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
			
			objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselArrivalReportResultBean.getVoyage_id(), vesselArrivalReportResultBean.getVessel_code(), objlist, false);			
			PortTariffDetailsService.refreshdata(objlist, vesselArrivalReportResultBean.getVessel_code(),vesselArrivalReportResultBean.getVoyage_id());
			agencyTariffDetailsService.refreshData(vesselArrivalReportResultBean.getVoyage_id());
			
			resultBean= estimatesService.getVoyageDetails(vesselArrivalReportResultBean.getVoyage_id());
			resultBean.getEstimates().setVoyageId(vesselArrivalReportResultBean.getVoyage_id());
			resultBean.getEstimates().setPortCode(vesselArrivalReportResultBean.getPortCode());
			resultBean.getEstimates().setPortSeq(vesselArrivalReportResultBean.getPortSeq());
			//isSuccess = vesselArrivalReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
			//isSuccess=	vesselArrivalReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
			//isSuccess =vesselArrivalReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
			//isSuccess = vesselArrivalReportService.PortCostEstimatePass(resultBean.getEstimates());
			if(vesselArrivalReportResultBean.getErrorMessage() == null){

			obj = new ModelAndView("finance/approvals/vesseldepartureApprove");
			obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			
			}
			else{
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/approveLevel2Manual")
	public @ResponseBody VesselArrivalReportResultBean  approveLevel2(@RequestBody VesselArrivalReportBean bean,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportResultBean vesselArrivalReportResultBean1 = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		EstimatesResultBean resultBean1 = new EstimatesResultBean();

		try {
			//adding
			System.out.println("approveLevel2Manual cntrl");
//			vesselArrivalReportResultBean1 = vesselArrivalReportService.approveLevelManual(bean,request);
//			
//			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel2Manual(bean,request);
//			vesselArrivalReportResultBean.setSuccess(true);
			
			vesselArrivalReportResultBean.setVoyage_id(bean.getVoyageId());
			vesselArrivalReportResultBean.setVessel_code(bean.getVesselCode());
			vesselArrivalReportResultBean.setPortSeq(bean.getPortSeq());
			
			
			if(vesselArrivalReportResultBean.getErrorMessage() == null){
				String fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null, vesselArrivalReportResultBean.getVoyage_id(), "FALSE", "NO");
//				String fileName1 = VoyageCostingService.excelExportCapproveLevel1orrection(ConfigurationProps.exportFilesPath, null, vesselArrivalReportResultBean.getVoyage_id(), "FALSE");

				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselArrivalReportResultBean.getVoyage_id(), vesselArrivalReportResultBean.getVessel_code(), objlist, false);			
				PortTariffDetailsService.refreshdata(objlist,vesselArrivalReportResultBean.getVessel_code(),vesselArrivalReportResultBean.getVoyage_id());
				agencyTariffDetailsService.refreshData(vesselArrivalReportResultBean.getVoyage_id());

				resultBean= estimatesService.getVoyageDetails(vesselArrivalReportResultBean.getVoyage_id());
				resultBean.getEstimates().setVoyageId(vesselArrivalReportResultBean.getVoyage_id());
				resultBean.getEstimates().setPortCode(vesselArrivalReportResultBean.getPortCode());
				resultBean.getEstimates().setPortSeq(vesselArrivalReportResultBean.getPortSeq());
//				resultBean1 = vesselArrivalReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
//				vesselArrivalReportResultBean.setEstimatescharterHireCost(resultBean1.getEstimates());
//				resultBean1=	vesselArrivalReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
//				vesselArrivalReportResultBean.setEstimatesbunkerFOCost(resultBean1.getEstimates());
//				resultBean1 =vesselArrivalReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
//				vesselArrivalReportResultBean.setEstimatesbunkerGOCost(resultBean1.getEstimates());
//				resultBean1 = vesselArrivalReportService.PortCostEstimatePass(resultBean.getEstimates());
//				vesselArrivalReportResultBean.setEstimates(resultBean1.getEstimates());
				
				vesselArrivalReportResultBean = vesselArrivalReportService.approveestimatesCharterBunkerFoBunkerGoPortCost(resultBean.getEstimates());
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	@RequestMapping(value = "/approve2")
	public @ResponseBody VesselArrivalReportResultBean  approve2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		try {
			System.out.println("approve2 cntrl");
			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel2(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevel2Manual")
	public @ResponseBody VesselArrivalReportResultBean rejectLevel2Manual(@RequestBody VesselArrivalReportBean bean,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselDepartureReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportResultBean vesselArrivalReportResultBean1 = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {
			System.out.println("rejectLevel2Manual cntrl");
			
			vesselArrivalReportResultBean1 = vesselArrivalReportService.rejectLevelManual(bean,request);

			vesselDepartureReportResultBean = vesselArrivalReportService.rejectLevel2Manual(bean,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevel2")
	public ModelAndView rejectLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselDepartureReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportResultBean vesselDepartureReportResultBean1 = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {
			System.out.println("rejectLevel2 cntrl");
			vesselDepartureReportResultBean1 = vesselArrivalReportService.rejectLevel1(crreqid,request);
			
			vesselDepartureReportResultBean = vesselArrivalReportService.rejectLevel2(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			
			if(vesselDepartureReportResultBean.getErrorMessage() == null){

				obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
				obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
				
				}
				else{
					obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
					obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
				}
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	
	@RequestMapping("/vesselarrlist")
	public @ResponseBody VesselArrivalReportResultBean vesselarrlist() throws CustomException {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			try {
				resultBean.setVesselarrlist(vesselArrivalReportService.getVesselarrlist());		
				resultBean.setUserId(userDetails.getUserId());
				resultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3577", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		
		return resultBean;
	}
	
	@RequestMapping(value = "/editArrival")
	public @ResponseBody VesselArrivalReportResultBean  editArrival(@RequestParam ("id") Integer crreqid) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		try {

			vesselArrivalReportResultBean = vesselArrivalReportService.editArrival(crreqid);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	@RequestMapping(value = "/viewArrival")
	public @ResponseBody VesselArrivalReportResultBean  viewArrival(@RequestParam ("id") Integer crreqid) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportBean arrivalReport = new VesselArrivalReportBean();
		boolean isSuccess = false;
		try {

			vesselArrivalReportResultBean = vesselArrivalReportService.viewArrival(crreqid);
			int count = vesselArrivalReportService.logcount(vesselArrivalReportResultBean.getArrival_id());

			if(count !=0){
			if(vesselArrivalReportResultBean.getEstatus().equalsIgnoreCase("Pending")){
				 arrivalReport = vesselArrivalReportService.getVesselArrivalReport(vesselArrivalReportResultBean.getArrival_id());

			}else{
			 arrivalReport = vesselArrivalReportService.getVesselArrivalReportlog(vesselArrivalReportResultBean.getArrival_id());
			}
			}else{
				 arrivalReport = vesselArrivalReportService.getVesselArrivalReport(vesselArrivalReportResultBean.getArrival_id());

			}
			vesselArrivalReportResultBean.setOldarrivalReportBean(arrivalReport);
			List<Integer> containerList = vesselArrivalReportService.getContainerList(arrivalReport);
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			List<String> berthNumberList = CommonUtil.getBerthNumberList();
			vesselArrivalReportResultBean.setContainerList(containerList);
			vesselArrivalReportResultBean.setHoursList(hourList);
			vesselArrivalReportResultBean.setMinuteList(minuteList);
			vesselArrivalReportResultBean.setBerthNumberList(berthNumberList);
			vesselArrivalReportResultBean.setSuccess(true);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	@RequestMapping(value = "/finalapprove")
	public @ResponseBody VesselArrivalReportResultBean  finalapprove(@RequestBody VesselArrivalReportBean bean,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		EstimatesResultBean resultBean1 = new EstimatesResultBean();
		VesselArrivalReportBean bean2 = new VesselArrivalReportBean();
		try {
			System.out.println("finalapprove cntrl");
			
			
			
			if(vesselArrivalReportResultBean.getErrorMessage() == null){
				/*String fileName = VoyageCostingService.excelExport(ConfigurationProps.exportFilesPath, null, vesselArrivalReportResultBean.getVoyage_id(), "FALSE");
				String fileName1 = VoyageCostingService.excelExportCorrection(ConfigurationProps.exportFilesPath, null, vesselArrivalReportResultBean.getVoyage_id(), "FALSE");

				List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
				
				PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselArrivalReportResultBean.getVoyage_id(), vesselArrivalReportResultBean.getVessel_code(), objlist);			
				PortTariffDetailsService.refreshdata(objlist,vesselArrivalReportResultBean.getVessel_code(),vesselArrivalReportResultBean.getVoyage_id());
				agencyTariffDetailsService.refreshData(vesselArrivalReportResultBean.getVoyage_id());*/

				resultBean= estimatesService.getVoyageDetails(bean.getVoyageId());
				resultBean.getEstimates().setVoyageId(bean.getVoyageId());
				resultBean.getEstimates().setPortCode(bean.getPortCode());
				resultBean.getEstimates().setPortSeq(bean.getPortSeq());
				resultBean1 = vesselArrivalReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
				bean2.setEstimatescharterHireCost(resultBean1.getEstimates());
				resultBean1=	vesselArrivalReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
				bean2.setEstimatesbunkerFOCost(resultBean1.getEstimates());
				resultBean1 =vesselArrivalReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
				bean2.setEstimatesbunkerGOCost(resultBean1.getEstimates());
				resultBean1 = vesselArrivalReportService.PortCostEstimatePass(resultBean.getEstimates());
				bean2.setEstimates(resultBean1.getEstimates());
				
				vesselArrivalReportResultBean = vesselArrivalReportService.approveLevelManual(bean,request);
				
				vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel2Manual(bean,bean2,request);
				
//				vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel2ManualAgentMailSent(bean,request);
				
				vesselArrivalReportResultBean.setSuccess(true);
				
				resultBean1 = vesselArrivalReportService.approveestimatesCharterHireCostJVPOSTING(resultBean.getEstimates());
				resultBean1=	vesselArrivalReportService.approveestimatesBunkerFOCostJVPOSTING(resultBean.getEstimates());
				resultBean1 =vesselArrivalReportService.approveestimatesBunkerGOCostJVPOSTING(resultBean.getEstimates());
				resultBean1 = vesselArrivalReportService.PortCostEstimatePassJVPOSTING(resultBean.getEstimates());
				vesselArrivalReportResultBean.setEstimates(resultBean1.getEstimates());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	
	@RequestMapping(value = "/finalreject")
	public @ResponseBody VesselArrivalReportResultBean  finalreject(@RequestBody VesselArrivalReportBean bean,HttpServletRequest request) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		EstimatesResultBean resultBean1 = new EstimatesResultBean();

		try {
			System.out.println("finalreject cntrl");
			
			vesselArrivalReportResultBean = vesselArrivalReportService.finalreject(bean,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
			
//			if(vesselArrivalReportResultBean.getErrorMessage() == null){
//				String fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null, vesselArrivalReportResultBean.getVoyage_id(), "FALSE", "NO");
////String fileName1 = VoyageCostingService.excelExportCorrection(ConfigurationProps.exportFilesPath, null, vesselArrivalReportResultBean.getVoyage_id(), "FALSE");
//
//				List<PortTariffDetailsBean> objlist=new ArrayList<>();
//				
//				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselArrivalReportResultBean.getVoyage_id(), vesselArrivalReportResultBean.getVessel_code(), objlist, false);			
//				PortTariffDetailsService.refreshdata(objlist,vesselArrivalReportResultBean.getVessel_code(),vesselArrivalReportResultBean.getVoyage_id());
//				agencyTariffDetailsService.refreshData(vesselArrivalReportResultBean.getVoyage_id());
//
//				
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	
	}
	
	@RequestMapping("/vesselListByPort")
	public @ResponseBody VesselArrivalReportResultBean vesselListByPort(@RequestParam ("port") String port) throws CustomException {
		VesselArrivalReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.vesselListByPort(port);
 		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}
	
}
