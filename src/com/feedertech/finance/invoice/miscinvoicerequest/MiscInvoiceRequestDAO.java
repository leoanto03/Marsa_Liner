package com.feedertech.finance.invoice.miscinvoicerequest;

import java.util.List;


public interface MiscInvoiceRequestDAO {
	
	public boolean updateList(List<MiscInvoiceRequestBean> bean,String pic,String mloshtname, String activityType);

	public String getContainer(String container, String disrotation);
	
	
	public String getDuplicateContainer(String container, String discrotation, String cust1);

	public boolean delete(String subAcctHeadMstrCode) throws Exception;

	List<MiscInvoiceRequestBean> getCountryList() throws Exception;
	public void insertFiles(String referenceNo, String  filename,String  path) ;
	
	public List<MiscInvoiceRequestBean> getReferenceNoList();
	
	public List<MiscInvoiceRequestBean> getActivityTypeList();

	
	
	public MiscInvoiceRequestBean checkFile(String referenceNo, String  filename);
	
	public List<MiscInvoiceRequestBean> generateExcelExport(String fromdate, String todate, String customer);
	
	public List<MiscInvoiceRequestBean> excelOutboundCarrier(String fromdate, String todate, String customer);



}
