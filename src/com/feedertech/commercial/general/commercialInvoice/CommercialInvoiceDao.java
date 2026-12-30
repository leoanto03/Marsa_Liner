package com.feedertech.commercial.general.commercialInvoice;

import java.util.List;

public interface CommercialInvoiceDao {

	public List<CommercialInvoiceBean> getList(String finYear);

	boolean updateCommercialInvData(CommercialInvoiceBean commercialInvoiceBean);

	boolean insertCommercialInvData(CommercialInvoiceBean commercialInvoiceBean);
	
	public boolean deleteCommercialInvData(String commercialNo);
}
