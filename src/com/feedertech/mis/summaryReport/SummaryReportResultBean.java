package com.feedertech.mis.summaryReport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class SummaryReportResultBean extends BasicResultBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<SelectivityBean> vesselList;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> serviceList;

	private List<SelectivityBean> accountHeadList;

	private List<SummaryReportBean> mainReportExpenses;
	private List<SummaryReportBean> mainReportIncome;
	
	public Double getIsumOfCredit() {
		return IsumOfCredit;
	}

	public void setIsumOfCredit(Double isumOfCredit) {
		IsumOfCredit = isumOfCredit;
	}

	public Double getEsumOfCredit() {
		return EsumOfCredit;
	}

	public void setEsumOfCredit(Double esumOfCredit) {
		EsumOfCredit = esumOfCredit;
	}

	public Double getIsumOfDebit() {
		return IsumOfDebit;
	}

	public void setIsumOfDebit(Double isumOfDebit) {
		IsumOfDebit = isumOfDebit;
	}

	public Double getEsumOfDebit() {
		return EsumOfDebit;
	}

	public void setEsumOfDebit(Double esumOfDebit) {
		EsumOfDebit = esumOfDebit;
	}

	public Double getIsumOfTotal() {
		return IsumOfTotal;
	}

	public void setIsumOfTotal(Double isumOfTotal) {
		IsumOfTotal = isumOfTotal;
	}

	public Double getEsumOfTotal() {
		return EsumOfTotal;
	}

	public void setEsumOfTotal(Double esumOfTotal) {
		EsumOfTotal = esumOfTotal;
	}


	private Double IsumOfCredit;
	
	private Double EsumOfCredit;
	private Double IsumOfDebit;
	
	private Double EsumOfDebit;
	private Double IsumOfTotal;
	
	private Double EsumOfTotal;
	public List<SummaryReportBean> getMainReportExpenses() {
		return mainReportExpenses;
	}

	public void setMainReportExpenses(List<SummaryReportBean> mainReportExpenses) {
		this.mainReportExpenses = mainReportExpenses;
	}

	public List<SummaryReportBean> getMainReportIncome() {
		return mainReportIncome;
	}

	public void setMainReportIncome(List<SummaryReportBean> mainReportIncome) {
		this.mainReportIncome = mainReportIncome;
	}


	private List<SummaryReportBean> subReport;

	private List<SelectivityBean> companyList;

	
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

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

	public List<SelectivityBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<SelectivityBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<SelectivityBean> getAccountHeadList() {
		return accountHeadList;
	}

	public void setAccountHeadList(List<SelectivityBean> accountHeadList) {
		this.accountHeadList = accountHeadList;
	}


	public List<SummaryReportBean> getSubReport() {
		return subReport;
	}

	public void setSubReport(List<SummaryReportBean> subReport) {
		this.subReport = subReport;
	}

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}


}
