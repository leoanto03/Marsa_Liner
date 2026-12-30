package com.feedertech.salesmktg.dfrobquote;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DFRobQuoteSeriviceImpl implements DFRobQuoteService{

	@Autowired 
	DFRobQuoteDAO loanMasterDAO;
	
	@Override
	public DFRobQuoteResultBean saveLoanMaster(DFRobQuoteResultBean loanMasterResultBean) {
		// TODO Auto-generated method stub
		return loanMasterDAO.saveLoanMaster(loanMasterResultBean);
	}

	@Override
	public List<DFRobQuoteBean> getLoanMasterList() {
		// TODO Auto-generated method stub
		return loanMasterDAO.getLoanMasterList();
	}

	@Override
	public List<DFRobQuoteBean> getServicelist() {
		return loanMasterDAO.getServicelist();
	}
	
	@Override
	public List<DFRobQuoteBean> getCustomerList() {
		return loanMasterDAO.getCustomerList(); 
	}
	
	

}
