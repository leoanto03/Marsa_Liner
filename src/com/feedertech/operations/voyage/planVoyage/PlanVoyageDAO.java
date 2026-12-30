package com.feedertech.operations.voyage.planVoyage;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.google.common.collect.ListMultimap;

public interface PlanVoyageDAO {

	public List<VoyageBean> getVoyageList(VoyageBean voyageBean) throws Exception;

	public List<VoyageBean> getPlanVoyageList(VoyageBean voyage, String userId) throws Exception;

	public List<VoyageBean> getVesselList(String formCode, String userId) throws Exception;
	
	public List<VoyageBean> getCompanyList(String formCode, String userId) throws Exception;


	public List<VoyageBean> getActivityTypes() throws Exception;

	public List<VoyageBean> getServiceList(VoyageBean voyageBean, String companyCode) throws Exception;

	public List<VoyagePortBean> getPortList(VoyageBean voyageBean) throws Exception;

	public List<VoyagePortBean> getVoyageDtlList(VoyageBean voyageBean) throws Exception;

	public String getDistance(String fromPort, String toPort,String sector) throws Exception;

	public PlanVoyageResultBean savePlanVoyage(PlanVoyageResultBean planVoyageResultBean);

	Boolean checkPrevVoyageDate(PlanVoyageResultBean planVoyageResultBean);
	
	Boolean checkPrevVoyageDateUpdate(PlanVoyageResultBean planVoyageResultBean);
	
	public boolean getVoyPortRotCheck(String voyageBean);
	
	public List<VoyageBean> getEditVoyageHeader(VoyageBean voyageBean) throws Exception;

	public List<VoyagePortBean> getEditVoyageDtlList(VoyageBean voyageBean) throws Exception;

	public PlanVoyageResultBean updatePlanVoyage(PlanVoyageResultBean planVoyageResultBean);
	
	public PlanVoyageResultBean updatePlanVoyagecoastal(PlanVoyageResultBean planVoyageResultBean);
	
	public PlanVoyageResultBean deletePlanVoyage(String voyageId);

	public PlanVoyageResultBean checkClosedVoyage(VoyageBean voyageBean) throws Exception;

	public boolean checkVoyageClosed(String voyageId) throws Exception;

	public List<VoyageBean> getTerminalList() throws Exception;

	public List<VoyageBean> getMloList() throws Exception;
	
	public VoyageBean checkprojectDeclaration(String vesselCode,String sectorId) throws Exception;

	/**
	 * @param voyageBean
	 * @param opType
	 * @throws Exception
	 */
//	void sendMessage(VoyageBean voyageBean, int opType) throws Exception;

	public boolean checkCharterHireDate(String schhStartDate, String schEndDate, String vesselCode);

	public boolean checkInsuranceDate(String schhStartDate, String schEndDate, String vesselCode);

	public boolean checkInsurancePIDate(String schhStartDate, String schEndDate, String vesselCode);

	public List<SelectivityBean> getCustomerList();

	public List<SelectivityBean> getPolList();

	public boolean saveVoyagePriority(PlanVoyageResultBean planVoyageResultBean,String userId);

	public List<PriorityAllocation> editVoyagePriority(String voyageId);

	public List<SelectivityBean> getJvPartnerList();

	public List<PriorityAllocation> getVesselAllocationList(VoyageBean voyageBean);

	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean);

	public List<PriorityAllocation> editVesselAllocation(String voyageId);

	public boolean checkServiceExist(VoyageBean voyageBean,String companyCode);

	public String getLocationOfService(String serviceId);
	
	public List<SelectivityBean> getVesselListForAccounts(String formCode, VoyageBean voyageBean,String userId);
	
	public List<SelectivityBean> getActivityTypesForAccounts(VoyageBean voyageBean,String userId);

	public boolean saveVoyageCreationHeader(PlanVoyageResultBean planVoyageResultBean);
	
	public boolean checkVoyageExist(VoyageBean planVoyageHeader);
	
	public boolean checkVesselExist(VoyageBean planVoyageHeader);

	public List<SelectivityBean> getAllServiceList();
	
	public PlanVoyageResultBean checkVesselVoyage(VoyageBean voyageBean);
	
	public boolean updatePortRotation(ListMultimap<String, Integer> newPortMap,ListMultimap<String, Integer> oldPortMap,String voyageId);

	public List<VoyageBean> getVesselListWithOutThirdParty(String formCode,String userId) throws Exception;
	
	public List<SelectivityBean> getsectorList() throws CustomException;
	
	public List<PreVoyageEstimationBean> getPreVoyageEstiDetails(String vesselCode,String voyageNo) throws CustomException;

	public PlanVoyageResultBean checkglvoyage(String voyageId);

	public PlanVoyageResultBean getPreviousVoyage(VoyageBean voyageBean) throws Exception;

	public List<VoyageBean> getDeletePortLsit(PlanVoyageResultBean planVoyageResultBean);
}
