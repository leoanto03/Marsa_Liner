package com.feedertech.salesmktg.swap;



import java.util.List;



public interface SwapService {

	SwapResultBean saveLoanMaster(SwapResultBean loanMasterResultBean);

	List<SwapBean> getLoanMasterList();

	public List<SwapBean> getServicelist();
	
	public List<SwapBean> getCustomerList();

}
