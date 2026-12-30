package com.feedertech.master.mrg;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;



public class MrgResultBean {

	private List<MrgDtlBean> mrgDetailList;
	private MrgBean mrgBean;
	private MrgDtlBean mrgDetail;
	private String message;
	private Boolean success;
	private List<SelectivityBean> polList;
	private List<MrgBean> lmrgBean;
	private List<MrgBean> lmrgBeanorigin;
	private List<MrgBean> lmrgBeandestination;
	private List<MrgBean> mrgFreeDaysDtl;
	private List<SelectivityBean> conTypeList;
	private int totalImportCount;
	private int totalUpdateCount;
	private List<MrgBean> lmrgBeanUserLog;
	private List<MrgBean> lmrgBeanUserOriginLog;
	private List<MrgBean> lmrgBeanUserDestinationLog;
	private List<SelectivityBean> getshipmentlist;
	private List<SelectivityBean> getcurrencylist;
	private List<SelectivityBean> getPotTransHub;
	private List<SelectivityBean> getpolportlist;
	private List<SelectivityBean> salesPersonList;
	private List<SelectivityBean> getpodportlist;

	
	public void setGetpodportlist(List<SelectivityBean> getpodportlist) {
		this.getpodportlist = getpodportlist;
	}
	public List<SelectivityBean> getGetpodportlist() {
		return getpodportlist;
	}
	public void setSalesPersonList(List<SelectivityBean> salesPersonList) {
		this.salesPersonList = salesPersonList;
	}
	
	public List<SelectivityBean> getGetpolportlist() {
		return getpolportlist;
	}

	public void setGetpolportlist(List<SelectivityBean> getpolportlist) {
		this.getpolportlist = getpolportlist;
	}
	
	public List<SelectivityBean> getGetcontypelist() {
		return getcontypelist;
	}
	
	public List<SelectivityBean> getGetportlist() {
		return getportlist;
	}
	private List<SelectivityBean> getportlist;
	public void setGetportlist(List<SelectivityBean> getportlist) {
		this.getportlist = getportlist;
	}

	public List<SelectivityBean> getGetPotTransHub() {
		return getPotTransHub;
	}

	public void setGetPotTransHub(List<SelectivityBean> getPotTransHub) {
		this.getPotTransHub = getPotTransHub;
	}

	public void setGetcontypelist(List<SelectivityBean> getcontypelist) {
		this.getcontypelist = getcontypelist;
	}
	
	private List<SelectivityBean> getchargetypelistRRROF;

	public List<SelectivityBean> getGetchargetypelistRRROF() {
		return getchargetypelistRRROF;
	}

	public void setGetchargetypelistRRROF(List<SelectivityBean> getchargetypelistRRROF) {
		this.getchargetypelistRRROF = getchargetypelistRRROF;
	}

	private List<SelectivityBean> getchargetypelistRRR;
	public List<SelectivityBean> getGetchargetypelistRRR() {
		return getchargetypelistRRR;
	}

	public void setGetchargetypelistRRR(List<SelectivityBean> getchargetypelistRRR) {
		this.getchargetypelistRRR = getchargetypelistRRR;
	}

	private List<SelectivityBean> getcontypelist;
	public List<SelectivityBean> getGetcurrencylist() {
		return getcurrencylist;
	}

	public void setGetcurrencylist(List<SelectivityBean> getcurrencylist) {
		this.getcurrencylist = getcurrencylist;
	}
	
	public List<SelectivityBean> getGetshipmentlist() {
		return getshipmentlist;
	}

	public void setGetshipmentlist(List<SelectivityBean> getshipmentlist) {
		this.getshipmentlist = getshipmentlist;
	}

	public List<MrgBean> getLmrgBeanUserOriginLog() {
		return lmrgBeanUserOriginLog;
	}
	public void setLmrgBeanUserOriginLog(List<MrgBean> lmrgBeanUserOriginLog) {
		this.lmrgBeanUserOriginLog = lmrgBeanUserOriginLog;
	}
	public List<MrgBean> getLmrgBeanUserDestinationLog() {
		return lmrgBeanUserDestinationLog;
	}
	public void setLmrgBeanUserDestinationLog(List<MrgBean> lmrgBeanUserDestinationLog) {
		this.lmrgBeanUserDestinationLog = lmrgBeanUserDestinationLog;
	}
	public List<MrgBean> getLmrgBeanUserLog() {
		return lmrgBeanUserLog;
	}
	public void setLmrgBeanUserLog(List<MrgBean> lmrgBeanUserLog) {
		this.lmrgBeanUserLog = lmrgBeanUserLog;
	}
	public int getTotalUpdateCount() {
		return totalUpdateCount;
	}
	public void setTotalUpdateCount(int totalUpdateCount) {
		this.totalUpdateCount = totalUpdateCount;
	}
	public int getTotalImportCount() {
		return totalImportCount;
	}
	public void setTotalImportCount(int totalImportCount) {
		this.totalImportCount = totalImportCount;
	}
	public List<MrgBean> getLmrgBeanorigin() {
		return lmrgBeanorigin;
	}
	public void setLmrgBeanorigin(List<MrgBean> lmrgBeanorigin) {
		this.lmrgBeanorigin = lmrgBeanorigin;
	}
	public List<MrgBean> getLmrgBeandestination() {
		return lmrgBeandestination;
	}
	public void setLmrgBeandestination(List<MrgBean> lmrgBeandestination) {
		this.lmrgBeandestination = lmrgBeandestination;
	}
	public List<SelectivityBean> getConTypeList() {
		return conTypeList;
	}
	public void setConTypeList(List<SelectivityBean> conTypeList) {
		this.conTypeList = conTypeList;
	}
	public List<MrgBean> getLmrgBean() {
		return lmrgBean;
	}
	public void setLmrgBean(List<MrgBean> lmrgBean) {
		this.lmrgBean = lmrgBean;
	}
	public List<MrgBean> getMrgFreeDaysDtl() {
		return mrgFreeDaysDtl;
	}
	public void setMrgFreeDaysDtl(List<MrgBean> mrgFreeDaysDtl) {
		this.mrgFreeDaysDtl = mrgFreeDaysDtl;
	}
	public List<MrgDtlBean> getMrgDetailList() {
		return mrgDetailList;
	}
	public void setMrgDetailList(List<MrgDtlBean> mrgDetailList) {
		this.mrgDetailList = mrgDetailList;
	}
	public MrgBean getMrgBean() {
		return mrgBean;
	}
	public void setMrgBean(MrgBean mrgBean) {
		this.mrgBean = mrgBean;
	}
	public MrgDtlBean getMrgDetail() {
		return mrgDetail;
	}
	public void setMrgDetail(MrgDtlBean mrgDetail) {
		this.mrgDetail = mrgDetail;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	public List<SelectivityBean> getPolList() {
		return polList;
	}
	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}
	
	
	
}
