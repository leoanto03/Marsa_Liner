package com.feedertech.finance.controlscreen.documentinfo;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DocumentInfoResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List locationList;

	private List<DocumentInfoBean> lDocumentBean;

	public List getLocationList() {
		return locationList;
	}

	public void setLocationList(List locationList) {
		this.locationList = locationList;
	}

	public List<DocumentInfoBean> getlDocumentBean() {
		return lDocumentBean;
	}

	public void setlDocumentBean(List<DocumentInfoBean> lDocumentBean) {
		this.lDocumentBean = lDocumentBean;
	}

}
