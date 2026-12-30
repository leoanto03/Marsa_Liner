package com.feedertech.salesmktg.transquotnew;

import java.util.List;

public interface TransQuotSelService {

	public boolean sendMail(String quotationNo);

	public List<TransQuotSelBean> gettransQuotList(int limit, int offset, String gettransQuotList) throws Exception;

	public List getQuotation(String quotation);

	public List getPort();

	public List getServicePort(String service);

	public List<TransQuotSelBean> searchTransQuot(TransQuotSelBean transQuotBean);

	public List getSurcharge();

	public List getContainer();

	public List getMloMaster();

	public List getColumnType();

	public List<TransQuotSelBean> saveQuotationHeader(TransQuotSelBean lTransQuotBean,int saveType) throws Exception;

	public List<TransQuotSelBean> updateQuotationHeader(TransQuotSelBean lTransQuotBean,int saveType) throws Exception;

	public List<TransQuotSelBean> getQuotationSummary(String quotation);

	public List<TransQuotSelBean> editQuotationSummary(String quotation);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteQuotation(String quotation,String qppid);

	public List<TransQuotSelBean> getVessel();

	public List<TransQuotSelBean> getVoyage();

	public List getDropDownValue();

	public List<TransQuotSelBean> getVesselVoyage(String vessel);

	public List getPotPort();

	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean);
	public List<TransQuotSelBean> saveAsQuotSummary(String quotation);

	public List getPortIsoCode();
	
	public TransQuotSelResultBean checkDuplicatQuot(TransQuotSelBean lTransQuotBean,int flag);
	public TransQuotSelResultBean checkDiffPayer(TransQuotSelBean lTransQuotBean,int flag);

	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod);

	public TransQuotSelResultBean popupQuotationCheck(String transQuotSelBean) throws Exception;
}

