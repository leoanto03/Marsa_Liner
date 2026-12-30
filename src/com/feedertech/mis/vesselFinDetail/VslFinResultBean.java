package com.feedertech.mis.vesselFinDetail;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VslFinResultBean extends BasicResultBean implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private VslFinBean hdrBean;
	private List<VslFinBean> hdrList;
	private List<VslFinDtlBean> qtrlyDtl;
	private List<VslFinDtlBean> annualDtl;
	private List<VslFinDtlBean> prjctDtl;
	public VslFinBean getHdrBean() {
		return hdrBean;
	}
	public void setHdrBean(VslFinBean hdrBean) {
		this.hdrBean = hdrBean;
	}
	public List<VslFinDtlBean> getQtrlyDtl() {
		return qtrlyDtl;
	}
	public void setQtrlyDtl(List<VslFinDtlBean> qtrlyDtl) {
		this.qtrlyDtl = qtrlyDtl;
	}
	public List<VslFinDtlBean> getAnnualDtl() {
		return annualDtl;
	}
	public void setAnnualDtl(List<VslFinDtlBean> annualDtl) {
		this.annualDtl = annualDtl;
	}
	public List<VslFinDtlBean> getPrjctDtl() {
		return prjctDtl;
	}
	public void setPrjctDtl(List<VslFinDtlBean> prjctDtl) {
		this.prjctDtl = prjctDtl;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public List<VslFinBean> getHdrList() {
		return hdrList;
	}
	public void setHdrList(List<VslFinBean> hdrList) {
		this.hdrList = hdrList;
	}
	
}
