package com.feedertech.finance.invoice.storageinvoice;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;


public interface StorageInvoiceDAO {
	
	public boolean updateList(List<StorageInvoiceBean> bean,String pic,String mloshtname, String activityType);

	public String getContainer(String container, String disrotation);
	
	
	public String getDuplicateContainer(String container, String discrotation, String cust1);

	public boolean delete(String subAcctHeadMstrCode) throws Exception;

	List<StorageInvoiceBean> getCountryList() throws Exception;
	public void insertFiles(String referenceNo, String  filename,String  path) ;
	
	public List<StorageInvoiceBean> getReferenceNoList();
	
	public List<StorageInvoiceBean> getActivityTypeList();

	
	
	public StorageInvoiceBean checkFile(String referenceNo, String  filename);
	
	public List<StorageInvoiceBean> generateExcelExport(String fromdate, String todate, String customer);
	
	public List<StorageInvoiceBean> excelOutboundCarrier(String fromdate, String todate, String customer);

	public StorageInvoiceBean InsertPdf(List<StorageInvoiceBean> bean); 

	//STORAGEINVOICE start//
		//List<Map<String, Object>> getTgxTdlCntMoves();
		
		//List<Map<String, Object>> getStorageInvoiceCMOnlyDetail();

		List<Map<String, Object>> getStorageInvoiceOnlyList();
		List<Map<String, Object>> getStorageInvoicematchDetail();

		//List<Map<String, Object>> getTgxVslMisMatchList();

		//List<Map<String, Object>> getTgxCntrTypMisMatchList();

		//List<Map<String, Object>> getTgxWghtMisMatchList();
		
		List<Map<String, Object>> getTgxTdlCntMovesSummary();
		
		StorageInvoiceBean storagediscr();
		
		public List<CommonUtilityBean> getrotation();
		
		//STORAGEINVOICE end//
		
		StorageInvoiceBean sepDiscReport();
		
		List<Map<String, Object>> getStorageInvoiceOnlyListSepInv(String invoice,String line, String rotation);
		List<Map<String, Object>> getStorageInvoicematchDetailSepInv(String invoice,String line, String rotation);
		List<Map<String, Object>> getSITdlCntMovesSummarySepInv(String invoice,String line, String rotation);

}
