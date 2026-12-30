package com.feedertech.finance.invoice.DirectBillingmiscinvoicerequest;

import java.util.List;

public interface DirectMiscInvoiceDAO {

	
	List<DirectMiscInvoiceBean> getCountryList() throws Exception;

	
	public String getContainer(String container, String disrotation);

	
	public boolean updateList(List<DirectMiscInvoiceBean> bean,String mloshtname, String activityType);

	
	public List<DirectMiscInvoiceBean> getActivityTypeList();

	
	public List<DirectMiscInvoiceBean> getReferenceNoList();

	public void insertFiles(String referenceNo, String  filename,String  path);

	public DirectMiscInvoiceBean checkFile(String refernceNo, String fileName);

}
