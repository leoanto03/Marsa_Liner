package com.feedertech.common.service;

import java.util.List;

import com.feedertech.common.model.CustomerBean;

public interface CustomerService {

	public List<CustomerBean> getcustomer(int limit, int offset) throws Exception;

	public List<CustomerBean> getPortPerformance(int limit, int offset) throws Exception;

	public List<CustomerBean> getLoadingDetails(int limit, int offset) throws Exception;

	public List<CustomerBean> getPaymentDetails(int limit, int offset) throws Exception;

}
