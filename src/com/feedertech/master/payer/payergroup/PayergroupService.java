package com.feedertech.master.payer.payergroup;

import java.util.List;

public interface PayergroupService {

	public boolean addCustomerGroup(PayergroupResultBean objcustomergroupResultBean, String userId) throws Exception;

	public List<PayergroupBean> getCustomerDetailsList() throws Exception;

	public List<PayergroupBean> getCustomerList() throws Exception;

	boolean deleteCustomerGroup(String customergroupcode) throws Exception;

	public PayergroupResultBean editCustomerGroup(String customergroupcode) throws Exception;

	public boolean updateCustomerGroup(PayergroupResultBean objcustomergroupBean, String userId) throws Exception;

}
