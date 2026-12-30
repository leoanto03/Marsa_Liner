package com.feedertech.finance.invoice.phcinvoice;

import java.util.List;

public interface PHCInvoiceDAO {

	List getPHCList();

	List getPolList(String voyage);

	List getCustomer(String mlo);

	List getMloList(PHCInvoiceBean objPHCInvoiceBean);

}
