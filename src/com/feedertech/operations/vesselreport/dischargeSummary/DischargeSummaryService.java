package com.feedertech.operations.vesselreport.dischargeSummary;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.operations.loading.loadingsummary.LoadingSummaryDTOBean;

public interface DischargeSummaryService {

	public DischargeSummaryResultBean getViewLoadingSummary(DischargeSummaryDTO objDischargeSummaryDTO);

	public boolean exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileName);

	public DischargeSummaryBean getFecthingActivityService(String voyageCode);

	public DischargeSummaryResultBean insertConfrimTotDetails(DischargeSummaryBean objBean);

	public DischargeSummaryResultBean checkDetailexist(DischargeSummaryDTO objDischargeSummaryDTO);

	public String uploadFile(MultipartFile file, String vessel, String voyage, String pod) throws IOException, Exception;
}
