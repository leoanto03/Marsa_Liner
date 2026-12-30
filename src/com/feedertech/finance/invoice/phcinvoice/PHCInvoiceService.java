package com.feedertech.finance.invoice.phcinvoice;

import java.util.List;

public interface PHCInvoiceService {

	List getPHCList();

	List getPolList(String voyage);

	List getCustomer(String mloCpde);

	List getMloList(PHCInvoiceBean objPHCInvoiceBean);

}
