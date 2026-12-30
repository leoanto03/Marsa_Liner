package com.feedertech.operations.opsreports.CompetitorPerformance;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class CompetitorPerformanceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private List polList;
	private List podList;
	private List mloList;
	private List slotList;
	private List voyageList;

	private List<CompetitorPerformanceBean> lCompetitorPerformanceBean;

	private CompetitorPerformanceBean objCompetitorPerformanceBean;

	public CompetitorPerformanceBean getObjCompetitorPerformanceBean() {
		return objCompetitorPerformanceBean;
	}

	public void setObjCompetitorPerformanceBean(CompetitorPerformanceBean objCompetitorPerformanceBean) {
		this.objCompetitorPerformanceBean = objCompetitorPerformanceBean;
	}

	public List<CompetitorPerformanceBean> lCompetitorPerformanceBean() {
		return lCompetitorPerformanceBean;
	}

	public List<CompetitorPerformanceBean> getlCompetitorPerformanceBean() {
		return lCompetitorPerformanceBean;
	}

	public void setlCompetitorPerformanceBean(List<CompetitorPerformanceBean> lCompetitorPerformanceBean) {
		this.lCompetitorPerformanceBean = lCompetitorPerformanceBean;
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

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	public List getSlotList() {
		return slotList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

}
