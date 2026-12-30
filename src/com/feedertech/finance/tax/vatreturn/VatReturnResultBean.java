package com.feedertech.finance.tax.vatreturn;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VatReturnResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String filePath;

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	

	private List<VatReturnBean> vatReturnList;

	public List<VatReturnBean> getVatReturnList() {
		return vatReturnList;
	}

	public void setVatReturnList(List<VatReturnBean> vatReturnList) {
		this.vatReturnList = vatReturnList;
	}
	
	
}
