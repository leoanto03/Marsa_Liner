package com.feedertech.salesmktg.customerEmails;

import java.util.List;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterBean;
import com.feedertech.common.model.SelectivityBean;

public interface CustomerEmailService {

	public List<CustomerMasterBean> getCustomerList(int limit, int offset) throws Exception;  
	
	public List<CustomerMasterBean> getCustomerListNew(int limit, int offset) throws Exception;

	public List<SelectivityBean> getCustomerShortNames() throws Exception;

	public CustomMasterBean editCustomer(String customerCode) throws Exception;

	public CustomerEmailResultBean updateCustomer(CustomMasterBean customerMasterBean);

	public void excellexport( String filepath, String fileNme);

}
