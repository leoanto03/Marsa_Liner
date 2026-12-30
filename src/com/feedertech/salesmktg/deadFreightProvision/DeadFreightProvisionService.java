package com.feedertech.salesmktg.deadFreightProvision;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.salesmktg.deadFreightQuotation.DeadFreightQuotationBean;

public interface DeadFreightProvisionService {

	public	List<DeadFreightProvisionBean> getQuotationList(int limit, int offset);

	public DeadFreightProvisionResultBean saveQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception;

	public	DeadFreightProvisionResultBean updateQuotationHeader(DeadFreightProvisionBean quotationBean) throws Exception;

	public	List<DeadFreightProvisionBean> editQuotationSummary(String quotationNo) throws Exception;

	public	List<DeadFreightProvisionBean> getQuotation(String quotation)throws Exception;

	public	List<DeadFreightProvisionBean> searchQuoation(DeadFreightProvisionBean quotationBean)throws Exception;

	public	void deleteQuotation(String quotationNo);

	public void excessExport(DeadFreightProvisionBean objBean, String exportFilesPath, String number);

	public String excessNewExport(DeadFreightProvisionReportBean objBean, String exportFilesPath, String number);

	public DeadFreightProvisionResultBean approveJvorDFquote(DeadFreightProvisionBean quotationBean);

	public List getServicePortwithSeq(String voyage);

	public List<CommonUtilityBean> getPortList();

	public List getportByService(String service);

	public List<DeadFreightQuotationBean> inActive(DeadFreightProvisionBean quotationBean);

	public List getCustomerList();

	public List getSector();

	public List getSupplierList();

	public List<DeadFreightProvisionBean> getGenVoyInfo(DeadFreightProvisionBean quotationBean);

//	public DeadFreightProvisionResultBean excessExport(DeadFreightProvisionBean objBean, String exportFilesPath, String number);

	
	
	

	

	

	

}
