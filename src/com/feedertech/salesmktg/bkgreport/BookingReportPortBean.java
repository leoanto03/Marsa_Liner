package com.feedertech.salesmktg.bkgreport;


public class BookingReportPortBean {

	private String portSeq;
	private String port;
	private String total="TEUS";
	private String weight="WGT";
	private String eta;
	
	public String getPortSeq() {
		return portSeq;
	}
	
	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}
	
}
