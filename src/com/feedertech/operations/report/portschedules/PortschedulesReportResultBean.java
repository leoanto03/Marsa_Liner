package com.feedertech.operations.report.portschedules;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;



public class PortschedulesReportResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private List<PortschedulesReportBean> listBean;
	private String fileName;
	private String filePath;
	
	

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<PortschedulesReportBean> getListBean() {
		return listBean;
	}
	
	public void setListBean(List<PortschedulesReportBean> listBean) {
		this.listBean = listBean;
	}
	
	
	public String getFileName() {
		return fileName;
	}
	
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
}
