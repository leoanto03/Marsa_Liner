package com.feedertech.master.salesUpdateEntry;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;



public interface SalesUpdateEntryService {

	public SalesUpdateEntryBean getTerrcode(String custCode);
	
	SalesUpdateEntryResultBean insertSalesSupport(SalesUpdateEntryBean bean);
	
	public SalesUpdateEntryResultBean edit(Integer salesSupportId) throws Exception;

	public SalesUpdateEntryBean update(SalesUpdateEntryBean bean) throws Exception;

    public SalesUpdateEntryBean view(Integer taCode) throws Exception;
    
	public List<SalesUpdateEntryBean> saleslist(SalesUpdateEntryBean bean);
	
	public SalesUpdateEntryBean deleteSales(Integer salesSupportId);

	public boolean excelExport(String exportFilesPath, SalesUpdateEntryBean bean) throws Exception;

	public List<SalesUpdateEntryBean> getCustomerSales();

	public List<SelectivityBean> getEmployeeDropDown();


}
