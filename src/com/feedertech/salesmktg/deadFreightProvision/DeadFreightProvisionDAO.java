package com.feedertech.salesmktg.deadFreightProvision;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.deadFreightQuotation.DeadFreightQuotationBean;

public interface DeadFreightProvisionDAO {

	public	List<DeadFreightProvisionBean> getQuotationList(int limit, int offset);

	public	DeadFreightProvisionResultBean saveQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception;

	public	DeadFreightProvisionResultBean updateQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception;

	public	List<DeadFreightProvisionBean> editQuotationSummary(String quotationNo)  throws Exception;

	public	List<DeadFreightProvisionBean> getQuotation(String quotation)throws Exception;

	public	List<DeadFreightProvisionBean> searchQuoation(DeadFreightProvisionBean quotationBean)throws Exception;

	public	void deleteQuotation(String quotation);

	public List<Map<String, Object>> excessExport(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excesspod(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessloadinglist(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessTueslist(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessAAtotalList(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessImcoList(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessTotalList(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessallocationlist(DeadFreightProvisionBean objBean);

	public List<Map<String, Object>> excessExportNew(DeadFreightProvisionReportBean objBean);

	public String getPolList(DeadFreightProvisionReportBean objBean, String string, String customer, String sector);

	public DeadFreightProvisionResultBean approveJvorDFquote(DeadFreightProvisionBean quotationBean);

	public DeadFreightProvisionResultBean getexcessDFInsertCount(String mlo, String voyage, String quotNo);

	public void updtaeForDFInv(double billExcess, double totamt, double surcharge, double totBillExcess, String exQuot, String cust, String voyage, String quotNo);

	public void insertForDFInv(String cust, String voyage, String quotNo, double billExcess, double totamt, double surcharge, double totBillExcess, String exQuot);

	public List getServicePortwithSeq(String voyage);

	public List<CommonUtilityBean> getPortList();

	public List getportByService(String service);

	public List<DeadFreightQuotationBean> inActive(DeadFreightProvisionBean quotationBean);

	public void deleteFiles(String voyage, String filename);

	public void insertFiles(String voyage, String filename, String pathGI);

	public List getCustomerList();

	public List getSector();

	public List getSupplierList();

	public List<DeadFreightProvisionBean> getGenVoyInfo(DeadFreightProvisionBean quotationBean);


	

	

}
