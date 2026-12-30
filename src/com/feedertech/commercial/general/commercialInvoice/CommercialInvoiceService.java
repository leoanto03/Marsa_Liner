package com.feedertech.commercial.general.commercialInvoice;

import java.util.List;

public interface CommercialInvoiceService {

	public List<CommercialInvoiceBean> getList(String finYear);
	
	public boolean updateCommercialInvData(CommercialInvoiceBean commercialInvoiceBean);

	public boolean insertCommercialInvData(CommercialInvoiceBean commercialInvoiceBean);
	
	public void exportExcel(String finYear, String filePath,String fileName);

	public boolean deleteCommercialInvData(String commercialNo);

}
