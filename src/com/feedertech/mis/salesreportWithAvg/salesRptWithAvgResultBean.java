package com.feedertech.mis.salesreportWithAvg;

import com.feedertech.common.util.BasicResultBean;

public class salesRptWithAvgResultBean extends BasicResultBean {
	
	private String filePath;
	private String fileName;
	
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	

}
