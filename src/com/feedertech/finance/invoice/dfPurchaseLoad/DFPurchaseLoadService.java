package com.feedertech.finance.invoice.dfPurchaseLoad;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;


public interface DFPurchaseLoadService {
	
	
	public List<DFPurchaseLoadBean> gettfListBean(String formCode, String userId) throws CustomException;
	
	public DFPurchaseLoadResultBean addtf(DFPurchaseLoadBean objLpoBean) throws CustomException;

	List<SelectivityBean> getinvoiceNoList();

	public List<CommonUtilityBean> getPortByVoyage(String voyage);

	public List<CommonUtilityBean> getvoyageList(String vessel);

	public DFPurchaseLoadResultBean getViewLoadingSummary(DFPurchaseLoadBean bean);

	public void generateExcelReport(DFPurchaseLoadBean objRequestBean, String exportFilesPath, String number);

	public DFPurchaseLoadResultBean generateInvoice(DFPurchaseLoadBean bean);

	public DFPurchaseLoadResultBean viewLoading(DFPurchaseLoadBean bean);

	public DFPurchaseLoadResultBean dfJvprInsert(DFPurchaseLoadBean objJournalVoucherData, String userId);

	public String excessPurchaseExport(DFPurchaseLoadBean objBean, String exportFilesPath, String number);



}
