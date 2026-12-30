package com.feedertech.salesmktg.transquot;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface TransQuotService {

	public List<TransQuotBean> gettransQuotList(int limit, int offset, String gettransQuotList) throws Exception;

	public List getQuotation();

	public List getPort();
	
	public List getPod();
	
	public List<CommonUtilityBean> getPortISoCodeList();
	
	public List getServicePort(String service);

	public List<TransQuotBean> searchTransQuot(TransQuotBean transQuotBean);

	public List getSurcharge();

	public List getContainer();

	public List getMloMaster();

	public List getColumnType();

	public List<TransQuotBean> saveQuotationHeader(TransQuotBean lTransQuotBean);

	public List<TransQuotBean> updateQuotationHeader(TransQuotBean lTransQuotBean);

	public List<TransQuotBean> getQuotationSummary(String quotation);

	public List<TransQuotBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation,String qppid);

	public List<TransQuotBean> getVessel();

	public List<TransQuotBean> getVoyage();

	public List getDropDownValue();

	public List<TransQuotBean> getVesselVoyage(String vessel);

	public List getPotPort();

	public TransQuotResultBean popupcontrolctrl(TransQuotBean quotationBean) throws Exception;
	
	
}
