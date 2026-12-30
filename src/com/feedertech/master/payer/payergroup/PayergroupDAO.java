package com.feedertech.master.payer.payergroup;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PayergroupDAO {

	public boolean addCustomerGroup(PayergroupResultBean objcustomergroupResultBean, String userId) throws CustomException;

	public List<PayergroupBean> getCustomerDetailsList() throws CustomException;

	public List<PayergroupBean> getCustomerList() throws CustomException;

	public boolean deleteCustomerGroup(String customergroupcode) throws CustomException;

	public PayergroupResultBean editCustomerGroup(String customergroupcode) throws CustomException;

	public boolean updateCustomerGroup(PayergroupResultBean objcustomergroupBean, String userId) throws CustomException;

}
