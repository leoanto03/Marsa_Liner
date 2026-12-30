package com.feedertech.operation.report.voyageCostingOptimizedMax;

import java.io.IOException;

import com.feedertech.common.util.CustomException;

public interface VoyageCostingServiceOptmzdMax {
	
	public String excelExport(String path, String imgPath, String voyage, String revenueParam, String estimateParam) throws CustomException, IOException, Exception;

	double getContainerDetails(String voyage, String port, String type, String portseq);

	double getReeferAllowanceCost(String voyage);


}
