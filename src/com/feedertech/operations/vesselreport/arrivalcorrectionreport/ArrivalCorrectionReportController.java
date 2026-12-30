package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/operations/arrivalcorrectionreport")
public class ArrivalCorrectionReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ArrivalCorrectionReportController.class);

	@Autowired
	IArrivalCorrectionReportService vesselArrivalReportService;

	@Autowired
	private EstimatesService estimatesService;
	
	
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
	public @ResponseBody ArrivalCorrectionReportResultBean getVesselList(boolean isAgent, String userPort) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getVesselList(isAgent, userPort);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody ArrivalCorrectionReportResultBean getVoyageList(@RequestBody ArrivalCorrectionReportBean arrivalReport, boolean isAgent,
			String userPort) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getVoyageList(arrivalReport.getVesselCode(), isAgent, userPort);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/portList")
	public @ResponseBody ArrivalCorrectionReportResultBean getPortList(@RequestBody ArrivalCorrectionReportBean arrivalReport) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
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
	public @ResponseBody ArrivalCorrectionReportResultBean getArrivalReportList(@RequestBody ArrivalCorrectionReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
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

		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/checkAlreadyExist")
	public @ResponseBody ArrivalCorrectionReportResultBean checkAlreadyExist(@RequestBody ArrivalCorrectionReportBean arrivalReport) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = new ArrivalCorrectionReportResultBean();
		try {
			arrivalReportResultBean.setSuccess(true);
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
			int prevPortSeq = Integer.parseInt(arrivalReport.getPortSeq()) - 1;
			String prevPortCode = vesselArrivalReportService.portCode(arrivalReport.getVoyageId(), prevPortSeq);
			String displaymsg = vesselArrivalReportService.checkVesselArrivalExists(arrivalReport);
			String message = "";
			if (displaymsg == "arrivalmsg") {
				message = "Arrival Report for the previous Port : " + prevPortCode + ",  Sequence : " + prevPortSeq + ", Voyage : "
						+ arrivalReport.getVoyageId() + " has not been entered.";
				arrivalReportResultBean.setSuccess(false);
				// this condition the vessel previous port is departure or not
			} else if (displaymsg == "departuremsg") {
				message = "The Departure Report for the previous Port : " + prevPortCode + ", Voyage : " + arrivalReport.getVoyageId()
						+ ",  Sequence : " + prevPortSeq + " has not been entered.";
				arrivalReportResultBean.setSuccess(false);
				// the vessel report already exsits
			} else if (displaymsg == "arrivalexists") {
				message = "Arrival Details Already Exists";
				arrivalReportResultBean.setSuccess(false);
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
	public @ResponseBody ArrivalCorrectionReportResultBean getList(@RequestBody ArrivalCorrectionReportBean arrivalReport) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = new ArrivalCorrectionReportResultBean();
		try {
			String port = arrivalReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				arrivalReport.setPortCode(portValues[1]);
				arrivalReport.setPortSeq(portValues[0]);
			}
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
			arrivalReportResultBean.setSuccess(true);
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody ArrivalCorrectionReportResultBean insertVesselArrivalReport(@RequestBody ArrivalCorrectionReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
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
			
			
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(arrivalReport.getVoyageId(),"ArrivalCorrectionReportController.insertVesselArrivalReport");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			
		} catch (Exception e) {
			arrivalReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return arrivalReportResultBean;
	}

	@RequestMapping("/savecr")
	public @ResponseBody ArrivalCorrectionReportResultBean insertVesselArrivalReportCr(@RequestBody ArrivalCorrectionReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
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
	public @ResponseBody ArrivalCorrectionReportResultBean editVesselArrivalReport(@RequestBody String arrivalReportId) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = new ArrivalCorrectionReportResultBean();
		try {
			ArrivalCorrectionReportBean arrivalReport = vesselArrivalReportService.getVesselArrivalReport(arrivalReportId);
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
	public @ResponseBody ArrivalCorrectionReportResultBean updateVesselArrivalReport(@RequestBody ArrivalCorrectionReportBean arrivalReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			arrivalReport.setCreatedBy(userDetails.getUserId());
			arrivalReportResultBean = vesselArrivalReportService.updateVesselArrivalReport(arrivalReport);
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(arrivalReport.getVoyageId(),"ArrivalCorrectionReportController.updateVesselArrivalReport");// Voyage Sync for AD ports.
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
	public @ResponseBody ArrivalCorrectionReportResultBean deleteVesselArrivalReport(@RequestBody String arrivalReportId) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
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
	public @ResponseBody ArrivalCorrectionReportResultBean uploadFile(MultipartFile file) throws CustomException {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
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
	public @ResponseBody ArrivalCorrectionReportResultBean getVoyageList(@RequestBody ArrivalCorrectionReportBean vesselPerf) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.search(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestBody ArrivalCorrectionReportBean vesselPerf, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = vesselArrivalReportService.exportExcel(ConfigurationProps.exportFilesPath, vesselPerf);
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/exportExcelForRef", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcelForRef(@RequestBody ArrivalCorrectionReportBean vesselPerf, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {

			isSuccess = vesselArrivalReportService.exportExcelForRef(ConfigurationProps.exportFilesPath, vesselPerf);
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	@RequestMapping("/checkEstimateApproved")
	public @ResponseBody ArrivalCorrectionReportResultBean checkEstimateApproved(@RequestBody String arrivalReportId) throws CustomException {
		ArrivalCorrectionReportResultBean arrivalReportResultBean = new ArrivalCorrectionReportResultBean();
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
	public @ResponseBody ArrivalCorrectionReportResultBean checkArrival(@RequestBody ArrivalCorrectionReportBean bean) {
		ArrivalCorrectionReportResultBean arrReportResultBean = new ArrivalCorrectionReportResultBean();
		try {
			arrReportResultBean = vesselArrivalReportService.checkDeparture(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return arrReportResultBean;
	}
	
	@RequestMapping(value = "/sendMail")
	public @ResponseBody ArrivalCorrectionReportResultBean sendMail(@RequestBody ArrivalCorrectionReportResultBean arrivalReport,HttpServletRequest request) {
		ArrivalCorrectionReportResultBean arrReportResultBean1 = new ArrivalCorrectionReportResultBean();
		boolean isSuccess = false;
		try {

			arrReportResultBean1 = vesselArrivalReportService.sendMail(arrivalReport,request);
			arrReportResultBean1.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arrReportResultBean1;
	}
	
	
	
	@RequestMapping(value = "/approveLevel1")
	public ModelAndView  approveLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel1(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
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
	
	@RequestMapping(value = "/rejectLevel1")
	public ModelAndView rejectLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			vesselArrivalReportResultBean = vesselArrivalReportService.rejectLevel1(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
			
			if(vesselArrivalReportResultBean.getErrorMessage() == null){

				
			obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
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
	
	@RequestMapping(value = "/approveLevel2")
	public ModelAndView  approveLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {

			vesselArrivalReportResultBean = vesselArrivalReportService.approveLevel2(crreqid,request);
			vesselArrivalReportResultBean.setSuccess(true);
			
			List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
			
			objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselArrivalReportResultBean.getVoyage_id(), vesselArrivalReportResultBean.getVessel_code(), objlist, false);			
			PortTariffDetailsService.refreshdata(objlist,vesselArrivalReportResultBean.getVoyage_id(), vesselArrivalReportResultBean.getVessel_code());
			agencyTariffDetailsService.refreshData(vesselArrivalReportResultBean.getVoyage_id());
			
			resultBean= estimatesService.getVoyageDetails(vesselArrivalReportResultBean.getVoyage_id());
			resultBean.getEstimates().setVoyageId(vesselArrivalReportResultBean.getVoyage_id());
			resultBean.getEstimates().setPortCode(vesselArrivalReportResultBean.getPortCode());
			resultBean.getEstimates().setPortSeq(vesselArrivalReportResultBean.getPortSeq());
			isSuccess = vesselArrivalReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
			isSuccess=	vesselArrivalReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
			isSuccess =vesselArrivalReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
			isSuccess = vesselArrivalReportService.PortCostEstimatePass(resultBean.getEstimates());
			if(vesselArrivalReportResultBean.getErrorMessage() == null){

			obj = new ModelAndView("finance/approvals/vesseldepartureApprove");
			obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			
			}
			else{
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselArrivalReportResultBean);
			}
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselArrivalReportResultBean.getVoyage_id(),"ArrivalCorrectionReportController.approveLevel2");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/rejectLevel2")
	public ModelAndView rejectLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		ArrivalCorrectionReportResultBean vesselDepartureReportResultBean = new ArrivalCorrectionReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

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
	@RequestMapping("/checkcorrectionrequest")
	public @ResponseBody boolean CheckCorrectionRequest(@RequestBody String arrivalReportId) throws CustomException {
		boolean crreq = false;
		try {
			crreq= vesselArrivalReportService.CheckCorrectionRequest(arrivalReportId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return crreq;
	}

}
