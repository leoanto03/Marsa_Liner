package com.feedertech.salesmktg.vesselCharter;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class VesselCharterResultBean extends BasicResultBean implements Serializable {

	private boolean isSuccess;

	public List<VesselCharterBean> lVesselCharterBean;

	private String errormessage;
	
	private List<Integer> sMonths;
	private List<Integer> sDays;
	private List<SelectivityBean> periodTypes;
	
	public List<VesselCharterBean> charterdetail;

	public List<VesselCharterBean> getCharterdetail() {
		return charterdetail;
	}

	public void setCharterdetail(List<VesselCharterBean> charterdetail) {
		this.charterdetail = charterdetail;
	}

	public List<Integer> getsMonths() {
		return sMonths;
	}

	public void setsMonths(List<Integer> sMonths) {
		this.sMonths = sMonths;
	}

	public List<Integer> getsDays() {
		return sDays;
	}

	public void setsDays(List<Integer> sDays) {
		this.sDays = sDays;
	}

	public List<SelectivityBean> getPeriodTypes() {
		return periodTypes;
	}

	public void setPeriodTypes(List<SelectivityBean> periodTypes) {
		this.periodTypes = periodTypes;
	}

	public List<VesselCharterBean> getlVesselCharterBean() {
		return lVesselCharterBean;
	}

	public void setlVesselCharterBean(List<VesselCharterBean> lVesselCharterBean) {
		this.lVesselCharterBean = lVesselCharterBean;
	}

	@Override
	public boolean isSuccess() {
		return isSuccess;
	}

	@Override
	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getErrormessage() {
		return errormessage;
	}

	public void setErrormessage(String errormessage) {
		this.errormessage = errormessage;
	}

}
