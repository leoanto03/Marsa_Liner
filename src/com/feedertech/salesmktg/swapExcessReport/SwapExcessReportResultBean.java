package com.feedertech.salesmktg.swapExcessReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SwapExcessReportResultBean extends BasicResultBean {
	
	private String fileName;
	private String filePath;
	private List<SwapExcessReportBean> beanList;
	private List<SwapExcessReportBean> excessList;
	private String exNo;
	private SwapExcessReportBean swapExcRepBean;
	private double exchangeRate;
	private String jvno;
	private String invNo;
	
	
	public String getInvNo() {
		return invNo;
	}
	public void setInvNo(String invNo) {
		this.invNo = invNo;
	}
	public String getJvno() {
		return jvno;
	}
	public void setJvno(String jvno) {
		this.jvno = jvno;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public SwapExcessReportBean getSwapExcRepBean() {
		return swapExcRepBean;
	}
	public void setSwapExcRepBean(SwapExcessReportBean swapExcRepBean) {
		this.swapExcRepBean = swapExcRepBean;
	}
	public String getExNo() {
		return exNo;
	}
	public void setExNo(String exNo) {
		this.exNo = exNo;
	}
	public List<SwapExcessReportBean> getExcessList() {
		return excessList;
	}
	public void setExcessList(List<SwapExcessReportBean> excessList) {
		this.excessList = excessList;
	}
	public List<SwapExcessReportBean> getBeanList() {
		return beanList;
	}
	public void setBeanList(List<SwapExcessReportBean> beanList) {
		this.beanList = beanList;
	}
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
