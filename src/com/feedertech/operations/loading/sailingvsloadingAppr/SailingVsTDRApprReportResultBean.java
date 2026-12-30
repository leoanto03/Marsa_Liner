package com.feedertech.operations.loading.sailingvsloadingAppr;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SailingVsTDRApprReportResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private List<SailingVsTDRApprReportBean> listBean;
	
	private String fileName;

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<SailingVsTDRApprReportBean> getListBean() {
		return listBean;
	}

	public void setListBean(List<SailingVsTDRApprReportBean> listBean) {
		this.listBean = listBean;
	}
	
	


}
