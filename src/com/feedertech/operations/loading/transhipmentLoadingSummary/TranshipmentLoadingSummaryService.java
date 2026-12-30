package com.feedertech.operations.loading.transhipmentLoadingSummary;

public interface TranshipmentLoadingSummaryService {

	TransshipmentLoadingSummaryResultBean getvessel();

	TransshipmentLoadingSummaryResultBean getvoyage(String vessel);

	TransshipmentLoadingSummaryResultBean getPort();

	TransshipmentLoadingSummaryResultBean getCustomer();

	public String getDpwEdiTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path);

	String getDischargeTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path);

	public String exportCSV(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path);

}
