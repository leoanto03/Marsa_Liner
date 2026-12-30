package com.feedertech.operations.vesselreport.terminaldepaturereport;

import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryDTO;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryResultBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;

public interface TerminalDepartureReportService {

	public FinalLoadingSummaryResultBean getViewLoadingSummary(FinalLoadingSummaryDTO objFinalLoadingSummaryDTO);

	public boolean exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName);

	TerminalDepartureBean vesselDetails(String vesselId, String voyage, String polName, int polSequence, String podName);
}
