package com.feedertech.operations.reports.productivityAnalysis;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ProductivityAnalysisResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String fileName;
	private String filePath;

	private List<ProductivityAnalysisBean> lYearList;
	private List<ProductivityAnalysisBean> lWeekList;

	public List<ProductivityAnalysisBean> getlYearList() {
		return lYearList;
	}

	public void setlYearList(List<ProductivityAnalysisBean> lYearList) {
		this.lYearList = lYearList;
	}

	public List<ProductivityAnalysisBean> getlWeekList() {
		return lWeekList;
	}

	public void setlWeekList(List<ProductivityAnalysisBean> lWeekList) {
		this.lWeekList = lWeekList;
	}

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName
	 *            the fileName to set
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return the filePath
	 */
	public String getFilePath() {
		return filePath;
	}

	/**
	 * @param filePath
	 *            the filePath to set
	 */
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

}
