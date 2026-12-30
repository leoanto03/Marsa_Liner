package com.feedertech.master.salesUpdateEntry;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;



public interface SalesUpdateEntryDAO {

	public SalesUpdateEntryBean getTerrcode(String custCode);
	
	SalesUpdateEntryResultBean insertSalesSupport(SalesUpdateEntryBean bean);

	public SalesUpdateEntryResultBean edit(Integer salesSupportId) throws Exception;

	public SalesUpdateEntryBean update(SalesUpdateEntryBean bean) throws Exception;

    public SalesUpdateEntryBean view(Integer salesSupportId) throws Exception;

	public List<SalesUpdateEntryBean> saleslist(SalesUpdateEntryBean bean);
	
	public SalesUpdateEntryBean deleteSales(Integer salesSupportId);

	public List<SalesUpdateEntryBean> getCustomerSales();
	
	public List<SelectivityBean> getEmployeeDropDown();

}
