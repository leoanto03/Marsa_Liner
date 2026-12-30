package com.feedertech.salesmktg.quotation;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Quotation", formCode = "F0147")
public class QuotationPortPairBean {

	private String pol;
	private String pod;
	private int qppId;
	private String service;
	private String subValidfrom;
	private String subValidTo;
	private String shipment;
	private String remarks;
	private String payer;
	private List<QuotationChargesBean> charges;
	private String phcpayer;
	private String thcjeapayer;
	private String thcuqrpayer;
	private String thcqahmdpayer;
	private double qty1;
	private double qty2;
	private double qty3;
	private double rate1;
	private double rate2;
	private double rate3; 
	private boolean isTrans;
	private String pricingremarks;
	private String mtmonitoring;
	private String ipapayer;
	/**
	 * @return the pol
	 */
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}

	/**
	 * @return the pod
	 */
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}

	/**
	 * @return the qppId
	 */
	@AuditLoggable(fieldName = "QppId", displayName = "QppId")
	public int getQppId() {
		return qppId;
	}

	/**
	 * @return the service
	 */
	@AuditLoggable(fieldName = "Service", displayName = "Service")
	public String getService() {
		return service;
	}

	/**
	 * @return the subValidfrom
	 */
	@AuditLoggable(fieldName = "Valid From", displayName = "Valid From")
	public String getSubValidfrom() {
		return subValidfrom;
	}

	/**
	 * @return the subValidTo
	 */
	@AuditLoggable(fieldName = "Valid Till", displayName = "Valid Till")
	public String getSubValidTo() {
		return subValidTo;
	}

	@AuditLoggable(fieldName = "Shipment", displayName = "Shipment")
	/**
	 * @return the shipment
	 */
	public String getShipment() {
		return shipment;
	}

	/**
	 * @return the remarks
	 */
	@AuditLoggable(fieldName = "Remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @return the payer
	 */
	@AuditLoggable(fieldName = "Payer", displayName = "Payer")
	public String getPayer() {
		return payer;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param qppId
	 *            the qppId to set
	 */
	public void setQppId(int qppId) {
		this.qppId = qppId;
	}

	/**
	 * @param service
	 *            the service to set
	 */
	public void setService(String service) {
		this.service = service;
	}

	/**
	 * @param subValidfrom
	 *            the subValidfrom to set
	 */
	public void setSubValidfrom(String subValidfrom) {
		this.subValidfrom = subValidfrom;
	}

	/**
	 * @param subValidTo
	 *            the subValidTo to set
	 */
	public void setSubValidTo(String subValidTo) {
		this.subValidTo = subValidTo;
	}

	/**
	 * @param shipment
	 *            the shipment to set
	 */
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	/**
	 * @param remarks
	 *            the remarks to set
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @param payer
	 *            the payer to set
	 */
	public void setPayer(String payer) {
		this.payer = payer;
	}

	/**
	 * @return the charges
	 */
	@AuditLoggable(fieldName = "Charges Detail", displayName = "Charges Detail")
	public List<QuotationChargesBean> getCharges() {
		return charges;
	}

	/**
	 * @param charges
	 *            the charges to set
	 */
	public void setCharges(List<QuotationChargesBean> charges) {
		this.charges = charges;
	}

	/**
	 * @return the phcpayer
	 */
	@AuditLoggable(fieldName = "PHC PAYER", displayName = "PHC PAYER")
	public String getPhcpayer() {
		return phcpayer;
	}

	/**
	 * @param phcpayer the phcpayer to set
	 */
	public void setPhcpayer(String phcpayer) {
		this.phcpayer = phcpayer;
	}
	@AuditLoggable(fieldName = "THC JEA PAYER", displayName = "THC JEA PAYER")
	public String getThcjeapayer() {
		return thcjeapayer;
	}

	public void setThcjeapayer(String thcjeapayer) {
		this.thcjeapayer = thcjeapayer;
	}
	@AuditLoggable(fieldName = "THC UQR PAYER", displayName = "THC UQR PAYER")
	public String getThcuqrpayer() {
		return thcuqrpayer;
	}

	public void setThcuqrpayer(String thcuqrpayer) {
		this.thcuqrpayer = thcuqrpayer;
	}
	@AuditLoggable(fieldName = "QTY1", displayName = "QTY1")
	public double getQty1() {
		return qty1;
	}

	public void setQty1(double qty1) {
		this.qty1 = qty1;
	}
	@AuditLoggable(fieldName = "QTY2", displayName = "QTY2")
	public double getQty2() {
		return qty2;
	}

	public void setQty2(double qty2) {
		this.qty2 = qty2;
	}
	@AuditLoggable(fieldName = "QTY3", displayName = "QTY3")
	public double getQty3() {
		return qty3;
	}

	public void setQty3(double qty3) {
		this.qty3 = qty3;
	}
	@AuditLoggable(fieldName = "RATE1", displayName = "RATE1")
	public double getRate1() {
		return rate1;
	}

	public void setRate1(double rate1) {
		this.rate1 = rate1;
	}
	@AuditLoggable(fieldName = "RATE2", displayName = "RATE2")
	public double getRate2() {
		return rate2;
	}

	public void setRate2(double rate2) {
		this.rate2 = rate2;
	}
	@AuditLoggable(fieldName = "RATE3", displayName = "RATE3")
	public double getRate3() {
		return rate3;
	}

	public void setRate3(double rate3) {
		this.rate3 = rate3;
	}
	@AuditLoggable(fieldName = "ISTRANS", displayName = "ISTRANS")
	public boolean isTrans() {
		return isTrans;
	}

	public void setTrans(boolean isTrans) {
		this.isTrans = isTrans;
	}
	@AuditLoggable(fieldName = "THC QAHMD", displayName = "THC QAHMD")
	public String getThcqahmdpayer() {
		return thcqahmdpayer;
	}

	public void setThcqahmdpayer(String thcqahmdpayer) {
		this.thcqahmdpayer = thcqahmdpayer;
	}
	@AuditLoggable(fieldName = "PRICING REF", displayName = "PRICING REF")
	public String getPricingremarks() {
		return pricingremarks;
	}

	public void setPricingremarks(String pricingremarks) {
		this.pricingremarks = pricingremarks;
	}
	@AuditLoggable(fieldName = "MT Monitoring Fee", displayName = "MT Monitoring Fee")
	public String getMtmonitoring() {
		return mtmonitoring;
	}

	public void setMtmonitoring(String mtmonitoring) {
		this.mtmonitoring = mtmonitoring;
	}
	
	@AuditLoggable(fieldName = "IPA PAYER", displayName = "IPA PAYER")
	public String getIpapayer() {
		return ipapayer;
	}

	public void setIpapayer(String ipapayer) {
		this.ipapayer = ipapayer;
	}


}
