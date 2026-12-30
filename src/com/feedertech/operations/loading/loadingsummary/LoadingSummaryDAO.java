package com.feedertech.operations.loading.loadingsummary;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

public interface LoadingSummaryDAO {

	public List<LoadingSummaryBean> getMyVesslList(String formCode, String userId);

	public List<LoadingSummaryBean> getVoyageList();

	public List<LoadingSummaryBean> getVesselList(String voyageCode);

	public List<LoadingSummaryBean> getVoyageList(String vesselCode);

	public LoadingSummaryResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList);

	public List<LoadingSummaryBean> getSlotDropDownList();
	
	public List<LoadingSummaryBean> getSubSlotDropDownList();

	public boolean checkexistvoyage(String voyage);

	public String getVoaygeParty(String voyage);

	public boolean checkdepartuerhdr(String voyage, String pol, int polSequence);
	
	
	public boolean checkETD(String voyage, String pol, int polSequence,int methodId);
	
	
	public boolean checkETDforo(String voyage, String pol, int polSequence,int methodId);

	public boolean checkApprvedaft48hrs(String voyage, String pol, String polSequence);

	public String getSailingDate(String voyage, String pol, String polSequence, String pod, String podSequence);

	public int getCountDays(String sailingDate);

	public List getLoadingSummaryDetails(int limitCount, int offset, String formCode, String userId, boolean isAgent, String portList);

	public LoadingSummaryResult insertLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext,
			String blgenerated, String exvoyage, String userId);

	public LoadingSummaryResult modifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext,
			String userId);

	public LoadingSummaryResult approveLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext,
			String userId, Map purchasequoteMP);

	public boolean agencyTariffUpdate(String userId, LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	public LoadingSummaryResult deleteLoadingSummary(String LoadingID,String bookdtlid, String userId);

	public LoadingSummaryResult unlockLoadingSummary(String LoadingID,String bookdtlid,String userId);

	public boolean updateDraftLoadingList(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext, String userId);

	public boolean adminConfirmmodifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext, String userId);

	public String getExVoyage(String bookingReqid);

	public List<LoadingSummaryBean> getViewAddLoadingSummary(String vessel, String voyage, String pol, String polSequence, String pod, String slotAc,
			String stack,String mloName);

	public List<LoadingSummaryBean> getViewModifyLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String methodName, String stack, String mloName);

	public List<LoadingSummaryBean> getViewApproveLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String stack,String mloName);

	public List<LoadingSummaryBean> getViewUnlockLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String methodName, String stack,String mloName);

	public List<LoadingSummaryBean> getViewAdminUnlockLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotac,
			String stack,String mloName);

	public List<LoadingSummaryBean> getViewAdminUnlockApproveLoadingSummary(String voyage, String polName, String polSequence, String podName,
			String slotac, String stack,String mloName);

	public List<LoadingSummaryBean> getViewAdminUnlockOldDraft(String voyage, String polName, String polSequence, String podName, String slotAc,String mloName);

	public List<LoadingSummaryBean> getViewLoadingSummary(String voyage, String pol, String polSequence, String pod, String slotAc, String loadingId,
			String stack,String mloName);

	public List<LoadingSummaryBean> getSlotList(String voyage, String pol, String polSequence, String pod, String slotAc, String loadingId, String stack);

	public List<LoadingSummarySlotBean> getViewSlotPortListLoadingSummary(String voyage, String pol, String polSequence, String pod, String slotAc,
			String loadingId, String stack);

	public List<LoadingSummarySlotBean> getViewSlotListLoadingSummary(String voyage, String pol, String polSequence, String pod, String slotAc,
			String loadingId, String stack);

	public String getShowSailingDate(String voyage, String pol, String polSequence, String pod, String slotAc,int id);

	public boolean checkLoadingId(String voyage, String pol, String polSequence);

	public boolean checkApproveDate(String voyage, String pol, String polSequence);

	public boolean checkSailingDate(String voyage, String pol, String polSequence);

	public boolean getLoadingSummaryStatus(String loadingid);

	public List<LoadingSummaryBean> getViewUpdateLoadingSummary(String loadinid);

	public LoadingSummaryResult updateLoadingSummary(LoadingSummaryDTOBean objUpdateloadingSummaryData,
			LoadingSummaryBean objmodifyLoadingSummaryBean, String userId);

	public String getShowSailingDate1(String voyage, String polName, String polSequence, String podName, String slotAc, String loadingId);

	public String getVesselName(String voyage);

	public boolean CompareSailingDateWithLoading(String sailingDate, String voyage, String polName, String polSequence, String podName, String slotAc);

	public boolean CompareSailingDateWithLoading(int size, String voyage, String polName, String polSequence, String podName, String slotAc);

	public void sailingDateExist(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	
	public String getactivityCode(String voyage);

	public boolean checkarrivalrpt(String voyage, String polSequence);

	public boolean checkDeparturerpt(String voyage, String polSequence);

	public String checkUnlockTime(String voyage, String pol, String polSequence);

	public boolean checkCharterHired(String vessel, String voyage, String pol, String polSequence);

	public String getVessel(String voyage);

	public boolean rejectCorrectionApprove(String correctionDtlId,String userId,Set<String> correctionSet);

	public List<LoadingSummaryBean> getViewAdminApproveLoadingSummary(LoadingSummaryResult objPassedParmeters);

	public List<LoadingSummaryCorrectionBean> getViewCorrectionApproveDetailsLatest(LoadingSummaryResult objPassedParmeters,String dept);

	/**
	 * New flow overload: filters CA rows by the effective-depts set computed
	 * for the logged-in user (union of correction_advise_approver entries +
	 * employee_master.dept). The set semantics let one user act on multiple
	 * depts (e.g. a head migrating between depts during the transition).
	 * If FINANCE (DP011) is in the set, invoiced 'W' rows surface regardless
	 * of their stored c.department (L1 Finance routing for post-invoicing).
	 * If the set is empty, no rows surface.
	 */
	public List<LoadingSummaryCorrectionBean> getViewCorrectionApproveDetailsLatest(LoadingSummaryResult objPassedParmeters, java.util.Set<String> effectiveDepts);

	public boolean updateCorrectionApprove(LoadingSummaryCorrectionBean ListIteratornext, String userID);
	
	public boolean addLoadingSummaryByCorrectionApprove(LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean, String userId);

	public boolean checkQuotaionExist(String loadingId);

	public List<LoadingSummaryCorrectionBean> getViewCorrectionAdviceDetailsNew(LoadingSummaryResult objPassedParmeters);

	public LoadingSummaryResult insertCorrectionAdviceNew(LoadingSummaryCorrectionBean objLoadingSummaryCorrectionBean, String userId);

	public LoadingSummaryCorrectionBean getApprovedCorrectionDtls(String correctionId);
	
	public List<LoadingSummaryCorrectionBean> getRejectCorrectionDtls(String correctionId);
	
	public boolean bunkerConfirmation(String voyage,String pol, String type,String sailingDat);

	public List<LoadingSummaryCorrectionBean> requestForCorrection(LoadingSummaryCorrectionBean obj) throws SQLException;
	
	public List<LoadingSummaryCorrectionBean> getPendingList(int limit, int offset, String formCode, String userId);

	public boolean purcahseQuoteConfirmation(String voyage);
	
	public Boolean checkFirtLgAppr(String loadinIds);

	public String getFirtLgAppr(String loadinIds);
	
	public boolean checkPurchaseQuotaionExist(String loadingId,int id);
	
	public boolean checkPurchaseQuotaionExistOrNot(String voyage,String pol,String pod);

	public Map checkPurchaseQuotaionExistOrNotNew(String voyage,String pol,String pod);
	
	public List<LoadingSummarySlotNtApBean> setSlotWiseNtApprovedDtl(String voyage, String pol, String polSeq, String pod, String podSeq, String slot, String stack);

	public List<LoadingSummarySlotBean> setSlotWiseNtApprovedDtlFinal(String voyage, String pol, String polSeq, String pod, String podSeq, String slot, String stack);

	public String getVoyaageCompanyCode(String voyage);

	public List<SelectivityBean> getSlotList();

	public List<SelectivityBean> getSubSlotList();

	public List<SelectivityBean> getmlo();

	public List<LoadingSummaryCorrectionBean> getRequestForCorrectDetls(LoadingSummaryCorrectionBean objValues);

	public boolean getSectorId(String voyage);
	
	public List<SelectivityBean> getMloPayerList(String mlo,String poldtl,String poddtl, String loadingID);

	public boolean updateCorrectionPartialApproveDetail(LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean, String userId);

	public boolean updateCorrectionPartialHeaderDetail(String correctionId, String userId, String department);

	/**
	 * Returns the set of department codes the user is registered as an
	 * approver for in correction_advise_approver (active rows only).
	 * Used together with employee_master.dept to compute the user's
	 * effective approver-dept set.
	 */
	public java.util.List<String> getUserApproverDepts(String empId);
	
	public List<LoadingSummaryCorrectionBean> getDepartwiseCAReqdetails(String caNo,String Dept);

	public List<LoadingSummaryBean> getAllPol(String formCode);

	public List<LoadingSummaryBean> getVoyage(String vesselId, String formCode);
	
	public Boolean checkShiftBooking (LoadingSummaryDTOBean objLoadingSummaryDTOBean);
	
	public Boolean checkVoyageStartDate (String voyageId);
	
	public List<LoadingSummaryCorrectionBean> getViewCorrectionAdviceDetailsNewDispute(LoadingSummaryResult objPassedParmeters);

	public LoadingSummaryResult getPortSeq(String invoice);

	public Boolean checkCAStatus (String correction_id);

	public boolean checkIsLoadingApproved(String vessel,String voyage,String pol, String pod, String mlo);

	public String getVoyageType(String voyage);
	
	public LoadingSummaryCorrectionBean getCorrectionDetailsforMailManual(String caNumber);

	public boolean checkWoNumberExist(String woNumber, String voyage);

	public String getWoNumberExistVoy(String woNumber, String voyage);

	public boolean insertFiles(String crId, String filename, String path);

	public String getcorrectionId(String crId);
	
	public List<Map<String, Object>> checkTsTHCRateAvailablity(String voyageId);
	
	public void addTdrDelayedApprovalDetails(LoadingSummaryDTOBean loadingSummaryDTOBean, String approvedUserId);

	public List<LoadingSummaryBean> getViewAddNILLoadingSummary(String vessel, String voyage, String pol, String polSeq, String pod, String slot, String stack, String mloName);

	public LoadingSummaryResult insertNILLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean objLoadingSummaryBean, String blgenerated,
			String exVoyage, String userId);

	public String checkForNIL_Loadings(List<LoadingSummaryBean> listLoadingSummary, UserDetail userDetails,
			String voyage);

	public String getOffHireCheck(String voyage, String pol, String polSeq);

	public String checkSailing_date(LoadingSummaryDTOBean objLoadingSummaryDTOBean);

	boolean isProformaAllocated(String BookDtlId);
}