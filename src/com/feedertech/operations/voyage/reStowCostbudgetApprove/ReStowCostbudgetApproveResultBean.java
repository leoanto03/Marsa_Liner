package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;


public class ReStowCostbudgetApproveResultBean  extends BasicResultBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private List<ReStowCostbudgetApproveBean> lReStowCostbudgetApproveBean;
	
	private String reStowCostNo;

	public List<ReStowCostbudgetApproveBean> getlReStowCostbudgetApproveBean() {
		return lReStowCostbudgetApproveBean;
	}

	public void setlReStowCostbudgetApproveBean(List<ReStowCostbudgetApproveBean> lReStowCostbudgetApproveBean) {
		this.lReStowCostbudgetApproveBean = lReStowCostbudgetApproveBean;
	}

	public String getReStowCostNo() {
		return reStowCostNo;
	}

	public void setReStowCostNo(String reStowCostNo) {
		this.reStowCostNo = reStowCostNo;
	}
	
	public String getGetValidPortList() {
		return getValidPortList;
	}

	public void setGetValidPortList(String getValidPortList) {
		this.getValidPortList = getValidPortList;
	}

	public List<reStowStatisticsBean> getApr_reject_list() {
		return apr_reject_list;
	}

	public void setApr_reject_list(List<reStowStatisticsBean> apr_reject_list) {
		this.apr_reject_list = apr_reject_list;
	}

	public List<reStowStatisticsBean> getAvgtatperUsr() {
		return avgtatperUsr;
	}

	public void setAvgtatperUsr(List<reStowStatisticsBean> avgtatperUsr) {
		this.avgtatperUsr = avgtatperUsr;
	}

	
	public List<reStowStatisticsBean> getObjnotaprrejcnt() {
		return objnotaprrejcnt;
	}

	public void setObjnotaprrejcnt(List<reStowStatisticsBean> objnotaprrejcnt) {
		this.objnotaprrejcnt = objnotaprrejcnt;
	}


	public List<reStowStatisticsBean> getObjrejcnt() {
		return objrejcnt;
	}

	public void setObjrejcnt(List<reStowStatisticsBean> objrejcnt) {
		this.objrejcnt = objrejcnt;
	}


	public List<reStowStatisticsBean> getObjaprcnt() {
		return objaprcnt;
	}

	public void setObjaprcnt(List<reStowStatisticsBean> objaprcnt) {
		this.objaprcnt = objaprcnt;
	}


	public List<reStowStatisticsBean> getObjrestowportperformance() {
		return objrestowportperformance;
	}

	public void setObjrestowportperformance(List<reStowStatisticsBean> objrestowportperformance) {
		this.objrestowportperformance = objrestowportperformance;
	}


	public List<reStowStatisticsBean> getObjrestowaprmonthyearcost() {
		return objrestowaprmonthyearcost;
	}

	public void setObjrestowaprmonthyearcost(List<reStowStatisticsBean> objrestowaprmonthyearcost) {
		this.objrestowaprmonthyearcost = objrestowaprmonthyearcost;
	}


	private String getValidPortList;
	
	private List<reStowStatisticsBean> apr_reject_list;
	private List<reStowStatisticsBean> avgtatperUsr;
	
	private List<reStowStatisticsBean> objnotaprrejcnt;
	private List<reStowStatisticsBean> objrejcnt;
	private List<reStowStatisticsBean> objaprcnt;
	private List<reStowStatisticsBean> objrestowportperformance;
	private List<reStowStatisticsBean> objrestowaprmonthyearcost;
	
	
}
