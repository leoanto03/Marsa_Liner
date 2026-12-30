package com.feedertech.common.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.dao.CustomerDAO;
import com.feedertech.common.model.CustomerBean;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	CustomerDAO customerDAO;

	@Override
	public List<CustomerBean> getcustomer(int limit, int offset) throws Exception {
		return customerDAO.getcustomer(limit, offset);
	}

	@Override
	public List<CustomerBean> getPortPerformance(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return customerDAO.getPortPerformance(limit, offset);
	}

	@Override
	public List<CustomerBean> getLoadingDetails(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return customerDAO.getLoadingDetails(limit, offset);
	}

	@Override
	public List<CustomerBean> getPaymentDetails(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return customerDAO.getPaymentDetails(limit, offset);
	}

}
