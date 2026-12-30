package com.feedertech.salesmktg.reports.salesReport;

import java.util.List;

public class SalesRptBean {

	
	String fromDate;
	String toDate;
	String userId;

	String sector;
	String vessel;
	String voyage;
	String pol;
	String pod;
	String customer;
	
	String serviceHub;
	String mktgflag;

	private String id;
	private String text;
	private String portSeqid;
	private String options;
	private List<String> polList;
	private List<String> podList;
	private List<String> sectorList;

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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

	public String getPortSeqid() {
		return portSeqid;
	}

	public void setPortSeqid(String portSeqid) {
		this.portSeqid = portSeqid;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public String getServiceHub() {
		return serviceHub;
	}

	public void setServiceHub(String serviceHub) {
		this.serviceHub = serviceHub;
	}
	
	public List<String> getPolList() {
		return polList;
	}

	public void setPolList(List<String> polList) {
		this.polList = polList;
	}

	public List<String> getPodList() {
		return podList;
	}

	public void setPodList(List<String> podList) {
		this.podList = podList;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public List<String> getSectorList() {
		return sectorList;
	}

	public void setSectorList(List<String> sectorList) {
		this.sectorList = sectorList;
	}

	public String getMktgflag() {
		return mktgflag;
	}

	public void setMktgflag(String mktgflag) {
		this.mktgflag = mktgflag;
	}


	
	
}
