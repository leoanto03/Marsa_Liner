package com.feedertech.common.excel.importexport;

import java.io.Serializable;
import java.util.List;

public class ReportResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private Object result;
	private List<String> errorList = null;
	private boolean success;
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public Object getResult() {
		return result;
	}
	public void setResult(Object result) {
		this.result = result;
	}
	public List<String> getErrorList() {
		return errorList;
	}
	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}
}
