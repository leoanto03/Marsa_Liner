package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface DirectMiscInvoiceService {
	
	public DirectMiscInvoiceResultBean uploadlistfile(MultipartFile file,String mloshtname, String activityType);

	List<DirectMiscInvoiceBean> getCountryList() throws Exception;

	public List<DirectMiscInvoiceBean> getActivityTypeList();
	
	public List<DirectMiscInvoiceBean> getReferenceNoList();

	public void insertFiles(String referenceNo, String  filename,String  path);

	public DirectMiscInvoiceBean checkFile(String refernceNo, String fileName);

}
