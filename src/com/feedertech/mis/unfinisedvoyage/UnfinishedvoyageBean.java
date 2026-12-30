package com.feedertech.mis.unfinisedvoyage;

import java.util.List;

public class UnfinishedvoyageBean {


	private Integer invoiceType;
	private String company;
	private String fromDate;
	private String toDate;
	private String transcationno;
	private String transsactiondt;
	private String postedby;
	private String closeDate;
	private String tillDate;
	private String voyage_id;
	private String pol;
	private String pod;
	private String sailing_dt;
	private Double rev;
	private String pod_eta;
	private int noofdays;
	private Double duration_in_days;
	private Double cy_rev;
	private Double cy_duration_in_days;
	private Double sumrev;
	private Double sumcyrev;
	private Double sumcyunbill;
	private Double sumnyrev;
	private Double nyunbill;
	private String month;
	private String voyage_completion_dt;
	private Double totaltues;
	private Double usdCredit;

	private Double usdDebit;

	private String voucherDate;

	private String voucherNo;

	private String description;

	private String serviceCode;

	private String accountNo;
	
	private Double balance;
	private String sector;
 private String thirdparty;
 private String year;
 
	private List<UnfinishedvoyageBean> subreportrev1;
	private List<UnfinishedvoyageBean> subreportrev1uf;
	
	private List<UnfinishedvoyageBean> subreportrevin;
	private List<UnfinishedvoyageBean> subreportrevex;
	
	private List<UnfinishedvoyageBean> subreportrevinuf;
	private List<UnfinishedvoyageBean> subreportreveufx;
	private String vessel_id;
	private String commencedate;
	private Double charter_cost;
	private Double cmcharterhire;
	private Double insurance_cost;
	private Double cminsurancehire;
	private Double cmrevenuebilled;
	private Double cmrevenueaccrual;
private String castatus;


private Double dfcmrevenuebilled;
private Double dfcmrevenueaccrual;
private boolean flag;
private String filename;
private boolean revenueflag;
private String seq;



public String getSeq() {
	return seq;
}

public void setSeq(String seq) {
	this.seq = seq;
}






public boolean isRevenueflag() {
	return revenueflag;
}
public void setRevenueflag(boolean revenueflag) {
	this.revenueflag = revenueflag;
}


public String getFilename() {
	return filename;
}
public void setFilename(String filename) {
	this.filename = filename;
}
public boolean isFlag() {
return flag;
}
public void setFlag(boolean flag) {
this.flag = flag;
}





	
	public Double getDfcmrevenuebilled() {
	return dfcmrevenuebilled;
}
public void setDfcmrevenuebilled(Double dfcmrevenuebilled) {
	this.dfcmrevenuebilled = dfcmrevenuebilled;
}
public Double getDfcmrevenueaccrual() {
	return dfcmrevenueaccrual;
}
public void setDfcmrevenueaccrual(Double dfcmrevenueaccrual) {
	this.dfcmrevenueaccrual = dfcmrevenueaccrual;
}
	public String getCastatus() {
	return castatus;
}
public void setCastatus(String castatus) {
	this.castatus = castatus;
}
	
	
	
	

	public Double getCmrevenuebilled() {
		return cmrevenuebilled;
	}

	public void setCmrevenuebilled(Double cmrevenuebilled) {
		this.cmrevenuebilled = cmrevenuebilled;
	}

	public Double getCmrevenueaccrual() {
		return cmrevenueaccrual;
	}

	public void setCmrevenueaccrual(Double cmrevenueaccrual) {
		this.cmrevenueaccrual = cmrevenueaccrual;
	}

	public Double getInsurance_cost() {
		return insurance_cost;
	}

	public void setInsurance_cost(Double insurance_cost) {
		this.insurance_cost = insurance_cost;
	}

	public Double getCminsurancehire() {
		return cminsurancehire;
	}

	public void setCminsurancehire(Double cminsurancehire) {
		this.cminsurancehire = cminsurancehire;
	}

	public String getVessel_id() {
		return vessel_id;
	}

	public void setVessel_id(String vessel_id) {
		this.vessel_id = vessel_id;
	}

	public String getCommencedate() {
		return commencedate;
	}

	public void setCommencedate(String commencedate) {
		this.commencedate = commencedate;
	}

	public Double getCharter_cost() {
		return charter_cost;
	}

	public void setCharter_cost(Double charter_cost) {
		this.charter_cost = charter_cost;
	}

	public Double getCmcharterhire() {
		return cmcharterhire;
	}

	public void setCmcharterhire(Double cmcharterhire) {
		this.cmcharterhire = cmcharterhire;
	}

	public List<UnfinishedvoyageBean> getSubreportrevinuf() {
		return subreportrevinuf;
	}

	public void setSubreportrevinuf(List<UnfinishedvoyageBean> subreportrevinuf) {
		this.subreportrevinuf = subreportrevinuf;
	}

	public List<UnfinishedvoyageBean> getSubreportreveufx() {
		return subreportreveufx;
	}

	public void setSubreportreveufx(List<UnfinishedvoyageBean> subreportreveufx) {
		this.subreportreveufx = subreportreveufx;
	}

	public List<UnfinishedvoyageBean> getSubreportrevex() {
		return subreportrevex;
	}

	public void setSubreportrevex(List<UnfinishedvoyageBean> subreportrevex) {
		this.subreportrevex = subreportrevex;
	}

	public List<UnfinishedvoyageBean> getSubreportrevin() {
		return subreportrevin;
	}

	public void setSubreportrevin(List<UnfinishedvoyageBean> subreportrevin) {
		this.subreportrevin = subreportrevin;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	

	

	public String getThirdparty() {
		return thirdparty;
	}

	public void setThirdparty(String thirdparty) {
		this.thirdparty = thirdparty;
	}

	public String getTillDate() {
		return tillDate;
	}

	public void setTillDate(String tillDate) {
		this.tillDate = tillDate;
	}

	public List<UnfinishedvoyageBean> getSubreportrev1uf() {
		return subreportrev1uf;
	}

	public void setSubreportrev1uf(List<UnfinishedvoyageBean> subreportrev1uf) {
		this.subreportrev1uf = subreportrev1uf;
	}

	public List<UnfinishedvoyageBean> getSubreportrev1() {
		return subreportrev1;
	}

	public void setSubreportrev1(List<UnfinishedvoyageBean> subreportrev1) {
		this.subreportrev1 = subreportrev1;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	private String accountName;
	private String payerName;
	
	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	private String vesselCode;
	
	private String voyageId;
	private List<UnfinishedvoyageResultBean> subreportrev;
	
	
	
	
	
	
	
	
	
	
	public List<UnfinishedvoyageResultBean> getSubreportrev() {
		return subreportrev;
	}

	public void setSubreportrev(List<UnfinishedvoyageResultBean> subreportrev) {
		this.subreportrev = subreportrev;
	}

	public Double getUsdCredit() {
		return usdCredit;
	}

	public void setUsdCredit(Double usdCredit) {
		this.usdCredit = usdCredit;
	}

	public Double getUsdDebit() {
		return usdDebit;
	}

	public void setUsdDebit(Double usdDebit) {
		this.usdDebit = usdDebit;
	}

	public String getVoucherDate() {
		return voucherDate;
	}

	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}

	public String getVoucherNo() {
		return voucherNo;
	}

	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	private String groupCode;
	


	public Double getTotaltues() {
		return totaltues;
	}
	public void setTotaltues(Double totaltues) {
		this.totaltues = totaltues;
	}
	public String getVoyage_completion_dt() {
		return voyage_completion_dt;
	}
	public void setVoyage_completion_dt(String voyage_completion_dt) {
		this.voyage_completion_dt = voyage_completion_dt;
	}
	
	
	
	public Double getSumrev() {
		return sumrev;
	}
	public void setSumrev(Double sumrev) {
		this.sumrev = sumrev;
	}
	public Double getSumcyrev() {
		return sumcyrev;
	}
	public void setSumcyrev(Double sumcyrev) {
		this.sumcyrev = sumcyrev;
	}
	public Double getSumcyunbill() {
		return sumcyunbill;
	}
	public void setSumcyunbill(Double sumcyunbill) {
		this.sumcyunbill = sumcyunbill;
	}
	public Double getSumnyrev() {
		return sumnyrev;
	}
	public void setSumnyrev(Double sumnyrev) {
		this.sumnyrev = sumnyrev;
	}
	public Double getNyunbill() {
		return nyunbill;
	}
	public void setNyunbill(Double nyunbill) {
		this.nyunbill = nyunbill;
	}
	public Double getCy_duration_in_days() {
		return cy_duration_in_days;
	}
	public void setCy_duration_in_days(Double cy_duration_in_days) {
		this.cy_duration_in_days = cy_duration_in_days;
	}
	public String getVoyage_id() {
		return voyage_id;
	}
	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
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
	public String getSailing_dt() {
		return sailing_dt;
	}
	public void setSailing_dt(String sailing_dt) {
		this.sailing_dt = sailing_dt;
	}
	public Double getRev() {
		return rev;
	}
	public void setRev(Double rev) {
		this.rev = rev;
	}
	public String getPod_eta() {
		return pod_eta;
	}
	public void setPod_eta(String pod_eta) {
		this.pod_eta = pod_eta;
	}
	public int getNoofdays() {
		return noofdays;
	}
	public void setNoofdays(int noofdays) {
		this.noofdays = noofdays;
	}
	public Double getDuration_in_days() {
		return duration_in_days;
	}
	public void setDuration_in_days(Double duration_in_days) {
		this.duration_in_days = duration_in_days;
	}
	public Double getCy_rev() {
		return cy_rev;
	}
	public void setCy_rev(Double cy_rev) {
		this.cy_rev = cy_rev;
	}
	
	
	
	
	

	
	
	
	public String getCloseDate() {
		return closeDate;
	}
	public void setCloseDate(String closeDate) {
		this.closeDate = closeDate;
	}
	
	
	public String getTranscationno() {
		return transcationno;
	}
	public void setTranscationno(String transcationno) {
		this.transcationno = transcationno;
	}
	public String getTranssactiondt() {
		return transsactiondt;
	}
	public void setTranssactiondt(String transsactiondt) {
		this.transsactiondt = transsactiondt;
	}
	public String getPostedby() {
		return postedby;
	}
	public void setPostedby(String postedby) {
		this.postedby = postedby;
	}
	public Integer getInvoiceType() {
		return invoiceType;
	}
	public void setInvoiceType(Integer invoiceType) {
		this.invoiceType = invoiceType;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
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

	

	
	
	
	
}





