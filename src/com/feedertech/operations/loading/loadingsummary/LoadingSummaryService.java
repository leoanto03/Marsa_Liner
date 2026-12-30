package com.feedertech.operations.loading.loadingsummary;

import java.sql.SQLException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface LoadingSummaryService {

	public List getMyVesslList(String formCode);

	public List getVoyageList();

	public List getVesselList(String voyageCode);

	public List getVoyageList(String vesselCode);

	public LoadingSummaryResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList);

	public List getLoadingSummaryDetails(int limitCount, int offset, String formCode, String userId);

	public List getslotList();
	
	public List getSubslotList();

	public LoadingSummaryResultBean getViewLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewAddLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewModifyLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewDeleteLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewApproveLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);
	
	public LoadingSummaryResultBean getViewAdminApproveLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);
	
	public LoadingSummaryResultBean getViewAdminLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewUnlockLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewCorrectionAdviceandApproveDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewAdminUnlockLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewAdminUnlockApproveLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData);

	public LoadingSummaryResultBean getViewAdminUnlockOldDraft(String voyage, String vessel, String pol,String mloName);

	public LoadingSummaryResultBean getViewUpdateLoadingSummary(String LoadingId, String voyage);

	public LoadingSummaryResult addLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult modifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult deleteLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult approveLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult unlockLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult adminConfirmModifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult draftModifyLoadingSummaryDetails(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult insertCorrectionAdviceDetails(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult addCorrectionApproveDetails(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult supdateLoadingSummary(LoadingSummaryDTOBean objUpdateloadingSummaryData);

	public LoadingSummaryResultBean deleteRowLoadingSummary(String loadingId,String bookdtlid);

	public LoadingSummaryResultBean getViewRemoveUnlockLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData);

	public LoadingSummaryResult exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName);

	public boolean rejectCorrectionApproveDetails(LoadingSummaryDTOBean viewloadingSummaryData);

	public LoadingSummaryResult insAdminapproveLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	List<LoadingSummaryCorrectionBean> requestForCorrection(LoadingSummaryCorrectionBean obj) throws SQLException;
	
	public List<LoadingSummaryCorrectionBean> getPendingList(int limit, int offset, String formCode, String userId) throws Exception;

	public void excellexport(LoadingSummaryResultBean objWholeData, String filepath, LoadingSummaryCorrectionBean objExCorrection);

	public List<SelectivityBean> getMloPayerList(String mlo,String poldtl,String poddtl, String loadingID);

	public LoadingSummaryResult addPartialCorrectionApproveDetails(LoadingSummaryDTOBean viewloadingSummaryData);

	public List<LoadingSummaryBean> getAllPol(String formCode);

	public List<LoadingSummaryBean> getVoyage(String vesselId, String formCode);
	
	
	public LoadingSummaryResultBean getViewCorrectionAdviceandApproveDetails1(LoadingSummaryDTOBean viewobjloadingSummaryData);


	public boolean checkIsLoadingApproved(String vessel,String voyage,String pol, String pod, String mlo);
	
	public boolean sendCorrectionApprovedMailManual(String caNumber);

	public boolean insertFiles(String crId, String originalFilename, String filepath);

	public String getcorrectionId(String crId);

	public LoadingSummaryResultBean getviewaddNILLoadingSummary(LoadingSummaryDTOBean viewloadingSummaryData);

	public LoadingSummaryResult addNILLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

}