package com.feedertech.finance.invoice.eInvoice;

import java.util.List;

public interface EInvoiceService {

	public List getVendorlist();

	public List getPayerlist();

	public List getCountryCodeList();

	public EInvoiceBean sgetEditVendorList(String vendorCode);

	public EInvoiceResultBean updateVendor(EInvoiceBean iEInvoiceBean);

	public EInvoiceBean getEditPayerValues(String payer);

	public EInvoiceResultBean updatePayer(EInvoiceBean iEInvoiceBean);

	public EInvoiceResultBean getDocumentDetailsAPIService();

}
