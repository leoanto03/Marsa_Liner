package com.feedertech.commercial.bunkerRate;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerRateResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private List<BunkerRateBean> lBunkerRate;
	
	 private BunkerRateBean bunkerRate;

	public BunkerRateBean getBunkerRate() {
		return bunkerRate;
	}

	public void setBunkerRate(BunkerRateBean bunkerRate) {
		this.bunkerRate = bunkerRate;
	}

	private BunkerRateBean objBunkerRate;

	private BunkerRateBean objBunkerBean;

	private List<BunkerRateBean> supplierName;

	private List<BunkerRateBean> bunkerRequest;

	private BunkerRateBean bargingFuelTypeBean;

	private List<BunkerRateResultBean> polList;

	private List<BunkerRateResultBean> surveyorList;

	private String id;

	private String text;
	
	private List<BunkerRateBean> searchList;

	public BunkerRateBean getBargingFuelTypeBean() {
		return bargingFuelTypeBean;
	}

	public void setBargingFuelTypeBean(BunkerRateBean bargingFuelTypeBean) {
		this.bargingFuelTypeBean = bargingFuelTypeBean;
	}

	public List<BunkerRateBean> getlBunkerRate() {
		return lBunkerRate;
	}

	public void setlBunkerRate(List<BunkerRateBean> lBunkerRate) {
		this.lBunkerRate = lBunkerRate;
	}

	public BunkerRateBean getObjBunkerBean() {
		return objBunkerBean;
	}

	public void setObjBunkerBean(BunkerRateBean objBunkerBean) {
		this.objBunkerBean = objBunkerBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<BunkerRateBean> getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(List<BunkerRateBean> supplierName) {
		this.supplierName = supplierName;
	}

	public List<BunkerRateBean> getBunkerRequest() {
		return bunkerRequest;
	}

	public void setBunkerRequest(List<BunkerRateBean> bunkerRequest) {
		this.bunkerRequest = bunkerRequest;
	}

	public List<BunkerRateResultBean> getPolList() {
		return polList;
	}

	public void setPolList(List<BunkerRateResultBean> polList) {
		this.polList = polList;
	}

	public List<BunkerRateResultBean> getSurveyorList() {
		return surveyorList;
	}

	public void setSurveyorList(List<BunkerRateResultBean> surveyorList) {
		this.surveyorList = surveyorList;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public BunkerRateBean getObjBunkerRate() {
		return objBunkerRate;
	}

	public void setObjBunkerRate(BunkerRateBean objBunkerRate) {
		this.objBunkerRate = objBunkerRate;
	}

	public List<BunkerRateBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<BunkerRateBean> searchList) {
		this.searchList = searchList;
	}

}
