package com.feedertech.finance.invoice.jakarataTHC;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class JakarataTHCResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<JakarataTHCBean> loadlist;

	public List<JakarataTHCBean> getLoadlist() {
		return loadlist;
	}

	public void setLoadlist(List<JakarataTHCBean> loadlist) {
		this.loadlist = loadlist;
	}
	
	
	
	

}
