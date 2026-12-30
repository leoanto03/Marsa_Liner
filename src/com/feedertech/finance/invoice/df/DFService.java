package com.feedertech.finance.invoice.df;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;


public interface DFService {
	
	
	public List<DFBean> gettfListBean(String formCode, String userId) throws CustomException;
	
	public DFResultBean addtf(DFBean objLpoBean) throws CustomException;

	List<SelectivityBean> getinvoiceNoList();

	public List<CommonUtilityBean> getPortByVoyage(String voyage);

	public List<CommonUtilityBean> getvoyageList(String vessel);

	public DFResultBean getViewLoadingSummary(DFBean bean);

	public void generateExcelReport(DFBean objRequestBean, String exportFilesPath, String number);

	public DFResultBean generateInvoice(DFBean bean);

	public DFResultBean viewLoading(DFBean bean);

	public DFResultBean dfJvInsert(DFBean objJournalVoucherData, String userId);

	public DFResultBean viewApprovedLoading();

	public DFResultBean viewBOX(DFBean bean);



}
