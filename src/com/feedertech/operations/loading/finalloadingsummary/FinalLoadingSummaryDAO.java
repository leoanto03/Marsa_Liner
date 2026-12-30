package com.feedertech.operations.loading.finalloadingsummary;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;

public interface FinalLoadingSummaryDAO {

	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String vessel, String voyage, String polName,
			String podName, String slotAc, int id, String stack, String sid,FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public List<LoadingSummaryBean> getViewLoadingSummaryDetailswithAudit(String voyage, String polName,String podName,
			String slotAc, String stack,FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public List<LoadingSummaryBean> getSlotHeaderList(String voyage, String polName, String podName,  String slotAc,
			String stack,FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public List<LoadingSummarySlotBean> getViewSlotwithPortList(String voyage, String polName,  String podName,
			String slotAc, String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public List<LoadingSummarySlotBean> getSlotBasedTotalList(String voyage, String polName,  String podName,
			String slotAc, String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public FinalLoadingSummaryBean fetchingActivityService(String voyage);

	public FinalLoadingSummaryResultBean getcontainerMapValues(FinalLoadingSummaryBean objBean);

	public boolean UpdateContainerInSlotMsgDtlTabl(String blNo, String slotmsgDtlId);

	public List<LoadingSummaryContainerBean> getUtilizedTeus(String voyage, String polName, int polSequence, String podName, String slotAc,
			String stack);

	public List<Map<String, Object>> checkUnlockDataOrNot(String vessel, String voyage, String polName,String podName,
			String slotAc, String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public boolean checkTSContainer(String voyage, String bookDetailId,String containerNo);

	public boolean UpdateContainerDtlsTsSlotMsgDtl(String bookDetailId,String slotmsgDtlId);

	public String getPolForAgent(String voyage, String userPortStr);

	public List<LoadingSummaryBean> getSlotHeaderListDF(String voyage, String pol, String pod, String slotAc,
			String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public List<LoadingSummarySlotBean> getViewSlotwithPortListDF(String voyage, String pol, String pod, String slotAc,
			String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public List<LoadingSummarySlotBean> getSlotBasedTotalListDF(String voyage, String pol, String pod, String slotAc,
			String stack, FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public FinalLoadingSummaryAuditBean getRowAuditTrail(String loadingId) throws CustomException;

}