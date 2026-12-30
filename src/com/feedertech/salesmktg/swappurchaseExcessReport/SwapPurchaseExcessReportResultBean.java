package com.feedertech.salesmktg.swappurchaseExcessReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SwapPurchaseExcessReportResultBean extends BasicResultBean {

	private String fileName;
	private String filePath;
	private List<SwapPurchaseExcessReportBean> beanList;
	private List<SwapPurchaseExcessReportBean> excessList;
	private String exNo;
	private SwapPurchaseExcessReportBean swapExcRepBean;
	private double exchangeRate;
	private String jvno;
	private String invNo;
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
	public List<SwapPurchaseExcessReportBean> getBeanList() {
		return beanList;
	}
	public void setBeanList(List<SwapPurchaseExcessReportBean> beanList) {
		this.beanList = beanList;
	}
	public List<SwapPurchaseExcessReportBean> getExcessList() {
		return excessList;
	}
	public void setExcessList(List<SwapPurchaseExcessReportBean> excessList) {
		this.excessList = excessList;
	}
	public String getExNo() {
		return exNo;
	}
	public void setExNo(String exNo) {
		this.exNo = exNo;
	}
	public SwapPurchaseExcessReportBean getSwapExcRepBean() {
		return swapExcRepBean;
	}
	public void setSwapExcRepBean(SwapPurchaseExcessReportBean swapExcRepBean) {
		this.swapExcRepBean = swapExcRepBean;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getJvno() {
		return jvno;
	}
	public void setJvno(String jvno) {
		this.jvno = jvno;
	}
	public String getInvNo() {
		return invNo;
	}
	public void setInvNo(String invNo) {
		this.invNo = invNo;
	}
	
	

}
