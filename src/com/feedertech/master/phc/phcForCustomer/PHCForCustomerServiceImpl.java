package com.feedertech.master.phc.phcForCustomer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class PHCForCustomerServiceImpl implements PHCForCustomerService {

	@Autowired
	PHCForCustomerDAO PHCForCustomerDAO;
	
	@Override
	public PHCForCustomerResultBean getCustomerList() {
		return PHCForCustomerDAO.getCustomerList();
	}
	
	@Override
	public PHCForCustomerResultBean getPayerForCustomer(String customerCode) {
		return PHCForCustomerDAO.getPayerForCustomer(customerCode);
	}
	
	@Override
	public PHCForCustomerResultBean getPayerList() {
		return PHCForCustomerDAO.getPayerList();
	}
	
	@Override
	public boolean savePHCForCustomer(PHCForCustomer PHCForCustomer) {
		return PHCForCustomerDAO.savePHCForCustomer(PHCForCustomer);
	}
	
	@Override
	public List<PHCForCustomer> getPHCForCustomerList() {
		return PHCForCustomerDAO.getPHCForCustomerList();
	}
	
	@Override
	public boolean deletePHCForCustomer(PHCForCustomer objPHCForCustomer) {
		return PHCForCustomerDAO.deletePHCForCustomer(objPHCForCustomer);
	}
	
}