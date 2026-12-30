package com.feedertech.operations.report;


import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class invoicesummaryreportResultBean extends BasicResultBean implements Serializable  {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<invoicesummaryreportBean> listBean;
	private String fileName;
	private String filePath;
	
	

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<invoicesummaryreportBean> getListBean() {
		return listBean;
	}
	
	public void setListBean(List<invoicesummaryreportBean> listBean) {
		this.listBean = listBean;
	}
	
	
	public String getFileName() {
		return fileName;
	}
	
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	

}

