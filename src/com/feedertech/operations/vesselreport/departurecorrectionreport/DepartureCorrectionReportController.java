package com.feedertech.operations.vesselreport.departurecorrectionreport;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportResultBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/operations/departurecorrectionreport")
public class DepartureCorrectionReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DepartureCorrectionReportController.class);

	@Autowired
	DepartureCorrectionReportService vesselDepartureReportService;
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

	@RequestMapping("/vesselList")
	public @ResponseBody DepartureCorrectionReportResultBean getVesselList() throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		try {
			departureReportResultBean = vesselDepartureReportService.getVesselList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody DepartureCorrectionReportResultBean getVoyageList(@RequestBody DepartureCorrectionReportBean departureReport) throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		try {
			departureReportResultBean = vesselDepartureReportService.getVoyageList(departureReport.getVesselCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return departureReportResultBean;
	}

	@RequestMapping("/portList")
	public @ResponseBody DepartureCorrectionReportResultBean getPortList(@RequestBody DepartureCorrectionReportBean departureReport) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		try {
			departureReportResultBean = vesselDepartureReportService.getPortList(departureReport.getVoyageId(), userDetails.isAgent(),
					userDetails.getUserPortStr());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return departureReportResultBean;
	}

	@RequestMapping("/departureReportList")
	public @ResponseBody DepartureCorrectionReportResultBean getDepartureReportList(@RequestBody DepartureCorrectionReportBean departureReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		try {
			String port = departureReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				departureReport.setPortCode(portValues[1]);
				departureReport.setPortSeq(portValues[0]);
			}
			departureReportResultBean = vesselDepartureReportService.getDepartureReportList(departureReport, userDetails.isAgent(),
					userDetails.getUserPortStr());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return departureReportResultBean;
	}

	@RequestMapping("/checkAlreadyExist")
	public @ResponseBody DepartureCorrectionReportResultBean checkAlreadyExist(@RequestBody DepartureCorrectionReportBean departureReport)
			throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = new DepartureCorrectionReportResultBean();
		try {
			departureReportResultBean.setSuccess(true);
			String port = departureReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				departureReport.setPortCode(portValues[1]);
				departureReport.setPortSeq(portValues[0]);
			}
			String message = "";
			boolean alreadyDepartureExist = vesselDepartureReportService.checkDepartureExist(departureReport);
			boolean alreadyArrivalExist = vesselDepartureReportService.checkArrivalExist(departureReport);
			if (alreadyDepartureExist == true) {
				message = "Already  Departured for corresponding Voyage" + departureReport.getVoyageId() + " Vessel:"
						+ departureReport.getVesselName() + "";
				departureReportResultBean.setSuccess(false);
			} else if (alreadyArrivalExist == true) {
				message = "Does not have Arrival Report for this Voyage :" + departureReport.getVoyageId() + " vessel :"
						+ departureReport.getVesselName() + "  Port: " + departureReport.getPortCode() + "  Sequence :"
						+ departureReport.getPortSeq() + "";
				departureReportResultBean.setSuccess(false);
			}
			departureReportResultBean.setMessage(message);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody DepartureCorrectionReportResultBean getList(@RequestBody DepartureCorrectionReportBean departureReport) {
		DepartureCorrectionReportResultBean departureReportResultBean = new DepartureCorrectionReportResultBean();
		try {
			
			
			String port = departureReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				departureReport.setPortCode(portValues[1]);
				departureReport.setPortSeq(portValues[0]);
			}
			List<Integer> noOfTugsForSailing = new ArrayList<>();
			for (int index = 0; index <= 8; index++) {
				noOfTugsForSailing.add(index);
			}
			departureReport.setNoOfTugsForSailingList(noOfTugsForSailing);

			List<Integer> portStayDays = new ArrayList<>();
			for (int index = 0; index <= 31; index++) {
				portStayDays.add(index);
			}
			departureReport.setPortStayDaysList(portStayDays);

			List<Integer> portStayHours = new ArrayList<>();
			for (int index = 0; index <= 23; index++) {
				portStayHours.add(index);
			}
			departureReport.setPortStayTimeList(portStayHours);

			DepartureCorrectionReportBean departureReport1 = vesselDepartureReportService.getVesselDepartureReportFromSPCA(departureReport);
			departureReport.setDepartureDate(departureReport1.getDepartureDate());
			departureReport.setVesselUnberthed(departureReport1.getVesselUnberthed());
			departureReport.setCompletedLoading(departureReport1.getCompletedLoading());
			departureReport.setPobForSailing(departureReport1.getPobForSailing());
			departureReport.setEtaNextPort(departureReport1.getEtaNextPort());
			departureReport.setFoConsumpionQty(departureReport1.getFoConsumpionQty());
			departureReport.setGoConsumptionQty(departureReport1.getGoConsumptionQty());
			departureReport.setSpeed(departureReport1.getSpeed());
			departureReport.setHatchCoverMoves(departureReport1.getHatchCoverMoves());
			departureReport.setDftAft(departureReport1.getDftAft());
			departureReport.setDftFwd(departureReport1.getDftFwd());
			
			String nextPort = vesselDepartureReportService.getNextPort(departureReport.getVoyageId(), Integer.parseInt(departureReport.getPortSeq()));
			departureReport.setNextport(nextPort);
			DepartureCorrectionReportBean vesselbean = vesselDepartureReportService.getVesselSpeed(departureReport.getVesselCode());
			departureReport.setSpeed(vesselbean.getSpeed());
			departureReport.setVesselName(vesselbean.getVesselName());
			List<BunkerTypeBean> bunkerRateList = vesselDepartureReportService.getbunkerquantity(departureReport);
			departureReport.setBunkerTypeList(bunkerRateList);

			boolean countStatus = vesselDepartureReportService.getCountStatus(departureReport);

			if (countStatus) {
				departureReport.setCountStatus(1);
				List<List<Integer>> containerList = vesselDepartureReportService.getContainerList(departureReport);
				departureReport.setContainerLoadList(containerList.get(0));
				departureReport.setContainerDischargeList(containerList.get(1));
				departureReport.setContainerBoardList(containerList.get(2));
			}
			double robQuantity = vesselDepartureReportService.getArrivalRobQuantity(departureReport);
			departureReport.setRobQuantity(robQuantity);
			departureReport.setCompany(commService.getCompanyByVoyage(departureReport.getVoyageId()));
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			departureReportResultBean.setHourList(hourList);
			departureReportResultBean.setMinuteList(minuteList);
			departureReportResultBean.setDepartureReportBean(departureReport);
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
		}
		return departureReportResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody DepartureCorrectionReportResultBean insertVesselDepartureReport(@RequestBody DepartureCorrectionReportBean vesselDepartureReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			String port = vesselDepartureReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				vesselDepartureReport.setPortCode(portValues[1]);
				vesselDepartureReport.setPortSeq(portValues[0]);
			}
			String sailingDelay = "";
			if (vesselDepartureReport.getSailingDelayHrs() != null && !vesselDepartureReport.getSailingDelayHrs().isEmpty()) {
				sailingDelay = vesselDepartureReport.getSailingDelayHrs();
			} else {
				sailingDelay = "00";
			}
			if (vesselDepartureReport.getSailingDelayMin() != null && !vesselDepartureReport.getSailingDelayMin().isEmpty()) {
				sailingDelay = sailingDelay + ":" + vesselDepartureReport.getSailingDelayMin();
			} else {
				if (!sailingDelay.equals("00")) {
					sailingDelay = sailingDelay + ":" + "00";
				} else {
					sailingDelay = null;
				}
			}
			String operationalDelay = "";
			if (vesselDepartureReport.getOperationalDelayHrs() != null && !vesselDepartureReport.getOperationalDelayHrs().isEmpty()) {
				operationalDelay = vesselDepartureReport.getOperationalDelayHrs();
			} else {
				operationalDelay = "00";
			}
			if (vesselDepartureReport.getOperationalDelayMin() != null && !vesselDepartureReport.getOperationalDelayMin().isEmpty()) {
				operationalDelay = operationalDelay + ":" + vesselDepartureReport.getOperationalDelayMin();
			} else {
				if (!operationalDelay.equals("00")) {
					operationalDelay = operationalDelay + ":" + "00";
				} else {
					operationalDelay = null;
				}
			}
			String vesselRelatedDelay = "";
			if (vesselDepartureReport.getVesselRelatedHrs() != null && !vesselDepartureReport.getVesselRelatedHrs().isEmpty()) {
				vesselRelatedDelay = vesselDepartureReport.getVesselRelatedHrs();
			} else {
				vesselRelatedDelay = "00";
			}
			if (vesselDepartureReport.getVesselRelatedMin() != null && !vesselDepartureReport.getVesselRelatedMin().isEmpty()) {
				vesselRelatedDelay = vesselRelatedDelay + ":" + vesselDepartureReport.getVesselRelatedMin();
			} else {
				if (!vesselRelatedDelay.equals("00")) {
					vesselRelatedDelay = vesselRelatedDelay + ":" + "00";
				} else {
					vesselRelatedDelay = null;
				}
			}
			vesselDepartureReport.setSailingDelay(sailingDelay);
			vesselDepartureReport.setOperationalDelay(operationalDelay);
			vesselDepartureReport.setVesselRelatedDelay(vesselRelatedDelay);
			vesselDepartureReport.setCreatedBy(userDetails.getUserId());
			departureReportResultBean = vesselDepartureReportService.insertVesslDepartureReport(vesselDepartureReport);
			departureReportResultBean.setSuccess(true);
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReport.getVoyageId(),"DepartureCorrectionReportController.save");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping("/savecr")
	public @ResponseBody DepartureCorrectionReportResultBean insertVesselDepartureReportCrReq(@RequestBody DepartureCorrectionReportBean vesselDepartureReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		try {
			String port = vesselDepartureReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				vesselDepartureReport.setPortCode(portValues[1]);
				vesselDepartureReport.setPortSeq(portValues[0]);
			}
			String sailingDelay = "";
			if (vesselDepartureReport.getSailingDelayHrs() != null && !vesselDepartureReport.getSailingDelayHrs().isEmpty()) {
				sailingDelay = vesselDepartureReport.getSailingDelayHrs();
			} else {
				sailingDelay = "00";
			}
			if (vesselDepartureReport.getSailingDelayMin() != null && !vesselDepartureReport.getSailingDelayMin().isEmpty()) {
				sailingDelay = sailingDelay + ":" + vesselDepartureReport.getSailingDelayMin();
			} else {
				if (!sailingDelay.equals("00")) {
					sailingDelay = sailingDelay + ":" + "00";
				} else {
					sailingDelay = null;
				}
			}
			String operationalDelay = "";
			if (vesselDepartureReport.getOperationalDelayHrs() != null && !vesselDepartureReport.getOperationalDelayHrs().isEmpty()) {
				operationalDelay = vesselDepartureReport.getOperationalDelayHrs();
			} else {
				operationalDelay = "00";
			}
			if (vesselDepartureReport.getOperationalDelayMin() != null && !vesselDepartureReport.getOperationalDelayMin().isEmpty()) {
				operationalDelay = operationalDelay + ":" + vesselDepartureReport.getOperationalDelayMin();
			} else {
				if (!operationalDelay.equals("00")) {
					operationalDelay = operationalDelay + ":" + "00";
				} else {
					operationalDelay = null;
				}
			}
			String vesselRelatedDelay = "";
			if (vesselDepartureReport.getVesselRelatedHrs() != null && !vesselDepartureReport.getVesselRelatedHrs().isEmpty()) {
				vesselRelatedDelay = vesselDepartureReport.getVesselRelatedHrs();
			} else {
				vesselRelatedDelay = "00";
			}
			if (vesselDepartureReport.getVesselRelatedMin() != null && !vesselDepartureReport.getVesselRelatedMin().isEmpty()) {
				vesselRelatedDelay = vesselRelatedDelay + ":" + vesselDepartureReport.getVesselRelatedMin();
			} else {
				if (!vesselRelatedDelay.equals("00")) {
					vesselRelatedDelay = vesselRelatedDelay + ":" + "00";
				} else {
					vesselRelatedDelay = null;
				}
			}
			vesselDepartureReport.setSailingDelay(sailingDelay);
			vesselDepartureReport.setOperationalDelay(operationalDelay);
			vesselDepartureReport.setVesselRelatedDelay(vesselRelatedDelay);
			vesselDepartureReport.setCreatedBy(userDetails.getUserId());
			departureReportResultBean = vesselDepartureReportService.insertVesslDepartureReportCrReq(vesselDepartureReport);
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody DepartureCorrectionReportResultBean editDepartureArrivalReport(@RequestBody String departureReportId) throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = new DepartureCorrectionReportResultBean();
		try {
			DepartureCorrectionReportBean departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportId);
			if (departureReport.getSailingDelay() != null && departureReport.getSailingDelay().contains(":")) {
				String[] sailingDelay = departureReport.getSailingDelay().split(":");
				departureReport.setSailingDelayHrs(sailingDelay[0]);
				departureReport.setSailingDelayMin(sailingDelay[1]);
			}
			if (departureReport.getOperationalDelay() != null && departureReport.getOperationalDelay().contains(":")) {
				String[] operationalDelay = departureReport.getOperationalDelay().split(":");
				departureReport.setOperationalDelayHrs(operationalDelay[0]);
				departureReport.setOperationalDelayMin(operationalDelay[1]);
			}
			if (departureReport.getVesselRelatedDelay() != null && departureReport.getVesselRelatedDelay().contains(":")) {
				String[] vesselRelatedDelay = departureReport.getVesselRelatedDelay().split(":");
				departureReport.setVesselRelatedHrs(vesselRelatedDelay[0]);
				departureReport.setVesselRelatedMin(vesselRelatedDelay[1]);
			}
			departureReport.setCompany(commService.getCompanyByVoyage(departureReport.getVoyageId()));
			departureReportResultBean.setDepartureReportBean(departureReport);
			List<Integer> noOfTugsForSailing = new ArrayList<>();
			for (int index = 0; index <= 8; index++) {
				noOfTugsForSailing.add(index);
			}
			departureReport.setNoOfTugsForSailingList(noOfTugsForSailing);
			List<Integer> portStayDays = new ArrayList<>();
			for (int index = 0; index <= 31; index++) {
				portStayDays.add(index);
			}
			departureReport.setPortStayDaysList(portStayDays);

			List<Integer> portStayHours = new ArrayList<>();
			for (int index = 0; index <= 24; index++) {
				portStayHours.add(index);
			}
			departureReport.setPortStayTimeList(portStayHours);
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			departureReportResultBean.setHourList(hourList);
			departureReportResultBean.setMinuteList(minuteList);

			departureReport.setPortSeq(departureReport.getPortSeq().trim());
			boolean countStatus = vesselDepartureReportService.getCountStatus(departureReport);
			if (countStatus) {
				departureReport.setCountStatus(1);
				List<List<Integer>> containerList = vesselDepartureReportService.getContainerList(departureReport);
				departureReport.setContainerLoadList(containerList.get(0));
				departureReport.setContainerDischargeList(containerList.get(1));
				departureReport.setContainerBoardList(containerList.get(2));
			}
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/update")
	public @ResponseBody DepartureCorrectionReportResultBean updateVesselDepartureReport(@RequestBody DepartureCorrectionReportBean vesselDepartureReport)
			throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			String sailingDelay = "";
			vesselDepartureReport.setCreatedBy(userDetails.getUserId());
			if (vesselDepartureReport.getSailingDelayHrs() != null && !vesselDepartureReport.getSailingDelayHrs().isEmpty()) {
				sailingDelay = vesselDepartureReport.getSailingDelayHrs();
			} else {
				sailingDelay = "00";
			}
			if (vesselDepartureReport.getSailingDelayMin() != null && !vesselDepartureReport.getSailingDelayMin().isEmpty()) {
				sailingDelay = sailingDelay + ":" + vesselDepartureReport.getSailingDelayMin();
			} else {
				if (!sailingDelay.equals("00")) {
					sailingDelay = sailingDelay + ":" + "00";
				} else {
					sailingDelay = null;
				}
			}
			String operationalDelay = "";
			if (vesselDepartureReport.getOperationalDelayHrs() != null && !vesselDepartureReport.getOperationalDelayHrs().isEmpty()) {
				operationalDelay = vesselDepartureReport.getOperationalDelayHrs();
			} else {
				operationalDelay = "00";
			}
			if (vesselDepartureReport.getOperationalDelayMin() != null && !vesselDepartureReport.getOperationalDelayMin().isEmpty()) {
				operationalDelay = operationalDelay + ":" + vesselDepartureReport.getOperationalDelayMin();
			} else {
				if (!operationalDelay.equals("00")) {
					operationalDelay = operationalDelay + ":" + "00";
				} else {
					operationalDelay = null;
				}
			}
			String vesselRelatedDelay = "";
			if (vesselDepartureReport.getVesselRelatedHrs() != null && !vesselDepartureReport.getVesselRelatedHrs().isEmpty()) {
				vesselRelatedDelay = vesselDepartureReport.getVesselRelatedHrs();
			} else {
				vesselRelatedDelay = "00";
			}
			if (vesselDepartureReport.getVesselRelatedMin() != null && !vesselDepartureReport.getVesselRelatedMin().isEmpty()) {
				vesselRelatedDelay = vesselRelatedDelay + ":" + vesselDepartureReport.getVesselRelatedMin();
			} else {
				if (!vesselRelatedDelay.equals("00")) {
					vesselRelatedDelay = vesselRelatedDelay + ":" + "00";
				} else {
					vesselRelatedDelay = null;
				}
			}
			vesselDepartureReport.setSailingDelay(sailingDelay);
			vesselDepartureReport.setOperationalDelay(operationalDelay);
			vesselDepartureReport.setVesselRelatedDelay(vesselRelatedDelay);
			departureReportResultBean = vesselDepartureReportService.updateVesslDepartureReport(vesselDepartureReport);
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReport.getVoyageId(),"DepartureCorrectionReportController.update");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody DepartureCorrectionReportResultBean deleteVesselDepartureReport(@RequestBody String departureReportId) throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			departureReportResultBean = vesselDepartureReportService.deleteVesselDeparture(departureReportId, userDetails.getUserId());
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody VesselArrivalReportResultBean uploadFile(MultipartFile file) throws CustomException {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					message = vesselDepartureReportService.uploadFile(file, userDetails.getUserId());

					if (message.trim().equalsIgnoreCase("Excel file uploaded successfully")) {
						resultBean.setSuccess(true);
					} else {
						resultBean.setSuccess(false);
					}

					resultBean.setMessage(message);
				} else {
					resultBean.setSuccess(false);
					// message = "Not a valid file format";
					// System.out.println("Not a valid file format");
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

	
	@RequestMapping("/checkEstimateApproved")
	public @ResponseBody DepartureCorrectionReportResultBean checkEstimateApproved(@RequestBody String departureReportId) throws CustomException {
		DepartureCorrectionReportResultBean departureReportResultBean = new DepartureCorrectionReportResultBean();
		try {
			String arrivalReport = vesselDepartureReportService.checkEstimateApproved(departureReportId);
			departureReportResultBean.setEstatus(arrivalReport);
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/checkArrival")
	public @ResponseBody DepartureCorrectionReportResultBean checkArrival(@RequestBody DepartureCorrectionReportBean departureReport) {
		DepartureCorrectionReportResultBean departureReportResultBean = new DepartureCorrectionReportResultBean();
		try {
			departureReportResultBean = vesselDepartureReportService.checkArrival(departureReport);
		}catch(Exception e){
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/sendMail")
	public @ResponseBody DepartureCorrectionReportResultBean sendMail(@RequestBody DepartureCorrectionReportBean departureReport,HttpServletRequest request) {
		DepartureCorrectionReportResultBean departureReportResultBean = new DepartureCorrectionReportResultBean();
		boolean isSuccess = false;
		try {

			departureReportResultBean = vesselDepartureReportService.sendMail(departureReport,request);
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/approveLevel1")
	public ModelAndView  approveLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel1(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			if(vesselDepartureReportResultBean.getErrorMessage() == null){
				
				obj = new ModelAndView("finance/approvals/vesseldepartureApprove");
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
	
	@RequestMapping(value = "/rejectLevel1")
	public ModelAndView rejectLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevel1(crreqid,request);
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
	
	@RequestMapping(value = "/approveLevel2")
	public ModelAndView  approveLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {

			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel2(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
		
				
			if(vesselDepartureReportResultBean.getErrorMessage() == null){
				
				List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselDepartureReportResultBean.getVoyage_id(), vesselDepartureReportResultBean.getVessel_code(), objlist, false);			
				PortTariffDetailsService.refreshdata(objlist,vesselDepartureReportResultBean.getVoyage_id(), vesselDepartureReportResultBean.getVessel_code());
				 agencyTariffDetailsService.refreshData(vesselDepartureReportResultBean.getVoyage_id());
					resultBean = estimatesService.getVoyageDetails(vesselDepartureReportResultBean.getVoyage_id());
					resultBean.getEstimates().setVoyageId(vesselDepartureReportResultBean.getVoyage_id());
					isSuccess = vesselDepartureReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
					isSuccess=	vesselDepartureReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
					isSuccess =vesselDepartureReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
					isSuccess = vesselDepartureReportService.PortCostEstimatePass(resultBean.getEstimates());

			

			obj = new ModelAndView("finance/approvals/vesseldepartureApprove");
			obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
			
			}
			else{
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
			}

			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReportResultBean.getVoyage_id(),"DepartureCorrectionReportController.approveLevel2");// Voyage Sync for AD ports.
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
		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {

			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevel2(crreqid,request);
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
}
