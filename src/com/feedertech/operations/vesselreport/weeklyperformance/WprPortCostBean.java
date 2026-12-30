package com.feedertech.operations.vesselreport.weeklyperformance;

/**
 * One line behind a voyage's Port Cost on the WPR view's Port Cost popup: the document it was
 * posted on (the PIN number for a purchase invoice, the voucher number otherwise), the port call
 * it belongs to, the account head and the amount - the "MPIN2600679 YEACT-5 PORT EXPENSE - ADEN
 * 60,777.11" line. Port, port name and sequence stay null when the posting names no port.
 */
public class WprPortCostBean {

	private String docNo;
	private String docType;
	private String port;
	private String portName;
	private String portSeq;
	private String head;
	private double amount;

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	public String getHead() {
		return head;
	}

	public void setHead(String head) {
		this.head = head;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
}
