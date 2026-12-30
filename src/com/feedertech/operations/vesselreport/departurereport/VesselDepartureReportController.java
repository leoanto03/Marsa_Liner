package com.feedertech.operations.vesselreport.departurereport;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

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
import com.feedertech.master.vessel.VesselMasterBean;
import com.feedertech.master.vessel.VesselMasterService;
import com.feedertech.operation.report.voyageCosting.VoyageCostingService;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingServiceOptmzd;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportResultBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/operations/departurereport")
public class VesselDepartureReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselDepartureReportController.class);

	@Autowired
	IVesselDepartureReportService vesselDepartureReportService;
	
	@Autowired
	private VoyageCostingServiceOptmzd VoyageCostingServiceOptmzd;
	
	@Autowired
	private EstimatesService estimatesService;

	@Autowired
	private VesselMasterService vesselMasterService;
	
	@Autowired
	CommonUtilityService commService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	@Autowired
	private VoyageCostingService VoyageCostingService;
	
	@Autowired
	private GFSVoyageIntegrationService gfsvoyageintegrationservice;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vesselList")
	public @ResponseBody VesselDepartureReportResultBean getVesselList() throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = null;
		try {
			departureReportResultBean = vesselDepartureReportService.getVesselList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/voyageList")
	public @ResponseBody VesselDepartureReportResultBean getVoyageList(@RequestBody VesselDepartureReportBean departureReport) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = null;
		try {
			departureReportResultBean = vesselDepartureReportService.getVoyageList(departureReport.getVesselCode());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return departureReportResultBean;
	}

	@RequestMapping("/portList")
	public @ResponseBody VesselDepartureReportResultBean getPortList(@RequestBody VesselDepartureReportBean departureReport) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselDepartureReportResultBean departureReportResultBean = null;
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
	public @ResponseBody VesselDepartureReportResultBean getDepartureReportList(@RequestBody VesselDepartureReportBean departureReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselDepartureReportResultBean departureReportResultBean = null;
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
			e.printStackTrace();
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0122", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return departureReportResultBean;
	}

	@RequestMapping("/checkAlreadyExist")
	public @ResponseBody VesselDepartureReportResultBean checkAlreadyExist(@RequestBody VesselDepartureReportBean departureReport)
			throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		try {
			departureReportResultBean.setSuccess(true);
			String port = departureReport.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				departureReport.setPortCode(portValues[1]);
				departureReport.setPortSeq(portValues[0]);
			}
			String message = "";
			String alreadyDepartureExist = vesselDepartureReportService.checkDepartureExist(departureReport);
			boolean alreadyArrivalExist = vesselDepartureReportService.checkArrivalExist(departureReport);
			if (alreadyDepartureExist!=null && !alreadyDepartureExist.isEmpty()) {
				if(alreadyDepartureExist.equals("departureexists")){
					message = "Already  Departured for corresponding Voyage" + departureReport.getVoyageId() + " Vessel:"
							+ departureReport.getVesselName() + "";
					departureReportResultBean.setSuccess(false);					
				}else if(alreadyDepartureExist.equals("nextvoyage")){
					message = "Next Voyage port not allowed!" + departureReport.getVoyageId() + " Vessel:"
							+ departureReport.getVesselName() + "";
					departureReportResultBean.setSuccess(false);
				}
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
	public @ResponseBody VesselDepartureReportResultBean getList(@RequestBody VesselDepartureReportBean departureReport) {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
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

			VesselDepartureReportBean departureReport1 = vesselDepartureReportService.getVesselDepartureReportFromSPCA(departureReport);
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
			VesselDepartureReportBean vesselbean = vesselDepartureReportService.getVesselSpeed(departureReport.getVesselCode());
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
	public @ResponseBody VesselDepartureReportResultBean insertVesselDepartureReport(@RequestBody VesselDepartureReportBean vesselDepartureReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselDepartureReportResultBean departureReportResultBean = null;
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
		//	departureReportResultBean.setSuccess(true);

			// Alert when the departure was keyed in well after the sailing date it carries. Fired on its own thread so
			// the save never waits on the lookup or the SMTP send, and swallowed on failure - the departure must be
			// saved even if the mail cannot go out.
			final String alertDepartureId = vesselDepartureReport.getDepartureId();
			new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						vesselDepartureReportService.sendDepartureDelayAlert(alertDepartureId);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}).start();

			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReport.getVoyageId(),"VesselDepartureReportController.insertVesselDepartureReport");// Voyage Sync for AD ports.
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
	public @ResponseBody VesselDepartureReportResultBean insertVesselDepartureReportCrReq(@RequestBody VesselDepartureReportBean vesselDepartureReport)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselDepartureReportResultBean departureReportResultBean = null;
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
//			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody VesselDepartureReportResultBean editDepartureArrivalReport(@RequestBody String departureReportId) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		try {
			VesselDepartureReportBean departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportId);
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
//				departureReport.setContainerLoadList(containerList.get(0));
//				departureReport.setContainerDischargeList(containerList.get(1));
//				departureReport.setContainerBoardList(containerList.get(2));
			}
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			departureReportResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping("/getDischargeLoadlist")
	public @ResponseBody VesselDepartureReportResultBean getDischargeLoadlist(@RequestBody String departureReportId) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		try {
			VesselDepartureReportBean departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportId);
			departureReportResultBean.setDepartureReportBean(departureReport);
			departureReport.setPortSeq(departureReport.getPortSeq().trim());
			boolean countStatus = vesselDepartureReportService.getCountStatus(departureReport);
			if (countStatus) {
				departureReport.setCountStatus(1);
				List<List<Integer>> containerList = vesselDepartureReportService.getContainerList1(departureReport);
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
	public @ResponseBody VesselDepartureReportResultBean updateVesselDepartureReport(@RequestBody VesselDepartureReportBean vesselDepartureReport)
			throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = null;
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
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReport.getVoyageId(),"VesselDepartureReportController.updateVesselDepartureReport");// Voyage Sync for AD ports.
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
	public @ResponseBody VesselDepartureReportResultBean deleteVesselDepartureReport(@RequestBody String departureReportId) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = null;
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
	
	@RequestMapping("/getCompany")
	public @ResponseBody VesselDepartureReportBean getCompany(@RequestBody String portCode) throws CustomException {
		VesselDepartureReportBean VesselDepartureReportBean = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			VesselDepartureReportBean = vesselDepartureReportService.getCompany(portCode);
			VesselDepartureReportBean.setSuccess(true);
		} catch (Exception e) {
			VesselDepartureReportBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return VesselDepartureReportBean;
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
	public @ResponseBody VesselDepartureReportResultBean checkEstimateApproved(@RequestBody String departureReportId) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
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
	public @ResponseBody VesselDepartureReportResultBean checkArrival(@RequestBody VesselDepartureReportBean departureReport) {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		try {
			departureReportResultBean = vesselDepartureReportService.checkArrival(departureReport);
		}catch(Exception e){
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/sendMail")
	public @ResponseBody VesselDepartureReportResultBean sendMail(@RequestBody VesselDepartureReportBean departureReport,HttpServletRequest request) {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		try {

			departureReportResultBean = vesselDepartureReportService.sendMail(departureReport,request);
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/resendMail")
	public @ResponseBody VesselDepartureReportResultBean resendMail(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		try {

			departureReportResultBean = vesselDepartureReportService.resendMail(crreqid,request);
			departureReportResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/approveLevel1")
	public ModelAndView  approveLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportResultBean vesselDepartureReportResultBean2 = new VesselDepartureReportResultBean();
		EstimatesResultBean resultBean = new EstimatesResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {System.out.println("approveLevel1 cntrl");

			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel1(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			if(vesselDepartureReportResultBean.getErrorMessage() == null){
				
				
				
				/*
				 * obj = new
				 * ModelAndView("finance/approvals/vesseldepartureApprove");
				 * obj.addObject("vesselDepartureReportResultBean",
				 * vesselDepartureReportResultBean);
				 */
			}
			else{				
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
			}
			
			//Adding Code - change 2
			vesselDepartureReportResultBean2 = vesselDepartureReportService.approveLevel2(crreqid,request);				
			vesselDepartureReportResultBean2.setSuccess(true);
			
			
			
			if(vesselDepartureReportResultBean2.getErrorMessage() == null){
					List<PortTariffDetailsBean> objlist=new ArrayList<>();
					objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselDepartureReportResultBean2.getVoyage_id(), vesselDepartureReportResultBean2.getVessel_code(), objlist, false);			
					PortTariffDetailsService.refreshdata(objlist,vesselDepartureReportResultBean2.getVoyage_id(), vesselDepartureReportResultBean2.getVessel_code());
					agencyTariffDetailsService.refreshData(vesselDepartureReportResultBean2.getVoyage_id());
					resultBean = estimatesService.getVoyageDetails(vesselDepartureReportResultBean2.getVoyage_id());
					resultBean.getEstimates().setVoyageId(vesselDepartureReportResultBean2.getVoyage_id());				

					obj = new ModelAndView("finance/approvals/vesseldepartureApprove");
					obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean2);				
			}else{
				obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
				obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean2);
			}
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReportResultBean2.getVoyage_id(),"VesselDepartureReportController.approveLevel1");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/approveLevelManual")
	public @ResponseBody VesselDepartureReportResultBean  approveLevel1(@RequestBody VesselDepartureReportBean bean, HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		ModelAndView obj = null;
		GFSVoyageIntegrationResultBean bean1 = new GFSVoyageIntegrationResultBean();
		try {System.out.println("approveLevelManual cntrl");

			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevelManual(bean,request);
			
			approveLevel2Manual(bean,request);
			
			/*if(agentCorrectionResultBean.getErrorMessage() == null){
				
				obj = new ModelAndView("finance/approvals/aggentCorrectionApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}
			else{
				
				obj = new ModelAndView("finance/approvals/aggentCorrectionAlreadyApprove");
				obj.addObject("agentCorrectionResultBean", agentCorrectionResultBean);
			}*/

			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean1 = gfsvoyageintegrationservice.getVoyageSyncDetails(bean.getVoyageId(),"VesselDepartureReportController.approveLevelManual");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/approve1")
	public @ResponseBody VesselDepartureReportResultBean  approve1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();

		try {System.out.println("approve1 cntrl");
			vesselDepartureReportResultBean = vesselDepartureReportService.approve1(crreqid,request);
			vesselDepartureReportResultBean = vesselDepartureReportService.approve2(crreqid,request);
			
			if(!vesselDepartureReportResultBean.getVoyage_id().equals("") && vesselDepartureReportResultBean.getVoyage_id() !=null) {
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReportResultBean.getVoyage_id(),"VesselDepartureReportController.approve1");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/approve2")
	public @ResponseBody VesselDepartureReportResultBean  approve2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		EstimatesResultBean resultBean = new EstimatesResultBean();

		try {System.out.println("approve2 cntrl");
			vesselDepartureReportResultBean = vesselDepartureReportService.approve1(crreqid,request);
			vesselDepartureReportResultBean = vesselDepartureReportService.approve2(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			if(!vesselDepartureReportResultBean.getVoyage_id().equals("") && vesselDepartureReportResultBean.getVoyage_id() !=null) {
				Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
				if (refcount != null && refcount > 0) {
					try {
						bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReportResultBean.getVoyage_id(),"VesselDepartureReportController.approve2");// Voyage Sync for AD ports.
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/reject1")
	public @ResponseBody VesselDepartureReportResultBean  reject1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		try {System.out.println("reject1 cntrl");

			vesselDepartureReportResultBean = vesselDepartureReportService.reject1(crreqid,request);
			//adding code
			vesselDepartureReportResultBean = vesselDepartureReportService.reject2(crreqid,request);
			
			vesselDepartureReportResultBean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevelManual")
	public @ResponseBody VesselDepartureReportResultBean rejectLevelManual(@RequestBody VesselDepartureReportBean bean,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {System.out.println("rejectLevelManual cntrl");

			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevelManual(bean,request);
			
			//Adding Code - change
			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevel2Manual(bean,request);
			
			
			vesselDepartureReportResultBean.setSuccess(true);
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevel1")
	public ModelAndView rejectLevel1(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportResultBean vesselDepartureReportResultBean2 = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {System.out.println("rejectLevel1 cntrl");

			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevel1(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			if(vesselDepartureReportResultBean.getErrorMessage() == null){

					//changing
				//obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
				//obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
				
				
			}
			else{
			//	obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
			//	obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean);
			}
			
				
				//Adding Code
				vesselDepartureReportResultBean2 = vesselDepartureReportService.rejectLevel2(crreqid,request);
				vesselDepartureReportResultBean2.setSuccess(true);
				
				
				if(vesselDepartureReportResultBean2.getErrorMessage() == null){

					obj = new ModelAndView("finance/approvals/aggentCorrectionReject");
					obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean2);
					
					}
					else{
						obj = new ModelAndView("finance/approvals/vesseldepartureAlreadyApprove");
						obj.addObject("vesselDepartureReportResultBean", vesselDepartureReportResultBean2);
					}
				
				
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/approveLevel2")
	public ModelAndView  approveLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {System.out.println("approveLevel2 cntrl");
			
			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel1(crreqid,request);

			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel2(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
		
				
			if(vesselDepartureReportResultBean.getErrorMessage() == null){
				
				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselDepartureReportResultBean.getVoyage_id(), vesselDepartureReportResultBean.getVessel_code(), objlist, false);			
				PortTariffDetailsService.refreshdata(objlist,vesselDepartureReportResultBean.getVoyage_id(), vesselDepartureReportResultBean.getVessel_code());
				 agencyTariffDetailsService.refreshData(vesselDepartureReportResultBean.getVoyage_id());
					resultBean = estimatesService.getVoyageDetails(vesselDepartureReportResultBean.getVoyage_id());
					resultBean.getEstimates().setVoyageId(vesselDepartureReportResultBean.getVoyage_id());
					//isSuccess = vesselDepartureReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
					//isSuccess=	vesselDepartureReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
					//isSuccess =vesselDepartureReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
					//isSuccess = vesselDepartureReportService.PortCostEstimatePass(resultBean.getEstimates());

			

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
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(vesselDepartureReportResultBean.getVoyage_id(),"VesselDepartureReportController.approveLevel2");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	@RequestMapping(value = "/reject2")
	public @ResponseBody VesselDepartureReportResultBean  reject2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;

		try {System.out.println("reject2 cntrl");
			//adding code
			vesselDepartureReportResultBean = vesselDepartureReportService.reject1(crreqid,request);
			
			vesselDepartureReportResultBean = vesselDepartureReportService.reject2(crreqid,request);
			vesselDepartureReportResultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevel2")
	public ModelAndView rejectLevel2(@RequestParam ("id") Integer crreqid,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {System.out.println("rejectLevel2 cntrl");
			
			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevel1(crreqid,request);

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
	
	@RequestMapping("/editdeparture")
	public @ResponseBody VesselDepartureReportResultBean editdeparture(@RequestParam ("id") Integer crreqid) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean departureReport =  new VesselDepartureReportBean();
		try {
			departureReportResultBean = vesselDepartureReportService.editapprove(crreqid);
			int count = vesselDepartureReportService.logcount(departureReportResultBean.getDepartment_id());

			if(count !=0){
			if(departureReportResultBean.getEstatus().equalsIgnoreCase("Pending")){
				departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportResultBean.getGetDepartureId());

			}else{
				departureReport = vesselDepartureReportService.getVesselDepartureReportlog(departureReportResultBean.getDepartment_id());
			}
			}else{
				departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportResultBean.getGetDepartureId());

			}
			// departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportResultBean.getGetDepartureId());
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
			departureReportResultBean.setOlddepartureReportBean(departureReport);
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
//				List<List<Integer>> containerList = vesselDepartureReportService.getContainerList(departureReport);
//				departureReport.setContainerLoadList(containerList.get(0));
//				departureReport.setContainerDischargeList(containerList.get(1));
//				departureReport.setContainerBoardList(containerList.get(2));
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping("/editdeparture1")
	public @ResponseBody VesselDepartureReportResultBean editdeparture1(@RequestParam ("id") Integer crreqid) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean departureReport =  new VesselDepartureReportBean();
		try {
			departureReportResultBean = vesselDepartureReportService.editapprove1(crreqid);
			int count = vesselDepartureReportService.logcount(departureReportResultBean.getDepartment_id());

			if(count !=0){
			if(departureReportResultBean.getEstatus().equalsIgnoreCase("Pending")){
				departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportResultBean.getGetDepartureId());

			}else{
				departureReport = vesselDepartureReportService.getVesselDepartureReportlog(departureReportResultBean.getDepartment_id());
			}
			}else{
				departureReport = vesselDepartureReportService.getVesselDepartureReport(departureReportResultBean.getGetDepartureId());

			}
	
			departureReportResultBean.setOlddepartureReportBean(departureReport);
			
			departureReport.setPortSeq(departureReport.getPortSeq().trim());
			boolean countStatus = vesselDepartureReportService.getCountStatus(departureReport);
			if (countStatus) {
				departureReport.setCountStatus(1);
				List<List<Integer>> containerList = vesselDepartureReportService.getContainerList1(departureReport);
				departureReport.setContainerLoadList(containerList.get(0));
				departureReport.setContainerDischargeList(containerList.get(1));
				departureReport.setContainerBoardList(containerList.get(2));
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/approveLevel2Manual")
	public @ResponseBody VesselDepartureReportResultBean  approveLevel2Manual(@RequestBody VesselDepartureReportBean bean,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean1 = new VesselDepartureReportResultBean();
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		EstimatesResultBean resultBean1 = new EstimatesResultBean();

		try {System.out.println("approveLevel2Manual");
		
		
		// Added validation for cost type
		if(bean.getCntype() == null || bean.getCntype().trim().equals("")) {
			vesselDepartureReportResultBean.setSuccess(false);
			vesselDepartureReportResultBean.setMessage("Enter Cost type");
			return vesselDepartureReportResultBean;
		}
			//Adding Code - change 1 approveLevel1
//			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevelManual(bean,request);
//			
//			
//
//			vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel2Manual(bean,request);
//			vesselDepartureReportResultBean.setSuccess(true);
		
		
		    vesselDepartureReportResultBean.setVoyage_id(bean.getVoyageId());
		    vesselDepartureReportResultBean.setVessel_code(bean.getVesselCode());
		    vesselDepartureReportResultBean.setPortSeq(bean.getPortSeq());
		
				
			if(vesselDepartureReportResultBean.getErrorMessage() == null){
				//String fileName = VoyageCostingService.excelExport(ConfigurationProps.exportFilesPath, null, vesselDepartureReportResultBean.getVoyage_id(), "FALSE");

				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				//PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselDepartureReportResultBean.getVoyage_id(), vesselDepartureReportResultBean.getVessel_code(), objlist);			
				//PortTariffDetailsService.refreshdata(objlist,vesselDepartureReportResultBean.getVessel_code(),vesselDepartureReportResultBean.getVoyage_id() );
				 //agencyTariffDetailsService.refreshData(vesselDepartureReportResultBean.getVoyage_id());
				
				 resultBean = estimatesService.getVoyageDetails(vesselDepartureReportResultBean.getVoyage_id());
					resultBean.getEstimates().setVoyageId(vesselDepartureReportResultBean.getVoyage_id());
					resultBean.getEstimates().setPortSeq(vesselDepartureReportResultBean.getPortSeq());
					resultBean1 = vesselDepartureReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
					vesselDepartureReportResultBean.setEstimatescharterHireCost(resultBean1.getEstimates());
					resultBean1=	vesselDepartureReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
					vesselDepartureReportResultBean.setEstimatesbunkerFOCost(resultBean1.getEstimates());
					resultBean1 =vesselDepartureReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
					vesselDepartureReportResultBean.setEstimatesbunkerGOCost(resultBean1.getEstimates());
					resultBean1 = vesselDepartureReportService.PortCostEstimatePass(resultBean.getEstimates());
					vesselDepartureReportResultBean.setEstimates(resultBean1.getEstimates());


//					resultBean= estimatesService.getVoyageDetails(vesselDepartureReportResultBean.getVoyage_id());
//					resultBean.getEstimates().setVoyageId(vesselDepartureReportResultBean.getVoyage_id());
//					//resultBean.getEstimates().setPortCode(vesselDepartureReportResultBean.getPortCode());
//					resultBean.getEstimates().setPortSeq(vesselDepartureReportResultBean.getPortSeq());
//					resultBean1 = vesselDepartureReportService.approveestimatesCharterHireCostJVPOSTING(resultBean.getEstimates());
//					resultBean1=	vesselDepartureReportService.approveestimatesBunkerFOCostJVPOSTING(resultBean.getEstimates());
//					resultBean1 =vesselDepartureReportService.approveestimatesBunkerGOCostJVPOSTING(resultBean.getEstimates());
//					resultBean1 = vesselDepartureReportService.PortCostEstimatePassJVPOSTING(resultBean.getEstimates());
//					vesselDepartureReportResultBean.setEstimates(resultBean1.getEstimates());

			
			}
			

			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/rejectLevel2Manual")
	public @ResponseBody VesselDepartureReportResultBean rejectLevel2Manual(@RequestBody VesselDepartureReportBean bean,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {
			System.out.println("rejectLevel2Manual cntrl");
			//Adding Code
			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevelManual(bean,request);

			vesselDepartureReportResultBean = vesselDepartureReportService.rejectLevel2Manual(bean,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/finalapprove")
	public @ResponseBody VesselDepartureReportResultBean  finalapprove(@RequestBody VesselDepartureReportBean bean,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		EstimatesResultBean resultBean1 = new EstimatesResultBean();
		VesselDepartureReportBean bean2 = new VesselDepartureReportBean();
		GFSVoyageIntegrationResultBean bean1 = new GFSVoyageIntegrationResultBean();
		try {

			
			System.out.println("finalapprove cntrl");
			
			if(vesselDepartureReportResultBean.getErrorMessage() == null){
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
//				resultBean1 = vesselDepartureReportService.approveestimatesCharterHireCost(resultBean.getEstimates());
//				bean2.setEstimatescharterHireCost(resultBean1.getEstimates());
//				resultBean1=	vesselDepartureReportService.approveestimatesBunkerFOCost(resultBean.getEstimates());
//				bean2.setEstimatesbunkerFOCost(resultBean1.getEstimates());
//				resultBean1 =vesselDepartureReportService.approveestimatesBunkerGOCost(resultBean.getEstimates());
//				bean2.setEstimatesbunkerGOCost(resultBean1.getEstimates());
//				resultBean1 = vesselDepartureReportService.PortCostEstimatePass(resultBean.getEstimates());
//				bean2.setEstimates(resultBean1.getEstimates());
				
				bean2 = vesselDepartureReportService.approveestimatesCharterBunkerFoBunkerGoPortCost(resultBean.getEstimates());
				
				vesselDepartureReportResultBean = vesselDepartureReportService.approveLevelManual(bean,request);
				
				vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel2Manual(bean,bean2,request);
				
//				vesselDepartureReportResultBean = vesselDepartureReportService.approveLevel2ManualAgentMailSent(bean,bean2,request);
				
				vesselDepartureReportResultBean.setSuccess(true);
				
				vesselDepartureReportResultBean = vesselDepartureReportService.approveestimatesCharterBunkerFoBunkerGoPortCostJVPOSTING(resultBean.getEstimates());

				Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
				if (refcount != null && refcount > 0) {
					try {
						bean1 = gfsvoyageintegrationservice.getVoyageSyncDetails(bean.getVoyageId(),"VesselDepartureReportController.finalapprove");// Voyage Sync for AD ports.
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				
//				resultBean1 = vesselDepartureReportService.approveestimatesCharterHireCostJVPOSTING(resultBean.getEstimates());
//				resultBean1=	vesselDepartureReportService.approveestimatesBunkerFOCostJVPOSTING(resultBean.getEstimates());
//				resultBean1 =vesselDepartureReportService.approveestimatesBunkerGOCostJVPOSTING(resultBean.getEstimates());
//				resultBean1 = vesselDepartureReportService.PortCostEstimatePassJVPOSTING(resultBean.getEstimates());
//				vesselDepartureReportResultBean.setEstimates(resultBean1.getEstimates());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	
	@RequestMapping(value = "/finalreject")
	public @ResponseBody VesselDepartureReportResultBean  finalreject(@RequestBody VesselDepartureReportBean bean,HttpServletRequest request) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;
		EstimatesResultBean resultBean = new EstimatesResultBean();
		EstimatesResultBean resultBean1 = new EstimatesResultBean();
		GFSVoyageIntegrationResultBean bean1 = new GFSVoyageIntegrationResultBean();
		try {
				System.out.println("finalreject cntrl");
			
			vesselDepartureReportResultBean = vesselDepartureReportService.finalreject(bean,request);
			vesselDepartureReportResultBean.setSuccess(true);
			
			
//			if(vesselDepartureReportResultBean.getErrorMessage() == null){
//				String fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, null, vesselDepartureReportResultBean.getVoyage_id(), "FALSE", "NO");
////				String fileName1 = VoyageCostingService.excelExportCorrection(ConfigurationProps.exportFilesPath, null, vesselDepartureReportResultBean.getVoyage_id(), "FALSE");
//
//				List<PortTariffDetailsBean> objlist=new ArrayList<>();
//				
//				objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, vesselDepartureReportResultBean.getVoyage_id(), vesselDepartureReportResultBean.getVessel_code(), objlist, false);			
//				PortTariffDetailsService.refreshdata(objlist,vesselDepartureReportResultBean.getVessel_code(),vesselDepartureReportResultBean.getVoyage_id());
//				agencyTariffDetailsService.refreshData(vesselDepartureReportResultBean.getVoyage_id());
//
//				
//			}
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean1 = gfsvoyageintegrationservice.getVoyageSyncDetails(bean.getVoyageId(),"VesselDepartureReportController.finalreject");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	
	}
	
	@RequestMapping(value = "/editVesselMaster")
	public @ResponseBody VesselMasterBean editVesselMaster(@RequestBody String vesselCode, HttpServletRequest request) throws CustomException {
		VesselMasterBean objVesselMasterBean = new VesselMasterBean();
		try {
			objVesselMasterBean = vesselMasterService.editVesselMaster(vesselCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objVesselMasterBean;
	}
	
	//Added By Gokul 
	
	@RequestMapping(value = "/getPortCurrency", method = RequestMethod.POST)
	public @ResponseBody VesselDepartureReportResultBean getPortCurrency(@RequestBody VesselDepartureReportBean bean) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = null;
		try {
			
			String port = bean.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				bean.setPortCode(portValues[1]);
				bean.setPortSeq(portValues[0]);
			}
			
			departureReportResultBean = vesselDepartureReportService.getPortCurrency(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return departureReportResultBean;
	}
	
	@RequestMapping(value = "/getExchangeRate", method = RequestMethod.POST)
	public @ResponseBody VesselDepartureReportResultBean getExchangeRate(@RequestBody VesselDepartureReportBean bean) throws CustomException {
		VesselDepartureReportResultBean departureReportResultBean = null;
		try {
			departureReportResultBean = vesselDepartureReportService.getExchangeRate(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return departureReportResultBean;
	}
	
	@RequestMapping("/miscUploadfile")
	public @ResponseBody VesselDepartureReportResultBean miscUploadfile(@RequestParam("file") MultipartFile file,@RequestParam("departureId") String departureId,@RequestParam("departureDetailId") List<String> departureDetailId,@RequestParam("description") String description,@RequestParam("fileIndex") String fileIndex,@RequestParam("pathFile") boolean pathFile, HttpServletRequest request) throws CustomException {
		VesselDepartureReportResultBean ResultBean = new VesselDepartureReportResultBean();
		String filepath = "";
		String filedetailid = "";
		boolean deleted = false;
		try {
			
			if(!pathFile) {
				
				deleted = vesselDepartureReportService.deleteMiscFilesPath(departureId);
				deleted = true;
			}
				
			filepath = ConfigurationProps.miscFilesPath + departureId;

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			
			for (int i = 0; i < departureDetailId.size(); i++) {
				
			    if (i == Integer.parseInt(fileIndex)) {
			    	
			    	filedetailid = departureDetailId.get(i);
			    	
			        // You found a match, do something with it
			        break; // Optionally, you can break the loop if a match is found
			    }
			}
			
			
            filepath = filepath + "/" + filedetailid;
			
			File checkfile1 = new File(filepath);
			if (!checkfile1.exists())
				checkfile1.mkdir();
			
			filepath = filepath + "/" + description;
			
			File checkfile2 = new File(filepath);
			if (!checkfile2.exists())
				checkfile2.mkdir();
			
			String path = filepath+"/"+ file.getOriginalFilename();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			vesselDepartureReportService.insertMiscFiles(departureId,filedetailid,description, file.getOriginalFilename(),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ResultBean;
	}
	
	@RequestMapping(value = "/deleteFile")
	public @ResponseBody boolean deleteline(@RequestBody MiscellaneousBean objMiscellaneousBean) {
		boolean isdeleted = false;
		try {
			isdeleted = vesselDepartureReportService.deleteFile(objMiscellaneousBean);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	
	@RequestMapping("/miscUploadfileCr")
	public @ResponseBody VesselDepartureReportResultBean miscUploadfileCr(@RequestParam("file") MultipartFile file,@RequestParam("departureId") String departureId,@RequestParam("departureDetailCrId") List<String> departureDetailCrId,@RequestParam("description") String description,@RequestParam("fileIndex") String fileIndex,@RequestParam("pathFile") boolean pathFile, HttpServletRequest request) throws CustomException {
		VesselDepartureReportResultBean ResultBean = new VesselDepartureReportResultBean();
		String filepath = "";
		String filedetailCrid = "";
		boolean deletedCr = false;
		try {
			
			if(!pathFile) {
				
				deletedCr = vesselDepartureReportService.deleteMiscFilesPathCr(departureId);
				deletedCr = true;
			}
				
			filepath = ConfigurationProps.miscFilesPath + departureId;

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			
			for (int i = 0; i < departureDetailCrId.size(); i++) {
				
			    if (i == Integer.parseInt(fileIndex)) {
			    	
			    	filedetailCrid = departureDetailCrId.get(i);
			    	
			        // You found a match, do something with it
			        break; // Optionally, you can break the loop if a match is found
			    }
			}
			
			
            filepath = filepath + "/" + filedetailCrid;
			
			File checkfile1 = new File(filepath);
			if (!checkfile1.exists())
				checkfile1.mkdir();
			
			filepath = filepath + "/" + description;
			
			File checkfile2 = new File(filepath);
			if (!checkfile2.exists())
				checkfile2.mkdir();
			
			String path = filepath+"/"+ file.getOriginalFilename();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			vesselDepartureReportService.insertMiscFilesCr(departureId,filedetailCrid,description, file.getOriginalFilename(),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ResultBean;
	}
	
	//END
	
	// check arrival pilot away with departure commenced loading date
	@RequestMapping("/checkCommencedLoad")
	public @ResponseBody VesselDepartureReportResultBean checkCommencedLoad(@RequestParam("port") String port,
			@RequestParam("voyage") String voyage,
			@RequestParam("commeDate") String commenDtae) {
	    VesselDepartureReportResultBean departureReportResultBean = new VesselDepartureReportResultBean();
	    try {
	        departureReportResultBean = vesselDepartureReportService.checkCommencedLoad(port,voyage,commenDtae);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return departureReportResultBean;
	}
	
	@RequestMapping(value = "/getArrivalRobData")
	public @ResponseBody VesselDepartureReportResultBean getArrivalRobData(@RequestBody VesselDepartureReportBean bean) {
	    VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
	    try {
	        resultBean = vesselDepartureReportService.getArrivalRobData(bean);
	        resultBean.setSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setSuccess(false);
	    }
	    return resultBean;
	}

	
}
