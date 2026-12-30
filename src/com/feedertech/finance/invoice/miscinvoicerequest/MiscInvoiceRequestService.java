package com.feedertech.finance.invoice.miscinvoicerequest;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface MiscInvoiceRequestService {
	public MiscInvoiceRequestResultBean uploadlistfile(MultipartFile file,String pic,String mloshtname, String activityType);
	
	List<MiscInvoiceRequestBean> getCountryList() throws Exception;
	public boolean delete(String subAcctHeadMstrCode) throws Exception;
	
	//public String writeExcel(List<MiscInvoiceRequestBean> membersList, String path, MultipartFile file) throws Exception;
	public void insertFiles(String referenceNo, String  filename,String  path);

	public List<MiscInvoiceRequestBean> getReferenceNoList();
	
	public List<MiscInvoiceRequestBean> getActivityTypeList();
	
	public MiscInvoiceRequestBean checkFile(String refernceNo, String fileName);
	
	public void excelExport(MiscInvoiceRequestBean miscInvoiceRequestBean, String filepath, String fileNme);
	
	public void exportExcelOutboundCarrier(MiscInvoiceRequestBean miscInvoiceRequestBean, String filepath, String fileNme);




}
