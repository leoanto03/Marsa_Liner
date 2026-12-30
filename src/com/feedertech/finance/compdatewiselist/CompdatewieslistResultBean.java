package com.feedertech.finance.compdatewiselist;

import java.io.Serializable;

import com.feedertech.common.util.BasicResultBean;

public class CompdatewieslistResultBean extends BasicResultBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String fileName;
	private String filePath;
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	
	

}
