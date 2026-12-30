package com.feedertech.operation.report.voyageCosting;

import java.io.IOException;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VoyageCostingService {

	public VoyageCostingResultBean getvessel(String formCode);

	public VoyageCostingResultBean getvoyage(String vesselId);
	
	public VoyageCostingResultBean getRvcRemarks(String voyage);
	
	public VoyageCostingResultBean updateRemarks(VoyageCosting objDisbursementInvoiceBean);

	public VoyageCostingResultBean getvoyageListNew(String vesselId);

	public String excelExport(String path, String imgPath, String voyage, String revenueParam) throws CustomException, IOException, Exception;
	
	public String exportExcelVoyageWise(String path, String imgPath, String fromDate,String  toDate, String service) throws CustomException, IOException, Exception;

	public String exportPortRotation(String path, String imgPath, String fromDate,String  toDate, String service, String vessel, String voyage) throws CustomException, IOException, Exception;
	
	public void portTariffExcelExport(String path, String voyage, String vessel) throws CustomException;
	
	//public void terminalStevedore(String path, String voyage, String vessel) throws CustomException;

	public VoyageCostingResultBean checkNextVoyageArrivalReport(String voyage);
	
	public VoyageCostingResultBean checkRVCReviewVoyageApproval(String voyage);
	
	public VoyageCostingResultBean getPendingWPRVoyageCosting(String voyage);

	public VoyageCostingResultBean checkTdrApproved(String voyage);
	
	boolean excellExport(VoyageCostingResultBean objVoyageCostingResultBean, VoyageCosting objVoyageCosting, String pdfFile) throws Exception;
	
	public String getVoyagePortRotation(String voyage) throws CustomException;
		
	public VoyageCostingResultBean updateRVCReviewHOD(VoyageCosting objVoyageCosting) throws CustomException;
	
	public VoyageCostingResultBean updateRVCReviewCapt(VoyageCosting objVoyageCosting) throws CustomException;
	
	public VoyageCostingResultBean approveVoyage(VoyageCosting objVoyageCosting) throws CustomException;

	public VoyageCostingResultBean getChartValues(String fromDate, String toDate, String service, String vessel, String voyage);

	public VoyageCostingResultBean getSearchValues(String fromDate, String toDate, String service, String vessel, String voyage);

	public VoyageCostingResultBean getCostDetails(String voyageId) throws Exception;
	
	public VoyageCostingResultBean getButtonUserRights();

	public List<VoyageCosting> getRvcVoyageCloseList();

}
