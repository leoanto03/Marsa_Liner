package com.feedertech.operation.report.transcontainerReport;

import java.io.Serializable;

public class TransContainerDetailsBean implements Serializable {
	private String id;
	private String text;
	private String port;
	private String dischargeDT;
	private String containerNo;
	private String exvoyage;
	private String noofday;
	private String customer;

	private String vessel;
	private String voyage;
	private String fromdate;
	private String todate;
	private String rotation;
	private String pol;
	private String pod;
	private String actualVoyage;
	private String sailingdate;
	private String filename;	
	private String exvessel;
	private String portIso;
	

	public String getExvessel() {
		return exvessel;
	}

	public void setExvessel(String exvessel) {
		this.exvessel = exvessel;
	}

	public String getPortIso() {
		return portIso;
	}

	public void setPortIso(String portIso) {
		this.portIso = portIso;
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

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getDischargeDT() {
		return dischargeDT;
	}

	public void setDischargeDT(String dischargeDT) {
		this.dischargeDT = dischargeDT;
	}

	public String getContainerNo() {
		return containerNo;
	}

	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getNoofday() {
		return noofday;
	}

	public void setNoofday(String noofday) {
		this.noofday = noofday;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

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

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}

	public String getRotation() {
		return rotation;
	}

	public void setRotation(String rotation) {
		this.rotation = rotation;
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

	public String getActualVoyage() {
		return actualVoyage;
	}

	public void setActualVoyage(String actualVoyage) {
		this.actualVoyage = actualVoyage;
	}

	/**
	 * @return the sailingdate
	 */
	public String getSailingdate() {
		return sailingdate;
	}

	/**
	 * @param sailingdate
	 *            the sailingdate to set
	 */
	public void setSailingdate(String sailingdate) {
		this.sailingdate = sailingdate;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

}
