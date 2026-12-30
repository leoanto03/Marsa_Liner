package com.feedertech.master.fileoverride;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FileOverrideResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	/** the webapps base path shown on the screen so the user can see where files are being pushed */
	private String basePath;

	/** one entry per uploaded file - success is true only when every file in the request succeeded */
	private List<FileOverrideResultItem> results = new ArrayList<FileOverrideResultItem>();

	private List<FileOverrideBean> fileOverrideLogList = new ArrayList<FileOverrideBean>();

	public String getBasePath() {
		return basePath;
	}

	public void setBasePath(String basePath) {
		this.basePath = basePath;
	}

	public List<FileOverrideResultItem> getResults() {
		return results;
	}

	public void setResults(List<FileOverrideResultItem> results) {
		this.results = results;
	}

	public List<FileOverrideBean> getFileOverrideLogList() {
		return fileOverrideLogList;
	}

	public void setFileOverrideLogList(List<FileOverrideBean> fileOverrideLogList) {
		this.fileOverrideLogList = fileOverrideLogList;
	}

}
