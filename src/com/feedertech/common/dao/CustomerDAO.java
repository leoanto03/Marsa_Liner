package com.feedertech.common.dao;

import java.util.List;

import com.feedertech.common.model.CustomerBean;
import com.feedertech.common.util.CustomException;

public interface CustomerDAO {

	public List<CustomerBean> getcustomer(int limit, int offset) throws CustomException;

	public List<CustomerBean> getPortPerformance(int limit, int offset) throws CustomException;

	public List<CustomerBean> getLoadingDetails(int limit, int offset) throws CustomException;

	public List<CustomerBean> getPaymentDetails(int limit, int offset) throws CustomException;

}
