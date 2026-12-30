package com.feedertech.finance.invoice.Pendingapproval;

import java.util.List;

public class PendingapprovalBean {
	
	public String dischargerotation ;
	public String loadrotation ;
	public String linecode ;
	public String stackid ;
	public String stackinvoice ;
	public int tues20 ;
	public int tues40 ;
	public int bcamount ;
	public int tcamount ;
	public String invoicedate;
	public double noofdays;
	public String vessel;	
	public String voyage;
	public String loadVoyage;
	public String dischargeVoyage;
		
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getLoadVoyage() {
		return loadVoyage;
	}
	public void setLoadVoyage(String loadVoyage) {
		this.loadVoyage = loadVoyage;
	}
	public String getDischargeVoyage() {
		return dischargeVoyage;
	}
	public void setDischargeVoyage(String dischargeVoyage) {
		this.dischargeVoyage = dischargeVoyage;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	
	private List<PendingapprovalBean> lQuotationBean;

	public String getInvoicedate() {
		return invoicedate;
	}
	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}
	public double getNoofdays() {
		return noofdays;
	}
	public void setNoofdays(double noofdays) {
		this.noofdays = noofdays;
	}
	public List<PendingapprovalBean> getlQuotationBean() {
		return lQuotationBean;
	}
	public void setlQuotationBean(List<PendingapprovalBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}
	public String getDischargerotation() {
		return dischargerotation;
	}
	public void setDischargerotation(String dischargerotation) {
		this.dischargerotation = dischargerotation;
	}
	public String getLoadrotation() {
		return loadrotation;
	}
	public void setLoadrotation(String loadrotation) {
		this.loadrotation = loadrotation;
	}
	public String getLinecode() {
		return linecode;
	}
	public void setLinecode(String linecode) {
		this.linecode = linecode;
	}
	public String getStackid() {
		return stackid;
	}
	public void setStackid(String stackid) {
		this.stackid = stackid;
	}
	public String getStackinvoice() {
		return stackinvoice;
	}
	public void setStackinvoice(String stackinvoice) {
		this.stackinvoice = stackinvoice;
	}
	public int getTues20() {
		return tues20;
	}
	public void setTues20(int tues20) {
		this.tues20 = tues20;
	}
	public int getTues40() {
		return tues40;
	}
	public void setTues40(int tues40) {
		this.tues40 = tues40;
	}
	public int getBcamount() {
		return bcamount;
	}
	public void setBcamount(int bcamount) {
		this.bcamount = bcamount;
	}
	public int getTcamount() {
		return tcamount;
	}
	public void setTcamount(int tcamount) {
		this.tcamount = tcamount;
	}
	
	
}
