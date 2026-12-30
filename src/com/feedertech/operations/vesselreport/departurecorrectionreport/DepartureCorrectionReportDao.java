package com.feedertech.operations.vesselreport.departurecorrectionreport;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

public interface DepartureCorrectionReportDao {

	public DepartureCorrectionReportResultBean getVesselList();

	public DepartureCorrectionReportResultBean getVoyageList(String vesselCode);

	public DepartureCorrectionReportResultBean getPortList(String voyageId, boolean isAgent, String portCodes);

	public DepartureCorrectionReportResultBean getDepartureReportList(DepartureCorrectionReportBean departureReport, boolean isAgent, String userPort);

	public String getNextPort(String voyageNo, int portSeq);

	public DepartureCorrectionReportBean getVesselSpeed(String vesselCode);

	public List<BunkerTypeBean> getbunkerquantity(DepartureCorrectionReportBean departureReport);

	public boolean getCountStatus(DepartureCorrectionReportBean departureReport);

	public List<List<Integer>> getContainerList(DepartureCorrectionReportBean departureReport);

	public DepartureCorrectionReportResultBean insertVesslDepartureReport(DepartureCorrectionReportBean vesselDepartureReport);
	
	public DepartureCorrectionReportResultBean insertVesslDepartureReportCrReq(DepartureCorrectionReportBean vesselDepartureReport);


	public DepartureCorrectionReportBean getVesselDepartureReport(String vesselDepartureId);

	public DepartureCorrectionReportResultBean deleteVesselDeparture(String departureId, String userId);

	public DepartureCorrectionReportResultBean updateVesslDepartureReport(DepartureCorrectionReportBean vesselDepartureReport);

	public boolean checkDepartureExist(DepartureCorrectionReportBean departureReport);

	public boolean checkArrivalExist(DepartureCorrectionReportBean departureReport);

	public String checkarrivaldtlisthere(DepartureCorrectionReportBean vesselDepartureReport);

	boolean isthereinArrival(DepartureCorrectionReportBean vesselDepartureReport);

	boolean getcheckrecordexists(DepartureCorrectionReportBean vesselDepartureReport);
	
	public double getArrivalRobQuantity(DepartureCorrectionReportBean vesselDepartureReport) ;
	
	public DepartureCorrectionReportBean getVesselDepartureReportFromSPCA(DepartureCorrectionReportBean departureReport);

	public String checkEstimateApproved(String arrivalId);

	public DepartureCorrectionReportResultBean checkArrival(DepartureCorrectionReportBean vesselDepartureReport);

	public DepartureCorrectionReportResultBean sendMail(DepartureCorrectionReportBean departureReport, HttpServletRequest request);

	public DepartureCorrectionReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request);

	public DepartureCorrectionReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request);

	public DepartureCorrectionReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request);

	public DepartureCorrectionReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request);

	public EstimatesResultBean approveEstimates(Estimates estimates, String string);

	public boolean approveestimatesCharterHireCost(Estimates estimates);

	public boolean approveestimatesBunkerGOCost(Estimates estimates);

	public boolean PortCostEstimatePass(Estimates estimates);

	public boolean approveestimatesBunkerFOCost(Estimates estimates);
}
