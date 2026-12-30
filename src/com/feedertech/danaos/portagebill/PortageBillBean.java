package com.feedertech.danaos.portagebill;

import java.util.List;

public class PortageBillBean {
	private String lpoDate;
	private String vessel;
	private String department;
	private String delivery;
	private String duedate;
	private String deliverydate;
	private String suplier;
	private String lpoNo;
	private List<PortageBillDetailBean> lDetaillpo;
	private String estdate;
	private String payment;
	private String ename;
	private String tnumber;
	private String vendor;
	private String vendorAddress;
	private String reference;
	private String designation;
	private String email;
	private String agent;
	private String agentAddress;
	private double totalcost;
	private double netdiscount;
	private double netdiscountToal;	
	private String migratedLpoDate;

	public double getNetdiscountToal() {
		return netdiscountToal;
	}

	public void setNetdiscountToal(double netdiscountToal) {
		this.netdiscountToal = netdiscountToal;
	}

	public double getNetdiscount() {
		return netdiscount;
	}

	public void setNetdiscount(double netdiscount) {
		this.netdiscount = netdiscount;
	}

	public double getTotalcost() {
		return totalcost;
	}

	public void setTotalcost(double totalcost) {
		this.totalcost = totalcost;
	}

	public String getEstdate() {
		return estdate;
	}

	public void setEstdate(String estdate) {
		this.estdate = estdate;
	}

	public String getPayment() {
		return payment;
	}

	public void setPayment(String payment) {
		this.payment = payment;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public String getTnumber() {
		return tnumber;
	}

	public void setTnumber(String tnumber) {
		this.tnumber = tnumber;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getVendorAddress() {
		return vendorAddress;
	}

	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getAgentAddress() {
		return agentAddress;
	}

	public void setAgentAddress(String agentAddress) {
		this.agentAddress = agentAddress;
	}

	public List<PortageBillDetailBean> getlDetaillpo() {
		return lDetaillpo;
	}

	public void setlDetaillpo(List<PortageBillDetailBean> lDetaillpo) {
		this.lDetaillpo = lDetaillpo;
	}

	public String getLpoNo() {
		return lpoNo;
	}

	public void setLpoNo(String lpoNo) {
		this.lpoNo = lpoNo;
	}

	public String getLpoDate() {
		return lpoDate;
	}

	public void setLpoDate(String lpoDate) {
		this.lpoDate = lpoDate;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDelivery() {
		return delivery;
	}

	public void setDelivery(String delivery) {
		this.delivery = delivery;
	}

	public String getDuedate() {
		return duedate;
	}

	public void setDuedate(String duedate) {
		this.duedate = duedate;
	}

	public String getDeliverydate() {
		return deliverydate;
	}

	public void setDeliverydate(String deliverydate) {
		this.deliverydate = deliverydate;
	}

	public String getSuplier() {
		return suplier;
	}

	public void setSuplier(String suplier) {
		this.suplier = suplier;
	}

	public String getMigratedLpoDate() {
		return migratedLpoDate;
	}

	public void setMigratedLpoDate(String migratedLpoDate) {
		this.migratedLpoDate = migratedLpoDate;
	}
	
	
}
