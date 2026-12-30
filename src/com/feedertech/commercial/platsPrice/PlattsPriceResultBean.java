package com.feedertech.commercial.platsPrice;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class PlattsPriceResultBean extends BasicResultBean {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private PlattsPriceBean plattsPriceBean;
	private List<PlattsPriceBean> lPlattsPrice;
	private List<SelectivityBean> lStatusBean;
	private List<SelectivityBean> lVesselBean;
	private List<SelectivityBean> lPlattsPriceBean ;
	private List<SelectivityBean> insFinYearBean;
	
	private String fileName;
	private String message;
	private boolean success;
	
	public PlattsPriceBean getPlattsPriceBean() {
		return plattsPriceBean;
	}
	public void setPlattsPriceBean(PlattsPriceBean plattsPriceBean) {
		this.plattsPriceBean = plattsPriceBean;
	}
	public List<PlattsPriceBean> getlPlattsPrice() {
		return lPlattsPrice;
	}
	public void setlPlattsPrice(List<PlattsPriceBean> lPlattsPrice) {
		this.lPlattsPrice = lPlattsPrice;
	}
	public List<SelectivityBean> getlStatusBean() {
		return lStatusBean;
	}
	public void setlStatusBean(List<SelectivityBean> lStatusBean) {
		this.lStatusBean = lStatusBean;
	}
	public List<SelectivityBean> getlVesselBean() {
		return lVesselBean;
	}
	public void setlVesselBean(List<SelectivityBean> lVesselBean) {
		this.lVesselBean = lVesselBean;
	}
	public List<SelectivityBean> getlPlattsPriceBean() {
		return lPlattsPriceBean;
	}
	public void setlPlattsPriceBean(List<SelectivityBean> lPlattsPriceBean) {
		this.lPlattsPriceBean = lPlattsPriceBean;
	}
	public List<SelectivityBean> getInsFinYearBean() {
		return insFinYearBean;
	}
	public void setInsFinYearBean(List<SelectivityBean> insFinYearBean) {
		this.insFinYearBean = insFinYearBean;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	@Override
	public String getMessage() {
		return message;
	}
	@Override
	public void setMessage(String message) {
		this.message = message;
	}
	@Override
	public boolean isSuccess() {
		return success;
	}
	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	 
}
