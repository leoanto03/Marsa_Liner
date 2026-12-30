package com.feedertech.salesmktg.dfrobquote;


import java.util.List;



public interface DFRobQuoteDAO {
	
	DFRobQuoteResultBean saveLoanMaster(DFRobQuoteResultBean loanMasterResultBean);
	
	List<DFRobQuoteBean> getLoanMasterList();

	public List<DFRobQuoteBean> getServicelist();
	
	public List<DFRobQuoteBean> getCustomerList();

}