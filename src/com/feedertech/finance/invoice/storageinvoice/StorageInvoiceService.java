package com.feedertech.finance.invoice.storageinvoice;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;

public interface StorageInvoiceService {
	public StorageInvoiceResultBean uploadlistfile(MultipartFile file,String pic,String mloshtname, String activityType);
	
	List<StorageInvoiceBean> getCountryList() throws Exception;
	public boolean delete(String subAcctHeadMstrCode) throws Exception;
	
	//public String writeExcel(List<StorageInvoiceBean> membersList, String path, MultipartFile file) throws Exception;
	public void insertFiles(String referenceNo, String  filename,String  path);

	public List<StorageInvoiceBean> getReferenceNoList();
	
	public List<StorageInvoiceBean> getActivityTypeList();
	
	public StorageInvoiceBean checkFile(String refernceNo, String fileName);
	
	public void excelExport(StorageInvoiceBean storageInvoiceRequestBean, String filepath, String fileNme);
	
	public void exportExcelOutboundCarrier(StorageInvoiceBean storageInvoiceRequestBean, String filepath, String fileNme);
	
	public StorageInvoiceBean uploadPdfFile(MultipartFile file, String invoice, String rotation, String linecode);


	StorageInvoiceBean storagediscr();
	
	public List<CommonUtilityBean> getrotation();
	
	StorageInvoiceBean sepDiscReport(StorageInvoiceBean storageInvoiceBean);

}
