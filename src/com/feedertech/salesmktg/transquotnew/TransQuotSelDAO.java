package com.feedertech.salesmktg.transquotnew;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TransQuotSelDAO {

	public List<TransQuotSelBean> getTransQuotList(int limit, int offset) throws CustomException;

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

	public String getCustomerEmail(String mlocode);
	
	public List<TransQuotSelBean> saveAsQuotSummary(String quotation);

	public List getPortIsoCode();
	 
	public String sinOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String validfrom,String validtill,String pot1,String pot2,String pot3,boolean isprmoc);
	
	public String sinOldPayerQuotation(String valid_from, String remarks, String shipment, String pol, String pod, String shipperId, String mlo, String quotationType,
			String quotationno, String vessel, String voyage, String validfrom, String validtill, String pot1, String pot2, String pot3, boolean isprmoc);

	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod);

	public TransQuotSelResultBean popupQuotationCheck(String transQuotSelBean) throws Exception;
}
