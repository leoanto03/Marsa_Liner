package com.feedertech.operations.vesselreport.dischargeSummary;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;

public interface DischargeSummaryDAO {

	public List<LoadingSummaryBean> getViewLoadingSummaryDetails(String voyage, String polName, int polSequence, String podName, int podSequence,
			String slotAc, String stack);

	public List<LoadingSummaryBean> getSlotHeaderList(String voyage, String polName, int polSequence, String podName, int podSequence, String slotAc,
			String stack);

	public List<LoadingSummarySlotBean> getViewSlotwithPortList(String voyage, String polName, int polSequence, String podName, int podSequence,
			String slotAc, String stack);

	public List<LoadingSummarySlotBean> getSlotBasedTotalList(String voyage, String polName, int polSequence, String podName, int podSequence,
			String slotAc, String stack);

	public DischargeSummaryBean fetchingActivityService(String voyage);

	public DischargeSummaryResultBean insertConfrimTotDetails(DischargeSummaryBean objBean);

	public DischargeSummaryResultBean checkDetailexist(DischargeSummaryDTO objDischargeSummaryDTO);

	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean, String vessel,
			String voyage, String pod) throws Exception;

}