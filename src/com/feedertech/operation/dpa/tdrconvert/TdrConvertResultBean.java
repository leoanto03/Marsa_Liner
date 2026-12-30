package com.feedertech.operation.dpa.tdrconvert;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TdrConvertResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<TdrConvertBean> lTdrConvertBean;
	private TdrConvertBean objTdrConvertBean;

	private List<TdrConvertResultBean> lTdrConvertResultBean;
	private List ldata;

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public List<TdrConvertBean> getlTdrConvertBean() {
		return lTdrConvertBean;
	}

	public void setlTdrConvertBean(List<TdrConvertBean> lTdrConvertBean) {
		this.lTdrConvertBean = lTdrConvertBean;
	}

	public TdrConvertBean getObjTdrConvertBean() {
		return objTdrConvertBean;
	}

	public void setObjTdrConvertBean(TdrConvertBean objTdrConvertBean) {
		this.objTdrConvertBean = objTdrConvertBean;
	}

	public List<TdrConvertResultBean> getlTdrConvertResultBean() {
		return lTdrConvertResultBean;
	}

	public void setlTdrConvertResultBean(List<TdrConvertResultBean> lTdrConvertResultBean) {
		this.lTdrConvertResultBean = lTdrConvertResultBean;
	}

}
