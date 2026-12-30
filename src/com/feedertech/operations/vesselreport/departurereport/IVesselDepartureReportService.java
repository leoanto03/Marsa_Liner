package com.feedertech.operations.vesselreport.departurereport;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

public interface IVesselDepartureReportService {

	public VesselDepartureReportResultBean getVesselList();

	public VesselDepartureReportResultBean getVoyageList(String vesselCode);

	public VesselDepartureReportResultBean getPortList(String voyageId, boolean isAgent, String portCodes);

	public VesselDepartureReportResultBean getDepartureReportList(VesselDepartureReportBean departureReport, boolean isAgent, String userPort);

	public String getNextPort(String voyageNo, int portSeq);

	public VesselDepartureReportBean getVesselSpeed(String vesselCode);

	public List<BunkerTypeBean> getbunkerquantity(VesselDepartureReportBean departureReport);

	public boolean getCountStatus(VesselDepartureReportBean departureReport);

	public List<List<Integer>> getContainerList(VesselDepartureReportBean departureReport);

	public VesselDepartureReportResultBean insertVesslDepartureReport(VesselDepartureReportBean vesselDepartureReport);

	public void sendDepartureDelayAlert(String departureId);
	
	public VesselDepartureReportResultBean insertVesslDepartureReportCrReq(VesselDepartureReportBean vesselDepartureReport);


	public VesselDepartureReportBean getVesselDepartureReport(String vesselDepartureId);

	public VesselDepartureReportResultBean deleteVesselDeparture(String departureId, String userId);

	public VesselDepartureReportResultBean updateVesslDepartureReport(VesselDepartureReportBean vesselDepartureReport);

	public String checkDepartureExist(VesselDepartureReportBean departureReport);

	public boolean checkArrivalExist(VesselDepartureReportBean departureReport);

	public String uploadFile(MultipartFile file, String userId) throws CustomException, IOException, Exception;
	
	public double getArrivalRobQuantity(VesselDepartureReportBean vesselDepartureReport) ;

	public VesselDepartureReportBean getVesselDepartureReportFromSPCA(VesselDepartureReportBean departureReport);

	public String checkEstimateApproved(String arrivalReportId);

	public VesselDepartureReportResultBean checkArrival(VesselDepartureReportBean vesselDepartureReport);

	public VesselDepartureReportResultBean sendMail(VesselDepartureReportBean departureReport, HttpServletRequest request);
	
	public VesselDepartureReportResultBean resendMail(Integer crreqid, HttpServletRequest request);

	public VesselDepartureReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request);

	public VesselDepartureReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request);

	public VesselDepartureReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request);

	public VesselDepartureReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request);

	public EstimatesResultBean approveEstimates(Estimates estimates, String string);

	public EstimatesResultBean approveestimatesCharterHireCost(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerFOCost(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerGOCost(Estimates estimates);

	public EstimatesResultBean PortCostEstimatePass(Estimates estimates);
	
	public VesselDepartureReportResultBean approve1(Integer crreqid, HttpServletRequest request);
	
	public VesselDepartureReportResultBean approve2(Integer crreqid, HttpServletRequest request);
	
	public VesselDepartureReportResultBean reject1(Integer crreqid, HttpServletRequest request);
	
	public VesselDepartureReportResultBean reject2(Integer crreqid, HttpServletRequest request);
	
	public VesselDepartureReportResultBean editapprove(Integer crreqid);

	public VesselDepartureReportResultBean approveLevelManual(VesselDepartureReportBean bean, HttpServletRequest request);

	public VesselDepartureReportResultBean rejectLevelManual(VesselDepartureReportBean bean, HttpServletRequest request);

	public VesselDepartureReportResultBean approveLevel2Manual(VesselDepartureReportBean bean, VesselDepartureReportBean bean2, HttpServletRequest request);

	public VesselDepartureReportResultBean rejectLevel2Manual(VesselDepartureReportBean bean, HttpServletRequest request);

	public int logcount(String getDepartureId);

	public VesselDepartureReportBean getVesselDepartureReportlog(String getDepartureId);

	public EstimatesResultBean approveestimatesCharterHireCostJVPOSTING(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerFOCostJVPOSTING(Estimates estimates);

	public EstimatesResultBean approveestimatesBunkerGOCostJVPOSTING(Estimates estimates);

	public EstimatesResultBean PortCostEstimatePassJVPOSTING(Estimates estimates);

	public VesselDepartureReportResultBean finalreject(VesselDepartureReportBean bean, HttpServletRequest request);

	public VesselDepartureReportBean getCompany(String portCode);
	
	public VesselDepartureReportResultBean approveLevel2ManualAgentMailSent(VesselDepartureReportBean bean, VesselDepartureReportBean bean2, HttpServletRequest request);
	
	public VesselDepartureReportBean approveestimatesCharterBunkerFoBunkerGoPortCost(Estimates estimates);

	public VesselDepartureReportResultBean approveestimatesCharterBunkerFoBunkerGoPortCostJVPOSTING(Estimates estimates);
	
	public VesselDepartureReportResultBean getPortCurrency(VesselDepartureReportBean bean);
	
	public VesselDepartureReportResultBean getExchangeRate(VesselDepartureReportBean bean);
	
	public void insertMiscFiles(String departureId,String filedetailid,String description, String filename,String path);
	
	public boolean deleteFile(MiscellaneousBean objMiscellaneousBean);
	
	public boolean deleteMiscFilesPath(String departureId);
	
	public void insertMiscFilesCr(String departureId,String filedetailCrid,String description, String filename,String path);
	
	public boolean deleteMiscFilesPathCr(String departureId);

	public List<List<Integer>> getContainerList1(VesselDepartureReportBean departureReport);

	public VesselDepartureReportResultBean editapprove1(Integer crreqid);

	public VesselDepartureReportResultBean checkCommencedLoad(String port, String voyage, String commenDtae);

	public VesselDepartureReportResultBean getArrivalRobData(VesselDepartureReportBean bean);

 }
