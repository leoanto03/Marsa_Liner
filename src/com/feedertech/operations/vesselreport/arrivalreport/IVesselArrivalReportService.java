package com.feedertech.operations.vesselreport.arrivalreport;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

public interface IVesselArrivalReportService {

	public VesselArrivalReportResultBean getVesselList(boolean isAgent, String userPort);

	public VesselArrivalReportResultBean getVoyageList(String vesselCode, boolean isAgent, String userPort);

	public VesselArrivalReportResultBean getPortList(String voyageId, boolean isAgent, String portList);

	public VesselArrivalReportResultBean getArrivalReportList(VesselArrivalReportBean arrivalReport, boolean isAgent, String userPort);

	public List<Integer> getContainerList(VesselArrivalReportBean arrivalReport);

	public List<BunkerTypeBean> getBunkerTypeList();

	public VesselArrivalReportResultBean insertVesslArrivalReport(VesselArrivalReportBean vesselArrivalReport);

	public VesselArrivalReportResultBean insertVesslArrivalReportCr(VesselArrivalReportBean vesselArrivalReport);

	public VesselArrivalReportBean getVesselArrivalReport(String vesselArrivalid);

	public VesselArrivalReportResultBean updateVesselArrivalReport(VesselArrivalReportBean vesselArrivalReport);

	public VesselArrivalReportResultBean deleteVesselarrival(String arrivalId, String userId);

	public VesselArrivalReportBean getAddDetails(VesselArrivalReportBean arrivalReport);

	public String checkVesselArrivalExists(VesselArrivalReportBean vesselArrivalReport);

	public String portCode(String voyageId, int seqId);

	public String vesselCode(String vesselName);

	public String uploadFile(MultipartFile file, String userId) throws CustomException, IOException, Exception;
	
	public double getBunkerDeptFuelQuantity(VesselArrivalReportBean arrivalReport);
	
	public double getBunkerROBDeptFuelQuantity(VesselArrivalReportBean arrivalReport, String bunkerTypeID);

	public VesselArrivalReportResultBean search(VesselArrivalReportBean vesselPerf);
	
	public boolean exportExcel(String exportFilesPath,VesselArrivalReportBean vesselPerf);
	
	public boolean exportExcelForRef(String exportFilesPath,VesselArrivalReportBean vesselPerf);

	public String checkEstimateApproved(String arrivalReportId);
	
	public VesselArrivalReportResultBean checkDeparture(VesselArrivalReportBean bean);
	
	public VesselArrivalReportResultBean sendMail(VesselArrivalReportResultBean departureReport, HttpServletRequest request);
	
	public VesselArrivalReportResultBean resendMail(Integer crreqid, HttpServletRequest request);

	public VesselArrivalReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request);
	
	public VesselArrivalReportResultBean approve1(Integer crreqid, HttpServletRequest request);
	
	public VesselArrivalReportResultBean approve2(Integer crreqid, HttpServletRequest request);

	public VesselArrivalReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request);

	public VesselArrivalReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request);

	public VesselArrivalReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request);

	public EstimatesResultBean approveEstimates(Estimates estimates, String string);

	public EstimatesResultBean approveestimatesCharterHireCost(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerFOCost(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerGOCost(Estimates estimates);

	public EstimatesResultBean PortCostEstimatePass(Estimates estimates);
	
	public List<VesselArrivalReportBean> getVesselarrlist() throws Exception;
	
	public VesselArrivalReportResultBean editArrival(Integer crreqid);
	
	public VesselArrivalReportResultBean viewArrival(Integer crreqid);

	public VesselArrivalReportResultBean approveLevelManual(VesselArrivalReportBean bean, HttpServletRequest request);

	public VesselArrivalReportResultBean rejectLevelManual(VesselArrivalReportBean bean, HttpServletRequest request);

	public VesselArrivalReportResultBean approveLevel2Manual(VesselArrivalReportBean bean, VesselArrivalReportBean bean2, HttpServletRequest request);

	public VesselArrivalReportResultBean rejectLevel2Manual(VesselArrivalReportBean bean, HttpServletRequest request);

	public VesselArrivalReportBean getVesselArrivalReportlog(String arrival_id);

	public int logcount(String arrival_id);

	public EstimatesResultBean approveestimatesCharterHireCostJVPOSTING(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerFOCostJVPOSTING(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerGOCostJVPOSTING(Estimates estimates);

	public EstimatesResultBean PortCostEstimatePassJVPOSTING(Estimates estimates);

	public VesselArrivalReportResultBean finalreject(VesselArrivalReportBean bean, HttpServletRequest request);
	
	public VesselArrivalReportResultBean approveLevel2ManualAgentMailSent(VesselArrivalReportBean bean, HttpServletRequest request);
	
	public VesselArrivalReportResultBean approveestimatesCharterBunkerFoBunkerGoPortCost(Estimates estimates);

	public VesselArrivalReportResultBean getchartSearch(VesselArrivalReportBean vesselPerf);

	public VesselArrivalReportResultBean vesselListByPort(String port);

	public VesselArrivalReportResultBean getCompiledChartSearch(VesselArrivalReportBean vesselPerf);

	public VesselArrivalReportResultBean getWorstPerformerChart(VesselArrivalReportBean vesselPerf);

	public VesselArrivalReportResultBean voyageListbyTimeframe(String vesselCode, String fromDate, String toDate);

	public String checkOnHire(String voyageId);
	
	public boolean isPreviousVoyageCompleted(String currentVoyageId);
	
	public String getPreviousVoyage(String currentVoyageId);
	
	
}
