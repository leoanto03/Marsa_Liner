package com.feedertech.finance.invoice.df;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface DFDAO {

	public List<DFBean> gettfListBean(String formCode, String userId) throws CustomException;

	public DFResultBean addtf(DFBean objLpoListBean) throws CustomException;

	List<SelectivityBean> getinvoiceNoList();

	public List<CommonUtilityBean> getPortByVoyage(String voyage);

	public List<CommonUtilityBean> getvoyageList(String vessel);

	public DFResultBean getViewLoadingSummaryDetails(DFBean bean);

	public String getPayerName(String quotation_no, char refId);

	public DFResultBean viewLoading(DFBean bean);

	public DFResultBean dfJvInsert(DFBean objJournalVoucherData, String userId);

	public DFResultBean viewApprovedLoading();

	public DFResultBean viewBOX(DFBean bean);

}
