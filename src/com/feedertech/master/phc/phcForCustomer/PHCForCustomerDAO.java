package com.feedertech.master.phc.phcForCustomer;

import java.util.List;

public interface PHCForCustomerDAO {
	
	public PHCForCustomerResultBean getCustomerList();

	public PHCForCustomerResultBean getPayerForCustomer(String customerCode);
	
	public PHCForCustomerResultBean getPayerList();
	
	public boolean savePHCForCustomer(PHCForCustomer PHCForCustomer);
	
	public List<PHCForCustomer> getPHCForCustomerList();
		
	public boolean deletePHCForCustomer(PHCForCustomer objPHCForCustomer);
	
}