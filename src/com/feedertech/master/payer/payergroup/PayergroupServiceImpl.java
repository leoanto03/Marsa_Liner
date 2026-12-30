package com.feedertech.master.payer.payergroup;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PayergroupServiceImpl implements PayergroupService {

	@Autowired
	PayergroupDAO objcustomergroupDAO;

	@Override
	public boolean addCustomerGroup(PayergroupResultBean objcustomergroupResultBean, String userId) throws Exception {
		return objcustomergroupDAO.addCustomerGroup(objcustomergroupResultBean, userId);
	}

	@Override
	public List<PayergroupBean> getCustomerDetailsList() throws Exception {
		return objcustomergroupDAO.getCustomerDetailsList();
	}

	@Override
	public List<PayergroupBean> getCustomerList() throws Exception {
		return objcustomergroupDAO.getCustomerList();
	}

	@Override
	public boolean deleteCustomerGroup(String customergroupcode) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.deleteCustomerGroup(customergroupcode);
	}

	@Override
	public PayergroupResultBean editCustomerGroup(String customergroupcode) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.editCustomerGroup(customergroupcode);
	}

	@Override
	public boolean updateCustomerGroup(PayergroupResultBean objcustomergroupBean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.updateCustomerGroup(objcustomergroupBean, userId);
	}

}
