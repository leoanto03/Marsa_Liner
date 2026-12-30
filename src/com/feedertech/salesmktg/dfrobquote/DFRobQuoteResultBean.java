package com.feedertech.salesmktg.dfrobquote;




import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DFRobQuoteResultBean extends BasicResultBean{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<DFRobQuoteBean> loanMasterList;

	private List<DFRobQuoteBean> serviceList;
	
	private List<DFRobQuoteBean> customerList;
	
	private DFRobQuoteBean dfrobHeader;
	
	
	
	private String saveFlag;

private List<DFRobQuoteBean> dfrobDtl;




	

	public List<DFRobQuoteBean> getDfrobDtl() {
	return dfrobDtl;
}

public void setDfrobDtl(List<DFRobQuoteBean> dfrobDtl) {
	this.dfrobDtl = dfrobDtl;
}

	public List<DFRobQuoteBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<DFRobQuoteBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<DFRobQuoteBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<DFRobQuoteBean> customerList) {
		this.customerList = customerList;
	}

	

	



	

	public DFRobQuoteBean getDfrobHeader() {
		return dfrobHeader;
	}

	public void setDfrobHeader(DFRobQuoteBean dfrobHeader) {
		this.dfrobHeader = dfrobHeader;
	}

	public String getSaveFlag() {
		return saveFlag;
	}

	public void setSaveFlag(String saveFlag) {
		this.saveFlag = saveFlag;
	}

	public List<DFRobQuoteBean> getLoanMasterList() {
		return loanMasterList;
	}

	public void setLoanMasterList(List<DFRobQuoteBean> loanMasterList) {
		this.loanMasterList = loanMasterList;
	}

}

