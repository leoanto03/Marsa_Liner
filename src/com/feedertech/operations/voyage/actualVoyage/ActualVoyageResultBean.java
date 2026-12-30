package com.feedertech.operations.voyage.actualVoyage;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class ActualVoyageResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<ActualVoyageHdrBean> actualVoyageList;
	
	private List<ActualVoyageHdrBean> getActualVoyageListfordash;
	private List<ActualVoyageHdrBean> getActualVoyagecopyList;
	private List<ActualVoyageHdrBean> wprApprovedVoyageList;
	private String prevStartComplDate;
	private String filePath = null;
	private String userid;
	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	private List<SelectivityBean> planninglist;
	private List<SelectivityBean> operationlist;

	private List<SelectivityBean> tradelist;

	private List<SelectivityBean> transhipmentlist;
	private List<SelectivityBean> commericallist;

	private List<ActualVoyageHdrBean> voyageList;

	private List<ActualVoyageHdrBean> actualVoyageHdrList;
	private ActualVoyageHdrBean actualVoyageHdrBean;

	private List<ActualVoyageDtlBean> actualVoyageDtlList;

	private ActualVoyageHdrBean completionDateBean;
	private ActualVoyageHdrBean timeCalculation;
	
	private String averageSpeed;
	private String errorMessage;

	
	public List<ActualVoyageHdrBean> getWprApprovedVoyageList() {
		return wprApprovedVoyageList;
	}

	public void setWprApprovedVoyageList(List<ActualVoyageHdrBean> wprApprovedVoyageList) {
		this.wprApprovedVoyageList = wprApprovedVoyageList;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public List<ActualVoyageHdrBean> getGetActualVoyagecopyList() {
		return getActualVoyagecopyList;
	}

	public void setGetActualVoyagecopyList(List<ActualVoyageHdrBean> getActualVoyagecopyList) {
		this.getActualVoyagecopyList = getActualVoyagecopyList;
	}

	public List<ActualVoyageHdrBean> getGetActualVoyageListfordash() {
		return getActualVoyageListfordash;
	}

	public void setGetActualVoyageListfordash(List<ActualVoyageHdrBean> getActualVoyageListfordash) {
		this.getActualVoyageListfordash = getActualVoyageListfordash;
	}

	public List<ActualVoyageHdrBean> getActualVoyageList() {
		return actualVoyageList;
	}

	public void setActualVoyageList(List<ActualVoyageHdrBean> actualVoyageList) {
		this.actualVoyageList = actualVoyageList;
	}

	public List<ActualVoyageHdrBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<ActualVoyageHdrBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<ActualVoyageHdrBean> getActualVoyageHdrList() {
		return actualVoyageHdrList;
	}

	public void setActualVoyageHdrList(List<ActualVoyageHdrBean> actualVoyageHdrList) {
		this.actualVoyageHdrList = actualVoyageHdrList;
	}

	public List<ActualVoyageDtlBean> getActualVoyageDtlList() {
		return actualVoyageDtlList;
	}

	public void setActualVoyageDtlList(List<ActualVoyageDtlBean> actualVoyageDtlList) {
		this.actualVoyageDtlList = actualVoyageDtlList;
	}

	public List<SelectivityBean> getPlanninglist() {
		return planninglist;
	}

	public void setPlanninglist(List<SelectivityBean> planninglist) {
		this.planninglist = planninglist;
	}

	public List<SelectivityBean> getOperationlist() {
		return operationlist;
	}

	public void setOperationlist(List<SelectivityBean> operationlist) {
		this.operationlist = operationlist;
	}

	public List<SelectivityBean> getTradelist() {
		return tradelist;
	}

	public void setTradelist(List<SelectivityBean> tradelist) {
		this.tradelist = tradelist;
	}

	public List<SelectivityBean> getTranshipmentlist() {
		return transhipmentlist;
	}

	public void setTranshipmentlist(List<SelectivityBean> transhipmentlist) {
		this.transhipmentlist = transhipmentlist;
	}

	public List<SelectivityBean> getCommericallist() {
		return commericallist;
	}

	public void setCommericallist(List<SelectivityBean> commericallist) {
		this.commericallist = commericallist;
	}

	public ActualVoyageHdrBean getCompletionDateBean() {
		return completionDateBean;
	}

	public void setCompletionDateBean(ActualVoyageHdrBean completionDateBean) {
		this.completionDateBean = completionDateBean;
	}

	public ActualVoyageHdrBean getActualVoyageHdrBean() {
		return actualVoyageHdrBean;
	}

	public void setActualVoyageHdrBean(ActualVoyageHdrBean actualVoyageHdrBean) {
		this.actualVoyageHdrBean = actualVoyageHdrBean;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public ActualVoyageHdrBean getTimeCalculation() {
		return timeCalculation;
	}

	public void setTimeCalculation(ActualVoyageHdrBean timeCalculation) {
		this.timeCalculation = timeCalculation;
	}

	public String getAverageSpeed() {
		return averageSpeed;
	}

	public void setAverageSpeed(String averageSpeed) {
		this.averageSpeed = averageSpeed;
	}

	public String getPrevStartComplDate() {
		return prevStartComplDate;
	}

	public void setPrevStartComplDate(String prevStartComplDate) {
		this.prevStartComplDate = prevStartComplDate;
	}

}
