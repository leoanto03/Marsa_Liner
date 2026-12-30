package com.feedertech.salesmktg.portiso;

public class PortIsoBean {

	private String sector;
	private String fromport;
	private String toport;
	private String portid;
	private String portiso;
	private String typeOfCustGrp;
	private String qppid;
	private String qppisoid;

	public String getQppid() {
		return qppid;
	}

	public String getQppisoid() {
		return qppisoid;
	}

	public void setQppid(String qppid) {
		this.qppid = qppid;
	}

	public void setQppisoid(String qppisoid) {
		this.qppisoid = qppisoid;
	}

	public String getSector() {
		return sector;
	}

	public String getFromport() {
		return fromport;
	}

	public String getToport() {
		return toport;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public void setFromport(String fromport) {
		this.fromport = fromport;
	}

	public void setToport(String toport) {
		this.toport = toport;
	}

	public String getPortid() {
		return portid;
	}

	public void setPortid(String portid) {
		this.portid = portid;
	}

	public String getTypeOfCustGrp() {
		return typeOfCustGrp;
	}

	public void setTypeOfCustGrp(String typeOfCustGrp) {
		this.typeOfCustGrp = typeOfCustGrp;
	}

	public String getPortiso() {
		return portiso;
	}

	public void setPortiso(String portiso) {
		this.portiso = portiso;
	}
}
