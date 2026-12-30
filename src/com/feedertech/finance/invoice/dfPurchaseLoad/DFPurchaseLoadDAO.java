package com.feedertech.finance.invoice.dfPurchaseLoad;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.deadFreightProvision.DeadFreightProvisionResultBean;

public interface DFPurchaseLoadDAO {

	public List<DFPurchaseLoadBean> gettfListBean(String formCode, String userId) throws CustomException;

	public DFPurchaseLoadResultBean addtf(DFPurchaseLoadBean objLpoListBean) throws CustomException;

	List<SelectivityBean> getinvoiceNoList();

	public List<CommonUtilityBean> getPortByVoyage(String voyage);

	public List<CommonUtilityBean> getvoyageList(String vessel);

	public DFPurchaseLoadResultBean getViewLoadingSummaryDetails(DFPurchaseLoadBean bean);

	public String getPayerName(String quotation_no, char refId);

	public DFPurchaseLoadResultBean viewLoading(DFPurchaseLoadBean bean);

	public DFPurchaseLoadResultBean dfJvprInsert(DFPurchaseLoadBean objJournalVoucherData, String userId);

	public List<Map<String, Object>> excessExport(DFPurchaseLoadBean objBean);

	public DeadFreightProvisionResultBean getexcessDFInsertCount(String customer, String voyage, String quotNo);

	public void updtaeForDFInv(double billExcess, double totamt, double surcharge, double totBillExcess, String excQuot, String customer, String voyage, String quotNo);

	public void insertForDFInv(String customer, String voyage, String quotNo, double billExcess, double totamt, double surcharge, double totBillExcess, String excQuot);

	public String getPolList(DFPurchaseLoadBean objBean, String string, String string2, String string3);

	public void deleteFiles(String voyageid, String string);

	public void insertFiles(String voyageid, String string, String pathGI);

}
