package com.feedertech.salesmktg.dfDocumentReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.salesmktg.quotation.QuotationBean;

public class DFDocumentReportResultBean extends BasicResultBean implements Serializable {

	private List<DFDocumentReportBean> dfdocList;
	private List<DFDocumentReportBean> lDFDocumentReportBean;
	private boolean success;
	private String message;
	private String dfid;

	public List<DFDocumentReportBean> getDfdocList() {
		return dfdocList;
	}

	public void setDfdocList(List<DFDocumentReportBean> dfdocList) {
		this.dfdocList = dfdocList;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getDfid() {
		return dfid;
	}

	public void setDfid(String dfid) {
		this.dfid = dfid;
	}

	public List<DFDocumentReportBean> getlDFDocumentReportBean() {
		return lDFDocumentReportBean;
	}

	public void setlDFDocumentReportBean(List<DFDocumentReportBean> lDFDocumentReportBean) {
		this.lDFDocumentReportBean = lDFDocumentReportBean;
	}

}
