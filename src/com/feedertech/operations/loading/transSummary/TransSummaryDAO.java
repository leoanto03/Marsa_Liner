package com.feedertech.operations.loading.transSummary;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeUploadAlertBean;


public interface TransSummaryDAO {

	public List<TransSummaryDtlBean> getDischargeData(TransSummaryBean ibean);
	
	public List<TransSummaryDtlBean> getTSDLReport(TransSummaryBean iibean);

	public List<TransSummaryDtlBean> getPendingAllocationData(TransSummaryBean bean);

	public List<TransSummaryBean> getTransSummary(TransSummaryBean bean,List<String> tdlLoadIdforSTACK);

	public String insertBooking(List<TransSummaryBean> list, TransSummaryBean bean, StringBuffer bookingIds);

	public String exportCSV(TransSummaryBean bean, BufferedWriter writer);

	public String exportLoadListCSV(TransSummaryBean bean, FileWriter writer);

	public List<Map<String, Object>> getExcelTransSummary(TransSummaryBean bean);

	public String getmanifestFile(TransSummaryBean bean, FileWriter writer);

	public List<CommonUtilityBean> getVoyage(String vessel);

	public List<Map<String, Object>> getMailTransSummary(String columnname, String bookingdetail);

	public List<Map<String, Object>> getLoadTransSummary(TransSummaryBean bean);

	public TransDischargeUploadAlertBean insertStackUsage(List<TransSummaryBean> list, TransSummaryBean bean);

	public List<TransSummaryDtlBean> updateETA(TransSummaryResultBean bean) throws Exception;
	public TransSummaryBean getEmailData();
	public List<String> insertFICY(List<TransSummaryBean> list, TransSummaryBean bean);
	public List<Map<String, Object>> traceDischargeFiling(TransSummaryBean bean);
	
	public List<Map<String, Object>> traceLoadFiling(TransSummaryBean bean);
	
	public boolean updateActType(TransSummaryResultBean bean) throws Exception;

	public List<String> insertStackUsageNew(List<TransSummaryBean> list, TransSummaryBean sbean);
	
	public List<TransSummaryBean> getTransSummaryNew(TransSummaryBean bean);
	
	public String getMloEmailExist(String mlo);
	
	public String getBookingAgentEmailId(String column,String loadId);

	public boolean getuploadstackCostAlert(StringBuffer sendBody);

	public StringBuffer getuploadstackCostAlertHeader();
	
	public TransDischargeUploadAlertBean checkstackCost(List<String> stackUsageId,List<String> transDisID);

	public TransDischargeUploadAlertBean checkstackCostforOthers(List<String> stackUsageId,List<String> transDisID);
	
	
	public TransSummaryBean InsertPdf(List<TransSummaryBean> bean); 
	
	public List<TransSummaryBean> getMissingList(TransSummaryBean list) throws CustomException;
	
	public List<TransSummaryBean> getExcessList(TransSummaryBean list) throws CustomException;
	
	public TransSummaryBean checkPortRotation(TransSummaryBean bean);

	public List<TransSummaryBean> getAvailableList(TransSummaryBean bean) throws CustomException;
	
	public List<TransSummaryBean> getStackusageid()  throws Exception;
	
	TransSummaryResultBean exportCSVcheck(TransSummaryBean bean);
	
	public boolean update1(TransSummaryBean bean);

	String exportCSVNew(TransSummaryBean bean, BufferedWriter writer);

}
