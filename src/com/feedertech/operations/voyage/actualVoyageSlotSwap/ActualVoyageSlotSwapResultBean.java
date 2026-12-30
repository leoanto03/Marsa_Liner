package com.feedertech.operations.voyage.actualVoyageSlotSwap;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ActualVoyageSlotSwapResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<ActualVoyageSlotSwapHdrBean> actualVoyageList;
	
	private List<ActualVoyageSlotSwapHdrBean> getActualVoyageListfordash;
	private List<ActualVoyageSlotSwapHdrBean> getActualVoyagecopyList;
	private String filePath = null;

	private List<ActualVoyageSlotSwapHdrBean> voyageList;

	private List<ActualVoyageSlotSwapHdrBean> actualVoyageHdrList;
	private ActualVoyageSlotSwapHdrBean actualVoyageHdrBean;

	private List<ActualVoyageSlotSwapDtlBean> actualVoyageDtlList;

	private ActualVoyageSlotSwapHdrBean completionDateBean;
	private ActualVoyageSlotSwapHdrBean timeCalculation;
	
	private String averageSpeed;
	private String prevStartComplDate;

	public List<ActualVoyageSlotSwapHdrBean> getGetActualVoyagecopyList() {
		return getActualVoyagecopyList;
	}

	public void setGetActualVoyagecopyList(List<ActualVoyageSlotSwapHdrBean> getActualVoyagecopyList) {
		this.getActualVoyagecopyList = getActualVoyagecopyList;
	}

	public List<ActualVoyageSlotSwapHdrBean> getGetActualVoyageListfordash() {
		return getActualVoyageListfordash;
	}

	public void setGetActualVoyageListfordash(List<ActualVoyageSlotSwapHdrBean> getActualVoyageListfordash) {
		this.getActualVoyageListfordash = getActualVoyageListfordash;
	}

	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList() {
		return actualVoyageList;
	}

	public void setActualVoyageList(List<ActualVoyageSlotSwapHdrBean> actualVoyageList) {
		this.actualVoyageList = actualVoyageList;
	}

	public List<ActualVoyageSlotSwapHdrBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<ActualVoyageSlotSwapHdrBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageHdrList() {
		return actualVoyageHdrList;
	}

	public void setActualVoyageHdrList(List<ActualVoyageSlotSwapHdrBean> actualVoyageHdrList) {
		this.actualVoyageHdrList = actualVoyageHdrList;
	}

	public List<ActualVoyageSlotSwapDtlBean> getActualVoyageDtlList() {
		return actualVoyageDtlList;
	}

	public void setActualVoyageDtlList(List<ActualVoyageSlotSwapDtlBean> actualVoyageDtlList) {
		this.actualVoyageDtlList = actualVoyageDtlList;
	}

	public ActualVoyageSlotSwapHdrBean getCompletionDateBean() {
		return completionDateBean;
	}

	public void setCompletionDateBean(ActualVoyageSlotSwapHdrBean completionDateBean) {
		this.completionDateBean = completionDateBean;
	}

	public ActualVoyageSlotSwapHdrBean getActualVoyageHdrBean() {
		return actualVoyageHdrBean;
	}

	public void setActualVoyageHdrBean(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) {
		this.actualVoyageHdrBean = actualVoyageHdrBean;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public ActualVoyageSlotSwapHdrBean getTimeCalculation() {
		return timeCalculation;
	}

	public void setTimeCalculation(ActualVoyageSlotSwapHdrBean timeCalculation) {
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
