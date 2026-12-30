package com.feedertech.salesmktg.swapExcessReport;

import java.util.List;

public class SwapExcessReportBean {
	
	private String swapDec;
	private String swapType;
	private String customer;
	private String cycles;
	private String sector;
	private String voyage;
	private String loadingNo;
	private String pol;
	private String pod;
	private String fpod;
	private String teus;
	private String weight;
	private String excessSwap;
	private String perTeu;
	private double d20;
	private double r20;
	private double imco20;
	private double imco5120;
	private double flexi20;
	private double imco40;
	private double imco514;
	private double flexi40;
	private double d40;
	private double r40;
	private double d45;
	private double totladen;
	private double m20;
	private double m40;
	private double m45;
	private double empttot;
	private double slotloss;
	private double loadteus;
	private double loadtons;
	private String basedOn;
	
	//Swap Excess Invoice Generate Purpose
	private String swapId;
	private String vessel;
	private double excAmt;
	private double surAmt;
	private double totAmt;
	private String invoiceNo;
	private String excessId;
	private String verified;
	private String payer;
	private String companyCode;
	private String invoiceDate;
	private String service;
	private String currency;
	private double exchangeRate;
	private String subject;
	private int unit20;
	private int unit40;
	private double totalBCamount;
	private double totalTCamount;
	private String accountHead;
	private String subAccountCode;
	private String narration;
	private double tcAmount;
	private double bcAmount;
	private String voyageCode;
	private String vesselCode;
	private String serviceCode;
	private String customerName;
	private String payerName;
	private String subGrpCode;
	private List<SwapExcessReportBean> detailList;
	private String status;
	
	private String jvDate;
	private double oldAmount;
	private String jvno;
	private String fromdate;
	private String partner;
	private String partnername;
	
	
	public String getPartnername() {
		return partnername;
	}
	public void setPartnername(String partnername) {
		this.partnername = partnername;
	}
	public String getPartner() {
		return partner;
	}
	public void setPartner(String partner) {
		this.partner = partner;
	}
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getJvno() {
		return jvno;
	}
	public void setJvno(String jvno) {
		this.jvno = jvno;
	}
	
	public double getOldAmount() {
		return oldAmount;
	}
	public void setOldAmount(double oldAmount) {
		this.oldAmount = oldAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<SwapExcessReportBean> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<SwapExcessReportBean> detailList) {
		this.detailList = detailList;
	}
	public String getSubGrpCode() {
		return subGrpCode;
	}
	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public int getUnit20() {
		return unit20;
	}
	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}
	public int getUnit40() {
		return unit40;
	}
	public void setUnit40(int unit40) {
		this.unit40 = unit40;
	}
	public double getTotalBCamount() {
		return totalBCamount;
	}
	public void setTotalBCamount(double totalBCamount) {
		this.totalBCamount = totalBCamount;
	}
	public double getTotalTCamount() {
		return totalTCamount;
	}
	public void setTotalTCamount(double totalTCamount) {
		this.totalTCamount = totalTCamount;
	}
	public String getAccountHead() {
		return accountHead;
	}
	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}
	public String getSubAccountCode() {
		return subAccountCode;
	}
	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getVerified() {
		return verified;
	}
	public void setVerified(String verified) {
		this.verified = verified;
	}
	public String getExcessId() {
		return excessId;
	}
	public void setExcessId(String excessId) {
		this.excessId = excessId;
	}
	public String getSwapId() {
		return swapId;
	}
	public void setSwapId(String swapId) {
		this.swapId = swapId;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public double getExcAmt() {
		return excAmt;
	}
	public void setExcAmt(double excAmt) {
		this.excAmt = excAmt;
	}
	public double getSurAmt() {
		return surAmt;
	}
	public void setSurAmt(double surAmt) {
		this.surAmt = surAmt;
	}
	public double getTotAmt() {
		return totAmt;
	}
	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public double getImco40() {
		return imco40;
	}
	public void setImco40(double imco40) {
		this.imco40 = imco40;
	}
	public double getImco514() {
		return imco514;
	}
	public void setImco514(double imco514) {
		this.imco514 = imco514;
	}
	public double getFlexi40() {
		return flexi40;
	}
	public void setFlexi40(double flexi40) {
		this.flexi40 = flexi40;
	}
	public String getBasedOn() {
		return basedOn;
	}
	public void setBasedOn(String basedOn) {
		this.basedOn = basedOn;
	}
	public double getD20() {
		return d20;
	}
	public void setD20(double d20) {
		this.d20 = d20;
	}
	public double getR20() {
		return r20;
	}
	public void setR20(double r20) {
		this.r20 = r20;
	}
	public double getImco20() {
		return imco20;
	}
	public void setImco20(double imco20) {
		this.imco20 = imco20;
	}
	public double getImco5120() {
		return imco5120;
	}
	public void setImco5120(double imco5120) {
		this.imco5120 = imco5120;
	}
	public double getFlexi20() {
		return flexi20;
	}
	public void setFlexi20(double flexi20) {
		this.flexi20 = flexi20;
	}
	public double getD40() {
		return d40;
	}
	public void setD40(double d40) {
		this.d40 = d40;
	}
	public double getR40() {
		return r40;
	}
	public void setR40(double r40) {
		this.r40 = r40;
	}
	public double getD45() {
		return d45;
	}
	public void setD45(double d45) {
		this.d45 = d45;
	}
	public double getTotladen() {
		return totladen;
	}
	public void setTotladen(double totladen) {
		this.totladen = totladen;
	}
	public double getM20() {
		return m20;
	}
	public void setM20(double m20) {
		this.m20 = m20;
	}
	public double getM40() {
		return m40;
	}
	public void setM40(double m40) {
		this.m40 = m40;
	}
	public double getM45() {
		return m45;
	}
	public void setM45(double m45) {
		this.m45 = m45;
	}
	public double getEmpttot() {
		return empttot;
	}
	public void setEmpttot(double empttot) {
		this.empttot = empttot;
	}
	public double getSlotloss() {
		return slotloss;
	}
	public void setSlotloss(double slotloss) {
		this.slotloss = slotloss;
	}
	public double getLoadteus() {
		return loadteus;
	}
	public void setLoadteus(double loadteus) {
		this.loadteus = loadteus;
	}
	public double getLoadtons() {
		return loadtons;
	}
	public void setLoadtons(double loadtons) {
		this.loadtons = loadtons;
	}
	public String getPerTeu() {
		return perTeu;
	}
	public void setPerTeu(String perTeu) {
		this.perTeu = perTeu;
	}
	public String getSwapType() {
		return swapType;
	}
	public void setSwapType(String swapType) {
		this.swapType = swapType;
	}
	public String getCycles() {
		return cycles;
	}
	public void setCycles(String cycles) {
		this.cycles = cycles;
	}
	public String getSwapDec() {
		return swapDec;
	}
	public void setSwapDec(String swapDec) {
		this.swapDec = swapDec;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getLoadingNo() {
		return loadingNo;
	}
	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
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
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getTeus() {
		return teus;
	}
	public void setTeus(String teus) {
		this.teus = teus;
	}
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public String getExcessSwap() {
		return excessSwap;
	}
	public void setExcessSwap(String excessSwap) {
		this.excessSwap = excessSwap;
	}
	public String getJvDate() {
		return jvDate;
	}
	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}
	
	
}
