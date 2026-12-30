package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

import java.sql.SQLException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

public interface IArrivalCorrectionReportDao {

	public ArrivalCorrectionReportResultBean getVesselList(boolean isAgent, String userPort);

	public ArrivalCorrectionReportResultBean getVoyageList(String vesselCode, boolean isAgent, String userPort);

	public ArrivalCorrectionReportResultBean getPortList(String voyageId, boolean isAgent, String userPort);

	public ArrivalCorrectionReportResultBean getArrivalReportList(ArrivalCorrectionReportBean arrivalReport, boolean isAgent, String userPort);

	public List<Integer> getContainerList(ArrivalCorrectionReportBean arrivalReport);

	public List<BunkerTypeBean> getBunkerTypeList();

	public ArrivalCorrectionReportResultBean insertVesslArrivalReport(ArrivalCorrectionReportBean vesselArrivalReport);

	public ArrivalCorrectionReportResultBean insertVesslArrivalReportCr(ArrivalCorrectionReportBean vesselArrivalReport);

	public ArrivalCorrectionReportBean getVesselArrivalReport(String vesselArrivalid);

	public ArrivalCorrectionReportResultBean updateVesselArrivalReport(ArrivalCorrectionReportBean vesselArrivalReport);

	public ArrivalCorrectionReportResultBean deleteVesselarrival(String arrivalId, String userId);

	public ArrivalCorrectionReportBean getAddDetails(ArrivalCorrectionReportBean arrivalReport);

	public String checkVesselArrivalExists(ArrivalCorrectionReportBean vesselArrivalReport);

	public String portCode(String voyageId, int seqId);

	public String vesselCode(String vesselName);

	public String checkArrivalDtlIsThere(ArrivalCorrectionReportBean arrivalReport) throws SQLException;
	
	public double getBunkerDeptFuelQuantity(ArrivalCorrectionReportBean arrivalReport);
	
	public ArrivalCorrectionReportResultBean search(ArrivalCorrectionReportBean vesselPerf);
	
	public ArrivalCorrectionReportResultBean searchForRef(ArrivalCorrectionReportBean vesselPerf);

	public String checkEstimateApproved(String arrivalId);
	
	public ArrivalCorrectionReportResultBean checkDeparture(ArrivalCorrectionReportBean bean);
	
	public ArrivalCorrectionReportResultBean sendMail(ArrivalCorrectionReportResultBean departureReport, HttpServletRequest request);

	public ArrivalCorrectionReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request);

	public ArrivalCorrectionReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request);

	public ArrivalCorrectionReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request);

	public ArrivalCorrectionReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request);
	
	public EstimatesResultBean approveEstimates(Estimates estimates, String string);

	public boolean approveestimatesCharterHireCost(Estimates estimates);

	public boolean approveestimatesBunkerGOCost(Estimates estimates);

	public boolean PortCostEstimatePass(Estimates estimates);

	public boolean approveestimatesBunkerFOCost(Estimates estimates);
	
	public boolean CheckCorrectionRequest(String arrivalReportId);
	
}
