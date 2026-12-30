package com.feedertech.operations.StackcaReport;
import java.util.List;
public class StackcaReportResultBean {

	
	

	public Boolean Success;
	public String message;
	private List voyageList;
	
	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}
	
	private List<StackcaReportBean> lQuotationBean;
	
	private List<StackcaReportBean> searchList;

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

	public List<StackcaReportBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<StackcaReportBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List<StackcaReportBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<StackcaReportBean> searchList) {
		this.searchList = searchList;
	}

	
	
}
