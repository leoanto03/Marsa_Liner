package com.feedertech.operations.vesselreport.terminaldepaturereport;

import java.util.List;

import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;

public interface TerminalDepartureReportDAO {
	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String vessel, String voyage, String polName, int polSequence,
			String podName);

	public List<LoadingSummaryBean> getSlotHeaderList(String voyage, String polName, int polSequence, String podName);

	public List<LoadingSummarySlotBean> getViewSlotwithPortList(String voyage, String polName, int polSequence, String podName);

	public List<LoadingSummarySlotBean> getSlotBasedTotalList(String voyage, String polName, int polSequence, String podName);

	public List<LoadingSummarySlotBean> getViewSlotwithPortList1(String voyage, String polName, int polSequence, String podName);

	public List<LoadingSummarySlotBean> getSlotBasedTotalList1(String voyage, String polName, int polSequence, String podName);

	TerminalDepartureBean vesselDetails(String vesselId, String voyage, String polName, int polSequence, String podName);

}
