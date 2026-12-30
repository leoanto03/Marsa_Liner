package com.feedertech.salesmktg.csd.tdrmlo;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class TdrMloResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> mloList;

	private List<SelectivityBean> polList;

	private List<SelectivityBean> podList;
	
	

	private List<TdrMloBean> tdremailBankServiceList;

	public List<TdrMloBean> getTdremailBankServiceList() {
		return tdremailBankServiceList;
	}

	public void setTdremailBankServiceList(List<TdrMloBean> tdremailBankServiceList) {
		this.tdremailBankServiceList = tdremailBankServiceList;
	}

	public List<TdrMloBean> getTdremailBankServiceData() {
		return tdremailBankServiceData;
	}

	public void setTdremailBankServiceData(List<TdrMloBean> tdremailBankServiceData) {
		this.tdremailBankServiceData = tdremailBankServiceData;
	}

	public List<TdrMloBean> getTdrserviceList() {
		return tdrserviceList;
	}

	public void setTdrserviceList(List<TdrMloBean> tdrserviceList) {
		this.tdrserviceList = tdrserviceList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private List<TdrMloBean> tdremailBankServiceData;

	private List<TdrMloBean> tdrserviceList;


	private TdrMloBean itdrMloBean;

	private TdrHeader tdrHeader;

	private TdrDetails tdrDetails;

	private List<TdrDetails> iTdrDetails;
	
	private boolean check;

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<SelectivityBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<SelectivityBean> mloList) {
		this.mloList = mloList;
	}

	public List<SelectivityBean> getPolList() {
		return polList;
	}

	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}

	public List<SelectivityBean> getPodList() {
		return podList;
	}

	public void setPodList(List<SelectivityBean> podList) {
		this.podList = podList;
	}

	public TdrHeader getTdrHeader() {
		return tdrHeader;
	}

	public void setTdrHeader(TdrHeader tdrHeader) {
		this.tdrHeader = tdrHeader;
	}

	public TdrMloBean getItdrMloBean() {
		return itdrMloBean;
	}

	public void setItdrMloBean(TdrMloBean itdrMloBean) {
		this.itdrMloBean = itdrMloBean;
	}

	

	public TdrDetails getTdrDetails() {
		return tdrDetails;
	}

	public void setTdrDetails(TdrDetails tdrDetails) {
		this.tdrDetails = tdrDetails;
	}

	public List<TdrDetails> getiTdrDetails() {
		return iTdrDetails;
	}

	public void setiTdrDetails(List<TdrDetails> iTdrDetails) {
		this.iTdrDetails = iTdrDetails;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}

}
