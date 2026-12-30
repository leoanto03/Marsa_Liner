package com.feedertech.operations.loading.transSummary;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

public interface TransSummaryService {

	public List<TransSummaryDtlBean> getDischargeData(TransSummaryBean ibean);
	
	public List<TransSummaryDtlBean> getTSDLReport(TransSummaryBean iibean);

	public List<TransSummaryDtlBean> getPendingAllocationData(TransSummaryBean bean);

	public List<TransSummaryBean> getTransSummary(TransSummaryBean bean);

	public String insertBooking(List<TransSummaryBean> list, TransSummaryBean bean, String path);

	public String exportCSV(TransSummaryBean bean, String path);

	public String exportLoadListCSV(TransSummaryBean bean, String path);

	public String generateTransSummaryexcel(TransSummaryBean bean, String path) throws Exception;

	public String generateLoadTransSummaryexcel(TransSummaryBean bean, String path) throws Exception;

	public String getmanifestFile(TransSummaryBean bean, String path);

	public List<CommonUtilityBean> getVoyage(String vessel);

	public String insertStackUsage(List<TransSummaryBean> list, TransSummaryBean bean);

	public TransSummaryBean getEmailData();
	public List<TransSummaryDtlBean> updateETA(TransSummaryResultBean bean) throws Exception;
	public String traceDischargeFiling(TransSummaryBean bean, String path) throws Exception;
	public String traceLoadFiling(TransSummaryBean bean, String path)throws Exception;
	
	public boolean updateActType(TransSummaryResultBean bean) throws Exception;
	
	public TransSummaryBean uploadPdfFile(MultipartFile file);
	
	public String writeExcel(List<TransSummaryBean> headerDataList, String path, MultipartFile file) throws Exception;
	
	public List<TransSummaryBean> getMissingList(TransSummaryBean objWholeData) throws CustomException;
	public List<TransSummaryBean> getExcessList(TransSummaryBean objWholeData) throws CustomException;
	
	public void excellexport(TransSummaryBean objWholeData, String filepath, String fileNme);
	
	public TransSummaryBean checkPortRotation(TransSummaryBean bean);
	public List<TransSummaryBean> getStackusageid()  throws Exception;
	public boolean update1(TransSummaryBean bean);

	TransSummaryResultBean exportCSVcheck(TransSummaryBean bean);
}
