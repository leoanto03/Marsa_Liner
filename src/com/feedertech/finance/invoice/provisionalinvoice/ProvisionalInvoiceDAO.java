package com.feedertech.finance.invoice.provisionalinvoice;

import java.util.List;

public interface ProvisionalInvoiceDAO {

	List<ProvisionalInvoiceBean> getProvisionalInvoiceList(int limit, int offset, String formCode, String userId);

	List<ProvisionalInvoiceBean> getMloMaster(String sCustomerCode, String sPol);

	List<ProvisionalInvoiceBean> getCompanyList();

	String getCompanyCurrency(String sCompanyCode);

	List<ProvisionalInvoiceBean> getCustomerList();

	List<ProvisionalInvoiceBean> getVesselList();

	List<ProvisionalInvoiceBean> getVoyageList(String vesselCode);

	List<ProvisionalInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer);

	List<ProvisionalInvoiceBean> getportList(String sVoyageCode);

	List<ProvisionalInvoiceBean> getAccountHeadList();

	boolean saveProvisionalInvoice(ProvisionalInvoiceBean objProvisionalInvoiceBean);

	ProvisionalInvoiceBean edit(String provisionalInvoiceNo);

	boolean deletePRIData(String generalInvoiceNo);

	ProvisionalInvoiceBean fetchDetailList(String sBlno);

	boolean updateProvisionalInvoice(ProvisionalInvoiceBean objProvisionalInvoiceBean);

	PrintProvisionalInvoiceBean getProvisionalInvoiceForView(String invoiceNo);

}
