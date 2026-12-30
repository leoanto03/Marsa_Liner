package com.feedertech.operations.voyage.thirdPartyVoyage;

import java.util.List;

import com.feedertech.operations.voyage.planVoyage.PriorityAllocation;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

public interface ThirtyPartyVoyageService {

	public List<ThirdPartyVoyageBean> getVoyageList(ThirdPartyVoyageBean thirdPartyVoyageBean) throws Exception;

	public List<ThirdPartyVoyageBean> getThirdPartyVoyageList(ThirdPartyVoyageBean thirdPartyVoyageBean, String formCode) throws Exception;

	public List<ThirdPartyVoyageBean> getVesselList(String formCode) throws Exception;

	public List<ThirdPartyVoyageBean> getActivityTypes() throws Exception;

	public List<ThirdPartyVoyageBean> getServiceList(ThirdPartyVoyageBean ThirdPartyVoyageBean, String companyCode) throws Exception;

	public List<ThirdPartyVoyagePortBean> getPortList(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception;

	public List<ThirdPartyVoyagePortBean> getVoyageDtlList(ThirdPartyVoyageBean ThirdPartyVoyageBean, List<ThirdPartyVoyagePortBean> portList)
			throws Exception;

	public String getDistance(String fromPort, String toPort) throws Exception;

	public String saveThirdPartyVoyage(ThirdPartyVoyageResultBean ThirdPartyVoyageResultBean);

	public List<ThirdPartyVoyageBean> getEditVoyageHeader(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception;

	public List<ThirdPartyVoyagePortBean> getEditVoyageDtlList(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception;

	public ThirdPartyVoyageResultBean updateThirdPartyVoyage(ThirdPartyVoyageResultBean ThirdPartyVoyageResultBean);

	public boolean deleteThirdPartyVoyage(String voyageId);

	public List<ThirdPartyVoyageBean> getMloList(String voyageID) throws Exception;
	
	public boolean checkServiceExist(ThirdPartyVoyageBean partyVoyageBean,String companyCode);
	
	public String getLocationOfService(String serviceId);
	
	public boolean sendMail(ThirdPartyVoyageResultBean resultBean);

	public ThirdPartyVoyageResultBean checkPurchaseQuotValid(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean);

	public boolean checkValidationDate(String voyageId);

	public boolean sendMailForPurchaseQuote(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean);

	public String getCompanyOfService(ThirdPartyVoyageBean thirtyPartyVoyageHeader);
	
	public List<ThirdPartyVoyageBean> getVesselListWithOutOwnParty(String formCode) throws Exception;

	public List<ThirdPartyVoyageBean> getVesselListWithOutOwnParty1(String formCode) throws Exception;

	public boolean checkVoyageClosed(String voyageId) throws Exception;
	
	public ThirdPartyVoyageBean checkPortAvailInSectorMaster(String sectorCode, List<ThirdPartyVoyagePortBean> list);
	
	public ThirdPartyVoyageBean checkSamePortPair(List<ThirdPartyVoyagePortBean> list);
	
	public ThirdPartyVoyageBean prePODandCurrPOLmatch(List<ThirdPartyVoyagePortBean> list);

	public boolean saveVoyagePriority(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean, String userId);
	
	public List<PriorityAllocation> editVoyagePriority(String voyageId);
	public List<PriorityAllocation> editVesselAllocation(String voyageId);

	public List<PriorityAllocation> getVesselAllocationList(VoyageBean voyageBean);

	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean);

	public boolean getVoyPortRotCheck(String voyageBean);

	public boolean checkglvoyage(String voyageId);

	public void exportExcel(ThirdPartyVoyageBean bean, String filePath) throws Exception;

}
