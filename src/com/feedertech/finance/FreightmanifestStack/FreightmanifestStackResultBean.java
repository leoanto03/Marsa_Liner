package com.feedertech.finance.FreightmanifestStack;

import java.util.List;

public class FreightmanifestStackResultBean {


	public Boolean Success;
	public String message;
	private List<FreightmanifestStackBean> searchList;
	public Boolean getSuccess() {
		return Success;
	}
	public void setSuccess(Boolean success) {
		Success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<FreightmanifestStackBean> getSearchList() {
		return searchList;
	}
	public void setSearchList(List<FreightmanifestStackBean> searchList) {
		this.searchList = searchList;
	}
	
	
	
	
	
	
}
