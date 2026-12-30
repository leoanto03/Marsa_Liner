package com.feedertech.salesmktg.dfMlo;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DfMloResultBean extends BasicResultBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<DfMloDtlBean> dfMloDtlBean;
	private List<DfMloBean> lDfMloBean;
	private boolean success;
	
	/**
	 * @return the dfMloDtlBean
	 */
	public List<DfMloDtlBean> getDfMloDtlBean() {
		return dfMloDtlBean;
	}
	@Override
	public boolean isSuccess() {
		return success;
	}
	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}
	/**
	 * @param dfMloDtlBean the dfMloDtlBean to set
	 */
	public void setDfMloDtlBean(List<DfMloDtlBean> dfMloDtlBean) {
		this.dfMloDtlBean = dfMloDtlBean;
	}
	public List<DfMloBean> getlDfMloBean() {
		return lDfMloBean;
	}
	public  void setlDfMloBean(List<DfMloBean> lDfMloBean) {
		this.lDfMloBean = lDfMloBean;
	}
	
	

}
