package com.feedertech.finance.controlscreen.mda;

import java.util.List;

public class MDAAccountingDtlBean {

	private String type;
	private String approverOne;
	private String approverTwo;
	private String oneCmt;
	private String twoCmt;	
	private String agentNewId;
	private String costTo;
	private String approveDate;
	private String supplierName;
	private String monthOfYear;
	private String file;
	private boolean ocr;
	private String generalInvoiceNo;
	private String odStatus;
	private String pinNo;
	private String pinStatus;
	private String voyageNo;
	private String vendorCurrencyCode;
	private String companyCode;
	
	private String dacode;
	private String invoiceno;
	
	
	private String rpflag;
	private String rrflag;
	
	
	private List<MDAAccountingBean> invoiceList;
	
	
	
	
	
	
	
	
	
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getVendorCurrencyCode() {
		return vendorCurrencyCode;
	}
	public void setVendorCurrencyCode(String vendorCurrencyCode) {
		this.vendorCurrencyCode = vendorCurrencyCode;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getPinStatus() {
		return pinStatus;
	}
	public void setPinStatus(String pinStatus) {
		this.pinStatus = pinStatus;
	}
	public String getPinNo() {
		return pinNo;
	}
	public void setPinNo(String pinNo) {
		this.pinNo = pinNo;
	}
	public String getOdStatus() {
		return odStatus;
	}
	public void setOdStatus(String odStatus) {
		this.odStatus = odStatus;
	}
	public String getGeneralInvoiceNo() {
		return generalInvoiceNo;
	}
	public void setGeneralInvoiceNo(String generalInvoiceNo) {
		this.generalInvoiceNo = generalInvoiceNo;
	}
	public boolean isOcr() {
		return ocr;
	}
	public void setOcr(boolean ocr) {
		this.ocr = ocr;
	}
	public String getFile() {
		return file;
	}
	public void setFile(String file) {
		this.file = file;
	}
	public String getAgentNewId() {
		return agentNewId;
	}
	public void setAgentNewId(String agentNewId) {
		this.agentNewId = agentNewId;
	}
	private Integer week;
	private Integer year;
	public String getApproverOne() {
		return approverOne;
	}
	public void setApproverOne(String approverOne) {
		this.approverOne = approverOne;
	}
	public String getApproverTwo() {
		return approverTwo;
	}
	public void setApproverTwo(String approverTwo) {
		this.approverTwo = approverTwo;
	}
	public String getOneCmt() {
		return oneCmt;
	}
	public void setOneCmt(String oneCmt) {
		this.oneCmt = oneCmt;
	}
	public String getTwoCmt() {
		return twoCmt;
	}
	public void setTwoCmt(String twoCmt) {
		this.twoCmt = twoCmt;
	}
	private Integer agentId;
	public Integer getAgentId() {
		return agentId;
	}
	public void setAgentId(Integer agentId) {
		this.agentId = agentId;
	}
	private String description;	
    private String voucherNo;  
	private String voucherDate; 
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public String getVoucherDate() {
		return voucherDate;
	}
	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}
	public double getExRate() {
		return exRate;
	}
	public void setExRate(double exRate) {
		this.exRate = exRate;
	}
	private double exRate; 

	private double bcAmount;
	
	
	public List<MDAAccountingDtlBean> Splitup;
	public List<MDAAccountingDtlBean> Splitup1;
	private String invoiceNo;

	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public List<MDAAccountingDtlBean> getSplitup1() {
		return Splitup1;
	}
	public void setSplitup1(List<MDAAccountingDtlBean> splitup1) {
		Splitup1 = splitup1;
	}
	public Integer getWeek() {
		return week;
	}
	public List<MDAAccountingDtlBean> getSplitup() {
		return Splitup;
	}
	public void setSplitup(List<MDAAccountingDtlBean> splitup) {
		Splitup = splitup;
	}
	public void setWeek(Integer week) {
		this.week = week;
	}
	public Integer getYear() {
		return year;
	}
	public void setYear(Integer year) {
		this.year = year;
	}
	private double tcAmount;
	private String otherdescription;
    private double otherTCAmount;
    private double otherBCAmount;
    private String remitPaiddescription;
    private double remitPaidTCAmount;
    private double remitPaidBCAmount ;
    private String remitReceiveddescription;
    private double remitReceivedTCAmount;
    private double remitReceivedBCAmount ;
    private String agentCollectionDescrption;
    private double agentBCCollectionAmount;
    private double agentTCCollectionAmount;
    private String otherCreditsDescrption;
    private double otherCreditsTCAmount;
    private double otherCreditsBCAmount;
    private String otherdebitsDescrption;
    private double otherdebitsTCAmount;
    private double otherdebitsBCAmount;
    private double exchangeRate;
    private String accountHeadCode;
	private String shtDetails;
    private double otherExchangeRate;
    private boolean select;
    private String subaccountHeadCode;
    private String wkStartVoucherDate;
	private String wkEndVoucherDate;

    
    private String voyage;
    private String claimNo;
    
    private double setOffTCAmount;
    private double setOffBCAmount ;
    
    
    
    
	public double getSetOffTCAmount() {
		return setOffTCAmount;
	}
	public void setSetOffTCAmount(double setOffTCAmount) {
		this.setOffTCAmount = setOffTCAmount;
	}
	public double getSetOffBCAmount() {
		return setOffBCAmount;
	}
	public void setSetOffBCAmount(double setOffBCAmount) {
		this.setOffBCAmount = setOffBCAmount;
	}
	public String getOtherdebitsDescrption() {
		return otherdebitsDescrption;
	}
	public void setOtherdebitsDescrption(String otherdebitsDescrption) {
		this.otherdebitsDescrption = otherdebitsDescrption;
	}
	public double getOtherdebitsTCAmount() {
		return otherdebitsTCAmount;
	}
	public void setOtherdebitsTCAmount(double otherdebitsTCAmount) {
		this.otherdebitsTCAmount = otherdebitsTCAmount;
	}
	public double getOtherdebitsBCAmount() {
		return otherdebitsBCAmount;
	}
	public void setOtherdebitsBCAmount(double otherdebitsBCAmount) {
		this.otherdebitsBCAmount = otherdebitsBCAmount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getOtherdescription() {
		return otherdescription;
	}
	public void setOtherdescription(String otherdescription) {
		this.otherdescription = otherdescription;
	}
	public double getOtherTCAmount() {
		return otherTCAmount;
	}
	public void setOtherTCAmount(double otherTCAmount) {
		this.otherTCAmount = otherTCAmount;
	}
	public double getOtherBCAmount() {
		return otherBCAmount;
	}
	public void setOtherBCAmount(double otherBCAmount) {
		this.otherBCAmount = otherBCAmount;
	}
	public String getRemitPaiddescription() {
		return remitPaiddescription;
	}
	public void setRemitPaiddescription(String remitPaiddescription) {
		this.remitPaiddescription = remitPaiddescription;
	}
	public double getRemitPaidTCAmount() {
		return remitPaidTCAmount;
	}
	public void setRemitPaidTCAmount(double remitPaidTCAmount) {
		this.remitPaidTCAmount = remitPaidTCAmount;
	}
	public double getRemitPaidBCAmount() {
		return remitPaidBCAmount;
	}
	public void setRemitPaidBCAmount(double remitPaidBCAmount) {
		this.remitPaidBCAmount = remitPaidBCAmount;
	}
	public String getRemitReceiveddescription() {
		return remitReceiveddescription;
	}
	public void setRemitReceiveddescription(String remitReceiveddescription) {
		this.remitReceiveddescription = remitReceiveddescription;
	}
	public double getRemitReceivedTCAmount() {
		return remitReceivedTCAmount;
	}
	public void setRemitReceivedTCAmount(double remitReceivedTCAmount) {
		this.remitReceivedTCAmount = remitReceivedTCAmount;
	}
	public double getRemitReceivedBCAmount() {
		return remitReceivedBCAmount;
	}
	public void setRemitReceivedBCAmount(double remitReceivedBCAmount) {
		this.remitReceivedBCAmount = remitReceivedBCAmount;
	}
	public String getAgentCollectionDescrption() {
		return agentCollectionDescrption;
	}
	public void setAgentCollectionDescrption(String agentCollectionDescrption) {
		this.agentCollectionDescrption = agentCollectionDescrption;
	}
	public double getAgentBCCollectionAmount() {
		return agentBCCollectionAmount;
	}
	public void setAgentBCCollectionAmount(double agentBCCollectionAmount) {
		this.agentBCCollectionAmount = agentBCCollectionAmount;
	}
	public double getAgentTCCollectionAmount() {
		return agentTCCollectionAmount;
	}
	public void setAgentTCCollectionAmount(double agentTCCollectionAmount) {
		this.agentTCCollectionAmount = agentTCCollectionAmount;
	}
	public String getOtherCreditsDescrption() {
		return otherCreditsDescrption;
	}
	public void setOtherCreditsDescrption(String otherCreditsDescrption) {
		this.otherCreditsDescrption = otherCreditsDescrption;
	}
	public double getOtherCreditsTCAmount() {
		return otherCreditsTCAmount;
	}
	public void setOtherCreditsTCAmount(double otherCreditsTCAmount) {
		this.otherCreditsTCAmount = otherCreditsTCAmount;
	}
	public double getOtherCreditsBCAmount() {
		return otherCreditsBCAmount;
	}
	public void setOtherCreditsBCAmount(double otherCreditsBCAmount) {
		this.otherCreditsBCAmount = otherCreditsBCAmount;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	public String getShtDetails() {
		return shtDetails;
	}
	public void setShtDetails(String shtDetails) {
		this.shtDetails = shtDetails;
	}
	public double getOtherExchangeRate() {
		return otherExchangeRate;
	}
	public void setOtherExchangeRate(double otherExchangeRate) {
		this.otherExchangeRate = otherExchangeRate;
	}
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getClaimNo() {
		return claimNo;
	}
	public void setClaimNo(String claimNo) {
		this.claimNo = claimNo;
	}
	public String getSubaccountHeadCode() {
		return subaccountHeadCode;
	}
	public void setSubaccountHeadCode(String subaccountHeadCode) {
		this.subaccountHeadCode = subaccountHeadCode;
	}
	public String getWkStartVoucherDate() {
		return wkStartVoucherDate;
	}
	public void setWkStartVoucherDate(String wkStartVoucherDate) {
		this.wkStartVoucherDate = wkStartVoucherDate;
	}
	public String getWkEndVoucherDate() {
		return wkEndVoucherDate;
	}
	public void setWkEndVoucherDate(String wkEndVoucherDate) {
		this.wkEndVoucherDate = wkEndVoucherDate;
	}
	public String getCostTo() {
		return costTo;
	}
	public void setCostTo(String costTo) {
		this.costTo = costTo;
	}
    
	private String piNo;
	private String claimStatus;
	
	public String getPiNo() {
		return piNo;
	}
	public void setPiNo(String piNo) {
		this.piNo = piNo;
	}
	public String getClaimStatus() {
		return claimStatus;
	}
	public void setClaimStatus(String claimStatus) {
		this.claimStatus = claimStatus;
	}
	public String getApproveDate() {
		return approveDate;
	}
	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}
	
	private String pcn;
	private String acStatus;
	public String getPcn() {
		return pcn;
	}
	public void setPcn(String pcn) {
		this.pcn = pcn;
	}
	public String getAcStatus() {
		return acStatus;
	}
	public void setAcStatus(String acStatus) {
		this.acStatus = acStatus;
	}
    
	private String ocrPcn;
	private String ocrStatus;
	public String getOcrPcn() {
		return ocrPcn;
	}
	public void setOcrPcn(String ocrPcn) {
		this.ocrPcn = ocrPcn;
	}
	public String getOcrStatus() {
		return ocrStatus;
	}
	public void setOcrStatus(String ocrStatus) {
		this.ocrStatus = ocrStatus;
	}
	
	private boolean daReject;
	public boolean isDaReject() {
		return daReject;
	}
	public void setDaReject(boolean daReject) {
		this.daReject = daReject;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getMonthOfYear() {
		return monthOfYear;
	}
	public void setMonthOfYear(String monthOfYear) {
		this.monthOfYear = monthOfYear;
	}
	
	private String port;
	private String portSeq;
	private double totalTues;
	private double totalAmount;
	private String eststatus;
	private String jvNo;
	
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	public double getTotalTues() {
		return totalTues;
	}

	public void setTotalTues(double totalTues) {
		this.totalTues = totalTues;
	}

	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public List<MDAAccountingDtlBean> SplitupNew;

	public List<MDAAccountingDtlBean> getSplitupNew() {
		return SplitupNew;
	}

	public void setSplitupNew(List<MDAAccountingDtlBean> splitupNew) {
		SplitupNew = splitupNew;
	}
	
	private String agencyMonitoringDescription;
    private double agencyMonitoringTCAmount;
    private double agencyMonitoringBCAmount ;

    public String getAgencyMonitoringDescription() {
		return agencyMonitoringDescription;
	}
	public void setAgencyMonitoringDescription(String agencyMonitoringDescription) {
		this.agencyMonitoringDescription = agencyMonitoringDescription;
	}
	public double getAgencyMonitoringTCAmount() {
		return agencyMonitoringTCAmount;
	}
	public void setAgencyMonitoringTCAmount(double agencyMonitoringTCAmount) {
		this.agencyMonitoringTCAmount = agencyMonitoringTCAmount;
	}
	public double getAgencyMonitoringBCAmount() {
		return agencyMonitoringBCAmount;
	}
	public void setAgencyMonitoringBCAmount(double agencyMonitoringBCAmount) {
		this.agencyMonitoringBCAmount = agencyMonitoringBCAmount;
	}
	public List<MDAAccountingBean> getInvoiceList() {
		return invoiceList;
	}
	public void setInvoiceList(List<MDAAccountingBean> invoiceList) {
		this.invoiceList = invoiceList;
	}
	
	private String narration;
	
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	public String getRpflag() {
		return rpflag;
	}
	public void setRpflag(String rpflag) {
		this.rpflag = rpflag;
	}
	public String getRrflag() {
		return rrflag;
	}
	public void setRrflag(String rrflag) {
		this.rrflag = rrflag;
	}
	public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public String getDacode() {
		return dacode;
	}
	public void setDacode(String dacode) {
		this.dacode = dacode;
	}
	
	public String getPino() {
		return pino;
	}
	public void setPino(String pino) {
		this.pino = pino;
	}
	public String getEststatus() {
		return eststatus;
	}
	public void setEststatus(String eststatus) {
		this.eststatus = eststatus;
	}
	public String getJvNo() {
		return jvNo;
	}
	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}
	private String pino;
	
}