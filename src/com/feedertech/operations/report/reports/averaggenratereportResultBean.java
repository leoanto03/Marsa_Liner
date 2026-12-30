package com.feedertech.operations.report.reports;



import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class averaggenratereportResultBean extends BasicResultBean implements Serializable  {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<averaggenratereportBean> listBean;
	private String fileName;
	private String filePath;
	
	

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<averaggenratereportBean> getListBean() {
		return listBean;
	}
	
	public void setListBean(List<averaggenratereportBean> listBean) {
		this.listBean = listBean;
	}
	
	
	public String getFileName() {
		return fileName;
	}
	
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	

}


