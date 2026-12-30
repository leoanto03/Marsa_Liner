package com.feedertech.salesmktg.swap;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SwapServiceImpl implements SwapService{

	@Autowired 
	SwapDAO loanMasterDAO;
	
	@Override
	public SwapResultBean saveLoanMaster(SwapResultBean loanMasterResultBean) {
		// TODO Auto-generated method stub
		return loanMasterDAO.saveLoanMaster(loanMasterResultBean);
	}

	@Override
	public List<SwapBean> getLoanMasterList() {
		// TODO Auto-generated method stub
		return loanMasterDAO.getLoanMasterList();
	}

	@Override
	public List<SwapBean> getServicelist() {
		return loanMasterDAO.getServicelist();
	}
	
	@Override
	public List<SwapBean> getCustomerList() {
		return loanMasterDAO.getCustomerList(); 
	}
	
	

}
