package com.feedertech.operations.proformacostandactualvoyagecostcomparison;

import java.util.List;

public class ProformaReportResultBean {

	public Boolean Success;
	private List<ProformaBean> searchList;

	public Boolean getSuccess() {
		return Success;

	}

	public void setSuccess(Boolean success) {
		Success = success;
	}

	public List<ProformaBean> getSearchList() {

		return searchList;
	}

	public void setSearchList(List<ProformaBean> searchList) {
		this.searchList = searchList;
	}
}
