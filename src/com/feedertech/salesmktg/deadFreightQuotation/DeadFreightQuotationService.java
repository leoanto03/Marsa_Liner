package com.feedertech.salesmktg.deadFreightQuotation;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;

public interface DeadFreightQuotationService {

	public List<DeadFreightQuotationBean> getPayer();

	public List<CommonUtilityBean> getMLO(String mlo);

	public List<DeadFreightQuotationBean> getCurrency();

	public List<CommonUtilityBean> getVoyage(String voyage);

	public List<DeadFreightQuotationBean> getPort();

	public List<DeadFreightQuotationBean> getQuotationList(int limit, int offset) throws Exception;

	public List getServicePort(String service);

	public List<DeadFreightQuotationBean> searchQuoation(DeadFreightQuotationBean transQuotBean);

	public List<DeadFreightQuotationBean> pendingExcess(DeadFreightQuotationBean transQuotBean);

	public List<DeadFreightQuotationBean> excessBuild(DeadFreightQuotationBean transQuotBean);
	
	public List<DeadFreightQuotationBean> inActive(DeadFreightQuotationBean quotationBean);
	
	
	public boolean excelExport(DeadFreightQuotationResultBean quotationResultBean, String filepath,
			String fileName);


	public List<DeadFreightQuotationBean> getQuotation(String quotation);

	public List getSurcharge();

	public List getContainer();

	public DeadFreightQuotationResultBean saveQuotationHeader(DeadFreightQuotationBean lTransQuotBean) throws Exception;

	public DeadFreightQuotationResultBean updateQuotationHeader(boolean isUpdate, DeadFreightQuotationBean lTransQuotBean) throws Exception;

	public List<DeadFreightQuotationBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation);

	public List<DeadFreightQuotationBean> getMloMaster();

	public List getDropDownValue();

	public List<DeadFreightQuotationBean> slotOPerator();

	public List<DeadFreightQuotationBean> customerList();

	public List<DeadFreightQuotationBean> customersupplierList(String type);

	public void insertFiles(String truckId, String filename, String path);

	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths);

	public boolean uploaddelete(String vehicle) throws Exception;

	public List<SelectivityBean> getpolhdr() throws Exception;

	public List<SelectivityBean> getpodhdr() throws Exception;

	public DeadFreightQuotationResultBean getCustomerList();

	public DeadFreightQuotationResultBean getPayerList(String accthead);

	public DeadFreightQuotationBean getSailDateWithPol(String pol, String voyage) throws Exception;

	public DeadFreightQuotationResultBean popupcontrolctrl(DeadFreightQuotationBean quotationBean) throws Exception;

	public DeadFreightQuotationResultBean excelExportList(DeadFreightQuotationBean quotationBean, String exportFilesPath, String filename);

	public List getServicePortwithSeq(String voyage);

	public List<SelectivityBean> getVesselBasedOnSector(String sector);

	public String getSectorBasedOnVoyage(String voyage);

	public DeadFreightQuotationResultBean getDFVoyageList();


}
