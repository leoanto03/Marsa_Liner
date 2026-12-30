package com.feedertech.finance.controlscreen.reconciliation;

import java.io.Serializable;
import java.util.List;

public class Reconciliation implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String month;
	private String year;
	private String agentCode;
	private String agentName;
	
	private String disbursementCode;
	private String iaNo;
	private String accountCode;
	private double daTCAmt;
	private double daBCAmt;
	private double daExchangeRate;
	private double vpaTCAmt;
	private double vpaBCAmt;
	private double vpaExchangeRate;
	private String voyage;
	private String vessel;
	private Integer portSequence;
	private String port;
	private String remarks;
	
	private List<Reconciliation> reconciliationList;
	
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getAgentCode() {
		return agentCode;
	}
	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public List<Reconciliation> getReconciliationList() {
		return reconciliationList;
	}
	public void setReconciliationList(List<Reconciliation> reconciliationList) {
		this.reconciliationList = reconciliationList;
	}
	public String getDisbursementCode() {
		return disbursementCode;
	}
	public void setDisbursementCode(String disbursementCode) {
		this.disbursementCode = disbursementCode;
	}
	public String getIaNo() {
		return iaNo;
	}
	public void setIaNo(String iaNo) {
		this.iaNo = iaNo;
	}
	
	public String getAccountCode() {
		return accountCode;
	}
	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
	}
	
	public double getDaTCAmt() {
		return daTCAmt;
	}
	public void setDaTCAmt(double daTCAmt) {
		this.daTCAmt = daTCAmt;
	}
	public double getDaBCAmt() {
		return daBCAmt;
	}
	public void setDaBCAmt(double daBCAmt) {
		this.daBCAmt = daBCAmt;
	}
	public double getDaExchangeRate() {
		return daExchangeRate;
	}
	public void setDaExchangeRate(double daExchangeRate) {
		this.daExchangeRate = daExchangeRate;
	}
	public double getVpaTCAmt() {
		return vpaTCAmt;
	}
	public void setVpaTCAmt(double vpaTCAmt) {
		this.vpaTCAmt = vpaTCAmt;
	}
	public double getVpaBCAmt() {
		return vpaBCAmt;
	}
	public void setVpaBCAmt(double vpaBCAmt) {
		this.vpaBCAmt = vpaBCAmt;
	}
	public double getVpaExchangeRate() {
		return vpaExchangeRate;
	}
	public void setVpaExchangeRate(double vpaExchangeRate) {
		this.vpaExchangeRate = vpaExchangeRate;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public Integer getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(Integer portSequence) {
		this.portSequence = portSequence;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	
	
	
}