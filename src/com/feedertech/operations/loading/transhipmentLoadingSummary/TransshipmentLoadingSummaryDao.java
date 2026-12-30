package com.feedertech.operations.loading.transhipmentLoadingSummary;

import java.io.FileWriter;

public interface TransshipmentLoadingSummaryDao {

	TransshipmentLoadingSummaryResultBean getVessel();

	TransshipmentLoadingSummaryResultBean getPort();

	TransshipmentLoadingSummaryResultBean getvoyage(String vessel);

	TransshipmentLoadingSummaryResultBean getCustomer();

	String getDpwEdiTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path);

	String getDischargeTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path);

	String exportCSV(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, FileWriter writer);

}
