package com.feedertech.salesmktg.customerEmails;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterBean;
import com.feedertech.common.model.SelectivityBean;

public interface CustomerEmailDAO {

	public List<CustomerMasterBean> getCustomerList(int limit, int offset) throws Exception;  
	
	public List<CustomerMasterBean> getCustomerListNew(int limit, int offset) throws Exception;

	public List<SelectivityBean> getCustomerShortNames() throws Exception;

	public CustomMasterBean editCustomer(String customerCode) throws Exception;

	public CustomerEmailResultBean updateCustomer(CustomMasterBean customerMasterBean);

	List<Map<String, Object>> generateExcelExport();

	public List<Map<String, Object>> generateExcelExportNew();

}
