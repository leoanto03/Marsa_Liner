package com.feedertech.salesmktg.swap;


import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SwapResultBean extends BasicResultBean{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<SwapBean> loanMasterList;

	private List<SwapBean> serviceList;
	
	private List<SwapBean> customerList;
	
	private SwapBean swaprobHeader;
	
	
	
	private String saveFlag;

private List<SwapBean> swaprobDtl;




	

	

	

	

	



	

	public SwapBean getSwaprobHeader() {
	return swaprobHeader;
}

public void setSwaprobHeader(SwapBean swaprobHeader) {
	this.swaprobHeader = swaprobHeader;
}

	public List<SwapBean> getSwaprobDtl() {
	return swaprobDtl;
}

public void setSwaprobDtl(List<SwapBean> swaprobDtl) {
	this.swaprobDtl = swaprobDtl;
}

	

	

	public List<SwapBean> getLoanMasterList() {
		return loanMasterList;
	}

	public void setLoanMasterList(List<SwapBean> loanMasterList) {
		this.loanMasterList = loanMasterList;
	}

}

