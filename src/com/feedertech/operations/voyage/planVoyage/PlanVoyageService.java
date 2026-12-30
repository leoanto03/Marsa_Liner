package com.feedertech.operations.voyage.planVoyage;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface PlanVoyageService {

	public List<VoyageBean> getVoyageList(VoyageBean voyageBean) throws Exception;

	public List<VoyageBean> getPlanVoyageList(VoyageBean voyage) throws Exception;

	public List<VoyageBean> getVesselList(String formCode) throws Exception;
	
	public List<VoyageBean> getCompanyList(String formCode) throws Exception;


	public List<VoyageBean> getActivityTypes() throws Exception;

	public List<VoyageBean> getServiceList(VoyageBean voyageBean, String companyCode) throws Exception;

	public List<VoyagePortBean> getPortList(VoyageBean voyageBean) throws Exception;

	public List<VoyagePortBean> getVoyageDtlList(VoyageBean voyageBean) throws Exception;

	public String getDistance(String fromPort, String toPort,String sector) throws Exception;

	public PlanVoyageResultBean savePlanVoyage(PlanVoyageResultBean planVoyageResultBean);

	Boolean checkPrevVoyageDate(PlanVoyageResultBean planVoyageResultBean);
	
	Boolean checkPrevVoyageDateUpdate(PlanVoyageResultBean planVoyageResultBean);
	
	public List<VoyageBean> getEditVoyageHeader(VoyageBean voyageBean) throws Exception;
	
	public boolean getVoyPortRotCheck(String voyageBean);

	public List<VoyagePortBean> getEditVoyageDtlList(VoyageBean voyageBean) throws Exception;

	public PlanVoyageResultBean updatePlanVoyage(PlanVoyageResultBean planVoyageResultBean);
	
	public PlanVoyageResultBean updatePlanVoyagecoastal(PlanVoyageResultBean planVoyageResultBean);

	public PlanVoyageResultBean deletePlanVoyage(String voyageId);

	public PlanVoyageResultBean checkClosedVoyage(VoyageBean voyageBean) throws Exception;

	public boolean checkVoyageClosed(String voyageId) throws Exception;

	public List<VoyageBean> getTerminalList() throws Exception;

	public List<VoyageBean> getMloList() throws Exception;

	public boolean checkCharterHireDate(String schhStartDate, String schEndDate, String vesselCode);

	public boolean checkInsuranceDate(String schhStartDate, String schEndDate, String vesselCode);

	public boolean checkInsurancePIDate(String schhStartDate, String schEndDate, String vesselCode);

	public boolean sendMail(PlanVoyageResultBean planVoyageResultBean);
	
	public boolean sendMailforInsurance(PlanVoyageResultBean planVoyageResultBean);

	public boolean sendMailForSeqChanges(PlanVoyageResultBean planVoyageResultBean);
	
	public List<SelectivityBean> getCustomerList();
	
	public List<SelectivityBean> getPolList();
	
	public boolean saveVoyagePriority(PlanVoyageResultBean planVoyageResultBean,String userId);
	
	public List<PriorityAllocation> editVoyagePriority(String voyageId);
	
	public List<SelectivityBean> getJvPartnerList();
	
	public List<PriorityAllocation> getVesselAllocationList(VoyageBean voyageBean);
	
	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean);
	
	public List<PriorityAllocation> editVesselAllocation(String voyageId);
	
	public boolean checkServiceExist(VoyageBean voyageBean,String companyCode);
	
	public PlanVoyageDTOBean checkSamePortPair(List<VoyagePortBean> list);
	
	public PlanVoyageDTOBean prePODandCurrPOLmatch(List<VoyagePortBean> list);
	
	public String getLocationOfService(String serviceId);

	public List<SelectivityBean> getVesselListForAccounts(String formCode, VoyageBean voyageBean);

	public List<SelectivityBean> getActivityTypesForAccounts(VoyageBean voyageBean);
	
	public boolean saveVoyageCreationHeader(PlanVoyageResultBean planVoyageResultBean);

	public boolean checkVoyageExist(VoyageBean planVoyageHeader);

	public boolean checkVesselExist(VoyageBean planVoyageHeader);

	public List<SelectivityBean> getAllServiceList();

	public PlanVoyageResultBean checkVesselVoyage(VoyageBean voyageBean);

	public List<VoyageBean> getVesselListWithOutThirdParty(String formCode) throws Exception;
	
	public List<SelectivityBean> getsectorList() throws CustomException;
	
	public List<PreVoyageEstimationBean> getPreVoyageEstiDetails(String vesselCode,String voyageNo) throws CustomException;
	
	public VoyageBean checkprojectDeclaration(String vesselCode,String sectorId) throws Exception;

	public PlanVoyageResultBean checkglvoyage(String voyageId);
	
	public PlanVoyageResultBean getPreviousVoyage(VoyageBean voyageBean) throws Exception;
}
